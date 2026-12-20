package ru.feytox.feytweaks.mixin.accessors;

import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Font.class)
public interface TextRendererAccessor {
    @Invoker("drawInBatch")
    void callDrawLayer(final FormattedCharSequence str, final float x, final float y, final int color, final boolean dropShadow, final Matrix4fc pose, final MultiBufferSource bufferSource, final Font.DisplayMode displayMode, final int backgroundColor, final int packedLightCoords);
}
