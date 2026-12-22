package ru.feytox.feytweaks.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.feytox.feytweaks.SignTextPosition;
import ru.feytox.feytweaks.client.ClientEvents;
import ru.feytox.feytweaks.client.FTConfig;

import java.util.function.Function;

@Mixin(SignText.class)
public class SignTextMixin implements SignTextPosition {
    @Unique
    @Nullable
    private BlockPos ft_signPosition = null;

    @Inject(method = "hasGlowingText", at = @At("HEAD"), cancellable = true)
    public void onIsGlowingText(CallbackInfoReturnable<Boolean> cir) {
        BlockPos signPos = ClientEvents.getSignPos(((SignText)(Object) this));
        LocalPlayer player = Minecraft.getInstance().player;
        if (signPos == null || player == null) return;

        if (FTConfig.toggleMod && FTConfig.hideGlow
                && signPos.distSqr(player.getOnPos()) >= Math.pow(FTConfig.hideGlowDistance, 2)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "getRenderMessages", at = @At("HEAD"), cancellable = true)
    public void onUpdateSign(boolean filterText, Function<Component, FormattedCharSequence> textOrderingFunction, CallbackInfoReturnable<FormattedCharSequence[]> cir) {
        if (ClientEvents.shouldHasText(((SignText)(Object) this))) {
            FormattedCharSequence[] emptyRows = new FormattedCharSequence[4];
            emptyRows[0] = FormattedCharSequence.EMPTY;
            emptyRows[1] = FormattedCharSequence.EMPTY;
            emptyRows[2] = FormattedCharSequence.EMPTY;
            emptyRows[3] = FormattedCharSequence.EMPTY;

            cir.setReturnValue(emptyRows);
        }
    }

    @Override
    public @Nullable BlockPos ft_getSignPosition() {
        return ft_signPosition;
    }

    @Override
    public void ft_setSignPosition(@NotNull BlockPos blockPos) {
        ft_signPosition = blockPos;
    }
}