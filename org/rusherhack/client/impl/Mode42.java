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

public final class Mode42
extends Enum<Mode42> {
    public static final /* enum */ Mode42 WHITELIST;
    private static final /* synthetic */ Mode42[] CONST_2983;
    public static final /* enum */ Mode42 ALL;
    public static final /* enum */ Mode42 SELECTIVE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode42[] values() {
        long l = longValue ^ 0x440E8C973843L;
        return (Mode42[])CONST_2983.clone();
    }

    private static /* synthetic */ Mode42[] getMode42Array() {
        long l = longValue ^ 0x39243BEC10C2L;
        Mode42[] mode42Array = new Mode42[3];
        mode42Array[3 >> 2] = WHITELIST;
        mode42Array[2 ^ 3] = SELECTIVE;
        mode42Array[2] = ALL;
        return mode42Array;
    }

    private Mode42() {
        int n2 = n;
        Mode42 mode42 = this;
    }

    public static Mode42 valueOf(String string) {
        long l = longValue ^ 0x740DBEEB7B2CL;
        return Enum.valueOf(Mode42.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-1068355287445073158L, 2719021716371715845L, MethodHandles.lookup().lookupClass()).calcLong_10(247827079455888L);
        long l = longValue ^ 0x52C58A88B387L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode42.doVoid_828();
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
        String string = "L\u009fG\u0007\u009e\u008dO\u00c8c\u0015!\u008e\u0084\u00812\u00b7\u0010\u00bc\u009d&%\u007f\u00dbr\u00c5o \u0085\u001e\u0083;\u00da\u0094\b&\u00ff\u00b04\u00ec?D\u00b4";
        int n2 = "L\u009fG\u0007\u009e\u008dO\u00c8c\u0015!\u008e\u0084\u00812\u00b7\u0010\u00bc\u009d&%\u007f\u00dbr\u00c5o \u0085\u001e\u0083;\u00da\u0094\b&\u00ff\u00b04\u00ec?D\u00b4".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode42.calcString_800(byArray3).intern();
            if ((n4 += n3) >= n2) {
                WHITELIST = new Mode42();
                SELECTIVE = new Mode42();
                ALL = new Mode42();
                CONST_2983 = Mode42.getMode42Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_800(byte[] byArray) {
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

    private static int calcInt_1012(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 48;
            case 2 -> 1;
            case 3 -> 51;
            case 4 -> 56;
            case 5 -> 61;
            case 6 -> 13;
            case 7 -> 34;
            case 8 -> 32;
            case 9 -> 18;
            case 10 -> 41;
            case 11 -> 33;
            case 12 -> 35;
            case 13 -> 45;
            case 14 -> 59;
            case 15 -> 7;
            case 16 -> 0;
            case 17 -> 38;
            case 18 -> 6;
            case 19 -> 31;
            case 20 -> 36;
            case 21 -> 25;
            case 22 -> 5;
            case 23 -> 46;
            case 24 -> 42;
            case 25 -> 21;
            case 26 -> 44;
            case 27 -> 15;
            case 28 -> 14;
            case 29 -> 62;
            case 30 -> 60;
            case 31 -> 22;
            case 32 -> 8;
            case 33 -> 58;
            case 34 -> 52;
            case 35 -> 57;
            case 36 -> 53;
            case 37 -> 26;
            case 38 -> 23;
            case 39 -> 30;
            case 40 -> 40;
            case 41 -> 43;
            case 42 -> 49;
            case 43 -> 9;
            case 44 -> 20;
            case 45 -> 19;
            case 46 -> 47;
            case 47 -> 4;
            case 48 -> 55;
            case 49 -> 28;
            case 50 -> 29;
            case 51 -> 2;
            case 52 -> 39;
            case 53 -> 11;
            case 54 -> 27;
            case 55 -> 50;
            case 56 -> 16;
            case 57 -> 12;
            case 58 -> 3;
            case 59 -> 10;
            case 60 -> 54;
            case 61 -> 63;
            case 62 -> 24;
            default -> 37;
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
        Mode42.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_828() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "IV5PHmUL7\fRyEO|\u001dVqCJ&PSuVH|\f_vBA P\u051b";
        objectArray[1] = "GH\u0003:/nLG\u0012uRv_@\u001b<";
        objectArray[2] = ":(E&\u0005o&2Gz\u001f{61\fk\u001bs04V&\u001ew%6\f\u03fb";
        objectArray[3] = "l\u0013\u001bUf\u0015E*\u0007OdI_>\u0017L/X[6\u0011Iu\u0015^2\u0004K/\u03c8\f";
        objectArray[4] = "/ZA&093@Cz*-#C\bk->%\u0006S|+ 3\u0006u|0%.Os|+ 3";
        objectArray[5] = "\u0003gt8w1*^h\"um0Jx!>|4B~$d11Fk&>\u03ecc";
        objectArray[6] = "I,~-8\u0001B#obS\u0003V ";
        objectArray[7] = "9TUg|\u001c2[D(\u0011\u001c2FP";
        objectArray[8] = "U\bhy{{^\u0007y6\u001auU\f}l";
        objectArray[9] = "k\u0014rM8.;\u0016tN]\u0012\u001f1Fg\u0001\b\f8\u000b\u0015<03\u0010lE>60";
        objectArray[10] = "\u0018F[w:bHD]t_Lec\"/>|@BE\u007f<zC";
        objectArray[11] = "pI\u0005rbe K\u0003q\u0007\u0504I\u0014Fh\u007fitYFqi";
        objectArray[12] = "FAeC2E\u0018[uWT\u0018|\bt\f9H\u0006Z#Qh4E]%\\(N\u0017\nx\rT";
        objectArray[13] = "\u001f1\u007f:7-\u0013ed!T-J0k=\u0013=#i+:m1\u001b8|::S\u001a8+=()HovlToF=|3*c\u0012&gP";
        objectArray[14] = "7\u0014\u000bZ|\bg\u0016\rY\u00190N4.v].U)r\u0002x\u0016o\u0010\u0015Rz\u0010l";
        objectArray[15] = "\n=9eoD\u000e<j\u0018\u01e6$\f<<uv^^ka$\n\u001dYmldpO\u000e0=\u0018";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "kc+U\u001dk;a-Vx\u04b7R>hO\u0000goshV\u0016\f";
    }

    private static Class calcClass_736(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode42.calcInt_1012(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode42.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2208(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2209(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2210(long l, long l2) {
        int n = Mode42.calcInt_1012(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode42.calcClass_736(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode42.calcClass_736(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode42.calcField_2208(clazz3, string2, clazz2)) != null) {
                    Mode42.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode42.calcField_2209(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode42.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode42.calcClass_736(573973589289752L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2208(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2209(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2210(long l, long l2) {
        int n = Mode42.calcInt_1012(l, l2);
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
                clazz3 = Mode42.calcClass_736(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode42.calcClass_736(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode42.calcMethod_2208(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode42.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode42.calcClass_736(573973589289752L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode42.calcMethod_2209(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode42.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode42.calcClass_736(573973589289752L, 0L);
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

    private static MethodHandle calcMethodHandle_736(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == '$' || c == '\u00f0' || c == '\u00fe') {
                field = Mode42.calcField_2210(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode42.calcMethod_2210(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1017(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode42.calcMethodHandle_736(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1155(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode42.class, "calcObject_1017", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

