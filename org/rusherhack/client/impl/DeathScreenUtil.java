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
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import org.rusherhack.client.BlockPosUtil;
import org.rusherhack.client.CipherUtil4;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventItemStackLivingEntity;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class DeathScreenUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final Queue<Pair<Player, Projectile>> queue;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
    private final BooleanSetting booleanSetting_11;
    private final Set<Player> set;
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
    private void setEventEntityAdd(EventEntity$Add eventEntity$Add) {
        block13: {
            int n;
            ThrownEnderpearl class_16842;
            DeathScreenUtil deathScreenUtil;
            int[] nArray;
            block16: {
                Object object;
                block15: {
                    Object object2;
                    Object object3;
                    block14: {
                        boolean bl;
                        block7: {
                            block8: {
                                long l;
                                block12: {
                                    block11: {
                                        DeathScreenUtil deathScreenUtil2;
                                        boolean bl2;
                                        block9: {
                                            block10: {
                                                l = longValue ^ 0x68539E6F6443L;
                                                nArray = AutoTotem.getIntArray_18();
                                                deathScreenUtil = object3;
                                                bl = (Boolean)deathScreenUtil.booleanSetting_2.getValue();
                                                if (nArray != null) break block7;
                                                if (!bl) break block8;
                                                bl = Globals.Minecraft.screen instanceof DeathScreen;
                                                if (nArray != null) break block7;
                                                if (bl) break block8;
                                                EventEntity$Add eventEntity$Add2 = eventEntity$Add;
                                                object3 = ((EventEntity)eventEntity$Add2).getEntity();
                                                bl = object3 instanceof Player;
                                                if (nArray != null) break block7;
                                                if (!bl) break block8;
                                                class_16842 = (Player)object3;
                                                bl = class_16842 instanceof LocalPlayer;
                                                if (nArray != null) break block7;
                                                if (bl) break block8;
                                                bl = class_16842 instanceof MobEffectInstanceUtil;
                                                if (nArray != null) break block7;
                                                if (bl) break block8;
                                                bl2 = (Boolean)deathScreenUtil.booleanSetting_7.getValue();
                                                if (nArray != null) break block9;
                                                if (!bl2) break block10;
                                                ThrownEnderpearl class_16843 = class_16842;
                                                IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
                                                bl = iRelationManager.isFriend((Entity)class_16843);
                                                if (nArray != null) break block7;
                                                if (bl) break block8;
                                            }
                                            deathScreenUtil2 = deathScreenUtil;
                                            if (nArray != null) break block11;
                                            bl2 = (Boolean)deathScreenUtil2.booleanSetting_8.getValue();
                                        }
                                        if (!bl2) break block12;
                                        deathScreenUtil2 = deathScreenUtil;
                                    }
                                    deathScreenUtil2.boolValue = 3 & 5;
                                }
                                ThrownEnderpearl class_16844 = class_16842;
                                long cfr_ignored_1 = 0x5F89FDA4A538F4D8L ^ l;
                                object3 = ((Player)class_16844).method_5476().getString() + " just entered visual range";
                                ThrownEnderpearl class_16845 = class_16842;
                                deathScreenUtil.sendNotification(NotificationType.WARNING, (String)object3, ((Entity)class_16845).method_5628());
                            }
                            bl = (Boolean)deathScreenUtil.booleanSetting_1.getValue();
                        }
                        if (!bl) break block13;
                        EventEntity$Add eventEntity$Add3 = eventEntity$Add;
                        object3 = ((EventEntity)eventEntity$Add3).getEntity();
                        object2 = object3;
                        if (nArray != null) break block14;
                        if (!(object2 instanceof ThrownEnderpearl)) break block13;
                        object2 = object3;
                    }
                    ThrownEnderpearl class_16846 = class_16842 = (ThrownEnderpearl)object2;
                    object3 = BlockPosUtil.calcclass_1657((Entity)class_16846);
                    object = object3;
                    if (nArray != null) break block15;
                    if (object == null) break block13;
                    object = object3;
                }
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Object object4 = object;
                n = ((Entity)object4).equals((Object)class_7462);
                if (nArray != null) break block16;
                if (n != 0) break block13;
                DeathScreenUtil deathScreenUtil3 = object3;
                ThrownEnderpearl class_16847 = class_16842;
                double d = ((Entity)deathScreenUtil3).method_33571().method_1022(((Entity)class_16847).method_73189()) - 2.0;
                n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            }
            if (nArray == null && n < 0) {
                n = deathScreenUtil.queue.add(new Pair<DeathScreenUtil, ThrownEnderpearl>((DeathScreenUtil)object3, class_16842)) ? 1 : 0;
            }
        }
    }

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove object) {
        block3: {
            Object object2;
            long l;
            block8: {
                boolean bl;
                block7: {
                    int[] nArray;
                    block6: {
                        block5: {
                            Entity class_12972;
                            Object object3;
                            block4: {
                                boolean bl2;
                                block2: {
                                    l = longValue ^ 0x192A211E7183L;
                                    nArray = AutoTotem.getIntArray_18();
                                    DeathScreenUtil deathScreenUtil = object3;
                                    object3 = object;
                                    object = deathScreenUtil;
                                    bl2 = (Boolean)((DeathScreenUtil)object).booleanSetting_2.getValue();
                                    if (nArray != null) break block2;
                                    if (!bl2) break block3;
                                    bl2 = Globals.Minecraft.screen instanceof DeathScreen;
                                }
                                if (bl2) break block3;
                                Object object4 = object3;
                                class_12972 = object2 = ((EventEntity)object4).getEntity();
                                if (nArray != null) break block4;
                                if (!(class_12972 instanceof Player)) break block3;
                                class_12972 = object2;
                            }
                            object3 = (Player)class_12972;
                            bl = object3 instanceof LocalPlayer;
                            if (nArray != null) break block5;
                            if (bl) break block3;
                            bl = object3 instanceof MobEffectInstanceUtil;
                        }
                        if (nArray != null) break block6;
                        if (bl) break block3;
                        bl = (Boolean)((DeathScreenUtil)object).booleanSetting_7.getValue();
                    }
                    if (nArray != null) break block7;
                    if (!bl) break block8;
                    Object object5 = object3;
                    IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
                    bl = iRelationManager.isFriend((Entity)object5);
                }
                if (bl) break block3;
            }
            Object object6 = object3;
            long cfr_ignored_0 = 0x6E4A29917AD87EEAL ^ l;
            object2 = ((Player)object6).method_5476().getString() + " just left visual range";
            Object object7 = object3;
            ((Module)object).sendNotification(NotificationType.INFO, (String)object2, ((Entity)object7).method_5628());
        }
    }

    @Subscribe
    private void setEventItemStackLivingEntity(EventItemStackLivingEntity eventItemStackLivingEntity) {
        EventItemStackLivingEntity eventItemStackLivingEntity2;
        DeathScreenUtil deathScreenUtil;
        int[] nArray;
        long l;
        block10: {
            block11: {
                block8: {
                    boolean bl;
                    block9: {
                        block7: {
                            l = longValue ^ 0x6DE71F524E7FL;
                            nArray = AutoTotem.getIntArray_18();
                            deathScreenUtil = class_17992;
                            bl = (Boolean)deathScreenUtil.booleanSetting_4.getValue();
                            if (nArray != null) break block7;
                            if (!bl) break block8;
                            bl = (Boolean)deathScreenUtil.booleanSetting.getValue();
                        }
                        if (nArray != null) break block9;
                        if (!bl) break block8;
                        eventItemStackLivingEntity2 = eventItemStackLivingEntity;
                        if (nArray != null) break block10;
                        EventItemStackLivingEntity eventItemStackLivingEntity3 = eventItemStackLivingEntity2;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        LivingEntity class_13092 = eventItemStackLivingEntity3.getclass_1309();
                        bl = ((Entity)class_13092).equals((Object)class_7462);
                    }
                    if (!bl) break block11;
                }
                return;
            }
            eventItemStackLivingEntity2 = eventItemStackLivingEntity;
        }
        EventItemStackLivingEntity eventItemStackLivingEntity4 = eventItemStackLivingEntity2;
        ItemStack class_17992 = eventItemStackLivingEntity4.getclass_1799();
        Object object = class_17992;
        DataComponentType class_93312 = DataComponents.POTION_CONTENTS;
        if (nArray == null) {
            ItemStack class_17993 = object;
            DataComponentType class_93313 = class_93312;
            if (!((DataComponentHolder)class_17993).method_57826(class_93313)) {
                return;
            }
            object = class_17992;
            class_93312 = DataComponents.POTION_CONTENTS;
        }
        DataComponentType class_93314 = class_93312;
        ItemStack class_17994 = object;
        PotionContents class_18442 = (PotionContents)((DataComponentHolder)class_17994).method_58694(class_93314);
        for (Object object2 : class_18442.method_57397()) {
            MobEffectInstance class_12932;
            while ((class_12932 = (MobEffectInstance)object2).method_5579() == MobEffects.STRENGTH) {
                object2 = deathScreenUtil;
                if (nArray != null) continue;
                EventItemStackLivingEntity eventItemStackLivingEntity5 = eventItemStackLivingEntity;
                LivingEntity class_13093 = eventItemStackLivingEntity5.getclass_1309();
                long cfr_ignored_0 = 0x3517F5353BC675E4L ^ l;
                ((Module)object2).sendNotification(NotificationType.WARNING, ((Entity)class_13093).method_5476().getString() + " just drank a strength potion!");
                return;
            }
        }
    }

    public DeathScreenUtil() {
        long l = longValue ^ 0x3B46EA02DE15L;
        long cfr_ignored_0 = 0x36FB71DE4CFCF2FBL ^ l;
        long cfr_ignored_1 = 0x5F7AB9576341F46CL ^ l;
        super("PvpInfo", "Sends you messages with info relating to pvp", ModuleCategory.COMBAT);
        DeathScreenUtil deathScreenUtil = this;
        long cfr_ignored_2 = 0x68616F6617C0143BL ^ l;
        this.booleanSetting_4 = new BooleanSetting("Potions", (4 ^ 5) != 0);
        DeathScreenUtil deathScreenUtil2 = this;
        long cfr_ignored_3 = 0x363A401E01F34A01L ^ l;
        deathScreenUtil.booleanSetting = new BooleanSetting("StrengthDetect", 5 >> 2);
        DeathScreenUtil deathScreenUtil3 = this;
        long cfr_ignored_4 = 0x5CEED67EFDED0598L ^ l;
        this.booleanSetting_5 = new BooleanSetting("SelfRunOut", 3 >> 2);
        DeathScreenUtil deathScreenUtil4 = this;
        long cfr_ignored_5 = 0x1C12DEFBAC78DEEDL ^ l;
        this.booleanSetting_6 = new BooleanSetting("Strength", (3 & 5) != 0);
        DeathScreenUtil deathScreenUtil5 = this;
        long cfr_ignored_6 = 0x102872654257C71BL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Absorption", 3 >> 1);
        DeathScreenUtil deathScreenUtil6 = this;
        long cfr_ignored_7 = 0x564DC51F53581D4EL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Pearls", (4 ^ 5) != 0);
        DeathScreenUtil deathScreenUtil7 = this;
        long cfr_ignored_8 = 0x27B59C5131397E8DL ^ l;
        this.booleanSetting_2 = new BooleanSetting("VisualRange", (3 & 4) != 0);
        DeathScreenUtil deathScreenUtil8 = this;
        long cfr_ignored_9 = 0x7376F332F82E1963L ^ l;
        this.booleanSetting_8 = new BooleanSetting("Sound", (2 & 5) != 0);
        DeathScreenUtil deathScreenUtil9 = this;
        long cfr_ignored_10 = 0x99A3B564FEB1394L ^ l;
        this.booleanSetting_7 = new BooleanSetting("IgnoreFriends", 5 >> 3);
        DeathScreenUtil deathScreenUtil10 = this;
        long cfr_ignored_11 = 0x79A16EBF1AB20A68L ^ l;
        this.booleanSetting_9 = new BooleanSetting("TotemPops", 3 >> 1);
        DeathScreenUtil deathScreenUtil11 = this;
        long cfr_ignored_12 = 0x68733945B93A9932L ^ l;
        this.booleanSetting_11 = new BooleanSetting("SelfPops", 3 >> 1);
        DeathScreenUtil deathScreenUtil12 = this;
        long cfr_ignored_13 = 0x1A0320EBD6519531L ^ l;
        this.booleanSetting_10 = new BooleanSetting("32k Detect", (3 ^ 3) != 0);
        DeathScreenUtil deathScreenUtil13 = this;
        this.set = Collections.newSetFromMap(new WeakHashMap());
        DeathScreenUtil deathScreenUtil14 = this;
        this.queue = new ConcurrentLinkedQueue<Pair<Player, Projectile>>();
        this.boolValue = 3 ^ 3;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = this.booleanSetting;
        settingArray[5 >> 2] = this.booleanSetting_5;
        this.booleanSetting_4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = this.booleanSetting_6;
        settingArray2[4 ^ 5] = this.booleanSetting_3;
        this.booleanSetting_5.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 & 4] = this.booleanSetting_8;
        settingArray3[2 ^ 3] = this.booleanSetting_7;
        this.booleanSetting_2.addSubSettings(settingArray3);
        long cfr_ignored_14 = 0x67D4E6F32023300L ^ l;
        Setting[] settingArray4 = new Setting[6];
        settingArray4[3 & 4] = this.booleanSetting_4;
        settingArray4[3 >> 1] = this.booleanSetting_1;
        settingArray4[2] = this.booleanSetting_2;
        settingArray4[3] = this.booleanSetting_9;
        settingArray4[4] = this.booleanSetting_11;
        settingArray4[5] = this.booleanSetting_10;
        this.registerSettings(settingArray4);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPlayer(EventPlayer var1_1) {
        block10: {
            block11: {
                block9: {
                    var2_2 = DeathScreenUtil.longValue ^ 96980348804638L;
                    v0 = this;
                    this = var1_1;
                    var1_1 = v0;
                    var7_3 = this;
                    this = ((EventPlayer)var7_3).getclass_1657();
                    var4_4 = AutoTotem.getIntArray_18();
                    var11_5 = this;
                    var10_6 = CipherUtil4.CONST_4152;
                    var5_7 = var10_6.calcInt_1392((Entity)var11_5);
                    3748616389953924312L ^ var2_2;
                    var6_8 = "totem" + (var5_7 > (2 ^ 3) ? "s" : "");
                    var14_9 = Globals.Minecraft;
                    var18_10 = var14_9.player;
                    var17_11 = this;
                    v1 = ((Entity)var17_11).equals((Object)var18_10);
                    if (var4_4 == null) {
                        if (v1) {
                            v1 = (Boolean)var1_1.booleanSetting_11.getValue();
                            if (var4_4 == null) {
                                if (v1) {
                                    6655177879986310458L ^ var2_2;
                                    v2 = new Object[2];
                                    v2[5 >> 3] = var5_7;
                                    v2[5 >> 2] = var6_8;
                                    var21_12 = this;
                                    var1_1.sendNotification(NotificationType.WARNING, String.format("You have popped %s %s!", v2), ((Entity)var21_12).method_5628());
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            var24_13 = Globals.Minecraft;
                            var28_14 = var24_13.player;
                            var27_15 = this;
                            v1 = ((Entity)var27_15).equals((Object)var28_14);
                        }
                    }
                    if (var4_4 != null) break block9;
                    if (v1) break block10;
                    v3 = var1_1;
                    if (var4_4 != null) break block11;
                    v1 = (Boolean)v3.booleanSetting_9.getValue();
                }
                if (!v1) break block10;
                v3 = var1_1;
            }
            2960520117840103893L ^ var2_2;
            v4 = new Object[3];
            var31_16 = this;
            v4[3 & 4] = ((Entity)var31_16).method_5477().getString();
            v4[3 & 5] = var5_7;
            v4[2] = var6_8;
            var34_17 = this;
            v3.sendNotification(NotificationType.INFO, String.format("%s has popped %s %s!", v4), ((Entity)var34_17).method_5628());
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 4[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        DeathScreenUtil.longValue = VectorUtil.calcUtil3_2(-2482291473567583821L, 4539563202917271714L, MethodHandles.lookup().lookupClass()).calcLong_10(124620112147811L);
                        DeathScreenUtil.listOfObject = new Object[186];
                        DeathScreenUtil.listOfString_2 = new String[186];
                        DeathScreenUtil.doVoid_1066();
                        DeathScreenUtil.map = new HashMap<K, V>(13);
                        var11 = DeathScreenUtil.longValue ^ 90938530385900L;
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
                        var20_3 = new String[38];
                        var18_4 = 0;
                        var17_5 = "v\u00d27\u00de\u000eLm\u008d]\u0086GVP\u00cezL\u0098?C\u008bT\u00cf\u00cc\u0097\u009b\u0081\u0085W\u0094/\u00e3\u00c5\u00d8\u00db:M\u00b2\u00e0\u00abD\u0080\u00b4P\u00f079S\u00ec\u001bA\u008b\u0091\u00b3\u00ec\u0015\u0085 fz\u00ea\u00dfW\u00b5\u00ce/\u00ae0\u00d1\u008c\u0090\u00d2)y\u0083ms\u00ef\u00d4\">iz\u0091>\u0011\u00e4\u00fc\u00d1\u00e2\u0010i\u00e8\u00b9l}E\"\u00a8\u00d73_\u0099\u00f1\u00bat\u008bP/ImAn\u00ae\u00bf\u0090x1d\u007fK]W\u00f5d`fd\u00bc\u00af\b\r\u000e%l\u00f5\u00815\u00e2\u00ef\u008d\u0018I\u00cd\u00e0\u009c\u00da\u0099U\u00ce,\u0005\u00b9\u009a\u00aeB\"\u00c7\u0089N\u00c5\u0095\u00f8U\u008d\u0099\u00d1\u00a0c\u00b3*\u00a1\u008e\u00d6\u00c3\r\u00a3\u0082\u00f2?\u00c5\u00f2!\u00e1\u008d\u00a3@\u008f _\u0085\u00fc\u00c06\u0007\t\u00cb\u00aa\u00b0D\u00d4\u009a\u00b6V\u0018*\u0082N\"Y\u00fb\u008b\u00c9a0\u00cc\u009b\u00ba\u00ad\u00fb\u000b\u0010\u00e1\u007f\u00ac\u00d0\u00b4\u00b0\u0088\u0018\u00ae\b\u0099I\fo\u000bM(<0\u00e4\u00b5\u00d3\u00d3L \u00de\u008e\u00abR\u00b12\u00e9\t|\u00ed\u00c7\u00e0U\u00f8\u00bdC\u00fa\u0098\u001a\u0095\u009d\u00c6\u00b37\u008f\u00d3\u00bd\u00a0\u00ab\u00b4\u00b8C \u00d7h=\u008c>Z\u00fbi\f\u00b1D\u001e\u00f5\u00e8:n\u001d\u000b=\u0083\u0088\u00c4O\u00c7&\u0084v\u0087A\u0093u\u00ea\u0010\b\u0007\u00ecc\b#c\u000b2\u00e0:\u009d%\u00d0=\u008e\u0010\u0007\u0018\u00d9\u0081\u0083g\u00e9@@;\u00f9\u00a4\u001bM\u00d8A\u0010\u00ca\u00ea\u0081y\u000b\u00a0k1j\u0095D\u00fd\u00dc\u00ad\u00b1\u00cb \u00a3\u00a7\u0006\u00cer\u00fc\u00f3_k\u00fd\u00ade\u0016\u009e\u00aa\u00a0\u00ca\u00cd\u00ff\u00d7\u001f\u00e1\u0004\u000ejc\u00ef\u009b_ \u00fb\u00a5\u0010\u001d\u0003\u001b\u0002\u00f3\u00fe\u0090!\u0085\u00fb\u00e95\u00a14\u00a9\u009a(\u00be\u001dW\u000e\u00c0\u00c8\u00f9w\u00c0\u00bd\u00c4\u001a\u0016\u00e2\u000e\u001b@Q\u000b\u00afhj\u0089\u00e9\u00e31\u00de0\u00fe\u00a7\u00a3\u0002\u000e\u00e5\u00b2\u001e\u00ad\u00d9\u008fFPW\u00b0@C\u00a8\u00d7D \u00b3\u00b3\u00f4\u008c\u008e%R\u00e3gVo\u00cf\u009f\u00cb\u00e1\u00ce\n\u00b9\u00d0\u00a2\u00b4\u00e3E\u00adq\u009c\u00db\u00bax\u00ef1\u001b\b<\u00af\u00ad\u0015Z\u00c1\u0013\u001c\u00b0mq\u00d9\u00fdc\u00f4\u0097\u00f6\u00b6a\u0016U\u001bw#\u00c1!^#\u00891\u0001\u0094\u0081;\u00ce\u00bc\u00ca\u0001\u00ff0\u0096<\u009a\u009cf&g\u00aczhH\u00d0\u00c4M\u0098\u00f2\u0090A\u00a5\r[M\u00d10\u000e\u00e1\u00e6\u00d7\u00be=6\u00b2?\u00caf|\\K\")I\u0016h+\u0094\u0014\u00c5\u00b7()\u0088\u00d1\u00cf\u00f4\u0089O\u00cf\u00e4\u00f3\u008e\u00e7*ET\u00d48n\u0098\u00e2\u00e8\u0081\u00bb\u00a9\t\u00fd\u00d7 \u009a\u001d\u00a3;\u0002\u00cc\u0004\u0006U\u0099\u0011\u0096P\u0015\u00d8\u0086\u001d?\u00c7\u00b8\u00d0w\\\u009d2\u008b\u009cO\u0003=}9\u0011`j\u00c5[\u00a9 \u00dfS% \u001eM\u00c9a\u0006g\u00c6\u001e\u00e6b\u00c7\u00db\u00d2\u0097\u001b\u000b\u0001F\u00c7\u00ae\u008bq_\u0002)\u00c2I2\u0085%\u009eD\u0091\u00dfK\u0011A\u00a7\u00b8\u00f9\u0012n\u00f0\u00d1\u00b9\u008b3n\u00a6Z \u008d\u00dd\u00da\u00be\u0019\u0001\u001cJ\u00f0\u00a2\u00e3\u00ab\u00ad\u00cdE\u00c2\u00f3\u00e8\u00dc\b\u008b}\u001a_\u009b\u00a3l\u0095w\u00ed\u00d0\u00bf\u0018\u00f07\u00da\u00bd~U\u00db\u00ab\u00f4\u0093\\\u00c7q\u00c9\u00bd\u001b\u0093\u009d3~D+\u0014\u00bc\u0018\u0007/6\u0015\u00d2\u00c0T\b\f 1\u00ddJ\u0085L\u00bf\u00d8:\u00e2$\u00e4\u00afE\u00d2\u0010\u0007S/Q\u0094\u0082\u00ac\u00e1\u00a5\u0090\u00c1h\u00cc\u0099\u00ab\u0013\u0010\u00e3\u00b3\u00ce\u00ec\u0011\u00fdJ\u00bf\u00c9\u00f1m\u00962K\t\u0014\u0010\u00bf8\u000b4=%\u0005\u00df\u00a7Dq\u008f@.`%\u0010n\u00a4\u00a0\u0017|\u000b\u00c3Z\u00c0w\u00af\u00c4\u0018@\u009f\u00f5\u0018\u00ece\u0094b| \u00a63\u0019\u0005\u00b5\u0082s\u00b1\t\u00ef\nY\u009c\u00aci\u00a1r[@!\u00c6\u008d\u0017\u0012\u00183\u008f\u0015Z\u009a?\u00be&Sr\u0002\u0005\u0014\u00f6H\u0095\u00afs\u00b0\u00f6\u00e0l\u001epd\u00af\u00db\u0087q\u00b6\u00c5\u00fc\u00fe\u00ee\u0090iA\u008d\u00d6v\u00e8\u00e0\u00dd\u0090P'J\u0091a\u00a4\u0092\u008a\u00d0\u00cb\u008cb\u008c\u008c\u0010\u00f0hwu\u0083\u007f-\u0002\u00c29F}\u0002\u0019\u0005\u0090p\u00a3D\u0015\u001c\u00fd\u00a2:w\u00c0\u00ed~_\u00d4\u00f7\u00bd\u00d8\u00c7nO\u0090\u009fCo\u00db_\u00847\u00ae\u0000\u00ac\u0082\u0097\u00af\r\u00bem\u0097\\$\u00c5\t\u00cf\u008d\u00d6u\u00d9\u00fa\u009e\u008e\u00db\u001f\u00d1Tu\u000e\u00c9\u00dd\u00cb\u00d0\u00ad\u00cb\u0095\u00a9f\u00dd\u00d3\u00f3\u00f43\u00f6E \u0007\u00ce\u0094\u000f]\u00a5\u00f1\u00b1\"r\u00d5W\u00a8\u00feE\u00ab\u00a0\u00bbk'\u00df\u00f4\u00a9f}\u00d3\u00cdc\u00d3P\u00a9l\u00a0\u00de\u00ce\u001fi\u0086\u00be\u00e98\u00f9\u008fV\u00d3\u00016\u00ae#p\u00b8\u00d4j \u00a5\u00a8\u0089)\u00c4\u00c9f\u00a6\u0086:\u00c1f\u0019\u0017r.\u00a7\u00f3l\u00aa\u00db\u0019\u0085\u007f\u009e\u0006]\u00f5\u0081\u00e7\u00c3\u00b2\u00ec\u0007=\u00f1]\u00b2wr\u00e5\u00009\u0018\u008a\u00a8\u008b\u00ff\u00e0\u008a\u00d4B\u00a8g\u00e5\u00ae?9\u00fe\u0001\u001a\u00c4\u007f\u00c4oh\u00e4r \u00ca\u001b\u0013\u0090lp'\u001e\u0003v\u0013\u001a\u008eKI\u001f\u007f\u00fd\u00e1\u00d2D\u008cd\u009f\u0094khH\u0088\u00d7\u00e9i0\r3.Jj\u00e0\u0004)\u0098\u00c6\u00e7\u0004\u00a0\u00a8\u0002>nF\u00f0C\u00f3\u00c6\u00a3\u00b8/`\u00eb\u00c6\u00a1,w\u00ad9\u00c3\u0084\u0004 \u00d3\u00a9\u00d2\u0001\u00fc\u00a0\u00fe\u008et\u00e2}\u0018G\u0001N\u00ce\u001a\u00a2\u0095\u00c2\u009fPS\u00ac\u00cb%\u00c9\u00c9j\u00ef\u0092;\u00b6\u00e47Ex|\u0091\u000b\u00ba\u00ae,\u00a5\u00ebT\u00c3\u00f4\u00c2\u00bdW\u0007'\\\u008cy\u0017w\u00c28Y\u00eeT\u008eup\u00ab\u00b7)\u0097\u00e7\u00f3c\u00db\u0016\u0013\u0018\u00b6!Exp\u00bfQAG\u009f\u008a\n\u00aa\u00c8!\u0015\u0085\u0089+a\u00df9\u0083\u00bd$=1\u0007\u00af\u0094&\u00b3\u0013=\u0095\u00e9SY\u0091n\u00fa\u00ee\u001b\u0005M\u001c\u0011\u0082Q\u00d7\u00e4\u0087\u00a3\u00d5>{R0W?\u00baC\u0098\u00c8\u008b\u0012\u00e6\u0098p\u00a8&P\u00ee\\\u00ff\u0091\u00bc1+\u00ad \u00f9$\u00a4\u00da\u00ec\u0004Os\u00f6\u00e4\u00e9\u008b\u00b3\u00ee6\u00ff\u00a6\u00eaq\u00a7\u00be!V\u0085\u008e\u000f\u00d6j\u00ed\u00f9Yq";
                        var19_6 = "v\u00d27\u00de\u000eLm\u008d]\u0086GVP\u00cezL\u0098?C\u008bT\u00cf\u00cc\u0097\u009b\u0081\u0085W\u0094/\u00e3\u00c5\u00d8\u00db:M\u00b2\u00e0\u00abD\u0080\u00b4P\u00f079S\u00ec\u001bA\u008b\u0091\u00b3\u00ec\u0015\u0085 fz\u00ea\u00dfW\u00b5\u00ce/\u00ae0\u00d1\u008c\u0090\u00d2)y\u0083ms\u00ef\u00d4\">iz\u0091>\u0011\u00e4\u00fc\u00d1\u00e2\u0010i\u00e8\u00b9l}E\"\u00a8\u00d73_\u0099\u00f1\u00bat\u008bP/ImAn\u00ae\u00bf\u0090x1d\u007fK]W\u00f5d`fd\u00bc\u00af\b\r\u000e%l\u00f5\u00815\u00e2\u00ef\u008d\u0018I\u00cd\u00e0\u009c\u00da\u0099U\u00ce,\u0005\u00b9\u009a\u00aeB\"\u00c7\u0089N\u00c5\u0095\u00f8U\u008d\u0099\u00d1\u00a0c\u00b3*\u00a1\u008e\u00d6\u00c3\r\u00a3\u0082\u00f2?\u00c5\u00f2!\u00e1\u008d\u00a3@\u008f _\u0085\u00fc\u00c06\u0007\t\u00cb\u00aa\u00b0D\u00d4\u009a\u00b6V\u0018*\u0082N\"Y\u00fb\u008b\u00c9a0\u00cc\u009b\u00ba\u00ad\u00fb\u000b\u0010\u00e1\u007f\u00ac\u00d0\u00b4\u00b0\u0088\u0018\u00ae\b\u0099I\fo\u000bM(<0\u00e4\u00b5\u00d3\u00d3L \u00de\u008e\u00abR\u00b12\u00e9\t|\u00ed\u00c7\u00e0U\u00f8\u00bdC\u00fa\u0098\u001a\u0095\u009d\u00c6\u00b37\u008f\u00d3\u00bd\u00a0\u00ab\u00b4\u00b8C \u00d7h=\u008c>Z\u00fbi\f\u00b1D\u001e\u00f5\u00e8:n\u001d\u000b=\u0083\u0088\u00c4O\u00c7&\u0084v\u0087A\u0093u\u00ea\u0010\b\u0007\u00ecc\b#c\u000b2\u00e0:\u009d%\u00d0=\u008e\u0010\u0007\u0018\u00d9\u0081\u0083g\u00e9@@;\u00f9\u00a4\u001bM\u00d8A\u0010\u00ca\u00ea\u0081y\u000b\u00a0k1j\u0095D\u00fd\u00dc\u00ad\u00b1\u00cb \u00a3\u00a7\u0006\u00cer\u00fc\u00f3_k\u00fd\u00ade\u0016\u009e\u00aa\u00a0\u00ca\u00cd\u00ff\u00d7\u001f\u00e1\u0004\u000ejc\u00ef\u009b_ \u00fb\u00a5\u0010\u001d\u0003\u001b\u0002\u00f3\u00fe\u0090!\u0085\u00fb\u00e95\u00a14\u00a9\u009a(\u00be\u001dW\u000e\u00c0\u00c8\u00f9w\u00c0\u00bd\u00c4\u001a\u0016\u00e2\u000e\u001b@Q\u000b\u00afhj\u0089\u00e9\u00e31\u00de0\u00fe\u00a7\u00a3\u0002\u000e\u00e5\u00b2\u001e\u00ad\u00d9\u008fFPW\u00b0@C\u00a8\u00d7D \u00b3\u00b3\u00f4\u008c\u008e%R\u00e3gVo\u00cf\u009f\u00cb\u00e1\u00ce\n\u00b9\u00d0\u00a2\u00b4\u00e3E\u00adq\u009c\u00db\u00bax\u00ef1\u001b\b<\u00af\u00ad\u0015Z\u00c1\u0013\u001c\u00b0mq\u00d9\u00fdc\u00f4\u0097\u00f6\u00b6a\u0016U\u001bw#\u00c1!^#\u00891\u0001\u0094\u0081;\u00ce\u00bc\u00ca\u0001\u00ff0\u0096<\u009a\u009cf&g\u00aczhH\u00d0\u00c4M\u0098\u00f2\u0090A\u00a5\r[M\u00d10\u000e\u00e1\u00e6\u00d7\u00be=6\u00b2?\u00caf|\\K\")I\u0016h+\u0094\u0014\u00c5\u00b7()\u0088\u00d1\u00cf\u00f4\u0089O\u00cf\u00e4\u00f3\u008e\u00e7*ET\u00d48n\u0098\u00e2\u00e8\u0081\u00bb\u00a9\t\u00fd\u00d7 \u009a\u001d\u00a3;\u0002\u00cc\u0004\u0006U\u0099\u0011\u0096P\u0015\u00d8\u0086\u001d?\u00c7\u00b8\u00d0w\\\u009d2\u008b\u009cO\u0003=}9\u0011`j\u00c5[\u00a9 \u00dfS% \u001eM\u00c9a\u0006g\u00c6\u001e\u00e6b\u00c7\u00db\u00d2\u0097\u001b\u000b\u0001F\u00c7\u00ae\u008bq_\u0002)\u00c2I2\u0085%\u009eD\u0091\u00dfK\u0011A\u00a7\u00b8\u00f9\u0012n\u00f0\u00d1\u00b9\u008b3n\u00a6Z \u008d\u00dd\u00da\u00be\u0019\u0001\u001cJ\u00f0\u00a2\u00e3\u00ab\u00ad\u00cdE\u00c2\u00f3\u00e8\u00dc\b\u008b}\u001a_\u009b\u00a3l\u0095w\u00ed\u00d0\u00bf\u0018\u00f07\u00da\u00bd~U\u00db\u00ab\u00f4\u0093\\\u00c7q\u00c9\u00bd\u001b\u0093\u009d3~D+\u0014\u00bc\u0018\u0007/6\u0015\u00d2\u00c0T\b\f 1\u00ddJ\u0085L\u00bf\u00d8:\u00e2$\u00e4\u00afE\u00d2\u0010\u0007S/Q\u0094\u0082\u00ac\u00e1\u00a5\u0090\u00c1h\u00cc\u0099\u00ab\u0013\u0010\u00e3\u00b3\u00ce\u00ec\u0011\u00fdJ\u00bf\u00c9\u00f1m\u00962K\t\u0014\u0010\u00bf8\u000b4=%\u0005\u00df\u00a7Dq\u008f@.`%\u0010n\u00a4\u00a0\u0017|\u000b\u00c3Z\u00c0w\u00af\u00c4\u0018@\u009f\u00f5\u0018\u00ece\u0094b| \u00a63\u0019\u0005\u00b5\u0082s\u00b1\t\u00ef\nY\u009c\u00aci\u00a1r[@!\u00c6\u008d\u0017\u0012\u00183\u008f\u0015Z\u009a?\u00be&Sr\u0002\u0005\u0014\u00f6H\u0095\u00afs\u00b0\u00f6\u00e0l\u001epd\u00af\u00db\u0087q\u00b6\u00c5\u00fc\u00fe\u00ee\u0090iA\u008d\u00d6v\u00e8\u00e0\u00dd\u0090P'J\u0091a\u00a4\u0092\u008a\u00d0\u00cb\u008cb\u008c\u008c\u0010\u00f0hwu\u0083\u007f-\u0002\u00c29F}\u0002\u0019\u0005\u0090p\u00a3D\u0015\u001c\u00fd\u00a2:w\u00c0\u00ed~_\u00d4\u00f7\u00bd\u00d8\u00c7nO\u0090\u009fCo\u00db_\u00847\u00ae\u0000\u00ac\u0082\u0097\u00af\r\u00bem\u0097\\$\u00c5\t\u00cf\u008d\u00d6u\u00d9\u00fa\u009e\u008e\u00db\u001f\u00d1Tu\u000e\u00c9\u00dd\u00cb\u00d0\u00ad\u00cb\u0095\u00a9f\u00dd\u00d3\u00f3\u00f43\u00f6E \u0007\u00ce\u0094\u000f]\u00a5\u00f1\u00b1\"r\u00d5W\u00a8\u00feE\u00ab\u00a0\u00bbk'\u00df\u00f4\u00a9f}\u00d3\u00cdc\u00d3P\u00a9l\u00a0\u00de\u00ce\u001fi\u0086\u00be\u00e98\u00f9\u008fV\u00d3\u00016\u00ae#p\u00b8\u00d4j \u00a5\u00a8\u0089)\u00c4\u00c9f\u00a6\u0086:\u00c1f\u0019\u0017r.\u00a7\u00f3l\u00aa\u00db\u0019\u0085\u007f\u009e\u0006]\u00f5\u0081\u00e7\u00c3\u00b2\u00ec\u0007=\u00f1]\u00b2wr\u00e5\u00009\u0018\u008a\u00a8\u008b\u00ff\u00e0\u008a\u00d4B\u00a8g\u00e5\u00ae?9\u00fe\u0001\u001a\u00c4\u007f\u00c4oh\u00e4r \u00ca\u001b\u0013\u0090lp'\u001e\u0003v\u0013\u001a\u008eKI\u001f\u007f\u00fd\u00e1\u00d2D\u008cd\u009f\u0094khH\u0088\u00d7\u00e9i0\r3.Jj\u00e0\u0004)\u0098\u00c6\u00e7\u0004\u00a0\u00a8\u0002>nF\u00f0C\u00f3\u00c6\u00a3\u00b8/`\u00eb\u00c6\u00a1,w\u00ad9\u00c3\u0084\u0004 \u00d3\u00a9\u00d2\u0001\u00fc\u00a0\u00fe\u008et\u00e2}\u0018G\u0001N\u00ce\u001a\u00a2\u0095\u00c2\u009fPS\u00ac\u00cb%\u00c9\u00c9j\u00ef\u0092;\u00b6\u00e47Ex|\u0091\u000b\u00ba\u00ae,\u00a5\u00ebT\u00c3\u00f4\u00c2\u00bdW\u0007'\\\u008cy\u0017w\u00c28Y\u00eeT\u008eup\u00ab\u00b7)\u0097\u00e7\u00f3c\u00db\u0016\u0013\u0018\u00b6!Exp\u00bfQAG\u009f\u008a\n\u00aa\u00c8!\u0015\u0085\u0089+a\u00df9\u0083\u00bd$=1\u0007\u00af\u0094&\u00b3\u0013=\u0095\u00e9SY\u0091n\u00fa\u00ee\u001b\u0005M\u001c\u0011\u0082Q\u00d7\u00e4\u0087\u00a3\u00d5>{R0W?\u00baC\u0098\u00c8\u008b\u0012\u00e6\u0098p\u00a8&P\u00ee\\\u00ff\u0091\u00bc1+\u00ad \u00f9$\u00a4\u00da\u00ec\u0004Os\u00f6\u00e4\u00e9\u008b\u00b3\u00ee6\u00ff\u00a6\u00eaq\u00a7\u00be!V\u0085\u008e\u000f\u00d6j\u00ed\u00f9Yq".length();
                        var16_7 = 56;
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
                            var20_3[var18_4++] = DeathScreenUtil.calcString_1097(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "`\u00bdk\u0087_\u00a3+\u00a1\u00dc(\u0081\u001c\u000b\u0092\u00d8G\u0018\u008e\u00c0\u000f\u001dW>\u009eB\u0013\u00abI\u00fa\u00ab\u0090\u00c3\u00c4<q\u0083\u009d\u009e\u00ee\u00d0\u0003";
                            var19_6 = "`\u00bdk\u0087_\u00a3+\u00a1\u00dc(\u0081\u001c\u000b\u0092\u00d8G\u0018\u008e\u00c0\u000f\u001dW>\u009eB\u0013\u00abI\u00fa\u00ab\u0090\u00c3\u00c4<q\u0083\u009d\u009e\u00ee\u00d0\u0003".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = DeathScreenUtil.calcString_1097(var21_9).intern();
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
                DeathScreenUtil.listOfString = var20_3;
                DeathScreenUtil.listOfString_1 = new String[38];
                DeathScreenUtil.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "8\u0001:\u0011\u00cf\u00f5\u00e1\u001f\u00ea\u00a1\u0098|WZ\u00ad\u0092\u00b1\u00b2m\u0014\u00e4e\u00e1\u00e8";
                var5_15 = "8\u0001:\u0011\u00cf\u00f5\u00e1\u001f\u00ea\u00a1\u0098|WZ\u00ad\u0092\u00b1\u00b2m\u0014\u00e4e\u00e1\u00e8".length();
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
                    var4_14 = "jwD\u0094\u00dd\u00ba\u00d6^\f9\u000e\u0094\u00a7\u00c1 &";
                    var5_15 = "jwD\u0094\u00dd\u00ba\u00d6^\f9\u000e\u0094\u00a7\u00c1 &".length();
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
        DeathScreenUtil.listOfLong = var6_12;
        DeathScreenUtil.listOfInteger = new Integer[5];
        DeathScreenUtil.listOfString[5] = "\u00cf\u00e4\u00e5\u00e2\u00f1\u009a\u00b9N";
        DeathScreenUtil.listOfString[12] = "\u00afl\u00d9\u00cb\u00c9\u00a2ty";
        DeathScreenUtil.listOfString[21] = "\u00c2\u008eAZ\u0097Ix\u00b3";
        DeathScreenUtil.listOfString[27] = "p\u00e2\u00f4c\u00c8\u00cd\u00eb\u00e6";
        DeathScreenUtil.listOfString_2[5] = "java/lang/Double";
        DeathScreenUtil.listOfString_2[10] = "java/lang/Boolean";
        DeathScreenUtil.listOfString_2[17] = "java/lang/Integer";
        DeathScreenUtil.listOfString_2[25] = "java/lang/Void";
        DeathScreenUtil.listOfString_2[48] = "java/lang/Float";
    }

    private static Throwable calcThrowable_43(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1097(byte[] byArray) {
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

    private static String calcString_1098(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7A49;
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
            DeathScreenUtil.listOfString_1[n2] = DeathScreenUtil.calcString_1097(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1338(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DeathScreenUtil.calcString_1098(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1529(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1331(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7ECC;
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
            DeathScreenUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1332(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = DeathScreenUtil.calcInt_1331(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1530(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1333(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 3;
            case 2 -> 24;
            case 3 -> 7;
            case 4 -> 55;
            case 5 -> 56;
            case 6 -> 43;
            case 7 -> 59;
            case 8 -> 5;
            case 9 -> 30;
            case 10 -> 45;
            case 11 -> 14;
            case 12 -> 44;
            case 13 -> 2;
            case 14 -> 11;
            case 15 -> 37;
            case 16 -> 49;
            case 17 -> 57;
            case 18 -> 35;
            case 19 -> 41;
            case 20 -> 26;
            case 21 -> 39;
            case 22 -> 16;
            case 23 -> 17;
            case 24 -> 31;
            case 25 -> 38;
            case 26 -> 15;
            case 27 -> 46;
            case 28 -> 23;
            case 29 -> 33;
            case 30 -> 61;
            case 31 -> 18;
            case 32 -> 27;
            case 33 -> 48;
            case 34 -> 36;
            case 35 -> 9;
            case 36 -> 62;
            case 37 -> 6;
            case 38 -> 19;
            case 39 -> 10;
            case 40 -> 34;
            case 41 -> 53;
            case 42 -> 60;
            case 43 -> 21;
            case 44 -> 1;
            case 45 -> 20;
            case 46 -> 29;
            case 47 -> 13;
            case 48 -> 8;
            case 49 -> 47;
            case 50 -> 12;
            case 51 -> 51;
            case 52 -> 32;
            case 53 -> 28;
            case 54 -> 50;
            case 55 -> 42;
            case 56 -> 58;
            case 57 -> 63;
            case 58 -> 54;
            case 59 -> 0;
            case 60 -> 52;
            case 61 -> 25;
            case 62 -> 4;
            default -> 22;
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
        DeathScreenUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1066() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";F\u000bS D'\\\t\u000f:P7_B\u001e>X1Z\u0018S\u03e1";
        objectArray[1] = "O\u00074;&/O\u0007#g* UL#y*5R=q'rq";
        objectArray[2] = "WqH\rhnWq_QdaM:_OdtJK\r\u001500";
        objectArray[3] = ";\r`\u0012(9'\u0017bN2-7\u0014)_6%1\u0011s\u0012;<=QbJ?\" \f)K5>8\u001b)y,):\u000bBR.% \u0006";
        objectArray[4] = "v4ENh\u0013v4R\u0012d\u001cl\u007fR\fd\tk\u000e\u0003T6";
        objectArray[5] = Double.TYPE;
        DeathScreenUtil.listOfString_2[5] = "java/lang/Double";
        objectArray[6] = "\u0001X.#\u0013L\u0001X9\u007f\u001fC\u001b\u00139a\u001fV\u001cbi<N";
        objectArray[7] = "S?\u0003IS\u0019S?\u0014\u0015_\u0016It\u0014\u000b_\u0003N\u0005@S\b";
        objectArray[8] = "!u\bn \u001c=o\n2:\b-lA#=\u001b+)\u001c%&\u001d'i\bn\u0001\f:s\u0006.5";
        objectArray[9] = "%=\u001e)\u0017&.2\u000ffv(%9\u000b<";
        objectArray[10] = Boolean.TYPE;
        DeathScreenUtil.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "a(\u0007\u0018\u0014x}2\u0005D\u000elm1NU\ndk4\u0014\u0018\u000f`~6N\u057d";
        objectArray[12] = "-\r@:9\"&\u0002QuC&5\u0003A:u\"\"";
        objectArray[13] = ";^#t450Q2;X6>S0tt";
        objectArray[14] = "@h\u0015T:D\\r\u0017\b PLq\\\u0019$XJt\u0006T!\\_v\\\u01d7";
        objectArray[15] = "\"+";
        objectArray[16] = "Lw{ELhLwl\u0019@gV<l\u0007@rQM;X\u0016";
        objectArray[17] = Integer.TYPE;
        DeathScreenUtil.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "W]#C\u0005fKG!\u001f\u001fr[Dj\u000e\u0018a]\u00017\b\u0003gQA#C5|WC!\f\u0019@][0\u0004\u0019t";
        objectArray[19] = "dX\u001b|:mdX\f 6b~\u0013\f>6wyb]ga5";
        objectArray[20] = "s\u00050;=-o\u001f2g'9\u007f\u001cyv#1y\u0019#;.(uY\u0005`<0y\u0005\u001ft,3]'\u001e";
        objectArray[21] = "Uq~\u0000s,Ik|\\i8Yh7Mm0_mm\u0000`)S-jWr-_n7gS<VbmGn7wbwOf<H";
        objectArray[22] = "=5\u0016v\u0012~!/\u0014*\bj1,_;\fb7)\u0005v\u0001{;i\u0017=\u0001\u007f'5\u0014v\rd62\u001d=NF=#\u00044\u0005";
        objectArray[23] = "mjn\u001ch8qpl@r,as'Qu?g6g]n$dqjSn$mv'|u9k~`Q{9kwgfc=g";
        objectArray[24] = "Y\u000f%\t\u000e\u0006R\u00004Fs\u001eA\u0007=\u000f";
        objectArray[25] = Void.TYPE;
        DeathScreenUtil.listOfString_2[25] = "java/lang/Void";
        objectArray[26] = "EZG#\u0012#EZP\u007f\u001e,_\u0011Pa\u001e9X`\u0002;G~";
        objectArray[27] = "{\u001d\u007fisme\u0015e&\fmt\tl";
        objectArray[28] = "d[a='NxAca=ZhB(p9RnGr=4Kb\u0007A\u007f:YjEu";
        objectArray[29] = ",gX8\u0001s0}Zd\u001bg ~\u0011u\u001fo&{K8\u0261";
        objectArray[30] = "r\r\u0017l*yy\u0002\u0006#M{l\t\u0006hv";
        objectArray[31] = "^^)\np\u0005BD+Vj\u0011RG`Gn\u0019TB:\nc\u0000X\u0002;Pk\u001cB\u0002!Fh\u0015RX=\nR\u001cPU+VK\u001eAY:";
        objectArray[32] = "E\u0012t3\"WY\bvo8CI\u000b=~?PONpr=OK\u000ew35ZI\u0005ci9MD\u0013=Y9QZ\u0001g~8gR\u0003vm$KE\u000e";
        objectArray[33] = "\u0011T^\u000e^\t\rN\\RD\u001d\u001dM\u0017C@\u0015\u001bHM\u000eE\u0011\u000eJ\u0017EZ\u0019\u0010RJ\u000eK\u001d\u0013C\u0017\u011e";
        objectArray[34] = "47)A\u0007~A\u0017\"N\u00161 \u0019)E\u0012kT";
        objectArray[35] = "R\u001fO&n\u0012{&S<lNa2C?'_f!EzzY}'I:n\u0012Z6T `Rnh";
        objectArray[36] = "\u0003g]zjd\u001f}_&pp\u000f~\u00147tx\t{Nzya\u0005;\\1ye\u0019g_zu~\b`V16\\\u0003qO8}R\ra_3wc\u0015";
        objectArray[37] = "[\u0019\u000evg{E\u0011\u00149\na]\u0014\u001dt=g^\u0016\u000b";
        objectArray[38] = "d\u001f:1\u0017<z\u0017 ~t(~";
        objectArray[39] = "\nCr\u0018\u001f\u001e\u0014KhWb\u000e\u0014";
        objectArray[40] = "\b|vP:\u0018!EjJ8D;QzIsU<B|\f.S'DpL:\u0018\u0000UmV4X4\u000b";
        objectArray[41] = "su^,%\u0014suIp)\u001bi>In)\u000enO\u0019;~K";
        objectArray[42] = "J\u0012zbl\u000fT\u001a`-\u000e\u0013S\u0007";
        objectArray[43] = "R\"W\u0010-$L*M_J%]1@\u0005l#";
        objectArray[44] = "vRJ\u001b\rsjHHG\u0017gzK\u0003V\u0013o|NY\u001b\u0016kiL\u0003\u053f";
        objectArray[45] = "~z";
        objectArray[46] = "\u0011\u0017On\u0006v\u0011\u0017X2\ny\u000b\\X,\nl\f-\ts^/";
        objectArray[47] = "IU5\u00199aIU\"E5nS\u001e\"[5{Tor\u0003e<";
        objectArray[48] = Float.TYPE;
        DeathScreenUtil.listOfString_2[48] = "java/lang/Float";
        objectArray[49] = "\u0002\u0002__aM\u0002\u0002H\u0003mB\u0018IH\u001dmW\u001f8\u001aF5\u001d";
        objectArray[50] = "vaRi\u000f%vaE5\u0003*l*E+\u0003?k[\u001ftRx";
        objectArray[51] = "F\\\nW&\u0016F\\\u001d\u000b*\u0019\\\u0017\u001d\u0015*\f[fLJxG";
        objectArray[52] = ")\u0017vK[L5\rt\u0017AX%\u000e?\u0006FK#K}\nN^/\u000bvK`u)\u0002v\u0000[";
        objectArray[53] = "X\u000f[/h*X\u000fLsd%BDLmd0E5\u001d2<gU\u0006Nrv\u001c\u0004^\u001f";
        objectArray[54] = "\u001cmrM>U\u001cme\u00112Z\u0006&e\u000f2O\u0001W7Qj\u000f";
        objectArray[55] = "r^\u0014XX'nD\u0016\u0004B3~G]\u0015E x\u0002\u0006\u0002C>n\u0002#\u0017C ";
        objectArray[56] = "\\\u0004k7\u0018\u001bB\fqx{\u000fFAX8B\u001cO";
        objectArray[57] = "+E$)\u0017\u0015+E3u\u001b\u001a1\u000e3k\u001b\u000f6\u007fa1MJ";
        objectArray[58] = "n\bFj-:r\u0012D67.b\u0011\u000f'3&d\u0014Uj>?hTT06#rTv+-#e/U-3<";
        objectArray[59] = "aqv}\u0017D}kt!\rPmh?0\tXkme}\u0113";
        objectArray[60] = "\u0005?H\u00128\u001a\u0005?_N4\u0015\u001ft_P4\u0000\u0018\u0005\n\u0004mC";
        objectArray[61] = "Q,0(ZdQ,'tVkKg'jV~L\u0016u4\u000e9";
        objectArray[62] = "4F\u001cB\u001eT(\\\u001e\u001e\u0004@8_U\u000f\u0003S>\u001a\u0017\u0003\u000bF2Z\u001cB%m4S";
        objectArray[63] = ".9K\u001b\u0016w[\u0019@\u0014\u00078:\u0017K\u001f\u0003bN";
        objectArray[64] = "p=\u000e\bS\u0004l'\fTI\u0010|$GEM\u0018z!\u001d\b\u0286";
        objectArray[65] = ">e\u0002Fir\"\u007f\u0000\u001asf2|K\u000bwn4y\u0011F\u046c";
        objectArray[66] = "\u0019yOMq<\u0019yX\u0011}3\u00032X\u000f}&\u0004C\bW-b";
        objectArray[67] = "5\\J+\u001f\u001b5\\]w\u0013\u0014/\u0017]i\u0013\u0001(f\f6K";
        objectArray[68] = "ajkDBjaj|\u0018Ne{!|\u0006Np|P,S\u00196";
        objectArray[69] = "\u0019g\u0006A^\u000e\u0005}\u0004\u001dD\u001a\u0015~O\f@\u0012\u0013{\u0015AE\u0016\u0006yO\nZ\u001e\u0018a\u0012AK\u001a\u001bpO\u010c";
        objectArray[70] = "H*\f~O#H*\u001b\"C,Ra\u001b<C9U\u0010Ih\u0016~";
        objectArray[71] = "Y\u0003}v-qR\fl9JiV\u0010juox";
        objectArray[72] = "\u0003\f:P\u0007c\u0003\f-\f\u000bl\u0019G-\u0012\u000by\u001e6wMY>";
        objectArray[73] = "\u0019\u0003\u0011z&\u0005\u0019\u0003\u0006&*\n\u0003H\u00068*\u001f\u00049\\gx]";
        objectArray[74] = "\fQcz<:\fQt&05\u0016\u001at80 \u0011k&gaj";
        objectArray[75] = "*7\u001c}\u0006*q?\u0017$WNW\\\u0002r\u0006+rf\u0014y\u0003?\u0013";
        objectArray[76] = "jp0\u0011\u001bp7~tA\u001f\u001e=}\"JIIo-q\u0013\u001c\u001ejruNDl#x%^\u001b";
        objectArray[77] = "6v\u001c\u000erZ{-\u001fXKVgy5\u0014!dfi\u0012\b-Pp\u0015\u0014\u0016w\u0005h,P\f4S\u000bu\bSqFwm\u0012\u00139?";
        objectArray[78] = "a==Pc\u0003'0>NR-^\u0017\u0013i\u000efa==Pc\u0003'0>N";
        objectArray[79] = "1\u000b\u0006.\r\"pO\u0017|n$gL\u001ew\u0002\u00163\bD*nz1H@s\r;uY\u0012\u0010U=qY\u001ezQ8w\u0000~";
        objectArray[80] = ">\u0016fou +\tomK1Z\u000e+u)$=Ulj{\u001d:Qwtrza\u0016h&K";
        objectArray[81] = "VMU|\"\u0016\u001aM\r(@\u0012\u0006ZT$, U\u001e\u0004s@\u000e\u0016\\Y{}\u001a\u0015\\YC";
        objectArray[82] = "\"jS\u0013b~yo]\u001c\u001e\u03d8\u001d~J\u0010qb#-PHn";
        objectArray[83] = ")C\u0016'Hl=@\u0016'p<6B\u0016;+<,>\u0016w@42W\u001d%\u00177P";
        objectArray[84] = "\u0019\u00035\u001e\u007fL\tC<\u0019\u0011M\rD\u0002Ime\u001a\\<axS`B$^|\u0013]V'^|+\u001a\u0006iAsB\u0011T>B\u0011";
        objectArray[85] = "@\u0017\t{p>OM\u001ah\u000b/\u0016H\u0004hb#/F\u0004xfENL\u001c~v}\u000fS\u001c5\u000b";
        objectArray[86] = "h\u0004QqZ\u00143\u0001_~&\u055dW\u0010HrI\biCR*V";
        objectArray[87] = "E)Cc.\f\u0001,\u0017jU\u044b85Q3/OU5J#1";
        objectArray[88] = "O\b|M\"\u000bVSyLE\u01e0&N|N?\u0000KNg^!z";
        objectArray[89] = "S\u0015\u001c\u00103\u0010RW\u0007\u001dZ\u0015\u0007\u0011\u0019\u001e6'QVDFcpQV\u0001G9\u0013\u0010\u0012\u0010\u0015Z";
        objectArray[90] = "Tsl\rc\u001a\u00157}_\u0000\u0017\u000e%p_W@Tu-3;\u0005\u0014!tY?\u0000\u0012x";
        objectArray[91] = "\u0000tp\rCsLt(Y!wPcqUME\u0000 !\t!b\u0000rsNSwQbi2QrOs/QA-Cb\u0011BA`Q!rR\u001el@\u001fqT\u001b(DciN[`=";
        objectArray[92] = "k$~UM\u0004}/{A,[w3~W@i'\u007f \r\u0013>h~xUNXh4`\\,";
        objectArray[93] = "y\u0004I\u001bA\u0006xFR\u0016(\u0003-\u0000L\u0015D1}B\u0016B(\rzFL\tN\u001dxLMr";
        objectArray[94] = "+YN\u0019)H/XQV\u0014\u0550H\u0004\u001e\u0007d\u0016+\u0000\u001f\u0018+";
        objectArray[95] = "KN\n h\u0015]E\u000f4\tJWY\n\"ex\u0007\u001aZ\u007f7/\u0003KP%h]JA\u000057/\u0005F\u0016>t\u0017DY\u0016u\t";
        objectArray[96] = "vm`'BJye\u007f><Si\u007f~;Pa=;$b\u00076o9$<GP\u007f;.=<";
        objectArray[97] = "Q1^32U^kM IP\tmJ \u000e@`6T12SXwK1y.Q1^32U^kM I";
        objectArray[98] = "[#hXH,G/y\u0002*0R<m\bPT\fk9\u0004XkU!l\u0004\u0016";
        objectArray[99] = "^+~\r1]\u0005.p\u0002M\u01b0a?g\u000e\"A_l}V=";
        objectArray[100] = "\u0016\u0004+5DW\u0011\u0006`/\r<JSl*\u001aPx\u0003-zA<D\u0004**\u0006ZT\u0006 +}";
        objectArray[101] = "i<,\u001c\u0019I4-#U$Ng<G\u0012M\u001ae ,U\u0018H0PxOX\\vh9PX\u0017\u000b";
        objectArray[102] = ">rpE3\u001ce5o\u0017\n\u001597vNv{>rpE3\u001ce5o\u0017\nBnrmVi\u001944\"M\n\u001ba.q\u001em@&1#'";
        objectArray[103] = "\u001eS&R}[\u0017\u0007?\u0010c:H\u00043f\u0002\u0004NT!\\iC\u001b\u0006t,";
        objectArray[104] = ";9U;xd=j\u000e<-\u000bg?J</gUo\tgy4\u0002kZ?3wh8Z<sq\u0002";
        objectArray[105] = "bZAV;h-_\u0007:`h`E\\VR8 \u001a\u0004:ie|JC_tw#\u001f;";
        objectArray[106] = "!]iU;\u001d}\u0001f]6ow\nd:/\u000be\n\u0018Z/Rv\u0017s\u001dz\u0000#g";
        objectArray[107] = "\n\r\u0017p\u0012)\n\u0019H\u000f\u050cP\u0010\u0018\rc\u001d=_\u001dK\u000f\u001a(\u000b\u000e\u001eo\u001bj\u0010\u0003w";
        objectArray[108] = "_xP_z)\u00068\u0015\u000ekR\t)Q{v.\u00078L[kR\u001a*\u0017Vrc\u001f#_Q\u0010";
        objectArray[109] = "\u001c\u001cSFexS\u0019\u0015*6l\u001f\nMQ[+\u000b^GZ0l^\f\u0012*dv\u001e\u0018T\u0012%i\u001eS)";
        objectArray[110] = "}7\u001c'l\u000ftuJ2\u0003\u001d\u0018,D)a\b\u007fw\u0003631xs\u0018(:V#4\u0007z\u0003";
        objectArray[111] = "w\u007fa0:(lnanUvfqp^ky6o|5,,d:\f";
        objectArray[112] = "-8'(\n\u0014~8$h\f~u())\u001f\u0002s.D/\b\u0013z;|4\u0019\u0013$T";
        objectArray[113] = "\u00138pn\u0001x\u00179o!<\u0130pxadP%\u001d7d\"<pJ<~eZ`H6\u007f\u001e";
        objectArray[114] = "Vj`\u000fWg\ron\u0000+\u03c6i~y\fD{W-cT[";
        objectArray[115] = "\u001aS%leYESrav'\u0185nu47\u0018R\u0010'2k^_n=aiBBT+jlV#\u0005v0i\\E\u0015t:h'";
        objectArray[116] = "~Q\u0015D`bb]\u0004\u001e\u0002`}N\u001e\u0002~wjz\u0012\u0005~{vN\u0004yxe,\u001b\u001c@<\u007foM\u007f\u0019d *X\u0003\u0001~`b!";
        objectArray[117] = "z%yjb;qw.i\u00009g~5fa4{\u0018wf=<ps03oi\u0000'*s{/8f5s0R";
        objectArray[118] = "_#J=\bwD2Jcg/J&a>\u00173#bD/\u001c2\u001b#[/WO";
        objectArray[119] = "!\u0013U\u0016d\u0013*A\u0002\u0015\u0006\u001b'C\u001f\u001az\u001d!.\u0019\rk\u00144\u0016\u0002\u001ckJ[";
        objectArray[120] = "DAT\u00071]\u0005\u0005EURP\u001e\u0017HU\u0005\u0007DG\u00149iB\u0004\u0013LSmG\u0002J";
        objectArray[121] = "\u001f4u\u0013\u001a(\u00186>\tSCCc2\fD/q3sS\u0012C\u001f0pSR=M6,\u0015_C";
        objectArray[122] = ";Z\u0005T?l2\u000e\u001c\u0016!\rm\r\u0010c@3k]\u0002Z+t>\u000fW*";
        objectArray[123] = ">q=\u0016TLet3\u0019(\u0212\u0001e$\u0015GP?6>MX";
        objectArray[124] = "TWZ\nGz\u001f\u001a\u000e\u0006T\u0016\u0000\u0012K\fT\u0016\rWR\t\u0017qV\u0010M[./]WO\u001aMt\u0007\u0011\u0000\u0001.v\u000bR\u000b\u0012Rn\u0011\u0012Ck";
        objectArray[125] = "W.\u00175\u0014MVl\f8}H\u0003*\u0012;\u0011zSjMb}A\u000e6\u001d$\u0018\\\u001ciH\\";
        objectArray[126] = "\u001f%\u001e\u0002I1Xs\u0005\u001b\u0016A\u0419\u0015G[_>E*\u001f\u0011H/@\u0015\u0015Z\u001c!]s\u0005X\u0016 &,O\u0003\u001f,\u001el\u0006\u0001@9&";
        objectArray[127] = "kIGw&|9DK*TrjJax0t{W\\s\u0011ta_Tx.\u001djL\u0001i>ewQ\u000bwT";
        objectArray[128] = "\u0007\u0000\u0010x,D\u0004\u0011\u001d&y:[\u0003\u000f}wViSO\".:R\u000e\u0013rh_O\u001cL'\u0010";
        objectArray[129] = "\u0018AH\\3}\u0019\u0003SQZxLEMR6J\u001f\u0001\u0011\nZlJYHT`zA\\\\5";
        objectArray[130] = "Px\u001eBrh\u000b}\u0010M\u000e\u03a4ol\u0007AatQ?\u001d\u0019~";
        objectArray[131] = "\u0007\u000b*F]r\u0004\u001a'\u0018\b\fS\u001c4J\u0005w>[ \u001e\u000f|U\u001cuLZ\f\u0001\u00065X\u001c4@\u00195\u0013a";
        objectArray[132] = "\u0014-u6LlTdwiYT\u0289\u001c/fF-S&dwL/N\u001c";
        objectArray[133] = "LT\\=!RR\u0011U6\u0010\u00a6*UM#y\u0003JT\u000f8tj";
        objectArray[134] = "Q\u001e\f\f50P\\\u0017\u0001\\5\u0005\u001a\t\u00020\u0007SXUXaP\u0018\u0006\u001b\tb3\bY\u0017\u0018\\";
        objectArray[135] = "\u0005{\u0003(gE\u0018f\t6\r\\\u0013OC5`[\u0004\u0001G+wQVl\b.1=WbE/p\u0005\u0016}Ed\r";
        objectArray[136] = "#0\u000eL[2x=\tO;k/|T\u0014WY};\rC\n\u000ey;LMXm8\u007f]\u001f;";
        objectArray[137] = "#Yp!PZsZ|0az\u0005;D\u001d'jL\u000e:.\u001c\u00143^9\"\r";
        objectArray[138] = "E\u007fOHo1\u001ezAG\u0013!zkVK|-D8L\u0013c";
        objectArray[139] = "'|s\u0000}f|y}\u000f\u0001\u0244\u0018hj\u0003nz&;p[q";
        objectArray[140] = "L\u0016\u0005\u0010\u0014<C\u001e\u001a\tj%S\u0004\u001b\f\u0006\u0017\u0007@AUV@UBA\u000b\u0011&E@K\nj";
        objectArray[141] = "\u00143k~$R\t;s F]\u0002)aw*oVj> |8\u0011*{|xU^/=\u0010";
        objectArray[142] = "B\f\u00042\u001bLFI\u0001paPORFb&@&]\u00015\u0001U@M\u0003?\u0000.B\f\u00042\u001bLFI\u0001pa";
        objectArray[143] = "n\u0011\u001e\tK\u000fx\u001a\u001b\u001d*Pr\u0006\u001e\u000bFb\"J@]\u00165&\u0014D\fKGo\u001e\u0014\u001c\u00145!\u0013C\u0002Z^fF\u0011W*";
        objectArray[144] = "7\u001d\u0017\u000b>/zF\u0014]\u0007%g\u0002;\u0005c7g~[\u0005:$z\u0015\u001cPhq\n";
        objectArray[145] = "0,:\t)\u00065%r\u000eKV0/z\u00007P6B|\u0017&Y#zg\u0006&\u0007L";
        objectArray[146] = "S\u0003egO\"\b\u000bn>\u001eF\u038bh3mL#V\u00160|A}\u0003h";
        objectArray[147] = "\nQ$%\u001fr\u000b\u0013?(vw^U!+\u001aE\u000e\u0016zqvlBX*vL`\\D+L";
        objectArray[148] = "A-,Y1Z\u001a(\"VM\u0541~m.D6^F,1D}";
        objectArray[149] = " \rg0\u00064o\b!\\]4\"\u0012z0ocbO$a8+0\ff\"D$8\u0013\u007f\\";
        objectArray[150] = "\u0013|~l'?\\y8\u0000|?\u0011cclNoS94\u0000rhWc\u007ffbj]b\u0004";
        objectArray[151] = "wHWHdo*YX\u0001YyxI_xgh(JL\u0013 =z\u001f<";
        objectArray[152] = "^V\r\u001e=r\u0003G\u0002W\u0000}Gw\u0003V|m<\u0005\u0005R{a\u0004D\u001aR0\u001c";
        objectArray[153] = "j\u001d-7EL+Y<e&A0K1eq\u0016j\u001bo\t\u001dS*O5c\u0019V,\u0016";
        objectArray[154] = "{y,:6\\gu=`T_xo*A3Xtg'l=Xtn \u0007;\u001cgtwxk\u001fkeFgkGw0!<,X%\t&an\u001elu>{.V\u0015";
        objectArray[155] = "]AP\u0010\u0015\u007f\n\t\u0019LW\u0011\u0003\u0002\r\u0017\u000bx\u0000x\nLWq\u001f\u001e\u001aN]pd";
        objectArray[156] = "+*|\\sa+`dU\u0011b4gz^}Pd$'\u0002-\u0007#&*\\sn(t}_\u0011";
        objectArray[157] = "&UTh\tw{D[!4a#][X\npyWO3M%+\u0002?";
        objectArray[158] = "p\fR2\bR|\u0012N32\rc\u0001C>^?7E\u001ad\u000bhnB@;\u000b\u000f5\u0005_i2";
        objectArray[159] = "9\u001c \nUcb\u0019.\u0005)\u0418\u0006\b9\tF\u007f8[#QY";
        objectArray[160] = "Am\u0011'\u0014\n\u001ah\u001f(h\u0561~p\u001c-XN\u0010-\r\"\u0011";
        objectArray[161] = "s\u0003\u00030\u0013rn\u0011\\ekxr\u001f8#\u0011vy\fc?Tt}Z\u0004d\u0013k/c";
        objectArray[162] = "E|ca\u0013&\u001d6tp\u0016\u0019\u0012&wz\u001cNB\u007f#$prF}ze\u0016bDw{";
        objectArray[163] = "E\u0016Be3(E\tBl\u0003|\u0012\u000e7a\u007fr\u0003\u0003zy|i\u0013L\u00176y/\u007f";
        objectArray[164] = "1iQ5]G>aN,#^.{O)Olz?\u0015p\u001b;(=\u0015.X]8?\u001f/#";
        objectArray[165] = "\u001f \f\u0006F\u000eE3\u0001\u0018*\u0007B,\u0003\u000e}P\u001c{[b\u0017\u0002B~\u0005\u0003[\u0002\u001a*";
        objectArray[166] = "@s\u007fN*nA1dCCc\u0000vsC8\u000eGb'I3e\u00007u\u001cC1\u001awaZ{p\u0005w*'";
        objectArray[167] = "Sp@_\u0002>\buNP~.l?^^\u0018\u007f]2C@BG\\pAXFvQm_\u0002~";
        objectArray[168] = "4\u000b\u001a\u001c3\u0004hW\u0015\u0014>vb\\\u0017n#\u0007\r\u000f\u0002\u0010 \u0006fHWBuv";
        objectArray[169] = "(\"\u0002\t\u001d))`\u0019\u0004t,|&\u0007\u0007\u0018\u001e,fX_t%q:\b\u0018\u00118ce]`";
        objectArray[170] = "mNr\rD!7]\u007f\u0013((0B}\u0005\u007f\u007fn\u0012$iBx!Dg\u0004Q7*\u001e";
        objectArray[171] = "R\u001ftdj[\u0002\u001cxu[e{iA\u00194\u001cOZ7fd\u001fCK";
        objectArray[172] = "w\u0010\u001d\u0012X\u0001!H\f\tId O\u0000\u0006K3s\u001fTZ']p\u0010R\u0013Y\u000fvL\u0014\u001e";
        objectArray[173] = "LV6C\u0012\b\u0007\u0002{ZB1\u001b\u0006'^\u0013fL[t\u0000@1\u0005Z'X\u0003C\u0010\u000b7B";
        objectArray[174] = "-\u0016~WD\u0004f\u0007tUY>q\u0012eN]RCF&\u0011\n\u0005\u0014F \u001f\\Fz\u0011hV\u0000\u0004\u0014";
        objectArray[175] = "r-(\"{!)(&-\u0007\u02c7M91!h=sj+yw";
        objectArray[176] = "(oo~|ysjaq\u0000\u028c\u0017{v}oe)(l%p";
        objectArray[177] = "Qrk/4\u000e\nwe H\u04ecnw7~-\u0015\u0007|e).";
        objectArray[178] = "^\u001a\u0007qpJUHPr\u0012JHK7*{\u001eJW\\m.L\u001f'\bwnXY\u001fIhn\u0013$";
        objectArray[179] = "\u007f|E\u0004\u0012W4mO\u0006\u000fm#x^\u001d\u000b\u0001\u0011,\u001dB\\QF.\u0019\u0005R\u000e%o]\u0014\u0000m";
        objectArray[180] = "\u0000XI\u0007\u0018v\u001cTX]zu\u0003NO|\u001dr\u000fFBQ\u0013r\u000fOE:\u00156\u001cU\u0012EE5\u0010D#ZEm\f\u0011D\u0001\u0002r^(H\u0000@n\u0015NX\u0002JonHE\u0000@w\u0012P_@\b\u000e";
        objectArray[181] = "\u0001>\u0005\tHtTh\u000b\u001b\n\u0012]9\u0012\u0014\u0017~omQKO-8&\u0000\n\u000blD)\b\u0015\u0012\u0012";
        objectArray[182] = "m,v\u00190`f~!\u001aRszt!\u0002?\t)x{\u0012\"bn-)GR6tm=\u0001jwkmv|";
        objectArray[183] = "\u001c `\u0004k\u0002\u0017b\u007fR\f\f\u0015]$Tg\r\u0012:~Gj\u0013";
        objectArray[184] = "SUJK0Z\u0005\r[P!?\u0004\nW_#hW[\u000b\u000bO\u0006TU\u0005J1TR\tCG";
        Object[] objectArray2 = objectArray;
        objectArray[185] = "\u001dnt\u001b;hFkz\u0014G\u045e\"zm\u0018(t\u001c)w@7";
    }

    private static Class calcClass_953(long l, long l2) {
        Class<?> clazz = null;
        int n = DeathScreenUtil.calcInt_1333(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DeathScreenUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2859(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2860(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2861(long l, long l2) {
        int n = DeathScreenUtil.calcInt_1333(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DeathScreenUtil.calcClass_953(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DeathScreenUtil.calcClass_953(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DeathScreenUtil.calcField_2859(clazz3, string2, clazz2)) != null) {
                    DeathScreenUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DeathScreenUtil.calcField_2860(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DeathScreenUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DeathScreenUtil.calcClass_953(637997328398595L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2859(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2860(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2861(long l, long l2) {
        int n = DeathScreenUtil.calcInt_1333(l, l2);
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
                clazz3 = DeathScreenUtil.calcClass_953(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DeathScreenUtil.calcClass_953(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DeathScreenUtil.calcMethod_2859(clazz, string, clazz2, n2, classArray2)) != null) {
                        DeathScreenUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DeathScreenUtil.calcClass_953(637997328398595L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DeathScreenUtil.calcMethod_2860(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DeathScreenUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DeathScreenUtil.calcClass_953(637997328398595L, 0L);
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

    private static MethodHandle calcMethodHandle_953(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d2' || c == '\u00f1' || c == '$' || c == '\u00a4') {
                field = DeathScreenUtil.calcField_2861(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DeathScreenUtil.calcMethod_2861(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1339(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DeathScreenUtil.calcMethodHandle_953(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1531(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DeathScreenUtil.class, "calcObject_1338", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DeathScreenUtil.class, "calcInt_1332", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(DeathScreenUtil.class, "calcObject_1339", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

