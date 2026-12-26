/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.LivingEntity;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventLivingEntity;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil2
extends EventLivingEntity {
    private static final long longValue = VectorUtil.calcUtil3_2(-5797716231802596024L, -4216144817785988337L, MethodHandles.lookup().lookupClass()).calcLong_10(270307279999775L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    public StringBufferUtil2(LivingEntity class_13092, float f) {
        float f2 = f;
        StringBufferUtil2 stringBufferUtil2 = this;
        super(class_13092, f2);
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x256F93E7E9CFL;
        return Stage.ON;
    }

    public void setFloat_15(float f) {
        long l = longValue ^ 0x687E0BE9DF94L;
        float f2 = f;
        StringBufferUtil2 stringBufferUtil2 = this;
        stringBufferUtil2.floatValue = f2;
    }

    static {
        StringBufferUtil2.doVoid_266();
    }

    private static int calcInt_287(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 39;
            case 2 -> 24;
            case 3 -> 3;
            case 4 -> 58;
            case 5 -> 7;
            case 6 -> 17;
            case 7 -> 25;
            case 8 -> 22;
            case 9 -> 11;
            case 10 -> 49;
            case 11 -> 32;
            case 12 -> 4;
            case 13 -> 56;
            case 14 -> 10;
            case 15 -> 31;
            case 16 -> 61;
            case 17 -> 41;
            case 18 -> 62;
            case 19 -> 19;
            case 20 -> 23;
            case 21 -> 5;
            case 22 -> 13;
            case 23 -> 15;
            case 24 -> 20;
            case 25 -> 2;
            case 26 -> 33;
            case 27 -> 28;
            case 28 -> 42;
            case 29 -> 46;
            case 30 -> 55;
            case 31 -> 34;
            case 32 -> 44;
            case 33 -> 52;
            case 34 -> 16;
            case 35 -> 30;
            case 36 -> 59;
            case 37 -> 6;
            case 38 -> 53;
            case 39 -> 26;
            case 40 -> 36;
            case 41 -> 18;
            case 42 -> 21;
            case 43 -> 57;
            case 44 -> 54;
            case 45 -> 14;
            case 46 -> 47;
            case 47 -> 29;
            case 48 -> 12;
            case 49 -> 60;
            case 50 -> 40;
            case 51 -> 1;
            case 52 -> 0;
            case 53 -> 63;
            case 54 -> 51;
            case 55 -> 35;
            case 56 -> 37;
            case 57 -> 50;
            case 58 -> 43;
            case 59 -> 9;
            case 60 -> 48;
            case 61 -> 27;
            case 62 -> 45;
            default -> 38;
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
        StringBufferUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_266() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\fz0\b^h\u0010`2TD|\u0000cyE@t\u0006f#\bEp\u0013dyCZx\r|$\bK|\u000emy\u00c9";
        objectArray[1] = Float.TYPE;
        StringBufferUtil2.listOfString[1] = "java/lang/Float";
        objectArray[2] = "\f|t+5F\u0010fvw/R\u0000e=f(A\u0006 vs\"]\u0017 `q&T\u0006 @q&T\u0006";
        objectArray[3] = "y\u001bp<Bzr\u0014as#ty\u001fe)";
        objectArray[4] = "wgr4^\u001e6h!O\u03f1fs.rr\t\u001d%s%/";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "9C!e+\u0004}Xa>Z'F&if+\u0006qB-}k]";
    }

    private static Class calcClass_256(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil2.calcInt_287(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_768(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_769(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_770(long l, long l2) {
        int n = StringBufferUtil2.calcInt_287(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil2.calcClass_256(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil2.calcClass_256(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil2.calcField_768(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil2.calcField_769(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil2.calcClass_256(279044117547324L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_768(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_769(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_770(long l, long l2) {
        int n = StringBufferUtil2.calcInt_287(l, l2);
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
                clazz3 = StringBufferUtil2.calcClass_256(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil2.calcClass_256(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil2.calcMethod_768(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil2.calcClass_256(279044117547324L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil2.calcMethod_769(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil2.calcClass_256(279044117547324L, 0L);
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

    private static MethodHandle calcMethodHandle_256(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == 'T' || c == 'b' || c == 'A') {
                field = StringBufferUtil2.calcField_770(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil2.calcMethod_770(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_311(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil2.calcMethodHandle_256(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_327(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil2.class, "calcObject_311", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

