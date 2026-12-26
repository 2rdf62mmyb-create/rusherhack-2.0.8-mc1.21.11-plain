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
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonObjectUtil2;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntityUtil3
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final Map<Entity, Vec3> map;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_1;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x75E444028CCAL;
        String[] stringArray = FastBreak.getStringArray_12();
        EntityUtil3 entityUtil3 = entityUtil33;
        if (!((Boolean)entityUtil3.booleanSetting.getValue()).booleanValue()) {
            return;
        }
        object = WorldUtils.getEntities().iterator();
        block0: while (true) {
            Object object2 = object;
            while (object2.hasNext()) {
                EntityUtil3 entityUtil32;
                Map<Entity, Vec3> map;
                block12: {
                    boolean bl;
                    block11: {
                        EntityUtil3 entityUtil33 = (Entity)object.next();
                        bl = entityUtil33 instanceof LivingEntity;
                        if (stringArray != null) {
                            if (!bl) continue block0;
                            bl = entityUtil33 instanceof Player;
                        }
                        if (stringArray == null) break block11;
                        if (bl) {
                            object2 = object;
                            continue;
                        }
                        map = entityUtil3.map;
                        entityUtil32 = entityUtil33;
                        if (stringArray == null) break block12;
                        bl = map.containsKey(entityUtil32);
                    }
                    if (bl) {
                        Vec3 VanillaChestLoot = entityUtil3.map.get(entityUtil33);
                        EntityUtil3 entityUtil34 = entityUtil33;
                        if (stringArray != null) {
                            Vec3 PlayerWallHeadBlock = VanillaChestLoot;
                            EntityUtil3 entityUtil35 = entityUtil34;
                            EntityUtil3 entityUtil36 = entityUtil3;
                            if (Math.sqrt(((Entity)entityUtil35).method_5707(PlayerWallHeadBlock)) > 255.0) {
                                long cfr_ignored_0 = 0x6ACC36F3FADD8E55L ^ l;
                                Object[] objectArray = new Object[4];
                                EntityUtil3 entityUtil37 = entityUtil33;
                                objectArray[2 & 5] = ((Entity)entityUtil37).method_5477().getString();
                                EntityUtil3 entityUtil38 = entityUtil33;
                                objectArray[4 ^ 5] = ((Entity)entityUtil38).method_23317();
                                EntityUtil3 entityUtil39 = entityUtil33;
                                objectArray[2] = ((Entity)entityUtil39).method_23318();
                                EntityUtil3 entityUtil310 = entityUtil33;
                                objectArray[3] = ((Entity)entityUtil310).method_23321();
                                entityUtil36.sendNotification(NotificationType.INFO, String.format("%s has teleported to X: %s, Y: %s, Z: %s", objectArray));
                                entityUtil3.map.remove(entityUtil33);
                                continue block0;
                            }
                            EntityUtil3 entityUtil311 = entityUtil33;
                            entityUtil34 = entityUtil36.map.replace((Entity)entityUtil311, ((Entity)entityUtil311).method_73189());
                        }
                        if (stringArray != null) continue block0;
                    }
                    map = entityUtil3.map;
                    entityUtil32 = entityUtil33;
                }
                EntityUtil3 entityUtil312 = entityUtil32;
                map.put((Entity)entityUtil32, ((Entity)entityUtil312).method_73189());
                if (stringArray == null) break block0;
                continue block0;
            }
            break;
        }
    }

    public EntityUtil3() {
        long l = longValue ^ 0x162C4F809B1FL;
        long cfr_ignored_0 = 0x2114EF0A1CBDF984L ^ l;
        long cfr_ignored_1 = 0x41E4A2B9D140B1EDL ^ l;
        super("CoordLogger", "Prints coords of sounds that play", ModuleCategory.WORLD);
        EntityUtil3 entityUtil3 = this;
        long cfr_ignored_2 = 0x76B268F196CAA484L ^ l;
        this.booleanSetting = new BooleanSetting("Teleportation", (4 ^ 5) != 0);
        EntityUtil3 entityUtil32 = this;
        long cfr_ignored_3 = 0x25AB3702D89460C4L ^ l;
        entityUtil3.booleanSetting_2 = new BooleanSetting("EntityTeleportation", (2 ^ 3) != 0);
        EntityUtil3 entityUtil33 = this;
        long cfr_ignored_4 = 0x5E045594CEB7EC09L ^ l;
        this.booleanSetting_4 = new BooleanSetting("EndPortals", 3 >> 1);
        EntityUtil3 entityUtil34 = this;
        long cfr_ignored_5 = 0x35125425D8AFF95FL ^ l;
        this.booleanSetting_3 = new BooleanSetting("EnderDragon", 3 >> 1);
        EntityUtil3 entityUtil35 = this;
        long cfr_ignored_6 = 0x7D9D49BC6F2F27AL ^ l;
        this.booleanSetting_5 = new BooleanSetting("Withers", 3 >> 1);
        EntityUtil3 entityUtil36 = this;
        long cfr_ignored_7 = 0x3035F60D755C3EC6L ^ l;
        this.booleanSetting_1 = new BooleanSetting("OtherSounds", 5 >> 2);
        EntityUtil3 entityUtil37 = this;
        this.map = new HashMap<Entity, Vec3>();
        Setting[] settingArray = new Setting[(int)longValue_1];
        settingArray[3 & 4] = this.booleanSetting;
        settingArray[4 ^ 5] = this.booleanSetting_2;
        settingArray[2] = this.booleanSetting_4;
        settingArray[3] = this.booleanSetting_3;
        settingArray[4] = this.booleanSetting_5;
        settingArray[5] = this.booleanSetting_1;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block30: {
            EntityReference class_105832;
            Object object;
            Object object2;
            EntityUtil3 entityUtil3;
            long l;
            block34: {
                String[] stringArray;
                block33: {
                    block32: {
                        Entity class_12972;
                        block31: {
                            boolean bl;
                            block16: {
                                block17: {
                                    Object object3;
                                    block21: {
                                        block29: {
                                            int n;
                                            block28: {
                                                block27: {
                                                    float f;
                                                    block26: {
                                                        Object object4;
                                                        block25: {
                                                            SoundEvent class_34142;
                                                            block22: {
                                                                block24: {
                                                                    block23: {
                                                                        block18: {
                                                                            block20: {
                                                                                block19: {
                                                                                    l = longValue ^ 0x17499B2C94C1L;
                                                                                    stringArray = FastBreak.getStringArray_12();
                                                                                    entityUtil3 = object;
                                                                                    object2 = eventPacket$Receive.getPacket();
                                                                                    bl = object2 instanceof ClientboundSoundPacket;
                                                                                    if (stringArray == null) break block16;
                                                                                    if (!bl) break block17;
                                                                                    object = (ClientboundSoundPacket)object2;
                                                                                    object2 = null;
                                                                                    object4 = object.method_11894().value();
                                                                                    class_34142 = SoundEvents.END_PORTAL_SPAWN;
                                                                                    if (stringArray == null) break block18;
                                                                                    if (object4 != class_34142) break block19;
                                                                                    object4 = (Boolean)entityUtil3.booleanSetting_4.getValue();
                                                                                    if (stringArray == null) break block20;
                                                                                    if (!((Boolean)object4).booleanValue()) break block19;
                                                                                    long cfr_ignored_1 = 0x25D50AA10A16F2CFL ^ l;
                                                                                    Object[] objectArray = new Object[3];
                                                                                    objectArray[3 ^ 3] = object.method_11890();
                                                                                    objectArray[3 & 5] = object.method_11889();
                                                                                    objectArray[2] = object.method_11893();
                                                                                    object3 = object2 = String.format("End portal was activated at X: %s, Y: %s, Z: %s", objectArray);
                                                                                    break block21;
                                                                                }
                                                                                object4 = object.method_11894().value();
                                                                            }
                                                                            class_34142 = SoundEvents.ENDER_DRAGON_DEATH;
                                                                        }
                                                                        if (stringArray == null) break block22;
                                                                        if (object4 != class_34142) break block23;
                                                                        object4 = (Boolean)entityUtil3.booleanSetting_3.getValue();
                                                                        if (stringArray == null) break block24;
                                                                        if (!((Boolean)object4).booleanValue()) break block23;
                                                                        long cfr_ignored_2 = 0x26C2956FBFF96E72L ^ l;
                                                                        Object[] objectArray = new Object[3];
                                                                        objectArray[3 ^ 3] = object.method_11890();
                                                                        objectArray[4 ^ 5] = object.method_11889();
                                                                        objectArray[2] = object.method_11893();
                                                                        object3 = object2 = String.format("Ender dragon was killed at X: %s, Y: %s, Z: %s", objectArray);
                                                                        break block21;
                                                                    }
                                                                    object4 = object.method_11894().value();
                                                                }
                                                                if (stringArray == null) break block25;
                                                                class_34142 = SoundEvents.WITHER_SPAWN;
                                                            }
                                                            if (object4 != class_34142) break block26;
                                                            object4 = entityUtil3.booleanSetting_5.getValue();
                                                        }
                                                        n = ((Boolean)object4).booleanValue();
                                                        if (stringArray == null) break block27;
                                                        if (n == 0) break block26;
                                                        long cfr_ignored_3 = 0xF10A5C8264F233CL ^ l;
                                                        Object[] objectArray = new Object[3];
                                                        objectArray[3 & 4] = object.method_11890();
                                                        objectArray[5 >> 2] = object.method_11889();
                                                        objectArray[2] = object.method_11893();
                                                        object3 = object2 = String.format("Wither has been spawned at X: %s, Y: %s, Z: %s", objectArray);
                                                        break block21;
                                                    }
                                                    n = (f = Vec3Util.calcFloat(new Vec3(object.method_11890(), object.method_11889(), object.method_11893())) - 255.0f) == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                                }
                                                if (stringArray == null) break block28;
                                                if (n <= 0) break block29;
                                                n = ((Boolean)entityUtil3.booleanSetting_1.getValue()).booleanValue() ? 1 : 0;
                                            }
                                            if (n != 0) {
                                                long cfr_ignored_4 = 0x2CC657BB7C64DA90L ^ l;
                                                Object[] objectArray = new Object[3];
                                                objectArray[5 >> 3] = object.method_11890();
                                                objectArray[2 ^ 3] = object.method_11889();
                                                objectArray[2] = object.method_11893();
                                                object2 = String.format("Unknown sound at X: %s, Y: %s, Z: %s", objectArray);
                                            }
                                        }
                                        object3 = object2;
                                    }
                                    if (object3 != null) {
                                        entityUtil3.sendNotification(NotificationType.INFO, (String)object2);
                                        return;
                                    }
                                    break block30;
                                }
                                class_12972 = object2 = eventPacket$Receive.getPacket();
                                if (stringArray == null) break block31;
                                bl = class_12972 instanceof ClientboundTeleportEntityPacket;
                            }
                            if (!bl) break block30;
                            class_12972 = object2;
                        }
                        eventPacket$Receive = (ClientboundTeleportEntityPacket)class_12972;
                        if (!((Boolean)entityUtil3.booleanSetting_2.getValue()).booleanValue()) break block30;
                        Minecraft class_3102 = Globals.Minecraft;
                        ClientLevel NarrationElementOutput = class_3102.level;
                        int n = eventPacket$Receive.id();
                        object2 = NarrationElementOutput.method_8469(n);
                        if (object2 == null) break block32;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer class_7462 = MonsterRoomFeature.player;
                        Entity class_12973 = object2;
                        if (!(((Entity)class_7462).method_5739(class_12973) < 255.0f)) break block33;
                    }
                    return;
                }
                eventPacket$Receive = eventPacket$Receive.change().position();
                boolean bl = object2 instanceof Player;
                if (stringArray != null) {
                    Entity class_12974 = object2;
                    if (bl) {
                        Player class_16572 = (Player)class_12974;
                        String string = class_16572.method_5477().getString();
                        long cfr_ignored_5 = 0x4E8F5F2C99E922F4L ^ l;
                        Object[] objectArray = new Object[4];
                        objectArray[3 ^ 3] = string;
                        objectArray[5 >> 2] = ((Vec3)eventPacket$Receive).x;
                        objectArray[2] = ((Vec3)eventPacket$Receive).y;
                        objectArray[3] = ((Vec3)eventPacket$Receive).z;
                        entityUtil3.sendNotification(NotificationType.INFO, String.format("%s teleported in the direction of X: %s, Y: %s, Z: %s", objectArray));
                        return;
                    }
                    bl = class_12974 instanceof OwnableEntity;
                }
                if (!bl) break block30;
                object = (OwnableEntity)object2;
                class_105832 = object.method_66287();
                if (stringArray == null) break block34;
                if (class_105832 == null) break block30;
                class_105832 = object.method_66287();
            }
            String string = JsonObjectUtil2.calcString_1165(class_105832.method_66263().toString());
            Entity class_12975 = object2;
            object = class_12975.method_5477().getString();
            long cfr_ignored_6 = 0x214993A383DD81EDL ^ l;
            Object[] objectArray = new Object[5];
            objectArray[3 & 4] = string;
            objectArray[5 >> 2] = object;
            objectArray[2] = ((Vec3)eventPacket$Receive).x;
            objectArray[3] = ((Vec3)eventPacket$Receive).y;
            objectArray[4] = ((Vec3)eventPacket$Receive).z;
            entityUtil3.sendNotification(NotificationType.INFO, String.format("%s's %s teleported in the direction of X: %s, Y: %s, Z: %s", objectArray));
        }
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x70F520E44745L;
        EntityUtil3 entityUtil3 = object2;
        Object object2 = object;
        object = entityUtil3;
        ((EntityUtil3)object).map.clear();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil3.longValue = VectorUtil.calcUtil3_2(612182549201245586L, -2943822867714890816L, MethodHandles.lookup().lookupClass()).calcLong_10(17124141848115L);
                    EntityUtil3.listOfObject = new Object[112];
                    EntityUtil3.listOfString_2 = new String[112];
                    EntityUtil3.doVoid_800();
                    EntityUtil3.map_1 = new HashMap<K, V>(13);
                    var5 = EntityUtil3.longValue ^ 54373550431860L;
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
                    var14_3 = new String[15];
                    var12_4 = 0;
                    var11_5 = "\u0006\b\u008d\u00a6\u0002\u001d\u0006\u0093\u00c1\u00edr\u0012s@\u00a6\u00f8x\u00b54\u00e2\u0096\u008dz\u00cb\u00e6^S(\u001a,h\u00d0H\u0013.W\u0097\u00e7\u00bc6\u00f8\u0085hK\u000b7G\u0019,\u00f6$\u00da\u00ec\u001d\u00ab\u0098D\u0091\u0080\u00e7sM\u00a4\u00a3\u00a6R\u0015I\u00bb\u00a0\u0001\r\u0083\u0016c\u00b7\u00a2\u00ba`G\u00e6\u00af\u00e5\u00f6GB\u0002o\u00c651\u009b~\u00a3\u008b\u00f6\u001c\u00b2/\u00f2\u00d7\u0096+\u00be-\u0010F\u00f3:\u00a4:lf-K\u00a5\u00fb3\u00e9\u00ca\u000e#P~}\u00d0\u00adC\u00a7\u0017\u0006\u0096\u00d5\u00dfS^0GM\u00e7]\u0084nl\u0018QTz\u00d74\u00f1I\u00dd\u00056\u0007\u0094\u00b9\u00aeA\u00a8\u0011Q[\u00a3\u0080U\u00da\u00b7\u00e3\u008br\u00e0Ze\u0017\u009b2q\u00a7GkZD\u00fc\u00dck\u00bcO.2\u001f\\\u0090\u00fa\u00dc\u0012z\u008a\u00af*\u00da\u00a6H\u00c5\u0091\u0089&\u0007KR\u00a4U\u0090\u0016\u0013(p\u0097\u00c3O\u0098\u0086\u0016\u00d3\u00c55q3\u001ax\u00c0mA\u00f9\u00e8||hgi\u00bc&\u00b9;k\u0011\u00f9\u00a8n\u0083/\u000b\u00f4S>\u00c0u:\u00bez\u009b\u00a8D'\t\u00c1\u00ef\u00b1\u00d9\\1\u00b1\u0001\u0002\u009eh 0\u00a1\u001a\u00fc\u00d9:d\u001c=|\u0003\u00cc\u0019\u00f8^\u00a4Fkox\u00c3\u00e7\u00f7<\u00b1\u00ab(\u0091\u008e\u001d\u00c2\u00b7\u00f5\u00eb\u00d4\u00f9\u00af\u00dbr\u00cby\u00d6\u0092.\u00b6\u00b0,b\u0098\u00ba`q\u00a8\u00ea\n\u00f8\u00d9\u0016\u00d7|_M\u00ba\u00f5'\u00aa\u00a7O,@\u00c6\u00d7|\u00fa3\u00d3s\u00d5s\u00ae\u008b\u008b^tE\r\u00b5\u0018\u00a3\u00d3\u00a5\f\u00cez_fO\u00e4\f\u0096\u0084q\u0095\u0018\u00b4+\u008e\u00f5\u0087\u00da\u00e3\u0011\u00f9V=7\u009e\u00c5\u00da\u00be\u0017\u00a2)d\u00fe\u00d6\u00f9\u008aHD\u001f\u00fd\u00a5>\u00b8\u0011-\u00c4S\u008e\u00ba\u00ddS\u00cb\u00da\u00b4\u00e8n\u0005\u00b8Y\u00c1]\u00e3\u00da\u0097\u0013\u001b\u00da\u00d4L\u00a8\u00af\u0080\u00deGBUn\u00a3\u0019h\u0086\u00a3\u007f\u00ae\u00c7\u0096\u00a7%\u00d1\u0017\u0018\tJ\u00f2\u00ceg9\u0018\u00f7\u00cc\u00bd\u0000\u001b\u00f6Z\u008a\u00b5\u0019\u00b1 %z\u00c9C\u00fb\u00fc\u00ddr\u0089\u00d2\u00a0\u00a5q\u00b1\u00ba\u00d9{q\u0015\u00ea]\u00ea\u00eejW%\u00a3\u00df#\u00a3\u00adY \u00d5^)\u001f&\u00c7\u0083\u00cf\u007fZ\u0093\u000b=2\u0089:Y/V\u009f\u00ab\u000e\u00d3\u00a2\u00e8:1a\u00b26\u001aSH`\u00f4\u0089P\u00e4\u00b2\u00e2TTd\u00e4M\u00f1!\b\f?t\u00e7X\u0085\u00c5\u00f0PIsi\u00fc\u00a1\u00a9\u00ea\u00ba\u00fav\u008aMO\u0085\u001f\u00cd[\u00d9\"*\u00c8\u00ae\b\u00f2\u0086,\u00eb\u0087\u00ff\u00d8\u00dd\u0017\u00b7\u00c5t8\u00a9%K\u0093\u00fbHo\u00cf\u0093\u0004\u00a7\u0099`OP+\u00a9z\u00ed\u00c4\u008fn\u00b4I\u00f0\u00a8\u0006A\u0001\u00b3\u00dd\u00bex^\u00f3N\u00fa\u00a6\r\u00b9\u00a7NYJm\u0080\u00ca\u0082S\u00a2\u0084x\u0083\u00e1\u001f\u001f\u00f4\u00e2\u00b8Q\u009cos=-\u0088\u00b0\u00cbjh\u0097\u00e2=\u0001%\u00a7Z~\u0000^\u00eb\u001a\u00bf\u0088\u00a0FZ\u00ecs\u00aa\u001c\u0088\u009a\u00b5\u0004!\u00be\u00a6\u0097\u00e6\u00b0\u0088\u009c`\u00d1\u00d74E\u008bP$\u00a3dz\b\u00d7\u0084\u00ed\u00b9|V\u00f7\u00b2\u0000\u00c2!\u0090\u0015\u00f1\u0084\u00aa\u008d\u0087\u0015\u00b8\u00f0\u0084\u00f8\u00af\u001b\u0099\u00b3\u00d0\u00dfrq<\u0089\u00d2\u00c5\u0014\u0010%'H1i&[\u00f9\u008d\u00c2\u0092\u00e7@\u00cf\u0080\u00c9fg\u000e\u00c8\u00bd3\u00ee\u00042\u00e0-\f_b\u00ae\u00d6\u00b28}\u00962\u00db";
                    var13_6 = "\u0006\b\u008d\u00a6\u0002\u001d\u0006\u0093\u00c1\u00edr\u0012s@\u00a6\u00f8x\u00b54\u00e2\u0096\u008dz\u00cb\u00e6^S(\u001a,h\u00d0H\u0013.W\u0097\u00e7\u00bc6\u00f8\u0085hK\u000b7G\u0019,\u00f6$\u00da\u00ec\u001d\u00ab\u0098D\u0091\u0080\u00e7sM\u00a4\u00a3\u00a6R\u0015I\u00bb\u00a0\u0001\r\u0083\u0016c\u00b7\u00a2\u00ba`G\u00e6\u00af\u00e5\u00f6GB\u0002o\u00c651\u009b~\u00a3\u008b\u00f6\u001c\u00b2/\u00f2\u00d7\u0096+\u00be-\u0010F\u00f3:\u00a4:lf-K\u00a5\u00fb3\u00e9\u00ca\u000e#P~}\u00d0\u00adC\u00a7\u0017\u0006\u0096\u00d5\u00dfS^0GM\u00e7]\u0084nl\u0018QTz\u00d74\u00f1I\u00dd\u00056\u0007\u0094\u00b9\u00aeA\u00a8\u0011Q[\u00a3\u0080U\u00da\u00b7\u00e3\u008br\u00e0Ze\u0017\u009b2q\u00a7GkZD\u00fc\u00dck\u00bcO.2\u001f\\\u0090\u00fa\u00dc\u0012z\u008a\u00af*\u00da\u00a6H\u00c5\u0091\u0089&\u0007KR\u00a4U\u0090\u0016\u0013(p\u0097\u00c3O\u0098\u0086\u0016\u00d3\u00c55q3\u001ax\u00c0mA\u00f9\u00e8||hgi\u00bc&\u00b9;k\u0011\u00f9\u00a8n\u0083/\u000b\u00f4S>\u00c0u:\u00bez\u009b\u00a8D'\t\u00c1\u00ef\u00b1\u00d9\\1\u00b1\u0001\u0002\u009eh 0\u00a1\u001a\u00fc\u00d9:d\u001c=|\u0003\u00cc\u0019\u00f8^\u00a4Fkox\u00c3\u00e7\u00f7<\u00b1\u00ab(\u0091\u008e\u001d\u00c2\u00b7\u00f5\u00eb\u00d4\u00f9\u00af\u00dbr\u00cby\u00d6\u0092.\u00b6\u00b0,b\u0098\u00ba`q\u00a8\u00ea\n\u00f8\u00d9\u0016\u00d7|_M\u00ba\u00f5'\u00aa\u00a7O,@\u00c6\u00d7|\u00fa3\u00d3s\u00d5s\u00ae\u008b\u008b^tE\r\u00b5\u0018\u00a3\u00d3\u00a5\f\u00cez_fO\u00e4\f\u0096\u0084q\u0095\u0018\u00b4+\u008e\u00f5\u0087\u00da\u00e3\u0011\u00f9V=7\u009e\u00c5\u00da\u00be\u0017\u00a2)d\u00fe\u00d6\u00f9\u008aHD\u001f\u00fd\u00a5>\u00b8\u0011-\u00c4S\u008e\u00ba\u00ddS\u00cb\u00da\u00b4\u00e8n\u0005\u00b8Y\u00c1]\u00e3\u00da\u0097\u0013\u001b\u00da\u00d4L\u00a8\u00af\u0080\u00deGBUn\u00a3\u0019h\u0086\u00a3\u007f\u00ae\u00c7\u0096\u00a7%\u00d1\u0017\u0018\tJ\u00f2\u00ceg9\u0018\u00f7\u00cc\u00bd\u0000\u001b\u00f6Z\u008a\u00b5\u0019\u00b1 %z\u00c9C\u00fb\u00fc\u00ddr\u0089\u00d2\u00a0\u00a5q\u00b1\u00ba\u00d9{q\u0015\u00ea]\u00ea\u00eejW%\u00a3\u00df#\u00a3\u00adY \u00d5^)\u001f&\u00c7\u0083\u00cf\u007fZ\u0093\u000b=2\u0089:Y/V\u009f\u00ab\u000e\u00d3\u00a2\u00e8:1a\u00b26\u001aSH`\u00f4\u0089P\u00e4\u00b2\u00e2TTd\u00e4M\u00f1!\b\f?t\u00e7X\u0085\u00c5\u00f0PIsi\u00fc\u00a1\u00a9\u00ea\u00ba\u00fav\u008aMO\u0085\u001f\u00cd[\u00d9\"*\u00c8\u00ae\b\u00f2\u0086,\u00eb\u0087\u00ff\u00d8\u00dd\u0017\u00b7\u00c5t8\u00a9%K\u0093\u00fbHo\u00cf\u0093\u0004\u00a7\u0099`OP+\u00a9z\u00ed\u00c4\u008fn\u00b4I\u00f0\u00a8\u0006A\u0001\u00b3\u00dd\u00bex^\u00f3N\u00fa\u00a6\r\u00b9\u00a7NYJm\u0080\u00ca\u0082S\u00a2\u0084x\u0083\u00e1\u001f\u001f\u00f4\u00e2\u00b8Q\u009cos=-\u0088\u00b0\u00cbjh\u0097\u00e2=\u0001%\u00a7Z~\u0000^\u00eb\u001a\u00bf\u0088\u00a0FZ\u00ecs\u00aa\u001c\u0088\u009a\u00b5\u0004!\u00be\u00a6\u0097\u00e6\u00b0\u0088\u009c`\u00d1\u00d74E\u008bP$\u00a3dz\b\u00d7\u0084\u00ed\u00b9|V\u00f7\u00b2\u0000\u00c2!\u0090\u0015\u00f1\u0084\u00aa\u008d\u0087\u0015\u00b8\u00f0\u0084\u00f8\u00af\u001b\u0099\u00b3\u00d0\u00dfrq<\u0089\u00d2\u00c5\u0014\u0010%'H1i&[\u00f9\u008d\u00c2\u0092\u00e7@\u00cf\u0080\u00c9fg\u000e\u00c8\u00bd3\u00ee\u00042\u00e0-\f_b\u00ae\u00d6\u00b28}\u00962\u00db".length();
                    var10_7 = 32;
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
                        var14_3[var12_4++] = EntityUtil3.calcString_761(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "p&\u0006T\u00ccx\u00ca\u0086\u001eA\u00fa`>\u00f9\u0007\u00e6A6\u00e1\u008b\u000b\u0097e~\u00b1\u0082w{#\u0019\u00fa\u00b7\u00f9\nJ\u00d1\u0014P\u00d3\u0088 \u00a9!\u00de\u00e1\u008ch\u00a6\u0018\t\u00c3\u00cf\u00d5E\"pI\u001e\u00b1\u00bdjIs\u00a8\u0098\u00c1]\u00dbH\u00d1\u0088\u00b3N";
                        var13_6 = "p&\u0006T\u00ccx\u00ca\u0086\u001eA\u00fa`>\u00f9\u0007\u00e6A6\u00e1\u008b\u000b\u0097e~\u00b1\u0082w{#\u0019\u00fa\u00b7\u00f9\nJ\u00d1\u0014P\u00d3\u0088 \u00a9!\u00de\u00e1\u008ch\u00a6\u0018\t\u00c3\u00cf\u00d5E\"pI\u001e\u00b1\u00bdjIs\u00a8\u0098\u00c1]\u00dbH\u00d1\u0088\u00b3N".length();
                        var10_7 = 40;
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
                        var14_3[var12_4++] = EntityUtil3.calcString_761(var15_9).intern();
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
            EntityUtil3.listOfString = var14_3;
            EntityUtil3.listOfString_1 = new String[15];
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
        var2_12 = 2606146323404884410L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        EntityUtil3.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        EntityUtil3.listOfString[0] = "a\u00b2'L\u009f#\u00c8\u00fd\u0094\u00e5'\u00c3d\u00ce\u00a6\u00f3";
        EntityUtil3.listOfString_2[5] = "java/lang/Integer";
        EntityUtil3.listOfString_2[10] = "java/lang/Double";
        EntityUtil3.listOfString_2[22] = "java/lang/Float";
        EntityUtil3.listOfString_2[24] = "java/lang/Boolean";
        EntityUtil3.listOfString_2[35] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_378(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_761(byte[] byArray) {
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

    private static String calcString_762(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3737;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l2, objectArray);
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
            EntityUtil3.listOfString_1[n2] = EntityUtil3.calcString_761(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_978(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityUtil3.calcString_762(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1109(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_974(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 54;
            case 2 -> 38;
            case 3 -> 58;
            case 4 -> 57;
            case 5 -> 23;
            case 6 -> 30;
            case 7 -> 27;
            case 8 -> 37;
            case 9 -> 49;
            case 10 -> 55;
            case 11 -> 47;
            case 12 -> 4;
            case 13 -> 18;
            case 14 -> 0;
            case 15 -> 3;
            case 16 -> 32;
            case 17 -> 25;
            case 18 -> 24;
            case 19 -> 17;
            case 20 -> 21;
            case 21 -> 43;
            case 22 -> 52;
            case 23 -> 44;
            case 24 -> 8;
            case 25 -> 13;
            case 26 -> 62;
            case 27 -> 31;
            case 28 -> 36;
            case 29 -> 5;
            case 30 -> 16;
            case 31 -> 40;
            case 32 -> 61;
            case 33 -> 50;
            case 34 -> 33;
            case 35 -> 60;
            case 36 -> 41;
            case 37 -> 10;
            case 38 -> 6;
            case 39 -> 34;
            case 40 -> 19;
            case 41 -> 22;
            case 42 -> 46;
            case 43 -> 53;
            case 44 -> 1;
            case 45 -> 7;
            case 46 -> 48;
            case 47 -> 9;
            case 48 -> 29;
            case 49 -> 26;
            case 50 -> 14;
            case 51 -> 20;
            case 52 -> 2;
            case 53 -> 59;
            case 54 -> 51;
            case 55 -> 12;
            case 56 -> 45;
            case 57 -> 39;
            case 58 -> 35;
            case 59 -> 42;
            case 60 -> 28;
            case 61 -> 63;
            case 62 -> 15;
            default -> 56;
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
        EntityUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_800() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\b\t]*\t)\b\tJv\u0005&\u0012BJh\u00053\u00153\u001f<\\p";
        objectArray[1] = "\u001eA|Y1K\u0015Nm\u0016PE\u001eEiL";
        objectArray[2] = ":I\u001b+tr:I\fwx} \u0002\fixh's^7 ,";
        objectArray[3] = "'3\u001fkFj'3\b7Je=x\b)Jp:\tYp\u001d2";
        objectArray[4] = "iW#\u0001c}iW4]ors\u001c4Cogtme\u00189#";
        objectArray[5] = Integer.TYPE;
        EntityUtil3.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "H\u001b>;`\u007fH\u001b)glpRP)yleU!y!<!";
        objectArray[7] = "?<O\u0000ne?<X\\bj%wXBb\u007f\"\u0006\b\u001a28";
        objectArray[8] = "W7?N}:W7(\u0012q5M|(\fq J\rzP!k\u000b";
        objectArray[9] = "0\u001fc8s7;\u0010rw\u00194/\u001cy<";
        objectArray[10] = Double.TYPE;
        EntityUtil3.listOfString_2[10] = "java/lang/Double";
        objectArray[11] = "\u0015OvV!\u0016\u0015Oa\n-\u0019\u000f\u0004a\u0014-\f\bu1I|";
        objectArray[12] = " \u000b}\u0006-= \u000bjZ!2:@jD!'=1>\u001cv";
        objectArray[13] = "FR$\u0016\u000e\u0007ZH&J\u0014\u0013JKm[\u0013\u0000L\u000e0]\b\u0006@N$\u0016/\u0017]T*V\u001b";
        objectArray[14] = "X\\l\u0011ZnDFnM@zTE%\\DrR@\u007f\u0011AvGB%\u03f7";
        objectArray[15] = "+P'\u0002CV7J%^YB'InO^Q!\f3IEW-L'\u0002sL+N%M_p!V4E_D";
        objectArray[16] = "\u0004+\u001bI>\u0016\u0004+\f\u00152\u0019\u001e`\f\u000b2\f\u0019\u0011]PeH";
        objectArray[17] = "\fV,sc\u000f\u0010L./y\u001b\u0000Oe>}\u0013\u0006J?sp\n\n\n.+t\u0014\u0017We3t\u000e\u0014K96??\u0015A%)A\u001b\u0000O.)";
        objectArray[18] = "N\u001f@<L5N\u001fW`@:TTW~@/S%\u0006'\u0018j";
        objectArray[19] = "C5'rbAC50.nNY~00n[^\u000feo7";
        objectArray[20] = "r\u0004\u001aIYZn\u001e\u0018\u0015CN~\u001dS\u0004GFx\u0018\tIi";
        objectArray[21] = "Z\u0000~C\ttZ\u0000i\u001f\u0005{@Ki\u0001\u0005nG:8YW";
        objectArray[22] = Float.TYPE;
        EntityUtil3.listOfString_2[22] = "java/lang/Float";
        objectArray[23] = "4kZ+UR?dKd9Q1fI+\u0015";
        objectArray[24] = Boolean.TYPE;
        EntityUtil3.listOfString_2[24] = "java/lang/Boolean";
        objectArray[25] = " OJ/[( O]sW':\u0004]mW2=u\u000f7\u0003v";
        objectArray[26] = "\u0002\r/j/r\u001e\u0017-65f\u000e\u0014f'2u\bQ&+)n\u000b\u0016+%)n\u0002\u0011f\n2s\u0004\u0019!'<s\u0004\u0010&\u0010$w\b";
        objectArray[27] = "\u001e\u0016(\u001c0@\u001e\u0016?@<O\u0004]?^<Z\u0003,m\u0002h\u0011C";
        objectArray[28] = "\u0001C-b\u001b%\u001fK7-`\u0005\"f";
        objectArray[29] = "}3O{ORa)M'UFq*\u00066QNw/\\{\u0346";
        objectArray[30] = "Wgci\u00100\\hr&m(Oo{o";
        objectArray[31] = "(9\u000fVb\u00074#\r\nx\u0013$ F\u001b|\u001b\"%\u001cVy\u001f7'F\u01e8";
        objectArray[32] = "\u0000-\u0007D\u007fJu\r\fKn\u0005\b\u0015\u001fLgL`";
        objectArray[33] = "\b*T1i\u0012\b*Cme\u001d\u0012aCse\b\u0015\u0010\u0016/6N";
        objectArray[34] = "\u001aI`jWT\u0006Sb6M@\u0016P)'IH\u0010UsjDQ\u001c\u0015a!DU\u0000IbjHN\u0011Nk!\u000bl\u001a_r(@";
        objectArray[35] = Void.TYPE;
        EntityUtil3.listOfString_2[35] = "java/lang/Void";
        objectArray[36] = "\u001a\\eDT\u0011\u0006Fg\u0018N\u0005\u0016E,\tI\u0016\u0010\u0000a\u0005K\t\u0014@fDe\u000b\u0018Cc\u0004B1\u0001Gn\u0019";
        objectArray[37] = "\u000b=t\u0000\"Q\u0017'v\\8E\u0007$=M?V\u0001afZ9H\u0017aEK\"W\r }";
        objectArray[38] = "L*\u001c{kWL*\u000b'gXVa\u000b9gMQ\u0010Y`7";
        objectArray[39] = "@\u000fG\u0018Ec5/L\u0017T,T!G\u001cPv ";
        objectArray[40] = "D\u000e^\u0016\u0013wX\u0014\\J\tcH\u0017\u0017[\rkN\u0012M\u0016\u0000rBR~T\u000e`J\u0010J";
        objectArray[41] = "Mtec\u0012|Qng?\bhAm,.\f`Ghvc\u0001yK(d(\u0001}Wtgc\rfFsn(NDMbw!\u0005JCrg*\u000f{[";
        objectArray[42] = "k\u0003t\u0005OOB:h\u001fM\u0013X.x\u001c\u0006\u0002_=~Y[\u0004D;r\u0019OOc*o\u0003A\u000fWt";
        objectArray[43] = "W*Y.]\u001dI\"Ca>\tM";
        objectArray[44] = "0x~\u007fb\u0007,b|#x\u0013<a72|\u001b:dm\u007fq\u00026$l%y\u001e,$N>b\u001e;_m8|\u0001";
        objectArray[45] = "9zY2DD'rC}&X o";
        objectArray[46] = "+\u0014L+\u0018.5\u001cVd\u007f/$\u0007[>Y)";
        objectArray[47] = "\"Ww-t!)Xfb\u0017,<^";
        objectArray[48] = "-\u000e\u0010\u0015\u000bixL\r@exqR\f~^)-\bt\u0015_v-^\u0006P\u0000tx7";
        objectArray[49] = "d+s[gqw|iV\u000bu~|d]jxbYuE\u000be&}&[2u$p\u0018Tb&cgv\u00044{)\u001a";
        objectArray[50] = "\n%\\c\u000e|_gA6`mVy@\b[<\n,8b\u001blMy[8\u0018`L\u001c";
        objectArray[51] = "'L>\u0007,\u0011&[aFP_pGy\u001b\u0017O\u0019\u001ch\u001b\"SdSz\u001b9!'L>\u0007,\u0011&[aFP";
        objectArray[52] = "\u0012SK\u001b-A\u001aD\u0014\u0005M\u001bF_N\u0001!)\u0014\u0018\u0017V|~F@SV(O\u0010BH\u0016M";
        objectArray[53] = "#T\nj?u\"\u000eE?Z}\u007fCd;>o\u007f?Am=,}\u0006Qo0\u0012";
        objectArray[54] = "_0 lf?\rg$f[\u02496`d.74\u0006iz}c";
        objectArray[55] = "LM9=,?_\u001a#0@*\\\u00195,-PJC5l/iZA8R;oVB=k+m[|";
        objectArray[56] = "?LH\u0016yTm\u001bL\u001cD\u0147V\u001c\fT(_f\u0015\u0012\u0007|";
        objectArray[57] = "\t?\u0011\"lc\t;\u0014\"Vt\u000e8rq=x\u000e8*s(|\t%K#2j\u001aD";
        objectArray[58] = "g\u001bl@:8tLvMV<~GnUV0}\u0013`\u001eo+\"Fv/";
        objectArray[59] = "Y7\u001eE?F\u00157I\u001b\u0001I\b3\u0017\u0019V\u001eWnLum@T2\u0018\u0012<N\n/";
        objectArray[60] = ",5K\u000bJN~j\u000e\n3\u03e1Ah\u0015\u0018\u0003\u0013p>\u0017\u0003Cv/a\b\u0015BJ+y\u0012\u000b3";
        objectArray[61] = "\u0017>\f\u001db2\b7\u0018MXe\u001fa\u0011O1i&o\u0011_5\u000f\u0018oMX%aH9\u0010\u0012X";
        objectArray[62] = "\f\u001d-K7y\u0016A'\u0012V#\u000e\u0011'B*%\b|\"@=%\tGlM9:r";
        objectArray[63] = "}\u0015\u001df|>+\u0017\u0006&\u0019aq\u001b\u0004:N6+KYV&c}\u0004\u0012+iq}\u001f";
        objectArray[64] = "*SDd\u007fo9\u0004^i\u0013z:\u001aKbxmW\u0019\u0010l-on\t\u0012a\u0013{h\u0005\u0011d*kj\b/p,gi\r\u0016`.jW";
        objectArray[65] = "J<`R68\u0018kdX\u000b\u0106#l$\u0010g3\u0013e:C3";
        objectArray[66] = "`\u00137NS\u00138U.R4\u0002=@-LcU`\u0012x\u001a4Q=\u0016/@\r\t7M6";
        objectArray[67] = "[`\u0012\u007fo6SwMa\u000fl\u000fl\u0017ec^X+L;0\t]|\u001ap}t\u0012n\u001ak\u000f";
        objectArray[68] = "B\u0006.L\u0006v\u0018\u0005\"Mc~\u0018\u0018<gX,CMD]\u0000hO\u0018u\u000b\u0002s\u000f}";
        objectArray[69] = "\u0018J|\u0014k}J\u001dx\u001eV\u04cbq\u001a8V:vA\u0013&\u0005n";
        objectArray[70] = "AqO\u000f\u0015\u0015\u0019;O\u0006/\u001aJ=^\u000bC(\u0019\u007f\u0004\\\u0010\u007fF9[\u001e\u0015\u001eW(^V/";
        objectArray[71] = "\u0007h[\u0015\b\u0010Vf\u0005\bc\u0012\u0006s\u0006\u001e\u000f [3XHcKQj]\u0010\u0011\u000e\u000eh\byZ\u0007\u000er\u0006FR\u0010Qlf";
        objectArray[72] = "m\u001boY\u000bg;\u0019t\u0019n8a\u0015v\u00059o;E(iQ:m\n`\u0014\u001e(m\u0011";
        objectArray[73] = "d\u001dZ8^y<[C$9h9N@:n?d\u0012\u0014o9;9\u0018B6\u0000c3C[";
        objectArray[74] = "Rj\u0011\u0010 \u0011Mc\u0005@\u001aRT6\u0015B]B=2\u0001\u0017`QSbWJ*,Rj\u0011\u0010 \u0011Mc\u0005@\u001a";
        objectArray[75] = "\u0006r\u0012Jxn\u000fwBUIi\f,E}.n\u0000$HP n\u0000-O;(#\u001apJ\u0005xn\u00016)X8}\u001aqWU+n\u0002JN\\puPsU\u0003%ca";
        objectArray[76] = "k\u0006>f\u0013\u0015h\u000e8ac\u0001\u0013\u000b,d\u0018\u0016m\u0006?w\u0000-p\u00192pXS}\n!hc";
        objectArray[77] = "!\u0005aXc[gR3G\nKX\\zHq\\&Qi[ig;Nd\\1\u00196]wD\n";
        objectArray[78] = "-\t\u000ejbP\u007f^\n`_\u0391DYJ(3[tPT{g";
        objectArray[79] = "{t\u0014>\u000f%?+Npbg}j\f\u0001]pib\u0002|\u0012biyp>\u000eqvb\rq\u001cqm\u0010";
        objectArray[80] = " >\"\tDp()}\u0017$*t2'\u0013H\u0018$q\u007fK$\"z3w\u0011\u0015tx(7t\u001b#t<5\tT1t'G";
        objectArray[81] = "\u0010h\u0000;YsB?\u00041d{y(R/\u0019h\tnV~\u0007\u0012\u0000<Q<\u001ebF8\u0000\"d";
        objectArray[82] = "'\u001dL*\u001f\u0004*\u000e_2$\u0014#\u0016F8Xz'\u001dL*\u001f\u0004*\u000e_2$\u0000%\u0017^6B\u0014>\\XQG\u000b+\u0017\u0018/J\u00188\u000f#";
        objectArray[83] = "km`]6)fi2]\u000e>lw=Xb\f82m\u000e2[8g,R75n37?";
        objectArray[84] = "\u007f\u0005\u0010=%\u0001w\u0012O#E[+\t\u0015')i|NNz|>y\u0019\u001827C6\u000b\u0018)E";
        objectArray[85] = "zEcc%x~B uJ,-\u0006\u0000y0\"&\u0015[f;,;A%k(?#z";
        objectArray[86] = "I=_{\u000f\u0002\u001fiD\u0016]\u000b\u0015)y-\n]p*\u0011q\b\u0003I:\u0013|6";
        objectArray[87] = ".]\u0000Q\u0010u&J_Op/zQ\u0005K\u001c\u001d*\u0011Z\u0013pp(\u0015\u0003CKt/V\u0015,";
        objectArray[88] = "T7jgt/\fqs{\u0013>\tdpeDiT6+2\u0013m\t2ri*5\u0003ik";
        objectArray[89] = "Qk+E\u000bjB<1HgjA&@QXb\u00125yAZo,!\u007fMYj\u00151}@g";
        objectArray[90] = "D\rUh\rrS\u0019[j`tT\u0014yg\u001czE\tYz`eX\u0018T`[\u007f\u0004\u0012\r\u0001";
        objectArray[91] = "[3=xH(\u00173j&v'\n74$!pT`lHF5\u0019%!w\t\"\u0012 ";
        objectArray[92] = "XRiX~7UV;XF _H4]*\u0012\u000b\rd\nwE\rX9H48BJ9SF";
        objectArray[93] = "d4\u0002`\r#*9\u0006\u007fv~v/\u0015\u0007\r'|a\u0006>\u001d%q_";
        objectArray[94] = "&\u00069]7!+\u0002k]\u000f6!\u001cdXc\u0004uY4\u000e7Ss\fiM}.<\u001eiV\u000f";
        objectArray[95] = "b9\\^\u0002\u001c0nXT?\u020a\u000bi\u0018\u001cS\u0017;`\u0006O\u0007";
        objectArray[96] = "Tg,.1\t]b|1\u0000\u000f^0v$|\u0018I\u0004z#|\u0014U0l_|\u000fK/'3r\u000eT6\u00178gLTn.#8\u0019B_";
        objectArray[97] = "3t,,l\ra#(&Q\u0402Z0\"=>\u00005#u'3";
        objectArray[98] = "+M_\u0006;q6\nNVZ$&NA\u000f6\u0016v\u000e\u001eWZ{t\nG\u0007a\u007fsIQh";
        objectArray[99] = "\u0004\u001bN|6OJ\u0016JcM\u0014\u0012\u000bcv=\b{\u0010L#7\t\u0015@\u001a~}t";
        objectArray[100] = "PO'fbO\u0000\u0002< \u00010w0\u001b\\`@JD?b0\rQ\u0002";
        objectArray[101] = "=zD:OBkx_z*\u001d1t]f}Jk$\u0001\n\u0015\u001f=kKwZ\r=p";
        objectArray[102] = "y4Q\u001f$\th%TW\u001e\ru0T\nr?&r\u000eS%hz(\u000f\u0017o\r|%Q\r\u001e";
        objectArray[103] = "U`SyY\u0019TePp&\u05006m\u001bu]BH`\bfEyU\u007f\u0005a\u001d\u0007Xl\u0016y&";
        objectArray[104] = "]^\u001c\"nCZ\u001aN;\u0002\u02988\u0007Egk\u0018_\r\u0018!< ";
        objectArray[105] = "<*\f)n\u0013/}\u0016$\u0002\u0004<gg==\u001b\u007ft^-?\u0016A`X!<\u0013xpZ,\u0002\u0007~|Y);\u0017|qg";
        objectArray[106] = "hY^P\u0005$`N\u0001Ne~<U[J\tLk\u0012\u0000\u0014U\u001bnEV_\u0017f!WVDe";
        objectArray[107] = "(<\tlbA9,\u0006l\u0006f\u0014\u001f.\u0019\u0006B*&S1~S:)S";
        objectArray[108] = "2P[\f\u0019\u000b}GP\thQoPI\u0014\u0004c?\u0013\u0012Bh\rrIT\u0013W\u0005e\u0016Js\u0006P|\\XO\u0002HfB)";
        objectArray[109] = ";qf[;'6u4[\u00030<k;^o\u0002h.k\b8Un{6Kq(!i6P\u0003";
        objectArray[110] = "e\u0016rV\u001b\u0002c\u001b,Lj\u001b`)5V\u000b\u0001hr*]\u0005\u001c<\f'N\u0016\u0004\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[111] = "I\u000fA]R\u0010\n\u0000IJ1\u0010X~\u001a[\\E\r\u001fV[\u000b\u001b";
    }

    private static Class calcClass_710(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityUtil3.calcInt_974(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2130(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2131(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2132(long l, long l2) {
        int n = EntityUtil3.calcInt_974(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtil3.calcClass_710(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtil3.calcClass_710(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtil3.calcField_2130(clazz3, string2, clazz2)) != null) {
                    EntityUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtil3.calcField_2131(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtil3.calcClass_710(79592259066815L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2130(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2131(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2132(long l, long l2) {
        int n = EntityUtil3.calcInt_974(l, l2);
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
                clazz3 = EntityUtil3.calcClass_710(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtil3.calcClass_710(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtil3.calcMethod_2130(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtil3.calcClass_710(79592259066815L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtil3.calcMethod_2131(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtil3.calcClass_710(79592259066815L, 0L);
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

    private static MethodHandle calcMethodHandle_710(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e1' || c == '\u00f9' || c == '\u00fd' || c == '\u00ef') {
                field = EntityUtil3.calcField_2132(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityUtil3.calcMethod_2132(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_979(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityUtil3.calcMethodHandle_710(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1110(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil3.class, "calcObject_978", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil3.class, "calcObject_979", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

