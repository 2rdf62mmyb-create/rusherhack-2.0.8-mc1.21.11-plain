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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.client.impl.Mode28;
import org.rusherhack.client.impl.TimerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil17
extends TimerUtil {
    public final /* synthetic */ ExtraChest extraChest;
    private static final long longValue = VectorUtil.calcUtil3_2(-4320557885625325733L, -5166172262409268267L, MethodHandles.lookup().lookupClass()).calcLong_10(228795670467502L);
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void setClass_1703(AbstractContainerMenu object) {
        Object cipherUtil172;
        block3: {
            block2: {
                long l = longValue ^ 0x7BF228F02A91L;
                int n = VoidUtil8.getInt_79();
                CipherUtil17 cipherUtil17 = cipherUtil172;
                cipherUtil172 = object;
                object = cipherUtil17;
                if (n == 0) break block2;
                if (!ContainerUtils.isContainerFull((AbstractContainerMenu)cipherUtil172) && !InventoryUtils.isInventoryEmpty()) break block3;
                ((CipherUtil17)object).extraChest.mode28 = Mode28.OFF;
            }
            return;
        }
        boolean bl = 4 ^ 5;
        InventoryUtils.loopInventory((arg_0, arg_1) -> ((CipherUtil17)object).lambda$tick$0((AbstractContainerMenu)cipherUtil172, arg_0, arg_1), bl, (2 & 5) != 0, bl, (3 ^ 3) != 0);
    }

    private /* synthetic */ Boolean lambda$tick$0(AbstractContainerMenu object, Integer n, ItemStack class_17992) {
        Object cipherUtil172;
        long l = longValue ^ 0x7440E422AA3FL;
        int n2 = VoidUtil8.getInt_79();
        CipherUtil17 cipherUtil17 = cipherUtil172;
        cipherUtil172 = object;
        Object object2 = object = cipherUtil17;
        int n3 = ((TimerUtil)object2).timer.ticksPassed((Integer)((CipherUtil17)object2).extraChest.numberSetting.getValue());
        if (n2 != 0) {
            if (n3 == 0) {
                return 5 >> 2;
            }
            ItemStack class_17993 = class_17992;
            Object object3 = object;
            n3 = ((TimerUtil)object3).calcBool_28(class_17993);
        }
        if (n2 != 0) {
            if (n3 == 0) {
                return 3 >> 2;
            }
            ItemStack class_17994 = class_17992;
            Slot class_17352 = cipherUtil172.method_7611(5 >> 3);
            n3 = class_17352.method_7680(class_17994);
        }
        if (n2 != 0) {
            if (n3 == 0) {
                return 3 >> 2;
            }
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            ClickType class_17132 = ClickType.QUICK_MOVE;
            int n4 = 2 & 5;
            int n5 = n + ((AbstractContainerMenu)cipherUtil172).slots.size() - (int)longValue_1;
            int n6 = ((AbstractContainerMenu)cipherUtil172).containerId;
            MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
            class_6362.method_2906(n6, n5, n4, class_17132, (Player)class_7462);
            n3 = 5 >> 3;
            ((TimerUtil)object).timer.reset();
        }
        return n3 != 0;
    }

    public CipherUtil17(ExtraChest eventListener) {
        long l = longValue ^ 0x3AF71A08DE90L;
        CipherUtil17 cipherUtil17 = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = cipherUtil17;
        ((CipherUtil17)eventListener).extraChest = eventListener2;
        EventListener eventListener3 = eventListener2;
        EventListener eventListener4 = eventListener2;
        super((ExtraChest)eventListener2, Mode28.FILL, ((ExtraChest)eventListener3).enumSetting_1, ((ExtraChest)eventListener3).listSetting, ((ExtraChest)eventListener4).listSetting_4, ((ExtraChest)eventListener4).numberSetting);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[60];
        listOfString = new String[60];
        CipherUtil17.doVoid_597();
        long l = longValue ^ 0x2557EE3451FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2036050474686872998L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                CipherUtil17.listOfString[9] = "java/lang/Boolean";
                CipherUtil17.listOfString[10] = "java/lang/Integer";
                CipherUtil17.listOfString[25] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_274(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_706(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 13;
            case 2 -> 44;
            case 3 -> 45;
            case 4 -> 40;
            case 5 -> 11;
            case 6 -> 52;
            case 7 -> 24;
            case 8 -> 17;
            case 9 -> 47;
            case 10 -> 38;
            case 11 -> 10;
            case 12 -> 1;
            case 13 -> 54;
            case 14 -> 30;
            case 15 -> 48;
            case 16 -> 60;
            case 17 -> 57;
            case 18 -> 26;
            case 19 -> 4;
            case 20 -> 27;
            case 21 -> 56;
            case 22 -> 42;
            case 23 -> 6;
            case 24 -> 36;
            case 25 -> 23;
            case 26 -> 18;
            case 27 -> 32;
            case 28 -> 39;
            case 29 -> 9;
            case 30 -> 62;
            case 31 -> 20;
            case 32 -> 0;
            case 33 -> 31;
            case 34 -> 16;
            case 35 -> 28;
            case 36 -> 12;
            case 37 -> 51;
            case 38 -> 21;
            case 39 -> 25;
            case 40 -> 43;
            case 41 -> 19;
            case 42 -> 8;
            case 43 -> 58;
            case 44 -> 5;
            case 45 -> 14;
            case 46 -> 50;
            case 47 -> 33;
            case 48 -> 55;
            case 49 -> 61;
            case 50 -> 35;
            case 51 -> 37;
            case 52 -> 22;
            case 53 -> 29;
            case 54 -> 49;
            case 55 -> 15;
            case 56 -> 63;
            case 57 -> 2;
            case 58 -> 3;
            case 59 -> 34;
            case 60 -> 59;
            case 61 -> 46;
            case 62 -> 53;
            default -> 7;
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
        CipherUtil17.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_597() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g\n-\r2&{\u0010/Q(2k\u0013d@,:m\u0016>\r)>x\u0014d\u04a2";
        objectArray[1] = "FUf6bZZOdjxNJL/{\u007f]L\tr}d[@If6\\FZSR}d[@If";
        objectArray[2] = "(V\u001f\u0002\u0018p4L\u001d^\u0002d$OVO\u0005w\"\n\u000bI\u001eq.J\u001f\u0002$p*F\u001d^9`3P\u0011B\r";
        objectArray[3] = "cpj\u007f2\f\u007fjh#(\u0018oi#2,\u0010ily\u007f)\u0014|n#\u027d";
        objectArray[4] = "46O\n?T(,MV%@8/\u0006G\"S>j[A9U2*O\n\bO.){A9U2*O";
        objectArray[5] = "Z/j\u0014K3F5hHQ'V6#YU/P3y\u0014P+E1#\u01c7";
        objectArray[6] = "\u0005\f\u000f\u00184P\u0019\u0016\rD.D\t\u0015FU*L\u000f\u0010\u001c\u0018/H\u001a\u0012F\u00e7";
        objectArray[7] = "t\u0006Bsm\u0015h\u001c@/w\u0001x\u001f\u000b>p\u0012~ZP)v\fhZq4r\u0005i";
        objectArray[8] = "=U\u0018;LO=U\u000fg@@'\u001e\u000fy@U o]\"\u0018\u001f";
        objectArray[9] = Boolean.TYPE;
        CipherUtil17.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = Integer.TYPE;
        CipherUtil17.listOfString[10] = "java/lang/Integer";
        objectArray[11] = "&8M\u00163q&8ZJ?~<sZT?k;\u0002\b\ro";
        objectArray[12] = "cu3\t!0\u007fo1U;$olzD?,ii \t:(|kz\u035b";
        objectArray[13] = "q\\J\u000f\u0019\u0004q\\]S\u0015\u000bk\u0017]M\u0015\u001elf\u000f\u0016D^";
        objectArray[14] = "\u00180Eo\u0012\u0018\u00180R3\u001e\u0017\u0002{R-\u001e\u0002\u0005\n\u0002pO";
        objectArray[15] = "t[l\u0001(.t[{]$!n\u0010{C$4ia/\u001bs";
        objectArray[16] = "]\u001ecT\u0017zA\u0004a\b\rnQ\u0007*\u0019\n}WBw\u001f\u0011{[\u0002cT6jF\u0018m\u0014\u0002";
        objectArray[17] = "Wqd\u0013GY\\~u\\&WWuq\u0006";
        objectArray[18] = "*\r`#}S!\u0002ql\u0011P/\u0000s#=";
        objectArray[19] = "xc\u0013DN\u0006xc\u0004\u0018B\tb(\u0004\u0006B\u001ceYUY\u0014^";
        objectArray[20] = "\u001cor)YF\u001coeuUI\u0006$ekU\\\u0001U04\u0002";
        objectArray[21] = ")1^R_a\">O\u001d8c75OV\u0003";
        objectArray[22] = "`v\u0003JCc`v\u0014\u0016Olz=\u0014\bOy}LFS\u001d?";
        objectArray[23] = "#\u0003\u0014>;z#\u0003\u0003b7u9H\u0003|7`>9Q'g ";
        objectArray[24] = "7gl\u0012f57g{Nj:-,{Pj/*])\n>k";
        objectArray[25] = Void.TYPE;
        CipherUtil17.listOfString[25] = "java/lang/Void";
        objectArray[26] = "e\")l4Zy8+0.Ni;`!*Fo>:l'_c~\t.)Mk<=";
        objectArray[27] = "k<\u000e\u0013\u001c\u0001w&\fO\u0006\u0015g%G^\u0002\u001da \u001d\u0013\u000f\u0004m`\u001cI\u0007\u0018w`*R\u0000\u0000e'\u0007X\u001c!p'\u0005N";
        objectArray[28] = "l\u0007BD[ep\u001d@\u0018Aq`\u001e\u000b\tEyf\u001bQDH`j[P\u001e@|p[l\u0004_um\u0001J\u0018PEw\u001cI\u0019";
        objectArray[29] = "bX$Q-\u001c|P>\u001ee\u001cfZ&Yl\u0007&{;vv\u0007kM;_m";
        objectArray[30] = "k\u0010\u0013ot^6I\u0013=\u0016\u00c8W\u001d\u0013%t\u000e*QT9";
        objectArray[31] = "\u000fe('\u00102U\").r\u04523fggIgT8:n\u001c";
        objectArray[32] = "\u0015`tk\b\u0013O'ubj\u0463)cuwP\u0003\u00113wj\u001a}\u0017.;+\u001a\u0013Sd=}j";
        objectArray[33] = "\u007f^7oZE$P5i%G/\u0002oyr\u0016qQ0\u0015\u001b[?\u0011pqX\u0019.\u0001";
        objectArray[34] = ".T\u0018dy\u007fb\u0013\u0004\u0006\u0339\u0002$]\tkw}{\u0007T|";
        objectArray[35] = "E\u00010Y~v\u0012B;D\u001ew\u0015\u00152PI KBj<w|\u0011\u001c&\rli\u0015\u0013";
        objectArray[36] = "\u000bDA_TT\u0000SHN.W\fWr\\JE\f+G\n\u0015[\u001eJ\u0016\rECa";
        objectArray[37] = ")\u0011$\u001a%vvKy\r\u0014GRd\u0000w.8sMu\bqb.Z";
        objectArray[38] = "u&A4wP\"eJ)\u0017Q%2C=@\u0006{a\u001eQ{M4<Diu_?$";
        objectArray[39] = "\u0010\u001aJfDn\f\u0016Pt6+\u001d\u0003_\f\b\"\r\u000fIhK`\u001c\u001f2";
        objectArray[40] = "\u001a0\u000b\"A\u0016\u0010#D3*\u001b\u0011=$!N\u0007\u001aAD:[\u0004\f%\u0007xJ\u0014w";
        objectArray[41] = "+\u0004\u0002J`6<\f\r\u001c\u0001b(\u001e]\u0017mPz\\\rH\u0001:5\u0007\u0007\u000e9j7\u001aMp?w{[M\u001e{=}\r=";
        objectArray[42] = "rFnT\u00008,\u001bg\u0001;%\"\u0003:\u0013;?$\u00198\u0005[.!\u00141o";
        objectArray[43] = "\u001f\u0001(\u000f6\u001b\u001bPd\u0004\u000e\u0018\u001a\tn%h\u0002\u0010\bj\u0003t\r}\rt\r7\u0007@\u0013l\u000ft|C\u001e(]~\u0012\u0007T.\u000b\u000eB\rP/\u0014`\u0006GVyd0\fCWf\ntFE\u0001\u0016Z~BD\u001ex\u001e4D\u0012nv\u000fo\u0013\u0017\u000eg\nb\u001a}";
        objectArray[44] = "\u0006~?Bvk\u001cz:D\u0012{\u001cO$Zns\u0006b.F\\g\u0003`C\r#&\u001d{/V-$\u001b\u0004}L,#\u0017j9\u0006*ug";
        objectArray[45] = "\u0011T\u001c.!Z]\u0013\u0000L\u021a'\\RR2\u007f^B\u0012\u000b";
        objectArray[46] = "G}:\u001c\u000f!\u000b:&~\u054f\\N*3FV\"\u001980\u001d";
        objectArray[47] = "ST)\u001b\u001eH\r\t N%S\u000f\u0001s[}F\u0015\u0011}L%\u0011\u001c\u001bn[AR^\n~ \u001b_PS`N_\u0015V\u0005\u0010";
        objectArray[48] = "; \u001b&\u001a\u001bfy\u001btx\u001d\u0007\"]s@Mw}HvEt8cM%A\u0004gvH x";
        objectArray[49] = "$\u001a& =\u0011.Psc@\u04b0\u0014V:#>\u0006p\u0015x2.}";
        objectArray[50] = "C`I\f7'K\u007fX\u0000T;AfL\b\u0013+(<A[m5Fx\u000b];EC`I\f7'K\u007fX\u0000T";
        objectArray[51] = "(%;W\b\bs+9Qw\nxycA [&*>-\u001b\u000fa~u\u0013\u0007\u0003{l";
        objectArray[52] = "\u000ewG\n3\u0000UyE\fL\tR:\u001b\u0017 ;\u0000xBILRM7\u0005\u000b(\u0011\u000f&\u0015p\"\n\u0000|\u001aA5\u0002\u000f*{";
        objectArray[53] = "\u000eX\u0017K\u0017,\u0000J\u001cStq\u000fV\u0007O\u0018CX\u001b_\u0016t*\u0010[\u0019S\u0010iRJ\t(Jf\u0013T\u001cL\t$\u0002Dg\u0016\u0006e\u001cQ\u0003UDt\f*\bC\fz\u0019\u0013\u0004Y\u0018dbE\u0019N\b*\u001fWW\u0019\u0006\u0014\u0002A\u0006G\u001et\u0013D\u000bNt";
        objectArray[54] = "QXx\u0011HG]Bl\u000f3\u0010_^d\u0013dA\u0001\u0002<\u007f\\\u0015F]{FP\u000fRC";
        objectArray[55] = " #!D\u0013\u0003\u007fy|S\";T\\A\u0013\u0013\u001cw#>LIA`";
        objectArray[56] = "_\u0010\u0007d1\u001f\u0013W\u001b\u0006Jb\u0012\u0016Ixo\u001b\fV\u0010";
        objectArray[57] = "776{a|n/fp\u000b\"=^6rm\"61a1f?";
        objectArray[58] = ".\u0013h:5!*B$1\r'7=0/` 0\u001b, @#4\u0000'Q36rE&?w|t\u0013V";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "9\"\f[^\tue\u00109\u0196t2&FY\u0000Hj'GI";
    }

    private static Class calcClass_526(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil17.calcInt_706(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil17.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1578(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1579(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1580(long l, long l2) {
        int n = CipherUtil17.calcInt_706(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil17.calcClass_526(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil17.calcClass_526(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil17.calcField_1578(clazz3, string2, clazz2)) != null) {
                    CipherUtil17.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil17.calcField_1579(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil17.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil17.calcClass_526(1238747842756684L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1578(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1579(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1580(long l, long l2) {
        int n = CipherUtil17.calcInt_706(l, l2);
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
                clazz3 = CipherUtil17.calcClass_526(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil17.calcClass_526(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil17.calcMethod_1578(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil17.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil17.calcClass_526(1238747842756684L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil17.calcMethod_1579(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil17.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil17.calcClass_526(1238747842756684L, 0L);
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

    private static MethodHandle calcMethodHandle_526(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == 'g' || c == 'R' || c == '\u00a3') {
                field = CipherUtil17.calcField_1580(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil17.calcMethod_1580(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_700(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil17.calcMethodHandle_526(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_788(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil17.class, "calcObject_700", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

