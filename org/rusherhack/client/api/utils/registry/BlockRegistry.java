/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.registry;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BlockRegistry {
    public static final HashMap<String[], Block[]> WILD_CARDS;
    public static final Map<String, Block> BLOCKS;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    public static Block[] findBlocks(String var0) {
        block13: {
            block12: {
                var1_1 = BlockRegistry.longValue ^ 5501762499697L;
                var3_2 = BlockRegistry.getString_1();
                var11_4 = var5_3 = var0;
                v0 = var5_3 = var11_4.toLowerCase();
                8700550694402222659L ^ var1_1;
                var14_5 = "D\u0018G\u0014J\u0003H\u0017]K";
                v1 = "minecraft:";
                if (var3_2 == null) break block12;
                var17_7 = v0;
                var18_6 = v1;
                if (!var17_7.startsWith(var18_6)) break block13;
                v0 = var5_3;
                2757118079192634235L ^ var1_1;
                var24_8 = "[\u001bX\u0017U\u0000W\u0014BH";
                v1 = "minecraft:";
            }
            var30_9 = v1;
            var34_10 = var30_9.length();
            var33_11 = v0;
            var5_3 = var33_11.substring(var34_10);
        }
        var4_12 = new HashSet<Block>();
        var37_13 = BlockRegistry.BLOCKS;
        var40_14 = var37_13.entrySet();
        var0 = var40_14.iterator();
        while (((Iterator)(var43_19 = var0)).hasNext()) {
            var46_20 = var0;
            var49_21 = var6_17 = (Map.Entry<String[], Block[]>)((Iterator)var46_20).next();
            var7_18 = (String[])var49_21.getKey();
            var53_23 = var5_3;
            var52_22 = var7_18;
            v2 = var52_22.contains(var53_23);
            if (var3_2 != null) {
                if (var3_2 != null) {
                    if (!v2) continue;
                    var62_24 = var6_17;
                    var66_16 = (Block)var62_24.getValue();
                    var65_15 = var4_12;
                    var65_15.add(var66_16);
                }
                if (var3_2 != null) continue;
                Setting.setBool_49(Setting.isEnabled_2550() == false);
                break;
            }
            ** GOTO lbl57
        }
        var72_25 = BlockRegistry.WILD_CARDS;
        var75_26 = var72_25.entrySet();
        var0 = var75_26.iterator();
        block1: while (true) {
            var78_30 = var0;
            v2 = var78_30.hasNext();
            block2: while (v2) {
                var81_31 = var0;
                var84_32 = var6_17 = var81_31.next();
                var7_18 = var84_32.getKey();
                var8_27 = var7_18.length;
                v3 = 3 & 4;
                block3: while (true) {
                    v4 = var9_28 = v3;
                    while (true) {
                        if (v4 >= var8_27) continue block1;
                        var88_34 = var10_29 = var7_18[var9_28];
                        var87_33 = var5_3;
                        v3 = (int)var87_33.contains(var88_34);
                        if (var3_2 == null) continue block3;
                        if (var3_2 == null) continue block2;
                        if (var3_2 == null) continue;
                        if (v3 != 0) {
                            var94_35 = var6_17;
                            var97_36 = var94_35.getValue();
                            var101_38 = Arrays.asList((Object[])var97_36);
                            var100_37 = var4_12;
                            ((Set)var100_37).addAll((Collection)var101_38);
                        }
                        v4 = ++var9_28;
                    }
                    break;
                }
            }
            break;
        }
        var108_39 = new Block[2 & 5];
        var107_40 = var4_12;
        return (Block[])var107_40.toArray((Object[])var108_39);
    }

    public static String getID(Block class_22482) {
        long l = longValue ^ 0x4313636A4D86L;
        Block class_22483 = class_22482;
        DefaultedRegistry class_79222 = BuiltInRegistries.BLOCK;
        Identifier class_29602 = class_79222.method_10221((Object)class_22483);
        return class_29602.method_12832();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block32: {
            block31: {
                BlockRegistry.longValue = VectorUtil.calcUtil3_2(6093374070246374952L, 2076182416829697735L, MethodHandles.lookup().lookupClass()).calcLong_10(44055687874078L);
                var9 = BlockRegistry.longValue ^ 131115465008303L;
                BlockRegistry.listOfObject = new Object[67];
                BlockRegistry.listOfString_2 = new String[67];
                BlockRegistry.doVoid_194();
                BlockRegistry.map = new HashMap<K, V>(13);
                var27_1 = "zkaVFc";
                BlockRegistry.setString(var27_1);
                var0_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var9 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_4 = new String[34];
                var5_5 = 0;
                var4_6 = "\u00f9\u0095\u009bn\u00f5\u00fc\u00ea\u009e\u0093kjG\u00eb\u00c6\u0092x \u00ad\u0001\u0098\u00fb\u00a5\\\u0005\u00f3`\u00d8\u001d\r@\u008d\u00e7\u0085\u0081\u0087\u00ccu\u001bC\u009b\u00ae\u00a3\u00f939=:\u00f1\u00e1\u0010\u008e\u00be\u00a3\u00ee\u00ed\u0007(U\u00f5e\u009bN\u00eb>nl \u00cd\u00c9\bSe\u00df\u00af\u00dcR\u00c4\u00abbqT\u00d93\u0090#\u000e\b(D\u0010@+\u0002\u00c1\u00cd&,\u001a\u00a6\u0010\u00d9\u00a8\u008e\u00f6,>\u009c\u00a63\u00bf\u009f\u00dd\u00e82\u00ac3 r^\u0095\u0085\u00aa>\u00fey\u00a4\u009d\u00ea\u00afYM\u0017E4\u00bd\u00faH\u0083|d\u00cc\u00b3\u00c0\u00ff\u00cc=\u00fb\u009b\u00e3\u0018o\u0010\u0080\u0015\u0094M6\u0093\u00fdi\u0086\u00ae\u0006\u008fg\u00ae\u00cd\u0015 \u0084^\u0003\u009e\u0015\u0010\u00a9C\u0017Oz\u00cf\u0010\u0093\u0080\u00c6\u00c3\u00bd|.\u00c3\u0090\u0010\u00c2\u00dc\u00af\u008a\u00e5\u00df\u00ca|\u00fe\u0016O[]\u001fzY ^\u009f\u00dd\u00f6U\u0018\u001f\u008db\u00bcc\u00b4\u00e7\u00d8\u00f6;\u00da\u0018\u00ad\u00bfqr\u009aK \u00cf\u0090\u00d1(\u0014\u00ae`\u0010\u0002\u00aaV\t`;\u00af\u00f6\nj\u00a7_g)2\u00c2\u0010O\u00f0Q\u00a5\u0083\u0091BY\u00d4|\u00bd.o\u00a7\u00cf\u00a2\u0010RT\u0084c\u00d7\u0004\u00feQ\u009c(\u00985\u00d8\u009d8-\u0010[H\u00c2K\u00d6\u00fd\u00e8k\u00cd\u00a5\u00f0;\u00cah\u00f5\u0017\u0018\u007f\u008dj\u00ff\u00df\u00c0\u00bdl1\u00b5\u001d\u0085wN\u00bbh\u0006\u00b1\u001b\u00dc~\u009d\u00f5\u00fc\u0010(\u0017\u00f0B\u00b0\u00ec\u00c7\u00cb\u00b0\u0090\u00ae\u00f9!\u00d8\u00a3\u00c7\u0010|H8\u00cfo\u00e0\u0091$\u00faO\u008c\u00f2\u009a\u00eb\u00a8N\u0010\u00d7\u0018,Xb\u00e6\u00d3(\u00b6\u00f5\u00e2\u00d7\u0012\u00ff\u00bb*\u0018\"\u00e2\u00a6C\u00a7\u0013\u008b\u00c4j\u0012\u00fb\u00ac\u001b\u00d2\u008a\u001b\u00cb3\u00ba\u0015\u009d\u0017\u00f3Y W\u0085\u00b1@\u00fd\u009e\u0093Pg\u00f1r\u0092\u008b\u00caJ\u00e6\u00abm\u0090\u00c4\b-Z\u00a7\u00d3\u00dbv$U\u00d8_\u00b1 -3\u00d5\u008b\u007f\u0003\u00b5;\u00b2\u00cd\u00a7\u00a2CI/\u009a\u00c7zYrg\u0086|\u00ae\"\u008e\u008fu\u00edT&\u00db \u00d8\u00de\u00eb\u00eeQ=\u00fc\u000bc\u00af\u00f4RA\u0007T\u0011\u0017c5O\u00df)P\u001a\u001d\u00db\u00ae\u00b2\u00e9\u00a8\u0019,\u0018G\u00f8\r\u008a\u00f4b'\u009f0*u\u00cf\u00e7\u0011\u00a77\u00f1\u00a6\u0095\u00dc>\u00fc\u00d4\u00ca\u0010\u0084\u0013%D\u0085\u00de*\u00fd#L\u000b% 0\u0007\u00ed \u00ba=S\u00a6\u00bc\u00e7\nC\u00bf\u007f\u0001\u0010\u0094\u00b8\u0099\u00a0\r\u009a\u00f4\u00c2\u001b\u0019\u0006+\t\u00b2\u008e\f?\u00a3\u0094u \u00c9\u001dE\u00b7\u008cq\u0090\u00aaf\u00ca&\u0004\u00e8\u0083\u000f\u0080q\u00aaY\u00f1\u009d\u00fa\u00e5\u0013\u00bd\u00aaX\u00e1!\u000e\u00b9\u007f\u0010\u0087\u00cf\u00c2\u00cdi#\u00d8X\u00e5\u0002\u00aa&\u0013\u00b3\u00acI\u0010\u009a\u009e\u008d\u0011\u00dfL\u00d8\u00fdn\u001d\u001b9\u0016\u0080\u00f5\u00fe\u0010b\u000e[@\u00cdc\u000fN\u0088\u0094\u00da1\u0084\u0093\u00dd\b\u0010H\u00e6A\u0019{:\u00e8\u0092\u00e9Ua\u0006Q\u00d3\u0088\u0099\u0010\u00a0\u007f\u00ed\u009e\u00c0e\u009b-,1\u0017\u0006\u00c5S\u00adw\u0010W\u0090`\u0004\u00f9\u009a\u00cd\u0015P\u00a6\u00e1\u00c0;I\u00b0\u00eb";
                var6_7 = "\u00f9\u0095\u009bn\u00f5\u00fc\u00ea\u009e\u0093kjG\u00eb\u00c6\u0092x \u00ad\u0001\u0098\u00fb\u00a5\\\u0005\u00f3`\u00d8\u001d\r@\u008d\u00e7\u0085\u0081\u0087\u00ccu\u001bC\u009b\u00ae\u00a3\u00f939=:\u00f1\u00e1\u0010\u008e\u00be\u00a3\u00ee\u00ed\u0007(U\u00f5e\u009bN\u00eb>nl \u00cd\u00c9\bSe\u00df\u00af\u00dcR\u00c4\u00abbqT\u00d93\u0090#\u000e\b(D\u0010@+\u0002\u00c1\u00cd&,\u001a\u00a6\u0010\u00d9\u00a8\u008e\u00f6,>\u009c\u00a63\u00bf\u009f\u00dd\u00e82\u00ac3 r^\u0095\u0085\u00aa>\u00fey\u00a4\u009d\u00ea\u00afYM\u0017E4\u00bd\u00faH\u0083|d\u00cc\u00b3\u00c0\u00ff\u00cc=\u00fb\u009b\u00e3\u0018o\u0010\u0080\u0015\u0094M6\u0093\u00fdi\u0086\u00ae\u0006\u008fg\u00ae\u00cd\u0015 \u0084^\u0003\u009e\u0015\u0010\u00a9C\u0017Oz\u00cf\u0010\u0093\u0080\u00c6\u00c3\u00bd|.\u00c3\u0090\u0010\u00c2\u00dc\u00af\u008a\u00e5\u00df\u00ca|\u00fe\u0016O[]\u001fzY ^\u009f\u00dd\u00f6U\u0018\u001f\u008db\u00bcc\u00b4\u00e7\u00d8\u00f6;\u00da\u0018\u00ad\u00bfqr\u009aK \u00cf\u0090\u00d1(\u0014\u00ae`\u0010\u0002\u00aaV\t`;\u00af\u00f6\nj\u00a7_g)2\u00c2\u0010O\u00f0Q\u00a5\u0083\u0091BY\u00d4|\u00bd.o\u00a7\u00cf\u00a2\u0010RT\u0084c\u00d7\u0004\u00feQ\u009c(\u00985\u00d8\u009d8-\u0010[H\u00c2K\u00d6\u00fd\u00e8k\u00cd\u00a5\u00f0;\u00cah\u00f5\u0017\u0018\u007f\u008dj\u00ff\u00df\u00c0\u00bdl1\u00b5\u001d\u0085wN\u00bbh\u0006\u00b1\u001b\u00dc~\u009d\u00f5\u00fc\u0010(\u0017\u00f0B\u00b0\u00ec\u00c7\u00cb\u00b0\u0090\u00ae\u00f9!\u00d8\u00a3\u00c7\u0010|H8\u00cfo\u00e0\u0091$\u00faO\u008c\u00f2\u009a\u00eb\u00a8N\u0010\u00d7\u0018,Xb\u00e6\u00d3(\u00b6\u00f5\u00e2\u00d7\u0012\u00ff\u00bb*\u0018\"\u00e2\u00a6C\u00a7\u0013\u008b\u00c4j\u0012\u00fb\u00ac\u001b\u00d2\u008a\u001b\u00cb3\u00ba\u0015\u009d\u0017\u00f3Y W\u0085\u00b1@\u00fd\u009e\u0093Pg\u00f1r\u0092\u008b\u00caJ\u00e6\u00abm\u0090\u00c4\b-Z\u00a7\u00d3\u00dbv$U\u00d8_\u00b1 -3\u00d5\u008b\u007f\u0003\u00b5;\u00b2\u00cd\u00a7\u00a2CI/\u009a\u00c7zYrg\u0086|\u00ae\"\u008e\u008fu\u00edT&\u00db \u00d8\u00de\u00eb\u00eeQ=\u00fc\u000bc\u00af\u00f4RA\u0007T\u0011\u0017c5O\u00df)P\u001a\u001d\u00db\u00ae\u00b2\u00e9\u00a8\u0019,\u0018G\u00f8\r\u008a\u00f4b'\u009f0*u\u00cf\u00e7\u0011\u00a77\u00f1\u00a6\u0095\u00dc>\u00fc\u00d4\u00ca\u0010\u0084\u0013%D\u0085\u00de*\u00fd#L\u000b% 0\u0007\u00ed \u00ba=S\u00a6\u00bc\u00e7\nC\u00bf\u007f\u0001\u0010\u0094\u00b8\u0099\u00a0\r\u009a\u00f4\u00c2\u001b\u0019\u0006+\t\u00b2\u008e\f?\u00a3\u0094u \u00c9\u001dE\u00b7\u008cq\u0090\u00aaf\u00ca&\u0004\u00e8\u0083\u000f\u0080q\u00aaY\u00f1\u009d\u00fa\u00e5\u0013\u00bd\u00aaX\u00e1!\u000e\u00b9\u007f\u0010\u0087\u00cf\u00c2\u00cdi#\u00d8X\u00e5\u0002\u00aa&\u0013\u00b3\u00acI\u0010\u009a\u009e\u008d\u0011\u00dfL\u00d8\u00fdn\u001d\u001b9\u0016\u0080\u00f5\u00fe\u0010b\u000e[@\u00cdc\u000fN\u0088\u0094\u00da1\u0084\u0093\u00dd\b\u0010H\u00e6A\u0019{:\u00e8\u0092\u00e9Ua\u0006Q\u00d3\u0088\u0099\u0010\u00a0\u007f\u00ed\u009e\u00c0e\u009b-,1\u0017\u0006\u00c5S\u00adw\u0010W\u0090`\u0004\u00f9\u009a\u00cd\u0015P\u00a6\u00e1\u00c0;I\u00b0\u00eb".length();
                var3_8 = 16;
                var2_9 = -1;
lbl25:
                // 2 sources

                while (true) {
                    v3 = ++var2_9;
                    v4 = var4_6.substring(v3, v3 + var3_8);
                    v5 = -1;
                    break block31;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = BlockRegistry.calcString_120(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "\u008et\u0003>i\u00ce\u009a\u0017\u0011\u00fa\u0097\u00fa\\\u00ee\u009c\u00bc\u0010\u00de\u00c3\u0015Z:\u00ccMo\u007f\u00b4\u008e\u00ca\u00d9\u001d\u00bd}";
                    var6_7 = "\u008et\u0003>i\u00ce\u009a\u0017\u0011\u00fa\u0097\u00fa\\\u00ee\u009c\u00bc\u0010\u00de\u00c3\u0015Z:\u00ccMo\u007f\u00b4\u008e\u00ca\u00d9\u001d\u00bd}".length();
                    var3_8 = 16;
                    var2_9 = -1;
lbl39:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_9;
                        v4 = var4_6.substring(v6, v6 + var3_8);
                        v5 = 0;
                        break block31;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = BlockRegistry.calcString_120(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    break block32;
                    break;
                }
            }
            var8_10 = var0_2.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        BlockRegistry.listOfString = var7_4;
        BlockRegistry.listOfString_1 = new String[34];
        BlockRegistry.BLOCKS = new HashMap<String, Block>();
        BlockRegistry.WILD_CARDS = new HashMap<K, V>();
        var11_11 = new ArrayList<E>();
        var12_12 = new ArrayList<E>();
        var13_13 = new ArrayList<E>();
        var14_14 = new ArrayList<E>();
        var15_15 = new ArrayList<E>();
        var16_16 = new ArrayList<E>();
        var17_17 = new ArrayList<E>();
        var18_18 = new ArrayList<E>();
        var19_19 = new ArrayList<E>();
        var20_20 = new ArrayList<E>();
        var21_21 = new ArrayList<E>();
        var22_22 = new ArrayList<E>();
        var23_23 = new ArrayList<E>();
        var24_24 = new ArrayList<E>();
        var30_25 = BuiltInRegistries.BLOCK;
        v7 = var25_26 = ((Iterable)var30_25).iterator();
        while ((var33_42 = v7).hasNext()) {
            var36_44 = var25_26;
            var26_38 = (Block)var36_44.next();
            if (var26_38 instanceof ChestBlock) {
                v8 = var26_38;
                var39_46 = var18_18;
                ((List)var39_46).add(var40_47);
            } else if (var26_38 instanceof ShulkerBoxBlock) {
                v8 = var26_38;
                var46_50 = var19_19;
                ((List)var46_50).add(var47_52);
            } else if (var26_38 instanceof AnvilBlock) {
                v8 = var26_38;
                var53_55 = var20_20;
                ((List)var53_55).add(var54_56);
            } else if (var26_38 instanceof BedBlock) {
                v8 = var26_38;
                var60_60 = var21_21;
                ((List)var60_60).add(var61_61);
            } else if (var26_38 instanceof SignBlock) {
                v8 = var26_38;
                var67_64 = var22_22;
                ((List)var67_64).add(var68_65);
            } else if (var26_38 instanceof AbstractBannerBlock) {
                v8 = var26_38;
                var74_68 = var23_23;
                ((List)var74_68).add(var75_69);
            } else {
                if (var26_38 instanceof AbstractSkullBlock) {
                    var82_75 = var26_38;
                    var81_73 = var24_24;
                    ((List)var81_73).add(var82_75);
                }
                v8 = var26_38;
            }
            var88_78 = v8;
            1756710357728140536L ^ var9;
            var91_80 = "v\u001e[\u0014";
            var95_84 = "_ore";
            var94_82 = ((BlockBehaviour)var88_78).method_63499();
            if (var94_82.endsWith(var95_84)) {
                var99_87 = var26_38;
                var98_86 = var15_15;
                ((List)var98_86).add(var99_87);
            }
            var105_88 = var26_38;
            2050291302896227831L ^ var9;
            var108_89 = "-A\u001dY\u0016";
            var112_91 = "_wood";
            var111_90 = ((BlockBehaviour)var105_88).method_63499();
            if (var111_90.endsWith(var112_91)) {
                var116_93 = var26_38;
                var115_92 = var11_11;
                ((List)var115_92).add(var116_93);
            }
            var122_94 = var26_38;
            7613826194216892917L ^ var9;
            var125_95 = "v\u001dF\u0016";
            var129_28 = "_log";
            var128_27 = ((BlockBehaviour)var122_94).method_63499();
            if (var128_27.endsWith(var129_28)) {
                var133_30 = var26_38;
                var132_29 = var12_12;
                ((List)var132_29).add(var133_30);
                var137_32 = var26_38;
                var136_31 = var11_11;
                ((List)var136_31).add(var137_32);
            }
            var143_33 = var26_38;
            7617376631339798336L ^ var9;
            var146_34 = "-F\u001eW\u001c]\u0001";
            var150_36 = "_planks";
            var149_35 = ((BlockBehaviour)var143_33).method_63499();
            if (var149_35.endsWith(var150_36)) {
                var154_39 = var26_38;
                var153_37 = var13_13;
                ((List)var153_37).add(var154_39);
                var158_41 = var26_38;
                var157_40 = var11_11;
                ((List)var157_40).add(var158_41);
            }
            var164_43 = var26_38;
            7362571815752463532L ^ var9;
            var167_45 = "v\u0002H\u0001E\u0018G\u0016";
            var171_49 = "_sapling";
            var170_48 = ((BlockBehaviour)var164_43).method_63499();
            if (var170_48.endsWith(var171_49)) {
                var175_53 = var26_38;
                var174_51 = var14_14;
                ((List)var174_51).add(var175_53);
            }
            var181_54 = var26_38;
            3654466831957092024L ^ var9;
            var184_57 = "-A\u001dY\u001e";
            var188_59 = "_wool";
            var187_58 = ((BlockBehaviour)var181_54).method_63499();
            if (var187_58.endsWith(var188_59)) {
                var192_63 = var26_38;
                var191_62 = var16_16;
                ((List)var191_62).add(var192_63);
            }
            var198_66 = var26_38;
            7137566135954307196L ^ var9;
            var201_67 = ".]\u0014[\u0003H\u0012F\u0005]\u0010";
            var205_71 = "_terracotta";
            var204_70 = ((BlockBehaviour)var198_66).method_63499();
            if (var204_70.endsWith(var205_71)) {
                var209_74 = var26_38;
                var208_72 = var17_17;
                ((List)var208_72).add(var209_74);
            }
            var216_77 = var26_38;
            var215_76 = BuiltInRegistries.BLOCK;
            var219_79 = var215_76.method_10221((Object)var216_77);
            var224_85 = var26_38;
            var223_83 = var219_79.method_12832();
            var222_81 = BlockRegistry.BLOCKS;
            var222_81.put(var223_83, var224_85);
            v7 = var25_26;
        }
        v9 = new String[5 >> 2];
        6983612089121267357L ^ var9;
        var227_96 = "A\u001dY\u0016";
        v9[5 >> 3] = "wood";
        var231_97 = new Block[3 ^ 3];
        var230_98 = var11_11;
        var236_99 = (Block[])((List)var230_98).toArray((Object[])var231_97);
        var235_100 = v9;
        var234_101 = BlockRegistry.WILD_CARDS;
        var234_101.put(var235_100, var236_99);
        v10 = new String[5 >> 2];
        5583164432728507858L ^ var9;
        var239_102 = "\u0006F\u001eM\u0014G.E\u001eN\u0002";
        v10[3 >> 2] = "wooden_logs";
        var243_103 = new Block[3 & 4];
        var242_104 = var12_12;
        var248_105 = (Block[])((List)var242_104).toArray((Object[])var243_103);
        var247_106 = v10;
        var246_107 = BlockRegistry.WILD_CARDS;
        var246_107.put(var247_106, var248_105);
        v11 = new String[3 & 5];
        6085349617021887480L ^ var9;
        var251_108 = "\u0005Y\u001dR\u0017X-F\u001eW\u001c]\u0001";
        v11[3 ^ 3] = "wooden_planks";
        var255_109 = new Block[3 ^ 3];
        var254_110 = var13_13;
        var260_111 = (Block[])((List)var254_110).toArray((Object[])var255_109);
        var259_112 = v11;
        var258_113 = BlockRegistry.WILD_CARDS;
        var258_113.put(var259_112, var260_111);
        v12 = new String[3 & 5];
        3135104392984309739L ^ var9;
        var263_114 = "Z\u0010Y\u001d@\u001fN\u0002";
        v12[3 & 4] = "saplings";
        var267_115 = new Block[3 ^ 3];
        var266_116 = var14_14;
        var272_117 = (Block[])((List)var266_116).toArray((Object[])var267_115);
        var271_118 = v12;
        var270_119 = BlockRegistry.WILD_CARDS;
        var270_119.put(var271_118, var272_117);
        v13 = new String[2 ^ 3];
        605182801676507914L ^ var9;
        var275_120 = "Y\u0000S\u0001";
        v13[3 ^ 3] = "ores";
        var279_121 = new Block[2 & 5];
        var278_122 = var15_15;
        var284_123 = (Block[])((List)var278_122).toArray((Object[])var279_121);
        var283_124 = v13;
        var282_125 = BlockRegistry.WILD_CARDS;
        var282_125.put(var283_124, var284_123);
        v14 = new String[5 >> 2];
        5298103189501405275L ^ var9;
        var287_126 = "^\u001eF\u001d";
        v14[3 >> 2] = "wool";
        var291_127 = new Block[3 ^ 3];
        var290_128 = var16_16;
        var296_129 = (Block[])((List)var290_128).toArray((Object[])var291_127);
        var295_130 = v14;
        var294_131 = BlockRegistry.WILD_CARDS;
        var294_131.put(var295_130, var296_129);
        v15 = new String[2 ^ 3];
        4172890161911838967L ^ var9;
        var299_132 = "B\u0017D\u0000W\u0011Y\u0006B\u0013";
        v15[3 >> 2] = "terracotta";
        var303_133 = new Block[5 >> 3];
        var302_134 = var17_17;
        var308_135 = (Block[])((List)var302_134).toArray((Object[])var303_133);
        var307_136 = v15;
        var306_137 = BlockRegistry.WILD_CARDS;
        var306_137.put(var307_136, var308_135);
        v16 = new String[4];
        9023024090433351376L ^ var9;
        var311_138 = "Z\u0019\\\u001dB\u0014[\u0013F\tL\u0002";
        v16[2 & 5] = "shulkerboxes";
        1707071067995929427L ^ var9;
        var314_139 = "E\u001aC\u001e]\u0017D\u0001";
        v16[5 >> 2] = "shulkers";
        5429468060424509196L ^ var9;
        var317_140 = "\u0002A\u0004E\u001aL\u0003";
        v16[2] = "shulker";
        1315287000463891559L ^ var9;
        var320_141 = "E\u001aC\u001e]\u0017D\u0010Y\n";
        v16[3] = "shulkerbox";
        var324_142 = new Block[2 & 5];
        var323_143 = var19_19;
        var329_144 = (Block[])((List)var323_143).toArray((Object[])var324_142);
        var328_145 = v16;
        var327_146 = BlockRegistry.WILD_CARDS;
        var327_146.put(var328_145, var329_144);
        v17 = new String[5 >> 2];
        2075082802485431780L ^ var9;
        var332_147 = "J\u0019L\u0002]\u0002";
        v17[5 >> 3] = "chests";
        var336_148 = new Block[3 & 4];
        var335_149 = var18_18;
        var341_150 = (Block[])((List)var335_149).toArray((Object[])var336_148);
        var340_151 = v17;
        var339_152 = BlockRegistry.WILD_CARDS;
        var339_152.put(var340_151, var341_150);
        v18 = new String[5 >> 2];
        4343258890243759591L ^ var9;
        var344_153 = "W\u001c@\u001bZ\u0001";
        v18[3 & 4] = "anvils";
        var348_154 = new Block[3 & 4];
        var347_155 = var20_20;
        var353_156 = (Block[])((List)var347_155).toArray((Object[])var348_154);
        var352_157 = v18;
        var351_158 = BlockRegistry.WILD_CARDS;
        var351_158.put(var352_157, var353_156);
        v19 = new String[2];
        822348091097280978L ^ var9;
        var356_159 = "K\u0014M\u0002";
        v19[3 & 4] = "beds";
        9106034793597589716L ^ var9;
        var359_160 = "\u0010S\u0016";
        v19[4 ^ 5] = "bed";
        var363_161 = new Block[3 & 4];
        var362_162 = var21_21;
        var368_163 = (Block[])((List)var362_162).toArray((Object[])var363_161);
        var367_164 = v19;
        var366_165 = BlockRegistry.WILD_CARDS;
        var366_165.put(var367_164, var368_163);
        v20 = new String[2];
        2378374780033792219L ^ var9;
        var371_166 = "\u0002@\u0016G\u0002";
        v20[2 & 5] = "signs";
        5009070382615595826L ^ var9;
        var374_167 = "E\u001bQ\u001c";
        v20[2 ^ 3] = "sign";
        var378_168 = new Block[2 & 5];
        var377_169 = var22_22;
        var383_170 = (Block[])((List)var377_169).toArray((Object[])var378_168);
        var382_171 = v20;
        var381_172 = BlockRegistry.WILD_CARDS;
        var381_172.put(var382_171, var383_170);
        v21 = new String[2];
        143560047291710358L ^ var9;
        var386_173 = "\u0013H\u001fG\u0014[\u0002";
        v21[3 & 4] = "banners";
        1912519025223521801L ^ var9;
        var389_174 = "T\u0013X\u001cS\u0000";
        v21[3 >> 1] = "banner";
        var393_175 = new Block[2 & 5];
        var392_176 = var23_23;
        var398_177 = (Block[])((List)var392_176).toArray((Object[])var393_175);
        var397_178 = v21;
        var396_179 = BlockRegistry.WILD_CARDS;
        var396_179.put(var397_178, var398_177);
        v22 = new String[4];
        4030073424369180103L ^ var9;
        var401_180 = "\u0019L\u0010M\u0002";
        v22[3 & 4] = "heads";
        8224894983726725689L ^ var9;
        var404_181 = "^\u0017W\u0016";
        v22[3 >> 1] = "head";
        7128112601081484385L ^ var9;
        var407_182 = "Z\u001a\\\u001dE\u0002";
        v22[2] = "skulls";
        8302406978229876545L ^ var9;
        var410_183 = "\u0001]\u0007Z\u001e";
        v22[3] = "skull";
        var414_184 = new Block[5 >> 3];
        var413_185 = var24_24;
        var419_186 = (Block[])((List)var413_185).toArray((Object[])var414_184);
        var418_187 = v22;
        var417_188 = BlockRegistry.WILD_CARDS;
        var417_188.put(var418_187, var419_186);
        BlockRegistry.listOfString[0] = "\u00c8\u00bfQ\u00e8\u00b22wV";
        BlockRegistry.listOfString[8] = "\u00bab\u00ff\u00b7`\u00ebf\u00cf";
        BlockRegistry.listOfString[13] = "(\u009d\u00c5@\u0081\u0086\u00efN";
        BlockRegistry.listOfString[14] = "2V\n[~\u00bb%K\u00c5\u00c8\u00bd\u00f6\u00c61\u009bL";
        BlockRegistry.listOfString[15] = "J\u00f4\u00fbP\u007f\u00ea[\u008d";
        BlockRegistry.listOfString[28] = "?\u00d5V9\u00fd\u00d1\u00c9Q";
        BlockRegistry.listOfString_2[10] = "java/lang/Boolean";
        BlockRegistry.listOfString_2[22] = "java/lang/Integer";
        BlockRegistry.listOfString_2[25] = "java/lang/Void";
    }

    public static Block[] getBlocks(String string) {
        String string2;
        String string3;
        block11: {
            int n;
            block10: {
                long l = longValue ^ 0x300B13BC272CL;
                string3 = BlockRegistry.getString_1();
                String string4 = string2 = string;
                string2 = string4.toLowerCase();
                long cfr_ignored_0 = 0x222AD23D534C87E8L ^ l;
                String string5 = "D\u0018G\u0014J\u0003H\u0017]K";
                String string6 = "minecraft:";
                String string7 = string2;
                n = string7.startsWith(string6);
                if (string3 != null) {
                    if (n != 0) {
                        long cfr_ignored_1 = 0x3D1C488AD34BE991L ^ l;
                        String string8 = "[\u001bX\u0017U\u0000W\u0014BH";
                        String string9 = "minecraft:";
                        int n2 = string9.length();
                        String string10 = string2;
                        string2 = string10.substring(n2);
                    }
                    String string11 = string2;
                    Map<String, Block> map = BLOCKS;
                    n = map.containsKey(string11) ? 1 : 0;
                }
                if (string3 == null) break block10;
                if (n == 0) break block11;
                n = 5 >> 2;
            }
            Block[] class_2248Array = new Block[n];
            String string12 = string2;
            Map<String, Block> map = BLOCKS;
            class_2248Array[2 & 5] = map.get(string12);
            return class_2248Array;
        }
        HashMap<String[], Block[]> hashMap = WILD_CARDS;
        Set<Map.Entry<String[], Block[]>> set = hashMap.entrySet();
        Iterator<Map.Entry<String[], Block[]>> iterator = set.iterator();
        block0: while (true) {
            Iterator<Map.Entry<String[], Block[]>> iterator2 = iterator;
            boolean bl = iterator2.hasNext();
            block1: while (bl) {
                Map.Entry<String[], Block[]> entry;
                Iterator<Map.Entry<String[], Block[]>> iterator3 = iterator;
                Map.Entry<String[], Block[]> entry2 = entry = iterator3.next();
                String[] stringArray = entry2.getKey();
                int n = stringArray.length;
                int n2 = 3 ^ 3;
                block2: while (true) {
                    int n4;
                    int n3 = n4 = n2;
                    while (true) {
                        String string13;
                        if (n3 >= n) continue block0;
                        String string14 = string13 = stringArray[n4];
                        String string15 = string2;
                        n2 = string15.equalsIgnoreCase(string14) ? 1 : 0;
                        if (string3 == null) continue block2;
                        if (string3 == null) continue block1;
                        if (string3 == null) continue;
                        if (n2 != 0) {
                            Map.Entry<String[], Block[]> entry3 = entry;
                            return entry3.getValue();
                        }
                        n3 = ++n4;
                    }
                    break;
                }
            }
            break;
        }
        return new Block[0];
    }

    public static void setString(String string) {
        BlockRegistry.string = string;
    }

    public static String getString_1() {
        return string;
    }

    private static IdentifierException calcclass_151_111(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_120(byte[] byArray) {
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

    private static String calcString_121(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DEC;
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
            BlockRegistry.listOfString_1[n2] = BlockRegistry.calcString_120(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_232(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockRegistry.calcString_121(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_240(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_211(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 54;
            case 2 -> 2;
            case 3 -> 14;
            case 4 -> 56;
            case 5 -> 44;
            case 6 -> 61;
            case 7 -> 26;
            case 8 -> 35;
            case 9 -> 55;
            case 10 -> 33;
            case 11 -> 36;
            case 12 -> 58;
            case 13 -> 59;
            case 14 -> 25;
            case 15 -> 32;
            case 16 -> 63;
            case 17 -> 13;
            case 18 -> 1;
            case 19 -> 29;
            case 20 -> 40;
            case 21 -> 3;
            case 22 -> 4;
            case 23 -> 51;
            case 24 -> 60;
            case 25 -> 20;
            case 26 -> 42;
            case 27 -> 38;
            case 28 -> 21;
            case 29 -> 47;
            case 30 -> 5;
            case 31 -> 37;
            case 32 -> 30;
            case 33 -> 62;
            case 34 -> 16;
            case 35 -> 41;
            case 36 -> 49;
            case 37 -> 31;
            case 38 -> 34;
            case 39 -> 46;
            case 40 -> 6;
            case 41 -> 12;
            case 42 -> 53;
            case 43 -> 50;
            case 44 -> 43;
            case 45 -> 10;
            case 46 -> 57;
            case 47 -> 0;
            case 48 -> 8;
            case 49 -> 39;
            case 50 -> 11;
            case 51 -> 23;
            case 52 -> 15;
            case 53 -> 7;
            case 54 -> 19;
            case 55 -> 27;
            case 56 -> 48;
            case 57 -> 17;
            case 58 -> 18;
            case 59 -> 22;
            case 60 -> 45;
            case 61 -> 52;
            case 62 -> 28;
            default -> 9;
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
        BlockRegistry.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_194() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006\b\u001fQ^b\u0006\b\b\rRm\u001cC\b\u0013Rx\u001b2\\F\u00019";
        objectArray[1] = "M\u0002r\u0018\fSF\rcWm]M\u0006g\r";
        objectArray[2] = "\u0010YJh\u001dV\u0010Y]4\u0011Y\n\u0012]*\u0011L\rc\f\u007fF\u000f";
        objectArray[3] = "@[;\u001a</@[,F0 Z\u0010,X05]ax\rcu";
        objectArray[4] = "d_U~|_oPD1\u0001G|WMx";
        objectArray[5] = "\u0012 !_C\u001a\f(;\u0010%\u000e\u000b)\u0004[\u0019";
        objectArray[6] = "W )\u0014 q\"\u0000\"\u001b1>C\u000e)\u00105d7";
        objectArray[7] = "_[\u001a5pz*{\u0011:a5Ku\u001a1eo?";
        objectArray[8] = ")9\u000e\b\u007f?71\u0014G\u0019+005\b!";
        objectArray[9] = "p>$F(\u0005n6>\tU\u0015n";
        objectArray[10] = Boolean.TYPE;
        BlockRegistry.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "f4}\u001en\u000bx<gQ\r\u001f|qN\u00114\fu";
        objectArray[12] = "b\u0005l-f<~\u001fnq|(n\u001c%`x h\u0019\u007f-u9dY~w}%~YBwq$X\u0003bog";
        objectArray[13] = "pDs\u0005wTl^qYm@|]:HjSz\u0018gNqUvXs\u0005VDkB}Eb";
        objectArray[14] = "%ajma~9{h1{j)x# \u007fb/}ymr{#=x*=|#}i,d%)|c7vs>=N,}\u007f/ky\u0002p\u007f#|c";
        objectArray[15] = "\u0016\u0007oC\u001av\b\u000fu\fyb\f";
        objectArray[16] = "\rj\b1\u0015M\u0011p\nm\u000fY\u0001sA|\u000bQ\u0007v\u001b1\u0006H\u000b6\u001ak\u000eT\u00116\u001dz\u0000Q\u0011l\u001dfIz\u000ew\ft5]\u0005q\u001ck\u0015A";
        objectArray[17] = "tLd\u0012vzjD~]\u001b`rAw\u0010,fqC";
        objectArray[18] = "D+OfS'Z#U)4&K8Xs\u0012 ";
        objectArray[19] = "\u0012~N\u0015\rg\fvTZb`\n~A\u0007";
        objectArray[20] = "8W0\u001b\u0000HMw;\u0014\u0011\u0007,y0\u001f\u0015]X";
        objectArray[21] = "\fuWe_B\u0012}M*=^\u0015`";
        objectArray[22] = Integer.TYPE;
        BlockRegistry.listOfString_2[22] = "java/lang/Integer";
        objectArray[23] = "\u000f~\u0000\u00049|\u0004q\u0011KTx\u0004m%\u0000fe\u0000q\u0015\u0000";
        objectArray[24] = "\u001d2C\u0018-\\\u001d2TD!S\u0007yTZ!F\u0000\b\u0006\u0003q";
        objectArray[25] = Void.TYPE;
        BlockRegistry.listOfString_2[25] = "java/lang/Void";
        objectArray[26] = "\u0017BWk\u0000\u0003bb\\d\u0011L\u0003lWo\u0015\u0016w";
        objectArray[27] = "(Po_*s]pdP;<<~o[?fH";
        objectArray[28] = "\u0002^c<\tk\u0002^t`\u0005d\u0018\u0015t~\u0005q\u001fd% P:";
        objectArray[29] = "t5UNTBcwYsX\u001ef-\u0002\u001fjJ\"w_J=\u0003+&\u0002H]\u0001g4eJ[\u0015#'Z\u0016\u0000\u000bvM";
        objectArray[30] = "a\u0013x\u000f\u0019\u0014,Uv\u001ad\u0004:cm\u0005\r\t]Kj\u0016YH#Wf\u001b\u0000x<W~BT\u0006 [s\u001bd";
        objectArray[31] = "S\"-\u0011\u001e$\u0013t<Aoq\u000en\u000b\u0012\u000bc\u000e\u0012%J\u0004yXr'\u0006\u0016\u001e";
        objectArray[32] = "pf)6*|th+aTj~ohe5gbJy}Tq(bs74sdp\u00143jyew\u007ft;`x\t";
        objectArray[33] = "[\u0019=p\u0004\u000b_\u0017?'z\u0019_\n\u0000:K\u001dUM`8\u0007\u000f2\u00061!\u001dMR\u0004}3z";
        objectArray[34] = "g~\"0ER,e q:\u0013W?y2^\u0002/t(jJ?l?|h\u0007G'n$|:";
        objectArray[35] = "`%k\u001cV@d+iK(Po6,WsPuJh_F\u0003c-*BHL\t";
        objectArray[36] = "p\u0007\u0013%9{;VK1\u0004n2AD%\u007fB$ZJ;iH\"G@A?8uX\u00109ti-L-~:{7BF9kb*<";
        objectArray[37] = "OGvMP\u000fZV7\u0012,WIOsr\\\u0000OX4\u0012^L]?";
        objectArray[38] = "/;n5-zdj6!\u0010orl+\u000eq~t\u0000kj.f)x ;vr\u0014?n)l|\u007fx?0q\u0002";
        objectArray[39] = ",e\bS_dl3\u0019\u0003.1q)3T_^ld\u001b^\u0015>n(\t9";
        objectArray[40] = "`X5k?|4_>m\u0006\u01fdQ\u0002ixzg:E8ag\u00191^hq~piFo9\u0006";
        objectArray[41] = "6>0gGocye27P\u001dF\u0018\u000e|F\u0006N\u000fY\nj?p/0Ht%e";
        objectArray[42] = ";ty:D-.e8e8s9wFhHoP3>}Dm;todY\u0013";
        objectArray[43] = "\u00149,4I{V$\"{#}V-8c_{P@)rZ#V~<c\u001b|*";
        objectArray[44] = "\u00138\u0004X<sF\u007fQ\rLMy?[X(.\u0001t\n\u0000<\u0013";
        objectArray[45] = "\u0005\u0006\u0005;IMY]\u001bn#\u0017Q\u001c\u0003eO%\u0005ZS9\u0019r\u0007[]f\u001e\nL\n\u0005r#";
        objectArray[46] = "f*:@m/-{bTP, {\u007fX*6;~\u0004J7)a*5_\"%%\u0011?\u001fn3`itN6']";
        objectArray[47] = "6T#Yo;mFz\\\nn9Z}Wf\\j\u001d!\u0001;\u000bo\u001d#T7s$L{@\n";
        objectArray[48] = "VMDl\u0000_\u0014S^y{[\rT]o [\u0017(\u0019g\u0015\b\u0001O[z\u001bGk";
        objectArray[49] = "X#\u001e]`\u0018Oa\u0012`hU[!G\u001cnS60V\u00196U\b%GXi)";
        objectArray[50] = "zO-( @7\t#=]E*\u001aB(lG!M\"* UFI| !R-\u000e-9<,";
        objectArray[51] = "N\u0007V%HAJ\tTr6DZ\u0014ko\u0007W@S\u000bmKE'\u0018ZtQ\u0007G\u001a\u0016f6L\u0016\u0003\f$VNZ\u0011k";
        objectArray[52] = "\u001fnpJ6LJ)%\u001fF\u0389ui/J\"\u0011\r\"~\u00126,\u00151+\u0005>EM),MF";
        objectArray[53] = "\u00112i\u001b8y\rk1\u001eSb\u00109W\u0015b`\u001bn7\u0017.r|ji\u001d/u\u0017-8\u00042\u000b";
        objectArray[54] = "\u000eu1=\u0006=Zr:;?\u0383?/m.C&Th<7^X";
        objectArray[55] = "\u0015\u000f!}F\u0018NIr,y\n$Ht-\u001d\u001b\\\u0003%u\t&\u001fHqwD^T\u0019)cy";
        objectArray[56] = "\u001e\u0011S\u0012C\u0007KV\u0006G3-0j|ohg\u001dB\n\u0016M\u001a\u0019L\bA";
        objectArray[57] = ";+\u0001\u0016T vm\u000f\u0003)%k~'\u0002MLml\f\u0007\u0015s7m\u0004Z)s9j\u0012\u0018B4hs\u000ff";
        objectArray[58] = "1Z{2yp4PrrFej]vf\u001172\t-7Fes\u0000/cwr1\f";
        objectArray[59] = "vum\fnb=$5\u0018Sf*\n4\u0017>`\u0006'(\u0005S!vp7U+j'(#h";
        objectArray[60] = "\u0019Q\u000f|b\u001a\u0011J\u0004uY\t\u000evT`%`\u0014O\\&i\u001e\bCQ\u007fY\r\u0012\fKp+\u0011KTN\u001b";
        objectArray[61] = "_E}\u0014N\u000e\u0014\u0014%\u0000s\u0012\t\u0018,\f\u0013v\n\u0019=LHG\u001f\f1\bs";
        objectArray[62] = "\u0003!PP7\u0015Hp\bD\n\u0006_|\u0012]k\u000bC\u001a\u0001\u0004k\u0010GuRZ3\u00038%PLv\u0013Sb\u0001Ukm";
        objectArray[63] = "[F\u001b,\u0018\u0004\u000e\u0001Nyh\r1\u0015\r\u007f\u0003\u001f[\u0000BcPd^\b\u0012y\u0013\u000eKG\u000e*h";
        objectArray[64] = "]\u000b=hH\u0016\u0016Ze|u\u0015\u001aYyp\u000e1\u0007Lc\fNUXT>t\u0005\u0004\u0000@\u00033K\u0016\u001aNht\u001a\u000f\u00070";
        objectArray[65] = "P(t \u001eYLq,%uWZ\u00060$\u001cZ=.77H\u001bC2;:\u0011+\\2#cEU@>.:u";
        Object[] objectArray2 = objectArray;
        objectArray[66] = "\u001d\tD?\u0007E_\u0017^*|T]\u0010'=MGGWG?\u0001U \u001c\u0016&\u001b\u0017@\u001eZ4|\\\u0011\u0007@v\u001c^]\u0015'";
    }

    private static Class calcClass_194(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockRegistry.calcInt_211(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockRegistry.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_582(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_583(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_584(long l, long l2) {
        int n = BlockRegistry.calcInt_211(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockRegistry.calcClass_194(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockRegistry.calcClass_194(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockRegistry.calcField_582(clazz3, string2, clazz2)) != null) {
                    BlockRegistry.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockRegistry.calcField_583(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockRegistry.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockRegistry.calcClass_194(93829482877634L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_582(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_583(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_584(long l, long l2) {
        int n = BlockRegistry.calcInt_211(l, l2);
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
                clazz3 = BlockRegistry.calcClass_194(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockRegistry.calcClass_194(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockRegistry.calcMethod_582(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockRegistry.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockRegistry.calcClass_194(93829482877634L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockRegistry.calcMethod_583(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockRegistry.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockRegistry.calcClass_194(93829482877634L, 0L);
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

    private static MethodHandle calcMethodHandle_194(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == 'i' || c == '\u00ff' || c == 'I') {
                field = BlockRegistry.calcField_584(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockRegistry.calcMethod_584(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_233(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockRegistry.calcMethodHandle_194(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_241(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockRegistry.class, "calcObject_232", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockRegistry.class, "calcObject_233", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

