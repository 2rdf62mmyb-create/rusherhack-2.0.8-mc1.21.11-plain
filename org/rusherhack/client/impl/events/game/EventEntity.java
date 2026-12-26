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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventEntity
extends EventCancellable {
    private final double doubleValue;
    private final double doubleValue_1;
    private final Entity Entity;
    private static int[] listOfInt;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public Entity getclass_1297() {
        long l = longValue ^ 0x7D276178D7D9L;
        EventEntity eventEntity = this;
        return eventEntity.Entity;
    }

    public double getDouble_4() {
        long l = longValue ^ 0x1CC28213A37EL;
        return this.doubleValue_1;
    }

    public double getDouble_5() {
        long l = longValue ^ 0x25EB6F4341FDL;
        return this.doubleValue;
    }

    public EventEntity(Entity object, double d, double d2) {
        block0: {
            long l = longValue ^ 0x31DFBC4F5222L;
            EventEntity eventEntity = eventEntity2;
            EventEntity eventEntity2 = object;
            object = eventEntity;
            int[] nArray = EventEntity.getIntArray_13();
            Object object2 = object;
            object.Entity = eventEntity2;
            object2.doubleValue_1 = d;
            object2.doubleValue = d2;
            int[] nArray2 = nArray;
            if (!Setting.isEnabled_2549()) break block0;
            EventEntity.setIntArray_13(new int[3]);
        }
    }

    public static void setIntArray_13(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_13() {
        return listOfInt;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(5128945146311934277L, -5835990334377440578L, MethodHandles.lookup().lookupClass()).calcLong_10(228487281442100L);
        long l = longValue ^ 0x118BCBC348ABL;
        listOfObject = new Object[17];
        listOfString = new String[17];
        EventEntity.doVoid_263();
        if (EventEntity.getIntArray_13() != null) {
            EventEntity.setIntArray_13(new int[4]);
        }
    }

    private static IdentifierException calcclass_151_134(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_284(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 52;
            case 2 -> 23;
            case 3 -> 16;
            case 4 -> 8;
            case 5 -> 25;
            case 6 -> 29;
            case 7 -> 53;
            case 8 -> 43;
            case 9 -> 41;
            case 10 -> 22;
            case 11 -> 40;
            case 12 -> 35;
            case 13 -> 28;
            case 14 -> 46;
            case 15 -> 44;
            case 16 -> 61;
            case 17 -> 4;
            case 18 -> 20;
            case 19 -> 30;
            case 20 -> 2;
            case 21 -> 32;
            case 22 -> 42;
            case 23 -> 48;
            case 24 -> 3;
            case 25 -> 58;
            case 26 -> 7;
            case 27 -> 39;
            case 28 -> 27;
            case 29 -> 13;
            case 30 -> 59;
            case 31 -> 56;
            case 32 -> 1;
            case 33 -> 34;
            case 34 -> 50;
            case 35 -> 49;
            case 36 -> 26;
            case 37 -> 24;
            case 38 -> 47;
            case 39 -> 14;
            case 40 -> 31;
            case 41 -> 17;
            case 42 -> 60;
            case 43 -> 51;
            case 44 -> 11;
            case 45 -> 18;
            case 46 -> 62;
            case 47 -> 19;
            case 48 -> 5;
            case 49 -> 57;
            case 50 -> 37;
            case 51 -> 10;
            case 52 -> 36;
            case 53 -> 54;
            case 54 -> 21;
            case 55 -> 15;
            case 56 -> 33;
            case 57 -> 63;
            case 58 -> 45;
            case 59 -> 38;
            case 60 -> 9;
            case 61 -> 55;
            case 62 -> 0;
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
        EventEntity.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_263() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0015>?e\u000e\u000b\t$=9\u0014\u001f\u0019'v(\u0013\f\u001fb+.\b\n\u0013\"?e/\u001b\u000e81%\u001b";
        objectArray[1] = Boolean.TYPE;
        EventEntity.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "#K\u001eRh4?Q\u001c\u000er /RW\u001fv()W\rRs,<UW\u0019l$\"M\nR} !\\W\u03ab";
        objectArray[3] = "\u001a\u0010";
        objectArray[4] = "5_";
        objectArray[5] = Void.TYPE;
        EventEntity.listOfString[5] = "java/lang/Void";
        objectArray[6] = "\u0016}F\\l%\u0016}Q\u0000`*\f6Q\u001e`?\u000bG\u0003G0";
        objectArray[7] = Double.TYPE;
        EventEntity.listOfString[7] = "java/lang/Double";
        objectArray[8] = " s\u001f[X\u0016 s\b\u0007T\u0019:8\b\u0019T\f=IZG\fH";
        objectArray[9] = "\n@]r^(\u0001OL=?&\nDHg";
        objectArray[10] = "vsq\nAfw~)p\u052b\u00017)w\u0016\u0012g#3jp";
        objectArray[11] = "9j_[T!iuEE+\u012a\u00000]NSr`mC\u0011@";
        objectArray[12] = "{Q\u001027^+N\n,H\nB\n\u0002\u007f$\u001f=\fT?rc~]U/4\u001cx\u000b\u0015yH";
        objectArray[13] = "D;Q)z\u0007\u0014$K7\u0005\u0129}`X`<\u0000\u00007Cge";
        objectArray[14] = "e\u0014\n*Pv5\u000b\u00104/\u021e\\I\u0003)J2:H\u0017#TK";
        objectArray[15] = "5k?\u0015t6et%\u000b\u000b\u0105\f06\\21qg-[k";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "D\n\bZqe\u0014\u0015\u0012D\u000e\b}W\u0001Yk!\u001bV\u0015SuXF\rOV\u007f)\u0016P\u0000@\u000e";
    }

    private static Class calcClass_253(long l, long l2) {
        Class<?> clazz = null;
        int n = EventEntity.calcInt_284(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventEntity.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_759(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_760(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_761(long l, long l2) {
        int n = EventEntity.calcInt_284(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventEntity.calcClass_253(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventEntity.calcClass_253(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventEntity.calcField_759(clazz3, string2, clazz2)) != null) {
                    EventEntity.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventEntity.calcField_760(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventEntity.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventEntity.calcClass_253(660070885969262L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_759(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_760(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_761(long l, long l2) {
        int n = EventEntity.calcInt_284(l, l2);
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
                clazz3 = EventEntity.calcClass_253(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventEntity.calcClass_253(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventEntity.calcMethod_759(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventEntity.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventEntity.calcClass_253(660070885969262L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventEntity.calcMethod_760(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventEntity.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventEntity.calcClass_253(660070885969262L, 0L);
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

    private static MethodHandle calcMethodHandle_253(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00c9' || c == 'p' || c == 'm') {
                field = EventEntity.calcField_761(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventEntity.calcMethod_761(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_308(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventEntity.calcMethodHandle_253(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_324(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventEntity.class, "calcObject_308", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

