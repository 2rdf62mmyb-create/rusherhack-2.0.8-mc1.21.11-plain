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
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.stats.StatsCounter;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MinecraftUtil
extends LocalPlayer {
    private static final long longValue = VectorUtil.calcUtil3_2(2654829796910315536L, -8069457628741511851L, MethodHandles.lookup().lookupClass()).calcLong_10(252275473832992L);
    private static final Object[] listOfObject = new Object[45];
    private static final String[] listOfString = new String[45];

    public boolean method_5675() {
        return 3 >> 2;
    }

    public boolean method_7340() {
        return 3 >> 2;
    }

    public MinecraftUtil() {
        long l = longValue ^ 0x407B49A7986CL;
        Minecraft class_3102 = Globals.Minecraft;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        super(Globals.Minecraft, class_3102.level, Globals.Minecraft.method_1562(), new StatsCounter(), MonsterRoomFeature.player.method_3130(), net.minecraft.world.entity.player.Input.EMPTY, 3 >> 2);
        MinecraftUtil minecraftUtil = this;
        ClientInput GoatHornIdFix = new ClientInput();
        MinecraftUtil minecraftUtil2 = this;
        ((LocalPlayer)minecraftUtil2).input = GoatHornIdFix;
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer class_7462 = SaveAllCommand.player;
        MinecraftUtil minecraftUtil3 = minecraftUtil2;
        ((Entity)minecraftUtil3).method_5719((Entity)class_7462);
        int n = 3 & 5;
        MinecraftUtil minecraftUtil4 = minecraftUtil2;
        ((Entity)minecraftUtil4).noPhysics = n;
    }

    public boolean method_7325() {
        return 5 >> 2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void method_5773() {
        var1_1 = MinecraftUtil.longValue ^ 128963491113317L;
        var6_2 = this /* !! */ ;
        v0 = Search.getString();
        var10_3 = 2 ^ 3;
        var9_4 = var6_2;
        ((Entity)var9_4).noPhysics = var10_3;
        var13_5 = var9_4;
        var16_6 = ((LocalPlayer)var13_5).input;
        var16_6.method_3129();
        var19_7 = Freecam.freecam;
        var22_8 = var19_7.numberSetting;
        var25_9 = (Double)((Setting)var22_8).getValue();
        var4_10 = var25_9;
        var3_11 = v0;
        var28_12 = var6_2;
        var33_13 = var4_10;
        var32_14 = ((Entity)var28_12).method_36454();
        var31_15 = var28_12;
        this /* !! */  = (MinecraftUtil)PlayerUtils.getDirectionalSpeed(var31_15, var32_14, var33_13);
        var37_16 = var28_12;
        var40_17 = ((LocalPlayer)var37_16).input;
        var43_18 = var40_17.keyPresses;
        v1 = var43_18.jump();
        if (var3_11 == null) ** GOTO lbl34
        if (v1) {
            v2 = var4_10;
        } else {
            var52_19 = var6_2;
            var55_20 = ((LocalPlayer)var52_19).input;
            var58_21 = var55_20.keyPresses;
            v1 = var58_21.shift();
lbl34:
            // 2 sources

            v2 = v1 != false ? -var4_10 : 0.0;
        }
        var7_22 = v2;
        var66_23 = new Vec3((double)this /* !! */ [5 >> 3], var7_22, (double)this /* !! */ [5 >> 2]);
        var65_24 = MoverType.SELF;
        var64_25 = var6_2;
        ((LocalPlayer)var64_25).method_5784(var65_24, var66_23);
    }

    public boolean method_3134() {
        return (2 & 5) != 0;
    }

    public boolean method_30632(BlockPos class_23382, BlockState object) {
        MinecraftUtil minecraftUtil = minecraftUtil2;
        MinecraftUtil minecraftUtil2 = object;
        object = minecraftUtil;
        return 3 >> 2;
    }

    static {
        MinecraftUtil.doVoid_833();
    }

    private static IdentifierException calcclass_151_391(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1016(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 51;
            case 2 -> 58;
            case 3 -> 63;
            case 4 -> 34;
            case 5 -> 55;
            case 6 -> 6;
            case 7 -> 52;
            case 8 -> 27;
            case 9 -> 40;
            case 10 -> 57;
            case 11 -> 11;
            case 12 -> 20;
            case 13 -> 7;
            case 14 -> 41;
            case 15 -> 1;
            case 16 -> 60;
            case 17 -> 47;
            case 18 -> 21;
            case 19 -> 46;
            case 20 -> 61;
            case 21 -> 17;
            case 22 -> 48;
            case 23 -> 19;
            case 24 -> 56;
            case 25 -> 32;
            case 26 -> 28;
            case 27 -> 0;
            case 28 -> 36;
            case 29 -> 22;
            case 30 -> 15;
            case 31 -> 25;
            case 32 -> 62;
            case 33 -> 33;
            case 34 -> 44;
            case 35 -> 16;
            case 36 -> 38;
            case 37 -> 5;
            case 38 -> 12;
            case 39 -> 53;
            case 40 -> 49;
            case 41 -> 9;
            case 42 -> 45;
            case 43 -> 14;
            case 44 -> 35;
            case 45 -> 50;
            case 46 -> 3;
            case 47 -> 13;
            case 48 -> 29;
            case 49 -> 8;
            case 50 -> 18;
            case 51 -> 10;
            case 52 -> 4;
            case 53 -> 54;
            case 54 -> 2;
            case 55 -> 43;
            case 56 -> 24;
            case 57 -> 59;
            case 58 -> 37;
            case 59 -> 31;
            case 60 -> 23;
            case 61 -> 42;
            case 62 -> 26;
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
        MinecraftUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_833() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Oy$(yTSc&tc@C`megHEe7(bLPgm\u03fc";
        objectArray[1] = "O\u0006/\u000bF@O\u00068WJOUM8IJZR<j\u0017\u0012\u001e";
        objectArray[2] = Void.TYPE;
        MinecraftUtil.listOfString[2] = "java/lang/Void";
        objectArray[3] = " 0B/~9 0Usr6:{Umr#=\n\u00015'";
        objectArray[4] = "gk\u0002\u001d\u0016bgk\u0015A\u001am} \u0015_\u001axzQE\u0002K";
        objectArray[5] = "BRkE/\rBR|\u0019#\u0002X\u0019|\u0007#\u0017_h(_t";
        objectArray[6] = Boolean.TYPE;
        MinecraftUtil.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "\u0011\u001dy\u001047\u0011\u001dnL88\u000bVnR8-\f';\ra";
        objectArray[8] = "uA?\u0015\u0007_uA(I\u000bPo\n(W\u000bEh{z\u000b[\u000e.";
        objectArray[9] = "Xc.~CWDy,\"YCTzg3]KR\u007f=~PR^?\u000e<^@V}:";
        objectArray[10] = "\u0018vHa\u0003\u0017\u0004lJ=\u0019\u0003\u0014o\u0001,\u001d\u000b\u0012j[a\u0018\u000f\u0007h\u0001\u02d3";
        objectArray[11] = "#p~TSn#pi\b_a9;i\u0016_t>J;I\u000f4";
        objectArray[12] = "\u000fY\u007f+5;\u000fYhw94\u0015\u0012hi9!\u0012c91k";
        objectArray[13] = "}jPC(\u001eapR\u001f2\nqs\u0019\u000e5\u0019w6D\b.\u001f{vPC\t\u000efl^\u0003=";
        objectArray[14] = "x|:nE>ss+!$0xx/{";
        objectArray[15] = "(M\u00135\u0014]4W\u0011i\u000eI$TZx\nA\"Q\u00005\u000fE7SZ\u036b";
        objectArray[16] = "2B\u0001YBP9M\u0010\u0016?H*J\u0019_";
        objectArray[17] = "wc&\u0003u\u0005ky$_o\u0011{zoNh\u0002}?2Hs\u0004q\u007f&\u0003I\u0005us$_T\u0015le(C`";
        objectArray[18] = "egro6\u001dy}p3,\ti~;\"(\u0001o{ao%\u0018c;`5-\u0004y;E-%\u0011og@5-\u0004y";
        objectArray[19] = Float.TYPE;
        MinecraftUtil.listOfString[19] = "java/lang/Float";
        objectArray[20] = Double.TYPE;
        MinecraftUtil.listOfString[20] = "java/lang/Double";
        objectArray[21] = "cW";
        objectArray[22] = "+k,\u001e%\u001c d=QO\u001f4h6\u001a";
        objectArray[23] = ",iI;*',i^g&(6\"^y&=1S\f v";
        objectArray[24] = "8/}\u001b#9em8e?;!7e\t\rkbn3e*=\"-z\u0001%-4W;\b4=4/\u007f\u001b9?]";
        objectArray[25] = "T%7m~I\tgr\u0013iG\\9$D<\u0017\bfH)i\u0019M-9,=^W";
        objectArray[26] = "h\u0006C<\",mR\u0004&R33\u0005\u0018,\u0005`nQA}RclW\u001f'(l>\u0019C";
        objectArray[27] = "1y\u0012duqe,Z!\u001c\u0579\u000ez\u0017g&h~.B/c";
        objectArray[28] = "+O/\rMAv\rjsQC2W7\u001fc\u0013q\u0007ls\u000bI<\t`ONQ3QPCLNwKaC\fG/7i\u001eZE'O-\rWGN";
        objectArray[29] = "\u0000Cj\n\u0014ITH<O-@[UbZz\u0017\u0005\u0002:6\u0016UW\\h\u0007O\u0015\u0002\u0007";
        objectArray[30] = "\u0003_\u0004o:\bX\\\u0005>J\f_O<l.\u001e_3\u000b5)\u0001\f\b\\et\u000f2";
        objectArray[31] = "/c]Gj'j{R\u001fZuqiK\u0015\r%+<\u001fye|b:\u001fE dmb";
        objectArray[32] = "Q42,\\Q_,;\u007fe\u057b885 \u0015NAkh&^4";
        objectArray[33] = "^\u0018\tm~s\u0003ZL\u0013i}V\u0004\u001aD:-\u0005Xv/9|F\u0012MhjyW";
        objectArray[34] = "\u0003n$\"A^WergxWXx,r/\u0000\u0007%w\u001eDIIwuz\u001cZGv";
        objectArray[35] = "\u000eF\u0011N]fZ\u0013Y\u000b4\u029e1\u0011\u0015\u0014HrU\u0000L\fW";
        objectArray[36] = "\u00062^\u001dk\u001a\u0006k^\u0004\u0019D\u0007rt\u001dcF\u0001rY\u001b\u007fB\u000eU@\u0011tGj5C\u0011}E[l\u0003D&+\u0006>EMc\u0011Ws[\u0017\u0019F\u0005hHAd@\u00146\u0001|t[\fw_\u001c!G\u000es8";
        objectArray[37] = "_UQ4p?@S\u0006?MkVVV! YXOA(Mj^MLx0lO\u0013\u0005E";
        objectArray[38] = "~2D6b*q`\nj\u0005;'i\u0003\u0002>i~0{i;0=~@.h5,\f";
        objectArray[39] = "n\u001eM9bFkJ\n#\u0012R9\f\u0012\"~`oIHt\u0012\u000e9\u001e\u0019,jJ*\u0013\u001bE";
        objectArray[40] = "HGGC\u0000{G\u0015\t\u001fgo\u0017\u0014\u001cL0<JAI\u0010g?HF\u001bG\u001d0\u001a\bG";
        objectArray[41] = "\u0003\bsj\u0007w\u0002\u0015ll>.Ve$tRw\u0004\u0002p\u007f\u00042";
        objectArray[42] = "\u001f#|\u001fM\\Ba9aQ^\u0006;d\rc\bDg>]4_J&2\u001b\u000e\u000e\u00078ha";
        objectArray[43] = "j3'5~\u00057qbKnj`r%*f\tm;<0\u0007\u0005669*d\b\u007f/#K";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "\u000fA[!6W\u0000\u0013\u0015}QFV\u001a\u001c\u0015j\u0014\u000fDd~oML\r_9<H]\u007f";
    }

    private static Class calcClass_740(long l, long l2) {
        Class<?> clazz = null;
        int n = MinecraftUtil.calcInt_1016(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MinecraftUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2220(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2221(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2222(long l, long l2) {
        int n = MinecraftUtil.calcInt_1016(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MinecraftUtil.calcClass_740(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MinecraftUtil.calcClass_740(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MinecraftUtil.calcField_2220(clazz3, string2, clazz2)) != null) {
                    MinecraftUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MinecraftUtil.calcField_2221(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MinecraftUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MinecraftUtil.calcClass_740(1039777456228213L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2220(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2221(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2222(long l, long l2) {
        int n = MinecraftUtil.calcInt_1016(l, l2);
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
                clazz3 = MinecraftUtil.calcClass_740(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MinecraftUtil.calcClass_740(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MinecraftUtil.calcMethod_2220(clazz, string, clazz2, n2, classArray2)) != null) {
                        MinecraftUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MinecraftUtil.calcClass_740(1039777456228213L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MinecraftUtil.calcMethod_2221(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MinecraftUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MinecraftUtil.calcClass_740(1039777456228213L, 0L);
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

    private static MethodHandle calcMethodHandle_740(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00fb' || c == 'r' || c == '\u00d9') {
                field = MinecraftUtil.calcField_2222(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MinecraftUtil.calcMethod_2222(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1023(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MinecraftUtil.calcMethodHandle_740(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1161(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MinecraftUtil.class, "calcObject_1023", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

