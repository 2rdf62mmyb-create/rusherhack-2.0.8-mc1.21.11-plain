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
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Tuple;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.BlockStateUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.HashSetUtil2;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class LiquidBlockUtil
implements IChunkProcessor$Processee {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private LiquidBlockUtil() {
    }

    private static /* synthetic */ void lambda$process$3(ChunkPos object, boolean bl, HashMap hashMap) {
        block8: {
            boolean bl2;
            ChunkPos class_19232;
            long l;
            block6: {
                block7: {
                    l = longValue ^ 0x5C9499CAD6D8L;
                    class_19232 = object;
                    String string = Search.getString();
                    Search.search.concurrentHashMap.remove(class_19232);
                    object = new HashSetUtil2();
                    String string2 = string;
                    hashMap.forEach((arg_0, arg_1) -> LiquidBlockUtil.lambda$process$1((HashSetUtil2)object, arg_0, arg_1));
                    bl2 = object.hashMap.isEmpty();
                    if (string2 == null) break block6;
                    if (bl2) break block7;
                    Search.search.concurrentHashMap.put(class_19232, (HashSetUtil2)object);
                    bl2 = bl;
                    if (string2 == null) break block6;
                    if (bl2) break block7;
                    bl2 = (Boolean)Search.search.booleanSetting_10.getValue();
                    if (string2 != null) {
                        if (bl2) {
                            long cfr_ignored_0 = 0x48F9006CABBD7AD7L ^ l;
                            String string3 = object.hashSet.stream().map(class_22482 -> {
                                long l = longValue ^ 0x7014347AF9A6L;
                                return class_22482.method_9518().getString();
                            }).collect(Collectors.joining(", "));
                            long cfr_ignored_1 = 0xBECF8770C6F8C79L ^ l;
                            long cfr_ignored_2 = 0x748ABAA30EF416F9L ^ l;
                            ChatUtils.print("Search has found " + object.hashMap.size() + " blocks: " + string3);
                        }
                        bl2 = (Boolean)Search.search.booleanSetting_13.getValue();
                    }
                    if (string2 == null) break block6;
                    if (bl2) {
                        Search.search.boolValue = 5 >> 2;
                    }
                }
                bl2 = (Boolean)Search.search.booleanSetting_1.getValue();
            }
            if (!bl2) break block8;
            long cfr_ignored_3 = 0x4B5B89D363D417FAL ^ l;
            long cfr_ignored_4 = 0x431686126503A3DFL ^ l;
            long cfr_ignored_5 = 0x5DEB16D850D49EEEL ^ l;
            ChatUtils.print("chunk " + String.valueOf(class_19232) + " has " + object.hashMap.size() + " blocks");
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isActive() {
        long l = longValue ^ 0xF557E555080L;
        String string = Search.getString();
        Search search = Search.search;
        if (string != null) {
            if (search == null) return false;
            search = Search.search;
        }
        boolean bl = search.isToggled();
        if (string == null) return bl;
        if (!bl) return false;
        bl = Search.search.blockListSetting.isToggled();
        if (string == null) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    private static /* synthetic */ void lambda$process$1(HashSetUtil2 hashSetUtil2, BlockPos class_23382, BlockState class_26802) {
        block6: {
            VoxelShape class_2652;
            boolean bl;
            HashSetUtil2 hashSetUtil22;
            block5: {
                long l = longValue ^ 0x7539AFFB3717L;
                hashSetUtil22 = hashSetUtil2;
                BlockState class_26803 = class_26802;
                hashSetUtil2 = ((BlockBehaviour.class_4971)class_26803).method_26204();
                String string = Search.getString();
                HashSetUtil2 hashSetUtil23 = hashSetUtil2;
                BlockPos class_23383 = class_23382;
                Search search = Search.search;
                bl = search.calcBool_99(class_23383, (Block)hashSetUtil23);
                if (string == null) break block5;
                if (!bl) break block6;
                bl = hashSetUtil2 instanceof LiquidBlock;
            }
            if (bl) {
                BlockState class_26804 = class_26802;
                Minecraft class_3102 = Globals.Minecraft;
                BlockPos class_23384 = class_23382;
                ClientLevel NarrationElementOutput = class_3102.level;
                FluidState class_36102 = ((BlockBehaviour.class_4971)class_26804).method_26227();
                class_2652 = class_36102.method_17776((BlockGetter)NarrationElementOutput, class_23384);
            } else {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                BlockPos class_23385 = class_23382;
                ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                BlockState class_26805 = class_26802;
                class_2652 = ((BlockBehaviour.class_4971)class_26805).method_26218((BlockGetter)NarrationSupplier, class_23385);
            }
            VoxelShape class_2654 = class_2652;
            hashSetUtil22.hashMap.put(class_23382, (Tuple<VoxelShape, Integer>)new Tuple((Object)class_2654, (Object)Search.search.blockListSetting.calcInt_578((Block)hashSetUtil2)));
            hashSetUtil22.hashSet.add((Block)hashSetUtil2);
        }
    }

    @Override
    public void process(ChunkPos object, boolean bl) {
        long l = longValue ^ 0x4A5213E43F09L;
        LiquidBlockUtil liquidBlockUtil = liquidBlockUtil2;
        LiquidBlockUtil liquidBlockUtil2 = object;
        object = liquidBlockUtil;
        Consumer<HashMap<BlockPos, BlockState>> consumer = arg_0 -> LiquidBlockUtil.lambda$process$3((ChunkPos)liquidBlockUtil2, bl, arg_0);
        Predicate<BlockState> predicate = class_26802 -> {
            boolean bl;
            block6: {
                block7: {
                    boolean bl2;
                    block2: {
                        block3: {
                            String string;
                            block4: {
                                block5: {
                                    long l = longValue ^ 0x6E723FD4C1L;
                                    string = Search.getString();
                                    BlockState class_26803 = class_26802;
                                    bl2 = Search.search.blockListSetting.contains(((BlockBehaviour.class_4971)class_26803).method_26204());
                                    if (string == null) break block2;
                                    if (bl2) break block3;
                                    bl = (Boolean)Search.search.booleanSetting_9.getValue();
                                    if (string == null) break block4;
                                    if (!bl) break block5;
                                    BlockState class_26804 = class_26802;
                                    bl2 = ((BlockBehaviour.class_4971)class_26804).method_26204().equals(net.minecraft.world.level.block.Blocks.BEDROCK);
                                    if (string == null) break block2;
                                    if (bl2) break block3;
                                }
                                bl = (Boolean)Search.search.booleanSetting_14.getValue();
                            }
                            if (string == null) break block6;
                            if (!bl) break block7;
                            BlockState class_26805 = class_26802;
                            bl = ((BlockBehaviour.class_4971)class_26805).method_26204().equals(net.minecraft.world.level.block.Blocks.SPAWNER);
                            if (string == null) break block6;
                            if (!bl) break block7;
                        }
                        bl2 = true;
                    }
                    return bl2;
                }
                bl = false;
            }
            return bl;
        };
        LiquidBlockUtil liquidBlockUtil3 = liquidBlockUtil2;
        BlockStateUtil blockStateUtil = JsonConfigurationUtil.jsonConfigurationUtil.getBlockStateUtil();
        blockStateUtil.scanChunk((ChunkPos)liquidBlockUtil3, predicate, consumer);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                LiquidBlockUtil.longValue = VectorUtil.calcUtil3_2(-3760735639218986104L, -6542423041700315175L, MethodHandles.lookup().lookupClass()).calcLong_10(3154867774651L);
                LiquidBlockUtil.listOfObject = new Object[91];
                LiquidBlockUtil.listOfString_2 = new String[91];
                LiquidBlockUtil.doVoid_632();
                LiquidBlockUtil.map = new HashMap<K, V>(13);
                var0 = LiquidBlockUtil.longValue ^ 79085366852078L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "\u00a3H\u0018\u00bc\u00ba\u0094\u00f0TJ*C\u00d5\u00a1\u00d7\u00e2\u008ae\u0019\u001d\u0099m\u00b31+H\u00a0\u0083h=;\u008c\u00ad\u00c6?\u00ea\u008b\u00d0\u000b\u00af\u001b\u0018 \u009a\u0001U\u00d2-kE:[?\u00c9M\u009d\u00e6\u0086\u00b0\u0095/\u00fb\u0088k\u0096\u00cc\u0010~g\u0015\u00f4\u0017\u008b\u00db\u001c\u00d3\u007f\u00c1\u0087*\u00ba\u00016\u0010<\u009aiQ{\u001a\u00fb\u00fcBqzC\u00079\u00b9\u00ce";
                var8_6 = "\u00a3H\u0018\u00bc\u00ba\u0094\u00f0TJ*C\u00d5\u00a1\u00d7\u00e2\u008ae\u0019\u001d\u0099m\u00b31+H\u00a0\u0083h=;\u008c\u00ad\u00c6?\u00ea\u008b\u00d0\u000b\u00af\u001b\u0018 \u009a\u0001U\u00d2-kE:[?\u00c9M\u009d\u00e6\u0086\u00b0\u0095/\u00fb\u0088k\u0096\u00cc\u0010~g\u0015\u00f4\u0017\u008b\u00db\u001c\u00d3\u007f\u00c1\u0087*\u00ba\u00016\u0010<\u009aiQ{\u001a\u00fb\u00fcBqzC\u00079\u00b9\u00ce".length();
                var5_7 = 40;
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
                    var9_3[var7_4++] = LiquidBlockUtil.calcString_539(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "Ak\u0091\u00c3\u00ae\u00e4@ ~\u00c6,\u00f6\u00f6W\u00b1R\u0010%z\u008c\u00b2\u00c6\u009bg\u00f5\u00a85\u00cf\u0094\u00b9d\u00ef\u0098";
                    var8_6 = "Ak\u0091\u00c3\u00ae\u00e4@ ~\u00c6,\u00f6\u00f6W\u00b1R\u0010%z\u008c\u00b2\u00c6\u009bg\u00f5\u00a85\u00cf\u0094\u00b9d\u00ef\u0098".length();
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
                    var9_3[var7_4++] = LiquidBlockUtil.calcString_539(var10_9).intern();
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
        LiquidBlockUtil.listOfString = var9_3;
        LiquidBlockUtil.listOfString_1 = new String[6];
        LiquidBlockUtil.listOfString[5] = "C\u00ceGP\u00970$>";
        LiquidBlockUtil.listOfString_2[5] = "java/lang/Void";
        LiquidBlockUtil.listOfString_2[17] = "java/lang/Boolean";
        LiquidBlockUtil.listOfString_2[23] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_289(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_539(byte[] byArray) {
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

    private static String calcString_540(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x424D;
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
            LiquidBlockUtil.listOfString_1[n2] = LiquidBlockUtil.calcString_539(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_746(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LiquidBlockUtil.calcString_540(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_839(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_749(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 57;
            case 2 -> 34;
            case 3 -> 29;
            case 4 -> 7;
            case 5 -> 23;
            case 6 -> 30;
            case 7 -> 42;
            case 8 -> 54;
            case 9 -> 22;
            case 10 -> 40;
            case 11 -> 55;
            case 12 -> 8;
            case 13 -> 56;
            case 14 -> 21;
            case 15 -> 47;
            case 16 -> 63;
            case 17 -> 4;
            case 18 -> 5;
            case 19 -> 52;
            case 20 -> 0;
            case 21 -> 17;
            case 22 -> 25;
            case 23 -> 2;
            case 24 -> 13;
            case 25 -> 51;
            case 26 -> 61;
            case 27 -> 39;
            case 28 -> 62;
            case 29 -> 27;
            case 30 -> 45;
            case 31 -> 43;
            case 32 -> 53;
            case 33 -> 12;
            case 34 -> 14;
            case 35 -> 6;
            case 36 -> 60;
            case 37 -> 50;
            case 38 -> 20;
            case 39 -> 32;
            case 40 -> 18;
            case 41 -> 11;
            case 42 -> 37;
            case 43 -> 46;
            case 44 -> 49;
            case 45 -> 19;
            case 46 -> 33;
            case 47 -> 15;
            case 48 -> 58;
            case 49 -> 38;
            case 50 -> 35;
            case 51 -> 24;
            case 52 -> 9;
            case 53 -> 28;
            case 54 -> 48;
            case 55 -> 1;
            case 56 -> 16;
            case 57 -> 26;
            case 58 -> 10;
            case 59 -> 36;
            case 60 -> 44;
            case 61 -> 3;
            case 62 -> 31;
            default -> 59;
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
        LiquidBlockUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_632() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")a1>[O5{3bA[%xxsES#}\">\u0476";
        objectArray[1] = "]M\rkz#AW\u000f7`7QTD&d?WQ\u001ek\u0131";
        objectArray[2] = "d3!]\u000b$d36\u0001\u0007+~x6\u001f\u0007>y\tdJT~";
        objectArray[3] = "P\u0001/V4hN\t5\u0019|hT\u0003-^us\u00140+R~tY\u0001-R";
        objectArray[4] = "\u000br]o\u0005\t\u0015zG M\t\u000fp_gD\u0012OPD`X\t\fvY";
        objectArray[5] = Void.TYPE;
        LiquidBlockUtil.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "N\bd:~fR\u0012ffdrB\u0011-w`zD\u0014w:e~Q\u0016-\u0364";
        objectArray[7] = "\u001cD b\u0012\u000f\u0000^\">\b\u001b\u0010]i/\u000f\b\u0016\u00184)\u0014\u000e\u001aX b\"\u0015\u001cZ\"-\u000e)\u0016B3%\u000e\u001d";
        objectArray[8] = "\u0002~5X8k\u0002~\"\u00044d\u00185\"\u001a4q\u001fDsDa4";
        objectArray[9] = "\u0017;mNG\u0002\u0017;z\u0012K\r\rpz\fK\u0018\n\u0001+R\u001eS";
        objectArray[10] = "_\\W_CjCFU\u0003Y~SE\u001e\u0012^mU\u0000C\u0014EkY@W_bzDZY\u001fV";
        objectArray[11] = "t0MGy|\u007f?\\\b\u0018rt4XR";
        objectArray[12] = "?\u0014\t,xq?\u0014\u001ept~%_\u001entk\".O4-(";
        objectArray[13] = ">g\u001fmWS5h\u000e\"*K&o\u0007k";
        objectArray[14] = "FpDh7}ZjF4-iJi\r%)aLlWh,eYn\r\u0275";
        objectArray[15] = ";\u0016\u0017w\u0012s;\u0016\u0000+\u001e|!]\u00005\u001ei&,RlN";
        objectArray[16] = "+uu7E\u0013 zdx)\u0010.xf7\u0005";
        objectArray[17] = Boolean.TYPE;
        LiquidBlockUtil.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "HZ$\u0005\bRT@&Y\u0012FDCmH\u0015UB\u00060N\u000eSNF$\u00056NT\\\u0010N\u000eSNF$";
        objectArray[19] = "\u0006\u0018\u000e'U6\u001a\u0002\f{O\"\n\u0001GjK*\f\u0004\u001d'N.\u0019\u0006G\u0176";
        objectArray[20] = "q\u0016\u00061e]q\u0016\u0011miRk]\u0011siGl,@,;\f";
        objectArray[21] = "EC\u0014@>n[K\u000e\u000fXz\\J1Dd";
        objectArray[22] = "\u007f()z&\u000ft'85A\ra,8~z";
        objectArray[23] = Integer.TYPE;
        LiquidBlockUtil.listOfString_2[23] = "java/lang/Integer";
        objectArray[24] = "GaiO\b*Ga~\u0013\u0004%]*~\r\u00040Z[.WTs";
        objectArray[25] = "\u0007\u0016&+4Y\u0007\u00161w8V\u001d]1i8C\u001a,c<k\u0002";
        objectArray[26] = "T\u000e(SkzT\u000e?\u000fguNE?\u0011g`I4nK3";
        objectArray[27] = "9KHF/6%QJ\u001a5\"5R\u0001\u000b1*3W[F4.&U\u0001\u04f1";
        objectArray[28] = "Gk)-\u0007.Yc3ba:^b\u0012-Y";
        objectArray[29] = "/;)7sL/;>k\u007fC5p>u\u007fV2\u0001n(.";
        objectArray[30] = "T\u0017<9f\u001cT\u0017+ej\u0013N\\+{j\u0006I-~$3";
        objectArray[31] = "R\u000fqF\u001eEN\u0015s\u001a\u0004Q^\u00168\u000b\u0000YX\u0013bF\r@TSQ\u0004\u0003R\\\u0011e";
        objectArray[32] = "\u001bV4ym{\u0005^.60z\u0003R#um]\u0005E'y.";
        objectArray[33] = "4T,}} *\\62 !,P;q}\u00161Y6y0!1G";
        objectArray[34] = "C\\.?xI]T4p5SG^-,$YGIv\u001d9RJH*,3R]u9->qHM";
        objectArray[35] = "\u0013i_Hu=\u000fs]\u0014o)\u001fp\u0016\u0005k!\u0019uLHf8\u00155M\u0012n$\u000f5W\u0004m-\u001foKHW$\u001db]\u0014J-\u000fhY\u0001b";
        objectArray[36] = "TfoJ\u0012hJnu\u0005OiLbxF\u0012^QkuN_iQuj";
        objectArray[37] = "9wg\u0018F82xvW+<2dB\u001c\u0019!6xr\u001c";
        objectArray[38] = "\no`\u001bJ1\u0014gzT\u00021\u000emb\u0013\u000b*NL\u007f9\u000b*\u0013{{\u001f\u0016";
        objectArray[39] = " \u007f\\0BR<e^lXF,f\u0015}\\N*cO0QW&#NjYK<#xvQS\u001ayRrC";
        objectArray[40] = "MD%,\u0000\u0010SL?cH\u0010IF'$A\u000b\tc&#M\u0011NJ=";
        objectArray[41] = "D\u001f&?)%X\u0005$c31H\u0006or79N\u00035?: BC't:$^\u001f$?6?O\u0018-tu\u0004D\n&}>1I\u0001$\\44^\u0001$";
        objectArray[42] = "/[VQ@*/[A\rL%5\u0010A\u0013L02a\u0017M\u0018s";
        objectArray[43] = "`H{e%Qw\u0012pT\u0272+tK'h(Gi\nfT";
        objectArray[44] = ".\u0011:J\u0002\u007f1Km\u0018b}7<o\u0003\u001emL\u001bwGYl&\u0014{\u0019\b\u001c";
        objectArray[45] = "\u0013\nOtS\u0014KUJv*\u01bf/V\u000f TND\u0000Kw\u0011";
        objectArray[46] = "B\u0004oPYW\u0019\u0002c\u000bhP\u001a\u0001b\u0007/@sU&Q\u0010K\t\u0007q\u000eV.B\u0004oPYW\u0019\u0002c\u000bh";
        objectArray[47] = "]\bk\u0000A,\u0005Wn\u00028\u0490aT+TFv\n\u0002o\u0003\u0003";
        objectArray[48] = "\u0013C\u0002)\u0002t\u0006R\u001fobu\u0014[\u001e8%e}P\u000e2\u00191\u001c\u0003\u00050\r\u000b\u0013C\u0002)\u0002t\u0006R\u001fob";
        objectArray[49] = ":9\u001d/m\u001d`=U/\u000e\bekH;Y_<<\u0012o\u000eXk9H(4\f`{^";
        objectArray[50] = "\\+]>6\u007f\u0001#Q%Wo\u000eni<3}\u000e\u0012\u0007llx\u0006hU;3>c";
        objectArray[51] = "Y\u0018Q[|US\u001f\u000e\fEH\u0004\u0005W\u0001)zSG\r^y-W\u0016\b\u0002:\u0017\u0003\u001dJ\u0014E";
        objectArray[52] = "\u000e\u0018\u001fa+r\u001a\u001f\u00161Mu\u001f\u001a\ng(\u000e\u0006Q\u0005\u007f o\u0003\u0004\u001beM";
        objectArray[53] = "s[6o\"my\u001d)rG\u0228\u0012A1:v2q^km$";
        objectArray[54] = "W3M:,\u001d]4\u0012m\u0015\u0000\n.K`y2]l\u0011=*e\b,\u001b=r\u001d\u0003iH~\u0015";
        objectArray[55] = "\u007fl\u0007B\u001e\u0004'3\u0002@g\u03ccCjM@\u0000Psk\u0012\u0010\u0005";
        objectArray[56] = "Z\u0018*,L\u001dE\u0019/o'\\=B)e\u001dAD\u0019/iFp\f\u00128/\u0016\tW\u00144t'";
        objectArray[57] = "ho\u0013\u0006G*=-A\n!%\u0001?G\u001eEwcn\u0013\u0017ALkl\u0007\u0003\u001a.:8\u000e\u0007!";
        objectArray[58] = "\u000e\u0011As`)]EG,\u0018\u007f\f\u0018^#O(SE\u0005O|}\f\u0014TwupW\n";
        objectArray[59] = "\u000099X\u000e_\u0001fi]c\u0017\u001au\u0004\u000fZT\u001fl~]\r\u000bY\t4\u0006X\u0017\u0002sfQ\u0007Qg9=\u0004\u001b\n\u001dkj[]o";
        objectArray[60] = "m|sYTS}'mZ;P`ye\fR\\Ywe\u001cV:mc=ZKPboc\u000b;";
        objectArray[61] = "c\u0010\u0017$\u0013tbOG!~>iEM=\u0013D4\u0019\u0011;\u001b>fNN}~t=\u001bR&\u0004&jD\u0014C";
        objectArray[62] = "%\u0013w\u0018\u0015I:I JuD \t\n@\u001eJG\n\"S\u0005\u0013<\u0010.K\u0012*|\u0002;C\u0004A)C7\u0010u";
        objectArray[63] = "\u001b*\u0002H\u0017\u000b\r|J\u0016o\r\n1)T\u0015\u0003\u0001\"r\u0019\u000e\u0012]|\u000bB\b\u001e\u0006M";
        objectArray[64] = "APRf$RK\u0016M{A\u01df EM{.\u000b\\QJr~";
        objectArray[65] = "\u0005\u0015boB\r\u001aO5=\"\u0015\u0006\u0007?^M\u0003\u0000\u000eh?\u001e\b\u0002\u001aR";
        objectArray[66] = "\u0017\\uui\u0019\u0002_>8\u0005\u0014\u001bYs!d\u0019\u0007??q>\u0007\u0019Em&aA|Urt>\u000f\u0016Z~*o\u007f";
        objectArray[67] = "\u0012b\f[8jJ=\tYA\u0532.>L\u000f?0Eh\bXz";
        objectArray[68] = "Y9VEjW\u0001fSG\u0013\u018be2QF(\u001e\u000f=]\u0018y";
        objectArray[69] = "\b\u0019:\u0016\u0006XPF?\u0014\u007f\u00ab4\u0014:H\u0004[I\bqN\u001a";
        objectArray[70] = "%Mu\u001fY]}\u0012p\u001d \u04a2\u0019@~[\u0010\u0007cA4XQd'C0D_^sHrR \u000ed\u00104PJ\u0001hNe ";
        objectArray[71] = "\u0000k`\u000bB\u0012\u0014li[$\u0007\u0001\u007f\u0018T\u001dU\u0015vb\u0006J\nS\u0013r\u0019\u0018U\u001dy}\u0015F\u0004m";
        objectArray[72] = "#NU6\tH6M\u001e{eO3qHd\nJ%A/a\u0018\u0012s]En\u0014L\"-";
        objectArray[73] = "*p~\b\u001d:!5-Kz'(r.U\u0016\u0015|1q\rDB%lr\rKs\u007f0?\u0002z.4u~Q\u0000/~v?2\u001b%9o4I\u0016:&4N";
        objectArray[74] = "AA~^muD\u0014`D\u0000\u007fC\u0014xBkh$\u0016q\u0010>kILw^j\u0014\u0014I'WenF\u001ex\u0011\u0000";
        objectArray[75] = "T!aw\\^\u0000*#a#\u0001\u00072>tO3[sg##\u0018\r>>kJ\u000e[v`\u0013";
        objectArray[76] = "\u0001\u007f \u0019p\tY %\u001b\t\u0215=#`MwSVu$\u001a2";
        objectArray[77] = "DRo^s4\u001c\rj\\\n\u0542x\u0002t\u00110<\u0001Yr\u001dk\r";
        objectArray[78] = "y\u00114\"\\\u000feZ2<f\u0142\u0015U:f\u0002\r/\u00011$\u0014rz\u00062\"\\\u0013)\r06f";
        objectArray[79] = "2\u000e6q \njQ3sY\u049b\u000eS-4fJ7\u000br1d";
        objectArray[80] = "eF\u000b-i\u0013s\u001dU4Q\u001az\u001aT67\u0017\u001d\u0003H04\u0012q\nJ:ix{\u0016\ri.\u0015!\u0010C=Q";
        objectArray[81] = "AC\u0014oVo\u0019\u001c\u0011m/\u015e}\u001fT;Q5\u0016I\u0010l\u0014";
        objectArray[82] = "c\f*h\u0014f~MkT\tapTY4\u000flz2+-\nip\u000et%\fx\u0019\b/7OjzRu+I\n\"\r#>B3#\nv)r1hNx%\u0019d)B+T";
        objectArray[83] = "qM\u0002>I|+IJ>*i.\u001fW*}6~B\fF\u0014hp\u0016L|@c2\u0000";
        objectArray[84] = "Cd\u0010\u001a_^IcOMfC\u001ey\u0016@\nqI;L\u001eV&\u0013gJ\u0018W\u0017I;\u0007\u0017fJ\u0002~FD\u001cKH}\u0007'\u0007A\u000fd\f\\\n^\u0010?v";
        objectArray[85] = "NHIZGNK\u0016\u001f[xLI/\u0012Z\u0017I_\u001fu_\u0005\u0011\t\u0003\u001fP\tOXs";
        objectArray[86] = "7\u000ep\u0017\b\u0019/\r'\u0013f\u000f7\u0000*VfF,\u0011v\u001b\u001f\u001d*\u001d-*]\u00061\u000b=A\bG=XL";
        objectArray[87] = "\u0006C8_;\u0011\u0011\u00193n\u0398k\u0006C8_;\u0011\u0011\u00193";
        objectArray[88] = "\u001dH&.\u0010c\u0001\u001a(e|g\u0013tz{\u0007>\u0000L)/\u0001a";
        objectArray[89] = "]?;\u0018Z3Xj%\u000277QvY\u0013N+\u0006v0\u000f\n,I\u000e<XU#Uo9\rK98";
        Object[] objectArray2 = objectArray;
        objectArray[90] = "\"\u0003\u0012 \u0014J=YErtQ=\u001f\"!M\u00128\u0006Xs\u001aM~c\u0012(OQ%\u0019@\u007f\u0010\u0017@S\u001b*\fL:\u0001LuJ)";
    }

    private static Class calcClass_558(long l, long l2) {
        Class<?> clazz = null;
        int n = LiquidBlockUtil.calcInt_749(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LiquidBlockUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1674(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1675(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1676(long l, long l2) {
        int n = LiquidBlockUtil.calcInt_749(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LiquidBlockUtil.calcClass_558(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LiquidBlockUtil.calcClass_558(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LiquidBlockUtil.calcField_1674(clazz3, string2, clazz2)) != null) {
                    LiquidBlockUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LiquidBlockUtil.calcField_1675(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LiquidBlockUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LiquidBlockUtil.calcClass_558(815591651817642L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1674(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1675(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1676(long l, long l2) {
        int n = LiquidBlockUtil.calcInt_749(l, l2);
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
                clazz3 = LiquidBlockUtil.calcClass_558(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LiquidBlockUtil.calcClass_558(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LiquidBlockUtil.calcMethod_1674(clazz, string, clazz2, n2, classArray2)) != null) {
                        LiquidBlockUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LiquidBlockUtil.calcClass_558(815591651817642L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LiquidBlockUtil.calcMethod_1675(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LiquidBlockUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LiquidBlockUtil.calcClass_558(815591651817642L, 0L);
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

    private static MethodHandle calcMethodHandle_558(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'v' || c == 'E' || c == 'Q' || c == 'B') {
                field = LiquidBlockUtil.calcField_1676(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LiquidBlockUtil.calcMethod_1676(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_747(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LiquidBlockUtil.calcMethodHandle_558(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_840(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LiquidBlockUtil.class, "calcObject_746", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LiquidBlockUtil.class, "calcObject_747", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

