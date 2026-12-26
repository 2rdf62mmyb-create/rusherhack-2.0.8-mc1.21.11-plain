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

public final class Mode35
extends Enum<Mode35> {
    public static final /* enum */ Mode35 NORMAL;
    public static final /* enum */ Mode35 REPEL;
    public static final /* enum */ Mode35 BUBBLE;
    public static final /* enum */ Mode35 GRAB;
    private static final /* synthetic */ Mode35[] CONST_3114;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode35 valueOf(String string) {
        long l = longValue ^ 0x130DC0DDB917L;
        return Enum.valueOf(Mode35.class, string);
    }

    private static /* synthetic */ Mode35[] getMode35Array() {
        long l = longValue ^ 0x196217A15F19L;
        Mode35[] mode35Array = new Mode35[4];
        mode35Array[3 & 4] = NORMAL;
        mode35Array[4 ^ 5] = REPEL;
        mode35Array[2] = GRAB;
        mode35Array[3] = BUBBLE;
        return mode35Array;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Mode35.longValue = VectorUtil.calcUtil3_2(-2121294053806366208L, -2863923840876317219L, MethodHandles.lookup().lookupClass()).calcLong_10(128566290006828L);
                var9 = Mode35.longValue ^ 12941921399748L;
                Mode35.listOfObject = new Object[18];
                Mode35.listOfString = new String[18];
                Mode35.doVoid_859();
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "E\u00b7\u0007o\u0007\u0091\u001b\u00c2\b\u00c3\u000en\u00b0\u00e7\u008e\u00b5\u00a9";
                var7_6 = "E\u00b7\u0007o\u0007\u0091\u001b\u00c2\b\u00c3\u000en\u00b0\u00e7\u008e\u00b5\u00a9".length();
                var4_7 = 8;
                var3_8 = -1;
lbl22:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = Mode35.calcString_841(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00ba\u000b\u009c\\\u00c5!\u00f51\b\u0005\u00dav+Xz\u00b4z";
                    var7_6 = "\u00ba\u000b\u009c\\\u00c5!\u00f51\b\u0005\u00dav+Xz\u00b4z".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl36:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = Mode35.calcString_841(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        Mode35.NORMAL = new Mode35();
        Mode35.REPEL = new Mode35();
        Mode35.GRAB = new Mode35();
        Mode35.BUBBLE = new Mode35();
        Mode35.CONST_3114 = Mode35.getMode35Array();
    }

    public static Mode35[] values() {
        long l = longValue ^ 0x4C5365578568L;
        return (Mode35[])CONST_3114.clone();
    }

    private Mode35() {
        int n2 = n;
        Mode35 mode35 = this;
    }

    private static String calcString_841(byte[] byArray) {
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

    private static int calcInt_1051(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 34;
            case 2 -> 31;
            case 3 -> 26;
            case 4 -> 54;
            case 5 -> 38;
            case 6 -> 50;
            case 7 -> 7;
            case 8 -> 23;
            case 9 -> 1;
            case 10 -> 30;
            case 11 -> 35;
            case 12 -> 11;
            case 13 -> 17;
            case 14 -> 29;
            case 15 -> 33;
            case 16 -> 41;
            case 17 -> 45;
            case 18 -> 21;
            case 19 -> 61;
            case 20 -> 20;
            case 21 -> 32;
            case 22 -> 15;
            case 23 -> 2;
            case 24 -> 22;
            case 25 -> 18;
            case 26 -> 5;
            case 27 -> 10;
            case 28 -> 43;
            case 29 -> 52;
            case 30 -> 58;
            case 31 -> 51;
            case 32 -> 46;
            case 33 -> 16;
            case 34 -> 0;
            case 35 -> 37;
            case 36 -> 42;
            case 37 -> 13;
            case 38 -> 12;
            case 39 -> 39;
            case 40 -> 47;
            case 41 -> 48;
            case 42 -> 59;
            case 43 -> 40;
            case 44 -> 14;
            case 45 -> 36;
            case 46 -> 57;
            case 47 -> 44;
            case 48 -> 62;
            case 49 -> 55;
            case 50 -> 9;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 56;
            case 54 -> 24;
            case 55 -> 25;
            case 56 -> 63;
            case 57 -> 4;
            case 58 -> 3;
            case 59 -> 60;
            case 60 -> 53;
            case 61 -> 49;
            case 62 -> 6;
            default -> 8;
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
        Mode35.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_859() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "gP\u001elS'{J\u001c0I3kIW!M;mL\rl@\"a\f\f+\u000f%aL\u001d-V|_K\u0017&N%^K\u001c5i3fF\u0015'S\u0010iQ\u001c";
        objectArray[1] = "\u0010,dXk]\u001b#u\u0017\u0016E\b$|^";
        objectArray[2] = "\u0010@I/8K\fZKs\"_\u001cY\u0000b%L\u001a\u001c[u#R\f\u001cxd8M\u0016]@";
        objectArray[3] = "On\u0003s~9St\u0001/d-CwJ>`%Er\u0010se!PpJ\u047c";
        objectArray[4] = "K2\u0011*Jyb\u000b\r0H%x\u001f\u001d3\u00034|\u0017\u001b6Yyy\u0013\u000e4\u0003\u0476+";
        objectArray[5] = "\u001el;VC\r7U'LAQ-A7O\n@)I1JP\r,M$H\n\u0402~";
        objectArray[6] = "B*\u0012)\u00108I%\u0003f{:]&";
        objectArray[7] = "bG\u0018_F\niH\t\u0010+\niU\u001d";
        objectArray[8] = "$m\u0015DC\f/b\u0004\u000b\"\u0002$i\u0000Q";
        objectArray[9] = "vo\u001b)\u000e\u00113#E8r\u03c4LnH}\u0011\u0013!<I)\u001e";
        objectArray[10] = "\\w\n?\u0018\u0003\u0019;T.d.;\u0000/\u0014)d\\w\n?\u0018\u0003\u0019;T.";
        objectArray[11] = "F\u0000l\u00140\\\u0011\t4BB\u001e\u0013\nw\u001f\u0005\u000ezS1L9\u0018\u0010\u0011wB?`C^6Ix^\u0010Qd\u001dB\\\u0014\bl\u0000~\u000b\u001dP:r";
        objectArray[12] = "@TD\u0000\u001e6\u0005\u0018\u001a\u0011b\u001e  aoXl\u0015\u0006W\b\u001d K\u0017";
        objectArray[13] = "\f!T\u0010\u0005{Im\n\u0001yF{Dv;y&\u000bsT\u0003\u001ecG-E";
        objectArray[14] = "_vs?\u001ca\u0004j(M\u0000\r\u00009vv\u00163S6$\",4\t5qw\u0012g\u0006g%M";
        objectArray[15] = "f\u0017AZB\u001a$JE\u0001(Q_J\f_\u0013Ga\u0019\u0003\rG}fC\u0000X\u0012C5LR\f(";
        objectArray[16] = "o/-\\iC*csM\u0015\u02c8U.~\bvA8|\u007f\\y$";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u001f\u001awF|\tZV)W\u0000(b}]`Dn\u001f\u001awF|\tZV)W";
    }

    private static Class calcClass_763(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode35.calcInt_1051(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode35.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2289(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2290(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2291(long l, long l2) {
        int n = Mode35.calcInt_1051(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode35.calcClass_763(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode35.calcClass_763(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode35.calcField_2289(clazz3, string2, clazz2)) != null) {
                    Mode35.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode35.calcField_2290(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode35.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode35.calcClass_763(588939357505926L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2289(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2290(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2291(long l, long l2) {
        int n = Mode35.calcInt_1051(l, l2);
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
                clazz3 = Mode35.calcClass_763(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode35.calcClass_763(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode35.calcMethod_2289(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode35.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode35.calcClass_763(588939357505926L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode35.calcMethod_2290(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode35.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode35.calcClass_763(588939357505926L, 0L);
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

    private static MethodHandle calcMethodHandle_763(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == '\u00c6' || c == '\u00dc' || c == 'I') {
                field = Mode35.calcField_2291(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode35.calcMethod_2291(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1061(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode35.calcMethodHandle_763(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1206(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode35.class, "calcObject_1061", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

