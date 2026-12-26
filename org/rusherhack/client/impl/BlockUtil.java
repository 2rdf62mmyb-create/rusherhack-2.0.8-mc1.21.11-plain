/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.Streams;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.BlockStringsData;
import org.rusherhack.client.impl.HolderUtil2;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.NORMALMode2;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class BlockUtil
extends ToggleableModule {
    private final BlockListSetting blockListSetting;
    private final Timer timer;
    public final EnumSetting<NORMALMode2> enumSetting;
    public static BlockUtil blockUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public BlockUtil() {
        block5: {
            Object object2;
            String string;
            BlockUtil blockUtil;
            block6: {
                long l = longValue ^ 0x4476FA5C6436L;
                blockUtil = object3;
                long cfr_ignored_0 = 0x3028CC2B2AF39A30L ^ l;
                long cfr_ignored_1 = 0x23DDE01521B25185L ^ l;
                super("Xray", "See ores through blocks", ModuleCategory.RENDER);
                BlockUtil blockUtil2 = blockUtil;
                long cfr_ignored_2 = 0x2C2A15986F71ADC4L ^ l;
                blockUtil.enumSetting = new EnumSetting<NORMALMode2>("Mode", NORMALMode2.NORMAL).onChange(object -> {
                    block3: {
                        Object object2;
                        block2: {
                            long l = longValue ^ 0x664C5CA9B76EL;
                            String string = Search.getString();
                            BlockUtil blockUtil = object3;
                            Object object3 = object;
                            object2 = object = blockUtil;
                            if (string == null) break block2;
                            if (!((ToggleableModule)object2).isToggled()) break block3;
                            object2 = object;
                        }
                        super.doVoid_223();
                    }
                });
                BlockUtil blockUtil3 = blockUtil;
                long cfr_ignored_3 = 0x754E889FAA421C31L ^ l;
                long cfr_ignored_4 = 0x5B0F73FBD90EB82L ^ l;
                Stream[] streamArray = new Stream[2];
                long cfr_ignored_5 = 0x6036F4B41AE89317L ^ l;
                String string2 = "ores";
                streamArray[5 >> 3] = Arrays.stream(BlockRegistry.getBlocks(string2));
                Block[] class_2248Array = new Block[5];
                class_2248Array[5 >> 3] = net.minecraft.world.level.block.Blocks.ANCIENT_DEBRIS;
                class_2248Array[5 >> 2] = net.minecraft.world.level.block.Blocks.WATER;
                class_2248Array[2] = net.minecraft.world.level.block.Blocks.LAVA;
                class_2248Array[3] = net.minecraft.world.level.block.Blocks.NETHER_PORTAL;
                class_2248Array[4] = net.minecraft.world.level.block.Blocks.END_PORTAL;
                streamArray[2 ^ 3] = Arrays.stream(class_2248Array);
                blockUtil3.blockListSetting = new BlockListSetting("Blocks", "Modify the Xray Blocks", (Block[])Streams.concat((Stream[])streamArray).toArray(Block[]::new));
                string = Search.getString();
                BlockUtil blockUtil4 = blockUtil;
                BlockUtil blockUtil5 = blockUtil;
                blockUtil4.timer = new Timer();
                BlockUtil.blockUtil = blockUtil4;
                Setting[] settingArray = new Setting[2 ^ 3];
                settingArray[3 & 4] = blockUtil.blockListSetting;
                blockUtil4.registerSettings(settingArray);
                blockUtil.blockListSetting.onChange(object -> {
                    long l = longValue ^ 0x352431AF1C6EL;
                    BlockUtil blockUtil = object2;
                    Object object2 = object;
                    object = blockUtil;
                    super.doVoid_223();
                });
                long cfr_ignored_6 = 0x63299A36A547E1AAL ^ l;
                long cfr_ignored_7 = 0x3C8BBB9EFD0D1E29L ^ l;
                Object object3 = new HolderUtil2("xray", "blocks");
                object2 = object3;
                if (string == null) break block6;
                if (!((Configuration)object2).getFile().exists()) break block5;
                Object object4 = object3;
                object2 = object4;
                ((JsonConfiguration)object4).read((ISerializable<?>)object4);
            }
            Object object5 = object3 = ((JsonArrayUtil2)object2).getList().iterator();
            while (object5.hasNext()) {
                BlockStringsData blockStringsData = (BlockStringsData)object3.next();
                if (string != null) {
                    object5 = object3;
                    blockUtil.blockListSetting.add(blockStringsData.getclass_2248());
                    continue;
                }
                break block5;
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(blockUtil.blockListSetting);
        }
    }

    @Subscribe
    private void setEventRenderFog(EventRenderFog object) {
        block0: {
            long l = longValue ^ 0x6D79ADC25395L;
            BlockUtil blockUtil = object2;
            Object object2 = object;
            object = blockUtil;
            if (((EventRenderFog)object2).getclass_758class_4596() != FogRenderer.class_4596.WORLD) break block0;
            Object object3 = object2;
            ((EventRenderFog)object3).setFloat_11(-1.0f);
            ((EventRenderFog)object3).setFloat_4(1000000.0f);
        }
    }

    public boolean calcBool_11(Block object) {
        long l = longValue ^ 0x10D936A17660L;
        BlockUtil blockUtil = blockUtil2;
        BlockUtil blockUtil2 = object;
        object = blockUtil;
        return object.blockListSetting.contains(blockUtil2);
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x1D64143C1867L;
        Globals.Minecraft.smartCull = 5 >> 2;
        this.doVoid_223();
    }

    private void doVoid_223() {
        long l = longValue ^ 0x110E53F97D8EL;
        String string = Search.getString();
        Minecraft class_3102 = Globals.Minecraft;
        if (string != null) {
            Minecraft MonsterRoomFeature = class_3102;
            if (MonsterRoomFeature.level == null) {
                return;
            }
            class_3102 = Globals.Minecraft;
        }
        class_3102.levelRenderer.method_3279();
        this.timer.reset();
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x32C8EA1F1D46L;
        String string = Search.getString();
        Minecraft class_3102 = Globals.Minecraft;
        if (string != null) {
            Minecraft MonsterRoomFeature = class_3102;
            if (MonsterRoomFeature.level == null) {
                this.toggle();
                return;
            }
            class_3102 = Globals.Minecraft;
        }
        class_3102.smartCull = 2 & 5;
        this.doVoid_223();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                BlockUtil.longValue = VectorUtil.calcUtil3_2(-5252574209667000250L, -4054092307506041920L, MethodHandles.lookup().lookupClass()).calcLong_10(2007311811499L);
                BlockUtil.listOfObject = new Object[97];
                BlockUtil.listOfString_2 = new String[97];
                BlockUtil.doVoid_224();
                BlockUtil.map = new HashMap<K, V>(13);
                var0 = BlockUtil.longValue ^ 7003303220772L;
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
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "\u00fe\u000f}\u0086\u00e3xC\u00e3\u0017w\u0005\u00e2\u0089\u00e6\u00f4\u0087\u0010\u0019\u00a7.\u0092\u00a1\u00ea\u00f2\u008e.c\u00d6\u00a2\u00bb\u00fc\u00d7\u00e8\u0010\u00c1\u00adZV\u001dO\u0086z\u0007\u00c1\u009d\u001d\u00877\"\u0093\u0010\u00ddI\u0090&\u00a2d\u001bA\u0094b\u0002:\u00c4\u001b\u00a1\u00bb(?\u00e0\u00a4\u00a8\u00cb\u00fd+E\u00be\u00bfM`\u00b00\u0012\u00c0\u00d13\u00a8:\u00bb\u00cb_\u001c\u0004+/\u0095F\t\u00d5\u00a0%\u00107YM\u0011\u0015\u0085(\u0093n\u00c2\u0017g\u000f\u0083A/4\u00c3\u00f3x5\u00f9\u00cf\u00b3\u00f46\u0081\u0095\u00cfCf\u00db\u0091\u00c5\u00a8\u00ceN\t\u0081\u00b0!\u0016o+Cn\u00d8";
                var8_6 = "\u00fe\u000f}\u0086\u00e3xC\u00e3\u0017w\u0005\u00e2\u0089\u00e6\u00f4\u0087\u0010\u0019\u00a7.\u0092\u00a1\u00ea\u00f2\u008e.c\u00d6\u00a2\u00bb\u00fc\u00d7\u00e8\u0010\u00c1\u00adZV\u001dO\u0086z\u0007\u00c1\u009d\u001d\u00877\"\u0093\u0010\u00ddI\u0090&\u00a2d\u001bA\u0094b\u0002:\u00c4\u001b\u00a1\u00bb(?\u00e0\u00a4\u00a8\u00cb\u00fd+E\u00be\u00bfM`\u00b00\u0012\u00c0\u00d13\u00a8:\u00bb\u00cb_\u001c\u0004+/\u0095F\t\u00d5\u00a0%\u00107YM\u0011\u0015\u0085(\u0093n\u00c2\u0017g\u000f\u0083A/4\u00c3\u00f3x5\u00f9\u00cf\u00b3\u00f46\u0081\u0095\u00cfCf\u00db\u0091\u00c5\u00a8\u00ceN\t\u0081\u00b0!\u0016o+Cn\u00d8".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = BlockUtil.calcString_154(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00f3\u000e\u00c1\u00f2\u0015\u0010\u00d8\u00f7\u00a9\u0085\u00bb\u00b0h\u00ed\u00ae\u00df\u0010\u00a7\u00df\u000bJX]\u00d9\u00d8E\u00e0\u007f\u00b6\u0093\u00c4\u00a7Y";
                    var8_6 = "\u00f3\u000e\u00c1\u00f2\u0015\u0010\u00d8\u00f7\u00a9\u0085\u00bb\u00b0h\u00ed\u00ae\u00df\u0010\u00a7\u00df\u000bJX]\u00d9\u00d8E\u00e0\u007f\u00b6\u0093\u00c4\u00a7Y".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = BlockUtil.calcString_154(var10_9).intern();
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
        BlockUtil.listOfString = var9_3;
        BlockUtil.listOfString_1 = new String[8];
        BlockUtil.listOfString[1] = "8\u0091\u00cf\u007f\u00f2xt\u00b1";
        BlockUtil.listOfString[2] = "l\u00b1b\u00b7\u00fc\u00a7\u00cac";
        BlockUtil.listOfString[3] = "\u00fex4\u00b8\u00ffCf\u00ec";
        BlockUtil.listOfString[6] = "1\u0081#\u00f6\u00e7\u00b0\u00a4~";
        BlockUtil.listOfString[7] = "\t:e\u009c@\u00ae#w";
        BlockUtil.listOfString_2[4] = "java/lang/Boolean";
        BlockUtil.listOfString_2[16] = "java/lang/Void";
        BlockUtil.listOfString_2[48] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_124(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_154(byte[] byArray) {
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

    private static String calcString_155(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2430;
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
            BlockUtil.listOfString_1[n2] = BlockUtil.calcString_154(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_266(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockUtil.calcString_155(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_280(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_243(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 0;
            case 2 -> 35;
            case 3 -> 21;
            case 4 -> 33;
            case 5 -> 63;
            case 6 -> 61;
            case 7 -> 22;
            case 8 -> 2;
            case 9 -> 27;
            case 10 -> 32;
            case 11 -> 23;
            case 12 -> 15;
            case 13 -> 7;
            case 14 -> 55;
            case 15 -> 10;
            case 16 -> 38;
            case 17 -> 5;
            case 18 -> 9;
            case 19 -> 31;
            case 20 -> 30;
            case 21 -> 49;
            case 22 -> 53;
            case 23 -> 57;
            case 24 -> 24;
            case 25 -> 48;
            case 26 -> 1;
            case 27 -> 6;
            case 28 -> 56;
            case 29 -> 4;
            case 30 -> 12;
            case 31 -> 58;
            case 32 -> 36;
            case 33 -> 16;
            case 34 -> 19;
            case 35 -> 52;
            case 36 -> 42;
            case 37 -> 8;
            case 38 -> 37;
            case 39 -> 41;
            case 40 -> 13;
            case 41 -> 60;
            case 42 -> 45;
            case 43 -> 34;
            case 44 -> 51;
            case 45 -> 25;
            case 46 -> 17;
            case 47 -> 29;
            case 48 -> 14;
            case 49 -> 62;
            case 50 -> 47;
            case 51 -> 26;
            case 52 -> 39;
            case 53 -> 28;
            case 54 -> 20;
            case 55 -> 43;
            case 56 -> 46;
            case 57 -> 40;
            case 58 -> 44;
            case 59 -> 50;
            case 60 -> 54;
            case 61 -> 11;
            case 62 -> 59;
            default -> 3;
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
        BlockUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_224() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'[l=B?;AnaX++B%p\\#-G\u007f=Y'8E%q";
        objectArray[1] = "\u0002-W|?\u0006\u001e7U %\u0012\u000e4\u001e1!\u001a\b1D|,\u0003\u0004qC79\u0007\u00041W|\u000f\u001f\u0002<[\u001e$\u0000\u0019\fU&9\u001a\u00038";
        objectArray[2] = "e_JMe{yEH\u0011\u007foiF\u0003\u0000x|o\u0003^\u0006czcCJM[gyY~\u0006czcCJ";
        objectArray[3] = "\f>K \u0018`\u00071Zoyn\f:^5";
        objectArray[4] = Boolean.TYPE;
        BlockUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "9\u000f\u0012`\u0004\u0003%\u0015\u0010<\u001e\u00175\u0016[-\u0019\u00043S\u0006+\u0002\u0002?\u0013\u0012`3\u0018#\u0010&+\u0002\u0002?\u0013\u0012";
        objectArray[6] = "^HVk#\u001c@@L$k\u001cZJTcb\u0007\u001ajOd~\u001cYLR";
        objectArray[7] = "\u001bvQ\u001aP1\u0007lSFJ%\u0017o\u0018WN-\u0011jB\u001aK)\u0004h\u0018\u00cf";
        objectArray[8] = "4w\u007f6%T(m}j?@8n6{;H>kl6>L+i6\u0244";
        objectArray[9] = "\u00031r\u0019m\u0000\u001f+pEw\u0014\u000f(;Ts\u001c\t-a\u0019~\u0005\u0005m`Cv\u0019\u001fm\\Cz\u001897|[l";
        objectArray[10] = "e\u001c#\nx\u0003n\u00132E\u0005\u001b}\u0014;\f";
        objectArray[11] = "'/5f\u001b]9'/)|\\(<\"sZZ";
        objectArray[12] = "\u0015r76Y\u001d\u0015r jU\u0012\u000f9 tU\u0007\bHr-\u0005";
        objectArray[13] = "\\ ^C\u001by@:\\\u001f\u0001mP9\u0017\u000e\u0005eV<MC\u0436";
        objectArray[14] = "x\u0019:\u0017/(d\u00038K5<t\u0000sZ14r\u0005)\u0017<-~E>V3;~\fss.2y(2W;4p\u001e/X)4x\u0005";
        objectArray[15] = "\u0016\n3RtE\n\u00101\u000enQ\u001a\u0013z\u001fiB\u001cV'\u0019tY\u0018\u0014=\u0006c\u001e0+1\u000eoQ\u0015\u0011.\u001dd\\\u001c";
        objectArray[16] = Void.TYPE;
        BlockUtil.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "\r@-?=[\r@:c1T\u0017\u000b:}1A\u0010zk#d\u0004";
        objectArray[18] = "FN\u0012#|$FN\u0005\u007fp+\\\u0005\u0005ap>[tT?%u";
        objectArray[19] = "\u0000\u0004CC%3\u001c\u001eA\u001f?'\f\u001d\n\u000e;/\n\u0018PC>+\u001f\u001a\n\u03a7";
        objectArray[20] = "&Ge|\u0001\u00018O\u007f3c\u001d?R";
        objectArray[21] = "DjY\u0015d`Xp[I~tHs\u0010Xz|NvJ\u0015weB6X^wa^j[\u0015{zOmR^8XD|KWs";
        objectArray[22] = "S\u001f&v*\u001ez&:l(B`2*ocSg!,*>U|' j*\u001e[6=p$^oh";
        objectArray[23] = "\tN\u0019\u001eD\u0000\u0005F\u0018U\r\f\u0005L\u0019_MA\tN\u0018\\F\f\u001e\u000f'DQ\n\u000bL\u0007";
        objectArray[24] = ".)t\u0015'Z[\u0010j\u001d=\u0015\u0006\u0011l\u00110V[6j\u00064Z\u0018^";
        objectArray[25] = "=:Q%L<#2Kj\u0011=%>F)L\u001a#)B%\u000f";
        objectArray[26] = "]D\u000e\u0016J)A^\fJP=Q]G[T5WX\u001d\u0016Q1BZG\u04d3";
        objectArray[27] = "\bj#U$0\u0014p!\t>$\u0004sj\u001897\u00026-\u0015\" \u0015~%\u001836IQ\u0016\u001e0 \u0015}*\u00183$\u0005t!";
        objectArray[28] = "HXKA-\u0005TBI\u001d7\u0011DA\u0002\f3\u0019BDXA>\u0000N\u0004J\n>\u0004RXIA2\u001fC_@\nq=HNY\u0003:3F^I\b0\u0002^";
        objectArray[29] = "aMf\u0006\u000e\u001e}WdZ\u0014\nmT/K\u0010\u0002kQu\u0006\u001d\u001bg\u0011bG\u0012\rgX/k\u0013\u0005hVf]\u000e\nzVnF";
        objectArray[30] = "4V1%e\u001e1\u0019\u0001-'\u0012";
        objectArray[31] = "\u0011I>P^F\rS<\fDR\u001dPw\u001d@Z\u001bU-PMC\u0017\u0015,\nE_\r\u0015+\u001bKZ\rO+\u0007\u0002q\u0012T:\u0015~V\u0019R*\n^J";
        objectArray[32] = "!\u000fD`p:\u0017*D`gf\u001b%^+gx\u001b0YZ6&N{\u0011";
        objectArray[33] = "\u0006QQnO.\u001aKS2U:\nH\u0018#Q2\fMBnT6\u0019O\u0018\u0330";
        objectArray[34] = "\u0010Kk\u00042a\fQiX(u\u001cR\"I,}\u001aWx\u0004)y\u000fU\"\u02aa";
        objectArray[35] = "k:n\u0007WLu2tH\u001fLo8l\u000f\u0016W/\u0012v\u0012?Lo8l\u000f\u0016W";
        objectArray[36] = "U)=\u001ag# \t6\u0015vlA\u0007=\u001er65";
        objectArray[37] = "zb\u0003\f\u0003Ndj\u0019ClIbb\f\u001e";
        objectArray[38] = "C\"V=:\u00166\u0002]2+YW\fV9/\u0003#";
        objectArray[39] = "?\u007f\u0018h5s#e\u001a4/g3fQ%(t5#\u001a0\"h$#\f3%u3\u007f\u0016$\"(\u0003x\u001d5$t9o\u001a4\u0005g#h";
        objectArray[40] = "\u0000JDR5e\u0000JS\u000e9j\u001a\u0001S\u00109\u007f\u001dp\u0003Mh";
        objectArray[41] = "/L_zW,/LH&[#5\u0007H8[62v\u001dg\u0002";
        objectArray[42] = ">)k\u0017\b7\"3iK\u0012#20\"Z\u0016+45x\u0017\u001b28uj\\\u001b6$)i\u0017\u0017-5.`\\T\u0016><kU\u001f#37it\u0015&$7i";
        objectArray[43] = "[Z\u007fRPQG@}\u000eJEWC6\u001fNMQFlRCT]\u0006_\u0010MFUDk";
        objectArray[44] = "yo\u0004Oo$yo\u0013\u0013c+c$\u0013\rc>dUGW3";
        objectArray[45] = "sl_j\u0010Uov]6\nA\u007fu\u0016'\rRy0M0\u000bLo0l-\u000fEn";
        objectArray[46] = "pW\u0016\u0012\u0014SpW\u0001N\u0018\\j\u001c\u0001P\u0018ImmU\tA\u001e}^\u0003O\ne*\u0007[\n";
        objectArray[47] = "^+ZW9=B1X\u000b#)R2\u0013\u001a'!T7IW\"%A5\u0013\u001c=-_-NW,)\\<\u0013\u000b.&U<OW\u000e>T7I+.&U<O?$/";
        objectArray[48] = Float.TYPE;
        BlockUtil.listOfString_2[48] = "java/lang/Float";
        objectArray[49] = "#m(I2Os\u007f8\u0005\u000fY~[*\u001diQu\u0010v\u000fd\u0006%s'O2[\u0018+7\u00162\u0003i{%\u0006~>";
        objectArray[50] = "\u000fc>u\u0007\u0004\u000b!'k7\u0013\u001c'9c[!Jaf57\u001c\u0017a6oUK\u0018!8\u0004";
        objectArray[51] = "I\u0010y\u0013VK\u0012\u0000*\u001c6\u0217tOm\u0007LZ\u0004\u001bqT_7";
        objectArray[52] = "|\u0016<\u001b\u0019@sW,\u0002wRBVh\u0012\u001bO$\u00040\u0016G~}V9\u0010F\u0018/\u000e=Lw";
        objectArray[53] = "j/\n*\u0010l->OI\u0199\u0002j/\n*\u0010l->O";
        objectArray[54] = "\u0002\u0004`LY#Y\u000f+F`>P\u0013&+Z6_\u001b#S\n<S\u000eZ";
        objectArray[55] = "#%YW\u001cj?!\u0006_x`=*\\]/0d~\u0000\u000bxq>&^U\u001cm:yV";
        objectArray[56] = "A\bl(R~\u0006\u0019)K\n\u0010N\u001a)z_ @\u001cd)c \u0013\u000bdwS.\u0015F7K";
        objectArray[57] = "uPl\u0006}yu\u001ebW\u0019\u02a5DRoPda8\t\u007f\u0003k\u0001";
        objectArray[58] = "jk\fG+#+\u007f\u0000FL26xQw&sa.PM5t *=\u001d*r4z_J%2:\u0011";
        objectArray[59] = "\u0019STF\"\u000f\b\u0016\u0015\u0005NZ\u0003\u0005O\u0017\u0019\r\\X\u0014{5F\u0019\u0014IDtZ\u0018\u0004";
        objectArray[60] = "YLmM>\u0014CStCZ\u0006R^pS\rQ\u000b\b-\u0001Z\u0003L\u0003oV#X\u0002Ax";
        objectArray[61] = "\u0005\u0018\"oWAB\tg\f\u05ec/P\u0001!c\rM\u0007\u000eamf";
        objectArray[62] = "\u000f\u00006FUR\u0013E.T2\u04bec\u0011.\u0014IA\u001aJ`V^(";
        objectArray[63] = "~O\u0005Nn\u0000oV\u000b\u001aW\u0003o@\u0015\u001a+\u0005i-P\u0014m\u0005*V\u000b\u001f&\u000f\u0013";
        objectArray[64] = "\u001bs)w\thH:5&o2DA/!\t:O\ns3\u0004m\u001fi\"sR0\"36.P3\u001f`\u007f2\u0001U";
        objectArray[65] = "\"7S\u001a@\u00131\"]R<\u0004\"!C[@\u00135\u0015O\\@\u001f)!Y R\u0017*%AL_\f7%\"JZD %@\u001dU\u0004.N";
        objectArray[66] = "sd\u0016\u0000\u0012Xi{\u000f\u000evJxv\u000b\u001e!\u001d! _HvOf+\u0014\u001b\u000f\u0014(i\u0003";
        objectArray[67] = "w-,d^*,&gng1!1Pn\u0017-Hpfe\b>.t-a\rQ";
        objectArray[68] = "&Va>.rn\u001ftaJ\u04ccV\u0016l'0ehYl'*\t<\u000075!kk\u000fw;J";
        objectArray[69] = "Wm#|z@\u0004$?-\u001c\u0016\tr9*}\u001b\u0015\u0014\u007f-~\u0005\u0017l/'r\u0010n.5%s\u0012\b*~!v}";
        objectArray[70] = "\u000b**Bpi\u000f; \u0019\u0012g\u0002>;An\f\n((En6^%5P\u0012l\u00078>Vm1\u001ef!(";
        objectArray[71] = "d9\u0016E9X~&\u000fK]Jo+\u000b[\n\u001d6\u007fQ\u000b]Oqv\u0014^$\u0014?4\u0003";
        objectArray[72] = "\u001dk\u0003aL/\u000f5\nh+n\u000e \u0000p+~\u0005a\u0002gI)\n!\f\f";
        objectArray[73] = "a\u0001\u0010nA-n\u0000\u0004.\"\rG<*\u001ffKa\u0001\u0010nA-n\u0000\u0004.";
        objectArray[74] = "Z\u001e2bm\u0016\tW.3\u000bB\u000f\u000bTgeI\u001b\u001e,7oE\u000egn-mD\f\u0001jfiAc";
        objectArray[75] = "O$I+K\u0014\u001b8\u001a8&\u046dr?Z1[\u0019\u000b1I`XdH.F>I\u0002LeB;&";
        objectArray[76] = "vl\u0016<+2ff\u0016 F\u000fYZ!\u0013\u001cUvl\u0016<+2ff\u0016 ";
        objectArray[77] = "^c\u0017GqpAvLY\u0016|Pe<Tr~=}KMw)\u0005y\u0000E&\u0013";
        objectArray[78] = "RaN\u0006(EH~W\bLWYsS\u0018\u001b\u0000\u0000&\rKLRG.L\u001d5\t\tl[";
        objectArray[79] = "C\u0012W%/u\u0018\f[!B%J\u0015z(%!D\u00120s}$KXV!% \u0017iU,({\u0019\u0013\u000f=-#'";
        objectArray[80] = "\u001e;D\u0006f_\u0004$]\b\u0002M\u0015)Y\u0018U\u0019N}\u0005E\u0002H\u000btF\u001d{\u0013E6Q";
        objectArray[81] = "{ .RTF<1k1\u038a(:oy\\\u0002\u0013(1pU";
        objectArray[82] = "k\u0011c\u001d\u0012RoZkL(\u0007\u007fI`\u0000Sj5X}\u0013G\f1\u0013y\u0016(";
        objectArray[83] = "xs5\r\u0000\u000f?bpn\u055da~gpV\u0000\f#gf\u001e";
        objectArray[84] = "\u0018y\u000bR\u000b&\t<J\u0011gs\u0002/\u0010\u00030$\\|Eo\u0019%\u00043D\u001d\u001dg\u001d-";
        objectArray[85] = ":+\u0004[=\u001e,%U\bZ\u0533\\*[\t6M:x\u0003\rj|";
        objectArray[86] = "Vp;Ue M5.L\u0000\u02050d%C=bRu<Mi[";
        objectArray[87] = "|\u0004_77b!\u001d\u0001(Ia{/E# l\u001c\u0001R`-q`VV%7\u001de\u001dV9v\"d\r\u0003:I";
        objectArray[88] = "v@\u0013*sJ>\t\u0006u\u0017\u0454\u0006\u0000\u001e3m]8O\u001e3w1l\u0016E!|S;\u0019\u0005/\u0017";
        objectArray[89] = "U%h\u0012Jo\u0016pnA'aN%>KJ\u001dC,k@L\u007f\u0014#+N'";
        objectArray[90] = ".%\f\\:]mp\n\u000fWN)\u0016R\u000e8K?&5['I=%S_lM8J";
        objectArray[91] = "eJ\u0013D{*q\u001c\u0003N\u0000l`\t\u0007\u001ce\u0017e\b\u0003\u0015?(d\u0018V\u0016\u0000w~\u0013\u0004\u000b\u007f*gM\u001bu";
        objectArray[92] = "M1Gw\u0015\u0017\u0005xR(q\u0011=~Ir\u0017\bYbM-\u001fl";
        objectArray[93] = "B\u001d/x?FBS!)[\u03f6s\u0013q!cZ\u000b\u0013?/2";
        objectArray[94] = "L@[k/QH\u001eFw\u0015\u000bZ/E.jS]\u0014Tk+\u0010";
        objectArray[95] = "\u000fHD&\u0007C\u001e\r\u0005ek\u0016\u0015\u001e_w<AKH\u0003\u001bQ\b\u0012\u001cT}UC\u0016\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[96] = "^ -\u0013b%Zc:^\u0000q$!h\u0000llBs0\u00040]\u001b!9\u00021;Iy=^\u0000";
    }

    private static Class calcClass_214(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockUtil.calcInt_243(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_642(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_643(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_644(long l, long l2) {
        int n = BlockUtil.calcInt_243(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockUtil.calcClass_214(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockUtil.calcClass_214(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockUtil.calcField_642(clazz3, string2, clazz2)) != null) {
                    BlockUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockUtil.calcField_643(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockUtil.calcClass_214(246981515276858L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_642(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_643(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_644(long l, long l2) {
        int n = BlockUtil.calcInt_243(l, l2);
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
                clazz3 = BlockUtil.calcClass_214(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockUtil.calcClass_214(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockUtil.calcMethod_642(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockUtil.calcClass_214(246981515276858L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockUtil.calcMethod_643(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockUtil.calcClass_214(246981515276858L, 0L);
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

    private static MethodHandle calcMethodHandle_214(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == 'y' || c == 'o' || c == 'D') {
                field = BlockUtil.calcField_644(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockUtil.calcMethod_644(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_267(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockUtil.calcMethodHandle_214(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_281(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockUtil.class, "calcObject_266", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockUtil.class, "calcObject_267", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

