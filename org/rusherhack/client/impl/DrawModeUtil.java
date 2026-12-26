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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util3;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class DrawModeUtil
extends ToggleableModule {
    public static DrawModeUtil drawModeUtil;
    private final NullSetting nullSetting;
    private final NumberSetting<Integer> numberSetting;
    private LivingEntity LivingEntity;
    private float[] listOfFloat;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public DrawModeUtil() {
        long l = longValue ^ 0x5F97A140DCCDL;
        DrawModeUtil drawModeUtil = this;
        long cfr_ignored_0 = 0x351AD3ACEB3EB720L ^ l;
        long cfr_ignored_1 = 0x2C918E26D6C31A91L ^ l;
        super("BowAimbot", "Automatically aims your bow", ModuleCategory.COMBAT);
        DrawModeUtil drawModeUtil2 = this;
        drawModeUtil.nullSetting = new NullSetting().calcNullSetting_1((4 ^ 5) != 0, (3 & 4) != 0);
        DrawModeUtil drawModeUtil3 = this;
        long cfr_ignored_2 = 0x74F3D34E808908B1L ^ l;
        long cfr_ignored_3 = 0x20DDE221030BF9BCL ^ l;
        drawModeUtil2.numberSetting = new NumberSetting<Integer>("Extrapolation", "How many ticks in the future to extrapolate", 3 & 4, 2 & 5, (int)longValue_1);
        DrawModeUtil.drawModeUtil = drawModeUtil;
        long cfr_ignored_4 = 0x306E28AFB1DFB909L ^ l;
        DrawModeUtil drawModeUtil4 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(drawModeUtil4, "target", drawModeUtil4::getclass_1309);
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.nullSetting;
        settingArray[5 >> 2] = this.numberSetting;
        this.registerSettings(settingArray);
    }

    public float[] getFloatArray() {
        long l = longValue ^ 0x3A3F36E80E28L;
        return this.listOfFloat;
    }

    public boolean isEnabled_244() {
        long l = longValue ^ 0x40D7320802BEL;
        if (this.listOfFloat != null) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    public LivingEntity getclass_1309() {
        block3: {
            DrawModeUtil drawModeUtil;
            block2: {
                long l = longValue ^ 0x1A5D0A15B529L;
                int[] nArray = AutoTotem.getIntArray_18();
                drawModeUtil = this;
                if (nArray != null) break block2;
                if (!drawModeUtil.isToggled()) break block3;
                drawModeUtil = this;
            }
            DrawModeUtil drawModeUtil2 = drawModeUtil;
            return drawModeUtil2.LivingEntity;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    private LivingEntity getclass_1309_2() {
        var1_1 = DrawModeUtil.longValue ^ 120694943624455L;
        var9_2 = this;
        var10_3 = null;
        var5_4 = 100.0;
        var7_5 = 5 >> 3;
        var8_6 = 2 & 5;
        this = WorldUtils.getEntities().iterator();
        var3_7 = AutoTotem.getIntArray_18();
        block0: while (true) {
            v0 = this;
            while (v0.hasNext()) {
                block28: {
                    block29: {
                        block26: {
                            block27: {
                                block25: {
                                    block23: {
                                        block24: {
                                            block21: {
                                                block22: {
                                                    v1 = (Entity)this.next();
                                                    if (var3_7 == null) {
                                                        if (!(v1 instanceof LivingEntity)) continue block0;
                                                        v1 = var4_9;
                                                    }
                                                    var15_14 = var11_10 = (LivingEntity)v1;
                                                    var14_13 = var9_2.nullSetting;
                                                    v2 = var14_13.calcBool_43((Entity)var15_14);
                                                    if (var3_7 == null) {
                                                        if (v2 == 0) {
                                                            v0 = this;
                                                            continue;
                                                        }
                                                        v2 = var4_9 instanceof Player;
                                                    }
                                                    if (var3_7 != null) break block21;
                                                    if (v2 == 0) break block22;
                                                    var12_11 = (Player)var4_9;
                                                    v2 = (int)var9_2.nullSetting.isEnabled_1194();
                                                    if (var3_7 != null) break block21;
                                                    if (v2 != 0) {
                                                        var18_15 = var12_11;
                                                        var7_5 = (int)RusherHackAPI.getRelationManager().isEnemy(var18_15.method_5477().getString());
                                                    }
                                                }
                                                v2 = var7_5;
                                            }
                                            if (var3_7 != null) break block23;
                                            if (v2 != 0) break block24;
                                            v2 = var8_6;
                                            if (var3_7 == null) {
                                                if (v2 != 0) {
                                                    v0 = this;
                                                    continue;
                                                } else {
                                                    ** GOTO lbl47
                                                }
                                            }
                                            break block23;
                                        }
                                        var21_16 = Globals.Minecraft;
                                        v3 = var21_16.player;
                                        if (var3_7 != null) break block25;
                                        var25_18 = var4_9;
                                        var24_17 = v3;
                                        v2 = (int)((LivingEntity)var24_17).method_6057(var25_18);
                                    }
                                    if (v2 == 0) {
                                        v0 = this;
                                        continue;
                                    }
                                    var28_19 = Globals.Minecraft;
                                    v3 = var28_19.player;
                                }
                                var31_20 = v3;
                                var34_8 = var4_9;
                                v4 = ((Entity)var31_20).method_33571().method_1022(var34_8.method_73189());
                                if (var3_7 != null) break block26;
                                if (v4 < var5_4) break block27;
                                v5 = var7_5;
                                if (var3_7 != null) break block28;
                                if (v5 == 0) break block29;
                                v5 = var8_6;
                                if (var3_7 != null) break block28;
                                if (v5 != 0) break block29;
                            }
                            v4 = var12_12;
                        }
                        var5_4 = v4;
                        var10_3 = var11_10;
                    }
                    v5 = var8_6 = var7_5;
                }
                if (var3_7 != null) break block0;
                continue block0;
            }
            break;
        }
        return var10_3;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate eventUpdate) {
        LocalPlayer class_7462;
        int[] nArray;
        DrawModeUtil drawModeUtil;
        block8: {
            boolean bl;
            block7: {
                long l = longValue ^ 0x479CAC088BB8L;
                drawModeUtil = object;
                Object var7_4 = null;
                DrawModeUtil drawModeUtil2 = drawModeUtil;
                drawModeUtil2.LivingEntity = var7_4;
                drawModeUtil.listOfFloat = null;
                nArray = AutoTotem.getIntArray_18();
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = class_3102.player;
                bl = ChatTypeDecoration.method_6115();
                if (nArray != null) break block7;
                if (!bl) {
                    return;
                }
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                class_7462 = MonsterRoomFeature.player;
                if (nArray != null) break block8;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveAllCommand.player;
                InteractionHand class_12682 = class_7464.method_6058();
                LocalPlayer class_7465 = class_7462;
                ItemStack class_17992 = ((LivingEntity)class_7465).method_5998(class_12682);
                bl = ItemUtils.isRangedWeapon(class_17992);
            }
            if (!bl) {
                return;
            }
            DrawModeUtil drawModeUtil3 = drawModeUtil;
            LivingEntity class_13092 = drawModeUtil3.getclass_1309_2();
            DrawModeUtil drawModeUtil4 = drawModeUtil3;
            drawModeUtil4.LivingEntity = class_13092;
            DrawModeUtil drawModeUtil5 = drawModeUtil3;
            class_7462 = drawModeUtil5.LivingEntity;
        }
        if (nArray == null) {
            if (class_7462 == null) {
                return;
            }
            DrawModeUtil drawModeUtil6 = drawModeUtil;
            class_7462 = drawModeUtil6.LivingEntity;
        }
        LocalPlayer class_7466 = class_7462;
        DrawModeUtil drawModeUtil7 = drawModeUtil;
        int n = (Integer)drawModeUtil7.numberSetting.getValue();
        LivingEntity class_13093 = drawModeUtil7.LivingEntity;
        Vec3 VanillaChestLoot = ((Entity)class_7466).method_5829().method_1005();
        eventUpdate = Vec3Util3.calcclass_243_2(VanillaChestLoot, class_13093, n);
        Object object = RotationUtils.getRotations((Vec3)eventUpdate);
        Object object2 = object;
        Minecraft class_3105 = Globals.Minecraft;
        LocalPlayer class_7467 = class_3105.player;
        object2[3 >> 1] = (float)((double)object2[3 >> 1] + ((Entity)class_7467).method_33571().method_1022((Vec3)eventUpdate) * (double)-0.15f);
        RusherHackAPI.getRotationManager().updateRotation((float)object[3 ^ 3], (float)object[5 >> 2]);
        drawModeUtil.listOfFloat = (float[])object2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    DrawModeUtil.longValue = VectorUtil.calcUtil3_2(8492476953515200032L, -2884623221452108458L, MethodHandles.lookup().lookupClass()).calcLong_10(199051747754576L);
                    DrawModeUtil.listOfObject = new Object[92];
                    DrawModeUtil.listOfString_2 = new String[92];
                    DrawModeUtil.doVoid_222();
                    DrawModeUtil.map = new HashMap<K, V>(13);
                    var5 = DrawModeUtil.longValue ^ 132147894281324L;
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
                    var14_3 = new String[5];
                    var12_4 = 0;
                    var11_5 = "\u00f5\u0082\u00da\u00cb\u00acF\u00d5Iv\u009d\u0006^\u0088\u0016p\u00c5\u0018\u00b8\u00c5\u00e7\u00af\u00f4\u0016\b{6\u00fe\u00e0\u00079\u00b8?\u0091N ;`_\u00f4\u00da5 \u0016\u00b7\u00a2\r\u00ce\u0007\u00d0\u00f2\u00f0\u00edo\u00c4\u0087N\u00bb\\\u00de\u00bf\u00ae&`\u00904P\u0004\u00f8\u00ef\u00a7N\u00d9\u00d4[";
                    var13_6 = "\u00f5\u0082\u00da\u00cb\u00acF\u00d5Iv\u009d\u0006^\u0088\u0016p\u00c5\u0018\u00b8\u00c5\u00e7\u00af\u00f4\u0016\b{6\u00fe\u00e0\u00079\u00b8?\u0091N ;`_\u00f4\u00da5 \u0016\u00b7\u00a2\r\u00ce\u0007\u00d0\u00f2\u00f0\u00edo\u00c4\u0087N\u00bb\\\u00de\u00bf\u00ae&`\u00904P\u0004\u00f8\u00ef\u00a7N\u00d9\u00d4[".length();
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
                        var14_3[var12_4++] = DrawModeUtil.calcString_152(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00e1]\u00b3t\u0099.\u0012\u00c0\u00d4e!\u0097\u0084\u00cf\u0013\u0010\u00ec[\u00df\u00bcA\u00b7M\u00f2z\u00e40\u00b7Dr\u00c1nL\u00b4/\u00d3'CSVD>\u0093\u000b\u00a9\u00fd\u00de\u00a7\u00f2#\u0083\u00ba;`\u0085\u0001\u00b8\u009b\u0090\u001f\u00faq\u00bdc\u001a5[\u00a0\u008a\u00ea|\u00ef8(\u00dc\\Y\u0092\u0004\u009b\u00f4\"!>\u001d\u009dG<2?\u00f9\tx\u00ab'\u0095\u00b5\u0095\f\u00a7d\u00cf\u0003m\u009f]\u00a5\u0019\u00dan\u000bO\u00fc;\u0016\u0010\u00fa5y\u00d7J}'\u00f8\u001b\u0092\u00b5\u00c6\u00f0";
                        var13_6 = "\u00e1]\u00b3t\u0099.\u0012\u00c0\u00d4e!\u0097\u0084\u00cf\u0013\u0010\u00ec[\u00df\u00bcA\u00b7M\u00f2z\u00e40\u00b7Dr\u00c1nL\u00b4/\u00d3'CSVD>\u0093\u000b\u00a9\u00fd\u00de\u00a7\u00f2#\u0083\u00ba;`\u0085\u0001\u00b8\u009b\u0090\u001f\u00faq\u00bdc\u001a5[\u00a0\u008a\u00ea|\u00ef8(\u00dc\\Y\u0092\u0004\u009b\u00f4\"!>\u001d\u009dG<2?\u00f9\tx\u00ab'\u0095\u00b5\u0095\f\u00a7d\u00cf\u0003m\u009f]\u00a5\u0019\u00dan\u000bO\u00fc;\u0016\u0010\u00fa5y\u00d7J}'\u00f8\u001b\u0092\u00b5\u00c6\u00f0".length();
                        var10_7 = 72;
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
                        var14_3[var12_4++] = DrawModeUtil.calcString_152(var15_9).intern();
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
            DrawModeUtil.listOfString = var14_3;
            DrawModeUtil.listOfString_1 = new String[5];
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
        var2_12 = -7672149853482856123L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        DrawModeUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        DrawModeUtil.listOfString_2[1] = "java/lang/Float";
        DrawModeUtil.listOfString_2[2] = "java/lang/Void";
        DrawModeUtil.listOfString_2[10] = "java/lang/Double";
        DrawModeUtil.listOfString_2[17] = "java/lang/Integer";
        DrawModeUtil.listOfString_2[23] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_123(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_152(byte[] byArray) {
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

    private static String calcString_153(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1CDB;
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
            DrawModeUtil.listOfString_1[n2] = DrawModeUtil.calcString_152(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_264(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DrawModeUtil.calcString_153(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_278(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_242(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 25;
            case 2 -> 21;
            case 3 -> 39;
            case 4 -> 28;
            case 5 -> 40;
            case 6 -> 38;
            case 7 -> 11;
            case 8 -> 54;
            case 9 -> 5;
            case 10 -> 45;
            case 11 -> 60;
            case 12 -> 26;
            case 13 -> 31;
            case 14 -> 13;
            case 15 -> 56;
            case 16 -> 16;
            case 17 -> 37;
            case 18 -> 63;
            case 19 -> 3;
            case 20 -> 48;
            case 21 -> 24;
            case 22 -> 22;
            case 23 -> 36;
            case 24 -> 52;
            case 25 -> 49;
            case 26 -> 12;
            case 27 -> 30;
            case 28 -> 43;
            case 29 -> 58;
            case 30 -> 9;
            case 31 -> 6;
            case 32 -> 50;
            case 33 -> 57;
            case 34 -> 7;
            case 35 -> 46;
            case 36 -> 1;
            case 37 -> 15;
            case 38 -> 59;
            case 39 -> 20;
            case 40 -> 8;
            case 41 -> 34;
            case 42 -> 14;
            case 43 -> 33;
            case 44 -> 17;
            case 45 -> 51;
            case 46 -> 42;
            case 47 -> 27;
            case 48 -> 44;
            case 49 -> 19;
            case 50 -> 61;
            case 51 -> 0;
            case 52 -> 4;
            case 53 -> 23;
            case 54 -> 35;
            case 55 -> 18;
            case 56 -> 29;
            case 57 -> 2;
            case 58 -> 32;
            case 59 -> 62;
            case 60 -> 53;
            case 61 -> 10;
            case 62 -> 41;
            default -> 55;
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
        DrawModeUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_222() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@o6R=p\\u4\u000e'dLv\u007f\u001f#lJs%R.uF3\"\u0005<qJp\u007f5\u001dj[|%\u0015 kb|?\u001d(`]";
        objectArray[1] = Float.TYPE;
        DrawModeUtil.listOfString_2[1] = "java/lang/Float";
        objectArray[2] = Void.TYPE;
        DrawModeUtil.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u001c\u0014\t\u0004e\u0013\u001c\u0014\u001eXi\u001c\u0006_\u001eFi\t\u0001.J\u001e>";
        objectArray[4] = "\u0002$ m\u0013\u0006\u0002$71\u001f\t\u0018o7/\u001f\u001c\u001f\u001eeqHW";
        objectArray[5] = ">NR@>\u000b>NE\u001c2\u0004$\u0005E\u00022\u0011#t\u0017Yj[";
        objectArray[6] = "\u0000\u0005\u0016o\u0006}\u001c\u001f\u00143\u001ci\f\u001c_\"\u0018a\n\u0019\u0005o\u001de\u001f\u001b_ ";
        objectArray[7] = "PY2\u0017\t\u001aLC0K\u0013\u000e\\@{Z\u0014\u001dZ\u0005&\\\u000f\u001bVE2\u00175\u001aRI0K(\nK_<W\u001c";
        objectArray[8] = "8q";
        objectArray[9] = "\r\\4\u00030}\r\\#_<r\u0017\u0017#A<g\u0010fr\u0019n";
        objectArray[10] = Double.TYPE;
        DrawModeUtil.listOfString_2[10] = "java/lang/Double";
        objectArray[11] = "o6.2K*o69nG%u}9pG0r\fi-\u0016";
        objectArray[12] = "_K$i\u000b\u0011CQ&5\u0011\u0005SRm$\u0016\u0016U\u00170\"\r\u0010YW$i*\u0001DM*)\u001e";
        objectArray[13] = "f\bf\n!_m\u0007wE@Qf\fs\u001f";
        objectArray[14] = "[t$x\u00078[t3$\u000b7A?3:\u000b\"FNbeR";
        objectArray[15] = "EteN\u0002<Yng\u0012\u0018(Im,\u0003\u001c OhvN\u0466";
        objectArray[16] = "\u000b!\u0014\u007f([\u000b!\u0003#$T\u0011j\u0003=$A\u0016\u001bQbu\u000b";
        objectArray[17] = Integer.TYPE;
        DrawModeUtil.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "Y\u0015;Fn\rY\u0015,\u001ab\u0002C^,\u0004b\u0017D/~]2";
        objectArray[19] = "Xh)^D;Sg8\u0011#9Fl8Z\u0018";
        objectArray[20] = "^$e{'GB>g'=SR=,69[T8v{4BXxw!<^BxP:!SE?m;\u0000FX:q";
        objectArray[21] = "Rz";
        objectArray[22] = ":<X\r4\u0005&&ZQ.\u00116%\u0011@*\u00190 K\r'\u0000<`JW/\u001c&`vW#\u001d\u0000:VO5";
        objectArray[23] = Boolean.TYPE;
        DrawModeUtil.listOfString_2[23] = "java/lang/Boolean";
        objectArray[24] = "a}Mz\u0018s}gO&\u0002gmd\u00047\u0006oka^z\u000bvg!x!\u0019nk}b5\tmO_c";
        objectArray[25] = "\u0010g7aB>\f}5=X*\u001c~~,\\\"\u001a{$aY&\u000fy~\u01e2";
        objectArray[26] = "\b2";
        objectArray[27] = "\r\u001e\u001a% =\u0011\u0004\u0018y:)\u0001\u0007Sh>!\u0007\u0002\t%38\u000bB:g=*\u0003\u0000\u000e";
        objectArray[28] = ">d\u001d\u000b\u0003\u0011>d\nW\u000f\u001e$/\nI\u000f\u000b#^X\u0017WO";
        objectArray[29] = "\u001aI\u0010A\u0010!\u0006S\u0012\u001d\n5\u0016PY\f\u000e=\u0010U\u0003A\u000b9\u0005WY\u0268";
        objectArray[30] = "8\\\u0004pX?$F\u0006,B+4EM=F#2@\u0017pK:>\u0000\u0016*C&$\u000041X&3{\u00177F9";
        objectArray[31] = "\u0014XR}9j\nPH2[v\rM";
        objectArray[32] = "h\u000e:%]#t\u00148yG7d\u0017shC?b\u0012)%N&nR.r\\\"b\u0011sB}3k\u001d)b@8J\u001d3jH3u";
        objectArray[33] = "\u0017uVh\u000fE\u001czG'r]\u000f}Nn";
        objectArray[34] = "/t`W\u0019o1|z\u0018~n gwBXh";
        objectArray[35] = "dE>\u001d,\u000bdE)A \u0004~\u000e)_ \u0011y\u007f{\u0005tU";
        objectArray[36] = "}5wN`\u001a}5`\u0012l\u0015g~`\fl\u0000`\u000f1U;B";
        objectArray[37] = "\u001f`\u0018Vg`\u0003z\u001a\n}t\u0013yQ\u001by|\u0015|\u000bVte\u0019<\u0019\u001dta\u0005`\u001aVxz\u0014g\u0013\u001d;A\u001fu\u0018\u0014pt\u0012~\u001a5zq\u0005~\u001a";
        objectArray[38] = "\u001fL ]n0\u0003V\"\u0001t$\u0013Ui\u0010p,\u0015P3]u(\u0000Ri\u01db";
        objectArray[39] = "3\u0004\"37b/\u001e o-v?\u001dk~)~9\u001813$g5X6d6c9\u001bkT\u0003~9\u001a!O p5\u00051o<3\u001d\u0015&x6d3\u0004";
        objectArray[40] = "cIy\u0019\u0005c\u007fS{E\u001fwoP0T\u001b\u007fiUj\u0019\u0016fe\u0015xR\u0016byI{\u0019\u001ayhNrRY[c_k[\u0012UmO{P\u0018du";
        objectArray[41] = "\u0012yA,U\u0005\u000ecCpO\u0011\u001e`\baK\u0019\u0018eR,F\u0000\u0014%@gF\u0004\byC,J\u001f\u0019~Jg\t=\u0012oSnB";
        objectArray[42] = "9or3\u0014/\u0010Vn)\u0016s\nB~*]b\rQxo\u0000d\u0016Wt/\u0014/1Fi5\u001ao\u0005\u0018";
        objectArray[43] = "Pn\u007fR\u007fTLt}\u000ee@\\w6\u001fbSZ2{\u0013`L^r|RlSXiu\u0019cU\u0011Ol\u000edOX_y\fyTMy";
        objectArray[44] = "\u001c\u0012\u0014\u000b\u0015\f\u0000\b\u0016W\u000f\u0018\u0010\u000b]F\u000b\u0010\u0016\u000e\u0007\u000b\u0438";
        objectArray[45] = "0\bHcXt,\u0012J?B`<\u0011\u0001.Fh:\u0014[cKq6T](De:\b\u0001\tX`(7@)O";
        objectArray[46] = "P\u00023;URW\u00142R\u0019D\u0001\u0012%?>[\u0011\u0012%3\u0003Zm\n`3]BU\u001c>*dMT\u001a`,\\[\n\u0003Yk\nZ\t\u001ch#\u000f\u0005\u001d{";
        objectArray[47] = "\u0004s]r\u007f\u0000\u0004:\u0002-G\u001cS4\u0002++.\u0000p_sG\u001bX/\u0001p5C\u0004!\u0005L(\u0019Ss\t'zI\u000e#b";
        objectArray[48] = "G\f}+-<GE\"t\u0015 \u0010K\"ry\u0012@\u0006s%\u0015~A\n|m(5\u0016\t3\u0015)x@T?ek:D\u000bB";
        objectArray[49] = "\u001cf\n[3\u0016]?\u0011\u0004R\u04d1 d\u001cG6MG\"\b[>";
        objectArray[50] = "m5R\u001aI8,lIE(\u026dQgV\u001f\u0010l-kT\u0012P";
        objectArray[51] = "\u001d\u0018q<us\\Ajc\u0014\u03f3!Dc0nr\u0010M1#(";
        objectArray[52] = "5,[3;lmpU7\u0007{:6\\7kIhq\u0005`6\u001ei{C=xx00\u0002+\u0007";
        objectArray[53] = "\u0014bs,fm\u00197k!\u000f)\u00116d1H9x9p;~m\u0012;|91W\u0014bs,fm\u00197k!\u000f";
        objectArray[54] = "?=8Dh\"urx\u001fX\u0000\u0003G\t3\u0004K?=8Dh\"urx\u001f";
        objectArray[55] = "0?\u001c\u00199\u000bit]\u000fF\bcr\u0003\u0013*:76YNFS?q\u000e\u000b \nt0\u0018ty\rog\u0006\u0013x]71c";
        objectArray[56] = "#^q2bK:\u0011-aRH-R\u0006l.F<O&qRC;B{j-\u001e}\u001er\n";
        objectArray[57] = "$\u0019692Pg\u001d=`\n]z\rck]\n$Z;\u00070\b$^?~0A{\u0001";
        objectArray[58] = "5\u00169\u001b@M4\u0004\u007fH'\u001ch\u0013_MC\u000eho0DW\u001d?V1^BB\u0005";
        objectArray[59] = "\u0001\u0017\u000e\u0016M%\u0001^QIu9VPQO\u0019\u000b\u0000\u0017\f\u0017L\\\u0005\u001dNE\n:\\V\u000fSu";
        objectArray[60] = "\"x\u0018{\rzc!\u0003$l\u0171\u001e{_e\npu:\u0006~U";
        objectArray[61] = "9\u0017KUV5?\u0006RE/\u0382PR\u0002XB86\u000bI\u0019TG:\n]\u0017B-?\u001cN\u0016/,9\u000bB\u001dE.5\t\r'\u0011v/\u0001LAH=n\u00173";
        objectArray[62] = "\u001eK;\u0005G\u001b\u001e\u001d>\n~\u0001\u0000k>\u0006\u001b\u0011{C&\u0002\u0000_C\u001a$U\u001e`\u0014F5P\u0015\u000bF\u0016h\u0000~";
        objectArray[63] = "~kS=!\u0010)*G5_\rt RWn\u000bi>\u0014no\u0011|a.";
        objectArray[64] = ">->K$-7\u007f-\rNr]%2V- /}nX)\u001c2'9\n%w`wdZN";
        objectArray[65] = "=\"\u0003)6\t|{\u0018vW\u000b\u0001v\u00016<\u00018w\u001b)5bjg\u0002$4[k}\u001d-W";
        objectArray[66] = "=)8UV\u00190| X?B7e\fL[^<\u00199LXRks;@Z\u001dQ";
        objectArray[67] = "\u0006fZg&4\u0003pIfK;\u0001|T0'\tQ0\u000efK7\u0007?\n;;#\u000b;ZW";
        objectArray[68] = "*\u0015\u0006\n\u0010F~H\u0013U.]?/\u0014QAQ(*\u0010^V[\"uA\n\u0013_9\u0005\u0003H\u0017\u0000D\u001a\u001dZ\u0015W/HM\u0007E<";
        objectArray[69] = "r\u000fP@\u001e/3VK\u001f\u007f\u01cbNZNHO)$_X[N";
        objectArray[70] = "\u0006.F\u0012\u007f+[h\u001a\u001b\u001f5\u001e8PKc3\u0018UM\u0019b>\u001c.\u001aXv6b";
        objectArray[71] = "gZ?b\u0018F`\u001a2a%Ev\u000fb YRa;n'Y^}\u000fx[YG~Y=cX\u0005$\u000e\u0003bKY\u007f\u00072*N\u0006k`";
        objectArray[72] = "Cf.vJY\\+,|8\u0007Af\u0019zD\u0001P{${}\u0001Js,pBh\u0011c)t\t\u0006\u0016u(\u001d";
        objectArray[73] = "CH*\u0019G\u0002\\M\"\u001f5\u01e6#H?LX\u0011SCz\u001f\r|";
        objectArray[74] = "\u0014|cik\u001c\u000b&6c\f\u001e\u001ecjg`,N#5?\f\u0003\u001c%xgn\u001cIu1\u0000";
        objectArray[75] = "T}Od\u0000tKqHoli)$Qd\u0012z\u0011}S3\fEL?FsS}\u0015=\u0011ml";
        objectArray[76] = "}Yq\\\u0004W}\u0010.\u0003<K*\u001e.\u0005Pyy[w_<A'\u000fu\tW\u0013wR%b";
        objectArray[77] = "Xt?hUh\u000f5+`+sV4\u0004o[o? \"o\u0010xTrr2@\u0013";
        objectArray[78] = "dE\"[HmxU`Q.\u019e\u0019LhLPc%\u0005kKA\u0002";
        objectArray[79] = "\u0013W|9{\u001bZT{(\u001a]\u0007Jq<fJ\u0010kq*~Kj\u0014p7t\u001dS\u0015j\"+'\u000f[y9%\u001fVY.'\u001a]Z\u001an)\"E\u0011Y/G#I\fAwvkLSU\u0010";
        objectArray[80] = "\u0014oqS,I\u001d=b\u0015F\u0474wj{D}\u0013\u001c8+\u0019-x\u0018ev\u0012-\u0013J5+BF\u001b\u001doaCw\u0012O|')";
        objectArray[81] = "_9\u001efV5Vk\r <\u0256<<\u0014q\u0007oWnD,W\u0004";
        objectArray[82] = "(\u001fW\u000b1@(V\bT\t\\\u007fX\bRen,\u001cU\u0005\t\u0002.\u0019VM4Iy\u001a\u00195";
        objectArray[83] = "`\u001f\u00059rst\u0013\u0001i\u001efd\bZ`rT0L\u0002:\u001e=8\u000bWxxdsJA\u0007";
        objectArray[84] = "u\u007f5^8\u0002j27TJ\\w\u007f\u0002X.Zfb?S\u000fZ|j7X03\u007fn;[sH\u007f8>TJ";
        objectArray[85] = "~\u001c}B_)oJbG-4~\rF\u0018Q2o\u0010{\u0019V[-@c\u0012R=t\u000b\"\u0004-6o\u0012$@Q:m\u001fd\u007f";
        objectArray[86] = "&~qbC\u0013g'j=\"\u04ca\u001a+oj\u0012\u0015p.yy\u0013x";
        objectArray[87] = "\u001a:.\u000bD/\u0007jmF/<\u0018Y1[@9\u000eiV[O0Xn=\t\u001fm\b\u0005";
        objectArray[88] = "3\u0015%BJo4Dg\\3c:\u007f X\u00028i\u001cc\\\ta";
        objectArray[89] = "nPgF\t}r@%Lo\u03da\u0013]/\u0005\u0014t|A?G\u001e";
        objectArray[90] = "Uo!N\u00035J:q\u0007d8@|@@\u001e6Ko\u001bY\u001a>S?#\u0000\u0018iM\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[91] = "[H <O$B\\34(f%U72Vu\u001d\f5eHJ@N %\u0017r\u0019Lw;(";
    }

    private static Class calcClass_213(long l, long l2) {
        Class<?> clazz = null;
        int n = DrawModeUtil.calcInt_242(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DrawModeUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_639(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_640(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_641(long l, long l2) {
        int n = DrawModeUtil.calcInt_242(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DrawModeUtil.calcClass_213(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DrawModeUtil.calcClass_213(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DrawModeUtil.calcField_639(clazz3, string2, clazz2)) != null) {
                    DrawModeUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DrawModeUtil.calcField_640(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DrawModeUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DrawModeUtil.calcClass_213(964617270613713L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_639(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_640(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_641(long l, long l2) {
        int n = DrawModeUtil.calcInt_242(l, l2);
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
                clazz3 = DrawModeUtil.calcClass_213(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DrawModeUtil.calcClass_213(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DrawModeUtil.calcMethod_639(clazz, string, clazz2, n2, classArray2)) != null) {
                        DrawModeUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DrawModeUtil.calcClass_213(964617270613713L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DrawModeUtil.calcMethod_640(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DrawModeUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DrawModeUtil.calcClass_213(964617270613713L, 0L);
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

    private static MethodHandle calcMethodHandle_213(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cf' || c == 'z' || c == '\u00ef' || c == 'S') {
                field = DrawModeUtil.calcField_641(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ef' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DrawModeUtil.calcMethod_641(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_265(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DrawModeUtil.calcMethodHandle_213(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_279(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DrawModeUtil.class, "calcObject_264", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DrawModeUtil.class, "calcObject_265", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

