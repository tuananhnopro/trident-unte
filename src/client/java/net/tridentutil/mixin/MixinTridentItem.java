package net.tridentutil.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.item.TridentItem;
import net.tridentutil.TridentUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Logic lấy nguyên từ MixinTridentItem của Anubis. */
@Environment(EnvType.CLIENT)
@Mixin(TridentItem.class)
public abstract class MixinTridentItem {
    @ModifyExpressionValue(
        method = {"use", "releaseUsing"},
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"),
        require = 0
    )
    private boolean tridentutil$allowOutOfWater(boolean original) {
        return original || TridentUtil.allowOutOfWater();
    }

    @ModifyExpressionValue(
        method = "releaseUsing",
        at = @At(value = "CONSTANT", args = "intValue=10"),
        require = 0
    )
    private int tridentutil$scaleMinCharge(int original) {
        return TridentUtil.minChargeTicks(original);
    }
}
