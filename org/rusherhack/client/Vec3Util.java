/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Vec3Util
implements Globals {
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static float calcFloat(Vec3 VanillaChestLoot) {
        long l = longValue ^ 0x3A8812824871L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return Vec3Util.calcFloat_1(((Entity)class_7462).method_73189(), VanillaChestLoot);
    }

    public static float calcFloat_1(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock) {
        float f;
        block0: {
            long l = longValue ^ 0x68DCB411F18BL;
            Vec3 VanillaEntityLoot = VanillaChestLoot;
            VanillaChestLoot = PlayerWallHeadBlock;
            PlayerWallHeadBlock = VanillaEntityLoot;
            Vec3 PlayerHeadBlock = VanillaChestLoot;
            float f2 = (float)(PlayerHeadBlock.x - PlayerWallHeadBlock.x);
            float f3 = (float)(PlayerHeadBlock.y - PlayerWallHeadBlock.y);
            float f4 = (float)(PlayerHeadBlock.z - PlayerWallHeadBlock.z);
            int n = Vec3Util.getInt();
            float f5 = f2;
            float f6 = f3;
            float f7 = f4;
            f = Mth.method_15355((float)(f5 * f5 + f6 * f6 + f7 * f7));
            if (Setting.isEnabled_2550()) break block0;
            Vec3Util.setInt(++n);
        }
        return f;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static float calcFloat_2(Vec3 var0, boolean var1_1) {
        block6: {
            block5: {
                var2_3 = Vec3Util.longValue ^ 43244139414899L;
                var5_4 = var0 /* !! */ ;
                var0 /* !! */  = JsonConfigurationUtil.jsonConfigurationUtil.getServerboundMovePlayerPacketManager();
                var4_5 = Vec3Util.getInt();
                v0 = var1_1;
                if (var4_5 == 0) break block5;
                if (!v0) ** GOTO lbl-1000
                v1 = var0 /* !! */ ;
                if (var4_5 == 0) ** GOTO lbl14
                v0 = v1.isEnabled_880();
            }
            if (v0) {
                v1 = var0 /* !! */ ;
lbl14:
                // 2 sources

                v2 = v1.floatValue_5;
            } else lbl-1000:
            // 2 sources

            {
                var7_6 = Globals.Minecraft;
                var10_7 = var7_6.player;
                v2 = ((Entity)var10_7).method_36454();
            }
            var6_8 = v2;
            v3 = var1_1;
            if (var4_5 == 0) break block6;
            if (!v3) ** GOTO lbl-1000
            v4 = var0 /* !! */ ;
            if (var4_5 == 0) ** GOTO lbl29
            v3 = v4.isEnabled_880();
        }
        if (v3) {
            v4 = var0 /* !! */ ;
lbl29:
            // 2 sources

            v5 = v4.floatValue_6;
        } else lbl-1000:
        // 2 sources

        {
            var13_9 = Globals.Minecraft;
            var16_10 = var13_9.player;
            v5 = ((Entity)var16_10).method_36455();
        }
        var1_2 = v5;
        v6 = RotationUtils.getRotations(var5_4);
        var0 /* !! */  = (Vec3)v6;
        v7 = MathUtils.hypot(Mth.method_15356((float)v6[3 & 4], (float)var6_8), var1_2 - var0 /* !! */ [2 ^ 3]);
        if (var4_5 == 0) {
            Setting.setBool_49(Setting.isEnabled_2549() == false);
        }
        return v7;
    }

    public static float calcFloat_3(Vec3i class_23822) {
        long l = longValue ^ 0x44813AE46FDCL;
        return Vec3Util.calcFloat_6(Vec3.method_24953((Vec3i)class_23822));
    }

    public static float calcFloat_4(float f, float f2, float f3, float f4) {
        float f5;
        block8: {
            float f6;
            block7: {
                float f7;
                long l = longValue ^ 0x360F0C7EE660L;
                f = f7 = f;
                int n = Vec3Util.getInt_1();
                f6 = f2 == f ? 0 : (f2 > f ? 1 : -1);
                if (n == 0) {
                    if (f6 > 0) {
                        f = f2;
                    }
                    f6 = f3 == f ? 0 : (f3 > f ? 1 : -1);
                }
                if (n != 0) break block7;
                if (f6 > 0) {
                    f = f3;
                }
                f5 = f4;
                if (n != 0) break block8;
                float f8 = f5 - f;
                f6 = f8 == 0.0f ? 0 : (f8 > 0.0f ? 1 : -1);
            }
            if (f6 > 0) {
                f = f4;
            }
            f5 = f;
        }
        return f5;
    }

    public static float calcFloat_5(Vec3i class_23822) {
        long l = longValue ^ 0x587D0F767AF9L;
        return Vec3Util.calcFloat(Vec3.method_24953((Vec3i)class_23822));
    }

    public static float calcFloat_6(Vec3 VanillaChestLoot) {
        long l = longValue ^ 0x1A406603B47EL;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return Vec3Util.calcFloat_1(((Entity)class_7462).method_33571(), VanillaChestLoot);
    }

    public static Vec3 calcclass_243(float f, float f2) {
        long l = longValue ^ 0x3D645866ED65L;
        float f3 = f;
        f = f2;
        f2 = f3;
        return new Vec3(Math.cos(Math.toRadians(f2 + 90.0f)) * (double)f, 0.0, Math.sin(Math.toRadians(f2 + 90.0f)) * (double)f);
    }

    public static void setInt(int n) {
        intValue = n;
    }

    public static int getInt() {
        return intValue;
    }

    public static int getInt_1() {
        int n = Vec3Util.getInt();
        if (n == 0) {
            return 118;
        }
        return 0;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-1109576434494715338L, 3482498727133767872L, MethodHandles.lookup().lookupClass()).calcLong_10(260339672806224L);
        long l = longValue ^ 0x4FA59CD5114DL;
        listOfObject = new Object[53];
        listOfString = new String[53];
        Vec3Util.doVoid();
        if (Vec3Util.getInt() == 0) {
            Vec3Util.setInt(7);
        }
    }

    private static IdentifierException calcclass_151(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 7;
            case 2 -> 8;
            case 3 -> 29;
            case 4 -> 28;
            case 5 -> 25;
            case 6 -> 59;
            case 7 -> 52;
            case 8 -> 26;
            case 9 -> 45;
            case 10 -> 37;
            case 11 -> 61;
            case 12 -> 16;
            case 13 -> 40;
            case 14 -> 63;
            case 15 -> 22;
            case 16 -> 48;
            case 17 -> 27;
            case 18 -> 2;
            case 19 -> 1;
            case 20 -> 50;
            case 21 -> 35;
            case 22 -> 20;
            case 23 -> 58;
            case 24 -> 23;
            case 25 -> 54;
            case 26 -> 9;
            case 27 -> 21;
            case 28 -> 19;
            case 29 -> 11;
            case 30 -> 6;
            case 31 -> 4;
            case 32 -> 56;
            case 33 -> 33;
            case 34 -> 14;
            case 35 -> 47;
            case 36 -> 0;
            case 37 -> 18;
            case 38 -> 57;
            case 39 -> 60;
            case 40 -> 30;
            case 41 -> 41;
            case 42 -> 49;
            case 43 -> 55;
            case 44 -> 13;
            case 45 -> 46;
            case 46 -> 51;
            case 47 -> 42;
            case 48 -> 24;
            case 49 -> 34;
            case 50 -> 43;
            case 51 -> 15;
            case 52 -> 31;
            case 53 -> 5;
            case 54 -> 62;
            case 55 -> 38;
            case 56 -> 44;
            case 57 -> 12;
            case 58 -> 3;
            case 59 -> 39;
            case 60 -> 53;
            case 61 -> 10;
            case 62 -> 32;
            default -> 17;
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
        Vec3Util.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "5C\u0013}~\u001b5C\u0004!r\u0014/\b\u0004?r\u0001(yTb#";
        objectArray[1] = "xni3\r>xn~o\u00011b%~q\u0001$eT*)V";
        objectArray[2] = "1)iy#E1)~%/J+b~;/_,\u0013/c}";
        objectArray[3] = "\u001d\u0010fDSn\u0001\nd\u0018Iz\u0011\t/\tMr\u0017\fuDc";
        objectArray[4] = Float.TYPE;
        Vec3Util.listOfString[4] = "java/lang/Float";
        objectArray[5] = "3_X\u0012R\u0018/EZNH\f?F\u0011_L\u00049CK\u0012A\u001d5\u0003xPO\u000f=AL";
        objectArray[6] = Integer.TYPE;
        Vec3Util.listOfString[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        Vec3Util.listOfString[7] = "java/lang/Void";
        objectArray[8] = "Qh0!w\u0005Qh'}{\nK#'c{\u001fLRw:)^";
        objectArray[9] = Double.TYPE;
        Vec3Util.listOfString[9] = "java/lang/Double";
        objectArray[10] = "XT\\&@QDN^zZETM\u0015k]VR\bHmFP^H\\&aACRRfU";
        objectArray[11] = Boolean.TYPE;
        Vec3Util.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = "-bpSh6-bg\u000fd97)g\u0011d,0X5H4";
        objectArray[13] = "Y\u000e>0O$Y\u000e)lC+CE)rC>D4x-\u001a\u007f";
        objectArray[14] = "j3my\\?v)o%F+f*$4A8`o\u007f#G&voG6Z\"P5c;]";
        objectArray[15] = "+S;\u000f\fx7I9S\u0016l'JrB\u0012d!O(\u000f\u0017`4Mr\u0175";
        objectArray[16] = "mV,5YfqL.iCraOexGzgJ?5Jck\n>oB\u007fq\n\u0019t_rvM$u~gkH8";
        objectArray[17] = "&-";
        objectArray[18] = "b;N\";;~!L~!/n\"\u0007o%'h']\"\u0416";
        objectArray[19] = "`q_-J\u001ak~Nb)\u0017~x";
        objectArray[20] = ">\u0014\u000bU8>5\u001b\u001a\u001aY0>\u0010\u001e@";
        objectArray[21] = "^V\u0013\u001e\u000fI\r\n\bS~U\r\u0014\f\u000b\u0012gYUWQC0Z\u0015\fS\u0002\f\u0002\u0004\u001e\u000e~\n\u001d\bS\u0010BR\f\u001a\u000el";
        objectArray[22] = "__\u001a\u0002v:\f\u0003\u0001O\u0007&\f\u001d\u0005\u0017k\u0014X\\^M9C[\u001c\u0005O{\u007f\u0003\r\u0017\u0012\u0007y\u001c\u0001Z\f;!\r\u0013\u0007p=>\u0001^\u0019Le/\u0013\u0003e";
        objectArray[23] = "I\t\u0006X4$\u0019\u0013D2$\u007f\u0018\u0007\u0016es!O_z\u000brcH\u000fCM!x\u0011";
        objectArray[24] = "o\u0014W\u0005%\u000f)GL\\IS;PJ_%am\u0017\u0017\u0007p6oJ\u0010V%ImOW\u0006I";
        objectArray[25] = ".qv6\u0003\u001bl.*2b\u0576\u0014tup\f\u0010kvp7\\|.0su\u001e@v!a(b";
        objectArray[26] = "\"JxY<qrUdJ\u0003kbJn_\u00031nR6_?i\u007f@k#9vs\ru\u001fagaP\t\u0019~k,N5Aoyq2";
        objectArray[27] = "\u007fD*:\t&qN=dj?t_Df\u000fonY\"\"U;p$z=Q)nB>g\u00057\u0013";
        objectArray[28] = "o-dY;?-r8]Z\u0412U(g\u001f44**bXdXlw;K6'nr|\u001bZb(q>Yf:9cc%";
        objectArray[29] = "\n|Q_5\f\u0002l\u0002\u0004\\\u0110c?@\u0002c\u0015_gQ\u0010>";
        objectArray[30] = "\u001b\u0011YR \u000fYN\u0005VA\u03ff!\u0014Z\u0014/\u0004^\u0016_S\u007fh\u001bP\\\u0011=TCANLA";
        objectArray[31] = "\u001dm$\f]#_2x\b<\u015d'm=\u0001G9Y)0@ND";
        objectArray[32] = "\u001f\u001dbs(\u0015\u001d\u0018%#D\u0004G\u0016<q\u0013S\u001dFa\u001dz\u000f\u001d\u0006%{>UI\u0018";
        objectArray[33] = "\u000ew>10yWr91_\u01ed1s+{61R*,4'\t\f\"=6erI.<{_";
        objectArray[34] = "\u0016Zs{{g\u0005\r{bE\u0447}Ufgx6\u0018]v4#_";
        objectArray[35] = "u\u0017R`\u000ex3DI9b$!SO:\u000e\u0016s\u0014\u0016mSAuI\u00153\u000e>wLRcb";
        objectArray[36] = "2Gun\u001a\t0B2>v\u0018jL+l!O0\u001cw\u0000H\u00130\\2f\fIdB";
        objectArray[37] = "F7\u0005[\u0016G\u0004hY_w\u0140|7\u001cV\f]\u0002s\u0011\u0017\u0005 ";
        objectArray[38] = "HW.\rV\u0000\u0011R)\r9\u0571wS;GPH\u0014\n<\bAp";
        objectArray[39] = "agqd-\u001f#8-`L\u0218[ghi7\u0005%#e(>xf5{$v\u0003#9ziL";
        objectArray[40] = "RO\u0015/\u001e!\\E\u0002q}(_I{s\u0018hCR\u001d7B<]/E(F.CI\u0001r\u00120>";
        objectArray[41] = "b\rQW\u007fA`\b\u0016\u0007\u0013P:\u0006\u000fUD\u0007`VQ9-[`\u0016\u0016_i\u00014\b";
        objectArray[42] = "-Y-g*k/\\j7FqyCwn*C.\u0003&4}\u0014%Tt4!moVw2F-r\u0005ye9/wB)\t";
        objectArray[43] = "2?\u0011 p%k:\u0016 \u001f\u038e\r;\u0004jvmnb\u0003%gU";
        objectArray[44] = "[em\u0001EyUoz_&wP_j\u000fGbQ~\u0003]C0Jxe\u0019\u0019dT\u0005=\u0006\u001dvJcy\\Ih7";
        objectArray[45] = "n(!xz#({:!\u0016\u007f:l<\"zMl.`x+\u001amm<zj&5|.'\u0016";
        objectArray[46] = "VUFBJq\u0010\u0006]\u001b&-\u0002\u0011[\u0018J\u001fTS\u0007B\u001aHU\u0010[@Zt\r\u0001I\u001d&";
        objectArray[47] = "I1dtj&G,,%VvN(\u0007(*p_5:)-\u0019\u001a2g!:f\u00187 qVr\u001f.l6$)S$9O";
        objectArray[48] = "^(yz\u0012%V8*!{\u021b7kh'D<\u000b3y5\u0019";
        objectArray[49] = "8\\t7|lz\u0003(3\u001db\u0002Pqu-h>\u0000/:~\u000b2\u0000/{~7b^`(\u001d";
        objectArray[50] = "^\u000fspY,\u001d\u0004wd26\u000eu!jN9\u001bOqp\f";
        objectArray[51] = "\u001f{>\u001c*S\f,6\u0005\u0014\u03a3tv4\u0000dULec\b}";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "b|P$\u0010\u0011jl\u0003\u007fy\u0578\u000b:Eh\u0010LhcB'\u0001t";
    }

    private static Class calcClass(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3Util.calcInt(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3Util.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2(long l, long l2) {
        int n = Vec3Util.calcInt(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3Util.calcClass(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3Util.calcClass(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3Util.calcField(clazz3, string2, clazz2)) != null) {
                    Vec3Util.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3Util.calcField_1(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3Util.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3Util.calcClass(1428819977443694L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2(long l, long l2) {
        int n = Vec3Util.calcInt(l, l2);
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
                clazz3 = Vec3Util.calcClass(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3Util.calcClass(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3Util.calcMethod(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3Util.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3Util.calcClass(1428819977443694L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3Util.calcMethod_1(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3Util.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3Util.calcClass(1428819977443694L, 0L);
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

    private static MethodHandle calcMethodHandle(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f0' || c == '\u00dc' || c == 't' || c == '\u00aa') {
                field = Vec3Util.calcField_2(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3Util.calcMethod_2(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3Util.calcMethodHandle(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3Util.class, "calcObject", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

