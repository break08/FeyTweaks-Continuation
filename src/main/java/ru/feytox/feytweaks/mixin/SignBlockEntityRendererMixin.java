package ru.feytox.feytweaks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.feytox.feytweaks.client.FTConfig;
import ru.feytox.feytweaks.client.FeytweaksClient;

@Mixin(AbstractSignRenderer.class)
public abstract class SignBlockEntityRendererMixin<S extends SignRenderState> implements BlockEntityRenderer<SignBlockEntity, S> {
    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
    at = @At("HEAD"), cancellable = true)
    public void onRender(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
        var level = Minecraft.getInstance().level;
        if (level != null && level.getBlockEntity(state.blockPos) instanceof SignBlockEntity sign && FeytweaksClient.frustum_ != null) {
            if (!FeytweaksClient.isOnScreen(sign) && FTConfig.signCulling && FTConfig.toggleMod) {
                ci.cancel();
            }
        }
    }
}
