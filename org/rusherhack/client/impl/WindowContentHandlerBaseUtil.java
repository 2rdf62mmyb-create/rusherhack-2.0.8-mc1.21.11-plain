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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.Vec3Util3;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.BindManagerBaseUtil2;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class WindowContentHandlerBaseUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WindowContentHandlerBaseUtil() {
        long l = longValue ^ 0x7A3B2996EB2L;
        long cfr_ignored_0 = 0x68AF03780E0DE6B5L ^ l;
        long cfr_ignored_1 = 0x23C89CE2EBAD8E69L ^ l;
        super("Parkour", "Jumps when on the edge of blocks", ModuleCategory.MOVEMENT);
        WindowContentHandlerBaseUtil windowContentHandlerBaseUtil = this;
        long cfr_ignored_2 = 0x5BDF110B947DDA20L ^ l;
        long cfr_ignored_3 = 0x36821E2471B3170EL ^ l;
        this.booleanSetting = new BooleanSetting("OnlySprinting", "Only jump when sprinting", (2 ^ 3) != 0);
        WindowContentHandlerBaseUtil windowContentHandlerBaseUtil2 = this;
        long cfr_ignored_4 = 0x5D5C753B7115F3EBL ^ l;
        long cfr_ignored_5 = 0x4C6D09B878F85AAL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Slabs", "Jump from slabs", 5 >> 2);
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.booleanSetting;
        settingArray[3 & 5] = this.booleanSetting_1;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventInputTick(EventInputTick object) {
        block1: {
            block3: {
                boolean bl;
                block2: {
                    Setting[] settingArray;
                    block0: {
                        long l = longValue ^ 0x341972DB5838L;
                        settingArray = ElytraFly.getSettingArray_18();
                        WindowContentHandlerBaseUtil windowContentHandlerBaseUtil = object2;
                        Object object2 = object;
                        object = windowContentHandlerBaseUtil;
                        bl = ((WindowContentHandlerBaseUtil)object).boolValue;
                        if (settingArray == null) break block0;
                        if (!bl) break block1;
                        bl = (Boolean)((WindowContentHandlerBaseUtil)object).booleanSetting.getValue();
                    }
                    if (settingArray == null) break block2;
                    if (!bl) break block3;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    bl = ((Entity)class_7462).method_5624();
                }
                if (!bl) break block1;
            }
            ((EventInputTick)object2).getInput().jump((2 ^ 3) != 0);
        }
    }

    @Subscribe(priority=-50)
    public void setEventMove(EventMove eventMove) {
        int n;
        Setting[] settingArray;
        WindowContentHandlerBaseUtil windowContentHandlerBaseUtil;
        block8: {
            block9: {
                block7: {
                    block6: {
                        long l = longValue ^ 0x2E8F6B13D2B8L;
                        windowContentHandlerBaseUtil = this;
                        windowContentHandlerBaseUtil.boolValue = 3 & 4;
                        settingArray = ElytraFly.getSettingArray_18();
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        n = ((Entity)class_7462).method_24828();
                        if (settingArray == null) break block6;
                        if (n == 0) break block7;
                        double d = eventMove.getY() - 0.0;
                        n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    if (settingArray == null) break block8;
                    if (n <= 0) break block9;
                }
                return;
            }
            n = ((Boolean)windowContentHandlerBaseUtil.booleanSetting_1.getValue()).booleanValue() ? 1 : 0;
        }
        double d = n != 0 ? -0.5 : -1.0;
        EventMove eventMove2 = eventMove;
        double d2 = eventMove2.getX();
        double d3 = eventMove2.getZ();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        double d4 = d3;
        double d5 = d;
        double d6 = d2;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        BindManagerBaseUtil2 bindManagerBaseUtil2 = BindManagerBaseUtil2.bindManagerBaseUtil2;
        windowContentHandlerBaseUtil.boolValue = bindManagerBaseUtil2.calcBool_26((Entity)ChatTypeDecoration, d6, d5, d4);
        if (!windowContentHandlerBaseUtil.boolValue) {
            Minecraft SaveAllCommand = Globals.Minecraft;
            LocalPlayer class_7464 = SaveAllCommand.player;
            Minecraft class_3105 = Globals.Minecraft;
            int n2 = 3 >> 1;
            LocalPlayer class_7465 = class_3105.player;
            Vec3 VanillaChestLoot = new Vec3(d2, 0.0, d3);
            Vec3 PlayerWallHeadBlock = ((Entity)class_7464).method_73189();
            eventMove = Vec3Util3.calcclass_243_1(PlayerWallHeadBlock, VanillaChestLoot, (LivingEntity)class_7465, n2);
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7466 = SaveOffCommand.player;
            float f = ((Entity)class_7466).method_17681();
            double d7 = d2;
            if (settingArray != null) {
                float f2 = f;
                d7 = d7 > 0.0 ? (double)f2 : (double)(-f2);
            }
            Minecraft SaveOnCommand = Globals.Minecraft;
            LocalPlayer class_7467 = SaveOnCommand.player;
            double d8 = ((Entity)class_7467).method_17682();
            double d9 = d3;
            if (settingArray != null) {
                float f3 = f;
                d9 = d9 > 0.0 ? (double)f3 : (double)(-f3);
            }
            Vec3 VanillaEntityLoot = eventMove.method_1031(d7, d8, d9);
            Minecraft NetherFortressStructure = Globals.Minecraft;
            Minecraft class_3109 = Globals.Minecraft;
            AABB InfestedBlock = new AABB((Vec3)eventMove, VanillaEntityLoot).method_989(0.0, d, 0.0);
            LocalPlayer class_7468 = class_3109.player;
            ClientLevel NarrationElementOutput = NetherFortressStructure.level;
            windowContentHandlerBaseUtil.boolValue = ((CollisionGetter)NarrationElementOutput).method_8587((Entity)class_7468, InfestedBlock);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                WindowContentHandlerBaseUtil.longValue = VectorUtil.calcUtil3_2(-6375985517435615951L, 4325208146815280328L, MethodHandles.lookup().lookupClass()).calcLong_10(118024464181834L);
                WindowContentHandlerBaseUtil.listOfObject = new Object[63];
                WindowContentHandlerBaseUtil.listOfString_2 = new String[63];
                WindowContentHandlerBaseUtil.doVoid_437();
                WindowContentHandlerBaseUtil.map = new HashMap<K, V>(13);
                var0 = WindowContentHandlerBaseUtil.longValue ^ 98131697157944L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "l9\u00bc!\u00caa\u0084\u00cf\u00ec\u0092\u0086E5\u00e2J\ry\u00b5#u\u00a5\u0095D\u009f\u0010\u00a4\u00c9\u00d9\u00ff\u00c4\u0006\u00d6Z\u00ad1XA\u0006l\u0086\u0087\u009eM\u00b3v5\u00dd0\u0013\u00d00R\u00a6\u0094\u00a7\u0017y_\u00f3,\u00b1 \u00eb-\u0010\u00da*\u00c7Zt\u00b6\u00bar\u00944\u00a1\u00b8\u00ebB5$ \u00fd=}\u00b5O\u00b1,\u0084N\u00e0\u00e5\u00a2\u00daB;\u00bc\u009a\u00c7\u00bdh\u001cZ\u00f7\u000e\u0081\u0005\u009b\u00c5\u0099Y\u009c\u00c5\u0010\u00ce\u00b9\u00e1Hf\u001d\r~b\u000e\u009f\u00c5\u008c7m\u00db";
                var8_6 = "l9\u00bc!\u00caa\u0084\u00cf\u00ec\u0092\u0086E5\u00e2J\ry\u00b5#u\u00a5\u0095D\u009f\u0010\u00a4\u00c9\u00d9\u00ff\u00c4\u0006\u00d6Z\u00ad1XA\u0006l\u0086\u0087\u009eM\u00b3v5\u00dd0\u0013\u00d00R\u00a6\u0094\u00a7\u0017y_\u00f3,\u00b1 \u00eb-\u0010\u00da*\u00c7Zt\u00b6\u00bar\u00944\u00a1\u00b8\u00ebB5$ \u00fd=}\u00b5O\u00b1,\u0084N\u00e0\u00e5\u00a2\u00daB;\u00bc\u009a\u00c7\u00bdh\u001cZ\u00f7\u000e\u0081\u0005\u009b\u00c5\u0099Y\u009c\u00c5\u0010\u00ce\u00b9\u00e1Hf\u001d\r~b\u000e\u009f\u00c5\u008c7m\u00db".length();
                var5_7 = 64;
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
                    var9_3[var7_4++] = WindowContentHandlerBaseUtil.calcString_304(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "Sw\u00b0\u00e8\u000bD\u0092w\u00ced:V\u00c0\u00b2+\u001c\u00c0\u00c1V\u0097\u00aaZ\u00b5\u00888xD\u009d\u00b40F\u00ab\u00a0\u0094a\u0080\u00a4)\u00d9\u00041\u00d9\u00ad\u0000z\u00abH\u00e1\u00ef\u00e1 \u001e\u00c8\u0083|0\u00cc\u0096Y\u001a\u00dfiO,c\u000e'\u00b4m\u00a0\u0013\u0005v\u00cb(\u00db\u00e3\u00f0S\u00e9Z";
                    var8_6 = "Sw\u00b0\u00e8\u000bD\u0092w\u00ced:V\u00c0\u00b2+\u001c\u00c0\u00c1V\u0097\u00aaZ\u00b5\u00888xD\u009d\u00b40F\u00ab\u00a0\u0094a\u0080\u00a4)\u00d9\u00041\u00d9\u00ad\u0000z\u00abH\u00e1\u00ef\u00e1 \u001e\u00c8\u0083|0\u00cc\u0096Y\u001a\u00dfiO,c\u000e'\u00b4m\u00a0\u0013\u0005v\u00cb(\u00db\u00e3\u00f0S\u00e9Z".length();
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
                    var9_3[var7_4++] = WindowContentHandlerBaseUtil.calcString_304(var10_9).intern();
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
        WindowContentHandlerBaseUtil.listOfString = var9_3;
        WindowContentHandlerBaseUtil.listOfString_1 = new String[6];
        WindowContentHandlerBaseUtil.listOfString[3] = "\u00ac\u00c0e\u00eez\u0081ZX";
        WindowContentHandlerBaseUtil.listOfString_2[1] = "java/lang/Boolean";
        WindowContentHandlerBaseUtil.listOfString_2[19] = "java/lang/Void";
        WindowContentHandlerBaseUtil.listOfString_2[22] = "java/lang/Double";
        WindowContentHandlerBaseUtil.listOfString_2[26] = "java/lang/Integer";
        WindowContentHandlerBaseUtil.listOfString_2[27] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_204(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_304(byte[] byArray) {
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

    private static String calcString_305(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x69D0;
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
            WindowContentHandlerBaseUtil.listOfString_1[n2] = WindowContentHandlerBaseUtil.calcString_304(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_491(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowContentHandlerBaseUtil.calcString_305(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_537(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_477(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 56;
            case 2 -> 0;
            case 3 -> 42;
            case 4 -> 31;
            case 5 -> 23;
            case 6 -> 37;
            case 7 -> 17;
            case 8 -> 43;
            case 9 -> 33;
            case 10 -> 21;
            case 11 -> 26;
            case 12 -> 45;
            case 13 -> 29;
            case 14 -> 62;
            case 15 -> 36;
            case 16 -> 1;
            case 17 -> 19;
            case 18 -> 9;
            case 19 -> 47;
            case 20 -> 55;
            case 21 -> 25;
            case 22 -> 50;
            case 23 -> 5;
            case 24 -> 41;
            case 25 -> 16;
            case 26 -> 12;
            case 27 -> 13;
            case 28 -> 59;
            case 29 -> 40;
            case 30 -> 38;
            case 31 -> 3;
            case 32 -> 60;
            case 33 -> 58;
            case 34 -> 6;
            case 35 -> 63;
            case 36 -> 24;
            case 37 -> 35;
            case 38 -> 30;
            case 39 -> 28;
            case 40 -> 39;
            case 41 -> 51;
            case 42 -> 20;
            case 43 -> 32;
            case 44 -> 8;
            case 45 -> 7;
            case 46 -> 18;
            case 47 -> 2;
            case 48 -> 48;
            case 49 -> 10;
            case 50 -> 4;
            case 51 -> 54;
            case 52 -> 57;
            case 53 -> 27;
            case 54 -> 22;
            case 55 -> 61;
            case 56 -> 49;
            case 57 -> 11;
            case 58 -> 34;
            case 59 -> 44;
            case 60 -> 46;
            case 61 -> 14;
            case 62 -> 15;
            default -> 52;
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
        WindowContentHandlerBaseUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_437() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "el6`>8el!<27\u007f'!\"2\"xVuze";
        objectArray[1] = Boolean.TYPE;
        WindowContentHandlerBaseUtil.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "PD'\u0018<fPD0D0iJ\u000f0Z0|M~`\u0007a";
        objectArray[3] = "DL\u0018m\u0015/XV\u001a1\u000f;HUQ \b(N\u0010\f&\u0013.BP\u0018m4?_J\u0016-\u0000";
        objectArray[4] = "\"$bWO5)+s\u0018.;\" wB";
        objectArray[5] = "\u000bp`:\u0000B\u0017jbf\u001aV\u0007i)w\u001e^\u0001ls:\u001bZ\u0014n)\u0133";
        objectArray[6] = "\u001d\u0010IgGc\u0001\nK;]w\u0011\t\u0000*Y\u007f\u0017\fZgTf\u001bL[=\\z\u0001LA+_s\u0011\u0016]gez\u0013\u001bK;|x\u0002\u0017Zmwc\u001b\u000eJ,G";
        objectArray[7] = "y[e8\u0016UeAgd\fAuB,u\u000bRs\u0007qs\u0010T\u007fGe8&OyEgw\nss]v\u007f\nG";
        objectArray[8] = "2LA\u000f%79CP@I47AR\u000fe";
        objectArray[9] = "_\u0012(N}%C\b*\u0012g1S\u000ba\u0003c9U\u000e;Nf=@\fa\u0110";
        objectArray[10] = "\u0002n\u0012sDH+W\u000eiF\u00141C\u001ej\r\u00056P\u0018/P\u0003-V\u0014oDH\nG\tuJ\b>\u0019";
        objectArray[11] = "C^A oaC^V|cnY\u0015Vbc{^d\u0004;3";
        objectArray[12] = "=17H1H!+5\u0014+\\1(~\u0005/T7-$H\"M;m\u0017\n,_3/#";
        objectArray[13] = "C\u0018\f6\u001a\\_\u0002\u000ej\u0000HO\u0001E{\u0004@I\u0004\u001f6\tYED\u000en\rGX\u0019E{\u0004@I\u0004\u001f6\u0001G\\\u001f\u001f6-_I\u0004\u001fQ\u0006YY\u001e?q\u000bB";
        objectArray[14] = "\u0000NBLbi\u001cT@\u0010x}\fW\u000b\u0001|u\nRQLql\u0006\u0012C\u0007qh\u001aN@L}s\u000bII\u0007>Q\u0000XP\u000eu_\u000eH@\u0005\u007fn\u0016";
        objectArray[15] = "\u0013a\u0014\u001eD%\u000f{\u0016B^1\u001fx]SZ9\u0019}\u0007\u001e_=\f\u007f]BS>\u0018v\u0001\u001e\u0517";
        objectArray[16] = "}\bhibjv\u0007y&\u001fre\u0000po";
        objectArray[17] = "\u0017\u000bbO^l\u000b\u0011`\u0013Dx\u001b\u0012+\u0002@p\u001d\u0017qOMi\u0011Wc\u0004Mm\r\u000b`OAv\u001c\fi\u0004\u0002T\u0017\u001dp\rI";
        objectArray[18] = "(\u0000b2<o\u00019~(>3\u001b-n+u\"\u001c>hn($\u00078d.<o )y42/\u0014w";
        objectArray[19] = Void.TYPE;
        WindowContentHandlerBaseUtil.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = "!6\u000f$\u0006\u0012=,\rx\u001c\u0006-/Fi\u0018\u000e+*\u001c$\u0015\u0017'j\u001dcZ\u0010'*\fe\u0003I\u0019-\u0006n\u001b\u0010\r+\u0006~\u0011\t:\f\td\u0010\u000b+6*k\u0007\u0002";
        objectArray[21] = "_\u0010\u0005\t m_\u0010\u0012U,bE[\u0012K,wB*C\u0014u";
        objectArray[22] = Double.TYPE;
        WindowContentHandlerBaseUtil.listOfString_2[22] = "java/lang/Double";
        objectArray[23] = "<Ry1gh H{m}|0K0|yt6Nj1\u0403";
        objectArray[24] = "5x\u0017\u001aw\u000f5x\u0000F{\u0000/3\u0000X{\u0015(BQ\u0000)";
        objectArray[25] = "rUpeTPrUg9X_h\u001eg'XJoo5x\t\u0000";
        objectArray[26] = Integer.TYPE;
        WindowContentHandlerBaseUtil.listOfString_2[26] = "java/lang/Integer";
        objectArray[27] = Float.TYPE;
        WindowContentHandlerBaseUtil.listOfString_2[27] = "java/lang/Float";
        objectArray[28] = "\u001bvGi\"_\u0007lE58K\u0017o\u000e$<C\u0011jTi9G\u0004h\u000e\u008f";
        objectArray[29] = "r*w\u0012\u001e0r*`N\u0012?ha`P\u0012*o\u00102\u000eJn";
        objectArray[30] = "8#ZF`?$9X\u001az+4:\u0013\u000b~#2?IFs:>\u007fX\u001ew$#\"\u0013\u0018~+.4OFW<2?I%}<2";
        objectArray[31] = "VO8o]9VO/3Q6L\u0004/-Q#Kuzr\b";
        objectArray[32] = "ByUfl0\u0011)\u0002a\u0000\nl\u0016tCM\twHP7l/G7\u0003g;(";
        objectArray[33] = "-:)rBq{?d+{$u70#,s+`hOKuq$((D.(";
        objectArray[34] = "\u0018ck#mJ\u001aj*)U[O{\f11IO\u0007h*dJXn;9k\f\"";
        objectArray[35] = "_\u0000\" \u0017xU\u0019-0'\u01a46\u000f#<^&T\u001e.)\u001aH\\T`7I*MYus'";
        objectArray[36] = ",C\u0012\u000b9(#\u0018Ku \"`\u001c\u0010\u0019\u0012v#BGOE.f\u0000\u0010N&5g\u000e\u0005u";
        objectArray[37] = "S=1L8/\\fh2!%\u001fb3^\u0013r_2n\u0002D2\tr?\bu2\u0012?T";
        objectArray[38] = "\u00021 q'U\rjy\u000f>_Nn\"c\f\u000b\r0u6[SHr\"48HI|7\u000f";
        objectArray[39] = "<\rUFU:l\bK@2\u0492\u0000MX\rYc1MC@";
        objectArray[40] = "\u0015aM)\u0007<Y A(b1T:\u0005\u0012\u00189Y4G#\u0018\"\u0014_A,RhL0\rm^i)";
        objectArray[41] = "\u0004^\u0002P`$R[O\tYq\\S\u001b\u0001\u000e&\u0003\u000e@m=oL\u0004F\f+|Z_";
        objectArray[42] = "\n5\u0014;{\u001a\u0004:N~\t\u0005\b;Kae7\\\u007f\u0010?\t\u000e\u000b#Qkf\u001f\u0002?D\u0006g\u000e\u0001=Fiv\u0007\u001d(+hg\u0004\u001f*Dyn\u0018\nGDt6]\u0017=J{l\u0018e";
        objectArray[43] = "4K\u007fa\u001f\u0018kVa~&JnNcpOFW@c`K sCwv\u001c\u0011sX:\u001d";
        objectArray[44] = "HTv1]x@@|&>3NTg2B$Y`k5B(ET}IU)@\u0007:$D B_\u0006%Pw[Pe3\u0007)J;";
        objectArray[45] = "\u001a<S\u001e\u001ca\u001b9\u0001Sq\u0152x$\u0018_\u0001o\u001b%\u001d\rL";
        objectArray[46] = "29\u0017;\u0006:b<\t=a0\u000e<\u0001d\u000f<l}\f9\u0001Y1r\u0014n\u0004;p\u007fI`a";
        objectArray[47] = "\u001b8ZP&\u0007\u0014c\u0003.?\rWgXB\r_\u0010>\u000f\u001fZ\u000fY8\u0002\\ \u0001VbG.";
        objectArray[48] = "6\u0003m\u0011>3 \u00005\u0017A\u007f[\u000b:\u00078=9\u001a7\u0012|S1Py\f/1 ]lHA";
        objectArray[49] = "3\u0004\u0006:|\t<__De\u0003\u007f[\u0004(WS=\u0001_Dz\u0004sPYuz\u001f>;";
        objectArray[50] = "k\u001bO0\u001b%;\u001eQ6|\u0117W\u001c\u0016i\u0011&/\u001c\u0010t\u0000";
        objectArray[51] = "RvQR\u000eaG`\u000f\n6zRqPTZH\u000e=\u00013Xq[w]\\IxGb0]X{E`_LQgP\r^]ReRbOTNp?`KRW'Au]\f\u000f\u001f";
        objectArray[52] = "S\u0007\u0004xx\u0004N\u0011Kb\u0015\u01c6<\fH%(\rF\u0002G\u007fm\u007fS\u0011\u0005'g\u0005]\u001e_b\u0015\u001fX\u001cXfz\u0018F\u0006H\u001at\u0014E\u001dEzp\u0013N\u0019:ug@\u0001\u0011@{h\u001aDc";
        objectArray[53] = "f\u0013wa:x9\u000ei~\u0003>2\u0015rpD.[\u000bemhzj\u000b~ \u0003}9\ts$;\"$\u0017l\u001d";
        objectArray[54] = "\u0007\u001aceHA\u0006\u001f1(%\u025ce\u0003;p\u001fI\u0001\u00078zZ\"\u000b\u000e6oHM\u001a\u0007*z%L\u000b\u0004(xJ]\u0002\u0018=\u0015KL\u0001\u001a?zZE\u001d\u000fRoOR\u000eZcoT\u001fe";
        objectArray[55] = "Yy>\\S*\ra\u007f[/ Pl\u001ceA!Yj#\nP(E\u007fN";
        objectArray[56] = "HY\u0014\u0011%^\u0018\\\n\u0017B\u052et^MH/]\f^KU>";
        objectArray[57] = "\u0000i\nZ,tTqK]P~\t|*c>\u007f\u0000z\u0017\f/v\u001coz";
        objectArray[58] = "\u001f[|*\u0016\u0003PX)\u007fs\u00aa!Vv O]LG\u007f\"\u0017a";
        objectArray[59] = "}\u001fF.r\u0004/\u001dX|C^&a\u001bq>\u0006tZMts_";
        objectArray[60] = "pL\u001ezC/$T_}?%yY?CQ$p_\u0003,@-lJn";
        objectArray[61] = "RF\u000bu\u001aoDU\u001d.#k[J\u001a(OY\u0006\u000bJp#m_S@$Gi\\Y\u0005ONuWWB1[c\t\u000fz5I~]\fK5R36";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "g\u001a\t\u0005?\t2\u0006\u0015\u0000\u0000\u0003;\u0002+_x\u0011*~V\u00070W3\u0011\u001aF<VV";
    }

    private static Class calcClass_386(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowContentHandlerBaseUtil.calcInt_477(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowContentHandlerBaseUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1158(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1159(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1160(long l, long l2) {
        int n = WindowContentHandlerBaseUtil.calcInt_477(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowContentHandlerBaseUtil.calcClass_386(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowContentHandlerBaseUtil.calcClass_386(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowContentHandlerBaseUtil.calcField_1158(clazz3, string2, clazz2)) != null) {
                    WindowContentHandlerBaseUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowContentHandlerBaseUtil.calcField_1159(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowContentHandlerBaseUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowContentHandlerBaseUtil.calcClass_386(302633167700088L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1158(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1159(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1160(long l, long l2) {
        int n = WindowContentHandlerBaseUtil.calcInt_477(l, l2);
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
                clazz3 = WindowContentHandlerBaseUtil.calcClass_386(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowContentHandlerBaseUtil.calcClass_386(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowContentHandlerBaseUtil.calcMethod_1158(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowContentHandlerBaseUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowContentHandlerBaseUtil.calcClass_386(302633167700088L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowContentHandlerBaseUtil.calcMethod_1159(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowContentHandlerBaseUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowContentHandlerBaseUtil.calcClass_386(302633167700088L, 0L);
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

    private static MethodHandle calcMethodHandle_386(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00eb' || c == '\u00de' || c == 'N' || c == '\u00c2') {
                field = WindowContentHandlerBaseUtil.calcField_1160(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowContentHandlerBaseUtil.calcMethod_1160(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_492(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowContentHandlerBaseUtil.calcMethodHandle_386(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_538(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil.class, "calcObject_491", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil.class, "calcObject_492", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

