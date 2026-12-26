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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.level.ClipContext;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class BlockEntityUtil
extends ToggleableModule {
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting;
    private final ColorSetting colorSetting_1;
    private List<BlockEntity> list;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventPayload(EventPayload object) {
        block0: {
            long l = longValue ^ 0x600D60A522ECL;
            BlockEntityUtil blockEntityUtil = object2;
            Object object2 = object;
            object = blockEntityUtil;
            float f = ((EventPayload)object2).getFloat_10();
            Minecraft class_3102 = Globals.Minecraft;
            float f2 = f;
            LocalPlayer class_7462 = class_3102.player;
            Vec3 VanillaChestLoot = ((Entity)class_7462).method_5836(f2);
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            float f3 = f;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            Vec3 PlayerWallHeadBlock = ((Entity)ChatTypeDecoration).method_5828(f3);
            double d = PlayerUtils.getBlockReach();
            PlayerWallHeadBlock = VanillaChestLoot.method_1031(PlayerWallHeadBlock.x * d, PlayerWallHeadBlock.y * d, PlayerWallHeadBlock.z * d);
            Minecraft SaveAllCommand = Globals.Minecraft;
            if ((PlayerWallHeadBlock = BlockHitResultUtil.calcclass_3965_15(new ClipContext(VanillaChestLoot, PlayerWallHeadBlock, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, (Entity)SaveAllCommand.player), class_23382 -> {
                Iterator<BlockEntity> iterator;
                long l = longValue ^ 0x50FE7337EEC7L;
                BlockEntityUtil blockEntityUtil = iterator;
                iterator = blockEntityUtil.list.iterator();
                int n = AutoEat.getInt_73();
                while (iterator.hasNext()) {
                    BlockEntity class_25862 = (BlockEntity)iterator.next();
                    boolean bl = class_25862.method_11016().equals(class_23382);
                    while (bl) {
                        bl = 2 ^ 3;
                        if (n != 0) continue;
                        return bl;
                    }
                }
                return false;
            })).method_17783() != HitResult.class_240.BLOCK) break block0;
            Globals.Minecraft.hitResult = PlayerWallHeadBlock;
        }
    }

    public BlockEntityUtil() {
        long l = longValue ^ 0x37C965948FD4L;
        BlockEntityUtil blockEntityUtil = this;
        long cfr_ignored_0 = 0xAAA5369555AA42AL ^ l;
        long cfr_ignored_1 = 0x2A3224CF12ED6487L ^ l;
        super("GhostHand", "Allows you to interact with blocks through walls", ModuleCategory.PLAYER);
        BlockEntityUtil blockEntityUtil2 = this;
        long cfr_ignored_2 = 0x18F6EE771C80AEB1L ^ l;
        blockEntityUtil.booleanSetting = new BooleanSetting("Render", (2 ^ 3) != 0);
        BlockEntityUtil blockEntityUtil3 = this;
        long cfr_ignored_3 = 0x1BB6EC678EC77A5EL ^ l;
        blockEntityUtil2.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.RED, 0.2f));
        BlockEntityUtil blockEntityUtil4 = this;
        long cfr_ignored_4 = 0xAC65F9694B63E60L ^ l;
        blockEntityUtil.colorSetting_1 = new ColorSetting("SelectedColor", ColorUtils.transparency(Color.GREEN, 0.2f));
        BlockEntityUtil blockEntityUtil5 = this;
        blockEntityUtil.list = new ArrayList<BlockEntity>();
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.colorSetting;
        settingArray[4 ^ 5] = this.colorSetting_1;
        blockEntityUtil.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 & 4] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventRender3D(EventRender3D var1_1) {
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

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x789BAECB29EBL;
        BlockEntityUtil blockEntityUtil = object2;
        Object object2 = object;
        object = blockEntityUtil;
        ((BlockEntityUtil)object).list = super.getList();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private List<BlockEntity> getList() {
        var1_1 = BlockEntityUtil.longValue ^ 111183899417886L;
        var6_2 = this;
        var4_3 = new ArrayList<BlockEntity>();
        var3_4 = AutoEat.getInt_73();
        v0 = var5_5 = WorldUtils.getBlockEntities(3 >> 1).iterator();
        while (v0.hasNext()) {
            block13: {
                block11: {
                    block12: {
                        v1 /* !! */  = var5_5.next();
                        if (var3_4 == 0) {
                            if (v1 /* !! */  == null) {
                                v0 = var5_5;
                                continue;
                            }
                            v1 /* !! */  = this;
                        }
                        v2 = v1 /* !! */  instanceof MenuProvider;
                        if (var3_4 != 0) break block11;
                        if (v2 != 0) break block12;
                        v2 = this instanceof EnderChestBlockEntity;
                        if (var3_4 == 0) {
                            if (v2 == 0) {
                                v0 = var5_5;
                                continue;
                            } else {
                                ** GOTO lbl24
                            }
                        }
                        break block11;
                    }
                    var7_6 = this;
                    v3 = ((BlockEntity)var7_6).method_11016();
                    if (var3_4 != 0) break block13;
                    cfr_temp_0 = (double)Vec3Util.calcFloat_3((Vec3i)v3) - 1.74 - PlayerUtils.getBlockReach();
                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                if (v2 > 0) {
                    return var4_3;
                }
                var10_7 = this;
                v3 = ((BlockEntity)var10_7).method_11016();
            }
            4 ^ 5;
            var14_11 = PlayerUtils.getBlockReach();
            var13_10 = 2 & 5;
            var11_8 = v3;
            if (HolderUtil.calcclass_3965_7(var11_8, var12_9, var13_10, var14_11) == null) {
                v0 = var5_5;
                continue;
            }
            var4_3.add((BlockEntity)this);
            v0 = var5_5;
        }
        return var4_3;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                BlockEntityUtil.longValue = VectorUtil.calcUtil3_2(-3622905148720396798L, 4999800206386359659L, MethodHandles.lookup().lookupClass()).calcLong_10(209643478192252L);
                BlockEntityUtil.listOfObject = new Object[107];
                BlockEntityUtil.listOfString_2 = new String[107];
                BlockEntityUtil.doVoid_560();
                BlockEntityUtil.map = new HashMap<K, V>(13);
                var0 = BlockEntityUtil.longValue ^ 80357358143779L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u00ab\u0007]\u0094\u0093\u0097\u00f0\u00ffZ\u0012\u00ea\u0000\u00a53\u00f6|\u00b0\u00b3\u00ac\u008d:\u0097f\u00065\u00fa\u00c1\u008d\u001b=+\u00d9X\u00c3\u009cv\u00a0v\u00fe\u00a7\u009b\u00e7\u0098\u001a\"\u00ec\u00b4\u0005LY&_wCD\u00162\u00ea\u00b2E(\u008b\u00a7M\u00c7A\u00ef\u001an\tkJ\u00ce@D\u00a5C\u008cD\u00b8\u00b3\nT\u0080\u0016\u008ct)gM!\u0088\u00b0\u00b5\u0006\u00c1\u00b7\u00d7\u0001h\u0083(4[F\u00bf\u00a2\u00da\u00cc\u0010\u0094ru_O\u00c3\u008ay\u00e9)\u0090\u0010\u00f8\nar0\u008e\u00dc]\u00bep\u00e7\u00a3)\u00b4`W";
                var8_6 = "\u00ab\u0007]\u0094\u0093\u0097\u00f0\u00ffZ\u0012\u00ea\u0000\u00a53\u00f6|\u00b0\u00b3\u00ac\u008d:\u0097f\u00065\u00fa\u00c1\u008d\u001b=+\u00d9X\u00c3\u009cv\u00a0v\u00fe\u00a7\u009b\u00e7\u0098\u001a\"\u00ec\u00b4\u0005LY&_wCD\u00162\u00ea\u00b2E(\u008b\u00a7M\u00c7A\u00ef\u001an\tkJ\u00ce@D\u00a5C\u008cD\u00b8\u00b3\nT\u0080\u0016\u008ct)gM!\u0088\u00b0\u00b5\u0006\u00c1\u00b7\u00d7\u0001h\u0083(4[F\u00bf\u00a2\u00da\u00cc\u0010\u0094ru_O\u00c3\u008ay\u00e9)\u0090\u0010\u00f8\nar0\u008e\u00dc]\u00bep\u00e7\u00a3)\u00b4`W".length();
                var5_7 = 32;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = BlockEntityUtil.calcString_445(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00a9\u00dc\u00fd\u00e9\u00bd2>\u000fhQ\u00a7\u0092\u00f0D\u001bH\u00e6\u00ed@l0\u00c9\u00186\u0010\u00ab\u00bb\u00d4\u00d2\u00009u\u00e1\u00ddh|5\"\u00f6\u008bX";
                    var8_6 = "\u00a9\u00dc\u00fd\u00e9\u00bd2>\u000fhQ\u00a7\u0092\u00f0D\u001bH\u00e6\u00ed@l0\u00c9\u00186\u0010\u00ab\u00bb\u00d4\u00d2\u00009u\u00e1\u00ddh|5\"\u00f6\u008bX".length();
                    var5_7 = 24;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = BlockEntityUtil.calcString_445(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        BlockEntityUtil.listOfString = var9_3;
        BlockEntityUtil.listOfString_1 = new String[5];
        BlockEntityUtil.listOfString[4] = "T\u00ca\u0099qBB\u007fs";
        BlockEntityUtil.listOfString_2[3] = "java/lang/Void";
        BlockEntityUtil.listOfString_2[6] = "java/lang/Boolean";
        BlockEntityUtil.listOfString_2[7] = "java/lang/Integer";
        BlockEntityUtil.listOfString_2[19] = "java/lang/Double";
        BlockEntityUtil.listOfString_2[34] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_259(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_445(byte[] byArray) {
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

    private static String calcString_446(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6414;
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
            BlockEntityUtil.listOfString_1[n2] = BlockEntityUtil.calcString_445(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_651(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockEntityUtil.calcString_446(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_730(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_655(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 17;
            case 2 -> 62;
            case 3 -> 37;
            case 4 -> 2;
            case 5 -> 47;
            case 6 -> 21;
            case 7 -> 46;
            case 8 -> 11;
            case 9 -> 3;
            case 10 -> 30;
            case 11 -> 38;
            case 12 -> 41;
            case 13 -> 18;
            case 14 -> 61;
            case 15 -> 45;
            case 16 -> 23;
            case 17 -> 56;
            case 18 -> 4;
            case 19 -> 32;
            case 20 -> 40;
            case 21 -> 33;
            case 22 -> 27;
            case 23 -> 36;
            case 24 -> 60;
            case 25 -> 22;
            case 26 -> 53;
            case 27 -> 16;
            case 28 -> 10;
            case 29 -> 31;
            case 30 -> 58;
            case 31 -> 59;
            case 32 -> 26;
            case 33 -> 9;
            case 34 -> 8;
            case 35 -> 54;
            case 36 -> 51;
            case 37 -> 20;
            case 38 -> 0;
            case 39 -> 35;
            case 40 -> 12;
            case 41 -> 49;
            case 42 -> 14;
            case 43 -> 28;
            case 44 -> 42;
            case 45 -> 6;
            case 46 -> 15;
            case 47 -> 57;
            case 48 -> 24;
            case 49 -> 43;
            case 50 -> 48;
            case 51 -> 34;
            case 52 -> 63;
            case 53 -> 52;
            case 54 -> 50;
            case 55 -> 29;
            case 56 -> 44;
            case 57 -> 55;
            case 58 -> 7;
            case 59 -> 39;
            case 60 -> 13;
            case 61 -> 1;
            case 62 -> 25;
            default -> 5;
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
        BlockEntityUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_560() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u007fX[xA}cBY$[isA\u00125_auDHxZe`F\u0012\u0198";
        objectArray[1] = "OSr\u001d`\u001eQ[hR\u0002\u0002VF";
        objectArray[2] = "DoG\u0016\u001c4XuEJ\u0006 Hv\u000e[\u0002(NsT\u0016\u000f1B3R]\u0000%No\u000eq<$EyEJ\u000b3\u0018Y";
        objectArray[3] = Void.TYPE;
        BlockEntityUtil.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "^\u0010^jN5^\u0010I6B:D[I(B/C*\u0018w\u0010d";
        objectArray[5] = "P\u0016\u0013s\\\r[\u0019\u0002<=\u0003P\u0012\u0006f";
        objectArray[6] = Boolean.TYPE;
        BlockEntityUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = Integer.TYPE;
        BlockEntityUtil.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "A8!1fx]\"#m|lM!h|{\u007fKd5z`yG$!1GhZ>/qs";
        objectArray[9] = "hR@\u000f1PtHBS+DdK\tB,Wb\u000eTD7QnN@\u000f\u0001JhLB@-vbTSH-B";
        objectArray[10] = "D\r\u0016PYmD\r\u0001\fUb^F\u0001\u0012UwY7PK\f2";
        objectArray[11] = "R+Bh)PR+U4%_H`U*%JO\u0011\u0004p|\t";
        objectArray[12] = "Vv_pcdH~E?\u0004eYeHe\"c";
        objectArray[13] = "IO0;QhUU2gK|EVyvOtCS#;BmO\u0013$pWiOS0;`rJR%FFiRT9r";
        objectArray[14] = "\u0001\u000emJ<]\u001d\u0014o\u0016&I\r\u0017$\u0007\"A\u000b\u0012~J'E\u001e\u0010$\u027c";
        objectArray[15] = "vYk\u00103\u001avY|L?\u0015l\u0012|R?\u0000kc,\u000fn";
        objectArray[16] = "ONRsd\"ONE/h-U\u0005E1h8Rt\u0010n1";
        objectArray[17] = "\n}S\u0000vW\u0001rBO\u001aT\u000fp@\u00006";
        objectArray[18] = "?8(|\u00145?8? \u0018:%s?>\u0018/\"\u0002ndL";
        objectArray[19] = Double.TYPE;
        BlockEntityUtil.listOfString_2[19] = "java/lang/Double";
        objectArray[20] = "cl\n_g\b\u007fv\b\u0003}\u001couC\u0012y\u0014ip\u0019_t\re0\b\u0007p\u0013xmC\u0003p\u0013h{\u001f_P\u000bip\u0019#p\u0013h{\u001fBQ";
        objectArray[21] = "^[M]Q)^[Z\u0001]&D\u0010Z\u001f]3Ca\u000b@\u0005";
        objectArray[22] = "R'}]SRR'j\u0001_]Hlj\u001f_HO\u001d=F\u0006\f";
        objectArray[23] = "rFD\u0000\u001fUrFS\\\u0013Zh\rSB\u0013Oo|\u0001\u0017@\u000e";
        objectArray[24] = "i\u001a\u0006^},i\u001a\u0011\u0002q#sQ\u0011\u001cq6t AI&p";
        objectArray[25] = "k2<~%\u0019w(>\"?\rg+u3;\u0005a./~6\u001cmn\u001c<8\u000ee,(";
        objectArray[26] = "\u0011D82w>\u0011D/n{1\u000b\u000f/p{$\f~})+";
        objectArray[27] = "f\u0018hk<\u0019f\u0018\u007f70\u0016|S\u007f)0\u0003{\"/|dI,\u001ep$\"\u0003WO(w";
        objectArray[28] = "\\?\u0011S\u0018\u0000\\?\u0006\u000f\u0014\u000fFt\u0006\u0011\u0014\u001aA\u0005WNLMQ6\u0004\u000e\u00066\u0000nU";
        objectArray[29] = "f3\u0011H6]z)\u0013\u0014,Ij*X\u0005(Al/\u0002H\u0402";
        objectArray[30] = "GM>vHnGM)*Da]\u0006)4DtZwya\u0010>";
        objectArray[31] = "B0?sNe\\8%<\u0006eF2={\u000f~\u0006\u0001;w\u0004yK0=w";
        objectArray[32] = "\bns;\u0005?\bndg\t0\u0012%dy\t%\u0015T5![";
        objectArray[33] = "/nT(\u0005A/nCt\tN5%Cj\t[2T\u00172^";
        objectArray[34] = Float.TYPE;
        BlockEntityUtil.listOfString_2[34] = "java/lang/Float";
        objectArray[35] = "M\u001eT\u0000;PM\u001eC\\7_WUCB7JP$\u0013\u0017c\u0000\u0007\u0018LO%J|H\u0019\u0018f";
        objectArray[36] = "cVQ2Mz\u007fLSnWnoO\u0018\u007fSfiJB2Vb|H\u0018yIjbPE2XnaA\u0018\u0180";
        objectArray[37] = "\u0012*FX^\u0010\u000e0D\u0004D\u0004\u001e3\u000f\u0015@\f\u00186UXM\u0015\u0014vT\u0002E\t\u000evq\u001aM\u001c\u0018*t\u0002E\t\u000e";
        objectArray[38] = "Ic[\u0004jRUyYXpFEz\u0012IwUC?I^qKU?lKqU";
        objectArray[39] = "kY\u0018\rl``V\tB\u0011xsQ\u0000\u000b";
        objectArray[40] = "9wh\u001c\u001b<\u0010Nt\u0006\u0019`\nZd\u0005Rq\rIb@\u000fw\u0016On\u0000\u001b<1^s\u001a\u0015|\u0005\u0000";
        objectArray[41] = "\u001e\u001a\u0016\u0018\u000f\u0000\u0002\u0000\u0014D\u0015\u0014\u0012\u0003_U\u0011\u001c\u0014\u0006\u0005\u0018\u001c\u0005\u0018F\u0004B\u0014\u0019\u0002F8B\u0018\u0018$\u001c\u0018Z\u000e";
        objectArray[42] = "Op\f$#(Sj\u000ex9<CiEi=4El\u001f$0-I,\ro0)Up\u000e$<2Dw\u0007o\u007f\u0010Of\u001ef4";
        objectArray[43] = "7_u-&\u007f\u001efi7$#\u0004ry4o2\u0003a\u007fq24\u0018gs1&\u007f?vn+(?\u000b(";
        objectArray[44] = "Mh/1\u0007;Qr-m\u001d/Aqf|\u001a<G4=k\u001c\"Q4\u000bp\u0019!PO<v\u0019=";
        objectArray[45] = "&<\u001csgb;)DQ&o#/";
        objectArray[46] = "E\bPh'{Y\u0012R4=oI\u0011\u0019%9gO\u0014Ch4~CTQ#4z_\bRh8aN\u000f[#{CE\u001eB*0MK\u000eR!:|S";
        objectArray[47] = "'6\fC!/;,\u000e\u001f;;+/E\u000e?3-*\u001fC\u0099";
        objectArray[48] = "=y\u0012s8\u0010!c\u0010/\"\u00041`[>&\f7e\u0001s\b";
        objectArray[49] = "\u0007&\u000b+yl\u0007&\u001cwuc\u001dm\u001ciuv\u001a\u001cM6,7";
        objectArray[50] = "Od|/2\u0015S~~s(\u0001C}5b,\tExo/!\u0010I8nu)\fS8Ln2\fDCoh,\u0013";
        objectArray[51] = "\u001cXl)\u00173WJ.4w=CJ\u0013v\u00133IHr%I9C&";
        objectArray[52] = ",a\u0000[Cz&`\u0003^xqol\tZ\u0003\u001c-q\u0018PFwlw\u0019Ax sj\u0001A\u0003a+-\u001f>";
        objectArray[53] = "\u00117r/>HB?.\"^J@\"E14xA2b-8LWNc}=CR,pp8X,tz/2MM' %8#";
        objectArray[54] = "Gede9/\u0012m\u007f/\u0006'Ecz9j\u0015\u0011 %n=BJ|$bt{Yey3\u0006";
        objectArray[55] = "b\u001a\u0012:\u0000&\u007f^\u000fn;\u0181\u0001C[f]0;D[hGOeW\u00055At~M\u001a{; {YP:VusB\u001a\u0005";
        objectArray[56] = "1'\u0017Ox|.gXDA-J,\u0003\u0011\u007fkzj\nJ%\u00010=S\u0014+1v4\bNA";
        objectArray[57] = "]\u000bX8\rt\u000e\u0003\u00045mp\r\u000ej2\tb\rr\u000f;\u0015q^\u0019N=\u0014``";
        objectArray[58] = "r+\u0013su?e(\u0005s\u0013&yh\u001a\u007f\u007f\u0014)$A&\u0013%m%\u0011s}*kyB\u0018v8{yC\u007fy}svz";
        objectArray[59] = "\u0015\u0004B\u0002VY\u001a\u0006\u0017\u001d7UI\u001e-\u0016SGI8<57\u0007\u0014\u001c\u0011\r]\u0001^[\n\u007f";
        objectArray[60] = "1pe#K\u00106\"/&p\u016bX!o$\u0012]2'%c\t/";
        objectArray[61] = "\rxT\u0003$1\u001f{\u000b\u0014\u001f9\u0005zR\u0001HnZ'\tmu:\u0016|ZW\">\u0018*";
        objectArray[62] = "\rhd\rf0\u001akr\r\u0000)\u0006+m\u0001l\u001bVg7V\u0000*\u0012ff\rn%\u0014:5fe7\u0004:4\u0001jr\f5\r";
        objectArray[63] = "o~3\u001eWh`;;\u0011njgy<\u0014\u0002X3=gJncv~:\u0017^17{7s\u0002sqc8CP2tn\\\u001f\u0012tlalMSqa\u00059\b\u0001b3b6M\tm\n";
        objectArray[64] = "w7l\u0004W0o=f5\u04c2K,0fMX(*;'\f)";
        objectArray[65] = "PYc}\u00124K\bv#h7\\P}p\u0001;e^}`\u0005]\u0007Rb|\u0017&F\n%bh";
        objectArray[66] = "LPzl>[J[;-OY\tWp}3_\u000f::owZMH3. Vu";
        objectArray[67] = "\u001b\u001ai\u000ey\u0017\u0014_a\u0001@\u001e\u001f\fb\u000f\u0017IE\\?c,\f\u0005\u0007bS~M\u0000\n";
        objectArray[68] = "wk\u0005\u0017LYm;\u0014\u0002 Us?\u001d\u0003X@s;\u001d\u0013Q)w8\u001f\u001a\u001fP4h\u0012\u0003 Opg\u0010\u0013N@v;Cx^Gm4D\u0001\u001d\u0017`-{";
        objectArray[69] = "j}\u001dX\u0002+)-\u0010A=\u001dN^4|=,zw\u001b\u0005Do*z\u0002";
        objectArray[70] = "]PAu\u0001\r\u0000\bK&\u007f\r]\u0015r%\u0019\u000e]\u0013E2\u007f[N\u0016M(\u001c\u0010\\TPH";
        objectArray[71] = "G0nGREU31PiMO2hE>\u001a\u0011a1)\u0004^\u00155o@\u0003M\u001e5";
        objectArray[72] = "IrZ%c_N{U$\ndrT:\u0002P<IrZ%c_N{U$";
        objectArray[73] = "/\u0010\r\u0017\u000b* U\u0005\u00182#+\u0006\u0006\u0016etqVXz^11\r\u0006J\fp4\u0000";
        objectArray[74] = "F}ahKpL|bmps\u0011qaj\u001cAE5;3K\u0016A=\u007fo\u0002|Gw8tp";
        objectArray[75] = "\u0007:;\u001d{-Zb1N\u0005-\u0007\u007f\u0017Iy8\u000bs\t\\l)\t\u0003<G9$\ra=\u001bn)j";
        objectArray[76] = "z\u001fouk9i\u00062$\u0019ny\u00115%N9#GkI{c&@#phz{\u0011";
        objectArray[77] = "S!\u0016cQ1Hp\u0003=+&Q+\u0011nl68s\txJ'C2Q?TXS!\u0016cQ1Hp\u0003=+";
        objectArray[78] = "#W\u001ak&2mTM.T\u0415SFL)8o+QDi-\u000e5N\u0010}?`:HL.T";
        objectArray[79] = "b-NJpS`+\u001aV\u000f\u044c\u001a&\r\u0007d\u0007t)\u000b[7l";
        objectArray[80] = "\u0001\u00064R\u0000(\u0016XgTz(\u0014\u001c@\f\u001d,\u001a:g\u0001\u0011'y\fv\u0013\u001c#I^7\u0016\u0011G";
        objectArray[81] = "I$*wo,Q. FxWJt.{~m\u0014to\u007f\u00116\u00167m)+h\u0016viF";
        objectArray[82] = "b\u000eQ\u0003;cb\u0006Q\u001bIw\u001b\u0005PIw1+CY\u0012-[a\u0014\u0000L#k'\u001d[\u0016I";
        objectArray[83] = "&\u001cK\u0003L.}\nF\u0004|-&\u000bI\u0012+z|Z\u001d~\u001d9!\u001b\u001d\u0013F/,\u001c";
        objectArray[84] = "tiEUk\u0004lcOd\u03c1\u007f/nO\u001cd\u001c)e\u000e]";
        objectArray[85] = "r\u0003\b\u0017gPx\u0002\u000b\u0012\\S%\u000f\b\u00150aqKRLd6uC\u0016\u0010.\\s\tQ\u000b\\";
        objectArray[86] = "-4x`vS?7'wM[%6~b\u001a\f{a&\u000e+\n-0|r<\t;0";
        objectArray[87] = "vZ(pN~nP\"A\u0461\u0005*U\"&M=kE3!";
        objectArray[88] = "\u000fg4o\u000fb\u0003~0;0r\u0013}\u00016Wv\u001dL-.Qa\u001fl0R\fx\u0005`4)M B~KkZm\u0006p(mQ,G\u0001";
        objectArray[89] = "T\u0004hX\u0005,\u0015]0\u001fd8\u0006\u0019aF\b\nR\\9\u0018\\][Yx\\\u00041\u000f^aJd";
        objectArray[90] = "\u000e\u001fBpbs\u0007^\u0015|ZgS\u0014\u0006\u0012aaF\nDy gG\u001bz";
        objectArray[91] = "@]\u0018\\9TXW\u0012m\u02d7/\u0013VS\u0010&L\u001cT\u0006\u000f";
        objectArray[92] = "A?\u0017!)\u000b\u0006~W#@KP)Od<\\G\u001dCc<P[)U\u001f=\u0000^&P}.\r[=.%$RQ(Ov~X[F";
        objectArray[93] = "\u001aV\\$d~\u0013\u0017\u000b(\\lCV\"+,p*\u0011\u0001==sQPYz#\f";
        objectArray[94] = "y\u0003\nR0*vF\u0002]\t#}\u0015\u0001S^t'E]?e1g\u001e\u0001\u000f7pb\u0013";
        objectArray[95] = "<\u0015\u0015P\u001cNw\u0007WM|A\u007f\u0002\u0015n\u001cD}\u0006j^\u0018\u0012>\u0005\u0014K\u001eV9k\u0006I\u0007Ka[T\b\u0002F\u0005\u0007\u0016N\u001aI5UWK\u0017-i\u0017\u0011S\u0018\u001d;V\u0014^|\u0011`\u0010\u000bJ\u0007P8W\u00155@H~\n\u0015N\u0001\u00109\u0014j\bLSg\u0019\u0000\u000e\u0006\u0014|kPQ\u001fAk\n\u0003\u000b\u0015K\u0005";
        objectArray[96] = ">X\\:kZ}\bQ#Ty\rz8&:G\"\tAejJ;";
        objectArray[97] = "\u0013Rf\u0010\u0000zX@$\r`sGCx\u0013`wM\u0010\u007f\u0012\u0002v\u0011GruZ}I@w\u0014\t'CJ\u0019";
        objectArray[98] = "\t529\u0006\u0012\u000f>sxw\u0018\\3Bz\u0017\t^a);\u0011\bO_~$\f\u0010O$?|K\u000e0";
        objectArray[99] = "=\u0003?1j~r@?#\u0004\u0428M\u0004.1a~+\u000e/2dEq[%0{>0\u0003b.\u0004y(E?.\u007f8p\u0002!Qh96X:a:x3U^>~;v\u00013kv <>";
        objectArray[100] = ")d\u0001~\u0000Th=Y9a@{y\b`\rr/<P>_%,u\bbZC&t\u000bga";
        objectArray[101] = "-@\u0018Ck\t'\u0004\u0015^\u0000\u0016+R\u0003CWAu\u0002Z\u001e\u0000\u001f5@\u000bDq\u0015qM\u0016";
        objectArray[102] = "\u0013\u0003[V~\u000bG\u0004B@\u001e\u0002NCBLr0\u0019\u0001\u0018\u0012.gL\\\u001cJ%\u0000\u0019M^K\u001e]S_G\u0010xWR\\B+u\u0003\u001c\u0004LU`\u0005X\u0003\"";
        objectArray[103] = "I@\u0006*\r+\u001cH\u001d`2#KF\u0018v^\u0011\u001f\u0005G.\rF\u001cJ\u0018t\t \u0016K\u001bq2";
        objectArray[104] = "\u0006'2)pW\u001e-8\u0018\u0158,U,yeoOZ.,z";
        objectArray[105] = "3iCrgri\u007fL<\u000bi8\u0013TbibhuFa6u";
        Object[] objectArray2 = objectArray;
        objectArray[106] = "]\u0004zc\u0010CW\u0005yf+@\n\bzaGr^L 8\u0017%ZDddYO\\\u000e#\u007f+";
    }

    private static Class calcClass_495(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockEntityUtil.calcInt_655(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockEntityUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1485(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1486(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1487(long l, long l2) {
        int n = BlockEntityUtil.calcInt_655(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockEntityUtil.calcClass_495(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockEntityUtil.calcClass_495(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockEntityUtil.calcField_1485(clazz3, string2, clazz2)) != null) {
                    BlockEntityUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockEntityUtil.calcField_1486(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockEntityUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockEntityUtil.calcClass_495(354630878512376L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1485(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1486(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1487(long l, long l2) {
        int n = BlockEntityUtil.calcInt_655(l, l2);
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
                clazz3 = BlockEntityUtil.calcClass_495(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockEntityUtil.calcClass_495(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockEntityUtil.calcMethod_1485(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockEntityUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockEntityUtil.calcClass_495(354630878512376L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockEntityUtil.calcMethod_1486(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockEntityUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockEntityUtil.calcClass_495(354630878512376L, 0L);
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

    private static MethodHandle calcMethodHandle_495(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == '\u00c6' || c == 'O' || c == 'b') {
                field = BlockEntityUtil.calcField_1487(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockEntityUtil.calcMethod_1487(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_652(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockEntityUtil.calcMethodHandle_495(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_731(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockEntityUtil.class, "calcObject_651", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockEntityUtil.class, "calcObject_652", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

