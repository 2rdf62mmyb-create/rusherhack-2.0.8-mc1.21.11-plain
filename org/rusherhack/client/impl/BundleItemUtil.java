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
import java.util.HashMap;
import java.util.Map;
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
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.network.protocol.Packet;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.item.BundleItem;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSelectBundleItemPacket;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.ItemStackUtil3;
import org.rusherhack.client.impl.ShulkerBoxBlockUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class BundleItemUtil
extends ItemStackUtil3 {
    public final /* synthetic */ ExtraTooltips extraTooltips;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_809;
    private static /* synthetic */ CallSite siteCS_810;

    public BundleItemUtil(ExtraTooltips object) {
        BundleItemUtil bundleItemUtil = object2;
        Object object2 = object;
        object = bundleItemUtil;
        Object object3 = ((BundleItemUtil)object).extraTooltips = object2;
        ((ItemStackUtil3)object)((ExtraTooltips)object3, arg_0 -> BundleItemUtil.lambda$new$0((ExtraTooltips)object3, arg_0));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ boolean lambda$new$0(ExtraTooltips extraTooltips, ItemStack object) {
        ExtraTooltips extraTooltips2;
        long l = longValue ^ 0x4C6AA214D92BL;
        int n = VoidUtil8.getInt_79();
        ExtraTooltips extraTooltips3 = extraTooltips;
        extraTooltips = object;
        ExtraTooltips extraTooltips4 = extraTooltips2 = extraTooltips3;
        boolean bl = (Boolean)extraTooltips4.booleanSetting_12.getValue();
        if (n == 0) return bl;
        if (!bl) return false;
        ExtraTooltips extraTooltips5 = extraTooltips;
        bl = ((ItemStack)extraTooltips5).method_7909() instanceof BundleItem;
        if (n == 0) return bl;
        if (!bl) return false;
        return (2 ^ 3) != 0;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public int method_32661(Font var1_2) {
        var2_3 = BundleItemUtil.longValue ^ 101939140371675L;
        v0 = this;
        this = var1_2;
        var1_2 = v0;
        this = var1_2.getclass_2371();
        var4_4 = VoidUtil8.getInt_79();
        8947148632742731558L ^ var2_3;
        v1 = this.size() / 9;
        4891882391087931840L ^ var2_3;
        v2 = this.size() % 9;
        if (var4_4 == 0) ** GOTO lbl28
        if (v2 == 0) {
            v3 = 3 ^ 3;
        } else {
            v2 = 1;
lbl28:
            // 2 sources

            v3 = v2;
        }
        var0_1 = Math.max(5 >> 2, v1 + v3);
        7648982724665692096L ^ var2_3;
        5150904707873883662L ^ var2_3;
        return 13 + 18 * var0_1;
    }

    public NonNullList<ItemStack> getclass_2371() {
        BundleItemUtil bundleItemUtil;
        long l = longValue ^ 0x36178E2F1710L;
        BundleItemUtil bundleItemUtil2 = bundleItemUtil = this;
        BundleContents class_92762 = BundleContents.EMPTY;
        DataComponentType class_93312 = DataComponents.BUNDLE_CONTENTS;
        ItemStack class_17992 = ((VoidUtil8)bundleItemUtil2).getclass_1799();
        BundleContents class_92763 = (BundleContents)((DataComponentHolder)class_17992).method_58695(class_93312, (Object)class_92762);
        NonNullList class_23712 = NonNullList.method_10213((int)class_92763.method_57426(), (Object)ItemStack.EMPTY);
        int n = 3 ^ 3;
        BundleContents class_92764 = class_92763;
        Object object = this = class_92764.method_57421().iterator();
        while (object.hasNext()) {
            ItemStack class_17993 = (ItemStack)this.next();
            object = this;
            class_23712.set(n, (Object)class_17993);
            ++n;
        }
        return class_23712;
    }

    @Override
    public int getInt_71() {
        long l = longValue ^ 0x4BDCA00D64C9L;
        BundleItemUtil bundleItemUtil = this;
        ExtraTooltips extraTooltips = bundleItemUtil.extraTooltips;
        return extraTooltips.colorSetting_2.getValueRGB();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void method(GuiGraphics var1_3, Matrix3x2fStack var2_4, double var3_5, double var5_6, double var7_7, double var9_8) {
        block46: {
            block47: {
                block37: {
                    block45: {
                        block36: {
                            var11_9 = BundleItemUtil.longValue ^ 50175785252772L;
                            var17_10 = this;
                            var7_7 -= var3_5;
                            var9_8 -= var5_6;
                            var13_11 = VoidUtil8.getInt_79();
                            var2_4.pushMatrix();
                            var2_4.translate((float)var3_5, (float)var5_6);
                            var2_4.scale(var17_10.method(), var17_10.method());
                            var14_12 = var17_10.getclass_2371();
                            4891758057766515391L ^ var11_9;
                            v0 = var14_12.size() / 9;
                            4891758057766515391L ^ var11_9;
                            v1 = var14_12.size() % 9;
                            if (var13_11 == 0) ** GOTO lbl34
                            if (v1 == 0) {
                                v2 = 5 >> 3;
                            } else {
                                v1 = 1;
lbl34:
                                // 2 sources

                                v2 = v1;
                            }
                            var15_13 = Math.max(3 & 5, v0 + v2);
                            if (ShulkerBoxBlockUtil.Identifier != null) {
                                var16_14 = var17_10.getInt_71();
                                4382064513417475201L ^ var11_9;
                                2846051424964129222L ^ var11_9;
                                6914855738733096299L ^ var11_9;
                                var1_3.method_25291(RenderPipelines.GUI_TEXTURED, ShulkerBoxBlockUtil.Identifier, 3 >> 2, 3 & 4, 0.0f, 0.0f, 176, 6, 176, 66, var16_14);
                                5535115570200485645L ^ var11_9;
                                var0_1 = 6;
                                v3 = var18_16 = 5 >> 3;
                                while (v3 < var15_13) {
                                    v4 = var0_1;
                                    676637640694594511L ^ var11_9;
                                    3185018987312019768L ^ var11_9;
                                    9060809336296691309L ^ var11_9;
                                    v5 = 2 ^ 3;
                                    var0_1 += 18;
                                    var1_3.method_25291(RenderPipelines.GUI_TEXTURED, ShulkerBoxBlockUtil.Identifier, 3 ^ 3, v4, 0.0f, 6.0f, 176, 18, 176, 66, var16_14);
                                    ++var18_16;
                                    if (var13_11 != 0) {
                                        v3 = var18_16;
                                        continue;
                                    }
                                    break block36;
                                }
                                5535115570200485645L ^ var11_9;
                                3185018987312019768L ^ var11_9;
                                9060809336296691309L ^ var11_9;
                                var1_3.method_25291(RenderPipelines.GUI_TEXTURED, ShulkerBoxBlockUtil.Identifier, 2 & 5, var0_1, 0.0f, 60.0f, 176, 6, 176, 66, var16_14);
                            }
                        }
                        var16_15 = null;
                        v6 = var0_2 = 3 ^ 3;
                        while (v6 < var14_12.size()) {
                            block42: {
                                block43: {
                                    block44: {
                                        block41: {
                                            block39: {
                                                block40: {
                                                    block38: {
                                                        4891758057766515391L ^ var11_9;
                                                        var18_16 = var0_2 / 9;
                                                        4891758057766515391L ^ var11_9;
                                                        676637640694594511L ^ var11_9;
                                                        7404241617303607539L ^ var11_9;
                                                        var15_13 = var0_2 % 9 * 18 + 8;
                                                        676637640694594511L ^ var11_9;
                                                        6853626063957773851L ^ var11_9;
                                                        var19_17 = var18_16 * 18 + 7;
                                                        v7 = (int)var7_7;
                                                        if (var13_11 == 0) break block37;
                                                        v8 = var15_13 - (3 >> 1);
                                                        if (var13_11 == 0) break block38;
                                                        if (v7 < v8) ** GOTO lbl-1000
                                                        v9 = (int)var7_7;
                                                        4508396261781414128L ^ var11_9;
                                                        v8 = var15_13 + 16;
                                                        if (var13_11 == 0) break block38;
                                                        if (v9 > v8) ** GOTO lbl-1000
                                                        v9 = (int)var9_8;
                                                        v8 = var19_17 - (2 ^ 3);
                                                        if (var13_11 != 0) {
                                                            if (v9 >= v8) {
                                                                v9 = (int)var9_8;
                                                                2461897281578611109L ^ var11_9;
                                                                v8 = var19_17 + 16;
                                                                if (var13_11 != 0) {
                                                                    ** if (v9 > v8) goto lbl-1000
lbl-1000:
                                                                    // 1 sources

                                                                    {
                                                                        v9 = 3 >> 1;
                                                                        ** GOTO lbl201
                                                                    }
                                                                } else {
                                                                    ** GOTO lbl196
                                                                }
                                                            } else {
                                                                ** GOTO lbl195
                                                            }
                                                        }
                                                        break block38;
lbl195:
                                                        // 2 sources

                                                        ** GOTO lbl-1000
lbl196:
                                                        // 2 sources

                                                        break block38;
lbl-1000:
                                                        // 4 sources

                                                        {
                                                            v9 = 0;
                                                            v8 = 1;
                                                        }
                                                    }
                                                    var20_18 = v9;
                                                    var21_19 = (ItemStack)var14_12.get(var0_2);
                                                    v6 = var20_18;
                                                    if (var13_11 != 0) {
                                                        if (v6 != 0) {
                                                            var22_20 = var17_10;
                                                            v10 = ((VoidUtil8)var22_20).getclass_1799();
                                                            if (var13_11 != 0) {
                                                                var25_21 = v10;
                                                                if (BundleItem.method_61643((ItemStack)var25_21) != var0_2) {
                                                                    var28_22 = var17_10;
                                                                    var32_24 = var0_2;
                                                                    var31_23 = ((VoidUtil8)var28_22).getclass_1799();
                                                                    BundleItem.method_61637((ItemStack)var31_23, (int)var32_24);
                                                                    var35_25 = Globals.Minecraft;
                                                                    var38_26 = var35_25.player;
                                                                    var76_45 = var17_10;
                                                                    var79_46 = var76_45.extraTooltips;
                                                                    var42_28 = new ServerboundSelectBundleItemPacket(var79_46.Slot.index, var0_2);
                                                                    var41_27 = var38_26.connection;
                                                                    ((ClientCommonPacketListenerImpl)var41_27).method_52787((Packet)var42_28);
                                                                }
                                                                v10 = var21_19;
                                                            }
                                                            var16_15 = v10;
                                                            8793945750200967587L ^ var11_9;
                                                            4109620979189817458L ^ var11_9;
                                                            var1_3.method_52706(RenderPipelines.GUI_TEXTURED, AbstractContainerScreen.SLOT_HIGHLIGHT_BACK_SPRITE, var15_13 - 4, var19_17 - 4, 24, 24);
                                                        }
                                                        var82_47 = var17_10;
                                                        var85_48 = var82_47.extraTooltips;
                                                        v6 = (int)((Boolean)var85_48.booleanSetting_8.getValue()).booleanValue();
                                                    }
                                                    if (var13_11 == 0) break block39;
                                                    if (v6 == 0) break block40;
                                                    var45_29 = var21_19;
                                                    v6 = var45_29.method_7947();
                                                    if (var13_11 == 0) break block39;
                                                    if (v6 == 0) {
                                                        2914336539966922643L ^ var11_9;
                                                        var49_31 = 69;
                                                        var48_30 = var21_19;
                                                        var48_30.method_7939(var49_31);
                                                    }
                                                }
                                                var52_32 = var21_19;
                                                v6 = (int)var52_32.method_7960();
                                            }
                                            if (var13_11 == 0) break block41;
                                            if (v6 != 0 && var13_11 != 0) break block42;
                                            var88_49 = var17_10;
                                            var91_50 = var88_49.extraTooltips;
                                            v6 = (int)((Boolean)var91_50.booleanSetting_4.getValue()).booleanValue();
                                        }
                                        if (var13_11 == 0) break block43;
                                        if (v6 == 0) break block44;
                                        var94_51 = var17_10;
                                        var97_52 = var94_51.extraTooltips;
                                        v6 = (int)((Boolean)var97_52.booleanSetting_13.getValue()).booleanValue();
                                        if (var13_11 == 0) break block43;
                                        if (v6 == 0) break block44;
                                        var100_53 = var17_10;
                                        v6 = (int)BundleItemUtil.plainSite_809(var100_53.extraTooltips, var1_3, var21_19, var15_13, var19_17, 326095145794556113L, var11_9);
                                        if (var13_11 == 0) break block43;
                                        if (v6 != 0 && var13_11 != 0) break block42;
                                    }
                                    var58_36 = var19_17;
                                    var57_35 = var15_13;
                                    var56_34 = var21_19;
                                    var55_33 = var1_3;
                                    var55_33.method_51427(var56_34, var57_35, var58_36);
                                    var66_42 = null;
                                    var65_41 = var19_17;
                                    var64_40 = var15_13;
                                    var63_39 = var21_19;
                                    var62_38 = Globals.Minecraft.font;
                                    var61_37 = var55_33;
                                    var61_37.method_51432(var62_38, var63_39, var64_40, var65_41, (String)var66_42);
                                    var103_54 = var17_10;
                                    var106_55 = var103_54.extraTooltips;
                                    v6 = (int)((Boolean)var106_55.booleanSetting_14.getValue()).booleanValue();
                                }
                                if (var13_11 == 0) continue;
                                if (v6 != 0) {
                                    var109_56 = var17_10;
                                    var112_57 = var109_56.extraTooltips;
                                    v6 = (int)((Boolean)var112_57.booleanSetting_10.getValue()).booleanValue();
                                    if (var13_11 == 0) continue;
                                    if (v6 != 0) {
                                        var69_43 = var21_19;
                                        var72_44 = var69_43.method_7909();
                                        v6 = Block.method_9503((Item)var72_44) instanceof ShulkerBoxBlock;
                                        if (var13_11 == 0) continue;
                                        if (v6 != 0) {
                                            var115_58 = var17_10;
                                            var122_63 = var19_17;
                                            var121_62 = var15_13;
                                            var120_61 = var1_3;
                                            var119_60 = var21_19;
                                            var118_59 = var115_58.extraTooltips;
                                            var118_59.doclass_1799(var119_60, var120_61, var121_62, var122_63);
                                        }
                                    }
                                }
                            }
                            v6 = ++var0_2;
                        }
                        var2_4.popMatrix();
                        v11 = var16_15;
                        if (var13_11 == 0) break block45;
                        if (v11 == null) break block46;
                        v11 = var16_15;
                    }
                    var75_64 = v11;
                    v7 = ((ItemStack)var75_64).method_7960();
                }
                if (var13_11 == 0) break block47;
                if (v7 != 0) break block46;
                var125_65 = var17_10;
                var128_66 = var125_65.extraTooltips;
                v7 = var128_66.boolValue_1;
            }
            if (v7 == 0) {
                var131_67 = var17_10;
                var135_68 = 3 & 5;
                var134_69 = var131_67.extraTooltips;
                var134_69.boolValue_1 = var135_68;
                var138_70 = var131_67;
                var142_71 = var16_15;
                var141_72 = var138_70.extraTooltips;
                var141_72.class_1799_1 = var142_71;
                var145_73 = var131_67;
                var149_74 = var16_15;
                var148_75 = var145_73.extraTooltips;
                var148_75.ItemStack = var149_74;
                var2_4.pushMatrix();
                var2_4.translate(0.0f, 0.0f);
                var152_76 = var17_10;
                BundleItemUtil.plainSite_810(var152_76.extraTooltips, var1_3, var16_15, (int)(var3_5 + var7_7), (int)(var5_6 + var9_8), 324527712840807270L, var11_9);
                var2_4.popMatrix();
                var155_77 = var17_10;
                var159_78 = null;
                var158_79 = var155_77.extraTooltips;
                var158_79.class_1799_1 = var159_78;
                var162_80 = var155_77;
                var166_81 = 3 >> 2;
                var165_82 = var162_80.extraTooltips;
                var165_82.boolValue_1 = var166_81;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                BundleItemUtil.longValue = VectorUtil.calcUtil3_2(-5602301023338405938L, -7314591571743096388L, MethodHandles.lookup().lookupClass()).calcLong_10(219374351729381L);
                BundleItemUtil.listOfObject = new Object[103];
                BundleItemUtil.listOfString = new String[103];
                BundleItemUtil.doVoid_732();
                BundleItemUtil.map = new HashMap<K, V>(13);
                var0 = BundleItemUtil.longValue ^ 43543168229347L;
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
                var8_3 = new long[18];
                var5_4 = 0;
                var6_5 = "\u0003\u0003\u00e39&A\u00c7\u00f6\u0013\u0002\u00ec/\u00a5\u008e\u00c4\u0003e\u00be\u0089B\u0084{g\u001b{J]\u00a8\u00ae\u0001{\u0096\u00a2\u001f\u007f\u00c6\u00ab\u00f9\u0015\u0011K\u00af5P\u00f5\u008dO\u00a0\u0001\u00f5\u00d0\u00ca\u00e7\u001a\u001f?-\u0087\u0006\b\u00fb\u00a8\u00c8\u00e9\u0086xu\u001bp\u0019=\u0099G\u00ea5\u000bW\u00e4N3\u00c1\u0011;\u00df=\u0011\u0019G\u00cb\u0090\u00fc\u0013\u00cb1\u0001d{\u00c4\u00b1A\u0012\u009a\u00f6\u0004\u0097\u00a9L\u001av5\u00a17W\u009c\u00ed\u0016M\u00a5\u00ce\u008c\u00e2\u00d1\u00a5\u00ea^za\u0091";
                var7_6 = "\u0003\u0003\u00e39&A\u00c7\u00f6\u0013\u0002\u00ec/\u00a5\u008e\u00c4\u0003e\u00be\u0089B\u0084{g\u001b{J]\u00a8\u00ae\u0001{\u0096\u00a2\u001f\u007f\u00c6\u00ab\u00f9\u0015\u0011K\u00af5P\u00f5\u008dO\u00a0\u0001\u00f5\u00d0\u00ca\u00e7\u001a\u001f?-\u0087\u0006\b\u00fb\u00a8\u00c8\u00e9\u0086xu\u001bp\u0019=\u0099G\u00ea5\u000bW\u00e4N3\u00c1\u0011;\u00df=\u0011\u0019G\u00cb\u0090\u00fc\u0013\u00cb1\u0001d{\u00c4\u00b1A\u0012\u009a\u00f6\u0004\u0097\u00a9L\u001av5\u00a17W\u009c\u00ed\u0016M\u00a5\u00ce\u008c\u00e2\u00d1\u00a5\u00ea^za\u0091".length();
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
                    var6_5 = "\u00b9\u0087RFIn4\u00b8\u001f\u00e3ji\u00d9\n>\u00bc";
                    var7_6 = "\u00b9\u0087RFIn4\u00b8\u001f\u00e3ji\u00d9\n>\u00bc".length();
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
        BundleItemUtil.listOfLong = var8_3;
        BundleItemUtil.listOfInteger = new Integer[18];
        BundleItemUtil.listOfString[1] = "java/lang/Integer";
        BundleItemUtil.listOfString[7] = "java/lang/Boolean";
        BundleItemUtil.listOfString[19] = "java/lang/Double";
        BundleItemUtil.listOfString[22] = "java/lang/Void";
        BundleItemUtil.listOfString[32] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_340(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_882(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x229E;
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
            BundleItemUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_883(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BundleItemUtil.calcInt_882(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_999(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_884(long l, long l2) {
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
            case 0 -> 33;
            case 1 -> 37;
            case 2 -> 28;
            case 3 -> 30;
            case 4 -> 8;
            case 5 -> 18;
            case 6 -> 39;
            case 7 -> 15;
            case 8 -> 16;
            case 9 -> 57;
            case 10 -> 13;
            case 11 -> 44;
            case 12 -> 21;
            case 13 -> 31;
            case 14 -> 63;
            case 15 -> 45;
            case 16 -> 40;
            case 17 -> 43;
            case 18 -> 3;
            case 19 -> 5;
            case 20 -> 54;
            case 21 -> 36;
            case 22 -> 42;
            case 23 -> 23;
            case 24 -> 6;
            case 25 -> 52;
            case 26 -> 38;
            case 27 -> 9;
            case 28 -> 59;
            case 29 -> 34;
            case 30 -> 12;
            case 31 -> 29;
            case 32 -> 51;
            case 33 -> 62;
            case 34 -> 4;
            case 35 -> 14;
            case 36 -> 0;
            case 37 -> 58;
            case 38 -> 19;
            case 39 -> 10;
            case 40 -> 56;
            case 41 -> 26;
            case 42 -> 35;
            case 43 -> 17;
            case 44 -> 60;
            case 45 -> 20;
            case 46 -> 22;
            case 47 -> 50;
            case 48 -> 55;
            case 49 -> 49;
            case 50 -> 1;
            case 51 -> 53;
            case 52 -> 11;
            case 53 -> 47;
            case 54 -> 25;
            case 55 -> 61;
            case 56 -> 7;
            case 57 -> 2;
            case 58 -> 24;
            case 59 -> 32;
            case 60 -> 41;
            case 61 -> 46;
            case 62 -> 27;
            default -> 48;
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
        BundleItemUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_732() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=aMA\u0004X!{O\u001d\u001eL1x\u0004\f\u001aD7}^A\u001f@\"\u007f\u0004\u0313";
        objectArray[1] = Integer.TYPE;
        BundleItemUtil.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "lV+jefpL)6\u007fr`Ob'xaf\n?!cgjJ+jDvwP%*p";
        objectArray[3] = "m,`\u0005\u0015Hf#qJtFm(u\u0010";
        objectArray[4] = "Z\u001exq[%F\u0004z-A1V\u00071<E9P\u0002kq@=E\u00001\u04b2";
        objectArray[5] = "9\u0000\u0011)I\u000e%\u001a\u0013uS\u001a5\u0019XdT\t3\\\u0005bO\u000f?\u001c\u0011)y\u00149\u001e\u0013fU(3\u0006\u0002nU\u001c";
        objectArray[6] = "dI^*4ooFOeXlaDM*t";
        objectArray[7] = Boolean.TYPE;
        BundleItemUtil.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "\u001d|c\u0011HT\u0001faMR@\u0011e*\\VH\u0017`p\u0011SL\u0002b*\u0292";
        objectArray[9] = "\u0001J\u0014)[\u0004\u0001J\u0003uW\u000b\u001b\u0001\u0003kW\u001e\u001cpQ2\u0007";
        objectArray[10] = "F\u0019b:~|F\u0019ufrs\\Ruxrf[#'#*,";
        objectArray[11] = "\u0006xV@R1\u0006xA\u001c^>\u001c3A\u0002^+\u001bB\u0013Y\u0006j";
        objectArray[12] = "\u0002\u0005\u0000\r&a\u001e\u001f\u0002Q<u\u000e\u001cI@8}\b\u0019\u0013\r5d\u0004Y\u0014F `\u0004\u0019\u0000\r\u0017{\u0001\u0018\u0015p1`\u0019\u001e\tD";
        objectArray[13] = "\\\u001a\u0015W.%^\u0004\\4%>A\u0001\nJ<xU;\u0006\u0018'!";
        objectArray[14] = "q\\,?j*q\\;cf%k\u0017;}f0lfk 7";
        objectArray[15] = "G\u0014\u0013s\u0005LG\u0014\u0004/\tC]_\u00041\tVZ.Pi^";
        objectArray[16] = "3\u00113j\u0004k3\u0011$6\bd)Z$(\bq.+uw^3";
        objectArray[17] = "l+5?ibg$$p\nor\"";
        objectArray[18] = "ln \u0000w@ln7\\{Ov%7B{ZqTg\u001d(";
        objectArray[19] = Double.TYPE;
        BundleItemUtil.listOfString[19] = "java/lang/Double";
        objectArray[20] = "Lse\u0016\u001c!E}f__,C}r]B*\u0001laH\u0014\"Frm\u0016#+AxmJ!'_ydQ\u001f+";
        objectArray[21] = "@\u000e\u000e\u00160C@\u000e\u0019J<LZE\u0019T<Y]4H\u0001k\u001a";
        objectArray[22] = Void.TYPE;
        BundleItemUtil.listOfString[22] = "java/lang/Void";
        objectArray[23] = "W{sq\u00011W{d-\r>M0d3\r+JA4m[";
        objectArray[24] = ":H \u0013~1:H7Or> \u00037Qr+'ra\b o";
        objectArray[25] = "kQ`\u000fuEkQwSyJq\u001awMy_vk%\u0016+\u0019";
        objectArray[26] = "Vz\u00105 zVz\u0007i,uL1\u0007w,`K@R(y";
        objectArray[27] = "\"\b0dI,\"\b'8E#8C'&E6?2v\u007f\u001ds";
        objectArray[28] = "u\u0005\u0015k\u0015\u0012~\n\u0004$h\nm\r\rm";
        objectArray[29] = "4\u0003R\u0019C.4\u0003EEO!.HE[O4)9\u0012\u0001\u001b";
        objectArray[30] = "38\u001d`\\L38\n<PC)s\n\"PV.\u0002X~\u0006\u001cd";
        objectArray[31] = "+06B/(+0!\u001e#'1{!\u0000#26\np^vy";
        objectArray[32] = Float.TYPE;
        BundleItemUtil.listOfString[32] = "java/lang/Float";
        objectArray[33] = "Q\u0014=,3\u0006S\ntO8\u001dL\u000f\"1![X";
        objectArray[34] = "\u00028/3D\u001d\u001e\"-o^\t\u000e!f~Z\u0001\b$<3_\u0005\u001d&f\u027e";
        objectArray[35] = "\t\u000b?L()\u0015\u0011=\u00102=\u0005\u0012v\u000165\u0003\u0017,L;,\u000fW\u001f\u000e5>\u0007\u0015+";
        objectArray[36] = "u)&k^\u0003u)17R\fob1)R\u0019h\u0013kw\u0004\\";
        objectArray[37] = "i{\u001f_&1bt\u000e\u0010A)fh\b\\d8";
        objectArray[38] = "|'\u0016ZX3b/\f\u0015?2s4\u0001O\u00194";
        objectArray[39] = "X6>O`\u0010X6)\u0013l\u001fB})\rl\nE\fsR>M";
        objectArray[40] = "aD3M\r\u0013aD$\u0011\u0001\u001c{\u000f$\u000f\u0001\t|~~PSK";
        objectArray[41] = "mmS Yz()Ac0\u00eeVnZ!Ii46_}P";
        objectArray[42] = "T_&Pg8\u0007\u0007x\u0017\u0002&SJ%Nn\u0014\u0007\u000e\u007f\u00109C\u0007\b,\u0014l8UH(G\u0002y_J~\u001031FQ.)h*]O R;r\u0003\bE";
        objectArray[43] = "\u0007\u0011M\u0001\u0014TBU_B}\u01a2<\u0019R\\\u0000B]\u0010MD\u001f";
        objectArray[44] = ")Grfzs{\u000f|x\u0017\u007f}K@csm}7$kk+)\u0006lrp{\u0010";
        objectArray[45] = "}TT!4vtKL>Nx Xm5*j ~|\u0016N.sM\u000e25|3I]\\";
        objectArray[46] = "/2/\u000eKY|jqI.Y$)!w\u0017\u001c,f\"\fE\\(5L";
        objectArray[47] = "#;JHWxv1BN/kx5ICFgA;ISB\u0001#\"DJ_s$=UN/";
        objectArray[48] = "\t\t3lYR\n\u00150:(U4P<8QGKQ$8\u0013<\n\u000f`|SC\u000b\u0017`>(";
        objectArray[49] = "H\u001c\b6\riQ\u0007@u}nN\u0006X/\u0011\\\u001e@\u0007pC\u000bO\nW,\u001c3[\n\u0000:}e\u0013F\u0005&\u0013jLGZHD5JGV3\u0016uN\u00148qCb\u001e\u0014C#\u0003fMz\u0001v\u00146M\u0001S6\u0010e#C\u0006!@eX\u0011F%\u0013\u000bM\u0014R8\u0019rI\bJ)}";
        objectArray[50] = "\u000b]\u0005(*nN\u0019\u0017kC\u01fe0^\f):}R\u0006\tu#";
        objectArray[51] = "O3N\u000f7hW2\u0003\n\t6N;W\u0004^g\u001fi\u000fh0fFk]\u0013b&B8";
        objectArray[52] = "aZf>H\u0017o\u0012qc'\u001bm\u0017\u007fdK)=Q 3\u0018~b\u0001/nC\u001f?\u0012dq'\u0010n\u0001og^\u0014r\u0019~\u0003";
        objectArray[53] = "&=\u0003\u000e1\u0012?&KMA\u0015 'S\u0017-'pb\u000fK{p\"9\u0003\u001b<\b!;C\u0011AO!+C\u0015-@12\u000bpxN$f]\u000b*\u000e 53I\u007f\u0019p5H\u001b?\u001d#[Q\u001e~A.?N\u001b\u007fOM5]\u001a1\u001441A\u0002 p";
        objectArray[54] = "\u001a\t-U\u00033\u0017J?\u0006ck\u0017M&Y\u000fYD\bx\u0002X\u000eE]6N\u0006bJM/\u0006c7DX{P\u0018e\u0004\\(>";
        objectArray[55] = "+3\u0012zI$<8\u001cv2q>!\u0000`^Cnb\\=\f\u0014jc\t:\\o8#\ri2";
        objectArray[56] = "%x\u0007\u0019i\tv Y^\f\u001d\"mdY2\u001br\u007f\u001f\u000br\u001f!\u0011^\u0001pIv \u0016\u0018k\u0019O";
        objectArray[57] = "ImC-N\u0007\bv\u0007!p\u0007\u0013o\u001c,p\u0019\u001bz\u0016=H\u0017Iz\u0014A\u0015\u001f\u0004h\u0004y\u001bM\u0004jx'M\u0006\u0016~Cy\u0014E\u0006\u0006";
        objectArray[58] = " Khch\u0004aP,oV\u0003kI5t2\u0016mMSj5\u0003\u007f\\kdg\u0003} 6l*\u0011m\u00188>*\u0013\u0011Fnu8\u0007*\u001876(\u007f";
        objectArray[59] = "\u0010n\b~[b\u001f~\u00116>kB~\u0018iRY\u00103C?>7\u0011kE`EeQo\u0016\u000eP`Er\u001cwT|]cx";
        objectArray[60] = "B\u001b[\u0019)Y\u0003\u0000\u001f\u0015\u0017Z\u000e\u000b\u00000~^\t\u0011\u0010u&IH\u001c^\u000egR\f\u0010`";
        objectArray[61] = "[a{(%cT#\u007fM\u0433\u001f[;h#('Uih!T";
        objectArray[62] = "j>0fGr+%tjyq<-Nc\u0005s:%\u000b;\u001227kpz\tv;U";
        objectArray[63] = "\u0015\u0006\u000fS1e\u001a\u0016\u0016\u001bTgK\u0007\u001bO\u00039\u0012Q@#keZ\u001a\u001aOduCR";
        objectArray[64] = "@c(hm\fN7)?\u001d\u001bH6)bJL\u0016aq\u000et\u0007I5wpg\bP1";
        objectArray[65] = "\"1Q:=Kqi\u000f}XK%$2zfYu6I(&]&X\b\"$\u000bqi@;?[HbS?c\ty*J$30";
        objectArray[66] = "/d\u0014CIkj \u0006\u0000 \u0102\u0014g\u001dBYxv?\u0018\u001e@";
        objectArray[67] = "jI:&[0.O.\":(~A/G\u0000/o\njvH6tZS";
        objectArray[68] = "of\ba\u001eM9<\u00182yMm}t`GA9c\u000f2\u0007Ej\rMg\u0010\u0015jv\u001f'\u0014F\u00044J0DF\u007ff\n4\u0017(";
        objectArray[69] = "\u0016/\tolQ\u0001,\u001e'\\\t\u0012$\u001c> \u000f\u0014I\u001f/5\t\u000f7[)!\rn";
        objectArray[70] = "_:|^wP\u001a~n\u001d\u001e\u04f3d=\u007f\u0014nY\b2o\r&";
        objectArray[71] = "Nl*BF!\u000b(8\u0001/\u013bu?#HQ=\u0017&8\u0000\u0012MJ85\bJ!E(,@/!\u001ee$\u001bN4\u0016muxC&D5&\u0019V.LdED_$\u0011$7C@5\u0015T";
        objectArray[72] = "M3)`QR\bw;#8\u02d4v0 aAA\u0014h%=X";
        objectArray[73] = "\u0002sa1k\u001fG7sr\u0002\u01249tb{r\u0016U{rb:";
        objectArray[74] = "gA\u0013\u001f\u0015'h\u0003\u0017z\u03c9[=\u0014\f\n\u000172\u0004\u0015Bd";
        objectArray[75] = "l^\u001acjJcN\u0003+\u000fC>N\ntcql\u0003V,\u000f\u001fm[W}tM-_\u0004\u0013";
        objectArray[76] = ".EBAHIjCVE)W>FmMYKW\u0001[IMG%\u0006DXI7";
        objectArray[77] = "Ni|\f:vX1|Y\\xU;e^\u000b*\u0005h<\n\\lI$<UagF(j";
        objectArray[78] = "b\u0015(|WolA)+'xj@)vp/4\u0012w\u001aHt;F0bKv{L";
        objectArray[79] = "|z45NZsj-}+S.j$\"Ga~&zt\u001669k6xL\u000b2d:.+\f\"j\u007f|\u001aD;q/E\u0011W?-}tYN$}D";
        objectArray[80] = "2K\u000f2<g?\b\u001da\\??\u000f\u0004>0\rlJZbcZm\u001f\u0014)96b\u000f\ra\\cl\u001aY7'1,\u001e\nY248\u0003\u0000 6( \u0012d";
        objectArray[81] = "x42F\u0013Ow$+\u000evF*$\"Q\u001atxiz\u0007v\u001c\"\"!\u0007\f^%b$6";
        objectArray[82] = "L\u0018F7DH\t\\Tt-\u0415w@LpJ\u001aGXM=O";
        objectArray[83] = "Gl\u0004B'dPg\nN\\1R~\u0016X0\u0003\u0002=J\u0005eTGd\u0019\u0007lmPg\u000eO\\";
        objectArray[84] = "U\u0011:fe1ZS>\u0003\u04d9M\t\u0016<>z6[V8m\u0014";
        objectArray[85] = "*\u001b\u0005jJ\u001do_\u0017)#\u0113\u0011\u001f\u001a9G\u0001c\u0018\u0005(C";
        objectArray[86] = "|/9\u000b\u0004\u007fu0kVyh~\"e\u0003.;#u?_yh/s<\u0001\u0017gprc";
        objectArray[87] = "C\\a{$F@@b-U\u00d6~\u00007}oA\u0012Eso,";
        objectArray[88] = "\u0017Bq\u0011mcR\u0006cR\u0004\u0464,Ax\u0010}pN\u0019}Ld";
        objectArray[89] = "\b\u0013\u0000zE`\u0011\bH95g\u000e\tPcYU^L\f>\n\u0002\\\u0019@tPnS\tY<5;]\u001c\rjNi\u001d\u0018^\u0004\f<\nH^\u007f^|\u000e\u001b0j[h\u0013\u0011InGp\u0002u";
        objectArray[90] = "\u000fUqWx)\u0018^\u007f[\u0003w\u0016VgFT%F\u00013\u001b\u0003a\u0019I~Q3v\u0012Gr";
        objectArray[91] = "\u0018]#\u0014\u0002.\u0005QeBl{\u001dY;C;(B\u0004o\u0014ly\f[;NTm\f\f-";
        objectArray[92] = "t\u001a?QP3w\u0006<\u0007!\u0277I\u00178[X82D`\u0005\u001f]";
        objectArray[93] = "0<G<1f#3^8\u000bv8#C>\\#hr\u001bRj) sH;da7.";
        objectArray[94] = "\u0019lZ=8?\\(H~Q\u02d5\"?S7/#@&H\u007flS\u001d8Ew4?\u0012(\\?Qj\u001c=\bi*8\\9[\u0007hmKi[|:-O:5i?9R0Lm#!CT";
        objectArray[95] = "BX\u0012\u0014JoAD\u0011B;\u00a3\u007f\u0006B\u0014\u0006o\u0004T\u0002\u0010U\u0001";
        objectArray[96] = "\u0003\u0011\"2e\u0002ZKm4\u001a\u001b\u000bQs<v)W\u0010+`\u001aA\u0003Wpj`\u0003\u0004\u0017u[\u007fBWDl'&\u0018\u0018B\u0013";
        objectArray[97] = "DSU)]pKCLa8y\u0016CE>TKD\u000e\u001ba8 \u000bVA)J'\u0014GEY";
        objectArray[98] = "Bi;\u007f|\f\u0007-)<\u0015\u0502yj2~l\u001f\u001b27\"u";
        objectArray[99] = ",\u0002\f\u000bZKiF\u001eH3\u0279\u0017\u0005\u000fACB{\n\u001fX\u000b'|\\SOCEeG\u001b\f3\u001e)S^_HLiW\r1\n\u0019~\u0007\rJXYzTc_]Mg^\u001a[AUv:";
        objectArray[100] = "&ms\u0004\u0005\u0003<?'\u0003f\u012fA?/T[\u0010/0pU\u0004";
        objectArray[101] = "\u00050\rw\u0007\u0000X=Fxc\u000e\t]]$\u0006\r\u0012$Sp\u0007Z";
        Object[] objectArray2 = objectArray;
        objectArray[102] = "_D$\tm\"F_lJ\u001d%Y^t\u0010q\u0017\u000e\u001f.F$@XR{\u0013|xLR,\u0005\u001d.\u0004\u001e)\u0019s![\u001fvw$~]\u001fz\fv>YL\u0014N#)\tLo\u001cc-Z\"q\u0014a.H\u001a\u007fFa,4Gw\u000bs<\fI%\u000bq@\r\u001c}Js;_\\y\u0019\u001dy\nK)\u0019f+JOzw$~]\u001fz\fv>YL\u0014N#)\tLo\u001cc-Z\"-It}ZY\u007f\tp.4Lz\u001dm$MHf\u0005|@";
    }

    private static Class calcClass_649(long l, long l2) {
        Class<?> clazz = null;
        int n = BundleItemUtil.calcInt_884(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BundleItemUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1947(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1948(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1949(long l, long l2) {
        int n = BundleItemUtil.calcInt_884(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BundleItemUtil.calcClass_649(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BundleItemUtil.calcClass_649(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BundleItemUtil.calcField_1947(clazz3, string2, clazz2)) != null) {
                    BundleItemUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BundleItemUtil.calcField_1948(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BundleItemUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BundleItemUtil.calcClass_649(256179060025788L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1947(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1948(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1949(long l, long l2) {
        int n = BundleItemUtil.calcInt_884(l, l2);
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
                clazz3 = BundleItemUtil.calcClass_649(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BundleItemUtil.calcClass_649(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BundleItemUtil.calcMethod_1947(clazz, string, clazz2, n2, classArray2)) != null) {
                        BundleItemUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BundleItemUtil.calcClass_649(256179060025788L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BundleItemUtil.calcMethod_1948(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BundleItemUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BundleItemUtil.calcClass_649(256179060025788L, 0L);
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

    private static MethodHandle calcMethodHandle_649(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'w' || c == 'j' || c == '\u00cc' || c == '\u00d5') {
                field = BundleItemUtil.calcField_1949(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BundleItemUtil.calcMethod_1949(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_884(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BundleItemUtil.calcMethodHandle_649(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1000(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_809_init() {
        return BundleItemUtil.calcCallSite_1000(MethodHandles.lookup(), "y", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)Z", null));
    }

    private static /* synthetic */ boolean plainSite_809(Object object, Object object2, Object object3, double d, double d2, long l, long l2) {
        return ((ExtraTooltips)object).calcBool_139((GuiGraphics)object2, (ItemStack)object3, d, d2);
    }

    private static /* synthetic */ CallSite plainSite_810_init() {
        return BundleItemUtil.calcCallSite_1000(MethodHandles.lookup(), "y", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V", null));
    }

    private static /* synthetic */ void plainSite_810(Object object, Object object2, Object object3, int n, int n2, long l, long l2) {
        ((ExtraTooltips)object).doclass_332_13((GuiGraphics)object2, (ItemStack)object3, n, n2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BundleItemUtil.class, "calcInt_883", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BundleItemUtil.class, "calcObject_884", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

