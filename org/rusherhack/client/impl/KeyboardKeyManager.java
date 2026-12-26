/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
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
import com.mojang.blaze3d.platform.Window;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.CipherUtil12;
import org.rusherhack.client.impl.CipherUtil24;
import org.rusherhack.client.impl.JsonElementUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class KeyboardKeyManager
extends BindManagerBase
implements IBindManager {
    private final JsonConfiguration jsonConfiguration;
    private final CipherUtil12 cipherUtil12;
    private final JsonConfiguration jsonConfiguration_1;
    private final JsonConfiguration jsonConfiguration_2;
    private final JsonElementUtil3 jsonElementUtil3;
    private final CipherUtil24 cipherUtil24;
    private static Setting[] listOfSetting;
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
    public IKey createKeyboardKey(int n) {
        int n2 = n;
        KeyboardKeyManager keyboardKeyManager = this;
        return new KeyboardKey(n2);
    }

    private static /* synthetic */ boolean lambda$onKeybindPress$0(EventKeybindPress eventKeybindPress, Object2ObjectMap.Entry object) {
        long l = longValue ^ 0x79F0DB2D91CL;
        EventKeybindPress eventKeybindPress2 = eventKeybindPress;
        eventKeybindPress = object;
        object = eventKeybindPress2;
        return ((EventKeybindPress)object).doesMatch((IKey)eventKeybindPress.getValue());
    }

    @Subscribe
    private void setEventKeybindPress(EventKeybindPress object) {
        long l = longValue ^ 0x1CDF89BC74ECL;
        KeyboardKeyManager keyboardKeyManager = object2;
        Object object2 = object;
        object = keyboardKeyManager;
        ((BindManagerBase)object).getBindRegistry().object2ObjectEntrySet().stream().filter(arg_0 -> KeyboardKeyManager.lambda$onKeybindPress$0((EventKeybindPress)object2, arg_0)).forEach(entry -> {
            long l = longValue ^ 0x2C95D19D7197L;
            ((IBindable)entry.getKey()).onKeybindEvent();
        });
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventKeyboard(EventKeyboard object) {
        block12: {
            int n;
            block11: {
                Setting[] settingArray;
                long l;
                block9: {
                    block10: {
                        block8: {
                            block7: {
                                l = longValue ^ 0x1C7E47D51C77L;
                                settingArray = KeyboardKeyManager.getSettingArray_17();
                                KeyboardKeyManager keyboardKeyManager = object2;
                                Object object2 = object;
                                object = keyboardKeyManager;
                                n = ((EventKeyboard)object2).getAction();
                                if (settingArray == null) break block7;
                                if (n != 3 >> 1) break block8;
                                n = ((EventKeyboard)object2).getStage().equals((Object)Stage.POST) ? 1 : 0;
                            }
                            if (settingArray == null) break block9;
                            if (n == 0) break block10;
                        }
                        return;
                    }
                    n = ((EventKeyboard)object2).getKey();
                }
                if (settingArray == null) break block11;
                long cfr_ignored_0 = 0x40C57F1651A4E993L ^ l;
                if (n == 292) break block12;
                long cfr_ignored_1 = 0x429CCF46CC5A4BD2L ^ l;
                n = InputConstants.method_15987((Window)Minecraft.method_1551().method_22683(), (int)292) ? 1 : 0;
            }
            if (n != 0) {
                return;
            }
        }
        JsonConfigurationUtil.CONST_4221.post((Event)new EventKeybindPress((EventKeyboard)object2), ((EventKeyboard)object2).getStage());
    }

    @Override
    public IKey parseKey(String object) {
        long l = longValue ^ 0x76B2A1053769L;
        KeyboardKeyManager keyboardKeyManager = object2;
        Object object2 = object;
        object = keyboardKeyManager;
        return GLFWConstants.fromLabel((String)object2);
    }

    @Override
    public IKey createMouseKey(int n) {
        int n2 = n;
        KeyboardKeyManager keyboardKeyManager = this;
        return new MouseKey(n2);
    }

    public KeyboardKeyManager() {
        long l = longValue ^ 0x345D294BED03L;
        Setting[] settingArray = KeyboardKeyManager.getSettingArray_17();
        KeyboardKeyManager keyboardKeyManager = this;
        long cfr_ignored_0 = 0x3F30A3BB0EAE993DL ^ l;
        KeyboardKeyManager keyboardKeyManager2 = this;
        long cfr_ignored_1 = 0x18D4A39A303441D5L ^ l;
        long cfr_ignored_2 = 0x2CFBACDB5920BB74L ^ l;
        this.jsonConfiguration_2 = JsonConfiguration.createConfiguration(ItemUtils.calcString_105("\u0010_\u001cR\u0001"), "modules");
        long cfr_ignored_3 = 0x8724D6F58155913L ^ l;
        keyboardKeyManager2.jsonConfiguration_1 = JsonConfiguration.createConfiguration(ItemUtils.calcString_105("\u0010_\u001cR\u0001"), "macros");
        long cfr_ignored_4 = 0x781D7F21C8CE16C7L ^ l;
        keyboardKeyManager2.jsonConfiguration = JsonConfiguration.createConfiguration(ItemUtils.calcString_105("\u0010_\u001cR\u0001"), "other");
        KeyboardKeyManager keyboardKeyManager3 = this;
        keyboardKeyManager.cipherUtil24 = new CipherUtil24(this);
        KeyboardKeyManager keyboardKeyManager4 = this;
        keyboardKeyManager3.jsonElementUtil3 = new JsonElementUtil3(this);
        KeyboardKeyManager keyboardKeyManager5 = this;
        keyboardKeyManager.cipherUtil12 = new CipherUtil12(this);
        JsonConfigurationUtil.CONST_4221.subscribe(this);
        Setting[] settingArray2 = settingArray;
        KeyboardKeyManager keyboardKeyManager6 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(keyboardKeyManager6.jsonConfiguration_2, keyboardKeyManager6.cipherUtil24);
        KeyboardKeyManager keyboardKeyManager7 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(keyboardKeyManager7.jsonConfiguration_1, keyboardKeyManager7.jsonElementUtil3);
        KeyboardKeyManager keyboardKeyManager8 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(keyboardKeyManager8.jsonConfiguration, keyboardKeyManager8.cipherUtil12);
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key object) {
        block4: {
            block3: {
                int n;
                block2: {
                    long l = longValue ^ 0x59C9C7B9D441L;
                    Setting[] settingArray = KeyboardKeyManager.getSettingArray_17();
                    KeyboardKeyManager keyboardKeyManager = object2;
                    Object object2 = object;
                    object = keyboardKeyManager;
                    n = ((EventMouse$Key)object2).getAction();
                    if (settingArray == null) break block2;
                    if (n != (3 & 5)) break block3;
                    n = ((EventMouse$Key)object2).getStage().equals((Object)Stage.POST) ? 1 : 0;
                }
                if (n == 0) break block4;
            }
            return;
        }
        JsonConfigurationUtil.CONST_4221.post((Event)new EventKeybindPress((EventMouse$Key)object2), ((EventMouse$Key)object2).getStage());
    }

    public static void setSettingArray_17(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_17() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        KeyboardKeyManager.longValue = VectorUtil.calcUtil3_2(-2441964588619687308L, -4913648347144285115L, MethodHandles.lookup().lookupClass()).calcLong_10(116854260543878L);
                        var20 = KeyboardKeyManager.longValue ^ 137638840749302L;
                        KeyboardKeyManager.listOfObject = new Object[79];
                        KeyboardKeyManager.listOfString_2 = new String[79];
                        KeyboardKeyManager.doVoid_404();
                        KeyboardKeyManager.map = new HashMap<K, V>(13);
                        KeyboardKeyManager.setSettingArray_17(new Setting[2]);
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
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u00dc\u009eHs\u00ddD\u00c8\u00fe\\s;\u00ce\u009f\u00d8\u00f7\\\u0010U\u00af\u00bc\u001frc!w\u000bp\u0097#\u00bds;\u001b\u0010\u00df\u00b1|\u00ce\u00ef\u00cf\u00ba\u00be\u0087\u00e2sm\u0082zw\u0088";
                        var17_6 = "\u00dc\u009eHs\u00ddD\u00c8\u00fe\\s;\u00ce\u009f\u00d8\u00f7\\\u0010U\u00af\u00bc\u001frc!w\u000bp\u0097#\u00bds;\u001b\u0010\u00df\u00b1|\u00ce\u00ef\u00cf\u00ba\u00be\u0087\u00e2sm\u0082zw\u0088".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = KeyboardKeyManager.calcString_268(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "{O\u009e\u00912\u0000\u0080l\u008a~\u00a9\u00c8=}\u00c1\r\u0010P5\u0017\t\u00fe\u00a6\u0005I\u0003|\u00faz\u009a\u0002\u00cb\u0017";
                            var17_6 = "{O\u009e\u00912\u0000\u0080l\u008a~\u00a9\u00c8=}\u00c1\r\u0010P5\u0017\t\u00fe\u00a6\u0005I\u0003|\u00faz\u009a\u0002\u00cb\u0017".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = KeyboardKeyManager.calcString_268(var19_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                KeyboardKeyManager.listOfString = var18_3;
                KeyboardKeyManager.listOfString_1 = new String[5];
                KeyboardKeyManager.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "/\u00ae\u00ca\u00f0*\u00f6\u0096\u0099<\u00bah\u00ab\u000e1\u0001\u00bc";
                var5_15 = "/\u00ae\u00ca\u00f0*\u00f6\u0096\u0099<\u00bah\u00ab\u000e1\u0001\u00bc".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl77:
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
        KeyboardKeyManager.listOfLong = var6_12;
        KeyboardKeyManager.listOfInteger = new Integer[2];
        KeyboardKeyManager.listOfString[4] = ".\u00d9r(\u0084\u00ff\u00d8\u00f8";
        KeyboardKeyManager.listOfString_2[1] = "java/lang/Boolean";
        KeyboardKeyManager.listOfString_2[6] = "java/lang/Void";
        KeyboardKeyManager.listOfString_2[33] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_190(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_268(byte[] byArray) {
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

    private static String calcString_269(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C29;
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
            KeyboardKeyManager.listOfString_1[n2] = KeyboardKeyManager.calcString_268(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_452(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = KeyboardKeyManager.calcString_269(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_489(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_434(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x36BD;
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
            KeyboardKeyManager.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_435(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = KeyboardKeyManager.calcInt_434(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_490(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_436(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 23;
            case 2 -> 29;
            case 3 -> 49;
            case 4 -> 62;
            case 5 -> 54;
            case 6 -> 47;
            case 7 -> 25;
            case 8 -> 60;
            case 9 -> 21;
            case 10 -> 32;
            case 11 -> 5;
            case 12 -> 45;
            case 13 -> 37;
            case 14 -> 28;
            case 15 -> 13;
            case 16 -> 34;
            case 17 -> 26;
            case 18 -> 50;
            case 19 -> 3;
            case 20 -> 56;
            case 21 -> 11;
            case 22 -> 63;
            case 23 -> 40;
            case 24 -> 8;
            case 25 -> 48;
            case 26 -> 10;
            case 27 -> 16;
            case 28 -> 46;
            case 29 -> 6;
            case 30 -> 61;
            case 31 -> 15;
            case 32 -> 53;
            case 33 -> 27;
            case 34 -> 42;
            case 35 -> 35;
            case 36 -> 51;
            case 37 -> 44;
            case 38 -> 2;
            case 39 -> 57;
            case 40 -> 20;
            case 41 -> 7;
            case 42 -> 9;
            case 43 -> 43;
            case 44 -> 39;
            case 45 -> 14;
            case 46 -> 18;
            case 47 -> 33;
            case 48 -> 0;
            case 49 -> 12;
            case 50 -> 36;
            case 51 -> 4;
            case 52 -> 24;
            case 53 -> 30;
            case 54 -> 1;
            case 55 -> 31;
            case 56 -> 41;
            case 57 -> 52;
            case 58 -> 19;
            case 59 -> 22;
            case 60 -> 58;
            case 61 -> 17;
            case 62 -> 38;
            default -> 55;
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
        KeyboardKeyManager.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_404() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u007f_Z;i\u0002cEXgs\u0016sF\u0013vt\u0005u\u0003Npo\u0003yCZ;H\u0012dYT{|";
        objectArray[1] = Boolean.TYPE;
        KeyboardKeyManager.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "\u0019\u00121\u000eD}\u0005\b3R^i\u0015\u000bxCZa\u0013\u000e\"\u000e_e\u0006\fx\u0120";
        objectArray[3] = "`[nU\u00024|Al\t\u0018 lB'\u0018\u001c(jG}U\u00111f\u0007j\u0014\u001e'fN'1\u0003.ajf\u0015\u0016(h\\{\u001a\u0004(`G";
        objectArray[4] = "\u007f\u0007}\u0019\u0005_c\u001d\u007fE\u001fKs\u001e4T\u0018Xu[\u007fA\u0012Dd[_A\u0012Dd7oD";
        objectArray[5] = "Y\f\n\b\u0017fR\u0003\u001bGvhY\b\u001f\u001d";
        objectArray[6] = Void.TYPE;
        KeyboardKeyManager.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "C6U\"k\u0003_,W~q\u0017O/\u001cou\u001fI*F\"x\u0006EjGxp\u001a_j{x|\u001by0[`j";
        objectArray[8] = "WQ\"\"f5\\^3m\u001b-OY:$";
        objectArray[9] = "\u0018R\u0004`M\u001a\u0004H\u0006<W\u000e\u0014KM-S\u0006\u0012N\u0017`^\u001f\u001e\u000e\u0016'\u0011\u0018\u001eN\u0007!HA I\r*P\u0018!I\u00069w\u000e\u0019D\u000f+M-\u0016S\u0006";
        objectArray[10] = "U6+_I\\|\u000f7EK\u0000f\u001b'F\u0000\u0011a\b!\u0003]\u0017z\u000e-CI\\]\u001f0YG\u001ciA";
        objectArray[11] = "\u0006Dt/3\u0019\u001a^vs)\r\n]=b-\u0005\fXg/\u041e";
        objectArray[12] = "v\u0017\u000f\u0013\u0000&j\r\rO\u001a2z\u000eF^\u001e:|\u000b\u001c\u0013\u001b>i\tF\u00c6";
        objectArray[13] = "C\u0013rA\u000f\f_\tp\u001d\u0015\u0018O\n;\f\u0011\u0010I\u000faA\u0014\u0014\\\r;\u0464";
        objectArray[14] = "RITvQdRIC*]kH\u0002C4]~Os\u0011m\r";
        objectArray[15] = "\u001b\u0014\u0003EX\u0017\u0007\u000e\u0001\u0019B\u0003\u0017\rJ\bF\u000b\u0011\b\u0010EC\u000f\u0004\nJ\u0517";
        objectArray[16] = "f#pB(\u007fz9r\u001e2kj:9\u000f6cl?cB3gy=9\u01eb";
        objectArray[17] = "\u00050\u0014<\u0015n\u0019*\u0016`\u000fz\t)]q\u000br\u000f,\u0007<\u0006k\u0003l\u0010}\t}\u0003%]Q\bu\f+\u0014g\u0015z\u001e+\u001c|";
        objectArray[18] = "@j%b3z\\p'>)nLsl/.}J61)3fNt+6$!fK'>(nCq8-#cJ";
        objectArray[19] = "#X#\nl+'E#\u001bq+dJl\fv7>EaQm  In\u000bql\u0005Ng\u001aa6\u0019Iy";
        objectArray[20] = "Z\u0002\u0006y' D\n\u001c6z!B\u0006\u0011u'\u0006D\u0011\u0015yd";
        objectArray[21] = "y9\u0011a!\u0014e#\u0013=;\u0000u X,<\u0013se\u0014&=\u00058\t\u001f!7,w%\u0017(6\u0013T*\u0005*";
        objectArray[22] = "\"w4,md&j4=pdee{*wx?jvwlo!fy-p#\u0004ap<`yyLx3fn?N{)";
        objectArray[23] = ")\u0014@\u0002u87\u001cZM=8-\u0016B\n4#m6Y\r(8.\u0010D";
        objectArray[24] = "\rl\u001de\u0003`\u0013d\u0007*K`\tn\u001fmB{I]\u0019aI|\u0004l\u001fa";
        objectArray[25] = "Z:\u001277\u001a^'\u0012&*\u001a\u001d(]1-\u0006G'Pl6\u0011Y+_6*]|,V':\u0007\u0001\u0001^(<\u0010G\u0003]2}6]:N;";
        objectArray[26] = "\u00063(chl\u001a)*?rx\n*a.uk\fo-$t}G\b\r$t}\b##(";
        objectArray[27] = "&u%\rD\u0007:o'Q^\u0013*ll@Z\u001b,i6\rW\u0002 )'US\u001c=tlJX\u0006,u,BZ\\\fq'MB9,~ JX\u0016\u0019u'PE";
        objectArray[28] = "\u001du5N\f\t\u0001o7\u0012\u0016\u001d\u0011l|\u0003\u0011\u000e\u0017)0\t\u0010\u0018\\l7\u0019P59b+";
        objectArray[29] = "f=iI\u0011\tO\u0004uS\u0013UU\u0010ePXDR\u0003c\u0015\u0005BI\u0005oU\u0011\tn\u0014rO\u001fIZJ";
        objectArray[30] = "\u001b\u0005\u0012k*C\u0007\u001f\u001070W\u0017\u001c[&7D\u0011Y\u00103=X\u0000Y\u0001<(SZ2\u0003 6B";
        objectArray[31] = "]w1UL~Am3\tVjQnx\u0018QyW+3\r[eF+%\u000f_lW+\u0005\u000f_lW";
        objectArray[32] = "I.vs3\rU4t/)\u0019E7?>-\u0011C2es \bOrt+$\u0016R/?>-\u0011C2es(\u0016V)es\u0004\u000eC2e\u0010.\rU95\u0016$\u0001";
        objectArray[33] = Integer.TYPE;
        KeyboardKeyManager.listOfString_2[33] = "java/lang/Integer";
        objectArray[34] = "9\u001486b\t%\u000e:jx\u001d5\rq{|\u00153\b+6q\f?H:nu\u0012\"\u0015q{|\u00153\b+6y\u0012&\u0013+6U\n3\b+Su\u00054\t>jt";
        objectArray[35] = "\u0014ri\u0003d\u000b\u0014r~_h\u0004\u000e9~Ah\u0011\tH.\u001b>W";
        objectArray[36] = "V7e)\u0005)V7ru\t&L|rk\t3K\r 7\\q";
        objectArray[37] = "y$d`j\u0015y$s<f\u001acos\"f\u000fd\u001e#\u007f7";
        objectArray[38] = "d4(2FGx.*n\\Sh-a\u007fX[n(;2UBbh-uZV%-*e\u001auG\u0000\u0018_[\\x2.r@A";
        objectArray[39] = "}L \u0015F)tP'Hv\u0490D\u0013~\u001a\u000f6?Dv\u0011M";
        objectArray[40] = "f{a\u000ek5;(>\u0012\u0004'klG\u0013uH=hmDi&x)y\u0012\u0004";
        objectArray[41] = "~<\u0011\u000e\u007f\u0015c5\u0005]\u0006\u0011v#)\u000bz\u001f|9`\u0006o\u0005zo\u0010\t8@*_";
        objectArray[42] = "(=w\t\nb88r\u000esh+:)6\u001al<9LO\rg5l+J\n7<].\u001dHjh`=\u0019IlQ";
        objectArray[43] = "\rTWvf\fMWO7\u0006LK\u0001]-|V\\\u0006&}~^\f\u0006H8?JZk\u001a$`JU\u001a]*x\t6";
        objectArray[44] = "BKkF\u00180\u0018\u0002)Ztb\u007fF)I\u0010\u007f\u0018C.\u0019\u0019NB\u00056LE)G\u0002fEt";
        objectArray[45] = "\u000e\u001etBO-\u001e\u0018}^>+\u000e\u001c^_X(9\r{_E8\u0019\u0011\u0014P[)Y\u001fpBQ~\u001b`";
        objectArray[46] = "@d5eLi\u0011cs(>\"~?s;Z?\u0019:tkS\u000eC|l>\u000fiF{<7>";
        objectArray[47] = "}ey\u0013/\u001a,i$\u001cO\u0017w\u007fQ\u0005$\u0019\u0010j\"\u000b-\u001e*8!\u00035y,gz\u0011,\bkibRO";
        objectArray[48] = "4\u0010\"m\u000e\u001c=\f%0>\u0438\r\u0016~c\\\u0002l\u0007g7^f";
        objectArray[49] = "%B\rv)er\u000e\u00137\u0013\u02af\u0015O\u00022pz*D\u0005qx\u000b";
        objectArray[50] = "7\u0016V&bYjE\t:\rK:\u0001m?iY:}\b.d\u001e:\u0013MopHW";
        objectArray[51] = "xO`p<4x\u00107\u001e\u01e2\u0004q\u0017<ph|\"@\u007f&\u00068*O{}w\u007f$W8\u001e";
        objectArray[52] = "\u0017J JAE\u0017\u0000t\u001d!G\u0002F*AMuV\u0007w\u001f!Z\u001fP&FFZU\u0004q&";
        objectArray[53] = "\u0010=\b\u001c\u001f\u001f\u0019!\u000fA/\u0006)2ZB\u0010\u0003O$JGP";
        objectArray[54] = "@+\u0019Ca\u0006\u0011'DL\u0001\u000bL/\u0000Q{eMq\u0016Fk\u000fK*\rP\u0001\bM.\u0003\\bYAs\f<";
        objectArray[55] = "7k\u000e'\u0018099B.%f=/0#T\t6:\b/\u0015y9mM\u007f%";
        objectArray[56] = "e\u0012\t\u0018e~2^\u0017Y_\u0556U\u0014W\u0016opnTT\u000e.";
        objectArray[57] = "N\rU\u0004\u0019#G\u0011RY)\u040awR\u000b\u000bP<\f\u0005\u0003\u0000\u0012";
        objectArray[58] = "<\u0017_\u001fU\n<H\bq\u056e:5O\u0003\u001f\u0001Bf\u0018@Io";
        objectArray[59] = "Em\u000bJ\"\\K?GC\u001f\nO)-_v\nOU\u0012Z'\u001aS'\u0019H\u007fX\"";
        objectArray[60] = "\u0011?Ji\u0018~Q<R(x=M{GY\u001cyTfA8\u001a{Oa;=\u0001}UqI6\u0013%\u0017\u0000\u0007;\u001e8Iq@5\u0006{*";
        objectArray[61] = "F\u0017D#`3\u001a@\u0019a\f*A3\u0010.f,A\u001c0!a+[pA=j0D\u0001\u00063rs'";
        objectArray[62] = "\u000e-<z\b\u0004\u00071;'8\u027f7+`tZ\u001aV:y X~\u000b*af[\u000fL$y%8";
        objectArray[63] = "^O\u0014\u001fy7LXKAD6NZFF!M_@NP$.\u000eL\u0013_D";
        objectArray[64] = "lr\u0003;qRb O2L\u0004f6790\nl,~4%\u0010jz\u000e;rU:J";
        objectArray[65] = "\u0012.5Jn*\u000f'!\u0019\u0017.\u001a1\u001fX~.\u001aM ]/>\u0006?+Ow|w";
        objectArray[66] = "S\u0018\u0015=I\u0007Z\u0004\u0012`y\u054fjLEc\u0012\u001fZMJ3\u0019";
        objectArray[67] = "}\u007f\u000fG\u0011ke8\u001f\u001dkgx-\u000fh\u0002wt tO\u00040syI\\\u00001u@M\u0013Qeq8\u001eD\u00123\u001f";
        objectArray[68] = "\"Zz\u0005m\u0012+F}X]\u0001\u001bV-\u001d=\u0006!\u0002$\t8hrS8\u00043R&Z,\u0001]";
        objectArray[69] = "%>TM[*74\u0003\u000f$)!9T\u001cXt\f1[\u001aO2\u0006=E\rU\u0015&'9\u001bKq{fC\t\\.%[";
        objectArray[70] = "NBt`ZrEP,\"+mSF%{P\u0000\u0011C%%FnT\u00021s+9\u0014\u0001\"qSjCBt\u001f";
        objectArray[71] = "s``tCDz|g)s\u016eJl r\u001aC)ucd\u001e";
        objectArray[72] = "/\u001fnm\u0012\u007f&\u0003i0\"\u03ba\u0016@0b[`m\u00178i\u0019";
        objectArray[73] = "\u0012eeCC\u0002\u0014/2^\"\r\u0018biFN?L#8\u0011\u001dh\r%yMB\u0019L&5Q\"\u000e\u001ceh\u0011R\u0001K 8!\u001bVOpgYH\u0001\f&\t";
        objectArray[74] = "8\u0000\u0003cPQ8JW40S-\f\th\\azJW?\u000b68K\u0019cPGyHU\u007f0";
        objectArray[75] = "rhvZ|P%`}\u0018\u0019@2`q_t`/kvBvV2ddB~MH0fB}\u001a/5a\u0012t+usyG(Lpt)N\u0019\u0011-caFbF%h##";
        objectArray[76] = "`\u001f\"(>O7S<i\u0004\u03e9P\u0012~6{\u001b>E2(:";
        objectArray[77] = "N\u0016o\u0014B{E\u00047V3Qm4\u000bkWp\u0012\u0010&\u0019\\bJR";
        Object[] objectArray2 = objectArray;
        objectArray[78] = "~#\u0017J\u0006\u007fu$TBw:#\"MR\u000b-4\u0006KO\u0019!!MFRH{<?OJ\u0010<N!\u0015[\u0006/67PM\u000f@r/JT\u001415!R\u0017w";
    }

    private static Class calcClass_359(long l, long l2) {
        Class<?> clazz = null;
        int n = KeyboardKeyManager.calcInt_436(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            KeyboardKeyManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1077(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1078(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1079(long l, long l2) {
        int n = KeyboardKeyManager.calcInt_436(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = KeyboardKeyManager.calcClass_359(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = KeyboardKeyManager.calcClass_359(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = KeyboardKeyManager.calcField_1077(clazz3, string2, clazz2)) != null) {
                    KeyboardKeyManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = KeyboardKeyManager.calcField_1078(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        KeyboardKeyManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = KeyboardKeyManager.calcClass_359(375996486066709L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1077(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1078(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1079(long l, long l2) {
        int n = KeyboardKeyManager.calcInt_436(l, l2);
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
                clazz3 = KeyboardKeyManager.calcClass_359(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = KeyboardKeyManager.calcClass_359(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = KeyboardKeyManager.calcMethod_1077(clazz, string, clazz2, n2, classArray2)) != null) {
                        KeyboardKeyManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = KeyboardKeyManager.calcClass_359(375996486066709L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = KeyboardKeyManager.calcMethod_1078(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        KeyboardKeyManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = KeyboardKeyManager.calcClass_359(375996486066709L, 0L);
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

    private static MethodHandle calcMethodHandle_359(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'c' || c == '\u00c6' || c == '\u00c9' || c == '\u00e0') {
                field = KeyboardKeyManager.calcField_1079(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = KeyboardKeyManager.calcMethod_1079(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_453(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = KeyboardKeyManager.calcMethodHandle_359(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_491(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(KeyboardKeyManager.class, "calcObject_452", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(KeyboardKeyManager.class, "calcInt_435", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(KeyboardKeyManager.class, "calcObject_453", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

