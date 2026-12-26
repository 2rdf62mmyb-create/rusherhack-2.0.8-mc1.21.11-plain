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

public final class Mode8
extends Enum<Mode8> {
    public static final /* enum */ Mode8 BARITONE;
    private static final /* synthetic */ Mode8[] CONST_1138;
    public static final /* enum */ Mode8 NORMAL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode8() {
        int n2 = n;
        Mode8 mode8 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-1412610677599414080L, -775496314195506538L, MethodHandles.lookup().lookupClass()).calcLong_10(227277009096124L);
        long l = longValue ^ 0x324F77D2DB9EL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Mode8.doVoid_389();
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
        String string = "jfQ8\u00d9\u00bf\u0094\u0098\u00105\u001dk\u00ca\u00fa\u00f1w\"?\u00fc\u009b%\u00f1\u001b\u00c9\u00a5";
        int n2 = "jfQ8\u00d9\u00bf\u0094\u0098\u00105\u001dk\u00ca\u00fa\u00f1w\"?\u00fc\u009b%\u00f1\u001b\u00c9\u00a5".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode8.calcString_252(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Mode8();
                BARITONE = new Mode8();
                CONST_1138 = Mode8.getMode8Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Mode8[] getMode8Array() {
        long l = longValue ^ 0x759FCA6D9418L;
        Mode8[] mode8Array = new Mode8[2];
        mode8Array[3 >> 2] = NORMAL;
        mode8Array[3 >> 1] = BARITONE;
        return mode8Array;
    }

    public static Mode8[] values() {
        long l = longValue ^ 0x7B601D336886L;
        return (Mode8[])CONST_1138.clone();
    }

    public static Mode8 valueOf(String string) {
        long l = longValue ^ 0xEAE57ACAD35L;
        return Enum.valueOf(Mode8.class, string);
    }

    private static String calcString_252(byte[] byArray) {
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

    private static int calcInt_413(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 42;
            case 2 -> 39;
            case 3 -> 47;
            case 4 -> 61;
            case 5 -> 4;
            case 6 -> 30;
            case 7 -> 28;
            case 8 -> 34;
            case 9 -> 1;
            case 10 -> 11;
            case 11 -> 41;
            case 12 -> 10;
            case 13 -> 46;
            case 14 -> 49;
            case 15 -> 48;
            case 16 -> 0;
            case 17 -> 31;
            case 18 -> 12;
            case 19 -> 23;
            case 20 -> 32;
            case 21 -> 2;
            case 22 -> 36;
            case 23 -> 9;
            case 24 -> 25;
            case 25 -> 56;
            case 26 -> 26;
            case 27 -> 16;
            case 28 -> 40;
            case 29 -> 53;
            case 30 -> 5;
            case 31 -> 17;
            case 32 -> 3;
            case 33 -> 38;
            case 34 -> 54;
            case 35 -> 58;
            case 36 -> 45;
            case 37 -> 62;
            case 38 -> 50;
            case 39 -> 15;
            case 40 -> 37;
            case 41 -> 19;
            case 42 -> 24;
            case 43 -> 18;
            case 44 -> 8;
            case 45 -> 20;
            case 46 -> 44;
            case 47 -> 29;
            case 48 -> 27;
            case 49 -> 59;
            case 50 -> 51;
            case 51 -> 6;
            case 52 -> 33;
            case 53 -> 7;
            case 54 -> 35;
            case 55 -> 13;
            case 56 -> 57;
            case 57 -> 52;
            case 58 -> 21;
            case 59 -> 60;
            case 60 -> 63;
            case 61 -> 14;
            case 62 -> 55;
            default -> 43;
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
        Mode8.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_389() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000fR;<*\u0006\u0013H9`0\u0012\u0003Krq4\u001a\u0005N(<1\u001e\u0010Lr\u00ff";
        objectArray[1] = "\u001e4I\u0012Xl7\rU\bZ0-\u0019E\u000b\u0011!)\u0011C\u000eKl,\u0015V\f\u0011\u00af~";
        objectArray[2] = "y\u000bmH\u0007fr\u0004|\u0007ldf\u0007";
        objectArray[3] = "Q\bi9l4Z\u0007xv\u00014Z\u001al";
        objectArray[4] = "k@\u0005\u001b\t7`O\u0014Tt/sH\u001d\u001d";
        objectArray[5] = "F\u001a\u0005QB,Z\u0000\u0007\rX8J\u0003L\u001c\\0L\u0006\u0016QQ)@F\u0017\u000bY5ZF\r\u001dZ<J\u001c\u0011Q`5H\u0011\u0007\ry7Y\u001d\u0016";
        objectArray[6] = ";|=9 \f'f?e:\u00187ett>\u00101`.9;\u0014$bte7\u00170k(9\u0573";
        objectArray[7] = "Rc\u0016B\u0018+{Z\nX\u001awaN\u001a[QfeF\u001c^\u000b+`B\t\\Q\u00e82";
        objectArray[8] = "GJyg*ILEh(KGGNlr";
        objectArray[9] = "Teeq\u0006[\u0016{g\u0003-u0@XD!qj?`b\u0015]\r}~`";
        objectArray[10] = "mJ\b&\u001c\u0002)\r\u001c=q\u001d=Q\u0005-6\rT\u000f\u001a-\u0017\u00007GH0@cnD\u0002>\f\u000e9Y\u001a;qZ+E\u001e-\u0010\u001elQ\u0005@";
        objectArray[11] = "\u001a\u0012\u0007Q\u0016\u0012B\u0000KMuP!JKH\u000b\u0001L\u001dVP\u000e|\u001b\u0001@L\b\u0011L\u001cXIu";
        objectArray[12] = "&r`\nhYdlbxOyBSH<\t\u0000|ws\u0019nBbu";
        objectArray[13] = "p\f\u0002G\u0004\u001b,\u0007\u0005Aj\u01c9LZ\u0014Y\u0014X!\r\tA\u0011%v\u0011\u001f]\u0017H!\f\u0007Xj";
        objectArray[14] = "e\u0019P\u0003Th'\u0007Rq\u04bd\u000ff\u001cT\u000b\b74GU\n";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "K\u0011PQ{\u0014\t\u000fR#\u0474sH\u0014TY'K\u001aOUX\u001a";
    }

    private static Class calcClass_346(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode8.calcInt_413(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode8.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1038(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1039(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1040(long l, long l2) {
        int n = Mode8.calcInt_413(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode8.calcClass_346(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode8.calcClass_346(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode8.calcField_1038(clazz3, string2, clazz2)) != null) {
                    Mode8.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode8.calcField_1039(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode8.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode8.calcClass_346(584212349509858L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1038(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1039(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1040(long l, long l2) {
        int n = Mode8.calcInt_413(l, l2);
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
                clazz3 = Mode8.calcClass_346(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode8.calcClass_346(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode8.calcMethod_1038(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode8.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode8.calcClass_346(584212349509858L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode8.calcMethod_1039(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode8.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode8.calcClass_346(584212349509858L, 0L);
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

    private static MethodHandle calcMethodHandle_346(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == 'r' || c == '\u00e7' || c == 'b') {
                field = Mode8.calcField_1040(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode8.calcMethod_1040(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_432(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode8.calcMethodHandle_346(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_462(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode8.class, "calcObject_432", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

