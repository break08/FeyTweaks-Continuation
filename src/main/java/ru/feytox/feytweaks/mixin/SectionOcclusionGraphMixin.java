package ru.feytox.feytweaks.mixin;

import net.minecraft.client.renderer.SectionOcclusionGraph;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.client.renderer.culling.Frustum;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.feytox.feytweaks.client.FeytweaksClient;

import java.util.List;

@Mixin(SectionOcclusionGraph.class)
public class SectionOcclusionGraphMixin {
    @Inject(method = "addSectionsInFrustum", at = @At("HEAD"))
    private void feytweaks$getFrustum(
            Frustum frustum, List<SectionRenderDispatcher.RenderSection> visibleSections, List<SectionRenderDispatcher.RenderSection> nearbyVisibleSection, CallbackInfo ci) {
        FeytweaksClient.frustum_ = frustum;
    }
}
