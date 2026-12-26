/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui;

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
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public abstract class ScaledElementBase
extends ElementBase {
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public double getScaledHeight() {
        long l = longValue ^ 0x476E727206E7L;
        return this.getHeight() * this.getScale();
    }

    public double getScaledWidth() {
        long l = longValue ^ 0x207B0DB039FBL;
        return this.getWidth() * this.getScale();
    }

    public double getScale() {
        return 1.0;
    }

    public static void setBool_4(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_114() {
        return boolValue;
    }

    public static boolean isEnabled_115() {
        boolean bl = ScaledElementBase.isEnabled_114();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(6996241656033701684L, -3443657332895927196L, MethodHandles.lookup().lookupClass()).calcLong_10(151857562238671L);
        long l = longValue ^ 0x5D152F33E394L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        ScaledElementBase.doVoid_132();
        if (!ScaledElementBase.isEnabled_114()) {
            ScaledElementBase.setBool_4(true);
        }
    }

    private static IdentifierException calcclass_151_67(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_138(long l, long l2) {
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
            case 0 -> 37;
            case 1 -> 23;
            case 2 -> 56;
            case 3 -> 54;
            case 4 -> 61;
            case 5 -> 45;
            case 6 -> 46;
            case 7 -> 1;
            case 8 -> 39;
            case 9 -> 0;
            case 10 -> 10;
            case 11 -> 63;
            case 12 -> 21;
            case 13 -> 26;
            case 14 -> 25;
            case 15 -> 35;
            case 16 -> 32;
            case 17 -> 30;
            case 18 -> 44;
            case 19 -> 8;
            case 20 -> 6;
            case 21 -> 14;
            case 22 -> 12;
            case 23 -> 50;
            case 24 -> 2;
            case 25 -> 43;
            case 26 -> 60;
            case 27 -> 62;
            case 28 -> 42;
            case 29 -> 15;
            case 30 -> 49;
            case 31 -> 57;
            case 32 -> 9;
            case 33 -> 24;
            case 34 -> 48;
            case 35 -> 16;
            case 36 -> 31;
            case 37 -> 5;
            case 38 -> 27;
            case 39 -> 34;
            case 40 -> 29;
            case 41 -> 52;
            case 42 -> 41;
            case 43 -> 22;
            case 44 -> 18;
            case 45 -> 40;
            case 46 -> 3;
            case 47 -> 13;
            case 48 -> 19;
            case 49 -> 20;
            case 50 -> 4;
            case 51 -> 36;
            case 52 -> 58;
            case 53 -> 7;
            case 54 -> 55;
            case 55 -> 11;
            case 56 -> 38;
            case 57 -> 33;
            case 58 -> 47;
            case 59 -> 53;
            case 60 -> 51;
            case 61 -> 17;
            case 62 -> 28;
            default -> 59;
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
        ScaledElementBase.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_132() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Q\"O\u001dZ\u001fM8MA@\u000b];\u0006PD\u0003[>\\\u001dI\u001aW~]Z\u00069]1DVL/R5EVF\u001e|1[V";
        objectArray[1] = Double.TYPE;
        ScaledElementBase.listOfString[1] = "java/lang/Double";
        objectArray[2] = "mm84Okqw:hU\u007fatqyQwgq+4\\nk1*s\u0013[nz2\u007fSj@~,\u007f";
        objectArray[3] = Boolean.TYPE;
        ScaledElementBase.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        ScaledElementBase.listOfString[4] = "java/lang/Void";
        objectArray[5] = "\rG\u001d;v>\u0006H\ft\u00170\rC\b.";
        objectArray[6] = "#\"T0SPs#Z_\u055d t J!MCu0E8+\u001bvi\f$T[*+\u000f_";
        objectArray[7] = "@mV\u000f|R\u0010lX`kOQM^\t`O-jTYdFV/H\u001e\u0004";
        objectArray[8] = "k-52\u0003\b()m7y\u0001?1\u000f?\u0015\u00122M,?@\u000e66i#\u0007n";
        objectArray[9] = "\bZD6<gK^\u001c3Fn\\Fa7'nQF!&'8Q^Zc;\u007f1";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u0013O6\u0007n\u001bCN8h\u013ckDM(\u0016p\bE]'\u000f\u0016";
    }

    private static Class calcClass_132(long l, long l2) {
        Class<?> clazz = null;
        int n = ScaledElementBase.calcInt_138(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScaledElementBase.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_396(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_397(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_398(long l, long l2) {
        int n = ScaledElementBase.calcInt_138(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ScaledElementBase.calcClass_132(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScaledElementBase.calcClass_132(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScaledElementBase.calcField_396(clazz3, string2, clazz2)) != null) {
                    ScaledElementBase.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScaledElementBase.calcField_397(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScaledElementBase.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScaledElementBase.calcClass_132(397053165668878L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_396(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_397(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_398(long l, long l2) {
        int n = ScaledElementBase.calcInt_138(l, l2);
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
                clazz3 = ScaledElementBase.calcClass_132(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScaledElementBase.calcClass_132(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScaledElementBase.calcMethod_396(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScaledElementBase.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScaledElementBase.calcClass_132(397053165668878L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScaledElementBase.calcMethod_397(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScaledElementBase.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScaledElementBase.calcClass_132(397053165668878L, 0L);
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

    private static MethodHandle calcMethodHandle_132(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == 'n' || c == 'V' || c == '\u00e2') {
                field = ScaledElementBase.calcField_398(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'V' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScaledElementBase.calcMethod_398(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_163(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScaledElementBase.calcMethodHandle_132(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_166(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScaledElementBase.class, "calcObject_163", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

