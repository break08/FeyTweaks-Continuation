package ru.feytox.feytweaks.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.feytox.feytweaks.client.FTConfig;


@Mixin(Font.class)
public class TextRendererMixin {
    @ModifyVariable(method = "prepare8xTextOutline", at = @At("STORE"), ordinal = 3)
    private int getOutlineRenderJ(int finalXo) {
        return FTConfig.glowToShadow ? 1 : finalXo;
    }

    @ModifyVariable(method = "prepare8xTextOutline", at = @At("STORE"), ordinal = 4)
    private int getOutlineRenderK(int finalYo) {
        return FTConfig.glowToShadow ? 1 : finalYo;
    }

    @Inject(method = "prepare8xTextOutline", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/util/FormattedCharSequence;accept(Lnet/minecraft/util/FormattedCharSink;)Z",
            ordinal = 0),
            cancellable = true)
    private void optimizeOutline(FormattedCharSequence str, float x, float y, int outlineColor, CallbackInfoReturnable<Font.PreparedText> cir) {
        if (FTConfig.optimizeGlow) {
            Font.PreparedText preparedMeal = ((Font) (Object) this).prepareText(
                    str,
                    x,
                    y,
                    twerkTransparency(outlineColor),
                    false,
                    false,
                    0
            );

            cir.setReturnValue(preparedMeal);
        }
    }

    // i won't tweak, i twerkkkkkkkkkkkkk
    @Unique
    private static int twerkTransparency(int argb) {
        return (argb & 0xFC000000) == 0 ? argb | 0xFF000000 : argb;
    }
}
