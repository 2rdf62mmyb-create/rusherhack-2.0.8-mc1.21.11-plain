/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.HayBlock;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.CommonLevelAccessor;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.accessors.world.IMixinBucketItem;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Mode24;
import org.rusherhack.client.impl.NoFallMode;
import org.rusherhack.client.impl.ServerboundMovePlayerPacketManager;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ServerboundMovePlayerPacketUtil5
extends ToggleableModule {
    private boolean boolValue;
    private BlockPos BlockPos;
    private final EnumSetting<NoFallMode> enumSetting;
    private final Timer timer;
    private boolean boolValue_1;
    private BlockHitResult BlockHitResult;
    private final NumberSetting<Float> numberSetting;
    private int intValue;
    private int intValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private float calcFloat_14(BlockState class_26802, BlockPos class_23382, ItemStack class_17992) {
        boolean bl;
        float f;
        float f2;
        Setting[] settingArray;
        block22: {
            block23: {
                Holder class_68802;
                LocalPlayer class_7462;
                MobEffectInstance class_12932;
                LocalPlayer ChatTypeDecoration;
                block21: {
                    float f3;
                    block19: {
                        block20: {
                            long l = longValue ^ 0x7FD29A6E1CE8L;
                            settingArray = ElytraFly.getSettingArray_18();
                            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = this;
                            Minecraft class_3102 = Globals.Minecraft;
                            BlockPos class_23383 = class_23382;
                            ClientLevel NarrationElementOutput = class_3102.level;
                            BlockState class_26803 = class_26802;
                            float f4 = f2 = ((BlockBehaviour.class_4971)class_26803).method_26214((BlockGetter)NarrationElementOutput, class_23383);
                            float f5 = -1.0f;
                            if (settingArray != null) {
                                if (f4 == f5) {
                                    return 0.0f;
                                }
                                BlockState class_26804 = class_26802;
                                ItemStack class_17993 = class_17992;
                                float f6 = class_17993.method_7924(class_26804);
                                f5 = f6;
                                f4 = f6;
                            }
                            f = f5;
                            float f7 = f4 - 1.0f;
                            f3 = f7 == 0.0f ? 0 : (f7 > 0.0f ? 1 : -1);
                            if (settingArray == null) break block19;
                            if (f3 <= 0) break block20;
                            ItemStack class_17994 = class_17992;
                            f3 = (float)class_17994.method_7960();
                            if (settingArray == null) break block19;
                            if (f3 != false) break block20;
                            ItemStack class_17995 = class_17992;
                            ResourceKey class_53212 = Enchantments.EFFICIENCY;
                            int n = LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)class_53212, class_17995);
                            f3 = n;
                            int n2 = n;
                            if (settingArray == null) break block19;
                            if (f3 > 0) {
                                int n3 = n2;
                                f += (float)(n3 * n3 + (3 >> 1));
                            }
                        }
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        ChatTypeDecoration = MonsterRoomFeature.player;
                        if (settingArray == null) break block21;
                        LocalPlayer class_7464 = ChatTypeDecoration;
                        f3 = (float)MobEffectUtil.method_5576((LivingEntity)((LivingEntity)class_7464));
                    }
                    if (f3 != false) {
                        Minecraft SaveAllCommand = Globals.Minecraft;
                        LocalPlayer class_7465 = SaveAllCommand.player;
                        f *= 1.0f + (float)(MobEffectUtil.method_5575((LivingEntity)((LivingEntity)class_7465)) + (3 & 5)) * 0.2f;
                    }
                    Minecraft class_3105 = Globals.Minecraft;
                    ChatTypeDecoration = class_3105.player;
                }
                if ((class_12932 = ((LivingEntity)(class_7462 = ChatTypeDecoration)).method_6112(class_68802 = MobEffects.MINING_FATIGUE)) != null) {
                    float f8;
                    MobEffectInstance class_12933 = class_12932;
                    switch (class_12933.method_5578()) {
                        case 0: {
                            f8 = 0.3f;
                            break;
                        }
                        case 1: {
                            f8 = 0.09f;
                            if (settingArray != null) break;
                            break;
                        }
                        case 2: {
                            f8 = 0.0027f;
                            break;
                        }
                        default: {
                            f8 = 8.1E-4f;
                        }
                    }
                    f *= f8;
                }
                Minecraft SaveOffCommand = Globals.Minecraft;
                TagKey class_68622 = FluidTags.WATER;
                LocalPlayer class_7466 = SaveOffCommand.player;
                bl = ((Entity)class_7466).method_5777(class_68622);
                if (settingArray == null) break block22;
                if (!bl) break block23;
                Minecraft SaveOnCommand = Globals.Minecraft;
                LocalPlayer class_7467 = SaveOnCommand.player;
                bl = LootParamsUtil.calcBool_173((LivingEntity)class_7467);
                if (settingArray == null) break block22;
                if (!bl) {
                    f /= 5.0f;
                }
            }
            Minecraft NetherFortressStructure = Globals.Minecraft;
            LocalPlayer class_7468 = NetherFortressStructure.player;
            bl = ((Entity)class_7468).method_24828();
        }
        if (!bl) {
            f /= 5.0f;
        }
        float f9 = f;
        float f10 = f2;
        if (settingArray != null) {
            BlockState class_26805;
            ItemStack class_17996;
            f9 = f9 / f10;
            BlockState class_26806 = class_26802;
            f10 = !((BlockBehaviour.class_4971)class_26806).method_29291() || (class_17996 = class_17992).method_7951(class_26805 = class_26802) ? 30.0f : 100.0f;
        }
        return f9 / f10;
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x518A410A4446L;
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = object2;
        Object object2 = object;
        Object object3 = object = serverboundMovePlayerPacketUtil5;
        ((ServerboundMovePlayerPacketUtil5)object3).BlockPos = null;
        ((ServerboundMovePlayerPacketUtil5)object3).intValue = -1;
        ((ServerboundMovePlayerPacketUtil5)object3).intValue_1 = -1;
    }

    private /* synthetic */ boolean lambda$tryMLGItemRetrieval$2(Block object, BlockState class_26802, BlockPos class_23382, ItemStack class_17992) {
        Object serverboundMovePlayerPacketUtil52;
        long l = longValue ^ 0x66218FFBC899L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = serverboundMovePlayerPacketUtil52;
        serverboundMovePlayerPacketUtil52 = object;
        object = serverboundMovePlayerPacketUtil5;
        boolean bl = serverboundMovePlayerPacketUtil52 instanceof BucketPickup;
        if (settingArray != null) {
            if (bl) {
                ItemStack class_17993 = class_17992;
                serverboundMovePlayerPacketUtil52 = class_17993.method_7909();
                boolean bl2 = serverboundMovePlayerPacketUtil52 instanceof BucketItem;
                if (settingArray != null) {
                    if (bl2 && ((IMixinBucketItem)((BucketItem)serverboundMovePlayerPacketUtil52)).getContent() == Fluids.EMPTY) {
                        return 5 >> 2;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            ItemStack class_17994 = class_17992;
            BlockPos class_23383 = class_23382;
            BlockState class_26803 = class_26802;
            Object object2 = object;
            float f = ((ServerboundMovePlayerPacketUtil5)object2).calcFloat_14(class_26803, class_23383, class_17994) - 1.0f;
            bl = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
        }
        if (settingArray != null) {
            if (bl >= false) {
                return (2 ^ 3) != 0;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x4499D8D33C7DL;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL, priority=-998)
    private void setEventPlayerUpdate(EventPlayerUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private BlockPos getclass_2338() {
        Minecraft class_3102;
        block5: {
            long l = longValue ^ 0x33759A223566L;
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = serverboundMovePlayerPacketUtil52;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer class_7462 = MonsterRoomFeature.player;
            Setting[] settingArray = ElytraFly.getSettingArray_18();
            for (int i = ((Entity)class_7462).method_31478() - (5 >> 2); i > WorldUtils.getMinY(); --i) {
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                Minecraft class_3105 = Globals.Minecraft;
                LocalPlayer class_7464 = class_3105.player;
                ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil52 = new BlockPos(((Entity)ChatTypeDecoration).method_31477(), i, ((Entity)class_7464).method_31479());
                class_3102 = Globals.Minecraft;
                if (settingArray != null) {
                    BlockState class_26802;
                    Minecraft SaveOffCommand = class_3102;
                    ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil53 = serverboundMovePlayerPacketUtil52;
                    ClientLevel NarrationElementOutput = SaveOffCommand.level;
                    BlockState class_26803 = class_26802 = ((Level)NarrationElementOutput).method_8320((BlockPos)serverboundMovePlayerPacketUtil53);
                    boolean bl = ((BlockBehaviour.class_4971)class_26803).method_26215();
                    if (settingArray != null) {
                        if (bl) {
                            if (settingArray != null) continue;
                        }
                        BlockState class_26804 = class_26802;
                        bl = ((BlockBehaviour.class_4971)class_26804).method_26204() instanceof LiquidBlock;
                    }
                    if (bl) {
                        return new BlockPos(serverboundMovePlayerPacketUtil52.method_10263(), serverboundMovePlayerPacketUtil52.method_10264() + (3 >> 1), serverboundMovePlayerPacketUtil52.method_10260());
                    }
                    return serverboundMovePlayerPacketUtil52;
                }
                break block5;
            }
            class_3102 = Globals.Minecraft;
        }
        Minecraft SaveOnCommand = class_3102;
        LocalPlayer class_7465 = SaveOnCommand.player;
        return ((Entity)class_7465).method_24515();
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x4C89333ADF6EL;
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = this;
        this.boolValue_1 = 2 ^ 3;
        serverboundMovePlayerPacketUtil5.BlockPos = null;
        serverboundMovePlayerPacketUtil5.intValue = -1;
        serverboundMovePlayerPacketUtil5.intValue_1 = -1;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x77B8127172C6L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = object2;
                Object object2 = object;
                object = serverboundMovePlayerPacketUtil5;
                bl = ((EventPacket)object2).getPacket() instanceof ClientboundPlayerPositionPacket;
                if (settingArray == null) break block1;
                if (!bl) break block2;
                bl = ((NoFallMode)((Object)((ServerboundMovePlayerPacketUtil5)object).enumSetting.getValue())).equals((Object)NoFallMode.NEW_GRIM);
            }
            if (bl) {
                PlayerUtils.setFallDistance(0.0f);
            }
        }
    }

    @Subscribe(priority=1)
    private void setEventInputTick(EventInputTick object) {
        block1: {
            block3: {
                boolean bl;
                block5: {
                    Setting[] settingArray;
                    block4: {
                        block2: {
                            block0: {
                                long l = longValue ^ 0x206BFF7226B0L;
                                settingArray = ElytraFly.getSettingArray_18();
                                ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = object2;
                                Object object2 = object;
                                object = serverboundMovePlayerPacketUtil5;
                                bl = ((ServerboundMovePlayerPacketUtil5)object).boolValue;
                                if (settingArray == null) break block0;
                                if (!bl) break block1;
                                ((EventInputTick)object2).getInput().release();
                                Minecraft class_3102 = Globals.Minecraft;
                                LocalPlayer class_7462 = class_3102.player;
                                bl = ((Entity)class_7462).method_24828();
                            }
                            if (settingArray == null) break block2;
                            if (bl) break block3;
                            bl = PlayerUtils.isStuck();
                        }
                        if (settingArray == null) break block4;
                        if (bl) break block3;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        bl = ((Entity)ChatTypeDecoration).method_5799();
                    }
                    if (settingArray == null) break block5;
                    if (bl) break block3;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    bl = ((Entity)class_7464).method_5771();
                }
                if (!bl) break block1;
            }
            ((ServerboundMovePlayerPacketUtil5)object).boolValue = 5 >> 3;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doVoid_824() {
        block17: {
            block18: {
                block14: {
                    block15: {
                        block16: {
                            var1_1 = ServerboundMovePlayerPacketUtil5.longValue ^ 91613570921336L;
                            var3_2 = ElytraFly.getSettingArray_18();
                            var4_3 = this;
                            if (var4_3.BlockPos == null) break block14;
                            var9_4 = Globals.Minecraft;
                            var12_5 = var9_4.player;
                            v0 = ((Entity)var12_5).method_24828();
                            if (var3_2 == null) break block15;
                            if (v0) break block16;
                            v0 = PlayerUtils.isStuck();
                            if (var3_2 == null) break block15;
                            if (!v0) break block14;
                        }
                        v1 = var4_3;
                        if (var3_2 == null) break block17;
                        v0 = v1.timer.ticksPassed(5);
                    }
                    if (v0) break block18;
                }
                return;
            }
            v1 = var4_3;
        }
        this = v1.BlockPos;
        var19_6 = Globals.Minecraft;
        var23_7 = this;
        var22_8 = var19_6.level;
        v2 = var5_9 = ((Level)var22_8).method_8320((BlockPos)var23_7);
        if (var3_2 != null) {
            var15_11 = v2;
            if (((BlockBehaviour.class_4971)var15_11).method_26215()) {
                var4_3.BlockPos = null;
                return;
            }
            v2 = var5_9;
        }
        var18_12 = v2;
        var7_13 = ((BlockBehaviour.class_4971)var18_12).method_26204();
        v3 = 3 & 5;
        var5_10 = InventoryUtils.findItem((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$tryMLGItemRetrieval$2(net.minecraft.world.level.block.Block net.minecraft.world.level.block.state.BlockState net.minecraft.core.BlockPos net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)((ServerboundMovePlayerPacketUtil5)var4_3, (Block)var7_13, (BlockState)var5_9, (BlockPos)this), v3, v3);
        v4 = FastBreak.fastBreak.isToggled();
        if (var3_2 != null) {
            if (v4 != 0 && FastBreak.fastBreak.enumSetting_3.getValue() == Mode24.PACKET) {
                2499517647152011421L ^ var1_1;
                var5_10 = InventoryUtils.getSelectedHotbarSlot() + 36;
            }
            v4 = var5_10;
        }
        if (var3_2 != null) {
            2499517647152011421L ^ var1_1;
            if (v4 < 36) {
                var4_3.BlockPos = null;
                return;
            }
            cfr_temp_0 = (double)Vec3Util.calcFloat_3((Vec3i)this) - PlayerUtils.getBlockReach();
            v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        }
        if (v4 > 0) {
            return;
        }
        v5 = var6_14 = RusherHackAPI.getRotationManager();
        v5.updateRotation((BlockPos)this);
        this = v5.getLookRaycast((BlockPos)this);
        if (this.method_17783() == HitResult.class_240.MISS) {
            return;
        }
        2494973732346797960L ^ var1_1;
        var6_14 = var5_10 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        var8_15 = InventoryUtils.getSelectedHotbarSlot();
        if (var6_14 == InteractionHand.MAIN_HAND) {
            2499517647152011421L ^ var1_1;
            InventoryUtils.setHotbarSlot(var5_10 - 36);
        }
        v6 = var7_13 instanceof BucketPickup;
        if (var3_2 == null) ** GOTO lbl96
        if (v6) {
            v7 = var4_3;
            var4_3.intValue_1 = var5_10;
            var4_3.BlockHitResult = this;
        } else {
            v6 = Globals.Minecraft.gameMode.method_2902(this.method_17777(), this.method_17780());
            InventoryUtils.setHotbarSlot(var8_15);
lbl96:
            // 2 sources

            v7 = var4_3;
        }
        v7.BlockPos = null;
    }

    public static void doInt_12(int n, int n2) {
        block3: {
            Minecraft class_3102;
            block2: {
                long l = longValue ^ 0x1C0A80DFB888L;
                int n3 = n;
                n = n2;
                n2 = n3;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                ClickType class_17132 = ClickType.SWAP;
                int n4 = n;
                int n5 = n2;
                int n6 = ((Player)class_7462).containerMenu.containerId;
                MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
                class_6362.method_2906(n6, n5, n4, class_17132, (Player)ChatTypeDecoration);
                Globals.Minecraft.gameMode.method_2927();
                Setting[] settingArray2 = settingArray;
                class_3102 = Globals.Minecraft;
                if (settingArray2 == null) break block2;
                if (class_3102.screen instanceof AbstractContainerScreen) break block3;
                class_3102 = Globals.Minecraft;
            }
            Minecraft class_3105 = class_3102;
            LocalPlayer class_7464 = class_3105.player;
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7465 = SaveOffCommand.player;
            ServerboundContainerClosePacket class_28152 = new ServerboundContainerClosePacket(((Player)class_7465).containerMenu.containerId);
            ClientPacketListener TrapezoidHeight = class_7464.connection;
            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28152);
        }
    }

    private static /* synthetic */ boolean lambda$onPlayerUpdate$1(BlockPos class_23382) {
        long l = longValue ^ 0x59DA98400DF1L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23383 = class_23382;
        ClientLevel NarrationElementOutput = class_3102.level;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        BlockPos class_23384 = class_23382;
        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23383);
        boolean bl = ((BlockBehaviour.class_4971)class_26802).method_26220((BlockGetter)NarrationSupplier, class_23384).method_1110();
        if (settingArray != null) {
            if (!bl) {
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    public ServerboundMovePlayerPacketUtil5() {
        long l = longValue ^ 0x4663BCCE0FD3L;
        long cfr_ignored_0 = 0xA429E2CA57C0B6L ^ l;
        long cfr_ignored_1 = 0x776D90F84A8F71F6L ^ l;
        super("NoFall", "Stops fall damage on some servers", ModuleCategory.MOVEMENT);
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = this;
        long cfr_ignored_2 = 0x1BCB90C7DB369A82L ^ l;
        this.enumSetting = new EnumSetting<NoFallMode>("Mode", NoFallMode.GRIM).onChange(object -> {
            long l = longValue ^ 0x150D60510C52L;
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = object2;
            Object object2 = object;
            object = serverboundMovePlayerPacketUtil5;
            ((ServerboundMovePlayerPacketUtil5)object).boolValue_1 = 2 ^ 3;
        });
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil52 = this;
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil53 = this;
        long cfr_ignored_3 = 0x48B753DC7CC8BA70L ^ l;
        serverboundMovePlayerPacketUtil52.numberSetting = new NumberSetting<Float>("Distance", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil54 = this;
        serverboundMovePlayerPacketUtil52.timer = new Timer();
        serverboundMovePlayerPacketUtil52.intValue_1 = -1;
        this.intValue = -1;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.enumSetting;
        settingArray[3 & 5] = this.numberSetting;
        this.registerSettings(settingArray);
    }

    private float calcFloat_15(BlockState class_26802) {
        float f;
        int n;
        Setting[] settingArray;
        block24: {
            float f2;
            float f3;
            block19: {
                Comparable comparable;
                block25: {
                    block22: {
                        block23: {
                            block20: {
                                block21: {
                                    block17: {
                                        block18: {
                                            block16: {
                                                block14: {
                                                    boolean bl;
                                                    block15: {
                                                        block13: {
                                                            long l = longValue ^ 0x7A7A41F08975L;
                                                            settingArray = ElytraFly.getSettingArray_18();
                                                            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = serverboundMovePlayerPacketUtil52;
                                                            BlockState class_26803 = class_26802;
                                                            if (settingArray != null) {
                                                                BlockState class_26804 = class_26803;
                                                                TagKey class_68622 = BlockTags.FALL_DAMAGE_RESETTING;
                                                                if (((BlockBehaviour.class_4971)class_26804).method_26164(class_68622)) {
                                                                    return 0.0f;
                                                                }
                                                                class_26803 = class_26802;
                                                            }
                                                            BlockState class_26805 = class_26803;
                                                            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil52 = ((BlockBehaviour.class_4971)class_26805).method_26204();
                                                            bl = serverboundMovePlayerPacketUtil52 instanceof PowderSnowBlock;
                                                            if (settingArray == null) break block13;
                                                            if (bl) break block14;
                                                            bl = serverboundMovePlayerPacketUtil52 instanceof SlimeBlock;
                                                        }
                                                        if (settingArray == null) break block15;
                                                        if (!bl) break block16;
                                                        Minecraft class_3102 = Globals.Minecraft;
                                                        LocalPlayer class_7462 = class_3102.player;
                                                        bl = ((Entity)class_7462).method_21750();
                                                    }
                                                    if (bl) break block16;
                                                }
                                                return 0.0f;
                                            }
                                            f3 = Math.max(PlayerUtils.getFallDistance(), 10.0f);
                                            f2 = 1.0f;
                                            n = serverboundMovePlayerPacketUtil52 instanceof BedBlock;
                                            if (settingArray == null) break block17;
                                            if (n == 0) break block18;
                                            f3 *= 0.5f;
                                            if (settingArray != null) break block19;
                                        }
                                        n = serverboundMovePlayerPacketUtil52 instanceof HayBlock;
                                    }
                                    if (settingArray == null) break block20;
                                    if (n == 0) break block21;
                                    f2 = 0.2f;
                                    if (settingArray != null) break block19;
                                }
                                n = serverboundMovePlayerPacketUtil52 instanceof HoneyBlock;
                            }
                            if (settingArray == null) break block22;
                            if (n == 0) break block23;
                            f2 = 0.2f;
                            if (settingArray != null) break block19;
                        }
                        n = serverboundMovePlayerPacketUtil52 instanceof PointedDripstoneBlock;
                    }
                    if (settingArray == null) break block24;
                    if (n == 0) break block19;
                    EnumProperty class_27542 = PointedDripstoneBlock.TIP_DIRECTION;
                    BlockState class_26806 = class_26802;
                    comparable = ((StateHolder)class_26806).method_11654((Property)class_27542);
                    if (settingArray == null) break block25;
                    if (comparable != Direction.UP) break block19;
                    EnumProperty class_27543 = PointedDripstoneBlock.THICKNESS;
                    BlockState class_26807 = class_26802;
                    comparable = ((StateHolder)class_26807).method_11654((Property)class_27543);
                }
                if (comparable == DripstoneThickness.TIP) {
                    f3 += 2.0f;
                    f2 = 2.0f;
                }
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            n = ((IMixinLivingEntity)MonsterRoomFeature.player).invokeCalculateFallDamage(f3, f2);
        }
        float f4 = f = (float)n;
        float f5 = 0.0f;
        if (settingArray != null) {
            if (f4 <= f5) {
                return 0.0f;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = class_3105.player;
            DamageSource class_12822 = ((Entity)ChatTypeDecoration).method_48923().method_48827();
            LocalPlayer class_7464 = SaveAllCommand.player;
            float f6 = LootParamsUtil.calcFloat_19((LivingEntity)class_7464, class_12822);
            f5 = f6;
            f4 = f6;
        }
        float f7 = f5;
        if (settingArray != null) {
            if (f4 > 0.0f) {
                f = CombatRules.method_5497((float)f, (float)f7);
            }
            f4 = f;
        }
        return f4;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(priority=1000)
    private void setEventUpdate(EventUpdate var1_2) {
        var2_5 = ServerboundMovePlayerPacketUtil5.longValue ^ 32830494910126L;
        var4_6 = ElytraFly.getSettingArray_18();
        var5_7 = this;
        v0 = Globals.Minecraft.gameMode.method_2920().method_8388();
        if (var4_6 != null) {
            if (v0 == 0) {
                return;
            }
            v0 = ((NoFallMode)var5_7.enumSetting.getValue()).ordinal();
        }
        switch (v0 ? 1 : 0) {
            case 1: {
                var15_8 = Globals.Minecraft;
                var18_9 = var15_8.player;
                v1 = ((LivingEntity)var18_9).method_6128();
                if (var4_6 == null) ** GOTO lbl20
                if (v1 != 0) ** GOTO lbl21
                v2 = PlayerUtils.getFallDistance();
                if (var4_6 == null) ** GOTO lbl42
                cfr_temp_0 = v2 - ((Float)var5_7.numberSetting.getValue()).floatValue();
                v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
lbl20:
                // 2 sources

                if (v1 >= 0) ** GOTO lbl22
lbl21:
                // 2 sources

                return;
lbl22:
                // 1 sources

                var21_10 = Globals.Minecraft;
                var24_11 = var21_10.player;
                var27_12 = Globals.Minecraft;
                var30_13 = var27_12.player;
                var33_14 = Globals.Minecraft;
                var36_15 = var33_14.player;
                var39_16 = Globals.Minecraft;
                var42_17 = var39_16.player;
                var45_18 = Globals.Minecraft;
                var48_19 = var45_18.player;
                var51_20 = Globals.Minecraft;
                var54_21 = var51_20.player;
                var57_22 = Globals.Minecraft;
                var60_23 = var57_22.player;
                var63_24 = Globals.Minecraft;
                var66_25 = var63_24.player;
                var70_26 = new ServerboundMovePlayerPacket.class_2830(((Entity)var30_13).method_23317(), ((Entity)var36_15).method_23318() + 1.0E-9, ((Entity)var42_17).method_23321(), ((Entity)var48_19).method_36454(), ((Entity)var54_21).method_36455(), ((Entity)var60_23).method_24828(), ((Entity)var66_25).horizontalCollision);
                var69_27 = var24_11.connection;
                ((ClientCommonPacketListenerImpl)var69_27).method_52787((Packet)var70_26);
                v2 = 0.0f;
lbl42:
                // 2 sources

                PlayerUtils.setFallDistance(v2);
                return;
            }
            case 5: {
                v3 = var5_7;
                v4 = v3;
                v3.intValue_1 = -1;
                v3.doVoid_824();
                if (var4_6 == null) ** GOTO lbl87
                if (v4.intValue == -1) ** GOTO lbl86
                v4 = var5_7;
                if (var4_6 == null) ** GOTO lbl87
                if (v4.BlockPos != null) ** GOTO lbl86
                v4 = var5_7;
                if (var4_6 == null) ** GOTO lbl87
                if (!v4.timer.ticksPassed(5)) ** GOTO lbl86
                v5 = var5_7;
                if (var4_6 == null) ** GOTO lbl76
                2499599528617151819L ^ var2_5;
                if (v5.intValue < 36) {
                    v6 = var5_7;
                    v7 = v6;
                    ServerboundMovePlayerPacketUtil5.doInt_12(v6.intValue, InventoryUtils.getSelectedHotbarSlot());
                } else {
                    v5 = var5_7;
lbl76:
                    // 2 sources

                    v7 = v5;
                    2499599528617151819L ^ var2_5;
                    InventoryUtils.setHotbarSlot(v5.intValue - 36);
                }
                v7.intValue = -1;
lbl86:
                // 4 sources

                v4 = var5_7;
lbl87:
                // 4 sources

                var73_28 = net.minecraft.world.level.block.Blocks.OBSIDIAN;
                var77_29 = var73_28.method_9564();
                var76_30 = v4;
                var1_3 = var76_30.calcFloat_15(var77_29);
                var7_31 = null;
                var10_32 = 0.0f;
                var80_33 = Globals.Minecraft;
                var83_34 = var80_33.player;
                v8 = var0_1 = ((Entity)var83_34).method_31478() - (3 >> 1);
                while (v8 > WorldUtils.getMinY()) {
                    var86_42 = Globals.Minecraft;
                    var89_43 = var86_42.player;
                    var92_44 = Globals.Minecraft;
                    var95_45 = var92_44.player;
                    var8_38 = ((Entity)var89_43).method_73189().method_1019(((Entity)var95_45).method_18798());
                    var9_40 = new BlockPos(Mth.method_15357((double)var8_38.x), var0_1, Mth.method_15357((double)var8_38.z));
                    var166_48 = Globals.Minecraft;
                    var170_52 = var9_40;
                    var169_51 = var166_48.level;
                    var98_46 = var6_35 = ((Level)var169_51).method_8320(var170_52);
                    v8 = (int)((BlockBehaviour.class_4971)var98_46).method_26215();
                    if (var4_6 == null) continue;
                    if (v8 != 0) ** GOTO lbl129
                    var173_53 = Globals.Minecraft;
                    var103_50 = var9_40;
                    var102_49 = var173_53.level;
                    var101_47 = var6_35;
                    v9 = ((BlockBehaviour.class_4971)var101_47).method_26220((BlockGetter)var102_49, var103_50).method_1110();
                    if (var4_6 == null) ** GOTO lbl122
                    if (!v9) ** GOTO lbl123
                    v10 = var9_40.method_10074();
                    if (var4_6 == null) ** GOTO lbl124
                    v9 = WorldUtils.isReplaceble(v10);
lbl122:
                    // 2 sources

                    if (v9 && var4_6 != null) ** GOTO lbl129
lbl123:
                    // 2 sources

                    v10 = var9_40.method_10084();
lbl124:
                    // 2 sources

                    v11 = var7_31 = v10;
                    var107_54 = var6_35;
                    var106_55 = var5_7;
                    var10_32 = var106_55.calcFloat_15(var107_54);
                    ** GOTO lbl132
lbl129:
                    // 2 sources

                    v8 = --var0_1;
                }
                v11 = var7_31;
lbl132:
                // 2 sources

                if (v11 == null) {
                    return;
                }
                var0_1 = -1;
                var8_39 = var10_32;
                2494892959100783198L ^ var2_5;
                var9_41 = 5 >> 3;
                v12 = var6_36 = 45;
                while (true) {
                    4051744568190335122L ^ var2_5;
                    if (v12 < 9) break;
                    v13 = var6_36;
                    4931792042720154804L ^ var2_5;
                    v14 = 35;
                    if (var4_6 == null) ** GOTO lbl269
                    if (var4_6 == null) ** GOTO lbl167
                    if (v13 != v14) ** GOTO lbl170
                    v15 = var0_1;
                    if (var4_6 == null) ** GOTO lbl221
                    v16 = -1;
lbl167:
                    // 2 sources

                    if (v15 == v16) ** GOTO lbl170
                    v15 = var9_41;
                    ** GOTO lbl221
lbl170:
                    // 2 sources

                    var110_71 = Globals.Minecraft;
                    var113_72 = var110_71.player;
                    var116_73 = ((Player)var113_72).inventoryMenu.method_7611(var6_36);
                    var11_61 = var116_73.method_7677();
                    var119_74 = var11_61;
                    if (var119_74.method_7960() && var4_6 != null) ** GOTO lbl218
                    var123_76 = var11_61;
                    var122_75 = var5_7;
                    var12_63 = var122_75.calcFloat_16(var123_76);
                    v12 = var12_63 == var8_39 ? 0 : (var12_63 < var8_39 ? -1 : 1);
                    if (var4_6 == null) ** GOTO lbl213
                    if (v12 > 0) ** GOTO lbl212
                    var126_77 = var11_61;
                    var14_65 = var126_77.method_7909();
                    v17 = var14_65 instanceof BlockItem;
                    if (var4_6 == null) ** GOTO lbl210
                    if (v17 == 0) ** GOTO lbl209
                    var13_64 = (BlockItem)var14_65;
                    cfr_temp_1 = PlayerUtils.getFallDistance() - ((Float)var5_7.numberSetting.getValue()).floatValue();
                    v17 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                    if (var4_6 == null) ** GOTO lbl210
                    if (v17 < 0) ** GOTO lbl209
                    var129_56 = var13_64;
                    var132_57 = var129_56.method_7711();
                    var176_66 = Globals.Minecraft;
                    var137_60 = var7_31;
                    var136_59 = var176_66.level;
                    var135_58 = var132_57.method_9564();
                    var14_65 = ((BlockBehaviour.class_4971)var135_58).method_26220((BlockGetter)var136_59, var137_60);
                    v12 = (int)var14_65.method_1110();
                    if (var4_6 == null) continue;
                    if (v12 != 0) ** GOTO lbl218
                    var179_67 = Globals.Minecraft;
                    var184_70 = var14_65.method_1096((double)var7_31.method_10263(), (double)var7_31.method_10264(), (double)var7_31.method_10260());
                    var183_69 = null;
                    var182_68 = var179_67.level;
                    v17 = (int)((CommonLevelAccessor)var182_68).method_8611((Entity)var183_69, var184_70);
                    if (var4_6 == null) ** GOTO lbl210
                    if (v17 == 0 && var4_6 != null) ** GOTO lbl218
lbl209:
                    // 3 sources

                    v17 = var6_36;
lbl210:
                    // 4 sources

                    var0_1 = v17;
                    var8_39 = var12_63;
lbl212:
                    // 2 sources

                    v12 = var12_63 == var1_3 ? 0 : (var12_63 < var1_3 ? -1 : 1);
lbl213:
                    // 2 sources

                    if (var4_6 == null) continue;
                    if (v12 < 0) {
                        3 >> 1;
                    }
lbl218:
                    // 6 sources

                    v12 = --var6_36;
                }
                v15 = var9_41;
lbl221:
                // 3 sources

                if (v15 != 0) ** GOTO lbl231
                v18 = var5_7.boolValue_1;
                if (var4_6 == null) ** GOTO lbl236
                if (v18) {
                    3000373747829877635L ^ var2_5;
                    var5_7.sendNotification(NotificationType.ERROR, "You have no items to prevent fall damage in your inventory!");
                }
lbl231:
                // 4 sources

                var5_7.boolValue_1 = 5 >> 3;
                if (var4_6 == null) ** GOTO lbl244
                var140_78 = Globals.Minecraft;
                var143_79 = var140_78.player;
                v18 = ((LivingEntity)var143_79).method_6128();
lbl236:
                // 2 sources

                if (v18) ** GOTO lbl243
                cfr_temp_2 = PlayerUtils.getFallDistance() - ((Float)var5_7.numberSetting.getValue()).floatValue();
                v19 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                if (var4_6 == null) ** GOTO lbl246
                if (v19 >= 0) ** GOTO lbl245
lbl243:
                // 2 sources

                var5_7.boolValue = 5 >> 3;
lbl244:
                // 2 sources

                return;
lbl245:
                // 1 sources

                v19 = var10_32 == var1_3 ? 0 : (var10_32 < var1_3 ? -1 : 1);
lbl246:
                // 2 sources

                if (var4_6 == null) ** GOTO lbl260
                if (v19 < 0) {
                    var5_7.boolValue = 3 >> 1;
                    return;
                }
                v20 = var5_7;
                if (var4_6 == null) ** GOTO lbl263
                5638302938835546982L ^ var2_5;
                v19 = (float)v20.timer.ticksPassed(100);
lbl260:
                // 2 sources

                if (v19 != false) {
                    var5_7.BlockPos = null;
                }
                v20 = var5_7;
lbl263:
                // 2 sources

                if (v20.BlockPos != null) {
                    return;
                }
                v13 = var0_1;
                v14 = -1;
lbl269:
                // 2 sources

                if (v13 == v14) {
                    return;
                }
                var146_80 = Globals.Minecraft;
                var149_81 = var146_80.player;
                var152_82 = ((Player)var149_81).inventoryMenu.method_7611(var0_1);
                var155_83 = var152_82.method_7677();
                v21 = var6_37 = var155_83.method_7909();
                if (var4_6 == null) ** GOTO lbl279
                if (!(v21 instanceof BlockItem)) ** GOTO lbl286
                v21 = var6_37;
lbl279:
                // 2 sources

                if ((var158_84 = (var11_61 = (BlockItem)v21)).method_7711() == net.minecraft.world.level.block.Blocks.SLIME_BLOCK) {
                    var161_85 = Globals.Minecraft;
                    var165_86 = 3 ^ 3;
                    var164_87 = var161_85.player;
                    ((Entity)var164_87).method_5660(var165_86);
                }
lbl286:
                // 4 sources

                var11_62 = PlayerUtils.getBlockReach() + 3.0;
                v22 = var5_7;
                var191_88 = var11_62;
                var190_89 = 3 >> 1;
                var189_90 = var190_89;
                var188_91 = Shapes.method_1073();
                var187_92 = var7_31;
                var5_7.BlockHitResult = HolderUtil.calcclass_3965_12(var187_92, var188_91, var189_90, var190_89, var191_88);
                if (var4_6 != null) {
                    if (v22.BlockHitResult == null) {
                        return;
                    }
                    v22 = var5_7;
                }
                v22.boolValue = 4 ^ 5;
                var13_64 = (ServerboundMovePlayerPacketManager)RusherHackAPI.getRotationManager();
                v23 = var5_7;
                var13_64.updateRotation(v23.BlockHitResult, 180.0f);
                cfr_temp_3 = (double)Vec3Util.calcFloat(v23.BlockHitResult.method_17784()) - PlayerUtils.getBlockReach();
                v24 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                if (var4_6 != null) {
                    if (v24 > 0) {
                        return;
                    }
                    v24 = (double)(var6_37 instanceof BucketItem);
                }
                v25 = var13_64;
                if (v24 != false) {
                    v26 = var13_64;
                    v27 = v25.calcclass_3965(var5_7.BlockHitResult.method_17777(), v26.floatValue_7, v26.floatValue_3);
                } else {
                    v27 = var14_65 = v25.getLookRaycast(var5_7.BlockHitResult.method_17777());
                }
                if (var14_65.method_17783() == HitResult.class_240.MISS) {
                    return;
                }
                2494892959100783198L ^ var2_5;
                v28 = var1_4 = var0_1 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                if (var1_4 != InteractionHand.MAIN_HAND) ** GOTO lbl379
                v29 = var5_7.intValue;
                v30 = -1;
                if (var4_6 == null) ** GOTO lbl362
                if (v29 != v30) ** GOTO lbl355
                v31 = var0_1;
                2499599528617151819L ^ var2_5;
                v32 = 36;
                if (var4_6 == null) ** GOTO lbl353
                if (v31 < v32) {
                    v33 = var0_1;
                } else {
                    v31 = InventoryUtils.getSelectedHotbarSlot();
                    2499599528617151819L ^ var2_5;
                    v32 = 36;
lbl353:
                    // 2 sources

                    v33 = v31 + v32;
                }
                var5_7.intValue = v33;
lbl355:
                // 2 sources

                v29 = var0_1;
                2499599528617151819L ^ var2_5;
                v30 = 36;
lbl362:
                // 2 sources

                if (var4_6 != null) {
                    if (v29 < v30) {
                        ServerboundMovePlayerPacketUtil5.doInt_12(var0_1, InventoryUtils.getSelectedHotbarSlot());
                        2499599528617151819L ^ var2_5;
                        var0_1 = InventoryUtils.getSelectedHotbarSlot() + 36;
                    }
                    v29 = var0_1;
                    2499599528617151819L ^ var2_5;
                    v30 = 36;
                }
                InventoryUtils.setHotbarSlot(v29 - v30);
lbl379:
                // 2 sources

                if (!(var6_37 instanceof BucketItem)) {
                    v34 = var5_7;
                    var197_93 = 4 ^ 5;
                    var196_94 = var1_4;
                    var195_95 = var14_65;
                    HolderUtil.calcBool_163((BlockHitResult)var195_95, var196_94, var197_93);
                } else {
                    v34 = var5_7;
                    var5_7.intValue_1 = var0_1;
                }
                v34.boolValue = true;
                var5_7.BlockPos = var7_31;
                var5_7.timer.reset();
            }
        }
    }

    private float calcFloat_16(ItemStack class_17992) {
        block13: {
            Holder class_68802;
            LocalPlayer class_7462;
            ItemStack class_17993;
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5;
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil52;
            Setting[] settingArray;
            block14: {
                boolean bl;
                block11: {
                    block12: {
                        long l = longValue ^ 0x23D4DDB53851L;
                        settingArray = ElytraFly.getSettingArray_18();
                        serverboundMovePlayerPacketUtil52 = serverboundMovePlayerPacketUtil5;
                        ItemStack class_17994 = class_17992;
                        class_17992 = class_17994.method_7909();
                        bl = class_17992 instanceof BucketItem;
                        if (settingArray == null) break block11;
                        if (!bl) break block12;
                        serverboundMovePlayerPacketUtil5 = ((IMixinBucketItem)((BucketItem)class_17992)).getContent();
                        Object object = serverboundMovePlayerPacketUtil5;
                        FlowingFluid class_36092 = Fluids.WATER;
                        if (settingArray != null) {
                            if (object == class_36092 && !Dimension.NETHER.isLoaded()) {
                                return 0.0f;
                            }
                            object = serverboundMovePlayerPacketUtil5;
                            class_36092 = Fluids.LAVA;
                        }
                        if (object == class_36092) {
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = class_3102.player;
                            Holder class_68803 = MobEffects.FIRE_RESISTANCE;
                            if (((LivingEntity)ChatTypeDecoration).method_6059(class_68803)) {
                                return 0.0f;
                            }
                        }
                        break block13;
                    }
                    class_17993 = class_17992;
                    if (settingArray == null) break block14;
                    bl = class_17993 instanceof BlockItem;
                }
                if (!bl) break block13;
                class_17993 = class_17992;
            }
            BlockItem class_17472 = (BlockItem)class_17993;
            serverboundMovePlayerPacketUtil5 = class_17472.method_7711();
            Object object = serverboundMovePlayerPacketUtil5;
            if (settingArray != null) {
                Block class_22482 = object;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                BlockPos class_23382 = net.minecraft.core.BlockPos.ZERO;
                ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
                BlockState class_26802 = class_22482.method_9564();
                if (((BlockBehaviour.class_4971)class_26802).method_26220((BlockGetter)NarrationElementOutput, class_23382).method_1110()) {
                    return 999.0f;
                }
                object = serverboundMovePlayerPacketUtil5;
            }
            if (object == net.minecraft.world.level.block.Blocks.SLIME_BLOCK) {
                return 0.1f;
            }
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil53 = serverboundMovePlayerPacketUtil5;
            BlockState class_26803 = ((Block)serverboundMovePlayerPacketUtil53).method_9564();
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil54 = serverboundMovePlayerPacketUtil52;
            Minecraft SaveAllCommand = Globals.Minecraft;
            return serverboundMovePlayerPacketUtil54.calcFloat_15(class_26803) + (((LivingEntity)(class_7462 = SaveAllCommand.player)).method_6059(class_68802 = MobEffects.JUMP_BOOST) ? 0.1f : 0.0f);
        }
        return 999.0f;
    }

    private boolean isEnabled_1718() {
        int n;
        block3: {
            int n2;
            long l = longValue ^ 0x121E8F922FFDL;
            Setting[] settingArray = ElytraFly.getSettingArray_18();
            ServerboundMovePlayerPacketUtil5 serverboundMovePlayerPacketUtil5 = this;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            n = n2 = ((Entity)class_7462).method_31478() - (2 ^ 3);
            while (n > WorldUtils.getMinY()) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveAllCommand.player;
                BlockPos class_23382 = new BlockPos(((Entity)ChatTypeDecoration).method_31477(), n2, ((Entity)class_7464).method_31479());
                Minecraft class_3105 = Globals.Minecraft;
                BlockPos class_23383 = class_23382;
                ClientLevel NarrationElementOutput = class_3105.level;
                BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23383);
                n = ((BlockBehaviour.class_4971)class_26802).method_26215() ? 1 : 0;
                if (settingArray != null) {
                    if (settingArray == null) continue;
                    if (n == 0) {
                        return (2 ^ 3) != 0;
                    }
                    n = --n2;
                    continue;
                }
                break block3;
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ServerboundMovePlayerPacketUtil5.longValue = VectorUtil.calcUtil3_2(8103758849572068435L, -9121007331744733788L, MethodHandles.lookup().lookupClass()).calcLong_10(226869773096230L);
                        ServerboundMovePlayerPacketUtil5.listOfObject = new Object[294];
                        ServerboundMovePlayerPacketUtil5.listOfString_2 = new String[294];
                        ServerboundMovePlayerPacketUtil5.doVoid_825();
                        ServerboundMovePlayerPacketUtil5.map = new HashMap<K, V>(13);
                        var11 = ServerboundMovePlayerPacketUtil5.longValue ^ 102081511347641L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u0084\u0018\u0089\u0098\u0018I\u00caG\u0088\u00c3;\u0002;m@\u00f8\u0018\u00e8\u00e1\u00b7f\u00c8\u00b3g\u009f~Q\u0002P\u008a\u00be\u00e7\u0087\u0004\u00b0K+@\u0086:k\u00d5\u00f4\u000ee{\u0095\u0094\u00a2\u00f3\\F\u00d6\u009am\u00f3\u00ea(\u00d9\u00fe\u00baM\u00d13U\u0016\u0012\u00db\u0080\u00be\u008f\u00f5\u00ca\u00fa\u00a7z\u00bd|\u009b#\u00ecF2O\u00f8\u00a6\u001d\u00e6\u00f6GT\u00b1K=\u00a5\u00d8 \u00a8\u00f8\u009b\u0015\r\u00d5o;\u0091\u00b0\u00e3q$\u0089\u00f5\u00ec\u000f\u009dc\u00e0\u00f0\u0093\u00b4\u00f7\u008e\u00b5?q\u000e*\u0081B@\u00f2\u007fWb\u0099N\u008a\u00f47\u00eafYD\u001c\u00b9\u008a>}\u000e\u00f9+D2\n\u00ea\u0005H5\u00c0\u00da\u0099U\u00d6\u001b\u00cd-\u00e8P\u001aR\u00c9\u00a7F\u00f3\u00fe\u0012\u001e\u008c\u0081(YQ\u00a4D\\S\u00a0\u0007\u00ba\u008c\u00b4g\u0010\u00a3";
                        var19_6 = "\u0084\u0018\u0089\u0098\u0018I\u00caG\u0088\u00c3;\u0002;m@\u00f8\u0018\u00e8\u00e1\u00b7f\u00c8\u00b3g\u009f~Q\u0002P\u008a\u00be\u00e7\u0087\u0004\u00b0K+@\u0086:k\u00d5\u00f4\u000ee{\u0095\u0094\u00a2\u00f3\\F\u00d6\u009am\u00f3\u00ea(\u00d9\u00fe\u00baM\u00d13U\u0016\u0012\u00db\u0080\u00be\u008f\u00f5\u00ca\u00fa\u00a7z\u00bd|\u009b#\u00ecF2O\u00f8\u00a6\u001d\u00e6\u00f6GT\u00b1K=\u00a5\u00d8 \u00a8\u00f8\u009b\u0015\r\u00d5o;\u0091\u00b0\u00e3q$\u0089\u00f5\u00ec\u000f\u009dc\u00e0\u00f0\u0093\u00b4\u00f7\u008e\u00b5?q\u000e*\u0081B@\u00f2\u007fWb\u0099N\u008a\u00f47\u00eafYD\u001c\u00b9\u008a>}\u000e\u00f9+D2\n\u00ea\u0005H5\u00c0\u00da\u0099U\u00d6\u001b\u00cd-\u00e8P\u001aR\u00c9\u00a7F\u00f3\u00fe\u0012\u001e\u008c\u0081(YQ\u00a4D\\S\u00a0\u0007\u00ba\u008c\u00b4g\u0010\u00a3".length();
                        var16_7 = 96;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil5.calcString_796(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d7o\u0019\u008aV/N\u00cd\u00e7a\u00cd\u00138\u00ad\u00d1\u00a4\u0010\u00d2xI\u0014\u00867S\u00a1b:\u0083*\u00a1\u00dfQ\u00c7";
                            var19_6 = "\u00d7o\u0019\u008aV/N\u00cd\u00e7a\u00cd\u00138\u00ad\u00d1\u00a4\u0010\u00d2xI\u0014\u00867S\u00a1b:\u0083*\u00a1\u00dfQ\u00c7".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil5.calcString_796(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                ServerboundMovePlayerPacketUtil5.listOfString = var20_3;
                ServerboundMovePlayerPacketUtil5.listOfString_1 = new String[5];
                ServerboundMovePlayerPacketUtil5.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "\u00e5\u00b7\u0083\u00cb\u008dw\u0017M2_\u001b\u00f2I\u00e2+\u00b1\u00ca\u00e6\u00fd\u00b2\u00e3\u00f4\u00dfB\u00f7\u0096\u00d2\u0097\u00f0+N\u00b7R\u00fb\u00fa\u0088H\u00fa\u00b5\u0095";
                var5_15 = "\u00e5\u00b7\u0083\u00cb\u008dw\u0017M2_\u001b\u00f2I\u00e2+\u00b1\u00ca\u00e6\u00fd\u00b2\u00e3\u00f4\u00dfB\u00f7\u0096\u00d2\u0097\u00f0+N\u00b7R\u00fb\u00fa\u0088H\u00fa\u00b5\u0095".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "TS\u00b7\r.\u008f\u00cd\u008bHJ\u00bc\u0096\u001b\u00f1C\u00d7";
                    var5_15 = "TS\u00b7\r.\u008f\u00cd\u008bHJ\u00bc\u0096\u001b\u00f1C\u00d7".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        ServerboundMovePlayerPacketUtil5.listOfLong = var6_12;
        ServerboundMovePlayerPacketUtil5.listOfInteger = new Integer[7];
        ServerboundMovePlayerPacketUtil5.listOfString_2[1] = "java/lang/Double";
        ServerboundMovePlayerPacketUtil5.listOfString_2[10] = "java/lang/Boolean";
        ServerboundMovePlayerPacketUtil5.listOfString_2[14] = "java/lang/Integer";
        ServerboundMovePlayerPacketUtil5.listOfString_2[15] = "java/lang/Void";
        ServerboundMovePlayerPacketUtil5.listOfString_2[22] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_388(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_796(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String calcString_797(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x20;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            ServerboundMovePlayerPacketUtil5.listOfString_1[n2] = ServerboundMovePlayerPacketUtil5.calcString_796(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1012(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundMovePlayerPacketUtil5.calcString_797(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1149(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1007(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7E13;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ServerboundMovePlayerPacketUtil5.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1008(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundMovePlayerPacketUtil5.calcInt_1007(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1150(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1009(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 31;
            case 2 -> 8;
            case 3 -> 44;
            case 4 -> 28;
            case 5 -> 37;
            case 6 -> 54;
            case 7 -> 42;
            case 8 -> 56;
            case 9 -> 14;
            case 10 -> 6;
            case 11 -> 29;
            case 12 -> 51;
            case 13 -> 36;
            case 14 -> 55;
            case 15 -> 49;
            case 16 -> 23;
            case 17 -> 47;
            case 18 -> 16;
            case 19 -> 11;
            case 20 -> 58;
            case 21 -> 19;
            case 22 -> 4;
            case 23 -> 59;
            case 24 -> 1;
            case 25 -> 7;
            case 26 -> 0;
            case 27 -> 2;
            case 28 -> 18;
            case 29 -> 10;
            case 30 -> 39;
            case 31 -> 32;
            case 32 -> 5;
            case 33 -> 12;
            case 34 -> 52;
            case 35 -> 9;
            case 36 -> 3;
            case 37 -> 48;
            case 38 -> 22;
            case 39 -> 46;
            case 40 -> 45;
            case 41 -> 33;
            case 42 -> 15;
            case 43 -> 35;
            case 44 -> 63;
            case 45 -> 41;
            case 46 -> 57;
            case 47 -> 38;
            case 48 -> 53;
            case 49 -> 25;
            case 50 -> 50;
            case 51 -> 61;
            case 52 -> 27;
            case 53 -> 20;
            case 54 -> 21;
            case 55 -> 62;
            case 56 -> 13;
            case 57 -> 24;
            case 58 -> 43;
            case 59 -> 34;
            case 60 -> 26;
            case 61 -> 40;
            case 62 -> 60;
            default -> 17;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        ServerboundMovePlayerPacketUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_825() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0000\u001b\u000eC\u0011\u0002\u0000\u001b\u0019\u001f\u001d\r\u001aP\u0019\u0001\u001d\u0018\u001d!HYO";
        objectArray[1] = Double.TYPE;
        ServerboundMovePlayerPacketUtil5.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = "\u000eMu\u0018F\u000e\u000eMbDJ\u0001\u0014\u0006bZJ\u0014\u0013w6\u0002\u001d";
        objectArray[3] = "\u000e-[\u0013u1\u00127YOo%\u00024\u0012^k-\u00041H\u0013n)\u00113\u0012\u03d3";
        objectArray[4] = "^~I^uk^~^\u0002ydD5^\u001cyqCD\u000eI.7";
        objectArray[5] = "hK&HF\u0010hK1\u0014J\u001fr\u00001\nJ\nuq`U\u0012]eB3\u0015X&4\u001ab";
        objectArray[6] = "\u0001 |\u001bh%\u001d:~Gr1\r95Vu\"\u000b|~C\u007f>\u001a|hA{7\u000b|HA{7\u000b";
        objectArray[7] = "yJCV\u0005vePA\n\u001fbuS\n\u001b\u001bjsVPV\u0431";
        objectArray[8] = "$<\u0019e\u001fE$<\u000e9\u0013J>w\u000e'\u0013_9\u0006^rG\u0015";
        objectArray[9] = "<N=y0\u0002\"F'6x\u00028L?qq\u0019x\u007f9}z\u001e5N?}";
        objectArray[10] = Boolean.TYPE;
        ServerboundMovePlayerPacketUtil5.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "\u0004T\u000bH~P\u0018N\t\u0014dD\bMB\u0005cW\u000e\b\u001f\u0003xQ\u0002H\u000bH_@\u001fR\u0005\bk";
        objectArray[12] = "E7QR?{N8@\u001d^uE3DG";
        objectArray[13] = "nJixLlrPk$VxbS 5RpdVzx_ih\u0016{\"Wur\u0016G8H|oLa$GLuQb%";
        objectArray[14] = Integer.TYPE;
        ServerboundMovePlayerPacketUtil5.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = Void.TYPE;
        ServerboundMovePlayerPacketUtil5.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "\u001f>V\u0017\u0013I\u001f>AK\u001fF\u0005uAU\u001fS\u0002\u0004\u0011\bN";
        objectArray[17] = "Yi/\u001bp0Yi8G|?C\"8Y|*DSm\u0006+";
        objectArray[18] = "Ul`,'zUlwp+uO'wn+`HV%4\u007f$";
        objectArray[19] = "g\u000b+?f$g\u000b<cj+}@<}j>z1n#=u";
        objectArray[20] = "\t\u0010c=\u0015]\t\u0010ta\u0019R\u0013[t\u007f\u0019G\u0014*&!N\r";
        objectArray[21] = "Y\u007fV_P\u001dEeT\u0003J\tUf\u001f\u0012N\u0001ScE_C\u0018_#D\u0005K\u0004E#a\u001dC\u0011S\u007fd\u0005K\u0004E";
        objectArray[22] = Float.TYPE;
        ServerboundMovePlayerPacketUtil5.listOfString_2[22] = "java/lang/Float";
        objectArray[23] = "\u001b*wQSR\u001b*`\r_]\u0001a`\u0013_H\u0006\u00105L\n";
        objectArray[24] = "\u0017W&d#k\u0017W18/d\r\u001c1&/q\nm`\u007fw4";
        objectArray[25] = "\u0006Muk9 \u0006Mb75/\u001c\u0006b)5:\u001bw3vgq";
        objectArray[26] = "f\tc\u000f\u0001.z\u0013aS\u001b:j\u0010*B\u001f2l\u0015p\u000f\u001a6y\u0017*\u0100";
        objectArray[27] = "'~\\\u0007\u0006.,qMHn.\"~^";
        objectArray[28] = "\u0011\u001fU~O\\\u0011\u001fB\"CS\u000bTB<CF\f%\u0010i\u0011\u0001";
        objectArray[29] = "E\u0007\u0006\u00108?Y\u001d\u0004L\"+I\u001eO]&#O\u001b\u0015\u0010+:C[\u0012G9>O\u0018Ow\u0018%^\u0014\u0015W%$g\u0014\u000f_-/X";
        objectArray[30] = "\u001f\u0003\u0019\u0012\u0005U\u001f\u0003\u000eN\tZ\u0005H\u000eP\tO\u00029^\u0005]\u0005U\u0005\u0001]\u001bO.TY\u000e";
        objectArray[31] = ",.\u0016aWY04\u0014=MM 7_,J^&r\u0002*QX*2\u0016a`B61\"*QX*2\u0016";
        objectArray[32] = "r\u001eQ\"_Wn\u0004S~EC~\u0007\u0018oAKx\u0002B\"LRtBSzHLi\u001f\u0018|ACd\tD\"hTx\u0002B\\ACd\tDY]F|\u0018S";
        objectArray[33] = "\u001b\u0018\u001a 'J\u0007\u0002\u0018|=^\u0017\u0001Sm9V\u0011\u0004\t <R\u0004\u0006S\u02ab";
        objectArray[34] = ">h";
        objectArray[35] = "L\u0019\r\n?]P\u0003\u000fV%I@\u0000DG!AF\u0005\u001e\n,XJE8Q>@F\u0019\"E.Cb;#";
        objectArray[36] = "mScBVxmSt\u001eZww\u0018t\u0000Zbpi%_\u000e!";
        objectArray[37] = "\u0014kV/\u001fk\u0014kAs\u0013d\u000e Am\u0013q\tQ\u00118G;^mN`\u0001q%=\u001b7B";
        objectArray[38] = "A&\u000ex?F]<\f$%RM?G5!ZK:\u001dx$^^8G\u0126";
        objectArray[39] = "VC-b@B\u007fz1xB\u001een!{\t\u000fb}'>T\ty{+~@B^j6dN\u0002j4";
        objectArray[40] = "vGD\"\u0012\u0007vGS~\u001e\bl\fS`\u001e\u001dk}\u00019N";
        objectArray[41] = "~\u00178SoOb\r:\u000fu[r\u000eq\u001erHtK,\u0018iNx\u000b8SSO|\u0007:\u000fN_e\u00116\u0013z";
        objectArray[42] = "\u007fdUwN'c~W+T3s}\u001c:P;uxFw]\"y8u5S0qzA";
        objectArray[43] = "\u0019yZ\\\u0004l\u0005cX\u0000\u001ex\u0015`\u0013\u0011\u001ap\u0013eI\\\u0017i\u001f%X\u0004\u0013w\u0002x\u0013\u001c\u0013m\u0001dO\u0019X\\\u0000nS\u0006&x\u0015`X\u0006";
        objectArray[44] = "|?' B\u0011b7=o\n\u0011x=%(\u0003\n8\u001d>/\u001f\u0011{;#";
        objectArray[45] = "E>K,9wY$Ip#cI'\u0002a'kO\"X,\"oZ \u0002p.lN)^,\u0152";
        objectArray[46] = "S\u0001$LKUX\u000e5\u00036MK\t<J";
        objectArray[47] = "^tr\u001d.gBnpA4sRm;P0{Tha\u001d=bX(sV=fDtp\u001d1}UsyVr_^b`_9QPrpT3`H";
        objectArray[48] = "@k#>pE\\q!bjQLrjsnYJw0>c@F7\"ucDZk!>o_Kl(u,}@}1|g";
        objectArray[49] = "N\u0018/P\u0004+g!3J\u0006w}5#IMfz&%\f\u0010`a )L\u0004+F14V\nkro";
        objectArray[50] = "4\b9SVW(\u0012;\u000fLC8\u0011p\u001eHK>\u0014*SER2T8\u0018EV.\b;SGM6\u0017?\u0013@\f:\b9SaL8\u0012?\u0013Pp>\u001c;\u000fAL8\u001f";
        objectArray[51] = "v\u0016@_vxv\u0016W\u0003zwl]W\u001dzbk,\u0005F*\"";
        objectArray[52] = "L+&x|sL+1$p|V`1:piQ\u0011ca!)";
        objectArray[53] = "qn\u0012o<oqn\u000530`k%\u0005-0ulTRrf";
        objectArray[54] = "\u001b1S\u0018\u0014\u000e\u0007+QD\u000e\u001a\u0017(\u001aU\n\u0012\u0011-@\u0018\u0110";
        objectArray[55] = "\u0002\r\u0018G\u0007L\u0002\r\u000f\u001b\u000bC\u0018F\u000f\u0005\u000bV\u001f7]ZZ\u001c";
        objectArray[56] = "a/{(#\u001ca/lt/\u0013{dlj/\u0006|\u00159>vE";
        objectArray[57] = "H8q\u0002;qH8f^7~Rsf@7kU\u00024\u001eo+";
        objectArray[58] = "?7<\u0014\u001c\r?7+H\u0010\u0002%|+V\u0010\u0017\"\r{\u000eIR";
        objectArray[59] = "<1&\u0019_\u000e<11ES\u0001&z1[S\u0014!\u000bd\u000f\u0004U";
        objectArray[60] = "\u0001\f}e\t:\u0001\fj9\u00055\u001bGj'\u0005 \u001c68|]j";
        objectArray[61] = "fo\rG\u001b\u0018fo\u001a\u001b\u0017\u0017|$\u001a\u0005\u0017\u0002{UK_NA";
        objectArray[62] = "t\t7\"&St\t ~*\\nB `*Ii3r>r\b";
        objectArray[63] = "\u0005\u001eNbU6\u0005\u001eY>Y9\u001fUY Y,\u0018$\u000b~\u0001k";
        objectArray[64] = "\u0019o\u0006?My\u0019o\u0011cAv\u0003$\u0011}Ac\u0004UD\"\u0018";
        objectArray[65] = "*W^M/w*WI\u0011#x0\u001cI\u000f#m7m\u001b[{-";
        objectArray[66] = "`M#x\u007f\u001a`M4$s\u0015z\u00064:s\u0000}wbe B";
        objectArray[67] = "zm[uFHzmL)JG`&L7JRgW\u001eb\u0019\u0013";
        objectArray[68] = "\u0013_'\u001ai5\u000fE%Fs!\u001fFnWw)\u0019C4\u001az0\u0015\u0003!Wx%\u000f^/Fhn\u000bB2X\u007fn5`)Lr.>X#_~45Y%Y";
        objectArray[69] = "1-Stk%1-D(g*+fD6g?,\u0017\u0014l7}";
        objectArray[70] = "F(\"*\u000e>F(5v\u00021\\c5h\u0002$[\u0012e2Re";
        objectArray[71] = "\u0003gB\u0014F7\u0003gUHJ8\u0019,UVJ-\u001e]\u0007\r\u0012l";
        objectArray[72] = "\u0018p\u0000Bb>\u0018p\u0017\u001en1\u0002;\u0017\u0000n$\u0005JF^;o";
        objectArray[73] = ";\u0018E\u0010.\u001e'\u0002GL4\n7\u0001\f]0\u00021\u0004V\u0010=\u001b=DWJ5\u0007'DuQ.\u00070?VW0\u0018";
        objectArray[74] = "d}M:*6xgOf0\"hd\u0004w4*na^:93b!_`1/x!Ev2&h{Y:\b/jvOf\u0011-{z^0\u001a6bcNq*";
        objectArray[75] = "\u0004S$+e,\u0018I&w\u007f8\bJmf{0\u000eO7+v)\u0002\u000f&sr7\u001fRmf{0\u000eO7+~7\u001bT7+R/\u000eO7Ly)\u001eU\u0017lt2";
        objectArray[76] = "@\u0007o\u001e7=@\u0007xB;2ZLx\\;']=*\u0007nc";
        objectArray[77] = "xG\u0005kxCxG\u00127tLb\f\u0012)tYe}Cs ";
        objectArray[78] = "\u0016|. }P\u0016|9|q_\f79bqJ\u000bFk9\"\n";
        objectArray[79] = "O$q\u001aAvO$fFMyUofXMlR\u001e4\u0003\u001f*";
        objectArray[80] = "5\u0001\u001eT=9)\u001b\u001c\b'-9\u0018W\u0019#%?\u001d\rT\r";
        objectArray[81] = "5dnMwj5dy\u0011{e//y\u000f{p(^(V#";
        objectArray[82] = "RwS\t9\nNmQU#\u001e^n\u001aD$\rX+AS\"\u0013N+`N&\u001aO";
        objectArray[83] = "\u00178N\u001cW\u0006\u000b\"L@M\u0012\u001b!\u0007QI\u001a\u001d$]\u001cL\u001e\b&\u0007\u0166";
        objectArray[84] = "8C\rOd88C\u001a\u0013h7\"\b\u001a\rh\"%yKS=g";
        objectArray[85] = "ektmJ:yqv1P.ir= W=o7},L&lpp\"L&ew=\rW;c\u007fz Y;cv}\u0017A?o";
        objectArray[86] = "OH\u001b\n\u0001:SR\u0019V\u001b.CQRG\u001f&ET\b\n\u00b9";
        objectArray[87] = "m\u0002\u000e`\u0016\u0018m\u0002\u0019<\u001a\u0017wI\u0019\"\u001a\u0002p8K|BF";
        objectArray[88] = "BP B\u00152BP7\u001e\u0019=X\u001b7\u0000\u0019(_jgYKi";
        objectArray[89] = "|\nF\u000fp\u0005`\u0010DSj\u0011p\u0013\u000fBn\u0019v\u0016U\u000fk\u001dc\u0014\u000f\u01ed";
        objectArray[90] = "$\u001bZ\u001c\u007f\u00078\u0001X@e\u0013(\u0002\u0013Qa\u001b.\u0007I\u001cd\u001f;\u0005\u0013\u01a2";
        objectArray[91] = "S\u007f\u0004Y\u0014cS\u007f\u0013\u0005\u0018lI4\u0013\u001b\u0018yNEBDA8";
        objectArray[92] = "hp2$J\ttj0xP\u001ddi{iT\u0015bl!$Y\fn,3oY\brp0$U\u0013cw9o\u0016(he2f]\u001den0GW\u0018rn0";
        objectArray[93] = "|+\f&8^`1\u000ez\"Jp2Ek&Bv7\u001f&+[zw\u001e|#G`w\u0004j Np-\u0018&\u000eB~<\u0005{#D}";
        objectArray[94] = "[\u001958bR[\u0019\"dn]AR\"znHF#r ?\u0002";
        objectArray[95] = "\u001aX\u0005!Rm\u001aX\u0012}^b\u0000\u0013\u0012c^w\u0007bB;\u00075";
        objectArray[96] = "M\r0\u0010\u000b\u001eQ\u00172L\u0011\nA\u0014y]\u0015\u0002G\u0011#\u0010\u0018\u001bKQ6]\u001a\u000eQ\f8L\nEG\u0011#W\r\u0012\f6\u001aW\u0001\u0002L3>H\u0010\u0005E:9J\u0010\u001f[";
        objectArray[97] = "O0bp\u0011RO0u,\u001d]U{u2\u001dHR\n'lD\u000b";
        objectArray[98] = "BVy0prBVnl|}X\u001dnr|h_l5/-\"";
        objectArray[99] = "O\u0015`adKO\u0015w=hDU^w#hQR/&x?\u001b";
        objectArray[100] = "E$\u0017@\u001fvN+\u0006\u000fruB5\u0000SPxC ";
        objectArray[101] = "lc\",:;lc5p64v(5n6!qYc4ok";
        objectArray[102] = "B6&\\|\u001fB61\u0000p\u0010X}1\u001ep\u0005_\f`E$B";
        objectArray[103] = "+G0`n[+G'<bT1\f'\"bA6}u|;\u0000";
        objectArray[104] = "\u001d\u0018]z^\u0013\u0016\u0017L5=\u001e\u0003\u0011";
        objectArray[105] = "/B#k\tr/B47\u0005}5\t4)\u0005h2xbs]*";
        objectArray[106] = "\u001fgvC]?\u001b0n\u0010\u0000U\u0206^6\u0010\u00069YchODkX^0\u0016\u0004'Zd>@^.&";
        objectArray[107] = "\u0004\u0013Ak\u001eV\u0004\u0014E5\u000e5X\u001e\u0002o\u0007YjLA6Y5\u0004\u001e\u00177\u001f\t\u0001\u0001\u0005oY5";
        objectArray[108] = "I]\u001cIsy\u001fA\u0006\u0011\ti\u0011W\u001f@^8M\u0003A,0?\u0016HJ\u0012{>\bEB";
        objectArray[109] = "\u001c:\b\u0014_|];\rJ`\u04e6&cN\u0013\u001c<H%\u0000\u0016\r";
        objectArray[110] = "\u000et|\no`\u0011ge\u0016\u0010\u04f8pso\u0016|q\u001e7m\u0013(\u001d\u000f`d\u001d|sKbaI\u0010";
        objectArray[111] = "\u001d\u007f'K\u001fj[1\"Z'aJ}$PKS\u001e>{\u0007\u001c\u0004\u001ce IEnL{~\\'";
        objectArray[112] = "w\u0018\u0011vE\\6\u0019\u0014(zdMD\u0015/\bXwJCu\u0001";
        objectArray[113] = "`\u0015ah\u0011,<Ihn-\u001a\u00069\u0001oL\"gHo3\u0010+a";
        objectArray[114] = "M \u001eRs\u0014\u0000e\u001a\u000eM\u01b5p!DEv\u0014K&\u0005\u0000+{N.\u0003D0\u001bMz\u001cCMA\u000e|\u0003\u0006#\u0007@y\u0012>";
        objectArray[115] = "\u001fK \u0006\u0000JH\u0015'\u001aG/CG1\u0004YCq\u0015s]\u0007/O\u0013)\u0007ZO\u0016S1\u0005>\u0016GQ1\u0007_\u0016IE=\u0007>";
        objectArray[116] = "\u0003~Ne\bwN)Vlk1_2d3\u0017 [4\u007f0\f62'\u001d0\b.R~](\nJXvB4\u0001$K#\u001e,k";
        objectArray[117] = "\u0010IK\u0017\u0019bFUQOcyDRL\u0015\u000fK\u0013\u0012\u001cHS\u001c\u0016\u0012\u0011\u0000\u001f&\u0018DK\tc";
        objectArray[118] = "H\u001eTS\u001c\fILSZ\u0016g\u0014\u0010DP\u0018\u000b&D\u0000\u000fDgH\u001dT\u000f\u0018\u0019OBR\r\u0003g";
        objectArray[119] = "[B<\nvq\u001f\u00102\\bO\u0007\u0011 \rj#5FmW<vbC`P\u007f3XM6\nvO";
        objectArray[120] = "\u001ch\u0000c\u0004\nE7\u0007!\u0006d\u045e\f\u0013-N\u000bF0\u0019vU\n";
        objectArray[121] = "\u000e;\bSuC\u000eu\u0015.rS\t`\u0005y%\tY=i\u0017#\t\u001ff\u0007Pu\u0002\u0004";
        objectArray[122] = "wqYW!r!mC\u000f[i#j^U7[u/\u0002\rd\f'/ZQ?l~oBS[";
        objectArray[123] = "]w^ 2YU8Eati\n'K5e>U\u007f\u001dh\tP\rzYhy\u0003\u00039G:";
        objectArray[124] = "\u0005d\u001d\u00106!\u0003y\u001eOu\u001cR`\u0011J\"K\u00059D\u0015v\u001c\u0005l\u0015\u00161 \u0000s\u0007Nw";
        objectArray[125] = "Ky)vNXG~0;2\u0012H9\u0019#V\ri$,6[\u000fN(W$\u0002\u0019J&k.Y\u0002KE=rT\tO+.'\b\u0011%";
        objectArray[126] = "\fPU,&\u0000\u001dJ\u0017+]A}^\u0006+1\u0001\u0013\u001a\u0004.em\u0002M\r 1\u0003FO\bt]";
        objectArray[127] = "- \f\u0004`I-'\u0010\u000e\u0006@>1\u001a\u0004Q\u0011`mGhtR-0\u0018\u000ftU1:";
        objectArray[128] = "a'5>N4 08/\u0010T\u0015\u001b_\u0005zTa'5>N4 08/\u0010";
        objectArray[129] = "%Y\u0010zfjr\u0007V3\u007f\u0004`\\@``\\uFPnw\u0004u\u0004O`\u007fd,DWb\u001b; \u0000Y\u007f!5vZP\u0003";
        objectArray[130] = "?`?z\u0015ui|%\"onk{8x\u0003\\<<c%V\u000b?8cd\rexnh\u007fo";
        objectArray[131] = "W\u001ao-p7DL*+\f?Y\fT(k3n\u0019a$e+Hpp 2:H\u0011.sm04Jn,phZ\f )aP";
        objectArray[132] = "+\u0001dN\u001e&}\u001d~\u0016d=\u007f\u001acL\b\u000f.V2\u0011_X+\u0019j\u0012\u0004\"b\u0004;B\u001bX";
        objectArray[133] = "\u001eZY\u001cn<@\t\u0006\u0016\u00128\u0013I\u0007\u0011~\nG\r]H)]\u0017\f\u0003\u0015v=NL\u001b\u0017\u0012";
        objectArray[134] = "#+r}t\u0012'1|!3#\u0401I(7?\u001a{.m1i\\|I\u007f}\u007fLyuu&dM\u001a";
        objectArray[135] = "P[]c\u0003\u0003\u000e\b\u0002i\u007f\fQY\u0007e([\b\u0005S1\u007f\u0002_\n\tu\u001e\\\fU\u0003";
        objectArray[136] = "}2w\t\u0011\\!n~\u000f-U;?vTDVA:.VNV!cnNL2";
        objectArray[137] = ";\\\u000b\\G'c\u0015\u0001S;*#\u0019\u001aT@Gj\u0005\u0013^\u0005~!\u000f\u001fN;xfY\u0001L\u0001v0\u0003\b0";
        objectArray[138] = "\t\u001bm\u0003UN@\u0013bZZ1\u0176}3\u0019FM\b\u0013uWC\\0\u0011r\u0003FRU\u0005l\u000bA1\u000fA4\u0015Y\u000b\u0001\u0017n\u001c%\u000e\f@{\u001b\u001f\u0000Z\u001arg";
        objectArray[139] = "^vzY\u0006-\\th\u0002Q\u0011\u0002$d]P}0t%\u0002\n\u0011^s'QH,\u0000,e\u0003I\u0011\u000ep|^SqW0d\\7";
        objectArray[140] = "rU}*\u001cZfKu-\u007fQ\u007fC}%(\u0002.\u0016)I\u0013DzMz,\u0007ZrJ";
        objectArray[141] = "\b7\u000eW=hI6\u000b\t\u0002k24Y\rhlSj\nRb\u0010";
        objectArray[142] = "\b)\u000e\f\u0019?]f\tK\u0002_Tt\u0014\u0014\u00183f)VMF_\b~\u0001\u000fC>\u000erU\u0005\u0012_\by\u0004K\u0018!\u000f&\u0002I\u0003_\u000e%U\u0006\u0003e\u0000s\u000f\u000f\u007f";
        objectArray[143] = "LO\u001dg\u000e)\b\u001d\u00131\u001a\u0017\u0010\u001c\u0001`\u0012{\"KC9K+uH@>\u000e'H\u0003M:\u0007ouNA=\u0007kO@\u0017g\u000e\u0017";
        objectArray[144] = "\u001e\u000f\u0018\u000fZ\u0018VKFGR\u007fB\\_\u0016D\u0013p\u000e\u0012K\u001a\u007f\u001e\u000fC\u0011XAZ]MGL\u007f\u0018\r\u001e\u0004_E\u0016[D\r#";
        objectArray[145] = "(\u001bAyQy/DG{J\u0007t\u0016Q&QkFB\u0014\u007f\u000e\u0007.G\u00104J= \u0011J=6";
        objectArray[146] = "Y\u0016'Q(^\u001dD)\u0007<`\u0005E;V4\f7\u0012y\fiX`\u0011-\ri_\u0007\u0012=Y3\r`H(\b9\u001c\u0001\u0016{W3`YH+\t4\u001e^\u0017-\u000b/`";
        objectArray[147] = "U-\u0017t1\u0004\u00031\r,K\u001f\u00016\u0010v'-Uz@)szUuKj)\u0014\u0012#@qKCSq\u000bs%\u0004\u0005z\u0010\u0011rEW1\u0012\u007f5\u0013\\*p{s\u001c\f \u001eh&@\u0014J";
        objectArray[148] = "\u0016y9IH\u001bR+7\u001f\\%J*%NTIx}g\u0014\n\u0019/~3\u0015\t\u001aH}#ASH/'6\u0010YYNyeOS%Aw)AP\u0019K,2@3";
        objectArray[149] = "]BZxZ=\u0001\u001eS~f\u000b&xfCZ2\u0001\u0018\u0006-\u0006n\b\u001e";
        objectArray[150] = "qzOH?x'fU\u0010Ec%aHJ)Qv%\u0015\u001cE?ssIV\":8cOVE9t ZQ\u007f7\"zS-";
        objectArray[151] = "<Dh\u0011V\u0001<\nulQ\u0011;\u001fe;\u0006Kk@\t\u0006\u0000\u0011+\u0012x\u0006N\f";
        objectArray[152] = "6\u0015\u0010~Hz`\t\n&2ab\u000e\u0017|^S5IL\"\r\u00046ML`Pjq\u001bG{2";
        objectArray[153] = "7\f9C7Qz[!JT\u0002gZ?3(\u0001c<mC(\u0016{\\n\u00177\u0011\u0006\u0003oO&\u0010<\r9\u0015/l9\u0000n\u0000(V7V4\tT\u0005?X0\u00164\\\u007f@2r";
        objectArray[154] = "\u0003Z\u0016\\vKB[\u0013\u0002I\u05bd9\u0006\u0012\u0005;O\u0003\bD_2";
        objectArray[155] = "\u000f1\u0016Fq;\f/\u0011\u000e\u0013>\r \b\u001aDiWq\\vp,\u0016}\u000e\u001ds2\u00115";
        objectArray[156] = "E[UR{f\u001b\b\nX\u0007bHH\u000b_kP\u001c\fS\u0007;\u0007E[UR{f\u001b\b\nX\u0007";
        objectArray[157] = "W8\u001d\u0004.zV#\u0019K3\u001f\u000b-\u0000\u001b9s9yA@c nyC@%}\u0000>\u0015K>\u001f\u0007y\u0018\u0018:\u007f^9\u0000\u001a^";
        objectArray[158] = "5b\u0010\u001a?Rtc\u0015D\u0000\u042e\u000feL\u000ec\u00135pT\u0002=";
        objectArray[159] = "mx xf\u0006)*..r81+<\u007fzT\u0003|~%%\u0004T\u007f-v%Ghz2d}\u0001T";
        objectArray[160] = "TS!DXTAK-\u001aa\u0001]K\u001dF\u001a\u0016T^ y\b\nMZQX\r\t\\[?\u001c\u000f\f\b7";
        objectArray[161] = "A^0dA.\u0005\f>2U\u0010\u001d\r,c]|/Yi=\u0007,xY ;\u0007!F\u001fl2T}xY d\u0001wG\u00197nVmx";
        objectArray[162] = "GJ\u0002_LvXMB\u0005,)OSi\u001aE)O/\u000e\u0007L}\u001eAR[E{\"";
        objectArray[163] = "EhoX$'\u0013<:]p^\u001293Fv\tAif\u001b\u001agG6?Y}b\f&9Y";
        objectArray[164] = "\u0018\u001b\u001fn\u0019\u0018N\u0007\u00056c\u0003L\u0000\u0018l\u000f1\u001cBF3cY\u001dA\nwYWK\u001b\u0003\u000b\t^G\u001c\u0012e\u001a\u000b\u001b\u0004x";
        objectArray[165] = "c\u0002\u0003\u001d`?=Q\\\u0017\u001c;n\u0011]\u0010p\t:U\u0005G ^c\u0002\u0003\u001d`?=Q\\\u0017\u001c";
        objectArray[166] = "u\u001d%\u0017\u001e\u001dp\u00027OX!)\u001d0O\u0006M\u001bAq\u0011]!uN,H\u001a\u001f1\u001c\"\u001e\u000e!";
        objectArray[167] = "5F}{\u0005Mm\u000fwtyi\u00191DKyLl\u0006ik\u0019\u0014%\ff";
        objectArray[168] = "_{%]+\u0018\u0012;y\u001eM\u0005Bl&\u00181\u0012UX*\u001f1\u001eIl<c<\u0011Hi.]vNSqG\tu\u0019Oi)\u001a EW\u0003";
        objectArray[169] = "Us\u0000w\u001c#_a@~xw_cdt\u0004qN~Yu=qTvQ~\u0002\u0018QuAq\u0004\u007fB#\u0004wx";
        objectArray[170] = "r}=N\u000b\u0000$a'\u0016q\u001b&f:L\u001d)v%e\u0014qGv$!\u001bL\f{ (SqAw'(WKO!}!+";
        objectArray[171] = "\u0018*\u0012Rl*Q\"\u001d\u000bcU\u0452L\u0016Y\"?]-H\n}5!u\u0016Z#2_rI\\!)!sJ\u000bn)\u001b}\u001cQgU\u001epKD`o\u0010&\u0011M\u001cl\u001ew\rTr+H|\u00166&+B0NX`eG!v";
        objectArray[172] = "\rTN:H}\r\u001aSGOm\n\u000fC\u0010\u00187ZS/~\u001e7\u001c\tA9H<\u0007";
        objectArray[173] = "\u0006\u0017\"J2v\n\u0010;\u0007N(\u0005W\u0012\u001f*#$J'\n'!\u0003F\\\u0018~7\u0007H`\u0012%,\u0006+";
        objectArray[174] = "@nM*!c\u0001oHt\u001e\u0362z4K.y`Dp\u0019 /tzm\u001aptg\u001b3I/~\u001bC3N7g|\u000bw\u0010\u007fo\u001b\u0014=\u0005!}'\u001ef\u001e \u001e";
        objectArray[175] = "\u0015<\u0016n@zBbP'Y\u0014V5VzA\u0014F`KwWzU5\u0017o=";
        objectArray[176] = "\u0018\u0018k/'S\u001f\u0013-ry>O\u0015>w/i\u0018Ib+s>\u0018\b:/>S\u001b\bip ";
        objectArray[177] = "\u0002a,W\u001fsW.+\u0010\u0004\u0013^<6O\u001e\u007flaq\u0015A\u0013[>tE\u0005r\u0005m+Oy*\u00051-TGnW?{@y";
        objectArray[178] = "#dL=y1uxVe\u0003*w\u007fK?o\u0018 ?\u001bc;O%?\u0016*\u007fu+iL#\u0003%\"eK2m6w9SX";
        objectArray[179] = "y\"G/kF m\u000f*\u0000\tq9H#G\u0019\u00183\u0005>o\u0014$9^%nwy\"G/kF m\u000f*\u0000";
        objectArray[180] = "WnZ\n=\u001bV8\u0003\u0007, \u0014mY\n:[\u0003\u0000W_5@\u0004nD\niXn";
        objectArray[181] = ":\t\"b\u001b\u0014{\b'<$\u00bd\u0000\u0003#bG\b`ZczEliS~e@\f0\u0013fg$\u00068\fzlJ\u0015mPb\u0006";
        objectArray[182] = "\u007f\u001d/3Dy2J7:'+#Q\u001eoC)%Q(ng#2G,x| )QEk\u001e -I%2^8/-";
        objectArray[183] = "\u0016@z flP\u000e\u007f1^gABy;2U\u0015\u0001&lf\u0002T\u0007)l<y\u001c\u0001e8^";
        objectArray[184] = "c\u000btHr\u0004<\u0007yIe;4\u001bsPsl`J&\t';c\b\"W\u007f\u0004;\u0015$Ng";
        objectArray[185] = "=r*m>\u001e{</|\u0006\u0015jp)vj'>3v.6pm3(lo\u0001m}5\u0011~I7<+j6O{hIqiNmp(/:\u0011g\fsoe\f?b5!`\u001d\u0007";
        objectArray[186] = "&4\n\u0007/ibf\u0004Q;Wzg\u0016\u00003;H0TZmj\u001f5V]&+%;\u0000\u0007/W";
        objectArray[187] = "iz]lb/j-\u001d5dO6+TTm\u007f#-Ghg$8,$:3?<!\u00180h$=BJds 0~@?h!S";
        objectArray[188] = ";?d6~\u007f93yg\u001c'=)bjp\u0015jd85\u001c!j82df'1:<\r";
        objectArray[189] = "\u0019\rhRsAQI6\u001a{&E^/KmJw\fb\u00152&\u001f\u000fnYv\u001c\u0011Y4P\n";
        objectArray[190] = "]\u0012B\u000e\rK\u0004MEL\u000f%\u026dvQ@GJ\u0007J[\u001b\\K";
        objectArray[191] = "\u001fyK\u0005B^G0A\n>q$\u0000vi_\u0006\u0006-O\t\u0007O\f\"";
        objectArray[192] = "2\u0019lF)%5\u0012l@-\u001fnO`[-s\\\u001f!\u0004z\u001fb\u001bxX.\u007f;[`ZJ";
        objectArray[193] = "w>(\u0006\u0016Et!<\u001do\u00bf\u000e,=\u0018\u0005\u001d0fb\u0003\u001dt";
        objectArray[194] = "-on\u001b_?/lnF\u001fBunM@\u000f-px}'_~)gm\u001dQ(sn\u0011";
        objectArray[195] = "4=MD\u0013\fu<H\u001a,\u03b8\u000e%\n\u001aQ\u0011t9\u0019R\u0014";
        objectArray[196] = "E\u001b\u0006$XqG[\u000fkD\u000e\u0011C\u0000qPYE\u0012U+\u0001\u000eE\u001b\u0006$XqG[\u000fkD";
        objectArray[197] = "}4\\\fp\u000b<5YRO\u050fGhXU=\u000f}f\u000e\u000f4s";
        objectArray[198] = "sRp\u0002Gx-\u0001/\b;|~A.\u000fWN*\u0005tV\u0007\u0019z\u0004*\u000b_y#D2\t;";
        objectArray[199] = "d2_%R\bd|BX^\u0014rmY4l@>=\u0006e;@16E:U\u0007g=^X\u0002F5v\\6E\u0010>m>a\u0004BuoP&RIn\rTgZ\u0004g|T)Gy";
        objectArray[200] = "\bZ=}i\u0002^F'%\u0013\u0019\\A:\u007f\u007f+\b\re)#|[\u0002;ez\r[L&\u0018";
        objectArray[201] = "X>#\u0015\u001b\u0010\u000e\"9Ma\u000b\f%$\u0017\r9[eyI\\n\u00016z\u001a\u001d\u000f_e%\u0010a";
        objectArray[202] = "j:KO33k?I\u001elO=&K\u001a0\u0018hy\u001dDcOjz\u0018\u0005lr!w\u001c\f$";
        objectArray[203] = "-\u0019m=4\r/_,lh3u\u0019R:1_y\u000e\u0016bd\u000ef\u001e,l2Tob";
        objectArray[204] = "%EQ\u0014}cs\u0011\u0004\u0011)\u001ar\u0014\r\n/M!DYUC#'\u001b\u0001\u0015$&l\u000b\u0007\u0015";
        objectArray[205] = "\"6B{f\u001a\"$\u0016<\u001ab\u001a\u001a>CWa\u0001D\ft+Z!y\ff\u007f\u001d";
        objectArray[206] = "lr\u0017/AS?|\r5E90a\u00005\u0018U\u00021@d@9;<\f:\u001c\u00051g\u0017;\u007fWe|\u00136C]>g\u0012U\u0011\t%c\u001fi\u001bR>b|";
        objectArray[207] = "CQ\u001fv\u000f\u0000\bP\u0001{\u0007>\u0014\b\u0014`RiEVG?>WC\r\u001a`^\u000e\u0003\u0015\u0018";
        objectArray[208] = "`f\u001b\u000f7\u001b6z\u0001WM\u00004}\u001c\r!2g8FZMZe<\u000e\u0016wT3f\u0007j";
        objectArray[209] = "/S\t9\u001c^%[\u0002(vXr\u001f0-\u0012Jrc^%\u0016Y!Z\u0015/\u001aI\u001f";
        objectArray[210] = "\u0019>\u000bA~\u0017\u001ea\rCeiE3\u001b\u001e~\u0005wg_O'i\u0019a\\\u0005{\u0007^7W\u001e\u0019P\u001fe\u001c\u001cw\u0017In\u0007~ V\u001b%\u0005\u0010g\u0000\u0010>gGy\u0005\u001f9\u0019@&\u0003\u001d\"g";
        objectArray[211] = "\u0001\u0016\u0005S;\r]\u001fF\u0007*\u007f`&t{\u001d#8VF\u0002;\u0014J\nOAo\u0005";
        objectArray[212] = "J6C;\u000fl\u001c*Ycuw\u001e-D9\u0019EIh\u001bcM\u0012Lm\u0019,\t(B;C%u";
        objectArray[213] = "=Xg\\Eh\u007f\tv\u001c79-\u001c_H\\5-\u001c\u0007A\n).\\9QP2y`";
        objectArray[214] = "n`.\u0005T*h5oV??ebp\nhh;1-fT;b4v[V7\u007fe";
        objectArray[215] = "'|?I\u0006\u001d!)~\u001am\b,~aF:_s#:*TV+kcJ\u0001\u0019,,x";
        objectArray[216] = "\u0002E\u0006M\n~\u000eB\u001f\u0000v.\u0017\"\u0004\f\u001d,lFDL\u00043VH\u0012\u0016\rO";
        objectArray[217] = ")[\u0010j.\u000b\u007fG\n2T\u0010}@\u0017h8\"+\u0005K0euy\u0005\u0013l0\u0015 E\u000bnT";
        objectArray[218] = "`\u000fzAHDd\u0015t\u001d\u000fu\u03cemsNR\b0\u001cs\u0000Ou7]i\u001ePI=\u0006r\u001f3";
        objectArray[219] = "{'\u001bZaqy+\u0006\u000b\u0003)}1\u001d\u0006o\u001b*|DP\u0003 -.E\u00068&. \rao7t.\u001e\u0004{)|)}\f>>m!F_j\"aM";
        objectArray[220] = "\u0014!_L\u0012'U Z\u0012-\u03a3.{\u0003\u0013T\"@,]U\u001d;";
        objectArray[221] = "2U:l\u0018\u00102[.`\u0018qnY=p\u001c\u001d\\\u000b\u007f/Dq2\nzi\u0002\u0016zN$!\nq";
        objectArray[222] = "6N\u0018I8\u0015`R\u0002\u0011B\u000ebU\u001fK.<0\u0012F\u001cske\u0016\u001eQ+\u001aeX\u0003,";
        objectArray[223] = "b{:PV\u001e\u007f-rHo\u0017`=(P\u0003%0{w\u0007Prm|7YSL}&,\u000eo\u00185'(]\u0001\u000b`{07";
        objectArray[224] = "#z\r\u0000\u0005!uf\u0017X\u007f:wa\n\u0002\u0013\b$$S_\u007ff!s\u000b\u001e\u0018cjc\r\u001e\u007ff!m\u0017\u0006Ea*m\u0011\u0002\u007f";
        objectArray[225] = "CdW\u001c\u001b|\u001bxK\u001d\u0016\r\u001brs\u001b\u0000i\u0013bD\u001c\u001c`ziFH\u0012q\u001b7\u0015\u0017\u0018\rE5\u0014\u0004\u00047KcN\rx";
        objectArray[226] = ":_Y?EP=SMcR(m\u0002Y9E\u007f:^\td\u0016(:^\n&\u0019\u0015qS\u000e/Q";
        objectArray[227] = ".71oP\u0011fso'XvrdvvN\u001a@6;,\u0015v.7jqRHjed'Fvy9zyJJsbax)";
        objectArray[228] = "8LU4\n,yKKdV\\`W[l\u00041JXA`\u001a8hMHE\u000e8e}Ln\u000e3l1\u001c4\\'c_[bW<\u0001_\u0015{\b?=UN`\t\\h\bAh\u0003<1HYjg";
        objectArray[229] = "}v~yF\u001fihv~%\u0014p`~vrG!4\"\u001aI\u0001uny\u007f]\u001f}i";
        objectArray[230] = "cb/x\u001f*c,2\u0005\u0018:d9\"RO`4gN<I`r? {\u001fki";
        objectArray[231] = "KIE8nY\u0013\u0000O7\u0012\u007fg.j\u001bHxoq\\ljUV\u0011\u0004%`Z";
        objectArray[232] = "A@\u001dI,\u0002CL\u0000\u0018NZGV\u001b\u0015\"h\u0010\u001bAMNU\u0012L\u001b\u0018 FG\u0010\u0003r";
        objectArray[233] = "@\u0006hu\u001el\u0010\u00186`|h\u001a\u000fhg+?@Y6\u000bGb\u001f\u001cna\u0017|A\t";
        objectArray[234] = "\r1KmS<\u000f3Y6\u0004\u0000QcUi\u0005lc3\u00146\\\u0000\r4\u0016e\u001d=SkT7\u001c\u0000\u000b2\u0014{\u001e:\u0005dNrb";
        objectArray[235] = "\u001e;\u0004\u001fU/H'\u001eG/4J \u0003\u001dC\u0006\u001ce_E\u001fQNe\u0007\u0019K1\u0017%\u001f\u001b/";
        objectArray[236] = "\u0018l%CH\u000eU,y\u0000.\u0012\u0005r+;I\u0015\tz&\u0016G\u0015\ts!}\u0017\u000fXh)\u001dV\u0018Uyw}Q\u0005\u000fx+\u0013\u0015\u0007\n,G\u0017\u0016\u000f\b~)\u0004CS\u0010\u0014";
        objectArray[237] = "8*<rut`c6}\ts#~%x`pY{}zjp9\"=bh\u0014";
        objectArray[238] = "\u0002YF^[\u0012^\u0005OXg\u0011GEO\u0001\u001c|\u000eYF\u000bYEESJ\u001bgC\u0002\u0005T\u0019]MT_]e";
        objectArray[239] = "\u000f&%\u0018\b\u0013\u0003!<UtM\ff\u0011@\u0013I\u0002@6M\u001fBa#d\u001f\u000f@\u000fd2\u0014\u0014\"";
        objectArray[240] = "k\u0012`*\u000bl2Mgh\t\u0002/\u000eq=Mo\b\u0011a=Mc5\u0010\u001dnOa.Ns(\u0001d?vsdAm1Jy?ZlR\u001c%2Qh<\u000fpnI\u0002";
        objectArray[241] = "s,FZAy`z\u0003\\=ch*PDPDw:PD\\yvFYW\u0003tl'\u0007\u0004\\~\u0010,\u0001^]t~?T\u0002E\u001e";
        objectArray[242] = "\"mz\u001e'\u0000{2}\\%ntd{$z\txSn\u0011v\u0007`u\u0007\u0000rPquf^!\u000f{\t=\u001e~\u0012#g{P{\u0003\u001b";
        objectArray[243] = "B\u0012A\b\u0012|B\\\\u\u001e`TMG\u0019,4\u0010\u0014\u0011u\u00112IPI\u0004\u0011|T-JJ\u001apA\\J\u0004\u0007\r";
        objectArray[244] = "\u000fd1hK%V+ym z\n|*u~}\nf.\tN$\u001et 5D\u007f\u0005uC";
        objectArray[245] = "]QOfA\u0006\u001cPJ8~\u056dg\u000bI9\u0007\u0007\u0000C\rgO\u000fg\\Gr\u0011\u001d[V\u001ci\u0010~";
        objectArray[246] = "\u0001\u001aiMQ\\\u0007AkC8C\u000f\\d\u001aTqR\u001b4M8\u0019^\u001dv\u0001\u0002\u0017\bG\u007f}";
        objectArray[247] = "L9HR\rgHnP\u0001P\r\u016d\u0000\bRUrLp[\\\u0016l\u001e\u0000\b\u0005Rt\fg@A\f<\u0004\u0000X\u0002\rn\u0011`\u0001B\u0015lu";
        objectArray[248] = "\u000b\u001e'\n5'\\\u00186T5E]\u001c2u!=O\rN\r)\"_\u001fu\f\u007f{R\u000eN";
        objectArray[249] = "L@l+}3_\u0016)-\u00015Tnt.b5IEZ5\u0001nQIoqo(\u001fL~I>h\u0012Xos0>HQ\u0013";
        objectArray[250] = "Hy\u001f}\\Y]a\u0013#e\u0004JV\u000fw\u0003\fA\u001d\u0011$\u0005\u0019N!\be\u0018\f,y\u000bn\u0006Z\u0016l\u0013bXc";
        objectArray[251] = "\u0005\u0014M}\u000fsF\u0018\u001a=\u001c\tS\u0013VJ\u0018o@\u0013L}\u007f0WBA0\u0004d^\u0004Ns\u007f";
        objectArray[252] = "p<^<?c& DdEx$'Y>)Jtd\bhE\"ufK%\u007f,#<BY";
        objectArray[253] = "\u0019--\u0013ooG~r\u0019\u0013k\u0014>s\u001e\u007fY@z)G+\u000e\u0010{w\u001awnI;o\u0018\u0013";
        objectArray[254] = "DP9\\#4\u0012L#\u0004Y$\u001cZ:U\u000ewL\b`9fv@E\"\u0003h \u001aL";
        objectArray[255] = "XERsD,^\u0010\u0013 /9SG\f|xn\r\u0010T\u0010\u00160UO\u0012n@,O\u0017";
        objectArray[256] = "E>\u0001d><\f#P4!F\u0019,\u0014=9*+}Xmdy|x\u001a=$?Fz\u0019<g9|";
        objectArray[257] = "\u0007:G/8EQ&]wB^S!@-.l\u0003b\u001fsB\u0004\u0002`R6x\nT:[J";
        objectArray[258] = "\u0013\u0007}mp\u0006\u0013\n~h\u0012\u03b4v\u001182hSK\u000f d#";
        objectArray[259] = "\u0004V`\u0002+7B\u0018e\u0013\u0013<STc\u0019\u007f\u000e\u0007\u0017<N/YT\u0017b\u0003z(TY\u007f~";
        objectArray[260] = "\u001683wW5\u00113u*\tXA5f/_\u000f\u0016i:r\u000bX\u0016(bwN5\u0015(1(P";
        objectArray[261] = "\u0018(\u000by,|@4\u0017x!\rN(\tV.kpE\u001c*+nE%Ej3l!";
        objectArray[262] = "n__7hs/^ZiW\u0195TU^74o4\f\u001e/6";
        objectArray[263] = "$X?\u0018hotFa\r\nk~Q?\n]<$\u0007`f1a{B9\fa\u007f%W";
        objectArray[264] = "UP|\u0002r\u0016\n\\q\u0003e)\u0002@{\u001as~V\u0011.C&)US*\u001d\u007f\u0016\rN,\u0004g";
        objectArray[265] = "\u000eEb^Q\u0012XYx\u0006+\tZ^e\\G;\n\u0012<\u0007+U\b\u0019~YE\u0012^\u0012e;\u0012S\fYgUU\u0005\u0007B\u0005\u0002\u0014WL@kEB\\W\"o\u0003M\f]L|V\u0011\u00147";
        objectArray[266] = "2D\tY%y4\u0011H\nNl9FWV\u0019;g\u0016\u000e:w;5\u0015\tDpf4AZ";
        objectArray[267] = "offGnW.gc\u0019Q\u0256U<`C6Tkx2M`@UknS>Lia5H?/";
        objectArray[268] = "\u000f&]M++\b-\u001b\u0010uFX+\b\u0015#\u0011\u000fwTIqF\u000f!Y\u001a~=[(\u001f\u0015=";
        objectArray[269] = "\f48M\bW\u000ery\u001cTis\u0002\u001fm)35v8V\u0004\u0005\u000bt~\u0017UY";
        objectArray[270] = "(\u000f;~_ci\u000e> `\u045a\u0012\u0005:~\u0003\u007fr\\zf\u0001";
        objectArray[271] = "v\u0017} ZD>S#hR#*D:9DO\u0018\u0016wa\u0012#vE!3Q]p\u0013?>\u001b#";
        objectArray[272] = "Q@n)k\u0001U\u0017vz6k&y.z0\u0007\u0017Dp%rU\u0016y.2o\u0011\u0011C,1nR\u0017yyp\u007f\u0004\u000bEs+d\u0005h";
        objectArray[273] = "*z$\u00183y,g'GpD}~(B'\u0013*'x\u001asD*r,\u001e4x/m>Fr";
        objectArray[274] = "%\u00040\u000e7az\u0001#\u001b+\u001b\u023a}(\u000f'x%G=\u0017+&";
        objectArray[275] = ".A\u00029\u000e\nfGNml\u001f7\u0015Ve;Ho@\t7l\toH\u0002k\u0017Ai\u0004V";
        objectArray[276] = "qWwB\u00163.RdW\nI\u01b5.2^\n,(Tm[\u001994";
        objectArray[277] = "`#6F\u000f)!\"3\u00180\u0418Z a\u001cZ-;~2CP";
        objectArray[278] = "< *D\u0007sj<0\u001c}cd*)M*29v}!Dlh%sD\u00132o94";
        objectArray[279] = "\u0005rAXNQSn[\u00004JQiFZXx\u0007+\u001a\u0000\t/R%VRW\u0013X~MS4";
        objectArray[280] = "5'VX*Ct&S\u0006\u0015\u0428\u000f.VZuQa=\u0003\u0006m;";
        objectArray[281] = "}\u00199ALa\u007f\u0015$\u0010.9{\u000f?\u001dB\u000b,Bg@.<yM5\u0006Ob*\u0012?zVe&C=\u0001\u001ecj\u0017_E\u0012ad\u000feKD;ms";
        objectArray[282] = "s\u0012fH#\u001a%\u000e|\u0010Y\n+\u0018eA\u000e_{I=-6^8\u00128A+\bp\n";
        objectArray[283] = "\u001dG\n5PMD\u0018\rwR#\u03ba#\u0017$TIXBIw\u000bC$MG;\u0005@\u0018G\u001c \u0004#J\u0013\u0007$\t\u001f@H\u001c%j\u0019Z@\u000bs\u0004_\u0014E\u001aK";
        objectArray[284] = "=\n\u001eq;dk\u0016\u0004)A\u007fi\u0011\u0019s-M>VB-q\u001a=RBo#tz\u0004ItA";
        objectArray[285] = "yu\u001a.mQ/!O+9(.$F0?\u007f}t\u0012dS\u0011{+J/4\u00140;L/";
        objectArray[286] = "\u0002'&Ik\u0018G\u007f|\u001dW\u001f\u001aurI\u0000HD%+\u0014W\bD(z\u0019>M\u001cr.";
        objectArray[287] = "4hv;\u000e(btlct3`sq9\u0018\u000161-cHVc?a1\u0017jidz0t";
        objectArray[288] = "I*Ksg\u0004K&V\"\u0005\\O<M/in\u0018q\u0015v\u0005P\u001b$N,e\t[<LHl\u0000F#I(5@^!-!<]A$Mx|EC@_4wUD'_3k_\",\u0010+=^\u0019*\u0013%u9HxK(oW[-\u00170\u0005";
        objectArray[289] = "$\u000eJVexe\u000fO\bZi\u001e\u0016\u0019P;k!\u0017\u0002O&\u0000e\u0006\u0010S1?d\u001d\u000fNZ";
        objectArray[290] = "P\u0017\u001dP\u0001\u0002\u0016Y\u0018A9\t\u0007\u0015\u001eKU;SVA\u0013\u0006l\n\u0006@FE\rTU\u001fL9";
        objectArray[291] = "a%|P8E~\"<\nX\u000ei<\u000b\u000f\u0017\u000fc=*\u0005XJ8}>\u0015bDn'7i2Mb &\u0007!\u0018>8L";
        objectArray[292] = "fz\"[6jc'2\u0001I?q\u001c\"\ns9qg$_2j";
        Object[] objectArray2 = objectArray;
        objectArray[293] = "b~@\u001ep(q(\u0005\u0018\f2yxV\u0000a\u0015fhV\u0000m(g\u0014\u0005\u0002o39zCLj\"\u0001z\u000f\fc,=pT\u0017bOk,Y\u001cf!xy\u0005\u0004\f";
    }

    private static Class calcClass_733(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundMovePlayerPacketUtil5.calcInt_1009(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundMovePlayerPacketUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2199(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2200(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2201(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil5.calcInt_1009(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundMovePlayerPacketUtil5.calcClass_733(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundMovePlayerPacketUtil5.calcClass_733(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundMovePlayerPacketUtil5.calcField_2199(clazz3, string2, clazz2)) != null) {
                    ServerboundMovePlayerPacketUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundMovePlayerPacketUtil5.calcField_2200(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundMovePlayerPacketUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundMovePlayerPacketUtil5.calcClass_733(864624840005299L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2199(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2200(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2201(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil5.calcInt_1009(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = ServerboundMovePlayerPacketUtil5.calcClass_733(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = ServerboundMovePlayerPacketUtil5.calcClass_733(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundMovePlayerPacketUtil5.calcMethod_2199(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundMovePlayerPacketUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundMovePlayerPacketUtil5.calcClass_733(864624840005299L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundMovePlayerPacketUtil5.calcMethod_2200(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundMovePlayerPacketUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundMovePlayerPacketUtil5.calcClass_733(864624840005299L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle calcMethodHandle_733(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == '\u00e8' || c == 'P' || c == 'p') {
                field = ServerboundMovePlayerPacketUtil5.calcField_2201(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundMovePlayerPacketUtil5.calcMethod_2201(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1013(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundMovePlayerPacketUtil5.calcMethodHandle_733(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1151(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil5.class, "calcObject_1012", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil5.class, "calcInt_1008", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil5.class, "calcObject_1013", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

