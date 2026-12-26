/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.entity.player.Input;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={LocalPlayer.class})
public interface IMixinLocalPlayer {
    @Accessor(value="xLast")
    public double getLastX();

    @Accessor(value="yLast")
    public double getLastY();

    @Accessor(value="zLast")
    public double getLastZ();

    @Accessor(value="lastOnGround")
    public boolean wasLastOnGround();

    @Accessor(value="jumpRidingScale")
    public void setJumpRidingScale(float var1);

    @Accessor(value="usingItemHand")
    public InteractionHand getUsingItemHand();

    @Accessor(value="lastSentInput")
    public void setLastSentInput(net.minecraft.world.entity.player.Input var1);

    @Invoker(value="sendPosition")
    public void invokeSendPosition();

    @Invoker(value="canStartSprinting")
    public boolean invokeCanStartSprinting();

    @Invoker(value="modifyInput")
    public Vec2 rh_invokeModifyInput(Vec2 var1);
}

