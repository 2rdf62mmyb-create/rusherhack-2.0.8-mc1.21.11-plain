/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.player.Input;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class InputBuilder {
    private boolean boolValue;
    private boolean boolValue_1;
    private boolean boolValue_2;
    private boolean boolValue_3;
    private boolean boolValue_4;
    private boolean boolValue_5;
    private boolean boolValue_6;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public InputBuilder shift(boolean bl) {
        long l = longValue ^ 0x749DE987FEF4L;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue_1 = bl2;
        return inputBuilder;
    }

    public InputBuilder backward(boolean bl) {
        long l = longValue ^ 0x16EED9AF4457L;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue_4 = bl2;
        return inputBuilder;
    }

    public InputBuilder jump(boolean bl) {
        long l = longValue ^ 0x789322DBF0A8L;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue_5 = bl2;
        return inputBuilder;
    }

    public InputBuilder(net.minecraft.world.entity.player.Input object) {
        long l = longValue ^ 0x52DFDBE27532L;
        InputBuilder inputBuilder = inputBuilder2;
        InputBuilder inputBuilder2 = object;
        Object object2 = object = inputBuilder;
        InputBuilder inputBuilder3 = inputBuilder2;
        Object object3 = object;
        InputBuilder inputBuilder4 = inputBuilder2;
        object.boolValue_2 = inputBuilder2.forward();
        object.boolValue_4 = inputBuilder4.backward();
        object3.boolValue_3 = inputBuilder4.left();
        object3.boolValue_6 = inputBuilder2.right();
        object.boolValue_5 = inputBuilder3.jump();
        object2.boolValue_1 = inputBuilder3.shift();
        object2.boolValue = inputBuilder2.sprint();
    }

    public InputBuilder right(boolean bl) {
        long l = longValue ^ 0x25EFBA78B0EFL;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue_6 = bl2;
        return inputBuilder;
    }

    public InputBuilder left(boolean bl) {
        long l = longValue ^ 0x48D9055EB2A3L;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue_3 = bl2;
        return inputBuilder;
    }

    public static String calcString_104(String string) {
        long l = longValue ^ 0x36ABD9420062L;
        String string2 = string;
        int n = 5 >> 2;
        int n2 = string2.length();
        int n3 = n2 - (4 ^ 5);
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ 4;
        int cfr_ignored_0 = 4 << 4 ^ n << n;
        int n5 = n3;
        int n6 = 5 << 3 ^ 3 >> 1;
        while (n5 >= 0) {
            int n7 = n3--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n6);
            if (n3 < 0) break;
            int n8 = n3--;
            cArray[n8] = (char)(string2.charAt(n8) ^ n4);
            n5 = n3;
        }
        return new String(cArray);
    }

    public InputBuilder sprint(boolean bl) {
        long l = longValue ^ 0x17EC4A72B345L;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue = bl2;
        return inputBuilder;
    }

    public net.minecraft.world.entity.player.Input build() {
        long l = longValue ^ 0x39ABEC10EB0EL;
        InputBuilder inputBuilder = this;
        InputBuilder inputBuilder2 = this;
        InputBuilder inputBuilder3 = this;
        return new net.minecraft.world.entity.player.Input(inputBuilder.boolValue_2, inputBuilder.boolValue_4, inputBuilder2.boolValue_3, inputBuilder2.boolValue_6, inputBuilder3.boolValue_5, inputBuilder3.boolValue_1, this.boolValue);
    }

    public InputBuilder() {
        block0: {
            long l = longValue ^ 0x384096F5C1D5L;
            String string = ItemUtils.getString();
            InputBuilder inputBuilder = this;
            this.boolValue_2 = 3 & 4;
            this.boolValue_4 = this.boolValue_2;
            this.boolValue_3 = 3 & 4;
            this.boolValue_6 = this.boolValue_3;
            this.boolValue_5 = 3 ^ 3;
            inputBuilder.boolValue_1 = this.boolValue_5;
            inputBuilder.boolValue = 2 & 5;
            String string2 = string;
            if (!Setting.isEnabled_2549()) break block0;
            ItemUtils.setString("iad7H");
        }
    }

    public InputBuilder forward(boolean bl) {
        long l = longValue ^ 0x66626BDCC253L;
        boolean bl2 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.boolValue_2 = bl2;
        return inputBuilder;
    }

    public static void setSettingArray_9(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_9() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-695869785251900892L, 3623753433057203837L, MethodHandles.lookup().lookupClass()).calcLong_10(107885068908183L);
        long l = longValue ^ 0x6ADE64F064CFL;
        listOfObject = new Object[35];
        listOfString = new String[35];
        InputBuilder.doVoid_174();
        if (InputBuilder.getSettingArray_9() == null) {
            InputBuilder.setSettingArray_9(new Setting[2]);
        }
    }

    private static IdentifierException calcclass_151_96(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_182(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 3;
            case 2 -> 26;
            case 3 -> 43;
            case 4 -> 12;
            case 5 -> 49;
            case 6 -> 34;
            case 7 -> 28;
            case 8 -> 6;
            case 9 -> 32;
            case 10 -> 22;
            case 11 -> 54;
            case 12 -> 36;
            case 13 -> 53;
            case 14 -> 20;
            case 15 -> 61;
            case 16 -> 31;
            case 17 -> 42;
            case 18 -> 52;
            case 19 -> 60;
            case 20 -> 57;
            case 21 -> 19;
            case 22 -> 41;
            case 23 -> 46;
            case 24 -> 14;
            case 25 -> 39;
            case 26 -> 16;
            case 27 -> 23;
            case 28 -> 45;
            case 29 -> 25;
            case 30 -> 47;
            case 31 -> 15;
            case 32 -> 37;
            case 33 -> 0;
            case 34 -> 7;
            case 35 -> 9;
            case 36 -> 4;
            case 37 -> 40;
            case 38 -> 55;
            case 39 -> 5;
            case 40 -> 59;
            case 41 -> 21;
            case 42 -> 33;
            case 43 -> 48;
            case 44 -> 11;
            case 45 -> 44;
            case 46 -> 17;
            case 47 -> 18;
            case 48 -> 2;
            case 49 -> 27;
            case 50 -> 30;
            case 51 -> 35;
            case 52 -> 10;
            case 53 -> 58;
            case 54 -> 8;
            case 55 -> 63;
            case 56 -> 13;
            case 57 -> 50;
            case 58 -> 51;
            case 59 -> 56;
            case 60 -> 24;
            case 61 -> 29;
            case 62 -> 38;
            default -> 62;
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
        InputBuilder.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_174() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "W\u0010\u00163\u001e)K\n\u0014o\u0004=[\t_~\u00005]\f\u00053\r,QL\u0004i\u00050KL8s\u001c)L \u0004t\u00008]\u0010";
        objectArray[1] = ":\u0004u:\u001au:\u0004bf\u0016z Obx\u0016o'>0!F";
        objectArray[2] = "i\u007f/z;Gbp>5F_qw7|";
        objectArray[3] = Integer.TYPE;
        InputBuilder.listOfString[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        InputBuilder.listOfString[4] = "java/lang/Character";
        objectArray[5] = Boolean.TYPE;
        InputBuilder.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "U<w\u0017RWI&uKHCY%>ZOP_`c\\TVS w\u0017sGN:yWG";
        objectArray[7] = "/\b\u0010GO=3\u0012\u0012\u001bU)#\u0011Y\nQ!%\u0014\u0003G\\8)T\u0002\u001dT$3T>\u001dX%\u0015\u000e\u001e\u0005N";
        objectArray[8] = Void.TYPE;
        InputBuilder.listOfString[8] = "java/lang/Void";
        objectArray[9] = "\u0012|,Y9R\u0012|;\u00055]\b7;\u001b5H\u000fFiGe\u0003I";
        objectArray[10] = "\u000b\u001eY\\Cn\"'EFA283UE\n#? S\u0000W%$&_@Cn\u00037BZM.7i";
        objectArray[11] = "}O4CaUTv(Yc\tNb8Z(\u0018Iq>\u001fu\u001eRw2_aUuf/Eo\u0015A8";
        objectArray[12] = "c&?\\&\u0017h).\u0013G\u0019c\"*I";
        objectArray[13] = "~8@\u0016G\u001dodC&\u012ef+bB\u001aM\u001f :_E";
        objectArray[14] = "Qfs&0|R5 #W\u0507m2\u007f`k6\u00149'}4\u0006";
        objectArray[15] = "\u0006\u0019{!R\u000f\u0017Ex\u0011\u0001t\u0019\u001a> \u0012\u001fX@8\u0011\u0019LU\u0013yzX\u0016S\"";
        objectArray[16] = "1orB-P 3qr\u0156+d5pN'Romm\u0011";
        objectArray[17] = "h\u0010r\u0002{\u001a<\u0017d\u0014\u0010J1\u0007n;l!k\u0003v\u0015*H:\bj\f\u0010\u001b.\u0003/\u0016aM7\u0010.r";
        objectArray[18] = "\u0001\u001e&=KJ\u0010B%\r\u023a1TD$1AH_\u001c9n";
        objectArray[19] = "\u0001\u00058\u001dr\u001d\fEy\u000f\u001b\u046e=M8\u0010k\u0018\u0006\u0019?\u0006}s\u0000\u0011 \u001bw\u001e_\t\u007f\u001f\u001b";
        objectArray[20] = "\u0012D[|(1G]G~A+K\\^Hzy\u0012\u0003&$ :\u0010\t_/x'O9";
        objectArray[21] = ">\u0019{\u0017q\u000f/Ex'\u016dtkCy\u001b{\r`\u001bdD";
        objectArray[22] = "=\u001eaa4I0^ s]\u0480\u0001Val-L:\u0002fz;'";
        objectArray[23] = "\u0007PC2\rc\u0016\f@\u0002\u0294\u0018R\nA>\u0007aYR\\a";
        objectArray[24] = "\u0007`4G7^\u0016<7w\u00cd%V$%\u0012kCY#+\u0015\r";
        objectArray[25] = "\u0012S\u001bwd\u0013FT\ra\u000fLFK\u0012{o(\u0011@\u001f`5A@K\u0003y\u000f";
        objectArray[26] = "\u0011oH\u000b^4\u00003K;\u0430OD5J\u0007T6OmWX";
        objectArray[27] = "J\\7Y\"7[\u00004iFL\u001f\u00065U(5\u0014^(\n";
        objectArray[28] = "yC^\u0012R!,ZB\u0010;; [[&\u0000iz\u000f#JZ*{\u000eZA\u00027$>";
        objectArray[29] = "y-(c[/,44a25 5-W\tgylU;S${`,0\u000b9$P";
        objectArray[30] = "k742/`>.(0Fz2/1\u0006}(krIj'kiz0a\u007fv6J";
        objectArray[31] = "\u0011m7}y3Dt+\u007f\u0010)Hu2I+{\u0011)J%q8\u0013 3.)%L\u0010";
        objectArray[32] = "=|P5oHheL7\u0006RddU\u0001=\u0000=:-mgC?1Tf?^`\u0001";
        objectArray[33] = "k\b\u007f~j\u000f>\u0011c|\u0003\u00152\u0010zJ8GkH\u0002&b\u0004iE{-:\u00196u";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "nBEg9w\u007f\u001eFW\u03c9\f?\u0006T2ej0\u0001Z5\u00031e\u001fP;nn}@TW";
    }

    private static Class calcClass_174(long l, long l2) {
        Class<?> clazz = null;
        int n = InputBuilder.calcInt_182(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            InputBuilder.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_522(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_523(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_524(long l, long l2) {
        int n = InputBuilder.calcInt_182(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = InputBuilder.calcClass_174(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = InputBuilder.calcClass_174(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = InputBuilder.calcField_522(clazz3, string2, clazz2)) != null) {
                    InputBuilder.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = InputBuilder.calcField_523(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        InputBuilder.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = InputBuilder.calcClass_174(889495712222993L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_522(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_523(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_524(long l, long l2) {
        int n = InputBuilder.calcInt_182(l, l2);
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
                clazz3 = InputBuilder.calcClass_174(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = InputBuilder.calcClass_174(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = InputBuilder.calcMethod_522(clazz, string, clazz2, n2, classArray2)) != null) {
                        InputBuilder.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = InputBuilder.calcClass_174(889495712222993L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = InputBuilder.calcMethod_523(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        InputBuilder.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = InputBuilder.calcClass_174(889495712222993L, 0L);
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

    private static MethodHandle calcMethodHandle_174(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == '\u00df' || c == '\u00cd' || c == 't') {
                field = InputBuilder.calcField_524(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = InputBuilder.calcMethod_524(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_208(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = InputBuilder.calcMethodHandle_174(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_213(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InputBuilder.class, "calcObject_208", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

