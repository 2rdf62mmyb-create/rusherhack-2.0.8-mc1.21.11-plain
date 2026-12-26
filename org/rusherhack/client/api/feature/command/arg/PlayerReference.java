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
import net.minecraft.client.multiplayer.PlayerInfo;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class PlayerReference
extends Record {
    private final String string;
    @Nullable
    private final net.minecraft.client.multiplayer.PlayerInfo net.minecraft.client.multiplayer.PlayerInfo;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public String name() {
        long l = longValue ^ 0x7A00984D339L;
        return this.string;
    }

    public PlayerReference(String string, @Nullable net.minecraft.client.multiplayer.PlayerInfo object) {
        PlayerReference playerReference = playerReference2;
        PlayerReference playerReference2 = object;
        Object object2 = object = playerReference;
        object2.string = string;
        object2.net.minecraft.client.multiplayer.PlayerInfo = playerReference2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{PlayerReference.class, "\u03e1;\u041c", "string", "net.minecraft.client.multiplayer.PlayerInfo"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{PlayerReference.class, "\u03e1;\u041c", "string", "net.minecraft.client.multiplayer.PlayerInfo"}, this);
    }

    @Nullable
    public net.minecraft.client.multiplayer.PlayerInfo playerInfo() {
        long l = longValue ^ 0x2D8E60F96E7L;
        return this.net.minecraft.client.multiplayer.PlayerInfo;
    }

    public static String calcString_23(String string) {
        long l = longValue ^ 0x168E182E752L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 5 << (2 ^ 3);
        int cfr_ignored_0 = 5 << 4;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 3 << (4 ^ 5);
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
    public final boolean equals(Object object) {
        PlayerReference playerReference = object2;
        Object object2 = object;
        object = playerReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{PlayerReference.class, "\u03e1;\u041c", "string", "net.minecraft.client.multiplayer.PlayerInfo"}, object, object2);
    }

    public static void setInt_3(int n) {
        intValue = n;
    }

    public static int getInt_6() {
        return intValue;
    }

    public static int getInt_7() {
        boolean bl = false;
        return 47;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7535011552129811914L, -115912342724551730L, MethodHandles.lookup().lookupClass()).calcLong_10(8415073773794L);
        long l = longValue ^ 0x526E77A3AA7BL;
        listOfObject = new Object[15];
        listOfString = new String[15];
        PlayerReference.doVoid_69();
    }

    private static IdentifierException calcclass_151_29(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_69(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 11;
            case 2 -> 49;
            case 3 -> 12;
            case 4 -> 38;
            case 5 -> 46;
            case 6 -> 7;
            case 7 -> 0;
            case 8 -> 6;
            case 9 -> 44;
            case 10 -> 45;
            case 11 -> 20;
            case 12 -> 50;
            case 13 -> 5;
            case 14 -> 14;
            case 15 -> 15;
            case 16 -> 48;
            case 17 -> 58;
            case 18 -> 23;
            case 19 -> 18;
            case 20 -> 3;
            case 21 -> 9;
            case 22 -> 22;
            case 23 -> 31;
            case 24 -> 25;
            case 25 -> 57;
            case 26 -> 17;
            case 27 -> 30;
            case 28 -> 39;
            case 29 -> 53;
            case 30 -> 16;
            case 31 -> 19;
            case 32 -> 63;
            case 33 -> 40;
            case 34 -> 8;
            case 35 -> 29;
            case 36 -> 2;
            case 37 -> 60;
            case 38 -> 33;
            case 39 -> 61;
            case 40 -> 55;
            case 41 -> 24;
            case 42 -> 13;
            case 43 -> 34;
            case 44 -> 36;
            case 45 -> 27;
            case 46 -> 21;
            case 47 -> 42;
            case 48 -> 10;
            case 49 -> 37;
            case 50 -> 1;
            case 51 -> 26;
            case 52 -> 41;
            case 53 -> 28;
            case 54 -> 35;
            case 55 -> 52;
            case 56 -> 56;
            case 57 -> 32;
            case 58 -> 4;
            case 59 -> 51;
            case 60 -> 62;
            case 61 -> 54;
            case 62 -> 47;
            default -> 43;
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
        PlayerReference.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_69() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "umY\u0004w?~bHK\n'meA\u0002";
        objectArray[1] = Integer.TYPE;
        PlayerReference.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        PlayerReference.listOfString[2] = "java/lang/Character";
        objectArray[3] = "l5\u0011G<vp/\u0013\u001b&b`,X\n\"jf)\u0002G/sji\u0010\f/wv5\u0013G-ln*\u0017\u0007*-b5\u0011G\u001eob>\u0013\u001b\u001cfe\"\u0004\f `f";
        objectArray[4] = "e/\u0001I\u0017\be/\u0016\u0015\u001b\u0007\u007fd\u0016\u000b\u001b\u0012x\u0015DRK";
        objectArray[5] = Void.TYPE;
        PlayerReference.listOfString[5] = "java/lang/Void";
        objectArray[6] = "|q,c\u001a;|q;?\u00164f:;!\u0016!aKnyG";
        objectArray[7] = "E\u000ef\u0019\rkN\u0001wVleE\ns\f";
        objectArray[8] = "\u001czP\u0005{\u0004Z%\u0002B\n\b&!\tG0\u001dO}AB0a\u001d*\u0003Gv\bAb\u0006G\n";
        objectArray[9] = "|r\u007fB\u0005D:--\u0005t\u0429Fbh\u0006KK>))\u0007t\u001a4h(\u000b\u0012\u0010&n-:";
        objectArray[10] = "UIF\u0001X:\u0005B\n{\u000e0QB1\u0007e F\u0004G\u0011\u001dk\u0007\u0005xB\u00194\u0000\u0004\u001d\n^ ^8";
        objectArray[11] = "a\u001fM=T{1\u0014\u0001G\r|j\u0001\u000f'iarRL-\u0011*3Ss";
        objectArray[12] = "k\u001e\\\u0002CR-A\u000eE2\u03deQ\u0013DDH\n;CO\b";
        objectArray[13] = "^%p\u0010\u0017u\u0018z\"Wf\u0404dye\u0013XbYy \u0004\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "M\u0012;\bB%\u000bMiO3\u0397w\u0002,L\f*\u000fImM3";
    }

    private static Class calcClass_69(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerReference.calcInt_69(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerReference.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_207(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_208(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_209(long l, long l2) {
        int n = PlayerReference.calcInt_69(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerReference.calcClass_69(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerReference.calcClass_69(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerReference.calcField_207(clazz3, string2, clazz2)) != null) {
                    PlayerReference.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerReference.calcField_208(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerReference.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerReference.calcClass_69(544336243256122L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_207(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_208(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_209(long l, long l2) {
        int n = PlayerReference.calcInt_69(l, l2);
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
                clazz3 = PlayerReference.calcClass_69(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerReference.calcClass_69(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerReference.calcMethod_207(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerReference.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerReference.calcClass_69(544336243256122L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerReference.calcMethod_208(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerReference.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerReference.calcClass_69(544336243256122L, 0L);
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

    private static MethodHandle calcMethodHandle_69(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'x' || c == 'J' || c == 'X' || c == '\u00e7') {
                field = PlayerReference.calcField_209(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerReference.calcMethod_209(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_76(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerReference.calcMethodHandle_69(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_76(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerReference.class, "calcObject_76", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

