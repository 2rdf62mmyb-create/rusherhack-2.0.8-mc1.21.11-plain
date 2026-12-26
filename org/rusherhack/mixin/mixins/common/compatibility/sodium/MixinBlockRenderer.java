/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.compatibility.sodium;

import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets={"net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer"}, remap=false)
public class MixinBlockRenderer {
    @Inject(method={"renderModel"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void renderModel(BlockStateModel class_10872, BlockState class_26802, BlockPos class_23382, BlockPos class_23383, CallbackInfo callbackInfo) {
        MixinHelper.onRenderBlock(class_26802, callbackInfo);
    }
}

