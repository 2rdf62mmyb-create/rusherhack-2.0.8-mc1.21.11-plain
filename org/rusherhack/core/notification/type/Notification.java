/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.notification.type;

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
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public abstract class Notification {
    private final String string;
    private final NotificationType notificationType;
    private final int intValue;
    private static String string_1;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public NotificationType getType() {
        long l = longValue ^ 0x4F45897B1FEEL;
        return this.notificationType;
    }

    public Notification(String string, NotificationType notificationType, int n) {
        Notification notification;
        int n2 = n;
        Notification notification2 = notification = this;
        notification.string = string;
        notification2.notificationType = notificationType;
        notification2.intValue = n2;
    }

    public Notification(String string, NotificationType object) {
        Notification notification = notificationType;
        NotificationType notificationType = object;
        object = notification;
        NotificationType notificationType2 = notificationType;
        super(string, notificationType2, notificationType2.getTypeID());
    }

    public int getID() {
        long l = longValue ^ 0x4DB15847291DL;
        return this.intValue;
    }

    public String getText() {
        long l = longValue ^ 0x698CF58A3CL;
        return this.string;
    }

    public static String calcString_1223(String string) {
        long l = longValue ^ 0x39DD95F72857L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 4 << (2 ^ 3);
        int cfr_ignored_0 = 2 << 3 ^ 4;
        int n4 = n2;
        int n5 = 4 << 3 ^ 3;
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

    public static void setString(String string) {
        string_1 = string;
    }

    public static String getString() {
        return string_1;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-1088560316757099509L, 2370984944420186399L, MethodHandles.lookup().lookupClass()).calcLong_10(237245986701068L);
        long l = longValue ^ 0x5817E59FDD7BL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Notification.doVoid_1187();
        if (Notification.getString() == null) {
            Notification.setString("gz0IO");
        }
    }

    private static IdentifierException calcclass_151_572(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1478(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 36;
            case 2 -> 49;
            case 3 -> 7;
            case 4 -> 55;
            case 5 -> 61;
            case 6 -> 14;
            case 7 -> 24;
            case 8 -> 63;
            case 9 -> 48;
            case 10 -> 4;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 1;
            case 14 -> 53;
            case 15 -> 54;
            case 16 -> 5;
            case 17 -> 28;
            case 18 -> 23;
            case 19 -> 31;
            case 20 -> 34;
            case 21 -> 21;
            case 22 -> 58;
            case 23 -> 8;
            case 24 -> 16;
            case 25 -> 50;
            case 26 -> 35;
            case 27 -> 25;
            case 28 -> 40;
            case 29 -> 42;
            case 30 -> 13;
            case 31 -> 62;
            case 32 -> 60;
            case 33 -> 30;
            case 34 -> 12;
            case 35 -> 10;
            case 36 -> 33;
            case 37 -> 22;
            case 38 -> 47;
            case 39 -> 6;
            case 40 -> 15;
            case 41 -> 56;
            case 42 -> 29;
            case 43 -> 51;
            case 44 -> 17;
            case 45 -> 39;
            case 46 -> 57;
            case 47 -> 37;
            case 48 -> 32;
            case 49 -> 19;
            case 50 -> 11;
            case 51 -> 43;
            case 52 -> 9;
            case 53 -> 38;
            case 54 -> 20;
            case 55 -> 45;
            case 56 -> 46;
            case 57 -> 18;
            case 58 -> 44;
            case 59 -> 27;
            case 60 -> 0;
            case 61 -> 41;
            case 62 -> 2;
            default -> 52;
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
        Notification.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1187() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@vk<G\u0016\\li`]\u0002Lo\"qZ\u0011J*b}A\nImosA\n@j\"fL\u0013J*B}A\nImosA\n@j";
        objectArray[1] = Integer.TYPE;
        Notification.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "[]Hm;>[]_171A\u0016_/7$Fg\rvg";
        objectArray[3] = "PqD?{=[~Up\u0006%Hy\\9";
        objectArray[4] = Character.TYPE;
        Notification.listOfString[4] = "java/lang/Character";
        objectArray[5] = Void.TYPE;
        Notification.listOfString[5] = "java/lang/Void";
        objectArray[6] = "\u007f0U\r9Gc*WQ#Ss)\u001c@$@ul\\L?[v+QB?[\u007f,\u001cm$Fy$[@*Fy-\\w2Bu";
        objectArray[7] = "B)awYNI&p88@B-tb";
        objectArray[8] = "H\u0011c5v}LI9Y$F\u001eLmd5>Y\u0013{!H\u007fEE;$08\u001aS~Y";
        objectArray[9] = "\u0015\u0003>\rV$\u0013\u001ay\u0001.1O\u000e|#RZ\u0016X|\u0001\u0010bA\t6Q.`_\u0003=\u0007Lf_\u000bcj";
        objectArray[10] = "o9^=sNi \u00191\u000bT8;\t&k0lb\u001c15\b;3Va\u000b";
        objectArray[11] = ".L24\t'*\u0014hX\u0504\u001c{\u0017o?Ob}\u000e(37";
        objectArray[12] = "p,]I\u0013%tt\u0007%\u016b\u001e%w\u0000BU`#nGN-%}x\\J\u0015'q#W%";
        objectArray[13] = "\u0005tB1Mv\u0001,\u0018]\u04e7MP/\u001f:\u000b3V6X6";
        objectArray[14] = "^\"\u0016\u0017SzZzL{\u0253A\ra\u000bJ\b-\n%OD";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u007fd[VL0{<\u0001:\u045a\u000b)dDQL3~5\u000e\u0001";
    }

    private static Class calcClass_1068(long l, long l2) {
        Class<?> clazz = null;
        int n = Notification.calcInt_1478(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Notification.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3204(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3205(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3206(long l, long l2) {
        int n = Notification.calcInt_1478(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Notification.calcClass_1068(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Notification.calcClass_1068(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Notification.calcField_3204(clazz3, string2, clazz2)) != null) {
                    Notification.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Notification.calcField_3205(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Notification.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Notification.calcClass_1068(539479172485582L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3204(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3205(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3206(long l, long l2) {
        int n = Notification.calcInt_1478(l, l2);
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
                clazz3 = Notification.calcClass_1068(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Notification.calcClass_1068(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Notification.calcMethod_3204(clazz, string, clazz2, n2, classArray2)) != null) {
                        Notification.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Notification.calcClass_1068(539479172485582L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Notification.calcMethod_3205(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Notification.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Notification.calcClass_1068(539479172485582L, 0L);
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

    private static MethodHandle calcMethodHandle_1068(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e5' || c == 'J' || c == '\u00fd' || c == '\u00cb') {
                field = Notification.calcField_3206(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Notification.calcMethod_3206(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1494(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Notification.calcMethodHandle_1068(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1700(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Notification.class, "calcObject_1494", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

