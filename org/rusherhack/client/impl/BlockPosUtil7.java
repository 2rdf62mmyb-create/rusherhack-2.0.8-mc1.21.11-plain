/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMoveVehiclePacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.JesusMode;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventBlockPosBlockState;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BlockPosUtil7
extends ToggleableModule {
    private int intValue;
    private boolean boolValue;
    private final EnumSetting<JesusMode> enumSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(7544622754435610035L, -2284971055755905076L, MethodHandles.lookup().lookupClass()).calcLong_10(262084379708004L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static boolean calcBool_156(Entity class_12972) {
        long l = longValue ^ 0x1DCAAF7960D0L;
        boolean bl = 5 >> 3;
        Entity class_12973 = class_12972;
        return BlockPosUtil7.calcBool_159(class_12973, bl);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static BlockState calcclass_2680(Entity class_12972, double d) {
        Entity class_12973;
        long l = longValue ^ 0x766857D8FDDCL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        Entity class_12974 = class_12973 = class_12972;
        if (settingArray != null) {
            if (class_12974 == null) {
                return null;
            }
            class_12974 = class_12973;
        }
        Entity class_12975 = class_12974;
        class_12972 = class_12975.method_73189();
        Entity class_12976 = class_12974;
        BlockPos class_23382 = class_12976.method_24515();
        d = class_12972.y + d;
        class_12972 = new BlockPos(class_23382.method_10263(), Mth.method_15357((double)d), class_23382.method_10260());
        Minecraft class_3102 = Globals.Minecraft;
        Entity class_12977 = class_12972;
        ClientLevel NarrationElementOutput = class_3102.level;
        class_12972 = ((Level)NarrationElementOutput).method_8320((BlockPos)class_12977);
        BlockState class_26802 = class_12972;
        if (settingArray == null) return class_26802;
        BlockState class_26803 = class_26802;
        if (((BlockBehaviour.class_4971)class_26803).method_26204() instanceof LiquidBlockContainer) {
            class_26802 = class_12972;
            if (settingArray == null) return class_26802;
            BlockState class_26804 = class_26802;
            if (!((BlockBehaviour.class_4971)class_26804).method_51367()) {
                Entity class_12978 = class_12972;
                Entity class_12979 = class_12972;
                Block class_22482 = ((BlockBehaviour.class_4971)class_12978).method_26204();
                FluidState class_36102 = ((BlockBehaviour)class_22482).method_9545((BlockState)class_12979);
                return class_36102.method_15759();
            }
        }
        class_26802 = class_12972;
        return class_26802;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block5: {
            Object object2;
            block7: {
                boolean bl;
                block6: {
                    Object object3;
                    Setting[] settingArray;
                    block4: {
                        long l = longValue ^ 0x106016F1D22FL;
                        settingArray = ElytraFly.getSettingArray_18();
                        BlockPosUtil7 blockPosUtil7 = object4;
                        Object object4 = object;
                        object = blockPosUtil7;
                        if (((BlockPosUtil7)object).enumSetting.getValue() == JesusMode.DOLPHIN) {
                            return;
                        }
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        object4 = ((Entity)class_7462).method_49694();
                        object3 = object4;
                        if (settingArray == null) break block4;
                        if (object3 == null) break block5;
                        object3 = object4;
                    }
                    Entity class_12972 = object3;
                    bl = BlockPosUtil7.calcBool_158(class_12972);
                    if (settingArray == null) break block6;
                    if (!bl) break block5;
                    object2 = object4;
                    if (settingArray == null) break block7;
                    bl = object2 instanceof Boat;
                }
                if (bl) break block5;
                object2 = object4;
            }
            Object object5 = object2;
            Object object6 = object4;
            double d = ((Entity)object6).method_18798().z;
            double d2 = 0.1;
            double d3 = ((Entity)object5).method_18798().x;
            Object object7 = object2;
            ((Entity)object7).method_18800(d3, d2, d);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventBlockPosBlockState(EventBlockPosBlockState var1_3) {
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

    @Override
    public void setToggled(boolean bl) {
        long l = longValue ^ 0x124E96CA62FAL;
        boolean bl2 = bl;
        BlockPosUtil7 blockPosUtil7 = this;
        super.setToggled(bl2);
        SettingUtil2.util9.setBool_27(bl2);
    }

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block5: {
            LocalPlayer class_7462;
            block6: {
                boolean bl;
                block4: {
                    long l = longValue ^ 0x63D0692BC55DL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    BlockPosUtil7 blockPosUtil7 = object2;
                    Object object2 = object;
                    object = blockPosUtil7;
                    if (((BlockPosUtil7)object).enumSetting.getValue() == JesusMode.DOLPHIN) {
                        return;
                    }
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = class_3102.player;
                    bl = BlockPosUtil7.calcBool_158((Entity)ChatTypeDecoration);
                    if (settingArray == null) break block4;
                    if (!bl) break block5;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    class_7462 = MonsterRoomFeature.player;
                    if (settingArray == null) break block6;
                    LocalPlayer class_7464 = class_7462;
                    bl = class_7464.method_5715();
                }
                if (bl) break block5;
                Minecraft SaveAllCommand = Globals.Minecraft;
                class_7462 = SaveAllCommand.player;
            }
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7465 = class_3105.player;
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7466 = SaveOffCommand.player;
            double d = ((Entity)class_7466).method_18798().z;
            double d2 = 0.1;
            double d3 = ((Entity)class_7465).method_18798().x;
            LocalPlayer class_7467 = class_7462;
            ((Entity)class_7467).method_18800(d3, d2, d);
        }
    }

    public BlockPosUtil7() {
        long l = longValue ^ 0x5A69A7CE6B7L;
        long cfr_ignored_0 = 0x236A2C24EAC5CAD5L ^ l;
        long cfr_ignored_1 = 0x148D60AE47609AACL ^ l;
        super("Jesus", "Allows you to walk on water", ModuleCategory.MOVEMENT);
        BlockPosUtil7 blockPosUtil7 = this;
        long cfr_ignored_2 = 0x71F9A2C7A0A2DEF7L ^ l;
        blockPosUtil7.enumSetting = new EnumSetting<JesusMode>("Mode", JesusMode.SOLID);
        this.intValue = 2 & 5;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 >> 2] = this.enumSetting;
        this.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x15B15BD11D4AL;
        return this.enumSetting.getDisplayValue();
    }

    public static boolean calcBool_157(Entity class_12972, boolean bl, double d) {
        Entity class_12973;
        long l = longValue ^ 0x61E5D276F6AEL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        Entity class_12974 = class_12973 = class_12972;
        if (settingArray != null) {
            if (class_12974 == null) {
                return 5 >> 3;
            }
            class_12974 = class_12973;
        }
        Entity class_12975 = class_12974;
        double d2 = class_12975.method_73189().y - d;
        if (!bl) {
            BlockState class_26802;
            double d3 = -d;
            Entity class_12976 = class_12973;
            BlockState class_26803 = class_26802 = BlockPosUtil7.calcclass_2680(class_12976, d3);
            if (settingArray != null) {
                if (class_26803 == null) {
                    return (3 & 4) != 0;
                }
                class_26803 = class_26802;
            }
            BlockState class_26804 = class_26803;
            return ((BlockBehaviour.class_4971)class_26804).method_51367();
        }
        Entity class_12977 = class_12973;
        AABB InfestedBlock = class_12977.method_5829();
        int n = Mth.method_15357((double)InfestedBlock.minX);
        int n2 = Mth.method_15384((double)InfestedBlock.maxX);
        int n3 = Mth.method_15357((double)InfestedBlock.minZ);
        int n4 = Mth.method_15384((double)InfestedBlock.maxZ);
        class_12972 = new BlockPos(n, Mth.method_15357((double)d2), n3);
        Minecraft class_3102 = Globals.Minecraft;
        Entity class_12978 = class_12972;
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26805 = ((Level)NarrationElementOutput).method_8320((BlockPos)class_12978);
        boolean bl2 = ((BlockBehaviour.class_4971)class_26805).method_51367();
        if (settingArray != null) {
            if (bl2) {
                return (3 & 5) != 0;
            }
            class_12972 = new BlockPos(n2, Mth.method_15357((double)d2), n3);
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            Entity class_12979 = class_12972;
            ClientLevel NarrationSupplier = MonsterRoomFeature.level;
            BlockState class_26806 = ((Level)NarrationSupplier).method_8320((BlockPos)class_12979);
            bl2 = ((BlockBehaviour.class_4971)class_26806).method_51367();
        }
        if (settingArray != null) {
            if (bl2) {
                return (3 & 5) != 0;
            }
            class_12972 = new BlockPos(n, Mth.method_15357((double)d2), n4);
            Minecraft SaveAllCommand = Globals.Minecraft;
            Entity class_129710 = class_12972;
            ClientLevel NarrationThunk = SaveAllCommand.level;
            BlockState class_26807 = ((Level)NarrationThunk).method_8320((BlockPos)class_129710);
            bl2 = ((BlockBehaviour.class_4971)class_26807).method_51367();
        }
        if (settingArray != null) {
            if (bl2) {
                return (2 ^ 3) != 0;
            }
            class_12972 = new BlockPos(n2, Mth.method_15357((double)d2), n4);
            Minecraft class_3105 = Globals.Minecraft;
            Entity class_129711 = class_12972;
            ClientLevel ScreenNarrationCollector = class_3105.level;
            BlockState class_26808 = ((Level)ScreenNarrationCollector).method_8320((BlockPos)class_129711);
            bl2 = ((BlockBehaviour.class_4971)class_26808).method_51367();
        }
        return bl2;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block3: {
            Object object2;
            block4: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0x274E16A0841DL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    BlockPosUtil7 blockPosUtil7 = object3;
                    Object object3 = object;
                    object = blockPosUtil7;
                    bl = ((JesusMode)((Object)((BlockPosUtil7)object).enumSetting.getValue())).equals((Object)JesusMode.SOLID);
                    if (settingArray == null) break block2;
                    if (!bl) break block3;
                    object2 = object3;
                    if (settingArray == null) break block4;
                    bl = ((EventPacket)object2).getPacket() instanceof ClientboundMoveVehiclePacket;
                }
                if (!bl) break block3;
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
        }
    }

    public static boolean calcBool_158(Entity class_12972) {
        Entity class_12973;
        long l = longValue ^ 0x34C5EBB549EBL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        Entity class_12974 = class_12973 = class_12972;
        if (settingArray != null) {
            Entity class_12975 = class_12974;
            if (class_12975.method_7325()) {
                return (2 & 5) != 0;
            }
            class_12974 = class_12973;
        }
        double d = 0.01;
        Entity class_12976 = class_12974;
        class_12972 = BlockPosUtil7.calcclass_2680(class_12976, d);
        BlockState class_26802 = class_12972;
        if (settingArray != null) {
            if (class_26802 == null) {
                return (3 ^ 3) != 0;
            }
            class_26802 = class_12972;
        }
        BlockState class_26803 = class_26802;
        return ((BlockBehaviour.class_4971)class_26803).method_26204() instanceof LiquidBlock;
    }

    public static boolean calcBool_159(Entity class_12972, boolean bl) {
        BlockState class_26802;
        double d;
        double d2;
        long l = longValue ^ 0x5D3E0E426EDCL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        boolean bl2 = bl;
        Entity class_12973 = class_12972;
        if (bl2) {
            d2 = 0.03;
        } else {
            Minecraft class_3102 = Globals.Minecraft;
            d2 = class_12973 == class_3102.player ? 0.2 : 0.5;
        }
        double d3 = d = -d2;
        Entity class_12974 = class_12973;
        BlockState class_26803 = class_26802 = BlockPosUtil7.calcclass_2680(class_12974, d3);
        if (settingArray != null) {
            if (class_26803 == null) {
                return 3 >> 2;
            }
            class_26803 = class_26802;
        }
        BlockState class_26804 = class_26803;
        return ((BlockBehaviour.class_4971)class_26804).method_26204() instanceof LiquidBlock;
    }

    @Subscribe
    private void setEventInputTick(EventInputTick object) {
        block1: {
            long l = longValue ^ 0x7BB74097F558L;
            BlockPosUtil7 blockPosUtil7 = object2;
            Object object2 = object;
            object = blockPosUtil7;
            if (((BlockPosUtil7)object).enumSetting.getValue() != JesusMode.DOLPHIN) break block1;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            if (BlockPosUtil7.calcBool_158((Entity)class_7462)) {
                ((EventInputTick)object2).getInput().jump((2 ^ 3) != 0);
            }
        }
    }

    @Subscribe
    private void setEventPacketSend_2(EventPacket$Send object) {
        block27: {
            boolean bl;
            ServerboundMoveVehiclePacket class_28332;
            block34: {
                Entity class_12974;
                Setting[] settingArray;
                block33: {
                    boolean bl2;
                    block32: {
                        Entity class_12972;
                        Entity class_12973;
                        block31: {
                            Object object2;
                            block30: {
                                block18: {
                                    int n;
                                    ServerboundMovePlayerPacket class_28282;
                                    block29: {
                                        int n2;
                                        block28: {
                                            block26: {
                                                block19: {
                                                    block20: {
                                                        block22: {
                                                            Entity class_12975;
                                                            int n3;
                                                            block25: {
                                                                int n4;
                                                                block24: {
                                                                    block23: {
                                                                        block21: {
                                                                            Entity class_12976;
                                                                            block17: {
                                                                                long l = longValue ^ 0xB53B26FDA80L;
                                                                                settingArray = ElytraFly.getSettingArray_18();
                                                                                class_12973 = class_12974;
                                                                                if (class_12973.enumSetting.getValue() == JesusMode.DOLPHIN) {
                                                                                    return;
                                                                                }
                                                                                class_12976 = class_12974 = ((EventPacket)object).getPacket();
                                                                                if (settingArray == null) break block17;
                                                                                if (!(class_12976 instanceof ServerboundMovePlayerPacket)) break block18;
                                                                                class_12976 = class_12974;
                                                                            }
                                                                            class_28282 = (ServerboundMovePlayerPacket)class_12976;
                                                                            class_12974 = (IMixinServerboundMovePlayerPacket)class_28282;
                                                                            n = ((JesusMode)((Object)class_12973.enumSetting.getValue())).equals((Object)JesusMode.STRICT);
                                                                            if (settingArray == null) break block19;
                                                                            if (n == 0) break block20;
                                                                            Minecraft class_3102 = Globals.Minecraft;
                                                                            double d = 0.01;
                                                                            boolean bl3 = 4 ^ 5;
                                                                            LocalPlayer class_7462 = class_3102.player;
                                                                            n3 = BlockPosUtil7.calcBool_157((Entity)class_7462, bl3, d);
                                                                            if (settingArray == null) break block21;
                                                                            if (n3 != 0) break block22;
                                                                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                                                            n3 = BlockPosUtil7.calcBool_158((Entity)ChatTypeDecoration);
                                                                        }
                                                                        if (settingArray == null) break block23;
                                                                        if (n3 != 0) break block22;
                                                                        Minecraft SaveAllCommand = Globals.Minecraft;
                                                                        LocalPlayer class_7464 = SaveAllCommand.player;
                                                                        n3 = ((Entity)class_7464).horizontalCollision;
                                                                    }
                                                                    if (settingArray == null) break block24;
                                                                    if (n3 != 0) break block22;
                                                                    Minecraft class_3105 = Globals.Minecraft;
                                                                    boolean bl4 = 3 >> 2;
                                                                    LocalPlayer class_7465 = class_3105.player;
                                                                    n3 = BlockPosUtil7.calcBool_159((Entity)class_7465, bl4) ? 1 : 0;
                                                                }
                                                                if (settingArray == null) break block25;
                                                                if (n3 == 0) break block22;
                                                                Minecraft SaveOffCommand = Globals.Minecraft;
                                                                LocalPlayer class_7466 = SaveOffCommand.player;
                                                                n3 = n4 = ((Entity)class_7466).tickCount % 2;
                                                            }
                                                            if (n3 == 0) {
                                                                Entity class_12975 = class_12974;
                                                                class_12975 = class_12975;
                                                                Minecraft SaveOnCommand = Globals.Minecraft;
                                                                LocalPlayer class_7467 = SaveOnCommand.player;
                                                                class_12977.setY(class_28282.method_12268(((Entity)class_7467).method_23318()) - 0.1);
                                                            } else {
                                                                Entity class_12975 = class_12974;
                                                                class_12975 = class_12975;
                                                                Minecraft NetherFortressStructure = Globals.Minecraft;
                                                                LocalPlayer class_7468 = NetherFortressStructure.player;
                                                                class_12978.setY(class_28282.method_12268(((Entity)class_7468).method_23318()) - 0.11);
                                                            }
                                                            class_12975.setOnGround(false);
                                                            return;
                                                        }
                                                        class_12973.intValue = 5 >> 3;
                                                        return;
                                                    }
                                                    class_12973.intValue = 3 & 4;
                                                    Minecraft class_3109 = Globals.Minecraft;
                                                    boolean bl5 = 5 >> 2;
                                                    LocalPlayer MessageSignature = class_3109.player;
                                                    n = BlockPosUtil7.calcBool_159((Entity)MessageSignature, bl5) ? 1 : 0;
                                                }
                                                if (settingArray == null) break block26;
                                                if (n == 0) break block27;
                                                Minecraft class_31010 = Globals.Minecraft;
                                                LocalPlayer class_74610 = class_31010.player;
                                                n = BlockPosUtil7.calcBool_158((Entity)class_74610);
                                            }
                                            if (settingArray == null) break block28;
                                            if (n != 0) break block27;
                                            Minecraft class_31011 = Globals.Minecraft;
                                            double d = 0.01;
                                            boolean bl6 = 3 & 4;
                                            LocalPlayer class_74611 = class_31011.player;
                                            n = BlockPosUtil7.calcBool_157((Entity)class_74611, bl6, d) ? 1 : 0;
                                        }
                                        if (settingArray == null) break block29;
                                        if (n != 0) break block27;
                                        Minecraft class_31012 = Globals.Minecraft;
                                        LocalPlayer class_74612 = class_31012.player;
                                        n = n2 = ((Entity)class_74612).tickCount % 2;
                                    }
                                    if (n == 0) {
                                        Minecraft class_31013 = Globals.Minecraft;
                                        LocalPlayer class_74613 = class_31013.player;
                                        class_12974.setY(class_28282.method_12268(((Entity)class_74613).method_23318()) + 0.02);
                                        return;
                                    }
                                    break block27;
                                }
                                Minecraft class_31014 = Globals.Minecraft;
                                LocalPlayer class_74614 = class_31014.player;
                                class_12974 = ((Entity)class_74614).method_49694();
                                object = ((EventPacket)object).getPacket();
                                object2 = object;
                                if (settingArray == null) break block30;
                                if (!(object2 instanceof ServerboundMoveVehiclePacket)) break block27;
                                object2 = object;
                            }
                            class_28332 = (ServerboundMoveVehiclePacket)object2;
                            class_12972 = class_12974;
                            if (settingArray == null) break block31;
                            if (class_12972 == null) break block27;
                            class_12972 = class_12974;
                        }
                        double d = 0.01;
                        boolean bl7 = 5 >> 2;
                        Entity class_12979 = class_12972;
                        bl2 = BlockPosUtil7.calcBool_157(class_12979, bl7, d);
                        if (settingArray == null) break block32;
                        if (bl2) break block27;
                        bl2 = ((JesusMode)((Object)class_12973.enumSetting.getValue())).equals((Object)JesusMode.STRICT);
                    }
                    if (!bl2) break block27;
                    object = (IMixinServerboundMoveVehiclePacket)class_28332;
                    boolean bl8 = 4 ^ 5;
                    Entity class_129710 = class_12974;
                    bl = BlockPosUtil7.calcBool_159(class_129710, bl8);
                    if (settingArray == null) break block33;
                    if (!bl) break block27;
                    Entity class_129711 = class_12974;
                    bl = BlockPosUtil7.calcBool_158(class_129711);
                }
                if (settingArray == null) break block34;
                if (bl) break block27;
                double d = 0.01;
                boolean bl9 = 2 ^ 3;
                Entity class_129712 = class_12974;
                bl = BlockPosUtil7.calcBool_157(class_129712, bl9, d);
            }
            if (!bl) {
                double d = 0.2 + new Random().nextDouble() / 3.0;
                object.setPosition(class_28332.position().method_1023(0.0, d, 0.0));
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[124];
        listOfString_2 = new String[124];
        BlockPosUtil7.doVoid_1093();
        map = new HashMap(13);
        long l = longValue ^ 0x69357D527766L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "A\u00e9\u00db\u00bf}\u00d6w\u0081\u00cf\u00cd\u00c5e?q\r\t\u0010E\tu\u00bf[:\f\u00eeH\u00ff\u0012\u00b0\u00d1!\u00cc\u00878+\u0097\u00e4\u00d8b\u00e31\u0092\u00d5\u00a9u\u00ed\u00b8\u000e\u00c04\u00ff\u009a?\u00e5e\u0099\u0089\u00d6\u008e\u00d9\u00c82\u0080\u0082e\\i{\u00e37Wt\u00fd\u009e\u00913#\u001f\u00a8.\u00f4t \u00db\u00c3\u00b7\u0001[\u0096\u00b9";
        int n2 = "A\u00e9\u00db\u00bf}\u00d6w\u0081\u00cf\u00cd\u00c5e?q\r\t\u0010E\tu\u00bf[:\f\u00eeH\u00ff\u0012\u00b0\u00d1!\u00cc\u00878+\u0097\u00e4\u00d8b\u00e31\u0092\u00d5\u00a9u\u00ed\u00b8\u000e\u00c04\u00ff\u009a?\u00e5e\u0099\u0089\u00d6\u008e\u00d9\u00c82\u0080\u0082e\\i{\u00e37Wt\u00fd\u009e\u00913#\u001f\u00a8.\u00f4t \u00db\u00c3\u00b7\u0001[\u0096\u00b9".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BlockPosUtil7.calcString_1138(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                BlockPosUtil7.listOfString[1] = "\u00c0!6\u00ba\u00db\u00d2\u00fe\u00ea";
                BlockPosUtil7.listOfString_2[2] = "java/lang/Double";
                BlockPosUtil7.listOfString_2[14] = "java/lang/Integer";
                BlockPosUtil7.listOfString_2[16] = "java/lang/Boolean";
                BlockPosUtil7.listOfString_2[23] = "java/lang/Void";
                BlockPosUtil7.listOfString_2[42] = "java/lang/Float";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_523(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1138(byte[] byArray) {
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

    private static String calcString_1139(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x255;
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
            BlockPosUtil7.listOfString_1[n2] = BlockPosUtil7.calcString_1138(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1382(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockPosUtil7.calcString_1139(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1578(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1366(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 24;
            case 2 -> 27;
            case 3 -> 63;
            case 4 -> 62;
            case 5 -> 54;
            case 6 -> 43;
            case 7 -> 55;
            case 8 -> 14;
            case 9 -> 36;
            case 10 -> 19;
            case 11 -> 34;
            case 12 -> 2;
            case 13 -> 45;
            case 14 -> 50;
            case 15 -> 39;
            case 16 -> 8;
            case 17 -> 59;
            case 18 -> 9;
            case 19 -> 42;
            case 20 -> 17;
            case 21 -> 56;
            case 22 -> 60;
            case 23 -> 10;
            case 24 -> 0;
            case 25 -> 52;
            case 26 -> 20;
            case 27 -> 12;
            case 28 -> 49;
            case 29 -> 25;
            case 30 -> 40;
            case 31 -> 23;
            case 32 -> 35;
            case 33 -> 53;
            case 34 -> 57;
            case 35 -> 1;
            case 36 -> 33;
            case 37 -> 51;
            case 38 -> 21;
            case 39 -> 16;
            case 40 -> 13;
            case 41 -> 58;
            case 42 -> 37;
            case 43 -> 48;
            case 44 -> 11;
            case 45 -> 41;
            case 46 -> 38;
            case 47 -> 44;
            case 48 -> 47;
            case 49 -> 3;
            case 50 -> 15;
            case 51 -> 32;
            case 52 -> 7;
            case 53 -> 22;
            case 54 -> 61;
            case 55 -> 4;
            case 56 -> 29;
            case 57 -> 28;
            case 58 -> 5;
            case 59 -> 46;
            case 60 -> 18;
            case 61 -> 6;
            case 62 -> 30;
            default -> 26;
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
        BlockPosUtil7.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1093() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">hI|\u0013m\"rK \ty2q\u00001\rq4tZ|\bu!v\u0000\u05d1";
        objectArray[1] = "\\\u0016\u0013tY\u0018\\\u0016\u0004(U\u0017F]\u00046U\u0002A,Vh\rF";
        objectArray[2] = Double.TYPE;
        BlockPosUtil7.listOfString_2[2] = "java/lang/Double";
        objectArray[3] = "__kX}7__|\u0004q8E\u0014|\u001aq-Be-@(n";
        objectArray[4] = "CHkm}\nCH|1q\u0005Y\u0003|/q\u0010^r,r ";
        objectArray[5] = "F(\u000b\u0015^\u0000F(\u001cIR\u000f\\c\u001cWR\u001a[\u0012H\u000f\u0005";
        objectArray[6] = "g3*X9\u0004g3=\u00045\u000b}x=\u001a5\u001ez\tlD`U";
        objectArray[7] = "22M\u0014\u0001l.(OH\u001bx>+\u0004Y\u001fp8.^\u0014\u001at-,\u0004\u014a";
        objectArray[8] = "5Wl\"&(\u001cnp8$t\u0006z`;oe\u0001if~2c\u001aoj>&(=~w$(h\t ";
        objectArray[9] = "S`4,:\u0010S`#p6\u001fI+#n6\nNZq7f";
        objectArray[10] = "\"-+&GO>7)z][.4bkYS(18&TJ$q\u000bdZX,3?";
        objectArray[11] = "G^C`;0G^T<7?]\u0015T\"7*Zd\u0001}n";
        objectArray[12] = "\u001e\u0001\u001d2+P\u001e\u0001\nn'_\u0004J\np'J\u0003;[/u\u0001";
        objectArray[13] = "\u0018\u000f\u0001\u000f!\\\u0018\u000f\u0016S-S\u0002D\u0016M-F\u00055F\u0014\u007f\u0007";
        objectArray[14] = Integer.TYPE;
        BlockPosUtil7.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = "f0.9\u001a\u0007f09e\u0016\b|{9{\u0016\u001d{\nh#D";
        objectArray[16] = Boolean.TYPE;
        BlockPosUtil7.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "l\u0005_p\u0011\u0016l\u0005H,\u001d\u0019vNH2\u001d\fq?\u0018hMO";
        objectArray[18] = "2_8Fg\u001c.E:\u001a}\b>Fq\u000by\u00008C+Ft\u00194\u00039\rt\u001d(_:Fx\u00069X3\r;$2I*\u0004p*<Y:\u000fz\u001b$";
        objectArray[19] = "D\u0001wJ<GX\u001bu\u0016&SH\u0018>\u0007\"[N\u001ddJ'_[\u001f>\u01db";
        objectArray[20] = "\u0006?ayM3\u001a%c%W'\n&(4P4\fcu2K2\u0000#ayz(\u001c U2K2\u0000#a";
        objectArray[21] = "\u000e?,JB\u0013\u0012%.\u0016X\u0007\u0002&e\u0007\\\u000f\u0004#?JQ\u0016\bc-\u0001Q\u0012\u0014?.J]\t\u00058'\u0001\u001e+\u000e)>\bU";
        objectArray[22] = "\fd\u001a.\u0005\u0006%]\u00064\u0007Z?I\u00167LK8Z\u0010r\u0011M#\\\u001c2\u0005\u0006\u0004M\u0001(\u000bF0\u0013";
        objectArray[23] = Void.TYPE;
        BlockPosUtil7.listOfString_2[23] = "java/lang/Void";
        objectArray[24] = "\u0004dZ\u001d/\r\u0018~XA5\u0019\b}\u0013P2\n\u000e8XE8\u0016\u001f8NF?\u000b\bdTQ8V8c_@>\n\u0002tXA\u001f\u0019\u0018s";
        objectArray[25] = "([Y}\u0000~#TH2}f0SA{";
        objectArray[26] = "{$vT[Fg>t\bARw=?\u0019FAqxb\u001f]G}8vTzV`\"x\u0014N";
        objectArray[27] = "\u001d$o;x]\u0016+~t\u0019S\u001d z.";
        objectArray[28] = "W\u0011h^\noK\u000bj\u0002\u0010{[\b!\u0013\u0014s]\r{^\u0019jQMj\u0006\u001dtL\u0010!\u001e\u001dnO\f}\u001bV_N\u0006a\u0004({[\bj\u0004";
        objectArray[29] = "\u0018+SAw@\u0018+D\u001d{O\u0002`D\u0003{Z\u0005\u0011\u0015Z#\u001f";
        objectArray[30] = "\u0006P`hE7\u001aJb4_#\nI)%X0\f\fb0R,\u001d\fs?G'Ggq#Y6*Ci%R.\u0005Ce*R";
        objectArray[31] = "uH\n)+*iR\bu1>yQCd56\u007fT\u0019)8/s\u0014\fd::iI\u0002u*qj[\u000el<+4s n!6ti\bu/:hX\u0002r7;WU\u001bb\t3{C\bu\t>yQ\bs";
        objectArray[32] = "^P\u0012\u0010\u0002\u0000BJ\u0010L\u0018\u0014RI[]\u001c\u001cTL\u0001\u0010\u0011\u0005X\f\u0014]\u0013\u0010BQ\u001aL\u0003[AC\u0016U\u0015\u0001\u001fk8W\b\u001c_q\u0010L\u0006\u0010C@\u001aK\u001e\u0011|M\u0003[&\u0010YK\u0016R\u0015%PA\u001e[\u0004";
        objectArray[33] = "\b\u001c,<\u0003\u0014\b\u001c;`\u000f\u001b\u0012W;~\u000f\u000e\u0015&j*]N";
        objectArray[34] = "Jw_\u0018\u0011\u0006T\u007fEWm\u0012NrF\u0014";
        objectArray[35] = "Z-S`O%Z-D<C*@fD\"C?G\u0017\u0015v\u0010t";
        objectArray[36] = "C'qt0\u0003_=s(*\u0017O>89.\u001fI;bt+\u001b\\98?4\u0013B!et%\u0017A08\u03e6";
        objectArray[37] = "S'\u0017L\u0006?S'\u0000\u0010\n0Il\u0000\u000e\n%N\u001dQWR";
        objectArray[38] = "oyZ\f2NoyMP>Au2MN>TrC\u001c\u0014j";
        objectArray[39] = "0+\u0019ZG\u00130+\u000e\u0006K\u001c*`\u000e\u0018K\t-\u0011^B\u001bK";
        objectArray[40] = "<{9<\u001fq<{.`\u0013~&0.~\u0013k!A~$C*";
        objectArray[41] = "S8\u0012`4fO\"\u0010<.r_![-*zY$\u0001`'cUd\u0000:/\u007fOd%\"'jY8 :/\u007fO";
        objectArray[42] = Float.TYPE;
        BlockPosUtil7.listOfString_2[42] = "java/lang/Float";
        objectArray[43] = "|'\rc\u0016\u000e|'\u001a?\u001a\u0001fl\u001a!\u001a\u0014a\u001dK~C";
        objectArray[44] = "ac!=\u000b\t}y#a\u0011\u001dmzhp\u0015\u0015k\u007f2=\u0010\u0011~}h\u01e0";
        objectArray[45] = "\u00048\u0001eEm\u0018\"\u00039_y\b!H([q\u000e$\u0012e^u\u001b&H\u038e";
        objectArray[46] = "hDRW\u001b\u001dt^P\u000b\u0001\td]\u001b\u001a\u0005\u0001bXAW\b\u0018n\u0018@\r\u0000\u0004t\u0018Z\u001b\u0003\rdBFW9\u0004fOP\u000b \u0006wCA]+\u001dnZQ\u001c\u001b";
        objectArray[47] = "~U)8cXbO+dyLrL`u}DtI:8p]x\t+`tCeT`u}DtI:8xCaR:8T[tI:_\u007f]dS\u001a\u007frF";
        objectArray[48] = "\u001d`omr\rK<k7\u0002\u0003K|e4n1\u001f0:b2fOx:!\u007f\u0006\u001e?l*\u0002";
        objectArray[49] = "Szg\u0001uO@m;\u0019\u000f\u01ae.`;\u0004k^Vz~\u001c}>Ak9\\i\u0004Ta?\u0003\u000f";
        objectArray[50] = "L:%[y{\u0017t3\r\u0007R`\u001a\u0002&JQ{D$\u001dm/Y(\u007fS{y";
        objectArray[51] = "'Zqz+\\a]7{\u0010IsJ.c|{!\rw4!,wNqvmL&\t'}\u0010";
        objectArray[52] = "Y \u001dq\fORq@}vBU=\"v\u0012PUA\u001euGSC.\u0011&\u001cW8";
        objectArray[53] = "\u000e$i/GoYebp+k\t(8wGY]ig-\u001a\u000e^,=sVo\u00020?{+";
        objectArray[54] = "bP\u0011\bqBe\u0006\u0012\n\u001eU~R\u0014[I\u0002$\u0005L7'C/\\\u0012\t&D X";
        objectArray[55] = "\u001b\u0000V@Y\u0016F\u001bX\u0018 \u0007\u0014\u0000mOK\u000b\u0014\u00005E\u001c\u0017\u0001CXVF\u0017@|";
        objectArray[56] = "p`5&\b\u0011eyh(6\u0012yf\u0003K\u000f\u0011$y0u\u000e\u0016+}R$WV+|h1]Pt\u001a";
        objectArray[57] = "g('vCmau2vse=(9~$2bub\u0012C2m.1.\t{6=";
        objectArray[58] = "aKA\u001f\u007f\u0010p\f\n[\u0019\u0012c\u0015I%sMy\u0014Q]i\ba\u00021Z\"\u0000$\u0016QKeK`p";
        objectArray[59] = "tA\u0019\u0006K\u000f{\u001c\u0006f\u01abm,OT\u0018\t\u001djH\u0012\u00192\u0007(D\u000f\u0006J\u001dm\\\u0019f";
        objectArray[60] = "H\u0019\u007f?1\u001d\u0019^)4L\u0013@\f$!\u001bD\u001a\\yMu\u0005\u0011\u0002\"st\u0002\u001e\u0006";
        objectArray[61] = "\u0004\u000b\nHnY\u001e\u001dZJ\u0016X\f\u000bbOmB\u001d\u0016]N\u0016J\u0019HHUv\u001b^\u001eC(yB^H\\\u0012lHX\u0017:";
        objectArray[62] = "|\"iC\"9~m9@X<un\u0018S>,uv7W4Gr/4^8?hj,HX(y-l\\b=s+3:";
        objectArray[63] = "-]^.ud\"\u0000ANe\u0006rAN1o}*V\u001c>\f82]S-w`%\u000f\\N";
        objectArray[64] = "R\u001d\b.\u007f]\u0004A\ft\u000fS\u0004\u0001\u0002wcaVF[ >6\u0000\u0005]brVQB\u000bi\u000f";
        objectArray[65] = "'_G\u001b%vaX\u0001\u001a\u001ecsO\u0018\u0002rQ$\u000fE\\#\u0006.\\\u001b\u001clz`P\u001cY\u001e";
        objectArray[66] = "z\u00075\u001bRw<\u0000s\u001aib.\u0017j\u0002\u0005Pz[5TY\u0007*\u00135\u0017\u0014g{Tc\u001ci";
        objectArray[67] = "5r-U\u0019#:/25\u03e2Am|`K[1+{&J`x, <W^y+/85Z91s\"T\u0006%3{_";
        objectArray[68] = "[\\o\u0010JL\u001d[)\u0011qY\u000fL0\t\u001dk]\u000bjSqV_W4\u000e\tL\u001aO\"n";
        objectArray[69] = "3kqo|H9a>x\u001eB8c0SyY?w!\u001f'\\ep.!&[jtL";
        objectArray[70] = "y2*O\\n :pJ `s-/NLR'ku\u0017\u0010\u0005')\u007fJB;&.pN <fa,K\u001e=an()";
        objectArray[71] = "JRticO\fU2hXZ\u001eB+p4hJ\u000e{/`?JF{t:\u0001KAtpX\u0006\u000b\u000e(uf\u0007\f\u0001,\u0017aGC]))`@LYKx9\u0000LXqm3\u0006\u0013>";
        objectArray[72] = "c]=[)f2\u001akPThkHfE\u0003?1\u00188)m~:F`\u0017ly5B";
        objectArray[73] = "z>d\"l%,b`x\u001c+,\"n{p\u0019}o0- Nx21b'>>5wc\u001c";
        objectArray[74] = "S\u000f\u007fb/\n\u001d\u0003x']\u0013\u000e\u001c||1!ZX&%fv\n]e+,\u000b\u000e\r\"\"]";
        objectArray[75] = "flV\u0000\u0001Hi1I`\u0387*>b\u001b\u001eCZxe]\u001fx@:i@\u0000\u0000Z\u007fqV`\u0012\u0017`jD\u0018\bRx|$";
        objectArray[76] = "Z~.A \u0014](-CO\u0003F|+\u0012\u0018T\u001c+w~v\u0015\u0017r-@w\u0012\u0018v";
        objectArray[77] = "XwN/|jMn\u0013!BiQqn$\rh[pO.Bx\u0001jM\":bDr[B-s\u00032Ox8y\u0005m)";
        objectArray[78] = "\u000b>>jxY\u0000z;z\t\f\u001fy>|e>K=a+\t\u0014\u001ddatp\u0013Kgc\u001bp\u0015\u0016w, 4\u0003\u001eg^";
        objectArray[79] = "WbQoh\\\u0006kP`\u0012\u0000B\u007fVaimYh\u000e{i\u0002V;U\u007f\u0012\u0007\u0006e[ej\u001dC}M\u0005";
        objectArray[80] = "S\tX\u001b$8\u0005U\\AT=\t\u0004VI\u0003mPP\b%=n\u0011YCX9>VP";
        objectArray[81] = "6~~\u0007\u0004crhv\u0017v=\"~z\u0012\u001a\u000fv;#Mv2re~\u0015\u000e(7}hu";
        objectArray[82] = "p\u0007\u000b-MF!@]&0Ct\u0003T8\\q G\u000ed0\u001faOW=\u000e\u001ef@S_\t^)\u001cVa\bY&\u00184fH\u0016z\u001d\ngO\u0019~\u007f]'\u000fTd\u001f\f`Y_\u0019";
        objectArray[83] = "?S>\u0005S\u0000i\u000f:_#\u000eiO4\\O<=\u0003d\u0003\u001bk=KdXAU<Lk\\#R|\u00037Y\u001dS{\f3;\u001a\u00134P6\u0005\u001b\u0014;TTTBT;UnAHRd3";
        objectArray[84] = "\u0003`\u001dW\u001da\u00046\u001eUrv\u001fb\u0018\u0004%!E5GhK`Nl\u001eVJgAh";
        objectArray[85] = "F4B8_,W/R):j),A+X\"V!Z\"@FI2G1^9D)N):";
        objectArray[86] = "510(NDd81'49\u001e\u0015\u0006\u0002u3Y=>,^\u000fhl7-Q";
        objectArray[87] = "S\u0019\u00111\u0014vPN\u00066p~A\u0003.l\blP\u007f\u00101\u0000+J\u001f\u0001vKo,";
        objectArray[88] = "\u001fi+Z \u001e\u0002~/\u001c\u0018\u0453g4/\u0007a\t\u001bz#\u0000${";
        objectArray[89] = "]aY5\rA\u00128P&d\u0015\u0001xV1\b'U9\rk[pU|\u00065\u0006NT{\t1d\u0019Q}\u0006'\u0019\u001d\u0001:\u000fV";
        objectArray[90] = "\u000b\u0005S>j\u0006]YWd\u001a\b]\u0019Ygv:\rZ\b1\u001a\u0007\r\u0002]`b\u001dH\u001aK\u0000";
        objectArray[91] = "Rl\u001a=\u0000*\u0018%A.ls\u000f)K1\u0000ARn\u0012hl&\r6R$\u0010h\u00011\u0017V\u0006fSjG7Q'X5+";
        objectArray[92] = "*~E)@\u0006drBl2\u001fwmF7^-#)\u001cn\nzs,_`C\u0007w|\u0018i2";
        objectArray[93] = "GF\u001f}L8\u0011\u001a\u001b'<=\u001dK\u0011/knM\u0019KCVn\u001bB\u0015;L+\u0003T";
        objectArray[94] = "\u0005Hw60>\u0003\u0015b6\u00006_Hi>Wa\u0001\u001f1R;8T\u001b}9mdPA";
        objectArray[95] = "+\fj3n\u001dw\u0010h;\u0013\u0019|\bo7\u007f++J5h/|-\u0010s6xM,\u0016s=\u0013";
        objectArray[96] = "\u001a\u0015\u0002\u0012H\u0001\u001cN\u0001\u0012v\b\u001aXt\u0016\r\u001f\u0013MI)\u001f\u0003\nI8\u0017\b\u001f\u0015@G\u001a\u0013\u0016\r$";
        objectArray[97] = "[+7o\u000eP\u0014r>|g\u0004\u000728k\u000b6Ssc<[aS6ho\u0005_R1gkg\bW7h}\u001a\f\u0007pa\f";
        objectArray[98] = "W9p}[\u001aXdo\u001d\u041ax[j8x\u001c\u001e]1;x";
        objectArray[99] = "\u0018]F2BR\u0013\u0019C\"3\u0007\f\u001aF$_5X^\u0019|3\u001b\u001d\u0002T1\b_\u000b\nDC";
        objectArray[100] = "B6\u001cpuY\u0014j\u0018*\u0005W\u0014*\u0016)ieDiIw\u0005XD1\u0012.}B\u0001)\u0004N";
        objectArray[101] = "f\u0005) ^,iX6@\u053eN>\u000bd>\u001c>x\f\"?'$:\u0000? _>\u007f\u0018)@\u001e67\u00049~\u001f18\u0000[*\u001a)c\u0007#0_1ug";
        objectArray[102] = ":s\r<\\d4r\u000bkcq:l\fy\u001ff-X\u0000~\u001fj1l\u0016\u0002\r`mr\u0003e\u000e38smm\u00024heWx\b27\u0003";
        objectArray[103] = "\u00036i?M\u0004Twb`!\u0000\u0004:8gM2Rwc>\u0019e\u0013y`}S\u000b\u0005vba!\u000fT!<`Y\u0015\u00119*\u0000";
        objectArray[104] = "\u000bv\\qes]*X+\u0015}]jV(yO\r)\u000fr\u0015r\rqR/mhHiDO";
        objectArray[105] = "\r|}\u000f\u001aX\ru|\u000ewT\u0017{|\u0007 \u0003K' Uw@I.e\u0019\u0019VF,y";
        objectArray[106] = "\fj[VO4]-\r]2:\u0004\u007f\u0000Hem^/\\$\u000b,Uq\u0006\u001a\n+Zu";
        objectArray[107] = "\\wX>\u001e|B~\u0018jx|]r\u001dQC,\u0007/eo\u0000(Hj\u0005>G~C\u0017";
        objectArray[108] = "\u001f@n6JAZKk!/H\tZ_6KC(Gj#FA\u000fK\u0011#L\u001d\u001a\u001ci4][T&";
        objectArray[109] = "B\b+{G\u001cW\rha:\u02ee<\ra{X]M\u001ev'@";
        objectArray[110] = "E. iP_\u000fg{z<\u0006\u0018kqeP4E,+:<S\u001athp@\u001d\u0016s-\u0002\u0006\u001b\u0010tlcZ\u0007\u0012|\u0011";
        objectArray[111] = "\u000e-\u000eA_8_$\u000fN%R%\t!g%e\u0002#\nQ\u00144\u000b\"\u0005";
        objectArray[112] = "R]\u0018O9R\u000eA\u001aGDV\u0005Y\u001dK(dU\u001cF\u0012{3\u0002\u0018\u001aH$K\u0018]\u0002^D";
        objectArray[113] = "&zY-Ma!,Z/\"v:x\\~u!`/\u0001\u0012\u001b`kvZ,\u001agdr";
        objectArray[114] = "?\u000b\u0010:`AiW\u0014`\u0010Oi\u0017\u001ac|}>PA= *=\u0013Jgr\u0014<\u0014Ec\u0010";
        objectArray[115] = ">\u000eu\u000b\u000bix\t3\n0|j\u001e*\u0012\\N:RpD0dh\u0003u\u001aIc>\u0000wu";
        objectArray[116] = "\u0012\u0011`l81\u000f\u0006d*\u0000\u0417j\u0005w6r&QAa>bT";
        objectArray[117] = "Rr\u0010_|e\u0001o\u0006S\u0006\u0096nl\u0010Uw3\toC\u0000v]";
        objectArray[118] = "I!4 \u001a>F|+@\u03fd\\A~?p\u0012!E.xy";
        objectArray[119] = "=\u0007}c!)l\u000e|l[C\r=RB\u0007\u0018=\u0007}c!)l\u000e|l";
        objectArray[120] = "!\u0018>\u001dL[}\f6\u0018tFtj=\u000b\u000eG/\f;V\u001bG";
        objectArray[121] = "\\ '>\u001c\u0002A7#x$\u008f$40dV\u0015\u001fp&lFgK,s?B]^&u`$";
        objectArray[122] = ":\u007f\u0003\u0011\u001d};y\u0003\u001av)kg\u001f\u0010\u001a\u001b7&CJvv~~\u001c\n\u0017*b|\u0014w\u001c<7$\u0013\u0016K}<{\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[123] = "\u0013?\u0003Jw\u0003]3\u0004\u000f\u0005\u001aN,\u0000Ti(\u001ahZ\r9\u007fJm\u0019\u0003t\u0002N=^\n\u0005";
    }

    private static Class calcClass_980(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosUtil7.calcInt_1366(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosUtil7.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2940(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2941(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2942(long l, long l2) {
        int n = BlockPosUtil7.calcInt_1366(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosUtil7.calcClass_980(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosUtil7.calcClass_980(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosUtil7.calcField_2940(clazz3, string2, clazz2)) != null) {
                    BlockPosUtil7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosUtil7.calcField_2941(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosUtil7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosUtil7.calcClass_980(1961445863992887L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2940(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2941(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2942(long l, long l2) {
        int n = BlockPosUtil7.calcInt_1366(l, l2);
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
                clazz3 = BlockPosUtil7.calcClass_980(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosUtil7.calcClass_980(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosUtil7.calcMethod_2940(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosUtil7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosUtil7.calcClass_980(1961445863992887L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosUtil7.calcMethod_2941(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosUtil7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosUtil7.calcClass_980(1961445863992887L, 0L);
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

    private static MethodHandle calcMethodHandle_980(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 's' || c == 'E' || c == '\u00df' || c == '\u00f2') {
                field = BlockPosUtil7.calcField_2942(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosUtil7.calcMethod_2942(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1383(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosUtil7.calcMethodHandle_980(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1579(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosUtil7.class, "calcObject_1382", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil7.class, "calcObject_1383", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

