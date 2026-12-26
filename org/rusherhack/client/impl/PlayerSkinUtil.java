/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.PlayerSkin;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.StringBufferUtil13;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WindowContentHandlerBaseUtil2;
import org.rusherhack.client.impl.events.game.EventPlayerInfoPlayerSkin;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class PlayerSkinUtil {
    private WindowContentHandlerBaseUtil2 windowContentHandlerBaseUtil2;
    private final HashMap<Integer, CipherUtil6> hashMap;
    private final HashMap<net.minecraft.client.multiplayer.PlayerInfo, PlayerSkin> hashMap_1;
    private final HashMap<UUID, Integer> hashMap_2;
    private final Timer timer;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPlayerInfoPlayerSkin(EventPlayerInfoPlayerSkin var1_1) {
        var2_2 = PlayerSkinUtil.longValue ^ 156009616284L;
        var4_3 = PlayerSkinUtil.getIntArray_17();
        var6_4 = this;
        if (!var6_4.windowContentHandlerBaseUtil2.isToggled()) {
            return;
        }
        v0 = var1_1;
        var5_5 = v0.getclass_640();
        this = v0.getclass_8685();
        v1 = var6_4;
        if (var4_3 != null) {
            if (v1.hashMap_1.containsKey(var5_5)) {
                v1 = var6_4;
                if (var4_3 != null) {
                    var7_6 = v1.hashMap_1.get(var5_5);
                    if (var7_6.body().equals((Object)this.body())) {
                        var1_1.setclass_8685((PlayerSkin)var7_6);
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = var6_4;
            }
        }
        v2 = var7_6 = v1.calcclass_2960(var5_5.method_2966().id());
        if (var4_3 != null && v2 != null) {
            this = new PlayerSkin(this.body(), (ClientAsset.class_12081)new StringBufferUtil13(var6_4, var7_6), this.elytra(), this.model(), this.secure());
            v2 = var6_4.hashMap_1.put(var5_5, (PlayerSkin)this);
            var1_1.setclass_8685((PlayerSkin)this);
        }
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x34212232D177L;
        PlayerSkinUtil playerSkinUtil = object2;
        Object object2 = object;
        object = playerSkinUtil;
        ((PlayerSkinUtil)object).windowContentHandlerBaseUtil2 = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().calcIFeature(WindowContentHandlerBaseUtil2.class);
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ void lambda$getCapeTexture$1(int var0, CipherUtil6 var1_2) {
        block9: {
            block8: {
                var2_3 = PlayerSkinUtil.longValue ^ 28790801209617L;
                var4_4 = PlayerSkinUtil.getIntArray_17();
                var6_5 = var0;
                1333035581453061927L ^ var2_3;
                var7_6 = URI.create("https://newauth.rusherhack.net/api/capes/" + var6_5);
                var9_8 = HttpResponse.BodyHandlers.ofInputStream();
                var8_9 = var7_6;
                var0_1 = WebUtils.sendCheckedGetRequest(var8_9, var9_8).body();
                try {
                    var5_10 = NativeImage.method_4309((InputStream)var0_1);
                    RusherHackAPI.schedule((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$getCapeTexture$0(org.rusherhack.client.CipherUtil6 com.mojang.blaze3d.platform.NativeImage ), ()V)((CipherUtil6)var1_2, (NativeImage)var5_10));
                    v0 = var0_1;
                    if (var4_4 == null) break block8;
                }
                catch (Throwable var5_11) {
                    block10: {
                        v1 = var0_1;
                        if (var4_4 == null) ** GOTO lbl29
                        if (v1 == null) break block10;
                        v1 = var0_1;
lbl29:
                        // 2 sources

                        v1.close();
                        v2 = var5_11;
                        ** GOTO lbl35
                    }
                    try {
                        v2 = var5_11;
lbl35:
                        // 2 sources

                        throw v2;
                    }
                    catch (Throwable var7_7) {
                        5395698424886309279L ^ var2_3;
                        v3 = new Object[2];
                        v3[5 >> 3] = var7_7.getMessage();
                        v3[4 ^ 5] = var7_7;
                        JsonConfigurationUtil.CONST_4230.warn("Failed to download cape textures: {0}", v3);
                    }
                }
                if (v0 == null) break block9;
                v0 = var0_1;
            }
            v0.close();
            return;
        }
    }

    public void doVoid_357() {
        long l = longValue ^ 0x33411F2D36FDL;
        CipherUtil2.CONST_4143.submit(() -> {});
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        block3: {
            Timer timer;
            block4: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0x29312B9C1D36L;
                    int[] nArray = PlayerSkinUtil.getIntArray_17();
                    PlayerSkinUtil playerSkinUtil = object2;
                    Object object2 = object;
                    object = playerSkinUtil;
                    bl = ((PlayerSkinUtil)object).windowContentHandlerBaseUtil2.isToggled();
                    if (nArray == null) break block2;
                    if (!bl) break block3;
                    timer = ((PlayerSkinUtil)object).timer;
                    if (nArray == null) break block4;
                    bl = timer.passed(TimeUnit.MINUTES.toMillis(longValue_1));
                }
                if (!bl) break block3;
                Object object3 = object;
                ((PlayerSkinUtil)object3).doVoid_357();
                timer = ((PlayerSkinUtil)object3).timer;
            }
            timer.reset();
        }
    }

    public PlayerSkinUtil() {
        long l = longValue ^ 0x2EABE72D826AL;
        int[] nArray = PlayerSkinUtil.getIntArray_17();
        PlayerSkinUtil playerSkinUtil = this;
        this.hashMap_2 = new HashMap();
        PlayerSkinUtil playerSkinUtil2 = this;
        playerSkinUtil.hashMap_1 = new HashMap();
        PlayerSkinUtil playerSkinUtil3 = this;
        this.hashMap = new HashMap();
        PlayerSkinUtil playerSkinUtil4 = this;
        this.timer = new Timer();
        this.windowContentHandlerBaseUtil2 = null;
        JsonConfigurationUtil.CONST_4221.subscribe(this);
        this.doVoid_357();
        int[] nArray2 = nArray;
        if (nArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    private static /* synthetic */ void lambda$reloadCapeUsers$2(HashMap object, String object2) {
        long l = longValue ^ 0x23590E3FED1CL;
        HashMap hashMap = object;
        object = object2;
        object2 = hashMap;
        try {
            Object object3 = object;
            object = UUID.fromString(((String)object3).split(" ")[3 ^ 3]);
            int n = Integer.parseInt(((String)object3).split(" ")[3 >> 1]);
            ((HashMap)object2).put(object, n);
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_0 = 0x4AF7E73F94228AE4L ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = throwable.getMessage();
            objectArray[3 >> 1] = throwable;
            JsonConfigurationUtil.CONST_4230.warn("Failed to parse cape user: {0}", objectArray);
            return;
        }
    }

    public Identifier calcclass_2960(UUID object) {
        Identifier class_29602;
        block6: {
            CipherUtil6 cipherUtil6;
            Object object2;
            long l = longValue ^ 0x1249E81A5242L;
            int[] nArray = PlayerSkinUtil.getIntArray_17();
            PlayerSkinUtil playerSkinUtil = object2;
            object2 = object;
            object = playerSkinUtil;
            int n = ((PlayerSkinUtil)object).hashMap_2.containsKey(object2);
            if (nArray != null) {
                if (n == 0) {
                    return null;
                }
                n = ((PlayerSkinUtil)object).hashMap_2.get(object2);
            }
            int n2 = n;
            HashMap<Integer, CipherUtil6> hashMap = ((PlayerSkinUtil)object).hashMap;
            Integer n3 = n2;
            if (nArray != null) {
                if (!hashMap.containsKey(n3)) {
                    cipherUtil6 = new CipherUtil6();
                    ((PlayerSkinUtil)object).hashMap.put(n2, cipherUtil6);
                    CipherUtil2.CONST_4143.execute(() -> PlayerSkinUtil.lambda$getCapeTexture$1(n2, cipherUtil6));
                }
                hashMap = ((PlayerSkinUtil)object).hashMap;
                n3 = n2;
            }
            CipherUtil6 cipherUtil62 = cipherUtil6 = hashMap.get(n3);
            if (nArray != null) {
                if (cipherUtil62 == null) {
                    return null;
                }
                cipherUtil62 = cipherUtil6;
            }
            class_29602 = cipherUtil62.getclass_2960();
            if (!Setting.isEnabled_2549()) break block6;
            PlayerSkinUtil.setIntArray_17(new int[4]);
        }
        return class_29602;
    }

    public static String calcString_221(String string) {
        long l = longValue ^ 0x3AB3EE01A00AL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (2 ^ 3);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = 2 << 3 ^ 3 >> 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    private static /* synthetic */ void lambda$getCapeTexture$0(CipherUtil6 cipherUtil6, NativeImage object) {
        long l = longValue ^ 0x652171A351F5L;
        CipherUtil6 cipherUtil62 = cipherUtil6;
        cipherUtil6 = object;
        object = cipherUtil62;
        ((CipherUtil6)object).setClass_1011((NativeImage)cipherUtil6);
    }

    public static void setIntArray_17(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_17() {
        return listOfInt;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    PlayerSkinUtil.longValue = VectorUtil.calcUtil3_2(-1595720131028037256L, 2481844493076532187L, MethodHandles.lookup().lookupClass()).calcLong_10(250819516047845L);
                    var14 = PlayerSkinUtil.longValue ^ 30260317808451L;
                    PlayerSkinUtil.listOfObject = new Object[119];
                    PlayerSkinUtil.listOfString_2 = new String[119];
                    PlayerSkinUtil.doVoid_358();
                    PlayerSkinUtil.map = new HashMap<K, V>(13);
                    PlayerSkinUtil.setIntArray_17(new int[1]);
                    var5_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[5];
                    var10_4 = 0;
                    var9_5 = "\u0087\u0012\u009b\u00f6\u0019Y\u00ac#BB+\u00bb\u0095\u0018/\u00ea\u0080\u0098z\u0085\u00a2\u009d\u00fd\u00e3P\u00c3\u009e~c@]\u009c\u00dd\u0083\u00d6Bp\u0080\u00dbN\u00e7V&E\u0014!\u00d9\u00a8m\u00e50*\u00b1G\u0083W@\u00bb\u0082\u00fa1\u009f\u00d1)\u00bck\u00b9\u00a51?\u0094`B\u0083ZOL\u00ba\u0015\u00c3\u00ff\u009c\u00a6\u00b6A\"\u00f9\u0083\u00e0\u0005\u00ea\b\u0086\u0097\u00f4t\u001e\u00b0\u0019}\u00a3\u00e8\u00a2I\u0019S\u00b1\u00a7\u0018O\u0093m\u0088\u0013Nf\u00bcv\u00d4\u0097\u00f58F\u00eaE\u008a\f\u00de0\u00c2\u00a9I\u0000\u0093\u00d3d*\u0018\u0011}\u00e8BU:\u00a7<>sN\r\u001f\u0010\f\u0016VX\u0000\u00d0\u0086\u00cb5\u00e1A\u00e9\u00c7L\u00a0G\u00d9w\u009fS\u0097>\u0019\u00c1\u00f2l";
                    var11_6 = "\u0087\u0012\u009b\u00f6\u0019Y\u00ac#BB+\u00bb\u0095\u0018/\u00ea\u0080\u0098z\u0085\u00a2\u009d\u00fd\u00e3P\u00c3\u009e~c@]\u009c\u00dd\u0083\u00d6Bp\u0080\u00dbN\u00e7V&E\u0014!\u00d9\u00a8m\u00e50*\u00b1G\u0083W@\u00bb\u0082\u00fa1\u009f\u00d1)\u00bck\u00b9\u00a51?\u0094`B\u0083ZOL\u00ba\u0015\u00c3\u00ff\u009c\u00a6\u00b6A\"\u00f9\u0083\u00e0\u0005\u00ea\b\u0086\u0097\u00f4t\u001e\u00b0\u0019}\u00a3\u00e8\u00a2I\u0019S\u00b1\u00a7\u0018O\u0093m\u0088\u0013Nf\u00bcv\u00d4\u0097\u00f58F\u00eaE\u008a\f\u00de0\u00c2\u00a9I\u0000\u0093\u00d3d*\u0018\u0011}\u00e8BU:\u00a7<>sN\r\u001f\u0010\f\u0016VX\u0000\u00d0\u0086\u00cb5\u00e1A\u00e9\u00c7L\u00a0G\u00d9w\u009fS\u0097>\u0019\u00c1\u00f2l".length();
                    var8_7 = 56;
                    var7_8 = -1;
lbl24:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl29:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = PlayerSkinUtil.calcString_222(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "r\u00ec\u00b6O;\u00c9\u0006\u00e2\u0015\u00de\u00a1\"\u00caj@\u00e7tAU\u009f/\u00e3\u001a\u00d2\u00d3\u00e3\u00e9\u00da@x\u0019D]^\u00e0\u009cAs\u0092\u00d0?\u00c9x\u00c3\u00b8lF\u0099\u00fa\u0093\u00ecR\u0000\u008c\u00ffT8\u0098Q\u00f3\u00aa\u0004\u009e\u00aeU\u00e4\u00c0\u00f7\u00d8\u001a\t\u00f9\u00b0\u0014\u00c8\u000e\u00d5\u009bh\u00cfH\u00d3m\u0091\u00b3\u00aeHw\u00fd\u00e7\u0006\u009bP\u00a7\u009d\u00f8\u00be2\u00a8\u0091\u00c9\u0083\u00c1\u00f8q\u00c3\u00c7\u00c2\u00bd\u00c8g\u00e9\u00e6\u00d0\u001f\u00cdy \u00a7\u0089\u008b\u00eas\u0087i\u00fc\u00ab\u00f6\u00f5VEL\u009d\u001d\u00a0\u00b8b\u008fN\u00e9*\u0085\u00f1\u00bd,\u0089\u00bd\u0081O\u00e0'\u008d\u0007";
                        var11_6 = "r\u00ec\u00b6O;\u00c9\u0006\u00e2\u0015\u00de\u00a1\"\u00caj@\u00e7tAU\u009f/\u00e3\u001a\u00d2\u00d3\u00e3\u00e9\u00da@x\u0019D]^\u00e0\u009cAs\u0092\u00d0?\u00c9x\u00c3\u00b8lF\u0099\u00fa\u0093\u00ecR\u0000\u008c\u00ffT8\u0098Q\u00f3\u00aa\u0004\u009e\u00aeU\u00e4\u00c0\u00f7\u00d8\u001a\t\u00f9\u00b0\u0014\u00c8\u000e\u00d5\u009bh\u00cfH\u00d3m\u0091\u00b3\u00aeHw\u00fd\u00e7\u0006\u009bP\u00a7\u009d\u00f8\u00be2\u00a8\u0091\u00c9\u0083\u00c1\u00f8q\u00c3\u00c7\u00c2\u00bd\u00c8g\u00e9\u00e6\u00d0\u001f\u00cdy \u00a7\u0089\u008b\u00eas\u0087i\u00fc\u00ab\u00f6\u00f5VEL\u009d\u001d\u00a0\u00b8b\u008fN\u00e9*\u0085\u00f1\u00bd,\u0089\u00bd\u0081O\u00e0'\u008d\u0007".length();
                        var8_7 = 80;
                        var7_8 = -1;
lbl38:
                        // 2 sources

                        while (true) {
                            v6 = ++var7_8;
                            v4 = var9_5.substring(v6, v6 + var8_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl43:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = PlayerSkinUtil.calcString_222(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5_1.doFinal(v4.getBytes("ISO-8859-1"));
                switch (v5) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl55:
                    // 1 sources

                    ** continue;
                }
            }
            PlayerSkinUtil.listOfString = var12_3;
            PlayerSkinUtil.listOfString_1 = new String[5];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl69:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 4432953488485368450L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        PlayerSkinUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        PlayerSkinUtil.listOfString_2[3] = "java/lang/Integer";
        PlayerSkinUtil.listOfString_2[11] = "java/lang/Void";
        PlayerSkinUtil.listOfString_2[25] = "java/lang/Boolean";
        PlayerSkinUtil.listOfString_2[46] = "java/lang/Double";
        PlayerSkinUtil.listOfString_2[48] = "java/lang/Long";
        PlayerSkinUtil.listOfString_2[54] = "java/lang/Character";
    }

    private static Throwable calcThrowable_14(Throwable throwable) {
        return throwable;
    }

    private static String calcString_222(byte[] byArray) {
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

    private static String calcString_223(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1B00;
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
            PlayerSkinUtil.listOfString_1[n2] = PlayerSkinUtil.calcString_222(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_393(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerSkinUtil.calcString_223(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_418(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_370(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 34;
            case 2 -> 32;
            case 3 -> 12;
            case 4 -> 3;
            case 5 -> 20;
            case 6 -> 17;
            case 7 -> 47;
            case 8 -> 51;
            case 9 -> 15;
            case 10 -> 63;
            case 11 -> 18;
            case 12 -> 16;
            case 13 -> 62;
            case 14 -> 25;
            case 15 -> 19;
            case 16 -> 29;
            case 17 -> 58;
            case 18 -> 26;
            case 19 -> 38;
            case 20 -> 6;
            case 21 -> 35;
            case 22 -> 28;
            case 23 -> 43;
            case 24 -> 56;
            case 25 -> 22;
            case 26 -> 11;
            case 27 -> 46;
            case 28 -> 27;
            case 29 -> 10;
            case 30 -> 40;
            case 31 -> 49;
            case 32 -> 44;
            case 33 -> 45;
            case 34 -> 9;
            case 35 -> 0;
            case 36 -> 7;
            case 37 -> 41;
            case 38 -> 2;
            case 39 -> 23;
            case 40 -> 53;
            case 41 -> 52;
            case 42 -> 14;
            case 43 -> 5;
            case 44 -> 42;
            case 45 -> 13;
            case 46 -> 48;
            case 47 -> 33;
            case 48 -> 50;
            case 49 -> 59;
            case 50 -> 61;
            case 51 -> 8;
            case 52 -> 30;
            case 53 -> 57;
            case 54 -> 60;
            case 55 -> 31;
            case 56 -> 36;
            case 57 -> 21;
            case 58 -> 1;
            case 59 -> 37;
            case 60 -> 54;
            case 61 -> 55;
            case 62 -> 39;
            default -> 4;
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
        PlayerSkinUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_358() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\f\u001cOl\u0007h\u0007\u0013^#zp\u0014\u0014Wj";
        objectArray[1] = "L0B\u0005O-9\u0010I\n^bD\bZ\rW+,";
        objectArray[2] = "\\\"r{\u001cHW-c4{JB&c\u007f@";
        objectArray[3] = Integer.TYPE;
        PlayerSkinUtil.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\u0001\u0002WF_\u0006\u001d\u0018U\u001aE\u0012\r\u001b\u001e\u000bA\u001a\u000b\u001eDFL\u0003\u0007^E\u001cD\u001f\u001d^y\u0006]\u0006\u001a2E\u0001A\u0017\u000b\u0002";
        objectArray[5] = "^\u0012Z\fPh@\u001a@C+H}7";
        objectArray[6] = "nc5u:nry7) zbz|8$rd\u007f&u!vq}|\u03f2";
        objectArray[7] = ";R}-\u0002~'H\u007fq\u0018j7K4`\u001cb1Nn-\u042f";
        objectArray[8] = "\u0011<5T\u000eP\r&7\b\u0014D\u001d%|\u0019\u0013W\u001b`>\u0015\u001bB\u0017 5T0J\u0019)7\b";
        objectArray[9] = "nmOs0!rwM/*5bt\u0006>-&d1D2%3hqOs\u000b\u0018nx";
        objectArray[10] = "_y\u0014A\u0002\"*Y\u001fN\u0013mKW\u0014E\u00177?";
        objectArray[11] = Void.TYPE;
        PlayerSkinUtil.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "pqy?)\u0006{~hpS\u0002h\u007fx?e\u0006\u007f";
        objectArray[13] = "P-^8W]N%Dw1II$e8\t";
        objectArray[14] = "4\u0007\u0000*|K?\b\u0011e\u001dE4\u0003\u0015?";
        objectArray[15] = "CHPw_\u000f]@J8\u0012\u0015GJSd\u0003\u001fG]\bS\t\u001fJ\\Ry\u0003)L[P\u007f\u0012\u001f";
        objectArray[16] = "6\u0011\u0018J2\u001c=\u001e\t\u0005N\u00052\u001e\u000fIp\u0015";
        objectArray[17] = "\u0005{\u0000\u000e\u0000,\u001bs\u001aAM6\u0001y\u0003\u001d\\<\u0001nX)[-\u001ah\u0013";
        objectArray[18] = "(|`Rc\f4fb\u000ey\u0018$e)\u001f}\u0010\"`sR\u0145";
        objectArray[19] = ".\u0015d\u0018SU2\u000ffDIA\"\f-UMI$\tw\u0018HM1\u000b-\u02b7";
        objectArray[20] = "N~9;>\u0005Eq(tS\u0005El<";
        objectArray[21] = "A\fQ)s\"]\u0016Sui6M\u0015\u0018dn%KPPb`#[\fS)H\u0011K\u001fBrs2";
        objectArray[22] = "1>\u001b+\"*-$\u0019w8>='Rf<6;\"\b+92. R\u00c4";
        objectArray[23] = "-Xcn\u000eS1Ba2\u0014G!A*#\u0010O'Dpn\u0015K2F*\u0381";
        objectArray[24] = "\u0004[o\"d,\u0018Am~~8\bB&oy+\u000e\u0007{ib-\u0002Go\"E<\u001f]abq";
        objectArray[25] = Boolean.TYPE;
        PlayerSkinUtil.listOfString_2[25] = "java/lang/Boolean";
        objectArray[26] = "\u00036\u007fDbc\u001f,}\u0018xw\u000f/6\t\u007fd\tj}\u001cux\u0018j]\u001cux\u0018\u0006m\u0019";
        objectArray[27] = "w\u0013";
        objectArray[28] = "\u0019\u001dh]7L\u0016\b0iKk";
        objectArray[29] = ";Z1#\u0001\f;Z&\u007f\r\u0003!\u0011&a\r\u0016&`t=]T";
        objectArray[30] = "PY$M5~U\u0016\u001bBkbNk&^~vW";
        objectArray[31] = "\u0018\u0005X2*\u0003\u0004\u001fZn0\u0017\u0014\u001c\u0011\u007f4\u001f\u0012\u0019K29\u0006\u001eYmi+\u001e\u0012\u0005w};\u001d6'v";
        objectArray[32] = "\u0018\u0004l n'\u0004\u001en|t3\u0014\u001d%mp;\u0012\u0018\u007f }\"\u001eX~zu>\u0004X\\k~\u0007\u0003\u001fg}";
        objectArray[33] = "Np66zZAen? @T?\b# Dvt3';ZWtd\u0015;P]Y!90XAc";
        objectArray[34] = "\u0007D;\u001d!\u0015\bQc\u0014{\u000f\u001d\u000b\u0005\b{\u000b?@>\f`\u0015\u001e@";
        objectArray[35] = "\rg]\b_P\u0002r\u0005\u0001\u0005J\u0017(c\u001d\u0005N5cX\u0019\u001eP\u0014c\u000f+\u001eZ\u001eNJ\u0007\u0015R\u0002tX";
        objectArray[36] = "RVd|f\u007f[Xg5%qDMa>br\u001f~h?n@CVo;gu";
        objectArray[37] = "\u0013\u0013,\u001e;\"\u000f\t.B!6\u001f\neS%>\u0019\u000f?\u001e :\f\reU?2\u0012\u00158\u001e.6\u0011\u0004e\u02ba";
        objectArray[38] = "Q[xDbbQ[o\u0018nmK\u0010o\u0006nxLa4\\7>";
        objectArray[39] = "@.{-Ey@.lqIvZeloIc]\u001497\u0018";
        objectArray[40] = "mo{-0\tmolq<\u0006w$lo<\u0013pU>1mW:.lo<\u0013pU>1mX2";
        objectArray[41] = "f0\u0000p+Qf0\u0017,'^|{\u00172'K{\nCgt\b";
        objectArray[42] = "\\ubk\u001eb@o`7\u0004vPl+&\u0000~Viqk\rgZ)c \rcFu`k\u0001xWri BC\\`b)\tvQk`\b\u0003sFk`";
        objectArray[43] = "{q|\"GR{qk~K]a:k`KHfK:5\u001c\u000b";
        objectArray[44] = "W\u0013";
        objectArray[45] = "\u001cc\u0004U!\u001a\u0000y\u0006\t;\u000e\u0010zM\u0018<\u001d\u0016?\u0016\u000f:\u0003\u0000?7\u0012>\n\u0001";
        objectArray[46] = Double.TYPE;
        PlayerSkinUtil.listOfString_2[46] = "java/lang/Double";
        objectArray[47] = "zK\u0017HE_dC\r\u0007\bE~I\u0014[\u0019O~^O}\u0002Gu\u007f\u000f@\u001f";
        objectArray[48] = Long.TYPE;
        PlayerSkinUtil.listOfString_2[48] = "java/lang/Long";
        objectArray[49] = "\u0007_Gu\u00111\u001bEE)\u000b%\u000bF\u000e8\u000f-\rCTu\u0278";
        objectArray[50] = "*\b9d(F_(2k9\t>&9`=SJ";
        objectArray[51] = "gi\u000e\u000b)!ya\u0014Dt \u007fm\u0019\u0007)\u0007yz\u001d\u000bj";
        objectArray[52] = "~\u000f3\u0005\u0016j`\u0007)J^jz\r1\rWq:-*\nKjy\u000b7";
        objectArray[53] = "~RU%1\"`ZOjR6d";
        objectArray[54] = Character.TYPE;
        PlayerSkinUtil.listOfString_2[54] = "java/lang/Character";
        objectArray[55] = "_PJSn\u0001M\u000f\u0000jr\u0002Q\u000f\u0006jcD\u0005W\u001d\u0011q\u001bOnCQh\u0004Z\u0000\u0016\u00074\u00175";
        objectArray[56] = "5M.]E)6Js\u0010*\u0196MLn\\C,s\f\"\u0010ATrGv[Rn'H,\\*";
        objectArray[57] = ")|Y\u0002\u0015L\"nMDgW AR\u001d\nKNc]\n\u0018V-?ZC\u001a0";
        objectArray[58] = "L[bpPj^\u0004(I\\qO\u001f\u001b57+\u001d\u000e?/E*\u001c\f4I\u000e(HZoxLa\u001b\u001f<I";
        objectArray[59] = "M{<\u0016\u0010OCg&P,CUp)\u0013A(E#pVKSW|:oNNSd|\b@RI\"@";
        objectArray[60] = "i+^PiAj,\u0003\u001d\u0006\u044c\u0011*\u001eQoD/jR\u001dm<";
        objectArray[61] = "\f6^\u000eZ\nRmVR'\u0011\\0\u0013\\`\u00015nUZJ\tGoTXAo\f6^\u000eZ\nRmVR'";
        objectArray[62] = ";\u0015\u001eo2C0\u0007\u0004 TQ/\u0010\u000bp(*8\u0016\u0015+2L,\bR(TAn\b\u0010~/[c\b\n\u0011";
        objectArray[63] = "\u0019\u007f7Pik\u001f\"f\u0007Pb\u0005rw\u0006*x\u0012u\f\\/~\u0001h5\u0000>dF\u00183\u001f4c\u0000\"f\u0010ndx";
        objectArray[64] = "um\u000f\u0002G+\u007f:QTy?`x\u007f\u0004\u00121\u0007;\nV\u0010:fp\\\u0004\u0015=\u0007=@\t\u0003)=hOS\u0004Q";
        objectArray[65] = "\u001dL`X_\r^^sZ.\u0011\nWbJBi\u001cLyJ\\\u0007RHc].\t\u0018NcJ\u0012\r\b\u001ce'";
        objectArray[66] = "\u0007;\u00196\u001b.\t0Mvd\u0423w6\u0001`\u001f+\u0015s\u0014d\b\u0013";
        objectArray[67] = "17w4\u0005g\u007fk{3x5dfpwxarocuB4}5d\r";
        objectArray[68] = "LFw\u001bt>\u0004\u001b5\u0005Hy[=k\u0005,dGxz\u00027z\u0005\u0007:\u001e(l<\bi\u001e7<CHu\u0001!\u0005";
        objectArray[69] = "H\\u\n@dJE!S-\u01ef'A>VWf\u001bE.\u0004Q\u000b\u0018S!NU1M\\{I-";
        objectArray[70] = "\u001cF=\rF\u001fB\u001d5Q;\u0002L^v_z\u001cY$g\f\u000bCB_uSAz\u001f\u001ff_]\b\u001e\u001edT;";
        objectArray[71] = "o%\t2\u000318h\u001d4g-8o\u0011\t\rla,\u0010r\u001f3+\u0015\u00054\u001d-n/\u00104\u0019jQ*\u0005m\u001d*k\u007f\n7\u001aR";
        objectArray[72] = "y3S)5'.0RpV\u0249\u0017#Iio!h8Yi;\u001c";
        objectArray[73] = "v;\b*m(\u007fyR2\u000e\u0089\u001d.^=p5t%L'?";
        objectArray[74] = "\u0002\u0006\u0016\u001e\bR\u0006[FCk\u0570?]AEV\u000fM[\u001c\u0014\u0001";
        objectArray[75] = "=3\u0010\u0018\u000fuj0\u0011Al\u042cS1\u0014Y\u0016~bf\u0016\u001e\\";
        objectArray[76] = "sCU\u001d}1qZ\u0001D\u0010\u055f\u001c^\u001eAj3 Z\u000e\u0013l^";
        objectArray[77] = "OU\nI;\u0019L\u0015NA]\u0001AP\u0013\u001713\u0010\u0017KA]\u0007POLL$\u0006@\u001c\u0011p>\u001dU\u0015\u0015\r=]\u0011\u001ds";
        objectArray[78] = "\u00193vTYb\u0018#%\tep\u001e(n\u0006e$\b+o\u0013_q\u0007qhk";
        objectArray[79] = "|m\u0007R8j<!KP@?bt\u0002lyj?!zA9n~u\u0004G~)z\u0011";
        objectArray[80] = "cQ]\u0011\u0002J3\u000bMQ`K%\u000fBp\u001c_>\u000eH+\n\u001boQ@P\u0018D%h\u001b\u0012\u001a\u001f=\u0007KH\n__";
        objectArray[81] = ".AC\"\u0012GyBB{q\u0015@\u001cEz\u0012C}CJsK|pN@~NA/AI'q";
        objectArray[82] = "\u0002\u0015@-/bLIL*R4^U.%-<JY\u0017y<&\r)\u001fk5\"C\u0010Cz/e3";
        objectArray[83] = "?-IJ\u0018n4{B\u0018i~7'Un\th1\"TI&h&\u001bT\\\u0014h!=9G\u000fy#}^I\u0013ceA_K\u0018z<\"\u0003LQxZ'B\u0018\u000b`#(X\u001e\u000e\u0005";
        objectArray[84] = "T1;9 P\u0014}w;X\u0005J(>\u0007aP\u0016uF0#\fW z43^QM";
        objectArray[85] = "hJ6V\b\u0015&\u0016:QuG>\u0010$\u0006\u0014J\"55\u001eu\u001d&\u0011!\u001fLA7\u000bfo\u0015W;\f5S\u0011Gi\nX";
        objectArray[86] = "EW\u0010\u0005s)W\bZ<p?I\u0006\\\\\u0014h\u0014\u0002MZfi\u0015\u0000F<";
        objectArray[87] = "/[0H\u0002x$I*\u0007d|6Y+K\u0018|F^,M^w J2\n]\u0011yF$L\u001c+,I~Kd";
        objectArray[88] = "GIB,\u0006\u0011C\u0014\u0012qe\u0117z\u001f\u000bwZ\u0019CLHr\u0018u";
        objectArray[89] = "\f9U\u001a.\\\u00022\u0001ZQ\u01c3|+F[h\u0007\u0001(\u0006\u001f`aC:[X)[\u00165\u0001_Q";
        objectArray[90] = "-&h\u0018\u0018pr)aA'$q(T\u0006_5g)t\u0000J!\u001dtm\u001cDr +b\u0015\u001dM\"6k\u0001_ww91\u0006'";
        objectArray[91] = "G9\tL>E\u0010:\b\u0015]\u0576)eQ\u001dd\u0003\u0010+\r\u0011c";
        objectArray[92] = "^j&.07\r)#l\\\u02482~p.\"6\b~bc0\u000e_v{{gv\f+ym\\";
        objectArray[93] = "~cs\u0010\u0002\nz>#Ma\u03a6Cdy@\u0001\r'`$\u0010\\";
        objectArray[94] = "}.x.|e*-yw\u001f\u01d3\u0013\u007f%k%<|/\u007f{e^o1rj'<*$v}\u001f";
        objectArray[95] = "2ax657mnqo\neo\u007fZ8qqklrU`42:x.rkx\u0003";
        objectArray[96] = "\u0005U8\u0011\u0002\u0011K\t4\u0016\u007fPI\u0015V\u0019\u0000OM\u0019oE\u0011U\nigW\u0018QDP;F\u0002\u00164X)O\u0006X\r\u00048UA(";
        objectArray[97] = "2\t\u0004{fQ1\u000eY6\t\u0288J\u000b\u0001ud\u0015%\u000f\u0001gd,";
        objectArray[98] = "\u0006\u0005bh_LFI.j'\u0019\u0018\u001cgV\u001eLEG\u001f{^H\u0004\u001da}\u0019\u000f\u0000y";
        objectArray[99] = "j\u0019i9%C9\u0003b<\u001aPP\u0003&7#\u001b+\u0011y}\u001a\u0016nY!`a\u00041\u0013\u0018";
        objectArray[100] = "\u000eb2x4UYa3!W\u001c`r(8nS\u001fi88:n_}2=/T\nrh:W";
        objectArray[101] = "t\u0015|8\u007f\u00004Y0:\u0007Uj\fy\u0006>\u00007X\u0001*f\u000ef\u0004hi6\u0003`i";
        objectArray[102] = "U)\u007fLoOQt/\u0011\f\u0507h-p\u0011aHQ| G<";
        objectArray[103] = "^6c3a\u0016U$wu\u0013\rW\u000eo2n\u0016b3s'z\u000f9)g;l\fZu`rnj";
        objectArray[104] = "P\fu8t8\u000eW}d\t<\u000f\u0012\u001bnm \u0004n\u007f<b0\u000f\u001c~=`;i";
        objectArray[105] = "uFP\\1xz\\VYTktQ\u001c>e~tD\u001d\u00079on\u0003m";
        objectArray[106] = "\fr\u0002\"zw[q\u0003{\u0019\u049cb \u0014yc4Xu\u001b#dL";
        objectArray[107] = "L)\u000e}\u0007&\u001b*\u000f$d\u0484\":\n;\u001blFy\u0018(\u0019";
        objectArray[108] = "S|g;\u0005H\u0010nt9tV@gs8t\u0013_xd<NFP\"cD";
        objectArray[109] = "\u0011H\u0011)lQT\b\u0014}ST\u0005vH+)\u000f\u000b\u0019\u0018q9Oi";
        objectArray[110] = "N\\;A\u0001\u0002\u0019\u0011/Ge\f\n\u0016\"\u0000e\u000bN\\|\u001d\u001e\u0019\u0011\u0016E\bX\u001b\u000fS\u007f\u001dX\u001fHlz\b\u0001\u001b\bV/\u0007[\u001cp";
        objectArray[111] = "W1l\u001c.|Pa\u007fFWDkk-Nn~\u0010yr\u0004WsU1*\u0019,a\n{\u0013";
        objectArray[112] = "xF\u001b7\u0002\u000fs\u001a\u0005ikJw@\u0016?\u0016Uq \u0011?\u0010\u000bzF\u0005!W\b\u001c\u001f\t7\u0011I&J\u0006m\u00161";
        objectArray[113] = "X#o\u0019<k\u0016\u007fc\u001eA*\u0014cHD%RP&=Cq0PcqJ!RVmeZ9h\u0003b?]A";
        objectArray[114] = "N\u0007o%Md\u0006Z-;q\u001a\u007f\u007fO\u0003<\u0004>I,\"\u000bc\u0005\u0001q`\u0015";
        objectArray[115] = "c VD\u0000#!>\u0017\\:~d\u001f\tOU{r/n@A}e.RDQ/cC";
        objectArray[116] = "dn\u0013\u0001\u0010\u00013m\u0012Xs\u0127\n2KPJG3|\u0017\\M";
        objectArray[117] = "W1udn)\u00002t=\r\u04619m-54o\u0000#q93";
        Object[] objectArray2 = objectArray;
        objectArray[118] = ">VE-\u001d4:VW-$>)\u0013W'H\f~^\t~$#z\n\f\u007f@f:\u000fX@";
    }

    private static Class calcClass_318(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerSkinUtil.calcInt_370(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerSkinUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_954(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_955(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_956(long l, long l2) {
        int n = PlayerSkinUtil.calcInt_370(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerSkinUtil.calcClass_318(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerSkinUtil.calcClass_318(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerSkinUtil.calcField_954(clazz3, string2, clazz2)) != null) {
                    PlayerSkinUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerSkinUtil.calcField_955(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerSkinUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerSkinUtil.calcClass_318(1006254461070510L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_954(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_955(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_956(long l, long l2) {
        int n = PlayerSkinUtil.calcInt_370(l, l2);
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
                clazz3 = PlayerSkinUtil.calcClass_318(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerSkinUtil.calcClass_318(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerSkinUtil.calcMethod_954(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerSkinUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerSkinUtil.calcClass_318(1006254461070510L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerSkinUtil.calcMethod_955(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerSkinUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerSkinUtil.calcClass_318(1006254461070510L, 0L);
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

    private static MethodHandle calcMethodHandle_318(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00da' || c == '\u00f0' || c == 'D' || c == 'o') {
                field = PlayerSkinUtil.calcField_956(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerSkinUtil.calcMethod_956(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'i' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_394(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerSkinUtil.calcMethodHandle_318(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_419(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerSkinUtil.class, "calcObject_393", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerSkinUtil.class, "calcObject_394", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

