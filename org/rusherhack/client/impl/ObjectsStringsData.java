/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
    private final float floatValue_4;
    private static final long longValue = VectorUtil.calcUtil3_2(-8788850993792886334L, -8091199372267239765L, MethodHandles.lookup().lookupClass()).calcLong_10(252405102437873L);
    private static final Object[] listOfObject = new Object[13];
    private static final String[] listOfString = new String[13];

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsStringsData.class, "\u0106;\u0113;\u03ea;\u0544;\u0154", "floatValue", "floatValue_2", "floatValue_1", "floatValue_3", "floatValue_4"}, this);
    }

    private ObjectsStringsData(float f, float f2, float f3, float f4, float f5) {
        ObjectsStringsData objectsStringsData;
        float f6 = f5;
        ObjectsStringsData objectsStringsData2 = objectsStringsData = this;
        ObjectsStringsData objectsStringsData3 = objectsStringsData;
        objectsStringsData.floatValue = f;
        objectsStringsData3.floatValue_2 = f2;
        objectsStringsData3.floatValue_1 = f3;
        objectsStringsData2.floatValue_3 = f4;
        objectsStringsData2.floatValue_4 = f6;
    }

    public void method_71104(ByteBuffer object) {
        long l = longValue ^ 0x3BABD3BF3333L;
        ObjectsStringsData objectsStringsData = object2;
        Object object2 = object;
        Object object3 = object = objectsStringsData;
        Object object4 = object;
        Std140Builder.intoBuffer((ByteBuffer)object2).putFloat(((ObjectsStringsData)object).floatValue).putVec2(((ObjectsStringsData)object3).floatValue_2, ((ObjectsStringsData)object3).floatValue_1).putVec2(((ObjectsStringsData)object4).floatValue_3, ((ObjectsStringsData)object4).floatValue_4);
    }

    public float getFloat_32() {
        long l = longValue ^ 0x3FFC6816BBAEL;
        return this.floatValue_2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsStringsData.class, "\u0106;\u0113;\u03ea;\u0544;\u0154", "floatValue", "floatValue_2", "floatValue_1", "floatValue_3", "floatValue_4"}, this);
    }

    public float getFloat_33() {
        long l = longValue ^ 0x3BA30B22786EL;
        return this.floatValue_1;
    }

    public float getFloat_34() {
        long l = longValue ^ 0x20EA6F866E5CL;
        return this.floatValue;
    }

    @Override
    public final boolean equals(Object object) {
        ObjectsStringsData objectsStringsData = object2;
        Object object2 = object;
        object = objectsStringsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsStringsData.class, "\u0106;\u0113;\u03ea;\u0544;\u0154", "floatValue", "floatValue_2", "floatValue_1", "floatValue_3", "floatValue_4"}, object, object2);
    }

    public float getFloat_35() {
        long l = longValue ^ 0x12C5D3AD1138L;
        return this.floatValue_3;
    }

    public float getFloat_36() {
        long l = longValue ^ 0x4D503C804B7CL;
        return this.floatValue_4;
    }

    static {
        ObjectsStringsData.doVoid_674();
    }

    private static int calcInt_806(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 9;
            case 2 -> 49;
            case 3 -> 57;
            case 4 -> 11;
            case 5 -> 31;
            case 6 -> 48;
            case 7 -> 5;
            case 8 -> 26;
            case 9 -> 6;
            case 10 -> 35;
            case 11 -> 25;
            case 12 -> 44;
            case 13 -> 7;
            case 14 -> 47;
            case 15 -> 18;
            case 16 -> 30;
            case 17 -> 51;
            case 18 -> 29;
            case 19 -> 34;
            case 20 -> 21;
            case 21 -> 39;
            case 22 -> 19;
            case 23 -> 62;
            case 24 -> 40;
            case 25 -> 22;
            case 26 -> 8;
            case 27 -> 56;
            case 28 -> 41;
            case 29 -> 10;
            case 30 -> 52;
            case 31 -> 0;
            case 32 -> 16;
            case 33 -> 60;
            case 34 -> 43;
            case 35 -> 13;
            case 36 -> 45;
            case 37 -> 27;
            case 38 -> 12;
            case 39 -> 33;
            case 40 -> 20;
            case 41 -> 14;
            case 42 -> 55;
            case 43 -> 42;
            case 44 -> 3;
            case 45 -> 54;
            case 46 -> 58;
            case 47 -> 37;
            case 48 -> 1;
            case 49 -> 23;
            case 50 -> 53;
            case 51 -> 17;
            case 52 -> 46;
            case 53 -> 4;
            case 54 -> 28;
            case 55 -> 2;
            case 56 -> 15;
            case 57 -> 38;
            case 58 -> 32;
            case 59 -> 50;
            case 60 -> 24;
            case 61 -> 59;
            case 62 -> 63;
            default -> 61;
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

    private static void doVoid_674() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Dm8\u000e)2Xw:R3&HtqC7.Nq+\u000e2*[sq\u0248";
        objectArray[1] = Float.TYPE;
        ObjectsStringsData.listOfString[1] = "java/lang/Float";
        objectArray[2] = "?UHjpv6[K#3{0[_!.}rXP\"{|.I\u000b\u0017i}m\u000e\u0015\u0006hp0^@6";
        objectArray[3] = "iB\u0000\u0006\u0000sjLX%Wifa\u0003\u0001Hxq";
        objectArray[4] = "r\tS%\u000f=y\u0006Bjn3r\rF0";
        objectArray[5] = " R\f\u001f\u0011'*NPx\u03caLz\u0015\u0013\n\u0013tzA\u0010\u001a";
        objectArray[6] = "@\u0006EV\u0013KJ\u001a\u00191\u0566 \u001aAZC\u0011\u0018\u001a\u0015YS";
        objectArray[7] = ":R[2a<}T]*\u0011{~R:%z9\u0003\u0017]1c8;\u0017\t2s\u0003:\u0017\u001d:*;:C\u001e*\u0011:\u007f\u0011\u001e8.}y\u0017\u0006H";
        objectArray[8] = "%\u0003\tv2gb\u0005\u000fnB9z\u0003QF?6r\u0012L\fxi{A\fk+#q\u001d65>gf\u000f\tr8a~\u007f";
        objectArray[9] = ")Q?egU#Mc\u0002\u0102>s\u0016 pe\u0006sB#`";
        objectArray[10] = "\f9\u0018`C\u0002\u0006%D\u0007\u0161iV~\u0007uAQV*\u0004e";
        objectArray[11] = "\u007f\nH#rg8\fN;\u0002 ;\n9=e1:vN`{*}NN4x:FO\u000bfx(y\b\r``X";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u001bZf*T\u0016\u0011F:M\u0163}A\u001dy?VEAIz/";
    }

    private static Class calcClass_596(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsStringsData.calcInt_806(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsStringsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1788(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1789(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1790(long l, long l2) {
        int n = ObjectsStringsData.calcInt_806(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsStringsData.calcClass_596(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsStringsData.calcClass_596(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsStringsData.calcField_1788(clazz3, string2, clazz2)) != null) {
                    ObjectsStringsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsStringsData.calcField_1789(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsStringsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsStringsData.calcClass_596(327485771866740L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1788(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1789(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1790(long l, long l2) {
        int n = ObjectsStringsData.calcInt_806(l, l2);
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
                clazz3 = ObjectsStringsData.calcClass_596(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsStringsData.calcClass_596(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsStringsData.calcMethod_1788(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsStringsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsStringsData.calcClass_596(327485771866740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsStringsData.calcMethod_1789(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsStringsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsStringsData.calcClass_596(327485771866740L, 0L);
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

    private static MethodHandle calcMethodHandle_596(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e2' || c == 'C' || c == '$' || c == 'X') {
                field = ObjectsStringsData.calcField_1790(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'C' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsStringsData.calcMethod_1790(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_806(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsStringsData.calcMethodHandle_596(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_908(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsStringsData.class, "calcObject_806", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

