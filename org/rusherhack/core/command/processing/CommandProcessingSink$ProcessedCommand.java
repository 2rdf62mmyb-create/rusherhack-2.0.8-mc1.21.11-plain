/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSink$ProcessedCommand
extends Record {
    private final CommandData$MethodData commandDataMethodData;
    private final Map<CommandData$ArgumentData, Object> map;
    private final CommandData commandData_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-8388566475716277652L, 1156349131223207426L, MethodHandles.lookup().lookupClass()).calcLong_10(128190413048988L);
    private static final Object[] listOfObject = new Object[8];
    private static final String[] listOfString = new String[8];

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CommandProcessingSink$ProcessedCommand.class, "\u0249;\u0541;n", "commandData_1", "commandDataMethodData", "map"}, this);
    }

    public Map<CommandData$ArgumentData, Object> parsedArguments() {
        long l = longValue ^ 0x634873190B08L;
        return this.map;
    }

    public CommandData commandData() {
        long l = longValue ^ 0x5AB4EABD0F15L;
        return this.commandData_1;
    }

    @Override
    public final boolean equals(Object object) {
        CommandProcessingSink$ProcessedCommand commandProcessingSink$ProcessedCommand = object2;
        Object object2 = object;
        object = commandProcessingSink$ProcessedCommand;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CommandProcessingSink$ProcessedCommand.class, "\u0249;\u0541;n", "commandData_1", "commandDataMethodData", "map"}, object, object2);
    }

    public CommandProcessingSink$ProcessedCommand(CommandData commandData, CommandData$MethodData commandData$MethodData, Map<CommandData$ArgumentData, Object> object) {
        CommandProcessingSink$ProcessedCommand commandProcessingSink$ProcessedCommand = object2;
        Object object2 = object;
        Object object3 = object = commandProcessingSink$ProcessedCommand;
        ((Record)object)();
        ((CommandProcessingSink$ProcessedCommand)object).commandData_1 = commandData;
        ((CommandProcessingSink$ProcessedCommand)object3).commandDataMethodData = commandData$MethodData;
        ((CommandProcessingSink$ProcessedCommand)object3).map = object2;
    }

    public CommandData$MethodData methodData() {
        long l = longValue ^ 0x32BE9187ECE4L;
        return this.commandDataMethodData;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CommandProcessingSink$ProcessedCommand.class, "\u0249;\u0541;n", "commandData_1", "commandDataMethodData", "map"}, this);
    }

    static {
        CommandProcessingSink$ProcessedCommand.doVoid_1167();
    }

    private static int calcInt_1458(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 33;
            case 2 -> 3;
            case 3 -> 58;
            case 4 -> 20;
            case 5 -> 31;
            case 6 -> 41;
            case 7 -> 52;
            case 8 -> 57;
            case 9 -> 34;
            case 10 -> 9;
            case 11 -> 54;
            case 12 -> 63;
            case 13 -> 21;
            case 14 -> 36;
            case 15 -> 48;
            case 16 -> 28;
            case 17 -> 10;
            case 18 -> 44;
            case 19 -> 46;
            case 20 -> 51;
            case 21 -> 7;
            case 22 -> 30;
            case 23 -> 0;
            case 24 -> 6;
            case 25 -> 35;
            case 26 -> 16;
            case 27 -> 49;
            case 28 -> 56;
            case 29 -> 42;
            case 30 -> 27;
            case 31 -> 45;
            case 32 -> 15;
            case 33 -> 17;
            case 34 -> 25;
            case 35 -> 55;
            case 36 -> 12;
            case 37 -> 1;
            case 38 -> 22;
            case 39 -> 4;
            case 40 -> 62;
            case 41 -> 18;
            case 42 -> 19;
            case 43 -> 32;
            case 44 -> 50;
            case 45 -> 11;
            case 46 -> 26;
            case 47 -> 59;
            case 48 -> 40;
            case 49 -> 14;
            case 50 -> 37;
            case 51 -> 53;
            case 52 -> 29;
            case 53 -> 23;
            case 54 -> 38;
            case 55 -> 47;
            case 56 -> 61;
            case 57 -> 8;
            case 58 -> 24;
            case 59 -> 60;
            case 60 -> 39;
            case 61 -> 13;
            case 62 -> 2;
            default -> 43;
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
        CommandProcessingSink$ProcessedCommand.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1167() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O_\u0002*U.SE\u0000vO:CFKgH)E\u0003\u0006kJ6AC\u0001*W)ON\u0000wT2NJKGH6ML\u000b`w)ON\u0000wT2NJ6mI0\u0004}\u0017kD>S^\u0000`d4M@\u0004jC";
        objectArray[1] = "p/b\u0007\u00004l5`[\u001a |6+J\u001d3zsfF\u001f,~3a\u00071.r0dG\u0016\u0005~)d\r?$k5jM6 k<";
        objectArray[2] = "\u0014H4ZeU\bR6\u0006\u007fA\u0018Q}\u0017xR\u001e\u00140\u001bzM\u001aT7ZTO\u0016W2\u001asd\u001aN2";
        objectArray[3] = "'GTSs*9ON\u001c\u0010>=";
        objectArray[4] = "\u001c+<U\"N\u0017$-\u001aC@\u001c/)@";
        objectArray[5] = "\u0012jXc\u000f\u001b\u001a-V\f\u0272wFz\noN\u000fE~Vv";
        objectArray[6] = "=\u0001_CUh5FQ,\u000f\u0004j\u0019DM\u000fu!\u0012MM";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "@*j%\u0001nHmdJ\u0574\u0002U01uTg@h9";
    }

    private static Class calcClass_1048(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandProcessingSink$ProcessedCommand.calcInt_1458(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandProcessingSink$ProcessedCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3144(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3145(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3146(long l, long l2) {
        int n = CommandProcessingSink$ProcessedCommand.calcInt_1458(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessingSink$ProcessedCommand.calcClass_1048(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessingSink$ProcessedCommand.calcClass_1048(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessingSink$ProcessedCommand.calcField_3144(clazz3, string2, clazz2)) != null) {
                    CommandProcessingSink$ProcessedCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessingSink$ProcessedCommand.calcField_3145(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessingSink$ProcessedCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessingSink$ProcessedCommand.calcClass_1048(304215171061185L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3144(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3145(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3146(long l, long l2) {
        int n = CommandProcessingSink$ProcessedCommand.calcInt_1458(l, l2);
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
                clazz3 = CommandProcessingSink$ProcessedCommand.calcClass_1048(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessingSink$ProcessedCommand.calcClass_1048(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessingSink$ProcessedCommand.calcMethod_3144(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessingSink$ProcessedCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessingSink$ProcessedCommand.calcClass_1048(304215171061185L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessingSink$ProcessedCommand.calcMethod_3145(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessingSink$ProcessedCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessingSink$ProcessedCommand.calcClass_1048(304215171061185L, 0L);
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

    private static MethodHandle calcMethodHandle_1048(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'p' || c == 'q' || c == '\u00ce') {
                field = CommandProcessingSink$ProcessedCommand.calcField_3146(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandProcessingSink$ProcessedCommand.calcMethod_3146(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1469(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandProcessingSink$ProcessedCommand.calcMethodHandle_1048(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1675(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessingSink$ProcessedCommand.class, "calcObject_1469", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

