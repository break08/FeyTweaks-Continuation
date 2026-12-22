package ru.feytox.feytweaks.mixin;

import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.feytox.feytweaks.SignTextPosition;

@Mixin(SignBlockEntity.class)
public class SignBlockEntityMixin {
    @Inject(method = "getBackText", at = @At("RETURN"), cancellable = true)
    private void injectFtToBack(CallbackInfoReturnable<SignText> cir) {
        SignText original = cir.getReturnValue();
        if (original instanceof SignTextPosition signTextPosition) {
            SignBlockEntity it = ((SignBlockEntity) (Object) this);
            signTextPosition.ft_setSignPosition(it.getBlockPos());
            cir.setReturnValue((SignText) signTextPosition);
        } else {
            cir.setReturnValue(original);
        }
    }

    @Inject(method = "getFrontText", at = @At("RETURN"), cancellable = true)
    private void injectFtToFront(CallbackInfoReturnable<SignText> cir) {
        SignText original = cir.getReturnValue();
        if (original instanceof SignTextPosition signTextPosition) {
            SignBlockEntity it = ((SignBlockEntity) (Object) this);
            signTextPosition.ft_setSignPosition(it.getBlockPos());
            cir.setReturnValue((SignText) signTextPosition);
        } else {
            cir.setReturnValue(original);
        }
    }
}
