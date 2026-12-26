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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.gui.IMixinGui;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.CipherUtil8;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.Event;
import org.rusherhack.client.impl.events.game.render.EventPayload3;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.events.game.render.StringBufferUtil2;
import org.rusherhack.client.impl.events.game.render.Util;
import org.rusherhack.client.impl.events.game.render.Util2;
import org.rusherhack.client.impl.events.game.render.Util3;
import org.rusherhack.client.impl.events.game.render.Util4;
import org.rusherhack.client.impl.events.game.render.Util5;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class NoRender
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private double doubleValue;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final NullSetting nullSetting;
    private double doubleValue_1;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final NumberSetting<Integer> numberSetting_1;
    private int intValue;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final NullSetting nullSetting_1;
    private final BooleanSetting booleanSetting_10;
    private final BooleanSetting booleanSetting_11;
    private final BooleanSetting booleanSetting_12;
    private final BooleanSetting booleanSetting_13;
    public static NoRender noRender;
    private final BooleanSetting booleanSetting_14;
    private final BooleanSetting booleanSetting_15;
    private final BooleanSetting booleanSetting_16;
    private final BooleanSetting booleanSetting_17;
    private final NumberSetting<Float> numberSetting_2;
    private final BooleanSetting booleanSetting_18;
    private final NullSetting nullSetting_2;
    private final BooleanSetting booleanSetting_19;
    private final BooleanSetting booleanSetting_20;
    private final BooleanSetting booleanSetting_21;
    private final BooleanSetting booleanSetting_22;
    private final NullSetting nullSetting_3;
    private double doubleValue_2;
    private final NumberSetting<Integer> numberSetting_3;
    private final BooleanSetting booleanSetting_23;
    private final BooleanSetting booleanSetting_24;
    private final BooleanSetting booleanSetting_25;
    private final BooleanSetting booleanSetting_26;
    private final NullSetting nullSetting_4;
    private final BooleanSetting booleanSetting_27;
    private final BooleanSetting booleanSetting_28;
    private final BooleanSetting booleanSetting_29;
    private final BooleanSetting booleanSetting_30;
    private final BooleanSetting booleanSetting_31;
    private final Setting<Integer> setting;
    private final BooleanSetting booleanSetting_32;
    private final BooleanSetting booleanSetting_33;
    public final BooleanSetting booleanSetting_34;
    private final BooleanSetting booleanSetting_35;
    private final BooleanSetting booleanSetting_36;
    private final BooleanSetting booleanSetting_37;
    private final BooleanSetting booleanSetting_38;
    private final BooleanSetting booleanSetting_39;
    private final BooleanSetting booleanSetting_40;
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
    private void setEventRenderEntityArmor(EventRenderEntity$Armor object) {
        block0: {
            long l = longValue ^ 0x3C05A16DA226L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_8.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled(3 >> 1);
        }
    }

    public void setCallbackInfo(CallbackInfo object) {
        block0: {
            long l = longValue ^ 0x67A9E6557489L;
            NoRender noRender = noRender2;
            NoRender noRender2 = object;
            object = noRender;
            if (!((Boolean)object.booleanSetting_26.getValue()).booleanValue()) break block0;
            noRender2.cancel();
        }
    }

    @Subscribe
    private void setUtil(Util object) {
        block0: {
            long l = longValue ^ 0x7874F0312160L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_39.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled((3 & 5) != 0);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Subscribe
    private void setEvent(Event event) {
        boolean bl;
        block9: {
            Object object;
            block8: {
                long l = longValue ^ 0x5D527089A823L;
                String string = Search.getString();
                NoRender noRender = this;
                object = CipherUtil8.CONST_1419;
                if (string == null) break block8;
                switch (object[event.getMode().ordinal()]) {
                    case 1: 
                    case 2: {
                        bl = false;
                        break block9;
                    }
                    case 3: {
                        bl = (Boolean)noRender.booleanSetting_31.getValue();
                        break block9;
                    }
                    case 4: {
                        bl = (Boolean)noRender.booleanSetting_18.getValue();
                        break block9;
                    }
                    case 5: {
                        bl = (Boolean)noRender.booleanSetting_20.getValue();
                        if (string == null) {
                        }
                        break block9;
                    }
                    case 6: {
                        bl = (Boolean)noRender.booleanSetting_9.getValue();
                        break block9;
                    }
                    default: {
                        object = noRender.booleanSetting_38.getValue();
                    }
                }
            }
            bl = (Boolean)object;
        }
        boolean bl2 = bl;
        if (!bl2) return;
        event.setCancelled((3 & 5) != 0);
    }

    @Subscribe
    private void setUtil3(Util3 object) {
        block0: {
            long l = longValue ^ 0x26083AB4B131L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_14.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled(3 >> 1);
        }
    }

    @Subscribe
    private void setEventPayload3(EventPayload3 object) {
        block0: {
            long l = longValue ^ 0xCA518F68790L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_29.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled(3 >> 1);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventRenderEntity(EventRenderEntity var1_1) {
        block21: {
            block34: {
                block32: {
                    block33: {
                        block31: {
                            block29: {
                                block30: {
                                    block27: {
                                        block28: {
                                            block25: {
                                                block26: {
                                                    block18: {
                                                        block19: {
                                                            block24: {
                                                                block22: {
                                                                    block23: {
                                                                        block20: {
                                                                            var2_2 = NoRender.longValue ^ 125595279679839L;
                                                                            var4_3 = Search.getString();
                                                                            v0 = this;
                                                                            this = var1_1;
                                                                            var1_1 = v0;
                                                                            var6_4 = this;
                                                                            var5_5 = ((EventRenderEntity)var6_4).getEntity();
                                                                            v1 = var5_5 instanceof ItemFrame;
                                                                            if (var4_3 == null) break block18;
                                                                            if (!v1) break block19;
                                                                            v2 = ((Boolean)var1_1.booleanSetting_33.getValue()).booleanValue();
                                                                            if (var4_3 == null) break block20;
                                                                            if (v2 == 0) break block21;
                                                                            v2 = (int)((Boolean)var1_1.booleanSetting_23.getValue()).booleanValue();
                                                                        }
                                                                        if (var4_3 == null) break block22;
                                                                        if (v2 == 0) break block23;
                                                                        v2 = (int)((Boolean)var1_1.booleanSetting_24.getValue()).booleanValue();
                                                                        if (var4_3 == null) break block22;
                                                                        if (v2 != 0) break block24;
                                                                    }
                                                                    var9_6 = Globals.Minecraft;
                                                                    var13_7 = var5_5;
                                                                    var12_8 = var9_6.method_1560();
                                                                    cfr_temp_0 = var12_8.method_5739(var13_7) - ((Float)var1_1.numberSetting.getValue()).floatValue();
                                                                    v2 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                }
                                                                if (v2 < 0) break block21;
                                                            }
                                                            this.setCancelled((boolean)(2 ^ 3));
                                                            return;
                                                        }
                                                        v1 = var5_5 instanceof FallingBlockEntity;
                                                    }
                                                    if (var4_3 == null) break block25;
                                                    if (v1) break block26;
                                                    v3 = var5_5 instanceof PrimedTnt;
                                                    if (var4_3 == null) break block27;
                                                    if (!v3) break block28;
                                                }
                                                v1 = (Boolean)var1_1.booleanSetting_36.getValue();
                                            }
                                            if (v1) {
                                                this.setCancelled(3 >> 1);
                                                return;
                                            }
                                            break block21;
                                        }
                                        v3 = var5_5 instanceof ItemEntity;
                                    }
                                    if (var4_3 == null) break block29;
                                    if (!v3) break block30;
                                    if (((Boolean)var1_1.booleanSetting_11.getValue()).booleanValue()) {
                                        this.setCancelled((boolean)(2 ^ 3));
                                        return;
                                    }
                                    break block21;
                                }
                                v3 = (Boolean)var1_1.booleanSetting_13.getValue();
                            }
                            if (var4_3 == null) break block31;
                            if (!v3) ** GOTO lbl-1000
                            var16_9 = Globals.Minecraft;
                            var19_10 = var16_9.player;
                            v4 = ((Entity)var19_10).method_5854();
                            if (var4_3 != null) {
                                ** if (v4 == null) goto lbl-1000
lbl-1000:
                                // 1 sources

                                {
                                    var22_11 = this;
                                    var25_12 = Globals.Minecraft;
                                    var28_13 = var25_12.player;
                                    var32_14 = ((Entity)var28_13).method_5854();
                                    var31_15 = ((EventRenderEntity)var22_11).getEntity();
                                    v3 = var31_15.equals((Object)var32_14);
                                    if (var4_3 != null) {
                                        if (v3) {
                                            this.setCancelled((boolean)(3 >> 1));
                                            return;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    } else {
                                        ** GOTO lbl85
                                    }
lbl85:
                                    // 2 sources

                                    ** GOTO lbl89
                                }
                            }
                            ** GOTO lbl88
lbl-1000:
                            // 4 sources

                            {
                                v4 = var5_5;
lbl88:
                                // 2 sources

                                v3 = v4 instanceof ArmorStand;
                            }
                        }
                        if (var4_3 == null) break block32;
                        if (!v3) break block33;
                        if (((Boolean)var1_1.booleanSetting_16.getValue()).booleanValue()) {
                            this.setCancelled((boolean)(4 ^ 5));
                            return;
                        }
                        break block21;
                    }
                    v3 = (Boolean)var1_1.booleanSetting.getValue();
                }
                if (var4_3 != null) {
                    if (v3) {
                        v3 = var5_5 instanceof Projectile;
                        if (var4_3 != null) {
                            if (v3) {
                                this.setCancelled((boolean)(3 & 5));
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v3 = (Boolean)var1_1.booleanSetting_2.getValue();
                    }
                }
                if (var4_3 == null) break block34;
                if (!v3) break block21;
                v3 = var5_5 instanceof ExperienceOrb;
            }
            if (v3) {
                this.setCancelled((boolean)(4 ^ 5));
            }
        }
    }

    @Subscribe
    private void setUtil4(Util4 object) {
        block0: {
            long l = longValue ^ 0x1D38A5EE0136L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_27.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
        }
    }

    @Subscribe
    private void setEvent(org.rusherhack.client.impl.events.game.Event object) {
        block0: {
            long l = longValue ^ 0x7E9FA3DC587FL;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_7.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventRender2D(EventRender2D object) {
        block4: {
            block5: {
                Object object2;
                long l;
                block6: {
                    l = longValue ^ 0x530EF0C3D4EBL;
                    String string = Search.getString();
                    NoRender noRender = object3;
                    Object object3 = object;
                    object = noRender;
                    ((NoRender)object).intValue = 2 & 5;
                    if (!((Boolean)((NoRender)object).booleanSetting_5.getValue()).booleanValue()) break block4;
                    object3 = ((IMixinGui)Globals.Minecraft.gui).getOverlayMessageString();
                    if (!((Boolean)((NoRender)object).booleanSetting_37.getValue()).booleanValue()) break block5;
                    object2 = object3;
                    if (string == null) break block6;
                    if (object2 == null) break block5;
                    object2 = object3;
                }
                long cfr_ignored_0 = 0x21858881AB5D176EL ^ l;
                if (!object2.getString().toLowerCase().contains("2b2t.org")) {
                    return;
                }
            }
            Globals.Minecraft.gui.method_1758(null, 5 >> 3);
        }
    }

    @Subscribe
    private void setEventRenderEntityItemFrameParts(EventRenderEntity$ItemFrameParts object) {
        long l = longValue ^ 0x517228C67396L;
        String string = Search.getString();
        NoRender noRender = object2;
        Object object2 = object;
        object = noRender;
        int n = ((Boolean)((NoRender)object).booleanSetting_33.getValue()).booleanValue();
        if (string != null) {
            if (n == 0) {
                return;
            }
            n = CipherUtil8.listOfInt[((EventRenderEntity$ItemFrameParts)object2).getPart().ordinal()];
        }
        switch (n) {
            case 1: {
                boolean bl;
                block4: while (true) {
                    bl = false;
                    do {
                        if (bl) continue block4;
                        bl = (Boolean)((NoRender)object).booleanSetting_23.getValue();
                    } while (string == null);
                    break;
                }
                ((EventCancellable)object2).setCancelled(bl);
                return;
            }
            case 2: {
                ((EventCancellable)object2).setCancelled((Boolean)((NoRender)object).booleanSetting_24.getValue());
            }
        }
    }

    public NoRender() {
        long l = longValue ^ 0x63FB56C9FB1FL;
        long cfr_ignored_0 = 0x463ECA78984B488DL ^ l;
        long cfr_ignored_1 = 0x83D54CB4B2D1537L ^ l;
        super("NoRender", "Prevents rendering of certain things", ModuleCategory.RENDER);
        NoRender noRender = this;
        long cfr_ignored_2 = 0x6D0C66919104A020L ^ l;
        this.nullSetting_3 = new NullSetting("Player");
        NoRender noRender2 = this;
        long cfr_ignored_3 = 0x26226C2081064513L ^ l;
        noRender.booleanSetting_38 = new BooleanSetting("Overlays", (3 & 5) != 0);
        NoRender noRender3 = this;
        long cfr_ignored_4 = 0x12F916680291511CL ^ l;
        this.booleanSetting_27 = new BooleanSetting("Bobbing", 3 >> 2);
        NoRender noRender4 = this;
        long cfr_ignored_5 = 0x16BA7F93E9A600B1L ^ l;
        this.booleanSetting_10 = new BooleanSetting("Hurtcam", 3 >> 2);
        NoRender noRender5 = this;
        long cfr_ignored_6 = 0x15B5BE6A0694C943L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Blindness", 3 >> 1);
        NoRender noRender6 = this;
        long cfr_ignored_7 = 0x481AF6161CB57330L ^ l;
        this.booleanSetting_14 = new BooleanSetting("TotemPop", 3 >> 1);
        NoRender noRender7 = this;
        long cfr_ignored_8 = 0x2D14178C3E3AA9DAL ^ l;
        this.nullSetting_1 = new NullSetting("UI");
        NoRender noRender8 = this;
        long cfr_ignored_9 = 0x1B64C1611EF6B03AL ^ l;
        this.booleanSetting_15 = new BooleanSetting("Background", 5 >> 3);
        NoRender noRender9 = this;
        long cfr_ignored_10 = 0x77ED360D2316B5ADL ^ l;
        this.booleanSetting_20 = new BooleanSetting("Scoreboard", (2 & 5) != 0);
        NoRender noRender10 = this;
        long cfr_ignored_11 = 0x7D5733B8D24B1733L ^ l;
        this.booleanSetting_31 = new BooleanSetting("PotionOverlay", 3 >> 1);
        NoRender noRender11 = this;
        long cfr_ignored_12 = 0x764633DA182BF8C0L ^ l;
        this.booleanSetting_18 = new BooleanSetting("PotionInventory", 3 >> 2);
        NoRender noRender12 = this;
        long cfr_ignored_13 = 0x126E8D83D8EBB4E1L ^ l;
        this.booleanSetting_9 = new BooleanSetting("ToastNotifications", (4 ^ 5) != 0);
        NoRender noRender13 = this;
        long cfr_ignored_14 = 0x74140B842E97F908L ^ l;
        this.booleanSetting_5 = new BooleanSetting("ActionText", 5 >> 2);
        NoRender noRender14 = this;
        long cfr_ignored_15 = 0x4BB5351CCC84805BL ^ l;
        this.booleanSetting_37 = new BooleanSetting("Only2b2t", 3 >> 1);
        NoRender noRender15 = this;
        long cfr_ignored_16 = 0x7D84935C5CCBAEECL ^ l;
        this.nullSetting_4 = new NullSetting("Entities");
        NoRender noRender16 = this;
        long cfr_ignored_17 = 0x552BBEF9990D3FE6L ^ l;
        this.booleanSetting_4 = new BooleanSetting("NoCluster", (3 ^ 3) != 0);
        NoRender noRender17 = this;
        long cfr_ignored_18 = 0x6289457B01A5E31L ^ l;
        this.numberSetting_2 = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        NoRender noRender18 = this;
        long cfr_ignored_19 = 0x1602AD77414B1283L ^ l;
        long cfr_ignored_20 = 0x3A02572AB450016AL ^ l;
        long cfr_ignored_21 = 0xDB1F097DA70B90EL ^ l;
        this.setting = new NumberSetting<Integer>("Opacity", 100, 3 ^ 3, 255);
        NoRender noRender19 = this;
        long cfr_ignored_22 = 0x2B6C4D5180AF2739L ^ l;
        this.booleanSetting_8 = new BooleanSetting("Armor", (2 & 5) != 0);
        NoRender noRender20 = this;
        long cfr_ignored_23 = 0x721850885E13F8AEL ^ l;
        this.booleanSetting_33 = new BooleanSetting("ItemFrames", 3 >> 2);
        NoRender noRender21 = this;
        long cfr_ignored_24 = 0x22FE113C0908CC4L ^ l;
        long cfr_ignored_25 = 0x5ECC9DBBA94530E0L ^ l;
        this.numberSetting = new NumberSetting<Float>("OccludeDistance", "Item frames further than this distance will be hidden", Float.valueOf(180.0f), Float.valueOf(0.0f), Float.valueOf(180.0f)).incremental(1.0);
        NoRender noRender22 = this;
        long cfr_ignored_26 = 0xC00762C9D4857C4L ^ l;
        this.booleanSetting_23 = new BooleanSetting("Entity", (2 ^ 3) != 0);
        NoRender noRender23 = this;
        long cfr_ignored_27 = 0x39C0C324AEB28C2FL ^ l;
        this.booleanSetting_24 = new BooleanSetting("Item", (2 ^ 3) != 0);
        NoRender noRender24 = this;
        long cfr_ignored_28 = 0xD2CE8067276CE05L ^ l;
        this.booleanSetting_6 = new BooleanSetting("MapDecorations", (2 & 5) != 0);
        NoRender noRender25 = this;
        long cfr_ignored_29 = 0x313DE1E41642457FL ^ l;
        this.booleanSetting_36 = new BooleanSetting("FallingBlocks", (3 & 4) != 0);
        NoRender noRender26 = this;
        long cfr_ignored_30 = 0x729675A892366A26L ^ l;
        this.booleanSetting_11 = new BooleanSetting("Items", (2 & 5) != 0);
        NoRender noRender27 = this;
        long cfr_ignored_31 = 0x43876CCAFE2E67C3L ^ l;
        this.booleanSetting_13 = new BooleanSetting("RidingEntity", (2 & 5) != 0);
        NoRender noRender28 = this;
        long cfr_ignored_32 = 0x17734EEA63264938L ^ l;
        this.booleanSetting_16 = new BooleanSetting("ArmorStands", (2 & 5) != 0);
        NoRender noRender29 = this;
        long cfr_ignored_33 = 0x31027CA8E08911DFL ^ l;
        this.booleanSetting = new BooleanSetting("Projectiles", (3 ^ 3) != 0);
        NoRender noRender30 = this;
        long cfr_ignored_34 = 0xEF886F09E69B9F5L ^ l;
        this.booleanSetting_2 = new BooleanSetting("XP", 5 >> 3);
        NoRender noRender31 = this;
        long cfr_ignored_35 = 0x184647B559AF85F9L ^ l;
        this.nullSetting_2 = new NullSetting("World");
        NoRender noRender32 = this;
        long cfr_ignored_36 = 0x17CADC98E04B39A6L ^ l;
        this.booleanSetting_7 = new BooleanSetting("Weather", (4 ^ 5) != 0);
        NoRender noRender33 = this;
        long cfr_ignored_37 = 0x6ED4C7C083E76871L ^ l;
        this.booleanSetting_34 = new BooleanSetting("EndFlashes", 5 >> 2);
        NoRender noRender34 = this;
        long cfr_ignored_38 = 0x6A79F531967B9A3FL ^ l;
        this.booleanSetting_19 = new BooleanSetting("Fog", (3 ^ 3) != 0);
        NoRender noRender35 = this;
        long cfr_ignored_39 = 0x30121F278D97480BL ^ l;
        this.booleanSetting_29 = new BooleanSetting("CaveCulling", 3 >> 2);
        NoRender noRender36 = this;
        long cfr_ignored_40 = 0x2AB2DA6249B05CC2L ^ l;
        this.booleanSetting_32 = new BooleanSetting("BeaconBeams", (3 & 4) != 0);
        NoRender noRender37 = this;
        long cfr_ignored_41 = 0x734F70309C01786FL ^ l;
        this.booleanSetting_30 = new BooleanSetting("BlockEntityLimit", 5 >> 3);
        NoRender noRender38 = this;
        long cfr_ignored_42 = 0x5D68BE3F7D2853FAL ^ l;
        long cfr_ignored_43 = 0x34D50D45D7B89966L ^ l;
        long cfr_ignored_44 = 0x415D74F76877BEEBL ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("Limit", 1000, 3 >> 2, 5000);
        NoRender noRender39 = this;
        long cfr_ignored_45 = 0x75EF1E0A7E27735L ^ l;
        long cfr_ignored_46 = 0x346BBDED923A0687L ^ l;
        long cfr_ignored_47 = 0x1267F34A2364AE32L ^ l;
        this.numberSetting_3 = new NumberSetting<Integer>("Range", 256, 3 >> 2, 256);
        NoRender noRender40 = this;
        long cfr_ignored_48 = 0x999DD48C4E99E2DL ^ l;
        this.booleanSetting_26 = new BooleanSetting("SignText", 3 >> 2);
        NoRender noRender41 = this;
        long cfr_ignored_49 = 0x22FD2A7C21072854L ^ l;
        this.nullSetting = new NullSetting("Particles");
        NoRender noRender42 = this;
        long cfr_ignored_50 = 0x5CAD1A45FD786677L ^ l;
        this.booleanSetting_12 = new BooleanSetting("Fireworks", 3 >> 1);
        NoRender noRender43 = this;
        long cfr_ignored_51 = 0x1358525234BFBFF2L ^ l;
        this.booleanSetting_35 = new BooleanSetting("Barriers", (2 & 5) != 0);
        NoRender noRender44 = this;
        long cfr_ignored_52 = 0x247446C1990E9D6EL ^ l;
        this.booleanSetting_21 = new BooleanSetting("Explosions", (3 ^ 3) != 0);
        NoRender noRender45 = this;
        long cfr_ignored_53 = 0x498E7168E20637DDL ^ l;
        this.booleanSetting_3 = new BooleanSetting("BlockBreak", 3 >> 2);
        NoRender noRender46 = this;
        long cfr_ignored_54 = 0x7B3C92946A019431L ^ l;
        this.booleanSetting_39 = new BooleanSetting("Eating", 3 >> 2);
        NoRender noRender47 = this;
        long cfr_ignored_55 = 0xB717A02D3C329EAL ^ l;
        this.booleanSetting_17 = new BooleanSetting("Criticals", (2 & 5) != 0);
        NoRender noRender48 = this;
        long cfr_ignored_56 = 0x1536A9093C783C93L ^ l;
        this.booleanSetting_28 = new BooleanSetting("PotionEffects", (3 ^ 3) != 0);
        NoRender noRender49 = this;
        long cfr_ignored_57 = 0x285AFBE24D0B49C6L ^ l;
        this.booleanSetting_25 = new BooleanSetting("TotemPops", (2 & 5) != 0);
        NoRender noRender50 = this;
        long cfr_ignored_58 = 0x6FA948885280585FL ^ l;
        this.booleanSetting_22 = new BooleanSetting("Sprinting", 3 >> 2);
        NoRender noRender51 = this;
        long cfr_ignored_59 = 0x4DE8C94F05BCCDF5L ^ l;
        this.booleanSetting_40 = new BooleanSetting("FallingLeaves", (3 ^ 3) != 0);
        NoRender noRender52 = this;
        noRender52.intValue = 3 ^ 3;
        NoRender.noRender = noRender52;
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = this.booleanSetting_38;
        settingArray[3 >> 1] = this.booleanSetting_27;
        settingArray[2] = this.booleanSetting_10;
        settingArray[3] = this.booleanSetting_1;
        settingArray[4] = this.booleanSetting_14;
        noRender52.nullSetting_3.addSubSettings(settingArray);
        String string = Search.getString();
        long cfr_ignored_60 = 0x260C72D25C6C85C8L ^ l;
        Setting[] settingArray2 = new Setting[6];
        settingArray2[3 & 4] = this.booleanSetting_15;
        settingArray2[4 ^ 5] = this.booleanSetting_20;
        settingArray2[2] = this.booleanSetting_31;
        settingArray2[3] = this.booleanSetting_18;
        settingArray2[4] = this.booleanSetting_9;
        settingArray2[5] = this.booleanSetting_5;
        this.nullSetting_1.addSubSettings(settingArray2);
        String string2 = string;
        long cfr_ignored_61 = 0x2BFC11AD0CBFB64AL ^ l;
        Setting[] settingArray3 = new Setting[8];
        settingArray3[5 >> 3] = this.booleanSetting_8;
        settingArray3[4 ^ 5] = this.booleanSetting_33;
        settingArray3[2] = this.booleanSetting_36;
        settingArray3[3] = this.booleanSetting_11;
        settingArray3[4] = this.booleanSetting_13;
        settingArray3[5] = this.booleanSetting_16;
        long cfr_ignored_62 = 0x7C63991A593D61F0L ^ l;
        settingArray3[6] = this.booleanSetting;
        long cfr_ignored_63 = 0x63C19F6D68878F31L ^ l;
        settingArray3[7] = this.booleanSetting_2;
        this.nullSetting_4.addSubSettings(settingArray3);
        long cfr_ignored_64 = 0x1C580904B181813AL ^ l;
        Setting[] settingArray4 = new Setting[7];
        settingArray4[5 >> 3] = this.booleanSetting_7;
        settingArray4[3 & 5] = this.booleanSetting_34;
        settingArray4[2] = this.booleanSetting_19;
        settingArray4[3] = this.booleanSetting_32;
        settingArray4[4] = this.booleanSetting_29;
        settingArray4[5] = this.booleanSetting_30;
        long cfr_ignored_65 = 0x7C63991A593D61F0L ^ l;
        settingArray4[6] = this.booleanSetting_26;
        this.nullSetting_2.addSubSettings(settingArray4);
        long cfr_ignored_66 = 0x365B71F5983B333DL ^ l;
        Setting[] settingArray5 = new Setting[10];
        settingArray5[5 >> 3] = this.booleanSetting_12;
        settingArray5[2 ^ 3] = this.booleanSetting_35;
        settingArray5[2] = this.booleanSetting_21;
        settingArray5[3] = this.booleanSetting_3;
        settingArray5[4] = this.booleanSetting_39;
        settingArray5[5] = this.booleanSetting_17;
        long cfr_ignored_67 = 0x7C63991A593D61F0L ^ l;
        settingArray5[6] = this.booleanSetting_28;
        long cfr_ignored_68 = 0x1C580904B181813AL ^ l;
        settingArray5[7] = this.booleanSetting_25;
        long cfr_ignored_69 = 0x54D6E508774671EBL ^ l;
        settingArray5[8] = this.booleanSetting_22;
        long cfr_ignored_70 = 0x4A173F8D6CA19992L ^ l;
        settingArray5[9] = this.booleanSetting_40;
        this.nullSetting.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[2];
        settingArray6[2 & 5] = this.numberSetting_1;
        settingArray6[3 >> 1] = this.numberSetting_3;
        this.booleanSetting_30.addSubSettings(settingArray6);
        Setting[] settingArray7 = new Setting[4];
        settingArray7[3 >> 2] = this.numberSetting;
        settingArray7[2 ^ 3] = this.booleanSetting_23;
        settingArray7[2] = this.booleanSetting_24;
        settingArray7[3] = this.booleanSetting_6;
        this.booleanSetting_33.addSubSettings(settingArray7);
        Setting[] settingArray8 = new Setting[5 >> 2];
        settingArray8[5 >> 3] = this.booleanSetting_37;
        this.booleanSetting_5.addSubSettings(settingArray8);
        Setting[] settingArray9 = new Setting[5];
        settingArray9[3 ^ 3] = this.nullSetting_3;
        settingArray9[3 & 5] = this.nullSetting_1;
        settingArray9[2] = this.nullSetting_4;
        settingArray9[3] = this.nullSetting_2;
        settingArray9[4] = this.nullSetting;
        this.registerSettings(settingArray9);
        if (string2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    @Subscribe
    private void setEventRenderFog(EventRenderFog object) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x7314B0824505L;
                String string = Search.getString();
                NoRender noRender = object2;
                Object object2 = object;
                object = noRender;
                bl = (Boolean)((NoRender)object).booleanSetting_19.getValue();
                if (string == null) break block1;
                if (!bl) break block2;
                bl = ((EventRenderFog)object2).getclass_758class_4596().equals(FogRenderer.class_4596.WORLD);
            }
            if (bl) {
                Object object3 = object2;
                ((EventRenderFog)object3).setFloat_11(-1.0f);
                ((EventRenderFog)object3).setFloat_4(1000000.0f);
            }
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventRenderBlockEntity(EventRenderBlockEntity object) {
        block8: {
            block7: {
                block6: {
                    block5: {
                        boolean bl;
                        block4: {
                            long l = longValue ^ 0x47EAC431B5C1L;
                            String string = Search.getString();
                            NoRender noRender = object2;
                            Object object2 = object;
                            object = noRender;
                            bl = (Boolean)((NoRender)object).booleanSetting_30.getValue();
                            if (string == null) break block4;
                            if (!bl) break block5;
                            bl = ((EventRenderBlockEntity)object2).isWorldRender();
                        }
                        if (bl) break block6;
                    }
                    return;
                }
                Object object3 = object;
                if (((NoRender)object3).intValue >= (Integer)((NoRender)object3).numberSetting_1.getValue()) break block7;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Object object4 = object2;
                BlockEntity class_25862 = ((EventRenderBlockEntity)object4).getBlockEntity();
                if (!(((Entity)class_7462).method_73189().method_1022(Vec3.method_24953((Vec3i)class_25862.method_11016())) > (double)((Integer)((NoRender)object).numberSetting_3.getValue()).intValue())) break block8;
            }
            ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
            return;
        }
        ((NoRender)object).intValue += 5 >> 2;
    }

    public void setCallbackInfo_2(CallbackInfo object) {
        block0: {
            long l = longValue ^ 0x27E039C1BF60L;
            NoRender noRender = noRender2;
            NoRender noRender2 = object;
            object = noRender;
            if (!((Boolean)object.booleanSetting_32.getValue()).booleanValue()) break block0;
            noRender2.cancel();
        }
    }

    @Subscribe
    private void setEventRenderScreenBackground(EventRenderScreen$Background object) {
        block0: {
            long l = longValue ^ 0x3E2D098BB560L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_15.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled((3 & 5) != 0);
        }
    }

    @Subscribe
    private void setUtil2(Util2 object) {
        block0: {
            long l = longValue ^ 0xF1B937764DAL;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_10.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled(5 >> 2);
        }
    }

    public void setCallbackInfoReturnable(CallbackInfoReturnable<Iterable<MapDecoration>> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x5A900613D04FL;
                String string = Search.getString();
                CallbackInfoReturnable<Iterable<MapDecoration>> callbackInfoReturnable2 = callbackInfoReturnable3;
                CallbackInfoReturnable<Iterable<MapDecoration>> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                bl = (Boolean)callbackInfoReturnable.booleanSetting_33.getValue();
                if (string == null) break block1;
                if (!bl) break block2;
                bl = (Boolean)callbackInfoReturnable.booleanSetting_6.getValue();
            }
            if (bl) {
                callbackInfoReturnable3.setReturnValue(List.of());
            }
        }
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            block2: {
                long l = longValue ^ 0x7354CC0A8A34L;
                String string = Search.getString();
                NoRender noRender = object2;
                Object object2 = object;
                object = noRender;
                boolean bl = (Boolean)((NoRender)object).booleanSetting_1.getValue();
                if (string == null) break block2;
                if (!bl) break block3;
                Minecraft class_3102 = Globals.Minecraft;
                Holder class_68802 = MobEffects.NAUSEA;
                LocalPlayer class_7462 = class_3102.player;
                bl = ((LivingEntity)class_7462).method_6016(class_68802);
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            Holder class_68803 = MobEffects.BLINDNESS;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            ((LivingEntity)ChatTypeDecoration).method_6016(class_68803);
            Minecraft SaveAllCommand = Globals.Minecraft;
            Holder class_68804 = MobEffects.DARKNESS;
            LocalPlayer class_7464 = SaveAllCommand.player;
            ((LivingEntity)class_7464).method_6016(class_68804);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setStringBufferUtil2(StringBufferUtil2 var1_1) {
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
    private void setUtil5(Util5 object) {
        block0: {
            long l = longValue ^ 0x67D2C21B8467L;
            NoRender noRender = object2;
            Object object2 = object;
            object = noRender;
            if (!((Boolean)((NoRender)object).booleanSetting_21.getValue()).booleanValue()) break block0;
            ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        NoRender.longValue = VectorUtil.calcUtil3_2(-844146149918553947L, 4725632886467155053L, MethodHandles.lookup().lookupClass()).calcLong_10(47703935737692L);
                        NoRender.listOfObject = new Object[177];
                        NoRender.listOfString_2 = new String[177];
                        NoRender.doVoid_413();
                        NoRender.map = new HashMap<K, V>(13);
                        var11 = NoRender.longValue ^ 25082639861135L;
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
                        var20_3 = new String[55];
                        var18_4 = 0;
                        var17_5 = "x\u001a\u0015\u00ac\u00a8\u00a5\u00b2\u0003\u00fd$\u0001\u0017\u00d6\u00a1\u00f5h fM\u0086,\u00dfR\u0012\u0098\u00a3\u0014\u00c3x\u0001XM\u00a9\u00e0\u00be\u00f1Y\u00d1\u00e20:\u0089\u0016\u0016\u00bd@\u00d4\u001dM\u0010\u00ba\u0006S>\u000b\u001fR\u0084S\u00eaU1C@\u00bf\u00be('N\u00dfE\u0019+\u008f$\u00f7e\u00b3\"+\u00d5[u\u00bb\u00ef\u0086,\u000b^\u00c5\u00adG\u00dcP\\\u00dcU\u00e8\u00bfO[\u00f7U\u0016z\u00c5\u00a1\u0018\u0085\u00e3|\u00d1\u00f4\u009eJ\u00a4\u00d6\u00d2\u00d1\u0098\u00f5\u00a1\u00ddm+UFg\u009a\u0012@\u00de n\u00c4o(\u00ca\u00f15\u00d0\u00a2\u008c\u00c95\u0084\"\u0014BC\u0089\u001e{\u00d7\u00fevp8\u00b0S\u00c95\u00f9\"\u00f9\u0010Nn\u0084\u00ec\u000e\u001c\u009aL;qw\u00ce\u00d1.\u00fb,\u0018\u00c9\u00fbP}u\u0013-\u00fbb3\u0014\u00b4Ml\u0004Y\u0091\u0089/\u00b0\u00c0\u00e9\u00e9\u000e\u0018G)\u00d1XUr\u007f\u008c\u00a9)9\u009f\u00e43P\u008e\u00c1@'\u00e3\u001a:a\u00a1\u0018R\u00f1 \u00fcg[\u00fb\u00c4'\u001a\u00cfW9\u009a\u00ca\u0088\u00e2n\u001c\u00be^*\u0085\u0000 \u009c\u00e4'\u000f)\u00a8\u001d\u0013\u00af)8\u009a\u00e8h0z\u00a7\u0011l\u0086\u0090\u00ad\u00a1\u00b7\u008f<\u00b4\u00cc\u00e8K\u00c4b \u008c\u00e3\u00ff,e.\u00d5\u0007\u00bc\u00b1\u00c2Of\u008b0\u00fe\u00e8\u00ae\u00f4\u0010\u001e\u00cb\u001dYda\u00c8\u0018\u00fe\u00cf\u00fa\u009c\u0010\u00f4\u0092\\\u00cdf%E\u00f6<\u00e5$\u00905\u009e\u00a2d Ui\u00eb\t\u00b1\u00f5g\u00aaR\u0005\u008c\u00fe)\u008b\u00ca\u008d!.\u00e0;P\u008a]\r\u00d9N\u0090\u00f4\u00c5\u00c9F{\u0018\u00f7->\u00aaX\u0094\u00a6\u00c2\u0001\u00e9\u00c9_/\u00bc\u00c12\u0090~8/5,a\u00c0 \u00be\u00ae>O\u00d5s\u001c\u00c5\u00063\u00dd\u00c8\u00fc\u009b\u00921D\u00c1\u00ef\u0087\u00eb\u00bd\u0089\u0019\u00be\u00ad\u00f4\u00cd.\u009e\u009b7\u0010\u009db\u000f\u00e3\"\u0000)\u00b1\u0017\u00b1\u00e9\u0085\u008fU\u00f8\u008a\u0018\u00f9\u001f\u00d9\u00fb+\u00dc%\u001483\b\u00bcU\u00c2\u00cf&[\u0092\"\"\u009f\u00abS\u001c\u0010\u00f5\u00d2)(0 \u00ae\u0014\u000e*\u00fe\u00ac\u008e\u009f\u00f9\u00f9 \u00f4M\b/\u00c6s7\u00a1\u0016\u00cf#\u00edW\u0007r\u00ea`\u00f3^\u00cd\u00ab\u00ff\u00a6\u007f\u00cd\u008dB\u00b3\u00e3F4\u00c2 E\u00ad\u0002@D\u0006\u0004\u00a5@%\u00ce\u0014r\u0088\u0013\b\n\u00e5^F\u0001\u00dfbe\\p\u00055\u00a5\u00f84\u000f \u00e9\b\u0088\u0081\u00f2\u00c9\u00c9\u00d5\t\u00ff3l\u0089\u00f6\u0094\u0000\u00c1\u00a0A\u00f1G\u001d\u00a7\u00af\"\u00f7\u00b5\t\u0085\u00a1\u00a01\u0010\u0010\u00ea\u00d9\u008dS+\u00ed\u0086\u00a4^\u0080\u00b5\u00a4\u00dc7\u00d8\u0010L@\u00fb\u00c2\u00bfr8\u00ba\u00c5\u00b7f`\u00b9\u0007[\u00bf\u0010\u00fb\u00ba\u00ec'V\u00c3\u00cd\u00b7\u00dd4\u0081\u008a\u00cd\u009f\u0087K o\u001cdL\u00b5\u00b9h\u009d\u00f0A1\u00cdHM\u0086+8\u00c2%)Vrk\u000b\u00efC\u00a6S+1c2@\u00ce7\u00b9\u0016lo)\u001fV\n\u001di\u00aeK![5Y\u009aQt\u0095\u00d5\u008a\u00918\u0011\u00f60kS\u00f9\u00b3\u00f9\u00fe\u00dd\u00eb\u00fc\u00ef\u00bd\u0007}\u00d7\u008ev\u00f2N\u008d\u00a0W\u001e\u00ebE\u00e9\u00d5D\u0017Z\u00ce\u00eb\u009f\n`\u00b0\u0018\u0088\r\u009e\u00a8\u0006\u00a7\u00f3\u00ad\u00d1\u008a\u00cdzg2\u00d5#\u00fc\u0013\u008f\u0006+KR\u00a4\u0010\u00b7U<7~N\u00a4\u00e0L\u00ef\u008e\u00a94\u001c\u0083\u00e8\u0018iU\u00df\u00be\u00182v2m\u001b}\u009ek\u00e0\u00cbv\u0084(\u0003d?P\u00cd\u00aa T2\u00bd2~\u00c7\u00eeCB\u00cb\u00bb\u00f4U\u0084W\u0016\u00cas\u0007\u00ad\u00c4\u000b;qS\u00d5r\u00c0\u0013e\u00a4% \u00a1\u00bf;\u00b9:\u00e2\u0006\u0019\u0086{\u00feJ\u00c7>Ew\u00edw\u00d8(t,\u00b4'\u00e9\u00fa\u00d6\u00b4\u00f3\u00be\u00a6\u0083\u0010%\u00d6U\u00df\u001e\u00e8Q\u00ba\u009eC\u00cevF\u00eb\u007f\u001c Z\u00ff\u001e\u00e8\u00b7\u0095\u008a\u000f\u00b1f\u00e7\u00b1\u00dcL\u00aa;\u001f\u000f(60\u00b7\u001e\u009a\u0016\u0002Aw\u00e1Y\r\u001e \u00a5\u00013\u0095do\u00ae\u009b\u0005\"\u00c8H\u00b4\u00b1\u0086\u0094\u00d1Q\u00caI`Js\u00a6\u0096\u008cGu\u00e0\u009cb\u00e1 .\u00c6\u00ed\u008a#d\u00aa\u00e2\u001b\u001e\u0087\u00ce\u00e2\u00ea\u00f2\u00b0\u00a2;[%*\u0084yy\u008c\u0088\u009e\u00fa\u00e8\u0002\u0087\u00bf c\u00aa\u00b1\u00e7\u00ea\u0005\u0088\u00e3\u0011A!\u00a5 \u00c9*\u00f3\u00c1\u0007\u0088\u00a85\u00f9\u00ec\u00dd\u00a7\u0080\u00ba\n\u00ca\u00d5\u00c0R\u0018[M\u009d6\u0013\u0015}i\u00cfu\u0016\u0099]\u0083\u009f\u00d6\u0013\u0010h<\u0096\u0089\t\u00c1 G\u009d\u00edU\u00c2Z\u00c9\u00bc`\u00afmayv\u00e2\u00f6N\u001e\u00e3cT\u0011z\u00c6mI]\u0092\u0017\u00e2VQ\u0010\u00afd\u00bf*\u00ec\u00b3M\u00ac\u009d$\u00ca\u00fc\u007f\u0084\"\u00a2\u0018e?\u00d5U\u0086\u00d7\u00f33\u000f\u0082\u0007\"\u00a8\rw\u00d0\u001dd`kV\u00ecK\u0081\u0010\u00a0\u00d0\u00a10\u00c0|\u00ad\u0004R\u0081O\u0001\u009dY^u\u0010nS!j\rrr3\u00b6\u0000\u0087\u00e7\u009fP\u0095\u008c(\u001fzb\u00aaY!\u000e\u00f4^\u00ae=l\u00cc|5 \u00ea\u0085\u00af~Z\u008e\u00f0\n~\u00e0\u00b9\u00a1\u00a8\u00d7\u00c4\u008bs\u00fe\u00adB\u0088\u0001\u00ab\u00ea Q\u00eeu\u00da\u00cbKZ\u00fd\u0088^b\u00bc\u00ca\u0088\u007f\u00f2\u0000\u0090\u0004i\u00bf\u0011\u0080\u00d6\u0086\u00d3D\t^e\u00d1\u0013\u0010\u00e6\u00ec\u00acfc \u00dd\u0082\u00f5\u001b>}\u0019\u0010<\u0017 \u00afM\u0014l\u00bb1>\u0085ZjW:\u00ecu\u00f0\u00e0\u00ec\u001c\u001fRV\u00b3\u0002\u00a5\\\u00af%s*\u00c7\u0083> \u00eb\u00a9\u0083\u00c7\u0017A\u008e\u00fa8\u00ef]\u00fbu\u0098\u00d0\u0094<J\u00c7\u0086\u001dN\\\u00cf~'\u001bf\b-u$\u0018/>A\u0099\u001b\u00aei\u00012\u00fa_E\u00dat\u0013\u007f\u00f1\u0094vE\u00e6\u0016\u009a\u0081`\u00ed\"'\u00ddh}&\u00df$\u0099\u000f\u00bav\u00be5S\u00f5_d\u00134ae\u00a0+\u00b6Y\u001f\u00e0t\u00b8\b\u00e8\u008b\u00f2\u00e3X\u00dd\u00ef4\u0090\u00c8\u00b1tQ\u0018w\u00f8;\u00ba\u0007\u00c2\u0096\u00961\u00bf\u00ea\u0016\u008d\u00ba[\u008cN\u00eaF\u00c5\u00e8%C/\u008f\u009e\u00f8\u00e26p\u001b\u009c\u00f6N=\u001d\u00c8\u0089\u00c6\u00c8\u000f*\u009e\u00be\u00e3;\u00ec\u009972 \u00fe\u00c91\u00b6\u0000\u00f0c\u00f4\u00e0B\u00fb\u0003\u00a4N\u0097N\u00d0\u00b2\rH\u00c7\u00cd\u0098h\u00abIuL.)\rJ\u0010\u00cfe\u0013/\u00ea\u00dfCf\u00ac\u00cb\u00fbnH\u00f5\u00a7\u0095 \u0099-!=u\u00bb-Z\u00a5\u0081\u000e\u008e>\u0012G\u00dfu\u00a5\t\u00e69\u009e\u00ba\r\u0082\u0015\u00cd\u007f\u0018\u00b3Z\u008a";
                        var19_6 = "x\u001a\u0015\u00ac\u00a8\u00a5\u00b2\u0003\u00fd$\u0001\u0017\u00d6\u00a1\u00f5h fM\u0086,\u00dfR\u0012\u0098\u00a3\u0014\u00c3x\u0001XM\u00a9\u00e0\u00be\u00f1Y\u00d1\u00e20:\u0089\u0016\u0016\u00bd@\u00d4\u001dM\u0010\u00ba\u0006S>\u000b\u001fR\u0084S\u00eaU1C@\u00bf\u00be('N\u00dfE\u0019+\u008f$\u00f7e\u00b3\"+\u00d5[u\u00bb\u00ef\u0086,\u000b^\u00c5\u00adG\u00dcP\\\u00dcU\u00e8\u00bfO[\u00f7U\u0016z\u00c5\u00a1\u0018\u0085\u00e3|\u00d1\u00f4\u009eJ\u00a4\u00d6\u00d2\u00d1\u0098\u00f5\u00a1\u00ddm+UFg\u009a\u0012@\u00de n\u00c4o(\u00ca\u00f15\u00d0\u00a2\u008c\u00c95\u0084\"\u0014BC\u0089\u001e{\u00d7\u00fevp8\u00b0S\u00c95\u00f9\"\u00f9\u0010Nn\u0084\u00ec\u000e\u001c\u009aL;qw\u00ce\u00d1.\u00fb,\u0018\u00c9\u00fbP}u\u0013-\u00fbb3\u0014\u00b4Ml\u0004Y\u0091\u0089/\u00b0\u00c0\u00e9\u00e9\u000e\u0018G)\u00d1XUr\u007f\u008c\u00a9)9\u009f\u00e43P\u008e\u00c1@'\u00e3\u001a:a\u00a1\u0018R\u00f1 \u00fcg[\u00fb\u00c4'\u001a\u00cfW9\u009a\u00ca\u0088\u00e2n\u001c\u00be^*\u0085\u0000 \u009c\u00e4'\u000f)\u00a8\u001d\u0013\u00af)8\u009a\u00e8h0z\u00a7\u0011l\u0086\u0090\u00ad\u00a1\u00b7\u008f<\u00b4\u00cc\u00e8K\u00c4b \u008c\u00e3\u00ff,e.\u00d5\u0007\u00bc\u00b1\u00c2Of\u008b0\u00fe\u00e8\u00ae\u00f4\u0010\u001e\u00cb\u001dYda\u00c8\u0018\u00fe\u00cf\u00fa\u009c\u0010\u00f4\u0092\\\u00cdf%E\u00f6<\u00e5$\u00905\u009e\u00a2d Ui\u00eb\t\u00b1\u00f5g\u00aaR\u0005\u008c\u00fe)\u008b\u00ca\u008d!.\u00e0;P\u008a]\r\u00d9N\u0090\u00f4\u00c5\u00c9F{\u0018\u00f7->\u00aaX\u0094\u00a6\u00c2\u0001\u00e9\u00c9_/\u00bc\u00c12\u0090~8/5,a\u00c0 \u00be\u00ae>O\u00d5s\u001c\u00c5\u00063\u00dd\u00c8\u00fc\u009b\u00921D\u00c1\u00ef\u0087\u00eb\u00bd\u0089\u0019\u00be\u00ad\u00f4\u00cd.\u009e\u009b7\u0010\u009db\u000f\u00e3\"\u0000)\u00b1\u0017\u00b1\u00e9\u0085\u008fU\u00f8\u008a\u0018\u00f9\u001f\u00d9\u00fb+\u00dc%\u001483\b\u00bcU\u00c2\u00cf&[\u0092\"\"\u009f\u00abS\u001c\u0010\u00f5\u00d2)(0 \u00ae\u0014\u000e*\u00fe\u00ac\u008e\u009f\u00f9\u00f9 \u00f4M\b/\u00c6s7\u00a1\u0016\u00cf#\u00edW\u0007r\u00ea`\u00f3^\u00cd\u00ab\u00ff\u00a6\u007f\u00cd\u008dB\u00b3\u00e3F4\u00c2 E\u00ad\u0002@D\u0006\u0004\u00a5@%\u00ce\u0014r\u0088\u0013\b\n\u00e5^F\u0001\u00dfbe\\p\u00055\u00a5\u00f84\u000f \u00e9\b\u0088\u0081\u00f2\u00c9\u00c9\u00d5\t\u00ff3l\u0089\u00f6\u0094\u0000\u00c1\u00a0A\u00f1G\u001d\u00a7\u00af\"\u00f7\u00b5\t\u0085\u00a1\u00a01\u0010\u0010\u00ea\u00d9\u008dS+\u00ed\u0086\u00a4^\u0080\u00b5\u00a4\u00dc7\u00d8\u0010L@\u00fb\u00c2\u00bfr8\u00ba\u00c5\u00b7f`\u00b9\u0007[\u00bf\u0010\u00fb\u00ba\u00ec'V\u00c3\u00cd\u00b7\u00dd4\u0081\u008a\u00cd\u009f\u0087K o\u001cdL\u00b5\u00b9h\u009d\u00f0A1\u00cdHM\u0086+8\u00c2%)Vrk\u000b\u00efC\u00a6S+1c2@\u00ce7\u00b9\u0016lo)\u001fV\n\u001di\u00aeK![5Y\u009aQt\u0095\u00d5\u008a\u00918\u0011\u00f60kS\u00f9\u00b3\u00f9\u00fe\u00dd\u00eb\u00fc\u00ef\u00bd\u0007}\u00d7\u008ev\u00f2N\u008d\u00a0W\u001e\u00ebE\u00e9\u00d5D\u0017Z\u00ce\u00eb\u009f\n`\u00b0\u0018\u0088\r\u009e\u00a8\u0006\u00a7\u00f3\u00ad\u00d1\u008a\u00cdzg2\u00d5#\u00fc\u0013\u008f\u0006+KR\u00a4\u0010\u00b7U<7~N\u00a4\u00e0L\u00ef\u008e\u00a94\u001c\u0083\u00e8\u0018iU\u00df\u00be\u00182v2m\u001b}\u009ek\u00e0\u00cbv\u0084(\u0003d?P\u00cd\u00aa T2\u00bd2~\u00c7\u00eeCB\u00cb\u00bb\u00f4U\u0084W\u0016\u00cas\u0007\u00ad\u00c4\u000b;qS\u00d5r\u00c0\u0013e\u00a4% \u00a1\u00bf;\u00b9:\u00e2\u0006\u0019\u0086{\u00feJ\u00c7>Ew\u00edw\u00d8(t,\u00b4'\u00e9\u00fa\u00d6\u00b4\u00f3\u00be\u00a6\u0083\u0010%\u00d6U\u00df\u001e\u00e8Q\u00ba\u009eC\u00cevF\u00eb\u007f\u001c Z\u00ff\u001e\u00e8\u00b7\u0095\u008a\u000f\u00b1f\u00e7\u00b1\u00dcL\u00aa;\u001f\u000f(60\u00b7\u001e\u009a\u0016\u0002Aw\u00e1Y\r\u001e \u00a5\u00013\u0095do\u00ae\u009b\u0005\"\u00c8H\u00b4\u00b1\u0086\u0094\u00d1Q\u00caI`Js\u00a6\u0096\u008cGu\u00e0\u009cb\u00e1 .\u00c6\u00ed\u008a#d\u00aa\u00e2\u001b\u001e\u0087\u00ce\u00e2\u00ea\u00f2\u00b0\u00a2;[%*\u0084yy\u008c\u0088\u009e\u00fa\u00e8\u0002\u0087\u00bf c\u00aa\u00b1\u00e7\u00ea\u0005\u0088\u00e3\u0011A!\u00a5 \u00c9*\u00f3\u00c1\u0007\u0088\u00a85\u00f9\u00ec\u00dd\u00a7\u0080\u00ba\n\u00ca\u00d5\u00c0R\u0018[M\u009d6\u0013\u0015}i\u00cfu\u0016\u0099]\u0083\u009f\u00d6\u0013\u0010h<\u0096\u0089\t\u00c1 G\u009d\u00edU\u00c2Z\u00c9\u00bc`\u00afmayv\u00e2\u00f6N\u001e\u00e3cT\u0011z\u00c6mI]\u0092\u0017\u00e2VQ\u0010\u00afd\u00bf*\u00ec\u00b3M\u00ac\u009d$\u00ca\u00fc\u007f\u0084\"\u00a2\u0018e?\u00d5U\u0086\u00d7\u00f33\u000f\u0082\u0007\"\u00a8\rw\u00d0\u001dd`kV\u00ecK\u0081\u0010\u00a0\u00d0\u00a10\u00c0|\u00ad\u0004R\u0081O\u0001\u009dY^u\u0010nS!j\rrr3\u00b6\u0000\u0087\u00e7\u009fP\u0095\u008c(\u001fzb\u00aaY!\u000e\u00f4^\u00ae=l\u00cc|5 \u00ea\u0085\u00af~Z\u008e\u00f0\n~\u00e0\u00b9\u00a1\u00a8\u00d7\u00c4\u008bs\u00fe\u00adB\u0088\u0001\u00ab\u00ea Q\u00eeu\u00da\u00cbKZ\u00fd\u0088^b\u00bc\u00ca\u0088\u007f\u00f2\u0000\u0090\u0004i\u00bf\u0011\u0080\u00d6\u0086\u00d3D\t^e\u00d1\u0013\u0010\u00e6\u00ec\u00acfc \u00dd\u0082\u00f5\u001b>}\u0019\u0010<\u0017 \u00afM\u0014l\u00bb1>\u0085ZjW:\u00ecu\u00f0\u00e0\u00ec\u001c\u001fRV\u00b3\u0002\u00a5\\\u00af%s*\u00c7\u0083> \u00eb\u00a9\u0083\u00c7\u0017A\u008e\u00fa8\u00ef]\u00fbu\u0098\u00d0\u0094<J\u00c7\u0086\u001dN\\\u00cf~'\u001bf\b-u$\u0018/>A\u0099\u001b\u00aei\u00012\u00fa_E\u00dat\u0013\u007f\u00f1\u0094vE\u00e6\u0016\u009a\u0081`\u00ed\"'\u00ddh}&\u00df$\u0099\u000f\u00bav\u00be5S\u00f5_d\u00134ae\u00a0+\u00b6Y\u001f\u00e0t\u00b8\b\u00e8\u008b\u00f2\u00e3X\u00dd\u00ef4\u0090\u00c8\u00b1tQ\u0018w\u00f8;\u00ba\u0007\u00c2\u0096\u00961\u00bf\u00ea\u0016\u008d\u00ba[\u008cN\u00eaF\u00c5\u00e8%C/\u008f\u009e\u00f8\u00e26p\u001b\u009c\u00f6N=\u001d\u00c8\u0089\u00c6\u00c8\u000f*\u009e\u00be\u00e3;\u00ec\u009972 \u00fe\u00c91\u00b6\u0000\u00f0c\u00f4\u00e0B\u00fb\u0003\u00a4N\u0097N\u00d0\u00b2\rH\u00c7\u00cd\u0098h\u00abIuL.)\rJ\u0010\u00cfe\u0013/\u00ea\u00dfCf\u00ac\u00cb\u00fbnH\u00f5\u00a7\u0095 \u0099-!=u\u00bb-Z\u00a5\u0081\u000e\u008e>\u0012G\u00dfu\u00a5\t\u00e69\u009e\u00ba\r\u0082\u0015\u00cd\u007f\u0018\u00b3Z\u008a".length();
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
                            var20_3[var18_4++] = NoRender.calcString_275(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "_\u00bc\u00f7D\u00e4\u00e98\u0087\u0018\u00956\u00f7_\u00da\\r\u00ca\u00fd\u00c3\u00c6\u00b9\u001ag\u0007\u001eo/\u00f2\u0011\u00df;\r Y\u0002?Q9\u00e8\u00dd\u00e5\u00a3[sr\u00a1\\\u00e8\u0097B\u00a8\u009fh{m=\u00884\u0007\u00de\u009a\u0006/\u00a4\t";
                            var19_6 = "_\u00bc\u00f7D\u00e4\u00e98\u0087\u0018\u00956\u00f7_\u00da\\r\u00ca\u00fd\u00c3\u00c6\u00b9\u001ag\u0007\u001eo/\u00f2\u0011\u00df;\r Y\u0002?Q9\u00e8\u00dd\u00e5\u00a3[sr\u00a1\\\u00e8\u0097B\u00a8\u009fh{m=\u00884\u0007\u00de\u009a\u0006/\u00a4\t".length();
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
                            var20_3[var18_4++] = NoRender.calcString_275(var21_9).intern();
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
                NoRender.listOfString = var20_3;
                NoRender.listOfString_1 = new String[55];
                NoRender.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[14];
                var3_13 = 0;
                var4_14 = "\rk\u00d2+\u001f\u0013\u009eB\u0010\u00efTN\u00f0\u00d9\u00af\u00d7\u00c4\u00d3.yZ\u000bU\u0099\u00db\u001e\u0084&\u0099)\u0007\u0099\u00ac\u00b4DF\u0084\u0007\u00dfd& \u0093\u0012XZ\u00ba\u00b6\u0011\u00de\u008c\u009f,\u00ec\u008d\u00ea\u00c7\u009c\u00e9\u0092H\u00df\u00e0\u00fb\u0083L{\u00cbW\tq.\n\u009d/\u00f5\u00bf\u00ee\u00b7\u00fc{\u00d1Nrp\u00d3\u00a88\u00c3\u00caT\u00e5\u00e5j\u00c8\u0017";
                var5_15 = "\rk\u00d2+\u001f\u0013\u009eB\u0010\u00efTN\u00f0\u00d9\u00af\u00d7\u00c4\u00d3.yZ\u000bU\u0099\u00db\u001e\u0084&\u0099)\u0007\u0099\u00ac\u00b4DF\u0084\u0007\u00dfd& \u0093\u0012XZ\u00ba\u00b6\u0011\u00de\u008c\u009f,\u00ec\u008d\u00ea\u00c7\u009c\u00e9\u0092H\u00df\u00e0\u00fb\u0083L{\u00cbW\tq.\n\u009d/\u00f5\u00bf\u00ee\u00b7\u00fc{\u00d1Nrp\u00d3\u00a88\u00c3\u00caT\u00e5\u00e5j\u00c8\u0017".length();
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
                    var4_14 = "\u00175\u00ceg\u00c7\u00c4T\u008cv\u00c6\u00dd\u00c8f\u008f5M";
                    var5_15 = "\u00175\u00ceg\u00c7\u00c4T\u008cv\u00c6\u00dd\u00c8f\u008f5M".length();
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
        NoRender.listOfLong = var6_12;
        NoRender.listOfInteger = new Integer[14];
        NoRender.listOfString[1] = "5F\u00d3\u009c@K\u00fb\u00a8i`\u00c8\u0089\u00c37\u008dS";
        NoRender.listOfString[3] = "\u008d~*\u0094\u00eb\u009e\u008b\u00c9\u00fb>_\u00cbCuv-\u009e\u00c7\u00e9\u0094\u00a1h\u00de\u00ee";
        NoRender.listOfString[16] = "@\u00d7\u00a4\u00a7m\u00d1\u0082(";
        NoRender.listOfString[20] = "\u00f0\u0088\u0080~\u00bee\u00a4~ A\u00c6^\u00e5\u00c9\u00fd+";
        NoRender.listOfString[32] = "p\u009a**\u0081\u0091\u00fc\u00db";
        NoRender.listOfString[33] = "\u009eD\u0090\u0096\u00b1\u00b9\u00f5T{%\u00d5\u00fa_\u008b\u00e5\u00fd";
        NoRender.listOfString[39] = "\u00a0\u00fb\u0097\u00db\u00c6>g\u009c";
        NoRender.listOfString[42] = "\u00b0Q:Ve\u00ce(8";
        NoRender.listOfString[45] = "\u00ec.\u00de^\u00d9dV\u00fd";
        NoRender.listOfString_2[2] = "java/lang/Boolean";
        NoRender.listOfString_2[7] = "java/lang/Float";
        NoRender.listOfString_2[8] = "java/lang/Void";
        NoRender.listOfString_2[16] = "java/lang/Integer";
        NoRender.listOfString_2[21] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_193(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_275(byte[] byArray) {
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

    private static String calcString_276(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6CF9;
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
            NoRender.listOfString_1[n2] = NoRender.calcString_275(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_463(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NoRender.calcString_276(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_503(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_449(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6AF2;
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
            NoRender.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_450(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NoRender.calcInt_449(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_504(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_451(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 53;
            case 2 -> 44;
            case 3 -> 17;
            case 4 -> 45;
            case 5 -> 9;
            case 6 -> 21;
            case 7 -> 56;
            case 8 -> 54;
            case 9 -> 32;
            case 10 -> 26;
            case 11 -> 25;
            case 12 -> 43;
            case 13 -> 3;
            case 14 -> 20;
            case 15 -> 49;
            case 16 -> 24;
            case 17 -> 27;
            case 18 -> 52;
            case 19 -> 15;
            case 20 -> 29;
            case 21 -> 22;
            case 22 -> 63;
            case 23 -> 61;
            case 24 -> 48;
            case 25 -> 12;
            case 26 -> 62;
            case 27 -> 4;
            case 28 -> 28;
            case 29 -> 41;
            case 30 -> 46;
            case 31 -> 16;
            case 32 -> 55;
            case 33 -> 5;
            case 34 -> 31;
            case 35 -> 59;
            case 36 -> 37;
            case 37 -> 39;
            case 38 -> 0;
            case 39 -> 19;
            case 40 -> 57;
            case 41 -> 35;
            case 42 -> 14;
            case 43 -> 50;
            case 44 -> 8;
            case 45 -> 36;
            case 46 -> 34;
            case 47 -> 11;
            case 48 -> 38;
            case 49 -> 18;
            case 50 -> 51;
            case 51 -> 30;
            case 52 -> 2;
            case 53 -> 33;
            case 54 -> 42;
            case 55 -> 13;
            case 56 -> 40;
            case 57 -> 23;
            case 58 -> 10;
            case 59 -> 1;
            case 60 -> 6;
            case 61 -> 60;
            case 62 -> 7;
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
        NoRender.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_413() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0010ue#7N\u0010ur\u007f;A\n>ra;T\rO&8b\u0003\u001d|p~)xJ%(;";
        objectArray[1] = "v8,(\u001c\u001a}7=g}\u0014v<9=";
        objectArray[2] = Boolean.TYPE;
        NoRender.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "E U\u00111FY:WM+RI9\u001c\\,AO|AZ7GC<U\u0011\u0010V^&[Q$";
        objectArray[4] = "[!(\u0010\tRG;*L\u0013FW8a]\u0017NQ=;\u0010\u0012JD?a\u034e";
        objectArray[5] = "\u0002\u001f(% /\t\u00109j]7\u001a\u00170#";
        objectArray[6] = "&\u0004WU=&:\u001eU\t'2*\u001d\u001e\u0018#:,\u0018DU&>9\u001a\u001e\u001e96'\u0002CU(2$\u0013\u001e\t*=-\u0013BU\n%,\u0018D)*=-\u0013B= 4";
        objectArray[7] = Float.TYPE;
        NoRender.listOfString_2[7] = "java/lang/Float";
        objectArray[8] = Void.TYPE;
        NoRender.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = ".9#V\u007fj%62\u0019\u0013i+40V?";
        objectArray[10] = "NHDt+CRRF(1WBQ\r95_DTWt0[QV\r\u0156";
        objectArray[11] = "`{=fo\u0013|a?:u\u0007lbt+r\u0014j')-i\u0012fg=f_\t`e?)s5j}.!s\u0001";
        objectArray[12] = "$%WBX\r$%@\u001eT\u0002>n@\u0000T\u00179\u001f\u0012Y\u0004";
        objectArray[13] = "d~^cyHxd\\?c\\hg\u0017.dOn\"\\;nS\u007f\"M4{X%IO(eIHmW.nQgm[!n";
        objectArray[14] = ";k`\u001aLj\u0012R|\u0000N6\bFl\u0003\u0005'\u000fUjFX!\u0014Sf\u0006Lj3B{\u001cB*\u0007\u001c";
        objectArray[15] = "\u001e\u00197IoS\u0015\u0016&\u0006\bQ\u0000\u001d&M3";
        objectArray[16] = Integer.TYPE;
        NoRender.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "BW^L\u0012\u001d^M\\\u0010\b\tNN\u0017\u0001\u000f\u001aH\u000bJ\u0007\u0014\u001cDK^L.\u001dAIj\u0007\u0014\u001cDK^";
        objectArray[18] = "\u0004\u001dL\u001fh0\u0018\u0007NCr$\b\u0004\u0005Rv,\u000e\u0001_\u001f{5\u0002A^Es)\u0018AbE\u007f(>\u001bB]i";
        objectArray[19] = "e\u0010i\u0001ABy\nk][Vi\t L_^o\fz\u0001RGcL{F\u001d@c\fj@D\u0019i\r`[VO~LM@]Co\u001aznPCc\r`";
        objectArray[20] = "V\u0011N'\u0001fJ\u000bL{\u001brZ\b\u0007j\u001ca\\MZl\u0007gP\rN'=fT\u0001L{ vM\u0017@g\u0014";
        objectArray[21] = Double.TYPE;
        NoRender.listOfString_2[21] = "java/lang/Double";
        objectArray[22] = "\u0016SA=4k\nICa.\u007f\u001aJ\bp*w\u001cOR='n\u0010\u000f@v'j\fSC=+q\u001dTJvhS\u0016ES\u007f#";
        objectArray[23] = "1By\u0011y\u001b\u0018{e\u000b{G\u0002ou\b0V\u0005|sMmP\u001ez\u007f\ry\u001b9kb\u0017w[\r5";
        objectArray[24] = "\tKI\u0013#i\u0015QKO9}\u0005R\u0000^=u\u0003WZ\u00130l\u000f\u0017HX0h\u0013KK\u0013<s\u0002LBX\u007fQ\t][Q4_\u0007MKZ>n\u001f";
        objectArray[25] = "xnKJ\u0014FsaZ\u0005|F}nI";
        objectArray[26] = "evX_\u0016\fylZ\u0003\f\u0018io\u0011\u0012\b\u0010ojK_\r\u0014zh\u0011\u0014\u0012\u001cdpL_\u0003\u0018ga\u0011\u0003\u0001\u0017naM_\u04c4";
        objectArray[27] = "DD\u00058\u001d\\DD\u0012d\u0011S^\u000f\u0012z\u0011FY~C%I\u0001";
        objectArray[28] = "9a}wI79aj+E8#*j5E-$[;j\u001df";
        objectArray[29] = "\u0014>LN=b\u0014>[\u00121m\u000eu[\f1x\t\u0004\nSi=";
        objectArray[30] = "#}oC&\r#}x\u001f*\u000296x\u0001*\u0017>G)Y{T";
        objectArray[31] = "Wu\f\u0006^\u0019Wu\u001bZR\u0016M>\u001bDR\u0003JOO\u0018\u0000";
        objectArray[32] = "JGLs\u001dDJG[/\u0011KP\f[1\u0011^W}\u000fiF";
        objectArray[33] = "h:\u0002\u000e\u0003Uh:\u0015R\u000fZrq\u0015L\u000fOu\u0000G\u0012W\u000b";
        objectArray[34] = ".V\\3\nY.VKo\u0006V4\u001dKq\u0006C3l\u001b,W";
        objectArray[35] = "k\u001fXK0\u0005w\u0005Z\u0017*\u0011g\u0006\u0011\u0006.\u0019a\u0003KK#\u0000mCx\t-\u0012e\u0001L";
        objectArray[36] = "\u000eP\u000f\u001dRW\u0012J\rAHC\u0002IFPLK\u0004L\u001c\u001dAR\b\f\rEEL\u0015QFAEL\u0005G\u001a\u001deT\u0004L\u001caEL\u0005G\u001avNV\bV\u0011";
        objectArray[37] = ",V\u001b\u0014h%,J\u001b_k:4A\u000e_\u007f{\"W\u0011\u0014v<;M\u0012\u0014r;)A\u001fNr:-\n\u001f[w9!E\u001fQ5\u0016\"H\u0010Xz6(m\u0012\\t";
        objectArray[38] = "q%%\u0004+,q%2X'#kn2F'6l\u001fc\u001eu";
        objectArray[39] = "\u0007U^Jn&\u0007UI\u0016b)\u001d\u001eI\bb<\u001ao\u0018W;}";
        objectArray[40] = "L>|R\u0004>L>k\u000e\b1Vuk\u0010\b$Q\u0004:IQa";
        objectArray[41] = "KyAI\u0017\u0005KyV\u0015\u001b\nQ2V\u000b\u001b\u001fVC\u0007TIT";
        objectArray[42] = "NqQBY\\RkS\u001eCHBh\u0018\u000fG@DmBBJYH-S\u001aNGUp\u0018\u001eNGEfDBn_DmB>NGEfD.GFBhs\u0002_@Uz";
        objectArray[43] = "G(4$\u0011\u0018G(#x\u001d\u0017]c#f\u001d\u0002Z\u0012s8E";
        objectArray[44] = "xt:pc\u0019xt-,o\u0016b?-2o\u0003eN|k8A";
        objectArray[45] = "%}r]\u0005W.rc\u0012hS.nWYZN*rgY";
        objectArray[46] = "X\u0013L\u00109+D\tNL#?T\n\u0005]'7R\u000f_\u0010*.^OJ](;D\u0012DL8pP\u0014B\u0010\u0002\u0013^\u0019BP\f+^";
        objectArray[47] = "!x'&dV?p=i\u0006J8m";
        objectArray[48] = ":\u0000Yi7\u007f:\u001cY\"4`\"\u0017L\" !4\u0001Si)f-\u001bPi-a?\u0017]3-`;\\]&(c7\u0013],jL4\u001eR%%l>;P!+]0\u0006K5*n7\u001e[";
        objectArray[49] = "V4o9P\bV4xe\\\u0007L\u007fx{\\\u0012K\u000e*%\u0004U";
        objectArray[50] = "W%:#|_W%-\u007fpPMn-apEJ\u001fx5)\u0006";
        objectArray[51] = "\u00130\"r\u0012)\u000f* .\b=\u001f)k?\f5\u0019,1r\u0001,\u0015l *\u00052\b1k.\u00052\u0018'7r%*\u0019,1\u000e\u00052\u0018'7\u0019\u000e(\u00156<x)(\u0019/\u0003.\u00011\u0019\u0012$.\u0014/X\u0012$.\u0014";
        objectArray[52] = "#ncP*\u001c?ta\f0\b/w*\u001d4\u0000)rpP9\u0019%2a\b=\u00078o*\f=\u0007(yvP\u001d\u001f)rp,=\u0007(yv;6\u001d%h}Z\u0011\u001d)qB\f9\u0004)Le\f,\u001a";
        objectArray[53] = "p#J&0Ql9Hz*E|:\u0003k.Mz?Y&+Io=\u0003\u0145";
        objectArray[54] = "f@";
        objectArray[55] = "\u0010\u0002PT'j\f\u0018R\b=~\u001c\u001b\u0019\u00199v\u001a\u001eCT<r\u000f\u001c\u0019\u001f#z\u0011\u0004DT2~\u0012\u0015\u0019\b0q\u001b\u0015ET\u045b";
        objectArray[56] = "\u0006,f}Z{\u001a6d!@o\n5/0Dg\f0u}Ac\u00192/6^k\u0007*r}Oo\u0004;/!M`\r;s}\u056b";
        objectArray[57] = "\u001ap";
        objectArray[58] = "L+TLxnJvTB\u001f\u019es-XMs6\u0011sT_p";
        objectArray[59] = "MV6ol\\K\u000b6a\u000b\u0461rP:ng\u0004\u0010\u000e6|d";
        objectArray[60] = "# TPC29%\r\u0006r%2=[S\u0016Nf&UQJ04$TSr";
        objectArray[61] = "\r~\u0002C%5U?\u0000BD$[)%S.\u0016Z9\u0002O\"\"LE\u0011O*0R?\u001c\\$17x\u0003K+uI*\u0001J)M";
        objectArray[62] = "+Q\u0007(v -\f\u0007&\u0011\u0514\u0014W\u000b)}xv\t\u0007;~";
        objectArray[63] = "Um\u001c\u000fsKIj\u0013TL\u0013Ar\u001d\u000b !\u00156GVL\u000fOo\u001eSq\u0013H`El!\u0010\u0015g\rW5\fW4}";
        objectArray[64] = "/iez~r)4et\u0019\u038a\u0010oi{u*r1eiv";
        objectArray[65] = "$H\u001e\u0003D^\"\u0015\u001e\r#\u024f\u001bN\u0012\u0002O\u0006y\u0010\u001e\u0010L";
        objectArray[66] = "rp\n\u0015m2s%R\u0013\u0016#bx\u000f\u0013Av3-ZE\u0016<{tP\u0012j!adP";
        objectArray[67] = "E6tAGa\u0014~nZ.w\u001c(q^G{%&qNC\u001dB5wYCqC/)U.";
        objectArray[68] = "\fxPyau\n%Pw\u0006\u03e63~\\xj-Q Pji";
        objectArray[69] = "lBf\u0007\nB*G!\u0018\u001d8\u0084z&[\u0000\u00055\u0007%\u0018\u0015C8";
        objectArray[70] = "w\u007f^\u0004\u001bQq\"^\n|\u01f9HyR\u0005\u0010\t*'^\u0017\u0013";
        objectArray[71] = "k6'\u0000\u0001$mk'\u000ef\u0194T0+\u0001\n|6n'\u0013\t";
        objectArray[72] = "L4\u0014\u0000(.Ji\u0014\u000eO\u03c6s`\u0019S&7Ht\u0005\u0011u";
        objectArray[73] = "$K\u0004VU)\"\u0016\u0004X2\u04e1\u001bM\bW^qy\u0013\u0004E]";
        objectArray[74] = "U\"\r|.\u0003S\u007f\rrI\u0442j$\u0001}%[\bz\ro&";
        objectArray[75] = "P{~!\u000fuL|qz0-Dd\u007f%\\\u001f\u0013$.\u007f\u000bHSt\u007f&B&We. 01Jy|}\r-Mv'B";
        objectArray[76] = "6J\rm@00\u0017\rc'\u053b\tL\u0001lKhk\u0012\r~H";
        objectArray[77] = "\u0013V\u000ey\u001e(B\u001e\u0014bw*DK\u0012f0:-\u0016\u0015i\u001d9A\u0017\u000f7\u0011T\u0013V\u000ey\u001e(B\u001e\u0014bw";
        objectArray[78] = ")[zn9n#Ox<G-E\n\";%z=T\u007f9x\u0001~R\u007fg<y \u000f}:G";
        objectArray[79] = "qZ#I7\u007fw\u0007#GP\u0115N\\/H<',\u0002#Z?";
        objectArray[80] = "Q\u0004_J\u0006HV\u0012\u0004\u000f}\u0019R\u0004^[*N\nS\u0002\n}\u0014L\u0010J\f\u0011LP\u0012X";
        objectArray[81] = "\u0014\u001av@Z\u001d\u0012GvN=\u010d+\u001czAQEIBvSR";
        objectArray[82] = "29\u0006x\u001d.ld\u0004%f*n\u001e_e\u000b,B3CwfmjdZa\u001e37f\u0007\u001a";
        objectArray[83] = "d` \u0016\u001c?c3qN-\u01d7\u00058g\u000eB\u007fa,x\tDE";
        objectArray[84] = ";;\r\u001cU\u001af+\u0013X>\u001102\u0015\r[\u001d0%\u0006\u0004>\u001d0`\u0006\u0010\u0005\t,\"U`S\u00124%\u0004\n\u000e\u0002*ao";
        objectArray[85] = "3*g+=1+wdl[o4\u0011{)?b\u0015#z?6tOwf11c#v|o=\u000e";
        objectArray[86] = "|nU\u000b[\u0014z3U\u0005<2ChY\nPL!6U\u0018S";
        objectArray[87] = "MF\u0015_O\u0007K\u001b\u0015Q(\u055dr@\u0019^D_\u0010\u001e\u0015LG";
        objectArray[88] = "D(Wk]6E}\u000fm&'T Rmqt\u0004t\b\u0001W1Tv[}J+Dv";
        objectArray[89] = "uTP{Kes\tPu,\u018eJR\\z@=(\fPhC";
        objectArray[90] = "s\\mm1zu\u0001mcV\u03a9L\u000e:6hu|\u001ay;2";
        objectArray[91] = "x\u0005@[\u0001LxY\u0004Y\nt&G\u0014\u0003\u0002\u001d%=\u0012\b\u0007OyFC\u001f\u0003\u0018A";
        objectArray[92] = "V>?\u000f=\u0015Un\u007f\u0016\r\u0002Isg\u0011vo\tdiH\u007fSI?6\u0016\rVJld\u0018aWP2hu";
        objectArray[93] = "P?F['TPzzG)\u0001S/-\u0017pU\u000fyzN4PE,BNq";
        objectArray[94] = "\t4\u001c\u001fVF\u000fi\u001c\u00111\u016c6`\u0015\u0017MD\\=\u0005\t\t";
        objectArray[95] = "Y|\tH$~\u001fyNW3\u0004\u0001DI\u0014.9\u00009JW;\u007f\r";
        objectArray[96] = "8]F\u001d$.>\u0000F\u0013C\u0399\u0007[J\u001c/ve\u0005F\u000e,";
        objectArray[97] = "z\u0003M%z9y\n_)J$y\u0003]o63n7Qh6?r\u0003G\u0014%?z\u0011Yn(,t\u0010<)7;{TB{5:yl";
        objectArray[98] = "Uk,8\u0004?R}w}\u007fnVk-)(9\b7qt\u007fc[k;.\u0014fPgs";
        objectArray[99] = "\u007f\u0014Z\u000f\u00108yIZ\u0001w\u022c@\u0012V\u000e\u001b`\"LZ\u001c\u0018";
        objectArray[100] = "pv\u000f\u000f\u0016Fv+\u000f\u0001q\u0168O$XTOI\u007f0\u001bY\u0015";
        objectArray[101] = "{&\u000f\u0001U_}{\u000f\u000f2\\Du\u000e\b\t\u000e?$\u0019\f^";
        objectArray[102] = "J\u001f#&(ZCDs<\u0015W_\u0001\u0001\"iYN\fL\"%\tHM6!uIQ}";
        objectArray[103] = "psI,\u0001\u001fv.I\"f\u03ceO'D\u007f\u000f\u0006t3X=\\";
        objectArray[104] = "bD}6\u0003l;Br8\u007fsk_c+8c\u0002\u0007l6\u001ckgC##F\rbD}6\u0003l;Br8\u007f";
        objectArray[105] = "Tq\u0006R)L]&L\u0007\u0011\u0011J@FS!F\u001czO\u0004k\u0013$";
        objectArray[106] = "8wS\t=r?a\bLF#;wR\u0018\u0011tc \fLF.%cFO*v9aT";
        objectArray[107] = "\u0012\t\u0016t\u0001.UJ\u0000qq{\u0005\u000e\u001a.\u001dIQKBpO\u001e\u0013\u0016\u0003'\n%QI\u001fpq";
        objectArray[108] = "YAq\u001an`\bGv\u001c\u0004\u046be\u0014nVgh\u0000P!C=\u000eXUyI<p\nWxK\u0004";
        objectArray[109] = "\u000bt:K\u0005&\r):Eb\u01e34rhJ\b(]t5J\u0006";
        objectArray[110] = "OzNY\"\u0002HjL\t\u0018Q\\vqHuDUcGsuEJcY[CBKkPY\u0018CN5QXiD\u000ffM6";
        objectArray[111] = "\b:1\u007f\u0005\bZeg&YaV{2|\u0004\bU\u00014w\u0001Z\tze`\u0005\r1";
        objectArray[112] = "Y\u000f\u0010\u00181\r_R\u0010\u0016V\u0195f\t\u001c\u0019:U\u0004W\u0010\u000b9";
        objectArray[113] = "Z6\u0006!K_\\k\u0006/,\u026ce0\n @\u0007\u0007n\u00062C";
        objectArray[114] = "@(}%}mA}%#\u0006|P x#Q/\u0000t-OwjPvq3jp@v";
        objectArray[115] = "\u001c&7>L\u0007\u0002&\u007f.\"\b\u0014#'&N:Doz}\"\u000bIn=qX\b\u0019.$A";
        objectArray[116] = "E'3U}`H/\"\\\u0003rE2%IDb,<2G84Wm%Co\fE'3U}`H/\"\\\u0003";
        objectArray[117] = "Z#+F\u001eo\\~+Hy\u01b7eq|\u001dG`Ue?\u0010\u001d";
        objectArray[118] = "D\u000b#XbsH\u0010'\u0019S//Hx\\1xW\u0016%^l\u0003\u0014\u0010%\u0000({JM']S";
        objectArray[119] = ";EhAK\u001dc\u0004j@*\nl\u0002JEN\u0018l~-FMXsBm\u001d\u0012\u0006\u0001";
        objectArray[120] = "\u0014\u0013\"\u0019Aj\u0012N\"\u0017&\u0545+\u0015.\u0018J2IK\"\nI";
        objectArray[121] = "%\u000f\u0003-S_#R\u0003#4\u0553\u001a\t\u000f,X\u0007xW\u0003>[";
        objectArray[122] = "k)i\u0002Z\u00162ajB\u0001/\u049a\u0013(E\u000bM5zz\u001a]\u0014i\u0013";
        objectArray[123] = "\u0002D\"2\u001aQ\u0004\u0019\"<}\u03d4=B.3\u0011\t_\u001c\"!\u0012";
        objectArray[124] = "5eQxdQ-8R?\u0002\u0001$}`de\u0005*LL|c\u00128\u0001P{nS91\u00178xVI";
        objectArray[125] = "U^W{Ld\r\u001fUz-\u01f8o\\QtGq\u0003]K*K\u001cR\u0018Ny\u0015b\u0000\u001aO{-";
        objectArray[126] = "o-f\u0001XA;\"6W8G35\u0013W^W3-<ST<g3:TUPf)dX8\u0001#,7\u0006FS!-5>";
        objectArray[127] = "tiHGh)ji\u0000W\u0006&|lX_j\u0014.+\u0001\b7ChsY[9~ttV\u0000\u0006";
        objectArray[128] = "98\u0018\u0004\bE?e\u0018\no\u048b\u0006>\u0014\u0005\u0003\u001dd`\u0018\u0017\u0000";
        objectArray[129] = ":R@PMm<\u000f@^*\u03f8\u0005TLQF5g\n@CE";
        objectArray[130] = "\u0015?xr\u0005i\u0013bx|b\u0462*9ts\u000e1Hgxa\r";
        objectArray[131] = "M` \u0006\u0005RM%\u001c\u0019\u0013\u0017CxgtS\u0000M!nH\u0013[\u0012\u007f\u001cM\u0010\b@qpL\nVL\u001c";
        objectArray[132] = "KI\u000f\b@hM\u0014\u000f\u0006'\u0404tO\u0003\tK0\u0016\u0011\u000f\u001bH";
        objectArray[133] = "8gB$\u0001Q>:B*f\u03c3\u0007aN%\n\te?B7\t";
        objectArray[134] = ")L\u000e\u000bw\u001b7LF\u001b\u0019\u0014!I\u001e\u0013u&r\rGJ\u0019\u00004TE\u0019e\u001d.DEt \u000b._\u0013\u0018!\u0011pS~";
        objectArray[135] = "4\u00031Rp62^1\\\u0017\u02d1\u000b\u0005=S{ni[1Ax";
        objectArray[136] = "\u001e^QPA\u001a\u0018\u0003Q^&\u0529!X]QJBC\u0006QCI";
        objectArray[137] = "!:\u0005Hs\fy{\u0007I\u0012\u03af\u001b8\u0003Gx\u0019w9\u0019\u0019tt";
        objectArray[138] = "\u000e<\u000b1A,\ba\u000b?&\u03f21:\u00070JtSd\u000b\"I";
        objectArray[139] = "\u0018\r\u0010L\u0001-\u001eP\u0010Bf\u04c6'\u000b\u001cM\nuEU\u0010_\t";
        objectArray[140] = "\u0019gI vs\u001f:I.\u0011\u0251&3@(mqLnP6)";
        objectArray[141] = "E$\u0016$`\bCy\u0016*\u0007\u02c8zp\u001bwn\u0011Ad\u00075=";
        objectArray[142] = "1\u0010=nj\u000b.Qa8R\n,\u0011\u0001<.\f;\u000b\u000586\f,mb;5L3Q\"`j\u0012AP&4=I?\u0002$5?q";
        objectArray[143] = "FE\u0012v&x\u001fC\u001dxZwB]\u0018z\u0004pBG\u001c\u0006fkVY\u0017c\"$C\u0003q";
        objectArray[144] = "i7\r&'7nv^:I)y4i=3'r'2z*xv3J$wz+H";
        objectArray[145] = "\u0016+\u001b4nB\u0011xJl_\u04e6wvT.f[\u0012mG7!8";
        objectArray[146] = "\u0018>*A<:\u001f(q\u0004Gk\u001b>+P\u0010<Ciu\u0002Gf\u0016>=W,c\u001d2u";
        objectArray[147] = "[_f-\f!DQu&m>]\u0002n0:i\u0003U6\\\b)L\u0010d6\u0016)\u0004\u0000";
        objectArray[148] = "t\u0000rV\fCr]rXk\u0148K\u0006~W\u0007\u001b)XrE\u0004";
        objectArray[149] = "(i\u0002V~Ns?\u000f]z7~<\u0011`*MmQT\u0000{\u000etiT\\?\f\u007fQ";
        objectArray[150] = "x5f\u001b.*u=w\u0012P'w8S\u00034;|Dg\u00003})?6\u00177*\u0011";
        objectArray[151] = "\u0003X\fy\u0013E\u0005\u0005\fwt\u0275<^\u0000x\u0018\u001d^\u0000\fj\u001b";
        objectArray[152] = "L|qvp_\u001dzvp\u001a\u04f4p)n:yW\u0015m!/#1Mhy%\"O\u001fjx'\u001a";
        objectArray[153] = "My;j\u0005\u0004Rw(ad\u0010G57|\b\"\u0013ti#d\u0013\u001ax-+\u001e\u0010J84\u001b";
        objectArray[154] = "^\u001f\"\u0003i9XB\"\r\u000e\u03d2a\u0019.\u0002ba\u0003G\"\u0010a";
        objectArray[155] = "@c=\u000b_\rKr5\u000f9fmL\u001b\"c<@c=\u000b_\rKr5\u000f";
        objectArray[156] = "35v\b\u0001G5hv\u0006f\u055b\f3z\t\n\u001fnmv\u001b\t";
        objectArray[157] = "\u0011uY EH\u000e{J+$W\u0017(Q=s\u0000I}\bQXE\u0014>_7\u0019AO7";
        objectArray[158] = ",\u0003\f?;,+\u0015Wz@}/\u0003\r.\u0017*wTQy@p1\u0017\u0019y,(-\u0015\u000b";
        objectArray[159] = "h\u001a2F{\"oIc\u001eJ3\tKi\u001b#(2_uYpX";
        objectArray[160] = "\u007f0\u000f\u0003\u001e{x&TFe*|0\u000e\u00122}$gVNe'b$\u001aE\t\u007f~&\b";
        objectArray[161] = "$K5E\u0006\u001a'\u001bu\\6\u0005/\u0007dXZ7\u007fD?\u000e6\u0006rJ~\u000fL\u0005\"\ng?\n\u00122\u0018bZN]'B\u0004";
        objectArray[162] = "gp4$4m:v$qP\u051b\\v5v2/$(htoT";
        objectArray[163] = "K ,}\r\u000fM},sj\u0399t& |\u0006W\u0016x,n\u0005";
        objectArray[164] = ">N<P\fv\u007fJgYfu/N>L\nG{\rc\u001bfm=\r9E\u0017j|^%+_j X3G^p~T^\u0016\u001bu-\n D\u0019t/2";
        objectArray[165] = "Jwfr\u0017<L*f|p\u017duqjs\u001cd\u0017/fa\u001f";
        objectArray[166] = "c){[\u0018*dz*\u0003)\u050e\u0002x \u0006@ 9l<D\u0013P";
        objectArray[167] = "@xa3Z7F%a==\u018b\u007f~m2Qo\u001d a R";
        objectArray[168] = "vt\u000e[azp)\u000eU\u0006\u0557I&Y\u00008uy2\u001a\rb";
        objectArray[169] = "\u0017X\t!\u0000-I\u0005\u000b|{>K]K*\u001a3W;I:\u001b<\u0016BG|Bn,\u0002M!\u00118@\u0003W\u007f\u001dU";
        objectArray[170] = "#\u0015\u0019\u0004_9%H\u0019\n89\u001c\u001c\f\u0001C)cW\u0014\u0011FP,R\u001d\u0015A/gJ\r\u00108";
        objectArray[171] = "m\u0007ABJRkZAL-\u024cR\u0001MCA\n0_AQB";
        objectArray[172] = ":(Ls~qk.Ku\u0014b\u0006&]sfp>&\u0018O";
        objectArray[173] = "\u0017)(\u001f\u0019o\u0011t(\u0011~\u01b9({\u007fD@`\u0018o<I\u001a";
        objectArray[174] = "0I|m\u0006>6\u0014|ca\u00bd\u000f\u001due\u001d<e@e{Y";
        objectArray[175] = "-.lS&sq?hPGw!^2\n+c+/-\u00048h";
        Object[] objectArray2 = objectArray;
        objectArray[176] = "\u001b\u0015v7~S\u001cF'oO\u0499zD-j&YAP1(u)";
    }

    private static Class calcClass_368(long l, long l2) {
        Class<?> clazz = null;
        int n = NoRender.calcInt_451(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NoRender.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1104(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1105(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1106(long l, long l2) {
        int n = NoRender.calcInt_451(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = NoRender.calcClass_368(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoRender.calcClass_368(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoRender.calcField_1104(clazz3, string2, clazz2)) != null) {
                    NoRender.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoRender.calcField_1105(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoRender.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoRender.calcClass_368(134485913759780L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1104(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1105(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1106(long l, long l2) {
        int n = NoRender.calcInt_451(l, l2);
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
                clazz3 = NoRender.calcClass_368(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoRender.calcClass_368(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoRender.calcMethod_1104(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoRender.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoRender.calcClass_368(134485913759780L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoRender.calcMethod_1105(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoRender.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoRender.calcClass_368(134485913759780L, 0L);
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

    private static MethodHandle calcMethodHandle_368(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00ff' || c == '\u00a4' || c == '\u00ea') {
                field = NoRender.calcField_1106(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NoRender.calcMethod_1106(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_464(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NoRender.calcMethodHandle_368(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_505(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoRender.class, "calcObject_463", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoRender.class, "calcInt_450", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NoRender.class, "calcObject_464", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

