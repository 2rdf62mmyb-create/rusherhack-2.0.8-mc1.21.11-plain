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

public final class Mode33_2
extends Enum<Mode33_2> {
    public static final /* enum */ Mode33_2 SLIDE_RIGHT;
    public static final /* enum */ Mode33_2 SLIDE_UP;
    public static final /* enum */ Mode33_2 OFF;
    private static final /* synthetic */ Mode33_2[] CONST_3288;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode33_2() {
        int n2 = n;
        Mode33_2 mode33_2 = this;
    }

    private static /* synthetic */ Mode33_2[] getMode33_2Array() {
        long l = longValue ^ 0x11F49B2D2550L;
        Mode33_2[] mode33_2Array = new Mode33_2[3];
        mode33_2Array[2 & 5] = OFF;
        mode33_2Array[5 >> 2] = SLIDE_UP;
        mode33_2Array[2] = SLIDE_RIGHT;
        return mode33_2Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2846320121601197540L, 8779954059323937072L, MethodHandles.lookup().lookupClass()).calcLong_10(161911006512803L);
        long l = longValue ^ 0x721CF3A1161BL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode33_2.doVoid_890();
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
        String string = "\u0088g\u00ce\u0085\u00cb\u0011\u001e\u000e=J\u00f3\u00e50\u0093P\u00fd\b\u00c7\u00fb\u0085\u0001{\u008c\u0093\u009b\u0010nA\u00ce}\r\u009c\u0093\u0000\u00dd9\u00a2\u00f1\u00ba\u0098\u0084\u0082";
        int n2 = "\u0088g\u00ce\u0085\u00cb\u0011\u001e\u000e=J\u00f3\u00e50\u0093P\u00fd\b\u00c7\u00fb\u0085\u0001{\u008c\u0093\u009b\u0010nA\u00ce}\r\u009c\u0093\u0000\u00dd9\u00a2\u00f1\u00ba\u0098\u0084\u0082".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode33_2.calcString_879(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Mode33_2();
                SLIDE_UP = new Mode33_2();
                SLIDE_RIGHT = new Mode33_2();
                CONST_3288 = Mode33_2.getMode33_2Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode33_2 valueOf(String string) {
        long l = longValue ^ 0x7FE0B1E690D4L;
        return Enum.valueOf(Mode33_2.class, string);
    }

    public static Mode33_2[] values() {
        long l = longValue ^ 0x64AE34BF4978L;
        return (Mode33_2[])CONST_3288.clone();
    }

    private static String calcString_879(byte[] byArray) {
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

    private static int calcInt_1096(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 26;
            case 2 -> 57;
            case 3 -> 18;
            case 4 -> 2;
            case 5 -> 53;
            case 6 -> 55;
            case 7 -> 6;
            case 8 -> 50;
            case 9 -> 46;
            case 10 -> 11;
            case 11 -> 13;
            case 12 -> 17;
            case 13 -> 62;
            case 14 -> 37;
            case 15 -> 58;
            case 16 -> 0;
            case 17 -> 34;
            case 18 -> 52;
            case 19 -> 35;
            case 20 -> 51;
            case 21 -> 60;
            case 22 -> 19;
            case 23 -> 56;
            case 24 -> 9;
            case 25 -> 4;
            case 26 -> 43;
            case 27 -> 38;
            case 28 -> 15;
            case 29 -> 49;
            case 30 -> 22;
            case 31 -> 44;
            case 32 -> 33;
            case 33 -> 5;
            case 34 -> 10;
            case 35 -> 23;
            case 36 -> 40;
            case 37 -> 30;
            case 38 -> 61;
            case 39 -> 48;
            case 40 -> 32;
            case 41 -> 14;
            case 42 -> 29;
            case 43 -> 28;
            case 44 -> 20;
            case 45 -> 42;
            case 46 -> 63;
            case 47 -> 54;
            case 48 -> 24;
            case 49 -> 16;
            case 50 -> 36;
            case 51 -> 39;
            case 52 -> 45;
            case 53 -> 7;
            case 54 -> 59;
            case 55 -> 3;
            case 56 -> 1;
            case 57 -> 41;
            case 58 -> 8;
            case 59 -> 12;
            case 60 -> 25;
            case 61 -> 27;
            case 62 -> 47;
            default -> 21;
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
        Mode33_2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_890() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "bw\u0011iqw~m\u00135kcnnX$okhk\u0002ibrd+\u00033jn~+?3foXq\u001f+p";
        objectArray[1] = "i5\u0019t\u0016Kb:\b;kSq=\u0001r";
        objectArray[2] = "\u0016{\u0012\u0002J\u0001\na\u0010^P\u0015\u001ab[OT\u001d\u001cg\u0001\u0002Q\u0019\te[\u0465";
        objectArray[3] = "i71nfq@\u000e-td-Z\u001a=w/<^\u0012;ruq[\u0016.p/\u0416\t";
        objectArray[4] = "\u001dYNr\u0010p\u0001CL.\nd\u0011@\u0007?\u000el\u0017E]r\u0003u\u001b\u0005\\5Lr\u001bEM3\u0015+%BG8\rr1DG(\u0007k\u0006cH2\u0006i\u0017Yk=\u0011`";
        objectArray[5] = "\u0000\rLs\u00166\u000b\u0002]<}4\u001f\u0001";
        objectArray[6] = "+6CgSs 9R(>s $F";
        objectArray[7] = "3}%^o\u001a\u001aD9DmF\u0000P)G&W\u0004X/B|\u001a\u0001\\:@&\u047dS";
        objectArray[8] = "%\u001b\u0016J\u0000*.\u0014\u0007\u0005a$%\u001f\u0003_";
        objectArray[9] = "!\"l^{pt=n_K\u015a\u0018cyE:7|\")@'H";
        objectArray[10] = "9\"4\u001cO\u0006l=6\u001d\u007fyN\u0010MT\u0003Gqnu\u0001\u001cEp";
        objectArray[11] = "v\u0016[\u001b&8%\u0006P{i\u00059\u001b\u0018\u0019|f2\u001c\u0005{4f0\u001aY\u0018?a-x";
        objectArray[12] = "\u000fv\u000f\n53\u000f&\u0004\u0000[0]s\u001c\u000e\u001c 4+\u001c\u0003$$HqP\u001bbNEt\u0019\u0001b-Ns\u0004c`/Z~\u000f\u001e`\u007fQta";
        objectArray[13] = "{ShT)V.LjU\u00195\u0006n]hN4\u0003`Qy\u0019W>V`\u0015!\u0002!Ta";
        objectArray[14] = "OI.`$H\u001aV,a\u0014+2t\u001b\\C-.5nmm\u0001F\r;ro\u0000";
        objectArray[15] = "\u001a\bDp@2O\u0017Fqp\u03ca#IQk\u0001uG\b\u0001n\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u000e\u0000\u0014%\u0012-\u000b\u0005Dh-c5\u0018\u0017aOvV\u0013\u0010|->V\u0011\u0016 N5Q\ft";
    }

    private static Class calcClass_792(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode33_2.calcInt_1096(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode33_2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2376(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2377(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2378(long l, long l2) {
        int n = Mode33_2.calcInt_1096(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode33_2.calcClass_792(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode33_2.calcClass_792(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode33_2.calcField_2376(clazz3, string2, clazz2)) != null) {
                    Mode33_2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode33_2.calcField_2377(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode33_2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode33_2.calcClass_792(579480448884824L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2376(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2377(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2378(long l, long l2) {
        int n = Mode33_2.calcInt_1096(l, l2);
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
                clazz3 = Mode33_2.calcClass_792(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode33_2.calcClass_792(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode33_2.calcMethod_2376(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode33_2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode33_2.calcClass_792(579480448884824L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode33_2.calcMethod_2377(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode33_2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode33_2.calcClass_792(579480448884824L, 0L);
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

    private static MethodHandle calcMethodHandle_792(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ed' || c == '$' || c == 'b' || c == 'x') {
                field = Mode33_2.calcField_2378(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode33_2.calcMethod_2378(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1102(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode33_2.calcMethodHandle_792(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1256(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode33_2.class, "calcObject_1102", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

