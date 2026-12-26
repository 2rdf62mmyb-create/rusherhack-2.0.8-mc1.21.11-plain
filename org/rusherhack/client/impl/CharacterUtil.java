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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CharacterUtil {
    private static String[] listOfString;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    public static String calcString_379(String string) {
        long l = longValue ^ 0x63250CB76F3AL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 5;
        int cfr_ignored_0 = 5 << 3 ^ 5;
        int n4 = n2;
        int n5 = 2 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static void setStringArray_11(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_11() {
        return listOfString;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-4507559514418764122L, -6343372808411049232L, MethodHandles.lookup().lookupClass()).calcLong_10(177718590212147L);
        long l = longValue ^ 0x55CFB456EC9CL;
        listOfObject = new Object[14];
        listOfString_1 = new String[14];
        CharacterUtil.doVoid_507();
        if (CharacterUtil.getStringArray_11() == null) {
            CharacterUtil.setStringArray_11(new String[3]);
        }
    }

    private static IdentifierException calcclass_151_236(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_575(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 13;
            case 2 -> 5;
            case 3 -> 23;
            case 4 -> 54;
            case 5 -> 14;
            case 6 -> 57;
            case 7 -> 60;
            case 8 -> 41;
            case 9 -> 25;
            case 10 -> 16;
            case 11 -> 36;
            case 12 -> 8;
            case 13 -> 3;
            case 14 -> 39;
            case 15 -> 45;
            case 16 -> 56;
            case 17 -> 4;
            case 18 -> 7;
            case 19 -> 27;
            case 20 -> 37;
            case 21 -> 26;
            case 22 -> 31;
            case 23 -> 50;
            case 24 -> 49;
            case 25 -> 10;
            case 26 -> 52;
            case 27 -> 61;
            case 28 -> 55;
            case 29 -> 0;
            case 30 -> 40;
            case 31 -> 17;
            case 32 -> 6;
            case 33 -> 1;
            case 34 -> 34;
            case 35 -> 38;
            case 36 -> 19;
            case 37 -> 12;
            case 38 -> 43;
            case 39 -> 51;
            case 40 -> 42;
            case 41 -> 29;
            case 42 -> 2;
            case 43 -> 62;
            case 44 -> 33;
            case 45 -> 21;
            case 46 -> 63;
            case 47 -> 46;
            case 48 -> 59;
            case 49 -> 20;
            case 50 -> 35;
            case 51 -> 53;
            case 52 -> 9;
            case 53 -> 48;
            case 54 -> 47;
            case 55 -> 22;
            case 56 -> 11;
            case 57 -> 15;
            case 58 -> 44;
            case 59 -> 24;
            case 60 -> 32;
            case 61 -> 30;
            case 62 -> 18;
            default -> 58;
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
        CharacterUtil.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_507() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">:\"{A*5534<2&2:}";
        objectArray[1] = Integer.TYPE;
        CharacterUtil.listOfString_1[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        CharacterUtil.listOfString_1[2] = "java/lang/Character";
        objectArray[3] = ";Lp,*M'Vrp0Y7U9a4Q1Pc,1U$R9\u017e";
        objectArray[4] = "r&E1l7r&Rm`8hmRs`-o\u001c\u0000*0";
        objectArray[5] = "<\u001bZD`lI;QKq#4#BLxj\\";
        objectArray[6] = "yY5Z_~\fy>UN1qa-RGx\u0019";
        objectArray[7] = Void.TYPE;
        CharacterUtil.listOfString_1[7] = "java/lang/Void";
        objectArray[8] = " SgfS[+\\v)2U Wrs";
        objectArray[9] = "GJ\u0006E\u001a\u0017\u0011\u001b\u001e,\u0013\u0017H]%PxNJ\u0019\tP\u0007\u0006DA\b,A\u0013J\u001c\u001c\u0010DN\u0019\u001al";
        objectArray[10] = "F*\u0007(T\u0006\u0010{\u001fAR\u000bF(\u0011!6_Ky\b=I\u0017E!\tA";
        objectArray[11] = "TOe-*CW\rzqJ\u0149nLmp3\u001dT\u0002i.$#";
        objectArray[12] = "UV\".N\u007fV\u0014=r.\u03d9oU*sW!U\u001b.-@\u001fR\u0002<p@a\u0003\u0007  .";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "?$\u0016,R\u0014<f\tp2\u001d\u0005 H3H\u0013hv\u001e'Ot> \t3U\u0019hv\u001d42";
    }

    private static Class calcClass_444(long l, long l2) {
        Class<?> clazz = null;
        int n = CharacterUtil.calcInt_575(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CharacterUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1332(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1333(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1334(long l, long l2) {
        int n = CharacterUtil.calcInt_575(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = CharacterUtil.calcClass_444(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CharacterUtil.calcClass_444(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CharacterUtil.calcField_1332(clazz3, string2, clazz2)) != null) {
                    CharacterUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CharacterUtil.calcField_1333(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CharacterUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CharacterUtil.calcClass_444(605954207386448L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1332(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1333(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1334(long l, long l2) {
        int n = CharacterUtil.calcInt_575(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = CharacterUtil.calcClass_444(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CharacterUtil.calcClass_444(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CharacterUtil.calcMethod_1332(clazz, string, clazz2, n2, classArray2)) != null) {
                        CharacterUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CharacterUtil.calcClass_444(605954207386448L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CharacterUtil.calcMethod_1333(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CharacterUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CharacterUtil.calcClass_444(605954207386448L, 0L);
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

    private static MethodHandle calcMethodHandle_444(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == 'A' || c == 'D' || c == '\u00a2') {
                field = CharacterUtil.calcField_1334(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CharacterUtil.calcMethod_1334(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_576(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CharacterUtil.calcMethodHandle_444(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_641(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CharacterUtil.class, "calcObject_576", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

