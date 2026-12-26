/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.panel;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.local.LocalAccess;

public interface IPanelItem
extends IRenderable2D,
IClickable,
ITypeable {
    public static final long longValue = VectorUtil.calcUtil3_2(3627541604100423223L, 5659916951994310043L, MethodHandles.lookup().lookupClass()).calcLong_10(27309159860864L);
    public static final Object[] listOfObject = new Object[5];
    public static final String[] listOfString = new String[5];

    public double getWidth();

    public double getHeight(boolean var1);

    public boolean isHovered(double var1, double var3, boolean var5);

    @Override
    default public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x291991AE53FBL;
        return this.isHovered(d, d2, (3 & 5) != 0);
    }

    default public boolean isVisible() {
        return (2 ^ 3) != 0;
    }

    static {
        IPanelItem.doVoid_135();
    }

    private static int calcInt_141(long l, long l2) {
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
            case 0 -> 61;
            case 1 -> 42;
            case 2 -> 34;
            case 3 -> 4;
            case 4 -> 0;
            case 5 -> 8;
            case 6 -> 60;
            case 7 -> 43;
            case 8 -> 52;
            case 9 -> 37;
            case 10 -> 13;
            case 11 -> 41;
            case 12 -> 57;
            case 13 -> 5;
            case 14 -> 29;
            case 15 -> 63;
            case 16 -> 55;
            case 17 -> 2;
            case 18 -> 39;
            case 19 -> 58;
            case 20 -> 35;
            case 21 -> 54;
            case 22 -> 18;
            case 23 -> 50;
            case 24 -> 56;
            case 25 -> 45;
            case 26 -> 53;
            case 27 -> 62;
            case 28 -> 27;
            case 29 -> 9;
            case 30 -> 46;
            case 31 -> 51;
            case 32 -> 49;
            case 33 -> 1;
            case 34 -> 23;
            case 35 -> 7;
            case 36 -> 17;
            case 37 -> 15;
            case 38 -> 14;
            case 39 -> 40;
            case 40 -> 11;
            case 41 -> 48;
            case 42 -> 32;
            case 43 -> 59;
            case 44 -> 44;
            case 45 -> 24;
            case 46 -> 30;
            case 47 -> 21;
            case 48 -> 20;
            case 49 -> 22;
            case 50 -> 38;
            case 51 -> 16;
            case 52 -> 6;
            case 53 -> 10;
            case 54 -> 12;
            case 55 -> 47;
            case 56 -> 25;
            case 57 -> 31;
            case 58 -> 36;
            case 59 -> 33;
            case 60 -> 28;
            case 61 -> 19;
            case 62 -> 3;
            default -> 26;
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
        IPanelItem.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_135() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0007%--\u0014f\u001b?/q\u000er\u000b<d`\nz\r9>-\u0007c\u0001y?jHc\t9/oHZ86$f\nZ\u001c2'";
        objectArray[1] = Double.TYPE;
        IPanelItem.listOfString[1] = "java/lang/Double";
        objectArray[2] = Boolean.TYPE;
        IPanelItem.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = "\u001b9!\u007fA\u0014\u0010600 \u001a\u001b=4j";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "\u001b&#\u000eD!^9q3\u001e!d 0^\u00057HGw\u000b\u00131X&s]\u0014g$~v_\u0014&Ez XBZ\u001d&?\u0002G=_{7Y\u007fcE6\u007f\u000b\u0018!\u0018>$3";
    }

    private static Class calcClass_135(long l, long l2) {
        Class<?> clazz = null;
        int n = IPanelItem.calcInt_141(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IPanelItem.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_405(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_406(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_407(long l, long l2) {
        int n = IPanelItem.calcInt_141(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IPanelItem.calcClass_135(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IPanelItem.calcClass_135(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IPanelItem.calcField_405(clazz3, string2, clazz2)) != null) {
                    IPanelItem.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IPanelItem.calcField_406(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IPanelItem.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IPanelItem.calcClass_135(277485726860434L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_405(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_406(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_407(long l, long l2) {
        int n = IPanelItem.calcInt_141(l, l2);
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
                clazz3 = IPanelItem.calcClass_135(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IPanelItem.calcClass_135(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IPanelItem.calcMethod_405(clazz, string, clazz2, n2, classArray2)) != null) {
                        IPanelItem.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IPanelItem.calcClass_135(277485726860434L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IPanelItem.calcMethod_406(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IPanelItem.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IPanelItem.calcClass_135(277485726860434L, 0L);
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

    private static MethodHandle calcMethodHandle_135(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c2' || c == '\u00de' || c == '\u00f2' || c == 'Y') {
                field = IPanelItem.calcField_407(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IPanelItem.calcMethod_407(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_166(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IPanelItem.calcMethodHandle_135(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_169(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IPanelItem.class, "calcObject_166", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

