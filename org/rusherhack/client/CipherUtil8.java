/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil8 {
    public static final boolean CONST_4184 = true;
    public static final boolean CONST_4185 = false;
    public static final String CONST_4186;
    private static int[] listOfInt;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static String calcString_1168(String string) {
        long l = longValue ^ 0x44756DC60DECL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ 5;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 5 >> 2;
        int n4 = n2;
        int n5 = 3 << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static void setIntArray_27(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_28() {
        return listOfInt;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7010005421239103333L, -4277927991254094225L, MethodHandles.lookup().lookupClass()).calcLong_10(71723573770199L);
        long l = longValue ^ 0x7AA2D849E11DL;
        listOfObject = new Object[14];
        listOfString = new String[14];
        CipherUtil8.doVoid_1124();
        if (CipherUtil8.getIntArray_28() != null) {
            CipherUtil8.setIntArray_27(new int[5]);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("-\u001av\u001a\u008a\u00ed\u00dd+6s\u00d6\u00ef\u000e$\u0088]".getBytes("ISO-8859-1"));
                CONST_4186 = CipherUtil8.calcString_1169(byArray3).intern();
                CipherUtil8.listOfString[1] = "java/lang/Integer";
                CipherUtil8.listOfString[2] = "java/lang/Character";
                CipherUtil8.listOfString[7] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_539(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1169(byte[] byArray) {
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

    private static int calcInt_1409(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 36;
            case 2 -> 6;
            case 3 -> 19;
            case 4 -> 15;
            case 5 -> 58;
            case 6 -> 1;
            case 7 -> 43;
            case 8 -> 54;
            case 9 -> 14;
            case 10 -> 0;
            case 11 -> 40;
            case 12 -> 25;
            case 13 -> 33;
            case 14 -> 52;
            case 15 -> 28;
            case 16 -> 2;
            case 17 -> 62;
            case 18 -> 56;
            case 19 -> 35;
            case 20 -> 5;
            case 21 -> 32;
            case 22 -> 26;
            case 23 -> 21;
            case 24 -> 12;
            case 25 -> 51;
            case 26 -> 45;
            case 27 -> 31;
            case 28 -> 44;
            case 29 -> 7;
            case 30 -> 4;
            case 31 -> 24;
            case 32 -> 13;
            case 33 -> 18;
            case 34 -> 37;
            case 35 -> 27;
            case 36 -> 8;
            case 37 -> 41;
            case 38 -> 22;
            case 39 -> 29;
            case 40 -> 50;
            case 41 -> 3;
            case 42 -> 16;
            case 43 -> 20;
            case 44 -> 53;
            case 45 -> 49;
            case 46 -> 39;
            case 47 -> 59;
            case 48 -> 48;
            case 49 -> 11;
            case 50 -> 30;
            case 51 -> 46;
            case 52 -> 55;
            case 53 -> 34;
            case 54 -> 23;
            case 55 -> 17;
            case 56 -> 10;
            case 57 -> 47;
            case 58 -> 57;
            case 59 -> 38;
            case 60 -> 63;
            case 61 -> 9;
            case 62 -> 60;
            default -> 61;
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
        CipherUtil8.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1124() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "841[!\u00133; \u0014\\\u000b <)]";
        objectArray[1] = Integer.TYPE;
        CipherUtil8.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        CipherUtil8.listOfString[2] = "java/lang/Character";
        objectArray[3] = "3*yeoR/0{9uF?30(qN96je\u03d9";
        objectArray[4] = "mv=\u0003J\u0014mv*_F\u001bw=*AF\u000epLx\u0018\u0016";
        objectArray[5] = "%1";
        objectArray[6] = "l\u0002";
        objectArray[7] = Void.TYPE;
        CipherUtil8.listOfString[7] = "java/lang/Void";
        objectArray[8] = "\u0004V\u001dXdH\u000fY\f\u0017\u0005F\u0004R\bM";
        objectArray[9] = ")Lf\u0000|%-Bh\u0016\u0012\u0244\u0013Aw\u001ct3nEd\u0015-T";
        objectArray[10] = ".<\u0019\bq\u001f*2\u0017\u001e\u001f\u04e7\u00141\b\u0014y\ti5\u001b\u001d n)0\rM'\u001e(o\u000f\u0016\u001f";
        objectArray[11] = "B$0\u0011g)\u0010a<.u#\u0017aDR\u001ez\u0015pf\u0012ox@\u007f\u007f.'3\u0010acDu \u0018r\r";
        objectArray[12] = "u9hg,G'|dX1@/i)8U\u0014\"m>d$\u0016wb'X";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "{w\u001a\"bX\u007fy\u00144\f@A}K3mB:x\u000bej)z~\u00198gR\u007f>O?\f";
    }

    private static Class calcClass_1008(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil8.calcInt_1409(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil8.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3024(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3025(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3026(long l, long l2) {
        int n = CipherUtil8.calcInt_1409(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil8.calcClass_1008(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil8.calcClass_1008(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil8.calcField_3024(clazz3, string2, clazz2)) != null) {
                    CipherUtil8.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil8.calcField_3025(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil8.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil8.calcClass_1008(586344988197470L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3024(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3025(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3026(long l, long l2) {
        int n = CipherUtil8.calcInt_1409(l, l2);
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
                clazz3 = CipherUtil8.calcClass_1008(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil8.calcClass_1008(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil8.calcMethod_3024(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil8.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil8.calcClass_1008(586344988197470L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil8.calcMethod_3025(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil8.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil8.calcClass_1008(586344988197470L, 0L);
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

    private static MethodHandle calcMethodHandle_1008(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e8' || c == '\u00d4' || c == 'B' || c == '\u00d2') {
                field = CipherUtil8.calcField_3026(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil8.calcMethod_3026(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1420(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil8.calcMethodHandle_1008(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1621(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil8.class, "calcObject_1420", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

