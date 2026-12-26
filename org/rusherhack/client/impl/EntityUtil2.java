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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntityUtil2
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    private final Set<Player> set;
    private final BooleanSetting booleanSetting;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    public void setEventUpdate(EventUpdate var1_1) {
        block32: {
            block41: {
                block40: {
                    block39: {
                        block38: {
                            block37: {
                                block33: {
                                    block34: {
                                        block36: {
                                            block35: {
                                                block31: {
                                                    var2_2 = EntityUtil2.longValue ^ 5323896301418L;
                                                    var5_3 = this;
                                                    v0 = PlayerInfoUtil.getString_4();
                                                    var5_3.set.removeIf((Predicate<Player>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$0(net.minecraft.world.entity.player.Player ), (Lnet/minecraft/Player;)Z)());
                                                    var4_4 = v0;
                                                    v1 = (Boolean)var5_3.booleanSetting_3.getValue();
                                                    if (var4_4 != null) break block31;
                                                    if (!v1) break block32;
                                                    var6_5 = Globals.Minecraft;
                                                    var10_6 = var6_5.player;
                                                    var9_7 = var5_3;
                                                    v1 = var9_7.calcBool_110((Player)var10_6);
                                                }
                                                if (var4_4 != null) break block33;
                                                if (!v1) break block34;
                                                var13_8 = Globals.Minecraft;
                                                v1 = var5_3.set.contains(var13_8.player);
                                                if (var4_4 != null) break block33;
                                                if (v1) break block34;
                                                v2 = (Boolean)var5_3.booleanSetting_6.getValue();
                                                if (var4_4 != null) break block35;
                                                if (!v2) ** GOTO lbl44
                                                v3 = var5_3;
                                                if (var4_4 != null) break block36;
                                                v2 = (Boolean)v3.booleanSetting_5.getValue();
                                            }
                                            if (v2) {
                                                8921726437643006163L ^ var2_2;
                                                v4 = var5_3;
                                                v3 = v4;
                                                v4.sendNotification(NotificationType.WARNING, "Your armor durability is low!", v4.booleanSetting_3.hashCode());
                                            } else {
                                                var16_9 = Globals.Minecraft;
                                                var19_10 = var16_9.player;
                                                674043227031424835L ^ var2_2;
                                                var23_11 = "My armor durability is low!";
                                                var22_12 = var19_10.connection;
                                                var22_12.method_45729(var23_11);
lbl44:
                                                // 2 sources

                                                v3 = var5_3;
                                            }
                                        }
                                        var26_13 = Globals.Minecraft;
                                        v3.set.add((Player)var26_13.player);
                                    }
                                    var29_14 = Globals.Minecraft;
                                    var33_15 = var29_14.player;
                                    var32_16 = var5_3;
                                    v1 = var32_16.calcBool_110((Player)var33_15);
                                }
                                if (var4_4 != null) break block37;
                                if (v1) break block32;
                                var36_17 = Globals.Minecraft;
                                v1 = var5_3.set.contains(var36_17.player);
                            }
                            if (var4_4 != null) break block38;
                            if (!v1) break block32;
                            v1 = (Boolean)var5_3.booleanSetting_6.getValue();
                        }
                        if (var4_4 != null) break block39;
                        if (!v1) ** GOTO lbl90
                        v1 = (Boolean)var5_3.booleanSetting_2.getValue();
                    }
                    if (var4_4 != null) break block40;
                    if (!v1) ** GOTO lbl90
                    v5 = var5_3;
                    if (var4_4 != null) break block41;
                    v1 = (Boolean)v5.booleanSetting_5.getValue();
                }
                if (v1) {
                    4797861852550270879L ^ var2_2;
                    v6 = var5_3;
                    v5 = v6;
                    v6.sendNotification(NotificationType.INFO, "Your armor durability is no longer low!", v6.booleanSetting_3.hashCode());
                } else {
                    var39_18 = Globals.Minecraft;
                    var42_19 = var39_18.player;
                    7818307661750417717L ^ var2_2;
                    var46_20 = "My armor durability is no longer low!";
                    var45_21 = var42_19.connection;
                    var45_21.method_45729(var46_20);
lbl90:
                    // 3 sources

                    v5 = var5_3;
                }
            }
            var49_22 = Globals.Minecraft;
            v5.set.remove(var49_22.player);
        }
        var1_1 = WorldUtils.getEntities().iterator();
        block0: while (true) {
            v7 = var1_1;
            while (v7.hasNext()) {
                block52: {
                    block51: {
                        block50: {
                            block49: {
                                block42: {
                                    block43: {
                                        block48: {
                                            block47: {
                                                block46: {
                                                    block44: {
                                                        block45: {
                                                            v8 /* !! */  = (Entity)var1_1.next();
                                                            if (var4_4 == null) {
                                                                if (!(v8 /* !! */  instanceof Player)) continue block0;
                                                                v8 /* !! */  = this;
                                                            }
                                                            this = (Player)v8 /* !! */ ;
                                                            var52_23 = Globals.Minecraft;
                                                            var56_25 = var52_23.player;
                                                            var55_24 = this;
                                                            v9 = ((Entity)var55_24).equals((Object)var56_25);
                                                            if (var4_4 == null) {
                                                                if (v9) {
                                                                    v7 = var1_1;
                                                                    continue;
                                                                }
                                                                var60_27 = this;
                                                                var59_26 = var5_3;
                                                                v9 = var59_26.calcBool_110((Player)var60_27);
                                                            }
                                                            if (var4_4 != null) break block42;
                                                            if (!v9) break block43;
                                                            v9 = var5_3.set.contains(this);
                                                            if (var4_4 != null) break block42;
                                                            if (v9) break block43;
                                                            v10 = (Boolean)var5_3.booleanSetting.getValue();
                                                            if (var4_4 != null) break block44;
                                                            if (!v10) break block45;
                                                            var63_28 = this;
                                                            v10 = RusherHackAPI.getRelationManager().isFriend(((Player)var63_28).method_5477().getString());
                                                            if (var4_4 != null) break block44;
                                                            if (v10) {
                                                                var66_29 = Globals.Minecraft;
                                                                var69_30 = var66_29.player;
                                                                var72_31 = this;
                                                                6370234489591045885L ^ var2_2;
                                                                8265797059293072913L ^ var2_2;
                                                                var76_33 = "msg " + ((Player)var72_31).method_5477().getString() + " Your armor durability is low!";
                                                                var75_32 = var69_30.connection;
                                                                var75_32.method_45730(var76_33);
                                                            }
                                                        }
                                                        v10 = (Boolean)var5_3.booleanSetting_6.getValue();
                                                    }
                                                    if (var4_4 != null) break block46;
                                                    if (!v10) ** GOTO lbl171
                                                    v10 = (Boolean)var5_3.booleanSetting_1.getValue();
                                                }
                                                if (var4_4 != null) break block47;
                                                if (!v10) ** GOTO lbl171
                                                v11 = var5_3;
                                                if (var4_4 != null) break block48;
                                                v10 = (Boolean)v11.booleanSetting_5.getValue();
                                            }
                                            if (v10) {
                                                var79_34 = this;
                                                7157555772977286864L ^ var2_2;
                                                var82_35 = this;
                                                var5_3.sendNotification(NotificationType.WARNING, ((Player)var79_34).method_5477().getString() + " has low armor durability!", ((Player)var82_35).method_5477().hashCode());
                                                v11 = var5_3;
                                            } else {
                                                var85_36 = Globals.Minecraft;
                                                var88_37 = var85_36.player;
                                                var91_38 = this;
                                                1619907888964027260L ^ var2_2;
                                                var95_40 = ((Player)var91_38).method_5477().getString() + " has low armor durability!";
                                                var94_39 = var88_37.connection;
                                                var94_39.method_45729(var95_40);
lbl171:
                                                // 3 sources

                                                v11 = var5_3;
                                            }
                                        }
                                        v11.set.add((Player)this);
                                    }
                                    var99_42 = this;
                                    var98_41 = var5_3;
                                    v9 = var98_41.calcBool_110((Player)var99_42);
                                }
                                if (var4_4 == null) {
                                    if (v9) continue block0;
                                    v9 = var5_3.set.contains(this);
                                }
                                if (var4_4 == null) {
                                    if (!v9) continue block0;
                                    v9 = (Boolean)var5_3.booleanSetting_6.getValue();
                                }
                                if (var4_4 != null) break block49;
                                if (!v9) ** GOTO lbl218
                                v9 = (Boolean)var5_3.booleanSetting_1.getValue();
                            }
                            if (var4_4 != null) break block50;
                            if (!v9) ** GOTO lbl218
                            v9 = (Boolean)var5_3.booleanSetting_2.getValue();
                        }
                        if (var4_4 != null) break block51;
                        if (!v9) ** GOTO lbl218
                        v12 = var5_3;
                        if (var4_4 != null) break block52;
                        v9 = (Boolean)v12.booleanSetting_5.getValue();
                    }
                    if (v9) {
                        var102_43 = this;
                        3559582564925921167L ^ var2_2;
                        var105_44 = this;
                        var5_3.sendNotification(NotificationType.INFO, ((Player)var102_43).method_5477().getString() + " no longer has low armor durability!", ((Player)var105_44).method_5477().hashCode());
                        v12 = var5_3;
                    } else {
                        var108_45 = Globals.Minecraft;
                        var111_46 = var108_45.player;
                        var114_47 = this;
                        7147981032973816782L ^ var2_2;
                        var118_49 = ((Player)var114_47).method_5477().getString() + " no longer has low armor durability!";
                        var117_48 = var111_46.connection;
                        var117_48.method_45729(var118_49);
lbl218:
                        // 4 sources

                        v12 = var5_3;
                    }
                }
                v12.set.remove(this);
                if (var4_4 != null) break block0;
                continue block0;
            }
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_110(Player object) {
        boolean bl;
        long l = longValue ^ 0x7F8826D62A14L;
        EntityUtil2 entityUtil2 = object2;
        Object object2 = object;
        object = entityUtil2;
        EntityUtil2 entityUtil22 = object2;
        object2 = PlayerUtils.getArmorStacks((LivingEntity)entityUtil22).iterator();
        String string = PlayerInfoUtil.getString_4();
        block0: while (true) {
            Object object3 = object2;
            block1: while (true) {
                bl = object3.hasNext();
                do {
                    ItemStack class_17992;
                    if (!bl) return 0 != 0;
                    ItemStack class_17993 = class_17992 = (ItemStack)object2.next();
                    int n = class_17993.method_7960();
                    if (string != null) return n != 0;
                    if (string == null) {
                        if (n != 0) {
                            object3 = object2;
                            continue block1;
                        }
                        ItemStack class_17994 = class_17992;
                        float f = ItemUtils.getDurability(class_17994) * 100.0f - (float)((Integer)object.numberSetting.getValue()).intValue();
                        n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    }
                    if (n >= 0) continue block0;
                    bl = 4 ^ 5;
                } while (string != null);
                break;
            }
            break;
        }
        return bl;
    }

    @Subscribe
    public void setEventRender2D(EventRender2D eventRender2D) {
        block3: {
            long l = longValue ^ 0x2125C7B6278BL;
            String string = PlayerInfoUtil.getString_4();
            EntityUtil2 entityUtil2 = iFontRenderer;
            if (((Boolean)entityUtil2.booleanSetting_4.getValue()).booleanValue()) {
                Iterator<Player> iterator;
                IFontRenderer iFontRenderer = RusherHackAPI.fonts().getHudFontRenderer();
                iFontRenderer.begin(eventRender2D.getGraphics());
                double d = 0.0;
                Iterator<Player> iterator2 = iterator = entityUtil2.set.iterator();
                while (iterator2.hasNext()) {
                    Player class_16572 = iterator.next();
                    long cfr_ignored_0 = 0x2E59D315B1E5A6B4L ^ l;
                    String string2 = EntityUtils.getNameForEntity((Entity)class_16572) + " has low durability";
                    if (string == null) {
                        iterator2 = iterator;
                        iFontRenderer.drawString(string2, (double)((float)((double)((float)eventRender2D.getGraphics().method_51421() / 2.0f) - iFontRenderer.getStringWidth(string2) / 2.0)), 20.0 + d, entityUtil2.colorSetting.getValueRGB());
                        d += iFontRenderer.getFontHeight() + 2.0;
                        continue;
                    }
                    break block3;
                }
                iFontRenderer.end();
            }
        }
    }

    public EntityUtil2() {
        long l = longValue ^ 0x17A5EB75645DL;
        EntityUtil2 entityUtil2 = this;
        long cfr_ignored_0 = 0x2462E5DE00D1B8C3L ^ l;
        long cfr_ignored_1 = 0x2E104443AA635DA9L ^ l;
        super("ArmorAlert", "Alerts you and other players when your or someone's armor durability is low", ModuleCategory.CHAT);
        EntityUtil2 entityUtil22 = this;
        long cfr_ignored_2 = 0x399C72CE73D11287L ^ l;
        entityUtil2.booleanSetting_4 = new BooleanSetting("Render", (4 ^ 5) != 0);
        EntityUtil2 entityUtil23 = this;
        long cfr_ignored_3 = 0x596B505D1C3FC8ACL ^ l;
        entityUtil22.colorSetting = new ColorSetting("Color", Color.RED);
        EntityUtil2 entityUtil24 = this;
        long cfr_ignored_4 = 0x34F71511C78FC8F0L ^ l;
        entityUtil2.booleanSetting_6 = new BooleanSetting("Notification", (3 & 5) != 0);
        EntityUtil2 entityUtil25 = this;
        long cfr_ignored_5 = 0x1728A9CCBBFD3862L ^ l;
        entityUtil2.booleanSetting_5 = new BooleanSetting("Clientside", (2 ^ 3) != 0);
        EntityUtil2 entityUtil26 = this;
        long cfr_ignored_6 = 0x5B4A98BD9BAC046FL ^ l;
        entityUtil2.booleanSetting_3 = new BooleanSetting("Self", 3 >> 1);
        EntityUtil2 entityUtil27 = this;
        long cfr_ignored_7 = 0x2EF11ADE7F805AAEL ^ l;
        entityUtil2.booleanSetting_1 = new BooleanSetting("Others", 5 >> 2);
        EntityUtil2 entityUtil28 = this;
        long cfr_ignored_8 = 0x4190469114C81EBAL ^ l;
        entityUtil2.booleanSetting = new BooleanSetting("Friends", (4 ^ 5) != 0);
        EntityUtil2 entityUtil29 = this;
        long cfr_ignored_9 = 0x39EF9FCD029AC96EL ^ l;
        entityUtil2.booleanSetting_2 = new BooleanSetting("NoLongerLow Alert", 5 >> 3);
        EntityUtil2 entityUtil210 = this;
        long cfr_ignored_10 = 0xB22F61B304D290BL ^ l;
        long cfr_ignored_11 = 0x10404A03E0C97827L ^ l;
        long cfr_ignored_12 = 0x263437A66BA72688L ^ l;
        entityUtil2.numberSetting = new NumberSetting<Integer>("Threshold%", 10, 5 >> 2, 100);
        EntityUtil2 entityUtil211 = this;
        entityUtil2.set = Collections.newSetFromMap(new WeakHashMap());
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.colorSetting;
        entityUtil2.booleanSetting_4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[2 & 5] = this.booleanSetting_5;
        this.booleanSetting_6.addSubSettings(settingArray2);
        long cfr_ignored_13 = 0x708BB1386E8573E5L ^ l;
        Setting[] settingArray3 = new Setting[7];
        settingArray3[5 >> 3] = this.booleanSetting_4;
        settingArray3[4 ^ 5] = this.booleanSetting_6;
        settingArray3[2] = this.booleanSetting_3;
        settingArray3[3] = this.booleanSetting_1;
        settingArray3[4] = this.booleanSetting;
        settingArray3[5] = this.booleanSetting_2;
        long cfr_ignored_14 = 0x6F0B07930C328341L ^ l;
        settingArray3[6] = this.numberSetting;
        this.registerSettings(settingArray3);
    }

    private static /* synthetic */ boolean lambda$onUpdate$0(Player object) {
        long l = longValue ^ 0x7CDE32E04B7EL;
        Player class_16572 = object;
        object = WorldUtils.getEntities().iterator();
        String string = PlayerInfoUtil.getString_4();
        while (object.hasNext()) {
            Player class_16573 = class_16572;
            Entity class_12972 = (Entity)object.next();
            int n = class_12972.equals((Object)class_16573);
            while (n != 0) {
                n = 3 & 4;
                if (string != null) continue;
                return n != 0;
            }
        }
        return true;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil2.longValue = VectorUtil.calcUtil3_2(4358019391556944096L, 1474352211392027725L, MethodHandles.lookup().lookupClass()).calcLong_10(113394465778164L);
                        EntityUtil2.listOfObject = new Object[111];
                        EntityUtil2.listOfString_2 = new String[111];
                        EntityUtil2.doVoid_779();
                        EntityUtil2.map = new HashMap<K, V>(13);
                        var11 = EntityUtil2.longValue ^ 55441921815061L;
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
                        var20_3 = new String[22];
                        var18_4 = 0;
                        var17_5 = "\u00fb\u0019\u0002m\u00ed\u00e0[\u0003U\u008c\u000f\u0018z\u0015\u00b6\u007f\u00dd!p\u00d9I\u0096\u00b1x\u00c5\u00caV\u00b9z\u0090\u0087\u00b7.\u0012{\u00d2\u00f0x\n^\u00e5\u0016\u00f1\u0006\u00a6)\u00f32\u00185M\u0084\u00ce\u000b\r\u009a\u0010C\u00c8\u00dc8\u00b0(\u00c0\u0093\u0088\"Q.\u00f1\u00abH\f@C\u00a2*\u00df\u00c0\u008e{\u00a1\u00c9\u00c3~:W\u00ee`1\u0012a\u001c\u0099N|#(\u00fc\u009b\u0018d2\u001cC`\u00b2\u00a2T\u00b5\fj\u008b\u00b8Co\u00fd\u009e\u00e1KWL;\u00a8\u00d5\u00f0\u0014D\u001dl\u00d8\u00dd?\u00f3\u00e0\u00f4\u0086?\u0010\u0006\u00f3I\u0081\u00e8A\u0005'\u00da\u0083\u00bb\u0085\u00d1\u00fb\u0086{@X4_\u00c5\u0015E_T\u0006t\u00ab\u00e6\u00eb\u00c4\u00e6\u00df\u0005\u00d5\u00d6D\u0004 (\u00f4K\u00a4|M\u0007\u00014\u00d3\u000e\u008a\u00c1Zo3J\u00e0\u00derZO\u00c5\u00bd\u0085\u00e2A\u00e1\u00bbWq\u00a4\u00cae2A\u0000\u0098\u0003\u00b1\u009b\u00ee8X\u0019\u0005NCu\f\u00f9~\u0099\u00e3\u00cf\u00c4# w\u00a0\u0006\u008a\u00d5J\u008e4\u0093\u0088\u00ebU.\u0016W\nn\u0082\u00aa&qM!\u0085\u0005\u00fc;\u001a\u00af\u008cQ\u00e9C\u00f9\u00b6\u00fay\u00ffW\u00d9\u00dc\u0010\u00d2\u00d2\u0004\u0014\u00b7:-\u00a4\u00ec\u00d4_\u00ab\u00d9\u00f0\u0095\u00e1\u0010;b\u00ae\u00f8\u0090\u00b14\u00ce\u0003\u00e3\u00ac\u00f6<~3\u00f9\u0018\"\u00b3\u00d0\u00dev\r\u0010\b\u0012\u0016\u00ac\u00e4[\u0091\u008c\\\u009f\u00b4\u00a5\u00c2#\u00feQ4@^D1\u00ea\u00c2Ci\u0096\"\u008b_\u00f4\u0015n\u0001\u00c6\u00dfI\u008f\u0083B\nP\u0014\u00bb\u000fCL\u008b\u00a6\u00d9<\u00d4\u00f120\u00e8{&\u00edZB\u0096Oa\u00cc\u00a6\u00bc}\u0017\r@\u00c3N\u00ce\r\u009c\u00acU\u0088\u008a)\u00bd,0v\u00b0\u0085\u0017\f\u0012~\u00f0\u00b65mW\u009c\b'X)=5\u0084.\u00cc\u008eM\u00c5\u00c3\u00bfJ\u00f0Iwg\u00b9\u00e0\u00c8\"|W\u00f0Gr\u00b0\u001e\u00ca\u00b1\u0006f\u0002 \u00ce\u00a7\u0002\u008b\u00b1\u0097b$\u009by\u0001\u00d3\u00bb\u00cd\u00c6\b\u001b\u00bc\u0096M\u00be7z\u008d\u00bct\u0099\u0082}\u007f{\u00b1(\u00a4P\u0012.D&\u008e\f\u000b\u00fa]z\u009e\u00feW\u00c8X8\u0097\u00bd]\u00ff\u0098U>\u00c5mz#@\u001e\u00b6I\u00fe\u0083\u00b7S\u00b7\u0015\u00120\u0012\u008e\u0097hWU\u001eh\u00c6\u009ea\u00f9\u0018\u00c86\u00a8\u00ad\u00e5\u00aa\u0001\u000b7\u00b5q\u008c/\nl>\u001b\u00d6\u00e6\u00e3w\u00b4\t\u00c24\u00ef8\u00d0a\u00ba#>\u0092\u00c4?0\u0000\u00e1\u00aa\u00e5\u009b!#\u00b6)\u001e\u000eE\u0000\u008a\u00ed\u00b1@\u00b5\u00b2\u0000\u00e7\u0011\u00c1F\u008f\u00bf\u00ea;\u00a5\u00ab\u001aiV\u0015h^\u0083\u000e\u001c\u00bd\u0013\u0016M\u00be\u00b8\u0019\u0082N(T\u00bf\u00a1V\u00beP\u00d6\u00feeM\u0082\u00fe\u00ac\u0012\u001f\u00ca\u00e6\u00d0\r\u008d\u00ab\u000b\u00bfw\u00e9\u00f5\u00b2\u00a0\u001ay\u00ffS\u00c0\f\u00f6\u0087\u00c6]\u00ff\u00d1\u0010\u0012\u00ea<\u00dd.M\u00d1\u00d0\u00d5\u008di\u00a8\u0085\u00a21\u00ab\u0080\u0019\u00a9\u00d1\u00fa\u00f7Ow\u00b4\u008e3\u00eb;\u00e4 M\u00d5b\u001f-\n\u007f\u009c`\u00f7\u00f5_4=\u00ae\u00e1\u00b4\u00a0\u00e0\u0095\u0098\u00db\u00e0)\u00e1\u00dd@\u00a7g \u000e\u00f5G:\u0089\u00c5\u00d0[\u00d5\u00e4[\u00c9\u00d3\u0081\u00884\u0097\u00f9\u00eaU\u0080c\u000e2\u0092s\u00ce\u00b1'\u00ee\u00a0R<\u0098\u00bd\u00ae\u00c3\u001e\u001f\u0097\u00a3a\b\f\u0092\u00be<Z\u00d6\u00c85\u00f1\u00ffJfyx\u00dev\u00ec\u00b2\u00ff\u00f9\u0097\u00ad\u00d2\bx\n\u0090nWuh\u0096A=\u0092\u00e5s\u00ddB\u00da\u00a5\u00183,\u00ac\u00ae\u001b\u00fa\u0099$z\u00f4u\u00d1\u00efa\u00af\u00ffz\u009fs\u00d0, \u00f2\u00fc \u00af\u0012\u00b96u\u00d3s\u00f9\u00ba(\u0012$'b\f\u000e\u0082\u00f5[>\u00ce\u00a0^\u0081G\u00a7jV8\u00bc\u00b8~";
                        var19_6 = "\u00fb\u0019\u0002m\u00ed\u00e0[\u0003U\u008c\u000f\u0018z\u0015\u00b6\u007f\u00dd!p\u00d9I\u0096\u00b1x\u00c5\u00caV\u00b9z\u0090\u0087\u00b7.\u0012{\u00d2\u00f0x\n^\u00e5\u0016\u00f1\u0006\u00a6)\u00f32\u00185M\u0084\u00ce\u000b\r\u009a\u0010C\u00c8\u00dc8\u00b0(\u00c0\u0093\u0088\"Q.\u00f1\u00abH\f@C\u00a2*\u00df\u00c0\u008e{\u00a1\u00c9\u00c3~:W\u00ee`1\u0012a\u001c\u0099N|#(\u00fc\u009b\u0018d2\u001cC`\u00b2\u00a2T\u00b5\fj\u008b\u00b8Co\u00fd\u009e\u00e1KWL;\u00a8\u00d5\u00f0\u0014D\u001dl\u00d8\u00dd?\u00f3\u00e0\u00f4\u0086?\u0010\u0006\u00f3I\u0081\u00e8A\u0005'\u00da\u0083\u00bb\u0085\u00d1\u00fb\u0086{@X4_\u00c5\u0015E_T\u0006t\u00ab\u00e6\u00eb\u00c4\u00e6\u00df\u0005\u00d5\u00d6D\u0004 (\u00f4K\u00a4|M\u0007\u00014\u00d3\u000e\u008a\u00c1Zo3J\u00e0\u00derZO\u00c5\u00bd\u0085\u00e2A\u00e1\u00bbWq\u00a4\u00cae2A\u0000\u0098\u0003\u00b1\u009b\u00ee8X\u0019\u0005NCu\f\u00f9~\u0099\u00e3\u00cf\u00c4# w\u00a0\u0006\u008a\u00d5J\u008e4\u0093\u0088\u00ebU.\u0016W\nn\u0082\u00aa&qM!\u0085\u0005\u00fc;\u001a\u00af\u008cQ\u00e9C\u00f9\u00b6\u00fay\u00ffW\u00d9\u00dc\u0010\u00d2\u00d2\u0004\u0014\u00b7:-\u00a4\u00ec\u00d4_\u00ab\u00d9\u00f0\u0095\u00e1\u0010;b\u00ae\u00f8\u0090\u00b14\u00ce\u0003\u00e3\u00ac\u00f6<~3\u00f9\u0018\"\u00b3\u00d0\u00dev\r\u0010\b\u0012\u0016\u00ac\u00e4[\u0091\u008c\\\u009f\u00b4\u00a5\u00c2#\u00feQ4@^D1\u00ea\u00c2Ci\u0096\"\u008b_\u00f4\u0015n\u0001\u00c6\u00dfI\u008f\u0083B\nP\u0014\u00bb\u000fCL\u008b\u00a6\u00d9<\u00d4\u00f120\u00e8{&\u00edZB\u0096Oa\u00cc\u00a6\u00bc}\u0017\r@\u00c3N\u00ce\r\u009c\u00acU\u0088\u008a)\u00bd,0v\u00b0\u0085\u0017\f\u0012~\u00f0\u00b65mW\u009c\b'X)=5\u0084.\u00cc\u008eM\u00c5\u00c3\u00bfJ\u00f0Iwg\u00b9\u00e0\u00c8\"|W\u00f0Gr\u00b0\u001e\u00ca\u00b1\u0006f\u0002 \u00ce\u00a7\u0002\u008b\u00b1\u0097b$\u009by\u0001\u00d3\u00bb\u00cd\u00c6\b\u001b\u00bc\u0096M\u00be7z\u008d\u00bct\u0099\u0082}\u007f{\u00b1(\u00a4P\u0012.D&\u008e\f\u000b\u00fa]z\u009e\u00feW\u00c8X8\u0097\u00bd]\u00ff\u0098U>\u00c5mz#@\u001e\u00b6I\u00fe\u0083\u00b7S\u00b7\u0015\u00120\u0012\u008e\u0097hWU\u001eh\u00c6\u009ea\u00f9\u0018\u00c86\u00a8\u00ad\u00e5\u00aa\u0001\u000b7\u00b5q\u008c/\nl>\u001b\u00d6\u00e6\u00e3w\u00b4\t\u00c24\u00ef8\u00d0a\u00ba#>\u0092\u00c4?0\u0000\u00e1\u00aa\u00e5\u009b!#\u00b6)\u001e\u000eE\u0000\u008a\u00ed\u00b1@\u00b5\u00b2\u0000\u00e7\u0011\u00c1F\u008f\u00bf\u00ea;\u00a5\u00ab\u001aiV\u0015h^\u0083\u000e\u001c\u00bd\u0013\u0016M\u00be\u00b8\u0019\u0082N(T\u00bf\u00a1V\u00beP\u00d6\u00feeM\u0082\u00fe\u00ac\u0012\u001f\u00ca\u00e6\u00d0\r\u008d\u00ab\u000b\u00bfw\u00e9\u00f5\u00b2\u00a0\u001ay\u00ffS\u00c0\f\u00f6\u0087\u00c6]\u00ff\u00d1\u0010\u0012\u00ea<\u00dd.M\u00d1\u00d0\u00d5\u008di\u00a8\u0085\u00a21\u00ab\u0080\u0019\u00a9\u00d1\u00fa\u00f7Ow\u00b4\u008e3\u00eb;\u00e4 M\u00d5b\u001f-\n\u007f\u009c`\u00f7\u00f5_4=\u00ae\u00e1\u00b4\u00a0\u00e0\u0095\u0098\u00db\u00e0)\u00e1\u00dd@\u00a7g \u000e\u00f5G:\u0089\u00c5\u00d0[\u00d5\u00e4[\u00c9\u00d3\u0081\u00884\u0097\u00f9\u00eaU\u0080c\u000e2\u0092s\u00ce\u00b1'\u00ee\u00a0R<\u0098\u00bd\u00ae\u00c3\u001e\u001f\u0097\u00a3a\b\f\u0092\u00be<Z\u00d6\u00c85\u00f1\u00ffJfyx\u00dev\u00ec\u00b2\u00ff\u00f9\u0097\u00ad\u00d2\bx\n\u0090nWuh\u0096A=\u0092\u00e5s\u00ddB\u00da\u00a5\u00183,\u00ac\u00ae\u001b\u00fa\u0099$z\u00f4u\u00d1\u00efa\u00af\u00ffz\u009fs\u00d0, \u00f2\u00fc \u00af\u0012\u00b96u\u00d3s\u00f9\u00ba(\u0012$'b\f\u000e\u0082\u00f5[>\u00ce\u00a0^\u0081G\u00a7jV8\u00bc\u00b8~".length();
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
                            var20_3[var18_4++] = EntityUtil2.calcString_732(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00dd\u00f7A\u008f\u0089`M\u001d\u0094\u0015V&P\u008a\u00b3\u00b5\u00a8R\u00cb\"\u00b7N\u0089\u00cf\u0000g\u00c92\u0093l\u0006\u009a3\u00c4\u00ea\u00e8\u00c2d\u00cac\u0013\u00dbZ,flN\u00bc\u0018\u0081\u0096\u00c2\u00e7\u00dc,\u00d6\u00b0\u0018n3\u00da~\u00ebY lA\n\u00d3+f\u00ba\u00e0\u0013\u00b0\u00f4I\u00aa\u008e'Rz\u0000X\u0005\u00d6U\u0018\u0093\u0084\u00c6\u0004q+\u00c0K\u00d2";
                            var19_6 = "\u00dd\u00f7A\u008f\u0089`M\u001d\u0094\u0015V&P\u008a\u00b3\u00b5\u00a8R\u00cb\"\u00b7N\u0089\u00cf\u0000g\u00c92\u0093l\u0006\u009a3\u00c4\u00ea\u00e8\u00c2d\u00cac\u0013\u00dbZ,flN\u00bc\u0018\u0081\u0096\u00c2\u00e7\u00dc,\u00d6\u00b0\u0018n3\u00da~\u00ebY lA\n\u00d3+f\u00ba\u00e0\u0013\u00b0\u00f4I\u00aa\u008e'Rz\u0000X\u0005\u00d6U\u0018\u0093\u0084\u00c6\u0004q+\u00c0K\u00d2".length();
                            var16_7 = 64;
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
                            var20_3[var18_4++] = EntityUtil2.calcString_732(var21_9).intern();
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
                EntityUtil2.listOfString = var20_3;
                EntityUtil2.listOfString_1 = new String[22];
                EntityUtil2.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u000b\u00f4\u00e2\r/5\u00bf\u00dedK0\\\u00ef\u00fa\u00c0\u00df";
                var5_15 = "\u000b\u00f4\u00e2\r/5\u00bf\u00dedK0\\\u00ef\u00fa\u00c0\u00df".length();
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
                    var4_14 = "U\u00f2_\u00cdU\u00a9\u00c4\u008f\u00e0\u00bal\u00ee\u0010\u00d9E\u00d3";
                    var5_15 = "U\u00f2_\u00cdU\u00a9\u00c4\u008f\u00e0\u00bal\u00ee\u0010\u00d9E\u00d3".length();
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
        EntityUtil2.listOfLong = var6_12;
        EntityUtil2.listOfInteger = new Integer[4];
        EntityUtil2.listOfString[1] = "o\u0089\u00ff\u00b12\u009cH\u00a5";
        EntityUtil2.listOfString[6] = "\u00a8\u00d3\u008a\u008b\u00f1\u00d0\u0092\\";
        EntityUtil2.listOfString[7] = "\u00b3ZZ\u00add<\u00fe\u0092";
        EntityUtil2.listOfString[8] = "$\u009b\u00fcK\u00d0\tj\u00fd'\t)\u00aa/Z\u008ey";
        EntityUtil2.listOfString_2[12] = "java/lang/Boolean";
        EntityUtil2.listOfString_2[23] = "java/lang/Void";
        EntityUtil2.listOfString_2[25] = "java/lang/Integer";
        EntityUtil2.listOfString_2[33] = "java/lang/Float";
        EntityUtil2.listOfString_2[44] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_368(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_732(byte[] byArray) {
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

    private static String calcString_733(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4190;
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
            EntityUtil2.listOfString_1[n2] = EntityUtil2.calcString_732(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_947(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityUtil2.calcString_733(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1073(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_944(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57CA;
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
            EntityUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_945(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = EntityUtil2.calcInt_944(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1074(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_946(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 54;
            case 2 -> 16;
            case 3 -> 36;
            case 4 -> 5;
            case 5 -> 53;
            case 6 -> 47;
            case 7 -> 63;
            case 8 -> 42;
            case 9 -> 50;
            case 10 -> 0;
            case 11 -> 2;
            case 12 -> 45;
            case 13 -> 59;
            case 14 -> 1;
            case 15 -> 8;
            case 16 -> 32;
            case 17 -> 28;
            case 18 -> 40;
            case 19 -> 57;
            case 20 -> 48;
            case 21 -> 43;
            case 22 -> 4;
            case 23 -> 25;
            case 24 -> 24;
            case 25 -> 6;
            case 26 -> 15;
            case 27 -> 62;
            case 28 -> 33;
            case 29 -> 37;
            case 30 -> 12;
            case 31 -> 51;
            case 32 -> 52;
            case 33 -> 23;
            case 34 -> 10;
            case 35 -> 38;
            case 36 -> 11;
            case 37 -> 19;
            case 38 -> 58;
            case 39 -> 14;
            case 40 -> 29;
            case 41 -> 55;
            case 42 -> 56;
            case 43 -> 26;
            case 44 -> 60;
            case 45 -> 49;
            case 46 -> 61;
            case 47 -> 41;
            case 48 -> 46;
            case 49 -> 30;
            case 50 -> 27;
            case 51 -> 22;
            case 52 -> 13;
            case 53 -> 39;
            case 54 -> 21;
            case 55 -> 9;
            case 56 -> 18;
            case 57 -> 34;
            case 58 -> 44;
            case 59 -> 31;
            case 60 -> 35;
            case 61 -> 17;
            case 62 -> 20;
            default -> 3;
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
        EntityUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_779() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "AV\u001cfRw]L\u001e:HcMOU+LkKJ\u000ffIo^HU\u03e3";
        objectArray[1] = "\u0010T\n\"\u0014\"\u0010T\u001d~\u0018-\n\u001f\u001d`\u00188\rnO9H";
        objectArray[2] = "0\u007fssP(,eq/J<<f:>M/:#g8V)6css`20aq<L\u000e:y`4L:";
        objectArray[3] = "5.*\u0007@\u0000)4([Z\u001497cJ^\u001c?29\u0007[\u0018*0c[W\u001b>9?\u0007\u012b";
        objectArray[4] = "Z\u0006_\u0012uxQ\tN]\b`B\u000eG\u0014";
        objectArray[5] = "w<%]odk&'\u0001up{%l\u0010qx} 6]|aq`7\u0007t}k`\u0015\u001co}|\u001b6\u001aqb";
        objectArray[6] = "\u0014+j\u000f?c\n#p@]\u007f\r>";
        objectArray[7] = "\u00127\ni9m\u00127\u001d55b\b|\u001d+5w\u000f\rMvd";
        objectArray[8] = "5o\u0014JiE5o\u0003\u0016eJ/$\u0003\be_(UWP2";
        objectArray[9] = "c8~-k\u001b\u007f\"|qq\u000fo!7`v\u001cidjfm\u001ae$~-J\u000bx>pm~";
        objectArray[10] = "1i\u000bu\u000fd:f\u001a:nj1m\u001e`";
        objectArray[11] = "~\u00114ZG=~\u0011#\u0006K2dZ#\u0018K'c+qB\u001fc";
        objectArray[12] = Boolean.TYPE;
        EntityUtil2.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "u4\nJ|Bk<\u0010\u0005\u001bCz'\u001d_=E";
        objectArray[14] = "\fGA\u001c\u001e\f\u0007HPSr\u000f\tJR\u001c^";
        objectArray[15] = "%\u0014^eXI;\u001cD*%Y;";
        objectArray[16] = "Qy\u001alKEQy\r0GJK2\r.G_LC\\w\u0010\u001d";
        objectArray[17] = "YR\u0011b/1EH\u0013>5%UKX/26S\u000e\u0018#)-PI\u0015-)-YNX\u000220_F\u001f/<0_O\u0018\u0018$4S";
        objectArray[18] = "\u0007R}W\u001a2\u0019Zg\u0018R2\u0003P\u007f_[)CcySP.\u000eR\u007fS";
        objectArray[19] = "B6y\u0014(+^,{H2?N/0Y67H*j\u0014;.DjLO)6H6V[95l\u0014W";
        objectArray[20] = "I\u0018\u0007sHyU\u0002\u0005/RmE\u0001N>VeC\u0004\u0014s[|OD\u0013$IxC\u0007N\u0014hiJ\u000b\u00144Ubk\u000b\u000e<]iT";
        objectArray[21] = "\u0011\t\u001b|G]\r\u0013\u0019 ]I\u001d\u0010R1YA\u001b\u0015\b|\\E\u000e\u0017R\u027b";
        objectArray[22] = "c.-\u0013W\u001dc.:O[\u0012ye:Q[\u0007~\u0014o\u000e\u000e";
        objectArray[23] = Void.TYPE;
        EntityUtil2.listOfString_2[23] = "java/lang/Void";
        objectArray[24] = "zfx/>\u0011f|zs$\u0005v\u007f1b \rpzk/-\u0014|:yd-\u0010`fz/!\u000bqasdb)zpjm)";
        objectArray[25] = Integer.TYPE;
        EntityUtil2.listOfString_2[25] = "java/lang/Integer";
        objectArray[26] = "1<&\u001c.\u001a-&$@4\u000e=%oQ3\u001d;`4F5\u0003-`\u0012F.\u00060)\u0014F5\u0003-";
        objectArray[27] = "];EfTmA!G:NyQ\"\f+JqW'VfGh[ge$IzS%Q";
        objectArray[28] = "p\u0002s)$nl\u0018qu>z|\u001b:d:rz\u001e`)7kv^as?wl^Dk7bz\u0002As?wl";
        objectArray[29] = "]\u0014!CPL]\u00146\u001f\\CG_6\u0001\\V@.d^\r\u001c";
        objectArray[30] = "M\u0013&\tr?M\u00131U~0WX1K~%P)c\u0010&o";
        objectArray[31] = "\u001e `h~\r\u0015/q'\u0019\u000f\u0000$ql\"";
        objectArray[32] = "5~\u001c:\b\u0015)d\u001ef\u0012\u00019gUw\u0016\t?b\u000f:\u001b\u00103\"\u000e`\u0013\f)\"2`\u001f\r\u000fx\u0012x\t";
        objectArray[33] = Float.TYPE;
        EntityUtil2.listOfString_2[33] = "java/lang/Float";
        objectArray[34] = ",\tMU[=0\u0013O\tA) \u0010\u0004\u0018F:&UY\u001e]<*\u0015MUg=.\u0019O\tz-7\u000fC\u0015N";
        objectArray[35] = "\u001fbM\u0003w\u0013\u0003xO_m\u0007\u0013{\u0004Ni\u000f\u0015~^\u0003d\u0016\u0019>LHd\u0012\u0005bO\u0003h\t\u0014eFH++\u001ft_A`%\u0011dOJj\u0014\t";
        objectArray[36] = "k\u001b\f\u0002Y}B\"\u0010\u0018[!X6\u0000\u001b\u00100_%\u0006^M6D#\n\u001eY}c2\u0017\u0004W=Wl";
        objectArray[37] = "\u001e}V+\u001bt\u0002gTw\u0001`\u0012d\u001ff\u0005h\u0014aE+\bq\u0018!B`\u001du\u0018aV+*n\u001d`CV\fu\u0005f_b";
        objectArray[38] = "*4|\u0015lr4<fZ\u0001h,9o\u00176n/;y";
        objectArray[39] = "!G\u0015\n\u0012W?O\u000fEqC;";
        objectArray[40] = "pBSJ$DY{OP&\u0018Co_Sm\tD|Y\u00160\u000f_zUV$DxkHL*\u0004L5";
        objectArray[41] = "S\u0001{LU\fN\u0014#n\u0014\u0001V\u0012";
        objectArray[42] = "7\u0010#\u007f\u0011\u0013+\n!#\u000b\u0007;\tj2\u000f\u000f=\f0\u007f\u0002\u00161L7(\u0010\u0012=\u000fj\u0017\f\b,\u0011";
        objectArray[43] = "\u001f?Vg[\u0011\u0003%T;A\u0005\u0013&\u001f*E\r\u0015#EgH\u0014\u0019cC,G\u0000\u0015?\u001f/F\n\u0004cx\u000fF\n\u0004\u001fT'M\u0001\u0002(C";
        objectArray[44] = Double.TYPE;
        EntityUtil2.listOfString_2[44] = "java/lang/Double";
        objectArray[45] = "_=r\u000b`\u0001C'pWz\u0015S$;F~\u001dU!a\u000bs\u0004Ya`Q{\u0018CaPKf\u001dD6@Q{\u0018C";
        objectArray[46] = "!f`d5.!fw89!;-w&94<\\%xap";
        objectArray[47] = "\u0003t\f3^y\u0003t\u001boRv\u0019?\u001bqRc\u001eNK.\u0001";
        objectArray[48] = "98:\u001d&\u000e%\"8A<\u001a5!sP8\u00123$)\u001d5\u000b?d8E1\u0015\"9sA1\u00152//\u001d\u0011\r3$)a1\u00152//\u0001\u0010";
        objectArray[49] = "60\nG*D'dV92)ad\u001a_2W5bUH[\u00103\u007f\fP%D50\u001b9";
        objectArray[50] = "\u0017d'nJB@as=&UEcM-LgDsj1@SR\u000fl+FE\u0019bt3G[)`{aXN\u00193/hV<";
        objectArray[51] = "4Y\u0005XIpc\u000b\fA#\u04a4\u000e\\\u0017AG$p\u001f\u0013A@A4\u0018\u000eBF?w\u001c\u000eE#";
        objectArray[52] = "Iu\u001dfcM\\w\u001cyZ\bDq\u0007f\u001d\u0018-u\u001ayaNPy\u001fzbvIu\u001dfcM\\w\u001cyZ";
        objectArray[53] = "u<b\u001c\nU5iaEg]d,\u001d\u0000\u000b|n6!'\nTe='\u0010\u001d2th;\u0000\u0000\nb.e\u0007g";
        objectArray[54] = "\n}\u0002%\u0014\u0011]xVvx\u0000Yjmr\u001c\u0012Y\u0016\fq\u001f\u001fYwJ C\u001d4";
        objectArray[55] = "?\u0015AF&\".A\u001d8\u053cOhG\u001dX(.8N\u0018D";
        objectArray[56] = "\u000b\t\u0004\f}I\nKX[\u0010L\u001f\u000bcZld\b\u0013]ryRr\u000e\u0006Qb\u0014J\u0004\u0006Hw*\u001b\u0014\u0001UwXI\bSN\u0010";
        objectArray[57] = "\u0000\u001f\u0004-@\u0006\u0016YZ*'Q\u0010[9,]_\u001bH=1KB\u001d'X.@Z\u0018Y\u001b*@]}Z\u0001-FA\u001b\u001aZ:\u0019>";
        objectArray[58] = "=zG[(#>6U\u000eN=);d]*/)\u001du~N2$5\u0001\f3>!6\u00024";
        objectArray[59] = "RfU\u0002_-C2\t|@@\u00054\t\u001cQ!U=\f\u0000";
        objectArray[60] = "fQ(\u001dnNiW3Y^Dh\\,H7HQR,X3.?Ix\u0018>_oT)L^";
        objectArray[61] = "\u0003\u000f|\u001eFvM^u\u001a xC]f\u0017\\~E0-NQ~XJv\u0005\u0011d?";
        objectArray[62] = "\u0016Ay2\u0015R\u0000\u0007'5r\u0006\u0011\u0010`\u0014\u000e\u0010\n\u001fpOH\u0014\f\u001dz1\u000b\u0010\f\u001a\u001f2\u0011\u0017\n\u0006yrJ\u0000Uyb,\u000f\u000b\u0014\u001f\"w\u0018Tk\u0019\u007f=IR\u0016\u0015z>Jj\u0016\u001ab.\r\fVAuqr";
        objectArray[63] = "\u000b}M\u0017)ZSyF\u0010T*,M}-3\u0018\u0000>\\\u0016k\u001c\u000b9";
        objectArray[64] = "@\u0000Q\u0004X\u0014O\u0006J@h\n@\u000eLQ/\u001a)ZC\fU\u0014X\n^]\u0001t@\u0000Q\u0004X\u0014O\u0006J@h";
        objectArray[65] = "UKe\u001c\nBG\bq]x^;HcK\u001cZE\u000bgK\u001b?";
        objectArray[66] = "\u001dqE,6TCyY'T[\u001ek@\"8iO*\u001f~l>IiG!1@\nmG&TQ\u001e&^7d\u0002J/PE";
        objectArray[67] = "!y\bW\u0013i;l\u0014\u001dqh)k\"[\u000bn.v\nG\rvDs\u0001C\u001c~ k\u0002\u001dJ\u0007!f\fM\u001fc5mQYq";
        objectArray[68] = "[\u0001Sld\u000fMG\rk\u0003Z@U5~n\u0006XK\u0005-:\u000fV9";
        objectArray[69] = "s\u001a\u0015\n!|cB\u001c\u0005D.t\u0004!\u0016> \u007f\u0017zP:&}\u001d\u0004\u0013>&zx";
        objectArray[70] = "NxhG\u0017J\u0004~*SsCS:5D\u001fq\u0003\u007fi\u0019J&^&'\u0018K[R#$\u001bs";
        objectArray[71] = "\u001eU2#:\u0015\u000f\u0001n]\u0246xI\u0007n=4\u0019\u0019\u000ek!";
        objectArray[72] = "i3U\\F7h?\u0013K ;?1$W\\5.,\u0004J hm-\tWO&<$\r1";
        objectArray[73] = "1TPGt\u00182\u0005\u000bJ\u0006\u000bmPSYQ\\3\u0007\u000b58]<MOM\u007f\u0017e^";
        objectArray[74] = "2\u001d\u0012Ss}#IN-\u014d\u0010%\u001f\u000fBda&S\u001d\u0017";
        objectArray[75] = ":\u0013G[)(+G\u001b%\u0250EmA\u001bE'$=H\u001eY";
        objectArray[76] = "t\\\u0001\u0013gSs\u0003\u0000IYDr\u001d\u0016\u0014\")4\n\u0018\u00004Hr[D\u0002Y\u0019yPB\u0010(Id\u0001\u0016p";
        objectArray[77] = "VY&<l\u0014\u001bE{'\u0003G\u0010Bs*x*VU}>nK\u0010\u0004!<\u0003\u001a\u001b\u000f'.rJ\u0006^sN";
        objectArray[78] = "C+1DFp\u0018`q^!l\u001fk<#\u001e`\u0015k-BX1Ii@";
        objectArray[79] = "J)\u0018aI\u0007_+\u0019~p]H5!e\u0014ACI\u001fl\u0002\u0007\u00164\u0013i\u0001\u0004.";
        objectArray[80] = "`3@\u0003UZvu\u001e\u00042\bpdG\u00182\u0012#6B\u001a^X%tV~]\u000f,uTN\u000e[%{&";
        objectArray[81] = ".|iq-*>ro\u007fJ0#zd{6'4Nh|6+(z~\u000001.l5m()/r\u0005o'{0g5<sr>\u0015";
        objectArray[82] = "\f\u0004P\rJ+\u001dP\fs\u046cF\u0004EB\u001d\u000bz\u001dPT\u0002";
        objectArray[83] = "\u0016\u0002e-F\"D\u001e76!;\u0018\u0004 &@6\u0004bc%F \u0012\u0003%t\u001a\"\u007fR.\u007f\u001c0\u000e\u00023.HP";
        objectArray[84] = ";%D@\u0012@v9\u0019[}\u001bi?\u0018U\u0011)9\u007fG\r}\u0014f,\u0018W@\u0004>%\u00172";
        objectArray[85] = "\b<p\u001b\u0007\tSw0\u0001`\u0013PwG\u0011\u0010\u000f9<sL]\u0013Hln\u001d\ts";
        objectArray[86] = "P?\u0010x-a\u0002#BcJrE2Ss6tC_\u0018*;t^%Ca{n9";
        objectArray[87] = "<-\u001a41\u000f9}E1M>\u0011^2J&B8n\t:#\u0012gk";
        objectArray[88] = "C\u0012b|c\u007fRF>\u0002\u0558\u0012\u0014@>bmsDI;~";
        objectArray[89] = "D\f`H D\u0016\u00102SGL@\t>T*wCl5\u0012x\\G\u0013iI7H-\\+\u001azV\\\f6K.6";
        objectArray[90] = ")\u0001:E$6dVk\u001c\\\u0016\u0018tV\u0004e h@,I2q1";
        objectArray[91] = "\n\u0010suo\u001e\u001bD/\u000bGs[I/yqM\u0016Urb\u001eC\u0016\u001f.ko\u0013\u000bNz\u000b";
        objectArray[92] = "\u0011@\n][6\u0000\u0014V#\u0400[F\u0012VCU:\u0016\u001bS_";
        objectArray[93] = "tz=uG,}1$u=r{|\u000f>Xzl[:-V~m\u0000%<Lmn{,%L,\u0016<y$]{yr(-Y\u001d";
        objectArray[94] = "QDWR\u0000\u0002TL\u000fE|\u000bP_5P\u0018\rAB\b[9\r[J\u0000P\u0006dP\u0018\u0014\u0004\u001d\u0006AZ\u0015Y|";
        objectArray[95] = "r\\zt<r @(o[iwPC)1gkQ\"o`;i<sdk={M#y:i\u001b";
        objectArray[96] = "y@c<jOh\u0014?B\u0508\".\u0012?\"dC~\u001b:>";
        objectArray[97] = "l\"s\u00190\u00012*o\u0012R\u000eo8v\u0017><>y)Jck8:q\u00147\u0015{>q\u0013R\u0004ouh\u0002bW;|fp";
        objectArray[98] = "\u0014r!@\u0004YS8xS|OK'u\\+\u001a\u001bv-0\u0012GO#sZLOS(";
        objectArray[99] = "pg$u9X~{2`^\bca\u0018m;\n@z$I8\u001boa/\u0004![p~`~&\u0004q$^> \u0000jx }$\u0000m\u001d";
        objectArray[100] = "c[7|xE{Xi*\u0001DjH2vmv8\u0005l)\u0001\u0011u\u0004oqpAhU;\u0011";
        objectArray[101] = "*\n7iJ_:\u00041g-D'\u00057^JC+\r:sDC+\u0004=\u0018F\u0002%\u001d'hCRz\u0018[\"SX.\u0006%aWX)c;x_\u0004r\u001e7}\\\u0007J\f6)SMz_b ]?";
        objectArray[102] = "\u0018{e\t\u0004LE{x\b<\u0005y\"i\u0010XL\u0007am\u0010_)Cfp\u0013YW\u0000bp\u0014<";
        objectArray[103] = "?+\u0005\u0004\u0004Y.\u007fYz\u02f548t\\\u0018\u0012Fjh\u000e\u0003";
        objectArray[104] = ")\u0006yu\r\r{\u001a+nj\u0005-\u0003'i\u0007\u007f\u007f\f'g\u0007\u001e9]{ejO2V}w\u001b\u001f/\u0007)\u0017";
        objectArray[105] = "LVzL6EI\u0006%IJjn1Ss\fz'\u0000(]4IW\u0005x\u00021";
        objectArray[106] = "U'\u0012x@\u0012De\u0013%!\u0011CR\u0013 L\u0016T\u001cS?F\u0014]b\u0010;F\u00138,\u001bq\u001c\u0010I|\u0006 Hp";
        objectArray[107] = "yOfQ4\u0004dN-\u000b_\u0000s1bX8\u0017jLa\tc\u001a";
        objectArray[108] = ">~\u007fBU\u0019(8!E2N.:WXT]\u0003+xPR]C;zBS^%{!U\f!";
        objectArray[109] = ".68un#;= a\u0007)3+\u000f~n>>6+\u007f\u00076`j$`k|f(0\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\u0012w\rYzo\u0017\u007fUN\u0006g\u0019vIM\u0006u\u0012/T[a5G,\r6";
    }

    private static Class calcClass_690(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityUtil2.calcInt_946(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2070(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2071(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2072(long l, long l2) {
        int n = EntityUtil2.calcInt_946(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtil2.calcClass_690(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtil2.calcClass_690(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtil2.calcField_2070(clazz3, string2, clazz2)) != null) {
                    EntityUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtil2.calcField_2071(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtil2.calcClass_690(743905357392959L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2070(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2071(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2072(long l, long l2) {
        int n = EntityUtil2.calcInt_946(l, l2);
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
                clazz3 = EntityUtil2.calcClass_690(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtil2.calcClass_690(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtil2.calcMethod_2070(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtil2.calcClass_690(743905357392959L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtil2.calcMethod_2071(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtil2.calcClass_690(743905357392959L, 0L);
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

    private static MethodHandle calcMethodHandle_690(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'B' || c == 'A' || c == '\u00d6' || c == '\u00e7') {
                field = EntityUtil2.calcField_2072(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'B' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityUtil2.calcMethod_2072(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_948(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityUtil2.calcMethodHandle_690(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1075(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil2.class, "calcObject_947", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil2.class, "calcInt_945", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil2.class, "calcObject_948", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

