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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.impl.ColorSetting4;
import org.rusherhack.client.impl.ColorsMode;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class PlayerUtil
extends Module
implements Colors {
    private final ColorSetting colorSetting;
    public final NumberSetting<Integer> numberSetting;
    public final ColorSetting colorSetting_1;
    private final ColorSetting colorSetting_2;
    private final ColorSetting colorSetting_3;
    private final ColorSetting colorSetting_4;
    private final ColorSetting colorSetting_5;
    private final EnumSetting<ColorsMode> enumSetting;
    private final ColorSetting colorSetting_6;
    private final NullSetting nullSetting;
    private final ColorSetting colorSetting_7;
    private final ColorSetting colorSetting_8;
    private final ColorSetting colorSetting_9;
    public final NumberSetting<Float> numberSetting_1;
    private final ColorSetting colorSetting_10;
    private final ColorSetting colorSetting_11;
    private final ColorSetting colorSetting_12;
    private final NullSetting nullSetting_1;
    private final ColorSetting colorSetting_13;
    private final NullSetting nullSetting_2;
    public static PlayerUtil playerUtil;
    private final ColorSetting colorSetting_14;
    private final ColorSetting colorSetting_15;
    public final ColorSetting colorSetting_16;
    private final ColorSetting colorSetting_17;
    private final ColorSetting colorSetting_18;
    private final ColorSetting colorSetting_19;
    private final NullSetting nullSetting_3;
    public final NumberSetting<Integer> numberSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public ColorSetting primaryColor() {
        long l = longValue ^ 0x5BDC889A7342L;
        return JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getClickGuiTheme().getColorSetting();
    }

    /*
     * Exception decompiling
     */
    @Override
    public Color getEntityColor(Entity var1_1, Colors$ColorMode var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public PlayerUtil() {
        block0: {
            long l = longValue ^ 0xB8E138E4CD1L;
            long cfr_ignored_0 = 0x5C0414F4F5647662L ^ l;
            long cfr_ignored_1 = 0xD55305D73871608L ^ l;
            super("Colors", "Configure various color settings", ModuleCategory.CLIENT);
            PlayerUtil playerUtil = this;
            long cfr_ignored_2 = 0x45BA602F58A09E61L ^ l;
            this.colorSetting_2 = new ColorSetting4(this, "Theme", Color.WHITE).setShouldSerialize((3 & 4) != 0).setThemeSyncAllowed((3 & 4) != 0);
            PlayerUtil playerUtil2 = this;
            long cfr_ignored_3 = 0x4E5171B04F514437L ^ l;
            playerUtil.nullSetting = new NullSetting("Rainbow Settings");
            PlayerUtil playerUtil3 = this;
            long cfr_ignored_4 = 0x2B7C1FE996FE5268L ^ l;
            this.enumSetting = new EnumSetting<ColorsMode>("Mode", ColorsMode.RAINBOW);
            PlayerUtil playerUtil4 = this;
            long cfr_ignored_5 = 0x75DCA8D4F536151EL ^ l;
            this.numberSetting_1 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(5.0f));
            PlayerUtil playerUtil5 = this;
            long cfr_ignored_6 = 0x4A665FD309BF7652L ^ l;
            long cfr_ignored_7 = 0x45BD83FFE4EEBF33L ^ l;
            long cfr_ignored_8 = 0x538D918FD780A41L ^ l;
            this.numberSetting = new NumberSetting<Integer>("Saturation", 50, 3 ^ 3, 100).setVisibility(() -> {
                long l = longValue ^ 0x678F86A312A3L;
                return ((ColorsMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)ColorsMode.RAINBOW);
            });
            PlayerUtil playerUtil6 = this;
            long cfr_ignored_9 = 0x13AE5CE39FCF3361L ^ l;
            long cfr_ignored_10 = 0x5B38C9921E8681D8L ^ l;
            long cfr_ignored_11 = 0x5B38C9921E8681D8L ^ l;
            this.numberSetting_2 = new NumberSetting<Integer>("Brightness", 100, 3 ^ 3, 100).setVisibility(() -> {
                long l = longValue ^ 0x478E22DC2B1DL;
                return ((ColorsMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)ColorsMode.RAINBOW);
            });
            PlayerUtil playerUtil7 = this;
            long cfr_ignored_12 = 0x5BB0D805E4B238BCL ^ l;
            this.colorSetting_6 = new ColorSetting("Start", Color.BLUE).setRainbowAllowed(5 >> 3).setAlphaAllowed((2 & 5) != 0).setThemeSyncAllowed((3 ^ 3) != 0).setVisibility(() -> {
                long l = longValue ^ 0x32A7023BA206L;
                return ((ColorsMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)ColorsMode.GRADIENT);
            });
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            PlayerUtil playerUtil8 = this;
            long cfr_ignored_13 = 0x68846AA70AA8BFBFL ^ l;
            this.colorSetting_17 = new ColorSetting("End", Color.CYAN).setRainbowAllowed((2 & 5) != 0).setAlphaAllowed((3 & 4) != 0).setThemeSyncAllowed((3 & 4) != 0).setVisibility(() -> {
                long l = longValue ^ 0x257CA892444CL;
                return ((ColorsMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)ColorsMode.GRADIENT);
            });
            PlayerUtil playerUtil9 = this;
            long cfr_ignored_14 = 0x83E41FDD9BC1DD7L ^ l;
            playerUtil9.nullSetting_1 = new NullSetting("Entities");
            PlayerUtil playerUtil10 = this;
            long cfr_ignored_15 = 0x4EDE33D612C15B01L ^ l;
            this.colorSetting_16 = new ColorSetting("Friends", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
            PlayerUtil playerUtil11 = this;
            long cfr_ignored_16 = 0x98F014FBD0B5BADL ^ l;
            long cfr_ignored_17 = 0xA060CA1AC6927AL ^ l;
            playerUtil10.colorSetting_1 = new ColorSetting("Enemies", new Color(125, 5 >> 3, 3 ^ 3)).setAlphaAllowed((2 & 5) != 0);
            PlayerUtil playerUtil12 = this;
            long cfr_ignored_18 = 0x5D2E72E8B902EABCL ^ l;
            this.colorSetting_12 = new ColorSetting("Players", Color.RED).setAlphaAllowed(5 >> 3);
            PlayerUtil playerUtil13 = this;
            long cfr_ignored_19 = 0x38E6C9D2472161FAL ^ l;
            this.colorSetting_8 = new ColorSetting("Hostiles", Color.RED).setAlphaAllowed(3 >> 2);
            PlayerUtil playerUtil14 = this;
            long cfr_ignored_20 = 0x40609A33D86B1B63L ^ l;
            this.colorSetting_7 = new ColorSetting("Passives", Color.GREEN).setAlphaAllowed((3 & 4) != 0);
            PlayerUtil playerUtil15 = this;
            long cfr_ignored_21 = 0x3DC651C98167F0DDL ^ l;
            this.colorSetting_15 = new ColorSetting("Neutrals", Color.ORANGE).setAlphaAllowed((3 & 4) != 0);
            PlayerUtil playerUtil16 = this;
            long cfr_ignored_22 = 0x7BED99739A81146BL ^ l;
            this.colorSetting_4 = new ColorSetting("EndCrystals", Color.MAGENTA).setAlphaAllowed(3 >> 2);
            PlayerUtil playerUtil17 = this;
            long cfr_ignored_23 = 0x648C2856A48E6A2BL ^ l;
            this.colorSetting_13 = new ColorSetting("Vehicles", Color.YELLOW).setAlphaAllowed(5 >> 3);
            PlayerUtil playerUtil18 = this;
            long cfr_ignored_24 = 0x60A72AE5884E8DF5L ^ l;
            this.colorSetting_19 = new ColorSetting("Items", Color.YELLOW).setAlphaAllowed(5 >> 3);
            PlayerUtil playerUtil19 = this;
            long cfr_ignored_25 = 0x7A43CE5E80A67755L ^ l;
            this.colorSetting_3 = new ColorSetting("Misc", Color.GRAY).setAlphaAllowed((3 ^ 3) != 0);
            PlayerUtil playerUtil20 = this;
            long cfr_ignored_26 = 0x2146E1F560DCF27EL ^ l;
            this.nullSetting_2 = new NullSetting("Block Entities");
            PlayerUtil playerUtil21 = this;
            long cfr_ignored_27 = 0x51206D34BAF9D620L ^ l;
            long cfr_ignored_28 = 0x7F523AAD5099F0C8L ^ l;
            long cfr_ignored_29 = 0x2C9B5692D5768DD7L ^ l;
            this.colorSetting_14 = new ColorSetting("Chests", new Color(255, 178, 2 & 5)).setAlphaAllowed((3 ^ 3) != 0);
            PlayerUtil playerUtil22 = this;
            long cfr_ignored_30 = 0x4562AB742575ED23L ^ l;
            long cfr_ignored_31 = 0x56A5F3AF8F51A71EL ^ l;
            long cfr_ignored_32 = 0x1AB1ED98DE4F32C7L ^ l;
            this.colorSetting = new ColorSetting("EnderChests", new Color(145, 3 & 4, 255)).setAlphaAllowed(5 >> 3);
            PlayerUtil playerUtil23 = this;
            long cfr_ignored_33 = 0x7D1ABC21D4218631L ^ l;
            long cfr_ignored_34 = 0x1AB1ED98DE4F32C7L ^ l;
            long cfr_ignored_35 = 0x785786C56CAF9ED6L ^ l;
            this.colorSetting_5 = new ColorSetting("ShulkerBoxes", new Color(255, 3 >> 2, 175)).setAlphaAllowed((2 & 5) != 0);
            PlayerUtil playerUtil24 = this;
            long cfr_ignored_36 = 0x3C961BB9E3DDE44EL ^ l;
            long cfr_ignored_37 = 0x5E977DE539030E91L ^ l;
            long cfr_ignored_38 = 0x5B38C9921E8681D8L ^ l;
            long cfr_ignored_39 = 0x7CE5B8364F2FF277L ^ l;
            this.colorSetting_18 = new ColorSetting("Barrels", new Color(150, 100, 50)).setAlphaAllowed((3 & 4) != 0);
            PlayerUtil playerUtil25 = this;
            long cfr_ignored_40 = 0x3B2641A3D161DF2BL ^ l;
            this.colorSetting_10 = new ColorSetting("Misc", Color.GRAY).setAlphaAllowed((3 ^ 3) != 0);
            PlayerUtil playerUtil26 = this;
            long cfr_ignored_41 = 0x2251C32D0599E047L ^ l;
            this.nullSetting_3 = new NullSetting("Distance Colors");
            PlayerUtil playerUtil27 = this;
            long cfr_ignored_42 = 0x7B2B8BD2C88C0B21L ^ l;
            this.colorSetting_11 = new ColorSetting("Far", Color.GREEN).setAlphaAllowed(5 >> 3);
            PlayerUtil playerUtil28 = this;
            long cfr_ignored_43 = 0x6055700F2744B26EL ^ l;
            this.colorSetting_9 = new ColorSetting("Close", Color.RED).setAlphaAllowed((2 & 5) != 0);
            long cfr_ignored_44 = 0x20CCD265FB9CC5F6L ^ l;
            Setting[] settingArray2 = new Setting[6];
            settingArray2[3 ^ 3] = this.enumSetting;
            settingArray2[3 & 5] = this.numberSetting_1;
            settingArray2[2] = this.numberSetting;
            settingArray2[3] = this.numberSetting_2;
            settingArray2[4] = this.colorSetting_6;
            settingArray2[5] = this.colorSetting_17;
            this.nullSetting.addSubSettings(settingArray2);
            long cfr_ignored_45 = 0x65E8E2444FB1F9C3L ^ l;
            Setting[] settingArray3 = new Setting[10];
            settingArray3[5 >> 3] = this.colorSetting_16;
            settingArray3[5 >> 2] = this.colorSetting_1;
            settingArray3[2] = this.colorSetting_12;
            settingArray3[3] = this.colorSetting_8;
            settingArray3[4] = this.colorSetting_7;
            settingArray3[5] = this.colorSetting_15;
            long cfr_ignored_46 = 0x74CE50DAD7B62C37L ^ l;
            settingArray3[6] = this.colorSetting_4;
            long cfr_ignored_47 = 0x1CAC464338E7CE2DL ^ l;
            settingArray3[7] = this.colorSetting_13;
            long cfr_ignored_48 = 0x117200C465ADF699L ^ l;
            settingArray3[8] = this.colorSetting_19;
            long cfr_ignored_49 = 0xF70CFE308B7FE1AL ^ l;
            settingArray3[9] = this.colorSetting_3;
            this.nullSetting_1.addSubSettings(settingArray3);
            Setting[] settingArray4 = new Setting[5];
            settingArray4[5 >> 3] = this.colorSetting_14;
            settingArray4[3 >> 1] = this.colorSetting;
            settingArray4[2] = this.colorSetting_5;
            settingArray4[3] = this.colorSetting_18;
            settingArray4[4] = this.colorSetting_10;
            this.nullSetting_2.addSubSettings(settingArray4);
            Setting[] settingArray5 = new Setting[2];
            settingArray5[5 >> 3] = this.colorSetting_11;
            settingArray5[2 ^ 3] = this.colorSetting_9;
            this.nullSetting_3.addSubSettings(settingArray5);
            Setting[] settingArray6 = new Setting[5];
            settingArray6[3 & 4] = this.colorSetting_2;
            settingArray6[3 >> 1] = this.nullSetting;
            settingArray6[2] = this.nullSetting_1;
            settingArray6[3] = this.nullSetting_2;
            settingArray6[4] = this.nullSetting_3;
            this.registerSettings(settingArray6);
            PlayerUtil.playerUtil = this;
            if (!Setting.isEnabled_2549()) break block0;
            SettingUtil.setSettingArray_22(new Setting[5]);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public int getRainbowColor(ColorSetting var1_2, int var2_3) {
        block8: {
            block7: {
                var3_4 = PlayerUtil.longValue ^ 70830090187257L;
                var5_5 = SettingUtil.getSettingArray_22();
                var6_6 = this;
                this = var1_2.getRainbowMode();
                v0 = this.equals((Object)ColorSetting$RainbowMode.DEFAULT);
                if (var5_5 == null) break block7;
                if (!v0) ** GOTO lbl17
                v1 = var6_6;
                if (var5_5 == null) break block8;
                v0 = ((ColorsMode)v1.enumSetting.getValue()).equals((Object)ColorsMode.GRADIENT);
            }
            if (v0) {
                this = ColorSetting$RainbowMode.GRADIENT;
                v1 = var6_6;
            } else {
                this = ColorSetting$RainbowMode.RAINBOW;
lbl17:
                // 2 sources

                v1 = var6_6;
            }
        }
        var7_7 = ((Float)v1.numberSetting_1.getValue()).floatValue();
        v2 = this.equals((Object)ColorSetting$RainbowMode.RAINBOW);
        if (var5_5 != null) {
            if (v2 != 0) {
                var0_1 = (float)((Integer)var6_6.numberSetting.getValue()).intValue() / 100.0f;
                var8_8 = (float)((Integer)var6_6.numberSetting_2.getValue()).intValue() / 100.0f;
                return ColorUtils.getRainbowRGB(var1_2.getRainbowOffset() + var2_3, var7_7, var0_1, var8_8);
            }
            v3 = new Color[2];
            v3[5 >> 3] = var6_6.colorSetting_6.getValue();
            v3[5 >> 2] = var6_6.colorSetting_17.getValue();
            v2 = ColorUtils.getGradientRGB(v3, (long)var1_2.getRainbowOffset(), var7_7);
        }
        return v2;
    }

    @Override
    public Color getBlockEntityColor(BlockEntity class_25862, Colors$ColorMode object) {
        long l = longValue ^ 0x7B936D44E270L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        PlayerUtil playerUtil = object2;
        Object object2 = object;
        object = playerUtil;
        boolean bl = ((Enum)object2).equals((Object)Colors$ColorMode.DISTANCE);
        if (settingArray != null) {
            if (bl) {
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                object2 = ((Entity)class_7462).method_73189();
                BlockEntity class_25863 = class_25862;
                BlockPos class_23382 = class_25863.method_11016();
                double d = MathUtils.clamp(MathUtils.distance(((Vec3)object2).x, ((Vec3)object2).y, ((Vec3)object2).z, (double)class_23382.method_10263() + 0.5, (double)class_23382.method_10264() + 0.5, (double)class_23382.method_10260() + 0.5), 0.0, 100.0) / 100.0;
                return new Color(ColorUtils.interpolateColor(((PlayerUtil)object).colorSetting_9.getValueRGB(), ((PlayerUtil)object).colorSetting_11.getValueRGB(), d));
            }
            bl = class_25862 instanceof ChestBlockEntity;
        }
        if (settingArray != null) {
            if (bl) {
                return ((PlayerUtil)object).colorSetting_14.getValue();
            }
            bl = class_25862 instanceof EnderChestBlockEntity;
        }
        if (settingArray != null) {
            if (bl) {
                return ((PlayerUtil)object).colorSetting.getValue();
            }
            bl = class_25862 instanceof ShulkerBoxBlockEntity;
        }
        if (settingArray != null) {
            if (bl) {
                return ((PlayerUtil)object).colorSetting_5.getValue();
            }
            bl = class_25862 instanceof BarrelBlockEntity;
        }
        if (bl) {
            return ((PlayerUtil)object).colorSetting_18.getValue();
        }
        return ((PlayerUtil)object).colorSetting_10.getValue();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        PlayerUtil.longValue = VectorUtil.calcUtil3_2(-6306346214071336160L, -1527663420691200236L, MethodHandles.lookup().lookupClass()).calcLong_10(191294914729431L);
                        PlayerUtil.listOfObject = new Object[150];
                        PlayerUtil.listOfString_2 = new String[150];
                        PlayerUtil.doVoid_484();
                        PlayerUtil.map = new HashMap<K, V>(13);
                        var11 = PlayerUtil.longValue ^ 72430848473445L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[30];
                        var18_4 = 0;
                        var17_5 = "=\u00e1A\u0091\u00dd\u00ca\u00f1n\u0093\u00a4\u00b2\u008f\u00b9\u00a0\u00c9\u0092(#M\n35\u00f7;9\u00cb\u00a9\u000f\u0085\u0086\u008d\u00bb\u0086\u0002\u00ab\u00cf\u00eaM\u00a5\u0099\u001az\u00cb,=.\u0087\u000f\u00b9-}\u009bv]\u00f0M\u00c1 g+4\u0091\u00b5m\u007fb?g\u0093\u00cc\u00a0\u00fbJ\u00c4\u00a3\f\u00dd\u0012\u0005\n\u001f\u00f3a\u00bd\u00f1\u000b\u0085\u0017\u00f3r \u0015\u00d0\u00ed~\t1%(\u00c6i\u00bf\u00b4P\u00aax\u00e7\u00e7\u008au\u007f\u000fB\u00fb\u00e7gc\u00da\u00c6\u0015\u00ee\u000b\u0001\u001086\u00ea\u008ck\n\u00dan\u0091vO\u0016\u00c6]>\u008a\u0010\u0097^tS\u0015\u0016\u00ac\u0091V\u00e2\u0085\u0085\u000f`\u009e\u00cb\u0010\u0011.$w3\u00e3T\u00c4T\u0003\u00f3\u009ec%\u00e5\u00c78\u00e7\u00cc\u0011?^\u009e\u0098\u0084\u0014q>|)\u0000\u0001\u00c2\u00d1\u00cb\u00f0\u0016\u00bev>\u0085\u00f3\u00f4%\u001f\u00baI\u00c5\u00b9D6\u00ebE\u00ef\u00cb39\u00cdFAR\u007f\u00e8\u0003mT\u00d6\u0093\u0015\u001b\u0000Z;\u0010\u0084\u00abRM\u00a9\u00ba\u009e\u00cf\u00c1\u00bc\u0080\\\u00e7\u00c9\u00d8\u00f5\u0018'S\r\u00b5\u00f0j\u00f9,a\u00c0\u00f9\u00abm\u00afX\"\u008c\u009d\u00b6\u0086D?\u00fa\u0080\u0018*\u00c5\u0011\u00cfl\u00db\u00af\u00e8yZ\u00f5\u0002\u00cd\u0094\u0084*2v\u00a91\u00b9%M\u00f3\u0010\u0019\u00d5\u00ebD\u00f3\u0018\u00be\u0081\u009e@:*\u0097\u0017Z\u00e3 \u00e4\u00b4\u00f7\u00eb\u00e9\u00a9\u00ec\\\u0012o\u008d\u00da\u0007\u00c2SRc\u00d9\u00d1$i\u0088\u00f0\u00ff\u00d6\u00f6\u00ec\u001e-D$\u00a6\u0010\u00fe\u0011D_c\u0096\u0092Z\u00b4\u00ef\u00efF(Fw\u00c7\u0010\u00e9\u0086\u00b7\u00fe\u0094J\n]%6\u0092q\u00bd \u0096:\u0010\u00fb\u00e1\u00d2\u00c1^]\u00ca\u0014\u0082HJ\u00f72\u00c8\u001d\u009e\u0010\u0001\u0095\u00c14\u00e8\u00ed\u00d4\u009e<\u00d5\u00fb\u00a5\u00f9Y'( N\u00d9?\u0081\u00a3\u00f13\b9\u00d9\u00f2\u0089\u0090\u009e\u00b4\u00cbu\u00ebG\u00af\u00d2\u00bfg\u00bd\u00a5\u0017\u00ac~\u00f3e*\u0012\u0018o\u00d5\u000e)\u0085~\u0089\u007f\u00e6hx\u00a8[|\u00d0\u00e5\u00bf\u0010\u0086\u00b2Pj\u00f5\u0084 \u0090E C\u0007\u0015Ry0\u0081\u00910w\u00a5\u0097\u0098\u00f4\u00e0\u00dc\u00deS_1q^/\u0097sl\u0098T+\u0010$\u00f8\u00e5'G\u00ce\u00cc\u000e\u00dd. v\u00ecB\t\u009b \u00f7\u00a8cT\u00b3\u00b3\u00afj\u00f7\u001c\u000e\u00bc\u0083\u009c\u0003<\u007f\u0013\u00f4\u00c0\u00b8D\u009e\u00bd*\u00b8h\u00c0N62\u0095 \u00e3\u0090\u0017\u0003d\u000e\u00f9\"+\u001b\nnq\u0080\u00af\\N\u00d8\u00840\u00d2\u0007m\u0018\u00e9E\u00beB\u00e6\u00cc-\u009c\u0010J\u001fB\u00dd\u00ce\u008b:o\u00e3\u00b34\u009c\u00ae\u00dc\\q\u0010\u00a1\u00e7\u0089\u00a0\u009e7\u0094\u00d7O\u00f8\u00ba\u00cau\u0086\u008a\u0080\u0010\u0099K\u00fd\u00cf\u00e7!>\u00e1\u00af\u0016T0\u0095$+Q YV\u0093D\u00cf\u00cc\u00ee\u0006\u00f8\u00f73\u0084\u00c28/\u00d9_PPF\u001f\u00b2t\u00d2\u00ddx}\u00ae\u00b4<]\u0018 \u0085\u00ae\u00d2\u00f2\u00b9\u00c2\u008a\u00bf\u00d0\u0099\t+\u008f\u00cb\u00dd\u008d\u0080\u00d4\u008b\u001f\u0081\u00dd\u001d\u00c3\u00f2G\u00b0{x>\u00c3\u00a8";
                        var19_6 = "=\u00e1A\u0091\u00dd\u00ca\u00f1n\u0093\u00a4\u00b2\u008f\u00b9\u00a0\u00c9\u0092(#M\n35\u00f7;9\u00cb\u00a9\u000f\u0085\u0086\u008d\u00bb\u0086\u0002\u00ab\u00cf\u00eaM\u00a5\u0099\u001az\u00cb,=.\u0087\u000f\u00b9-}\u009bv]\u00f0M\u00c1 g+4\u0091\u00b5m\u007fb?g\u0093\u00cc\u00a0\u00fbJ\u00c4\u00a3\f\u00dd\u0012\u0005\n\u001f\u00f3a\u00bd\u00f1\u000b\u0085\u0017\u00f3r \u0015\u00d0\u00ed~\t1%(\u00c6i\u00bf\u00b4P\u00aax\u00e7\u00e7\u008au\u007f\u000fB\u00fb\u00e7gc\u00da\u00c6\u0015\u00ee\u000b\u0001\u001086\u00ea\u008ck\n\u00dan\u0091vO\u0016\u00c6]>\u008a\u0010\u0097^tS\u0015\u0016\u00ac\u0091V\u00e2\u0085\u0085\u000f`\u009e\u00cb\u0010\u0011.$w3\u00e3T\u00c4T\u0003\u00f3\u009ec%\u00e5\u00c78\u00e7\u00cc\u0011?^\u009e\u0098\u0084\u0014q>|)\u0000\u0001\u00c2\u00d1\u00cb\u00f0\u0016\u00bev>\u0085\u00f3\u00f4%\u001f\u00baI\u00c5\u00b9D6\u00ebE\u00ef\u00cb39\u00cdFAR\u007f\u00e8\u0003mT\u00d6\u0093\u0015\u001b\u0000Z;\u0010\u0084\u00abRM\u00a9\u00ba\u009e\u00cf\u00c1\u00bc\u0080\\\u00e7\u00c9\u00d8\u00f5\u0018'S\r\u00b5\u00f0j\u00f9,a\u00c0\u00f9\u00abm\u00afX\"\u008c\u009d\u00b6\u0086D?\u00fa\u0080\u0018*\u00c5\u0011\u00cfl\u00db\u00af\u00e8yZ\u00f5\u0002\u00cd\u0094\u0084*2v\u00a91\u00b9%M\u00f3\u0010\u0019\u00d5\u00ebD\u00f3\u0018\u00be\u0081\u009e@:*\u0097\u0017Z\u00e3 \u00e4\u00b4\u00f7\u00eb\u00e9\u00a9\u00ec\\\u0012o\u008d\u00da\u0007\u00c2SRc\u00d9\u00d1$i\u0088\u00f0\u00ff\u00d6\u00f6\u00ec\u001e-D$\u00a6\u0010\u00fe\u0011D_c\u0096\u0092Z\u00b4\u00ef\u00efF(Fw\u00c7\u0010\u00e9\u0086\u00b7\u00fe\u0094J\n]%6\u0092q\u00bd \u0096:\u0010\u00fb\u00e1\u00d2\u00c1^]\u00ca\u0014\u0082HJ\u00f72\u00c8\u001d\u009e\u0010\u0001\u0095\u00c14\u00e8\u00ed\u00d4\u009e<\u00d5\u00fb\u00a5\u00f9Y'( N\u00d9?\u0081\u00a3\u00f13\b9\u00d9\u00f2\u0089\u0090\u009e\u00b4\u00cbu\u00ebG\u00af\u00d2\u00bfg\u00bd\u00a5\u0017\u00ac~\u00f3e*\u0012\u0018o\u00d5\u000e)\u0085~\u0089\u007f\u00e6hx\u00a8[|\u00d0\u00e5\u00bf\u0010\u0086\u00b2Pj\u00f5\u0084 \u0090E C\u0007\u0015Ry0\u0081\u00910w\u00a5\u0097\u0098\u00f4\u00e0\u00dc\u00deS_1q^/\u0097sl\u0098T+\u0010$\u00f8\u00e5'G\u00ce\u00cc\u000e\u00dd. v\u00ecB\t\u009b \u00f7\u00a8cT\u00b3\u00b3\u00afj\u00f7\u001c\u000e\u00bc\u0083\u009c\u0003<\u007f\u0013\u00f4\u00c0\u00b8D\u009e\u00bd*\u00b8h\u00c0N62\u0095 \u00e3\u0090\u0017\u0003d\u000e\u00f9\"+\u001b\nnq\u0080\u00af\\N\u00d8\u00840\u00d2\u0007m\u0018\u00e9E\u00beB\u00e6\u00cc-\u009c\u0010J\u001fB\u00dd\u00ce\u008b:o\u00e3\u00b34\u009c\u00ae\u00dc\\q\u0010\u00a1\u00e7\u0089\u00a0\u009e7\u0094\u00d7O\u00f8\u00ba\u00cau\u0086\u008a\u0080\u0010\u0099K\u00fd\u00cf\u00e7!>\u00e1\u00af\u0016T0\u0095$+Q YV\u0093D\u00cf\u00cc\u00ee\u0006\u00f8\u00f73\u0084\u00c28/\u00d9_PPF\u001f\u00b2t\u00d2\u00ddx}\u00ae\u00b4<]\u0018 \u0085\u00ae\u00d2\u00f2\u00b9\u00c2\u008a\u00bf\u00d0\u0099\t+\u008f\u00cb\u00dd\u008d\u0080\u00d4\u008b\u001f\u0081\u00dd\u001d\u00c3\u00f2G\u00b0{x>\u00c3\u00a8".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = PlayerUtil.calcString_353(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "F\u0089\u00c5f\u007f\u0003{]\u00bcq\u00d2\u0098/w\u0087\u00f6\u00d4\u0089\u00b9p\ra:\u008b\u0084V\u009d\u00bfF\u00ec}O\u0010tW\u00a5\u00fc.\u007f\u00c2#\u00bd\u00bd\u00f2N\u00dc\u00fc\u00d45";
                            var19_6 = "F\u0089\u00c5f\u007f\u0003{]\u00bcq\u00d2\u0098/w\u0087\u00f6\u00d4\u0089\u00b9p\ra:\u008b\u0084V\u009d\u00bfF\u00ec}O\u0010tW\u00a5\u00fc.\u007f\u00c2#\u00bd\u00bd\u00f2N\u00dc\u00fc\u00d45".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = PlayerUtil.calcString_353(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                PlayerUtil.listOfString = var20_3;
                PlayerUtil.listOfString_1 = new String[30];
                PlayerUtil.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[17];
                var3_13 = 0;
                var4_14 = "\u00c8r\u00fe\u00a9\u0082\u008bz<4\u0001\u0099\u00c9Tk\u00b4\u00e2\u00e7\u0013\u00b4x\u0005\u00b8N\u007f\u00dcd!\u00e0\u0088\u00c2\u00ed\ntc^x\u00ba\u00ac\u00d3J\u00d6\u00f7\u00b8A\u0011\u00a1\u00a5\u00d7K\u00d6$\u0097\u0018[\u00cc?mM\u00ea\u00bdF\u001d8\u008a\u0095x)\u00f9O1\u00b6\u00d8\u00a5#\u00ccu\u00ca?\u00d7d*/\u00dc\u00a7B\u00c4ub\u00fa\u0093\u001b\u00a45V\u0088\u0014hZY\u0016j5\u0098\u00c9(\u0007\u00bb\u00bb\u0096Spg\u00e5\u000bC\u00ef\u00aa\t^\u00a9";
                var5_15 = "\u00c8r\u00fe\u00a9\u0082\u008bz<4\u0001\u0099\u00c9Tk\u00b4\u00e2\u00e7\u0013\u00b4x\u0005\u00b8N\u007f\u00dcd!\u00e0\u0088\u00c2\u00ed\ntc^x\u00ba\u00ac\u00d3J\u00d6\u00f7\u00b8A\u0011\u00a1\u00a5\u00d7K\u00d6$\u0097\u0018[\u00cc?mM\u00ea\u00bdF\u001d8\u008a\u0095x)\u00f9O1\u00b6\u00d8\u00a5#\u00ccu\u00ca?\u00d7d*/\u00dc\u00a7B\u00c4ub\u00fa\u0093\u001b\u00a45V\u0088\u0014hZY\u0016j5\u0098\u00c9(\u0007\u00bb\u00bb\u0096Spg\u00e5\u000bC\u00ef\u00aa\t^\u00a9".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0081\u00ffU\u00e2\u0010\u00a8\u00b0\u0099\t\u00ba\u0098\u00eb*.\u00be\u0088";
                    var5_15 = "\u0081\u00ffU\u00e2\u0010\u00a8\u00b0\u0099\t\u00ba\u0098\u00eb*.\u00be\u0088".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        PlayerUtil.listOfLong = var6_12;
        PlayerUtil.listOfInteger = new Integer[17];
        PlayerUtil.listOfString[0] = "O\u0082\u00fdi\u00fb.9|";
        PlayerUtil.listOfString[14] = "\u0090\u00d6\u00ac\u00e2\u00ba\u00fb\u00b2L";
        PlayerUtil.listOfString[16] = "\n\u00bd\u007f5A\u0098d\u00af";
        PlayerUtil.listOfString[23] = "A\u00a6\u00ff<\u00a6\u00ad\u00f6\u00cd";
        PlayerUtil.listOfString[26] = "\u00ff\u008e\u00ea\u00b5\u00cfZ\u00fc\u008cCfN\u00ed\u00eb\u0095\u00ac\u0097";
        PlayerUtil.listOfString_2[5] = "java/lang/Integer";
        PlayerUtil.listOfString_2[9] = "java/lang/Double";
        PlayerUtil.listOfString_2[15] = "java/lang/Boolean";
        PlayerUtil.listOfString_2[25] = "java/lang/Float";
        PlayerUtil.listOfString_2[31] = "java/lang/Void";
        PlayerUtil.listOfString_2[46] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_229(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_353(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String calcString_354(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xBA0;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            PlayerUtil.listOfString_1[n2] = PlayerUtil.calcString_353(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_549(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerUtil.calcString_354(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_608(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_544(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x533C;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            PlayerUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_545(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PlayerUtil.calcInt_544(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_609(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_546(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 32;
            case 2 -> 5;
            case 3 -> 49;
            case 4 -> 0;
            case 5 -> 56;
            case 6 -> 63;
            case 7 -> 1;
            case 8 -> 38;
            case 9 -> 61;
            case 10 -> 60;
            case 11 -> 20;
            case 12 -> 28;
            case 13 -> 11;
            case 14 -> 48;
            case 15 -> 37;
            case 16 -> 2;
            case 17 -> 17;
            case 18 -> 30;
            case 19 -> 44;
            case 20 -> 46;
            case 21 -> 57;
            case 22 -> 13;
            case 23 -> 14;
            case 24 -> 54;
            case 25 -> 53;
            case 26 -> 55;
            case 27 -> 24;
            case 28 -> 7;
            case 29 -> 9;
            case 30 -> 29;
            case 31 -> 50;
            case 32 -> 25;
            case 33 -> 62;
            case 34 -> 12;
            case 35 -> 34;
            case 36 -> 16;
            case 37 -> 31;
            case 38 -> 59;
            case 39 -> 35;
            case 40 -> 22;
            case 41 -> 42;
            case 42 -> 33;
            case 43 -> 19;
            case 44 -> 43;
            case 45 -> 39;
            case 46 -> 4;
            case 47 -> 36;
            case 48 -> 23;
            case 49 -> 10;
            case 50 -> 8;
            case 51 -> 27;
            case 52 -> 51;
            case 53 -> 47;
            case 54 -> 15;
            case 55 -> 52;
            case 56 -> 40;
            case 57 -> 41;
            case 58 -> 26;
            case 59 -> 18;
            case 60 -> 58;
            case 61 -> 6;
            case 62 -> 3;
            default -> 21;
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
        PlayerUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_484() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "im\u0014e\u001a6uw\u00169\u0000\"et](\u0004*cq\u0007e\t3o1\u0000.\u001c7oq\u0014e+,jp\u0001\u0018\r7rv\u001d,";
        objectArray[1] = "2H)\u001c\u0014\r/]q>U\u00007[";
        objectArray[2] = ">cL4${\"yNh>o2z\u0005y:g4\u007f_4?c!}\u0005\u017c";
        objectArray[3] = "K\\\u001e\u001c;uK\\\t@7zQ\u0017\t^7oVf[\u0007g";
        objectArray[4] = "\u001e\u0002Ee\u0019\n\u001e\u0002R9\u0015\u0005\u0004IR'\u0015\u0010\u00038\u0003xG[";
        objectArray[5] = Integer.TYPE;
        PlayerUtil.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "]\u0018A\u0017>#]\u0018VK2,GSVU29@\"\u0006\bc";
        objectArray[7] = "\u0000Efo\u000e\u0002\u0000Eq3\u0002\r\u001a\u000eq-\u0002\u0018\u001d\u007f%uU";
        objectArray[8] = "\u000ec\u001cEM@\u0012y\u001e\u0019WT\u0002zU\bPG\u0004?\u000e\u001fVY\u0012?6\nK]4e\u0012\u0007L";
        objectArray[9] = Double.TYPE;
        PlayerUtil.listOfString_2[9] = "java/lang/Double";
        objectArray[10] = "0/z}\u001a\u0013,5x!\u0000\u0007<630\u0004\u000f:3i}\u0001\u000b/13\u020a";
        objectArray[11] = "Q\u0000N\u000fV_x9R\u0015T\u0003b-B\u0016\u001f\u0012e>DSB\u0014~8H\u0013V_Y)U\tX\u001fmw";
        objectArray[12] = "\u0013+U\u001d8U\u000f1WA\"A\u001f2\u001cP&I\u00197F\u001d+P\u0015wAJ9T\u00194\u001cp%L\u0013+A\u0017\tO\u00106@~%D\u0019";
        objectArray[13] = "g~\u0007!y>g~\u0010}u1}5\u0010cu$zDA;'";
        objectArray[14] = "\u001b{ryz\u000b\u0010tc6\u001b\u0005\u001b\u007fgl";
        objectArray[15] = Boolean.TYPE;
        PlayerUtil.listOfString_2[15] = "java/lang/Boolean";
        objectArray[16] = "'\r]\u0003B\u0017'\rJ_N\u0018=FJAN\r:7\u001b\u0018\u0017H";
        objectArray[17] = "\u0018X\u000e5\f?\u0004B\fi\u0016+\u0014AGx\u00118\u0012\u0004\u001co\u0017&\u0004\u0004*t\u0012%\u0005\u007f\u001dr\u00129";
        objectArray[18] = "#^06\u000fh?D2j\u0015|/Gy{\u0011t)B#6\u001cm%\u0002\u0010t\u0012\u007f-@$";
        objectArray[19] = "yH8MPHyH/\u0011\\Gc\u0003/\u000f\\Rdr}Q\u0004\u0016";
        objectArray[20] = "bQ\u001fl6MbQ\b0:Bx\u001a\b.:W\u007fkYwm\u0015";
        objectArray[21] = "IbZ!E8UxX}_,E{\u0013l[$C~I!V=O>ozD%CbunT&g@t";
        objectArray[22] = "T\"&\u0016w\rH8$Jm\u0019X;o[i\u0011^>5\u0016d\bR~2Av\f^=o}k\fR$(]v";
        objectArray[23] = "C**\u0004Z'_0(X@3O3cID;I69\u0004I\"Ev>S[&I5ccz7@99CG<a9#KO7^";
        objectArray[24] = "\u0012\\2hlL\u0019S#'\u0011T\nT*n";
        objectArray[25] = Float.TYPE;
        PlayerUtil.listOfString_2[25] = "java/lang/Float";
        objectArray[26] = "T1QxdaH+S$~uX(\u00185z}^-Bx\u007fyK/\u0018\u04e0";
        objectArray[27] = "H$sj\\DT>q6FPD=:'ACBxg!ZEN8sj}TS\"}*I";
        objectArray[28] = "sva\u0015p4olcIj \u007fo(Xm3y*u^v5uja\u0015G/iiU^v5uja";
        objectArray[29] = " bJvqN<xH*kZ,{\u0003;lI*>^=wO&~JvMN#|~=wO&~J";
        objectArray[30] = "F%`WFeo\u001c|MD9u\blN\u000f(r\u001bj\u000bR.i\u001dfKFeN\f{QH%zR";
        objectArray[31] = Void.TYPE;
        PlayerUtil.listOfString_2[31] = "java/lang/Void";
        objectArray[32] = "&x%kZc-w4$=a8|4o\u0006";
        objectArray[33] = "U\u0014.0W[I\u000e,lMOY\rg}IG_\b=0D^SH<jLBIH&|OKY\u0012:0uB[\u001f,ll@J\u0013=";
        objectArray[34] = "\"X@\u0003&->BB_<9.A\tN;*(\u0004TH ,$D@\u0003\u001a- HB_\u0007=9^NC3";
        objectArray[35] = "8n3L8:&f)\u0003p:<l1Dy!|M*Bz*3a\u0016Xf?>f _";
        objectArray[36] = "\u001e\u007fl\n\u001b\"\u0002enV\u00016\u0012f%G\u0005>\u0014c\u007f\n\b'\u0018#mA\b#\u0004\u007fn\n\n8\u001c`jJ\ry\u0010\u007fl\n+;\u001en`v\f1\u0014\u007fnJ\n2";
        objectArray[37] = "k\u0000\"w9Pw\u001a +#Dg\u0019k:'La\u001c1w*Um\\#<*Qq\u0000 w&J`\u0007)<ehk\u001605.";
        objectArray[38] = "Y\by\u0011%\u0013p1e\u000b'Oj%u\bl^m6sM1Xv0\u007f\r%\u0013Q!b\u0017+Se\u007f";
        objectArray[39] = "J\u0006sWn]V\u001cq\u000btIF\u001f:\u001apA@\u001a`W}XLZr\u001c}\\P\u0006qWqGA\u0001x\u001c2eJ\u0010a\u0015ykD\u0000q\u001esZ\\";
        objectArray[40] = "Xc|sYHSlm<1H]c~";
        objectArray[41] = "67W~J&\u001f\u000eKdHz\u0005\u001a[g\u0003k\u0002\t]\"^m\u0019\u000fQbJ&>\u001eLxDf\n@";
        objectArray[42] = "\u0014{!`\u001b\u0006\ba#<\u0001\u0012\u0018bh-\u0005\u001a\u001eg2`\u0436";
        objectArray[43] = "x_J2\u0012&dEHn\b2tF\u0003\u007f\f:rCY2\t>gA\u0003\u04bc";
        objectArray[44] = "Tw@)H\u0019HmBuR\rXn\tdV\u0005^kS)[\u001cR+Rn\u0014\u0018S`Jb\u0014%omBj_";
        objectArray[45] = "AD.Si\u0001]^,\u000fs\u0015M]g\u001ew\u001dKX=Sz\u0004G\u0018:\u0018o\u0000GX.SX\u001bBY;.~\u0000Z_'\u001a?&O_'\u001ft\u0003cY-\u0018";
        objectArray[46] = Long.TYPE;
        PlayerUtil.listOfString_2[46] = "java/lang/Long";
        objectArray[47] = "W^\u001c\u0015^\u0003\"s\u0001\u0000\u0006!c~\u0019\u0006\u0013";
        objectArray[48] = "k\u00054EPY:Cv\f:\u03d0Q^q\u0001Q].R(\u0003V";
        objectArray[49] = "n?_(\u0014\u0000~|T(i\fc.u*\u0003>b>R6\u000f\ntBU3X\f?~GmV\u001c\u000f&\\g\u0012\u0000c'D>Pe";
        objectArray[50] = "I\u001fUgi\"ICMb\n\u05745SNb7/SOQ60K";
        objectArray[51] = "\\TG\u001e\rPF\u0011O\tw#od6133\"T\u0001T\u0005\u0015\u001dND\\\u0012";
        objectArray[52] = "-@MW\u0010H{GL\u0005.\u000bK\u0019I\u0019AY+\t\n\u0010\u0011'+G\u0006\u0007PG;\u0004\u000fW.";
        objectArray[53] = "[hW\nX \u0014l\u0016nJ.\u0017B\b\u0016Q*\"o\b\tN.\u0007\u000b\u0005\u0014O)\u0017j\u0013\u001eH\u007fk;\u000fUU*\bt\u000b\u00141";
        objectArray[54] = "\t\\TQ\u007fyFX\u00155ywEa\u0006Qkwcp%5-x[^\u000f\t*'\u0003Ao";
        objectArray[55] = "sloQ(5}c5MO:fH`R3!tjHH%[q`w\u0015v+&ef\u0017O2gpgS.$mw1/";
        objectArray[56] = "\u001b{\u001e<~>T\u007f_Xl0WCE?j9GCH\"v4OyW5\u00174QfO$v\"[a\u0019X'>\u0010|L;h:Q\u0018";
        objectArray[57] = "+Kq\u000e=%z\r3GW\u04a5\u0011Ch\r34r\flL";
        objectArray[58] = "\u0014\u0011`T%\u0007W\n>\\F}w3Iz\u000b:\u0014\u0011`T%\u0007W\n>\\";
        objectArray[59] = "\u001b-qH7cHp<\u001dP`Kz(M\u00077\u0011*u!nu\u0014urXk2Wv";
        objectArray[60] = "\u0011\u0019q3:/@_3zP:+\u0011h04>H^lq";
        objectArray[61] = ".^z\u000fq?>\u001dq\u000f\f\u055bOJq\u000ef&.\\{\t0Z";
        objectArray[62] = "w\u0018eq2lm]mfH>p\u001b4g3S`X0~5#7\t#~H:s\u00187\u007f),y\u001fa\u0003";
        objectArray[63] = "`cG|\\L:e\u0012l\"\u00137`M`N!c$\u00179\u0019va~OfBJf!\u0017y\"";
        objectArray[64] = "\u0005hA\u0001u'Fs\u001f\t\u0016_uLc&JS<:E\u000fwy\u0001y^Q\u007f";
        objectArray[65] = "\u001aW\u001a5 3K\u0011X|J\u0102 _\u00036.\"C\u0010\u0007w";
        objectArray[66] = ")\u0005\u001e?O?xC\\v%\u00be\u0013\r\u0007<A.pB\u0003}";
        objectArray[67] = "\u0019\u0013g\u0001_\u0006\u0010\u001fz\u00014M\u0013_D\u0007OW\u0014B~\u0007HG~Dj\u0001\b_@Qq\\O6\u0019\u0013g\u0001_\u0006\u0010\u001fz\u00014";
        objectArray[68] = ",ls\u0001\u001f\\,0k\u0004|\u03fdP $^DV9 xFA";
        objectArray[69] = "*##o\u0002li8}ga\u001eI\u0001\u001d\u000eX:|)/3\u001b!\"!";
        objectArray[70] = "fV\u0010\u001b%Q7\u0010RROg\\^\t\u0018+@?\u0011\rY";
        objectArray[71] = "M\t4\u001ed\u0005\u001cOvW\u000e\u02e3wS>Zd\u0003\u001dI \u001f?";
        objectArray[72] = "{\u0007|ALZ*A>\b&\u0278A\u000feBBK\"@a\u0003";
        objectArray[73] = ",pW\u0014RI{uF\u0016k\\-bMI\u0007n}\"\u0012\u0011kT}#CT\u0015\\0u_.";
        objectArray[74] = "KGD]\u001e@\u001a\u0001\u0006\u0014t\u00ccqE\u0006\u001fLR\t\u0014@]\u0005";
        objectArray[75] = "e\u0005}\u0010e24C?Y\u000f\u0472_\rd\u0013k#<B`R";
        objectArray[76] = "I2LkHkZ!\u000eb#8N2niB1I)KZl\u001d#1V0AkZ-V`IWC4T|\\jGvTc#7Y.H\u007f\u001e3\u001b.W\u0000C-C2K=GoC-4;A5B.\b<\u001em]N";
        objectArray[77] = ">:=%V@05g91O+\u00188 MO45\u001a<[.<6%a\b^k34c1G*&5'PQ !c[";
        objectArray[78] = "\u0011\u0013h.\u000ey@Ly$b\u02c0.Qr/\u000bs\u0012C,!\u001bC";
        objectArray[79] = "lD,]\u0005C=\u0002n\u0014o\u04e2VL5^\u000bR5\u00031\u001f";
        objectArray[80] = "; !<u\u00199%<i\u0018\u0003/s-#d\u00148G!$d\u0018$s7Xc\u001dsu|dqC}eL<jI9y =r\u0010{\u001c";
        objectArray[81] = "t\u0019.\u0017>z7\u0002p\u001f]\r\t/\fvd,\"\u0013\"K'7|\u001b";
        objectArray[82] = "\t[fTH|X\u001d$\u001d\"\u05283\u0004,\u0011Eo\u0003\r \fE";
        objectArray[83] = "]]\bq&\n\f\u001bJ8L\u0450g\u0002B4+\u0019W\u000bN)+";
        objectArray[84] = "jLi;\u001c^h\u0014<3yPy\tK3\u001dXn.m(\u0005^r\u001a\u0000d\u001a\u0004p\u001cc+\u001eE\u0014";
        objectArray[85] = "\t\u0007\u001b{8{ZZV._xYPB~\b/\u0003\u0000\u001e\u0012am\u0006_\u0018kd*E\\";
        objectArray[86] = "{o\"J\u0006\f8t|Bek\u000fHM\u0012\u000e^#gpQ\u0015\u0000+";
        objectArray[87] = "G\u0002dk\u001dq\u0000Ee6~fUX~g9v<\\yj\u0002g\u0001X;j\u001d\u0018G\u0002dk\u001dq\u0000Ee6~";
        objectArray[88] = "=\r\u0019\u0019h\u001dlK[P\u0002\u04da\u0007\u0005\u0000\u001af\fdJ\u0004[";
        objectArray[89] = "`2$`r+3*d4\u0012<)=qiiQ9~upo!n/fp\u00128*>rqs. 9$\r";
        objectArray[90] = "kIX/(FyU\u0019)VPkNx=2VzSE6\u0013V`[M=,?i\t\u0013`g\u000fm_Y,V";
        objectArray[91] = "} 2\u007f7\u001bxy;nU\u0012z`0s9 .%h-kw-c:o+Mweo\u007fU";
        objectArray[92] = "tU9\u0013?o%\u0013{ZU\u04d0N] \u00101~-\u0012$Q";
        objectArray[93] = "\u0006\u0019|\u0014y~\u0015\n>\u001d\u0012#\n\u0019i\u0005j%\b\fx\u0012Y%\b\u0002~\u007f) \u000e\u0004dC.\u007fV\u001b\u0004Dp \r\u00058C/x\u0012e:\u0004, R\u001c?Co#l^f\u001ds\"PY9ElB";
        objectArray[94] = "@Q[[\u00156\u0011\u0017\u0019\u0012\u007f\u05c2z\u000e\u0011\u001e\u0018%J\u0007\u001d\u0003\u0018";
        objectArray[95] = ": \u0003kn\u000eu$B\u000f|\u0000v\u0019Qna\u0007m<qkc\nu.T\u000fn\u0017t)Dnx\u001ds\u007f8?dVn*[p`\u0017\n";
        objectArray[96] = "\u000f`P\t!HUf\u0005\u0019_\u0017XcZ\u00153%\f'\u0000Lcr\u000e}X\u0013?N\t\"\u0000\f_";
        objectArray[97] = "1Fb\u0012H'+K`\u001f!\u0010\u0019l@?f\u0015PLm\u0011F#=V`\u0013K";
        objectArray[98] = "\u001d\u0012\u0017\r\u001dzR\u0016Vi\u001btQ/E\r\tt-HG\u0006\u0015z\u0010\u000b\\X\u001d\u0019";
        objectArray[99] = "3\u0019Y\nm&p\u0002\u0007\u0002\u000eP[;pk7pe\u0013UVtk;\u001b";
        objectArray[100] = "Q\u000362\u000en\u0000Et{d\u007fk\u00015z\u000bs\u0015@}dY\u0016QB<e\u0001h\u0010\n\"7d";
        objectArray[101] = "\u001dn:tB+\u001be:i$(\u0011d ic8x;?fE6D<`>ZV\u001dn:tB+\u001be:i$";
        objectArray[102] = "`'b\u001aTQ1a S>\u027aZ/{\u0019Z@9`\u007fX";
        objectArray[103] = "<x\u0011\u0002OH,;\u001a\u00022B0y>\u0014VP0\u0005\tC_P u^\u0012LP]";
        objectArray[104] = "\\\u0017v0\u0007[\u0013\u00137T\u0001U\u0010.$5\bR\u000b\u000b\n:\u0000C\u0001\bMo\fZ\r\u0014qhS\u0002\u0012t";
        objectArray[105] = "\u0002&\u000f\u0011/\u0017S`MXE\u057d8.\u0016\u0012!\u0006[a\u0012S";
        objectArray[106] = "\u0015\u0004D Y\u000fDB\u0006i3\u03c7/\f]#W\u001eLCYb";
        objectArray[107] = "`hED5?#s\u001bLVM\u0003NgcV;2lKFkx)2C";
        objectArray[108] = "]\u0006;Rvc\u0019Q8^\u0018>\r@!Xt\f_\u0007x\u000f)[Q\u0006|V\u007f6\u0002[1\u0003\u0018";
        objectArray[109] = "(R\u0016gFiy\u0014T.,\u024e\u0012\tS#Gmm\u0005\n!@";
        objectArray[110] = "\u001da\u0018\u007f\fXL'Z6f\u021e'i\u0001|\u0002ID&\u0005=";
        objectArray[111] = "K\u000b:3\u0003V\u0004\u000f{W\u0011X\u00074a:\u000fX \u0019g<#Q\u001f\u000f~:\u00065\u0012\u0012\u007f=\u0016T\u0004\u0018xkj\u0005\u0018Se>\tJ\u001c\u0012\u0001";
        objectArray[112] = "\u0010\u0019 [Y\rCDm\u000e>\u000e@Ny^iY\u001a\u001e'2\u0000\u001b\u001fA#K\u0005\\\\B";
        objectArray[113] = "\u000bj)S=mZ,k\u001aW\u03c21b0P3|R-4\u0011";
        objectArray[114] = "8H&.Yx\"E$#0x ^+-K\u00150\u001d/4MegL<40|#](5Qj)Z~I";
        objectArray[115] = "C\u000e\u00046<5_\u0011P1X<R\u000ero98\\=Dj\u00043R\u0017T\u000b&jV\u001d\\j$2\u0003\u00159";
        objectArray[116] = "XBgyQ7\u0003\u0016>'m6\u0002\u0016f?m=\u001c\u001f\u007f8P9^\u001f`G\r'\u0006\u0003|z\te\u0006\u001c\u0003'\u0017=\u001a\u0000>#U=\u0005\u007fc=\r!\u0019Bg\u007f\r>f";
        objectArray[117] = "J\u000e's5m\u001bHe:_\u021fp\u0006>p;|\u0013I:1";
        objectArray[118] = "\u0016O.tl\u0010M\u001bw*P\u0016I\t6#6\u0011Ert1n\u0018\u0016\u000bqv-\u001b(L1t2DQIv71z\u0016\tt(n\u0003\u0013N7+PDSL(t)A\u0014\u000f+Jn\u0001\u0016\u0010t3kFU\u0013Jt+DJL3ql\u0007Irt1n\u0018\u0016\u000bqv-\u001b(";
        objectArray[119] = "S*\f\u0000T&\u0014m\r]7!Ls\u0002\u001di&Li\u0006aW5Hh\u0014\\SwHwk";
        objectArray[120] = "D[dI\u0014\u0013\u0015\u001d&\u0000~\u055a~S}J\u001a\u0002\u001d\u001cy\u000b";
        objectArray[121] = "ft*&\fln9|:v}f5L4\fsm&\u0017(Hcd7w8\u000bj4I";
        objectArray[122] = "wg5 t9m\"=7\u000e\\@XK\u0018IY\tgsj||6}6bk";
        objectArray[123] = "\t6\u000fCAmXpM\n+\u027d3>\u0016@O|Pq\u0012\u0001";
        objectArray[124] = "+\u0017;l\u000b_9\u000bzjuK \u0010 o\u0014K=l/q\u0017X!\u0002!~MDF";
        objectArray[125] = "Z\u001a!4\u001f\n\u0000\u001ct$aU\r\u0019+(\rgY]qqY0[\u0007).\u0001\f\\Xq1a";
        objectArray[126] = "\"7'\u000e|/\u007f<\"\u0004\u001a<\u007f5(\u0010Mk!bp|'hd5\"Dc?g9";
        objectArray[127] = "\f[Lq\u0002S]\u001d\u000e8h\u020c6SUr\fBU\u001cQ3";
        objectArray[128] = "/-:~@Ttyc |Uuy;8|\u0000j.<~\u0005\u0005-m?@BE/r`9G\u0002lq^~\u0007\u0000s.'{@Cp\u0010`;B\\/ie|\u0001_\u0011";
        objectArray[129] = "\"\tN\u0011Zhm\r\u000fuHfn4\u0014\u000eRas\u000e\u0014\tB\u000bu\u001a\u0012IZ5`\u0001O\u000e3;qQ\u0011\u001cPtu\u0010u";
        objectArray[130] = "<\u0000\u001fdfa&\r\u001di\u000fC\u0007\"7BBJ\u0001k\u001ahkk4\u0006\u0000eif";
        objectArray[131] = "(OU\u000191)M\u000f\u0004PrP\u0011Z\u000b? 0\u0001\u0019\u0002o^0O\u0015\u0015.> \f\u001cEP";
        objectArray[132] = "Mv@\u000e&\u0015I \nB\u0017DY\u0000\u0017SrT\"-OOx[B=\fF(%K7\u000fTkD]=\b\u0002\u0017";
        objectArray[133] = "f\tpodf5\u00110;\u0004P\u0017 \u0010KBW\u001b{|p8q6\u0001/hx%";
        objectArray[134] = "H\u001b^QI.R^VF3^l,*b~Wje\u0018]\u000bcLZ\u0002\u0018\u0003t";
        objectArray[135] = "\f;MG\u0016\\\u00024\u0017[qS\u0019\u0001FB\nS\u001c4j^\u001b2\u000e7U\u0003HBY2D\u0001q[\u0018'EE\u0010M\u0012 \u00139";
        objectArray[136] = "\u001e-\u0014:Q<\u0018&\u0014'7 \u001d?-#S<\u0016CH(U \u001b\u007fOw\r?{";
        objectArray[137] = "W\r)T\u0012#\u0006Kk\u001dx\u01c4mVl\u0010\u0013'\u0012Z5\u0012\u0014";
        objectArray[138] = "PMa|\u0003:C^#uhiWMVm\u0001j[\\\u007fk2Ip1fg\u0007cQ\nt|Uc:N{'\n:CR{w\u0002\u0006ZKyk\u0017;^\tyth=XSxwT:\u0007\u000bg\u0017";
        objectArray[139] = "{D\u001a3\t\u001d*\u0002Xzc\u0454A\u001f_w\b\u0019>\u0013\u0006u\u000f";
        objectArray[140] = "H\u001a\u0007$Q~\u000b\u0001Y,2\u0012<5,\u0002mCH\u001a\u0007$Q~\u000b\u0001Y,";
        objectArray[141] = "m\riK6c.Cp\u001dOFSpD<\u0013\rm\riK6c.Cp\u001d";
        objectArray[142] = "'\u0010Cmw\"vV\u0001$\u001d\u056a\u001d\u0018Zny3~W^/";
        objectArray[143] = "\u0019\u0016\u0002~\u0006:Z\r\\veX`<1Re>K\u0012\f|X}PL\u0004";
        objectArray[144] = "@!\\\u00164E\u0017$M\u0014\rPA3FKab\u0011p\u001d\u001d\rYB5\u001c\u0015}\u000eG$\u001e,mOL3Y\u0011i\rL,&";
        objectArray[145] = "\u00018\u0004+t\u000f\u000f7^7\u0013\u0000\u0014\u0004\u000b5r\n\u000b7+3o\u0000\u0013+f9}\u001bUc\u0016nx\nWZ\u000f/m\u000b\u0013;\u0019%j]o";
        objectArray[146] = "`\u001cRjU./\u0018\u0013\u000eS ,%\u0000oZ'7\u0000,iP P\u0001\u00176N7o\u001bR>YM";
        objectArray[147] = "\u001fM\fG4k\u001eJXZ\u000fr\u001f)\u000eIde\u0012TSBao";
        objectArray[148] = "f|>!B_b*tms\u000er\tup\u001e\teGo/\u0002\u0000w'\u007fl\u000bP\t.uo\u0019\u0013h8\u007fhOo";
        Object[] objectArray2 = objectArray;
        objectArray[149] = "{'O!My*x^+!\u01e6DeU Hsxw\u000b.XC l\u0001jD/!tX(!";
    }

    private static Class calcClass_426(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerUtil.calcInt_546(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1278(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1279(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1280(long l, long l2) {
        int n = PlayerUtil.calcInt_546(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerUtil.calcClass_426(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerUtil.calcClass_426(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerUtil.calcField_1278(clazz3, string2, clazz2)) != null) {
                    PlayerUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerUtil.calcField_1279(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerUtil.calcClass_426(1033690497610746L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1278(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1279(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1280(long l, long l2) {
        int n = PlayerUtil.calcInt_546(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = PlayerUtil.calcClass_426(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerUtil.calcClass_426(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerUtil.calcMethod_1278(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerUtil.calcClass_426(1033690497610746L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerUtil.calcMethod_1279(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerUtil.calcClass_426(1033690497610746L, 0L);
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

    private static MethodHandle calcMethodHandle_426(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'V' || c == '\u00b5' || c == 'a' || c == '\u00da') {
                field = PlayerUtil.calcField_1280(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00b5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerUtil.calcMethod_1280(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_550(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerUtil.calcMethodHandle_426(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_610(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerUtil.class, "calcObject_549", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerUtil.class, "calcInt_545", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(PlayerUtil.class, "calcObject_550", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

