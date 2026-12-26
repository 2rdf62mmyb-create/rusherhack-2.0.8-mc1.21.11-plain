/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.CipherUtil6;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Mode8;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoTunnel
extends ToggleableModule {
    private final Timer timer;
    private BlockPos BlockPos;
    private final NumberSetting<Integer> numberSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting_2;
    private List<BlockPos> list;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Integer> numberSetting_3;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting_4;
    private EnumSetting<Mode8> enumSetting;
    private BlockPos class_2338_1;
    private final BooleanSetting booleanSetting_3;
    private final Timer timer_1;
    private BlockPos class_2338_2;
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
     * Enabled aggressive block sorting
     */
    private List<BlockPos> getList() {
        double d;
        long l = longValue ^ 0x4CABFBD6B9CAL;
        AutoTunnel autoTunnel = this;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        long cfr_ignored_1 = 0x5AAD6448BD7D01BCL ^ l;
        int n = 360 / (Integer)autoTunnel.numberSetting.getValue();
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        float f = Math.round(((Entity)class_7462).method_36454() / (float)n) * n;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        Vec3 VanillaChestLoot = ((IMixinEntity)MonsterRoomFeature.player).invokeCalculateViewVector(0.0f, f).method_1021((double)((Float)autoTunnel.numberSetting_2.getValue()).floatValue());
        int[] nArray = AutoTunnel.calcIntArray_1((Integer)autoTunnel.numberSetting_3.getValue());
        String[] stringArray = FastBreak.getStringArray_12();
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
        BlockPos class_23382 = ((Entity)ChatTypeDecoration).method_24515();
        Minecraft class_3105 = Globals.Minecraft;
        LocalPlayer class_7464 = class_3105.player;
        Minecraft SaveOffCommand = Globals.Minecraft;
        LocalPlayer class_7465 = SaveOffCommand.player;
        double d2 = Math.abs(((Entity)class_7464).method_23318() - Math.floor(((Entity)class_7465).method_23318())) - 0.2;
        double d3 = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
        if (stringArray != null) {
            if (d3 > 0) {
                class_23382 = class_23382.method_10084();
            }
            d3 = -nArray[5 >> 3];
        }
        double d4 = d = d3;
        block0: while (true) {
            int n2 = nArray[3 & 5];
            block1: while (true) {
                if (d4 > n2) {
                    return arrayList.stream().distinct().collect(Collectors.toList());
                }
                int n3 = 3 ^ 3;
                while (true) {
                    int n4;
                    int n5;
                    if (n3 < (Integer)autoTunnel.numberSetting_4.getValue()) {
                        int n6 = -nArray[5 >> 3];
                        n2 = n6;
                        d4 = n6;
                        if (stringArray == null) continue block1;
                        n5 = n2;
                    } else {
                        d4 = ++d;
                        continue block0;
                    }
                    while (d4 <= nArray[5 >> 2] && stringArray != null) {
                        int n7;
                        BlockPos class_23383;
                        Vec3 PlayerWallHeadBlock;
                        block16: {
                            float f2;
                            float f3 = f2 = 1.0f;
                            while (f3 <= ((Float)autoTunnel.numberSetting_2.getValue()).floatValue()) {
                                PlayerWallHeadBlock = Vec3Util.calcclass_243(f, f2);
                                class_23383 = class_23382.method_10069((int)PlayerWallHeadBlock.x + d, (int)PlayerWallHeadBlock.y + n4, (int)PlayerWallHeadBlock.z + n5);
                                n7 = autoTunnel.calcBool_128(class_23383) ? 1 : 0;
                                if (stringArray != null) {
                                    if (stringArray != null && n7 != 0) {
                                        arrayList.add(class_23383);
                                    }
                                    f3 = f2 + 1.0f;
                                    continue;
                                }
                                break block16;
                            }
                            n7 = (Integer)autoTunnel.numberSetting.getValue();
                        }
                        if (stringArray == null) continue;
                        if (n7 > 4) {
                            Minecraft SaveOnCommand = Globals.Minecraft;
                            LocalPlayer class_7466 = SaveOnCommand.player;
                            Vec3 VanillaEntityLoot = ((Entity)class_7466).method_73189().method_1031(d, (double)n4, (double)n5);
                            PlayerWallHeadBlock = VanillaEntityLoot.method_1019(VanillaChestLoot);
                            if (stringArray != null) {
                                Minecraft NetherFortressStructure = Globals.Minecraft;
                                class_23383 = new ClipContext(VanillaEntityLoot, PlayerWallHeadBlock, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, (Entity)NetherFortressStructure.player);
                                if ((VanillaEntityLoot = BlockHitResultUtil.calcclass_3965_14((ClipContext)class_23383)).method_17783() == HitResult.class_240.BLOCK) {
                                    n7 = autoTunnel.calcBool_128(VanillaEntityLoot.method_17777()) ? 1 : 0;
                                    if (stringArray == null) continue;
                                    if (n7 != 0) {
                                        arrayList.add(VanillaEntityLoot.method_17777());
                                    }
                                }
                            }
                        }
                        n7 = ++n5;
                    }
                    n3 = ++n4;
                }
                break;
            }
            break;
        }
    }

    private boolean calcBool_128(BlockPos class_23382) {
        boolean bl;
        String[] stringArray;
        block7: {
            AutoTunnel autoTunnel2;
            block8: {
                boolean bl2;
                block5: {
                    block6: {
                        long l = longValue ^ 0x6731E58BA617L;
                        stringArray = FastBreak.getStringArray_12();
                        AutoTunnel autoTunnel = autoTunnel2;
                        Minecraft class_3102 = Globals.Minecraft;
                        BlockPos class_23383 = class_23382;
                        ClientLevel NarrationElementOutput = class_3102.level;
                        autoTunnel2 = ((Level)NarrationElementOutput).method_8320(class_23383);
                        BlockState class_26802 = autoTunnel2;
                        Block class_22482 = ((BlockBehaviour.class_4971)class_26802).method_26204();
                        BlockState class_26803 = autoTunnel2;
                        bl2 = ((BlockBehaviour.class_4971)class_26803).method_26215();
                        if (stringArray == null) break block5;
                        if (bl2) break block6;
                        bl2 = class_22482 instanceof LiquidBlock;
                        if (stringArray == null) break block5;
                        if (bl2) break block6;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        BlockPos class_23384 = class_23382;
                        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                        AutoTunnel autoTunnel3 = autoTunnel2;
                        bl = ((BlockBehaviour.class_4971)autoTunnel3).method_26218((BlockGetter)NarrationSupplier, class_23384).method_1110();
                        if (stringArray == null) break block7;
                        if (!bl) break block8;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            BlockPos class_23385 = class_23382;
            ClientLevel NarrationThunk = SaveAllCommand.level;
            AutoTunnel autoTunnel = autoTunnel2;
            float f = ((BlockBehaviour.class_4971)autoTunnel).method_26214((BlockGetter)NarrationThunk, class_23385) - -1.0f;
            bl = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
        }
        if (stringArray != null) {
            if (bl > false) {
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    public static int[] calcIntArray_1(int n) {
        long l = longValue ^ 0x5324EF503A6DL;
        int n2 = n;
        n = n2 / 2;
        String[] stringArray = FastBreak.getStringArray_12();
        int n3 = n2 % 2;
        if (stringArray != null) {
            n3 = n3 == 0 ? 3 & 5 : 0;
        }
        int n4 = n3;
        int[] nArray = new int[2];
        int n5 = n4;
        if (stringArray != null) {
            n5 = n5 != 0 ? 4 ^ 5 : 0;
        }
        nArray[3 >> 2] = n - n5;
        nArray[3 & 5] = n;
        return nArray;
    }

    public AutoTunnel() {
        long l = longValue ^ 0x4083C1B163B7L;
        String[] stringArray = FastBreak.getStringArray_12();
        long cfr_ignored_0 = 0x74BF95E94EE42469L ^ l;
        long cfr_ignored_1 = 0x5749DCF8E8352D1L ^ l;
        super("AutoTunnel", "Automatically tunnels through blocks", ModuleCategory.WORLD);
        AutoTunnel autoTunnel = this;
        long cfr_ignored_2 = 0x45452761F405B4D3L ^ l;
        this.enumSetting = new EnumSetting<Mode8>("Mode", Mode8.NORMAL);
        AutoTunnel autoTunnel2 = this;
        long cfr_ignored_3 = 0x5FF3C14C7437C387L ^ l;
        autoTunnel.numberSetting_4 = new NumberSetting<Integer>("Height", 2, 2 ^ 3, 5);
        AutoTunnel autoTunnel3 = this;
        long cfr_ignored_4 = 0x72ED19AA75FA905AL ^ l;
        this.numberSetting_3 = new NumberSetting<Integer>("Width", 3 >> 1, 4 ^ 5, 5);
        AutoTunnel autoTunnel4 = this;
        long cfr_ignored_5 = 0xABDF25B634C65B6L ^ l;
        long cfr_ignored_6 = 0x26150C9BE025E208L ^ l;
        this.numberSetting = new NumberSetting<Integer>("Angles", 4, 4, 24);
        AutoTunnel autoTunnel5 = this;
        long cfr_ignored_7 = 0x108B58B0EA33CFAAL ^ l;
        this.numberSetting_2 = new NumberSetting<Float>("Range", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(4.5f));
        AutoTunnel autoTunnel6 = this;
        long cfr_ignored_8 = 0x7922EB9F9720EE0CL ^ l;
        long cfr_ignored_9 = 0x5D52D211331B29A6L ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("Delay", 3 >> 1, 2 & 5, 20);
        AutoTunnel autoTunnel7 = this;
        long cfr_ignored_10 = 0x6CA5D1A7443F2628L ^ l;
        this.booleanSetting_1 = new BooleanSetting("WhileMoving", (2 ^ 3) != 0);
        AutoTunnel autoTunnel8 = this;
        long cfr_ignored_11 = 0x1AB0E138CAB1FCEBL ^ l;
        this.booleanSetting = new BooleanSetting("Rotate", (3 & 5) != 0);
        AutoTunnel autoTunnel9 = this;
        long cfr_ignored_12 = 0xC67F18574DAE17FL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Render", 5 >> 2);
        AutoTunnel autoTunnel10 = this;
        long cfr_ignored_13 = 0x1004738BAF32F8BL ^ l;
        this.booleanSetting_3 = new BooleanSetting("AutoWalk", 3 >> 2);
        AutoTunnel autoTunnel11 = this;
        this.timer = new Timer();
        AutoTunnel autoTunnel12 = this;
        this.timer_1 = new Timer();
        String[] stringArray2 = stringArray;
        if (stringArray2 != null) {
            if (JsonConfigurationUtil.CONST_4222) {
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[3 & 4] = this.enumSetting;
                this.registerSettings(settingArray);
            }
            long cfr_ignored_14 = 0x18112595C874B994L ^ l;
            Setting[] settingArray = new Setting[8];
            settingArray[3 & 4] = this.numberSetting_4;
            settingArray[5 >> 2] = this.numberSetting_3;
            settingArray[2] = this.numberSetting_2;
            settingArray[3] = this.numberSetting_1;
            settingArray[4] = this.booleanSetting_1;
            settingArray[5] = this.booleanSetting;
            long cfr_ignored_15 = 0x34E805D6BA92508CL ^ l;
            settingArray[6] = this.booleanSetting_2;
            long cfr_ignored_16 = 0x6E50BED7A3CDBA1FL ^ l;
            settingArray[7] = this.booleanSetting_3;
            this.registerSettings(settingArray);
        }
    }

    @Override
    public void onDisable() {
        block0: {
            long l = longValue ^ 0xBBF8239FDA2L;
            if (!((Mode8)((Object)this.enumSetting.getValue())).equals((Object)Mode8.BARITONE)) break block0;
            CipherUtil6.doVoid_429();
        }
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        block8: {
            Iterator<BlockPos> iterator;
            AutoTunnel autoTunnel;
            AutoTunnel autoTunnel4;
            AutoTunnel autoTunnel2;
            String[] stringArray;
            long l;
            block13: {
                block14: {
                    block10: {
                        boolean bl;
                        block12: {
                            List<BlockPos> list;
                            block11: {
                                AutoTunnel autoTunnel3;
                                block9: {
                                    l = longValue ^ 0x5BCA9B71CD8FL;
                                    stringArray = FastBreak.getStringArray_12();
                                    autoTunnel3 = autoTunnel2 = autoTunnel4;
                                    if (stringArray == null) break block9;
                                    if (!((Boolean)autoTunnel3.booleanSetting_2.getValue()).booleanValue()) break block10;
                                    autoTunnel3 = autoTunnel2;
                                }
                                list = autoTunnel3.list;
                                if (stringArray == null) break block11;
                                if (list == null) break block10;
                                list = autoTunnel2.list;
                            }
                            bl = list.isEmpty();
                            if (stringArray == null) break block12;
                            if (bl) break block10;
                            autoTunnel = autoTunnel2;
                            if (stringArray == null) break block13;
                            bl = ((Mode8)((Object)autoTunnel.enumSetting.getValue())).equals((Object)Mode8.BARITONE);
                        }
                        if (!bl) break block14;
                    }
                    return;
                }
                EventRender3D eventRender3D2 = eventRender3D;
                eventRender3D2.getMatrixStack().method_22903();
                eventRender3D2.getRenderer().begin(eventRender3D.getMatrixStack());
                eventRender3D2.getRenderer().setLineWidth(2.0f);
                autoTunnel = autoTunnel2;
            }
            Iterator<BlockPos> iterator2 = iterator = autoTunnel.list.iterator();
            while (iterator2.hasNext()) {
                autoTunnel4 = iterator.next();
                if (stringArray != null) {
                    Minecraft class_3102 = Globals.Minecraft;
                    AutoTunnel autoTunnel5 = autoTunnel4;
                    ClientLevel NarrationElementOutput = class_3102.level;
                    boolean bl = ((LevelReader)NarrationElementOutput).method_22347((BlockPos)autoTunnel5);
                    if (stringArray != null) {
                        if (bl) {
                            iterator2 = iterator;
                            continue;
                        }
                        bl = autoTunnel4.equals(autoTunnel2.class_2338_2);
                    }
                    long cfr_ignored_0 = 0x6993327027B130D0L ^ l;
                    int n = ColorUtils.transparency(bl ? Color.RED : Color.CYAN, 50).getRGB();
                    iterator2 = iterator;
                    boolean bl2 = 3 >> 1;
                    eventRender3D.getRenderer().drawBox((BlockPos)autoTunnel4, bl2, bl2, n);
                    continue;
                }
                break block8;
            }
            EventRender3D eventRender3D3 = eventRender3D;
            eventRender3D3.getRenderer().end();
            eventRender3D3.getMatrixStack().method_22909();
        }
    }

    @Subscribe
    private void setEventInputTick_1(EventInputTick object) {
        block4: {
            block3: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0x2D6A222C6DB7L;
                    String[] stringArray = FastBreak.getStringArray_12();
                    AutoTunnel autoTunnel = object2;
                    Object object2 = object;
                    object = autoTunnel;
                    bl = (Boolean)((AutoTunnel)object).booleanSetting_3.getValue();
                    if (stringArray == null) break block2;
                    if (!bl) break block3;
                    bl = ((Mode8)((Object)((AutoTunnel)object).enumSetting.getValue())).equals((Object)Mode8.BARITONE);
                }
                if (!bl) break block4;
            }
            return;
        }
        ((EventInputTick)object2).getInput().forward((2 ^ 3) != 0);
    }

    @Override
    public void onEnable() {
        block0: {
            long l = longValue ^ 0x24137C1AF883L;
            if (!((Mode8)((Object)this.enumSetting.getValue())).equals((Object)Mode8.BARITONE)) break block0;
            CipherUtil6.doVoid_428();
        }
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block44: {
            block43: {
                block41: {
                    block42: {
                        block39: {
                            block40: {
                                block35: {
                                    block37: {
                                        block38: {
                                            block36: {
                                                block33: {
                                                    block34: {
                                                        block26: {
                                                            block31: {
                                                                block32: {
                                                                    block29: {
                                                                        block30: {
                                                                            block28: {
                                                                                block27: {
                                                                                    var2_2 = AutoTunnel.longValue ^ 22092341462047L;
                                                                                    var4_3 = FastBreak.getStringArray_12();
                                                                                    v0 = this;
                                                                                    this = var1_1;
                                                                                    var1_1 = v0;
                                                                                    v1 = ((Mode8)var1_1.enumSetting.getValue()).equals((Object)Mode8.BARITONE);
                                                                                    if (var4_3 != null) {
                                                                                        if (v1) {
                                                                                            CipherUtil6.doInt_5((Integer)var1_1.numberSetting_4.getValue(), (Integer)var1_1.numberSetting_3.getValue());
                                                                                            return;
                                                                                        }
                                                                                        v1 = AutoEat.autoEat.isEnabled_1231();
                                                                                    }
                                                                                    if (var4_3 == null) break block27;
                                                                                    if (v1) break block28;
                                                                                    v1 = AutoTotem.autoTotem.isEnabled_1070();
                                                                                }
                                                                                if (var4_3 == null) break block29;
                                                                                if (!v1) break block30;
                                                                            }
                                                                            Globals.Minecraft.gameMode.method_2925();
                                                                            v2 = var1_1;
                                                                            v2.class_2338_2 = null;
                                                                            v2.class_2338_1 = null;
                                                                            v2.BlockPos = null;
                                                                            return;
                                                                        }
                                                                        v1 = (Boolean)var1_1.booleanSetting_1.getValue();
                                                                    }
                                                                    if (var4_3 == null) break block31;
                                                                    if (!v1) break block32;
                                                                    v1 = PlayerUtils.getInput().hasHorizontalInput();
                                                                    if (var4_3 != null) {
                                                                        if (!v1) {
                                                                            return;
                                                                        } else {
                                                                            ** GOTO lbl35
                                                                        }
                                                                    }
                                                                    break block31;
                                                                }
                                                                v3 = var1_1;
                                                                v4 = v3;
                                                                v3.list = super.getList();
                                                                if (var4_3 == null) break block33;
                                                                v1 = v4.timer.ticksPassed((Integer)var1_1.numberSetting_1.getValue());
                                                            }
                                                            if (!v1) break block34;
                                                            var1_1.BlockPos = null;
                                                            var1_1.list.sort(Comparator.comparing((Function<BlockPos, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, calcFloat_22(net.minecraft.core.BlockPos ), (Lnet/minecraft/BlockPos;)Ljava/lang/Float;)()));
                                                            for (Object v5 : var1_1.list) {
                                                                while (!BlockHitResultUtil.calcBool_182(var5_4 = (BlockPos)v5)) {
                                                                    v5 = var1_1;
                                                                    var1_1.BlockPos = var5_4;
                                                                    if (var4_3 == null) continue;
                                                                    break block26;
                                                                }
                                                            }
                                                            v5 = var1_1;
                                                        }
                                                        v5.timer.reset();
                                                        v6 = var1_1;
                                                        break block35;
                                                    }
                                                    v4 = var1_1;
                                                }
                                                if (var4_3 == null) break block36;
                                                if (v4.class_2338_1 == null) break block37;
                                                v4 = var1_1;
                                            }
                                            v7 = v4;
                                            v8 = v4;
                                            if (var4_3 == null) break block38;
                                            if (!v7.list.contains(v8.class_2338_1)) break block37;
                                            v9 = var1_1;
                                            v7 = v9;
                                            v8 = v9;
                                        }
                                        v8.BlockPos = v7.class_2338_1;
                                    }
                                    v6 = var1_1;
                                }
                                v6.class_2338_2 = var1_1.BlockPos;
                                v10 = var1_1;
                                if (var4_3 == null) break block39;
                                if (v10.BlockPos == null) break block40;
                                var17_5 = Globals.Minecraft;
                                var21_6 = var1_1.BlockPos;
                                var20_7 = var17_5.level;
                                v11 = ((LevelReader)var20_7).method_22347(var21_6);
                                if (var4_3 == null) break block41;
                                if (!v11) break block42;
                            }
                            Globals.Minecraft.gameMode.method_2925();
                            v10 = var1_1;
                        }
                        v10.BlockPos = null;
                        return;
                    }
                    v11 = FastBreak.fastBreak.calcBool_59(var1_1.BlockPos);
                }
                if (var4_3 != null) {
                    if (v11) {
                        return;
                    }
                    v11 = (Boolean)var1_1.booleanSetting.getValue();
                }
                if (v11) {
                    RusherHackAPI.getRotationManager().updateRotation(var1_1.BlockPos);
                }
                this = RusherHackAPI.getRotationManager().getLookRaycast(var1_1.BlockPos);
                v12 /* !! */  = this.method_17783();
                if (var4_3 == null) break block43;
                if (v12 /* !! */  != HitResult.class_240.MISS) break block44;
                v12 /* !! */  = var1_1.booleanSetting.getValue();
            }
            if (((Boolean)v12 /* !! */ ).booleanValue()) {
                return;
            }
            var6_8 = Globals.Minecraft;
            var9_9 = var6_8.player;
            var5_4 = ((Entity)var9_9).method_5735().method_10153();
            this = new BlockHitResult(BlockHitResultUtil.calcclass_243_7(var1_1.BlockPos, (Direction)var5_4), (Direction)var5_4, var1_1.BlockPos, (boolean)(3 & 4));
        }
        Globals.Minecraft.gameMode.method_2902(var1_1.BlockPos, this.method_17780());
        var12_10 = Globals.Minecraft;
        var16_11 = InteractionHand.MAIN_HAND;
        var15_12 = var12_10.player;
        var15_12.method_6104(var16_11);
        var1_1.class_2338_1 = var1_1.BlockPos;
        var1_1.BlockPos = null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoTunnel.longValue = VectorUtil.calcUtil3_2(6064543074863191502L, 7030458023520789990L, MethodHandles.lookup().lookupClass()).calcLong_10(219777593047640L);
                        AutoTunnel.listOfObject = new Object[192];
                        AutoTunnel.listOfString_2 = new String[192];
                        AutoTunnel.doVoid_918();
                        AutoTunnel.map = new HashMap<K, V>(13);
                        var11 = AutoTunnel.longValue ^ 131395898673682L;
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
                        var20_3 = new String[12];
                        var18_4 = 0;
                        var17_5 = "?y\u00e8`\u0004\u00bc\u00d3xI;\u00a5+j\u000fHx\u0010w\u00c2\u00c3L\u008aT\u0090\u00c0\u007f\u00901`\t\u0086\u00feT\u0010k\u00be\u00c6\u0081\u007f\u00fegzr\u00e8\u00035d\u00be\u0087l\u0010\u0018\u00ac\u0099\u00b5\u00f9[\u00a0YV!!\u009a\bT\u00d0\u00e3@xa\u00de\u00c4>!*\u00f5\u00f1)\u00f0f\u00d7\u000bEGR\u0002\u00b1r\u00da\u00e4Q\u00b7fmp\u00ee\u0006\u00fe\u0004\u001aT\u00f5\u00c5\u00dd\u00a8\u008e;\b\u0093\u00ea\u000b\u00ef\u00b2\u008d\\\u0081\u00a8\u00a4\u001bq\u0017\u009c\u00a5\u00ce\u001b2\u0002\u00da&.\u0013=\u0010\u0093R\u0084I\u00fe\u00dd\u00a8\u009b\t\u00a9\u0086\u00ceI\u00a1\u00de\u001e\u0010$\u0082[\u00b1\u0097C<+\u00e5\u00c8\u00da\u00bd\u0084\u00a9\n\u00ef\u00103\u008b\u00b6\u00f2\u0000f\u00bd\u00e0\u0007\u00c5\u00f1\u0010H\u00dfo@\u0010\u009esj/1\u00b4\u00cc3\u00b8z\u0002!\u0011\u00b1\u00c4\u00d8 W\u00b1\u008aEp\u00bcE'e)\u0097B\u0099\u00c2&\u0083[\u007f\u000e\b\u00dc\u00c5\u0088\u00ae\u00c2\u009a\u00a2\u00f7\u00f3\u008d\u008a\u00f0";
                        var19_6 = "?y\u00e8`\u0004\u00bc\u00d3xI;\u00a5+j\u000fHx\u0010w\u00c2\u00c3L\u008aT\u0090\u00c0\u007f\u00901`\t\u0086\u00feT\u0010k\u00be\u00c6\u0081\u007f\u00fegzr\u00e8\u00035d\u00be\u0087l\u0010\u0018\u00ac\u0099\u00b5\u00f9[\u00a0YV!!\u009a\bT\u00d0\u00e3@xa\u00de\u00c4>!*\u00f5\u00f1)\u00f0f\u00d7\u000bEGR\u0002\u00b1r\u00da\u00e4Q\u00b7fmp\u00ee\u0006\u00fe\u0004\u001aT\u00f5\u00c5\u00dd\u00a8\u008e;\b\u0093\u00ea\u000b\u00ef\u00b2\u008d\\\u0081\u00a8\u00a4\u001bq\u0017\u009c\u00a5\u00ce\u001b2\u0002\u00da&.\u0013=\u0010\u0093R\u0084I\u00fe\u00dd\u00a8\u009b\t\u00a9\u0086\u00ceI\u00a1\u00de\u001e\u0010$\u0082[\u00b1\u0097C<+\u00e5\u00c8\u00da\u00bd\u0084\u00a9\n\u00ef\u00103\u008b\u00b6\u00f2\u0000f\u00bd\u00e0\u0007\u00c5\u00f1\u0010H\u00dfo@\u0010\u009esj/1\u00b4\u00cc3\u00b8z\u0002!\u0011\u00b1\u00c4\u00d8 W\u00b1\u008aEp\u00bcE'e)\u0097B\u0099\u00c2&\u0083[\u007f\u000e\b\u00dc\u00c5\u0088\u00ae\u00c2\u009a\u00a2\u00f7\u00f3\u008d\u008a\u00f0".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = AutoTunnel.calcString_915(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00fd\u00c8\u0081)0a7\u0010\"\u009e\u00df\u00dfb=\u00e8\u00dd-\u00f6\u000f\u00f7\u0000\u00e95\u0017\u00e3\u0081\u0086(\u0013-\u001c\u0004 \u00b5K\u00f8\u00c6\u00bdG\u00b8>\u00f7\u00cam\u0090\u00f26d\"F\u00b7\u00af\u00a4\u00c9\u00b9\u00ef\u0012\u00c0\u00c6\u0080KE\u00fbz/";
                            var19_6 = "\u00fd\u00c8\u0081)0a7\u0010\"\u009e\u00df\u00dfb=\u00e8\u00dd-\u00f6\u000f\u00f7\u0000\u00e95\u0017\u00e3\u0081\u0086(\u0013-\u001c\u0004 \u00b5K\u00f8\u00c6\u00bdG\u00b8>\u00f7\u00cam\u0090\u00f26d\"F\u00b7\u00af\u00a4\u00c9\u00b9\u00ef\u0012\u00c0\u00c6\u0080KE\u00fbz/".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = AutoTunnel.calcString_915(var21_9).intern();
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
                AutoTunnel.listOfString = var20_3;
                AutoTunnel.listOfString_1 = new String[12];
                AutoTunnel.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00f6\u009em\u00ef\u00a8\u0085\f\u00ae\u00cf%\u00ee\u00c2p\ng\u00da\u00f5\u00884\u00f3\u0097\u0086\u0084\u00aa\u0096\u00ba\u00f6\u00d1\u0019\u009b\u00eb\u009c\u00b3\u0018\u0007\u00d9,RJ\u001a";
                var5_15 = "\u00f6\u009em\u00ef\u00a8\u0085\f\u00ae\u00cf%\u00ee\u00c2p\ng\u00da\u00f5\u00884\u00f3\u0097\u0086\u0084\u00aa\u0096\u00ba\u00f6\u00d1\u0019\u009b\u00eb\u009c\u00b3\u0018\u0007\u00d9,RJ\u001a".length();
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
                    var4_14 = "\u00d3(Gd-\u00b2?\u00a0\u00a7f\u00bb(\u008c,\u00dc@";
                    var5_15 = "\u00d3(Gd-\u00b2?\u00a0\u00a7f\u00bb(\u008c,\u00dc@".length();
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
        AutoTunnel.listOfLong = var6_12;
        AutoTunnel.listOfInteger = new Integer[7];
        AutoTunnel.listOfString_2[7] = "java/lang/Void";
        AutoTunnel.listOfString_2[8] = "java/lang/Boolean";
        AutoTunnel.listOfString_2[10] = "java/lang/Float";
        AutoTunnel.listOfString_2[14] = "java/lang/Integer";
        AutoTunnel.listOfString_2[38] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_432(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_915(byte[] byArray) {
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

    private static String calcString_916(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x47D9;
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
            AutoTunnel.listOfString_1[n2] = AutoTunnel.calcString_915(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1141(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTunnel.calcString_916(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1300(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1134(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5EAB;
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
            AutoTunnel.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1135(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTunnel.calcInt_1134(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1301(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1136(long l, long l2) {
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
            case 1 -> 12;
            case 2 -> 1;
            case 3 -> 13;
            case 4 -> 22;
            case 5 -> 50;
            case 6 -> 4;
            case 7 -> 7;
            case 8 -> 8;
            case 9 -> 47;
            case 10 -> 46;
            case 11 -> 56;
            case 12 -> 18;
            case 13 -> 19;
            case 14 -> 0;
            case 15 -> 5;
            case 16 -> 43;
            case 17 -> 58;
            case 18 -> 10;
            case 19 -> 52;
            case 20 -> 27;
            case 21 -> 55;
            case 22 -> 2;
            case 23 -> 25;
            case 24 -> 49;
            case 25 -> 61;
            case 26 -> 62;
            case 27 -> 3;
            case 28 -> 21;
            case 29 -> 26;
            case 30 -> 48;
            case 31 -> 34;
            case 32 -> 31;
            case 33 -> 16;
            case 34 -> 39;
            case 35 -> 51;
            case 36 -> 33;
            case 37 -> 59;
            case 38 -> 6;
            case 39 -> 57;
            case 40 -> 63;
            case 41 -> 20;
            case 42 -> 14;
            case 43 -> 30;
            case 44 -> 35;
            case 45 -> 54;
            case 46 -> 44;
            case 47 -> 9;
            case 48 -> 28;
            case 49 -> 23;
            case 50 -> 42;
            case 51 -> 29;
            case 52 -> 32;
            case 53 -> 15;
            case 54 -> 11;
            case 55 -> 53;
            case 56 -> 60;
            case 57 -> 38;
            case 58 -> 36;
            case 59 -> 37;
            case 60 -> 17;
            case 61 -> 41;
            case 62 -> 45;
            default -> 40;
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
        AutoTunnel.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_918() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "zAn&\u000f\u0003f[lz\u0015\u0017vX'k\u0012\u0004p\u001dzm\t\u0002|]n&.\u0013aG`f\u001a";
        objectArray[1] = "2sN\r\u001bc9|_Bzm2w[\u0018";
        objectArray[2] = "SG0m|4O]21f _^y b(Y[#mg,LYy\u042e";
        objectArray[3] = "<\u000f\u0004\u001aX\b<\u000f\u0013FT\u0007&D\u0013XT\u0012!5A\u0001\u0004";
        objectArray[4] = "\nC\u0004_x0\u0016Y\u0006\u0003b$\u0006ZM\u0012e7\u0000\u001f\u0010\u0014~1\f_\u0004_O+\u0010\\0\u0014~1\f_\u0004";
        objectArray[5] = "a\u001e)gB\u0004}\u0004+;X\u0010m\u0007`*\\\u0018k\u0002:gY\u001c~\u0000`\u00a4";
        objectArray[6] = "(O\u0016\u001a\u001e\u00014U\u0014F\u0004\u0015$V_W\u0000\u001d\"S\u0005\u001a\u0005\u00197Q_\u012f";
        objectArray[7] = Void.TYPE;
        AutoTunnel.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = Boolean.TYPE;
        AutoTunnel.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "gk#d\u001fkld2+wkbk!";
        objectArray[10] = Float.TYPE;
        AutoTunnel.listOfString_2[10] = "java/lang/Float";
        objectArray[11] = "(ZaaKO4@c=Q[$C(,US\"FraPW7D(\u01df";
        objectArray[12] = "\u0014\\7\u0010\"ka|<\u001f3$\u001cd/\u0018:mt";
        objectArray[13] = "4\u001c]K\u0017r?\u0013L\u0004pp*\u0018LOK";
        objectArray[14] = Integer.TYPE;
        AutoTunnel.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = "/\u001a}r&\n3\u0000\u007f.<\u001e#\u00034?;\r%Fi9 \u000b)\u0006}r\u001a\n-\n\u007f.\u0007\u001a4\u001cs23";
        objectArray[16] = "+BKD?c MZ\u000bS`.OXD\u007f";
        objectArray[17] = "tK)v!\u0017hQ+*;\u0003xR`;?\u000b~W:v:\u000fkU`\u03f1";
        objectArray[18] = "P\u0010^\rCq[\u001fOB>iH\u0018F\u000b";
        objectArray[19] = "\u001fG=q\nb\u0003]?-\u0010v\u0013^t<\u0014~\u0015[.q\u0019g\u0019\u001b<:\u0019c\u0005G?q\u0015x\u0014@6:VZ\u001fQ/3\u001dT\u0011A?8\u0017e\t";
        objectArray[20] = ". E#l?2:G\u007fv+\"9\fnq8$|Qhj>(<E#\\%.>Glp\u0019$&Vdp-";
        objectArray[21] = "(,\u001d\u0019St46\u001fEI`$5TTMh\"0\u000e\u0019\u047e";
        objectArray[22] = "E[\u0001\u000e}9YA\u0003Rg-IBHC`>O\u0007\u0013Tf Y\u00075T}%DN3Tf Y";
        objectArray[23] = "a\u0014\u0005\u001000}\u000e\u0007L*$m\rL].,k\b\u0016\u0010#5gH\u0004[#1{\u0014\u0007\u0010/*j\u0013\u000e[l\ba\u0002\u0017R'";
        objectArray[24] = ")= \u0001#l\u0000\u0004<\u001b!0\u001a\u0010,\u0018j!\u001d\u0003*]7'\u0006\u0005&\u001d#l!\u0014;\u0007-,\u0015J";
        objectArray[25] = "Q\u00163>\u000eEQ\u0016$b\u0002JK]$|\u0002_L,q#[";
        objectArray[26] = ")X]<\u001ej)XJ`\u0012e3\u0013J~\u0012p4b\u001b!@;";
        objectArray[27] = "E2O\u0015{>E2XIw1_yXWw$X\b\t\r.g";
        objectArray[28] = "KCfwp#KCq+|,Q\bq5|9Vy k)r";
        objectArray[29] = "\u00103\u0003\u0018).\u00103\u0014D%!\nx\u0014Z%4\r\tD\u0007t";
        objectArray[30] = "{\f.l!y{\f90-vaG9.-cf6k{~\"";
        objectArray[31] = ";\u0011uN6a;\u0011b\u0012:n!Zb\f:{&+3Vn";
        objectArray[32] = "w%}=WJk?\u007faM^{<4pIV}9n=DOqy]\u007fJ]y;i";
        objectArray[33] = "/\u001c\u0013^K\u000b/\u001c\u0004\u0002G\u00045W\u0004\u001cG\u00112&PD\u0010";
        objectArray[34] = ".KBV\u0003w.KU\n\u000fx4\u0000U\u0014\u000fm3q\u0005A['dMZ\u0019\u001dm\u001f\u001c\u0002J";
        objectArray[35] = "uD\u001358{uD\u0004i4to\u000f\u0004w4ah~T\"c'";
        objectArray[36] = "3-3>;Q3-$b7^)f$|7K.\u0017u#o\u001c>$&c%go|w";
        objectArray[37] = "aDxM\u0015zjKi\u0002vw\u007fM";
        objectArray[38] = Double.TYPE;
        AutoTunnel.listOfString_2[38] = "java/lang/Double";
        objectArray[39] = ".#\u0003E\u0001Y0+\u0019\n\\X6'\u0014I\u0001\u007f00\u0010EB";
        objectArray[40] = "+SA]K<+SV\u0001G31\u0018V\u001fG&6i\u0007G\u0015";
        objectArray[41] = "DXYn73ZPC!j2\\\\Nb7\u0005AUCjz2AK\\";
        objectArray[42] = "+\u0004KvQq5\fQ9\fp3\u0000\\zQG.\tQr\u001cp.\u0017";
        objectArray[43] = "bX6,e\u0014|P,c\u0007\b{M";
        objectArray[44] = "\u0013\u001d";
        objectArray[45] = "\nK\u0005do\u001d\u0016Q\u00078u\t\u0006RL)q\u0001\u0000W\u0016d_";
        objectArray[46] = "|q\u0003K\u0004>|q\u0014\u0017\b1f:\u0014\t\b$aKD\\\\n6w\u001b\u0004\u001a$M'NSY";
        objectArray[47] = "2\u0012O3\u0019\u000b.\bMo\u0003\u001f>\u000b\u0006~\u0007\u00178\u000e\\3\n\u000e4NI~\b\u001b.\u0013Go\u0018P8\u000e\\t\u001f\u0007s)et\u0013\u00173%Fi\u0002\n$";
        objectArray[48] = ">%\u000f\u00006]\"?\r\\,I2<FM(A49\u001c\u0000\u0402";
        objectArray[49] = "{63<'-{6$`+\"a}$~+7f\ft+\u007f}";
        objectArray[50] = ")=1?\u0019%5'3c\u00031%$xr\u00079#!\"?\n /a#e\u0002<5a9s\u00015%;%?;<'63c\">6:\"5)%/#2t\u0019";
        objectArray[51] = "/D,:Wc3^.fMw#]ewI\u007f%X?:Df)\u0018.b@x4EewI\u007f%X?:Lx0C?:``%X?]Kf5B\u001f}F}";
        objectArray[52] = "zo\u001f}\f|zo\b!\u0000s`$\b?\u0000fgUY`T%";
        objectArray[53] = ".\u0019}^QQ.\u0019j\u0002]^4Rj\u001c]K3#?C\n";
        objectArray[54] = "\u0017\u0017pRNY\t\u001fj\u001d)X\u0018\u0004gG\u000f^";
        objectArray[55] = "e\u0006'tz\u0010e\u00060(v\u001f\u007fM06v\nx<bh!A";
        objectArray[56] = "UO\u0019E!\u001bIU\u001b\u0019;\u000fYVP\b<\u001c_\u0013\u000b\u001f:\u0002I\u0013*\u0002>\u000bH";
        objectArray[57] = "\b5\u0004%/o\u0014/\u0006y5{\u0004,Mh1s\u0002)\u0017%<j\u000ei\u0010r.n\u0002*MB\u000fu\u0013&\u0017b2t*&\rj:\u007f\u0015";
        objectArray[58] = "\u001b\u0000\u0016hvW\u0007\u001a\u00144lC\u0017\u0019_%hK\u0011\u001c\u0005hmO\u0004\u001e_\u01eb";
        objectArray[59] = "5c\u0012\u0014\\\u001e)y\u0010HF\n9z[YB\u0002?\u007f\u0001\u0014O\u001b3?\u0000NG\u0007)?\u001aXD\u000e9e\u0006\u0014~\u0007;h\u0010Hg\u0005*d\u0001";
        objectArray[60] = ",\u0014]r\u0004V0\u000e_.\u001eB \r\u0014?\u001aJ&\bNr\u0017S*Hh)\u0005K&\u0014r=\u0015H\u00026s";
        objectArray[61] = "\\H\\<d\u0012@R^`~\u0006PQ\u0015qz\u000eVTO<\u007f\nCV\u0015\u020a";
        objectArray[62] = "\u001bXwb\u000e(\u0007Bu>\u0014<\u0017A>/\u00104\u0011Ddb\u001d-\u001d\u0004e8\u00151\u0007\u0004@ \u001d$\u0011XE8\u00151\u0007";
        objectArray[63] = "c@H\u0013\u0014\b}HR\\y\u0012dQ_\u0000[\tfS";
        objectArray[64] = "S?KQt\u0016M7Q\u001e<\u0016W=IY5\r\u0017\u0018H^9\u0017P1S";
        objectArray[65] = "&.\u0006o}\u0005;;^M<\b#=";
        objectArray[66] = "n\u0010ha\u001fnr\nj=\u0005zb\t!,\u0001rd\f{a\fkhL}*\u0003\u007fd\u0010!\u0006?~o\u0006j=\bi2&";
        objectArray[67] = "~~\u001fp\u00115bd\u001d,\u000b!rgV=\u000f)tb\fp\u00020x\"\u001d(\u0006.e\u007fV,\u0006.ui\np&6tb\f\f\u0006.ui\nm'";
        objectArray[68] = "v\"|V\u0012\u0006v\"k\n\u001e\tlik\u0014\u001e\u001ck\u0018<MGX";
        objectArray[69] = "\u00184Ie!*\u0004.K9;>\u0014-\u0000(<-\u0012h[?:3\u0004hm$?0\u0005\u0013Z\"?,";
        objectArray[70] = "Uy \u001f:[Wd.\u001bBB_}-B.p\u000b>r\u0015y'Jjp\\\"BXn(KB";
        objectArray[71] = "8/&>8\u001a4,/f@\u00100,)8,\"`orb@Le<7#.\u0018!?7f@";
        objectArray[72] = "\u001aX\u0007cf}C\u0002Qs\u0016\u022a#PEmqq\u001cKBw-";
        objectArray[73] = "\u0013{\u0011\u00145M\u0013z\r\u001cSU\u0004v\u0003\u0001?gP2X_SI\u0015m\u0000XlR\u00044Sf*L\u000ei]Y1]W:c\u001f/W\n4\\\u0004>\u000eY\n\u0019\u0017!B\u000fw\u0019\u0016=Ji";
        objectArray[74] = "\u001990\u007f-!@cfo]\u016c 9eo<+@*tp:";
        objectArray[75] = "a\bha}\u001f5\\l3\u0007\u000bl_u=n\u0007UQu-ja6Hs?`^4F+k\u0007";
        objectArray[76] = "\u0016DV\u001e\u0007\u000b\u0016EJ\u0016a\u0018\rX@\u00006OW\b\u001dl\u0018\n\u000bV\u001aS\u0003\u001bR\u0005";
        objectArray[77] = "I\u0013\u001c]|/E\u0010\u0015\u0005\u0004%A\u0010\u0013[h\u0017\u0012UK\u0000\u0004y\u0016\u0015\u001eEe/EV\u001aA\u0004}C\u0015\u0014\u0001y?]R\u0013<";
        objectArray[78] = "O\u007f(93BP\u007f+;S\u000fS]0y/sH'o~7\u001d\u000bdoyS";
        objectArray[79] = "\u0005dbQ\u001f4\\>4Ao\u0092<l _\b8\u0003w'ET";
        objectArray[80] = "9\u0005X\t`nj\u0005\t\u0001a\r|_SR!UiEC\\6\r1DAA&cnZW\tZ0p\\WVe2~\u0004\u00031";
        objectArray[81] = "Z\b&\u0005J:\u001eC{\u000b\u0018\u0003\f^?(Cd\u0000i*\u001dOj\u0018OC\rNl\u0002R#\u001e_s\u00043$\u0014I9\u001bO&\tG=c";
        objectArray[82] = "\u0016\u00079}\u0011\u0011K[ct,\u04c9&W6qMHFD'nK)\u001bF>qK\u0016\u0019Hf%,";
        objectArray[83] = "`\u000f|I{cgT(\u00192\u001b6\b83#g#\u00044-6r2\u0006DO u6\u001c4\u001a+#5\u0014D";
        objectArray[84] = "==\u0011e>Kii\u00157DK>i\u00159\u0003[W0\u00186+Rh2\u0016n\u007f5==\u0011e>Kii\u00157D";
        objectArray[85] = "lb;Gu`ka&VJ\u0247\u0012!$\u000bt1{u0Pt\f-qw\tweye,\tJvcl9Q7vbp17";
        objectArray[86] = "[yr\b(~X9n\u0007\u0013(@ov\u0007r%\\\t3Ro\u007fEkz\u0013cr'4z\f|$\u00186tT(C";
        objectArray[87] = "\b<xMw,^o;IsM_glDb\u001a\f69\u0010\u000et\u000b\u007flYo\"X<h]";
        objectArray[88] = "~\u0000\u000f>Hy=C\u000bwNH\u02c1<UuO' \u0003W{\u0017sG";
        objectArray[89] = "\nuK\u0017\u0001o_~\u001eGa:\u0003oA\u0011\r\bW*\u0018Nab\u001eqN\u0011^`\u0010)\u001av";
        objectArray[90] = "\u001ezZ\u0014- Jc\u000eH@\u000fbB\":\u0004I\u001ezZ\u0014- Jc\u000eH";
        objectArray[91] = "w\r]AE6m\r\u0013[.\u03b3\u0007\u0013\u0013\u001a\u0014kiR\u0018XP\r`\u001b\f\u0019Vqb\u0006\u0002\u001d.";
        objectArray[92] = "\u001aYsfD\u001dC\u0003%v4\u04a3#U%(RM\u0013EsbL";
        objectArray[93] = "m;\u001c+_K5}\u001f7=\u001eb|C\"Q,5>\u0019|\u0001{kmS+W\u0000lp\u001au=\u001aeoB$]\ttpDE\u0002\u00143>\u001e,V\u0000h>#";
        objectArray[94] = "Q\u000f\u0002z|\u0015\u0019Y\nyx,\b[HB\u007fV\t@TddE\fsUzePh\u000fC`wKW\rM8#,";
        objectArray[95] = "F\u0001s\"*v\u0011K(t\u0017(A\u001d+t@\u007f\u001bL\u007f\u0018q7\u001cJr(&}G\u001c";
        objectArray[96] = "r&fhkQ&beh.?.svvpS\u001c'2/*\u0004K'2ziC%svyi\u0006K";
        objectArray[97] = "(\u00079y`\u001bpA:e\u0002N'@fpn|p\u0002</>+)\u0006ls`\u001a%Qo(\u0002";
        objectArray[98] = "'NBLtQ`\u000e]Jq-x\u001aKRH\u0014\"\u000b\u0007L*]c\u0007\n.";
        objectArray[99] = "o|]b]_|mBd<ZcjRdPh7.\n3\u0000?o|]b]_|mBd<";
        objectArray[100] = "ne@\u0002%\\7?\u0016\u0012U\u0497Wm\u0002\f2Phv\u0005\u0016n";
        objectArray[101] = "$Y*\u0013%}z\u000f>\u0001Ex&\f4\u000b9o188\f9c-\f.p*y9\t*K%z\"\u001cUM*{,^(\u000f4<+c";
        objectArray[102] = "ny\b\u001cY9n!WP]T8*OwX(>;RJY\u0011>!ZBR.W~\bHV:n:C\u0015XhW";
        objectArray[103] = "\u001decp5\u001bZ%|v0gD5aTd\u0017X\\'bk\bCc%l3\\$";
        objectArray[104] = ".(Uf$\u0015wr\u0003vT\u0514\u0017$\u0003(2E'4Ub,";
        objectArray[105] = "C\u0005hr\u0005MC\u0004tzc^X\u0019~l4\t\u0002I\"\u0000\u001aL^\u0017$?\u0001]\u0007D";
        objectArray[106] = "K=Kw+m\u0015o\u001dcp\t\u001e.Ns\u0006n\u0002TFf#h\u00134Uw<nriWn#nMkY6w\tO$Ec+6M*\u001d7L8\b-Wp\"g\u0016;\u001f\fqf\u000b3\u001aq3xL4'";
        objectArray[107] = "iUTHwil\u0015AD$\n\n)v(q;>\u0004\u0005Kt{+\bV";
        objectArray[108] = "&\nA2\u0001mu\n\u0010:\u0000\u000ee\\ZgG\u000e\"^Xm\u0006s`@\u001fj;";
        objectArray[109] = "\u007fQe\b,W&\u000b3\u0018\\\u021fF\ta\u0017d\u0006%ZaFl\u0007";
        objectArray[110] = "xE\"\td@-Nt\nl0$B0\u0006z\\\u0016\u0015vW%\u000bA\u0012#\u001fz\r<P=X}0";
        objectArray[111] = "/M]P`n\u007f_J\u0004\u000b7\"QZ\bg\u0005\u007f\u0016\u0000W\u000b3%B[\u000ek 4]]oiipCX_1/s_:";
        objectArray[112] = ";\b!BiD=\u0010`\u000b\u0018_%\u001c:W\u0018\u001a-]b\u0006qN9\u0006b;)_;\u0011 UvA-Y\\";
        objectArray[113] = "u{xs\u007f+fjgu\u001e.ymwur\u001c-)/,/K%knbb%zux*\u001eznhgnp%p~/\u0012/1mak|p/{)\u0017st$upw`e;s\u0011";
        objectArray[114] = "\u0017W;zk>N\rmj\u001b\u0238.Wnjz4ND\u007fu|U\u0013Ffj|j\u0011H>>\u001b";
        objectArray[115] = "{_D\u001dN\u0011x\rIUr\u001d,RI@5\rE\t[\u0011L^,]OJLc{_D\u001dN\u0011x\rIUr";
        objectArray[116] = "]tHN\u001bx\u0000(\u0012G&\u02f8muO\u0011V#\r<\\UA@";
        objectArray[117] = "[rXOD\u0019\u000e1SJ\u001b|\u0167L\n\u001eM\u0013\u0000)_]F\u0016_";
        objectArray[118] = "/\u0007.'EM5\u0007`=.\u0196_\bx*O\u0017?\u001bi5Ivb\u0019p*II`\u0017(~.";
        objectArray[119] = "\u0001L\u0005cmhX\u0016Ss\u001d\u03f78DGmzd\u0007_@w&";
        objectArray[120] = "Y;f\":W\u001b<o~B^D8:.)I# `}>QMc#}95\u001a`\"\u007f WS!.rB";
        objectArray[121] = "l[@A\b\u001a2\t\u0016US~?_C[\t~lXBU\u0016\u000e9S\u0014V\u001e~h]U]R\u0003*C\u0012Zo";
        objectArray[122] = "0\u0002M)9v3BQ&\u0002\" \u001e5v>7p\u0010W?\u007f;}r\b?`$+M\n18pL";
        objectArray[123] = "AP{\f$,\u0018\n-\u001cT\u046axM4\u000b2|ENt\u0017=G";
        objectArray[124] = "\\,GI\u0006'\u0005v\u0011Yv%ew\u001dLI<\u0005}\t\f\u001fL_(\u0002\t\u0006,U<B_v";
        objectArray[125] = "\u0002b'\u001aA<\u0000\u007f)\u001e9%\bf*GU\u0017\\%u\u0010\u0001@\\\"&^E.\bf%^\u0000@";
        objectArray[126] = "+%coj\u0003r\u007f5\u007f\u001a\u03f7\u0012-!a}\u000f-6&{!";
        objectArray[127] = "\u001am\u001e\u0004\u001e.B+\u001d\u0018|{\u0015*A\r\u0010IBh\u001bSA\u001eE&C\u0005\u001b!G(\u001bQ|";
        objectArray[128] = "Iw$\u0004K\u0019\u0019e3P @Dk#\\Lr\u0013-x\u0007\u001f%H},ZAE[l3\\ \u0018Yu,\\\u001f\u001aW-x;";
        objectArray[129] = "\u0018{C#\u007fOMp\u0015 w?D|Q,aSv+\u0017}>\u000e!,B5a\u0002\\n\\rf?";
        objectArray[130] = "\u0012t\u000308TJ2\u0000,Z\u0001\u001d3\\963Jq\u0006gjd\u0014\"L00\u001f\u0013?\u0005nZ\u0005\u001a ]?:\u0016\u000b?[^>\u0002\u001a.\\nk\tO~<";
        objectArray[131] = ")*5r8\u0015z(3{DUG9un.\u001cw5pw*y+o*a!I'j3eD";
        objectArray[132] = "*as/kmgyt-\u0011\u025b\u0016!$$v)kc:cq\u0014";
        objectArray[133] = "?xa)_9z}m\"\u001eEi*,\u001a\u0005={;Pb^t~#i*\b|}'P";
        objectArray[134] = "z8=~(B&f:?#\"&m=$~N\u0014:p~$\"~o8#$_<q\u007f$\u0019";
        objectArray[135] = "^9W\",\u0013[3]?ic\u001b(Q8j\u001b\u000e(U8z\u0012gk\t0q\\\u0004nI%}\u000fgcB'a\u001f\t<\\1)c^cV>.\u0000[#C2}c";
        objectArray[136] = "r`\u001f\"\u001f++:I2o\u02e5K`J2\u000e!+s[-\b";
        objectArray[137] = "O7\nUC<Jw\u001fY\u0010_=W-s|fGh\u0004\n\u001fc\u0007}\bY";
        objectArray[138] = "\u000f3+P*_\u00030\"\bRU\u00070$V>gPpy\bo0\u000b&+P3P\u001874VR";
        objectArray[139] = "\u001e\u001a1iW|@Hg}\f\u0018J\u00151\u0012\rw^\u0014`oOi\u0019\u0013]";
        objectArray[140] = "Z\u0016\u001c\b\u00009I\u0007\u0003\u000ea4B\u0001\u001a\r\u001aY\u0002@\u000fU\u0003;K\u0001\u0003XadK\u001e\u001c\u000e^fEFHi";
        objectArray[141] = "i\u001fc\u001d\u001b :FuH'51DlA`%X\u0011kUW76NuC\u001fKi\u001fc\u001d\u001b :FuH'";
        objectArray[142] = "&a*\u007fb?\u007f;|o\u0012\u03cd\u001fa\u007fos5\u007frnpu";
        objectArray[143] = "w:0.~\u0013d}uOo\u001d`\u0018&+}\u001d\u001c\u007fs3<\u0012~62?1p";
        objectArray[144] = "\u000eu@[~[LrI\u0007\u0006U\u0015i\u0004[`R\b\u0012\u0002]>X\fp@Z7\u0004t";
        objectArray[145] = "nM\u000027e<\u0013\u0003=\f1l\u001d\u0000![f2N]M5gqJU-i9v\u000b^";
        objectArray[146] = "LUG\u0005iJ\u001e\u000bD\nR\u001eN\u0005G\u0016\u0005I\u0011X\u001cz2\u0010HWHFb\u0002_\u0003";
        objectArray[147] = "\u0013!\u0010=^\u007f\u0010a\f2e#\u0013<\u00122\u0019%\u0015QQb\u001c S-\u0016\"\u0003&VQ";
        objectArray[148] = "1oSG%\u0015=lZ\u001f]\u001f9l\\A1-k+\u0005\u0016lz.aNT;\u0007.`R\\]";
        objectArray[149] = "V5\u000b.AyP-Jg0vK;\u0011-0aS;\u0015i\u000fzBbFWIdH?HhRu\u0011lv";
        objectArray[150] = "\u0014~CM-o\u0013%\u0017\u001dd\u0017By\u0007(qqAy\u0001\u001ff\u0017\u0014}\u0017\t{sJ/A\u001d \u0017";
        objectArray[151] = "%\u001e\u0011\"E?%\u001f\r*#,>\u0002\u0007<t{dRYPZ>8\f]oA/a_";
        objectArray[152] = "Q\u0004\t0H\u0015Q\u0005\u00158.\rF\t\u001b%B?\u0012MA{.\u0011W\u0012\u0018|\u0011\nFKKBT\u0019Y\u0007\u001d?T\u0018E\u000f{";
        objectArray[153] = "\u00135h-\u0013\u0014\u000110:s\u001f\n318$HPeoT\u000b\u001aV'51\u0019\u001e\u000e0";
        objectArray[154] = "B#iIi\u0002\u001by?Y\u0019\u0002{yiRc\u0015C!kX&";
        objectArray[155] = "# l/;\u001a `p \u0000\\#*y e'%7,(xEg0%t\u0000";
        objectArray[156] = "7f4\u001e>%t%0W8\u0014\u02a6Zj\u0019</kk)Z8fm";
        objectArray[157] = "H\f\u0004<\u001b`\fGY2IY\fO\r<\t4+P\u001d<\t8\u0016Qa4\u001f6\u0010V\u0001'\u000e)\u00167\\:\f>LJ\u001e$K9q";
        objectArray[158] = ">\u0005\fwzHs\u001d\u000bu\u0000\u023e\u0002IN|pMl\u0016Pj813\u0002Mu|_l\u001c[=\u0000\fm\u0001S8}NsFT\u0005";
        objectArray[159] = " <0,?\u0013 =,$Y\u000b71\"959cu{oY\u0014+?08$\u0014*#8^#\u001f(?$##\u001e47B";
        objectArray[160] = "8or\"B\u0007;=\u007fj~\u001bbakn \u001cb{o\u0012A\u001a:8?{\u0015\u000ea8\u0002";
        objectArray[161] = "^lI\u0012\u0004|WbJ\u0016ciA\u007fj\u0017\u001b{P\u0003Y\u0018\u000eaC:\u0015N\u000ee,";
        objectArray[162] = ">8]\tG\u0017lf^\u0006|C<h]\u001a+\u0014b?\u0005v\u0019R2dA\u0019\u0015Q;<";
        objectArray[163] = ")\u0004dO)\u0012/\u001c%\u0006X\u001a:\u0016\u0019O$\u00143S&T5M`m`J?\u0010nR{[fCP";
        objectArray[164] = "\u0019P\u0006\u0004(lJ\t\u0010Q\u0014fN\u0013*\\pzEoEOmwT\u0001\u001aQ{?(";
        objectArray[165] = "_*\"3r+\\j><IwX\u0017?-5g#g*7&q\u001ce$or\u0016";
        objectArray[166] = "5YRoi5xAUm\u0013\u0391\t\u0019\u0005dtqt[\u001b#sL";
        objectArray[167] = "(F,L\u0019\u0002|_x\u0010t\u0006jYxO\u000fk*\u0018m\u0017\u0016\tcYa\u001atVcF~LKTm\u001e*+";
        objectArray[168] = "[%+~@;I!si 0B#rkwg\u0018u-\u0007X5\u001e7vbJ1F ";
        objectArray[169] = "\u000b\u000f\u0017=(\u001dGY\u00179GJ\u001e\u001c\u00053=Hy[\n8(CFY\u0004`|$\u000b\u000f\u0017=(\u001dGY\u00179G";
        objectArray[170] = "e0d\u0018Hh0so\u001d\u0017\r\u0507\u000e2\u0007Hb;10\t\u00106\\";
        objectArray[171] = "U\u001eJi\u0006e\fD\u001cyv\u03d7l\u0003\u0005n\u00105Q\u0000Er\u001f";
        objectArray[172] = "FgT\u0001a\u0019\\g\u001a\u001b\n\u04956h\u0002\fkCV{\u0013\u0013m\"\u000f1\u0004\u001dvL[u\u0007\u001d3\"Lx\u001a\u0011l_Ly\u0006\u0019\n";
        objectArray[173] = "pe,8F\u0000-9v1{\u01c5@dx>\u0018\u0005x9$d\u0011";
        objectArray[174] = "6r/\u001e\u001d\u000132:\u0012Nb`.=$m(\u000fr;\u0007R\u001ea-%\u0011\u001ab";
        objectArray[175] = "`-=0\u001d%pw*`\u007f\u0011\u000b|hk\u0015);pmr\u0011Lg*7d\u001a|k/.`\u007f";
        objectArray[176] = "\u00042J})R]h\u001cmY\u0226=b\u000f{)ES=\u0011ma9@#M:>C\r2I~Y";
        objectArray[177] = "\r\u0005Wh&TQ[P)-4QPW2pXc\u0007\u001aj-4UWD3vTFF[5\u0017\r\fQU.yYHRUk\u0017\tD_D5(\u000bJ\u0007\u0010R";
        objectArray[178] = "gU+1xRkV\"i\u0000XoV$7lj8\u0011\u007fi0={V#3>\u0002`Gz`\u0000";
        objectArray[179] = "\u0001R<e\u0006%\u001bVzva%\u001e@`c6r@\u00109>a5\u0000\u0015nh\u000f/\u0004S}";
        objectArray[180] = "`\"=o\u0005C`p+}4%K\u0017\u0002H4\u0016c6-5\r\u00161 ?";
        objectArray[181] = "}\r]|\u00109)\u0014\t }\u001a\u000f5!G:\u0016\u000bo[y@7+\u0006\u000f`\u0014k";
        objectArray[182] = "\u0019\u0005Q\u001d9,@_\u0007\rI\u0571 \t\u0007S/|\u0010\u0019Q\u00191";
        objectArray[183] = "J\"!e\u00011F!(=y;B!.c\u0015\t\u0014cr9E^\u00102r:D7D&):y";
        objectArray[184] = "a\u001dv\u0017\u0006*h\u00127\ny\u01a0\f]<\u001a\u0016|3_2BB";
        objectArray[185] = "q92d)ih.*wJnh5$m'Dg/(s.fr&\u001do'pP&(r-u\u000et,2t2g 8it\u000f1$\u007f0wfe0$0Ju\u007f91h7u~%9\u000e";
        objectArray[186] = "vj0C>\u0003tw>GF\u001a|n=\u001e*((-bFy\u007fpx2\u0018'\u001fci-\u001eF";
        objectArray[187] = " ^tX}Wy\u0004\"H\r\u00f4\u0019R\"\u0016k\u0007)Bt\\u";
        objectArray[188] = "u\u0017V;aB1\u001c\u001e&))'@\u000b9qS-A\u0001A!\u0019!\\\u0010=\u007fS-_\u0004A!\u0019t]\u0017*e\u0012<@_A";
        objectArray[189] = "\u0001k\u0005A'\u000f_9SU|kCo\u0015~!\rU]\bV<\u000b8=\u0006\u0006~VQi\u0012]~k\u0005m\u0010]}\u0016GsWZ@";
        objectArray[190] = "\u0000VX.\u0001\u0017\u0017\b\u001b{a\u001b\u000ef\u0004y\u0005\u0001^\\V'\u0006\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[191] = "\u0018\u0002L:Q&\u001bBP5j`\u0003\bH\\S+\\\bM7\u0017 \u0014\u0015\u0005\\Wt\u001d\u0015\t!\u0015jZ\u00124";
    }

    private static Class calcClass_820(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoTunnel.calcInt_1136(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoTunnel.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2460(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2461(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2462(long l, long l2) {
        int n = AutoTunnel.calcInt_1136(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTunnel.calcClass_820(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTunnel.calcClass_820(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTunnel.calcField_2460(clazz3, string2, clazz2)) != null) {
                    AutoTunnel.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTunnel.calcField_2461(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTunnel.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTunnel.calcClass_820(115126846536141L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2460(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2461(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2462(long l, long l2) {
        int n = AutoTunnel.calcInt_1136(l, l2);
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
                clazz3 = AutoTunnel.calcClass_820(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTunnel.calcClass_820(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTunnel.calcMethod_2460(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTunnel.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTunnel.calcClass_820(115126846536141L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTunnel.calcMethod_2461(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTunnel.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTunnel.calcClass_820(115126846536141L, 0L);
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

    private static MethodHandle calcMethodHandle_820(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'd' || c == '\u00c4' || c == '\u00dc') {
                field = AutoTunnel.calcField_2462(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoTunnel.calcMethod_2462(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1142(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoTunnel.calcMethodHandle_820(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1302(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTunnel.class, "calcObject_1141", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTunnel.class, "calcInt_1135", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTunnel.class, "calcObject_1142", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

