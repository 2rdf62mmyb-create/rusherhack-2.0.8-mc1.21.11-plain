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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.ColorUtil;
import org.rusherhack.client.impl.EnumSetting;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.NumberSetting;
import org.rusherhack.client.impl.NumberSettingUtil;
import org.rusherhack.client.impl.StringSettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil
extends ColorUtil {
    private final ColorSetting colorSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(-3078743126104600317L, 5917305173455151620L, MethodHandles.lookup().lookupClass()).calcLong_10(204588269514989L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean isVisible() {
        long l = longValue ^ 0xB75AE848421L;
        boolean bl = VoidUtil3.isEnabled_831();
        boolean bl2 = this.colorSetting.isThemeSync();
        if (!bl) {
            if (!bl2) {
                return (3 & 5) != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x2BE304D283A6L;
        boolean bl = VoidUtil3.isEnabled_831();
        int n2 = n;
        CipherUtil cipherUtil = this;
        int n3 = cipherUtil.calcBool_49(d, d2);
        if (bl) return n3 != 0;
        if (n3 != 0) {
            n3 = n2;
            if (bl) return n3 != 0;
            if (n3 == 0) {
                CipherUtil cipherUtil2 = cipherUtil;
                int n4 = cipherUtil2.colorSetting.isRainbow();
                if (!bl) {
                    n4 = n4 == 0 ? 3 >> 1 : 0;
                }
                cipherUtil2.colorSetting.setRainbow(n4 != 0);
                return 5 >> 2;
            }
        }
        n3 = super.mouseClicked(d, d2, n2) ? 1 : 0;
        return n3 != 0;
    }

    @Override
    public String getString_0() {
        long l = longValue ^ 0x5D2BB97C5F4L;
        long cfr_ignored_0 = 0x7C2B7A94EF40C9E7L ^ l;
        return "Rainbow";
    }

    @Override
    public boolean isEnabled() {
        long l = longValue ^ 0x6CA2CA2AAE32L;
        return this.colorSetting.isRainbow();
    }

    public CipherUtil(PanelBase<?> panelBase, IPanelItemUtil object, ColorSetting object2) {
        long l = longValue ^ 0x62A5BA4CC59DL;
        CipherUtil cipherUtil = object3;
        Object object3 = object2;
        Object object4 = object2 = cipherUtil;
        ((ColorUtil)object4)(panelBase, (IPanelItemUtil)object);
        ((CipherUtil)object4).colorSetting = object3;
        long cfr_ignored_0 = 0x25C17C450D493679L ^ l;
        object = new EnumSetting((CipherUtil)object2, "Override", ColorSetting$RainbowMode.DEFAULT, (ColorSetting)object3);
        long cfr_ignored_1 = 0x16AE81ED7B52A78DL ^ l;
        object3 = new NumberSetting((CipherUtil)object2, "Offset", 3 ^ 3, 5 >> 3, (int)longValue_1, (ColorSetting)object3);
        ((PanelItemBase)object4).addSubItem(new StringSettingUtil2(panelBase, (IPanelItemUtil)object2, (org.rusherhack.core.setting.EnumSetting<?>)object));
        Object object5 = object2;
        ((PanelItemBase)object2).addSubItem(new NumberSettingUtil(panelBase, (IPanelItemUtil)object2, (org.rusherhack.core.setting.NumberSetting<?>)object3));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[29];
        listOfString_2 = new String[29];
        CipherUtil.doVoid_208();
        map = new HashMap(13);
        long l = longValue ^ 0x15688ADD9D77L;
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
        String string = "\u00c2F;\u00bb\u00f5\u00d9\u00d5x>\u009c\u0010\u00b7\u0007\u0087\u00c5{\u0010\u00b1RK\u00bb(h\u009d\u00a2oVd+\u009d\u0090\u00fb\u00c6 \u00e8\u0007/\u00a2\u00f4\u0096\u00b2\rpD\u0092\u00e6Q\u00eb\u00d9u\n\u00bc\u00ef\u0000\u0099V\u00e7\u00b6Z\u0004\u00f8b\u0010\u00a0OR";
        int n2 = "\u00c2F;\u00bb\u00f5\u00d9\u00d5x>\u009c\u0010\u00b7\u0007\u0087\u00c5{\u0010\u00b1RK\u00bb(h\u009d\u00a2oVd+\u009d\u0090\u00fb\u00c6 \u00e8\u0007/\u00a2\u00f4\u0096\u00b2\rpD\u0092\u00e6Q\u00eb\u00d9u\n\u00bc\u00ef\u0000\u0099V\u00e7\u00b6Z\u0004\u00f8b\u0010\u00a0OR".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil.calcString_141(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -1959927424653050105L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                CipherUtil.listOfString_2[1] = "java/lang/Boolean";
                CipherUtil.listOfString_2[8] = "java/lang/Integer";
                CipherUtil.listOfString_2[11] = "java/lang/Void";
                CipherUtil.listOfString_2[15] = "java/lang/Double";
                return;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
    }

    private static IdentifierException calcclass_151_120(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_141(byte[] byArray) {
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

    private static String calcString_142(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4EB8;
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
            CipherUtil.listOfString_1[n2] = CipherUtil.calcString_141(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_254(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil.calcString_142(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_265(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_232(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 39;
            case 2 -> 54;
            case 3 -> 15;
            case 4 -> 8;
            case 5 -> 45;
            case 6 -> 47;
            case 7 -> 46;
            case 8 -> 33;
            case 9 -> 16;
            case 10 -> 55;
            case 11 -> 59;
            case 12 -> 20;
            case 13 -> 6;
            case 14 -> 50;
            case 15 -> 7;
            case 16 -> 51;
            case 17 -> 29;
            case 18 -> 27;
            case 19 -> 52;
            case 20 -> 12;
            case 21 -> 17;
            case 22 -> 4;
            case 23 -> 9;
            case 24 -> 0;
            case 25 -> 61;
            case 26 -> 53;
            case 27 -> 22;
            case 28 -> 60;
            case 29 -> 36;
            case 30 -> 18;
            case 31 -> 48;
            case 32 -> 23;
            case 33 -> 43;
            case 34 -> 28;
            case 35 -> 38;
            case 36 -> 35;
            case 37 -> 19;
            case 38 -> 5;
            case 39 -> 49;
            case 40 -> 57;
            case 41 -> 44;
            case 42 -> 62;
            case 43 -> 34;
            case 44 -> 58;
            case 45 -> 3;
            case 46 -> 25;
            case 47 -> 32;
            case 48 -> 30;
            case 49 -> 40;
            case 50 -> 10;
            case 51 -> 42;
            case 52 -> 11;
            case 53 -> 24;
            case 54 -> 2;
            case 55 -> 13;
            case 56 -> 26;
            case 57 -> 1;
            case 58 -> 63;
            case 59 -> 56;
            case 60 -> 14;
            case 61 -> 41;
            case 62 -> 37;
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
        CipherUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_208() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001cQ~2N1\u0000K|nT%\u0010H7\u007fP-\u0016Mm2U)\u0003O7\u0134";
        objectArray[1] = Boolean.TYPE;
        CipherUtil.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "c} X!A\u007fg\"\u0004;Uodi\u0015?]ia3X:Y|ci'";
        objectArray[3] = "mwY\t#VmwNU/Yw<NK/LpM\u001c\u0012\u007f";
        objectArray[4] = "\n'N`+Q\u0016=L<1E\u0006>\u0007-5M\u0000;]`8T\f{Z+-P\f;N`\u001aK\t:[\u001d<P\u0011<G)";
        objectArray[5] = ".\u0006,=_-2\u001c.aE9\"\u001fepA1$\u001a?=L((Z>z\u0003/(\u001a/|Zv\"\u001b%gH 5Z\b|C,$\f?RN,(\u001b%";
        objectArray[6] = "\u0003 f&b{\b/wi\u001fc\u001b(~ ";
        objectArray[7] = "\fW@$\u0007\u0014\u0007XQk`\u0016\u0012SQ [";
        objectArray[8] = Integer.TYPE;
        CipherUtil.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "\u0019\u0019Dd3t\u0005\u0003F8)`\u0015\u0000\r)-h\u0013\u0005Wd q\u001fEV#oq\u0017\u0005F&oQ\u0017\u0005F&\bu\u0013\u0006a+2d";
        objectArray[10] = "\t\\:\bB\u007f\u0015F8TXk\u0005EsE\\c\u0003@)\bQz\u000f\u0000(O\u001ez\u0007@8J\u001eC6O3C\\C\u0012K0";
        objectArray[11] = Void.TYPE;
        CipherUtil.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "j-kN\u001bov7i\u0012\u0001{f4\"\u0003\u0005s`1xN\bjlq\u007f\u0005\u001dnl1kN*ui0~3\fnq6b\u0007MHd6b\u0002\u0006mH0h\u0005";
        objectArray[13] = "JH\u0003t*\u001aVR\u0001(0\u000eFQJ94\u0006@T\u0010t9\u001fL\u0014\u0011.1\u0003V\u0014\u000b82\nFN\u0017t\u000b\fWU\b6:\u000eW";
        objectArray[14] = "9T\u0000TGH%N\u0002\b]\\5MI\u0019YT3H\u0013T\\P&JI\u0127";
        objectArray[15] = Double.TYPE;
        CipherUtil.listOfString_2[15] = "java/lang/Double";
        objectArray[16] = "5)\u001eW^i>&\u000f\u0018?g5-\u000bB";
        objectArray[17] = "*\\'R0^0Dn0\u011ce;H?W9[pN70";
        objectArray[18] = "l)bU\u0013]).9\u0016oRUk;\u001f\rB'7jU\u001f;oj0M\u0016I3;z_o";
        objectArray[19] = "y\\|Vh{!Qo\u0010\u0010\"9lwCu.\u0019AqE\u00103-Qp\u0016.x+Y\u0017";
        objectArray[20] = "\u001a\u0019cH\u0012IVHcY~]N\u0010gI9M'J&X\f\u001e\u0016\r \u001eG#\u001a\u0019cH\u0012IVHcY~";
        objectArray[21] = "8x\t\u0006\u007fEx4\u0011\u001d\u001dKj$ \u0007wcz%\u001ez\"Ay'\u001a\u0019v\u001a6!{J O;q\u001d\nqRjH";
        objectArray[22] = "00\u0011\"LT=l\u001d-7}M\u0019i\u0016sm\u0000gGz^Jej\u001bvQ";
        objectArray[23] = "\u0002\u0018F\u001dh\u001f\u0006\n\u001bG\u0002\u030ek\u001aKPz\u0010R\nA_?q\u0002\u0013YZcH\u0012\u0019V\u001f\u0002\u0001\u0004\u0012L\u001a<J\u0002\u001a+";
        objectArray[24] = "&`\t2\u001e6cgRqb\u01e5\u001f#\u0007#\u001a('{\n0\\";
        objectArray[25] = "pO\u001f\u0012Ym2XE\u00165#K\b\u0014\u0014\tlrD\u0007G\u0004\u000fw]\u001fJV6;NLG5";
        objectArray[26] = "u\u0018\u0018\tF\u0017-\u0015\u000bO>N5.\u001a\u0010XE)\u000bs\u0001QN)LMJWFN";
        objectArray[27] = "\u0011-DVn\u001aI W\u0010\u0016YG=uGwD@&P.fMK&\u0017\u0010-KCA\u0014B}ZRyLOn\u001c*";
        Object[] objectArray2 = objectArray;
        objectArray[28] = ".*{bw`v$9c\u0018>\u001fw/<$q&;<o)\u0012#\"$b{+o1wo\u0018";
    }

    private static Class calcClass_207(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil.calcInt_232(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_621(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_622(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_623(long l, long l2) {
        int n = CipherUtil.calcInt_232(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil.calcClass_207(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil.calcClass_207(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil.calcField_621(clazz3, string2, clazz2)) != null) {
                    CipherUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil.calcField_622(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil.calcClass_207(1129910864364186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_621(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_622(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_623(long l, long l2) {
        int n = CipherUtil.calcInt_232(l, l2);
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
                clazz3 = CipherUtil.calcClass_207(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil.calcClass_207(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil.calcMethod_621(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil.calcClass_207(1129910864364186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil.calcMethod_622(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil.calcClass_207(1129910864364186L, 0L);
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

    private static MethodHandle calcMethodHandle_207(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == '\u00d5' || c == '\u00dd' || c == '\u00ee') {
                field = CipherUtil.calcField_623(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil.calcMethod_623(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_255(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil.calcMethodHandle_207(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_266(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil.class, "calcObject_254", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil.class, "calcObject_255", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

