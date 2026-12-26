/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ObjectsStringsData
extends Record
implements DynamicUniformStorage.class_11281 {
    private final float floatValue;
    private final float floatValue_1;
    private final float floatValue_2;
    private final float floatValue_3;
    private static final long longValue = VectorUtil.calcUtil3_2(-8216516691699824089L, -9147312001923766710L, MethodHandles.lookup().lookupClass()).calcLong_10(126999471548185L);
    private static final Object[] listOfObject = new Object[11];
    private static final String[] listOfString = new String[11];

    public float getFloat_13() {
        long l = longValue ^ 0x36904A76D373L;
        return this.floatValue_1;
    }

    public float getFloat_14() {
        long l = longValue ^ 0x6159954E00F3L;
        return this.floatValue;
    }

    public float getFloat_15() {
        long l = longValue ^ 0x23BF11FD6A6DL;
        return this.floatValue_3;
    }

    private ObjectsStringsData(float f, float f2, float f3, float f4) {
        ObjectsStringsData objectsStringsData;
        float f5 = f4;
        ObjectsStringsData objectsStringsData2 = objectsStringsData = this;
        ObjectsStringsData objectsStringsData3 = objectsStringsData;
        objectsStringsData3.floatValue_2 = f;
        objectsStringsData3.floatValue = f2;
        objectsStringsData2.floatValue_1 = f3;
        objectsStringsData2.floatValue_3 = f5;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsStringsData.class, "\u0436;\u0546;\u00db;\u03f7", "floatValue_2", "floatValue", "floatValue_1", "floatValue_3"}, this);
    }

    public float getFloat_16() {
        long l = longValue ^ 0x2A3507466E9EL;
        return this.floatValue_2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsStringsData.class, "\u0436;\u0546;\u00db;\u03f7", "floatValue_2", "floatValue", "floatValue_1", "floatValue_3"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ObjectsStringsData objectsStringsData = object2;
        Object object2 = object;
        object = objectsStringsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsStringsData.class, "\u0436;\u0546;\u00db;\u03f7", "floatValue_2", "floatValue", "floatValue_1", "floatValue_3"}, object, object2);
    }

    public void method_71104(ByteBuffer object) {
        long l = longValue ^ 0x5030BA18A991L;
        ObjectsStringsData objectsStringsData = object2;
        Object object2 = object;
        Object object3 = object = objectsStringsData;
        Object object4 = object;
        Std140Builder.intoBuffer((ByteBuffer)object2).putVec2(((ObjectsStringsData)object3).floatValue_2, ((ObjectsStringsData)object3).floatValue).putVec2(((ObjectsStringsData)object4).floatValue_1, ((ObjectsStringsData)object4).floatValue_3);
    }

    static {
        ObjectsStringsData.doVoid_301();
    }

    private static int calcInt_316(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 1;
            case 2 -> 33;
            case 3 -> 62;
            case 4 -> 36;
            case 5 -> 12;
            case 6 -> 24;
            case 7 -> 57;
            case 8 -> 28;
            case 9 -> 58;
            case 10 -> 15;
            case 11 -> 46;
            case 12 -> 61;
            case 13 -> 38;
            case 14 -> 45;
            case 15 -> 7;
            case 16 -> 35;
            case 17 -> 30;
            case 18 -> 9;
            case 19 -> 63;
            case 20 -> 23;
            case 21 -> 41;
            case 22 -> 40;
            case 23 -> 11;
            case 24 -> 4;
            case 25 -> 18;
            case 26 -> 25;
            case 27 -> 20;
            case 28 -> 60;
            case 29 -> 53;
            case 30 -> 50;
            case 31 -> 55;
            case 32 -> 5;
            case 33 -> 59;
            case 34 -> 8;
            case 35 -> 3;
            case 36 -> 56;
            case 37 -> 6;
            case 38 -> 48;
            case 39 -> 44;
            case 40 -> 21;
            case 41 -> 32;
            case 42 -> 39;
            case 43 -> 34;
            case 44 -> 51;
            case 45 -> 27;
            case 46 -> 10;
            case 47 -> 43;
            case 48 -> 52;
            case 49 -> 26;
            case 50 -> 54;
            case 51 -> 31;
            case 52 -> 2;
            case 53 -> 49;
            case 54 -> 47;
            case 55 -> 37;
            case 56 -> 0;
            case 57 -> 29;
            case 58 -> 19;
            case 59 -> 14;
            case 60 -> 22;
            case 61 -> 42;
            case 62 -> 13;
            default -> 16;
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
        ObjectsStringsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_301() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " \u0010u\n\u0012'<\nwV\b3,\t<G\f;*\ff\n\t??\u000e<V\u0005<+\u0007`\n\u013f";
        objectArray[1] = Float.TYPE;
        ObjectsStringsData.listOfString[1] = "java/lang/Float";
        objectArray[2] = "\u0012\b!tU;\u001b\u0006\"=\u00166\u001d\u00066?\u000b0_\u00059<^1\u0003\u0014b\tL0@S|\u0018M=\u001d\u0003)(";
        objectArray[3] = "<9BHRc?7\u001ak\u0005y3\u001aAO\u001ah$";
        objectArray[4] = "ddR\u0002e>okCM\u00040d`G\u0017";
        objectArray[5] = "M`\u0013; 6[=[[\u03a2\u000e\u0010:\\c,cOd\u0003#";
        objectArray[6] = "5MS|.1aR\u0000:\\wqW0*75\f\u0012Sxd~aM\r'$\u000f5\u0016Q\u007f-bjH\u000e?\\6j\u0016U5bbuE\u0013G";
        objectArray[7] = "0)Np-$d6\u001d6_{o3\u0014\u0001\"tg\"\tKe's-\u0019z-pp!sr9'2=M&&ttO";
        objectArray[8] = "PajL\u001ekF<\",\u052dS\r;%\u0014\u0012>RezT";
        objectArray[9] = "z?hFmWlb &\u00c3o'e'\u001ea\u0002x;x^";
        Object[] objectArray2 = objectArray;
        objectArray[10] = ";\t\u0001\u0015\bj-TIu\u044bRfSNM\u0004?9\r\u0011\r";
    }

    private static Class calcClass_278(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsStringsData.calcInt_316(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsStringsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_834(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_835(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_836(long l, long l2) {
        int n = ObjectsStringsData.calcInt_316(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsStringsData.calcClass_278(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsStringsData.calcClass_278(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsStringsData.calcField_834(clazz3, string2, clazz2)) != null) {
                    ObjectsStringsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsStringsData.calcField_835(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsStringsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsStringsData.calcClass_278(345088444349567L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_834(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_835(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_836(long l, long l2) {
        int n = ObjectsStringsData.calcInt_316(l, l2);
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
                clazz3 = ObjectsStringsData.calcClass_278(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsStringsData.calcClass_278(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsStringsData.calcMethod_834(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsStringsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsStringsData.calcClass_278(345088444349567L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsStringsData.calcMethod_835(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsStringsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsStringsData.calcClass_278(345088444349567L, 0L);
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

    private static MethodHandle calcMethodHandle_278(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == '\u00f9' || c == '\u00c6' || c == 'f') {
                field = ObjectsStringsData.calcField_836(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsStringsData.calcMethod_836(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_340(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsStringsData.calcMethodHandle_278(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_360(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsStringsData.class, "calcObject_340", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

