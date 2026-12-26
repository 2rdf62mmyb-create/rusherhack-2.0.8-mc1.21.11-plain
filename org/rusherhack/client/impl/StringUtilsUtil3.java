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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.GameProfileUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload6;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class StringUtilsUtil3
extends ToggleableModule {
    public static StringUtilsUtil3 stringUtilsUtil3;
    private final Timer timer;
    private final Queue<Packet<?>> queue;
    public RemotePlayer RemotePlayer;
    private final NumberSetting<Float> numberSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onDisable() {
    }

    @Subscribe
    private void setEventPayload6(EventPayload6 object) {
        long l = longValue ^ 0x599956443C08L;
        StringUtilsUtil3 stringUtilsUtil3 = object2;
        Object object2 = object;
        object = stringUtilsUtil3;
        ((ToggleableModule)object).toggle();
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x705935B7A638L;
        StringUtilsUtil3 stringUtilsUtil3 = object2;
        Object object2 = object;
        object = stringUtilsUtil3;
        ((ToggleableModule)object).toggle();
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            Object object2;
            block4: {
                float f;
                block2: {
                    long l = longValue ^ 0x2BFAA0EF8C36L;
                    int n = AutoEat.getInt_74();
                    StringUtilsUtil3 stringUtilsUtil3 = object3;
                    Object object3 = object;
                    object = stringUtilsUtil3;
                    float f2 = ((Float)((StringUtilsUtil3)object).numberSetting.getValue()).floatValue() - 0.0f;
                    f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                    if (n == 0) break block2;
                    if (f == false) break block3;
                    object2 = object;
                    if (n == 0) break block4;
                    f = (float)((StringUtilsUtil3)object2).timer.passed(((Float)((StringUtilsUtil3)object2).numberSetting.getValue()).floatValue() * 1000.0f);
                }
                if (f == false) break block3;
                object2 = object;
            }
            ((ToggleableModule)object2).toggle();
        }
    }

    @Override
    public void onEnable() {
        block3: {
            block2: {
                long l = longValue ^ 0x551F5A009E75L;
                int n = AutoEat.getInt_74();
                if (n == 0) break block2;
                Minecraft class_3102 = Globals.Minecraft;
                if (class_3102.level != null && !Globals.Minecraft.method_1542()) break block3;
                this.toggle();
            }
            return;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        GameProfileUtil gameProfileUtil = new GameProfileUtil((Player)MonsterRoomFeature.player);
        StringUtilsUtil3 stringUtilsUtil3 = this;
        stringUtilsUtil3.RemotePlayer = gameProfileUtil;
        StringUtilsUtil3 stringUtilsUtil32 = stringUtilsUtil3;
        int n = (int)longValue_1;
        RemotePlayer SonicBoomParticle = stringUtilsUtil32.RemotePlayer;
        ((Entity)SonicBoomParticle).method_5838(n);
        Minecraft SaveAllCommand = Globals.Minecraft;
        StringUtilsUtil3 stringUtilsUtil33 = this;
        RemotePlayer class_7453 = stringUtilsUtil33.RemotePlayer;
        ClientLevel NarrationElementOutput = SaveAllCommand.level;
        NarrationElementOutput.method_53875((Entity)class_7453);
        stringUtilsUtil3.timer.reset();
    }

    public StringUtilsUtil3() {
        long l = longValue ^ 0x20ECF4DCEE3CL;
        StringUtilsUtil3 stringUtilsUtil3 = this;
        long cfr_ignored_0 = 0x764A55BD001379A8L ^ l;
        long cfr_ignored_1 = 0x7BE752C2079249FL ^ l;
        super("Blink", "Holds your packets until you disable it", ModuleCategory.PLAYER);
        StringUtilsUtil3 stringUtilsUtil32 = this;
        long cfr_ignored_2 = 0x24B085BD702D8396L ^ l;
        long cfr_ignored_3 = 0x6DE7B5627068E7C8L ^ l;
        this.numberSetting = new NumberSetting<Float>("TimeLimit", "Seconds after enabling in which blink will be disabled", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(15.0f));
        StringUtilsUtil3 stringUtilsUtil33 = this;
        stringUtilsUtil32.queue = new ArrayDeque();
        StringUtilsUtil3 stringUtilsUtil34 = this;
        stringUtilsUtil3.timer = new Timer();
        StringUtilsUtil3.stringUtilsUtil3 = stringUtilsUtil3;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.numberSetting;
        stringUtilsUtil3.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x5D0FB1E97D66L;
        int n = AutoEat.getInt_73();
        StringUtilsUtil3 stringUtilsUtil3 = this;
        if (n == 0) {
            if (((Float)stringUtilsUtil3.numberSetting.getValue()).floatValue() != 0.0f) {
                long cfr_ignored_0 = 0x15B91CC09FC749D3L ^ l;
                return (long)(((Float)this.numberSetting.getValue()).floatValue() * 1000.0f - (float)this.timer.getTime()) + "ms";
            }
            stringUtilsUtil3 = this;
        }
        long cfr_ignored_1 = 0x5585D836CF4E6596L ^ l;
        return stringUtilsUtil3.timer.getTime() + "ms";
    }

    @Subscribe(priority=-1002, ignoreCancelled=true)
    private void setEventPacketSend(EventPacket$Send object) {
        block5: {
            boolean bl;
            int n;
            block4: {
                long l = longValue ^ 0x23EF20158DFBL;
                n = AutoEat.getInt_74();
                StringUtilsUtil3 stringUtilsUtil3 = object2;
                Object object2 = object;
                object = stringUtilsUtil3;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                bl = ((LivingEntity)class_7462).method_5805();
                if (n == 0) break block4;
                if (!bl) break block5;
                bl = PingSpoof.pingSpoof.list.contains(((EventPacket)object2).getPacket().method_65080());
            }
            if (n != 0 && bl) {
                bl = ((StringUtilsUtil3)object).queue.add(((EventPacket)object2).getPacket());
                ((EventCancellable)object2).setCancelled((3 & 5) != 0);
            }
        }
    }

    @Override
    public void setToggled(boolean bl) {
        StringUtilsUtil3 stringUtilsUtil3;
        boolean bl2;
        block12: {
            StringUtilsUtil3 stringUtilsUtil32;
            block8: {
                StringUtilsUtil3 stringUtilsUtil33;
                block13: {
                    int n;
                    block6: {
                        block11: {
                            block10: {
                                Minecraft class_3102;
                                block9: {
                                    boolean bl3;
                                    block7: {
                                        long l = longValue ^ 0x5AF07CF202D6L;
                                        n = AutoEat.getInt_74();
                                        bl2 = bl;
                                        stringUtilsUtil32 = this;
                                        bl3 = stringUtilsUtil32.isToggled();
                                        if (n == 0) break block7;
                                        if (!bl3) break block8;
                                        bl3 = bl2;
                                    }
                                    if (bl3) break block8;
                                    class_3102 = Globals.Minecraft;
                                    if (n == 0) break block9;
                                    Minecraft MonsterRoomFeature = class_3102;
                                    if (MonsterRoomFeature.level == null) break block10;
                                    class_3102 = Globals.Minecraft;
                                }
                                if (!class_3102.method_1542()) break block11;
                            }
                            StringUtilsUtil3 stringUtilsUtil34 = stringUtilsUtil32;
                            stringUtilsUtil3 = stringUtilsUtil34;
                            stringUtilsUtil34.queue.clear();
                            break block12;
                        }
                        StringUtilsUtil3 stringUtilsUtil35 = stringUtilsUtil32;
                        while (!stringUtilsUtil35.queue.isEmpty()) {
                            PingSpoof.setclass_2596_2(stringUtilsUtil32.queue.poll());
                            stringUtilsUtil33 = stringUtilsUtil32;
                            if (n != 0) {
                                continue;
                            }
                            break block6;
                        }
                        stringUtilsUtil33 = stringUtilsUtil32;
                    }
                    if (n == 0) break block13;
                    StringUtilsUtil3 stringUtilsUtil36 = stringUtilsUtil33;
                    if (stringUtilsUtil36.RemotePlayer == null) break block8;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    StringUtilsUtil3 stringUtilsUtil37 = stringUtilsUtil32;
                    RemotePlayer SonicBoomParticle = stringUtilsUtil37.RemotePlayer;
                    Entity.class_5529 class_55292 = Entity.class_5529.DISCARDED;
                    int n2 = ((Entity)SonicBoomParticle).method_5628();
                    ClientLevel NarrationElementOutput = SaveAllCommand.level;
                    NarrationElementOutput.method_2945(n2, class_55292);
                    stringUtilsUtil33 = stringUtilsUtil32;
                }
                Object var15_14 = null;
                StringUtilsUtil3 stringUtilsUtil38 = stringUtilsUtil33;
                stringUtilsUtil38.RemotePlayer = var15_14;
            }
            stringUtilsUtil3 = stringUtilsUtil32;
        }
        super.setToggled(bl2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    StringUtilsUtil3.longValue = VectorUtil.calcUtil3_2(7804436585804852901L, -8127292817676450198L, MethodHandles.lookup().lookupClass()).calcLong_10(145753428939152L);
                    StringUtilsUtil3.listOfObject = new Object[76];
                    StringUtilsUtil3.listOfString_2 = new String[76];
                    StringUtilsUtil3.doVoid_1073();
                    StringUtilsUtil3.map = new HashMap<K, V>(13);
                    var5 = StringUtilsUtil3.longValue ^ 136939127792046L;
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
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "7h\u00cb\u00f8$\u0002\u0085\u00dd\u0096\u0007\u0087^m\u001e\u00aew@\u0010\u00a5\u00e9\u0099\u0083\u00e8ic\u00f9\f\u00c20 \u00a4z\u00e7I\u00d8@P\u00b0\u00ba\u0095{\"n.,\u00aa\u00ec\u00d76\u0096z\u008eo&p$Z\u00f3\u0017',:\u0093M\u00a8h\u0001\u00c8pVkq\u007f\u001c\u00ce6\u0014\u0002\u0086T\u00d3\u0010$K\u000end\u008f\u00a0\u009f\u00b4FwsQ\u00b0l\u00f4\u0018%\u008a\u0095\u00e9\u00e21\u00ae\u00a8\u00f4\u00c1\n\u008e\u00e5L\u00d5\u00a9r2K\u00e5\u00f0:\u00b0\u00b8";
                    var13_6 = "7h\u00cb\u00f8$\u0002\u0085\u00dd\u0096\u0007\u0087^m\u001e\u00aew@\u0010\u00a5\u00e9\u0099\u0083\u00e8ic\u00f9\f\u00c20 \u00a4z\u00e7I\u00d8@P\u00b0\u00ba\u0095{\"n.,\u00aa\u00ec\u00d76\u0096z\u008eo&p$Z\u00f3\u0017',:\u0093M\u00a8h\u0001\u00c8pVkq\u007f\u001c\u00ce6\u0014\u0002\u0086T\u00d3\u0010$K\u000end\u008f\u00a0\u009f\u00b4FwsQ\u00b0l\u00f4\u0018%\u008a\u0095\u00e9\u00e21\u00ae\u00a8\u00f4\u00c1\n\u008e\u00e5L\u00d5\u00a9r2K\u00e5\u00f0:\u00b0\u00b8".length();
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
                        var14_3[var12_4++] = StringUtilsUtil3.calcString_1105(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "o\u0006\u00c3\u00aa)\n\u0014\u001cr\u00f7r\u009f\u008b\u00c8\u001a\u007f\u0094}\u00b6bA\u00a3S\u00c7\u0092\u0090\u009c\u00b8\u00da[\u00a3BX\u00ef\u00d0h[r\u009b\u00ea\u0095\u0086\u00a7{`\u00b4}\u00a9\u00cb\u00ea\u00a1\u0085\u00d2N\u00a4\u00d5$;>f\u00f39\u00ef\u00c3\u00de(c\u00cbA\u00d8\u009f\u0087W\u00bfH%\u0004\u0013['\u00aa)\u0088\u00be\u00b2\u00fd\u00adx\u00fc\u0013l\u00f9\u00ab\u00c2\u00fe\u00f8\u00e7\u00c9*\u00f7\u00e0d\u00c0\u0099\u008eB\u00ceFo\u00f4 |\t\u0017d\u00a8\u0005\u0011\u0018$\u0010";
                        var13_6 = "o\u0006\u00c3\u00aa)\n\u0014\u001cr\u00f7r\u009f\u008b\u00c8\u001a\u007f\u0094}\u00b6bA\u00a3S\u00c7\u0092\u0090\u009c\u00b8\u00da[\u00a3BX\u00ef\u00d0h[r\u009b\u00ea\u0095\u0086\u00a7{`\u00b4}\u00a9\u00cb\u00ea\u00a1\u0085\u00d2N\u00a4\u00d5$;>f\u00f39\u00ef\u00c3\u00de(c\u00cbA\u00d8\u009f\u0087W\u00bfH%\u0004\u0013['\u00aa)\u0088\u00be\u00b2\u00fd\u00adx\u00fc\u0013l\u00f9\u00ab\u00c2\u00fe\u00f8\u00e7\u00c9*\u00f7\u00e0d\u00c0\u0099\u008eB\u00ceFo\u00f4 |\t\u0017d\u00a8\u0005\u0011\u0018$\u0010".length();
                        var10_7 = 32;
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
                        var14_3[var12_4++] = StringUtilsUtil3.calcString_1105(var15_9).intern();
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
            StringUtilsUtil3.listOfString = var14_3;
            StringUtilsUtil3.listOfString_1 = new String[6];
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
        var2_12 = -5815731912167534587L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        StringUtilsUtil3.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        StringUtilsUtil3.listOfString[2] = "RX\u00dd,s%\u008bB";
        StringUtilsUtil3.listOfString[3] = "\u008e\u00e2\u00cc\u00d3\u00d5\u00fe\u00c8\u00c5";
        StringUtilsUtil3.listOfString_2[5] = "java/lang/Boolean";
        StringUtilsUtil3.listOfString_2[13] = "java/lang/Void";
        StringUtilsUtil3.listOfString_2[16] = "java/lang/Integer";
        StringUtilsUtil3.listOfString_2[18] = "java/lang/Float";
        StringUtilsUtil3.listOfString_2[28] = "java/lang/Double";
        StringUtilsUtil3.listOfString_2[30] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_510(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1105(byte[] byArray) {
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

    private static String calcString_1106(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2140;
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
            StringUtilsUtil3.listOfString_1[n2] = StringUtilsUtil3.calcString_1105(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1348(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringUtilsUtil3.calcString_1106(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1540(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1340(long l, long l2) {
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
            case 1 -> 59;
            case 2 -> 14;
            case 3 -> 55;
            case 4 -> 30;
            case 5 -> 10;
            case 6 -> 39;
            case 7 -> 53;
            case 8 -> 41;
            case 9 -> 2;
            case 10 -> 28;
            case 11 -> 37;
            case 12 -> 1;
            case 13 -> 33;
            case 14 -> 21;
            case 15 -> 25;
            case 16 -> 11;
            case 17 -> 18;
            case 18 -> 0;
            case 19 -> 5;
            case 20 -> 29;
            case 21 -> 24;
            case 22 -> 56;
            case 23 -> 58;
            case 24 -> 8;
            case 25 -> 50;
            case 26 -> 36;
            case 27 -> 22;
            case 28 -> 49;
            case 29 -> 15;
            case 30 -> 27;
            case 31 -> 42;
            case 32 -> 26;
            case 33 -> 35;
            case 34 -> 4;
            case 35 -> 47;
            case 36 -> 20;
            case 37 -> 17;
            case 38 -> 7;
            case 39 -> 60;
            case 40 -> 46;
            case 41 -> 3;
            case 42 -> 31;
            case 43 -> 51;
            case 44 -> 16;
            case 45 -> 34;
            case 46 -> 57;
            case 47 -> 52;
            case 48 -> 48;
            case 49 -> 32;
            case 50 -> 12;
            case 51 -> 63;
            case 52 -> 6;
            case 53 -> 45;
            case 54 -> 61;
            case 55 -> 62;
            case 56 -> 44;
            case 57 -> 54;
            case 58 -> 38;
            case 59 -> 13;
            case 60 -> 40;
            case 61 -> 9;
            case 62 -> 43;
            default -> 19;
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
        StringUtilsUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1073() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "S&,`|)O<.<f=_?e-b5Y:?`g1L8e\u052d";
        objectArray[1] = "NDw]\u0018'ND`\u0001\u0014(T\u000f`\u001f\u0014=S~2FD";
        objectArray[2] = "mFa v\u0010q\\c|l\u0004a_(mh\fgZr m\brX(\u03e6";
        objectArray[3] = "\u001eY\u000e\u0000\f\u0014\u001eY\u0019\\\u0000\u001b\u0004\u0012\u0019B\u0000\u000e\u0003cI\u001fQ";
        objectArray[4] = "@@|\u0001lx@@k]`wZ\u000bkC`b]z?\u001b7";
        objectArray[5] = Boolean.TYPE;
        StringUtilsUtil3.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "N&P\u0002%\fR<R^?\u0018B?\u0019O;\u0010D:C\u00026\tHzRZ2\u0017U'\u0019B2\rV;EGy<W1YX\u0007\u0018B?RX";
        objectArray[7] = "\f\nHWsj\f\n_\u000b\u007fe\u0016A_\u0015\u007fp\u00110\u000eL'5";
        objectArray[8] = "C\u001c]R!\u000f]\u0014G\u001dC\u0013Z\t";
        objectArray[9] = "N\u0000b=`+E\u000fsr\u0001%N\u0004w(";
        objectArray[10] = "\u001b_E>F~\u001b_RbJq\u0001\u0014R|Jd\u0006e\b!\u001f\"";
        objectArray[11] = "\u0016x\u0011~9<\bp\u000b1F<\u0019l\u0002";
        objectArray[12] = "^/e}\u0013\u0000B5g!\t\u0014R6,0\u000e\u0007Tsg%\u0004\u001bEsv*\u0011\u0010\u001f\u0018t6\u000f\u0001r<l0\u0004\u0019]<`?\u0004";
        objectArray[13] = Void.TYPE;
        StringUtilsUtil3.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "eI\u007f\tI!yS}US5iP6DW=oUl\tZ$c\u0015_KT6kWk";
        objectArray[15] = "zYT_\u0000@fCV\u0003\u001aTv@\u001d\u0012\u001e\\pEG_\u001bXeG\u001d\u0269";
        objectArray[16] = Integer.TYPE;
        StringUtilsUtil3.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "b,[\u0016#\u0002i#JYK\u0002g,Y";
        objectArray[18] = Float.TYPE;
        StringUtilsUtil3.listOfString_2[18] = "java/lang/Float";
        objectArray[19] = "_1\u0003V%\u001eC+\u0001\n?\nS(J\u001b8\u0019Um\u0007\u0017:\u0006Q-\u0000V\u0014\u0004].\u0005\u00163>D*\b\u000b";
        objectArray[20] = "S\u001c[6\n^X\u0013JywFK\u0014C0";
        objectArray[21] = "b?N#Ad~%L\u007f[pn&\u0007n\\chc\\yZ}~czyAxc*|yZ}~";
        objectArray[22] = "!%P\u0004R\u0006=?RXH\u0012-<\u0019IL\u001a+9C\u0004A\u0003'yQOA\u0007;%R\u0004M\u001c*\"[O\u000e>!3BFE";
        objectArray[23] = "\u0012E2a5\u0000;|.{7\\!h>x|M&{8=!K=}4}5\u0000\u001al)g;@.2";
        objectArray[24] = "q+/&zWm1-z`C}2fkgP{w;m|Vw7/&FWs;-z[Gj-!fo";
        objectArray[25] = "\b@_fW4\u0014Z]:M \u0004Y\u0016+I(\u0002\\LfD1\u000e\u001c^-D5\u0012@]fH.\u0003GT-\u000b\f\bVM$@\u0002\u0006F]/J3\u001e";
        objectArray[26] = "U4`>c\u000fI.bby\u001bY-)s~\b_htue\u000eS(`>B\u001fN2n~v";
        objectArray[27] = "hRma\u000e\ftHo=\u0014\u0018dK$,\u0013\u000bb\u000e\u007f;\u0015\u0015t\u000e^&\u0011\u001cu";
        objectArray[28] = Double.TYPE;
        StringUtilsUtil3.listOfString_2[28] = "java/lang/Double";
        objectArray[29] = "\u0013U;F:!\u000fO9\u001a 5\u001fLr\u000b$=\u0019I(F)$\u0015\t:\r) \tU9F%;\u0018R0\rf\u0000\u0013@;\u0004-5\u001eK9%'0\tK9";
        objectArray[30] = Long.TYPE;
        StringUtilsUtil3.listOfString_2[30] = "java/lang/Long";
        objectArray[31] = "3|\u00135\u000fy3|\u0004i\u0003v)7\u0004w\u0003c.FP/W";
        objectArray[32] = "@{\u0004+ej@{\u0013wieZ0\u0013iip]AF60";
        objectArray[33] = "6_y\u0014%p6_nH)\u007f,\u0014nV)j+e<\bq.";
        objectArray[34] = "$\u000e|\tG\u0014$\u000ekUK\u001b>EkKK\u000e949\u0015\u0013Jn\bdFY\u000e\u0015^=\u0015\u0013";
        objectArray[35] = "0'\u0016\u0011h\u0010+x\u001b\u0010\u0014\u00139;\u0018Ox!iwC\u0018\u0014\u001c.x\nEq\u0016+&\b(%\u0015;6\u001aCp\u0016k|x";
        objectArray[36] = "p$)&K_+jt6r\u03cbIc0>\rVy8~c\u001d";
        objectArray[37] = "}\"x\r\"\u000e<\"k\u000e\\\u000e&(n\u001d\u000bYx\u007f6qg\n}~n\u000e,\u000b*<";
        objectArray[38] = "e\u001cM~I]=\u0015\u0006s+\ni\u0004cuO\u0018ix\u0003e@\u0015`\u001cAsNX\u0004";
        objectArray[39] = "\"-\u007fmeri,(/\u0001ht;%1mZ$w}k\u00011 (;/o=#69V";
        objectArray[40] = "(V\u00072jG3\t\n3\u0016D!J\tlzvq\bS;\u0016K6\t\u001bfsA3W\u0019\u000b";
        objectArray[41] = "c\u001a_]2+/\u0010\u001d\u001b^;2\u0000z\r572\u0000\"Y<9.\u0016\\\u00183=2|";
        objectArray[42] = "1 >a~s.zp}\u001bd:bujw\u001c0 >g+{b%?{\u001b jvp~u,ihr\u0007";
        objectArray[43] = "\u0003n_J3n\u000ez\\\u0010T\u0114jkIK&=\u000faL\u0015$P";
        objectArray[44] = "m\u000f\bs\u0012\u000b,\u0000\fox\u0010=\u0011\u0005e\u0014\"nP]2@uo\u0001\f:\u001eL-\u001cY<x";
        objectArray[45] = "\u007f'WQ\u0017\ny!\u0003j\u0519r'~\u0000S\u0011\u0014<!\rR";
        objectArray[46] = "|S/Yp#=S<Z\u000e#'Y9IYtx\u0004b%k0)\u0004>B|&yK";
        objectArray[47] = "\u007fv[TFqh`\u000b\u001b%swwT\u0003IA'0\u0004[\u0018\u0016|3E\tFus3H\r%'ydE\u0006Nrz4\u000fd";
        objectArray[48] = "ZgNM{`\u0007e\u0003@Bu\u0001oW\u0007B/\u0006mO\u001f)z\u0005=\u0005}";
        objectArray[49] = "\u0003\u0019C\u001c5!\u0014\u000f\u0013SV#\u000b\u0018LK:\u0011\\U\u0010\u0011V,\u001c[^A3&\u0019\u0005\\,1{\u0017ZAHiv]\r,\u001d5)\u0017\u0006GH6y]d";
        objectArray[50] = "\u000eB\u001f+Fe\u000eJ[!v}\rG\u0006?\nj\u001as\n8\nf\u0006G\u001cD\u00199\u0010V\n~\u0007y\u001eFgu\u0015h\u0011J\f \u00168[(";
        objectArray[51] = "FR\u00144\u0015\u0006Y\bZ(p\u0006I\u0017x3\u0015\u0004$\u000f\u001b,\u0012\rI\u0019M2\u0017i";
        objectArray[52] = "Z\u000fD~MOZ\u0010\u0011x(^\u0007\u0001j|NN\u0007\u0019ExD%VDNkQKZGPi(\u0014\t\u0012PwCA\nB\u001a\u0015";
        objectArray[53] = "u~(o`\u00104~;l\u001e\u001b\"e:tr)v$f)\u001eBvv$jpNuh&\u0013";
        objectArray[54] = "/:\u001b\u0003@\u0013\".\u0018Y'\u03e7F?\r\u0002U@#5\b\\W-";
        objectArray[55] = "VIY\u001d\u001ftPO\r&\u04d9\fVIY\u001d\u001ftPO\r";
        objectArray[56] = "m\u001c38D\u0007rF}$!\u0012b^n\"!YlJr<J\fo\u001a8^";
        objectArray[57] = "\u0016WC}^9F\u0007Qo=\u00052~lKg]\u0016WC}^9F\u0007Qo";
        objectArray[58] = "\n\u000bYf\u0015a\u0007\u001bW'r.\b\u0002M{5>a\r@,\u0014j\u0010]W/\u0000P\n\u000bYf\u0015a\u0007\u001bW'r";
        objectArray[59] = "\u0018\u0014m\u0005~\u001e\u001e\u00129>mf\\B&\u0002y\u0016FW(>|\tV\u0011)Nf\u001cX-";
        objectArray[60] = "\u0001[U}F*\\Y\u0018p\u007f5Es@5\u0003%>\u0002\u001c\"\u0001-P\u000e\u001f<\u0003T";
        objectArray[61] = "%k\u0017zT})z\u001e8,-\u007fs\u000e+M c\u0015L;G6|q\u000e-I{\u0018)K-R?v%H3PF";
        objectArray[62] = "\u0007\u0004#fpo\u000e\u0002}c\u0000)k\r0bdfS])bd\u0005\u0007\u0011={c=W\b={\u0000";
        objectArray[63] = "&6qKL\u0010}x,[u\u04da\u001futY\u0004Ja4{]\u0018 .+yE\u0017K{()\u000fu";
        objectArray[64] = "CZ\\\u0010\b-\u001eX\u0011\u001d1+\u001b[H \u000f*\u0017OHDM<\u0019\u0002,";
        objectArray[65] = "x%\u00180Y\fv~Lm?D\u0015/S)[\u000b-\u007fJ)[hy3^0\\P)*^0?";
        objectArray[66] = "\u001ffpH\u0017e\u0000:u\bu\u007f\u001b8`Q\u0018\u0003M4`D\u0017h\u001870\u000eu";
        objectArray[67] = "EC>8\u0001\u0014\u001dNtol\u001eC\u0013+j;J\u001cO~7l\u0017\u001f\u000fqk\bO\u0012E&";
        objectArray[68] = "W \u000f\u0016\r6H|\nVo1OM\u0017\u0004\u00004Y}pWV?Jh\u001e[U!H\u0011";
        objectArray[69] = "\b$]zgIU&\u0010w^^[--t'\\G%I61R\nA\u0011s1IN/\u001dp/K7";
        objectArray[70] = "sDO~PZ(\n\u0012ni\u0463J\u0007VdQ\u0012q\u000bGm\u0013";
        objectArray[71] = "I\u001aLo9QO\u001c\u0018T\u0197)JF\u0005dzW\u0017DHi";
        objectArray[72] = "N\u007f-|s\u0015Co#=\u0014JAu-pJMAo)\f\u007fT\u001ft~}/C\u001c`D";
        objectArray[73] = "(Y{/AT$Jn3;]r#+2IDgMj2ZG";
        objectArray[74] = "a/\u001dr[~g)II\u04b6\u00062iY [|l/C1";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "Z\u0006\u0013.iL\\\u0000G\u0015\u00f74\u0004\u0006\u001asv[\u001b\\To";
    }

    private static Class calcClass_960(long l, long l2) {
        Class<?> clazz = null;
        int n = StringUtilsUtil3.calcInt_1340(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringUtilsUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2880(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2881(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2882(long l, long l2) {
        int n = StringUtilsUtil3.calcInt_1340(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringUtilsUtil3.calcClass_960(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringUtilsUtil3.calcClass_960(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringUtilsUtil3.calcField_2880(clazz3, string2, clazz2)) != null) {
                    StringUtilsUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringUtilsUtil3.calcField_2881(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringUtilsUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringUtilsUtil3.calcClass_960(683722107826781L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2880(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2881(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2882(long l, long l2) {
        int n = StringUtilsUtil3.calcInt_1340(l, l2);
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
                clazz3 = StringUtilsUtil3.calcClass_960(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringUtilsUtil3.calcClass_960(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringUtilsUtil3.calcMethod_2880(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringUtilsUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringUtilsUtil3.calcClass_960(683722107826781L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringUtilsUtil3.calcMethod_2881(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringUtilsUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringUtilsUtil3.calcClass_960(683722107826781L, 0L);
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

    private static MethodHandle calcMethodHandle_960(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == 'z' || c == 'H' || c == '\u00e3') {
                field = StringUtilsUtil3.calcField_2882(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringUtilsUtil3.calcMethod_2882(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1349(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringUtilsUtil3.calcMethodHandle_960(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1541(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringUtilsUtil3.class, "calcObject_1348", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringUtilsUtil3.class, "calcObject_1349", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

