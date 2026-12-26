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

public final class AutoTrapMode3
extends Enum<AutoTrapMode3> {
    private static final /* synthetic */ AutoTrapMode3[] CONST_3624;
    public static final /* enum */ AutoTrapMode3 EXPOSED;
    public static final /* enum */ AutoTrapMode3 NORMAL;
    public static final /* enum */ AutoTrapMode3 MINIMAL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static AutoTrapMode3[] values() {
        long l = longValue ^ 0x5D8AC94CF3E0L;
        return (AutoTrapMode3[])CONST_3624.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-9223129118916740544L, -8953883290993873982L, MethodHandles.lookup().lookupClass()).calcLong_10(8374012904160L);
        long l = longValue ^ 0x59F41E472EE2L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        AutoTrapMode3.doVoid_988();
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
        String string = "\u0015\u009a*\u00e8u(\u0096\u0088\b^\u008f\u0007o(\u009aE\u001a\u0010Y\u00b4K-m.x\u008f\u00a9\u0085\u0007^\u00ba\u000f\u00d5\u000e";
        int n2 = "\u0015\u009a*\u00e8u(\u0096\u0088\b^\u008f\u0007o(\u009aE\u001a\u0010Y\u00b4K-m.x\u008f\u00a9\u0085\u0007^\u00ba\u000f\u00d5\u000e".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = AutoTrapMode3.calcString_1002(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new AutoTrapMode3();
                MINIMAL = new AutoTrapMode3();
                EXPOSED = new AutoTrapMode3();
                CONST_3624 = AutoTrapMode3.getAutoTrapMode3Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static AutoTrapMode3 valueOf(String string) {
        long l = longValue ^ 0x4D759D8A097CL;
        return Enum.valueOf(AutoTrapMode3.class, string);
    }

    private AutoTrapMode3() {
        int n2 = n;
        AutoTrapMode3 autoTrapMode3 = this;
    }

    private static /* synthetic */ AutoTrapMode3[] getAutoTrapMode3Array() {
        long l = longValue ^ 0x7B4D92628B71L;
        AutoTrapMode3[] autoTrapMode3Array = new AutoTrapMode3[3];
        autoTrapMode3Array[3 ^ 3] = NORMAL;
        autoTrapMode3Array[2 ^ 3] = MINIMAL;
        autoTrapMode3Array[2] = EXPOSED;
        return autoTrapMode3Array;
    }

    private static String calcString_1002(byte[] byArray) {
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

    private static int calcInt_1229(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 1;
            case 2 -> 35;
            case 3 -> 24;
            case 4 -> 44;
            case 5 -> 61;
            case 6 -> 15;
            case 7 -> 49;
            case 8 -> 12;
            case 9 -> 25;
            case 10 -> 31;
            case 11 -> 40;
            case 12 -> 5;
            case 13 -> 47;
            case 14 -> 11;
            case 15 -> 41;
            case 16 -> 17;
            case 17 -> 26;
            case 18 -> 18;
            case 19 -> 37;
            case 20 -> 43;
            case 21 -> 36;
            case 22 -> 52;
            case 23 -> 28;
            case 24 -> 4;
            case 25 -> 55;
            case 26 -> 54;
            case 27 -> 60;
            case 28 -> 22;
            case 29 -> 7;
            case 30 -> 23;
            case 31 -> 8;
            case 32 -> 58;
            case 33 -> 14;
            case 34 -> 16;
            case 35 -> 63;
            case 36 -> 9;
            case 37 -> 62;
            case 38 -> 10;
            case 39 -> 57;
            case 40 -> 0;
            case 41 -> 42;
            case 42 -> 30;
            case 43 -> 3;
            case 44 -> 38;
            case 45 -> 51;
            case 46 -> 19;
            case 47 -> 20;
            case 48 -> 50;
            case 49 -> 45;
            case 50 -> 21;
            case 51 -> 27;
            case 52 -> 48;
            case 53 -> 39;
            case 54 -> 46;
            case 55 -> 6;
            case 56 -> 32;
            case 57 -> 2;
            case 58 -> 59;
            case 59 -> 13;
            case 60 -> 33;
            case 61 -> 34;
            case 62 -> 29;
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
        AutoTrapMode3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_988() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0010AAS7j\f[C\u000f-~\u001cX\b\u001e)v\u001a]RS,r\u000f_\b\u049a";
        objectArray[1] = "f:(OP\u000bO\u00034URWU\u0017$V\u0019FQ\u001f\"SC\u000bT\u001b7Q\u0019\u04c2\u0006";
        objectArray[2] = "\u0003\u0019W4?n* K.=204[-v#4<](,n18H*v\u04a7c";
        objectArray[3] = ".z\u000b1\u0015X2`\tm\u000fL\"cB|\u000bD$f\u00181\u0006](&\u0019vIZ(f\bp\u0010\u0003\u0016a\u0002{\bZ\u0002g\u0002k\u0002C5@\rq\u0003A$z.~\u0014H";
        objectArray[4] = "\u0010@\r\u0012g4\u001bO\u001c]\u001a,\bH\u0015\u0014";
        objectArray[5] = "4HuqU9(Rw-O-8Q<<H>>\u0014g+N (\u0014F6J))";
        objectArray[6] = "odcz\u00115dkr5z7ph";
        objectArray[7] = ",(H\u0000\u0010J''YO}J':M";
        objectArray[8] = "Y\u0010\u001dtc9R\u001f\f;\u00027Y\u0014\ba";
        objectArray[9] = "<gS#\u001a\u0001-;\u0019\u001f;7\u000eA9R:g<gS#\u001a\u0001-;\u0019";
        objectArray[10] = "3_{vMA\u007fEew+\u0001fA}&l\u0011\u000f\u0019\u007fqVC0[{'\u0017\u007f4Nb2I\u0018d_}5+Cu^=-\u0015\u000fo@<K";
        objectArray[11] = "D\u001a\r;A'UFG\u0007k\u0006t>uC-+OJ\u0000kK:\u0013\u0000";
        objectArray[12] = "jG\u0007.\u007fa{\u001bM\u0012\u02aa\u00079BG#hyiBO,";
        objectArray[13] = "\u0002\u001f\bD\u0016r\u0013CBx\u0401\u0014Q\u001aHI\u0001j\u0001\u001a@Fz";
        objectArray[14] = "11[u7l13_q\u000e%\u000boIvwkl?Xip\t0?@mln`._j\u000e";
        objectArray[15] = "N\u001c3P\u0003 _@yl*\u0007b<G%+FN\u001c3P\u0003 _@y";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "#\u0000}nc!r\u001a20\u001ff\u0018Fd<f(\u007f\u0016u#aJ#\u0016m'}-s\u0007r \u001f";
    }

    private static Class calcClass_886(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoTrapMode3.calcInt_1229(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoTrapMode3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2658(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2659(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2660(long l, long l2) {
        int n = AutoTrapMode3.calcInt_1229(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTrapMode3.calcClass_886(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTrapMode3.calcClass_886(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTrapMode3.calcField_2658(clazz3, string2, clazz2)) != null) {
                    AutoTrapMode3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTrapMode3.calcField_2659(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTrapMode3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTrapMode3.calcClass_886(605146405647214L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2658(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2659(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2660(long l, long l2) {
        int n = AutoTrapMode3.calcInt_1229(l, l2);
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
                clazz3 = AutoTrapMode3.calcClass_886(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTrapMode3.calcClass_886(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTrapMode3.calcMethod_2658(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTrapMode3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTrapMode3.calcClass_886(605146405647214L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTrapMode3.calcMethod_2659(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTrapMode3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTrapMode3.calcClass_886(605146405647214L, 0L);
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

    private static MethodHandle calcMethodHandle_886(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == '\u00f0' || c == '\u00f4' || c == 'a') {
                field = AutoTrapMode3.calcField_2660(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoTrapMode3.calcMethod_2660(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1239(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoTrapMode3.calcMethodHandle_886(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1412(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTrapMode3.class, "calcObject_1239", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

