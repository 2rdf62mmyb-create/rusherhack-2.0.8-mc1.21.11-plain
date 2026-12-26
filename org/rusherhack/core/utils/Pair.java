/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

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

public final class Pair<A, B> {
    private B object;
    private A object_1;
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public void setA(A object) {
        long l = longValue ^ 0x263AAC34B8F6L;
        Pair pair = pair2;
        Pair<A, B> pair2 = object;
        object = pair;
        ((Pair)object).object_1 = pair2;
    }

    public A getA() {
        long l = longValue ^ 0x62FEA3B4C21FL;
        return this.object_1;
    }

    public Pair(A a, B object) {
        long l = longValue ^ 0x2FFD306298C4L;
        Pair pair = pair2;
        Pair<A, B> pair2 = object;
        Object object2 = object = pair;
        ((Pair)object2).object_1 = a;
        ((Pair)object2).object = pair2;
    }

    public static String calcString_1249(String string) {
        long l = longValue ^ 0x756AE987F9B3L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 4 << (3 >> 1);
        int cfr_ignored_0 = 4 << 4 ^ (3 ^ 5) << (4 ^ 5);
        int n4 = n2;
        int n5 = 5 << 3 ^ (2 ^ 3);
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

    public B getB() {
        long l = longValue ^ 0x363F6CC2CFC1L;
        return this.object;
    }

    public void setB(B object) {
        long l = longValue ^ 0x77AE92A79D92L;
        Pair pair = pair2;
        Pair<A, B> pair2 = object;
        object = pair;
        ((Pair)object).object = pair2;
    }

    public static void setString(String string) {
        Pair.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-8098375781175402171L, 6118329158790692700L, MethodHandles.lookup().lookupClass()).calcLong_10(236048111089018L);
        long l = longValue ^ 0x205F424C4FF7L;
        listOfObject = new Object[14];
        listOfString = new String[14];
        Pair.doVoid_1210();
        if (Pair.getString() == null) {
            Pair.setString("HZdPIc");
        }
    }

    private static IdentifierException calcclass_151_584(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1503(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 41;
            case 2 -> 12;
            case 3 -> 15;
            case 4 -> 47;
            case 5 -> 55;
            case 6 -> 19;
            case 7 -> 36;
            case 8 -> 2;
            case 9 -> 32;
            case 10 -> 24;
            case 11 -> 39;
            case 12 -> 13;
            case 13 -> 20;
            case 14 -> 17;
            case 15 -> 7;
            case 16 -> 26;
            case 17 -> 37;
            case 18 -> 48;
            case 19 -> 0;
            case 20 -> 33;
            case 21 -> 57;
            case 22 -> 27;
            case 23 -> 31;
            case 24 -> 63;
            case 25 -> 25;
            case 26 -> 3;
            case 27 -> 61;
            case 28 -> 16;
            case 29 -> 51;
            case 30 -> 23;
            case 31 -> 28;
            case 32 -> 50;
            case 33 -> 45;
            case 34 -> 43;
            case 35 -> 6;
            case 36 -> 52;
            case 37 -> 35;
            case 38 -> 22;
            case 39 -> 18;
            case 40 -> 34;
            case 41 -> 11;
            case 42 -> 8;
            case 43 -> 62;
            case 44 -> 42;
            case 45 -> 44;
            case 46 -> 54;
            case 47 -> 56;
            case 48 -> 21;
            case 49 -> 1;
            case 50 -> 14;
            case 51 -> 30;
            case 52 -> 9;
            case 53 -> 53;
            case 54 -> 60;
            case 55 -> 38;
            case 56 -> 59;
            case 57 -> 29;
            case 58 -> 46;
            case 59 -> 5;
            case 60 -> 58;
            case 61 -> 10;
            case 62 -> 4;
            default -> 49;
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
        Pair.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1210() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Y,Q\u0015FHE6SI\\\\U5\u0018X[OSpCO]QEpfZ]O";
        objectArray[1] = "\u0010N9-\u007f2\u001bA(b\u001e<\u0010J,8";
        objectArray[2] = "\n:d3F`\u00015u|;x\u00122|5";
        objectArray[3] = Integer.TYPE;
        Pair.listOfString[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        Pair.listOfString[4] = "java/lang/Character";
        objectArray[5] = "/\u007f\"'E!/\u007f5{I.545eI;2Eg<\u0019";
        objectArray[6] = Void.TYPE;
        Pair.listOfString[6] = "java/lang/Void";
        objectArray[7] = "rn\u0003,\u0001qv?TQ\u055e\u0016/nWo\tru(\u0006!";
        objectArray[8] = "\u0001\u0011L<vi\u0005@\u001bA\u0449\u000e\\\u0011\u0018\u007f~j\u0006WI1";
        objectArray[9] = "'\u0013\u001aW\u0003\u001c \u0016N\u0017}\u0011~\u0003_#\u0001z$\u0007B\u0011\u0001Je\u001bF\n}Aw\n]\u0011\u0010@}\u0012Aj";
        objectArray[10] = "a79\fd\u0017f2mL\u001a\u00155(iMzqb#aJfA#?eQ\u001a";
        objectArray[11] = "\u0013dAbD$\u00175\u0016\u001f\u0434CN#\u0010\"W%I&Db)";
        objectArray[12] = "0m\u000f(\r\u001d4<XU\tzhk\f'\u001c\u001di6\ne`Fl>\u0013)\u0007G18QU";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "o\u000b#z\"lkZt\u0007\u018d\u000b2Lr:1m5I&zO7i\\|x6l2T}\u0007";
    }

    private static Class calcClass_1091(long l, long l2) {
        Class<?> clazz = null;
        int n = Pair.calcInt_1503(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Pair.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3273(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3274(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3275(long l, long l2) {
        int n = Pair.calcInt_1503(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Pair.calcClass_1091(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Pair.calcClass_1091(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Pair.calcField_3273(clazz3, string2, clazz2)) != null) {
                    Pair.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Pair.calcField_3274(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Pair.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Pair.calcClass_1091(118657771629153L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3273(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3274(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3275(long l, long l2) {
        int n = Pair.calcInt_1503(l, l2);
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
                clazz3 = Pair.calcClass_1091(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Pair.calcClass_1091(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Pair.calcMethod_3273(clazz, string, clazz2, n2, classArray2)) != null) {
                        Pair.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Pair.calcClass_1091(118657771629153L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Pair.calcMethod_3274(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Pair.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Pair.calcClass_1091(118657771629153L, 0L);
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

    private static MethodHandle calcMethodHandle_1091(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'f' || c == '\u00ff' || c == 'X' || c == 'J') {
                field = Pair.calcField_3275(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Pair.calcMethod_3275(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1522(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Pair.calcMethodHandle_1091(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1729(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Pair.class, "calcObject_1522", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

