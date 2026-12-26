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

public final class NORMALMode2
extends Enum<NORMALMode2> {
    public static final /* enum */ NORMALMode2 NORMAL;
    private static final /* synthetic */ NORMALMode2[] CONST_3627;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static NORMALMode2 valueOf(String string) {
        long l = longValue ^ 0x3614D99F2C17L;
        return Enum.valueOf(NORMALMode2.class, string);
    }

    private static /* synthetic */ NORMALMode2[] getNORMALMode2Array() {
        long l = longValue ^ 0x105D5F537DBEL;
        NORMALMode2[] nORMALMode2Array = new NORMALMode2[3 & 5];
        nORMALMode2Array[3 >> 2] = NORMAL;
        return nORMALMode2Array;
    }

    public static NORMALMode2[] values() {
        long l = longValue ^ 0x3ACEC2EA5096L;
        return (NORMALMode2[])CONST_3627.clone();
    }

    private NORMALMode2() {
        int n2 = n;
        NORMALMode2 nORMALMode2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-5152866584092668443L, -9043787607808645748L, MethodHandles.lookup().lookupClass()).calcLong_10(163468326262244L);
        long l = longValue ^ 0x6E85901A0AF7L;
        listOfObject = new Object[13];
        listOfString = new String[13];
        NORMALMode2.doVoid_991();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u008a\u0083\u00afAQd\u00bc\u00a2".getBytes("ISO-8859-1"));
                String string = NORMALMode2.calcString_1005(byArray3).intern();
                NORMAL = new NORMALMode2();
                CONST_3627 = NORMALMode2.getNORMALMode2Array();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_1005(byte[] byArray) {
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

    private static int calcInt_1232(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 44;
            case 2 -> 42;
            case 3 -> 12;
            case 4 -> 26;
            case 5 -> 14;
            case 6 -> 22;
            case 7 -> 7;
            case 8 -> 10;
            case 9 -> 45;
            case 10 -> 0;
            case 11 -> 18;
            case 12 -> 2;
            case 13 -> 63;
            case 14 -> 37;
            case 15 -> 20;
            case 16 -> 55;
            case 17 -> 50;
            case 18 -> 13;
            case 19 -> 21;
            case 20 -> 40;
            case 21 -> 61;
            case 22 -> 30;
            case 23 -> 5;
            case 24 -> 56;
            case 25 -> 24;
            case 26 -> 47;
            case 27 -> 31;
            case 28 -> 33;
            case 29 -> 48;
            case 30 -> 38;
            case 31 -> 35;
            case 32 -> 57;
            case 33 -> 28;
            case 34 -> 25;
            case 35 -> 19;
            case 36 -> 49;
            case 37 -> 36;
            case 38 -> 62;
            case 39 -> 52;
            case 40 -> 1;
            case 41 -> 17;
            case 42 -> 58;
            case 43 -> 54;
            case 44 -> 53;
            case 45 -> 51;
            case 46 -> 8;
            case 47 -> 11;
            case 48 -> 59;
            case 49 -> 16;
            case 50 -> 60;
            case 51 -> 6;
            case 52 -> 27;
            case 53 -> 29;
            case 54 -> 4;
            case 55 -> 15;
            case 56 -> 41;
            case 57 -> 32;
            case 58 -> 39;
            case 59 -> 43;
            case 60 -> 46;
            case 61 -> 9;
            case 62 -> 34;
            default -> 23;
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
        NORMALMode2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_991() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "_|5l]\u0012Cf70G\u0006Se|!C\u000eU`&lF\n@b|\u04a9";
        objectArray[1] = "\u001cI]\"\\\u00185pA8^D/dQ;\u0015U+lW>O\u0018.hB<\u0015\u04dd|";
        objectArray[2] = "\u001c3K'On5\nW=M2/\u001eG>\u0006#+\u0016A;\\n.\u0012T9\u0006\u04ab|";
        objectArray[3] = "6\u0018\u0010fGX*\u0002\u0012:]L:\u0001Y+YD<\u0004\u0003fT]0D\u0011-TY,\u0018\u0012fVB4\u0007\u0016&Q\u00038\u0018\u0010feA8\u0013\u0012:gH?\u000f\u0005-[N<";
        objectArray[4] = "5\r\\%N8>\u0002Mj3 -\u0005D#";
        objectArray[5] = "\u0006X-1Iv\rW<~\"t\u0019T";
        objectArray[6] = "{_L>0?pP]q]?pMI";
        objectArray[7] = "#U\u001b#\u0000U(Z\nla[#Q\u000e6";
        objectArray[8] = "\u000f[[\u0005;N\u001a^\u001b;\u019c#Q\u001bCRo\u001cTXEF\u0002";
        objectArray[9] = "T_h\u001b]y\u001fPg\u00187h\u0006_\u007f\u001bpxo\u0007k\r\u0006}\u0003_hHJ\u0016T\u0003}\u000eR'\u0006V=H7-\u000bQo\u001cXf\u0004^lv";
        objectArray[10] = "\u0004}\u0000\u0003\u0003[\u0011x@=\u01216Z=\u0018TW\t_~\u001e@";
        objectArray[11] = "\u0016,AzBg\u001d!A-0p,v\u0012>H9\u001d$G~\u000e\\\u0017uU9UmE \u0015\u007f0";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u0014r:>\u007f~\u0001wz\u0000\u0000T)\b\bDFtL6\u007f9+aIv";
    }

    private static Class calcClass_889(long l, long l2) {
        Class<?> clazz = null;
        int n = NORMALMode2.calcInt_1232(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NORMALMode2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2667(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2668(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2669(long l, long l2) {
        int n = NORMALMode2.calcInt_1232(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NORMALMode2.calcClass_889(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NORMALMode2.calcClass_889(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NORMALMode2.calcField_2667(clazz3, string2, clazz2)) != null) {
                    NORMALMode2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NORMALMode2.calcField_2668(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NORMALMode2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NORMALMode2.calcClass_889(513630593836244L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2667(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2668(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2669(long l, long l2) {
        int n = NORMALMode2.calcInt_1232(l, l2);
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
                clazz3 = NORMALMode2.calcClass_889(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NORMALMode2.calcClass_889(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NORMALMode2.calcMethod_2667(clazz, string, clazz2, n2, classArray2)) != null) {
                        NORMALMode2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NORMALMode2.calcClass_889(513630593836244L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NORMALMode2.calcMethod_2668(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NORMALMode2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NORMALMode2.calcClass_889(513630593836244L, 0L);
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

    private static MethodHandle calcMethodHandle_889(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00d3' || c == '\u00cf' || c == 'A') {
                field = NORMALMode2.calcField_2669(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NORMALMode2.calcMethod_2669(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1243(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NORMALMode2.calcMethodHandle_889(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1416(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NORMALMode2.class, "calcObject_1243", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

