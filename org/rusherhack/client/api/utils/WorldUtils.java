/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.world.IMixinClientChunkCache;
import org.rusherhack.client.api.accessors.world.IMixinLevel;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class WorldUtils
implements Globals {
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static List<Entity> getEntities() {
        long l = longValue ^ 0x5504BD4B913EL;
        return WorldUtils.getEntities(null);
    }

    public static boolean isRaining() {
        long l = longValue ^ 0xAEBA3512BC1L;
        String string = ItemUtils.getString();
        Minecraft class_3102 = Globals.Minecraft;
        double d = (double)((IMixinLevel)class_3102.level).getRainLevel() - 0.2;
        double d2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        if (string == null) {
            if (d2 > 0) {
                return (4 ^ 5) != 0;
            }
            d2 = 0.0;
        }
        return (boolean)d2;
    }

    public static List<Entity> getEntitiesSorted() {
        long l = longValue ^ 0x5BB8E8D644D8L;
        Minecraft class_3102 = Globals.Minecraft;
        Entity class_12972 = class_3102.method_1560();
        return WorldUtils.getEntitiesSorted(class_12972);
    }

    public static List<BlockPos> getCircle(Vec3i class_23822, float f) {
        int n;
        long l = longValue ^ 0x5D5D0D88BA7L;
        float f2 = f;
        Vec3i class_23823 = class_23822;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        int n2 = Mth.method_15386((float)f2);
        String string = ItemUtils.getString();
        Vec3i class_23824 = class_23823;
        int n3 = class_23824.method_10263();
        int n4 = class_23824.method_10260();
        int n5 = n = n3 - n2;
        block0: while (true) {
            int n6 = n3 + n2;
            block1: while (n5 <= n6) {
                int n7 = n4 - n2;
                while (n7 <= n4 + n2) {
                    int n8;
                    int n9 = Mth.method_34954((int)(n3 - n));
                    int n10 = Mth.method_34954((int)(n4 - n8));
                    n7 = n9 + n10;
                    if (string != null) continue;
                    n6 = Mth.method_34954((int)n2);
                    if (string != null) continue block1;
                    if (n7 <= n6) {
                        arrayList.add(new BlockPos(n, class_23823.method_10264(), n8));
                    }
                    n7 = ++n8;
                }
                n5 = ++n;
                continue block0;
            }
            break;
        }
        return arrayList;
    }

    public static List<Entity> getEntitiesSorted(Entity object, Predicate<Entity> class_12972) {
        long l = longValue ^ 0x406AE5F6BA84L;
        Entity class_12974 = object;
        object = class_12972;
        class_12972 = class_12974;
        object = WorldUtils.getEntities((Predicate<Entity>)object);
        object.sort(Comparator.comparingDouble(class_12973 -> {
            long l = longValue ^ 0x7B4D86AAC066L;
            Entity class_12974 = class_12972;
            class_12972 = class_12973;
            Entity class_12975 = class_12973 = class_12974;
            Entity class_12976 = class_12972;
            return class_12976.method_5858(class_12975);
        }));
        return object;
    }

    public static boolean checkCollision(BlockPos class_23382) {
        long l = longValue ^ 0x678F9B1EB860L;
        return WorldUtils.checkCollision(class_23382, Shapes.method_1077(), null);
    }

    public static List<LevelChunk> getChunks() {
        ArrayList<LevelChunk> arrayList;
        block6: {
            int n;
            ClientLevel NarrationElementOutput;
            block5: {
                long l = longValue ^ 0x5DBD1D36DC6AL;
                arrayList = new ArrayList<LevelChunk>();
                String string = ItemUtils.getString();
                Minecraft class_3102 = Globals.Minecraft;
                NarrationElementOutput = class_3102.level;
                if (string != null) break block5;
                if (NarrationElementOutput == null) break block6;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                NarrationElementOutput = MonsterRoomFeature.level;
            }
            ClientLevel NarrationSupplier = NarrationElementOutput;
            AtomicReferenceArray atomicReferenceArray = ((IMixinClientChunkCache)NarrationSupplier.method_2935()).getStorage().chunks;
            int n2 = n = 3 ^ 3;
            while (n2 < atomicReferenceArray.length()) {
                LevelChunk class_28182 = (LevelChunk)atomicReferenceArray.get(n);
                if (class_28182 != null) {
                    arrayList.add(class_28182);
                }
                n2 = ++n;
            }
        }
        return arrayList;
    }

    public static List<Entity> getEntitiesSorted(Entity class_12972) {
        long l = longValue ^ 0x627C47CFD2BAL;
        Object var4_2 = null;
        Entity class_12973 = class_12972;
        return WorldUtils.getEntitiesSorted(class_12973, var4_2);
    }

    public static int getMaxY() {
        long l = longValue ^ 0x2AC9E1751725L;
        Minecraft class_3102 = Globals.Minecraft;
        ClientLevel NarrationElementOutput = class_3102.level;
        return ((LevelHeightAccessor)NarrationElementOutput).method_31600();
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean checkCollision(BlockPos var0, VoxelShape var1_1, Predicate<Entity> var2_2) {
        var3_3 = WorldUtils.longValue ^ 2629119403741L;
        var5_4 = ItemUtils.getString();
        var6_5 = var0;
        v0 = var1_1;
        if (var5_4 == null) {
            if (v0.method_1110()) {
                return 5 >> 2;
            }
            v0 = var1_1.method_1096((double)var6_5.method_10263(), (double)var6_5.method_10264(), (double)var6_5.method_10260());
        }
        var1_1 = v0;
        var15_6 = Globals.Minecraft;
        var20_7 = var1_1.method_1107();
        var19_8 = null;
        var18_9 = var15_6.level;
        var0 = ((EntityGetter)var18_9).method_8335((Entity)var19_8, var20_7).iterator();
        block0: while (true) {
            v1 = var0;
            block1: while (true) {
                v2 = v1.hasNext();
                do {
                    if (v2 == 0) return true;
                    var8_11 = var7_10 = (Entity)var0.next();
                    v3 = var8_11.method_31481();
                    if (var5_4 != null) return v3;
                    if (var5_4 == null) {
                        if (v3) continue block0;
                        var11_12 = var7_10;
                        v3 = var11_12.blocksBuilding;
                    }
                    if (!v3) {
                        v1 = var0;
                        continue block1;
                    }
                    v4 = var2_2;
                    if (var5_4 != null) ** GOTO lbl37
                    if (v4 != null) {
                        v4 = var2_2;
lbl37:
                        // 2 sources

                        v5 = v4.test(var7_10);
                        if (var5_4 == null) {
                            if (!v5) {
                                v1 = var0;
                                continue block1;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        var14_13 = var7_10;
                        v5 = Shapes.method_1074((VoxelShape)var1_1, (VoxelShape)Shapes.method_1078((AABB)var14_13.method_5829()), (BooleanOp)BooleanOp.AND);
                    }
                    if (v5) ** break;
                    continue block0;
                    v2 = 3 ^ 3;
                } while (var5_4 != null);
                break;
            }
            break;
        }
        return (boolean)v2;
    }

    public static int getMinY() {
        long l = longValue ^ 0x1B79280D9C0CL;
        Minecraft class_3102 = Globals.Minecraft;
        ClientLevel NarrationElementOutput = class_3102.level;
        return ((LevelReader)NarrationElementOutput).method_31607();
    }

    public static boolean isThundering() {
        boolean bl;
        String string;
        block7: {
            block8: {
                boolean bl2;
                block5: {
                    block6: {
                        long l = longValue ^ 0x4E33B7D32CF7L;
                        string = ItemUtils.getString();
                        Minecraft class_3102 = Globals.Minecraft;
                        ClientLevel NarrationElementOutput = class_3102.level;
                        DimensionType class_28742 = ((Level)NarrationElementOutput).method_8597();
                        bl2 = class_28742.hasSkyLight();
                        if (string != null) break block5;
                        if (!bl2) break block6;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                        DimensionType class_28743 = ((Level)NarrationSupplier).method_8597();
                        bl = class_28743.hasCeiling();
                        if (string != null) break block7;
                        if (!bl) break block8;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            Minecraft class_3105 = Globals.Minecraft;
            double d = (double)(((IMixinLevel)SaveAllCommand.level).getThunderLevel() * ((IMixinLevel)class_3105.level).getRainLevel()) - 0.9;
            bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        if (string == null) {
            if (bl > false) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    public static List<Entity> getEntities(Predicate<Entity> var0) {
        var1_1 = WorldUtils.longValue ^ 38470378119325L;
        var3_2 = ItemUtils.getString();
        var5_3 = var0;
        var7_4 = Globals.Minecraft;
        if (var7_4.level == null) {
            return new ArrayList<Entity>();
        }
        var4_5 = new ArrayList<Entity>();
        var10_6 = Globals.Minecraft;
        var0 = ((IMixinLevel)var10_6.level).getEntities().method_31803().iterator();
        block0: while (true) {
            v0 = var0;
            while (v0.hasNext()) {
                var6_7 = (Entity)var0.next();
                if (var6_7 == null) {
                    v0 = var0;
                    continue;
                }
                v1 = var5_3;
                if (var3_2 != null) ** GOTO lbl21
                if (v1 != null) {
                    v1 = var5_3;
lbl21:
                    // 2 sources

                    v2 = v1.test(var6_7);
                    if (var3_2 == null) {
                        if (!v2) continue block0;
                    }
                } else {
                    v2 = var4_5.add(var6_7);
                }
                if (var3_2 != null) break block0;
                continue block0;
            }
            break;
        }
        return var4_5;
    }

    public static List<BlockEntity> getBlockEntities(boolean bl) {
        ArrayList<BlockEntity> arrayList;
        block4: {
            long l = longValue ^ 0x755330B15BE9L;
            boolean bl2 = bl;
            arrayList = new ArrayList<BlockEntity>();
            Iterator<LevelChunk> iterator = WorldUtils.getChunks().iterator();
            String string = ItemUtils.getString();
            block0: while (true) {
                Iterator<LevelChunk> iterator2 = iterator;
                block1: while (iterator2.hasNext()) {
                    Iterator iterator3 = iterator.next().method_12214().entrySet().iterator();
                    block2: while (true) {
                        Iterator iterator4;
                        Iterator iterator5 = iterator4 = iterator3;
                        while (true) {
                            if (!iterator5.hasNext()) continue block0;
                            Map.Entry entry = iterator4.next();
                            arrayList.add((BlockEntity)entry.getValue());
                            iterator3 = iterator4;
                            if (string != null) continue block2;
                            if (string != null) continue block1;
                        }
                        break;
                    }
                }
                break;
            }
            if (!bl2) break block4;
            arrayList.sort(Comparator.comparingDouble(class_25862 -> {
                long l = longValue ^ 0x3AE2CEE4085L;
                BlockEntity class_25863 = class_25862;
                Minecraft class_3102 = Globals.Minecraft;
                Entity class_12972 = class_3102.method_1560();
                return class_25863.method_11016().method_46558().method_1022(class_12972.method_73189());
            }));
        }
        return arrayList;
    }

    public static List<BlockPos> getSphere(Vec3i class_23822, float f) {
        long l = longValue ^ 0xD3B4C00770L;
        float f2 = f;
        Vec3i class_23823 = class_23822;
        return WorldUtils.getSphere(class_23823, f2, null);
    }

    public static BlockPos getBlockPos(Vec3 VanillaChestLoot) {
        long l = longValue ^ 0xB635E86C2F1L;
        return new BlockPos(Mth.method_15357((double)VanillaChestLoot.x), Mth.method_15357((double)VanillaChestLoot.y), Mth.method_15357((double)VanillaChestLoot.z));
    }

    public static boolean isReplaceble(BlockPos class_23382) {
        long l = longValue ^ 0x2547BC51F5D6L;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23383 = class_23382;
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23383);
        return ((BlockBehaviour.class_4971)class_26802).method_45474();
    }

    public static List<BlockPos> getSphere(Vec3i class_23822, float f, Predicate<BlockPos> predicate) {
        int n;
        long l = longValue ^ 0x64E6C035F400L;
        float f2 = f;
        Vec3i class_23823 = class_23822;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        String string = ItemUtils.getString();
        int n2 = Mth.method_15386((float)f2);
        Vec3i class_23824 = class_23823;
        int n3 = class_23824.method_10263();
        int n4 = class_23824.method_10264();
        int n5 = class_23824.method_10260();
        int n6 = Math.max(n4 - n2, WorldUtils.getMinY());
        int n7 = Math.min(n4 + n2, WorldUtils.getMaxY());
        BlockPos.class_2339 class_23392 = new BlockPos.class_2339();
        int n8 = n = n3 - n2;
        block0: while (true) {
            int n9 = n3 + n2;
            block1: while (n8 <= n9) {
                int n10 = n5 - n2;
                block2: while (true) {
                    int n11 = n5 + n2;
                    block3: while (n10 <= n11) {
                        int n12;
                        int n13 = n6;
                        n9 = n13;
                        n8 = n13;
                        if (string != null) continue block1;
                        int n14 = n9;
                        while (n8 <= n7) {
                            int n15;
                            block7: {
                                block9: {
                                    Predicate<BlockPos> predicate2;
                                    block8: {
                                        int n16 = Mth.method_34954((int)(n3 - n));
                                        int n17 = Mth.method_34954((int)(n4 - n14));
                                        int n18 = Mth.method_34954((int)(n5 - n12));
                                        n15 = n16 + n17 + n18;
                                        if (string != null) continue;
                                        n11 = Mth.method_34954((int)n2);
                                        if (string != null) continue block3;
                                        if (n15 > n11) break block7;
                                        predicate2 = predicate;
                                        class_23392.method_10103(n, n14, n12);
                                        if (string != null) break block8;
                                        if (predicate2 == null) break block9;
                                        predicate2 = predicate;
                                    }
                                    n15 = predicate2.test((BlockPos)class_23392) ? 1 : 0;
                                    if (string != null) continue;
                                    if (n15 == 0) break block7;
                                }
                                arrayList.add(class_23392.method_10062());
                            }
                            n15 = ++n14;
                        }
                        n10 = ++n12;
                        continue block2;
                    }
                    break;
                }
                n8 = ++n;
                continue block0;
            }
            break;
        }
        return arrayList;
    }

    public static void setBool_7(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_155() {
        return boolValue;
    }

    public static boolean isEnabled_156() {
        boolean bl = WorldUtils.isEnabled_155();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7235889997966448180L, -6052380878997524209L, MethodHandles.lookup().lookupClass()).calcLong_10(192063188279386L);
        long l = longValue ^ 0x349F9039CE1FL;
        listOfObject = new Object[118];
        listOfString = new String[118];
        WorldUtils.doVoid_184();
        if (!WorldUtils.isEnabled_156()) {
            WorldUtils.setBool_7(true);
        }
    }

    private static IdentifierException calcclass_151_104(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_196(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 6;
            case 2 -> 43;
            case 3 -> 31;
            case 4 -> 51;
            case 5 -> 57;
            case 6 -> 58;
            case 7 -> 47;
            case 8 -> 53;
            case 9 -> 60;
            case 10 -> 7;
            case 11 -> 12;
            case 12 -> 2;
            case 13 -> 4;
            case 14 -> 23;
            case 15 -> 45;
            case 16 -> 33;
            case 17 -> 25;
            case 18 -> 55;
            case 19 -> 8;
            case 20 -> 20;
            case 21 -> 9;
            case 22 -> 56;
            case 23 -> 41;
            case 24 -> 52;
            case 25 -> 50;
            case 26 -> 36;
            case 27 -> 13;
            case 28 -> 49;
            case 29 -> 61;
            case 30 -> 3;
            case 31 -> 11;
            case 32 -> 16;
            case 33 -> 39;
            case 34 -> 28;
            case 35 -> 0;
            case 36 -> 26;
            case 37 -> 59;
            case 38 -> 29;
            case 39 -> 35;
            case 40 -> 62;
            case 41 -> 30;
            case 42 -> 5;
            case 43 -> 32;
            case 44 -> 44;
            case 45 -> 19;
            case 46 -> 38;
            case 47 -> 14;
            case 48 -> 18;
            case 49 -> 46;
            case 50 -> 27;
            case 51 -> 15;
            case 52 -> 24;
            case 53 -> 40;
            case 54 -> 22;
            case 55 -> 63;
            case 56 -> 42;
            case 57 -> 17;
            case 58 -> 34;
            case 59 -> 10;
            case 60 -> 54;
            case 61 -> 48;
            case 62 -> 37;
            default -> 1;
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
        WorldUtils.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_184() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012\u0001qj()\u0012\u0001f6$&\bJf($3\u000f;7q|";
        objectArray[1] = "x=V\u0019\u0005Mx=AE\tBbvA[\tWe\u0007\u0010\u0001]";
        objectArray[2] = "\tz\u0016Ui@\u0015`\u0014\tsT\u0005c_\u0018w\\\u0003f\u0005UzE\u000f&\u0004\u000frY\u0015&&\u0014iY\u0002]\u0005\u0012wF";
        objectArray[3] = "*E\u0019Gw\u0013*E\u000e\u001b{\u001c0\u000e\u000e\u0005{\t7\u007f_Z)B";
        objectArray[4] = "50@L\u0017E+8Z\u0003_E12BDV^q\u0001DH]Y<0BH";
        objectArray[5] = Boolean.TYPE;
        WorldUtils.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "Hj\u001c\u0016$XHj\u000bJ(WR!\u000bT(BUP[\rz\u0003";
        objectArray[7] = Double.TYPE;
        WorldUtils.listOfString[7] = "java/lang/Double";
        objectArray[8] = Integer.TYPE;
        WorldUtils.listOfString[8] = "java/lang/Integer";
        objectArray[9] = "\u0015K'87r\u0015K0d;}\u000f\u00000z;h\bqa\"i";
        objectArray[10] = ";&\u001d>Wg;&\nb[h!m\n|[}&\u001cZ!\n";
        objectArray[11] = "JO1V\u000e\tJO&\n\u0002\u0006P\u0004&\u0014\u0002\u0013WusK[";
        objectArray[12] = "\u0005V\u00115u\u000f\u0019L\u0013io\u001b\tOXxk\u0013\u000fJ\u00025f\n\u0003\n1wh\u0018\u000bH\u0005";
        objectArray[13] = "Z\u0014#l\u0013oZ\u001440\u001f`@_4.\u001fuG.ezI2";
        objectArray[14] = "+1czO*7+a&U>'(*7Q6!-pz\\/-mq T37mM X2\u00117m8N";
        objectArray[15] = ",%K6DU'*Zy9M4-S0";
        objectArray[16] = "\u0013k\u0017\u0015\u0003]\u000fq\u0015I\u0019I\u001fr^X\u001dA\u0019w\u0004\u0015\u0010X\u00157\u0011X\u0012M\u000fj\u001fI\u0002\u0006\u000bv\u0002W\u0015\u00065T\u0019C\u0018F0|\u0006^\u001d";
        objectArray[17] = Float.TYPE;
        WorldUtils.listOfString[17] = "java/lang/Float";
        objectArray[18] = "pv\u0016O\u0017wpv\u0001\u0013\u001bxj=\u0001\r\u001bmmLSTK";
        objectArray[19] = "@\t\u0006\u0012\u0011{@\t\u0011N\u001dtZB\u0011P\u001da]3@\nD\"";
        objectArray[20] = "\u001c\u0005\u0000%]O\u0002\r\u001aj?S\u0005\u0010";
        objectArray[21] = "\u0016!\"-\u001ex\u001d.3b\u007fv\u0016%78";
        objectArray[22] = "\\0\fVZ\nB8\u0016\u0019\u0017\u0010X2\u000fE\u0006\u001aX%TV\u0000\u0010[8\u0019\u00195\u000bY<\u0013T&\u001aP4\bR\u001a\u001cS\u0010\bE\u0015\u0006";
        objectArray[23] = "\fAAr&:\fAV.*5\u0016\nV0* \u0011{\u0003oz";
        objectArray[24] = "FEQ\u000ej\u0005FEFRf\n\\\u000eFLf\u001f[\u007f\u0013\u00136HKLDSt3\u001b\u0016\u001d\u0011";
        objectArray[25] = "2\\\u000b~Ew.F\t\"_c>EB3[k8@\u0018~Vr4\u0000\r3Tg.]\u0003\"D,*A\u001e<S,\u0014c\u0005(^l\u001eB\u00055Yv\u001eF\u0019>\\A<M\u00045";
        objectArray[26] = Void.TYPE;
        WorldUtils.listOfString[26] = "java/lang/Void";
        objectArray[27] = "\u0018z#\u001563\u0018z4I:<\u000214W:)\u0005@f\tbm";
        objectArray[28] = "\u0003\u001d9p[\u0015\u0003\u001d.,W\u001a\u0019V.2W\u000f\u001e'\u007fk\u000eJ";
        objectArray[29] = "\ro\u0007vt\u0001\ro\u0010*x\u000e\u0017$\u00104x\u001b\u0010UFm._";
        objectArray[30] = "\u001c@OdH'\u0017O^+/?\u0013SXg\n.";
        objectArray[31] = "\u0010e!)W;\u000em;f0:\u001fv6<\u0016<";
        objectArray[32] = "u[F\u0005RBu[QY^Mo\u0010QG^Xha\u0000\u0018\f\u0013?]^JLXD\f\u0001\u0018\u0006";
        objectArray[33] = "O=p$\u00101O=gx\u001c>Uvgf\u001c+R\u000769Ej";
        objectArray[34] = "h1?|'\u0011c>.3D\u001cv8";
        objectArray[35] = "\beMF\u0019\u0018\u0016mW\tt\u0002\u000ftZUV\u0019\rv";
        objectArray[36] = "S8$H~MM0>\u00076MW:&@?V\u0017\r=m?M[57o%VZ-;F>";
        objectArray[37] = "oG\u0005OldoG\u0012\u0013`ku\f\u0012\r`~r}CR9";
        objectArray[38] = "{G_t$7{GH((8a\fH6(-f}\u0019n~";
        objectArray[39] = "\u001c\u0019`//t\u0002\u0011z`L`\u0006\\S us\u000f";
        objectArray[40] = "}\u0017#Q\u0006=c\u001f9\u001ee)g";
        objectArray[41] = "5MO\u0012p`+EU]\rp+";
        objectArray[42] = "oE\b\u0019#0oE\u001fE/?u\u000e\u001f[/*r\u007fN\u000f\u007fa";
        objectArray[43] = "Uo[\u0010T'Vv\u0019\u0010/zYn\u0004\u0007CH\u000b)]P\u001e\u001f\n{\r\u001eL`Pm\u001a\u0007/";
        objectArray[44] = "&&\bs&(!9Ia\u0016y%#y1*o9`\u00072k)p_\u00174,d);\u0017`dnH";
        objectArray[45] = "`uHHJi:c_Q)s3`AQEAg$\u001b\f)(7u_UVr!bF6\u0014-/zO\u000b\u0017/fu!";
        objectArray[46] = "]\u0017M8Wm\u0002IMj>\u032fdNM7\u000e2^J\u0017tYQ";
        objectArray[47] = "a\u0006}\r5$7\u0016dZM.a\u001fd\u00027$`\u0015P\f0/b\u0017\u001c\u0013}<8\u0019~V1\u007f\u007fz{\u0017,#~\u001b-\u00075t\u0006";
        objectArray[48] = "6%[\u001b\u0003\u0006s!\bO{]bgYD\u0017o6#\b\u001d{\u00054j_MF\u00066#P#F\u0003~}W\u001eE\u00017r9\u001e@Iiu\u0004\u001dB\u0000f\u001b\u0000\u001d\u0019\u0000w%E\u0019JT\u000f";
        objectArray[49] = "\u0007\u0016\u001ar-Z\u0019\u001a\u000bg\u0011S\u000f\f\u0006n}a[H_1*6\\L\u001fx.H_\rY1\u0011\b^\t\u00176o\u000b\u001fO^\t/\n\u001b\u0001Yw,K]HflwJ\u0019L\nr{[\fp";
        objectArray[50] = "kk\u000eC\u0007nbs\u0005\u000b:{v~\u001fJa{l\u0002\u001eK^spa\nA^g\u0010";
        objectArray[51] = "_\u0019\u0016 hn\\\u0000T \u00133S\u0018I7\u007f\u0001\u0003T\u0014`\u00137C[Y++4Z\u0019YP.mO\u0002Gm-o\u0006\r)";
        objectArray[52] = "\u0001\r\u0014U\u0000!F\u000bU\u0002})_\u0005I\t*~\u0000X\u0012eMv\u0005\u000fU\u0000\u001d|\u0002U";
        objectArray[53] = "x\u000eYh$B'PY:M\u0567AWYg}\u001d{S\u0003$*~ \u0005\u0010'5\u001c(\u000f\u00047M";
        objectArray[54] = "\u0002]\r=Z\u0015GY^i\"NV\u001f\u000fbN|\u0002ZW:\"SB\u001aV8LMA^\u0010\u0005";
        objectArray[55] = "F\u0019A\u0001|X\u0012Z\u0002\t\u001aCV\n\u0003\u000efEPg\u001c]#KO\u0007\u001e\bhC*";
        objectArray[56] = "(F\"\u001e\u0018kp[e\u0007xc%VE\u0019\u001fv!Ese\u0017k2S X\ng(G\u001e";
        objectArray[57] = "_x\u0018QLD[|L\u00190ST<\u0012N\\a\u0000xH\u0017\b6\u0007|\u000bX\u000fH\u0004=M\u00110";
        objectArray[58] = "WTD\u00181\u0001\b\nDJXV\u000e\\\u0014J\u0013Z\nU\u001eR9Z\b1E@fM\u0016\u0001\u0019H6Xn\bAK`EPME\u00184=TOGY(\u0001\u001f]\u0004SX\u0001U\u000fOJb\u0005\u000fL\u0018)";
        objectArray[59] = "hqUD>,2gB]]=7uXV\njm%\u0005:`h'~R\u0007cjnq";
        objectArray[60] = "q#;7t#.};e\u001dp%:M`a~4'm}Fx2:mj\u001d~5yp}%},;p\u0006qap f|%\"3(\u0000";
        objectArray[61] = "IB:T'*\u0015JjA_\u007f\u001eWdC3MO\u00159\u0019o\u001aMBmZ<e\u0017TzC_";
        objectArray[62] = "In\r\u0005n\u0005W=\u000fHQ\u0007O7j\u0004m\u001b_n\u0014\u0007,]\u0016QT\u0006(\u0013\u0011/WGnZ.oVC ]Pl\u0017\u0005ib";
        objectArray[63] = "\"\u0010\bg'\fx\u0006\u001f~D\u001d}\u0014\u0005u\u0013J'D[\u0019yHm\u001f\u000f$zJ$\u0010";
        objectArray[64] = "u]}9l?6@o4\u0016m#_k\u000f(:\u007f:/c(6'\u0000+9kaD";
        objectArray[65] = "6\u0003EZP\u000fj\u000b\u0015O(Za\u0016\u001bMDh5RA\u0014\u0013?2V\u0002[\u0017A1\u0017D\u0012(";
        objectArray[66] = "m^vfK}4\u0001},vvc\u0019x;\u001aD5\\(dM\u0013jTa7\r~u\u0005\">v";
        objectArray[67] = "g(M*|z8vMx\u0015)31;}i'\",\u001b`N!$1\u001bw\u0015'#r\u0006`-$:0\u0006\u001b/8f=\u0006'd*%7vwk~8+\f#(=0M";
        objectArray[68] = ")&\u000bL\fIvx\u000b\u001ee\u001a}?}\u001b\u0019\u0014l\"]\u0006eOn{@\rY\u0004|8J}\t\u000b(%V\u0007]Hk-0";
        objectArray[69] = "\u0018\u0015m\u0005\u001dh\u001c\u00119Ma\u007f\u0013Qg\u001a\rMG\u0015=C]\u001a@\u0011~\f^dCP8Ea";
        objectArray[70] = "j;:p?ai\u007f0N&msa=\"\u001497>jN;yv8g %z2~Zw}b7yd2y1c\u0001";
        objectArray[71] = "\"\u001a\u0018\rbw!\u0017\u001d\u0001\u0007&%\u00009[{(4\u001d\u0019F\u0007*s\u0012N\u0000is,\u0019\u0004=";
        objectArray[72] = "\u0015wd-\u0000\u007f\\bd$~(\rff9)\u007fR;3k~?\u0010mz+Gv\u0005ms";
        objectArray[73] = "T<fb`S\u0011856\u0018\b\u0000~d=t:T;=b\u0018QV<49\"U\f\u007fcZ";
        objectArray[74] = "oo\u001cMn*zm\u0018\u0018W#~v\u0003\u001b;\u0011*0YEkFhc\b\u0004j>a{\u0003LW";
        objectArray[75] = "p\fgmj\u001ew\u0013&\u007fZDs\u0013ym:  Io`e^#\b))Z";
        objectArray[76] = "\u001fO\u000e\u0007;\u0012@\u0011\u000eURAKVp_\"\u007f&\u0014\tO#\u0011X\u0017H\tj.";
        objectArray[77] = "v=\u0017bRU&7\u00108*U+pLbFgv1\u001d:*\u0001!bM\u007f\u0013B<p@\u0005";
        objectArray[78] = "a\u0002Q|3Z*\u0010\u0012vC\u001a6\u0007\u0015\f-]a\u000e\bh-\t)\u0004i0xXk\u001fS4\"\u001b<|";
        objectArray[79] = "\u0012\u0004aK\rmQ\u0019sFw?D\u0006w}Ih\u0019c3\u0011Id@Y7K\n3#";
        objectArray[80] = "\u000f\u001e\u001fv\f9_\u0014\u0018,t9RSDv\u0018\u000b\u0004\u0016\u001a)K\\\u0001\u0013]`K\"\u0002R\u001b)t";
        objectArray[81] = "=dR\u001c\u000e7b!\u0007O|-lc\\B\u0010\u001f8\"\u0007\u0018CH<$MC\u0012u?&\u0004L|v=fM\u001a\u0002u| \u0004%";
        objectArray[82] = "Jbv>\u0012u_p|q+!]wA'O3]\u000bqu\u0011<Qoq!Y60";
        objectArray[83] = "|% d5F -pqM\u0013+0~s!!\u007ft$*uvxpger\b{1!,M";
        objectArray[84] = "C=,r>m]1=g\u0002dK'0nnV\u001fch78\u0001\u001c2nyz1@:>l\u0002";
        objectArray[85] = "z k9@cyda\u0007Yoczlkk;'%4\u0007\u0005<}\"s9@8.v\u000b";
        objectArray[86] = "DQ\u0018ue\u0016F\u0004S}\u0000\u0010L\u001b]\u001cnM\u001b\u0019@xn\u0019S\u0013!";
        objectArray[87] = "\u000b\u0017\ncNq\b\u000eHc5'\u000b\u0007Q\u007fbsQZ\r,5uQT\u0005p\u000fq\u000b\u0017R";
        objectArray[88] = "ZB6,sFF\u001ep'\u0019\u0018[Rn-u*\n\u00132u%}\n\u00150zzG\u000eOs-\u0019";
        objectArray[89] = "EH$YP(Z\u0019gP+$]\u0014'[W\"[y8\b\u0012,D\u0019:]Y$!";
        objectArray[90] = "u6x\u0004S\u0017kezIl\u0015{y\u001f\u0005P\tc6a\u0006\u0011O*\t!\u0007\u0015\u0001-w\"FSH\u00127#B\u001dOl4b\u0004Tp";
        objectArray[91] = "k+SX\u00011;!T\u0002y16f\bX\u0015\u0003a+S\u0002y;9\u007f\u0004Z\u001a)e{\u0007?";
        objectArray[92] = "l$G6U q(]\"ksb.Y#<$=y\u0000vksz2A\u007fUtesS";
        objectArray[93] = "(,fkU\u001ewrf9<M|5\u0018;Zs\u0011wa#M\u001dot e\u0004\"";
        objectArray[94] = "\u000f%@WP\u0018\rp\u000b_5\u0018\u0003d?SE\u0004j#B\u0000\u0005\u001bP'\u0018CRx";
        objectArray[95] = "!v\u0019\n655|\u0019\u001eV7&k\u0007\u0006*1 \u0006\u0018Uo??f\u001a\u0000$7Z";
        objectArray[96] = "\u001b=%Ez6A+2\\\u0019'D9(WNp\u001eit;$rT2\"\u0006'p\u001d=";
        objectArray[97] = "M\u0019/b>/\n\u001fn5C,\u001f\u0000v5/\u001eKA(jC(\u000fCf){+\u0016\u0001fR";
        objectArray[98] = "m\fs?Arn\u0001v3$#j\u0016CoY*k\u0007eKI2j\u000e\u001fdH-}P\"}\\0bj";
        objectArray[99] = "k]R1\u000f6h\u0019X\u000f\u0016:r\u0007Uc$n6X\u000e\u000fJil_J1\u000fm?\u000b26M56\u001f\fsIfbgKs\u0015/p^\u0002f\u0015&\u000e[\t1C44_Sr\u0014W";
        objectArray[100] = "M\u0015/\u00012\u0016\u001d\u001f([J\u0016\u0010Xt\u0001&$F\u001d*^rsC\u0018m\u0017u\r@Y+^J";
        objectArray[101] = "$INy\u0001GtCI#yGy\u0004\u0015y\u0015u$CO&y\u0018}F\u0005fIDu\u0016\u0010\u001e\u0015N,\u001e\u001f%\t\u0012j\u0015u";
        objectArray[102] = ",%RpV.s`\u0007#$4}\"\\.H\u0006+b\rt\u0018Q.bE8\u001b/-#\u0003q$o,'MvZlma\u0004I";
        objectArray[103] = "~z!~X\u001b*9bv>\b~h\u0019v\u0005[`e}vQ\u0013j\u0004%#\u0000Qq>!yC\u0006\u0012";
        objectArray[104] = "Y\u0017Q` y\t\u001dV:Xy\u0004Z\n`4KY\u001dQ:X}\u0014\u0019\u001a|`~\r[\u001a\u0007 e\u0010\u001fWi>fTYjk&$\u000f@\u0010?eg\u0007&";
        objectArray[105] = "Ja.\u001409\u0018,<\u001eN\u04e7#52L*p_#,V2@";
        objectArray[106] = "\nZ\u0014uOU\tW\u0011y*\u0004\r@\",K\r$Q\u0006(Nk\u000bP\u0019?\u0010V\u0012D\u0004 *";
        objectArray[107] = "hoe/64kv'/Midn:8![2+fot\f5)do.61s'8M";
        objectArray[108] = "*HOIBVu\r\u001a\u001a0L{OA\u0017\\~/\u000e\u001a@\u000e)}_@\n\n\u0014dK]\u00150\u0017*JPON\u0014k\f\u0019p";
        objectArray[109] = "C\u0003%o\u0014UPRi1\u007f\nMEyk\u00138\u0019\u0000!5Ao\u001aP'|\u0007_FXwi\u007f";
        objectArray[110] = "\bya\tw%\u000b`#\t\fx\u0004x>\u001e`JT4dH\fe\u0010}gDb{\u00139!y";
        objectArray[111] = "e!P(\b/:\u007fPza|18 y\u001cu??ku\u001f+:\"\u0011!\\h2D";
        objectArray[112] = "Jx]nO\u000fN|\t&3\u0018A<Wq_*\u0015x\r(\b}\u0012|Ng\f\u0003\u0011=\b.3";
        objectArray[113] = "0@c0\u0001\u0019o\u001ecbhL\tIcgWCyL`q\u0017%e\u001e>>\u000eU`\u001d(~h";
        objectArray[114] = "Lo9@\u0015~\u0000o\u007f\u0013.g\u0017\u0000:\u001a\u00172\u0001f}\u001cVe";
        objectArray[115] = "0\u000f{M\u000e\u007foQ{\u001fg,d\u0016\u001b\u0004\u0007.s\u0007@\u001a_)q\u00162\u001e[}9j+\u0010\u000693W2\u0004\u001b&\tP>D\u001735\u001b,\u0007\u001dCe\u0014x\u001a\u000191W;\u0012g";
        objectArray[116] = "x(L\u001f\u0007F,k\u000f\u0017aGs,\by\u0006@u0\f\u0018PPlgt\u0018\u000fNj.\u0016\u0010\u0005ZzV";
        Object[] objectArray2 = objectArray;
        objectArray[117] = "p\u00149Qli,\u001ciD\u0014<'\u0001gFx\u000esE=\u001f(YtA~P+'w\u00008\u0019\u0014";
    }

    private static Class calcClass_184(long l, long l2) {
        Class<?> clazz = null;
        int n = WorldUtils.calcInt_196(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WorldUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_552(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_553(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_554(long l, long l2) {
        int n = WorldUtils.calcInt_196(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = WorldUtils.calcClass_184(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WorldUtils.calcClass_184(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WorldUtils.calcField_552(clazz3, string2, clazz2)) != null) {
                    WorldUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WorldUtils.calcField_553(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WorldUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WorldUtils.calcClass_184(1532096719843525L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_552(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_553(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_554(long l, long l2) {
        int n = WorldUtils.calcInt_196(l, l2);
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
                clazz3 = WorldUtils.calcClass_184(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WorldUtils.calcClass_184(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WorldUtils.calcMethod_552(clazz, string, clazz2, n2, classArray2)) != null) {
                        WorldUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WorldUtils.calcClass_184(1532096719843525L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WorldUtils.calcMethod_553(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WorldUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WorldUtils.calcClass_184(1532096719843525L, 0L);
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

    private static MethodHandle calcMethodHandle_184(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == 'Q' || c == '\u00c5' || c == '\u00c6') {
                field = WorldUtils.calcField_554(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WorldUtils.calcMethod_554(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_220(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WorldUtils.calcMethodHandle_184(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_227(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtils.class, "calcObject_220", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

