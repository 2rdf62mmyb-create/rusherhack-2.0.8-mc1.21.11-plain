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
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.client.particle.Particle;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventPayload;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil2
extends EventPayload {
    private final double doubleValue;
    private final double doubleValue_1;
    @Nullable
    private final ParticleOptions ParticleOptions;
    @Nullable
    private final Particle Particle;
    private final double doubleValue_2;
    private static final long longValue = VectorUtil.calcUtil3_2(2905815169718338674L, -1920899397559825161L, MethodHandles.lookup().lookupClass()).calcLong_10(121189457015219L);
    private static final Object[] listOfObject = new Object[10];
    private static final String[] listOfString = new String[10];

    public double getDouble() {
        long l = longValue ^ 0x42E8BBA5C6FAL;
        return this.doubleValue;
    }

    public Particle getclass_703() {
        long l = longValue ^ 0x4BAA06CDB862L;
        return this.Particle;
    }

    public ParticleOptions getclass_2394() {
        long l = longValue ^ 0x5624C5CE08E8L;
        return this.ParticleOptions;
    }

    public StringBufferUtil2(Particle object, double d, double d2, double d3) {
        StringBufferUtil2 stringBufferUtil2 = stringBufferUtil22;
        StringBufferUtil2 stringBufferUtil22 = object;
        Object object2 = object = stringBufferUtil2;
        Object object3 = object;
        object.ParticleOptions = null;
        object3.Particle = stringBufferUtil22;
        object3.doubleValue_2 = d;
        object2.doubleValue_1 = d2;
        object2.doubleValue = d3;
    }

    public StringBufferUtil2(ParticleOptions object, double d, double d2, double d3) {
        StringBufferUtil2 stringBufferUtil2 = stringBufferUtil22;
        StringBufferUtil2 stringBufferUtil22 = object;
        Object object2 = object = stringBufferUtil2;
        Object object3 = object;
        object.ParticleOptions = stringBufferUtil22;
        object3.Particle = null;
        object3.doubleValue_2 = d;
        object2.doubleValue_1 = d2;
        object2.doubleValue = d3;
    }

    public double getDouble_1() {
        long l = longValue ^ 0x3B9D6BD5D935L;
        return this.doubleValue_2;
    }

    public double getDouble_2() {
        long l = longValue ^ 0x724E80EB429EL;
        return this.doubleValue_1;
    }

    static {
        StringBufferUtil2.doVoid_241();
    }

    private static int calcInt_260(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 5;
            case 2 -> 23;
            case 3 -> 37;
            case 4 -> 34;
            case 5 -> 14;
            case 6 -> 8;
            case 7 -> 38;
            case 8 -> 28;
            case 9 -> 55;
            case 10 -> 33;
            case 11 -> 51;
            case 12 -> 59;
            case 13 -> 63;
            case 14 -> 10;
            case 15 -> 2;
            case 16 -> 7;
            case 17 -> 27;
            case 18 -> 19;
            case 19 -> 22;
            case 20 -> 61;
            case 21 -> 36;
            case 22 -> 6;
            case 23 -> 29;
            case 24 -> 30;
            case 25 -> 49;
            case 26 -> 12;
            case 27 -> 17;
            case 28 -> 62;
            case 29 -> 41;
            case 30 -> 15;
            case 31 -> 50;
            case 32 -> 57;
            case 33 -> 54;
            case 34 -> 44;
            case 35 -> 42;
            case 36 -> 25;
            case 37 -> 16;
            case 38 -> 43;
            case 39 -> 20;
            case 40 -> 53;
            case 41 -> 56;
            case 42 -> 21;
            case 43 -> 11;
            case 44 -> 35;
            case 45 -> 46;
            case 46 -> 40;
            case 47 -> 52;
            case 48 -> 4;
            case 49 -> 1;
            case 50 -> 45;
            case 51 -> 3;
            case 52 -> 26;
            case 53 -> 24;
            case 54 -> 32;
            case 55 -> 48;
            case 56 -> 31;
            case 57 -> 18;
            case 58 -> 0;
            case 59 -> 47;
            case 60 -> 13;
            case 61 -> 9;
            case 62 -> 58;
            default -> 60;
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

    private static void doVoid_241() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+\u001d-J8c7\u0007/\u0016\"w'\u0004d\u0007&\u007f!\u0001>J#{4\u0003d\u0001<s*\u001b9J-w)\nd\u0016/x \n8J\u04ea";
        objectArray[1] = "# dj\u0017m# s6\u001bb9ks(\u001bw>\u001a\"wC0";
        objectArray[2] = Double.TYPE;
        StringBufferUtil2.listOfString[2] = "java/lang/Double";
        objectArray[3] = "@c+\nLw@c<V@xZ(<H@m]Yh\u0014\u0012";
        objectArray[4] = "D)\u001b2opO&\n}\u000e~D-\u000e'";
        objectArray[5] = "szq\u000b!kz'ct\u0511R!+\"\u0006`;'=\"\u0014";
        objectArray[6] = "\r\u0001(xD~\u0004\\:\u0007\u0199G\\T%m@5\u001cA!=";
        objectArray[7] = "~8\u0012U\u0007Qwe\u0000*\u0429h,iAXF\u0001*\u007fAJ";
        objectArray[8] = "|5\u0017id7uh\u0005\u0016\u0246\u000e.6\u001boqo/cEn";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "9u%WxL0(7(\u04d6uk$vZ9\u001cm2vH";
    }

    private static Class calcClass_231(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil2.calcInt_260(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_693(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_694(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_695(long l, long l2) {
        int n = StringBufferUtil2.calcInt_260(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil2.calcClass_231(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil2.calcClass_231(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil2.calcField_693(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil2.calcField_694(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil2.calcClass_231(337860196810327L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_693(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_694(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_695(long l, long l2) {
        int n = StringBufferUtil2.calcInt_260(l, l2);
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
                clazz3 = StringBufferUtil2.calcClass_231(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil2.calcClass_231(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil2.calcMethod_693(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil2.calcClass_231(337860196810327L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil2.calcMethod_694(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil2.calcClass_231(337860196810327L, 0L);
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

    private static MethodHandle calcMethodHandle_231(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'v' || c == '\u00df' || c == '\u00e0' || c == '\u00c5') {
                field = StringBufferUtil2.calcField_695(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil2.calcMethod_695(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_286(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil2.calcMethodHandle_231(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_301(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil2.class, "calcObject_286", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

