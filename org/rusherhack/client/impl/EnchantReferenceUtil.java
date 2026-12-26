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
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class EnchantReferenceUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private final NumberSetting<Float> numberSetting_3;
    private final BooleanSetting booleanSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block8: {
            double d;
            double d2;
            float f;
            block21: {
                block20: {
                    boolean bl;
                    block19: {
                        float f2;
                        Setting[] settingArray;
                        EnchantReferenceUtil enchantReferenceUtil;
                        block15: {
                            float f3;
                            block14: {
                                block17: {
                                    boolean bl2;
                                    block18: {
                                        boolean bl3;
                                        block16: {
                                            block11: {
                                                block12: {
                                                    block13: {
                                                        Object object2;
                                                        block10: {
                                                            boolean bl4;
                                                            block9: {
                                                                block5: {
                                                                    block6: {
                                                                        block7: {
                                                                            long l = longValue ^ 0x376AADDBDC22L;
                                                                            enchantReferenceUtil = this;
                                                                            object = PlayerUtils.getInput();
                                                                            Minecraft class_3102 = Globals.Minecraft;
                                                                            LocalPlayer class_7462 = class_3102.player;
                                                                            bl3 = ((Entity)class_7462).method_5771();
                                                                            settingArray = ElytraFly.getSettingArray_18();
                                                                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                                                            bl4 = ((Entity)ChatTypeDecoration).method_5799();
                                                                            if (settingArray == null) break block5;
                                                                            if (bl4) break block6;
                                                                            bl4 = (Boolean)enchantReferenceUtil.booleanSetting_2.getValue();
                                                                            if (settingArray == null) break block7;
                                                                            if (!bl4) break block8;
                                                                            bl4 = bl3;
                                                                        }
                                                                        if (settingArray == null) break block5;
                                                                        if (!bl4) break block8;
                                                                    }
                                                                    Minecraft SaveAllCommand = Globals.Minecraft;
                                                                    LocalPlayer class_7464 = SaveAllCommand.player;
                                                                    bl4 = ((Entity)class_7464).horizontalCollision;
                                                                }
                                                                if (settingArray == null) break block9;
                                                                if (bl4) break block8;
                                                                Minecraft class_3105 = Globals.Minecraft;
                                                                object2 = class_3105.player;
                                                                if (settingArray == null) break block10;
                                                                Object object3 = object2;
                                                                bl4 = ((LivingEntity)object3).method_6128();
                                                            }
                                                            if (bl4) break block8;
                                                            object2 = enchantReferenceUtil.numberSetting_3.getValue();
                                                        }
                                                        f3 = ((Float)object2).floatValue() / 5.0f;
                                                        if (bl3) {
                                                            f3 *= ((Float)enchantReferenceUtil.numberSetting_2.getValue()).floatValue();
                                                        }
                                                        f = f3;
                                                        bl2 = ((PlayerInput)object).jumping();
                                                        if (settingArray == null) break block11;
                                                        if (!bl2) break block12;
                                                        f /= 2.0f;
                                                        if (settingArray == null) break block13;
                                                        if (!((Boolean)enchantReferenceUtil.booleanSetting_1.getValue()).booleanValue()) break block14;
                                                        f *= ((Float)enchantReferenceUtil.numberSetting.getValue()).floatValue();
                                                    }
                                                    f2 = f3;
                                                    break block15;
                                                }
                                                bl2 = ((PlayerInput)object).sneaking();
                                            }
                                            if (settingArray == null) break block16;
                                            if (!bl2) break block17;
                                            f = -f3 / 2.0f;
                                            bl2 = (Boolean)enchantReferenceUtil.booleanSetting_1.getValue();
                                        }
                                        if (settingArray == null) break block18;
                                        if (!bl2) break block14;
                                        bl2 = bl3;
                                    }
                                    if (bl2) {
                                        Minecraft SaveOffCommand = Globals.Minecraft;
                                        LocalPlayer class_7465 = SaveOffCommand.player;
                                        f = (float)((Entity)class_7465).method_18798().y;
                                    }
                                    f *= ((Float)enchantReferenceUtil.numberSetting_1.getValue()).floatValue();
                                    f2 = f3;
                                    break block15;
                                }
                                f = -0.003f;
                            }
                            f2 = f3;
                        }
                        object = PlayerUtils.getDirectionalSpeed(f2);
                        Minecraft SaveOnCommand = Globals.Minecraft;
                        LocalPlayer class_7466 = SaveOnCommand.player;
                        d2 = ((Entity)class_7466).method_18798().x;
                        Minecraft NetherFortressStructure = Globals.Minecraft;
                        LocalPlayer class_7467 = NetherFortressStructure.player;
                        d = ((Entity)class_7467).method_18798().z;
                        Minecraft class_3109 = Globals.Minecraft;
                        LocalPlayer class_7468 = class_3109.player;
                        bl = LootParamsUtil.calcBool_171((LivingEntity)class_7468);
                        if (settingArray == null) break block19;
                        if (bl) break block20;
                        bl = (Boolean)enchantReferenceUtil.booleanSetting.getValue();
                    }
                    if (bl) break block21;
                }
                Object object4 = object;
                d2 = MathUtils.interpolate((double)object4[3 >> 2], d2, 0.6);
                d = MathUtils.interpolate((double)object4[2 ^ 3], d, 0.6);
            }
            Minecraft class_31010 = Globals.Minecraft;
            double d3 = d;
            double d4 = f;
            double d5 = d2;
            LocalPlayer class_74610 = class_31010.player;
            ((Entity)class_74610).method_18800(d5, d4, d3);
        }
    }

    public EnchantReferenceUtil() {
        long l = longValue ^ 0x1B59BEE970C1L;
        EnchantReferenceUtil enchantReferenceUtil = this;
        long cfr_ignored_0 = 0x22D5A73246F6DE40L ^ l;
        long cfr_ignored_1 = 0x57A899B7A784DBBDL ^ l;
        super("WaterSpeed", "Go faster in water", ModuleCategory.MOVEMENT);
        EnchantReferenceUtil enchantReferenceUtil2 = this;
        long cfr_ignored_2 = 0xD8025854819C39EL ^ l;
        enchantReferenceUtil.booleanSetting_2 = new BooleanSetting("Lava", 5 >> 2);
        EnchantReferenceUtil enchantReferenceUtil3 = this;
        long cfr_ignored_3 = 0x3911C4FE56405F67L ^ l;
        enchantReferenceUtil2.booleanSetting = new BooleanSetting("DepthStriderRequired", (3 ^ 3) != 0);
        EnchantReferenceUtil enchantReferenceUtil4 = this;
        long cfr_ignored_4 = 0x1F1A63FF894FB2A6L ^ l;
        enchantReferenceUtil.numberSetting_3 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(10.0f));
        EnchantReferenceUtil enchantReferenceUtil5 = this;
        long cfr_ignored_5 = 0x7EB4D528788B8772L ^ l;
        enchantReferenceUtil.booleanSetting_1 = new BooleanSetting("Vertical", (2 ^ 3) != 0);
        EnchantReferenceUtil enchantReferenceUtil6 = this;
        long cfr_ignored_6 = 0x5006F4580577E01DL ^ l;
        enchantReferenceUtil.numberSetting = new NumberSetting<Float>("UpwardsMult", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        EnchantReferenceUtil enchantReferenceUtil7 = this;
        long cfr_ignored_7 = 0x368B77D33EC83FDL ^ l;
        enchantReferenceUtil.numberSetting_1 = new NumberSetting<Float>("DownwardsMult", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        EnchantReferenceUtil enchantReferenceUtil8 = this;
        long cfr_ignored_8 = 0x3EE47FDB1EF2DC0CL ^ l;
        enchantReferenceUtil.numberSetting_2 = new NumberSetting<Float>("LavaMultiplier", Float.valueOf(0.4f), Float.valueOf(0.0f), Float.valueOf(10.0f));
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.numberSetting;
        settingArray[5 >> 2] = this.numberSetting_1;
        enchantReferenceUtil.booleanSetting_1.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = this.booleanSetting_2;
        settingArray2[3 >> 1] = this.booleanSetting;
        settingArray2[2] = this.numberSetting_3;
        settingArray2[3] = this.booleanSetting_1;
        settingArray2[4] = this.numberSetting_2;
        this.registerSettings(settingArray2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                EnchantReferenceUtil.longValue = VectorUtil.calcUtil3_2(6364288903888035821L, 5261799172997604756L, MethodHandles.lookup().lookupClass()).calcLong_10(2012893033498L);
                EnchantReferenceUtil.listOfObject = new Object[67];
                EnchantReferenceUtil.listOfString_2 = new String[67];
                EnchantReferenceUtil.doVoid_1088();
                EnchantReferenceUtil.map = new HashMap<K, V>(13);
                var0 = EnchantReferenceUtil.longValue ^ 30638048064890L;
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
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "\u00c7\u0014Wz\u00bf\u00a1\u00b9;\u009e\u00c2\u001a>5'\u0006;P\u00ba\u0096F\u0002\u00cb\u00ado\bMIC=U\u0098\u00ac(\u00f4\u00dcs\u009f$\u00f7n\u00dbM\u000b%\u0002\u00a0\n\f\u00a4u\u0086\u00ec\\~3!\u00a9\u00f8\u00a2\u00b7\u00dd\u007fo$\u008c\u00abjk7\u00fb\u00e2\u008cc\u0018\u0012\u0005\u00d2\u00b7\u00c8\u0089\u00cc\u00eb\u00acU\u00e9J\u00f7h\u00ba\u0092\u009e\u00a9\u0099\u0097\n\u00d6\u00c2\u00ab(>z\u00cf\u00ee*4\u00ab\u0094\u00c9\u00c5\u00d2`.\u00daJ1\u00c3\u0090\bJ\u0004\u001b\u0006P\u00e8\u0087\u00ebP\u0003\u00f9Xy\u00b9`\u00dd\u00f3'\u00b4m\u008e\u0010Q \u00ba\u00d8\u00dc\u0005\u0010b\u001c\u00c6#/\u001b\u00f5\u00a9\u00b1 \u0080\u00c5P\u0015\u00b3\u0016\u0083\u00f3\u00b7\u0090L-~\u00ac\u0089'\u00fa\u00c1\u0005\u0096\u00cbh'wJ\u0017\u008d\u00a1\u0081i2d\u0018\u009e#r\u00c0w'\t\u00f9X\u00a5\u00f15\u009d5VT\u00c3\u00887\u0084\u00c6l\u00ff1";
                var8_6 = "\u00c7\u0014Wz\u00bf\u00a1\u00b9;\u009e\u00c2\u001a>5'\u0006;P\u00ba\u0096F\u0002\u00cb\u00ado\bMIC=U\u0098\u00ac(\u00f4\u00dcs\u009f$\u00f7n\u00dbM\u000b%\u0002\u00a0\n\f\u00a4u\u0086\u00ec\\~3!\u00a9\u00f8\u00a2\u00b7\u00dd\u007fo$\u008c\u00abjk7\u00fb\u00e2\u008cc\u0018\u0012\u0005\u00d2\u00b7\u00c8\u0089\u00cc\u00eb\u00acU\u00e9J\u00f7h\u00ba\u0092\u009e\u00a9\u0099\u0097\n\u00d6\u00c2\u00ab(>z\u00cf\u00ee*4\u00ab\u0094\u00c9\u00c5\u00d2`.\u00daJ1\u00c3\u0090\bJ\u0004\u001b\u0006P\u00e8\u0087\u00ebP\u0003\u00f9Xy\u00b9`\u00dd\u00f3'\u00b4m\u008e\u0010Q \u00ba\u00d8\u00dc\u0005\u0010b\u001c\u00c6#/\u001b\u00f5\u00a9\u00b1 \u0080\u00c5P\u0015\u00b3\u0016\u0083\u00f3\u00b7\u0090L-~\u00ac\u0089'\u00fa\u00c1\u0005\u0096\u00cbh'wJ\u0017\u008d\u00a1\u0081i2d\u0018\u009e#r\u00c0w'\t\u00f9X\u00a5\u00f15\u009d5VT\u00c3\u00887\u0084\u00c6l\u00ff1".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = EnchantReferenceUtil.calcString_1129(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00df\u0080\u0018\u00ecF\u0015/\u00a1eErh\u00c2\u009f3,\u00ad\u00ec\u00a0\u00fc\u00152,\u001a\u0010I\u0093\u0010\u0011\u00f3\u0013n\u00f0l\u0086\u0096\u0003#\u009c\u00b1\u00be";
                    var8_6 = "\u00df\u0080\u0018\u00ecF\u0015/\u00a1eErh\u00c2\u009f3,\u00ad\u00ec\u00a0\u00fc\u00152,\u001a\u0010I\u0093\u0010\u0011\u00f3\u0013n\u00f0l\u0086\u0096\u0003#\u009c\u00b1\u00be".length();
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
                    var9_3[var7_4++] = EnchantReferenceUtil.calcString_1129(var10_9).intern();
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
        EnchantReferenceUtil.listOfString = var9_3;
        EnchantReferenceUtil.listOfString_1 = new String[9];
        EnchantReferenceUtil.listOfString[4] = "\u00e3\u008bt\u00a7\u00d6\u00af\u00c5)";
        EnchantReferenceUtil.listOfString_2[2] = "java/lang/Boolean";
        EnchantReferenceUtil.listOfString_2[6] = "java/lang/Double";
        EnchantReferenceUtil.listOfString_2[18] = "java/lang/Void";
        EnchantReferenceUtil.listOfString_2[20] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_521(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1129(byte[] byArray) {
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

    private static String calcString_1130(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x144B;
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
            EnchantReferenceUtil.listOfString_1[n2] = EnchantReferenceUtil.calcString_1129(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1373(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EnchantReferenceUtil.calcString_1130(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1569(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1361(long l, long l2) {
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
            case 1 -> 53;
            case 2 -> 43;
            case 3 -> 12;
            case 4 -> 25;
            case 5 -> 8;
            case 6 -> 52;
            case 7 -> 57;
            case 8 -> 28;
            case 9 -> 6;
            case 10 -> 16;
            case 11 -> 4;
            case 12 -> 1;
            case 13 -> 15;
            case 14 -> 0;
            case 15 -> 23;
            case 16 -> 41;
            case 17 -> 20;
            case 18 -> 48;
            case 19 -> 2;
            case 20 -> 18;
            case 21 -> 60;
            case 22 -> 17;
            case 23 -> 11;
            case 24 -> 56;
            case 25 -> 37;
            case 26 -> 45;
            case 27 -> 55;
            case 28 -> 9;
            case 29 -> 14;
            case 30 -> 50;
            case 31 -> 58;
            case 32 -> 10;
            case 33 -> 32;
            case 34 -> 24;
            case 35 -> 3;
            case 36 -> 47;
            case 37 -> 29;
            case 38 -> 63;
            case 39 -> 30;
            case 40 -> 19;
            case 41 -> 51;
            case 42 -> 42;
            case 43 -> 44;
            case 44 -> 22;
            case 45 -> 5;
            case 46 -> 59;
            case 47 -> 13;
            case 48 -> 31;
            case 49 -> 46;
            case 50 -> 39;
            case 51 -> 54;
            case 52 -> 34;
            case 53 -> 27;
            case 54 -> 33;
            case 55 -> 26;
            case 56 -> 36;
            case 57 -> 38;
            case 58 -> 35;
            case 59 -> 40;
            case 60 -> 21;
            case 61 -> 61;
            case 62 -> 62;
            default -> 49;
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
        EnchantReferenceUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1088() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "i0\u0007B\u001f\fi0\u0010\u001e\u0013\u0003s{\u0010\u0000\u0013\u0016t\nDXD";
        objectArray[1] = "#M0=*:#M'a&59\u0006'\u007f& >wv't";
        objectArray[2] = Boolean.TYPE;
        EnchantReferenceUtil.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "\u0001\u0000/\"m/\u001d\u001a-~w;\r\u0019fos3\u000b\u001c<\"v7\u001e\u001ef\u0571";
        objectArray[4] = "\u0003,\b\u000e{R\u0003,\u001fRw]\u0019g\u001fLwH\u001e\u0016M\u0015'";
        objectArray[5] = "vw<6NGjm>jTSznu{S@|+.lU^j+\u0016yHZLq2tO";
        objectArray[6] = Double.TYPE;
        EnchantReferenceUtil.listOfString_2[6] = "java/lang/Double";
        objectArray[7] = "\rE,ws{\u0011_.+io\u0001\\e:mg\u0007Y?w`~\u000b\u0019>-hb\u0011\u0019$;kk\u0001C8wQb\u0003N.+H`\u0012B?";
        objectArray[8] = "\"\u0005C\u0002o:\"\u0005T^c58NT@c ??\u0004\u001d2";
        objectArray[9] = "\\66M?g@,4\u0011%sP/\u007f\u0000\"`Vj\"\u00069fZ*6M\u001ewG08\r*";
        objectArray[10] = "+;\u0011B-\u0015 4\u0000\rL\u001b+?\u0004W";
        objectArray[11] = "P0\u0000@\u0012\fL*\u0002\u001c\b\u0018\\)I\r\u000f\u000bZl\u0014\u000b\u0014\rV,\u0000@.\fR \u0002\u001c3\u001cK6\u000e\u0000\u0007";
        objectArray[12] = "5JG\"'\u0005>EVmK\u00060GT\"g";
        objectArray[13] = "Nu]\u007fK\u0001Ro_#Q\u0015Bl\u00142V\u0006D)I4M\u0000Hi]\u007f{\u001bNk_0W'DsN8W\u0013";
        objectArray[14] = "b\u001aW\u0016jI~\u0000UJp]n\u0003\u001e[tUh\u0006D\u0016qQ}\u0004\u001e\u0148";
        objectArray[15] = "s,tJVkZ\u0015hPT7@\u0001xS\u001f&G\u0012~\u0016B \\\u0014rVVk{\u0005oLX+O[";
        objectArray[16] = "AU|sw\u001b]O~/m\u000fML5>i\u0007KIosd\u001eG\tn)l\u0002]\tK1d\u0017KUN)l\u0002]";
        objectArray[17] = "\u001c ";
        objectArray[18] = Void.TYPE;
        EnchantReferenceUtil.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = "(l\u0013\u001c\u0000O#c\u0002ShO-l\u0011";
        objectArray[20] = Float.TYPE;
        EnchantReferenceUtil.listOfString_2[20] = "java/lang/Float";
        objectArray[21] = "\\Cz tZ@Yx|nNPZ3mjFV_i g_Z\u001fZbiMR]n";
        objectArray[22] = "~ua)\u0006Jbocu\u001c^rl(d\u0018Vtir)\u0102";
        objectArray[23] = "~}31Yu~}$mUzd6$sUocGv,\u0004%";
        objectArray[24] = "4K0?\bq\u001dr,%\n-\u0007f<&A<\u0000u:c\u001c:\u001bs6#\bq<b+9\u00061\b<";
        objectArray[25] = "\u0003\u001ebr\u0013\u0000\u001f\u0004`.\t\u0014\u000f\u0007+?\r\u001c\t\u0002qr\u0000\u0005\u0005Bc9\u0000\u0001\u0019\u001e`r\f\u001a\b\u0019i9O8\u0003\bp0\u00046\r\u0018`;\u000e\u0007\u0015";
        objectArray[26] = "YO5P\u0012\u0015EU7\f\b\u0001UV|\u001d\f\tSS&P\u0001\u0010_\u0013'\n\t\fE\u0013\u001b\n\u0005\rcI;\u0012\u0013";
        objectArray[27] = "\u001c\u00060\f\u0016V\u0017\t!CkN\u0004\u000e(\n";
        objectArray[28] = "GS\u00132e\u0012[I\u0011n\u007f\u0006KJZ\u007f{\u000eMO\u00002v\u0017A\u000f\u0012yv\u0013]S\u00112z\bLT\u0018y9*GE\u0001pr";
        objectArray[29] = "s`\u0006\u001e\u000bwZY\u001a\u0004\t+@M\n\u0007B:G^\fB\u001f<\\X\u0000\u0002\u000bw{I\u001d\u0018\u00057O\u0017";
        objectArray[30] = "&$*LGX:>(\u0010]L*=c\u0001YD,89LT] x+\u0007TY<$(LVB$;,\fQ\u0003($*LpC*>,\fA\u007f,0(\u0010PC*3";
        objectArray[31] = "\u0017 \u001d$\u00025\r7B\u001aY3\u000f0AvkgCo\u0017*<g\u0018:Ae]2CmF\u001a";
        objectArray[32] = "z\u0006\u0015\u0000\u0005a`\u0011J>^gb\u0016IRl7!G\u001f>\u0002g~\u001d\u001e@B5nN.";
        objectArray[33] = ";Zq/\u0011\u0016>\u0012?4hB\u0001P-?\u000eI~\u000f}.\u001a+:\u00060)\nTeV!=h";
        objectArray[34] = "]HMgT\r\u001e^\u001ddh\u0012\u0000O\u001a~\u0010\u0014\u0002Z\u000bihO\u0003\n\u0006>VH\u0019\u0002\u0005\u0004T\u0016_BM:S\fWAw8\rJ\u0017\tI?\u0017B\u00143KaQ\u0002\\\rL{Y\u0001f";
        objectArray[35] = "7h\u000f4\u0007Zn`O7;\u000eegjsQ<dwMo]\br\u000bR1X\u000e{6AoB^\tg\r`T\u0001t{Ka\u0003g";
        objectArray[36] = "6Y\u0007%\u0001`kBG30L\u0011\u007f6\u001f}O\n!\u001b\"LvgHF9\f`";
        objectArray[37] = "~z|yXKx3`*>\f%/jq_\u0011,B:\u007f^\u001cs<z-NOC";
        objectArray[38] = "G~\u0006g\"x]iYYrrNjQ\u000e!\"\u001c0=`qsH>C #c\u001b";
        objectArray[39] = "[\u0015\u0000Z7\u001dA\u0002_dl\u001bC\u0005\\\b^H\u0006_\u000bd0\u001b_\u000e\u000b\u001apIO];";
        objectArray[40] = "?:(\b3a;}&TM2^b:\u0013\"%3i\u007f\u0013=\u001e?{;\u0005vs4>;\u001aM";
        objectArray[41] = "EOF\fz\u001d\u001e\f\t\u0018\u0013\u001f\u001a\u0019\u001d\u000bDHDNEgw\u0001@JG\fm\u0016\u001f";
        objectArray[42] = "\u0011\u0019\u0012}_vH\u0011R~c$B\u0006r.\u00076Bz\u0013~\u0005'A\u0018I~[r/";
        objectArray[43] = "\u000b\u001c\u001e\u0013\u001cE\u000eTP\be\u044d1\u0012P\f\u0018\u001ePAT\u000b\u0000";
        objectArray[44] = "=X\u0017B\u0007-'OH|\\+%HK\u0010n{f\u0017\u0015|\u0000+9C\u001c\u0002@y)\u0010,";
        objectArray[45] = "s:;Z:i'/.\u0003Bz$$;\b+v\u001d*;\u0018/\u0010z.?\u000ern:|/]B";
        objectArray[46] = "1)\u0018Me@?*\u0005\u0004\u001cD>#\u0002D`S)\u0017\u000eC`_5#\u0018?\u007f\u00010%\u0011\u0002l_*ucS P<*\u001eOfQkL";
        objectArray[47] = "3\u0012hG\u0010ffI?@oik\u0014fL8>1D; Sb3\b8\u001eTx;\u000b";
        objectArray[48] = "tOm\u000epR!\u0014:\t\u000f],Ic\u0005X\nv\u0019?i3VtU=W4L|V";
        objectArray[49] = "FV8EY1C\u001ev^ \u046b|V5ICuD\u0006nD[";
        objectArray[50] = "M\u0002\u001bQ`#HJUJ\u0019Nw\fUNdx\u0016_QI|";
        objectArray[51] = "M:t8Os\u001f!58s1.%19\u001c&C.t9\u0003\u001dO<0/HpDy00s";
        objectArray[52] = "{y\u0013\u001eQE)|\u0007\u00177\u0005~z\u0002\u001cp\u0015\u0017sN\u0016U\u001f*z\u0019\u001dL{{y\u0013\u001eQE)|\u0007\u00177";
        objectArray[53] = "6Y&\"ek0\u0010:q\u00035v\u0004!(e8\u000bX4)hgu\u0018f9;W";
        objectArray[54] = "*bEhS6\u007f9\u0012o,9rdKc{n(4\u0015\u000f\u00102*x\u00151\u0017(\"{";
        objectArray[55] = "k6vR\"\u0004?#c\u000bZ\u00032+o\u0000\u001d\u0013[v\u007f\r1M%6-\u001db}k6vR\"\u0004?#c\u000bZ";
        objectArray[56] = "\u0004B,\u0016Sy\u0001\nb\r*\u01f0>Lb\tW\"_\u001ff\u000eO";
        objectArray[57] = "J\u0015SG\u001a\u0005O]\u001d\\c\u022dp\u0015^K\u0000AHE\u0005F\u0018";
        objectArray[58] = ",$y\u00061\u0003e)9\u0018\r\u00f2\u001d8x\u0005dK +&\u001f49";
        objectArray[59] = "m\u000f\u001f0R}hGQ++\u01a2W\u000f\u0012<H9o_I1P";
        objectArray[60] = "r[ic\u0015\u001a'Jb|s\u001auMGp\t\u0018sMjv\u0015\u001c|js|\u001e\u0019\u0018\rn(\u0002O&\nt \u0001urNn)K\u0017$Pejs";
        objectArray[61] = "\u0001/]1\u000b#T>V.m#\u00069~%\u00151\u0017E\u0002{\u0012'\ry\u00042\u000etk";
        objectArray[62] = "\u001e\u0016g\u0018(!\u001b^)\u0003Q\u00c0$\u0018)\u0007,zEK-\u00004";
        objectArray[63] = "\u0003\\&9\u000fp\u0019Ky\u0007Tv\u001bLzkf\"W\u001c%?1'\u0002\u0015l=\u000f \u0018\u001do\u0007\r~^]'9\ndV^\u001d;T\"\u0016\u0016#<N*\u0015,q;_t\u0001Qm}^#g";
        objectArray[64] = "\u0012Fr.t-@Cf'\u0012}\u001aFw=Lz\u001a\\sA\u007f\"\u0019Cz|vu\u0012Z\u001e";
        objectArray[65] = "b$v6WPj!:}*Td_:4\u0015Zf3awZN";
        Object[] objectArray2 = objectArray;
        objectArray[66] = "5H\u007fq#:8M{#A\u0575[Yov}9$Fex;AbZ~tq?\"\bn'A";
    }

    private static Class calcClass_975(long l, long l2) {
        Class<?> clazz = null;
        int n = EnchantReferenceUtil.calcInt_1361(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EnchantReferenceUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2925(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2926(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2927(long l, long l2) {
        int n = EnchantReferenceUtil.calcInt_1361(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EnchantReferenceUtil.calcClass_975(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EnchantReferenceUtil.calcClass_975(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EnchantReferenceUtil.calcField_2925(clazz3, string2, clazz2)) != null) {
                    EnchantReferenceUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EnchantReferenceUtil.calcField_2926(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EnchantReferenceUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EnchantReferenceUtil.calcClass_975(715572420464017L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2925(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2926(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2927(long l, long l2) {
        int n = EnchantReferenceUtil.calcInt_1361(l, l2);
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
                clazz3 = EnchantReferenceUtil.calcClass_975(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EnchantReferenceUtil.calcClass_975(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EnchantReferenceUtil.calcMethod_2925(clazz, string, clazz2, n2, classArray2)) != null) {
                        EnchantReferenceUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EnchantReferenceUtil.calcClass_975(715572420464017L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EnchantReferenceUtil.calcMethod_2926(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EnchantReferenceUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EnchantReferenceUtil.calcClass_975(715572420464017L, 0L);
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

    private static MethodHandle calcMethodHandle_975(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == 'A' || c == '\u00ef' || c == '\u00c7') {
                field = EnchantReferenceUtil.calcField_2927(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ef' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EnchantReferenceUtil.calcMethod_2927(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1374(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EnchantReferenceUtil.calcMethodHandle_975(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1570(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnchantReferenceUtil.class, "calcObject_1373", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EnchantReferenceUtil.class, "calcObject_1374", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

