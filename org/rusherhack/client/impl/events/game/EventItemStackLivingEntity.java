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
import net.minecraft.world.item.ItemStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventItemStackLivingEntity
extends Event {
    private final ItemStack ItemStack;
    private final LivingEntity LivingEntity;
    private static final long longValue = VectorUtil.calcUtil3_2(-2934600799728585761L, -6824712017523250586L, MethodHandles.lookup().lookupClass()).calcLong_10(277579549431896L);
    private static final Object[] listOfObject = new Object[18];
    private static final String[] listOfString = new String[18];

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x3A21359EBCD6L;
        return Stage.ON;
    }

    public LivingEntity getclass_1309() {
        long l = longValue ^ 0x20F198D10DABL;
        EventItemStackLivingEntity eventItemStackLivingEntity = this;
        return eventItemStackLivingEntity.LivingEntity;
    }

    public ItemStack getclass_1799() {
        long l = longValue ^ 0x2F9F56E648AL;
        EventItemStackLivingEntity eventItemStackLivingEntity = this;
        return eventItemStackLivingEntity.ItemStack;
    }

    public EventItemStackLivingEntity(LivingEntity class_13092, ItemStack object) {
        long l = longValue ^ 0x3770C0453452L;
        EventItemStackLivingEntity eventItemStackLivingEntity = eventItemStackLivingEntity2;
        EventItemStackLivingEntity eventItemStackLivingEntity2 = object;
        object = eventItemStackLivingEntity;
        Setting[] settingArray = EventPlayer.getSettingArray_14();
        Object object2 = object;
        object2.LivingEntity = class_13092;
        object2.ItemStack = eventItemStackLivingEntity2;
        Setting[] settingArray2 = settingArray;
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    static {
        EventItemStackLivingEntity.doVoid_249();
    }

    private static IdentifierException calcclass_151_131(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_270(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 8;
            case 2 -> 41;
            case 3 -> 46;
            case 4 -> 19;
            case 5 -> 0;
            case 6 -> 28;
            case 7 -> 30;
            case 8 -> 14;
            case 9 -> 59;
            case 10 -> 24;
            case 11 -> 53;
            case 12 -> 38;
            case 13 -> 11;
            case 14 -> 5;
            case 15 -> 52;
            case 16 -> 36;
            case 17 -> 55;
            case 18 -> 1;
            case 19 -> 16;
            case 20 -> 26;
            case 21 -> 17;
            case 22 -> 63;
            case 23 -> 2;
            case 24 -> 62;
            case 25 -> 56;
            case 26 -> 33;
            case 27 -> 58;
            case 28 -> 37;
            case 29 -> 40;
            case 30 -> 22;
            case 31 -> 45;
            case 32 -> 23;
            case 33 -> 18;
            case 34 -> 13;
            case 35 -> 34;
            case 36 -> 20;
            case 37 -> 50;
            case 38 -> 15;
            case 39 -> 21;
            case 40 -> 12;
            case 41 -> 3;
            case 42 -> 43;
            case 43 -> 27;
            case 44 -> 9;
            case 45 -> 60;
            case 46 -> 6;
            case 47 -> 54;
            case 48 -> 32;
            case 49 -> 44;
            case 50 -> 51;
            case 51 -> 7;
            case 52 -> 47;
            case 53 -> 42;
            case 54 -> 39;
            case 55 -> 48;
            case 56 -> 49;
            case 57 -> 61;
            case 58 -> 10;
            case 59 -> 31;
            case 60 -> 4;
            case 61 -> 57;
            case 62 -> 29;
            default -> 25;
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
        EventItemStackLivingEntity.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_249() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "!33\u0011~[=)1MdO-*z\\`G+/ \u0011eC>-zZzK 5'\u0011kO#$z\u015c";
        objectArray[1] = "\u0000j\u0007\u0004\u0019\"\u0000j\u0010X\u0015-\u001a!\u0010F\u00158\u001dPB\u0019Dr";
        objectArray[2] = "xuR-]}doPqGitl\u001b`@zr)PuJfc)FwNor)fwNor";
        objectArray[3] = "U?\u0003,\\\tI%\u0001pF\u001dY&JaA\u000e_c\u0017gZ\bS#\u0003,}\u0019N9\rlI";
        objectArray[4] = Boolean.TYPE;
        EventItemStackLivingEntity.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "\\\u001a\tf\\6@\u0000\u000b:F\"P\u0003@+B*V\u0006\u001afG.C\u0004@-X&]\u001c\u001dfI\"^\r@\u0176";
        objectArray[6] = ", 4p\u007f8\u0005\u0019(j}d\u001f\r8i6u\u0018\u001e>,ks\u0003\u00182l\u007f8$\t/vqx\u0010W";
        objectArray[7] = Void.TYPE;
        EventItemStackLivingEntity.listOfString[7] = "java/lang/Void";
        objectArray[8] = "::,P=8::;\f17 q;\u00121\"'\u0000iKa";
        objectArray[9] = "obBA*XobU\u001d&Wu)U\u0003&BrX\u0007X~\b";
        objectArray[10] = "\u0006U!O\u00119\rZ0\u0000p7\u0006Q4Z";
        objectArray[11] = "I\n\f\u0004[P\u001fY\u00178\u044a:N\u001aBX\u000bGO\u0005M\u0001";
        objectArray[12] = "<8<\b L|j!\u0016\u0010\u0191\u0007f#Sj\u0013`:%R *";
        objectArray[13] = "NIu\u001aX\u0012\u000b\u0019v\u000b'\u019dt\u001e(\u0007V\u0015\u001b\u001e!\u0004ZyI\u001dd\u001dID\u000fNx\u001f'";
        objectArray[14] = "+\r\u007feg(n]|t\u0018\u0398\u0011Z\"xi/~Z+{eC";
        objectArray[15] = "\u0005gIP-`S4Rl\u0172\n\u00052\u0006T/7\u0001vS\b";
        objectArray[16] = "{\u0013*g,/,\t*3W\u0004\u0004puh1/9\u001c\"r1{";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "H\u001d9\u0010\u0003\u000b\u001eN\",SaL\u000b\u007fPQ\u001c\tH'G:\\\u000bH:GG\u0019H\u0010-,";
    }

    private static Class calcClass_239(long l, long l2) {
        Class<?> clazz = null;
        int n = EventItemStackLivingEntity.calcInt_270(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventItemStackLivingEntity.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_717(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_718(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_719(long l, long l2) {
        int n = EventItemStackLivingEntity.calcInt_270(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventItemStackLivingEntity.calcClass_239(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventItemStackLivingEntity.calcClass_239(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventItemStackLivingEntity.calcField_717(clazz3, string2, clazz2)) != null) {
                    EventItemStackLivingEntity.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventItemStackLivingEntity.calcField_718(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventItemStackLivingEntity.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventItemStackLivingEntity.calcClass_239(734527950482026L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_717(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_718(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_719(long l, long l2) {
        int n = EventItemStackLivingEntity.calcInt_270(l, l2);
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
                clazz3 = EventItemStackLivingEntity.calcClass_239(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventItemStackLivingEntity.calcClass_239(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventItemStackLivingEntity.calcMethod_717(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventItemStackLivingEntity.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventItemStackLivingEntity.calcClass_239(734527950482026L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventItemStackLivingEntity.calcMethod_718(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventItemStackLivingEntity.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventItemStackLivingEntity.calcClass_239(734527950482026L, 0L);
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

    private static MethodHandle calcMethodHandle_239(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == '\u00db' || c == 'n' || c == '\u00d2') {
                field = EventItemStackLivingEntity.calcField_719(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventItemStackLivingEntity.calcMethod_719(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_294(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventItemStackLivingEntity.calcMethodHandle_239(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_310(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventItemStackLivingEntity.class, "calcObject_294", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

