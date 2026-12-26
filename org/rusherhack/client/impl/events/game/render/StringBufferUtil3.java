/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.Camera;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventCamera;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil3
extends EventCamera {
    private Entity Entity;
    private static final long longValue = VectorUtil.calcUtil3_2(-2444543468708490766L, -7428808806074153970L, MethodHandles.lookup().lookupClass()).calcLong_10(172186363509727L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    public Entity getclass_1297() {
        long l = longValue ^ 0x10B2D4C558FL;
        StringBufferUtil3 stringBufferUtil3 = this;
        return stringBufferUtil3.Entity;
    }

    public StringBufferUtil3(Camera class_41842, Entity object) {
        long l = longValue ^ 0x734C4358D797L;
        StringBufferUtil3 stringBufferUtil3 = stringBufferUtil32;
        StringBufferUtil3 stringBufferUtil32 = object;
        Object object2 = object = stringBufferUtil3;
        super(class_41842);
        StringBufferUtil3 stringBufferUtil33 = stringBufferUtil32;
        Object object3 = object2;
        ((StringBufferUtil3)object3).Entity = stringBufferUtil33;
    }

    public void setclass_1297(Entity object) {
        long l = longValue ^ 0x2E6939F4073AL;
        StringBufferUtil3 stringBufferUtil3 = stringBufferUtil32;
        StringBufferUtil3 stringBufferUtil32 = object;
        object = stringBufferUtil3;
        StringBufferUtil3 stringBufferUtil33 = stringBufferUtil32;
        Object object2 = object;
        ((StringBufferUtil3)object2).Entity = stringBufferUtil33;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        StringBufferUtil3.doVoid_245();
    }

    private static int calcInt_266(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 35;
            case 2 -> 40;
            case 3 -> 52;
            case 4 -> 8;
            case 5 -> 51;
            case 6 -> 14;
            case 7 -> 53;
            case 8 -> 50;
            case 9 -> 43;
            case 10 -> 3;
            case 11 -> 26;
            case 12 -> 55;
            case 13 -> 9;
            case 14 -> 57;
            case 15 -> 60;
            case 16 -> 16;
            case 17 -> 17;
            case 18 -> 48;
            case 19 -> 25;
            case 20 -> 18;
            case 21 -> 15;
            case 22 -> 1;
            case 23 -> 5;
            case 24 -> 27;
            case 25 -> 47;
            case 26 -> 49;
            case 27 -> 31;
            case 28 -> 0;
            case 29 -> 23;
            case 30 -> 12;
            case 31 -> 30;
            case 32 -> 62;
            case 33 -> 44;
            case 34 -> 37;
            case 35 -> 21;
            case 36 -> 4;
            case 37 -> 61;
            case 38 -> 10;
            case 39 -> 11;
            case 40 -> 39;
            case 41 -> 42;
            case 42 -> 2;
            case 43 -> 38;
            case 44 -> 33;
            case 45 -> 22;
            case 46 -> 45;
            case 47 -> 46;
            case 48 -> 63;
            case 49 -> 13;
            case 50 -> 41;
            case 51 -> 20;
            case 52 -> 28;
            case 53 -> 36;
            case 54 -> 24;
            case 55 -> 34;
            case 56 -> 59;
            case 57 -> 32;
            case 58 -> 54;
            case 59 -> 7;
            case 60 -> 56;
            case 61 -> 58;
            case 62 -> 6;
            default -> 19;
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
        StringBufferUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_245() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0013\u0014J5+\b\u000f\u000eHi1\u001c\u001f\r\u0003x5\u0014\u0019\bY50\u0010\f\n\u0003~/\u0018\u0012\u0012^5>\u001c\u0011\u0003\u0003i<\u0013\u0018\u0003_5\u0534";
        objectArray[1] = ":(0}y\u001b:('!u\u0014 c'?u\u0001'\u0012ua-E";
        objectArray[2] = ":\u0011\u0015\u0004\u0002}1\u001e\u0004Kcs:\u0015\u0000\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "P\u0019\u001dV;*]\u0015S.\u01d7M\u0004\u0011MRq!@\u0017\u0014\u001f";
    }

    private static Class calcClass_235(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil3.calcInt_266(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_705(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_706(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_707(long l, long l2) {
        int n = StringBufferUtil3.calcInt_266(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil3.calcClass_235(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil3.calcClass_235(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil3.calcField_705(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil3.calcField_706(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil3.calcClass_235(163186544784590L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_705(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_706(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_707(long l, long l2) {
        int n = StringBufferUtil3.calcInt_266(l, l2);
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
                clazz3 = StringBufferUtil3.calcClass_235(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil3.calcClass_235(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil3.calcMethod_705(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil3.calcClass_235(163186544784590L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil3.calcMethod_706(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil3.calcClass_235(163186544784590L, 0L);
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

    private static MethodHandle calcMethodHandle_235(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == '\u00e0' || c == '$' || c == 'i') {
                field = StringBufferUtil3.calcField_707(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil3.calcMethod_707(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_290(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil3.calcMethodHandle_235(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_306(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil3.class, "calcObject_290", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

