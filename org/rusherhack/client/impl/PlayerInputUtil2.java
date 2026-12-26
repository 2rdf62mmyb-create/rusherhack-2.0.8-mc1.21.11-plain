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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemFrameItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.ClipContext;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.world.IMixinBucketItem;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.StringBufferUtil20;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerInputUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_2;
    public static PlayerInputUtil2 playerInputUtil2;
    public Item Item;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PlayerInputUtil2() {
        long l = longValue ^ 0x4108F54905F9L;
        PlayerInputUtil2 playerInputUtil2 = this;
        long cfr_ignored_0 = 0x57B878A5787B992EL ^ l;
        long cfr_ignored_1 = 0x1A25F94A5A093347L ^ l;
        super("ForcePlace", "Places a block on blocks where you normally would open a gui by sneaking", ModuleCategory.WORLD);
        PlayerInputUtil2 playerInputUtil22 = this;
        long cfr_ignored_2 = 0x435FCF113E6AD8EAL ^ l;
        long cfr_ignored_3 = 0x57B64A1F8C29D8E9L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Blocks", "Place blocks on containers", (4 ^ 5) != 0);
        PlayerInputUtil2 playerInputUtil23 = this;
        long cfr_ignored_4 = 0x279B9455554F991EL ^ l;
        long cfr_ignored_5 = 0x7F633F5D7A93C615L ^ l;
        playerInputUtil22.booleanSetting_1 = new BooleanSetting("Entities", "Open entity containers", (3 & 4) != 0);
        PlayerInputUtil2 playerInputUtil24 = this;
        long cfr_ignored_6 = 0x3F0CDE4E11F2145EL ^ l;
        long cfr_ignored_7 = 0x45DA11A8723D5280L ^ l;
        playerInputUtil2.booleanSetting = new BooleanSetting("Fireworks", "Spawn fireworks on containers", (2 & 5) != 0);
        PlayerInputUtil2.playerInputUtil2 = playerInputUtil2;
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.booleanSetting_2;
        settingArray[4 ^ 5] = this.booleanSetting_1;
        settingArray[2] = this.booleanSetting;
        playerInputUtil2.registerSettings(settingArray);
    }

    @Subscribe
    public void setEventInteract(EventInteract object) {
        Object object2;
        block3: {
            block4: {
                block2: {
                    long l = longValue ^ 0x26047F4C6156L;
                    String[] stringArray = FastBreak.getStringArray_12();
                    PlayerInputUtil2 playerInputUtil2 = object3;
                    Object object3 = object;
                    object = playerInputUtil2;
                    if (!((Boolean)((PlayerInputUtil2)object).booleanSetting_1.getValue()).booleanValue()) break block2;
                    object2 = object3;
                    if (stringArray == null) break block3;
                    if (((EventInteract)object2).getAction() != EventInteract$Action.ATTACK) break block4;
                }
                return;
            }
            object2 = object3;
        }
        ((EventInteract)object2).setUsingSecondaryAction((4 ^ 5) != 0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean calcBool_36(Item var1_1) {
        var2_2 = PlayerInputUtil2.longValue ^ 92264884549294L;
        var4_3 = FastBreak.getStringArray_12();
        v0 = this;
        this = var1_1 /* !! */ ;
        var1_1 /* !! */  = v0;
        v1 = (Boolean)var1_1 /* !! */ .booleanSetting.getValue();
        if (var4_3 != null) {
            if (v1) {
                v1 = this instanceof FireworkRocketItem;
                if (var4_3 != null) {
                    if (v1) {
                        return (boolean)(3 & 5);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = (Boolean)var1_1 /* !! */ .booleanSetting_2.getValue();
            }
        }
        if (var4_3 != null) {
            if (v1) {
                v1 = this instanceof BlockItem;
                if (var4_3 != null) {
                    if (v1) {
                        return (boolean)(2 ^ 3);
                    }
                    v1 = this instanceof ItemFrameItem;
                }
                if (var4_3 != null) {
                    if (v1) {
                        return (boolean)(3 & 5);
                    }
                    v1 = this instanceof BucketItem;
                }
                if (var4_3 != null) {
                    if (v1) {
                        this = (BucketItem)this;
                        var11_4 = Globals.Minecraft;
                        var5_5 = Globals.Minecraft;
                        var8_8 = var11_4.level;
                        var9_7 = var5_5.player;
                        var10_6 = ((IMixinBucketItem)this).getContent() == Fluids.EMPTY ? ClipContext.class_242.SOURCE_ONLY : ClipContext.class_242.NONE;
                        if (net.minecraft.world.item.Item.method_7872((Level)((Level)var8_8), (Player)((Player)var9_7), (ClipContext.class_242)var10_6).method_17783() != HitResult.class_240.MISS) {
                            return (boolean)(2 ^ 3);
                        }
                        return false;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = false;
            }
        }
        return v1;
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventPacketSend(EventPacket$Send var1_1) {
        var2_2 = PlayerInputUtil2.longValue ^ 42694877685963L;
        var4_3 = FastBreak.getStringArray_12();
        var6_4 = this;
        v0 = this = var1_1.getPacket();
        if (var4_3 != null) {
            if (v0 instanceof ServerboundUseItemOnPacket) {
                v0 = this;
            } else {
                return;
            }
        }
        var5_5 = (ServerboundUseItemOnPacket)v0;
        var7_6 = var6_4;
        if (((PlayerInputUtil2)var7_6).Item == null) {
            var10_7 = Globals.Minecraft;
            var14_8 = var5_5.method_12546();
            var13_9 = var10_7.player;
            var17_10 = ((LivingEntity)var13_9).method_5998(var14_8);
            var21_11 = var17_10.method_7909();
            var20_12 = var6_4;
            ((PlayerInputUtil2)var20_12).Item = var21_11;
        }
        var24_13 = var6_4;
        var28_14 = ((PlayerInputUtil2)var24_13).Item;
        var27_15 = var24_13;
        v1 = ((PlayerInputUtil2)var27_15).calcBool_36(var28_14);
        if (var4_3 != null) {
            if (v1 == 0) {
                var32_16 = null;
                var31_17 = var6_4;
                ((PlayerInputUtil2)var31_17).Item = var32_16;
                return;
            }
            v1 = StringBufferUtil20.CONST_2975[var1_1.getStage().ordinal()];
        }
        switch (v1 ? 1 : 0) {
            case 1: {
                if (RusherHackAPI.getServerState().isPlayerSneaking()) break;
                var35_18 = Globals.Minecraft;
                var38_19 = var35_18.player;
                var41_20 = Globals.Minecraft;
                var44_21 = var41_20.player;
                var48_22 = new ServerboundPlayerInputPacket(new InputBuilder(var44_21.input.keyPresses).shift((boolean)(4 ^ 5)).build());
                var47_23 = var38_19.connection;
                ((ClientCommonPacketListenerImpl)var47_23).method_52787((Packet)var48_22);
                var6_4.boolValue = 3 & 5;
                return;
            }
            case 2: {
                var51_24 = Globals.Minecraft;
                var54_25 = var51_24.player;
                v2 = var54_25.method_5715();
                if (var4_3 == null) ** GOTO lbl56
                if (v2) ** GOTO lbl67
                v3 = var6_4;
                if (var4_3 == null) ** GOTO lbl68
                v2 = v3.boolValue;
lbl56:
                // 2 sources

                if (v2) {
                    var57_26 = Globals.Minecraft;
                    var60_27 = var57_26.player;
                    var63_28 = Globals.Minecraft;
                    var66_29 = var63_28.player;
                    var70_30 = new ServerboundPlayerInputPacket(var66_29.input.keyPresses);
                    var69_31 = var60_27.connection;
                    ((ClientCommonPacketListenerImpl)var69_31).method_52787((Packet)var70_30);
                    var6_4.boolValue = 3 & 4;
                }
lbl67:
                // 4 sources

                v3 = var6_4;
lbl68:
                // 2 sources

                var74_32 = null;
                var73_33 = v3;
                ((PlayerInputUtil2)var73_33).Item = var74_32;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PlayerInputUtil2.longValue = VectorUtil.calcUtil3_2(5365262674125836522L, -3476387193461542412L, MethodHandles.lookup().lookupClass()).calcLong_10(92001038780531L);
                PlayerInputUtil2.listOfObject = new Object[90];
                PlayerInputUtil2.listOfString_2 = new String[90];
                PlayerInputUtil2.doVoid_392();
                PlayerInputUtil2.map = new HashMap<K, V>(13);
                var0 = PlayerInputUtil2.longValue ^ 116724561615842L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "\u00d9\u0006j\u0017U\u00eb9s+>5\u008c\u0088_\u0095z\u00a7r\u00a7\u0083q\u0080\u00c5\u0089\u00fa\u00f4\u00a7\u00d8\f\u00f4\u00f4`\u00abR\u00f1\u00d4\u00b7X\u00a0\u00c7dL \u00f1\u00c5\u00ed\u00c8}0X\u0086\u009b\u00a42\u00c3\u00db&\f\u0080\u0094G\u0086\u00f7\u00e1]\u0011\u00ec\u007f\u00ea\u00d8\u0085\u00cfr\u00c1\r<\u00e8\u00f7\u00b6\u00b1\u0019\u00d4\u00d1o\u00a3x\u00dc/|\u00a4\u00d7\u00c7\u0096xj\u0001q \u0085\u0096\u00de9\u00c7\u00ff\u00d4\u001f\u00d1x\u008b]\u00f0\u00bd\u00f0\u00e9\u00c0\u009f\u00bbAD\u0013\u00b2\u0017\u00e5\u000f\n\u000f>c\u00b5\u00aa\u0018\u0088O\u00ccu\u00de\u0013dw\u009e\u0084\u00b4uA:$\u0085\f\u00a1A\r\u0094\t|\u00cc\u0080\u00b5\u0090\u00c4^-\u00d2\u00d5n\u00a43\u0013w\u00a3\u00b7\u00884\t\u009d~E\u00f1v~\u00f4\u0082\u00e0(\u00d8z\u00bb:\u00a6\u00e9@\u00b0\u001fRb\u009e\t\u00d8\u0093\u0019\u0019\u00d85N:\u00ad\u00b8_U\u00a8\u00b9\u00ca\u00fa\u0080B^\u00d7|{\u00a5;\f\u00a1\u0084\u00ca\u00ff\u00c1\u009e\u00f8\u00d0\u0017\u00a2e\u00e1\u00b5\u0014]]f5t\u0015T\u00fe\u00ccA\u00c9\u00d0r\u00f6\u009f\u007f\u00e9S\u0014\u0090\u009b\u0082\u00faV\u00e9\u00dc_\rZvP\u00cf2\u0098n\u00199\u0017A{\u00e9\u00f3\u00caKQ\u00f5\u00c4/\u0001\u0010\u0092d\u00f8D\u001c!\u00ac\u009f\n\u00d9s\u0096\u00d9-\u00e3z";
                var8_6 = "\u00d9\u0006j\u0017U\u00eb9s+>5\u008c\u0088_\u0095z\u00a7r\u00a7\u0083q\u0080\u00c5\u0089\u00fa\u00f4\u00a7\u00d8\f\u00f4\u00f4`\u00abR\u00f1\u00d4\u00b7X\u00a0\u00c7dL \u00f1\u00c5\u00ed\u00c8}0X\u0086\u009b\u00a42\u00c3\u00db&\f\u0080\u0094G\u0086\u00f7\u00e1]\u0011\u00ec\u007f\u00ea\u00d8\u0085\u00cfr\u00c1\r<\u00e8\u00f7\u00b6\u00b1\u0019\u00d4\u00d1o\u00a3x\u00dc/|\u00a4\u00d7\u00c7\u0096xj\u0001q \u0085\u0096\u00de9\u00c7\u00ff\u00d4\u001f\u00d1x\u008b]\u00f0\u00bd\u00f0\u00e9\u00c0\u009f\u00bbAD\u0013\u00b2\u0017\u00e5\u000f\n\u000f>c\u00b5\u00aa\u0018\u0088O\u00ccu\u00de\u0013dw\u009e\u0084\u00b4uA:$\u0085\f\u00a1A\r\u0094\t|\u00cc\u0080\u00b5\u0090\u00c4^-\u00d2\u00d5n\u00a43\u0013w\u00a3\u00b7\u00884\t\u009d~E\u00f1v~\u00f4\u0082\u00e0(\u00d8z\u00bb:\u00a6\u00e9@\u00b0\u001fRb\u009e\t\u00d8\u0093\u0019\u0019\u00d85N:\u00ad\u00b8_U\u00a8\u00b9\u00ca\u00fa\u0080B^\u00d7|{\u00a5;\f\u00a1\u0084\u00ca\u00ff\u00c1\u009e\u00f8\u00d0\u0017\u00a2e\u00e1\u00b5\u0014]]f5t\u0015T\u00fe\u00ccA\u00c9\u00d0r\u00f6\u009f\u007f\u00e9S\u0014\u0090\u009b\u0082\u00faV\u00e9\u00dc_\rZvP\u00cf2\u0098n\u00199\u0017A{\u00e9\u00f3\u00caKQ\u00f5\u00c4/\u0001\u0010\u0092d\u00f8D\u001c!\u00ac\u009f\n\u00d9s\u0096\u00d9-\u00e3z".length();
                var5_7 = 48;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = PlayerInputUtil2.calcString_255(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0016P\u0093;\u0011\u001dT\u00d5\u00b7\u00c3LL\u00ea\u00142\u00bdFt\u00ea\u0087\u00bf/\"\\O8\u00e4\u009c\n\u0016\u0080\u0016\u00f4VS\u00c9\u00ebc\u00df( \u009f{\u001e\u00b1W\u0016\u00a0\u00d1\u00cd\u0018\u00ebq\u00b1\u00a8\u00f4\u001d\u0088N\u00f2\u00a0|\u0015\u00db\u00c8R\u0015\u00ef\u00ea1\u0089\u0011\u00b6";
                    var8_6 = "\u0016P\u0093;\u0011\u001dT\u00d5\u00b7\u00c3LL\u00ea\u00142\u00bdFt\u00ea\u0087\u00bf/\"\\O8\u00e4\u009c\n\u0016\u0080\u0016\u00f4VS\u00c9\u00ebc\u00df( \u009f{\u001e\u00b1W\u0016\u00a0\u00d1\u00cd\u0018\u00ebq\u00b1\u00a8\u00f4\u001d\u0088N\u00f2\u00a0|\u0015\u00db\u00c8R\u0015\u00ef\u00ea1\u0089\u0011\u00b6".length();
                    var5_7 = 40;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = PlayerInputUtil2.calcString_255(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        PlayerInputUtil2.listOfString = var9_3;
        PlayerInputUtil2.listOfString_1 = new String[8];
        PlayerInputUtil2.listOfString_2[2] = "java/lang/Void";
        PlayerInputUtil2.listOfString_2[10] = "java/lang/Boolean";
        PlayerInputUtil2.listOfString_2[18] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_183(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_255(byte[] byArray) {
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

    private static String calcString_256(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7AF3;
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
            PlayerInputUtil2.listOfString_1[n2] = PlayerInputUtil2.calcString_255(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_436(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerInputUtil2.calcString_256(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_467(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_416(long l, long l2) {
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
            case 1 -> 28;
            case 2 -> 25;
            case 3 -> 14;
            case 4 -> 34;
            case 5 -> 20;
            case 6 -> 21;
            case 7 -> 35;
            case 8 -> 16;
            case 9 -> 42;
            case 10 -> 33;
            case 11 -> 27;
            case 12 -> 53;
            case 13 -> 46;
            case 14 -> 17;
            case 15 -> 41;
            case 16 -> 24;
            case 17 -> 43;
            case 18 -> 6;
            case 19 -> 13;
            case 20 -> 57;
            case 21 -> 0;
            case 22 -> 63;
            case 23 -> 49;
            case 24 -> 48;
            case 25 -> 18;
            case 26 -> 12;
            case 27 -> 4;
            case 28 -> 54;
            case 29 -> 10;
            case 30 -> 5;
            case 31 -> 19;
            case 32 -> 45;
            case 33 -> 37;
            case 34 -> 39;
            case 35 -> 3;
            case 36 -> 62;
            case 37 -> 32;
            case 38 -> 56;
            case 39 -> 47;
            case 40 -> 61;
            case 41 -> 60;
            case 42 -> 40;
            case 43 -> 55;
            case 44 -> 1;
            case 45 -> 58;
            case 46 -> 9;
            case 47 -> 8;
            case 48 -> 52;
            case 49 -> 31;
            case 50 -> 51;
            case 51 -> 50;
            case 52 -> 2;
            case 53 -> 44;
            case 54 -> 36;
            case 55 -> 30;
            case 56 -> 15;
            case 57 -> 11;
            case 58 -> 29;
            case 59 -> 22;
            case 60 -> 23;
            case 61 -> 59;
            case 62 -> 38;
            default -> 26;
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
        PlayerInputUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_392() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "THC`C6THT<O9N\u0003T\"O,Ir\u0001}\u001a";
        objectArray[1] = "uT<V\f2uT+\n\u0000=o\u001f+\u0014\u0000(hnzMXm";
        objectArray[2] = Void.TYPE;
        PlayerInputUtil2.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "tqs\u0012<\thkqN&\u001dxh:_\"\u0015~m`\u0012'\u0011ko:\u01ac";
        objectArray[4] = ",(<\u0013OHY\b7\u001c^\u0007$\u0010$\u001bWNL";
        objectArray[5] = "\u0016XMOT]\u0016XZ\u0013XR\f\u0013Z\rXG\u000bb\u000eU\u000f";
        objectArray[6] = "J\u001fk\u001bT\u001dJ\u001f|GX\u0012PT|YX\u0007W%.\u0007\u000fL";
        objectArray[7] = "\u0010??\\TT\u0010?(\u0000X[\nt(\u001eXN\r\u0005zE\u0000\u0004";
        objectArray[8] = "\u0018\u0001hMh%\u0004\u001bj\u0011r1\u0014\u0018!\u0000v9\u0012\u001d{Ms=\u0007\u001f!\u0092";
        objectArray[9] = "b\u0012)\u0019_xb\u0012>ESwxY>[Sb\u007f(l\u0000\u000b#";
        objectArray[10] = Boolean.TYPE;
        PlayerInputUtil2.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "xHso\u0011[dRq3\u000bOtQ:\"\f\\r\u0014q7\u0006@c\u0014`8\u0013K9\u007fb$\rZ";
        objectArray[12] = "|XM)>\u000e`BOu$\u001apA\u0004d#\tv\u0004Oq)\u0015g\u0004Ys-\u001cv\u0004ys-\u001cv";
        objectArray[13] = "pN&7\u0019UpN1k\u0015Zj\u00051u\u0015Omte-@";
        objectArray[14] = "+}\u000f\t=\"+}\u0018U1-16\u0018K186GJ\u0017asp";
        objectArray[15] = "$\u001b!Uw\f$\u001b6\t{\u0003>P6\u0017{\u00169!fJ*";
        objectArray[16] = "\u0002yj3qO\u0002y}o}@\u00182}q}U\u001fC,%$\u0013";
        objectArray[17] = "$\f\u0003|k]8\u0016\u0001 qI(\u0015J1uA.\u0010\u0010|xX\"P\u0017+j\\.\u0013J\u001bJM9\b\u0001 J\\*\n\u0001";
        objectArray[18] = Integer.TYPE;
        PlayerInputUtil2.listOfString_2[18] = "java/lang/Integer";
        objectArray[19] = "\r0,_\u007f(\u0011*.\u0003e<\u0001)e\u0012a4\u0007,?_l-\u000bl.\u0007h3\u00161e\u001fh)\u0015-9\u001a#\u0018\u0014'%\u0005]<\u0001).\u0005";
        objectArray[20] = "\u0006\u0014\rQ\u001c\u000b\u001a\u000e\u000f\r\u0006\u001f\n\rD\u001c\u0002\u0017\f\b\u001eQ\u000f\u000e\u0000H\u001f\u000b\u0007\u0012\u001aH#\u0011\u001e\u000b\u001d$\u001f\u0016\u0002\u001a\f\u0014";
        objectArray[21] = "1]#D\t2-G!\u0018\u0013&=Dj\t\u0017.;A0D\u0012*.Cj\u0385";
        objectArray[22] = "`D";
        objectArray[23] = "\u001bXe\u00024=\u001bXr^82\u0001\u0013r@8'\u0006b \u0019h";
        objectArray[24] = "4\u0019p\u0013\u001e-(\u0003rO\u000498\u00009^\u00001>\u0005c\u0013\r(2EPQ\u0003::\u0007d";
        objectArray[25] = "O\f1\f:\u001bS\u00163P \u000fC\u0015xA$\u0007E\u0010\"\f)\u001eIP\u0004W;\u0006E\f\u001eC+\u0005a.\u001f";
        objectArray[26] = "]%`;G\rA?bg]\u0019Q<)vY\u0011W9s;T\b[yra\\\u0014Ayhw_\u001dQ#t;e\u0014S.bg|\u0016B\"s";
        objectArray[27] = "5^|\u001d?a>QmRBy-Vd\u001b";
        objectArray[28] = "6s\n$\u0003q=|\u001bkor3~\u0019$C";
        objectArray[29] = "5>=\u0015\u000b\u000f)$?I\u0011\u001b9'tX\u0016\b?b)^\r\u000e3\"=\u0015;\u00155 ?Z\u0017)?8.R\u0017\u001d";
        objectArray[30] = "WA\u001dd\u001a\u0011K[\u001f8\u0000\u0005[XT)\u0004\r]]\u000ed\t\u0014Q\u001d\u001c/\t\u0010MA\u001fd\u0005\u000b\\F\u0016/F)WW\u000f&\r'YG\u001f-\u0007\u0016A";
        objectArray[31] = "v\">\u0001yKj8<]c_z;wLgW|>-\u0001jNp~?JjJl\"<\u0001fQ}%5J%sv4,Cn";
        objectArray[32] = "bfAG^1K_]]\\mQKM^\u0017|VXK\u001bJzM^G[^1jOZAPq^\u0011";
        objectArray[33] = "hN\u0019j@\ntT\u001b6Z\u001edWP'^\u0016bR\njS\u000fn\u0012\u001b2W\u0011sOP4^\u001e~Y\fjw\tbR\n\r\\\u000bbN\u001f'F[F_\n-]\u0011";
        objectArray[34] = "r},\u0001.lng.]4x~deL3kx!8J(mta,\u0001\u000f|i{\"A;";
        objectArray[35] = "p\u0013aENb{\u001cp\n/lp\u0017tP";
        objectArray[36] = "=d&5@\u001d!~$iZ\t1}ox^\u00017x55S\u0018;8$mW\u0006&eok^\t+s35w\u001e7x5R\\\u001c7d xF";
        objectArray[37] = "\u000b4}@\u001f\f\u0017.\u007f\u001c\u0005\u0018\u0007-4\r\u0001\u0010\u0001(n@\f\t\rh{\r\u000e\u001c\u00175u\u001c\u001eW\u0013)h\u0002\tW-\u000bs\u0016\u0004\u0017&3y\u0005\b\r-2\u007f\u0003";
        objectArray[38] = "p]3-M$p]$qA+j\u0016$oA>mgt5\u0011|";
        objectArray[39] = "W[ 6\u0019+W[7j\u0015$M\u00107t\u00151Jag!A{\u001d]8y\u00071f\f`*";
        objectArray[40] = "#qAS{j#qV\u000fwe9:V\u0011wp>K\u0006D 6";
        objectArray[41] = "\u0016<?\u0018L8\u0016<(D@7\fw(Z@\"\u000b\u0006y\u0005\u0018u\u001b5*ER\u000eJm{";
        objectArray[42] = " h(\u001e\u001f= h?B\u00132:#?\\\u0013'=Rj\u0003J";
        objectArray[43] = "\u001d0\u000e,Wd\u001d0\u0019p[k\u0007{\u0019n[~\u0000\nK;\t:";
        objectArray[44] = "-lI-\u0003]-l^q\u000fR7'^o\u000fG0V\f5[\u0003";
        objectArray[45] = "xH\u007fGCLxHh\u001bOCb\u0003h\u0005OVer8_\u001f\u0017";
        objectArray[46] = "\b\u001866V~\u0011\u0018n}jz\u001d\u0016\u001bj\fi\u001d\f,\r\u0013eO\nim\u0011u\u0014QP";
        objectArray[47] = "\u00071%)B%L5n/09\u001c7:{gnFfn\u0017J<\u0006d,e\u00018Mb";
        objectArray[48] = ":>Ec\fO?oC?hAl#]c\u0004s<n\f4h\u0018{eAa\u0016Jc/D\u0004U\u0014{`\u0002>\u0007\u001f>$=";
        objectArray[49] = "E0!~TZ\u0000f*vnNS|!v\u0002|\u0007?~!U+Eg9h\u0010LOc.~n";
        objectArray[50] = "`LNk\u0015-yFXun{hE@k9,6\u0012\u0018\u0007UtqO@lP%w\u0013";
        objectArray[51] = "S3$\u001e\u0002K\u000fhsI;\u00192c4MDMVf?_X5Sy,QCQVr>M;";
        objectArray[52] = "p\u0000WFnm'\u0002\u000eQ\u0013ozDhHw}z8QKz=n\u0005_M||\u0017";
        objectArray[53] = "Yw@\".$\u0012s\u000b$\\8Bq_p\u000bo\u0018 \u0006\u001c&=X\"Inm9\u0013$";
        objectArray[54] = "\u0000\u0013Z,\u0007}X\u0012\u001ai?\u055e=\u000f\u0004`Yn\u0005]\u001d.@";
        objectArray[55] = ",\u001c.Ez\u0007x\u001fo\u001b\u001dZ<-0HlV=.2LtX&\u0013;!\"\u0006(L1M{]z\u0015T";
        objectArray[56] = "\u0019>V\u001bvo\f7E\u001cK<\u0018,bL 0\u0018,:\u001c{5\u001f2FC$8\u0005P";
        objectArray[57] = "]Ip.\rhDCf0v>U@~.!i\n\u001d%B\n6]\\&)\nlIQ";
        objectArray[58] = "-\u001f\u0007XV6+\t\u0006Qm7(\b\bY\u0004;\u0011\u0006\bI\u0000]pR\u0003\r\b1)\tQTm";
        objectArray[59] = "&`%aFV~ae$~\u03d7\u001b!e$\u0014\u0001dnt`E";
        objectArray[60] = "c1xQCo=~%U)ukc(MUb|W$JUn`c26Lme=(JGmmbI\f\u0013`<u-Q\u0014by\f";
        objectArray[61] = "8Q5N\u0011\u001e2U\"Xo\u0017\"[)[8@x\rv7\u0014\u001e;O3P\u001e\u001a,Y";
        objectArray[62] = "\u000f\u001cq?\u001e\u0017_\u0012~5~\u01abb\u0016'c\u0001\u0010\u0006\u0000$iA";
        objectArray[63] = "q\u0003n\n&StRhVB]'\u001ev\n.ow]/PB\u0007w\r/\b.^,_vm";
        objectArray[64] = "\u0002\u0015\u000bMo~Z\u0014K\bW\u0254?\tU\u00011m\u0007[LO(";
        objectArray[65] = "QG/~S\u0019\tFo;k\u00b5l\u0005k8\u0016K\u0006]jxS";
        objectArray[66] = "?K:X\u0017qzYm\u000b|$ J9\n+s|\u0016eX|31\u0018=_\u001c1!Cf";
        objectArray[67] = "0?M.Syb4\bjl&`sWv\u0000\u00142>\u000f l}v7],\u00132gs\f\u0011";
        objectArray[68] = "\t4\u0016\u001e<o^)Mq!\u007fE.H\u001d\u0013/\u0003q\u001fND+\t(E\u00138tV%_q~(VtV\u0015#/T1/";
        objectArray[69] = "\u0001\u001a\u001cR]p\u0014\u0012\u000e\r%H87;&f\u0001\u0001\u001a\u001cR]p\u0014\u0012\u000e\r";
        objectArray[70] = "#C)N~\u001dkW8P\u001c\u02d9\u0019\u0016d\u001f\u007f\u0001bR*\u001bca";
        objectArray[71] = "\u0014g\u001c_XULf\\\u001a`\u01c2)&\\\u001a\n\u0002ViM^[?\u0016%H\u001b\u0005SO~\u001aB`";
        objectArray[72] = "\u001d\u000bsIny_\u0015k\u0013\u0012dO\u0005BV{dOy)@t4SEfI+v\"";
        objectArray[73] = "\\1r\u0005E\b\u001c5f\f?^\f<kPh\rQh2\u0001?\u0001\u0010+jY\u0000TQ7n";
        objectArray[74] = ".%\u001bPa\u0004 *\u001c\u0004\u000fX)0\u0004]cj}vY\u00061=x6^FjC*.\u0014C\u000f";
        objectArray[75] = "Me \u0012\u0011JKs!\u001b*_Fq6\u0013mO/*v\u0011\u0013DCs-CJ!Me \u0012\u0011JKs!\u001b*";
        objectArray[76] = "\u001f0xch9^vkd\t1\nwMju?\u0000m\u0004dx0Xsuqp\"\u0007\u000b";
        objectArray[77] = "I~=\u007f:[\u0011\u007f}:\u0002\u018ft>;m;T\u0018g`?b";
        objectArray[78] = "\u0012\u001a\nC/V]\u0013U\u0001^\rX\u001c\r\u001a7\u000e\"\u001b\u0017M$QO\u001b\b\u0018nj";
        objectArray[79] = "g)\r\u007f:vbx\u000b#^s=%\u0011t\t&mqN\u0018o}!q\u000f /y5x";
        objectArray[80] = "HLBYPYM\u001dD\u00054\\\u0012@^Rc\tB\u0011\u0006>\u0004HJBBCSU\u0011";
        objectArray[81] = "w\rd\t\u000f\u001e-Kz\fu8S+B<u\u0004h\u0013\u007f\n\f^.\rz";
        objectArray[82] = "OG^\u0010\u0005\u001cC\u0011\u0006T8\b_O^F8S_T_O\u0007\u0006\u001eH[*";
        objectArray[83] = "pjF~\u0007k(k\u0006;?\u0224Mv\u00182Yxu$\u0001|@";
        objectArray[84] = "ai`\u0014\u001fQ.x$E\"K2n8\u0019Ny`\"gD\"So~5GN\u0013;-%~_W3vc\u0006@\u0017dyX\u0004IUa`*OM\u001eg\u0012#NBAecf\u0018II_";
        objectArray[85] = "T$\u000e\u0001\u001fm\f%ND'ni5DC_;\u0012dNCL\u0007\u0007*\n\u0004\u001b|V \n\u0017'";
        objectArray[86] = "*\u00143L_D=\u001d$\u0019<K.o?\u0014VB>W&\u001e@\\";
        objectArray[87] = "/b\u0002\u0012\u0002c>#\rXm4\"n'O\u0017%\"h'^\u0004'\"\u0012\u0017K\u0017?(.CHVaO";
        objectArray[88] = "\u0002\u001f\n\u000b2&\u000eIRO\u000f#\u000f\u0017\u0000M\u000fgR\u0019WTc>\tK\u000e1b1\u000bLSOngS\bn";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "C\u0013Ne\u0012l\u0002U]bspVTo|\u0012mTs_l\u0014mWAHv:`GIUas4\u0006G\u000bb\u001fm]\u0015R\u0007I1T\u0012Kc\u00146VW2";
    }

    private static Class calcClass_349(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerInputUtil2.calcInt_416(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerInputUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1047(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1048(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1049(long l, long l2) {
        int n = PlayerInputUtil2.calcInt_416(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInputUtil2.calcClass_349(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInputUtil2.calcClass_349(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInputUtil2.calcField_1047(clazz3, string2, clazz2)) != null) {
                    PlayerInputUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInputUtil2.calcField_1048(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInputUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInputUtil2.calcClass_349(2469267275579309L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1047(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1048(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1049(long l, long l2) {
        int n = PlayerInputUtil2.calcInt_416(l, l2);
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
                clazz3 = PlayerInputUtil2.calcClass_349(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInputUtil2.calcClass_349(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInputUtil2.calcMethod_1047(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInputUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInputUtil2.calcClass_349(2469267275579309L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInputUtil2.calcMethod_1048(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInputUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInputUtil2.calcClass_349(2469267275579309L, 0L);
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

    private static MethodHandle calcMethodHandle_349(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == 'P' || c == '\u00f4' || c == 'B') {
                field = PlayerInputUtil2.calcField_1049(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerInputUtil2.calcMethod_1049(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_437(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerInputUtil2.calcMethodHandle_349(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_468(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInputUtil2.class, "calcObject_436", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerInputUtil2.class, "calcObject_437", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

