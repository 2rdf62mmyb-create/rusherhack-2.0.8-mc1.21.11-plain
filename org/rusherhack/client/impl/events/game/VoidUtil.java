/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import net.minecraft.client.KeyMapping;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventKeyMapping;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class VoidUtil
extends EventKeyMapping {
    private boolean boolValue;
    private static final long longValue = VectorUtil.calcUtil3_2(7135779255996848525L, -3785194754352112643L, MethodHandles.lookup().lookupClass()).calcLong_10(151685152584553L);
    private static final Object[] listOfObject = new Object[12];
    private static final String[] listOfString = new String[12];

    public VoidUtil(KeyMapping class_3042, boolean bl) {
        long l = longValue ^ 0x7B6123C0B81EL;
        boolean bl2 = bl;
        VoidUtil voidUtil = this;
        boolean bl3 = EventKeyMapping.isEnabled_385();
        super(class_3042);
        voidUtil.boolValue = bl2;
        boolean bl4 = bl3;
        if (!bl4) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public boolean isEnabled_254() {
        long l = longValue ^ 0x25BE9D633D96L;
        return this.boolValue;
    }

    public void setBool_11(boolean bl) {
        long l = longValue ^ 0x76A26D1E4633L;
        boolean bl2 = bl;
        VoidUtil voidUtil = this;
        voidUtil.boolValue = bl2;
    }

    static {
        VoidUtil.doVoid_227();
    }

    private static IdentifierException calcclass_151_126(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_246(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 6;
            case 2 -> 60;
            case 3 -> 44;
            case 4 -> 34;
            case 5 -> 57;
            case 6 -> 3;
            case 7 -> 33;
            case 8 -> 56;
            case 9 -> 46;
            case 10 -> 37;
            case 11 -> 29;
            case 12 -> 12;
            case 13 -> 19;
            case 14 -> 28;
            case 15 -> 40;
            case 16 -> 61;
            case 17 -> 15;
            case 18 -> 53;
            case 19 -> 45;
            case 20 -> 38;
            case 21 -> 35;
            case 22 -> 25;
            case 23 -> 5;
            case 24 -> 54;
            case 25 -> 16;
            case 26 -> 27;
            case 27 -> 10;
            case 28 -> 2;
            case 29 -> 31;
            case 30 -> 22;
            case 31 -> 42;
            case 32 -> 39;
            case 33 -> 18;
            case 34 -> 51;
            case 35 -> 63;
            case 36 -> 8;
            case 37 -> 52;
            case 38 -> 1;
            case 39 -> 47;
            case 40 -> 13;
            case 41 -> 41;
            case 42 -> 55;
            case 43 -> 58;
            case 44 -> 43;
            case 45 -> 11;
            case 46 -> 9;
            case 47 -> 30;
            case 48 -> 0;
            case 49 -> 7;
            case 50 -> 20;
            case 51 -> 32;
            case 52 -> 49;
            case 53 -> 23;
            case 54 -> 48;
            case 55 -> 62;
            case 56 -> 36;
            case 57 -> 21;
            case 58 -> 59;
            case 59 -> 17;
            case 60 -> 24;
            case 61 -> 14;
            case 62 -> 50;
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
        VoidUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_227() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I\u001dT\u001alIU\u0007VFv]E\u0004\u001dWrUC\u0001G\u001awQV\u0003\u001dQhYH\u001b@\u001ay]K\n\u001d\u05b2";
        objectArray[1] = Boolean.TYPE;
        VoidUtil.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "y\u0005YU\u0007pe\u001f[\t\u001ddu\u001c\u0010\u0018\u0019ls\u0019JU\u001chf\u001b\u0010\u001e\u0003`x\u0003MU\u0012d{\u0012\u0010?";
        objectArray[3] = "t\u00172I\u0013bh\r0\u0015\tvx\u000e{\u0004\u000ee~K&\u0002\u0015cr\u000b2I2ro\u0011<\t\u0006";
        objectArray[4] = Void.TYPE;
        VoidUtil.listOfString[4] = "java/lang/Void";
        objectArray[5] = "wYXI\u000f\u0014wYO\u0015\u0003\u001bm\u0012O\u000b\u0003\u000ejc\u001dRS";
        objectArray[6] = "_1D+$\u0014T>UdE\u001a_5Q>";
        objectArray[7] = "\r N \u001fEAk_Z\u02897M4\u001a>\u001fJ\u0000;YZ";
        objectArray[8] = "\u007f3g`X\u0016\"'ow(\u055cF-r<L\u0014;`}\u007f";
        objectArray[9] = "\u001d}!w\"uY&zy^\u01f3'n%?:-Z#*|^,\u001cp|e`,M#\u007f\u0006";
        objectArray[10] = "A\"nu\u001cm\u0005y5{`\u03d4{1j=\u00045\u0006|e~`";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\u0016v\"\u0007L9Kb*\u0010<k/#,S\u0003hDv\"[D\u0001\u0014fc]UjAhk\u001a<";
    }

    private static Class calcClass_217(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil.calcInt_246(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_651(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_652(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_653(long l, long l2) {
        int n = VoidUtil.calcInt_246(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil.calcClass_217(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil.calcClass_217(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil.calcField_651(clazz3, string2, clazz2)) != null) {
                    VoidUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil.calcField_652(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil.calcClass_217(469905881194671L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_651(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_652(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_653(long l, long l2) {
        int n = VoidUtil.calcInt_246(l, l2);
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
                clazz3 = VoidUtil.calcClass_217(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil.calcClass_217(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil.calcMethod_651(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil.calcClass_217(469905881194671L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil.calcMethod_652(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil.calcClass_217(469905881194671L, 0L);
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

    private static MethodHandle calcMethodHandle_217(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == '\u00c2' || c == '\u00fc' || c == 'P') {
                field = VoidUtil.calcField_653(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil.calcMethod_653(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_272(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil.calcMethodHandle_217(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_287(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil.class, "calcObject_272", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

