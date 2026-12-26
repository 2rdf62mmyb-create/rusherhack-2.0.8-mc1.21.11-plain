/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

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
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public class ColorSetting
extends Setting<Color> {
    private ColorSetting$RainbowMode colorSettingRainbowMode;
    private boolean boolValue;
    private int intValue;
    private boolean boolValue_1;
    private boolean boolValue_2;
    private boolean boolValue_3;
    private boolean boolValue_4;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public float getSaturation() {
        long l = longValue ^ 0x7DB38AE9FE6L;
        return Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), null)[4 ^ 5];
    }

    public float getBrightness() {
        long l = longValue ^ 0x5EA526A765F3L;
        return Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), null)[2];
    }

    public int getValueRGB() {
        long l = longValue ^ 0x63E6946D8558L;
        return ((Color)this.getValue()).getRGB();
    }

    public void setRainbowOffset(int n) {
        long l = longValue ^ 0x4CCD595B4383L;
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting.intValue = n2;
    }

    public float getHue() {
        long l = longValue ^ 0x36294F26E187L;
        return Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), null)[5 >> 3];
    }

    public ColorSetting setRainbowAllowed(boolean bl) {
        long l = longValue ^ 0x2AF2F0B29019L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.boolValue_1 = bl2;
        return colorSetting;
    }

    public int getAlpha() {
        long l = longValue ^ 0x3C0EF9E1D07CL;
        String string = ColorSetting.getString();
        int n = this.isAlphaAllowed();
        if (string != null) {
            if (n != 0) {
                return ((Color)super.getValue()).getAlpha();
            }
            n = (int)longValue_1;
        }
        return n;
    }

    public void setRed(int n) {
        long l = longValue ^ 0x762FF08A30E5L;
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting.setValue(new Color(n2, ((Color)super.getValue()).getGreen(), ((Color)super.getValue()).getBlue(), colorSetting.getAlpha()));
    }

    public int getRed() {
        long l = longValue ^ 0x6956B46B3F1BL;
        return ((Color)this.getValue()).getRed();
    }

    public boolean isThemeSyncAllowed() {
        long l = longValue ^ 0x56184CCA666DL;
        return this.boolValue;
    }

    public boolean isAlphaAllowed() {
        long l = longValue ^ 0x7B88884EE1B1L;
        return this.boolValue_4;
    }

    public ColorSetting setThemeSyncAllowed(boolean bl) {
        long l = longValue ^ 0x3E87F7F3CEE8L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.boolValue = bl2;
        return colorSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    public int getRainbowWithOffset(int n) {
        int n2;
        long l = longValue ^ 0x7A5E839F693BL;
        String string = ColorSetting.getString();
        int n3 = n;
        ColorSetting colorSetting = this;
        int n4 = colorSetting.isThemeSync();
        if (string != null) {
            if (n4 != 0) {
                n2 = RusherHackAPI.colors().primaryColor().getRainbowWithOffset(n3);
                return ColorUtils.transparency(n2, colorSetting.getAlpha());
            }
            n4 = RusherHackAPI.colors().getRainbowColor(colorSetting, n3);
        }
        n2 = n4;
        return ColorUtils.transparency(n2, colorSetting.getAlpha());
    }

    public void setRainbowMode(ColorSetting$RainbowMode object) {
        long l = longValue ^ 0x5912F6F37066L;
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        ((ColorSetting)object).colorSettingRainbowMode = object2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isRainbow() {
        long l = longValue ^ 0x4DFC79E55962L;
        String string = ColorSetting.getString();
        boolean bl = this.isThemeSync();
        if (string != null) {
            if (bl) {
                return RusherHackAPI.colors().primaryColor().isRainbow();
            }
            bl = this.boolValue_1;
        }
        if (string == null) return bl;
        if (!bl) return false;
        bl = this.boolValue_3;
        if (string == null) return bl;
        if (!bl) return false;
        return (4 ^ 5) != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isThemeSync() {
        long l = longValue ^ 0x5473E07E611FL;
        String string = ColorSetting.getString();
        boolean bl = this.boolValue;
        if (string == null) return bl;
        if (!bl) return false;
        bl = this.boolValue_2;
        if (string == null) return bl;
        if (!bl) return false;
        return (2 ^ 3) != 0;
    }

    public ColorSetting setDescription(String object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.setDescription((String)object2);
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        long l = longValue ^ 0x3C988721B33CL;
        String string = ColorSetting.getString();
        ColorSetting colorSetting = colorSetting2;
        ColorSetting colorSetting2 = object;
        object = colorSetting;
        ColorSetting colorSetting3 = colorSetting2;
        if (string != null) {
            if (!colorSetting3.isJsonObject()) {
                return 5 >> 3;
            }
            colorSetting3 = colorSetting2;
        }
        colorSetting2 = colorSetting3.getAsJsonObject();
        Object object2 = colorSetting2;
        if (string != null) {
            long cfr_ignored_0 = 0x31608364C94A9CE7L ^ l;
            if (!object2.has("rgba")) {
                return (3 ^ 3) != 0;
            }
            object2 = colorSetting2;
        }
        long cfr_ignored_1 = 0x21949C99B52EDCE2L ^ l;
        int n = object2.get("rgba").getAsInt();
        ((Setting)object).setValue(new Color(n, (2 ^ 3) != 0));
        long cfr_ignored_2 = 0x1B50BD0C774EFFB0L ^ l;
        boolean bl = object2.has("themeSync");
        if (string != null) {
            if (bl) {
                long cfr_ignored_3 = 0x21650CD2F6F11779L ^ l;
                ((ColorSetting)object).boolValue_2 = colorSetting2.get("themeSync").getAsBoolean();
            }
            long cfr_ignored_4 = 0x125413D164F90D21L ^ l;
            bl = colorSetting2.has("rainbow");
        }
        if (string != null) {
            if (bl) {
                long cfr_ignored_5 = 0x4DF899BE2F7B2321L ^ l;
                ((ColorSetting)object).boolValue_3 = colorSetting2.get("rainbow").getAsBoolean();
            }
            long cfr_ignored_6 = 0x29108BE85F54C547L ^ l;
            bl = colorSetting2.has("rainbowMode");
        }
        if (string != null) {
            if (bl) {
                long cfr_ignored_7 = 0x466BB147F8E981A9L ^ l;
                ((ColorSetting)object).colorSettingRainbowMode = ColorSetting$RainbowMode.valueOf(colorSetting2.get("rainbowMode").getAsString());
            }
            long cfr_ignored_8 = 0x66C3A80CAD7DBD80L ^ l;
            bl = colorSetting2.has("rainbowOffset");
        }
        if (string != null) {
            if (bl) {
                long cfr_ignored_9 = 0x2080C41B0C65EF4AL ^ l;
                ((ColorSetting)object).intValue = colorSetting2.get("rainbowOffset").getAsInt();
            }
            bl = true;
        }
        return bl;
    }

    public ColorSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        return (ColorSetting)super.setHidden(bl2);
    }

    public ColorSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        return (ColorSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public JsonElement serializeValue() {
        long l = longValue ^ 0x1FD97B6B9D43L;
        ColorSetting colorSetting = colorSetting2;
        ColorSetting colorSetting2 = new JsonObject();
        long cfr_ignored_0 = 0x2429FCA654151D98L ^ l;
        colorSetting2.addProperty("rgba", ((Color)super.getValue()).getRGB());
        long cfr_ignored_1 = 0x543EF056E159E5CCL ^ l;
        ColorSetting colorSetting3 = colorSetting2;
        long cfr_ignored_2 = 0x5544E94FB44317BAL ^ l;
        long cfr_ignored_3 = 0x3C663C0646561296L ^ l;
        ColorSetting colorSetting4 = colorSetting2;
        long cfr_ignored_4 = 0x632CB9ACC8441593L ^ l;
        colorSetting4.addProperty("themeSync", colorSetting.boolValue_2);
        colorSetting4.addProperty(WindowContentHandlerBase.calcString_90("\b$\u0013+\u0018*\r"), colorSetting.boolValue_3);
        colorSetting3.addProperty(StringCapture.calcString_1186("=.&!- 8\u0002 +*"), colorSetting.colorSettingRainbowMode.name());
        colorSetting3.addProperty(WindowContentHandlerBase.calcString_90("\b$\u0013+\u0018*\r\n\u001c#\t \u000e"), colorSetting.intValue);
        return colorSetting3;
    }

    public ColorSetting onChange(Runnable object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.onChange((Runnable)object2);
    }

    public void setHue(float f) {
        long l = longValue ^ 0x633552C21790L;
        ColorSetting colorSetting = object;
        Object object = Color.RGBtoHSB(((Color)super.getValue()).getRed(), ((Color)super.getValue()).getGreen(), ((Color)super.getValue()).getBlue(), null);
        ColorSetting colorSetting2 = colorSetting;
        colorSetting2.setValue(ColorUtils.transparency(Color.getHSBColor(f, (float)object[4 ^ 5], (float)object[2]), colorSetting2.getAlpha()));
    }

    public int getGreen() {
        long l = longValue ^ 0x6D153CFA721L;
        return ((Color)this.getValue()).getGreen();
    }

    public ColorSetting setThemeSync(boolean bl) {
        long l = longValue ^ 0x4C99003A2C94L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.boolValue_2 = bl2;
        return colorSetting;
    }

    public boolean isRainbowAllowed() {
        long l = longValue ^ 0x3FF105C70EDBL;
        return this.boolValue_1;
    }

    public ColorSetting$RainbowMode getRainbowMode() {
        long l = longValue ^ 0x66BF2073CC37L;
        return this.colorSettingRainbowMode;
    }

    public void setBlue(int n) {
        ColorSetting colorSetting;
        long l = longValue ^ 0x421C39C6AF4DL;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting colorSetting3 = colorSetting;
        colorSetting3.setValue(new Color(((Color)super.getValue()).getRed(), ((Color)super.getValue()).getGreen(), n2, colorSetting.getAlpha()));
    }

    @Override
    public String getDisplayValue() {
        long l = longValue ^ 0x3F294022CEF6L;
        String string = ColorSetting.getString();
        int n = this.isRainbow();
        if (string != null) {
            if (n != 0) {
                long cfr_ignored_0 = 0x3200CEDB4B5BEDB5L ^ l;
                return "Rainbow";
            }
            n = ((Color)this.getValue()).getRGB();
        }
        return Integer.toHexString(n);
    }

    @Deprecated
    public void setAlphaAllowed(int n) {
        long l = longValue ^ 0x7B2BB0621F3FL;
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting.setAlpha(n2);
    }

    public ColorSetting onChange(Consumer<Color> object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.onChange(object2);
    }

    public ColorSetting(String string, String string2, int n) {
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting(string, string2, new Color(n2));
    }

    @Override
    public Color getValue() {
        ColorSetting colorSetting;
        block6: {
            boolean bl;
            block5: {
                long l = longValue ^ 0x5EE44BDFC30EL;
                String string = ColorSetting.getString();
                bl = this.isThemeSync();
                if (string == null) break block5;
                if (bl) {
                    return ColorUtils.transparency((Color)RusherHackAPI.colors().primaryColor().getValue(), this.getAlpha());
                }
                colorSetting = this;
                if (string == null) break block6;
                bl = colorSetting.isRainbow();
            }
            if (bl) {
                ColorSetting colorSetting2 = this;
                return new Color(colorSetting2.getRainbowWithOffset(colorSetting2.intValue), (4 ^ 5) != 0);
            }
            colorSetting = super.getValue();
        }
        return (Color)((Object)colorSetting);
    }

    public ColorSetting(String string, String string2, Color setting) {
        long l = longValue ^ 0x6A19120B246CL;
        ColorSetting colorSetting = setting2;
        Setting<Object> setting2 = setting;
        Setting<Object> setting3 = setting = colorSetting;
        Setting<Object> setting4 = setting;
        Setting<Object> setting5 = setting;
        setting(string, string2, setting2);
        ((ColorSetting)setting5).boolValue_3 = 3 >> 2;
        ((ColorSetting)setting5).boolValue_1 = 3 >> 1;
        ((ColorSetting)setting5).colorSettingRainbowMode = ColorSetting$RainbowMode.DEFAULT;
        ((ColorSetting)setting4).intValue = 2 & 5;
        ((ColorSetting)setting4).boolValue_4 = 3 & 5;
        ((ColorSetting)setting3).boolValue_2 = 5 >> 3;
        ((ColorSetting)setting3).boolValue = 2 ^ 3;
    }

    @Override
    public Color parseValue(String object, boolean bl) {
        long l = longValue ^ 0x19501CB850D6L;
        String string = ColorSetting.getString();
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        Object object3 = object2 = ColorUtils.parseColor((String)object2);
        if (string != null) {
            if (object3 != null && bl) {
                ((Setting)object).setValue(object2);
            }
            object3 = object2;
        }
        return object3;
    }

    public ColorSetting setAlphaAllowed(boolean bl) {
        long l = longValue ^ 0x448B4AB8B090L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.boolValue_4 = bl2;
        return colorSetting;
    }

    public int getRainbowOffset() {
        long l = longValue ^ 0x516674FB9B87L;
        return this.intValue;
    }

    public int getBlue() {
        long l = longValue ^ 0x2A267C1055L;
        return ((Color)this.getValue()).getBlue();
    }

    public void setAlpha(int n) {
        block3: {
            ColorSetting colorSetting;
            int n2;
            block2: {
                ColorSetting colorSetting2;
                long l = longValue ^ 0x294BBF7A4F90L;
                String string = ColorSetting.getString();
                n2 = n;
                colorSetting = colorSetting2 = this;
                if (string == null) break block2;
                if (!colorSetting.isAlphaAllowed()) break block3;
                colorSetting = colorSetting2;
            }
            colorSetting.setValue(ColorUtils.transparency((Color)super.getValue(), n2));
        }
    }

    public ColorSetting(String string, Color object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        ((ColorSetting)object)(string, "", (Color)object2);
    }

    public void setGreen(int n) {
        ColorSetting colorSetting;
        long l = longValue ^ 0x19445CDABF64L;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting colorSetting3 = colorSetting;
        colorSetting3.setValue(new Color(((Color)super.getValue()).getRed(), n2, ((Color)super.getValue()).getBlue(), colorSetting.getAlpha()));
    }

    public ColorSetting setVisibility(BooleanSupplier object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public Color getRealValue() {
        return (Color)super.getValue();
    }

    public ColorSetting setRainbow(boolean bl) {
        long l = longValue ^ 0x5F6A84686F3BL;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.boolValue_3 = bl2;
        return colorSetting;
    }

    public static void setString(String string) {
        ColorSetting.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ColorSetting.longValue = VectorUtil.calcUtil3_2(2908021286771670863L, -983815462624009249L, MethodHandles.lookup().lookupClass()).calcLong_10(259905243155126L);
                    var14 = ColorSetting.longValue ^ 2035313877851L;
                    ColorSetting.listOfObject = new Object[85];
                    ColorSetting.listOfString_2 = new String[85];
                    ColorSetting.doVoid_112();
                    ColorSetting.map = new HashMap<K, V>(13);
                    ColorSetting.setString("aBAnV");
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
                    var12_3 = new String[16];
                    var10_4 = 0;
                    var9_5 = "\u00b8\u00d8Kc\u00af\u001ck\u0084\u001f\u00c6\u008b~\u00e7\u00b6n\u00d7 \u00ac.h\u00f32K\u0086\u001cv\u00a5w\u00dd\u0093\u0010\u0012\u00b7Is\u0006X\u00ae\u00c1S\u00ec\u00d2\u00da\u0092R]\u00ed;'\u0010'A\u00f0H\u0082$\u00ae'}\u00a6\u00c2\u00c0\u0086c?%\u0010\n\u0087A8\u0010Lc\u00a0\u0000\u0000f\u001c\u009f\u0080\u0088\u00df \u00d7\u00db\u00fbt\u008e\u0006Rz\u00e8\u0085n\u0012\u0093\u00f9\u0004\u0010k\u001b\u0015\u00fa\u00a2\u00b8A\f\u008d/\u000f: O{\u0007 J\u00d0\u00e1\u00df\u00bb\u00c1\u0098\u00dc\u0082\u001c\u00ec}.\u00cc\u00a9\u00bf\u00c7\u00e5|\u008e>,@\u007f\u0090\u009dx\u00b2eMt\u008f\u0010A\u001fOo\u00b0(Zk\u00a5\u00a6_\u00c6\u00b4\u0006FJ \u0092\u00b5\u0083\u0099\u00bf\u008d\u00c1\t\u00e6\u001cn\"\u000e$\u008e{\u00b4%d#w\u0006\u0090\u00c1?8p\u0003\u00ba{}\u0002\u0010\u00a3'\u00d81R*\u00fbq\u00ef\u00fa\u00d6\u00f8\u0019\u00f9\u00e20\u0018\u0087L\u00fa\u00b3\u00a7\u00fcb\u00e3\u009e\u00c4\u0090{\u00d1\u00122-\u00f5\u008a!0\u0083Bc\u00da\u0010\u00a1\u00e2?\u0084\u00acf\u00e6U\u00fe;&_}\u009a\u009f\u0004 \u008bR\u0010V;\u0000$U\u0084\u001e\u00cf\u00d5\b\u009d0+`/\u00a52\u00aa\u0003\u009b\u0006\u00a2\u00cf\u00ce\u0093\u008d\u00acT1 {(b\u00b7\u00e5\u0085\u008f\u00c0\u0007 \u00d9\u00cf\u00a8\r,\u001e\u00ea\u00c3\u00fe`\u0018\\\u00d4TK\u00c8\u0084\u0014jRi\u00a9\u0010\u00a8BtOjd\u00e0\u00a12b\u00e9vX\u0094\u00fb<";
                    var11_6 = "\u00b8\u00d8Kc\u00af\u001ck\u0084\u001f\u00c6\u008b~\u00e7\u00b6n\u00d7 \u00ac.h\u00f32K\u0086\u001cv\u00a5w\u00dd\u0093\u0010\u0012\u00b7Is\u0006X\u00ae\u00c1S\u00ec\u00d2\u00da\u0092R]\u00ed;'\u0010'A\u00f0H\u0082$\u00ae'}\u00a6\u00c2\u00c0\u0086c?%\u0010\n\u0087A8\u0010Lc\u00a0\u0000\u0000f\u001c\u009f\u0080\u0088\u00df \u00d7\u00db\u00fbt\u008e\u0006Rz\u00e8\u0085n\u0012\u0093\u00f9\u0004\u0010k\u001b\u0015\u00fa\u00a2\u00b8A\f\u008d/\u000f: O{\u0007 J\u00d0\u00e1\u00df\u00bb\u00c1\u0098\u00dc\u0082\u001c\u00ec}.\u00cc\u00a9\u00bf\u00c7\u00e5|\u008e>,@\u007f\u0090\u009dx\u00b2eMt\u008f\u0010A\u001fOo\u00b0(Zk\u00a5\u00a6_\u00c6\u00b4\u0006FJ \u0092\u00b5\u0083\u0099\u00bf\u008d\u00c1\t\u00e6\u001cn\"\u000e$\u008e{\u00b4%d#w\u0006\u0090\u00c1?8p\u0003\u00ba{}\u0002\u0010\u00a3'\u00d81R*\u00fbq\u00ef\u00fa\u00d6\u00f8\u0019\u00f9\u00e20\u0018\u0087L\u00fa\u00b3\u00a7\u00fcb\u00e3\u009e\u00c4\u0090{\u00d1\u00122-\u00f5\u008a!0\u0083Bc\u00da\u0010\u00a1\u00e2?\u0084\u00acf\u00e6U\u00fe;&_}\u009a\u009f\u0004 \u008bR\u0010V;\u0000$U\u0084\u001e\u00cf\u00d5\b\u009d0+`/\u00a52\u00aa\u0003\u009b\u0006\u00a2\u00cf\u00ce\u0093\u008d\u00acT1 {(b\u00b7\u00e5\u0085\u008f\u00c0\u0007 \u00d9\u00cf\u00a8\r,\u001e\u00ea\u00c3\u00fe`\u0018\\\u00d4TK\u00c8\u0084\u0014jRi\u00a9\u0010\u00a8BtOjd\u00e0\u00a12b\u00e9vX\u0094\u00fb<".length();
                    var8_7 = 16;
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
                        var12_3[var10_4++] = ColorSetting.calcString_60(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "q\u000f34\u00dd)N\u00f7\u00f0\u00a3\u0087y\u00fdO\u008c\u008d\u008c4\u00e9\u00d3\u00a6lc!\u00b4M\u0003\u00c6\u0089n\u00cc\u00bb\u0018>\u00be\u00c5\\\u00dbv\u00d8-\u00ae\u00f5\u00b8\u00fa+\u0013\u0016\n\u001b\u0011\u00df;\u0010\u008dT\u0012";
                        var11_6 = "q\u000f34\u00dd)N\u00f7\u00f0\u00a3\u0087y\u00fdO\u008c\u008d\u008c4\u00e9\u00d3\u00a6lc!\u00b4M\u0003\u00c6\u0089n\u00cc\u00bb\u0018>\u00be\u00c5\\\u00dbv\u00d8-\u00ae\u00f5\u00b8\u00fa+\u0013\u0016\n\u001b\u0011\u00df;\u0010\u008dT\u0012".length();
                        var8_7 = 32;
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
                        var12_3[var10_4++] = ColorSetting.calcString_60(var13_9).intern();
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
            ColorSetting.listOfString = var12_3;
            ColorSetting.listOfString_1 = new String[16];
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
        var2_12 = 7288801834763621594L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ColorSetting.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ColorSetting.listOfString[0] = "u\u00b0\u0086\u00c88\u00f8\u00a3\u00b4";
        ColorSetting.listOfString[4] = "\u00e5\u00e4\u00d6#\u00e8\u0093HRE\u00e01\u00ae\u0093g\u00fc\u00a5";
        ColorSetting.listOfString[11] = "\u00ac\u00f6\u00aeM\u00c5\u00dbgW\u00eb\u0097\u00dc\u00e0[\u00f8\u008d\u00b4";
        ColorSetting.listOfString_2[1] = "java/lang/Integer";
        ColorSetting.listOfString_2[4] = "java/lang/Void";
        ColorSetting.listOfString_2[12] = "java/lang/Boolean";
        ColorSetting.listOfString_2[20] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_53(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_60(byte[] byArray) {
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

    private static String calcString_61(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x873;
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
            ColorSetting.listOfString_1[n2] = ColorSetting.calcString_60(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_133(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ColorSetting.calcString_61(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_136(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_118(long l, long l2) {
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
            case 1 -> 17;
            case 2 -> 19;
            case 3 -> 43;
            case 4 -> 16;
            case 5 -> 38;
            case 6 -> 13;
            case 7 -> 1;
            case 8 -> 59;
            case 9 -> 63;
            case 10 -> 23;
            case 11 -> 10;
            case 12 -> 37;
            case 13 -> 41;
            case 14 -> 2;
            case 15 -> 60;
            case 16 -> 0;
            case 17 -> 33;
            case 18 -> 40;
            case 19 -> 11;
            case 20 -> 57;
            case 21 -> 8;
            case 22 -> 3;
            case 23 -> 27;
            case 24 -> 39;
            case 25 -> 35;
            case 26 -> 53;
            case 27 -> 21;
            case 28 -> 9;
            case 29 -> 14;
            case 30 -> 45;
            case 31 -> 51;
            case 32 -> 32;
            case 33 -> 49;
            case 34 -> 61;
            case 35 -> 4;
            case 36 -> 12;
            case 37 -> 55;
            case 38 -> 18;
            case 39 -> 20;
            case 40 -> 44;
            case 41 -> 47;
            case 42 -> 56;
            case 43 -> 5;
            case 44 -> 26;
            case 45 -> 42;
            case 46 -> 28;
            case 47 -> 46;
            case 48 -> 48;
            case 49 -> 58;
            case 50 -> 30;
            case 51 -> 29;
            case 52 -> 34;
            case 53 -> 25;
            case 54 -> 31;
            case 55 -> 54;
            case 56 -> 36;
            case 57 -> 15;
            case 58 -> 22;
            case 59 -> 62;
            case 60 -> 52;
            case 61 -> 6;
            case 62 -> 7;
            default -> 50;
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
        ColorSetting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_112() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "z`M/j\"fzOsp6vy\u0004bt>p|^/y'|<Ydl#||M/[8y}XR}#a{Df";
        objectArray[1] = Integer.TYPE;
        ColorSetting.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "f s\u0000\u0015\u0015z:q\\\u000f\u0001j9:M\b\u0012l|gK\u0013\u0014`<s\u00004\u0005}&}@\u0000";
        objectArray[3] = "\u0015\u0011.\u0017\ft\u001e\u001e?Xmz\u0015\u0015;\u0002";
        objectArray[4] = Void.TYPE;
        ColorSetting.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "w&\u0015G{\u0019j3Me:\u0014r5";
        objectArray[6] = "`{\\/=2|a^s'&lb\u0015b 5j'Nu&+|'xn#(}\\Oh#4";
        objectArray[7] = "U\rBd\u0011H^\u0002S+lPM\u0005Zb";
        objectArray[8] = "\tN\u0019\t:.\tN\u000eU6!\u0013\u0005\u000eK64\u0014t\\\u0012f";
        objectArray[9] = "@M*lhbKB;#\u0014{DB=o*k";
        objectArray[10] = "\u0000m{=HC\u001cwyaRW\ft2pV_\nqh=[F\u00061ojIB\nr2PUZ\u0000mo";
        objectArray[11] = "\u001a\"\r\u001c\u0000 \u00068\u000f@\u001a4\u0016;DQ\u001e<\u0010>\u001e\u001c\u0013%\u001c~8G\u0001=\u0010\"\"S\u0011>4\u0000#";
        objectArray[12] = Boolean.TYPE;
        ColorSetting.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "(|";
        objectArray[14] = "kS";
        objectArray[15] = "\u000b \b\u000f`&\u0017:\nSz2\u00079AB~:\u0001<\u001b\u000fs#\r|\u001cDf'\r<\b\u000fQ<\b=\u001drw'\u0010;\u0001F6\u0001\u0005;\u0001C}$)=\u000bD";
        objectArray[16] = "\u00149Eq(S\u00181D:a[\u00049Fq\u0005O\u00188m3*Q\u00128\\";
        objectArray[17] = "\u001cR/{\u0006_\u0010Z.0OW\fR,{+C\u0010S\r7\u000bU\u001cI";
        objectArray[18] = "[\u0003jlGPG\u0019h0]DW\u001a#!ZWQ_n-XHU\u001filTWS\u0004`'[Q\u001a\"y0\\KS2l2APF\u0014";
        objectArray[19] = "y\u000b\u001b'L*e\u0011\u0019{V>u\u0012RjR6s\u0017\b'_/\u007fW\t`\u0010(\u007f\u0017\u0018fIqA\u0010\u0012mQ(U\u0016\u0012}[1b1\u001dgZ3s\u000b>hM:";
        objectArray[20] = Float.TYPE;
        ColorSetting.listOfString_2[20] = "java/lang/Float";
        objectArray[21] = "C\u0004\u001d\u001b#;H\u000b\fTC\"D\u0007\u000e\b";
        objectArray[22] = "@\u0015\u001c\u00127eK\u001a\r]Pg^\u0011\r\u0016k";
        objectArray[23] = "\u001c7\u0017s\u001bn\u00178\u0006<wm\u0019:\u0004s[";
        objectArray[24] = "aZ\u0012}eQ\u007fR\b2-QeX\u0010u$J%y\u000bs'AjU7i;TgR\u0001n";
        objectArray[25] = "\u000f\u0003\u001b \u0013~\u0011\u000b\u0001o[~\u000b\u0001\u0019(ReK!\u0002/N~\b\u0007\u001f";
        objectArray[26] = "F3&[$\u0002\u001a01 (\u001e]\u0001*D:\u001e!c~\u001bxO[<-\u0019!s";
        objectArray[27] = "\n?i\u007f[8V<~\u0004W$\u0011\u0019hyUI\u0016\"6:]&\u0014l0\u0004";
        objectArray[28] = "[\\ma\rS[CcvdS\u000eEyf/L\u0003Xx\u000bYAWU;h[\u0012\u000bZ\u00027Y\u0010X\u0003xh\n\u0012\u0001?";
        objectArray[29] = "\u000f6b\u001c%_@vq\t\u0015\t]w@\u001ct\u0000Zle>r\u0002Wq\u001a\u0012y\u0003KhkNz\u00140pkO+\u0003_r%I\u0015\u001dA1$\u0010z\u001f\u000f7\u001a";
        objectArray[30] = "sw=1X> s'9 xtj %gh\u001du,r\u001ecrwbt hdn$0\u0018;`t,H";
        objectArray[31] = "0C\u0004\u00011\tl@\u0013z=\u0015+f\u0005\u00022\u0011WT\u0010@l\u001d8V^FR";
        objectArray[32] = "bPSc^m4FW`<_Fb~PxO\u000bEKiRqu\u0013]mQ";
        objectArray[33] = "/s<\u000b wsp+p\u0263\u0006x}&J<i2sfN";
        objectArray[34] = "tH2NCq!X1\u0014}ps[ET?dyAKE\u001fru[\fD\u0010ra\u001ft^@$n'";
        objectArray[35] = "\u001eZ_\u0012t\u0002BYHil\u001e\u0005mZ\u000ej\u0017\u0015mW\u0013v\u001a\u001dWH\u0004\u0017C\u001bI\u0000\u0016x\t\u0015\t\u0004ip\u001f\u001cMY\u0018,\u001c\u000b6";
        objectArray[36] = "V[\u001fm<\u001b\nX\b\u0016>\u0011xS\u0002v6#US\u001di2\u00061\u0007\u0018ie\u0015^M\u0016)aj";
        objectArray[37] = "\u001fB\u0004^HMCA\u0013%\u03a5<HL\u001e\u001fTS\u0002B^\u001b";
        objectArray[38] = "iQ!qB%iN/f+!/[(`S4/_(pZ].Ct%N2,\rr\u001bP,o\f+tRbi25j\u0011c0]7$\u0017]";
        objectArray[39] = "`K-|{|`\u0017*(\u0014*\u000b\u0012'\"~?h\u0010t~q\u00066E}x-e4\u0016!w\u0014";
        objectArray[40] = "2jhr\"hd|lq@p2sa\u001c}|k|5\u007f\u007f/7s\f";
        objectArray[41] = "cekD18n5j\u0012\u000e*\u000f21Ed?l0b\u0019k\u00062ek\u001f7e067\u0010\u000e";
        objectArray[42] = "%\u0012\u0017\u0004\u0018Zy\u0011\u0000\u007f\u0003B8\u0005\u001f!\u0012O?\u0013rB\u0011\u001b(G\u0011@BG'~B\u001d\u0004\u0011=\u0011\b\u0013D\u0015BBODD\u00178\u001d\u001cF\u001d+";
        objectArray[43] = "\n#M\\\u0012\u000b\u0010s\u001bS*\u001a\r\"xYM\u000b\f4\\R*N\u000b~J\u001aILX\"E#DK\u0003>M\u0018H\u0002\u0004- \u0018@\b\u0005pZD\u0017L^N";
        objectArray[44] = "hc2Ewh4`%>\u053d\u00192egT-z06;[\u0014\"et3\u0000n~20h>";
        objectArray[45] = " -\u00154\u001b\u001ev-\r<\"\u000f&'\b:e\u001fOs\u0017(\u0018\u000e 9\u0019h\u001cq -\u00154\u001b\u001ev-\r<\"";
        objectArray[46] = "\u000fkoPb\u001e@+|ER_J7rP(V{1s^('W:rB1V\u000b9e9";
        objectArray[47] = "&^vF]\u0019y\rt\u001fa9U)1\u001e!8Pc6\b[]\u007f\f4F]ca\u0012wG\u0004\fc\\qy\u001a\u0012 ](\u0016\u0018\\&c$G[\u0004e\u001a<\u0018\u001f\u0003\u001a\nsC\u0006\u001cc\u0012,\u0007\u0001c";
        objectArray[48] = "ho*n%i=\u007f)4\u001bfyBoh}@hbydg\u00072bk5dhxl+1\u001b";
        objectArray[49] = "\"W+7\r\u00008\u0007}85\u0011%V\u001e2R\u0000$@:95E#\n,qVGpV#H\b\u0012yP\u007f+\nA%_Fs_\u0003-\u0004</\bGv:";
        objectArray[50] = "Qy=/LT\u000e*?vpA\u00008Ij\u001dC\u000bD}aJ\u0010\b+\u007f/L.";
        objectArray[51] = "\u0018\u001cgS.!D\u001fp(6=\u0003<oS&*\u001e\b~I*6\u007fMh\u0018'i\u001cO;D(P\u0018\u001cgS.!D\u001fp(";
        objectArray[52] = "v+MH1Q*(Z3)Mm\u0007I_>MwG\u0018Q-\u001an(R_m\u001e\u0011 DV)C`|GAR";
        objectArray[53] = "G-n]#:\u0012=m\u0007\u001d;@>\u0019GF(W#6S\u001diGr:\u0005~k\u0014.5<";
        objectArray[54] = "\u0001\u000eh\u000eJ7]\r\u007fuN -\u0002d\u0013F+f\\d\u0007\u0011&\u001f\u000bq\u000b\u0012F\u0001\u000eh\u000eJ7]\r\u007fu";
        objectArray[55] = "VG6\u0015%B\nD!n\u02c83\u0001I,T9\\KGlP";
        objectArray[56] = "Y`\rx\u0012\t\u0005c\u001a\u0003\u0010\u0003de\te\u001b\u001fA\fXa\u000eBAc\u0012oNF>";
        objectArray[57] = "\u0004Wq*mQ[\u0004ssQDU\u0016\u0010x=+C\u001bp+4DAUv\u0015";
        objectArray[58] = "\u0013\u001f/BP]O\u001c89HA\b-+BRF\u0015\u0017+EB,\u001b\u000fuF\f\u0013\u0019\u000fpB3K\u0018\u00161ZB\u0017\u001b\u0001J";
        objectArray[59] = "]2o$XS\u0007oee5E\nklcN.R2sp\u0005\u0017\u001dr`e5";
        objectArray[60] = "\u0016Z\u0011h]\u0010I\t\u00131a\u0005G\u001bc3\u0019\nCgQ&[TO\bSh]j";
        objectArray[61] = "NTFu\u0011k\u0012WQ\u000e\u001dwUwYc\u001f|)CR4L\u007fFA\u001c2r";
        objectArray[62] = "\u0011F.k7IME9\u0010\u04dd8\r[q.1W\u000f\u0015w";
        objectArray[63] = "\".AAf ~-V:d*\u0019\"I_h\n4$O:53:x[U\u007f=z|$";
        objectArray[64] = ",q\u007fk&$prh\u0010\"3\u0000}sv*8K}g 'l9mus*U,q\u007fk&$prh\u0010";
        objectArray[65] = "lEy\u0013Tg0Fnh\u0472\u0016;KcRHyqE#V";
        objectArray[66] = "GOAV<\u0011\u0018\u001cC\u000f\u0000\u0004\u0016\u000e0\r}\u0006{\t\u000bS>\u000e\u0014\u000bEU\u0000";
        objectArray[67] = "!Es`z\u0015}Fd\u001b\u0410dvKi!f\u000b<E)%";
        objectArray[68] = "~II\f-u\"J^w5ielH\u000f.m\u0019^]Mpav\\\u0013KN?s^HI4c$\u001a\u0013w";
        objectArray[69] = "\u0017\"5p\b\\K!\"\u000b\u02f9-M$`aRNOw<nk";
        objectArray[70] = "M^\n\u0011\f\u0016\u0006\bJAe\u0002\u0019Mi\u0019\u0001\u0004\u00191\r\t\u0019\u0015M\u0000\u0007M\bCt\n]\u000b\u0001G\u000eV\nOZy";
        objectArray[71] = "`zCA k?)A\u0018\u001c~1;8%VZ;#\u001f\u0004\u001c|3&\u0017\u001bl.'#\u0018~q~=(\u001d\u000e#j8'x\u0013sp3\"\bAgu<GDC'.`=\u001b\u0010%w\\";
        objectArray[72] = "N:9'\\g\u0011i;~`r\u001f{XW*\u001d\tv8&\u0005r\u000b8>\u0018";
        objectArray[73] = "^\f-1kq\u000b\u001c.kUpY\u001fZ+\u0014yHch!o!Q\fjoi\u001f";
        objectArray[74] = "[[Z'/{\rM^$M{[CC$\nk2\u001aTy'<Q\u0018\u0007%(\u0005[[Z'/{\rM^$M";
        objectArray[75] = "\u001cc\ftQ+\u00063Z{i<\u001ara6\u0003c\u001d7\u00024P?\u0012\u000e\u000bdW2I`^tThw";
        objectArray[76] = "I\u000e$;x=\u0015\r3@pL\u0013\u0007\"8auS\u0003||\u001bqK\u00019:\"1O_}@";
        objectArray[77] = "^\t-~H\t\r\r7v0MW0 wkMJ\u0011+h0JAJsb_H\u000fLM:Z\u0001ZI.8\t]Up";
        objectArray[78] = "\u00180=YG'D3*\"K;\u0003\u00061CB<\u0018#\u0007CX6826YI*\u007f')\u0018\u001a3\u0010%g\u001e$-\u000effGK/@`X";
        objectArray[79] = "i/\n<\u000b\u0003s\u007f\\33\u001bk9g~YKh{\u0004|\n\u0017gBW!LA}-\u001d/\fE\u0002";
        objectArray[80] = "7?Q\u0002\u000b\u001f7 _\u0015b\u001bq5X\u0013\u001a\u000eq1X\u0003\u0013g7a\u0005W^\u001dh2\u0007\u000eb\u001czf\u0000\r\r\u001e4`>T_\\4`D\u000b\f^m\\";
        objectArray[81] = "F\u0011d\u0002=5\u0013\u0001gX\u00034A\u0002\u0013\u0018I<K\u001a7\ne[\u001c\u001c%Y|4V\u0012e]\u0003";
        objectArray[82] = "u\u0001B \\\u0015)\u0002U[\u0230d{\u0011C5]\u001a-\u0007G6";
        objectArray[83] = "Z\u0019\u00126D;\u0006\u001a\u0005MH'A/\u001a!'1LOI(H3\u0002Iw";
        Object[] objectArray2 = objectArray;
        objectArray[84] = "\u0002\u0002\f\rj\u000b\u0018RZ\u0002R\u001a\u0005\u00039\b5\u000b\u0004\u0015\u001d\u0003RN\u0003_\u000bK1LP\u0003\u0004r=\u001d\t\fX\u001dk\u001d\u0011\u0004aI8\b\rQ\u001b\u0015oLVo";
    }

    private static Class calcClass_112(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorSetting.calcInt_118(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_336(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_337(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_338(long l, long l2) {
        int n = ColorSetting.calcInt_118(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting.calcClass_112(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting.calcClass_112(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting.calcField_336(clazz3, string2, clazz2)) != null) {
                    ColorSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting.calcField_337(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting.calcClass_112(278769705822794L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_336(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_337(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_338(long l, long l2) {
        int n = ColorSetting.calcInt_118(l, l2);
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
                clazz3 = ColorSetting.calcClass_112(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting.calcClass_112(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting.calcMethod_336(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting.calcClass_112(278769705822794L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting.calcMethod_337(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting.calcClass_112(278769705822794L, 0L);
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

    private static MethodHandle calcMethodHandle_112(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == 'X' || c == '\u00e4' || c == '\u00c8') {
                field = ColorSetting.calcField_338(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorSetting.calcMethod_338(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_134(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting.calcMethodHandle_112(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_137(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting.class, "calcObject_133", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ColorSetting.class, "calcObject_134", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

