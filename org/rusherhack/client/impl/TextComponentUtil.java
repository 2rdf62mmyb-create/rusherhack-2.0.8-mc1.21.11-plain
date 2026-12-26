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
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.impl.ConfigsWindow;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class TextComponentUtil
extends TextComponent {
    private static final long longValue = VectorUtil.calcUtil3_2(-5906205506377316590L, -3500906782175786525L, MethodHandles.lookup().lookupClass()).calcLong_10(211267665164983L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public TextComponentUtil(ConfigsWindow configsWindow, Window iScrollable) {
        TextComponentUtil textComponentUtil = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = textComponentUtil;
        super((Window)iScrollable2);
    }

    @Override
    public String getText() {
        long l = longValue ^ 0x13EC4B5428A3L;
        return string + JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getString();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[7];
        listOfString = new String[7];
        TextComponentUtil.doVoid_646();
        long l = longValue ^ 0x60AF3084775EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00aeb\u00d3\u00c5'\u00ec\u00a2<?8r\u009f<\u00e5.G\u00efFA\u001c8\u00d6\u008aZ".getBytes("ISO-8859-1"));
                string = TextComponentUtil.calcString_563(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_563(byte[] byArray) {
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

    private static int calcInt_770(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 12;
            case 2 -> 52;
            case 3 -> 55;
            case 4 -> 44;
            case 5 -> 23;
            case 6 -> 17;
            case 7 -> 53;
            case 8 -> 59;
            case 9 -> 42;
            case 10 -> 5;
            case 11 -> 43;
            case 12 -> 3;
            case 13 -> 37;
            case 14 -> 57;
            case 15 -> 33;
            case 16 -> 14;
            case 17 -> 1;
            case 18 -> 40;
            case 19 -> 26;
            case 20 -> 6;
            case 21 -> 21;
            case 22 -> 7;
            case 23 -> 20;
            case 24 -> 49;
            case 25 -> 32;
            case 26 -> 58;
            case 27 -> 45;
            case 28 -> 19;
            case 29 -> 35;
            case 30 -> 15;
            case 31 -> 61;
            case 32 -> 9;
            case 33 -> 36;
            case 34 -> 27;
            case 35 -> 24;
            case 36 -> 46;
            case 37 -> 11;
            case 38 -> 38;
            case 39 -> 39;
            case 40 -> 60;
            case 41 -> 25;
            case 42 -> 29;
            case 43 -> 16;
            case 44 -> 8;
            case 45 -> 47;
            case 46 -> 0;
            case 47 -> 28;
            case 48 -> 18;
            case 49 -> 31;
            case 50 -> 22;
            case 51 -> 10;
            case 52 -> 34;
            case 53 -> 63;
            case 54 -> 56;
            case 55 -> 4;
            case 56 -> 48;
            case 57 -> 30;
            case 58 -> 51;
            case 59 -> 54;
            case 60 -> 62;
            case 61 -> 41;
            case 62 -> 13;
            default -> 50;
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
        TextComponentUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_646() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Mg\nIt@Q}\b\u0015nTA~C\u0004j\\G{\u0019I\u0459";
        objectArray[1] = "y`\u0011m5#ez\u00131/7uyX +?s|\u0002m.;f~X\u02c2";
        objectArray[2] = "1SHg\u0007Y:\\Y(zA)[Pa";
        objectArray[3] = "{8\u0016`\u00135p7\u0007/r;{<\u0003u";
        objectArray[4] = "`\u0010u\u001dE{j\u001emv\u011bB4\rx\u0016\u0014yu\fhMy";
        objectArray[5] = "6x\u0017\u0004nd<v\u000fo\u039a]6x\u0017\u0004nd<v\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u0017P;^!\u0013VQ+\u0005L\u040f.\u0005 Bu\u0010^\u0002<\u0005u(";
    }

    private static Class calcClass_571(long l, long l2) {
        Class<?> clazz = null;
        int n = TextComponentUtil.calcInt_770(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextComponentUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1713(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1714(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1715(long l, long l2) {
        int n = TextComponentUtil.calcInt_770(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = TextComponentUtil.calcClass_571(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextComponentUtil.calcClass_571(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextComponentUtil.calcField_1713(clazz3, string2, clazz2)) != null) {
                    TextComponentUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextComponentUtil.calcField_1714(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextComponentUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextComponentUtil.calcClass_571(212337785366507L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1713(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1714(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1715(long l, long l2) {
        int n = TextComponentUtil.calcInt_770(l, l2);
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
                clazz3 = TextComponentUtil.calcClass_571(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextComponentUtil.calcClass_571(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextComponentUtil.calcMethod_1713(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextComponentUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextComponentUtil.calcClass_571(212337785366507L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextComponentUtil.calcMethod_1714(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextComponentUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextComponentUtil.calcClass_571(212337785366507L, 0L);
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

    private static MethodHandle calcMethodHandle_571(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == '\u00eb' || c == '\u00d5' || c == '\u00e2') {
                field = TextComponentUtil.calcField_1715(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextComponentUtil.calcMethod_1715(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_766(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextComponentUtil.calcMethodHandle_571(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_863(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextComponentUtil.class, "calcObject_766", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

