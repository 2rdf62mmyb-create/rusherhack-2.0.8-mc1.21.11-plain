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
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.network.HashedStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.tags.ItemTags;
import net.minecraft.client.gui.components.events.GuiEventListener;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.tags.TagKey;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.CipherUtil21;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.MouseButtonEventUtil;
import org.rusherhack.client.impl.MouseButtonEventUtil2;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.VANILLAMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload2;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ServerboundContainerClickPacketUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final NullSetting nullSetting;
    private final Queue<ServerboundContainerClickPacket> queue;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private long longValue;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    public static ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil;
    private final NumberSetting<Float> numberSetting;
    private final EnumSetting<VANILLAMode> enumSetting;
    private final BooleanSetting booleanSetting_6;
    public static final List<KeyMapping> CONST_3579;
    private final BooleanSetting booleanSetting_7;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventPacketSend_1(EventPacket$Send var1_2) {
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_136(ServerboundContainerClickPacket object) {
        long l = longValue_1 ^ 0x1BB6408CA267L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil = serverboundContainerClickPacketUtil2;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil2 = object;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil3 = serverboundContainerClickPacketUtil;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil4 = serverboundContainerClickPacketUtil2;
        if (settingArray != null) {
            ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil5 = serverboundContainerClickPacketUtil4;
            if (((ServerboundContainerClickPacket)serverboundContainerClickPacketUtil5).slotNum() < 0) {
                return 5 >> 3;
            }
            serverboundContainerClickPacketUtil4 = serverboundContainerClickPacketUtil2;
        }
        if (settingArray != null) {
            ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil6 = serverboundContainerClickPacketUtil4;
            if (((ServerboundContainerClickPacket)serverboundContainerClickPacketUtil6).clickType() != ClickType.PICKUP) {
                return (2 & 5) != 0;
            }
            serverboundContainerClickPacketUtil4 = serverboundContainerClickPacketUtil2;
        }
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil7 = serverboundContainerClickPacketUtil4;
        int by = ((ServerboundContainerClickPacket)serverboundContainerClickPacketUtil7).carriedItem().equals((Object)HashedStack.EMPTY);
        if (settingArray != null) {
            if (by != 0) {
                return (2 & 5) != 0;
            }
            ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil8 = serverboundContainerClickPacketUtil2;
            by = ((ServerboundContainerClickPacket)serverboundContainerClickPacketUtil8).buttonNum();
        }
        int n = 3 & 5;
        if (settingArray == null) return by != 0;
        if (by != n) return 1 != 0;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil9 = serverboundContainerClickPacketUtil2;
        short s = ((ServerboundContainerClickPacket)serverboundContainerClickPacketUtil9).slotNum();
        AbstractContainerMenu class_17032 = ((Player)class_7462).containerMenu;
        Slot class_17352 = class_17032.method_7611((int)s);
        TagKey class_68622 = ItemTags.BUNDLES;
        ItemStack class_17992 = class_17352.method_7677();
        by = class_17992.method_31573(class_68622) ? 1 : 0;
        if (settingArray == null) return by != 0;
        if (by == 0) return 1 != 0;
        return (3 & 4) != 0;
    }

    public ServerboundContainerClickPacketUtil() {
        long l = longValue_1 ^ 0x793304F95F83L;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil = this;
        long cfr_ignored_0 = 0xA2275EF0D5637B2L ^ l;
        long cfr_ignored_1 = 0x4E8C7C15387CCA13L ^ l;
        super("InventoryMove", "Move and look around while in an inventory screen", ModuleCategory.MOVEMENT);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil2 = this;
        long cfr_ignored_2 = 0x32D60ED33C38F55FL ^ l;
        String string = "\u0002 +*";
        serverboundContainerClickPacketUtil.enumSetting = new EnumSetting<VANILLAMode>("Mode", VANILLAMode.NEW_GRIM);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil3 = this;
        long cfr_ignored_3 = 0x5253682096770412L ^ l;
        String string2 = "\u0019h:l";
        serverboundContainerClickPacketUtil2.booleanSetting_4 = new BooleanSetting("Look", (4 ^ 5) != 0);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil4 = this;
        long cfr_ignored_4 = 0x6C270F427451A9BEL ^ l;
        String string3 = "\u000e#8.6<";
        serverboundContainerClickPacketUtil.booleanSetting_1 = new BooleanSetting("Always", (2 & 5) != 0);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil5 = this;
        long cfr_ignored_5 = 0x1A4A4E0D32F5D8FDL ^ l;
        String string4 = "T%b0c";
        serverboundContainerClickPacketUtil.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(8.0f), Float.valueOf(1.0f), Float.valueOf(20.0f));
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil6 = this;
        long cfr_ignored_6 = 0x59BBA1D16FCA859AL ^ l;
        String string5 = "\u001c,=**!<";
        serverboundContainerClickPacketUtil.nullSetting = new NullSetting("Screens");
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil7 = this;
        long cfr_ignored_7 = 0x45444AFB9E02D7EAL ^ l;
        String string6 = "\u0016h;s4n;b't";
        serverboundContainerClickPacketUtil.booleanSetting_2 = new BooleanSetting("Containers", (2 ^ 3) != 0);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil8 = this;
        long cfr_ignored_8 = 0x2243DE2DE82319E9L ^ l;
        String string7 = "\f#&,$\b:&";
        serverboundContainerClickPacketUtil.booleanSetting_6 = new BooleanSetting("ClickGui", 5 >> 2);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil9 = this;
        long cfr_ignored_9 = 0x429944A3F5461E73L ^ l;
        String string8 = "O c\u0010c<s:u";
        serverboundContainerClickPacketUtil.booleanSetting = new BooleanSetting("HudEditor", (2 ^ 3) != 0);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil10 = this;
        long cfr_ignored_10 = 0x61381F7309B13E8FL ^ l;
        String string9 = "\u0018&!+ 8<";
        serverboundContainerClickPacketUtil.booleanSetting_3 = new BooleanSetting("Windows", 5 >> 3);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil11 = this;
        long cfr_ignored_11 = 0x1F6E4AD4796B4136L ^ l;
        String string10 = "\u0010t6f%b\u0018b;r";
        serverboundContainerClickPacketUtil.booleanSetting_5 = new BooleanSetting("EscapeMenu", (2 ^ 3) != 0);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil12 = this;
        long cfr_ignored_12 = 0xABAE6A99DE6138EL ^ l;
        String string11 = "\u0000;'*=<";
        serverboundContainerClickPacketUtil.booleanSetting_7 = new BooleanSetting("Others", (3 & 4) != 0);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil13 = this;
        serverboundContainerClickPacketUtil.queue = new ArrayDeque<ServerboundContainerClickPacket>();
        long l2 = System.currentTimeMillis();
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil14 = serverboundContainerClickPacketUtil;
        serverboundContainerClickPacketUtil14.longValue = l2;
        ServerboundContainerClickPacketUtil.serverboundContainerClickPacketUtil = serverboundContainerClickPacketUtil;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil15 = serverboundContainerClickPacketUtil;
        long cfr_ignored_13 = 0x3BC695FC9E6EEAAFL ^ l;
        Setting[] settingArray = new Setting[6];
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil16 = this;
        settingArray[2 & 5] = serverboundContainerClickPacketUtil16.booleanSetting_2;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil17 = this;
        settingArray[4 ^ 5] = serverboundContainerClickPacketUtil17.booleanSetting_6;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil18 = this;
        settingArray[2] = serverboundContainerClickPacketUtil18.booleanSetting;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil19 = this;
        settingArray[3] = serverboundContainerClickPacketUtil19.booleanSetting_3;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil20 = this;
        settingArray[4] = serverboundContainerClickPacketUtil20.booleanSetting_5;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil21 = this;
        settingArray[5] = serverboundContainerClickPacketUtil21.booleanSetting_7;
        Setting[] settingArray2 = settingArray;
        NullSetting nullSetting = serverboundContainerClickPacketUtil15.nullSetting;
        ((Setting)nullSetting).addSubSettings(settingArray2);
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil22 = this;
        Setting[] settingArray3 = new Setting[2];
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil23 = this;
        settingArray3[3 & 4] = serverboundContainerClickPacketUtil23.booleanSetting_1;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil24 = this;
        settingArray3[3 >> 1] = serverboundContainerClickPacketUtil24.numberSetting;
        Setting[] settingArray4 = settingArray3;
        BooleanSetting booleanSetting = serverboundContainerClickPacketUtil22.booleanSetting_4;
        ((Setting)booleanSetting).addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3];
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil25 = this;
        settingArray5[3 & 4] = serverboundContainerClickPacketUtil25.enumSetting;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil26 = this;
        settingArray5[5 >> 2] = serverboundContainerClickPacketUtil26.booleanSetting_4;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil27 = this;
        settingArray5[2] = serverboundContainerClickPacketUtil27.nullSetting;
        Setting[] settingArray6 = settingArray5;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil28 = this;
        ((Module)serverboundContainerClickPacketUtil28).registerSettings(settingArray6);
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block20: {
            double d;
            double d2;
            block19: {
                boolean bl;
                block18: {
                    Object object2;
                    Setting[] settingArray;
                    long l;
                    block17: {
                        Object object3;
                        block14: {
                            block15: {
                                boolean bl2;
                                block16: {
                                    l = longValue_1 ^ 0xFFB4BE763A0L;
                                    settingArray = ElytraFly.getSettingArray_18();
                                    ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil = object2;
                                    object2 = object;
                                    object3 = object = serverboundContainerClickPacketUtil;
                                    if (settingArray == null) break block14;
                                    Object object4 = object3;
                                    BooleanSetting booleanSetting = ((ServerboundContainerClickPacketUtil)object4).booleanSetting_4;
                                    Boolean bl3 = (Boolean)((Setting)booleanSetting).getValue();
                                    if (!bl3.booleanValue()) break block15;
                                    Object object5 = object;
                                    BooleanSetting booleanSetting2 = ((ServerboundContainerClickPacketUtil)object5).booleanSetting_1;
                                    Boolean bl4 = (Boolean)((Setting)booleanSetting2).getValue();
                                    bl2 = bl4;
                                    if (settingArray == null) break block16;
                                    if (bl2) break block17;
                                    object3 = object;
                                    if (settingArray == null) break block14;
                                    boolean bl5 = 3 >> 1;
                                    Object object6 = object3;
                                    bl2 = ((ServerboundContainerClickPacketUtil)object6).calcBool_137(bl5);
                                }
                                if (bl2) break block17;
                            }
                            object3 = object;
                        }
                        long l2 = System.currentTimeMillis();
                        Object object7 = object3;
                        ((ServerboundContainerClickPacketUtil)object7).longValue = l2;
                        return;
                    }
                    Minecraft class_3102 = Globals.Minecraft;
                    object2 = class_3102.method_22683();
                    d2 = 0.0;
                    d = 0.0;
                    long cfr_ignored_2 = 0x138C8D71FE1A30F6L ^ l;
                    int n = 265;
                    Object object8 = object2;
                    bl = InputConstants.method_15987((Window)((Window)object8), (int)n);
                    if (settingArray != null) {
                        if (bl) {
                            Object object9 = object;
                            NumberSetting<Float> numberSetting = ((ServerboundContainerClickPacketUtil)object9).numberSetting;
                            Float f = (Float)((Setting)numberSetting).getValue();
                            d -= (double)f.floatValue();
                        }
                        long cfr_ignored_3 = 0x6E3D917E906E7376L ^ l;
                        int n2 = 264;
                        Object object10 = object2;
                        bl = InputConstants.method_15987((Window)((Window)object10), (int)n2);
                    }
                    if (settingArray != null) {
                        if (bl) {
                            Object object11 = object;
                            NumberSetting<Float> numberSetting = ((ServerboundContainerClickPacketUtil)object11).numberSetting;
                            Float f = (Float)((Setting)numberSetting).getValue();
                            d += (double)f.floatValue();
                        }
                        long cfr_ignored_4 = 0x55D07AEA85C2EB56L ^ l;
                        int n3 = 263;
                        Object object12 = object2;
                        bl = InputConstants.method_15987((Window)((Window)object12), (int)n3);
                    }
                    if (settingArray != null) {
                        if (bl) {
                            Object object13 = object;
                            NumberSetting<Float> numberSetting = ((ServerboundContainerClickPacketUtil)object13).numberSetting;
                            Float f = (Float)((Setting)numberSetting).getValue();
                            d2 -= (double)f.floatValue();
                        }
                        long cfr_ignored_5 = 0x3DFD2CA13B4FFE8EL ^ l;
                        int n4 = 262;
                        Object object14 = object2;
                        bl = InputConstants.method_15987((Window)((Window)object14), (int)n4);
                    }
                    if (settingArray != null) {
                        double d3;
                        if (bl) {
                            Object object15 = object;
                            NumberSetting<Float> numberSetting = ((ServerboundContainerClickPacketUtil)object15).numberSetting;
                            Float f = (Float)((Setting)numberSetting).getValue();
                            d2 += (double)f.floatValue();
                        }
                        bl = (d3 = d - 0.0) == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    }
                    if (settingArray == null) break block18;
                    if (bl) break block19;
                    double d4 = d2 - 0.0;
                    bl = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                }
                if (!bl) break block20;
            }
            Object object16 = object;
            float f = (float)(System.currentTimeMillis() - ((ServerboundContainerClickPacketUtil)object16).longValue) / 1000.0f;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            double d5 = d * 100.0 * (double)f;
            double d6 = d2 * 100.0 * (double)f;
            LocalPlayer class_7462 = MonsterRoomFeature.player;
            ((Entity)class_7462).method_5872(d6, d5);
        }
        long l = System.currentTimeMillis();
        Object object17 = object;
        ((ServerboundContainerClickPacketUtil)object17).longValue = l;
    }

    private void doVoid_977() {
        Queue<ServerboundContainerClickPacket> queue;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil;
        long l = longValue_1 ^ 0xC6F1F169A96L;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil2 = serverboundContainerClickPacketUtil = this;
        while (!((Collection)(queue = serverboundContainerClickPacketUtil.queue)).isEmpty()) {
            ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil3 = this;
            Queue<ServerboundContainerClickPacket> queue2 = serverboundContainerClickPacketUtil3.queue;
            Packet class_25962 = (Packet)queue2.poll();
            PingSpoof.setclass_2596_2(class_25962);
            serverboundContainerClickPacketUtil2 = this;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean calcBool_137(boolean var1_1) {
        block24: {
            block25: {
                block23: {
                    block22: {
                        var2_3 = ServerboundContainerClickPacketUtil.longValue_1 ^ 124148798465412L;
                        var4_4 = ElytraFly.getSettingArray_18();
                        var5_5 = this;
                        var7_6 = Globals.Minecraft;
                        this = var7_6.screen;
                        v0 /* !! */  = this;
                        if (var4_4 == null) break block22;
                        if (v0 /* !! */  == null) break block23;
                        v0 /* !! */  = this;
                    }
                    v1 = v0 /* !! */  instanceof ChatScreen;
                    if (var4_4 == null) break block24;
                    if (!v1) break block25;
                }
                return false;
            }
            v1 = var1_1;
        }
        if (var4_4 != null) {
            if (v1) {
                var22_7 = this;
                var25_8 = ((Screen)var22_7).method_25396();
                var1_2 = var25_8.iterator();
                block0: while ((var28_11 = var1_2).hasNext()) {
                    var31_12 = var1_2;
                    var6_10 = (GuiEventListener)var31_12.next();
                    v2 = var6_10 instanceof EditBox;
                    do {
                        if (var4_4 != null) {
                            if (!v2) continue block0;
                            var34_9 = (EditBox)var6_10;
                            v2 = ((AbstractWidget)var34_9).method_25370();
                        }
                        if (!v2) continue block0;
                        v3 = 3 >> 2;
                    } while (var4_4 == null);
                    return v3;
                }
                v1 = MouseButtonEventUtil2.boolValue;
                if (var4_4 != null) {
                    if (v1) {
                        return (boolean)(2 & 5);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = this instanceof AbstractContainerScreen;
            }
        }
        if (var4_4 != null) {
            if (v1) {
                var46_13 = var5_5;
                var49_14 = var46_13.booleanSetting_2;
                var52_15 = (Boolean)((Setting)var49_14).getValue();
                return var52_15;
            }
            v1 = this instanceof MouseButtonEventUtil2;
        }
        if (var4_4 != null) {
            if (v1) {
                var61_16 = var5_5;
                var64_17 = var61_16.booleanSetting_6;
                var67_18 = (Boolean)((Setting)var64_17).getValue();
                return var67_18;
            }
            v1 = this instanceof MouseButtonEventUtil;
        }
        if (var4_4 != null) {
            if (v1) {
                var76_19 = var5_5;
                var79_20 = var76_19.booleanSetting;
                var82_21 = (Boolean)((Setting)var79_20).getValue();
                return var82_21;
            }
            v1 = this instanceof CipherUtil21;
        }
        if (var4_4 != null) {
            if (v1) {
                var91_22 = var5_5;
                var94_23 = var91_22.booleanSetting_3;
                var97_24 = (Boolean)((Setting)var94_23).getValue();
                return var97_24;
            }
            v1 = this instanceof PauseScreen;
        }
        if (var4_4 != null) {
            if (v1) {
                var106_25 = var5_5;
                var109_26 = var106_25.booleanSetting_5;
                var112_27 = (Boolean)((Setting)var109_26).getValue();
                return var112_27;
            }
            var118_28 = var5_5;
            var121_29 = var118_28.booleanSetting_7;
            var124_30 = (Boolean)((Setting)var121_29).getValue();
            v1 = var124_30;
        }
        return v1;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block1: {
            int n;
            block3: {
                Packet<?> class_25962;
                Setting[] settingArray;
                block2: {
                    Packet<?> class_25963;
                    long l = longValue_1 ^ 0xE9B03865FB6L;
                    settingArray = ElytraFly.getSettingArray_18();
                    Packet<?> class_25964 = class_25963 = this;
                    EnumSetting<VANILLAMode> enumSetting = class_25964.enumSetting;
                    if (((Setting)enumSetting).getValue() != VANILLAMode.NEW_GRIM) break block1;
                    EventPacket$Receive eventPacket$Receive2 = eventPacket$Receive;
                    class_25962 = this = ((EventPacket)eventPacket$Receive2).getPacket();
                    if (settingArray == null) break block2;
                    if (!(class_25962 instanceof ClientboundContainerClosePacket)) break block1;
                    class_25962 = this;
                }
                ClientboundContainerClosePacket class_26452 = (ClientboundContainerClosePacket)class_25962;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                n = ((LivingEntity)class_7462).method_29504();
                if (settingArray == null) break block3;
                if (n != 0) break block1;
                ClientboundContainerClosePacket class_26453 = class_26452;
                n = class_26453.method_36148();
            }
            if (n == 0) {
                boolean bl = 3 >> 1;
                EventPacket$Receive eventPacket$Receive3 = eventPacket$Receive;
                ((EventCancellable)eventPacket$Receive3).setCancelled(bl);
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveAllCommand.player;
                AbstractContainerMenu class_17032 = ((Player)ChatTypeDecoration).containerMenu;
                class_17032.method_7595((Player)class_7464);
            }
        }
    }

    public void setCallbackInfoReturnable(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block0: {
            long l = longValue_1 ^ 0x6843EEF2DC5BL;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable3;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable = callbackInfoReturnable2;
            BooleanSetting booleanSetting = ((ServerboundContainerClickPacketUtil)callbackInfoReturnable4).booleanSetting_4;
            Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
            if (!bl.booleanValue()) break block0;
            Boolean bl2 = 3 >> 2;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable5 = callbackInfoReturnable3;
            callbackInfoReturnable5.setReturnValue((Object)bl2);
            CallbackInfoReturnable<Boolean> callbackInfoReturnable6 = callbackInfoReturnable5;
            ((CallbackInfo)callbackInfoReturnable6).cancel();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Subscribe(stage=Stage.PRE)
    private void setEventUpdate(EventUpdate object) {
        long l = longValue_1 ^ 0x68D60D771B97L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil = iterator;
        Iterator<KeyMapping> iterator = object;
        object = serverboundContainerClickPacketUtil;
        Object object2 = object;
        int n = 2 ^ 3;
        if (((ServerboundContainerClickPacketUtil)object2).calcBool_137(n != 0)) {
            Iterator<KeyMapping> iterator2;
            List<KeyMapping> list = CONST_3579;
            iterator = list.iterator();
            Iterator<KeyMapping> iterator3 = iterator;
            while ((iterator2 = iterator3).hasNext()) {
                Iterator<KeyMapping> iterator4 = iterator;
                KeyMapping class_3042 = iterator4.next();
                if (settingArray != null) {
                    KeyMapping EffectCommands;
                    KeyMapping FossilFeature = class_3042;
                    if (FossilFeature.method_1415()) {
                        iterator3 = iterator;
                        continue;
                    }
                    class_3042 = EffectCommands;
                }
                IMixinKeyMapping iMixinKeyMapping = (IMixinKeyMapping)class_3042;
                InputConstants.class_306 FunctionCommand = iMixinKeyMapping.getKey();
                iterator3 = iterator;
                Minecraft class_3102 = Globals.Minecraft;
                InputConstants.class_306 class_3063 = FunctionCommand;
                int n2 = class_3063.method_1444();
                Window net.minecraft.client.data.models.model.package-info = class_3102.method_22683();
                boolean bl = InputConstants.method_15987((Window)net.minecraft.client.data.models.model.package-info, (int)n2);
                InputConstants.class_306 GameModeCommand = class_3063;
                KeyMapping.method_1416((InputConstants.class_306)GameModeCommand, (boolean)bl);
            }
            return;
        }
        List<KeyMapping> list = CONST_3579;
        iterator = list.iterator();
        while (true) {
            KeyMapping EmoteCommands;
            block8: {
                KeyMapping class_3046;
                block9: {
                    Iterator<KeyMapping> iterator5;
                    Iterator<KeyMapping> iterator6 = iterator;
                    while ((iterator5 = iterator6).hasNext()) {
                        Iterator<KeyMapping> iterator7 = iterator;
                        EmoteCommands = iterator7.next();
                        if (settingArray == null) break block8;
                        KeyMapping GlowstoneFeature = EmoteCommands;
                        if (GlowstoneFeature.method_1415()) {
                            iterator6 = iterator;
                            continue;
                        }
                        break block9;
                    }
                    return;
                }
                EmoteCommands = class_3046;
            }
            IMixinKeyMapping iMixinKeyMapping = (IMixinKeyMapping)EmoteCommands;
            InputConstants.class_306 GameRuleCommand = iMixinKeyMapping.getKey();
            if (settingArray != null) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                InputConstants.class_306 HugeRedMushroomFeature = GameRuleCommand;
                int n3 = HugeRedMushroomFeature.method_1444();
                Window net.minecraft.client.data.models.package-info = MonsterRoomFeature.method_22683();
                if (InputConstants.method_15987((Window)net.minecraft.client.data.models.package-info, (int)n3)) continue;
                boolean bl = 3 ^ 3;
                InputConstants.class_306 class_3067 = GameRuleCommand;
                KeyMapping.method_1416((InputConstants.class_306)class_3067, (boolean)bl);
            }
            if (settingArray == null) return;
        }
    }

    @Subscribe
    private void setEventPayload2(EventPayload2 object) {
        long l = longValue_1 ^ 0x3CAE558CD667L;
        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil = object2;
        Object object2 = object;
        Object object3 = object = serverboundContainerClickPacketUtil;
        ((ServerboundContainerClickPacketUtil)object3).doVoid_977();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ServerboundContainerClickPacketUtil.longValue_1 = VectorUtil.calcUtil3_2(6897165804839470440L, 5638777790979016388L, MethodHandles.lookup().lookupClass()).calcLong_10(149441584767836L);
                        var20 = ServerboundContainerClickPacketUtil.longValue_1 ^ 135283844540427L;
                        ServerboundContainerClickPacketUtil.listOfObject = new Object[154];
                        ServerboundContainerClickPacketUtil.listOfString_2 = new String[154];
                        ServerboundContainerClickPacketUtil.doVoid_978();
                        ServerboundContainerClickPacketUtil.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[13];
                        var16_4 = 0;
                        var15_5 = "\u0012,o\u008dBh\u00bco\u00fc'nBw=\u00d7\u00f5 \u00fd\u00b7m\u00f0F\u0014\u001a\u008c\u000e\u001bu\u00f3v\u0007\u00ef\u00d0\u0011A\u00aa_wZ\u001a\u0089\u00dbs\u00b5u,\u001fu~ \u00e9\u00c0\u009b\u00d8\u00f6==.\u00b0Q\u0098x\r\u00d99a\u00f2\u0087\u009e}'\u00aa\u0085\u00df\u00e2\u008c\u0082\u00cb\u0001\u0087V\u00bbP\u00d7\u001e\u00d0\u0004\u00b5\u001b\u00ce*\u0095\u00b2\u00cf\u007fyU\u0091\u0016\u00fcV\u00d4\u00d2\u00c9r\u00f1*\u0013\u00e5H\u00e5\u000b\u00826\u00df\u001d5f\u00fbr\u0088\u00f3\u008drB]\u009e\u0093\u00e8\u00d0^\u0081\u00db1\u001f\u000e\u0099[\u0016Ig:K\u0085\u00f5\u00fa\u00ceJe\u00e6\u0003'\u00d7(\u0019U\u0018>\u0006\u0094\u00e1tD\u0010J\u00ecqOg\u00a4\u0088\u00a0\u00adL\u0011;\u00eb\u00dcl\u00bd\u0018E\u001e-\u008f\u0001\rL\u00cc\u00f3\u008b\u00fb\u0099\u001e\u0090\nM\u00c8\u0007?\u00faI\u0093kU\u00104\u00bd\u001b\u0006\u00f0i\u00d63\u00b6'[\u00f0\u00f6a\b\u00bc\u0010\u00ef\u00d6\u0086\u00b1\u0010\u0096|\u00d5\u00a6\u00fb6]\u00c2\u00d5\u00c7\r \u0097\u00a5\u008f\u000b\u00d3\n\u00b9\u00bbo\u00cb\u00da\u00c3\u0080\u00ef\u00e17V\u00dd\u001be-,\u00db{L\ty\u00d3\u00b7#\u00c0| \u009ea\u00c2}\t\u001a#\u00db\u00ee\u00b1#\u0098\u0096\u009a_\u00dd|n\u00e3\u00cf\u00b9t\u00f0=\u0007X\u00eb\u00d4\u00a1z2\u00b8\u0010\u0089\u00ac\u00e5\u00d9\u00db6M\u0095\u0018\u00f7\u0000\u00d9\u00f5\u00dfs\u0004";
                        var17_6 = "\u0012,o\u008dBh\u00bco\u00fc'nBw=\u00d7\u00f5 \u00fd\u00b7m\u00f0F\u0014\u001a\u008c\u000e\u001bu\u00f3v\u0007\u00ef\u00d0\u0011A\u00aa_wZ\u001a\u0089\u00dbs\u00b5u,\u001fu~ \u00e9\u00c0\u009b\u00d8\u00f6==.\u00b0Q\u0098x\r\u00d99a\u00f2\u0087\u009e}'\u00aa\u0085\u00df\u00e2\u008c\u0082\u00cb\u0001\u0087V\u00bbP\u00d7\u001e\u00d0\u0004\u00b5\u001b\u00ce*\u0095\u00b2\u00cf\u007fyU\u0091\u0016\u00fcV\u00d4\u00d2\u00c9r\u00f1*\u0013\u00e5H\u00e5\u000b\u00826\u00df\u001d5f\u00fbr\u0088\u00f3\u008drB]\u009e\u0093\u00e8\u00d0^\u0081\u00db1\u001f\u000e\u0099[\u0016Ig:K\u0085\u00f5\u00fa\u00ceJe\u00e6\u0003'\u00d7(\u0019U\u0018>\u0006\u0094\u00e1tD\u0010J\u00ecqOg\u00a4\u0088\u00a0\u00adL\u0011;\u00eb\u00dcl\u00bd\u0018E\u001e-\u008f\u0001\rL\u00cc\u00f3\u008b\u00fb\u0099\u001e\u0090\nM\u00c8\u0007?\u00faI\u0093kU\u00104\u00bd\u001b\u0006\u00f0i\u00d63\u00b6'[\u00f0\u00f6a\b\u00bc\u0010\u00ef\u00d6\u0086\u00b1\u0010\u0096|\u00d5\u00a6\u00fb6]\u00c2\u00d5\u00c7\r \u0097\u00a5\u008f\u000b\u00d3\n\u00b9\u00bbo\u00cb\u00da\u00c3\u0080\u00ef\u00e17V\u00dd\u001be-,\u00db{L\ty\u00d3\u00b7#\u00c0| \u009ea\u00c2}\t\u001a#\u00db\u00ee\u00b1#\u0098\u0096\u009a_\u00dd|n\u00e3\u00cf\u00b9t\u00f0=\u0007X\u00eb\u00d4\u00a1z2\u00b8\u0010\u0089\u00ac\u00e5\u00d9\u00db6M\u0095\u0018\u00f7\u0000\u00d9\u00f5\u00dfs\u0004".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = ServerboundContainerClickPacketUtil.calcString_987(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00f8\u0004o?rVJ\u00c0C_\u008d$y\u0003\u00bc\u00c1\u0010t\u00f9\u00eb\u0083\u00c8m!\u00ab\u00c3|\u00de\u00bd\u0000\u00efo8";
                            var17_6 = "\u00f8\u0004o?rVJ\u00c0C_\u008d$y\u0003\u00bc\u00c1\u0010t\u00f9\u00eb\u0083\u00c8m!\u00ab\u00c3|\u00de\u00bd\u0000\u00efo8".length();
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
                            var18_3[var16_4++] = ServerboundContainerClickPacketUtil.calcString_987(var19_9).intern();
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
                ServerboundContainerClickPacketUtil.listOfString = var18_3;
                ServerboundContainerClickPacketUtil.listOfString_1 = new String[13];
                ServerboundContainerClickPacketUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00a5\u0016\u00ef\u00952\u00f4\u00b3\u00f5+\u00a9\u0001\u00f5\u00f2\u0016@\u00f0\u00e7O\u00a7R\"x\u000bI";
                var5_15 = "\u00a5\u0016\u00ef\u00952\u00f4\u00b3\u00f5+\u00a9\u0001\u00f5\u00f2\u0016@\u00f0\u00e7O\u00a7R\"x\u000bI".length();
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
                    var4_14 = "\u00b4\u00d9\u0014C\u00eaR\u00b7\u00af\u00b7/\u00b0\u0097\u0096\u009d\u00a8\u00a7";
                    var5_15 = "\u00b4\u00d9\u0014C\u00eaR\u00b7\u00af\u00b7/\u00b0\u0097\u0096\u009d\u00a8\u00a7".length();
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
        ServerboundContainerClickPacketUtil.listOfLong = var6_12;
        ServerboundContainerClickPacketUtil.listOfInteger = new Integer[5];
        var22_20 = Globals.Minecraft;
        var25_21 = var22_20.options;
        var28_22 = Globals.Minecraft;
        var31_23 = var28_22.options;
        var34_24 = Globals.Minecraft;
        var37_25 = var34_24.options;
        var40_26 = Globals.Minecraft;
        var43_27 = var40_26.options;
        var46_28 = Globals.Minecraft;
        var49_29 = var46_28.options;
        var52_30 = Globals.Minecraft;
        var55_31 = var52_30.options;
        ServerboundContainerClickPacketUtil.CONST_3579 = List.of(var25_21.keyUp, var31_23.keyDown, var37_25.keyLeft, var43_27.keyRight, var49_29.keyJump, var55_31.keySprint);
        ServerboundContainerClickPacketUtil.listOfString[5] = ";wa\u00a9%cU\u0087\u00d8\u00e0\u00camp\u00f8\u00f1t";
        ServerboundContainerClickPacketUtil.listOfString[8] = "\u00d2\u00ec\u00c8@>\u00e8\u0089\u00e4\u00c0\u009c\u0081j<\u0085G\u008f";
        ServerboundContainerClickPacketUtil.listOfString[10] = "h\u0093+\t\u0096c\u00c4&";
        ServerboundContainerClickPacketUtil.listOfString_2[6] = "java/lang/Void";
        ServerboundContainerClickPacketUtil.listOfString_2[8] = "java/lang/Boolean";
        ServerboundContainerClickPacketUtil.listOfString_2[16] = "java/lang/Integer";
        ServerboundContainerClickPacketUtil.listOfString_2[33] = "java/lang/Float";
        ServerboundContainerClickPacketUtil.listOfString_2[38] = "java/lang/Long";
        ServerboundContainerClickPacketUtil.listOfString_2[45] = "java/lang/Double";
        ServerboundContainerClickPacketUtil.listOfString_2[52] = "java/lang/Byte";
        ServerboundContainerClickPacketUtil.listOfString_2[55] = "java/lang/Short";
    }

    private static IdentifierException calcclass_151_465(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_987(byte[] byArray) {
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

    private static String calcString_988(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6F4;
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
            ServerboundContainerClickPacketUtil.listOfString_1[n2] = ServerboundContainerClickPacketUtil.calcString_987(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1223(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundContainerClickPacketUtil.calcString_988(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1394(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1216(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x56BF;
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
            ServerboundContainerClickPacketUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1217(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundContainerClickPacketUtil.calcInt_1216(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1395(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1218(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 11;
            case 2 -> 27;
            case 3 -> 19;
            case 4 -> 54;
            case 5 -> 38;
            case 6 -> 5;
            case 7 -> 23;
            case 8 -> 24;
            case 9 -> 43;
            case 10 -> 39;
            case 11 -> 42;
            case 12 -> 6;
            case 13 -> 33;
            case 14 -> 62;
            case 15 -> 22;
            case 16 -> 15;
            case 17 -> 7;
            case 18 -> 31;
            case 19 -> 32;
            case 20 -> 48;
            case 21 -> 59;
            case 22 -> 36;
            case 23 -> 8;
            case 24 -> 55;
            case 25 -> 13;
            case 26 -> 14;
            case 27 -> 3;
            case 28 -> 25;
            case 29 -> 35;
            case 30 -> 12;
            case 31 -> 47;
            case 32 -> 50;
            case 33 -> 16;
            case 34 -> 4;
            case 35 -> 29;
            case 36 -> 61;
            case 37 -> 28;
            case 38 -> 17;
            case 39 -> 44;
            case 40 -> 63;
            case 41 -> 45;
            case 42 -> 20;
            case 43 -> 10;
            case 44 -> 51;
            case 45 -> 56;
            case 46 -> 30;
            case 47 -> 60;
            case 48 -> 9;
            case 49 -> 34;
            case 50 -> 41;
            case 51 -> 40;
            case 52 -> 37;
            case 53 -> 18;
            case 54 -> 1;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 26;
            case 58 -> 46;
            case 59 -> 52;
            case 60 -> 49;
            case 61 -> 57;
            case 62 -> 2;
            default -> 0;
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
        ServerboundContainerClickPacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_978() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=R0Opv!H2\u0013jb1Ky\u0002nj7N#Okn\"Ly\u04b8";
        objectArray[1] = "\n\u0013<SKn\u0016\t>\u000fQz\u0006\nu\u001eVi\u0000O(\u0018Mo\f\u000f<S{t\n\r>\u001cWH\u0000\u0015/\u0014W|";
        objectArray[2] = "#LZ7h\n#LMkd\u00059\u0007Mud\u0010>v\u001f,4";
        objectArray[3] = "\u0017\"*zC\u0014\u000b8(&Y\u0000\u001b;c7^\u0013\u001d~>1E\u0015\u0011>*zb\u0004\f$$:V";
        objectArray[4] = "H4\u0017KyRC;\u0006\u0004\u0018\\H0\u0002^";
        objectArray[5] = "=}\u001bT'3=a\u001b\u001f$,%j\u000e\u001f0m3|\u0011T9**f\u0012T=-8j\u001f\u000e=,<!\u001f\u001b8/0n\u001f\u0011z\u00003c\u0010\u00185 9F\u0012\u001c;\u00117{\t\b:\"0c\u0019";
        objectArray[6] = Void.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "~zE0C.uuT\u007f/-{wV0\u0003";
        objectArray[8] = Boolean.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "IV9Y<QW^#\u0016CQFB*";
        objectArray[10] = "pOXkAwlUZ7[c|V\u0011&_kzSKkZooQ\u0011\u03ad";
        objectArray[11] = "\u001e8WO;/\u001e8@\u00137 \u0004s@\r75\u0003\u0002\u0011Top";
        objectArray[12] = "wV4^(2wV#\u0002$=m\u001d#\u001c$(jlwDs";
        objectArray[13] = "RQ\n\u0012\u0013dRQ\u001dN\u001fkH\u001a\u001dP\u001f~OkO\u000bN>";
        objectArray[14] = "\u001chka@\r\u001ch|=L\u0002\u0006#|#L\u0017\u0001R,~\u001d";
        objectArray[15] = ".\u00147[\u0015\u001f.\u0014 \u0007\u0019\u00104_ \u0019\u0019\u00053.qCLC";
        objectArray[16] = Integer.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "E<\u0019\u007fv\u0017Y&\u001b#l\u0003I%P2h\u000bO \n\u007fe\u0012C`\u001b'a\f^=P?a\u0016]!\f:*'\\+\u0010%T\u0003I%\u001b%";
        objectArray[18] = "Sf\u0002W64O|\u0000\u000b, _\u007fK\u001a+3Y:\u0016\u001c05Uz\u0002W\u0001/Iy6\u001c05Uz\u0002";
        objectArray[19] = "G5%{J\u0002[/''P\u0016K,l6T\u001eM)6{Q\u001aX+l\u0125";
        objectArray[20] = "\u0018viZC/1Ou@As+[eC\nb,Hc\u0006Wd7NoFC/\u0010_r\\Mo$\u0001";
        objectArray[21] = "`o0:B\"|u2fX6lvyw\\>js#:Y:\u007fqy\u0239";
        objectArray[22] = "\n\u0012>\bOQ\u0016\b<TUE\u0006\u000bwERV\u0000N<PXJ\u0011N-_MAK%/CSP&\u00017EXH\t\u0001;JX";
        objectArray[23] = "_]?\u0002McCG=^WwSDvOS\u007fUA,\u0002^fY\u0001\u001f@PtQC+";
        objectArray[24] = "Nz\u0011\u001d`5Nz\u0006Al:T1\u0006_l/S@T\u00058k";
        objectArray[25] = "Jr+H~hJr<\u0014rgP9<\nrrWHlV'";
        objectArray[26] = "cVCj]ecVT6Qjy\u001dT(Q\u007f~l\u0004r\u00079)P[%C\u007fR\u0000\u0007r";
        objectArray[27] = "W8K`@%I0Q/\"9N-";
        objectArray[28] = "v)\u0001\\.%j3\u0003\u000041z0H\u001109|5\u0012\\= pu\u0007\u0011?5j(\t\u0000/~z7\u000f\u00172$7\u0012+\u001b$9w\u0010\u0003\u000b\u00111i+\u000f\u001c;";
        objectArray[29] = "^.V`N\u0012@&L/)\u0013Q=Au\u000f\u0015";
        objectArray[30] = "aidE\u0001Iais\u0019\rF{\"s\u0007\rS|S#][\u0015";
        objectArray[31] = "&\u0011-\u0007o\u0000&\u0011:[c\u000f<Z:Ec\u001a;+h\u00196X";
        objectArray[32] = "E.S\u000fB|N!B@*|@.Q";
        objectArray[33] = Float.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[33] = "java/lang/Float";
        objectArray[34] = ")av54w\u0000Xj/6+\u001aLz,}:\u001d_|i <\u0006Yp)4w!Hm3:7\u0015\u0016";
        objectArray[35] = "KaYC[\u0011W{[\u001fA\u0005Gx\u0010\u000eF\u0016A=M\b]\u0010M}YCg\u0011H\u007fm\b]\u0010M}Y";
        objectArray[36] = "c*\u0011~^.\u007f0\u0013\"D:o3X3@2i6\u0002~M+ev\u00105M/y*\u0013~A4h-\u001a5\u0002\u0016c<\u0003<I\u0018m,\u00137C)u";
        objectArray[37] = "$8\u0006QNs/7\u0017\u001e3f=-\u0015]";
        objectArray[38] = Long.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[38] = "java/lang/Long";
        objectArray[39] = ".0<F\u0005d2*>\u001a\u001fp\")u\u000b\u0018c$l(\r\u0003e(,<F9d, >\u001a$t562\u0006\u0010";
        objectArray[40] = "\u001f\u001c+%R\u007f\u0003\u0006)yHk\u0013\u0005bhLc\u0015\u00008%Az\u0019@*nA~\u0005\u001c)%Me\u0014\u001b n\u000eG\u001f\n9gE";
        objectArray[41] = "a$SY(RH\u001dOC*\u000eR\t_@a\u001fU\u001aY\u0005<\u0019N\u001cUE(Ri\rH_&\u0012]S";
        objectArray[42] = "Z_\u001b\u001ck\u0003FE\u0019@q\u0017VFRQv\u0004P\u0003\u001f]t\u001bTC\u0018\u001cx\u0004RX\u0011Ww\u0002\u001b~\b@p\u0018Rn\u001dBm\u0003GH";
        objectArray[43] = "\u0016\u007f\rteu\u001dp\u001c;\u0018m\u000ew\u0015r";
        objectArray[44] = "1ge3z\b-}go`\u001c=~,~d\u0014;{v3a\u0010.y,\u0161";
        objectArray[45] = Double.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[45] = "java/lang/Double";
        objectArray[46] = "]\u00131S\u00018]\u0013&\u000f\r7GX&\u0011\r\"@)wEXi\u0017\u0015)\u001c\u001f\"lD}IU";
        objectArray[47] = "E5YfX\fE5N:T\u0003_~N$T\u0016X\u000f\u001b{\u0001";
        objectArray[48] = "F\u000b\u001fB\u0013#Z\u0011\u001d\u001e\t7J\u0012V\u000f\r?L\u0017\fB\u0000&@W\u000b\u0015\u0012\"L\u0014V%23[\u000f\u001d\u001e2\"H\r\u001d";
        objectArray[49] = "Zb\u007fZ\"tZbh\u0006.{@)h\u0018.nGX9L~.";
        objectArray[50] = "0/uW%L,5w\u000b?X<6<\u001a;P:3fW6I6s@\f$Q:/Z\u00184R\u001e\r[";
        objectArray[51] = "Nx!;eKNx6giDT36yiQSBf$=";
        objectArray[52] = Byte.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[52] = "java/lang/Byte";
        objectArray[53] = "a+.*:\fa+9v6\u0003{`9h6\u0016|\u0011k3n\\";
        objectArray[54] = "#LvuI^#La)EQ9\u0007a7ED>v4c\u0012\u0005";
        objectArray[55] = Short.TYPE;
        ServerboundContainerClickPacketUtil.listOfString_2[55] = "java/lang/Short";
        objectArray[56] = "*\u0003\u0005\u0018AN*\u0003\u0012DMA0H\u0012ZMT79@\u0006\u0015\u0014|";
        objectArray[57] = "~\b.lQ\f~\b90]\u0003dC9.]\u0016c2ku\rV";
        objectArray[58] = "/OavxC/Ov*tL5\u0004v4tY2u$o&\u001f";
        objectArray[59] = "\"!8W\u0011Z\"!/\u000b\u001dU8j/\u0015\u001d@?\u001b\u007fMD\n";
        objectArray[60] = "n\re};\u0001r\u0017g!!\u0015b\u0014,0%\u001dd\u0011v} \u0019q\u0013,\u026d";
        objectArray[61] = "\u0016@{\u0017G8\u0016@lKK7\f\u000blUK\"\u000bz<\r\u0018";
        objectArray[62] = "Yh\u0001j\u000f\u0003Yh\u00166\u0003\fC#\u0016(\u0003\u0019DRAwU";
        objectArray[63] = "E\\1\f~\u0016\u0007\u0007>_B\b\u0014S*_\u0015YH\u0007t3s\u000f\u000eD~X-\tLR";
        objectArray[64] = "\u001bsPoaL\u0010&TT\u027f'S.\u000f*(\u0018@ ]";
        objectArray[65] = "CeYm\u007f\r\u0007wD>E[\u0015`x!/i\u0014p_=#]\u0002\fX2!\u0002G<Ga%Ty0CfzTG1C282";
        objectArray[66] = "\u001d^\u0001-DQ\u0004\u0002@/-%\"c4W`&9=\u0001qU_\f\f\u0018-\u0014]";
        objectArray[67] = "e\u001aT`!\u001c{\u0000\u001ffBIj\u001blm3&fZVj{\u001a=\u0018\u0016=B";
        objectArray[68] = "\u001d\"\u0015_6\u0004Y0\b\f\fTJ71\u0007hFJKTPuA\u001a0\u0010\b~W'";
        objectArray[69] = "\tt\u0003T.+C<\u0012OJ+[c\u0017[.@\u000eeF\t,~\u000fe\u0012KJ";
        objectArray[70] = "\u001e\bg?om\u0001\n}&\u0013:\u0000Zc:Dm[\u00067k\u0013+^Wn**4\\Mw";
        objectArray[71] = "Q~]CHW_vX\u001e3RG+B-\b\t\u001cs:C\u000bAL<KBVRL*:";
        objectArray[72] = "tu`R\u000f\u0014}|j_f\u001dplq\b\n/&.(SVxwz`\u0003\u0001\tl`!\u0006f";
        objectArray[73] = "t\u0007\u001aP:\u0010z\t\u0012\u001eA\u0018r\u0016 \u0006*\u0014r\u0016x_z\u0006a\u0012\u001d\u000eq\u0017zj";
        objectArray[74] = "bPNo@\u0017 \u000bA<|\u0002?NQ7\u00100h\u000e\u0001jLgl\u000bA;\u0007\f1I\\*|";
        objectArray[75] = "\u0005w\u0001?\t\u0019\u000b\u007f\u0004br\u001c\u0013\"\u001eQIGHwf?IN\u0004&\fk\u0000O\u000b+f";
        objectArray[76] = "\u0005qHFrl\u000e$L}\u0101\u0007M,\u0017\u0003;8^\"E";
        objectArray[77] = "t\fZ0\u001bMj\u000b\u00181 Ig\u001fB'w\u001e6L\u0019K@G=\u0014H-MF}\u0012";
        objectArray[78] = "`?`w#a?x4h\u0012w:d;g{{\u0003j;w\u007f\u001dc:/aiv>x2p\u0012";
        objectArray[79] = "D\u0011N6!\u0013I\u001fK;GCZMU.;E\\ L.;RCX]-7\u0019&";
        objectArray[80] = "\u001fN2)\u000f\t\u001f\u00030e\u0002xH\u0012=?\u0004/\u001bOjjTx\u001fJ\"2\u000bEH\u001350\u0016";
        objectArray[81] = "HW\u0018`\u001a\u0013W\u0006Z2}_4\u0017\u001a0M\u0002\u0004\u000b]>\u0007sH\u0016\u0006a\fCTQ\b+}";
        objectArray[82] = "\u0013U}:c'VW{o3\u001cO\u0004g6=p}V%ie\u001c\u0013P =gz\u0013\u0010g'f\u001c";
        objectArray[83] = "l*\u0004OOB2{\u0000O&\u0006ogvG@\u0016o\u007fYCJ}<\"ME]\u0016a`PT&Ab!\u0002H\u0018@bu@.";
        objectArray[84] = "\u0000`lX\u0004YF k\f?\f\u0012li\u0006S>B*6Q\u0000iO+x\u001fG\f\u001e i\u0004?U\u001f*6\u0007\u0001T\u001f~ta";
        objectArray[85] = "\\.f<I:\u0004* $[^\u01e6\u0010elG5\u001e{8.Z$";
        objectArray[86] = "\u007fm4uF#t80N\u03c8H70k0\u000fw$>9";
        objectArray[87] = "?g3)\u0019&}<<z%3by,qI\u00012;v*%h6u'mN5th6\u0016";
        objectArray[88] = "\u0015!6\u0005kRW#?M[HP\r+\r'X+~w\u00050R@#5\u0018!)";
        objectArray[89] = "\\\n<1U3\u001eQ3bi&\u0001\u0014#i\u0005\u0014VSx4PC\u0012\u0003r2\u0005(\u0012\u0013-ji";
        objectArray[90] = "eLHE\u0018\u0005{K\nD#\u0001v_PRtV&\n\u000f>C\u000f,TZXN\u000elR";
        objectArray[91] = "3]e/Nrl\u001a10\u007fpg\u0005'?8`\u000e_c\"\u0014ue\u0002!?\u0005\u000e3]e/Nrl\u001a10\u007f";
        objectArray[92] = "~|(rLx>*1r=)uK+dL%tH7w\\.rr)b=v7c$vV+u~5\r";
        objectArray[93] = "gcBxL4ikG%71q6]\u0016\fj*o%x\r=-\"K{J;/#%";
        objectArray[94] = "\u001f\u0010m?};KYl0pQHJ9+p\u0006\u001b\u001bmp\"Q\u001f\u0010m?};KYl0p";
        objectArray[95] = "\rN9;Kd\u0006\u001b=\u0000\u0566\u000fE\u0013f~\u00020V\u001d4";
        objectArray[96] = "*g\u0010#7*qa\u0006{\"\u0012}=\u000fy5E,cS%Y+(.\\sap.8\u0004f";
        objectArray[97] = "\u000b/mT+;Wj-\u0012h\u0007W}/\t0ke*nRf92rb\b&a\u0003\u007fl\r+\u0007";
        objectArray[98] = "|k\u0017\u0016\u001a36#\u0006\r~#*f2\u0019\u0002%=|6\u001d\u001a%*\u001aSJ\u0007\"za\u0017\u0012\f4G&\bNA>y'\b\u001a\u0003X";
        objectArray[99] = "\u000b\r\u007f0.\fI\u000fvx\u001e\u000fR\bc@%IL\u0016:;a\u0011G\u0000\u0007";
        objectArray[100] = "\u0013z\u0004`@\t\u0012f\u0006p9t3\\/Ucs;\u0003\u0015cEH\u00078\u0014\u007fGX";
        objectArray[101] = "A<w\u0013gENrp\u0006X\u001d\u001d?/\u00054/JyqRcx\u0014</Rh\u0002\u0002z*\u0018X";
        objectArray[102] = "c/y'\u0010\u0013hz}\u001c\u0297xn~##NFo~wa(";
        objectArray[103] = "\u0005N\u0016%N\u0010GL\u001fm~\u0002WCnn@\u0012A\u0012\u0015*\u0018\u0019W/Pl\u000e\u0000@D\r.\u0013\u0011;";
        objectArray[104] = "8E\f\u000e}94\u001b^\t@%9E\u000b\f\u001e\"9_\u000fp&%`\u001e_\u001f1%,\u001ab";
        objectArray[105] = "\u0007b94+P\\ yc\u0012\t\u000b# 9~;_c|b\u0012\u0006\f.,9c\u001d\u0016o)^";
        objectArray[106] = ")icQ$I6kyHX\u001e7;gT\u000fIlg3\u0001X\u000fi6jDa\u0010k,s";
        objectArray[107] = "\u000eN\u0017'\tXL\u0015\u0018t5MSP\b\u007fY\u007f\u0004\u0017S!\n(@GY$YC@W\u0006|5";
        objectArray[108] = "=b\u0001XY,67\u0005c\u04daGu?^\u001d\u0010xf1\f";
        objectArray[109] = "\u0017<\u0014+MU\u001ci\u0010\u0010\u046f>Ag\u001ab\u0018[HjMa";
        objectArray[110] = "0_(\u0019B\b;\n,\"\u0560c?\u000f0RJ\u0018}\r9\u001a";
        objectArray[111] = "`a\rq\u0001)k4\tJ\u019bB3a\f;_s>o\t6";
        objectArray[112] = "\ra8\u000b\u000fa\u00064<0^\n\u0005)9RNg^6fI73E1:IZhZn!0";
        objectArray[113] = "x{\u001c\u0012-': \u0013A\u00119)t\u0007AFjy&]-/n8r\u0018Fr,%c";
        objectArray[114] = "V\u0018\u001c0\u0000\u0007YV\u001b%?T\u0006\n@-h\u0003X]\u0018A\u000fX\u0018X\u00181M\u0003\u0017\u000b";
        objectArray[115] = ".i3\u001dw>l2<NK+sw,E'\u0019#;s\u0018K0u:pN 0ee(\"5%/7 I55poL\u001e+t!mr\u001f+ c\u000b";
        objectArray[116] = "q\u0015Y]+\u001ep\t[MRBf\u0000DA;A\u001c\u0006OV>Bm\u001dU\u0017;%";
        objectArray[117] = ";to*.\n0!k\u0011\u04a5as5}m,\u0013z{mv";
        objectArray[118] = ",\u000e\u001f\u0001+w=\r\u0013JNi\"\u0017\u001fqu16\u001d^\n1i=\u000bc";
        objectArray[119] = "\u0006SB@\u0002\\\r\u0006F{\u016d7N\u000e\u001d\u0005K\b]\u0000O";
        objectArray[120] = "\u001e\u0006J4\t<\u0003NLke!\bXT \u00196\u001flX'\u0019:\u0003XN[\u001e5\u0001\u0007\u000bk\u0001f\u0005Q5g\u0005aZQ\u000bf\u00055\u00187";
        objectArray[121] = "$\n`xU7:\r\"yn37\u0019xo9dfH-\u0003\u000e=m\u0012re\u0003<-\u0014";
        objectArray[122] = "2*\\3b\u0010#)Px\u0007\b88f.w\u0014Q}\u00193l\u0013: [.}h";
        objectArray[123] = "\u001f0)agR\u0010~.tX\u0001O\"u|\u000fV\u0011r,\u0010aP\u0010rm,=\u0015P4.";
        objectArray[124] = "\u001eP8=\u00049\u0015\u0005<\u0006\u03d9R\u001eP8=\u00049\u0015\u0005<";
        objectArray[125] = "{EFJvNeB\u0004KMJhV^]\u001a\u001d9\u000b\u00031-D2]TW Er[";
        objectArray[126] = "=Y\u0019J\bP0XYLfS0EBK\nad\u0005\u001b\u0012fW`@H\u0015Z\f\"\u0000\u001f,X\u000f-RYG\u0005M0C\"\u0010\u0006\fb_\u001c\u0011\u0006X 9";
        objectArray[127] = " 8\u0006N\u00000,fTI=<,;\u0015]z,E9\u0006\r\u0001\u007f*.\u0006A\u0005B 8\u0006N\u00000,fTI=";
        objectArray[128] = "O\u0004\u001cxt,Q\u0003^yO(\\\u0017\u0004o\u0018\u007f\rK\\\u0003/&\u0006\u001c\u000ee\"'F\u001a";
        objectArray[129] = "7$R97k)#\u00108\fo$7J.[8tc\u0015Bla~<@$a`>:";
        objectArray[130] = "$\u000fW3\u001dx6\f\u0012n'p!\bQ=Ag\u0000\u0013N=bz8\u0016J+'b,\u0000WjUkb\u0010LP";
        objectArray[131] = "`!\u001cTA\u0018kt\u0018o\u0159s+!\u0019QAK,}\u0013T";
        objectArray[132] = "\u001a\u0003J[Y\u0012\u0011VN`\u0273yR^\u0015\u001e\u0010FAPG";
        objectArray[133] = "8\u0017P \u0005\u001d5\u0019U-cK4&\no\u001aVg]N7\u0011@Z\u001d\u000f(\u0019\u0011!YW#\u000f,a\u0018H+^W%@C=c\u0017d_Kl\u0018S<T]QX\u0012#\\\f*\u001cJ(J1j]U \u001bJ.\u0005^6&S`\u0002]<\u0017^n\u0007PZ";
        objectArray[134] = "zQ@*N2}\u0011O&BI&\u0002L$F%\u0014U\r\u007f\u001eqCQ\t4J2(\fK)[I";
        objectArray[135] = "F\u00021\u0001g\u0005FBv\u001bfc\u001aVv\n=\u000f(\u00003WeX\u007f\u00023\u00183\u0000BUj\u000f1\u001d\u007f\u00053\u001a1\u0018\u0014Xq\u0007 c";
        objectArray[136] = "B\u0007S_'\u0007\u0000\\\\\f\u001b\u0019\u0013\bH\fLLCY\u0010`d\u0007\u0017\\\u0017P\"G\u0010\b";
        objectArray[137] = "zh\u0007yr\u001783\b*N\u0002'v\u0018!\"0p1C\u007f~g4aIz\"\f4q\u0016\"N";
        objectArray[138] = "v\u000f4p5\u0010yA3e\nC&\u001dhm]\u0014yA4\u0001xS;\u000b7kfTy\n";
        objectArray[139] = "\u0005LO\u0018-yW\u001c\u0014\n_\u04e9:\u0010\u0012\n!k_A\u0019\u001b:\u0013\u0006@\u0013D9-\u0007@G\u0006_";
        objectArray[140] = "tj\u0013mvp\u007f?\u0017V\u0218\u001b.9\u0013o2#7&\ng";
        objectArray[141] = ";c\u0006\u001b\f&y8\tH03f}\u0019C\\\u000110D\u001c\fV58\tOK=hz\u0014^0";
        objectArray[142] = "E\u007fz[@\rG}'Dx\u00bc)~x[HI\u0019a+_\u001ew";
        objectArray[143] = "E\nzh\u0000L\u001b\f8~0B\u0019\u001fau\\pK]8+0M\u001e\u0012muAV\u0004Sh\u0012\t\u001b\u0012\u000f8)L\u0019\u0014Zh\u0012";
        objectArray[144] = "Jv\u0007\u000e\u0004TJdCOdXC`\u001b\u0013\bj\u0017!JD[=Jc\u001bDTG\\%\u001e\u000edWDm\u0017\u0013\u0015L^,\u0012tZ\u0004^w\u0000\u001f\u0007FCf{";
        objectArray[145] = "th\u0004lc\u007f\u007f=\u0000W\u0515\u00144i\u0003n z:a\u00063[*|)\u000f,0w>4\u001eW";
        objectArray[146] = "UbEnK]^7AU\u03986ZjU>\b]\u0007(H/s\b]#N.\u0018U\u001f>_U";
        objectArray[147] = "KbR2DM\tzF.\"\u010b6`A7\u0012S\u0006|\u00069X\"Ja]fS\u0012V&S,\"";
        objectArray[148] = "\u001f1\u007f]^p\u00119z\u0000%u\td`3\u001e.R?\u0018]\u001elPo \u0006\u0018z\bz\u0018";
        objectArray[149] = "9agWTg8j1\r3d<\u0010;I\u000bph-4\u0007\fe";
        objectArray[150] = "S\u0003\u001d{8i^\u0002]}Vj^\u001fFz:X\n_\u001f V1\n\u0013Mf=lH\u000e\\\u001d";
        objectArray[151] = "6\u0001TF:w=TP}\u01c5\u001c~\\\u000b\u0003s#mRY";
        objectArray[152] = "YW|\u0005<[\u0007Q>\u0013\fU\u0005Bg\u0018`gW\u00036B\f_\u0012O8\u001ej_\u0003\u0002y\u007f0PR\u0001aA1P\u0006C\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[153] = "\f\u0010o05!\u0004\u0006dwG5\u0010\nYd=$\u0010\fYu.&\u0010vrf %\fF209%}";
    }

    private static Class calcClass_877(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundContainerClickPacketUtil.calcInt_1218(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundContainerClickPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2631(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2632(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2633(long l, long l2) {
        int n = ServerboundContainerClickPacketUtil.calcInt_1218(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundContainerClickPacketUtil.calcClass_877(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundContainerClickPacketUtil.calcClass_877(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundContainerClickPacketUtil.calcField_2631(clazz3, string2, clazz2)) != null) {
                    ServerboundContainerClickPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundContainerClickPacketUtil.calcField_2632(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundContainerClickPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundContainerClickPacketUtil.calcClass_877(323703121723753L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2631(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2632(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2633(long l, long l2) {
        int n = ServerboundContainerClickPacketUtil.calcInt_1218(l, l2);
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
                clazz3 = ServerboundContainerClickPacketUtil.calcClass_877(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundContainerClickPacketUtil.calcClass_877(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundContainerClickPacketUtil.calcMethod_2631(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundContainerClickPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundContainerClickPacketUtil.calcClass_877(323703121723753L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundContainerClickPacketUtil.calcMethod_2632(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundContainerClickPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundContainerClickPacketUtil.calcClass_877(323703121723753L, 0L);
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

    private static MethodHandle calcMethodHandle_877(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == 'K' || c == '\u00d5' || c == '\u00a3') {
                field = ServerboundContainerClickPacketUtil.calcField_2633(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundContainerClickPacketUtil.calcMethod_2633(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1224(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundContainerClickPacketUtil.calcMethodHandle_877(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1396(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundContainerClickPacketUtil.class, "calcObject_1223", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundContainerClickPacketUtil.class, "calcInt_1217", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundContainerClickPacketUtil.class, "calcObject_1224", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

