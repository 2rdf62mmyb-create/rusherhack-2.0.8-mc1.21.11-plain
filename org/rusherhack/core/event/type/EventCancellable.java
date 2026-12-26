/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.type;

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
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class EventCancellable
extends Event {
    private boolean boolValue;
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public void setCancelled(boolean bl) {
        long l = longValue ^ 0x397CD7667323L;
        boolean bl2 = bl;
        EventCancellable eventCancellable = this;
        eventCancellable.boolValue = bl2;
    }

    public EventCancellable() {
        block0: {
            long l = longValue ^ 0x7E95DAC1B8A4L;
            Setting[] settingArray = Event.getSettingArray_31();
            this.boolValue = 2 & 5;
            Setting[] settingArray2 = settingArray;
            if (Setting.isEnabled_2550()) break block0;
            Event.setSettingArray_32(new Setting[1]);
        }
    }

    public boolean isCancelled() {
        long l = longValue ^ 0x5C44B19FF7EEL;
        return this.boolValue;
    }

    public EventCancellable(Stage object) {
        long l = longValue ^ 0x1417B6231E0EL;
        EventCancellable eventCancellable = object2;
        Object object2 = object;
        object = eventCancellable;
        Setting[] settingArray = Event.getSettingArray_31();
        super((Stage)((Object)object2));
        ((EventCancellable)object).boolValue = 3 & 4;
        Setting[] settingArray2 = settingArray;
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static void setString(String string) {
        EventCancellable.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(5841526952817595248L, 4102047719889495324L, MethodHandles.lookup().lookupClass()).calcLong_10(11354887817863L);
        long l = longValue ^ 0x7CA2225797D3L;
        listOfObject = new Object[18];
        listOfString = new String[18];
        EventCancellable.doVoid_1176();
        if (EventCancellable.getString() == null) {
            EventCancellable.setString("tJBVUb");
        }
    }

    private static IdentifierException calcclass_151_564(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1467(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 27;
            case 2 -> 32;
            case 3 -> 11;
            case 4 -> 52;
            case 5 -> 34;
            case 6 -> 2;
            case 7 -> 5;
            case 8 -> 43;
            case 9 -> 53;
            case 10 -> 40;
            case 11 -> 41;
            case 12 -> 1;
            case 13 -> 21;
            case 14 -> 13;
            case 15 -> 4;
            case 16 -> 46;
            case 17 -> 3;
            case 18 -> 22;
            case 19 -> 18;
            case 20 -> 54;
            case 21 -> 6;
            case 22 -> 48;
            case 23 -> 19;
            case 24 -> 57;
            case 25 -> 49;
            case 26 -> 12;
            case 27 -> 37;
            case 28 -> 29;
            case 29 -> 28;
            case 30 -> 58;
            case 31 -> 20;
            case 32 -> 47;
            case 33 -> 26;
            case 34 -> 50;
            case 35 -> 60;
            case 36 -> 42;
            case 37 -> 51;
            case 38 -> 63;
            case 39 -> 56;
            case 40 -> 24;
            case 41 -> 8;
            case 42 -> 38;
            case 43 -> 55;
            case 44 -> 33;
            case 45 -> 45;
            case 46 -> 30;
            case 47 -> 44;
            case 48 -> 39;
            case 49 -> 0;
            case 50 -> 25;
            case 51 -> 61;
            case 52 -> 16;
            case 53 -> 14;
            case 54 -> 59;
            case 55 -> 9;
            case 56 -> 35;
            case 57 -> 62;
            case 58 -> 15;
            case 59 -> 7;
            case 60 -> 36;
            case 61 -> 17;
            case 62 -> 23;
            default -> 31;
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
        EventCancellable.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1176() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "MKTYkKQQV\u0005q_AR\u001d\u0014vLG\u0017V\u0001|PV\u0017G\u000ei[\f|E\u0012wJ";
        objectArray[1] = "\u0004w1(\u0012$-N-2\u0010x7Z=1[i0I;t\u0006o+O74\u0012$\f^*.\u001cd8\u0000";
        objectArray[2] = "+yBwn\u00137c@+t\u0007'`\u000b:s\u0014!%@/y\b0%Q l\u0003jNS<r\u0012\u0007jK:y\n(jG5y";
        objectArray[3] = "\u0016c{\u000bPF\u0016clW\\I\f(lI\\\\\u000bY>\u0010\f";
        objectArray[4] = "\u0006~c\u001f0\u001f\u001adaC*\u000b\ng*R-\u0018\f\"wT6\u001e\u0000bc\u001f\u0011\u000f\u001dxm_%";
        objectArray[5] = Boolean.TYPE;
        EventCancellable.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = Void.TYPE;
        EventCancellable.listOfString[6] = "java/lang/Void";
        objectArray[7] = "k8*`\u007f\n`7;/\u0002\u0012s02f";
        objectArray[8] = "\u0017FYEnX>\u007fE_l\u0004$kU\\'\u0015#xS\u0019z\u00138~_YnX\u001foBC`\u0018+1";
        objectArray[9] = "G`Km\u001a(LoZ\"{&Gd^x";
        objectArray[10] = "j\u0019k\"L\u001fh\u0015gB\u027e`7R&{P\u00031\u0002i 7";
        objectArray[11] = "\u007fHD]\u0005{+\\\u0010Cf\u01b2F\u0011JM](w\u0016DI\u001a\u0018";
        objectArray[12] = "Zgv\u0016wf\u000es\"\b\u0014oc9'Vlu\u0005<u\t\u007f\u0005Y=$\u0013dc\\o{\u0000\u0014";
        objectArray[13] = "^)\"Z\nI\u001elp^{\u01cee-;Z\u001aG\u001ez8G\u0000*Y\u007f9\u001cC\u001aT}$H{";
        objectArray[14] = "\u000f\u0007R9T:\r\u000b^Y\u0572ERL\u001f`H&T\u001cP;/y\u0005\u000f\u001fa\u001ft\u0007\u0012KY";
        objectArray[15] = "kV7Y9p+\u0013e]H\u03c8PR.Y)~+\u0005-D3\u0013";
        objectArray[16] = ")7\u0005R\u0015A}#QLv\u0461\u0010n\u000bBM\u0012!i\u0005F\n\",:\u0012\u0010N\u0012!8\u000fDv";
        Object[] objectArray2 = objectArray;
        objectArray[17] = ",6&e_\u0000x\"r{<\u0257\u0015i3a]\u000en>0|G";
    }

    private static Class calcClass_1057(long l, long l2) {
        Class<?> clazz = null;
        int n = EventCancellable.calcInt_1467(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventCancellable.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3171(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3172(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3173(long l, long l2) {
        int n = EventCancellable.calcInt_1467(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellable.calcClass_1057(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellable.calcClass_1057(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellable.calcField_3171(clazz3, string2, clazz2)) != null) {
                    EventCancellable.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellable.calcField_3172(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellable.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellable.calcClass_1057(636458275615090L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3171(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3172(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3173(long l, long l2) {
        int n = EventCancellable.calcInt_1467(l, l2);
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
                clazz3 = EventCancellable.calcClass_1057(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellable.calcClass_1057(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellable.calcMethod_3171(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellable.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellable.calcClass_1057(636458275615090L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellable.calcMethod_3172(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellable.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellable.calcClass_1057(636458275615090L, 0L);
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

    private static MethodHandle calcMethodHandle_1057(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00eb' || c == 'A' || c == '\u00a4' || c == '\u00e3') {
                field = EventCancellable.calcField_3173(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventCancellable.calcMethod_3173(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1480(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventCancellable.calcMethodHandle_1057(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1686(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellable.class, "calcObject_1480", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

