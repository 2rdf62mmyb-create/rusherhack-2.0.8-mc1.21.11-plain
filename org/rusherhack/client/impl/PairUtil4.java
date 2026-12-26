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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.client.Minecraft;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.Mode213;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3Util2;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class PairUtil4
implements IChunkProcessor$Processee {
    private static final long longValue = VectorUtil.calcUtil3_2(5568389906975111635L, 7901507361550740106L, MethodHandles.lookup().lookupClass()).calcLong_10(186624973740458L);
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private PairUtil4() {
    }

    /*
     * Exception decompiling
     */
    private Pair<BlockPos, BlockPos> calcPair_1(BlockPos var1_3) {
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

    private int calcInt_1191(BlockPos class_23382, BlockPos object) {
        int n;
        block22: {
            int n2;
            block23: {
                String string;
                Object pairUtil42;
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l = longValue ^ 0x73920ED2782L;
                                        PairUtil4 pairUtil4 = pairUtil42;
                                        pairUtil42 = object;
                                        object = pairUtil4;
                                        n2 = 3 & 4;
                                        string = Search.getString();
                                        Minecraft class_3102 = Globals.Minecraft;
                                        BlockPos class_23383 = class_23382.method_10095();
                                        ClientLevel NarrationElementOutput = class_3102.level;
                                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                                        BlockPos class_23384 = class_23382.method_10095();
                                        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                                        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23383);
                                        n = ((BlockBehaviour.class_4971)class_26802).method_26220((BlockGetter)NarrationSupplier, class_23384).method_1110();
                                        if (string == null) break block16;
                                        if (n != 0) break block17;
                                        Minecraft SaveAllCommand = Globals.Minecraft;
                                        BlockPos class_23385 = pairUtil42.method_10095();
                                        ClientLevel NarrationThunk = SaveAllCommand.level;
                                        Minecraft class_3105 = Globals.Minecraft;
                                        BlockPos class_23386 = pairUtil42.method_10095();
                                        ClientLevel ScreenNarrationCollector = class_3105.level;
                                        BlockState class_26803 = ((Level)NarrationThunk).method_8320(class_23385);
                                        n = ((BlockBehaviour.class_4971)class_26803).method_26220((BlockGetter)ScreenNarrationCollector, class_23386).method_1110() ? 1 : 0;
                                        if (string == null) break block16;
                                        if (n == 0) {
                                            ++n2;
                                        }
                                    }
                                    Minecraft SaveOffCommand = Globals.Minecraft;
                                    BlockPos class_23387 = class_23382.method_10078();
                                    ClientLevel class_6386 = SaveOffCommand.level;
                                    Minecraft SaveOnCommand = Globals.Minecraft;
                                    BlockPos class_23388 = class_23382.method_10078();
                                    ClientLevel class_6387 = SaveOnCommand.level;
                                    BlockState class_26804 = ((Level)class_6386).method_8320(class_23387);
                                    n = ((BlockBehaviour.class_4971)class_26804).method_26220((BlockGetter)class_6387, class_23388).method_1110() ? 1 : 0;
                                }
                                if (string == null) break block18;
                                if (n != 0) break block19;
                                Minecraft NetherFortressStructure = Globals.Minecraft;
                                BlockPos class_23389 = pairUtil42.method_10078();
                                ClientLevel class_6388 = NetherFortressStructure.level;
                                Minecraft class_3109 = Globals.Minecraft;
                                BlockPos class_233810 = pairUtil42.method_10078();
                                ClientLevel net.minecraft.client.gui.narration.package-info = class_3109.level;
                                BlockState class_26805 = ((Level)class_6388).method_8320(class_23389);
                                n = ((BlockBehaviour.class_4971)class_26805).method_26220((BlockGetter)net.minecraft.client.gui.narration.package-info, class_233810).method_1110() ? 1 : 0;
                                if (string == null) break block18;
                                if (n == 0) {
                                    ++n2;
                                }
                            }
                            Minecraft class_31010 = Globals.Minecraft;
                            BlockPos class_233811 = class_23382.method_10072();
                            ClientLevel class_63810 = class_31010.level;
                            Minecraft class_31011 = Globals.Minecraft;
                            BlockPos class_233812 = class_23382.method_10072();
                            ClientLevel class_63811 = class_31011.level;
                            BlockState class_26806 = ((Level)class_63810).method_8320(class_233811);
                            n = ((BlockBehaviour.class_4971)class_26806).method_26220((BlockGetter)class_63811, class_233812).method_1110() ? 1 : 0;
                        }
                        if (string == null) break block20;
                        if (n != 0) break block21;
                        Minecraft class_31012 = Globals.Minecraft;
                        BlockPos class_233813 = pairUtil42.method_10072();
                        ClientLevel class_63812 = class_31012.level;
                        Minecraft class_31013 = Globals.Minecraft;
                        BlockPos class_233814 = pairUtil42.method_10072();
                        ClientLevel class_63813 = class_31013.level;
                        BlockState class_26807 = ((Level)class_63812).method_8320(class_233813);
                        n = ((BlockBehaviour.class_4971)class_26807).method_26220((BlockGetter)class_63813, class_233814).method_1110() ? 1 : 0;
                        if (string == null) break block20;
                        if (n == 0) {
                            ++n2;
                        }
                    }
                    Minecraft class_31014 = Globals.Minecraft;
                    BlockPos class_233815 = class_23382.method_10067();
                    ClientLevel class_63814 = class_31014.level;
                    Minecraft class_31015 = Globals.Minecraft;
                    BlockPos class_233816 = class_23382.method_10067();
                    ClientLevel class_63815 = class_31015.level;
                    BlockState class_26808 = ((Level)class_63814).method_8320(class_233815);
                    n = ((BlockBehaviour.class_4971)class_26808).method_26220((BlockGetter)class_63815, class_233816).method_1110() ? 1 : 0;
                }
                if (string == null) break block22;
                if (n != 0) break block23;
                Minecraft class_31016 = Globals.Minecraft;
                BlockPos class_233817 = pairUtil42.method_10067();
                ClientLevel class_63816 = class_31016.level;
                Minecraft class_31017 = Globals.Minecraft;
                BlockPos class_233818 = pairUtil42.method_10067();
                ClientLevel class_63817 = class_31017.level;
                BlockState class_26809 = ((Level)class_63816).method_8320(class_233817);
                n = ((BlockBehaviour.class_4971)class_26809).method_26220((BlockGetter)class_63817, class_233818).method_1110() ? 1 : 0;
                if (string == null) break block22;
                if (n == 0) {
                    // empty if block
                }
            }
            n = ++n2;
        }
        return n;
    }

    @Override
    public void process(ChunkPos class_19232, boolean bl) {
        block41: {
            Iterator<Object> iterator;
            ArrayList<Object> arrayList;
            String string;
            block39: {
                Object object;
                int n;
                ArrayList arrayList2;
                PairUtil4 pairUtil4;
                block37: {
                    ChunkPos class_19233;
                    long l = longValue ^ 0x47A47C4DDE15L;
                    string = Search.getString();
                    PairUtil4 pairUtil42 = pairUtil4;
                    Minecraft class_3102 = Globals.Minecraft;
                    ChunkPos class_19234 = class_19233 = class_19232;
                    ClientLevel NarrationElementOutput = class_3102.level;
                    int n2 = class_19233.x;
                    int n3 = class_19234.z;
                    LevelChunk class_28182 = ((Level)NarrationElementOutput).method_8497(n2, n3);
                    if (class_28182.method_12223()) {
                        return;
                    }
                    arrayList = new ArrayList<Object>();
                    arrayList2 = new ArrayList();
                    int n4 = class_28182.method_31607();
                    int n5 = n = 5 >> 3;
                    block0: while (true) {
                        int n6 = class_28182.method_12006().length;
                        block1: while (n5 < n6) {
                            block43: {
                                int n7;
                                block44: {
                                    LevelChunkSection class_28262;
                                    block42: {
                                        LevelChunkSection class_28263;
                                        object = class_28182.method_12006()[n];
                                        if (string == null) break block37;
                                        if (string == null) break block42;
                                        if (object == null) break block43;
                                        class_28262 = class_28263;
                                    }
                                    n7 = class_28262.method_38292();
                                    if (string == null) break block44;
                                    if (n7 != 0 && string != null) break block43;
                                    long cfr_ignored_0 = 0x7FD74C2C327E0EA8L ^ l;
                                    n7 = n4 + n * 16;
                                }
                                int n8 = n7;
                                int n9 = 3 & 4;
                                block2: while (true) {
                                    long cfr_ignored_1 = 0x474793DF7F2F65B3L ^ l;
                                    int n10 = 16;
                                    block3: while (n9 < n10) {
                                        int n11;
                                        int n12 = 5 >> 3;
                                        n6 = n12;
                                        n5 = n12;
                                        if (string == null) continue block1;
                                        int n13 = n6;
                                        while (true) {
                                            int n14;
                                            ArrayList<PairUtil4> arrayList3;
                                            block38: {
                                                long cfr_ignored_2 = 0x474793DF7F2F65B3L ^ l;
                                                if (n5 >= 16) break;
                                                arrayList3 = new ArrayList<PairUtil4>();
                                                int n15 = 2 & 5;
                                                n10 = n15;
                                                n9 = n15;
                                                if (string == null) continue block3;
                                                int n16 = n10;
                                                while (true) {
                                                    int n17;
                                                    block51: {
                                                        int n18;
                                                        BlockPos class_23383;
                                                        block52: {
                                                            BlockPos class_23384;
                                                            BlockPos class_23385;
                                                            block50: {
                                                                PairUtil4 pairUtil43;
                                                                PairUtil4 pairUtil44;
                                                                block49: {
                                                                    block46: {
                                                                        int n19;
                                                                        block48: {
                                                                            block47: {
                                                                                block45: {
                                                                                    long cfr_ignored_3 = 0x474793DF7F2F65B3L ^ l;
                                                                                    if (n9 >= 16) break;
                                                                                    ChunkPos class_19235 = class_19232;
                                                                                    long cfr_ignored_4 = 0x474793DF7F2F65B3L ^ l;
                                                                                    ChunkPos class_19236 = class_19232;
                                                                                    long cfr_ignored_5 = 0x474793DF7F2F65B3L ^ l;
                                                                                    pairUtil4 = new BlockPos(class_19235.x * 16 + n11, n8 + n16, class_19236.z * 16 + n13);
                                                                                    n14 = ((Boolean)ESP.eSP.booleanSetting_7.getValue()).booleanValue() ? 1 : 0;
                                                                                    if (string == null) break block38;
                                                                                    if (string == null) break block45;
                                                                                    if (n14 == 0) break block46;
                                                                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                                                    PairUtil4 pairUtil45 = pairUtil4;
                                                                                    ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                                                                                    Minecraft SaveAllCommand = Globals.Minecraft;
                                                                                    PairUtil4 pairUtil46 = pairUtil4;
                                                                                    ClientLevel NarrationThunk = SaveAllCommand.level;
                                                                                    BlockState class_26802 = ((Level)NarrationSupplier).method_8320((BlockPos)pairUtil45);
                                                                                    n19 = ((BlockBehaviour.class_4971)class_26802).method_26220((BlockGetter)NarrationThunk, (BlockPos)pairUtil46).method_1110() ? 1 : 0;
                                                                                }
                                                                                if (string == null) break block47;
                                                                                if (n19 == false) break block46;
                                                                                Minecraft class_3105 = Globals.Minecraft;
                                                                                BlockPos class_23386 = pairUtil4.method_10084();
                                                                                ClientLevel ScreenNarrationCollector = class_3105.level;
                                                                                Minecraft SaveOffCommand = Globals.Minecraft;
                                                                                BlockPos class_23387 = pairUtil4.method_10084();
                                                                                ClientLevel class_6386 = SaveOffCommand.level;
                                                                                BlockState class_26803 = ((Level)ScreenNarrationCollector).method_8320(class_23386);
                                                                                n19 = ((BlockBehaviour.class_4971)class_26803).method_26220((BlockGetter)class_6386, class_23387).method_1110() ? 1 : 0;
                                                                            }
                                                                            if (string == null) break block48;
                                                                            if (n19 == false) break block46;
                                                                            pairUtil44 = pairUtil42;
                                                                            pairUtil43 = pairUtil4.method_10084();
                                                                            if (string == null) break block49;
                                                                            n19 = pairUtil44.calcInt_1191((BlockPos)pairUtil43, (BlockPos)pairUtil4);
                                                                        }
                                                                        if (n19 == 4) {
                                                                            arrayList3.add(pairUtil4);
                                                                        }
                                                                    }
                                                                    pairUtil44 = pairUtil42;
                                                                    pairUtil43 = pairUtil4;
                                                                }
                                                                class_23385 = pairUtil44.calcPair_2((BlockPos)pairUtil43);
                                                                if (string == null) break block50;
                                                                if (class_23385 == null && string != null) break block51;
                                                                class_23385 = class_23384.getA();
                                                            }
                                                            BlockPos class_23388 = class_23385;
                                                            class_23383 = (BlockPos)class_23384.getB();
                                                            int n20 = Math.abs(class_23388.method_10264() - class_23383.method_10264());
                                                            int n21 = 5 >> 2;
                                                            if (string != null) {
                                                                if (n20 > n21) {
                                                                    n20 = 2 ^ 3;
                                                                } else {
                                                                    n20 = 0;
                                                                    n21 = 1;
                                                                }
                                                            }
                                                            n18 = pairUtil42.calcInt_1191(class_23388, class_23383);
                                                            int n22 = 2;
                                                            if (string == null) break block52;
                                                            if (n18 != n22 && string != null) break block51;
                                                            n18 = 2 & 5;
                                                            n22 = 1;
                                                        }
                                                        int n23 = n18;
                                                        boolean bl2 = 3 >> 2;
                                                        BlockPos class_23389 = class_23383;
                                                        BlockPos[] class_2338Array = BlockPosUtil2.calcclass_2338Array_1(class_23389, bl2);
                                                        int n24 = class_2338Array.length;
                                                        int n25 = 3 & 4;
                                                        while (n25 < n24) {
                                                            int n26;
                                                            block54: {
                                                                Object object2;
                                                                block53: {
                                                                    object2 = class_2338Array[n26];
                                                                    object2 = pairUtil42.calcPair_2((BlockPos)object2);
                                                                    object = object2;
                                                                    if (string == null) break block37;
                                                                    if (string == null) break block53;
                                                                    if (object == null && string != null) break block54;
                                                                    object = ((Pair)object2).getA();
                                                                }
                                                                BlockPos class_233810 = (BlockPos)object;
                                                                object2 = (BlockPos)((Pair)object2).getB();
                                                                n25 = pairUtil42.calcInt_1191(class_233810, (BlockPos)object2);
                                                                if (string == null) continue;
                                                                if (n25 == 2) {
                                                                    ++n23;
                                                                }
                                                            }
                                                            n25 = ++n26;
                                                        }
                                                        n17 = n23;
                                                        if (string == null) continue;
                                                        if (n17 >= 2) {
                                                            arrayList.add(class_23383);
                                                        }
                                                    }
                                                    n17 = n16 += 2;
                                                }
                                                n14 = arrayList3.size();
                                            }
                                            if (string == null) continue;
                                            if (n14 >= (Integer)ESP.eSP.numberSetting_5.getValue() / 2) {
                                                arrayList2.addAll(arrayList3);
                                            }
                                            n14 = ++n13;
                                        }
                                        n9 = ++n11;
                                        continue block2;
                                    }
                                    break;
                                }
                            }
                            n5 = ++n;
                            continue block0;
                        }
                        break;
                    }
                    object = ESP.eSP.numberSetting_10.getValue();
                }
                n = (Integer)object;
                int n27 = n / 2;
                ArrayList arrayList4 = new ArrayList();
                for (BlockPos class_233811 : arrayList) {
                    int n26;
                    block40: {
                        int n29 = 3 ^ 3;
                        iterator = arrayList.iterator();
                        if (string == null) break block39;
                        Iterator iterator2 = iterator;
                        block8: while (true) {
                            Iterator iterator3 = iterator2;
                            while (iterator3.hasNext()) {
                                pairUtil4 = (BlockPos)iterator2.next();
                                n26 = class_233811.equals((Object)pairUtil4) ? 1 : 0;
                                if (string != null) {
                                    double d;
                                    int n28;
                                    if (string != null) {
                                        if (n26 != 0) {
                                            iterator3 = iterator2;
                                            continue;
                                        }
                                        n28 = arrayList4.contains(pairUtil4);
                                    }
                                    if (string != null) {
                                        if (n28 != 0) {
                                            iterator3 = iterator2;
                                            continue;
                                        }
                                        n28 = Math.abs(pairUtil4.method_10264() - class_233811.method_10264());
                                    }
                                    if (string != null) {
                                        if (n28 > n) {
                                            iterator3 = iterator2;
                                            continue;
                                        }
                                        n28 = new BlockPos(pairUtil4.method_10263(), class_233811.method_10264(), pairUtil4.method_10260()).method_19455((Vec3i)class_233811);
                                    }
                                    double d2 = n28;
                                    if (!(d <= (double)n)) continue block8;
                                    ++n29;
                                    if (string == null) break block8;
                                    continue block8;
                                }
                                break block40;
                            }
                            break;
                        }
                        n26 = n29;
                    }
                    if (string != null) {
                        if (n26 >= n) continue;
                        n26 = arrayList4.add(class_233811) ? 1 : 0;
                    }
                    if (string != null) continue;
                }
                arrayList.removeAll(arrayList4);
                arrayList.addAll(arrayList2);
                ESP.eSP.boolValue = 5 >> 2;
                ESP.eSP.list.removeIf(class_23382 -> {
                    long l = longValue ^ 0xB110D362089L;
                    String string = Search.getString();
                    ChunkPos class_19233 = class_19232;
                    class_19232 = class_23382;
                    class_23382 = class_19233;
                    int n = SectionPos.method_18675((int)class_19232.method_10263());
                    BlockPos class_23383 = class_23382;
                    int n2 = ((ChunkPos)class_23383).x;
                    if (string == null) return n != 0;
                    if (n != n2) return 0 != 0;
                    n = SectionPos.method_18675((int)class_19232.method_10260());
                    BlockPos class_23384 = class_23382;
                    n2 = ((ChunkPos)class_23384).z;
                    if (string == null) return n != 0;
                    if (n != n2) return 0 != 0;
                    return (3 & 5) != 0;
                });
                ESP.eSP.list.addAll(arrayList);
                iterator = ESP.eSP.enumSetting_4.getValue();
            }
            if (((Mode213)((Object)iterator)).equals((Object)Mode213.QUADS)) {
                Iterator iterator4;
                Vec3Util2 vec3Util2 = new Vec3Util2();
                Iterator iterator5 = iterator4 = arrayList.iterator();
                while (iterator5.hasNext()) {
                    BlockPos class_233812 = (BlockPos)iterator4.next();
                    iterator5 = iterator4;
                    Vec3Util2 vec3Util22 = vec3Util2;
                    vec3Util22.setclass_238(Shapes.method_1081((double)0.0, (double)0.0, (double)0.0, (double)1.0, (double)1.0, (double)1.0).method_1107().method_996(class_233812));
                    vec3Util22.setclass_238(Shapes.method_1081((double)0.0, (double)0.0, (double)0.0, (double)1.0, (double)1.0, (double)1.0).method_1107().method_996(class_233812.method_10084()));
                    if (string != null) {
                        continue;
                    }
                    break block41;
                }
                vec3Util2.doVoid_341();
                iterator5 = ESP.eSP.hashMap.put(class_19232, vec3Util2);
            }
        }
    }

    private Pair<BlockPos, BlockPos> calcPair_2(BlockPos class_23382) {
        long l = longValue ^ 0x73C1803824BBL;
        String string = Search.getString();
        PairUtil4 pairUtil4 = this;
        Pair<BlockPos, BlockPos> pair = this = pairUtil4.calcPair_1(class_23382);
        if (string != null) {
            if (pair != null) {
                return this;
            }
            pair = this = pairUtil4.calcPair_1(class_23382.method_10084());
        }
        if (string != null) {
            if (pair != null) {
                return this;
            }
            pair = this = pairUtil4.calcPair_1(class_23382.method_10074());
        }
        if (string != null) {
            if (pair != null) {
                return this;
            }
            pair = this = pairUtil4.calcPair_1(class_23382.method_10086(2));
        }
        if (string != null) {
            if (pair != null) {
                return this;
            }
            pair = pairUtil4.calcPair_1(class_23382.method_10087(2));
        }
        return pair;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isActive() {
        long l = longValue ^ 0x2A311FCB19CL;
        String string = Search.getString();
        ESP eSP = ESP.eSP;
        if (string != null) {
            if (eSP == null) return false;
            eSP = ESP.eSP;
        }
        boolean bl = eSP.isToggled();
        if (string == null) return bl;
        if (!bl) return false;
        bl = (Boolean)ESP.eSP.booleanSetting_19.getValue();
        if (string == null) return bl;
        if (!bl) return false;
        return 5 >> 2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[111];
        listOfString = new String[111];
        PairUtil4.doVoid_961();
        map = new HashMap(13);
        long l = longValue ^ 0x4A1B39B5447CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00c1\u0013\u0001\u00ae\u00c3\u00ae\u00e8\u000b\u0089\b\u00d9~Xl\u00f7K";
        int n2 = "\u00c1\u0013\u0001\u00ae\u00c3\u00ae\u00e8\u000b\u0089\b\u00d9~Xl\u00f7K".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        PairUtil4.listOfString[7] = "java/lang/Boolean";
        PairUtil4.listOfString[20] = "java/lang/Void";
        PairUtil4.listOfString[23] = "java/lang/Integer";
        PairUtil4.listOfString[36] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_456(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1192(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x158B;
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
            PairUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1193(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PairUtil4.calcInt_1192(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1367(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1194(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 29;
            case 2 -> 41;
            case 3 -> 24;
            case 4 -> 6;
            case 5 -> 14;
            case 6 -> 17;
            case 7 -> 51;
            case 8 -> 56;
            case 9 -> 7;
            case 10 -> 4;
            case 11 -> 46;
            case 12 -> 32;
            case 13 -> 18;
            case 14 -> 2;
            case 15 -> 39;
            case 16 -> 35;
            case 17 -> 38;
            case 18 -> 27;
            case 19 -> 30;
            case 20 -> 34;
            case 21 -> 19;
            case 22 -> 23;
            case 23 -> 60;
            case 24 -> 28;
            case 25 -> 61;
            case 26 -> 26;
            case 27 -> 16;
            case 28 -> 12;
            case 29 -> 44;
            case 30 -> 36;
            case 31 -> 22;
            case 32 -> 3;
            case 33 -> 45;
            case 34 -> 13;
            case 35 -> 8;
            case 36 -> 15;
            case 37 -> 58;
            case 38 -> 1;
            case 39 -> 5;
            case 40 -> 50;
            case 41 -> 10;
            case 42 -> 9;
            case 43 -> 25;
            case 44 -> 43;
            case 45 -> 11;
            case 46 -> 0;
            case 47 -> 20;
            case 48 -> 59;
            case 49 -> 55;
            case 50 -> 62;
            case 51 -> 49;
            case 52 -> 63;
            case 53 -> 42;
            case 54 -> 48;
            case 55 -> 52;
            case 56 -> 47;
            case 57 -> 40;
            case 58 -> 31;
            case 59 -> 57;
            case 60 -> 21;
            case 61 -> 33;
            case 62 -> 54;
            default -> 37;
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
        PairUtil4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_961() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "n:7B\u0014yr 5\u001e\u000emb#~\u000f\ned&$B\u000faq$~\u04d6";
        objectArray[1] = "F>@&5\u000bF>Wz9\u0004\\uWd9\u0011[\u0004\u0005=i";
        objectArray[2] = "tYa\u0017A\u0016hCcK[\u0002x@(Z\\\u0011~\u0005u\\G\u0017rEa\u0017`\u0006o_oWT";
        objectArray[3] = "b\u001b\tW}\fi\u0014\u0018\u0018\u001c\u0002b\u001f\u001cB";
        objectArray[4] = "4:Bb)l( @>3x8#\u000b/7p>&Qb2t+$\u000b\u033c";
        objectArray[5] = "ViOjOw]f^%2oNaWl";
        objectArray[6] = "B@ihj+IOx'\u0006(GMzh*";
        objectArray[7] = Boolean.TYPE;
        PairUtil4.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "\u001f#h`Rf\u00039j<Hr\u0013:!-Lz\u0015?{`I~\u0000=!\u019f";
        objectArray[9] = "M[hPC>QAj\fY*AB!\u001d^9G\u0007|\u001bE?KGhPs$MEj\u001f_\u0018G]{\u0017_,";
        objectArray[10] = "\u0018$<(\u001f\b\u0004>>t\u0005\u001c\u0014=ue\u0001\u0014\u00128/(\f\r\u001ex=c\f\t\u0002$>(\u0000\u0012\u0013#7cC)\u00181<j\b\u001c\u0015:>K\u0002\u0019\u0002:>";
        objectArray[11] = "l\u000f6\u0012v\u0001l\u000f!Nz\u000evD!Pz\u001bq5t\u000f#";
        objectArray[12] = "% qZT)% f\u0006X&?kf\u0018X38\u001a7G\nx";
        objectArray[13] = "\u00058\u0016B*F\u00058\u0001\u001e&I\u001fs\u0001\u0000&\\\u0018\u0002PZ\u007f\u001f";
        objectArray[14] = "\u0019:w%dw\u0019:`yhx\u0003q`ghm\u0004\u00000:9";
        objectArray[15] = "%F\n%^x%F\u001dyRw?\r\u001dgRb8|L=\u0006";
        objectArray[16] = "amMm<%amZ10*{&Z/0?|W\bzc~";
        objectArray[17] = ")]\u0019&g#5G\u001bz}7%DPky?#A\n&t&/\u00019dz4'C\r";
        objectArray[18] = "\u0014\u0002\u001e3\u001c\u0004\n\n\u0004|s\u0003\f\u0002\u0011\u001e[\u0002\n";
        objectArray[19] = "Y\\He\u0002[EFJ9\u0018OUE\u0001(\u001cGS@[e\u0019CFB\u00019\u0015@RK]e\u0551";
        objectArray[20] = Void.TYPE;
        PairUtil4.listOfString[20] = "java/lang/Void";
        objectArray[21] = "5XQxel)BS$\u007fx9A\u00185{p?DBx~t*F\u0018\u040a";
        objectArray[22] = "Ss\nf=3Ss\u001d:1<I8\u001d$1)NIOqbi";
        objectArray[23] = Integer.TYPE;
        PairUtil4.listOfString[23] = "java/lang/Integer";
        objectArray[24] = "_u)\u0005\fOCo+Y\u0016[Sl`H\u0012SUi:\u0005\u0540";
        objectArray[25] = "3|<mA:\u0005Y<mVf\tV&&Vx\tC!W\u0007'[\bi";
        objectArray[26] = "H\te{O!H\tr'C.RBr9C;U3#f\u001a";
        objectArray[27] = "\u001d\u0011\u000482S\u0003\u0019\u001ewPO\u0004\u0004";
        objectArray[28] = "\u0012(drSw\f ~=>m\u0014%wp\tk\u0017'";
        objectArray[29] = "w\u00076}$Bw\u0007!!(MmL!?(Xj=pkx\u0013";
        objectArray[30] = "J:?Kr`J:(\u0017~oPq(\t~zW\u0000y]-?";
        objectArray[31] = "w{/5{\u0007is5z3\u0007sy-=:\u001c3J+11\u001b~{-1";
        objectArray[32] = "\u0000\u00164\u0005\u0019\u000b\u001c\f6Y\u0003\u001f\f\u000f}H\u0004\f\nJ N\u001f\n\u0006\n4\u0005.\u0010\u001a\t\u0000N\u001f\n\u0006\n4";
        objectArray[33] = "7Oc``z+Ua<zn;V*-}}=\u0013w+f{1Sc`\\z5_a<Aj,Im u";
        objectArray[34] = "x}2',dsr#hOift";
        objectArray[35] = "5\n4}\u001f15\n#!\u0013>/A#?\u0013+(0rfK";
        objectArray[36] = Double.TYPE;
        PairUtil4.listOfString[36] = "java/lang/Double";
        objectArray[37] = "\"{m>aZ>aob{N.b$s|]('\u007fdzC>'Zqz]";
        objectArray[38] = "q-\u001aV2\ro%\u0000\u0019T\u0019h$!Vl";
        objectArray[39] = "{}P\u0002X$euJM?%tnG\u0017\u0019#";
        objectArray[40] = "\u0018n\u001dLXy.K\u001dLO%\"D\u0007\u0007O;\"Q\u0000v\u001eoq\u0014H";
        objectArray[41] = "/\u000eX=~2$\u0001Ir\u001901\nI9\"";
        objectArray[42] = "\u001fQ\u0006{R[\u001fQ\u0011'^T\u0005\u001a\u00119^A\u0002k@f\u0007\u0000";
        objectArray[43] = "_R\u0001e}\"_R\u00169q-E\u0019\u0016'q8BhA{'}";
        objectArray[44] = "\u000b:\u001d`J>\u001e&P./o\f5-*E6\u0003 _u_b^Y\u0010\u007f\u00177P7N,Ag`";
        objectArray[45] = "\n\u001fTs\u000f\u0018\u0018\t\bso\u04cef\u0016S0S\u0003X\u001e\u0017.\u0000j";
        objectArray[46] = "!\u001eYto\u0017qD\u0000c\u0014\u0016i[\u000bmo{*LRjm\tuV\u00067\u0014F\u007f\u001eS9z\u0018,H\u0003\t";
        objectArray[47] = "k[4)b\f7Eo![\u001c?V\u000f-?\u000e?*k.k\u0010+X44?MR";
        objectArray[48] = "\\\\h7V\u0001H\u0006~.8%lqH\u00178\u0011UT\u007f\"E\u0005\u000fBf";
        objectArray[49] = "\u000eRLmC<^\b\u0015z85R\u0016\u0017wT\u0007\u0006RO!\u0005P\u000eRLmC<^\b\u0015z8";
        objectArray[50] = "L=p\u000e:s\u001a:wT[#C5pS\f|\u001bh-?4/\\dtS91Y2";
        objectArray[51] = "\u001eF\u0002(\u001f\u0012HA\u0005r~B\u0011N\u0002u)\u001dI\u0013^\u0019\u0011N\u000e\u001f\u0006u\u001cP\u000bI";
        objectArray[52] = "R\u0012z>\u000bD^N:?iVZCbl>\u0001\u0005\u001e9\u0000VHJD\u007fi\fY\u0004\u0016";
        objectArray[53] = "laj!\u0018hjf1'}\u022f\u0003+mq\u0000mo{7(\u0017\u0016>um{Mx`&;+}vop(r\u0010*`s4J";
        objectArray[54] = "KE\u0018{\u0013rK^B\u001d\u021bCE\u000fC`Q/\u0015U\u001aw*:\u001d\u000b\u0013z\u00148\u0018E\u001e\u001d";
        objectArray[55] = "Lq(i<\u000b\u000bzrj^\u001d\u0017&}d7\u0011.(}t3wM.!8n\u0019\u0013}wh^";
        objectArray[56] = "\fmk:JqXqv{{i\bqff\u0017[\\4>>{m\\4by\u0011o\u000509\u0001";
        objectArray[57] = "\u001d[9T\fmA\u001a=Tk\u022f#\\|O\u0000p\\\bjSR";
        objectArray[58] = "L\u0014p\u001e{l\\\u0014|\u001cAxA\b^\u0017%\u0011O\te\u0018'|Q\u0007g\u0011A,B\\&C/r\u0011\nvs";
        objectArray[59] = "\u0003/X\u0011\u0003M\u00119\u0004\u0011c\u0218o*]\u0012\u0007G\u0005(\u0004\u0016\\?\u0002p\u001d\u0017\n\u0001\n4\u0003Dc";
        objectArray[60] = "\u0000\nr+X\u0016PP+<#\u001f\\N)1O-\b\nqf\u001dz^P7jC\u0016SN2<#K\t\t4-O\u001bSP#V";
        objectArray[61] = "~H4ip{,\u00170w\u001cdp[4rpV&\u001ej-#\u0001rE*)|m\u007f[/\u007f\u001c";
        objectArray[62] = "f#:\u001a,e:b>\u001aK\u02a5X{p\u0005&?%kp\t$";
        objectArray[63] = "J\re}dbJ\u0016?\u001b4S\r\u0001lu79\u001e\r}\u001b%-\u001c\u0011oq6!\r\u007f";
        objectArray[64] = "pjK/\b=dl\u0017ln$y/\u001aq\u0002\u0016/c@'TA)<B'^/wo\u0014wn";
        objectArray[65] = "D\u0017?N\u0015 T\u00173L/'H\u0002?]B\u001cKg<AR7T[5LE!%Z7\u001b\u001emK\u0004dMN]";
        objectArray[66] = "om9:HL?7`-3E3)b _wgm8y\b 17|{SL<)y-3";
        objectArray[67] = "bx\u0018KV?>9\u001cK1\u0554\\$^^V.%x\\\u0002Z";
        objectArray[68] = "u\u001bTq$~)ZPqC\u052eK\u001f\u00011r.%ARg\"";
        objectArray[69] = "S\u001awG\bb\u0003@.Psk\u000f^,]\u001fY[\u001at\u0004L\u000eS\u001awG\bb\u0003@.Ps";
        objectArray[70] = "t^s\u001dy:(\u001fw\u001d\u001e\u04cdJ\u0001w\u000f%jt\u000e;\u000fp";
        objectArray[71] = "3&+)|(c|r>\u0007!obp3k\u0013;&(k7D3&+)|(c|r>\u0007";
        objectArray[72] = "`>\u0015\u001b\u0019M2a\u0011\u0005uRn-\u0015\u0000\u0019`:kO]N7>>MVEY`m\u001b\u0006u";
        objectArray[73] = "E\u0012V;~3P\u000e\u001bu\u001bbB\u001d//\u007f\u000bL\u001c\u0014 }fR\u0012\u0016)\u001b6AIW{uh\u0012\u001f\u0007K";
        objectArray[74] = "&TC\t-=f\u0002N\u0003L86\u0013\u001f\u0002 \nb_AZq]4\r\u0001Y,19\u0013\u0004\u000fL29\u0011C\u0005 ?'\u0014\u0015e";
        objectArray[75] = "F5\u0006|7UV5\n~\rC@#\u001dxlN\\E[{=K^7\u0004ai\u0016'x\u000e)<\u0018I&]\u007fl(";
        objectArray[76] = "&\u001da5\u0016#)\u0005rqx:*\u0003\u000fb\u001a-|\u0018co\u0004(*x`o\u0006o \u0014mq\u00039@";
        objectArray[77] = "\u0015WY;DJH\u001aWo*L\u001fVEdF~K\u0012\u0015:*Q\u0016\u0011\u001boTS\u000f[@\u0003RMI\u0014I}PT\u0003O%{N\u0012LF[yWX\u0017*]g\u0011\u0017\u001eT_~[LrRA8\u0014E\fPXrO)\nN\u001e=FW\bWTf*@\u0012G\u001e2W\u0014\u000eZ_\u0003";
        objectArray[78] = "G\u0010g\u001at\u001c\u0013\fz[E\u0004C\fjF)6\u0017I3\u0019E\\AH;\u0011+\u0002\u0012\u001ek!";
        objectArray[79] = "\u0012L%kpQ[Hr,\u0013]N\n|3\u007fo\u0019H&n+8I\f!d)\u0001_\u0012f2\u0013\t\u001bMa/\u007fYA\u0014vTzXNM-).DS\f\u001c";
        objectArray[80] = "J\u001aJV{'\u0010\u000b\u0004\u0004\u0002+\u0018\u0016[[n\u0019EV\n\u0003\u0002!\u0017\u0014\u0007\\n,\t\u0011Q<m,\u000bV[P`2\u000e\u0000;_m.\t\u0006A\r2*\u0017j";
        objectArray[81] = "\u0003O\u001215{\u0001J\\<R*\u0017ZdZh/JEW(75\u001e\u0018.";
        objectArray[82] = " \u001eAu\"Wa\u0005@wM]$\u0018>p'\u0015:\u001dL/=Agd\u0004 }F \u0016[:)\u001bY^Tz.\\+\u0001N.s%";
        objectArray[83] = "ME\u001c3\u00145XYQ}qwKCK=\u001cDBB,!\u001c\u007fM@A?\u0012}D&\u0011,I<\u0016HO\u007f\u001fl&";
        objectArray[84] = "\u000brA\u001d\u001dq[(\u0018\nfxW6\u001a\u0007\nJ\u0003rB_Z\u001d\u000brA\u001d\u001dq[(\u0018\nf";
        objectArray[85] = "CG0S}\u0019\u0013\u001diD\u0006\u0010\u001f\u0003kIj\"KG1\u0010>u\u001d\u001du\u0012f\u0019\u0010\u0003pD\u0006";
        objectArray[86] = "R{C*]@\u0002!\u001a=&I\u000e?\u00180J{Z{@h\u001c,R{C*]@\u0002!\u001a=&";
        objectArray[87] = "xO2o\u0019ybD$4t`o\u000e$\u000bNl2\u001d!y\u0011vf@X";
        objectArray[88] = "\u00110\u00103XkMq\u00143?\u00fc/o\u0014!\u0004;\u0011`X!Q";
        objectArray[89] = "\u000e\f\u0017\r>\n\\S\u0013\u0013R\u0015\u0000\u001f\u0017\u0016>'TYOIlp\u0016X\u000eK8\u0013\t\b\u001a\u0017R";
        objectArray[90] = "YhLi(6\t2\u0015~S?\u0005,\u0017s?\rQhO$oZYhLi(6\t2\u0015~S";
        objectArray[91] = "\u000f\" \u0019\u0001y\u0004$e\u0016ju\u0012!\u0000\u000e\u000ei\u0019]1\u0005\u0014(\u00141<\u001b\u0011~t";
        objectArray[92] = "ZWyWisOK4\u0019\f0PF$'c)O\b)Kn7J^I";
        objectArray[93] = "C\u0015n\u0017;\u0016Y\u001exLV\tP_B\u001e&\u00159\u0019kKgYWG8\u001d7i";
        objectArray[94] = "[\u0003m^qH[\u001878\u03b3yUI6E3\u0015\u0005\u0013oRHH\\JpC$\u0018\u0006\u0013g8'\u001b\u001aMmT*\u0005\u001f\u001b\r";
        objectArray[95] = "s\u0007(W\n%/F,Wm\u0187M\u0000+\u0015\u0015\"-\\j\u0011\u0015";
        objectArray[96] = "QT\nE>9SQDHYhEA\u007f.cm\u0018^O\\<wL\u00036";
        objectArray[97] = ";\u0004\u0018>jna\u0015Vl\u0013bi\b\t3\u007fP4OSl\u00136<O\u0014/\u007fff\u0016\u0003T\"==K\n=k9j\fi";
        objectArray[98] = "\t\u000eAoYlUOEo>\u02567N\u0001h\u0001cE\u000f\u001ai\u0003";
        objectArray[99] = "0\u0016qf)\u0017%\n<(LN'\u0018;\u007f0H!u;'&K6\n!,0\u0010[";
        objectArray[100] = "m>]!z\u0013m%\u0007G\u04ec\"ct\u0006:8N3._-C[;pV }Y>>[G";
        objectArray[101] = "n\u007f\u001c\rYF~\u007f\u0010\u000fcRcc{Z\t\u000blv\t\u0005\u0013_1\u000fF\u000f[\n?a\u0018\\\rZ\u000f";
        objectArray[102] = "su\u0011~\rJ/4\u0015~j\u04f2MrTe\u0001W2&ByS";
        objectArray[103] = "\u0014-\u001c1@\u0002E)\u0000%y\u0522/|]>\u000bUJ;\u001d3\u000bm";
        objectArray[104] = "C\u0003\u0007sw\u0018\u0013Y^d\f\u0011\u001fG\\i`#K\u0003\u0004>3t\u001dYB2l\u0018\u0010GGd\fEJ\u0000Au`\u0015\u0010YV\u000e";
        objectArray[105] = "[\u0018z\u0006dV\u0018Q4V[\u0007\u001fucX4\u0002\tE\u0004\n4^U\u0019jTg\b\u0005)";
        objectArray[106] = "uV?M7{%\ffZLr)\u0012dW @}_8\rq\u00178_\u007f]2+4\u0011cILx&\u00108P u8\u0015n0";
        objectArray[107] = "N;U\rc\u0007Br\u001cG\u0002\u001eOKLC~EF7@\u001f>D";
        objectArray[108] = "9XI\u001db\u0004-\u0002_\u0004\f\u0014-AL\u0002wynV\u0015\u0005u\u000b1LAX\fD;\u0004\u0014Vb\u001ahRDf";
        objectArray[109] = "\u001eZ8kv*\u001c\u0003<0\u000e%\u0012\u001fahb\u0017NR?\u000f?xD\u001ezco\"\u001d\t\u0001n7y\u001b\u001bkln}@c";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "yE\nC0;)\u001fSTK2%\u0001QY'\u0000qE\u000b\u0000wW'\u001fO\u0002+;*\u0001JTK";
    }

    private static Class calcClass_861(long l, long l2) {
        Class<?> clazz = null;
        int n = PairUtil4.calcInt_1194(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PairUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2583(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2584(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2585(long l, long l2) {
        int n = PairUtil4.calcInt_1194(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = PairUtil4.calcClass_861(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PairUtil4.calcClass_861(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PairUtil4.calcField_2583(clazz3, string2, clazz2)) != null) {
                    PairUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PairUtil4.calcField_2584(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PairUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PairUtil4.calcClass_861(234824203255434L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2583(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2584(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2585(long l, long l2) {
        int n = PairUtil4.calcInt_1194(l, l2);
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
                clazz3 = PairUtil4.calcClass_861(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PairUtil4.calcClass_861(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PairUtil4.calcMethod_2583(clazz, string, clazz2, n2, classArray2)) != null) {
                        PairUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PairUtil4.calcClass_861(234824203255434L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PairUtil4.calcMethod_2584(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PairUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PairUtil4.calcClass_861(234824203255434L, 0L);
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

    private static MethodHandle calcMethodHandle_861(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'E' || c == '\u00c4' || c == 'h' || c == 'K') {
                field = PairUtil4.calcField_2585(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PairUtil4.calcMethod_2585(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1200(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PairUtil4.calcMethodHandle_861(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1368(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PairUtil4.class, "calcInt_1193", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PairUtil4.class, "calcObject_1200", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

