/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.Mode18;
import org.rusherhack.client.impl.Mode211;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoTotem
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Integer> numberSetting;
    private final BindSetting bindSetting;
    private final Timer timer;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    public static AutoTotem autoTotem;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_1;
    private boolean boolValue_1;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final Queue<Runnable> queue;
    private final EnumSetting<Mode211> enumSetting;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
    private final BooleanSetting booleanSetting_11;
    private final BooleanSetting booleanSetting_12;
    private int intValue;
    private final BooleanSetting booleanSetting_13;
    private final EnumSetting<Mode18> enumSetting_1;
    private int intValue_1;
    private final NumberSetting<Integer> numberSetting_2;
    private final BooleanSetting booleanSetting_14;
    private final BooleanSetting booleanSetting_15;
    private final BooleanSetting booleanSetting_16;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_686;

    /*
     * Exception decompiling
     */
    private boolean isEnabled_1064() {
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

    @Subscribe
    private void setEventPlayer(EventPlayer object) {
        block3: {
            LocalPlayer class_7462;
            block4: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0xEBA9EFA45E7L;
                    int[] nArray = AutoTotem.getIntArray_18();
                    AutoTotem autoTotem = object2;
                    Object object2 = object;
                    object = autoTotem;
                    Object object3 = object2;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = class_3102.player;
                    Player class_16572 = ((EventPlayer)object3).getclass_1657();
                    bl = ((Entity)class_16572).equals((Object)ChatTypeDecoration);
                    if (nArray != null) break block2;
                    if (!bl) break block3;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    class_7462 = MonsterRoomFeature.player;
                    if (nArray != null) break block4;
                    LocalPlayer class_7464 = class_7462;
                    bl = ((Player)class_7464).method_45015();
                }
                if (!bl) break block3;
                Minecraft SaveAllCommand = Globals.Minecraft;
                class_7462 = SaveAllCommand.player;
            }
            ItemStack class_17992 = ItemStack.EMPTY;
            EquipmentSlot class_13042 = EquipmentSlot.OFFHAND;
            LocalPlayer class_7465 = class_7462;
            ((LivingEntity)class_7465).method_5673(class_13042, class_17992);
        }
    }

    public AutoTotem() {
        long l = longValue ^ 0x717B85CC06A0L;
        long cfr_ignored_0 = 0x379C95A9CD868466L ^ l;
        long cfr_ignored_1 = 0x2C4B1006CD8096D8L ^ l;
        super("AutoTotem", "Automatically places a totem in your offhand", ModuleCategory.COMBAT);
        AutoTotem autoTotem = this;
        long cfr_ignored_2 = 0x7031757EFE6711E3L ^ l;
        this.enumSetting_1 = new EnumSetting<Mode18>("Mode", Mode18.NORMAL);
        AutoTotem autoTotem2 = this;
        long cfr_ignored_3 = 0x650BDD87AA10D84EL ^ l;
        long cfr_ignored_4 = 0x2FA37CE6B64B3E06L ^ l;
        long cfr_ignored_5 = 0x243A7B470BDA8E5AL ^ l;
        autoTotem.numberSetting_2 = new NumberSetting<Integer>("Health", 8, 3 & 4, 20).setVisibility(() -> {
            long l = longValue ^ 0x11A75484D793L;
            return ((Mode18)((Object)((Object)this.enumSetting_1.getValue()))).equals((Object)Mode18.HEALTH);
        });
        AutoTotem autoTotem3 = this;
        long cfr_ignored_6 = 0x6E1FA101AE7E862BL ^ l;
        autoTotem3.enumSetting = new EnumSetting<Mode211>("AlternateItem", Mode211.CRYSTAL);
        AutoTotem autoTotem4 = this;
        long cfr_ignored_7 = 0x7D9D452A7033DBBBL ^ l;
        long cfr_ignored_8 = 0x7E9F3EDF0031B656L ^ l;
        autoTotem3.booleanSetting_2 = new BooleanSetting("AutoBlock", "Automatically blocks using your shield", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x456BF8EB9CE7L;
            if (this.enumSetting.getValue() == Mode211.SHIELD) {
                return (3 & 5) != 0;
            }
            return false;
        });
        AutoTotem autoTotem5 = this;
        AutoTotem autoTotem6 = this;
        long cfr_ignored_9 = 0x7D6DD4A4CB08AE4EL ^ l;
        long cfr_ignored_10 = 0x5B4D4C956BC8DDD4L ^ l;
        autoTotem6.booleanSetting_11 = new BooleanSetting("OnlyInExplosionRange", "Only block your shield near an explosion", (3 & 5) != 0);
        AutoTotem autoTotem7 = this;
        long cfr_ignored_11 = 0x6B31EF67B207A9C4L ^ l;
        autoTotem5.booleanSetting_16 = new BooleanSetting("AlternateWhen", 5 >> 3);
        AutoTotem autoTotem8 = this;
        long cfr_ignored_12 = 0x31B6AE665D6C82C7L ^ l;
        autoTotem7.booleanSetting_15 = new BooleanSetting("RequiresAutoCrystal", (2 & 5) != 0);
        AutoTotem autoTotem9 = this;
        long cfr_ignored_13 = 0x45FC2F3C891A2AEEL ^ l;
        autoTotem5.booleanSetting_4 = new BooleanSetting("SwordUse", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x283B75BDBEECL;
            Mode211 mode211 = (Mode211)((Object)((Object)this.enumSetting.getValue()));
            Item class_17922 = mode211.item;
            DataComponentType class_93312 = DataComponents.FOOD;
            ItemStack class_17992 = class_17922.method_7854();
            return ((DataComponentHolder)class_17992).method_57826(class_93312);
        });
        AutoTotem autoTotem10 = this;
        long cfr_ignored_14 = 0x68668394135337CCL ^ l;
        autoTotem10.bindSetting = new BindSetting("KeyHeld", NullKey.INSTANCE);
        AutoTotem autoTotem11 = this;
        long cfr_ignored_15 = 0x3B9A408E3C5FA659L ^ l;
        autoTotem10.booleanSetting_8 = new BooleanSetting("Toggle", 3 >> 1).onChange(object -> {
            long l = longValue ^ 0x262BD9EC48E0L;
            AutoTotem autoTotem = object2;
            Object object2 = object;
            object = autoTotem;
            ((AutoTotem)object).boolValue = 5 >> 3;
        });
        AutoTotem autoTotem12 = this;
        AutoTotem autoTotem13 = this;
        long cfr_ignored_16 = 0x513C511A50585CDL ^ l;
        autoTotem13.booleanSetting_5 = new BooleanSetting("TotemWhen", (3 & 5) != 0);
        AutoTotem autoTotem14 = this;
        long cfr_ignored_17 = 0x21B70CCAC25E969AL ^ l;
        long cfr_ignored_18 = 0x3F913F52D788229FL ^ l;
        long cfr_ignored_19 = 0x3F913F52D788229FL ^ l;
        autoTotem12.numberSetting = new NumberSetting<Integer>("FallDistance", 20, 3 & 4, 20);
        AutoTotem autoTotem15 = this;
        long cfr_ignored_20 = 0x2E585E470C5B1D4CL ^ l;
        autoTotem14.booleanSetting_6 = new BooleanSetting("NonFullArmor", (2 ^ 3) != 0);
        AutoTotem autoTotem16 = this;
        long cfr_ignored_21 = 0x5749DA80418DF672L ^ l;
        autoTotem12.booleanSetting = new BooleanSetting("LethalCrystal", (2 & 5) != 0);
        AutoTotem autoTotem17 = this;
        long cfr_ignored_22 = 0x1EB95A66933C64E9L ^ l;
        autoTotem12.booleanSetting_1 = new BooleanSetting("HotbarPriority", (3 & 4) != 0);
        AutoTotem autoTotem18 = this;
        long cfr_ignored_23 = 0x25607FE828387BDBL ^ l;
        long cfr_ignored_24 = 0x3F913F52D788229FL ^ l;
        autoTotem12.numberSetting_1 = new NumberSetting<Integer>("Delay", 3 & 4, 2 & 5, 20);
        AutoTotem autoTotem19 = this;
        long cfr_ignored_25 = 0x4C4277D993527E58L ^ l;
        autoTotem12.booleanSetting_7 = new BooleanSetting("StopMotion", 3 >> 2);
        AutoTotem autoTotem20 = this;
        long cfr_ignored_26 = 0x634C3EA2DAF40AA5L ^ l;
        autoTotem12.booleanSetting_14 = new BooleanSetting("StopEating", 3 >> 1);
        AutoTotem autoTotem21 = this;
        long cfr_ignored_27 = 0x6C01FD168C28D1B0L ^ l;
        autoTotem12.booleanSetting_3 = new BooleanSetting("WhileEating", (3 & 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0x439BEB16E6CAL;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_14.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        AutoTotem autoTotem22 = this;
        long cfr_ignored_28 = 0x48A76F6672E4F11BL ^ l;
        this.booleanSetting_12 = new BooleanSetting("AbsorptionCheck", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x60C32187E030L;
            return ((Mode18)((Object)((Object)this.enumSetting_1.getValue()))).equals((Object)Mode18.HEALTH);
        });
        AutoTotem autoTotem23 = this;
        long cfr_ignored_29 = 0x7391B9AB54F6EB3EL ^ l;
        autoTotem23.booleanSetting_10 = new BooleanSetting("Inventory", (3 & 5) != 0);
        AutoTotem autoTotem24 = this;
        long cfr_ignored_30 = 0x449B8064C36C757CL ^ l;
        this.booleanSetting_13 = new BooleanSetting("Containers", (2 ^ 3) != 0);
        AutoTotem autoTotem25 = this;
        long cfr_ignored_31 = 0x1605607DBE664F72L ^ l;
        autoTotem24.booleanSetting_9 = new BooleanSetting("Soft", 3 >> 2);
        AutoTotem autoTotem26 = this;
        this.queue = new ConcurrentLinkedQueue<Runnable>();
        AutoTotem autoTotem27 = this;
        this.timer = new Timer();
        AutoTotem.autoTotem = this;
        long cfr_ignored_32 = 0x43001764EB62A9C4L ^ l;
        AutoTotem autoTotem28 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(autoTotem28, "isActive", autoTotem28::isEnabled_1070);
        Setting setting = this.booleanSetting_12.setHidden((3 & 5) != 0);
        AutoTotem autoTotem29 = this;
        this.booleanSetting_10.setHidden(5 >> 2);
        autoTotem29.booleanSetting_13.setHidden((3 & 5) != 0);
        this.booleanSetting_9.setHidden((4 ^ 5) != 0);
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.booleanSetting_11;
        autoTotem29.booleanSetting_2.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.booleanSetting_15;
        settingArray2[2 ^ 3] = this.booleanSetting_4;
        settingArray2[2] = this.bindSetting;
        this.booleanSetting_16.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4 ^ 5];
        settingArray3[3 & 4] = this.booleanSetting_8;
        this.bindSetting.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[3];
        settingArray4[3 ^ 3] = this.numberSetting;
        settingArray4[4 ^ 5] = this.booleanSetting_6;
        settingArray4[2] = this.booleanSetting;
        this.booleanSetting_5.addSubSettings(settingArray4);
        long cfr_ignored_33 = 0x1AE9DA9CE6F120A9L ^ l;
        Setting[] settingArray5 = new Setting[15];
        settingArray5[3 & 4] = this.enumSetting_1;
        settingArray5[4 ^ 5] = this.numberSetting_2;
        settingArray5[2] = this.booleanSetting_12;
        settingArray5[3] = this.enumSetting;
        settingArray5[4] = this.booleanSetting_2;
        settingArray5[5] = this.booleanSetting_16;
        long cfr_ignored_34 = 0x6412B4BDD04780F5L ^ l;
        settingArray5[6] = this.booleanSetting_5;
        long cfr_ignored_35 = 0x30D663796D7CC610L ^ l;
        settingArray5[7] = this.booleanSetting_1;
        long cfr_ignored_36 = 0x7C2D05617B440389L ^ l;
        settingArray5[8] = this.booleanSetting_10;
        long cfr_ignored_37 = 0x548CA42A282AF376L ^ l;
        settingArray5[9] = this.booleanSetting_13;
        long cfr_ignored_38 = 0x1929E9F831DCF08DL ^ l;
        settingArray5[10] = this.numberSetting_1;
        long cfr_ignored_39 = 0x41D268F2230F6336L ^ l;
        settingArray5[11] = this.booleanSetting_9;
        long cfr_ignored_40 = 0x17EC203CAB420B7FL ^ l;
        settingArray5[12] = this.booleanSetting_7;
        long cfr_ignored_41 = 0x2E07878B2A534C0EL ^ l;
        settingArray5[13] = this.booleanSetting_14;
        long cfr_ignored_42 = 0x4C38555BED694978L ^ l;
        settingArray5[14] = this.booleanSetting_3;
        this.registerSettings(settingArray5);
    }

    private static /* synthetic */ void lambda$onUpdate$6(int n) {
        int n2;
        long l = longValue ^ 0x5F1CDE2D082EL;
        n = n2 = n;
        int[] nArray = AutoTotem.getIntArray_18();
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        int n3 = ((Player)class_7462).method_45015();
        if (nArray == null) {
            if (n3 != 0) {
                n -= 9;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                n += ContainerUtils.getMenuSize(((Player)ChatTypeDecoration).containerMenu);
            }
            n3 = n;
        }
        long cfr_ignored_0 = 0x72C70446A55AFCF2L ^ l;
        InventoryUtils.swapSlots(n3, 40);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(priority=50)
    private void setEventUpdate(EventUpdate var1_2) {
        block49: {
            block51: {
                block50: {
                    block48: {
                        block31: {
                            block41: {
                                block32: {
                                    block33: {
                                        block46: {
                                            block43: {
                                                block47: {
                                                    block44: {
                                                        block45: {
                                                            block42: {
                                                                block39: {
                                                                    block40: {
                                                                        block37: {
                                                                            block38: {
                                                                                block36: {
                                                                                    block34: {
                                                                                        block35: {
                                                                                            var2_3 = AutoTotem.longValue ^ 99127720121095L;
                                                                                            var4_4 = AutoTotem.getIntArray_18();
                                                                                            v0 = this;
                                                                                            this = var1_2;
                                                                                            var1_2 = v0;
                                                                                            var8_5 = 3 & 5;
                                                                                            var7_6 = 2 & 5;
                                                                                            var6_7 = net.minecraft.world.item.Items.TOTEM_OF_UNDYING;
                                                                                            var1_2.intValue_1 = InventoryUtils.getItemCount(var6_7, var7_6, var8_5);
                                                                                            v1 = var1_2.intValue;
                                                                                            if (var4_4 == null) {
                                                                                                if (v1 > 0) {
                                                                                                    v2 = var1_2;
                                                                                                    v2.queue.clear();
                                                                                                    v2.timer.reset();
                                                                                                    v2.intValue -= 4 ^ 5;
                                                                                                    return;
                                                                                                }
                                                                                                v1 = (int)var1_2.isEnabled_1070();
                                                                                            }
                                                                                            if (var4_4 != null) break block32;
                                                                                            if (v1 != 0) break block33;
                                                                                            v3 = (Boolean)var1_2.booleanSetting_9.getValue();
                                                                                            if (var4_4 != null) break block34;
                                                                                            if (!v3) break block35;
                                                                                            var11_8 = Globals.Minecraft;
                                                                                            var14_9 = var11_8.player;
                                                                                            var17_10 = ((LivingEntity)var14_9).method_6079();
                                                                                            v3 = var17_10.method_7960();
                                                                                            if (var4_4 != null) break block34;
                                                                                            if (!v3) break block36;
                                                                                        }
                                                                                        var20_11 = Globals.Minecraft;
                                                                                        var23_12 = var20_11.player;
                                                                                        v3 = ((Player)var23_12).method_68878();
                                                                                    }
                                                                                    if (var4_4 != null) break block37;
                                                                                    if (!v3) break block38;
                                                                                }
                                                                                return;
                                                                            }
                                                                            v3 = Globals.Minecraft.screen instanceof ContainerScreen;
                                                                        }
                                                                        if (var4_4 == null) {
                                                                            if (v3) {
                                                                                v3 = (Boolean)var1_2.booleanSetting_10.getValue();
                                                                                if (var4_4 == null) {
                                                                                    if (!v3) {
                                                                                        return;
                                                                                    } else {
                                                                                        ** GOTO lbl-1000
                                                                                    }
                                                                                }
                                                                            } else lbl-1000:
                                                                            // 3 sources

                                                                            {
                                                                                v3 = (Boolean)var1_2.booleanSetting_13.getValue();
                                                                            }
                                                                        }
                                                                        if (var4_4 != null) break block39;
                                                                        if (v3) break block40;
                                                                        v3 = Globals.Minecraft.screen instanceof InventoryScreen;
                                                                        if (var4_4 != null) break block39;
                                                                        if (!v3) {
                                                                            v3 = Globals.Minecraft.screen instanceof AbstractContainerScreen;
                                                                            if (var4_4 == null) {
                                                                                if (v3) {
                                                                                    return;
                                                                                } else {
                                                                                    ** GOTO lbl67
                                                                                }
                                                                            } else {
                                                                                ** GOTO lbl66
                                                                            }
                                                                        }
                                                                        break block40;
lbl66:
                                                                        // 2 sources

                                                                        break block39;
                                                                    }
                                                                    v4 = var1_2;
                                                                    if (var4_4 != null) ** GOTO lbl74
                                                                    v3 = super.isEnabled_1064();
                                                                }
                                                                if (v3) {
                                                                    v4 = var1_2.enumSetting.getValue();
lbl74:
                                                                    // 2 sources

                                                                    var55_13 = (Mode211)v4;
                                                                    v5 = var55_13.item;
                                                                } else {
                                                                    v5 = net.minecraft.world.item.Items.TOTEM_OF_UNDYING;
                                                                }
                                                                this = v5;
                                                                var26_14 = Globals.Minecraft;
                                                                var29_15 = var26_14.player;
                                                                var33_16 = this;
                                                                var32_17 = ((LivingEntity)var29_15).method_6079();
                                                                v6 = var32_17.method_31574((Item)var33_16);
                                                                if (var4_4 == null) {
                                                                    if (v6 != 0) {
                                                                        return;
                                                                    }
                                                                    var38_18 = 3 ^ 3;
                                                                    var37_19 = (Boolean)var1_2.booleanSetting_1.getValue();
                                                                    var36_20 = this;
                                                                    v6 = InventoryUtils.findItem((Item)var36_20, var37_19, var38_18);
                                                                }
                                                                v7 = v6;
                                                                var5_21 = v6;
                                                                v8 = -1;
                                                                if (var4_4 != null) break block41;
                                                                if (v7 == v8) break block33;
                                                                v9 = AutoEat.autoEat.isEnabled_1231();
                                                                if (var4_4 != null) break block42;
                                                                if (!v9) break block43;
                                                                v9 = (Boolean)var1_2.booleanSetting_14.getValue();
                                                            }
                                                            if (var4_4 != null) break block44;
                                                            if (!v9) break block45;
                                                            AutoEat.autoEat.boolValue = 3 ^ 3;
                                                            Globals.Minecraft.options.keyUse.method_23481(5 >> 3);
                                                            v10 = var1_2;
                                                            break block46;
                                                        }
                                                        v11 = var1_2;
                                                        if (var4_4 != null) break block47;
                                                        v9 = (Boolean)v11.booleanSetting_3.getValue();
                                                    }
                                                    if (v9) break block43;
                                                    v11 = var1_2;
                                                }
                                                1270749880655181807L ^ var2_3;
                                                v11.intValue = 10;
                                                return;
                                            }
                                            v10 = var1_2;
                                        }
                                        v10.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$6(int ), ()V)((int)var5_21));
                                    }
                                    v1 = (int)var1_2.isEnabled_1070();
                                }
                                v8 = v1;
                                v7 = v1;
                            }
                            var0_1 = v8;
                            while (v7 != 0) {
                                v12 = var1_2;
                                v13 = (int)v12.timer.ticksPassed((Integer)v12.numberSetting_1.getValue());
                                if (var4_4 == null && var4_4 == null) {
                                    if (v13 == 0 || (var5_22 = var1_2.queue.poll()) == null) break;
                                    v7 = var0_1;
                                    var5_22.run();
                                    var1_2.timer.reset();
                                    continue;
                                }
                                break block31;
                            }
                            v13 = var0_1;
                        }
                        if (var4_4 != null) break block48;
                        if (v13 == 0) break block49;
                        v13 = (int)var1_2.isEnabled_1070();
                    }
                    if (var4_4 != null) break block50;
                    if (v13 != 0) break block49;
                    v13 = Globals.Minecraft.screen instanceof AbstractContainerScreen;
                }
                if (var4_4 == null) {
                    if (v13 == 0) {
                        var41_23 = Globals.Minecraft;
                        var44_24 = var41_23.player;
                        var47_25 = Globals.Minecraft;
                        var50_26 = var47_25.player;
                        var54_27 = new ServerboundContainerClosePacket(((Player)var50_26).containerMenu.containerId);
                        var53_28 = var44_24.connection;
                        ((ClientCommonPacketListenerImpl)var53_28).method_52787((Packet)var54_27);
                    }
                    v13 = (int)Globals.Minecraft.options.keyUse.method_1434();
                }
                if (var4_4 != null) break block51;
                if (v13 != 0) break block49;
                v13 = (int)var1_2.boolValue_1;
            }
            if (v13 != 0) {
                Globals.Minecraft.options.keyUse.method_23481((boolean)(2 ^ 3));
            }
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x7D9C24E14B6DL;
        return String.valueOf(this.intValue_1);
    }

    /*
     * WARNING - void declaration
     */
    @Subscribe
    private void setEventKeyboard(EventKeyboard eventKeyboard) {
        block6: {
            Object t;
            void var1_3;
            AutoTotem autoTotem;
            int[] nArray;
            block7: {
                void var0_2;
                int n;
                block5: {
                    Object t2;
                    long l = longValue ^ 0x2A59F24D2222L;
                    nArray = AutoTotem.getIntArray_18();
                    autoTotem = this;
                    n = var1_3.getAction();
                    if (nArray != null) break block5;
                    if (n != (4 ^ 5)) break block6;
                    t = t2 = autoTotem.bindSetting.getValue();
                    if (nArray != null) break block7;
                    n = t instanceof KeyboardKey;
                }
                if (n == 0) break block6;
                t = var0_2;
            }
            KeyboardKey keyboardKey = (KeyboardKey)t;
            if (var1_3.getKey() == keyboardKey.getKeyCode()) {
                int n = autoTotem.boolValue;
                if (nArray == null) {
                    n = n == 0 ? 5 >> 2 : 0;
                }
                autoTotem.boolValue = n;
            }
        }
    }

    @Subscribe(priority=-1337)
    private void setEventMove(EventMove object) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x73CDDBAE37FBL;
                int[] nArray = AutoTotem.getIntArray_18();
                AutoTotem autoTotem = object2;
                Object object2 = object;
                object = autoTotem;
                bl = (Boolean)((AutoTotem)object).booleanSetting_7.getValue();
                if (nArray != null) break block1;
                if (!bl) break block2;
                bl = ((AutoTotem)object).queue.isEmpty();
            }
            if (!bl) {
                Object object3 = object2;
                ((EventMove)object3).setMotion(0.0, Math.min(((EventMove)object3).getY(), 0.0), 0.0);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventMouseKey(EventMouse$Key var1_1) {
        var2_2 = AutoTotem.longValue ^ 107005236139643L;
        var4_3 = AutoTotem.getIntArray_18();
        var6_4 = this /* !! */ ;
        v0 = var1_1.getAction();
        if (var4_3 != null) ** GOTO lbl11
        switch (v0) {
            case 1: {
                v1 /* !! */  = this /* !! */  = var6_4.bindSetting.getValue();
                if (var4_3 != null) ** GOTO lbl13
                v0 = v1 /* !! */  instanceof MouseKey;
lbl11:
                // 2 sources

                if (v0 == 0) break;
                v1 /* !! */  = this /* !! */ ;
lbl13:
                // 2 sources

                var5_5 = (MouseKey)v1 /* !! */ ;
                if (var1_1.getButton() != var5_5.getKeyCode()) break;
                v2 = var6_4.boolValue;
                if (var4_3 == null) {
                    v2 = v2 == 0 ? 4 ^ 5 : 0;
                }
                var6_4.boolValue = v2;
                return;
            }
            case 0: {
                block4: while (true) {
                    v3 = 0;
                    do {
                        if (v3 != 0) continue block4;
                        v3 = 2 & 5;
                    } while (var4_3 != null);
                    break;
                }
                var6_4.boolValue_1 = v3;
            }
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x5A20312BAD5FL;
        this.boolValue = 3 ^ 3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isEnabled_1070() {
        long l = longValue ^ 0x2CEA04AD7A61L;
        int[] nArray = AutoTotem.getIntArray_18();
        boolean bl = this.isToggled();
        if (nArray != null) return bl;
        if (!bl) return false;
        bl = this.queue.isEmpty();
        if (nArray != null) return bl;
        if (bl) return false;
        return (4 ^ 5) != 0;
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private boolean isEnabled_1071() {
        block30: {
            block31: {
                block35: {
                    block36: {
                        block28: {
                            block29: {
                                block26: {
                                    block27: {
                                        var1_1 = AutoTotem.longValue ^ 18777810446919L;
                                        var3_2 = AutoTotem.getIntArray_18();
                                        var5_3 = this;
                                        v0 = (Boolean)var5_3.booleanSetting_2.getValue();
                                        if (var3_2 != null) break block26;
                                        if (!v0) break block27;
                                        var8_4 = Globals.Minecraft;
                                        var11_5 = var8_4.player;
                                        v0 = var11_5.method_6115();
                                        if (var3_2 != null) break block26;
                                        if (v0) break block27;
                                        var14_6 = Globals.Minecraft;
                                        var17_7 = var14_6.player;
                                        var20_8 = Globals.Minecraft;
                                        var23_9 = var20_8.player;
                                        var27_10 = ((LivingEntity)var23_9).method_6079();
                                        var26_11 = ((Player)var17_7).method_7357();
                                        v1 = var26_11.method_7904(var27_10);
                                        if (var3_2 != null) break block28;
                                        if (!v1) break block29;
                                    }
                                    v0 = false;
                                }
                                return v0;
                            }
                            v1 = (Boolean)var5_3.booleanSetting_11.getValue();
                        }
                        if (var3_2 != null) break block30;
                        if (!v1) break block31;
                        block0: for (AutoTotem this : WorldUtils.getEntities()) {
                            v2 = this instanceof EndCrystal;
                            do {
                                block34: {
                                    block32: {
                                        block33: {
                                            if (var3_2 == null) {
                                                if (v2 != 0) {
                                                    var7_14 = (EndCrystal)this;
                                                    var30_15 = Globals.Minecraft;
                                                    var34_17 = var7_14;
                                                    var33_16 = var30_15.player;
                                                    cfr_temp_0 = ((Entity)var33_16).method_5739((Entity)var34_17) - 12.0f;
                                                    v2 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                    if (var3_2 == null) {
                                                        if (v2 <= 0) {
                                                            return (boolean)(3 & 5);
                                                        } else {
                                                            ** GOTO lbl-1000
                                                        }
                                                    }
                                                } else lbl-1000:
                                                // 3 sources

                                                {
                                                    v2 = this instanceof PrimedTnt;
                                                }
                                            }
                                            if (var3_2 != null) break block32;
                                            if (v2 == 0) break block33;
                                            var6_13 = (PrimedTnt)this;
                                            var37_18 = Globals.Minecraft;
                                            var41_20 = var6_13;
                                            var40_19 = var37_18.player;
                                            cfr_temp_1 = ((Entity)var40_19).method_5739((Entity)var41_20) - 8.0f;
                                            v2 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                            if (var3_2 == null) {
                                                if (v2 <= 0) {
                                                    return 5 >> 2;
                                                } else {
                                                    ** GOTO lbl64
                                                }
                                            }
                                            break block32;
                                        }
                                        v3 = this;
                                        if (var3_2 != null) break block34;
                                        v2 = v3 instanceof Creeper;
                                    }
                                    if (v2 == 0) continue block0;
                                    v3 = this;
                                }
                                var6_13 = (Creeper)v3;
                                var44_21 = Globals.Minecraft;
                                var48_23 = var6_13;
                                var47_22 = var44_21.player;
                                v4 = ((Entity)var47_22).method_5739((Entity)var48_23);
                                var51_24 = var6_13;
                                v5 = var51_24.method_61492();
                                if (var3_2 == null) {
                                    if (v5 != 0) {
                                        6039065263569678097L ^ var1_1;
                                        v5 = 12;
                                    } else {
                                        2168527532697093505L ^ var1_1;
                                        v5 = 6;
                                    }
                                }
                                if (!(v4 <= (float)v5)) continue block0;
                                v6 = 2 ^ 3;
                            } while (var3_2 != null);
                            return v6;
                        }
                        v7 = Dimension.OVERWORLD.isLoaded();
                        if (var3_2 != null) break block35;
                        if (v7) break block36;
                        block2: for (BlockEntity v8 : WorldUtils.getBlockEntities((boolean)(3 & 4))) {
                            if (var3_2 != null) ** GOTO lbl110
                            v9 = v8 /* !! */  instanceof BedBlockEntity;
                            while (v9) {
                                v8 /* !! */  = this;
lbl110:
                                // 2 sources

                                if (!(Vec3Util.calcFloat_5((Vec3i)((BlockEntity)(var54_25 = (var7_14 = (BedBlockEntity)v8 /* !! */ ))).method_11016()) <= 10.0f)) continue block2;
                                v9 = 4 ^ 5;
                                if (var3_2 != null) continue;
                                return v9;
                            }
                        }
                    }
                    v7 = Dimension.NETHER.isLoaded();
                }
                if (var3_2 == null) {
                    if (!v7) {
                        var57_26 = Globals.Minecraft;
                        var60_27 = var57_26.player;
                        for (AutoTotem this : WorldUtils.getSphere((Vec3i)((Entity)var60_27).method_24515(), 10.0f)) {
                            var65_29 = Globals.Minecraft;
                            var69_31 = this;
                            var68_30 = var65_29.level;
                            var64_28 = net.minecraft.world.level.block.Blocks.RESPAWN_ANCHOR;
                            var63_32 = ((Level)var68_30).method_8320((BlockPos)var69_31);
                            v10 = ((BlockBehaviour.class_4971)var63_32).method_27852(var64_28);
                            while (v10) {
                                v10 = 2 ^ 3;
                                if (var3_2 != null) continue;
                                return v10;
                            }
                        }
                    }
                    v7 = false;
                }
                return v7;
            }
            v1 = true;
        }
        return v1;
    }

    @Subscribe(stage=Stage.POST, priority=-100)
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block4: {
            block2: {
                boolean bl;
                block3: {
                    long l = longValue ^ 0x5EAA7EB3A3AAL;
                    int[] nArray = AutoTotem.getIntArray_18();
                    AutoTotem autoTotem = object2;
                    Object object2 = object;
                    object = autoTotem;
                    if (((AutoTotem)object).enumSetting.getValue() != Mode211.SHIELD) break block2;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    Item class_17922 = net.minecraft.world.item.Items.SHIELD;
                    ItemStack class_17992 = ((LivingEntity)class_7462).method_6079();
                    bl = class_17992.method_31574(class_17922);
                    if (nArray != null) break block3;
                    if (!bl) break block2;
                    bl = super.isEnabled_1071();
                }
                if (bl) break block4;
            }
            return;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        InteractionHand class_12682 = InteractionHand.OFF_HAND;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
        class_6362.method_2919((Player)ChatTypeDecoration, class_12682);
    }

    public static void setIntArray_18(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_18() {
        return listOfInt;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoTotem.longValue = VectorUtil.calcUtil3_2(1284492964117170885L, -8378521448871217880L, MethodHandles.lookup().lookupClass()).calcLong_10(22680527889787L);
                        var20 = AutoTotem.longValue ^ 108752906003518L;
                        AutoTotem.listOfObject = new Object[239];
                        AutoTotem.listOfString_2 = new String[239];
                        AutoTotem.doVoid_540();
                        AutoTotem.map = new HashMap<K, V>(13);
                        AutoTotem.setIntArray_18(null);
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
                        var18_3 = new String[28];
                        var16_4 = 0;
                        var15_5 = "\u00fa\u008a\u0082W\u00f2\u00d7\u00ee\u00e5\u0005e\u00a8g\u00c1\u009d\u0081MI\u001f\u008e\u00f0\u0081\u00ae\u00f8\t\u0010\u00ba$\u00b9G\u00e3\u00fa\u00f2\u0083\u00e3 \u00da\u00fd\u00b7\u00e1\u00e0` \u00af\u00fd8r&-q\u00f7\u0088\u009dl\u00e6NW\u00a3r\u00d2&-\u00a5F\u00b68\u000fZ\u00953\f|\u000b\u00a6\u0093 {\u00cb\\\u00e8\u001c\u001d\u00ad\u00f2Y\u00c8\u0004\u00c0;\u0012\u007fl'\u008c\u0018O\u008cQ\u009f`Nxl\u00ae\u00b8\u0099\u00a4\u0011\u0010L-S\u00a4h\u00a6\u00b2\u007f\u00f0G\u00b6\u00135P\u008b\u00b3 \u000f\u009cf#m\u00e3f\u00e0`\u000f\u00dd\u00ff\u00b5\u0098\u00a6\u0090\u00ec\u00ac\u00b0\u009f\u00dc\u0019\u00a3\u00f5\u00f7\u00a9\u00eb*\u0016\u00dd}\u00e9 \u0099Xd\u00d1\u009c\u00eb\u00a4\u00fd\u000e\u00eb\u00df\u00ca\u00ca\u00c0\u00a1M\u0000.Q\u00d9mi0\u00f0\u00d8\u00999\u00fcWXQ\u0018 \u00ba\u00c4\u00c5\u0085\u00a1\u00f9J\u00fd\u008e\u00b6\u0096\u00a1\u00f5 \u00b0\u008e\u00d3/\u00cay\u0000f\u00c1\u0083pB\u00fd$v\u001cl\u00e2 \u00a5\u008fN\u00df\u00c3cGJ\u009d\u0081\u00ee\u0018c\u0006z\u00c9\u008a\u00f3\u0018:!Ja\u009d\u0007\u00fa\u0014\u001c)\u00ce\u00046Pm\u00ca>/R\u0095\u00b2R\u00fd\u008a\u009b[B\u00a1g\u0081\u0080\n|\nW\u0002\u00af4\t\u00fa\u000eO\u00b6\u0099\u00b3\u00fd\u0087v+\u00c2\u00c4#C\u00ac\u00d2/|\u0098!$\f\u00d9a\u00fat\u00dc<;\u00d7\u00c9\u00f1-!\u00fc\r5\u0018\u0095]T\u00cf\u00f1Y\u0084\u00d3't\u001e\u00a6\u00f0 Vf\u00df\u0018\"\u00eev\u00abDP\u007fDA\u0004\u00172\u00a6RX\u00fd\u00d1\f\u00d6\u00cf\u00b5\u0093p.\u0010%1~\u00ac\u00d5&\u00a0\u008ez\u0096\u00c7\u00a5\u00a5\u0016\u00d2\u00a7 a\t_\f\u00d0L\u00e2K\u00f2\u0086\u00aax3\u009d\u009b`\u00a0\u0084\u0093\u00adB\u00198\u00a2\u00b1\u00cf\u00c9\u00d7\u007f6\u0098\u00bb\u0018\u00a4\u00a4't\u0089Qa\u00dc`\u000e\u00f8w\u00acsuH\u00f9\u00a6\u00e3q\u00c1q\u008d\u00d3P\u00cb\u00ba\u00a76U\u00fe\u00fe \u00c1\u008a\u00e8\u00b6L-@\u00acS\u0088KD\u0088\n\u00c3\u00feN\u00c0Z\u00c5#=\u0095\u00ec\u0087\u007f\u00e6\u0096\u0017\u00f7C\u00f7:\u0002j\u00db\u0095w\u008d\u00b3\u00da\u00a2\u008bR\u0083\u00119m@\u008e'\u00beU\u00bb3L\u0098\u00f2\u009c\"`GLJj\u008fUWN\u00e2\u00ad\u00cf\u0010\u00eb\u0087\u00063\u00b4\u008cRD\u00c3.\u00a2\u0000\u00e2\u000fN\u00a7\u0010\u00a7\u0010E\u0082\u00d0\t\u00d3cke\u00feq.a%\u00dc e\u00a0\u0093\u00bc\u0019[\u00e2Y\u0000\u00f6\u009ak\u008bjW\u00c2@9a\u0091b\u0097Y\u00fc\u00a5)\u00acV\u00d94\u00c5\u00e0 \u008d\u00f8O\u00ec\u009c\u00b2f\u0007\u00d3\u008d.rz\u0011\u0087\u000bK7\u00adIh\u00e8\u00f2Y\u009eJ\u00dd\u008c8c<\u00ec\u0010\u008c\u00a2\u00f0\u00e9\u0003t&F\u0096\u0092\u00a8\u00e1\u00ca\u001fH\u00e7([\u00a5\u00d2\u00d7\u00de\u00b7b\u00dd\u0084G1\u008ey\u00ee\u0007\u00a2c\u008e\u00fa\u00b4\u0088X\u00b2&R|t\u00c9_-\u000b\u00ba^=\\~\u00d2\u00daQV(|\u00bf\bH\u00d6\u00ae\u00d2\u00ed\u00f3\u0017\u00c6JdI\u00b25G\u00957\u0083\u00af\u0093\u008b\u001c\u00c4\u008b\u00d1r\u00dbuh\u007f\u00d6\u00de\u00dd\u00c7/X\u0018\u00ab \u00a5ql\u00d6(\u00a2B\u0088n\u00be=P\u00f4\u0088$\u00ec\u00e0\u00fd\u00cc\u00fbxu\u00dbT\u00cb0\u009e\u00a1p\u00d0\u00d6e\u0018O\u0019\u00e2\u00ccIp#\u000b4RG\u001d;\u000e\u00eb\u000bv\u0089\u00f0\u00ceN\u0014\u00f3R8H\u0083\u00b8\u0019\u00cfSp%\u00b0\u00ea\u0081\u0089(D\u00aaGu\rT\u000f8\u00f3\u008ea\u008cLB!.\u00f5\u0015\u008c\u00e6DEJ\u00b7\u007f\u00e7\u00e6v\u00a7|\u0019]\u00ce\u008aWd\u009a\u0002\u008b\u0003\u0093\u00b43 BR\u008aU}\u00e0\u00ddr\u00ae\u00b1&*8\u001e\u00bf\u00f3\u00feF\u00ce&Yo\u00ce*\u00f9\u00e2e\u000b\u00d0\u00aaF\"";
                        var17_6 = "\u00fa\u008a\u0082W\u00f2\u00d7\u00ee\u00e5\u0005e\u00a8g\u00c1\u009d\u0081MI\u001f\u008e\u00f0\u0081\u00ae\u00f8\t\u0010\u00ba$\u00b9G\u00e3\u00fa\u00f2\u0083\u00e3 \u00da\u00fd\u00b7\u00e1\u00e0` \u00af\u00fd8r&-q\u00f7\u0088\u009dl\u00e6NW\u00a3r\u00d2&-\u00a5F\u00b68\u000fZ\u00953\f|\u000b\u00a6\u0093 {\u00cb\\\u00e8\u001c\u001d\u00ad\u00f2Y\u00c8\u0004\u00c0;\u0012\u007fl'\u008c\u0018O\u008cQ\u009f`Nxl\u00ae\u00b8\u0099\u00a4\u0011\u0010L-S\u00a4h\u00a6\u00b2\u007f\u00f0G\u00b6\u00135P\u008b\u00b3 \u000f\u009cf#m\u00e3f\u00e0`\u000f\u00dd\u00ff\u00b5\u0098\u00a6\u0090\u00ec\u00ac\u00b0\u009f\u00dc\u0019\u00a3\u00f5\u00f7\u00a9\u00eb*\u0016\u00dd}\u00e9 \u0099Xd\u00d1\u009c\u00eb\u00a4\u00fd\u000e\u00eb\u00df\u00ca\u00ca\u00c0\u00a1M\u0000.Q\u00d9mi0\u00f0\u00d8\u00999\u00fcWXQ\u0018 \u00ba\u00c4\u00c5\u0085\u00a1\u00f9J\u00fd\u008e\u00b6\u0096\u00a1\u00f5 \u00b0\u008e\u00d3/\u00cay\u0000f\u00c1\u0083pB\u00fd$v\u001cl\u00e2 \u00a5\u008fN\u00df\u00c3cGJ\u009d\u0081\u00ee\u0018c\u0006z\u00c9\u008a\u00f3\u0018:!Ja\u009d\u0007\u00fa\u0014\u001c)\u00ce\u00046Pm\u00ca>/R\u0095\u00b2R\u00fd\u008a\u009b[B\u00a1g\u0081\u0080\n|\nW\u0002\u00af4\t\u00fa\u000eO\u00b6\u0099\u00b3\u00fd\u0087v+\u00c2\u00c4#C\u00ac\u00d2/|\u0098!$\f\u00d9a\u00fat\u00dc<;\u00d7\u00c9\u00f1-!\u00fc\r5\u0018\u0095]T\u00cf\u00f1Y\u0084\u00d3't\u001e\u00a6\u00f0 Vf\u00df\u0018\"\u00eev\u00abDP\u007fDA\u0004\u00172\u00a6RX\u00fd\u00d1\f\u00d6\u00cf\u00b5\u0093p.\u0010%1~\u00ac\u00d5&\u00a0\u008ez\u0096\u00c7\u00a5\u00a5\u0016\u00d2\u00a7 a\t_\f\u00d0L\u00e2K\u00f2\u0086\u00aax3\u009d\u009b`\u00a0\u0084\u0093\u00adB\u00198\u00a2\u00b1\u00cf\u00c9\u00d7\u007f6\u0098\u00bb\u0018\u00a4\u00a4't\u0089Qa\u00dc`\u000e\u00f8w\u00acsuH\u00f9\u00a6\u00e3q\u00c1q\u008d\u00d3P\u00cb\u00ba\u00a76U\u00fe\u00fe \u00c1\u008a\u00e8\u00b6L-@\u00acS\u0088KD\u0088\n\u00c3\u00feN\u00c0Z\u00c5#=\u0095\u00ec\u0087\u007f\u00e6\u0096\u0017\u00f7C\u00f7:\u0002j\u00db\u0095w\u008d\u00b3\u00da\u00a2\u008bR\u0083\u00119m@\u008e'\u00beU\u00bb3L\u0098\u00f2\u009c\"`GLJj\u008fUWN\u00e2\u00ad\u00cf\u0010\u00eb\u0087\u00063\u00b4\u008cRD\u00c3.\u00a2\u0000\u00e2\u000fN\u00a7\u0010\u00a7\u0010E\u0082\u00d0\t\u00d3cke\u00feq.a%\u00dc e\u00a0\u0093\u00bc\u0019[\u00e2Y\u0000\u00f6\u009ak\u008bjW\u00c2@9a\u0091b\u0097Y\u00fc\u00a5)\u00acV\u00d94\u00c5\u00e0 \u008d\u00f8O\u00ec\u009c\u00b2f\u0007\u00d3\u008d.rz\u0011\u0087\u000bK7\u00adIh\u00e8\u00f2Y\u009eJ\u00dd\u008c8c<\u00ec\u0010\u008c\u00a2\u00f0\u00e9\u0003t&F\u0096\u0092\u00a8\u00e1\u00ca\u001fH\u00e7([\u00a5\u00d2\u00d7\u00de\u00b7b\u00dd\u0084G1\u008ey\u00ee\u0007\u00a2c\u008e\u00fa\u00b4\u0088X\u00b2&R|t\u00c9_-\u000b\u00ba^=\\~\u00d2\u00daQV(|\u00bf\bH\u00d6\u00ae\u00d2\u00ed\u00f3\u0017\u00c6JdI\u00b25G\u00957\u0083\u00af\u0093\u008b\u001c\u00c4\u008b\u00d1r\u00dbuh\u007f\u00d6\u00de\u00dd\u00c7/X\u0018\u00ab \u00a5ql\u00d6(\u00a2B\u0088n\u00be=P\u00f4\u0088$\u00ec\u00e0\u00fd\u00cc\u00fbxu\u00dbT\u00cb0\u009e\u00a1p\u00d0\u00d6e\u0018O\u0019\u00e2\u00ccIp#\u000b4RG\u001d;\u000e\u00eb\u000bv\u0089\u00f0\u00ceN\u0014\u00f3R8H\u0083\u00b8\u0019\u00cfSp%\u00b0\u00ea\u0081\u0089(D\u00aaGu\rT\u000f8\u00f3\u008ea\u008cLB!.\u00f5\u0015\u008c\u00e6DEJ\u00b7\u007f\u00e7\u00e6v\u00a7|\u0019]\u00ce\u008aWd\u009a\u0002\u008b\u0003\u0093\u00b43 BR\u008aU}\u00e0\u00ddr\u00ae\u00b1&*8\u001e\u00bf\u00f3\u00feF\u00ce&Yo\u00ce*\u00f9\u00e2e\u000b\u00d0\u00aaF\"".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoTotem.calcString_425(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0011F\u00f4\u00e21X\u0081\u00bd@\u00aa\u00c4\u00fb)\u00d3\r\u00ea,3n\u00f0\u00b8\u00d8j\u00a7 7\u00e1\u00fa\u00be=\u00a9\u00b8\u00afW\u0089\u00b8\u0015\u0003\u00cb\u00e1\u00dd\u00f5\u00dc\u009f\u0017\u00ff\u00fd\u00daL\u00d8\u00d2;\u00f1\u008b\u00e7\u00ce\u00a6";
                            var17_6 = "\u0011F\u00f4\u00e21X\u0081\u00bd@\u00aa\u00c4\u00fb)\u00d3\r\u00ea,3n\u00f0\u00b8\u00d8j\u00a7 7\u00e1\u00fa\u00be=\u00a9\u00b8\u00afW\u0089\u00b8\u0015\u0003\u00cb\u00e1\u00dd\u00f5\u00dc\u009f\u0017\u00ff\u00fd\u00daL\u00d8\u00d2;\u00f1\u008b\u00e7\u00ce\u00a6".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoTotem.calcString_425(var19_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoTotem.listOfString = var18_3;
                AutoTotem.listOfString_1 = new String[28];
                AutoTotem.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[17];
                var3_13 = 0;
                var4_14 = "\u00e4.9\u00c1\u0092\u001e\u009a\u0082L\u00e3?A\u008dsl\u0099$@6r`**\u00dd*I\u00a8\u009f\u0089\u00ac\\\u0014i\f\u00a4\u0014-\u001aUjb\u00b0A\u0080\u00e1\u00d9}'\u0010\u00da\u009a\u00be\u00c8w\u0083\u00b4\u001a\u0017\u00d1\u008f\u009c7\u00bbS\u00e3A\u00c1\u00bf\u00d3\u00bfBL\u00ab\u00f7#\u008d\u008f\u008e\u0095S\u0002\u00dc\u00aa\u00f4\u00d9h\u00d3\u00e0P\u00fad\u00ac\u00c7=w\u0012\u00f2\u00db_\u009a\r\u001b\u00eb\u00f4\u0094d\u00ff\u0080!\u00d4f\u00c2\u00b7\u00abj\u00ed2\u00ea%G";
                var5_15 = "\u00e4.9\u00c1\u0092\u001e\u009a\u0082L\u00e3?A\u008dsl\u0099$@6r`**\u00dd*I\u00a8\u009f\u0089\u00ac\\\u0014i\f\u00a4\u0014-\u001aUjb\u00b0A\u0080\u00e1\u00d9}'\u0010\u00da\u009a\u00be\u00c8w\u0083\u00b4\u001a\u0017\u00d1\u008f\u009c7\u00bbS\u00e3A\u00c1\u00bf\u00d3\u00bfBL\u00ab\u00f7#\u008d\u008f\u008e\u0095S\u0002\u00dc\u00aa\u00f4\u00d9h\u00d3\u00e0P\u00fad\u00ac\u00c7=w\u0012\u00f2\u00db_\u009a\r\u001b\u00eb\u00f4\u0094d\u00ff\u0080!\u00d4f\u00c2\u00b7\u00abj\u00ed2\u00ea%G".length();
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
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00daE\u00c5\u0011b\u00e3\u0012\n\u00efw\u0010\u00a0\u001b^\u00eb\u00eb";
                    var5_15 = "\u00daE\u00c5\u0011b\u00e3\u0012\n\u00efw\u0010\u00a0\u001b^\u00eb\u00eb".length();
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
lbl95:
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        AutoTotem.listOfLong = var6_12;
        AutoTotem.listOfInteger = new Integer[17];
        AutoTotem.listOfString[3] = "\u00f4|\u00a2\u00c1(M\u00bf\u00c0\u00de\nz\u0082\u0084\u00bc\u00c0\u00c0";
        AutoTotem.listOfString[4] = "0\u00b2\u00a5!\u00a6\u00fcV0";
        AutoTotem.listOfString[11] = "\u009ebTV\u00b8\u00b5\u00fcK";
        AutoTotem.listOfString[16] = "<~v\tI \u00e9\u00c7";
        AutoTotem.listOfString[17] = ".\u00e4\u00f4\u008a\u00a5U`\u00a3\u008eB\u0092\u00cffy\u009d/";
        AutoTotem.listOfString[21] = "\u00d8'\u00877\u009f \u00f9\u0097\u00b6\u00e5\u00ef-\u00a8f{L\u00f0D\u0094\u00car;\u00c8\u00d9";
        AutoTotem.listOfString[27] = "\u00a7\u00e1\u00b2\u0097\u00a9R\u00be~{]\u00b9U\\\u00fd>\u00f4";
        AutoTotem.listOfString_2[5] = "java/lang/Boolean";
        AutoTotem.listOfString_2[9] = "java/lang/Void";
        AutoTotem.listOfString_2[14] = "java/lang/Integer";
        AutoTotem.listOfString_2[33] = "java/lang/Double";
        AutoTotem.listOfString_2[44] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_251(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_425(byte[] byArray) {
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

    private static String calcString_426(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x224;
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
            AutoTotem.listOfString_1[n2] = AutoTotem.calcString_425(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_624(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTotem.calcString_426(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_699(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_629(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3074;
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
            AutoTotem.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_630(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTotem.calcInt_629(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_700(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_631(long l, long l2) {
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
            case 1 -> 1;
            case 2 -> 39;
            case 3 -> 25;
            case 4 -> 59;
            case 5 -> 27;
            case 6 -> 42;
            case 7 -> 56;
            case 8 -> 41;
            case 9 -> 48;
            case 10 -> 28;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 0;
            case 14 -> 46;
            case 15 -> 32;
            case 16 -> 5;
            case 17 -> 54;
            case 18 -> 11;
            case 19 -> 6;
            case 20 -> 43;
            case 21 -> 51;
            case 22 -> 37;
            case 23 -> 38;
            case 24 -> 4;
            case 25 -> 35;
            case 26 -> 15;
            case 27 -> 49;
            case 28 -> 21;
            case 29 -> 30;
            case 30 -> 50;
            case 31 -> 57;
            case 32 -> 45;
            case 33 -> 2;
            case 34 -> 7;
            case 35 -> 61;
            case 36 -> 33;
            case 37 -> 44;
            case 38 -> 31;
            case 39 -> 20;
            case 40 -> 17;
            case 41 -> 34;
            case 42 -> 36;
            case 43 -> 22;
            case 44 -> 29;
            case 45 -> 40;
            case 46 -> 13;
            case 47 -> 8;
            case 48 -> 12;
            case 49 -> 62;
            case 50 -> 9;
            case 51 -> 52;
            case 52 -> 63;
            case 53 -> 19;
            case 54 -> 23;
            case 55 -> 58;
            case 56 -> 55;
            case 57 -> 10;
            case 58 -> 16;
            case 59 -> 18;
            case 60 -> 53;
            case 61 -> 14;
            case 62 -> 60;
            default -> 47;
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
        AutoTotem.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_540() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "kR42$\u0013wH6n>\u0007gK}\u007f9\u0014a\u000e y\"\u0012mN42\u0005\u0003pT:r1";
        objectArray[1] = "81_h$*3>N'E$85J}";
        objectArray[2] = ">)\u00000l\u000e\"3\u0002lv\u001a20I}r\u001245\u00130w\u0016!7I\u01b3";
        objectArray[3] = "\u0014C\u00142}*\bY\u0016ng>\u0018Z]\u007f`-\u001e\u001f\u0000y{+\u0012_\u00142M0\u0014]\u0016}a\f\u001eE\u0007ua8";
        objectArray[4] = "B\u0005\u00037o\rI\n\u0012x\u0003\u000eG\b\u00107/";
        objectArray[5] = Boolean.TYPE;
        AutoTotem.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = ".;Na:\u001f.;Y=6\u00104pY#6\u00053\u0001\u000bzf";
        objectArray[7] = "&\u007f";
        objectArray[8] = "b\r";
        objectArray[9] = Void.TYPE;
        AutoTotem.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "3\u001bUNSq3\u001bB\u0012_~)PB\f_k.!\u0016T\b";
        objectArray[11] = "#\u000ehIJl#\u000e\u007f\u0015Fc9E\u007f\u000bFv>4-P\u00176";
        objectArray[12] = "mu\u001d\u0001c\u001bqo\u001f]y\u000falTL}\u0007gi\u000e\u0001p\u001ek)\u000f[x\u0002q)3Ag\u000bls\u0015]h;vn\u0016\\";
        objectArray[13] = "z\u0003%x^Sz\u00032$R\\`H2:RIg9`a\n\b";
        objectArray[14] = Integer.TYPE;
        AutoTotem.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = "\u0002\u0002Wh6r\u0002\u0002@4:}\u0018I@*:h\u001f8\u0010wk";
        objectArray[16] = "8\u000b2}\\z8\u000b%!Pu\"@%?P`%1wd\b*";
        objectArray[17] = "\"O'N\u001d\u0012>U%\u0012\u0007\u0006.Vn\u0003\u0003\u000e(S4N\u0006\n=Qn\u03ee";
        objectArray[18] = "\u0015'`\u001e\u000e\r\u000b/zQq\r\u001a3s";
        objectArray[19] = "=r\nL'\u00016}\u001b\u0003@\u0003#v\u001bH{";
        objectArray[20] = "\u0002w\fBf5\u001em\u000e\u001e|!\u000enE\u000fx)\bk\u001fB}-\u001diE\u0274";
        objectArray[21] = "Z5/-weZ58q{j@~8o{\u007fG\u000fo0-";
        objectArray[22] = "m\u0015\"M}Nq\u000f \u0011gZa\fk\u0000`IgI0\u0017fWqI\u0011\nb^p";
        objectArray[23] = "1f?gU\u001b1f(;Y\u0014+-(%Y\u0001,\\}z\f";
        objectArray[24] = ")Y\u001aWgC)Y\r\u000bkL3\u0012\r\u0015kY4c\\L3\u001c";
        objectArray[25] = "F\u0004@HM9Z\u001eB\u0014W-J\u001d\t\u0005P>LXT\u0003K8@\u0018@Hz\"\\\u001bt\u0003K8@\u0018@";
        objectArray[26] = "Y\u0007Nq\u001f\u0003Y\u0007Y-\u0013\fCLY3\u0013\u0019D=\toF";
        objectArray[27] = ":wchx\u0014:wt4t\u001b <t*t\u000e'M$w ";
        objectArray[28] = "]\u001cvujdA\u0006t)ppQ\u0005?8wcW@b>le[\u0000vuVd_\ft)KtF\u001ax5\u007f";
        objectArray[29] = "N\u000f\u0015\u0006\\6E\u0000\u0004I /J\u0000\u0002\u0005\u001e?";
        objectArray[30] = "62x%\u0000l*(zy\u001ax:+1h\u001ep<.k%\u0013i0nXg\u001d{8,l";
        objectArray[31] = "XZdO:JXZs\u00136EB\u0011s\r6PE`!Yg\u0011";
        objectArray[32] = ":c\u0007Hls1l\u0016\u0007\u000f~$j";
        objectArray[33] = Double.TYPE;
        AutoTotem.listOfString_2[33] = "java/lang/Double";
        objectArray[34] = "vVR\u0005h^jLPYrJzO\u001bHvB|JA\u0005{[p\nP]\u007fEmW\u001b[vJ`AG\u0005_]|JAfu]|";
        objectArray[35] = "LH`FdMPRb\u001a~Y@Q)\u000byJF\u0014e\u0001x\\\rQb\u00118qh_~";
        objectArray[36] = "@(`t7w\\2b(-cL1)9)kJ4st$rFte3+f\u00011b#kEc\u001cP\u0011 {";
        objectArray[37] = "C\u001c.\rYD_\u0006,QCPO\u0005g@GXI\u0000=\rJAE@<WB]_@\u0000WN\\y\u001a OX";
        objectArray[38] = "\n~\u001eB\u0019\u007f\u0014v\u0004\r{c\u0013k";
        objectArray[39] = "\u00167?\u0005\b#\b?%Jo\"\u0019$(\u0010I$";
        objectArray[40] = "Hs?1s8Hs(m\u007f7R8(s\u007f\"UIy,'";
        objectArray[41] = "t rab$h:p=x0x9;,|8~<aay<k>;\u001b";
        objectArray[42] = "[\u0015K)$T[\u0015\\u([A^\\k(NF/\u00064z\f";
        objectArray[43] = "JhoQ!\u000fVrm\r;\u001bFq&\u001c?\u0013@t|Q2\nL4{\u001a'\u000eLtoQ\u0011\u0013K~[\u001a'\u000eLto";
        objectArray[44] = Float.TYPE;
        AutoTotem.listOfString_2[44] = "java/lang/Float";
        objectArray[45] = "\u001c@A\u0018\u0004W\u001c@VD\bX\u0006\u000bVZ\bM\u0001z\u0004\u0007P\u000eJ";
        objectArray[46] = "gqboy6{k`3c\"kh+\"g*mmqoj3a-p5b/{-U-j:mqP5b/{";
        objectArray[47] = "7$p\u001fQ4+>rCK ;=9RO(=8c\u001fB11xbEJ-+x@^Q-<\u0003cXO2";
        objectArray[48] = "u y8\t\u000bu nd\u0005\u0004oknz\u0005\u0011h\u001a4%WV";
        objectArray[49] = "d\nt\bC}x\u0010vTYih\u0013=E]an\u0016g\b\u050f";
        objectArray[50] = ",1\b\u001a,t,1\u001fF {6z\u001fX n1\u000bM\u0001p,";
        objectArray[51] = "0Ss@ns0Sd\u001cb|*\u0018d\u0002bi-i6]3#";
        objectArray[52] = "\u0011*ir\u001dZ\u0011*~.\u0011U\u000ba~0\u0011@\f\u0010,mI\u0003F";
        objectArray[53] = "\t;Gn95\u0015!E2#!\u0005\"\u000e#')\u0003'Tn\"-\u0016%\u000e\u0243";
        objectArray[54] = "E\tO`i\u001aY\u0013M<s\u000eI\u0010\u0006-w\u0006O\u0015\\`\u00d1";
        objectArray[55] = "F<A\u0001\"fZ&C]8rJ%\bL<zL R\u00011c@`@J1g\\<C\u0001=|M;JJ~GF)AC5rK\"Cb?w\\\"C";
        objectArray[56] = "U\u000b\u0001\u001cn\u001fU\u000b\u0016@b\u0010O@\u0016^b\u0005H1D\u00013B";
        objectArray[57] = "%|g<UL%|p`YC?7p~YV8F\"$\r\u0012";
        objectArray[58] = "0+MRK\u0017,1O\u000eQ\u0003<2\u0004\u001fU\u000b:7^RP\u000f/5\u0004\u0019O\u00071-YR^\u00032<\u0004\u0142";
        objectArray[59] = "_V\u001e\b6\u0004CL\u001cT,\u0010SOWE(\u0018UJ\r\b%\u0001Y\n\u001cP!\u001fDWWE(\u0018UJ\r\b-\u001f@Q\r\b\u0001\u0007UJ\rm!\bRK\u0018T ";
        objectArray[60] = "__!Do2__6\u0018c=E\u00146\u0006c(Bed];m";
        objectArray[61] = "c?Srn\u000fc?D.b\u0000ytD0b\u0015~\u0005\u0015o0^";
        objectArray[62] = "!V/\u001f;\"=L-C!6-OfR%>+J<\u001f\u000b";
        objectArray[63] = "9]\u0019\u0017--9]\u000eK!\"#\u0016\u000eU!7$g_\nxv";
        objectArray[64] = "g=zB\u0005?{'x\u001e\u001f+k$3\u000f\u001b#m!iB\u0016:aah\u0018\u001e&{ar\u000e\u001d/k;nB3#e*s\u001f\u001e%f";
        objectArray[65] = ",5X\f0E,5OP<J6~ON<_1\u000f\u001e\u0017e\u001b";
        objectArray[66] = "q\\i)u<q\\~uy3k\u0017~ky&lf+4 ";
        objectArray[67] = "~\u0011W\u00034T~\u0011@_8[dZ@A8Nc+\u0012\u0018m\u0005";
        objectArray[68] = "\u001dB' \fT\u001dB0|\u0000[\u0007\t0b\u0000N\u0000xa<U\u000b";
        objectArray[69] = " R^gBI RI;NF:\u0019I%NS=h\u0018{\u001b\u0018";
        objectArray[70] = "Dmo@\u007f\u0015Dmx\u001cs\u001a^&x\u0002s\u000fYW)X*L";
        objectArray[71] = "jY&ra\u000bjY1.m\u0004p\u001210m\u0011wccn5U";
        objectArray[72] = "!o\b\u0003>[!o\u001f_2T;$\u001fA2A<UM\u001fe\n";
        objectArray[73] = "hf\u001e'n}hf\t{brr-\tebgu\\\\:5";
        objectArray[74] = "_On`aw_Oy<mxE\u0004y\"mmBu+|:'";
        objectArray[75] = "\u0017X@i\u001e\u0006\u000bBB5\u0004\u0012\u001bA\t$\u0000\u001a\u001dDSi\r\u0003\u0011\u0004R3\u0005\u001f\u000b\u0004d(\u0002\u0007\u0019CI\"\u001e&\fCK4";
        objectArray[76] = "r+\u0014\u001d\u001e;y$\u0005Rc#j#\f\u001b";
        objectArray[77] = "\u0017I_}\u001e5>pCg\u001ci$dSdWx#wU!\n~8qYa\u001e5\u001f`D{\u0010u+>";
        objectArray[78] = "7|+\u001en\u0019+f)Bt\r;ebSp\u0005=`8\u001e}\u001c1 *U}\u0018-|)\u001eq\u0003<{ U2!7j9\\y/9z)Ws\u001e!";
        objectArray[79] = "5Cr,c\u000f+Khc+\u000f1Ap$\"\u0014q`k\"!\u001f>LW8=\n3Ka?";
        objectArray[80] = "fCA%0wzYCy*cjZ\bh.kl_R%#r`\u001f@n#v|CC%/mmDJnlOfUSg'";
        objectArray[81] = "\u007fGD/e&V~X5gzLjH6,kKyNsqmP\u007fB3e&wn_)kfC0";
        objectArray[82] = "\t?,\u0004\np\u001776KBp\r=.\fKkM\u001d5\u000bWp\u000e;(";
        objectArray[83] = "z\u0013\u001cbb^f\t\u001e>xJv\nU/|Bp\u000f\u000fb\u044f";
        objectArray[84] = "r<)*(_n&+v2K~%`g6Cx :*3Gm\"`\u01ac";
        objectArray[85] = "\u001dCG\"Y\u0001\u0001YE~C\u0015\u0011Z\u000eoG\u001d\u0017_T\"J\u0004\u001b\u001fUxB\u0018\u0001\u001fOnA\u0011\u0011ES\"x\u0017\u0000^L`I\u0015\u0000";
        objectArray[86] = "]g45\u0002HA}6i\u0018\\Q~}x\u001cTW{'5\u0011M[; b\u0003IWx}R6TWy7I\u0015Z[f'i\t\u0019sv0~\u0003N]g";
        objectArray[87] = "k\u0000dX\\Vw\u001af\u0004FBg\u0019-\u0015AQa\\a\u001f@G*\u0019f\u000f\u0000mq\u001eo=KZ";
        objectArray[88] = "'\u001a.c\u0005d;\u0000,?\u001fp+\u0003g.\u001bx-\u0006=c\u0016a!F;(\u0019u-\u001ag\t\u0005p?%&)\u0012";
        objectArray[89] = "\u0018G<Vm \u0004]>\nw4\u0014^u\u001bs<\u0012[/V~%\u001e\u001b>\u000ez;\u0003Fu\u001bs<\u0012[/Vv;\u0007@/VZ#\u0012[/5p \u0004P\u007f3z,";
        objectArray[90] = "c3<\u001d5f$q\u007fT!\u0019?`{\f+u\r26Tp\u00190n=\u0017!v7}?\u0012L\"=4e\n %jd}l";
        objectArray[91] = "\\eT.fL[4B {09Z\tp}@]aA{mH\u000bZN{*\u000f\u001c6Z<eQe";
        objectArray[92] = "E\f?r,y\u001b\u000ew.\\l\u001b\rb~\u000b=GY<\u0012lhK\u0012bs?hA\u0007";
        objectArray[93] = "WwkN$\u0003\u0015l}I\\E\u0018tu(8Y\u001bf\rB,\u0004\u0000#5\u0017c\u000eX\u001d<\u0003fYY%iLl\u0001g#lO;B\u0001pv\n8>";
        objectArray[94] = "YM\u0006zKJ]\u0010\u0010\u0017E\u001f\n.\u0015}w\u001e\u001a\t\tqC\bfL\u000b+\\\u0014\u0004L\u000ekW\u001ffK\t+K\u000f\u0000\u0018\u0013nHs";
        objectArray[95] = "\bC\u000b\u0011A\u001bVACM1\u0005ZSR\u0016]7\t\u001f\u0002N\u0001`\fH\u000b\u0013W\f\u000b\u001f[\u000b1";
        objectArray[96] = "!s!J_U\"c\u007fZMdSU\nkh8\u0018+.OJ\u001a)(>\u0011Z\b";
        objectArray[97] = "]\u0017\u0000\bd_\u0003\u0015HT\u0014A\u000f\u0007Y\u000fxs\\C\u0006Y\u0014N\u0001AB\u0005{I\u0012CGh";
        objectArray[98] = "\u00065&E2wD.0BJ%[#\u0001\u0004'/}8=\u001e6J\u00073y\u00184+S:1\u001dJqQf\"\u001e&v\u00066:xq-\u000f=&\u0014vz_%@I:pQax\u001cuz\t_";
        objectArray[99] = "\u0016E\u0007csP@\bSsc5J\u0019FnzYxM\u00036$\u000b/M\u0004eo^@OEo,Y/";
        objectArray[100] = "\u001f(C&RV\u001f4\u0014=;B\n4q*RK,/F,;\u001c\u0017rM\u007f\u0003IXx\u0015A";
        objectArray[101] = "J\u0012[Y\u0014\"\u0018\u0015\u001fR-\u0172sN\tYA=\u001fO\u0005_\u001c";
        objectArray[102] = "\r\u001c3XRtOBsF<x\u000fh(P@c\u001d%&B\u0006b\u0019J!Q\u0004gt\u001e+\u0018^\u007f\u0018\u0019|HF\u0019";
        objectArray[103] = "\u000f\u007fMp3&\u0007lY4<[S{K)57a(\u000euca6-Pp0=Z*\u0007 ([";
        objectArray[104] = "\tu\\A u\u0002e]\u0016BnTb\t\u0012+bml\t\u0002/\u0004\bbT\u001d$h\u000f5\u0004\u0005B";
        objectArray[105] = "P5]\u0013#BP6\u001d[G\u056e<sJR%FPt\u001d\u0002=";
        objectArray[106] = "e( %f\u0013\"-%\u007fny2#&|2.fyr%dye)!d3I`2/a&";
        objectArray[107] = "Y\u0001\\+v;\u000b\u0006\u0018 O4`[\u000e<3/]V\tz>]\\\n\u0019:=`Q\r_7O";
        objectArray[108] = "q\u0016)p`##\u0011m{Y\u01dfHMu\u007f= q\u0000l\u007f5E";
        objectArray[109] = "\u0017^k7\u001c>\u0016Rmje5Kxf2\u0003=@3?8\u0015)JM{j\u0000(R3<6\b>T_=:\u000ec-";
        objectArray[110] = "[\\ae_L\\Kb/nZ^I0mnBH_ej\nZ\tK],\t\u0004RA1+^TJ'";
        objectArray[111] = "vz\rQ\u0005\u0011qi\u000fTh\u001bqeWM\u0004)!&\u0007\u0010V~`}O\u0013\n\u000e yNPhE{ UL\u0004B,pM*";
        objectArray[112] = "/\u0007?X\u00112p\u0001g_/+ \u0001cCw>:\u0011mT/f1Pg\u0006\u00173~Z?8\u00140x\bfT\u0013g(\u0010\u0000";
        objectArray[113] = "N\u001b\u0018\r>+\fEX\u0013P'Ly\u0018\u0013**7H\u0004N++XO\u0017L.F\fE^\u00166*\u000b\u0012\u000e\u000eP";
        objectArray[114] = "+88j\u001a\u0000u:p6j\u001ey(am\u0006,*l:0j\u0005/j>s\u0006\u0011h%`\n";
        objectArray[115] = "\u000f\u0010>9>A\u0004\u0000?n\\N\\\u0004rj\u001b^5[h>>VY\\?n&0\u000f\u0010>9>A\u0004\u0000?n\\";
        objectArray[116] = "\u001c7Lf\u000b\u0005N0\bm2\u024f%k\u001ef^\u001aIj\u0012`\u0003";
        objectArray[117] = "-U{?I\u001c\u007fR?4p\u0123\u0014\t)?\u001c\u0003x\b%9A";
        objectArray[118] = "Tl$3vZ\u0006k`8O\u02bam1|g-Z\u00016+75<";
        objectArray[119] = "+3!b\u0003[y4ei:\u04ac\u0012osbVD~n\u007fd\u000b";
        objectArray[120] = "rZIWU\u0005t\u000b\u0015\u00058\u0001l]x\u0006YGvG\u001eUC\u0002u;";
        objectArray[121] = "e\u001f6r}VuC4{\u001fKj\u0004\u0017xdQm\u0019-xcA\u0007A(cbK=\u001f4|uI\u0007\u001a.ftRa\nrd}0";
        objectArray[122] = "$s,\u0014'/v's\n F\u03d5\u0016,\u0001z6y\u007f~U%(~";
        objectArray[123] = "0x%w\u0002+oo#xRE%\u0000!r\u001e;w1h~\u0004#m\u0000!r\u001e;w1h~\u0004#m\u0000";
        objectArray[124] = "=O`\u0001BXoH$\n{\u0194\u0004\u00132\u0001\u0017Gh\u0012>\u0007J";
        objectArray[125] = "@D\fSh\u0017[B\fN\u0004DRY7JaLE~\u0002YoHD%\u0007Q8\u0012GJ\u0010PyY?";
        objectArray[126] = "YI\"\u001er\\\u000bNf\u0015Kw`\u0015p\u001e'C\f\u0014|\u0018z";
        objectArray[127] = ")\"m\rW=pk=\u0004\u001c\f\u007f6+/\fpq<1fV|*<i^\u00033 dW";
        objectArray[128] = "io<>\ru\u007fb&\u007fbx{w\u0012$\u001evjj29bnw7f:\ryvv-B";
        objectArray[129] = "Ib?ePrWx=da&Xo!96u\u0001:zha4]z|7\u0011tY{?";
        objectArray[130] = "v/\u0011YyA`\"\u000b\u0018\u0016Ld78AqHj\u0006\u0014Yw_h&\t%-D0)\u0014I*\u0013`1r\\w\u001f03\u001dKv^{K";
        objectArray[131] = "\bz\u000b\t'\\\t#\u0006RNV\u001fc\u001ac1H\n+\u001b\u0007)\t\u001e\u0013";
        objectArray[132] = "x\u0016\"Wg5!_r^,\u0004.\u0002dv*x=\b~<ft{\b&\u00043;qP\u0018";
        objectArray[133] = "V7FA\u0000fQ E\u000b1|Y!\u0013I1)\\p\u001dOWzF5\u001e3";
        objectArray[134] = "wj\u001brd?%m_y]\u0171N6Ir1 \"7Etl";
        objectArray[135] = ":L1S`H<K1\u0010t#yC0Mv_nT\u0004Aq_bH0W\r\u001a`\u0012/Ko\u001aeR$@\r\u001db\u00128PkNxW;,";
        objectArray[136] = "P)b\u0004\u0010{Qpo_ywC;I\u0003\tk*{hW\u001bqF|?\u0007\u0003\u0017";
        objectArray[137] = "W\u001c\u000fO&#\u0005\u001bKD\u001f\u01dan@]Os<\u0002AQI.";
        objectArray[138] = "%\u0012b\u0000F#l\u0012/\rW@y\u0014l\u0012A,KC/B\u001bz\u001c@{\u0018Z-,E`\u0016_8\u001cBwKD&pE \u001b\\@";
        objectArray[139] = "b\u000fq4J)>\u0014mm+%g\u001ew8|{<N.T\u001a'?\u0013m5N.w\u0016";
        objectArray[140] = "alU\u0010\nv?n\u001dLzh3|\f\u0017\u0016Z`8ROzse>S\t\u0016g\"q\rp";
        objectArray[141] = "k=J`)yp;J}E*y vj!!X=C\u007f,#\u007f18}~{+%Ti94u\\";
        objectArray[142] = "\u0019_dW*%FY<P\u0014:\u001aI6K\u0014~\u0016\u000e<Kr-\fK?7";
        objectArray[143] = "Ez ,Lt\u00113bq\\\u0012\u0019&'|U~+{`&\n\u0012Eu0nY}G4:-^\u0012E )nRq\f dcC\u0012";
        objectArray[144] = "\u0016x.,\fdD\u007fj'5\u0500/uj}G3^r}~\r";
        objectArray[145] = "eLA7a\u0012eO\u0001\u007f\u0005\u0175\t]L?}\u0014k]O\u007f5";
        objectArray[146] = "\u0019Z\u0013ap\u001aE\bQ5dk`.f\u0018R+ Z\u0016`3\u0015Q\u0006D\"g\u0001";
        objectArray[147] = "|\u0003!5wP.\u0004e>N\u0158E\u0005`a<\u000b)\nl$2";
        objectArray[148] = "H6\u0003\u000f\u0010TH6\u001b\u000fzdx\u0015%23k\".\f\u0013\u001bEY.\f\u000b\u001b";
        objectArray[149] = "],\u0004!\fVZ{V \u001a+\u05ea\u0016W-_P\tyP>]UdmT.[D\\'D)\u0005+_q\u0004,\u0003GX&T4e";
        objectArray[150] = "b+2\b[\"'es\u0019\u0012\u001d4z?\"Ba:p%k\u0018map}SM\"k(C";
        objectArray[151] = "\by|\u0003\tEZ~8\b0\u01051%.\u0003\\Z]$\"\u0005\u0001";
        objectArray[152] = "iKv%\u0012/;L2.+\u021bP\u0017$%G0<\u0016(#\u001a";
        objectArray[153] = "\u000b):C.\u000fY.~H\u0017\u01192!h\u0011wWW~nIp";
        objectArray[154] = "cX(#&71_l(\u001f\u020cZ\u000fgtxobZ(~ ";
        objectArray[155] = "ss\\<\u0013:#\u007f\u0013x.8{|\bjyo$ T\u0006O*c{\u001emM5j`";
        objectArray[156] = "Cxfyu\u001aDkd|\u0018\u0010Dg<et\"\u0016*b:\u0018NN\">dtI\u0019r&\u0002";
        objectArray[157] = "&hcI]tto'Bdm\u001f41I\bks5=OU";
        objectArray[158] = "\u001aH\roK\u0017HOIdr\u041f#\u0014_o\u001e\bO\u0015SiC";
        objectArray[159] = "\u001bEp\u000b\u000ew\u001e\u001a6OH\n\u00eey5N\u0015f\u001c\u0016a\u0016\u00190Py";
        objectArray[160] = "\u001f:0W\u000b\u0013\u001f=sXM~G{SU\u001a\u0011Bmc2N\u0019\u001fbi^INOz\u000f";
        objectArray[161] = "TV0\u000bn2B[*J\u0001?FN\b\u000fa=Q_SN19[\nh\u0006:)S\\S\t:n\u0014K?\u001d}!J2*\u0016=iS]=\u0017|\"+";
        objectArray[162] = "\u0006%\u001b=(\u000e\u00066Z!\u0014\u0006\n0\u000b\"x4]wWu-c\\+R'r\u000f[|\u0002?\u0014]\u0006p\f9r\u000e\u001c5\u000fE";
        objectArray[163] = "SGHg\u001d\u0011\rE\u0000;m\u000f\u0001W\u0011`\u0001=V\u0017L>PjU\u0015\u001au\u0006\u0005WT\u00106\u0001j";
        objectArray[164] = " `\t\u0017A\u001e?oRP \u0016<F\u0000\u001al\u00108cmPGN%c\u0001W\u0010\u001e=\u0005";
        objectArray[165] = "CWa\u0003=w\u0015\u001bg\u0005h\u000e\u001b\u001cG\u000bmb\u0017\u000b\u0003Wc7\u0018\u0001oP4g\u0000g";
        objectArray[166] = "}PZ~\f)*@F|[R+RC][49d^j[RtU\u000ejR3'U\u0004\u007f6c4\u0005X&\u000e6{\u000f\u0000\u0018";
        objectArray[167] = "+7\u0007\u0000<fb;\u001d\u0018&Wl1\u0013\u0003/\u0010|XF\u000ex0,`\u0013Arh\u0012a\u0018\u000e<)#(\u0014\u0014$3\u0012";
        objectArray[168] = "|\u0018`i(3o\u0017 {V(y\u0015dz\u00118\u0010@i-1h(\u0015&'iV|\u0018`i(3o\u0017 {V";
        objectArray[169] = "\u000e\u0011\u0001[FbL\n\u0017\\>1_\u001d\u000b'B2[{V\n\u0007?@\u001a\u0002\u0003O:>@\u0000_\\9RGW\u000fD_\u0005\u001c^\u0004X3\u0002K\u000e\u001c>nNA\u0000X\u0006;\u0001KXf";
        objectArray[170] = "^yfok}\rylz\u000fr\u000f~3qX#Q-l\u001d>lTti%k#^,";
        objectArray[171] = "Mgt-[t\u0013e<q+j\u001fw-*GXM0pr+6L0<4Tq\u000esu +";
        objectArray[172] = "U\u000bi/\u001c-QV\u007fB\u0014y\u0016mn&\u0006yjL\u007f:Ci\u000eT>.{";
        objectArray[173] = "\u0011|{\u0015\u0016\u0011\u0015.\"Kv\u0010\u0015q\u0018\u0017\u001aJ\u0016xz\u0003\fHJ\u0017~\u001dI\u0017\u001buj\u000bKKtqtN\u0014\u001a\u0016ebLHu";
        objectArray[174] = "2F%'\u000e'2F='d=$Y=FU0aT&'\u00019)Q";
        objectArray[175] = "\u0015ZT\u001eH$EV\u001bZu&\u001dU\u0000H\"qC\u0006]$L%\u0006A\\G\u000b\"\u0019D\u000e";
        objectArray[176] = "\u0006\u001fx\r4\u001fV\u00137I\t\u001d\u000e\u0010,[^JQMw70B\u0014M6Qd\u000bV\u0010&";
        objectArray[177] = "<7_\u0002\u001a\u0004n0\u001b\t#\u03b6\u00053\u0007\u0010H\u0000c#[\u0012A";
        objectArray[178] = "\u0019Q \u001a\u0005:\u000ePaQ}4\u001c]fJ\u00012\u001a0fJ\u0010?\t\\g\u0013\u001dd`";
        objectArray[179] = "\b06g\u00144Z7rl-\u026016w3_o]9{vQ";
        objectArray[180] = "\u000f\"}Lb)H%bI0JS\"{U=&au6\fkJ\u000fteYd%[,i\u000f(J\u000f\"iS7s\u000e*l\u000b&J\u000f!{U 4Mu?\f<J";
        objectArray[181] = "2\u000e3EC\u0017`\twNz\u027f\u000bSk\u0011\u0018\u0017gT<A\u0000";
        objectArray[182] = "BJkG=m\u0010M/L\u0004\u0114{\u00169Ghr\u0017\u00175A5";
        objectArray[183] = "Kr\n&FQ\u0019uN-\u007f\u0174r.X&\u0013N\u001e/T N";
        objectArray[184] = "\rEO\u0004GYQ\u0017\rPS(r;)|pl4EJ\u0005\u0004VE\u0019\u0018GPB";
        objectArray[185] = "\u0003rU\u0010+\u0019S~\u001aT\u0016\u001b\u000b}\u0001FALU.X*m\u001c\n.\n\u0012'\f\rp";
        objectArray[186] = "+\u0001kO\u001c\nyU4Q\u001bc\u018edkZ\u0013\u0007c\u0003<ND\u000exd";
        objectArray[187] = "\u0015)G\t\u0002&\u0011,\u0018\u00009\u007f\u0017:\u0017\u0004UMG|HS\u0006\u001a\u0015=\u0007YI`\u0016$\u0017\u00039$\u001bz\u0010\u001f_w\u0001?\u0013c";
        objectArray[188] = "\u0017\u0001=<\u001aV\n\u0007w<u\u0458l\u0007;<\u000e\u0000U\u001a=v\u000e";
        objectArray[189] = "\n\u001d\u000f\u0003,!X\u001aK\b\u0015\u05423\u0006Y\u0003y)A\u0005U\u000e%";
        objectArray[190] = "o\fE\u0012;-h\u001bFX\n=\u007f:\u001c\u0018v-\u0004L\u001eYh:hKI\tp\\";
        objectArray[191] = "\u000byZ=_0Y~\u001e6f\u02da2\"\u00062\u00023\u000bo\u001f2\nV\f~Y7\u001a0_d\u001c4f";
        objectArray[192] = "#*;M\n\u0010\"\">\u0015\u001b)t&8O\u000b~'wl\u0013g\u0010w)3F^\u0011\u007f,kW";
        objectArray[193] = "\u001d!`\u0017\n\u0000\u001d2!\u000b6\b\u00114p\bZ:Et+S6V\u001bqr\tZQL!jo";
        objectArray[194] = "\u0018\r\u007f[&xD_=\u000f2\tLM>\u000f<r!K;\u001e`tESz\nX2F\r!\u000045\u0011]9f";
        objectArray[195] = "f>\u007fF\t\u007ff>gFc_L\rOc/\u0004f>\u007fF\t\u007ff>gF";
        objectArray[196] = "+pB\u001f\u001e7yw\u0006\u0014'\u01d6\u0012t\u001a\rL3tdF\u000fE";
        objectArray[197] = "FW^\u0010?!\u0014P\u001a\u001b\u0006\u02dc\u007f\u000b\f\u0010j>\u0013\n\u0000\u00167";
        objectArray[198] = "Bx(K#3\u0010\u007fl@\u001a\u0094{|pYq7\u001dl,[x";
        objectArray[199] = "\u0019r\t+J[KuM s\u03f9 .[+\u001fDL/W-B";
        objectArray[200] = ">x@{r'9oC1C.2g\u0018\t<.-;\u0001m$o9\u0003";
        objectArray[201] = "\u000e\u001a4K)KZ\u0013|NWOR\nmL;}\u0000F0\u0017W@\\LvF8GONs+";
        objectArray[202] = "H{8\u007f/\u000f\u001a||t\u0016\u02c1q$a-{P\u0017vfip";
        objectArray[203] = "'\tx{r1sWfkl]_([W[\u001bU#\u00002u%n\u000elf+;~\u0010";
        objectArray[204] = "V)]E&WW%[\u0018_@\u00018pH3W\u0001\"0\u00128\u0002\u000e\"\\\u0015oR\u0016D\nD2W\u0015(\u000bH4\nl";
        objectArray[205] = ".ey2[R.v8.gZ\"pi-\u000bhv00ugA/kbt\u000bG)bnJ\\Xvno&[\u000f&v\t";
        objectArray[206] = "{IoJx\u0014|ZmO\u0015\u0015pG1]BK)\u0011j1\u007f\u0018+Q8^x\u000b)T";
        objectArray[207] = "|\u0010o\u0004>B.\u0017+\u000f\u0007\u023aEG S`\u001a}\u0012oY8";
        objectArray[208] = "G\u0012JS\u0017%\u0017\u001e\u0005\u0017*'O\u001d\u001e\u0005}p\u0011JFi\u0015%\u0017\u0010\n\u0012K'_L";
        objectArray[209] = "\u001bT-4FFN\nt!\u001e,L\u000e{>J{\u001cV)c&\u0015\u0019Tx:L@G\rmb";
        objectArray[210] = "g#+\u0007+43{'Qg[3a4\u0002q ^g1\u0013-&:\u007fp\u0007\u0015`9!+\rygnq3k";
        objectArray[211] = "\u001a\t\bX.\u0012PB\nKI\u02d2kK\n\u000f6\u001aT\bKO5k\u0019XO\u000b.\u000e\u0004\u0000Y\u0006IP\f\u0000TQ%W[PL7x\u001bQ^\b\u000f-T[\u00066IrUT@Z]5\u001a\n9";
        objectArray[212] = ";u\u0006l'\u0017(zF~Y\u00131`!{=\u000f:\u001cNbc\u0015i$\u001b-iMW";
        objectArray[213] = "*\u0016I\u001d\u0016Ft\u0014\u0001AfXx\u0006\u0010\u001a\nj)GHD[=.\u001dI\u001f\u0000Q)J\u0019\u0007f";
        objectArray[214] = "$\u0015*A\u001f\u0018%\u0019,\u001cf\u000fs\u0004\u0019L\u001d\u0015t\u0019#L\u001a\u0005\u001eA&W\u001b\u000f$\u001f:H\f\r\u001eB*@\n\rrC&FWt";
        objectArray[215] = "H)\u0007!l[O:\u0005$\u0001QO6]=mc\u0019s\u0000e=4\u0013&\u0004:\u007fUG/L?\u0001\u000fEs_<m\b\u0012#GZ";
        objectArray[216] = "5Bt\u0003\"r5Q5\u001f\u001ez9Wd\u001crHm\u0017?@\u001e&l\u001b<\u0014!e7\u0015|\u0012\u001e$3\u0012f\u001dr#dB~{";
        objectArray[217] = "R\n6\u001dFH\f\b~A6V\u0000\u001ao\u001aZdS_6@6\b\n_m\u001bZ\u000f]\u000fu}";
        objectArray[218] = "e6\u0006\u0003t05:IGI2m9RU\u001ee3i\u000b9$?m3]]1=i,";
        objectArray[219] = "\u0018V6X3A\u0018Uv\u0010W\u0578t\u0010!\u00195E\u0018\u0017vI-#";
        objectArray[220] = "e3,\u000e=g3\u007f*\bh\u001e\u001b]\u0003;[Y\u0006G\u0002a=.>lw\u0018kb8j\"";
        objectArray[221] = "8\u00165u\u0001\u0013nZ3sTjGk\u000bZu0\u0001\u001fgxWSxI+~Q\u0006";
        objectArray[222] = "\u0001M\u001dak\u000fD\u0003\\p\"0W\u001c\u0010AtA8@\u001c8~\u000e\u0000\u0015S2&0";
        objectArray[223] = "\u00004Kk\u001b&\u0000(\u001cpr2\u0015(aa\u0003\u0016\u001f8O\fC-B3\u001c4\u0016bHk\"";
        objectArray[224] = "{\u0000i))\u00029Vm~8lnfj-!\u0012<W#!;\n&fj-!\u0012<W#!;\n&f";
        objectArray[225] = "*\u0004\u0015k_^}\u0010BbD9i\f\u0011nUE~\u001b0nC]\u007fa\u0001wV\u0001n\u0005\u00196B9*\u000e\u000eqP\bc\u0002\u0014iJ9*\u0006E1MBq^\u0001nD9-\u0000BhR_~\u001a\u0007k.";
        objectArray[226] = "w`M~\u000b\n)b\u0005\"{\u0014%p\u0014y\u0017&u2K%{Hs7\u001a~\u0011\u001d-n\u000f&{\u001b+6\u000fs\u0014\u001c84\n\u001eE\u0010tk\bx\u0016\n1ht";
        objectArray[227] = "\u0010Q^\tU\u0004BV\u001a\u0002l\u0566)\f\u0006]\u000e\u0004E\u000bQ\r\u0016b";
        objectArray[228] = "86\u000fWG\u0014f4G\u000b7\u0001f7R[`T6f\n7X\u000070\r\u000b\\\u0005h9";
        objectArray[229] = "|>n+L\u000b.9* u\u0128Ec6\u007f\u0017\u000b)da/\u000f";
        objectArray[230] = "5bt\u0001\rUk`<]}Kgr-\u0006\u0011y46q^}Di46\f\u0012Cz63a";
        objectArray[231] = "`D<7\u001e\u000bb[5,l\u000e`U!1;Y0\u0000y]\r\tq@y0\r\u001a0\\";
        objectArray[232] = "\"ov{<`|m>'L~p\u007f/| L <t*L\"qgpu!br<\"'Le&=pb qar.\u001b";
        objectArray[233] = "\u0002,iWJ`P+-\\s\u0209;p;W\u001f\u007fWq7QB";
        objectArray[234] = "|5\u0006y88.2Br\u0001\u04d7Eh^-c8)o\t}{^";
        objectArray[235] = "\u0019\u0007O&hL\u0010\u0003\u0019!\u001a\u0012\u0016lI\"*M@\u0000\u0019.e\t";
        objectArray[236] = "d-P8jo86La\u000bca<V4\\=:a\u0002X:a91L9nhq4";
        objectArray[237] = "6\u0011|xe*:J`k\u001e;=\u000bI\u0016x8o\u0015wtl.mI\u0018";
        Object[] objectArray2 = objectArray;
        objectArray[238] = "p\u0018QSKW|CM@0R{\u0002pZLHq\u00185[\\\u0016t\u0011WOJ\u0014(~SQ\u000fKy\u001cGG\r\u0017\u0016\u0018Y\u0002RFt\fO\u0000\u000e)(\u001f\tZLO{\u0005LY0";
    }

    private static Class calcClass_475(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoTotem.calcInt_631(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoTotem.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1425(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1426(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1427(long l, long l2) {
        int n = AutoTotem.calcInt_631(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTotem.calcClass_475(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTotem.calcClass_475(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTotem.calcField_1425(clazz3, string2, clazz2)) != null) {
                    AutoTotem.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTotem.calcField_1426(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTotem.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTotem.calcClass_475(92289092098801L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1425(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1426(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1427(long l, long l2) {
        int n = AutoTotem.calcInt_631(l, l2);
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
                clazz3 = AutoTotem.calcClass_475(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTotem.calcClass_475(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTotem.calcMethod_1425(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTotem.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTotem.calcClass_475(92289092098801L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTotem.calcMethod_1426(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTotem.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTotem.calcClass_475(92289092098801L, 0L);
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

    private static MethodHandle calcMethodHandle_475(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == 'T' || c == 'j' || c == 'm') {
                field = AutoTotem.calcField_1427(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoTotem.calcMethod_1427(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_625(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoTotem.calcMethodHandle_475(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_701(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_686_init() {
        return AutoTotem.calcCallSite_701(MethodHandles.lookup(), "l", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;ZIJJ)F", null));
    }

    private static /* synthetic */ float plainSite_686(Object object, Object object2, boolean bl, int n, long l, long l2) {
        return BlockPosUtil2.calcFloat_25((EndCrystal)object, (LivingEntity)object2, bl, n);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTotem.class, "calcObject_624", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTotem.class, "calcInt_630", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTotem.class, "calcObject_625", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

