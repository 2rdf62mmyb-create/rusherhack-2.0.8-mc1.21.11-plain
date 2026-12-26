/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.JsonElementUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class StringUtilsUtil2
extends JsonArrayUtil2<JsonElementUtil2> {
    private static final long longValue = VectorUtil.calcUtil3_2(-2251767117470144702L, 3943058583874660290L, MethodHandles.lookup().lookupClass()).calcLong_10(221308172045998L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public StringUtilsUtil2() {
        long l = longValue ^ 0x3F297D7C54BEL;
        super(NameFix.fix(StringUtils.calcString_1250(string)));
    }

    public JsonElementUtil2 calcJsonElementUtil2(JsonElement object) {
        long l = longValue ^ 0x4939C42028ADL;
        StringUtilsUtil2 stringUtilsUtil2 = stringUtilsUtil22;
        StringUtilsUtil2 stringUtilsUtil22 = object;
        object = stringUtilsUtil2;
        return new JsonElementUtil2(stringUtilsUtil22.getAsJsonObject());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[7];
        listOfString = new String[7];
        StringUtilsUtil2.doVoid_937();
        long l = longValue ^ 0x59A1A6460BC1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("_c\u009bZ[*p\u0011".getBytes("ISO-8859-1"));
                string = StringUtilsUtil2.calcString_943(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_943(byte[] byArray) {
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

    private static int calcInt_1159(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 6;
            case 2 -> 8;
            case 3 -> 46;
            case 4 -> 14;
            case 5 -> 31;
            case 6 -> 16;
            case 7 -> 35;
            case 8 -> 56;
            case 9 -> 60;
            case 10 -> 17;
            case 11 -> 61;
            case 12 -> 37;
            case 13 -> 10;
            case 14 -> 41;
            case 15 -> 32;
            case 16 -> 2;
            case 17 -> 0;
            case 18 -> 28;
            case 19 -> 26;
            case 20 -> 39;
            case 21 -> 7;
            case 22 -> 18;
            case 23 -> 9;
            case 24 -> 38;
            case 25 -> 21;
            case 26 -> 25;
            case 27 -> 50;
            case 28 -> 13;
            case 29 -> 57;
            case 30 -> 55;
            case 31 -> 27;
            case 32 -> 43;
            case 33 -> 29;
            case 34 -> 23;
            case 35 -> 33;
            case 36 -> 5;
            case 37 -> 58;
            case 38 -> 1;
            case 39 -> 34;
            case 40 -> 12;
            case 41 -> 59;
            case 42 -> 42;
            case 43 -> 47;
            case 44 -> 45;
            case 45 -> 63;
            case 46 -> 48;
            case 47 -> 22;
            case 48 -> 62;
            case 49 -> 51;
            case 50 -> 20;
            case 51 -> 53;
            case 52 -> 15;
            case 53 -> 40;
            case 54 -> 30;
            case 55 -> 11;
            case 56 -> 54;
            case 57 -> 49;
            case 58 -> 4;
            case 59 -> 19;
            case 60 -> 3;
            case 61 -> 24;
            case 62 -> 36;
            default -> 52;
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
        StringUtilsUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_937() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0004j\u000f\u00139%\u0018p\rO#1\bsF^'9\u000ev\u001c\u0013\"=\u001btF\u04a8";
        objectArray[1] = "r\u0006a\u0015dp~\u000e`^-xb\u0006b\u0015Il~\u0007IWfrt\u0007x";
        objectArray[2] = "q7h\u0016\u0014#m-jJ\u000e7}.![\n?{+{\u0016\u000f;n)!\u0444";
        objectArray[3] = "^,A\u001ds]R$@V:UN,B\u001d^AR-cQ~W^7";
        objectArray[4] = "+~3\u001cVW q\"S7Y+z&\t";
        objectArray[5] = "`\u0016\u001e\u001bvhl\u0002@|\u053b\u00149J\u001b@quk\f\u001e\u0000\u0011-y\u000eE\u0017o)aH\u001a|";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u0014jmu*\tF,h5J\u0007@,\u001f2\b\u0013J6\u0011#(\u0005F,Vs&\u0001S/.8-\u0007BP";
    }

    private static Class calcClass_839(long l, long l2) {
        Class<?> clazz = null;
        int n = StringUtilsUtil2.calcInt_1159(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringUtilsUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2517(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2518(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2519(long l, long l2) {
        int n = StringUtilsUtil2.calcInt_1159(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringUtilsUtil2.calcClass_839(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringUtilsUtil2.calcClass_839(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringUtilsUtil2.calcField_2517(clazz3, string2, clazz2)) != null) {
                    StringUtilsUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringUtilsUtil2.calcField_2518(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringUtilsUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringUtilsUtil2.calcClass_839(285240558506599L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2517(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2518(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2519(long l, long l2) {
        int n = StringUtilsUtil2.calcInt_1159(l, l2);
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
                clazz3 = StringUtilsUtil2.calcClass_839(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringUtilsUtil2.calcClass_839(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringUtilsUtil2.calcMethod_2517(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringUtilsUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringUtilsUtil2.calcClass_839(285240558506599L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringUtilsUtil2.calcMethod_2518(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringUtilsUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringUtilsUtil2.calcClass_839(285240558506599L, 0L);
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

    private static MethodHandle calcMethodHandle_839(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == 'T' || c == 'p' || c == '\u00f5') {
                field = StringUtilsUtil2.calcField_2519(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringUtilsUtil2.calcMethod_2519(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1171(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringUtilsUtil2.calcMethodHandle_839(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1333(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringUtilsUtil2.class, "calcObject_1171", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

