package com.sydders.ragnarok.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.sydders.ragnarok.Ragnarok;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.OptionalDouble;
import java.util.OptionalInt;

@Mixin(SkyRenderer.class)
public abstract class SkyRendererMixin {

    @Unique
    private static final int RAGNAROK_STAR_COUNT = 10000;

    @Unique
    private GpuBuffer ragnarok$starBuffer;

    @Unique
    private int ragnarok$starIndexCount;

    @Inject(
            method = "renderStars",
            at = @At("HEAD"),
            cancellable = true
    )
    private void ragnarok$renderCustomStars(
            float starBrightness,
            PoseStack poseStack,
            CallbackInfo ci
    ) {
        Minecraft minecraft = Minecraft.getInstance();

        System.out.println("[Ragnarok] Custom star renderer called");

        if (minecraft.level == null ||
                !minecraft.level.dimension().equals(
                        ResourceKey.create(
                                Registries.DIMENSION,
                                Identifier.fromNamespaceAndPath(Ragnarok.MODID, "vanaheim")
                        )
                )) {
            return;
        }

        System.out.println("[Ragnarok] Vanaheim star renderer active");

        if (this.ragnarok$starBuffer == null) {
            this.ragnarok$buildStars();
        }

        this.ragnarok$drawStars(starBrightness, poseStack);
        ci.cancel();
    }

    @Unique
    private void ragnarok$buildStars() {
        RandomSource random = RandomSource.createThreadLocalInstance(10842L);
        float starDistance = 100.0F;

        try (ByteBufferBuilder builder = ByteBufferBuilder.exactlySized(
                DefaultVertexFormat.POSITION.getVertexSize() * RAGNAROK_STAR_COUNT * 4
        )) {
            BufferBuilder bufferBuilder = new BufferBuilder(
                    builder,
                    VertexFormat.Mode.QUADS,
                    DefaultVertexFormat.POSITION
            );

            for (int i = 0; i < RAGNAROK_STAR_COUNT; i++) {
                float x = random.nextFloat() * 2.0F - 1.0F;
                float y = random.nextFloat() * 2.0F - 1.0F;
                float z = random.nextFloat() * 2.0F - 1.0F;

                float starSize = 0.12F + random.nextFloat() * 0.13F;
                float lengthSquared = x * x + y * y + z * z;

                if (lengthSquared <= 0.01F || lengthSquared >= 1.0F) {
                    continue;
                }

                Vector3f starCenter = new Vector3f(x, y, z).normalize(starDistance);

                float rotationAngle = (float) (
                        random.nextDouble() * Math.PI * 2.0
                );

                Matrix3f rotation = new Matrix3f()
                        .rotateTowards(
                                new Vector3f(starCenter).negate(),
                                new Vector3f(0.0F, 1.0F, 0.0F)
                        )
                        .rotateZ(-rotationAngle);

                bufferBuilder.addVertex(
                        new Vector3f(starSize, -starSize, 0.0F)
                                .mul(rotation).add(starCenter)
                );

                bufferBuilder.addVertex(
                        new Vector3f(starSize, starSize, 0.0F)
                                .mul(rotation).add(starCenter)
                );

                bufferBuilder.addVertex(
                        new Vector3f(-starSize, starSize, 0.0F)
                                .mul(rotation).add(starCenter)
                );

                bufferBuilder.addVertex(
                        new Vector3f(-starSize, -starSize, 0.0F)
                                .mul(rotation).add(starCenter)
                );
            }

            try (MeshData mesh = bufferBuilder.buildOrThrow()) {
                this.ragnarok$starIndexCount = mesh.drawState().indexCount();

                this.ragnarok$starBuffer = RenderSystem.getDevice().createBuffer(
                        () -> "Vanaheim starfield",
                        40,
                        mesh.vertexBuffer()
                );
            }
        }
    }

    @Unique
    private void ragnarok$drawStars(
            float starBrightness,
            PoseStack poseStack
    ) {
        Matrix4f modelViewMatrix = new Matrix4f(
                RenderSystem.getModelViewMatrix()
        );

        modelViewMatrix.mul(poseStack.last().pose());

        GpuTextureView colorTexture =
                Minecraft.getInstance().getMainRenderTarget().getColorTextureView();

        GpuTextureView depthTexture =
                Minecraft.getInstance().getMainRenderTarget().getDepthTextureView();

        RenderSystem.AutoStorageIndexBuffer indices =
                RenderSystem.getSequentialBuffer(VertexFormat.Mode.QUADS);

        GpuBuffer indexBuffer = indices.getBuffer(this.ragnarok$starIndexCount);

        GpuBufferSlice dynamicTransforms =
                RenderSystem.getDynamicUniforms().writeTransform(
                        modelViewMatrix,
                        new Vector4f(
                                starBrightness,
                                starBrightness,
                                starBrightness,
                                starBrightness
                        ),
                        new Vector3f(),
                        new Matrix4f()
                );

        try (RenderPass renderPass =
                     RenderSystem.getDevice().createCommandEncoder().createRenderPass(
                             () -> "Vanaheim stars",
                             colorTexture,
                             OptionalInt.empty(),
                             depthTexture,
                             OptionalDouble.empty()
                     )) {

            renderPass.setPipeline(RenderPipelines.STARS);
            RenderSystem.bindDefaultUniforms(renderPass);
            renderPass.setUniform("DynamicTransforms", dynamicTransforms);
            renderPass.setVertexBuffer(0, this.ragnarok$starBuffer);
            renderPass.setIndexBuffer(indexBuffer, indices.type());

            renderPass.drawIndexed(
                    0,
                    0,
                    this.ragnarok$starIndexCount,
                    1
            );
        }
    }

    @Inject(
            method = "close",
            at = @At("TAIL")
    )
    private void ragnarok$releaseStarBuffer(CallbackInfo ci) {
        if (this.ragnarok$starBuffer != null) {
            this.ragnarok$starBuffer.close();
            this.ragnarok$starBuffer = null;
        }
    }
}
