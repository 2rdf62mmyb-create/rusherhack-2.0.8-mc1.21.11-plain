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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class SubscriberBaseUtil
extends Module {
    public final BooleanSetting booleanSetting;
    public static SubscriberBaseUtil subscriberBaseUtil;
    public final BooleanSetting booleanSetting_1;
    private float floatValue;
    private float floatValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public SubscriberBaseUtil() {
        long l = longValue ^ 0x298FC0F9518L;
        SubscriberBaseUtil subscriberBaseUtil = this;
        SubscriberBaseUtil subscriberBaseUtil2 = this;
        long cfr_ignored_0 = 0x12E4E6EB57930EAAL ^ l;
        long cfr_ignored_1 = 0x19D6D645035AC300L ^ l;
        super("Rotations", "Control global rotation settings", ModuleCategory.CLIENT);
        SubscriberBaseUtil subscriberBaseUtil3 = this;
        long cfr_ignored_2 = 0x370ED9CDDD3CFDEDL ^ l;
        long cfr_ignored_3 = 0x3C279BF5027E4F5CL ^ l;
        subscriberBaseUtil2.booleanSetting_1 = new BooleanSetting("MoveFix", "Fix rotations on strict servers like 2b2t", (4 ^ 5) != 0);
        SubscriberBaseUtil subscriberBaseUtil4 = this;
        long cfr_ignored_4 = 0x5561A151BA65F1CL ^ l;
        long cfr_ignored_5 = 0x643B7400C3C7471L ^ l;
        subscriberBaseUtil2.booleanSetting = new BooleanSetting("PlaceFix", "Fix block placements while your rotations are being spoofed", 3 >> 2);
        subscriberBaseUtil2.floatValue = -999.0f;
        subscriberBaseUtil.floatValue_1 = -999.0f;
        SubscriberBaseUtil.subscriberBaseUtil = subscriberBaseUtil;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.booleanSetting_1;
        subscriberBaseUtil.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                SubscriberBaseUtil.longValue = VectorUtil.calcUtil3_2(-6164178256293718541L, -8408930117213210135L, MethodHandles.lookup().lookupClass()).calcLong_10(205348241036106L);
                SubscriberBaseUtil.listOfObject = new Object[22];
                SubscriberBaseUtil.listOfString_2 = new String[22];
                SubscriberBaseUtil.doVoid_1070();
                SubscriberBaseUtil.map = new HashMap<K, V>(13);
                var0 = SubscriberBaseUtil.longValue ^ 37387489560851L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "[\u00fd*\u0091 H\u0089\u00a8pN\u001b\u009f\u00db\u00ed\u00c9\u00f3\u008cB\u00c6\u00d3\u00f5s)WuT\u0085Wx\u009f:\u00f8\u00fb\u00cd\u0088/$\u0019\u00bf9]\u00e0()\u00f7\u00a4I\u00e4\u0084\u00bf\u00e1[\u0083\u0084\u00dfN\u00dc/y\u00c1F\u0099\u00a0\u00c7\u0016\u00b9d\u001cbB\u00bc^ \u0099\u00a6s\u00d4\u0000\u009c\u00ffy\u00de\u00d3\u00c4\u007f\u00c6\n\f\u0014\u00a5\u00ad\u001c\u00a5TJ\u00a6\u00f0\u00ea\u00fa*\u00f8}p\u00fb\u001c` \u008e5\u00e9VI\u0088\u00c0>\u00e2\u000f@n\u00c5\t\u00c9\u001d\u00d7\u00b6\u008c\u00c3\u00bc$I\"%\u00f1A\u00848\u0089\u0015\u00b1\u009d\u007f\u00f6=f\f\u00bek\u0019\u0013yy\u0005l\u00b8\u008c\u00f5?\\\u00f0^\u00f2\u00dcc\u0014\u00c3;pP\u0091\u0089\u0095\u00a7E#\u00b6-\u00efo~\u001e\u00c2@\u000e4k\u00a3\u00d8B\u0010\u0018\u001eB\u0016\u009ev\u00b4\f\u0018\u00ec\u00b4`l\u0010\u00bd^\u00a3\u00e6\u00b7\u0019\rq\u0013\u0003\u00fd\u00b8\u00c5\u00fc\u0094;";
                var8_6 = "[\u00fd*\u0091 H\u0089\u00a8pN\u001b\u009f\u00db\u00ed\u00c9\u00f3\u008cB\u00c6\u00d3\u00f5s)WuT\u0085Wx\u009f:\u00f8\u00fb\u00cd\u0088/$\u0019\u00bf9]\u00e0()\u00f7\u00a4I\u00e4\u0084\u00bf\u00e1[\u0083\u0084\u00dfN\u00dc/y\u00c1F\u0099\u00a0\u00c7\u0016\u00b9d\u001cbB\u00bc^ \u0099\u00a6s\u00d4\u0000\u009c\u00ffy\u00de\u00d3\u00c4\u007f\u00c6\n\f\u0014\u00a5\u00ad\u001c\u00a5TJ\u00a6\u00f0\u00ea\u00fa*\u00f8}p\u00fb\u001c` \u008e5\u00e9VI\u0088\u00c0>\u00e2\u000f@n\u00c5\t\u00c9\u001d\u00d7\u00b6\u008c\u00c3\u00bc$I\"%\u00f1A\u00848\u0089\u0015\u00b1\u009d\u007f\u00f6=f\f\u00bek\u0019\u0013yy\u0005l\u00b8\u008c\u00f5?\\\u00f0^\u00f2\u00dcc\u0014\u00c3;pP\u0091\u0089\u0095\u00a7E#\u00b6-\u00efo~\u001e\u00c2@\u000e4k\u00a3\u00d8B\u0010\u0018\u001eB\u0016\u009ev\u00b4\f\u0018\u00ec\u00b4`l\u0010\u00bd^\u00a3\u00e6\u00b7\u0019\rq\u0013\u0003\u00fd\u00b8\u00c5\u00fc\u0094;".length();
                var5_7 = 72;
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
                    var9_3[var7_4++] = SubscriberBaseUtil.calcString_1103(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "3\u008e~\u00f4\u00aa)O\u00c2\u00f0a%\u00c4\u00f3\u0092\u0002{w`1\u00b2\u0084\u0087o\u00de@\u00ba\u0087\u00d8\u00c9\u0019;\u008e>=\u00b8\u0096,\u00dbS+\u0002g\u008f\u0011$\u0001\r\u00ec\b\u00eeX\u0086\u008e\u0092\u00c7\u00a7_\u0005\u001d5(|\u00db\u00f3\u00d5\u0005\u00ad\u00d1\u00b3\u00bep\u00d8/J\u0012# \u009e\u00a0E\u00e3.\u00c4M\u00fe\u00e7~~\u0004";
                    var8_6 = "3\u008e~\u00f4\u00aa)O\u00c2\u00f0a%\u00c4\u00f3\u0092\u0002{w`1\u00b2\u0084\u0087o\u00de@\u00ba\u0087\u00d8\u00c9\u0019;\u008e>=\u00b8\u0096,\u00dbS+\u0002g\u008f\u0011$\u0001\r\u00ec\b\u00eeX\u0086\u008e\u0092\u00c7\u00a7_\u0005\u001d5(|\u00db\u00f3\u00d5\u0005\u00ad\u00d1\u00b3\u00bep\u00d8/J\u0012# \u009e\u00a0E\u00e3.\u00c4M\u00fe\u00e7~~\u0004".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = SubscriberBaseUtil.calcString_1103(var10_9).intern();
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
        SubscriberBaseUtil.listOfString = var9_3;
        SubscriberBaseUtil.listOfString_1 = new String[6];
        SubscriberBaseUtil.listOfString[1] = "\u00a2\u00f4\u00f1j\\\u00b1^-\u0088\u00ed+\u00fc\u00c6\u00d6bn";
        SubscriberBaseUtil.listOfString_2[4] = "java/lang/Boolean";
        SubscriberBaseUtil.listOfString_2[5] = "java/lang/Float";
        SubscriberBaseUtil.listOfString_2[8] = "java/lang/Void";
    }

    private static String calcString_1103(byte[] byArray) {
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

    private static String calcString_1104(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A21;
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
            SubscriberBaseUtil.listOfString_1[n2] = SubscriberBaseUtil.calcString_1103(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1344(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SubscriberBaseUtil.calcString_1104(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1536(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1337(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 62;
            case 2 -> 63;
            case 3 -> 49;
            case 4 -> 2;
            case 5 -> 9;
            case 6 -> 51;
            case 7 -> 47;
            case 8 -> 29;
            case 9 -> 3;
            case 10 -> 12;
            case 11 -> 10;
            case 12 -> 1;
            case 13 -> 13;
            case 14 -> 58;
            case 15 -> 42;
            case 16 -> 26;
            case 17 -> 31;
            case 18 -> 14;
            case 19 -> 25;
            case 20 -> 34;
            case 21 -> 32;
            case 22 -> 20;
            case 23 -> 4;
            case 24 -> 8;
            case 25 -> 39;
            case 26 -> 6;
            case 27 -> 36;
            case 28 -> 17;
            case 29 -> 57;
            case 30 -> 56;
            case 31 -> 37;
            case 32 -> 60;
            case 33 -> 61;
            case 34 -> 40;
            case 35 -> 18;
            case 36 -> 43;
            case 37 -> 33;
            case 38 -> 0;
            case 39 -> 44;
            case 40 -> 28;
            case 41 -> 54;
            case 42 -> 52;
            case 43 -> 7;
            case 44 -> 50;
            case 45 -> 59;
            case 46 -> 11;
            case 47 -> 53;
            case 48 -> 48;
            case 49 -> 27;
            case 50 -> 22;
            case 51 -> 21;
            case 52 -> 38;
            case 53 -> 55;
            case 54 -> 45;
            case 55 -> 19;
            case 56 -> 15;
            case 57 -> 46;
            case 58 -> 24;
            case 59 -> 30;
            case 60 -> 35;
            case 61 -> 16;
            case 62 -> 23;
            default -> 5;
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
        SubscriberBaseUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1070() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")R\u001b\u0017n@5H\u0019KtT%KRZp\\#N\b\u0017}E/\u000e\u001a\\}A3R\u0019\u0017qZ\"U\u0010\\2x)D\tUyv'T\u0019^sG?";
        objectArray[1] = "\u0012\u0015\u001d|my\u000e\u000f\u001f wm\u001e\fT1se\u0018\t\u000e|va\r\u000bT\u0506";
        objectArray[2] = "\u0001L~a\"L\u001dV|=8X\rU7,?K\u000b\u0010j*$M\u0007P~a\u0012V\u0001R|.>j\u000bJm&>^";
        objectArray[3] = "(]\u000e\u0000ze#R\u001fO\u0016f-P\u001d\u0000:";
        objectArray[4] = Boolean.TYPE;
        SubscriberBaseUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = Float.TYPE;
        SubscriberBaseUtil.listOfString_2[5] = "java/lang/Float";
        objectArray[6] = "]\u001b|#\u001cNA\u0001~\u007f\u0006ZQ\u00025n\u0002RW\u0007o#\u000fK[G}h\u000fOG\u001b~#\u0003TV\u001cwh@v]\rna\u000b";
        objectArray[7] = "/g\u001cI^%\u0006^\u0000S\\y\u001cJ\u0010P\u0017h\u001bY\u0016\u0015Jn\u0000_\u001aU^%'N\u0007OPe\u0013\u0010";
        objectArray[8] = Void.TYPE;
        SubscriberBaseUtil.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "&R/^wt:H-\u0002m`*Kf\u0013ih,N<^\u03c1";
        objectArray[10] = "\b+7j-S\u0003$&%PK\u0010#/l";
        objectArray[11] = "e{NiiAyaL5sUib\u0007$tFo'L1~Z~'Z2yGi{@%~\u001aY|K4xFckL5YUyl";
        objectArray[12] = "{c${Dspl54%}{g1n";
        objectArray[13] = ",\\C\u0002j}-T\u0014=SU]kha\u0018!fK\u0011Ot n\u001c";
        objectArray[14] = "8o\",\r\u000ea';z|\u051b\u0001e';F\u00059;c!\u001b";
        objectArray[15] = "R\b\u0015d\u0007RT\u001fGrcM\u0003\rJq\u001fZ\u00149Fv\u001fV\b\rP\n^Z\u001e\tQ0\u0019\n\u0011\b+7\u001aE\n\u0007Gn\rRRb";
        objectArray[16] = "\u0014^i\u001e(HM\u0016pHY\u049d-Vk\n9\u0000@\u0000}Hh";
        objectArray[17] = "\u0010\"O1a\\\u0017:F(\u000b@C/Y7LP*p\u001agq\u0005\u001b/Xch>\u0010\"O1a\\\u0017:F(\u000b";
        objectArray[18] = "4\fkh\u0018\u001d6\u001e+~z\u02ca\n\\8k\u0013E6\u0002h4\u0000&5\t=m\u0019\u001akYb~z";
        objectArray[19] = "\u0019+\u0005;Z\u0018@c\u001cm+\u0203 !\u0000,\u0011\u0013\u0018\u007fD6L";
        objectArray[20] = "!j2;y]s+*}\u001f\u000e\u001e(*lvA\"vz3e\"!}/j|\u001e\u007f-py\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "vi Q\u001c0/!9\u0007m\u03c2OaoD\u00063=8']P";
    }

    private static Class calcClass_957(long l, long l2) {
        Class<?> clazz = null;
        int n = SubscriberBaseUtil.calcInt_1337(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SubscriberBaseUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2871(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2872(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2873(long l, long l2) {
        int n = SubscriberBaseUtil.calcInt_1337(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = SubscriberBaseUtil.calcClass_957(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SubscriberBaseUtil.calcClass_957(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SubscriberBaseUtil.calcField_2871(clazz3, string2, clazz2)) != null) {
                    SubscriberBaseUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SubscriberBaseUtil.calcField_2872(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SubscriberBaseUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SubscriberBaseUtil.calcClass_957(867311660104104L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2871(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2872(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2873(long l, long l2) {
        int n = SubscriberBaseUtil.calcInt_1337(l, l2);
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
                clazz3 = SubscriberBaseUtil.calcClass_957(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SubscriberBaseUtil.calcClass_957(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SubscriberBaseUtil.calcMethod_2871(clazz, string, clazz2, n2, classArray2)) != null) {
                        SubscriberBaseUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SubscriberBaseUtil.calcClass_957(867311660104104L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SubscriberBaseUtil.calcMethod_2872(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SubscriberBaseUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SubscriberBaseUtil.calcClass_957(867311660104104L, 0L);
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

    private static MethodHandle calcMethodHandle_957(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'z' || c == 'm' || c == '\u00ba' || c == '\u00c2') {
                field = SubscriberBaseUtil.calcField_2873(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SubscriberBaseUtil.calcMethod_2873(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1345(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SubscriberBaseUtil.calcMethodHandle_957(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1537(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SubscriberBaseUtil.class, "calcObject_1344", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SubscriberBaseUtil.class, "calcObject_1345", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

