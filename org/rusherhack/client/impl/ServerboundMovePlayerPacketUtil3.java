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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.LaggerMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundMovePlayerPacketUtil3
extends ToggleableModule {
    private final EnumSetting<LaggerMode> enumSetting;
    private final NumberSetting<Integer> numberSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ServerboundMovePlayerPacketUtil3() {
        long l = longValue ^ 0x6288DEA4FC1L;
        long cfr_ignored_0 = 0x6F0ABA23519095C7L ^ l;
        long cfr_ignored_1 = 0x7A1977C23457CE2DL ^ l;
        super("Lagger", "Spam servers with packets", ModuleCategory.MISC);
        ServerboundMovePlayerPacketUtil3 serverboundMovePlayerPacketUtil3 = this;
        long cfr_ignored_2 = 0x4294F6DCB6FEA4CBL ^ l;
        this.enumSetting = new EnumSetting<LaggerMode>("Mode", LaggerMode.SWAP);
        ServerboundMovePlayerPacketUtil3 serverboundMovePlayerPacketUtil32 = this;
        long cfr_ignored_3 = 0xC3E7DDB21174634L ^ l;
        long cfr_ignored_4 = 0x645EA689BE6805D5L ^ l;
        long cfr_ignored_5 = 0x19F69C453DC27A78L ^ l;
        this.numberSetting = new NumberSetting<Integer>("Packets", 500, 2 ^ 3, 5000);
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.enumSetting;
        settingArray[3 >> 1] = this.numberSetting;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x4AE90AED206EL;
        ServerboundMovePlayerPacketUtil3 serverboundMovePlayerPacketUtil3 = object2;
        Object object2 = object;
        object = serverboundMovePlayerPacketUtil3;
        ((ToggleableModule)object).toggle();
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x582B99AA45AFL;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_10) {
        var2_11 = ServerboundMovePlayerPacketUtil3.longValue ^ 27390367538026L;
        var4_12 = VoidUtil8.getInt_79();
        v0 = this;
        this = var1_10;
        var1_10 = v0;
        block0 : switch (((LaggerMode)var1_10.enumSetting.getValue()).ordinal()) {
            case 0: {
                v1 = var0_1 = 0;
                while (v1 < (Integer)var1_10.numberSetting.getValue()) {
                    var8_13 = Globals.Minecraft;
                    var11_14 = var8_13.player;
                    var15_16 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN);
                    var14_15 = var11_14.connection;
                    ((ClientCommonPacketListenerImpl)var14_15).method_52787((Packet)var15_16);
                    v1 = ++var0_1;
                }
                break;
            }
            case 1: {
                var18_17 = Globals.Minecraft;
                var21_18 = var18_17.player;
                var24_19 = Globals.Minecraft;
                var27_20 = var24_19.player;
                var30_21 = Globals.Minecraft;
                var33_22 = var30_21.player;
                var36_23 = Globals.Minecraft;
                var39_24 = var36_23.player;
                this = new ServerboundMovePlayerPacket.class_2829(((Entity)var21_18).method_23317(), ((Entity)var27_20).method_23318(), ((Entity)var33_22).method_23321(), (boolean)(2 ^ 3), ((Entity)var39_24).horizontalCollision);
                var42_25 = Globals.Minecraft;
                var45_26 = var42_25.player;
                var48_27 = Globals.Minecraft;
                var51_28 = var48_27.player;
                var54_29 = Globals.Minecraft;
                var57_30 = var54_29.player;
                var60_31 = Globals.Minecraft;
                var63_32 = var60_31.player;
                var5_33 = new ServerboundMovePlayerPacket.class_2829(((Entity)var45_26).method_23317(), ((Entity)var51_28).method_23318() + 1.0E-9, ((Entity)var57_30).method_23321(), 5 >> 2, ((Entity)var63_32).horizontalCollision);
                v2 = var6_36 = 3 & 4;
                while (true) {
                    if (v2 >= (Integer)var1_10.numberSetting.getValue() / 2) break block0;
                    var66_39 = Globals.Minecraft;
                    var69_40 = var66_39.player;
                    var73_42 = this;
                    var72_41 = var69_40.connection;
                    ((ClientCommonPacketListenerImpl)var72_41).method_52787((Packet)var73_42);
                    var76_43 = Globals.Minecraft;
                    var79_44 = var76_43.player;
                    var83_46 = var5_33;
                    var82_45 = var79_44.connection;
                    ((ClientCommonPacketListenerImpl)var82_45).method_52787((Packet)var83_46);
                    v2 = ++var6_36;
                }
            }
            case 2: {
                v3 = var0_2 = 0;
                while (v3 < (Integer)var1_10.numberSetting.getValue()) {
                    var86_47 = Globals.Minecraft;
                    var89_48 = var86_47.player;
                    var93_50 = new ServerboundSwingPacket(InteractionHand.MAIN_HAND);
                    var92_49 = var89_48.connection;
                    ((ClientCommonPacketListenerImpl)var92_49).method_52787((Packet)var93_50);
                    v3 = ++var0_2;
                }
                break;
            }
            case 3: {
                v4 = var0_3 = 0;
                while (v4 < (Integer)var1_10.numberSetting.getValue()) {
                    5781629511779131439L ^ var2_11;
                    v5 = var5_34 = 9;
                    block17: while (true) {
                        2529347768110066644L ^ var2_11;
                        if (v5 > 44) break;
                        var96_51 = Globals.Minecraft;
                        var99_52 = var96_51.player;
                        var102_53 = ((Player)var99_52).inventoryMenu.method_7611(var5_34);
                        v6 = var102_53.method_7677();
                        if (var4_12 == 0) ** GOTO lbl103
                        v7 = ItemStack.EMPTY;
                        if (var4_12 == 0) ** GOTO lbl134
                        while (true) {
                            if (v6 == v7) ** GOTO lbl116
                            v6 = var6_37;
lbl103:
                            // 2 sources

                            var105_54 = v6;
                            v5 = (int)ItemUtils.isArmor(var105_54);
                            if (var4_12 == 0) continue block17;
                            if (v5 != 0) {
                                var108_55 = var6_37;
                                v5 = var108_55.method_7947();
                                if (var4_12 == 0) continue block17;
                                if (v5 == 3 >> 1) {
                                    InventoryUtils.clickSlot(var5_34, (boolean)(3 & 5));
                                }
                            }
lbl116:
                            // 6 sources

                            v5 = ++var5_34;
                            continue block17;
                            break;
                        }
                        break;
                    }
                    v8 = var5_34 = 5;
                    while (true) {
                        308786083776926564L ^ var2_11;
                        if (v8 > 8) break;
                        var111_56 = Globals.Minecraft;
                        var114_57 = var111_56.player;
                        var117_58 = ((Player)var114_57).inventoryMenu.method_7611(var5_34);
                        v9 = var117_58.method_7677();
                        if (var4_12 == 0) ** GOTO lbl137
                        v7 = ItemStack.EMPTY;
lbl134:
                        // 2 sources

                        if (var4_12 == 0) ** continue;
                        if (v6 == v7) ** GOTO lbl150
                        v9 = var6_37;
lbl137:
                        // 2 sources

                        var120_59 = v9;
                        v8 = (int)ItemUtils.isArmor(var120_59);
                        if (var4_12 == 0) continue;
                        if (v8 != 0) {
                            var123_60 = var6_37;
                            v8 = var123_60.method_7947();
                            if (var4_12 == 0) continue;
                            if (v8 == (3 & 5)) {
                                InventoryUtils.clickSlot(var5_34, (boolean)(4 ^ 5));
                            }
                        }
lbl150:
                        // 6 sources

                        v8 = ++var5_34;
                    }
                    v4 = ++var0_3;
                }
                break;
            }
            case 4: {
                4840779769382778463L ^ var2_11;
                this = "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK";
                v10 = var5_35 = 3 >> 2;
                block20: while (v10 < (Integer)var1_10.numberSetting.getValue()) {
                    for (BlockEntity v11 : WorldUtils.getBlockEntities((boolean)(3 & 4))) {
                        if (var4_12 != 0) {
                            v10 = v11 instanceof SignBlockEntity;
                            if (var4_12 == 0) continue block20;
                            if (v10 == 0) continue;
                            v11 = var7_63;
                        }
                        var7_63 = (SignBlockEntity)v11;
                        var126_66 = Globals.Minecraft;
                        var129_61 = var126_66.player;
                        var132_62 = var7_63;
                        9031235632659080984L ^ var2_11;
                        3416000313341416446L ^ var2_11;
                        3777344756472670116L ^ var2_11;
                        3416000313341416446L ^ var2_11;
                        var136_65 = new ServerboundSignUpdatePacket(var132_62.method_11016(), (boolean)(2 ^ 3), "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK", "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK", "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK", "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK");
                        var135_64 = var129_61.connection;
                        ((ClientCommonPacketListenerImpl)var135_64).method_52787((Packet)var136_65);
                        if (var4_12 != 0) continue;
                    }
                    v10 = ++var5_35;
                }
                break;
            }
            case 5: {
                v12 = var0_4 = 0;
                while (true) {
                    if (v12 >= (Integer)var1_10.numberSetting.getValue() / 4) break block0;
                    var139_72 = Globals.Minecraft;
                    var142_74 = var139_72.player;
                    var146_78 = new ServerboundSetCarriedItemPacket(2);
                    var145_76 = var142_74.connection;
                    ((ClientCommonPacketListenerImpl)var145_76).method_52787((Packet)var146_78);
                    var149_80 = Globals.Minecraft;
                    var152_82 = var149_80.player;
                    var155_84 = Globals.Minecraft;
                    var158_86 = var155_84.player;
                    var162_68 = new ServerboundMovePlayerPacket.class_5911((boolean)(4 ^ 5), ((Entity)var158_86).horizontalCollision);
                    var161_67 = var152_82.connection;
                    ((ClientCommonPacketListenerImpl)var161_67).method_52787((Packet)var162_68);
                    var165_69 = Globals.Minecraft;
                    var168_70 = var165_69.player;
                    var172_73 = new ServerboundSetCarriedItemPacket(2);
                    var171_71 = var168_70.connection;
                    ((ClientCommonPacketListenerImpl)var171_71).method_52787((Packet)var172_73);
                    var175_75 = Globals.Minecraft;
                    var178_77 = var175_75.player;
                    var181_79 = Globals.Minecraft;
                    var184_81 = var181_79.player;
                    var188_85 = new ServerboundMovePlayerPacket.class_5911(3 >> 1, ((Entity)var184_81).horizontalCollision);
                    var187_83 = var178_77.connection;
                    ((ClientCommonPacketListenerImpl)var187_83).method_52787((Packet)var188_85);
                    v12 = ++var0_4;
                }
            }
            case 7: {
                v13 = var0_5 = 0;
                while (v13 < (Integer)var1_10.numberSetting.getValue()) {
                    var191_90 = Globals.Minecraft;
                    var194_87 = var191_90.player;
                    var198_89 = new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, 5 >> 3, RusherHackAPI.getServerState().getPlayerYaw(), RusherHackAPI.getServerState().getPlayerPitch());
                    var197_88 = var194_87.connection;
                    ((ClientCommonPacketListenerImpl)var197_88).method_52787((Packet)var198_89);
                    v13 = ++var0_5;
                }
                break;
            }
            case 8: {
                v14 = var0_6 = 0;
                while (v14 < (Integer)var1_10.numberSetting.getValue()) {
                    var201_92 = Globals.Minecraft;
                    var204_93 = var201_92.player;
                    var207_94 = Globals.Minecraft;
                    var211_96 = new ServerboundPlayerCommandPacket((Entity)var207_94.player, ServerboundPlayerCommandPacket.class_2849.START_SPRINTING);
                    var210_95 = var204_93.connection;
                    ((ClientCommonPacketListenerImpl)var210_95).method_52787((Packet)var211_96);
                    var214_97 = Globals.Minecraft;
                    var217_98 = var214_97.player;
                    var220_99 = Globals.Minecraft;
                    var224_91 = new ServerboundPlayerCommandPacket((Entity)var220_99.player, ServerboundPlayerCommandPacket.class_2849.STOP_SPRINTING);
                    var223_100 = var217_98.connection;
                    ((ClientCommonPacketListenerImpl)var223_100).method_52787((Packet)var224_91);
                    v14 = ++var0_6;
                }
                break;
            }
            case 9: {
                v15 = var0_7 = 0;
                while (v15 < (Integer)var1_10.numberSetting.getValue()) {
                    var227_102 = Globals.Minecraft;
                    var230_103 = var227_102.player;
                    var233_104 = Globals.Minecraft;
                    var236_105 = var233_104.player;
                    var240_107 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.START_DESTROY_BLOCK, ((Entity)var236_105).method_24515(), Direction.DOWN);
                    var239_106 = var230_103.connection;
                    ((ClientCommonPacketListenerImpl)var239_106).method_52787((Packet)var240_107);
                    var243_108 = Globals.Minecraft;
                    var246_109 = var243_108.player;
                    var249_110 = Globals.Minecraft;
                    var252_111 = var249_110.player;
                    var256_101 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.STOP_DESTROY_BLOCK, ((Entity)var252_111).method_24515(), Direction.DOWN);
                    var255_112 = var246_109.connection;
                    ((ClientCommonPacketListenerImpl)var255_112).method_52787((Packet)var256_101);
                    v15 = ++var0_7;
                }
                break;
            }
            case 10: {
                v16 = var0_8 = 0;
                while (v16 < (Integer)var1_10.numberSetting.getValue()) {
                    var259_113 = Globals.Minecraft;
                    var262_114 = var259_113.player;
                    var265_115 = Globals.Minecraft;
                    var269_117 = new ServerboundPlayerCommandPacket((Entity)var265_115.player, ServerboundPlayerCommandPacket.class_2849.START_FALL_FLYING);
                    var268_116 = var262_114.connection;
                    ((ClientCommonPacketListenerImpl)var268_116).method_52787((Packet)var269_117);
                    v16 = ++var0_8;
                }
                break;
            }
            case 11: {
                v17 = var0_9 = 0;
                while (v17 < (Integer)var1_10.numberSetting.getValue()) {
                    var272_118 = Globals.Minecraft;
                    var275_119 = var272_118.player;
                    v18 = 3 & 5;
                    var279_121 = new ServerboundPaddleBoatPacket(v18, v18);
                    var278_120 = var275_119.connection;
                    ((ClientCommonPacketListenerImpl)var278_120).method_52787((Packet)var279_121);
                    v17 = ++var0_9;
                }
                break;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ServerboundMovePlayerPacketUtil3.longValue = VectorUtil.calcUtil3_2(-4184194818355354803L, -4084271172133424948L, MethodHandles.lookup().lookupClass()).calcLong_10(80428655932144L);
                        ServerboundMovePlayerPacketUtil3.listOfObject = new Object[90];
                        ServerboundMovePlayerPacketUtil3.listOfString_2 = new String[90];
                        ServerboundMovePlayerPacketUtil3.doVoid_512();
                        ServerboundMovePlayerPacketUtil3.map = new HashMap<K, V>(13);
                        var11 = ServerboundMovePlayerPacketUtil3.longValue ^ 132575309667432L;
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
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "`\u00a4\u0092B\u00d1y7\u0010\u008e\u0014\u00a4&\u00f3\\\u008a\n\u0010\u008bXDC\u001c\r\u00dep\fi\u008fp\\\u00f2\u00b9\u00b7\u00c0a\u00f1v\u00c0f\u0093\u00a4mG\u0019\u001e\u008c\u0082\u008f\u00d0a\u00db\u007f\u0013\b!`\u00dbM\u000f\u00d2\u00aa\u00dcX\u00a2\u00d6\u009d\u00d9.\u00ca\u00c3\u0081tx1.\u008f\u00dc\u00dac\u00f3m\u00db\u0014\u001c\u0097=\u008b\u00d4\u00ff\u0094\u00a7\u00ae\u00f8<\u0006\u00d9P#\u00d3:\u00bc\\?-\u00eeVoS\u00c1\u00d2\u00c18\u00f2\u008a\t\u00ed\u00e2\u00ac\u008f%\u00c6\u001b\u00d3Y\u00b6\u00e7\u00ad\u00c8\u00c1\u00b6\u00fa\u00b1\u008d\u00ef\u0002z\u0081\u00d8\u00ca}\u0084\u00fbB\b\u00b6\u00cb\u0096Z\u008b>\u00f9\u00a2\u0014-\u0001\u00bdN\u0085\u00c3\u00ff\u0093\u00c3\u00c8\u00cb\u00f2\u001d\u00ff\u00c8G\u00e7H\u00f8_'\u00fc\u009c<\u00a0\u0000e\u0085\u00f1f\u001eX\u008b\"F<\u00f2z;\u00e5\u0095\u00d4\u001a\u00c6\n\bE\u008b\u00bd\u0096\u00a4\u0093\u00d0\u00f2\u00e8\f\u0013\u0006\u009d \u00a1\u00a1I\u00c6\u00b0\u00faQ\u0082\u00b6\u00aa\u0087\u00b7\u00ae\u00d88\u00fe\u0005\u00d2\u00c4\u00b6\u00b0TYS\u00c2\u0084\u00d3\u00cdU:T\u00aa'~\u00a8\u00ab\u0019\u00e0H&\u0017G&\u00c7\u00a1'Hy\u00db\u00cf\u00ae\u00fb\u00e1\u00b2\u00a44\u0092\u00abe\u0095\u00db\u00c3\u001dR\u00fe\u00aa4U)\u00bcxR=\u00c0\u00c0-E\u008b<\u00a9\u001f\u00de\u00a9\u0093\f\u009d?\u0014\u00ba\u001b\u00c0\u0092\u0095n\u001a\u00f8\u008b\u00f3f\u008e_V\u008e\u00c8\u00bedN\u00c0\u0083\u008f3\u00d1\u00e3\u0011\u00d6XMn\u0099n\u0096)\u00e2\u00f0\u00beA\u00a92'\u00b2\u0013S\u00fd\u00fa\u001555,<\u00e7\u00ae\u00a9\u00f4]S\u00d5\u00b1\u00cd\u0081\u00f9\u00f7\u00a3\u00cf\u0006\u00fd|P\u00deI\u00a9f\u0084o\r,t\u00e69\u0081OV\u00bfg,&\u00b6\u00e5\u00f8\u008c=\u00e9'&\u00e3\u00ffQ\u001b\u0096\u008cj\u001e\u009a\u00fb\u008ax\u0081\u00cb\u00e5\u0004\u0081\u00d8;q\u00d0\u00f0Y\n\u00e3\u0085]\u00ed\u0004\u009aWsz\u00e4\u00ff\u00b6\u008a\u00caV\u0010\u009dx\u00e2$\u00c3\u0082\u000b\u00109\u0017N\u0092\u00ad\u0092\u001d\u0080v\u00b9\u00f4\u00d0\b?\u00f9t\u00d0\u0085N<\u0019j[6\u0087J\u00b78MG\u00b9\u00dd\u0003\b\u00fb9\u00eb\u00ad~R\u00afx\u00908\u000fr\u0091?\f\u00c2\u0006Cf\u00c2\u0096\u00b6`\u00ef\u00be\u00fdz\u0010\u001aAm\u00006\u00da\u00a0Y\u00f5\u00a6NZ{n\u001d+\u00ec\u009e3\u009d\u00d8-;\u00b5\u0091V\u00f3\u00b3\u00db:Nc,\u00c4\u0019\u00d4PQ\u000f\u00abkG\u00c7\u009e\u0096\u00bf\u001co;9\u00db\u00bc\u00c1\u0081\u00bdnE\u001aT\u00b2\u001eu\u0098\u00f5\u00a9\u00d3O\u00cd\u0004\u00a6\u0001>%\u00c0\u0095\u00c2.'\b\u0015q\u0094\u001f\u0010?\u00b2\u00e8A5\u00d5\\\u00af\u009ec\u00efbe\u0091\u00b3]L\u00c0%\u0080K\u00a4\u000f\u00afM^\u00fcSK\u00ec\u00d2|\u00ec\u00cb\u0016\u00bd\u00d7\u00d7.\u00bbye\u00fa\u001d\u0087R\r\u007f\u00a2\u00e3a\u00ee\u00e8NK\u008c'\u00ee!c\u00897\n\u0001;\u00de\u00e8\u008e/\u00fb<Dd\u00b7\u00ea&\u0006\bN";
                        var19_6 = "`\u00a4\u0092B\u00d1y7\u0010\u008e\u0014\u00a4&\u00f3\\\u008a\n\u0010\u008bXDC\u001c\r\u00dep\fi\u008fp\\\u00f2\u00b9\u00b7\u00c0a\u00f1v\u00c0f\u0093\u00a4mG\u0019\u001e\u008c\u0082\u008f\u00d0a\u00db\u007f\u0013\b!`\u00dbM\u000f\u00d2\u00aa\u00dcX\u00a2\u00d6\u009d\u00d9.\u00ca\u00c3\u0081tx1.\u008f\u00dc\u00dac\u00f3m\u00db\u0014\u001c\u0097=\u008b\u00d4\u00ff\u0094\u00a7\u00ae\u00f8<\u0006\u00d9P#\u00d3:\u00bc\\?-\u00eeVoS\u00c1\u00d2\u00c18\u00f2\u008a\t\u00ed\u00e2\u00ac\u008f%\u00c6\u001b\u00d3Y\u00b6\u00e7\u00ad\u00c8\u00c1\u00b6\u00fa\u00b1\u008d\u00ef\u0002z\u0081\u00d8\u00ca}\u0084\u00fbB\b\u00b6\u00cb\u0096Z\u008b>\u00f9\u00a2\u0014-\u0001\u00bdN\u0085\u00c3\u00ff\u0093\u00c3\u00c8\u00cb\u00f2\u001d\u00ff\u00c8G\u00e7H\u00f8_'\u00fc\u009c<\u00a0\u0000e\u0085\u00f1f\u001eX\u008b\"F<\u00f2z;\u00e5\u0095\u00d4\u001a\u00c6\n\bE\u008b\u00bd\u0096\u00a4\u0093\u00d0\u00f2\u00e8\f\u0013\u0006\u009d \u00a1\u00a1I\u00c6\u00b0\u00faQ\u0082\u00b6\u00aa\u0087\u00b7\u00ae\u00d88\u00fe\u0005\u00d2\u00c4\u00b6\u00b0TYS\u00c2\u0084\u00d3\u00cdU:T\u00aa'~\u00a8\u00ab\u0019\u00e0H&\u0017G&\u00c7\u00a1'Hy\u00db\u00cf\u00ae\u00fb\u00e1\u00b2\u00a44\u0092\u00abe\u0095\u00db\u00c3\u001dR\u00fe\u00aa4U)\u00bcxR=\u00c0\u00c0-E\u008b<\u00a9\u001f\u00de\u00a9\u0093\f\u009d?\u0014\u00ba\u001b\u00c0\u0092\u0095n\u001a\u00f8\u008b\u00f3f\u008e_V\u008e\u00c8\u00bedN\u00c0\u0083\u008f3\u00d1\u00e3\u0011\u00d6XMn\u0099n\u0096)\u00e2\u00f0\u00beA\u00a92'\u00b2\u0013S\u00fd\u00fa\u001555,<\u00e7\u00ae\u00a9\u00f4]S\u00d5\u00b1\u00cd\u0081\u00f9\u00f7\u00a3\u00cf\u0006\u00fd|P\u00deI\u00a9f\u0084o\r,t\u00e69\u0081OV\u00bfg,&\u00b6\u00e5\u00f8\u008c=\u00e9'&\u00e3\u00ffQ\u001b\u0096\u008cj\u001e\u009a\u00fb\u008ax\u0081\u00cb\u00e5\u0004\u0081\u00d8;q\u00d0\u00f0Y\n\u00e3\u0085]\u00ed\u0004\u009aWsz\u00e4\u00ff\u00b6\u008a\u00caV\u0010\u009dx\u00e2$\u00c3\u0082\u000b\u00109\u0017N\u0092\u00ad\u0092\u001d\u0080v\u00b9\u00f4\u00d0\b?\u00f9t\u00d0\u0085N<\u0019j[6\u0087J\u00b78MG\u00b9\u00dd\u0003\b\u00fb9\u00eb\u00ad~R\u00afx\u00908\u000fr\u0091?\f\u00c2\u0006Cf\u00c2\u0096\u00b6`\u00ef\u00be\u00fdz\u0010\u001aAm\u00006\u00da\u00a0Y\u00f5\u00a6NZ{n\u001d+\u00ec\u009e3\u009d\u00d8-;\u00b5\u0091V\u00f3\u00b3\u00db:Nc,\u00c4\u0019\u00d4PQ\u000f\u00abkG\u00c7\u009e\u0096\u00bf\u001co;9\u00db\u00bc\u00c1\u0081\u00bdnE\u001aT\u00b2\u001eu\u0098\u00f5\u00a9\u00d3O\u00cd\u0004\u00a6\u0001>%\u00c0\u0095\u00c2.'\b\u0015q\u0094\u001f\u0010?\u00b2\u00e8A5\u00d5\\\u00af\u009ec\u00efbe\u0091\u00b3]L\u00c0%\u0080K\u00a4\u000f\u00afM^\u00fcSK\u00ec\u00d2|\u00ec\u00cb\u0016\u00bd\u00d7\u00d7.\u00bbye\u00fa\u001d\u0087R\r\u007f\u00a2\u00e3a\u00ee\u00e8NK\u008c'\u00ee!c\u00897\n\u0001;\u00de\u00e8\u008e/\u00fb<Dd\u00b7\u00ea&\u0006\bN".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil3.calcString_387(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0087-Cy{\b\u009d\u00bc\u00ab\n\u00b9\u0099\u00c2\u00c1\u00934\u0084\u00eb\u00e2; \u0003\u00b3\\\f\u00be\u0085\u00ddc\u00e7S\u009e\u00fd\u00ef\u0082e\u000fA\u001b{E\u0098\u00fd\u00c9\u0091\u0086\u009f\u00ac\u00ed\u00f7pu\b\u0084\u00fb\u001e\u00b8jp\u00ca\u00ac\"\u001a>\u00a0\u00f4\u001d)@\u008dsPE\u0093\u00cb\u00bf=N\nq\u0010\u008e\u00c4a\u009f\u0091#\u009a?\u0090\u0086)\u00d4\u00c9\u00b7_\u00d9\u0010\u00b0G\u00d1q\u00dco\u00b6\u00e8^\u00a2=\f\u0088\u0010\u00ad\u000fG\\\u00de\u00b1\u0017\u00c6n\n\u0004\u00ef\u00c7V\u0013%/\u00b7\u00d8\u001c\u00e1Om\u00bf*\u00ec\u00d4\u00cf\u000b\u0005\u00ad\u0089/\u00de\u00dd\u0011\u0004n~\u0080\u009c\u0017T\u0091\u00ceic)\u00f3%\u00ac\u007f\u0097\u0013\u00fc\f\u0007$\u00c5\u001f\u0095\u00cb\u00f8\u001d\u0084\u0091s\u00a3S\u00ff\u00c3h\u00e0\u009f.\u00a1<\u00dci\u00a4\u00d5\t\u00bc\u001a\u0092#\u000b\u00e4\u00d6\u00e5\u0001\u00fc\u00c1\u00de\u00a7\u009f\u0088)g\u00ea\\\u00feHhN\u00a3\u00bc\u0092Qc\u009f~\f\u0082l\u00a7\u00063\u00af8\u00b7\u00d6.\"LUU@Z";
                            var19_6 = "\u0087-Cy{\b\u009d\u00bc\u00ab\n\u00b9\u0099\u00c2\u00c1\u00934\u0084\u00eb\u00e2; \u0003\u00b3\\\f\u00be\u0085\u00ddc\u00e7S\u009e\u00fd\u00ef\u0082e\u000fA\u001b{E\u0098\u00fd\u00c9\u0091\u0086\u009f\u00ac\u00ed\u00f7pu\b\u0084\u00fb\u001e\u00b8jp\u00ca\u00ac\"\u001a>\u00a0\u00f4\u001d)@\u008dsPE\u0093\u00cb\u00bf=N\nq\u0010\u008e\u00c4a\u009f\u0091#\u009a?\u0090\u0086)\u00d4\u00c9\u00b7_\u00d9\u0010\u00b0G\u00d1q\u00dco\u00b6\u00e8^\u00a2=\f\u0088\u0010\u00ad\u000fG\\\u00de\u00b1\u0017\u00c6n\n\u0004\u00ef\u00c7V\u0013%/\u00b7\u00d8\u001c\u00e1Om\u00bf*\u00ec\u00d4\u00cf\u000b\u0005\u00ad\u0089/\u00de\u00dd\u0011\u0004n~\u0080\u009c\u0017T\u0091\u00ceic)\u00f3%\u00ac\u007f\u0097\u0013\u00fc\f\u0007$\u00c5\u001f\u0095\u00cb\u00f8\u001d\u0084\u0091s\u00a3S\u00ff\u00c3h\u00e0\u009f.\u00a1<\u00dci\u00a4\u00d5\t\u00bc\u001a\u0092#\u000b\u00e4\u00d6\u00e5\u0001\u00fc\u00c1\u00de\u00a7\u009f\u0088)g\u00ea\\\u00feHhN\u00a3\u00bc\u0092Qc\u009f~\f\u0082l\u00a7\u00063\u00af8\u00b7\u00d6.\"LUU@Z".length();
                            var16_7 = 56;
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
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil3.calcString_387(var21_9).intern();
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
                ServerboundMovePlayerPacketUtil3.listOfString = var20_3;
                ServerboundMovePlayerPacketUtil3.listOfString_1 = new String[8];
                ServerboundMovePlayerPacketUtil3.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "f\u00a7/\u00e5\u00d8\u00d8\u00bfw\u0093\"UD6\\\u00baP\u00ef\u00a6H|\u00de\u0000~W";
                var5_15 = "f\u00a7/\u00e5\u00d8\u00d8\u00bfw\u0093\"UD6\\\u00baP\u00ef\u00a6H|\u00de\u0000~W".length();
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
                    var4_14 = "\u00f0\u000b\u00fa\u00de\u0004\u00d2\u00b3\u0092>\u0015\u001e[\u0094\u00b3\u00f2\u0005";
                    var5_15 = "\u00f0\u000b\u00fa\u00de\u0004\u00d2\u00b3\u0092>\u0015\u001e[\u0094\u00b3\u00f2\u0005".length();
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
        ServerboundMovePlayerPacketUtil3.listOfLong = var6_12;
        ServerboundMovePlayerPacketUtil3.listOfInteger = new Integer[5];
        ServerboundMovePlayerPacketUtil3.listOfString[0] = "`\u00d4\u00aav0I\u00fbM";
        ServerboundMovePlayerPacketUtil3.listOfString[4] = "\u009b\u0082s\u00ac\u00a0Gy\u00b3";
        ServerboundMovePlayerPacketUtil3.listOfString_2[1] = "java/lang/Void";
        ServerboundMovePlayerPacketUtil3.listOfString_2[10] = "java/lang/Boolean";
        ServerboundMovePlayerPacketUtil3.listOfString_2[20] = "java/lang/Integer";
        ServerboundMovePlayerPacketUtil3.listOfString_2[27] = "java/lang/Float";
        ServerboundMovePlayerPacketUtil3.listOfString_2[31] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_238(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_387(byte[] byArray) {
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

    private static String calcString_388(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C46;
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
            ServerboundMovePlayerPacketUtil3.listOfString_1[n2] = ServerboundMovePlayerPacketUtil3.calcString_387(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_584(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundMovePlayerPacketUtil3.calcString_388(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_649(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_581(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C01;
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
            ServerboundMovePlayerPacketUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_582(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundMovePlayerPacketUtil3.calcInt_581(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_650(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_583(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 8;
            case 2 -> 4;
            case 3 -> 25;
            case 4 -> 29;
            case 5 -> 41;
            case 6 -> 9;
            case 7 -> 54;
            case 8 -> 23;
            case 9 -> 35;
            case 10 -> 56;
            case 11 -> 61;
            case 12 -> 59;
            case 13 -> 50;
            case 14 -> 32;
            case 15 -> 60;
            case 16 -> 48;
            case 17 -> 2;
            case 18 -> 51;
            case 19 -> 5;
            case 20 -> 55;
            case 21 -> 11;
            case 22 -> 1;
            case 23 -> 49;
            case 24 -> 37;
            case 25 -> 7;
            case 26 -> 27;
            case 27 -> 58;
            case 28 -> 3;
            case 29 -> 46;
            case 30 -> 36;
            case 31 -> 0;
            case 32 -> 18;
            case 33 -> 34;
            case 34 -> 17;
            case 35 -> 57;
            case 36 -> 24;
            case 37 -> 26;
            case 38 -> 39;
            case 39 -> 42;
            case 40 -> 13;
            case 41 -> 16;
            case 42 -> 21;
            case 43 -> 19;
            case 44 -> 63;
            case 45 -> 45;
            case 46 -> 15;
            case 47 -> 20;
            case 48 -> 38;
            case 49 -> 43;
            case 50 -> 22;
            case 51 -> 10;
            case 52 -> 52;
            case 53 -> 28;
            case 54 -> 44;
            case 55 -> 6;
            case 56 -> 31;
            case 57 -> 53;
            case 58 -> 40;
            case 59 -> 12;
            case 60 -> 14;
            case 61 -> 33;
            case 62 -> 47;
            default -> 30;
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
        ServerboundMovePlayerPacketUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_512() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0017$*]B\u0019\u000b>(\u0001X\r\u001b=c\u0010\\\u0005\u001d89]Q\u001c\u0011x+\u0016Q\u0018\r$(]]\u0003\u001c#!\u0016\u001e8\u00171*\u001fU\r\u001a:(>_\b\r:(";
        objectArray[1] = Void.TYPE;
        ServerboundMovePlayerPacketUtil3.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "\u0015\u0010:\u0017t(\t\n8Kn<\u0019\tsZi/\u001fL.\\r)\u0013\f:\u0017C3\u000f\u000f\u000e\\r)\u0013\f:";
        objectArray[3] = "0\u0006\u0006AO<;\t\u0017\u000e2$(\u000e\u001eG";
        objectArray[4] = "\u0018UL\u0017\u0007W\u0004ONK\u001dC\u0014L\u0005Z\u0019K\u0012I_\u0017\u001cO\u0007K\u0005\u01b8";
        objectArray[5] = ".\u0001\u0006L\u0011u.\u0001\u0011\u0010\u001dz4J\u0011\u000e\u001do3;EVJ";
        objectArray[6] = "w$0\u0015~Ww$'IrXmo'WrMj\u001ev\b \u0006";
        objectArray[7] = "\u0000>ck\u0011q\u0000>t7\u001d~\u001aut)\u001dk\u001d\u0004%}H.J8{$\u000fk1i/qK";
        objectArray[8] = ",\"B*;c,\"Uv7l6iUh7y1\u0018\u00073o3";
        objectArray[9] = "6\u0003\u0006\u007fbn*\u0019\u0004#xz:\u001aO2|r<\u001f\u0015\u007fqk0_\u0014%yw*_(%uv\f\u0005\b=c";
        objectArray[10] = Boolean.TYPE;
        ServerboundMovePlayerPacketUtil3.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "\u0007@Kgw\u001c\u0007@\\;{\u0013\u001d\u000b\\%{\u0006\u001az\r\u007f(@";
        objectArray[12] = "\t7'\u001dF\u0007\t70AJ\b\u0013|0_J\u001d\u0014\r`\u0002\u001b";
        objectArray[13] = "@#01;M\\92m!YL:y|&JJ\u007f$z=LF?01\u001a][%>q.";
        objectArray[14] = "!P\u00155),*_\u0004zH\"!T\u0000 ";
        objectArray[15] = "O0\u0007+\u0003\nS*\u0005w\u0019\u001eC)Nf\u001e\rEl\u0013`\u0005\u000bI,\u0007+?\nM \u0005w\"\u001aT6\tk\u0016";
        objectArray[16] = "Q\u0013\u0018\u0018U^Q\u0013\u000fDYQKX\u000fZYDL)^\u000e\f\u000f\u001b\u0015\u0000WKD`DT\u0002\u0001";
        objectArray[17] = "8d\u0006$YE$~\u0004xCQ4}OiGY2x\u0015$J@>8\u0014~B\\$86eY\\3C\u0015cGC";
        objectArray[18] = "wx\b`\u0018;ip\u0012/z'nm";
        objectArray[19] = "\r^k\u001fN,\r^|CB#\u0017\u0015|]B6\u0010d.\u0006\u0011v";
        objectArray[20] = Integer.TYPE;
        ServerboundMovePlayerPacketUtil3.listOfString_2[20] = "java/lang/Integer";
        objectArray[21] = "bW $,1bW7x >x\u001c7f +\u007fme=rm";
        objectArray[22] = "\u001egtd|U\u0002}v8fA\u0012~=)bI\u0014{gdoP\u0018;f>gL\u0002;|(dE\u0012a`d^L\u0010lv8CE\u0002fr-k";
        objectArray[23] = "|W\u0013Dy$b_\t\u000b\u001e%sD\u0004Q8#";
        objectArray[24] = "Y``pFuRoq?!wGdqt\u001a";
        objectArray[25] = "\u0016/nZ)p\n5l\u00063d\u001a6'\u00177l\u001c3}Z:u\u0010s|\u00002i\ns@\u001a-`\u0017)f\u0006\"P\r4e\u0007";
        objectArray[26] = "%Q\u0017)xH9K\u0015ub\\)H^dfT/M\u0004)kM#\r\u0003~yI/N^NYX8U\u0015uYI+W\u0015";
        objectArray[27] = Float.TYPE;
        ServerboundMovePlayerPacketUtil3.listOfString_2[27] = "java/lang/Float";
        objectArray[28] = "\u0016yhd\\\u0004\ncj8F\u0010\u001a`!)B\u0018\u001ce{dG\u001c\tg!\u02d9";
        objectArray[29] = "\u0019\u000f`\u0015\u0005\u0016\u0019\u000fwI\t\u0019\u0003DwW\t\f\u00045\"\b\\";
        objectArray[30] = "jmrz%\bjme&)\u0007p&e8)\u0012wW4aqW";
        objectArray[31] = Double.TYPE;
        ServerboundMovePlayerPacketUtil3.listOfString_2[31] = "java/lang/Double";
        objectArray[32] = "sRkee%oHi9\u007f1\u007fK\"({9yNxe~=lL\"\u0337";
        objectArray[33] = "\\q\u0015{s\u0010\\q\u0002'\u007f\u001fF:\u00029\u007f\nAKSf+I";
        objectArray[34] = "\u0007\u00062i\u001be\u0007\u0006%5\u0017j\u001dM%+\u0017\u007f\u001a<wrG";
        objectArray[35] = "WZYR1%WZN\u000e=*M\u0011N\u0010=?J`\u001cNjt";
        objectArray[36] = "id\u0018i\u0012Yu~\u001a5\bMe}Q$\fEcx\u000bi\tAvzQ\u013b";
        objectArray[37] = "?\u0012.Zss#\b,\u0006ig3\u000bg\u0017mo5\u000e=Z`v9N\u000e\u0018nd1\f:";
        objectArray[38] = "!W\u001fES$=M\u001d\u0019I0-NV\bM8+K\fE@!'\u000b*\u001eR9+W0\nB:\u000fu1";
        objectArray[39] = "[!#0JFG;!lPRW8j}TZQ=00YC]}\"{YGA!!0U\\P&({\u0016~[71r]pU'!yWAM";
        objectArray[40] = "\u001fCWpZ\u0013\u0003YU,@\u0007\u0013Z\u001e=D\u000f\u0015_DpI\u0016\u0019\u001fV;I\u0012\u0005CUpE\t\u0014D\\;\u0006+\u001fUE2M";
        objectArray[41] = "\u0016H2o\u0015m?q.u\u00171%e>v\\ \"v83\u0001&9p4s\u0015m\u001ea)i\u001b-*?";
        objectArray[42] = "%OE<\u0005\roTZ0`\u0012sNKf\f $\u000e\u00168]w\"YJ:\u0012F{QF|`";
        objectArray[43] = ">H)V,`\u007fJn\u0007Itb\u001d7\u0006\u001e#9AmZI';\no\u000f3f9M>";
        objectArray[44] = "\t\u0012=\u000f|SV]&M\u0011_VA:\u001fF\u0001\u000f\u0017as/\u000fTP3\u0011p@O\u0012";
        objectArray[45] = "\u001f q5Wv\u0013;n?,6\u0019#|2k&p*ag\\w\u0000\u007f8!AH\u001f q5Wv\u0013;n?,";
        objectArray[46] = "py\b\u0017\u0004>4)\u0006V|?5ZLO\u001b$N-\bI\u00003,rGRB^qwTIG5)qMK|";
        objectArray[47] = "aQ\u0002)t&+J\u001d%\u00112;A\bxFak\u0013R\u0014.88OW\u007fv>!M";
        objectArray[48] = "\b\u0019'auUMC(f\u0010YZ\u0000$g|k\u000eE|9.<\u000b\u0017%;b\rR\u001f)}\u0010";
        objectArray[49] = "T?^B\u0001z\u00149\rDox\u0000=-N\u0014o\t(\u0010q\u0006s\u0010,a\u0015\u000b'\u00013\u000bBSk]A";
        objectArray[50] = "\u0005CL(q3N\u0019\u000fh\u0011lTDR4F;\n\u0013\nX*\u007f[\u0014S\"`dD\u0018";
        objectArray[51] = "\u0010\r\u001bU2:\\\u0012\u001cVC9L\u0010=\u0005'+LlR\u0013%/^\n\u001e\r--!";
        objectArray[52] = "fp\u0016M\u007fi/9\\M\u0006\u0215]\"CQzm4u^\rx";
        objectArray[53] = "\u0010\u000bblg?\u0018\u000ek2\u0005#\u001b\u000finRt@S=?\u0005'\u0013\rc`w/\u0016\u0004=";
        objectArray[54] = "\u001bCP\u000b\u001f\u0017ZA\u0017Zz\u0003G\u0016N[-T\u001cJ\u0014\u0006zP\u001e\u0001\u0016R\u0000\u0011\u001cFG";
        objectArray[55] = ">?fY}4>)3\u0007A\u0015\u0005\u001c\u0012c;({}e\u0007;>.#";
        objectArray[56] = "S?h(\u000b'F7t{y(U-N'\u001e,[\u001cb?\u0018;Y<\u007fCF#Z2?(\u001e%C0\u0004(\u0002=@ab\u007fH$_Q";
        objectArray[57] = "EAEj!kWDA<SwDTG5?E\u0016\u0016\u001ekS\u007fI\u0010Wm#*\u0010VJR>uQEDb=y\u0017\u0015'";
        objectArray[58] = "FL\u000bh\u00199X\u0014Sn'v(\u001f\f`K(BHT,\u0017Z\u0012AX<U0E\u0019\u0014`'";
        objectArray[59] = "6\u007f5'\u001f\u0005&yq!o_4`4[^F?i7=\u0012X7kH";
        objectArray[60] = "\u0012U\u0013\u0000p\u001d\u001eN\f\n\u000bB\u001bN=\u0003o^\u00102\u000e\n3SBB[SuN}";
        objectArray[61] = "xBFSCX/\b_Ls_oTFB\u000fYi9SD\u000eBc\u0005CBJD\u0013";
        objectArray[62] = "81f\u0018K#&7 \u0015-%<65\u001fv*?+^\u0011Mv(h.D\u001405Wa\u0018O-c<9\u001eV/Xno\fJ($>>\f\u0014N";
        objectArray[63] = "yXXz\u0017d2\nUejxo\u000e\u0005y\u0016ox:\t~\u0016cd\u000e\u001f\u0002\u0011m=\u001a\u0002c\u0003}a\u0013d;[re\u0007\u0018k\nr;a";
        objectArray[64] = "\u007f\u0013`T^%|\u001f&\u0004=p\u007f\bx^QB-J'\u0006=+,\u0017dT_tc\f&9";
        objectArray[65] = "zr=0Cmjty631|f\u0006!C-\u0015\"$.Pj~z\"7RQ";
        objectArray[66] = "Dq*A|\r\u001b>1\u0003\u0011\n\u00173)Z}8E~u\u0002\u0011\u0002\u001aw9\u0002aWC1$=";
        objectArray[67] = ")l\u0011\u0005!h&7\t\u0000S{%!+\u001e:e%'+\u001b/\u007f(]\u0012\u0001!+*a\u001dF=rH";
        objectArray[68] = "{\\-\u000fuvkP'N\u001fqc^>\u0015vr\u0019_?Ko)i\nf\rr\u0016";
        objectArray[69] = ",{P[V'0c[\r;r\"`\u000b\u0006W@r&TQ\u0004\u0017,b\f\u0006\u0000w&-\u0011\u0004;.~l\f\u0007G~/lRa";
        objectArray[70] = "lM\u0007\u0016q3c\u0016\u001f\u0013\u0003 `\u0000=\rj>`\u00064\u0000|Ol\u0007\u0017Vasc@\u000b\u000f\u0003";
        objectArray[71] = "\u001f\u001a6^A~U\u0001)R$aI\u001b8\u0004HS\u001e\\cY\u001d\u0004@\u0019`Y@jA\u000e<\\$";
        objectArray[72] = "`'\u0018$\u0004$fb\u0003~b\u0488\u00051\u0002v\u0012zud[0\u000fE";
        objectArray[73] = "h\u0000D-\u001c\u00107RI-!\u0013oU@$vD7\u0000\u001fs!\u001b6XAuLDdUA";
        objectArray[74] = "\u001a\u001dY&]\u0006\u0012\u0018Px?\u001a\u0011\u0019R$hMJE\u0006r?\u001e\u0019\u001bX*M\u0016\u001c\u0012\u0006";
        objectArray[75] = "A\nd\u001ec>\u000b\u0011{\u0012\u0006*\u001b\u001anOQ{FF:#j-\u0018OxZx(\u001c\u0019";
        objectArray[76] = "CE\u0003G1\u000b\n\fIGH\u000fx\u0018WF:V\u0006\u0012T\\!f\u001e\u001aINx\u0018\u0014\u0019SUH";
        objectArray[77] = "\u0006\u001cAe\u0002#_\u0014M#p|[\u001aD2'+\u0002F\u0010fp.Q\u0016\u001b,AwY\u001a]";
        objectArray[78] = "wy%/\u0001b6{b~dv+,;\u007f3!pp`(d%r;cv\u001edp|2";
        objectArray[79] = "*R\tA)\u000b`I\u0016ML\u001fpB\u0003\u0010\u001bJ \u0013[|/\u0016*\u0015\nL3\u000e!C";
        objectArray[80] = "=}\u001a\u000b\u0012awf\u0005\u0007w~k|\u0014Q\u001bL<;O\u000fG\u001bb~L\f\u0013uci\u0010\tw";
        objectArray[81] = "\u0014z_\u000e#P]3\u0015\u000eZ\u00d3/x\u0011J7SB8\u0017\u00191";
        objectArray[82] = "j&\u001aZ#_0r\\^C\u000bl!\u0002\\\u0014X=tV0$\u000fq&\u0006\n~[7\"";
        objectArray[83] = "hCR\u001d\u0005Mi\u0005\rs\u0016Q;S\t\u001ej\u000feL\n\u0015\u0016_4LTs";
        objectArray[84] = "{\f[\u0013Z~fY\u0002\u001a%\u016d\u0003\nZRI6i]\u0002\u001e\u0015D9T\u000e\u000eW.n\fBR%";
        objectArray[85] = "1-.\u0003mc\"js\u0004\u00006\"Q.\nz#)`eP9c";
        objectArray[86] = "_Ws\u0000^rWRz^<nTSx\u0002k9\u000f\u000f,W<j\\Qr\fNbYX,";
        objectArray[87] = "<c!x0fvx>tUyjb/\"9K=%t|j\u001cc`w\u007f1rbw+zU";
        objectArray[88] = "'\u0002%*\t#9\r{3m&3\u000e\u001b?\u001773\b\u001b.\u000453r!c\u000f6,\u000e.8\u00173^";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "b'.\u001cQ\\r+$];g_\u0000\u0004`YRr56\u0000I^xt";
    }

    private static Class calcClass_449(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundMovePlayerPacketUtil3.calcInt_583(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundMovePlayerPacketUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1347(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1348(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1349(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil3.calcInt_583(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundMovePlayerPacketUtil3.calcClass_449(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundMovePlayerPacketUtil3.calcClass_449(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundMovePlayerPacketUtil3.calcField_1347(clazz3, string2, clazz2)) != null) {
                    ServerboundMovePlayerPacketUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundMovePlayerPacketUtil3.calcField_1348(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundMovePlayerPacketUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundMovePlayerPacketUtil3.calcClass_449(1006176074141656L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1347(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1348(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1349(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil3.calcInt_583(l, l2);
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
                clazz3 = ServerboundMovePlayerPacketUtil3.calcClass_449(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundMovePlayerPacketUtil3.calcClass_449(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundMovePlayerPacketUtil3.calcMethod_1347(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundMovePlayerPacketUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundMovePlayerPacketUtil3.calcClass_449(1006176074141656L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundMovePlayerPacketUtil3.calcMethod_1348(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundMovePlayerPacketUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundMovePlayerPacketUtil3.calcClass_449(1006176074141656L, 0L);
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

    private static MethodHandle calcMethodHandle_449(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == '\u00e3' || c == 'f' || c == '\u00e7') {
                field = ServerboundMovePlayerPacketUtil3.calcField_1349(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundMovePlayerPacketUtil3.calcMethod_1349(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_585(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundMovePlayerPacketUtil3.calcMethodHandle_449(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_651(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil3.class, "calcObject_584", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil3.class, "calcInt_582", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil3.class, "calcObject_585", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

