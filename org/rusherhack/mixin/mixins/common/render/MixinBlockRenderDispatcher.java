/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.mixins.common.render;

import java.util.List;
import net.minecraft.client.renderer.block.model.BlockModelPart;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BlockRenderDispatcher.class})
public class MixinBlockRenderDispatcher {
    @Inject(method={"renderBatched"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderBatched(BlockState class_26802, BlockPos class_23382, BlockAndTintGetter class_19202, PoseStack class_45872, VertexConsumer class_45882, boolean bl, List<BlockModelPart> list, CallbackInfo callbackInfo) {
        MixinHelper.onRenderBlock(class_26802, callbackInfo);
    }

    @Inject(method={"renderLiquid"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderLiquid(BlockPos class_23382, BlockAndTintGetter class_19202, VertexConsumer class_45882, BlockState class_26802, FluidState class_36102, CallbackInfo callbackInfo) {
        MixinHelper.onRenderBlock(class_26802, callbackInfo);
    }
}

