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
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil {
    public static final /* synthetic */ int[] CONST_593;
    public static final /* synthetic */ int[] CONST_594;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-5281120226818296378L, -8004584517090478377L, MethodHandles.lookup().lookupClass()).calcLong_10(65691942927352L) ^ 0x5854359FAABEL;
        listOfObject = new Object[21];
        listOfString = new String[21];
        StringBufferUtil.doVoid_225();
        CONST_594 = new int[ServerboundPlayerActionPacket.class_2847.values().length];
        try {
            StringBufferUtil.CONST_594[ServerboundPlayerActionPacket.class_2847.START_DESTROY_BLOCK.ordinal()] = 4 ^ 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_594[ServerboundPlayerActionPacket.class_2847.STOP_DESTROY_BLOCK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_594[ServerboundPlayerActionPacket.class_2847.ABORT_DESTROY_BLOCK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        CONST_593 = new int[Stage.values().length];
        try {
            StringBufferUtil.CONST_593[Stage.PRE.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_593[Stage.ON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_593[Stage.POST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_244(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 0;
            case 2 -> 37;
            case 3 -> 63;
            case 4 -> 41;
            case 5 -> 45;
            case 6 -> 40;
            case 7 -> 7;
            case 8 -> 18;
            case 9 -> 44;
            case 10 -> 55;
            case 11 -> 15;
            case 12 -> 36;
            case 13 -> 20;
            case 14 -> 43;
            case 15 -> 54;
            case 16 -> 53;
            case 17 -> 59;
            case 18 -> 62;
            case 19 -> 46;
            case 20 -> 58;
            case 21 -> 56;
            case 22 -> 13;
            case 23 -> 57;
            case 24 -> 60;
            case 25 -> 19;
            case 26 -> 32;
            case 27 -> 28;
            case 28 -> 49;
            case 29 -> 33;
            case 30 -> 10;
            case 31 -> 12;
            case 32 -> 3;
            case 33 -> 5;
            case 34 -> 29;
            case 35 -> 61;
            case 36 -> 21;
            case 37 -> 14;
            case 38 -> 31;
            case 39 -> 4;
            case 40 -> 16;
            case 41 -> 47;
            case 42 -> 8;
            case 43 -> 34;
            case 44 -> 27;
            case 45 -> 25;
            case 46 -> 2;
            case 47 -> 30;
            case 48 -> 24;
            case 49 -> 6;
            case 50 -> 38;
            case 51 -> 50;
            case 52 -> 11;
            case 53 -> 52;
            case 54 -> 48;
            case 55 -> 1;
            case 56 -> 22;
            case 57 -> 35;
            case 58 -> 9;
            case 59 -> 17;
            case 60 -> 39;
            case 61 -> 51;
            case 62 -> 23;
            default -> 42;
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
        StringBufferUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_225() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "q`\tSL3q`\u001e\u000f@<k+\u001e\u0011@)lZOE\u0015l;f\u0011\u001cR)@7EI\u0016";
        objectArray[1] = "\u0005i\u001bRh%\u0019s\u0019\u000er1\tpR\u001fv9\u000fu\bRs=\u001awR\u001f";
        objectArray[2] = "\b8";
        objectArray[3] = "?\b9Ym\u0016#\u0012;\u0005w\u00023\u0011p\u0014p\u00115T;\u0001z\r$T-\u0003~\u00045T\r\u0003~\u00045";
        objectArray[4] = Integer.TYPE;
        StringBufferUtil.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "eU";
        objectArray[6] = "\u0007\u0003\u0001MI\u0001.:\u001dWK]4.\rT\u0000L3=\u000b\u0011KY9!\u001a\u0011][=(\u000b\u0011}[=(\u000b\u0004";
        objectArray[7] = "y=K\u0013;9O\u0018K\u0013,eC\u0017QX,{C\u0002V)}/\u0016G\u0001\u0015#vQ\u0002zDw#\u0015J";
        objectArray[8] = "eQce<~n^r*]peUvp";
        objectArray[9] = "\u000b\u001e\u0015-e\u000b@\t\u00119\u0017KX\u0002\u0017=l5\r\u0003\no{N[\u0005Z6\u0017";
        objectArray[10] = "z\u0005P3\u001f \"\u000b\u0011L\u00195\u007fT\u000e%\u001aO)G\u000b+\u001f7/G\u001a+~";
        objectArray[11] = "On\u0010\u0000=\u0015\u0017`Q\u007f\"\u0013B#E\u0004\\FX4\u0019\u0013d\u0007T:B\u007f";
        objectArray[12] = "9\u0007'g\"ia\tf\u0018-g=SsOz<a\t/\u0018*6hH~wr8)";
        objectArray[13] = "as3\u001d],bi>#\u03f3O\"~ \u0012H0}g-]";
        objectArray[14] = "$g\u000172\u0018op\u0005#@~DR~p8Ycm@;/]w";
        objectArray[15] = ")\u0000\u0001:X'q\u000e@EW)-TU\u0012\u0000rq\u000f\u0000EPxxOX*\bv9";
        objectArray[16] = "Z:\u000599s\u0011-\u0001-K*\u001a.\u001b\"\")`x\b',,\u0018~\b6,M";
        objectArray[17] = "w@{U\t <W\u007fA{Y\u000b8>P\u0004c?\u0006uG\u0000w";
        objectArray[18] = "q&rOAC)(30NMur&g\u0019\u0016))q0I\u001c i+_\u0011\u0012a";
        objectArray[19] = "`m,\fJ7+z(\u00188Q\u001dN\u000fq\u0002q%h!OIf!|";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "\u007f%\u0002Dl\u001d|?\u000fz\u017d~<(\u0011Ky\u0001c1\u001c\u0004";
    }

    private static Class calcClass_215(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil.calcInt_244(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_645(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_646(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_647(long l, long l2) {
        int n = StringBufferUtil.calcInt_244(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil.calcClass_215(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil.calcClass_215(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil.calcField_645(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil.calcField_646(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil.calcClass_215(617501526989622L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_645(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_646(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_647(long l, long l2) {
        int n = StringBufferUtil.calcInt_244(l, l2);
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
                clazz3 = StringBufferUtil.calcClass_215(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil.calcClass_215(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil.calcMethod_645(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil.calcClass_215(617501526989622L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil.calcMethod_646(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil.calcClass_215(617501526989622L, 0L);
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

    private static MethodHandle calcMethodHandle_215(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00b5' || c == '\u00f6' || c == 'F' || c == '\u00d4') {
                field = StringBufferUtil.calcField_647(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil.calcMethod_647(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_268(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil.calcMethodHandle_215(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_282(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil.class, "calcObject_268", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

