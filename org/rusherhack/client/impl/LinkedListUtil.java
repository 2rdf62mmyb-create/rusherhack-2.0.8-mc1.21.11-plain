/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinClientPacketListener;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.impl.PingHudElement;
import org.rusherhack.client.impl.StringBufferUtil19;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class LinkedListUtil
implements IServerState,
Globals {
    private int intValue;
    private List<net.minecraft.client.multiplayer.PlayerInfo> list;
    private float floatValue;
    private final LinkedList<Double> linkedList;
    private long longValue;
    private final int intValue_1;
    private double doubleValue;
    private float floatValue_1;
    private boolean boolValue;
    private boolean boolValue_1;
    private net.minecraft.world.entity.player.Input net.minecraft.world.entity.player.Input;
    public static final LinkedListUtil CONST_2329;
    private double doubleValue_1;
    private double doubleValue_2;
    private float floatValue_2;
    private long longValue_1;
    private static Setting[] listOfSetting;
    private static final long longValue_2;
    private static final String string;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final long longValue_3;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public float getPing() {
        long l = longValue_2 ^ 0x15824D134E0L;
        return PingHudElement.getInt_16();
    }

    private LinkedListUtil() {
        long l = longValue_2 ^ 0x503622503164L;
        LinkedListUtil linkedListUtil = this;
        LinkedListUtil linkedListUtil2 = this;
        long cfr_ignored_0 = 0x68174408D51C9C12L ^ l;
        LinkedListUtil linkedListUtil3 = this;
        this.list = new ArrayList<net.minecraft.client.multiplayer.PlayerInfo>();
        this.boolValue_1 = 3 >> 2;
        linkedListUtil2.intValue_1 = 20;
        linkedListUtil.longValue = linkedListUtil2.longValue_1 = longValue_3;
        LinkedListUtil linkedListUtil4 = this;
        linkedListUtil.linkedList = new LinkedList();
        linkedListUtil.floatValue_1 = 20.0f;
    }

    @Override
    public String getServerIP() {
        block3: {
            ServerData class_6422;
            block2: {
                long l = longValue_2 ^ 0x7CDD54C8EE0CL;
                Setting[] settingArray = LinkedListUtil.getSettingArray_21();
                class_6422 = Globals.Minecraft.method_1558();
                if (settingArray == null) break block2;
                if (class_6422 == null) break block3;
                class_6422 = Globals.Minecraft.method_1558();
            }
            return class_6422.ip;
        }
        return DispatchException.calcString_1200(string);
    }

    @Subscribe(stage=Stage.POST)
    private void setEventPacketReceive(EventPacket$Receive object) {
        block2: {
            block1: {
                boolean bl;
                block0: {
                    long l = longValue_2 ^ 0x7E243DE5311FL;
                    Setting[] settingArray = LinkedListUtil.getSettingArray_21();
                    LinkedListUtil linkedListUtil = object2;
                    Object object2 = object;
                    object = linkedListUtil;
                    bl = ((EventPacket)object2).getPacket() instanceof ClientboundPlayerInfoUpdatePacket;
                    if (settingArray == null) break block0;
                    if (bl) break block1;
                    bl = ((EventPacket)object2).getPacket() instanceof ClientboundPlayerInfoRemovePacket;
                }
                if (!bl) break block2;
            }
            ((LinkedListUtil)object).boolValue_1 = 5 >> 2;
        }
    }

    @Override
    public long getLastUpdate() {
        long l = longValue_2 ^ 0x7B22DB14D78DL;
        return this.longValue;
    }

    @Subscribe
    private void setEventPacketReceive_2(EventPacket$Receive object) {
        Setting[] settingArray;
        long l;
        Iterator<Double> iterator;
        long l2;
        block18: {
            block17: {
                block16: {
                    block15: {
                        boolean bl;
                        block13: {
                            block14: {
                                l2 = longValue_2 ^ 0x2422DCB278F0L;
                                LinkedListUtil linkedListUtil = iterator;
                                iterator = object;
                                object = linkedListUtil;
                                l = System.currentTimeMillis();
                                settingArray = LinkedListUtil.getSettingArray_21();
                                bl = ((EventPacket)((Object)iterator)).getPacket() instanceof ClientboundPlayerChatPacket;
                                if (settingArray == null) break block13;
                                if (bl) break block14;
                                bl = ((EventPacket)((Object)iterator)).getPacket() instanceof ClientboundSystemChatPacket;
                                if (settingArray == null) break block13;
                                if (!bl) {
                                    ((LinkedListUtil)object).longValue = l;
                                }
                            }
                            bl = ((EventPacket)((Object)iterator)).getPacket() instanceof ClientboundSetTimePacket;
                        }
                        if (!bl) break block15;
                        Minecraft class_3102 = Globals.Minecraft;
                        if (class_3102.level != null) break block16;
                    }
                    return;
                }
                int n = ((LinkedListUtil)object).linkedList.size();
                if (settingArray == null) break block17;
                if (n >= 5) break block18;
                n = ((LinkedListUtil)object).linkedList.add(20.0) ? 1 : 0;
                ((LinkedListUtil)object).longValue_1 = l;
            }
            return;
        }
        long l3 = l - ((LinkedListUtil)object).longValue_1;
        Object object2 = object;
        ((LinkedListUtil)object2).longValue_1 = l;
        double d = 1000.0 / (double)l3 * 20.0;
        ((LinkedListUtil)object2).linkedList.add(d);
        LinkedList<Double> linkedList = ((LinkedListUtil)object2).linkedList;
        if (settingArray != null) {
            long cfr_ignored_0 = 0x7D8919AD75597709L ^ l2;
            if (linkedList.size() > 60) {
                ((LinkedListUtil)object).linkedList.removeFirst();
            }
            d = 0.0;
            linkedList = ((LinkedListUtil)object).linkedList;
        }
        iterator = linkedList.descendingIterator();
        int n = 5 >> 3;
        Iterator<Double> iterator2 = iterator;
        while (iterator2.hasNext()) {
            long cfr_ignored_1 = 0x2A406448145EC060L ^ l2;
            Objects.requireNonNull(object);
            if (n >= 20) break;
            ++n;
            d += iterator.next().doubleValue();
            iterator2 = iterator;
        }
        ((LinkedListUtil)object).floatValue_1 = (float)(d / (double)n);
    }

    @Subscribe
    private void setEventPlayerConnection(EventPlayerConnection object) {
        long l = longValue_2 ^ 0x66F2AA80A140L;
        LinkedListUtil linkedListUtil = object2;
        Object object2 = object;
        object = linkedListUtil;
        ((LinkedListUtil)object).boolValue_1 = 3 & 5;
    }

    @Override
    public double getPlayerX() {
        long l = longValue_2 ^ 0x7B6C2C27A3D2L;
        return this.doubleValue;
    }

    @Override
    public float getTPS(boolean bl) {
        float f;
        block1: {
            long l = longValue_2 ^ 0x6C4C0D3C8DFAL;
            Setting[] settingArray = LinkedListUtil.getSettingArray_21();
            boolean bl2 = bl;
            LinkedListUtil linkedListUtil = this;
            if (bl2) {
                return Math.min(linkedListUtil.floatValue_1, 20.0f);
            }
            f = linkedListUtil.floatValue_1;
            if (!Setting.isEnabled_2549()) break block1;
            LinkedListUtil.setSettingArray_21(new Setting[4]);
        }
        return f;
    }

    @Override
    public boolean isPlayerSprinting() {
        long l = longValue_2 ^ 0x2E787D1D9C5DL;
        return this.boolValue;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue_2 ^ 0x38A23A7DB5A8L;
        LinkedListUtil linkedListUtil = object2;
        Object object2 = object;
        object = linkedListUtil;
        if (((LinkedListUtil)object).boolValue_1) {
            try {
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                object2 = ImmutableMap.copyOf(((IMixinClientPacketListener)class_7462.connection).getPlayerInfoMap());
                Object object3 = object;
                ((LinkedListUtil)object3).list = new CopyOnWriteArrayList<net.minecraft.client.multiplayer.PlayerInfo>((Collection<net.minecraft.client.multiplayer.PlayerInfo>)object2.values());
                return;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    @Override
    public double getPlayerY() {
        long l = longValue_2 ^ 0x3505D565F419L;
        return this.doubleValue_2;
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue_2 ^ 0x74920EBA482L;
        LinkedListUtil linkedListUtil = object2;
        Object object2 = object;
        object = linkedListUtil;
        ((LinkedListUtil)object).boolValue_1 = 2 ^ 3;
    }

    @Override
    public double getPlayerZ() {
        long l = longValue_2 ^ 0x591461B105DAL;
        return this.doubleValue_1;
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue_2 ^ 0x5D7B74EC95E4L;
        LinkedListUtil linkedListUtil = object2;
        Object object2 = object;
        object = linkedListUtil;
        ((LinkedListUtil)object).linkedList.clear();
        ((LinkedListUtil)object).longValue_1 = System.currentTimeMillis();
        ((LinkedListUtil)object).boolValue_1 = 3 >> 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public ItemStack calcclass_1799(InteractionHand object) {
        long l = longValue_2 ^ 0x14679FD7123L;
        Setting[] settingArray = LinkedListUtil.getSettingArray_21();
        LinkedListUtil linkedListUtil = object2;
        Object object2 = object;
        object = linkedListUtil;
        switch (StringBufferUtil19.CONST_2792[((Enum)object2).ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                int n = ((LinkedListUtil)object).getPlayerSlot();
                Inventory class_16612 = ((Player)class_7462).method_31548();
                return class_16612.method_5438(n);
            }
            case 2: 
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        ItemStack class_17992 = ((LivingEntity)ChatTypeDecoration).method_6079();
        if (settingArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
        return class_17992;
    }

    @Subscribe(stage=Stage.POST, priority=-1337)
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        block26: {
            Packet<?> class_25962;
            block27: {
                boolean bl;
                Packet<?> class_25963;
                block22: {
                    Setting[] settingArray;
                    block23: {
                        LinkedListUtil linkedListUtil;
                        LinkedListUtil linkedListUtil2;
                        block25: {
                            boolean bl2;
                            block24: {
                                LinkedListUtil linkedListUtil3;
                                block21: {
                                    block20: {
                                        long l = longValue_2 ^ 0x790651D1C5EL;
                                        settingArray = LinkedListUtil.getSettingArray_21();
                                        linkedListUtil2 = linkedListUtil3;
                                        if (eventPacket$Send.isCancelled()) break block20;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        if (class_3102.player != null) break block21;
                                    }
                                    return;
                                }
                                class_25963 = eventPacket$Send.getPacket();
                                bl = class_25963 instanceof ServerboundPlayerInputPacket;
                                if (settingArray != null) {
                                    if (bl) {
                                        linkedListUtil3 = (ServerboundPlayerInputPacket)class_25963;
                                        linkedListUtil2.net.minecraft.world.entity.player.Input = linkedListUtil3.input();
                                        return;
                                    }
                                    class_25963 = eventPacket$Send.getPacket();
                                    bl = class_25963 instanceof ServerboundPlayerCommandPacket;
                                }
                                if (settingArray != null) {
                                    if (bl) {
                                        linkedListUtil3 = (ServerboundPlayerCommandPacket)class_25963;
                                        switch (StringBufferUtil19.CONST_2791[linkedListUtil3.method_12365().ordinal()]) {
                                            case 1: {
                                                while (false) {
                                                }
                                                linkedListUtil2.boolValue = 3 >> 1;
                                                return;
                                            }
                                            case 2: {
                                                linkedListUtil2.boolValue = 2 & 5;
                                            }
                                        }
                                        return;
                                    }
                                    class_25963 = eventPacket$Send.getPacket();
                                    bl = class_25963 instanceof ServerboundMovePlayerPacket;
                                }
                                if (settingArray == null) break block22;
                                if (!bl) break block23;
                                linkedListUtil3 = (ServerboundMovePlayerPacket)class_25963;
                                bl2 = linkedListUtil3.method_36171();
                                if (settingArray == null) break block24;
                                if (bl2) {
                                    LinkedListUtil linkedListUtil4 = linkedListUtil2;
                                    LinkedListUtil linkedListUtil5 = linkedListUtil3;
                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                    LocalPlayer class_7462 = MonsterRoomFeature.player;
                                    linkedListUtil2.doubleValue = linkedListUtil5.method_12269(((Entity)class_7462).method_23317());
                                    Minecraft SaveAllCommand = Globals.Minecraft;
                                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                                    linkedListUtil4.doubleValue_2 = linkedListUtil5.method_12268(((Entity)ChatTypeDecoration).method_23318());
                                    Minecraft class_3105 = Globals.Minecraft;
                                    LocalPlayer class_7464 = class_3105.player;
                                    linkedListUtil4.doubleValue_1 = linkedListUtil3.method_12274(((Entity)class_7464).method_23321());
                                }
                                linkedListUtil = linkedListUtil3;
                                if (settingArray == null) break block25;
                                bl2 = linkedListUtil.method_36172();
                            }
                            if (!bl2) break block26;
                            linkedListUtil = linkedListUtil3;
                        }
                        LinkedListUtil linkedListUtil6 = linkedListUtil2;
                        Minecraft SaveOffCommand = Globals.Minecraft;
                        LocalPlayer class_7465 = SaveOffCommand.player;
                        linkedListUtil6.floatValue = linkedListUtil3.method_12271(((Entity)class_7465).method_36454());
                        Minecraft SaveOnCommand = Globals.Minecraft;
                        LocalPlayer class_7466 = SaveOnCommand.player;
                        linkedListUtil6.floatValue_2 = linkedListUtil.method_12270(((Entity)class_7466).method_36455());
                        return;
                    }
                    class_25962 = class_25963 = eventPacket$Send.getPacket();
                    if (settingArray == null) break block27;
                    bl = class_25962 instanceof ServerboundSetCarriedItemPacket;
                }
                if (!bl) break block26;
                class_25962 = class_25963;
            }
            eventPacket$Send = (ServerboundSetCarriedItemPacket)class_25962;
            linkedListUtil2.intValue = eventPacket$Send.method_12442();
        }
    }

    @Override
    public float getPlayerYaw() {
        long l = longValue_2 ^ 0xD182FDCCE42L;
        return this.floatValue;
    }

    @Override
    public float getPlayerPitch() {
        long l = longValue_2 ^ 0x344288507450L;
        return this.floatValue_2;
    }

    @Override
    public boolean isPlayerSneaking() {
        long l = longValue_2 ^ 0x515AE2F61B02L;
        return this.getInput().shift();
    }

    @Override
    public Collection<net.minecraft.client.multiplayer.PlayerInfo> getOnlinePlayers() {
        long l = longValue_2 ^ 0xBDF9F3B1D41L;
        return this.list;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue_2 = VectorUtil.calcUtil3_2(-8774045460130278803L, 5451670468307255871L, MethodHandles.lookup().lookupClass()).calcLong_10(37454129148851L);
        long l = longValue_2 ^ 0x217D2F464D91L;
        listOfObject = new Object[119];
        listOfString = new String[119];
        LinkedListUtil.doVoid_642();
        if (LinkedListUtil.getSettingArray_21() == null) {
            LinkedListUtil.setSettingArray_21(new Setting[4]);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        byte[] byArray3 = cipher.doFinal("\u00e6X\t\u0012\u00a8\u00f3{\u00af^8\u00ae8\u00d7:\u008cE".getBytes("ISO-8859-1"));
        string = LinkedListUtil.calcString_551(byArray3).intern();
        map = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u00d4X\u00902\u00cf\u00ab\u009e\u00d1\u00c0X\u0007\u0006{\u001c?\u001e\u00a8\u0011\u001d\u00d6Q\u0012\u008b\u0099";
        int n2 = "\u00d4X\u00902\u00cf\u00ab\u009e\u00d1\u00c0X\u0007\u0006{\u001c?\u001e\u00a8\u0011\u001d\u00d6Q\u0012\u008b\u0099".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[3];
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l >>> 56);
        int n5 = 1;
        while (true) {
            if (n5 >= 8) {
                cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
                long l3 = -6289598315089679763L;
                byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                longValue_3 = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
                CONST_2329 = new LinkedListUtil();
                LinkedListUtil.listOfString[1] = "java/lang/Long";
                LinkedListUtil.listOfString[2] = "java/lang/Boolean";
                LinkedListUtil.listOfString[3] = "java/lang/Float";
                LinkedListUtil.listOfString[20] = "java/lang/Integer";
                LinkedListUtil.listOfString[24] = "java/lang/Double";
                LinkedListUtil.listOfString[31] = "java/lang/Void";
                return;
            }
            byArray9 = byArray9;
            byArray9[n5] = (byte)(l << n5 * 8 >>> 56);
            ++n5;
        }
    }

    @Override
    public net.minecraft.world.entity.player.Input getInput() {
        long l = longValue_2 ^ 0xA5AEBCD4194L;
        Setting[] settingArray = LinkedListUtil.getSettingArray_21();
        net.minecraft.world.entity.player.Input class_101852 = this.net.minecraft.world.entity.player.Input;
        if (settingArray != null) {
            if (class_101852 == null) {
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                this.net.minecraft.world.entity.player.Input = class_7462.input.keyPresses;
            }
            class_101852 = this.net.minecraft.world.entity.player.Input;
        }
        return class_101852;
    }

    @Override
    public int getPlayerSlot() {
        long l = longValue_2 ^ 0x7A4D110FD57AL;
        return this.intValue;
    }

    public static void setSettingArray_21(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_21() {
        return listOfSetting;
    }

    private static MatchException calcMatchException_9(MatchException matchException) {
        return matchException;
    }

    private static String calcString_551(byte[] byArray) {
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

    private static int calcInt_762(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5649;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            LinkedListUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_763(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = LinkedListUtil.calcInt_762(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_855(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_764(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 33;
            case 2 -> 23;
            case 3 -> 45;
            case 4 -> 38;
            case 5 -> 50;
            case 6 -> 35;
            case 7 -> 44;
            case 8 -> 10;
            case 9 -> 30;
            case 10 -> 16;
            case 11 -> 17;
            case 12 -> 13;
            case 13 -> 40;
            case 14 -> 43;
            case 15 -> 2;
            case 16 -> 4;
            case 17 -> 15;
            case 18 -> 63;
            case 19 -> 26;
            case 20 -> 24;
            case 21 -> 1;
            case 22 -> 52;
            case 23 -> 29;
            case 24 -> 41;
            case 25 -> 62;
            case 26 -> 34;
            case 27 -> 3;
            case 28 -> 11;
            case 29 -> 28;
            case 30 -> 49;
            case 31 -> 7;
            case 32 -> 21;
            case 33 -> 36;
            case 34 -> 19;
            case 35 -> 32;
            case 36 -> 20;
            case 37 -> 27;
            case 38 -> 12;
            case 39 -> 39;
            case 40 -> 46;
            case 41 -> 25;
            case 42 -> 42;
            case 43 -> 59;
            case 44 -> 53;
            case 45 -> 51;
            case 46 -> 61;
            case 47 -> 8;
            case 48 -> 57;
            case 49 -> 18;
            case 50 -> 5;
            case 51 -> 47;
            case 52 -> 58;
            case 53 -> 0;
            case 54 -> 48;
            case 55 -> 31;
            case 56 -> 60;
            case 57 -> 56;
            case 58 -> 6;
            case 59 -> 14;
            case 60 -> 55;
            case 61 -> 9;
            case 62 -> 22;
            default -> 54;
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
        LinkedListUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_642() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001d~}\u001c\u001f\r\u0001d\u007f@\u0005\u0019\u0011g4Q\u0001\u0011\u0017bn\u001c\u0004\u0015\u0002`4\u020d";
        objectArray[1] = Long.TYPE;
        LinkedListUtil.listOfString[1] = "java/lang/Long";
        objectArray[2] = Boolean.TYPE;
        LinkedListUtil.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = Float.TYPE;
        LinkedListUtil.listOfString[3] = "java/lang/Float";
        objectArray[4] = "\u001bg4@90\u0005o.\u000f[,\u0002r";
        objectArray[5] = "\u000fuu\u001df@\u000fubAjO\u0015>b_jZ\u0012O6\u0007?";
        objectArray[6] = "b{\u0001m*Eb{\u00161&Jx0\u0016/&_\u007fADsv\u00149";
        objectArray[7] = "o\\TDzXo\\C\u0018vWu\u0017C\u0006vBrf\u0013['";
        objectArray[8] = "\u0016\u0005\u0005Iw-\u0016\u0005\u0012\u0015{\"\fN\u0012\u000b{7\u000b?FS,";
        objectArray[9] = "i|?\u0004J:bs.K)7w~! \u001c5fm=\f\u000b8";
        objectArray[10] = "LA@Ck]ex\\Yi\u0001\u007flLZ\"\u0010x\u007fJ\u001f\u007f\u0016cyF_k]Dh[Ee\u001dp6";
        objectArray[11] = "q[h\u001eizmAjBsn}B!Swf{G{\u001ez\u007fw\u0007H\\tm\u007fE|";
        objectArray[12] = "R|S\u000f\u001a8NfQS\u0000,^e\u001aB\u0004$X`@\u000f\t=T QW\r#I}\u001aO\r9JaFJF\bKkZU8,^eQU";
        objectArray[13] = "y1\u0001G5.y1\u0016\u001b9!cz\u0016\u000594d\u000bG\\aq";
        objectArray[14] = "^\u0014VQfiR\u001cW\u001a/eR\u0016V\u0010o(^\u0014W\u0013deIUr\u0012lsI\u001aY\u0013dK\\\u000b";
        objectArray[15] = "\u0011T\u0014O<h\u000f\\\u000e\u0000_|\u000b";
        objectArray[16] = "y6:ghgy6-;dhc}-%d}d\fxz1";
        objectArray[17] = "*GiUI\t&Oh\u001e\u0000\u0005&Ei\u0014@H*Gh\u0017K\u0005=\u0006M\u0016C\u0013=If\u0017K%&Dh\u001eM\u0012 Gj";
        objectArray[18] = "n\u001br0\u0014'r\u0001pl\u000e3b\u0002;}\n;d\u0007a0\u0007\"hGt}\u00057r\u001azl\u0015|q\bvu\u0003&/ Xw\u001e;o*yw\u0003<u9t}\r7u%|m\u00127o\fg";
        objectArray[19] = "7E\u001b/\u0019\t+_\u0019s\u0003\u001d;\\Rb\u0007\u0015=Y\b/\u0002\u0011([RD";
        objectArray[20] = Integer.TYPE;
        LinkedListUtil.listOfString[20] = "java/lang/Integer";
        objectArray[21] = "\u0013\u0002j;A1\u0013\u0002}gM>\tI}yM+\u000e8(!\u001e";
        objectArray[22] = "[&\u001e\u000fu`P)\u000f@\bxC.\u0006\t";
        objectArray[23] = "udy6A&i~{j[2y}0{\\!\u007f8}w^>{xz6V+ysnlZ<te0\\Z jwj{[\u0016bu{hG:ux";
        objectArray[24] = Double.TYPE;
        LinkedListUtil.listOfString[24] = "java/lang/Double";
        objectArray[25] = "-#o\u0003\u001fZ19m_\u0005N!:&N\u0002]'\u007f{H\u0019[+?o\u0003>J6%aC\n";
        objectArray[26] = "*L}\u001cc0*Lj@o?0\u0007j^o*7v8\u00008a";
        objectArray[27] = "cD^)Ny\u007f^\\uTmo]\u0017dPeiXM)Ua|Z\u0017\u0397";
        objectArray[28] = "%\u000f";
        objectArray[29] = "C?=\u0006\u0011HC?*Z\u001dGYt*D\u001dR^\u0005x\u001fE\u0018";
        objectArray[30] = "\u00102`3<\u0004\u00102wo0\u000b\nywq0\u001e\r\b%+g\\";
        objectArray[31] = Void.TYPE;
        LinkedListUtil.listOfString[31] = "java/lang/Void";
        objectArray[32] = "=\u00126IUu=\u0012!\u0015Yz'Y!\u000bYo (p_\r-";
        objectArray[33] = "-zGBor-zP\u001ec}71P\u0000ch0@\u0001T6#";
        objectArray[34] = "\u0003rcMy\u0012\u0003rt\u0011u\u001d\u00199t\u000fu\b\u001eH%[ CIt{\u0002g\b2%/W-";
        objectArray[35] = "Z81VBnZ8&\nNa@s&\u0014NtG\u0002w@\u001d?";
        objectArray[36] = "yA";
        objectArray[37] = "\u00180o+\u0001F\u00180xw\rI\u0002{xi\r\\\u0005\n)=Z\u0017";
        objectArray[38] = "`f1>C\u001f||3bY\u000bl\u007fxs^\u0018j:3fT\u0004{:\"iA\u000f!Q u_\u001eLu8sT\u0006cu4|T";
        objectArray[39] = "\r|(\u0019\\)$E4\u0003^u>Q$\u0000\u0015d9B\"EHb\"D.\u0005\\)\u0005U3\u001fRi1\u000b";
        objectArray[40] = "\f\u00013C\u0010\u0000\u0007\u000e\"\fs\r\u0012\b";
        objectArray[41] = "<u\u001ddH\n\"}\u0007+)\u001d<q\bq\u0015";
        objectArray[42] = "\u000e2i\u00168k\u0005=xYYe\u000e6|\u0003";
        objectArray[43] = "+3f$D\" <wk.!40| ";
        objectArray[44] = "4:\u001bps3*2\u0001?\u0011/00\bu\u0011/-/";
        objectArray[45] = "dK]iI\roDL&4\u0018}^Ne";
        objectArray[46] = "d{={R7zs'456kh*n\u00130";
        objectArray[47] = "4*#Lv'4*4\u0010z(.a4\u000ez=)\u0010aQ#";
        objectArray[48] = "};1\u0011\f\n(-5`\u0548v$\u007f3\u001c\fL$!;\u001c";
        objectArray[49] = "!>B`< ?`Q6F\u02f9M=O6)==:S=~Y";
        objectArray[50] = "z0\r%\u000b>l2\u0018*2kqw\u0017&^Y%1L\u007f\u000f\u000ezr\u001czX~}2\u001e'2";
        objectArray[51] = "5zJp\u0017U\"mH3s[!uNc4KHq\fh\u000f\u001brqR`\u000f%5zJp\u0017U\"mH3s";
        objectArray[52] = "{T\\\u0007]F.BXv\u0416:8DG\tS\u00052E\u0007";
        objectArray[53] = "\u0014\u0000X\u0018T\u001cJ\u001bX\u001bl\u0000D\u0006E\u0001\u00002\u0017B\u001aWl\u0006S\u0017\u0018_\u0017\u0018IBBf";
        objectArray[54] = "BcXjlz\u0013j\b;]p\u001fnn=6|\u001fn6e`}\u000fkL4 bC\u0012";
        objectArray[55] = "l\u0004Q]O\u001fkEM\u001fp\u001cb\b]\u0000\u001c.2H\u0006Wp\u0014o\u001bR\u0003\u0000\u0013s\u0010\u0005g\u0013\u0003bI\u0004\u001c\r\u00197\u0013=";
        objectArray[56] = "GE8Q\u000e\bBN+M0VMR%U\\d\u001b\u0010|\r\n3\u0019I&\u0003B\u0003LS'B0";
        objectArray[57] = "s3]8(\u000f&%YI\u04f4s0/R#h\u001ev$C9\u0016";
        objectArray[58] = "S\u0019#t]\n\u0007C,d'\u0006\u000fH$tpQP\u0015\u007f\u0018X\u000b\rW;qG\u000bU_";
        objectArray[59] = "na\u0013\u0004c%;w\u0017u\u055dYl'\u0005\rdfhcL\u0013";
        objectArray[60] = "J\u000f[\np[\u0004]\u0012\r\u001aKYL\t[|KUQ\rwfJN^\u001eQ`'KUX\u0007h\u001bJRR_\u001a";
        objectArray[61] = "\u007fgLo=5gz\u000b.E\u01a3\u001f3\u0016<t5/f\f=5Gz2\u001a:?$ur\u0015aE";
        objectArray[62] = "I\n\"@ s^\u001d \u0003DoS\u001c1Z)]]\u0005&SDc\u000b\u0007'\u0000~cU\u000f'>";
        objectArray[63] = "w}\u0019Zq1o`^\u001b\t\u0542\u0017)C\t81'|Y\byC";
        objectArray[64] = "G;r3&K\\cz'CR\\i}-*Q&h|$,QVo`/{5";
        objectArray[65] = ">\u0016C2\u001cq E\u0015g-|1E\u00182z)o\u0016E^Cw=E\u001cd\u0016sn\u0012";
        objectArray[66] = "?\u001448$\u0003a\u000f4;\u001c\u001fo\u0012)!p-8Ur|%zbQ/:\"@b\u000f':\u001c";
        objectArray[67] = "`'1^\n\u0010e,\"B4Nj0,ZX|>vv\u0003\u0004+gs*A\n\u0011g-\"A4K8*0\u0003\u000eKf\"0=";
        objectArray[68] = "\u001f}ZS\u0012&Jk^\"\u039aZX>\u0007\u001eF&\u0016lN\u0019";
        objectArray[69] = "']D\t\r$2_A\n2\u007f)NWv\\\u0014'NK\r\u000eu0IB\u00012}%T\u001e\u000e\u0002h'Q\u001d1";
        objectArray[70] = "\u0005L=e\u00039\u0000G.y=g\u000f[ aQU[\u001dz9\u0001\u0002\u0002\u0018&z\u00038\u0002F.z=b]A<8\u0007b\u0003I<\u0006";
        objectArray[71] = "?Or'\u0003-aTr$;:cXk5lo3\f4Y\u0000+iVh0\\4?\n";
        objectArray[72] = "B\"|ko\u000b\u00174x\u001a8wE2v*5\u0010\u001e$djQI\u00107(~6\u0012\u0006%h\u001a";
        objectArray[73] = "tX4J\u0006I!N0;\u03be57D;QFXqO*K8PuH5A[_5Gn;";
        objectArray[74] = "nU^\u001b4U;CZj\u0448)-EE\u0015:\u0016'D\u0005";
        objectArray[75] = "|\u0006^?1*y\rM#\u000ftv\u0011C;cF\"W\u0019c7\u0011!\tL$0{#\u0002^9\u000f+\u007f\u0002[ce)t\u0010F\\";
        objectArray[76] = "%hJm\r *+Fav #jx{\u001f>#lay\u0018(\u000b\u007fX\u001f\u001f7#*\u001c~\b0*& ";
        objectArray[77] = "h\n7#\u0018z=\u001c3R\u055e\u0006k\u0015<*\u0019li\u001e.7";
        objectArray[78] = "\\{}`IBYpn|w\u001cVl`d\u001b.\u0002*:=Fy[/f\u007fIC[qn\u007fw\u0019\u0004v|=M\u0019Z~|\u0003";
        objectArray[79] = ",2uB)\b.1iGY\u042cM75B=\u0014/s4Yi";
        objectArray[80] = "PZqDYi\u000eAqGau\u0000\\l]\rGV\u00191\u0006Q\u0010\u000eP`\u0000^v\t\u0011|Ba";
        objectArray[81] = "\u0001 sM\fl\u0004|+A|k\u0015aqO\u0010YA'-\u0014F\u000e\u0015}~G\u0018~\u0012au\u0010|";
        objectArray[82] = ", \u0019A\u0001\u00001>X\ts\u0006.\u000bL\u001e\u0018\n1$H\u0014s^2#\u0014\nC\u000b(\"Ux";
        objectArray[83] = "d\u001f8o}31\t<\u001e\u0552Og\u00003f|%e\u000b!{";
        objectArray[84] = "n\u00028\u0005\u0015{0\u00198\u0006-g>\u0004%\u001cAUiC~B\u0012\u00023G#\u0007\u001383\u0019+\u0007-";
        objectArray[85] = "\u0001:r,]r\u00039n)-\u050d`?2,In\u0002{37\u001d";
        objectArray[86] = "\"\u0017o2IvxLf0(` \u0017e\u001c\u00132|C\u001dwH4.\u0018e'G3%r";
        objectArray[87] = "G\\Yv>\"\rGE:F3QZT&<$zDO\u0001;-X#Uz/5^\\Ix!3<_\u0014.:+CC\u0016 <I";
        objectArray[88] = "\u0014R{z\u001d\u001dAD\u007f\u000b\u017ea\u0011I bI\u0019AF'i";
        objectArray[89] = "LR\")kh\u0018\b-9\u0011d\u0010\u0003%)F3NT}E,p\f\u0010y<rk\f\u0013";
        objectArray[90] = "\u0005\u0011}<}\u0004P\u0007yM\u054cx\u0005\rz|1HP\u0017{=";
        objectArray[91] = "\u0017r\u001cD_hC(\u0013T%oG2\u001fOI]\u0013sB\u0018%d\u0014q\u0013\u0019FzG'F(";
        objectArray[92] = "d\u0001\u0006 3:bCTnRs\u000bV\\|??1\u0003X/h_e]T|2e0Y\u0007+R";
        objectArray[93] = "C~hzK^Byb\"9\u0004Ql.KE_U`04Y][fR";
        objectArray[94] = "^\"v\u0007*^O.m\u0006\u0010KD.\r\u0007tA]wg\u0005\u007fS@H7Y\u007fV\u001a\"5RmK%riRh\u0011Opb@u.";
        objectArray[95] = "pz\\{5a%lX\n\u0399\u001dseWr4wqnEo";
        objectArray[96] = "MP9m\u0006\u0012XR<n9\\M_&8B\"O\u0003\"-[\u0019E\u0004)?9";
        objectArray[97] = "-k;?Q\u007fx}?N\u00ad\u0003t/92Q9tq12";
        objectArray[98] = "\\.V\\!!\t8R-\u0104]\b5]B{-\u000f)V\u0015";
        objectArray[99] = "\u001cEdX\u000e\u000fIS`)_\u001eYfd@A\u001e_edNLsH^oFT\u0003OBd\u00110";
        objectArray[100] = "E>,AIG\u00151+J#T\u001e;k\u007f\u0018\u0006Gb\u0013\u0011D\\H,#D^]\t^";
        objectArray[101] = "\u0015;Z\u0014\bO\u0014<PLz\u0013\u0003\"&H\n\u000fj`\u0007FK\u0001Z5\u001dG\ns";
        objectArray[102] = "U\u000fF?1AP\u0004U#\u000f\u001f_\u0018[;c-\u000b^\u0001c6z\b\u0000T$0\u0010\n\u000bF9\u000f@V\u000bCceB]\u0019^\\";
        objectArray[103] = "t\u0013\u0001%>\u0005sS\u0003xT\u0012h\u0006\u000bx=\u0011\u0012\u0007\nq;\u0011b\u0000\u0016zlu";
        objectArray[104] = "\f>@aR@Y(D\u0010\u0003QI\u0004Bh\u0011@5yD/\u0005VM)K(\u000e<";
        objectArray[105] = "@^P\\\b%\u0015HT-\u0150Y@BW\u001cDi\u0015XV]";
        objectArray[106] = "A.\tt#P\u001d1_(DW\u001b<\u0006{\u0013\u0004Fh_*D\u0005\u001an\u000b}<U\u0015i\u0000";
        objectArray[107] = "\u0002;eW6pL;oMM~\u0001=%Q+i &:Q\bt\u0018#>GMo\u00178 \fre\u0016x_";
        objectArray[108] = "x2CU1M6`\nR[Kko\u001d\u00176\u007fgp\u0001\u0015[M;c\u0006\u000b$Q9m\u0000i";
        objectArray[109] = "Hb^\u001eq0\u00060\u0017\u0019\u001b%Z6g^&%J8\u0018B$+LZ^Ex}Dj\u000b_y<6";
        objectArray[110] = "0wIo\u007f;~%\u0000h\u0015,*\"\u0019)\u0015\"v$\u0015)v-6+NS";
        objectArray[111] = "s%2=@\u000e=w{:*\tlof\u0001G\u0012broq@\u000ei%\u000b";
        objectArray[112] = "\u000fW *7wQL )\u000fk_Q=3cY\t\u0013ai2\u000e\bI2,0d\nB 1\u000f";
        objectArray[113] = ":=]:WWd&]9o@f*D(8\u00156{\u001cD\u0005B9{\u00196\u0013\u0017d'";
        objectArray[114] = "'+\u007fj\u001e%y0\u007fi&9w-bsJ\u000b j9-\u0016\\zndh\u0018fz0lh&";
        objectArray[115] = "?j\u0014\fGSaq\u0014\u000f\u007fOol\t\u0015\u0013}9.UOC*8t\u0006\n@@:\u007f\u0014\u0017\u007f";
        objectArray[116] = "H\u001dDw'k\u001d\u000b@\u0006\u04d3\u0017\u0011YFz'-\u0011\u0007Nz";
        objectArray[117] = "l\u0015-$S>5\u001c;&#17,\u007fd@8&N+>O(";
        Object[] objectArray2 = objectArray;
        objectArray[118] = "GI0mc0BB#q]nM^-i1\\\u001b\u001ct1d\u000b\u0019E.?/;L_/~]";
    }

    private static Class calcClass_567(long l, long l2) {
        Class<?> clazz = null;
        int n = LinkedListUtil.calcInt_764(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LinkedListUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1701(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1702(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1703(long l, long l2) {
        int n = LinkedListUtil.calcInt_764(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = LinkedListUtil.calcClass_567(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LinkedListUtil.calcClass_567(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LinkedListUtil.calcField_1701(clazz3, string2, clazz2)) != null) {
                    LinkedListUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LinkedListUtil.calcField_1702(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LinkedListUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LinkedListUtil.calcClass_567(2960192264658219L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1701(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1702(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1703(long l, long l2) {
        int n = LinkedListUtil.calcInt_764(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = LinkedListUtil.calcClass_567(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LinkedListUtil.calcClass_567(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LinkedListUtil.calcMethod_1701(clazz, string, clazz2, n2, classArray2)) != null) {
                        LinkedListUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LinkedListUtil.calcClass_567(2960192264658219L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LinkedListUtil.calcMethod_1702(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LinkedListUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LinkedListUtil.calcClass_567(2960192264658219L, 0L);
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

    private static MethodHandle calcMethodHandle_567(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == 'N' || c == '\u00cf' || c == '\u00ca') {
                field = LinkedListUtil.calcField_1703(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LinkedListUtil.calcMethod_1703(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'u' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_760(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LinkedListUtil.calcMethodHandle_567(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_856(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LinkedListUtil.class, "calcInt_763", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(LinkedListUtil.class, "calcObject_760", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

