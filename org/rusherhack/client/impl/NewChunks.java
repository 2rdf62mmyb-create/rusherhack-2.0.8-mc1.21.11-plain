/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.awt.Color;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.HashMapPalette;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.LinearPalette;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.SingleValuePalette;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockStateUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.world.IMixinPalettedContainer;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.Mode12;
import org.rusherhack.client.impl.Mode212;
import org.rusherhack.client.impl.ModuleCommandUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil12;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.local.LocalAccess;

public final class NewChunks
extends ToggleableModule {
    private static final File CONST_3263;
    private final BooleanSetting booleanSetting;
    private final ColorSetting colorSetting;
    private final HashSet<ChunkPos> hashSet;
    private boolean boolValue;
    private final EnumSetting<Mode12> enumSetting;
    private static final File CONST_3269;
    private final HashSet<ChunkPos> hashSet_1;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final ColorSetting colorSetting_1;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting;
    private final NullSetting nullSetting_1;
    private final IntSet intSet;
    private final EnumSetting<Mode212> enumSetting_1;
    public static NewChunks newChunks;
    private final HashMap<ResourceKey<Level>, HashSet<ChunkPos>> hashMap;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final ColorSetting colorSetting_2;
    private final BooleanSetting booleanSetting_8;
    private final NumberSetting<Float> numberSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x365ECFF9FDE8L;
        NewChunks newChunks = object2;
        Object object2 = object;
        Object object3 = object = newChunks;
        ((NewChunks)object3).hashMap.clear();
        Object object4 = object3;
        ((NewChunks)object4).hashSet.clear();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        NewChunks.longValue = VectorUtil.calcUtil3_2(4260540692452417024L, -1693781785284605522L, MethodHandles.lookup().lookupClass()).calcLong_10(235362057886716L);
                        var20 = NewChunks.longValue ^ 129649231855191L;
                        NewChunks.listOfObject = new Object[268];
                        NewChunks.listOfString_2 = new String[268];
                        NewChunks.doVoid_889();
                        NewChunks.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[31];
                        var16_4 = 0;
                        var15_5 = "\u00c2\u0095\u00e0\u000e\u00a5B\u00d6$8\u0082{\u00a9\u00d7\u00a1i`q\u0095\u00bf\u00dea=\u0080.\u00f7\u00fa\u00cf\u00f3\r\u00e8]A \u00f0'\u0099\u00ba\u000f\u008e\u00f5\u00d7\u00d7\u00f86\u00a0\u00e1\u00b5\u00e9\u0010\u009c\u0098\b#y\u0099\u00bf\u00db;\u00cc;f\u00ccW\u0004\u00ee \u0096\u0089^H\u0094\u0016t\u00e8\u00b4\u00da=\u0080*m\u00bcH\\-\u00d3,\u00f5\u00860 \u00bc\u00863?\u00b4\u0016~I\u0018\u00d3\u00b0\u00cc\u00be\u009fs)\u008b8\u00b2Z\u00c8\u00da/\u0095JO\u00feJ\u00b9R\u0080v\u0081\u0010\u0089\u009d;\f\u00ab\u00a8L\u00ad\u0014^\u00cd\u001f\u00a17\u00be\u001e\u0010T3\u00fe\u0084\u00db\u00f0\"7 P\fLv\u00f3\u00c6\u009b \u008aW\u00b1\t\u00b5\u00d8n\u0087\u0003\u009f1\u00ee.~jb{!#\u00b1\u0000D\u009c\u00c8qz\u00ef\u0003\u00fc@\fQ\u0010\u008bx\u00f1\u00cd\u0087\u0013V\u00aa\u0088\f\u00dd)z\u0013\u000e]\u0010I\u00be\u00f9\u00d1\u00df/\u0095\u0011 M|a\u00c6=\u00b2\u00b2\u0010\\\u00ba\u00d9\u0014\u00c0\u00cb\u00a2\b\u009a; \u00dbA\u009f\u00b9l(\u008c \u001b\u0014\u0093\u0080w\u0012\u00a3\u00cdI\u00ff\u0000\u00f5\u00dd\u00df\u00cft\u0007\u000f\u00e1\u0002\u0095\u0004&\u00d9=\u0016\u00dc\u00f4_\u0093\u00c9H;\t\u001a5\u008f\u00a2\u0010\u009a\u00c9\u00bfu\u008a\u00d7e\u00fd\u00f7)\u00d8\u00f0\u00f6v\u0083Q\u0010\u0088y\u0097\u001e\u008d\t\u00f7\u0010\u007f*H\u00a04\u00bc8\u0018 \u00891\u0090qx!\u000fa\u00e6*\u00d8h\u00f0!\u0002\u00fe\u00e7\u00e1\u00c5u\u0091\u00a4\u00a0\u00b4\u00a3\u0084\u001b\u00d7\u009c\u00935x\u0010\u00f2\u00a0\u0096k{o\u0017\"\u001e+\u00beG\u0092\f\u00de\u00cc\u0010O\u00ed=:\u001aM\u0091Z[G\u0093\u00a5\u00d7 ,n\u0018\u0011\u00a8\u00f7p7[X\u00bdF\u00a6/\u00a5\u00c1\u00a4T\u0093\u000b\u00d1\u00d1\n\u0000FBl\u0010\u0015\u00f2\u0002K\u0092^t\b<\u001c\u00e0y\u0010\u0081\u00fe\u00ad@\u0001E\u00ecp\u0001\u00b20\u009b1\u00db\u001a\u00dc(\u00c00Z\u00adtX=\u00e1k\u00a1\u0091f\u0090\u00c7\u00e2#\u00845V\u00c0\u00b8\u0097%\u00e8\u00c5\u00114\u00c9\u00fb)\u00a8ly?\u00c7H\u00b26\u00e2\u001be\u0081\u00e8\u00b1E\u00e1\u008d\u000f\u00c48\u00e0\u0010\u00f8\u0016V\u008es\u001fk\u00c4@\u0083\u0006\u0011\u0016\u001d\u009fH\u0010\u00d7(bv\u00f3\u0096\u00c0\u00f6\u00c4`\u00a7\u00d5\u00d7\u00f8i\u00cc F\u007f\u00f2\u00c3\u0090*\u00a7\u00d5\u0005\u00d1\u00a2LYGx\u00d9q*~[\u00f5T^\u00bab@{\u00c3\u00b8(\u00ca\u0001\u0010\u00d4W\u00adB\u00c3\u00a71u\u00ab\u008e\u001e\u001c\u001e\u0003y\u00ea\u0010\u00b91\u00cfy\u00b3\u00ec\u0096\u00be\u009e\u00d5\u000e\u00b8\u00f7'\u0081\u00e9\u0010\u00ad\u00b7\u0085\u0087\u00e8\u00caNI\u007f\u00b3\u0096\u00e2\u000e\u0096\u00d3\u0010(s\u001a\u0087\u00a8\u00d1\u0000G\u00814\u0017\u0080\u00a6\u008byDe4R\u0019\u008d\u00d4\u00bc\u00a3\u0002/>w\u00f2|\u008dJ\u00e6\u0006\u009b\u00ca\u00f9\u0099\u007f\u00c5\u009f\u0010\u00d9\u00edAe\u00c9\u00ab\u0096\u008cf\u00e3%\u0010\u00ec\u00d7}\u00e8(\u0087\u00bc\u0000\u009d+\u00bd\u00be\u0094\u00e7\u00ec(+Q4\u00dd}\u00b5\u000eI+s4 \u00a6\u008b\u00db\u00f2\\\u0017\u0014D\\V\b\u0086_\u00bf\u00e7{\u0085\u0018\u0005k\u00b8y\u00f6Iu6\u0000Y\u00f619F\u000b\u00b6\u0004\u0014\u00ad\u00eb\u00f9\u00a3\u00b8\u00c1";
                        var17_6 = "\u00c2\u0095\u00e0\u000e\u00a5B\u00d6$8\u0082{\u00a9\u00d7\u00a1i`q\u0095\u00bf\u00dea=\u0080.\u00f7\u00fa\u00cf\u00f3\r\u00e8]A \u00f0'\u0099\u00ba\u000f\u008e\u00f5\u00d7\u00d7\u00f86\u00a0\u00e1\u00b5\u00e9\u0010\u009c\u0098\b#y\u0099\u00bf\u00db;\u00cc;f\u00ccW\u0004\u00ee \u0096\u0089^H\u0094\u0016t\u00e8\u00b4\u00da=\u0080*m\u00bcH\\-\u00d3,\u00f5\u00860 \u00bc\u00863?\u00b4\u0016~I\u0018\u00d3\u00b0\u00cc\u00be\u009fs)\u008b8\u00b2Z\u00c8\u00da/\u0095JO\u00feJ\u00b9R\u0080v\u0081\u0010\u0089\u009d;\f\u00ab\u00a8L\u00ad\u0014^\u00cd\u001f\u00a17\u00be\u001e\u0010T3\u00fe\u0084\u00db\u00f0\"7 P\fLv\u00f3\u00c6\u009b \u008aW\u00b1\t\u00b5\u00d8n\u0087\u0003\u009f1\u00ee.~jb{!#\u00b1\u0000D\u009c\u00c8qz\u00ef\u0003\u00fc@\fQ\u0010\u008bx\u00f1\u00cd\u0087\u0013V\u00aa\u0088\f\u00dd)z\u0013\u000e]\u0010I\u00be\u00f9\u00d1\u00df/\u0095\u0011 M|a\u00c6=\u00b2\u00b2\u0010\\\u00ba\u00d9\u0014\u00c0\u00cb\u00a2\b\u009a; \u00dbA\u009f\u00b9l(\u008c \u001b\u0014\u0093\u0080w\u0012\u00a3\u00cdI\u00ff\u0000\u00f5\u00dd\u00df\u00cft\u0007\u000f\u00e1\u0002\u0095\u0004&\u00d9=\u0016\u00dc\u00f4_\u0093\u00c9H;\t\u001a5\u008f\u00a2\u0010\u009a\u00c9\u00bfu\u008a\u00d7e\u00fd\u00f7)\u00d8\u00f0\u00f6v\u0083Q\u0010\u0088y\u0097\u001e\u008d\t\u00f7\u0010\u007f*H\u00a04\u00bc8\u0018 \u00891\u0090qx!\u000fa\u00e6*\u00d8h\u00f0!\u0002\u00fe\u00e7\u00e1\u00c5u\u0091\u00a4\u00a0\u00b4\u00a3\u0084\u001b\u00d7\u009c\u00935x\u0010\u00f2\u00a0\u0096k{o\u0017\"\u001e+\u00beG\u0092\f\u00de\u00cc\u0010O\u00ed=:\u001aM\u0091Z[G\u0093\u00a5\u00d7 ,n\u0018\u0011\u00a8\u00f7p7[X\u00bdF\u00a6/\u00a5\u00c1\u00a4T\u0093\u000b\u00d1\u00d1\n\u0000FBl\u0010\u0015\u00f2\u0002K\u0092^t\b<\u001c\u00e0y\u0010\u0081\u00fe\u00ad@\u0001E\u00ecp\u0001\u00b20\u009b1\u00db\u001a\u00dc(\u00c00Z\u00adtX=\u00e1k\u00a1\u0091f\u0090\u00c7\u00e2#\u00845V\u00c0\u00b8\u0097%\u00e8\u00c5\u00114\u00c9\u00fb)\u00a8ly?\u00c7H\u00b26\u00e2\u001be\u0081\u00e8\u00b1E\u00e1\u008d\u000f\u00c48\u00e0\u0010\u00f8\u0016V\u008es\u001fk\u00c4@\u0083\u0006\u0011\u0016\u001d\u009fH\u0010\u00d7(bv\u00f3\u0096\u00c0\u00f6\u00c4`\u00a7\u00d5\u00d7\u00f8i\u00cc F\u007f\u00f2\u00c3\u0090*\u00a7\u00d5\u0005\u00d1\u00a2LYGx\u00d9q*~[\u00f5T^\u00bab@{\u00c3\u00b8(\u00ca\u0001\u0010\u00d4W\u00adB\u00c3\u00a71u\u00ab\u008e\u001e\u001c\u001e\u0003y\u00ea\u0010\u00b91\u00cfy\u00b3\u00ec\u0096\u00be\u009e\u00d5\u000e\u00b8\u00f7'\u0081\u00e9\u0010\u00ad\u00b7\u0085\u0087\u00e8\u00caNI\u007f\u00b3\u0096\u00e2\u000e\u0096\u00d3\u0010(s\u001a\u0087\u00a8\u00d1\u0000G\u00814\u0017\u0080\u00a6\u008byDe4R\u0019\u008d\u00d4\u00bc\u00a3\u0002/>w\u00f2|\u008dJ\u00e6\u0006\u009b\u00ca\u00f9\u0099\u007f\u00c5\u009f\u0010\u00d9\u00edAe\u00c9\u00ab\u0096\u008cf\u00e3%\u0010\u00ec\u00d7}\u00e8(\u0087\u00bc\u0000\u009d+\u00bd\u00be\u0094\u00e7\u00ec(+Q4\u00dd}\u00b5\u000eI+s4 \u00a6\u008b\u00db\u00f2\\\u0017\u0014D\\V\b\u0086_\u00bf\u00e7{\u0085\u0018\u0005k\u00b8y\u00f6Iu6\u0000Y\u00f619F\u000b\u00b6\u0004\u0014\u00ad\u00eb\u00f9\u00a3\u00b8\u00c1".length();
                        var14_7 = 48;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = NewChunks.calcString_877(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "<\u008bt7:\b\u00c8\u00f4\u00b5@\t\u0019\u00e1\u0003\u00a6\u00a2\u0010K\u00d7\u0002Ym1@\u0004\u00e4\u00c8\u00a7:\u00b5\u00d9\u0000h";
                            var17_6 = "<\u008bt7:\b\u00c8\u00f4\u00b5@\t\u0019\u00e1\u0003\u00a6\u00a2\u0010K\u00d7\u0002Ym1@\u0004\u00e4\u00c8\u00a7:\u00b5\u00d9\u0000h".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = NewChunks.calcString_877(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                NewChunks.listOfString = var18_3;
                NewChunks.listOfString_1 = new String[31];
                NewChunks.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "?:\u009de\u00fad\u001diT\"\u00eb8z\u00b0'\u001aV\u00a6\u00c4\u00a8A\u00b6(\u00aewP\r\u00b2\u00d0~\u0005R-%\u00ef\u00a72;a\u00da";
                var5_15 = "?:\u009de\u00fad\u001diT\"\u00eb8z\u00b0'\u001aV\u00a6\u00c4\u00a8A\u00b6(\u00aewP\r\u00b2\u00d0~\u0005R-%\u00ef\u00a72;a\u00da".length();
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
                    var4_14 = "\u00cb\u0093\u00ec\u00d2x\u00b6ZN\u00fbnR\u0082\u00fa3A\u00ac";
                    var5_15 = "\u00cb\u0093\u00ec\u00d2x\u00b6ZN\u00fbnR\u0082\u00fa3A\u00ac".length();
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
        NewChunks.listOfLong = var6_12;
        NewChunks.listOfInteger = new Integer[7];
        8640910928979276883L ^ var20;
        NewChunks.CONST_3269 = new File(RusherHackAPI.getConfigPath().toFile(), "newchunks");
        7009891863124224263L ^ var20;
        NewChunks.CONST_3263 = new File(NewChunks.CONST_3269, "logs");
        NewChunks.listOfString[6] = "{\u00cb\u00e1\u00e1\u00a0\u00cbIU}\\b\u00e9\u00eb\u0099XP";
        NewChunks.listOfString[7] = "e\u009d}\u0081\u00ddWmg";
        NewChunks.listOfString[8] = "3\u00ab-(A\u008c\u00a1_";
        NewChunks.listOfString[12] = "1:\u00c3\u00b2\u00c4WiL";
        NewChunks.listOfString[14] = "\t\u00a9\u00c0U\u00e7\u00dcI>";
        NewChunks.listOfString[15] = "\u00c4+[c9}_\u00ad";
        NewChunks.listOfString[20] = "\u00e2\u00d8\u00b1Q\u008e\u00e52\u00ee";
        NewChunks.listOfString[24] = ">0\u00f4\u00ea\u00eaa\u00fci";
        NewChunks.listOfString[27] = "\u00810C\u00b5R}\u00da\u00d8\u0084\u00b5\u00e5\u0092\rF\u00e5\u00dd\u00a4\u00e5\r\u00c2N\u00c0\u00e3e";
        NewChunks.listOfString[30] = "\u00df\u00cd\u00e1\u0085\u0095B\u00c1J";
        NewChunks.listOfString_2[15] = "java/lang/Void";
        NewChunks.listOfString_2[18] = "java/lang/Boolean";
        NewChunks.listOfString_2[22] = "java/lang/Integer";
        NewChunks.listOfString_2[68] = "java/lang/Float";
        NewChunks.listOfString_2[103] = "java/lang/Double";
    }

    public ModuleCommand getModuleCommand() {
        NewChunks newChunks = this;
        return new ModuleCommandUtil3(newChunks, newChunks);
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x701CD557C165L;
        String[] stringArray = FastBreak.getStringArray_12();
        if (stringArray != null) {
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.player == null) {
                NewChunks newChunks = this;
                newChunks.hashMap.clear();
            }
            NewChunks newChunks = this;
            newChunks.hashSet.clear();
            NewChunks newChunks2 = newChunks;
            newChunks2.hashSet_1.clear();
        }
    }

    private static /* synthetic */ void lambda$onChunkLoad$4(AtomicBoolean atomicBoolean, Vec3i class_23822, BlockState object) {
        long l = longValue ^ 0x8008B9CC311L;
        AtomicBoolean atomicBoolean2 = atomicBoolean;
        atomicBoolean = object;
        object = atomicBoolean2;
        ((AtomicBoolean)object).set((3 & 5) != 0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void setclass_1923(ChunkPos var1_2) {
        block10: {
            block9: {
                var2_3 = NewChunks.longValue ^ 126592657117347L;
                v0 = this;
                this = var1_2;
                var1_2 = v0;
                v1 = FastBreak.getStringArray_12();
                var6_4 = var1_2;
                var9_5 = Globals.Minecraft;
                var12_6 = var9_5.level;
                ((NewChunks)var6_4).hashMap.putIfAbsent((ResourceKey<Level>)((Level)var12_6).method_27983(), new HashSet<E>());
                var15_7 = var6_4;
                var18_8 = Globals.Minecraft;
                var21_9 = var18_8.level;
                ((NewChunks)var15_7).hashMap.get(((Level)var21_9).method_27983()).add((ChunkPos)this);
                var4_10 = v1;
                var24_11 = var1_2;
                v2 = ((Boolean)((NewChunks)var24_11).booleanSetting_3.getValue()).booleanValue();
                if (var4_10 == null) break block9;
                if (v2 == 0) break block10;
                var27_12 = var1_2;
                v2 = ((Boolean)((NewChunks)var27_12).booleanSetting_8.getValue()).booleanValue();
            }
            if (var4_10 != null) {
                if (v2 != 0) {
                    var31_13 = 3 & 5;
                    var30_14 = var1_2;
                    ((NewChunks)var30_14).boolValue = var31_13;
                }
                var34_15 = var1_2;
                v2 = ((Boolean)((NewChunks)var34_15).booleanSetting_6.getValue()).booleanValue();
            }
            if (var4_10 == null) ** GOTO lbl48
            if (v2 != 0) {
                var40_17 = var37_16 = this;
                5529204175618898572L ^ var2_3;
                v3 = ((ChunkPos)var37_16).x + ", " + ((ChunkPos)var40_17).z;
            } else {
                var43_18 = this;
                6860937777001637035L ^ var2_3;
                v2 = ((ChunkPos)var43_18).x * 16;
lbl48:
                // 2 sources

                var46_19 = this;
                7399157953505810054L ^ var2_3;
                8295538885055364693L ^ var2_3;
                v3 = v2 + ", " + ((ChunkPos)var46_19).z * 16;
            }
            var5_20 = v3;
            5060222127964564992L ^ var2_3;
            this = "New chunk found at " + (String)var5_20;
            var49_21 = var1_2;
            v4 = (Boolean)((NewChunks)var49_21).booleanSetting_5.getValue();
            if (var4_10 != null) {
                if (v4) {
                    ChatUtils.print((String)this);
                }
                var52_22 = var1_2;
                v4 = (Boolean)((NewChunks)var52_22).booleanSetting_2.getValue();
            }
            if (v4) {
                5846766752159246883L ^ var2_3;
                var5_20 = new File(NewChunks.CONST_3263, LinkedListUtil.CONST_2329.getServerIP() + ".txt");
                1551742632936537886L ^ var2_3;
                v5 = new Object[3];
                v5[3 & 4] = LinkedListUtil.CONST_2329.getServerIP();
                v5[3 & 5] = IOUtils.LOG_DATE_FORMAT.format(Date.from(Instant.now()));
                v5[2] = this;
                this = String.format("[%s][%s] %s", v5);
                try {
                    IOUtils.writeStringToFile((File)var5_20, (String)this, 3 >> 1, 5 >> 3);
                    return;
                }
                catch (Throwable var0_1) {
                    3086205944053563208L ^ var2_3;
                    v6 = new Object[5 >> 2];
                    v6[3 & 4] = var0_1;
                    var1_2.getLogger().error("Failed to write to log file", v6);
                }
            }
        }
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object2) {
        block12: {
            int n;
            NewChunks newChunks;
            String[] stringArray;
            block13: {
                block14: {
                    long l = longValue ^ 0x7EA7D5C4E203L;
                    stringArray = FastBreak.getStringArray_12();
                    NewChunks newChunks2 = newChunks = newChunks7;
                    n = newChunks2.boolValue;
                    if (stringArray == null) break block13;
                    if (n == 0) break block14;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    long cfr_ignored_0 = 0xAF181BA2B1C955FL ^ l;
                    n = ((Entity)class_7462).tickCount % 20;
                    if (stringArray == null) break block13;
                    if (n == 0) {
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        float f = 1.0f;
                        float f2 = 1.0f;
                        SoundEvent class_34142 = SoundEvents.EXPERIENCE_ORB_PICKUP;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        ChatTypeDecoration.method_5783(class_34142, f2, f);
                        int n2 = 3 >> 2;
                        NewChunks newChunks3 = newChunks;
                        newChunks3.boolValue = n2;
                    }
                }
                NewChunks newChunks4 = newChunks;
                Minecraft SaveAllCommand = Globals.Minecraft;
                ClientLevel NarrationElementOutput = SaveAllCommand.level;
                newChunks4.hashMap.putIfAbsent((ResourceKey<Level>)((Level)NarrationElementOutput).method_27983(), new HashSet());
                NewChunks newChunks5 = newChunks;
                newChunks5.hashSet.clear();
                NewChunks newChunks6 = newChunks4;
                n = ((Boolean)newChunks6.booleanSetting.getValue()).booleanValue() ? 1 : 0;
            }
            if (n != 0) {
                object2 = WorldUtils.getChunks().iterator();
                while (object2.hasNext()) {
                    LevelChunk class_28182;
                    LevelChunk class_28183 = class_28182 = (LevelChunk)object2.next();
                    NewChunks newChunks7 = ((ChunkAccess)class_28183).method_12004();
                    NewChunks newChunks8 = newChunks;
                    Minecraft class_3105 = Globals.Minecraft;
                    ClientLevel NarrationSupplier = class_3105.level;
                    boolean bl = newChunks8.hashMap.get(((Level)NarrationSupplier).method_27983()).contains(newChunks7);
                    if (stringArray == null) continue;
                    if (bl) continue;
                    NewChunks newChunks9 = newChunks;
                    bl = newChunks9.hashSet.add((ChunkPos)newChunks7);
                }
            } else {
                int n3;
                int n4;
                Minecraft SaveOffCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveOffCommand.player;
                object2 = ((Entity)class_7464).method_31476();
                Minecraft SaveOnCommand = Globals.Minecraft;
                int n5 = (Integer)SaveOnCommand.options.method_42503().method_41753();
                int n6 = n4 = -n5;
                block1: while (n6 < n5) {
                    n3 = -n5;
                    if (stringArray != null) {
                        int n7;
                        int n8 = n7 = n3;
                        while (n8 < n5) {
                            NewChunks newChunks10 = newChunks;
                            Object object3 = object2;
                            Object object4 = object2;
                            newChunks10.hashSet.add(new ChunkPos(((ChunkPos)object3).x + n4, ((ChunkPos)object4).z + n7++));
                            n6 = n7;
                            if (stringArray == null) continue block1;
                        }
                        n6 = ++n4;
                        continue;
                    }
                    break block12;
                }
                NewChunks newChunks11 = newChunks;
                n3 = newChunks11.hashSet.removeIf(object -> {
                    long l = longValue ^ 0x2C7D61AD2E05L;
                    String[] stringArray = FastBreak.getStringArray_12();
                    NewChunks newChunks = newChunks2;
                    NewChunks newChunks2 = object;
                    Object object2 = object = newChunks;
                    Minecraft class_3102 = Globals.Minecraft;
                    ClientLevel NarrationElementOutput = class_3102.level;
                    boolean bl = ((NewChunks)object2).hashMap.get(((Level)NarrationElementOutput).method_27983()).contains(newChunks2);
                    if (stringArray != null) {
                        if (!bl) {
                            return 5 >> 2;
                        }
                        bl = false;
                    }
                    return bl;
                }) ? 1 : 0;
            }
        }
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block7: {
            Packet<?> class_25962;
            Packet<?> class_25963;
            block6: {
                boolean bl;
                block5: {
                    long l = longValue ^ 0x1F21CB7624B1L;
                    String[] stringArray = FastBreak.getStringArray_12();
                    Packet<?> class_25964 = class_25963 = class_25965;
                    if (!((Mode212)((Object)class_25964.enumSetting_1.getValue())).equals((Object)Mode212.LIQUID_MOTION)) {
                        return;
                    }
                    Packet<?> class_25965 = eventPacket$Receive.getPacket();
                    bl = class_25965 instanceof ClientboundBlockUpdatePacket;
                    if (stringArray == null) break block5;
                    if (bl) {
                        ClientboundBlockUpdatePacket class_26262;
                        ClientboundBlockUpdatePacket class_26263 = class_26262 = (ClientboundBlockUpdatePacket)class_25965;
                        BlockState class_26802 = class_26263.method_11308();
                        BlockPos class_23382 = class_26262.method_11309();
                        Packet<?> class_25966 = class_25963;
                        ((NewChunks)class_25966).doclass_2338_6(class_23382, class_26802);
                        return;
                    }
                    class_25962 = class_25965 = eventPacket$Receive.getPacket();
                    if (stringArray == null) break block6;
                    bl = class_25962 instanceof ClientboundSectionBlocksUpdatePacket;
                }
                if (!bl) break block7;
                class_25962 = class_25965;
            }
            ((ClientboundSectionBlocksUpdatePacket)class_25962).method_30621((arg_0, arg_1) -> class_25963.doclass_2338_6(arg_0, arg_1));
        }
    }

    private static /* synthetic */ boolean lambda$onChunkLoad$3(BlockState class_26802) {
        long l = longValue ^ 0x1884F268A5C8L;
        BlockState class_26803 = class_26802;
        return ((BlockBehaviour.class_4971)class_26803).method_26204().equals(net.minecraft.world.level.block.Blocks.COPPER_ORE);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventRender3D(EventRender3D var1_1) {
        block17: {
            block16: {
                block19: {
                    block18: {
                        var2_2 = NewChunks.longValue ^ 26923380102507L;
                        var4_3 = FastBreak.getStringArray_12();
                        var11_5 = var5_4 = this;
                        if (var11_5.hashSet.isEmpty()) {
                            return;
                        }
                        this = Dimension.getLoaded();
                        v0 = var6_6 = var1_1.getRenderer();
                        v0.begin(var1_1.getMatrixStack());
                        var14_7 = var5_4;
                        v0.setLineWidth(((Float)var14_7.numberSetting_1.getValue()).floatValue());
                        var17_8 = Globals.Minecraft;
                        var21_9 = var1_1.getPartialTicks();
                        var20_10 = var17_8.player;
                        var7_11 = EntityUtils.interpolateEntityPosition((Entity)var20_10, var21_9)[2 ^ 3];
                        var24_14 = var5_4;
                        v1 = ((Mode12)var24_14.enumSetting.getValue()).ordinal();
                        if (var4_3 == null) break block18;
                        switch (v1) {
                            default: {
                                throw new MatchException(null, null);
                            }
                            case 0: {
                                v2 = WorldUtils.getMinY();
                                while (false) {
                                }
                                var27_15 = Globals.Minecraft;
                                var30_16 = var27_15.player;
                                v3 = Math.max((double)v2, ((Entity)var30_16).method_23318() - 256.0);
                                break block19;
                            }
                            case 1: {
                                v3 = var7_11 + 20.0;
                                break block19;
                            }
                            case 2: {
                                v3 = var7_11;
                                break block19;
                            }
                            case 3: {
                                var33_17 = var5_4;
                                v1 = (Integer)var33_17.numberSetting.getValue();
                            }
                        }
                    }
                    v3 = v1;
                }
                var9_18 = v3;
                v4 = this.equals((Object)Dimension.NETHER);
                if (var4_3 == null) ** GOTO lbl51
                if (v4) {
                    v5 = var36_19 = var5_4;
                    var1_1 = var36_19.colorSetting;
                } else {
                    v4 = this.equals((Object)Dimension.END);
lbl51:
                    // 2 sources

                    v6 = var5_4;
                    if (v4) {
                        var39_20 = v6;
                        var1_1 = var39_20.colorSetting_2;
                        v5 = var5_4;
                    } else {
                        var42_21 = v6;
                        var1_1 = var42_21.colorSetting_1;
                        v5 = var5_4;
                    }
                }
                var45_22 = v5;
                this = var45_22.hashSet.iterator();
                v7 /* !! */  = this;
                while (v7 /* !! */ .hasNext()) {
                    var48_23 = var7_12 = (ChunkPos)this.next();
                    var51_24 = var7_12;
                    var54_25 = var5_4;
                    var57_26 = var5_4;
                    var6_6.drawPlane(var48_23.method_8326(), var9_18, var51_24.method_8328(), 16.0, 16.0, Direction.DOWN, (Boolean)var54_25.booleanSetting_1.getValue(), (Boolean)var57_26.booleanSetting_7.getValue(), var1_1.getValueRGB());
                    v7 /* !! */  = this;
                    if (var4_3 != null) {
                        continue;
                    }
                    break block16;
                }
                var60_27 = var5_4;
                v7 /* !! */  = var60_27.hashSet_1.iterator();
            }
            this = v7 /* !! */ ;
            v8 /* !! */  = this;
            while (v8 /* !! */ .hasNext()) {
                var7_13 = (ChunkPos)this.next();
                if (var4_3 != null) {
                    v8 /* !! */  = this;
                    var63_29 = var7_13;
                    var66_28 = var7_13;
                    var6_6.drawPlane(var63_29.method_8326(), var9_18, var66_28.method_8328(), 16.0, 16.0, Direction.DOWN, (boolean)(3 & 4), (boolean)(4 ^ 5), Color.BLUE.getRGB());
                    continue;
                }
                break block17;
            }
            var6_6.end();
        }
    }

    private void doclass_2338_6(BlockPos class_23382, BlockState object) {
        block16: {
            boolean bl;
            ChunkPos class_19232;
            Direction[] class_2350Array;
            String[] stringArray;
            block15: {
                block14: {
                    int n;
                    block13: {
                        long l = longValue ^ 0x344E87C2F4CBL;
                        stringArray = FastBreak.getStringArray_12();
                        Direction[] class_2350Array2 = class_2350Array;
                        class_2350Array = object;
                        Object object2 = object = class_2350Array2;
                        n = ((Boolean)((NewChunks)object2).booleanSetting_4.getValue()).booleanValue();
                        if (stringArray == null) break block13;
                        if (n == 0) break block14;
                        n = class_23382.method_10264();
                    }
                    if (n < 0) {
                        return;
                    }
                }
                class_19232 = new ChunkPos(class_23382);
                Object object3 = object;
                Minecraft class_3102 = Globals.Minecraft;
                ClientLevel NarrationElementOutput = class_3102.level;
                bl = ((NewChunks)object3).hashMap.get(((Level)NarrationElementOutput).method_27983()).contains(class_19232);
                if (stringArray != null) {
                    if (bl) {
                        return;
                    }
                    Direction[] class_2350Array3 = class_2350Array;
                    FluidState class_36102 = ((BlockBehaviour.class_4971)class_2350Array3).method_26227();
                    bl = class_36102.method_15769();
                }
                if (stringArray == null) break block15;
                if (bl) break block16;
                Direction[] class_2350Array4 = class_2350Array;
                FluidState class_36103 = ((BlockBehaviour.class_4971)class_2350Array4).method_26227();
                bl = class_36103.method_15771();
            }
            if (!bl) {
                int n;
                class_2350Array = Direction.values();
                int n2 = class_2350Array.length;
                int n3 = n = 3 ^ 3;
                while (n3 < n2) {
                    Direction class_23502 = class_2350Array[n];
                    if (class_23502 != Direction.DOWN || stringArray == null) {
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        BlockPos class_23383 = class_23382.method_10093(class_23502);
                        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                        BlockState class_26802 = ((Level)NarrationSupplier).method_8320(class_23383);
                        FluidState class_36104 = ((BlockBehaviour.class_4971)class_26802).method_26227();
                        n3 = class_36104.method_15771() ? 1 : 0;
                        if (stringArray == null) continue;
                        if (n3 != 0) {
                            ChunkPos class_19233 = class_19232;
                            Object object4 = object;
                            ((NewChunks)object4).setclass_1923(class_19233);
                        }
                    }
                    n3 = ++n;
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_122(LevelChunkSection object, boolean bl) {
        boolean bl2;
        long l = longValue ^ 0x7A9AC164336AL;
        String[] stringArray = FastBreak.getStringArray_12();
        NewChunks newChunks = object2;
        Object object2 = object;
        NewChunks newChunks2 = newChunks;
        object2 = object2.method_38294();
        Object object3 = object2;
        if (stringArray != null) {
            if (!(object3 instanceof PalettedContainer)) {
                return (3 ^ 3) != 0;
            }
            object3 = object2;
        }
        object2 = (IMixinPalettedContainer)object3;
        Palette class_28372 = object2.getData().palette();
        boolean bl3 = class_28372 instanceof SingleValuePalette;
        if (stringArray != null) {
            if (bl3) {
                return (2 & 5) != 0;
            }
            bl3 = class_28372.method_19525(class_68802 -> {
                long l = longValue ^ 0x1CABD4B8529AL;
                return class_68802.method_40225(Biomes.PLAINS);
            });
        }
        boolean bl4 = bl2 = bl3;
        if (stringArray == null) return bl4;
        if (bl4) {
            void var2_3;
            bl4 = var2_3;
            if (stringArray == null) return bl4;
            if (bl4) {
                NewChunks newChunks3 = newChunks2;
                newChunks3.intSet.clear();
                NewChunks newChunks4 = newChunks2;
                object2.getData().storage().method_21739(arg_0 -> ((IntSet)newChunks4.intSet).add(arg_0));
                NewChunks newChunks5 = newChunks2;
                object2 = newChunks5.intSet.iterator();
                while (object2.hasNext()) {
                    int n = (Integer)object2.next();
                    int n2 = ((Holder)class_28372.method_12288(n)).method_40225(Biomes.PLAINS);
                    while (n2 != 0) {
                        n2 = 3 & 4;
                        if (stringArray == null) continue;
                        return n2 != 0;
                    }
                }
            }
        }
        bl4 = bl2;
        return bl4;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.ON)
    private void setEventChunkLoad(EventChunk$Load var1_2) {
        block36: {
            block35: {
                block27: {
                    block34: {
                        block30: {
                            block31: {
                                block33: {
                                    block32: {
                                        block28: {
                                            block29: {
                                                var2_3 = NewChunks.longValue ^ 3862068882970L;
                                                var6_4 = this;
                                                var12_5 = var1_2.getChunk();
                                                var15_6 = var12_5.method_12200();
                                                var5_7 = var15_6.method_27983();
                                                var4_9 = FastBreak.getStringArray_12();
                                                var18_10 = var6_4;
                                                var18_10.hashMap.putIfAbsent((ResourceKey<Level>)var5_7, new HashSet<E>());
                                                var21_11 = var18_10;
                                                if (!((Mode212)var21_11.enumSetting_1.getValue()).equals((Object)Mode212.PALETTE)) {
                                                    return;
                                                }
                                                var24_12 = var1_2;
                                                var1_2 = ((EventChunk)var24_12).getChunkPos();
                                                var10_13 = var24_12.getChunk();
                                                var27_15 = var6_4;
                                                if (var27_15.hashMap.get(var5_7).contains(var1_2)) {
                                                    return;
                                                }
                                                v0 = var5_7 = var10_13.method_12006();
                                                if (var4_9 != null) {
                                                    if (((LevelChunkSection[])v0).length == 0) {
                                                        return;
                                                    }
                                                    v0 = var5_7;
                                                }
                                                var7_16 = v0[3 ^ 3];
                                                v1 = Dimension.getLoaded().equals((Object)Dimension.END);
                                                if (var4_9 == null) break block28;
                                                if (v1) break block29;
                                                v2 = Dimension.getLoaded().equals((Object)Dimension.NETHER);
                                                if (var4_9 == null) break block30;
                                                if (v2 == 0) break block31;
                                            }
                                            v3 = var6_4;
                                            if (var4_9 == null) break block32;
                                            v1 = v3.calcBool_122((LevelChunkSection)var7_16, (boolean)(3 & 4));
                                        }
                                        if (!v1) break block33;
                                        v3 = var6_4;
                                    }
                                    var31_17 = var1_2;
                                    var30_18 = v3;
                                    var30_18.setclass_1923((ChunkPos)var31_17);
                                }
                                return;
                            }
                            v2 = var6_4.calcBool_122((LevelChunkSection)var7_16, (boolean)(2 ^ 3));
                        }
                        if (var4_9 != null) {
                            if (v2 != 0) {
                                var35_19 = var1_2;
                                var34_20 = var6_4;
                                var34_20.setclass_1923((ChunkPos)var35_19);
                                return;
                            }
                            var38_21 = var6_4;
                            v2 = ((Boolean)var38_21.booleanSetting_4.getValue()).booleanValue();
                        }
                        if (var4_9 == null) break block34;
                        if (v2 == 0) break block35;
                        v2 = var10_13.method_31602(3 ^ 3);
                    }
                    var8_22 = v2;
                    var9_24 = new AtomicBoolean((boolean)(3 ^ 3));
                    v4 = var0_1 = var8_22;
                    while (v4 < ((LevelChunkSection[])var5_7).length) {
                        var11_25 = var5_7[var0_1];
                        BlockStateUtil.doclass_2826(var11_25, (Predicate<BlockState>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onChunkLoad$3(net.minecraft.world.level.block.state.BlockState ), (Lnet/minecraft/BlockState;)Z)(), (BiConsumer<Vec3i, BlockState>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$onChunkLoad$4(java.util.concurrent.atomic.AtomicBoolean net.minecraft.core.Vec3i net.minecraft.world.level.block.state.BlockState ), (Lnet/minecraft/Vec3i;Lnet/minecraft/BlockState;)V)((AtomicBoolean)var9_24));
                        v4 = ++var0_1;
                        if (var4_9 != null) {
                            continue;
                        }
                        break block27;
                    }
                    v4 = (int)var9_24.get();
                }
                if (v4 == 0) {
                    return;
                }
            }
            var8_23 = var7_16.method_12265();
            var9_24 = (IMixinPalettedContainer)var8_23;
            this = var9_24.getData().palette();
            v5 = this.method_12197();
            if (var4_9 != null) {
                if (v5 == 0) {
                    return;
                }
                v5 = this instanceof LinearPalette;
            }
            if (var4_9 != null) {
                if (v5 != 0) {
                    var41_26 = (BlockState)this.method_12288(3 ^ 3);
                    v5 = (int)((BlockBehaviour.class_4971)var41_26).method_26204().equals(net.minecraft.world.level.block.Blocks.AIR);
                    if (var4_9 != null) {
                        if (v5 != 0) {
                            var45_27 = var1_2;
                            var44_28 = var6_4;
                            var44_28.setclass_1923((ChunkPos)var45_27);
                            return;
                        } else {
                            ** GOTO lbl-1000
                        }
                    }
                } else lbl-1000:
                // 3 sources

                {
                    v5 = this instanceof HashMapPalette;
                }
            }
            if (v5 == 0) break block36;
            var11_25 = var5_7;
            var5_8 = ((LevelChunkSection[])var11_25).length;
            v6 = var10_14 = 5 >> 3;
            while (v6 < var5_8) {
                block39: {
                    block37: {
                        block38: {
                            var7_16 = ((IMixinPalettedContainer)var11_25[var10_14].method_12265()).getData();
                            this = var7_16.palette();
                            v6 = this instanceof LinearPalette;
                            if (var4_9 == null) break block37;
                            if (v6 != 0) break block38;
                            v6 = this instanceof HashMapPalette;
                            if (var4_9 == null) break block37;
                            if (v6 == 0 && var4_9 != null) break block39;
                        }
                        var48_29 = var6_4;
                        var48_29.intSet.clear();
                        var51_30 = var6_4;
                        var7_16.storage().method_21739((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, add(int ), (I)V)((IntSet)var51_30.intSet));
                        v6 = this.method_12197();
                    }
                    if (var4_9 == null) continue;
                    var54_31 = var6_4;
                    if (v6 > var54_31.intSet.size()) {
                        var58_32 = var1_2;
                        var57_33 = var6_4;
                        var57_33.setclass_1923((ChunkPos)var58_32);
                        return;
                    }
                }
                v6 = ++var10_14;
            }
        }
    }

    public NewChunks() {
        long l = longValue ^ 0x38CBBF6E7DF1L;
        long cfr_ignored_0 = 0x25447897321E2F9EL ^ l;
        long cfr_ignored_1 = 0x3E49F6F09E224EE3L ^ l;
        super("NewChunks", "Highlights new chunks", ModuleCategory.WORLD);
        NewChunks newChunks = this;
        long cfr_ignored_2 = 0x1EAE46FFF1DA3F52L ^ l;
        this.enumSetting_1 = new EnumSetting<Mode212>("Mode", Mode212.PALETTE);
        NewChunks newChunks2 = this;
        long cfr_ignored_3 = 0x2874AFAE5DF552E1L ^ l;
        newChunks.booleanSetting = new BooleanSetting("Inverse", (3 & 4) != 0);
        NewChunks newChunks3 = this;
        long cfr_ignored_4 = 0x50B331DD16340F5DL ^ l;
        long cfr_ignored_5 = 0x400A6333AECF237AL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Alerts", "Alerts for new chunks", (3 ^ 3) != 0);
        NewChunks newChunks4 = this;
        long cfr_ignored_6 = 0x4F4CBBAF879AFA9L ^ l;
        this.booleanSetting_8 = new BooleanSetting("Sound", (3 & 5) != 0);
        NewChunks newChunks5 = this;
        long cfr_ignored_7 = 0x2210F921BD46AEDFL ^ l;
        this.booleanSetting_5 = new BooleanSetting("Chat", (3 & 4) != 0);
        NewChunks newChunks6 = this;
        long cfr_ignored_8 = 0x5E63ED56397B6C3BL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Log", 5 >> 3);
        NewChunks newChunks7 = this;
        long cfr_ignored_9 = 0x24E831A37CF3071EL ^ l;
        this.booleanSetting_6 = new BooleanSetting("ChunkPos", (3 ^ 3) != 0);
        NewChunks newChunks8 = this;
        long cfr_ignored_10 = 0x206ACD270F5130DL ^ l;
        long cfr_ignored_11 = 0x4E8BFA0D2A13728CL ^ l;
        this.booleanSetting_4 = new BooleanSetting("Fresh", "Ignores new sections under Y level 0", 5 >> 2);
        NewChunks newChunks9 = this;
        long cfr_ignored_12 = 0x7DF5E5D670A7D396L ^ l;
        this.nullSetting = new NullSetting("Render Settings");
        NewChunks newChunks10 = this;
        long cfr_ignored_13 = 0x7612AE3C87D35031L ^ l;
        this.nullSetting_1 = new NullSetting("Colors");
        NewChunks newChunks11 = this;
        long cfr_ignored_14 = 0x7E425C660E0E3F49L ^ l;
        long cfr_ignored_15 = 0x362783BCE4CF456DL ^ l;
        this.colorSetting_1 = new ColorSetting("Overworld", ColorUtils.transparency(Color.GREEN, 64));
        NewChunks newChunks12 = this;
        long cfr_ignored_16 = 0x6FBCC2FEBBDF1752L ^ l;
        long cfr_ignored_17 = 0x49832C579B4E50EDL ^ l;
        this.colorSetting = new ColorSetting("Nether", ColorUtils.transparency(Color.RED, 64));
        NewChunks newChunks13 = this;
        long cfr_ignored_18 = 0x189C5268AA758775L ^ l;
        long cfr_ignored_19 = 0x49832C579B4E50EDL ^ l;
        this.colorSetting_2 = new ColorSetting("End", ColorUtils.transparency(Color.GRAY, 64));
        NewChunks newChunks14 = this;
        long cfr_ignored_20 = 0x35A45283ED02714L ^ l;
        this.enumSetting = new EnumSetting<Mode12>("YLevel", Mode12.VOID);
        NewChunks newChunks15 = this;
        long cfr_ignored_21 = 0x2E132FBBF959C39EL ^ l;
        long cfr_ignored_22 = 0x1320E825A950A6A6L ^ l;
        long cfr_ignored_23 = 0x7BC569E9FDDAB4D3L ^ l;
        this.numberSetting = new NumberSetting<Integer>("CustomYLevel", 3 >> 2, -64, 320).setVisibility(() -> {
            long l = longValue ^ 0x606790332078L;
            NewChunks newChunks = this;
            return ((Mode12)((Object)((Object)newChunks.enumSetting.getValue()))).equals((Object)Mode12.CUSTOM);
        });
        NewChunks newChunks16 = this;
        NewChunks newChunks17 = this;
        long cfr_ignored_24 = 0x4F49AFC88193A86L ^ l;
        newChunks17.booleanSetting_1 = new BooleanSetting("Fill", (4 ^ 5) != 0);
        NewChunks newChunks18 = this;
        long cfr_ignored_25 = 0x1E46DF4905A9409FL ^ l;
        newChunks16.booleanSetting_7 = new BooleanSetting("Outline", (3 & 5) != 0);
        NewChunks newChunks19 = this;
        long cfr_ignored_26 = 0x799DA3768D32F73EL ^ l;
        newChunks18.numberSetting_1 = new NumberSetting<Float>("Width", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        NewChunks newChunks20 = this;
        newChunks16.hashMap = new HashMap();
        NewChunks newChunks21 = this;
        this.hashSet = new HashSet();
        NewChunks newChunks22 = this;
        this.hashSet_1 = new HashSet();
        int n = 3 & 4;
        NewChunks newChunks23 = this;
        newChunks23.boolValue = n;
        this.intSet = new IntOpenHashSet();
        NewChunks.newChunks = this;
        long cfr_ignored_27 = 0x5322CAC3CC340EF7L ^ l;
        NewChunks newChunks24 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(newChunks24, "chunks", () -> {
            long l = longValue ^ 0x1FC13AB85C21L;
            String[] stringArray = FastBreak.getStringArray_12();
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.level == null) {
                return null;
            }
            NewChunks newChunks = this;
            HashMap<ResourceKey<Level>, HashSet<ChunkPos>> hashMap = newChunks.hashMap;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
            ResourceKey class_53212 = ((Level)NarrationElementOutput).method_27983();
            if (stringArray != null) {
                if (!hashMap.containsKey(class_53212)) {
                    return null;
                }
                NewChunks newChunks2 = this;
                hashMap = newChunks2.hashMap;
                Minecraft SaveAllCommand = Globals.Minecraft;
                ClientLevel NarrationSupplier = SaveAllCommand.level;
                class_53212 = ((Level)NarrationSupplier).method_27983();
            }
            return hashMap.get(class_53212);
        });
        CONST_3263.mkdirs();
        NewChunks newChunks25 = this;
        Setting[] settingArray = new Setting[4];
        NewChunks newChunks26 = this;
        settingArray[3 >> 2] = newChunks26.booleanSetting_8;
        NewChunks newChunks27 = this;
        settingArray[3 & 5] = newChunks27.booleanSetting_5;
        NewChunks newChunks28 = this;
        settingArray[2] = newChunks28.booleanSetting_2;
        NewChunks newChunks29 = this;
        settingArray[3] = newChunks29.booleanSetting_6;
        newChunks25.booleanSetting_3.addSubSettings(settingArray);
        NewChunks newChunks30 = this;
        Setting[] settingArray2 = new Setting[5];
        NewChunks newChunks31 = this;
        settingArray2[3 ^ 3] = newChunks31.nullSetting_1;
        NewChunks newChunks32 = this;
        settingArray2[3 & 5] = newChunks32.enumSetting;
        NewChunks newChunks33 = this;
        settingArray2[2] = newChunks33.numberSetting;
        NewChunks newChunks34 = this;
        settingArray2[3] = newChunks34.booleanSetting_1;
        NewChunks newChunks35 = this;
        settingArray2[4] = newChunks35.booleanSetting_7;
        newChunks30.nullSetting.addSubSettings(settingArray2);
        NewChunks newChunks36 = this;
        Setting[] settingArray3 = new Setting[3];
        NewChunks newChunks37 = this;
        settingArray3[3 & 4] = newChunks37.colorSetting_1;
        NewChunks newChunks38 = this;
        settingArray3[3 >> 1] = newChunks38.colorSetting;
        NewChunks newChunks39 = this;
        settingArray3[2] = newChunks39.colorSetting_2;
        newChunks36.nullSetting_1.addSubSettings(settingArray3);
        NewChunks newChunks40 = this;
        Setting[] settingArray4 = new Setting[4 ^ 5];
        NewChunks newChunks41 = this;
        settingArray4[3 ^ 3] = newChunks41.numberSetting_1;
        newChunks40.booleanSetting_7.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[5];
        NewChunks newChunks42 = this;
        settingArray5[5 >> 3] = newChunks42.enumSetting_1;
        NewChunks newChunks43 = this;
        settingArray5[5 >> 2] = newChunks43.booleanSetting;
        NewChunks newChunks44 = this;
        settingArray5[2] = newChunks44.booleanSetting_3;
        NewChunks newChunks45 = this;
        settingArray5[3] = newChunks45.booleanSetting_4;
        NewChunks newChunks46 = this;
        settingArray5[4] = newChunks46.nullSetting;
        this.registerSettings(settingArray5);
        JsonConfigurationUtil.jsonConfigurationUtil.getBlockStateUtil().registerProcessee(new VoidUtil12());
    }

    private static Throwable calcThrowable_35(Throwable throwable) {
        return throwable;
    }

    private static String calcString_877(byte[] byArray) {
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

    private static String calcString_878(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x33FB;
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
            NewChunks.listOfString_1[n2] = NewChunks.calcString_877(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1100(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NewChunks.calcString_878(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1253(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1093(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6830;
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
            NewChunks.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1094(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NewChunks.calcInt_1093(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1254(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1095(long l, long l2) {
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
            case 0 -> 54;
            case 1 -> 52;
            case 2 -> 0;
            case 3 -> 50;
            case 4 -> 29;
            case 5 -> 28;
            case 6 -> 25;
            case 7 -> 55;
            case 8 -> 57;
            case 9 -> 41;
            case 10 -> 15;
            case 11 -> 59;
            case 12 -> 7;
            case 13 -> 56;
            case 14 -> 33;
            case 15 -> 24;
            case 16 -> 22;
            case 17 -> 46;
            case 18 -> 48;
            case 19 -> 1;
            case 20 -> 32;
            case 21 -> 13;
            case 22 -> 21;
            case 23 -> 3;
            case 24 -> 27;
            case 25 -> 30;
            case 26 -> 49;
            case 27 -> 58;
            case 28 -> 18;
            case 29 -> 39;
            case 30 -> 23;
            case 31 -> 37;
            case 32 -> 44;
            case 33 -> 63;
            case 34 -> 20;
            case 35 -> 35;
            case 36 -> 40;
            case 37 -> 17;
            case 38 -> 9;
            case 39 -> 14;
            case 40 -> 62;
            case 41 -> 45;
            case 42 -> 10;
            case 43 -> 53;
            case 44 -> 5;
            case 45 -> 8;
            case 46 -> 47;
            case 47 -> 4;
            case 48 -> 19;
            case 49 -> 34;
            case 50 -> 36;
            case 51 -> 38;
            case 52 -> 26;
            case 53 -> 16;
            case 54 -> 42;
            case 55 -> 43;
            case 56 -> 60;
            case 57 -> 2;
            case 58 -> 51;
            case 59 -> 11;
            case 60 -> 12;
            case 61 -> 6;
            case 62 -> 31;
            default -> 61;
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
        NewChunks.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_889() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\"\u0015\u0012y<V\"\u0015\u0005%0Y8^\u0005;0L?/Pdi";
        objectArray[1] = "c03~VLc0$\"ZCy{$<ZV~\nuc\b\u001d";
        objectArray[2] = "!\u000b!A\u0016\t!\u000b6\u001d\u001a\u0006;@6\u0003\u001a\u0013<1gYCP";
        objectArray[3] = "\u000b\u0005h)*`\u000b\u0005\u007fu&o\u0011N\u007fk&z\u0016?.4r9";
        objectArray[4] = ":\\\u0007`'z&F\u0005<=n6EN-9f0@\u0014`<b%BN\u01de";
        objectArray[5] = "\u0007-S\\I.r\rXSXa\u000f\u0015KTQ(g";
        objectArray[6] = "\u0002l#\u0019\u0004o4I#\u0019\u001338F9R\u0013-8S>#Brl\u0010v";
        objectArray[7] = "Vu/:\u0013dJo-f\tpZlfw\rx\\i<:\b|Ikf\u045c";
        objectArray[8] = "\u0001xo\u0011'w\u001dbmM=c\ra&\\:p\u000b${Z!v\u0007do\u0011\u0017m\u0001fm^;Q\u000b~|V;e";
        objectArray[9] = "OL(#_\u0014SV*\u007fE\u0000CUanB\u0013E\u0010<hY\u0015IP(#~\u0004TJ&cJ";
        objectArray[10] = "^|[W+?UsJ\u0018J1^xNB";
        objectArray[11] = ",j}L\u0002[,jj\u0010\u000eT6!j\u000e\u000eA1P:T^\u0002";
        objectArray[12] = "\u0006&\u007f\\\fs\u0018.e\u0013jg\u001f/D\\R";
        objectArray[13] = "f&B\u001f1{m)SPK\u007f~(C\u001f}{i";
        objectArray[14] = "Dq.\u007f(\u007fDq9#$p^:9=$eYKkhw%";
        objectArray[15] = Void.TYPE;
        NewChunks.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "\u001c#yHY$\u001c#n\u0014U+\u0006hn\nU>\u0001\u00198U\u0006|";
        objectArray[17] = "UgLMFTUg[\u0011J[O,[\u000fJNH]\u000bR\u001b";
        objectArray[18] = Boolean.TYPE;
        NewChunks.listOfString_2[18] = "java/lang/Boolean";
        objectArray[19] = "h\u0011\u0002\u0010oXc\u001e\u0013_\u0003[m\u001c\u0011\u0010/";
        objectArray[20] = "93$\f\u001d\t%)&P\u0007\u001d5*mA\u0003\u00153/7\f\u000e\f?o\u0004N\u0000\u001e7-0";
        objectArray[21] = "z!~|#\u001dd)d3E\tc([xy";
        objectArray[22] = Integer.TYPE;
        NewChunks.listOfString_2[22] = "java/lang/Integer";
        objectArray[23] = "Zl)\u0016\u0011fFv+J\u000brVu`[\u000fzPp:\u0016\u0002c\\0\u001cM\u0010{Pl\u0006Y\u0000xtN\u0007";
        objectArray[24] = ";/qv a8!)qgc4`Wvzg";
        objectArray[25] = "\u0018\u0019$L(k\u0004\u0003&\u00102\u007f\u0014\u0000m\u00016w\u0012\u00057L;n\u001eE6\u000bti\u001e\u0005'\r-0 \u0002-\u00065i!\u0002&\u0015\u0012\u007f\u0019\u000f/\u0007(\\\u0016\u0018&";
        objectArray[26] = "tB\u000bH\u001f@\u007fM\u001a\u0007bXlJ\u0013N";
        objectArray[27] = "CM ,n\u0010F\u0002\u0010$,\u001c";
        objectArray[28] = "Cs\u0017Tn._i\u0015\bt:Oj^\u0019s)I/\u0005\u000eu7_/=\u001bh3yu\u0019\u0016o";
        objectArray[29] = "\u001alP[Md\u0004dJ\u0014\u0000~\u001enSH\u0011t\u001ey\b[\u0017~\u001ddE\u0014\"e\u001f`OY!~\u001faC[\r";
        objectArray[30] = "0\u000e\u001c\u000e\u0000d0\u000e\u000bR\fk*E\u000bL\f~-4Z\u0012Y5";
        objectArray[31] = "@7\"vx\u0016@75*t\u0019Z|54t\f]\rdj!I";
        objectArray[32] = "E\\;BPYYF9\u001eJMIEr\u000fNEO@(BC\\C\u0000:\tCX_\\9BACGC=\u0002F\u0002gA8\u0019NIiA1\u0001CBN";
        objectArray[33] = "h\u001a\u000e,k\u000bh\u001a\u0019pg\u0004rQ\u0019ng\u0011u M60";
        objectArray[34] = "i\u0019szDNu\u0003q&^Ze\u0000:7ZRc\u0005`z_Vv\u0007:\u0453";
        objectArray[35] = "kZP\\tGuRJ\u0013\u0015Pk^EI)";
        objectArray[36] = "Xq@55\u0005XqWi9\nB:Ww9\u001fEK\u0006#k[";
        objectArray[37] = "\u00033W^\u0002:\u001f)U\u0002\u0018.\u000f*\u001e\u0013\u001c&\t/D^\u0011?\u0005oQ\u0013\u0013*\u001f2_\u0002\u0003a\u001b.B\u001c\u0014a%\fY\b\u0019!< \\\u0015\u0004;\t%s\u001f\u001e;\r(^\u0015\u0002";
        objectArray[38] = "P}\u001bd\u0003\u001cP}\f8\u000f\u0013J6\f&\u000f\u0006MG]rZD\u001a{\u0003+\u001d\u0006a.Z|_";
        objectArray[39] = "B:\b<=nF'\b- n\u0005(G:'r_'Jg:i_=\b\u0000=sx+R";
        objectArray[40] = "\u001b\u000b&n7\u0000\u001b\u000b12;\u000f\u0001@1,;\u001a\u00061`xkQ";
        objectArray[41] = "\f8\u0001x<\u000e:\u001d\u0001x+R6\u0012\u001b3+L6\u0007\u001cBz\u0018eBT";
        objectArray[42] = "E40vE;Y.2*_/I-y;['O(#vV>Ch\",^\"Yh8:]+I2$vs'G#9+^!D";
        objectArray[43] = "\u001f\u001c\t\u0013b\u0003\u001f\u001c\u001eOn\f\u0005W\u001eQn\u0019\u0002&K\t6Z";
        objectArray[44] = "]l\u0000z;!Cd\u001a5s!Yn\u0002rz:\u0019D\u0018oV;Y~\u0003vp&";
        objectArray[45] = "\u0007\u001fq8K'\u001b\u0005sdQ3\u000b\u00068uU;\r\u0003b8X\"\u0001Cs`\\<\u001c\u001e8aV \u0004\t8SO7\u0006\u0019U~L<\u0003";
        objectArray[46] = "8\u0014\u001fy\u0016\u001c8\u0014\b%\u001a\u0013\"_\b;\u001a\u0006%.YoIC";
        objectArray[47] = "r\u007fbN\u0006\u0011ne`\u0012\u001c\u0005~f+\u0003\u0018\rxcqN\u014d";
        objectArray[48] = "\u0013;\u0002\u0015/^\r3\u0018Zg^\u00179\u0000\u001dnEW\n\u0006\u0011eB\u001a;\u0000\u0011";
        objectArray[49] = "\u0014[\nQpi\nS\u0010\u001e8i\u0010Y\bY1rPx\u0015s1r\rO\u0011U,";
        objectArray[50] = "$&;\u001d\u000b\u00008<9A\u0011\u0014(?rP\u0015\u001c.:(\u001d\u0018\u0005\"z9E\u001c\u001b?'rD\u0016\u0007'0rv\u000f\u0010% \u001f[\f\u001b p\u0010\\\u0018\u0011";
        objectArray[51] = "\u007f=-1zRc'/m`Fs$d|gUua9z|Sy!-1MIe\"\u0019z|Sy!-";
        objectArray[52] = "M_FR\u007fjM_Q\u000eseW\u0014Q\u0010spPe\u0000D&2";
        objectArray[53] = "Y\u0016F5^1Y\u0016QiR>C]QwR+D,\u0003\"\u0000o";
        objectArray[54] = "1!\u001fH\u0010E-;\u001d\u0014\nQ=8V\u0005\u000eY;=\fH\u043d";
        objectArray[55] = "\u001bc\fj)l2Z\u0010p+0(N\u0000s`!/]\u00066='4[\nv)l\u0013J\u0017l','\u0014";
        objectArray[56] = "\u001ev7^wp\u0015y&\u0011\u0010r\u0000r&Z+";
        objectArray[57] = "\u000e0P7\"Q\u0012*Rk8E\u0002)\u0019z<M\u0004,C71T\blD|$P\b,P7\u0013K\r-EJ5P\u0015+Y~";
        objectArray[58] = "]j+@KTAp)\u001cQ@Qsb\rUHWv8@PLBtb\u012d";
        objectArray[59] = "2*m bJ.0o|x^>3$m|V86~ qO4vlkqK(*o }P9-fk>r2<\u007fbu";
        objectArray[60] = "PY}\u0010N]y`a\nL\u0001ctq\t\u0007\u0010dgwLZ\u0016\u007fa{\fN]Xpf\u0016@\u001dl.";
        objectArray[61] = "\u0010\n\ttg\u0012\r\u001fQV&\u001f\u0015\u0019";
        objectArray[62] = "%\u0005.a8)9\u001f,=\"=)\u001cg,&5/\u0019=a+,#Y:69(/\u001ag\u0006\t4?\u0019\"\u001f83)\u0012:<%.n'; )99\u0004,*";
        objectArray[63] = "q\u0019\u0015c+\u000bm\u0003\u0017?1\u001f}\u0000\\.5\u0017{\u0005\u0006c0\u0013n\u0007\\\u01e5";
        objectArray[64] = "UR\u0003\u0005\r\fIH\u0001Y\u0017\u0018YKJH\u0010\u000b_\u000e\u0017N\u000b\rSN\u0003\u00051\fVL7N\u000b\rSN\u0003";
        objectArray[65] = " \r)e+\u0012<\u0017+91\u0006,\u0014`(5\u000e*\u0011:e8\u0017&Q=2*\u0013*\u0012`\u0002\u001f\u000e*\u0013*\u0019<\u0000&\f:9 C\u000e\u001c-.*\u0014 \r";
        objectArray[66] = "Em{Z+:Ywy\u00061.It2\u00176=O1o\u0011-;Cq{Z\u0017:G}y\u0006\n*^ku\u001a>";
        objectArray[67] = "-`bN\u000e\u0001&os\u0001f\u0001(``";
        objectArray[68] = Float.TYPE;
        NewChunks.listOfString_2[68] = "java/lang/Float";
        objectArray[69] = "{f+V~5g|)\nd!w\u007fb\u001b`)qz8Vm0}:*\u001dm4af)Va/pa \u001d\"\r{p9\u0014i\u0003u`)\u001fc2m";
        objectArray[70] = "\u0007c1\u001aQp\u001by3FKd\u000bzxWLw\r?#@Ji\u001b?\u0015[Oj\u001aD\"]Ov";
        objectArray[71] = ";~I\u0017\u000ba%vSXCa?|K\u001fJz\u007f]P\u0019Iq0ql\u0003Ud=vZ\u0004";
        objectArray[72] = "ZK6t 2DC,;G3UX!aa5";
        objectArray[73] = "\u0014I!V\u0016D\nA;\u0019tX\r\\";
        objectArray[74] = "h:d\\C&h:s\u0000O)rqs\u001eO<u\u0000#F\u001f{";
        objectArray[75] = "L\u0019~|YmL\u0019i UbVRi>UwQ#9f\u00053";
        objectArray[76] = ":}wG\u000bd:}`\u001b\u0007k 6`\u0005\u0007~'G4XQ?";
        objectArray[77] = "/\u007fec0L3eg?*X#f,..P%cvc#I)#w9+U3#U\"0U$Xv$.J";
        objectArray[78] = "-\u000fg74d-\u000fpk8k7Dpu8~05 (l";
        objectArray[79] = "\u0018$ia!9\u0018$~=-6\u0002o~#-#\u0005\u001e/y~f";
        objectArray[80] = ":c;B\u0013b&y9\u001e\tv6zr\u000f\r~0\u007f(B\u0000g<?9\u001a\u0004y!br\u0002\u0004c\"~.\u0007OR#t2\u00181v6z9\u0018";
        objectArray[81] = "%$_U#\f%$H\t/\u0003?oH\u0017/\u00168\u001e\u0019NwS";
        objectArray[82] = "1r\u001eRJ,1r\t\u000eF#+9\t\u0010F6,HXJ\u0014r";
        objectArray[83] = "M/pd\u000e1M/g8\u0002>Wdg&\u0002+P\u00152r[h";
        objectArray[84] = "NTJ\u0012\u000ewNT]N\u0002xT\u001f]P\u0002mSn\u000f\u0005T,";
        objectArray[85] = "Xm=\u0018Gu\\p=\tZu\u001f\u007fr\u001e]iEp\u007fC@rEj=$Ghxmv\u001fHh^k";
        objectArray[86] = "\u0000\u001c*M%x\u0000\u001c=\u0011)w\u001aW=\u000f)b\u001d&iVz#";
        objectArray[87] = "?&uX5Q#<w\u0004/E3?<\u0015(V5z~\u0019 C9:uX\u000eh?3u\u00135";
        objectArray[88] = "$0\u0016('b'<\u0005g@x=%\u0001'}";
        objectArray[89] = "<Z\u001b\u0014r03C\u0019[\u000f-;K\u0001\u0010\u0018%\"^+\u001a.)7O";
        objectArray[90] = ".>>N'\t06$\u0001M\u001d0:";
        objectArray[91] = "#U\u0018T\u0016`?O\u001a\b\ft/LQ\u0019\b|)I\u000bT\rx<KQ\u0245";
        objectArray[92] = "(-\u0012y\u001ao47\u0010%\u0000{$4[4\u0007h\"q\u00198\u000f}.1\u0012y!V(8";
        objectArray[93] = "j8UQP\u0000\u001f\u0018^^AO~\u0016UUE\u0015\n";
        objectArray[94] = "q=MQ\u001a^m'O\r\u0000J}$\u0004\u001c\u0007Y{a_\u000b\u0001Gmac0=_w#Y";
        objectArray[95] = "P)i\u001c=X%\tb\u0013,\u0017D\u0007i\u0018(M0";
        objectArray[96] = "y\rva\u0002De\u0017t=\u0018Pu\u0014?,\u001cXs\u0011ea\u0011A\u007fQd;\u0019]eQR'\u0011EC\u000bx#\u0003";
        objectArray[97] = "~d\n\u0006}\nb~\bZg\u001er}CKc\u0016tx\u0019\u0006n\u000fx8\b^j\u0011eeCZj\u0011us\u001f\u0006J\ttx\u0019zj\u0011us\u001f";
        objectArray[98] = "\u001d^!~\t\b\u0001D#\"\u0013\u001c\u0011Gh3\u0017\u0014\u0017B2~\u001a\r\u001b\u00023$\u0012\u0011\u0001\u0002\u0003>\u000f\u0014\u0006U\u0013$\u0012\u0011\u0001";
        objectArray[99] = "0Zr$r|0Zex~s*\u0011ef~f-`78&\"";
        objectArray[100] = "kN";
        objectArray[101] = "\u0007\u000eMip^\u001b\u0014O5jJ\u000b\u0017\u0004$nB\r\u0012^ic[\u0001RX\"lO\r\u000e\u0004\u000ePN\u0006\u0018O5gY[8";
        objectArray[102] = "F?'\u0014){M06[JvX6";
        objectArray[103] = Double.TYPE;
        NewChunks.listOfString_2[103] = "java/lang/Double";
        objectArray[104] = "v(%]\rzj2'\u0001\u0017nz1l\u0010\u0013f|46]\u001e\u007fpt'\u0005\u001aam)l\u0001\u001aa}?0]:y|46!\u001aa}?0@;";
        objectArray[105] = "JgO-;>JgXq71P,Xo7$W]\u000f6n`";
        objectArray[106] = "Y\u00060$~8]K30F:WGY.{8\u0002Xd%\",V;3z)!\u0001I)'v+:";
        objectArray[107] = "6I\u0007r2hi\u001cNi\"T\u0233s@s68~\r]c,%\u000f";
        objectArray[108] = "p~'OZw\"{&^^\u000f(ggHIw.erY^B/}zYBW.zzYRh/\u0001\"ZO3+owULh'\u0001\"OJ?qeu[V>q\u0001\"UQ4w8\"\u001eUfx\u0001";
        objectArray[109] = "p\f'3,\u0007,\u000f/3KU\"\nD !g#\u001ac<-S5f&cqY-\u0016z'3\u0002pfue$\\u\u0014o8{VN";
        objectArray[110] = "Z)\u0016v%W\u0003>\t4\u0019\u0285g\u007f\u000f?#G\b~\u001c~$";
        objectArray[111] = "$!HK&\u000f}6W\t\u001a\u00bf\u0019s\u0017\u0010x\n{!\u0012\u001d'\u0019";
        objectArray[112] = "\u0003y\u00064V\u0004\u0007#\u0011>nS\u001d+\u0011<nRA)\u0018}\u001cH\u001cv\u0012F";
        objectArray[113] = "\u0006\u0002+e\u0001\u0010^\u0010.1;\u0007f\u0001xn_RZ\u000f(a\\+\u0007\\u;B\u0017\t\fz8;";
        objectArray[114] = "G=^/\n\u0013I(J'd\r@\u0019U)\tqF+V,]\rN,E)d";
        objectArray[115] = "0\u007f\u0013GA-8'BB\".8.\u001d\u0011uq`sA}L>5!HEM9hs";
        objectArray[116] = "\u001aw)?^UH5n2\f7L'n\u0017RXL'hS\fPOs`1E\nN kS";
        objectArray[117] = "\u0000+M(/3R.@w<QV}S\u0014(5D}u\u0005\u000bQWnC(piVi\u001ezA";
        objectArray[118] = "ED\u001b\u000fZGT\u001f\u0017G1\u0013P[\u0005P]!\u0004\u001d_\u0007\u0001vSY\tU\u0000NR^T\u00071IWN\u0017LM\tZC\u00197";
        objectArray[119] = "\nA\u00196qf\u000e\u001a@~q\t]E\u0016bm^\u0002\u0018F?\u0001c\u000e\u0018\u0002c\u007fo\u000e_B";
        objectArray[120] = "Ss\u0005=,}\nd\u001a\u007f\u0010\u00f1n%\n`)*\u0005|\u001d\u007fk";
        objectArray[121] = "(\u0018C;\u001a<q\u000f\\y&\u015a\u0015NZr\u001c,zOI3\u001b";
        objectArray[122] = "Lo3u\u0000rDl'|}!\u0018l o} Dn).\u000f:\u00191#\u0015";
        objectArray[123] = "Z\\J$6\u0007\u0003KUf\n\u026fgY\u0011`v\n\u0002\tKsj";
        objectArray[124] = "_\u0019XV\";\u0006\u000eG\u0014\u001e\u0215bOA\u001f$+\rNR^#";
        objectArray[125] = "c\baD\u000eTs\u0014*\u0005`Ah\u0003uX\tMQ\ruH\r+cYh\r\u0003\u0016h\u0000|Y`";
        objectArray[126] = "j \u0005?I\u0010v}\u001f?*\u0019t(\fT\u0013K#M\ti\u001a\u0012v3\u001exQO\u0013";
        objectArray[127] = "`Q\u001e`\bi9F\u0001\"4\u037a]VG \fa`]\u001e4X";
        objectArray[128] = "0s\t\u0013O4!(\u0005[$`%l\u0017LHRq!J\u0011\u0019\u00058}\u0017UI?%zKW$iuiOH\u0019b,}\u001b+";
        objectArray[129] = "\u007fK/\u000e~{/\u0011<\u0012\u0018d|\u00115\fu_\u007ft\"\u001fx`|N?\u0018$b\u0011\u0018o\u000b },\u00136\u001ft\u001e";
        objectArray[130] = "&&J\u0006BP2mI\u0002yN-j\u0012\u0005\u0015|})BYy\u0012.n\u0017\r\u001b\u0010+.\u001d\u001ay\u0012*oBZ\u001dE>sCZy\u0012*oBZ\u001dE>sCZyAxy\u0012Y\u000b[%&\u0018b";
        objectArray[131] = "#v\u0006f/\u000fza\u0019$\u0013\u001f\u001e$R>~Yww\u0000.q\u001a";
        objectArray[132] = "o.\ff\u0018H69\u0013$$\u0117Rx\u0015/\u001eX=y\u0006n\u0019";
        objectArray[133] = "k\u001av'6y+D'61A7\u0012492-\u0005Cpco|R\u0015ue,$,\u0019u\"lA>B1a6|5\u001b%5U";
        objectArray[134] = "C.\u000f9i\u0006\u0005x\u0016f.k\u0016{\n@x\u0017\u0003w\u0006^m\u0002\u0012uv?)\u001aDz\u0013c/W\u001b|v";
        objectArray[135] = "\u007f_z7\u0013NoC1v}OzWw+:_\u0013_7?ER.Tn+\u00111\u007f_z7\u0013NoC1v}";
        objectArray[136] = "SXOq 4\nOP3\u001c\u03b5n\u000eV8&$\u0001\u000fEy!";
        objectArray[137] = "Z9\u001c\u0018'?\u0003.\u0003Z\u001b\u04fegkH@vi\u000e8\u001aPy*";
        objectArray[138] = "7mJ\u000f%p<<@\u0015\u0019/j{@\bu\u001d>:\u001fQ(Jk:YWzw`cM\u0003\u0019";
        objectArray[139] = "];@r'w]x[jFfA5qp;oOI@j:0^7T-4y,";
        objectArray[140] = "\"R\u0004bx {E\u001b D\u0258\u001f\u0000Q!/rcS\u0006`65";
        objectArray[141] = "S3\r]p}\n$\u0012\u001fL\u0205n(S\u000e4/\bi\u0005\tL,T1\n\u001csz\u0012e\u0016d&.\u00018R\u0016<s^2i";
        objectArray[142] = "2v9!Q'9'3;mxo`3&\u0001J;!l~T\u001dn!*y\u000e ex>-m";
        objectArray[143] = "\u0010\frO1TI\u0013nD2kL\u0002rN1\u0007~T6\u0010lR)\u001e7^=\u0015\u0013^vN1kCWaNm\u0019Y\n>DV";
        objectArray[144] = "?iO5-q 5\u001ddHw-.\u00112$E{bKdt\u0012y4\u000162|{6\u001c8w\u0012";
        objectArray[145] = "Ua(Z;\u001f[1'YBMS'|W>#Ua(Z;\u001f[1'YB\u001aI3kSs_\td!\u000eBB\bl}G~LXc~>";
        objectArray[146] = "zo\u0013\f\u000e\u0011=l^VK}&;RV\u0016\u0011\u0014l\u0011\u0007AFC<\u0013\n\b\u0018=0\u0013MH}";
        objectArray[147] = "\u000f\thp'\u0019\\^)i`eMUnE\u007f\u001eWRs\u007f\u007f\u0019G8+wrYO\u0002tbr\u0005\b8+*d\u000e\u000fDx}%\u0017H8";
        objectArray[148] = "TY@25?\u000b\f\t)%\u0003\u03a5cAxss\u0013_\u001e-:h\u0003";
        objectArray[149] = "zRF\u0000\u001d,3\u0001LG\u0005B\f6coo{}\u0000\u0014L\u00012.\nST";
        objectArray[150] = "~\u001d\u0003#\u0001Q.\u001cSp\u0007m\u0003&-\u001d+$\u001b,5\u0004 7\u0002(>J^\u00155\u0013\u0003.\u0019\u00036\u0002\u0004";
        objectArray[151] = "'\u001au\u0003o\u0019\"\nx\u0003yap\u0019v\u001c\tXf\u0006!I8\u0001%\u0004jF\tXg\u0007k\u001fq]w\nk\t\t";
        objectArray[152] = "~\u001a`0\u000b\u0007t\u0004\u007fp0A-\u0019p&K?x\u0018\u007f/B\u000e$Fru0";
        objectArray[153] = "[ Bj\r;\u00027](1\u0262f9W1\u0001:\u001euK3\u000b";
        objectArray[154] = "w\u001b\u0016\u001c$Yf@\u001aTO\rb\u0004\bC#?6BQ\u0015pha\u0006\u0004F~P`\u0001Y\u0014O";
        objectArray[155] = "\u0011cOC/`G%\u001b_W:F%FG;\b\u0011g\u001c\u0018k_Od\u001aBi9Fg\u0018BW";
        objectArray[156] = "\u0007O\nS6\u000e\u0004R\u000b\u0016F\u001e\u0012T=F:\u0018\u007fQ\u001c^z\u0012\u001dMADzq";
        objectArray[157] = "\u0006^:\u0007\u001dvV\u0004)\u001b{r\u0014\f=\u0012\u0007t\u0012a~\u0017\tu\u0003\u0000 \u0015\u001c+Wa";
        objectArray[158] = "\u0013D.\"vvMF;|\"\u0017LE,8\u001d(@A.?ahML D";
        objectArray[159] = "S]-C2\u0006\u0014K.R5b\u0004B%T:\u001ej\u001c&U)\u0004\u0012\u00196X)\u0012jDc\u00007\u001bVJ3\u000f4b";
        objectArray[160] = "b\u001a&s)\u0012;\r91\u0015\u0551_L?:/\u00020M,{(";
        objectArray[161] = "fQSeE$4\u0013\u0014h\u0017F%\u0001\u0007hU:2\u00163dR:>\n\u0007r.\u007faV\rj^#%\u0014V7.,g\u0003\b2\\6:\\\u0002\t";
        objectArray[162] = "F\r)Y.!BW>S\u0016f]@:+xcPPf\u0013yd\r\u0002W";
        objectArray[163] = "6{Dz\trhyQ$]\u0013o~MZ\u000fcs\u0017Z!\u001b+l*Qx\u000f\u007f\u000f";
        objectArray[164] = "8_K\u000b\u0013Nq\fAL\u000b K%zxa\u0019?\r\u0019G\u000fPl\u0007^_";
        objectArray[165] = "Pee0x.\u00196ow`@3\u0016E\u000e3~\u0005e{`z-\u000f\"c";
        objectArray[166] = "QZ;\u0012QAA\u0017o\"Z@DK6Nh\u001d\u0003\u0011i\"O\u0017RShD\u000eAU+k\u0018VN@\u0014=^\u0002R8";
        objectArray[167] = "X&&Q\u0015z\u0019p!)IqT|+E{%\u0010$}\u0012,&Oq7\u0012\u0014,Qnw)\\&BduO\u001dpE\u001c";
        objectArray[168] = "OVlb]/\u001b\u0016am3\u02abu\u0011bf]+KF{;_\u0013";
        objectArray[169] = "H\u007fJOk@\u001dnZJ7{\u000f\u007fAXb<\u001f\u0016\u001cOvKIrK[jJI\u0016\u001cL`\u0011\u0015-I]p\u0014I\u0016";
        objectArray[170] = "'_\u001f\fOA~H\u0000Ns\u0278\u001aU\u0007W\u0012\u0013f]\u0000D\u0017";
        objectArray[171] = "L)\u0014X\u0010*I8W\\\u001e\u0014\u0018)\u0012A\u0005\u0014\u0014oYB\u0006(\u001a?VA\u007f-\b=\u001aKNhHjP\u0016\u007f~M<\b\u001d\rd\u0010c\u0002&";
        objectArray[172] = "@F\n.\u0006*]VYvk.QQs*\u0002-QA71\u0000|_@\\,\u0010/\u0007-";
        objectArray[173] = "d\u000f*?*,%G#:\"O7\u0013u<tOgFk`~*;@&?xO7Fu=)=-\u001b*7\u0012";
        objectArray[174] = "w6\\bh'3n]*{\u0018+:\\pwt\u0019n\u0019+()N'\u001azh!(fL}\u0010";
        objectArray[175] = "S\u0004\u0007ZmE\n\u0013\u0018\u0018QGn^S\u000f1K\u0000\u0016\u0004\u0006:.__\u000f\u00034@\u0017\b\u0006\bQ";
        objectArray[176] = "|\u0015{\u0013\u001e?,Oh\u000fx1vGo\u0015x0*EfT\n*w\u001alo";
        objectArray[177] = "A\u0001\u0011E#\u0001\u0012\u0003\\D:8\u001d\u0003\u001c_>T/RY\u0000d\u0003xQ\nV+C\u0004\u0011\u0007[%8";
        objectArray[178] = "\u0015\no/?Z^\u0014`1>0C\u0007a\u0006%MJ\tfM|^\u0015P%2<\nH\u0011lM";
        objectArray[179] = "\u0011CMJu\u0013B_\u0003\u0018\t\u0012\u001bCW\u0017^ED\u001f\u000b{0\u001dK\u0013\f\u00142\u0015\u0014H\u0002";
        objectArray[180] = "xF\u0004O4i'D\fM*\u0002&\u0000\u000bM*k%z\tR `pB\bU}2A";
        objectArray[181] = "\u0006\n\f[b<YL\u0003\f,CP\u001d\u001do19A\u001d\u001bu\u0004C^LPP%\u007fP\u001c_S\\";
        objectArray[182] = "\u0012A^K\u0017aKO\u001fF\u0012\u001fWPHF\fgBPLF\u001cn+\u0013\u001fLImEZLF\u000eu+D_L\u0015.\u0013EX\u0011G\u001f\u0012\u0014M\u001e\u0005q[GGY\u001d\u001f";
        objectArray[183] = "3V@f\u000eYlW\f&3]-\u0011YzH0k\u0006YlHL+\u000bTb3\\i\u0015\b}\u000eW0\u0001\\\u001e";
        objectArray[184] = "\n\fb\u0010\u0017\u0019\b\u0004=K\u0019vV\u0000/MO\u001adQi\u0010\u0010M3T<\\R\f\n\u0007>\u0011S\u00153";
        objectArray[185] = "/l\u001e6\u0012Yn$\u00173\u001a:zgG+r^\u007f{CT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0010]{f\u0015l\u001aCd&.8\u0017C.~\u00133NWz\u001dBiS\u0002u I0GV\u0016sP8H\u000b.rWe\u001a:|%A4\u0011Hfx\u001e>*";
        objectArray[186] = "c:G\u0010\u001d\u0006kb\u0016\u0015~\u000egzMM\u0012<:=\u0017\u001a~\u0005tjO\u001bF\u0004s7\u001d*";
        objectArray[187] = "AhVPv*\u0000>Q(*!M2[D\u0018u\th\u0002\u0014O\"O>^\u0019w#Hc\f(";
        objectArray[188] = "\u000b;~&=\u0013\u0003<m#\u0004\n\t+}=\u007fo\u0006ze\u007fgR\r#q+\u0004";
        objectArray[189] = "FO \"~M\u0007\u0007)'v.\u0012X|@,\u0016\u0010^+26KOT\u0010";
        objectArray[190] = "d\u0014W)VR%F\u0018{\tn#F\fdU)3/\u0006gT\fl\u0017\u0007`\t^]\u0016S&\b\u0000aW\u0001iZ_]";
        objectArray[191] = "F%kZsD\u001f2t\u0018O\u0546{w4\u0001-A\u0019%1\frR";
        objectArray[192] = "\u0000+B/YW\\(J/>\u0003S=$(Z\u0011SAE+W\u001eE=\u0005&Z\u0010>";
        objectArray[193] = "\u000f3oz~a\u000b~lnFw\u0001r\u0006p{aTm;{\"u\u0000\u000e";
        objectArray[194] = "_f3OzO\u0000d;Md$8\u001d\u0011`\u0002\u001dZ93TiBX11J";
        objectArray[195] = "?\f%\u0006JK7Tt\u0003)H7]+P~\u0017o\u0000v<GX:R~\u0004F_g\u0000";
        objectArray[196] = "2=am\bln< ?X\u0015d2dVX~h2d\u000e\bvrd|eZns` \u000e";
        objectArray[197] = ";6k5\u001c\nh*%g`\u000b16qh7\\nk*\u0004\t\u0014:k{h\u0019Yn";
        objectArray[198] = "B^d![Y\u001bI{cg\u0254\u007f\f;z\u0005\\\u001d^>wZO";
        objectArray[199] = "#\u0018B\u007f\u0011?cL\u001f>X@{\n\u0016?@<}\f{|E2|\u001d\u001a\"G'\"I{";
        objectArray[200] = "aoZhq\u00068xE*M\u0573\\9C!w\u001638P`p";
        objectArray[201] = "dl\"?\u001b\u0017-?(x\u0003y\u0012\b\u0003L/ydl\"?\u001b\u0017-?(x\u0003";
        objectArray[202] = "zEp6\u0015wgUj+dsh[k!\u0018d\u007flp=\u000fd~Og7d0:U4#\u001elz\tu:dc=[ja\u0016y`\u0004`Z";
        objectArray[203] = "\u001a0B%7M\u00123V,J\rW\"y+\u0003\u001fQ3^9JJ@7J>6\nM:DEu\u001fC,C95\u0012N\"8z \u001cX%D:-\u0011V^";
        objectArray[204] = "VA\u00068\u0002|\t\u0014O#\u0012@\u01f3{\u0007w\u001bzTF\u00034\u0005<\u0013{";
        objectArray[205] = "Ph<^\u007f\u0002\u0016>%\u00018o\u0005=98j\t\u0006=?\u000f}oS!u\u0000?\f\u0012i|\u00057o";
        objectArray[206] = "ABY@\u001f,\u0018UF\u0002#\u01e4|\u0010\f\u0003H~\u0000C[BQ9";
        objectArray[207] = "y\u0013\fX7z)I\u001fDQv{@q\u001b;veW\r[6{k,\u001d\u0019('t\u0011\u0016@<s\u0017";
        objectArray[208] = "\u0017@ \u0007wq\u000bX&@\u0017/\u0012I(\u0013@xK\u001dvC\u0017%N\u0018.Aq,M\u001a.";
        objectArray[209] = "$a/iv\u0017.\u007f0)MA\u007fk&~\u001a\u0016'>y)M\u0015yk9)u\u001fgty";
        objectArray[210] = "g*\u00173p >=\bqL\u054cZ$\u0012c0u:1\u000fiwK";
        objectArray[211] = "a{o\u0002\u001e]18v\b'^c9O\tA_o*\\\u0007[Q\u000e%n\u0004E_l+{\u0010M1";
        objectArray[212] = "\u0018\u00116MM@\u0005\u0001,P<\u014dg\u001fw\u001f\\[\u0004\u0000+M\r>\u0017\r,_Q\u0004\n\np]<O^\u0010'_\u0006\u000f\u001f\u0000+!V\u0006\b\u0000wSL[W\nL";
        objectArray[213] = "z\u0007tD\u0013'r\u0004`Mnp'\u0015\u000e\u001b\u0004v8\u0012r[\t{6i1N\u0007m1\u0015qC\ncJ";
        objectArray[214] = "(]vZ{QqJi\u0018G\u01d9\u0015\u0006|\u0019'G-\u000e\u007f\r.";
        objectArray[215] = ".\u001av\n\rW~\u001b&Y\u000bkh\u001cv\u001f\u00060k\u001cv\u0005\u00047p(v\u0007\u0006kv\u001au\u0002R\u0017~\u001df\u0007k\n+Ws\u001aW\u0004{Xpc\u0007Vn^t^\f\u000fz\n\u0017\u000fV\u0012/\u0005*\u0004\u000f\u0006{f}[\u0004\u000b,\u0014g\u0006[\u0001\u0017";
        objectArray[216] = "mz=\f\u0017\u007f}7i<\u001c~xk0P.);:g\u0007yy97.Y\u0007u9pn<";
        objectArray[217] = "\u0003Wp2mIZ@opQ\u0438>R+v-D[\u0002qe1";
        objectArray[218] = ".KM\t\u0005=:\fC@w&9MQW\u001b\u0014m\u000b\t\bKC=\r[\n\u0014.5U\n\u000fw";
        objectArray[219] = "d\u0012,Lq\u0018pU\"\u0005\u0003\u0003s\u00140\u0012o1%QnM9fp\u0016<\u00172^q\u0011aE\u0003\b`\u00042D;\tgY`u";
        objectArray[220] = "jdn\"'nbgz+Z==lh+;0!Iy3Zi0cf9&)=nhB6k#2w\u007f=27f\u0014";
        objectArray[221] = "yBF\u0006\u007f?m\tE\u0002D*~\u001f\u001a\u000e\u0013z'KDb*:s\u0010OZ+=.B";
        objectArray[222] = "c6qyUr'np1FM?:qkJ!\rn40\u0015}Zm7bN5e;q6RM";
        objectArray[223] = "F.YygV\u0013?I|;m\u0011#Qz\u007f3\u0016#K~\u0003T\u0015>\u0006+g\u0003\u0001\"\u0007+\u0003";
        objectArray[224] = "\u0007Q\b9eS\u0013\u0016\u0006p\u0017H\u0010W\u0014g{zD\u0011N8/-D\u0012I:hA\u0003\u0011\u0004`--";
        objectArray[225] = "W>JpG\n\u0007dYl!\u000eBLRt]\u001e9m\nu\u0019\f\u0004fSaMo";
        objectArray[226] = "k\u001b\u000f[\u0017\f9\u001a\u0019\u0002\u000b1=\b\u000bg\u0006K.\u0004\u001e[3P9\u0006\f?V[+UO[\u0001O7TO?";
        objectArray[227] = "\u001bU#\u0017}\nDToW@;5+\u001e3\u001c.|\bi\u001f8^\u0015WhSx";
        objectArray[228] = "\u0014\u0007MmWp\u0013\u0012Mt*s\u001e\u0014\bvPd5\n\u0013QWm\u0017mJ}C{\b\u0011\npNusR\u001f~Xr\u000f\u0012\u0012sV\t";
        objectArray[229] = "b@\u0010\\N^1\\^\u000e2_h@\n\u0001e\b6\u0017RmT\u00011IU\u0016@J2M";
        objectArray[230] = "/R+)r\u0019vE4kN\u04d4\u0012\u00042`t\t}\u0005!!s";
        objectArray[231] = "k\u000bL\u0000\u0004H=M\u0018\u001c|\u0012<ME\u0004\u0010 k\u000f\u001fYCwa[O\u0003@Mj\nE\u0019|";
        objectArray[232] = "L6A\u0003\u0004K\u0015!^A8\u0384q4\u0019P\u0002C\u001c<A\u0001\u0007 \u001beJZ\u0003R\u00018\u0015P8";
        objectArray[233] = "d)_\u0006\r$=j]M\u0002\u0015;6E6\u0004m8a\n\u0007].:*\u00056";
        objectArray[234] = "lHU\"LJ;V\t}L!0S\u001aA\u001eS'\u0004\b|^OmCZA\u001eS'\u0004\b|^OmCZA\u001eS'\u0004\b|^OmCZA";
        objectArray[235] = "R@;:\u0004.F\u00075sv5EF'd\u001a\u0007\u0011\u0000\u007f;HPT\u0001#?L;Z\\?cv";
        objectArray[236] = "\"Q]\u0003,\u0007{FBA\u0010\u0431\u001f@\u0006DbT#D\\Sh";
        objectArray[237] = "\u0011zN$7^\fj\u001d|ZX\u0014l\u001a#!5R{\u001a5!I\u0012v\u0017;ZYPhK$gR\t|\u001fG";
        objectArray[238] = "W8'\u001eH\n\u0016jhL\u00176\u000fedpOR\u0013n\u0018@XZ\f2 A_\u0007^\u0003";
        objectArray[239] = "\u00041ch\b<[wl?FC\u0456K7}[,\u00034h;T{M";
        objectArray[240] = "\u0017N1I\u0005 \\P>W\u0004JAC?n\u001e,\u007f.-U\u0013(\u001f\u0016,RNz.";
        objectArray[241] = "\u001ag\u0012\\XZ\u0012?CY;R\u001e'\u0018\u0001W`C`BX;Y\r7\u001aW\u0003X\njHf";
        objectArray[242] = "[yJc\u001a[G$PcyREqC\b@\u0000\u0013\u0014C<\u0007\u0001I%Rg\u000bI\"";
        objectArray[243] = "\u0015\u001a7t @\u0002\u000b|)E[\u0005\fgs)iRI8/t>\u0015\u0016g\u007f$SY\u000fa}ETP\u001fg/7N\r@m\u0014";
        objectArray[244] = "$A2\n\fp9QaRa]\u0015vO$;\u001b$A2\n\fp9QaR";
        objectArray[245] = "`\u0005\r\u0014qs0_\u001e\b\u0017}i\\\f\u0001vpu:O\u0002~duF\u000f\u000fsj\u000eVM\u0011/u3]\u0014\u0005{\u0016";
        objectArray[246] = "k#4a\u0000\fn(-}\u007f\u001fx&\u0000q\u0002\u0016v\u0002,j\u007f\u0019)0qr\u0012\u0011qat\u0011";
        objectArray[247] = "%Sw\u001c]Y1\u0018t\u0018fG.\u001f/\u001f\nuxZsGX\"*_%B\u0005O\"\u0007tGf";
        objectArray[248] = "\u0001w[*&X\u001cg\brK~;Pf5 \u000e\u001eq\r(0]F";
        objectArray[249] = "K\u0002`\u0018\u000b>OA~^L\u0003\bPhCK\u007f\u001fGIC]g\u001e=8HYq\tAxET\u007fr\\;\u0013TzNRk\u001cW\u0003K\fk\u0012@y\u000b@zPM\u0003\u0018\u0005hB\u000bq\u0002X7H0";
        objectArray[250] = "RtYr4J\u0000 ^};,\u0005z\b|&{R'[\"u,Ru\u001d}%NPp]w2";
        objectArray[251] = "Mt-8\n,\u0014c2z6&p`r?V\"\u0013\u007f.m\u0007G\u001c\"09Uz\u0017{$m6+Mfqb\u000b \u0014r%\u0001";
        objectArray[252] = "OGHBgJ\u0006\u0014B\u0005\u007f$\u0019\u0014X&Znv\u0017Z\u0010w\u0015N\u0016]M%$";
        objectArray[253] = "bn-M~S;y2\u000fB\u00cf_84\u0004xC09'E\u007f";
        objectArray[254] = "s\u0011h1-ulHlsF(\u0011\u0011ny\"}-\u001f>v!\u0004pLc,?8~\u001cl/F";
        objectArray[255] = "$&_^1\u0019{$W\\/rpcAT-\t\u001d%VT;\tae[Y5rq'E\u0005*Oz~QQI";
        objectArray[256] = "2y\u0002D\u0018f&2\u0001@#x95ZGOJnr\u0001\u0019\u0013\u001dm;H\u001eA -'\u0002Y\u0013\u001d";
        objectArray[257] = "b@\u001f5&JcO\u00046$/\u0004m5K\u0003/b@\u001f5&JcO\u00046$";
        objectArray[258] = "\u001f\u00075\u0018\\t\u0003\u001f3_<*\u001a\u000e=\fk~DZcX< F_;^Z)E];";
        objectArray[259] = "(4_Q0:q#@\u0013\f\u0201\u0015>G\nmhi6@\u0019h";
        objectArray[260] = "o_\\\u000b9Ek\u0005K\u0001\u0001\u0018i\rX\u0010}\u001eo`\u001b\u001cp\tw\u0011\u0013\t{\u0003x`";
        objectArray[261] = "mzj?+\"4mu}\u0017\u01bcPc\u007fd'#(/cf-";
        objectArray[262] = "g0Q\u001cq\u000fxl\u0003M\u0014\tuw\u000f\u001bx;!1UB)l!3T\u0004)Tv`\u0012Mvl";
        objectArray[263] = "6)\u0018e~\u0001e7\u0007|=~w.\u001bbz~nhK`\u007fB`8Dc\u0006\u00147;\u001a?t\u000ejd\u0010\u0004";
        objectArray[264] = "\raV3y}L)_6q\u001eO}\u001a\u0015 xYO\u0007==~4)\f(q&P~\u00184p&4z^>!%F`\u0003a+\u001e";
        objectArray[265] = "\u0018\u001e\u0016\u0007zwEP\bS\u001b{\u001e!\u001f\u0007e/\tNL\u001b+}";
        objectArray[266] = "_S\u001e$*}\u0000RRd\u0017Py03\u001d[C}.2\u001dPR8\u000eT,o)QQU`/";
        Object[] objectArray2 = objectArray;
        objectArray[267] = "h8]l\u000687:Un\u0018S\u001aYeS9\u0016Q=\u0002l\u001d+:b\u0000d\u001f5";
    }

    private static Class calcClass_791(long l, long l2) {
        Class<?> clazz = null;
        int n = NewChunks.calcInt_1095(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NewChunks.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2373(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2374(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2375(long l, long l2) {
        int n = NewChunks.calcInt_1095(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = NewChunks.calcClass_791(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NewChunks.calcClass_791(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NewChunks.calcField_2373(clazz3, string2, clazz2)) != null) {
                    NewChunks.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NewChunks.calcField_2374(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NewChunks.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NewChunks.calcClass_791(742813477970321L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2373(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2374(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2375(long l, long l2) {
        int n = NewChunks.calcInt_1095(l, l2);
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
                clazz3 = NewChunks.calcClass_791(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NewChunks.calcClass_791(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NewChunks.calcMethod_2373(clazz, string, clazz2, n2, classArray2)) != null) {
                        NewChunks.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NewChunks.calcClass_791(742813477970321L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NewChunks.calcMethod_2374(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NewChunks.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NewChunks.calcClass_791(742813477970321L, 0L);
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

    private static MethodHandle calcMethodHandle_791(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'd' || c == '\u00f0' || c == 'r' || c == '\u00e6') {
                field = NewChunks.calcField_2375(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NewChunks.calcMethod_2375(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1101(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NewChunks.calcMethodHandle_791(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1255(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NewChunks.class, "calcObject_1100", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NewChunks.class, "calcInt_1094", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NewChunks.class, "calcObject_1101", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

