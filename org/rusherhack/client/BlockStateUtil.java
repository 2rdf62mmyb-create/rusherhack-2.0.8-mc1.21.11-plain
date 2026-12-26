/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import io.netty.buffer.Unpooled;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.IdMap;
import net.minecraft.core.Vec3i;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.GlobalPalette;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.client.Minecraft;
import net.minecraft.core.SectionPos;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.BitStorage;
import net.minecraft.util.ZeroBitStorage;
import net.minecraft.world.level.chunk.SingleValuePalette;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSectionBlocksUpdatePacket;
import org.rusherhack.client.api.accessors.world.IMixinPalettedContainer;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class BlockStateUtil
implements Globals,
IChunkProcessor {
    private final ConcurrentNavigableMap<ChunkPos, Boolean> concurrentNavigableMap;
    private final LinkedHashSet<IChunkProcessor$Processee> linkedHashSet;
    private final Future<?>[] listOfFuture;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static boolean[] calcBoolArray(Predicate<BlockState> class_268022) {
        long l = longValue ^ 0x37DD56D95CB0L;
        BlockState class_26803 = class_268022;
        boolean[] blArray = new boolean[Block.BLOCK_STATE_REGISTRY.method_10204()];
        int[] nArray = CipherUtil6.getIntArray_27();
        for (BlockState class_268022 : Block.BLOCK_STATE_REGISTRY) {
            if (nArray != null) {
                if (!class_26803.test(class_268022)) continue;
                blArray[Block.BLOCK_STATE_REGISTRY.method_10206((Object)class_268022)] = 2 ^ 3;
            }
            if (nArray != null) continue;
        }
        return blArray;
    }

    public static void doclass_2826(LevelChunkSection object, Predicate<BlockState> object2, BiConsumer<Vec3i, BlockState> biConsumer) {
        Palette class_28372;
        int[] nArray;
        long l;
        block13: {
            block12: {
                BitStorage class_64902;
                block11: {
                    LevelChunkSection class_28262;
                    l = longValue ^ 0xD69973FEBE4L;
                    nArray = CipherUtil6.getIntArray_27();
                    LevelChunkSection class_28263 = class_28262 = object;
                    if (nArray != null) {
                        if (class_28263 == null) {
                            return;
                        }
                        class_28263 = class_28262;
                    }
                    class_28372 = ((IMixinPalettedContainer)class_28263.method_12265()).getData();
                    object = class_28372.storage();
                    class_64902 = object;
                    if (nArray == null) break block11;
                    if (class_64902 == null) break block12;
                    class_64902 = object;
                }
                if (!(class_64902 instanceof ZeroBitStorage)) break block13;
            }
            return;
        }
        if ((class_28372 = class_28372.palette()) instanceof SingleValuePalette) {
            return;
        }
        boolean[] blArray = BlockStateUtil.calcBoolArray_1(object2, (Palette<BlockState>)class_28372);
        object2 = blArray;
        if (blArray.length == 0) {
            return;
        }
        LevelChunkSection class_28264 = object;
        object = class_28264.method_15212();
        int n = class_28264.method_15215();
        int n2 = class_28264.method_34896();
        long l2 = (1L << n2) - 1L;
        int n3 = 2 & 5;
        int n4 = 3 >> 2;
        int n5 = n3;
        block0: while (true) {
            int n6 = ((LevelChunkSection)object).length;
            block1: while (n5 < n6 && n4 < n) {
                LevelChunkSection class_28265 = object[n3];
                Object object3 = 2 & 5;
                while (true) {
                    int n7;
                    long cfr_ignored_0 = 0x7081BDB19A1B2628L ^ l;
                    if (object3 > 64 - n2) break;
                    n5 = n4;
                    if (nArray == null) continue block0;
                    n6 = n;
                    if (nArray == null) continue block1;
                    if (n5 >= n6) break;
                    int n8 = (int)(class_28265 >> n7 & l2);
                    object3 = object2[n8];
                    if (nArray == null) continue;
                    if (object3 != 0) {
                        long cfr_ignored_1 = 0x7FA2EF40C0B02A89L ^ l;
                        long cfr_ignored_2 = 0x22AC869732A9EA3BL ^ l;
                        long cfr_ignored_3 = 0x5CEB541078B5B145L ^ l;
                        long cfr_ignored_4 = 0x3394CD6616D143D7L ^ l;
                        Vec3i class_23822 = new Vec3i(n4 & 0xFF & 0xF, n4 >> 8, (n4 & 0xFF) >> 4);
                        biConsumer.accept(class_23822, (BlockState)class_28372.method_12288(n8));
                    }
                    ++n4;
                    object3 = n7 += n2;
                }
                n5 = ++n3;
                continue block0;
            }
            break;
        }
    }

    @Override
    public void scanChunk(ChunkPos class_19232, Predicate<BlockState> predicate, Consumer<HashMap<BlockPos, BlockState>> consumer) {
        block6: {
            int n;
            ChunkPos class_19233;
            long l = longValue ^ 0x5EFEFC183E41L;
            int[] nArray = CipherUtil6.getIntArray_27();
            BlockStateUtil blockStateUtil = this;
            Minecraft class_3102 = Globals.Minecraft;
            ChunkPos class_19234 = class_19233 = class_19232;
            int n2 = class_19234.z;
            int n3 = class_19233.x;
            ClientLevel NarrationElementOutput = class_3102.level;
            LevelChunk class_28182 = ((Level)NarrationElementOutput).method_8497(n3, n2);
            int n4 = class_28182.method_12223();
            if (nArray != null) {
                if (n4 != 0) {
                    return;
                }
                n4 = WorldUtils.getMinY();
            }
            int n5 = n4;
            HashMap hashMap = new HashMap();
            int n6 = n = 3 ^ 3;
            while (n6 < class_28182.method_12006().length) {
                block8: {
                    int n7;
                    LevelChunkSection class_28262;
                    block9: {
                        LevelChunkSection class_28263;
                        block7: {
                            if (nArray == null) break block6;
                            class_28263 = class_28182.method_12006()[n];
                            if (nArray == null) break block7;
                            if (class_28263 == null) break block8;
                            class_28263 = class_28262;
                        }
                        n7 = class_28263.method_38292();
                        if (nArray == null) break block9;
                        if (n7 != 0 && nArray != null) break block8;
                        long cfr_ignored_0 = 0x4216DA0FF733D308L ^ l;
                        n7 = n5 + n * 16;
                    }
                    int n8 = n7;
                    BlockStateUtil.doclass_2826(class_28262, predicate, (class_23822, class_26802) -> {
                        long l = longValue ^ 0x77961EEA26AFL;
                        ChunkPos class_19233 = class_19232;
                        class_19232 = class_23822;
                        Vec3i class_23823 = class_23822 = class_19233;
                        Vec3i class_23824 = class_23822;
                        BlockPos class_23382 = new BlockPos(((ChunkPos)class_23823).method_8326() + class_19232.method_10263(), n8 + class_19232.method_10264(), ((ChunkPos)class_23824).method_8328() + class_19232.method_10260());
                        hashMap.put(class_23382, class_26802);
                    });
                }
                n6 = ++n;
            }
            consumer.accept(hashMap);
        }
    }

    private static BlockState[] calcclass_2680Array(Palette<BlockState> class_2680Array) {
        BlockState[] class_2680Array2;
        block3: {
            int n;
            FriendlyByteBuf class_25402;
            long l = longValue ^ 0x567B2061A81FL;
            int[] nArray = CipherUtil6.getIntArray_27();
            BlockState[] class_2680Array3 = class_2680Array;
            if (class_2680Array3 instanceof GlobalPalette) {
                return null;
            }
            FriendlyByteBuf class_25403 = class_25402 = new FriendlyByteBuf(Unpooled.buffer());
            class_2680Array3.method_12287(class_25403, (IdMap)Block.BLOCK_STATE_REGISTRY);
            int n2 = class_25403.method_10816();
            class_2680Array = new BlockState[n2];
            int n3 = n = 5 >> 3;
            while (n3 < n2) {
                class_2680Array2 = class_2680Array;
                if (nArray != null) {
                    class_2680Array2[n++] = (BlockState)Block.BLOCK_STATE_REGISTRY.method_10200(class_25402.method_10816());
                    n3 = n;
                    continue;
                }
                break block3;
            }
            class_2680Array2 = class_2680Array;
        }
        return class_2680Array2;
    }

    @Override
    public void reloadChunks() {
        long l = longValue ^ 0x12E2505539C6L;
        BlockStateUtil blockStateUtil = this;
        Object object = this = WorldUtils.getChunks().iterator();
        while (object.hasNext()) {
            LevelChunk class_28182 = (LevelChunk)this.next();
            object = this;
            LevelChunk class_28183 = class_28182;
            blockStateUtil.concurrentNavigableMap.putIfAbsent(((ChunkAccess)class_28183).method_12004(), 3 >> 1);
        }
    }

    public void doclass_1923(ChunkPos class_19232, boolean bl) {
        long l = longValue ^ 0x70FF94C2700AL;
        BlockStateUtil blockStateUtil = iterator;
        Iterator iterator = blockStateUtil.linkedHashSet.iterator();
        int[] nArray = CipherUtil6.getIntArray_27();
        while (iterator.hasNext()) {
            IChunkProcessor$Processee iChunkProcessor$Processee = (IChunkProcessor$Processee)iterator.next();
            if (nArray != null) {
                IChunkProcessor$Processee iChunkProcessor$Processee2;
                if (!iChunkProcessor$Processee.isActive()) continue;
                iChunkProcessor$Processee = iChunkProcessor$Processee2;
            }
            boolean bl2 = bl;
            ChunkPos class_19233 = class_19232;
            IChunkProcessor$Processee iChunkProcessor$Processee3 = iChunkProcessor$Processee;
            iChunkProcessor$Processee3.process(class_19233, bl2);
            if (nArray != null) continue;
        }
    }

    public static double calcDouble_21(ChunkPos class_19232) {
        long l = longValue ^ 0x62767136F1BEL;
        int[] nArray = CipherUtil6.getIntArray_27();
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        if (nArray != null) {
            if (class_7462 == null) {
                return 0.0;
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            class_7462 = MonsterRoomFeature.player;
        }
        ChunkPos class_19233 = class_19232;
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
        ChunkPos class_19234 = class_19232;
        double d = class_19234.method_8328();
        double d2 = ((Entity)ChatTypeDecoration).method_23318();
        double d3 = class_19233.method_8326();
        LocalPlayer class_7464 = class_7462;
        return ((Entity)class_7464).method_5649(d3, d2, d);
    }

    @Subscribe
    private void setEventChunkUnload(EventChunk$Unload object) {
        long l = longValue ^ 0x4BBBAB0E7053L;
        BlockStateUtil blockStateUtil = object2;
        Object object2 = object;
        object = blockStateUtil;
        Object object3 = object2;
        ((BlockStateUtil)object).concurrentNavigableMap.remove(((EventChunk)object3).getChunkPos());
    }

    @Subscribe(stage=Stage.POST)
    private void setEventRender2D(EventRender2D object) {
        int n;
        int[] nArray;
        block14: {
            block12: {
                block13: {
                    long l = longValue ^ 0x1A2BE931891BL;
                    nArray = CipherUtil6.getIntArray_27();
                    BlockStateUtil blockStateUtil = object2;
                    Object object2 = object;
                    object = blockStateUtil;
                    if (nArray == null) break block12;
                    Minecraft class_3102 = Globals.Minecraft;
                    if (class_3102.level == null) break block13;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (MonsterRoomFeature.player != null) break block14;
                }
                ((BlockStateUtil)object).concurrentNavigableMap.clear();
            }
            return;
        }
        int n2 = n = 0;
        while (n2 < ((BlockStateUtil)object).listOfFuture.length) {
            block20: {
                Object object3;
                block17: {
                    block18: {
                        Future<?> future;
                        block19: {
                            block16: {
                                boolean bl;
                                block15: {
                                    bl = ((BlockStateUtil)object).concurrentNavigableMap.isEmpty();
                                    if (nArray == null) break block15;
                                    if (bl) {
                                        return;
                                    }
                                    object3 = object;
                                    if (nArray == null) break block16;
                                    bl = ((BlockStateUtil)object3).getBool_10();
                                }
                                if (!bl) {
                                    return;
                                }
                                object3 = object;
                            }
                            if (nArray == null) break block17;
                            if (((BlockStateUtil)object3).listOfFuture[n] == null) break block18;
                            future = ((BlockStateUtil)object).listOfFuture[n];
                            if (nArray == null) break block19;
                            if (future == null) break block20;
                            future = ((BlockStateUtil)object).listOfFuture[n];
                        }
                        n2 = future.isDone() ? 1 : 0;
                        if (nArray == null) continue;
                        if (n2 == 0) break block20;
                    }
                    object3 = object;
                }
                Map.Entry entry = ((BlockStateUtil)object3).concurrentNavigableMap.pollFirstEntry();
                ChunkPos class_19232 = (ChunkPos)entry.getKey();
                ((BlockStateUtil)object).listOfFuture[n] = CipherUtil2.calcFuture_2(() -> {
                    long l = longValue ^ 0x250F19009855L;
                    BlockStateUtil blockStateUtil = object2;
                    Object object2 = entry;
                    entry = blockStateUtil;
                    boolean bl = (Boolean)object2.getValue();
                    ChunkPos class_19233 = class_19232;
                    Object object3 = entry;
                    ((BlockStateUtil)object3).doclass_1923(class_19233, bl);
                });
            }
            n2 = ++n;
        }
    }

    @Override
    public void registerProcessee(IChunkProcessor$Processee object) {
        long l = longValue ^ 0x532974FA8697L;
        BlockStateUtil blockStateUtil = object2;
        Object object2 = object;
        object = blockStateUtil;
        ((BlockStateUtil)object).linkedHashSet.add((IChunkProcessor$Processee)object2);
    }

    public BlockStateUtil() {
        long l = longValue ^ 0x229020C9963L;
        BlockStateUtil blockStateUtil = this;
        this.linkedHashSet = new LinkedHashSet();
        BlockStateUtil blockStateUtil2 = this;
        blockStateUtil.concurrentNavigableMap = new ConcurrentSkipListMap<ChunkPos, Boolean>(Comparator.comparing(BlockStateUtil::calcDouble_21));
        this.listOfFuture = new Future[4];
        JsonConfigurationUtil.CONST_4221.subscribe(this);
    }

    private static boolean[] calcBoolArray_1(Predicate<BlockState> predicate, Palette<BlockState> class_2680Array) {
        boolean[] blArray;
        block4: {
            int n;
            long l = longValue ^ 0x7CF25F511F6AL;
            int[] nArray = CipherUtil6.getIntArray_27();
            Predicate<BlockState> predicate2 = predicate;
            BlockState[] class_2680Array2 = class_2680Array = BlockStateUtil.calcclass_2680Array(class_2680Array);
            if (nArray != null) {
                if (class_2680Array2 == null) {
                    return BlockStateUtil.calcBoolArray(predicate2);
                }
                class_2680Array2 = class_2680Array;
            }
            int n2 = class_2680Array2.length;
            boolean[] blArray2 = new boolean[n2];
            int n3 = n = 2 & 5;
            while (n3 < n2) {
                BlockState class_26802 = class_2680Array[n];
                blArray = blArray2;
                if (nArray != null) {
                    blArray[n++] = predicate2.test(class_26802);
                    n3 = n;
                    continue;
                }
                break block4;
            }
            blArray = blArray2;
        }
        return blArray;
    }

    @Subscribe(stage=Stage.POST)
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block6: {
            BlockPos class_23382;
            BlockPos class_23383;
            BlockPos class_23384;
            block5: {
                boolean bl;
                block4: {
                    long l = longValue ^ 0x46D3C1AD0CE3L;
                    int[] nArray = CipherUtil6.getIntArray_27();
                    class_23384 = class_23383;
                    class_23383 = eventPacket$Receive.getPacket();
                    bl = class_23383 instanceof ClientboundBlockUpdatePacket;
                    if (nArray == null) break block4;
                    if (bl) {
                        class_23383 = ((ClientboundBlockUpdatePacket)class_23383).method_11309();
                        class_23384.concurrentNavigableMap.put(new ChunkPos(class_23383), 5 >> 2);
                        return;
                    }
                    class_23382 = class_23383 = eventPacket$Receive.getPacket();
                    if (nArray == null) break block5;
                    bl = class_23382 instanceof ClientboundSectionBlocksUpdatePacket;
                }
                if (!bl) break block6;
                class_23382 = class_23383;
            }
            class_23383 = (IMixinClientboundSectionBlocksUpdatePacket)((ClientboundSectionBlocksUpdatePacket)class_23382);
            SectionPos class_40762 = class_23383.getSectionPos();
            class_23384.concurrentNavigableMap.put(class_40762.method_18692(), 5 >> 2);
        }
    }

    public boolean getBool_10() {
        Iterator iterator;
        long l = longValue ^ 0x3E4863D938A4L;
        BlockStateUtil blockStateUtil = iterator;
        iterator = blockStateUtil.linkedHashSet.iterator();
        int[] nArray = CipherUtil6.getIntArray_27();
        while (iterator.hasNext()) {
            boolean bl = ((IChunkProcessor$Processee)iterator.next()).isActive();
            while (bl) {
                bl = 4 ^ 5;
                if (nArray == null) continue;
                return bl;
            }
        }
        return false;
    }

    @Subscribe
    private void setEventChunkLoad(EventChunk$Load eventChunk$Load) {
        long l = longValue ^ 0x3F006DEDDFC0L;
        BlockStateUtil blockStateUtil = this;
        int[] nArray = CipherUtil6.getIntArray_27();
        EventChunk$Load eventChunk$Load2 = eventChunk$Load;
        blockStateUtil.concurrentNavigableMap.put(((EventChunk)eventChunk$Load2).getChunkPos(), (2 & 5) != 0);
        int n = -1;
        int[] nArray2 = nArray;
        int n2 = n;
        block0: while (true) {
            int n3;
            if (n2 > 1) break;
            int n4 = n3 = -1;
            while (true) {
                block6: {
                    LevelChunk class_28182;
                    ChunkPos class_19232;
                    block7: {
                        LevelChunk class_28183;
                        if (n4 > 1) break;
                        EventChunk$Load eventChunk$Load3 = eventChunk$Load;
                        ChunkPos class_19233 = ((EventChunk)eventChunk$Load3).getChunkPos();
                        int n5 = class_19233.x + n;
                        EventChunk$Load eventChunk$Load4 = eventChunk$Load3;
                        ChunkPos class_19234 = ((EventChunk)eventChunk$Load4).getChunkPos();
                        int n6 = class_19234.z + n3;
                        class_19232 = new ChunkPos(n5, n6);
                        n2 = blockStateUtil.concurrentNavigableMap.containsKey(class_19232) ? 1 : 0;
                        if (nArray2 == null) continue block0;
                        if (n2 != 0 && nArray2 != null) break block6;
                        Minecraft class_3102 = Globals.Minecraft;
                        ClientLevel NarrationElementOutput = class_3102.level;
                        class_28182 = NarrationElementOutput.method_2935().method_21730(n5, n6);
                        if (nArray2 == null) break block7;
                        if (class_28182 == null) break block6;
                        class_28182 = class_28183;
                    }
                    n4 = class_28182.method_12223() ? 1 : 0;
                    if (nArray2 == null) continue;
                    if (n4 == 0) {
                        blockStateUtil.concurrentNavigableMap.put(class_19232, (4 ^ 5) != 0);
                    }
                }
                n4 = ++n3;
            }
            n2 = ++n;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                BlockStateUtil.longValue = VectorUtil.calcUtil3_2(2175470054050750103L, -7819961510206747014L, MethodHandles.lookup().lookupClass()).calcLong_10(260707060229464L);
                BlockStateUtil.listOfObject = new Object[141];
                BlockStateUtil.listOfString = new String[141];
                BlockStateUtil.doVoid_1106();
                BlockStateUtil.map = new HashMap<K, V>(13);
                var0 = BlockStateUtil.longValue ^ 4784607100991L;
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
                var8_3 = new long[6];
                var5_4 = 0;
                var6_5 = "!e\u0005\u00ecMlK|\u00af\u00a1o\u0088\u0085\u00ff\u0002\u00e5\u00d9\u00aef=}\u001fc\u00b4j\u00cax*\u00e5\u0089\u00129";
                var7_6 = "!e\u0005\u00ecMlK|\u00af\u00a1o\u0088\u0085\u00ff\u0002\u00e5\u00d9\u00aef=}\u001fc\u00b4j\u00cax*\u00e5\u0089\u00129".length();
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
                    var6_5 = "^\u00a4\u00daw|\u00f19&\u00d6\u00c2\u0017c\u0085\u008a\u008e\u001e";
                    var7_6 = "^\u00a4\u00daw|\u00f19&\u00d6\u00c2\u0017c\u0085\u008a\u008e\u001e".length();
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
        BlockStateUtil.listOfLong = var8_3;
        BlockStateUtil.listOfInteger = new Integer[6];
        BlockStateUtil.listOfString[3] = "java/lang/Boolean";
        BlockStateUtil.listOfString[20] = "java/lang/Integer";
        BlockStateUtil.listOfString[26] = "java/lang/Void";
        BlockStateUtil.listOfString[32] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_527(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1380(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6AE;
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
            BlockStateUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1381(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockStateUtil.calcInt_1380(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1595(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1382(long l, long l2) {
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
            case 0 -> 34;
            case 1 -> 11;
            case 2 -> 55;
            case 3 -> 59;
            case 4 -> 47;
            case 5 -> 29;
            case 6 -> 43;
            case 7 -> 36;
            case 8 -> 49;
            case 9 -> 48;
            case 10 -> 15;
            case 11 -> 54;
            case 12 -> 13;
            case 13 -> 39;
            case 14 -> 5;
            case 15 -> 58;
            case 16 -> 25;
            case 17 -> 16;
            case 18 -> 35;
            case 19 -> 9;
            case 20 -> 63;
            case 21 -> 46;
            case 22 -> 28;
            case 23 -> 1;
            case 24 -> 31;
            case 25 -> 32;
            case 26 -> 41;
            case 27 -> 42;
            case 28 -> 19;
            case 29 -> 7;
            case 30 -> 12;
            case 31 -> 40;
            case 32 -> 45;
            case 33 -> 3;
            case 34 -> 21;
            case 35 -> 23;
            case 36 -> 20;
            case 37 -> 44;
            case 38 -> 4;
            case 39 -> 24;
            case 40 -> 60;
            case 41 -> 50;
            case 42 -> 51;
            case 43 -> 26;
            case 44 -> 0;
            case 45 -> 6;
            case 46 -> 22;
            case 47 -> 10;
            case 48 -> 17;
            case 49 -> 18;
            case 50 -> 53;
            case 51 -> 30;
            case 52 -> 56;
            case 53 -> 33;
            case 54 -> 27;
            case 55 -> 61;
            case 56 -> 52;
            case 57 -> 8;
            case 58 -> 37;
            case 59 -> 57;
            case 60 -> 62;
            case 61 -> 14;
            case 62 -> 38;
            default -> 2;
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
        BlockStateUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1106() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "pe\u0004\n\f/l\u007f\u0006V\u0016;||MG\u00123zy\u0017\n\u0147";
        objectArray[1] = "+\f\u0011;\u001f\u0007+\f\u0006g\u0013\b1G\u0006y\u0013\u001d66T C";
        objectArray[2] = "\r\n\u0007xaC\u0006\u0005\u00167\r@\b\u0007\u0014x!";
        objectArray[3] = Boolean.TYPE;
        BlockStateUtil.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "\"I\u001d&\u000ba\"I\nz\u0007n8\u0002\nd\u0007{?s[>T>";
        objectArray[5] = "\u001fi)k=w\u001fi>71x\u0005\">)1m\u0002Sovc&";
        objectArray[6] = "H8V.\u001e\u0001V0LaS\u001bL:U=B\u0011L-\u000e\f_\u001aA,R=U\u001aV\u0017A9Y\u0013C;L*}\u0015R";
        objectArray[7] = "\u0002!QinL\t.@&\u000fB\u0002%D|";
        objectArray[8] = "g]u\u0017je{GwKpqkD<ZtymAf\u0017y`a\u0001wO}~|\\<W}d\u007f@`R6U~J|MHqkDwM";
        objectArray[9] = "i\n<B:\u0007i\n+\u001e6\bsA+\u00006\u001dt0zYnX";
        objectArray[10] = "WG\b\u0002Q\u0000WG\u001f^]\u000fM\f\u001f@]\u001aJ}H\u001c\u000b_";
        objectArray[11] = "]oT__\u001b]oC\u0003S\u0014G$C\u001dS\u0001@U\u0011H\u0000A";
        objectArray[12] = "1Q@h\"k-KB48\u007f=H\t%<w;MSh\u024b";
        objectArray[13] = "O4";
        objectArray[14] = "/g1\u001d@03}3AZ$#~xP^,%{\"\u001dS5);7PQ 3f9AAk0t5XW1n\\\u001bZJ,.V:ZW+4w9F\\!\u0013p5G[*.W:\\Q.3@&WS1%E7PY 4";
        objectArray[15] = "\nH}%Q\f\u0014@gj\u0019\f\u000eJ\u007f-\u0010\u0017Nyy!\u001b\u0010\u0003H\u007f!";
        objectArray[16] = "T9";
        objectArray[17] = "S\u000e\u000f]=`S\u000e\u0018\u00011oIE\u0018\u001f1zN4IKc>";
        objectArray[18] = "\u0016A?YX\u0002 d?YO^,k%\u0012O@,~\"c\u001e\u001au=j";
        objectArray[19] = "pn,@+npn;\u001c'aj%;\u0002'tmTnZ\u007f7";
        objectArray[20] = Integer.TYPE;
        BlockStateUtil.listOfString[20] = "java/lang/Integer";
        objectArray[21] = "32";
        objectArray[22] = "xN";
        objectArray[23] = "a\u0002d<9<}\u0018f`#(m\u001b-q' k\u001ew<*9g^bq(,}\u0003l`8gy\u001fq~/gG=jj\"'^\u0011ow?=k\u0014@}%=o\u0019mw9";
        objectArray[24] = "C~j#V7C~}\u007fZ8Y5}aZ-^D,5\u000fo\txrlH-r-+;\n";
        objectArray[25] = "P~G&=YNv]iuYT|E.|B\u0014]X\u0004|BIj\\\"a";
        objectArray[26] = Void.TYPE;
        BlockStateUtil.listOfString[26] = "java/lang/Void";
        objectArray[27] = "9\u0014:;BT9\u0014-gN[#_-yNN$.|-\u001d\u000b";
        objectArray[28] = "gA.B5\u0019gA9\u001e9\u0016}\n9\u00009\u0003z{hTlA";
        objectArray[29] = "t_L9M/hENeW;xF\u0005tS3~C_9^*r\u0003NaZ4o^\u0005`P(wI\u0005RI?uYh\u007fJ4p";
        objectArray[30] = "`S7g}[`S ;qTz\u0018 %qA}ipx ";
        objectArray[31] = "}0qL%\u0017}0f\u0010)\u0018g{f\u000e)\r`\n2V~";
        objectArray[32] = Double.TYPE;
        BlockStateUtil.listOfString[32] = "java/lang/Double";
        objectArray[33] = "*\u0016i1\rp6\fkm\u0017d&\u000f |\u0013l \nz1\u001eu,JIs\u0010g$\b}";
        objectArray[34] = "u#=h]mk+'':lz0*}\u001cj";
        objectArray[35] = "\u0016Z\u0001m\nK\n@\u00031\u0010_\u001aCH \u0014W\u001cF\u0012m\u0019N\u0010\u0006\u00137\u0011R\n\u00061,\nR\u001d}\u0012*\u0014M";
        objectArray[36] = "(H~L\u0001^6@d\u0003cB1]";
        objectArray[37] = "\u0012\u001fV~\u0015&\u0012\u001fA\"\u0019)\bTA<\u0019<\u000f%\u0010hIw";
        objectArray[38] = "UM6/\u000e#UM!s\u0002,O\u0006!m\u00029Hwp2U{";
        objectArray[39] = "v*\u0011\u0007S6v*\u0006[_9la\u0006E_,k\u0010W\u001b\ng";
        objectArray[40] = "\u0017-p\u001dBY\u0017-gANV\rfg_NC\n\u00176\u0006\u001b\u0000";
        objectArray[41] = "\u0001\u0013\\5\u0011Q\u0001\u0013Ki\u001d^\u001bXKw\u001dK\u001c)\u001a(I\u0001";
        objectArray[42] = "M.g`cpP8glsbB$; SjT.&bc`";
        objectArray[43] = "/\"b\u0011[\u001924b\u001dK\u000b (>Q|\u00142(\u000e\nX";
        objectArray[44] = "%NYhI_%NN4EP?\u0005N*EE8t\u001fu\u001c\u0004";
        objectArray[45] = "\u0013>~\u00070\u0016\r6dHV\u0002\n7E\u0007n";
        objectArray[46] = "\f\u0010B\u0014Xs\f\u0010UHT|\u0016[UVTi\u0011*\u0000\t\u0004";
        objectArray[47] = "|_W\"6H|_@~:Gf\u0014@`:Rae\u0015?c";
        objectArray[48] = "\u000b`ZtQ\u0016\u0015h@;2\u0002\u0011%i{\u000b\u0011\u0018";
        objectArray[49] = "M;\u0012\tFOQ!\u0010U\\[A\"[DXSG'\u0001\tUJKg\u0006^GNG$[nwRW'\u001ewFUA,\u0006T[H\u0006\u0019\u0007HW_Q:\u0010B";
        objectArray[50] = "Br)FX$\\z3\t:8Fx:C>0[{\fB\u0002";
        objectArray[51] = "RC\u001c<g\u0007'z\u00024}Hj`\u0018>d\u0014{j\u0018)? |{\u0003/t]";
        objectArray[52] = "0\u001f)dmB,\u0005+8wV<\u0006`)s^:\u0003:d\u014b";
        objectArray[53] = "h\\#CNfcS2\f2\u007flS4@\fo";
        objectArray[54] = "5y\u0005\\ak+q\u001f\u0013,q1{\u0006O={1l]{:j*j\u0016";
        objectArray[55] = "\u0016\u001d*t\u0002a 8*t\u0015=,70?\u0015#,\"7NDw\u007fg\u007f";
        objectArray[56] = "\u0017\u001d\u001ei\u0015w\t\u0015\u0004&]w\u0013\u001f\u001caTlS?\u0007fHw\u0010\u0019\u001a";
        objectArray[57] = "'\fxn\f,;\u0016z2\u00168+\u00151#\u0011+-Pz6\u001b7<PZ6\u001b7<<j3";
        objectArray[58] = "U~6\u000egpKv,A\njRo!\u001d(qPm";
        objectArray[59] = "9X'lx7'P=#07=Z%d9,}\u007f$c56:V?";
        objectArray[60] = "\u0013\u0003\u00029\u001b:\u000f\u0019\u0000e\u0001.\u001f\u001aKt\u0005&\u0019\u001f\u00119\u0436";
        objectArray[61] = "8\"lF!\u001bl>eHA\u000f9'uO-=og%\u0019\u007fj9dsW%\u0011ma(CA";
        objectArray[62] = "].\u0004\u001f\b\u0004[*[Eh\u0001\u00061^1\t\u0003\u001a)w\u0019\u0014\u0003\u0010UJ\u0006YAZhTF\u0010\u0004a";
        objectArray[63] = "!\u0003\u0017\u0019)Zz\u0004R\u007f\u0535b!^B\u0001e\u0018n\u000b\u001d\u0014XXt\u0011\u0010\u0005&\u0003{QU\u007f9^q\f\u0011\u000e']pY,";
        objectArray[64] = "*\u0017\n|\u0013wo\u001c\u000b:J\u001bhQ\u00058\u001darF\u0002CJd(\u0010\by\u0016j)\u001do\"J{~\u0011\u001e<Iz+,";
        objectArray[65] = "a%\u0017_\u0018!c%\rP%xos\u0013FY~i\u001e\u000e\u0013Y\"(fWP\u001dd\u0013";
        objectArray[66] = "\u001dN7\u0001H\u0016FIrg\u03c1.F\u00151[YA\u0012\u00175\u00159B\u0011\u0014u\u000b\tL\u0013\u0014}g";
        objectArray[67] = "<\u001a\u0003@?\u0007:\u001e\\\u001a_\u0002}\u001d|N\u0016\u0010{\f[\\_F\u007fZ\u0001Ge\u001aq[\f c\u0005;]Z\u001a?\u000b:P=\u001c A<\u0006\u0007@.@1a";
        objectArray[68] = "YQW4\u001coN\u000eB ~0MCF=\u0012\u0002\u0019\u0007\u001cb@U\u001c@\u001df\u0019o@N\u001ck~8\u001fYY>\u0005l\u001a\u0002MZ";
        objectArray[69] = "k9p\u0003]@m=/Y=E*>N_B\u0006k%t\u0003L\u0007fBr\u001c\u0006\u00010x.\u0012\u0007\fW~1X\u0001Zm\"?Y\f=";
        objectArray[70] = "iFN8U\u001f&\u0013\u0011-h\u000b8\u0014D*?T`I\u0019F\u0005Z?\u0006D=Q_d\u0012";
        objectArray[71] = "\u0005.JH?%W6OR\u00010U+}Yj<U+%\u000egg\u0000m\u001c\u000fabQW";
        objectArray[72] = "X\u001el+@\u0007\u0017K3>}\u0013\tLf9*LQ\u0011:U\u0010B\u000e^f.DGUJ";
        objectArray[73] = "\u001cW,T\u0014\u0015HU(\u001at\u001f\u001a\u0012q\u000f\u0018-NT+XDz\u001aQw\u0017\u0010\u0001NT,\u0003tF\bU-\u000fN\u001a\u0006T h";
        objectArray[74] = "\\~`u.@\u0007y%\u0013\u01dbx\u001e~fio\u0017\u001e|!)";
        objectArray[75] = "\u0019bQyrB\u0019a_1\u0003J\u001caGmT\u001dC<\u001c\u0001s\u001b\u000fcB|=HLb";
        objectArray[76] = "\u0000I90m ES=o\u001f ^W6=v,gY6-rJ\u0003U\"le4XZb)\u001f";
        objectArray[77] = "2aomvG/<%a\u0019\u001659/Q Db\\;\u007f`\u00132-oci\u001dR";
        objectArray[78] = ">G\u001e\tz!|A\u001f\n\u0010%:H\u0005\u001el#<%\u0018Kl\u007f}]A\b(9F";
        objectArray[79] = "7TLJCs-VQ\u001c|g'VM@\u0010Us\u0012\u0017\u0019D\u0002'\u0015KX\u0018ys\u0010\u0010L|";
        objectArray[80] = "0IFhjWtH\u0018\u007flk\u054ft\u0018?7Tl\u0018]46\u00125";
        objectArray[81] = "\u0005Z:4/+E\u001a\"pW.\u001e\r !\u0000yG^ytW9\u0011\u0011*/m.N\u0004>";
        objectArray[82] = "v\u0002I8\u0003\u0016a]\\,aMs\u0001B?\u001dKul_j\u001d\u00174\u0014\u0006)YQ\u000f";
        objectArray[83] = "Q\u001d%7cVMI/j\\\u000e^Y#h0<\b\u0015y>fk\t@33&\u0015ROsv\\";
        objectArray[84] = "\u0019I+-pBMU\"#\u0010V\u0018L2$|dL\rhz*3\u001bQ6syI\u0014O82\u0010";
        objectArray[85] = "\u0018k\u000ekx>Li\n%\u00184\u001e.S0t\u0006Jh\tg'Q\b>Im!8\u000fjY*\u0018*\u0012k\n>})\u001a6\fWym\u0013?\u000e&gn\u0012j3";
        objectArray[86] = "CG>\u001en\u0011T\u0018+\n\fNWU/\u0017`|\u0003\u0011uH0+W\u0016)\u000fhP\u0003\u0013r\u001b\f";
        objectArray[87] = "wFKtKk2\\O+9\u007f'[]y~oN\u0005Ed\u0005{0^J$@\u0001wFKtKk2\\O+9";
        objectArray[88] = "j:}!F\u001d1=8G\u04a5%3!8!\u000fYb)}77Keb*'Q\u001a\"a$G";
        objectArray[89] = "3\u001bxa\u0010ph\u001c=\u0007\u0112HaA%?^u}\u0015/ba!z\u0007%?\u001dprB3\u0007\u00011zCsw\u000b18ACf](nD2x^);y";
        objectArray[90] = "\u0014\u0007Z\\\rv\u000e\u0005G\n2b\u0004\u0005[V^PPA\u0001\u000f\u000e\u0007\u0004F]NV|PC\u0006Z2";
        objectArray[91] = "Kv/\u001dK\u007fW=d\u0013pt_0>\u001b\u001cF\u000bvdFK\u0011\b).@\noS&n\u0005p";
        objectArray[92] = "LuC:\u0016\u0002Jq\u001c`v\u001e\u000bC\u0018\"\n\u000ep4\u0018*J\u0005\u000eo\u0017j\u000f\u007f";
        objectArray[93] = "^f??weVr6o\u001dlUd6cfo/3b`c)U|7?v\u0014\u0015f-2gjNimw\u001du\u0013c03lk\u0010be\u000e";
        objectArray[94] = "Db\u0005,\u001d=C6\u0015k$1Rr\u001fqH\u0003\u00066O/\u001aTR1\u0019i@/\u00064B}$";
        objectArray[95] = "'c5CW#|dp%\u007f\u001b-d~\u0019\\evk>\\&";
        objectArray[96] = "\u001e\u0002V\u0006zI\u0002I\u001d\bAB\nDG\u0000-p^\u0002\u001f_}'W\u0007I\u0019|]\u0018R\u0016\fA";
        objectArray[97] = "so}\u001aqmv=!\u0018\u001f3!*|\u0016s\u0001uf\"@%V|ir\u000f\",3<-\u001a\u001f";
        objectArray[98] = "V\u0012\u000b\u0006a\u001d\u0018AH\u0007\u0000\u0005KQ\u0019\u000el7\u0016\u0011HV\u0000\r\u0019K\u0006\r{Y\u001c\u0010\u0012im_@R\u001d\u00129Z\u001bFy\u0010:\u0011G\u0016\u0017\fqZI-";
        objectArray[99] = "X$~%(B\u0010%73/.\u0000fC>(Ca'j)rT\u001f|ei7.";
        objectArray[100] = "~\u000eq/R92\u0018a565\u007f\u000br?L_\u007fZ\u007f9O2\u007f\n\".6";
        objectArray[101] = "\u000fOKlj9^G\u000ezR9\u000bMI\nn:]\nR024\\\u00075075ZLKk8u\u001f6";
        objectArray[102] = "\u000e|'1H&Jp<?s2\r1W=\fqL*ma\u0002pAMk~Hv\u0017w7pI{pq(:O-J-&;BJ";
        objectArray[103] = "q\u001d@lZTo]\t)a\u0006l\u0018/=\u0005\u0014ldM+ZUf^\u0011%[X\u0001";
        objectArray[104] = "&P}\tC[rLt\u0007#O'Ud\u0000O}s\u0014>^\u001e*'\u0016b\u0018GQs\u00139\f#";
        objectArray[105] = "L\u000f\"7d\u007fL\f,\u007f\u0015wI\f4#B \u0017[lOq~E\u0000-.jb\u0013\b";
        objectArray[106] = "\f7=Ma\u0006X?#\f\u000e\u000e\u000ez\u0013\u0014r\bcfbEe\u000eY{?\u000fia";
        objectArray[107] = "-#-ZP\u007ft`i\u001cka'o-aWxq#6[\u000bvp.Q";
        objectArray[108] = "cMc\u007fEe\u007f\u0006(q~nw\u000bry\u0012\\#M*&@\u000b#MslE5!\u0012\"q\u0018\u000b";
        objectArray[109] = "\u0017#ok\u0019\u0012L$*\r\u0087*\u001b:jm\bW\u001d>57";
        objectArray[110] = "J\u001auvAG\u0004I6w _WYg~Lm\u0000\u0014<$ E\u0003F;aQK@Ak\u0019";
        objectArray[111] = "\u007fvt(Eebbr2+;usJ-M\u0005\u0018b0*T0c65q@T";
        objectArray[112] = "Aj\u001d FnKj_\"vwJx\tb\n\u001e\u001dl_&\u0011$Ab^+v\"^(X}L~P)U\u001a\u0017\"A~Yk\t!@+d";
        objectArray[113] = "l^e\r!0#\u000b:\u0018\u001c/1\u001dk\u0014p\u001dlZ1M\u001c'c\u0007t\u0017gsf\\`s";
        objectArray[114] = "^j.,\u001cQ@*gi'\u0003Co\\yVl\u0012l$(@VNb%%'";
        objectArray[115] = "b7$W]_\u007fjn[2\u000eeodk\u000b\\3\nw\u0005\u000fYbe#\u0007\u000b\u0017\u0002";
        objectArray[116] = "[\rifI{\u0013\u0000dfp\u0211kVavA \u000f\u0016b`\u0011\u0010";
        objectArray[117] = "\u0011fis9\u0016H%-5\u0002\u000e\u001f!S%r\u0012v`p8>\u0014\b;\u007fx{n";
        objectArray[118] = "\u0013bWnR;\u001etHg=(Oc}2V;Cx@\u0007Z<\" \u001f>V)\u0019%MbTG";
        objectArray[119] = " (p\u001dG\u0010~,;\u001fz\u0015.k\u000b\u0003\u0007\u001c O'\u0018zJ|y>^\u0000\u0005)&+c";
        objectArray[120] = "v\u001a^\u0011Ai,LN\u0013\u0004T&KH\u001d\u0000(O\u001c\\KD3u@RJIT.\u001cC\u001dE%0\u001fBHx";
        objectArray[121] = ")5.V\u0004Nr2k0\u001cv ;sWN\u0004yooYuOu1r\u000b\u0007\u0016!-|0";
        objectArray[122] = "PK&WIN\u000bLc1\u0113v\tPcW\u0000\nXX&A8\u001dY\u0014!QWI[\u0010o1VIZE}W\u0007\u000eYK\u001d";
        objectArray[123] = "\u0010bm\tf\u0002\u001e!jY\u001e\u0016\u0002'nRr$Ub1\u000e&s\u0002dhJz\bVa3^\u001e\u001eP=qQeJUfe5gI\u001e:5[{\u0002U4\u000e";
        objectArray[124] = "6\ncn3(0\u000e<4S/g\u0014:p>U6\u000ef24oj\u0000g?SiuJaii5{Kl\u000e";
        objectArray[125] = "{b=\u000b!\u0003sv4[K\u0013qN4F*\fg\u0007e_;Npy>P{\u000b\n";
        objectArray[126] = "nz\f9\u0005yh~Sceo6l[#eena_d\u0014{m`\nY";
        objectArray[127] = "gyf?- ey|0\u0010qy.\u0018so#)%\"/a\"$B\"*`$o<y% a\u0015";
        objectArray[128] = "=7\u0018\b|!}s\u0012\u0001\u0015yj6\b\u0014yK>sSK$\u001c;v\u0005\u000e\u007f`bzYI\u0015";
        objectArray[129] = "$\u001e4%pm\"\u001ak\u007f\u0010{\u007f\u0003v,qvc&g4\u0010,g^6\"*pi_;E*uhYp;qz(\u001c\n";
        objectArray[130] = "EE\u0019#k5^YO+\u00161L^\u0014%z\u0003\u001b\u0019O{&TDE\u00043f4_\u0019\u0012:\u0016";
        objectArray[131] = "\u0007P\u0017\u0017\u000e#FX\u000eR]G\u0138hITZ8\u000e\u0006\u0013\u0001\u001b{FhIT\u0011;X\u0004\u0001UX-_h";
        objectArray[132] = "2p\nQg\u0000/d\fK\t^8u:UtW6rqMkP+c\u0014\u000fmQ(\t";
        objectArray[133] = "\u0011b'!-\u001f\u000b`:w\u0012\u000b\u0001`&+~9U$|r)n\u0001# 3v\u0015U&{'\u0012";
        objectArray[134] = "\u001b\f\u0006p|\u001e@\u000bC\u0016\u0455&YUCf0\u001e[UYi";
        objectArray[135] = "(^$Z6r4\n.\u0007\t*'\u001a\"\u0005e\u0018s\\x\\4O(\u0002)\u0003o)8\u001f,\u0010\t";
        objectArray[136] = "_,#\u007f\u0015o\u0005t+h\u0011\u0010\rw-h\u001fj\u0007v'\u0010O-\rb!t\u0014w\u0016j6\u0010O,\r\u007f+o\u0015t\u0005h/\u0010";
        objectArray[137] = "(\u0019*\u007f\u0015:r\u0007gyg=%y?w\u0015 ?\u001f?t\u001bh";
        objectArray[138] = "\u0002WHl|eM\u0002\u0017yAz_\u0014Fu-H\u0002S\u001c\"Ar\r\u000eYv:&\bUM\u0012";
        objectArray[139] = "60\u001c8i$!o\t,\u000b{\"\"\r1gIvfWn3\u001e\"a\u000b)oevdP=\u000b\"0eQ11~>d\\V";
        Object[] objectArray2 = objectArray;
        objectArray[140] = "JY;\u0004@AQEm\f=ECB6\u0002Qw\u0013\u0000jT=EIN'\u0015]^\u0015X.eXG^O&\u0005C\u001bHFV\u0000ZP_N6\u001b\u0006FV>3\u0002MQ^^(^[X.";
    }

    private static Class calcClass_990(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockStateUtil.calcInt_1382(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockStateUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2970(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2971(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2972(long l, long l2) {
        int n = BlockStateUtil.calcInt_1382(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockStateUtil.calcClass_990(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockStateUtil.calcClass_990(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockStateUtil.calcField_2970(clazz3, string2, clazz2)) != null) {
                    BlockStateUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockStateUtil.calcField_2971(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockStateUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockStateUtil.calcClass_990(496760598718641L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2970(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2971(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2972(long l, long l2) {
        int n = BlockStateUtil.calcInt_1382(l, l2);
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
                clazz3 = BlockStateUtil.calcClass_990(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockStateUtil.calcClass_990(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockStateUtil.calcMethod_2970(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockStateUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockStateUtil.calcClass_990(496760598718641L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockStateUtil.calcMethod_2971(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockStateUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockStateUtil.calcClass_990(496760598718641L, 0L);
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

    private static MethodHandle calcMethodHandle_990(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == 'k' || c == '\u00e9' || c == 'u') {
                field = BlockStateUtil.calcField_2972(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockStateUtil.calcMethod_2972(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1397(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockStateUtil.calcMethodHandle_990(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1596(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockStateUtil.class, "calcInt_1381", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockStateUtil.class, "calcObject_1397", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

