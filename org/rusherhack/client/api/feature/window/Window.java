/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Window
extends ElementBase
implements IFeatureConfigurable,
Globals,
IDraggable,
IScrollable,
ITypeable,
ITickable,
IHideable,
IBindable,
JsonSerializable {
    private final double doubleValue;
    private final double doubleValue_1;
    private double doubleValue_2;
    private final String string;
    private final double doubleValue_3;
    private boolean boolValue;
    @Nullable
    private IGraphic iGraphic;
    private final double doubleValue_4;
    private boolean boolValue_1;
    private String string_1;
    private final List<Setting<?>> list;
    private String string_2;
    public double width;
    private boolean boolValue_2;
    private double doubleValue_5;
    public double height;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private double calcDouble(double d) {
        float f;
        long l = longValue ^ 0x13111963EFD6L;
        Setting[] settingArray = Window.getSettingArray_3();
        Window window = this;
        float f2 = f = RusherHackAPI.getWindowManager().getWindowHandler().getScale();
        float f3 = 0.0f;
        if (settingArray == null) {
            if (f2 <= f3) {
                return d;
            }
            f2 = Math.round(d * (double)f);
            f3 = f;
        }
        return f2 / f3;
    }

    public Window(String object, double d, double d2) {
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object)((String)object2, 100.0, 100.0, d, d2);
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0x7B0A86F5D295L;
        int n2 = n;
        Window window = this;
        window.getRootView().mouseReleased(d, d2, n2);
    }

    public void setDescription(String object) {
        long l = longValue ^ 0x2A3C31612FA8L;
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object).string_2 = object2;
    }

    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x589F6A72BC24L;
        return RusherHackAPI.getWindowManager().getWindowHandler().isElementHovered(this, d, d2);
    }

    public IRenderer2D getRenderer() {
        long l = longValue ^ 0x52F743E82AD0L;
        return RusherHackAPI.getWindowManager().getRenderer();
    }

    @Override
    public boolean reset() {
        long l = longValue ^ 0x3FD07563003L;
        Window window = this;
        window.setHidden(3 >> 2);
        window.setX(window.doubleValue);
        window.setY(window.doubleValue_3);
        window.width = window.doubleValue_1;
        window.height = window.doubleValue_4;
        return (2 ^ 3) != 0;
    }

    public void setDisplayName(String object) {
        long l = longValue ^ 0x3A4E38BCAC20L;
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object).string_1 = object2;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block20: {
            block21: {
                boolean bl2;
                block19: {
                    Object object2;
                    Setting[] settingArray;
                    long l;
                    block22: {
                        block23: {
                            l = longValue ^ 0x5D97960EBC60L;
                            settingArray = Window.getSettingArray_3();
                            Window window = object2;
                            object2 = object;
                            object = window;
                            bl = object2.isJsonObject();
                            if (settingArray != null) break block20;
                            if (!bl) break block21;
                            object2 = object2.getAsJsonObject();
                            bl2 = object2.has("x");
                            if (settingArray == null) {
                                if (bl2) {
                                    ((ElementBase)object).setX(object2.get("x").getAsDouble());
                                }
                                bl2 = object2.has("y");
                            }
                            if (settingArray == null) {
                                if (bl2) {
                                    ((ElementBase)object).setY(object2.get("y").getAsDouble());
                                }
                                long cfr_ignored_0 = 0x5E02277AEEC7CC2EL ^ l;
                                bl2 = object2.has("hidden");
                            }
                            if (settingArray == null) {
                                if (bl2) {
                                    long cfr_ignored_1 = 0x2D8C952C350ADD38L ^ l;
                                    ((Window)object).setHidden(object2.get("hidden").getAsBoolean());
                                }
                                long cfr_ignored_2 = 0x41C5C2E52297EC55L ^ l;
                                bl2 = object2.has("focused");
                            }
                            if (settingArray != null) break block22;
                            if (!bl2) break block23;
                            long cfr_ignored_3 = 0x6C1C0633CCF11535L ^ l;
                            boolean bl3 = object2.get("focused").getAsBoolean();
                            ((Window)object).setFocused(bl3);
                            bl2 = bl3;
                            if (settingArray != null) break block22;
                            if (bl2) {
                                RusherHackAPI.getWindowManager().moveToTop((Window)object);
                            }
                        }
                        long cfr_ignored_4 = 0x5EB2C1522789F33DL ^ l;
                        bl2 = object2.has("settings");
                    }
                    if (settingArray == null) {
                        if (bl2) {
                            long cfr_ignored_5 = 0x6B2F9508CA07ABFCL ^ l;
                            JsonArray jsonArray = object2.get("settings").getAsJsonArray();
                            object2 = jsonArray.iterator();
                            block0: while (true) {
                                Object object3 = object2;
                                while (object3.hasNext()) {
                                    JsonElement jsonElement = (JsonElement)object2.next();
                                    if (settingArray == null) {
                                        bl2 = jsonElement.isJsonObject();
                                        if (settingArray != null) break block19;
                                        if (!bl2) {
                                            object3 = object2;
                                            continue;
                                        }
                                        long cfr_ignored_6 = 0x61FC78B376473F83L ^ l;
                                        jsonElement = jsonArray.getAsJsonObject().get("name");
                                    }
                                    Object object4 = jsonElement.getAsString();
                                    Object object5 = object4 = object.getSetting((String)object4);
                                    if (settingArray == null) {
                                        if (object5 == null) continue block0;
                                        object5 = object4;
                                    }
                                    ((Setting)object5).deserialize((JsonElement)jsonArray);
                                    if (settingArray != null) break block0;
                                    continue block0;
                                }
                                break;
                            }
                        }
                        bl2 = true;
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x58D6A0462039L;
        return RusherHackAPI.getWindowManager().getFontRenderer();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x73773C733AE1L;
        Setting[] settingArray = Window.getSettingArray_3();
        int n2 = n;
        Window window = this;
        boolean bl = window.getRootView().mouseClicked(d, d2, n2);
        if (settingArray == null) {
            if (bl) {
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public boolean isFocused() {
        long l = longValue ^ 0x7973E6E6674EL;
        return this.boolValue;
    }

    @Override
    public void onKeybindEvent() {
        long l = longValue ^ 0x61B3E888B94CL;
        Window window = this;
        window.setHidden((3 ^ 3) != 0);
        RusherHackAPI.schedule(() -> {
            long l = longValue ^ 0x6B29C92DE1FEL;
            RusherHackAPI.getWindowManager().moveToTop(this);
        });
    }

    @Override
    public boolean charTyped(char c) {
        long l = longValue ^ 0x76BC4E9DE0F6L;
        char c2 = c;
        Window window = this;
        return window.getRootView().charTyped(c2);
    }

    @Override
    public String getBindReference() {
        long l = longValue ^ 0x36DA2FA90B28L;
        long cfr_ignored_0 = 0x53DC8E00852C9799L ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 ^ 3] = this.getName().toLowerCase().replace(" ", "_");
        return String.format("feature_window_%s", objectArray);
    }

    public void onClose() {
        long l = longValue ^ 0x69D4EC158E41L;
        this.setHidden((4 ^ 5) != 0);
    }

    public void setFocused(boolean bl) {
        block3: {
            Window window;
            block2: {
                Window window2;
                long l = longValue ^ 0x5C9461DEE035L;
                Setting[] settingArray = Window.getSettingArray_3();
                boolean bl2 = bl;
                window = window2 = this;
                if (settingArray != null) break block2;
                window.boolValue = bl2;
                if (window.boolValue) break block3;
                window = window2;
            }
            window.getRootView().unfocus();
        }
    }

    public abstract WindowView getRootView();

    @Override
    public void mouseMoved(double d, double d2) {
        block0: {
            long l = longValue ^ 0x416556F104L;
            if (!this.isDragging()) break block0;
            Window window = this;
            Window window2 = this;
            window.setX(window2.calcDouble(d - window2.doubleValue_5));
            window.setY(window.calcDouble(d2 - this.doubleValue_2));
        }
    }

    @Override
    public String getReferenceKey() {
        long l = longValue ^ 0x69DB351C6F45L;
        long cfr_ignored_0 = 0x4E170D756E57D995L ^ l;
        return "feature.window." + IFeatureConfigurable.super.getReferenceKey();
    }

    @Override
    public List<Setting<?>> getSettings() {
        long l = longValue ^ 0x75CAD573CC0BL;
        return this.list;
    }

    public Window(String object, double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x16DE4DD215FDL;
        Window window = object2;
        Object object2 = object;
        object = window;
        Setting[] settingArray = Window.getSettingArray_3();
        Object object3 = object;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        Object object7 = object;
        Object object8 = object2;
        Object object9 = object;
        ((ElementBase)object)();
        ((Window)object).iGraphic = null;
        Object object10 = object;
        ((Window)object).list = new ArrayList();
        ((Window)object9).boolValue_1 = 3 ^ 3;
        ((Window)object9).boolValue_2 = 3 ^ 3;
        ((Window)object).string = ((String)object8).toLowerCase().replace(" ", "_");
        ((Window)object7).string_1 = object8;
        ((Window)object7).string_2 = "";
        ((Window)object6).width = d3;
        ((Window)object6).height = d4;
        ((ElementBase)object5).setX(d);
        ((ElementBase)object5).setY(d2);
        ((Window)object4).doubleValue = d;
        ((Window)object4).doubleValue_3 = d2;
        ((Window)object3).doubleValue_1 = d3;
        ((Window)object3).doubleValue_4 = d4;
        Setting[] settingArray2 = settingArray;
        RusherHackAPI.getBindManager().register((IBindable)object);
        if (settingArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @Override
    public JsonElement serialize() {
        long l = longValue ^ 0x3DDC29D5770FL;
        Window window = window2;
        Window window2 = new JsonObject();
        Setting[] settingArray = Window.getSettingArray_3();
        Window window3 = window2;
        long cfr_ignored_0 = 0x440B9668BB1BBAAAL ^ l;
        long cfr_ignored_1 = 0x6DB7B42A669ABF1EL ^ l;
        Window window4 = window2;
        long cfr_ignored_2 = 0x1C958C4CB967AAF5L ^ l;
        window4.addProperty("name", window.getName());
        window4.addProperty(Animation.calcString_1176("\nt\u0006y\u0007s"), window.isHidden());
        window3.addProperty(PlayerMessage.calcString_112("'\u0007\"\u001d2\r%"), window.isFocused());
        window3.addProperty(Animation.calcString_1176("e"), window.getX());
        Window window5 = window;
        window3.addProperty(PlayerMessage.calcString_112("8"), window5.getY());
        if (!window5.list.isEmpty()) {
            JsonArray jsonArray = new JsonArray();
            Iterator<Setting<?>> iterator = window.list.iterator();
            block0: while (true) {
                boolean bl = iterator.hasNext();
                while (bl) {
                    Setting<?> setting = iterator.next();
                    bl = setting.shouldSerialize(3 >> 2);
                    if (settingArray != null) continue;
                    if (!bl) continue block0;
                    jsonArray.add(setting.serialize());
                    if (settingArray != null) break block0;
                    continue block0;
                }
                break;
            }
            long cfr_ignored_3 = 0x20E4BB590FA72AEFL ^ l;
            window2.add("settings", (JsonElement)jsonArray);
        }
        return window2;
    }

    public AbstractCommand createCommand() {
        return new ToggleableFeatureCommand(this);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x2E8106D4C8B4L;
        int n4 = n3;
        Window window = this;
        return window.getRootView().keyTyped(n, n2, n4);
    }

    @Override
    public String getDescription() {
        long l = longValue ^ 0x39C559683597L;
        return this.string_2;
    }

    @Override
    public double getHeight() {
        long l = longValue ^ 0x6A78A0B722D5L;
        return this.height;
    }

    @Nullable
    public IGraphic getIcon() {
        long l = longValue ^ 0x51C2D4AE5775L;
        return this.iGraphic;
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x7436DCEB973FL;
        return this.width;
    }

    public void setIcon(IGraphic object) {
        long l = longValue ^ 0x4D53CFF1FB6BL;
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object).iGraphic = object2;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x1A16BACD7EA9L;
        return this.string;
    }

    @Override
    public boolean isDragging() {
        long l = longValue ^ 0x64F56A07973AL;
        return this.boolValue_2;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        long l = longValue ^ 0x60EF56732AFEL;
        this.getRootView().mouseScrolled(d, d2, d3);
        return 3 >> 2;
    }

    public void setHidden(boolean bl) {
        long l = longValue ^ 0x1A820A5573CAL;
        boolean bl2 = bl;
        Window window = this;
        window.boolValue_1 = bl2;
    }

    @Override
    public void tick() {
        long l = longValue ^ 0x2A301C8FE367L;
        this.getRootView().tick();
    }

    @Override
    public boolean isHidden() {
        long l = longValue ^ 0x1035BD44DAAEL;
        return this.boolValue_1;
    }

    public boolean renderIcon(double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x4EF6F80E57EFL;
        if (this.iGraphic != null) {
            this.getRenderer().drawGraphicRectangle(this.iGraphic, d, d2, d3, d4);
            return (4 ^ 5) != 0;
        }
        return false;
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x6698AED718E9L;
        return this.string_1;
    }

    public void setDragging(boolean bl, double d, double d2) {
        Window window;
        long l = longValue ^ 0x1794705C69D4L;
        boolean bl2 = bl;
        Window window2 = window = this;
        window.boolValue_2 = bl2;
        window2.doubleValue_5 = d;
        window2.doubleValue_2 = d2;
    }

    public static void setSettingArray_3(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_3() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Window.longValue = VectorUtil.calcUtil3_2(8771458205664981554L, 2008013812569684657L, MethodHandles.lookup().lookupClass()).calcLong_10(5015912392603L);
                var9 = Window.longValue ^ 118234496220956L;
                Window.listOfObject = new Object[124];
                Window.listOfString_2 = new String[124];
                Window.doVoid_94();
                Window.map = new HashMap<K, V>(13);
                Window.setSettingArray_3(null);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[13];
                var5_4 = 0;
                var4_5 = "\u0093:\u00ba:\u00c3,d'$A%\u00ec\u00fdb\u001fb\u0010\u009a;zrK\u00f3\u00dd\u00cd\u00c5Y\u00bb\u00a7w\u00c1\u00bf\b\u0018\u00ed\u00d6\t\u0084\u00d1\u008e]U8=v\u00e3\u00d9\u00ec]<\u00d23?\u00a5\u00d8\u008d\u00f0\u00d5\u00187\u00e7|\u0081\u00f3\u00f2N\u00a3A\u00f5\u00f3\u00ba\u0086<\u0094|\u008c\u00e0\u00d9G&u\u009cF\u0010U\u00e3w\u00be\u00baD\u00bdXh\u00bf{\u009f4\u0084\u00d1\u00d0\u0010%\u00d3>\u00f4\u00a1\u000f\u00b6\u00a0\u001c%\u0090&\u00fbV\u00a9\u00130\u00a8I\fMK\u00b5\u00c7{\u00eb\u00ce\u00b0\u00c8Y\u0091\u007fVY\u001f\u0096z\u00d7\"\u00e6-M\r\u0016\u0017\u00b7\u00d3\u000b\u00e4\u001b~M\u00c1\u00a3\u00ac\u00deN\u0098\u00c1\u009b\u00ee4\u00f0\u0086\u0089\u0010\u00c6tL\u00ab\u00f5\u00b664\u0090\u001an\u00a8\u00e13!M\u0010\u00a1\u00a0f\u00d8C\u00a3#\u0083\u00b7%qp\u00ab\u0005Pg\u0010=\u008b\u00c6\u00efJ8\u00d0\u0002m\u00cf\u0086\u0002\u00e4\u00a4\u00efn \b[\u00e6\u0003\u0014\u0088l2\u0003\u00d7\u00b8\u00f3\u00e2\u00b8*\u00fb^\u0005\u0088G\n\u0004\u00ef\u00c8\u0002\u00f1z\u008e\u00ba\u0011\u00db\u00fd";
                var6_6 = "\u0093:\u00ba:\u00c3,d'$A%\u00ec\u00fdb\u001fb\u0010\u009a;zrK\u00f3\u00dd\u00cd\u00c5Y\u00bb\u00a7w\u00c1\u00bf\b\u0018\u00ed\u00d6\t\u0084\u00d1\u008e]U8=v\u00e3\u00d9\u00ec]<\u00d23?\u00a5\u00d8\u008d\u00f0\u00d5\u00187\u00e7|\u0081\u00f3\u00f2N\u00a3A\u00f5\u00f3\u00ba\u0086<\u0094|\u008c\u00e0\u00d9G&u\u009cF\u0010U\u00e3w\u00be\u00baD\u00bdXh\u00bf{\u009f4\u0084\u00d1\u00d0\u0010%\u00d3>\u00f4\u00a1\u000f\u00b6\u00a0\u001c%\u0090&\u00fbV\u00a9\u00130\u00a8I\fMK\u00b5\u00c7{\u00eb\u00ce\u00b0\u00c8Y\u0091\u007fVY\u001f\u0096z\u00d7\"\u00e6-M\r\u0016\u0017\u00b7\u00d3\u000b\u00e4\u001b~M\u00c1\u00a3\u00ac\u00deN\u0098\u00c1\u009b\u00ee4\u00f0\u0086\u0089\u0010\u00c6tL\u00ab\u00f5\u00b664\u0090\u001an\u00a8\u00e13!M\u0010\u00a1\u00a0f\u00d8C\u00a3#\u0083\u00b7%qp\u00ab\u0005Pg\u0010=\u008b\u00c6\u00efJ8\u00d0\u0002m\u00cf\u0086\u0002\u00e4\u00a4\u00efn \b[\u00e6\u0003\u0014\u0088l2\u0003\u00d7\u00b8\u00f3\u00e2\u00b8*\u00fb^\u0005\u0088G\n\u0004\u00ef\u00c8\u0002\u00f1z\u008e\u00ba\u0011\u00db\u00fd".length();
                var3_7 = 16;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = Window.calcString_48(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00b6\nr\u00bbz\u008a\u00ebH\u00ac\u008a\u00f0\u00ed\u009b \u009a\u00a8\u0018\u00e4\u0014\u00a9\u00d6\u00cc\u009b\u0010\u0010\u009euI\u00c3\u00c4M\u00f2\u00b8\u00ea\u0083{q\u0088:\u0019*";
                    var6_6 = "\u00b6\nr\u00bbz\u008a\u00ebH\u00ac\u008a\u00f0\u00ed\u009b \u009a\u00a8\u0018\u00e4\u0014\u00a9\u00d6\u00cc\u009b\u0010\u0010\u009euI\u00c3\u00c4M\u00f2\u00b8\u00ea\u0083{q\u0088:\u0019*".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = Window.calcString_48(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        Window.listOfString = var7_3;
        Window.listOfString_1 = new String[13];
        Window.listOfString[0] = "X8\u00d4\u00fe\n0\u008f\u00d4";
        Window.listOfString[3] = "\u00f2m|_\u00d9\u0092&g\u00c9LD\u00e7Gf\u0096\u00a3";
        Window.listOfString[5] = "\u00f3\u00d0\u00a0\u00b0\u00d31\u00ac\u00c3";
        Window.listOfString[8] = "\u00a5\u00aeg=\u00fc\u0088\u00ae_";
        Window.listOfString[9] = "\u00a2\u00bed\n\u007f6-\u00cb";
        Window.listOfString_2[1] = "java/lang/Boolean";
        Window.listOfString_2[2] = "java/lang/Void";
        Window.listOfString_2[5] = "java/lang/Character";
        Window.listOfString_2[15] = "java/lang/Double";
        Window.listOfString_2[33] = "java/lang/Integer";
        Window.listOfString_2[35] = "java/lang/Float";
        Window.listOfString_2[37] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_41(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_48(byte[] byArray) {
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

    private static String calcString_49(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B55;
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
            Window.listOfString_1[n2] = Window.calcString_48(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_111(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Window.calcString_49(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_114(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_100(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 9;
            case 2 -> 43;
            case 3 -> 38;
            case 4 -> 16;
            case 5 -> 50;
            case 6 -> 28;
            case 7 -> 24;
            case 8 -> 15;
            case 9 -> 19;
            case 10 -> 55;
            case 11 -> 13;
            case 12 -> 46;
            case 13 -> 59;
            case 14 -> 33;
            case 15 -> 45;
            case 16 -> 48;
            case 17 -> 56;
            case 18 -> 1;
            case 19 -> 14;
            case 20 -> 29;
            case 21 -> 26;
            case 22 -> 12;
            case 23 -> 32;
            case 24 -> 30;
            case 25 -> 57;
            case 26 -> 51;
            case 27 -> 52;
            case 28 -> 4;
            case 29 -> 34;
            case 30 -> 49;
            case 31 -> 20;
            case 32 -> 61;
            case 33 -> 54;
            case 34 -> 62;
            case 35 -> 23;
            case 36 -> 25;
            case 37 -> 17;
            case 38 -> 22;
            case 39 -> 11;
            case 40 -> 10;
            case 41 -> 36;
            case 42 -> 2;
            case 43 -> 47;
            case 44 -> 58;
            case 45 -> 53;
            case 46 -> 6;
            case 47 -> 0;
            case 48 -> 31;
            case 49 -> 41;
            case 50 -> 18;
            case 51 -> 35;
            case 52 -> 8;
            case 53 -> 5;
            case 54 -> 3;
            case 55 -> 7;
            case 56 -> 21;
            case 57 -> 42;
            case 58 -> 27;
            case 59 -> 40;
            case 60 -> 37;
            case 61 -> 44;
            case 62 -> 60;
            default -> 63;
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
        Window.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_94() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "P!\u001cl9-L;\u001e0#9\\8U!'1Z=\u000fl*(V}\u001d'*,J!\u001el<1Q7\u00145e\u000fV=\u001f-<";
        objectArray[1] = Boolean.TYPE;
        Window.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        Window.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\rc_E'-\u0001k^\u000en%\u001dc\\E\n1\u0001bw\u0007%/\u000bbF";
        objectArray[4] = "ng\u001a&MKr}\u0018zW_b~SkSWd{\t&^Nh;\ba\u0011Ih{\u0019gH\u0010w|\u0018\u007f\u0011ih{\u0019gHhhp\n";
        objectArray[5] = Character.TYPE;
        Window.listOfString_2[5] = "java/lang/Character";
        objectArray[6] = "%tOx*\u001d9nM$0\t)m\u000654\u0001/h\\x9\u0018#(Z36\f/t\u00061*\t:nA5v!\rtI&0\u0001)";
        objectArray[7] = "#*W\u0015}w(%FZ\u0000o;\"O\u0013";
        objectArray[8] = "!h\u001ax C\bQ\u0006b\"\u001f\u0012E\u0016ai\u000e\u0015V\u0010$4\b\u000eP\u001cd C)A\u0001~.\u0003\u001d\u001f";
        objectArray[9] = "!L?\n+m=V=V1y-UvG6j+\u0010+A-l'P?\n\n}:J1J>";
        objectArray[10] = "?\u007f2i>\u00193w3\"w\u0011/\u007f1i\u0013\u00053~\u0010%3\u0013?d";
        objectArray[11] = "OAS\u0000::DNBOZ#HB@\u0013";
        objectArray[12] = "7\u001d)1\r7+\u0007+m\u0017#;\u0004`|\u00100=A/q\u0016/9\u001b'p\u0011l\u0019\u0001'r\u001e61\u0000 ";
        objectArray[13] = "g|-e<lyt7*^p~i";
        objectArray[14] = "\u0006\u0005\u0000`\"G\r\n\u0011/HD\u0019\u0006\u001ad";
        objectArray[15] = Double.TYPE;
        Window.listOfString_2[15] = "java/lang/Double";
        objectArray[16] = "\tM?(]M\u0005E>c\u0014E\u0019M<(pQ\u0005L\u0013tHC\u0013";
        objectArray[17] = "\u0004m\u001c\u000fY\u0018\u000fb\r@5\u001b\u0001`\u000f\u000f\u0019";
        objectArray[18] = "D\u000e\u001f0\u00076X\u0014\u001dl\u001d\"H\u0017V}\u0019*N\u0012\f0\u00143BR\rj\u001c/XR\u0017|\u001f&H\b\u000b0%/J\u0005\u001dl8&X\u000f\u0019y\u0010";
        objectArray[19] = "\u0004}\u001dsU\"\u001au\u0007<2#\u000bn\nf\u0014%";
        objectArray[20] = "]\u001cA8\u0003\\V\u0013PwbR]\u0018T-";
        objectArray[21] = "\u0015qOXjN\tkM\u0004pZ\u0019h\u0006\u0015tR\u001fm\\XyK\u0013-]\u001f6~\u0016fE\u0013vO8b[\u0013";
        objectArray[22] = "_\u001b\u0017uL\u0002C\u0001\u0015)V\u0016S\u0002^8R\u001eU\u0007\u0004u_\u0007YG\".M\u001fU\u001b8:]\u001cq99";
        objectArray[23] = "\u0010+]NC<\u001b$L\u0001?%\u0014$JM\u00015";
        objectArray[24] = "8E>d d$_<8:p4\\w)>x2Y-d3a>\u0019*3!e2Zw\u0003\u0005x9S6=\u001fp9V>/ ";
        objectArray[25] = "nFP\u001fQ\u0000r\\RCK\u0014b_\u0019RO\u001cdZC\u001fB\u0005h\u001aUXM\u0011/}uXM\u0011LUYPD\u0010s";
        objectArray[26] = "\u0006{34:\u001a\u001aa1h \u000e\nbzy'\u001d\f'6s&\u000bG@\u0016s&\u000b\bk8\u007f";
        objectArray[27] = "G=\f[]NL2\u001d\u00140JL.)_\u0002WH2\u0019_";
        objectArray[28] = "\u0016'\u001fH.\u0002\u0016'\b\u0014\"\r\fl\b\n\"\u0018\u000b\u001dZSr";
        objectArray[29] = "\u0004\u0002P~I]\u0018\u0018R\"SI\b\u001b\u00193WA\u000e\u001eC~ZX\u0002^E5UL\u000e\u0002\u00196TF\u001f^~\u0016TF\u001f\"R>_M\u0019\u0015E";
        objectArray[30] = "G{3<y|[a1`chKbzqg`Mg <jyA'&wemM{z[YlFm1`n{\u001aM";
        objectArray[31] = "r\\\u0016PbDnF\u0014\fxP~E_\u001d|Xx@\u0005PqAt\u0000\u0004\u0017>Ft@\u0015\u0011g\u001fJG\u001f\u001a\u007fFUO\u001f\u001a|Tol\u0010\ru";
        objectArray[32] = "@0g8V!i\t{\"T}s\u001dk!\u001flt\u000emdBjo\ba$V!H\u0019|>Xa|G";
        objectArray[33] = Integer.TYPE;
        Window.listOfString_2[33] = "java/lang/Integer";
        objectArray[34] = " 1}\u000f\r#<+\u007fS\u00177,(4B\u0013?*-n\u000f\u001e&&moHQ\u0013#&wD\u0011\"\u0007\"tE\u00133=\u0001{R\u001a";
        objectArray[35] = Float.TYPE;
        Window.listOfString_2[35] = "java/lang/Float";
        objectArray[36] = "|:$CTiw55\f7db3";
        objectArray[37] = Long.TYPE;
        Window.listOfString_2[37] = "java/lang/Long";
        objectArray[38] = "Mg:\u0004X}8G1\u000bI2YI:\u0000Mh-";
        objectArray[39] = "\u001e09I<V\u0002*;\u0015&B\u0012)p\u0004!Q\u0014l8\u0002/W\u00040;I\u0007e\u0014#*\u0012<F2-0\u0001'D\u00040?\u0005\"F";
        objectArray[40] = "q4\u001b>\u0014y+=Humq|0E~\u0011fk_E<U6x0E5\u0007t\u0011fY=\u000e;qo\u001dd\u0011\u000b";
        objectArray[41] = "RQ)\u000eZ^O\u000bzw\u0402n\u0005\u0006pI\\\u0012\r\u0015f\u0010";
        objectArray[42] = "['gyUXU&g?lO[rdn+_2\u007fbi\u000bO^-\u007fi\\1['gyUXU&g?l";
        objectArray[43] = "\u000b\u0005\u0016CU)\u0007\u000f\u000b\u0000*\u007f\b\u001e-\\L| \u000b\u0001TE}\u001fb\u0007V\u0015+\u001c\u0010]_F`e";
        objectArray[44] = "sl2:+Ln6aC/\u001dy(mC9\u0007\u007f3s/k\u001a\u007fd";
        objectArray[45] = "@\u0013\u00139\u000f[X@\u0018&t\fF\u0015#{\u0014XS\u0012_p\u001f\u0002Ay\u001a<L\u0006\u001a\u0019\u0013x\u0015\u0019*";
        objectArray[46] = "NVy'%PH](lE\u0015\u0012I!=8\u0013t\u001e;n&X\u0014\u0017\u007f79h";
        objectArray[47] = "?jZ\u001ebM\"0\tgx\u0006\u00175\u000e\u001ab\u00105R\\\u000b%\u0013`+]\u000b%BY";
        objectArray[48] = "@9Sz|+]c\u0000\u0003\u0261\u001bOz\u0006dyw\u001dg\u00063";
        objectArray[49] = "fR8s+\u0000{\bk\n\u045c0i\u0011mm.\\;\fm:";
        objectArray[50] = "2`\u0013 \na<*\rw:?^gE/Ex/8C7S\u0013cb\u00194Qb<d\u0001\":";
        objectArray[51] = "]XDEID@\u0002\u0017<]\u0019G:\u001c[N*Z\r\u0004<\b\u0005\u0004\u0011\u001b\u0004\u000e\u000eUZ{";
        objectArray[52] = "Dd\u001dM\u001c\u0005Ag^\u0016v\u0014Fez\u001f\u0010\u0017FcM\bv\u001f\u001bt\\\u001e\b\u0011\u0011i\u001fr";
        objectArray[53] = "PmyD`)[f#V\u000b:\u0007q\rFI.\rk\u0003Wi8\u0001qD\u00023+\u000fb=R:lR\r";
        objectArray[54] = "V6EUt;\u0006?\u0002\b\u001b+\u0005b;\r#&\u0016eJR%>\u0000\u000e\u0001P&;\u0002r\n[|)i7F\bxr\t>\u0002QgB";
        objectArray[55] = "z\u000e\u0016Qw\u0012r\u001d\u0000\b\n\u000f7\f\n\u0006v\t1a\u001c\u000ed\u001es\u0003\r\u001fi\u0005K";
        objectArray[56] = "\u001f>`oZO\u0002d3\u0016@\u00049g3zL\u0019y?3*OF\u0000>3*\u001e\u007f";
        objectArray[57] = "ntd#R\u001a`-xc8\u018fP-k.VR),k.\u0007kii?q\b\u000b`-fn8";
        objectArray[58] = "\u001c\u000fB(z{\u0001U\u0011Q\u053cKG\u000f\u0019.j:\u0018\t\u00018";
        objectArray[59] = ".p\u0004dS53*W\u001d\u0466\u0005up_bCt*vGt";
        objectArray[60] = "|m5v5(zfd=Us+mVv-}*\u001cow$i&-wf>}Fyzv,pwakl8\u0010#l{~5!;}ajU)* d>,(* 5\u0007";
        objectArray[61] = "@\u000b7<;jNR+|Q\u051a~R81?\"\u0007S81n\u001b";
        objectArray[62] = "\u001f~{\\AyOw<\u0001.iL*]CIxM<yH.=\u0018\"zR_b\u001e:l9\u001e:Zxh]\u0015p\u0010\u007f\u0005\u0000S8Cve\t\u0017a\\F";
        objectArray[63] = "+}I\u0010\u0004o*eF\u0004n>\u001b \u0013\u001f\u0011yj\u007f\u0015\u0007\u0007\u0012&%O\u0004\u0005cy#W\u0012n";
        objectArray[64] = "JR)Y\u001flO\u0007=X/a@\u0014\rLFj@h1^\u0011rP\u0018(\u001bW5-";
        objectArray[65] = "u9u\u0011R\u000b!!*\u000bo\u0016v,8\u0017(\u0006\u001fq)F\u0001Qfp)FPhu9u\u0011R\u000b!!*\u000bo";
        objectArray[66] = "`L>=\u007f\u007ffGov\u001f\"=@z!E*>Ph7r+ZTz&x96\u0006g&/G3Fk+a+a[k|\u001f\"*Lx,.:;VlL&:b^1,/~;A\u0001";
        objectArray[67] = "\u0013#=\\';C*z\u0001H+@w\u001bC/:Aa?HH\u007f\u0014\u007f<R9 \u0012g*9uzHd(H*|PrC\u00005zO+#\tq#P\u001b";
        objectArray[68] = "?2 W!:`48AJ7eN#W'1Ic?EJv:n;C;)<v-(";
        objectArray[69] = "HHoYk\u0000MK,\u0002\u0001\u0011JI\u001c\u0001g\u0002}X4\nl\u0004JOR\u0005c\u0014AG(\u0005?\fI5";
        objectArray[70] = "\u0019bBV{\u001e\u0012i\u0018D\u0010\u0003X@\u0004Hv%I`\u0012Dlb\u001anCA)\u001b\u001bnC\u0010\u0010";
        objectArray[71] = "{w\u0001Y3;p|[KX(,ku[\u001a<&quZ\".0\u0017VJh?:)N\u0019c A";
        objectArray[72] = "\u00044Cl-[\u0007u\u001dj\u001cD\u00044\"\u0010uD\u0003/\r|'Y\u0003xs)a\u0007\nx\u0013 %^\u0015H";
        objectArray[73] = "\u0007*&<[\u0019\rhqg>\u0003\u0019[|n[\u000f\u0004jXd@\u000f\u0018{t\u0003XZ]oc3E\u0000\u000e\u0016qxT\u0005\u001cz#eTRb\u007fciY\u001c\u000e-~i\u000eb[z$m\u0007\u001bZz$<>";
        objectArray[74] = "V|\u0000\u0012^|S\u007fCI4mT}bLRn^~}DRn]lG-Q>\u0007>XV[|Pe=";
        objectArray[75] = "[\u0014H(\u0012\u001aUMThx\u0007\b\u000fFc\u0019\u0002\u0001\u0015YtxQ\u0005IRr\u0004Z\u000e\u0013@\u0019A\u0007Y\u001a\u0012`@\u0007YK+";
        objectArray[76] = "jS?h[}i\u0012anjvjS_\u0014\u0003bmHqxQ\u007fm\u001f\u000f";
        objectArray[77] = "\u001eUcwly\u0003\u000f0\u000e\u036fI\u0011\u00166ii%C\u000b6>";
        objectArray[78] = "i6\b|\u0013\u001060\u0010jx\u000f3t\tj\u0004ai6\b|\u0013\u001060\u0010jx\u001872\u0010a\u0004Z8`U\u0003EY0q\u0007r\u001a_(gl";
        objectArray[79] = ".(6UV03re,Mm)\u007fiP-i3znRA;.z9";
        objectArray[80] = "L\u0003EyN!B\tX:\"3RZWJX6PSInx2COAcM;E3\u0014bL6\u0012Q\u0014yM>(ZSoE!D\bNo\u0012_AHBb\\3\u0013UB5\"6SYO{NdNY\u0018\u0005K$BTVi\u00199B\u0003(<_gK\u0003H5\u001b>T3";
        objectArray[81] = "\u0013f\u0016K\u0013M\u000e<E2\u0274}HfMM\u0003\f\u0017`U[";
        objectArray[82] = "}<YPh\f`f\n)\u045f<\"hZG*E#hZ\u0016";
        objectArray[83] = "ME\u0016Ci'P\u001fE:izQ\u001c@^seF}\u0013Z/n@\u0001\u0018Qu|+";
        objectArray[84] = "\u0014\u001au;\u001b]\u001aCi{qWG\u0000wc\u0015MX\u0017\u00160\u0011\u0011S\u0011j;\u001aKAz";
        objectArray[85] = "l\u0013~6wUj\u0018/}\u0017\u00117\t\"G.\u0010n\u0001q''T7\u001eA";
        objectArray[86] = ";\u0005F!\u0015T0\u000e\u001c3~Gl\u00192#2O|\u000f\u001f5~Az\u000f\u001c&\u0012\u0013g\u000fKX";
        objectArray[87] = "Wm+I\u001f}\\fq[tn\u0000q_K/}\u0017lp_t<Uii[\u0005cSq\u007f0";
        objectArray[88] = "2\u0004\u001d4yz/^NM\u0558JmP\u001e#;3lP\u001er";
        objectArray[89] = "RHD_\u0002\u001eH\u001cQ\u001er\u001cE\u000fnJ\u000e\u000fI\u0015Z'OKL\f^V\u0010MT\u001a5\u0019\u0012\u0010\u0019\u0019D\u0017K\fYs";
        objectArray[90] = "Qt\n>\n&@e\u0007%2\"Pe\u0018N_zDg\u001f/Ox\u0002~d";
        objectArray[91] = "'p(1w\t:*{H\u00e59(3}/rUz.}x\fP:\"p6`\u0002'\"'H";
        objectArray[92] = "9;2^M0!h9A6o/<xOJi)QnGX~k3\u007fVUeS";
        objectArray[93] = "%9\u0005u_\u00178cV\fHJ8l@mMC\"sW\f\u001eG~xQp\u0015L$j:5H\u001b-8C4H\u001b|\u0001";
        objectArray[94] = "I\u0017!R)\u0012O\u001cp\u0019IA\u0013\u000fd\u007f8R\u001e\n\u001e\u00186R\u0013\\a_\"L\u0014f'OuDJ\u001f&Ou\u0015s";
        objectArray[95] = "\r\t}\\\u0001_\u0003Pa\u001ckUS\u000ec\t\u0007u^\u0013\u007f\u0004\u000fOA\u0004\u001eT\u0007\u0012]PgU\u0007\u0012\fi'\u0001W@\n\u0010&\u0001W\u00113";
        objectArray[96] = "`_FB[ihLP\u001b&t*}E\u0004ZdQ\tL@H,(\bL@\u0019\u0015";
        objectArray[97] = ":TqHp\u001ceRi^\u001b\u0017j\u0014q^p\u0000\u0007\u000e$\t}\ra\n+Rume]+Q{\u000baRpY\u001bP?\bj\\j\u000f9\u0010|7";
        objectArray[98] = ";\u001d|?\u001fz8\\\"9.e;\u001d\u001cCGe<\u00062/\u0015x<QLzS&5Q,s\u0017\u007f*a";
        objectArray[99] = "\rfDrkU\u001cwIiSW\b|lo#Ka>F>=\u000e\u0018?F>l7";
        objectArray[100] = "26\u0000\u0018a`/lSau=(HV\u0004wPi6[\u001eq!60C\b\u001a";
        objectArray[101] = "_5L-\u000f\u000fBo\u001fT\u000fREC\u0014?\tDTasm\u0018\u0003W4\nl\u0018\u0003\u0006\rJ)L\\\tmCm\u0015C9";
        objectArray[102] = "/\b\rGSU2R^>\u01d6ep\\\u000eP\u0011\u001cq\\\u000e\u0001";
        objectArray[103] = "W|\u0018@+PJ&K9\u0195`T<\\A9\\\u000f ]IPYL|D\t0P\b%[9";
        objectArray[104] = ".kd\\`~317%`#4\u0013:Iw#.SbI' q*cI'qHj&\u001dx~(cbDgN";
        objectArray[105] = "5.{\u0007uJ(t(~\u02a1z6n?\u0006gFmr>\u000e\u000e";
        objectArray[106] = "D\u001cQ]pfYF\u0002$j-n^\u0007Kd7DKn\u001dgjL\u001d\u0017\u001cgj\u001d$";
        objectArray[107] = "khIW\u0018fv2\u001a.\u02c5Vd+\u001cI\u001d:66\u001c\u001e";
        objectArray[108] = "}/?Vv\u001fq%\"\u0015\t]x(#DtB~H!Ae\u0019a'~\u0016{^\u0013q3\u0010j\u0016sxwIu&";
        objectArray[109] = "9'\u001a\u0004\tO$}I}\u001d\u0012#EH\u001b\u001e\u0012%r_}\u0016O2cI\u0003\u0018E/ %";
        objectArray[110] = "Y<rA4X\t55\u001c[N\u000bx\f\u0019cE\u0019o}Fe]\u000f\u00046DfX\rx=O<Jf";
        objectArray[111] = "`^\u0004WjF \u0011\u000f\u0017\fW\u007f\u001d\u0004\u0005\fDc\n\u0005\u0017`\u0016~\nRiu\u0016e\u001b\u000b\u00157N#^b";
        objectArray[112] = "\u001cu<+L\u0004\u0001/oR\u01854\u00136i5IXA+ib";
        objectArray[113] = "T\u0018\u0004.\b\u0005IBWW\u01ca5\u000eGU>IW\u000e\\T6";
        objectArray[114] = "%ldUw\u0017&-:SF\u001c%l\u0005)/\b\"w*E}\u0015\" T";
        objectArray[115] = "\u0017y\u0001IGNGpF\u0014(WA:\u007f\u0011\u0010SW*\u000eN\u0016KAAF@\u0014Y\u00118G@\u0014\b(";
        objectArray[116] = "q*;24Fz!a _U&6O0\u0015],.k\"9:r&:%fCs&:t_";
        objectArray[117] = "AO<\u00005\u0017ME!CJABT\u0012\u001f,BHW\b\u0017,G@E7~%S\u0012\u0017'\u0000 PQLM";
        objectArray[118] = "F+\u001b`\u0019\u0011[qH\u0019\t!Bp^v\u0010J\u001dqE\"bCCiKk\t\u001cBr\u001f\u0019";
        objectArray[119] = "\f\u007f\f,\u0012]\u0011%_U\u01f2m\u0003<Y2\u0017\u0001Q!Ye";
        objectArray[120] = "9\r\u000b\u0003\u001dD?\u0006ZH}\u0019d\u0001O\u001f6\u0018b\u0017W\u001f\u0011|j\u0007^\u0015\u0003\u00108\u001a^B}\u0015x\u0016S\f\u0011Ge\u0016\u0004r\u0018\fr\u0005TC\u0000\u001dh\u00114K\u0011@mEMJ\u0011@<|";
        objectArray[121] = "pIS\u0019\bivB\u0002Rh4-E\u0017\u00053:0_\b\f\u0005=JQ\u0017\u0002\u000f/&\u0003\n\u0002XQ#C\u0006\u000f\u0016=q^\u0006Xh81R\u000b\u0016\u0004j,R\\hQ=vVU\u0011P=v\u0007l";
        objectArray[122] = "<\u0014?Yqjl\u001dx\u0004\u001ezo@\u0019FyknV=M\u001e.;H>Woq=P(<tb3G|_ zl]A\u0005c+`\u001c!\f'r\u007f,";
        Object[] objectArray2 = objectArray;
        objectArray[123] = "\t\u000f8\u001c\n>\f\f{G`%\u0001\fh\u007f\u0007\u001c\u0001\n\u0005EX\u007f\u001f\t5X\u0002,fKx\u001b\u0003p\u0006B<B\u001c@";
    }

    private static Class calcClass_94(long l, long l2) {
        Class<?> clazz = null;
        int n = Window.calcInt_100(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Window.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_282(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_283(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_284(long l, long l2) {
        int n = Window.calcInt_100(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Window.calcClass_94(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Window.calcClass_94(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Window.calcField_282(clazz3, string2, clazz2)) != null) {
                    Window.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Window.calcField_283(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Window.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Window.calcClass_94(1440881433141960L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_282(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_283(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_284(long l, long l2) {
        int n = Window.calcInt_100(l, l2);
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
                clazz3 = Window.calcClass_94(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Window.calcClass_94(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Window.calcMethod_282(clazz, string, clazz2, n2, classArray2)) != null) {
                        Window.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Window.calcClass_94(1440881433141960L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Window.calcMethod_283(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Window.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Window.calcClass_94(1440881433141960L, 0L);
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

    private static MethodHandle calcMethodHandle_94(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == '\u00f2' || c == 'e' || c == '\u00ed') {
                field = Window.calcField_284(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Window.calcMethod_284(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_112(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Window.calcMethodHandle_94(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_115(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Window.class, "calcObject_111", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Window.class, "calcObject_112", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

