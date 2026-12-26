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

public final class BowSpamMode
extends Enum<BowSpamMode> {
    public static final /* enum */ BowSpamMode OFF;
    public static final /* enum */ BowSpamMode HORIZONTAL;
    private static final /* synthetic */ BowSpamMode[] CONST_2820;
    public static final /* enum */ BowSpamMode DOWN;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ BowSpamMode[] getBowSpamModeArray() {
        long l = longValue ^ 0x52E6AD5F57FBL;
        BowSpamMode[] bowSpamModeArray = new BowSpamMode[3];
        bowSpamModeArray[2 & 5] = OFF;
        bowSpamModeArray[3 & 5] = DOWN;
        bowSpamModeArray[2] = HORIZONTAL;
        return bowSpamModeArray;
    }

    private BowSpamMode() {
        int n2 = n;
        BowSpamMode bowSpamMode = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(5692462733996088122L, 7495913875210404377L, MethodHandles.lookup().lookupClass()).calcLong_10(157374750371312L);
        long l = longValue ^ 0x7F1545E2B5AAL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        BowSpamMode.doVoid_770();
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
        String string = "\u00f3\u0004\u008c\"\u0080\re\u00ea\b\u001b\u0011\u009c\u00ab\u009c\u009e\u00db\u001a\u0010\u00035<\u00a5\u000e6\u0004\u00f57\u00f7?\u0007E\u001d9\u00f1";
        int n2 = "\u00f3\u0004\u008c\"\u0080\re\u00ea\b\u001b\u0011\u009c\u00ab\u009c\u009e\u00db\u001a\u0010\u00035<\u00a5\u000e6\u0004\u00f57\u00f7?\u0007E\u001d9\u00f1".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BowSpamMode.calcString_720(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new BowSpamMode();
                DOWN = new BowSpamMode();
                HORIZONTAL = new BowSpamMode();
                CONST_2820 = BowSpamMode.getBowSpamModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static BowSpamMode[] values() {
        long l = longValue ^ 0x3DF845699B3L;
        return (BowSpamMode[])CONST_2820.clone();
    }

    public static BowSpamMode valueOf(String string) {
        long l = longValue ^ 0xA545B779E21L;
        return Enum.valueOf(BowSpamMode.class, string);
    }

    private static String calcString_720(byte[] byArray) {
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

    private static int calcInt_934(long l, long l2) {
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
            case 0 -> 32;
            case 1 -> 10;
            case 2 -> 21;
            case 3 -> 42;
            case 4 -> 37;
            case 5 -> 39;
            case 6 -> 5;
            case 7 -> 58;
            case 8 -> 49;
            case 9 -> 55;
            case 10 -> 40;
            case 11 -> 15;
            case 12 -> 23;
            case 13 -> 25;
            case 14 -> 26;
            case 15 -> 12;
            case 16 -> 45;
            case 17 -> 36;
            case 18 -> 54;
            case 19 -> 43;
            case 20 -> 24;
            case 21 -> 29;
            case 22 -> 16;
            case 23 -> 63;
            case 24 -> 8;
            case 25 -> 31;
            case 26 -> 9;
            case 27 -> 35;
            case 28 -> 28;
            case 29 -> 57;
            case 30 -> 41;
            case 31 -> 14;
            case 32 -> 61;
            case 33 -> 46;
            case 34 -> 62;
            case 35 -> 47;
            case 36 -> 3;
            case 37 -> 34;
            case 38 -> 4;
            case 39 -> 48;
            case 40 -> 7;
            case 41 -> 44;
            case 42 -> 1;
            case 43 -> 2;
            case 44 -> 19;
            case 45 -> 6;
            case 46 -> 50;
            case 47 -> 33;
            case 48 -> 27;
            case 49 -> 56;
            case 50 -> 60;
            case 51 -> 11;
            case 52 -> 13;
            case 53 -> 17;
            case 54 -> 51;
            case 55 -> 38;
            case 56 -> 59;
            case 57 -> 18;
            case 58 -> 0;
            case 59 -> 52;
            case 60 -> 22;
            case 61 -> 20;
            case 62 -> 30;
            default -> 53;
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
        BowSpamMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_770() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "uco_\u0014#iym\u0003\u000e7yz&\u0012\n?\u007f\u007f|_\u000f;j}&\u03e8";
        objectArray[1] = "\u001ffl;i&6_p!kz,K`\" k(Cf'z&-Gs% \u0391\u007f";
        objectArray[2] = ">\u001e\u0019.9>5\u0011\baR<!\u0012";
        objectArray[3] = "\tH}vLX\u0002Gl9!X\u0002Zx";
        objectArray[4] = "~w\rE}Dux\u001c\n\u0000\\f\u007f\u0015C";
        objectArray[5] = "\u0012?;\u007ft>;\u0006'evb!\u00127f=s%\u001a1cg> \u001e$a=\u0389r";
        objectArray[6] = "n\u0010'AZ\u0016r\n%\u001d@\u0002b\tn\fD\nd\f4AA\u000eq\u000en\u001dM\re\u00072A\u0131";
        objectArray[7] = "n\u0016n]-Kr\fl\u00017_b\u000f'\u00103Wd\n}]>NhJ|\u00076RrJ@\u0007:ST\u0010`\u001f,";
        objectArray[8] = "H+,\t=\bC$=F\\\u0006H/9\u001c";
        objectArray[9] = "\u00199i}mZ\t7$L\u01e91H9r#sZ\u0019 z \u000e";
        objectArray[10] = "nu\u0002\u0014#z~{O%\u0000V^D!b\u0006MMAsO0`5f\u0018_>-";
        objectArray[11] = "7]{m\u0017('S6\\3\r\u0013-`,\u0005r>Fp\"H";
        objectArray[12] = "W=\u0003/fCZ%W-\u0007\u049fkg\u000eskJ\u000b=\b\"{zPa\b$7\u001a\ngY4\u0007";
        objectArray[13] = "hqlyC7a~?w9 8s-y~0Q-1}X -p hH^j*kx\t>0,:h9g7+=nPn8x3\u0014";
        objectArray[14] = "[D~+|n\u0004\u0003l?\u0018>fB1kt\"\u0006\u00187:d\u0012]D7<(r\u0007Bf,\u0018";
        objectArray[15] = "Ft\u0018gH1VzUVg\u001dsBi<[+\u001dg\u0002,Uf";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u001a\u0006o\u0000^\u0017\n\b\"1\u055c|K\u0006t^@\u0017\u001a\u001f|]";
    }

    private static Class calcClass_682(long l, long l2) {
        Class<?> clazz = null;
        int n = BowSpamMode.calcInt_934(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BowSpamMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2046(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2047(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2048(long l, long l2) {
        int n = BowSpamMode.calcInt_934(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BowSpamMode.calcClass_682(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BowSpamMode.calcClass_682(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BowSpamMode.calcField_2046(clazz3, string2, clazz2)) != null) {
                    BowSpamMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BowSpamMode.calcField_2047(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BowSpamMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BowSpamMode.calcClass_682(630524500316144L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2046(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2047(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2048(long l, long l2) {
        int n = BowSpamMode.calcInt_934(l, l2);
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
                clazz3 = BowSpamMode.calcClass_682(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BowSpamMode.calcClass_682(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BowSpamMode.calcMethod_2046(clazz, string, clazz2, n2, classArray2)) != null) {
                        BowSpamMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BowSpamMode.calcClass_682(630524500316144L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BowSpamMode.calcMethod_2047(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BowSpamMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BowSpamMode.calcClass_682(630524500316144L, 0L);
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

    private static MethodHandle calcMethodHandle_682(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00dc' || c == 'm' || c == '\u00a2') {
                field = BowSpamMode.calcField_2048(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BowSpamMode.calcMethod_2048(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_936(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BowSpamMode.calcMethodHandle_682(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1061(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BowSpamMode.class, "calcObject_936", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

