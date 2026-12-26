/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil2;
import org.rusherhack.local.LocalAccess;

public final class BufferedImageObjectsData
extends Record {
    private final double doubleValue;
    private final double doubleValue_1;
    private final int intValue;
    private final int intValue_1;
    private final double doubleValue_2;
    private final BufferedImage bufferedImage;
    private static final long longValue = VectorUtil.calcUtil3_2(4918535742018342952L, -6983381892955798817L, MethodHandles.lookup().lookupClass()).calcLong_10(207215256557795L);
    private static final Object[] listOfObject = new Object[16];
    private static final String[] listOfString = new String[16];

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isEnabled_580() {
        long l = longValue ^ 0x1FF76AF167D7L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        BufferedImageObjectsData bufferedImageObjectsData = this;
        if (stringArray != null) {
            if (bufferedImageObjectsData.bufferedImage == null) return 0 != 0;
            bufferedImageObjectsData = this;
        }
        int n = bufferedImageObjectsData.intValue;
        if (stringArray == null) return n != 0;
        if (n <= 0) return 0 != 0;
        n = this.intValue_1;
        if (stringArray == null) return n != 0;
        if (n <= 0) return 0 != 0;
        return 5 >> 2;
    }

    public double getDouble_18() {
        long l = longValue ^ 0xCD15F10E970L;
        return this.doubleValue_2;
    }

    public BufferedImage getBufferedImage() {
        long l = longValue ^ 0x55A8462D65D0L;
        return this.bufferedImage;
    }

    public int getInt_49() {
        long l = longValue ^ 0x22000F91149CL;
        return this.intValue_1;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{BufferedImageObjectsData.class, "\u037a;\u01a7;o;\u01f7;\u01d9;\u027e", "intValue", "intValue_1", "doubleValue_1", "doubleValue", "doubleValue_2", "bufferedImage"}, this);
    }

    public double getDouble_19() {
        long l = longValue ^ 0x350137117DF3L;
        return this.doubleValue_1;
    }

    public double getDouble_20() {
        long l = longValue ^ 0x1504FDC45027L;
        return this.doubleValue;
    }

    public int getInt_50() {
        long l = longValue ^ 0x2BC591441471L;
        return this.intValue;
    }

    @Override
    public final boolean equals(Object object) {
        BufferedImageObjectsData bufferedImageObjectsData = object2;
        Object object2 = object;
        object = bufferedImageObjectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{BufferedImageObjectsData.class, "\u037a;\u01a7;o;\u01f7;\u01d9;\u027e", "intValue", "intValue_1", "doubleValue_1", "doubleValue", "doubleValue_2", "bufferedImage"}, object, object2);
    }

    private BufferedImageObjectsData(int n, int n2, double d, double d2, double d3, BufferedImage object) {
        BufferedImageObjectsData bufferedImageObjectsData = object2;
        Object object2 = object;
        Object object3 = object = bufferedImageObjectsData;
        Object object4 = object;
        Object object5 = object;
        ((Record)object)();
        ((BufferedImageObjectsData)object5).intValue = n;
        ((BufferedImageObjectsData)object5).intValue_1 = n2;
        ((BufferedImageObjectsData)object4).doubleValue_1 = d;
        ((BufferedImageObjectsData)object4).doubleValue = d2;
        ((BufferedImageObjectsData)object3).doubleValue_2 = d3;
        ((BufferedImageObjectsData)object3).bufferedImage = object2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{BufferedImageObjectsData.class, "\u037a;\u01a7;o;\u01f7;\u01d9;\u027e", "intValue", "intValue_1", "doubleValue_1", "doubleValue", "doubleValue_2", "bufferedImage"}, this);
    }

    static {
        BufferedImageObjectsData.doVoid_328();
    }

    private static IdentifierException calcclass_151_153(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_342(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 32;
            case 2 -> 3;
            case 3 -> 18;
            case 4 -> 15;
            case 5 -> 34;
            case 6 -> 9;
            case 7 -> 19;
            case 8 -> 24;
            case 9 -> 54;
            case 10 -> 43;
            case 11 -> 48;
            case 12 -> 17;
            case 13 -> 30;
            case 14 -> 45;
            case 15 -> 31;
            case 16 -> 46;
            case 17 -> 23;
            case 18 -> 5;
            case 19 -> 4;
            case 20 -> 60;
            case 21 -> 14;
            case 22 -> 61;
            case 23 -> 51;
            case 24 -> 10;
            case 25 -> 2;
            case 26 -> 44;
            case 27 -> 62;
            case 28 -> 7;
            case 29 -> 33;
            case 30 -> 6;
            case 31 -> 11;
            case 32 -> 29;
            case 33 -> 0;
            case 34 -> 52;
            case 35 -> 39;
            case 36 -> 37;
            case 37 -> 38;
            case 38 -> 20;
            case 39 -> 27;
            case 40 -> 16;
            case 41 -> 50;
            case 42 -> 12;
            case 43 -> 40;
            case 44 -> 1;
            case 45 -> 55;
            case 46 -> 49;
            case 47 -> 26;
            case 48 -> 58;
            case 49 -> 25;
            case 50 -> 47;
            case 51 -> 36;
            case 52 -> 41;
            case 53 -> 56;
            case 54 -> 53;
            case 55 -> 21;
            case 56 -> 42;
            case 57 -> 8;
            case 58 -> 28;
            case 59 -> 57;
            case 60 -> 22;
            case 61 -> 59;
            case 62 -> 13;
            default -> 63;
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
        BufferedImageObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_328() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">[{z\u0002V\"Ay&\u0018B2B27\u001cJ4Ghz\u0019N!E2&\u0015M5Lnz\u0462";
        objectArray[1] = Double.TYPE;
        BufferedImageObjectsData.listOfString[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        BufferedImageObjectsData.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "Pkn`C\u0015M~6h\u0000\u0015]o6C\u0018\u0012\\ojd\t=Wk\u007fd";
        objectArray[4] = "\u0000WN\u0003\\a\u0000WY_Pn\u001a\u001cYAP{\u001dm\u000b\u0018\u0000";
        objectArray[5] = "8Gr\u0019=g$]pE's4^;T#{2[a\u0019&\u007f'Y;E*|3Pg\u0019\u0255";
        objectArray[6] = "S!6\u000e3w&\u0001=\u0001\"8[\u0019.\u0006+q3";
        objectArray[7] = "\u001bKV%\u0013!\u0010DGjr/\u001bOC0";
        objectArray[8] = "d\n\u001f;RGr\u0016U^\u03428;\u001cA&JF9ZS ";
        objectArray[9] = "Q+xc\u000bPG72\u0006\u0000/\r53}\u001bS\u0006'&\u007fi\u0015E=2t\u0015\u001eW(0\u0006";
        objectArray[10] = ";[16dI0Fyk\\\u0446\u0000\u0004<?8\\bT$`d#";
        objectArray[11] = "\u0000\u0017,?!'\u0016\u000bfZ\u0192X\u0016\u001ec:=c\u001a\u0005$";
        objectArray[12] = "\u0006\u0002q\u001aoF\u0010\u001e;\u007f\u01f29\u0010\u000b>\u001fs\u0002\u001c\u0010y";
        objectArray[13] = "q@l%J>g\\&@\u0187A.V28R?,\u0010 >";
        objectArray[14] = "W\fYc\u0017JA\u0010\u0013\u0006\u00125A\u0005\u0016f\u000b\u000eM\u001eQ";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0011QK\u0006[=\u0007M\u0001c\u024fBMY\u0016\u0013\u00063H^\u0006\u001b";
    }

    private static Class calcClass_296(long l, long l2) {
        Class<?> clazz = null;
        int n = BufferedImageObjectsData.calcInt_342(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BufferedImageObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_888(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_889(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_890(long l, long l2) {
        int n = BufferedImageObjectsData.calcInt_342(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BufferedImageObjectsData.calcClass_296(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BufferedImageObjectsData.calcClass_296(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BufferedImageObjectsData.calcField_888(clazz3, string2, clazz2)) != null) {
                    BufferedImageObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BufferedImageObjectsData.calcField_889(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BufferedImageObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BufferedImageObjectsData.calcClass_296(502500872222332L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_888(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_889(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_890(long l, long l2) {
        int n = BufferedImageObjectsData.calcInt_342(l, l2);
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
                clazz3 = BufferedImageObjectsData.calcClass_296(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BufferedImageObjectsData.calcClass_296(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BufferedImageObjectsData.calcMethod_888(clazz, string, clazz2, n2, classArray2)) != null) {
                        BufferedImageObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BufferedImageObjectsData.calcClass_296(502500872222332L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BufferedImageObjectsData.calcMethod_889(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BufferedImageObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BufferedImageObjectsData.calcClass_296(502500872222332L, 0L);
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

    private static MethodHandle calcMethodHandle_296(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == 'n' || c == '\u00a2' || c == '\u00f4') {
                field = BufferedImageObjectsData.calcField_890(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BufferedImageObjectsData.calcMethod_890(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_365(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BufferedImageObjectsData.calcMethodHandle_296(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_387(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BufferedImageObjectsData.class, "calcObject_365", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

