/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public interface IGraphic {
    public static final long longValue = VectorUtil.calcUtil3_2(-1881172548494773936L, 2937814212847427627L, MethodHandles.lookup().lookupClass()).calcLong_10(226154630653549L);
    public static final Object[] listOfObject = new Object[4];
    public static final String[] listOfString = new String[4];

    @Deprecated
    default public InputStream getInputStream() {
        long l = longValue ^ 0x13C86188D1D0L;
        return this.openInputStream();
    }

    public InputStream openInputStream();

    public int getYOffset();

    public int getXOffset();

    public int getHeight();

    public int getWidth();

    static {
        IGraphic.doVoid_104();
    }

    private static int calcInt_110(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 53;
            case 2 -> 43;
            case 3 -> 37;
            case 4 -> 49;
            case 5 -> 52;
            case 6 -> 39;
            case 7 -> 40;
            case 8 -> 28;
            case 9 -> 5;
            case 10 -> 3;
            case 11 -> 25;
            case 12 -> 13;
            case 13 -> 2;
            case 14 -> 17;
            case 15 -> 42;
            case 16 -> 26;
            case 17 -> 20;
            case 18 -> 57;
            case 19 -> 63;
            case 20 -> 61;
            case 21 -> 55;
            case 22 -> 48;
            case 23 -> 8;
            case 24 -> 12;
            case 25 -> 1;
            case 26 -> 10;
            case 27 -> 33;
            case 28 -> 22;
            case 29 -> 44;
            case 30 -> 15;
            case 31 -> 34;
            case 32 -> 9;
            case 33 -> 35;
            case 34 -> 14;
            case 35 -> 36;
            case 36 -> 19;
            case 37 -> 16;
            case 38 -> 59;
            case 39 -> 7;
            case 40 -> 27;
            case 41 -> 50;
            case 42 -> 60;
            case 43 -> 21;
            case 44 -> 54;
            case 45 -> 51;
            case 46 -> 30;
            case 47 -> 38;
            case 48 -> 23;
            case 49 -> 47;
            case 50 -> 18;
            case 51 -> 46;
            case 52 -> 11;
            case 53 -> 45;
            case 54 -> 32;
            case 55 -> 56;
            case 56 -> 62;
            case 57 -> 41;
            case 58 -> 0;
            case 59 -> 58;
            case 60 -> 24;
            case 61 -> 6;
            case 62 -> 29;
            default -> 4;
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
        IGraphic.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_104() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006){-\t8\u001a3yq\u0013,\n02`\u0017$\f5h-\u001a=\u0000unf\u0015)\f)2d\t,\u00193u`U\u0004.)}s\u0013$\n";
        objectArray[1] = "Y1\\fkD\\~ci5XG\u0003^u L^";
        objectArray[2] = "\u001aw0(Q\f\u0011x!g0\u0002\u001as%=";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "w\u001856&mxZ!N\"tu\u0001\u000b(=qd<64(e}gs\")lq\u001a6${3\u0018";
    }

    private static Class calcClass_104(long l, long l2) {
        Class<?> clazz = null;
        int n = IGraphic.calcInt_110(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IGraphic.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_312(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_313(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_314(long l, long l2) {
        int n = IGraphic.calcInt_110(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IGraphic.calcClass_104(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IGraphic.calcClass_104(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IGraphic.calcField_312(clazz3, string2, clazz2)) != null) {
                    IGraphic.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IGraphic.calcField_313(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IGraphic.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IGraphic.calcClass_104(176313175969147L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_312(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_313(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_314(long l, long l2) {
        int n = IGraphic.calcInt_110(l, l2);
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
                clazz3 = IGraphic.calcClass_104(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IGraphic.calcClass_104(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IGraphic.calcMethod_312(clazz, string, clazz2, n2, classArray2)) != null) {
                        IGraphic.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IGraphic.calcClass_104(176313175969147L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IGraphic.calcMethod_313(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IGraphic.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IGraphic.calcClass_104(176313175969147L, 0L);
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

    private static MethodHandle calcMethodHandle_104(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == 'Q' || c == 'n' || c == 'F') {
                field = IGraphic.calcField_314(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IGraphic.calcMethod_314(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_122(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IGraphic.calcMethodHandle_104(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_125(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IGraphic.class, "calcObject_122", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

