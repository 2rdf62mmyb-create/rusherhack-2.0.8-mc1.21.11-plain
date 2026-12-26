/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Command
extends AbstractCommand
implements Globals {
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public Command(String string, String object) {
        block0: {
            long l = longValue ^ 0x2CD9C3E05C82L;
            Command command = object2;
            Object object2 = object;
            object = command;
            ((AbstractCommand)object)(string, (String)object2);
            String string2 = Command.getString();
            if (!Setting.isEnabled_2549()) break block0;
            Command.setString("yCzfH");
        }
    }

    public static void setString(String string) {
        Command.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7226613917749186563L, -3212448618466868717L, MethodHandles.lookup().lookupClass()).calcLong_10(253739455262424L);
        long l = longValue ^ 0x26EDBDD64706L;
        listOfObject = new Object[11];
        listOfString = new String[11];
        Command.doVoid_63();
        if (Command.getString() == null) {
            Command.setString("cdFVwc");
        }
    }

    private static IdentifierException calcclass_151_23(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_63(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 33;
            case 2 -> 21;
            case 3 -> 11;
            case 4 -> 48;
            case 5 -> 31;
            case 6 -> 44;
            case 7 -> 25;
            case 8 -> 19;
            case 9 -> 39;
            case 10 -> 32;
            case 11 -> 45;
            case 12 -> 61;
            case 13 -> 3;
            case 14 -> 37;
            case 15 -> 41;
            case 16 -> 4;
            case 17 -> 43;
            case 18 -> 27;
            case 19 -> 34;
            case 20 -> 13;
            case 21 -> 15;
            case 22 -> 56;
            case 23 -> 6;
            case 24 -> 63;
            case 25 -> 23;
            case 26 -> 49;
            case 27 -> 28;
            case 28 -> 5;
            case 29 -> 60;
            case 30 -> 2;
            case 31 -> 17;
            case 32 -> 62;
            case 33 -> 38;
            case 34 -> 1;
            case 35 -> 22;
            case 36 -> 14;
            case 37 -> 18;
            case 38 -> 9;
            case 39 -> 36;
            case 40 -> 7;
            case 41 -> 8;
            case 42 -> 54;
            case 43 -> 52;
            case 44 -> 46;
            case 45 -> 58;
            case 46 -> 20;
            case 47 -> 53;
            case 48 -> 40;
            case 49 -> 55;
            case 50 -> 42;
            case 51 -> 59;
            case 52 -> 0;
            case 53 -> 30;
            case 54 -> 29;
            case 55 -> 35;
            case 56 -> 10;
            case 57 -> 57;
            case 58 -> 26;
            case 59 -> 12;
            case 60 -> 51;
            case 61 -> 24;
            case 62 -> 50;
            default -> 47;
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
        Command.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_63() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'J:F_S;P8\u001aEG+Ss\u000bAO-V)FLV!\u0016;\rLR=J8FNI%U<\u0006I\b\u000bW0\u0005LH,";
        objectArray[1] = "\u000f~x2id\u0004qi}\u0014|\u0017v`4";
        objectArray[2] = Void.TYPE;
        Command.listOfString[2] = "java/lang/Void";
        objectArray[3] = "5\u0001L\u000e!4)\u001bNR; 9\u0018\u0005C<3?]XE'53\u001dL\u000e\u0000$.\u0007BN4";
        objectArray[4] = Boolean.TYPE;
        Command.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "&^MM1\u0002&^Z\u0011=\r<\u0015Z\u000f=\u0018;d\bVm";
        objectArray[6] = "b97Z\u001c\u000bi6&\u0015}\u0005b=\"O";
        objectArray[7] = "brr|=E:%m)B\u0539Xtdw+\t>-|k,8";
        objectArray[8] = ">\u0005EP$F3\u000e^?s{9M\u0016M\u007fDzMJ\u0000\u0018@{\u000e^X'\u0003{R\u0013?";
        objectArray[9] = "\u001fe%j#\u0011\u0012n>\u0005\u0102,R259$AJ5+\u0005&W\u001f,6?'W\u0019lL";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "U6CyK\\X=X\u0016\u04b4a\u0018aS*L\f\u0000fM\u0016";
    }

    private static Class calcClass_63(long l, long l2) {
        Class<?> clazz = null;
        int n = Command.calcInt_63(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Command.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_189(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_190(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_191(long l, long l2) {
        int n = Command.calcInt_63(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Command.calcClass_63(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Command.calcClass_63(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Command.calcField_189(clazz3, string2, clazz2)) != null) {
                    Command.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Command.calcField_190(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Command.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Command.calcClass_63(436467108439165L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_189(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_190(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_191(long l, long l2) {
        int n = Command.calcInt_63(l, l2);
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
                clazz3 = Command.calcClass_63(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Command.calcClass_63(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Command.calcMethod_189(clazz, string, clazz2, n2, classArray2)) != null) {
                        Command.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Command.calcClass_63(436467108439165L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Command.calcMethod_190(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Command.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Command.calcClass_63(436467108439165L, 0L);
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

    private static MethodHandle calcMethodHandle_63(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == '\u00c8' || c == '\u00a3' || c == '\u00a2') {
                field = Command.calcField_191(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Command.calcMethod_191(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_68(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Command.calcMethodHandle_63(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_68(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Command.class, "calcObject_68", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

