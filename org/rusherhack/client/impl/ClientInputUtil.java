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
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.ClientInput;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ClientInputUtil
extends ClientInput {
    private static final long longValue = VectorUtil.calcUtil3_2(2089836444584142722L, 4520779499861367900L, MethodHandles.lookup().lookupClass()).calcLong_10(111511814380659L);
    private static final Object[] listOfObject = new Object[8];
    private static final String[] listOfString = new String[8];

    private ClientInputUtil() {
    }

    public void method_3129() {
        long l = longValue ^ 0x307063050720L;
        this.keyPresses = net.minecraft.world.entity.player.Input.EMPTY;
        this.moveVector = Vec2.ZERO;
        super.method_3129();
    }

    static {
        ClientInputUtil.doVoid_207();
    }

    private static int calcInt_231(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 10;
            case 2 -> 53;
            case 3 -> 48;
            case 4 -> 22;
            case 5 -> 15;
            case 6 -> 36;
            case 7 -> 37;
            case 8 -> 39;
            case 9 -> 60;
            case 10 -> 35;
            case 11 -> 44;
            case 12 -> 54;
            case 13 -> 0;
            case 14 -> 31;
            case 15 -> 23;
            case 16 -> 59;
            case 17 -> 42;
            case 18 -> 6;
            case 19 -> 11;
            case 20 -> 17;
            case 21 -> 25;
            case 22 -> 8;
            case 23 -> 41;
            case 24 -> 24;
            case 25 -> 16;
            case 26 -> 3;
            case 27 -> 29;
            case 28 -> 19;
            case 29 -> 13;
            case 30 -> 21;
            case 31 -> 51;
            case 32 -> 7;
            case 33 -> 50;
            case 34 -> 43;
            case 35 -> 33;
            case 36 -> 61;
            case 37 -> 9;
            case 38 -> 34;
            case 39 -> 52;
            case 40 -> 45;
            case 41 -> 4;
            case 42 -> 30;
            case 43 -> 28;
            case 44 -> 20;
            case 45 -> 2;
            case 46 -> 49;
            case 47 -> 46;
            case 48 -> 1;
            case 49 -> 47;
            case 50 -> 55;
            case 51 -> 26;
            case 52 -> 58;
            case 53 -> 62;
            case 54 -> 38;
            case 55 -> 14;
            case 56 -> 27;
            case 57 -> 63;
            case 58 -> 32;
            case 59 -> 40;
            case 60 -> 57;
            case 61 -> 56;
            case 62 -> 5;
            default -> 12;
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
        ClientInputUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_207() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001d\u000bF>!j\u0001\u0011Db;~\u0011\u0012\u000fs?v\u0017\u0017U>:r\u0002\u0015\u000f@";
        objectArray[1] = "fS\u001ayw\u001ffS\r%{\u0010|\u0018\r;{\u0005{i_g+N=";
        objectArray[2] = "m\u0017\u0002$\u0017*m\u0017\u0015x\u001b%w\\\u0015f\u001b0p-D>K";
        objectArray[3] = "5\n~4\fS>\u0005o{m]5\u000ek!";
        objectArray[4] = "FW'$`\u000e\u0017\u001d\"\u00192\u000f\u0010\t*NaRDP{\u0019eUL\u0010)p'\u0004\u0000\u0010";
        objectArray[5] = "A.L\fX.\u0004n\u001c\u0016\"*\u0019=E\u0010u}Cl\u0019|\u001b:\u0015 [\u0016^zE:";
        objectArray[6] = "z=\u0014ksp+w\u0011V!q,c\u0019\u0001r-q9EVvn,w\u000f<3.|m";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "\u0012Mu\u001e\\*P\u001c9\u001e3-J\u001b \u000fd~\u0017NuS3z\u0010G9\fZ8A\u000b9";
    }

    private static Class calcClass_206(long l, long l2) {
        Class<?> clazz = null;
        int n = ClientInputUtil.calcInt_231(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ClientInputUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_618(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_619(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_620(long l, long l2) {
        int n = ClientInputUtil.calcInt_231(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ClientInputUtil.calcClass_206(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClientInputUtil.calcClass_206(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClientInputUtil.calcField_618(clazz3, string2, clazz2)) != null) {
                    ClientInputUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClientInputUtil.calcField_619(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClientInputUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClientInputUtil.calcClass_206(264717224619512L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_618(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_619(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_620(long l, long l2) {
        int n = ClientInputUtil.calcInt_231(l, l2);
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
                clazz3 = ClientInputUtil.calcClass_206(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClientInputUtil.calcClass_206(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClientInputUtil.calcMethod_618(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClientInputUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClientInputUtil.calcClass_206(264717224619512L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClientInputUtil.calcMethod_619(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClientInputUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClientInputUtil.calcClass_206(264717224619512L, 0L);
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

    private static MethodHandle calcMethodHandle_206(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == '\u00d8' || c == '\u00f0' || c == 'P') {
                field = ClientInputUtil.calcField_620(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ClientInputUtil.calcMethod_620(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_253(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ClientInputUtil.calcMethodHandle_206(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_264(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClientInputUtil.class, "calcObject_253", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

