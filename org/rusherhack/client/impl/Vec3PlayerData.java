/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Vec3PlayerData
extends Record {
    private final long longValue;
    private final Vec3 Vec3;
    private final Player Player;
    private final GameProfile gameProfile;
    private static final long longValue_1 = VectorUtil.calcUtil3_2(8779707243617271810L, 3114538564646939125L, MethodHandles.lookup().lookupClass()).calcLong_10(244549538417248L);
    private static final Object[] listOfObject = new Object[10];
    private static final String[] listOfString = new String[10];

    public long getLong_2() {
        long l = longValue_1 ^ 0x6AEBC911E98AL;
        return this.longValue;
    }

    public Vec3PlayerData(GameProfile gameProfile, Vec3 VanillaChestLoot, Player object, long l) {
        Vec3PlayerData vec3PlayerData = vec3PlayerData2;
        Vec3PlayerData vec3PlayerData2 = object;
        Object object2 = object = vec3PlayerData;
        Object object3 = object;
        object3.gameProfile = gameProfile;
        object3.Vec3 = VanillaChestLoot;
        object2.Player = vec3PlayerData2;
        object2.longValue = l;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Vec3PlayerData.class, "\u0372;\u03fa;\u0401;\u0389", "gameProfile", "Vec3", "Player", "longValue"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Vec3PlayerData.class, "\u0372;\u03fa;\u0401;\u0389", "gameProfile", "Vec3", "Player", "longValue"}, this);
    }

    public Vec3 getclass_243() {
        long l = longValue_1 ^ 0x6AB9AC9D77AFL;
        return this.Vec3;
    }

    @Override
    public final boolean equals(Object object) {
        Vec3PlayerData vec3PlayerData = object2;
        Object object2 = object;
        object = vec3PlayerData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Vec3PlayerData.class, "\u0372;\u03fa;\u0401;\u0389", "gameProfile", "Vec3", "Player", "longValue"}, object, object2);
    }

    public Player getclass_1657() {
        long l = longValue_1 ^ 0x7A7531E40F86L;
        Vec3PlayerData vec3PlayerData = this;
        return vec3PlayerData.Player;
    }

    public GameProfile getGameProfile() {
        long l = longValue_1 ^ 0x3CF8A5787E4AL;
        return this.gameProfile;
    }

    static {
        Vec3PlayerData.doVoid_953();
    }

    private static int calcInt_1181(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 22;
            case 2 -> 39;
            case 3 -> 2;
            case 4 -> 8;
            case 5 -> 58;
            case 6 -> 42;
            case 7 -> 33;
            case 8 -> 7;
            case 9 -> 49;
            case 10 -> 57;
            case 11 -> 11;
            case 12 -> 10;
            case 13 -> 37;
            case 14 -> 24;
            case 15 -> 56;
            case 16 -> 51;
            case 17 -> 50;
            case 18 -> 55;
            case 19 -> 21;
            case 20 -> 31;
            case 21 -> 60;
            case 22 -> 26;
            case 23 -> 15;
            case 24 -> 35;
            case 25 -> 43;
            case 26 -> 45;
            case 27 -> 27;
            case 28 -> 41;
            case 29 -> 13;
            case 30 -> 6;
            case 31 -> 30;
            case 32 -> 48;
            case 33 -> 46;
            case 34 -> 61;
            case 35 -> 23;
            case 36 -> 28;
            case 37 -> 40;
            case 38 -> 59;
            case 39 -> 54;
            case 40 -> 25;
            case 41 -> 14;
            case 42 -> 32;
            case 43 -> 34;
            case 44 -> 9;
            case 45 -> 44;
            case 46 -> 17;
            case 47 -> 29;
            case 48 -> 63;
            case 49 -> 18;
            case 50 -> 20;
            case 51 -> 38;
            case 52 -> 53;
            case 53 -> 52;
            case 54 -> 5;
            case 55 -> 3;
            case 56 -> 62;
            case 57 -> 36;
            case 58 -> 19;
            case 59 -> 1;
            case 60 -> 47;
            case 61 -> 12;
            case 62 -> 0;
            default -> 4;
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
        Vec3PlayerData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_953() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\u0007Gh 4\"\u001dE4: 2\u001e\u000e%>(4\u001bTh;,!\u0019\u000e\u04e8";
        objectArray[1] = "\u0007oZ`\tY\u0007oM<\u0005V\u001d$M\"\u0005C\u001aU\u001fxQ\u0007";
        objectArray[2] = "\u00161!A,\u0014\u001f?\"\bo\u001a\u0000*$\u0003(\u0019[\u0019-\u0002$+\u00071*\u0006-\u001e";
        objectArray[3] = Long.TYPE;
        Vec3PlayerData.listOfString[3] = "java/lang/Long";
        objectArray[4] = "IN \u0019&\u0003IN7E*\fS\u00057[*\u0019Ttf\u0003x";
        objectArray[5] = "c\u001d\u0007\u0014M\u0015h\u0012\u0016[,\u001bc\u0019\u0012\u0001";
        objectArray[6] = ":\u00135@|Z3Ur*\u039e6b\u00167K#X=\r$E";
        objectArray[7] = "c\u0010\u001fa\u0016sjVX\u000b\u0387\u001f;\u001d\u00076\tug\u000b\b1";
        objectArray[8] = "\f ?F9O\u0005fx,\u0453#We)N3[\u000e2\"\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "Hmn`u=A+)\n\u036cQ\u0013kcsu!Mojn";
    }

    private static Class calcClass_853(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3PlayerData.calcInt_1181(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3PlayerData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2559(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2560(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2561(long l, long l2) {
        int n = Vec3PlayerData.calcInt_1181(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3PlayerData.calcClass_853(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3PlayerData.calcClass_853(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3PlayerData.calcField_2559(clazz3, string2, clazz2)) != null) {
                    Vec3PlayerData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3PlayerData.calcField_2560(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3PlayerData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3PlayerData.calcClass_853(376219902955445L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2559(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2560(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2561(long l, long l2) {
        int n = Vec3PlayerData.calcInt_1181(l, l2);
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
                clazz3 = Vec3PlayerData.calcClass_853(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3PlayerData.calcClass_853(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3PlayerData.calcMethod_2559(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3PlayerData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3PlayerData.calcClass_853(376219902955445L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3PlayerData.calcMethod_2560(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3PlayerData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3PlayerData.calcClass_853(376219902955445L, 0L);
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

    private static MethodHandle calcMethodHandle_853(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == 'H' || c == '\u00e7' || c == 'C') {
                field = Vec3PlayerData.calcField_2561(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3PlayerData.calcMethod_2561(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1190(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3PlayerData.calcMethodHandle_853(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1356(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3PlayerData.class, "calcObject_1190", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

