/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.bind.key;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public interface IKey {
    public static final long longValue = VectorUtil.calcUtil3_2(5614226049495975372L, 7030665064403371418L, MethodHandles.lookup().lookupClass()).calcLong_10(175330975624871L);
    public static final Object[] listOfObject = new Object[5];
    public static final String[] listOfString = new String[5];

    default public String getDisplayLabel() {
        long l = longValue ^ 0x5A3DC94F745AL;
        return this.getLabel(5 >> 2);
    }

    public String getLabel(boolean var1);

    public boolean isKeyDown();

    static {
        IKey.doVoid_1143();
    }

    private static int calcInt_1432(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 50;
            case 2 -> 55;
            case 3 -> 45;
            case 4 -> 37;
            case 5 -> 44;
            case 6 -> 21;
            case 7 -> 61;
            case 8 -> 46;
            case 9 -> 18;
            case 10 -> 60;
            case 11 -> 10;
            case 12 -> 38;
            case 13 -> 52;
            case 14 -> 3;
            case 15 -> 24;
            case 16 -> 14;
            case 17 -> 34;
            case 18 -> 47;
            case 19 -> 1;
            case 20 -> 5;
            case 21 -> 31;
            case 22 -> 16;
            case 23 -> 57;
            case 24 -> 12;
            case 25 -> 20;
            case 26 -> 53;
            case 27 -> 0;
            case 28 -> 22;
            case 29 -> 19;
            case 30 -> 43;
            case 31 -> 42;
            case 32 -> 29;
            case 33 -> 58;
            case 34 -> 11;
            case 35 -> 28;
            case 36 -> 15;
            case 37 -> 33;
            case 38 -> 35;
            case 39 -> 27;
            case 40 -> 32;
            case 41 -> 7;
            case 42 -> 9;
            case 43 -> 40;
            case 44 -> 39;
            case 45 -> 36;
            case 46 -> 54;
            case 47 -> 25;
            case 48 -> 23;
            case 49 -> 56;
            case 50 -> 51;
            case 51 -> 62;
            case 52 -> 59;
            case 53 -> 48;
            case 54 -> 30;
            case 55 -> 2;
            case 56 -> 4;
            case 57 -> 13;
            case 58 -> 26;
            case 59 -> 49;
            case 60 -> 6;
            case 61 -> 17;
            case 62 -> 41;
            default -> 8;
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
        IKey.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1143() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0018NB0u3\u0004T@lo'\u0014W\u000b}h4\u0012\u0012Gwi\"YW@g)\u000f<Y\\";
        objectArray[1] = Boolean.TYPE;
        IKey.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "l6XJ)pg9I\u0005Tht>@L";
        objectArray[3] = "\u0013\u001a\u0014\u0002,'\u0018\u0015\u0005MM)\u0013\u001e\u0001\u0017";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "\u0014z\u0016W\u0013m\u0017y\u0017/\u001c<\u000e]\u0007E\u001e5r TJ\u0010(\u0016`Q\u001f\u0019QKg\nP\u0011k\u001b#^\u0013s";
    }

    private static Class calcClass_1024(long l, long l2) {
        Class<?> clazz = null;
        int n = IKey.calcInt_1432(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IKey.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3072(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3073(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3074(long l, long l2) {
        int n = IKey.calcInt_1432(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IKey.calcClass_1024(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IKey.calcClass_1024(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IKey.calcField_3072(clazz3, string2, clazz2)) != null) {
                    IKey.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IKey.calcField_3073(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IKey.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IKey.calcClass_1024(250619878818639L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3072(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3073(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3074(long l, long l2) {
        int n = IKey.calcInt_1432(l, l2);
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
                clazz3 = IKey.calcClass_1024(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IKey.calcClass_1024(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IKey.calcMethod_3072(clazz, string, clazz2, n2, classArray2)) != null) {
                        IKey.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IKey.calcClass_1024(250619878818639L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IKey.calcMethod_3073(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IKey.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IKey.calcClass_1024(250619878818639L, 0L);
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

    private static MethodHandle calcMethodHandle_1024(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e8' || c == '\u00a3' || c == 'A' || c == '\u00c3') {
                field = IKey.calcField_3074(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IKey.calcMethod_3074(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1438(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IKey.calcMethodHandle_1024(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1643(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IKey.class, "calcObject_1438", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

