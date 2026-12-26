/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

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

public final class SimpleView$Alignment
extends Enum<SimpleView$Alignment> {
    public static final /* enum */ SimpleView$Alignment LEFT;
    public static final /* enum */ SimpleView$Alignment CENTER;
    private static final /* synthetic */ SimpleView$Alignment[] CONST_292;
    public static final /* enum */ SimpleView$Alignment RIGHT;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static SimpleView$Alignment[] values() {
        long l = longValue ^ 0x2920C5928A8EL;
        return (SimpleView$Alignment[])CONST_292.clone();
    }

    public static SimpleView$Alignment valueOf(String string) {
        long l = longValue ^ 0x570ECE433225L;
        return Enum.valueOf(SimpleView$Alignment.class, string);
    }

    private static /* synthetic */ SimpleView$Alignment[] getSimpleViewAlignmentArray() {
        long l = longValue ^ 0x13DC44791F5L;
        SimpleView$Alignment[] simpleView$AlignmentArray = new SimpleView$Alignment[3];
        simpleView$AlignmentArray[3 ^ 3] = LEFT;
        simpleView$AlignmentArray[5 >> 2] = CENTER;
        simpleView$AlignmentArray[2] = RIGHT;
        return simpleView$AlignmentArray;
    }

    private SimpleView$Alignment() {
        int n2 = n;
        SimpleView$Alignment simpleView$Alignment = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(8227253149817072389L, -2331185701721206150L, MethodHandles.lookup().lookupClass()).calcLong_10(98322477419236L);
        long l = longValue ^ 0xE12FA0CD607L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        SimpleView$Alignment.doVoid_165();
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
        String string = "\u00ad\u0010|u*3\u0092\u00af\b\u00b4\u00d9Y\u0086^\u0092\f\u0087\b\u0090\\\u00e8\u00e8\u00e2\"\u00a1s";
        int n2 = "\u00ad\u0010|u*3\u0092\u00af\b\u00b4\u00d9Y\u0086^\u0092\f\u0087\b\u0090\\\u00e8\u00e8\u00e2\"\u00a1s".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = SimpleView$Alignment.calcString_96(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LEFT = new SimpleView$Alignment();
                CENTER = new SimpleView$Alignment();
                RIGHT = new SimpleView$Alignment();
                CONST_292 = SimpleView$Alignment.getSimpleViewAlignmentArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_96(byte[] byArray) {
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

    private static int calcInt_173(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 11;
            case 2 -> 26;
            case 3 -> 5;
            case 4 -> 16;
            case 5 -> 35;
            case 6 -> 31;
            case 7 -> 34;
            case 8 -> 40;
            case 9 -> 17;
            case 10 -> 53;
            case 11 -> 4;
            case 12 -> 33;
            case 13 -> 41;
            case 14 -> 9;
            case 15 -> 28;
            case 16 -> 58;
            case 17 -> 19;
            case 18 -> 51;
            case 19 -> 48;
            case 20 -> 56;
            case 21 -> 44;
            case 22 -> 60;
            case 23 -> 1;
            case 24 -> 42;
            case 25 -> 54;
            case 26 -> 6;
            case 27 -> 38;
            case 28 -> 20;
            case 29 -> 36;
            case 30 -> 18;
            case 31 -> 0;
            case 32 -> 29;
            case 33 -> 21;
            case 34 -> 50;
            case 35 -> 12;
            case 36 -> 30;
            case 37 -> 24;
            case 38 -> 39;
            case 39 -> 27;
            case 40 -> 22;
            case 41 -> 8;
            case 42 -> 10;
            case 43 -> 59;
            case 44 -> 63;
            case 45 -> 14;
            case 46 -> 13;
            case 47 -> 37;
            case 48 -> 57;
            case 49 -> 3;
            case 50 -> 25;
            case 51 -> 23;
            case 52 -> 15;
            case 53 -> 45;
            case 54 -> 43;
            case 55 -> 7;
            case 56 -> 49;
            case 57 -> 52;
            case 58 -> 61;
            case 59 -> 32;
            case 60 -> 2;
            case 61 -> 62;
            case 62 -> 46;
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
        SimpleView$Alignment.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_165() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "p+/wZ${$>81&o'";
        objectArray[1] = "\u0007\u0018f\";\u007f\f\u0017wmV\u007f\f\nc";
        objectArray[2] = "J_sqUgAPb>(\u007fRWkw";
        objectArray[3] = "\u000b0\n`m3\u0017*\b<w'\u0007)C-s/\u0001,\u0019`~6\rl\u0018'11\r,\t!hh\u0012+\b91\u0015\r/\u001d\"z\u0010\r'\u001aj^*\r%\u0003#z(\u0010";
        objectArray[4] = "9H\u000fR)\u0010\u0010q\u0013H+L\ne\u0003K`]\u000em\u0005N:\u0010\u0003t\t\u000e;WLs\tN*Q\u0015*\u0016I+ILW\tM>R\u0007R\tE9\u001a#h\tG S\u0007j\u0014\u001b";
        objectArray[5] = "\u001b6+\u0016\nf\u0007,)J\u0010r\u0017/b[\u0014z\u0011*8\u0016\u0019c\u001dj9QVd\u001d*(W\u000f=\u0017+\"L\u001dk\u0000j\u000fW\u0016g\u0011<8y\u001bg\u001d+\"";
        objectArray[6] = "O\u000eVUe\"S\u0014T\t\u007f6C\u0017\u001f\u0018{>E\u0012EUv'IRD\u00129 I\u0012U\u0014`yw\u0015_\u001fx v\u0015T\f_6N\u0018]\u001ee\u0015A\u000fT";
        objectArray[7] = "Nt\u001eF\u0016<gM\u0002\\\u0014`}Y\u0012__qyQ\u0014Z\u0005<tH\u0018\u001a\u0004{;O\u0018Z\u0015}b\u0016\u0007]\u0014e;k\u0018Y\u0001~pn\u0018Q\u00066TT\u0018S\u001f\u007fpV\u0005\u000f";
        objectArray[8] = "\t\u0018I_fC\u0002\u0017X\u0010\u0007M\t\u001c\\J";
        objectArray[9] = "%=\u007f\u000fwT}j!\u0003\u0005/R\u0015\u001a2_d%=\u007f\u000fwT}j!\u0003";
        objectArray[10] = "\u001cA^\u0017\u000f}D\u0016\u0000\u001b}\u0522&\u0013\u0018\b\u001b&\u001bJ]\u000e\u0011M";
        objectArray[11] = "+aO|\n\u007fd7N\u0013\u0010|r&\u0012T\u0000\u0015/f\u000e)Qkq&\u000fwn,j)\u0002(\u0015,i4\u001b\u0013S/&4\u001by\u001cy'[";
        objectArray[12] = "y;$\u0014;\f!lz\u0018If\u0002\u001a]8I\u0006-lm\u0016y^z2a";
        objectArray[13] = ":J5\u00197\u00150V:\rXI\u0001\u000f*\u0007%^z\u000f)\u001a<e8J$\bc\u001e8I9\u0011X";
        objectArray[14] = "\bK\u0019\u0006)8H\u0017\u001cTQ{4C\u001eJ,lOC\u001dW5W\r\u0006\u0010Ej,\r\u0005\r\\Q";
        objectArray[15] = "=Q;c%\u001be\u0006eoWoJq^\u0013mE>Op#5\u0012`C";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\nDq.,iR\u0013/\"^\u01970\u00167182\rOr72";
    }

    private static Class calcClass_165(long l, long l2) {
        Class<?> clazz = null;
        int n = SimpleView$Alignment.calcInt_173(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SimpleView$Alignment.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_495(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_496(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_497(long l, long l2) {
        int n = SimpleView$Alignment.calcInt_173(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SimpleView$Alignment.calcClass_165(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SimpleView$Alignment.calcClass_165(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SimpleView$Alignment.calcField_495(clazz3, string2, clazz2)) != null) {
                    SimpleView$Alignment.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SimpleView$Alignment.calcField_496(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SimpleView$Alignment.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SimpleView$Alignment.calcClass_165(598521358694487L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_495(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_496(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_497(long l, long l2) {
        int n = SimpleView$Alignment.calcInt_173(l, l2);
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
                clazz3 = SimpleView$Alignment.calcClass_165(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SimpleView$Alignment.calcClass_165(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SimpleView$Alignment.calcMethod_495(clazz, string, clazz2, n2, classArray2)) != null) {
                        SimpleView$Alignment.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SimpleView$Alignment.calcClass_165(598521358694487L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SimpleView$Alignment.calcMethod_496(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SimpleView$Alignment.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SimpleView$Alignment.calcClass_165(598521358694487L, 0L);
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

    private static MethodHandle calcMethodHandle_165(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == 'm' || c == '\u00c3' || c == '\u00ce') {
                field = SimpleView$Alignment.calcField_497(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SimpleView$Alignment.calcMethod_497(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_198(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SimpleView$Alignment.calcMethodHandle_165(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_203(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SimpleView$Alignment.class, "calcObject_198", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

