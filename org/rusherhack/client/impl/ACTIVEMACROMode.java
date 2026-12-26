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

public final class ACTIVEMACROMode
extends Enum<ACTIVEMACROMode> {
    public static final /* enum */ ACTIVEMACROMode ACTIVE;
    public static final /* enum */ ACTIVEMACROMode UNTIL_MOVE;
    private static final /* synthetic */ ACTIVEMACROMode[] CONST_739;
    public static final /* enum */ ACTIVEMACROMode MACRO;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private ACTIVEMACROMode() {
        int n2 = n;
        ACTIVEMACROMode aCTIVEMACROMode = this;
    }

    public static ACTIVEMACROMode[] values() {
        long l = longValue ^ 0x15FA5C3A182L;
        return (ACTIVEMACROMode[])CONST_739.clone();
    }

    public static ACTIVEMACROMode valueOf(String string) {
        long l = longValue ^ 0xCF410A3641DL;
        return Enum.valueOf(ACTIVEMACROMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-8170804037097998752L, -6173221571237037523L, MethodHandles.lookup().lookupClass()).calcLong_10(208252737733019L);
        long l = longValue ^ 0x6EF2A97AA790L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        ACTIVEMACROMode.doVoid_280();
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
        String string = "\u00a2<\u00cd\u00eb\u00b4\t\u00a9v\u0010\\\tU7z\u009d\u00da\u009c\u000b\u00a7C\u0098\u001cd28\b\u00e5\u0095\u00b2\u0000\u00feY.\u0005";
        int n2 = "\u00a2<\u00cd\u00eb\u00b4\t\u00a9v\u0010\\\tU7z\u009d\u00da\u009c\u000b\u00a7C\u0098\u001cd28\b\u00e5\u0095\u00b2\u0000\u00feY.\u0005".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ACTIVEMACROMode.calcString_183(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ACTIVE = new ACTIVEMACROMode();
                UNTIL_MOVE = new ACTIVEMACROMode();
                MACRO = new ACTIVEMACROMode();
                CONST_739 = ACTIVEMACROMode.getACTIVEMACROModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ ACTIVEMACROMode[] getACTIVEMACROModeArray() {
        long l = longValue ^ 0x4B9E7AE7225CL;
        ACTIVEMACROMode[] aCTIVEMACROModeArray = new ACTIVEMACROMode[3];
        aCTIVEMACROModeArray[2 & 5] = ACTIVE;
        aCTIVEMACROModeArray[3 & 5] = UNTIL_MOVE;
        aCTIVEMACROModeArray[2] = MACRO;
        return aCTIVEMACROModeArray;
    }

    private static String calcString_183(byte[] byArray) {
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

    private static int calcInt_304(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 8;
            case 2 -> 29;
            case 3 -> 9;
            case 4 -> 33;
            case 5 -> 18;
            case 6 -> 60;
            case 7 -> 39;
            case 8 -> 21;
            case 9 -> 61;
            case 10 -> 11;
            case 11 -> 16;
            case 12 -> 40;
            case 13 -> 12;
            case 14 -> 24;
            case 15 -> 53;
            case 16 -> 13;
            case 17 -> 1;
            case 18 -> 43;
            case 19 -> 32;
            case 20 -> 19;
            case 21 -> 36;
            case 22 -> 0;
            case 23 -> 48;
            case 24 -> 62;
            case 25 -> 14;
            case 26 -> 34;
            case 27 -> 3;
            case 28 -> 27;
            case 29 -> 50;
            case 30 -> 58;
            case 31 -> 57;
            case 32 -> 20;
            case 33 -> 28;
            case 34 -> 47;
            case 35 -> 25;
            case 36 -> 44;
            case 37 -> 45;
            case 38 -> 49;
            case 39 -> 35;
            case 40 -> 63;
            case 41 -> 22;
            case 42 -> 4;
            case 43 -> 30;
            case 44 -> 10;
            case 45 -> 52;
            case 46 -> 15;
            case 47 -> 6;
            case 48 -> 59;
            case 49 -> 17;
            case 50 -> 7;
            case 51 -> 54;
            case 52 -> 37;
            case 53 -> 26;
            case 54 -> 31;
            case 55 -> 56;
            case 56 -> 46;
            case 57 -> 42;
            case 58 -> 5;
            case 59 -> 41;
            case 60 -> 55;
            case 61 -> 2;
            case 62 -> 23;
            default -> 38;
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
        ACTIVEMACROMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_280() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001a:\u0011\u0000_\u0013\u0006 \u0013\\E\u0007\u0016#XMA\u000f\u0010&\u0002\u0000D\u000b\u0005$XC";
        objectArray[1] = "\b7xD\u000f3!\u000ed^\ro;\u001at]F~?\u0012rX\u001c3:\u0016gZFph";
        objectArray[2] = "\f)\btY\u0012\u0007&\u0019;2\u0010\u0013%";
        objectArray[3] = "\u0013\u001cc\u001e\u0001b\u0018\u0013rQlb\u0018\u000ef";
        objectArray[4] = "<\u0016GU2=7\u0019V\u001aO%$\u001e_S";
        objectArray[5] = "l\n/5)RE33/+\u000e_'#,`\u001f[/%):R^+0+`\u0011\f";
        objectArray[6] = "t\u0005Z\u001bm\fh\u001fXGw\u0018x\u001c\u0013Vs\u0010~\u0019I\u001b~\trYHAv\u0015hYtAz\u0014N\u0003TYl";
        objectArray[7] = "G/\u0019U|D[5\u001b\tfPK6P\u0018aCMs\u001d\u0014c\\I3\u001aU~CG>\u001b\b}XF:P8a\\E<\u0010\u001f^CG>\u001b\b}XF:-\u0012`Z";
        objectArray[8] = "f\u001f*\u000b0-m\u0010;DQ#f\u001b?\u001e";
        objectArray[9] = "/3\u0005S\fL9-\f(&&\u007f.\u001bYLM\"=\u0019S|";
        objectArray[10] = "@kDg\u0017*@vVane\u0010sWs)uy-Cc\u001eg\u0002jGq^\u001bBzZaRd\u0001vNzn\"\u0005ySg_\"\u0018kU\u001e";
        objectArray[11] = "\u000bVwhc5R]?(\u001c#7\u0004h!c3HGd5x\u000f\fRu. pO^a5\u001c";
        objectArray[12] = "_/p\u0001\u0019LI1yz,o\u007f\u0011Pz\u0002BS0g\u0010\u0014\\Z";
        objectArray[13] = "0w\u0015\u0001A\u001e&i\u001czx?\u0007R,71\u001f?t\t\n[\t!}";
        objectArray[14] = "\u000b\u0016u\u0002q/\u001d\b|y\\\u0003<3V.D\u0002>?\u0012\u0012e\"\u001b\u0002x\u0004{+";
        objectArray[15] = "%NW>\n03P^E\u0234ZuSI4J1(@K>";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0013gq\u00032\u0011\u0016m`\u0010N\u0002.=l\u000e1\u0012Q~`\u001a*.\u0015kq\u0001rQVge\u001aN";
    }

    private static Class calcClass_268(long l, long l2) {
        Class<?> clazz = null;
        int n = ACTIVEMACROMode.calcInt_304(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ACTIVEMACROMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_804(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_805(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_806(long l, long l2) {
        int n = ACTIVEMACROMode.calcInt_304(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ACTIVEMACROMode.calcClass_268(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ACTIVEMACROMode.calcClass_268(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ACTIVEMACROMode.calcField_804(clazz3, string2, clazz2)) != null) {
                    ACTIVEMACROMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ACTIVEMACROMode.calcField_805(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ACTIVEMACROMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ACTIVEMACROMode.calcClass_268(595498564346600L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_804(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_805(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_806(long l, long l2) {
        int n = ACTIVEMACROMode.calcInt_304(l, l2);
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
                clazz3 = ACTIVEMACROMode.calcClass_268(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ACTIVEMACROMode.calcClass_268(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ACTIVEMACROMode.calcMethod_804(clazz, string, clazz2, n2, classArray2)) != null) {
                        ACTIVEMACROMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ACTIVEMACROMode.calcClass_268(595498564346600L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ACTIVEMACROMode.calcMethod_805(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ACTIVEMACROMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ACTIVEMACROMode.calcClass_268(595498564346600L, 0L);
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

    private static MethodHandle calcMethodHandle_268(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == 'w' || c == 'W' || c == 'A') {
                field = ACTIVEMACROMode.calcField_806(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ACTIVEMACROMode.calcMethod_806(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_327(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ACTIVEMACROMode.calcMethodHandle_268(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_346(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ACTIVEMACROMode.class, "calcObject_327", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

