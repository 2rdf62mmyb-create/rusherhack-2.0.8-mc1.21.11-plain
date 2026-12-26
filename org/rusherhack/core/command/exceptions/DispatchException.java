/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class DispatchException
extends Exception {
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public DispatchException(String object) {
        DispatchException dispatchException = object2;
        Object object2 = object;
        object = dispatchException;
        ((Exception)object)((String)object2);
    }

    public DispatchException(String string, Throwable throwable) {
        DispatchException dispatchException = throwable2;
        Throwable throwable2 = throwable;
        throwable = dispatchException;
        super(string, throwable2);
    }

    public static String calcString_1200(String string) {
        long l = longValue ^ 0x2B949C23E610L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 3 << (5 >> 2);
        int cfr_ignored_0 = 3 << 3 ^ 3;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 5 << (4 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static void setBool_46(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_2499() {
        return boolValue;
    }

    public static boolean isEnabled_2500() {
        boolean bl = DispatchException.isEnabled_2499();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7916706496669829609L, 552833246386566123L, MethodHandles.lookup().lookupClass()).calcLong_10(69139527305079L);
        long l = longValue ^ 0x1AAFC87A42CFL;
        listOfObject = new Object[13];
        listOfString = new String[13];
        DispatchException.doVoid_1164();
        if (DispatchException.isEnabled_2499()) {
            DispatchException.setBool_46(true);
        }
    }

    private static IdentifierException calcclass_151_559(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1455(long l, long l2) {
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
            case 0 -> 49;
            case 1 -> 16;
            case 2 -> 47;
            case 3 -> 14;
            case 4 -> 40;
            case 5 -> 25;
            case 6 -> 7;
            case 7 -> 33;
            case 8 -> 39;
            case 9 -> 8;
            case 10 -> 61;
            case 11 -> 18;
            case 12 -> 51;
            case 13 -> 1;
            case 14 -> 19;
            case 15 -> 20;
            case 16 -> 45;
            case 17 -> 48;
            case 18 -> 10;
            case 19 -> 6;
            case 20 -> 34;
            case 21 -> 17;
            case 22 -> 43;
            case 23 -> 29;
            case 24 -> 60;
            case 25 -> 54;
            case 26 -> 21;
            case 27 -> 37;
            case 28 -> 5;
            case 29 -> 63;
            case 30 -> 0;
            case 31 -> 41;
            case 32 -> 28;
            case 33 -> 12;
            case 34 -> 30;
            case 35 -> 31;
            case 36 -> 56;
            case 37 -> 59;
            case 38 -> 38;
            case 39 -> 53;
            case 40 -> 42;
            case 41 -> 2;
            case 42 -> 58;
            case 43 -> 3;
            case 44 -> 55;
            case 45 -> 23;
            case 46 -> 50;
            case 47 -> 46;
            case 48 -> 13;
            case 49 -> 52;
            case 50 -> 62;
            case 51 -> 36;
            case 52 -> 11;
            case 53 -> 27;
            case 54 -> 44;
            case 55 -> 24;
            case 56 -> 9;
            case 57 -> 32;
            case 58 -> 57;
            case 59 -> 22;
            case 60 -> 4;
            case 61 -> 35;
            case 62 -> 26;
            default -> 15;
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
        DispatchException.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1164() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Y\r{eQ\u001bE\u0017y9K\u000fU\u00142(L\u001cSQ\u007f$N\u0003W\u0011xeF\u0016U\u001al?J\u0001X\f2\u000fJ\u001dF\u001eh(K+N\u001cy;W\u0007Y\u0011";
        objectArray[1] = Boolean.TYPE;
        DispatchException.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        DispatchException.listOfString[2] = "java/lang/Void";
        objectArray[3] = ">\u0011FFk\u001a5\u001eW\t\u0016\u0002&\u0019^@";
        objectArray[4] = Integer.TYPE;
        DispatchException.listOfString[4] = "java/lang/Integer";
        objectArray[5] = Character.TYPE;
        DispatchException.listOfString[5] = "java/lang/Character";
        objectArray[6] = "g;l\u0013\u0012ag;{O\u001en}p{Q\u001e{z\u0001)\bN";
        objectArray[7] = "0!3\u0013\u0016/;.\"\\w!0%&\u0006";
        objectArray[8] = "\u001d\r\"7\rLY]a[\u044fu\u001bY80\u0018\u001f_\u0007=8aLM\u001db&\u0005\u000fDQ2[";
        objectArray[9] = "O%_O(u\tb\n\u001aSt\u00156Kb/\u001fN`C\u0015jx\u001a$\u000b\u0013S$\u0005?^F2t\u001faS+";
        objectArray[10] = "3nn,!qu);yZ\u007fdro4:\u001b2+rvc|fo:pZ";
        objectArray[11] = "5\u0003B\u000eoMqS\u0001bjt6\u0016U\u001fr\u00126\u0000QY\u0003Hs\u0005B\u0013eHe\u0001\u0004b";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "<N\u0007\u0003LLx\u001eDo\u02a6u:\u001a\u001d\u0004Y\u001f~D\u0018\f ";
    }

    private static Class calcClass_1045(long l, long l2) {
        Class<?> clazz = null;
        int n = DispatchException.calcInt_1455(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DispatchException.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3135(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3136(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3137(long l, long l2) {
        int n = DispatchException.calcInt_1455(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = DispatchException.calcClass_1045(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DispatchException.calcClass_1045(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DispatchException.calcField_3135(clazz3, string2, clazz2)) != null) {
                    DispatchException.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DispatchException.calcField_3136(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DispatchException.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DispatchException.calcClass_1045(531186956820684L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3135(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3136(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3137(long l, long l2) {
        int n = DispatchException.calcInt_1455(l, l2);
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
                clazz3 = DispatchException.calcClass_1045(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DispatchException.calcClass_1045(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DispatchException.calcMethod_3135(clazz, string, clazz2, n2, classArray2)) != null) {
                        DispatchException.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DispatchException.calcClass_1045(531186956820684L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DispatchException.calcMethod_3136(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DispatchException.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DispatchException.calcClass_1045(531186956820684L, 0L);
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

    private static MethodHandle calcMethodHandle_1045(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == '\u00d5' || c == 'E' || c == 'C') {
                field = DispatchException.calcField_3137(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DispatchException.calcMethod_3137(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1464(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DispatchException.calcMethodHandle_1045(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1670(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DispatchException.class, "calcObject_1464", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

