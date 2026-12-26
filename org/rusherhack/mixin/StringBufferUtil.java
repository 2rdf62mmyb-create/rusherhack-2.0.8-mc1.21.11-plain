/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.ReachMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil {
    public static final /* synthetic */ int[] CONST_4366;
    public static final /* synthetic */ int[] CONST_4367;
    public static final /* synthetic */ int[] listOfInt;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-6199903712241601600L, 2181929647799809285L, MethodHandles.lookup().lookupClass()).calcLong_10(252062099111222L) ^ 0x3F5C697BDE6CL;
        listOfObject = new Object[28];
        listOfString = new String[28];
        StringBufferUtil.doVoid_1218();
        listOfInt = new int[ReachMode.values().length];
        try {
            StringBufferUtil.listOfInt[ReachMode.NORMAL.ordinal()] = 5 >> 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.listOfInt[ReachMode.INFINITE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        CONST_4366 = new int[Dimension.values().length];
        try {
            StringBufferUtil.CONST_4366[Dimension.OVERWORLD.ordinal()] = 4 ^ 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_4366[Dimension.NETHER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_4366[Dimension.END.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        CONST_4367 = new int[Stage.values().length];
        try {
            StringBufferUtil.CONST_4367[Stage.PRE.ordinal()] = 2 ^ 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil.CONST_4367[Stage.POST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_1513(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 55;
            case 2 -> 52;
            case 3 -> 50;
            case 4 -> 33;
            case 5 -> 3;
            case 6 -> 58;
            case 7 -> 51;
            case 8 -> 26;
            case 9 -> 40;
            case 10 -> 61;
            case 11 -> 10;
            case 12 -> 60;
            case 13 -> 30;
            case 14 -> 43;
            case 15 -> 12;
            case 16 -> 27;
            case 17 -> 19;
            case 18 -> 16;
            case 19 -> 35;
            case 20 -> 15;
            case 21 -> 28;
            case 22 -> 20;
            case 23 -> 6;
            case 24 -> 62;
            case 25 -> 18;
            case 26 -> 44;
            case 27 -> 31;
            case 28 -> 45;
            case 29 -> 38;
            case 30 -> 49;
            case 31 -> 34;
            case 32 -> 41;
            case 33 -> 7;
            case 34 -> 21;
            case 35 -> 2;
            case 36 -> 0;
            case 37 -> 36;
            case 38 -> 8;
            case 39 -> 9;
            case 40 -> 42;
            case 41 -> 39;
            case 42 -> 57;
            case 43 -> 54;
            case 44 -> 37;
            case 45 -> 63;
            case 46 -> 4;
            case 47 -> 32;
            case 48 -> 56;
            case 49 -> 13;
            case 50 -> 11;
            case 51 -> 48;
            case 52 -> 5;
            case 53 -> 29;
            case 54 -> 1;
            case 55 -> 25;
            case 56 -> 22;
            case 57 -> 47;
            case 58 -> 59;
            case 59 -> 53;
            case 60 -> 17;
            case 61 -> 46;
            case 62 -> 14;
            default -> 24;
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

    private static void doVoid_1218() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";zu~\u000fv'`w\"\u0015b7c<3\u0011j1ff~\u001cs=&g$\u0014o'&}2\u0017f7|a~9j9m|#\u0014l:";
        objectArray[1] = "\u000e4M\u0018=\u0016\u0012.OD'\u0002\u0002-\u0004U#\n\u0004(^\u0018&\u000e\u0011*\u0004\u01b5";
        objectArray[2] = Integer.TYPE;
        StringBufferUtil.listOfString[2] = "java/lang/Integer";
        objectArray[3] = "vQ*-\u001cLjK(q\u0006XzHcn\u0007ApMc\u0137";
        objectArray[4] = "\u007f_";
        objectArray[5] = "R\u0003\fQb&N\u0019\u000e\rx2^\u001aE\u001c\u007f!X_\u000e\tu=I_\u0018\u000bq4X_8\u000bq4X";
        objectArray[6] = "}\u0011";
        objectArray[7] = "%\u001e;7XY\f''-Z\u0005\u001637.\u0011\u0014\u0012;1+KY\u0017?$)\u0011\u01f4E";
        objectArray[8] = "\f_yjQ@%fepS\u001c?rus\u0018\r8as6S\u00182}b6E\u001a6ts6e\u001a6ts#";
        objectArray[9] = "l5";
        objectArray[10] = "G\u0003LHn\u0000n:PRl\\t.@Q'Mp&FT}\u0000}?J\u0014|Zu#P\u0014fLv*@Nz\u0000X&N_g]u M\u0001";
        objectArray[11] = "\u0016d\rEEA\u001dk\u001c\n$O\u0016`\u0018P";
        objectArray[12] = "\u0019rk\u001dE\u001a\t(.clc?J=[\u001d[\u0017u-\u0001X";
        objectArray[13] = "DC)[y\u0013HG-:@.l\u007f\n~\u0006\u001bOP\"E|\u0017KT";
        objectArray[14] = "\u001d\u0019~\u001f\u0018H\u0011\u001dz~\u0000H\u0003\u0001r\u0017\u00032V\u001aq\u0006\fU\u0005Q/Eg";
        objectArray[15] = "\u0006Z(\u00049@BV9\u0002R\u0456<\n/\u001b-\u001cR[0L6";
        objectArray[16] = "L8o-\u001f-\u0016?-ba\u000b*M\u0017nY+\u000f~i4^i@";
        objectArray[17] = "\u0011\u0000Bt<tK\u0007\u0000;BmWT[m+n-\u0001@n:aJR\u000b0y\n";
        objectArray[18] = "\u00188}JMk\\4lL&e\"hzUY7L9e\u0002B";
        objectArray[19] = ">R\u001eZ^\".\b[$]g8\u000bDM^\u001dm\u0010G\\Qz>[\u0019\u001f:";
        objectArray[20] = "P}{R0\\\\y\u007f31OFy|HO\u001b\u001fx-\t)^\\~r3";
        objectArray[21] = "ErD--(Iv@L\u0013\u0014yJh\r\u000e\u001f7yW&3-MuS\"";
        objectArray[22] = "t\u001du\u0000V\u0015.\u001a7O(\u0015!Ap\u0012Skv\u001fm\u0002LR'[h\u000e(";
        objectArray[23] = "Td{1\u0001\u0010\u0010hj7j\u05f3n4|.\u0015L\u0000ecy\u000e";
        objectArray[24] = "KbzE`Q[8?;C0l\u0000\u0019|^*mZ,\u00038\u0010Ee<Y}";
        objectArray[25] = "1w;0g\u0003!-~NEq\u0007\u000fJ\u0014\u0003Vcsy*<F96";
        objectArray[26] = "Lo6>C\u001e\\5s@YHB*g;'\u001e\u001aopy\u0019[\u0017)0@";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "\u0007`\b@sm]gJ\u000f\rK|\u0003,?1+C'\u000eAk,\u0001h";
    }

    private static Class calcClass_1099(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil.calcInt_1513(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3297(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3298(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3299(long l, long l2) {
        int n = StringBufferUtil.calcInt_1513(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil.calcClass_1099(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil.calcClass_1099(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil.calcField_3297(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil.calcField_3298(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil.calcClass_1099(805572162044486L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3297(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3298(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3299(long l, long l2) {
        int n = StringBufferUtil.calcInt_1513(l, l2);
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
                clazz3 = StringBufferUtil.calcClass_1099(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil.calcClass_1099(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil.calcMethod_3297(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil.calcClass_1099(805572162044486L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil.calcMethod_3298(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil.calcClass_1099(805572162044486L, 0L);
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

    private static MethodHandle calcMethodHandle_1099(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == '\u00d1' || c == '\u00a2' || c == '\u00cb') {
                field = StringBufferUtil.calcField_3299(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil.calcMethod_3299(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1531(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil.calcMethodHandle_1099(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1740(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil.class, "calcObject_1531", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

