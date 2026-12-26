/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class VertexConsumerStringData
extends Record
implements VertexConsumer {
    private final int intValue;
    private final VertexConsumer VertexConsumer;
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public VertexConsumer method_22914(float f, float f2, float f3) {
        float f4 = f3;
        VertexConsumerStringData vertexConsumerStringData = this;
        return vertexConsumerStringData;
    }

    public VertexConsumer method_22912(float f, float f2, float f3) {
        VertexConsumerStringData vertexConsumerStringData;
        long l = longValue ^ 0x2FF6A09C2800L;
        String string = VertexConsumerStringData.getString();
        float f4 = f3;
        VertexConsumerStringData vertexConsumerStringData2 = vertexConsumerStringData = this;
        if (string != null) {
            if (vertexConsumerStringData2.VertexConsumer != null) {
                vertexConsumerStringData.VertexConsumer.method_22912(f, f2, f4).method_39415(vertexConsumerStringData.intValue);
            }
            vertexConsumerStringData2 = vertexConsumerStringData;
        }
        return vertexConsumerStringData2;
    }

    public VertexConsumer method_60796(int n, int n2) {
        int n3 = n2;
        VertexConsumerStringData vertexConsumerStringData = this;
        return vertexConsumerStringData;
    }

    @Override
    public final boolean equals(Object object) {
        VertexConsumerStringData vertexConsumerStringData = object2;
        Object object2 = object;
        object = vertexConsumerStringData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{VertexConsumerStringData.class, "\u0112;\u00fd", "VertexConsumer", "intValue"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{VertexConsumerStringData.class, "\u0112;\u00fd", "VertexConsumer", "intValue"}, this);
    }

    public int getInt_35() {
        long l = longValue ^ 0x1090A95706DBL;
        return this.intValue;
    }

    public VertexConsumer method_22921(int n, int n2) {
        int n3 = n2;
        VertexConsumerStringData vertexConsumerStringData = this;
        return vertexConsumerStringData;
    }

    public VertexConsumer method_75298(float f) {
        float f2 = f;
        VertexConsumerStringData vertexConsumerStringData = this;
        return vertexConsumerStringData;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{VertexConsumerStringData.class, "\u0112;\u00fd", "VertexConsumer", "intValue"}, this);
    }

    public VertexConsumer method_1336(int n, int n2, int n3, int n4) {
        int n5 = n4;
        VertexConsumerStringData vertexConsumerStringData = this;
        return vertexConsumerStringData;
    }

    public VertexConsumer method_22913(float f, float f2) {
        VertexConsumerStringData vertexConsumerStringData;
        long l = longValue ^ 0x7BE11A93EBACL;
        String string = VertexConsumerStringData.getString();
        float f3 = f2;
        VertexConsumerStringData vertexConsumerStringData2 = vertexConsumerStringData = this;
        if (string != null) {
            if (vertexConsumerStringData2.VertexConsumer != null) {
                vertexConsumerStringData.VertexConsumer.method_22913(f, f3);
            }
            vertexConsumerStringData2 = vertexConsumerStringData;
        }
        return vertexConsumerStringData2;
    }

    public VertexConsumer method_39415(int n) {
        int n2 = n;
        VertexConsumerStringData vertexConsumerStringData = this;
        return vertexConsumerStringData;
    }

    public VertexConsumerStringData(VertexConsumer class_45882, int n) {
        VertexConsumerStringData vertexConsumerStringData;
        int n2 = n;
        VertexConsumerStringData vertexConsumerStringData2 = vertexConsumerStringData = this;
        vertexConsumerStringData2.VertexConsumer = class_45882;
        vertexConsumerStringData2.intValue = n2;
    }

    public VertexConsumer getclass_4588() {
        long l = longValue ^ 0x121E664AC3D3L;
        return this.VertexConsumer;
    }

    public static void setString(String string) {
        VertexConsumerStringData.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(8232554223427348932L, 2529543050788820468L, MethodHandles.lookup().lookupClass()).calcLong_10(239407660831351L);
        long l = longValue ^ 0x424AC29AF6A7L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        VertexConsumerStringData.doVoid_298();
        if (VertexConsumerStringData.getString() == null) {
            VertexConsumerStringData.setString("wio8l");
        }
    }

    private static IdentifierException calcclass_151_146(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_312(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 40;
            case 2 -> 46;
            case 3 -> 12;
            case 4 -> 37;
            case 5 -> 28;
            case 6 -> 53;
            case 7 -> 55;
            case 8 -> 7;
            case 9 -> 25;
            case 10 -> 27;
            case 11 -> 51;
            case 12 -> 17;
            case 13 -> 14;
            case 14 -> 61;
            case 15 -> 13;
            case 16 -> 22;
            case 17 -> 23;
            case 18 -> 19;
            case 19 -> 58;
            case 20 -> 43;
            case 21 -> 52;
            case 22 -> 35;
            case 23 -> 33;
            case 24 -> 31;
            case 25 -> 63;
            case 26 -> 45;
            case 27 -> 59;
            case 28 -> 49;
            case 29 -> 10;
            case 30 -> 5;
            case 31 -> 21;
            case 32 -> 60;
            case 33 -> 1;
            case 34 -> 4;
            case 35 -> 47;
            case 36 -> 8;
            case 37 -> 0;
            case 38 -> 20;
            case 39 -> 30;
            case 40 -> 54;
            case 41 -> 48;
            case 42 -> 57;
            case 43 -> 36;
            case 44 -> 32;
            case 45 -> 6;
            case 46 -> 42;
            case 47 -> 50;
            case 48 -> 62;
            case 49 -> 18;
            case 50 -> 38;
            case 51 -> 56;
            case 52 -> 2;
            case 53 -> 41;
            case 54 -> 24;
            case 55 -> 16;
            case 56 -> 29;
            case 57 -> 11;
            case 58 -> 9;
            case 59 -> 3;
            case 60 -> 34;
            case 61 -> 15;
            case 62 -> 26;
            default -> 44;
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
        VertexConsumerStringData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_298() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "1'\u001fS\u001dQ-=\u001d\u000f\u0007E=>V\u001e\u0003M;;\fS\u0006I.9V\u000f\nJ:0\nS\u0146";
        objectArray[1] = "h\u00175Z\u00039h\u0017\"\u0006\u000f6r\\\"\u0018\u000f#u-uAVh";
        objectArray[2] = "\u007f\u007fLgZ_tp]('GgwTa";
        objectArray[3] = Void.TYPE;
        VertexConsumerStringData.listOfString[3] = "java/lang/Void";
        objectArray[4] = Integer.TYPE;
        VertexConsumerStringData.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "\n[7;+\u0001\n[ g'\u000e\u0010\u0010 y'\u001b\u0017ar w";
        objectArray[6] = Float.TYPE;
        VertexConsumerStringData.listOfString[6] = "java/lang/Float";
        objectArray[7] = "\b+7(9*\u0003$&gX$\b/\"=";
        objectArray[8] = "M\u001ay~M EC/G\u00deJ\u001c\u00198;T)\\^<9";
        objectArray[9] = "\u0015\u001b!_5R\u001dBwf:8DC \u000f8\u0004\rOsYS\u0003\u0019\u0018t\roJ\u0015K\"f";
        objectArray[10] = "\u0004c\u001bw\u0001\b\f:MN\u019ebW?J#Z\u0010\u0013<Z'gX\u0014$[5\t\u0001\fm\u0017N";
        objectArray[11] = "iF\f6s}j\u0010\\jJr=\u0002\u0007i&@jDV7q\u0017l\u0013^r*u-\u0015\u001elJ+=G\u001bn(j;\u0007\u0005\u000es/;F^dpyk\u001ag";
        objectArray[12] = "\u0003\u0017sQ!\u0016\u000bN%h\u015d|P\u0011$P~\u0016SGt\f";
        objectArray[13] = "\u0005\u001aW.\u0007\u001d\rC\u0001\u0017\u0579wVF\u0006z\\\u0005\u0012E\u0016~a";
        objectArray[14] = "2\u0005xtbU1S(([ZfAs+7h1\u0007\"ua?7P*0;]vVj.[\u0003f\u0004o,9B`DqLgR2As.&Tr_\u0013ucT3\u0004yv5\u0004o=";
        Object[] objectArray2 = objectArray;
        objectArray[15] = ")!\"d?\u0000*wr8\u0006\u000f}e);j=+(ue;j+$4 y\tkc0\"\u0006S(rqelP~\"-\\";
    }

    private static Class calcClass_276(long l, long l2) {
        Class<?> clazz = null;
        int n = VertexConsumerStringData.calcInt_312(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VertexConsumerStringData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_828(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_829(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_830(long l, long l2) {
        int n = VertexConsumerStringData.calcInt_312(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VertexConsumerStringData.calcClass_276(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VertexConsumerStringData.calcClass_276(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VertexConsumerStringData.calcField_828(clazz3, string2, clazz2)) != null) {
                    VertexConsumerStringData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VertexConsumerStringData.calcField_829(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VertexConsumerStringData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VertexConsumerStringData.calcClass_276(540260603039823L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_828(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_829(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_830(long l, long l2) {
        int n = VertexConsumerStringData.calcInt_312(l, l2);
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
                clazz3 = VertexConsumerStringData.calcClass_276(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VertexConsumerStringData.calcClass_276(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VertexConsumerStringData.calcMethod_828(clazz, string, clazz2, n2, classArray2)) != null) {
                        VertexConsumerStringData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VertexConsumerStringData.calcClass_276(540260603039823L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VertexConsumerStringData.calcMethod_829(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VertexConsumerStringData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VertexConsumerStringData.calcClass_276(540260603039823L, 0L);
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

    private static MethodHandle calcMethodHandle_276(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == 'J' || c == '$' || c == '\u00c7') {
                field = VertexConsumerStringData.calcField_830(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VertexConsumerStringData.calcMethod_830(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_337(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VertexConsumerStringData.calcMethodHandle_276(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_356(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VertexConsumerStringData.class, "calcObject_337", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

