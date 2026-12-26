/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.util.concurrent.AtomicDouble;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.FORTUNESILKTOUCHMode;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.StringBufferUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoTool
extends ToggleableModule {
    private int intValue;
    private float floatValue;
    private boolean boolValue;
    private final NumberSetting<Integer> numberSetting;
    public final BooleanSetting booleanSetting;
    private final Timer timer;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final EnumSetting<FORTUNESILKTOUCHMode> enumSetting;
    private final NumberSetting<Integer> numberSetting_1;
    public static AutoTool autoTool;
    private int intValue_1;
    private final BooleanSetting booleanSetting_6;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static void doInt_7(int n, int n2) {
        block3: {
            Minecraft class_3102;
            block2: {
                long l = longValue ^ 0x53801360D091L;
                int n3 = n;
                n = n2;
                n2 = n3;
                int n4 = AutoEat.getInt_73();
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                ClickType class_17132 = ClickType.SWAP;
                int n5 = n;
                int n6 = n2;
                int n7 = ((Player)class_7462).containerMenu.containerId;
                MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
                class_6362.method_2906(n7, n6, n5, class_17132, (Player)ChatTypeDecoration);
                Globals.Minecraft.gameMode.method_2927();
                int n8 = n4;
                class_3102 = Globals.Minecraft;
                if (n8 != 0) break block2;
                if (class_3102.screen instanceof AbstractContainerScreen) break block3;
                class_3102 = Globals.Minecraft;
            }
            Minecraft class_3105 = class_3102;
            LocalPlayer class_7464 = class_3105.player;
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7465 = SaveOffCommand.player;
            ServerboundContainerClosePacket class_28152 = new ServerboundContainerClosePacket(((Player)class_7465).containerMenu.containerId);
            ClientPacketListener TrapezoidHeight = class_7464.connection;
            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28152);
        }
    }

    @Override
    public void setToggled(boolean bl) {
        long l = longValue ^ 0x94B90D029CFL;
        boolean bl2 = bl;
        AutoTool autoTool = this;
        super.setToggled(bl2);
        SettingUtil2.util9.setBool_28(bl2);
    }

    private int calcInt_611(BlockPos object) {
        Object autoTool2;
        long l = longValue ^ 0x5818BE8BCFA9L;
        int n = AutoEat.getInt_74();
        AutoTool autoTool = autoTool2;
        autoTool2 = object;
        object = autoTool;
        Minecraft class_3102 = Globals.Minecraft;
        Object autoTool3 = autoTool2;
        ClientLevel NarrationElementOutput = class_3102.level;
        autoTool2 = ((Level)NarrationElementOutput).method_8320((BlockPos)autoTool3);
        BlockState class_26802 = autoTool2;
        int n2 = ((BlockBehaviour.class_4971)class_26802).method_26215();
        if (n != 0) {
            if (n2 != 0) {
                return -1;
            }
            Object autoTool4 = autoTool2;
            Object object2 = object;
            n2 = ((AutoTool)object2).calcInt_613((BlockState)autoTool4);
        }
        return n2;
    }

    private boolean calcBool_61(ItemStack object) {
        int n;
        int n2;
        block7: {
            block8: {
                boolean bl;
                block5: {
                    block6: {
                        long l = longValue ^ 0x4E6EF891053FL;
                        n2 = AutoEat.getInt_73();
                        AutoTool autoTool = autoTool2;
                        AutoTool autoTool2 = object;
                        object = autoTool;
                        AutoTool autoTool3 = autoTool2;
                        bl = ((ItemStack)autoTool3).method_7960();
                        if (n2 != 0) break block5;
                        if (bl) break block6;
                        AutoTool autoTool4 = autoTool2;
                        n = ((ItemStack)autoTool4).method_7936();
                        if (n2 != 0) break block7;
                        if (n != 0) break block8;
                    }
                    bl = true;
                }
                return bl;
            }
            AutoTool autoTool = autoTool2;
            n = (int)(ItemUtils.getDurability((ItemStack)autoTool) * 100.0f);
        }
        int n3 = (Integer)object.numberSetting.getValue();
        if (n2 == 0) {
            if (n > n3) {
                return (4 ^ 5) != 0;
            }
            n = 0;
            n3 = 1;
        }
        return n != 0;
    }

    public double calcDouble_6(ItemStack class_17992, LivingEntity class_13092) {
        double d;
        block2: {
            long l = longValue ^ 0x6E8A73D46577L;
            AutoTool autoTool = this;
            Minecraft class_3102 = Globals.Minecraft;
            Holder class_68802 = Attributes.ATTACK_DAMAGE;
            LocalPlayer class_7462 = class_3102.player;
            double d2 = ((LivingEntity)class_7462).method_45326(class_68802);
            int n = AutoEat.getInt_73();
            EquipmentSlot class_13042 = EquipmentSlot.MAINHAND;
            Holder class_68803 = Attributes.ATTACK_DAMAGE;
            ItemStack class_17993 = class_17992;
            Object object = this = ItemUtils.getAttributeModifiers(class_17993, (Holder<Attribute>)class_68803, class_13042).iterator();
            while (object.hasNext()) {
                net.minecraft.world.entity.ai.attributes.AttributeModifier class_13222 = (net.minecraft.world.entity.ai.attributes.AttributeModifier)this.next();
                d = d2 + class_13222.amount();
                if (n == 0) {
                    d2 = d;
                    object = this;
                    continue;
                }
                break block2;
            }
            float f = (float)d2;
            LivingEntity class_13093 = class_13092;
            ItemStack class_17994 = class_17992;
            d = LootParamsUtil.calcFloat_21(class_17994, class_13093, f);
        }
        return d;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private /* synthetic */ Boolean lambda$getBestDigToolSlot$2(BlockState var1_2, AtomicDouble var2_4, AtomicInteger var3_5, AtomicInteger var4_6, Integer var5_7, ItemStack var6_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block19: {
                            block14: {
                                block12: {
                                    block13: {
                                        var7_9 = AutoTool.longValue ^ 32883011033583L;
                                        var9_10 = AutoEat.getInt_73();
                                        v0 = var10_11 = this;
                                        v1 = var6_8;
                                        if (var9_10 == 0) {
                                            var14_13 = v0;
                                            var15_12 = v1;
                                            if (!var14_13.calcBool_61(var15_12)) {
                                                return 5 >> 3;
                                            }
                                            v0 = var10_11;
                                            v1 = var6_8;
                                        }
                                        var20_14 = var1_2;
                                        var19_15 = v1;
                                        var18_16 = v0;
                                        var0_1 = var18_16.calcFloat_10(var19_15, var20_14);
                                        var24_17 = var6_8;
                                        var23_18 = Enchantments.SILK_TOUCH;
                                        v2 = LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)var23_18, var24_17);
                                        if (var9_10 == 0) {
                                            v2 = v2 > 0 ? 5 >> 2 : 0;
                                        }
                                        var11_19 = v2;
                                        var28_20 = var6_8;
                                        var27_21 = Enchantments.FORTUNE;
                                        v3 = LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)var27_21, var28_20);
                                        if (var9_10 == 0) {
                                            v3 = v3 > 0 ? 3 >> 1 : 0;
                                        }
                                        var12_22 = v3;
                                        var36_23 = var6_8;
                                        var35_24 = var1_2;
                                        var1_3 = HolderUtil.calcBool_165(var35_24, var36_23);
                                        var40_25 = var6_8;
                                        var39_26 = var35_24;
                                        var13_27 = HolderUtil.calcBool_169(var39_26, var40_25);
                                        v4 = var12_22;
                                        if (var9_10 != 0) break block12;
                                        if (v4 == 0) break block13;
                                        v4 = (int)var13_27;
                                        if (var9_10 != 0) break block12;
                                        if (v4 == 0 || var10_11.enumSetting.getValue() != FORTUNESILKTOUCHMode.FORTUNE) break block13;
                                        var0_1 *= 3.0f;
                                        v5 = var6_8;
                                        break block14;
                                    }
                                    v4 = var11_19;
                                }
                                if (var9_10 != 0) ** GOTO lbl58
                                if (v4 == 0) ** GOTO lbl-1000
                                v4 = var1_3;
                                if (var9_10 == 0) {
                                    ** if (v4 == 0 || var10_11.enumSetting.getValue() != FORTUNESILKTOUCHMode.SILKTOUCH) goto lbl-1000
lbl-1000:
                                    // 1 sources

                                    {
                                        var0_1 *= 3.0f;
                                        v5 = var6_8;
                                        ** GOTO lbl61
                                    }
                                }
                                ** GOTO lbl58
