/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ItemReference
extends Record {
    private final String string;
    private final Item[] listOfclass_1792;
    private static final long longValue = VectorUtil.calcUtil3_2(8109755582562217131L, 2120121677978887514L, MethodHandles.lookup().lookupClass()).calcLong_10(226797828194610L);
    private static final Object[] listOfObject = new Object[12];
    private static final String[] listOfString = new String[12];

    public ItemReference(Item[] class_1792Array, String object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        Object object3 = object = itemReference;
        ((Record)object)();
        ((ItemReference)object3).listOfclass_1792 = class_1792Array;
        ((ItemReference)object3).string = object2;
    }

    public ItemReference(Item object) {
        ItemReference itemReference = itemReference2;
        ItemReference itemReference2 = object;
        object = itemReference;
        Item[] class_1792Array = new Item[4 ^ 5];
        class_1792Array[3 >> 2] = itemReference2;
        super(class_1792Array, itemReference2.method_7876());
    }

    public Item[] items() {
        long l = longValue ^ 0x79195F317145L;
        return this.listOfclass_1792;
    }

    @Override
    public final boolean equals(Object object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        object = itemReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ItemReference.class, "\u00ea;D", "listOfclass_1792", "string"}, object, object2);
    }

    public static String calcString_22(String string) {
        long l = longValue ^ 0x6E6BA4E4FD5L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = 5 << 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 ^ 5) << (3 >> 1);
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 3 << (2 ^ 3);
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

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ItemReference.class, "\u00ea;D", "listOfclass_1792", "string"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ItemReference.class, "\u00ea;D", "listOfclass_1792", "string"}, this);
    }

    public String description() {
        long l = longValue ^ 0x2F1520774429L;
        return this.string;
    }

    static {
        ItemReference.doVoid_68();
    }

    private static IdentifierException calcclass_151_28(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_68(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 34;
            case 2 -> 47;
            case 3 -> 52;
            case 4 -> 58;
            case 5 -> 29;
            case 6 -> 25;
            case 7 -> 10;
            case 8 -> 11;
            case 9 -> 46;
            case 10 -> 53;
            case 11 -> 27;
            case 12 -> 26;
            case 13 -> 38;
            case 14 -> 35;
            case 15 -> 20;
            case 16 -> 45;
            case 17 -> 13;
            case 18 -> 1;
            case 19 -> 49;
            case 20 -> 62;
            case 21 -> 63;
            case 22 -> 59;
            case 23 -> 51;
            case 24 -> 16;
            case 25 -> 30;
            case 26 -> 44;
            case 27 -> 41;
            case 28 -> 7;
            case 29 -> 14;
            case 30 -> 36;
            case 31 -> 56;
            case 32 -> 12;
            case 33 -> 0;
            case 34 -> 50;
            case 35 -> 55;
            case 36 -> 40;
            case 37 -> 2;
            case 38 -> 43;
            case 39 -> 61;
            case 40 -> 57;
            case 41 -> 33;
            case 42 -> 32;
            case 43 -> 28;
            case 44 -> 22;
            case 45 -> 18;
            case 46 -> 23;
            case 47 -> 15;
            case 48 -> 3;
            case 49 -> 6;
            case 50 -> 21;
            case 51 -> 24;
            case 52 -> 39;
            case 53 -> 54;
            case 54 -> 31;
            case 55 -> 48;
            case 56 -> 37;
            case 57 -> 5;
            case 58 -> 17;
            case 59 -> 4;
            case 60 -> 42;
            case 61 -> 8;
            case 62 -> 9;
            default -> 19;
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
        ItemReference.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_68() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "X2\tFXoD(\u000b\u001aB{T+@\u000bFsR.\u001aFKj^n\b\rKnB2\u000bFIuZ-\u000f\u0006N4V2\tFcnR-<\rL\u007fE%\u0000\u000bO";
        objectArray[1] = "2cTUZ_2cC\tVP((C\u0017VE/Y\u0011N\u0006";
        objectArray[2] = "^<h\u0004ZcU3yK'{F4p\u0002";
        objectArray[3] = Integer.TYPE;
        ItemReference.listOfString[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        ItemReference.listOfString[4] = "java/lang/Character";
        objectArray[5] = "s\"\f&T@E\u0007\f&C\u001cI\b\u0016mC\u0002I\u001d\u0011\u001c\u0011Y\u0011\\Y";
        objectArray[6] = "\u001a\nr;h5\u0011\u0005ct\t;\u001a\u000eg.";
        objectArray[7] = ";m)<\u0016&3t-_NKzuk'@/hcn_V/3i4;D96\u0011";
        objectArray[8] = "j\nuAA=iWg\u00129)3\u0001qaEBi\u0005eIR+o\u001ajE9y9\u000e4\u0013X>c\u0013h(";
        objectArray[9] = "4+iRI]7v{\u00011F`/xGQ\"7$yZZK1;vV1";
        objectArray[10] = "w`&5*\u0019\u007fy\"V\u00f9t{%:5$M*pl=";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "<\u0017E61<4\u000eAULQ5\tA<x.6TSo";
    }

    private static Class calcClass_68(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemReference.calcInt_68(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemReference.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_204(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_205(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_206(long l, long l2) {
        int n = ItemReference.calcInt_68(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemReference.calcClass_68(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemReference.calcClass_68(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemReference.calcField_204(clazz3, string2, clazz2)) != null) {
                    ItemReference.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemReference.calcField_205(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemReference.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemReference.calcClass_68(492579640208104L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_204(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_205(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_206(long l, long l2) {
        int n = ItemReference.calcInt_68(l, l2);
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
                clazz3 = ItemReference.calcClass_68(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemReference.calcClass_68(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemReference.calcMethod_204(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemReference.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemReference.calcClass_68(492579640208104L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemReference.calcMethod_205(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemReference.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemReference.calcClass_68(492579640208104L, 0L);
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

    private static MethodHandle calcMethodHandle_68(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == '\u00a2' || c == 'H' || c == '\u00e6') {
                field = ItemReference.calcField_206(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemReference.calcMethod_206(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_75(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemReference.calcMethodHandle_68(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_75(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemReference.class, "calcObject_75", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

