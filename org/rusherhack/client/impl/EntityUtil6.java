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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EndPortalBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.AvoidMode;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventBlockPosBlockState;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntityUtil6
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final EnumSetting<AvoidMode> enumSetting;
    public boolean boolValue;
    private final BooleanSetting booleanSetting_2;
    public static EntityUtil6 entityUtil6;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate eventPlayerUpdate) {
        long l = longValue ^ 0x278AFEBE3832L;
        String[] stringArray = FastBreak.getStringArray_12();
        EntityUtil6 entityUtil6 = object;
        block0 : switch (((AvoidMode)((Object)entityUtil6.enumSetting.getValue())).ordinal()) {
            case 1: {
                Minecraft class_3102 = Globals.Minecraft;
                ClientLevel NarrationElementOutput = class_3102.level;
                for (Entity class_12972 : NarrationElementOutput.method_18112()) {
                    boolean bl = class_12972 instanceof EnderMan;
                    if (stringArray != null) {
                        if (!bl) continue;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        EnderMan class_15602 = (EnderMan)class_12972;
                        LocalPlayer class_7462 = MonsterRoomFeature.player;
                        EntityUtil6 entityUtil62 = entityUtil6;
                        bl = entityUtil62.calcBool_150((Player)class_7462, class_15602);
                    }
                    if (!bl) continue;
                    eventPlayerUpdate.setPitch(90.0f);
                    if (stringArray == null) continue;
                    return;
                }
                break;
            }
            case 2: {
                Object object = null;
                double d = 200.0;
                Minecraft SaveAllCommand = Globals.Minecraft;
                ClientLevel NarrationSupplier = SaveAllCommand.level;
                Object object2 = NarrationSupplier.method_18112().iterator();
                block5: while (true) {
                    boolean bl = object2.hasNext();
                    while (bl) {
                        Entity class_12973 = (Entity)object2.next();
                        if (stringArray == null) break block0;
                        Minecraft class_3105 = Globals.Minecraft;
                        Entity class_12974 = class_12973;
                        LocalPlayer ChatTypeDecoration = class_3105.player;
                        bl = ((LivingEntity)ChatTypeDecoration).method_6057(class_12974);
                        if (stringArray != null) {
                            if (!bl) continue block5;
                            bl = class_12973 instanceof EnderMan;
                        }
                        if (stringArray != null) {
                            if (!bl) continue block5;
                            EnderMan class_15603 = (EnderMan)class_12973;
                            bl = ((Mob)class_15603).method_6510();
                        }
                        if (stringArray == null) continue;
                        if (bl) continue block5;
                        Minecraft SaveOffCommand = Globals.Minecraft;
                        Entity class_12975 = class_12973;
                        LocalPlayer class_7464 = SaveOffCommand.player;
                        double d2 = ((Entity)class_7464).method_5739(class_12975);
                        if (stringArray != null) {
                            double d3;
                            if (!(d2 < d)) continue block5;
                            object = (EnderMan)class_12973;
                            d2 = d = d3;
                        }
                        if (stringArray == null) break block5;
                        continue block5;
                    }
                    break;
                }
                Object object3 = object;
                if (stringArray != null) {
                    if (object3 == null) break;
                    object3 = object;
                }
                Object object4 = object3;
                float[] fArray = RotationUtils.getRotations(((Entity)object4).method_33571());
                object2 = fArray;
                EventPlayerUpdate eventPlayerUpdate2 = eventPlayerUpdate;
                eventPlayerUpdate2.setYaw((float)object2[5 >> 3]);
                eventPlayerUpdate2.setPitch(fArray[5 >> 2]);
                return;
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventBlockPosBlockState(EventBlockPosBlockState var1_1) {
        block25: {
            block24: {
                block20: {
                    block21: {
                        block23: {
                            block22: {
                                var2_2 = EntityUtil6.longValue ^ 90357648418138L;
                                var5_3 = this;
                                v0 = FastBreak.getStringArray_12();
                                var6_4 = Globals.Minecraft;
                                var9_5 = var6_4.player;
                                ((Entity)var9_5).method_5829();
                                var4_6 = v0;
                                var12_7 = var1_1;
                                var15_8 = var12_7.getclass_2680();
                                this = ((BlockBehaviour.class_4971)var15_8).method_26204();
                                v1 = ((Boolean)var5_3.booleanSetting.getValue()).booleanValue();
                                if (var4_6 == null) break block20;
                                if (v1 == 0) break block21;
                                v1 = this instanceof NetherPortalBlock;
                                if (var4_6 == null) break block22;
                                if (v1 != 0) break block23;
                                v1 = this instanceof EndPortalBlock;
                            }
                            if (var4_6 == null) break block20;
                            if (v1 == 0) break block21;
                        }
                        var1_1.setclass_265(Shapes.method_1077());
                    }
                    var18_9 = Globals.Minecraft;
                    var21_10 = var18_9.player;
                    v1 = ((Entity)var21_10).method_24828();
                }
                if (var4_6 != null) {
                    if (v1 == 0) {
                        var24_11 = Globals.Minecraft;
                        var27_12 = var24_11.player;
                        cfr_temp_0 = ((Entity)var27_12).method_18798().y - 0.0;
                        v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                        if (var4_6 != null) {
                            if (v1 < 0) {
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v1 = ((Boolean)var5_3.booleanSetting_1.getValue()).booleanValue();
                    }
                }
                if (var4_6 != null) {
                    if (v1 != 0) {
                        v1 = this instanceof BaseFireBlock;
                        if (var4_6 != null) {
                            if (v1 != 0) {
                                var1_1.setclass_265(Shapes.method_1077());
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v1 = ((Boolean)var5_3.booleanSetting_3.getValue()).booleanValue();
                    }
                }
                if (var4_6 != null) {
                    if (v1 != 0) {
                        v1 = this.equals(net.minecraft.world.level.block.Blocks.CACTUS);
                        if (var4_6 != null) {
                            if (v1 != 0) {
                                var1_1.setclass_265(Shapes.method_1077());
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v1 = ((Boolean)var5_3.booleanSetting_2.getValue()).booleanValue();
                    }
                }
                if (var4_6 == null) break block24;
                if (v1 == 0) break block25;
                v1 = this.equals(net.minecraft.world.level.block.Blocks.COBWEB);
            }
            if (v1 != 0) {
                var1_1.setclass_265(Shapes.method_1077());
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_150(Player object, EnderMan class_15602) {
        void var2_3;
        long l = longValue ^ 0x3B788B5B2DDAL;
        String[] stringArray = FastBreak.getStringArray_12();
        EntityUtil6 entityUtil6 = entityUtil62;
        EntityUtil6 entityUtil62 = object;
        EntityUtil6 entityUtil63 = entityUtil6;
        Minecraft class_3102 = Globals.Minecraft;
        Object object2 = class_3102.player;
        if (stringArray != null) {
            EquipmentSlot class_13042 = EquipmentSlot.HEAD;
            LocalPlayer class_7462 = object2;
            ItemStack class_17992 = ((LivingEntity)class_7462).method_6118(class_13042);
            Block class_22482 = net.minecraft.world.level.block.Blocks.CARVED_PUMPKIN;
            if (class_17992.method_7909().equals(class_22482.method_8389())) {
                return (3 ^ 3) != 0;
            }
            object2 = entityUtil62;
        }
        LocalPlayer ChatTypeDecoration = object2;
        Vec3 VanillaChestLoot = ((Entity)ChatTypeDecoration).method_5720().method_1029();
        void var26_13 = var2_3;
        EntityUtil6 entityUtil64 = entityUtil62;
        void var32_15 = var2_3;
        void var35_16 = var2_3;
        EntityUtil6 entityUtil65 = entityUtil62;
        EntityUtil6 entityUtil66 = entityUtil62;
        void var44_19 = var2_3;
        EntityUtil6 entityUtil67 = entityUtil62;
        Vec3 PlayerWallHeadBlock = new Vec3(((Entity)var26_13).method_23317() - ((Entity)entityUtil64).method_23317(), ((Entity)var32_15).method_5829().minY + (double)((Entity)var35_16).method_5751() - (((Entity)entityUtil65).method_23318() + (double)((Entity)entityUtil66).method_5751()), ((Entity)var44_19).method_23321() - ((Entity)entityUtil67).method_23321());
        double d = PlayerWallHeadBlock.method_1033();
        PlayerWallHeadBlock = PlayerWallHeadBlock.method_1029();
        double d3 = VanillaChestLoot.method_1026(PlayerWallHeadBlock) - (1.0 - 0.025 / d);
        d3 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        if (stringArray == null) return (boolean)d3;
        if (d3 > 0) {
            void var51_23 = var2_3;
            EntityUtil6 entityUtil68 = entityUtil62;
            d3 = (double)((LivingEntity)entityUtil68).method_6057((Entity)var51_23);
            if (stringArray == null) return (boolean)d3;
            if (d3 != false) {
                return (3 & 5) != 0;
            }
        }
        d3 = 0.0;
        return (boolean)d3;
    }

    @Subscribe(priority=-999)
    private void setEventMove(EventMove eventMove) {
        block5: {
            Minecraft class_3102;
            block4: {
                long l = longValue ^ 0x6DEFAE617276L;
                String[] stringArray = FastBreak.getStringArray_12();
                EntityUtil6 entityUtil6 = entityUtil62;
                entityUtil6.boolValue = 3 >> 2;
                if (!((Boolean)entityUtil6.booleanSetting_4.getValue()).booleanValue()) {
                    return;
                }
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                EntityUtil6 entityUtil62 = BlockPos.method_49638((Position)((Entity)class_7462).method_73189().method_1019(eventMove.getMotion()));
                class_3102 = Globals.Minecraft;
                if (stringArray == null) break block4;
                Minecraft SaveAllCommand = class_3102;
                ClientLevel NarrationElementOutput = SaveAllCommand.level;
                EntityUtil6 entityUtil63 = entityUtil62;
                if (!((Level)NarrationElementOutput).method_8500((BlockPos)entityUtil63).method_12223()) break block5;
                class_3102 = Globals.Minecraft;
            }
            Minecraft class_3105 = class_3102;
            Vec3 VanillaChestLoot = Vec3.ZERO;
            LocalPlayer ChatTypeDecoration = class_3105.player;
            ((Entity)ChatTypeDecoration).method_18799(VanillaChestLoot);
            eventMove.setMotion(Vec3.ZERO);
            entityUtil6.boolValue = 5 >> 2;
        }
    }

    public EntityUtil6() {
        long l = longValue ^ 0x5433CEA75441L;
        EntityUtil6 entityUtil6 = this;
        long cfr_ignored_0 = 0x619B9ACF3EAD9C8EL ^ l;
        long cfr_ignored_1 = 0x125FE92E35C28AB5L ^ l;
        super("Avoid", "Avoid dangerous stuff", ModuleCategory.WORLD);
        EntityUtil6 entityUtil62 = this;
        long cfr_ignored_2 = 0x6E4482A9D50C0C7FL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Fire", (4 ^ 5) != 0);
        EntityUtil6 entityUtil63 = this;
        long cfr_ignored_3 = 0x5A8306401534343BL ^ l;
        entityUtil62.booleanSetting_3 = new BooleanSetting("Cactus", (3 & 5) != 0);
        EntityUtil6 entityUtil64 = this;
        long cfr_ignored_4 = 0x3BF42DE22F875BDCL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Web", (4 ^ 5) != 0);
        EntityUtil6 entityUtil65 = this;
        long cfr_ignored_5 = 0x5A58EF7D1DA60DFAL ^ l;
        this.booleanSetting = new BooleanSetting("Portal", (2 & 5) != 0);
        EntityUtil6 entityUtil66 = this;
        long cfr_ignored_6 = 0x2BA23EE5B230C815L ^ l;
        long cfr_ignored_7 = 0x4524C23BFF312291L ^ l;
        this.enumSetting = new EnumSetting<AvoidMode>("Endermen", "Avoid looking into the eyes of endermen", AvoidMode.OFF);
        EntityUtil6 entityUtil67 = this;
        long cfr_ignored_8 = 0x25FB960E6A7B5DA4L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Unloaded", 5 >> 2);
        entityUtil6.boolValue = 3 ^ 3;
        EntityUtil6.entityUtil6 = entityUtil6;
        Setting[] settingArray = new Setting[(int)longValue_1];
        settingArray[3 & 4] = this.booleanSetting_1;
        settingArray[5 >> 2] = this.booleanSetting_3;
        settingArray[2] = this.booleanSetting_2;
        settingArray[3] = this.booleanSetting;
        settingArray[4] = this.enumSetting;
        settingArray[5] = this.booleanSetting_4;
        entityUtil6.registerSettings(settingArray);
    }

    @Subscribe(priority=-900)
    private void setEventMoveMount(EventMove$Mount eventMove$Mount) {
        block3: {
            long l = longValue ^ 0x77AF64B58E76L;
            String[] stringArray = FastBreak.getStringArray_12();
            EntityUtil6 entityUtil6 = entityUtil62;
            if (!((Boolean)entityUtil6.booleanSetting_4.getValue()).booleanValue()) {
                return;
            }
            EventMove$Mount eventMove$Mount2 = eventMove$Mount;
            EntityUtil6 entityUtil62 = eventMove$Mount2.getEntity();
            Object object = entityUtil62;
            if (stringArray != null) {
                if (object == null) {
                    return;
                }
                object = entityUtil62;
            }
            Entity class_12972 = object;
            BlockPos class_23382 = BlockPos.method_49638((Position)class_12972.method_73189().method_1019(eventMove$Mount.getMotion()));
            Minecraft class_3102 = Globals.Minecraft;
            ClientLevel NarrationElementOutput = class_3102.level;
            BlockPos class_23383 = class_23382;
            if (!((Level)NarrationElementOutput).method_8500(class_23383).method_12223()) break block3;
            Vec3 VanillaChestLoot = Vec3.ZERO;
            EntityUtil6 entityUtil63 = entityUtil62;
            ((Entity)entityUtil63).method_18799(VanillaChestLoot);
            eventMove$Mount.setMotion(Vec3.ZERO);
            entityUtil6.boolValue = 3 >> 1;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil6.longValue = VectorUtil.calcUtil3_2(1972503519205527968L, 7266946018421831903L, MethodHandles.lookup().lookupClass()).calcLong_10(236877298177978L);
                    EntityUtil6.listOfObject = new Object[124];
                    EntityUtil6.listOfString_2 = new String[124];
                    EntityUtil6.doVoid_1041();
                    EntityUtil6.map = new HashMap<K, V>(13);
                    var5 = EntityUtil6.longValue ^ 10769188414439L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[9];
                    var12_4 = 0;
                    var11_5 = "\u0096/u\u00d8g\u00f7\u00ad)\u009b\u0092\u0005\u00e3\u008a\u00a7j\u00a1@\u00da\u00b4\u00e2)H\u00ac\u00fa\u0099\u0003`\u0086\u00a0\u00ff\u00e3^jn]\u00ed\u00ed,\\\u00012\u0016\u00abV_rSh\u00aeBk\u00e4\u00c3\u00e9\u00f8V\u00b9\\(.\u00cf\u00e9A\u00da\u00e9Zz%\u0007\t\u00a3\u00d7\u00d8\u00d0*\u00c8\"\u00d1C\u00ff\u00ff \u0017\u0080r\u00c4\u0000.Re\u0098)~U\u00dd|\u00d3\t\u00dc\u008c-\u00cd\u0000\u00b7\u00c1\u0084\u00e5R\u00a1 PC\u00fd\u00fb(\u008e\u000e\u00e4ZV\u00d3\u00e2\u00ca\u00bc!x\u00adq D9\u00b7a\u00f0\u0007$\u0011\u00d8:\u00f1t\u00ebse\u00eb\u001e7\u0093\u00a0\u00ab\u00da\u00b0}\u00ae\u0092\u0010\u00f1\u0013\u001eBf}~\u00b6\u00f2=\u00ddo\u00b7\u00f3\u00d4\u0013\u0010\u00ff%\u00f8< \u0082\u0090\u00e3\u00ee\u000b\u00d9\u00bc\u000eagm\u0018\u001a9%\u001a\u00d1\u0004\u0093\u00ab\u00b5A\u0086nz\u0018\u0013tFkKO\u00cfRO\u00ad";
                    var13_6 = "\u0096/u\u00d8g\u00f7\u00ad)\u009b\u0092\u0005\u00e3\u008a\u00a7j\u00a1@\u00da\u00b4\u00e2)H\u00ac\u00fa\u0099\u0003`\u0086\u00a0\u00ff\u00e3^jn]\u00ed\u00ed,\\\u00012\u0016\u00abV_rSh\u00aeBk\u00e4\u00c3\u00e9\u00f8V\u00b9\\(.\u00cf\u00e9A\u00da\u00e9Zz%\u0007\t\u00a3\u00d7\u00d8\u00d0*\u00c8\"\u00d1C\u00ff\u00ff \u0017\u0080r\u00c4\u0000.Re\u0098)~U\u00dd|\u00d3\t\u00dc\u008c-\u00cd\u0000\u00b7\u00c1\u0084\u00e5R\u00a1 PC\u00fd\u00fb(\u008e\u000e\u00e4ZV\u00d3\u00e2\u00ca\u00bc!x\u00adq D9\u00b7a\u00f0\u0007$\u0011\u00d8:\u00f1t\u00ebse\u00eb\u001e7\u0093\u00a0\u00ab\u00da\u00b0}\u00ae\u0092\u0010\u00f1\u0013\u001eBf}~\u00b6\u00f2=\u00ddo\u00b7\u00f3\u00d4\u0013\u0010\u00ff%\u00f8< \u0082\u0090\u00e3\u00ee\u000b\u00d9\u00bc\u000eagm\u0018\u001a9%\u001a\u00d1\u0004\u0093\u00ab\u00b5A\u0086nz\u0018\u0013tFkKO\u00cfRO\u00ad".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = EntityUtil6.calcString_1056(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00a0\u00be\u0001\u00c0\u00d8a\u00a0\u0014\u0007\u00bc\u00e8#\u0003\u00c4\nN\u0010\u0097\u00fc\u00b6k\u00a2\u0095\u00b4Wn\u0001\u00a1\u00b7\u00df9\u00b9y";
                        var13_6 = "\u00a0\u00be\u0001\u00c0\u00d8a\u00a0\u0014\u0007\u00bc\u00e8#\u0003\u00c4\nN\u0010\u0097\u00fc\u00b6k\u00a2\u0095\u00b4Wn\u0001\u00a1\u00b7\u00df9\u00b9y".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = EntityUtil6.calcString_1056(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            EntityUtil6.listOfString = var14_3;
            EntityUtil6.listOfString_1 = new String[9];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -8314945739811396528L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        EntityUtil6.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        EntityUtil6.listOfString[0] = "\u00b4\u00d20\u00b7R\u0084V\u00f9";
        EntityUtil6.listOfString[4] = "\u00e3\r\u0099\u009d.\u00bby3";
        EntityUtil6.listOfString_2[4] = "java/lang/Double";
        EntityUtil6.listOfString_2[15] = "java/lang/Float";
        EntityUtil6.listOfString_2[19] = "java/lang/Boolean";
        EntityUtil6.listOfString_2[21] = "java/lang/Void";
        EntityUtil6.listOfString_2[26] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_495(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1056(byte[] byArray) {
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

    private static String calcString_1057(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DFF;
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
            EntityUtil6.listOfString_1[n2] = EntityUtil6.calcString_1056(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1302(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityUtil6.calcString_1057(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1488(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1299(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 39;
            case 2 -> 37;
            case 3 -> 63;
            case 4 -> 9;
            case 5 -> 54;
            case 6 -> 15;
            case 7 -> 23;
            case 8 -> 32;
            case 9 -> 14;
            case 10 -> 42;
            case 11 -> 38;
            case 12 -> 12;
            case 13 -> 22;
            case 14 -> 8;
            case 15 -> 43;
            case 16 -> 21;
            case 17 -> 44;
            case 18 -> 4;
            case 19 -> 51;
            case 20 -> 34;
            case 21 -> 55;
            case 22 -> 3;
            case 23 -> 33;
            case 24 -> 46;
            case 25 -> 52;
            case 26 -> 31;
            case 27 -> 35;
            case 28 -> 0;
            case 29 -> 41;
            case 30 -> 47;
            case 31 -> 11;
            case 32 -> 26;
            case 33 -> 20;
            case 34 -> 40;
            case 35 -> 45;
            case 36 -> 7;
            case 37 -> 5;
            case 38 -> 19;
            case 39 -> 60;
            case 40 -> 57;
            case 41 -> 59;
            case 42 -> 58;
            case 43 -> 27;
            case 44 -> 48;
            case 45 -> 62;
            case 46 -> 28;
            case 47 -> 1;
            case 48 -> 6;
            case 49 -> 49;
            case 50 -> 56;
            case 51 -> 2;
            case 52 -> 16;
            case 53 -> 13;
            case 54 -> 61;
            case 55 -> 17;
            case 56 -> 24;
            case 57 -> 25;
            case 58 -> 29;
            case 59 -> 50;
            case 60 -> 53;
            case 61 -> 30;
            case 62 -> 36;
            default -> 10;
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
        EntityUtil6.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1041() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "^\\7,[\u0016^\\ pW\u0019D\u0017 nW\fCft6\u0000";
        objectArray[1] = "ut9\u0015bXut.InWo?.WnBhN|\b?\u0005";
        objectArray[2] = "&bc{wS&bt'{\\<)t9{I;X&b#\u0003";
        objectArray[3] = "-q\u0001p#E-q\u0016,/J7:\u00162/_0KDh{\u001b";
        objectArray[4] = Double.TYPE;
        EntityUtil6.listOfString_2[4] = "java/lang/Double";
        objectArray[5] = "<\u000eI\u0014PC<\u000e^H\\L&E^V\\Y!4\u000f\b\t\u001c";
        objectArray[6] = "\u001eP%\u001f\u0018#\u001eP2C\u0014,\u0004\u001b2]\u00149\u0003jc\u0003Ar";
        objectArray[7] = "lgoB\u001bWp}m\u001e\u0001C`~&\u000f\u0005Kf{|B\u0000Osy&\u01fc";
        objectArray[8] = "<a8M\fTIA3B\u001d\u001b4Y E\u0014R\\";
        objectArray[9] = "(8qB(E(8f\u001e$J2sf\u0000$_5\u00027_}";
        objectArray[10] = "_a\u0016\fZrC{\u0014P@fSx_ADnU}\u0005\fAj@\u007f_\u0507";
        objectArray[11] = "l\n-\u000ba\u0005l\n:Wm\nvA:Im\u001fq0h\u0010=";
        objectArray[12] = "\u0010T!7Fb\u0010T6kJm\n\u001f6uJx\rnd,\u001d;";
        objectArray[13] = "7\u0004i\u0000\"X7\u0004~\\.W-O~B.B*>/\u001a|";
        objectArray[14] = "e\u0016s# He\u0016d\u007f,G\u007f]da,Rx,4<}";
        objectArray[15] = Float.TYPE;
        EntityUtil6.listOfString_2[15] = "java/lang/Float";
        objectArray[16] = "0\u0014\u0014I\\#,\u000e\u0016\u0015F7<\r]\u0004B?:\b\u0007IO&6H4\u000bA4>\n\u0000";
        objectArray[17] = "Q\u001a.\tZ\nQ\u001a9UV\u0005KQ9KV\u0010L k\u0010\u000eQ";
        objectArray[18] = "vBMcENvBZ?IAl\tZ!ITkx\b\u007f\u0011\u0010";
        objectArray[19] = Boolean.TYPE;
        EntityUtil6.listOfString_2[19] = "java/lang/Boolean";
        objectArray[20] = "isHq^8uiJ-D,ej\u0001<@$co[qM=o/J)I#rr\u0001/@,\u007fd]qi;co[\u000f@,\u007fd]\n\\)guJ";
        objectArray[21] = Void.TYPE;
        EntityUtil6.listOfString_2[21] = "java/lang/Void";
        objectArray[22] = "\fd(\u001f+)\u0010~*C1=\u0000}aR6.\u00068<T-(\nx(\u001f\n9\u0017b&_>";
        objectArray[23] = "`r[p\u0006Hk}J?gF`vNe";
        objectArray[24] = "3k\u0018oR\u0000-c\u0002 5\u0001<x\u000fz\u0013\u0007";
        objectArray[25] = "\u0015\nC\u001a0\u001a\t\u0010AF*\u000e\u0019\u0013\nW.\u0006\u001f\u0016P\u001a+\u0002\n\u0014\n\u0145";
        objectArray[26] = Integer.TYPE;
        EntityUtil6.listOfString_2[26] = "java/lang/Integer";
        objectArray[27] = "\u007fm&sMitb7<*qp~1p\u000f`";
        objectArray[28] = "iM\bVjGiM\u001f\nfHs\u0006\u001f\u0014f]twJK?";
        objectArray[29] = "\u001eGf\\~/\u0002]d\u0000d;\u0012^/\u0011c(\u0014\u001br\u0017x.\u0018[f\\I4\u0004XR\u0017x.\u0018[f";
        objectArray[30] = "|]\u007f\u0017m?`G}Kw+pD6Zs#vAl\u0017~:z\u0001mMv&`\u0001JVk+gFwWJ>zCk";
        objectArray[31] = "yh";
        objectArray[32] = "\u0014 ee*\u0017\b:g90\u0003\u00189,(4\u000b\u001e<ve9\u0012\u0012|g==\f\u000f!,;4\u0003\u00027pe\u001d\u0014\u001e<v\u00067\u0014\u001e";
        objectArray[33] = "6\u0004cs\u0011\u001c6\u0004t/\u001d\u0013,Ot1\u001d\u0006+>%nOM";
        objectArray[34] = "`\u001bnC@w`\u001by\u001fLxzPy\u0001Lm}!(U\u001c&";
        objectArray[35] = "fk\u00193\b\u0018fk\u000eo\u0004\u0017| \u000eq\u0004\u0002{Q_.RE";
        objectArray[36] = "Yvsgm}Elq;wiUo:*saSj`g~x_*q?zfBw:9siOafgZ~Sj`\u0004p~S Y&jfB";
        objectArray[37] = "]m\fZ\u0002WAw\u000e\u0006\u0018CQtE\u0017\u001fPW1\u0018\u0011\u0004V[q\fZ2M]s\u000e\u0015\u001eqWk\u001f\u001d\u001eE";
        objectArray[38] = "<\u0004i;\n=7\u000bxtf>9\tz;J";
        objectArray[39] = "$\n\u000eH>k8\u0010\f\u0014$\u007f(\u0013G\u0005 w.\u0016\u001dH%s;\u0014G\u0003:{%\f\u001aH+\u007f&\u001dG\u03da";
        objectArray[40] = "\u001c\u001d\u0007\u0012'T\u001c\u001d\u0010N+[\u0006V\u0010P+N\u0001'A\nr\r";
        objectArray[41] = "Wi%}\u001d3Wi2!\u0011<M\"2?\u0011)JScfI";
        objectArray[42] = "U<|L\u0013%U<k\u0010\u001f*Owk\u000e\u001f?H\u0006:TK";
        objectArray[43] = "\u0005t3\r\f\u007f\u0019n1Q\u0016k\tmz@\u0011x\u000f(7L\u0013g\u000bh0\r\u001br\tc$W\u0017e\u0004uzg\u0017y\u001ag @\u0016O\u0012e1S\nc\u0005h";
        objectArray[44] = "&\u0012\u0006<G}-\u001d\u0017s:e>\u001a\u001e:";
        objectArray[45] = "9\u0012vaL6%\bt=V\"5\u000b?,R*3\u000eea_3?Nw*_7#\u0012taS,2\u0015}*\u0010\u000e9\u0004d#[\u00007\u0014t(Q1/";
        objectArray[46] = "'d 1<\u001a;~\"m&\u000e+}i|\"\u0006-x31/\u001f!8!z/\u001b=d\"1#\u0000,c+z`\"'r2s+";
        objectArray[47] = "\u0016rwnb\u0016?Kkt`J%_{w+[\"L}2v]9Jqrb\u0016\u001e[lhlV*\u0005";
        objectArray[48] = "c5lRX\u0015\u007f/n\u000eB\u0001o,%\u001fE\u0012iih\u0013G\rm)oRK\u0012k2f\u0019D\u0014\"\u0014\u007f\u000eC\u000ek\u0004j\f^\u0015~\"";
        objectArray[49] = "I1\u0002:t\u0000\u0012=\u0000\u000b!\u000f\tl\u0018g\u0013\\M1@\u000b/\u0004\u0011t\re{\u0007\u001f6\u007fg>S\u0016cNl6\u0000J\f";
        objectArray[50] = "G\bXR\u001e\u0007\u001c\u0004ZcK\b\u0007UB\u000fy\\K\n\u0014S.T\u001b_J\u0011\u0015\u0001\u001d\tJc";
        objectArray[51] = "K+N\u001bu\u0002\u0002+AL\u000b\u0003\u0011%UI\\THp\u000b\u0014\u000bQ\n.\nOl\u0004L&X";
        objectArray[52] = "\u001b\u001b\u0013\u000f1;TF\u001e\u0001A<F\u0007\u0015\u0005-\u000e\u0016KOSAgLC\u0018\u000e=dA\tIb";
        objectArray[53] = "M0K`\u000ea\u00193E\"|jK*O\u007f\u0010X\u0019m\u0016(M\u000f\u00176Ew\u000e4B0\u0013w|";
        objectArray[54] = "BjTC\u0006\\\u001c~VI6MAzoXR_A\u0006_CDA\u0011wMTXZ,";
        objectArray[55] = "}j\u0012cK\u0006$hD2{\u0007vx\u001c8\u00175'5BdKb|gL/C\u0018}j\u0001&{\u0004uj@o\u001f]w<\u0011_";
        objectArray[56] = "KN%\u000bbR\u0010B':7]\u000b\u0013?V\u0005\nKCb\nR\\\rB;UcW\u0005\u0011g:";
        objectArray[57] = "X<,\u000f5b\u0011<#XKc\u000227]\u001c4[do\nK1\u00199h[,d_1:";
        objectArray[58] = "\u0010I\u0012qq[\u0003\u001f\u0017p\u0001K\u0018\u0018M\u007fV\u001cGE\u0016\u0013cW@\rRld\u001c@\u001a";
        objectArray[59] = ";[F9_5i_[?e\u02c1\u0004SF0\u0001%~RQ;\t";
        objectArray[60] = "l\u0003\u0010o\u0016,m^\u001fa|/r\u0003\u0015a\u0015#K\r\u0015q\u0011Ey\u001e@o\u0013tr\u0016\u00133|";
        objectArray[61] = "\u0005yuuF^P\u007f#u4\u000bUt{vc\\\u000f$&\u001a\u000f[]#%j\fT\u000fr";
        objectArray[62] = "\u0001\u0005\r+|CNP\\&\u0003_q\u0011W6i\u0014@W\u0014 as\u000fU\u001f.dBI\u0016\t&\u0003";
        objectArray[63] = "\u0006xy lB]t{\u00119MF%c}\u000b\u001f\u0001|4 \\\u0011Z/kcgD\\yk\u0011";
        objectArray[64] = "\u0011M|F|aD\u000bt\u0014\u0016c@Kz\u001azQ\u001d\f*L\u0016lSE'AmjO\fp}";
        objectArray[65] = "D#?]uR\u001cz>\u001f\u0012XL?\u0011\u0004nBF%TRrIN1o\u0007t\u001fNC9\u001fp\u0019\u0010z=S)G!";
        objectArray[66] = "\nYHi%aO\u0001K<L?]C\u0010? \r\u000e\u0007MgL1V[\b*\"eUUJX  \u0001\\\u001fi+(R\u0000p";
        objectArray[67] = "\u001cHPi aGDRXun\\\u0015J4G=\u0019L\u001dX)j\u0019\u0011\u001dg`zG\f-aioDH\u0017(/l\u001bu";
        objectArray[68] = "\u0004:QmL0AbR8%nS \t;I\\\u0004gRe\u001a\u000b\u0005b\u0000f\u001f{\u0006mR7%";
        objectArray[69] = "[U~\u0019l\u000e\tQc\u001fV\u0426dFt\\;\u001e\t\u0001:Y8";
        objectArray[70] = "T\u0018:6!\u0018\u0001\u001el6SF\b\u00040>?t\\@jhS\u0012\u0005\u0012?+hG\u0003D?Y";
        objectArray[71] = "\u0010Ra3\u001a~BV|5 \u0145/AkvMnB\u0006%sN";
        objectArray[72] = "\u001b0B$X\u0017CiCf?\t\u0013,l}C\u0007\u00196)+_\f\u0011\"\u0012~YZ\u0011P";
        objectArray[73] = "QKp0E \u0011I{(>\u03c1+Qdv\u0007q\u0014Ig)E\u001e";
        objectArray[74] = "nrkn\u0015Ho/d`\u007f_~qw`8O\u0017yp<\u001cN&rxo@!nrkn\u0015Ho/d`\u007f";
        objectArray[75] = "[M1^DWE\u00178\u001c8YN[\u001cBDW_VQO^R[U?\u001b]\\\u0019'";
        objectArray[76] = "458\u0007VU0;+\r,^>w6P@lj1l\r\u0017;?qgTC\n4y4\b,";
        objectArray[77] = "BsMW(\u0011\u001e,\u0010\u001aR\u0014XzL\u0001;\u0017\"wJ\u001d9\bN,\u0016\u001a<s";
        objectArray[78] = "\u0004=#jN%V9>lt\u01f6;.)/\u00195Vig*\u001a";
        objectArray[79] = "j#\\}zs8'A{@\u04eaUrA}qgn7\u0019~$\u000ee(A(0l*uL&@b/yD*qi'*\u0018E";
        objectArray[80] = "jpz]o'8tg[U\u0124Uw{T65d|s\u0007j";
        objectArray[81] = "Gv:\u001d\n9\u0002.9Hcg\u0010lbK\u000fUG+9\u0016Z\u0002F.k\u0016YrE!9Gc";
        objectArray[82] = "$g\u00077-dqaQ7_:x{\r?3\b,?Ti_num\u0002*d;s;\u0002Xn?\u007fh\u001fc;9)hm";
        objectArray[83] = "bO.pJ\u000b-\u0012#~:\f?S(zV>o\u0010u$:\u0000)L/pE\u0007m\u00115\u001d";
        objectArray[84] = "\f\u0004[2\u0011<Y\u0002\r2ci\\\tU14>\u0006Y\n]RgW\u000bCf\u0007a\u0001\u000b";
        objectArray[85] = "o]\u0016\u0014Yv=Y\u000b\u0012czPN\u001cQ\u000ef=\tRT\r";
        objectArray[86] = "1oU5|\u0018\"9P4\f\b9>\n;[_giRW0[%b^5kW'";
        objectArray[87] = "\u0019d|[\u0003uMgr\u0019q~\u001f~xD\u001dLK2'\u0012@\u001bCbrL\u0003 \u0016d$Lqv\u000e`\"\u0012HrB9|#";
        objectArray[88] = "P=\u000fO`[H>P\r\u000f\u0001G3S\u0011c3\u0010q\tN3d\u00165UMe\u0003Cs]\u001f\u000f";
        objectArray[89] = "*(\"mD\u000beu/c4\fw4$gX> s\u007f9\u000bi!v-:\u000e\u0019\"y\u007fk4";
        objectArray[90] = "\u0019\u001d\u001c\u0001\u0005>P\rB\u001c5oA\u0019A\tb?\u0019J\u0014e\fh\u0019\u0010\u0015ZExG\r";
        objectArray[91] = " Ew<6\u0000v\u00004$\u000eW\"H1A`C=[p0rT!@M";
        objectArray[92] = "~}qxu`xzusOahd(s#S< w+Oxc~wz4j}}+\u0014";
        objectArray[93] = "\u0000\u0007\ri.q\u0013\u0006Y/Q;}D\rc;pL\u0002Nu3\u0017\u0003\u0000E{6&ECSsQ";
        objectArray[94] = ")\u001a\r\u0018\u0015I:\r\u0015LlR4\u0005\nL\u0010T2h\u001fXVNpYI\u001d\u0015VH";
        objectArray[95] = "d\u0000I\b\u0005\u0015!XJ]lK3\u001a\u0011^\u0000ycYL\u0000lG%\u0005\u0016T\u0013@aX\f9";
        objectArray[96] = "\u0013-\u0003M\"(Or^\u0000X\r=\u0006c\u001d=*C2\u0001Abw\u000e";
        objectArray[97] = "_Pf\u0019\u0015V\\EtW{\u001cLMxR\u0007\u000b[ytU\u0007\u0007GMb)\u000bYB\u0012cN\t\n\\A\u0019D\u0007\u0004\u001b\u0013 @K]E\"";
        objectArray[98] = "_\u0001\fH>7\u0010\\\u0001FN0\u0002\u001d\nB\"\u0002UZQ\u001fwUT_\u0003\u001ft%WPQNN";
        objectArray[99] = "e\u0019\u0015Omg>\u0015\u0017~8h%D\u000f\u0012\n<i\u001bYO]49N\u0007\ffa?\u0018\u0007~0y;\u001eYG45b@h";
        objectArray[100] = "\u0016ox>Nj@*;&v;\u0010i\u0004.\u0006'y~8r\u00154Hu0!I[";
        objectArray[101] = " O~aw\"i\t}>J}tJrb&O&\u0007*4JrgD/91t{\rx\u0005";
        objectArray[102] = "Sd\u0011\u000e\fIT/\u0011\u0019wS\\jH\u0011\u001ba\b&\u0011OM6PdUK\u000eLCsM\u001fw";
        objectArray[103] = "cX\u001eW\u0010A*X\u0011\u0000n@9V\u0005\u00059\u0017`\u0002]Vn\u0012\"]Z\u0003\tGdU\b";
        objectArray[104] = "0\t CW\u0011|\u00177L3\u02d4\fK?\u000b\n\u00036\u00195OMl";
        objectArray[105] = ";1Mqy\u001f8<\u0007 \u0015\rd;\u0011pBZ>lO\u001c.]llOl-R>=";
        objectArray[106] = "\n^,\u0016~]XZ1\u0010D`5M&S)MX\nhV*";
        objectArray[107] = " %D\b\u0006'r!Y\u000e<3\u001fqZPX3d6\\K\u0006Z +_TU!g-D\n<";
        objectArray[108] = "H}$+FFK*c<&FHkL?Y=Ll~1KBK(#+&PYu'g\u001fT\u0015,yV";
        objectArray[109] = "\u001fML\n\u0011[\u0018\u0006L\u001djA\u0010C\u0015\u0015\u0006sM\u0002MJjB\u0013QIB\u000e\u001b\u0011\u0007\u0018r\r\u001a\u0013\u000f\u000f\u001c\t\u0014\u0000\u0005u";
        objectArray[110] = "GR\u0019#I2\u0012TO#;l\u001bN\u0013+W^O\nIr;8\u0016X\u001c>\u0000m\u0010\u000e\u001cL\u00007\u001f\bI<\u00038MYs";
        objectArray[111] = "y\u000e6\u0017>PzYq\u0000^Py\u0018W\u000b\"@tdf\u0011=Ly\u001baU`V\u0014\ts\bd\u001a-\r?Q:+";
        objectArray[112] = "V\u000f6zQ\u000b\u0019R;t!\f\u000b\u00130pM>XRi/!\u0005\u001c^3x\u0010\u000e\u0014\ro\u0017";
        objectArray[113] = "I+L(\u001f,\u001b/Q.%\u03f5v\u007f\\k\u001dk\u000b-Xv\u001b";
        objectArray[114] = "\rH\u001ebp3VD\u001cS%<M\u0015\u0004?\u0017l\u0001ORS~6\t\u0018\u000f/};CIc";
        objectArray[115] = "!\u00146+sKdL5~\u001a\u0015v\u000en}v'!I5#*p Lg  \u0000#C5q\u001a";
        objectArray[116] = "\u0018$C\"!\u0006\r?\u0011&X?!\u00146TX\u001e\f\u007fHa>\u000b\u0017-L";
        objectArray[117] = "fQ)>+z=]+\u000f~u&\f3cL%eWe\u000fp~>\u0014&a$}0VTf`{=\u0001+a$&'l";
        objectArray[118] = "$f\u0012\\U\u001d'|I[1\u0010*euYM\u0016;xHXJ\u007fvyEQCD#\u007f\u0013Q1\u001b \"VW\r\u0019,h\u0011>";
        objectArray[119] = "\"\u000frP\\+gWq\u00055uu\u0015*\u0006YG%VpY5!x\u0003%\u0013\u000et~U%a";
        objectArray[120] = "0A\u00130-P\u007f\u001c\u001e>]Wm]\u0015:1e;\u001aHbd21A\u001f2/\tdGI2]";
        objectArray[121] = ")\u0000{d$\u0003y\u0000h;D\u0006(cxd\u007f\u00013\u001dk2z\u0000";
        objectArray[122] = "Y\u0001.s;R\f\u0007xsI\f\u0005\u001d${%>QY\u007f'IRV\b~&9QYZ/\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[123] = "\u0016U\nb0vVW\u0001zK\u00a0lI\n~t&\u0017[\u0014}(H\u0001I\u000e\"zq\u0005\u0005W|K";
    }

    private static Class calcClass_931(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityUtil6.calcInt_1299(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityUtil6.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2793(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2794(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2795(long l, long l2) {
        int n = EntityUtil6.calcInt_1299(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtil6.calcClass_931(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtil6.calcClass_931(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtil6.calcField_2793(clazz3, string2, clazz2)) != null) {
                    EntityUtil6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtil6.calcField_2794(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtil6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtil6.calcClass_931(1624924838997205L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2793(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2794(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2795(long l, long l2) {
        int n = EntityUtil6.calcInt_1299(l, l2);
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
                clazz3 = EntityUtil6.calcClass_931(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtil6.calcClass_931(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtil6.calcMethod_2793(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtil6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtil6.calcClass_931(1624924838997205L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtil6.calcMethod_2794(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtil6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtil6.calcClass_931(1624924838997205L, 0L);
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

    private static MethodHandle calcMethodHandle_931(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00e8' || c == 'X' || c == 'C') {
                field = EntityUtil6.calcField_2795(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityUtil6.calcMethod_2795(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1303(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityUtil6.calcMethodHandle_931(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1489(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil6.class, "calcObject_1302", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil6.class, "calcObject_1303", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

