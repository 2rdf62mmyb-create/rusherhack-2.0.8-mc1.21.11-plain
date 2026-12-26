/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ColorSetting;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class DubcounterHudElement
extends ShortListHudElement {
    private final org.rusherhack.client.api.setting.ColorSetting colorSetting;
    private double doubleValue;
    private BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private int intValue;
    private final BooleanSetting booleanSetting_2;
    private BooleanSetting booleanSetting_3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void tick() {
        DubcounterHudElement dubcounterHudElement;
        long l = longValue ^ 0x56FBD8DFF7A2L;
        (dubcounterHudElement = dubcounterHudElement3).doubleValue = 0.0;
        (dubcounterHudElement = dubcounterHudElement3).intValue = 2 & 5;
        Iterator<BlockEntity> iterator = WorldUtils.getBlockEntities((dubcounterHudElement = dubcounterHudElement3).intValue != 0).iterator();
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        block0: while (true) {
            boolean bl = iterator.hasNext();
            while (bl) {
                block8: {
                    block9: {
                        block11: {
                            DubcounterHudElement dubcounterHudElement2;
                            Comparable comparable;
                            block10: {
                                DubcounterHudElement dubcounterHudElement3 = iterator.next();
                                bl = dubcounterHudElement3 instanceof ChestBlockEntity;
                                if (stringArray != null) break block8;
                                if (!bl) break block9;
                                ChestBlockEntity class_25952 = (ChestBlockEntity)dubcounterHudElement3;
                                EnumProperty class_27542 = ChestBlock.TYPE;
                                BlockState class_26802 = ((BlockEntity)class_25952).method_11010();
                                comparable = ((StateHolder)class_26802).method_11654((Property)class_27542);
                                if (stringArray != null) break block10;
                                if (comparable != ChestType.SINGLE) {
                                    dubcounterHudElement.doubleValue += 0.5;
                                    if (stringArray == null) continue block0;
                                }
                                dubcounterHudElement2 = dubcounterHudElement;
                                if (stringArray != null) break block11;
                                comparable = dubcounterHudElement2.booleanSetting.getValue();
                            }
                            if (!((Boolean)comparable).booleanValue()) continue block0;
                            dubcounterHudElement2 = dubcounterHudElement;
                        }
                        dubcounterHudElement2.doubleValue += 0.5;
                        if (stringArray == null) continue block0;
                    }
                    bl = dubcounterHudElement3 instanceof BarrelBlockEntity;
                }
                if (stringArray == null) {
                    if (bl) {
                        dubcounterHudElement.doubleValue += 0.5;
                        if (stringArray == null) continue block0;
                    }
                    bl = dubcounterHudElement3 instanceof ShulkerBoxBlockEntity;
                }
                if (stringArray != null) continue;
                if (!bl) continue block0;
                dubcounterHudElement.intValue += 4 ^ 5;
                if (stringArray != null) break block0;
                continue block0;
            }
            break;
        }
        super.tick();
    }

    @Override
    public Component[] getComponents() {
        ArrayList<MutableComponent> arrayList;
        block10: {
            boolean bl;
            DubcounterHudElement dubcounterHudElement;
            String string;
            Style class_25832;
            String[] stringArray;
            ArrayList<MutableComponent> arrayList2;
            DubcounterHudElement dubcounterHudElement2;
            long l;
            block9: {
                String string2;
                l = longValue ^ 0x4EAE07C856DEL;
                dubcounterHudElement2 = dubcounterHudElement;
                arrayList2 = new ArrayList<MutableComponent>();
                stringArray = EntitylistHudElement.getStringArray_21();
                class_25832 = Style.EMPTY.method_36139(dubcounterHudElement2.colorSetting.getValueRGB());
                if (((Boolean)dubcounterHudElement2.booleanSetting_1.getValue()).booleanValue()) {
                    long cfr_ignored_0 = 0x559681A4DBE35931L ^ l;
                    string2 = ": ";
                } else {
                    string2 = " ";
                }
                string = string2;
                dubcounterHudElement = Component.method_43473();
                bl = (Boolean)dubcounterHudElement2.booleanSetting_2.getValue();
                if (stringArray != null) break block9;
                if (bl) {
                    long cfr_ignored_1 = 0x5BE2A861EEE80851L ^ l;
                    dubcounterHudElement.method_10852((Component)Component.method_43470((String)("Chests" + string)).method_27696(class_25832));
                }
                arrayList = arrayList2;
                if (stringArray != null) break block10;
                arrayList.add(dubcounterHudElement.method_27693(String.valueOf(dubcounterHudElement2.doubleValue)));
                bl = (Boolean)dubcounterHudElement2.booleanSetting_3.getValue();
            }
            if (bl) {
                dubcounterHudElement = Component.method_43473();
                boolean bl2 = (Boolean)dubcounterHudElement2.booleanSetting_2.getValue();
                if (stringArray == null) {
                    if (bl2) {
                        long cfr_ignored_2 = 0x2B1CE75F208C506FL ^ l;
                        dubcounterHudElement.method_10852((Component)Component.method_43470((String)("Shulkers" + string)).method_27696(class_25832));
                    }
                    bl2 = arrayList2.add(dubcounterHudElement.method_27693(String.valueOf(dubcounterHudElement2.intValue)));
                }
            }
            arrayList = arrayList2;
        }
        return arrayList.toArray(new Component[3 >> 2]);
    }

    public DubcounterHudElement() {
        block0: {
            long l = longValue ^ 0x83C9EDE9B5FL;
            String[] stringArray = EntitylistHudElement.getStringArray_21();
            long cfr_ignored_0 = 0x753F6E98E1C5BF88L ^ l;
            super("DubCounter");
            DubcounterHudElement dubcounterHudElement = this;
            long cfr_ignored_1 = 0x7474EDB2ECAD023FL ^ l;
            this.booleanSetting = new BooleanSetting("Singles", 3 >> 1);
            DubcounterHudElement dubcounterHudElement2 = this;
            long cfr_ignored_2 = 0x7FBFE88019F36DDDL ^ l;
            dubcounterHudElement.booleanSetting_3 = new BooleanSetting("Shulkers", (3 ^ 3) != 0);
            DubcounterHudElement dubcounterHudElement3 = this;
            long cfr_ignored_3 = 0x4C1B1B17A07582E0L ^ l;
            this.booleanSetting_2 = new BooleanSetting("Label", 3 >> 1);
            DubcounterHudElement dubcounterHudElement4 = this;
            long cfr_ignored_4 = 0x16CEB8D199091732L ^ l;
            long cfr_ignored_5 = 0x132410ED48FAD125L ^ l;
            long cfr_ignored_6 = 0x6DC93B11BA577A7EL ^ l;
            this.colorSetting = ((org.rusherhack.client.api.setting.ColorSetting)new ColorSetting(this, "Color", new Color(3 >> 2, 100, 255)).setVisibility(() -> {
                long l = longValue ^ 0x16BC744DAB13L;
                String[] stringArray = EntitylistHudElement.getStringArray_21();
                boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                if (stringArray == null) {
                    if (!bl) {
                        return 5 >> 2;
                    }
                    bl = false;
                }
                return bl;
            })).setAlphaAllowed((3 & 4) != 0);
            long cfr_ignored_7 = 0x30350B6AC5E7A593L ^ l;
            DubcounterHudElement dubcounterHudElement5 = this;
            DubcounterHudElement dubcounterHudElement6 = this;
            long cfr_ignored_8 = 0x63EA1FE76D73EC30L ^ l;
            dubcounterHudElement5.booleanSetting_1 = new BooleanSetting("Colon", 3 >> 1);
            dubcounterHudElement5.setDescription(ItemReference.calcString_22("k\u0019]\u0018\\\u0005\b\u0002@\u0013\b\u0018]\u001bJ\u0013ZVG\u0010\b\u0015@\u0013[\u0002[VA\u0018\b\u0002@\u0013\b\u0004M\u0018L\u0013ZVL\u001f[\u0002I\u0018K\u0013"));
            Setting[] settingArray = new Setting[2];
            settingArray[3 & 4] = this.colorSetting;
            settingArray[3 & 5] = this.booleanSetting_1;
            dubcounterHudElement5.booleanSetting_2.addSubSettings(settingArray);
            Setting[] settingArray2 = new Setting[3];
            settingArray2[3 >> 2] = this.booleanSetting_2;
            settingArray2[4 ^ 5] = this.booleanSetting;
            settingArray2[2] = this.booleanSetting_3;
            this.registerSettings(settingArray2);
            String[] stringArray2 = stringArray;
            if (Setting.isEnabled_2550()) break block0;
            EntitylistHudElement.setStringArray_21(new String[2]);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        DubcounterHudElement.longValue = VectorUtil.calcUtil3_2(-9191502307512183499L, 2520467509994589274L, MethodHandles.lookup().lookupClass()).calcLong_10(93982360094899L);
                        DubcounterHudElement.listOfObject = new Object[82];
                        DubcounterHudElement.listOfString_2 = new String[82];
                        DubcounterHudElement.doVoid_572();
                        DubcounterHudElement.map = new HashMap<K, V>(13);
                        var11 = DubcounterHudElement.longValue ^ 83306667064886L;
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
                        var20_3 = new String[10];
                        var18_4 = 0;
                        var17_5 = "\u00bf\u00f0/!wO\u00dfq\u001b\u0096\u00c9~\u00d0\u0091r\u00fc n\u00bb\u00b5T=\u00cb9\u00b8\u0087\u0091x\u00aa5\u00f1e\u00f2\u00d7^m\u001a\u00a3D\u00ee\u00fbN\u0081\u00f1\u00cfh\u00ec\u008ak\u0010g\u00ae\u00e0(\"\u00d2\u00a0'\u00c6\u00a2\u00bb\u00d5\u00f6\u00ff\u009e\u00eb\u0018\u0019e\u008e\u00b9\u008a\u0089\u00a6\u00e1\u00e3\u00bf\u00d2 X\u00a3=i\u0083\"\u00cark\u00d3^}\u0010\u0087\u0013\u00daO\u00d8\u00dbjC\u00e5\u00ae\u00da\u00e5\u00cd/\b\u0006\u0010\u00a0\u00ad1\u00bc6\u00c3>\u00df\u00cb\u00af0\u009fw\u00c1U\u00fa\u0010\u00e6$\u00e1\u00f9hz-\u00a6\u0094y\u0002\u00dc(\u00bb\u00d1KPc\u00ad8\u00ebV\u00c3\u00107\u00cdd\b\u00a8\u00d5p\u009b\u00c01W\u0085F5\u0010?\u00b4\u0002\u00ec/\u00d7w\u00c6c\u008btL\u008e\u00e93B\u00069h`\u009f\u00c7\u00bapp\f\u00a0\u00f6\u00d5!\u00c0\u0005\u0000*\u00dcS\u00c4_\u0091\u00e2\u00bd2\u00b6\u0018\u00fd/\u00eb\u00e8\u0082\f56\u00f5\u0019[qAy";
                        var19_6 = "\u00bf\u00f0/!wO\u00dfq\u001b\u0096\u00c9~\u00d0\u0091r\u00fc n\u00bb\u00b5T=\u00cb9\u00b8\u0087\u0091x\u00aa5\u00f1e\u00f2\u00d7^m\u001a\u00a3D\u00ee\u00fbN\u0081\u00f1\u00cfh\u00ec\u008ak\u0010g\u00ae\u00e0(\"\u00d2\u00a0'\u00c6\u00a2\u00bb\u00d5\u00f6\u00ff\u009e\u00eb\u0018\u0019e\u008e\u00b9\u008a\u0089\u00a6\u00e1\u00e3\u00bf\u00d2 X\u00a3=i\u0083\"\u00cark\u00d3^}\u0010\u0087\u0013\u00daO\u00d8\u00dbjC\u00e5\u00ae\u00da\u00e5\u00cd/\b\u0006\u0010\u00a0\u00ad1\u00bc6\u00c3>\u00df\u00cb\u00af0\u009fw\u00c1U\u00fa\u0010\u00e6$\u00e1\u00f9hz-\u00a6\u0094y\u0002\u00dc(\u00bb\u00d1KPc\u00ad8\u00ebV\u00c3\u00107\u00cdd\b\u00a8\u00d5p\u009b\u00c01W\u0085F5\u0010?\u00b4\u0002\u00ec/\u00d7w\u00c6c\u008btL\u008e\u00e93B\u00069h`\u009f\u00c7\u00bapp\f\u00a0\u00f6\u00d5!\u00c0\u0005\u0000*\u00dcS\u00c4_\u0091\u00e2\u00bd2\u00b6\u0018\u00fd/\u00eb\u00e8\u0082\f56\u00f5\u0019[qAy".length();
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
                            var20_3[var18_4++] = DubcounterHudElement.calcString_467(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ab.\u0096f\u008a\u00b2=\u00a3\u0014\u00e2\u00c7\u00dd\u00b0\r\u00ab0n=*\u00dd9\u00e6w\u0092\u0010\f\u00eb\u00ceH\u00c2\u00cc\u0088\u00dc?\u000f,\u00e4{\u00a9\u00aeX";
                            var19_6 = "\u00ab.\u0096f\u008a\u00b2=\u00a3\u0014\u00e2\u00c7\u00dd\u00b0\r\u00ab0n=*\u00dd9\u00e6w\u0092\u0010\f\u00eb\u00ceH\u00c2\u00cc\u0088\u00dc?\u000f,\u00e4{\u00a9\u00aeX".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = DubcounterHudElement.calcString_467(var21_9).intern();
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
                DubcounterHudElement.listOfString = var20_3;
                DubcounterHudElement.listOfString_1 = new String[10];
                DubcounterHudElement.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u00c3\t\r\u0096\u00f0$\u00a3=\u00bd\u00fdo~-<\u00f3\u00b2";
                var5_15 = "\u00c3\t\r\u0096\u00f0$\u00a3=\u00bd\u00fdo~-<\u00f3\u00b2".length();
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
        DubcounterHudElement.listOfLong = var6_12;
        DubcounterHudElement.listOfInteger = new Integer[2];
        DubcounterHudElement.listOfString[0] = "\u008c\u00cduv\u00ce\u00a8C\u00b5";
        DubcounterHudElement.listOfString[5] = "\u00fb`|fi\u00f6\u00f6\u00b5";
        DubcounterHudElement.listOfString[9] = "bW\u0095(\u00cd\u00eb'y";
        DubcounterHudElement.listOfString_2[1] = "java/lang/Double";
        DubcounterHudElement.listOfString_2[2] = "java/lang/Integer";
        DubcounterHudElement.listOfString_2[9] = "java/lang/Boolean";
        DubcounterHudElement.listOfString_2[22] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_264(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_467(byte[] byArray) {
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

    private static String calcString_468(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2E29;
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
            DubcounterHudElement.listOfString_1[n2] = DubcounterHudElement.calcString_467(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_671(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DubcounterHudElement.calcString_468(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_752(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_670(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3812;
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
            DubcounterHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_671(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = DubcounterHudElement.calcInt_670(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_753(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_672(long l, long l2) {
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
            case 0 -> 52;
            case 1 -> 9;
            case 2 -> 55;
            case 3 -> 15;
            case 4 -> 22;
            case 5 -> 35;
            case 6 -> 50;
            case 7 -> 5;
            case 8 -> 41;
            case 9 -> 7;
            case 10 -> 31;
            case 11 -> 54;
            case 12 -> 36;
            case 13 -> 3;
            case 14 -> 10;
            case 15 -> 13;
            case 16 -> 20;
            case 17 -> 34;
            case 18 -> 47;
            case 19 -> 44;
            case 20 -> 11;
            case 21 -> 16;
            case 22 -> 8;
            case 23 -> 39;
            case 24 -> 40;
            case 25 -> 45;
            case 26 -> 6;
            case 27 -> 62;
            case 28 -> 21;
            case 29 -> 51;
            case 30 -> 25;
            case 31 -> 61;
            case 32 -> 23;
            case 33 -> 60;
            case 34 -> 43;
            case 35 -> 17;
            case 36 -> 4;
            case 37 -> 2;
            case 38 -> 63;
            case 39 -> 18;
            case 40 -> 26;
            case 41 -> 56;
            case 42 -> 49;
            case 43 -> 33;
            case 44 -> 29;
            case 45 -> 19;
            case 46 -> 37;
            case 47 -> 0;
            case 48 -> 57;
            case 49 -> 42;
            case 50 -> 28;
            case 51 -> 12;
            case 52 -> 38;
            case 53 -> 30;
            case 54 -> 58;
            case 55 -> 48;
            case 56 -> 24;
            case 57 -> 46;
            case 58 -> 14;
            case 59 -> 59;
            case 60 -> 53;
            case 61 -> 27;
            case 62 -> 1;
            default -> 32;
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
        DubcounterHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_572() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g{MCz\f{aO\u001f`\u0018kb\u0004\u000ed\u0010mg^Ca\u0014xe\u0004\u01b6";
        objectArray[1] = Double.TYPE;
        DubcounterHudElement.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        DubcounterHudElement.listOfString_2[2] = "java/lang/Integer";
        objectArray[3] = "\"j\u007f:\n]>p}f\u0010I.s6w\u0017Z(6kq\f\\$v\u007f:+M9lqz\u001f";
        objectArray[4] = "Y~Jo\u0002\u001aRq[ c\u0014Yz_z";
        objectArray[5] = "_\u0011mfi\u0010_\u0011z:e\u001fEZz$e\nB++~<I";
        objectArray[6] = "\u001e\\\u0011 @.\u001e\\\u0006|L!\u0004\u0017\u0006bL4\u0003fW9\u001b~";
        objectArray[7] = "b\u0006\u0001\u00042ji\t\u0010K_ie\u0017\u0016\u0017}dd\u0002";
        objectArray[8] = "\u0007z~Q~q\u001b`|\rde\u000bc7\u001c`m\rfmQmt\u0001&l\u000beh\u001b&N\u0010~h\f]m\u0016`w";
        objectArray[9] = Boolean.TYPE;
        DubcounterHudElement.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = " j7v\u0003\r>b-9a\u00119\u007f";
        objectArray[11] = "uB~\u0018`MkJdW\u0007LzQi\r!J";
        objectArray[12] = "\u0010]jy\u0012\u001e\fGh%\b\n\u001cD#4\u000f\u0019\u001a\u0001~2\u0014\u001f\u0016Ajy\"\u0004\u0010Ch6\u000e8\u001a[y>\u000e\f";
        objectArray[13] = "9\u0001Al/\u00139\u0001V0#\u001c#JV.#\t$;\u0007pzK";
        objectArray[14] = "G4fUB7G4q\tN8]\u007fq\u0017N-Z\u000e L\u001aj";
        objectArray[15] = "|SJy\u001f8|S]%\u00137f\u0018];\u0013\"ai\u000fbC";
        objectArray[16] = "P\u0018\u0010(\u0001g[\u0017\u0001gmdU\u0015\u0003(A";
        objectArray[17] = "\u0006{\n KC\u0006{\u001d|GL\u001c0\u001dbGY\u001bAL;\u001f\u001f";
        objectArray[18] = "k\u0014o,nlw\u000emptxg\r&appa\b|,utt\n&\u04dc";
        objectArray[19] = "9\\\u0005I7DL|\u000eF&\u000b1d\u001dA/BY";
        objectArray[20] = "L\u0017P1l\u007fL\u0017Gm`pV\\Gs`eQ-\u0016(5#";
        objectArray[21] = "fi!ixbOP=sz>UD-p1/RW+5l)IQ'uxbn@:ov\"Z\u001e";
        objectArray[22] = Void.TYPE;
        DubcounterHudElement.listOfString_2[22] = "java/lang/Void";
        objectArray[23] = "yes+\b\u000ee\u007fqw\u0012\u001au|:f\u0015\ts9uk\u0013\u0016wc}j\u0014UWy}h\u001b\u000f\u007fxz";
        objectArray[24] = "MI\u0018\u0004H=FF\tK5%UA\u0000\u0002";
        objectArray[25] = "9z\u001f]N\"%`\u001d\u0001T65cV\u0010P>3f\f]]'?&\u000b\u0016H#?f\u001f]\u007f8:g\n Y#\"a\u0016\u0014";
        objectArray[26] = "3K*3j5-C0|\"57I(;+.wh3=(%8D\u000f'405C9 ";
        objectArray[27] = "D6nb>\u001bX,l>$\u000fH/'/ \u0007N*}b-\u001eBjo)-\u001a^6lb$\u001bOjA9(+G!d)\"\u001a";
        objectArray[28] = "\u0014/'H\u0019\u0005a\u000f,G\bJ\u001c\u0017?@\u0001\u0003t";
        objectArray[29] = "@\u000bBW\u001c\u0006\\\u0011@\u000b\u0006\u0012L\u0012\u000b\u001a\u0002\u001aJ\u0017QW\u000f\u0003FWC\u001c\u000f\u0007Z\u000b@W\r\u001cB\u0014D\u0017\n]N\u000bBW'\u0007J\u0014w\u001c\b\u0016]\u001cK\u001a\u000b";
        objectArray[30] = "\u001b\u001f44/z\u0007\u00056h5n\u0017\u0006}y2}\u0011C5\u007f<{\u0001\u001f64\u0014I\u0011\f'o/j7\u0002=|4h\u0001\u001f2x1j";
        objectArray[31] = "\u0010tV+\u0006a9MJ1\u0004=#YZ2O,$J\\w\u0012*?LP7\u0006a\u0018]M-\b!,\u0003";
        objectArray[32] = "AaU85,]{Wd/8Mx\u001cu+0K}F8&)G=`c41Kazw$2oC{";
        objectArray[33] = "VA^\u00144\u001bJ[\\H.\u000fZX\u0017Y*\u0007\\]M\u0014'\u001eP\u001dJC5\u001a\\^\u0017s\u000e\u001b]~XT'\t\\A";
        objectArray[34] = "_\u0002\u001ak+x_\u0002\r7'wEI\r)'bB8\\p~\"";
        objectArray[35] = "FsI-\u0018\bFs^q\u0014\u0007\\8^o\u0014\u0012[I\b1@Q";
        objectArray[36] = "\u000b5\n$q\t\u000b5\u001dx}\u0006\u0011~\u001df}\u0013\u0016\u000fL?*Q";
        objectArray[37] = "2!\u0006\u001c\u007fbG\u0001\r\u0013n-&\u000f\u0006\u0018jwR";
        objectArray[38] = "f=\\+\u000b\u001d\u0013\u001dW$\u001aRr\u0013\\/\u001e\b\u0006";
        objectArray[39] = "et\u0004\u0006Os=q\u0007\u0006=y3y3EWK2i\u0014Y[\u007f$\u0015\r\u0004\u0005{2tU\u0004G,_{\u000e_^)$$\u000bEW\u0010";
        objectArray[40] = "}\n?\u0007Jf.\u000fd\u0001$!{\u0010)\u000fc1\u0012M/\u0012\u001c0+\u0011o\u0019E_}\n?\u0007Jf.\u000fd\u0001$";
        objectArray[41] = "\u0013l\u0011drlG'I\u0000Z\tF/\u001fj26\u00182G>";
        objectArray[42] = "r;\u0003Hm~s4^K\u0012tx%\u0000^~F/f^\b)\u0011z'\u000b\\|()\"PZ\u0012vw:\u0011F}wxg\u00129";
        objectArray[43] = "\u0014\u0007\u0000DKj\b^\t\u0017(5\u001c\u001e9\tD\u001f\u0018\u0004\u0010\u001bE q\u0004\u0014\u000fY$\bSH\u001f\u0013Z";
        objectArray[44] = "R*GNk5\n/DN\u00199\u00057u\u0019}+\u0005K\u0010@u?X-W\u001dy6h";
        objectArray[45] = "}M]\u007fp;sVRuIypJf}1bt\u007fK}.}pZ/'3s{W\u001ep&`z6Ob;d$\u000fAy4n\u001d";
        objectArray[46] = "\u001at`O\u001bv_fe\u0012*\"LsxEF\u0010\u00186&\u001f\u0016G\u001dbeGSy\u00184eR*z\u001eo(S\u0010'Gf&\"";
        objectArray[47] = "~b&f\u0002Z;\u007f?`cD.o\u001cf\u0004@ ^0~\u0002W\"~-\u0002]Q2u73\nD!tV=\rT\u007fol3\u0013@;\u0013";
        objectArray[48] = "Rl4ek\n\\w;oRH_k\u0018b)RXv\"b.B2vwm-C\u000bm%:/3Rl4ek\n\\w;oR";
        objectArray[49] = "LM,l\u0010\u0006\r\u001d:f{\n\u0011\u0002;\u001c@\\\u0010\u001bwz\u0007\u0001\u001c\u0012G";
        objectArray[50] = "\r|\u0015\tbQ\u001b(\u0004[\u001f\u03f2a%\u0019MqFQv\u0015\nz;\u000f!\u0018U&@P$\u0002\\\u001f";
        objectArray[51] = "\u0013e(\u0004\u00198\u001d~'\u000e n\u001eb\u0004\u000bD|\u001eD\u0015( 8\bnb\r\u0019dHe;b";
        objectArray[52] = "`?\u000fH@sa0RK?yj!\f^SK=bR\b\u0001\u001ca$\u001e\u0005\u0004p?3U\u0000?{e>\u001dFPzjc\u001e9";
        objectArray[53] = "K[ybrq\u001f\u0010!\u0006c\u0014DX#cpnB\u001cc7\n~\u0014_{|pxP\u001f/\u0006";
        objectArray[54] = "u^=E{:r\\v\f\u0005-xR`\u0010l!A\\`\u0000hG!Ou\u001bdvvZf\u001a\u0005";
        objectArray[55] = "[rMIJ>\\,[\f 9N1IUL\u000b\u001fv\u0015\r\u0018\\L3BWNe\u001f6\u0019Q ;A.XMO:Ns[2";
        objectArray[56] = "G$&06LI:2tJ\u0017\u0004'#e6\u0011\u0002Ji3!\u0006\u0013 (c7\fx";
        objectArray[57] = "]CoRX\u001b\r\nl\u0017h\u0013[\u000eiH\u0004!\u000fK1\u0016Pv\r\tqBYGH\u001bt\u001fh";
        objectArray[58] = "\u001eb\u000fX)TJ)W<\u01101K!\u0001Vi\u000e\u0015<Y\u0002";
        objectArray[59] = "9&%+XC7,&f U0)xo\\B'\u001dth\\N;)b\u0014E\u0013e-tu\u001d\u0013'z\u0019zFH>\u007fb%CR7F";
        objectArray[60] = "V\u0001\u0010dWA\u0017Q\u0006n<K\u000fE=yLWf\u0000\u0001eZJWW\u0014v[+";
        objectArray[61] = "\u0015|~\\3FB n\u0016M^\bMe@(R8vaJ7d\u0002wn@!?MktK,\u000e\u001a~gJM";
        objectArray[62] = "(Q\u0004YW*|\u001a\\=\u01e3OtU\fDD-3P\u001eV";
        objectArray[63] = "@zT@n8\u00141\f$\u0514]\u001c8C\u001cyd@xHE";
        objectArray[64] = "E7M=&@\u001b \u00068\u001dIN2_fq{\u0018p\u0006:,,\u001a5O9r\u0015FuD`\u001dJZ<\u0003:q\u0014Mw\u0006\u0001";
        objectArray[65] = "[_\u00007\u001b\u001c\u000bAUztM4P\u0014-\u0011\u000f\r\u0003\u0011v\u0017a[A\u0001#\u001aX\bDZ%t";
        objectArray[66] = ".]h\u000bZY C|O&\n}_\u0017\f\u0016\u000fx\u0003qKK\u0003q3)MW\u0005p\u0002~XD\u0004\u0011";
        objectArray[67] = "G6vnqs\u001f3un\u0003\u03cb}i`!eqL>u2d\u0010";
        objectArray[68] = "eDv9L5bF=p26fK2lu&\u000f\u00115pT)>F cUHeDv9L5bF=p2";
        objectArray[69] = "_~\u0012hEE\u000f>\u0014<{NS}&a\u0000^D`\u0012p\u001aRX\u0001\u0005r\u0010PP8VwKV>o\fk\u0018\fE0\tq\u00115";
        objectArray[70] = "\u0007pe[\u001f\tS;=?\u04aalR3kU_S\f.3\u0001";
        objectArray[71] = "\u0010\u001b[W{?O^PFG @JMW\u0010w\u0019\u0018\u0016\u0003G\u007fS[[^ #\u001f\u0017U";
        objectArray[72] = ")O1O99(@lLF3#Q2Y*\u0001w\u0015b\u0003|V6\u00126E,41L \u0000F1,N#A)0#\u0013 >";
        objectArray[73] = "5Fl\rJ/a\r4i\u04d1J`\u0005b\u0003\nu>\u0018:W";
        objectArray[74] = ";?5\u001c\u0011'4l-\u001c!aX>!\nD#am$QBM7/4\u0004Otd*o\u0002!";
        objectArray[75] = "\u0019\u001c-\u000f?\u001a\u000fH<]B\u038fuE!K,\rE\u0016-\f'p";
        objectArray[76] = "z60\u0017lv}+5\u0014\u001d\"v7o\u001bJu-g5F\u001d!{ak\u0006'&fdh";
        objectArray[77] = ":YZYV\u0011dN\u0011\\m\u0013=ML\t:G`\u001b\u0016]m\u001b%R\u0014^\u0001E2\u0019\u0011";
        objectArray[78] = "\u000bR\\\u001dzq_\u0019\u0004y\u027b\u0014\u000e\u0010I\u001f;-\u0000\u000bF\u0015";
        objectArray[79] = " )i\u000eCvs,2\b-1&3\u007f\u0006j!On?\u0004T$-):\u0016FO )i\u000eCvs,2\b-";
        objectArray[80] = "\f\u0010N\"Z\\\u000bNXg0[\u0019SJ>\\iH\u0014\u0016f\u000b>\u0013MI(OQ\u0012B\u0014+0";
        Object[] objectArray2 = objectArray;
        objectArray[81] = "\u0006\u001e\u0004S\u000e\u0015\b\u0000\u0010\u0017rS^9\u0001\u0015\u001b^9\t\u0006R\u0010\u0013Y\u0017B\u000b\n/@\rF\rNO^I\u001f\u0017r";
    }

    private static Class calcClass_506(long l, long l2) {
        Class<?> clazz = null;
        int n = DubcounterHudElement.calcInt_672(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DubcounterHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1518(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1519(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1520(long l, long l2) {
        int n = DubcounterHudElement.calcInt_672(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DubcounterHudElement.calcClass_506(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DubcounterHudElement.calcClass_506(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DubcounterHudElement.calcField_1518(clazz3, string2, clazz2)) != null) {
                    DubcounterHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DubcounterHudElement.calcField_1519(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DubcounterHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DubcounterHudElement.calcClass_506(328289774953877L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1518(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1519(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1520(long l, long l2) {
        int n = DubcounterHudElement.calcInt_672(l, l2);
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
                clazz3 = DubcounterHudElement.calcClass_506(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DubcounterHudElement.calcClass_506(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DubcounterHudElement.calcMethod_1518(clazz, string, clazz2, n2, classArray2)) != null) {
                        DubcounterHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DubcounterHudElement.calcClass_506(328289774953877L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DubcounterHudElement.calcMethod_1519(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DubcounterHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DubcounterHudElement.calcClass_506(328289774953877L, 0L);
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

    private static MethodHandle calcMethodHandle_506(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == 'p' || c == '\u00eb' || c == '\u00ba') {
                field = DubcounterHudElement.calcField_1520(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DubcounterHudElement.calcMethod_1520(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_672(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DubcounterHudElement.calcMethodHandle_506(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_754(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DubcounterHudElement.class, "calcObject_671", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DubcounterHudElement.class, "calcInt_671", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(DubcounterHudElement.class, "calcObject_672", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

