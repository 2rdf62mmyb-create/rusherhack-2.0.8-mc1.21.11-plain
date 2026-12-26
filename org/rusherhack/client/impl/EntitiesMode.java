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

public final class EntitiesMode
extends Enum<EntitiesMode> {
    public static final /* enum */ EntitiesMode CIRCLE;
    public static final /* enum */ EntitiesMode DIRECTION;
    public static final /* enum */ EntitiesMode OFF;
    private static final /* synthetic */ EntitiesMode[] CONST_3205;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static EntitiesMode valueOf(String string) {
        long l = longValue ^ 0x281F0D59E12DL;
        return Enum.valueOf(EntitiesMode.class, string);
    }

    public static EntitiesMode[] values() {
        long l = longValue ^ 0x4DC2FE50F820L;
        return (EntitiesMode[])CONST_3205.clone();
    }

    private static /* synthetic */ EntitiesMode[] getEntitiesModeArray() {
        long l = longValue ^ 0x2B0558CD5C4FL;
        EntitiesMode[] entitiesModeArray = new EntitiesMode[3];
        entitiesModeArray[3 ^ 3] = OFF;
        entitiesModeArray[3 & 5] = CIRCLE;
        entitiesModeArray[2] = DIRECTION;
        return entitiesModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7798979678131569163L, -5140263878932389266L, MethodHandles.lookup().lookupClass()).calcLong_10(169195398961805L);
        long l = longValue ^ 0x7C16A3DD26DEL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        EntitiesMode.doVoid_868();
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
        String string = "'\u0010Zd#|C\u001a\u0010r=x\u00f1\u0094m\u00aa\u0011\u001d\u00927J\u00f7\u0098\u008d\u00d3\b\u0087}\u00ff\u00ady~\u0095\u00c4";
        int n2 = "'\u0010Zd#|C\u001a\u0010r=x\u00f1\u0094m\u00aa\u0011\u001d\u00927J\u00f7\u0098\u008d\u00d3\b\u0087}\u00ff\u00ady~\u0095\u00c4".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EntitiesMode.calcString_852(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new EntitiesMode();
                CIRCLE = new EntitiesMode();
                DIRECTION = new EntitiesMode();
                CONST_3205 = EntitiesMode.getEntitiesModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private EntitiesMode() {
        int n2 = n;
        EntitiesMode entitiesMode = this;
    }

    private static String calcString_852(byte[] byArray) {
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

    private static int calcInt_1069(long l, long l2) {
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
            case 1 -> 22;
            case 2 -> 59;
            case 3 -> 13;
            case 4 -> 60;
            case 5 -> 27;
            case 6 -> 15;
            case 7 -> 5;
            case 8 -> 61;
            case 9 -> 47;
            case 10 -> 33;
            case 11 -> 11;
            case 12 -> 31;
            case 13 -> 36;
            case 14 -> 42;
            case 15 -> 17;
            case 16 -> 45;
            case 17 -> 38;
            case 18 -> 25;
            case 19 -> 57;
            case 20 -> 35;
            case 21 -> 52;
            case 22 -> 53;
            case 23 -> 12;
            case 24 -> 20;
            case 25 -> 39;
            case 26 -> 7;
            case 27 -> 4;
            case 28 -> 18;
            case 29 -> 16;
            case 30 -> 10;
            case 31 -> 50;
            case 32 -> 26;
            case 33 -> 58;
            case 34 -> 51;
            case 35 -> 56;
            case 36 -> 48;
            case 37 -> 55;
            case 38 -> 1;
            case 39 -> 49;
            case 40 -> 34;
            case 41 -> 62;
            case 42 -> 46;
            case 43 -> 30;
            case 44 -> 6;
            case 45 -> 54;
            case 46 -> 32;
            case 47 -> 29;
            case 48 -> 0;
            case 49 -> 23;
            case 50 -> 14;
            case 51 -> 43;
            case 52 -> 9;
            case 53 -> 8;
            case 54 -> 40;
            case 55 -> 28;
            case 56 -> 21;
            case 57 -> 3;
            case 58 -> 37;
            case 59 -> 44;
            case 60 -> 63;
            case 61 -> 2;
            case 62 -> 24;
            default -> 41;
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
        EntitiesMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_868() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001e\u000bF\u007fdV\u0002\u0011D#~B\u0012\u0012\u000f2zJ\u0014\u0017U\u007f\u007fN\u0001\u0015\u000f\u047a";
        objectArray[1] = "\fk\u001cx\t\u0004\u0007d\r7b\u0006\u0013g";
        objectArray[2] = "\t\u0000,j\u0005W\u0002\u000f=%hW\u0002\u0012)";
        objectArray[3] = "R)0\u000f}sY&!@\u0000kJ!(\t";
        objectArray[4] = "U\u001e\u001cyKgI\u0004\u001e%QsY\u0007U4U{_\u0002\u000fyP\u007fJ\u0000U%\\|^\t\ty\u0518";
        objectArray[5] = "wdx\u0014S ^]d\u000eQ|DIt\r\u001am@Ar\b@ EEg\n\u001a\u0425\u0017";
        objectArray[6] = "\u0001\u0012}z'\u0011\u001d\b\u007f&=\u0005\r\u000b479\r\u000b\u000enz4\u0014\u0007N|14\u0010\u001b\u0012\u007fz6\u000b\u0003\r{:1J\u000f\u0012}z\u0017\b\u0001\u0003q\u00060\u0002\u000b\u0012\u007f:6\u0001";
        objectArray[7] = "l\b@>JzE1\\$H&_%L'\u00037[-J\"Yz^)_ \u0003\u047f\f";
        objectArray[8] = "\bk0M3[\u0003d!\u0002RU\bo%X";
        objectArray[9] = "t\rE\u0003:p$\u0019^eJ^\u001f-{(\u0001..\u001cY^n~:\u0007";
        objectArray[10] = "7JI\u0005r^g^Rc\u0005p\\lx?\bv@!\u0002\b3W=NR\u001c(";
        objectArray[11] = "Lh0O\t\u0016Vllp\u001c\u001cX/b7\fu\u0005\"q\f\bOM>q\u0014bO\u0002.2\u001b\r\u0016C8\u007fp\u0012O\u0003md\u0013\bK_R";
        objectArray[12] = "\u00179\u0013((dG-\bN\u01c0\u000b\u001a#\n-m6\u001e3\u0002/";
        objectArray[13] = "\u001dR,\ne\u000bMF7l\u0019*b9g\u0007$\u0002\u0017V7\u0013?";
        objectArray[14] = "D\nFfoD\u0005RO?\u0011\u01d5\u007f\nA#,R\u0010S\u00005a9E\u000e\u0003bzV\u001cO\u0015/\u0011";
        objectArray[15] = "\u001d{n+\u000f=MouM\u00d8R\u0010aw.Jo\u0014q\u007f,4";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "sNC!+).\u0014\u001b<VlO\u0010\u00191k+ IX'&@u\u0014[p=/,UM=V";
    }

    private static Class calcClass_771(long l, long l2) {
        Class<?> clazz = null;
        int n = EntitiesMode.calcInt_1069(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntitiesMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2313(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2314(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2315(long l, long l2) {
        int n = EntitiesMode.calcInt_1069(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EntitiesMode.calcClass_771(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntitiesMode.calcClass_771(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntitiesMode.calcField_2313(clazz3, string2, clazz2)) != null) {
                    EntitiesMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntitiesMode.calcField_2314(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntitiesMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntitiesMode.calcClass_771(572761004698738L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2313(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2314(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2315(long l, long l2) {
        int n = EntitiesMode.calcInt_1069(l, l2);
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
                clazz3 = EntitiesMode.calcClass_771(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntitiesMode.calcClass_771(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntitiesMode.calcMethod_2313(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntitiesMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntitiesMode.calcClass_771(572761004698738L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntitiesMode.calcMethod_2314(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntitiesMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntitiesMode.calcClass_771(572761004698738L, 0L);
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

    private static MethodHandle calcMethodHandle_771(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'D' || c == 'T' || c == '\u00c9' || c == '\u00db') {
                field = EntitiesMode.calcField_2315(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntitiesMode.calcMethod_2315(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1074(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntitiesMode.calcMethodHandle_771(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1224(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntitiesMode.class, "calcObject_1074", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

