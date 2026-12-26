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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ClipContext;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ScrollbarUtil5
extends ToggleableModule {
    private int intValue;
    private final DecimalFormat decimalFormat;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ScrollbarUtil5() {
        long l = longValue ^ 0x2782689E89CL;
        long cfr_ignored_0 = 0x1A00396A409B6C85L ^ l;
        long cfr_ignored_1 = 0x44C6E3A160A3BDC8L ^ l;
        super("EntitySpeed", "Make entities go faster", ModuleCategory.MOVEMENT);
        ScrollbarUtil5 scrollbarUtil5 = this;
        long cfr_ignored_2 = 0x12267073C7D1F85EL ^ l;
        this.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(10.0f));
        ScrollbarUtil5 scrollbarUtil52 = this;
        long cfr_ignored_3 = 0x776C9FBF406B7604L ^ l;
        long cfr_ignored_4 = 0x64209694F70B7F0FL ^ l;
        scrollbarUtil5.booleanSetting = new BooleanSetting("TPSSync", "Syncs speed to the server TPS", (3 ^ 3) != 0);
        ScrollbarUtil5 scrollbarUtil53 = this;
        long cfr_ignored_5 = 0x270EDB8C9173BDBAL ^ l;
        long cfr_ignored_6 = 0x5382D19864533D22L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Strict", "Pause when approaching obstacle", (2 & 5) != 0);
        ScrollbarUtil5 scrollbarUtil54 = this;
        long cfr_ignored_7 = 0x5F51D719BDD0866L ^ l;
        this.decimalFormat = new DecimalFormat("#.##");
        this.intValue = 3 >> 2;
        Setting[] settingArray = new Setting[3];
        settingArray[3 ^ 3] = this.numberSetting;
        settingArray[3 & 5] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_1;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate eventPlayerUpdate) {
        block6: {
            double[] dArray;
            block7: {
                block8: {
                    long l = longValue ^ 0x58D2CFDC9D7CL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    ScrollbarUtil5 scrollbarUtil5 = this;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    eventPlayerUpdate = ((Entity)class_7462).method_49694();
                    Object object = eventPlayerUpdate;
                    if (settingArray != null) {
                        if (object == null) {
                            return;
                        }
                        object = scrollbarUtil5.booleanSetting.getValue();
                    }
                    float f = (Boolean)object != false ? RusherHackAPI.getServerState().getTPS() / 20.0f : 1.0f;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                    double d = ((Float)scrollbarUtil5.numberSetting.getValue()).floatValue() / 5.0f * f;
                    float f2 = ((Entity)ChatTypeDecoration).method_36454();
                    LocalPlayer class_7464 = MonsterRoomFeature.player;
                    dArray = PlayerUtils.getDirectionalSpeed(class_7464, f2, d);
                    if (settingArray == null) break block6;
                    if (!((Boolean)scrollbarUtil5.booleanSetting_1.getValue()).booleanValue()) break block7;
                    EventPlayerUpdate eventPlayerUpdate2 = eventPlayerUpdate;
                    Vec3 VanillaChestLoot = ((Entity)eventPlayerUpdate2).method_73189().method_1031(0.0, 0.4, 0.0);
                    EventPlayerUpdate eventPlayerUpdate3 = eventPlayerUpdate;
                    ClipContext.class_242 BlockListReport = ClipContext.class_242.NONE;
                    ClipContext.class_3960 class_39602 = ClipContext.class_3960.COLLIDER;
                    Vec3 PlayerWallHeadBlock = VanillaChestLoot;
                    Vec3 VanillaEntityLoot = VanillaChestLoot.method_1031(dArray[3 & 4] * 10.0, 0.0, dArray[4 ^ 5] * 10.0);
                    if (BlockHitResultUtil.calcclass_3965_17(PlayerWallHeadBlock, VanillaEntityLoot, class_39602, BlockListReport, (Entity)eventPlayerUpdate3).method_17783() == HitResult.class_240.BLOCK) {
                        scrollbarUtil5.intValue = (int)longValue_1;
                    }
                    ScrollbarUtil5 scrollbarUtil52 = scrollbarUtil5;
                    if (settingArray == null) break block8;
                    if (scrollbarUtil52.intValue <= 0) break block7;
                    scrollbarUtil52 = scrollbarUtil5;
                }
                scrollbarUtil52.intValue -= 2 ^ 3;
                return;
            }
            EventPlayerUpdate eventPlayerUpdate4 = eventPlayerUpdate;
            Vec3 PlayerHeadBlock = new Vec3(dArray[3 >> 2], ((Entity)eventPlayerUpdate4).method_18798().y, dArray[3 >> 1]);
            EventPlayerUpdate eventPlayerUpdate5 = eventPlayerUpdate;
            ((Entity)eventPlayerUpdate5).method_18799(PlayerHeadBlock);
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x2A8D16D369FDL;
        ScrollbarUtil5 scrollbarUtil5 = this;
        return scrollbarUtil5.decimalFormat.format(scrollbarUtil5.numberSetting.getValue());
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x229DFD3A8AEEL;
        this.intValue = 5 >> 3;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ScrollbarUtil5.longValue = VectorUtil.calcUtil3_2(-7000030984174580747L, -6080807469643373245L, MethodHandles.lookup().lookupClass()).calcLong_10(109418222187115L);
                    ScrollbarUtil5.listOfObject = new Object[70];
                    ScrollbarUtil5.listOfString_2 = new String[70];
                    ScrollbarUtil5.doVoid_884();
                    ScrollbarUtil5.map = new HashMap<K, V>(13);
                    var5 = ScrollbarUtil5.longValue ^ 109210209239301L;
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
                    var14_3 = new String[8];
                    var12_4 = 0;
                    var11_5 = "\u0099\u00dan9\u00d2\u00d3\u00ec\u00e4\u00d0i\u00f71r\u0080\u009aU\u00b6\u001eg\u00e0\u00b5\u00d6\u00db%\u00e5\u00e6%\u00d8\u00f5\u0007w\u00e8\u0006\r\u009f\u00ab\u00c6a(\u008b(E\u00e4y\u00cf\u00839R84\u00dbE1\u001f\u00e0\u0085yN\u00f2v\u00a42/<|\u00da\u0087Kd\u0097|y)\u00f0\u0006\u0010{\u0015\u00c9\u00f6\u0085,7Q&\u0091\u0095\u00f4\u00d4\u0085\u00fb\u008a\fw\"\u0010F\u0080t\u00e0\u00d4\u00f4\u00d9\u00a8\u00c5\u0010\u00e4;\u00ff\u00f2\u00d9);\u00c5\u00b8\u00acH\u00fc\u000f\u00b0\u00dc\u00c2\u0010|\u0099\u0095\u00b7\u00b4sJ\u0000a\u00b6\u0007\u00e2j~\b\u0017\u0010(\u00ce[:\u00d8\u00f7aA\u00d4\u001c\u00f0\u0082\u001e\u00fd\u00a3\u00d7\u0010^\u00c8'\u0094\u00d5\u00bb\u00c4\u00e3\u00b8\u00a6\u00daR\u0084\u0014\u00b2s";
                    var13_6 = "\u0099\u00dan9\u00d2\u00d3\u00ec\u00e4\u00d0i\u00f71r\u0080\u009aU\u00b6\u001eg\u00e0\u00b5\u00d6\u00db%\u00e5\u00e6%\u00d8\u00f5\u0007w\u00e8\u0006\r\u009f\u00ab\u00c6a(\u008b(E\u00e4y\u00cf\u00839R84\u00dbE1\u001f\u00e0\u0085yN\u00f2v\u00a42/<|\u00da\u0087Kd\u0097|y)\u00f0\u0006\u0010{\u0015\u00c9\u00f6\u0085,7Q&\u0091\u0095\u00f4\u00d4\u0085\u00fb\u008a\fw\"\u0010F\u0080t\u00e0\u00d4\u00f4\u00d9\u00a8\u00c5\u0010\u00e4;\u00ff\u00f2\u00d9);\u00c5\u00b8\u00acH\u00fc\u000f\u00b0\u00dc\u00c2\u0010|\u0099\u0095\u00b7\u00b4sJ\u0000a\u00b6\u0007\u00e2j~\b\u0017\u0010(\u00ce[:\u00d8\u00f7aA\u00d4\u001c\u00f0\u0082\u001e\u00fd\u00a3\u00d7\u0010^\u00c8'\u0094\u00d5\u00bb\u00c4\u00e3\u00b8\u00a6\u00daR\u0084\u0014\u00b2s".length();
                    var10_7 = 48;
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
                        var14_3[var12_4++] = ScrollbarUtil5.calcString_871(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u0084\u008cJ\n\u00b7?~R\u00d2\b\u00bc\u00e7*4\u00d6yQfm\u00ed`\u00d5\u009d\u008b2#_\u0012\u00ee\u00e1p\u00c0\u0086\u00b8\u0090\u00d1\u0011\u00b5\u00ee\u0005 C/1u.\u00f2\u00f2\u0019\u00b4om\u00a1\u00ec\u00bc{\u00f1\u00b9\u00a3m/\u008d\u00ec\u00d9\u00ec\u00edMm\u00d7\u008e\u00bb\u00e1\u00c0";
                        var13_6 = "\u0084\u008cJ\n\u00b7?~R\u00d2\b\u00bc\u00e7*4\u00d6yQfm\u00ed`\u00d5\u009d\u008b2#_\u0012\u00ee\u00e1p\u00c0\u0086\u00b8\u0090\u00d1\u0011\u00b5\u00ee\u0005 C/1u.\u00f2\u00f2\u0019\u00b4om\u00a1\u00ec\u00bc{\u00f1\u00b9\u00a3m/\u008d\u00ec\u00d9\u00ec\u00edMm\u00d7\u008e\u00bb\u00e1\u00c0".length();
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
                        var14_3[var12_4++] = ScrollbarUtil5.calcString_871(var15_9).intern();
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
            ScrollbarUtil5.listOfString = var14_3;
            ScrollbarUtil5.listOfString_1 = new String[8];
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
        var2_12 = 7182042913668291908L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ScrollbarUtil5.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ScrollbarUtil5.listOfString[5] = "O\u00a8:\u00c4\u0092\u00ccQ\r";
        ScrollbarUtil5.listOfString[6] = "\u00b4\u0091Z\u00c6\u00aa\u00f2C\u0092\u00c7\u00f4\u00df\u0082!SP\u00e8\u00f0vT!\u00c3z[\u0092";
        ScrollbarUtil5.listOfString_2[6] = "java/lang/Integer";
        ScrollbarUtil5.listOfString_2[15] = "java/lang/Void";
        ScrollbarUtil5.listOfString_2[17] = "java/lang/Float";
        ScrollbarUtil5.listOfString_2[18] = "java/lang/Double";
        ScrollbarUtil5.listOfString_2[20] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_415(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_871(byte[] byArray) {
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

    private static String calcString_872(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A85;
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
            ScrollbarUtil5.listOfString_1[n2] = ScrollbarUtil5.calcString_871(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1093(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ScrollbarUtil5.calcString_872(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1245(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1087(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 27;
            case 2 -> 33;
            case 3 -> 57;
            case 4 -> 32;
            case 5 -> 44;
            case 6 -> 52;
            case 7 -> 18;
            case 8 -> 39;
            case 9 -> 13;
            case 10 -> 63;
            case 11 -> 46;
            case 12 -> 62;
            case 13 -> 31;
            case 14 -> 1;
            case 15 -> 42;
            case 16 -> 38;
            case 17 -> 6;
            case 18 -> 59;
            case 19 -> 3;
            case 20 -> 15;
            case 21 -> 49;
            case 22 -> 12;
            case 23 -> 37;
            case 24 -> 35;
            case 25 -> 47;
            case 26 -> 5;
            case 27 -> 9;
            case 28 -> 25;
            case 29 -> 41;
            case 30 -> 24;
            case 31 -> 16;
            case 32 -> 58;
            case 33 -> 14;
            case 34 -> 17;
            case 35 -> 30;
            case 36 -> 4;
            case 37 -> 28;
            case 38 -> 43;
            case 39 -> 26;
            case 40 -> 48;
            case 41 -> 23;
            case 42 -> 21;
            case 43 -> 34;
            case 44 -> 2;
            case 45 -> 19;
            case 46 -> 20;
            case 47 -> 61;
            case 48 -> 7;
            case 49 -> 54;
            case 50 -> 45;
            case 51 -> 55;
            case 52 -> 29;
            case 53 -> 36;
            case 54 -> 56;
            case 55 -> 60;
            case 56 -> 10;
            case 57 -> 22;
            case 58 -> 50;
            case 59 -> 8;
            case 60 -> 51;
            case 61 -> 11;
            case 62 -> 53;
            default -> 40;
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
        ScrollbarUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_884() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "bna\\\u0010ymwc\u0013zhkfz\\RKg}z\\J";
        objectArray[1] = "Tp[p\u0018v_\u007fJ?yxTtNe";
        objectArray[2] = " 9;`L\n+6*/1\u001281#f";
        objectArray[3] = "B\u0007I|\n\u0012^\u001dK \u0010\u0006N\u001e\u00001\u0017\u0015H[]7\f\u0013D\u001bI|+\u0002Y\u0001G<\u001f";
        objectArray[4] = "s$[-,6o>Yq6\"\u007f=\u0012`2*y8H-7.l:\u0012\u0440";
        objectArray[5] = "JT\u000f|D\u0012VN\r ^\u0006FMF1Y\u0015@\b\u001b7B\u0013LH\u000f|x\u0012HD\r e\u0002QR\u0001<Q";
        objectArray[6] = Integer.TYPE;
        ScrollbarUtil5.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "\b|~2i\u000f\b|ine\u0000\u00127ipe\u0015\u0015F9%1_Bzf}w\u00159+>.";
        objectArray[8] = "50$(yU503tuZ/{3juO(\nc?\"\t";
        objectArray[9] = "P9`,6\u000eP9wp:\u0001Jrwn:\u0014M\u0003&1bC]0uq(8\fh$";
        objectArray[10] = "\u000f\u000bxH2C\u000f\u000bo\u0014>L\u0015@o\n>Y\u00121=Tf\u001d";
        objectArray[11] = "\u0010\u000f&F\u001aV\u0010\u000f1\u001a\u0016Y\nD1\u0004\u0016L\r5`\\D";
        objectArray[12] = "!X\\\u0001 T!XK],[;\u0013KC,N<b\u0019\u001a|";
        objectArray[13] = ",\u0018?\t\u0004?,\u0018(U\b06S(K\b%1\"x\u0016Y";
        objectArray[14] = "\u0000>(c+$\u0000>??'+\u001au?!'>\u001d\u0004kyp";
        objectArray[15] = Void.TYPE;
        ScrollbarUtil5.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "\u001f\u0017Q:Y/\u0003\rSfC;\u0013\u000e\u0018wG3\u0015\u000bB:J*\u0019KEmX.\u0015\b\u0018]x?\u0002\u0013Sfx.\u0011\u0011S";
        objectArray[17] = Float.TYPE;
        ScrollbarUtil5.listOfString_2[17] = "java/lang/Float";
        objectArray[18] = Double.TYPE;
        ScrollbarUtil5.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "xs\f\u0003<$s|\u001dLP'}~\u001f\u0003|";
        objectArray[20] = Boolean.TYPE;
        ScrollbarUtil5.listOfString_2[20] = "java/lang/Boolean";
        objectArray[21] = "\u000f,?\u0011TU\u00136=MNA\u00035v\\JI\u00050,\u0011GP\tp-KOL\u0013p\bSGY\u0005,\rKOL\u0013";
        objectArray[22] = "WN";
        objectArray[23] = "!\u001fC//T=\u0005As5@-\u0006\nb2S+CWd)U'\u0003C/\u001fN!\u0001A`3r+\u0019Ph3F";
        objectArray[24] = "~Fj3-wb\\ho7cr_#~3ktZy3\u0419";
        objectArray[25] = "\u0000TO\nB\u000b\u0000TXVN\u0004\u001a\u001fXHN\u0011\u001dn\b\u001d\u001a[JRWE\\\u00111\u0002\u0002\u0012\u001f";
        objectArray[26] = "jv}m%_vl\u007f1?Kfo4 ;C`jnm>Guh4\u0133";
        objectArray[27] = "C\u0007\\p]Lj>@j_\u0010p*Pi\u0014\u0001w9V,I\u0007l?Zl]LK.GvS\f\u007fp";
        objectArray[28] = "x\u0010.<9\u0017s\u001f?sQ\u0017}\u0010,";
        objectArray[29] = "\\CqM\u001e\u001b@Ys\u0011\u0004\u000fPZ8\u0000\u0000\u0007V_bM\r\u001eZ\u001fQ\u000f\u0003\fR]e";
        objectArray[30] = "SnoW\u0010ZOtm\u000b\nN_w&\u001a\u000eFYr|W\u0003_U2Z\f\u0011GYn@\u0018\u0001D}LA";
        objectArray[31] = "zj(3=\u0019fp*o'\rvsa~#\u0005pv;3.\u001c|6)x.\u0018`j*3\"\u0003qm#xa!z|:q*/tl*z \u001el";
        objectArray[32] = "qb|Z[\u001cmx~\u0006A\b}{5\u0017F\u001b{>n\u0000@\u0005m>M\u0011[\u001aw\u007fu";
        objectArray[33] = "\f)qYIx\u00103s\u0005Sl\u000008\u0014Wd\u00065bYZ}\nup\u0012Zy\u0016)sYVb\u0007.z\u0012\u0015@\f?c\u001b^";
        objectArray[34] = "D\u000fQ3y\u0002m6M){^w\"]*0Op1[omIk7W/y\u0002L&J5wBxx";
        objectArray[35] = "Lp`\u0010)CPjbL3W@i)]7_Fls\u0010:FJ,rJ2ZP,h\\1S@vt\u0010\bUQmkR9WQ";
        objectArray[36] = "b\u0012~8)\u007fe\u0019yt\u0017*>\u0016z(@}dG.D*-?\u0007 \u007f-&8K";
        objectArray[37] = "c<c%\u000e0|\"q8oJ@\u0000W\f\"I[^~+\u0016cfaa5\u0004~";
        objectArray[38] = "^'zIC\u007f\u0006zb\u0011'w\re{\u0012KEY&$E\u001c\u0012^gw\u0016F-Pd$\u0007'";
        objectArray[39] = "iHy?@l=O048i;\ni#T[iM0t\t\ffKn=A|l\u0017x-8";
        objectArray[40] = "\u0019z='\u001b.\u001d&j!w\"\"v?~\b3\u0012<?~\u0019K\u0013\u007f9?\u000f{Y\u007f9.w";
        objectArray[41] = "HHd&Z]\u0016Os0 K\u001fT]!DY\u001f(:q\u001aJ\u001fZ>:OJr";
        objectArray[42] = ")H\u001b&e3jH],\u00192yA\u0002{Ne'\u0016Z\u0017pd(@V&|-sJ";
        objectArray[43] = "S)T\u001e$s\u0007.\u001d\u0015\\v\u0001kD\u00020DU'\u001bTm\u0013\\*C\u001c%cVvU\f\\z\u0014l\u0018\u001aemPfAe";
        objectArray[44] = "~=u\u000eKUl}'Y-By8Ckv-\u007fx$\u000eV\u0012+|mI-";
        objectArray[45] = "b|u5[xf \"37\u00c1Y}wlNp!12hP";
        objectArray[46] = "\u0016lmY?!\u001c0{IF4K-jG*\u0006\u001fi1\u0019F:T0nL7<\u0019)t -#G5fQ+n^/\nK40B={My)XQ:\u001d!(_!0A78&";
        objectArray[47] = "\u0012@Nz{5AB\nfAe\u0019GQl(i IQ|,\u000f\u0013KYjxu\u0018AWpA";
        objectArray[48] = "\t{\u0012\u000fh3R'\u000e\r\u00029\u0002u\u0013O~.\u0015A\u001fH~\"\tu\t4d&P'CL9|\u000b\u007fr]z8SeKJ>2\n\u001a";
        objectArray[49] = "F@j\u0014b\fB\u001c=\u0012\u000e\u0166}\u0017`\u001fl\u0016\u0001B7\u001d";
        objectArray[50] = "yVL\u001dkDhG\u001d\u0013\u0005@yPm\f\u007fB\u007fP@\ncFpwY\u0000hC\u0014E\u0019]i\u001f%IP\u0006c/\u007f\u0010\u001aP~\u0010+\u0014S\u0017\u0005DfME\u0001tB+T_mk\u001eqEL\u0002|\u0011q\\!";
        objectArray[51] = "x\u0004!\t%(rX7\u0019\\6)T\"\u001c\u000bas\u0004\u007fp7*)]*\u00011g0G";
        objectArray[52] = "b%[\t\u0015Wfy\f\u000fy\u03d0Yw[\u0001AJ b\u0004\u0013A";
        objectArray[53] = "\u0014:c\u000b'S\u0011/\u007f\u001fK\u024atc$\u00072J\u0004ix\u0011\"3Dn~\u00192CN2h\tKS\u0013:!\\4XEh(`vZ\u0014/'[qQ\u0013c\u0019_uC\u000f+y\u000br\n\u0004S'^*\u000f\u0010>\u007f\u00032Wt";
        objectArray[54] = "A&K')hEz\u001c!EHz'\u0010>.sGb\u001f1=";
        objectArray[55] = "Q0<.\u0017T\u00057u%oQ\u0003r,2\u0003cW>sd_4^3+,\u0016DTo=<o";
        objectArray[56] = "\u00192'\u000b+}\u000f3u\u0019K/~:!_:2\u00009z^&\u0003Gg\u007f\u0014z}D<~\bK";
        objectArray[57] = "\u0018Q.mwJ\u0013\u0007|dK[\u0019[#9\u001c\fG\u000bzeKU\u001f_\u007fi4^I\rv";
        objectArray[58] = "r^W'S\u0013)ES\"7\u0010yAW p\u0000\u0010N\u0016v\n\u0015/\u001a\u0012?Mnr^W'S\u0013)ES\"7";
        objectArray[59] = "\u0018(\u0001\"iBM\u007f\u0003@xY\b}\u0004<\u0016\u0007K\"\u0003-d\u0003\u0000w\u0003@/ZHi\\>,\u0001Ium";
        objectArray[60] = "T\u0005d= `XL?7\u00104PA46|\u0006\u0001\fj`,Q\u0002\u0003$*h1V\u0004m!\u0010";
        objectArray[61] = "hg\u0011:\u0004@fdB+e\u00117t\u001952Fm\"GY[\u0001:z\u001cfU\u0002ik";
        objectArray[62] = "\u0004|m;w^W~)'M\u001a\u0001xk-\n\nhq},&]\u0012zw\"<d\u0004|m;w^W~)'M";
        objectArray[63] = "\u0015}\u0006\u0014\te\r#@Mu(p'\u0018\u0012\u00045\u000e$C\u0013\u0018\u0004IzFYDzJ!GEu";
        objectArray[64] = "q\u0016&,\u0012\u0007}_}&\"SuRv'Na#\u0010*}\u001e6s\u0012-}Y\t'\u0016d:\"";
        objectArray[65] = "m.\u001dBS\u001cq$\u0001A,\u00ee\fx\u0001\u0013\u0011\u0014t%[HI%";
        objectArray[66] = "+\u0017\f\u0013%N/K[\u0015I\u022d\u0010E\f\u001bqSiPS\tq";
        objectArray[67] = "\u0017pf`BHLkbe&[\u0011lrvx\\\u0011vv\nM\tN6`5\u0019\r\u0007q\u001b";
        objectArray[68] = "(X?\u00167j(\u0000;\u0015]3 da\u0012 g7\u000b\"\u0012fm";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "*6W\u000f\u001f\u00008~WK|T$8f\u0019\u0006E$>f\b\u0015G$DW\r\u0016\u0006/<EMDQI";
    }

    private static Class calcClass_787(long l, long l2) {
        Class<?> clazz = null;
        int n = ScrollbarUtil5.calcInt_1087(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScrollbarUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2361(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2362(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2363(long l, long l2) {
        int n = ScrollbarUtil5.calcInt_1087(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ScrollbarUtil5.calcClass_787(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScrollbarUtil5.calcClass_787(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScrollbarUtil5.calcField_2361(clazz3, string2, clazz2)) != null) {
                    ScrollbarUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScrollbarUtil5.calcField_2362(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScrollbarUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScrollbarUtil5.calcClass_787(104571352231359L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2361(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2362(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2363(long l, long l2) {
        int n = ScrollbarUtil5.calcInt_1087(l, l2);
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
                clazz3 = ScrollbarUtil5.calcClass_787(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScrollbarUtil5.calcClass_787(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScrollbarUtil5.calcMethod_2361(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScrollbarUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScrollbarUtil5.calcClass_787(104571352231359L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScrollbarUtil5.calcMethod_2362(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScrollbarUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScrollbarUtil5.calcClass_787(104571352231359L, 0L);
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

    private static MethodHandle calcMethodHandle_787(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == '\u00ee' || c == '\u00f3' || c == '\u00c4') {
                field = ScrollbarUtil5.calcField_2363(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScrollbarUtil5.calcMethod_2363(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1094(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScrollbarUtil5.calcMethodHandle_787(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1246(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScrollbarUtil5.class, "calcObject_1093", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ScrollbarUtil5.class, "calcObject_1094", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

