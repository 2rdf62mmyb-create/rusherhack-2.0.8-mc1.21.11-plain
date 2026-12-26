/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$ListHolder<T>
extends Record {
    private final AtomicBoolean atomicBoolean;
    private final Collection<T> collection;
    private static final long longValue = VectorUtil.calcUtil3_2(-4063734749378719049L, -7627794767610631780L, MethodHandles.lookup().lookupClass()).calcLong_10(41159839927643L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ListSetting$ListHolder.class, "\u0533;\u04ca", "atomicBoolean", "collection"}, this);
    }

    public ListSetting$ListHolder(AtomicBoolean atomicBoolean, Collection<T> object) {
        ListSetting$ListHolder listSetting$ListHolder = object2;
        Object object2 = object;
        Object object3 = object = listSetting$ListHolder;
        ((Record)object)();
        ((ListSetting$ListHolder)object3).atomicBoolean = atomicBoolean;
        ((ListSetting$ListHolder)object3).collection = object2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ListSetting$ListHolder.class, "\u0533;\u04ca", "atomicBoolean", "collection"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ListSetting$ListHolder listSetting$ListHolder = object2;
        Object object2 = object;
        object = listSetting$ListHolder;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ListSetting$ListHolder.class, "\u0533;\u04ca", "atomicBoolean", "collection"}, object, object2);
    }

    public AtomicBoolean toggled() {
        long l = longValue ^ 0x15CB99E4DC0DL;
        return this.atomicBoolean;
    }

    public Collection<T> list() {
        long l = longValue ^ 0x178ECDBC8D68L;
        return this.collection;
    }

    static {
        ListSetting$ListHolder.doVoid_1198();
    }

    private static int calcInt_1489(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 28;
            case 2 -> 7;
            case 3 -> 25;
            case 4 -> 21;
            case 5 -> 2;
            case 6 -> 51;
            case 7 -> 17;
            case 8 -> 50;
            case 9 -> 29;
            case 10 -> 26;
            case 11 -> 32;
            case 12 -> 24;
            case 13 -> 47;
            case 14 -> 16;
            case 15 -> 48;
            case 16 -> 20;
            case 17 -> 3;
            case 18 -> 63;
            case 19 -> 30;
            case 20 -> 58;
            case 21 -> 33;
            case 22 -> 14;
            case 23 -> 22;
            case 24 -> 27;
            case 25 -> 49;
            case 26 -> 9;
            case 27 -> 56;
            case 28 -> 13;
            case 29 -> 60;
            case 30 -> 1;
            case 31 -> 43;
            case 32 -> 35;
            case 33 -> 23;
            case 34 -> 12;
            case 35 -> 8;
            case 36 -> 46;
            case 37 -> 31;
            case 38 -> 42;
            case 39 -> 37;
            case 40 -> 44;
            case 41 -> 11;
            case 42 -> 54;
            case 43 -> 5;
            case 44 -> 15;
            case 45 -> 45;
            case 46 -> 10;
            case 47 -> 55;
            case 48 -> 36;
            case 49 -> 62;
            case 50 -> 6;
            case 51 -> 39;
            case 52 -> 59;
            case 53 -> 38;
            case 54 -> 41;
            case 55 -> 52;
            case 56 -> 34;
            case 57 -> 61;
            case 58 -> 57;
            case 59 -> 18;
            case 60 -> 0;
            case 61 -> 19;
            case 62 -> 53;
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
        ListSetting$ListHolder.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1198() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "jQk|4\u007fvKi .kfH\"1)x`\r\u007f72~lMk|\ncvW_72~lMkv\ncvWD=*n`Q";
        objectArray[1] = "WM\u001e?Y'IE\u0004p4=Q@\r=\u0003;RB";
        objectArray[2] = "O3V\u007fF=Q;L0\u000b'K1Ul\u001a-K&\u000e\u007f\u001c'H;C0)<J?I}*'J>E\u007f\u0006";
        objectArray[3] = "*Ik/)\u0014!Fz`H\u001a*M~:";
        objectArray[4] = "\u0019\u001e\u0004{$\u007f\u0005KB\u0005\u0481\u0013E\u0019U`$.A[\\>";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "I\u0003\u001ew&\u0010UVX\t\u057a|\u0015J\u0018y$\r\u0016DOq";
    }

    private static Class calcClass_1079(long l, long l2) {
        Class<?> clazz = null;
        int n = ListSetting$ListHolder.calcInt_1489(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListSetting$ListHolder.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3237(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3238(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3239(long l, long l2) {
        int n = ListSetting$ListHolder.calcInt_1489(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting$ListHolder.calcClass_1079(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting$ListHolder.calcClass_1079(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting$ListHolder.calcField_3237(clazz3, string2, clazz2)) != null) {
                    ListSetting$ListHolder.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting$ListHolder.calcField_3238(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting$ListHolder.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting$ListHolder.calcClass_1079(271148635409675L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3237(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3238(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3239(long l, long l2) {
        int n = ListSetting$ListHolder.calcInt_1489(l, l2);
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
                clazz3 = ListSetting$ListHolder.calcClass_1079(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting$ListHolder.calcClass_1079(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting$ListHolder.calcMethod_3237(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting$ListHolder.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting$ListHolder.calcClass_1079(271148635409675L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting$ListHolder.calcMethod_3238(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting$ListHolder.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting$ListHolder.calcClass_1079(271148635409675L, 0L);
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

    private static MethodHandle calcMethodHandle_1079(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == '\u00d4' || c == '\u00ce' || c == '\u00d3') {
                field = ListSetting$ListHolder.calcField_3239(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListSetting$ListHolder.calcMethod_3239(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1508(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListSetting$ListHolder.calcMethodHandle_1079(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1714(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$ListHolder.class, "calcObject_1508", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

