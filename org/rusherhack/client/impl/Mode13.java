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

public final class Mode13
extends Enum<Mode13> {
    private static final /* synthetic */ Mode13[] CONST_1444;
    public static final /* enum */ Mode13 WHITELIST;
    public static final /* enum */ Mode13 BLACKLIST;
    public static final /* enum */ Mode13 TARGETS;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7699753365971987053L, 3047353232048473826L, MethodHandles.lookup().lookupClass()).calcLong_10(217478546400727L);
        long l = longValue ^ 0x21826191AA35L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode13.doVoid_466();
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
        String string = "O\u00826\u00dd4\u00d1\u0096jK\u00b1B\u0085\u00b8\u0094_\u00f1\b\u001d\u00db\r]\u0015h\u00d2\u0092\u0010$=\u00df\u00f0X\u0084\u00c9\u0000\u00b4@^\u00c1:\u001c\u00fc\u008d";
        int n2 = "O\u00826\u00dd4\u00d1\u0096jK\u00b1B\u0085\u00b8\u0094_\u00f1\b\u001d\u00db\r]\u0015h\u00d2\u0092\u0010$=\u00df\u00f0X\u0084\u00c9\u0000\u00b4@^\u00c1:\u001c\u00fc\u008d".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode13.calcString_336(byArray3).intern();
            if ((n4 += n3) >= n2) {
                TARGETS = new Mode13();
                WHITELIST = new Mode13();
                BLACKLIST = new Mode13();
                CONST_1444 = Mode13.getMode13Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Mode13 valueOf(String string) {
        long l = longValue ^ 0x75659560B9C8L;
        return Enum.valueOf(Mode13.class, string);
    }

    private Mode13() {
        int n2 = n;
        Mode13 mode13 = this;
    }

    public static Mode13[] values() {
        long l = longValue ^ 0x4E6B1D9DF899L;
        return (Mode13[])CONST_1444.clone();
    }

    private static /* synthetic */ Mode13[] getMode13Array() {
        long l = longValue ^ 0x61176D15D949L;
        Mode13[] mode13Array = new Mode13[3];
        mode13Array[5 >> 3] = TARGETS;
        mode13Array[2 ^ 3] = WHITELIST;
        mode13Array[2] = BLACKLIST;
        return mode13Array;
    }

    private static String calcString_336(byte[] byArray) {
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

    private static int calcInt_518(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 7;
            case 2 -> 38;
            case 3 -> 62;
            case 4 -> 31;
            case 5 -> 10;
            case 6 -> 37;
            case 7 -> 25;
            case 8 -> 24;
            case 9 -> 16;
            case 10 -> 13;
            case 11 -> 0;
            case 12 -> 42;
            case 13 -> 22;
            case 14 -> 52;
            case 15 -> 27;
            case 16 -> 44;
            case 17 -> 26;
            case 18 -> 59;
            case 19 -> 8;
            case 20 -> 17;
            case 21 -> 33;
            case 22 -> 12;
            case 23 -> 9;
            case 24 -> 53;
            case 25 -> 41;
            case 26 -> 23;
            case 27 -> 55;
            case 28 -> 51;
            case 29 -> 46;
            case 30 -> 50;
            case 31 -> 5;
            case 32 -> 54;
            case 33 -> 57;
            case 34 -> 11;
            case 35 -> 49;
            case 36 -> 58;
            case 37 -> 35;
            case 38 -> 47;
            case 39 -> 39;
            case 40 -> 61;
            case 41 -> 30;
            case 42 -> 34;
            case 43 -> 56;
            case 44 -> 63;
            case 45 -> 6;
            case 46 -> 15;
            case 47 -> 4;
            case 48 -> 60;
            case 49 -> 3;
            case 50 -> 18;
            case 51 -> 21;
            case 52 -> 43;
            case 53 -> 48;
            case 54 -> 14;
            case 55 -> 20;
            case 56 -> 28;
            case 57 -> 29;
            case 58 -> 45;
            case 59 -> 40;
            case 60 -> 32;
            case 61 -> 1;
            case 62 -> 19;
            default -> 2;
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
        Mode13.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_466() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "{cJ(\"dgyHt8pwz\u0003e<xq\u007fY(9|d}\u0003\u0154";
        objectArray[1] = "Uur:_x|Ln ]$fX~#\u00165bPx&LxgTm$\u0016\u01045";
        objectArray[2] = "P?^3~*L%\\od>\\&\u0017~c-ZcWrx6Y$Z|x6P#\u0017iu/Zcwrx6Y$Z|x6P#";
        objectArray[3] = "\u001d\u0015h\u0012qG\u0016\u001ay]\f_\u0005\u001dp\u0014";
        objectArray[4] = "A<VoT1]&T3N%M%\u001f\"J-K EoG4G`D5O(]`^#L!M:Bou'\\!]-D%\\";
        objectArray[5] = "\u000e\remaq\u0005\u0002t\"\ns\u0011\u0001";
        objectArray[6] = "z\u0018\u000f\u007f6Jq\u0017\u001e0[Jq\n\n";
        objectArray[7] = "\r<y\r<\u0005$\u0005e\u0017>Y>\u0011u\u0014uH:\u0019s\u0011/\u0005?\u001df\u0013u\u0179m";
        objectArray[8] = "\"\rLc6D)\u0002],WJ\"\tYv";
        objectArray[9] = "\u001a\u0016n\u001b\u0016\u0005\b\u001aj+\u0246iEI\u007fW\u0010\u001b\u0006\u0000w\u0014";
        objectArray[10] = "o\u001efD$U}\u0012bt\u044390Aw\b\"Ks\b\u007fK\u001e";
        objectArray[11] = "^^YQ]]Y\u0004\u0019Ld\u000bd^\\\u0004XD\u0014\u0014\u0012^U'^ZX\u0002\u0007W\u0014\u0014\u0002\u000fd";
        objectArray[12] = "\u001c/\u0011m`\u0002\u000e#\u0015]\u0005.?\u001c\"\u0019\u001b5\"@\r2$^D,\u001f> ";
        objectArray[13] = "f^\u0002;Zz$_\\8'c4Y@*`s]\u0001_}]vf\u0000@zI\u001dg\u0003\u0007{Dm-M]v'&>\u0002A:@d?\\BG";
        objectArray[14] = "W3Mch/E?IS\u0018\u0007|\u0017p\u0017\u0013\u0018i\\Q<,s\u000f0C0(";
        objectArray[15] = "\u0003ZdiP\u0003\u0011V`Y6&;zW\u00051o\u0003ZdiP\u0003\u0011V`";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "}>=ujI-6gc\u0017\u000fF<2$+@6v|~&#|86\"tS6vl/\u0017";
    }

    private static Class calcClass_413(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode13.calcInt_518(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode13.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1239(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1240(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1241(long l, long l2) {
        int n = Mode13.calcInt_518(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode13.calcClass_413(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode13.calcClass_413(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode13.calcField_1239(clazz3, string2, clazz2)) != null) {
                    Mode13.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode13.calcField_1240(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode13.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode13.calcClass_413(601434106533952L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1239(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1240(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1241(long l, long l2) {
        int n = Mode13.calcInt_518(l, l2);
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
                clazz3 = Mode13.calcClass_413(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode13.calcClass_413(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode13.calcMethod_1239(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode13.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode13.calcClass_413(601434106533952L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode13.calcMethod_1240(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode13.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode13.calcClass_413(601434106533952L, 0L);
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

    private static MethodHandle calcMethodHandle_413(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'u' || c == 'b' || c == '\u00f4' || c == 'E') {
                field = Mode13.calcField_1241(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode13.calcMethod_1241(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_530(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode13.calcMethodHandle_413(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_582(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode13.class, "calcObject_530", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

