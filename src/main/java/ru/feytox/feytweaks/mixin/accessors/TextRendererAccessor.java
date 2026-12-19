package ru.feytox.feytweaks.mixin.accessors;

import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Font.class)
public interface TextRendererAccessor {
    @Invoker("adjustColor")
    static int callTweakTransparency(int argb) {
        throw new UnsupportedOperationException();
    }

    @Invoker("drawInternal")
    int callDrawLayer(FormattedCharSequence arg0, float arg1, float arg2, int arg3, boolean arg4, org.joml.Matrix4f arg5, MultiBufferSource arg6, Font.DisplayMode arg7, int arg8, int arg9);
}
