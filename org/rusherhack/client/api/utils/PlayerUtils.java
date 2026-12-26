/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import com.google.common.collect.Lists;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerUtils
implements Globals {
    private static float floatValue;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static PlayerInput getInput(LocalPlayer class_7462) {
        long l = longValue ^ 0x5759B0083B3AL;
        if (class_7462 == null) {
            return null;
        }
        return new PlayerInput(class_7462);
    }

    public static double getEntityReach() {
        long l = longValue ^ 0x502191A339B5L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return ((Player)class_7462).method_55755();
    }

    /*
     * Unable to fully structure code
     */
    public static double getCurrentSpeed() {
        block3: {
            var0 = PlayerUtils.longValue ^ 85913428414781L;
            var2_1 = ItemUtils.getString();
            var8_2 = Globals.Minecraft;
            v0 = var8_2.player;
            if (var2_1 != null) break block3;
            if (v0 == null) {
                return 0.0;
            }
            v1 = Globals.Minecraft;
            if (var2_1 != null) ** GOTO lbl20
            var11_3 = v1;
            var14_4 = var11_3.player;
            v0 = ((Entity)var14_4).method_5854();
        }
        if (v0 != null) {
            var17_5 = Globals.Minecraft;
            var20_6 = var17_5.player;
            v2 = ((Entity)var20_6).method_5854();
        } else {
            v1 = Globals.Minecraft;
lbl20:
            // 2 sources

            var23_7 = v1;
            v2 = var23_7.player;
        }
        var26_9 = var3_8 = v2;
        var29_10 = var3_8;
        var4_11 = ((Entity)var26_9).method_23317() - ((Entity)var29_10).xOld;
        var32_12 = var29_10;
        var35_13 = var3_8;
        var6_14 = ((Entity)var32_12).method_23321() - ((Entity)var35_13).zOld;
        v3 = var4_11;
        v4 = var6_14;
        return Math.sqrt(v3 * v3 + v4 * v4);
    }

    public static List<ItemStack> getArmorStacks() {
        long l = longValue ^ 0x1C4B27DE9B03L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return PlayerUtils.getArmorStacks((LivingEntity)class_7462);
    }

    public static double getBlockReach() {
        long l = longValue ^ 0x3AADB8E488BBL;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return ((Player)class_7462).method_55754();
    }

    public static double[] getDirectionalSpeed(LocalPlayer class_7462, float f, double d, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        block11: {
            block12: {
                float f7;
                block17: {
                    float f8;
                    block16: {
                        String string;
                        block15: {
                            long l;
                            block13: {
                                float f9;
                                block14: {
                                    l = longValue ^ 0x1BF3BD4BC081L;
                                    string = ItemUtils.getString();
                                    f6 = f2;
                                    LocalPlayer ChatTypeDecoration = class_7462;
                                    if (ChatTypeDecoration == null) {
                                        double[] dArray = new double[2];
                                        dArray[3 >> 2] = 0.0;
                                        dArray[3 >> 1] = 0.0;
                                        return dArray;
                                    }
                                    f5 = f6;
                                    f4 = 0.0f;
                                    if (string != null) break block11;
                                    if (f5 == f4) break block12;
                                    float f10 = f3 - 0.0f;
                                    f8 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                                    if (string != null) break block13;
                                    if (f8 <= 0) break block14;
                                    float f11 = f6 - 0.0f;
                                    float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                                    if (string == null) {
                                        if (f12 > 0) {
                                            long cfr_ignored_5 = 0x3F2231339A52C6CAL ^ l;
                                            f12 = -45;
                                        } else {
                                            long cfr_ignored_6 = 0x6891195095EE561DL ^ l;
                                            f12 = 45;
                                        }
                                    }
                                    f += (float)f12;
                                    if (string == null) break block15;
                                }
                                f8 = (f9 = f3 - 0.0f) == 0.0f ? 0 : (f9 < 0.0f ? -1 : 1);
                            }
                            if (string != null) break block16;
                            if (f8 < 0) {
                                float f13 = f6 - 0.0f;
                                float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                                if (string == null) {
                                    if (f14 > 0) {
                                        long cfr_ignored_7 = 0x4283B0BED1907AF4L ^ l;
                                        f14 = 45;
                                    } else {
                                        long cfr_ignored_8 = 0x6DED962C13CB53B1L ^ l;
                                        f14 = -45;
                                    }
                                }
                                f += (float)f14;
                            }
                        }
                        f3 = 0.0f;
                        f7 = f6;
                        if (string != null) break block17;
                        float f15 = f7 - 0.0f;
                        f8 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
                    }
                    f7 = f8 > 0 ? 1.0f : -1.0f;
                }
                f6 = f7;
            }
            f5 = f;
            f4 = 90.0f;
        }
        double d2 = Math.toRadians(f5 + f4);
        double d3 = Math.cos(d2);
        d2 = Math.sin(d2);
        double d4 = (double)f6 * d * d3 + (double)f3 * d * d2;
        d = (double)f6 * d * d2 - (double)f3 * d * d3;
        double[] dArray = new double[2];
        dArray[3 >> 2] = d4;
        dArray[3 >> 1] = d;
        return dArray;
    }

    public static void setFallDistance(float f) {
        long l = longValue ^ 0x61B036FA3A02L;
        Minecraft class_3102 = Globals.Minecraft;
        double d = f;
        LocalPlayer class_7462 = class_3102.player;
        ((Entity)class_7462).fallDistance = d;
        floatValue = f;
    }

    public static PlayerInput getInput() {
        long l = longValue ^ 0x7467FB5811D1L;
        Minecraft class_3102 = Globals.Minecraft;
        return new PlayerInput(class_3102.player);
    }

    @Subscribe(priority=-999)
    private static void setEventMove(EventMove eventMove) {
        block4: {
            block5: {
                boolean bl;
                block6: {
                    long l = longValue ^ 0x65545591E8B1L;
                    String string = ItemUtils.getString();
                    if (string != null) break block4;
                    if (!(eventMove.getY() < 0.0)) break block5;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    bl = ((Entity)class_7462).method_24828();
                    if (string != null) break block6;
                    if (bl) break block5;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    bl = ((LivingEntity)ChatTypeDecoration).method_6128();
                }
                if (!bl) {
                    floatValue -= (float)eventMove.getY();
                    return;
                }
            }
            floatValue = 0.0f;
        }
    }

    public static float getFallDistance() {
        long l = longValue ^ 0x5B14C375BEAAL;
        return floatValue;
    }

    public static List<ItemStack> getArmorStacks(LivingEntity class_13092) {
        long l = longValue ^ 0x5538C00B19F8L;
        if (class_13092 == null) {
            return List.of();
        }
        Object[] objectArray = new ItemStack[4];
        EquipmentSlot class_13042 = EquipmentSlot.HEAD;
        LivingEntity class_13093 = class_13092;
        objectArray[2 & 5] = class_13093.method_6118(class_13042);
        EquipmentSlot class_13043 = EquipmentSlot.CHEST;
        LivingEntity class_13094 = class_13092;
        objectArray[2 ^ 3] = class_13094.method_6118(class_13043);
        EquipmentSlot class_13044 = EquipmentSlot.LEGS;
        LivingEntity class_13095 = class_13092;
        objectArray[2] = class_13095.method_6118(class_13044);
        EquipmentSlot class_13045 = EquipmentSlot.FEET;
        LivingEntity class_13096 = class_13092;
        objectArray[3] = class_13096.method_6118(class_13045);
        return Lists.newArrayList((Object[])objectArray);
    }

    public static double[] getDirectionalSpeed(float f, double d) {
        long l = longValue ^ 0x1DC3B4BF3187L;
        Minecraft class_3102 = Globals.Minecraft;
        double d2 = d;
        float f2 = f;
        LocalPlayer class_7462 = class_3102.player;
        return PlayerUtils.getDirectionalSpeed(class_7462, f2, d2);
    }

    public static BlockPos getEyeBlockPos() {
        long l = longValue ^ 0x2730248FC595L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer class_7464 = SaveAllCommand.player;
        return new BlockPos(((Entity)class_7462).method_31477(), Mth.method_15357((double)((Entity)ChatTypeDecoration).method_23320()), ((Entity)class_7464).method_31479());
    }

    @Deprecated(forRemoval=true)
    public static boolean hasHorizontalInput() {
        PlayerInput playerInput;
        long l = longValue ^ 0x28376B8E8E39L;
        String string = ItemUtils.getString();
        PlayerInput playerInput2 = playerInput = PlayerUtils.getInput();
        if (string == null) {
            if (playerInput2 == null) {
                return (2 & 5) != 0;
            }
            playerInput2 = playerInput;
        }
        return playerInput2.hasHorizontalInput();
    }

    public static boolean isStuck() {
        long l = longValue ^ 0x629D4B8699EBL;
        String string = ItemUtils.getString();
        Minecraft class_3102 = Globals.Minecraft;
        boolean bl = ((IMixinEntity)class_3102.player).getStuckSpeedMultiplier().equals((Object)Vec3.ZERO);
        if (string == null) {
            if (!bl) {
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public static double[] getDirectionalSpeed(LocalPlayer object, float f, double d) {
        LocalPlayer class_7462;
        long l = longValue ^ 0x54120FA720C7L;
        LocalPlayer ChatTypeDecoration = class_7462 = object;
        object = PlayerUtils.getInput(ChatTypeDecoration);
        float f2 = ((PlayerInput)object).getFloat_1();
        float f3 = ((PlayerInput)object).getFloat();
        double d2 = d;
        float f4 = f;
        LocalPlayer class_7464 = ChatTypeDecoration;
        return PlayerUtils.getDirectionalSpeed(class_7464, f4, d2, f3, f2);
    }

    public static double[] getDirectionalSpeed(double d) {
        long l = longValue ^ 0x370CE9AD3988L;
        Minecraft class_3102 = Globals.Minecraft;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        double d2 = d;
        float f = ((Entity)class_7462).method_36454();
        LocalPlayer ChatTypeDecoration = class_3102.player;
        return PlayerUtils.getDirectionalSpeed(ChatTypeDecoration, f, d2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                PlayerUtils.longValue = VectorUtil.calcUtil3_2(1540597273866410200L, 6629559907451942211L, MethodHandles.lookup().lookupClass()).calcLong_10(49356613709829L);
                var11 = PlayerUtils.longValue ^ 37380522678869L;
                PlayerUtils.listOfObject = new Object[74];
                PlayerUtils.listOfString = new String[74];
                PlayerUtils.doVoid_179();
                PlayerUtils.map = new HashMap<K, V>(13);
                PlayerUtils.setSettingArray_11(new Setting[5]);
                var0_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[4];
                var3_4 = 0;
                var4_5 = "5v\u00b4x\u00adD\u0080h\u00f4\u00cf\u0002U\u0089@\u00a7\u009a";
                var5_6 = "5v\u00b4x\u00adD\u0080h\u00f4\u00cf\u0002U\u0089@\u00a7\u009a".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    v3 = var6_3;
                    v4 = var3_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "\u00c2\u00f7[\\\u0005\u0096@\u0095zu\f]\u00d7\u0082\u00ba\u00d8";
                    var5_6 = "\u00c2\u00f7[\\\u0005\u0096@\u0095zu\f]\u00d7\u0082\u00ba\u00d8".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        v3 = var6_3;
                        v4 = var3_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var0_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        PlayerUtils.listOfLong = var6_3;
        PlayerUtils.listOfInteger = new Integer[4];
        PlayerUtils.floatValue = 0.0f;
        PlayerUtils.listOfString[12] = "java/lang/Boolean";
        PlayerUtils.listOfString[13] = "java/lang/Float";
        PlayerUtils.listOfString[15] = "java/lang/Double";
        PlayerUtils.listOfString[16] = "java/lang/Integer";
        PlayerUtils.listOfString[23] = "java/lang/Void";
    }

    public static void setSettingArray_11(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_11() {
        return listOfSetting;
    }

    private static IdentifierException calcclass_151_99(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_189(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x582E;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            PlayerUtils.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_190(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PlayerUtils.calcInt_189(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_219(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_191(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 47;
            case 2 -> 59;
            case 3 -> 14;
            case 4 -> 4;
            case 5 -> 35;
            case 6 -> 51;
            case 7 -> 62;
            case 8 -> 58;
            case 9 -> 30;
            case 10 -> 8;
            case 11 -> 10;
            case 12 -> 45;
            case 13 -> 46;
            case 14 -> 27;
            case 15 -> 37;
            case 16 -> 44;
            case 17 -> 18;
            case 18 -> 11;
            case 19 -> 49;
            case 20 -> 19;
            case 21 -> 3;
            case 22 -> 34;
            case 23 -> 23;
            case 24 -> 39;
            case 25 -> 29;
            case 26 -> 60;
            case 27 -> 61;
            case 28 -> 5;
            case 29 -> 7;
            case 30 -> 13;
            case 31 -> 9;
            case 32 -> 63;
            case 33 -> 50;
            case 34 -> 24;
            case 35 -> 0;
            case 36 -> 20;
            case 37 -> 40;
            case 38 -> 16;
            case 39 -> 31;
            case 40 -> 32;
            case 41 -> 36;
            case 42 -> 48;
            case 43 -> 1;
            case 44 -> 52;
            case 45 -> 2;
            case 46 -> 15;
            case 47 -> 57;
            case 48 -> 42;
            case 49 -> 56;
            case 50 -> 17;
            case 51 -> 22;
            case 52 -> 6;
            case 53 -> 53;
            case 54 -> 33;
            case 55 -> 12;
            case 56 -> 41;
            case 57 -> 38;
            case 58 -> 26;
            case 59 -> 55;
            case 60 -> 28;
            case 61 -> 43;
            case 62 -> 25;
            default -> 54;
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
        PlayerUtils.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_179() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001\u0000U<8[\u001f\bOsZG\u0018\u0015";
        objectArray[1] = "T-\u001f\u001a\u007f\u0012T-\bFs\u001dNf\bXs\bI\u0017Z\u0007\"B";
        objectArray[2] = "kc\bvV\u001akc\u001f*Z\u0015q(\u001f4Z\u0000vYMk\u000bG";
        objectArray[3] = "m`N\u0017_cm`YKSlw+YUSypZ\u000b\u000e\u000b3";
        objectArray[4] = "p\u0010Ok\fq|\u0018N E}|\u0012O*\u00050p\u0010N)\u000e}gQn,\u0018j`";
        objectArray[5] = "$R@i%\u0004QrKf4K0|@m0\u0011D";
        objectArray[6] = "N+P\u0003j*P#JL\u0005-V+_.-,P";
        objectArray[7] = ":T|3CD&N~oYP6M5~]X0Ho3PA<\bniX]&\bKqPH0TNiX]&";
        objectArray[8] = "G\u00171X\u0000yG\u0017&\u0004\fv]\\&\u001a\fcZ-tC\\";
        objectArray[9] = "g\u000fX\tmG{\u0015ZUwSk\u0016\u0011Ds[m\u0013K\t~BaSJSv^{SvSz_]\tVKl";
        objectArray[10] = "{8?'\n}p7.hwec0'!";
        objectArray[11] = "PS\u00001U&LI\u0002mO2\\JI|K:ZO\u00131F#V\u000f\u0012kN?L\u000f\b}M6\\U\u00141w?^X\u0002mn=OT\u0013";
        objectArray[12] = Boolean.TYPE;
        PlayerUtils.listOfString[12] = "java/lang/Boolean";
        objectArray[13] = Float.TYPE;
        PlayerUtils.listOfString[13] = "java/lang/Float";
        objectArray[14] = "Xr6X\u0003.Xr!\u0004\u000f!B9!\u001a\u000f4EHqC]u";
        objectArray[15] = Double.TYPE;
        PlayerUtils.listOfString[15] = "java/lang/Double";
        objectArray[16] = Integer.TYPE;
        PlayerUtils.listOfString[16] = "java/lang/Integer";
        objectArray[17] = "g\u001fi\u0012B&g\u001f~NN)}T~PN<z%.\r\u001f";
        objectArray[18] = "`\u001fK!po`\u001f\\}|`zT\\c|u}%\b;+";
        objectArray[19] = "&B4GkY:X6\u001bqM*[}\nuE,^'Gx\\ \u001e\u0014\u0005vN(\\ ";
        objectArray[20] = "J3";
        objectArray[21] = "\u001fl";
        objectArray[22] = "177\u000f#K\u0018\u000e+\u0015!\u0017\u0002\u001a;\u0016j\u0006\u0005\t=S7\u0000\u001e\u000f1\u0013#K9\u001e,\t-\u000b\r@";
        objectArray[23] = Void.TYPE;
        PlayerUtils.listOfString[23] = "java/lang/Void";
        objectArray[24] = "\u001d!^T\u000bV\u001d!I\b\u0007Y\u0007jI\u0016\u0007L\u0000\u001b\u0018NU";
        objectArray[25] = "0Q\u001em!&;^\u000f\"@(0U\u000bx";
        objectArray[26] = "cS\u0019y\u0017:\u007fI\u001b%\r.oJP4\t&iO\ny\u0004?e\u000f\u001f4\u0006*\u007fR\u0011%\u0016aiO\n>\u00116\"h3>\u001d&bd\u0010#\f;u";
        objectArray[27] = "9#\u0000@%32,\u0011\u000fF>'*";
        objectArray[28] = "(BbDz'(Bu\u0018v(2\tu\u0006v=5x'X.y";
        objectArray[29] = "gs3h\u0005b{i14\u001fvkjz%\u001b~mo h\u0016ga/10\u0012y|rz6\u001bvqd&h2amo \u000b\u0018am";
        objectArray[30] = "W'\u0016\u007f14\u0016b\u000faA!\u000b&\u0014`-\u0013_gO:~D\u000f\"\ti9{\u0019\"\u001bxA.\u00021\u001a7\"4^`N\u0007";
        objectArray[31] = "\u000f\u0019~\\\f^\n\u0000(Yc\u0001\f\fw\r4R\\Q\"a\n\u0017\u0010\u000fk^\u001c\u0017\u0002\u001e";
        objectArray[32] = "T}\u0001N&=\u0010\u007f\u0000~;*Rs\u001f\u0012\ty\u0017*H~g*Va\u0004\u000e<5\u0017nxD?=_m\u0012\u0000n6U\u0013";
        objectArray[33] = "\u000bk%\u0014\u007f\u0006\u0019-l\u0017\u0003\u0000\n*u\u0016o2Zf(M\u0003\u0007\u001f;(\u001e2\u0002\u0006m-q";
        objectArray[34] = "!\u00023\n@kl\u000f0E-\u04b8\u001dB.ANn`\u0011,BO";
        objectArray[35] = "z8,\\vv 78\u0003\n~,y\bEpq0B Dv\u0018z\u007f!V:\u007f%w$Q\n$$o+\u00031$*7+?";
        objectArray[36] = "$&u\u0000\u0013\\i+vO~Ou+E\u0017\u0006]dWhLNEd4z\n\u0007F\u0018g?KBQ{=aL\u0006 ";
        objectArray[37] = ";\rt\u0013<+6\ru\u0019F}-\u0001 \u0011=\u00104\u001f(\b+w:\f7\u0005F $\u001br\u00148\u007f9\u00062u";
        objectArray[38] = ",9dBln>\u007f-A\u0010h-x4@|Z~=n\u0017\u0010=0coFnb-~/'";
        objectArray[39] = "R./;\u0001F\u0007l>gnQXs+i9\u0006\u0006$s\u0005\u0002\u0002\t{3f\u0010D@x";
        objectArray[40] = "Y\u0004z!#R\u0003Z}eRAi\u000e,'1H\u0014].$01";
        objectArray[41] = "DDRZ]r\u001f[\u0013U!l\u001cDNDv<D\u0017\u001b(\u0018o\u0005[VXCpDT";
        objectArray[42] = "m\b\b\u0000O=0X\bH/7hOz\u0010W!aLE\u0006W3p4\u0013\u0001R2w\u000b\u0005\u0001@#\u000f";
        objectArray[43] = "h\u0015\u0001{^F3\n@t\"X0\u0015\u001deu\bhGC\t\u001b[)\n\u0005y@Dh\u0005";
        objectArray[44] = "G?O\u0011]\u0002\u001c \u000e\u001e!\u001c\u001f?S\u000fvLGm\u000bc\u0018\u001f\u0006 K\u0013C\u0000G/";
        objectArray[45] = "QDq>\u007fCC\u00028=\u0003EP\u0005!<ow\u0007Bza; T\u0001<5{\u001fB\u0001.$\u0003";
        objectArray[46] = "$\u0016\fXgw6PE[\u001bq%W\\ZwCr\u0017\f\u0007+\u0014x[[\u0006zj'FFF\u001b";
        objectArray[47] = "K\u0013\\M.cYU\u0015NReJR\fO>W\u001c\u0017P\u0017c\u0000MJ\u0007FbcW\u0016V\u0012R";
        objectArray[48] = "6'2@=\u0013m8sOA\rn'.^\u0016]6tt2x\u000ew86B#\u001167";
        objectArray[49] = ".\u0017:FR\tc\u001a9\t?\u001a\u007f\u001a\u0007VE\u0018y\u001a*PY\u001cv=3ZR\u0019\u0012\nv\u0007Z\tq\u00180NYu#\nqTF\bp\brU?\u001cj\u001b%O\u0000\nj\t47QH*_ LN\bi\u0000K";
        objectArray[50] = "\u0003|$\"\u007fT\u0011:m!\u0003R\u0002=t o`Tx(x<7\u0005%\u007f)3T\u001fy.}\u0003";
        objectArray[51] = "\u000b2l$d<\u0019t%'\u0018:\ns<&t\bZ2c|%_\u000ew!/``\u0018w3>\u0018";
        objectArray[52] = "\u0003=fkqX\u0006$0n\u001e\u0007\u0000(o:IWY~;Vw\u0011\u001c+sia\u0011\u000e:";
        objectArray[53] = "'N+0+}\"W}5D)(J&j(\u001b\u007f\r}4{L,N;c<s:N)rD";
        objectArray[54] = ".NFApO-\u0011\u001b\"tXN\u0016F\u001apU7\u0015\u0019G\u0013";
        objectArray[55] = "xk\u0000]d{%;\u0000\u0015\u0004a{1rM|gt/M[|ueW\u001b\\ytbh\r\\ke\u001a";
        objectArray[56] = "_=[\u0018x\u001b\u00120XW\u0015\b\u000e0c\u0013p\u0000\u0019\u0017V\u0000~\u0004\u0018LP\u0007lW\u001b6\u0014\u0005mg\u0003t\u0012\nv\u001e\u0000+Oi";
        objectArray[57] = "\u000f}_MjlU#X\t\u001b~?w\tKxvB$\u000bHy\u000f";
        objectArray[58] = "ll{ \f71<{hl*i\n`5\r?h+\t0\u0014+`(6&\u00149qP`!\u00118vov!\u0003)\u000e";
        objectArray[59] = "<\u001e\u001enZh:RAh5\u04a8\u0002\\@f_hm\\\u0010nQ\u000f";
        objectArray[60] = "\u0005CD;j\u0003\u0016F\u0002(ZP\t\u0000\"6'T\u0007'\u0001'7S!\u0001\u001d6;G\u0000\u001d\u00140ZP\u0015A\u001f0a]\u0015@\u0015J";
        objectArray[61] = "\u007f?\u0010\u001f\u0017g22\u0013Pz\u03cfC \f\u0017\u001fb#*\b\u0016C\u001b,p\u0001\u0017\u001bx;p[\u0001z";
        objectArray[62] = "?\u0013O\u0003\\5-U\u0006\u0000 82C\u001b\nwhk\u0017@fI..@\u0007Y_.<Q";
        objectArray[63] = "hF2l2\u0015z\u0000{oN\u0013i\u0007bn\"!?E>4rv5\u00178j7\u000bf\u0015;kN";
        objectArray[64] = "u8/iM>85,& -$5\u0012yZ/\"5?\u007fF+-\u0012&uM.I%c(E>*7%aFBx%d{Y?+'gz +140`\u001f=1&!\u0018\u0011.s*'eB,p+^)Lx*0#zN{+I0%\u0018{\"2/e[$I";
        objectArray[65] = "\u0015Y1\u0004\u0004#H\t1Ld9\u000e\u001f?}\r:\n\u000b;B\u001b:\u0018\u001aC\u0014\u001c?\u0019\u001d|\u0002\u001c-\be";
        objectArray[66] = "2WHFAz\u007fZK\t,icZxQT{r&\t\f\u0016:\u007fESR\u0011~\u000e";
        objectArray[67] = "(ORF^BeBQ\t3W\u0014\u0000\u001cILWo\u0003E^O>*\u0001]HZE)XJK3";
        objectArray[68] = "r<\n\u001f*W}pE\u0018UYuA\u001fE5\u0002q8J\u0007$^";
        objectArray[69] = "XQdLc$]H2I\fpWUi\u0016`B\u0000\u00122K5\u0015SQt\u001ft*EQf\u000e\f";
        objectArray[70] = "f&{9\u0001\u001899~c;\u0012h\"E\u0004R\u0005x0l;D\u0005j!\u0014";
        objectArray[71] = "\tB\u0012^tj\u0004B\u0013T\u000e?\u0007^KTYh]\u000e\u00148a [UU\u0003l Z_";
        objectArray[72] = "^\u0016\u0012g\u0003LLP[d\u007fJ_WBe\u0013x\u000f\u0016\u001d?C/[S_l\u0007\u0010MSM}\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[73] = "\u000f\f\u0011_L\u0001UR\u0016\u001b=\u0002VLk\u0004G\u0003MPM\u001fT\u0006~QS\u001eAb\u000fGLX\\\u001cPZQ\u0018=";
    }

    private static Class calcClass_179(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerUtils.calcInt_191(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_537(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_538(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_539(long l, long l2) {
        int n = PlayerUtils.calcInt_191(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerUtils.calcClass_179(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerUtils.calcClass_179(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerUtils.calcField_537(clazz3, string2, clazz2)) != null) {
                    PlayerUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerUtils.calcField_538(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerUtils.calcClass_179(1784418207517005L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_537(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_538(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_539(long l, long l2) {
        int n = PlayerUtils.calcInt_191(l, l2);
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
                clazz3 = PlayerUtils.calcClass_179(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerUtils.calcClass_179(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerUtils.calcMethod_537(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerUtils.calcClass_179(1784418207517005L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerUtils.calcMethod_538(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerUtils.calcClass_179(1784418207517005L, 0L);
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

    private static MethodHandle calcMethodHandle_179(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == 'j' || c == '\u00fe' || c == 's') {
                field = PlayerUtils.calcField_539(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerUtils.calcMethod_539(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_213(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerUtils.calcMethodHandle_179(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_220(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerUtils.class, "calcInt_190", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(PlayerUtils.class, "calcObject_213", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

