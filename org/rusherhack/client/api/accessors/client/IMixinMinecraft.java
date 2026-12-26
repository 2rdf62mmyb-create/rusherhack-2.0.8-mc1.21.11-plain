/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.client;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.DeltaTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={Minecraft.class})
public interface IMixinMinecraft {
    @Accessor(value="deltaTracker")
    public DeltaTracker.class_9781 getTimer();

    @Accessor
    public int getRightClickDelay();

    @Accessor(value="rightClickDelay")
    public void setRightClickDelay(int var1);

    @Invoker(value="startUseItem")
    public void invokeStartUseItem();

    @Accessor(value="user")
    @Mutable
    public void setUser(User var1);

    @Accessor(value="playerSocialManager")
    @Mutable
    public void setPlayerSocialManager(PlayerSocialManager var1);

    @Accessor(value="profileKeyPairManager")
    @Mutable
    public void setProfileKeyPairManager(ProfileKeyPairManager var1);

    @Accessor(value="reportingContext")
    @Mutable
    public void setReportingContext(ReportingContext var1);

    @Accessor(value="userApiService")
    @Mutable
    public void setUserApiService(UserApiService var1);

    @Invoker(value="createUserApiService")
    public UserApiService invokeCreateUserApiService(YggdrasilAuthenticationService var1, GameConfig var2);
}

