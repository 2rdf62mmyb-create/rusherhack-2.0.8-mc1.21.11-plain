/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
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
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.local.LocalAccess;

public interface IBindManager {
    public static final long longValue = VectorUtil.calcUtil3_2(-4794652472416823701L, 8704630974286400776L, MethodHandles.lookup().lookupClass()).calcLong_10(196986383738948L);
    public static final Object[] listOfObject = new Object[8];
    public static final String[] listOfString = new String[8];

    public void register(IBindable var1, IKey var2);

    default public void register(IBindable object) {
        long l = longValue ^ 0x3928F8CE9E10L;
        IBindManager iBindManager = object2;
        Object object2 = object;
        object = iBindManager;
        object.register((IBindable)object2, NullKey.INSTANCE);
    }

    public void setBind(String var1, IKey var2);

    public Object2ObjectMap<IBindable, IKey> getBindRegistry();

    public IKey createMouseKey(int var1);

    public IKey getBind(IBindable var1);

    public IKey createKeyboardKey(int var1);

    public IKey parseKey(String var1);

    public void setBind(IBindable var1, IKey var2);

    public void unregister(IBindable var1);

    static {
        IBindManager.doVoid_3();
    }

    private static int calcInt_3(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 57;
            case 2 -> 39;
            case 3 -> 23;
            case 4 -> 53;
            case 5 -> 59;
            case 6 -> 45;
            case 7 -> 54;
            case 8 -> 8;
            case 9 -> 3;
            case 10 -> 4;
            case 11 -> 12;
            case 12 -> 40;
            case 13 -> 15;
            case 14 -> 58;
            case 15 -> 38;
            case 16 -> 47;
            case 17 -> 13;
            case 18 -> 51;
            case 19 -> 33;
            case 20 -> 56;
            case 21 -> 52;
            case 22 -> 55;
            case 23 -> 17;
            case 24 -> 29;
            case 25 -> 28;
            case 26 -> 44;
            case 27 -> 50;
            case 28 -> 35;
            case 29 -> 7;
            case 30 -> 42;
            case 31 -> 41;
            case 32 -> 19;
            case 33 -> 16;
            case 34 -> 14;
            case 35 -> 21;
            case 36 -> 36;
            case 37 -> 32;
            case 38 -> 37;
            case 39 -> 25;
            case 40 -> 63;
            case 41 -> 24;
            case 42 -> 11;
            case 43 -> 31;
            case 44 -> 10;
            case 45 -> 46;
            case 46 -> 34;
            case 47 -> 48;
            case 48 -> 2;
            case 49 -> 0;
            case 50 -> 62;
            case 51 -> 26;
            case 52 -> 49;
            case 53 -> 6;
            case 54 -> 22;
            case 55 -> 5;
            case 56 -> 20;
            case 57 -> 43;
            case 58 -> 18;
            case 59 -> 61;
            case 60 -> 1;
            case 61 -> 27;
            case 62 -> 30;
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
        IBindManager.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_3() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "MTf\bQ.QNdTK:AM/EO2GHu\bB+K\bcOM?\foCOM?oGoGD>P";
        objectArray[1] = "Z.\u0006[\u0013[F4\u0004\u0007\tOV7O\u0016\u000e\\Pr\u0003\u001c\u000fJ\u001b\u0015#\u001c\u000fJT>\r\u0010";
        objectArray[2] = "\u0001N\r795\u001dT\u000fk#!\rWDz$2\u000b\u0012\bp%$@W\u000f`e\t%Y\u0013";
        objectArray[3] = Void.TYPE;
        IBindManager.listOfString[3] = "java/lang/Void";
        objectArray[4] = "2\u0002qN.'.\u0018s\u001243>\u001b8\u00033 8^t\t26s\u001bs\u0019r\u001c(\u001cz+9+";
        objectArray[5] = "~\u001c-f\u0013#u\u0013<)r-~\u00188s";
        objectArray[6] = "B|vR/\u0015Q%\u007fjh\u0014@}m\u0016\u007f\u0003/%+\u0012h\u0014SvxZ{y\u0016}w\u0016x\u0014\u0014bsT\u0012CHvi\u000b(\u0019\u0016m}j";
        Object[] objectArray2 = objectArray;
        objectArray[7] = ";Y\u0013\n#[<BP\u000bIsFkp;\u000fyM0\u0017\u001bvJjY\u0010\u00005K";
    }

    private static Class calcClass_3(long l, long l2) {
        Class<?> clazz = null;
        int n = IBindManager.calcInt_3(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IBindManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_9(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_10(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_11(long l, long l2) {
        int n = IBindManager.calcInt_3(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IBindManager.calcClass_3(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IBindManager.calcClass_3(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IBindManager.calcField_9(clazz3, string2, clazz2)) != null) {
                    IBindManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IBindManager.calcField_10(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IBindManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IBindManager.calcClass_3(357378541561180L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_9(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_10(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_11(long l, long l2) {
        int n = IBindManager.calcInt_3(l, l2);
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
                clazz3 = IBindManager.calcClass_3(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IBindManager.calcClass_3(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IBindManager.calcMethod_9(clazz, string, clazz2, n2, classArray2)) != null) {
                        IBindManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IBindManager.calcClass_3(357378541561180L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IBindManager.calcMethod_10(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IBindManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IBindManager.calcClass_3(357378541561180L, 0L);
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

    private static MethodHandle calcMethodHandle_3(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e4' || c == '\u00f1' || c == '\u00ff' || c == 'w') {
                field = IBindManager.calcField_11(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IBindManager.calcMethod_11(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_4(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IBindManager.calcMethodHandle_3(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_4(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IBindManager.class, "calcObject_4", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

