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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ClipContext;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.BlockPosUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AABBUtil
extends ToggleableModule {
    private int intValue;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting_1;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Float> numberSetting_2;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_3;
    private final NumberSetting<Integer> numberSetting_4;
    private final NumberSetting<Integer> numberSetting_5;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-69)
    private void setEventMove(EventMove var1_2) {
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

    private boolean calcBool_116(Entity class_12972, BlockPos object) {
        long l = longValue ^ 0x523DAF64599BL;
        AABBUtil aABBUtil = aABBUtil2;
        AABBUtil aABBUtil2 = object;
        object = aABBUtil;
        Minecraft class_3102 = Globals.Minecraft;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        ClientLevel NarrationElementOutput = class_3102.level;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        ClipContext class_39592 = new ClipContext(((Entity)class_7462).method_73189(), Vec3.method_24953((Vec3i)aABBUtil2), ClipContext.class_3960.COLLIDER, ClipContext.class_242.NONE, class_12972);
        if (((BlockGetter)NarrationElementOutput).method_17742(class_39592).method_17783() == HitResult.class_240.MISS) {
            return (3 & 5) != 0;
        }
        return false;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x25D1A9B80442L;
        this.intValue = 3 ^ 3;
    }

    public AABBUtil() {
        long l = longValue ^ 0x32D112871AEBL;
        long cfr_ignored_0 = 0x32BF5DCB2928B195L ^ l;
        long cfr_ignored_1 = 0x3F28682BF435487EL ^ l;
        super("Anchor", "Stops your movement when you are over a hole", ModuleCategory.COMBAT);
        AABBUtil aABBUtil = this;
        long cfr_ignored_2 = 0x95AA78F826B4E7AL ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("Height", 2, 3 & 5, 5);
        AABBUtil aABBUtil2 = this;
        long cfr_ignored_3 = 0x3D7F9477BA57085DL ^ l;
        aABBUtil.booleanSetting_4 = new BooleanSetting("Center", (3 & 5) != 0);
        AABBUtil aABBUtil3 = this;
        long cfr_ignored_4 = 0x645F240194EFCC11L ^ l;
        this.booleanSetting_5 = new BooleanSetting("RayTrace", (4 ^ 5) != 0);
        AABBUtil aABBUtil4 = this;
        long cfr_ignored_5 = 0x4D71DDDA20211573L ^ l;
        this.numberSetting_4 = new NumberSetting<Integer>("Range", 2 & 5, 3 >> 2, 3);
        AABBUtil aABBUtil5 = this;
        long cfr_ignored_6 = 0x45B3A4B69BC7BB6FL ^ l;
        this.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(0.2f), Float.valueOf(0.1f), Float.valueOf(0.25f));
        AABBUtil aABBUtil6 = this;
        long cfr_ignored_7 = 0x45DF31AD5210A1F0L ^ l;
        this.booleanSetting = new BooleanSetting("Descend", (3 ^ 3) != 0);
        AABBUtil aABBUtil7 = this;
        long cfr_ignored_8 = 0x7721D0EC261B8FD3L ^ l;
        this.numberSetting_2 = new NumberSetting<Float>("Speed", Float.valueOf(0.1f), Float.valueOf(0.1f), Float.valueOf(1.0f));
        AABBUtil aABBUtil8 = this;
        long cfr_ignored_9 = 0x2CC6607100BD35A0L ^ l;
        long cfr_ignored_10 = 0x665F6AEFD88234DL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Doubles", "Descend into double holes", 5 >> 3);
        AABBUtil aABBUtil9 = this;
        long cfr_ignored_11 = 0x36718769EF6B96A1L ^ l;
        this.booleanSetting_2 = new BooleanSetting("AutoDisable", (3 & 4) != 0);
        AABBUtil aABBUtil10 = this;
        long cfr_ignored_12 = 0x6BA408C4D1CD21B1L ^ l;
        long cfr_ignored_13 = 0xC5D58B3D633E920L ^ l;
        this.booleanSetting_1 = new BooleanSetting("PitchControl", "Only descend while looking at set pitch", (3 & 4) != 0);
        AABBUtil aABBUtil11 = this;
        long cfr_ignored_14 = 0x3F068DEAB6421CB0L ^ l;
        long cfr_ignored_15 = 0x567C6A6D111AD5CL ^ l;
        long cfr_ignored_16 = 0x46EC2E9F3801D4DL ^ l;
        long cfr_ignored_17 = 0x78BB6C365A4D36D5L ^ l;
        this.numberSetting_5 = new NumberSetting<Integer>("Pitch", 45, -90, 90);
        AABBUtil aABBUtil12 = this;
        long cfr_ignored_18 = 0x582082073FE4B97DL ^ l;
        long cfr_ignored_19 = 0x31E34F9FEDAAAEA9L ^ l;
        long cfr_ignored_20 = 0x3107B057C2D896A5L ^ l;
        this.numberSetting_3 = new NumberSetting<Integer>("Delay", 30, 5 >> 3, 60);
        this.intValue = 2 & 5;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.numberSetting_4;
        settingArray[3 >> 1] = this.booleanSetting_5;
        settingArray[2] = this.numberSetting;
        this.booleanSetting_4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[3 & 4] = this.numberSetting_2;
        this.booleanSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[3 >> 1];
        settingArray3[3 >> 2] = this.numberSetting_5;
        this.booleanSetting_1.addSubSettings(settingArray3);
        long cfr_ignored_21 = 0x701CC56F7F9D47AAL ^ l;
        Setting[] settingArray4 = new Setting[7];
        settingArray4[3 & 4] = this.numberSetting_1;
        settingArray4[3 & 5] = this.booleanSetting_4;
        settingArray4[2] = this.booleanSetting;
        settingArray4[3] = this.booleanSetting_3;
        settingArray4[4] = this.booleanSetting_2;
        settingArray4[5] = this.booleanSetting_1;
        long cfr_ignored_22 = 0x72E6B004A921A582L ^ l;
        settingArray4[6] = this.numberSetting_3;
        this.registerSettings(settingArray4);
    }

    private boolean calcBool_117(BlockPos object) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x7819E69AB32AL;
                        int[] nArray = AutoTotem.getIntArray_18();
                        AABBUtil aABBUtil = aABBUtil2;
                        AABBUtil aABBUtil2 = object;
                        object = aABBUtil;
                        bl2 = BlockPosUtil.calcBool_2((BlockPos)aABBUtil2);
                        if (nArray != null) break block2;
                        if (bl2) break block3;
                        bl = (Boolean)object.booleanSetting_3.getValue();
                        if (nArray != null) break block4;
                        if (!bl) break block5;
                        bl = BlockPosUtil.calcBool_4((BlockPos)aABBUtil2);
                        if (nArray != null) break block4;
                        if (!bl) break block5;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AABBUtil.longValue = VectorUtil.calcUtil3_2(-1518388336092918400L, 7177114128366080036L, MethodHandles.lookup().lookupClass()).calcLong_10(43048737904527L);
                        AABBUtil.listOfObject = new Object[104];
                        AABBUtil.listOfString_2 = new String[104];
                        AABBUtil.doVoid_846();
                        AABBUtil.map = new HashMap<K, V>(13);
                        var11 = AABBUtil.longValue ^ 59287283612244L;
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
                        var20_3 = new String[16];
                        var18_4 = 0;
                        var17_5 = "n\u0000S\u00eejR\u009dHl\u00f0\u00def\r\u0003\u0085X\u008b\u00890\u0093\u0093}\u00cf-\u00e7RS\u008fB\u0016a\u0000\u0010\u00a3\u00a19\u0004`\u0090\u00c5\u00a7e\u00e9\u00dd0\u00b3\u0003\u00ac\u009d\u0010\u00e0\u00eb3i\u00d2.L5\u00e5\u0012\u00eb0\u0000\u007f\u00be9 \u0096\u008a\u0000\u00a0\u00da\u00e8W=\u00adxG\u00be\u00f4\u00b0CF\u0092\u00b0\u0010&\u00ec\u00b8\u008eG\u0086l\u00f0a\u00c0\u00d5_`\u0010v\u001a<vo\u00fd\u00f0[j\u00fc7\u00cd\u007fB\u00ab\u00e4\u0010`\u009c\u00b4jfb\u00a3\u00e5\\\u00053\u00b8A6R\u0002 \u00d1;\u0017\\\u00f4\u00e0\u00c8\u0090\u00cayQ|^\u00f41\u00ea-3\u0097|\u00ber\u0004\u0010)\u00e9\u00cex\u00d0m2\u00de03D\u00fb#\u00ff\u00ec~p\u0002\u0097(w\u00bfC\u001a\u0012\u00a5\u00b8\u00ad\bL\u0000\u00c5}#\u00c2v\u00fc\u001a\u00fa\u0019\u00e6\u00af\u0088\u00b3\u008b\u00d7\u00a7\u00b6\u008f\u00a3\u0098\u00e1\u0092\u00c2\u00f9S\u009f\u0010xS\u0096s-\u00a2\f\u00ee\u0012+?u\u0007\u00f0\u00b4Y\u0010.\u00a1\u00ff^\u00c2\u00be\u00ab\u00fb\u00a81^\"#\u00a0\u00df\u0012\u0010\u0005p\u0081\u00bd\u00e2\u00ee\u00cf\u00b3\u0000\u00f9V\u0002\u00db!;h\u0010\u00d5\u009a\\p\u0004\u00e9\u00acg\u00ea\u008fE\u00b7Kl<\u00f6\u0010\u00102:*'\u0095\u0092\u0018\u0006\u0085\u00cc\u0005\u001eke\u00fcH5X\u001e\u00a3X\u00c8\u00ac\u00a3E\n*\u00d9\u00bf\u00f2\u00bb]\u00d75\u00d2\u00f9C\u00880\u008e\u00ea\u009bh\u0016u\u0005z\u00c5Xm\u00ec\u00e5R\u009b}y\u00ad\u00a3\u0006\u0091\u00a3D)\u00ef/\u0002\u00e5?mv\u00ca;g\u00e5\u00b5\u0095\u00ee{\u00f1\u00f52\u0006\u00ae\u0083\u00d2\u00f4t\u0080";
                        var19_6 = "n\u0000S\u00eejR\u009dHl\u00f0\u00def\r\u0003\u0085X\u008b\u00890\u0093\u0093}\u00cf-\u00e7RS\u008fB\u0016a\u0000\u0010\u00a3\u00a19\u0004`\u0090\u00c5\u00a7e\u00e9\u00dd0\u00b3\u0003\u00ac\u009d\u0010\u00e0\u00eb3i\u00d2.L5\u00e5\u0012\u00eb0\u0000\u007f\u00be9 \u0096\u008a\u0000\u00a0\u00da\u00e8W=\u00adxG\u00be\u00f4\u00b0CF\u0092\u00b0\u0010&\u00ec\u00b8\u008eG\u0086l\u00f0a\u00c0\u00d5_`\u0010v\u001a<vo\u00fd\u00f0[j\u00fc7\u00cd\u007fB\u00ab\u00e4\u0010`\u009c\u00b4jfb\u00a3\u00e5\\\u00053\u00b8A6R\u0002 \u00d1;\u0017\\\u00f4\u00e0\u00c8\u0090\u00cayQ|^\u00f41\u00ea-3\u0097|\u00ber\u0004\u0010)\u00e9\u00cex\u00d0m2\u00de03D\u00fb#\u00ff\u00ec~p\u0002\u0097(w\u00bfC\u001a\u0012\u00a5\u00b8\u00ad\bL\u0000\u00c5}#\u00c2v\u00fc\u001a\u00fa\u0019\u00e6\u00af\u0088\u00b3\u008b\u00d7\u00a7\u00b6\u008f\u00a3\u0098\u00e1\u0092\u00c2\u00f9S\u009f\u0010xS\u0096s-\u00a2\f\u00ee\u0012+?u\u0007\u00f0\u00b4Y\u0010.\u00a1\u00ff^\u00c2\u00be\u00ab\u00fb\u00a81^\"#\u00a0\u00df\u0012\u0010\u0005p\u0081\u00bd\u00e2\u00ee\u00cf\u00b3\u0000\u00f9V\u0002\u00db!;h\u0010\u00d5\u009a\\p\u0004\u00e9\u00acg\u00ea\u008fE\u00b7Kl<\u00f6\u0010\u00102:*'\u0095\u0092\u0018\u0006\u0085\u00cc\u0005\u001eke\u00fcH5X\u001e\u00a3X\u00c8\u00ac\u00a3E\n*\u00d9\u00bf\u00f2\u00bb]\u00d75\u00d2\u00f9C\u00880\u008e\u00ea\u009bh\u0016u\u0005z\u00c5Xm\u00ec\u00e5R\u009b}y\u00ad\u00a3\u0006\u0091\u00a3D)\u00ef/\u0002\u00e5?mv\u00ca;g\u00e5\u00b5\u0095\u00ee{\u00f1\u00f52\u0006\u00ae\u0083\u00d2\u00f4t\u0080".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = AABBUtil.calcString_820(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "J^\u00e4\u007f\u00e3+\u00e5\u0082\u00a5\u00bf'cO{]|B\u00b4\u00c6\u008f\u009ac\u008a\u0080\u0080\u00f2,2\u00f7\u0017\u00ba\u00ear\u00a0\u0015\u0096Z\u0017\u00e1C\u00e2U\u0004\u00c3C\u00d5\u008d\u0011\u0081m\u00ab\u00b0;\u00a1\u00ef\u00fd\u00e1o=B-\u00d8\u00b9\u008diM\u0015\u00c1\u008cX\u00016\u00f9\u0086@\u001e A\u00f3\u00bc\u0010F\u00c2\u00f3\u008ce\u0018\u00da$\u00ce\u00c3{s\u00bd\u009er\u00cc";
                            var19_6 = "J^\u00e4\u007f\u00e3+\u00e5\u0082\u00a5\u00bf'cO{]|B\u00b4\u00c6\u008f\u009ac\u008a\u0080\u0080\u00f2,2\u00f7\u0017\u00ba\u00ear\u00a0\u0015\u0096Z\u0017\u00e1C\u00e2U\u0004\u00c3C\u00d5\u008d\u0011\u0081m\u00ab\u00b0;\u00a1\u00ef\u00fd\u00e1o=B-\u00d8\u00b9\u008diM\u0015\u00c1\u008cX\u00016\u00f9\u0086@\u001e A\u00f3\u00bc\u0010F\u00c2\u00f3\u008ce\u0018\u00da$\u00ce\u00c3{s\u00bd\u009er\u00cc".length();
                            var16_7 = 80;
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
                            var20_3[var18_4++] = AABBUtil.calcString_820(var21_9).intern();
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
                AABBUtil.listOfString = var20_3;
                AABBUtil.listOfString_1 = new String[16];
                AABBUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "\u00b9\u0098\u00b7\u00e6\u00be\u00c2\u0015\u00eb\u0010\u0015\u00bb\u00ae[u\u00b5\u00a2\u00da\u00fdv>\u00b0\u00fa<\u00f1\u00b5\u00a1P-64\u008e4l\u0010l\u0018\u008e&b\"";
                var5_15 = "\u00b9\u0098\u00b7\u00e6\u00be\u00c2\u0015\u00eb\u0010\u0015\u00bb\u00ae[u\u00b5\u00a2\u00da\u00fdv>\u00b0\u00fa<\u00f1\u00b5\u00a1P-64\u008e4l\u0010l\u0018\u008e&b\"".length();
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
                    var4_14 = "\u00c0\u001e\u00b3\u00b6\u00db5\u00cc\u00ff\u00005ix\u00a5\u00f2rB";
                    var5_15 = "\u00c0\u001e\u00b3\u00b6\u00db5\u00cc\u00ff\u00005ix\u00a5\u00f2rB".length();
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
        AABBUtil.listOfLong = var6_12;
        AABBUtil.listOfInteger = new Integer[7];
        AABBUtil.listOfString[4] = "fz7n\u00ac\u009f\u00c5\u00a1";
        AABBUtil.listOfString[8] = "\u0098\u0080py\u0096\u00d5\u00c5\u00c7";
        AABBUtil.listOfString[15] = "O){\u00dc\u0094\u00ea\u009ex";
        AABBUtil.listOfString_2[2] = "java/lang/Boolean";
        AABBUtil.listOfString_2[23] = "java/lang/Float";
        AABBUtil.listOfString_2[25] = "java/lang/Void";
        AABBUtil.listOfString_2[27] = "java/lang/Integer";
        AABBUtil.listOfString_2[37] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_397(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_820(byte[] byArray) {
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

    private static String calcString_821(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C09;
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
            AABBUtil.listOfString_1[n2] = AABBUtil.calcString_820(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1040(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AABBUtil.calcString_821(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1181(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1031(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x605D;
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
            AABBUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1032(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AABBUtil.calcInt_1031(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1182(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1033(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 43;
            case 2 -> 46;
            case 3 -> 0;
            case 4 -> 18;
            case 5 -> 40;
            case 6 -> 38;
            case 7 -> 44;
            case 8 -> 32;
            case 9 -> 59;
            case 10 -> 62;
            case 11 -> 10;
            case 12 -> 2;
            case 13 -> 33;
            case 14 -> 7;
            case 15 -> 51;
            case 16 -> 1;
            case 17 -> 56;
            case 18 -> 6;
            case 19 -> 5;
            case 20 -> 55;
            case 21 -> 41;
            case 22 -> 48;
            case 23 -> 49;
            case 24 -> 12;
            case 25 -> 34;
            case 26 -> 29;
            case 27 -> 11;
            case 28 -> 27;
            case 29 -> 61;
            case 30 -> 36;
            case 31 -> 35;
            case 32 -> 17;
            case 33 -> 24;
            case 34 -> 15;
            case 35 -> 25;
            case 36 -> 30;
            case 37 -> 14;
            case 38 -> 28;
            case 39 -> 26;
            case 40 -> 50;
            case 41 -> 4;
            case 42 -> 19;
            case 43 -> 22;
            case 44 -> 52;
            case 45 -> 20;
            case 46 -> 54;
            case 47 -> 37;
            case 48 -> 23;
            case 49 -> 9;
            case 50 -> 57;
            case 51 -> 31;
            case 52 -> 21;
            case 53 -> 45;
            case 54 -> 3;
            case 55 -> 8;
            case 56 -> 16;
            case 57 -> 63;
            case 58 -> 13;
            case 59 -> 47;
            case 60 -> 42;
            case 61 -> 39;
            case 62 -> 58;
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
        AABBUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_846() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "LCr(\u00142PYpt\u000e&@Z;e\n.F_a(\u000f*S];G";
        objectArray[1] = "\r0U7^\u0000\r0BkR\u000f\u0017{BuR\u001a\u0010\n\u0013*\u0000Q";
        objectArray[2] = Boolean.TYPE;
        AABBUtil.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "\u0015\t\u0000yk!\t\u0013\u0002%q5\u0019\u0010I4v&\u001fU\u00142m \u0013\u0015\u0000yJ1\u000e\u000f\u000e9~";
        objectArray[4] = "+X\u001co\u000bB W\r jL+\\\tz";
        objectArray[5] = "\u0005\\Pxa\"\u0019FR${6\tE\u00195\u007f>\u000f@Cxz:\u001aB\u0019\u045a";
        objectArray[6] = "/9}T]G3#\u007f\bGS# 4\u0019@@%ei\u001f[F)%}Tm]/'\u007f\u001bAa%?n\u0013AU";
        objectArray[7] = "\u0003|f\u001f\u0018{\bswPtx\u0006qu\u001fX";
        objectArray[8] = "C\u0001:MyN_\u001b8\u0011cZO\u0018s\u0000gRI\u001d)MbV\\\u001fs\u01ce";
        objectArray[9] = "G\u0012";
        objectArray[10] = "v^@\u0002\u0005\u0016v^W^\t\u0019l\u0015W@\t\fkd\u0005\u0019Y";
        objectArray[11] = ".\b:t4X.\b-(8W4C-68B32}cl\bd\u000e\";*B\u001f^wli";
        objectArray[12] = "<`b->=<`uq22&+uo2'!Z%:fmvfzb '\r7\"1";
        objectArray[13] = "\u0019sp52m\u0019sgi>b\u00038gw>w\u0004I7\"i1";
        objectArray[14] = "\u0004G\u001a\u007fgB\u0004G\r#kM\u001e\f\r=kX\u0019}\\b3\u000f\tN\u000f\"ytX\u0016^";
        objectArray[15] = "G|4]u{G|#\u0001yt]7#\u001fyaZFrG+";
        objectArray[16] = "l?\u0016\u0013L\u001al?\u0001O@\u0015vt\u0001Q@\u0000q\u0005P\u000e\u0019A";
        objectArray[17] = "b`\u001d\u001ds@b`\nA\u007fOx+\n_\u007fZ\u007fZZ\u0002.";
        objectArray[18] = ",G~/t\t,Gisx\u00066\fimx\u00131}=5/";
        objectArray[19] = "\u001e\u0000-vrn\u001e\u0000:*~a\u0004K:4~t\u0003:ok'";
        objectArray[20] = "VwjX\u0013\u0002Jmh\u0004\t\u0016Zn#\u0015\r\u001e\\kyX\u0000\u0007P+J\u001a\u000e\u0015Xi~";
        objectArray[21] = "$\u0019&rVU$\u00191.ZZ>R10ZO9#ae\u000e\u0005";
        objectArray[22] = "*974+[!6&{C[/95";
        objectArray[23] = Float.TYPE;
        AABBUtil.listOfString_2[23] = "java/lang/Float";
        objectArray[24] = "]'b\u0006\u001cht\u001e~\u001c\u001e4n\nn\u001fU%i\u0019hZ\b#r\u001fd\u001a\u001chU\u000ey\u0000\u0012(aP";
        objectArray[25] = Void.TYPE;
        AABBUtil.listOfString_2[25] = "java/lang/Void";
        objectArray[26] = "\u000e0POu@\u0005?A\u0000\u0012B\u00104AK)";
        objectArray[27] = Integer.TYPE;
        AABBUtil.listOfString_2[27] = "java/lang/Integer";
        objectArray[28] = "V\f\u0011`dLJ\u0016\u0013<~XZ\u0015X-zP\\\u0010\u0002`wIPP\u0010+wML\f\u0013`{V]\u000b\u001a+8tV\u001a\u0003\"szX\n\u0013)yK@";
        objectArray[29] = "\u0017\bL\u0016&O\u000b\u0012NJ<[\u001b\u0011\u0005[;H\u001dTX] N\u0011\u0014L\u0016\u001aO\u0015\u0018NJ\u0007_\f\u000eBV3";
        objectArray[30] = "M\"\u0004uUOQ8\u0006)O[A;M8KSG>\u0017uFJK~\u0016/NVQ~*/BWw$\n7T";
        objectArray[31] = "^\u001c\u0006%t'U\u0013\u0017j\t?F\u0014\u001e#";
        objectArray[32] = "\u0010j^\t,R\fp\\U6F\u001cs\u0017D2N\u001avM\t?W\u00166_B?S\nj\\\t=H\u0012uXI:\t\u001ej^\t\u001cK\u0010{Ru;A\u001aj\\I=B";
        objectArray[33] = "KO&7iQWU$ksEGVozwMAS57zTM\u0013'|zPQO$7vK@H-|5iKY4u~";
        objectArray[34] = "bAWu=)KxKo?uQl[ltdV\u007f]))bMyQi=)jhLs3i^6";
        objectArray[35] = "a\u0006@\nN)}\u001cBVT=m\u001f\tGP5k\u001aS\n~";
        objectArray[36] = "Rp\\sQ0Y\u007fM<2=Ly";
        objectArray[37] = Double.TYPE;
        AABBUtil.listOfString_2[37] = "java/lang/Double";
        objectArray[38] = "\u0011C\u001b,h\u000e\rY\u0019pr\u001a\u001dZRau\t\u001b\u001f\tvs\u0017\r\u001f1cn\u0013+E\u0015ni";
        objectArray[39] = "r0E\u001cw4r0R@{;h{R^{.o\n\u0003\u0001\"";
        objectArray[40] = "k@<\"sKwZ>~i_gYuomWa\\/\"`Nm\u001c>zdPpAu|m_}W)\"DHa\\/AnHa";
        objectArray[41] = "\\7J7\u001cV@-Hk\u0006BP.\u0003z\u0002JV+Y7\u000fSZkK|\u000fWF7H7\u0003LW0A|@w\\\"Ju\u000bBQ)HT\u0001GF)H";
        objectArray[42] = "\u0012\u0016\u001dN5S\u0012\u0016\n\u00129\\\b]\n\f9I\u000f,XRa\r";
        objectArray[43] = "AF\u001fzuq\u0001\u0013\u0012t\u0016\u0153}F\u001fg.jD\u0017Oej";
        objectArray[44] = "-\u001dV\u001e\u001c\f{\u000fS\u0005a\f+\u001d\u000e\u0007\r>|]SY\\i\u007fZW\u0007\u0003S?\u000b\u0001\u001aa";
        objectArray[45] = "O\u0004.sp+\u0014\u000f#>\u001f\u0011(\u0017=!\u007f2R\u001a,6&MG\u001105!/Y\u0014'(\u001f";
        objectArray[46] = "$\u0012\u0015f\u0001Lo\fN/d\u0018r\u0018/ \u000e*s\b\b<\u0002\u001eet\u0012&\u001d\fg\u000e\u00174\r\u001d\u001e\u0014\u0005`Y\u0001#\u0018\u0012%\u0014q";
        objectArray[47] = "Q\u0017h+?\u001f\u0010\u0012cjY\u0010\r\u0001o}5\"YB0*bu\tCc'cI\u000fF0~Y";
        objectArray[48] = "_(H7\t9\u0001!G/y%W,V(>5>*B/\u001d+S8@|\u0016[_(H7\t9\u0001!G/y";
        objectArray[49] = "\u0006JI*^QYO\u000f|'~#a~\u0004{5\u0006JI*^QYO\u000f|";
        objectArray[50] = "66:\u0013;\u007f)<)\u0015B<U)(\r0ji<-\u0015r\u00101/(\u001d8,$*0_B";
        objectArray[51] = "38v?)vx&-vL$d\"Im(6d^,h|1ie}x<1\t";
        objectArray[52] = "Q(Gz\u0014Q\u0011}Jtw\u00d4mw\u0014\"\u0010]Ve\u000fvH";
        objectArray[53] = "\b FsIzHuK}*\u055d4 Fn\u0012a\rq\u0016lV";
        objectArray[54] = "\u0010^\u0005\u001cYyFL\u0000\u0007$y\u0016^]\u0005HKA\u001e\rX\u0014\u001cBS_\u0000V,AAR\u001b$";
        objectArray[55] = "f\u0015dU\t\u001b}\u0017\"Qx\u0007m\n;Z/P2W`6\u0014\bf\u000e!U\u0003\u0006t\r";
        objectArray[56] = "$\u001fC^~)g\u0003A\u000b\u000e}~\u0019K\tgqG\u0017K\u0019c\u0017 \u000fM\u0006|'#\u001d@\u001d\u000e";
        objectArray[57] = "F\u0017d\tKgDTv^t\u019b{Vq[\u0011?\u001b\u0019n_\u000e\u0001";
        objectArray[58] = "FS1d&!\u0010A4\u007f[!@Si}7\u0013\u0012\u00140*jDD]du\"%\u0014J1b[";
        objectArray[59] = "6x{D[1v)-Y9nb?\"DU\\6{z\u0013\u0007\u000bm*(GIf\u007f({L924z%A\u0003re,8#";
        objectArray[60] = "^&\u0013kI\u001d\b4\u0016p4\u001dX&KrX/\u000fa\u0010/\rxLk\u0017.[\u001eT:@o4";
        objectArray[61] = "JJ>^G\u0018\u001a]kI>\u001cND3VR.\u0019\u0004b\f\u0005yI[>QA\u0003DJ)\b>\u0010QU<H_@F\u0000+1";
        objectArray[62] = "l>BMs`'a\u0013\u0010Ngz|. 7-+;\u0010F/||z\u007f@?!*pBL(dg\u0000";
        objectArray[63] = "v\u000b\u0019z=A&\u001cLmDN~\u0014\u0010y\u0013\u0019$DN\u0015=\u0011#B\u001bs%@t\u0003";
        objectArray[64] = "4\u0015@\u001f\b|w\tBJx<`\u0010QH?,\tM]G\u001a09NOJ\u0001B4\u0015@\u001f\b|w\tBJx";
        objectArray[65] = "lN:Oi\u000e/KuB\u0018\u0018pYd@udwG6\u0019hY{PsT\u0018";
        objectArray[66] = "M0y\u001bTI\ret\u00157\u0170q0y\u0006\u000fRHa)\u0004K";
        objectArray[67] = "[t'd\\\u0013\u0010+v9a\u0014M6H\t\u0018^\u001cquo\u0000\u000fK0\u001ai\u0010R\u001d:'e\u0007\u0017PJ";
        objectArray[68] = "*h[\u001f7i>#UYKu tL\u001a\u0015r nHf$w*j\u001b\u0004:r=w%";
        objectArray[69] = "Q\u0010\\l\u0005\u001a\u0011EQbf\u03b8m\u0010\\q^\u0001TA\fs\u001a";
        objectArray[70] = "\u000f\fYb \u0010Y\u001e\\y]\u0010\t\f\u0001{1\"^KZ%bu\u001dA]'2\u0013\u0005\u0010\nf]";
        objectArray[71] = "H]\f/\u007f\u000b\b\b\u0001!\u001c\u03b2tX\u0006q{\u000bN\u0018W'fiM\u0010_*nYN\u0002R1\u001c";
        objectArray[72] = "w.4\u001cCw7,5T,k&%*\u0000{<|t~l\u001cc=8!\u001e\\a<p";
        objectArray[73] = "nkJ8\b;7nL[\u0176\u00035m\r<W9u<[!5:}4V)\u00059o9M[";
        objectArray[74] = "\u001d\n!\u000b\u0011H\u0006\bg\u000f`T\u0016\u0015~\u00047\u0003HB&h\u000bFO\u0006g\r]TJ\u001d";
        objectArray[75] = "kq%\tYub=(X;fy7\u0019H\n3(#\u007fP[diL`\u0000\u00074|*xQPu\u0013";
        objectArray[76] = "xt\u0018F\u0019dfdX\u001eb6er\u0001Zb$0'_M\u0004<ap\u001e\"\u001bl= \u000bD\u0003=jad[Sa:t\u0002C\u00026{\u001b\u001d\u0013^fn}\u0005B\t'\u0001";
        objectArray[77] = "&i\u007fLnUf<rB\r\u023d\u001ai\u007fQ5N#8/Sq";
        objectArray[78] = "\u0014\u0010Fg}\u0002KEIc\u0014QqD\u0015xf\u0007MQ\u0010`$}\u0015B\u0015hnA\u0000G\r*\u0014";
        objectArray[79] = "\n\u000b 5!GJ^-;B[6Ux8&U[Gzk-";
        objectArray[80] = "4\u0001aW\u007f4j\bnO\u000f73\u001d\\Lk+8a`Le2%\frN69U";
        objectArray[81] = "]\u00011\u007fWnAG3|mvVT0y\u0011aA`<~\u0011m]T*\u0002\u000bwBF(x\u000eeRWQb\u001c1\u0006Kln\u000btK;";
        objectArray[82] = "\f/MX+&\n*\u001e\u0001\u0011t\u0004|E\tF#^*\u001aex$\t,\u001bY~!Zu";
        objectArray[83] = "r\u0006Q&\u001d#2S\\(~\u0089NY\u0002~\u0019/uK\u0019*A";
        objectArray[84] = "\u001bow-j\u001eKx\":\u0013\u0011\u0013p~.DFI \"BjNN&u$r\u001f\u0019g";
        objectArray[85] = "0SvAP5p\u0006{O3\u052c\f\f%\u0019T97\u001e>M\f";
        objectArray[86] = ".cZ?[nwf\\\\\u054bVue\u001d;\u0004l54K&fowgC>\\/&1^\\";
        objectArray[87] = "d;V%,d$j\u00008N;0|\u000f%\"\td8W|\u007f^?i\u0005&>3-kV-N<4j\u000b2#.69\u0000B,77d\u001f/>5doo{ug:bU;$1'\u0000";
        objectArray[88] = "3CXKO;w\u0015\u0019S5o$SDLY]x\u001e\u0015+Of5O^\u001a\u000b0tW$QYv)U\u0015\u0015\u000f71/";
        objectArray[89] = "Z\"&q\u001cH\u0019?<4\u007fB\u00040!#(\u0015Z`x\u007f\u007f\u0013\u001a>{,\u001bP\u0007$>";
        objectArray[90] = "'\u0012%:` 3Y+|\u001c, \r&.[<I\u00067-el+\u00182:xR'\u0012%:` 3Y+|\u001c";
        objectArray[91] = "R\u00103]&/\u0012E>SE\u03e0nO`\u0005\"#U]{Qz";
        objectArray[92] = "j#pG?\u007f.u1_E+}3l@)\u0019)w4\u001aE'b\"c^$wuwt'";
        objectArray[93] = "v(\u0014\u0005\f; :\u0011\u001eq;p(L\u001c\u001d\t&j\u0010FL^r8B\u0002O<l=U\u001fq";
        objectArray[94] = "KQ!Og\u0013\u0000\u000ep\u0012Z\u0014]\u0013L\"#^\fTsD;\u000f[\u0015\u001cB+R\r\u001f!N<\u0017@o";
        objectArray[95] = "\u0017d\bg\u0017\u0012Na\u000e\u0004\u04f3*LbOcH\u0010\f3\u0019~*\u0013\u0004;\u0014v\u001a\u0010\u00166\u000f\u0004";
        objectArray[96] = "3Ao?T+s\u0014b17\u0012\u000f\u001e<gP'4\f'3\b";
        objectArray[97] = "\u0015)]\u001fZ9U|P\u00119\u041b)i\u000e\u0015\\aU$\\@U[\u0010.U\u001f[aP\u007f\u0003\u00029bXw\u000e\n\taJz\u0015x";
        objectArray[98] = "cpo\u0006|-6 ~PA&e\u001auNz \u007fhnL<$";
        objectArray[99] = "zPQ+p4:\u0005\\%\u0013?FS\u0001|m4w\f\u00015yVy\rP2qg&\r\u0019&\u0013";
        objectArray[100] = "uc$nO\nbm6m1\ft~.`]> =q;\u000biw<<hPX$s)x1Xse\u007fa[\u0019vn>\u0007";
        objectArray[101] = "\u0012,\u0018@33YsI\u001d\u000e \u0004nt-w~U)JKo/\u0002h%";
        objectArray[102] = "5\u0017\u0014Y\u0003\fuB\u0019W`+\t\u0017\u0014DX\u00170FDF\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[103] = "_C.\u0011#l\u001f\u0016#\u001f@\u0243c\u001c}I'`X\u000ef\u001d\u007f";
    }

    private static Class calcClass_751(long l, long l2) {
        Class<?> clazz = null;
        int n = AABBUtil.calcInt_1033(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AABBUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2253(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2254(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2255(long l, long l2) {
        int n = AABBUtil.calcInt_1033(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AABBUtil.calcClass_751(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AABBUtil.calcClass_751(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AABBUtil.calcField_2253(clazz3, string2, clazz2)) != null) {
                    AABBUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AABBUtil.calcField_2254(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AABBUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AABBUtil.calcClass_751(342041018753871L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2253(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2254(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2255(long l, long l2) {
        int n = AABBUtil.calcInt_1033(l, l2);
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
                clazz3 = AABBUtil.calcClass_751(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AABBUtil.calcClass_751(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AABBUtil.calcMethod_2253(clazz, string, clazz2, n2, classArray2)) != null) {
                        AABBUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AABBUtil.calcClass_751(342041018753871L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AABBUtil.calcMethod_2254(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AABBUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AABBUtil.calcClass_751(342041018753871L, 0L);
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

    private static MethodHandle calcMethodHandle_751(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '\u00e3' || c == '\u00c3' || c == 'y') {
                field = AABBUtil.calcField_2255(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AABBUtil.calcMethod_2255(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1041(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AABBUtil.calcMethodHandle_751(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1183(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AABBUtil.class, "calcObject_1040", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AABBUtil.class, "calcInt_1032", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AABBUtil.class, "calcObject_1041", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

