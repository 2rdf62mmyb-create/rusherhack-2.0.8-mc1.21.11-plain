/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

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
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventKeyboard
extends EventCancellable {
    private final int intValue;
    private final int intValue_1;
    private final int intValue_2;
    private final int intValue_3;
    private static final long longValue = VectorUtil.calcUtil3_2(1144810354323568994L, -8996033272477773749L, MethodHandles.lookup().lookupClass()).calcLong_10(173015902861384L);
    private static final Object[] listOfObject = new Object[17];
    private static final String[] listOfString = new String[17];

    public int getKey() {
        long l = longValue ^ 0x6E9CDFDD2B0BL;
        return this.intValue_3;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public int getAction() {
        long l = longValue ^ 0x74785CF00264L;
        return this.intValue_1;
    }

    public EventKeyboard(int n, int n2, int n3, int n4) {
        long l = longValue ^ 0xEF1C80A4415L;
        int n5 = n4;
        EventKeyboard eventKeyboard = this;
        int[] nArray = EventMouse.getIntArray_1();
        EventKeyboard eventKeyboard2 = eventKeyboard;
        EventKeyboard eventKeyboard3 = eventKeyboard;
        eventKeyboard3.intValue_3 = n;
        eventKeyboard3.intValue_2 = n2;
        eventKeyboard2.intValue_1 = n3;
        eventKeyboard2.intValue = n5;
        int[] nArray2 = nArray;
        if (nArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public int getScanCode() {
        long l = longValue ^ 0x7C739292524CL;
        return this.intValue_2;
    }

    public int getModifiers() {
        long l = longValue ^ 0xF3D63640439L;
        return this.intValue;
    }

    static {
        EventKeyboard.doVoid_19();
    }

    private static IdentifierException calcclass_151_8(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_19(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 24;
            case 2 -> 22;
            case 3 -> 36;
            case 4 -> 31;
            case 5 -> 0;
            case 6 -> 55;
            case 7 -> 39;
            case 8 -> 49;
            case 9 -> 8;
            case 10 -> 51;
            case 11 -> 6;
            case 12 -> 7;
            case 13 -> 12;
            case 14 -> 61;
            case 15 -> 59;
            case 16 -> 11;
            case 17 -> 26;
            case 18 -> 25;
            case 19 -> 16;
            case 20 -> 32;
            case 21 -> 50;
            case 22 -> 30;
            case 23 -> 52;
            case 24 -> 53;
            case 25 -> 47;
            case 26 -> 14;
            case 27 -> 3;
            case 28 -> 43;
            case 29 -> 62;
            case 30 -> 58;
            case 31 -> 28;
            case 32 -> 13;
            case 33 -> 44;
            case 34 -> 33;
            case 35 -> 45;
            case 36 -> 4;
            case 37 -> 23;
            case 38 -> 35;
            case 39 -> 19;
            case 40 -> 9;
            case 41 -> 17;
            case 42 -> 63;
            case 43 -> 18;
            case 44 -> 38;
            case 45 -> 37;
            case 46 -> 54;
            case 47 -> 1;
            case 48 -> 15;
            case 49 -> 27;
            case 50 -> 57;
            case 51 -> 5;
            case 52 -> 41;
            case 53 -> 29;
            case 54 -> 42;
            case 55 -> 48;
            case 56 -> 21;
            case 57 -> 10;
            case 58 -> 40;
            case 59 -> 46;
            case 60 -> 34;
            case 61 -> 20;
            case 62 -> 2;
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
        EventKeyboard.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_19() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "RZsv@}N@q*Zi^C:;^aXF`vSxT\u0006q.WfI[:;^aXF`v[fM]`vw~XF`\u0013Wq_Gu*V";
        objectArray[1] = Integer.TYPE;
        EventKeyboard.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "4,95;|4,.i7s.g.w7f)\u0016|.g";
        objectArray[3] = "%WA(\t`9MCt\u0013t)N\be\u0014g/\u000bUc\u000fa#KA((p>QOh\u001c";
        objectArray[4] = Boolean.TYPE;
        EventKeyboard.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        EventKeyboard.listOfString[5] = "java/lang/Void";
        objectArray[6] = "ix)W\u00151ub+\u000b\u000f%ea`\u001a\u000b-cd:W\u00064o$+\u000f\u0002*ry`\u001a\u000b-cd:W\u000e*v\u007f:W\"2cd:4\b1uo";
        objectArray[7] = ":q";
        objectArray[8] = "\u001e@e\u000e9\f\u0015OtAX\u0002\u001eDp\u001b";
        objectArray[9] = "w~B\u0007?Qj-Gji1,cF\u001byOt}D\u0014\u0000\bjw\\\u0013~PtuSj";
        objectArray[10] = "$|\u001d6w\u0001|x\u001fl\u0016\u01d9\u001ez\u0014:tC/!\u001dj+=\"y\u0007+wWn#\u00158\u0016";
        objectArray[11] = "li{*'\r4mypF\u03eaVor&$Og4{v{1";
        objectArray[12] = "0`K\u000b2m-3Nf\u03a6\rk=[\u001b3v3}\u001b]";
        objectArray[13] = "zi\u001bf@5g:\u001e\u000b\u0261U!4\u000bvA.ytK0";
        objectArray[14] = "pF\u001f%[tm\u0015\u001aH\u052e\u0014+\u001b\u000f5Zos[Os";
        objectArray[15] = "Hg\u007f|I\u000fU4z\u0011\u01afo\u0013:olH\u0014Kz/*";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "{#@nX\u0010:'\u0004/f\u03ecG C&[E9\"Fh\u000f/";
    }

    private static Class calcClass_19(long l, long l2) {
        Class<?> clazz = null;
        int n = EventKeyboard.calcInt_19(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventKeyboard.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_57(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_58(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_59(long l, long l2) {
        int n = EventKeyboard.calcInt_19(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventKeyboard.calcClass_19(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventKeyboard.calcClass_19(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventKeyboard.calcField_57(clazz3, string2, clazz2)) != null) {
                    EventKeyboard.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventKeyboard.calcField_58(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventKeyboard.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventKeyboard.calcClass_19(599427790677009L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_57(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_58(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_59(long l, long l2) {
        int n = EventKeyboard.calcInt_19(l, l2);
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
                clazz3 = EventKeyboard.calcClass_19(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventKeyboard.calcClass_19(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventKeyboard.calcMethod_57(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventKeyboard.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventKeyboard.calcClass_19(599427790677009L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventKeyboard.calcMethod_58(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventKeyboard.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventKeyboard.calcClass_19(599427790677009L, 0L);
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

    private static MethodHandle calcMethodHandle_19(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == '\u00c7' || c == '\u00f4' || c == '\u00f9') {
                field = EventKeyboard.calcField_59(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventKeyboard.calcMethod_59(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_24(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventKeyboard.calcMethodHandle_19(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_24(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventKeyboard.class, "calcObject_24", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

