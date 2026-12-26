/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.InteractionHand;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundUseItemOnPacket;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.impl.BlockHitResultUtil;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class ServerboundUseItemOnPacketUtil
implements EventListener {
    public final /* synthetic */ BlockHitResultUtil blockHitResultUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(2550413062123173272L, 7403384954248189375L, MethodHandles.lookup().lookupClass()).calcLong_10(189455992317705L);
    private static final Object[] listOfObject = new Object[31];
    private static final String[] listOfString = new String[31];

    @Override
    public boolean isListening() {
        long l = longValue ^ 0x317DA32F779FL;
        return this.blockHitResultUtil.boolValue;
    }

    @Subscribe(stage=Stage.POST, priority=9999, ignoreCancelled=true)
    private void setEventPacketSend(EventPacket$Send object) {
        long l = longValue ^ 0x1BE5FEAD3A50L;
        String[] stringArray = FastBreak.getStringArray_12();
        ServerboundUseItemOnPacketUtil serverboundUseItemOnPacketUtil = object2;
        Object object2 = object;
        object = serverboundUseItemOnPacketUtil;
        if (stringArray != null) {
            if (!(((EventPacket)object2).getPacket() instanceof ServerboundUseItemOnPacket)) {
                return;
            }
            PingSpoof.setclass_2596_2(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            ((ServerboundUseItemOnPacketUtil)object).blockHitResultUtil.boolValue = 5 >> 3;
        }
    }

    private ServerboundUseItemOnPacketUtil(BlockHitResultUtil eventListener) {
        ServerboundUseItemOnPacketUtil serverboundUseItemOnPacketUtil = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = serverboundUseItemOnPacketUtil;
        ((ServerboundUseItemOnPacketUtil)eventListener).blockHitResultUtil = eventListener2;
    }

    @Subscribe(stage=Stage.PRE, priority=-9999, ignoreCancelled=true)
    private void setEventPacketSend_2(EventPacket$Send eventPacket$Send) {
        long l = longValue ^ 0x11F4DE4238EFL;
        String[] stringArray = FastBreak.getStringArray_12();
        InteractionHand class_12682 = class_12685;
        InteractionHand class_12683 = class_12685 = eventPacket$Send.getPacket();
        if (stringArray != null) {
            if (class_12683 instanceof ServerboundUseItemOnPacket) {
                class_12683 = class_12685;
            } else {
                return;
            }
        }
        eventPacket$Send = (ServerboundUseItemOnPacket)class_12683;
        PingSpoof.setclass_2596_2(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
        InteractionHand class_12684 = eventPacket$Send.method_12546();
        if (stringArray != null) {
            class_12684 = class_12684.equals(InteractionHand.MAIN_HAND) ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        }
        InteractionHand class_12685 = class_12684;
        ((IMixinServerboundUseItemOnPacket)((Object)eventPacket$Send)).setHand(class_12685);
    }

    static {
        ServerboundUseItemOnPacketUtil.doVoid_758();
    }

    private static IdentifierException calcclass_151_359(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_918(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 56;
            case 2 -> 24;
            case 3 -> 30;
            case 4 -> 58;
            case 5 -> 45;
            case 6 -> 12;
            case 7 -> 15;
            case 8 -> 38;
            case 9 -> 13;
            case 10 -> 40;
            case 11 -> 32;
            case 12 -> 0;
            case 13 -> 20;
            case 14 -> 9;
            case 15 -> 59;
            case 16 -> 36;
            case 17 -> 3;
            case 18 -> 27;
            case 19 -> 35;
            case 20 -> 6;
            case 21 -> 22;
            case 22 -> 17;
            case 23 -> 33;
            case 24 -> 10;
            case 25 -> 18;
            case 26 -> 54;
            case 27 -> 52;
            case 28 -> 4;
            case 29 -> 7;
            case 30 -> 51;
            case 31 -> 42;
            case 32 -> 14;
            case 33 -> 31;
            case 34 -> 11;
            case 35 -> 34;
            case 36 -> 43;
            case 37 -> 19;
            case 38 -> 62;
            case 39 -> 16;
            case 40 -> 41;
            case 41 -> 28;
            case 42 -> 5;
            case 43 -> 29;
            case 44 -> 63;
            case 45 -> 50;
            case 46 -> 23;
            case 47 -> 49;
            case 48 -> 21;
            case 49 -> 1;
            case 50 -> 25;
            case 51 -> 48;
            case 52 -> 57;
            case 53 -> 39;
            case 54 -> 8;
            case 55 -> 55;
            case 56 -> 26;
            case 57 -> 60;
            case 58 -> 53;
            case 59 -> 61;
            case 60 -> 37;
            case 61 -> 47;
            case 62 -> 46;
            default -> 2;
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
        ServerboundUseItemOnPacketUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_758() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\b3PO\u001bc\u0014)R\u0013\u0001w\u0004*\u0019\u0002\u0005\u007f\u0002/CO\u0000{\u0017-\u0019\u01f1";
        objectArray[1] = "1D\u0013`w6Dd\u0018ofy9|\u000bho0Q";
        objectArray[2] = "Z_Bjv\u0002Z_U6z\r@\u0014U(z\u0018Ge\u0004w.[";
        objectArray[3] = "w<\u0015\u0000j\"w<\u0002\\f-mw\u0002Bf8j\u0006S\u00163}=:\rOt8FkY\u001a0";
        objectArray[4] = "SpwCfOSp`\u001fj@I;`\u0001jUNJ1^8\u001e";
        objectArray[5] = "\"xH\u0007?'>bJ[%3.a\u0001J!;(d[\u0007,\"$$J_(<9y\u0001G(&:e]Bc\u0017;oA]\u001d3.aJ]";
        objectArray[6] = "o VXxZo A\u0004tUukA\u001at@r\u001a\u0010C,\u0005";
        objectArray[7] = "dtT-c\bxnVqy\u001chm\u001d`}\u0014nhG-x\u0010{j\u001d\u024b";
        objectArray[8] = Boolean.TYPE;
        ServerboundUseItemOnPacketUtil.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "|p\u00039qy`j\u0001ekmpiJtoevl\u00109jacnJ\u03ff";
        objectArray[10] = Void.TYPE;
        ServerboundUseItemOnPacketUtil.listOfString[10] = "java/lang/Void";
        objectArray[11] = "3G\u00103;i/]\u0012o!}?^Y~%u9[\u00033 q,YY\u0397";
        objectArray[12] = "I\u001ak\u0003\u000b\u0010I\u001a|_\u0007\u001fSQ|A\u0007\nT .\u0018W";
        objectArray[13] = "WN8\u0005\u0007>WN/Y\u000b1M\u0005/G\u000b$Jt}\u0019\\o";
        objectArray[14] = "#\u0018u9I*?\u0002weS>/\u0001<tW6)\u0004f9Z/%DstX:?\u0019}eHq<\u000bq|^+b#_~C6\"9weM:>\b}bU;\u0019\u0019w^O:!%|GZ<'\u000ff";
        objectArray[15] = "A(Z\u001fQbA(MC]m[cM]]x\\\u0012\u001c\t\u0004>";
        objectArray[16] = ".EPB\n\u0011%JA\rk\u001f.AEW";
        objectArray[17] = "O`5r\u0015\u001e@ys\u0016\u02ceo\u0010&wh\u0011^\u0018#;vv";
        objectArray[18] = "\u0005JY<.iP\b]9K`U\u0019\u00074\u001c3\u0004M[Xz0\u000e\u0010\u0006?/r\n\u0015";
        objectArray[19] = ";\u0012a\u0011Shm\u0011k\u0004!<`Ed\u0013vk8\u0010;D!h;In\r\u001b>8C{";
        objectArray[20] = "h^\\X\u0007\u0019<\u0013C_u\bl\u001fgI\u0013\u001f\u0001R\u0019\u001a\u0011\u0016f\u0007[\u001e\u0014s?\u0012YLDIy\u001e\u001b\\u";
        objectArray[21] = "\u0010P\u0014^Fj@\u001cH_z7\u0014^\u0017E\u0016\u0005@\u0018J\u001eDRH\u001cMF\u001f5\u001d^ICz";
        objectArray[22] = "oK9^z\u0005>D/LA[4F\"^\u0016\fo\u001ax\u0003A\u000f5T*\tq^:B8";
        objectArray[23] = "1\becDR5Ti`&]k\bnbq\n2T:6&\bg\nglG\f;\u0006d";
        objectArray[24] = "z(\u0004B}\u000435X\u001fC\u0014,5gH(\u0018,5?\u001d-\u0000~yS\u001d?KxI";
        objectArray[25] = "Izd!!A\u0013~c&\u001d\u0481tz0'\u007fV\f>11r";
        objectArray[26] = "6*Ri\u0012\u001cchVlw\u0015fy\fa F7,X\rFE=p\rj\u0013\u00079u";
        objectArray[27] = "ii\n+,\f)=_r\u0014\u04c9W<\u000e2+\u0003;<\u001cy-3iq\u001e%%\t/}\\5\u0014";
        objectArray[28] = "DC\u0019W\r-\u001aZ\b\u000ed\u0562{\u0018]]\u0018c\nBYZ\u001f";
        objectArray[29] = "4\u001f`.kTj\u0006qw\u0002O\u000bIq%<Wj\u001bw'~&;\u0012qpsGi\u0014s2\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "w]9Y9E\"\u001f=\\\\O?\u001ejY'\",_lMgE/\u0011}A\\\u001cx\u0019a[$Xy\u000fl=";
    }

    private static Class calcClass_672(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundUseItemOnPacketUtil.calcInt_918(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundUseItemOnPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2016(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2017(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2018(long l, long l2) {
        int n = ServerboundUseItemOnPacketUtil.calcInt_918(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundUseItemOnPacketUtil.calcClass_672(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundUseItemOnPacketUtil.calcClass_672(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundUseItemOnPacketUtil.calcField_2016(clazz3, string2, clazz2)) != null) {
                    ServerboundUseItemOnPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundUseItemOnPacketUtil.calcField_2017(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundUseItemOnPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundUseItemOnPacketUtil.calcClass_672(1129769845647401L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2016(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2017(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2018(long l, long l2) {
        int n = ServerboundUseItemOnPacketUtil.calcInt_918(l, l2);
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
                clazz3 = ServerboundUseItemOnPacketUtil.calcClass_672(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundUseItemOnPacketUtil.calcClass_672(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundUseItemOnPacketUtil.calcMethod_2016(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundUseItemOnPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundUseItemOnPacketUtil.calcClass_672(1129769845647401L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundUseItemOnPacketUtil.calcMethod_2017(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundUseItemOnPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundUseItemOnPacketUtil.calcClass_672(1129769845647401L, 0L);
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

    private static MethodHandle calcMethodHandle_672(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 'U' || c == 'e' || c == '\u00ed') {
                field = ServerboundUseItemOnPacketUtil.calcField_2018(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundUseItemOnPacketUtil.calcMethod_2018(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_921(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundUseItemOnPacketUtil.calcMethodHandle_672(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1043(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundUseItemOnPacketUtil.class, "calcObject_921", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

