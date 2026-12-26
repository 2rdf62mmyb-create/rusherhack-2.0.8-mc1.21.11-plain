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
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.ZoomMode;
import org.rusherhack.client.impl.events.game.EventPayload3;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class IKeyUtil
extends ToggleableModule {
    private final EnumSetting<ZoomMode> enumSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final Animation animation;
    public static IKeyUtil iKeyUtil;
    private final BooleanSetting booleanSetting_3;
    private final NumberSetting<Float> numberSetting;
    private float floatValue;
    private boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final long longValue_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public float getFloat_29() {
        block4: {
            block5: {
                var1_2 = IKeyUtil.longValue ^ 138999268885714L;
                var4_3 = this;
                var0_1 = ((Float)var4_3.numberSetting.getValue()).floatValue();
                var3_4 = Search.getString();
                v0 = ((Boolean)var4_3.booleanSetting_2.getValue()).booleanValue();
                if (var3_4 == null) break block4;
                if (v0 == 0) break block5;
                v0 = var4_3.isToggled();
                if (var3_4 == null) break block4;
                if (v0 != 0) {
                    cfr_temp_0 = var0_1 - 1.0f;
                    v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    if (var3_4 != null) {
                        if (v0 > 0) {
                            return Math.max(var0_1 *= (float)var4_3.animation.get(), 1.0f);
                        } else {
                            ** GOTO lbl18
                        }
                    } else {
                        ** GOTO lbl17
                    }
                }
                break block5;
lbl17:
                // 2 sources

                break block4;
            }
            v0 = var4_3.isToggled();
        }
        if (v0 != 0) {
            return var0_1;
        }
        return 1.0f;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x34029C22AC31L;
        IKeyUtil iKeyUtil = this;
        iKeyUtil.animation.restart().play();
        iKeyUtil.floatValue = ((Float)iKeyUtil.numberSetting.getValue()).floatValue();
        this.boolValue = Globals.Minecraft.options.smoothCamera;
    }

    @Subscribe
    private void setEventPayload3(EventPayload3 object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x2E1EB3129D5L;
                String string = Search.getString();
                IKeyUtil iKeyUtil = object3;
                Object object3 = object;
                object2 = object = iKeyUtil;
                if (string == null) break block2;
                if (!((Boolean)((IKeyUtil)object2).booleanSetting_3.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            ((IKeyUtil)object2).numberSetting.setValue(MathUtils.clamp((double)((Float)((IKeyUtil)object2).numberSetting.getValue()).floatValue() + ((EventPayload3)object3).getDouble_3() / 2.0, (double)((IKeyUtil)object).numberSetting.getMinimum().floatValue(), (double)((IKeyUtil)object).numberSetting.getMaximum().floatValue()));
            ((EventCancellable)object3).setCancelled((2 ^ 3) != 0);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block5: {
            var2_2 = IKeyUtil.longValue ^ 64364915158227L;
            v0 = this;
            this = var1_1;
            var1_1 = v0;
            this = (IKey)JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().get(var1_1);
            var4_3 = Search.getString();
            v1 = ((ZoomMode)var1_1.enumSetting.getValue()).equals((Object)ZoomMode.HOLD);
            if (var4_3 != null) {
                if (v1) {
                    v1 = this.isKeyDown();
                    if (var4_3 != null) {
                        if (!v1) {
                            var1_1.toggle();
                            return;
                        } else {
                            ** GOTO lbl-1000
                        }
                    }
                } else lbl-1000:
                // 3 sources

                {
                    v1 = (Boolean)var1_1.booleanSetting_1.getValue();
                }
            }
            if (!v1) break block5;
            Globals.Minecraft.options.smoothCamera = 4 ^ 5;
        }
    }

    @Override
    public void onDisable() {
        block2: {
            long l = longValue ^ 0x1BAE6201A910L;
            String string = Search.getString();
            boolean bl = (Boolean)this.booleanSetting.getValue();
            if (string != null) {
                if (bl) {
                    IKeyUtil iKeyUtil = this;
                    iKeyUtil.numberSetting.setValue((double)iKeyUtil.floatValue);
                }
                bl = (Boolean)this.booleanSetting_1.getValue();
            }
            if (!bl) break block2;
            Globals.Minecraft.options.smoothCamera = this.boolValue;
        }
    }

    public IKeyUtil() {
        long l = longValue ^ 0x1FBF6D779AABL;
        long cfr_ignored_1 = 0xC0DAFBEA8831604L ^ l;
        cfr_ignored_1 = 0x3DBCEC786A0AEC4AL ^ l;
        super("Zoom", "Zooms in", ModuleCategory.RENDER);
        IKeyUtil iKeyUtil = this;
        long cfr_ignored_2 = 0x1130D42019A12894L ^ l;
        this.enumSetting = new EnumSetting<ZoomMode>("Usage", ZoomMode.HOLD);
        IKeyUtil iKeyUtil2 = this;
        long cfr_ignored_3 = 0x246B4DE23271753CL ^ l;
        iKeyUtil.numberSetting = new NumberSetting<Float>("Zoom", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(10.0f)).incremental(0.5);
        IKeyUtil iKeyUtil3 = this;
        long cfr_ignored_4 = 0x23D3F40682F03F3EL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Smooth", (2 ^ 3) != 0);
        IKeyUtil iKeyUtil4 = this;
        long cfr_ignored_5 = 0x3CF95B7DEB2FADC4L ^ l;
        this.booleanSetting = new BooleanSetting("Reset", 5 >> 3);
        IKeyUtil iKeyUtil5 = this;
        long cfr_ignored_6 = 0x58C886B6338E5E20L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Scroll", 3 >> 1);
        IKeyUtil iKeyUtil6 = this;
        long cfr_ignored_7 = 0x30E1AFC6AC14C272L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Cinematic", 5 >> 2).onChange(object -> {
            block0: {
                long l = longValue ^ 0x4EF942A7A2D1L;
                IKeyUtil iKeyUtil = object2;
                Object object2 = object;
                object = iKeyUtil;
                if (!((ToggleableModule)object).isToggled()) break block0;
                Globals.Minecraft.options.smoothCamera = (Boolean)object2;
            }
        });
        IKeyUtil iKeyUtil7 = this;
        boolean bl = 2 & 5;
        IKeyUtil iKeyUtil8 = this;
        iKeyUtil8.animation = new Animation(Easing.LINEAR, longValue_2);
        this.floatValue = 2.0f;
        this.setNotify(bl);
        iKeyUtil7.setDrawn(bl);
        Setting[] settingArray = new Setting[(int)longValue_1];
        settingArray[5 >> 3] = this.enumSetting;
        settingArray[3 & 5] = this.numberSetting;
        settingArray[2] = this.booleanSetting_2;
        settingArray[3] = this.booleanSetting;
        settingArray[4] = this.booleanSetting_3;
        settingArray[5] = this.booleanSetting_1;
        iKeyUtil7.registerSettings(settingArray);
        IKeyUtil.iKeyUtil = this;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        IKeyUtil.longValue = VectorUtil.calcUtil3_2(-6340234405868511226L, -2745424225539259176L, MethodHandles.lookup().lookupClass()).calcLong_10(95685012783511L);
                        IKeyUtil.listOfObject = new Object[86];
                        IKeyUtil.listOfString_2 = new String[86];
                        IKeyUtil.doVoid_609();
                        IKeyUtil.map = new HashMap<K, V>(13);
                        var10 = IKeyUtil.longValue ^ 137883717590480L;
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var10 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var10 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var19_3 = new String[8];
                        var17_4 = 0;
                        var16_5 = "\u00df\u00d5o\u00b4{_#\u0010\u00f7\u0005\u0089\u001c+q*hq4\u00a9\u0082\u008b\u00bc\u0086\u008b\u0092\u00e8\u00a7=^.3\u00bb\u0010\u0006\u00c2A/6n\u00c1O\u0080T\u00afs\u00ed\u00af\u00c8\u008d\u0010\u0093N\u00d3\u0082\u0006=J\u0010\u00f4\u00ff\u00a3\u00b9\u00d1)\u00cc\u009e\u0010\u00e4\u00a4\u00f3\u0010\u00de\u00a4\u001b\u001d?\u00d8_]\u0081*P\u00c4\u0010;Q5$\u00be\u0090\u00ae>\u0081\u00c9\u00c3\u00fbT\u00a8\nY\u0010)\u008e\u0005\u00d1Zz1F\u00d9\u00bd\u00cc2\u0017+\u00a2\u00ee";
                        var18_6 = "\u00df\u00d5o\u00b4{_#\u0010\u00f7\u0005\u0089\u001c+q*hq4\u00a9\u0082\u008b\u00bc\u0086\u008b\u0092\u00e8\u00a7=^.3\u00bb\u0010\u0006\u00c2A/6n\u00c1O\u0080T\u00afs\u00ed\u00af\u00c8\u008d\u0010\u0093N\u00d3\u0082\u0006=J\u0010\u00f4\u00ff\u00a3\u00b9\u00d1)\u00cc\u009e\u0010\u00e4\u00a4\u00f3\u0010\u00de\u00a4\u001b\u001d?\u00d8_]\u0081*P\u00c4\u0010;Q5$\u00be\u0090\u00ae>\u0081\u00c9\u00c3\u00fbT\u00a8\nY\u0010)\u008e\u0005\u00d1Zz1F\u00d9\u00bd\u00cc2\u0017+\u00a2\u00ee".length();
                        var15_7 = 32;
                        var14_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block14;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = IKeyUtil.calcString_511(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "U\f\u00d1k\u009bIA0\u000br\u00c8`t\"L\u00e9\u0018\u00b7\u00fe\u00dc{\u00cd\u00cc\u00b6\u009e\u00fd\u00d5\u00e2\u00cf\u0016$\u008c\u00e7\u00883W\u0094{\u008c\u001a\u007f";
                            var18_6 = "U\f\u00d1k\u009bIA0\u000br\u00c8`t\"L\u00e9\u0018\u00b7\u00fe\u00dc{\u00cd\u00cc\u00b6\u009e\u00fd\u00d5\u00e2\u00cf\u0016$\u008c\u00e7\u00883W\u0094{\u008c\u001a\u007f".length();
                            var15_7 = 16;
                            var14_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = IKeyUtil.calcString_511(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var20_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                IKeyUtil.listOfString = var19_3;
                IKeyUtil.listOfString_1 = new String[8];
                var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var10 >>> 56);
                for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                    v9 = v9;
                    v9[var6_11] = (byte)(var10 << var6_11 * 8 >>> 56);
                }
                break block16;
lbl68:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
            var7_12 = 8070603601104034658L;
            var9_13 = var5_10.doFinal(new byte[]{(byte)(var7_12 >>> 56), (byte)(var7_12 >>> 48), (byte)(var7_12 >>> 40), (byte)(var7_12 >>> 32), (byte)(var7_12 >>> 24), (byte)(var7_12 >>> 16), (byte)(var7_12 >>> 8), (byte)var7_12});
            ** while (true)
            IKeyUtil.longValue_1 = ((long)var9_13[0] & 255L) << 56 | ((long)var9_13[1] & 255L) << 48 | ((long)var9_13[2] & 255L) << 40 | ((long)var9_13[3] & 255L) << 32 | ((long)var9_13[4] & 255L) << 24 | ((long)var9_13[5] & 255L) << 16 | ((long)var9_13[6] & 255L) << 8 | (long)var9_13[7] & 255L;
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var10 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v12 = v12;
                v12[var1_15] = (byte)(var10 << var1_15 * 8 >>> 56);
            }
            break block17;
lbl89:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(2, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var2_16 = -5367138548864047642L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        IKeyUtil.longValue_2 = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[2] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
        IKeyUtil.listOfString[1] = ">7\u00bb\u00e3\r\u00f0\u00ee4";
        IKeyUtil.listOfString[3] = "\u00fc|\u00df\"\u00ff<$\u00ea";
        IKeyUtil.listOfString_2[5] = "java/lang/Double";
        IKeyUtil.listOfString_2[9] = "java/lang/Float";
        IKeyUtil.listOfString_2[11] = "java/lang/Boolean";
        IKeyUtil.listOfString_2[19] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_280(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_511(byte[] byArray) {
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

    private static String calcString_512(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x98E;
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
            IKeyUtil.listOfString_1[n2] = IKeyUtil.calcString_511(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_717(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IKeyUtil.calcString_512(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_807(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_722(long l, long l2) {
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
            case 0 -> 43;
            case 1 -> 12;
            case 2 -> 1;
            case 3 -> 36;
            case 4 -> 10;
            case 5 -> 34;
            case 6 -> 11;
            case 7 -> 2;
            case 8 -> 18;
            case 9 -> 52;
            case 10 -> 46;
            case 11 -> 56;
            case 12 -> 31;
            case 13 -> 48;
            case 14 -> 4;
            case 15 -> 63;
            case 16 -> 37;
            case 17 -> 24;
            case 18 -> 54;
            case 19 -> 6;
            case 20 -> 57;
            case 21 -> 59;
            case 22 -> 58;
            case 23 -> 49;
            case 24 -> 47;
            case 25 -> 14;
            case 26 -> 60;
            case 27 -> 44;
            case 28 -> 15;
            case 29 -> 51;
            case 30 -> 13;
            case 31 -> 26;
            case 32 -> 35;
            case 33 -> 39;
            case 34 -> 38;
            case 35 -> 41;
            case 36 -> 20;
            case 37 -> 45;
            case 38 -> 32;
            case 39 -> 53;
            case 40 -> 62;
            case 41 -> 50;
            case 42 -> 28;
            case 43 -> 55;
            case 44 -> 17;
            case 45 -> 29;
            case 46 -> 21;
            case 47 -> 5;
            case 48 -> 7;
            case 49 -> 25;
            case 50 -> 0;
            case 51 -> 3;
            case 52 -> 40;
            case 53 -> 22;
            case 54 -> 23;
            case 55 -> 61;
            case 56 -> 42;
            case 57 -> 16;
            case 58 -> 9;
            case 59 -> 30;
            case 60 -> 33;
            case 61 -> 19;
            case 62 -> 8;
            default -> 27;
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
        IKeyUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_609() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "p(\u0006\u0014\u0000Ql2\u0004H\u001aE|1OY\u001dVzt\u0012_\u0006Pv4\u0006\u0014!Ak.\bT\u0015";
        objectArray[1] = "n\u000b\u001cfb\u0007e\u0004\r)\u0003\tn\u000f\ts";
        objectArray[2] = "\u0013}jZ~O\u000fgh\u0006d[\u001fd#\u0017`S\u0019ayZeW\fc#\u0262";
        objectArray[3] = "\u007f\u0005k\u001c:V\u007f\u0005|@6YeN|^6Lb?.\u0007f";
        objectArray[4] = "$\u0013l\u0004\u0019:8\tnX\u0003.(\n%I\u0004=.OjD\u0002\"*\u0015bE\u0005a\n\u000fbG\n;\"\u000ee";
        objectArray[5] = Double.TYPE;
        IKeyUtil.listOfString_2[5] = "java/lang/Double";
        objectArray[6] = "s(\u001a\u001f\u001d9o2\u0018C\u0007-\u007f1SR\u0003%y4\t\u001f\u0006!l6S\u0341";
        objectArray[7] = "x\u001b{#}Zs\u0014jl\u0000B`\u0013c%";
        objectArray[8] = "\u001ax\u001e\t&d\u0011w\u000fFEi\u0004q";
        objectArray[9] = Float.TYPE;
        IKeyUtil.listOfString_2[9] = "java/lang/Float";
        objectArray[10] = "ZY$w\u001e\u007fQV58r|_T7w^";
        objectArray[11] = Boolean.TYPE;
        IKeyUtil.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "h\u0006U\u0017\u0007lt\u001cWK\u001dxd\u001f\u001cZ\u0019pb\u001aF\u0017\u0014inZT\\\u0014mr\u0006W\u0017\u0018vc\u0001^\\[Mh\u0013UU\u0010xe\u0018Wt\u001a}r\u0018W";
        objectArray[13] = "hTUgZ9tNW;@-dM\u001c*G>b\bA,\\8nHUgj#hJW(F\u001fbRF F+";
        objectArray[14] = "o[/]>5dT>\u0012V5j[-";
        objectArray[15] = "8a\r3wA${\u000fomU4xD~jF2=\u0019xq@>}\r3KA:q\u000foVQ#g\u0003sb";
        objectArray[16] = "I\rXI~\u001fB\u0002I\u0006\u001e\u0006N\u000eKZ";
        objectArray[17] = "]\u0015r\u0018\u000eKA\u000fpD\u0014_Q\f;U\u0013LWI`B\u0015RAIXW\bVg\u0013|Z\u000f";
        objectArray[18] = "i\u0011j\u0018\u0003\u007fu\u000bhD\u0019ke\b#U\u001excMh@\u0014drMyO\u0001o(&{S\u001f~E\u0002cU\u0014fj\u0002oZ\u0014";
        objectArray[19] = Void.TYPE;
        IKeyUtil.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = "6cEu2\u0019*yG)(\r:z\f8,\u0005<\u007fVu)\u0001)}\f>6\t7eQu'\r4t\f\u02ce";
        objectArray[21] = "_\\ER\u0004rCFG\u000e\u001efSE\f\u001f\u001anU@VR\u0017wY\u0000D\u0019\u0017sE\\GR\u001bhT[N\u0019XJ_JW\u0010\u0013DQZG\u001b\u0019uI";
        objectArray[22] = "Y\u0014c~e/E\u000ea\"\u007f;U\r*3{3S\bp~v*_Hb5v.C\u0014a~z5R\u0013h59\u0017Y\u0002q<r";
        objectArray[23] = "cLlg\u0011\u0012\u007fVn;\u000b\u0006oU%*\f\u0015i\u0010j'\n\nmJb&\rII_x \r\u0000";
        objectArray[24] = "\u000b{psC\u0017\u0017ar/Y\u0003\u0007b9>]\u000b\u0001gcsP\u0012\r'q8P\u0016\u0011{rsR\r\tdv3UL\u0005{pss\u000e\u000bj|\u000fT\u0004\u0001{r3R\u0007";
        objectArray[25] = "\u0015\u0001I|iw<8Ufk+&,Ee :!?C }<:9O`iw\u001d(Rzg7)v";
        objectArray[26] = "\u0012\u0001\u001e-az\f\t\u0004b)z\u0016\u0003\u001c% aV#\u0007\"<z\u0015\u0005\u001a";
        objectArray[27] = "\u0007\u001dNhZi\u001b\u0007L4@}\u000b\u0004\u0007%Gn\rAZ#\\h\u0001\u0001Nhmr\u001d\u0002z#\\h\u0001\u0001N";
        objectArray[28] = "'\u001e\"%\fi;\u0004 y\u0016}+\u0007kh\u0012u-\u00021%\u0017q8\u0000k\u0471";
        objectArray[29] = "\u001cuZQ\u00140\u0000oX\r\u000e$\u0010l\u0013\u001c\t7\u0016)H\u000b\u000f)\u0000)i\u0016\u000b \u0001";
        objectArray[30] = "\u0006T\b;!?\u001aN\ng;+\nMAv<8\f\b\r|=.GM\nl}\u0003\"C\u0016";
        objectArray[31] = "lu\u001fj_5po\u001d6E!`lV'B2f)\u001a-C$-E\u0011*I\rbi\u0019#H2Af\u000b!";
        objectArray[32] = "hi\u000bX-\u0010lt\u000bI0\u0010/{D^7\futI\u0003,\u001bkxFY0WN\u007fOH \r3RGG&\u001auPD]";
        objectArray[33] = "\u0001r\u0003PuC\u0001r\u0014\fyL\u001b9\u0014\u0012yY\u001cHDO-";
        objectArray[34] = "\r)v,h\n\r)apd\u0005\u0017band\u0010\u0010\u0013135";
        objectArray[35] = "rC\u0015\f~\u0001nY\u0017Pd\u0015~Z\\A`\u001dx_\u0006\f\u0453";
        objectArray[36] = ";\rQ\"i1'\u0017S~s%7\u0014\u0018ow-1\u0011B\"r)$\u0013\u0018\u010c";
        objectArray[37] = "\u001d?\u001d\u0010\u0013(\u0001%\u001fL\t<\u0011&T]\r4\u0017#\u000e\u0010\u0000-\u001bc=R\u000e?\u0013!\t";
        objectArray[38] = ":\u001f9\u0017\u000ev2\u00142\u001b\u007ff=Y\f\u0014\u0019h5X,u\u0015d?W8\u0013\u00019iEI";
        objectArray[39] = "\u0017\u0000:U\u0001cB\u00011Rpf\bz,\u001d<`\f_A\\M|\u000eE.\u0002K|\r9";
        objectArray[40] = ";I6z\u0012~jK=F\u0013-vi>\"\u0001-\n\u000ely\u0010?i\r6*A@";
        objectArray[41] = "\u0011\u0007=:!4\u001dJ2nS-\u0012J\u00060/7\u0011G@gn-\u0002J/9h-\u00016,.3*\u0000T%(i,\u007f";
        objectArray[42] = "I\u001eNwAQ\u0012\u001cL,*\u0005@\u001dvpL\u0006w\fSpQ\u0016W\u0010<tW\u0006D\u0018Q}I\u001aNa";
        objectArray[43] = "\u0015\u001fSSWw\u001f\u0014FE)tB\u0014TJSr/UXXYpV_SMO\u000e";
        objectArray[44] = "\u0017\u0005\f\u0003uv\u001dQ\u0014E\u001c-\u0018\\\u001b@\u001c}\u0001\u000f\f[%}E\r\u00108';FG\u001d\u0001'\u007fD[~\u0003a|\u000eVG\u0003%~\u00125EE&4\u001f\fE\u0001$(|";
        objectArray[45] = "M\t\u0005A4\u0003@LR\u0005W\u0016JZ\u000e\u0013\u0000A\u001a\u000eV\u007fgEPJ\u0016\u00109CPI";
        objectArray[46] = "wK3{X\u0005b@7icN\u0018\r o\u0019\fh@mvZb$L\"j\r\u0012i\u0001;)c";
        objectArray[47] = "I0d{\u0018SDoq+vAR)j&\r,\u0012o<.\tO\u00115o\u007fv\u001c\u0016/~>\u0019B\u0010/}B";
        objectArray[48] = "Nb%\u0017h|\u001cv`I\u0001\u0449w#$\u001d`yNf/H~";
        objectArray[49] = "\nun^U+\u00041$@*xR-pOCtk#p_G\u0012\u0005wo_V}[qo\\*";
        objectArray[50] = "s+%0\u0004\u001e!?`nm\u028aJm z]\n7?4?\u0003";
        objectArray[51] = "%/mt7&)bb E>&qqb9)1E}e9%-qk\u0019%#q/.\u007f=6.$\u0010u<$7ar|:~1\u001e";
        objectArray[52] = "_\u0003\u0011_\u0012_\r\u0017T\u0001{\u0429fLV\u0014\u0006^\t\u0012P\u0014\u0005";
        objectArray[53] = "\fM\"P74\u0000\u0000-\u0004E-\u000f\u0000\u0013G,)\u0004|o\u0000>+\u001e\u00131\u0006>(b\u0010&]9)\u0000\u0019 \u0007?V";
        objectArray[54] = ".UXWHm(L\u000fGwn(K(R\u0011~(S\u0007V\u001b\u0015u\n\u0018F\u000bz+\f\u0018Ewy<W\u001fD\u0015p:\r\u0019;";
        objectArray[55] = "\f-h\u001f[kAv4B6s[\u00071\u0013P{PL0@YfR)6\u0004Y*=}0CSyB0k\u001f\u000e\u0014";
        objectArray[56] = "b6a\u001bO\u001a:3b@p\u04cb\u0005%j@\t\u001b~$iLN\"";
        objectArray[57] = "9}E\u000bb\f4\"P[\f3\u001c]n2n\u0017< LMcH)p";
        objectArray[58] = ":=K\\Bf26@P3b={eWWd=\u0007\u0000C\tk3>\u0000\u0007\u000bwPkB^Of2bD\u0004I\u0019";
        objectArray[59] = "{\u001eJ\u0015:\bhBI\u0004\u000b5Xco Qo{\u001eJ\u0015:\bhBI\u0004";
        objectArray[60] = "\u0005,4GU\u007f\u0000w0O7l\u0005y6Gp|l#0\u0010VjUf;EH\u0012\u0005,4GU\u007f\u0000w0O7";
        objectArray[61] = ";\u001dv]O%1\u0016cK1$e\u0004|-\u000b,z\u001dsT\u0001'o\u000b\r";
        objectArray[62] = "B\u0018J\"\"E\u0010\f\u000f|KQ{]\u000fh&\u0003\u0003\n\u0001w28AXJ\u007fp@\u0016VUkK";
        objectArray[63] = "j\u0003\u000b|\u0014s`\b\u001ejje=\u000fp7\u00170\"\u0010I7S2>s";
        objectArray[64] = "\u0016,\u0005L6K\u0018hORI\f@w\u0002]\u000e\u001c)#BK4\u000eF}DK7r\u0016,\u0005L6K\u0018hORI";
        objectArray[65] = "jm&\u0016*qbf-\u001a[am+\u0013\u001d+oe*3t1co%'\u0012%>97V";
        objectArray[66] = ",\u007fT\u0018L@>p\u000b_/9\u0002Uziu},\u007fT\u0018L@>p\u000b_";
        objectArray[67] = "x\u0010u3B7'\u0005s=\"\u051cDBr%X=4\u000f?<\u001bS";
        objectArray[68] = "\u00078a~)\u0018U,$ @\u038e>vzw%\bA;!+x";
        objectArray[69] = "\u0001v\u001c`v0XlLzM)Uy%%6v]q\u001c`=#C\t\u001b`w-D0^k\"3<7^!,4\u0005rUt2L";
        objectArray[70] = " #\u007f\u00078nr7:YQ\u017e\u0019fuL!m`l~Y7";
        objectArray[71] = "K46}5\u0017Lwm8\u000f\u001bM`0jXL\u0012<l\u0006iKC37}d\u000e\u0014w";
        objectArray[72] = "\u001b@GM'\u0000\u0013KLAV\u001e\u0017\u0011MB3\u0012\u0017\u0006^KVD\f@ELoDHBY/<E\u0001\u0018FP4N\n\u00147";
        objectArray[73] = "\u0004\u001eb\u0015\u0014sV\n'K}\u0184=Py\u001c\u0018cB\u001d\"@E";
        objectArray[74] = "\\d\f@\u0012_\u0012q\u000b\u0012uH\u000bq\u0000\u0014\u00184\u0000g\u000f\f\nV\taU\nu";
        objectArray[75] = "De`\u0003b&\npgQ\u0005,\u000fCd\\j)\u0019s\u0003\u000386\tcl]>6\n\u001f";
        objectArray[76] = "y1#Vwhp/?\\\u000ejq0O\u00065:p3,\u0005oi!Lv\u00041ic/u^b8\u001c";
        objectArray[77] = "ZZR4??\bN\u0017jV\u048ac\u0014I=3/\u001cY\u0012an";
        objectArray[78] = "\u001224\u0017cC@&qI\n\u0168+/%@eQV!$\u0017i";
        objectArray[79] = "$\u0013]\r3@!HY\u0005QC)EK\u001c\u000fD)_O`oVwCZY*]\"]\"";
        objectArray[80] = "\u0002Lg&w \u001c\u0005{$\u00057\u00115agg)@Wf$<l";
        objectArray[81] = "\u000e\u0001,`\r'V\u0004/;2\u03d7i\r&=\u000e QU#>U";
        objectArray[82] = "Y\u000bm1\u0013=\u000b\u001f(oz\f`\u001e-q\u00181\u001f\u0016&z\u0014";
        objectArray[83] = "\u0014\u0018VUr5F\f\u0013\u000b\u001b\u02f2-VM\\~%R\u001b\u0016\u0000#";
        objectArray[84] = "W8\n(F]@>S3/\u04bd:hGr]L\u0003h\u0003pA/";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "\u007f @Zt6p-@\u000e\u001dy\u001c~_\u0015g;l3\u0012\f$U ?]\u0010s%mrDS\u001d";
    }

    private static Class calcClass_538(long l, long l2) {
        Class<?> clazz = null;
        int n = IKeyUtil.calcInt_722(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IKeyUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1614(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1615(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1616(long l, long l2) {
        int n = IKeyUtil.calcInt_722(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IKeyUtil.calcClass_538(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IKeyUtil.calcClass_538(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IKeyUtil.calcField_1614(clazz3, string2, clazz2)) != null) {
                    IKeyUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IKeyUtil.calcField_1615(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IKeyUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IKeyUtil.calcClass_538(110602102336889L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1614(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1615(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1616(long l, long l2) {
        int n = IKeyUtil.calcInt_722(l, l2);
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
                clazz3 = IKeyUtil.calcClass_538(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IKeyUtil.calcClass_538(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IKeyUtil.calcMethod_1614(clazz, string, clazz2, n2, classArray2)) != null) {
                        IKeyUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IKeyUtil.calcClass_538(110602102336889L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IKeyUtil.calcMethod_1615(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IKeyUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IKeyUtil.calcClass_538(110602102336889L, 0L);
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

    private static MethodHandle calcMethodHandle_538(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Z' || c == 'f' || c == '\u00e5' || c == 'b') {
                field = IKeyUtil.calcField_1616(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IKeyUtil.calcMethod_1616(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_718(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IKeyUtil.calcMethodHandle_538(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_808(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IKeyUtil.class, "calcObject_717", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IKeyUtil.class, "calcObject_718", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

