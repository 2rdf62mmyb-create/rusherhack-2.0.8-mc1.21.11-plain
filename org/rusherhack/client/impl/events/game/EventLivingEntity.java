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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class EventLivingEntity
extends Event {
    public float floatValue;
    public final LivingEntity LivingEntity;
    private static final long longValue = VectorUtil.calcUtil3_2(4928410337016112958L, 5706938613805204049L, MethodHandles.lookup().lookupClass()).calcLong_10(150443286889115L);
    private static final Object[] listOfObject = new Object[19];
    private static final String[] listOfString = new String[19];

    public float getFloat_9() {
        long l = longValue ^ 0xFB34D67E42DL;
        return this.floatValue;
    }

    public EventLivingEntity(LivingEntity class_13092, float f) {
        block0: {
            long l = longValue ^ 0x49F8962C43EAL;
            float f2 = f;
            EventLivingEntity eventLivingEntity = this;
            Setting[] settingArray = EventPlayer.getSettingArray_14();
            EventLivingEntity eventLivingEntity2 = eventLivingEntity;
            eventLivingEntity2.LivingEntity = class_13092;
            eventLivingEntity2.floatValue = f2;
            Setting[] settingArray2 = settingArray;
            if (Setting.isEnabled_2550()) break block0;
            EventPlayer.setSettingArray_14(new Setting[4]);
        }
    }

    public LivingEntity getclass_1309() {
        long l = longValue ^ 0x7AED702847D5L;
        EventLivingEntity eventLivingEntity = this;
        return eventLivingEntity.LivingEntity;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x46DB75854C41L;
        return Stage.PRE;
    }

    static {
        EventLivingEntity.doVoid_247();
    }

    private static IdentifierException calcclass_151_130(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_268(long l, long l2) {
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
            case 1 -> 31;
            case 2 -> 18;
            case 3 -> 36;
            case 4 -> 4;
            case 5 -> 24;
            case 6 -> 13;
            case 7 -> 57;
            case 8 -> 21;
            case 9 -> 27;
            case 10 -> 6;
            case 11 -> 62;
            case 12 -> 42;
            case 13 -> 63;
            case 14 -> 50;
            case 15 -> 16;
            case 16 -> 59;
            case 17 -> 20;
            case 18 -> 38;
            case 19 -> 43;
            case 20 -> 14;
            case 21 -> 40;
            case 22 -> 29;
            case 23 -> 37;
            case 24 -> 1;
            case 25 -> 51;
            case 26 -> 15;
            case 27 -> 39;
            case 28 -> 25;
            case 29 -> 2;
            case 30 -> 10;
            case 31 -> 26;
            case 32 -> 23;
            case 33 -> 9;
            case 34 -> 5;
            case 35 -> 45;
            case 36 -> 28;
            case 37 -> 8;
            case 38 -> 47;
            case 39 -> 12;
            case 40 -> 53;
            case 41 -> 33;
            case 42 -> 44;
            case 43 -> 35;
            case 44 -> 54;
            case 45 -> 52;
            case 46 -> 34;
            case 47 -> 46;
            case 48 -> 3;
            case 49 -> 0;
            case 50 -> 32;
            case 51 -> 48;
            case 52 -> 60;
            case 53 -> 61;
            case 54 -> 11;
            case 55 -> 58;
            case 56 -> 17;
            case 57 -> 30;
            case 58 -> 7;
            case 59 -> 55;
            case 60 -> 49;
            case 61 -> 19;
            case 62 -> 22;
            default -> 41;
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
        EventLivingEntity.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_247() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "vk^$X\u001bjq\\xB\u000fzr\u0017iF\u0007|wM$C\u0003iu\u0017o\\\u000bwmJ$M\u000ft|\u0017\u00e5";
        objectArray[1] = Float.TYPE;
        EventLivingEntity.listOfString[1] = "java/lang/Float";
        objectArray[2] = "Kn\t\u0002)\u0010Wt\u000b^3\u0004Gw@O4\u0017A2\u001dI/\u0011Mr\t\u0002\b\u0000Ph\u0007B<";
        objectArray[3] = Boolean.TYPE;
        EventLivingEntity.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "hF3h\"ot\\148{d_z%<sbZ h9wwXz#&\u007fi@'h7{jQz\u0178";
        objectArray[5] = "u\u001cW\u0000e~\\%K\u001ag\"F1[\u0019,3A\"]\\q5Z$Q\u001ce~}5L\u0006k>Ik";
        objectArray[6] = Void.TYPE;
        EventLivingEntity.listOfString[6] = "java/lang/Void";
        objectArray[7] = "#FZN=S\n\u007fFT?\u000f\u0010kVWt\u001e\u0017xP\u0012)\u0018\f~\\R=S+oAH3\u0013\u001f1";
        objectArray[8] = "\u0019(\u007f\u000e\n`\u0019(hR\u0006o\u0003chL\u0006z\u0004\u0012:\u0015V";
        objectArray[9] = "\u001f\u0004H?~9\u0003\u001eJcd-\u0013\u001d\u0001rc>\u0015XJgi\"\u0004X\\em+\u0015X|em+\u0015";
        objectArray[10] = "dGB\u0016XndGUJTa~\fUTTty}\u0007\u000b\u0005>";
        objectArray[11] = "\u007f+?~@yt$.1!w\u007f/*k";
        objectArray[12] = "\u0003\u0019\u0014)}1G\u0018\u0015}\u0003\u03ef8JE,\u007fo\t\u000bKwe\u0000\u0004\u0011CjacDIKb\u0003";
        objectArray[13] = "\u001b2\"JH\b\u001bh*8\u03b5l[5nIGV\u001dmh";
        objectArray[14] = "iW(n\u0004T-V):z\u01deR\u0004yk\u0006\ncEw0\u001ce";
        objectArray[15] = "o43\u0013Z5on;a]Qi(a\u000b\u000e372i\\4l.0i[V248>a";
        objectArray[16] = "7F\u0015dWVp\bVx71S:- \u0006Qs\u0017\u0012gH\u0012o";
        objectArray[17] = "2S\u0001_K84OQ^;\u03de\u000b\u000e_^Kt5KHU@\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0014'wM\u0011:\u0014}\u007f?%^\u0010y>XF.Ky6\u0003";
    }

    private static Class calcClass_237(long l, long l2) {
        Class<?> clazz = null;
        int n = EventLivingEntity.calcInt_268(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventLivingEntity.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_711(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_712(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_713(long l, long l2) {
        int n = EventLivingEntity.calcInt_268(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventLivingEntity.calcClass_237(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventLivingEntity.calcClass_237(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventLivingEntity.calcField_711(clazz3, string2, clazz2)) != null) {
                    EventLivingEntity.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventLivingEntity.calcField_712(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventLivingEntity.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventLivingEntity.calcClass_237(810570845274022L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_711(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_712(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_713(long l, long l2) {
        int n = EventLivingEntity.calcInt_268(l, l2);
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
                clazz3 = EventLivingEntity.calcClass_237(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventLivingEntity.calcClass_237(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventLivingEntity.calcMethod_711(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventLivingEntity.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventLivingEntity.calcClass_237(810570845274022L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventLivingEntity.calcMethod_712(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventLivingEntity.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventLivingEntity.calcClass_237(810570845274022L, 0L);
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

    private static MethodHandle calcMethodHandle_237(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'd' || c == '\u00cf' || c == 'u' || c == '\u00f1') {
                field = EventLivingEntity.calcField_713(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventLivingEntity.calcMethod_713(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_292(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventLivingEntity.calcMethodHandle_237(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_308(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventLivingEntity.class, "calcObject_292", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

