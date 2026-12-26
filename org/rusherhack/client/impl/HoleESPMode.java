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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class HoleESPMode
extends Enum<HoleESPMode> {
    public static final /* enum */ HoleESPMode TOP;
    public static final /* enum */ HoleESPMode BOTTOM;
    private static final /* synthetic */ HoleESPMode[] CONST_1712;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(713170724150049734L, -1766872819315496648L, MethodHandles.lookup().lookupClass()).calcLong_10(42200721146662L);
        long l = longValue ^ 0x6D9D271143C0L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        HoleESPMode.doVoid_499();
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "V\u00feU\u00fd\u001et\u00d3\u00e3\b\u00ef-\u00e2C2\u0086\u00b5\u00b2";
        int n2 = "V\u00feU\u00fd\u001et\u00d3\u00e3\b\u00ef-\u00e2C2\u0086\u00b5\u00b2".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = HoleESPMode.calcString_369(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BOTTOM = new HoleESPMode();
                TOP = new HoleESPMode();
                CONST_1712 = HoleESPMode.getHoleESPModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ HoleESPMode[] getHoleESPModeArray() {
        long l = longValue ^ 0x2C7E342ED0A0L;
        HoleESPMode[] holeESPModeArray = new HoleESPMode[2];
        holeESPModeArray[3 >> 2] = BOTTOM;
        holeESPModeArray[5 >> 2] = TOP;
        return holeESPModeArray;
    }

    public static HoleESPMode[] values() {
        long l = longValue ^ 0x464B97FB16F6L;
        return (HoleESPMode[])CONST_1712.clone();
    }

    public static HoleESPMode valueOf(String string) {
        long l = longValue ^ 0x7A5109ADBC2DL;
        return Enum.valueOf(HoleESPMode.class, string);
    }

    private HoleESPMode() {
        int n2 = n;
        HoleESPMode holeESPMode = this;
    }

    private static String calcString_369(byte[] byArray) {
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

    private static int calcInt_566(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 31;
            case 2 -> 46;
            case 3 -> 29;
            case 4 -> 39;
            case 5 -> 48;
            case 6 -> 62;
            case 7 -> 19;
            case 8 -> 9;
            case 9 -> 34;
            case 10 -> 63;
            case 11 -> 45;
            case 12 -> 11;
            case 13 -> 4;
            case 14 -> 16;
            case 15 -> 53;
            case 16 -> 1;
            case 17 -> 3;
            case 18 -> 22;
            case 19 -> 10;
            case 20 -> 36;
            case 21 -> 26;
            case 22 -> 24;
            case 23 -> 32;
            case 24 -> 6;
            case 25 -> 44;
            case 26 -> 47;
            case 27 -> 13;
            case 28 -> 40;
            case 29 -> 15;
            case 30 -> 27;
            case 31 -> 61;
            case 32 -> 43;
            case 33 -> 12;
            case 34 -> 18;
            case 35 -> 59;
            case 36 -> 55;
            case 37 -> 50;
            case 38 -> 52;
            case 39 -> 57;
            case 40 -> 2;
            case 41 -> 54;
            case 42 -> 14;
            case 43 -> 0;
            case 44 -> 42;
            case 45 -> 21;
            case 46 -> 33;
            case 47 -> 5;
            case 48 -> 38;
            case 49 -> 20;
            case 50 -> 37;
            case 51 -> 23;
            case 52 -> 58;
            case 53 -> 17;
            case 54 -> 8;
            case 55 -> 41;
            case 56 -> 49;
            case 57 -> 51;
            case 58 -> 30;
            case 59 -> 60;
            case 60 -> 28;
            case 61 -> 7;
            case 62 -> 56;
            default -> 25;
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
        HoleESPMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_499() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "= T\u000e\u001c\u007f!:VR\u0006k19\u001dC\u0002c7<G\u000e\u0007g\">\u001d\u0154";
        objectArray[1] = "fW\u001d^K\u000fOn\u0001DISUz\u0011G\u0002BQr\u0017BX\u000fTv\u0002@\u0002\u0155\u0006";
        objectArray[2] = "wH]F *kR_\u001a:>{Q\u0014\u000b>6}TNF;2hV\u0014\u00a9";
        objectArray[3] = "S=XH/%X2I\u0007R=K5@N";
        objectArray[4] = "4oWd4((uU8.<8v\u001e)*4>sDd'-23E>/1(3_(,88iCd\u0015>)r\\&$<)";
        objectArray[5] = "/\u0002+O\by$\r:\u0000c{0\u000e";
        objectArray[6] = "E\u007fL\u0015-*Np]Z@*NmI";
        objectArray[7] = "X]a\u001f/Iqd}\u0005-\u0015kpm\u0006f\u0004oxk\u0003<Ij|~\u0001f\u01138";
        objectArray[8] = "c\u001d\u000b%\nZh\u0012\u001ajkTc\u0019\u001e0";
        objectArray[9] = "NGv\u0019vy\u0018Y?sWU+uI6\u001d+\u0019Qd\u0018v}\u0007\u0018";
        objectArray[10] = "^Qr\u0011\u00040\u000bZ&\u001bc\u04a9g\u000f0GRa\u0007T D\u001b_]LpO]?\u0006\\s\u0006c";
        objectArray[11] = "\u000fa\u0007L<\u001dR(\fDP\u000f]u\u0003\u0019\u0017\u001f4-A\u0004!\t_m\u001b\u0011)q\u000ehGEn\u0011UxD\fPJDhF\u0018<\u0017\rcNt";
        objectArray[12] = "&HqNV\u0010pV8$a<G&0JE\u0011tMfT\f";
        objectArray[13] = "H\u0013 _;/\u001e\ri5?DL\u0010*Km8\u001a\u001a8\\P";
        objectArray[14] = "B\u001b\u007f$\ny\u0014\u00056N\u023a\u0012F\u0018u0\\n\u0010\u0012g'";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "F2?lN?\u001f>=9u\u007f}9\u007fmDm\u001dbon\rSGz?eK3\u001cj<,u";
    }

    private static Class calcClass_437(long l, long l2) {
        Class<?> clazz = null;
        int n = HoleESPMode.calcInt_566(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HoleESPMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1311(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1312(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1313(long l, long l2) {
        int n = HoleESPMode.calcInt_566(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = HoleESPMode.calcClass_437(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HoleESPMode.calcClass_437(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HoleESPMode.calcField_1311(clazz3, string2, clazz2)) != null) {
                    HoleESPMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HoleESPMode.calcField_1312(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HoleESPMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HoleESPMode.calcClass_437(591793466945908L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1311(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1312(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1313(long l, long l2) {
        int n = HoleESPMode.calcInt_566(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = HoleESPMode.calcClass_437(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HoleESPMode.calcClass_437(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HoleESPMode.calcMethod_1311(clazz, string, clazz2, n2, classArray2)) != null) {
                        HoleESPMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HoleESPMode.calcClass_437(591793466945908L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HoleESPMode.calcMethod_1312(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HoleESPMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HoleESPMode.calcClass_437(591793466945908L, 0L);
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

    private static MethodHandle calcMethodHandle_437(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == 'q' || c == '\u00d6' || c == '\u00a2') {
                field = HoleESPMode.calcField_1313(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HoleESPMode.calcMethod_1313(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_566(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HoleESPMode.calcMethodHandle_437(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_630(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HoleESPMode.class, "calcObject_566", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

