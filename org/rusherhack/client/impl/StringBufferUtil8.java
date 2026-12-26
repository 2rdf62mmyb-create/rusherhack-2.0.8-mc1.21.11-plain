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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil8 {
    public static final /* synthetic */ int[] listOfInt;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        long l = VectorUtil.calcUtil3_2(-1446518390339627385L, -7000917687530805211L, MethodHandles.lookup().lookupClass()).calcLong_10(197467768663628L) ^ 0x1A7D226C04B6L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        StringBufferUtil8.doVoid_471();
        listOfInt = new int[EventQuit$Reason.values().length];
        try {
            StringBufferUtil8.listOfInt[EventQuit$Reason.DISCONNECT.ordinal()] = 3 & 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StringBufferUtil8.listOfInt[EventQuit$Reason.GAME_QUIT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int calcInt_525(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 62;
            case 2 -> 21;
            case 3 -> 17;
            case 4 -> 0;
            case 5 -> 50;
            case 6 -> 32;
            case 7 -> 23;
            case 8 -> 41;
            case 9 -> 47;
            case 10 -> 7;
            case 11 -> 42;
            case 12 -> 15;
            case 13 -> 45;
            case 14 -> 26;
            case 15 -> 31;
            case 16 -> 12;
            case 17 -> 3;
            case 18 -> 9;
            case 19 -> 25;
            case 20 -> 60;
            case 21 -> 5;
            case 22 -> 11;
            case 23 -> 2;
            case 24 -> 24;
            case 25 -> 10;
            case 26 -> 14;
            case 27 -> 4;
            case 28 -> 49;
            case 29 -> 51;
            case 30 -> 38;
            case 31 -> 33;
            case 32 -> 52;
            case 33 -> 35;
            case 34 -> 27;
            case 35 -> 30;
            case 36 -> 55;
            case 37 -> 36;
            case 38 -> 8;
            case 39 -> 43;
            case 40 -> 19;
            case 41 -> 22;
            case 42 -> 58;
            case 43 -> 63;
            case 44 -> 1;
            case 45 -> 46;
            case 46 -> 13;
            case 47 -> 37;
            case 48 -> 34;
            case 49 -> 61;
            case 50 -> 40;
            case 51 -> 53;
            case 52 -> 56;
            case 53 -> 44;
            case 54 -> 6;
            case 55 -> 57;
            case 56 -> 16;
            case 57 -> 48;
            case 58 -> 20;
            case 59 -> 18;
            case 60 -> 39;
            case 61 -> 59;
            case 62 -> 54;
            default -> 29;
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
        StringBufferUtil8.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_471() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " \u0015qJ$=<\u000fs\u0016>),\f8\u0007:!*\tbJ78&Is\u00123&;\u00148\u0007:!*\tbJ\u0013>*\tb5#!;CD\u00017; \t";
        objectArray[1] = "l]K(k\u0002EdW2i^_pG1\"O[xA4x\u0002VaMtiZR\u007fP)\"O[xA4x\u0002rgA4x}BxP~^IVbK47";
        objectArray[2] = "ZI\b:~8FS\nfd,VPAw`$PU\u001b:e EWA\u014d";
        objectArray[3] = "\u0001#";
        objectArray[4] = Integer.TYPE;
        StringBufferUtil8.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "LR\u001b\u0007\u000fsG]\nHn}LV\u000e\u0012";
        objectArray[6] = ")8\u0005\u000bN\u0019%z\u0016m?;\nN(4-3\u0013\u0003\u0019V\n\u0014qh\u0015\u0014\u0019";
        objectArray[7] = "\r.\u000eZIO\u0001l\u001d<\tM\u000fh\u0019Gw\u001d\u0001j\u0012BIJ\u000br\u0005<";
        objectArray[8] = "%mp\u000bA6 2bN!(\u001c3pGA(-7z\\N";
        objectArray[9] = "lSX[4a`\u0011K=FKQ#e{LGA4\"[1plVIWsc";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "8\u0002KZ\u000bw4@X<Rf2XWUQ\u001cdIME\fc<T]S5";
    }

    private static Class calcClass_418(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil8.calcInt_525(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil8.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1254(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1255(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1256(long l, long l2) {
        int n = StringBufferUtil8.calcInt_525(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil8.calcClass_418(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil8.calcClass_418(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil8.calcField_1254(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil8.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil8.calcField_1255(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil8.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil8.calcClass_418(384018897572257L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1254(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1255(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1256(long l, long l2) {
        int n = StringBufferUtil8.calcInt_525(l, l2);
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
                clazz3 = StringBufferUtil8.calcClass_418(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil8.calcClass_418(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil8.calcMethod_1254(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil8.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil8.calcClass_418(384018897572257L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil8.calcMethod_1255(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil8.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil8.calcClass_418(384018897572257L, 0L);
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

    private static MethodHandle calcMethodHandle_418(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == 'U' || c == 'o' || c == '\u00c1') {
                field = StringBufferUtil8.calcField_1256(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil8.calcMethod_1256(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_537(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil8.calcMethodHandle_418(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_590(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil8.class, "calcObject_537", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

