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
import java.lang.runtime.ObjectMethods;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.SUCCESSMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class BlockPosDirectionData
extends Record {
    private final float floatValue;
    private final BlockPos BlockPos;
    private final Direction Direction;
    private final SUCCESSMode sUCCESSMode;
    private final float floatValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(439744875396104594L, 2666013539978495271L, MethodHandles.lookup().lookupClass()).calcLong_10(63636617337669L);
    private static final Object[] listOfObject = new Object[11];
    private static final String[] listOfString = new String[11];

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{BlockPosDirectionData.class, "\u0459;\u044f;\u03c4;\u041f;\u0538", "BlockPos", "Direction", "floatValue", "floatValue_1", "sUCCESSMode"}, this);
    }

    public float getFloat_30() {
        long l = longValue ^ 0x5AB714BE09B7L;
        return this.floatValue_1;
    }

    public Direction getclass_2350() {
        long l = longValue ^ 0x1AE72CE64C8AL;
        return this.Direction;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{BlockPosDirectionData.class, "\u0459;\u044f;\u03c4;\u041f;\u0538", "BlockPos", "Direction", "floatValue", "floatValue_1", "sUCCESSMode"}, this);
    }

    public float getFloat_31() {
        long l = longValue ^ 0x306F7047845CL;
        return this.floatValue;
    }

    public BlockPos getclass_2338() {
        long l = longValue ^ 0x29FB945180EEL;
        return this.BlockPos;
    }

    @Override
    public final boolean equals(Object object) {
        BlockPosDirectionData blockPosDirectionData = object2;
        Object object2 = object;
        object = blockPosDirectionData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{BlockPosDirectionData.class, "\u0459;\u044f;\u03c4;\u041f;\u0538", "BlockPos", "Direction", "floatValue", "floatValue_1", "sUCCESSMode"}, object, object2);
    }

    private BlockPosDirectionData(BlockPos class_23382, Direction class_23502, float f, float f2, SUCCESSMode object) {
        BlockPosDirectionData blockPosDirectionData = object2;
        Object object2 = object;
        Object object3 = object = blockPosDirectionData;
        Object object4 = object;
        ((BlockPosDirectionData)object).BlockPos = class_23382;
        ((BlockPosDirectionData)object4).Direction = class_23502;
        ((BlockPosDirectionData)object4).floatValue = f;
        ((BlockPosDirectionData)object3).floatValue_1 = f2;
        ((BlockPosDirectionData)object3).sUCCESSMode = object2;
    }

    public SUCCESSMode getSUCCESSMode() {
        long l = longValue ^ 0x49D1B3BCFDC7L;
        return this.sUCCESSMode;
    }

    static {
        BlockPosDirectionData.doVoid_637();
    }

    private static int calcInt_754(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 50;
            case 2 -> 41;
            case 3 -> 17;
            case 4 -> 37;
            case 5 -> 9;
            case 6 -> 2;
            case 7 -> 51;
            case 8 -> 19;
            case 9 -> 3;
            case 10 -> 6;
            case 11 -> 54;
            case 12 -> 59;
            case 13 -> 32;
            case 14 -> 20;
            case 15 -> 48;
            case 16 -> 60;
            case 17 -> 18;
            case 18 -> 44;
            case 19 -> 45;
            case 20 -> 23;
            case 21 -> 58;
            case 22 -> 13;
            case 23 -> 7;
            case 24 -> 10;
            case 25 -> 22;
            case 26 -> 25;
            case 27 -> 34;
            case 28 -> 11;
            case 29 -> 5;
            case 30 -> 28;
            case 31 -> 62;
            case 32 -> 47;
            case 33 -> 43;
            case 34 -> 52;
            case 35 -> 15;
            case 36 -> 8;
            case 37 -> 1;
            case 38 -> 39;
            case 39 -> 30;
            case 40 -> 29;
            case 41 -> 40;
            case 42 -> 42;
            case 43 -> 53;
            case 44 -> 4;
            case 45 -> 63;
            case 46 -> 0;
            case 47 -> 49;
            case 48 -> 35;
            case 49 -> 21;
            case 50 -> 55;
            case 51 -> 61;
            case 52 -> 26;
            case 53 -> 46;
            case 54 -> 14;
            case 55 -> 16;
            case 56 -> 56;
            case 57 -> 38;
            case 58 -> 31;
            case 59 -> 33;
            case 60 -> 57;
            case 61 -> 36;
            case 62 -> 24;
            default -> 12;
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
        BlockPosDirectionData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_637() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "]\reO#[A\u0017g\u00139OQ\u0014,\u0002=GW\u0011vO8CB\u0013,\u025a";
        objectArray[1] = Float.TYPE;
        BlockPosDirectionData.listOfString[1] = "java/lang/Float";
        objectArray[2] = "^T\"\u001e&G^T5B*HD\u001f5\\*]Cnd\u0003x\u0016";
        objectArray[3] = "-u\u001a\u0012U\u0003-u\rNY\f7>\rPY\u00190O\\\u000f\rZ";
        objectArray[4] = "Ps\u000f/T6Li\rsN\"\\jFbJ*Zo\u001c/O.OmF\u04cd";
        objectArray[5] = "\u001b\u001d\u0007W\u0014)\u0010\u0012\u0016\u0018u'\u001b\u0019\u0012B";
        objectArray[6] = "st/O<v2l|=\u0403\u000esi)\u0005*61trG";
        objectArray[7] = "R\f\u0015'2t\u0013\u0014FU\u041b\fQ\nJ$ql\u0013MY6";
        objectArray[8] = "hSdoD})K7\u001d\u050c\u0005hU d\fh6\u0018:,";
        objectArray[9] = "&Is,rNgQ ^\u03c66%\t cv\u000e\"X)d";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "gt\u0015':%&lFU\u0455]d4Fh>eceOo";
    }

    private static Class calcClass_563(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosDirectionData.calcInt_754(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosDirectionData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1689(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1690(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1691(long l, long l2) {
        int n = BlockPosDirectionData.calcInt_754(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosDirectionData.calcClass_563(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosDirectionData.calcClass_563(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosDirectionData.calcField_1689(clazz3, string2, clazz2)) != null) {
                    BlockPosDirectionData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosDirectionData.calcField_1690(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosDirectionData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosDirectionData.calcClass_563(400883161902695L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1689(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1690(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1691(long l, long l2) {
        int n = BlockPosDirectionData.calcInt_754(l, l2);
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
                clazz3 = BlockPosDirectionData.calcClass_563(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosDirectionData.calcClass_563(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosDirectionData.calcMethod_1689(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosDirectionData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosDirectionData.calcClass_563(400883161902695L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosDirectionData.calcMethod_1690(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosDirectionData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosDirectionData.calcClass_563(400883161902695L, 0L);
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

    private static MethodHandle calcMethodHandle_563(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == 'Y' || c == '\u00e0' || c == 'd') {
                field = BlockPosDirectionData.calcField_1691(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosDirectionData.calcMethod_1691(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_753(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosDirectionData.calcMethodHandle_563(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_846(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosDirectionData.class, "calcObject_753", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