lbl-1000:
                                // 2 sources

                                {
                                    v4 = var11_19;
lbl58:
                                    // 3 sources

                                    if (v4 == 0 && var10_11.enumSetting.getValue() != FORTUNESILKTOUCHMode.SILKTOUCH) {
                                        var0_1 *= 1.01f;
                                    }
                                    v5 = var6_8;
                                }
                            }
                            var31_28 = v5;
                            var34_29 = var6_8;
                            var1_3 = var31_28.method_7936() - var34_29.method_7919();
                            if (var9_10 != 0) break block15;
                            if ((double)var0_1 > var2_4.get()) break block16;
                            v6 = ((Boolean)var10_11.booleanSetting_3.getValue()).booleanValue();
                            if (var9_10 != 0) break block17;
                            if (v6 == 0) break block18;
                            cfr_temp_0 = (double)var0_1 - var2_4.doubleValue();
                            v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            if (var9_10 != 0) break block17;
                            if (v6 != 0) break block18;
                            v6 = var3_5.get();
                            if (var9_10 != 0) break block17;
                            if (v6 <= 0) break block18;
                            v6 = var1_3;
                            if (var9_10 != 0) break block19;
                            if (v6 == 0) break block16;
                            v6 = var1_3;
                        }
                        v7 = var3_5.get();
                        if (var9_10 != 0) break block17;
                        if (v6 <= v7) break block18;
                    }
                    var2_4.set((double)var0_1);
                }
                var3_5.set(var1_3);
                var4_6.set(var5_7);
            }
            v6 = 0;
            v7 = 1;
        }
        return (boolean)v6;
    }

    /*
     * Enabled aggressive block sorting
     */
    public float calcFloat_10(ItemStack class_17992, BlockState class_26802) {
        float f;
        float f2;
        block12: {
            boolean bl;
            block11: {
                int n;
                block8: {
                    float f3;
                    block9: {
                        int n2;
                        int n3;
                        block10: {
                            long l = longValue ^ 0x5EF7ED76EEA7L;
                            n = AutoEat.getInt_73();
                            AutoTool autoTool = this;
                            BlockState class_26803 = class_26802;
                            ItemStack class_17993 = class_17992;
                            f2 = f3 = class_17993.method_7924(class_26803);
                            if (n != 0) break block8;
                            if (!(f2 > 1.0f)) break block9;
                            ItemStack class_17994 = class_17992;
                            n3 = class_17994.method_7960();
                            if (n != 0) break block10;
                            if (n3 != 0) break block9;
                            ItemStack class_17995 = class_17992;
                            ResourceKey class_53212 = Enchantments.EFFICIENCY;
                            n3 = n2 = LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)class_53212, class_17995);
                        }
                        if (n3 > 0) {
                            int n4 = n2;
                            f3 += (float)(n4 * n4 + (3 >> 1));
                        }
                    }
                    f2 = f3;
                }
                BlockState class_26804 = class_26802;
                bl = ((BlockBehaviour.class_4971)class_26804).method_29291();
                if (n != 0) break block11;
                if (!bl) break block12;
                BlockState class_26805 = class_26802;
                ItemStack class_17996 = class_17992;
                bl = class_17996.method_7951(class_26805);
            }
            if (!bl) {
                f = 100.0f;
                return f2 / f;
            }
        }
        f = 30.0f;
        return f2 / f;
    }

    public AutoTool() {
        long l = longValue ^ 0xD797987AE78L;
        long cfr_ignored_0 = 0x61E83FB59AD6F6B4L ^ l;
        long cfr_ignored_1 = 0x37D79BFAF5A9110BL ^ l;
        super("AutoTool", "Automatically switch to the best tool", ModuleCategory.PLAYER);
        AutoTool autoTool = this;
        long cfr_ignored_2 = 0x6B98598EF73D5014L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Attacking", (2 ^ 3) != 0);
        AutoTool autoTool2 = this;
        long cfr_ignored_3 = 0x2C5DA148486CE5C4L ^ l;
        long cfr_ignored_4 = 0x5E2CD4B39A7D31F3L ^ l;
        autoTool.booleanSetting_4 = new BooleanSetting("DisableShields", "Use an axe to disable the targets shield", 5 >> 2);
        AutoTool autoTool3 = this;
        long cfr_ignored_5 = 0x42038E34114D420L ^ l;
        this.booleanSetting_6 = new BooleanSetting("RequireAura", 3 >> 2);
        AutoTool autoTool4 = this;
        long cfr_ignored_6 = 0x5C54B09598DCD180L ^ l;
        this.booleanSetting = new BooleanSetting("Mining", (2 ^ 3) != 0);
        AutoTool autoTool5 = this;
        long cfr_ignored_7 = 0x5400488DCCCE7557L ^ l;
        long cfr_ignored_8 = 0x6DA3474251ADFC8DL ^ l;
        this.enumSetting = new EnumSetting<FORTUNESILKTOUCHMode>("Prefer", "Which enchant to prioritize for blocks benefit from both", FORTUNESILKTOUCHMode.FORTUNE);
        AutoTool autoTool6 = this;
        long cfr_ignored_9 = 0x35E245CAC3439A0AL ^ l;
        long cfr_ignored_10 = 0x7503037220326406L ^ l;
        this.booleanSetting_3 = new BooleanSetting("DurabilityPriority", "Always use the lowest durability tool", (2 & 5) != 0);
        AutoTool autoTool7 = this;
        long cfr_ignored_11 = 0x3A3309FC538944FBL ^ l;
        long cfr_ignored_12 = 0x3F39863B46BF62E2L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Return", "Swap back to the previous item", (2 ^ 3) != 0);
        AutoTool autoTool8 = this;
        long cfr_ignored_13 = 0x212B0FEBB2F42EA1L ^ l;
        long cfr_ignored_14 = 0x6C8314B9367F0D40L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Inventory", "Pull tools out of the inventory", 5 >> 2);
        AutoTool autoTool9 = this;
        long cfr_ignored_15 = 0x42C96E2BECBEB9B4L ^ l;
        long cfr_ignored_16 = 0x4E98548BE0E3CE64L ^ l;
        this.numberSetting = new NumberSetting<Integer>("MinDurability", 5 >> 2, 3 ^ 3, 100);
        AutoTool autoTool10 = this;
        long cfr_ignored_17 = 0x2A96BC7925DD7806L ^ l;
        long cfr_ignored_18 = 0x3DC1D6F3BFC29FFFL ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("Delay", 3 & 4, 2 & 5, 20);
        AutoTool autoTool11 = this;
        this.timer = new Timer();
        this.intValue_1 = -1;
        this.intValue = -1;
        AutoTool.autoTool = this;
        long cfr_ignored_19 = 0x5BB23EBBF86EA586L ^ l;
        AutoTool autoTool12 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(autoTool12, "delayTimer", () -> {
            long l = longValue ^ 0x31D3BBB391FDL;
            return this.timer;
        });
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.booleanSetting_4;
        settingArray[2 ^ 3] = this.booleanSetting_6;
        this.booleanSetting_5.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.enumSetting;
        settingArray2[3 & 5] = this.booleanSetting_3;
        this.booleanSetting.addSubSettings(settingArray2);
        long cfr_ignored_20 = 0x4AEAE3CE42CFD42L ^ l;
        Setting[] settingArray3 = new Setting[6];
        settingArray3[5 >> 3] = this.booleanSetting_5;
        settingArray3[3 >> 1] = this.booleanSetting;
        settingArray3[2] = this.booleanSetting_1;
        settingArray3[3] = this.booleanSetting_2;
        settingArray3[4] = this.numberSetting;
        settingArray3[5] = this.numberSetting_1;
        this.registerSettings(settingArray3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    public void setEventInteract(EventInteract var1_2) {
        block36: {
            block37: {
                block23: {
                    block39: {
                        block38: {
                            block32: {
                                block33: {
                                    block35: {
                                        block34: {
                                            block30: {
                                                block31: {
                                                    block29: {
                                                        block28: {
                                                            block27: {
                                                                block24: {
                                                                    block26: {
                                                                        block25: {
                                                                            var2_4 = AutoTool.longValue ^ 82378437542578L;
                                                                            var4_5 = AutoEat.getInt_73();
                                                                            var6_6 = this;
                                                                            if (!((Boolean)var6_6.booleanSetting_5.getValue()).booleanValue()) break block24;
                                                                            v0 = var1_2;
                                                                            if (var4_5 != 0) break block25;
                                                                            if (v0.getAction() != EventInteract$Action.ATTACK) break block24;
                                                                            v0 = var1_2;
                                                                        }
                                                                        var7_7 = v0;
                                                                        this = var7_7.getTargetEntity();
                                                                        v1 /* !! */  = this;
                                                                        if (var4_5 != 0) break block26;
                                                                        if (!(v1 /* !! */  instanceof LivingEntity)) break block24;
                                                                        v1 /* !! */  = this;
                                                                    }
                                                                    var5_8 = (LivingEntity)v1 /* !! */ ;
                                                                    if (var4_5 == 0) break block27;
                                                                }
                                                                return;
                                                            }
                                                            v2 = AutoEat.autoEat.isEnabled_1231();
                                                            if (var4_5 != 0) break block28;
                                                            if (v2 != 0) break block29;
                                                            v2 = AutoTotem.autoTotem.isEnabled_1070();
                                                        }
                                                        if (var4_5 != 0) break block30;
                                                        if (v2 == 0) break block31;
                                                    }
                                                    return;
                                                }
                                                v2 = ((Boolean)var6_6.booleanSetting_6.getValue()).booleanValue();
                                            }
                                            if (var4_5 == 0) {
                                                if (v2 != 0 && (var10_9 = Aura.aura).getclass_1297() == null) {
                                                    return;
                                                }
                                                v3 = var6_6;
                                                v2 = v3.timer.ticksPassed((Integer)v3.numberSetting_1.getValue());
                                            }
                                            if (var4_5 != 0) break block32;
                                            if (v2 != 0) break block33;
                                            v4 = var6_6;
                                            if (var4_5 != 0) break block34;
                                            if (!v4.boolValue) break block35;
                                            v4 = var6_6;
                                        }
                                        v4.timer.reset();
                                    }
                                    return;
                                }
                                var14_10 = var5_8;
                                var13_11 = var6_6;
                                v2 = var13_11.calcInt_612(var14_10);
                            }
                            v5 = var0_1 = v2;
                            v6 = -1;
                            if (var4_5 != 0) break block36;
                            if (v5 != v6) break block37;
                            var17_12 = Globals.Minecraft;
                            var20_13 = var17_12.player;
                            var24_14 = ((LivingEntity)var20_13).method_6047();
                            var23_15 = var6_6;
                            v7 = var23_15.calcBool_61(var24_14);
                            if (var4_5 != 0) break block38;
                            if (v7 != 0) break block39;
                            1755900584129588190L ^ var2_4;
                            v7 = 44;
                        }
                        v8 = var1_3 = v7;
                        while (true) {
                            block41: {
                                block40: {
                                    if (((Boolean)var6_6.booleanSetting_2.getValue()).booleanValue()) {
                                        4126957633750451462L ^ var2_4;
                                        v9 = 9;
                                        if (var4_5 == 0) {
                                            // empty if block
                                        }
                                    } else {
                                        3254399629547217827L ^ var2_4;
                                        v9 = 36;
                                    }
                                    if (v8 < v9) break;
                                    var27_20 = Globals.Minecraft;
                                    var30_21 = var27_20.player;
                                    var33_16 = ((Player)var30_21).inventoryMenu.method_7611(var1_3);
                                    var5_8 = var33_16.method_7677();
                                    var36_17 = var5_8;
                                    v5 = (int)var36_17.method_7960();
                                    if (var4_5 != 0) break block23;
                                    if (v5 != 0) break block40;
                                    var40_19 = var5_8;
                                    var39_18 = var6_6;
                                    v8 = (int)var39_18.calcBool_61((ItemStack)var40_19);
                                    if (var4_5 != 0) continue;
                                    if (v8 == 0) break block41;
                                }
                                v5 = var0_1 = var1_3;
                                break block23;
                            }
                            v8 = --var1_3;
                        }
                    }
                    v5 = var0_1;
                }
                v6 = -1;
                if (var4_5 == 0) {
                    if (v5 == v6) {
                        return;
                    } else {
                        ** GOTO lbl122
                    }
                }
                break block36;
            }
            v5 = var0_1;
            7346203003316844406L ^ var2_4;
            v6 = 36;
        }
        if (var4_5 != 0) ** GOTO lbl140
        if (v5 >= v6) {
            v5 = var0_1;
            2803667464872263751L ^ var2_4;
            v6 = 9;
lbl140:
            // 2 sources

            InventoryUtils.setHotbarSlot(v5 % v6);
            v10 = var6_6;
        } else {
            v10 = var6_6;
            var6_6.intValue = var0_1;
            AutoTool.doInt_7(var6_6.intValue, InventoryUtils.getSelectedHotbarSlot());
        }
        v10.boolValue = true;
        var6_6.timer.reset();
    }

    private double calcDouble_7(ItemStack object, LivingEntity class_13092) {
        double d;
        block5: {
            boolean bl;
            block6: {
                int n;
                block4: {
                    long l = longValue ^ 0x7C083E8C4909L;
                    n = AutoEat.getInt_73();
                    AutoTool autoTool = autoTool2;
                    AutoTool autoTool2 = object;
                    object = autoTool;
                    LivingEntity class_13093 = class_13092;
                    AutoTool autoTool3 = autoTool2;
                    Object object2 = object;
                    d = ((AutoTool)object2).calcDouble_6((ItemStack)autoTool3, class_13093);
                    AutoTool autoTool4 = autoTool2;
                    Object object3 = object2;
                    double d2 = ((AutoTool)object3).calcDouble_8((ItemStack)autoTool4);
                    d *= d2;
                    bl = (Boolean)object2.booleanSetting_4.getValue();
                    if (n != 0) break block4;
                    if (!bl) break block5;
                    LivingEntity class_13094 = class_13092;
                    bl = class_13094.method_6039();
                }
                if (n != 0) break block6;
                if (!bl) break block5;
                AutoTool autoTool = autoTool2;
                bl = ItemUtils.isAxe((ItemStack)autoTool);
            }
            if (bl) {
                d *= 10.0;
            }
        }
        return d;
    }

    private int calcInt_612(LivingEntity class_13092) {
        AtomicInteger atomicInteger;
        long l = longValue ^ 0x1882DE0C49C9L;
        AutoTool autoTool = atomicInteger;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        LivingEntity class_13093 = class_13092;
        ItemStack class_17992 = ((LivingEntity)class_7462).method_6047();
        AutoTool autoTool2 = autoTool;
        AtomicDouble atomicDouble = new AtomicDouble(autoTool2.calcDouble_7(class_17992, class_13093));
        atomicInteger = new AtomicInteger(-1);
        boolean bl = 4 ^ 5;
        InventoryUtils.loopInventory((n, object) -> {
            long l = longValue ^ 0x53538F1B41D2L;
            int n2 = AutoEat.getInt_74();
            AutoTool autoTool = autoTool2;
            AutoTool autoTool2 = object;
            Object object2 = object = autoTool;
            AutoTool autoTool3 = autoTool2;
            if (n2 != 0) {
                Object object3 = object2;
                AutoTool autoTool4 = autoTool3;
                if (!((AutoTool)object3).calcBool_61((ItemStack)autoTool4)) {
                    return 3 >> 2;
                }
                object2 = object;
                autoTool3 = autoTool2;
            }
            LivingEntity class_13093 = class_13092;
            AutoTool autoTool5 = autoTool3;
            Object object4 = object2;
            double d = ((AutoTool)object4).calcDouble_7((ItemStack)autoTool5, class_13093);
            double d2 = d - atomicDouble.get();
            double d3 = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
            if (n2 != 0) {
                if (d3 > 0) {
                    atomicDouble.set(d);
                    atomicInteger.set((int)n);
                }
                d3 = 0.0;
            }
            return (boolean)d3;
        }, (Boolean)autoTool.booleanSetting_2.getValue(), (2 & 5) != 0, bl, bl);
        return atomicInteger.get();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    @Subscribe(priority=-1)
    private void setEventUpdate(EventUpdate var1_3) {
        block41: {
            block42: {
                block37: {
                    block44: {
                        block43: {
                            block45: {
                                block39: {
                                    block40: {
                                        block38: {
                                            var2_4 = AutoTool.longValue ^ 129566524385942L;
                                            var4_5 = AutoEat.getInt_73();
                                            v0 = this;
                                            this = var1_3;
                                            var1_3 = v0;
                                            v1 = AutoEat.autoEat.isEnabled_1231();
                                            if (var4_5 == 0) {
                                                if (v1 != 0) return;
                                                v1 = AutoTotem.autoTotem.isEnabled_1070();
                                            }
                                            if (var4_5 == 0) {
                                                if (v1 != 0) {
                                                    return;
                                                }
                                                v1 = ((Boolean)var1_3.booleanSetting.getValue()).booleanValue();
                                            }
                                            if (var4_5 != 0) break block38;
                                            if (v1 == 0) ** GOTO lbl-1000
                                            v1 = Globals.Minecraft.gameMode.method_2923();
                                            if (var4_5 != 0) break block38;
                                            if (v1 != 0) ** GOTO lbl-1000
                                            cfr_temp_0 = ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).getDestroyProgress() - var1_3.floatValue;
                                            v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            if (var4_5 == 0) {
                                                ** if (v1 == 0) goto lbl-1000
                                            }
                                            break block38;
lbl-1000:
                                            // 2 sources

                                            {
                                                v1 = 1;
                                                ** GOTO lbl31
                                            }
lbl-1000:
                                            // 2 sources

                                            {
                                                v1 = 0;
                                            }
                                        }
                                        var0_1 = v1;
                                        var1_3.floatValue = ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).getDestroyProgress();
                                        v2 = var0_1;
                                        if (var4_5 != 0) break block39;
                                        if (v2 == 0) break block40;
                                        var0_2 = ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).getDestroyBlockPos();
                                        v3 = var5_6 = super.calcInt_611(var0_2);
                                        if (var4_5 != 0) break block41;
                                        if (v3 != -1) break block42;
                                        var8_7 = Globals.Minecraft;
                                        var11_8 = var8_7.player;
                                        var15_9 = ((LivingEntity)var11_8).method_6047();
                                        var14_10 = var1_3;
                                        v4 = ((AutoTool)var14_10).calcBool_61(var15_9);
                                        if (var4_5 != 0) break block43;
                                        if (v4 != 0) break block44;
                                        6441616163456302726L ^ var2_4;
                                        v4 = 44;
                                        break block43;
                                    }
                                    v5 = var1_3;
                                    if (var4_5 != 0) break block45;
                                    v2 = ((Boolean)v5.booleanSetting_1.getValue()).booleanValue();
                                }
                                if (v2 != 0) {
                                    v6 = var1_3;
                                    if (var4_5 == 0) {
                                        if (v6.boolValue) {
                                            v7 = var1_3;
                                            v8 = v7.timer.ticksPassed((Integer)v7.numberSetting_1.getValue());
                                            if (var4_5 == 0) {
                                                if (!v8) return;
                                                v8 = Globals.Minecraft.options.keyAttack.method_1434();
                                            }
                                            if (v8 || (var34_19 = Aura.aura).getclass_1297() != null) {
                                                return;
                                            }
                                            v9 = var1_3.intValue;
                                            v10 = -1;
                                            if (var4_5 == 0) {
                                                if (v9 != v10) {
                                                    var0_1 = var1_3.intValue;
                                                    var37_20 = Globals.Minecraft;
                                                    var40_21 = var37_20.player;
                                                    v11 = ((Player)var40_21).method_45015();
                                                    if (var4_5 == 0) {
                                                        if (v11 != 0) {
                                                            5690212042890248055L ^ var2_4;
                                                            var0_1 += -9 + ContainerUtils.getMenuSize(ContainerUtils.getContainerMenu());
                                                        }
                                                        AutoTool.doInt_7(var0_1, InventoryUtils.getSelectedHotbarSlot());
                                                        v11 = 3 >> 2;
                                                    }
                                                    var1_3.timer.reset();
                                                    var1_3.boolValue = v11;
                                                    return;
                                                }
                                                v9 = var1_3.intValue_1;
                                                v10 = -1;
                                            }
                                            if (var4_5 == 0) {
                                                if (v9 == v10) return;
                                                v9 = 3;
                                                v10 = 2;
                                            }
                                            v12 = var1_3;
                                            InventoryUtils.setHotbarSlot(v12.intValue_1);
                                            v12.timer.reset();
                                            v12.boolValue = v9 >> v10;
                                            return;
                                        }
                                        v6 = var1_3;
                                    }
                                    var1_3.intValue_1 = InventoryUtils.getSelectedHotbarSlot();
                                    v6.intValue = -1;
                                    return;
                                }
                                v13 = var1_3;
                                v13.intValue_1 = -1;
                                v13.intValue = -1;
                                v5 = var1_3;
                            }
                            v5.boolValue = 3 & 4;
                            return;
                        }
                        v14 = var6_11 = v4;
                        while (true) {
                            block47: {
                                block46: {
                                    if (((Boolean)var1_3.booleanSetting_2.getValue()).booleanValue()) {
                                        2803666205760612451L ^ var2_4;
                                        v15 = 9;
                                        if (var4_5 == 0) {
                                            // empty if block
                                        }
                                    } else {
                                        7346157755552718674L ^ var2_4;
                                        v15 = 36;
                                    }
                                    if (v14 < v15) break;
                                    var18_13 = Globals.Minecraft;
                                    var21_14 = var18_13.player;
                                    var24_15 = ((Player)var21_14).inventoryMenu.method_7611(var6_11);
                                    var27_16 = var7_12 = var24_15.method_7677();
                                    v16 = (int)var27_16.method_7960();
                                    if (var4_5 != 0) break block37;
                                    if (v16 != 0) break block46;
                                    var31_18 = var7_12;
                                    var30_17 = var1_3;
                                    v14 = (int)((AutoTool)var30_17).calcBool_61(var31_18);
                                    if (var4_5 != 0) continue;
                                    if (v14 == 0) break block47;
                                }
                                v16 = var5_6 = var6_11;
                                break block37;
                            }
                            v14 = --var6_11;
                        }
                    }
                    v16 = var5_6;
                }
                if (v16 == -1) {
                    var1_3.timer.reset();
                    return;
                }
            }
            v17 = var1_3;
            v3 = (int)v17.timer.ticksPassed((Integer)v17.numberSetting_1.getValue());
        }
        if (var4_5 == 0) {
            if (v3 == 0) {
                return;
            }
            v3 = var5_6;
        }
        7346157755552718674L ^ var2_4;
        v18 = 36;
        if (var4_5 != 0) ** GOTO lbl199
        if (v3 >= v18) {
            v3 = var5_6;
            2803666205760612451L ^ var2_4;
            v18 = 9;
lbl199:
            // 2 sources

            InventoryUtils.setHotbarSlot(v3 % v18);
            v19 = var1_3;
        } else {
            v19 = var1_3;
            var1_3.intValue = var5_6;
            AutoTool.doInt_7(var1_3.intValue, InventoryUtils.getSelectedHotbarSlot());
        }
        v19.boolValue = true;
        var1_3.timer.reset();
    }

    public double calcDouble_8(ItemStack object) {
        double d;
        block2: {
            long l = longValue ^ 0x76A126B878D3L;
            AutoTool autoTool = object2;
            Object object2 = object;
            object = autoTool;
            Minecraft class_3102 = Globals.Minecraft;
            Holder class_68802 = Attributes.ATTACK_SPEED;
            LocalPlayer class_7462 = class_3102.player;
            double d2 = ((LivingEntity)class_7462).method_45326(class_68802);
            int n = AutoEat.getInt_73();
            EquipmentSlot class_13042 = EquipmentSlot.MAINHAND;
            Holder class_68803 = Attributes.ATTACK_SPEED;
            AutoTool autoTool2 = object2;
            Object object3 = object2 = ItemUtils.getAttributeModifiers((ItemStack)autoTool2, (Holder<Attribute>)class_68803, class_13042).iterator();
            while (object3.hasNext()) {
                net.minecraft.world.entity.ai.attributes.AttributeModifier class_13222 = (net.minecraft.world.entity.ai.attributes.AttributeModifier)object2.next();
                d = d2 + class_13222.amount();
                if (n == 0) {
                    d2 = d;
                    object3 = object2;
                    continue;
                }
                break block2;
            }
            d = d2;
        }
        return d;
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setStringBufferUtil(StringBufferUtil var1_2) {
        block24: {
            block25: {
                block18: {
                    block27: {
                        block26: {
                            block23: {
                                block22: {
                                    block21: {
                                        block20: {
                                            block19: {
                                                var2_3 = AutoTool.longValue ^ 93817082806601L;
                                                var4_4 = AutoEat.getInt_74();
                                                v0 = this;
                                                this = var1_2;
                                                var1_2 = v0;
                                                if (!((Boolean)var1_2.booleanSetting.getValue()).booleanValue()) break block19;
                                                var31_5 = Globals.Minecraft;
                                                if (var31_5.level != null && this.getclass_2338() != null) break block20;
                                            }
                                            return;
                                        }
                                        v1 = AutoEat.autoEat.isEnabled_1231();
                                        if (var4_4 == 0) break block21;
                                        if (v1) break block22;
                                        v1 = AutoTotem.autoTotem.isEnabled_1070();
                                    }
                                    if (!v1) break block23;
                                }
                                return;
                            }
                            this = this.getclass_2338();
                            v2 = var0_1 = super.calcInt_611((BlockPos)this);
                            if (var4_4 == 0) break block24;
                            if (v2 != -1) break block25;
                            var7_6 = Globals.Minecraft;
                            var10_7 = var7_6.player;
                            var14_8 = ((LivingEntity)var10_7).method_6047();
                            var13_9 = var1_2;
                            v3 = ((AutoTool)var13_9).calcBool_61(var14_8);
                            if (var4_4 == 0) break block26;
                            if (v3 != 0) break block27;
                            6441580414014723417L ^ var2_3;
                            v3 = 44;
                        }
                        v4 = var5_10 = v3;
                        while (true) {
                            block29: {
                                block28: {
                                    if (((Boolean)var1_2.booleanSetting_2.getValue()).booleanValue()) {
                                        2803700822883222460L ^ var2_3;
                                        v5 = 9;
                                        if (var4_4 != 0) {
                                            // empty if block
                                        }
                                    } else {
                                        7346192374285956237L ^ var2_3;
                                        v5 = 36;
                                    }
                                    if (v4 < v5) break;
                                    var17_12 = Globals.Minecraft;
                                    var20_13 = var17_12.player;
                                    var23_14 = ((Player)var20_13).inventoryMenu.method_7611(var5_10);
                                    var26_15 = var6_11 = var23_14.method_7677();
                                    v6 = (int)var26_15.method_7960();
                                    if (var4_4 == 0) break block18;
                                    if (v6 != 0) break block28;
                                    var30_17 = var6_11;
                                    var29_16 = var1_2;
                                    v4 = (int)((AutoTool)var29_16).calcBool_61(var30_17);
                                    if (var4_4 == 0) continue;
                                    if (v4 == 0) break block29;
                                }
                                v6 = var0_1 = var5_10;
                                break block18;
                            }
                            v4 = --var5_10;
                        }
                    }
                    v6 = var0_1;
                }
                if (v6 == -1) {
                    var1_2.timer.reset();
                    return;
                }
            }
            v7 = var1_2;
            v2 = (int)v7.timer.ticksPassed((Integer)v7.numberSetting_1.getValue());
        }
        if (var4_4 != 0) {
            if (v2 == 0) {
                return;
            }
            v2 = var0_1;
        }
        7346192374285956237L ^ var2_3;
        v8 = 36;
        if (var4_4 == 0) ** GOTO lbl109
        if (v2 >= v8) {
            v2 = var0_1;
            2803700822883222460L ^ var2_3;
            v8 = 9;
lbl109:
            // 2 sources

            InventoryUtils.setHotbarSlot(v2 % v8);
            v9 = var1_2;
        } else {
            v9 = var1_2;
            var1_2.intValue = var0_1;
            AutoTool.doInt_7(var1_2.intValue, InventoryUtils.getSelectedHotbarSlot());
        }
        v9.boolValue = true;
        var1_2.timer.reset();
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x6A4B622B56CL;
        this.boolValue = 2 & 5;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public int calcInt_613(BlockState var1_3) {
        var2_4 = AutoTool.longValue ^ 84058726293L;
        var4_5 = AutoEat.getInt_73();
        v0 = var5_6 = this;
        var8_7 = Globals.Minecraft;
        var11_8 = var8_7.player;
        v1 = ((LivingEntity)var11_8).method_6047();
        if (var4_5 != 0) ** GOTO lbl15
        var14_10 = v0;
        var15_9 = v1;
        if (var14_10.calcBool_61(var15_9)) {
            v0 = var5_6;
            var18_11 = Globals.Minecraft;
            var21_12 = var18_11.player;
            v1 = ((LivingEntity)var21_12).method_6047();
lbl15:
            // 2 sources

            var26_13 = var1_3;
            var25_14 = v1;
            var24_15 = v0;
            v2 = var24_15.calcFloat_10(var25_14, var26_13) * 1.01f;
        } else {
            v2 = 0.0f;
        }
        var0_1 = v2;
        var0_2 = new AtomicDouble((double)var0_1);
        var7_16 = new AtomicInteger(5 >> 3);
        var6_17 = new AtomicInteger(-1);
        v3 = 3 & 5;
        InventoryUtils.loopInventory((BiFunction<Integer, ItemStack, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, lambda$getBestDigToolSlot$2(net.minecraft.world.level.block.state.BlockState com.google.common.util.concurrent.AtomicDouble java.util.concurrent.atomic.AtomicInteger java.util.concurrent.atomic.AtomicInteger java.lang.Integer net.minecraft.world.item.ItemStack ), (Ljava/lang/Integer;Lnet/minecraft/ItemStack;)Ljava/lang/Boolean;)((AutoTool)var5_6, (BlockState)var1_3, (AtomicDouble)var0_2, (AtomicInteger)var7_16, (AtomicInteger)var6_17), (Boolean)var5_6.booleanSetting_2.getValue(), 5 >> 3, v3, v3);
        return var6_17.get();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoTool.longValue = VectorUtil.calcUtil3_2(613716483701583680L, -8069531371889811329L, MethodHandles.lookup().lookupClass()).calcLong_10(10039887370606L);
                        AutoTool.listOfObject = new Object[188];
                        AutoTool.listOfString_2 = new String[188];
                        AutoTool.doVoid_531();
                        AutoTool.map = new HashMap<K, V>(13);
                        var11 = AutoTool.longValue ^ 98715821808790L;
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
                        var20_3 = new String[18];
                        var18_4 = 0;
                        var17_5 = "\u00eb\u00b0T\u00e7d\u00f27;\u0095\u0093\u0010\u0099\u0000O\u0093Y@\u00b6\u00a7\u00ad&k\u00d4\u00f2\u001e!\u0001J\u00a9\u00de\u0091\u00b1(\u0002\u001f\"\u00c7\u00ef\u00e9ue\u00c3\u008c\u00b2\u00eev\u00dd\u009d\u00e7(\u00f4\u00d8\u0003\u00fa\u00e7\u00e2*\u00931<de%\u000b8\u00f4Yty\u0080B1\u00d6\u00can\r\u0099\u00f686w\u00feH\u00c3\u008ad\u0081z\u00aa>WU\u00f4o\u00d6N\u0088fbtQ\u0096Z\u0011\u0017\u00d0\u0081\u001f\u00e1\u0089\u00e9\u00feK(\u009e\u00db3\u0099\u0089|h`\u00df\u00de\u00b75Z(\u009f\u0010\u00bb\u0015\u0007\u009a\u000f}\u00f49\u00d1)Z\u00d2\u0084X\u008e\u00d2\u0014\u00ff\u00ea\u001e-o_\u0080>1\u00f0\u009e\u0097\u001f]\u000e\u00e3\u00d7\u00fc\u0015\u0017':\u00c5\u00c1,\u00b0qy\u0017j~\u00f4\u00de\u008a\u00f6\u00b2\u00e3\u00eb[\u00e6\u00bb8\u001a\u00c21\u00ad2\u00c4\u0013\u00d0\u00dc\u00fc:s 6\u001f\u000b\u00997\u0087\u00ee\u00caV\u00a3\u00b5Y\u00bep5\u0091(\u0002\u00d2\u007f\u001d\u00c6\t[:%\u0000?gXh7\u0006\u00f9\u00bdS\u0083\u00f58\u00ff\u0089\u00f2\u00d2\u00f8\u00fc\u00e9\u001f\u00f2u\u00f0!\u007f1o/jt\u00183\u00cd*|\u00e3(\u00f2\u00cc_\u00c7\u00d7\u001df+\u00c4\u000e\u007f1^+b\u00d5-\u008c \u001d\u00b6\u00ff)\u00bd?e\u009a\u0089\u00e4\u0004\u00e9\u001fS\u0004]*4\u00c9\u0083\u00a9\u000fk\u00bcC-\u0005\u00c7\u00a2\u00b5c\u00b7 \u00c6\u00af\u00f5\u009f\u00fb\u0087*lG\u007fZ\u00b88}tk\u00f4D\u00ef\u00faDp\u0013\u00cbE\u00d1\u0005\u00b5\u00adM\u009d\u00db \u00eft\u00c6\u00f8\u007f%R&\u0012\u00d0\"*>\u00e63\u0017,K\u00ff2\u00c9\u0010`\u00a4\u00ffz\u0017\u00a3\u00db\u00f6ao\u0010\u0099\u00f0/\u00ca\u009e\u00a5\u00c3\u00da\u0081\u00ddL\u00b0\u009ey\u00da\u00ed\u0010\u009bw\u00cc\u00e0$\u00db\u0087\u0087c\u00e9\u00d2\u00f6\u00ad\u001c\u008fg@o\u0099\u00ecmQ\u00ba\u00b7B\u00ef,A8\u00a5\u0004f&\u00fcbEp\u0005\u0091w\u00a6w\u0091\u00ea\u0098v\">\u00b8\u0016\r\u00e4\u00a9\u00e0\u00b2\u0094$\u00bf\u0015\u007f\u00a0\u00ef\u00e8\u00e1\b\u00fe=+5=\u00d7\u0087\u00f3\u008f\u00e73\u00c50{\u00b4g\u0010\u00ef\u00af\u0080Y\\\u00ac\u000b\u00a7\u00bdn\u0085\u0083\u0093K\u0084\u0019 <\u00b7\u00837\u001c\u0090\u00d3\u00f6V1\u0095\u0082\u0086\u00c6\u0018\u00f8\u009a\u009ca\u0017\u00bb\u0005\f\u00e2\u00a8\u00bc\u00e2\u00f5\u008c\u00d1\u001f\u007f *\u0015)\u00fet\u00e7H\u0095\u0093\u00d7t\u000e\u001d(\u0000\u00b5\u00d6\u00f3Kv\u00dd\u00d9a\u00adV)p\u00ba\u00bf\u0080\u00cb\u00f4Hr\u00bc\u0081\u00d8]\u00dc6\u00f5B[\u00b4|\u00f0O\u00fc\u0087\u0084\u00b9l\u00ff~[\u00b9\u0094\\\u0092n9\u00a2X\u0087\u00bep\u00bbs4\u001e\u00e2\u00f1\u00885\u00d1\u009d\u009e\u00dd\u0016\u0094q\u00030\u00e9\u00c2\u0098\u00d4\u0096\u00d6G\u0015\u0089.\u0085\u00e8p\u00f7J\u0081vt^\u009d5%\u0010\u000f\u00c9\u0018\u000eV\u0014\u0080%\u0000f\t\u00c7\u00e2\u000b\u00be\u0019";
                        var19_6 = "\u00eb\u00b0T\u00e7d\u00f27;\u0095\u0093\u0010\u0099\u0000O\u0093Y@\u00b6\u00a7\u00ad&k\u00d4\u00f2\u001e!\u0001J\u00a9\u00de\u0091\u00b1(\u0002\u001f\"\u00c7\u00ef\u00e9ue\u00c3\u008c\u00b2\u00eev\u00dd\u009d\u00e7(\u00f4\u00d8\u0003\u00fa\u00e7\u00e2*\u00931<de%\u000b8\u00f4Yty\u0080B1\u00d6\u00can\r\u0099\u00f686w\u00feH\u00c3\u008ad\u0081z\u00aa>WU\u00f4o\u00d6N\u0088fbtQ\u0096Z\u0011\u0017\u00d0\u0081\u001f\u00e1\u0089\u00e9\u00feK(\u009e\u00db3\u0099\u0089|h`\u00df\u00de\u00b75Z(\u009f\u0010\u00bb\u0015\u0007\u009a\u000f}\u00f49\u00d1)Z\u00d2\u0084X\u008e\u00d2\u0014\u00ff\u00ea\u001e-o_\u0080>1\u00f0\u009e\u0097\u001f]\u000e\u00e3\u00d7\u00fc\u0015\u0017':\u00c5\u00c1,\u00b0qy\u0017j~\u00f4\u00de\u008a\u00f6\u00b2\u00e3\u00eb[\u00e6\u00bb8\u001a\u00c21\u00ad2\u00c4\u0013\u00d0\u00dc\u00fc:s 6\u001f\u000b\u00997\u0087\u00ee\u00caV\u00a3\u00b5Y\u00bep5\u0091(\u0002\u00d2\u007f\u001d\u00c6\t[:%\u0000?gXh7\u0006\u00f9\u00bdS\u0083\u00f58\u00ff\u0089\u00f2\u00d2\u00f8\u00fc\u00e9\u001f\u00f2u\u00f0!\u007f1o/jt\u00183\u00cd*|\u00e3(\u00f2\u00cc_\u00c7\u00d7\u001df+\u00c4\u000e\u007f1^+b\u00d5-\u008c \u001d\u00b6\u00ff)\u00bd?e\u009a\u0089\u00e4\u0004\u00e9\u001fS\u0004]*4\u00c9\u0083\u00a9\u000fk\u00bcC-\u0005\u00c7\u00a2\u00b5c\u00b7 \u00c6\u00af\u00f5\u009f\u00fb\u0087*lG\u007fZ\u00b88}tk\u00f4D\u00ef\u00faDp\u0013\u00cbE\u00d1\u0005\u00b5\u00adM\u009d\u00db \u00eft\u00c6\u00f8\u007f%R&\u0012\u00d0\"*>\u00e63\u0017,K\u00ff2\u00c9\u0010`\u00a4\u00ffz\u0017\u00a3\u00db\u00f6ao\u0010\u0099\u00f0/\u00ca\u009e\u00a5\u00c3\u00da\u0081\u00ddL\u00b0\u009ey\u00da\u00ed\u0010\u009bw\u00cc\u00e0$\u00db\u0087\u0087c\u00e9\u00d2\u00f6\u00ad\u001c\u008fg@o\u0099\u00ecmQ\u00ba\u00b7B\u00ef,A8\u00a5\u0004f&\u00fcbEp\u0005\u0091w\u00a6w\u0091\u00ea\u0098v\">\u00b8\u0016\r\u00e4\u00a9\u00e0\u00b2\u0094$\u00bf\u0015\u007f\u00a0\u00ef\u00e8\u00e1\b\u00fe=+5=\u00d7\u0087\u00f3\u008f\u00e73\u00c50{\u00b4g\u0010\u00ef\u00af\u0080Y\\\u00ac\u000b\u00a7\u00bdn\u0085\u0083\u0093K\u0084\u0019 <\u00b7\u00837\u001c\u0090\u00d3\u00f6V1\u0095\u0082\u0086\u00c6\u0018\u00f8\u009a\u009ca\u0017\u00bb\u0005\f\u00e2\u00a8\u00bc\u00e2\u00f5\u008c\u00d1\u001f\u007f *\u0015)\u00fet\u00e7H\u0095\u0093\u00d7t\u000e\u001d(\u0000\u00b5\u00d6\u00f3Kv\u00dd\u00d9a\u00adV)p\u00ba\u00bf\u0080\u00cb\u00f4Hr\u00bc\u0081\u00d8]\u00dc6\u00f5B[\u00b4|\u00f0O\u00fc\u0087\u0084\u00b9l\u00ff~[\u00b9\u0094\\\u0092n9\u00a2X\u0087\u00bep\u00bbs4\u001e\u00e2\u00f1\u00885\u00d1\u009d\u009e\u00dd\u0016\u0094q\u00030\u00e9\u00c2\u0098\u00d4\u0096\u00d6G\u0015\u0089.\u0085\u00e8p\u00f7J\u0081vt^\u009d5%\u0010\u000f\u00c9\u0018\u000eV\u0014\u0080%\u0000f\t\u00c7\u00e2\u000b\u00be\u0019".length();
                        var16_7 = 64;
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
                            var20_3[var18_4++] = AutoTool.calcString_413(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d5\u00d0.ok\u00fe\u0013\u00eb\u00f5\u00d31\u00ea%1\u0007e\u009a\\\u00ad\u00ea\u00bc\u001b\u0000\u00a3$\u008a\u00c7\u001a_\u008d\u0000\u00f7@3\u0016#\u0087\u00f7|\r\u00ab\u0010<\u00fa>\u00fc\u0002OG\u00e9\u0092&\u00e7\u00c2{Tn~\u00e5\u00dc\u00e0\u0003T\f\u0090\u00e0\u00fc\u00a9`\u00a6&\u00ca\u00cb\u00d9]^M\u0014h`p\u00db\u00db\u00d4<\u00c3#\u00e0\u00d6\u000e\u0019\u00d0D\u0099\tX\u00bf";
                            var19_6 = "\u00d5\u00d0.ok\u00fe\u0013\u00eb\u00f5\u00d31\u00ea%1\u0007e\u009a\\\u00ad\u00ea\u00bc\u001b\u0000\u00a3$\u008a\u00c7\u001a_\u008d\u0000\u00f7@3\u0016#\u0087\u00f7|\r\u00ab\u0010<\u00fa>\u00fc\u0002OG\u00e9\u0092&\u00e7\u00c2{Tn~\u00e5\u00dc\u00e0\u0003T\f\u0090\u00e0\u00fc\u00a9`\u00a6&\u00ca\u00cb\u00d9]^M\u0014h`p\u00db\u00db\u00d4<\u00c3#\u00e0\u00d6\u000e\u0019\u00d0D\u0099\tX\u00bf".length();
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
                            var20_3[var18_4++] = AutoTool.calcString_413(var21_9).intern();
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
                AutoTool.listOfString = var20_3;
                AutoTool.listOfString_1 = new String[18];
                AutoTool.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u00b7/|\u00d3X\u00cb\u0015h\u0094\u0097\u0092Zc\u008a\u00b3\u0081\u0093\u00e6jJ\u000e(\b\u0084\u00a7\u00ed\u001dU\u0093\u00f9\u00a9\u00f7\u00df\u00a5C\u00c1\u00f2\u0086\u008fv\u00f8\u00bc3o\u00dc\u008c$/\u009eO\u00db7\u0019\u00f7\u008c{\u00d8\u008f_\u009e\u009cjD\u00fb";
                var5_15 = "\u00b7/|\u00d3X\u00cb\u0015h\u0094\u0097\u0092Zc\u008a\u00b3\u0081\u0093\u00e6jJ\u000e(\b\u0084\u00a7\u00ed\u001dU\u0093\u00f9\u00a9\u00f7\u00df\u00a5C\u00c1\u00f2\u0086\u008fv\u00f8\u00bc3o\u00dc\u008c$/\u009eO\u00db7\u0019\u00f7\u008c{\u00d8\u008f_\u009e\u009cjD\u00fb".length();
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
                    var4_14 = "\u00a5\u0007\u001a\u0090y\u00d6\u00b8\u0000\u00e6\u0004\u0089C\u009fvX\u00e8";
                    var5_15 = "\u00a5\u0007\u001a\u0090y\u00d6\u00b8\u0000\u00e6\u0004\u0089C\u009fvX\u00e8".length();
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
        AutoTool.listOfLong = var6_12;
        AutoTool.listOfInteger = new Integer[10];
        AutoTool.listOfString[7] = "\t\u009f\u00e3\u00fb\u0081\u00c3\u00cdQG0\u00a3\u00e2z4t\u007f";
        AutoTool.listOfString[8] = "/\u00e2\u0086\u00b4\u0087\u009d 2";
        AutoTool.listOfString[11] = "\u00fe'iS\u00f8\u00fa6O";
        AutoTool.listOfString_2[1] = "java/lang/Double";
        AutoTool.listOfString_2[2] = "java/lang/Void";
        AutoTool.listOfString_2[4] = "java/lang/Boolean";
        AutoTool.listOfString_2[8] = "java/lang/Integer";
        AutoTool.listOfString_2[38] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_247(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_413(byte[] byArray) {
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

    private static String calcString_414(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6046;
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
            AutoTool.listOfString_1[n2] = AutoTool.calcString_413(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_611(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTool.calcString_414(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_682(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_614(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7793;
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
            AutoTool.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_615(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTool.calcInt_614(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_683(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_616(long l, long l2) {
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
            case 1 -> 61;
            case 2 -> 17;
            case 3 -> 27;
            case 4 -> 47;
            case 5 -> 56;
            case 6 -> 63;
            case 7 -> 49;
            case 8 -> 26;
            case 9 -> 12;
            case 10 -> 9;
            case 11 -> 19;
            case 12 -> 29;
            case 13 -> 4;
            case 14 -> 15;
            case 15 -> 57;
            case 16 -> 62;
            case 17 -> 10;
            case 18 -> 18;
            case 19 -> 5;
            case 20 -> 42;
            case 21 -> 58;
            case 22 -> 6;
            case 23 -> 54;
            case 24 -> 60;
            case 25 -> 21;
            case 26 -> 25;
            case 27 -> 28;
            case 28 -> 44;
            case 29 -> 3;
            case 30 -> 2;
            case 31 -> 23;
            case 32 -> 43;
            case 33 -> 40;
            case 34 -> 0;
            case 35 -> 37;
            case 36 -> 48;
            case 37 -> 8;
            case 38 -> 30;
            case 39 -> 35;
            case 40 -> 51;
            case 41 -> 36;
            case 42 -> 55;
            case 43 -> 14;
            case 44 -> 1;
            case 45 -> 16;
            case 46 -> 33;
            case 47 -> 20;
            case 48 -> 11;
            case 49 -> 53;
            case 50 -> 41;
            case 51 -> 45;
            case 52 -> 39;
            case 53 -> 22;
            case 54 -> 13;
            case 55 -> 46;
            case 56 -> 34;
            case 57 -> 7;
            case 58 -> 31;
            case 59 -> 59;
            case 60 -> 52;
            case 61 -> 38;
            case 62 -> 32;
            default -> 50;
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
        AutoTool.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_531() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "!pEepJ-xD.9F-rE$y\u000b7kA'9F-qK>eW'q\\eVQ-rA(SJ7}D.";
        objectArray[1] = Double.TYPE;
        AutoTool.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = Void.TYPE;
        AutoTool.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "dK\u0016\u0016\u0013\u0014oD\u0007Y\u007f\u0017aF\u0005\u0016S";
        objectArray[4] = Boolean.TYPE;
        AutoTool.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "k\u0017}CFTw\r\u007f\u001f\\@g\u000e4\u000eXHa\u000bnC]Lt\t4\u01f1";
        objectArray[6] = "\u0018\u0007\u0001\u0010\u0015L\u0018\u0007\u0016L\u0019C\u0002L\u0016R\u0019V\u0005=D\tA\u001c";
        objectArray[7] = "7=\u000b\u0012}\u0014<2\u001a]\u001a\u0016)9\u001a\u0016!";
        objectArray[8] = Integer.TYPE;
        AutoTool.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "\u007f]{*f?\u007f]lvj0e\u0016lhj%bg>1:";
        objectArray[10] = "<m\u001c |Q<m\u000b|p^&&\u000bbpK!WY=!\u0001";
        objectArray[11] = "\u00199T\u0005K\u0014\u00071NJ\u0006\u000e\u001d;W\u0016\u0017\u0004\u001d,\f\u0005\u0011\u000e\u001e1AJ$\u0015\u001c5K\u0007,\u000f\u0007=E\u0001\u0017";
        objectArray[12] = "\u000f\u0005i|x\u0004\u0013\u001fk b\u0010\u0003\u001c 1f\u0018\u0005\u0019z|c\u001c\u0010\u001b \u024a";
        objectArray[13] = "\u000b%T\u0000[m\u0017?V\\Ay\u0007<\u001dMEq\u00019G\u0000Hh\ryVXLv\u0010$\u001d^Ey\u001d2A\u0000ln\u00019GgGl\u0001%RM]";
        objectArray[14] = "\"Vw{\u0001%\"V`'\r*8\u001d`9\r??l2gU{";
        objectArray[15] = "Z\u0015yT\u0005VZ\u0015n\b\tY@^n\u0016\tLG/>KX";
        objectArray[16] = "t<<\u0004\u007f_t<+XsPnw+FsEi\u0006\u007f\u001e$";
        objectArray[17] = "(`9\u007fFS4z;#\\G$yp2[T\"<-4@R.|9\u007fgC3f7?S";
        objectArray[18] = "\u0018kq\u001f)5\u0013d`PH;\u0018od\n";
        objectArray[19] = "\u0002?Li\u0007*\u0002?[5\u000b%\u0018t[+\u000b0\u001f\u0005\tpXp";
        objectArray[20] = "/p\u0017t\t\u007f/p\u0000(\u0005p5;\u00006\u0005e2JRmW#";
        objectArray[21] = "Df\u001ef\u001bkX|\u001c:\u0001\u007fH\u007fW+\u0005wNz\rf\bnB:\f<\u0000rX:0&\u001f{E`\u0016:\u0010K_}\u0015;";
        objectArray[22] = "s\r^m\u0017\u001fo\u0017\\1\r\u000b\u007f\u0014\u0017 \t\u0003y\u0011Mm\f\u0007l\u0013\u0017\u01b3";
        objectArray[23] = "H|Bd\u0003\u0006Tf@8\u0019\u0012De\u000b)\u001e\u0001B P>\u0018\u001fT q#\u001c\u0016U";
        objectArray[24] = "b\u00189\u000e,0~\u0002;R6$n\u0001pC2,h\u0004*\u000e?5dD;V;+y\u0019pP2$t\u000f,\u000e\u001b3h\u0004*i01h\u0018?C*aL\t*I1+";
        objectArray[25] = "\u0014Gu\\/4\b]w\u00005 \u0018^<\u001123\u001e\u001ba\u0017)5\u0012[u\\\u00134\u0016Ww\u0000\u000e$\u000fA{\u001c:";
        objectArray[26] = "U\u001f\u0006Mv\u0010I\u0005\u0004\u0011l\u0004Y\u0006O\u0000k\u0017_C\u0012\u0006p\u0011S\u0003\u0006MF\nU\u0001\u0004\u0002j6_\u0019\u0015\nj\u0002";
        objectArray[27] = "NfJ=;SR|Ha!GB\u007f\u0003p%ODzY= KQx\u0003\u01be";
        objectArray[28] = "0R>(s\u0001,H<ti\u0015<Kwem\u001d:N-(`\u00046\u000e\u001ejn\u0016>L*";
        objectArray[29] = "9;\\\rW\u0012'3FB\u001f\u0012=9^\u0005\u0016\t}\u0018C*\f\t0.C\u0003\u0017";
        objectArray[30] = "\u0017\u0015&7y\u0007\u000b\u000f$kc\u0013\u001b\fozg\u001b\u001d\t57j\u0002\u0011I4mb\u001e\u000bI\bmn\u001f-\u0013(ux";
        objectArray[31] = "59e'7@59r{;O/rre;Z(\u0003 :j\u001d";
        objectArray[32] = "pW\u0016O\n\u0006pW\u0001\u0013\u0006\tj\u001c\u0001\r\u0006\u001cmmTY__";
        objectArray[33] = "PX\u0003U\u0003eNP\u0019\u001an\u007fVU\u0010WYyUW";
        objectArray[34] = "\\h>yH+B`$6/*S{)l\t,";
        objectArray[35] = "(u}\bX{(ujTTt2>jJTa5O<\u0017\u0006&";
        objectArray[36] = "f\u000f\u0007Ce,f\u000f\u0010\u001fi#|D\u0010\u0001i6{5B^:w";
        objectArray[37] = "syG\u0007\u0004\u0019syP[\b\u0016i2PE\b\u0003nC\u0001\u001fQ@";
        objectArray[38] = Float.TYPE;
        AutoTool.listOfString_2[38] = "java/lang/Float";
        objectArray[39] = "0eu\u001aY\u0002,\u007fwFC\u0016<|<WG\u001e:yf\u001a\u015d";
        objectArray[40] = "U&o\u0012AZI<mN[NY?&__F_:|\u0012ZBJ8&\u0194";
        objectArray[41] = "2%Md\u0007 9*\\+z8*-Ub";
        objectArray[42] = ";Z0\u0002U}'@2^Oi7CyOKa1F#\u0002Fx=\u0006$UT|1Eyeaa1D3~Bo=[#^^,\u0015K4IT{;Z";
        objectArray[43] = "\u0001\u001dqne!\u001d\u0007s2\u007f5\r\u00048#x&\u000bAe%c \u0007\u0001qnR:\u001b\u0002E%c \u0007\u0001q";
        objectArray[44] = "` rVV\u0000I\u0019nLT\\S\r~O\u001fMT\u001ex\nBKO\u0018tJV\u0000h\tiPX@\\W";
        objectArray[45] = "\u0016[r,\u001d!\nApp\u00075\u001aB;a\u0003=\u001cGa,\u00069\tE;\u01d0";
        objectArray[46] = "sq\rk1,ok\u000f7+8\u007fhD&/0ym\u001ek\")u-\f \"-iq\u000fk.6xv\u0006 m\u0014sg\u001f)&";
        objectArray[47] = "8 xX;H\u0011\u0019dB9\u0014\u000b\rtAr\u0005\f\u001er\u0004/\u0003\u0017\u0018~D;H0\tc^5\b\u0004W";
        objectArray[48] = "\u000e\u0001~j<\u001d\u0012\u001b|6&\t\u0002\u00187'\"\u0001\u0004\u001dmj'\u0005\u0011\u001f7\u0138";
        objectArray[49] = "\u0016hql$h\nrs0>|\u001aq8!9o\u001c4u-;p\u0018trl3e\u001a\u007ff6?r\u0017i8\u00019p\u0014{x&\u0013e\u001a\u007ff6?r\u0017";
        objectArray[50] = "lPm)R,pJouH8`I$dL0fL~)\u047f";
        objectArray[51] = "xX.lnYdB,0tMtAg!pErD=l}\\~\u0004/'}XbX,lqCs_%'2axN<.yov^,%s^n";
        objectArray[52] = "{l\nHD1gv\b\u0014^%wuC\u0005Z-qp\u0019H\u00fc";
        objectArray[53] = "MD\r\u0006f\u0016MD\u001aZj\u0019W\u000f\u001aDj\fP~H\u00102L";
        objectArray[54] = "ppd:{\u001cppsfw\u0013j;sxw\u0006mJ%'$D";
        objectArray[55] = "V_cQ\u0017JJEa\r\r^ZF*\u001c\tV\\CpQ\u0004OP\u0003q\u000b\fSJ\u0003G\u0010\u000bKXDj\u001a\u0017jMDh\f";
        objectArray[56] = "-\u0015L)+Q-\u0015[u'^7^[k'K0/\t0v\u000b";
        objectArray[57] = "HK\r*\u0018'HK\u001av\u0014(R\u0000\u001ah\u0014=UqK7Fv";
        objectArray[58] = "37\u0011-9^/-\u0013q#J?.X`'B9+\u0002-*[5k\u0017`(N/6\u0019q8\u0005?)\u001ff%_r\f;j3B2\b\u0003o?B\f)\u0017z.Y\u001b$\u001bf\u0006D8 ";
        objectArray[59] = "Qk\b!)wQk\u001f}%xK \u001fc%mLQJ<r";
        objectArray[60] = ":%r\u0013!_:%eO-P neQ-E'\u001f5\rx";
        objectArray[61] = "\u000f\u0011\u001f\u001e\u007f\u0006\u000f\u0011\bBs\t\u0015Z\b\\s\u001c\u0012+X\u0001'";
        objectArray[62] = "HO\rY:EHO\u001a\u00056JR\u0004\u001a\u001b6_UuODo";
        objectArray[63] = "\u0011hKNaV\u0011h\\\u0012mY\u000b#\\\fmL\fR\tS8";
        objectArray[64] = "\u0012V.x\u0007{\u0012V9$\u000bt\b\u001d9:\u000ba\u000flhcS$";
        objectArray[65] = "pi\u0014\u001e&\u001cpi\u0003B*\u0013j\"\u0003\\*\u0006mSQ\u0007zF";
        objectArray[66] = "\fP\u0006f\u0004u\fP\u0011:\bz\u0016\u001b\u0011$\bo\u0011jC~\\+";
        objectArray[67] = "f\u007f|G\u0011,f\u007fk\u001b\u001d#|4k\u0005\u001d6{E<ZK";
        objectArray[68] = "N1c\u0014\u0011cR+aH\u000bwB(*Y\u000f\u007fD-p\u0014\n{Q/*_\u0015sO7w\u0014\u0004wL&*\u00d6";
        objectArray[69] = "A2|qz0](~-`$M+5<d,K.oqa(^,5\u01ac";
        objectArray[70] = "xGp\u0019h4d]rEr t^9Tv(r[c\u0019s,gY9\u03f2";
        objectArray[71] = "XHmx7y\u001cA|k\u0007\u021dcP~ e8\u0006@ike";
        objectArray[72] = "'7=1\u0016Iq.&&tF,:=;#\u0017pncWM\u00121&0'\u0013\u0012r0a";
        objectArray[73] = "\u0011d\u0007\nv\u001d\u0005w\u0018XM\u0011\u0017x:\u001e'#\u0016h\u001d\u0002+\u0017\u0000\u0014\u001e\u001c3\u0006A/_]tD{-\u0006\t7D\u0001hX\u00024x";
        objectArray[74] = "?;\u0010yP\u0014|>\u0001cUrck\r\u007fK\u001eQ<@%\u0017r=jNdO\u0000caAb,";
        objectArray[75] = "2\u0012\u001aD=1v\u001b\u000bW\r\u01a0\tK\u0001Fsr0\b\u0005W3";
        objectArray[76] = "\u0006I)lA=\nA\"?;\"\u0007Y3aW\u0010U\u001bj?;z\u0010E-=\u00029\u0014Tm\u0006Vv\u0017H7~V.U\u001bS";
        objectArray[77] = "03v\ne5>6#NUv07\f\u0012)g41\u0017\u00112q]v6\u0015+6d52\u0004k\rd,&\u000fiw!r-\fU";
        objectArray[78] = "x/t{\r\n<&eh=\u01a7CwmeA\u0014z5rgTrx'*b^\u0000&,%d=";
        objectArray[79] = "]{K8\u001c[^iP8\u0006>\u031f\u0011\u00112\u000e\u0006\u0007 Co\u001c\\\u000b\u0011";
        objectArray[80] = ":%\u001fNt@j6B\u000bJ\u0011g:K\u0019#\u001d^4K\t'{;1\u0010\u000f)\te:\u001f\tJ";
        objectArray[81] = "Vg_u\u0003\u0019\u001f0\u00054s\u0007C|\u0006.\u001f5\u00141\\xJb\u0015lY2\u0010\u0010KgV4s";
        objectArray[82] = "4UWD\u000f\u000bo\u0014ZV\ro\u02a0mLOPS}\u0016\u0005\u0018\n\u0012\rQLT\u0015\t4\u0013SV\u0000o6\u0001\u000bS\n\u001dh\n\u0004Ui";
        objectArray[83] = "w DJ]\b3)UYm\u0019Lz\\\u0017QKt:\u0019D\u0010pr=\u001a\u0014VH2xIUm";
        objectArray[84] = "\u001b\u0010\u0017<:W_\u0019\u0006/\n\u0238 H\u000e\"vI\u0019\n\u0011 c/\u001e\u0005\u00079zW^\u0011O \n]D\u0011H'7@\u0010Ev";
        objectArray[85] = "\b\\Hh2]V\\I;8f_\u0005[2?1\u0000]\roS_\b\u0015\u000f5/\u001aA\u0003S+";
        objectArray[86] = "%\u0010MG )j\u0016\u001c@L\u001f\u0013!up\u0016G%\u0010MG )j\u0016\u001c@";
        objectArray[87] = "9.\t/aFc#H,g+n~^$u|? \u0002y\u0019\u00121%\\8tH<d_>";
        objectArray[88] = "E\u0007.wr\bYQ*\"H.yf\u0019\f\u000bgE\u0007.wr\bYQ*\"";
        objectArray[89] = "]3B|N(Sb@gp9SiG`(,IyIwpxHbZ I;Ls\u001a\u001bK)\ryGi\u0015\"\u0002\u007f$";
        objectArray[90] = "\u001d\u0010\u0018\u0010amCF\u0013P2V\u045c{H\f4-G\t\u0016\u0007;+$B\u0014\nqj^\u0007J\u0001rV";
        objectArray[91] = "@f:v-*\u0004o+e\u001d\u0171{b8e{1K\u007fah\u007f";
        objectArray[92] = "\u0003+\u0011\u000b_\u000fS8LNaJP7\\\\&Z9hM\u000e\u001aWK6F\u0001\u001c4\u0003+\u0011\u000b_\u000fS8LNa";
        objectArray[93] = "w(PFG+/'\u0015\u0005~z+0bU\u0002t!*+^CkvvDB\u0015o#L";
        objectArray[94] = "j2uC[Hkc3\u00128PuC9\u00128\rvv5\u0019\u0001Oit \u007f\u0003]1q*\r]V>wI";
        objectArray[95] = "S0^\u000fX\u001b\fb\b\u0001a\u02f712YA\u001a\u0012ClRN\u001cq";
        objectArray[96] = "Xzzp~)\u001aexe\u0018u\t~fktG[3;5\u0018h\u0003;:|c!Ta{\f#|[ye~}wT\u007f\u0006";
        objectArray[97] = "4H$\u000bdy5\u0019bZ\u0007o=\fTJ}i:\u0011|V{qPL`K{fi\u000e\u007fIn\u0000)\u001ah\rykk\r\"\\\u0007";
        objectArray[98] = "\u0015\fvx\u0012r\u0016Yl+\u0007IBS`,\u0011\u001e\u0015\u0002=v}p\u0011U\u007fr\u0013pN\b3&";
        objectArray[99] = " \u000f%\u0011q6d\u00064\u0002A\u01f5\u001bW<\u000f=(\"\u0015#\r(Nc\f}O15*['\u000eA7q\u001b~\r*ufQ/s";
        objectArray[100] = "\r \f\\\u0011&B7[Y!\u0384|*\u001cOY|\u0016e\u000b\u0018\\";
        objectArray[101] = "\u007fQ|2\u0011\u0014;Xm!!\u03f5D\f&2\u0019\u000fu^{ C\u0003D\bg0_W}Kc!\u001fl";
        objectArray[102] = "\u000bWX{[\u001fW[F@\f\u0015F;K$\u0006FC\u0006VpRx";
        objectArray[103] = "#\u0003vu~\u0012:\u0007.*\u0002\u0172Y\u0005k1~L`Gt3k*gHb*rR'\\*3\u0002S3I)3i\u0011$\u0003xM{@)\u0003m&9WcR\u0013";
        objectArray[104] = "#V\u0000R\u0007?g_\u0011A7\u0550\u0018\f\u0010AP7`L\u0004\tIG%H\u0001N\f~fL\u0010\u000e7";
        objectArray[105] = "?\u0019\b \u001bQ(\fU}e\u00064\u0016O\u0019\u000e\u001e0\u000b\ta^[=\u001e3";
        objectArray[106] = "\t]}a:{\u0000Y/~X\u03c0gRr}\"i\u001fP jh\u001b";
        objectArray[107] = "J\u0002>\u0012GzX\u00007I;;XV9RG,Ob5UG SV#)D>KGb\u0012\u0005\u007f\f\u0005X\u0010\\+O\u0005\"U\u0002 L9";
        objectArray[108] = "Wbq\u00043O\u0013k`\u0017\u0003\u00e4l=t\u0007a\u0007\u0014y}\u0016r";
        objectArray[109] = "%\u0013x\\a2{\u0013y\u000fk\trJk\u0006l^-\u0012=Z\u00000%Z?\u0001|ulLc\u001f";
        objectArray[110] = "3m0Bz=$xm\u001f\u0004l<iM\u0016tpU)gD\u007fo'wlKy\f";
        objectArray[111] = "\u001b\b\u0011\n<\u0001\u0015Y\u0013\u0011\u0002\u0016\u0019B\u001a\u0011\u0002U\u0013S\rQx\u0010MX\u000em";
        objectArray[112] = "l><t\u0013:(7oj\u0014_\u029cR?d\u0007/?ia2\fol";
        objectArray[113] = "4#\u0000w\u001ch=!S>\u001c\u001ahqE/\u0000vZ,\u0002u_\u001a4'[w\u0004+fzI-\b\u001au{\u0000s\u0017a<,Z2g";
        objectArray[114] = "+$noc3\u007f:az\\\u014f\u001bo+!,ub;5.9";
        objectArray[115] = "z\u0001\r0\u0018Mt\u0004Xt(\u001az\u0005l\"L\u0018|\u0005Z#h\u0012k\u0013^5s\u0011p\u00057rR\u0015iB\u000e1V\u0004)y";
        objectArray[116] = "2,\t1vk5'\u0017l\u0018N\r\u00055U_H\u0007\u0001vwujt/\bp~t)";
        objectArray[117] = "\u0000\u0000\u0002:5\nIWX{E\u0014\u0015\u001b[a)&BY\u0001?xqC\u000b\u0004}&\u0003\u001d\u0000\u000b{E";
        objectArray[118] = "y\u0010$rk\u0004a\u00144=T\u0018q\u0006?o\u0003O.Zc\u0003mHk[48n\u001dq\b!";
        objectArray[119] = "aE\u0012\u001f\be#Z\u0010\nn90A\u000e\u0004\u0002\u000bb\fP[ng1\u0002\u0015\u0000\u001c9:\r\u0013c";
        objectArray[120] = ">:/=\u00024b61\u0006V4r<*kd:k+#\u0006H7jh7;Uc>V";
        objectArray[121] = "\nZz\ry\u000eP\u0005c\u000f&m\\\u000b~\u007fz\u0016O\u001ceB]\tT\rakp\u00163_9Q/\u000e\u0002\rdCu\u00023";
        objectArray[122] = "a9k\u0004t\u0013t3l\u0004\u0015\u0153\u0011!g_i\u0004 az\u0018|zj8>\u0018kK*%y\r\u0015";
        objectArray[123] = "'\u00074\u0014RVc\u000e%\u0007b\u04bd\u001c\u0002i\u001a\u000bWy]kM\u001a";
        objectArray[124] = "\u000e+5O),J\"$\\\u0019\u02d45s,Qe2\f13SpTG+1\u0013`iZ\u007fe-";
        objectArray[125] = "bOB(.E&FS;\u001e\u012eYSDs\"M\"\u001a\u0013)c=dQC4%\u0004'URt\u001e";
        objectArray[126] = "\u007f\u001c]&J1#MI#\t@)KJ\u0005Y&;}W2Y@\u007f\u001cJ1]0!\u001c\t'\f@{\\V>\u000fy8XG~4";
        objectArray[127] = "AUZ3jr\u001d\u0004N6)\u0003\u0017\u0002M\u001ese\u0004\u0006P3yy=\u0002W(\u0014:B\u0013@<ddBPVm\u0014";
        objectArray[128] = "MJD/nJ@\u001d]n\u0002R\u0019\u001e\\=EBpG[0|\u0017I\u0004_!<,MJD/nJ@\u001d]n\u0002";
        objectArray[129] = "R\u0006\u00144\r{\u0016\u000f\u0005'=\\i_\u000f6C8P\u001c\u000b'\u0003";
        objectArray[130] = "%\u0015=\f6Ca\u001c,\u001f\u0006\u03a0\u001eJ0Q}Xl\u0014;^{";
        objectArray[131] = "J*jL\u0013f\u0014*)ZB\u0016\u001dq{Y\u0016AL/(\u0006z+\tph\u0006Ch\ra(";
        objectArray[132] = "K\\\u00007Lv\u0017P\u001e\f\u000f|\u00060\u0013h\u0011/\u0003\r\u000e<E\u0011CW\u000bvHk\u0006\t\u0000ut";
        objectArray[133] = "^2V:~]J!IhEWY>n:!EYB[-,U\u000e:\u000bh!@4";
        objectArray[134] = " *{\u001d\u00026v3`\n`2'6\u007f\u001c\f\u0000vw$A^W/{`F\u0007>;0nK`%./!\u0002]8z{\u001f";
        objectArray[135] = "oO\u000b\u001eq:;Q\u0004\u000bN\u0107_\tO\u000e0xfJK\u001fpC";
        objectArray[136] = "ehE1R+}lU~m7m~^,:`3-\u0003@TdmuF&\u0017a|oC";
        objectArray[137] = "P\u001dR8?;H\u0019Bw\u0000'X\u000bI%Wp\u0007V\u0012I9v\u0000^V;0tS\u0017V";
        objectArray[138] = "1$&l?86/81Q\b\b\u0013\u0005\t\u0017\u000bO74+i(10?54";
        objectArray[139] = "'\u0017\u001b{`h'OY(\u0004u'Z\u0006qhGu\u0018Y)\u0004,2Z\u001ap=n-X\u000f\u0016";
        objectArray[140] = "Ce]\u0002c\u0010\t9S\u0003\u000f\b\u001e',Xu\u0013\r`\u0015\u001bq\u0002M[\u0015\u0002e\tO!P\\n\ns";
        objectArray[141] = "d\u0006q(*Aj\u0003$l\u001a\u001dn\u00193\u0016|\u0007d\u001870`\b\t\u001dt. Go\u001356#y2\u0012t,y\u000bl\u0019{*\u001aBeA04h\u001cnN6W!\u00156\u0005(%\u007f\u001e9\u0003KlvFr\u001d92}It~r0p\u00035\u00047n{\u0000\t";
        objectArray[142] = "\u0012ct\u0014^\u000b]t#\u0011n\u01fdccv\u0016\u001e\n\u0019~t\u0010\u0010a";
        objectArray[143] = "t]7\u0006\u0001U0T&\u00151\u0224OVg\u0002V\u0013\"X6\u0000M";
        objectArray[144] = "H\u0006\u0004=DY\f\\X8_4\u0014[@7XX&\u000b\u0006h\u000f\u000bq\u000f\f,\u0006N\u000f[\f&VVq\u000f[=E\b\u000bJ\u00056F4";
        objectArray[145] = "_\u0019\u001eba}\u001d\u0006\u001cw\u0007!\u000e\u001d\u0002yk\u0013\\PX\"\u0007<\u0004X^n|uS\u0002\u001f\u001e~.\u0013[\u001cu<9Y\nb";
        objectArray[146] = "b}\u0014\u0001Cyhi_P(sguIU\u007f#?'\u00169Lx? F]Fltq";
        objectArray[147] = "fgCVD*\"nREt\u0230]b\u001eX\u001d+8=\u001c\u000f\f";
        objectArray[148] = "O#E<lKO|\u0018p8%\u0013s^.1I!'\u001euj%Mr\u001d55W\u0013y\u00123V";
        objectArray[149] = "\u001bn\u00015T\u0004Xk\u0010/QbG>\u001c3O\u000euiQi\u0017b\u001b4\n)\u0014\u0018^j\u0001*(";
        objectArray[150] = "\t#\u007f\u0012Y\tK<}\u0007?UX'c\tSg\nj8P?\rO;}U\u0006NK*=n";
        objectArray[151] = "_tAC\u0014L\u0015(OBx@\u000260\u0019\u0002O\u0011q\tZ\u0006^QJ";
        objectArray[152] = "\u0003\t:\u000eN\u007fG\u0000+\u001d~\u01508\fg\u0000\u0017~]SeW\u0006";
        objectArray[153] = "6\u000b.7!+iYx9\u0018\u02e9TP|-ix>\u000f.{g";
        objectArray[154] = "\\?u\u001c;8\u00186d\u000f\u000b\u01d5g\"~\u000e1>\f`iD`";
        objectArray[155] = ",Lt \u0016mlX<9fp\u007fAe \nB,\u0005>vf.~\u0002~$\u0014pu\rxG";
        objectArray[156] = "cEv!^}zA.~\"\u015d\u0019F*h\u001b&e\u0003c~G8\u0019Cke^# \u0001tgKE$\u0005sg\u0019|g\u0001b'\"";
        objectArray[157] = "\u000bUH<aw\u0000\fW>\u0019w\r]V)N#W\u000f\b~\u0019|]O\u000f\"ph\u0016A\u0002";
        objectArray[158] = "\u0010voF\u0013nHy*\u0005*?LnHWP?LnYXV1]c\u0014WF*[`lU\u0014=\u0011\u0012";
        objectArray[159] = ".6WUAkj?FFq\u02ae\u00153\n[\u0018jpl\b\f\t";
        objectArray[160] = "<8\u0013\b\u0003Rfg\n\n\\1ji\u0017z\u0000Jy~\fG5Kbk\u0011[\u0016J\u0005}\u0001FWOn?\u0016\f\u00061";
        objectArray[161] = "Dr\f\b\u0015G\\v\u001cG*[Ld\u0017\u0015}\f\u00123Oy@UIo\u0011\u0018\u0016LRx";
        objectArray[162] = "\u00154 -*xK4!~ CBm3w'\u0014\u001d4o\"Kz\u0015}gp7?\\k;n";
        objectArray[163] = "SITVf\u0016\u0017@EEV\u03cah\u0010OT(UQSKEhnUWUJmW\u0016SD\nVW\u000fGO\b,\u0012QLL4";
        objectArray[164] = "t\u0000\t\u001e\u001dfyW\u0010_qa/L2\b\u0015}$0Q\u001b\u0011~r\t\u0012\u001f\u0000>I";
        objectArray[165] = "/\u001d\u001f#(88A\u0002*Yf5J\u00012%`3'\u001d$b>7\u0016\n1?cI";
        objectArray[166] = "vbV\u0007\u0014\f {M\u0010v\bq~R\u0006\u001a: ?\nXKm'n\r\u001a\u0015\u001fye\u0002\u001cv";
        objectArray[167] = "\u0011\fuc\u001a:U\u0005dp*\u02d8*Tl}V$\u0013\u0016s\u007fCB\u0014\u0019efZ:T\r-\u007f*0N\r*x\u0017-\u001aY\u0014";
        objectArray[168] = "*\f<>-\u000e!U#<U\u000e,\u0004\"+\u0002ZvV|~U\u0005|\u0016{ <\u00117\u0018v";
        objectArray[169] = "\u000e}6}66\u0016y&2\t*\u0006k-`^}X;t\f0-\u0019o*~i;\u0004~6";
        objectArray[170] = ".\u0017\u0003%3=z\t\f0\f\u051f\u001eWQjw'l\tZeqD";
        objectArray[171] = "2]\u0017\u000bn\nfC\u0018\u001eQ\u03b9\u0002\u001bS\u001b/H;XW\nos";
        objectArray[172] = "i\u0003C\u0004L\u0012 Y\u001f\u0019>\tvXY*\u0004^-\f!\u000fZ\u0007/D\u001c\u0012\u000eS\u0011";
        objectArray[173] = "\u001b!]]\t^\u0006#[Sb^\r'FV\u001eI\u001a\u0006F@\u0006H`#YD\u000f\u001e\u0018s\u001cI\u001a$\u001b*\u001cQ\u001c\u0015[7[DbX\u0002$\u001aQ^\u001f_wE-[C\n2\u001bW\u001e\u001d\u00011'";
        objectArray[174] = "C\u0013vW \u000fJ\u0017$HB\u038c-\u001bsR$\rM\u0012w\u0000;";
        objectArray[175] = "p\u001e\u0000\r\u001d:4\u0017\u0011\u001e-\u0256K\u001a\u0002\u001eK!{\u0007[\u0013O";
        objectArray[176] = "Bi\u0015HJ\u0011\u0019(\u0018ZHu\u01a7Q\u000eC\u0015I\u000b*G\u0014O\b{m\u000eXP\u0013B/\u0011ZEu@=I_O\u0007\u001e6FY,";
        objectArray[177] = "p\u0014z\u0003y\u0002&\ra\u0014\u001b\r{\u0019z\tL\\&E.ew\u000f`\u001ed\u001f{\u0007kM";
        objectArray[178] = "CX\\Q\u007f\u0013B\t\u001a\u0000\u001c\u0005J\u001c)\u0011`\u0010F\n\u001d\u0011q/@\f\u0001\u0003}\u0007]\u001b`Qd\u0016[\u0006Y\u0013{\u0014N`\u0005\\cW@\t\u0011\u0017mZ'\u0004\u0005T$\u0001C\u000e\u0011\u001fujAZ\u0004\u0015mUV\u0006\u0019\u001c\u001c";
        objectArray[179] = "\u0010\n3~\t|T\u0003\"m9\u03d9+\u000fnpP}NPl'A";
        objectArray[180] = "p\u001ci\u0010W\u000f&\u0005r\u00075\u0000{\u0011i\u001abU+@1v\f^\"\u0016v\u001bH\u0004~\u0013m";
        objectArray[181] = "M$C\t\u0007T\u001b=X\u001eePJ8G\b\tb\u0019|\u001bPe\t_8[\t\\K@:No";
        objectArray[182] = "S.*@\u0000k\u00111(Uf7\u0002*6[\n\u0005Pgo\rfo\u00156(\u0007_,\u0011'h<";
        objectArray[183] = "EiXB\u001dD\u0006lIX\u0018\"\u00199ED\u0006N+n\b\u001c_\"A.YZZ\u001b\u0002*H\u001aa\u001f\u00064G\u001fX\\\u0002%\u0007$\\X\u001c*\u0002\u001d\u001f\\\rj9\u001dP\u0018\u0013,TG]Y\u0010*9\u001d\bKCi^@\bPGm9\u001d\u0006H\u0006hCXXC\u0005T";
        objectArray[184] = ",\u000f\u001dM\u0017B/\\\u0010\u000fz\u0012]J\u0019\u000b\u0006@l\n\u0004L\u0013>&S@L\u0004\u000ffN\u0007Yz";
        objectArray[185] = "\u0005s`-\u001eYAzq>.\u01ed>v=#GX[)?tV";
        objectArray[186] = "%kW,6\u000e5l\u001bo]\u0014,\u0014O/\"\u0000xfW+2O";
        Object[] objectArray2 = objectArray;
        objectArray[187] = "RIS+\u0010b\u0016@B8 \u0413iL\u000e%Ic\f\u0013\frX";
    }

    private static Class calcClass_466(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoTool.calcInt_616(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoTool.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1398(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1399(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1400(long l, long l2) {
        int n = AutoTool.calcInt_616(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTool.calcClass_466(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTool.calcClass_466(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTool.calcField_1398(clazz3, string2, clazz2)) != null) {
                    AutoTool.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTool.calcField_1399(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTool.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTool.calcClass_466(1306988166813181L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1398(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1399(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1400(long l, long l2) {
        int n = AutoTool.calcInt_616(l, l2);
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
                clazz3 = AutoTool.calcClass_466(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTool.calcClass_466(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTool.calcMethod_1398(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTool.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTool.calcClass_466(1306988166813181L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTool.calcMethod_1399(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTool.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTool.calcClass_466(1306988166813181L, 0L);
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

    private static MethodHandle calcMethodHandle_466(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'n' || c == 'p' || c == '\u00c6' || c == '\u00e0') {
                field = AutoTool.calcField_1400(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoTool.calcMethod_1400(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_612(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoTool.calcMethodHandle_466(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_684(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTool.class, "calcObject_611", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTool.class, "calcInt_615", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTool.class, "calcObject_612", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

