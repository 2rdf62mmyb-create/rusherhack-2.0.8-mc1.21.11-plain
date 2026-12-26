/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class FontPathData
extends Record
implements INamed {
    private final Font font;
    private final Path path;
    private static final long longValue = VectorUtil.calcUtil3_2(5103081861001244715L, 4375474072402908650L, MethodHandles.lookup().lookupClass()).calcLong_10(129164218326848L);
    private static final Object[] listOfObject = new Object[8];
    private static final String[] listOfString = new String[8];

    public FontPathData(Font font, Path object) {
        FontPathData fontPathData = object2;
        Object object2 = object;
        Object object3 = object = fontPathData;
        ((Record)object)();
        ((FontPathData)object3).font = font;
        ((FontPathData)object3).path = object2;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x1B69888A687FL;
        return this.font.getFontName();
    }

    public Path getPath() {
        long l = longValue ^ 0x239B3027D02L;
        return this.path;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{FontPathData.class, "\u0222;\u014f", "font", "path"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{FontPathData.class, "\u0222;\u014f", "font", "path"}, this);
    }

    public Font getFont() {
        long l = longValue ^ 0x60075BC85A4EL;
        return this.font;
    }

    @Override
    public final boolean equals(Object object) {
        FontPathData fontPathData = object2;
        Object object2 = object;
        object = fontPathData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{FontPathData.class, "\u0222;\u014f", "font", "path"}, object, object2);
    }

    static {
        FontPathData.doVoid_296();
    }

    private static int calcInt_310(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 1;
            case 2 -> 33;
            case 3 -> 29;
            case 4 -> 0;
            case 5 -> 37;
            case 6 -> 3;
            case 7 -> 12;
            case 8 -> 15;
            case 9 -> 9;
            case 10 -> 38;
            case 11 -> 26;
            case 12 -> 55;
            case 13 -> 41;
            case 14 -> 35;
            case 15 -> 8;
            case 16 -> 5;
            case 17 -> 11;
            case 18 -> 28;
            case 19 -> 25;
            case 20 -> 21;
            case 21 -> 60;
            case 22 -> 23;
            case 23 -> 43;
            case 24 -> 30;
            case 25 -> 27;
            case 26 -> 47;
            case 27 -> 40;
            case 28 -> 19;
            case 29 -> 4;
            case 30 -> 31;
            case 31 -> 56;
            case 32 -> 7;
            case 33 -> 46;
            case 34 -> 42;
            case 35 -> 36;
            case 36 -> 16;
            case 37 -> 14;
            case 38 -> 52;
            case 39 -> 6;
            case 40 -> 13;
            case 41 -> 44;
            case 42 -> 57;
            case 43 -> 48;
            case 44 -> 22;
            case 45 -> 20;
            case 46 -> 18;
            case 47 -> 2;
            case 48 -> 45;
            case 49 -> 39;
            case 50 -> 59;
            case 51 -> 24;
            case 52 -> 32;
            case 53 -> 53;
            case 54 -> 63;
            case 55 -> 34;
            case 56 -> 54;
            case 57 -> 17;
            case 58 -> 51;
            case 59 -> 49;
            case 60 -> 62;
            case 61 -> 10;
            case 62 -> 61;
            default -> 58;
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
        FontPathData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_296() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+j\n/\u000eX7p\bs\u0014L'sCb\u0010D!v\u0019/\u0015@4tCs\u0019C }\u001f/\u016f";
        objectArray[1] = "^crhSwCv*O\u0012x@";
        objectArray[2] = "~9L=dTu6]r\u0019Lf1T;";
        objectArray[3] = "\\r9xE\n_|a\u007f\u0002\bS=\u001fx\u001f\f";
        objectArray[4] = "@rS~nDK}B1\u000fJ@vFk";
        objectArray[5] = "\"\bh\fQY(\u0011|nCJ&#}\bPa3\bwn\u0015Y$P&\u0010R\u001d;U\u001a";
        objectArray[6] = "p9|\u000eP\n2>i3\u0203g7fcQT\u0019=\u007fw";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "\u001eVu\u000b!,\\Q`6\u011fA\u001b\u0003}Wc(\u001dR}G";
    }

    private static Class calcClass_274(long l, long l2) {
        Class<?> clazz = null;
        int n = FontPathData.calcInt_310(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FontPathData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_822(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_823(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_824(long l, long l2) {
        int n = FontPathData.calcInt_310(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = FontPathData.calcClass_274(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FontPathData.calcClass_274(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FontPathData.calcField_822(clazz3, string2, clazz2)) != null) {
                    FontPathData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FontPathData.calcField_823(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FontPathData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FontPathData.calcClass_274(318627090507703L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_822(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_823(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_824(long l, long l2) {
        int n = FontPathData.calcInt_310(l, l2);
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
                clazz3 = FontPathData.calcClass_274(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FontPathData.calcClass_274(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FontPathData.calcMethod_822(clazz, string, clazz2, n2, classArray2)) != null) {
                        FontPathData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FontPathData.calcClass_274(318627090507703L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FontPathData.calcMethod_823(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FontPathData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FontPathData.calcClass_274(318627090507703L, 0L);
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

    private static MethodHandle calcMethodHandle_274(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 'c' || c == '\u00f4' || c == 'o') {
                field = FontPathData.calcField_824(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FontPathData.calcMethod_824(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_335(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FontPathData.calcMethodHandle_274(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_354(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FontPathData.class, "calcObject_335", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

