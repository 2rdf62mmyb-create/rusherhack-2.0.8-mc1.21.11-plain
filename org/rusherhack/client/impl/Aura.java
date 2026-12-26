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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ArmorStandUtil;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.LivingEntityUtil2;
import org.rusherhack.client.impl.Mode214;
import org.rusherhack.client.impl.Mode31;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.VANILLASEQUENTIALMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Aura
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private Entity Entity;
    private final BooleanSetting booleanSetting_3;
    private final EnumSetting<VANILLASEQUENTIALMode> enumSetting;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final Timer timer;
    private final NumberSetting<Integer> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final EnumSetting<Mode214> enumSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    public static Aura aura;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final NullSetting nullSetting;
    private final EnumSetting<Mode31> enumSetting_2;
    private final NumberSetting<Float> numberSetting_3;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public Aura() {
        block3: {
            Setting[] settingArray;
            Aura aura;
            block2: {
                long l = longValue ^ 0x1D51356444ECL;
                long cfr_ignored_0 = 0x11931EDF95EED029L ^ l;
                long cfr_ignored_1 = 0x20BFA7D900E16FEEL ^ l;
                super("Aura", "Automatically attack entities nearby", ModuleCategory.COMBAT);
                Aura aura2 = this;
                long cfr_ignored_2 = 0x6CC62BBF0B2D640FL ^ l;
                this.numberSetting_2 = new NumberSetting<Float>("Reach", Float.valueOf(3.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
                Aura aura3 = this;
                long cfr_ignored_3 = 0x127BAA9F8B9B735AL ^ l;
                aura2.booleanSetting_3 = new BooleanSetting("HitDelay", 5 >> 2);
                Aura aura4 = this;
                long cfr_ignored_4 = 0x5415DE97A7718BF5L ^ l;
                this.enumSetting_2 = new EnumSetting<Mode31>("Mode", Mode31.MULTIPLIER);
                Aura aura5 = this;
                long cfr_ignored_5 = 0x3F5291850BF82BB8L ^ l;
                this.numberSetting_1 = new NumberSetting<Float>("Multiplier", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1).setVisibility(() -> {
                    long l = longValue ^ 0x6E8D2288B213L;
                    return ((Mode31)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode31.MULTIPLIER);
                });
                Aura aura6 = this;
                long cfr_ignored_6 = 0x636B0EBB21BA2BA5L ^ l;
                long cfr_ignored_7 = 0x7AEF5C73221B182CL ^ l;
                this.numberSetting = new NumberSetting<Integer>("Ticks", 3 >> 1, 3 ^ 3, 20).setVisibility(() -> {
                    long l = longValue ^ 0x2722DB598A1DL;
                    return ((Mode31)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode31.TICK);
                });
                Aura aura7 = this;
                Aura aura8 = this;
                Aura aura9 = this;
                long cfr_ignored_8 = 0x30D8A8033A14BCE4L ^ l;
                long cfr_ignored_9 = 0x424C0E97D631FF3AL ^ l;
                aura9.booleanSetting_6 = new BooleanSetting("TPS Sync", "Sync attack speed with server tps", 5 >> 3);
                Aura aura10 = this;
                long cfr_ignored_10 = 0x4DC2B705ED1C4A44L ^ l;
                long cfr_ignored_11 = 0x3AD53631A9B7982AL ^ l;
                aura8.booleanSetting_4 = new BooleanSetting("AutoBlock", "Automatically block with your shield", (3 & 5) != 0);
                Aura aura11 = this;
                long cfr_ignored_12 = 0x88F35C4B14B426AL ^ l;
                long cfr_ignored_13 = 0xD225010A4624313L ^ l;
                aura10.booleanSetting = new BooleanSetting("KeepSprint", "Prevents the game from cancelling your sprint", (4 ^ 5) != 0);
                Aura aura12 = this;
                long cfr_ignored_14 = 0x313A2C114E564C52L ^ l;
                long cfr_ignored_15 = 0x3BDFDC29554FB5AAL ^ l;
                aura8.booleanSetting_1 = new BooleanSetting("WeaponCheck", "Only attack while holding a weapon", (2 & 5) != 0);
                Aura aura13 = this;
                long cfr_ignored_16 = 0x26F8479F4258D847L ^ l;
                aura8.booleanSetting_2 = new BooleanSetting("Rotate", (4 ^ 5) != 0);
                Aura aura14 = this;
                long cfr_ignored_17 = 0x1DFF75AC2E9F4EA9L ^ l;
                aura8.numberSetting_3 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
                Aura aura15 = this;
                long cfr_ignored_18 = 0x79A21CBEE7669407L ^ l;
                long cfr_ignored_19 = 0x5C828E6B28EB9840L ^ l;
                aura8.enumSetting = new EnumSetting<VANILLASEQUENTIALMode>("Timing", "Timing method used for attacking", VANILLASEQUENTIALMode.VANILLA);
                Aura aura16 = this;
                long cfr_ignored_20 = 0x3B66A27CD68F5F6FL ^ l;
                aura8.booleanSetting_7 = new BooleanSetting("ArmorStands", 3 >> 2);
                Aura aura17 = this;
                aura8.nullSetting = new ArmorStandUtil(this).calcNullSetting_1((4 ^ 5) != 0, 3 >> 2).calcNullSetting_9((2 ^ 3) != 0);
                Aura aura18 = this;
                long cfr_ignored_21 = 0x3F6B53C6C0822DCBL ^ l;
                aura8.enumSetting_1 = new EnumSetting<Mode214>("Priority", Mode214.ANGLE);
                Aura aura19 = this;
                long cfr_ignored_22 = 0x26FC5EFCDBEE6A14L ^ l;
                aura8.booleanSetting_5 = new BooleanSetting("PauseWhileEating", (4 ^ 5) != 0);
                Aura aura20 = this;
                long cfr_ignored_23 = 0x7C86FB8F3E6763B8L ^ l;
                aura8.booleanSetting_8 = new BooleanSetting("DisableOnDeath", 3 >> 1);
                Aura aura21 = this;
                long cfr_ignored_24 = 0x362A67220A02C4BDL ^ l;
                aura8.booleanSetting_9 = new BooleanSetting("PauseBaritone", (3 ^ 3) != 0);
                Aura aura22 = this;
                aura7.timer = new Timer();
                Object var5_2 = null;
                Aura aura23 = aura7;
                aura23.Entity = var5_2;
                Aura.aura = aura7;
                long cfr_ignored_25 = 0x4E3728F6D980CEFCL ^ l;
                Aura aura24 = this;
                JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(aura24, "target", aura24::getclass_1297);
                int[] nArray = AutoTotem.getIntArray_18();
                Setting[] settingArray2 = new Setting[4];
                settingArray2[2 & 5] = this.enumSetting_2;
                settingArray2[4 ^ 5] = this.numberSetting_1;
                settingArray2[2] = this.numberSetting;
                settingArray2[3] = this.booleanSetting_6;
                this.booleanSetting_3.addSubSettings(settingArray2);
                Setting[] settingArray3 = new Setting[2];
                settingArray3[5 >> 3] = this.numberSetting_3;
                settingArray3[3 & 5] = this.enumSetting;
                this.booleanSetting_2.addSubSettings(settingArray3);
                Setting[] settingArray4 = new Setting[2];
                settingArray4[3 >> 2] = this.booleanSetting_7;
                settingArray4[5 >> 2] = this.enumSetting_1;
                this.nullSetting.addSubSettings(settingArray4);
                int[] nArray2 = nArray;
                aura = this;
                long cfr_ignored_26 = 0x2D82894B63EF1B75L ^ l;
                Setting[] settingArray5 = new Setting[9];
                settingArray5[5 >> 3] = this.numberSetting_2;
                settingArray5[2 ^ 3] = this.booleanSetting_3;
                settingArray5[2] = this.booleanSetting_4;
                settingArray5[3] = this.booleanSetting;
                settingArray5[4] = this.booleanSetting_1;
                settingArray5[5] = this.booleanSetting_2;
                long cfr_ignored_27 = 0x246FFFD0BF039C45L ^ l;
                settingArray5[6] = this.nullSetting;
                long cfr_ignored_28 = 0x15621E756F303BC5L ^ l;
                settingArray5[7] = this.booleanSetting_5;
                settingArray = settingArray5;
                long cfr_ignored_29 = 0x19B5A602D98A9AFEL ^ l;
                settingArray5[8] = this.booleanSetting_8;
                if (nArray2 != null) break block2;
                aura.registerSettings(settingArray);
                if (!JsonConfigurationUtil.CONST_4222) break block3;
                aura = this;
                Setting[] settingArray6 = new Setting[3 >> 1];
                settingArray = settingArray6;
                settingArray6[2 & 5] = this.booleanSetting_9;
            }
            aura.registerSettings(settingArray);
        }
    }

    public Entity getclass_1297() {
        block3: {
            Aura aura;
            block2: {
                long l = longValue ^ 0x5A5899C82C85L;
                int[] nArray = AutoTotem.getIntArray_18();
                aura = this;
                if (nArray != null) break block2;
                if (!aura.isToggled()) break block3;
                aura = this;
            }
            Aura aura2 = aura;
            return aura2.Entity;
        }
        return null;
    }

    @Subscribe(stage=Stage.POST, priority=-100)
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block13: {
            Minecraft class_3102;
            block16: {
                boolean bl;
                block15: {
                    int[] nArray;
                    block14: {
                        block12: {
                            block9: {
                                Object t;
                                block11: {
                                    block10: {
                                        long l = longValue ^ 0x64E1A396442BL;
                                        nArray = AutoTotem.getIntArray_18();
                                        Aura aura = object2;
                                        Object object2 = object;
                                        Object object3 = object = aura;
                                        if (nArray == null) {
                                            Object object4 = object3;
                                            if (((Aura)object4).Entity == null) {
                                                return;
                                            }
                                            object3 = object;
                                        }
                                        bl = super.isEnabled_1157();
                                        if (nArray != null) break block9;
                                        if (!bl) break block10;
                                        t = ((Aura)object).enumSetting.getValue();
                                        if (nArray != null) break block11;
                                        if (t == VANILLASEQUENTIALMode.SEQUENTIAL) {
                                            Object object5 = object;
                                            Entity class_12972 = ((Aura)object5).Entity;
                                            Object object6 = object5;
                                            ((Aura)object6).setclass_1297(class_12972);
                                        }
                                    }
                                    t = ((Aura)object).booleanSetting_4.getValue();
                                }
                                bl = (Boolean)t;
                            }
                            if (nArray != null) break block12;
                            if (!bl) break block13;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer class_7462 = MonsterRoomFeature.player;
                            Item class_17922 = net.minecraft.world.item.Items.SHIELD;
                            ItemStack class_17992 = ((LivingEntity)class_7462).method_6079();
                            bl = class_17992.method_31574(class_17922);
                        }
                        if (nArray != null) break block14;
                        if (!bl) break block13;
                        Minecraft SaveAllCommand = Globals.Minecraft;
                        LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                        bl = ChatTypeDecoration.method_6115();
                    }
                    if (nArray != null) break block15;
                    if (bl) break block13;
                    class_3102 = Globals.Minecraft;
                    if (nArray != null) break block16;
                    Minecraft class_3105 = class_3102;
                    LocalPlayer class_7464 = class_3105.player;
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    LocalPlayer class_7465 = SaveOffCommand.player;
                    ItemStack class_17993 = ((LivingEntity)class_7465).method_6079();
                    ItemCooldowns class_17962 = ((Player)class_7464).method_7357();
                    bl = class_17962.method_7904(class_17993);
                }
                if (bl) break block13;
                class_3102 = Globals.Minecraft;
            }
            Minecraft SaveOnCommand = Globals.Minecraft;
            InteractionHand class_12682 = InteractionHand.OFF_HAND;
            LocalPlayer class_7466 = SaveOnCommand.player;
            MultiPlayerGameMode class_6362 = class_3102.gameMode;
            class_6362.method_2919((Player)class_7466, class_12682);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-1)
    private void setEventUpdate(EventUpdate var1_2) {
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
    public String getMetadata() {
        block3: {
            Entity class_12972;
            block2: {
                long l = longValue ^ 0x7AC3C41EF96BL;
                int[] nArray = AutoTotem.getIntArray_18();
                Aura aura = this;
                class_12972 = aura.Entity;
                if (nArray != null) break block2;
                if (class_12972 == null) break block3;
                Aura aura2 = this;
                class_12972 = aura2.Entity;
            }
            Entity class_12973 = class_12972;
            return class_12973.method_5477().getString();
        }
        return "";
    }

    private boolean isEnabled_1157() {
        long l = longValue ^ 0x5FC76194BE9DL;
        int[] nArray = AutoTotem.getIntArray_18();
        Aura aura = this;
        int n = LivingEntityUtil2.livingEntityUtil2.isEnabled_1767();
        if (nArray == null) {
            if (n != 0) {
                return 5 >> 3;
            }
            n = ((Boolean)aura.booleanSetting_3.getValue()).booleanValue();
        }
        if (nArray == null) {
            if (n == 0) {
                return 3 >> 1;
            }
            Minecraft class_3102 = Globals.Minecraft;
            n = ((IMixinLivingEntity)class_3102.player).getAttackStrengthTicker();
        }
        int n2 = n;
        float f = (Boolean)aura.booleanSetting_6.getValue() != false ? LinkedListUtil.CONST_2329.getTPS() / 20.0f : 1.0f;
        boolean bl = ((Mode31)((Object)aura.enumSetting_2.getValue())).equals((Object)Mode31.TICK);
        if (nArray == null) {
            if (bl) {
                float f3 = (float)n2 - (float)((Integer)aura.numberSetting.getValue()).intValue() * f;
                f3 = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                if (nArray == null) {
                    if (f3 >= 0) {
                        return (4 ^ 5) != 0;
                    }
                    f3 = 0.0f;
                }
                return (boolean)f3;
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer class_7462 = MonsterRoomFeature.player;
            float f4 = Math.max(0.0f, (float)n2 / ((Player)class_7462).method_7279()) * f - ((Float)aura.numberSetting_1.getValue()).floatValue();
            bl = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
        }
        if (nArray == null) {
            if (bl >= false) {
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Entity getclass_1297_2() {
        block38: {
            var1_1 = Aura.longValue ^ 4752660779717L;
            var4_2 = this;
            var10_3 /* !! */  = null;
            var3_4 = AutoTotem.getIntArray_18();
            var11_5 = 999.0f;
            var8_6 = 999.0f;
            var7_7 = 999.0f;
            var6_8 = 5 >> 3;
            var9_9 = WorldUtils.getEntities().iterator();
            block5: while (true) {
                v0 = var9_9;
                while (v0.hasNext()) {
                    block42: {
                        block41: {
                            block39: {
                                block40: {
                                    v1 = var9_9.next();
                                    if (var3_4 != null) break block38;
                                    if (v1 == null) continue block5;
                                    var15_16 = this;
                                    var14_15 = var4_2.nullSetting;
                                    v2 = var14_15.calcBool_43((Entity)var15_16);
                                    if (var3_4 == null) {
                                        if (v2 == 0) {
                                            v0 = var9_9;
                                            continue;
                                        }
                                        v2 = 0;
                                    }
                                    var5_10 = v2;
                                    v3 = this instanceof Player;
                                    if (var3_4 != null) break block39;
                                    if (v3 == 0) break block40;
                                    var12_11 = (Player)this;
                                    v3 = (int)var4_2.nullSetting.isEnabled_1194();
                                    if (var3_4 != null) break block39;
                                    if (v3 != 0) {
                                        var18_17 = var12_11;
                                        var5_10 = (int)RusherHackAPI.getRelationManager().isEnemy(var18_17.method_5477().getString());
                                    }
                                }
                                v3 = var5_10;
                            }
                            if (var3_4 != null) break block41;
                            if (v3 != 0) break block42;
                            v3 = var6_8;
                        }
                        if (v3 != 0) {
                            v0 = var9_9;
                            continue;
                        }
                    }
                    var21_18 = this;
                    var12_12 = BlockHitResultUtil.calcFloat_24((Entity)var21_18);
                    cfr_temp_0 = var12_12 - ((Float)var4_2.numberSetting_2.getValue()).floatValue();
                    v4 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    if (var3_4 == null) {
                        if (v4 > 0) {
                            v0 = var9_9;
                            continue;
                        }
                        v4 = ((Mode214)var4_2.enumSetting_1.getValue()).ordinal();
                    }
                    switch (v4) {
                        case 0: {
                            var24_19 = this;
                            var13_14 = Vec3Util.calcFloat_2(((Entity)var24_19).method_5829().method_1005(), (boolean)(3 ^ 3));
                            v5 = var13_14 == var11_5 ? 0 : (var13_14 < var11_5 ? -1 : 1);
                            if (var3_4 == null) {
                                if (v5 >= 0) {
                                    v5 = var5_10;
                                    if (var3_4 == null) {
                                        if (v5 == false) continue block5;
                                        v5 = var6_8;
                                    }
                                    if (var3_4 == null) {
                                        if (v5 != false) continue block5;
                                    }
                                } else {
                                    var11_5 = var13_14;
                                    v5 = var5_10;
                                }
                            }
                            var6_8 = (int)v5;
                            var10_3 /* !! */  = this;
                            if (var3_4 == null) continue block5;
                        }
                        case 1: {
                            v6 = var12_12 == var7_7 ? 0 : (var12_12 < var7_7 ? -1 : 1);
                            if (var3_4 == null) {
                                if (v6 >= 0) {
                                    v6 = var5_10;
                                    if (var3_4 == null) {
                                        if (v6 == false) continue block5;
                                        v6 = var6_8;
                                    }
                                    if (var3_4 == null) {
                                        if (v6 != false) continue block5;
                                    }
                                } else {
                                    var7_7 = var12_12;
                                    v6 = var5_10;
                                }
                            }
                            var6_8 = (int)v6;
                            var10_3 /* !! */  = this;
                            continue block5;
                        }
                        case 2: {
                            v7 = this;
                            if (var3_4 != null) ** GOTO lbl100
                            if (v7 instanceof LivingEntity) {
                                v7 = this;
lbl100:
                                // 2 sources

                                var27_20 = var12_13 = (LivingEntity)v7;
                                var30_21 = var12_13;
                                v8 = var27_20.method_6032() + var30_21.method_6067();
                            } else {
                                v8 = 1.0f;
                            }
                            var13_14 = v8;
                            v9 = var13_14 == var8_6 ? 0 : (var13_14 < var8_6 ? -1 : 1);
                            if (var3_4 == null) {
                                if (v9 >= 0) {
                                    v9 = var5_10;
                                    if (var3_4 == null) {
                                        if (v9 == false) continue block5;
                                        v9 = var6_8;
                                    }
                                    if (var3_4 == null) {
                                        if (v9 != false) continue block5;
                                    }
                                } else {
                                    var8_6 = var13_14;
                                    v9 = var5_10;
                                }
                            }
                            var6_8 = (int)v9;
                            var10_3 /* !! */  = this;
                        }
                    }
                    if (var3_4 != null) break block5;
                    continue block5;
                }
                break;
            }
            v1 = var10_3 /* !! */ ;
        }
        return v1;
    }

    /*
     * Unable to fully structure code
     */
    private void setclass_1297(Entity var1_2) {
        var2_3 = Aura.longValue ^ 82920377161989L;
        var4_4 = AutoTotem.getIntArray_18();
        var5_5 = this;
        v0 = (Boolean)var5_5.booleanSetting_2.getValue();
        if (var4_4 == null) {
            if (v0) {
                var7_6 = var1_2;
                var6_7 = RusherHackAPI.getRotationManager();
                v0 = var6_7.isLookingAt(var7_6);
                if (var4_4 == null) {
                    if (!v0) {
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var10_8 = Globals.Minecraft;
                var13_9 = var10_8.player;
                v0 = ((Entity)var13_9).method_5624();
            }
        }
        var0_1 = v0;
        var16_10 = Globals.Minecraft;
        var21_11 = var1_2;
        var20_12 = var16_10.player;
        var19_13 = Globals.Minecraft.gameMode;
        var19_13.method_2918((Player)var20_12, var21_11);
        var24_14 = Globals.Minecraft;
        var28_15 = InteractionHand.MAIN_HAND;
        var27_16 = var24_14.player;
        var27_16.method_6104(var28_15);
        v1 = var5_5;
        if (var4_4 == null) {
            if (((Boolean)v1.booleanSetting.getValue()).booleanValue() && !LivingEntityUtil2.livingEntityUtil2.isEnabled_1769()) {
                var31_17 = Globals.Minecraft;
                var35_18 = var0_1;
                var34_19 = var31_17.player;
                ((LivingEntity)var34_19).method_5728(var35_18);
            }
            v1 = var5_5;
        }
        v1.timer.reset();
    }

    @Subscribe
    private void setEventBaritoneControl(EventBaritoneControl object) {
        block2: {
            Object object2;
            block1: {
                long l = longValue ^ 0x513DEBFAC158L;
                int[] nArray = AutoTotem.getIntArray_18();
                Aura aura = object3;
                Object object3 = object;
                Object object4 = object = aura;
                if (nArray != null) break block1;
                if (!((Boolean)((Aura)object4).booleanSetting_9.getValue()).booleanValue()) break block2;
                object4 = object2 = object;
            }
            if (((Aura)object2).Entity != null) {
                ((EventCancellable)object3).setCancelled(5 >> 2);
            }
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x5D7FD1D41F59L;
        Object var4_2 = null;
        Aura aura = this;
        aura.Entity = var4_2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Aura.longValue = VectorUtil.calcUtil3_2(7530361826671847743L, -374230944855534008L, MethodHandles.lookup().lookupClass()).calcLong_10(52209336775890L);
                        Aura.listOfObject = new Object[176];
                        Aura.listOfString_2 = new String[176];
                        Aura.doVoid_586();
                        Aura.map = new HashMap<K, V>(13);
                        var11 = Aura.longValue ^ 107449103043705L;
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
                        var20_3 = new String[25];
                        var18_4 = 0;
                        var17_5 = "{\u00a6\u00d0I\u00b4#\u0084C\u00aa\u00cb\u00ec{\u000f\u0013l\u00e0\u00ac\u0002\u0010\u0011\u0018\u0086\u00d5/>\u00c3E\u00db?\u00b1<\u00f8?:\u00ba\u00e0\u0099\u00e7\u00f6i@\u00c4W\u00ca\u00d0{n\u00ca\u007f>K\u00c8\u00f2!\u00a4\u001a\u0004\u0084Wd\u0090\u0082\u00f8\u00b8xI\u00c6t\u00cb\u0004\u00f2\u00b5\u00d0\u00bbbIHs\u00c0A\u00f1\u00cb\u008fF7\u0084\u0089\u00a4\u0002\u00cc**u\u0088KZ,\u0093\tyR\"\u00d8\u0011\u0014 \u007f\u0002V\u00bbS\u00e7\u00ec\u0011\u00bb\u00bc\u00f9)Z\u00d7~\u00fb\u009b\u008fj\u009c(\u00c9\u00f4\u00f1\u00ff\f\u0082\u00b5Z\u0082\u00bc\u0098\u0010\u008c9> d\u00f4\u00fe9\"\u00eb\u00d0*\u009f9\u0093\u0086HI]\u00fa\u00b0\u0095\u008f\u00a3\u0095^q\u008a*{\u001dJ\u0019B\u00d2\u00ee\u00b1\u00db\u009c50\u00ba\u00bd\u00a4\u008e7=\u009e\u009e\u00d2\u00ae\u00b8r2D\u001e\u0017Ib&\u00f57\u0083\u00e6\u00a0\u00bf\u00c4w \u001d\u0017\u00fd\u00c48\u00a0D/\u00ec\u00b7\u0003O\u0091\u00e5h\u00ac\u00a6\u0018\u0091\u00f2@\u009e\u00b80\u00b1\r\u00ca\u009a\u00ed\u00e0\u0099\u008f\u00de\u00e0\u00ed\u00aenx\u008e\u0004\u00c7\u00a1\u0000\u0019\u00c8\u0084\u00e7\u0099\u0097\u00de9\u0081\u00e0\u008f\u00cf\u001d\u00da|\u008a\u001f\t\u0012\u008eD\u00f4\u00c5\u0006r\u00bdv\u00a4A\u00cd\u00b5t\u0006_\u0013W\u00bb.\u00b1\u0003\u0013\u0082\u0010aa\u00c1\u0083\u00c7\u000f:\u008e\u009c\u009e\u0094\u00de\u0094p\u0016\u00e0 \u00b4,\u0087\u00f2\u00c9\u00c6'\u00b00B\u00d0\u0090\u0099\u00c8\u00b0\u0004\t\u00e4h\u00f6hNb\u00b2\u0086\u00ec\u0091\u00df\u00ce\b\u00a4\u001a@\u00c5\u00fd\u000b\u0005j\u00e1\u0014\u009b\u00c6\u00f5\u009f\u009c\u00f5\b&\u00db\u00e3>Um*\u0082\u00c7\u001dl\u0080\u00f6\u00f4u)\u00f6\u008c\u00bf\u009c@Z\u009d\u00c7A\u00c7\u0004\u00b3\u00c9\u0000\u00a5\"E\u0014M\u00b4j2\u00d6\u00d7\u0096\u00bf\u009fu\u0011\u00e1\u0091l\u0088\u0083 \u00ab\u0000\u001b\u008c)\u00cb\u00f8,\u00bb\u0081~\u00cfjWa\u00fe\u00bd\u00b3\u000flR\u00b9J:C\u00a0\u00c4x\u00c9t\u0000}\u0018\u0004\t\u00bb\u000f@q\u000b\u0085GU|\u00c0\r\u008eP!\u00e3\u0082=\u00a8\u00d1\u008cI\u007f H\u00a8j\u008fQ\u00e9\u00fd\u0013{\u00aa8\u00fd\u00f4C\u00f9\u00b3}\u00c9\u00e40\u00d6\u00d61\"\u00dc\u00135\u0082]\u00abL9\u0010\u0012\u0091_\u00c0\u0015\u0086\u00be5Y\b\u0083\u0084\u00ad\u008e\u00ad\u0081 \u0016[\u00c0pa\u00fb\u00ef\u00ff\u0091\u008f\u00dd\u0000|!m^\u00b8\u00c4\u00df'\u0087\u00f4\u0088\u0086\bx\u0001\u008c\u0088\u001a5|\u0010\u00c0W\u0090\u00f9z\u0007\u0001zk?\u00eb\u0086\u00cd\u00b1{\u00a1H\u00d8\u00c7\u00b4-v\f\u009aT\u00c9\u001c\n\u00d4\u008df\u00ef\u0011-]\u00f5\u00de\u00ee/\u00e5\u0082\u009c\u00ec\u00bb292\u00b6[\u00c3\n(+\u0086\u00bd\u00c9\u00be\u00fc(\u001c\u00d9(\u0086\u001d5g%l\u00b5\n\u00b4\u00d8\u00ac\u0091P\u0088\u00d4\u00ad\u0019\u00cf\u00c4KL=\u00daB\u00e3\u00d1\u0006\u0010,0y\u0086-\u00e5\u0011a,\u0002YqSp\u00cf\u00bf\u0010\u00e3\u0004L\u00f9\u00d7\u0080\u0016\u00e4\u00c3\u00a6\u0088\u009e;Z\u009d\u0084\u0010\t\u0097K\u00bbA\u008d[\u00e9\u00ad\u0096\u00dak\u008f\u009548H\u000f\u0019\u00e78\u0083\u000b\u00c8\u00f0S\u0006\u00f4{M\u009b#S\u00c0\u00d8m\u00e0\u0001\u0091\u00f2\u00fa\u008ct\nS\u00ab<\u00a3\u00fc\u00dd\u00d1\u00d3cU\u0086\u00c5\u00ed\u00e44\u00a0\u0087\u00ea\u00b3\u00cf\u007f?\u0005\u008fJW\u00d3\u0003\u0092\u00ea\u00c9r\u00b9\fQGKf\u000e\u00f0\u00c5\u00f8\u0014\u00ed\f \u0010$;\u00c6\u00f9I\u009a\u008e\u00e2\u00c9\u009c\u0095\u00aa\u00e7Z_\u009b\u00e8%\u00ff30[-_u\u00ea\u00dd6\u00be*\u00e5\u0010\u0002,%\u00c7\u008c\u00c7M\u0017\u00f5A\u00f0\u0006\u0017)\u0086\u00ff m\u00e1\rC\u00fa^4tH\u00834\u0015\u00be\u00cc%\u00c6i\u001ev.\u00c8\u001a\u009a\u00ad\u00e6\u00c0\u00aa`T9\u00d6^";
                        var19_6 = "{\u00a6\u00d0I\u00b4#\u0084C\u00aa\u00cb\u00ec{\u000f\u0013l\u00e0\u00ac\u0002\u0010\u0011\u0018\u0086\u00d5/>\u00c3E\u00db?\u00b1<\u00f8?:\u00ba\u00e0\u0099\u00e7\u00f6i@\u00c4W\u00ca\u00d0{n\u00ca\u007f>K\u00c8\u00f2!\u00a4\u001a\u0004\u0084Wd\u0090\u0082\u00f8\u00b8xI\u00c6t\u00cb\u0004\u00f2\u00b5\u00d0\u00bbbIHs\u00c0A\u00f1\u00cb\u008fF7\u0084\u0089\u00a4\u0002\u00cc**u\u0088KZ,\u0093\tyR\"\u00d8\u0011\u0014 \u007f\u0002V\u00bbS\u00e7\u00ec\u0011\u00bb\u00bc\u00f9)Z\u00d7~\u00fb\u009b\u008fj\u009c(\u00c9\u00f4\u00f1\u00ff\f\u0082\u00b5Z\u0082\u00bc\u0098\u0010\u008c9> d\u00f4\u00fe9\"\u00eb\u00d0*\u009f9\u0093\u0086HI]\u00fa\u00b0\u0095\u008f\u00a3\u0095^q\u008a*{\u001dJ\u0019B\u00d2\u00ee\u00b1\u00db\u009c50\u00ba\u00bd\u00a4\u008e7=\u009e\u009e\u00d2\u00ae\u00b8r2D\u001e\u0017Ib&\u00f57\u0083\u00e6\u00a0\u00bf\u00c4w \u001d\u0017\u00fd\u00c48\u00a0D/\u00ec\u00b7\u0003O\u0091\u00e5h\u00ac\u00a6\u0018\u0091\u00f2@\u009e\u00b80\u00b1\r\u00ca\u009a\u00ed\u00e0\u0099\u008f\u00de\u00e0\u00ed\u00aenx\u008e\u0004\u00c7\u00a1\u0000\u0019\u00c8\u0084\u00e7\u0099\u0097\u00de9\u0081\u00e0\u008f\u00cf\u001d\u00da|\u008a\u001f\t\u0012\u008eD\u00f4\u00c5\u0006r\u00bdv\u00a4A\u00cd\u00b5t\u0006_\u0013W\u00bb.\u00b1\u0003\u0013\u0082\u0010aa\u00c1\u0083\u00c7\u000f:\u008e\u009c\u009e\u0094\u00de\u0094p\u0016\u00e0 \u00b4,\u0087\u00f2\u00c9\u00c6'\u00b00B\u00d0\u0090\u0099\u00c8\u00b0\u0004\t\u00e4h\u00f6hNb\u00b2\u0086\u00ec\u0091\u00df\u00ce\b\u00a4\u001a@\u00c5\u00fd\u000b\u0005j\u00e1\u0014\u009b\u00c6\u00f5\u009f\u009c\u00f5\b&\u00db\u00e3>Um*\u0082\u00c7\u001dl\u0080\u00f6\u00f4u)\u00f6\u008c\u00bf\u009c@Z\u009d\u00c7A\u00c7\u0004\u00b3\u00c9\u0000\u00a5\"E\u0014M\u00b4j2\u00d6\u00d7\u0096\u00bf\u009fu\u0011\u00e1\u0091l\u0088\u0083 \u00ab\u0000\u001b\u008c)\u00cb\u00f8,\u00bb\u0081~\u00cfjWa\u00fe\u00bd\u00b3\u000flR\u00b9J:C\u00a0\u00c4x\u00c9t\u0000}\u0018\u0004\t\u00bb\u000f@q\u000b\u0085GU|\u00c0\r\u008eP!\u00e3\u0082=\u00a8\u00d1\u008cI\u007f H\u00a8j\u008fQ\u00e9\u00fd\u0013{\u00aa8\u00fd\u00f4C\u00f9\u00b3}\u00c9\u00e40\u00d6\u00d61\"\u00dc\u00135\u0082]\u00abL9\u0010\u0012\u0091_\u00c0\u0015\u0086\u00be5Y\b\u0083\u0084\u00ad\u008e\u00ad\u0081 \u0016[\u00c0pa\u00fb\u00ef\u00ff\u0091\u008f\u00dd\u0000|!m^\u00b8\u00c4\u00df'\u0087\u00f4\u0088\u0086\bx\u0001\u008c\u0088\u001a5|\u0010\u00c0W\u0090\u00f9z\u0007\u0001zk?\u00eb\u0086\u00cd\u00b1{\u00a1H\u00d8\u00c7\u00b4-v\f\u009aT\u00c9\u001c\n\u00d4\u008df\u00ef\u0011-]\u00f5\u00de\u00ee/\u00e5\u0082\u009c\u00ec\u00bb292\u00b6[\u00c3\n(+\u0086\u00bd\u00c9\u00be\u00fc(\u001c\u00d9(\u0086\u001d5g%l\u00b5\n\u00b4\u00d8\u00ac\u0091P\u0088\u00d4\u00ad\u0019\u00cf\u00c4KL=\u00daB\u00e3\u00d1\u0006\u0010,0y\u0086-\u00e5\u0011a,\u0002YqSp\u00cf\u00bf\u0010\u00e3\u0004L\u00f9\u00d7\u0080\u0016\u00e4\u00c3\u00a6\u0088\u009e;Z\u009d\u0084\u0010\t\u0097K\u00bbA\u008d[\u00e9\u00ad\u0096\u00dak\u008f\u009548H\u000f\u0019\u00e78\u0083\u000b\u00c8\u00f0S\u0006\u00f4{M\u009b#S\u00c0\u00d8m\u00e0\u0001\u0091\u00f2\u00fa\u008ct\nS\u00ab<\u00a3\u00fc\u00dd\u00d1\u00d3cU\u0086\u00c5\u00ed\u00e44\u00a0\u0087\u00ea\u00b3\u00cf\u007f?\u0005\u008fJW\u00d3\u0003\u0092\u00ea\u00c9r\u00b9\fQGKf\u000e\u00f0\u00c5\u00f8\u0014\u00ed\f \u0010$;\u00c6\u00f9I\u009a\u008e\u00e2\u00c9\u009c\u0095\u00aa\u00e7Z_\u009b\u00e8%\u00ff30[-_u\u00ea\u00dd6\u00be*\u00e5\u0010\u0002,%\u00c7\u008c\u00c7M\u0017\u00f5A\u00f0\u0006\u0017)\u0086\u00ff m\u00e1\rC\u00fa^4tH\u00834\u0015\u00be\u00cc%\u00c6i\u001ev.\u00c8\u001a\u009a\u00ad\u00e6\u00c0\u00aa`T9\u00d6^".length();
                        var16_7 = 40;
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
                            var20_3[var18_4++] = Aura.calcString_479(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0010u\u009bk*\u0084\\\u00c1\u00e5@\u00c9O\u0081\u0094e\u00cb\u008c\u0085\u00b6S\u001b\u00d7\u00de\u00e0\u00ee\u0096\u00db\u00b0\u00b7\u0010^=\u0018C\u00ee\u00e9\u0091\u0095\u00a6\u00ee\u00da<\u0004d*b\u00f2\nY\u0005o\u0082\u00e4\u008c\u00dc\u00f8\u00d9";
                            var19_6 = "\u0010u\u009bk*\u0084\\\u00c1\u00e5@\u00c9O\u0081\u0094e\u00cb\u008c\u0085\u00b6S\u001b\u00d7\u00de\u00e0\u00ee\u0096\u00db\u00b0\u00b7\u0010^=\u0018C\u00ee\u00e9\u0091\u0095\u00a6\u00ee\u00da<\u0004d*b\u00f2\nY\u0005o\u0082\u00e4\u008c\u00dc\u00f8\u00d9".length();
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
                            var20_3[var18_4++] = Aura.calcString_479(var21_9).intern();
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
                Aura.listOfString = var20_3;
                Aura.listOfString_1 = new String[25];
                Aura.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00b0P\u00ed\u00b1_\u001c\u00a3\u000b\u0012n\u00b5\r\u0016\u0090\u00b86\u0011\u00a3G\u0094\u00a4\u00ba\u00dc\u0004";
                var5_15 = "\u00b0P\u00ed\u00b1_\u001c\u00a3\u000b\u0012n\u00b5\r\u0016\u0090\u00b86\u0011\u00a3G\u0094\u00a4\u00ba\u00dc\u0004".length();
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
                    var4_14 = "{<!S\u009a\u00e8\nC\u008b?\u0096\u00a0\u00f0*\u007f\u009e";
                    var5_15 = "{<!S\u009a\u00e8\nC\u008b?\u0096\u00a0\u00f0*\u007f\u009e".length();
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
        Aura.listOfLong = var6_12;
        Aura.listOfInteger = new Integer[5];
        Aura.listOfString[12] = "$\u00a8\u00d0,NV\u009b\u00c0";
        Aura.listOfString[17] = ".\u0097\u00dd?]l \u00a6";
        Aura.listOfString[22] = "Dz)\u008c\u00c6\u00fe0\u00d3\u00bb8|X\u0093\u00f7\u008a\u00f8";
        Aura.listOfString_2[3] = "java/lang/Boolean";
        Aura.listOfString_2[9] = "java/lang/Void";
        Aura.listOfString_2[27] = "java/lang/Integer";
        Aura.listOfString_2[40] = "java/lang/Float";
        Aura.listOfString_2[42] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_270(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_479(byte[] byArray) {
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

    private static String calcString_480(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4405;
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
            Aura.listOfString_1[n2] = Aura.calcString_479(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_684(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Aura.calcString_480(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_768(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_686(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1D2F;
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
            Aura.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_687(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Aura.calcInt_686(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_769(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_688(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 49;
            case 2 -> 10;
            case 3 -> 20;
            case 4 -> 14;
            case 5 -> 62;
            case 6 -> 40;
            case 7 -> 55;
            case 8 -> 8;
            case 9 -> 63;
            case 10 -> 44;
            case 11 -> 33;
            case 12 -> 1;
            case 13 -> 16;
            case 14 -> 26;
            case 15 -> 3;
            case 16 -> 31;
            case 17 -> 54;
            case 18 -> 56;
            case 19 -> 30;
            case 20 -> 7;
            case 21 -> 18;
            case 22 -> 17;
            case 23 -> 36;
            case 24 -> 23;
            case 25 -> 21;
            case 26 -> 22;
            case 27 -> 38;
            case 28 -> 29;
            case 29 -> 34;
            case 30 -> 2;
            case 31 -> 12;
            case 32 -> 53;
            case 33 -> 42;
            case 34 -> 43;
            case 35 -> 52;
            case 36 -> 4;
            case 37 -> 57;
            case 38 -> 0;
            case 39 -> 48;
            case 40 -> 32;
            case 41 -> 24;
            case 42 -> 58;
            case 43 -> 9;
            case 44 -> 37;
            case 45 -> 61;
            case 46 -> 47;
            case 47 -> 41;
            case 48 -> 11;
            case 49 -> 50;
            case 50 -> 6;
            case 51 -> 13;
            case 52 -> 59;
            case 53 -> 28;
            case 54 -> 45;
            case 55 -> 15;
            case 56 -> 5;
            case 57 -> 60;
            case 58 -> 46;
            case 59 -> 39;
            case 60 -> 27;
            case 61 -> 35;
            case 62 -> 51;
            default -> 25;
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
        Aura.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_586() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "j%]\u000f\u000e\u001ev?_S\u0014\nf<\u0014B\u0013\u0019`yID\b\u001fl9]\u000f/\u000eq#SO\u001b";
        objectArray[1] = "\u0000ZJm\u000f^\u000bU[\"nP\u0000^_x";
        objectArray[2] = "\u0002@ZbI\u0005\tOK-%\u0006\u0007MIb\t";
        objectArray[3] = Boolean.TYPE;
        Aura.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "\u007f(\u001a9I\u000ec2\u0018eS\u001as1StW\u0012u4\t9R\u0016`6S\u01e7";
        objectArray[5] = "9l;\u007fx\u00119l,#t\u001e#',=t\u000b$V~d$";
        objectArray[6] = "8A\u0003\u0002\u000eP$[\u0001^\u0014D4XJO\u0010L2]\u0010\u0002\u0015H'_J\u0181";
        objectArray[7] = "\bX";
        objectArray[8] = "[\u0007|2e\u0018G\u001d~n\u007f\fW\u001e5\u007fx\u001fQ[~jr\u0003@[oeg\b\u001a0myy\u0019w\u0014u\u007fr\u0001X\u0014ypr";
        objectArray[9] = Void.TYPE;
        Aura.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "\u0011@\u0016UO;\u0011@\u0001\tC4\u000b\u000b\u0001\u0017C!\fzSI\u001be";
        objectArray[11] = "[o/\u001d7?Gu-A-+WvfP*8Q3;V1>]s/\u001d\u0007%[q-R+\u0019Qi<Z+-";
        objectArray[12] = "\t\u0002rA\u000e'\t\u0002e\u001d\u0002(\u0013Ie\u0003\u0002=\u001487XZx";
        objectArray[13] = "1\u0000\u0017hr*1\u0000\u00004~%+K\u0000*~0,:Rq&z";
        objectArray[14] = "\\LF\u0019\f7\\LQE\u00008F\u0007Q[\u0000-Av\u0003\u0005Wf";
        objectArray[15] = "\n\u0018Oi\u001dR\n\u0018X5\u0011]\u0010SX+\u0011H\u0017\"\fsF";
        objectArray[16] = "G,\"!?\"G,5}3-]g5c38Z\u0016e>b";
        objectArray[17] = "\u001f\fub'k\u0003\u0016w>=\u007f\u0013\u0015</9w\u0015\u0010fb<s\u0000\u0012<\u04a3";
        objectArray[18] = "f7oh?Af7x43N||x*3[{\r-ud";
        objectArray[19] = "}\u0004.N,Y}\u00049\u0012 VgO9\f C`>kVt\u0007";
        objectArray[20] = "=$Cec-=$T9o\"'oT'o7 \u001e\u0006y8}";
        objectArray[21] = ")\u0000gl\u001b )\u0000p0\u0017/3Kp.\u0017:4:\"uO{";
        objectArray[22] = "\"j.ax]>p,=bI.sg,eZ(6:*~\\$v.aOF8u\u001a*~\\$v.";
        objectArray[23] = "3%OSA\u000b3%X\u000fM\u0004)nX\u0011M\u0011.\u001f\nE\u001cP";
        objectArray[24] = "4GpRR<(]r\u000eH(8^9\u001fL >[cRA92\u001bP\u0010O+:Yd";
        objectArray[25] = "-\u001b;8rD\u0004\"'\"p\u0018\u001e67!;\t\u0019%1df\u000f\u0002#=$rD%2 >|\u0004\u0011l";
        objectArray[26] = "\u0000r\u000f)L\u000e\u000b}\u001ef+\f\u001ev\u001e-\u0010";
        objectArray[27] = Integer.TYPE;
        Aura.listOfString_2[27] = "java/lang/Integer";
        objectArray[28] = "KO\u001evw/WU\u001c*m;GVW;i3AS\rvd*M\u0013\u001f=d.QO\u001cvh5@H\u0015=+\u0017KY\f4`\u0019EI\u001c?j(]";
        objectArray[29] = "_~\u0006\u0014\u007fxCd\u0004HelSgOYadUb\u0015\u0014d`@`O\u03b2";
        objectArray[30] = "oVEoi+dYT \u00143w^]i";
        objectArray[31] = "$\u001c%(gR8\u0006't}F(\u0005leyN.\u00006(tW\"@$ctS>\u001c'(xH/\u001b.c;j$\n7jp";
        objectArray[32] = "}HU i~TqI:k\"NeY9 3Iv_|}5RpS<i~uaN&g>A?";
        objectArray[33] = "0\nbb)\u007f,\u0010`>3k<\u0013+/4x:Vv)/~6\u0016bb\u0015\u007f2\u001a`>\bo+\fl\"<";
        objectArray[34] = "\u0016+I`<F\n1K<&R\u001a2\u0000-\"Z\u001c7Z`'^\t5\u0000\u0249";
        objectArray[35] = "Y\u0001\u00138f\u0016E\u001b\u0011d|\u0002U\u0018Zux\nS\u001d\u00008\u044b";
        objectArray[36] = ";pk\u0002 3'ji^:'7i\"O>/1lx\u0002;+$n\"\u0184";
        objectArray[37] = "Sa\u0015\u000f\u0018WO{\u0017S\u0002C_x\\B\u0006KY}\u0006\u000f\u0003OL\u007f\\\u047e";
        objectArray[38] = "}s\u000eVk'ai\f\nq3qjG\u001bu;wo\u001dVx\"{/\u001a\u0001j&wlG1_;wm\r*|5{r\u001d\n`vSb\n\u001dj!}s";
        objectArray[39] = "#|uL\u000b\u0005(sd\u0003c\u0005&|w";
        objectArray[40] = Float.TYPE;
        Aura.listOfString_2[40] = "java/lang/Float";
        objectArray[41] = "\u0002u:c\u007fq\u001eo8?ee\u000els.am\bi)cdi\u001dks\u0460";
        objectArray[42] = Double.TYPE;
        Aura.listOfString_2[42] = "java/lang/Double";
        objectArray[43] = "\u001b\u000fWD\u0001*\u0005\u0007M\u000bI*\u001f\rUL@1_,NJC:\u0010\u0000rP_/\u001d\u0007DW";
        objectArray[44] = "`\u0017\\Bns|\r^\u001etgl\u000e\u0015\u000fpoj\u000bOB}vfKN\u00052Cc\u0000V\trrM\u0004H\t";
        objectArray[45] = "\u0017J\u0016x\u0010\u0007\u0017J\u0001$\u001c\b\r\u0001\u0001:\u001c\u001d\npPcK_";
        objectArray[46] = "Xz\u000f,!LXz\u0018p-CB1\u0018n-VE@J;\u007f\u0011";
        objectArray[47] = "@l%'Q\u0004\\v'{K\u0010LuljO\u0018Jp6'B\u0001F07}J\u001d\\0\u000b}F\u001czj+eP";
        objectArray[48] = "v'\u0003Ut\u0007j=\u0001\tn\u0013z>J\u0018j\u001b|;\u0010Ug\u0002p{6\u000eu\u001a|',\u001ae\u0019X\u0005-";
        objectArray[49] = "F{\u0001ha`Za\u00034{tJbH%\u007f|Lg\u0012hre@'\u0015?`aLdH\u000fAz]h\u0012/|{dh\b'tp[";
        objectArray[50] = "\u001dz\u0018E\u0014V\u0001`\u001a\u0019\u000eB\u0011cQ\b\nJ\u0017f\u000bE\u000fN\u0002dQ\u0273";
        objectArray[51] = "8:A7j\u001c$ Ckp\b4#\bzt\u00002&R7y\u0019>f@|y\u001d\":C7u\u00063=J|6=8/Au}\b5$CTw\r\"$C";
        objectArray[52] = "?UBusr#O@)if3L\u000b8mn5IQuhj K\u000b\u044e";
        objectArray[53] = "\\b[#]x@xY\u007fGlP{\u0012n@\u007fV>IyFa@>hdBhA";
        objectArray[54] = "2Mi\u000b|).WkWf=>T Fb58Qz\u000bo,4\u0011oFm9.LaW}r8QzLz%svCLv53sgSg2:z`Qg($";
        objectArray[55] = "&5(\u001f\u007f3:/*Ce'*,aRa/,);\u001fl6 i<H~2,*ax^#;1*C^2(3*";
        objectArray[56] = "ZMHW{SQBY\u0018\u0018^DD";
        objectArray[57] = "T\u0010\u0014\u0006\u0003aH\n\u0016Z\u0019uX\t]K\u001d}^\f\u0007\u0006\u0018yK\u000e]\u0217";
        objectArray[58] = "ej\u001c\\\u0001dej\u000b\u0000\rk\u007f!\u000b\u001e\r~xPYA\\4";
        objectArray[59] = "jVp}\u0013!vLr!\t5fO90\r=`Jc}\u0000$l\nb'\b8v\n@<\u00138aqc:\r'";
        objectArray[60] = "v-\u0005|\u00014h%\u001f3c(o8";
        objectArray[61] = "]\u001740\u0006\u0018A\r6l\u001c\fQ\u000e}}\u0018\u0004W\u000b'0\u0015\u001d[K g\u0007\u0019W\b}W&\b^\u0004'w\u001b\u0003\u007f\u0004=\u007f\u0013\b@";
        objectArray[62] = "T\\%8w{T\\2d{tN\u00172z{aIfc%\"";
        objectArray[63] = "c9c\u0012 nc9tN,ayrtP,t~\u0003%\b~";
        objectArray[64] = "{3#~+\u0014e;91L\u0015t 4kj\u0013";
        objectArray[65] = "0\u0014a\u001d\u0005},\u000ecA\u001fi<\r(P\u001ba:\br\u001d\u0431";
        objectArray[66] = "\u0005\u0015\bQ\\Y\u0019\u000f\n\rFM\t\fA\u001cBE\u000f\t\u001bQl";
        objectArray[67] = "Qfhvn]\\ms\u007f\u0001C\fzi}mq^71&\u0001\u0017\u000b9ujj@Yhc\u001a;AQl`k<]\u0002a\t";
        objectArray[68] = "p3d\u001d!Avq%&*Aq\u0016!L\u0018@a1=@,V\u001d(mY.Sx,,D>-#-5J~Ha<0^C";
        objectArray[69] = "->H&J\\{{A/A qoZ-_LC<\u001ev\u0002 o<\u00195W\u001et;L48";
        objectArray[70] = ">ioJ:2ml0QU\u0006\u001bL\u001dr\tM>ioJ:2ml0Q";
        objectArray[71] = "\u000b_qI6]\u0012S3\f\u0007Bh^}\u0011zK\u0014AdIy:\u000bMj\u000bvF\u0014T2\b\u0007";
        objectArray[72] = "TB\u00166\u001eWC\u0004\u000b1~OPD\t5\u0012}\u0003\u0000Vc~\u001bW\u0007\u0015\"\u0015L\u0005V\u0003R";
        objectArray[73] = "\u001aE\u0006)01\r\u0003\u001b.P)\u001eC\u0019*<\u001bL\u0004CpPv\u0014\u000f\u0013$!q\b\\\u001eM";
        objectArray[74] = "\u0007\rOo]?\u0005\u0016E'9iY\u0015FpPe`\u001bF`T\u0003\u0004\u0015\u0012wPr\u0003\tAz9";
        objectArray[75] = "?N<ReGaJ1\u0006\u0003\u0490\u0004H2\u000eyX<H.\u0006a";
        objectArray[76] = "5aqw7mq3u|E\u018c\taa)8(1drr:\u0016";
        objectArray[77] = "\u0001x:4\u0003=\u0016>'3c%\u0005~%7\u000f\u0017V;}lc)Xp%2\u001f9\u0005>'P] \u0001nx5\u001f1\u0004zE";
        objectArray[78] = "$H\u001a,\u000f\u000fzL\u0017xi\u02dd\u001fO\u0017(\u0015\ro\u0000\u0019i\u000f";
        objectArray[79] = "n+wk\u001d\u0002=j$z\u001a2\u021d\u0013's\u0011X>b oBUW";
        objectArray[80] = "\"1:C#\n5w'DC\u0012&7%@/ vt\u007f\u0017CM,{/N2J0(\"'}\u0017\"'xB?\u0006'3E";
        objectArray[81] = "\u000e >x\n\u0010\u0019f#\u007fj\b\n&!{\u0006:Zd{ jW\u0000j+u\u001bP\u001c9&\u001c";
        objectArray[82] = "5\u0006+\u001a\u007fO\"@6\u001d\u001fW1\u00004\u0019sebDoD\u001fIbC,\u0011!Re\u0016-~";
        objectArray[83] = "S\u0000K]@`\u0005G\u001e\u0000=\u020f4\u0001\u0012WW4E\u0006\u000e\u0004Z]";
        objectArray[84] = "'-\u0002aC,%6\b)'nw6\u0012~`~\u001eh\b#Myoo\u0014p@\u0010'-\u0002aC,%6\b)'";
        objectArray[85] = "_\"K9g\u001e\u0001&Fm\u0001\u0202d%F=}\u001c\u0014jH|gs";
        objectArray[86] = "`\u0014*C.2pIdAL hI<O\u001bs9\u001ch#%~{D:_5#5F";
        objectArray[87] = "`D;8\u0011?~\u0013cm|\"`D|0\u0019.`So9|?aHb;\u00188tQw]\u001a(;Jk!\u0004\u007fc\u001f\u0006";
        objectArray[88] = "b./A{a!?!\u0017\u0011~w-<\u001d|\u0002.\":\u0015,gl3?\u0001\u0011";
        objectArray[89] = "\fp\u0004v%{Z5\r\u007f.\u0007P!\u0016}0kbrR#h\u0007NrUe89Uu\u0000dW";
        objectArray[90] = "{\r\rV\u0004Y%\t\u0000\u0002b\u0295@R\u001aU\u0007Y<LM\rR";
        objectArray[91] = "~\u0002m\u001d=g`U5HP`u\u0015\u000e\u0019+zr\b4\u0019,j\u0018\u0014n\u0018.p)P1@l\u001b~\u0002m\u001d=g`U5HP";
        objectArray[92] = "8=\u0018\u0016`wf9\u0015B\u0006\u0485\u0003;\u0016J|h;;\nBd";
        objectArray[93] = "\u0012_l[&L\u000b\u0004y\u0005[\u03e1u[t\u001b`T\u0010B/\u000e>";
        objectArray[94] = "pT>\u001a?r.P3NY\u052fK\u000b)\u0019<r7\u0015~Ai";
        objectArray[95] = "\u007f(63Wv0o/6o6\u0001p;*\u0012k}o\"r\u0011\u001abc,0\u001ef}zt3o";
        objectArray[96] = "r!l\u0017W3egq\u00107+v's\u0014[\u0019$a,B75%dk\u001c\t.\"1js";
        objectArray[97] = "),K81\u001df\"\n\"^\bz!\u0011#2:*aN{^\u0013|%\u001d+$\u0006s3@D";
        objectArray[98] = "jBQec\u00184F\\1\u0005\u0470Q\u0015JcuK1\u001c\u0013!f";
        objectArray[99] = "0\u001c_4/Lc\u001e\u0004$w'fL\u0018\u0007-[h]\u0005'0'0\u001c\u0003u$_7]\u0015#p'";
        objectArray[100] = "75!\u0004\u001b\u0011wc!G\u0016*hh3@x\u00137k$Q\u0001\u0015`d#<";
        objectArray[101] = "3Duhe_e\u0003 5\u0018\fTA:hd\r$\u000e4)~bn\u0018{8q\u0013i\u0004(5\u0018";
        objectArray[102] = "\u007fGMu6B!C@!P\u0426DAC)*]|A_!2";
        objectArray[103] = "|=w\rr,jj+\u0004M$u4u\u001a13b\u0000y\u001d1?~4oa(og6j\u0004,.z&\u0014_-7tfq\u001d<2`[";
        objectArray[104] = "-q\rD\u001crdoH\u001c#c0pmA_e!mP@fe;eXKY\f,4FE@7`2K@#";
        objectArray[105] = "A\u0019,h0aAR%6ZsN\u0006'j\r-\u0015V~\u00067y\u0015W&e0'\u0017[";
        objectArray[106] = "pK\u001a$\u0002~0\u001d\u001ag\u000fE)\u0012\u0003Z\f55{B{Q/ \nEg\u0002\"I";
        objectArray[107] = "Y\u0019\u001bq\u001fO\u0007\u001d\u0016%y\u03febF\fr\u001cO\u001eX[*I";
        objectArray[108] = "F\u0001%\u0005\u001f\u0007\u0018\u0005(Qy\u026c}\u0007+Y\u0003\u0018E\u00077Q\u001b";
        objectArray[109] = "nif\u00188*k=cYkP-<b\u0004+Pi1p\u0005j5+ u\u0011W";
        objectArray[110] = "{1O\u001c\u0002\tp.N]x\u0004y.GD\u0003i9j@G\u0015\u0010?=O@xSgcDI\tT{0I ";
        objectArray[111] = "gv\fn4\u0011xaN5V\u0005tuL3\u0011\u0015\u001dj\u000fa.\u0014#q\b4/{gv\fn4\u0011xaN5V";
        objectArray[112] = "w2JQ\u0015t!u\u001f\fh\u0445\u00103\u0013[\u0002 a4\u000f\b\u000fI*nD\u0001\u00018-r\u0017\fh.+7N\u0016Uxlb\u0013k";
        objectArray[113] = "4V3\u0016^g(\u000b#Yb\u0113F\u0019r\u0015\u001d*7\u0005/\u0005R";
        objectArray[114] = "[M\rL`z\u0005I\u0000\u0018\u0006\u048e`K\u0003\u0010|eXK\u001f\u0018d";
        objectArray[115] = "Q\u0015?S}a\u0018\u000bz\u000bBpL\u0014_\\&v]\tbW\u0007vG\u0001j\\8\u001f\u0018ViC{aM\u0018n_s\u001f";
        objectArray[116] = "\ror}\u000e;\u000b1e9LGQ=n\u0002Ey\u000b,q<^~^-\u001ey\u0000xL; b\u0007-MTe<\u0001?[j~;T>4";
        objectArray[117] = "%dC=Q)%'Wbn/#aLb\u0002\u001dt,\u0016=n5.&\u0014:\u0003q3$Q\u0005";
        objectArray[118] = "A|HD\tn\u001fxE\u0010o\u01a9z\u007fSJ\u0005j\u000bxO\u0019\b\u0003";
        objectArray[119] = "6V5\u0016j\u001duG;@\u0000\u001f?f.Ao\u001a)VI\u0014gN.S8\u0013{\u001d#:";
        objectArray[120] = "|q\f\t/\u001d\"u\u0001]I\u0263Gw\u0002U3\u0002\u007fw\u001e]+";
        objectArray[121] = "X\u001cU?77\u0006\u0018XkQ\u0455c\u001bX;-5\u0013TVz7Z]E@ml?\u001fTEyQ";
        objectArray[122] = "De^]A\u0003\u001aaS\t'\u0156\u007fcP\u0001]\u001cGcL\tE";
        objectArray[123] = "`F\u001535j=\u0001\u0011(y\n6\u0012\u0006\u001e;v0\u0014\u0019\f;p4\u0019\u0015+'V8\u0014\u0019:=\n8\u0003\u0016>%6)\u001e\u0003fG";
        objectArray[124] = "v>85\u000b*eg79j>~`.3-.\u0017e/2\u0003\"+t2'[@v>85\u000b*eg79j";
        objectArray[125] = "\u001a\u0001'\u007f=$\rG:x]<\u001e\u00078|1\u000eL@e$]i\u0013\u001a4t&d\u0018\u0001=\u001b";
        objectArray[126] = "wc\u0016}s,q!WF~-fCG\"l-\u001a$\u0017(v-c\"@'q@";
        objectArray[127] = "G^_\u000bddO\u0006\u0018\rt\u001a\u0011\tX7^A~\u001f\u001aT~u@\u0004\u001d\u0001\u007f\u001a";
        objectArray[128] = "\"rdpP\u0006&#a~0\u000f)!}rgXwr \u001e[\u0018't&}[[3+";
        objectArray[129] = "usa%D\u0007u0uz{\u0001svnz\u00173$;7,{\ben~x\u0003\u0006q`h\u001d\u0012Tljla\u0002\t\"h\u000epC\u0018.psq\u0004\u0018\"\n";
        objectArray[130] = "FOb7-l]Nl0L[d0N\n\bL-\u001d6#5dD\u00067-2";
        objectArray[131] = "0hFLZi7)P\u001a\u000e\u0011h)L\t\\mn/!J\u0005s16\u001a\nSsr;!";
        objectArray[132] = "MeI\u0015\u0016\u0002\u000eiQM\u007fI\u001dhp\u001c\u0019Y\u001dp_\u0018\u00132Js\u000b\u001f\u0016CMoX\u0012\u007f\f\u0010}WH\u001aN\u0001xCu";
        objectArray[133] = "/C!\u0005)JcE,\u0000J\f&\u00179\u001a'+9\u00079\u001a+\u00168{n\u0017p\r1\u000b!\u00191\u0017^\u0000nY2\u001e`\u001bi\f3q`\u001b9\nw\u0014\"\n<\u001eJ";
        objectArray[134] = "\u0019K^*T\u0014\r\u0018^:.\u001c\u001a\u0016_3G\u001f`\u001bB9G\u0019\\\n_,\u001f{";
        objectArray[135] = "\t\nk\u001eC\nW\u000efJ%\u01602\feB_\u0015\n\fyJG";
        objectArray[136] = "\u007fp>5U@!t3a3\u0482D.y5\tPyx>`T";
        objectArray[137] = "u\\\u0003.\u0013wl\u0007\u0016pn\u018e\u0012G\u001az\u0001k}D\u0002\u007f\u0017\u0012";
        objectArray[138] = "\u000bvn\by.Urc\\\u001f\u00fe0v*In,Js~L/\u007f";
        objectArray[139] = "l|wD}1|!9F\u001f#d!aHHp5u=$v}w,gXf 9.";
        objectArray[140] = "~b\u001e\u001c\u0004\u001a f\u0013Hb\u0425E=\t\u001f\u0007\u001a9#^GR";
        objectArray[141] = "V\u0007\u000bJri\u001a\u0001\u0006O\u00113\\{\u001dNr3AP3U\u0011lV\u0005\u0006Fa#XD\u001c)+5\u0017U\u0013X,)DXz";
        objectArray[142] = "tr1CP3*v<\u00176\u056bOt?\u001fL,wt#\u0017T";
        objectArray[143] = "\u001dxJP+iC|G\u0004M\u0199&/QV=:F&\b\u0014.";
        objectArray[144] = "<#\"!@;#4`z\"?\"#vm|8\"9r\u0011Yoy<p/Bh,=\u001f";
        objectArray[145] = "d|eO\u0002Od?q\u0010=Ibyj\u0010Q{543G=@taz\u0012EN`olw\u0003]5ye\u0007LStc\nI]Ec8o\u000bL@w\u0005";
        objectArray[146] = "D>\u0001g>\u001fQ1\u0017:Q\nW)\"w+\u0004\\:yh!\u0002G$\u0005w8ZDU";
        objectArray[147] = "<\u001eg+:\u00108Ob%Z\u00197M~)\rNi\u001a&E3\r)Dz8$K4C";
        objectArray[148] = "()E^*{{h\u0016O-K\u051d\u0011\u0015F&!x`\u0012Zu,\u0011";
        objectArray[149] = "C\u0006<W3E\u0016H;K;;\u001bC\u001dCg^\u000b83UmF\u000bD,L5Ez\u00027\u0015`R\u000b\u0005+Fm;";
        objectArray[150] = "E0 kt\u001a\u0001-\".K\u0019[=\u007f?\u001cF\u0000i*S4\u0017\u0001h$>p\n\u0003-";
        objectArray[151] = "VM'\u007f?\u0003PR:mZ\u0012Rp0t7\u001evX4h=\u0015)\u00047/&\u0003BSe~0s\u0013Rmz3\u0002\u0014N>wZ";
        objectArray[152] = "N5\t\u0018R\t]l\u0006\u00143\u0002Is<\u001aW\u001eB\u000f\u0003\u000f_\nM3\u0012\u0012JR/";
        objectArray[153] = "\u000fey01KM#}jr(\u045d^&i.JO=d/*\u0010\f";
        objectArray[154] = "$\fua\u0011Qs^$wa_x\u001a*z\rm._w\"]:x\u0002p!\u0004Y\u007f\\r-a\u0000rV t\u0010\u0007n\u0005-\u001d";
        objectArray[155] = "+MiB,U%YgTIH*JmU%zz\n2\rIS,Na]3F#X<2";
        objectArray[156] = "0\n\u0018dA,'L\u0005c!44\f\u0007gM\u0006gI^=!k>@\riPl\"\u0013\u0000\u0000";
        objectArray[157] = "\u0006:\taTTX>\u000452\u0163=m\u0012gB\u0007]dK%Q";
        objectArray[158] = "U^\u0010i($I\u0003\u0000&\u0014\u050e'Y\u000b&~<V^\u0017usU";
        objectArray[159] = "5\r$XT}n\u0005oE\u0004\f\u02a2d-\u001a\u001cv}\u0018z\u001c[hhd.BTfe\u0015)^\u0007k\f\u001f*\u001a\u001cc2\u0004-O\u001d\f";
        objectArray[160] = " \u001di4S94Ni$)\u001f\u001fcM\u0006)/hLv1F;;Lf";
        objectArray[161] = "C_!\u0019`\t@G$\u000f\u0019\u001cVR/\re\u000bAs/\u001b}\n;\u0004w\u0018~\u000bB\u0002 \u0017yfXM)\u000bh\u001aGTq\b\u0019\u001f]^0Hw\bPY#v'\u0006RQs\u0013e\u0017WEN";
        objectArray[162] = "W8^_[?\t<S\u000b=\u03b1l:\u001b\u001d\u00034\u0001d\u001f\u0010W";
        objectArray[163] = "\u0015<8+\u001aqC{mvg\u0111r=a!\r%\u0003:}r\u0000L\u0015<8+\u001aqC{mvg";
        objectArray[164] = "dU9\u0001(\u001doJ8@R!^|\u001b=)\u001f~\u000b\"]\"\u0000\u007fJ";
        objectArray[165] = "\u0004 S~O\u0002XtO>NfXrI%S\nj&\r}\tf\u0004 M?E\u001aS&\n!Pf";
        objectArray[166] = "\u000bD\u0006\u0006T(\u0010E\b\u00015\u001a-$62s\u001d!4/\u007f^x\r\u0004\n\u0016Ey\u0003\u0003";
        objectArray[167] = "\u0002 !{\u0006sV~~|\u0000\u001a\u0195\u0011/vDfTa`x\u0005|;j/8\u0006u\u0005q(m\u0007\u001a";
        objectArray[168] = "`\u007f[U \bk`Z\u0014Z-FYf(\u0002,ZP`i!\nz!@\t*\u0015{`";
        objectArray[169] = "MBT\u000bs<\u0002L\u0015\u0011\u001c)\u001eO\u000e\u0010p\u001bN\u0003TF\u001cuLUU\fx)\u0018I\u0015\r\u001c";
        objectArray[170] = "35={9\u0019$s |Y\u000173\"x53dw~ YU0p>o2\u0002b!(\u001f";
        objectArray[171] = "UZvd;\u0015L\u0001c:F\u01cb2\u0003jo,\u0019C\u0004v<!";
        objectArray[172] = "tyeK5#'86Z2\u0013\u0410A6\fclqqeM0}v";
        objectArray[173] = "VR{Mo \bVv\u0019\t$mPxIg}W\u0015uKuMV\u0014=\u001d9w\u0013\u0019?\u000f\t";
        objectArray[174] = "/1 Ybt\"0:^Z+$\u000f*\r' /h.\\\".";
        Object[] objectArray2 = objectArray;
        objectArray[175] = "K\u0012\u000f^\u001bj\u0015\u0016\u0002\n}\u0106p\u0014\u0001\u0002\u0007uH\u0014\u001d\n\u001f";
    }

    private static Class calcClass_516(long l, long l2) {
        Class<?> clazz = null;
        int n = Aura.calcInt_688(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Aura.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1548(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1549(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1550(long l, long l2) {
        int n = Aura.calcInt_688(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Aura.calcClass_516(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Aura.calcClass_516(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Aura.calcField_1548(clazz3, string2, clazz2)) != null) {
                    Aura.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Aura.calcField_1549(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Aura.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Aura.calcClass_516(105609662356553L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1548(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1549(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1550(long l, long l2) {
        int n = Aura.calcInt_688(l, l2);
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
                clazz3 = Aura.calcClass_516(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Aura.calcClass_516(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Aura.calcMethod_1548(clazz, string, clazz2, n2, classArray2)) != null) {
                        Aura.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Aura.calcClass_516(105609662356553L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Aura.calcMethod_1549(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Aura.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Aura.calcClass_516(105609662356553L, 0L);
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

    private static MethodHandle calcMethodHandle_516(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == 'C' || c == 'x' || c == '\u00f3') {
                field = Aura.calcField_1550(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'C' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Aura.calcMethod_1550(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_685(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Aura.calcMethodHandle_516(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_770(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Aura.class, "calcObject_684", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Aura.class, "calcInt_687", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Aura.class, "calcObject_685", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

