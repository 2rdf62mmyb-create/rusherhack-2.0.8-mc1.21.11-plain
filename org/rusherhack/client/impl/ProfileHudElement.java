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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ProfileHudElement
extends TextHudElement {
    private static final long longValue = VectorUtil.calcUtil3_2(-3823460574384643003L, -4400920906948017105L, MethodHandles.lookup().lookupClass()).calcLong_10(103928471878057L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getText() {
        long l = longValue ^ 0x3C3FA9599D15L;
        return JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getString();
    }

    public ProfileHudElement() {
        long l = longValue ^ 0x3CC7C956EB2DL;
        long cfr_ignored_0 = 0x3E909E6486C664DDL ^ l;
        ProfileHudElement profileHudElement = this;
        long cfr_ignored_1 = 0x2838683D1492A233L ^ l;
        super("Profile");
        profileHudElement.setDescription(EnchantReference.calcString_21("\u0011T.T!E'UbR-_$X%\u00112C-W+]'"));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[12];
        listOfString_2 = new String[12];
        ProfileHudElement.doVoid_980();
        map = new HashMap(13);
        long l = longValue ^ 0x627E79F94C16L;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "=\u001787\u00a8Vk\u00b5'W\u0099\u00d2\u0093\u0010\u00e8,\u00bb\u00e2\u00c2\b\u00bb/\u00bc\u009c\u00a8\u00e2\u0015\u00fa,\u00e1f\u00ab\u00d1\u000f\u0019\u0097\u00e5\">\u009d\u0010\u001a;\u0003\u001b\u0088_\u009aw6\u00d5\u00da\u00b8;\u00ce\u0096\u00e7";
        int n2 = "=\u001787\u00a8Vk\u00b5'W\u0099\u00d2\u0093\u0010\u00e8,\u00bb\u00e2\u00c2\b\u00bb/\u00bc\u009c\u00a8\u00e2\u0015\u00fa,\u00e1f\u00ab\u00d1\u000f\u0019\u0097\u00e5\">\u009d\u0010\u001a;\u0003\u001b\u0088_\u009aw6\u00d5\u00da\u00b8;\u00ce\u0096\u00e7".length();
        int n3 = 40;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ProfileHudElement.calcString_991(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ProfileHudElement.listOfString_2[4] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_991(byte[] byArray) {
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

    private static String calcString_992(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x58C2;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            ProfileHudElement.listOfString_1[n2] = ProfileHudElement.calcString_991(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1227(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ProfileHudElement.calcString_992(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1399(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1220(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 12;
            case 2 -> 44;
            case 3 -> 0;
            case 4 -> 14;
            case 5 -> 29;
            case 6 -> 10;
            case 7 -> 9;
            case 8 -> 50;
            case 9 -> 17;
            case 10 -> 38;
            case 11 -> 27;
            case 12 -> 3;
            case 13 -> 48;
            case 14 -> 35;
            case 15 -> 63;
            case 16 -> 40;
            case 17 -> 45;
            case 18 -> 24;
            case 19 -> 13;
            case 20 -> 52;
            case 21 -> 22;
            case 22 -> 31;
            case 23 -> 7;
            case 24 -> 60;
            case 25 -> 23;
            case 26 -> 26;
            case 27 -> 15;
            case 28 -> 62;
            case 29 -> 36;
            case 30 -> 46;
            case 31 -> 2;
            case 32 -> 8;
            case 33 -> 5;
            case 34 -> 34;
            case 35 -> 57;
            case 36 -> 11;
            case 37 -> 58;
            case 38 -> 59;
            case 39 -> 37;
            case 40 -> 42;
            case 41 -> 43;
            case 42 -> 6;
            case 43 -> 41;
            case 44 -> 33;
            case 45 -> 32;
            case 46 -> 53;
            case 47 -> 21;
            case 48 -> 20;
            case 49 -> 54;
            case 50 -> 4;
            case 51 -> 51;
            case 52 -> 55;
            case 53 -> 16;
            case 54 -> 49;
            case 55 -> 18;
            case 56 -> 61;
            case 57 -> 30;
            case 58 -> 19;
            case 59 -> 1;
            case 60 -> 28;
            case 61 -> 56;
            case 62 -> 39;
            default -> 47;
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
        ProfileHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_980() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002>R+W\u0016\u001e$PwM\u0002\u000e'\u001bfI\n\b\"A+\u047a";
        objectArray[1] = "\u00121[E\u0006\u0007\u000e+Y\u0019\u001c\u0013\u001e(\u0012\b\u0018\u001b\u0018-HE\u001d\u001f\r/\u0012\u02ea";
        objectArray[2] = "5I\u0019\"FH>F\bm;P-A\u0001$";
        objectArray[3] = "W\u0007%\u0016?\tK\u001d'J%\u001d[\u001el[!\u0015]\u001b6\u0016,\fQ[$],\bM\u0007'\u0016%\t\\[\nM)9T\u0010/]#\b";
        objectArray[4] = Void.TYPE;
        ProfileHudElement.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "B$]x\u0015k^>_$\u000f\u007fN=\u00145\u000bwH8Nx\u0006nDx\\3\u0006jX$_x\u0004q@;[8\u00030L$]x\"pN>[8\u0013LH0_$\u0002pN3";
        objectArray[6] = "h@H$L^cOYk-PhD]1";
        objectArray[7] = "Q]\u0012^\u0006vATU`\u015b\t\u0003\\\u0004\u0010Eg\u0001K\n\u001f9";
        objectArray[8] = "ijNAD\u0015yc\t\u007f\u03b3jijNAD\u0015yc\t";
        objectArray[9] = "\u0015[68oN\u0015R~i\u0001SBH\u00039zCUU7(`OI4v-a\u0015K\u000fs.=E/\u000e=hhLK_&:f(";
        objectArray[10] = "i\u0013>!p:k\u00040.\f\u0473P@.110kE-maT";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "l3a\u0019\t{kg;\twjWo#\u000bJ\"lj W\u001aFn/:V\u0013}k,f\u0006w";
    }

    private static Class calcClass_879(long l, long l2) {
        Class<?> clazz = null;
        int n = ProfileHudElement.calcInt_1220(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ProfileHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2637(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2638(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2639(long l, long l2) {
        int n = ProfileHudElement.calcInt_1220(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ProfileHudElement.calcClass_879(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ProfileHudElement.calcClass_879(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ProfileHudElement.calcField_2637(clazz3, string2, clazz2)) != null) {
                    ProfileHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ProfileHudElement.calcField_2638(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ProfileHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ProfileHudElement.calcClass_879(476209531683283L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2637(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2638(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2639(long l, long l2) {
        int n = ProfileHudElement.calcInt_1220(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = ProfileHudElement.calcClass_879(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ProfileHudElement.calcClass_879(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ProfileHudElement.calcMethod_2637(clazz, string, clazz2, n2, classArray2)) != null) {
                        ProfileHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ProfileHudElement.calcClass_879(476209531683283L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ProfileHudElement.calcMethod_2638(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ProfileHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ProfileHudElement.calcClass_879(476209531683283L, 0L);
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

    private static MethodHandle calcMethodHandle_879(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'Y' || c == '\u00d2' || c == 's') {
                field = ProfileHudElement.calcField_2639(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ProfileHudElement.calcMethod_2639(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'a' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1228(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ProfileHudElement.calcMethodHandle_879(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1400(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ProfileHudElement.class, "calcObject_1227", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(ProfileHudElement.class, "calcObject_1228", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

