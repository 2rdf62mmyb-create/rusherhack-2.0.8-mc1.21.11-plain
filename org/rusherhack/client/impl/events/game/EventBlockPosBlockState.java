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
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventDirectionBlockPos;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventBlockPosBlockState
extends EventCancellable {
    private final BlockPos BlockPos;
    private final BlockState BlockState;
    private VoxelShape VoxelShape;
    private final CollisionContext CollisionContext;
    private static final long longValue = VectorUtil.calcUtil3_2(-4979883641970671265L, 8946490288940758005L, MethodHandles.lookup().lookupClass()).calcLong_10(140055191718085L);
    private static final Object[] listOfObject = new Object[20];
    private static final String[] listOfString = new String[20];

    public BlockPos getclass_2338() {
        long l = longValue ^ 0x1C6D0ECFD281L;
        return this.BlockPos;
    }

    public CollisionContext getclass_3726() {
        long l = longValue ^ 0x1AF99410E5AEL;
        return this.CollisionContext;
    }

    public EventBlockPosBlockState(BlockPos class_23382, BlockState class_26802, CollisionContext class_37262, VoxelShape object) {
        long l = longValue ^ 0x3CC3C83CB292L;
        EventBlockPosBlockState eventBlockPosBlockState = eventBlockPosBlockState2;
        EventBlockPosBlockState eventBlockPosBlockState2 = object;
        object = eventBlockPosBlockState;
        Setting[] settingArray = EventDirectionBlockPos.getSettingArray_13();
        Object object2 = object;
        Object object3 = object;
        object3.BlockPos = class_23382;
        object3.BlockState = class_26802;
        object2.CollisionContext = class_37262;
        object2.VoxelShape = eventBlockPosBlockState2;
        Setting[] settingArray2 = settingArray;
        if (settingArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public BlockState getclass_2680() {
        long l = longValue ^ 0x529FEA5B96FBL;
        EventBlockPosBlockState eventBlockPosBlockState = this;
        return eventBlockPosBlockState.BlockState;
    }

    public void setclass_265(VoxelShape object) {
        long l = longValue ^ 0x6013D8BDAC12L;
        EventBlockPosBlockState eventBlockPosBlockState = eventBlockPosBlockState2;
        EventBlockPosBlockState eventBlockPosBlockState2 = object;
        object = eventBlockPosBlockState;
        object.VoxelShape = eventBlockPosBlockState2;
    }

    public VoxelShape getclass_265() {
        long l = longValue ^ 0x5775E029F85L;
        return this.VoxelShape;
    }

    static {
        EventBlockPosBlockState.doVoid_262();
    }

    private static IdentifierException calcclass_151_133(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_283(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 62;
            case 2 -> 29;
            case 3 -> 12;
            case 4 -> 9;
            case 5 -> 15;
            case 6 -> 1;
            case 7 -> 3;
            case 8 -> 36;
            case 9 -> 57;
            case 10 -> 58;
            case 11 -> 45;
            case 12 -> 14;
            case 13 -> 4;
            case 14 -> 22;
            case 15 -> 8;
            case 16 -> 43;
            case 17 -> 50;
            case 18 -> 48;
            case 19 -> 35;
            case 20 -> 61;
            case 21 -> 28;
            case 22 -> 20;
            case 23 -> 2;
            case 24 -> 63;
            case 25 -> 56;
            case 26 -> 24;
            case 27 -> 49;
            case 28 -> 37;
            case 29 -> 6;
            case 30 -> 46;
            case 31 -> 18;
            case 32 -> 11;
            case 33 -> 39;
            case 34 -> 33;
            case 35 -> 13;
            case 36 -> 42;
            case 37 -> 59;
            case 38 -> 41;
            case 39 -> 44;
            case 40 -> 51;
            case 41 -> 25;
            case 42 -> 52;
            case 43 -> 30;
            case 44 -> 17;
            case 45 -> 23;
            case 46 -> 31;
            case 47 -> 10;
            case 48 -> 21;
            case 49 -> 0;
            case 50 -> 16;
            case 51 -> 7;
            case 52 -> 60;
            case 53 -> 55;
            case 54 -> 19;
            case 55 -> 32;
            case 56 -> 27;
            case 57 -> 26;
            case 58 -> 54;
            case 59 -> 40;
            case 60 -> 38;
            case 61 -> 5;
            case 62 -> 34;
            default -> 53;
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
        EventBlockPosBlockState.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_262() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "?j=\u0000DU#p?\\^A3stMZI5v.\u0000_M ttK@E>l)\u0000QA=}t\u0392";
        objectArray[1] = "BcvV0IBca\n<FX(a\u0014<S_Y0Ne\u0010";
        objectArray[2] = ">Kc\u0005\u0014I>KtY\u0018F$\u0000tG\u0018S#q%\u0018J\u0018";
        objectArray[3] = "?\\0g\u00050?\\';\t?%\u0017'%\t*\"fw~Zo";
        objectArray[4] = "\u007f\u0018\u0013Ln\u0018\u007f\u0018\u0004\u0010b\u0017eS\u0004\u000eb\u0002b\"UT6";
        objectArray[5] = "\fnb\u00168C\fnuJ4L\u0016%uT4Y\u0011T'\rd";
        objectArray[6] = "\u0014YJC5\u0013\bCH\u001f/\u0007\u0018@\u0003\u000e(\u0014\u001e\u0005^\b3\u0012\u0012EJC\u0014\u0003\u000f_D\u0003 ";
        objectArray[7] = Boolean.TYPE;
        EventBlockPosBlockState.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "<\u0010\u0000?v8 \n\u0002cl,0\tIrh$6\f\u0013?m #\u000eItr(=\u0016\u0014?c,>\u0007I\u00fd";
        objectArray[9] = "t}\t\u0012j+]D\u0015\bhwGP\u0005\u000b#f@C\u0003N~`[E\u000f\u000ej+|T\u0012\u0014dkH\n";
        objectArray[10] = Void.TYPE;
        EventBlockPosBlockState.listOfString[10] = "java/lang/Void";
        objectArray[11] = "7\u0007O!+y<\b^nJw7\u0003Z4";
        objectArray[12] = "X\u0017l\u000eG\u0011X\tc\u0011-\neKtFF\u0003_\u000fk\n\u0013h";
        objectArray[13] = "\n@\n\u0013SW\u001dFPl\u0173*V\u0001\rW^DUD\u0007\u000b";
        objectArray[14] = "\u000b,9dC\u0018\u001c*c\u001bGeVgfb^\u0007\u0017j`}.^\u001c-$kL\u001f\u0011+;\u001b";
        objectArray[15] = "@_\u007f^'\u0018WY%!\u0394e\u001c\u0004zE+\tFTuS";
        objectArray[16] = "#Sa4~#tSer\u0004\u01a9\u001f\u0012fa9r%Q;r;M!^'18wq\u0016a4\u0004";
        objectArray[17] = "aP3\u007f*}6P79P\u03c8]\u00114*m,gRi9o\u0013";
        objectArray[18] = "\u000b#\bL\u0006&\u001c%R3\u02c2[\u0011'\u0015K\u0014a\r \u0017";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "HL\u000eVC\u001b_JT)\u0280f\u0017\t\u0006R@\fS\u0015\u0011D";
    }

    private static Class calcClass_252(long l, long l2) {
        Class<?> clazz = null;
        int n = EventBlockPosBlockState.calcInt_283(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventBlockPosBlockState.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_756(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_757(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_758(long l, long l2) {
        int n = EventBlockPosBlockState.calcInt_283(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventBlockPosBlockState.calcClass_252(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventBlockPosBlockState.calcClass_252(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventBlockPosBlockState.calcField_756(clazz3, string2, clazz2)) != null) {
                    EventBlockPosBlockState.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventBlockPosBlockState.calcField_757(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventBlockPosBlockState.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventBlockPosBlockState.calcClass_252(786629320247973L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_756(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_757(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_758(long l, long l2) {
        int n = EventBlockPosBlockState.calcInt_283(l, l2);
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
                clazz3 = EventBlockPosBlockState.calcClass_252(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventBlockPosBlockState.calcClass_252(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventBlockPosBlockState.calcMethod_756(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventBlockPosBlockState.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventBlockPosBlockState.calcClass_252(786629320247973L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventBlockPosBlockState.calcMethod_757(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventBlockPosBlockState.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventBlockPosBlockState.calcClass_252(786629320247973L, 0L);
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

    private static MethodHandle calcMethodHandle_252(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e4' || c == '\u00cf' || c == '\u00ee' || c == '\u00d6') {
                field = EventBlockPosBlockState.calcField_758(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventBlockPosBlockState.calcMethod_758(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_307(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventBlockPosBlockState.calcMethodHandle_252(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_323(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventBlockPosBlockState.class, "calcObject_307", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

