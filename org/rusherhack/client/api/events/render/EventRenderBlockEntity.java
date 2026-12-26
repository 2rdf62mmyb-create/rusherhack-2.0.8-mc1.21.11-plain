/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.entity.BlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventRenderBlockEntity
extends EventCancellable {
    private final boolean boolValue;
    private final float floatValue;
    private SubmitNodeCollector SubmitNodeCollector;
    private final int intValue;
    private final BlockEntityRenderState BlockEntityRenderState;
    private final PoseStack PoseStack;
    private final BlockEntity BlockEntity;
    private static final long longValue = VectorUtil.calcUtil3_2(8807861200564414705L, 8238400764244684173L, MethodHandles.lookup().lookupClass()).calcLong_10(281203437748771L);
    private static final Object[] listOfObject = new Object[28];
    private static final String[] listOfString = new String[28];

    public int getPackedLight() {
        long l = longValue ^ 0x2935B5EA1818L;
        return this.intValue;
    }

    public boolean isWorldRender() {
        long l = longValue ^ 0x5BE8A4DEF40L;
        return this.boolValue;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public void setNodeCollector(SubmitNodeCollector object) {
        long l = longValue ^ 0x1EB7A473E4B7L;
        EventRenderBlockEntity eventRenderBlockEntity = eventRenderBlockEntity2;
        EventRenderBlockEntity eventRenderBlockEntity2 = object;
        object = eventRenderBlockEntity;
        object.SubmitNodeCollector = eventRenderBlockEntity2;
    }

    public BlockEntityRenderState getRenderState() {
        long l = longValue ^ 0x4D6EEA8289E7L;
        return this.BlockEntityRenderState;
    }

    public BlockEntity getBlockEntity() {
        long l = longValue ^ 0x7CF56B1BADC5L;
        EventRenderBlockEntity eventRenderBlockEntity = this;
        return eventRenderBlockEntity.BlockEntity;
    }

    public SubmitNodeCollector getNodeCollector() {
        long l = longValue ^ 0x4C74A0C2383BL;
        return this.SubmitNodeCollector;
    }

    @Override
    public Stage getPreferredStage() {
        long l = longValue ^ 0x77C780558D60L;
        return Stage.PRE;
    }

    public PoseStack getPoseStack() {
        long l = longValue ^ 0x437F501CF6E5L;
        return this.PoseStack;
    }

    public float getPartialTicks() {
        long l = longValue ^ 0x4950BC0C06C7L;
        return this.floatValue;
    }

    public EventRenderBlockEntity(BlockEntity class_25862, BlockEntityRenderState class_119542, float f, PoseStack class_45872, SubmitNodeCollector class_116592, int n, boolean bl) {
        block0: {
            long l = longValue ^ 0x5B064EA8041CL;
            boolean bl2 = bl;
            EventRenderBlockEntity eventRenderBlockEntity = this;
            int[] nArray = EventRender.getIntArray_3();
            EventRenderBlockEntity eventRenderBlockEntity2 = eventRenderBlockEntity;
            EventRenderBlockEntity eventRenderBlockEntity3 = eventRenderBlockEntity;
            EventRenderBlockEntity eventRenderBlockEntity4 = eventRenderBlockEntity;
            eventRenderBlockEntity.BlockEntity = class_25862;
            eventRenderBlockEntity4.BlockEntityRenderState = class_119542;
            eventRenderBlockEntity4.floatValue = f;
            eventRenderBlockEntity3.PoseStack = class_45872;
            eventRenderBlockEntity3.SubmitNodeCollector = class_116592;
            eventRenderBlockEntity2.intValue = n;
            eventRenderBlockEntity2.boolValue = bl2;
            int[] nArray2 = nArray;
            if (!Setting.isEnabled_2549()) break block0;
            EventRender.setIntArray_3(new int[2]);
        }
    }

    static {
        EventRenderBlockEntity.doVoid_48();
    }

    private static IdentifierException calcclass_151_19(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_48(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 37;
            case 2 -> 2;
            case 3 -> 11;
            case 4 -> 21;
            case 5 -> 5;
            case 6 -> 9;
            case 7 -> 44;
            case 8 -> 4;
            case 9 -> 28;
            case 10 -> 48;
            case 11 -> 59;
            case 12 -> 57;
            case 13 -> 35;
            case 14 -> 6;
            case 15 -> 18;
            case 16 -> 62;
            case 17 -> 36;
            case 18 -> 63;
            case 19 -> 22;
            case 20 -> 54;
            case 21 -> 38;
            case 22 -> 43;
            case 23 -> 29;
            case 24 -> 60;
            case 25 -> 15;
            case 26 -> 26;
            case 27 -> 61;
            case 28 -> 34;
            case 29 -> 24;
            case 30 -> 8;
            case 31 -> 10;
            case 32 -> 27;
            case 33 -> 39;
            case 34 -> 19;
            case 35 -> 13;
            case 36 -> 20;
            case 37 -> 1;
            case 38 -> 32;
            case 39 -> 12;
            case 40 -> 51;
            case 41 -> 33;
            case 42 -> 25;
            case 43 -> 7;
            case 44 -> 47;
            case 45 -> 0;
            case 46 -> 49;
            case 47 -> 53;
            case 48 -> 46;
            case 49 -> 55;
            case 50 -> 14;
            case 51 -> 3;
            case 52 -> 52;
            case 53 -> 41;
            case 54 -> 40;
            case 55 -> 23;
            case 56 -> 50;
            case 57 -> 58;
            case 58 -> 56;
            case 59 -> 17;
            case 60 -> 42;
            case 61 -> 45;
            case 62 -> 31;
            default -> 30;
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
        EventRenderBlockEntity.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_48() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "%\u000bVj/\b9\u0011T65\u001c)\u0012\u001f'2\u000f/WT28\u0013>WB0<\u001a/Wb0<\u001a/";
        objectArray[1] = "\u0007.$ [@\u001b4&|AT\u000b7mmE\\\r27 HE\u0001r&xL[\u001c/m|L[\f91 lC\r27\\L[\f91LEZ\u000b7\u0006`]\\\u001c%";
        objectArray[2] = Boolean.TYPE;
        EventRenderBlockEntity.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = "l4b{MXp.`'WL`-+6P_fhv0KYj(b{lHw2l;X";
        objectArray[4] = "\u00184!\u0017~\u0007\u0004.#Kd\u0013\u0014-hZ`\u001b\u0012(2\u0017m\u0002\u001eh#Oi\u001c\u00035hKi\u001c\u0013#4\u0017I\u0004\u0012(2ki\u001c\u0013#4";
        objectArray[5] = "51";
        objectArray[6] = Void.TYPE;
        EventRenderBlockEntity.listOfString[6] = "java/lang/Void";
        objectArray[7] = "\u0015-[n]9\u0015-L2Q6\u000ffL,Q#\b\u0017\u001eq\u0006eB";
        objectArray[8] = "^a";
        objectArray[9] = "2@\b@aK2@\u001f\u001cmD(\u000b\u001f\u0002mQ/zM[=";
        objectArray[10] = "fBB\u0001\u0003\u0016fBU]\u000f\u0019|\tUC\u000f\f{x\u0004\u001aVI";
        objectArray[11] = Integer.TYPE;
        EventRenderBlockEntity.listOfString[11] = "java/lang/Integer";
        objectArray[12] = Float.TYPE;
        EventRenderBlockEntity.listOfString[12] = "java/lang/Float";
        objectArray[13] = "B\u001f\"\u001a\u0016YB\u001f5F\u001aVXT5X\u001aC_%b\u0001C\u0007";
        objectArray[14] = "dk\u0014x<\rdk\u0003$0\u0002~ \u0003:0\u0017yQQghQ>";
        objectArray[15] = "=#\u0012Qdk6,\u0003\u001e\u0005e='\u0007D";
        objectArray[16] = "\b\u0005\u0003{+\u0011V\u001f^0F\u05772Z\u0002w;HL\u0018\u001c{\u007fv";
        objectArray[17] = "#cmB\u0016\u001cp.z\u0011p\u0089\u001aep\u000e\rCd'n\u0002I";
        objectArray[18] = "TG{\u0001W\n\u0007\nlR1\u0002mFmA_\u0012Q\u001fdBJkS\u0015q^HW\n\u001crK1";
        objectArray[19] = "}Mg \u0010M.\u0000psv\u0470D\u001b&\u007f\u0014U<\u0011nr\u0010";
        objectArray[20] = "eNHD?Y6\u0003_\u0017Y\u00dc\\@\t\u000e)V$\u0014\u000bD6";
        objectArray[21] = "\u00064\u001b&P\u0005\u0019i\t\u00162b+\u000e\u0005,\u0014\b\\3\u001aq\u0006";
        objectArray[22] = "wD-\u00033h$\t:PU\u0144ND2Q0e6E7Nm";
        objectArray[23] = "%^<\u0018ad}B!\u0013Y\u042b\u001f\u0019=\u0015$9n^,G6\\#B$J`-eH9\u0012Y";
        objectArray[24] = "`9H\u001c\u001613t_Op\u0233Y6ZA\u001e*!:R_\u0002";
        objectArray[25] = "\u0016X5\u0006\f\u0002E\u0015\"Uj\u0404/W1O\u0015\u0003U_5^\u0000";
        objectArray[26] = "6\u001fP\t>peRGZX\u017e\u000f\u001d\u0011E<-oC\u0015\u0004i";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "J`YDs\u0015\u0012|DOK\u045bp'XI6H\u0001`I\u001b$-";
    }

    private static Class calcClass_48(long l, long l2) {
        Class<?> clazz = null;
        int n = EventRenderBlockEntity.calcInt_48(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventRenderBlockEntity.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_144(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_145(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_146(long l, long l2) {
        int n = EventRenderBlockEntity.calcInt_48(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderBlockEntity.calcClass_48(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderBlockEntity.calcClass_48(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderBlockEntity.calcField_144(clazz3, string2, clazz2)) != null) {
                    EventRenderBlockEntity.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderBlockEntity.calcField_145(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderBlockEntity.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderBlockEntity.calcClass_48(1077550146550192L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_144(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_145(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_146(long l, long l2) {
        int n = EventRenderBlockEntity.calcInt_48(l, l2);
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
                clazz3 = EventRenderBlockEntity.calcClass_48(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderBlockEntity.calcClass_48(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderBlockEntity.calcMethod_144(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderBlockEntity.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderBlockEntity.calcClass_48(1077550146550192L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderBlockEntity.calcMethod_145(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderBlockEntity.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderBlockEntity.calcClass_48(1077550146550192L, 0L);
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

    private static MethodHandle calcMethodHandle_48(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == 't' || c == '\u00e3' || c == '\u00c3') {
                field = EventRenderBlockEntity.calcField_146(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventRenderBlockEntity.calcMethod_146(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_53(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderBlockEntity.calcMethodHandle_48(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_53(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderBlockEntity.class, "calcObject_53", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

