package net.tigereye.hellishmaterials.mixins;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.tigereye.hellishmaterials.interfaces.MutableDurationStatusEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(StatusEffectInstance.class)
public class StatusEffectInstanceMixin implements MutableDurationStatusEffectInstance {
    @Shadow
    private int duration;

    @Override
    public void HM_setDuration(int duration) {
        this.duration = duration;
    }
}
