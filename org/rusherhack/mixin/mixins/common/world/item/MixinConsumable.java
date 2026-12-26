/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.world.item;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={Consumable.class})
public class MixinConsumable {
    @WrapWithCondition(method={"emitParticlesAndSounds"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;spawnItemParticles(Lnet/minecraft/world/item/ItemStack;I)V")})
    private boolean hasConsumeParticles(LivingEntity class_13092, ItemStack class_17992, int n) {
        return MixinHelper.shouldAddEatEffect();
    }
}

