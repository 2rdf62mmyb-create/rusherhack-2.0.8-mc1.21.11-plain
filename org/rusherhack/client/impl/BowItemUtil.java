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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.BowSpamMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BowItemUtil
extends ToggleableModule {
    private final EnumSetting<BowSpamMode> enumSetting;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_2) {
        block11: {
            block10: {
                block9: {
                    block8: {
                        block7: {
                            var2_3 = BowItemUtil.longValue ^ 87422194986209L;
                            var4_4 = AutoTotem.getIntArray_18();
                            var5_5 = this;
                            var6_6 = Globals.Minecraft;
                            var9_7 = var6_6.player;
                            v0 = var9_7.method_6115();
                            if (var4_4 != null) break block7;
                            if (v0 == 0) break block8;
                            v0 = (Integer)var5_5.numberSetting.getValue();
                        }
                        if (v0 != 0) break block9;
                    }
                    return;
                }
                var12_8 = Globals.Minecraft;
                var15_9 = var12_8.player;
                var18_10 = ((LivingEntity)var15_9).method_6030();
                var1_2 = var18_10.method_7909();
                var21_11 = var18_10;
                v1 = ItemUtils.isRangedWeapon(var21_11);
                if (var4_4 == null) {
                    if (v1 == 0) {
                        return;
                    }
                    var24_12 = Globals.Minecraft;
                    var27_13 = var24_12.player;
                    v1 = ((LivingEntity)var27_13).method_6048();
                }
                var0_1 = v1;
                cfr_temp_0 = (double)BowItem.method_7722((int)v1) - 0.1;
                v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                if (var4_4 != null) break block10;
                if (v2 < 0) break block11;
                v2 = var0_1;
            }
            v3 = var1_2 instanceof BowItem;
            if (var4_4 != null) ** GOTO lbl48
            if (v3 != 0) {
                v3 = 3;
                v4 = var5_5;
            } else {
                3998768703837233069L ^ var2_3;
                v3 = 10;
lbl48:
                // 2 sources

                v4 = var5_5;
            }
            if (v2 < Math.max(v3, (Integer)v4.numberSetting.getValue())) break block11;
            var30_14 = Globals.Minecraft;
            var34_15 = var30_14.player;
            var33_16 = Globals.Minecraft.gameMode;
            var33_16.method_2897((Player)var34_15);
        }
    }

    public BowItemUtil() {
        long l = longValue ^ 0xE301747AB7CL;
        long cfr_ignored_0 = 0x2A8031B62E584DF4L ^ l;
        long cfr_ignored_1 = 0x2B49A136B54993DDL ^ l;
        super("BowSpam", "Spam arrows", ModuleCategory.COMBAT);
        BowItemUtil bowItemUtil = this;
        long cfr_ignored_2 = 0x4F7773A23CF53595L ^ l;
        long cfr_ignored_3 = 0x703D4CEEB162D55L ^ l;
        this.numberSetting = new NumberSetting<Integer>("Ticks", 3, 5 >> 3, 21);
        BowItemUtil bowItemUtil2 = this;
        long cfr_ignored_4 = 0x61CDF3ED30A7CD41L ^ l;
        bowItemUtil.enumSetting = new EnumSetting<BowSpamMode>("BowBomb", BowSpamMode.OFF);
        BowItemUtil bowItemUtil3 = this;
        long cfr_ignored_5 = 0x796A68D6BB4424E6L ^ l;
        this.booleanSetting = new BooleanSetting("Others", 3 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x276E4CDEE0E1L;
            if (this.enumSetting.getValue() != BowSpamMode.OFF) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.numberSetting;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        long l = longValue ^ 0x66981E06D17BL;
        int[] nArray = AutoTotem.getIntArray_18();
        BowItemUtil bowItemUtil = object2;
        Object object2 = object;
        Object object3 = object = bowItemUtil;
        if (nArray == null) {
            if (((BowItemUtil)object3).enumSetting.getValue() == BowSpamMode.OFF) return;
            object3 = object;
        }
        int n = super.calcBool_119(((EventPacket)object2).getPacket());
        if (nArray == null) {
            if (n == 0) {
                return;
            }
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            ServerboundPlayerCommandPacket class_28482 = new ServerboundPlayerCommandPacket((Entity)MonsterRoomFeature.player, ServerboundPlayerCommandPacket.class_2849.START_SPRINTING);
            ClientPacketListener TrapezoidHeight = class_7462.connection;
            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28482);
            if (nArray != null) return;
            n = ((BowSpamMode)((Object)((BowItemUtil)object).enumSetting.getValue())).ordinal();
        }
        block0 : switch (n) {
            case 1: {
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                Minecraft class_3105 = Globals.Minecraft;
                LocalPlayer class_7464 = class_3105.player;
                Minecraft SaveOffCommand = Globals.Minecraft;
                LocalPlayer class_7465 = SaveOffCommand.player;
                Minecraft SaveOnCommand = Globals.Minecraft;
                LocalPlayer class_7466 = SaveOnCommand.player;
                Minecraft NetherFortressStructure = Globals.Minecraft;
                LocalPlayer class_7467 = NetherFortressStructure.player;
                ServerboundMovePlayerPacket.class_2829 class_28292 = new ServerboundMovePlayerPacket.class_2829(((Entity)class_7464).method_23317(), ((Entity)class_7465).method_23318() - 0.0642, ((Entity)class_7466).method_23321(), (3 ^ 3) != 0, ((Entity)class_7467).horizontalCollision);
                ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
                ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28292);
                if (nArray == null) break;
            }
            case 2: {
                int n2;
                int n3 = n2 = 0;
                while (true) {
                    long cfr_ignored_0 = 0x7E1510BBA8480934L ^ l;
                    if (n3 >= 50) break block0;
                    Minecraft class_3109 = Globals.Minecraft;
                    LocalPlayer class_7468 = class_3109.player;
                    Minecraft class_31010 = Globals.Minecraft;
                    LocalPlayer MessageSignature = class_31010.player;
                    Minecraft class_31011 = Globals.Minecraft;
                    LocalPlayer class_74610 = class_31011.player;
                    Minecraft class_31012 = Globals.Minecraft;
                    LocalPlayer class_74611 = class_31012.player;
                    Minecraft class_31013 = Globals.Minecraft;
                    LocalPlayer class_74612 = class_31013.player;
                    ServerboundMovePlayerPacket.class_2829 class_28293 = new ServerboundMovePlayerPacket.class_2829(((Entity)MessageSignature).method_23317() + new Random().nextDouble() / 10000.0, ((Entity)class_74610).method_23318() + 1.0E-8, ((Entity)class_74611).method_23321() + new Random().nextDouble() / 10000.0, (3 ^ 3) != 0, ((Entity)class_74612).horizontalCollision);
                    ClientPacketListener NoopRenderer = class_7468.connection;
                    ((ClientCommonPacketListenerImpl)NoopRenderer).method_52787((Packet)class_28293);
                    Minecraft class_31014 = Globals.Minecraft;
                    LocalPlayer class_74613 = class_31014.player;
                    Minecraft class_31015 = Globals.Minecraft;
                    LocalPlayer class_74614 = class_31015.player;
                    Minecraft class_31016 = Globals.Minecraft;
                    LocalPlayer class_74615 = class_31016.player;
                    Minecraft class_31017 = Globals.Minecraft;
                    LocalPlayer class_74616 = class_31017.player;
                    Minecraft class_31018 = Globals.Minecraft;
                    ++n2;
                    LocalPlayer class_74617 = class_31018.player;
                    ServerboundMovePlayerPacket.class_2829 class_28294 = new ServerboundMovePlayerPacket.class_2829(((Entity)class_74614).method_23317(), ((Entity)class_74615).method_23318(), ((Entity)class_74616).method_23321(), 5 >> 2, ((Entity)class_74617).horizontalCollision);
                    ClientPacketListener class_6345 = class_74613.connection;
                    ((ClientCommonPacketListenerImpl)class_6345).method_52787((Packet)class_28294);
                    if (nArray != null) return;
                    n3 = n2;
                }
            }
        }
        Minecraft class_31019 = Globals.Minecraft;
        LocalPlayer class_74618 = class_31019.player;
        Minecraft class_31020 = Globals.Minecraft;
        ServerboundPlayerCommandPacket class_28483 = new ServerboundPlayerCommandPacket((Entity)class_31020.player, ServerboundPlayerCommandPacket.class_2849.STOP_SPRINTING);
        ClientPacketListener TraceCallbacks = class_74618.connection;
        ((ClientCommonPacketListenerImpl)TraceCallbacks).method_52787((Packet)class_28483);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x3C98B588C985L;
        return String.valueOf(this.numberSetting.getValue());
    }

    /*
     * Unable to fully structure code
     */
    private boolean calcBool_119(Packet<?> var1_1) {
        block9: {
            block10: {
                block13: {
                    block14: {
                        block11: {
                            block12: {
                                var2_2 = BowItemUtil.longValue ^ 93933119533853L;
                                var4_3 = AutoTotem.getIntArray_18();
                                v0 = this;
                                this = var1_1 /* !! */ ;
                                var1_1 /* !! */  = v0;
                                v1 = this instanceof ServerboundPlayerActionPacket;
                                if (var4_3 == null) {
                                    if (v1) {
                                        v2 = var5_4 = (ServerboundPlayerActionPacket)this;
                                        if (var4_3 == null) {
                                            if (v2.method_12363() == ServerboundPlayerActionPacket.class_2847.RELEASE_USE_ITEM) {
                                                var6_5 = Globals.Minecraft;
                                                var9_6 = var6_5.player;
                                                var12_7 = ((LivingEntity)var9_6).method_6030();
                                                return ItemUtils.isRangedWeapon(var12_7);
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        v2 = this;
                                    }
                                    v1 = v2 instanceof ServerboundUseItemPacket;
                                }
                                if (var4_3 != null) break block9;
                                if (!v1) break block10;
                                var5_4 = (ServerboundUseItemPacket)this;
                                v1 = (Boolean)var1_1 /* !! */ .booleanSetting.getValue();
                                if (var4_3 != null) break block9;
                                if (!v1) break block10;
                                var15_8 = Globals.Minecraft;
                                var19_9 = var5_4.method_12551();
                                var18_10 = var15_8.player;
                                var22_11 = ((LivingEntity)var18_10).method_5998(var19_9);
                                this = var22_11.method_7909();
                                v3 = this instanceof EggItem;
                                if (var4_3 != null) break block11;
                                if (v3) break block12;
                                v3 = this instanceof SnowballItem;
                                if (var4_3 != null) break block11;
                                if (v3) break block12;
                                v3 = this instanceof EnderpearlItem;
                                if (var4_3 != null) break block11;
                                if (v3) break block12;
                                v4 = this instanceof ThrowablePotionItem;
                                if (var4_3 != null) break block13;
                                if (!v4) break block14;
                            }
                            v3 = true;
                        }
                        return v3;
                    }
                    v4 = false;
                }
                return v4;
            }
            v1 = false;
        }
        return v1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        BowItemUtil.longValue = VectorUtil.calcUtil3_2(-8537589830807450505L, 6511851201817936526L, MethodHandles.lookup().lookupClass()).calcLong_10(52313079685243L);
                        BowItemUtil.listOfObject = new Object[87];
                        BowItemUtil.listOfString_2 = new String[87];
                        BowItemUtil.doVoid_861();
                        BowItemUtil.map = new HashMap<K, V>(13);
                        var11 = BowItemUtil.longValue ^ 132649301509337L;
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
                        var17_5 = "\u00e3\u00e6b\u00935(n\u00ce\u00c8x\\\u00c9OQn|\u00108/\u00ea&\u008c\u00b6\u00cbB\u0012\u00e4z\u008dL\u00afz\u00ad \u00a5\u00db|'3\u008ck\u00b8\u00aa|&\"\u00c5\u0017\u00ce\u00bb\u0013q\u0010\u00cf\u0087nP\u00b9\u00e0\u00d8\u00ea4}\u00dfK\u001c";
                        var19_6 = "\u00e3\u00e6b\u00935(n\u00ce\u00c8x\\\u00c9OQn|\u00108/\u00ea&\u008c\u00b6\u00cbB\u0012\u00e4z\u008dL\u00afz\u00ad \u00a5\u00db|'3\u008ck\u00b8\u00aa|&\"\u00c5\u0017\u00ce\u00bb\u0013q\u0010\u00cf\u0087nP\u00b9\u00e0\u00d8\u00ea4}\u00dfK\u001c".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = BowItemUtil.calcString_844(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0003\u000bY\u00d9\u00a8\u0092\t\u00a2\u00fb\u00f4bz\u00a5\u00ce,\u00ce8hM\u008e\u00d6O\u0012K_;\u00fa\u00a3\u00e2[\u001e\u0012\u0010T\n\u00e7*h\u0095\u0094@\u00a7\u00a1sW\u00c3\u00aaI1";
                            var19_6 = "\u0003\u000bY\u00d9\u00a8\u0092\t\u00a2\u00fb\u00f4bz\u00a5\u00ce,\u00ce8hM\u008e\u00d6O\u0012K_;\u00fa\u00a3\u00e2[\u001e\u0012\u0010T\n\u00e7*h\u0095\u0094@\u00a7\u00a1sW\u00c3\u00aaI1".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = BowItemUtil.calcString_844(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                BowItemUtil.listOfString = var20_3;
                BowItemUtil.listOfString_1 = new String[5];
                BowItemUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u0005k\u00f3\u0096xP\r\u0012\t\r(\u00ee\u008bCU\u00cc\u0001\u00e8\u008b\u001a\u00c9\u00d6\u00dc\u00a8";
                var5_15 = "\u0005k\u00f3\u0096xP\r\u0012\t\r(\u00ee\u008bCU\u00cc\u0001\u00e8\u008b\u001a\u00c9\u00d6\u00dc\u00a8".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        BowItemUtil.listOfLong = var6_12;
        BowItemUtil.listOfInteger = new Integer[3];
        BowItemUtil.listOfString_2[12] = "java/lang/Boolean";
        BowItemUtil.listOfString_2[22] = "java/lang/Void";
        BowItemUtil.listOfString_2[23] = "java/lang/Integer";
        BowItemUtil.listOfString_2[27] = "java/lang/Float";
        BowItemUtil.listOfString_2[39] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_405(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_844(byte[] byArray) {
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

    private static String calcString_845(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E0E;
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
            BowItemUtil.listOfString_1[n2] = BowItemUtil.calcString_844(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1064(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BowItemUtil.calcString_845(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1210(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1055(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4114;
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
            BowItemUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1056(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BowItemUtil.calcInt_1055(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1211(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1057(long l, long l2) {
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
            case 1 -> 27;
            case 2 -> 49;
            case 3 -> 40;
            case 4 -> 21;
            case 5 -> 25;
            case 6 -> 5;
            case 7 -> 26;
            case 8 -> 38;
            case 9 -> 28;
            case 10 -> 24;
            case 11 -> 11;
            case 12 -> 53;
            case 13 -> 45;
            case 14 -> 32;
            case 15 -> 52;
            case 16 -> 55;
            case 17 -> 48;
            case 18 -> 33;
            case 19 -> 51;
            case 20 -> 37;
            case 21 -> 17;
            case 22 -> 8;
            case 23 -> 22;
            case 24 -> 23;
            case 25 -> 9;
            case 26 -> 54;
            case 27 -> 34;
            case 28 -> 7;
            case 29 -> 59;
            case 30 -> 16;
            case 31 -> 2;
            case 32 -> 42;
            case 33 -> 44;
            case 34 -> 18;
            case 35 -> 31;
            case 36 -> 57;
            case 37 -> 14;
            case 38 -> 56;
            case 39 -> 35;
            case 40 -> 60;
            case 41 -> 58;
            case 42 -> 10;
            case 43 -> 39;
            case 44 -> 0;
            case 45 -> 19;
            case 46 -> 61;
            case 47 -> 43;
            case 48 -> 50;
            case 49 -> 12;
            case 50 -> 29;
            case 51 -> 30;
            case 52 -> 36;
            case 53 -> 41;
            case 54 -> 1;
            case 55 -> 63;
            case 56 -> 20;
            case 57 -> 6;
            case 58 -> 15;
            case 59 -> 46;
            case 60 -> 4;
            case 61 -> 47;
            case 62 -> 3;
            default -> 13;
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
        BowItemUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_861() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "%@.1\u0004X%@9m\bW?\u000b9s\bB8zh']\u0007oF6~\u001aB\u0014\u0017b+^";
        objectArray[1] = "+/gk(P+/p7$_1dp)$J6\u0015$qs";
        objectArray[2] = "\u0018fY\"\u0010l\u0018fN~\u001cc\u0002-N`\u001cv\u0005\\\u001c>K=";
        objectArray[3] = "L\u000b[\\U\u0015L\u000bL\u0000Y\u001aV@L\u001eY\u000fQ1\u001eE\u0001E";
        objectArray[4] = "]62h\\zA,04FnQ/{%BfW*!hGbB({\u0462";
        objectArray[5] = "O94\u0012\u001a\u0002O9#N\u0016\rUr#P\u0016\u0018R\u0003q\tF";
        objectArray[6] = "+q\u0010V[\u007f+q\u0007\nWp1:\u0007\u0014We6KWI\u0006";
        objectArray[7] = "O@*F\u0005eSZ(\u001a\u001fqCYc\u000b\u0018bE\u001c>\r\u0003dI\\*F$uTF$\u0006\u0010";
        objectArray[8] = "\u000b\t<vf\u0002\u0000\u0006-9\u0007\f\u000b\r)c";
        objectArray[9] = "X\u00035X}\bX\u0003\"\u0004q\u0007BH\"\u001aq\u0012E9sN(W";
        objectArray[10] = "U\b\u0011\u000b{HU\b\u0006WwGOC\u0006IwRH2W\u001d\"\u0017";
        objectArray[11] = "Zly\u001fW|QchP;\u007f_aj\u001f\u0017";
        objectArray[12] = Boolean.TYPE;
        BowItemUtil.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "=\u0003B\u0018#y!\u0019@D9m1\u001a\u000bU=e7\u001fQ\u00180|;_PB8`!_lB4a\u0007\u0005LZ\"";
        objectArray[14] = "MZ\t\u0002n\u0017Q@\u000b^t\u0003AC@Os\u0010G\u0006\u001dIh\u0016KF\t\u0002^\rMD\u000bMr1G\\\u001aEr\u0005";
        objectArray[15] = "\u0007K(}F}\u001bQ*!\\i\u000bRa0Xa\rW;}]e\u0018Ua\u01fe";
        objectArray[16] = "=(";
        objectArray[17] = "fJ\f@H9zP\u000e\u001cR-jSE\rV%lV\u001f@[<`\u0016,\u0002U.hT\u0018";
        objectArray[18] = "\u007f\u0007p3\u0013V\u007f\u0007go\u001fYeLgq\u001fLb=5*G\r";
        objectArray[19] = "\u0005\u0018]^)G\u0019\u0002_\u00023S\t\u0001\u0014\u00134@\u000fDI\u0015/F\u0003\u0004]^\u0015G\u0007\b_\u0002\bW\u001e\u001eS\u001e<";
        objectArray[20] = "\u0012\u001eW\u0006R\u0011\u0012\u001e@Z^\u001e\bU@D^\u000b\u000f$\u0015\u001b\t";
        objectArray[21] = "?\u000f^`j\u0001?\u000fI<f\u000e%DI\"f\u001b\"5\u001bx2_";
        objectArray[22] = Void.TYPE;
        BowItemUtil.listOfString_2[22] = "java/lang/Void";
        objectArray[23] = Integer.TYPE;
        BowItemUtil.listOfString_2[23] = "java/lang/Integer";
        objectArray[24] = "s6P\u0003\u0015wx9ALvzm?";
        objectArray[25] = "\u000f`m\u0007\u0007\n\u0004o|H`\b\u0011d|\u0003[";
        objectArray[26] = "If0LG\tIf'\u0010K\u0006S-'\u000eK\u0013T\\uU\u001fS";
        objectArray[27] = Float.TYPE;
        BowItemUtil.listOfString_2[27] = "java/lang/Float";
        objectArray[28] = "`lp^O!|vr\u0002U5lu9\u0013Q=jpc^T9\u007fr9\u03e9";
        objectArray[29] = "X)R\u001b{)D3PGa=T0\u001bVf.RuFP}(^5R\u001bL2B6fP}(^5R";
        objectArray[30] = "_z^*oBC`\\vuVSc\u0017gq^UfM*|GY&_a|CEz\\*pXT}Ua3z_lLhxtQ|\\crEI";
        objectArray[31] = "iN\u0014sn4uT\u0016/t eW]>p(cR\u0007su,vP]\u03d5";
        objectArray[32] = "BgkO =Ihz\u0000]%ZosI";
        objectArray[33] = "E\n\u001778M[\u0002\rxpMA\b\u0015?yV\u0001)\u000e9z]N\u00052#fHC\u0002\u0004$";
        objectArray[34] = "[3qCp\"G)s\u001fj6W*8\u000en>Q/bCc']op\bc#A3sCo8P4z\b,\u001a[%c\u0001g";
        objectArray[35] = "we\u0006\nO\u0013^\\\u001a\u0010MODH\n\u0013\u0006^C[\fV[XX]\u0000\u0016O\u0013\u007fL\u001d\fASK\u0012";
        objectArray[36] = "M(0m\"HQ2218\\A1y <TG4#m1MKt1&1IW(2m3RO76-4\u0013C(0m\u0019IG7\u0005&6XP?9 5";
        objectArray[37] = "\u0018@\u0003\u0015(\u0006\u0018@\u0014I$\t\u0002\u000b\u0014W$\u001c\u0005zA\bq";
        objectArray[38] = "\bVT*Q{\bVCv]t\u0012\u001dCh]a\u0015l\u00121\u0005$";
        objectArray[39] = Double.TYPE;
        BowItemUtil.listOfString_2[39] = "java/lang/Double";
        objectArray[40] = "@\u0006AR6,^\u000e[\u001dJ8D\u0003X^";
        objectArray[41] = "bO\u0000qnDbO\u0017-bKx\u0004\u00173b^\u007fuFg7\u0015(I\u0018>p^S\u0018Lk:";
        objectArray[42] = "\u001ap\u0015\u0007JY\u0006j\u0017[PM\u0016i\\JTE\u0010l\u0006\u0007Y\\\u001c,\u0017_]B\u0001q\\G]X\u0002m\u0000B\u0016i\u0003g\u001c]hM\u0016i\u0017]";
        objectArray[43] = "op\u001df\u001c/q6N\u000fJtc+AX\u001d/?p\u0011\u000fE*>&\u00155[lm";
        objectArray[44] = "\u0000k\t{e<Sn\u0003'\u00154\u0000y\u000f y\u0006W5^x\u0015<\no\t<o/\u001d<\u000bG{?\ny\u00128|5\u0010wo";
        objectArray[45] = "\rT,Gz\u0007SFn\u0010\u001e\u0003\u0001]*CY\u0013h\u0007oK$E\u0013Z1Os}\rT,Gz\u0007SFn\u0010\u001e";
        objectArray[46] = "n:`(yI5zzr\u0005C:vdviqj;5!\u0005\u001f.x>qc\u001fgnh\u0011?\u0018/v`~\u007f\u001b(;\u0004";
        objectArray[47] = "X!\u0010!~0[6\t\u007f\u001e$bg\u001a|q=\u0019;\u000bk}MY?\u001fun6\u0005.\by\u001e";
        objectArray[48] = "\u0006]Z0F$\u0007Y\u0011hzb\u000fF\u0016a=rfMVb@a\u0000\u001d\u0014r\u001c\u001c\u0006]Z0F$\u0007Y\u0011hz";
        objectArray[49] = "+\u0013{C*j.\u0013nZU\u0010\u000f$Mt\t[+\u0013{C*j.\u0013nZ";
        objectArray[50] = "D9D0#Q^bUw\u001e\u0011 <Xrw\rZbJ0 iE4N`z\u0013\u001b&\f7\u001e";
        objectArray[51] = "{\u0016g>%7 V}dY6#Kgk\u000ees\u0019=\u0007i3;\u001fhe$1&\u001e";
        objectArray[52] = ")\tf\b\u001bes\u0019w\f&tt\u0004\u007f\u0004q#*S'h\u001f*qPg\u0007Djk\n";
        objectArray[53] = ";FI#&\u001d\u007f\u0007Wy\u0017\u001ejKwps\fj7\u0017!rK?LJ\u007fv\u001c\u0007";
        objectArray[54] = "8NGD}] U\\N\u0016O\"F^CA\u0018y\u001a\n\u0012\u0016Z&VQDjB=M[";
        objectArray[55] = "xc]B&A##G\u0018ZK,/Y\u001c6y\u007fk\u0005KZA|=\u0003\u0006<\u0011>-_{";
        objectArray[56] = "\u0007Zl}%\u000b\tQ`\"\u001a\u0001\u0016JV{q\r\u0016J\u000ekc\u0007\u0016J\u007f*yV\u00106";
        objectArray[57] = "\u0006bC)\u0013\t\tk\u0005'(\u0015Tu\\\u007fD'\u00003\u0007&\u0013pX6\fq\u0010JFp_\u0018";
        objectArray[58] = "bCRgL;8SCcq*?NKk&}a\u001d\u0016\u0007\u001c*8\u001f_jO/2C";
        objectArray[59] = "\u0006\f S4L\u0013\u0015gNJ\u0014\u0000\u001aX]w\u001fS\u0017>\r5\u000f\u000fj7\u000f$K\u0014\fgM4\u0017i\u0005e\\p\f\u000fU'L,q";
        objectArray[60] = "\rvY\u0007N)\fr\u0012_rp\u000bu6R\u0016l\u0000\t\u0007\u0006\u001c+\u0010oWD\fwm";
        objectArray[61] = "RN|09f\u0004\u0012xt\u0005m\nN\u007fbla3@\u007frh\u0007]Bb6ne\u0010@\u007f7\u0005";
        objectArray[62] = "\u000fIf,yEGYw6\u001cDErs5sHRww:dBX( mdYZG`nc\u0014>\u0018q*%N\\Us7$%";
        objectArray[63] = "\u0000t\u001e\u007f\u0003\fVu\u001c*b\u000e\u00045+w\u0019\u0014\u0003(\u0011w\u001e\u0004i/\u0017*\u0018M\t3\u0010sXu\u0000t\u001e\u007f\u0003\fVu\u001c*b";
        objectArray[64] = "0>IhGR4h\u0017<xZ:l\u0018*\u0004M-X\u0014-\u0004A1l\u0002Q\u001fPk;\u00176\u001eMn=y?\u0016G+~\u00068\u001c]%\u0003";
        objectArray[65] = ")\tfz\u000e\u00173^,:b\u01b2CY+l\u0003Tz\\ua\u000e(";
        objectArray[66] = ":TRSW\u0015a\u0014H\t+\u001fn\u0018V\rG-=]\u000fW+Jh\u001d\u000f\u0001I\u0007j\u0000\u000ej";
        objectArray[67] = "\u001f#\u0010^+n_ \u0017\u0013OdHa\bE#V\u001a,P\u0013OjF\u007f\u0007_\"yLz\b\"";
        objectArray[68] = "\u0006o\nUwmTz\u001a^Gs\u001ey\tU.pdzU]}i\u0002*\u0017M!\u0014";
        objectArray[69] = "\t.Ry\u001fD\n9K'\u007f\u05333?R:\u0014BP+_-G";
        objectArray[70] = "Bix\u0007zF\u0001:,^\u0002RV)tYn`\u0006o+\u000e=7B,}S~F\u00036,U\u0002YU2hC}^_(f>";
        objectArray[71] = "n\u0001\u0015e[p5A\u000f?'z:M\u0011;KHm\nJf\u001e\u001f-V\u0001dU}gS\b1'";
        objectArray[72] = "7e\u0019;Cpt`\u0017<8t!,\u0005\u0016_o&8\u0014ZBu<d\u000b8\bp51y";
        objectArray[73] = "6a;\u000e&S5v\"PF\u00ea\fe+\\+R}$1\r-.<w+\f-Lqu6\rF";
        objectArray[74] = "\u007f0^G\u001d\u0007!=QEc\u001e,&WF\u000f,x`\n\u001cZ{x#E\u001b\u0003\u001dxjSMc";
        objectArray[75] = ".<!#nru|;y\u0012xzp%}~J)4~\"\u0012')t9~}g*st\u001a";
        objectArray[76] = "\r1\u000b+\\b[m\u000fo`}[2\u0011y'm2f\u0007mYhP+\u0005pX\u0003\r1\u000b+\\b[m\u000fo`";
        objectArray[77] = "QT\u0004\u0016_]\n\u0014\u001eL#\\\t\t\u0004Ct\tYX\\/Z\u000e\u0004]\u0018^\u0019]P\u0004";
        objectArray[78] = "\\,CZ}i\u0007lY\u0000\u0001c\b`G\u0004mQ_'\u001cZ1\u0006\u001f{W[sdU~^\u000e\u0001";
        objectArray[79] = "\u0016eEkG)\u001a9\u0010k,&\u001a'\u001fb@\u0014HdE?,,J5ExJ|\b%\u0019\u0005N/\u0006f\u0007|I|\u00197\u007f";
        objectArray[80] = "\u000ffh\u0003\u0012H]sx\b\"v#R\n\u0007XS\u000b,sUMC\u0000";
        objectArray[81] = "K@\u0012&E\u0000HW\u000bx%\u01a1qTFvL\u001c\b\u0002Gt\u0019";
        objectArray[82] = "\u0014T\u0015]\u00119\u000bS\u0018N~ol[\u0012G\u0017'\u0016\u0005\u0000\u0005@C\tS\u0004U\u001a9WAF\u0002~";
        objectArray[83] = "dt. K\u0002gc7~+\u03ba^j>!G\u0006 c\u007f+@";
        objectArray[84] = "'\\U=)\u000b|HG=K\u0017&-\u0014=6\u0012pRN-'\u0016";
        objectArray[85] = "Be`,p\u0018Z~{&\u001b\nXmy+L]\u00031-~\u001b\u001f\\}v,g\u0007Gf|";
        Object[] objectArray2 = objectArray;
        objectArray[86] = "\rqc2\u00106V1yhl<Y=gl\u0000\u000e\u000ez<2SYN&w3\u001e;\u0004#~fl";
    }

    private static Class calcClass_765(long l, long l2) {
        Class<?> clazz = null;
        int n = BowItemUtil.calcInt_1057(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BowItemUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2295(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2296(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2297(long l, long l2) {
        int n = BowItemUtil.calcInt_1057(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BowItemUtil.calcClass_765(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BowItemUtil.calcClass_765(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BowItemUtil.calcField_2295(clazz3, string2, clazz2)) != null) {
                    BowItemUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BowItemUtil.calcField_2296(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BowItemUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BowItemUtil.calcClass_765(611088153178118L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2295(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2296(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2297(long l, long l2) {
        int n = BowItemUtil.calcInt_1057(l, l2);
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
                clazz3 = BowItemUtil.calcClass_765(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BowItemUtil.calcClass_765(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BowItemUtil.calcMethod_2295(clazz, string, clazz2, n2, classArray2)) != null) {
                        BowItemUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BowItemUtil.calcClass_765(611088153178118L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BowItemUtil.calcMethod_2296(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BowItemUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BowItemUtil.calcClass_765(611088153178118L, 0L);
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

    private static MethodHandle calcMethodHandle_765(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == 's' || c == '\u00e8' || c == '\u00cd') {
                field = BowItemUtil.calcField_2297(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BowItemUtil.calcMethod_2297(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1065(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BowItemUtil.calcMethodHandle_765(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1212(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BowItemUtil.class, "calcObject_1064", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BowItemUtil.class, "calcInt_1056", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BowItemUtil.class, "calcObject_1065", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

