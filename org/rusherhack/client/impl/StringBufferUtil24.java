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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.ColorUtil2;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.IHudElementUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil24
extends ColorUtil2 {
    public final /* synthetic */ IHudElementUtil iHudElementUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(6156709820300157342L, 4131227819743632144L, MethodHandles.lookup().lookupClass()).calcLong_10(50763876955804L);
    private static final Object[] listOfObject = new Object[13];
    private static final String[] listOfString = new String[13];

    public StringBufferUtil24(IHudElementUtil iHudElementUtil, PanelHandlerBase panelHandlerBase, String object) {
        StringBufferUtil24 stringBufferUtil24 = object2;
        Object object2 = object;
        object = stringBufferUtil24;
        ((StringBufferUtil24)object).iHudElementUtil = iHudElementUtil;
        ((ColorUtil2)object)(panelHandlerBase, (String)object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x1D378324A5FEL;
        int n = IFeatureUtil.getInt_91();
        StringBufferUtil24 stringBufferUtil24 = this;
        if (n != 0) {
            if (stringBufferUtil24.iHudElementUtil.listHudElementUtil4.elementBase != this) return false;
            stringBufferUtil24 = this;
        }
        boolean bl = super.isHovered(d, d2);
        if (n == 0) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    static {
        StringBufferUtil24.doVoid_912();
    }

    private static IdentifierException calcclass_151_428(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1124(long l, long l2) {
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
            case 1 -> 46;
            case 2 -> 0;
            case 3 -> 9;
            case 4 -> 5;
            case 5 -> 32;
            case 6 -> 24;
            case 7 -> 37;
            case 8 -> 31;
            case 9 -> 27;
            case 10 -> 39;
            case 11 -> 8;
            case 12 -> 11;
            case 13 -> 57;
            case 14 -> 6;
            case 15 -> 19;
            case 16 -> 23;
            case 17 -> 1;
            case 18 -> 4;
            case 19 -> 33;
            case 20 -> 50;
            case 21 -> 13;
            case 22 -> 61;
            case 23 -> 18;
            case 24 -> 36;
            case 25 -> 45;
            case 26 -> 40;
            case 27 -> 59;
            case 28 -> 16;
            case 29 -> 55;
            case 30 -> 25;
            case 31 -> 29;
            case 32 -> 35;
            case 33 -> 30;
            case 34 -> 49;
            case 35 -> 62;
            case 36 -> 14;
            case 37 -> 20;
            case 38 -> 38;
            case 39 -> 12;
            case 40 -> 48;
            case 41 -> 21;
            case 42 -> 43;
            case 43 -> 56;
            case 44 -> 53;
            case 45 -> 52;
            case 46 -> 26;
            case 47 -> 41;
            case 48 -> 47;
            case 49 -> 10;
            case 50 -> 15;
            case 51 -> 44;
            case 52 -> 58;
            case 53 -> 22;
            case 54 -> 34;
            case 55 -> 42;
            case 56 -> 28;
            case 57 -> 60;
            case 58 -> 7;
            case 59 -> 3;
            case 60 -> 51;
            case 61 -> 63;
            case 62 -> 54;
            default -> 2;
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
        StringBufferUtil24.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_912() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\f\u0005\"\u0000\rw\u0010\u001f \\\u0017c\u0000\u001ckM\u0013k\u0006\u00191\u0000\u0016o\u0013\u001bk\u0448";
        objectArray[1] = "`w\u0011\u001bJ\u000b|m\u0013GP\u001flnXVT\u0017jk\u0002\u001bQ\u0013\u007fiX\u0443";
        objectArray[2] = "\u00143yKN3\b){\u0017T'\u0018*0\u0006P/\u001e/jKU+\u000b-0\u04ef";
        objectArray[3] = Integer.TYPE;
        StringBufferUtil24.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "hyAw\b\u0007hyV+\u0004\br2V5\u0004\u001duC\u0004lT";
        objectArray[5] = "[,ei%\tG6g5?\u001dW5,$;\u0015Q0vi>\u0011D2,\u0461";
        objectArray[6] = "}%=U98a??\t#,q<t\u0018'$w9.U*={y/\u0012e\b~27\u001e%9P6)\u001e";
        objectArray[7] = "||\u000f<\u001e^ws\u001es\u007fP|x\u001a)";
        objectArray[8] = "8\u000e{$y|*\t{V\u0295\u001ao\u001f99t <\u001fl2";
        objectArray[9] = "W+[!-'E,[S?A\u0002o[:59\u0005bC+Rz\u0005+J4*}\b3[S";
        objectArray[10] = "V`0qzrPeas\u0019\u02afm';ca(\u0014v7f&";
        objectArray[11] = "[\u0005;F1hXY4\u0011L\u01eabR6J7a\u0019\u0019:E(\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u001f|W~L4L|\u0002u>\u0486&.\u0016qEm@(\u0013 G";
    }

    private static Class calcClass_814(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil24.calcInt_1124(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil24.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2442(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2443(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2444(long l, long l2) {
        int n = StringBufferUtil24.calcInt_1124(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil24.calcClass_814(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil24.calcClass_814(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil24.calcField_2442(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil24.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil24.calcField_2443(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil24.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil24.calcClass_814(525585690520924L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2442(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2443(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2444(long l, long l2) {
        int n = StringBufferUtil24.calcInt_1124(l, l2);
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
                clazz3 = StringBufferUtil24.calcClass_814(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil24.calcClass_814(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil24.calcMethod_2442(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil24.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil24.calcClass_814(525585690520924L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil24.calcMethod_2443(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil24.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil24.calcClass_814(525585690520924L, 0L);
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

    private static MethodHandle calcMethodHandle_814(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == '\u00de' || c == 'H' || c == '\u00f3') {
                field = StringBufferUtil24.calcField_2444(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil24.calcMethod_2444(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1131(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil24.calcMethodHandle_814(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1288(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil24.class, "calcObject_1131", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

