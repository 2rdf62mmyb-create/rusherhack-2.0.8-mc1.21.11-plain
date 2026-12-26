/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.ObjectIntPair;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.world.BossEvent;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.FormattedText;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.gui.IMixinBossHealthOverlay;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.BossStackMode;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.Event;
import org.rusherhack.client.impl.events.game.render.Mode;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class LerpingBossEventUtil
extends ToggleableModule {
    private final EnumSetting<BossStackMode> enumSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x3CB960546673L;
        return this.enumSetting.getDisplayValue();
    }

    private void doclass_332_5(GuiGraphics class_3322, int n, int n2, BossEvent object, int n3, Identifier[] class_2960Array, Identifier[] class_2960Array2) {
        block0: {
            long l = longValue ^ 0x75975CE38D9DL;
            LerpingBossEventUtil lerpingBossEventUtil = lerpingBossEventUtil2;
            LerpingBossEventUtil lerpingBossEventUtil2 = object;
            object = lerpingBossEventUtil;
            long cfr_ignored_0 = 0x7C71258526BA10A4L ^ l;
            class_3322.method_70846(RenderPipelines.GUI_TEXTURED, class_2960Array[lerpingBossEventUtil2.method_5420().ordinal()], 182, 5, 3 >> 2, 3 & 4, n, n2, n3, 5);
            if (lerpingBossEventUtil2.method_5415() == BossEvent.class_1261.PROGRESS) break block0;
            long cfr_ignored_1 = 0x7C71258526BA10A4L ^ l;
            class_3322.method_70846(RenderPipelines.GUI_TEXTURED, class_2960Array2[lerpingBossEventUtil2.method_5415().ordinal() - (3 & 5)], 182, 5, 3 & 4, 3 >> 2, n, n2, n3, 5);
        }
    }

    @Subscribe
    private void setEvent(Event object) {
        long l = longValue ^ 0x680CCEA3D993L;
        String string = Search.getString();
        LerpingBossEventUtil lerpingBossEventUtil = object2;
        Object object2 = object;
        object = lerpingBossEventUtil;
        Object object3 = object2;
        if (string != null) {
            if (!((Event)object3).getMode().equals((Object)Mode.BOSS_HEALTH)) {
                return;
            }
            object3 = object2;
        }
        ((EventCancellable)object3).setCancelled((3 & 5) != 0);
    }

    private void doclass_332_6(GuiGraphics class_3322, int n, int n2, BossEvent object) {
        block0: {
            long l = longValue ^ 0x355376F1989DL;
            LerpingBossEventUtil lerpingBossEventUtil = lerpingBossEventUtil2;
            LerpingBossEventUtil lerpingBossEventUtil2 = object;
            object = lerpingBossEventUtil;
            long cfr_ignored_0 = 0x42A434E4AF2E4EF1L ^ l;
            super.doclass_332_5(class_3322, n, n2, (BossEvent)lerpingBossEventUtil2, 182, BossHealthOverlay.BAR_BACKGROUND_SPRITES, BossHealthOverlay.OVERLAY_BACKGROUND_SPRITES);
            long cfr_ignored_1 = 0x7C7165410CA805A4L ^ l;
            int n3 = Mth.method_53063((float)lerpingBossEventUtil2.method_5412(), (int)(3 & 4), (int)182);
            if (n3 <= 0) break block0;
            super.doclass_332_5(class_3322, n, n2, (BossEvent)lerpingBossEventUtil2, n3, BossHealthOverlay.BAR_PROGRESS_SPRITES, BossHealthOverlay.OVERLAY_PROGRESS_SPRITES);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventRender2D(EventRender2D var1_1) {
        block9: {
            block8: {
                var2_2 = LerpingBossEventUtil.longValue ^ 133259541873971L;
                var4_3 = Search.getString();
                var5_4 = this;
                if (var5_4.enumSetting.getValue() == BossStackMode.HIDE) {
                    return;
                }
                this = new HashMap<K, V>();
                v0 = var6_5 = ((IMixinBossHealthOverlay)Globals.Minecraft.gui.method_1740()).getEvents().entrySet().iterator();
                while (v0.hasNext()) {
                    var7_7 = var6_5.next();
                    var8_9 = var7_7.getValue().method_5414().getString();
                    this.compute(var8_9, (BiFunction<String, ObjectIntPair, ObjectIntPair>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, lambda$onRender2D$0(java.util.Map$Entry java.lang.String it.unimi.dsi.fastutil.objects.ObjectIntPair ), (Ljava/lang/String;Lit/unimi/dsi/fastutil/objects/ObjectIntPair;)Lit/unimi/dsi/fastutil/objects/ObjectIntPair;)(var7_7));
                    if (var4_3 != null) {
                        v0 = var6_5;
                        continue;
                    }
                    break block8;
                }
                v1 = this.isEmpty();
                if (var4_3 != null) {
                    if (v1 != 0) {
                        return;
                    } else {
                        ** GOTO lbl22
                    }
                }
                break block9;
            }
            v1 = var1_1.getGraphics().method_51421();
        }
        var6_6 = v1;
        2583104697104310285L ^ var2_2;
        var7_8 = 12;
        v2 = var8_9 = this.entrySet().iterator();
        while (v2.hasNext()) {
            this = (Map.Entry)var8_9.next();
            1532395771473772301L ^ var2_2;
            var9_10 = var6_6 / 2 - 91;
            var10_11 = var7_8;
            var11_12 = (LerpingBossEvent)((ObjectIntPair)this.getValue()).first();
            var12_13 = ((ObjectIntPair)this.getValue()).secondInt();
            var5_4.doclass_332_6(var1_1.getGraphics(), var9_10, var10_11, (BossEvent)var11_12);
            v3 = (String)this.getKey();
            if (var12_13 != (3 & 5)) {
                8306405363452973052L ^ var2_2;
                v4 = new Object[2 ^ 3];
                v4[3 >> 2] = var12_13;
                v5 = String.format(" (x%d)", v4);
            } else {
                v5 = "";
            }
            this = Component.method_43470((String)(v3 + v5));
            var9_10 = Globals.Minecraft.font.method_27525((FormattedText)this);
            var9_10 = var6_6 / 2 - var9_10 / 2;
            4465868631021283578L ^ var2_2;
            2615601322407374638L ^ var2_2;
            var1_1.getGraphics().method_27535(Globals.Minecraft.font, (Component)this, var9_10, var10_11 -= 9, 0xFFFFFF);
            1812327532343330585L ^ var2_2;
            v6 = 3 & 5;
            Objects.requireNonNull(Globals.Minecraft.font);
            1858859224252975886L ^ var2_2;
            if ((var7_8 += 10 + 9) >= var1_1.getGraphics().method_51443() / 3) break;
            v2 = var8_9;
        }
    }

    public LerpingBossEventUtil() {
        long l = longValue ^ 0x3FFB5508A87DL;
        LerpingBossEventUtil lerpingBossEventUtil = this;
        long cfr_ignored_0 = 0x2A5B85E0DE1FAA02L ^ l;
        long cfr_ignored_1 = 0x25CE0BE5A41B694AL ^ l;
        super("BossStack", "Modify the boss bars", ModuleCategory.RENDER);
        LerpingBossEventUtil lerpingBossEventUtil2 = this;
        long cfr_ignored_2 = 0x62011FF8744D515DL ^ l;
        lerpingBossEventUtil.enumSetting = new EnumSetting<BossStackMode>("Mode", BossStackMode.STACK);
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 & 4] = this.enumSetting;
        lerpingBossEventUtil.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ ObjectIntPair lambda$onRender2D$0(Map.Entry object, String string, ObjectIntPair object2) {
        int n;
        long l = longValue ^ 0x75C18F7DEB61L;
        String string2 = Search.getString();
        Object object3 = object;
        object = object2;
        object2 = object3;
        LerpingBossEvent class_3452 = (LerpingBossEvent)object2.getValue();
        Object object4 = object;
        if (string2 != null) {
            if (object4 == null) {
                n = 1;
                return ObjectIntPair.of((Object)class_3452, (int)n);
            }
            object4 = object;
        }
        n = object4.secondInt() + (3 & 5);
        return ObjectIntPair.of((Object)class_3452, (int)n);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LerpingBossEventUtil.longValue = VectorUtil.calcUtil3_2(3851231168070626458L, -1570883480254932655L, MethodHandles.lookup().lookupClass()).calcLong_10(242287170814292L);
                        LerpingBossEventUtil.listOfObject = new Object[111];
                        LerpingBossEventUtil.listOfString_2 = new String[111];
                        LerpingBossEventUtil.doVoid_604();
                        LerpingBossEventUtil.map = new HashMap<K, V>(13);
                        var11 = LerpingBossEventUtil.longValue ^ 124636067378903L;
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
                        var20_3 = new String[4];
                        var18_4 = 0;
                        var17_5 = "v\u0017pH\b,\u0095\u009fS\u008f\u0088\u00afP\u00a9\u00f2\u00d1\u00cb\u0085_\u00d6\f\u0088k\u0082\u0010a\u00db\u009b\u00bf\u00f8\u0089q\u007f]\u0092\u0000&\u0002\u00f3)\u00a0";
                        var19_6 = "v\u0017pH\b,\u0095\u009fS\u008f\u0088\u00afP\u00a9\u00f2\u00d1\u00cb\u0085_\u00d6\f\u0088k\u0082\u0010a\u00db\u009b\u00bf\u00f8\u0089q\u007f]\u0092\u0000&\u0002\u00f3)\u00a0".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = LerpingBossEventUtil.calcString_501(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u001a\u00a7\u00b6\u00ac\u0080\u00e9\u00da\u0000\u00de\u0090\u00b1\u00a2`\u0085\u0081\u00a7(&\u00d7h{\u00ad\u00e8\u008e\u00be\u00e5\u00fa\u0089\u0012\u00e6\u00af\u00da\"\u0084\u0086\u00da\u00b2\u009bq\u00ad\u00ba\u00cc\u009b%\u00b9\u009fhP\u00c1\")\u008e0d\u009a\u00c0\u008f";
                            var19_6 = "\u001a\u00a7\u00b6\u00ac\u0080\u00e9\u00da\u0000\u00de\u0090\u00b1\u00a2`\u0085\u0081\u00a7(&\u00d7h{\u00ad\u00e8\u008e\u00be\u00e5\u00fa\u0089\u0012\u00e6\u00af\u00da\"\u0084\u0086\u00da\u00b2\u009bq\u00ad\u00ba\u00cc\u009b%\u00b9\u009fhP\u00c1\")\u008e0d\u009a\u00c0\u008f".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = LerpingBossEventUtil.calcString_501(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                LerpingBossEventUtil.listOfString = var20_3;
                LerpingBossEventUtil.listOfString_1 = new String[4];
                LerpingBossEventUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "T\u0002\u00f3K)\u0018\u00d6\u0001\u0018=4\u001a\u00b5\u0085p\u00e7j\u008e\u00d0\u00a7\u0014X\u00af\u00b5\u0096\u00c1\u001a4oIv\u00c3\u00a0\u0013\u00fa\u0003-\u00d2y,\u00ba\u0099\u0014?\u0018b\u0000J";
                var5_15 = "T\u0002\u00f3K)\u0018\u00d6\u0001\u0018=4\u001a\u00b5\u0085p\u00e7j\u008e\u00d0\u00a7\u0014X\u00af\u00b5\u0096\u00c1\u001a4oIv\u00c3\u00a0\u0013\u00fa\u0003-\u00d2y,\u00ba\u0099\u0014?\u0018b\u0000J".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00a1\u0017\u00ad\t9\u00a1\u00c4\u001dS\u00dca\u0085t\u00c1\u000fd";
                    var5_15 = "\u00a1\u0017\u00ad\t9\u00a1\u00c4\u001dS\u00dca\u0085t\u00c1\u000fd".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        LerpingBossEventUtil.listOfLong = var6_12;
        LerpingBossEventUtil.listOfInteger = new Integer[8];
        LerpingBossEventUtil.listOfString_2[4] = "java/lang/Float";
        LerpingBossEventUtil.listOfString_2[9] = "java/lang/Integer";
        LerpingBossEventUtil.listOfString_2[12] = "java/lang/Void";
        LerpingBossEventUtil.listOfString_2[17] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_277(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_501(byte[] byArray) {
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

    private static String calcString_502(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7BF7;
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
            LerpingBossEventUtil.listOfString_1[n2] = LerpingBossEventUtil.calcString_501(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_709(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LerpingBossEventUtil.calcString_502(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_797(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_713(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7980;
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
            LerpingBossEventUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_714(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = LerpingBossEventUtil.calcInt_713(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_798(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_715(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 4;
            case 2 -> 0;
            case 3 -> 61;
            case 4 -> 12;
            case 5 -> 40;
            case 6 -> 37;
            case 7 -> 58;
            case 8 -> 48;
            case 9 -> 42;
            case 10 -> 41;
            case 11 -> 25;
            case 12 -> 22;
            case 13 -> 24;
            case 14 -> 5;
            case 15 -> 60;
            case 16 -> 36;
            case 17 -> 16;
            case 18 -> 45;
            case 19 -> 51;
            case 20 -> 26;
            case 21 -> 49;
            case 22 -> 7;
            case 23 -> 46;
            case 24 -> 52;
            case 25 -> 54;
            case 26 -> 19;
            case 27 -> 32;
            case 28 -> 56;
            case 29 -> 11;
            case 30 -> 63;
            case 31 -> 59;
            case 32 -> 9;
            case 33 -> 18;
            case 34 -> 35;
            case 35 -> 30;
            case 36 -> 31;
            case 37 -> 20;
            case 38 -> 47;
            case 39 -> 38;
            case 40 -> 28;
            case 41 -> 23;
            case 42 -> 62;
            case 43 -> 44;
            case 44 -> 17;
            case 45 -> 2;
            case 46 -> 34;
            case 47 -> 21;
            case 48 -> 39;
            case 49 -> 8;
            case 50 -> 27;
            case 51 -> 33;
            case 52 -> 3;
            case 53 -> 29;
            case 54 -> 6;
            case 55 -> 10;
            case 56 -> 14;
            case 57 -> 53;
            case 58 -> 43;
            case 59 -> 13;
            case 60 -> 1;
            case 61 -> 15;
            case 62 -> 50;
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
        LerpingBossEventUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_604() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002''r:J\u0002'0.6E\u0018l006P\u001f\u001d`o`";
        objectArray[1] = "\u001f*\u0006H\u000b*)\u000f\u0006H\u001cv%\u0000\u001c\u0003\u001ch%\u0015\u001brM=rVS";
        objectArray[2] = "/+j\u001bI\\\u0019\u000ej\u001b^\u0000\u0015\u0001pP^\u001e\u0015\u0014w!\u000fKBW?";
        objectArray[3] = "A7w\u0007wwA7`[{x[|`E{m\\\r2\u001b/'";
        objectArray[4] = Float.TYPE;
        LerpingBossEventUtil.listOfString_2[4] = "java/lang/Float";
        objectArray[5] = "+F&D\u001c\u001c\u001dc&D\u000b@\u0011l<\u000f\u000b^\u0011y;~Z\u000bF:s";
        objectArray[6] = " X\u001ap\u007f\u000e\u0016}\u001aphR\u001ar\u0000;hL\u001ag\u0007J9\u0019M$O";
        objectArray[7] = "y\u0019f\u007fO.e\u0003d#U:u\u0000/2Q2s\u0005u\u007fT6f\u0007/\u025b";
        objectArray[8] = "\u0016J)\u0002\u0012&\u0016J>^\u001e)\f\u0001>@\u001e<\u000bpn\u001fM";
        objectArray[9] = Integer.TYPE;
        LerpingBossEventUtil.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "nUh*<NXph*+\u0012T\u007fra+\fTju\u0010zY\u0003)=";
        objectArray[11] = "7\u000f\u0004Tl\u001c\u0001*\u0004T{@\r%\u001e\u001f{^\r0\u0019n*\u000bZsQ";
        objectArray[12] = Void.TYPE;
        LerpingBossEventUtil.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "p?\u0010NFLp?\u0007\u0012JCjt\u0007\fJVm\u0005WU\u0018\u0017";
        objectArray[14] = "\u0003%&\u001avZ\u0003%1FzU\u0019n1Xz@\u001e\u001fc\u0001*";
        objectArray[15] = "\"wC9\u0002S>mAe\u0018G.n\nt\u001cO(kP9\u0019K=i\nr\u0006C#qW9\u0017G `\ne\u0015H)`V9\u0533";
        objectArray[16] = "\u000f(%\"\\x\u0004'4m=v\u000f,07";
        objectArray[17] = Boolean.TYPE;
        LerpingBossEventUtil.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "\u001aS\u0007De[\u0006I\u0005\u0018\u007fO\u0016JN\t{G\u0010O\u0014D~C\u0005MN\u031a";
        objectArray[19] = "E';]\t\u001aN(*\u0012t\u0002]/#[";
        objectArray[20] = "\u001bbL\u001e*l\u0007xNB0x\u0017{\u0005S4p\u0011~_\u001e1t\u0004|\u0005U.|\u001adX\u001e?x\u0019u\u0005B=w\u0010uY\u001e\u0456";
        objectArray[21] = "v!1)}Zj;3ugNz8xd`]|}3qjAm}\"~\u007fJ7\u0016 ba[Z28djCu24kj";
        objectArray[22] = ">46s&\u0017\".4/<\u00032-\u007f>8\u000b4(%s5\u00128h785\u0016$44s9\r53=8z/>\"$11!024:;\u0010(";
        objectArray[23] = "!'\u0016\u00141>==\u0014H+*->_Y/\"+;\u0005\u0014*&>9_H&%*0\u0003\u0014\u015a";
        objectArray[24] = "'|'g?N;f%;%Z+en*\"I- 3,9O!`'g\bU=c\u0013,9O!`'";
        objectArray[25] = "X*iGM\u001cD0k\u001bW\bT3 \nS\u0000R6zGV\u0004G4 \u02e0";
        objectArray[26] = "\u0005 @\u0015\u0013s\u0019:BI\tg\t9\tX\ro\u000f<S\u0015\u0000v\u0003|A^\u0000r\u001f B\u0015\fi\u000e'K^OK\u00056RW\u0004";
        objectArray[27] = "\u0015'94Ux<\u001e%.W$&\n5-\u001c5!\u00193hA3:\u001f?(Ux\u001d\u000e\"2[8)P";
        objectArray[28] = "\"C7X\u0012m<K-\u0017qy8\u0006\u0004WHj1";
        objectArray[29] = "]\u001a\nH&)Y\u0007\nY;)\u001a\bEN<5@\u0007H\u0013'\"^\u000bGI;n{\fNX+4}\u0000Pm))F";
        objectArray[30] = "\u0019,bo\u001b-\u0007$x z:\u0019(wzF";
        objectArray[31] = "w^.o^N|Q? 9LiZ?k\u0002";
        objectArray[32] = "\u001bW6ZZ?\u0005_,\u00159+\u0001";
        objectArray[33] = "H\u0015YW~tV\u001dC\u00186tL\u0017[_?o\f6Fp%oA\u0000FY>";
        objectArray[34] = "7$^\u001b\n'+>\\G\u00103;=\u0017V\u0017 =xJP\f&18^\u001b+7,\"P[\u001f";
        objectArray[35] = "6\u000eD*\u0010A(\u0006^emQ(";
        objectArray[36] = "i._u\rEw&E:jDf=H`LB";
        objectArray[37] = "|J\u0017xr*|J\u0000$~%f\u0001\u0000:~0apQc)r";
        objectArray[38] = "e\u001an;.Ve\u001ayg\"Y\u007fQyy\"Lx /'v\u000f";
        objectArray[39] = "y|joL^y|}3@Qc7}-@DdF-s\u0018";
        objectArray[40] = "(`5t&S(`\"(*\\2+\"6*I5Zrh|";
        objectArray[41] = "]Wh\\\r+]W\u007f\u0000\u0001$G\u001c\u007f\u001e\u00011@m/CP";
        objectArray[42] = "\u0018\u0019wX-\u0013\u0004\u0003u\u00047\u0007\u0014\u0000>\u00153\u000f\u0012\u0005dX>\u0016\u001eEv\u0013>\u0012\u0002\u0019uX<\t\u001a\u0006q\u0018;H\u0016\u0019wX\u001a\b\u0014\u0003q\u0018+4\u0012\ru\u0004:\b\u0014\u000e";
        objectArray[43] = ")\u0015-K-85\u000f/\u00177,%\fd\u00063$#\t>K>=/I+\u0006<(5\u0014%\u0017,c!\u0012#K\u0016\u0000/\u001f#\u000b\u001d\"5\u0014\u0002\u0000>!2\u000f\u0005\u0013:?*\u00063";
        objectArray[44] = ",n\u0000+\u001b2YN\u000b$\n}8@\u0000/\u000e'L";
        objectArray[45] = "\u001da;*zq\u001da,vv~\u0007*,hvk\u0000[z7# ";
        objectArray[46] = "qwYA\u0012_mm[\u001d\bK}n\u0010\f\fC{kJA\u0001Zw+y\u0003\u000fH\u007fiM";
        objectArray[47] = "c\u001b\u0001\u0010N\u0018c\u001b\u0016LB\u0017yP\u0016RB\u0002~!F\n\u0016";
        objectArray[48] = "X\u001e:&R\u0002D\u00048zH\u0016T\u0007skL\u001eR\u0002)&A\u0007^B8~E\u0019C\u001fszE\u0019S\t/&e\u0001R\u0002)ZE\u0019S\t/:d";
        objectArray[49] = "C5\u0002e~!C5\u00159r.Y~\u0015'r;^\u000fGy&q\t3\u001a*`;raD}#";
        objectArray[50] = "d\nZ-R{d\nMq^t~AMo^ay0\u001f1\n+.\fBbLaU^\u001c5\u000e";
        objectArray[51] = "ew]H\u0017\u0003ewJ\u0014\u001b\f\u007f<J\n\u001b\u0019xM\u0018VMS2";
        objectArray[52] = ":\u001f:5Ip3\u00119|\n}5\u0011-~\u0017{w\u0000>kAs0\u001e25vz7\u00142itv)\u0015;rJz";
        objectArray[53] = "(Q\u000b&|:(Q\u001czp52\u001a\u001cdp 5kM1'c";
        objectArray[54] = "%\u0015AmB%&OFb/zr\u0003B:CH\"C\u001b`/nn\u0018@a\u0011o{\u0003A]";
        objectArray[55] = "\u0006\u0004\nY2_V\u0016\t[L\u04dci\b\u0004\u001d#I\u0007\u001e\u001d\u001f|9\u0005\u0006[O<W\u0013\u001fY\u0010L";
        objectArray[56] = "K]w^_.WZmA5!G\u0001`Br1.[{\u0011\u0005#B\u0006bR\r_K]w^_.WZmA5";
        objectArray[57] = "\"3eNuN{a<\u000f\f\u001e(vR\u001bh\f(\nf\u0013r\u0018>`}\f=@E";
        objectArray[58] = "I\u001dFM;\u000bA\u001a\u001fN\u0002\u000fJ\fUNY\u000fPpHZy\u001cN\u0015\u0017Zs\u001b,";
        objectArray[59] = "B:\u0017VC\u000eC/\fW\u007f^R&\u0014X(\r\fzM4\u000eAT)L\n\u000fTO(";
        objectArray[60] = "\nP}\u001b#\u0015\u0017\nt\u0005L\u04b0g\u0007h\\/\u0004\u0003\u0002n\u0011(x";
        objectArray[61] = "\tK[s\u0010\u0018UHEe!\u04d24\u001aC;@\u0011\rBPn\u0019}\nA\u0001:]\u0011WXB2!CR\u0019\u000fvM\u001eKZ\u0007\n\u001b\u0017W\u0017R0\u0018MP\u0018?:N\u0012\n\u001f\u000e:\\\u0002\u0005'";
        objectArray[62] = "\u0018\u001fh\\{\u0017\u001bEoS\u0016HO\tk\u000bzz\u001fI2V\u0016\u0016\u0012H;Qo\u0010\u0019Epl";
        objectArray[63] = ".\u0007:<#{2[?r_'9G8d3\u0015m\u0004d;_\u007fj@eln#0PX";
        objectArray[64] = "l\u000eb\u000eI|f\u0011g\u001a2kl\tH\bT{l\u0011g\f^\u0010j\u001e{\u0005K}\u007f\u00173\\2 n\u001a=Y\u0003 |\n2a";
        objectArray[65] = "]R\u001aHdQXTWO\u0018\u007fsw~|Xx}hyk\u0018\\J\u0013FW|YL^A";
        objectArray[66] = "]y8\u0011d\u0018O15\u001b]_!%9A2\u0003O3 CmsM+f\u0013-\u001d[2dL]";
        objectArray[67] = "L)\u0019'J\fG!\u0001qq)m\u001c%\u0017\u0011\u0010]`Sr\u001a\u0018E6";
        objectArray[68] = "cb};\"8;q(bNd3b,=\"Vc'pfu\u0001`xrj2m=a1bN";
        objectArray[69] = "a!cA<7={s|=g1{t+o;g#%|l~7or\u0017/>8!";
        objectArray[70] = "V\\\u000e$\f\t\n\u0006\u001e\u0019\rY\u0006\u0006\u0019N_\u0005P^I\u0019\\@\u0000\u0012\u001fr\u001f\u0000\u000f\\";
        objectArray[71] = "\u000fB\r\fZ\u0011SA\u0013\u001ak\u044d2\u0013\u0015D\n\u0018\u000bK\u0006\u0011St\fHWE\u0017\u0018QQ\u0014MkJT\u0010Y\t\u0007\u0017MSQuQ\u001eQ\u001e\u0004ORDV\u0011iK\rJ\u0002R\u0005\u0016\u0014\t\n.V\r\u0000\u0004XE\u0015M\u000fJ2\u0011\u0011\u001e\u001b\u001eYRQ\u0011Ut\u0002A\u0006KSE\u0002S\u0016Dk";
        objectArray[72] = "\u0015~kh^\u001b\u0003gi7.\u001b\u001ef3nRu\u0015~kh^\u001b\u0003gi7.\b\u0018 lwA\u000b\u001dxf\u0007B\u0017Ds&iT\u000eF,V";
        objectArray[73] = "XR/ dxXP)/\u001afN\u0013rxvT\u0019P/%'\u0003]\u0012\u007foq|Q\u0011xy\u001a=EQ\"cv`\\\u0012*\u001f";
        objectArray[74] = "j#D\u000b.#e8\u001d\u0000\u0016<x/\u0019\rz\u000e(o@V\u0016 )4\u0019Q*%rcBj";
        objectArray[75] = "j\u0001\u001d@\u001e?oZJ\u001b%l~A!\\_buRzLG>|M\u0014Z^<#=";
        objectArray[76] = "Qp\u007fpH\u0004\tc*)$X\u0001p.vHjQ5r+\u001d=Rjp!XQ\u000fs3)$";
        objectArray[77] = "\u0016\u0011mo\u0018\f\u0013J6/q\u000b\u0018\u001bmw\u001d1\u0013\f\n/\u0017NE\ffr\u000e\rMp";
        objectArray[78] = "\"'\u0001e\u001d\u000b!}\u0006jpTu1\u00022\u001cf%qXmp@t-^h\tPa.\u000fU";
        objectArray[79] = "@nLR2\bD,\u001c\u000e\t\u0006Ol\u007f\u000bm\u0014O\u0010K\u0003w\u0000YzP\u001c8X\"";
        objectArray[80] = "U3xP\u001d\u0002T9|P~\u0014\\$~M\u0004\u0003w:ej\u0003\nU]iM\u0000\u0007J7rRO_17bR\u0017\u0015[,}\u001dOn";
        objectArray[81] = "\u000boP'U|\u0003h\t$lt\u0015O\\-\u0010dniR-\bl\u0003|[eQ\u0015";
        objectArray[82] = "k\u0006\u0006IT`c\u0001_Jmbi\u000e\u0017F\u0011d\u000e\u0001\u000eE\u0004rd\u001a\u0011\n\\\th\u0005\u001eGSnr\u0012\u001f\u000bmco\u0015\u0006@\u0007xpZ^;";
        objectArray[83] = "\u0001xZ^\u0007:\u0000mA_;c\ne\\ZR`p7[\u0002\u000bx\u001cjBA\u0003\u0004";
        objectArray[84] = "Rl`\u001cH\u001cBycMu\u0002YlaF\u001c\u0001#>f\u001eE\u0019Oc\u007f]Me";
        objectArray[85] = "\u0015\u00109O\u0019\u0013\u0015W:\u0019eC\u0018W\u0010\u001f\u001eT\u0011B- \fH\bF\\\u0012\u0007\u0011\u001a[2\u0004\u001e\u0013E+";
        objectArray[86] = "\u0013((R\u000e \u0016ss\u0012g2\u001134Pg6\u00117&W\r-\u000ex~,";
        objectArray[87] = "123\u0004VK(&2A3\u0011$(u}Y\u001671r\u0017B\txi\t";
        objectArray[88] = "D\u0001\u0012?.V\u0018[\u0002\u0002/\u0006\u0014[\u0005U}ZB\u0003W\u0002~\u001f\u0012O\u0003i=_\u001d\u0001";
        objectArray[89] = "'+&Q\u001b>\u007f8s\bwbw+wW\u001bP%o'\fI\u0007#o|\u000f\u000b|}2&\nN\u0007#n']\u000b{!2g\u0001\t\u0007$1)\u0000\u000bky(j\bw9|i'L\u001bde*/0Ia$gk\\\u0014xgo\u0017\u000e\u00119*+{S\bz\"W)VI7f;tO\n?\u001aiq\u000eG{v4hMO\u0007$1)\u0000\u000bky(j\bw9|i'L\u001bde*/0Ghui/\u0001Gzef\u0017";
        objectArray[90] = "\u0006+!2\"\u0018\r#9d\u0019&:\u001b\u001bA\u0019\u001d\u001f#`9|\u0016\u0017;6";
        objectArray[91] = "Ug^=)NP<\tf\u0012\u0017A'Y:~%\u0010`\u0005b*r@9\u00042b\u001cV \u0006m\u0012\u000bS2\u00064-\u0002S<I]";
        objectArray[92] = "l6H\u001c\u0016\u0010i>\b]pS`5\u0012W\fDw\u0001\u001eP\fHk5\b,\u0011Us;\rS\u0010L<6s\u001c\u001fF3bB\u001c\rV<Z";
        objectArray[93] = "w&>\u0019Q\u0010sdnEj\u001ex$\u0010D\u001bq\u007f9-@\u0011\u001bd&b\u0018j";
        objectArray[94] = "9={/\u0011ja..v}6i=*)\u0011\u0004>~wu@S\u007f|wq\u0003(\u007f~q~}*8&*uA/cqqNC5:q6\"\u001e,yyJp\u001bm4=&-\u0002.<At(Ccx-)1\u0000k\u0004q%!Ck5q71LS";
        objectArray[95] = "'\\\u001c^}r{\u0006\fc|\"w\u0006\u000b4.~!^Xc-;q\u0012\r\bn{~\\";
        objectArray[96] = "bR\u0005j\u001f\u0001{F\u0004/z]sCy~\nA\u001aSTk\u001eDwF]#G=";
        objectArray[97] = "\u0002\u000289Ll]\u00022>.h\u0019\n9.Rn\u001fg;-\u0014p\u0000[\"9\u00155e";
        objectArray[98] = "8m\u0019K:\rol\u0005_H\u0001d}\u0000H$34:X\u0011sd21]\u001fu\u001d4:PTHZo?PS$\u0007v|X/v\u000271\u001cC+\u001bt9`\u0011.Z9}\fL7\u00191\u0001";
        objectArray[99] = "Nko\b\u0016\u000bLy:Z}\u0000T{3\u000e*W\n)mb\u0006S\b))\u0019\u0006Q\u000e&";
        objectArray[100] = "9\u001b\u0004\u001949i\u0005C\b\r\u0002\u001a<t5WX9\u001b\u0004\u001949i\u0005C\b";
        objectArray[101] = "n\u000eD)q\u0014l\u001c\u0011{\u001a\u001ft\u001e\u0018/MH*KAC`MwL\u0000z|\u0011r\u0002";
        objectArray[102] = "MD0zAUHB}}=\\]Gf}F1N[qpF[UD>(=ZOBk`POF\n2\u0019";
        objectArray[103] = "\u00062_u<o\u0003i\u00045Ut\u000bSRj+z\u001e9Iud\"em^5eo\t0Gvm\u0013\u00062_u<o\u0003i\u00045U";
        objectArray[104] = "\u0005XG\\\u000bp\t\r\u0004Fh\u054di\u000f\u001e\u0000\u0007r\u0007\u0019\u0007\u0002X\u0002";
        objectArray[105] = "HA}@+R\nChHSA[JpK\u0004\u0012\u0004\u0017$\u001cS\u0016\u0002L+[(H_\u0016.\u001e";
        objectArray[106] = "+:DzKkw9Zlz\u010d\u00166\u001bfKr)6\\e\u001d";
        objectArray[107] = "M\"U)lqNvKsUp]2gn8yL5*u8vBwC}?/AN";
        objectArray[108] = " +97GK|('!vG\u001dv#*\u0011Er=b~L.,99)\u001dAgxmtv";
        objectArray[109] = "Fd$7\u0002N]q}'\u007f\u0017R\u000fc%G\u0018Rja7\u0012J";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\\%BH!hK\"E\u0005\u0011yA=i\u000fxnL M\u000e\u0011+PpG\u0019(sC%\u001eu";
    }

    private static Class calcClass_533(long l, long l2) {
        Class<?> clazz = null;
        int n = LerpingBossEventUtil.calcInt_715(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LerpingBossEventUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1599(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1600(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1601(long l, long l2) {
        int n = LerpingBossEventUtil.calcInt_715(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LerpingBossEventUtil.calcClass_533(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LerpingBossEventUtil.calcClass_533(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LerpingBossEventUtil.calcField_1599(clazz3, string2, clazz2)) != null) {
                    LerpingBossEventUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LerpingBossEventUtil.calcField_1600(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LerpingBossEventUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LerpingBossEventUtil.calcClass_533(1170392271752637L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1599(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1600(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1601(long l, long l2) {
        int n = LerpingBossEventUtil.calcInt_715(l, l2);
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
                clazz3 = LerpingBossEventUtil.calcClass_533(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LerpingBossEventUtil.calcClass_533(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LerpingBossEventUtil.calcMethod_1599(clazz, string, clazz2, n2, classArray2)) != null) {
                        LerpingBossEventUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LerpingBossEventUtil.calcClass_533(1170392271752637L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LerpingBossEventUtil.calcMethod_1600(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LerpingBossEventUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LerpingBossEventUtil.calcClass_533(1170392271752637L, 0L);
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

    private static MethodHandle calcMethodHandle_533(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Q' || c == 'q' || c == '\u00f9' || c == 'p') {
                field = LerpingBossEventUtil.calcField_1601(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LerpingBossEventUtil.calcMethod_1601(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_710(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LerpingBossEventUtil.calcMethodHandle_533(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_799(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LerpingBossEventUtil.class, "calcObject_709", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LerpingBossEventUtil.class, "calcInt_714", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(LerpingBossEventUtil.class, "calcObject_710", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

