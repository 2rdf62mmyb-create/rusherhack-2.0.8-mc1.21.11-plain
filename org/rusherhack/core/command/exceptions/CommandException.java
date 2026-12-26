/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class CommandException
extends Exception {
    private CommandProcessingSink commandProcessingSink;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static String calcString_1199(String string) {
        long l = longValue ^ 0x7DE9599222A6L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (2 ^ 3);
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 3 ^ 2;
        int cfr_ignored_0 = 5 << 4;
        int n4 = n2;
        int n5 = 2 << 3 ^ 2;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void setContext(CommandProcessingSink object) {
        long l = longValue ^ 0x157C159AA6FDL;
        CommandException commandException = object2;
        Object object2 = object;
        object = commandException;
        ((CommandException)object).commandProcessingSink = object2;
    }

    public CommandException(String string, CommandProcessingSink object) {
        block0: {
            long l = longValue ^ 0x3AB30C4E959BL;
            CommandException commandException = object2;
            Object object2 = object;
            Object object3 = object = commandException;
            ((Exception)object)(string);
            ((CommandException)object3).commandProcessingSink = null;
            ((CommandException)object3).commandProcessingSink = object2;
            Setting[] settingArray = CommandException.getSettingArray_27();
            if (Setting.isEnabled_2550()) break block0;
            CommandException.setSettingArray_28(new Setting[1]);
        }
    }

    public CommandException(String object) {
        long l = longValue ^ 0x18C34927605FL;
        CommandException commandException = object2;
        Object object2 = object;
        object = commandException;
        ((Exception)object)((String)object2);
        ((CommandException)object).commandProcessingSink = null;
    }

    public boolean shouldPrintSyntax() {
        return 5 >> 3;
    }

    public CommandProcessingSink getContext() {
        long l = longValue ^ 0x1DF50AA2999CL;
        return this.commandProcessingSink;
    }

    public CommandException(String string, CommandProcessingSink commandProcessingSink, Throwable throwable) {
        long l = longValue ^ 0x5541F94AD5BCL;
        CommandException commandException = throwable2;
        Throwable throwable2 = throwable;
        throwable = commandException;
        Setting[] settingArray = CommandException.getSettingArray_27();
        Throwable throwable3 = throwable;
        super(string, throwable2);
        ((CommandException)throwable3).commandProcessingSink = null;
        ((CommandException)throwable3).commandProcessingSink = commandProcessingSink;
        Setting[] settingArray2 = settingArray;
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public CommandException(String string, Throwable throwable) {
        long l = longValue ^ 0x6F6692517C6FL;
        CommandException commandException = throwable2;
        Throwable throwable2 = throwable;
        throwable = commandException;
        super(string, throwable2);
        ((CommandException)throwable).commandProcessingSink = null;
    }

    public static void setSettingArray_28(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_27() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(5321235295756313625L, 2483491038252627569L, MethodHandles.lookup().lookupClass()).calcLong_10(96236037893454L);
        long l = longValue ^ 0x612B9943220EL;
        listOfObject = new Object[20];
        listOfString = new String[20];
        CommandException.doVoid_1163();
        if (CommandException.getSettingArray_27() == null) {
            CommandException.setSettingArray_28(new Setting[5]);
        }
    }

    private static IdentifierException calcclass_151_558(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1454(long l, long l2) {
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
            case 0 -> 61;
            case 1 -> 53;
            case 2 -> 36;
            case 3 -> 43;
            case 4 -> 22;
            case 5 -> 51;
            case 6 -> 13;
            case 7 -> 37;
            case 8 -> 30;
            case 9 -> 29;
            case 10 -> 40;
            case 11 -> 5;
            case 12 -> 50;
            case 13 -> 16;
            case 14 -> 56;
            case 15 -> 31;
            case 16 -> 2;
            case 17 -> 3;
            case 18 -> 10;
            case 19 -> 9;
            case 20 -> 6;
            case 21 -> 55;
            case 22 -> 54;
            case 23 -> 21;
            case 24 -> 25;
            case 25 -> 8;
            case 26 -> 60;
            case 27 -> 18;
            case 28 -> 15;
            case 29 -> 0;
            case 30 -> 59;
            case 31 -> 39;
            case 32 -> 52;
            case 33 -> 41;
            case 34 -> 17;
            case 35 -> 7;
            case 36 -> 33;
            case 37 -> 35;
            case 38 -> 48;
            case 39 -> 38;
            case 40 -> 12;
            case 41 -> 28;
            case 42 -> 14;
            case 43 -> 47;
            case 44 -> 4;
            case 45 -> 62;
            case 46 -> 44;
            case 47 -> 27;
            case 48 -> 32;
            case 49 -> 46;
            case 50 -> 11;
            case 51 -> 49;
            case 52 -> 42;
            case 53 -> 58;
            case 54 -> 57;
            case 55 -> 20;
            case 56 -> 45;
            case 57 -> 63;
            case 58 -> 24;
            case 59 -> 26;
            case 60 -> 34;
            case 61 -> 1;
            case 62 -> 23;
            default -> 19;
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
        CommandException.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1163() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\t\u000f>s\u0013W\u0015\u0015</\tC\u0005\u0016w>\u000eP\u0003S:2\fO\u0007\u0013=s\u0004Z\u0005\u0018))\bM\b\u000ew\u001e\u000eO\u000b\u001c79$Z\u0005\u0018))\bM\b";
        objectArray[1] = "U+9F\u0000\u0016I1;\u001a\u001a\u0002Y2p\u000b\u001d\u0011_w=\u0007\u001f\u000e[7:F\u0002\u0011U:;\u001b\u0001\nT>p+\u001d\u000eW80\f\"\u0011U:;\u001b\u0001\nT>\r\u0001\u001c\b";
        objectArray[2] = "w2j'x>|={h\u0005&o:r!";
        objectArray[3] = Integer.TYPE;
        CommandException.listOfString[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        CommandException.listOfString[4] = "java/lang/Character";
        objectArray[5] = "\n3J\ftD\n3]PxK\u0010x]Nx^\u0017\t\u000f\u0017(";
        objectArray[6] = "?\u0005.F:o\u0016<2\\83\f(\"_s\"\u000b;$\u001a.$\u0010=(Z:o7,5@4/\u0003r";
        objectArray[7] = "tB\bFw\u007fhX\n\u001amkx[A\u000bjx~\u001e\u001c\rq~r^\bFVooD\u0006\u0006b";
        objectArray[8] = Boolean.TYPE;
        CommandException.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = Void.TYPE;
        CommandException.listOfString[9] = "java/lang/Void";
        objectArray[10] = ">tf\u0012\u000eD\u0017Mz\b\f\u0018\rYj\u000bG\t\nJlN\u001a\u000f\u0011L`\u000e\u000eD6]}\u0014\u0000\u0004\u0002\u0003";
        objectArray[11] = "K\u00159r\u0004b@\u001a(=elK\u0011,g";
        objectArray[12] = "+#b\u001d\u001aw+//'YG\u007f(vG\u001e'8)mN%y-&pU\u001b{-&t'";
        objectArray[13] = "M'lNLkJt\"\u000f>d\u0017wg\u007fB\u000fM a_\u0001e\u001ab~S>4\u001cq{L[d\u001ey!6";
        objectArray[14] = "!\u0010x#\u001aK&C6bhKvOf'\b/!\u0017u2WEvUj>h";
        objectArray[15] = ").\u0011<\u001c3)\"\\\u0006I\u0003y*\u0015mOqr6\u0013c#8'6\u0007jQ3;0\t\u0006";
        objectArray[16] = "p54aCYp9y[\u01b0i$> ;G\tc?;2|";
        objectArray[17] = "C@Hdr7\u001fM\u0018>J\u01b6\u007f\r\r'4#\u0018\\J>,RA]\u0016:8lC]\u0016>J";
        objectArray[18] = "]\t\u001bt%*\u0001\u0004K.\u001d\u0394aD^7c>\u0006\u0015\u0019.{O";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "G KqXDG,\u0006K\u031dtW>Z+\u0002\u0014\u0011\u007f\u000b";
    }

    private static Class calcClass_1044(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandException.calcInt_1454(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandException.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3132(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3133(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3134(long l, long l2) {
        int n = CommandException.calcInt_1454(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandException.calcClass_1044(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandException.calcClass_1044(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandException.calcField_3132(clazz3, string2, clazz2)) != null) {
                    CommandException.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandException.calcField_3133(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandException.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandException.calcClass_1044(799185522881096L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3132(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3133(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3134(long l, long l2) {
        int n = CommandException.calcInt_1454(l, l2);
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
                clazz3 = CommandException.calcClass_1044(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandException.calcClass_1044(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandException.calcMethod_3132(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandException.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandException.calcClass_1044(799185522881096L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandException.calcMethod_3133(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandException.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandException.calcClass_1044(799185522881096L, 0L);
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

    private static MethodHandle calcMethodHandle_1044(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == '\u00db' || c == '\u00c4' || c == 'V') {
                field = CommandException.calcField_3134(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandException.calcMethod_3134(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1463(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandException.calcMethodHandle_1044(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1669(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandException.class, "calcObject_1463", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

