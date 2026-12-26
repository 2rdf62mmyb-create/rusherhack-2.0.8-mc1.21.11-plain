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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class VersionUtil
extends ToggleableModule {
    public final BooleanSetting booleanSetting;
    public static VersionUtil versionUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public VersionUtil() {
        long l = longValue ^ 0x6AF0D965053DL;
        long cfr_ignored_0 = 0x672BCF4D525395DL ^ l;
        long cfr_ignored_1 = 0x713A6103DC7CC994L ^ l;
        super("FullBright", "Makes the world bright", ModuleCategory.RENDER);
        VersionUtil versionUtil = this;
        long cfr_ignored_2 = 0x7969527EB402B01DL ^ l;
        long cfr_ignored_3 = 0x2137913BE30C615DL ^ l;
        this.booleanSetting = new BooleanSetting("NightVision", "Uses the night vision potion effect. Useful if using a shader pack", 3 >> 2).onChange(object -> {
            block2: {
                Minecraft class_3102;
                block3: {
                    long l = longValue ^ 0x565472DA7EFL;
                    String string = Search.getString();
                    VersionUtil versionUtil = object2;
                    Object object2 = object;
                    object = versionUtil;
                    if (((Boolean)object2).booleanValue()) break block2;
                    class_3102 = Globals.Minecraft;
                    if (string == null) break block3;
                    Minecraft MonsterRoomFeature = class_3102;
                    if (MonsterRoomFeature.player == null) break block2;
                    class_3102 = Globals.Minecraft;
                }
                class_3102.levelRenderer.method_3279();
                Entity[] class_1297Array = new Entity[2];
                Minecraft SaveAllCommand = Globals.Minecraft;
                class_1297Array[5 >> 3] = SaveAllCommand.method_1560();
                Minecraft class_3105 = Globals.Minecraft;
                class_1297Array[3 >> 1] = class_3105.player;
                super.setclass_1297Array(class_1297Array);
            }
        });
        VersionUtil.versionUtil = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 & 4] = this.booleanSetting;
        VersionUtil.versionUtil.registerSettings(settingArray);
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0xF498753722BL;
        String string = Search.getString();
        Minecraft class_3102 = Globals.Minecraft;
        if (string != null) {
            Minecraft MonsterRoomFeature = class_3102;
            if (MonsterRoomFeature.player == null) {
                return;
            }
            class_3102 = Globals.Minecraft;
        }
        class_3102.levelRenderer.method_3279();
    }

    private void setclass_1309(LivingEntity object) {
        long l = longValue ^ 0x3E3E0F4F465EL;
        String string = Search.getString();
        VersionUtil versionUtil = versionUtil2;
        VersionUtil versionUtil2 = object;
        object = versionUtil;
        Holder class_68802 = MobEffects.NIGHT_VISION;
        VersionUtil versionUtil3 = versionUtil2;
        boolean bl = ((LivingEntity)versionUtil3).method_6059(class_68802);
        if (string != null && !bl) {
            long cfr_ignored_0 = 0x53E44604C66C9E2DL ^ l;
            MobEffectInstance class_12932 = new MobEffectInstance(MobEffects.NIGHT_VISION, -1, 255);
            VersionUtil versionUtil4 = versionUtil2;
            bl = ((LivingEntity)versionUtil4).method_6092(class_12932);
        }
    }

    private void setclass_1297Array(Entity ... class_1297Array) {
        int n;
        long l = longValue ^ 0x6B12420535C8L;
        VersionUtil versionUtil = versionUtil2;
        int n2 = class_1297Array.length;
        String string = Search.getString();
        int n3 = n = 2 & 5;
        while (n3 < n2) {
            VersionUtil versionUtil2 = class_1297Array[n];
            n3 = versionUtil2 instanceof LivingEntity;
            if (string == null) continue;
            if (n3 != 0) {
                versionUtil2 = (LivingEntity)versionUtil2;
                Holder class_68802 = MobEffects.NIGHT_VISION;
                LivingEntity class_13092 = versionUtil2;
                n3 = class_13092.method_6059(class_68802) ? 1 : 0;
                if (string == null) continue;
                if (n3 != 0) {
                    Holder class_68803 = MobEffects.NIGHT_VISION;
                    VersionUtil versionUtil3 = versionUtil2;
                    MobEffectInstance class_12932 = ((LivingEntity)versionUtil3).method_6112(class_68803);
                    n3 = class_12932.method_5578();
                    if (string == null) continue;
                    long cfr_ignored_0 = 0x53DA96B33281DD24L ^ l;
                    if (n3 == 255) {
                        Holder class_68804 = MobEffects.NIGHT_VISION;
                        VersionUtil versionUtil4 = versionUtil2;
                        ((LivingEntity)versionUtil4).method_6016(class_68804);
                    }
                }
            }
            n3 = ++n;
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x20E57970770AL;
        String string = Search.getString();
        Minecraft class_3102 = Globals.Minecraft;
        if (string != null) {
            Minecraft MonsterRoomFeature = class_3102;
            if (MonsterRoomFeature.player == null) {
                return;
            }
            class_3102 = Globals.Minecraft;
        }
        class_3102.levelRenderer.method_3279();
        Entity[] class_1297Array = new Entity[2];
        Minecraft SaveAllCommand = Globals.Minecraft;
        class_1297Array[3 ^ 3] = SaveAllCommand.method_1560();
        Minecraft class_3105 = Globals.Minecraft;
        class_1297Array[2 ^ 3] = class_3105.player;
        this.setclass_1297Array(class_1297Array);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        VersionUtil.longValue = VectorUtil.calcUtil3_2(-6676461351895510082L, -275221107566883418L, MethodHandles.lookup().lookupClass()).calcLong_10(236952913553700L);
                        var20 = VersionUtil.longValue ^ 96889399019016L;
                        VersionUtil.listOfObject = new Object[53];
                        VersionUtil.listOfString_2 = new String[53];
                        VersionUtil.doVoid_431();
                        VersionUtil.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "\u0011.o~\u00e4\u00be\u00d2]\u00ce\u009b\u00ff\u0095\u00d8\u00a9\u00d2\u00f6^\u0082qs\u0004\u00eeH\u008cx\u0083a\u0085\u009eG\u0097\u0018\u00ae\u00ea\u00b0\u0000R\u009a_\u0099\u00d1!\u00ee\u0081\u00d6\u0004SH\u00b5\u0015I\u00b5\u00e9M:\u00d2\u0096\u0097\u00f8\u00e2\u00df\u00ead>\u00f9\u00b1y7\u00f0b\u00ae\u00a7F\u00c4l}\u00ce\u00aeXC\u00d6\u00cd\u00d5q\u00c8*\u0087\u00d4Ok(j/\u0011\u00c7\u0004~k\u0006\u000f\u00ab\u0002\u00e7{\u001a\u00d5\u00e8\u00d5\u00e8\u00e8^\u009b\u00cc@\u0095r\u0017\u0084u\u0086 \u00a6\u009c\u00a4\u0015\u00a4S\u00ae\u000e\u0098B\u00df\u00d4\u001a\u009e\u00af\u0007g\u00be[\u00d9=(\u00e9}";
                        var17_6 = "\u0011.o~\u00e4\u00be\u00d2]\u00ce\u009b\u00ff\u0095\u00d8\u00a9\u00d2\u00f6^\u0082qs\u0004\u00eeH\u008cx\u0083a\u0085\u009eG\u0097\u0018\u00ae\u00ea\u00b0\u0000R\u009a_\u0099\u00d1!\u00ee\u0081\u00d6\u0004SH\u00b5\u0015I\u00b5\u00e9M:\u00d2\u0096\u0097\u00f8\u00e2\u00df\u00ead>\u00f9\u00b1y7\u00f0b\u00ae\u00a7F\u00c4l}\u00ce\u00aeXC\u00d6\u00cd\u00d5q\u00c8*\u0087\u00d4Ok(j/\u0011\u00c7\u0004~k\u0006\u000f\u00ab\u0002\u00e7{\u001a\u00d5\u00e8\u00d5\u00e8\u00e8^\u009b\u00cc@\u0095r\u0017\u0084u\u0086 \u00a6\u009c\u00a4\u0015\u00a4S\u00ae\u000e\u0098B\u00df\u00d4\u001a\u009e\u00af\u0007g\u00be[\u00d9=(\u00e9}".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = VersionUtil.calcString_296(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00fb)\u00c95P;\u0084t\u00fd(y\u00f9\u00c2\u00cdZ\u00f2\u00dbc\u00e1\u000f\u00db#y:\u001d\u00ceL\u00ac\u0019\u00b0\u00faz(\u00978\u0091O?s\u0005\u00ae\u009f\u00cbR2\u0000\u008e\u00b2G\u0083q2\u00b4\u00e5\u00df:\u00b49U\u00b1\u009f\u0099Po\u00c9\u0097UA\u0015\u00e5\u00ab\u00d1\u00b4";
                            var17_6 = "\u00fb)\u00c95P;\u0084t\u00fd(y\u00f9\u00c2\u00cdZ\u00f2\u00dbc\u00e1\u000f\u00db#y:\u001d\u00ceL\u00ac\u0019\u00b0\u00faz(\u00978\u0091O?s\u0005\u00ae\u009f\u00cbR2\u0000\u008e\u00b2G\u0083q2\u00b4\u00e5\u00df:\u00b49U\u00b1\u009f\u0099Po\u00c9\u0097UA\u0015\u00e5\u00ab\u00d1\u00b4".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = VersionUtil.calcString_296(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                VersionUtil.listOfString = var18_3;
                VersionUtil.listOfString_1 = new String[4];
                VersionUtil.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u008d\u001e<rF\u00f2\u00a0\u001e\u0006[\u000e\u00cb\u00a3L\u0093\u001c";
                var5_15 = "\u008d\u001e<rF\u00f2\u00a0\u001e\u0006[\u000e\u00cb\u00a3L\u0093\u001c".length();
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
        VersionUtil.listOfLong = var6_12;
        VersionUtil.listOfInteger = new Integer[2];
        VersionUtil.versionUtil = null;
        VersionUtil.listOfString[0] = "N/\\F{)\u00c2,\u00ac\u0088\u00a9.5\u00e4\u009aj";
        VersionUtil.listOfString[2] = "\u008bl\u00ac2\u00c9\u00c83\u00e53q\u008e=(\u0086\\\u00f3";
        VersionUtil.listOfString_2[9] = "java/lang/Boolean";
        VersionUtil.listOfString_2[11] = "java/lang/Void";
        VersionUtil.listOfString_2[18] = "java/lang/Integer";
    }

    @Subscribe
    private void setEventUpdate(EventUpdate eventUpdate) {
        block5: {
            VersionUtil versionUtil;
            block6: {
                Object object;
                VersionUtil versionUtil2;
                String string;
                block4: {
                    long l = longValue ^ 0x3C1BF6ACFC9DL;
                    string = Search.getString();
                    versionUtil2 = versionUtil3;
                    if (!((Boolean)versionUtil2.booleanSetting.getValue()).booleanValue()) {
                        return;
                    }
                    Minecraft class_3102 = Globals.Minecraft;
                    VersionUtil versionUtil3 = class_3102.method_1560();
                    object = versionUtil3;
                    if (string == null) break block4;
                    if (!(object instanceof LivingEntity)) break block5;
                    object = versionUtil3;
                }
                eventUpdate = (LivingEntity)object;
                versionUtil = versionUtil2;
                if (string == null) break block6;
                EventUpdate eventUpdate2 = eventUpdate;
                VersionUtil versionUtil4 = versionUtil;
                versionUtil4.setclass_1309((LivingEntity)eventUpdate2);
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                EventUpdate eventUpdate3 = eventUpdate2;
                if (((Entity)eventUpdate3).equals((Object)class_7462)) break block5;
                versionUtil = versionUtil2;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
            VersionUtil versionUtil5 = versionUtil;
            versionUtil5.setclass_1309((LivingEntity)ChatTypeDecoration);
        }
    }

    private static IdentifierException calcclass_151_201(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_296(byte[] byArray) {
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

    private static String calcString_297(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6C03;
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
            VersionUtil.listOfString_1[n2] = VersionUtil.calcString_296(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_482(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = VersionUtil.calcString_297(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_525(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_467(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x61DD;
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
            VersionUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_468(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = VersionUtil.calcInt_467(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_526(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_469(long l, long l2) {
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
            case 1 -> 48;
            case 2 -> 37;
            case 3 -> 61;
            case 4 -> 21;
            case 5 -> 43;
            case 6 -> 9;
            case 7 -> 42;
            case 8 -> 25;
            case 9 -> 6;
            case 10 -> 40;
            case 11 -> 57;
            case 12 -> 13;
            case 13 -> 8;
            case 14 -> 62;
            case 15 -> 0;
            case 16 -> 29;
            case 17 -> 63;
            case 18 -> 28;
            case 19 -> 17;
            case 20 -> 60;
            case 21 -> 24;
            case 22 -> 39;
            case 23 -> 59;
            case 24 -> 34;
            case 25 -> 7;
            case 26 -> 19;
            case 27 -> 26;
            case 28 -> 35;
            case 29 -> 2;
            case 30 -> 50;
            case 31 -> 41;
            case 32 -> 47;
            case 33 -> 27;
            case 34 -> 58;
            case 35 -> 23;
            case 36 -> 51;
            case 37 -> 53;
            case 38 -> 15;
            case 39 -> 38;
            case 40 -> 11;
            case 41 -> 49;
            case 42 -> 46;
            case 43 -> 52;
            case 44 -> 56;
            case 45 -> 1;
            case 46 -> 5;
            case 47 -> 4;
            case 48 -> 10;
            case 49 -> 31;
            case 50 -> 55;
            case 51 -> 45;
            case 52 -> 32;
            case 53 -> 20;
            case 54 -> 14;
            case 55 -> 16;
            case 56 -> 22;
            case 57 -> 44;
            case 58 -> 36;
            case 59 -> 3;
            case 60 -> 18;
            case 61 -> 33;
            case 62 -> 12;
            default -> 54;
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
        VersionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_431() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "L#Q>:hP9Sb |@:\u0018s$tF?B>!pS=\u0018\u010d";
        objectArray[1] = "LuZr4+PoX..?@l\u0013?),F)N92*JiZr\u00041LkX=(\rFsI5(9";
        objectArray[2] = "Q8d\u0019\u001dUQ8sE\u0011ZKss[\u0011OL\u0002#\u0006@";
        objectArray[3] = "x\u000fr\ne\u0003x\u000feVi\fbDeHi\u0019e51\u0010>";
        objectArray[4] = "=\nD9\u001d\u0006!\u0010Fe\u0007\u00121\u0013\rt\u0000\u00017VPr\u001b\u0007;\u0016D9<\u0016&\fJy\b";
        objectArray[5] = "\u0013@UwJ\u0001\u0018OD8+\u000f\u0013D@b";
        objectArray[6] = "Rd\r5}:N~\u000fig.^}Dxc&Xx\u001e5f\"MzD\u036b";
        objectArray[7] = "qdGD\u0013MzkV\u000bnUil_B";
        objectArray[8] = "pPht5\u001apP\u007f(9\u0015j\u001b\u007f69\u0000mj-ihJ";
        objectArray[9] = Boolean.TYPE;
        VersionUtil.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "@,Y>\u00197K#Hqu4E!J>Y";
        objectArray[11] = Void.TYPE;
        VersionUtil.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "1L\u0011v\u000fx1L\u0006*\u0003w+\u0007\u00064\u0003b,vTmS";
        objectArray[13] = "E=\n46IE=\u001dh:F_v\u001dv:SX\u0007O(b\u0017";
        objectArray[14] = "']?Fvh;G=\u001al|+Dv\u000bht-A,Fem!\u0001\u001f\u0004k\u007f)C+";
        objectArray[15] = ".0NS\u0014 .0Y\u000f\u0018/4{Y\u0011\u0018:3\n\fEAy";
        objectArray[16] = "\u001fs~\nYq\u001fsiVU~\u00058iHUk\u0002I;\u0016\r+";
        objectArray[17] = ",m\u0007\u00066,,m\u0010Z:#6&\u0010D:61WB\u001abq";
        objectArray[18] = Integer.TYPE;
        VersionUtil.listOfString_2[18] = "java/lang/Integer";
        objectArray[19] = "|WFBuO|WQ\u001ey@f\u001cQ\u0000yUam\u0005Z)";
        objectArray[20] = "\u0012|;\u00070|$Y;\u0007' (V!L'>(C&=u`p\u0007n";
        objectArray[21] = "U\r\u0015{}gI\u0017\u0017'gsY\u0014\\6c{_\u0011\u0006{nbSQ\u00140nfO\r\u0017{b}^\n\u001e0!_U\u001b\u00079jQ[\u000b\u00172``C";
        objectArray[22] = "\b`*\t\n-\u0014z(U\u00109\u0004ycD\u0017*\u0002<8S\u00114\u0014<\u001bB\n+\u000e}#";
        objectArray[23] = "$\u001dD\u001cA\u001b8\u0007F@[\u000f(\u0004\rQ_\u0007.\u0001W\u001cR\u001e\"AEWR\u001a>\u001dF\u001c^\u0001/\u001aOW\u001d#$\u000bV^V";
        objectArray[24] = "|\\\u0005Y}\u0018Ue\u0019C\u007fDOq\t@4UHb\u000f\u0005iSSd\u0003E}\u0018tu\u001e_sX@+";
        objectArray[25] = "4;I[m\u0012(!K\u0007w\u00068\"\u0000\u0016s\u000e>'Z[v\n+%\u0000\u0109";
        objectArray[26] = "z\u0002Pdc\u001cd\nJ++\u001c~\u0000Rl\"\u0007> Ik>\u001c}\u0006T";
        objectArray[27] = "zI\u0011s\u0014M8\u0010\u000e'*G)\u000b\u0010$FuzNIy*H~\u0005N<\u001a\u001au\u0017\u001aC@\u001f~\u001b\u0019 AC}Kp";
        objectArray[28] = "h5AlUK25L<1UbhB;f\u00062?\u001bW[\u0001q;Yg\t\nco";
        objectArray[29] = "@9FNi\u0001\u0002`Y\u001aW\u000b\u0013{G\u0019;9@?\u001e@W\u0004Du\u0019\u0001gVOgM~i\u0013@~K\u001a-\u000b\u0003\u007f'";
        objectArray[30] = "\u007fBHu\r|w\u001dO-|p~_W-\u0010B(\u0019\b{|*u\u0013F5G*-^^J";
        objectArray[31] = "W\t>\u0017\u0006vTT8\u0019<x\u000f\u0003eJk/QT=&\u0006|S\u0002b\u001f\u0006(\u000f\u000b";
        objectArray[32] = "j\u0013\u0014oV\u0014/\u001eC1+@=\u0013&>OR=oDmKN9\u0003\u0016,HQP";
        objectArray[33] = "9\u000e@0J+9\u0004G+#3a\u0007]4J?X\t]$NY8\u001d\u0007 O=|\u0005D!#";
        objectArray[34] = "/oG.;z+;\u0002!\u0007?-1_7{(:\u0005S0{$&1ELh=q%\\qe\u007f8d>sau1!\u0005s98)^";
        objectArray[35] = ">+\u001aQ_bv3A+\u047d\u000bc3\u0017EMbj#PN24ha[T\t40,C+";
        objectArray[36] = "3UW*Tc#R\u0002O\ba\u0007^U)\u0000jL_P$\u0000<(UD#\u0000\u00073UW*Tc#R\u0002O";
        objectArray[37] = "/U\u00197g',\b\u001f9]\"{NFa1\u0010/\u000f\u0018>]vyWKc4\u007fdID\u0006";
        objectArray[38] = "r#x.vy0zgzHs!ayy$Ar%$/H|vo'ax.}}s\u001evkrduz2s1e\u0019";
        objectArray[39] = "\t1\u0014\u001c\u001a\u0017\u0006s\u0004N#\"*O3>yx\t1\u0014\u001c\u001a\u0017\u0006s\u0004N";
        objectArray[40] = ";V\u0013+)!sNHQ\u0530HtGH4\u007f,d@\u001d";
        objectArray[41] = ":Le\u001e<Q:Fb\u0005U]lFa\u001a\u0012M\u0005\u001caI,OaXy\n-#:Le\u001e<Q:Fb\u0005U";
        objectArray[42] = "\"5sphV!hu~RXz?(-\u0005\u000f$l}A>Wdm=(6\bc5";
        objectArray[43] = "$k\u0011x{Eq%\u0011,C\u0537\u0018h\\q/@)i\u001fg=x";
        objectArray[44] = "?\u00041g\r7+\u0019{%g`QT|<\u000bt`U?*\u0019LlV$7_}m\u00152%g";
        objectArray[45] = "\fB\u0016Hk:N\u001b\t\u001cU8K\u0001\u001e\u001c.U\u000eF\u0017\u0019<9\\\u0007\u0014\u0006UkOB\u000e\u00141/W\u0001\u000fx";
        objectArray[46] = "s[,o\u001cTr\u0007/?uRt\u001avd\u0019`$[)3u\\~\u0005'8\u0018Ev\u001a*\u0003";
        objectArray[47] = "zv\u001e5\u0019<2nEO\u008aUt2O\u007fJ:6kP+tj,<_0OjtqGO";
        objectArray[48] = " m\u001cDD*huG>@C v^\u0001[r+,\\_)sqe\u0013L\u0018x+gM>";
        objectArray[49] = "rNw\u0010 \u00020\u0017hD\u001e\b!\fvGr:rH'\u001a\u001e\u0007qJzI}\u0006-I*  \u0010r\tzDd\b1\b\u0016";
        objectArray[50] = "\u0017AYhG{\u0015C^k7\u0135w\u0007\u00046[$F\u0006G I\u001cJ\u0005\\=\u000f-KFJ/7";
        objectArray[51] = "HDzl`\u001b\u0000\\!\u0016\u047erHDzl`\u001b\u0000\\!";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "\u001c/sJ6\u0010\u001bj J\\\u0012\u001e\u0016%_cFOv&\u0002eH";
    }

    private static Class calcClass_380(long l, long l2) {
        Class<?> clazz = null;
        int n = VersionUtil.calcInt_469(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VersionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1140(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1141(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1142(long l, long l2) {
        int n = VersionUtil.calcInt_469(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = VersionUtil.calcClass_380(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VersionUtil.calcClass_380(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VersionUtil.calcField_1140(clazz3, string2, clazz2)) != null) {
                    VersionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VersionUtil.calcField_1141(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VersionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VersionUtil.calcClass_380(413254046593903L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1140(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1141(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1142(long l, long l2) {
        int n = VersionUtil.calcInt_469(l, l2);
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
                clazz3 = VersionUtil.calcClass_380(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VersionUtil.calcClass_380(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VersionUtil.calcMethod_1140(clazz, string, clazz2, n2, classArray2)) != null) {
                        VersionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VersionUtil.calcClass_380(413254046593903L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VersionUtil.calcMethod_1141(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VersionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VersionUtil.calcClass_380(413254046593903L, 0L);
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

    private static MethodHandle calcMethodHandle_380(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == 'z' || c == '\u00f6' || c == 'c') {
                field = VersionUtil.calcField_1142(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VersionUtil.calcMethod_1142(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_483(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VersionUtil.calcMethodHandle_380(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_527(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VersionUtil.class, "calcObject_482", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(VersionUtil.class, "calcInt_468", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(VersionUtil.class, "calcObject_483", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

