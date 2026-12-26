/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={FireworkRocketEntity.class})
public class MixinFireworkRocketEntity {
    @WrapOperation(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;isFallFlying()Z")})
    private boolean isFallFlying(LivingEntity class_13092, Operation<Boolean> operation) {
        if (class_13092.equals((Object)Minecraft.method_1551().player) && MixinHelper.stopFireworkBoost()) {
            return false;
        }
        return (Boolean)operation.call(new Object[]{class_13092});
    }

    @WrapOperation(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;")})
    private Vec3 getPlayerLookAngle(LivingEntity class_13092, Operation<Vec3> operation) {
        if (!class_13092.equals((Object)Minecraft.method_1551().player)) {
            return (Vec3)operation.call(new Object[]{class_13092});
        }
        Vec2 VanillaAdventureAdvancements = class_13092.method_5802();
        Vec2 MagmaBlock = MixinHelper.onPlayerTravel(VanillaAdventureAdvancements, false, -1);
        class_13092.method_36457(MagmaBlock.x);
        class_13092.method_36456(MagmaBlock.y);
        Vec3 VanillaChestLoot = (Vec3)operation.call(new Object[]{class_13092});
        MixinHelper.onPlayerTravel(MagmaBlock, false, 1);
        class_13092.method_36457(VanillaAdventureAdvancements.x);
        class_13092.method_36456(VanillaAdventureAdvancements.y);
        return VanillaChestLoot;
    }
}

