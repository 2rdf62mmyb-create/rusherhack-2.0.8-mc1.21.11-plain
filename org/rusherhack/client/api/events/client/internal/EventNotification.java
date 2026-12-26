/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.internal;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventNotification
extends EventCancellable {
    private final boolean boolValue;
    private final NotificationType notificationType;
    private final Component Component;
    private final boolean boolValue_1;
    private static String[] listOfString;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    public EventNotification(NotificationType notificationType, Component class_25612, boolean bl, boolean bl2) {
        long l = longValue ^ 0x7A8D22D295EDL;
        boolean bl3 = bl2;
        EventNotification eventNotification = this;
        String[] stringArray = EventNotification.getStringArray_1();
        EventNotification eventNotification2 = eventNotification;
        EventNotification eventNotification3 = eventNotification;
        eventNotification3.notificationType = notificationType;
        eventNotification3.Component = class_25612;
        eventNotification2.boolValue_1 = bl;
        eventNotification2.boolValue = bl3;
        String[] stringArray2 = stringArray;
        if (stringArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public NotificationType getType() {
        long l = longValue ^ 0x1B7F022521AEL;
        return this.notificationType;
    }

    public Component getText() {
        long l = longValue ^ 0x322F7204A958L;
        return this.Component;
    }

    public boolean isChat() {
        long l = longValue ^ 0x2E64B05EEEA5L;
        return this.boolValue_1;
    }

    public boolean isHud() {
        long l = longValue ^ 0x613188FEC802L;
        return this.boolValue;
    }

    public static void setStringArray_1(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_1() {
        return listOfString;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7812049528924600157L, -7674161103217094745L, MethodHandles.lookup().lookupClass()).calcLong_10(91295629594651L);
        long l = longValue ^ 0x6D7C3E792510L;
        listOfObject = new Object[19];
        listOfString_1 = new String[19];
        EventNotification.doVoid_23();
        if (EventNotification.getStringArray_1() != null) {
            EventNotification.setStringArray_1(new String[1]);
        }
    }

    private static IdentifierException calcclass_151_10(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_23(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 37;
            case 2 -> 12;
            case 3 -> 31;
            case 4 -> 54;
            case 5 -> 4;
            case 6 -> 60;
            case 7 -> 25;
            case 8 -> 16;
            case 9 -> 59;
            case 10 -> 1;
            case 11 -> 38;
            case 12 -> 53;
            case 13 -> 50;
            case 14 -> 48;
            case 15 -> 62;
            case 16 -> 40;
            case 17 -> 0;
            case 18 -> 7;
            case 19 -> 10;
            case 20 -> 21;
            case 21 -> 26;
            case 22 -> 24;
            case 23 -> 43;
            case 24 -> 32;
            case 25 -> 51;
            case 26 -> 9;
            case 27 -> 19;
            case 28 -> 44;
            case 29 -> 2;
            case 30 -> 29;
            case 31 -> 45;
            case 32 -> 58;
            case 33 -> 5;
            case 34 -> 41;
            case 35 -> 55;
            case 36 -> 23;
            case 37 -> 30;
            case 38 -> 14;
            case 39 -> 34;
            case 40 -> 20;
            case 41 -> 18;
            case 42 -> 13;
            case 43 -> 15;
            case 44 -> 35;
            case 45 -> 11;
            case 46 -> 3;
            case 47 -> 42;
            case 48 -> 47;
            case 49 -> 22;
            case 50 -> 27;
            case 51 -> 61;
            case 52 -> 49;
            case 53 -> 52;
            case 54 -> 46;
            case 55 -> 8;
            case 56 -> 57;
            case 57 -> 56;
            case 58 -> 17;
            case 59 -> 36;
            case 60 -> 28;
            case 61 -> 39;
            case 62 -> 33;
            default -> 6;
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
        EventNotification.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_23() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "0'p\u001b~\t,=rGd\u001d<>9V`\u0015:;c\u001bm\f6{rCi\u0012+&9V`\u0015:;c\u001be\u0012+0e[m\u0010q\u0010aPb\b\u0011:c\\j\u0015<4c\\c\u0012";
        objectArray[1] = Boolean.TYPE;
        EventNotification.listOfString_1[1] = "java/lang/Boolean";
        objectArray[2] = "\f4B\u0019\u001cky\u0014I\u0016\r$\u0004\fZ\u0011\u0004ml";
        objectArray[3] = Void.TYPE;
        EventNotification.listOfString_1[3] = "java/lang/Void";
        objectArray[4] = "-o5Bo*XO>M~e%W-Jw,M";
        objectArray[5] = "kFz_YCw\\x\u0003CWg_3\u0012DDa\u001an\u0014_BmZz_xSp@t\u001fL";
        objectArray[6] = "tT\u0016!:\ttT\u0001}6\u0006n\u001f\u0001c6\u0013inS:f";
        objectArray[7] = "CV\u0010\u00115ZCV\u0007M9UY\u001d\u0007S9@^lV\nn\u0002";
        objectArray[8] = "$C\u0012D\u007f+8Y\u0010\u0018e?(Z[\tb,.\u001f\u001b\u0005y7-X\u0016\u000by7$_[$b*\"W\u001c\tl*\"^\u001b>t..";
        objectArray[9] = "lk\u0012g\u001eygd\u0003(\u007fwlo\u0007r";
        objectArray[10] = "Y35=&\u0002\rq<T\u0517|K%ko8\u0004\f5i";
        objectArray[11] = "O}`Sa\u0012\u001b?i:\u01c0l\u001e??Zc\u0007Bxd\\";
        objectArray[12] = "d$(B#!0f!+\u01f1_05/A5%w!4O^eo'/V;524-+";
        objectArray[13] = "Lm{W. \u0016i=G\u0013\u01bcwwi\u0013(;\u000f0y\u0011\u0013b\u0013sgUv2N`e(";
        objectArray[14] = "28\n[RJh<LKo\u03e9\t\"\u0018\u001fTQqe\b\u001do";
        objectArray[15] = "\u0013%\u001f|QpGg\u0016\u0015E\u000e@n\u001eoE7\u0018d\u0005m,2M;\u0000|\u0015jG \u0002\u0015";
        objectArray[16] = "&\u0011\u007f\u0004+grSvm\u0485\u00194\u0007!V5as\u0017#";
        objectArray[17] = "cw:?_\u0004753V\u00fbz1m2nI@}q'n";
        Object[] objectArray2 = objectArray;
        objectArray[18] = ";)\u0003=:!ok\nT\u01a8_o8\u0004>,%(,\u001f0G";
    }

    private static Class calcClass_23(long l, long l2) {
        Class<?> clazz = null;
        int n = EventNotification.calcInt_23(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventNotification.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_69(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_70(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_71(long l, long l2) {
        int n = EventNotification.calcInt_23(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = EventNotification.calcClass_23(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventNotification.calcClass_23(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventNotification.calcField_69(clazz3, string2, clazz2)) != null) {
                    EventNotification.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventNotification.calcField_70(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventNotification.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventNotification.calcClass_23(687827772550721L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_69(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_70(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_71(long l, long l2) {
        int n = EventNotification.calcInt_23(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventNotification.calcClass_23(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventNotification.calcClass_23(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventNotification.calcMethod_69(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventNotification.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventNotification.calcClass_23(687827772550721L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventNotification.calcMethod_70(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventNotification.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventNotification.calcClass_23(687827772550721L, 0L);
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

    private static MethodHandle calcMethodHandle_23(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'q' || c == '\u00e8' || c == '\u00db' || c == '\u00a4') {
                field = EventNotification.calcField_71(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventNotification.calcMethod_71(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_28(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventNotification.calcMethodHandle_23(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_28(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventNotification.class, "calcObject_28", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

