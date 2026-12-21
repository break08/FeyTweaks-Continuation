package ru.feytox.feytweaks.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.feature.TextFeatureRenderer;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.feytox.feytweaks.client.FTConfig;
import ru.feytox.feytweaks.mixin.accessors.TextRendererAccessor;

@Mixin(TextFeatureRenderer.class)
public class TextFeatureRendererMixin {
    @Inject(method = "renderText", at = @At("HEAD"), cancellable = true)
    private static void feytweaks$simpleGlow(Font font,
                                             @Coerce Font.GlyphVisitor glyphRenderer,
                                             TextFeatureRenderer.Content.Text content,
                                             CallbackInfo ci) {
        if (content.outlineColor() == 0) return;
        if ((FTConfig.simpleGlow || FTConfig.fastGlowToShadow) && FTConfig.toggleMod) {
            int color = content.color();
            int outlineColor = content.outlineColor();
            boolean black = (content.color() == 0);
            if (black && FTConfig.allowBlackColour) {
                color = outlineColor;
                fDrawInternal(font, content.string(), content.x(), content.y(), color, FTConfig.fastGlowToShadow, glyphRenderer);
            }

            if (!black)
                fDrawInternal(font, content.string(), content.x(), content.y(), color, FTConfig.fastGlowToShadow, glyphRenderer);
            ci.cancel();
        }
    }

    @Unique
    private static void fDrawInternal(Font font, FormattedCharSequence text, float x, float y, int color, boolean shadow, Font.GlyphVisitor glyphVisitor) {
        color = (color & -67108864) == 0 ? color | -16777216 : color;
        if (shadow) {
            ((TextRendererAccessor) font).callDrawLayer(text, x, y, color, true, false, 0).visit(glyphVisitor);
        }
        ((TextRendererAccessor) font).callDrawLayer(text, x, y, color, false, false, 0).visit(glyphVisitor);
    }
}
