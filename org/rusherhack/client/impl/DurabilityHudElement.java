/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ColorSetting9;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class DurabilityHudElement
extends ShortListHudElement {
    private final ColorSetting colorSetting;
    private final DecimalFormat decimalFormat;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private String calcString_579(ItemStack object) {
        Object durabilityHudElement2;
        long l = longValue ^ 0x7D20DE05518EL;
        Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
        DurabilityHudElement durabilityHudElement = durabilityHudElement2;
        durabilityHudElement2 = object;
        object = durabilityHudElement;
        Object durabilityHudElement3 = durabilityHudElement2;
        int n = ((ItemStack)durabilityHudElement3).method_7963();
        if (settingArray == null) {
            if (n == 0) {
                long cfr_ignored_0 = 0x2BB4EA95EF720FAEL ^ l;
                return "N/A";
            }
            n = ((Boolean)((DurabilityHudElement)object).booleanSetting_1.getValue()).booleanValue() ? 1 : 0;
        }
        if (settingArray == null) {
            if (n != 0) {
                Object durabilityHudElement4 = durabilityHudElement2;
                return ((DurabilityHudElement)object).decimalFormat.format(ItemUtils.getDurability((ItemStack)durabilityHudElement4) * 100.0f) + "%";
            }
            Object durabilityHudElement5 = durabilityHudElement2;
            Object durabilityHudElement6 = durabilityHudElement2;
            n = ((ItemStack)durabilityHudElement5).method_7936() - ((ItemStack)durabilityHudElement6).method_7919();
        }
        return String.valueOf(n);
    }

    public DurabilityHudElement() {
        long l = longValue ^ 0x1CDD9BB5BD03L;
        long cfr_ignored_0 = 0x49237F489C235AA7L ^ l;
        super("Durability");
        DurabilityHudElement durabilityHudElement = this;
        long cfr_ignored_1 = 0x4D4BB55480E61908L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Label", (4 ^ 5) != 0);
        DurabilityHudElement durabilityHudElement2 = this;
        long cfr_ignored_2 = 0x3885CD329FE69C83L ^ l;
        long cfr_ignored_3 = 0x24992245D752C8D9L ^ l;
        long cfr_ignored_4 = 0xBEA56A71CF8CEE8L ^ l;
        durabilityHudElement.colorSetting = ((ColorSetting)new ColorSetting9(this, "Color", new Color(3 & 4, 100, 255)).setVisibility(() -> {
            long l = longValue ^ 0x2175C4C400E7L;
            Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
            boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
            if (settingArray == null) {
                if (!bl) {
                    return 5 >> 2;
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((2 & 5) != 0);
        long cfr_ignored_5 = 0x7BFBE9D685435A30L ^ l;
        DurabilityHudElement durabilityHudElement3 = this;
        DurabilityHudElement durabilityHudElement4 = this;
        DurabilityHudElement durabilityHudElement5 = this;
        long cfr_ignored_6 = 0x38700A69E2843A62L ^ l;
        durabilityHudElement5.booleanSetting_2 = new BooleanSetting("Colon", (3 & 5) != 0);
        DurabilityHudElement durabilityHudElement6 = this;
        long cfr_ignored_7 = 0x4302271308DC8D03L ^ l;
        durabilityHudElement4.booleanSetting = new BooleanSetting("Shorten", (3 & 4) != 0);
        DurabilityHudElement durabilityHudElement7 = this;
        long cfr_ignored_8 = 0x327449D7DEB4B831L ^ l;
        durabilityHudElement6.booleanSetting_1 = new BooleanSetting("Percentage", 5 >> 3);
        DurabilityHudElement durabilityHudElement8 = this;
        long cfr_ignored_9 = 0x1F4905FE0E9D73BEL ^ l;
        durabilityHudElement4.booleanSetting_3 = new BooleanSetting("Offhand", 3 >> 2);
        DurabilityHudElement durabilityHudElement9 = this;
        long cfr_ignored_10 = 0x6BB8697C43A797F1L ^ l;
        durabilityHudElement3.decimalFormat = new DecimalFormat("#.#");
        durabilityHudElement3.setDescription(WindowViewHandlerBase.calcString_92("=q\f9\rl\u001bx\u000bp\u0005p\u001d`Iv\u000f9\u001dq\f9\u0000m\ftI{\fp\u0007~Iq\fu\r"));
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.colorSetting;
        settingArray[2 ^ 3] = this.booleanSetting_2;
        settingArray[2] = this.booleanSetting;
        durabilityHudElement3.booleanSetting_4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 & 4] = this.booleanSetting_4;
        settingArray2[2 ^ 3] = this.booleanSetting_1;
        settingArray2[2] = this.booleanSetting_3;
        this.registerSettings(settingArray2);
        DurabilityHudElement durabilityHudElement10 = this;
        durabilityHudElement10.axis.setVisibility(durabilityHudElement10.booleanSetting_3::getValue);
        DurabilityHudElement durabilityHudElement11 = this;
        durabilityHudElement11.booleanSetting.setVisibility(durabilityHudElement11.booleanSetting_3::getValue);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public Component[] getComponents() {
        block16: {
            block14: {
                block15: {
                    var1_1 = DurabilityHudElement.longValue ^ 109036847465821L;
                    var4_2 = this;
                    var10_3 = new ArrayList<MutableComponent>();
                    var7_4 = Style.EMPTY.method_36139(var4_2.colorSetting.getValueRGB());
                    var3_5 = PlayerviewHudElement.getSettingArray_25();
                    if (((Boolean)var4_2.booleanSetting_2.getValue()).booleanValue()) {
                        6802372671730864582L ^ var1_1;
                        v0 = ": ";
                    } else {
                        v0 = " ";
                    }
                    var6_6 = v0;
                    var11_7 = Globals.Minecraft;
                    var14_8 = var11_7.player;
                    var5_9 /* !! */  = ((LivingEntity)var14_8).method_6047();
                    var17_10 = Globals.Minecraft;
                    var20_11 = var17_10.player;
                    var8_12 = ((LivingEntity)var20_11).method_6079();
                    var9_13 = Component.method_43473();
                    v1 = (Boolean)var4_2.booleanSetting_4.getValue();
                    if (var3_5 != null) break block14;
                    if (!v1) break block15;
                    v2 = var4_2;
                    if (var3_5 != null) ** GOTO lbl39
                    if (((Boolean)v2.booleanSetting_3.getValue()).booleanValue()) {
                        if (((Boolean)var4_2.booleanSetting.getValue()).booleanValue()) {
                            1230321437184190925L ^ var1_1;
                            v3 = "Main";
                        } else {
                            3994173354864150858L ^ var1_1;
                            v3 = "Mainhand";
                        }
                    } else {
                        v2 = var4_2;
lbl39:
                        // 2 sources

                        v3 = v2.getDisplayName();
                    }
                    this = v3;
                    var9_13.method_10852((Component)Component.method_43470((String)((String)this + var6_6)).method_27696(var7_4));
                }
                v4 = var10_3;
                if (var3_5 != null) break block16;
                var24_14 = var5_9 /* !! */ ;
                var23_15 = var4_2;
                v4.add(var9_13.method_27693(var23_15.calcString_579(var24_14)));
                v1 = (Boolean)var4_2.booleanSetting_3.getValue();
            }
            if (v1) {
                this = Component.method_43473();
                v5 = (Boolean)var4_2.booleanSetting_4.getValue();
                if (var3_5 == null) {
                    if (v5) {
                        if (((Boolean)var4_2.booleanSetting.getValue()).booleanValue()) {
                            6833878865104152168L ^ var1_1;
                            v6 = "Off";
                        } else {
                            4195738962605698349L ^ var1_1;
                            v6 = "Offhand";
                        }
                        var5_9 /* !! */  = v6;
                        this.method_10852((Component)Component.method_43470((String)((String)var5_9 /* !! */  + var6_6)).method_27696(var7_4));
                    }
                    var28_16 = var8_12;
                    var27_17 = var4_2;
                    v5 = var10_3.add(this.method_27693(var27_17.calcString_579(var28_16)));
                }
            }
            v4 = var10_3;
        }
        return v4.toArray(new Component[3 & 4]);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        DurabilityHudElement.longValue = VectorUtil.calcUtil3_2(784759700024183264L, 6607031963598111689L, MethodHandles.lookup().lookupClass()).calcLong_10(127972535397217L);
                        DurabilityHudElement.listOfObject = new Object[86];
                        DurabilityHudElement.listOfString_2 = new String[86];
                        DurabilityHudElement.doVoid_662();
                        DurabilityHudElement.map = new HashMap<K, V>(13);
                        var11 = DurabilityHudElement.longValue ^ 95269831091570L;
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
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = ";\u00f5\u0089T\u00ac\u0095\u0004v\u00ed}f\u0098\u001d2\u00b7\u0087\u0010V\u000f\u00faS\u00d3?\u00a6Bj$Q\u00d3\u00841\u00cb\u00dd\u0018M\u0089\u00dc\u00d4oX\u00aco\u00b3\u00a7R\u00b5}\u0089\u00be\u00c5\u00e9\u0004\u00f2\u000b0\u0001Iv\u0010\u00ad\u00ffe\u0002\u00d6&\u00af\u00ae\t\u00e9\u0099\u00d9V\u0093b\u00ea\u0010\u00d3\u00d4\u0099\u00fd\u00edo\u00d9\u008a\u00a9\u00dd\u00e5\u00c5Mu\u00e4\u00e5\u0018\u00f7\u00c1\u0007\u00d3\u0087\u00ec\u00cb\nih\u008c\u0088\u00e29ouV\u0091\u0010\u00fd\u00c5\u00a1.8\u0010\u00d1C\u00059\u00d6S\u00a3e\u008e\u00a6\u00be<y\u0015O\u00bc@\u00e8\u0086\u0091\u000e(W\u0097A\b\u00b5\u00ff\u00b5\u00d4[\u00d1\u0086qa\u00eb\u00a8\u00dd}\u00eaf\u0010\u008d\u00df\u008cXzc\u00c3%\u00a5J\u00f0q\u0082K\b\u001a\u00d7\u00faq\u00a22}\r\u001c\u0091\u0015( \u00f4\u00e3\u0092}\u0005o\u00aa\u009e\u00a9\u008f%\u0010\u00e3\u00f0\u00d3l\u001b \u00be?~\u0098\u0013\u00edn\u00b6\u00ba\u00f4 S'\u00fdjS\n\u00ef6\u00a9\u001cb\u00aa\u0084\u00db5\u001cJOs\u00c1oF\u00ff5\u0001\u007f\u00ebk\u0010\u00fdR\u00d9\u0010\u007f%\u00ed \u0090d\u0099?6\b4 \u00c4\u00c5\u00ac\u00af\u0010]G\u0091\u00f4\u0085\u0094|\u0090\u00b2,\u00e8\u00a9\u0012\u00f7\u00d5g\u0010\u00a1x4l|Z\u00eeZ\u00e7\u00a1]1\u0012\u009c\u00fd\u00a4";
                        var19_6 = ";\u00f5\u0089T\u00ac\u0095\u0004v\u00ed}f\u0098\u001d2\u00b7\u0087\u0010V\u000f\u00faS\u00d3?\u00a6Bj$Q\u00d3\u00841\u00cb\u00dd\u0018M\u0089\u00dc\u00d4oX\u00aco\u00b3\u00a7R\u00b5}\u0089\u00be\u00c5\u00e9\u0004\u00f2\u000b0\u0001Iv\u0010\u00ad\u00ffe\u0002\u00d6&\u00af\u00ae\t\u00e9\u0099\u00d9V\u0093b\u00ea\u0010\u00d3\u00d4\u0099\u00fd\u00edo\u00d9\u008a\u00a9\u00dd\u00e5\u00c5Mu\u00e4\u00e5\u0018\u00f7\u00c1\u0007\u00d3\u0087\u00ec\u00cb\nih\u008c\u0088\u00e29ouV\u0091\u0010\u00fd\u00c5\u00a1.8\u0010\u00d1C\u00059\u00d6S\u00a3e\u008e\u00a6\u00be<y\u0015O\u00bc@\u00e8\u0086\u0091\u000e(W\u0097A\b\u00b5\u00ff\u00b5\u00d4[\u00d1\u0086qa\u00eb\u00a8\u00dd}\u00eaf\u0010\u008d\u00df\u008cXzc\u00c3%\u00a5J\u00f0q\u0082K\b\u001a\u00d7\u00faq\u00a22}\r\u001c\u0091\u0015( \u00f4\u00e3\u0092}\u0005o\u00aa\u009e\u00a9\u008f%\u0010\u00e3\u00f0\u00d3l\u001b \u00be?~\u0098\u0013\u00edn\u00b6\u00ba\u00f4 S'\u00fdjS\n\u00ef6\u00a9\u001cb\u00aa\u0084\u00db5\u001cJOs\u00c1oF\u00ff5\u0001\u007f\u00ebk\u0010\u00fdR\u00d9\u0010\u007f%\u00ed \u0090d\u0099?6\b4 \u00c4\u00c5\u00ac\u00af\u0010]G\u0091\u00f4\u0085\u0094|\u0090\u00b2,\u00e8\u00a9\u0012\u00f7\u00d5g\u0010\u00a1x4l|Z\u00eeZ\u00e7\u00a1]1\u0012\u009c\u00fd\u00a4".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = DurabilityHudElement.calcString_580(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0004;\u00cd_\u00a4\u00c0\u00ed\u00af\u001a&`};\u0011\u009d\u00b9\u0010>\u00e3g\u0011:\u0000\u009a\u00d4\u00f7\u000f\u00a2D\u0086\u001f\u00eaA";
                            var19_6 = "\u0004;\u00cd_\u00a4\u00c0\u00ed\u00af\u001a&`};\u0011\u009d\u00b9\u0010>\u00e3g\u0011:\u0000\u009a\u00d4\u00f7\u000f\u00a2D\u0086\u001f\u00eaA".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = DurabilityHudElement.calcString_580(var21_9).intern();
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
                DurabilityHudElement.listOfString = var20_3;
                DurabilityHudElement.listOfString_1 = new String[15];
                DurabilityHudElement.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00ee\u009d\u00e0\u00996\u0081)~\u008d\u00d1c\u00ffz]\u0091H";
                var5_15 = "\u00ee\u009d\u00e0\u00996\u0081)~\u008d\u00d1c\u00ffz]\u0091H".length();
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
        DurabilityHudElement.listOfLong = var6_12;
        DurabilityHudElement.listOfInteger = new Integer[2];
        DurabilityHudElement.listOfString[3] = "\u00d9\u0090D&\u00b1WVx";
        DurabilityHudElement.listOfString[5] = "\u00db\u0084\u00be:g.\u00fb9\u00c0\u00d6EN\u00f8\tUw";
        DurabilityHudElement.listOfString[8] = "\u00cc!\u00cb\u00aa\u00f9n\u0098\u00d6";
        DurabilityHudElement.listOfString_2[1] = "java/lang/Integer";
        DurabilityHudElement.listOfString_2[8] = "java/lang/Boolean";
        DurabilityHudElement.listOfString_2[12] = "java/lang/Float";
        DurabilityHudElement.listOfString_2[14] = "java/lang/Double";
        DurabilityHudElement.listOfString_2[18] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_304(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_580(byte[] byArray) {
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

    private static String calcString_581(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B53;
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
            DurabilityHudElement.listOfString_1[n2] = DurabilityHudElement.calcString_580(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_787(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DurabilityHudElement.calcString_581(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_886(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_789(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1725;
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
            DurabilityHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_790(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = DurabilityHudElement.calcInt_789(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_887(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_791(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 31;
            case 2 -> 63;
            case 3 -> 34;
            case 4 -> 52;
            case 5 -> 18;
            case 6 -> 10;
            case 7 -> 14;
            case 8 -> 61;
            case 9 -> 59;
            case 10 -> 47;
            case 11 -> 28;
            case 12 -> 33;
            case 13 -> 55;
            case 14 -> 30;
            case 15 -> 53;
            case 16 -> 58;
            case 17 -> 36;
            case 18 -> 38;
            case 19 -> 57;
            case 20 -> 43;
            case 21 -> 13;
            case 22 -> 56;
            case 23 -> 54;
            case 24 -> 25;
            case 25 -> 4;
            case 26 -> 39;
            case 27 -> 19;
            case 28 -> 46;
            case 29 -> 16;
            case 30 -> 51;
            case 31 -> 45;
            case 32 -> 21;
            case 33 -> 37;
            case 34 -> 32;
            case 35 -> 49;
            case 36 -> 26;
            case 37 -> 3;
            case 38 -> 1;
            case 39 -> 60;
            case 40 -> 12;
            case 41 -> 62;
            case 42 -> 2;
            case 43 -> 15;
            case 44 -> 17;
            case 45 -> 8;
            case 46 -> 41;
            case 47 -> 6;
            case 48 -> 42;
            case 49 -> 44;
            case 50 -> 40;
            case 51 -> 0;
            case 52 -> 24;
            case 53 -> 5;
            case 54 -> 22;
            case 55 -> 50;
            case 56 -> 20;
            case 57 -> 35;
            case 58 -> 27;
            case 59 -> 23;
            case 60 -> 11;
            case 61 -> 7;
            case 62 -> 48;
            default -> 29;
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
        DurabilityHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_662() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " FI<f\u0005+IXs\u001b\u001d8NQ:";
        objectArray[1] = Integer.TYPE;
        DurabilityHudElement.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\\u\u001b~)/@o\u0019\"3;PlR34(V)\u000f5/.Zi\u001b~\b?Gs\u0015><";
        objectArray[3] = "Z%!G2\u007fQ*0\bSqZ!4R";
        objectArray[4] = "I'Fyc=U=D%y)E>\u000f4}!C;Uyx%V9\u000f\u020c";
        objectArray[5] = "\u00159vEL%\u00159a\u0019@*\u000fra\u0007@?\b\u00033^\u0010";
        objectArray[6] = "hJZY[\u001ahJM\u0005W\u0015r\u0001M\u001bW\u0000up\u001f@\u000fJ";
        objectArray[7] = "\fp\nF_\"\u0003i\b\t53\u0005x\u0011F\u001d\u0010\tc\u0011F\u0005";
        objectArray[8] = Boolean.TYPE;
        DurabilityHudElement.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "\u0015)?3N#\t3=oT7\u00190v~S$\u001fu+xH\"\u00135?3~9\u00157=|R\u0005\u001f/,tR1";
        objectArray[10] = "`\u0006\u0018h\"Zk\t\t'NYe\u000b\u000bhb";
        objectArray[11] = "\u0012\\P\u0011\u0010[\u000eFRM\nO\u001eE\u0019\\\u000eG\u0018@C\u0011\u0003^\u0014\u0000BK\u000bB\u000e\u0000~K\u0007C(Z^S\u0011";
        objectArray[12] = Float.TYPE;
        DurabilityHudElement.listOfString_2[12] = "java/lang/Float";
        objectArray[13] = ">1\u001c\u001f;\u0019\"+\u001eC!\r2(UR&\u001e4m\u0018^$\u00010-\u001f\u001f(\u001e66\u0016T'\u0018\u007f\u0010\u000fC \u00026\u0000\u001aA=\u0019#&";
        objectArray[14] = Double.TYPE;
        DurabilityHudElement.listOfString_2[14] = "java/lang/Double";
        objectArray[15] = "\u0011=s$\u0019R\r'qx\u0003F\u001d$:i\u0007N\u001b!`$\u0002J\u000e#:\u042f";
        objectArray[16] = "VN\u0001\u0001re\u007fw\u001d\u001bp9ec\r\u0018;(bp\u000b]f.yv\u0007\u001dre^g\u001a\u0007|%j9";
        objectArray[17] = "il$)0>@U832bZA(0ys]R.u$uFT\"50>aE?/>~U\u001b";
        objectArray[18] = Void.TYPE;
        DurabilityHudElement.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = ";l\t\"\tS%d\u0013mhD;h\u001c7T";
        objectArray[20] = "T\nTwR\u0010H\u0010V+H\u0004X\u0013\u001d:L\f^\u0016GwA\u0015RV@<T\u0011R\u0016Twc\nW\u0017A\nE\u0011O\u0011]>";
        objectArray[21] = "\u0004\u0019[i\u0007`\u001a\u0011A&O`\u0000\u001bYaF{@:BgEp\u000f\u0016~}Ye\u0002\u0011Hz";
        objectArray[22] = "#I\\l\u0006y?S^0\u001cm/P\u0015!\u0018e)UOl\u0015|%\u0015]'\u0015x9I^l\u001cy(\u0015s7\u0010I ^V'\u001ax";
        objectArray[23] = "5`\u0005\u0019E1)z\u0007E_%9yLT[-?|\u0016\u0019V43<\u0017^\u001933|\u0006X@j\r{\fSX3\f{\u0007@\u007f%4v\u000eRE\u0006;a\u0007";
        objectArray[24] = "YN6(svET4tibUW\u007femjSR%(`s_\u00127c`wCN4(ivR\u0012\u0002nnqBp8uuKCX\u0014jdnSR%";
        objectArray[25] = "rJS\ffcnPQP|w~S\u001aA{dx\u0016GG`btVS\fQxhUgG`btVS";
        objectArray[26] = "5lO\u0006-\u0007)vMZ7\u00139u\u0006K0\u0000?0NM>\u0006/lM\u0006\u00164?\u007f\\]-\u0017\u0019qFN6\u0015/lIJ3\u0017";
        objectArray[27] = "\u001e\u001fX\u0003-}7&D\u0019/!-2T\u001ad0*!R_961'^\u001f-}\u00166C\u0005#=\"h";
        objectArray[28] = ")COF}o)CX\u001aq`3\bX\u0004qu4y\u000eZ%6";
        objectArray[29] = "TGI4]vTG^hQyN\f^vQlI}\u000e+\u0000";
        objectArray[30] = "r\u0014j\u0000BGr\u0014}\\NHh_}BN]o.)\u001a\u0019";
        objectArray[31] = "wM\"\"\u001eowM5~\u0012`m\u00065`\u0012ujwd9K5";
        objectArray[32] = "J[?\n\u0012OJ[(V\u001e@P\u0010(H\u001eUWay\u0011I\u0017";
        objectArray[33] = "\b\u0003iOg\u0011\u0016\u000bs\u0000\u0005\r\u0011\u0016";
        objectArray[34] = "}Q\u0000\u0005}eaK\u0002YgqqHIHcywM\u0013\u0005n`{\r G`rsO\u0014";
        objectArray[35] = ":m93\u0004\u0012OM2<\u0015].C97\u0011\u0007Z";
        objectArray[36] = "m\f<\b \"\u0018,7\u00071my\"<\f57\r";
        objectArray[37] = "\u0015dH4c,\t~Jhy8\u0019}\u0001y}0\u001fx[4p)\u00138}ob1\u001fdg{r2;Ff";
        objectArray[38] = "V{\u001a\u000e}2Ja\u0018Rg&ZbSCc.\\g\t\u000en7P'\u000eY|3\\dSiG2]D\u001cNn \\{";
        objectArray[39] = "\n(venHM!6g\u0010N_)W|z|^9p`vHHEn=kMC!e:)V3.pn~C]tmd*'";
        objectArray[40] = "Gs\u0016M\u0005\u0010PbNDd\u001bFc\n\\\u001e\fm}\u0011{\u0019\u0005O\u001aM\u0002]]\u001b MR\u0006\u000f+ H\u0004XQ\u0011 \u0018_\na";
        objectArray[41] = "\u0007Ug\u0011\\bW\u0003?)\u001ag\u0003\u0012nn\n\u000e^Rh\u0017Ze\u0004\u0004fGdn]\u000b;\u0011\b>\u000bS\u0003";
        objectArray[42] = "_'\u001f{\u001d\u0006\\)\u0011}p\\P8\u0013a\u001cn\u0007{M7K9]~\u0017>HU\r(O\u0006\u0012ZQ9\u001e9\u0011T_?s";
        objectArray[43] = "\u0011\u0012-Cg2\r_y\u0016\u001b=\u0005_\u0004[w\u0017\u0001E-Iv(hZ+\u001cqh\t\u001f\"\u001dqR";
        objectArray[44] = "\\\f\u0019\u0002UV\u001b\u0005Y\u0000+V\b\u001d=\u000fOD\baYY\u0012\u0005U[Y\tIWe";
        objectArray[45] = "M)L\u000f \u0003@f\u001a\u0002C\u0004OuGR\u0014S\u0011\"\u001f>'P\u0016j\u0018Ps\u0017Hz";
        objectArray[46] = "*?,^\u0016g~xrN-l#ytKA^p=+\u001d-5%lpJGj<fx,";
        objectArray[47] = "\u0019?/\u0010\u0019f\u000f7!\b\u007ff\u0019{\u0001\u0012\u0007}\u001dN,\u0012\u0018b\u0019kHHOwOhy\r\u0006qH\u0007%N\u0018{\u0012|3F\u0016ct";
        objectArray[48] = "\u00175iE=\u007f\u0001=g][\u007f\u0017qPB e\u0010ljB'uzc6Qk=Kn5Q0\u0004\u00175iE=\u007f\u0001=g][";
        objectArray[49] = "\u0013/\u00133Is\u0003#Jdp%|-O0H1\u0010}\u0019hpiF)Ml\u001c9\u0010qu";
        objectArray[50] = "A]s\u0003:?WU}\u001b\\+A\u0019J\f89A?[/\\}\u0011\u000e*[7'G\u0000ze";
        objectArray[51] = "\u0016\u001f1f\u0012=\u0015\u0011?`\u007fg\u0019\u0000=|\u0013UNCc*A\u0002\u0010\u001bfr\u0004=\u0017G=r\u007f`\u0017\u0010 v@c\u0019\u001e&\u001b";
        objectArray[52] = "|-]\u0018>b=-E\u0010RtG!KDcg!qG\u0004.";
        objectArray[53] = "uW[\u0007c[*NQ\u000f\u0005T$@R\u0004ifv\r\fX\u0005\u000fyV\t\f4J0P\u000ec";
        objectArray[54] = "roP4W^3oH<;\u016aI`N7T\u0018 'Y7\n";
        objectArray[55] = "\u00070cl,\u0019\u000bp\u007fl^J\u0017ov\\>\\\nsw\"$\u0012Z\u007f";
        objectArray[56] = "JLB^Y8P\u0002\u0012R#=GOqBX'@RKB_7*]\u0017Q\u0013\u007f\u001bP\u0014QHFJLB^Y8P\u0002\u0012R#";
        objectArray[57] = "_LC\u001cQJ\u000eO@K4\u0010\u0007FX\u001f]\u001c>HX\u000fYz^\u0011VI[K\u001bXPN4";
        objectArray[58] = ",2Y\u001bc\\r#VZ\u0001\u0001$'[Am3u`\u0007\u00199d)a_\u001e9\by7\u0007&c\u0007%&V\u0019`\t+ ;";
        objectArray[59] = ")cJ\u0017Y:ntJIf(zxt\u0019\u001d2}eN\u0019\u001a\"\u0017j\u0012\nVj&g\u0011\n\rS)cJ\u0017Y:ntJIf";
        objectArray[60] = "rL$\u0015?L3L<\u001dS\u040eIA6\u001f7S#\u001e/\u0015?5)G9NkYy\u0011av";
        objectArray[61] = "\u0010A>,T\u001cQA&$8\u028c+N /WZB\t7/\t";
        objectArray[62] = "+J~4P\u0003dW~/`C\u001aOy1XWv\u001f/i`\u000f K{m\f_v\u0013C";
        objectArray[63] = "tJ?}y\u000eh\u000e9|E\u000bx\u0018c99\u001co,o>9\u0010s\u0018yB'Mn\u001dr&,J,\u0006\u0002)9\u001e{\u0013ls$\u0014/w";
        objectArray[64] = "\u0010\u001d\u0012m4\u000b\u0011\u001e\u000ebO\u001a\u0013\u0004.=4\r\u001a\u0011\u0013\u001a&\u0010\u0013x\u0002f+MF\u0014R0su";
        objectArray[65] = "\u001e\u001bpX\u000fR[\u0012qX5R\u001c(*_P^,\u0013.UOh\u0016\u0012!_Y3YD \tZ\u0002\u001c\r&\u000e5";
        objectArray[66] = ".\u0002\u000b\t;b)^P\t@8'\u0019P\u0007,\nq[\t[q]sX[^~6)\u000eU\u000e@9-^Y\u001b\u007f>q\u0005Y`";
        objectArray[67] = " (V\u0005_\u001d7uW\u0007&\u0012*$f\u0006\u0019Bzx\\\u0006I\u0019(HX\fL@)y\u001dEJGF";
        objectArray[68] = "@y_\\yb\u0011z\\\u000b\u001c,\u0016p]_[<\u007f*\u0010X'=NoY^ R@y_\\yb\u0011z\\\u000b\u001c";
        objectArray[69] = "I-/\t\u000f\u0011\b-7\u0001c\u0263r\"1\n\fW\u001be&\nR";
        objectArray[70] = "9\u000emQ@\u00008\rq^;\u0005:\u0017Q\r@\u0015-\ne\u001cZ\u00191k}Z_Fo\u0007-\f\u0007~<\u0017r\u000e_\u0010f\nxZ;";
        objectArray[71] = "~J\nF\u001fa?J\u0012NsqE@\b\u0015Bz)\u001f\bL\n\u0018~\u0000C\u0014\u0011t!\u0000\u001a\\s";
        objectArray[72] = "l\u0011`E\u007f`-\u0011xM\u0013\u043fWM!Au\u007f,[)Om";
        objectArray[73] = "$$g\u0010(^'*i\u0016E\u0004+;k\n)6\u007f\u007f;P\u007fa#.iP'Y}?f\u0011E\u0003%+v\u0000z\u0000+%pm";
        objectArray[74] = "&F9RCpy_3Z%\u007fwQ0QIM%\u001ck\b%#'Fn\bNyqH>6";
        objectArray[75] = "P\u001ai\t-3\u0011\u001aq\u0001A\u03c4k\u0015w\n.u\u0002R`\np";
        objectArray[76] = "F)(^!m\u0012nvN\u001afOopKvT\u001c+,\u0013\u001a?IztJp`Pp|,";
        objectArray[77] = "Efr\f\u001d\u0003\u001a\u007fx\u0004{\f\u0014q{\u000f\u0017>F<\"Y{PDf%V\u0010\n\u0012huh";
        objectArray[78] = ",PrM;RmPjEW\u0427\u0017_lN8\u0014~\u0018{Nf";
        objectArray[79] = "CFqYo\u007f\u0004B}E\u0001}\u0011ACA{{\u0016\\k]}c|\u0001dUet\u0016^}_m\u0012LR0Zfq\u0012Mp_\u0001";
        objectArray[80] = "xw\u001fF=.\u007f+DFF\u007f}}@C\u0011+ +\u001a\u0017Fu{+MTyr'pM";
        objectArray[81] = "Q\u001eRha)U\r\u001ai\r<\\aA3bhT\bL|4e";
        objectArray[82] = "iMLy!.9A\f4]&3X\u0016!!HeX\u00164:#7GNu](nFKp1x8\u001es";
        objectArray[83] = "\u0001)bt)h_8m5K5\t<`.'\u0007X{<vpP\u0006#l4&o\u0005-b2K";
        objectArray[84] = "\u0000-y6\u001csR?aae\u02c1i07$\u000f3\r;0f\u0014C";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "Tg^\u0001T}C:_\u0003-gUN\u0014BDj2\u007fV[JqLw\u001c\u0003\u0013\u001bJ?\r_GeBuU\u0006-";
    }

    private static Class calcClass_586(long l, long l2) {
        Class<?> clazz = null;
        int n = DurabilityHudElement.calcInt_791(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DurabilityHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1758(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1759(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1760(long l, long l2) {
        int n = DurabilityHudElement.calcInt_791(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DurabilityHudElement.calcClass_586(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DurabilityHudElement.calcClass_586(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DurabilityHudElement.calcField_1758(clazz3, string2, clazz2)) != null) {
                    DurabilityHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DurabilityHudElement.calcField_1759(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DurabilityHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DurabilityHudElement.calcClass_586(222955241185851L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1758(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1759(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1760(long l, long l2) {
        int n = DurabilityHudElement.calcInt_791(l, l2);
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
                clazz3 = DurabilityHudElement.calcClass_586(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DurabilityHudElement.calcClass_586(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DurabilityHudElement.calcMethod_1758(clazz, string, clazz2, n2, classArray2)) != null) {
                        DurabilityHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DurabilityHudElement.calcClass_586(222955241185851L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DurabilityHudElement.calcMethod_1759(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DurabilityHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DurabilityHudElement.calcClass_586(222955241185851L, 0L);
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

    private static MethodHandle calcMethodHandle_586(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == '\u00e5' || c == 'R' || c == '\u00ca') {
                field = DurabilityHudElement.calcField_1760(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DurabilityHudElement.calcMethod_1760(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_788(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DurabilityHudElement.calcMethodHandle_586(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_888(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DurabilityHudElement.class, "calcObject_787", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DurabilityHudElement.class, "calcInt_790", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(DurabilityHudElement.class, "calcObject_788", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

