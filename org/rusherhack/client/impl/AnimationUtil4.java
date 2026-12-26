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
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AnimationUtil4
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public AnimationUtil4() {
        long l = longValue ^ 0x7DCAEB4AFE0AL;
        long cfr_ignored_0 = 0x7CC9791E26811E2AL ^ l;
        long cfr_ignored_1 = 0x438AF0FA1F299ED7L ^ l;
        super("AutoAccept", "Automatically accept tpa requests and duel requests", ModuleCategory.MISC);
        AnimationUtil4 animationUtil4 = this;
        long cfr_ignored_2 = 0x5E5258E2EE944382L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Deny", 3 >> 1);
        AnimationUtil4 animationUtil42 = this;
        long cfr_ignored_3 = 0x376D419315D4376L ^ l;
        animationUtil4.booleanSetting_1 = new BooleanSetting("Friends", (2 ^ 3) != 0);
        AnimationUtil4 animationUtil43 = this;
        long cfr_ignored_4 = 0x636CC9F3C8CC9579L ^ l;
        this.booleanSetting = new BooleanSetting("TPA", (2 ^ 3) != 0);
        AnimationUtil4 animationUtil44 = this;
        long cfr_ignored_5 = 0x5F8C478464E29A26L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Duels", (3 & 5) != 0);
        Setting[] settingArray = new Setting[4];
        settingArray[5 >> 3] = this.booleanSetting_2;
        settingArray[3 & 5] = this.booleanSetting_1;
        settingArray[2] = this.booleanSetting;
        settingArray[3] = this.booleanSetting_3;
        this.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_1) {
        block18: {
            block20: {
                block19: {
                    block17: {
                        var2_2 = AnimationUtil4.longValue ^ 10367942837600L;
                        var4_3 = VoidUtil8.getInt_78();
                        v0 = this;
                        this = var1_1;
                        var1_1 = v0;
                        this = this.getPacket();
                        v1 /* !! */  = this;
                        if (var4_3 != 0) break block17;
                        if (!(v1 /* !! */  instanceof ClientboundSystemChatPacket)) break block18;
                        v1 /* !! */  = this;
                    }
                    this = ((ClientboundSystemChatPacket)v1 /* !! */ ).content().getString();
                    v2 = ((Boolean)var1_1.booleanSetting_1.getValue()).booleanValue();
                    if (var4_3 == 0) {
                        if (v2 != 0) {
                            block16: {
                                var5_4 = 5 >> 3;
                                for (PlayerRelation var7_7 : JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().getFriends()) {
                                    v3 = (int)this.contains(var7_7.username());
                                    while (v3 != 0) {
                                        2 ^ 3;
                                        v3 = var5_4;
                                        if (var4_3 != 0) continue;
                                        break block16;
                                    }
                                }
                                v3 = var5_4;
                            }
                            if (v3 == 0) {
                                return;
                            }
                        }
                        v2 = ((Boolean)var1_1.booleanSetting.getValue()).booleanValue();
                    }
                    if (var4_3 == 0) {
                        if (v2 != 0) {
                            8564861312202630596L ^ var2_2;
                            v2 = this.contains("has requested to teleport");
                            if (var4_3 == 0) {
                                if (v2 != 0) {
                                    var10_8 = Globals.Minecraft;
                                    var13_9 = var10_8.player;
                                    v4 = var13_9.connection;
                                    if (((Boolean)var1_1.booleanSetting_2.getValue()).booleanValue()) {
                                        798068022906221670L ^ var2_2;
                                        v5 = "tpdeny";
                                    } else {
                                        5355950973538540970L ^ var2_2;
                                        v5 = "tpaccept";
                                    }
                                    var17_10 = v5;
                                    var16_11 = v4;
                                    var16_11.method_45730(var17_10);
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v2 = ((Boolean)var1_1.booleanSetting_3.getValue()).booleanValue();
                        }
                    }
                    if (var4_3 != 0) break block19;
                    if (v2 == 0) break block18;
                    2673176413279700537L ^ var2_2;
                    v2 = this.contains("Duel request received from");
                }
                if (var4_3 != 0) break block20;
                if (v2 == 0) break block18;
                v2 = this.lastIndexOf(" ") + (4 ^ 5);
            }
            v6 = this;
            v7 = v6.charAt(v6.length() - (4 ^ 5));
            v8 = (int)AnimationUtil4.longValue_1;
            if (var4_3 != 0) ** GOTO lbl87
            if (v7 == v8) {
                v7 = this.length();
                v8 = 3 >> 1;
lbl87:
                // 2 sources

                v9 = v7 - v8;
            } else {
                v9 = this.length();
            }
            var5_5 = v6.substring(v2, v9);
            var20_12 = Globals.Minecraft;
            var23_13 = var20_12.player;
            v10 = var23_13.connection;
            if (((Boolean)var1_1.booleanSetting_2.getValue()).booleanValue()) {
                8342535008154478402L ^ var2_2;
                v11 = " deny ";
                v12 = var5_5;
            } else {
                7084472136732757051L ^ var2_2;
                v11 = " accept ";
                v12 = var5_5;
            }
            var8_14 = v12;
            var9_15 = v11;
            7842154092452876946L ^ var2_2;
            var27_16 = "duel" + var9_15 + var8_14;
            var26_17 = v10;
            var26_17.method_45730(var27_16);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    AnimationUtil4.longValue = VectorUtil.calcUtil3_2(4272954218409846087L, 8366322506146867815L, MethodHandles.lookup().lookupClass()).calcLong_10(61539917372711L);
                    AnimationUtil4.listOfObject = new Object[63];
                    AnimationUtil4.listOfString_2 = new String[63];
                    AnimationUtil4.doVoid_1081();
                    AnimationUtil4.map = new HashMap<K, V>(13);
                    var5 = AnimationUtil4.longValue ^ 58357896040134L;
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
                    var14_3 = new String[13];
                    var12_4 = 0;
                    var11_5 = "\u00a5d\u00fdt@\u0081q\u00fa\u00e6\"\u0017\u008a\u00c0\u00c0\u00f9\u00d4\u00ca-O(\u001e\u00fe\u00d4l\u00a2R\u0010\u00ba\u0013\u0095\u0011\u00cc\u00d2\u00de|G\u001ag\u0098\u0080J?,\u008a(\u00ebQ6X\u00d2\u00a6\u0005=\u00e1\u00ed\u00e7\u0081I\u008b\u00f6\u008a2\u00c6\u00b14\u00e1\u00fa\u008f\u0017]R\u0011\u00d0\u00ba\u008d!\u00b4\u0080sk\u00de.,}\u00f6\u00ce\u00de\u00eaf\u00af\u0006o\u0016\u001a\u0092*\u00fa\u00c2\u00a2`\u001a\u00a3\u0093\u0093&\u00e7\u00b9vWW\u00cc\u00ca<\u0083\u00c4\u00b8h\u008fR\u00fa\u00dcJ\u0095\u00e3@\u00d34\u00f8\u00c5\u00ec\u00f1qC\u0089p\u00fa\u0081\u0010$\u001f\u00b4\u00c1\u00b0\u00be\u00b4\u00e7q\u0086e\u00fb\u00f0\u00a6cV\u0010\u0018\u00f0cz\u000e\u001a\u0003\u00ee\" \u0003g\u00d6\u00b4\u00c3\u00ca \u00ed\u00d9\u00c8\u00b1SA\u00c5\u0093\u00bb\u00cf\u0094}e:\u00faz(\u00d2K9@\u00a3O\u0011\u00a8Y.\u00a9.D?\u00e68\u00f9\u00d9\u00f5\u008ei\u009b\u001f\u000eP\u008f\u000ek\u00dez\u00ee\u00ac\u00af\u0015\u0099O\t\u009d\u00e8\u00a9\u00f5q\u00cd\u00dd\u001e\u00c1\u00c35>\u00b5\u0011\u00dc\u0086]\u0004\u00b1\u00eb\u00bfz7y\u008f\u001e]\u0090\u00f0\u0086\u0097\u00d5\u0006\u00dc\u0005\u0010\b\u008e(\u00a1\u00e8,~bZ\u00cc\u0096\u0010\u0096\u00f9\u0003\u0080\u0010r\u0087wr#\u0006\u00d5>\u00f5\u0006\u0095\u0000\u0015\u00afU\u00c4\u0010\u00f8\u00c9\u00c0\u00beS\u0098\u00b4v\u00c3@\u008eTK\u00c5\u0095E\u0010\u000595UkT\u001b\t\u0006\u000b\u0010\u00cf'\u00a6q\u00cf \u00a1\u0016r\u00dbP\u009ej\u00ec\u0090\u00f3\u0012\u00cee\u0001\u00cbf\u00e0\u00ce\u0014\u001b\u00cd\u00a3{\u00dc\u0004\u00e8\u009a3;\u00cb48";
                    var13_6 = "\u00a5d\u00fdt@\u0081q\u00fa\u00e6\"\u0017\u008a\u00c0\u00c0\u00f9\u00d4\u00ca-O(\u001e\u00fe\u00d4l\u00a2R\u0010\u00ba\u0013\u0095\u0011\u00cc\u00d2\u00de|G\u001ag\u0098\u0080J?,\u008a(\u00ebQ6X\u00d2\u00a6\u0005=\u00e1\u00ed\u00e7\u0081I\u008b\u00f6\u008a2\u00c6\u00b14\u00e1\u00fa\u008f\u0017]R\u0011\u00d0\u00ba\u008d!\u00b4\u0080sk\u00de.,}\u00f6\u00ce\u00de\u00eaf\u00af\u0006o\u0016\u001a\u0092*\u00fa\u00c2\u00a2`\u001a\u00a3\u0093\u0093&\u00e7\u00b9vWW\u00cc\u00ca<\u0083\u00c4\u00b8h\u008fR\u00fa\u00dcJ\u0095\u00e3@\u00d34\u00f8\u00c5\u00ec\u00f1qC\u0089p\u00fa\u0081\u0010$\u001f\u00b4\u00c1\u00b0\u00be\u00b4\u00e7q\u0086e\u00fb\u00f0\u00a6cV\u0010\u0018\u00f0cz\u000e\u001a\u0003\u00ee\" \u0003g\u00d6\u00b4\u00c3\u00ca \u00ed\u00d9\u00c8\u00b1SA\u00c5\u0093\u00bb\u00cf\u0094}e:\u00faz(\u00d2K9@\u00a3O\u0011\u00a8Y.\u00a9.D?\u00e68\u00f9\u00d9\u00f5\u008ei\u009b\u001f\u000eP\u008f\u000ek\u00dez\u00ee\u00ac\u00af\u0015\u0099O\t\u009d\u00e8\u00a9\u00f5q\u00cd\u00dd\u001e\u00c1\u00c35>\u00b5\u0011\u00dc\u0086]\u0004\u00b1\u00eb\u00bfz7y\u008f\u001e]\u0090\u00f0\u0086\u0097\u00d5\u0006\u00dc\u0005\u0010\b\u008e(\u00a1\u00e8,~bZ\u00cc\u0096\u0010\u0096\u00f9\u0003\u0080\u0010r\u0087wr#\u0006\u00d5>\u00f5\u0006\u0095\u0000\u0015\u00afU\u00c4\u0010\u00f8\u00c9\u00c0\u00beS\u0098\u00b4v\u00c3@\u008eTK\u00c5\u0095E\u0010\u000595UkT\u001b\t\u0006\u000b\u0010\u00cf'\u00a6q\u00cf \u00a1\u0016r\u00dbP\u009ej\u00ec\u0090\u00f3\u0012\u00cee\u0001\u00cbf\u00e0\u00ce\u0014\u001b\u00cd\u00a3{\u00dc\u0004\u00e8\u009a3;\u00cb48".length();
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
                        var14_3[var12_4++] = AnimationUtil4.calcString_1118(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "?\u008b*\u00ca\u0007b\u0014i\u00ca\u008a\u0011\b2\u0004^i\u0001IuH:o\u00a6\u00d5\u0010\u00bf6\u00e8\u00dexK\u001f\u0086\u001c\u00d7\u00ecc\u0002\u0017a\u0086";
                        var13_6 = "?\u008b*\u00ca\u0007b\u0014i\u00ca\u008a\u0011\b2\u0004^i\u0001IuH:o\u00a6\u00d5\u0010\u00bf6\u00e8\u00dexK\u001f\u0086\u001c\u00d7\u00ecc\u0002\u0017a\u0086".length();
                        var10_7 = 24;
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
                        var14_3[var12_4++] = AnimationUtil4.calcString_1118(var15_9).intern();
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
            AnimationUtil4.listOfString = var14_3;
            AnimationUtil4.listOfString_1 = new String[13];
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
        var2_12 = 117447169872122534L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        AnimationUtil4.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        AnimationUtil4.listOfString[6] = "\u00cb\u0088e\u00dda\u00f9\u00f9\u00d8";
        AnimationUtil4.listOfString_2[5] = "java/lang/Boolean";
        AnimationUtil4.listOfString_2[10] = "java/lang/Void";
        AnimationUtil4.listOfString_2[11] = "java/lang/Integer";
        AnimationUtil4.listOfString_2[12] = "java/lang/Character";
    }

    private static IdentifierException calcclass_151_516(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1118(byte[] byArray) {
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

    private static String calcString_1119(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7AD6;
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
            AnimationUtil4.listOfString_1[n2] = AnimationUtil4.calcString_1118(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1362(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AnimationUtil4.calcString_1119(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1557(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1352(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 45;
            case 2 -> 7;
            case 3 -> 10;
            case 4 -> 58;
            case 5 -> 9;
            case 6 -> 4;
            case 7 -> 63;
            case 8 -> 17;
            case 9 -> 1;
            case 10 -> 31;
            case 11 -> 42;
            case 12 -> 40;
            case 13 -> 11;
            case 14 -> 22;
            case 15 -> 21;
            case 16 -> 34;
            case 17 -> 30;
            case 18 -> 56;
            case 19 -> 55;
            case 20 -> 6;
            case 21 -> 39;
            case 22 -> 20;
            case 23 -> 47;
            case 24 -> 27;
            case 25 -> 48;
            case 26 -> 52;
            case 27 -> 46;
            case 28 -> 51;
            case 29 -> 49;
            case 30 -> 60;
            case 31 -> 12;
            case 32 -> 26;
            case 33 -> 14;
            case 34 -> 25;
            case 35 -> 57;
            case 36 -> 8;
            case 37 -> 5;
            case 38 -> 18;
            case 39 -> 37;
            case 40 -> 13;
            case 41 -> 19;
            case 42 -> 36;
            case 43 -> 3;
            case 44 -> 54;
            case 45 -> 33;
            case 46 -> 24;
            case 47 -> 35;
            case 48 -> 15;
            case 49 -> 53;
            case 50 -> 61;
            case 51 -> 29;
            case 52 -> 38;
            case 53 -> 50;
            case 54 -> 16;
            case 55 -> 41;
            case 56 -> 28;
            case 57 -> 43;
            case 58 -> 2;
            case 59 -> 0;
            case 60 -> 44;
            case 61 -> 32;
            case 62 -> 62;
            default -> 59;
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
        AnimationUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1081() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "}Yf=oqaCdaueq@/pqmwEu=tibG/\u0565";
        objectArray[1] = "\u0016ls$-)\nvqx7=\u001au:i0.\u001c0go+(\u0010ps$\u001d3\u0016rqk1\u000f\u001cj`c1;";
        objectArray[2] = "&'0d/P:=285D*>y)2W,{6$4H(!>%3\u000b\b;>'<Q :9";
        objectArray[3] = "m WLJtf/F\u00037lu(OJ";
        objectArray[4] = ">\u001b\u007fU\u0018#5\u0014n\u001at ;\u0016lUX";
        objectArray[5] = Boolean.TYPE;
        AnimationUtil4.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "'=_\u000bPS;']WJG+$\u0016FNO-!L\u000bCV!a^@CR==]\u000bOI,:T@\fk'+MIGe);]BMT1";
        objectArray[7] = "nG.\u000b\u0016vr],W\fbb^gF\bjd[=\u000b\rnqYg\u038c";
        objectArray[8] = "M\u000f%eMVQ\u0015'9WBA\u0016l(SJG\u00136e^SKS$.^WW\u000f'eRLF\b..\u0011nM\u00197'Z";
        objectArray[9] = "lSKJy\u0003EjWP{__~GS0NXmA\u0016mHCkMVy\u0003dzPLwCP$";
        objectArray[10] = Void.TYPE;
        AnimationUtil4.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = Integer.TYPE;
        AnimationUtil4.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = Character.TYPE;
        AnimationUtil4.listOfString_2[12] = "java/lang/Character";
        objectArray[13] = "F\u00028\u0019K^Z\u0018:EQJJ\u001bqTUBL\u001e+\u0019X[@^*CPGZ^0USNJ\u0004,\u0019iGH\t:EkNE\u0011+^VE";
        objectArray[14] = "b\u0018s\u0017Afb\u0018dKMixSdUM|\u007f\"0\r\u001f6";
        objectArray[15] = "=7|*Y|=7kvUs'|khUf \r:1\u0002$";
        objectArray[16] = "7zw[Y*7z`\u0007U%-1`\u0019U0*@0D\u0004";
        objectArray[17] = "\u0006\rgq\fK\u0006\rp-\u0000D\u001cFp3\u0000Q\u001b7$kW";
        objectArray[18] = "+\u0007\u0019\u0005Ho7\u001d\u001bYR{'\u001ePHUh![\rNNn-\u001b\u0019\u0005i\u007f0\u0001\u0017E]";
        objectArray[19] = "}8uL\\nv7d\u0003=`}<`Y";
        objectArray[20] = "-G6)fY3O,f\u0001X\"T!<'^";
        objectArray[21] = "ih,\u001c{<ur.@a(eqeQe ct?\u001c`$vve\u034e";
        objectArray[22] = "\u001f\u0007\u0014(x*\u0003\u001d\u0016tb>\u0013\u001e]ef6\u0015\u001b\u0007(k/\u0019[\u0016po1\u0004\u0006]ho+\u0007\u001a\u0001m$\u001a\u0006\u0010\u001drZ>\u0013\u001e\u0016r";
        objectArray[23] = "`p\u000eu \u0015`p\u0019),\u001az;\u00197,\u000f}JHntJ";
        objectArray[24] = "oh\u007fcZ>q`e,8\"v}";
        objectArray[25] = "*\u000ejk\\\t*\u000e}7P\u00060E})P\u001374/p\u0000";
        objectArray[26] = ",2)iZO0(+5@[ +`$DS&.:iAW3,`\u01fb";
        objectArray[27] = "*\u0001\u000elV2*\u0001\u00190Z=0J\u0019.Z(7;Lq\u000f";
        objectArray[28] = " mG\u000bT\u000f+bVD9\u000b+~b\u000f\u000b\u0016/bR\u000f";
        objectArray[29] = "a\u007fh2\u0003\r}ejn\u0019\u0019mf!\u007f\u001d\u0011kc{2\u042e";
        objectArray[30] = "#<Ag\"/?&C;8;/%\b*<3) Rg1*%`a%?8-\"U";
        objectArray[31] = "\u0017*Z\u000bH\\\fm\u0005`\u0272lE>U]Q\u0013\u00184@\\";
        objectArray[32] = "y-\b@!I<0\u001bC\\N#<\u0013c %sm\u001b\u0010lL/$\n\u0010\\\u0015;3\u0010[5\u0015%+\u0003*";
        objectArray[33] = "]>K5wJ\u000f;\u0013+JZ\u00170\n0#B\u0001]J.+M\u00111\u000f38Nl";
        objectArray[34] = "E\u0001qx(X\u0010\u0005-1HWKYe]w\u0002\u0017<tm1\u0005TAlm&\r,";
        objectArray[35] = "`*E>J6q ^<p?k#]*'h5t\u0005F\u001a/h1\ty\u001741#";
        objectArray[36] = "EP\u0010\u0000X\u007fTUQ\u0005* CKs\u0011N2C7A\u001cV>DG\u0016\bO4.";
        objectArray[37] = "M.\u000e\u001d\b<H{\f[3G0\u0010&a\u000fg\u00127V_\n2\u0010q";
        objectArray[38] = "\u00198\u001a@~+\u0002\u007fE+\u042a\u001bK,\u0015\u0016gd\u0016&\u0000\u0017";
        objectArray[39] = "j\u0001H\u007f@^dVB.?_jJRNS]{KD>\u0004IbA.";
        objectArray[40] = "G*UBp\u0017O+\u001fZO\u01a5*b]KuEC>\u0014Zuu";
        objectArray[41] = "l9 \u001eE;n:?\u0007zmo)\b\t\u0011ao)P\u000f\u0019md$-\u0012\u0016gcU";
        objectArray[42] = "\"U@c/\u001cgHS`R\u0014qV]H4\u001cu]fgRJ`LKt>\u000f}_H\tbHj\u0017\u0011`>\u0001{\u0017!";
        objectArray[43] = "!o\u0006\u0017\"Ydr\u0015\u0014_Nf}\u001c\u0001%T}xgMgG!'\u000e\u0011.V!\u0017WE-\u000f+~\u000b\f<\u000f\u001b-\u001f\u001c5Hwh\u0002\u000f65";
        objectArray[44] = "\u0016S\u0016w;;]SU{Z*J\u0004\b\u007f3&s\n\bo7@\u0016\u001cT|+*O\u001c\u0010hZ";
        objectArray[45] = "54p|wyd.{!Fw&(g%:q Epw '%\"~ *vZ";
        objectArray[46] = "*\u00039Dk\u0016tF>G\u001a\u0010yU=\\f\u0007na1[f\u000brU''$\tr^0N~\u0006n\u0002\\\u0018#\u0004uJc\u001csTl:";
        objectArray[47] = "G+ \u0005Zs\\l\u007fn\u0472C\u0015?/SC<H5:R";
        objectArray[48] = "I)+V\u000b(G~!\u0007t/Mi\u000b\n\u00043$)2_\u001a>Np2\u001b\u000eO";
        objectArray[49] = "<7+mC_'pt\u0006Wo7-p?\u000e\rkw1>>\u000f2qp6\\Sh0q\u0006";
        objectArray[50] = "\u0007#c\u001am8\\#'\u001e\u0015l\u000b'\u0013]tn\u00007&'zr\u000bklH+h\u00006]";
        objectArray[51] = "AJ'b;\u000f\u0011Zk.\nCx\u000e.s`\u0012\u0014K3`coBL7xw\u0003\u0007Q${\n";
        objectArray[52] = "\u001e[P~zDU[\u0013r\u001bAL\u000fWv\\Q%PU#uNO\tUga?\u001e[P~zDU[\u0013r\u001b";
        objectArray[53] = "n(XM\u0007}9c@S6CRc@I\\c>&]Z_\u001eh!YBKr-<JA6";
        objectArray[54] = "C?C%C.N$\u001a7s\u007fH,E6$*\u0018}\u001dZ\u0011-WxFj\r!\u0014 ";
        objectArray[55] = "\u0013\\E&5-\u000fP\u0006~Rx\u001c\u001c[x>JM]\u0004$j\u001dK\u0018Zu/q\u000e\u0005IvR\"H\u000eZom&\u0018^C\u001f";
        objectArray[56] = ".+Pn\u0007{k6Cmzsy5^x\u001a\u0017$kC>J~x\"R>z";
        objectArray[57] = "mE\u0002g&l(X\u0011d[k0[\u001fd:f,=\u0001|:|(V\b}??W\u0006\u001c55q=_\u001cq!\u0000";
        objectArray[58] = "C\u0006\u0018wP\u0000XAG\u001c\u020e0\u0011\u0012\u0017!IOL\u0018\u0002 ";
        objectArray[59] = "Cv&\u0013:']$+\u001b\u0000\u04c6 (5F=`\u001bs5\u00029\u0018";
        objectArray[60] = "\u0004f0PpqX|j\u0016\u0011d\f\u0019=\fmy]~,\u0006v{";
        objectArray[61] = "\u000e'670<\u0010u;?\n\u03cbm{b7a9Re0:i";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "^H|q3nFHkyK|ZS^41rQ@\u0005r3r]Ri7.a^/";
    }

    private static Class calcClass_968(long l, long l2) {
        Class<?> clazz = null;
        int n = AnimationUtil4.calcInt_1352(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AnimationUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2904(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2905(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2906(long l, long l2) {
        int n = AnimationUtil4.calcInt_1352(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AnimationUtil4.calcClass_968(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AnimationUtil4.calcClass_968(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AnimationUtil4.calcField_2904(clazz3, string2, clazz2)) != null) {
                    AnimationUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AnimationUtil4.calcField_2905(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AnimationUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AnimationUtil4.calcClass_968(1381870036843012L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2904(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2905(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2906(long l, long l2) {
        int n = AnimationUtil4.calcInt_1352(l, l2);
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
                clazz3 = AnimationUtil4.calcClass_968(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AnimationUtil4.calcClass_968(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AnimationUtil4.calcMethod_2904(clazz, string, clazz2, n2, classArray2)) != null) {
                        AnimationUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AnimationUtil4.calcClass_968(1381870036843012L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AnimationUtil4.calcMethod_2905(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AnimationUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AnimationUtil4.calcClass_968(1381870036843012L, 0L);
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

    private static MethodHandle calcMethodHandle_968(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == '\u00ef' || c == 'q' || c == '\u00db') {
                field = AnimationUtil4.calcField_2906(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ef' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AnimationUtil4.calcMethod_2906(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'O' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1363(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AnimationUtil4.calcMethodHandle_968(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1558(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AnimationUtil4.class, "calcObject_1362", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AnimationUtil4.class, "calcObject_1363", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

