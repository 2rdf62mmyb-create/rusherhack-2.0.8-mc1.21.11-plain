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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundPlayerCommandPacketUtil
extends ToggleableModule {
    private boolean boolValue;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        block1: {
            block4: {
                ServerboundPlayerCommandPacket.class_2849 class_28492;
                ServerboundPlayerCommandPacket.class_2849 class_28493;
                block3: {
                    boolean bl;
                    int n;
                    block2: {
                        Packet<?> class_25962;
                        ServerboundPlayerCommandPacketUtil serverboundPlayerCommandPacketUtil;
                        block0: {
                            Packet<?> class_25963;
                            long l = longValue ^ 0x1874E70C614CL;
                            n = VoidUtil8.getInt_78();
                            serverboundPlayerCommandPacketUtil = serverboundPlayerCommandPacketUtil2;
                            class_25962 = class_25963 = eventPacket$Send.getPacket();
                            if (n != 0) break block0;
                            if (!(class_25962 instanceof ServerboundPlayerCommandPacket)) break block1;
                            class_25962 = class_25963;
                        }
                        ServerboundPlayerCommandPacketUtil serverboundPlayerCommandPacketUtil2 = (ServerboundPlayerCommandPacket)class_25962;
                        bl = (Boolean)serverboundPlayerCommandPacketUtil.booleanSetting_1.getValue();
                        if (n != 0) break block2;
                        if (!bl) break block1;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        bl = ((Entity)class_7462).method_5799();
                    }
                    if (bl) break block1;
                    class_28493 = serverboundPlayerCommandPacketUtil2.method_12365();
                    class_28492 = ServerboundPlayerCommandPacket.class_2849.START_SPRINTING;
                    if (n != 0) break block3;
                    if (class_28493 == class_28492) break block4;
                    class_28493 = serverboundPlayerCommandPacketUtil2.method_12365();
                    class_28492 = ServerboundPlayerCommandPacket.class_2849.STOP_SPRINTING;
                }
                if (class_28493 != class_28492) break block1;
            }
            eventPacket$Send.setCancelled((3 & 5) != 0);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate var1_2) {
        block17: {
            block18: {
                block19: {
                    block16: {
                        var2_3 = ServerboundPlayerCommandPacketUtil.longValue ^ 115484905689306L;
                        var4_4 = VoidUtil8.getInt_79();
                        var5_5 = this;
                        v0 = ((Boolean)var5_5.booleanSetting.getValue()).booleanValue();
                        if (var4_4 != 0) {
                            if (v0 == 0) {
                                return;
                            }
                            v0 = ((Boolean)var5_5.booleanSetting_2.getValue()).booleanValue();
                        }
                        if (var4_4 != 0) {
                            if (v0 != 0) {
                                var6_6 = Globals.Minecraft;
                                var10_7 = EquipmentSlot.CHEST;
                                var9_8 = var6_6.player;
                                var14_9 = net.minecraft.world.item.Items.ELYTRA;
                                var13_10 = ((LivingEntity)var9_8).method_6118(var10_7);
                                v0 = (int)var13_10.method_31574(var14_9);
                                if (var4_4 != 0) {
                                    if (v0 != 0) {
                                        return;
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v0 = Globals.Minecraft.options.keyAttack.method_1434();
                            }
                        }
                        if (var4_4 == 0) break block16;
                        if (v0 == 0) ** GOTO lbl-1000
                        v1 = Globals.Minecraft.hitResult;
                        if (var4_4 == 0) ** GOTO lbl28
                        if (v1 != null) {
                            v1 = Globals.Minecraft.hitResult;
lbl28:
                            // 2 sources

                            v0 = v1.method_17783().equals(HitResult.class_240.BLOCK);
                            if (var4_4 != 0) {
                                if (v0 != 0) {
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 4 sources

                        {
                            v0 = var1_2.isOnGround();
                        }
                    }
                    var0_1 = v0;
                    v2 = var5_5;
                    if (var4_4 == 0) break block17;
                    if (!v2.boolValue) break block18;
                    v3 = var0_1;
                    if (var4_4 == 0) break block19;
                    if (v3 == 0) break block18;
                    cfr_temp_0 = PlayerUtils.getFallDistance() - 3.0f;
                    v3 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                }
                if (v3 < 0) {
                    var1_2.setOnGround((boolean)(3 ^ 3));
                }
            }
            v2 = var5_5;
        }
        v2.boolValue = var0_1;
    }

    public ServerboundPlayerCommandPacketUtil() {
        long l = longValue ^ 0x3EEA1C80F91BL;
        long cfr_ignored_0 = 0x51C7AB245878CCB7L ^ l;
        long cfr_ignored_1 = 0x381024DADDEE9EBL ^ l;
        super("AntiHunger", "Reduces hunger loss", ModuleCategory.MISC);
        ServerboundPlayerCommandPacketUtil serverboundPlayerCommandPacketUtil = this;
        long cfr_ignored_2 = 0x6A238EC66ECA293BL ^ l;
        this.booleanSetting_2 = new BooleanSetting("ElytraCheck", 3 >> 2);
        ServerboundPlayerCommandPacketUtil serverboundPlayerCommandPacketUtil2 = this;
        long cfr_ignored_3 = 0x3570B6D326D6222FL ^ l;
        serverboundPlayerCommandPacketUtil.booleanSetting = new BooleanSetting("Ground", (4 ^ 5) != 0);
        ServerboundPlayerCommandPacketUtil serverboundPlayerCommandPacketUtil3 = this;
        long cfr_ignored_4 = 0x7F1B0A8BAC50ADFCL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Sprint", 5 >> 2);
        this.boolValue = 5 >> 3;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.booleanSetting_2;
        settingArray[3 & 5] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_1;
        this.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ServerboundPlayerCommandPacketUtil.longValue = VectorUtil.calcUtil3_2(9214705280635403278L, 6843710301575485872L, MethodHandles.lookup().lookupClass()).calcLong_10(186343795958769L);
                ServerboundPlayerCommandPacketUtil.listOfObject = new Object[71];
                ServerboundPlayerCommandPacketUtil.listOfString_2 = new String[71];
                ServerboundPlayerCommandPacketUtil.doVoid_688();
                ServerboundPlayerCommandPacketUtil.map = new HashMap<K, V>(13);
                var0 = ServerboundPlayerCommandPacketUtil.longValue ^ 54445389142692L;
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
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u00df\u00ea1\u0005\u00bf\u00d5^1\u00939Q\u00d2v\u00b5g\u0096U\u00a2\u001e\u0095\u00bafQ\u0087P\u00e1|.h\u00cb\u00d6\u0084\u009a\u00d3\u0010\u00e9D\u00aa\n\u00ad\u0010C\u00efK\u00b9\u00d5\u0084\u00eeS\u00a4#\u00f1N*\u00c4\u00ca\u00df |!P\u001b\u00cb\u001dc\u00ddz\u001f\u007f,\u00a4c\u00a1\u00a5v\u00d2$\u00c5\b+6\">\u000f\u001b>\u0086!\u00a5\u0089";
                var8_6 = "\u00df\u00ea1\u0005\u00bf\u00d5^1\u00939Q\u00d2v\u00b5g\u0096U\u00a2\u001e\u0095\u00bafQ\u0087P\u00e1|.h\u00cb\u00d6\u0084\u009a\u00d3\u0010\u00e9D\u00aa\n\u00ad\u0010C\u00efK\u00b9\u00d5\u0084\u00eeS\u00a4#\u00f1N*\u00c4\u00ca\u00df |!P\u001b\u00cb\u001dc\u00ddz\u001f\u007f,\u00a4c\u00a1\u00a5v\u00d2$\u00c5\b+6\">\u000f\u001b>\u0086!\u00a5\u0089".length();
                var5_7 = 40;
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
                    var9_3[var7_4++] = ServerboundPlayerCommandPacketUtil.calcString_620(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "aR\u007f\u001a\u00c0\u00ff\u008c%\u00e2\u0011\u00a15I\u00e8\u0001\u00cc\f\u00e4\u00a9\u001a\u00daA\u00a8\u00c4\u0010}a\u00ee -\u00f2\u00b1\u00ce\u00e2\u001ei\u008a<\u0002\u00cf=";
                    var8_6 = "aR\u007f\u001a\u00c0\u00ff\u008c%\u00e2\u0011\u00a15I\u00e8\u0001\u00cc\f\u00e4\u00a9\u001a\u00daA\u00a8\u00c4\u0010}a\u00ee -\u00f2\u00b1\u00ce\u00e2\u001ei\u008a<\u0002\u00cf=".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = ServerboundPlayerCommandPacketUtil.calcString_620(var10_9).intern();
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
        ServerboundPlayerCommandPacketUtil.listOfString = var9_3;
        ServerboundPlayerCommandPacketUtil.listOfString_1 = new String[5];
        ServerboundPlayerCommandPacketUtil.listOfString[4] = "#\u00f4\u00f5\u007f$z\u00f8d";
        ServerboundPlayerCommandPacketUtil.listOfString_2[4] = "java/lang/Integer";
        ServerboundPlayerCommandPacketUtil.listOfString_2[8] = "java/lang/Boolean";
        ServerboundPlayerCommandPacketUtil.listOfString_2[20] = "java/lang/Void";
        ServerboundPlayerCommandPacketUtil.listOfString_2[22] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_319(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_620(byte[] byArray) {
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

    private static String calcString_621(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6A2A;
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
            ServerboundPlayerCommandPacketUtil.listOfString_1[n2] = ServerboundPlayerCommandPacketUtil.calcString_620(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_825(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundPlayerCommandPacketUtil.calcString_621(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_932(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_829(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 4;
            case 2 -> 62;
            case 3 -> 20;
            case 4 -> 60;
            case 5 -> 53;
            case 6 -> 25;
            case 7 -> 31;
            case 8 -> 14;
            case 9 -> 42;
            case 10 -> 35;
            case 11 -> 43;
            case 12 -> 37;
            case 13 -> 56;
            case 14 -> 55;
            case 15 -> 6;
            case 16 -> 7;
            case 17 -> 1;
            case 18 -> 24;
            case 19 -> 63;
            case 20 -> 51;
            case 21 -> 15;
            case 22 -> 22;
            case 23 -> 26;
            case 24 -> 9;
            case 25 -> 12;
            case 26 -> 11;
            case 27 -> 19;
            case 28 -> 38;
            case 29 -> 54;
            case 30 -> 34;
            case 31 -> 18;
            case 32 -> 3;
            case 33 -> 45;
            case 34 -> 28;
            case 35 -> 2;
            case 36 -> 47;
            case 37 -> 46;
            case 38 -> 23;
            case 39 -> 41;
            case 40 -> 58;
            case 41 -> 52;
            case 42 -> 39;
            case 43 -> 17;
            case 44 -> 5;
            case 45 -> 27;
            case 46 -> 8;
            case 47 -> 0;
            case 48 -> 50;
            case 49 -> 36;
            case 50 -> 21;
            case 51 -> 33;
            case 52 -> 10;
            case 53 -> 44;
            case 54 -> 61;
            case 55 -> 29;
            case 56 -> 40;
            case 57 -> 16;
            case 58 -> 32;
            case 59 -> 49;
            case 60 -> 57;
            case 61 -> 59;
            case 62 -> 13;
            default -> 48;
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
        ServerboundPlayerCommandPacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_688() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+GoRNJ+Gx\u000eBE1\fx\u0010BP6},H\u0015";
        objectArray[1] = "]XHX{k]X_\u0004wdG\u0013_\u001awq@b\rE&6";
        objectArray[2] = "8zB\u0018!w8zUD-x\"1UZ-m%@\u0007\u0001u'";
        objectArray[3] = "k!?I\b?w;=\u0015\u0012+g8v\u0004\u0016#a=,I\u0013't?v\u031b";
        objectArray[4] = Integer.TYPE;
        ServerboundPlayerCommandPacketUtil.listOfString_2[4] = "java/lang/Integer";
        objectArray[5] = "('(MW)('?\u0011[&2l?\u000f[35\u001dnP\u0003";
        objectArray[6] = "B;-\u00145HB;:H9GXp:V9R_\u0001k\ta\u0005O28I+~\u001eji";
        objectArray[7] = "x\u0011I\u0011M\u0013x\u0011^MA\u001cbZ^SA\te+\u000e\u000f\u0014";
        objectArray[8] = Boolean.TYPE;
        ServerboundPlayerCommandPacketUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "8QLBD\u00068Q[\u001eH\t\"\u001a[\u0000H\u001c%k\u000b]\u0019";
        objectArray[10] = "Qv04J\"Ml2hP6]oyyW%[*$\u007fL#Wj04k2Jp>t_";
        objectArray[11] = ")\u0016j#Hf\"\u0019{l)h)\u0012\u007f6";
        objectArray[12] = "\u0003os\u0014\u0011\f\u001fuqH\u000b\u0018\u000fv:Y\u000f\u0010\ts`\u0014\n\u0014\u001cq:\u0246";
        objectArray[13] = "n9aK\u001b\br#c\u0017\u0001\u001cb (\u0006\u0006\u000fdeu\u0000\u001d\th%aK+\u0012n'c\u0004\u0007.d?r\f\u0007\u001a";
        objectArray[14] = "?W\u0000\u0004f\u001f?W\u0017Xj\u0010%\u001c\u0017Fj\u0005\"mE\u0012;D";
        objectArray[15] = "\u0001R\u0003k_A\u0001R\u00147SN\u001b\u0019\u0014)S[\u001chFr\u000b\u001a";
        objectArray[16] = "\u00196,<a)\u0005,.`{=\u0015/eq\u007f5\u0013*?<r,\u001fj.dv2\u00027eb\u007f=\u000f!9<V*\u0013*?B\u007f=\u000f!9Gc8\u00170.";
        objectArray[17] = "`Ad;\f\u0003`Asg\u0000\fz\nsy\u0000\u0019}{#$T";
        objectArray[18] = "'v\u000e]~~,y\u001f\u0012\u0012}\"{\u001d]>";
        objectArray[19] = ";$\u000bL6S;$\u001c\u0010:\\!o\u001c\u000e:I&\u001eNWj";
        objectArray[20] = Void.TYPE;
        ServerboundPlayerCommandPacketUtil.listOfString_2[20] = "java/lang/Void";
        objectArray[21] = "PF.6%tL\\,j?`\\_g{;hZZ=66qV\u001a<l>mL\u001a\u0019t6xZF\u001cl>mL";
        objectArray[22] = Float.TYPE;
        ServerboundPlayerCommandPacketUtil.listOfString_2[22] = "java/lang/Float";
        objectArray[23] = "V?X6\f*J%Zj\u0016>Z&\u0011{\u00126\\#K6\u001f/Pcxt\u0011=X!L";
        objectArray[24] = "\u001do_wkB\u0001u]+qV\u0011v\u0016:u^\u0017sLwpZ\u0002q\u0016+|Y\u0016xJw\u0100";
        objectArray[25] = ";\u001cxJ~g0\u0013i\u0005\u0003\u007f#\u0014`L";
        objectArray[26] = ">8\u0015jQ#\"\"\u00176K72!\\'O?4$\u0006jB&8d\u0014!B\"$8\u0017jN95?\u001e!\r\u001b>.\u0007(F\u00150>\u0017#L$(";
        objectArray[27] = "hh2\u0007\u0000Gtr0[\u001aSdq{J\u001e[bt!\u0007\u0013Bn43L\u0013Frh0\u0007\u001f]co9L\\\u007fh~ E\u0017";
        objectArray[28] = "e85M\brL\u0001)W\n.V\u00159TA?Q\u0006?\u0011\u001c9J\u00003Q\brm\u0011.K\u00062YO";
        objectArray[29] = "\u000f\u0004nn\u0002k\u0013\u001el2\u0018\u007f\u0003\u001d'#\u001fl\u0005Xj/\u001ds\u0001\u0018mn\u0000l\u000f\u0015l3\u0003w\u000e\u0011'\u0003\u001fs\r\u0017g$ l\u000f\u0015l3\u0003w\u000e\u0011Z)\u001eu";
        objectArray[30] = "$oF@B5$oQ\u001cN:>$Q\u0002N/9U\u0000V\u001bd";
        objectArray[31] = "\u0015\u0018.\\\u0011b\u0015\u00189\u0000\u001dm\u000fS9\u001e\u001dx\b\"hJH3_\u001e6\u0013\u000fx$ObFE";
        objectArray[32] = "\u001c\u001dQ/cf\u0000\u0007Ssyr\u0010\u0004\u0018b}z\u0016\u0001B/pc\u001aASwt}\u0007\u001c\u0018otg\u0004\u0000Dj?V\u0005\nXuAr\u0010\u0004Su";
        objectArray[33] = "VK\\nalVKK2mcL\u0000K,mvKq\u001au53";
        objectArray[34] = "d#l1^Cx9nmDWh:%|CDn\u007fniIX\u007f\u007f\u007ff\\S%\u0014}zBBH0e|IZg0isI";
        objectArray[35] = "\u000bNj;\u001ah\u0014\n&!bv\u0005N:,\u000eDQ\bau_\u0013\fQ9%\tp\u0005Lc b";
        objectArray[36] = "T8M6Z@\u0005>\u0006WXAG&\u0010;j\u0011\u0004wFW\u0003\u0016U|I%[FE4w";
        objectArray[37] = "\u001f{4AQM\u0011s<Fk\u04c4pc1KS_\u0014<-\u0016Q!\u0010`1\u0010\u0015EO|l\u0012k";
        objectArray[38] = "\nt?[\u0015\u001dIk7T|\u0017Ub#H+@\u000b5{$\u0013\u0007\u000en HB\u0001E";
        objectArray[39] = "\u001d\u0002\u00103\u0006l[F\u0019|=|OCvdYnO?\u0017t^qS\u0002Fd\u0004i\"";
        objectArray[40] = "Ss\f\u0002d\u0001M T\b\u000b;sDz8j\u0012\u000f%^GtAW/";
        objectArray[41] = "Z\u001dy\u0004\u0004\u0004S\u0000#\u0001o\t_\u0013~\u00068^\u0004O*Wo\u0003]\u001dt\u0001\f\n@Gq";
        objectArray[42] = "2\u001ap\u0004iy)\u0015'\u0006U #7x%/&%\u0016rjk{6J \u00183+&\u0002\u001e";
        objectArray[43] = "fEia\u0014\u0006-\u001c}ns\u01a6\\\u0018-3\r\u001d?\\i'\u001fv";
        objectArray[44] = "s\u001b<pkZq\u000b\"p\rQ{\n\u0004rf]{\n\\}4\u000fg\u000fb&tOmv";
        objectArray[45] = "E-Q\u0004E9\r'\r^z4\u001dz\b\t-dE(PeC`AvS\u0006\u000bj\u001d,";
        objectArray[46] = "36/^&B(0qR\u0018A?/rZqM\u0006!rJu+frx\r&Y>\"hE\u0018";
        objectArray[47] = "o!28\u007f7.?|v\u0016>;>l z\fm{1x*[?<t-,!j=v+\u0016el,6yd=<<~G";
        objectArray[48] = "k\u0012R1\u001f9{\u0014J9g8g\u0007P'\u001b/p3\\ \u001b#l\u0007J\\\u0004{m\u0003A-\t<e\u001a11_sh\u0013^=\\/eh";
        objectArray[49] = "\u0014p\u000f2s\tH|\n}\u0016\u001e$}Q<v\u0019Zk\t&)wHvJ x\t^.P\u007f\u0016";
        objectArray[50] = "C9\u001b$c\u0016\u001a8\u0004\"Y\u0011H>4w?\u0001H&\u001bs5j\u001bx\u0011$g\u0018C(\u0001lY\u0007\u001ds\u001de6\u000b\u001e/\u0010\u001e";
        objectArray[51] = "\nz,R8#\u000bet\u000fU6\n\u007f[V1=+bnC<?\fn\u0015Q?\"\u0003m~\u0005?h\u0016\u0003";
        objectArray[52] = "r_\u00181BB1@\u0010>+H-I\u0004\"|\u001fs\u001a]N\u0010B#J] K\u001dwV";
        objectArray[53] = "\u001fBssr,DCyn\u0002{|\u001eui:)\u0018Ai48W\u001c\u001du2|3C\u0001(0\u0002";
        objectArray[54] = "\u0002?y\"\t_S92C\u000b^\u0011!$/9\rTxsCW\tP | \u001f\u0003\fzCz\r\r\u0012(/;\u0013C\\A";
        objectArray[55] = "\u0000Q/_:\u0019\\]*\u0010_\u03930\u0001vJe\u0006\fT(\u0016c";
        objectArray[56] = "v=\u001b\u001cM(=d\u000f\u0013*\u0495L`_NT3/$\u001bZFX";
        objectArray[57] = "w<5`?5,ca|\u0002>!$:in\fuge>9[ph06i*.;+0\u0002";
        objectArray[58] = "=\"\u007f.5tz|f\u007fR m?b&>\u00129\u007f9}R{:-8\u007f #j=pA";
        objectArray[59] = "\f\u0014vk\u001b!RGmmp>QIx?'i\u000b\u001f&SL`Z\u001cw\"\u00123A\u001a";
        objectArray[60] = "'@[JpY<F\u0005FNN%Z\u001fN\t^L\u0000XMt\u000e>X\b]<0'@[JpY<F\u0005FN";
        objectArray[61] = "F\u000ez\u00154\"\u001a\u0002\u007fZQ\u01f1v^#\u0000k=J\u000b}\\m";
        objectArray[62] = "\u001e:<9\u001e\u0004\fob<`\u0004\u0016ii,7ZG?6@\t\u0014\u000fn7:\\\u0015\rh";
        objectArray[63] = "#\u001f\u0003>+@}L\u00188@\\fR\u0000b;1 V\nd1\fqFP|@\u000f%AS82WuQ\u001b\u0006";
        objectArray[64] = ",FsKRupJv\u00047\u03a9\u001c\u0019pW\r5nA GE";
        objectArray[65] = "`v'#UR#i/,<X?`;0k\u000f`<g\\W\u000ea5?lFY<a";
        objectArray[66] = "atMw/[p#\u0010#O\u0005k!\u0016#\u0018R:|LOr\nw#\u0015~5Tnr";
        objectArray[67] = "\u0011\u0002~\u007fS\\\n\r)}o\u001f\u0016\u0014Ww \u001e\u001c\u0015v}oZA\u0006*/\u001d\u0002\u0011\u0016b\u0011\u0002\\J\nk~\u000e_\u0016\u0007\u0010";
        objectArray[68] = "N;\u0019#WDZa\u001a%6JJ\u000bG%NPHo\u0004:F_";
        objectArray[69] = "\u00131\\/61O=Y`S\u0115#a\u0005:i.\u001f4[fo";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "1bo\u0004O-8\u007f5\u0001$ 4lh\u0006swo0<S$*6bb\u0001G#+8g";
    }

    private static Class calcClass_609(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundPlayerCommandPacketUtil.calcInt_829(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundPlayerCommandPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1827(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1828(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1829(long l, long l2) {
        int n = ServerboundPlayerCommandPacketUtil.calcInt_829(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundPlayerCommandPacketUtil.calcClass_609(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundPlayerCommandPacketUtil.calcClass_609(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundPlayerCommandPacketUtil.calcField_1827(clazz3, string2, clazz2)) != null) {
                    ServerboundPlayerCommandPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundPlayerCommandPacketUtil.calcField_1828(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundPlayerCommandPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundPlayerCommandPacketUtil.calcClass_609(785879261379999L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1827(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1828(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1829(long l, long l2) {
        int n = ServerboundPlayerCommandPacketUtil.calcInt_829(l, l2);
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
                clazz3 = ServerboundPlayerCommandPacketUtil.calcClass_609(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundPlayerCommandPacketUtil.calcClass_609(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundPlayerCommandPacketUtil.calcMethod_1827(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundPlayerCommandPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundPlayerCommandPacketUtil.calcClass_609(785879261379999L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundPlayerCommandPacketUtil.calcMethod_1828(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundPlayerCommandPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundPlayerCommandPacketUtil.calcClass_609(785879261379999L, 0L);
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

    private static MethodHandle calcMethodHandle_609(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == 'x' || c == '\u00cd' || c == 'R') {
                field = ServerboundPlayerCommandPacketUtil.calcField_1829(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundPlayerCommandPacketUtil.calcMethod_1829(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_826(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundPlayerCommandPacketUtil.calcMethodHandle_609(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_933(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundPlayerCommandPacketUtil.class, "calcObject_825", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundPlayerCommandPacketUtil.class, "calcObject_826", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

