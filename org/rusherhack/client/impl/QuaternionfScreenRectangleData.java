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
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class QuaternionfScreenRectangleData
extends Record
implements PictureInPictureRenderState {
    private final Quaternionf quaternionf;
    private final ScreenRectangle ScreenRectangle;
    private final int intValue;
    private final Vector3f vector3f;
    private final int intValue_1;
    private final EntityRenderState EntityRenderState;
    private final int intValue_2;
    private final float floatValue;
    private final Quaternionf quaternionf_1;
    private final ScreenRectangle class_8030_1;
    private final int intValue_3;
    private static final long longValue = VectorUtil.calcUtil3_2(3703300564569059705L, 4808670802218499225L, MethodHandles.lookup().lookupClass()).calcLong_10(195798775033571L);
    private static final Object[] listOfObject = new Object[19];
    private static final String[] listOfString = new String[19];

    public Quaternionf getQuaternionf() {
        long l = longValue ^ 0x411157434F52L;
        return this.quaternionf;
    }

    public Vector3f getVector3f() {
        long l = longValue ^ 0x4916BB00C241L;
        return this.vector3f;
    }

    @Override
    public final boolean equals(Object object) {
        QuaternionfScreenRectangleData quaternionfScreenRectangleData = object2;
        Object object2 = object;
        object = quaternionfScreenRectangleData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{QuaternionfScreenRectangleData.class, "\u0172;\u03c1;\u03b3;\u049f;\u0184;\u029c;\u01a0;\u04cb;\u024d;\u01b7;\u00ba", "EntityRenderState", "vector3f", "quaternionf_1", "quaternionf", "intValue_2", "intValue_3", "intValue", "intValue_1", "floatValue", "class_8030_1", "ScreenRectangle"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{QuaternionfScreenRectangleData.class, "\u0172;\u03c1;\u03b3;\u049f;\u0184;\u029c;\u01a0;\u04cb;\u024d;\u01b7;\u00ba", "EntityRenderState", "vector3f", "quaternionf_1", "quaternionf", "intValue_2", "intValue_3", "intValue", "intValue_1", "floatValue", "class_8030_1", "ScreenRectangle"}, this);
    }

    public ScreenRectangle bounds() {
        long l = longValue ^ 0x3A2477B0F3E2L;
        return this.ScreenRectangle;
    }

    public int y1() {
        long l = longValue ^ 0x10272FE864C4L;
        return this.intValue_1;
    }

    public QuaternionfScreenRectangleData(EntityRenderState class_100172, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4, float f, ScreenRectangle object) {
        QuaternionfScreenRectangleData quaternionfScreenRectangleData = quaternionfScreenRectangleData2;
        QuaternionfScreenRectangleData quaternionfScreenRectangleData2 = object;
        object = quaternionfScreenRectangleData;
        super(class_100172, vector3f, quaternionf, quaternionf2, n, n2, n3, n4, f, (ScreenRectangle)quaternionfScreenRectangleData2, PictureInPictureRenderState.method_71535((int)n, (int)n2, (int)n3, (int)n4, (ScreenRectangle)quaternionfScreenRectangleData2));
    }

    public Quaternionf getQuaternionf_2() {
        long l = longValue ^ 0x103478B719D6L;
        return this.quaternionf_1;
    }

    public int y0() {
        long l = longValue ^ 0x49672757EFF2L;
        return this.intValue_3;
    }

    public QuaternionfScreenRectangleData(EntityRenderState class_100172, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4, float f, ScreenRectangle class_80302, ScreenRectangle object) {
        QuaternionfScreenRectangleData quaternionfScreenRectangleData = quaternionfScreenRectangleData2;
        QuaternionfScreenRectangleData quaternionfScreenRectangleData2 = object;
        Object object2 = object = quaternionfScreenRectangleData;
        Object object3 = object;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        object.EntityRenderState = class_100172;
        object6.vector3f = vector3f;
        object6.quaternionf_1 = quaternionf;
        object5.quaternionf = quaternionf2;
        object5.intValue_2 = n;
        object4.intValue_3 = n2;
        object4.intValue = n3;
        object3.intValue_1 = n4;
        object3.floatValue = f;
        object2.class_8030_1 = class_80302;
        object2.ScreenRectangle = quaternionfScreenRectangleData2;
    }

    public int x1() {
        long l = longValue ^ 0x1E588E8BBDF5L;
        return this.intValue;
    }

    public int x0() {
        long l = longValue ^ 0x3CD8A4109DEAL;
        return this.intValue_2;
    }

    public EntityRenderState getclass_10017() {
        long l = longValue ^ 0x11AEC9FF4B39L;
        return this.EntityRenderState;
    }

    public float scale() {
        long l = longValue ^ 0xC142914DCA2L;
        return this.floatValue;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{QuaternionfScreenRectangleData.class, "\u0172;\u03c1;\u03b3;\u049f;\u0184;\u029c;\u01a0;\u04cb;\u024d;\u01b7;\u00ba", "EntityRenderState", "vector3f", "quaternionf_1", "quaternionf", "intValue_2", "intValue_3", "intValue", "intValue_1", "floatValue", "class_8030_1", "ScreenRectangle"}, this);
    }

    public ScreenRectangle scissorArea() {
        long l = longValue ^ 0x30DAFEACD7AL;
        return this.class_8030_1;
    }

    static {
        QuaternionfScreenRectangleData.doVoid_346();
    }

    private static int calcInt_359(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 48;
            case 2 -> 23;
            case 3 -> 26;
            case 4 -> 6;
            case 5 -> 33;
            case 6 -> 19;
            case 7 -> 61;
            case 8 -> 2;
            case 9 -> 4;
            case 10 -> 41;
            case 11 -> 8;
            case 12 -> 1;
            case 13 -> 60;
            case 14 -> 59;
            case 15 -> 14;
            case 16 -> 5;
            case 17 -> 53;
            case 18 -> 62;
            case 19 -> 12;
            case 20 -> 46;
            case 21 -> 36;
            case 22 -> 45;
            case 23 -> 10;
            case 24 -> 21;
            case 25 -> 25;
            case 26 -> 15;
            case 27 -> 7;
            case 28 -> 63;
            case 29 -> 3;
            case 30 -> 38;
            case 31 -> 51;
            case 32 -> 43;
            case 33 -> 49;
            case 34 -> 34;
            case 35 -> 17;
            case 36 -> 37;
            case 37 -> 58;
            case 38 -> 50;
            case 39 -> 44;
            case 40 -> 55;
            case 41 -> 11;
            case 42 -> 57;
            case 43 -> 27;
            case 44 -> 40;
            case 45 -> 56;
            case 46 -> 42;
            case 47 -> 16;
            case 48 -> 31;
            case 49 -> 20;
            case 50 -> 29;
            case 51 -> 22;
            case 52 -> 18;
            case 53 -> 54;
            case 54 -> 35;
            case 55 -> 13;
            case 56 -> 39;
            case 57 -> 47;
            case 58 -> 32;
            case 59 -> 28;
            case 60 -> 52;
            case 61 -> 30;
            case 62 -> 9;
            default -> 0;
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
        QuaternionfScreenRectangleData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_346() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "T$'v=\u0004H>%*'\u0010X=n;#\u0018^84v&\u001cK:n/";
        objectArray[1] = Integer.TYPE;
        QuaternionfScreenRectangleData.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "b@y!\u0000\u0004`^0Y\u000f\by]l<\f";
        objectArray[3] = "{Dcsd\\{Dt/hSa\u000ft1hFf~&m9\u0004\"";
        objectArray[4] = "\u0001\u0002U\\\u0003]\u0003\u001c\u001c#\u001cS\u001a\u0015@\u001c\u0000]\u0000\u0016";
        objectArray[5] = "l\u000eda\u0001Sl\u000es=\r\\vEs#\rIq4(\u007f_\n";
        objectArray[6] = Float.TYPE;
        QuaternionfScreenRectangleData.listOfString[6] = "java/lang/Float";
        objectArray[7] = "JT9&U[A[(i4UJP,3";
        objectArray[8] = "Jv('$\u0015\u0011<#\u001f\u04d2g\u0011ku}u\bLcrd";
        objectArray[9] = "aQoe4\r:\u001bd]\u02c1\u007f8\u001c%:6\u0002h]'6";
        objectArray[10] = "]jJ\u001c2H\u0006 A$\u0490:\u0004'\u0000C0GTf\u0002O";
        objectArray[11] = "\u0002|j{n\u0004Y6aC\u0175vXlj'qI\u00016!/";
        objectArray[12] = "9g6\u000f\bxb-=7\u03a0\n`n3LVs($oR";
        objectArray[13] = "\u0018u\tN-\u0013C?\u0002v\u01e4aA8C\u0011/\u001c\u0011yA\u001d";
        objectArray[14] = "^Br1Yu\u0005\by\t\u008a\u0007\u0005L'yS>YJw{";
        objectArray[15] = "\"\u0001yj\u0005LyKrR\u01e8>{L35\u0007C+\r19";
        objectArray[16] = "n2u5\\\u00065x~\r\u0386t5/(o\r\u001bh'/v";
        objectArray[17] = ">T:!;?e\u001e1\u0019\u021fMbBm'&vo\u0019=|";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u007fgrmWF$-yU\u01894$i'%]\rxow'";
    }

    private static Class calcClass_311(long l, long l2) {
        Class<?> clazz = null;
        int n = QuaternionfScreenRectangleData.calcInt_359(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            QuaternionfScreenRectangleData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_933(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_934(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_935(long l, long l2) {
        int n = QuaternionfScreenRectangleData.calcInt_359(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = QuaternionfScreenRectangleData.calcClass_311(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = QuaternionfScreenRectangleData.calcClass_311(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = QuaternionfScreenRectangleData.calcField_933(clazz3, string2, clazz2)) != null) {
                    QuaternionfScreenRectangleData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = QuaternionfScreenRectangleData.calcField_934(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        QuaternionfScreenRectangleData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = QuaternionfScreenRectangleData.calcClass_311(548272179435499L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_933(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_934(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_935(long l, long l2) {
        int n = QuaternionfScreenRectangleData.calcInt_359(l, l2);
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
                clazz3 = QuaternionfScreenRectangleData.calcClass_311(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = QuaternionfScreenRectangleData.calcClass_311(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = QuaternionfScreenRectangleData.calcMethod_933(clazz, string, clazz2, n2, classArray2)) != null) {
                        QuaternionfScreenRectangleData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = QuaternionfScreenRectangleData.calcClass_311(548272179435499L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = QuaternionfScreenRectangleData.calcMethod_934(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        QuaternionfScreenRectangleData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = QuaternionfScreenRectangleData.calcClass_311(548272179435499L, 0L);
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

    private static MethodHandle calcMethodHandle_311(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'V' || c == 'o' || c == 'f' || c == '\u00e7') {
                field = QuaternionfScreenRectangleData.calcField_935(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = QuaternionfScreenRectangleData.calcMethod_935(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_384(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = QuaternionfScreenRectangleData.calcMethodHandle_311(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_407(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(QuaternionfScreenRectangleData.class, "calcObject_384", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

