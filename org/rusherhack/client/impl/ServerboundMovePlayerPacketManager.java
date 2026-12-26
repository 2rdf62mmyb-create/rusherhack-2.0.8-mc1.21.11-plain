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
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.SubscriberBaseUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundMovePlayerPacketManager
implements IRotationManager,
Globals {
    private boolean boolValue;
    private float floatValue;
    private boolean boolValue_1;
    private float floatValue_1;
    private boolean boolValue_2;
    private float floatValue_2;
    public float floatValue_3;
    private float floatValue_4;
    private boolean boolValue_3;
    public float floatValue_5;
    private boolean boolValue_4;
    public float floatValue_6;
    private long longValue;
    public float floatValue_7;
    private static int intValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public boolean isEnabled_870() {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue_1 ^ 0x7148245E1508L;
                        int n = ServerboundMovePlayerPacketManager.getInt_60();
                        bl2 = this.boolValue_1;
                        if (n == 0) break block2;
                        if (bl2) break block3;
                        bl = this.boolValue_4;
                        if (n == 0) break block4;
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

    @Override
    public void updateRotation(float f, float f2, float f3) {
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager;
        int n;
        block14: {
            ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2;
            block16: {
                float f4;
                float f5;
                block15: {
                    float f6;
                    float f7;
                    block12: {
                        block13: {
                            ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager3;
                            block9: {
                                block11: {
                                    float f8;
                                    float f9;
                                    block10: {
                                        float f10;
                                        block7: {
                                            block8: {
                                                long l = longValue_1 ^ 0x632BE60A660L;
                                                n = ServerboundMovePlayerPacketManager.getInt_61();
                                                ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager4 = serverboundMovePlayerPacketManager = this;
                                                serverboundMovePlayerPacketManager.floatValue_2 = Mth.method_15393((float)f);
                                                serverboundMovePlayerPacketManager4.floatValue_1 = Mth.method_15393((float)f2);
                                                f = serverboundMovePlayerPacketManager.floatValue;
                                                f2 = serverboundMovePlayerPacketManager4.floatValue_4;
                                                f7 = Mth.method_15381((float)Mth.method_15393((float)serverboundMovePlayerPacketManager4.floatValue), (float)serverboundMovePlayerPacketManager.floatValue_2);
                                                float f11 = f7 - 0.0f;
                                                f10 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                                                if (n != 0) break block7;
                                                if (f10 <= 0) break block8;
                                                f += Math.min(f7, f3);
                                                serverboundMovePlayerPacketManager3 = serverboundMovePlayerPacketManager;
                                                break block9;
                                            }
                                            f9 = f7;
                                            f8 = 0.0f;
                                            if (n != 0) break block10;
                                            float f12 = f9 - f8;
                                            f10 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                                        }
                                        if (f10 >= 0) break block11;
                                        f9 = f;
                                        f8 = Math.max(f7, -f3);
                                    }
                                    f = f9 + f8;
                                }
                                serverboundMovePlayerPacketManager3 = serverboundMovePlayerPacketManager;
                            }
                            f7 = Mth.method_15381((float)Mth.method_15393((float)serverboundMovePlayerPacketManager3.floatValue_4), (float)serverboundMovePlayerPacketManager.floatValue_1);
                            float f13 = f7 - 0.0f;
                            f6 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                            if (n != 0) break block12;
                            if (f6 <= 0) break block13;
                            f2 += Math.min(f7, f3);
                            serverboundMovePlayerPacketManager2 = serverboundMovePlayerPacketManager;
                            break block14;
                        }
                        f5 = f7;
                        f4 = 0.0f;
                        if (n != 0) break block15;
                        float f14 = f5 - f4;
                        f6 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
                    }
                    if (f6 >= 0) break block16;
                    f5 = f2;
                    f4 = Math.max(f7, -f3);
                }
                f2 = f5 + f4;
            }
            serverboundMovePlayerPacketManager2 = serverboundMovePlayerPacketManager;
        }
        serverboundMovePlayerPacketManager2.floatValue_7 = f;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager5 = serverboundMovePlayerPacketManager;
        serverboundMovePlayerPacketManager5.floatValue_3 = f2;
        serverboundMovePlayerPacketManager.boolValue_3 = 3 >> 1;
        serverboundMovePlayerPacketManager5.longValue = System.currentTimeMillis();
        serverboundMovePlayerPacketManager.boolValue_1 = serverboundMovePlayerPacketManager.isEnabled_877();
        if (n != 0) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventInputTick(EventInputTick var1_2) {
        block22: {
            block26: {
                block24: {
                    block25: {
                        block23: {
                            var2_3 = ServerboundMovePlayerPacketManager.longValue_1 ^ 76951871986171L;
                            var4_4 = ServerboundMovePlayerPacketManager.getInt_60();
                            var6_5 = this;
                            v0 = var6_5.isEnabled_880();
                            if (var4_4 == 0) break block23;
                            if (!v0) break block24;
                            v0 = var6_5.boolValue_1;
                        }
                        if (var4_4 == 0) break block25;
                        if (v0) break block26;
                        v0 = var6_5.boolValue_4;
                    }
                    if (v0) break block26;
                }
                return;
            }
            var5_6 = var1_2.getInput();
            var25_8 = Globals.Minecraft;
            var28_9 = var25_8.player;
            var0_1 = ((Entity)var28_9).method_36454();
            var7_10 = Mth.method_15374((double)(var0_1 * 3.1415927f / 180.0f));
            var0_1 = Mth.method_15362((double)(var0_1 * 3.1415927f / 180.0f));
            v1 = var6_5;
            v2 = var5_6;
            var5_7 = v2.getFloat_3();
            var8_11 = v2.getFloat_2();
            var9_13 = var5_7 * var0_1 - var8_11 * var7_10;
            var5_7 = var8_11 * var0_1 + var5_7 * var7_10;
            if (var4_4 == 0) ** GOTO lbl34
            if (v1.boolValue_3) {
                v3 = var6_5.floatValue_7;
            } else {
                v1 = var6_5;
lbl34:
                // 2 sources

                v3 = v1.floatValue_5;
            }
            var0_1 = v3;
            var7_10 = Mth.method_15374((double)(var0_1 * 3.1415927f / 180.0f));
            var0_1 = Mth.method_15362((double)(var0_1 * 3.1415927f / 180.0f));
            v4 = new int[3];
            v4[3 ^ 3] = -1;
            v4[2 ^ 3] = 3 >> 2;
            v4[2] = 3 & 5;
            var8_12 = v4;
            var10_14 = 3.4028235E38f;
            var11_15 = 3 & 4;
            var12_16 = 2 & 5;
            var13_17 = 3 & 4;
            var14_18 = 3 & 4;
            var15_19 = var8_12;
            var16_20 = var8_12.length;
            v5 = var17_21 = 3 ^ 3;
            block0: while (v5 < var16_20) {
                var18_22 = var15_19[var17_21];
                var19_23 = var8_12;
                var20_24 = var8_12.length;
                if (var4_4 != 0) {
                    v6 = 5 >> 3;
                    while (v6 < var20_24) {
                        var22_26 = var19_23[var21_25];
                        var23_27 = (float)var18_22 * var0_1 - (float)var22_26 * var7_10;
                        var24_28 = (float)var22_26 * var0_1 + (float)var18_22 * var7_10;
                        var23_27 = var9_13 - var23_27;
                        var24_28 = var5_7 - var24_28;
                        v7 = var23_27;
                        v8 = var24_28;
                        var23_27 = Mth.method_15355((float)(v7 * v7 + v8 * v8));
                        v5 = var23_27 == var10_14 ? 0 : (var23_27 < var10_14 ? -1 : 1);
                        if (var4_4 == 0) continue block0;
                        if (var4_4 == 0) continue;
                        if (v5 < 0) {
                            var10_14 = var23_27;
                            v9 = var22_26;
                            v10 = 5 >> 2;
                            if (var4_4 != 0) {
                                if (v9 == v10) {
                                    v9 = 4 ^ 5;
                                } else {
                                    v9 = 0;
                                    v10 = 1;
                                }
                            }
                            var11_15 = v9;
                            v11 = var22_26;
                            v12 = -1;
                            if (var4_4 != 0) {
                                if (v11 == v12) {
                                    v11 = 3 & 5;
                                } else {
                                    v11 = 0;
                                    v12 = 1;
                                }
                            }
                            var12_16 = v11;
                            v13 = var18_22;
                            v14 = 2 ^ 3;
                            if (var4_4 != 0) {
                                if (v13 == v14) {
                                    v13 = 2 ^ 3;
                                } else {
                                    v13 = 0;
                                    v14 = 1;
                                }
                            }
                            var13_17 = v13;
                            v15 = var18_22;
                            v16 = -1;
                            if (var4_4 != 0) {
                                if (v15 == v16) {
                                    v15 = 3 & 5;
                                } else {
                                    v15 = 0;
                                    v16 = 1;
                                }
                            }
                            var14_18 = v15;
                        }
                        v6 = ++var21_25;
                    }
                    v5 = ++var17_21;
                    continue;
                }
                break block22;
            }
            var1_2.getInput().forward((boolean)var11_15).backwards((boolean)var12_16).left((boolean)var13_17).right((boolean)var14_18);
        }
    }

    public void doclass_243(Vec3 VanillaChestLoot, BlockPos class_23382, Direction class_23502, float f) {
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager;
        Object object;
        Object object2;
        block3: {
            ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2;
            block4: {
                float f2;
                long l = longValue_1 ^ 0x7884E1A46B56L;
                serverboundMovePlayerPacketManager2 = object3;
                Object object3 = BlockHitResultUtil.calcclass_243_7(class_23382, class_23502);
                int n = ServerboundMovePlayerPacketManager.getInt_60();
                Object object4 = object3 = (Object)RotationUtils.getRotations(VanillaChestLoot, (Vec3)object3);
                object2 = object4[2 & 5];
                object = object4[4 ^ 5];
                if (!serverboundMovePlayerPacketManager2.isEnabled_877()) break block4;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                float f3 = f2 = ((Entity)class_7462).method_36454();
                while (true) {
                    block9: {
                        block11: {
                            Direction class_23503;
                            BlockHitResult class_39652;
                            block10: {
                                HitResult.class_240 DataGenerator;
                                HitResult.class_240 DataProvider;
                                block5: {
                                    block6: {
                                        block8: {
                                            Direction class_23504;
                                            block7: {
                                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                                if (!(f3 < ((Entity)ChatTypeDecoration).method_36454() + 360.0f)) break;
                                                serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
                                                if (n == 0) break block3;
                                                class_39652 = serverboundMovePlayerPacketManager.calcclass_3965_1(VanillaChestLoot, class_23382, f2, (float)object);
                                                DataProvider = class_39652.method_17783();
                                                DataGenerator = HitResult.class_240.MISS;
                                                if (n == 0) break block5;
                                                if (DataProvider == DataGenerator) break block6;
                                                class_23504 = class_23502;
                                                if (n == 0) break block7;
                                                if (class_23504 == null) break block8;
                                                class_23504 = class_23502;
                                            }
                                            if (class_23504 != class_39652.method_17780()) break block6;
                                        }
                                        object2 = f2;
                                        serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
                                        break block3;
                                    }
                                    class_39652 = serverboundMovePlayerPacketManager2.calcclass_3965_1(VanillaChestLoot, class_23382, f2 - 45.0f, (float)object);
                                    DataProvider = class_39652.method_17783();
                                    DataGenerator = HitResult.class_240.MISS;
                                }
                                if (DataProvider == DataGenerator) break block9;
                                class_23503 = class_23502;
                                if (n == 0) break block10;
                                if (class_23503 == null) break block11;
                                class_23503 = class_23502;
                            }
                            if (class_23503 != class_39652.method_17780()) break block9;
                        }
                        object2 = f2 - 45.0f;
                        serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
                        break block3;
                    }
                    f3 = f2 + 90.0f;
                }
            }
            serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
        }
        serverboundMovePlayerPacketManager.updateRotation((float)object2, (float)object, f);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-999)
    private void setEventPlayerUpdate(EventPlayerUpdate var1_1) {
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

    @Override
    public void updateRotation(BlockPos class_23382, Direction class_23502, float f) {
        long l = longValue_1 ^ 0x3726AB73FEA7L;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2 = ((Entity)class_7462).method_33571();
        serverboundMovePlayerPacketManager.doclass_243((Vec3)serverboundMovePlayerPacketManager2, class_23382, class_23502, f);
    }

    @Override
    public void updateRotation(BlockHitResult object, float f) {
        Vec3 VanillaChestLoot;
        Object object2;
        block4: {
            Vec3 PlayerWallHeadBlock;
            block5: {
                block3: {
                    boolean bl;
                    block2: {
                        long l = longValue_1 ^ 0x266CEE440149L;
                        int n = ServerboundMovePlayerPacketManager.getInt_61();
                        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = object2;
                        object2 = object;
                        object = serverboundMovePlayerPacketManager;
                        PlayerWallHeadBlock = object2.method_17784();
                        bl = PlayerWallHeadBlock.equals((Object)Vec3.ZERO);
                        if (n != 0) break block2;
                        if (bl) break block3;
                        VanillaChestLoot = PlayerWallHeadBlock;
                        if (n != 0) break block4;
                        bl = VanillaChestLoot.equals((Object)Vec3.method_24953((Vec3i)object2.method_17777()));
                    }
                    if (!bl) break block5;
                }
                ((ServerboundMovePlayerPacketManager)object).updateRotation(object2.method_17777(), object2.method_17780(), f);
                return;
            }
            VanillaChestLoot = PlayerWallHeadBlock;
        }
        object2 = RotationUtils.getRotations(VanillaChestLoot);
        ((ServerboundMovePlayerPacketManager)object).updateRotation((float)object2[3 & 4], (float)object2[3 & 5], f);
    }

    @Override
    public void updateRotation(Entity object, float f) {
        Object object2;
        long l = longValue_1 ^ 0x2D9438F24BL;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = object2;
        object2 = object;
        object = serverboundMovePlayerPacketManager;
        boolean bl = 5 >> 2;
        Object serverboundMovePlayerPacketManager2 = object2;
        object2 = RotationUtils.getRotations(BlockHitResultUtil.calcclass_243_4((Entity)serverboundMovePlayerPacketManager2, bl));
        ((ServerboundMovePlayerPacketManager)object).updateRotation((float)object2[2 & 5], (float)object2[3 & 5], f);
    }

    @Deprecated
    public boolean calcBool_48(Entity class_12972, float f, float f2) {
        long l = longValue_1 ^ 0x2A29B4588887L;
        float f3 = f2;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = this;
        float f4 = f3;
        float f5 = f;
        Entity class_12973 = class_12972;
        return BlockHitResultUtil.calcBool_183(class_12973, f5, f4);
    }

    public BlockHitResult calcclass_3965(BlockPos class_23382, float f, float f2) {
        long l = longValue_1 ^ 0x6DA13A7D84C0L;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2 = ((Entity)class_7462).method_33571();
        return serverboundMovePlayerPacketManager.calcclass_3965_1((Vec3)serverboundMovePlayerPacketManager2, class_23382, f, f2);
    }

    @Subscribe(stage=Stage.ALL, priority=-999)
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        block5: {
            ServerboundMovePlayerPacket class_28282;
            block9: {
                Packet<?> class_25962;
                Packet<?> class_25963;
                block8: {
                    boolean bl;
                    block7: {
                        int n;
                        block6: {
                            Object object;
                            block4: {
                                long l = longValue_1 ^ 0x1673EB87CD6L;
                                n = ServerboundMovePlayerPacketManager.getInt_60();
                                class_25963 = object2;
                                Object object2 = eventPacket$Send.getPacket();
                                object = object2;
                                if (n == 0) break block4;
                                if (!(object instanceof ServerboundMovePlayerPacket)) break block5;
                                object = object2;
                            }
                            class_28282 = (ServerboundMovePlayerPacket)object;
                            bl = class_28282.method_36172();
                            if (n == 0) break block6;
                            if (!bl) break block5;
                            bl = eventPacket$Send.getStage().equals((Object)Stage.PRE);
                        }
                        if (n == 0) break block7;
                        if (!bl) break block8;
                        class_25962 = class_25963;
                        if (n == 0) break block9;
                        bl = class_25962.boolValue;
                    }
                    if (bl) {
                        Object object = object2 = (IMixinServerboundMovePlayerPacket)class_28282;
                        object.setYaw(class_25963.floatValue);
                        object.setPitch(class_25963.floatValue_4);
                    }
                }
                class_25962 = class_25963;
            }
            ServerboundMovePlayerPacket class_28283 = class_28282;
            class_25963.floatValue_5 = class_28283.method_12271(-999.0f);
            class_25962.floatValue_6 = class_28283.method_12270(-999.0f);
        }
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block3: {
            Packet<?> class_25962;
            block2: {
                long l = longValue_1 ^ 0x3838E03A383FL;
                int n = ServerboundMovePlayerPacketManager.getInt_60();
                ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = class_25963;
                Packet<?> class_25963 = object;
                object = serverboundMovePlayerPacketManager;
                class_25962 = class_25963 = class_25963.getPacket();
                if (n == 0) break block2;
                if (!(class_25962 instanceof ClientboundPlayerPositionPacket)) break block3;
                class_25962 = class_25963;
            }
            ClientboundPlayerPositionPacket cfr_ignored_0 = (ClientboundPlayerPositionPacket)class_25962;
            ((ServerboundMovePlayerPacketManager)object).boolValue = 3 & 4;
        }
    }

    @Override
    public boolean isLookingAt(BlockPos object, Direction class_23502) {
        block2: {
            block4: {
                Direction class_23503;
                block3: {
                    long l = longValue_1 ^ 0x51EB1C375A28L;
                    int n = ServerboundMovePlayerPacketManager.getInt_61();
                    ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
                    ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2 = object;
                    object = serverboundMovePlayerPacketManager;
                    if ((serverboundMovePlayerPacketManager2 = ((ServerboundMovePlayerPacketManager)object).getLookRaycast((BlockPos)serverboundMovePlayerPacketManager2)).method_17783() == HitResult.class_240.MISS) break block2;
                    class_23503 = class_23502;
                    if (n != 0) break block3;
                    if (class_23503 == null) break block4;
                    class_23503 = class_23502;
                }
                if (class_23503 != serverboundMovePlayerPacketManager2.method_17780()) break block2;
            }
            return true;
        }
        return false;
    }

    public boolean isEnabled_877() {
        long l = longValue_1 ^ 0x54675EBA2879L;
        return (Boolean)SubscriberBaseUtil.subscriberBaseUtil.booleanSetting_1.getValue();
    }

    @Override
    public BlockHitResult getLookRaycast(BlockPos object) {
        long l = longValue_1 ^ 0x5BBE53F4E8C0L;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2 = object;
        Object object2 = object = serverboundMovePlayerPacketManager;
        return ((ServerboundMovePlayerPacketManager)object2).calcclass_3965((BlockPos)serverboundMovePlayerPacketManager2, ((ServerboundMovePlayerPacketManager)object).floatValue_5, ((ServerboundMovePlayerPacketManager)object2).floatValue_6);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe(priority=-999)
    private void setEventTravel(EventTravel var1_1) {
        block6: {
            block4: {
                block5: {
                    var2_2 = ServerboundMovePlayerPacketManager.longValue_1 ^ 73700970835024L;
                    var4_3 = ServerboundMovePlayerPacketManager.getInt_61();
                    v0 = this;
                    this = var1_1;
                    var1_1 = v0;
                    v1 = var1_1.boolValue_1;
                    if (var4_3 != 0) break block4;
                    if (v1) break block5;
                    v1 = var1_1.boolValue_4;
                    if (var4_3 != 0) break block4;
                    if (!v1) break block6;
                }
                v1 = var1_1.isEnabled_880();
            }
            if (!v1) break block6;
            v2 = var1_1;
            if (var4_3 != 0) ** GOTO lbl22
            if (v2.boolValue_3) {
                v3 = var1_1.floatValue_7;
            } else {
                v2 = var1_1;
lbl22:
                // 2 sources

                v3 = v2.floatValue_5;
            }
            this.setYaw(v3);
            v4 = var1_1;
            if (var4_3 != 0) ** GOTO lbl30
            if (v4.boolValue_3) {
                v5 = var1_1.floatValue_3;
            } else {
                v4 = var1_1;
lbl30:
                // 2 sources

                v5 = v4.floatValue_6;
            }
            this.setPitch(v5);
        }
    }

    @Override
    public boolean isLookingAt(Entity object) {
        long l = longValue_1 ^ 0x484564A2A595L;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = serverboundMovePlayerPacketManager2;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2 = object;
        Object object2 = object = serverboundMovePlayerPacketManager;
        float f = object2.floatValue_6;
        float f2 = object.floatValue_5;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager3 = serverboundMovePlayerPacketManager2;
        Object object3 = object2;
        return ((ServerboundMovePlayerPacketManager)object3).calcBool_48((Entity)serverboundMovePlayerPacketManager3, f2, f);
    }

    public ServerboundMovePlayerPacketManager() {
        block0: {
            long l = longValue_1 ^ 0x10F4C66D747BL;
            int n = ServerboundMovePlayerPacketManager.getInt_61();
            ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = this;
            ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager2 = this;
            serverboundMovePlayerPacketManager2.boolValue_3 = 2 & 5;
            serverboundMovePlayerPacketManager2.boolValue_2 = 3 >> 2;
            this.longValue = 0L;
            this.boolValue = 3 & 4;
            serverboundMovePlayerPacketManager.boolValue_1 = this.boolValue;
            serverboundMovePlayerPacketManager.boolValue_4 = 3 >> 2;
            int n2 = n;
            JsonConfigurationUtil.CONST_4221.subscribe(this);
            if (!Setting.isEnabled_2549()) break block0;
            ServerboundMovePlayerPacketManager.setInt_20(++n2);
        }
    }

    private BlockHitResult calcclass_3965_1(Vec3 VanillaChestLoot, BlockPos class_23382, float f, float f2) {
        long l = longValue_1 ^ 0x5E5D78C6829EL;
        int n = ServerboundMovePlayerPacketManager.getInt_61();
        float f3 = f;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = this;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        Vec3 VanillaEntityLoot = PlayerWallHeadBlock.method_1019(Vec3.method_1030((float)f2, (float)f3).method_1021(PlayerWallHeadBlock.method_1022(Vec3.method_24953((Vec3i)class_23382))));
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23383 = class_23382;
        ClientLevel NarrationElementOutput = class_3102.level;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        CollisionContext class_37262 = CollisionContext.method_16195((Entity)((Entity)class_7462));
        ClipContext.class_242 BlockListReport = ClipContext.class_242.NONE;
        ClipContext.class_3960 class_39602 = ClipContext.class_3960.OUTLINE;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23383);
        BlockPos class_23384 = class_23383;
        Vec3 PlayerHeadBlock = VanillaEntityLoot;
        Vec3 PoweredBlock = PlayerWallHeadBlock;
        class_23382 = BlockHitResultUtil.calcclass_3965_16(PoweredBlock, PlayerHeadBlock, class_23384, class_26802, class_39602, BlockListReport, class_37262);
        BlockHitResult class_39652 = class_23382;
        if (n == 0) {
            if (class_39652 == null) {
                Vec3 VanillaFishingLoot = VanillaEntityLoot;
                return BlockHitResult.method_17778((Vec3)VanillaFishingLoot, (Direction)Direction.method_58251((Vec3)VanillaChestLoot.method_1020(VanillaEntityLoot)), (BlockPos)BlockPos.method_49638((Position)VanillaFishingLoot));
            }
            class_39652 = class_23382;
        }
        return class_39652;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void setEventRenderEntityState(EventRenderEntity$State object) {
        long l = longValue_1 ^ 0x13781794CC98L;
        int n = ServerboundMovePlayerPacketManager.getInt_61();
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = object2;
        Object object2 = object;
        object = serverboundMovePlayerPacketManager;
        Object object3 = object2;
        Entity class_12972 = ((EventRenderEntity$State)object3).getEntity();
        boolean bl = class_12972 instanceof LocalPlayer;
        if (n == 0) {
            if (!bl) return;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            Entity class_12973 = class_12972;
            bl = class_12973.equals((Object)class_7462);
        }
        if (!bl) return;
        object2 = ((EventRenderEntity$State)object2).getRenderState();
        Object object4 = object2;
        if (n == 0) {
            if (!(object4 instanceof LivingEntityRenderState)) return;
            object4 = object2;
        }
        LivingEntityRenderState class_100422 = (LivingEntityRenderState)object4;
        if (!((ServerboundMovePlayerPacketManager)object).isEnabled_880()) return;
        LivingEntityRenderState class_100423 = class_100422;
        class_100423.bodyRot = ((ServerboundMovePlayerPacketManager)object).floatValue_7;
        class_100423.xRot = ((ServerboundMovePlayerPacketManager)object).floatValue_3;
    }

    public boolean isEnabled_880() {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue_1 ^ 0x5BBCB5716956L;
                        int n = ServerboundMovePlayerPacketManager.getInt_61();
                        bl2 = this.boolValue_3;
                        if (n != 0) break block2;
                        if (bl2) break block3;
                        bl = this.boolValue_2;
                        if (n != 0) break block4;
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

    @Subscribe(priority=1000, stage=Stage.PRE)
    private void setEventUpdate(EventUpdate object) {
        long l = longValue_1 ^ 0x10FD65BAB56AL;
        ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager = object2;
        Object object2 = object;
        Object object3 = object = serverboundMovePlayerPacketManager;
        ((ServerboundMovePlayerPacketManager)object3).boolValue_2 = ((ServerboundMovePlayerPacketManager)object).boolValue_3;
        ((ServerboundMovePlayerPacketManager)object3).boolValue_3 = ((ServerboundMovePlayerPacketManager)object3).boolValue = 5 >> 3;
        ((ServerboundMovePlayerPacketManager)object).boolValue_4 = ((ServerboundMovePlayerPacketManager)object).boolValue_1;
        ((ServerboundMovePlayerPacketManager)object).boolValue_1 = 3 ^ 3;
    }

    public static void setInt_20(int n) {
        intValue = n;
    }

    public static int getInt_60() {
        return intValue;
    }

    public static int getInt_61() {
        int n = ServerboundMovePlayerPacketManager.getInt_60();
        if (n == 0) {
            return 45;
        }
        return 0;
    }

    static {
        longValue_1 = VectorUtil.calcUtil3_2(-781206256670647260L, 4930470302880073742L, MethodHandles.lookup().lookupClass()).calcLong_10(217759671831533L);
        long l = longValue_1 ^ 0x330793F6D213L;
        listOfObject = new Object[153];
        listOfString = new String[153];
        ServerboundMovePlayerPacketManager.doVoid_468();
        if (ServerboundMovePlayerPacketManager.getInt_60() == 0) {
            ServerboundMovePlayerPacketManager.setInt_20(99);
        }
    }

    private static IdentifierException calcclass_151_220(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_522(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 1;
            case 2 -> 5;
            case 3 -> 21;
            case 4 -> 24;
            case 5 -> 37;
            case 6 -> 16;
            case 7 -> 60;
            case 8 -> 42;
            case 9 -> 32;
            case 10 -> 8;
            case 11 -> 27;
            case 12 -> 0;
            case 13 -> 47;
            case 14 -> 44;
            case 15 -> 25;
            case 16 -> 36;
            case 17 -> 46;
            case 18 -> 14;
            case 19 -> 52;
            case 20 -> 15;
            case 21 -> 43;
            case 22 -> 4;
            case 23 -> 33;
            case 24 -> 13;
            case 25 -> 29;
            case 26 -> 10;
            case 27 -> 28;
            case 28 -> 53;
            case 29 -> 19;
            case 30 -> 30;
            case 31 -> 62;
            case 32 -> 40;
            case 33 -> 17;
            case 34 -> 41;
            case 35 -> 54;
            case 36 -> 26;
            case 37 -> 35;
            case 38 -> 38;
            case 39 -> 58;
            case 40 -> 12;
            case 41 -> 48;
            case 42 -> 51;
            case 43 -> 56;
            case 44 -> 34;
            case 45 -> 39;
            case 46 -> 59;
            case 47 -> 49;
            case 48 -> 6;
            case 49 -> 18;
            case 50 -> 45;
            case 51 -> 50;
            case 52 -> 55;
            case 53 -> 20;
            case 54 -> 63;
            case 55 -> 9;
            case 56 -> 22;
            case 57 -> 11;
            case 58 -> 57;
            case 59 -> 7;
            case 60 -> 2;
            case 61 -> 3;
            case 62 -> 23;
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
        ServerboundMovePlayerPacketManager.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_468() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\nSy1\u0018<\nSnm\u00143\u0010\u0018ns\u0014&\u0017i>&C`";
        objectArray[1] = "{FS=)T{FDa%[a\rD\u007f%Nf|\u0015 }\u0019vOF`7b'\u0017\u0017";
        objectArray[2] = "\u0011GoR \u0003\r]m\u000e:\u0017\u001d^&\u001f>\u001f\u001b[|R;\u001b\u000eY&\u0128";
        objectArray[3] = Integer.TYPE;
        ServerboundMovePlayerPacketManager.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "==g\rQ ==pQ]/'vpO]: \u0007!\u0010\ty";
        objectArray[5] = "\u00199\u00189Ej\u00199\u000feIe\u0003r\u000f{Ip\u0004\u0003^$\u001b;";
        objectArray[6] = "\u001fN\u000eRss\u001fN\u0019\u000e\u007f|\u0005\u0005\u0019\u0010\u007fi\u0002tKI/";
        objectArray[7] = Float.TYPE;
        ServerboundMovePlayerPacketManager.listOfString[7] = "java/lang/Float";
        objectArray[8] = "*71kQQ6-37KE&.x&LV k% WP,+1kpA11?+D";
        objectArray[9] = Boolean.TYPE;
        ServerboundMovePlayerPacketManager.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = "d`\tEWIoo\u0018\n*\\}u\u001aI";
        objectArray[11] = Long.TYPE;
        ServerboundMovePlayerPacketManager.listOfString[11] = "java/lang/Long";
        objectArray[12] = ")\\\u0003]\f:)\\\u0014\u0001\u000053\u0017\u0014\u001f\u0000 4fDFRa";
        objectArray[13] = "kllm\u0004p`c}\"g}ue";
        objectArray[14] = Void.TYPE;
        ServerboundMovePlayerPacketManager.listOfString[14] = "java/lang/Void";
        objectArray[15] = "\u001cRm\u001dq)\u001cRzA}&\u0006\u0019z_}3\u0001h+\u0007/";
        objectArray[16] = "T8'R\u0005IT80\u000e\tFNs0\u0010\tSI\u0002aOP\u0012";
        objectArray[17] = "~JLm\u0019VuE]\"xX~NYx";
        objectArray[18] = "=h\u0004~\u0018J!r\u0006\"\u0002^1qM3\u0006V7t\u0017~\u000bO;4\u0016$\u0003S!41?\u001e^&s\f>?K;v\u0010";
        objectArray[19] = "A9";
        objectArray[20] = "nb\u000by*\u007frx\t%0kb{B44cd~\u0018y9zh>\t!=ducB9=~v\u007f\u001e<vOwu\u0002#\bkb{\t#";
        objectArray[21] = "8^Xzh=8^O&d2\"\u0015O8d'%d\u001ea<b";
        objectArray[22] = "h8&!NQh81}B^rs1cBKu\u0002d<\u001b";
        objectArray[23] = "2K!\u0012\n\f2K6N\u0006\u0003(\u00006P\u0006\u0016/qg\n_U";
        objectArray[24] = "z1\u0003;|\u007fz1\u0014gpp`z\u0014ypeg\u000bD,$/07\u001btbeKfC'";
        objectArray[25] = Double.TYPE;
        ServerboundMovePlayerPacketManager.listOfString[25] = "java/lang/Double";
        objectArray[26] = ".?.=\u0011D.?9a\u001dK4t9\u007f\u001d^3\u0005i\"L";
        objectArray[27] = "\u001a\b_\u0016+m\u001a\bHJ'b\u0000CHT'w\u00072\u001c\fp";
        objectArray[28] = "Yv\u0019O[MYv\u000e\u0013WBC=\u000e\rWWDL_R\u0001\u0010";
        objectArray[29] = "\u000e.F\u001e2\u0004\u000e.QB>\u000b\u0014eQ\\>\u001e\u0013\u0014\u0001\u0007m[";
        objectArray[30] = "HpG8J>HpPdF1R;PzF$UJ\u0002$\u001e`";
        objectArray[31] = "o\t^*\f*o\tIv\u0000%uBIh\u00000r3\u0019=Tz%\u000fFe\u00120^_\u00132Q";
        objectArray[32] = ">]\"D <\"G \u0018:(2Dk\t> 4A1D\u0414";
        objectArray[33] = "\u001f?b{9 \u0003%`'#4\u0013&+6'<\u0015#q{*%\u0019cB9$7\u0011!v";
        objectArray[34] = "=\u001b1)Q\u001b!\u00013uK\u000f1\u0002xdL\u001c7G3qF\u0000&G\u0013qF\u0000&+#t";
        objectArray[35] = "-b/`h)1x-<r=!{f-v5'~<`\u0445";
        objectArray[36] = "\u007fsJN(!\u007fs]\u0012$.e8]\f$;bI\u000fPu|#";
        objectArray[37] = "ec,s^\byy./D\u001cize>@\u0014o\u007f?sM\rc?.+I\u0013~be/I\u0013nt9si\u000bo\u007f?\u000fI\u0013nt9\u0018B\tce2y\u007f\tke.";
        objectArray[38] = "L\u0015w\u00047oL\u0015`X;`V^`F;uQ/2\u001aj7\u0015";
        objectArray[39] = "?w2{\u0018r#m0'\u0002f3n{6\u0006n5k!{\u000bw9+0#\u000fi$v{%\u0006f)`'{/q5k!\u0005\u0006f)`'\u0000\u001ac1q0";
        objectArray[40] = "\u001b\u001c";
        objectArray[41] = "U\u0000\u001a\u001d:\u0005I\u001a\u0018A \u0011Y\u0019SP$\u0019_\u001c\t\u001d)\u0000S\\\u0018E-\u001eN\u0001SC$\u0011C\u0017\u000f\u001d\r\u0006_\u001c\tg:\u0011L\u0017\u0011";
        objectArray[42] = "+\u000e\u0004\bM\r7\u0014\u0006TW\u0019'\u0017MES\u0011!\u0012\u0017\b^\b-R\u0016RV\u00147R\fDU\u001d'\b\u0010\bo\u0014%\u0005\u0006Tv\u00164\t\u0017\u0002}\r-\u0010\u0007CM";
        objectArray[43] = "c\bJW@X\u007f\u0012H\u000bZLo\u0011\u0003\u001a^Di\u0014YWS]eTH\u000fWCx\t\u0003\u001a^Di\u0014YW[C|\u000fYWw[i\u0014Y0\\]y\u000ey\u0010QF";
        objectArray[44] = "\u0000\u001fLwQ\u0007\u001c\u0005N+K\u0013\f\u0006\u0005:O\u001b\n\u0003_wJ\u001f\u001f\u0001\u0005\u050d";
        objectArray[45] = "\u0017-\u0013#\u0002\t\u000b7\u0011\u007f\u0018\u001d\u001b4Zn\u001f\u000e\u001dq\u0007h\u0004\b\u00111\u0013#2\u0013\u00173\u0011l\u001e/\u001d+\u0000d\u001e\u001b";
        objectArray[46] = "O\bSNn,D\u0007B\u0001\u0002/J\u0005@N.";
        objectArray[47] = "\t(b>\u0005\u001f\u00152`b\u001f\u000b\u00051+s\u0018\u0018\u0003t`f\u0012\u0004\u0012tqi\u0007\u000fH\u001fsu\u0019\u001e";
        objectArray[48] = "_\u001c\u0018Xo0C\u0006\u001a\u0004u$S\u0005Q\u0015r7U@\u001a\u0000x+D@\f\u0002|\"U@,\u0002|\"U";
        objectArray[49] = "c^\u0004\ne$\u007fD\u0006V\u007f0oGMG{8iB\u0017\nv!e\u0002\u0002Gt4\u007f_\fVd\u007f|M\u0000Or%\"e.Mo8b\u007f\u0006Va4~N\fQy5AC\u0015AG=mU\u0006VG0oG\u0006P";
        objectArray[50] = "1RM 1v1RZ|=y+\u0019Zb=l,h\u000b6n'";
        objectArray[51] = "=\u00150\u0000/2)\u00181k03*\u00138\u0007\u0002giLoPU 3\u001db\u0013$b-\b_";
        objectArray[52] = "\\ \u0015\u0010\u0015T\f$LH$\u0142e\u007f\u0015\u001a]A\u0018?L\t@";
        objectArray[53] = "4\u0006_S4\u0017&\u0005LARr\u001e6'R/R5\u001d\u001a@,A'";
        objectArray[54] = "\u00063g[)\u0007V7>\u0003\u0018\u0402?o:Y'\u0015D?>\u0007}";
        objectArray[55] = "\u0013'\u001d4\\'\u0016/[2,>\u00175\u00074@\fCq]i,2\u00143\u0000#P7\u001cu\u0006SL8J\"\u00030E \u00118g";
        objectArray[56] = "\r\u0002sbX\u0013HWp-5M\\Do:Y\u007f\r\t1f\u0005(SJ\u007f$Q\u0012\u000fX?/5\u0014\u000bD00\u000eQ^G\u007f]";
        objectArray[57] = "3\u007f=>ys!;`4I-,:0=%\u001fzxiesH\u007f$2e\"3/ l?I";
        objectArray[58] = "\u0002\u0019p\u0017!\"\u0000\u0016n\u0007\\p\u001a\u0012s\u00055|#\u001cs\u00151\u001aC\u0017uW7a\u0013\u0013+\r\\";
        objectArray[59] = "\f`\u0007A\u0016\u0000Na\u001b\u0011)F\u001a`-\u0014V=J#\u0016\u0004E@\nz\u0005\u0019)T\u001e \u0011\r\u0013@Kr\u0019}";
        objectArray[60] = "}\u007fM6DJ<n\u001f`=\u0013 mA?Q!t,\u001af\u0007v-r\u00113Y\u0015$jJ)=Kr{X4@\u000b+hEX";
        objectArray[61] = "\u001aF:oCmJBc7r\u046f#\u0019:e\u000bx^Ycv\u0016";
        objectArray[62] = "S\u00162<]\t\u0003\u0012kdl\r\u0012\u0018d \u0001*\r\bd \r\u0017\ft1f\u0010O\u0007Ot3\u0013\u0000jN\u007f6\u000b\u001c[\u0014qf]pWKg%\u0000\r\u0017\u0012t8l\u0019\u0003H`,V\rV\u001ah\\";
        objectArray[63] = "WTq\u0019n1\u0015Uj\\\n\u054cj\u0017sA5&\u0011Gw\u001foM";
        objectArray[64] = "c\"=\r\u0002\u0010x.5\u0013~Dq8\n\b\u0017DqD!\t\u0006Zzy3\n\u0015H\u001c";
        objectArray[65] = "86~!\u001b1;jz/ d//\u001c?\\`\"SyaJr..98YoB";
        objectArray[66] = "\u0014xP8\b;\u0011p\u0016>x\"\u0010jJ8\u0014\u0010G*\u001bbCG\u0017tKf\t.\ftC0x.\u0013lM/\u0004+\u001b*K_";
        objectArray[67] = "g;Xqx>7?\u0001)I\u016d^c\u0006~qx%f\u000b)$G";
        objectArray[68] = ":P\u001f#wy>\u0013\ne\u0005sF\u0016Os|n;V\u0016`a\u0002";
        objectArray[69] = "`\u0005jI&n0\u00013\u0011\u0017j!\u000b<UzM>\u001b<Uvp?gh\u0016}n5\u001a(OnsYZjCn{$\u001a3Ps\u0017dX?P{j$\u0001,M\u0017~0[8Y-je\t0)";
        objectArray[70] = "6+iO\u001b4f/0\u0017*\u0541\u000fw4M\u0015&t'0\u0013OM";
        objectArray[71] = "blLl\u0001rgd\njq`joRg&70?\r\u000b\u0018`qeFw\u001dh7c";
        objectArray[72] = "n_[&#2/N\tpZk3MW/6Yg\f\fxc\u000ec\u000e]16s#WN,Z3a[N$'s8HSHg14H[5'h'U7";
        objectArray[73] = "]q?0\u007f\u001aXyy6\u000f\u0003Yc%0c1\r'~o\u000f[\u000bu<;r\u001bRf!W2Y^f)*r\u0000M{E>a\u001cSo9;iZU\u001f";
        objectArray[74] = "\u0001 \u000fNsm\u000f:\u0019\rHs\u000f2\u0004\u001c\u001f$UcPp'b\u0001a[\u0000)x\u0017\"";
        objectArray[75] = "z\u007fTIe\u0018\u007fw\u0012O\u0015\tjlGJndx/IEw\u0015y|\u0013\u0015\u0015Zqs\u0011En\nu-K.";
        objectArray[76] = "(4\u0018eG\u0007x0A=v\u0222\u0011hEgI\u0015j8A9\u0013";
        objectArray[77] = "s0X \\?v/[sl=i2\\t\u0017P{qR{\u000e!z\"\b+lnr-\n{\u0017>vsP\u0010";
        objectArray[78] = "\u0015\u0003`^A\n]Q#Up\u0002E\u000b\u0012\u0019O\r]\u0001oY\u0016\u001e@m/\u001b\u001a\u001eH\u0010oB\t\u0003$P-N\t\u000bY\u0010t]\u0014g";
        objectArray[79] = "'s}:B8}}-l.lp}w:B^ 1-`\u0017\ttom:^uqg+<.3okp1\u001fia;&]";
        objectArray[80] = "`I\u0000\u000bOR0MYS~\u022aY\u0015]\tA@\"EYW\u001b";
        objectArray[81] = "\t\u001e=i,\u0000\nB9g\u0017U\u001e\u0007V\u007fh:NDmo{G\u000e\u001d~r\u0017";
        objectArray[82] = "#>Y\u001a,\u001eq?_\u0002I\u0001 ,T\u0014%3}k\u000eKIXw,\u000b\u001er\u001d\"/Ds&\u000bw9\r\u0014)\\};4";
        objectArray[83] = "\u001cmsNf\u0003Li*\u0016W\u0548%2sD.\u0016Xr*W3";
        objectArray[84] = "zz\u00003on\u007frF5\u001fw~h\u001a3sE*,@l\u001f{}n\u001d$c~u(\u001bTv|is\n(st/uz";
        objectArray[85] = "MhOF?gN4KH\u0004&Zq$P{]\n2\u001f@h Jk\f]\u00044^1\u0018I> \u000bc\u00109";
        objectArray[86] = "70*#o\u0005#=+Hp\u0004 6\"$BPciup\u0015S.<\"$$\t ltH";
        objectArray[87] = "/\u0001:h\u0014S;\f;\u0003\u000bR8\u00072o9\u0006{Xj3nV*\u001d2s\u0012S\"[4\u0003TM.\u000092\u000eC~VU?TC{\nnz\u0001@4g>e\u0001T>\u000b*h\u0000?";
        objectArray[88] = "GS\n+Yg\u000f\u0001I ho\u001fMxlW`\u000fQ\u0005,\u000es\u0012=En\u0002s\u001a@\u00057\u0011nv\u0000G;\u0011f\u000b@\u001e(\f\n";
        objectArray[89] = " K\u000e\fFPpOWTw\u0220\u0019\u0014\u000e\u0006\u000eEdTW\u0015\u0013";
        objectArray[90] = "}\u0010&2?N,\u000e)|BK{\b\u0018+>Mj\u0015%*9$\u007f\u001a8+2Xz\u0012~-B^fN(v9\u0018q\rxL";
        objectArray[91] = "9z\u0006N/9i~_\u0016\u001e\u0383\u0000'_^d=z!\u0000M{";
        objectArray[92] = "~\u0015+>3$kN{<\rcdCo8wysD\u001483\u007frKe9`%\")}:1ui\u0013ioc}\u0019";
        objectArray[93] = ")\u0004\b|bN-G\u001d:\u0010O4\u0010\u0007:\u0010\u000b7\u001dX-k[3C\u0002FlN:E\u0015=h\r/\u0003g";
        objectArray[94] = "k8;.XK;<bvi\u01b5Rdf,VY)4br\f";
        objectArray[95] = "4)4}\u0010>v(/8t-d(\n.\u0010?dT?y\u0013)k%>*Iy\t";
        objectArray[96] = ")W\u0001v\u0019U*\r\u000b&x\u000e&\u0012\u0011x\u0014<pUL Ak\"\u0000\u000bx\b\u0017'\bM~x";
        objectArray[97] = "iL<\u001aO[(]nL6\u00024^0\u0013Z0`\u001fkE\rgd\u001d:\rZ\u001a$D)\u00106ZfH)\u0018K\u001a?[4t";
        objectArray[98] = "JGh\t\u000eS\u001cRu^0UJWT\r[YJW\f\t@[\u001e\u00160\u001f\u000b__+";
        objectArray[99] = "\u0000\u001aOY~\u0013P\u001e\u0016\u0001O\u04be9EOS6\u0006D\u0005\u0016@+";
        objectArray[100] = "Z2\u0016~KS\u00079\u0002/6OZ1\u0002ra\u0018\u0005lY\u001eXOV5\u0003d\nNP-";
        objectArray[101] = "\u0010oFEQhRn]\u00005\u01f0-,D\u001d\n\u007fV|@CP\u0014D{\u001a\u0012E.P.H\u001a5";
        objectArray[102] = "\u0010^\t8X!\u0015K\u001f;c\u0559wID|\u000e!K\\\u001f,\f";
        objectArray[103] = "Aw\t\u0015`@\u0003v\u0015E_\u0006Ww*H#\u0016Z\u000bO\u00165\u0004Vv\u000fO&\u0019:b\u001b\u00152\r\u0000vNG:}";
        objectArray[104] = "\\gA~\u001cVYo\u0007xlOXu[~\u0000}\f1\u0001 lJV9P}\u000fCNbJ\u0019\u0005DOnKe\u0000L\th;";
        objectArray[105] = "HJ>\t]+\u001aX-O\"?F[7\u0012N\r\u0012\u0019nD\u001fZHX:E\u00125MG9\u0016\"9FN+\nSkT]mu";
        objectArray[106] = "\\\u0010'kSMNTzac\u0013CU*h\u000f!\u0017\u0013p0[v\u0013\u0016 v\u000f\u000bSO3kcK\u0011C3c\u001e\u000bHP.\u000f";
        objectArray[107] = "n_&\u001eV$|\\5\f0tg_7\u000bK\u0019u\u001c9\u0004RhtOcT0'|@a\u0004Kwx\u001e;o";
        objectArray[108] = "<\u000bDv\u001b2l\u000f\u001d.*$h\u0015?qM(_\u0000\n}C0yiG,VthR\u0002yU;\u0005\u0002\u001dyA1i\u0016\u0010x*";
        objectArray[109] = "\u0010cL\u0005B\"\u0015k\n\u00032;\u0014qV\u0005^\t@5\u000fS27\u0017wQ\u0012N2\u001f1Wb[0\u0003jF\u001e^8El6";
        objectArray[110] = ",q\tfO\u0011e\u007fIas\u000f5vS3$\\o'\u000bas\\kqN3\u000e\u001c2bS";
        objectArray[111] = ")i\u0000'\\(j,Dy`#9-;.\u00181(Q\u00063\u000fv&*\u0002p\u001a0T";
        objectArray[112] = "\u0006]+\u0005\u0017`GLySn9[O'\f\u0002\u000b\u000f\u000e|VS\\\u000b\f-\u0012\u0002!KU>\u000fna\tY>\u0007\u0013!PJ#k";
        objectArray[113] = "R\rn-\u0002 \u001b\u0003.*>>K\n4xim\u0011[l$>m\u0015\r)xC-L\u001e4";
        objectArray[114] = "'a[,Z]:fH0+M;s}5W]6\u000f\u0018kAO:rX2RRVfLhFFlr\u0019:N6";
        objectArray[115] = "I\u0007Qu\u0011L\u0014\fE$lPI\u0004Ey;\u0007\u0017S\u001d\u0015\u000e\u0007X\u0000@+\r]RP";
        objectArray[116] = "a{>\u001c^\u000e1\u007fgDo\u03d6X#`\u0013WH#&mD\u0002w";
        objectArray[117] = "5\u00062EXquJ.Y?\u04a4H\t*_Qe6\u0006*I\u0002";
        objectArray[118] = "gKedeP7O<<T\u0178^@4~3Y\"E<85)b\u0013&;9\u0012'F%tT\u0013,C=heI\"\u0013k\u0004i\u00164P6y)O'MZm=\u00153Y`yhG;)";
        objectArray[119] = "\u0013kb\u001fJqJ?o\u001bw\u039av7~\u001dG-\u00192a\u001e\u0014\u001dKkk\t\u001b`\u000b2x\u0014w I>x\u001c\n`\u0010-epI\u007f\u0014kj\u000b\u0019{J1\u0001";
        objectArray[120] = "XX\f\"\u001b\u0007\u0018\u0014\u0010>|\u03f5%T\u00069\u001c\u0012W\u0014J%\u0000";
        objectArray[121] = "V\u000f_\u001b\"z\u0006\u000b\u0006C\u0013\u017aoP_\u0011jo\u0012\u0010\u0006\u0002w";
        objectArray[122] = "L:\u0006n\u0005bX7\u0007\u0005\u001ac[<\u000ei(7\u0018cY9\u007fgI&\u000eu\u0003bA`\b\u0005";
        objectArray[123] = "pD[,`{)\u0010V(]\u03d3\u0015\u0012V9:gi\u0017^\u007f<\u0017|\u0015B$-ky\u001d\u0004\"]+/\u0007\u0007.fnz\u0004HC2x/\u0012\u0001$=/%\u00108'=|vD\u0001$6lm{W<2).\u000bY&$j\u0015\u0018U*!hdJG9g\u0017~\u001dW('{j\u0010VC";
        objectArray[124] = "\u0012\u001b!\u001cCJSA \u0011;\u001e\u0006VK\u001a]\u001d\u0006PJ\u000bR\r\u0006*h\u0011DA\u0011\u0013w\u001c\u0006\u001ak";
        objectArray[125] = ">\fn-q!|\u0012{\u0010g1-\rlG0k{R\u0000nl>}\u0011q,r+";
        objectArray[126] = "9i\u001d_`VimD\u0007Q\u0420\u0000bLE6_|gD\u00030/<1^\u0000<\u0014yd]OQ\u0012?a[S,RfrF?l\u0010jrNB,Iyo\"T7@kqN@:A\u0000";
        objectArray[127] = "ffX;pDb%M}\u0002Q}gHhxS\u001a#Uc=TasQ=g?ffX;pDb%M}\u0002";
        objectArray[128] = "nG>iWn7\u00133mj\u02a0\u000b\u001b\"kZ2d\u001e=h\t\u00025\u001a?9\u0001ye\u001eacjke\u0002:v\u0016nmD<\u0006";
        objectArray[129] = "\u000b-P\u0003=H\u000fnEEOCwk\u0000S6_\n+Y@+3";
        objectArray[130] = "\u001d\u00133!\u0001x\u000fWn+1&\u0002V>\"]\u0014V\u0010dz\bCR\u00154<]>\u0012L'!1~P@')L>\tS:E";
        objectArray[131] = "\u001cX&JspL\\\u007f\u0012Bc%\u0006\u007f@\"y_\nc@'\t\u0019\\sJ2s\u0015@sOB";
        objectArray[132] = "Y7p8K\u007f\t3)`z\u0432`k-:Em\u001b;)d\u001f";
        objectArray[133] = ")?c\u0017.kpkn\u0013\u0013\u04b0L<:\u0004,jwyo\u0007c\u0007vrj\u001f\u007f6,|:I\u0013n\"zg\bok*<ax";
        objectArray[134] = ":)a58\u0015<<teB\u000ex<b3$\u0019Y'}3\u0007\u0004a\"y%BZc6b#8\\<%}^";
        objectArray[135] = "\\\b^\\E1_TZR~pK\u0011<B\u0002`FmY\u001c\u0014rJ\u0010\u0019E\u0007o&\u0004\r\u001f\u0013{\u001c\u0010XM\u001b\u000b";
        objectArray[136] = "\u000e,4\"\f&\rv>rm}\u0001i$,\u0001OW+xvP\u0018Q*.2\u0001e\u0011s=/m";
        objectArray[137] = "gKhv\u0014Ac\b}0f^v^{LXXy\u000fl7\b\\'U\u00070\u001dU!B|4^@g0";
        objectArray[138] = "tb9dVj$f`<g\u038dM<<xX~vyi{\u0017\u0013p?l}\u000bn0f\u007f`g.rj\u007fh\u001an+yb\u0004\fu\"k|h\u0018x#\u0000";
        objectArray[139] = "O\u0018r1\u00111\u001f\u001c+i \u04a3v@,>\u0018w\rE!iMH\u001f\u0013q<Pr\u000bF#4 ";
        objectArray[140] = "4\u0010B\u0001\u0004V7\u001bR\u001a;\u00011\u001dM\u000elVoM\u0014S;\u000b0\u001bJ]\u0002\b;\u000bQ";
        objectArray[141] = "MT\u0014f\u001e\u001dN\u000e\u001e6\u007fFB\u0011\u0004h\u0013t\u0014SX2C#\u0012R\u000ev\u0013^R\u000b\u001dk\u007f";
        objectArray[142] = "baL\u00035\u00072e\u0015[\u0004\u018f[=\u0011\u0001;\u0015 m\u0015_a~";
        objectArray[143] = "\u000btFb\u0017qJ.Goo%\u001f9;o\u0013+\u000e4vj\u0010'Bu\u0019o\u000f$\u0011E";
        objectArray[144] = "i\u0005p6\\/8\u001b\u007fx!*o\u001dN/],~\u0000s.ZEk\u000fn/Q9n\u0007()!,l\u001bs8])d]uH[58\u000b.3\u001d\"{[\u0014";
        objectArray[145] = "!WPMc=%\u0014E\u000b\u0011,4G\\\bx<1W?Is$bGD\u0019wz8,C\f~|/WGOk:]";
        objectArray[146] = "`DNr\u000fM!U\u001c$v\u0014=VB{\u001a&i\u0017\u0019#Jq0I\u0012w\u0012\u00129QImvLo@[p\u000b\f6SF\u001c";
        objectArray[147] = "&HX\u0014^mvL\u0001Lo\u024f\u001f\u0017X\u001e\u0016xbW\u0001\r\u000b";
        objectArray[148] = "2[\n_\u0013<&V\u000b4\f=%]\u0002X>if\u0002Z\u000bilcAZYR)6B\u00154";
        objectArray[149] = "\tbnH<eYf7\u0010\r\u049f0=nBtpM}7Qi";
        objectArray[150] = "X\u0001z;\"X\u0006\b:kHDUj+o8AC\u0018vd,\u0010";
        objectArray[151] = "MQ\\<jS\u001dU\u0005d[HtP\u001c1k\u001a\u001bU\u000328*I\f\t%7W\tU\u001a8[\u0017KY\u001a0&W\u0012J\u0007\\eH\u0016\f\b'5LHVc";
        Object[] objectArray2 = objectArray;
        objectArray[152] = "%/'o?H8(4sNX9=\b~1#i~3n\"^)' sNJ=}4gt^h/<\u0017";
    }

    private static Class calcClass_415(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundMovePlayerPacketManager.calcInt_522(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundMovePlayerPacketManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1245(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1246(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1247(long l, long l2) {
        int n = ServerboundMovePlayerPacketManager.calcInt_522(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundMovePlayerPacketManager.calcClass_415(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundMovePlayerPacketManager.calcClass_415(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundMovePlayerPacketManager.calcField_1245(clazz3, string2, clazz2)) != null) {
                    ServerboundMovePlayerPacketManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundMovePlayerPacketManager.calcField_1246(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundMovePlayerPacketManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundMovePlayerPacketManager.calcClass_415(1237554207287895L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1245(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1246(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1247(long l, long l2) {
        int n = ServerboundMovePlayerPacketManager.calcInt_522(l, l2);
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
                clazz3 = ServerboundMovePlayerPacketManager.calcClass_415(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundMovePlayerPacketManager.calcClass_415(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundMovePlayerPacketManager.calcMethod_1245(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundMovePlayerPacketManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundMovePlayerPacketManager.calcClass_415(1237554207287895L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundMovePlayerPacketManager.calcMethod_1246(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundMovePlayerPacketManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundMovePlayerPacketManager.calcClass_415(1237554207287895L, 0L);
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

    private static MethodHandle calcMethodHandle_415(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f5' || c == '\u00c1' || c == 'G' || c == 'w') {
                field = ServerboundMovePlayerPacketManager.calcField_1247(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'G' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundMovePlayerPacketManager.calcMethod_1247(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_533(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundMovePlayerPacketManager.calcMethodHandle_415(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_586(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketManager.class, "calcObject_533", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

