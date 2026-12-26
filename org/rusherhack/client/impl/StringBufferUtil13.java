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
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.PlayerSkinUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil13
implements ClientAsset.class_12081 {
    public final /* synthetic */ Identifier Identifier;
    private static final long longValue = VectorUtil.calcUtil3_2(-4436829257084011877L, -5158795452603435364L, MethodHandles.lookup().lookupClass()).calcLong_10(208795323364774L);
    private static final Object[] listOfObject = new Object[4];
    private static final String[] listOfString = new String[4];

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public StringBufferUtil13(PlayerSkinUtil playerSkinUtil, Identifier object) {
        StringBufferUtil13 stringBufferUtil13 = stringBufferUtil132;
        StringBufferUtil13 stringBufferUtil132 = object;
        object = stringBufferUtil13;
        object.Identifier = stringBufferUtil132;
    }

    public Identifier id() {
        long l = longValue ^ 0x52F8701337EEL;
        return this.Identifier;
    }

    public Identifier texturePath() {
        long l = longValue ^ 0x1D3DF7434115L;
        return this.Identifier;
    }

    static {
        StringBufferUtil13.doVoid_652();
    }

    private static int calcInt_777(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 33;
            case 2 -> 51;
            case 3 -> 59;
            case 4 -> 24;
            case 5 -> 9;
            case 6 -> 31;
            case 7 -> 47;
            case 8 -> 57;
            case 9 -> 19;
            case 10 -> 25;
            case 11 -> 16;
            case 12 -> 48;
            case 13 -> 36;
            case 14 -> 63;
            case 15 -> 54;
            case 16 -> 13;
            case 17 -> 62;
            case 18 -> 38;
            case 19 -> 35;
            case 20 -> 43;
            case 21 -> 6;
            case 22 -> 27;
            case 23 -> 20;
            case 24 -> 26;
            case 25 -> 18;
            case 26 -> 12;
            case 27 -> 1;
            case 28 -> 45;
            case 29 -> 53;
            case 30 -> 15;
            case 31 -> 50;
            case 32 -> 8;
            case 33 -> 23;
            case 34 -> 4;
            case 35 -> 3;
            case 36 -> 61;
            case 37 -> 28;
            case 38 -> 0;
            case 39 -> 46;
            case 40 -> 56;
            case 41 -> 7;
            case 42 -> 11;
            case 43 -> 44;
            case 44 -> 55;
            case 45 -> 10;
            case 46 -> 42;
            case 47 -> 32;
            case 48 -> 17;
            case 49 -> 30;
            case 50 -> 49;
            case 51 -> 5;
            case 52 -> 40;
            case 53 -> 22;
            case 54 -> 52;
            case 55 -> 34;
            case 56 -> 37;
            case 57 -> 41;
            case 58 -> 21;
            case 59 -> 14;
            case 60 -> 60;
            case 61 -> 39;
            case 62 -> 58;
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
        StringBufferUtil13.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_652() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0011\n\u0005\t?}\r\u0010\u0007U%i\u001d\u0013LD!a\u001b\u0016\u0016\t$e\u000e\u0014L\u026a";
        objectArray[1] = "\u001c=PUf\b\u001c=G\tj\u0007\u0006vG\u0017j\u0012\u0001\u0007\u0016B=Q";
        objectArray[2] = "89\u00134q^36\u0002{\u0010P8=\u0006!";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "{\bY\u001f+F,[H'\u0452'%\u000b\u001c\u0018qA|WYY";
    }

    private static Class calcClass_576(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil13.calcInt_777(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil13.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1728(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1729(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1730(long l, long l2) {
        int n = StringBufferUtil13.calcInt_777(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil13.calcClass_576(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil13.calcClass_576(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil13.calcField_1728(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil13.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil13.calcField_1729(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil13.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil13.calcClass_576(169967101505458L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1728(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1729(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1730(long l, long l2) {
        int n = StringBufferUtil13.calcInt_777(l, l2);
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
                clazz3 = StringBufferUtil13.calcClass_576(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil13.calcClass_576(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil13.calcMethod_1728(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil13.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil13.calcClass_576(169967101505458L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil13.calcMethod_1729(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil13.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil13.calcClass_576(169967101505458L, 0L);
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

    private static MethodHandle calcMethodHandle_576(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == '\u00e0' || c == 'U' || c == 'f') {
                field = StringBufferUtil13.calcField_1730(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil13.calcMethod_1730(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_773(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil13.calcMethodHandle_576(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_871(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil13.class, "calcObject_773", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

