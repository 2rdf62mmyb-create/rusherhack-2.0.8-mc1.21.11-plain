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
import org.rusherhack.client.CipherUtil10;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class WatermarkHudElement
extends TextHudElement {
    private final StringSetting stringSetting;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WatermarkHudElement() {
        long l = longValue ^ 0x601BE329EA31L;
        long cfr_ignored_0 = 0x3E7A794649BE283AL ^ l;
        super("Watermark", (3 ^ 3) != 0);
        WatermarkHudElement watermarkHudElement = this;
        long cfr_ignored_1 = 0x1685BDC6F6D17091L ^ l;
        long cfr_ignored_2 = 0x7CF7E0CFCF955FB8L ^ l;
        this.stringSetting = new StringSetting("Text", "rusherhack");
        WatermarkHudElement watermarkHudElement2 = this;
        long cfr_ignored_3 = 0x6DA254AB86CA5F3BL ^ l;
        watermarkHudElement.booleanSetting = new BooleanSetting("Show Git Hash", 3 >> 1).setVisibility(() -> 3 >> 2);
        WatermarkHudElement watermarkHudElement3 = this;
        long cfr_ignored_4 = 0x552AC1D13C8FF8E1L ^ l;
        this.setDescription("RusherHack's watermark");
        watermarkHudElement3.setToggled((2 ^ 3) != 0);
        watermarkHudElement3.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 >> 2] = this.stringSetting;
        watermarkHudElement3.registerSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[5 >> 3] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    @Override
    public String getText() {
        long l = longValue ^ 0x5B99FBA4C074L;
        WatermarkHudElement watermarkHudElement = object;
        Object object = (String)watermarkHudElement.stringSetting.getValue();
        String string = CipherUtil10.CONST_4198;
        object = ((String)object).replace("+", "");
        return (String)object + " cracked by CN_awa [" + string + "]";
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                WatermarkHudElement.longValue = VectorUtil.calcUtil3_2(3620104183998580268L, 7088202000514692519L, MethodHandles.lookup().lookupClass()).calcLong_10(38054139398897L);
                WatermarkHudElement.listOfObject = new Object[32];
                WatermarkHudElement.listOfString_2 = new String[32];
                WatermarkHudElement.doVoid_858();
                WatermarkHudElement.map = new HashMap<K, V>(13);
                var0 = WatermarkHudElement.longValue ^ 78822971426545L;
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
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u0093f@\u00b8\u00a7W\u00f1\u00des\u00e7\u00de\u00eb\u00bd\u008a\u00b2=\u007fH\u00a9\u00c3G\u0085\u00b2\u00ba \u00d9c\u0095\u00a1VWL\u00df\u00ac\u008eV\u0017[\u00d2\u00f5G\u0085\u0091#80C}\u00abD\u00cei|\u00c7\u00c1N&\u0010-F\u00fd-\u00e3\u0094\u00de\u00ced\u00e0+\u0097\u00ab3\u00f77";
                var8_6 = "\u0093f@\u00b8\u00a7W\u00f1\u00des\u00e7\u00de\u00eb\u00bd\u008a\u00b2=\u007fH\u00a9\u00c3G\u0085\u00b2\u00ba \u00d9c\u0095\u00a1VWL\u00df\u00ac\u008eV\u0017[\u00d2\u00f5G\u0085\u0091#80C}\u00abD\u00cei|\u00c7\u00c1N&\u0010-F\u00fd-\u00e3\u0094\u00de\u00ced\u00e0+\u0097\u00ab3\u00f77".length();
                var5_7 = 24;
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
                    var9_3[var7_4++] = WatermarkHudElement.calcString_839(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "!8\u000f\u008c\u00c2\u0083vb\u0084\u00cd^\u00bc\u00d0L\u00e1,Y\u00e4\u008c\u00b7\u00cd+\u00ca\u00f7\u00137\u0087\u0003\u00e6\u0001\u00e4^(\u001c\u00c7\u00b8\u0017.\u00e4\u00b5>\u009a\u00ef\u00db\u0001i\u00be\u00f3\u008b\u00be\u00c4\u00e9\u0016\u00e2\u0088\u00e2\u00fe\u00f8\u00e2\u00b9\u00edS\u0094\u00bcM1\u0085\n\u00b3f\u008b\u00ce\u00f0";
                    var8_6 = "!8\u000f\u008c\u00c2\u0083vb\u0084\u00cd^\u00bc\u00d0L\u00e1,Y\u00e4\u008c\u00b7\u00cd+\u00ca\u00f7\u00137\u0087\u0003\u00e6\u0001\u00e4^(\u001c\u00c7\u00b8\u0017.\u00e4\u00b5>\u009a\u00ef\u00db\u0001i\u00be\u00f3\u008b\u00be\u00c4\u00e9\u0016\u00e2\u0088\u00e2\u00fe\u00f8\u00e2\u00b9\u00edS\u0094\u00bcM1\u0085\n\u00b3f\u008b\u00ce\u00f0".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = WatermarkHudElement.calcString_839(var10_9).intern();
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
        WatermarkHudElement.listOfString = var9_3;
        WatermarkHudElement.listOfString_1 = new String[5];
        WatermarkHudElement.listOfString[3] = "\u00c23\u00a7X\u00df\u00bak$\"\u00aaw0\u00e0\u009f\u009b\u00b5";
        WatermarkHudElement.listOfString_2[1] = "java/lang/Boolean";
        WatermarkHudElement.listOfString_2[2] = "java/lang/Void";
    }

    private static String calcString_839(byte[] byArray) {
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

    private static String calcString_840(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4FCA;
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
            WatermarkHudElement.listOfString_1[n2] = WatermarkHudElement.calcString_839(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1059(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WatermarkHudElement.calcString_840(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1204(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1050(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 22;
            case 2 -> 41;
            case 3 -> 50;
            case 4 -> 17;
            case 5 -> 2;
            case 6 -> 55;
            case 7 -> 62;
            case 8 -> 42;
            case 9 -> 57;
            case 10 -> 58;
            case 11 -> 51;
            case 12 -> 19;
            case 13 -> 52;
            case 14 -> 32;
            case 15 -> 3;
            case 16 -> 39;
            case 17 -> 28;
            case 18 -> 6;
            case 19 -> 45;
            case 20 -> 4;
            case 21 -> 27;
            case 22 -> 33;
            case 23 -> 44;
            case 24 -> 21;
            case 25 -> 36;
            case 26 -> 15;
            case 27 -> 20;
            case 28 -> 25;
            case 29 -> 5;
            case 30 -> 46;
            case 31 -> 40;
            case 32 -> 59;
            case 33 -> 61;
            case 34 -> 38;
            case 35 -> 37;
            case 36 -> 23;
            case 37 -> 13;
            case 38 -> 63;
            case 39 -> 29;
            case 40 -> 60;
            case 41 -> 10;
            case 42 -> 1;
            case 43 -> 12;
            case 44 -> 48;
            case 45 -> 9;
            case 46 -> 53;
            case 47 -> 7;
            case 48 -> 54;
            case 49 -> 14;
            case 50 -> 34;
            case 51 -> 8;
            case 52 -> 16;
            case 53 -> 35;
            case 54 -> 43;
            case 55 -> 49;
            case 56 -> 56;
            case 57 -> 18;
            case 58 -> 47;
            case 59 -> 26;
            case 60 -> 11;
            case 61 -> 30;
            case 62 -> 0;
            default -> 31;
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
        WatermarkHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_858() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012l\u0002)k\u000b\u000ev\u0000uq\u001f\u001euKdu\u0017\u0018p\u0011)x\u000e\u00140\u0003bx\n\bl\u0000)q\u000b\u00190-r};\u0011{\bbw\n";
        objectArray[1] = Boolean.TYPE;
        WatermarkHudElement.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        WatermarkHudElement.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u00190\u0014\u0019Lb\u0012?\u0005V a\u001c=\u0007\u0019\f";
        objectArray[4] = "j\u001d?y\r\u0019v\u0007=%\u0017\rf\u0004v4\u0013\u0005`\u0001,y\u001e\u001clA>2\u001e\u0018p\u001d=y\u0017\u0019aA\u0010\"\u001b)i\n52\u0011\u0018!<66\u000f<j\u00066#";
        objectArray[5] = "\u0017\rOj8\u0016\u001c\u0002^%E\u000e\u000f\u0005Wl";
        objectArray[6] = "B\b\u0000\u001e3\u0000^\u0012\u0002B)\u0014N\u0011IS-\u001cH\u0014\u0013\u001e \u0005DT\u0001U \u0001X\b\u0002\u001e\"\u001a@\u0017\u0006^%[L\b\u0000\u001e\u0003\u0019B\u0019\fb$\u0013H\b\u0002^\"\u0010";
        objectArray[7] = "P\u0011T\u001a\u0011\u000eL\u000bVF\u000b\u001a\\\b\u001dW\u000f\u0012Z\rG\u001a\n\u0016O\u000f\u001d\u042b";
        objectArray[8] = "VI3I}'JS1\u0015g3ZPz\u0004` \\\u0015'\u0002{&PU3I\\&KR:\u0000\\7MO=\th";
        objectArray[9] = "p\u0014>\u000e(Ql\u000e<R2E|\rwC5VzH*E.Pv\b>\u000e\u0018Kp\n<A4wz\u0012-I4C";
        objectArray[10] = "v\u001f\u0011Z\u0006Kh\u0017\u000b\u0015NKr\u001d\u0013RGP2<\bTD[}\u00104NXNp\u0017\u0002I";
        objectArray[11] = "\u0017=\u001b;/}\u000b'\u0019g5i\u001b$Rv2z\u001da\u001ap<|\r=\u0019;\u0014N\u001d.\b`/m; \u0012s4o\r=\u001dw1m";
        objectArray[12] = "\u0015P8^\rw<i$D\u000f+&}4GD:!n2\u0002\u0019<:h>B\rw\u001dy#X\u00037)'";
        objectArray[13] = ">8#Y$\u0010\"\"!\u0005>\u00042!j\u00149\u00174d'\u0018;\b0$ Y7\u00176?)\u00128\u0011\u007f\u00190\u0005?\u000b6\t%\u0007\"\u0010#/";
        objectArray[14] = "T\u0000XJE^H\u001aZ\u0016_JX\u0019\u0011\u0007XY^\\L\u0001C_R\u001cXJdNO\u0006V\nP";
        objectArray[15] = "<>`%}(71qj\u001c&<:u0";
        objectArray[16] = "0(n_\u0015k;'\u007f\u0010xo;;K[Jr?'{[";
        objectArray[17] = "Y\\\u000fd4kEF\r8.\u007fUEF)*wS@\u001cd\u041f";
        objectArray[18] = "\r@.\fy=\u0015\ntY\u0004b\t\r@^`p\tqt\u000e=g\u0001\u001eqFnjd";
        objectArray[19] = "\u0007}\u001a\u0018m^\u0001uC!v\b\u0016YFNb\u0001\u0007i!P0_\f~\u0010E\u007f\u0007j<C\u001f4^\r;\u001cPwe";
        objectArray[20] = "q\u0018\u0007\u0012\u000f\b)PV\u0014>\u0010\"\u0005@\u0014y\u0000K\u0010\u0000CX\u0015z\u0005O\u001b>T2[VHX\fz\nPy";
        objectArray[21] = "p\u0000[-wM%\u0019\u001a3\u0015w\r#0\fXe\u0016{]3)N(\u001d\b*hP";
        objectArray[22] = "1\u000f\u0005;pB7\u0007\\\u0002k\u0014 ;Sy{\u0003=\u000fBcw\u001f\\LO8v\b\"\u0014\\<.ye\u0015\u0000;+\u001ebJOx\u0010";
        objectArray[23] = "z\u001f\nZ \u0011{O\u001eU_RF\u001a\u000b\u00049\u000f8B\u0018\u0000a~}P@X.\u0000%CD\u0000_";
        objectArray[24] = "2\u0005\f\u0005\u00168v\u0014\t\u0007y\u0392\u000fXB\u0017H0a\u001dI\u0019F";
        objectArray[25] = "\u0015]\u001e)hrMN\u001aq\u0019vCT@&ra.FI&h7O^A? \fDAM>\"m\\ITv\u00197_\u0016B>goL\u0012\u001aO";
        objectArray[26] = "Y\u0004;U(\u001c\t\u0003,\u0007P\u0005\n\u001b\u000fV+\u001f\r\u00065V,\u000fgX;G1\u0012\n\u001d/];~Y\u0004;U(\u001c\t\u0003,\u0007P";
        objectArray[27] = "G<tJF2O<iRv*\u001akwP\n=\r_{W\n1\u0011km+F3\u000ez&ONj\u001e4\u0016\u0012\u0014nN?q\u0015K!\r\u0004";
        objectArray[28] = "\u001bFd\tKD\u0014\u0018k\u001dw\u0002*\u001csW\u0011_TD`SI.\u0011V8\u000b\u0006PIE<Sw";
        objectArray[29] = "\u0001\u0003\u0014w1\u0004\u001aD\u001ag\r\u0082kE\u00010k\u0005\u0015\u001d\u001243";
        objectArray[30] = "tMNvV\u001brE\u0017OMMen\u0013&Nx~T\u001336\u001ab\t\u0010-PO{H\u000eO\u000fB'\fN(\b\u001dhOu";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "l1\\q\"t( YsM\u054aQo\u0000{/n3?\u0007l}";
    }

    private static Class calcClass_762(long l, long l2) {
        Class<?> clazz = null;
        int n = WatermarkHudElement.calcInt_1050(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WatermarkHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2286(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2287(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2288(long l, long l2) {
        int n = WatermarkHudElement.calcInt_1050(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WatermarkHudElement.calcClass_762(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WatermarkHudElement.calcClass_762(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WatermarkHudElement.calcField_2286(clazz3, string2, clazz2)) != null) {
                    WatermarkHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WatermarkHudElement.calcField_2287(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WatermarkHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WatermarkHudElement.calcClass_762(1120084299950532L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2286(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2287(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2288(long l, long l2) {
        int n = WatermarkHudElement.calcInt_1050(l, l2);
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
                clazz3 = WatermarkHudElement.calcClass_762(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WatermarkHudElement.calcClass_762(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WatermarkHudElement.calcMethod_2286(clazz, string, clazz2, n2, classArray2)) != null) {
                        WatermarkHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WatermarkHudElement.calcClass_762(1120084299950532L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WatermarkHudElement.calcMethod_2287(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WatermarkHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WatermarkHudElement.calcClass_762(1120084299950532L, 0L);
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

    private static MethodHandle calcMethodHandle_762(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == 'H' || c == 'h' || c == 'p') {
                field = WatermarkHudElement.calcField_2288(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WatermarkHudElement.calcMethod_2288(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1060(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WatermarkHudElement.calcMethodHandle_762(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1205(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WatermarkHudElement.class, "calcObject_1059", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WatermarkHudElement.class, "calcObject_1060", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

