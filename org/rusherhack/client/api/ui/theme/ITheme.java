/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.theme;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public interface ITheme
extends IFeatureConfigurable,
JsonSerializable {
    public static final long longValue;
    public static final String[] listOfString;
    public static final String[] listOfString_1;
    public static final Map map;
    public static final Object[] listOfObject;
    public static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    default public boolean deserialize(JsonElement var1_1) {
        block27: {
            block28: {
                block29: {
                    block25: {
                        block26: {
                            block24: {
                                block23: {
                                    block21: {
                                        block22: {
                                            block19: {
                                                block20: {
                                                    var2_2 = ITheme.longValue ^ 27146621226011L;
                                                    var4_3 = ThemeBase.getSettingArray_7();
                                                    v0 = this;
                                                    this = var1_1;
                                                    var1_1 = v0;
                                                    v1 = this.isJsonObject();
                                                    if (var4_3 == null) break block19;
                                                    if (!v1) break block20;
                                                    v2 = this;
                                                    if (var4_3 == null) break block21;
                                                    if (!v2.isJsonNull()) break block22;
                                                }
                                                v1 = false;
                                            }
                                            return v1;
                                        }
                                        v2 = this;
                                    }
                                    this = v2.getAsJsonObject();
                                    v3 /* !! */  = this;
                                    936410322469180412L ^ var2_2;
                                    v4 = "settings";
                                    if (var4_3 == null) break block23;
                                    if (!v3 /* !! */ .has(v4)) break block24;
                                    v3 /* !! */  = this;
                                    2265641738455522770L ^ var2_2;
                                    v4 = "settings";
                                }
                                var5_4 = v3 /* !! */ .get(v4).getAsJsonArray().iterator();
                                block0: while (true) {
                                    v5 = var5_4;
                                    while (v5.hasNext()) {
                                        v6 = (JsonElement)var5_4.next();
                                        if (var4_3 != null) {
                                            if (!v6.isJsonObject()) {
                                                v5 = var5_4;
                                                continue;
                                            }
                                            v6 = var6_5 /* !! */ ;
                                        }
                                        var7_6 = v6.getAsJsonObject();
                                        2483187115364098719L ^ var2_2;
                                        var8_7 = var7_6.get("name").getAsString();
                                        v7 = var8_7 = var1_1.getSetting((String)var8_7);
                                        if (var4_3 != null) {
                                            if (v7 == null) continue block0;
                                            v7 = var8_7;
                                        }
                                        v7.deserialize(var6_5 /* !! */ );
                                        if (var4_3 == null) break block0;
                                        continue block0;
                                    }
                                    break;
                                }
                            }
                            var5_4 = var1_1.getClickGuiHandler();
                            102742615231663921L ^ var2_2;
                            if (!this.has("clickgui")) break block25;
                            v8 = var5_4;
                            if (var4_3 == null) break block26;
                            if (v8 == null) break block25;
                            v8 = var5_4;
                        }
                        23182815467209397L ^ var2_2;
                        v8.deserialize(this.get("clickgui"));
                    }
                    var6_5 /* !! */  = var1_1.getHudHandler();
                    v9 = var6_5 /* !! */ ;
                    if (var4_3 == null) ** GOTO lbl81
                    if (v9 != null) {
                        v9 = var6_5 /* !! */ ;
lbl81:
                        // 2 sources

                        v10 = v9.getHudManagerPanel();
                    } else {
                        v10 = null;
                    }
                    var7_6 = v10;
                    3601095367931258842L ^ var2_2;
                    v11 = this.has("hudManager");
                    if (var4_3 == null) break block27;
                    if (!v11) break block28;
                    v12 = var7_6;
                    if (var4_3 == null) break block29;
                    if (v12 == null) break block28;
                    v12 = var7_6;
                }
                4454727824510202245L ^ var2_2;
                v12.deserialize(this.get("hudManager"));
            }
            v11 = true;
        }
        return v11;
    }

    @Nullable
    default public WindowHandlerBase getWindowHandler() {
        return null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    default public JsonElement serialize() {
        block17: {
            block16: {
                block14: {
                    block15: {
                        var1_1 = ITheme.longValue ^ 91579889946757L;
                        var3_2 = ThemeBase.getSettingArray_7();
                        var5_3 = this;
                        var7_4 = new JsonObject();
                        6308742950926646359L ^ var1_1;
                        v0 = var5_3;
                        v1 = v0;
                        var7_4.addProperty("name", v0.getName());
                        if (var3_2 != null) {
                            block13: {
                                if (!v1.getSettings().isEmpty()) {
                                    this = new JsonArray();
                                    v2 = var6_5 = var5_3.getSettings().iterator();
                                    while (v2.hasNext()) {
                                        var4_6 = (Setting)var6_5.next();
                                        if (var3_2 != null) {
                                            v2 = var6_5;
                                            this.add(var4_6.serialize());
                                            continue;
                                        }
                                        break block13;
                                    }
                                    8908742240647349041L ^ var1_1;
                                    var7_4.add("settings", (JsonElement)this);
                                }
                            }
                            v1 = var5_3;
                        }
                        this = v1.getClickGuiHandler();
                        v3 = var6_5 = v1.getHudHandler();
                        if (var3_2 == null) ** GOTO lbl33
                        if (v3 != null) {
                            v3 = var6_5;
lbl33:
                            // 2 sources

                            v4 = v3.getHudManagerPanel();
                        } else {
                            v4 = null;
                        }
                        var4_6 = v4;
                        v5 = this;
                        if (var3_2 == null) break block14;
                        if (v5 == null) break block15;
                        v5 = this;
                        if (var3_2 == null) break block14;
                        if (v5.shouldSerialize(3 >> 2)) {
                            1724933643234760226L ^ var1_1;
                            var7_4.add("clickgui", this.serialize());
                        }
                    }
                    v5 = var4_6;
                }
                if (var3_2 == null) break block16;
                if (v5 == null) break block17;
                v5 = var4_6;
            }
            if (v5.shouldSerialize(5 >> 3)) {
                4728630765518599682L ^ var1_1;
                var7_4.add("hudManager", var4_6.serialize());
            }
        }
        return var7_4;
    }

    public ColorSetting getColorSetting();

    @Nullable
    default public PanelHandlerBase<?> getClickGuiHandler() {
        return null;
    }

    default public Color getPrimaryColor() {
        long l = longValue ^ 0xF30F7B3635BL;
        return this.getColorSetting().getValue();
    }

    default public void initialize() {
        block11: {
            JsonSerializable jsonSerializable;
            block10: {
                JsonSerializable jsonSerializable2;
                ITheme iTheme;
                Setting[] settingArray;
                block9: {
                    JsonSerializable jsonSerializable3;
                    block8: {
                        block7: {
                            JsonSerializable jsonSerializable4;
                            block6: {
                                long l = longValue ^ 0x3FDF6EED4E94L;
                                settingArray = ThemeBase.getSettingArray_7();
                                iTheme = jsonSerializable2;
                                jsonSerializable2 = iTheme.getClickGuiHandler();
                                jsonSerializable4 = jsonSerializable2;
                                if (settingArray == null) break block6;
                                if (jsonSerializable4 == null) break block7;
                                jsonSerializable4 = jsonSerializable2;
                            }
                            jsonSerializable4.initialize();
                        }
                        jsonSerializable2 = iTheme.getHudHandler();
                        jsonSerializable3 = jsonSerializable2;
                        if (settingArray == null) break block8;
                        if (jsonSerializable3 == null) break block9;
                        jsonSerializable3 = jsonSerializable2;
                    }
                    jsonSerializable3.initialize();
                }
                jsonSerializable2 = iTheme.getWindowHandler();
                jsonSerializable = jsonSerializable2;
                if (settingArray == null) break block10;
                if (jsonSerializable == null) break block11;
                jsonSerializable = jsonSerializable2;
            }
            jsonSerializable.initialize();
        }
    }

    @Nullable
    default public HudHandlerBase getHudHandler() {
        return null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ITheme.longValue = VectorUtil.calcUtil3_2(-6950991331671553948L, -4815858986945365389L, MethodHandles.lookup().lookupClass()).calcLong_10(275556008652926L);
                ITheme.listOfObject = new Object[62];
                ITheme.listOfString_2 = new String[62];
                ITheme.doVoid_139();
                ITheme.map = new HashMap<K, V>(13);
                var0 = ITheme.longValue ^ 28843092626635L;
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
                var9_3 = new String[11];
                var7_4 = 0;
                var6_5 = "\u0081(\u0083i\u00d6\t\u00fc\u00a9\u00c3qA\u008a\u00c8kG:\u0005f\u0005P\u00f0\u0015!\u0010].\u00ca9A?W(\u0010^\u0005\u00c1\u00845\u0014\u00ee\u0002(\u00cb2\u0003\u0086\u00c3\u00e4\u00d6 \u0082\u001b\u00c4\u00ed\u009dT,\u00be-\u00da\u0004\u008f&\u00c7\u00b9P\u001f\u00e9\u00f8@\u00fccy\u00bc\u0011|\u00c9\u0006HK\u00c1\u00d8 \u0003d\u001fG\u00c7\u009ct\\\u0003\u0085\u000f\u00b0\u00b2\u0000k\u00940\u00b4\u00f5L\u00d9\u0000m\u00e2L;\u00a7U\u009fh\u0006\u00c4 \u0092g\u0091br\u00b2tI\u0012\u00b9\u00eb\u00f8\"\u00adb\u0097\u00eagK\u0089T\u00fde\u00d9\u00c6\u00fb)/F\u00e8\u00d3\u0088 \u00934Db/\u0007\u00c9\u00f4\u001f\u00fa-\u00b3\u0001\u00a8cjkSo\u0004\u00fcb\u0096\fC\u00fd\u00c2\u00bch\u00fc\b\u00cb\u0018Z8\u00f4\u00f2\u000b\r\u0094 \u00e3 O9\u00f8\u0005\u0016\u001d\u00c4\u00fc\u00a3\u00d5>\u00f0\u0002\u00a1\u0018O\u001d\u00b9\u00e6\u00cb\u00c8#\u0011\u00d8\u0006uq%\u00f6\t\u00d3G\u00f4%\u00c2\u00fdC\u00be%\u0010\u00b0t\u00ec\u00ba\u00da;\u00a4;\u00f47F\b@\u00d6%?";
                var8_6 = "\u0081(\u0083i\u00d6\t\u00fc\u00a9\u00c3qA\u008a\u00c8kG:\u0005f\u0005P\u00f0\u0015!\u0010].\u00ca9A?W(\u0010^\u0005\u00c1\u00845\u0014\u00ee\u0002(\u00cb2\u0003\u0086\u00c3\u00e4\u00d6 \u0082\u001b\u00c4\u00ed\u009dT,\u00be-\u00da\u0004\u008f&\u00c7\u00b9P\u001f\u00e9\u00f8@\u00fccy\u00bc\u0011|\u00c9\u0006HK\u00c1\u00d8 \u0003d\u001fG\u00c7\u009ct\\\u0003\u0085\u000f\u00b0\u00b2\u0000k\u00940\u00b4\u00f5L\u00d9\u0000m\u00e2L;\u00a7U\u009fh\u0006\u00c4 \u0092g\u0091br\u00b2tI\u0012\u00b9\u00eb\u00f8\"\u00adb\u0097\u00eagK\u0089T\u00fde\u00d9\u00c6\u00fb)/F\u00e8\u00d3\u0088 \u00934Db/\u0007\u00c9\u00f4\u001f\u00fa-\u00b3\u0001\u00a8cjkSo\u0004\u00fcb\u0096\fC\u00fd\u00c2\u00bch\u00fc\b\u00cb\u0018Z8\u00f4\u00f2\u000b\r\u0094 \u00e3 O9\u00f8\u0005\u0016\u001d\u00c4\u00fc\u00a3\u00d5>\u00f0\u0002\u00a1\u0018O\u001d\u00b9\u00e6\u00cb\u00c8#\u0011\u00d8\u0006uq%\u00f6\t\u00d3G\u00f4%\u00c2\u00fdC\u00be%\u0010\u00b0t\u00ec\u00ba\u00da;\u00a4;\u00f47F\b@\u00d6%?".length();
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
                    var9_3[var7_4++] = ITheme.calcString_87(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = ",\u00caA!\u00d5\u009d\u00c8\u0082\u0088\u00a3\u00db@\u00aa|\u00ff\u00fc1:ik\u00beLaa\u0018\u00e8r\u00d82\u008b\u0089g\u009b\\w\u00fe\u0000\u00d4\u00f2\u001a\u00c65\"\rl\u0082\u009b@f";
                    var8_6 = ",\u00caA!\u00d5\u009d\u00c8\u0082\u0088\u00a3\u00db@\u00aa|\u00ff\u00fc1:ik\u00beLaa\u0018\u00e8r\u00d82\u008b\u0089g\u009b\\w\u00fe\u0000\u00d4\u00f2\u001a\u00c65\"\rl\u0082\u009b@f".length();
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
                    var9_3[var7_4++] = ITheme.calcString_87(var10_9).intern();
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
        ITheme.listOfString = var9_3;
        ITheme.listOfString_1 = new String[11];
        ITheme.listOfString[1] = "b\u00f8\u00e4\u00c7\u00b9\u00e1'\u00dc";
        ITheme.listOfString[8] = "\u00c7#\u0086\u008c_\u00ba\u00e3@";
        ITheme.listOfString_2[7] = "java/lang/Void";
        ITheme.listOfString_2[17] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_71(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_87(byte[] byArray) {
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

    private static String calcString_88(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x40A6;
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
            ITheme.listOfString_1[n2] = ITheme.calcString_87(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_171(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ITheme.calcString_88(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_174(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_145(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 61;
            case 2 -> 9;
            case 3 -> 52;
            case 4 -> 3;
            case 5 -> 15;
            case 6 -> 18;
            case 7 -> 42;
            case 8 -> 14;
            case 9 -> 22;
            case 10 -> 59;
            case 11 -> 36;
            case 12 -> 51;
            case 13 -> 63;
            case 14 -> 35;
            case 15 -> 43;
            case 16 -> 38;
            case 17 -> 17;
            case 18 -> 46;
            case 19 -> 41;
            case 20 -> 5;
            case 21 -> 19;
            case 22 -> 50;
            case 23 -> 60;
            case 24 -> 45;
            case 25 -> 8;
            case 26 -> 37;
            case 27 -> 47;
            case 28 -> 48;
            case 29 -> 24;
            case 30 -> 16;
            case 31 -> 2;
            case 32 -> 31;
            case 33 -> 33;
            case 34 -> 6;
            case 35 -> 13;
            case 36 -> 44;
            case 37 -> 30;
            case 38 -> 39;
            case 39 -> 12;
            case 40 -> 56;
            case 41 -> 20;
            case 42 -> 11;
            case 43 -> 25;
            case 44 -> 7;
            case 45 -> 55;
            case 46 -> 32;
            case 47 -> 27;
            case 48 -> 29;
            case 49 -> 54;
            case 50 -> 1;
            case 51 -> 58;
            case 52 -> 62;
            case 53 -> 57;
            case 54 -> 28;
            case 55 -> 40;
            case 56 -> 49;
            case 57 -> 26;
            case 58 -> 34;
            case 59 -> 53;
            case 60 -> 23;
            case 61 -> 10;
            case 62 -> 4;
            default -> 0;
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
        ITheme.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_139() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "a\u007f,\u0003)m}e._3ymfeN7qkc?\u00032u~ae_>vjh9\u0003\u0236";
        objectArray[1] = "V'+\u001bBV](:T?NN/3\u001d";
        objectArray[2] = "\u0017%\u0012\n\u001d4\u000b?\u0010V\u0007 \u001b<[G\u0003(\u001d9\u0001\n\u000e1\u0011y\u0000MA5\u00102\u0018AA\u0015\u00102\u0018A- \u000b2";
        objectArray[3] = "\u001a\u000eN\u007fCm37ReA1)#Bf\n .0D#W&56HcCm\u0012'UyM-&y";
        objectArray[4] = "qM\u0000K(4mW\u0002\u00172 }TI\u000653{\u0011\u0014\u0000.5wQ\u0000K\t$jK\u000e\u000b=";
        objectArray[5] = "\u0010)\\#\tg\u001c!]h@o\u0000)_#${\u001c(ta\u000be\u0016(E";
        objectArray[6] = "\u0010XX\u0010+x\u001cPY[bp\u0000X[\u0010\u0006d\u001cYtL>v\n";
        objectArray[7] = Void.TYPE;
        ITheme.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "wW\u0003\u001dp'kM\u0001Aj3{NJPn;}K\u0010\u001dc\"q\u000b\u0011Z,:mAJ{w6PD\nWn7jg\u0005@g";
        objectArray[9] = "CAxN/P_[z\u00125DOX1\u00031LI]kN<UE\u001dj\tsUM]z\fsuM]z\f\u0015DBWs\u0005/gM@z";
        objectArray[10] = "\u0012\u0012%`3\u001b\u000e\b'<)\u000f\u001e\u000bl--\u0007\u0018\u000e6` \u001e\u0014N7:(\u0002\u000eN\u000b 1\u001b\t\"7'-\n\u0018\u0012";
        objectArray[11] = "<up{\u000em\"}j4il3fgnOj";
        objectArray[12] = "-#uyc\u001b&,d6\u0002\u0015-'`l";
        objectArray[13] = "\u0015=NMQW\t'L\u0011KC\u0019$\u0007\u0000OK\u001f!]MBR\u0013a\\\n\rV\u0012*D\u0006\rk.'L\u000eF";
        objectArray[14] = "|=m+!\b`'ow;\u001cp$$f<\u000fvack'\u0018a)kf6\u000e=\u0006Dd>\u0018w";
        objectArray[15] = "h??U%^d7>\u001elVx?<U\bBd>\u001d\u0019(Th$";
        objectArray[16] = "\u000fQS2\rB\u0011YI}o^\u0016D";
        objectArray[17] = Boolean.TYPE;
        ITheme.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "'\nx1$E;\u0010zm>Q+\u00131|:Y-\u0016k17@!Vjvxu$\u001drz8D\u0000\u0019q{:U::~l3";
        objectArray[19] = "\u0014y;lkF\bc90qR\u0018`r!vA\u001e%:'xG\u000ey9lPu\u001ej(7kV8d2$pT\u000ey= uV";
        objectArray[20] = "0G;2;\u001e0G,n7\u0011*\f,p7\u0004-}~)g";
        objectArray[21] = "R4~Pz)N.|\f`=^-7\u001dd5X(mPi,Thj\u001b|(T(~PK3Q)k-m(I/w\u0019";
        objectArray[22] = "BFQ\u000f7k_S\t-vfGU";
        objectArray[23] = "}\u001d8i}Ja\u0007:5g^q\u0004q$cVw\u0001+inO{A*.!H{\u0001;(x\u0011E\u00061#`HZ\u000e1#cZ`->4j";
        objectArray[24] = ";f&qCi$o,ar>;}Hi\u0016,;\u0001xjM(18|pH3V";
        objectArray[25] = ";\u00135^)]z\u0005*\u001aQ\u03b1\u0002U.\u001a1\u00078\u00055\u0018+d";
        objectArray[26] = "Y \u001ehKG\u0019-L|,\u0002\u000e*\u0010eH\u0018\u0011=q7L@]+\u0013<P\u0016\u001eP";
        objectArray[27] = "W>\u001b\u0010P\u0010N @Bj\u001cQ5\u0012V\u000b\u0019X/\rAjK\\wAW\b@@!\u0002,\u0001M\\*\u0019C\rO\f(\u007f";
        objectArray[28] = "-Jc4fu&V5w\u001dx{V\u0013qFklK<e\u001d.z\u0011k1p('P%\n";
        objectArray[29] = "(%r0Io)<zj'7x5B0Gg*\" ;[1iY\u007ffK;o6.h@8\u0014";
        objectArray[30] = "LSCa0$\u0018_\u0003 \u0000q\u001cQ2al[\u0018K\u001bsmd)D\u0014qd\u001eON\u0015x8|\u0016_\u0010!\u0000";
        objectArray[31] = "Y,\"\u0013vCVz}C\u0011\u0005fzqA \u0012\u000b|,\u0000n)_/&K*DYrg\u0005\u0011";
        objectArray[32] = "O\f8*/LO\u0007>!WQN\u001e\u0000*+BB\u00044GnR\u0018S`*h\u000fY\u001d[}'QG\u0005e=*\u0003Sb";
        objectArray[33] = "g<x8R\u00014+*4j\\51h\u0005ZYfp(:\u0004P2(\u0014";
        objectArray[34] = "kBB\u00104tj[JJZ$+S\bB&\"->MV6xo\u0005\u001eAdtW";
        objectArray[35] = "T\u001f\u0010Xak_\u0003F\u001b\u001af\u0002\u0003`\u001dXr\b\u0019n\fxd\u0004\u0003)\u000fuhP\u001e\u0019\u0004|9\t\u007f";
        objectArray[36] = "16<~E3((g,\u007f2<'$#\u00167;45BB>6##-\u00130= X";
        objectArray[37] = "jIj{\tim\u0012f\"`e{oe3\u001cu\u0000I=+\u0004boE?{\u0006\u0004";
        objectArray[38] = "\ny9cN\u0005\u001c\u007fle(X\u0003!\u007fkA]\u00042n\n\u0015T\t%xeDZ\u0002&\u0003";
        objectArray[39] = "n'\bqnhe.Y(\u000f1k$iwcc6s\u0004q>\"xHR.6f|*Y2`%\u0007u\u0004\"j#h$\n)iX";
        objectArray[40] = "E\u000ff-z\u0001\\\u0011=\u007f@\u001aN\u0018\u007fu,:C\u0005cx$\u0000\\\u0012\u0002z}\u0001J\u0019mv\u007fQH\u007fi, \u0005H\u0010e.p\u0007.";
        objectArray[41] = "U%\u0013E'\u0018R~\u001f\u001cN\u0014C#\u0003\u001c2\u0012ENF\b\"H\u0007u\u0015\u001fpD?";
        objectArray[42] = "\"<\u0003\u0006T8q+Q\nlct:)V\u001c\u007f\u001d*R[\ber&P\u000b\n\u0003";
        objectArray[43] = "\u0003bg5/aR,&1\u0010b_.\u0016itjH\t0rllT=]cw=Cce|~7SR";
        objectArray[44] = "{\u001d\u0000\rY`*SA\tf`'VWL\u0007e.LH[f7*\u0014\u0004M\u0004<6BG6\r1*I\\Y\u00013zK:";
        objectArray[45] = "`nQ\u001bYFinU+\u0210-;cU\u001a\u000e@=>\u0014T5\u0014n4_\u0010X\u00123u\u0011+";
        objectArray[46] = "=\u001dtk&\u0015lS5o\u0019\u0016aQ\u00054x\u0012ob31Y\u0010jA*=cy2N)4!\u001bk_,m\u0019";
        objectArray[47] = "fA@O[^r\u000bBKg\u0001b\u0006\u007f\u001b\u0002\u0003\u000fCUIVUbE\b\b\u0018n";
        objectArray[48] = "8_F.|n3V\u0017w\u001d7=\\\u007fkz&<J[`\u001dg=\u000b\u0016*pa`JX\u0011$2j\u0001\u001c|\"o+O',p24KH}~970";
        objectArray[49] = "\u0005,\u0011\u0016i[\u000e0GU\u0012XE\u000eSOt~T.ECn9UqHLtVYs\u0018N\u0012";
        objectArray[50] = "Oxo66ZDq>oW\u0005Kk\u000e0;Q\u0017,c6f\u0010Y\u00175inT]u>u8\u0017&";
        objectArray[51] = "LF\u001d,rU\u001d\b\\(MV\u0010\ngj!y\u0014\u0010Ks C}KY&0\tG\u001fUfq9";
        objectArray[52] = "H/yo9ZC3/,BW\u001e3\t*\u0000C\u0014)\t+8Q\u0002O|-r\u0003\u001d~}4zYs";
        objectArray[53] = "!WM^gxp\u0019\fZX{}\u001b(\u0004>xw\u00187\f>xt\n\re7-*\u000e\u0011Y!+\u007f\bw";
        objectArray[54] = ".BcZ`1zN#\u001bPju].F9orN?'mf\u007fY)H<htZR";
        objectArray[55] = "Ly{\u0018A)Lr}\u001394MkC\u0018E'Aqw\u000e91K}(\u001cT6\u0010qqu";
        objectArray[56] = "\u000baB\u0000\u001a\\\u0000h\u0013Y{\f\u000bu#\u0006\u0017WS5N\u0000J\u0016\u001d\u000eH\u0002\u001b\b\u0004aD\u0000K\nb";
        objectArray[57] = "kPy[S9:\u001e8_l.7\u001a\"\t\b4(\rC[\fld\u001b!P\u0010:'`";
        objectArray[58] = "\u0006|+I|AFqy]\u001b\u0013Qw)Wz\u0016Xm6@\u001bD\\5zVyO@c9-pB\\h\"B|@\fjD";
        objectArray[59] = "\u0010\u001cx\u001a$E\t\u0002#H\u001e^\u0016\u0016}OzD\t\u0001\u001c\u001d~\u001cE\u0017~\u0016bJ\u0006l";
        objectArray[60] = "<u\u0000fL?m;Abs9\r(U%\u000f77%\u00079\u0016S`*B!\u0017imx^8s";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "\u0005[\u0014v\u0011m\u000eGB5jnEyV/\fIC_IH\u00012^_K'\r0\u000e]-";
    }

    private static Class calcClass_139(long l, long l2) {
        Class<?> clazz = null;
        int n = ITheme.calcInt_145(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ITheme.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_417(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_418(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_419(long l, long l2) {
        int n = ITheme.calcInt_145(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ITheme.calcClass_139(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ITheme.calcClass_139(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ITheme.calcField_417(clazz3, string2, clazz2)) != null) {
                    ITheme.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ITheme.calcField_418(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ITheme.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ITheme.calcClass_139(869391881858566L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_417(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_418(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_419(long l, long l2) {
        int n = ITheme.calcInt_145(l, l2);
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
                clazz3 = ITheme.calcClass_139(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ITheme.calcClass_139(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ITheme.calcMethod_417(clazz, string, clazz2, n2, classArray2)) != null) {
                        ITheme.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ITheme.calcClass_139(869391881858566L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ITheme.calcMethod_418(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ITheme.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ITheme.calcClass_139(869391881858566L, 0L);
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

    private static MethodHandle calcMethodHandle_139(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'b' || c == '\u00f0' || c == 'T' || c == 't') {
                field = ITheme.calcField_419(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ITheme.calcMethod_419(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_172(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ITheme.calcMethodHandle_139(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_175(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ITheme.class, "calcObject_171", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ITheme.class, "calcObject_172", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

