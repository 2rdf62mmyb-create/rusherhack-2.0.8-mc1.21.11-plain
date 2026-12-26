/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class MemFix {
    private static final Map<String, String> MAP = new HashMap<String, String>();
    private static final Map<String, String> BY_OLD = new HashMap<String, String>();
    private static final Map<String, String> REV = new HashMap<String, String>();
    private static final Map<String, String> REVF = new HashMap<String, String>();

    private static String descOf(Class<?>[] classArray) {
        StringBuilder stringBuilder = new StringBuilder("(");
        for (Class<?> clazz : classArray) {
            if (clazz == null) {
                stringBuilder.append("Ljava/lang/Object;");
                continue;
            }
            stringBuilder.append(MemFix.typeDesc(clazz));
        }
        return stringBuilder.append(")").toString();
    }

    private static String typeDesc(Class<?> clazz) {
        if (clazz.isPrimitive()) {
            return MemFix.prim(clazz);
        }
        String string = clazz.getName().replace('.', '/');
        return clazz.isArray() ? string : "L" + string + ";";
    }

    private static String prim(Class<?> clazz) {
        if (clazz == Integer.TYPE) {
            return "I";
        }
        if (clazz == Void.TYPE) {
            return "V";
        }
        if (clazz == Boolean.TYPE) {
            return "Z";
        }
        if (clazz == Byte.TYPE) {
            return "B";
        }
        if (clazz == Character.TYPE) {
            return "C";
        }
        if (clazz == Short.TYPE) {
            return "S";
        }
        if (clazz == Long.TYPE) {
            return "J";
        }
        if (clazz == Float.TYPE) {
            return "F";
        }
        if (clazz == Double.TYPE) {
            return "D";
        }
        return "V";
    }

    public static Field field(Class<?> clazz, String string) throws NoSuchFieldException {
        String string2 = clazz.getName() + "|F|" + string;
        String string3 = MAP.get(string2);
        if (string3 == null) {
            string3 = BY_OLD.get(string);
        }
        for (Class<?> clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            if (string3 != null) {
                try {
                    return clazz2.getDeclaredField(string3);
                }
                catch (NoSuchFieldException noSuchFieldException) {
                    // empty catch block
                }
            }
            try {
                return clazz2.getDeclaredField(string);
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
        }
        throw new NoSuchFieldException(clazz.getName() + "." + string);
    }

    public static Method declaredMethod(Class<?> clazz, String string, Class<?>[] classArray) throws NoSuchMethodException {
        return MemFix.method0(clazz, string, classArray, true);
    }

    public static Method method(Class<?> clazz, String string, Class<?>[] classArray) throws NoSuchMethodException {
        return MemFix.method0(clazz, string, classArray, false);
    }

    private static Method method0(Class<?> clazz, String string, Class<?>[] classArray, boolean bl) throws NoSuchMethodException {
        Object[] objectArray;
        String string2 = MemFix.descOf(classArray);
        String string3 = MAP.get(clazz.getName() + "|M|" + string + "|" + string2);
        if (string3 == null) {
            string3 = BY_OLD.get(string + string2);
        }
        if (string3 == null) {
            string3 = BY_OLD.get(string);
        }
        Object[] objectArray2 = objectArray = classArray == null ? new Class[]{} : classArray;
        if (string3 != null) {
            try {
                return bl ? clazz.getDeclaredMethod(string3, (Class<?>[])objectArray) : clazz.getMethod(string3, (Class<?>[])objectArray);
            }
            catch (NoSuchMethodException noSuchMethodException) {
                // empty catch block
            }
        }
        try {
            return bl ? clazz.getDeclaredMethod(string, (Class<?>[])objectArray) : clazz.getMethod(string, (Class<?>[])objectArray);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            if (string3 != null) {
                for (Method method : clazz.getDeclaredMethods()) {
                    if (!method.getName().equals(string3) || !Arrays.equals(method.getParameterTypes(), objectArray)) continue;
                    return method;
                }
            }
            throw new NoSuchMethodException(clazz.getName() + "." + string + string2);
        }
    }

    public static MethodHandle findStatic(MethodHandles.Lookup lookup, Class<?> clazz, String string, MethodType methodType) throws Exception {
        String string2 = MemFix.mapName(clazz, string, methodType.toMethodDescriptorString());
        try {
            return lookup.findStatic(clazz, string2, methodType);
        }
        catch (Exception exception) {
            try {
                return lookup.findVirtual(clazz, string2, methodType);
            }
            catch (Exception exception2) {
                return lookup.findSpecial(clazz, string2, methodType, clazz);
            }
        }
    }

    public static MethodHandle findVirtual(MethodHandles.Lookup lookup, Class<?> clazz, String string, MethodType methodType) throws Exception {
        String string2 = MemFix.mapName(clazz, string, methodType.toMethodDescriptorString());
        try {
            return lookup.findVirtual(clazz, string2, methodType);
        }
        catch (Exception exception) {
            try {
                return lookup.findStatic(clazz, string2, methodType);
            }
            catch (Exception exception2) {
                return lookup.findSpecial(clazz, string2, methodType, clazz);
            }
        }
    }

    public static MethodHandle findSpecial(MethodHandles.Lookup lookup, Class<?> clazz, String string, MethodType methodType, Class<?> clazz2) throws Exception {
        String string2 = MemFix.mapName(clazz, string, methodType.toMethodDescriptorString());
        try {
            return lookup.findSpecial(clazz, string2, methodType, clazz2);
        }
        catch (Exception exception) {
            try {
                return lookup.findStatic(clazz, string2, methodType);
            }
            catch (Exception exception2) {
                return lookup.findVirtual(clazz, string2, methodType);
            }
        }
    }

    public static MethodHandle findGetter(MethodHandles.Lookup lookup, Class<?> clazz, String string, Class<?> clazz2) throws Exception {
        return lookup.findGetter(clazz, MemFix.mapField(clazz, string), clazz2);
    }

    public static MethodHandle findSetter(MethodHandles.Lookup lookup, Class<?> clazz, String string, Class<?> clazz2) throws Exception {
        return lookup.findSetter(clazz, MemFix.mapField(clazz, string), clazz2);
    }

    public static MethodHandle findStaticGetter(MethodHandles.Lookup lookup, Class<?> clazz, String string, Class<?> clazz2) throws Exception {
        return lookup.findStaticGetter(clazz, MemFix.mapField(clazz, string), clazz2);
    }

    public static MethodHandle findStaticSetter(MethodHandles.Lookup lookup, Class<?> clazz, String string, Class<?> clazz2) throws Exception {
        return lookup.findStaticSetter(clazz, MemFix.mapField(clazz, string), clazz2);
    }

    private static String mapField(Class<?> clazz, String string) {
        String string2 = MAP.get(clazz.getName() + "|F|" + string);
        if (string2 == null) {
            for (Field field : clazz.getDeclaredFields()) {
                if (!MemFix.fieldName(field).equals(string)) continue;
                return field.getName();
            }
            if ("0" != null && !MemFix.isAscii(string)) {
                return string;
            }
        }
        return string2;
    }

    private static String mapName(Class<?> clazz, String string, String string2) {
        String string3 = MAP.get(clazz.getName() + "|M|" + string + "|" + string2);
        if (string3 == null) {
            for (Method method : clazz.getDeclaredMethods()) {
                if (!MemFix.methodName(method).equals(string) || !MemFix.desc(method).equals(string2)) continue;
                return method.getName();
            }
            if ("0" != null && !MemFix.isAscii(string)) {
                return string;
            }
        }
        return string3;
    }

    private static boolean isAscii(String string) {
        for (int i = 0; i < string.length(); ++i) {
            if (string.charAt(i) <= '\u007f') continue;
            return false;
        }
        return true;
    }

    private static String desc(Method method) {
        StringBuilder stringBuilder = new StringBuilder(MemFix.descOf(method.getParameterTypes()));
        Class<?> clazz = method.getReturnType();
        stringBuilder.append(MemFix.typeDesc(clazz));
        return stringBuilder.toString();
    }

    public static String mapFieldName(Class<?> clazz, String string) {
        if (clazz == null || string == null) {
            return string;
        }
        String string2 = MAP.get(clazz.getName() + "|F|" + string);
        if (string2 != null) {
            return string2;
        }
        for (Class<?> clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            String string3 = MAP.get(clazz2.getName() + "|F|" + string);
            if (string3 == null) continue;
            return string3;
        }
        return string;
    }

    public static String mapMethodName(Class<?> clazz, String string) {
        Object object;
        if (clazz == null || string == null) {
            return string;
        }
        Class clazz2 = MAP.entrySet().iterator();
        while (clazz2.hasNext()) {
            object = clazz2.next();
        }
        for (clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            object = clazz2.getName() + "|M|" + string + "|";
            for (Map.Entry<String, String> entry : MAP.entrySet()) {
                if (!entry.getKey().startsWith((String)object)) continue;
                return entry.getValue();
            }
        }
        return string;
    }

    public static String methodName(Method method) {
        if (method == null) {
            return null;
        }
        String string = method.getDeclaringClass().getName();
        String string2 = string + "|M|" + method.getName() + "|" + MemFix.desc(method);
        String string3 = REV.get(string2);
        if ("0" == null || string2.contains("MixinHelper")) {
            // empty if block
        }
        return string3 != null ? string3 : method.getName();
    }

    public static String fieldName(Field field) {
        if (field == null) {
            return null;
        }
        String string = field.getDeclaringClass().getName() + "|F|" + field.getName();
        String string2 = REVF.get(string);
        return string2 != null ? string2 : field.getName();
    }

    public static String codepoints(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length(); ++i) {
            stringBuilder.append(String.format("U+%04X ", string.charAt(i)));
        }
        return stringBuilder.toString();
    }

    public static boolean nameEquals(String string, Object object) {
        boolean bl = string.equals(object);
        return bl;
    }

    private static List<Class> hier(Class clazz) {
        ArrayList<Class> arrayList = new ArrayList<Class>();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(clazz);
        while (!arrayDeque.isEmpty()) {
            Class clazz2 = (Class)arrayDeque.poll();
            if (clazz2 == null || arrayList.contains(clazz2)) continue;
            arrayList.add(clazz2);
            if (clazz2.getSuperclass() != null) {
                arrayDeque.add(clazz2.getSuperclass());
            }
            for (Class<?> clazz3 : clazz2.getInterfaces()) {
                if (clazz3 == null) continue;
                arrayDeque.add(clazz3);
            }
        }
        return arrayList;
    }

    public static Method findMethod(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        if (clazz == null || clazz2 == null || n > 0 && classArray == null) {
            return null;
        }
        List<Class> list = MemFix.hier(clazz);
        for (Class clazz3 : list) {
            for (Method method : clazz3.getDeclaredMethods()) {
                if (method.getReturnType() != clazz2 || method.getParameterCount() != n || string == null || !string.equals(MemFix.methodName(method))) continue;
                Class<?>[] classArray2 = method.getParameterTypes();
                boolean bl = true;
                for (int i = 0; i < n; ++i) {
                    if (classArray2[i] == classArray[i]) continue;
                    bl = false;
                    break;
                }
                if (!bl) continue;
                return method;
            }
        }
        Object object = null;
        int n2 = 0;
        for (Class clazz4 : list) {
            for (Method method : clazz4.getDeclaredMethods()) {
                if (method.getReturnType() != clazz2 || method.getParameterCount() != n) continue;
                Class<?>[] classArray3 = method.getParameterTypes();
                boolean bl = true;
                for (int i = 0; i < n; ++i) {
                    if (classArray3[i] == classArray[i]) continue;
                    bl = false;
                    break;
                }
                if (!bl) continue;
                object = method;
                ++n2;
            }
        }
        if (n2 == 1) {
            return object;
        }
        return null;
    }

    public static Field findField(Class clazz, String string, Class clazz2) {
        if (clazz == null || clazz2 == null) {
            return null;
        }
        List<Class> list = MemFix.hier(clazz);
        for (Class clazz3 : list) {
            for (Field field : clazz3.getDeclaredFields()) {
                if (field.getType() != clazz2 || string == null || !string.equals(MemFix.fieldName(field))) continue;
                return field;
            }
        }
        Object object = null;
        int n = 0;
        for (Class clazz4 : list) {
            for (Field field : clazz4.getDeclaredFields()) {
                if (field.getType() != clazz2) continue;
                object = field;
                ++n;
            }
        }
        if (n == 1) {
            return object;
        }
        return null;
    }

    static {
        try {
            InputStream inputStream = MemFix.class.getResourceAsStream("/rusherhack-member.map");
            if (inputStream != null) {
                String string;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while ((string = bufferedReader.readLine()) != null) {
                    int n = string.indexOf(61);
                    if (n <= 0) continue;
                    String string2 = string.substring(n + 1).trim();
                    String[] stringArray = string.substring(0, n).split("\\|", 4);
                    if (stringArray.length < 3) continue;
                    String string3 = stringArray[0];
                    String string4 = stringArray[1];
                    String string5 = stringArray[2];
                    if ("M".equals(string4)) {
                        String string6 = stringArray.length > 3 ? stringArray[3] : "";
                        MAP.put(string3 + "|M|" + string5 + "|" + string6, string2);
                        if (!BY_OLD.containsKey(string5 + string6)) {
                            BY_OLD.put(string5 + string6, string2);
                        }
                        if (!BY_OLD.containsKey(string5)) {
                            BY_OLD.put(string5, string2);
                        }
                        REV.put(string3 + "|M|" + string2 + "|" + string6, string5);
                        continue;
                    }
                    MAP.put(string3 + "|F|" + string5, string2);
                    if (!BY_OLD.containsKey(string5)) {
                        BY_OLD.put(string5, string2);
                    }
                    REVF.put(string3 + "|F|" + string2, string5);
                }
                bufferedReader.close();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

