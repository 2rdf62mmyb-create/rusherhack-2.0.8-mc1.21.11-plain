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

public final class ChamsMode
extends Enum<ChamsMode> {
    private static final /* synthetic */ ChamsMode[] CONST_2637;
    public static final /* enum */ ChamsMode CUSTOM;
    public static final /* enum */ ChamsMode STATIC;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static ChamsMode valueOf(String string) {
        long l = longValue ^ 0x49B83AD24010L;
        return Enum.valueOf(ChamsMode.class, string);
    }

    private ChamsMode() {
        int n2 = n;
        ChamsMode chamsMode = this;
    }

    private static /* synthetic */ ChamsMode[] getChamsModeArray() {
        long l = longValue ^ 0x2586817CA2C4L;
        ChamsMode[] chamsModeArray = new ChamsMode[2];
        chamsModeArray[3 >> 2] = STATIC;
        chamsModeArray[4 ^ 5] = CUSTOM;
        return chamsModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(1083864858241065235L, 7609644139587420033L, MethodHandles.lookup().lookupClass()).calcLong_10(40603840637640L);
        long l = longValue ^ 0x5ECF56D6C478L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        ChamsMode.doVoid_721();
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
        String string = "m\u0004y\u00d6\u00ca\u00ee.\u00c6\bz\u009e\u00cet\u0002\u0083\u009d\u00dc";
        int n2 = "m\u0004y\u00d6\u00ca\u00ee.\u00c6\bz\u009e\u00cet\u0002\u0083\u009d\u00dc".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ChamsMode.calcString_656(byArray3).intern();
            if ((n4 += n3) >= n2) {
                STATIC = new ChamsMode();
                CUSTOM = new ChamsMode();
                CONST_2637 = ChamsMode.getChamsModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static ChamsMode[] values() {
        long l = longValue ^ 0x4CA93B087EB1L;
        return (ChamsMode[])CONST_2637.clone();
    }

    private static String calcString_656(byte[] byArray) {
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

    private static int calcInt_868(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 9;
            case 2 -> 5;
            case 3 -> 31;
            case 4 -> 18;
            case 5 -> 1;
            case 6 -> 12;
            case 7 -> 14;
            case 8 -> 17;
            case 9 -> 43;
            case 10 -> 35;
            case 11 -> 32;
            case 12 -> 42;
            case 13 -> 27;
            case 14 -> 20;
            case 15 -> 37;
            case 16 -> 10;
            case 17 -> 58;
            case 18 -> 34;
            case 19 -> 15;
            case 20 -> 13;
            case 21 -> 21;
            case 22 -> 3;
            case 23 -> 44;
            case 24 -> 29;
            case 25 -> 54;
            case 26 -> 62;
            case 27 -> 51;
            case 28 -> 38;
            case 29 -> 61;
            case 30 -> 55;
            case 31 -> 30;
            case 32 -> 60;
            case 33 -> 6;
            case 34 -> 22;
            case 35 -> 11;
            case 36 -> 57;
            case 37 -> 4;
            case 38 -> 49;
            case 39 -> 39;
            case 40 -> 45;
            case 41 -> 19;
            case 42 -> 63;
            case 43 -> 47;
            case 44 -> 0;
            case 45 -> 53;
            case 46 -> 7;
            case 47 -> 24;
            case 48 -> 8;
            case 49 -> 25;
            case 50 -> 48;
            case 51 -> 33;
            case 52 -> 59;
            case 53 -> 41;
            case 54 -> 52;
            case 55 -> 28;
            case 56 -> 50;
            case 57 -> 2;
            case 58 -> 46;
            case 59 -> 36;
            case 60 -> 26;
            case 61 -> 16;
            case 62 -> 40;
            default -> 56;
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
        ChamsMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_721() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "*O-;\"D6U/g8P&Vdv<X S>;9\\5Qdg5_!X8;\u0149";
        objectArray[1] = "C+Gq\u0012\u0013H$V>o\u000b[#_w";
        objectArray[2] = "}@?S\u000e\u0014aZ=\u000f\u0014\u0000qYv\u001e\u0010\bw\\,S\u0015\fb^v\u02dc";
        objectArray[3] = "\u0010ta`KG9M}zI\u001b#Ymy\u0002\n'Qk|XG\"U~~\u0002\u02c8p";
        objectArray[4] = "w%\u0019ysWk?\u001b%iC{<P4mK}9\ny`Rqy\u000b>/Uq9\u001a8v\fO>\u00103nU[8\u0010#dLl\u001f\u001f9eN}%<6rG";
        objectArray[5] = "\u0004\u001av^6j-#jD4677zG\u007f'3?|B%j6;i@\u007f\u02e5d";
        objectArray[6] = "|t\u0001d\u001e\"w{\u0010+u cx";
        objectArray[7] = "\b0\u0010]@t\u0003?\u0001\u0012-t\u0003\"\u0015";
        objectArray[8] = "MyWB0\u001cFvF\rQ\u0012M}BW";
        objectArray[9] = "Q-_} '\u00145\u001fjB\u0440hl\u0004j{)\u001a(Ra&";
        objectArray[10] = "O\u0005)\u00031SBX9e\u04abo\u001a\\'\u0004%WX\u0002eZNV\u001b\u001b9\u000ev\u0014EYge";
        objectArray[11] = "yZ6.3\u001c<Bv9Q\u0482@\u001bm9h\u00122_;25r";
        objectArray[12] = "DYU\b\u001c)\u0001A\u0015\u001f~\u001c!j575GDYU\b\u001c)\u0001A\u0015\u001f";
        objectArray[13] = "\u0006}o;\u0005IEq5`?\u0006Syx0x\u0016: 9m\u0000G\u0000sl>Dx\u0003%z<T@A{8b?DZwcg\u000e\u0007V-8]";
        objectArray[14] = "P\u0017D;-*\u0015\u000f\u0004,O\u000f46$\u0002\nDP\u0017D;-*\u0015\u000f\u0004,";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "w#Q-\fw(~Syn0L*R?\u000fwth\f}Q\u001cu+\u0015!\u0005$7uW\u007fn";
    }

    private static Class calcClass_638(long l, long l2) {
        Class<?> clazz = null;
        int n = ChamsMode.calcInt_868(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ChamsMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1914(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1915(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1916(long l, long l2) {
        int n = ChamsMode.calcInt_868(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ChamsMode.calcClass_638(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ChamsMode.calcClass_638(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ChamsMode.calcField_1914(clazz3, string2, clazz2)) != null) {
                    ChamsMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ChamsMode.calcField_1915(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ChamsMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ChamsMode.calcClass_638(626561752357124L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1914(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1915(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1916(long l, long l2) {
        int n = ChamsMode.calcInt_868(l, l2);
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
                clazz3 = ChamsMode.calcClass_638(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ChamsMode.calcClass_638(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ChamsMode.calcMethod_1914(clazz, string, clazz2, n2, classArray2)) != null) {
                        ChamsMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ChamsMode.calcClass_638(626561752357124L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ChamsMode.calcMethod_1915(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ChamsMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ChamsMode.calcClass_638(626561752357124L, 0L);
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

    private static MethodHandle calcMethodHandle_638(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c8' || c == 'e' || c == '\u00cd' || c == 'L') {
                field = ChamsMode.calcField_1916(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ChamsMode.calcMethod_1916(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'V' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_866(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ChamsMode.calcMethodHandle_638(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_980(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChamsMode.class, "calcObject_866", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

