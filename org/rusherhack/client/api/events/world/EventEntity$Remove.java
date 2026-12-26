/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.world;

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
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventEntity$Remove
extends EventEntity {
    private final Entity.class_5529 class_1297class_5529;
    private static final long longValue = VectorUtil.calcUtil3_2(-6442505057570201083L, 2140435960489073022L, MethodHandles.lookup().lookupClass()).calcLong_10(147714352266154L);
    private static final Object[] listOfObject = new Object[17];
    private static final String[] listOfString = new String[17];

    public Entity.class_5529 getReason() {
        long l = longValue ^ 0x65847A81BF7EL;
        return this.class_1297class_5529;
    }

    public EventEntity$Remove(Entity class_12972, Entity.class_5529 object) {
        block0: {
            long l = longValue ^ 0x6945420F8E9FL;
            EventEntity$Remove eventEntity$Remove = eventEntity$Remove2;
            EventEntity$Remove eventEntity$Remove2 = object;
            object = eventEntity$Remove;
            int[] nArray = EventEntity.getIntArray_5();
            super(class_12972);
            object.class_1297class_5529 = eventEntity$Remove2;
            int[] nArray2 = nArray;
            if (Setting.isEnabled_2550()) break block0;
            EventEntity.setIntArray_5(new int[5]);
        }
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x7858EE5018FFL;
        return Stage.PRE;
    }

    static {
        EventEntity$Remove.doVoid_61();
    }

    private static IdentifierException calcclass_151_22(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_61(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 13;
            case 2 -> 48;
            case 3 -> 5;
            case 4 -> 42;
            case 5 -> 34;
            case 6 -> 55;
            case 7 -> 27;
            case 8 -> 38;
            case 9 -> 51;
            case 10 -> 33;
            case 11 -> 41;
            case 12 -> 26;
            case 13 -> 15;
            case 14 -> 19;
            case 15 -> 23;
            case 16 -> 32;
            case 17 -> 11;
            case 18 -> 10;
            case 19 -> 52;
            case 20 -> 28;
            case 21 -> 9;
            case 22 -> 59;
            case 23 -> 53;
            case 24 -> 30;
            case 25 -> 37;
            case 26 -> 21;
            case 27 -> 46;
            case 28 -> 47;
            case 29 -> 7;
            case 30 -> 24;
            case 31 -> 39;
            case 32 -> 58;
            case 33 -> 0;
            case 34 -> 12;
            case 35 -> 20;
            case 36 -> 22;
            case 37 -> 25;
            case 38 -> 57;
            case 39 -> 63;
            case 40 -> 43;
            case 41 -> 61;
            case 42 -> 6;
            case 43 -> 18;
            case 44 -> 36;
            case 45 -> 3;
            case 46 -> 14;
            case 47 -> 50;
            case 48 -> 44;
            case 49 -> 29;
            case 50 -> 31;
            case 51 -> 1;
            case 52 -> 62;
            case 53 -> 2;
            case 54 -> 54;
            case 55 -> 4;
            case 56 -> 8;
            case 57 -> 16;
            case 58 -> 17;
            case 59 -> 35;
            case 60 -> 45;
            case 61 -> 60;
            case 62 -> 56;
            default -> 49;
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
        EventEntity$Remove.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_61() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "4p@<?H(jB`%\\8i\tq\"O>,Bd(S/,Tf,Z>,tf,Z>";
        objectArray[1] = "A?\u000f\u001buz]%\rGonM&FVkfK#\u001c\u001bf\u007fGc\rCbaZ>FBh}B)Fpqj@9-[sfZ4LgbbA;\r";
        objectArray[2] = "(%Hn\u0014v(%_2\u0018y2n_,\u0018l5\u001f\rr@(b#P!\nl\u0019u\tr@";
        objectArray[3] = "C+eD~9_1g\u0018d-O2,\t`%I7vDm<Ewg\u001ci\"X*,\u001dc>@=,/z)B-G\u0004x%X ";
        objectArray[4] = "\u0003\u0015";
        objectArray[5] = Void.TYPE;
        EventEntity$Remove.listOfString[5] = "java/lang/Void";
        objectArray[6] = "qeKZ:Zm\u007fI\u0006 N}|\u0002\u0017']{9_\u0011<[wyKZ\u001bJjcE\u001a/";
        objectArray[7] = Boolean.TYPE;
        EventEntity$Remove.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "d\u001b9\bADd\u001b.TMK~P.JM^y!|\u0013\u001d";
        objectArray[9] = "!\u001c";
        objectArray[10] = "\u000eP`>8-\u0005_qqY#\u000eTu+";
        objectArray[11] = "b(\u0017.T\u001b3q\u000b ,\u01abXs\u001d*^Y#'\r+B%c)\u0015)ST)*\u0016?,";
        objectArray[12] = "KD\fs!8\u0016\u0018\n(\u00105rC\u0001yt L\u0000\u0015|-\\O\u0018\u000bqlb\f\f\u000e(\u0010";
        objectArray[13] = "$\u0018j\u0000\u0014?uAv\u000el\u041f\u001eC`\u0004\u001e}e\u0017p\u0005\u0002\u0001";
        objectArray[14] = "#NM:\u0006HiHE@?r_$\u001e*\u0005RsDT,\r";
        objectArray[15] = "@\u000b93ov\u0007V9g\f\u03dc|\b/ow;\u001a\r,s1\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "c\u001dV\t\u0017_>APR&\u02bfZ\u001eG\u001e]C:MF\u0015I";
    }

    private static Class calcClass_61(long l, long l2) {
        Class<?> clazz = null;
        int n = EventEntity$Remove.calcInt_61(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventEntity$Remove.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_183(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_184(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_185(long l, long l2) {
        int n = EventEntity$Remove.calcInt_61(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventEntity$Remove.calcClass_61(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventEntity$Remove.calcClass_61(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventEntity$Remove.calcField_183(clazz3, string2, clazz2)) != null) {
                    EventEntity$Remove.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventEntity$Remove.calcField_184(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventEntity$Remove.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventEntity$Remove.calcClass_61(704747124713595L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_183(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_184(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_185(long l, long l2) {
        int n = EventEntity$Remove.calcInt_61(l, l2);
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
                clazz3 = EventEntity$Remove.calcClass_61(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventEntity$Remove.calcClass_61(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventEntity$Remove.calcMethod_183(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventEntity$Remove.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventEntity$Remove.calcClass_61(704747124713595L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventEntity$Remove.calcMethod_184(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventEntity$Remove.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventEntity$Remove.calcClass_61(704747124713595L, 0L);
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

    private static MethodHandle calcMethodHandle_61(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == '\u00c5' || c == '\u00c2' || c == '\u00d3') {
                field = EventEntity$Remove.calcField_185(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventEntity$Remove.calcMethod_185(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_66(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventEntity$Remove.calcMethodHandle_61(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_66(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventEntity$Remove.class, "calcObject_66", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

