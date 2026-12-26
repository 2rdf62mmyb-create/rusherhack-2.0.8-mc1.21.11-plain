/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class ListView$Column
implements INamed {
    private final String string;
    private final double doubleValue;
    private Comparator<T> comparator;
    private static final long longValue = VectorUtil.calcUtil3_2(-4844349815383330477L, -3210387146081980565L, MethodHandles.lookup().lookupClass()).calcLong_10(37658444463872L);
    private static final Object[] listOfObject = new Object[12];
    private static final String[] listOfString = new String[12];

    public ListView$Column(ListView listView, String object2, double d) {
        long l = longValue ^ 0x1E32FCA9B362L;
        ListView$Column listView$Column = object3;
        Object object3 = object2;
        Object object4 = object2 = listView$Column;
        ((ListView$Column)object4)(listView, (String)object3, null, d);
        ((ListView$Column)object4).setComparator(Comparator.comparing(object -> {
            long l = longValue ^ 0x5830CDCE558L;
            ListView$Column listView$Column = object2;
            Object object2 = object;
            object = listView$Column;
            return ((ListItemContent)object2).getAsString((ListView$Column)object);
        }));
    }

    public ListView$Column(ListView listView, String object) {
        ListView$Column listView$Column = object2;
        Object object2 = object;
        object = listView$Column;
        ((ListView$Column)object)(listView, (String)object2, 1.0);
    }

    public ListView$Column(ListView listView, String string, Comparator<T> object, double d) {
        long l = longValue ^ 0x2FD2128C01C7L;
        ListView$Column listView$Column = object2;
        Object object2 = object;
        Object object3 = object = listView$Column;
        object();
        ((ListView$Column)object).string = string;
        ((ListView$Column)object3).comparator = object2;
        ((ListView$Column)object3).doubleValue = d;
    }

    public void setComparator(Comparator<T> object) {
        long l = longValue ^ 0x453F7619A73AL;
        ListView$Column listView$Column = object2;
        Object object2 = object;
        object = listView$Column;
        ((ListView$Column)object).comparator = object2;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x5245E85CB68FL;
        return this.string;
    }

    public Comparator<T> getComparator() {
        long l = longValue ^ 0x449A1DC7DD57L;
        return this.comparator;
    }

    static {
        ListView$Column.doVoid_159();
    }

    private static int calcInt_167(long l, long l2) {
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
            case 1 -> 10;
            case 2 -> 14;
            case 3 -> 30;
            case 4 -> 44;
            case 5 -> 54;
            case 6 -> 60;
            case 7 -> 38;
            case 8 -> 24;
            case 9 -> 43;
            case 10 -> 52;
            case 11 -> 47;
            case 12 -> 18;
            case 13 -> 59;
            case 14 -> 15;
            case 15 -> 41;
            case 16 -> 26;
            case 17 -> 8;
            case 18 -> 55;
            case 19 -> 4;
            case 20 -> 56;
            case 21 -> 11;
            case 22 -> 39;
            case 23 -> 13;
            case 24 -> 5;
            case 25 -> 42;
            case 26 -> 20;
            case 27 -> 31;
            case 28 -> 28;
            case 29 -> 17;
            case 30 -> 63;
            case 31 -> 33;
            case 32 -> 3;
            case 33 -> 50;
            case 34 -> 36;
            case 35 -> 57;
            case 36 -> 37;
            case 37 -> 48;
            case 38 -> 19;
            case 39 -> 32;
            case 40 -> 27;
            case 41 -> 9;
            case 42 -> 34;
            case 43 -> 0;
            case 44 -> 25;
            case 45 -> 23;
            case 46 -> 46;
            case 47 -> 35;
            case 48 -> 7;
            case 49 -> 12;
            case 50 -> 1;
            case 51 -> 21;
            case 52 -> 29;
            case 53 -> 16;
            case 54 -> 53;
            case 55 -> 51;
            case 56 -> 6;
            case 57 -> 62;
            case 58 -> 22;
            case 59 -> 49;
            case 60 -> 61;
            case 61 -> 58;
            case 62 -> 45;
            default -> 40;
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
        ListView$Column.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_159() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "z6\\$\u0012Uf,^x\bAv/\u0015i\fIp*O$\u0001P|jNcNW|*_e\u0017\u000ec-^}Nl|7O\\\tEb`xe\fUx*";
        objectArray[1] = "\u0012%Td}\u0005\f-N+\u0010\u001f\u00154Cw2\u0004\u00176";
        objectArray[2] = "+D*B\u000b\u0010 K;\rv\b3L2D";
        objectArray[3] = Void.TYPE;
        ListView$Column.listOfString[3] = "java/lang/Void";
        objectArray[4] = "s\u0004;hs\fm\f!';\fw\u00069`2\u00177#8g>\rp\n#";
        objectArray[5] = ")/\\s\u0002>55^/\u0018*%6\u0015>\u001c\"#3Os\u0011;/sN4^</3_2\u0007e%2U)\u0015%2sw4\u0003?\u000f)^03$()^3\u0004";
        objectArray[6] = "?fGAY\u00044iV\u000e8\n?bRT";
        objectArray[7] = "F4\f|d\u0004D?\u0015,_R\u00103#g\u0004A\u0007.\fs_\u0002D#\fs\"S\u001e$j%\"Z\u00013\u0003yePCO";
        objectArray[8] = "f[+\u0007W\r7\u0001,a\u0506p!\\y\u0018\u0007\u000f2\u0000:";
        objectArray[9] = ".r\u0013\u0017\b\u0013=.Pn\\\u000b34D\u0014V\n9L\u0016VU\\<}\u0014P\u000f\u0002V4\u0013PNS)'O\u00137";
        objectArray[10] = "\b6_\u001c\u000fIYlXz\u05674\u000erT\u0006\u001c]R5^D";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "M]Tl\u001c7\u001c\u0007S\n\b'\u000e/_o\u000b#\b\rDm\tJ\nZ\u0006sL5\u0019\u0006E\nI'\u001d\u0018V6\u001eu\u001b\u000f8";
    }

    private static Class calcClass_159(long l, long l2) {
        Class<?> clazz = null;
        int n = ListView$Column.calcInt_167(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListView$Column.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_477(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_478(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_479(long l, long l2) {
        int n = ListView$Column.calcInt_167(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView$Column.calcClass_159(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView$Column.calcClass_159(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView$Column.calcField_477(clazz3, string2, clazz2)) != null) {
                    ListView$Column.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView$Column.calcField_478(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView$Column.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView$Column.calcClass_159(465029116346481L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_477(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_478(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_479(long l, long l2) {
        int n = ListView$Column.calcInt_167(l, l2);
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
                clazz3 = ListView$Column.calcClass_159(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView$Column.calcClass_159(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView$Column.calcMethod_477(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView$Column.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView$Column.calcClass_159(465029116346481L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView$Column.calcMethod_478(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView$Column.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView$Column.calcClass_159(465029116346481L, 0L);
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

    private static MethodHandle calcMethodHandle_159(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == 'O' || c == '\u00f9' || c == '\u00a5') {
                field = ListView$Column.calcField_479(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListView$Column.calcMethod_479(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_192(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListView$Column.calcMethodHandle_159(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_196(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListView$Column.class, "calcObject_192", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

