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
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.HitResult;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.ClientInputUtil;
import org.rusherhack.client.impl.MinecraftUtil;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.StringBufferUtil26;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventEntity;
import org.rusherhack.client.impl.events.game.EventPayload6;
import org.rusherhack.client.impl.events.game.render.EventPayload3;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Freecam
extends ToggleableModule {
    private final BindSetting bindSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    public static Freecam freecam;
    private MinecraftUtil minecraftUtil;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Double> numberSetting;
    private final KeyboardInput KeyboardInput;
    private long longValue;
    private final BooleanSetting booleanSetting_3;
    private Entity Entity;
    private Entity class_1297_1;
    private final ClientInputUtil clientInputUtil;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long longValue_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(priority=100)
    private void setEventInputTick(EventInputTick var1_1) {
        block15: {
            block14: {
                var2_3 = Freecam.longValue_1 ^ 95971415265762L;
                var5_4 = this /* !! */ ;
                var1_2 = (Boolean)var5_4.booleanSetting_2.getValue();
                var4_5 = Search.getString();
                v0 = var5_4;
                if (var4_5 == null) ** GOTO lbl12
                if (((IKey)v0.bindSetting.getValue()).isKeyDown()) {
                    var7_6 = Globals.Minecraft;
                    v1 = var7_6.player;
                } else {
                    v0 = var5_4;
lbl12:
                    // 2 sources

                    var10_7 = v0;
                    v1 = var10_7.minecraftUtil;
                }
                v2 /* !! */  = this /* !! */  = v1;
                if (var4_5 != null) {
                    var13_8 = var5_4;
                    var16_10 /* !! */  = v2 /* !! */ ;
                    var17_9 = var13_8.minecraftUtil;
                    if (((Entity)var16_10 /* !! */ ).equals((Object)var17_9)) {
                        var20_11 = Globals.Minecraft;
                        v2 /* !! */  = var20_11.player;
                    } else {
                        var23_12 = var5_4;
                        v2 /* !! */  = var23_12.minecraftUtil;
                    }
                }
                var6_13 /* !! */  = v2 /* !! */ ;
                v3 = var1_2;
                if (var4_5 != null) {
                    if (v3) {
                        8792793725135711307L ^ var2_3;
                        2724239298808118518L ^ var2_3;
                        ChatUtils.print("ce: " + String.valueOf(this /* !! */ ) + " nie: " + String.valueOf(var6_13 /* !! */ ));
                    }
                    var26_14 /* !! */  = this /* !! */ ;
                    v3 = ((LocalPlayer)var26_14 /* !! */ ).input instanceof KeyboardInput;
                }
                if (var4_5 != null) {
                    if (!v3) {
                        if (var1_2) {
                            5919763216626630902L ^ var2_3;
                            ChatUtils.print("ce1 ");
                        }
                        var30_15 = var5_4.KeyboardInput;
                        var29_16 /* !! */  = this /* !! */ ;
                        ((LocalPlayer)var29_16 /* !! */ ).input = var30_15;
                    }
                    var33_17 /* !! */  = var6_13 /* !! */ ;
                    v3 = ((LocalPlayer)var33_17 /* !! */ ).input instanceof KeyboardInput;
                }
                if (var4_5 == null) break block14;
                if (!v3) break block15;
                v3 = var1_2;
            }
            if (v3) {
                3864926227368027711L ^ var2_3;
                ChatUtils.print("nie1 ");
            }
            var5_4.clientInputUtil.keyPresses = net.minecraft.world.entity.player.Input.EMPTY;
            var37_18 = var5_4.clientInputUtil;
            var36_19 /* !! */  = var6_13 /* !! */ ;
            ((LocalPlayer)var36_19 /* !! */ ).input = var37_18;
        }
    }

    public boolean isEnabled_1459() {
        long l = longValue_1 ^ 0x27AD4E3C9C1AL;
        return ((IKey)this.bindSetting.getValue()).isKeyDown();
    }

    @Override
    public void onEnable() {
        ClientLevel NarrationElementOutput;
        block4: {
            long l;
            block5: {
                block2: {
                    block3: {
                        l = longValue_1 ^ 0x58AF4C1D39F6L;
                        String string = Search.getString();
                        if (string == null) break block2;
                        Minecraft class_3102 = Globals.Minecraft;
                        if (class_3102.player == null) break block3;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        NarrationElementOutput = MonsterRoomFeature.level;
                        if (string == null) break block4;
                        if (NarrationElementOutput != null) break block5;
                    }
                    this.toggle();
                }
                return;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            Entity class_12972 = SaveAllCommand.method_1560();
            Freecam freecam = this;
            freecam.Entity = class_12972;
            MinecraftUtil minecraftUtil = new MinecraftUtil();
            Freecam freecam2 = this;
            freecam2.minecraftUtil = minecraftUtil;
            Freecam freecam3 = freecam;
            long cfr_ignored_0 = 0x71396D93D494CC6EL ^ l;
            int n = -42069;
            MinecraftUtil minecraftUtil2 = freecam3.minecraftUtil;
            ((Entity)minecraftUtil2).method_5838(-42069);
            Freecam freecam4 = this;
            MinecraftUtil minecraftUtil3 = freecam4.minecraftUtil;
            Minecraft class_3105 = Globals.Minecraft;
            class_3105.method_1504((Entity)minecraftUtil3);
            Minecraft SaveOffCommand = Globals.Minecraft;
            NarrationElementOutput = SaveOffCommand.level;
        }
        Freecam freecam = this;
        MinecraftUtil minecraftUtil = freecam.minecraftUtil;
        ClientLevel NarrationSupplier = NarrationElementOutput;
        NarrationSupplier.method_53875((Entity)minecraftUtil);
    }

    @Subscribe(ignoreCancelled=true, priority=-50)
    private void setEventPacketSend(EventPacket$Send object) {
        ServerboundUseItemOnPacket class_28852;
        BlockHitResult class_39652;
        block7: {
            block5: {
                BlockHitResult class_39653;
                block6: {
                    long l = longValue_1 ^ 0x580EA38B3DB3L;
                    String string = Search.getString();
                    class_39652 = class_39654;
                    if (!((Boolean)class_39652.booleanSetting.getValue()).booleanValue()) break block5;
                    class_39653 = class_39654 = ((EventPacket)object).getPacket();
                    if (string == null) break block6;
                    if (!(class_39653 instanceof ServerboundUseItemOnPacket)) break block5;
                    class_39653 = class_39654;
                }
                if ((class_28852 = (ServerboundUseItemOnPacket)class_39653).method_12543() != null) break block7;
            }
            return;
        }
        if (System.currentTimeMillis() - class_39652.longValue > longValue_2) {
            return;
        }
        BlockHitResult class_39654 = class_28852.method_12543();
        if (JsonConfigurationUtil.jsonConfigurationUtil.getServerboundMovePlayerPacketManager().isLookingAt(class_39654)) {
            return;
        }
        object = RotationUtils.getRotations(class_39654.method_17784());
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer class_7464 = SaveAllCommand.player;
        ServerboundMovePlayerPacket.class_2831 class_28312 = new ServerboundMovePlayerPacket.class_2831((float)object[3 & 4], (float)object[2 ^ 3], ((Entity)ChatTypeDecoration).method_24828(), ((Entity)class_7464).horizontalCollision);
        ClientPacketListener TrapezoidHeight = class_7462.connection;
        ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28312);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            Freecam.longValue_1 = VectorUtil.calcUtil3_2(6815309599715092023L, 6427400889919986172L, MethodHandles.lookup().lookupClass()).calcLong_10(17613836977187L);
                            var25 = Freecam.longValue_1 ^ 113289451846613L;
                            Freecam.listOfObject = new Object[133];
                            Freecam.listOfString_2 = new String[133];
                            Freecam.doVoid_717();
                            Freecam.map = new HashMap<K, V>(13);
                            var16_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                v2 = v2;
                                v2[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[15];
                            var21_4 = 0;
                            var20_5 = "\u00cfm*\"\u009f1\u00e7T\u00f8\u00f2r_GD\u0095\u00cc@\u0005n\u0084\u00fay\u00e5\u00d4\u00f8C\u00c7ow\u00d6cxXp\u008f\u0001\u00e1\u0003\u00be*\u00e6\u0005T\u00a7\u0080\u00db\u00c7\u00fap\u008e$\n\u00c6\u00cf\u00b5\u00a8\u00dd\u000e\u00cd\u0013\u00b4\u000f\u00ed\u001e\u00db\u008a\u00aeO\u00fe.\u001d\u00eb'\u00ef\u0011\u0090\u00d9\u00f6\u0090\u00e0\u0003\u0010\u007f/z-\u0084\u009a\u009f7\u0093\u0002s\u00cd\u0012Y\u0081\u0018\u0010\u00c3\u00d7w\u0095\u00bc\u00ed\u00ea\u00a5\t\u009b\u00d3\u00a0\u00fc\u00bd\u009b>\u0010'\u00fb\u00d6\u0099b\u0011\u008b)f\u00cf\u00da\u00f8\u0000>\u00f2\u00a7X/\u00c1A\u0098\u009d\u00ed\u008c\u00d6mk/\u008a\u0094\u00feC$\u00fd\u0006\u00f2&\u00e8\u00da\u00ef\u001a\u00eb\u00aa\u0002\u0096Hr\\\u00f5W\u0094\u0090u\u00b8\u009e\u00dd$'\u009e\u00aa\u001f_E\u0087\u00e3\u00b0\u00efo\u009fi\u00a4\u00cf+\u0012\u00aa\b\u00fb\u0082;k\u00e8\u00abI\u0011\u00cfAj\u000061\u008d\u00db\u00e5\u0010\u00b4\u00969\u009a\\r^\u00f3\u00f0\u0016c\u0010\u00e0\u00b6\u008f\u0097\u009c\u0094A\u00b3p\u0098\u00fe\u00d1%/ \u0099\u0010\u00df\u00a0\u00cel\u00e6\u00e8\u00fc!\u00b2[\nL]\u00a8k\u0018@h\u00b3\u0094tr\u00d6\u009fg7\u0081\u001c\u00fc\u0091\u0001\u009c\u0003\u00c0\u0092Mn\u0002\u00d2\u001b\u00e5\u00ae-u\u0017\u00c7\u00c77i\u0084\u00ce\u00e3t!\u009e>\u00d4'\u00e55\u0005\u0091C\u009f\u0092'\u00a9\u00fe\u0017Q\u009f\u00b3U\u00f4\u0004\u00cd\u008f\u00e6\u00e7A\u0004`\u008a.\u0096\u00be>\u00d1;n\u00af\u00f5\u00b9\u0098\u00f8\u0019\u00d7*\u00bd2\u0014?4\u00fe\u00fb\u00f5\u00d3\u00be\u0096\u00a4\u00d5q9\u00ee\u0096\u007fc~a\u008b\u00c1\u00f9\u0083\u0006=\u00a4\u00c6\u0085o\u00bb\u00eea\b\u0001\u00ce\u00bd\u000e\u00cfF\u0090!\u00b4\u0093\u0011\u0014\u00a8k\u008b`\u00ff\u00ac\u00b6i\u0001\u00dd\u00bc\u000bby\u00d8\\\u00e8a\u00a2\u00d9\u00c2\u0084\u0002*>\u00a1\u00d0\u00c9\u00a8\u0014\u00b2\u0087\u00b3\u00101\u00f6\u00bb<k]\u00b8L\u009fu\u00ec\u00ff\u001f\u00edX.\u0010i ;\u00deZM=P\u0086\u0090\u00fa\u00b4s\u009c\\f\u0018\u0097\u00da\u00a8\u00cd\u0006I\u0096m\u00dd\u0007\u00d3\u00a6\u0019\u00e74\u00fe5\u009bWg\u00a1\u00d7\u00dc\u001a";
                            var22_6 = "\u00cfm*\"\u009f1\u00e7T\u00f8\u00f2r_GD\u0095\u00cc@\u0005n\u0084\u00fay\u00e5\u00d4\u00f8C\u00c7ow\u00d6cxXp\u008f\u0001\u00e1\u0003\u00be*\u00e6\u0005T\u00a7\u0080\u00db\u00c7\u00fap\u008e$\n\u00c6\u00cf\u00b5\u00a8\u00dd\u000e\u00cd\u0013\u00b4\u000f\u00ed\u001e\u00db\u008a\u00aeO\u00fe.\u001d\u00eb'\u00ef\u0011\u0090\u00d9\u00f6\u0090\u00e0\u0003\u0010\u007f/z-\u0084\u009a\u009f7\u0093\u0002s\u00cd\u0012Y\u0081\u0018\u0010\u00c3\u00d7w\u0095\u00bc\u00ed\u00ea\u00a5\t\u009b\u00d3\u00a0\u00fc\u00bd\u009b>\u0010'\u00fb\u00d6\u0099b\u0011\u008b)f\u00cf\u00da\u00f8\u0000>\u00f2\u00a7X/\u00c1A\u0098\u009d\u00ed\u008c\u00d6mk/\u008a\u0094\u00feC$\u00fd\u0006\u00f2&\u00e8\u00da\u00ef\u001a\u00eb\u00aa\u0002\u0096Hr\\\u00f5W\u0094\u0090u\u00b8\u009e\u00dd$'\u009e\u00aa\u001f_E\u0087\u00e3\u00b0\u00efo\u009fi\u00a4\u00cf+\u0012\u00aa\b\u00fb\u0082;k\u00e8\u00abI\u0011\u00cfAj\u000061\u008d\u00db\u00e5\u0010\u00b4\u00969\u009a\\r^\u00f3\u00f0\u0016c\u0010\u00e0\u00b6\u008f\u0097\u009c\u0094A\u00b3p\u0098\u00fe\u00d1%/ \u0099\u0010\u00df\u00a0\u00cel\u00e6\u00e8\u00fc!\u00b2[\nL]\u00a8k\u0018@h\u00b3\u0094tr\u00d6\u009fg7\u0081\u001c\u00fc\u0091\u0001\u009c\u0003\u00c0\u0092Mn\u0002\u00d2\u001b\u00e5\u00ae-u\u0017\u00c7\u00c77i\u0084\u00ce\u00e3t!\u009e>\u00d4'\u00e55\u0005\u0091C\u009f\u0092'\u00a9\u00fe\u0017Q\u009f\u00b3U\u00f4\u0004\u00cd\u008f\u00e6\u00e7A\u0004`\u008a.\u0096\u00be>\u00d1;n\u00af\u00f5\u00b9\u0098\u00f8\u0019\u00d7*\u00bd2\u0014?4\u00fe\u00fb\u00f5\u00d3\u00be\u0096\u00a4\u00d5q9\u00ee\u0096\u007fc~a\u008b\u00c1\u00f9\u0083\u0006=\u00a4\u00c6\u0085o\u00bb\u00eea\b\u0001\u00ce\u00bd\u000e\u00cfF\u0090!\u00b4\u0093\u0011\u0014\u00a8k\u008b`\u00ff\u00ac\u00b6i\u0001\u00dd\u00bc\u000bby\u00d8\\\u00e8a\u00a2\u00d9\u00c2\u0084\u0002*>\u00a1\u00d0\u00c9\u00a8\u0014\u00b2\u0087\u00b3\u00101\u00f6\u00bb<k]\u00b8L\u009fu\u00ec\u00ff\u001f\u00edX.\u0010i ;\u00deZM=P\u0086\u0090\u00fa\u00b4s\u009c\\f\u0018\u0097\u00da\u00a8\u00cd\u0006I\u0096m\u00dd\u0007\u00d3\u00a6\u0019\u00e74\u00fe5\u009bWg\u00a1\u00d7\u00dc\u001a".length();
                            var19_7 = 16;
                            var18_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                v3 = ++var18_8;
                                v4 = var20_5.substring(v3, v3 + var19_7);
                                v5 = -1;
                                break block15;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = Freecam.calcString_648(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "fJ\u001c\u00d3V\u0088 ><\u00cc\u0087\u00f7\u00ee\u008fK+uG\u0003fc\u00a6\u0003>y,\u00d7h8\u000e5\u008f\u0010'\u00d1Q\u008c\u009a\r\u00f4:\u00fe\u00a3\u00fc\u008b\u000f\u00fe\u00c0\u0088";
                                var22_6 = "fJ\u001c\u00d3V\u0088 ><\u00cc\u0087\u00f7\u00ee\u008fK+uG\u0003fc\u00a6\u0003>y,\u00d7h8\u000e5\u008f\u0010'\u00d1Q\u008c\u009a\r\u00f4:\u00fe\u00a3\u00fc\u008b\u000f\u00fe\u00c0\u0088".length();
                                var19_7 = 32;
                                var18_8 = -1;
lbl37:
                                // 2 sources

                                while (true) {
                                    v6 = ++var18_8;
                                    v4 = var20_5.substring(v6, v6 + var19_7);
                                    v5 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = Freecam.calcString_648(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var24_9 = var16_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    Freecam.listOfString = var23_3;
                    Freecam.listOfString_1 = new String[15];
                    Freecam.map_1 = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v9 = v9;
                        v9[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[3];
                    var8_13 = 0;
                    var9_14 = "\u0094\u0086\u0093\u0010\u009b\u0016\u0095\u00d1\u00bf\u00d5+'\u0093=V\u0007\u00dbE\u00c7\u008dq\\\u001d}";
                    var10_15 = "\u0094\u0086\u0093\u0010\u009b\u0016\u0095\u00d1\u00bf\u00d5+'\u0093=V\u0007\u00dbE\u00c7\u008dq\\\u001d}".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl76:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[2] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            Freecam.listOfLong = var11_12;
            Freecam.listOfInteger = new Integer[3];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl102:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = 5687447453604091587L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        Freecam.longValue_2 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        Freecam.freecam = null;
        Freecam.listOfString[2] = "*:\u00902\u00a7\u00a5>D";
        Freecam.listOfString[3] = "b\u00a2\u0080=!\u00d8\u0082*";
        Freecam.listOfString[4] = "k\u00fdI\u00b4t3\u00c0+";
        Freecam.listOfString[6] = "\u00c1\u00c8\u008d\u0099% \u00dd\u00dd";
        Freecam.listOfString[10] = "\u00d9\u00c9\u00a6YI\u00f4\u00af\u00d1";
        Freecam.listOfString[11] = "S\u00c7L\u00b5>\u00da\u0099y";
        Freecam.listOfString[12] = "\u0085\u0089\u00fe-<4{d%$\u0084\u00af\u00e8D^\u00a1";
        Freecam.listOfString_2[1] = "java/lang/Void";
        Freecam.listOfString_2[5] = "java/lang/Integer";
        Freecam.listOfString_2[13] = "java/lang/Boolean";
        Freecam.listOfString_2[22] = "java/lang/Double";
        Freecam.listOfString_2[26] = "java/lang/Long";
    }

    @Subscribe
    private void setEventMove(EventMove object) {
        Freecam freecam = object2;
        Object object2 = object;
        object = freecam;
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key object) {
        block2: {
            int n;
            int n2;
            block1: {
                long l = longValue_1 ^ 0x6DCFFF7A4E16L;
                String string = Search.getString();
                Freecam freecam = object2;
                Object object2 = object;
                object = freecam;
                n2 = ((EventMouse$Key)object2).getAction();
                n = 3 & 5;
                if (string == null) break block1;
                if (n2 != n) break block2;
                n2 = ((EventMouse$Key)object2).getButton();
                n = 2 ^ 3;
            }
            if (n2 == n) {
                ((Freecam)object).longValue = System.currentTimeMillis();
            }
        }
    }

    @Subscribe
    private void setEventInteract(EventInteract object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue_1 ^ 0x685E879A6449L;
                String string = Search.getString();
                Freecam freecam = object3;
                Object object3 = object;
                object = freecam;
                object2 = object3;
                if (string == null) break block2;
                Object object4 = object2;
                if (!(((EventInteract)object4).getTargetEntity() instanceof LocalPlayer)) break block3;
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
        }
    }

    public Freecam() {
        long l = longValue_1 ^ 0x566130EE0B83L;
        long cfr_ignored_0 = 0x20314BBB0006A1B0L ^ l;
        long cfr_ignored_1 = 0x7C8660194D015C8FL ^ l;
        super("Freecam", "Control the camera separately from the player", ModuleCategory.RENDER);
        Freecam freecam = this;
        long cfr_ignored_2 = 0x3B1E9C317C0D9CA0L ^ l;
        this.numberSetting = new NumberSetting<Double>("Speed", 1.0, 0.1, 10.0);
        Freecam freecam2 = this;
        long cfr_ignored_3 = 0x3C8721D29050CA25L ^ l;
        long cfr_ignored_4 = 0x5B7687D4961E62B9L ^ l;
        freecam.booleanSetting = new BooleanSetting("Rotate", "Rotates when you try using a block", (3 & 4) != 0);
        Freecam freecam3 = this;
        long cfr_ignored_5 = 0x4AFF578C7D1D842DL ^ l;
        long cfr_ignored_6 = 0x6099FCB86D76F936L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Spectate", "Lets you spectate from any entity's POV", (2 & 5) != 0).onChange(object -> {
            block3: {
                Object object2;
                block2: {
                    long l = longValue_1 ^ 0x53834EB8A63EL;
                    String string = Search.getString();
                    Freecam freecam = object3;
                    Object object3 = object;
                    object2 = object = freecam;
                    if (string == null) break block2;
                    Object object4 = object2;
                    if (((Freecam)object4).class_1297_1 == null) break block3;
                    Object object5 = object;
                    MinecraftUtil minecraftUtil = ((Freecam)object5).minecraftUtil;
                    Minecraft class_3102 = Globals.Minecraft;
                    class_3102.method_1504((Entity)minecraftUtil);
                    object2 = object;
                }
                Object var16_8 = null;
                Object object6 = object2;
                ((Freecam)object6).class_1297_1 = var16_8;
            }
        });
        long cfr_ignored_7 = 0x10A26F0B4BC3D398L ^ l;
        Freecam freecam4 = this;
        Freecam freecam5 = this;
        long cfr_ignored_8 = 0x7FD1154D7A29AAB1L ^ l;
        long cfr_ignored_9 = 0x5262649EB6C4F2D2L ^ l;
        freecam5.bindSetting = new BindSetting("Control", "Temporarily control the player while this key is held", NullKey.INSTANCE);
        Freecam freecam6 = this;
        long cfr_ignored_10 = 0x41DF966F83EEA84AL ^ l;
        freecam5.booleanSetting_1 = new BooleanSetting("DisableOnDmg", 5 >> 3);
        Freecam freecam7 = this;
        long cfr_ignored_11 = 0x50A4D322149ED387L ^ l;
        freecam6.booleanSetting_2 = new BooleanSetting("Debug", 3 >> 2).setHidden((4 ^ 5) != 0);
        Freecam freecam8 = this;
        this.KeyboardInput = new KeyboardInput(Globals.Minecraft.options);
        Freecam freecam9 = this;
        this.clientInputUtil = new ClientInputUtil();
        Object var4_2 = null;
        Freecam freecam10 = this;
        freecam10.Entity = var4_2;
        Object var8_4 = null;
        Freecam freecam11 = this;
        freecam11.class_1297_1 = var8_4;
        Object var12_6 = null;
        Freecam freecam12 = freecam11;
        freecam12.minecraftUtil = var12_6;
        freecam4.longValue = 0L;
        Freecam.freecam = freecam4;
        Setting[] settingArray = new Setting[6];
        settingArray[3 >> 2] = this.numberSetting;
        settingArray[3 & 5] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_3;
        settingArray[3] = this.bindSetting;
        settingArray[4] = this.booleanSetting_1;
        settingArray[5] = this.booleanSetting_2;
        freecam4.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        Freecam freecam = object2;
        Object object2 = object;
        object = freecam;
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue_1 ^ 0x526966DF381EL;
        Freecam freecam = object2;
        Object object2 = object;
        object = freecam;
        ((ToggleableModule)object).toggle();
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue_1 ^ 0xF7AFCA7093DL;
        Freecam freecam = object2;
        Object object2 = object;
        object = freecam;
        ((ToggleableModule)object).toggle();
    }

    @Override
    public void onDisable() {
        ClientLevel NarrationElementOutput;
        long l;
        block4: {
            block5: {
                block3: {
                    Minecraft class_3102;
                    String string;
                    block2: {
                        l = longValue_1 ^ 0x7703B23E3CD7L;
                        string = Search.getString();
                        class_3102 = Globals.Minecraft;
                        if (string == null) break block2;
                        Minecraft MonsterRoomFeature = class_3102;
                        if (MonsterRoomFeature.player == null) break block3;
                        class_3102 = Globals.Minecraft;
                    }
                    Minecraft SaveAllCommand = class_3102;
                    NarrationElementOutput = SaveAllCommand.level;
                    if (string == null) break block4;
                    if (NarrationElementOutput != null) break block5;
                }
                return;
            }
            Freecam freecam = this;
            Entity class_12972 = freecam.Entity;
            Minecraft class_3105 = Globals.Minecraft;
            class_3105.method_1504(class_12972);
            Minecraft SaveOffCommand = Globals.Minecraft;
            NarrationElementOutput = SaveOffCommand.level;
        }
        long cfr_ignored_0 = 0x483E36B6B5DCEA7DL ^ l;
        Entity.class_5529 class_55292 = Entity.class_5529.DISCARDED;
        int n = -42069;
        ClientLevel NarrationSupplier = NarrationElementOutput;
        NarrationSupplier.method_2945(n, class_55292);
        Freecam freecam = this;
        Entity.class_5529 class_55293 = Entity.class_5529.DISCARDED;
        MinecraftUtil minecraftUtil = freecam.minecraftUtil;
        ((Player)minecraftUtil).method_5650(class_55293);
        Object var22_15 = null;
        Freecam freecam2 = freecam;
        freecam2.minecraftUtil = var22_15;
        Minecraft SaveOnCommand = Globals.Minecraft;
        Freecam freecam3 = this;
        KeyboardInput class_7432 = freecam3.KeyboardInput;
        LocalPlayer class_7462 = SaveOnCommand.player;
        class_7462.input = class_7432;
        Object var33_20 = null;
        Freecam freecam4 = freecam3;
        freecam4.class_1297_1 = var33_20;
    }

    @Subscribe
    private void setEventMouseKey_2(EventMouse$Key object) {
        block13: {
            HitResult ItemParticleOption;
            Object object2;
            block12: {
                HitResult KelpBlock;
                String string;
                block11: {
                    block10: {
                        int n;
                        int n2;
                        block9: {
                            long l = longValue_1 ^ 0x66DC4E167B60L;
                            string = Search.getString();
                            Freecam freecam = object2;
                            object2 = object;
                            object = freecam;
                            n2 = ((Boolean)((Freecam)object).booleanSetting_3.getValue()).booleanValue();
                            if (string != null) {
                                if (n2 == 0) {
                                    return;
                                }
                                n2 = ((EventMouse$Key)object2).getButton();
                            }
                            n = 2;
                            if (string == null) break block9;
                            if (n2 != n) break block10;
                            n2 = ((EventMouse$Key)object2).getAction();
                            n = 5 >> 2;
                        }
                        if (n2 == n) break block11;
                    }
                    return;
                }
                ItemParticleOption = KelpBlock = Globals.Minecraft.hitResult;
                if (string == null) break block12;
                if (!(ItemParticleOption instanceof EntityHitResult)) break block13;
                ItemParticleOption = KelpBlock;
            }
            object2 = (EntityHitResult)ItemParticleOption;
            EntityHitResult class_39662 = object2;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            Entity class_12972 = class_39662.method_17782();
            if (!class_12972.equals((Object)class_7462)) {
                Object object3 = object2;
                Entity class_12973 = ((EntityHitResult)object3).method_17782();
                Object object4 = object;
                ((Freecam)object4).class_1297_1 = class_12973;
                Entity class_12974 = class_12973;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                MonsterRoomFeature.method_1504(class_12974);
                return;
            }
        }
        Object object5 = object;
        MinecraftUtil minecraftUtil = ((Freecam)object5).minecraftUtil;
        Minecraft SaveAllCommand = Globals.Minecraft;
        SaveAllCommand.method_1504((Entity)minecraftUtil);
    }

    @Subscribe
    private void setEventEntity(EventEntity object) {
        long l = longValue_1 ^ 0x102F5A276154L;
        String string = Search.getString();
        Freecam freecam = object2;
        Object object2 = object;
        Object object3 = object = freecam;
        if (string != null) {
            if (((IKey)((Freecam)object3).bindSetting.getValue()).isKeyDown()) {
                return;
            }
            ((EventCancellable)object2).setCancelled(5 >> 2);
            object3 = object;
        }
        Object object4 = object3;
        double d = ((EventEntity)object2).getDouble_5();
        double d2 = ((EventEntity)object2).getDouble_4();
        MinecraftUtil minecraftUtil = ((Freecam)object4).minecraftUtil;
        ((Entity)minecraftUtil).method_5872(d2, d);
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block4: {
            block2: {
                int n;
                block3: {
                    long l = longValue_1 ^ 0x7D0BCE656D2CL;
                    String string = Search.getString();
                    Freecam freecam = class_25962;
                    Packet<?> class_25962 = object;
                    object = freecam;
                    if (!((Boolean)((Freecam)object).booleanSetting_1.getValue()).booleanValue()) break block2;
                    class_25962 = class_25962.getPacket();
                    n = class_25962 instanceof ClientboundDamageEventPacket;
                    if (string == null) break block3;
                    if (n == 0) break block2;
                    n = ((ClientboundDamageEventPacket)class_25962).entityId();
                }
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                if (n == ((Entity)class_7462).method_5628()) break block4;
            }
            return;
        }
        ((ToggleableModule)object).toggle();
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventRender2D(EventRender2D object) {
        block8: {
            block7: {
                LocalPlayer class_7462;
                block6: {
                    long l = longValue_1 ^ 0x74C0F6B2B715L;
                    String string = Search.getString();
                    Freecam freecam = object2;
                    Object object2 = object;
                    object = freecam;
                    Minecraft class_3102 = Globals.Minecraft;
                    class_7462 = class_3102.player;
                    if (string == null) break block6;
                    if (class_7462 == null) break block7;
                    Object object3 = object;
                    class_7462 = ((Freecam)object3).class_1297_1;
                }
                if (class_7462 == null) break block8;
            }
            return;
        }
        switch (StringBufferUtil26.CONST_3528[((EventRender2D)object2).getStage().ordinal()]) {
            case 1: {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                Minecraft SaveAllCommand = Globals.Minecraft;
                SaveAllCommand.method_1504((Entity)ChatTypeDecoration);
                return;
            }
            case 2: 
            case 3: {
                Object object4 = object;
                MinecraftUtil minecraftUtil = ((Freecam)object4).minecraftUtil;
                Minecraft class_3105 = Globals.Minecraft;
                class_3105.method_1504((Entity)minecraftUtil);
            }
        }
    }

    @Subscribe
    private void setEventPayload6(EventPayload6 object) {
        long l = longValue_1 ^ 0x404F8E4F4D7EL;
        Freecam freecam = object2;
        Object object2 = object;
        object = freecam;
        ((ToggleableModule)object).toggle();
    }

    @Subscribe
    private void setEventPayload3(EventPayload3 object) {
        long l = longValue_1 ^ 0x6CD600C7B521L;
        Freecam freecam = object2;
        Object object2 = object;
        object = freecam;
        ((EventCancellable)object2).setCancelled(3 >> 1);
    }

    private static IdentifierException calcclass_151_331(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_648(byte[] byArray) {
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

    private static String calcString_649(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4775;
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
            Freecam.listOfString_1[n2] = Freecam.calcString_648(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_858(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Freecam.calcString_649(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_969(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_860(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4067;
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
            Freecam.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_861(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Freecam.calcInt_860(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_970(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_862(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 16;
            case 2 -> 35;
            case 3 -> 45;
            case 4 -> 37;
            case 5 -> 51;
            case 6 -> 31;
            case 7 -> 2;
            case 8 -> 46;
            case 9 -> 21;
            case 10 -> 0;
            case 11 -> 41;
            case 12 -> 28;
            case 13 -> 26;
            case 14 -> 17;
            case 15 -> 58;
            case 16 -> 50;
            case 17 -> 40;
            case 18 -> 13;
            case 19 -> 8;
            case 20 -> 24;
            case 21 -> 27;
            case 22 -> 39;
            case 23 -> 15;
            case 24 -> 62;
            case 25 -> 12;
            case 26 -> 9;
            case 27 -> 48;
            case 28 -> 4;
            case 29 -> 43;
            case 30 -> 23;
            case 31 -> 47;
            case 32 -> 19;
            case 33 -> 59;
            case 34 -> 53;
            case 35 -> 7;
            case 36 -> 38;
            case 37 -> 52;
            case 38 -> 61;
            case 39 -> 63;
            case 40 -> 54;
            case 41 -> 3;
            case 42 -> 55;
            case 43 -> 60;
            case 44 -> 18;
            case 45 -> 22;
            case 46 -> 11;
            case 47 -> 34;
            case 48 -> 57;
            case 49 -> 6;
            case 50 -> 56;
            case 51 -> 20;
            case 52 -> 5;
            case 53 -> 42;
            case 54 -> 44;
            case 55 -> 1;
            case 56 -> 14;
            case 57 -> 30;
            case 58 -> 36;
            case 59 -> 29;
            case 60 -> 25;
            case 61 -> 32;
            case 62 -> 49;
            default -> 33;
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
        Freecam.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_717() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "];,\u0012qLA!.NkXQ\"e_oPW'?\u0012bI[g-YbMG;.\u0012nVV<'Y-m].,PfXP%.ql]G%.";
        objectArray[1] = Void.TYPE;
        Freecam.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "K2h&\u007fyK2\u007fzsvQy\u007fdscV\b/1$&";
        objectArray[3] = "EH6+L\u0005EH!w@\n_\u0003!i@\u001fXrs7\u0018[";
        objectArray[4] = ">(\u0013@ \u0010\"2\u0011\u001c:\u000421Z\r>\f44\u0000@3\u00158t\u0011\u00187\u000b%)Z\r>\f44\u0000@;\u000b!/\u0000@\u0017\u001344\u0000#=\u0010\"?P%7\u001c";
        objectArray[5] = Integer.TYPE;
        Freecam.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "=\u0010\fvhB=\u0010\u001b*dM'[\u001b4dX *Ki5";
        objectArray[7] = "\r_`BX \r_w\u001eT/\u0017\u0014w\u0000T:\u0010e#X\u0003";
        objectArray[8] = "V\u001dH;8\\J\u0007Jg\"HZ\u0004\u0001v%[\\A\\p>]P\u0001H;\u0019LM\u001bF{-";
        objectArray[9] = "$\u001bO#Hw/\u0014^l)y$\u001fZ6";
        objectArray[10] = "!pm`x~=jo<bj-i$-fb+l~`cf>n$\u02d2";
        objectArray[11] = "v\u0002\u0018*#\u0007j\u0018\u001av9\u0013z\u001bQg>\u0000|^\fa%\u0006p\u001e\u0018*\u0013\u001dv\u001c\u001ae?!|\u0004\u000bm?\u0015";
        objectArray[12] = "\u001e\r\f)\u001e\u001b\u0002\u0017\u000eu\u0004\u000f\u0012\u0014Ed\u0000\u0007\u0014\u0011\u001f)\u0005\u0003\u0001\u0013E\u03fd";
        objectArray[13] = Boolean.TYPE;
        Freecam.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "O\u0012l\u0016\\(S\bnJF<C\u000b%[B4E\u000e\u007f\u0016G0P\f%\u0348";
        objectArray[15] = "Tri\u001aJv_}xU7nLzq\u001c";
        objectArray[16] = "\u000f\b8Vy]\u0004\u0007)\u0019\u0015^\n\u0005+V9";
        objectArray[17] = "\u001c\rA)[[\u001c\rVuWT\u0006FVkWA\u00017\u00042\u0007";
        objectArray[18] = "9\u001aJm^#%\u0000H1D75\u0003\u0003 @?3\u0006YmM&?Fj/C47\u0004^";
        objectArray[19] = "Yli\u001e\u0002`Yl~B\u000eoC'~\\\u000ezDV/\u0003V";
        objectArray[20] = "i\u0014U\u0010s=u\u000eWLi)e\r\u001c]m!c\bF\u0010`8oHT[`<s\u0014W\u0010l'b\u0013^[/\u0005i\u0002GRd\u000bg\u0012WYn:\u007f";
        objectArray[21] = ";4\u0010\u001aHT0;\u0001U\"W$7\n\u001e";
        objectArray[22] = Double.TYPE;
        Freecam.listOfString_2[22] = "java/lang/Double";
        objectArray[23] = "\u0013+9D2\u001f\u000f1;\u0018(\u000b\u001f2p\t,\u0003\u00197*D!\u001a\u0015w-\u000f4\u001e\u001579D\u0002\u0003\u0012=\r\u000f4\u001e\u001579";
        objectArray[24] = "\u0010N)y\u001dY\fT+%\u0007M\u001cW`4\u0000^\u001a\u0012-8\u0002A\u001eR*y\nT\u001cY>#\u0006C\u0011O`\u0013\u0006_\u000f]:4\u0007i\u0007_+'\u001bE\u0010R";
        objectArray[25] = "/\u0000az\u001e&/\u0000v&\u0012)5Kv8\u0012<2:&eF";
        objectArray[26] = Long.TYPE;
        Freecam.listOfString_2[26] = "java/lang/Long";
        objectArray[27] = "^2TQlGB(V\rvSR+\u001d\u001cr[T.GQ\u007fBXnU\u001a\u007fFD2VQs]U5_\u001a0\u007f^$F\u0013{";
        objectArray[28] = "TE]{%n}|Aa'2ghQbl#`{W'1%{}[g%n\\lF}+.h2";
        objectArray[29] = "\u0016=M6Pf\n'OjJr\u001a$\u0004{Ma\u001caY}Vg\u0010!M6lf\u0014-Ojqv\r;CvE";
        objectArray[30] = "\u0012\\<\u0003\u007f\u0015\fT&L7\u0015\u0016^>\u000b>\u000eV~%\f\"\u0015\u0015X8";
        objectArray[31] = "\u0014\u0006\u0002;R@\b\u001c\u0000gHT\u0018\u001fKvOG\u001eZ\u0007|NQU\u001f\u0000l\u000e{\u000e\u0018\t^EL";
        objectArray[32] = "Ff\u0011\u0011 zZ|\u0013M:nJ\u007fX\\=}L:\u0013I7a]:\u0005J0|Jf\u001f]7!za\u0014L1}@v\u0013M\u0010nZq";
        objectArray[33] = "\u001a\u0011?\u001d:V\u001a\u0011(A6Y\u0000Z(_6L\u0007+}\u0000c";
        objectArray[34] = "\"\u00132]g'\"\u0013%\u0001k(8X%\u001fk=?)tF3x";
        objectArray[35] = "\u0001R\t\u0010zi\u001dH\u000bL`}\rK@]du\u000bN\u001a\u0010il\u0007\u000e\u001dG{h\u000bM@wZs\u001aA\u001aWgr#A\u0000_oy\u001c";
        objectArray[36] = "\u0005\u0010j[\u0013~\u0005\u0010}\u0007\u001fq\u001f[}\u0019\u001fd\u0018*-LH\"";
        objectArray[37] = "PT^\u0011<8[[O^A-IAM\u001d";
        objectArray[38] = "\u001bYyw#Z\u0007C{+9N\u0017@0:=F\u0011Ejw0_\u001d\u0005{/4A\u0000X074[\u0003Dl2\u007fj\u0002Np-\u0001N\u0017@{-";
        objectArray[39] = " \u0011(\u0006GM \u0011?ZKB:Z?DKW=+n\u001c\u0019";
        objectArray[40] = "\u0000YLh\"q\u001cCN48e\f@\u0005%<m\nE_h1t\u0006\u0005^29h\u001c\u0005y)$e\u001bBD(\u0005p\u0006GX";
        objectArray[41] = "`\u0005";
        objectArray[42] = "\u000f\u001c\u00005u#\u0013\u0006\u0002io7\u0003\u0005Ixk?\u0005\u0000\u00135\u0458";
        objectArray[43] = "\u00049u,<_\u0018#wp&K\b <a\"C\u000e%f,'G\u001b'<\u0156";
        objectArray[44] = "N\u0005\\[\u0016,N\u0005K\u0007\u001a#TNK\u0019\u001a6S?\u001aMCp";
        objectArray[45] = "uH\\1\\(iR^mF<yQ\u0015|A/\u007f\u0014Yv@94Q^f\u0000\u0014Q_B";
        objectArray[46] = "[au/\u0019)G{ws\u0003=Wx<b\u00075Q}f/\n,]=ww\u000e2@`<q\u0007=Mv`/.*Q}fH\u0005(Qasb\u001f";
        objectArray[47] = "v^%#I0jD'\u007fS$zGlnT7|\u0002'{^+m\u00026tK 7i4hU1ZM,n^)uM a^";
        objectArray[48] = "a\u0013(0.sa\u0013?l\"|{X?r\"i|)d/w)";
        objectArray[49] = "Xo;f#WXo,:/XB$,$/MEUy{v";
        objectArray[50] = "$\u001e[\u0006C\u00148\u0004YZY\u0000(\u0007\u0012K^\u0013.BY^T\u000f?BO\\P\u0006.Bo\\P\u0006.";
        objectArray[51] = "-\u0015=\u0006\u0018|1\u000f?Z\u0002h!\ftK\u0006`'\t.\u0006\u000by+I?^\u000fg6\u0014tZ\u000fg&\u0002(\u0006/\u007f'\t.z\u000fg&\u0002(\u001a.";
        objectArray[52] = "P972\u0010fL#5n\nr\\ ~\u007f\u000ezZ%$2\u000b~O'~\u04ac";
        objectArray[53] = "zY";
        objectArray[54] = "60#nl\u0003**!2v\u0017:)j#r\u001f<,0nw\u001b).j\u0010";
        objectArray[55] = "r-?\u0005TGr-(YXHhf(GX]o\u0017z\u001b\b\u0016)";
        objectArray[56] = "V^\u0015+a\rV^\u0002wm\u0002L\u0015\u0002im\u0017KdV18";
        objectArray[57] = "\u001eT5rB\u0002\u001eT\".N\r\u0004\u001f\"0N\u0018\u0003nvh\u001c";
        objectArray[58] = "AA(Iu)][*\u0015o=MXa\u0004k5K];If,G\u001d:\u0013n0]\u001d\f\u000ff({G&\u000bt";
        objectArray[59] = "\tGDb\u0000\n\tGS>\f\u0005\u0013\fS \f\u0010\u0014}\u0001~TTCA\\-\u001e\u00108\u0017\u0005~T";
        objectArray[60] = "y}Q}\u0011\u000eegS!\u000b\u001aud\u00180\u000f\u0012saB}\n\u0016fc\u00186\u0015\u001ex{E}\u0004\u001a{j\u0018\u0384";
        objectArray[61] = "\\&\u007f\u001a\u000e&\u001fgv\u001f`r\r*pC\f@]h*\u0014`,\u0000g)]\u001epY7z$";
        objectArray[62] = "\u0018u\u001cFH(Gw\u0015Uw0LpDX\u001b\u0002\u00183\u001b\u000fMU\u001b3\u0019@\u00054\\7_\u0003w";
        objectArray[63] = "i\u0007H\u0000[F1F\rQ\u0012!>\\\u001f\\\u0006vm\u0001K\u0005W!i\u0007OF\u0012K6P\u000eXR";
        objectArray[64] = ";\u0006\u001emE[\u007f\u000eBitT>,Iu8R:\t$5\u0013R.\u0013\u0018fEXyo";
        objectArray[65] = "GpFmPi\u001b1Yc\r\u0010\u0556MX{\u001es@3Vm\\-~";
        objectArray[66] = "l\f@s%HiMP7\u0014\bkPO!S\u0018\u0002ZT3wH|TBq)vl\f@s%HiMP7\u0014";
        objectArray[67] = "1+k^\u0001G<>$\u0006fJa.EU\u0002XaR%^WZ2k'N\u001eH\f";
        objectArray[68] = "&K=`\u001a#,\rgy~t1V\u007fKG%h\f\u0007'\u001e.oJy{G~<3";
        objectArray[69] = "n-'Z`S2l8T=*\u0273\u00109L.Iin7Zl\u0017W";
        objectArray[70] = "hU~Y?\u0004=\u0001a\u0002\u0003\u0443W[v_`\u0002'\r0Tj";
        objectArray[71] = " \u001cFw\u0000-c\u001b\u0006l1{4\u0004b~Zw4\u0004:qCl!\u0005\u0002sNrhx";
        objectArray[72] = "X\u00030pW\u001c\u001bB9u9H\t\u000f?)Uz^Oot\t-U\u00148%E\u0011\u0006B2r9";
        objectArray[73] = "Hz\u001e@\b;InDHh/\u0015{\u0018J?xJ&C&\u0019.\u0011k\u0002D\u0002+\u000f{";
        objectArray[74] = "\u0015_2HmQ@\u000b-\u0013Q\u04b3*\u000f\u007fKoKL\u0002.Ek";
        objectArray[75] = "3*f\b?\nh'\u007f\u001a]\u001b>,g\u00064\u0017\u0007\"g\u00160qh,d\u0000!M;znW]";
        objectArray[76] = "g=r(\u0002w|8l8|p{.w2\u0010B,c+h|.vc.,\u0002r/3}UE)ihr/\u001e)v hU\u0004qocr3\u000eshR";
        objectArray[77] = "@%>&9&\u0015q!}\u0005\u03d9\u007f.p}z-\u001eit;9";
        objectArray[78] = "mf\u000bv\"o; \u0000|]x4T\u000b|;p?\u001f\u000f|fgo|Sq |R \u0012u>`\"vT~4\u001f";
        objectArray[79] = "\u001fgv\tKn\u000e\u007fz\u001bq\u041bc~t\bJc\b{r\u0007I\u0003";
        objectArray[80] = " ~Klt9/}\\~E#2{qj#32c^n)Xn`]h9d=6W?E ;~\u000bf#*9y:";
        objectArray[81] = "d\u0000\b}ew;WIc%\u001d3[XgqJ`\u0006\r2-\u001dd\u0000\b}ew;WIc%";
        objectArray[82] = "{\u0000=tp}z\u0014g|\u0010i&\u0001;~G>xRb\u0012|j8\u0016$-zv6\u0006";
        objectArray[83] = "|KEX?7uIT\u0001EbwYO])P'\u001f\u0010\nz\u0007|WWB8?~ZI\u000bE\u007f~\\\u001e_#u|[/";
        objectArray[84] = ".lO]<1`\u007fS\\V)ssQ[:\u001b#?\n\fVw~>\bE(+'n[<.(g>TZ$*`\u000f";
        objectArray[85] = "T\u001b=\u0013JJ\u0001O\"Hv\u054bk\u0015}\u0004\u0010\u000f\u0012@)\u001bK";
        objectArray[86] = "/r5\u0006j\\z&*]V\u029f\u0010|=\u00005Z`*{\u000b?";
        objectArray[87] = "Y\"FA p\u0002/_SBuZ'^O\u0005e3rDE)w\u000f!\u0012O~\u000bY\"FA p\u0002/_SB";
        objectArray[88] = "3\te5)N<\u001e!)FI8\u0018\u007f5/JBO~b\u007fW<\u0013'2,.";
        objectArray[89] = "j8,J \u001b)y%OND7%'\u0018\u0019\u0011gqxtw\u0010&r>\u001frG,.9";
        objectArray[90] = "h/P2\u001dB={Oi!\u04beW'\u001a2QZ%qY1\\A";
        objectArray[91] = "\u0012\u0004m/u\u0000^Bh]l^AVw0\u0010AJ@\"8vKHG\u0013";
        objectArray[92] = "5@'\u007f\t\u001bn@87\u0013ab\u001d5!\u000066Bit]a5@'\u007f\t\u001bn@87\u0013";
        objectArray[93] = "\u0000\u001c\u00052\u0011\u0012Z_O:k)\"=bB-#)fZqPQ\u001e\u001c\u00002\u001aY";
        objectArray[94] = "6H~\u0004Fd`\u000eu\u000e9odM^\u0006UxdW\u001eV^sbM\"\u0005\by51!\u001eYwvAwXR}\t";
        objectArray[95] = "V85Qa\u0013G 9C[\u03b6* m\u000e8DG1u\u0002*";
        objectArray[96] = "2,\u0003Fd`t-C\u0012<\f\u00c9\u0014\u0001\u001b;hf}[\u001cgvh";
        objectArray[97] = "VF%]sPP\u0007fCB\u00053\u0011#]0KV\u00027_!)Z\u0002;M LI\u00169\\B";
        objectArray[98] = "b\"Uy\u0003!tz\u000fh`4r9Q~\f\u0006&\u007f\f%[Qg|\u0000wP#t,\t``";
        objectArray[99] = "\b\u0014gC\u0007\u0015T\u0002lZ~\u0010\u0014/dA\u001d\u0010\t\u0004JZ~\tVZm\u0016\f\u001a\u0006Sz&O\u0016\b\u0000\u007f\u001a\u001c@\u0002W\u0003";
        objectArray[100] = "Pb\u0005|\u0000AI&Z~kICahe\u0011ICayj\u0017GRl46T\u001bQoUqP]\u0012\u001d";
        objectArray[101] = "3\u0006\u0001d-\u0014 \u0012\u0003uO\u000f3\u0018\u001e{\b\u001fZB\u0001'0Oc@\u0011n\"q3\u0006\u0001d-\u0014 \u0012\u0003uO";
        objectArray[102] = "'|2\u001a\u0016@'+#\u001fgTq=\u0000\u0012\u001bZ{'IB\u0007\n%87\u001e^ZvA";
        objectArray[103] = "\u001b\u0018?\u000ekFNL UW\u00f7$\u0010tRo\u000eCH5\u0017>G";
        objectArray[104] = "\u0012wmh.JQ6dm@\u0015Ojf:\u0017F\u001f8<Vq\u001cIl~j\"JC;";
        objectArray[105] = "1]#v\u0001A0Iy~aUl\\%|6\u00022\u000b}\u0010]Kb\u000f/!\u001e\nk\n";
        objectArray[106] = ">iS~bRk=L%^\u03c4\u0001b\u001d%!Y`%\u0019cb";
        objectArray[107] = "Z\u0001(\u001b\u000f\u0014\u000fU7@3\u0500e^+\u0014U\u0017\u0014Q+\u0004T";
        objectArray[108] = "mNU\u0011\u0001u*J\u0013Rsy.\f\u0001\n\b\u0014i\u0013Y\u0011M-k\u0003\u0010\u0003s%0\u0016\u0003\u0012Ovf\u001cTn";
        objectArray[109] = "Uc\u001e!\u0001\u001eHj\u00164~\u000e:x\u0003/\f@_k\u0017-\u001d\"Sk\u001b?\u001cG@\u007f\u0019.~";
        objectArray[110] = "\u00020A@\u001c\u0011\u0002gPEm\u0005Tqp^\u0011\u0016^k:\u0018\r[\u0000tDDT\u000bS\r";
        objectArray[111] = ".B`d\u0002B=\u0012is2U;\u00071m^goDn:\u000e0,E6:P\f4\u00184u2";
        objectArray[112] = "=f0#6c&c.3Hd!u59$Vq2eau\u0001v6h!:`12.bHy(pd;.s*wU";
        objectArray[113] = "`0y3\u001e'#qp6p{%=\u007fi\u000b\u0016b\"'rN/`2n`p';'}qLtm-*\r";
        objectArray[114] = "eT`\u0016o\u00077\u0004q\u0011\u0014\u001cjP`\u0004h\u000b}dl\u0003h\u0007aPz\u007fv\u001b8\u00069\u0015{\n<\u0003\u0001\u0007p\u001f6Zg\rr\u0018\u0007";
        objectArray[115] = "+Is\u0012F\u001f~\u001dlIz\u01f9\u0014G{\u0014\u0019\u0019d\u0011=\u001f\u0013";
        objectArray[116] = "\u0010,\u001fe_kEx\u0000>c{/w\u0011{\u001e\"Vz\u000bl\u001d\u0012Eb\u0016~SkHx\u0001}c";
        objectArray[117] = "`ZZ`+PaN\u0000hKO1JXa'}e\u000b\u0006>K\u0010c\u000bGt*WgM\u0004\u0006";
        objectArray[118] = "SB\u001e\u0005RQRVD\r2N\u0002R\u001c\u0004^|V\u0013D_2\u0011P\u0013\u0003\u0011SVTU@cJO\u0016\u001f\u0019\u0005@M\u0011.";
        objectArray[119] = "S\u0006\u0003w\u000b\u0006\u0001\b\t7{:s\u007f=\u000b!`S\u0006\u0003w\u000b\u0006\u0001\b\t7";
        objectArray[120] = "\u0002l\u0019HCtL\u007f\u0005I)l_s\u0007NE^\u000f?X\u0013)gTp\u0004\u0017WiB2Z)GoMlYWIy\u000f2gQMp\u0003j\u0001[Ow2";
        objectArray[121] = "\u001bH\u0007Edw\u000e\t\u0016\u0006Y-\u001f\u0002\u0013\u0015?:>\u0019\f\u0015\u001c'\u0006\u001c\b\u0003Y'^\u001dW\u001b?*\u000f\u0013Sx";
        objectArray[122] = "pQDg\f\t%\u0005[<0\u053aOPV\u007fQ\u001a2\u001eEcP";
        objectArray[123] = "C~'\u0013Z8P> S'\u0518*.4NU5O= LDW";
        objectArray[124] = "|)\u0007\"\u001fG)}\u0018y#\u01f0C'\u000f$@A3qI/J";
        objectArray[125] = "L_6\u0006},\u000f\u001e?\u0003\u0013s\u0011B=TD&A\u0013e8us\u001aM#\b|q\u000b\u0014";
        objectArray[126] = "f9\u001e2bwg-D:\u0002c;8\u00188U4ddDTbn;e\u0015l:l'4";
        objectArray[127] = "\u001b*+/<v\u0018$v-\u0002$\u0004:\u00150k$\u0004F?1y-\u0006&0&=1i";
        objectArray[128] = "5\u0019d%\u000e9)\u00168k|f#[Y<\u0000`2Fd=\u0007\t4\u0019dk\u001e5,Df$|r*V;j\rp3I:[";
        objectArray[129] = "5v?tJ\u0010`\" /v\u02e1\n$**\u0006\u000428.w\f";
        objectArray[130] = "\u0005r\u001c^xXKa\u0000_\u0012@Xm\u0002X~r\b/_\u0007\u0012\u001c\tnXZhG\tq\u0010@\u0012]QhSZtWSob";
        objectArray[131] = "Qo\u000e\u0002H\u0016\u0010k\u000f\u000b^.\u0010)\u000e\u0016X.\u0001)\r\u0002FK\u0012=\u000f\u0013$V\f*^\u0015B\\\u000e-o";
        Object[] objectArray2 = objectArray;
        objectArray[132] = "\tfOqo\u001d\u000b|Ue\n\u0003\t\u0017\u0018`h\u0000\u0002m\u0019t2\b";
    }

    private static Class calcClass_634(long l, long l2) {
        Class<?> clazz = null;
        int n = Freecam.calcInt_862(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Freecam.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1902(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1903(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1904(long l, long l2) {
        int n = Freecam.calcInt_862(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Freecam.calcClass_634(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Freecam.calcClass_634(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Freecam.calcField_1902(clazz3, string2, clazz2)) != null) {
                    Freecam.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Freecam.calcField_1903(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Freecam.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Freecam.calcClass_634(663736127473346L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1902(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1903(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1904(long l, long l2) {
        int n = Freecam.calcInt_862(l, l2);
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
                clazz3 = Freecam.calcClass_634(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Freecam.calcClass_634(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Freecam.calcMethod_1902(clazz, string, clazz2, n2, classArray2)) != null) {
                        Freecam.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Freecam.calcClass_634(663736127473346L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Freecam.calcMethod_1903(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Freecam.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Freecam.calcClass_634(663736127473346L, 0L);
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

    private static MethodHandle calcMethodHandle_634(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f5' || c == 'H' || c == 'i' || c == '\u00f8') {
                field = Freecam.calcField_1904(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Freecam.calcMethod_1904(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_859(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Freecam.calcMethodHandle_634(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_971(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Freecam.class, "calcObject_858", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Freecam.class, "calcInt_861", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Freecam.class, "calcObject_859", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

