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

public final class Mode214
extends Enum<Mode214> {
    public static final /* enum */ Mode214 ANGLE;
    public static final /* enum */ Mode214 HEALTH;
    private static final /* synthetic */ Mode214[] listOfMode214;
    public static final /* enum */ Mode214 DISTANCE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Mode214() {
        int n2 = n;
        Mode214 mode214 = this;
    }

    private static /* synthetic */ Mode214[] getMode214Array() {
        long l = longValue ^ 0x36EA40D70800L;
        Mode214[] mode214Array = new Mode214[3];
        mode214Array[3 ^ 3] = ANGLE;
        mode214Array[3 & 5] = DISTANCE;
        mode214Array[2] = HEALTH;
        return mode214Array;
    }

    public static Mode214[] values() {
        long l = longValue ^ 0x619F2AEBD856L;
        return (Mode214[])listOfMode214.clone();
    }

    public static Mode214 valueOf(String string) {
        long l = longValue ^ 0x85901AA96DBL;
        return Enum.valueOf(Mode214.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7755275395941148494L, 3882360921645788723L, MethodHandles.lookup().lookupClass()).calcLong_10(136338837963745L);
        long l = longValue ^ 0x58F1E1B2692AL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode214.doVoid_906();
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
        String string = "<ME\u00d0F\u00b7\u00b2\u00aa\b\u008fmn\u00d7s3\u00a4F\u0010\u00cc\u009e\u0019j\u00e8\r\u00cb\u00fc\u00e04M5\u00e2\u0011\u00e5n";
        int n2 = "<ME\u00d0F\u00b7\u00b2\u00aa\b\u008fmn\u00d7s3\u00a4F\u0010\u00cc\u009e\u0019j\u00e8\r\u00cb\u00fc\u00e04M5\u00e2\u0011\u00e5n".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode214.calcString_897(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ANGLE = new Mode214();
                DISTANCE = new Mode214();
                HEALTH = new Mode214();
                listOfMode214 = Mode214.getMode214Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_897(byte[] byArray) {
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

    private static int calcInt_1118(long l, long l2) {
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
            case 1 -> 55;
            case 2 -> 17;
            case 3 -> 43;
            case 4 -> 42;
            case 5 -> 39;
            case 6 -> 23;
            case 7 -> 52;
            case 8 -> 15;
            case 9 -> 27;
            case 10 -> 10;
            case 11 -> 29;
            case 12 -> 47;
            case 13 -> 38;
            case 14 -> 34;
            case 15 -> 5;
            case 16 -> 35;
            case 17 -> 60;
            case 18 -> 12;
            case 19 -> 1;
            case 20 -> 33;
            case 21 -> 8;
            case 22 -> 18;
            case 23 -> 25;
            case 24 -> 7;
            case 25 -> 14;
            case 26 -> 6;
            case 27 -> 16;
            case 28 -> 63;
            case 29 -> 41;
            case 30 -> 61;
            case 31 -> 24;
            case 32 -> 28;
            case 33 -> 45;
            case 34 -> 4;
            case 35 -> 22;
            case 36 -> 26;
            case 37 -> 9;
            case 38 -> 59;
            case 39 -> 2;
            case 40 -> 44;
            case 41 -> 0;
            case 42 -> 50;
            case 43 -> 32;
            case 44 -> 13;
            case 45 -> 37;
            case 46 -> 51;
            case 47 -> 40;
            case 48 -> 11;
            case 49 -> 53;
            case 50 -> 57;
            case 51 -> 58;
            case 52 -> 62;
            case 53 -> 31;
            case 54 -> 3;
            case 55 -> 48;
            case 56 -> 46;
            case 57 -> 21;
            case 58 -> 30;
            case 59 -> 54;
            case 60 -> 56;
            case 61 -> 20;
            case 62 -> 49;
            default -> 36;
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
        Mode214.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_906() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "^N\f{\u0013[BT\u000e'\tORWE6\rGTR\u001f{\bCAPE\u040a";
        objectArray[1] = "-s\u00032Ry\u0004J\u001f(P%\u001e^\u000f+\u001b4\u001aV\t.Ay\u001fR\u001c,\u001b\u0408M";
        objectArray[2] = "nG:\u000f\u0003\u001deH+@h\u001fqK";
        objectArray[3] = "<v7|p\"7y&3\u001d\"7d2";
        objectArray[4] = "\"\u0012IKY\t)\u001dX\u0004$\u0011:\u001aQM";
        objectArray[5] = "<0\u0005O\bm\u0015\t\u0019U\n1\u000f\u001d\tVA \u000b\u0015\u000fS\u001bm\u000e\u0011\u001aQA\u041c\\";
        objectArray[6] = "S\bQ6*~O\u0012Sj0j_\u0011\u0018{4bY\u0014B61fL\u0016\u0018\u00d9";
        objectArray[7] = "0R~\u001b\u0018\u0007,H|G\u0002\u0013<K7V\u0006\u001b:Nm\u001b\u000b\u00026\u000el\\D\u00056N}Z\u001d\\\bIwQ\u0005\u0005\u001cOwA\u000f\u001c+hx[\u000e\u001e:R[T\u0019\u0017";
        objectArray[8] = "T\"@E\u001b\u0017_-Q\nz\u0019T&UP";
        objectArray[9] = ", VWpWu4\u000eU\u000f\u04df\u0010~\u000fS7Wk.JU`)+xX\u0001qR{=^V\u000f";
        objectArray[10] = "\u0003M\u001b\u0015\u001fd\u000bU@\u000bo!SN^\u001d(1:\u0010D\t\u001e1XGAA\u0005_\u0001\u0017IH\u0011$QRO\u001fof]\u0012F\u0000TnEIXp";
        objectArray[11] = "\u0001\b\u0006IodD\rLvl\u001f\u0007\u000b\u0002\u001fj V\u0010\u0001\u001a";
        objectArray[12] = "\u001c\r$]/zY\bnb\u001b@z-W$\u001cL!LbXhyZ\tg\u0012";
        objectArray[13] = "\u000bTq4/%NQ;\u000b\u0017\u0013\u007fl\u0017KWcJ\u0012ts,&OX";
        objectArray[14] = "\u0010\u001eWO\f\u007fIQRWb/,TR[Z}W\u0004\u0017]\r\u0003\u0017R\u0005\t\u001cxG\u0017\u0003^b";
        objectArray[15] = "r:BY4\t7?\bf\u01a1rt9F\u000f1M%\"E\nL";
        Object[] objectArray2 = objectArray;
        objectArray[16] = ")w3<@\u0001lry\u0003q<[OD\u0003\u0005\u0006.4qx@\u0003d";
    }

    private static Class calcClass_808(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode214.calcInt_1118(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode214.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2424(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2425(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2426(long l, long l2) {
        int n = Mode214.calcInt_1118(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode214.calcClass_808(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode214.calcClass_808(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode214.calcField_2424(clazz3, string2, clazz2)) != null) {
                    Mode214.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode214.calcField_2425(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode214.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode214.calcClass_808(605615792580630L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2424(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2425(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2426(long l, long l2) {
        int n = Mode214.calcInt_1118(l, l2);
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
                clazz3 = Mode214.calcClass_808(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode214.calcClass_808(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode214.calcMethod_2424(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode214.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode214.calcClass_808(605615792580630L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode214.calcMethod_2425(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode214.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode214.calcClass_808(605615792580630L, 0L);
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

    private static MethodHandle calcMethodHandle_808(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e4' || c == 'w' || c == '\u00d0' || c == 'T') {
                field = Mode214.calcField_2426(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode214.calcMethod_2426(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1123(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode214.calcMethodHandle_808(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1280(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode214.class, "calcObject_1123", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

