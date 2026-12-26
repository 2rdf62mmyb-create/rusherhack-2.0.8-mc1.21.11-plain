/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.JsonObjectUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class FileData
extends Record {
    private final File file;
    private final JsonObjectUtil jsonObjectUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(-1557031883963598277L, -7819720666387910037L, MethodHandles.lookup().lookupClass()).calcLong_10(45514874506129L);
    private static final Object[] listOfObject = new Object[6];
    private static final String[] listOfString = new String[6];

    @Override
    public final boolean equals(Object object) {
        FileData fileData = object2;
        Object object2 = object;
        object = fileData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{FileData.class, "\u04ae;\u03aa", "file", "jsonObjectUtil"}, object, object2);
    }

    public FileData(File file, JsonObjectUtil object) {
        FileData fileData = object2;
        Object object2 = object;
        Object object3 = object = fileData;
        ((Record)object)();
        ((FileData)object3).file = file;
        ((FileData)object3).jsonObjectUtil = object2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{FileData.class, "\u04ae;\u03aa", "file", "jsonObjectUtil"}, this);
    }

    public JsonObjectUtil getJsonObjectUtil() {
        long l = longValue ^ 0x4887FC6F10B3L;
        return this.jsonObjectUtil;
    }

    public File getFile() {
        long l = longValue ^ 0x1FF134DAFD1EL;
        return this.file;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{FileData.class, "\u04ae;\u03aa", "file", "jsonObjectUtil"}, this);
    }

    static {
        FileData.doVoid_1122();
    }

    private static int calcInt_1407(long l, long l2) {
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
            case 1 -> 6;
            case 2 -> 14;
            case 3 -> 1;
            case 4 -> 29;
            case 5 -> 42;
            case 6 -> 25;
            case 7 -> 3;
            case 8 -> 9;
            case 9 -> 50;
            case 10 -> 2;
            case 11 -> 13;
            case 12 -> 33;
            case 13 -> 53;
            case 14 -> 38;
            case 15 -> 15;
            case 16 -> 0;
            case 17 -> 24;
            case 18 -> 21;
            case 19 -> 5;
            case 20 -> 46;
            case 21 -> 20;
            case 22 -> 17;
            case 23 -> 61;
            case 24 -> 35;
            case 25 -> 10;
            case 26 -> 57;
            case 27 -> 7;
            case 28 -> 8;
            case 29 -> 19;
            case 30 -> 4;
            case 31 -> 16;
            case 32 -> 23;
            case 33 -> 62;
            case 34 -> 55;
            case 35 -> 60;
            case 36 -> 58;
            case 37 -> 36;
            case 38 -> 51;
            case 39 -> 47;
            case 40 -> 48;
            case 41 -> 18;
            case 42 -> 27;
            case 43 -> 28;
            case 44 -> 44;
            case 45 -> 37;
            case 46 -> 31;
            case 47 -> 12;
            case 48 -> 59;
            case 49 -> 45;
            case 50 -> 11;
            case 51 -> 56;
            case 52 -> 52;
            case 53 -> 49;
            case 54 -> 34;
            case 55 -> 54;
            case 56 -> 22;
            case 57 -> 63;
            case 58 -> 43;
            case 59 -> 30;
            case 60 -> 41;
            case 61 -> 40;
            case 62 -> 32;
            default -> 26;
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
        FileData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1122() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "{\u0012\b>Kzg\b\nbQnw\u000bAsUfq\u000e\u001b>\u0344";
        objectArray[1] = "`2!?\u001b\"e}\u00117Y.";
        objectArray[2] = "h{ET<ktaG\b&\u007fdb\f\u0019\"wbgVT'swe\f\u03f2";
        objectArray[3] = "&\bBk\u0000e-\u0007S$ak&\fW~";
        objectArray[4] = "m.\u0019\u001cF'g-\u0017g\u049f\\sl\u001d\u0007\u0000mz+H";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "1,^\u0000\u0005\u000f;/P{\u03d8tej_\u0014\u0006Ngl\u000e\u0007";
    }

    private static Class calcClass_1006(long l, long l2) {
        Class<?> clazz = null;
        int n = FileData.calcInt_1407(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FileData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3018(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3019(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3020(long l, long l2) {
        int n = FileData.calcInt_1407(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = FileData.calcClass_1006(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileData.calcClass_1006(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileData.calcField_3018(clazz3, string2, clazz2)) != null) {
                    FileData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileData.calcField_3019(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileData.calcClass_1006(267907907775410L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3018(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3019(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3020(long l, long l2) {
        int n = FileData.calcInt_1407(l, l2);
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
                clazz3 = FileData.calcClass_1006(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileData.calcClass_1006(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileData.calcMethod_3018(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileData.calcClass_1006(267907907775410L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileData.calcMethod_3019(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileData.calcClass_1006(267907907775410L, 0L);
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

    private static MethodHandle calcMethodHandle_1006(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'K' || c == 'v' || c == 'y' || c == '\u00ee') {
                field = FileData.calcField_3020(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FileData.calcMethod_3020(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1418(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FileData.calcMethodHandle_1006(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1619(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FileData.class, "calcObject_1418", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

