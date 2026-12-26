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

public final class VANILLAMode
extends Enum<VANILLAMode> {
    public static final /* enum */ VANILLAMode VANILLA;
    public static final /* enum */ VANILLAMode NEW_GRIM;
    public static final /* enum */ VANILLAMode NCP;
    private static final /* synthetic */ VANILLAMode[] CONST_2264;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static VANILLAMode[] values() {
        long l = longValue ^ 0x79460C5CF365L;
        return (VANILLAMode[])CONST_2264.clone();
    }

    private static /* synthetic */ VANILLAMode[] getVANILLAModeArray() {
        long l = longValue ^ 0x3C323DE1162EL;
        VANILLAMode[] vANILLAModeArray = new VANILLAMode[3];
        vANILLAModeArray[5 >> 3] = NEW_GRIM;
        vANILLAModeArray[5 >> 2] = NCP;
        vANILLAModeArray[2] = VANILLA;
        return vANILLAModeArray;
    }

    public static VANILLAMode valueOf(String string) {
        long l = longValue ^ 0x320EFB333729L;
        return Enum.valueOf(VANILLAMode.class, string);
    }

    private VANILLAMode() {
        int n2 = n;
        VANILLAMode vANILLAMode = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(8654223605680134641L, -6016721558806158003L, MethodHandles.lookup().lookupClass()).calcLong_10(37646356996646L);
        long l = longValue ^ 0x5F30C75B57D1L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        VANILLAMode.doVoid_627();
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
        String string = "\u00b4\u00c8\u0084\u00aaC\u0016(\u00d6\u00dd\u00adO\u0099\u009el,\u0094\b\u008a\u00a3\u00f0\u00d8#\u007f~\u00bf\b{&2#X\u001a\u00f6\u001b";
        int n2 = "\u00b4\u00c8\u0084\u00aaC\u0016(\u00d6\u00dd\u00adO\u0099\u009el,\u0094\b\u008a\u00a3\u00f0\u00d8#\u007f~\u00bf\b{&2#X\u001a\u00f6\u001b".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = VANILLAMode.calcString_534(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NEW_GRIM = new VANILLAMode();
                NCP = new VANILLAMode();
                VANILLA = new VANILLAMode();
                CONST_2264 = VANILLAMode.getVANILLAModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_534(byte[] byArray) {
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

    private static int calcInt_743(long l, long l2) {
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
            case 1 -> 7;
            case 2 -> 38;
            case 3 -> 42;
            case 4 -> 19;
            case 5 -> 60;
            case 6 -> 15;
            case 7 -> 8;
            case 8 -> 58;
            case 9 -> 10;
            case 10 -> 26;
            case 11 -> 27;
            case 12 -> 33;
            case 13 -> 22;
            case 14 -> 45;
            case 15 -> 6;
            case 16 -> 11;
            case 17 -> 56;
            case 18 -> 34;
            case 19 -> 54;
            case 20 -> 12;
            case 21 -> 23;
            case 22 -> 30;
            case 23 -> 1;
            case 24 -> 48;
            case 25 -> 4;
            case 26 -> 16;
            case 27 -> 43;
            case 28 -> 28;
            case 29 -> 49;
            case 30 -> 51;
            case 31 -> 35;
            case 32 -> 59;
            case 33 -> 55;
            case 34 -> 53;
            case 35 -> 5;
            case 36 -> 29;
            case 37 -> 47;
            case 38 -> 25;
            case 39 -> 50;
            case 40 -> 14;
            case 41 -> 63;
            case 42 -> 57;
            case 43 -> 52;
            case 44 -> 24;
            case 45 -> 2;
            case 46 -> 40;
            case 47 -> 32;
            case 48 -> 13;
            case 49 -> 36;
            case 50 -> 46;
            case 51 -> 37;
            case 52 -> 20;
            case 53 -> 62;
            case 54 -> 18;
            case 55 -> 0;
            case 56 -> 39;
            case 57 -> 21;
            case 58 -> 41;
            case 59 -> 44;
            case 60 -> 3;
            case 61 -> 9;
            case 62 -> 31;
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
        VANILLAMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_627() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "dx\u0019AU\u0007xb\u001b\u001dO\u0013haP\fK\u001bnd\nAN\u001f{fP\u0242";
        objectArray[1] = "r\bxu*~[1do(\"A%tlc3E-ri9~@)gkc\u027d\u0012";
        objectArray[2] = "Jl?+bCVv=wxWFuvf|_@p,+y[Urv\u0179";
        objectArray[3] = "})U)JGv&Df7_e!M/";
        objectArray[4] = "B\u000f!V:)^\u0015#\n =N\u0016h\u001b$5H\u00132V),DS3\u0011f\u0019A\u0018+\u001d&(o\u001c5\u001d";
        objectArray[5] = "\u0014i~\u000e\u0005'=Pb\u0014\u0007{'Dr\u0017Lj#Lt\u0012\u0016'&Ha\u0010L\u0224t";
        objectArray[6] = "y\u001ad\u00066\u0019r\u0015uI]\u001bf\u0016";
        objectArray[7] = "\u0000\u00156dW^\u000b\u001a'+:^\u000b\u00073";
        objectArray[8] = "ft\u001fiX+m{\u000e&9%fp\n|";
        objectArray[9] = "\u0005HR^rk\u0014\u0019Md\u000eP1\"^\u000e(!SRO_7";
        objectArray[10] = "4s$p7p%\";JKM\u0007N\u000b\u0010LEXu.*7:(d\u007f5";
        objectArray[11] = "Y7&\u001e{+_04G\u001a'\f35H]7ejrZ&;^35NeY_1(Y|=\u0001/2B\u001ae\u00059sDhc\u0002+*%";
        objectArray[12] = ")CS\u0013\u0005k.B\u001c\u001f>\u0128\u0010\u0001KCBgt_UYY\u0001*]M_XetCWD>";
        objectArray[13] = ":Ma\u007f<\u0003+\u001c~E\u00cbsmCn<o\u0012<Fn;";
        objectArray[14] = "C7\u0006s\u0010ERf\u0019It|i\u001c\"\rc5C7\u0006s\u0010ERf\u0019";
        objectArray[15] = "\u0019Sn\u0000sP\b\u0002q:\u04ea N]aC A\u001fXaDI";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\\\u0017\\X|\tY\u0018\u0004K\u0015Wf][Zi\u001d\u0002\u0003E@r{\\\u0001]Fs\u001f\u0002\u001fG]\u0015";
    }

    private static Class calcClass_554(long l, long l2) {
        Class<?> clazz = null;
        int n = VANILLAMode.calcInt_743(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VANILLAMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1662(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1663(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1664(long l, long l2) {
        int n = VANILLAMode.calcInt_743(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VANILLAMode.calcClass_554(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VANILLAMode.calcClass_554(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VANILLAMode.calcField_1662(clazz3, string2, clazz2)) != null) {
                    VANILLAMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VANILLAMode.calcField_1663(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VANILLAMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VANILLAMode.calcClass_554(629546607165005L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1662(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1663(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1664(long l, long l2) {
        int n = VANILLAMode.calcInt_743(l, l2);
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
                clazz3 = VANILLAMode.calcClass_554(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VANILLAMode.calcClass_554(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VANILLAMode.calcMethod_1662(clazz, string, clazz2, n2, classArray2)) != null) {
                        VANILLAMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VANILLAMode.calcClass_554(629546607165005L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VANILLAMode.calcMethod_1663(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VANILLAMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VANILLAMode.calcClass_554(629546607165005L, 0L);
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

    private static MethodHandle calcMethodHandle_554(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Q' || c == '\u00d4' || c == '\u00f9' || c == 'L') {
                field = VANILLAMode.calcField_1664(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VANILLAMode.calcMethod_1664(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_741(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VANILLAMode.calcMethodHandle_554(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_833(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VANILLAMode.class, "calcObject_741", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

