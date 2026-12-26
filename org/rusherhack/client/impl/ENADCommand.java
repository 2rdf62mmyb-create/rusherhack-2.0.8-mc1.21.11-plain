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
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ENADCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ENADCommand() {
        long l = longValue ^ 0x546E1DE00EFL;
        ENADCommand eNADCommand = this;
        long cfr_ignored_0 = 0x3B8D03E9CF5E6BBCL ^ l;
        long cfr_ignored_1 = 0x2391CA9039EED6AEL ^ l;
        super("hclip", "Teleport horizontally");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x6321C6817ED41F8FL ^ l;
        stringArray[5 >> 3] = "horizontaltp";
        long cfr_ignored_3 = 0x7D16899CD0E45D7BL ^ l;
        stringArray[5 >> 2] = "horizontalclip";
        long cfr_ignored_4 = 0x4DD4A3D1999223FDL ^ l;
        stringArray[2] = "horizontal";
        eNADCommand.addAliases(stringArray);
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"distance"})
    public String calcString_503(double d) {
        long l;
        block23: {
            block22: {
                String string;
                block21: {
                    int n;
                    LocalPlayer class_7462;
                    LocalPlayer ChatTypeDecoration;
                    block17: {
                        block18: {
                            block16: {
                                Minecraft class_3102;
                                block15: {
                                    l = longValue ^ 0x47E083447E43L;
                                    string = yawCommand.getString();
                                    ENADCommand eNADCommand = eNADCommand;
                                    class_3102 = Globals.Minecraft;
                                    if (string == null) break block15;
                                    Minecraft MonsterRoomFeature = class_3102;
                                    if (MonsterRoomFeature.level == null) break block16;
                                    class_3102 = Globals.Minecraft;
                                }
                                Minecraft SaveAllCommand = class_3102;
                                ChatTypeDecoration = SaveAllCommand.player;
                                if (string == null) break block17;
                                if (ChatTypeDecoration != null) break block18;
                            }
                            long cfr_ignored_0 = 0x6C9F0827E1FF22CAL ^ l;
                            throw new ValidationException("You must be in-game to use this command.");
                        }
                        Minecraft class_3105 = Globals.Minecraft;
                        LocalPlayer class_7464 = class_3105.player;
                        ChatTypeDecoration = ((Entity)class_7464).method_5854();
                    }
                    int n2 = ChatTypeDecoration != null ? 3 & 5 : 0;
                    if (n2 != 0) {
                        Minecraft SaveOffCommand = Globals.Minecraft;
                        LocalPlayer class_7465 = SaveOffCommand.player;
                        class_7462 = ((Entity)class_7465).method_5854();
                    } else {
                        Minecraft SaveOnCommand = Globals.Minecraft;
                        class_7462 = SaveOnCommand.player;
                    }
                    ENADCommand eNADCommand = class_7462;
                    int n3 = n2;
                    if (string != null) {
                        if (n3 != 0) {
                            long cfr_ignored_1 = 0x11F1823A237094AEL ^ l;
                            n3 = 20;
                        } else {
                            long cfr_ignored_2 = 0x4837ED7A7938FD2CL ^ l;
                            n3 = 10;
                        }
                    }
                    int n4 = n3;
                    n4 = (int)Math.ceil(Math.abs(d / (double)n4));
                    int n5 = n = 3 ^ 3;
                    while (true) {
                        block20: {
                            block19: {
                                if (n5 >= n4 - (3 >> 1)) break;
                                if (n2 == 0) break block19;
                                Minecraft NetherFortressStructure = Globals.Minecraft;
                                LocalPlayer class_7466 = NetherFortressStructure.player;
                                ENADCommand eNADCommand2 = eNADCommand;
                                ENADCommand eNADCommand3 = eNADCommand;
                                ENADCommand eNADCommand4 = eNADCommand;
                                ENADCommand eNADCommand5 = eNADCommand;
                                ServerboundMoveVehiclePacket class_28332 = new ServerboundMoveVehiclePacket(((Entity)eNADCommand2).method_73189(), ((Entity)eNADCommand3).method_36454(), ((Entity)eNADCommand4).method_36455(), ((Entity)eNADCommand5).method_24828());
                                ClientPacketListener TrapezoidHeight = class_7466.connection;
                                ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28332);
                                if (string != null) break block20;
                                Setting.setBool_49(!Setting.isEnabled_2549());
                            }
                            Minecraft class_3109 = Globals.Minecraft;
                            LocalPlayer class_7467 = class_3109.player;
                            Minecraft class_31010 = Globals.Minecraft;
                            LocalPlayer class_7468 = class_31010.player;
                            ServerboundMovePlayerPacket.class_5911 class_59112 = new ServerboundMovePlayerPacket.class_5911((4 ^ 5) != 0, ((Entity)class_7468).horizontalCollision);
                            ClientPacketListener VeryBiasedToBottomHeight = class_7467.connection;
                            ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_59112);
                        }
                        n5 = ++n;
                    }
                    Minecraft class_31011 = Globals.Minecraft;
                    LocalPlayer class_74610 = class_31011.player;
                    double d2 = Math.toRadians(-((Entity)class_74610).method_36454());
                    if (string == null) break block21;
                    ENADCommand eNADCommand6 = eNADCommand;
                    ENADCommand eNADCommand7 = eNADCommand;
                    ENADCommand eNADCommand8 = eNADCommand;
                    double d3 = ((Entity)eNADCommand8).method_23321() + Math.cos(d2) * d;
                    double d4 = ((Entity)eNADCommand7).method_23318();
                    double d5 = ((Entity)eNADCommand6).method_23317() + Math.sin(d2) * d;
                    ENADCommand eNADCommand9 = eNADCommand7;
                    ((Entity)eNADCommand9).method_5814(d5, d4, d3);
                    if (n2 == 0) break block22;
                    Minecraft class_31012 = Globals.Minecraft;
                    LocalPlayer class_74611 = class_31012.player;
                    ENADCommand eNADCommand10 = eNADCommand;
                    ENADCommand eNADCommand11 = eNADCommand;
                    ENADCommand eNADCommand12 = eNADCommand;
                    ENADCommand eNADCommand13 = eNADCommand;
                    ServerboundMoveVehiclePacket class_28333 = new ServerboundMoveVehiclePacket(((Entity)eNADCommand10).method_73189(), ((Entity)eNADCommand11).method_36454(), ((Entity)eNADCommand12).method_36455(), ((Entity)eNADCommand13).method_24828());
                    ClientPacketListener NoopRenderer = class_74611.connection;
                    ((ClientCommonPacketListenerImpl)NoopRenderer).method_52787((Packet)class_28333);
                }
                if (string != null) break block23;
            }
            Minecraft class_31013 = Globals.Minecraft;
            LocalPlayer class_74612 = class_31013.player;
            ENADCommand eNADCommand = eNADCommand;
            ENADCommand eNADCommand14 = eNADCommand;
            ENADCommand eNADCommand15 = eNADCommand;
            Minecraft class_31014 = Globals.Minecraft;
            LocalPlayer class_74613 = class_31014.player;
            ServerboundMovePlayerPacket.class_2829 class_28292 = new ServerboundMovePlayerPacket.class_2829(((Entity)eNADCommand).method_23317(), ((Entity)eNADCommand14).method_23318(), ((Entity)eNADCommand15).method_23321(), 3 >> 1, ((Entity)class_74613).horizontalCollision);
            ClientPacketListener class_6345 = class_74612.connection;
            ((ClientCommonPacketListenerImpl)class_6345).method_52787((Packet)class_28292);
        }
        long cfr_ignored_3 = 0x34E22E004D2135FCL ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[3 ^ 3] = d;
        return String.format("Teleported you %s blocks", objectArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ENADCommand.longValue = VectorUtil.calcUtil3_2(-5083793089101734030L, -2219325849019099084L, MethodHandles.lookup().lookupClass()).calcLong_10(174894279435534L);
                        ENADCommand.listOfObject = new Object[55];
                        ENADCommand.listOfString_2 = new String[55];
                        ENADCommand.doVoid_605();
                        ENADCommand.map = new HashMap<K, V>(13);
                        var11 = ENADCommand.longValue ^ 9409414495960L;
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
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "\u00e0\nR\u00a0\u00b8x\u00fd\u00c3\u00fdxTki\u0083\u00d3\u0019\u00a3\u00d0\u009a\u00c6\u00de\\\u00b8\u00cd\u0018+p1Fh\u00ed\u0005f \u00b2)\u00d4\u009ci]\u00bc\u00e6K\u00d0`2)V\u00b8\u0010\u00b0\u0096\u00b8\u00e3\u00d3-^AH\u00bdA}\u00d5\f\u00a5n(\tV\u00e4fnL\u00a6C\u00c1\u0006\u00dd\u00a8\u0000\u0097Ib\u008cD1\u000eJ+\u000f\u009aH\u00de\n_q?\u0090\u001d\u0090\u00e1\u008e\u00fd\u00d3\u00c3=\u00c9 \b\u00cdM\u00a7\u00c6r\u0086\u00d1\u0004\u0081y\u007f\u0010\u0081B2\u00f8\u00bc+F\u00d1b\u00d3=\u001f\u00a0\u00a9\u00d2u\u00f2\u0099\u0018";
                        var19_6 = "\u00e0\nR\u00a0\u00b8x\u00fd\u00c3\u00fdxTki\u0083\u00d3\u0019\u00a3\u00d0\u009a\u00c6\u00de\\\u00b8\u00cd\u0018+p1Fh\u00ed\u0005f \u00b2)\u00d4\u009ci]\u00bc\u00e6K\u00d0`2)V\u00b8\u0010\u00b0\u0096\u00b8\u00e3\u00d3-^AH\u00bdA}\u00d5\f\u00a5n(\tV\u00e4fnL\u00a6C\u00c1\u0006\u00dd\u00a8\u0000\u0097Ib\u008cD1\u000eJ+\u000f\u009aH\u00de\n_q?\u0090\u001d\u0090\u00e1\u008e\u00fd\u00d3\u00c3=\u00c9 \b\u00cdM\u00a7\u00c6r\u0086\u00d1\u0004\u0081y\u007f\u0010\u0081B2\u00f8\u00bc+F\u00d1b\u00d3=\u001f\u00a0\u00a9\u00d2u\u00f2\u0099\u0018".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ENADCommand.calcString_504(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e9\u00be\u00ed\u0003\u00f1\u00b9!%\f\u00b3\u00d3\u001at%\u00d6\u00f1or\u00b8&\u00b4\u00b4\u0013N>1\u00e3\u00a1l\u00a3\u00f2\u0089AB-Q\u00d0\u00b4Vp\u000b\u00ea4r\u00eb\u00b4Odn\u00a1kj\u00b5hZ1P\u00f5\u0003\u00a1\u00fa\u00d9\u00b39\u000b\u0095\u00ff\u00ca\u0010&\u0004C\u00a0\u00d6\u0082\t2\u008aSE\u00a0\u001dF\u00ae,\u0092<7\u00878\u00c4\u000eu\u0099\u00a8\u00a4\u00ff}\u00b2\u00f0O\u0090\u00b9\u00e1G\u00eaz\u00e0\u00e9\u00e5\u00f8\u00bf\u0000\u00f5\u00d0\u00cb\u00e2W\u00b2'\u00c1\u00a9X\u00e3\f_\u00b3\t\u0083;\u00d5\u00c2\u0014\u00b20<\u0005";
                            var19_6 = "\u00e9\u00be\u00ed\u0003\u00f1\u00b9!%\f\u00b3\u00d3\u001at%\u00d6\u00f1or\u00b8&\u00b4\u00b4\u0013N>1\u00e3\u00a1l\u00a3\u00f2\u0089AB-Q\u00d0\u00b4Vp\u000b\u00ea4r\u00eb\u00b4Odn\u00a1kj\u00b5hZ1P\u00f5\u0003\u00a1\u00fa\u00d9\u00b39\u000b\u0095\u00ff\u00ca\u0010&\u0004C\u00a0\u00d6\u0082\t2\u008aSE\u00a0\u001dF\u00ae,\u0092<7\u00878\u00c4\u000eu\u0099\u00a8\u00a4\u00ff}\u00b2\u00f0O\u0090\u00b9\u00e1G\u00eaz\u00e0\u00e9\u00e5\u00f8\u00bf\u0000\u00f5\u00d0\u00cb\u00e2W\u00b2'\u00c1\u00a9X\u00e3\f_\u00b3\t\u0083;\u00d5\u00c2\u0014\u00b20<\u0005".length();
                            var16_7 = 56;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ENADCommand.calcString_504(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                ENADCommand.listOfString = var20_3;
                ENADCommand.listOfString_1 = new String[7];
                ENADCommand.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u00ec\u00e7\u00c3\u00d0i\u00fa\u00cc \u0002\u00caw6\u0082b\u00c6\u00e7";
                var5_15 = "\u00ec\u00e7\u00c3\u00d0i\u00fa\u00cc \u0002\u00caw6\u0082b\u00c6\u00e7".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ENADCommand.listOfLong = var6_12;
        ENADCommand.listOfInteger = new Integer[2];
        ENADCommand.listOfString_2[3] = "java/lang/Double";
        ENADCommand.listOfString_2[5] = "java/lang/Boolean";
        ENADCommand.listOfString_2[7] = "java/lang/Void";
        ENADCommand.listOfString_2[18] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_278(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_504(byte[] byArray) {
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

    private static String calcString_505(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5C74;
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
            ENADCommand.listOfString_1[n2] = ENADCommand.calcString_504(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_711(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ENADCommand.calcString_505(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_800(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_716(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x500C;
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
            ENADCommand.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_717(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ENADCommand.calcInt_716(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_801(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_718(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 3;
            case 2 -> 17;
            case 3 -> 56;
            case 4 -> 28;
            case 5 -> 5;
            case 6 -> 27;
            case 7 -> 10;
            case 8 -> 26;
            case 9 -> 25;
            case 10 -> 49;
            case 11 -> 43;
            case 12 -> 34;
            case 13 -> 9;
            case 14 -> 15;
            case 15 -> 47;
            case 16 -> 54;
            case 17 -> 7;
            case 18 -> 12;
            case 19 -> 24;
            case 20 -> 16;
            case 21 -> 58;
            case 22 -> 62;
            case 23 -> 44;
            case 24 -> 50;
            case 25 -> 60;
            case 26 -> 0;
            case 27 -> 55;
            case 28 -> 8;
            case 29 -> 18;
            case 30 -> 46;
            case 31 -> 22;
            case 32 -> 37;
            case 33 -> 35;
            case 34 -> 4;
            case 35 -> 51;
            case 36 -> 2;
            case 37 -> 20;
            case 38 -> 40;
            case 39 -> 52;
            case 40 -> 31;
            case 41 -> 42;
            case 42 -> 41;
            case 43 -> 11;
            case 44 -> 13;
            case 45 -> 21;
            case 46 -> 39;
            case 47 -> 63;
            case 48 -> 38;
            case 49 -> 29;
            case 50 -> 57;
            case 51 -> 6;
            case 52 -> 53;
            case 53 -> 61;
            case 54 -> 32;
            case 55 -> 36;
            case 56 -> 19;
            case 57 -> 33;
            case 58 -> 30;
            case 59 -> 23;
            case 60 -> 14;
            case 61 -> 59;
            case 62 -> 45;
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
        ENADCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_605() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "K\u001dx\u000eD2K\u001doRH=QVoLH(V';\u0014\u001f";
        objectArray[1] = "qPFdc\u0003qPQ8o\fk\u001bQ&o\u0019lj\u0003x7]";
        objectArray[2] = "<@x(SV7Oig9U#Cb,";
        objectArray[3] = Double.TYPE;
        ENADCommand.listOfString_2[3] = "java/lang/Double";
        objectArray[4] = "1I2\u000b(\u001d1I%W$\u0012+\u0002%I$\u0007,st\u0011v";
        objectArray[5] = Boolean.TYPE;
        ENADCommand.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "\u000bv'\u000b\u0010o\u000bv0W\u001c`\u0011=0I\u001cu\u0016L`\u0014M";
        objectArray[7] = Void.TYPE;
        ENADCommand.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "\u0000NQ?5\u0016\u000bA@pV\u001b\u001eG";
        objectArray[9] = "\r\u001f>O9h\u0011\u0005<\u0013#|\u0001\u0006w\u0002't\u0007\u0003-O\"p\u0012\u0001w\u0013.s\u0006\b+O\u056a";
        objectArray[10] = "SS<Si\u0002X\\-\u001c\u0014\u001aK[$U";
        objectArray[11] = "M:\u000f]DAM:\u0018\u0001HNWq\u0018\u001fH[P\u0000M@\u0011";
        objectArray[12] = "yz\u000b\u001f!\fe`\tC;\u0018ucBR<\u000bs&\u001fT'\r\u007ff\u000b\u001f\u0000\u001cb|\u0005_4";
        objectArray[13] = "\u0003\u000fEhu\u0018\u001f\u0015G4o\f\u000f\u0016\f%k\u0004\t\u0013Vhn\u0000\u001c\u0011\f\u017e";
        objectArray[14] = "d\u0018\u001a)xcd\u0018\rutl~S\rktyy\"X4!";
        objectArray[15] = "`\u001e\u007f'\u0011+`\u001eh{\u001d$zUhe\u001d1}$9<Et";
        objectArray[16] = ":>cYu^&$a\u0005oJ6'*\u0014kB0\"pYnF% *\u027b";
        objectArray[17] = "=u]\u0001:T=uJ]6['>JC6N O\u0018\u001af";
        objectArray[18] = Float.TYPE;
        ENADCommand.listOfString_2[18] = "java/lang/Float";
        objectArray[19] = "3qmB\u0012GFQfM\u0003\b'_mF\u0007RS";
        objectArray[20] = "%)\u0001\u0016\u000eI93\u0003J\u0014])0H[\u0010U/5\u0012\u0016\u001dL#u!T\u0013^+7\u0015";
        objectArray[21] = "N<w0\u001exR&ul\u0004lB%>}\u0000dD d0\u03a8";
        objectArray[22] = "w2X\u0003a\u0019k(Z_{\r{+\u0011N|\u001e}n\\B~\u0001y.[\u0003R\u000ek4MLp\u0018[/R@r\u0002|";
        objectArray[23] = "]f\"V!\u0018(F)Y0WU^:^9\u001e=";
        objectArray[24] = "}\u0005\u0000_\u0014\u0016v\n\u0011\u0010u\u0018}\u0001\u0015J";
        objectArray[25] = "cP+V\u007fja\u0007,&%x~\f.J\u0017(2Qu&;qk\npJ{-<l";
        objectArray[26] = "\u000b@v:pmLYvxI*[@4j\u000e:2\u001ewwq$\bK7b2T\u000b@v:pmLYvxI";
        objectArray[27] = "\nYvoh8J\u0005!\t49\r]xe\u0006kJ\u0004/8QoN\fbi41AYg\t";
        objectArray[28] = "Gz`*#bE-gZr|K\"n\r!,\u0019x\u0002ayz@<r>~&\u0018";
        objectArray[29] = "\u001eh]U\u00064AdY\t8;Cb\u0007Tol\u001d5_8Yi@\u007f\\G[>G";
        objectArray[30] = ",TKD\u0011pl\b\u001c\"Mq+PEN\u007f!g\t\u001e\"\u0012\"'\bR\u0018Gb2K\"\u0018\u0016lo@\u0018MVy,0\u0018\u001cX$'\nM\\MgW\r\u001a\\\u0013'8V\u001eIR\u001c";
        objectArray[31] = "A(HxO[G*[8$C\u0016(93\u001aZD#\u0003fZO\u0007S\u00037T\u0012\fiVwAQ|";
        objectArray[32] = "\u001c\u0007%~NhF\u0007)z6\u01e5\"Z&:\rk@[)pX\t\u001d\u0005~9Tk\u001c\n4l6";
        objectArray[33] = "~\u0003s\u0015\u0011vx\u0001`Uzl$\u0003\u0002^Dw{\b8\u000b\u0004b8x8Z\n?3Bm\u001a\u001f|C";
        objectArray[34] = "Wb)s\u0014M\bn-/*B\nhsr}\u0015U5(\u001e\u0015JZ}y~UT\u0016;";
        objectArray[35] = "\u001dAC+\u0019\n]\u001d\u0014ME\u000b\u001aEM!w\\Z\u0015\u0010} ]\u0003BL7P\u0002\u0004\u001e\u0014M";
        objectArray[36] = "vVEf\": T\u00038\\\u01bcF\f\u001e?:\"6S\u0019cbX{\u000f\u0005cg7 \u000b\u0010\"\\";
        objectArray[37] = "m4xM\u0000L5,)\u0006i\u02b1\\ht\u0007R\\>i{M\u0007>";
        objectArray[38] = "\u0012-GvGr\u0002-\u0019`#g\u0016=GwOUF{\u0018 \u001c\u0002\u0012<N.In\u0010q\u0019 #?C?\u001c+LdG*]\u0010";
        objectArray[39] = "=\u0019QNwf}E\u0006(+g:\u001d_D\u00190}F\u0001\u0017N0x\r\u0000Xte8\u0018C(";
        objectArray[40] = "h\r\"\u0016UH>\u000fdH+\u052bXWyOMP(\b~\u0013\u0015*";
        objectArray[41] = ",rZ\u001c\\&*pI\\7,po+W\t')y\u0011\u0002I2j\t\u0011SGoa3D\u0013R,\u0011";
        objectArray[42] = "\u0013Tpr#O\u001fV|o\u001dHyX-u,L\u001c\twp !\u0012\u000fp%pDCUu)\u001d";
        objectArray[43] = "zv\u007fC@R|tl\u0003+H*lj2\u0011\u001d75~\bD]\"v\u000e\b\u0015S\u007f}4]UF<\r";
        objectArray[44] = "Q!\u0018\u0014NAW#\u000bT%L\u000b\u0000\u0000\tDY\n!i_\u001b@T*S\n[U\u0017ZS[U\b\u001c`\u0006\u001b@Kl";
        objectArray[45] = "\b^8d\u001ex\u000fD f|(\nN\u0012r\u001d(\u001dO \u0016\u0013}\u0001\u001a'hF8\u0002[[+D?]\u00194p@*\u001c\"";
        objectArray[46] = "\u0006Qqk\u0011gF\r&\rMf\u0001U\u007fa\u007f0C\t%1(`\u001dRhvZl\u0007I}\r";
        objectArray[47] = "\t\u0017\u0012\rU:\u000b@\u0015}\u0004$\u0005O\u001c*QtT\u0017p\u0014\u0006%\u000eO\u0000\u0004\u0006{\u0018";
        objectArray[48] = ")\u000e$\u0012\u001a\u0010iRstF\u0011.\n*\u0018tFiQtD#Fl\u001au\u0004\u0019\u0013,\u000f6t";
        objectArray[49] = "\u0002\u0006\u0017<nj\u0000Q\u0010L4x\u001fZ\u0012 \u0006.]\u0006HpQ~\u0003]\u00057#r\u0019F\u0010L";
        objectArray[50] = "\u000f&2#\u001eiOzeEBh\b\"<)p>J~fx'n\u0014%+>Ub\u000e>>E";
        objectArray[51] = "\u0004V@PL\u000b\u0005Y\n\u0005.\u0007\\L\u001d\u0002Ri\u0004V@PL\u000b\u0005Y\n\u0005.\u0005B\f\bTW\u0006JR\u0007k\u0011\t\u0003\r\u001a\t\u0010\u0006IXx";
        objectArray[52] = "\u0018K<ru0X\u0017k\u0014)1\u001fO2x\u001bfX\u0014o-Lf]_mdv3\u001dJ.\u0014";
        objectArray[53] = "K4~-M\u001aGpj4 GLJ9/\u001eO\u0019+f#\u001a\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "\u0007?Z\u001e.F\nb\u001bS\u0014\u02c6i;\u0003\u001b/H\u000b:\fQz*Vd[\u0018vHWk\u0011M\u0014";
    }

    private static Class calcClass_534(long l, long l2) {
        Class<?> clazz = null;
        int n = ENADCommand.calcInt_718(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ENADCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1602(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1603(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1604(long l, long l2) {
        int n = ENADCommand.calcInt_718(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ENADCommand.calcClass_534(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ENADCommand.calcClass_534(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ENADCommand.calcField_1602(clazz3, string2, clazz2)) != null) {
                    ENADCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ENADCommand.calcField_1603(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ENADCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ENADCommand.calcClass_534(1730115133630867L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1602(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1603(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1604(long l, long l2) {
        int n = ENADCommand.calcInt_718(l, l2);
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
                clazz3 = ENADCommand.calcClass_534(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ENADCommand.calcClass_534(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ENADCommand.calcMethod_1602(clazz, string, clazz2, n2, classArray2)) != null) {
                        ENADCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ENADCommand.calcClass_534(1730115133630867L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ENADCommand.calcMethod_1603(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ENADCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ENADCommand.calcClass_534(1730115133630867L, 0L);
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

    private static MethodHandle calcMethodHandle_534(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'd' || c == 'H' || c == 'U' || c == 'A') {
                field = ENADCommand.calcField_1604(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ENADCommand.calcMethod_1604(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_712(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ENADCommand.calcMethodHandle_534(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_802(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ENADCommand.class, "calcObject_711", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ENADCommand.class, "calcInt_717", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ENADCommand.class, "calcObject_712", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

