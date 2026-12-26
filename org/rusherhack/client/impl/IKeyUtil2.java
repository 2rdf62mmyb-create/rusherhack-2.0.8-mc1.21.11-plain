/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.Settings;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.impl.BooleanSetting3;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IKeyUtil2
extends Module {
    private final BooleanSetting booleanSetting;
    private final NullSetting nullSetting;
    private final NumberSetting<Float> numberSetting;
    private final BindSetting bindSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1232;

    public ModuleCommand getModuleCommand() {
        return null;
    }

    @Subscribe
    private void setEventBaritoneControl(EventBaritoneControl object) {
        block4: {
            int n;
            block3: {
                long l = longValue ^ 0x406D98B17554L;
                Setting[] settingArray = SettingUtil.getSettingArray_22();
                IKeyUtil2 iKeyUtil2 = object2;
                Object object2 = object;
                object = iKeyUtil2;
                n = ((IKey)((IKeyUtil2)object).bindSetting.getValue()).isKeyDown();
                if (settingArray != null) {
                    if (n != 0) {
                        ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
                        return;
                    }
                    n = ((Boolean)((IKeyUtil2)object).booleanSetting.getValue()).booleanValue() ? 1 : 0;
                }
                if (settingArray == null) break block3;
                if (n == 0) break block4;
                float f = (float)(System.currentTimeMillis() - LinkedListUtil.CONST_2329.getLastUpdate()) - ((Float)((IKeyUtil2)object).numberSetting.getValue()).floatValue() * 1000.0f;
                n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
            }
            if (n > 0) {
                ((EventCancellable)object2).setCancelled((3 & 5) != 0);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public IKeyUtil2() {
        long l = longValue ^ 0x731634160EB4L;
        IKeyUtil2 iKeyUtil2 = jsonSerializable;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        IKeyUtil2 iKeyUtil22 = iKeyUtil2;
        long cfr_ignored_0 = 0x7CBA463E2A077DEFL ^ l;
        long cfr_ignored_1 = 0x6B264AEC4B3FA9ACL ^ l;
        super("Baritone", "Control Baritone settings", ModuleCategory.CLIENT);
        IKeyUtil2 iKeyUtil23 = iKeyUtil2;
        long cfr_ignored_2 = 0x2A7388C8A1F53BFL ^ l;
        long cfr_ignored_3 = 0x1144C5F8CB4C50C6L ^ l;
        iKeyUtil22.booleanSetting = new BooleanSetting("LagStop", "Pause baritone while the server's lagging", 5 >> 2);
        IKeyUtil2 iKeyUtil24 = iKeyUtil2;
        long cfr_ignored_4 = 0x1B334153C8043DA1L ^ l;
        iKeyUtil23.numberSetting = new NumberSetting<Float>("Time", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        IKeyUtil2 iKeyUtil25 = iKeyUtil2;
        long cfr_ignored_5 = 0x5F66E4D2247404C6L ^ l;
        long cfr_ignored_6 = 0x40466FB592438737L ^ l;
        iKeyUtil22.bindSetting = new BindSetting("PauseBind", "Custom key that pauses baritone while held", NullKey.INSTANCE);
        IKeyUtil2 iKeyUtil26 = iKeyUtil2;
        long cfr_ignored_7 = 0x2C5A636A669E5DB3L ^ l;
        iKeyUtil22.nullSetting = new NullSetting("BaritoneSettings");
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 ^ 3] = iKeyUtil2.numberSetting;
        iKeyUtil22.booleanSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[3];
        settingArray3[2 & 5] = iKeyUtil2.booleanSetting;
        settingArray3[4 ^ 5] = iKeyUtil2.bindSetting;
        settingArray3[2] = iKeyUtil2.nullSetting;
        iKeyUtil2.registerSettings(settingArray3);
        Iterator iterator = IKeyUtil2.plainSite_1232((long)6620148017025245486L, (long)l).allSettings.iterator();
        Setting[] settingArray4 = settingArray;
        while (iterator.hasNext()) {
            JsonSerializable jsonSerializable = (Settings.Setting)iterator.next();
            try {
                String string = jsonSerializable.getName().substring(5 >> 3, 4 ^ 5).toUpperCase() + jsonSerializable.getName().substring(4 ^ 5);
                IKeyUtil2 iKeyUtil27 = jsonSerializable;
                if (settingArray4 != null) {
                    if (iKeyUtil27.getValueClass() != Boolean.class) continue;
                    iKeyUtil27 = jsonSerializable;
                }
                jsonSerializable = iKeyUtil27;
                jsonSerializable = new BooleanSetting3(iKeyUtil2, string, (Boolean)((Settings.Setting)jsonSerializable).value, (Settings.Setting)jsonSerializable);
                ((BooleanSetting)jsonSerializable).setShouldSerialize((3 ^ 3) != 0);
                Setting[] settingArray5 = new Setting[2 ^ 3];
                settingArray5[3 ^ 3] = jsonSerializable;
                iKeyUtil2.nullSetting.addSubSettings(settingArray5);
            }
            catch (Exception exception) {
                if (settingArray4 != null) continue;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                IKeyUtil2.longValue = VectorUtil.calcUtil3_2(3499502494038493393L, -3215361188215699901L, MethodHandles.lookup().lookupClass()).calcLong_10(266746730363337L);
                IKeyUtil2.listOfObject = new Object[71];
                IKeyUtil2.listOfString_2 = new String[71];
                IKeyUtil2.doVoid_614();
                IKeyUtil2.map = new HashMap<K, V>(13);
                var0 = IKeyUtil2.longValue ^ 21576385925932L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "\u00e4\u00ec\"\u0019.\u00b5\u0083\u00f2\u009a\u00a8\u00d9\u0086\u0005_Q\u00f7*\u00e6\u0095\u00d2^\u0080\u00f4\u00f3:\u008d\u00ca5k`\u00d3P\u00aa\u0014^i:\u00b2\u0083ip\u0004\u00d0\u00ea\u00e5\u001a\u00b7i \u00b5\u00f2\u0016\u0096\u00f3\u00c8v\u00fa\u00dd_t\u009b\u00efp\u0005\u00bd\u00ab&\u00e2Cn\u001a\u00b5\u00d0\u00c1M\u00fck\u00b1\u00b1\u00da8\u0006ZzI\u00f6\u0087\u009b\u00f1\u00a8\u001e'\u00f2\u0088\u00a0uke\u00eej\u00c1\u00b5\u0095\u00abT\u0085\u008cm\u00f7\u00b9\u00ba\u00ec\u0012W\u007f\u00e9\u00a0\u00cf\u0011A\u00a0\u0012\u00a9g\u0098[:\u000e~\u00e0\u0098\u0082\u00c4\u0004\u00e7-A \u001bl\u00ed\u0019\\r_1\u00b9\u00e5\u0087\u0010!t\u0001\u00cb\u0016vkS\u008f\u0011Om\u008b\u00c5\u00b9P\u00f8\u00c7:\u00b0\u0010\u00cc\u0000\u00cc\"\u0010\u009c+\u00f3f\u00f1\u00af\u00985H\u0096\u00f1H2\u0088\u0098g\u00b8w$\u0018\u00903\u0097\u0083\u00d07\u0001\u0016\u00abv\u00b5\u00dcI D\u008d\u000e\u00c8\u00ce\u00dc\u00e0j\u00cd\u00c1\u009d}\u0003$\u00d1\u0006\u0095\u00a2>B,%d\u009c\u00b2T]k\u00b8Eu*b\u0014\u0015\u00b8d\u00ab@\u00e8\u00d0\u00ea\u00b5#\u0016@\u00a2?\u00fd\u0007 \u00d7\u0095%I\u0002_\u00edb\u00b7\u0013\u00d0~\u008f!\u0097\u00f3D\u00a89\u0016\u00aeej?\u0007\u00f0\u00d9\u00cd\u00e0h\u00eer";
                var8_6 = "\u00e4\u00ec\"\u0019.\u00b5\u0083\u00f2\u009a\u00a8\u00d9\u0086\u0005_Q\u00f7*\u00e6\u0095\u00d2^\u0080\u00f4\u00f3:\u008d\u00ca5k`\u00d3P\u00aa\u0014^i:\u00b2\u0083ip\u0004\u00d0\u00ea\u00e5\u001a\u00b7i \u00b5\u00f2\u0016\u0096\u00f3\u00c8v\u00fa\u00dd_t\u009b\u00efp\u0005\u00bd\u00ab&\u00e2Cn\u001a\u00b5\u00d0\u00c1M\u00fck\u00b1\u00b1\u00da8\u0006ZzI\u00f6\u0087\u009b\u00f1\u00a8\u001e'\u00f2\u0088\u00a0uke\u00eej\u00c1\u00b5\u0095\u00abT\u0085\u008cm\u00f7\u00b9\u00ba\u00ec\u0012W\u007f\u00e9\u00a0\u00cf\u0011A\u00a0\u0012\u00a9g\u0098[:\u000e~\u00e0\u0098\u0082\u00c4\u0004\u00e7-A \u001bl\u00ed\u0019\\r_1\u00b9\u00e5\u0087\u0010!t\u0001\u00cb\u0016vkS\u008f\u0011Om\u008b\u00c5\u00b9P\u00f8\u00c7:\u00b0\u0010\u00cc\u0000\u00cc\"\u0010\u009c+\u00f3f\u00f1\u00af\u00985H\u0096\u00f1H2\u0088\u0098g\u00b8w$\u0018\u00903\u0097\u0083\u00d07\u0001\u0016\u00abv\u00b5\u00dcI D\u008d\u000e\u00c8\u00ce\u00dc\u00e0j\u00cd\u00c1\u009d}\u0003$\u00d1\u0006\u0095\u00a2>B,%d\u009c\u00b2T]k\u00b8Eu*b\u0014\u0015\u00b8d\u00ab@\u00e8\u00d0\u00ea\u00b5#\u0016@\u00a2?\u00fd\u0007 \u00d7\u0095%I\u0002_\u00edb\u00b7\u0013\u00d0~\u008f!\u0097\u00f3D\u00a89\u0016\u00aeej?\u0007\u00f0\u00d9\u00cd\u00e0h\u00eer".length();
                var5_7 = 80;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = IKeyUtil2.calcString_516(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00a0\u00aa\u00f5\u00d6\u00e5\u00b7\u00aamB\u00eb6\u00e9\u00bc\u00c8\u00af\u00c3(\u000f\u000b*x\u009a\u00c5Q\u00c4\u00b5\u00104m%?m\u00f8\u00fd7\u0088\u008b\u009c\u00ceZ\u00db\u0012\u00ad\u0091x\u0097\u00b3\u00a1\u0098\u00e6\u00d1\bMB\u00da\u00a3\u00be";
                    var8_6 = "\u00a0\u00aa\u00f5\u00d6\u00e5\u00b7\u00aamB\u00eb6\u00e9\u00bc\u00c8\u00af\u00c3(\u000f\u000b*x\u009a\u00c5Q\u00c4\u00b5\u00104m%?m\u00f8\u00fd7\u0088\u008b\u009c\u00ceZ\u00db\u0012\u00ad\u0091x\u0097\u00b3\u00a1\u0098\u00e6\u00d1\bMB\u00da\u00a3\u00be".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = IKeyUtil2.calcString_516(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        IKeyUtil2.listOfString = var9_3;
        IKeyUtil2.listOfString_1 = new String[8];
        IKeyUtil2.listOfString[3] = "\u00d4K\u0096y\u00cb\u00d1\u00f5\u00bc";
        IKeyUtil2.listOfString[6] = "\u0090@7\u00efF\u0098\u00ee\u008f";
        IKeyUtil2.listOfString[7] = "0\u0083^\u008dh\u00f6\u009czG/5G\u0081G\u00e7M5O\u00f6\u00aa\u009f\u00b9\u00db\\";
        IKeyUtil2.listOfString_2[1] = "java/lang/Boolean";
        IKeyUtil2.listOfString_2[6] = "java/lang/Void";
        IKeyUtil2.listOfString_2[16] = "java/lang/Integer";
        IKeyUtil2.listOfString_2[25] = "java/lang/Float";
        IKeyUtil2.listOfString_2[33] = "java/lang/Long";
    }

    private static Exception calcException_7(Exception exception) {
        return exception;
    }

    private static String calcString_516(byte[] byArray) {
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

    private static String calcString_517(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1CAA;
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
            IKeyUtil2.listOfString_1[n2] = IKeyUtil2.calcString_516(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_723(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IKeyUtil2.calcString_517(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_814(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_728(long l, long l2) {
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
            case 1 -> 23;
            case 2 -> 5;
            case 3 -> 24;
            case 4 -> 51;
            case 5 -> 11;
            case 6 -> 44;
            case 7 -> 1;
            case 8 -> 50;
            case 9 -> 38;
            case 10 -> 9;
            case 11 -> 37;
            case 12 -> 43;
            case 13 -> 30;
            case 14 -> 48;
            case 15 -> 58;
            case 16 -> 52;
            case 17 -> 63;
            case 18 -> 57;
            case 19 -> 45;
            case 20 -> 40;
            case 21 -> 54;
            case 22 -> 55;
            case 23 -> 3;
            case 24 -> 56;
            case 25 -> 2;
            case 26 -> 25;
            case 27 -> 10;
            case 28 -> 17;
            case 29 -> 42;
            case 30 -> 41;
            case 31 -> 4;
            case 32 -> 34;
            case 33 -> 7;
            case 34 -> 0;
            case 35 -> 12;
            case 36 -> 61;
            case 37 -> 60;
            case 38 -> 59;
            case 39 -> 46;
            case 40 -> 26;
            case 41 -> 53;
            case 42 -> 18;
            case 43 -> 19;
            case 44 -> 8;
            case 45 -> 32;
            case 46 -> 47;
            case 47 -> 14;
            case 48 -> 13;
            case 49 -> 33;
            case 50 -> 62;
            case 51 -> 29;
            case 52 -> 20;
            case 53 -> 35;
            case 54 -> 36;
            case 55 -> 28;
            case 56 -> 27;
            case 57 -> 15;
            case 58 -> 6;
            case 59 -> 21;
            case 60 -> 16;
            case 61 -> 22;
            case 62 -> 49;
            default -> 39;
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
        IKeyUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_614() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "]\u0011\u0002~2\u007fA\u000b\u0000\"(kQ\bK3/xWM\u001654~[\r\u0002~\u0002e]\u000f\u00001.YW\u0017\u00119.m";
        objectArray[1] = Boolean.TYPE;
        IKeyUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "\f|<zB\r\u0010f>&X\u0019\u0000eu7\\\u0011\u0006`/zY\u0015\u0013bu\u024f";
        objectArray[3] = "SPp=CiOJraY}_I9p]uYLc=PlU\fdvEhULp=suRFDvEhULp";
        objectArray[4] = "?L|\u0015y #V~Ic43U5Xd'5\u0010h^\u007f!9P|\u0015X0$JrUl";
        objectArray[5] = ",\u0004\b\r\u0005k\u0005=\u0014\u0017\u00077\u001f)\u0004\u0014L&\u0018:\u0002Q\u0011 \u0003<\u000e\u0011\u0005k$-\u0013\u000b\u000b+\u0010s";
        objectArray[6] = Void.TYPE;
        IKeyUtil2.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "\u001c+;9N-\u0010/g1J+P\b(\"S6\u0011$,\u0011j\u000b";
        objectArray[8] = "4}L\u007fx58y\u0010w|3xO[bx38{M";
        objectArray[9] = "W\\\u0017\u0014*+KF\u0015H0?[E^Y7,]\u0000\u0003_,*Q@\u0017\u0014\u0016+UL\u0015H\u000b;LZ\u0019T?";
        objectArray[10] = "\u0003o>?7d\b`/p\\p\nk8*pg\u0007";
        objectArray[11] = "Q:z|U\u0000M x O\u0014]#31K\u001c[&i|N\u0018N$3\u020b";
        objectArray[12] = "\\@'\u001c\riuy;\u0006\u000f5om+\u0005D$h~-@\u0019\"sx!\u0000\riTi<\u001a\u0003)`7";
        objectArray[13] = "V:\u001d\u001bvBH2\u0007T\u0011CY)\n\u000e7E";
        objectArray[14] = "\u000e\u001d\u001c\u0007ID\u0005\u0012\rH(J\u000e\u0019\t\u0012";
        objectArray[15] = "\b\u00049\u001eWr\u0003\u000b(Q*j\u0010\f!\u0018";
        objectArray[16] = Integer.TYPE;
        IKeyUtil2.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "\\An\u0011:\u0004BIt^X\u0018ET";
        objectArray[18] = "5(\u0016\u0011yA)2\u0014McU91_\\g]?4\u0005\u0011jD3t\u0017Zj@/(\u0014\u0011f[>/\u001dZ%y5>\u0004Sn";
        objectArray[19] = "+W<\u0017,D\u0002n \r.\u0018\u0018z0\u000ee\t\u001fi6K8\u000f\u0004o:\u000b,D#~'\u0011\"\u0004\u0017 ";
        objectArray[20] = "]\u0013L\u0017*+Q\u0017\u0010\u001f.-\u0011![\n*-Q\u0015MZ\r!K\u0006W\u00109";
        objectArray[21] = "\u001c[VtzO\u0017TG;\u0017O\u0017IS";
        objectArray[22] = "\u001f!Q2$0\u0003;Sn>$\u00138\u0018\u007f:,\u0015=B275\u0019}Ch?)\u0003}Y~< \u0013'E2\u0005&\u0002<Zp4$\u0002";
        objectArray[23] = "Po-aX\u0000Lu/=B\u0014\\vd,F\u001cZs>aK\u0005V3,*K\u0001Jo/aG\u001a[h&*\u00048Py?#O6^i/(E\u0007F";
        objectArray[24] = "\n\u0005\u0012A\bf\u0001\n\u0003\u000e`f\u000f\u0005\u0010";
        objectArray[25] = Float.TYPE;
        IKeyUtil2.listOfString_2[25] = "java/lang/Float";
        objectArray[26] = ":a1bP)&{3>J=6xx/M.0=%)V(<}1bl)9\u007f\u0005)V(<}1";
        objectArray[27] = "|\u0001]\n%Jw\u000eLEIIy\fN\ne";
        objectArray[28] = "[Mb8\u001a\"GW`d\u00006WT+u\u0007%Q\u0011pb\u0001;G\u0011Vb\u001a>ZXPb\u0001;G";
        objectArray[29] = "\u0005\t-\u0002\u00028\u0019\u0013/^\u0018,\t\u0010dO\u001f?\u000fU(E\u001e)D\u0010/U^\u0003\u001f\u0017&g\u00154";
        objectArray[30] = "C~\u0011\u00102q_d\u0013L(eOgX],mIb\u0002\u0010!tE\"\u0010[!pY~\u0013\u0010#kAa\u0017P$*ac\u0012K,aoc\u001bS!jH";
        objectArray[31] = "\u001blIO11\u0007vK\u0013+%\u0017u\u0000\u0002,6\u00110L\b- ZuK\u0018m\r?{W";
        objectArray[32] = "XS\u001b\n0yS\\\nEMlAF\b\u0006";
        objectArray[33] = Long.TYPE;
        IKeyUtil2.listOfString_2[33] = "java/lang/Long";
        objectArray[34] = "5C:\b.))Y8T4=9ZsE05?_)\b51*]s\u0219";
        objectArray[35] = "~6\u0010J\u00124b,\u0012\u0016\b r/Y\u0007\u000f3tj\u0012\u0012\u0005/ej\u0003\u001d\u0010$?\u0001\u0001\u0001\u000e5R%\u0019\u0007\u0005-}%\u0015\b\u0005";
        objectArray[36] = "A\tzN_s\u001cT#wFt\\mx\u0010@}Lmu\r\\pDWj\u001a= \u001dZg\fF&\u0019M!w\\&B\u000fz\u001d\u0001{\u001b6";
        objectArray[37] = "v\u0006u>n50\fn*\u0010\u0514OPh<b;,\u0006<>w";
        objectArray[38] = "e^&\u0005)GnJ}\u0004M\u0017zxvH\u0001\u0011~]\u001b\u0000p\u001a~@`\u0006t\r8;";
        objectArray[39] = "8\u001e(g\u001c\u001clQ`k{\u0019n\f\u0003\u007f\u0011+o\u001c$c\u001d\u001fy`4yF\u000fb\u001d&r\u001d\u001e\u0002\\4m\u0006As\u0010by\u0000p";
        objectArray[40] = "\u0002 @L =CoR\u001bJ/Rcv\u001a6<^yB\fJ}\\m\u001c\u000bp9N.Iw";
        objectArray[41] = "UX\u001a3\u0001A\u0013R\u0001'\u007f\u0144l\n\u0013`\u0006\u001e\u0001XRf\u0019";
        objectArray[42] = ":==cs{nruo\u0014xm?\u0013opjmC$9h)`:&=fi\u0000";
        objectArray[43] = "#,\u007fY\t\u007fe&dMwx\u001a\u007f5R\u0018ak<~\t\b\u0011%{l_\u0007`f07Ow";
        objectArray[44] = "?|O}v8gv\u000fi\u0016\u02c6\u0000j\f*i%}x\u0007qxE";
        objectArray[45] = "0oem7_j*v2S\u0005l#e]:\\}my$8Xs-\u0019";
        objectArray[46] = "fDfa\u0005\u0000;N\"m=\u0002m]^vF\u0011]YvvA\u0000\u0000G*~_\u0006cB}'\u0006m";
        objectArray[47] = "_-rh&'\t\"w}D&K91n><P<Jxxf[9-p}6IS .\u007f0\\4(+/\"6:4*>?Ll;/+]";
        objectArray[48] = "eV\u0010G5A~\u0000\u0017AL\u0013`\f\u001a\u0010%\u001fY\u0002\u001a\u0000!y>V\u0012\u00027\u00028R\u0005DL";
        objectArray[49] = "\u0002$E\r+O_.\u0001\u0001\u0013\u0449d'\\\u000fm\u001a\tzVKa";
        objectArray[50] = "XhZ+K,Y \u001a?76O<\u001d8K0IQVmKgWm\f(X83";
        objectArray[51] = "\nE'}9n\u0018J#-Gm\fNyf;z\u001bzua;v\u0007Nc\u001d+l\\^x`9g\u0007O\u0018!+x\u001c\u0010im}l\u001a!";
        objectArray[52] = "\u0000\nCE\u0007HZOP\u001ac\u0014XMy\u0018\u0013\b1\u000f\u0002\u0019\u001c\u000fJ\t\u0006\u000eZt";
        objectArray[53] = "t\bZ'\u001d\u001e)XY2!\u000f~\u0014~4G\u001f~\fQ0Mt*UY\"Z\u000f,QNd!H\u007f\u0007HlP\u0004)\u0013N]";
        objectArray[54] = "\u001d\\X\u000eMPYN\u001b[1\u0003D[qRM\u0016AYED1\u0001\u0019\u0002PCJ\u0000QBD";
        objectArray[55] = "\u000eV#\u0017\u0001lH\\8\u0003\u007f\u019b7[m\u001cF`]\u00060E";
        objectArray[56] = "\u0007~~(r+Qq{=\u0010-\t]>*}+%i=?\u00108\u00108<0jn\u001f=)R";
        objectArray[57] = "\bP/)\u00113^_*<s2\u001cDl/\t(\u0007A\u00179Or\fDp1J\"\u001e.~-K3\u0003T(\"N&a";
        objectArray[58] = "+s3 A\u0017x#1*|\u0005+b\u0013)\u0018\u0017+U))\u0007\u0011Fs2\u007f\u001d\u000e,$5*\u0015j";
        objectArray[59] = "D\u001d`\u0003\u0016%J\u001d-\u001b/g*\u0012.BU)PD!G@KC\u0005h\u0000M1\u0015\nm\u0015/";
        objectArray[60] = "=B-M_\u0016n\u0012/Gb\u0004=S\u0015D\u0007\u0006PF-\u0015\u0018\t*\u0010\"\u0010\rk";
        objectArray[61] = "\t<\u0000!hq^;\ff\f\u0007\"\u0016*\u001cPL\t<\u0000!hq^;\ff";
        objectArray[62] = "\u0012m!_{\u0003M&s^JD\u0014{7\u0003\rT}\u007f1\u00012Z\u001fr3\u0010):\u0012m!_{\u0003M&s^J";
        objectArray[63] = "SZN+g*\u0000\nL!Z)WSM&Z>\u0001K\u000e+#<\u0005EN";
        objectArray[64] = "=og+\u0004`<-#*4f%l$ Rq\u0004w; ql<r?64khw<&Wn?.eM";
        objectArray[65] = "y\u0003\u000b\u001e-X?\t\u0010\nS\u04b3@\u000e\u001a\u001b)P\"SD\f.";
        objectArray[66] = "'X\u0000tA\u001b<\u000e\u0007r8],\u0001\u0013#\u007fME\\S\"GX>ZW5\u0001#'X\u0000tA\u001b<\u000e\u0007r8";
        objectArray[67] = "5O\r@g\u0016sE\u0016T\u0019\u056b\fGFY(\u0006c]\rS{x";
        objectArray[68] = "\u0004!@\u0006;\u0012\n9XL\u000b\u000ef:F\u0004q@\u001clI\u0001d\"\u000f-\u0000FiXY\"\u0005S\u000b";
        objectArray[69] = "Ao8\u0016\u0001\u001f_0t\u001d?'dP\u00142y-o\u000b+\u001fO\u000b\u001cr5@\u0003\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "v-dxQ\n)f6y`]}8f5>Z}\"bI\u0000Hv'o+\rJg<\u000f";
    }

    private static Class calcClass_542(long l, long l2) {
        Class<?> clazz = null;
        int n = IKeyUtil2.calcInt_728(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IKeyUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1626(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1627(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1628(long l, long l2) {
        int n = IKeyUtil2.calcInt_728(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IKeyUtil2.calcClass_542(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IKeyUtil2.calcClass_542(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IKeyUtil2.calcField_1626(clazz3, string2, clazz2)) != null) {
                    IKeyUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IKeyUtil2.calcField_1627(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IKeyUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IKeyUtil2.calcClass_542(1037634029649211L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1626(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1627(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1628(long l, long l2) {
        int n = IKeyUtil2.calcInt_728(l, l2);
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
                clazz3 = IKeyUtil2.calcClass_542(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IKeyUtil2.calcClass_542(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IKeyUtil2.calcMethod_1626(clazz, string, clazz2, n2, classArray2)) != null) {
                        IKeyUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IKeyUtil2.calcClass_542(1037634029649211L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IKeyUtil2.calcMethod_1627(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IKeyUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IKeyUtil2.calcClass_542(1037634029649211L, 0L);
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

    private static MethodHandle calcMethodHandle_542(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == '\u00e6' || c == '\u00c9' || c == '\u00f6') {
                field = IKeyUtil2.calcField_1628(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IKeyUtil2.calcMethod_1628(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_724(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IKeyUtil2.calcMethodHandle_542(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_815(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ Settings plainSite_1232(long l, long l2) {
        CallSite callSite = siteCS_1232;
        if (callSite == null) {
            callSite = siteCS_1232 = IKeyUtil2.calcCallSite_815(MethodHandles.lookup(), "Z", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/Settings;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IKeyUtil2.class, "calcObject_723", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IKeyUtil2.class, "calcObject_724", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

