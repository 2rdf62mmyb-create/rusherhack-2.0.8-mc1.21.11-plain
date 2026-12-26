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
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ColorSetting7;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3Util2;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class eXCJHHudElement
extends ShortListHudElement {
    private final DecimalFormat decimalFormat;
    private final BooleanSetting booleanSetting;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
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
    public Component[] getComponents() {
        ArrayList<MutableComponent> arrayList;
        block10: {
            boolean bl;
            eXCJHHudElement eXCJHHudElement2;
            String string;
            Style class_25832;
            Setting[] settingArray;
            ArrayList<MutableComponent> arrayList2;
            eXCJHHudElement eXCJHHudElement3;
            long l;
            block9: {
                String string2;
                l = longValue ^ 0x23BECA404D5AL;
                eXCJHHudElement3 = eXCJHHudElement2;
                arrayList2 = new ArrayList<MutableComponent>();
                settingArray = PlayerviewHudElement.getSettingArray_25();
                class_25832 = Style.EMPTY.method_36139(eXCJHHudElement3.colorSetting.getValueRGB());
                if (((Boolean)eXCJHHudElement3.booleanSetting_2.getValue()).booleanValue()) {
                    long cfr_ignored_0 = 0x486427C9A357AC5AL ^ l;
                    string2 = ": ";
                } else {
                    string2 = " ";
                }
                string = string2;
                eXCJHHudElement2 = Component.method_43473();
                bl = (Boolean)eXCJHHudElement3.booleanSetting.getValue();
                if (settingArray != null) break block9;
                if (bl) {
                    long cfr_ignored_1 = 0x64A58655BACD3C08L ^ l;
                    eXCJHHudElement2.method_10852((Component)Component.method_43470((String)("Hunger" + string)).method_27696(class_25832));
                }
                arrayList = arrayList2;
                if (settingArray != null) break block10;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                arrayList.add(eXCJHHudElement2.method_27693(String.valueOf(((Player)class_7462).method_7344().method_7586())));
                bl = (Boolean)eXCJHHudElement3.booleanSetting_1.getValue();
            }
            if (bl) {
                eXCJHHudElement2 = Component.method_43473();
                boolean bl2 = (Boolean)eXCJHHudElement3.booleanSetting.getValue();
                if (settingArray == null) {
                    if (bl2) {
                        long cfr_ignored_2 = 0x7CC5A025C02A0454L ^ l;
                        eXCJHHudElement2.method_10852((Component)Component.method_43470((String)("Saturation" + string)).method_27696(class_25832));
                    }
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    bl2 = arrayList2.add(eXCJHHudElement2.method_27693(eXCJHHudElement3.decimalFormat.format(((Player)ChatTypeDecoration).method_7344().method_7589())));
                }
            }
            arrayList = arrayList2;
        }
        return arrayList.toArray(new Component[3 & 4]);
    }

    public eXCJHHudElement() {
        long l = longValue ^ 0x6DC50369CA24L;
        long cfr_ignored_0 = 0x306CC66909A097F8L ^ l;
        super("Hunger");
        eXCJHHudElement eXCJHHudElement2 = this;
        long cfr_ignored_1 = 0x10A376225A6C9550L ^ l;
        this.booleanSetting = new BooleanSetting("Label", 5 >> 2);
        eXCJHHudElement eXCJHHudElement3 = this;
        long cfr_ignored_2 = 0x4DC0EE1E7641708L ^ l;
        long cfr_ignored_3 = 0x2812486A455E8C22L ^ l;
        long cfr_ignored_4 = 0x54FAD359A3CE6404L ^ l;
        eXCJHHudElement2.colorSetting = ((ColorSetting)new ColorSetting7(this, "Color", new Color(5 >> 3, 100, 255)).setVisibility(() -> {
            long l = longValue ^ 0x70C7AB69AB9CL;
            Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
            boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
            if (settingArray == null) {
                if (!bl) {
                    return 5 >> 2;
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((2 & 5) != 0);
        long cfr_ignored_5 = 0x7571A88FEA6F469FL ^ l;
        eXCJHHudElement eXCJHHudElement4 = this;
        eXCJHHudElement eXCJHHudElement5 = this;
        long cfr_ignored_6 = 0x72CD51AB30BEF943L ^ l;
        eXCJHHudElement5.booleanSetting_2 = new BooleanSetting("Colon", (3 & 5) != 0);
        eXCJHHudElement eXCJHHudElement6 = this;
        long cfr_ignored_7 = 0x10C4D85ED25FD8DAL ^ l;
        eXCJHHudElement5.booleanSetting_1 = new BooleanSetting("Saturation", 5 >> 2);
        eXCJHHudElement eXCJHHudElement7 = this;
        long cfr_ignored_8 = 0x4C00CC828217CF43L ^ l;
        eXCJHHudElement4.decimalFormat = new DecimalFormat("#.#");
        eXCJHHudElement4.setDescription(Vec3Util2.calcString_208("a0PxE4T!P*\u0012+\u0015;@*G=[,\u00150@6R=GxT6QxF9A-G9A1Z6\u00154P.P4F"));
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.colorSetting;
        settingArray[5 >> 2] = this.booleanSetting_2;
        eXCJHHudElement4.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = this.booleanSetting;
        settingArray2[3 >> 1] = this.booleanSetting_1;
        this.registerSettings(settingArray2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        eXCJHHudElement.longValue = VectorUtil.calcUtil3_2(2341066818787181159L, 3614011642088994071L, MethodHandles.lookup().lookupClass()).calcLong_10(194528543457517L);
                        eXCJHHudElement.listOfObject = new Object[71];
                        eXCJHHudElement.listOfString_2 = new String[71];
                        eXCJHHudElement.doVoid_780();
                        eXCJHHudElement.map = new HashMap<K, V>(13);
                        var11 = eXCJHHudElement.longValue ^ 119971546382088L;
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
                        var17_5 = "J\u00ee\u00bc\u00dd)\u00d6\u00df9\u00d4\u0018I\u00a9\u00fc\u00fa\u00cf\u00a7X\u00dccd(\u0015\u0088\u00e5\u00eb+l\u00fb8\u00ede\bgg\u00ed\u0017\u00bd\u0002\u00ff\u00d3\u00acR\u0081\u0091O\f\u008d\u00d4\u00ae\u0007B\u0012\u00fd)%\u00a8z1\u0084U\u00a9\u00c8\r\u00f1\u00a4y\u00bd\u00c3\u0005z\u0085\u00c2H\u00f7\u00f5\u00cd\u00e3M;A\u00f4l|\u001f#\u00f9\u00a0O\u007fS\u00c5\u00ca\u00ec\u00cd\u00ed\u00eb&\u00de\u00e3a\u00c0T\u00a3\u0084\u0011\u0010\u00978\u00d4{\"\u0087G\u00bd\u001d\u00fc\u0019H\u0082\u001b8\u00e6\u0010\u00ef\u008b:(tb\u0082\u0082\u00af-\u00e3\u00d3\u0087\u00bb\u00b0\u00fb\u00181,\u009a\u00a1\n\t\u00ce\u00f4o\u00fa\u009e\u00b7\u008c\n\u00cf\u009f\u0086\u00e88y\u00f4\u00ce\u00cb\u00cd\u0010\u00f0\u0088C\u0082\u00b7]I\u009d\u001a?\u0007oA\u00e2\u0006\u008f\u0010\u00ea\u00b0\u0013A\u0004\u007f\u00d0\u00dah\u000e0L\u00ebFzO\u0018\u00b9\u00d1\u00da\u0091\u00b3\u00bfZJ\u00fb\u00a3\u0093\u00ab\u00ca\u00c7\u00a1\u008f\u00acO\u00fcy\u007f\u0096\u0004l";
                        var19_6 = "J\u00ee\u00bc\u00dd)\u00d6\u00df9\u00d4\u0018I\u00a9\u00fc\u00fa\u00cf\u00a7X\u00dccd(\u0015\u0088\u00e5\u00eb+l\u00fb8\u00ede\bgg\u00ed\u0017\u00bd\u0002\u00ff\u00d3\u00acR\u0081\u0091O\f\u008d\u00d4\u00ae\u0007B\u0012\u00fd)%\u00a8z1\u0084U\u00a9\u00c8\r\u00f1\u00a4y\u00bd\u00c3\u0005z\u0085\u00c2H\u00f7\u00f5\u00cd\u00e3M;A\u00f4l|\u001f#\u00f9\u00a0O\u007fS\u00c5\u00ca\u00ec\u00cd\u00ed\u00eb&\u00de\u00e3a\u00c0T\u00a3\u0084\u0011\u0010\u00978\u00d4{\"\u0087G\u00bd\u001d\u00fc\u0019H\u0082\u001b8\u00e6\u0010\u00ef\u008b:(tb\u0082\u0082\u00af-\u00e3\u00d3\u0087\u00bb\u00b0\u00fb\u00181,\u009a\u00a1\n\t\u00ce\u00f4o\u00fa\u009e\u00b7\u008c\n\u00cf\u009f\u0086\u00e88y\u00f4\u00ce\u00cb\u00cd\u0010\u00f0\u0088C\u0082\u00b7]I\u009d\u001a?\u0007oA\u00e2\u0006\u008f\u0010\u00ea\u00b0\u0013A\u0004\u007f\u00d0\u00dah\u000e0L\u00ebFzO\u0018\u00b9\u00d1\u00da\u0091\u00b3\u00bfZJ\u00fb\u00a3\u0093\u00ab\u00ca\u00c7\u00a1\u008f\u00acO\u00fcy\u007f\u0096\u0004l".length();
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
                            var20_3[var18_4++] = eXCJHHudElement.calcString_734(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "SK\u0090\u00cc\u0092\u0011\u00a0\u00cdl\u00e3\u00fc\u00fb\u00e4\u00e6\u0000,\u0010\bI\u0099\u0003\u00a0<'l\u00a2\u00c7,\u00b2\u0096\u00add\u00cd";
                            var19_6 = "SK\u0090\u00cc\u0092\u0011\u00a0\u00cdl\u00e3\u00fc\u00fb\u00e4\u00e6\u0000,\u0010\bI\u0099\u0003\u00a0<'l\u00a2\u00c7,\u00b2\u0096\u00add\u00cd".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = eXCJHHudElement.calcString_734(var21_9).intern();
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
                eXCJHHudElement.listOfString = var20_3;
                eXCJHHudElement.listOfString_1 = new String[10];
                eXCJHHudElement.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00b6\u00d8\u00fb\u00af\u0096\u00b4)\u00d1\u0096\u00b7\u00bc\u00ea`P\u00bd\\";
                var5_15 = "\u00b6\u00d8\u00fb\u00af\u0096\u00b4)\u00d1\u0096\u00b7\u00bc\u00ea`P\u00bd\\".length();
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
        eXCJHHudElement.listOfLong = var6_12;
        eXCJHHudElement.listOfInteger = new Integer[2];
        eXCJHHudElement.listOfString[3] = "zes\u0098,D0~";
        eXCJHHudElement.listOfString[5] = "1F+\u0092\u00f2\u00c3\u00c1\u00ef";
        eXCJHHudElement.listOfString[6] = "\u00c0:e\u00a7 \u00a5\u00c0u";
        eXCJHHudElement.listOfString[8] = "\u00ef\u00c65\u00ca\u00b7\u00f3P\u00a4";
        eXCJHHudElement.listOfString_2[2] = "java/lang/Void";
        eXCJHHudElement.listOfString_2[6] = "java/lang/Boolean";
        eXCJHHudElement.listOfString_2[16] = "java/lang/Float";
        eXCJHHudElement.listOfString_2[17] = "java/lang/Integer";
        eXCJHHudElement.listOfString_2[28] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_369(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_734(byte[] byArray) {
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

    private static String calcString_735(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1879;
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
            eXCJHHudElement.listOfString_1[n2] = eXCJHHudElement.calcString_734(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_949(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = eXCJHHudElement.calcString_735(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1076(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_947(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6301;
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
            eXCJHHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_948(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = eXCJHHudElement.calcInt_947(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1077(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_949(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 18;
            case 2 -> 13;
            case 3 -> 4;
            case 4 -> 62;
            case 5 -> 63;
            case 6 -> 51;
            case 7 -> 35;
            case 8 -> 34;
            case 9 -> 40;
            case 10 -> 30;
            case 11 -> 32;
            case 12 -> 53;
            case 13 -> 47;
            case 14 -> 38;
            case 15 -> 45;
            case 16 -> 20;
            case 17 -> 39;
            case 18 -> 37;
            case 19 -> 56;
            case 20 -> 21;
            case 21 -> 11;
            case 22 -> 12;
            case 23 -> 9;
            case 24 -> 14;
            case 25 -> 5;
            case 26 -> 28;
            case 27 -> 8;
            case 28 -> 36;
            case 29 -> 41;
            case 30 -> 16;
            case 31 -> 25;
            case 32 -> 19;
            case 33 -> 10;
            case 34 -> 46;
            case 35 -> 3;
            case 36 -> 2;
            case 37 -> 61;
            case 38 -> 50;
            case 39 -> 23;
            case 40 -> 48;
            case 41 -> 22;
            case 42 -> 6;
            case 43 -> 55;
            case 44 -> 15;
            case 45 -> 43;
            case 46 -> 58;
            case 47 -> 17;
            case 48 -> 24;
            case 49 -> 49;
            case 50 -> 52;
            case 51 -> 54;
            case 52 -> 60;
            case 53 -> 33;
            case 54 -> 26;
            case 55 -> 44;
            case 56 -> 59;
            case 57 -> 29;
            case 58 -> 57;
            case 59 -> 27;
            case 60 -> 31;
            case 61 -> 7;
            case 62 -> 0;
            default -> 1;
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
        eXCJHHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_780() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "LUL\u001c]@PON@GT@L\u0005Q@GF\tXW[AJIL\u001c|PWSB\\H";
        objectArray[1] = "*`\u0013\u007f:v\u0003Y\u000fe8*\u0019M\u001ffs;\u001e^\u0019#.=\u0005X\u0015c:v\"I\by46\u0016\u0017";
        objectArray[2] = Void.TYPE;
        eXCJHHudElement.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u000bz?v}\u001b\u0017`=*g\u000f\u0007cv;c\u0007\u0001f,vf\u0003\u0014dv\u03f4";
        objectArray[4] = "fYaf\r\u0014zCc:\u0017\u0000j@(+\u0010\u0013l\u0005u-\u000b\u0015`Eaf=\u000efGc)\u00112l_r!\u0011\u0006";
        objectArray[5] = "m82\bxYq\"0TbMa!{EfEg$!\bk\\kd&C~Xk$2\bICn%'uoXv#;A";
        objectArray[6] = Boolean.TYPE;
        eXCJHHudElement.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "s\u001f\ff\u001c\u001ex\u0010\u001d)p\u001dv\u0012\u001ff\\";
        objectArray[8] = "#\u0002F\u0006go?\u0018DZ}{/\u001b\u000fKys)\u001eU\u0006|w<\u001c\u000fZpt(\u0015S\u0006\u0534";
        objectArray[9] = "(\u001cS'jT#\u0013Bh\u0017L0\u0014K!";
        objectArray[10] = "\u007fE;d\u007f\u0011aM!+7\u0011{G9l>\n;f\"j=\u0001tJ\u001ep!\u0014yM(w";
        objectArray[11] = "d\u0011:fzZx\u000b8:`Nh\bs+dFn\r)fi_bM;-i[~\u00118f`ZoM\u0015=ljg\u00060-f[";
        objectArray[12] = " .LJT@<4N\u0016NT,7\u0005\u0007IG*rM\u0001GA:.NJos*=_\u0011TP\f3E\u0002OR:.J\u0006JP";
        objectArray[13] = "Jd\u0001W\u0004ec]\u001dM\u00069yI\rNM(~Z\u000b\u000b\u0010.e\\\u0007K\u0004eBM\u001aQ\n%v\u0013";
        objectArray[14] = "SDm<l?O^o`v+_]$qr#YX~<\u03da";
        objectArray[15] = ";<3\u0007@1;<$[L>!w$EL+&\u0006v\u001e\u001dj";
        objectArray[16] = Float.TYPE;
        eXCJHHudElement.listOfString_2[16] = "java/lang/Float";
        objectArray[17] = Integer.TYPE;
        eXCJHHudElement.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "\u0013y\rb2f\u0013y\u001a>>i\t2\u001a >|\u000eCL~j?";
        objectArray[19] = "'P\r\u0012\r\u0007'P\u001aN\u0001\b=\u001b\u001aP\u0001\u001d:jJ\rP";
        objectArray[20] = "[F\n7(x[F\u001dk$wA\r\u001du$bF|I-s";
        objectArray[21] = "Y\u0013\u0016_\u0016WR\u001c\u0007\u0010wYY\u0017\u0003J";
        objectArray[22] = "\u001bA\u0010+SV\u001bA\u0007w_Y\u0001\n\u0007i_L\u0006{V0\u0006\f";
        objectArray[23] = "-|\r8|t-|\u001adp{77\u001azpn0FH# ";
        objectArray[24] = "'\b\u00055Nd'\b\u0012iBk=C\u0012wB~:2C.\u0015<";
        objectArray[25] = "K\u0012}\b\n0D\u000b\u007fG`!B\u001af\bH\u0002N\u0001f\bP";
        objectArray[26] = "'G2#[\u00199O(l9\u0005>R";
        objectArray[27] = "\bSG0u`\u0014IElot\u0004J\u000e}k|\u0002OT0fe\u000e\u000fgrhw\u0006MS";
        objectArray[28] = Double.TYPE;
        eXCJHHudElement.listOfString_2[28] = "java/lang/Double";
        objectArray[29] = "str\u000f'&onpS=2\u007fm;B9:yha\u000f<>lj;\u0404";
        objectArray[30] = "X2W|@\nq\u000bKfBVk\u001f[e\tGl\f] TAw\nQ`@\nP\u001bLzNJdE";
        objectArray[31] = "<\u001e\u001c*!$I>\u0017%0k(0\u001c.41\\";
        objectArray[32] = "{^\u000e\u0015U\u000f\u000e~\u0005\u001aD@op\u000e\u0011@\u001a\u001b";
        objectArray[33] = "aSC;cA}IAgyUmJ\nv}]kOP;pDg\u000fv`b\\kSltr_Oqm";
        objectArray[34] = "\u0013s)d\u000e-\u000fi+8\u00149\u001fj`)\u00101\u0019o:d\u001d(\u0015/=3\u000f,\u0019l`\u00034-\u0018L/$\u001d?\u0019s";
        objectArray[35] = "h\u001f,\u0001Y<t@L\fN,B[&>O<eG*\nY@z[t\u0017H=`A._\"yh\u001cr\u000bFq)Yse";
        objectArray[36] = "{:nzy+#\"{<\u0013?\u007f:j'\u007f\r-{:q\u00130u9ayxe/?g@";
        objectArray[37] = "$iO\u00111U'qM\u0016ADsgYD\u0006T\u001ahMS-@dn\\M.:$iO\u00111U'qM\u0016A";
        objectArray[38] = "$3|7MJ1=uq6P\".y+Zbum'}\r5q8rtFZr ps6^.7b7IK >$L";
        objectArray[39] = "\u0002a.0\u0000\f\u0019|'<bR\tp\u0001*\u000ex\rj(8\u000fGdj;*\u0018\\\u00061xo\u000b=";
        objectArray[40] = "pLg\u0017|\u0007 W3ZM\u0015}Fj\u000b\u001aB#\u00112g \u001b`Bk\u000b\"\u001f|\u0010";
        objectArray[41] = ">GF#Cm\"\u0018&(Um\u0011\u0017B:U\u0011!@I&\u0002 t\u001b\u0016-8";
        objectArray[42] = ":'\u001ao@oq'\u0016oyhl89o\u0001sh\r\u0014o\u001ell(p7F+c=\u0012a\u0004#0DKh\u0013w88\u0000h\u001fw\u0001";
        objectArray[43] = "s\f@~\u0005\"tIOpt\u01f7M\nDtLk\"\t\\vK\u001bs^E'\u0004tpFG t";
        objectArray[44] = "| kx_27 gxf5*?_}\u001d/-\"e}\u001a?G|?,\u0003ww/kr\u0002N| kx_27 gxf";
        objectArray[45] = "Z\u0015\u0001[z\u0010\u0011\u0015\r[C\u0003\f\n5V'\u0011\f,$uC\u0007\b\f\u0007E=\u0001\u0019\u0012\u0004?";
        objectArray[46] = "\u0010\u0001tX\u0018u\u0005\u000f}\u001eco\u0016\u001cqD\u000f]A_/\u0012]\n\u0015\u0019~I\u00007\u0016\u001ex^ca\u001a\u0005jX\u001ct\u0014\f,#";
        objectArray[47] = "/<+\u000f&\u0002)a>\u001b\u0016[\u0015l<\u000fnLsh4\u000b\u007f2zh(\bhT~`,\u0019\u0016";
        objectArray[48] = "!\f5U\u000e\u0002#\b)\u0007k\u000b!\u0010)[\u00079sWu\u0000k\u00070\bsV\u001a_(\u001d5<";
        objectArray[49] = "q\u0001\u0015T`\u0007aJ@\t[\u001e|GO\n7,-\u0000\u0013Rc{/QDU+\u0014,IFR[\u0010p^T\u0016$\u0005~W\u0012m";
        objectArray[50] = "@Fln*Y\u001fCp3FY\u001aJe:/U#De*+3A\u001295?Q\u0017P1fF";
        objectArray[51] = "R|<!\u000b{\u000bt>4am\u000fj&+\u001dz\u0018^*,\u001dv\u0004j<P\u0002jZw--\u0018p\u0000?Gi\u0010-\\k#aQh]\u0005";
        objectArray[52] = "h\u0011>Z\u001a!3R{I{\"u7#M\u001e.E\f'G\u0001\u0018\u007f\r(M\u0017C2T{B\u0002!d\u0016s\u0011{";
        objectArray[53] = "t\u0006^\r:`r[K\u0019\n\u0398NY\\O1k1S\u0019\fq";
        objectArray[54] = "$gA^de|\u007fT\u0018\u000eq gE\u0003bCr&\u0015Z\u000e\u007f$aI\u001epy5\u007fJd";
        objectArray[55] = "WRh+wDTUn<\u0014\u001cTWg&x.\u0002\u0015>z%yRB}-n\u0007TSc.\u0014\u0017@Dm\")\u0014GBzA";
        objectArray[56] = "\u007f.\u001d\ntZys\b\u001eD\u0111E*\u000f\t<\u000f|z\rL=";
        objectArray[57] = "_fBh\u001f\u0012Y;W|/\u0193eb]}K\u001b\u0019)]qK";
        objectArray[58] = "L\b//s%JU:;C\u03f5v\f=,;pO\\?i:";
        objectArray[59] = "&>\u0013`\"'x}\fp@3+mjo~5&;[:%j-\u0001V>x8>c\u0000|pkG";
        objectArray[60] = "G\b/S_\t\u0018\r3\u000e3\u001d\u0013\u0007?\u0007t\rz_}RQ\u001a\u0018\t?Z\u0002cG\b/S_\t\u0018\r3\u000e3";
        objectArray[61] = "\u0016\u001a_,N~\u0010GJ8~\u0110,\u001eM/\u0006+\u0015NOj\u0007";
        objectArray[62] = "WIS\u001dJt\u0003\u000f\u0011L01\n\t'LK!\u001d\u0014\u0013]Q-\u0001uUK[r\u0017\u001aVSYugL\u001a\u001b\u000e$\u0003D[^\u000fJ";
        objectArray[63] = "Vg5Ik\u0001Ci<\u000f\u0010\u001bPz0U|)\u0004>`\u000f*~]<j\u000b+\u0002Mw?V\u0010\u0015\\c+Io\u0000Rjm2";
        objectArray[64] = "Y\u0006f\u0006#!Z\u0001`\u0011@rV\u0012m\u0000\u0017&\u000bD7T@rN\u0010c\u000f}qI\u0016t";
        objectArray[65] = "\u0012\u0012Qh%2\u001e\u001a\u0000eC1\u001b\"\fm*$A^\\v~i";
        objectArray[66] = "\r\u0015vh{%\u000eB~c\u0006\u02addBed>1\u000bA}f9AZ\u0016d7v.Y\u000ef0\u0006";
        objectArray[67] = ".\u001ek.\u0010\u0014>U>s+\r#X1pG?r\u001fm(\u0010h%E4lP\u00170K=*+";
        objectArray[68] = "7C\u000eWId=\u0006M\u0017ru0GV\u0005\u000e\u001b5[R\u0006MrfW\u0002Vr%=V\u000b\u001c\u001d&%T\fl";
        objectArray[69] = "r^g\t;V/R<U^\u02b9\u0011RqT,QlHk\u000ed;";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "P66\f\u001az\u000eu)\u001cx{V@5\u0017\u0011v1l\u007f\u0001H}Llv\u0001\u0003\u0007T9#]\u0002zT0#\u0016x";
    }

    private static Class calcClass_691(long l, long l2) {
        Class<?> clazz = null;
        int n = eXCJHHudElement.calcInt_949(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            eXCJHHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2073(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2074(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2075(long l, long l2) {
        int n = eXCJHHudElement.calcInt_949(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = eXCJHHudElement.calcClass_691(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = eXCJHHudElement.calcClass_691(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = eXCJHHudElement.calcField_2073(clazz3, string2, clazz2)) != null) {
                    eXCJHHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = eXCJHHudElement.calcField_2074(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        eXCJHHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = eXCJHHudElement.calcClass_691(1541619154396235L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2073(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2074(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2075(long l, long l2) {
        int n = eXCJHHudElement.calcInt_949(l, l2);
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
                clazz3 = eXCJHHudElement.calcClass_691(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = eXCJHHudElement.calcClass_691(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = eXCJHHudElement.calcMethod_2073(clazz, string, clazz2, n2, classArray2)) != null) {
                        eXCJHHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = eXCJHHudElement.calcClass_691(1541619154396235L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = eXCJHHudElement.calcMethod_2074(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        eXCJHHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = eXCJHHudElement.calcClass_691(1541619154396235L, 0L);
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

    private static MethodHandle calcMethodHandle_691(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a5' || c == '\u00da' || c == '\u00ff' || c == '\u00e9') {
                field = eXCJHHudElement.calcField_2075(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00da' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = eXCJHHudElement.calcMethod_2075(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_950(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = eXCJHHudElement.calcMethodHandle_691(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1078(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(eXCJHHudElement.class, "calcObject_949", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(eXCJHHudElement.class, "calcInt_948", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(eXCJHHudElement.class, "calcObject_950", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

