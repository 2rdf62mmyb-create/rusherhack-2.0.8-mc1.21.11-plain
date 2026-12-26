/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.client;

import java.util.Map;
import java.util.UUID;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={PlayerSocialManager.class})
public class MixinPlayerSocialManager {
    @Shadow
    @Final
    private Map<String, UUID> discoveredNamesToUUID;

    @Inject(method={"addPlayer"}, at={@At(value="TAIL")})
    private void onAddPlayer(net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider, CallbackInfo callbackInfo) {
        MixinHelper.onSocialManagerAddPlayer(ServerMetricsSamplersProvider);
    }

    @Inject(method={"removePlayer"}, at={@At(value="HEAD")})
    private void onRemovePlayer(UUID uUID, CallbackInfo callbackInfo) {
        String string = null;
        for (Map.Entry<String, UUID> entry : this.discoveredNamesToUUID.entrySet()) {
            if (!entry.getValue().equals(uUID)) continue;
            string = entry.getKey();
            break;
        }
        MixinHelper.onSocialManagerRemovePlayer(uUID, string);
    }
}

