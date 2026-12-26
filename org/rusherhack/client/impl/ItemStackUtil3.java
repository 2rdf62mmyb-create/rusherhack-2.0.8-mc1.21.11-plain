/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.ShulkerBoxBlockUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public abstract class ItemStackUtil3
extends VoidUtil8 {
    public final /* synthetic */ ExtraTooltips extraTooltips;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_1287;
    private static /* synthetic */ CallSite siteCS_1288;

    public abstract List<ItemStack> getList_17();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void method(GuiGraphics var1_1, Matrix3x2fStack var2_2, double var3_3, double var5_4, double var7_5, double var9_6) {
        block46: {
            block49: {
                block47: {
                    block48: {
                        block38: {
                            var11_7 = ItemStackUtil3.longValue ^ 6215701901550L;
                            var20_8 = this;
                            var7_5 -= var3_3;
                            var13_9 = VoidUtil8.getInt_79();
                            var9_6 -= var5_4;
                            var2_2.pushMatrix();
                            var2_2.translate((float)var3_3, (float)var5_4);
                            var2_2.scale(var20_8.method(), var20_8.method());
                            if (ShulkerBoxBlockUtil.Identifier != null) {
                                var14_10 = var20_8.getInt_71();
                                2896145189686681303L ^ var11_7;
                                2672234151966331386L ^ var11_7;
                                4539226199716101066L ^ var11_7;
                                var1_1.method_25291(RenderPipelines.GUI_TEXTURED, ShulkerBoxBlockUtil.Identifier, 3 & 4, 2 & 5, 0.0f, 0.0f, 176, 66, 176, 66, var14_10);
                            }
                            var14_11 = null;
                            var15_12 = var20_8.getList_17();
                            v0 = var16_13 = 2 & 5;
                            while (v0 < var15_12.size()) {
                                block43: {
                                    block44: {
                                        block45: {
                                            block42: {
                                                block40: {
                                                    block41: {
                                                        block39: {
                                                            8586277439638333222L ^ var11_7;
                                                            var17_14 = var16_13 / 9;
                                                            3042749669866029526L ^ var11_7;
                                                            1019288920392594262L ^ var11_7;
                                                            8507620699522257661L ^ var11_7;
                                                            var18_15 = var16_13 % 9 * 18 + 8;
                                                            1327107063706689161L ^ var11_7;
                                                            1504669755097476441L ^ var11_7;
                                                            var17_14 = var17_14 * 18 + 7;
                                                            v1 = (int)var7_5;
                                                            if (var13_9 == 0) break block38;
                                                            v2 = var18_15 - (4 ^ 5);
                                                            if (var13_9 == 0) break block39;
                                                            if (v1 < v2) ** GOTO lbl-1000
                                                            v3 = (int)var7_5;
                                                            3971061638184137203L ^ var11_7;
                                                            v2 = var18_15 + 16;
                                                            if (var13_9 == 0) break block39;
                                                            if (v3 > v2) ** GOTO lbl-1000
                                                            v3 = (int)var9_6;
                                                            v2 = var17_14 - (4 ^ 5);
                                                            if (var13_9 != 0) {
                                                                if (v3 >= v2) {
                                                                    v3 = (int)var9_6;
                                                                    8748172621712299334L ^ var11_7;
                                                                    v2 = var17_14 + 16;
                                                                    if (var13_9 != 0) {
                                                                        ** if (v3 > v2) goto lbl-1000
lbl-1000:
                                                                        // 1 sources

                                                                        {
                                                                            v3 = 2 ^ 3;
                                                                            ** GOTO lbl117
                                                                        }
                                                                    } else {
                                                                        ** GOTO lbl112
                                                                    }
                                                                } else {
                                                                    ** GOTO lbl111
                                                                }
                                                            }
                                                            break block39;
lbl111:
                                                            // 2 sources

                                                            ** GOTO lbl-1000
lbl112:
                                                            // 2 sources

                                                            break block39;
lbl-1000:
                                                            // 4 sources

                                                            {
                                                                v3 = 0;
                                                                v2 = 1;
                                                            }
                                                        }
                                                        var19_16 = v3;
                                                        this = var15_12.get(var16_13);
                                                        v0 = var19_16;
                                                        if (var13_9 != 0) {
                                                            if (v0 != 0) {
                                                                var14_11 = this;
                                                                8195557772087217448L ^ var11_7;
                                                                7041212271154402618L ^ var11_7;
                                                                var1_1.method_52706(RenderPipelines.GUI_TEXTURED, AbstractContainerScreen.SLOT_HIGHLIGHT_BACK_SPRITE, var18_15 - 4, var17_14 - 4, 24, 24);
                                                            }
                                                            var52_33 = var20_8;
                                                            var55_34 = var52_33.extraTooltips;
                                                            v0 = (int)((Boolean)var55_34.booleanSetting_8.getValue()).booleanValue();
                                                        }
                                                        if (var13_9 == 0) break block40;
                                                        if (v0 == 0) break block41;
                                                        var21_17 = this;
                                                        v0 = ((ItemStack)var21_17).method_7947();
                                                        if (var13_9 == 0) break block40;
                                                        if (v0 == 0) {
                                                            957591766115933135L ^ var11_7;
                                                            var25_19 = 69;
                                                            var24_18 = this;
                                                            ((ItemStack)var24_18).method_7939(var25_19);
                                                        }
                                                    }
                                                    var28_20 = this;
                                                    v0 = (int)((ItemStack)var28_20).method_7960();
                                                }
                                                if (var13_9 == 0) break block42;
                                                if (v0 != 0 && var13_9 != 0) break block43;
                                                var58_35 = var20_8;
                                                var61_36 = var58_35.extraTooltips;
                                                v0 = (int)((Boolean)var61_36.booleanSetting_4.getValue()).booleanValue();
                                            }
                                            if (var13_9 == 0) break block44;
                                            if (v0 == 0) break block45;
                                            var64_37 = var20_8;
                                            var67_38 = var64_37.extraTooltips;
                                            v0 = (int)((Boolean)var67_38.booleanSetting_13.getValue()).booleanValue();
                                            if (var13_9 == 0) break block44;
                                            if (v0 == 0) break block45;
                                            var70_39 = var20_8;
                                            v0 = (int)ItemStackUtil3.plainSite_1287(var70_39.extraTooltips, var1_1, this, var18_15, var17_14, 332849185782234570L, var11_7);
                                            if (var13_9 == 0) break block44;
                                            if (v0 != 0 && var13_9 != 0) break block43;
                                        }
                                        var34_24 = var17_14;
                                        var33_23 = var18_15;
                                        var32_22 = this;
                                        var31_21 = var1_1;
                                        var31_21.method_51427((ItemStack)var32_22, var33_23, var34_24);
                                        var42_30 = null;
                                        var41_29 = var17_14;
                                        var40_28 = var18_15;
                                        var39_27 = this;
                                        var38_26 = Globals.Minecraft.font;
                                        var37_25 = var31_21;
                                        var37_25.method_51432(var38_26, (ItemStack)var39_27, var40_28, var41_29, (String)var42_30);
                                        var73_40 = var20_8;
                                        var76_41 = var73_40.extraTooltips;
                                        v0 = (int)((Boolean)var76_41.booleanSetting_14.getValue()).booleanValue();
                                    }
                                    if (var13_9 == 0) continue;
                                    if (v0 != 0) {
                                        var79_42 = var20_8;
                                        var82_43 = var79_42.extraTooltips;
                                        v0 = (int)((Boolean)var82_43.booleanSetting_10.getValue()).booleanValue();
                                        if (var13_9 == 0) continue;
                                        if (v0 != 0) {
                                            var45_31 = this;
                                            var48_32 = ((ItemStack)var45_31).method_7909();
                                            v0 = Block.method_9503((Item)var48_32) instanceof ShulkerBoxBlock;
                                            if (var13_9 == 0) continue;
                                            if (v0 != 0) {
                                                var85_44 = var20_8;
                                                var92_49 = var17_14;
                                                var91_48 = var18_15;
                                                var90_47 = var1_1;
                                                var89_46 = this;
                                                var88_45 = var85_44.extraTooltips;
                                                var88_45.doclass_1799((ItemStack)var89_46, var90_47, var91_48, var92_49);
                                            }
                                        }
                                    }
                                }
                                v0 = ++var16_13;
                            }
                            var2_2.popMatrix();
                            if (var13_9 == 0) break block46;
                            if (var14_11 == null) break block47;
                            var51_50 = var14_11;
                            v1 = ((ItemStack)var51_50).method_7960();
                        }
                        if (var13_9 == 0) break block48;
                        if (v1 != 0) break block47;
                        var95_51 = var20_8;
                        v4 = var95_51.extraTooltips;
                        if (var13_9 == 0) break block49;
                        var98_52 = v4;
                        v1 = var98_52.boolValue_1;
                    }
                    if (v1 == 0) {
                        var101_53 = var20_8;
                        var105_54 = 3 >> 1;
                        var104_55 = var101_53.extraTooltips;
                        var104_55.boolValue_1 = var105_54;
                        var108_56 = var101_53;
                        var112_57 = var14_11;
                        var111_58 = var108_56.extraTooltips;
                        var111_58.class_1799_1 = var112_57;
                        var2_2.pushMatrix();
                        var2_2.translate(0.0f, 0.0f);
                        var115_59 = var20_8;
                        ItemStackUtil3.plainSite_1288(var115_59.extraTooltips, var1_1, var14_11, (int)(var3_3 + var7_5), (int)(var5_4 + var9_6), 331300659602264926L, var11_7);
                        var2_2.popMatrix();
                        var118_60 = var20_8;
                        var122_61 = 3 ^ 3;
                        var121_62 = var118_60.extraTooltips;
                        var121_62.boolValue_1 = var122_61;
                    }
                }
                var125_63 = var20_8;
                v4 = var125_63.extraTooltips;
            }
            var129_64 = null;
            var128_65 = v4;
            var128_65.class_1799_1 = var129_64;
        }
    }

    public int method_32661(Font object) {
        long l = longValue ^ 0x409B3E440BF5L;
        ItemStackUtil3 itemStackUtil3 = itemStackUtil32;
        ItemStackUtil3 itemStackUtil32 = object;
        object = itemStackUtil3;
        return (int)(66.0f * ((VoidUtil8)object).method()) + (4 ^ 5);
    }

    public int method_32664(Font object) {
        long l = longValue ^ 0x2F40A7644CC8L;
        ItemStackUtil3 itemStackUtil3 = itemStackUtil32;
        ItemStackUtil3 itemStackUtil32 = object;
        object = itemStackUtil3;
        return (int)(176.0f * ((VoidUtil8)object).method());
    }

    public int getInt_71() {
        long l = longValue ^ 0x63D9E1626383L;
        return Color.WHITE.getRGB();
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ItemStackUtil3(ExtraTooltips extraTooltips, Predicate object) {
        ItemStackUtil3 itemStackUtil3 = object2;
        Object object2 = object;
        object = itemStackUtil3;
        ((ItemStackUtil3)object).extraTooltips = extraTooltips;
        ((VoidUtil8)object)((Predicate<ItemStack>)object2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                ItemStackUtil3.longValue = VectorUtil.calcUtil3_2(-8765378950469885126L, -6702184237005453141L, MethodHandles.lookup().lookupClass()).calcLong_10(160735644236600L);
                ItemStackUtil3.listOfObject = new Object[70];
                ItemStackUtil3.listOfString = new String[70];
                ItemStackUtil3.doVoid_592();
                ItemStackUtil3.map = new HashMap<K, V>(13);
                var0 = ItemStackUtil3.longValue ^ 23202616037684L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[14];
                var5_4 = 0;
                var6_5 = "\u00d5\u001a\u00ben\u00fcj\u00d0\u00ce\u00c15m\u00ad\u00d7\u00e9OmF\u00b1R\u0083i\np)\u0082cc\u00d4\u00ce\u0004~?\u00ed\u0086\u00ea\u00bbi\u001c\u0093\u0091\u00cd\u0096x\u0015C\u00c8Bmj\u008b&\u00a25\u0019\t\u0000\u0016\u001bn\u00ef\u00c1\u009f\u00de\u00cc\u0013\u00b3\u001dR\u00d72\u00ee\n\u00b1\u00daV\u0096\u009c\u0087\u00ea]M\u0088\u00f3E\u0016\u00c85\u0093\u0014\u00aab\u009am\u00e7\u00ba/";
                var7_6 = "\u00d5\u001a\u00ben\u00fcj\u00d0\u00ce\u00c15m\u00ad\u00d7\u00e9OmF\u00b1R\u0083i\np)\u0082cc\u00d4\u00ce\u0004~?\u00ed\u0086\u00ea\u00bbi\u001c\u0093\u0091\u00cd\u0096x\u0015C\u00c8Bmj\u008b&\u00a25\u0019\t\u0000\u0016\u001bn\u00ef\u00c1\u009f\u00de\u00cc\u0013\u00b3\u001dR\u00d72\u00ee\n\u00b1\u00daV\u0096\u009c\u0087\u00ea]M\u0088\u00f3E\u0016\u00c85\u0093\u0014\u00aab\u009am\u00e7\u00ba/".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "B\u00a1|?\u0094\u00813\u0099\u00ad\u00fd\u009d\u009f\u00cd\u0004\u0082\"";
                    var7_6 = "B\u00a1|?\u0094\u00813\u0099\u00ad\u00fd\u009d\u009f\u00cd\u0004\u0082\"".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        ItemStackUtil3.listOfLong = var8_3;
        ItemStackUtil3.listOfInteger = new Integer[14];
        ItemStackUtil3.listOfString[1] = "java/lang/Float";
        ItemStackUtil3.listOfString[3] = "java/lang/Integer";
        ItemStackUtil3.listOfString[13] = "java/lang/Double";
        ItemStackUtil3.listOfString[14] = "java/lang/Boolean";
        ItemStackUtil3.listOfString[18] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_272(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_697(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A29;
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
            ItemStackUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_698(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ItemStackUtil3.calcInt_697(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_779(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_699(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 59;
            case 2 -> 15;
            case 3 -> 55;
            case 4 -> 4;
            case 5 -> 5;
            case 6 -> 25;
            case 7 -> 57;
            case 8 -> 8;
            case 9 -> 13;
            case 10 -> 7;
            case 11 -> 58;
            case 12 -> 2;
            case 13 -> 22;
            case 14 -> 31;
            case 15 -> 1;
            case 16 -> 43;
            case 17 -> 40;
            case 18 -> 56;
            case 19 -> 49;
            case 20 -> 39;
            case 21 -> 54;
            case 22 -> 27;
            case 23 -> 28;
            case 24 -> 53;
            case 25 -> 29;
            case 26 -> 14;
            case 27 -> 16;
            case 28 -> 19;
            case 29 -> 37;
            case 30 -> 0;
            case 31 -> 34;
            case 32 -> 61;
            case 33 -> 9;
            case 34 -> 33;
            case 35 -> 23;
            case 36 -> 10;
            case 37 -> 46;
            case 38 -> 62;
            case 39 -> 51;
            case 40 -> 42;
            case 41 -> 48;
            case 42 -> 38;
            case 43 -> 17;
            case 44 -> 3;
            case 45 -> 6;
            case 46 -> 24;
            case 47 -> 30;
            case 48 -> 47;
            case 49 -> 50;
            case 50 -> 18;
            case 51 -> 36;
            case 52 -> 60;
            case 53 -> 21;
            case 54 -> 26;
            case 55 -> 44;
            case 56 -> 52;
            case 57 -> 41;
            case 58 -> 32;
            case 59 -> 12;
            case 60 -> 35;
            case 61 -> 63;
            case 62 -> 11;
            default -> 45;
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
        ItemStackUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_592() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "_\u0015\u0007)u6C\u000f\u0005uo\"S\fNdk*U\t\u0014)n.@\u000bN\u037b";
        objectArray[1] = Float.TYPE;
        ItemStackUtil3.listOfString[1] = "java/lang/Float";
        objectArray[2] = "rUh\u0010X\u0006o@02\u0019\u000bwF";
        objectArray[3] = Integer.TYPE;
        ItemStackUtil3.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\u0017*\u0017P\u0014N\u000b0\u0015\f\u000eZ\u001b3^\u001d\nR\u001d6\u0004P\u000fV\b4^\u0493";
        objectArray[5] = "RdJ\u001b\u0000\rN~HG\u001a\u0019^}\u0003V\u001d\nX8^P\u0006\fTxJ\u001b0\u0017RzHT\u001c+XbY\\\u001c\u001f";
        objectArray[6] = "C\u000e\u0018i\u0006{_\u0014\u001a5\u001coO\u0017Q$\u0018gI\u0012\u000bi\u001dc\\\u0010Q\u01b0";
        objectArray[7] = "\u001f\u001aWw]q\u0001\u0012M8?m\u0006\u000f";
        objectArray[8] = "@h8/X0BvqLS+]s'2JmII+`Q4";
        objectArray[9] = "\\W<\u00041z@M>X+nPNuI,}V\u000b(O7{ZK<\u0004\u0010jGQ2D$";
        objectArray[10] = "I< 8T&B31w5(I85-";
        objectArray[11] = "R\u0018KcW\u0011R\u0018\\?[\u001eHS\\![\u000bO\"\u000ez\u0003A";
        objectArray[12] = "Dn\u001f`~HDn\b<rG^%\b\"rRYTX}!";
        objectArray[13] = Double.TYPE;
        ItemStackUtil3.listOfString[13] = "java/lang/Double";
        objectArray[14] = Boolean.TYPE;
        ItemStackUtil3.listOfString[14] = "java/lang/Boolean";
        objectArray[15] = "\u0011\u000b3Nw0\u001a\u0004\"\u0001\u001b3\u0014\u0006 N7";
        objectArray[16] = "!+qk\"I(%r\"aD.%f |Bl4u5*J+*yk\u001dC, y7\u001fO2!p,!C";
        objectArray[17] = "\f\u0016N@:\u001d\f\u0016Y\u001c6\u0012\u0016]Y\u00026\u0007\u0011,\bWaD";
        objectArray[18] = Void.TYPE;
        ItemStackUtil3.listOfString[18] = "java/lang/Void";
        objectArray[19] = "\f2\u000e}PC\f2\u0019!\\L\u0016y\u0019?\\Y\u0011\bIb\r";
        objectArray[20] = "\tcoE\u001c\u007f\tcx\u0019\u0010p\u0013(x\u0007\u0010e\u0014Y(YF";
        objectArray[21] = "0-VHP\u00100-A\u0014\\\u001f*fA\n\\\n-\u0017\u0013Q\u0004K";
        objectArray[22] = "\u0012m\u001b[vm\u0019b\n\u0014\u000bu\ne\u0003]";
        objectArray[23] = "o\b\u0013\u001f%vo\b\u0004C)yuC\u0004])lr2S\u0007}";
        objectArray[24] = "O\t`\u007f\u0019AO\tw#\u0015NUBw=\u0015[R3%aC\u0011\u0018";
        objectArray[25] = "K9\u0011Pd4K9\u0006\fh;Qr\u0006\u0012h.V\u0003TK8";
        objectArray[26] = "9_\u000b\u0011\u000eH9_\u001cM\u0002G#\u0014\u001cS\u0002R$eM\rW\u0019";
        objectArray[27] = "\u001fA4T3k\u001d_}78p\u0002Z+I!6\u0016";
        objectArray[28] = "(\u0017W\u0013&x4\rUO<l$\u000e\u001e^8d\"\u000bD\u0013=`7\t\u001e\u025e";
        objectArray[29] = "\u0006S\u0001*%Z\u001aI\u0003v?N\nJHg;F\fO\u0012*6_\u0000\u000f!h8M\bM\u0015";
        objectArray[30] = "U.\t\u001c;RW>\u0006@Q\u0095og\u001b\u0016j\u0002\u0015\"\u0007O<";
        objectArray[31] = "\u001dNc[}DH\u001aj\u0014\u0018\u0548!B!JeR\u0011\u001c}Jh+";
        objectArray[32] = "js[$:Z?'Rk_\u0097VxO0\"\u00054!B1c5";
        objectArray[33] = "\flQH\u0012{Xo\u001aC,}U-fNP\u007fS%#\u0019\u0015w]k]M\u0016<VU";
        objectArray[34] = "'V/6V\u0005r\u0002&y3\u04a6\u001b]%$\t\u0000$_5+U";
        objectArray[35] = "I>\nr.z\nd\u0000|Uy\u001a'd~1k\u001a[\u0005{*g\u0011$Gq*.w";
        objectArray[36] = "\u001e,\u001a'\u001d\u001f\u001c<\u0015{w\u0125$e\b-LO^ \u0014t\u001a";
        objectArray[37] = "qkaq\u0017m/7a|n&-#m\fT1(,0n\r<)m\u0000";
        objectArray[38] = "Y\u001a\u0014M\u00154[\n\u001b\u0011\u007f\u04c4cXJ\u001a\u001az\u0006R\u0010\u000bG";
        objectArray[39] = "qx`_\u0002|sho\u0003h\u0135K:}\t\u0006.\"a>\u0002\u000eC{6o\u0000\u0019&ql~]hr 7o\u001eR(p69eY(vgy_\u0003xw1\u0002\f\u000182xs\u0007R(s\n";
        objectArray[40] = "=C\u0000ov ?S\u000f3\u001c\u02f5\u0007\n\u0012e'p}O\u000e<q";
        objectArray[41] = "_<$5PuR-/15cQ4q9\\oh:q)X\t_:n-GxTi~l5";
        objectArray[42] = "$-K\u0011z\u0001\u007fn@\u0019\u0017\ry.G\u0018{?)h\u0018G)h~<F\u0005}\u0014r\"X\u0011\u0017\u0002omMO'\u0011+7A\u007f-\u0004p/\u0017\u001dt\tqn'E{\fibE\u001cv\r(R\u001d\u0013s\u0015$0D\u001erT\u0014hK\u001bjXv1F\u001a+h\u007f1]C*\u0003n)\u0017D\u0017";
        objectArray[43] = "[gU<q#Q=Da\u0000#\u0006'X>l\u0011Tj\u0004f\u0000|\u0007?Eib%\n>\u0004Y";
        objectArray[44] = "/B\b\r\u001b\u007f?^\u0016\u000fph\"H\u0014\u0003'?|\u001aJo\u001dk>T\b\u0016\r8(\u0015";
        objectArray[45] = "NX|\rL=LHsQ&\u01fet\u0011n\u0007\u001dm\u000eTr^K";
        objectArray[46] = "`K_\\'\u0012j\u0011N\u0001V\u0012=\u000bR^: oF\n\bV\u001a*\t\r[8\t1\u001cL9";
        objectArray[47] = "j#qIji1`zA\u0007e7 }@kWge!\u001c=\u000071`V\u007fy'bv\u0017\u00070f1xVb:< %'=l>!-Eda?`\u001d\u001dkd'l\u007fDfef\\sD8i>bm\u0017u0Z7~];=1&f\u0017<\u0000";
        objectArray[48] = "D`0y^K\u0013roG\u04f9uNcd:\u0004\u0017\u0017ne{4";
        objectArray[49] = "W\u001b\u0005^YJU\u000b\n\u00023\u0117m\u0000\u000e\u001fJ\u0007\u001c\u000b]\u000f\u000b";
        objectArray[50] = "[\u001e<D\\NZ\n3LmKT\u0001&X:\u0018\tV|\u0004mONS(\u0004]\\\n\t$";
        objectArray[51] = "K_\u001894a\u0000\u0018\u00182\u000eQ2ct\u0013\u000e7\u000f\u0012Oda|H\u0012D";
        objectArray[52] = "\\t3)m\n\u001733\"W\n\buY\u0001\u001de_eg3g\u0007\u0006hfrW";
        objectArray[53] = "L2\u00048~i\u0017q\u000f0\u0013e\u00111\b1\u007fWAtTl,\u0000Lq\u00053beF+\u0014n\u0013:\u0010)\u0015fqc\u001d(TV)l\u00180X4pa\u0019qh=pz@p\u0003,h0GM";
        objectArray[54] = "||\u0001!>\u001df?^n@\u0013}(U?\u0017@\"u\u0001h@\u0017r$K9<\u001bl:_";
        objectArray[55] = "}\u0000<03I(T5\u007fVLAQ$*;OyP|?;&!Q.-?\u001e \t;-V";
        objectArray[56] = "\u0014J=~HGJ\u0016=s1\u0018D\f\\9]\u0013T@>`P\u0012\u0015pcoN\u0006O\u000f!eNO)";
        objectArray[57] = ";\tgr\u0015&9\u0019h.\u007f\u029f\u0001Kz$\u0011th\u00109/\u0019\u00191Gh-\u000e|;\u001dyp\u007f#m\u001fxx\u001dz`\u001e9HEue\u00065*\u001cxdG\u0005#\u001cc=Fn2\u0004):{";
        objectArray[58] = "!4z\u0011KV!8l\u00020\\-xw\u001b\\nq9/G0T:z(\u001e^G!oi|Q\t-il\u0013Q\u0005;z\u0017";
        objectArray[59] = "\u007f\u007fW>\b@u%Fcy@\"?Z<\u0015rpr\u0004cyL&8C)\bGu(\u0002[";
        objectArray[60] = "\u0000\f/|j\u0013\u0002\u001c  \u0000\u054e:E=v;C@\u0000!/m";
        objectArray[61] = "@Jc\u0019m\\\u0014I(\u0012SY\u0015\u001au\u001bS\u001b\u0017B/\f=D\u0004K~vjKOMk\u00185XF\u001c\u0011\u0017)M\u001a\u0018v\u0010(\u001b\u001fs";
        objectArray[62] = "\u0017\\e\u000e6n\u0015LjR\\\u020f-\u001e;Y9 H\u0014aHdQ\u001dQkZ18F\u0012`R\\kAJz\u0004>2LK;4f=IS7V?0H\u0012\u0007_?+\u0011\u0013lN'a\u0016.";
        objectArray[63] = "f<;\u0000V32?p\u000bh1\"l/\u0014\f$$hIV\u0001|f\u007f'\t\u0012u7\u0005p\u0006Ys\"k/\u0015P\"Xd3\u0000\f&?c2V\tM";
        objectArray[64] = "\u007f\u001e\u0003\u0017f\u0015uD\u0012J\u0017\u0015\"^\u000e\u0015{'p\u0013UC\u0017J#F\u0013Bu\u0013.GRr|\u00135\u001eS\u0019m\u000b\u007f\u0019n";
        objectArray[65] = "|\u001a\u0016\u0019FG\u007f\rPC \u0169\u001e\u0016PFJ\b.\u0005\u0014\u001cF";
        objectArray[66] = "']\b\u001c.Fs^C\u0017\u0010@d\u001f\u001a6yDc\u0005\ns.\u0001k\u000bD\rz\u0002 \u0000z";
        objectArray[67] = "\u0012na8\u0002<E|>\u0006\u040f\u0002\u001bh`8\u0012lD{iih";
        objectArray[68] = "\u001bjz\"gD\u00027*2YN\u0013\u0007}+!I\u0013~m7?K";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "0\u0003r}4Uk@yuYYm\u0000~t5k:A$\"`<j\u0012\u007fi3@f\fa}YV{Ct#iE?\u0019x\u0013cPd\u0001.q:]e@\u001e)5X}L|p8Y<|'zh\u0002z\u0012xiaS\u0000Ew\"gFn\u001ad+6<:\u0010zni^c\u001d{/Y\u0006l\u0018c#;_a\u0019\"\u0013cPd\u0001.q:]e@\u001e)5X}L|p8Y<|$\u007f=A0\u001e}r<\u0000\u0000\u0017}ie\u0001k\u0006e#b<";
    }

    private static Class calcClass_521(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStackUtil3.calcInt_699(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStackUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1563(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1564(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1565(long l, long l2) {
        int n = ItemStackUtil3.calcInt_699(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStackUtil3.calcClass_521(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStackUtil3.calcClass_521(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStackUtil3.calcField_1563(clazz3, string2, clazz2)) != null) {
                    ItemStackUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStackUtil3.calcField_1564(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStackUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStackUtil3.calcClass_521(750177235226736L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1563(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1564(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1565(long l, long l2) {
        int n = ItemStackUtil3.calcInt_699(l, l2);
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
                clazz3 = ItemStackUtil3.calcClass_521(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStackUtil3.calcClass_521(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStackUtil3.calcMethod_1563(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStackUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStackUtil3.calcClass_521(750177235226736L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStackUtil3.calcMethod_1564(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStackUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStackUtil3.calcClass_521(750177235226736L, 0L);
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

    private static MethodHandle calcMethodHandle_521(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c7' || c == '\u00f9' || c == '\u00da' || c == '\u00fd') {
                field = ItemStackUtil3.calcField_1565(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00da' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStackUtil3.calcMethod_1565(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_693(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStackUtil3.calcMethodHandle_521(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_780(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_1287_init() {
        return ItemStackUtil3.calcCallSite_780(MethodHandles.lookup(), "E", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_1287(Object object, Object object2, Object object3, double d, double d2, long l, long l2) {
        return ((ExtraTooltips)object).calcBool_139((GuiGraphics)object2, (ItemStack)object3, d, d2);
    }

    private static /* synthetic */ CallSite plainSite_1288_init() {
        return ItemStackUtil3.calcCallSite_780(MethodHandles.lookup(), "E", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V", null));
    }

    private static /* synthetic */ void plainSite_1288(Object object, Object object2, Object object3, int n, int n2, long l, long l2) {
        ((ExtraTooltips)object).doclass_332_13((GuiGraphics)object2, (ItemStack)object3, n, n2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStackUtil3.class, "calcInt_698", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ItemStackUtil3.class, "calcObject_693", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

