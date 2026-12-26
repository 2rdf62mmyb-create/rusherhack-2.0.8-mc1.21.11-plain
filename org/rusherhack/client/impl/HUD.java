/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.Iterator;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.BOTHCHATMode;
import org.rusherhack.client.impl.CipherUtil21;
import org.rusherhack.client.impl.MouseButtonEventUtil;
import org.rusherhack.client.impl.SIMILARMode;
import org.rusherhack.client.impl.ScreenUtil;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class HUD
extends ToggleableModule {
    public static final BooleanSetting CONST_3748;
    public static final BooleanSetting CONST_3749;
    public static final BooleanSetting CONST_3750;
    private final NullSetting nullSetting;
    public static final NumberSetting<Integer> CONST_3752;
    public static final NumberSetting<Double> CONST_3753;
    public static final BooleanSetting CONST_3754;
    public static final ColorSetting CONST_3755;
    public static final BooleanSetting CONST_3756;
    public static final ColorSetting CONST_3757;
    public static final ColorSetting CONST_3758;
    public static final BooleanSetting CONST_3759;
    public static final NumberSetting<Float> CONST_3760;
    public static final BooleanSetting booleanSetting;
    public static final BooleanSetting CONST_3761;
    public static final EnumSetting<BOTHCHATMode> CONST_3762;
    public static final BooleanSetting CONST_3763;
    public static final BooleanSetting CONST_3764;
    public static final EnumSetting<SIMILARMode> CONST_3765;
    public static final ColorSetting CONST_3766;
    public static final ColorSetting CONST_3767;
    public static final NumberSetting<Integer> CONST_3768;
    private final BooleanSetting booleanSetting_1;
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
    public AbstractCommand createCommand() {
        AbstractCommand abstractCommand;
        block3: {
            long l = longValue ^ 0x4C591703A249L;
            HUD hUD = iterator;
            AbstractCommand abstractCommand2 = super.createCommand();
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            Iterator<HudElement> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getJsonElementManager().getCopyOnWriteArrayList().iterator();
            while (iterator.hasNext()) {
                abstractCommand = ((HudElement)iterator.next()).createCommand();
                if (settingArray != null) {
                    AbstractCommand abstractCommand3;
                    AbstractCommand abstractCommand4;
                    if (settingArray != null) {
                        if (abstractCommand == null) continue;
                        abstractCommand4 = abstractCommand2;
                    }
                    abstractCommand4.registerSubCommand(abstractCommand3);
                    if (settingArray != null) continue;
                }
                break block3;
            }
            abstractCommand = abstractCommand2;
        }
        return abstractCommand;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x2814849734AAL;
        HUD hUD = object2;
        Object object2 = object;
        object = hUD;
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getHudHandler().tick();
    }

    @Override
    public boolean isListening() {
        return 3 >> 1;
    }

    @Override
    public void onKeybindEvent() {
        long l = longValue ^ 0x5E23B0F8BAF5L;
        HUD hUD = iReferenceable;
        IReferenceable iReferenceable = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getMouseButtonEventUtil();
        ((ScreenUtil)iReferenceable).setclass_437(Globals.Minecraft.screen);
        Globals.Minecraft.method_1507((Screen)iReferenceable);
    }

    @Override
    public boolean reset() {
        long l = longValue ^ 0x3C6D5F2633BAL;
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getHudHandler().setDefaultPositions();
        JsonConfigurationUtil.jsonConfigurationUtil.getJsonElementManager().getCopyOnWriteArrayList().forEach(IFeatureConfigurable::reset);
        return super.reset();
    }

    public HUD() {
        long l = longValue ^ 0x5BD715D7EEEEL;
        HUD hUD = this;
        long cfr_ignored_0 = 0x542423422CE8563DL ^ l;
        long cfr_ignored_1 = 0x6B5BF27F3959011DL ^ l;
        super("HUD", "In-Game Heads up Display", ModuleCategory.CLIENT);
        HUD hUD2 = this;
        long cfr_ignored_2 = 0x6A99B0B33E4C4EB2L ^ l;
        hUD2.nullSetting = new NullSetting("Colors");
        HUD hUD3 = this;
        long cfr_ignored_3 = 0x292320405D553CECL ^ l;
        hUD.booleanSetting_1 = new BooleanSetting("Notifications", (2 ^ 3) != 0);
        hUD.setToggled(3 >> 1);
        long cfr_ignored_4 = 0x2E1CEB2AF1475AA8L ^ l;
        JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().setBind(this, (IKey)new KeyboardKey(44));
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = CONST_3759;
        settingArray[3 >> 1] = CONST_3750;
        hUD.nullSetting.addSubSettings(settingArray);
        long cfr_ignored_5 = 0x25CCF741AB9CFF80L ^ l;
        Setting[] settingArray2 = new Setting[7];
        settingArray2[3 >> 2] = CONST_3762;
        settingArray2[2 ^ 3] = CONST_3760;
        settingArray2[2] = CONST_3765;
        settingArray2[3] = booleanSetting;
        settingArray2[4] = CONST_3748;
        settingArray2[5] = CONST_3763;
        long cfr_ignored_6 = 0x713C858169ED2ADEL ^ l;
        settingArray2[6] = CONST_3756;
        this.booleanSetting_1.addSubSettings(settingArray2);
        long cfr_ignored_7 = 0x48FBFCBCD921B1F2L ^ l;
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 & 4] = CONST_3753;
        settingArray3[4 ^ 5] = this.nullSetting;
        settingArray3[2] = CONST_3761;
        settingArray3[3] = CONST_3764;
        settingArray3[4] = CONST_3749;
        settingArray3[5] = this.booleanSetting_1;
        this.registerSettings(settingArray3);
    }

    private boolean isEnabled_2138() {
        boolean bl;
        block2: {
            block3: {
                boolean bl2;
                block4: {
                    long l = longValue ^ 0x698B9E5E6BF6L;
                    Setting[] settingArray = SettingUtil.getSettingArray_22();
                    bl = Globals.Minecraft.debugEntries.method_72776();
                    if (settingArray == null) break block2;
                    if (!bl) break block3;
                    bl2 = Globals.Minecraft.options.hideGui;
                    if (settingArray == null) break block4;
                    if (bl2 && Globals.Minecraft.screen == null) break block3;
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe(priority=-9999)
    private void setEventRender2D(EventRender2D object) {
        JsonConfigurationUtil jsonConfigurationUtil;
        block14: {
            block13: {
                boolean bl;
                block12: {
                    Setting[] settingArray;
                    block10: {
                        block11: {
                            long l = longValue ^ 0x2BFE00B7BB85L;
                            settingArray = SettingUtil.getSettingArray_22();
                            HUD hUD = object2;
                            Object object2 = object;
                            object = hUD;
                            bl = ((ToggleableModule)object).isToggled();
                            if (settingArray != null) {
                                if (!bl) {
                                    return;
                                }
                                long cfr_ignored_0 = 0x13C6514752BA2709L ^ l;
                                Profiler.method_64146().method_15396("rusherhack_hud");
                                bl = super.isEnabled_2138();
                            }
                            if (settingArray == null) break block10;
                            if (bl) break block11;
                            bl = Globals.Minecraft.screen instanceof MouseButtonEventUtil;
                            if (settingArray == null) break block10;
                            if (!bl) {
                                JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getHudHandler().renderElements(((EventRender2D)object2).getRenderContext(), -1.0, -1.0);
                            }
                        }
                        bl = Globals.Minecraft.screen instanceof CipherUtil21;
                    }
                    if (settingArray == null) break block12;
                    if (bl) break block13;
                    jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
                    if (settingArray == null) break block14;
                    bl = jsonConfigurationUtil.getLinkedHashSetManager().getVisibleWindows().isEmpty();
                }
                if (!bl) {
                    JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowsTheme().getWindowHandler().render(((EventRender2D)object2).getRenderContext(), -1.0, -1.0);
                }
            }
            jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
        }
        jsonConfigurationUtil.getCopyOnWriteArrayListManager().render(((EventRender2D)object2).getRenderContext());
        Profiler.method_64146().method_15407();
    }

    private static /* synthetic */ boolean lambda$static$0() {
        long l = longValue ^ 0x217DCACB78DAL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        boolean bl = (Boolean)CONST_3759.getValue();
        if (settingArray != null) {
            if (!bl) {
                return 3 >> 1;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        HUD.longValue = VectorUtil.calcUtil3_2(8332088736675378220L, 3891404450108437668L, MethodHandles.lookup().lookupClass()).calcLong_10(80872359713349L);
                        var20 = HUD.longValue ^ 20845155637907L;
                        HUD.listOfObject = new Object[144];
                        HUD.listOfString_2 = new String[144];
                        HUD.doVoid_1009();
                        HUD.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[36];
                        var16_4 = 0;
                        var15_5 = "/\u00a9\u001e\u0004\u009acw\u00a2\rX\u00af\u00fbi|8o\u00eb\u00fb-\u0095\u00c9M1\u00c0\u00c3$G\u00a7\u00b2u\u00fcB8\u0013\u001b\u00fe\u0015\u00c5\u00d9\u00cf\u00b3n\u0016O\u00bf\u000b\u0082\u00c7\u00fe<|\u00e6\u00d6\u00c3\u00d1\u00f4X\u0019\u00f3\u0005\u00dd0*\u00f9\u001d\u00a9\u0006_\u00fc\u0092'\u00a8>\u00db\u00ab\u00c2\u00f8c\u0081l .\u00b6,o\u009a\u0016\u0003\u0080H\u009a\u00fe~\u00ee\u00cfk\u00a2\u00f3\u00a6`k\u00af\u00ec\u00e2\u00aa\u00d3T\u008c\u00ec\u001c\u00ba\u00bf\u00c5\u00e6u7\u00a7*\u00dc\u00ba\u00b5I\u0002\u00aaVj\u00af\u00de\u00b5\u00d2-\u0091\u001b_\u00e5\u008a6VZS`^<s\u00a0g\u00f2\u000b\u009d\u00c7nV\u00c1k''\u00a3\u0006\u009a\u0000U\u00950\u00daBk? -\u0086\u00d5\u00b7]H\u00b4AQ&w\u00ec\u00da:\u0082\u0094y;\u009a\u0002\u00af\u00c8Z6\u0085\u0082I\u009c{\u0010\u0018-\u0018\u00ec&\u009b\u00ff\u00d4G%3um0J\u009c\u00d2\u000b\t\u00ab+\u00bb/\u00d5\u0087W\u00ae\u00a2\u00a4W\u00f8\u0098\u0006=\u00f2\u0088dN\u00bb;\u00dc2\u001b\u00f8\u00b5\u00b1\u00176\u00abX\u00b7~7}YU\u00e3\u008b\u00ff\u00dd\u0004E \u00f6\u00e4g\u00a8\u001e\u008d\u0001\u00dd!\n\u0000.\u001c\u00eb+\u008b\u00e2R\b\u00f3o:i^Y\u0083\u00f9\u00cdT\u00e8\u00bb\u00f0 \u0012R\u0006wnR\u00b8\u00c1\u0017\u009b\u00a6b1\u00c4\u00ec\u00a30\u00bc\u00f2BOG\"4\u00ee\u009b\u00e8\u009c^S]U\u0018\u00a2\u009cz\u0089yM\u009f\u0099\u009a\u00f0(\u0092.\u0091\u0093\u0097\u0002\u0089\u0010\u00c9\u0007B\u0093\u00d7\u0010qyO%\u00ea\u0084$\u00c8\u0012\u00be\u00db\u00d1\u00c6\u00e2\u00f8\u0088\u0010\u00d8d\u00ba\u00b3\u0011\u00da\u0000\u00a8\u00a1\u0003\u00cd\u00b4\u00aeU\u00bf\u00a9 \u001c*\u00f4,\u001b,\u00ce\u00bc\u00a2\u00a8\u008c\u00f27\u00ee\u009cr\n\u00c9*\u00b53\u008d5\u00ee\u00f3UA\u00f4\u0098\u00ae\u00b8v\u0010\u00997\u001f20\u001b\u00e7\u0001\u0011WM\bB\u0002\u00e5y\u0018[\u008f\u0094\u0091d\u0003\u00c2\u00bb\u0092PzQ\u00cbc\u0096\u0004\u001cW\u0096\u00b30h-\u00e7\u0018\u00ec\u00ac\u009b\u00acO\u00c9\u001e\u00c1C\u00ca\u00f2\u00cf\u00c7L&\u009f4\u00d7\u00a0\u00fa\u00fe\u00ea3\u0092\u0010\u00b5h\u0083\u00f6\u0010\u00bd\u00cc\u000b1l$\u00c1\u009f+X\u00b60\u00ff\u00a8\u0095Y&?A>\u00aa\u00c9e\u000b\u00ea\u009c\u00b7r\u008az\u00b9q\u00f1\u008d\u0083@H\u00d7A\u00da\u00f5\u0014\u00f7\u00b3\u0017\u0090;\u00e1\u00ff\u0088\u000f\u00ce|\u00d7P\u00f3{\u00ae\u00ef\u00c4\u0018%\u00ffi\u0006\u00ce\u001e\u00e3\u00e9\u00ebT\u0093\u0014\u00a5\t\u00b7\u008a\u00e53\u00fc\u00a6K\u00e7\u00d6} \u0019\u00af\u00c0\u0007Ss\u00f9\u0097\u0086\u0006\u00d6#\u00b4uu\u00e3v\u00b7\u00b5\u00df\u00b0\u00cc\u00b0\u008a\u00ba\u00a6k\u0005O\u0086\u0016\u0091\u0010\u00ca\nA7\u0006\u00b8u6\u0090\u00c6A\u0097\u00bbd\u00c3\u00dd(\u0013\u0089\u00f7+\u008e\u001f\u0094tM\u00e3\u008ad\u0082\u0005\u00a4#\u00c2\u00f2$+(~\u00eb\u00cf.]\u00fe\u00f8\u0089\u00f5\u00d9F.p(\u00e6#\u00e3N\u00a1ptEC\u00b0\u00ad\u008e\u0010o4\u00c3\u00e83Ja\u00cd\u0011\u00f4\u0093\u00c6\u00d7~\u0090\u0090\u0093\u00e6\u00f0\u00d2\u00e4\u00c2\u0090\u00cf\u00bd\u0014\u0080\u008d@\u00ecgV\u00ad_R\u00a4.\u00dd\u009e\u000e\u00e9\u00c8\u00b1(\u00de3:\u000eu\u00d8\u00d3\u00bf\u007f\u000e\u00ff1\u0086I\u00cb}d\\\u00e2$VZ\u00a7L0q\bw^\u00a4\u00b0\u00ce?\u00b4\u00a6\u00bfgL\u008a,\u00f5\u00b07\u00a6\u00fe\r3\u00dd\u00e6\u00e1ZG\u008b=\u00a8\u00e8wT\u00e11$\u0010{A\u00d6c\u00b3F^M\u00f6\u001a\u0015\u00d8\u0015\u00ee3\u007f\u0010\u0013\u0010\u00c8\u00f27\u00d95\u0017k\u00c5\u00b4y\u00ab\u000e2\u00c7(\u00f2'\"\u00ae\u0082\u00ed\f\u00e8\u00fa\u001d\u0006P?\u001bb\u00bb;\u009b\u009d)\u008f\u00a4\u0087y)<\u00bd\u00a4\u001eZC6\u0098@\u00a5`\u001e\u00b8^*\u0018dM-Y)(0\u00f1\u0007\nG\u00c9F9N\u00f4\u00ad\u00ee=S\u00dc\u0082\u001c\u00d7x\u00e8\u009e\"\u00db\u00dcGl\u001c\u00b7+\u00a91\u00e4\u00a1\u00d7\u00c5|2\u0099S\u00da,8e\u00ca\u00baB\u00c6W\t\u009f`\u0087m~H \f\u0083\u007f\u00c3\u00c2\u0090\u00a9\u00a5c]\u0016\u00b1O,R\u00e1/(\u000e&U\u00f1hRx\u00e8\u0005\u0006\u00cb\u00ce\u00a5$\u00e8t\u001ez\u0018\u0086.\u00b6w\u009aB\u0085\u0092\u0098\u00f6\u0019y\u0081W\u00b8\u00d3\u00a8\u00a7\u00dc\u00fa\u00d9z\u00cd4\u0015V\u00f3\u00d4\u0019>\u00a3o\u00d66\u001a\u00c2C\u00b30\u0096\u00a5\u00ef}T\u001b\u009f q\u00c9q\u00bd\u00bd\u00ea \u00d3\u00e2^J\u00c3\u007f\u008e\u0004F\u00c8>\u00b0\u00c3E\u00eek\u009d\u00c3\t8c{\u00cd\u0094k\u0010\u00a3\u00a8*\u0003\u0017\u00b3?Q1\u00e7\u00c4\u0016\u00ecCj\u0080h\u0087Q\u00e8Uv%b\u0086:\u0093\t\u0018\u0014\u00b2\u0092\u00fe\u00a6\u00e1F\u008c\u0015\u00c0N]\u009b\u00e6\u0081\u0086/{+tU\u0019X\u00dd\u00bd\u0097j=C2\u00bf\u0015P\u0096\u00aaY\u001c~@\u00f3\u0096\u00a6@\u0011\u00cf\u00c5\u00bd4Q\u001c\u00ab\u00f3\u00c5\u0098\u00ea!\u00fa\u00c8\u008c\u008e\u00fb\u001c\u009er\u001a\u00e00dVBJO\u00b9\u00f2\u00a66;\u00ed\u00ec\u00cd\u00ac\u00cb\u0098\u00be\u00a5\u00b7\u0097\u0081\u00a03\u00bej\u0010\u0002\u00dd\u0097\u0081$omo\u0081\u00c2o\u009b\u0005)\u00b8\u00e6 %E;\u00f2|\u001a8A\u00d1\"h\u00e6S\u00a3\u00b2\u00bb\u00d2\u008f\u0005\u0080\u001d\u00f6\u00ac%\u00c6#\u0005?\u00a9\u00f5^\u00040\u00fa\u0010\u0015[k\u0088\u00cd\u00f8\u00ff\u00c8\u00bb\u0001\u000b\u00b3\u0091\u008cS\u00b6\u009c\u00a0\u008f\u00f1\u009a'\u00a5M\u00c4\u00fa\u00ef\u00ae\u00cc\u00aaEZ\u00bc$\u00e9p\u00dc\u00c9\u008a\u00dbjo\u00bf\u0096\u0002\u0011 \u0087\u00d4\u00de\u00ec\u00ba\u00ee#8\u00ea\u009d\u00dcq\u00d5\u00a5Kc\u00e2\u00dbX\u0094{q\u0096\u00ac&\r-@\u00fa_\u00f6\u008c\u0010\u00df)\u00dd#\u0003\u00a6!F\u00d0\u00b6\u00be\u00c2;\u00f0\u0005\u0007";
                        var17_6 = "/\u00a9\u001e\u0004\u009acw\u00a2\rX\u00af\u00fbi|8o\u00eb\u00fb-\u0095\u00c9M1\u00c0\u00c3$G\u00a7\u00b2u\u00fcB8\u0013\u001b\u00fe\u0015\u00c5\u00d9\u00cf\u00b3n\u0016O\u00bf\u000b\u0082\u00c7\u00fe<|\u00e6\u00d6\u00c3\u00d1\u00f4X\u0019\u00f3\u0005\u00dd0*\u00f9\u001d\u00a9\u0006_\u00fc\u0092'\u00a8>\u00db\u00ab\u00c2\u00f8c\u0081l .\u00b6,o\u009a\u0016\u0003\u0080H\u009a\u00fe~\u00ee\u00cfk\u00a2\u00f3\u00a6`k\u00af\u00ec\u00e2\u00aa\u00d3T\u008c\u00ec\u001c\u00ba\u00bf\u00c5\u00e6u7\u00a7*\u00dc\u00ba\u00b5I\u0002\u00aaVj\u00af\u00de\u00b5\u00d2-\u0091\u001b_\u00e5\u008a6VZS`^<s\u00a0g\u00f2\u000b\u009d\u00c7nV\u00c1k''\u00a3\u0006\u009a\u0000U\u00950\u00daBk? -\u0086\u00d5\u00b7]H\u00b4AQ&w\u00ec\u00da:\u0082\u0094y;\u009a\u0002\u00af\u00c8Z6\u0085\u0082I\u009c{\u0010\u0018-\u0018\u00ec&\u009b\u00ff\u00d4G%3um0J\u009c\u00d2\u000b\t\u00ab+\u00bb/\u00d5\u0087W\u00ae\u00a2\u00a4W\u00f8\u0098\u0006=\u00f2\u0088dN\u00bb;\u00dc2\u001b\u00f8\u00b5\u00b1\u00176\u00abX\u00b7~7}YU\u00e3\u008b\u00ff\u00dd\u0004E \u00f6\u00e4g\u00a8\u001e\u008d\u0001\u00dd!\n\u0000.\u001c\u00eb+\u008b\u00e2R\b\u00f3o:i^Y\u0083\u00f9\u00cdT\u00e8\u00bb\u00f0 \u0012R\u0006wnR\u00b8\u00c1\u0017\u009b\u00a6b1\u00c4\u00ec\u00a30\u00bc\u00f2BOG\"4\u00ee\u009b\u00e8\u009c^S]U\u0018\u00a2\u009cz\u0089yM\u009f\u0099\u009a\u00f0(\u0092.\u0091\u0093\u0097\u0002\u0089\u0010\u00c9\u0007B\u0093\u00d7\u0010qyO%\u00ea\u0084$\u00c8\u0012\u00be\u00db\u00d1\u00c6\u00e2\u00f8\u0088\u0010\u00d8d\u00ba\u00b3\u0011\u00da\u0000\u00a8\u00a1\u0003\u00cd\u00b4\u00aeU\u00bf\u00a9 \u001c*\u00f4,\u001b,\u00ce\u00bc\u00a2\u00a8\u008c\u00f27\u00ee\u009cr\n\u00c9*\u00b53\u008d5\u00ee\u00f3UA\u00f4\u0098\u00ae\u00b8v\u0010\u00997\u001f20\u001b\u00e7\u0001\u0011WM\bB\u0002\u00e5y\u0018[\u008f\u0094\u0091d\u0003\u00c2\u00bb\u0092PzQ\u00cbc\u0096\u0004\u001cW\u0096\u00b30h-\u00e7\u0018\u00ec\u00ac\u009b\u00acO\u00c9\u001e\u00c1C\u00ca\u00f2\u00cf\u00c7L&\u009f4\u00d7\u00a0\u00fa\u00fe\u00ea3\u0092\u0010\u00b5h\u0083\u00f6\u0010\u00bd\u00cc\u000b1l$\u00c1\u009f+X\u00b60\u00ff\u00a8\u0095Y&?A>\u00aa\u00c9e\u000b\u00ea\u009c\u00b7r\u008az\u00b9q\u00f1\u008d\u0083@H\u00d7A\u00da\u00f5\u0014\u00f7\u00b3\u0017\u0090;\u00e1\u00ff\u0088\u000f\u00ce|\u00d7P\u00f3{\u00ae\u00ef\u00c4\u0018%\u00ffi\u0006\u00ce\u001e\u00e3\u00e9\u00ebT\u0093\u0014\u00a5\t\u00b7\u008a\u00e53\u00fc\u00a6K\u00e7\u00d6} \u0019\u00af\u00c0\u0007Ss\u00f9\u0097\u0086\u0006\u00d6#\u00b4uu\u00e3v\u00b7\u00b5\u00df\u00b0\u00cc\u00b0\u008a\u00ba\u00a6k\u0005O\u0086\u0016\u0091\u0010\u00ca\nA7\u0006\u00b8u6\u0090\u00c6A\u0097\u00bbd\u00c3\u00dd(\u0013\u0089\u00f7+\u008e\u001f\u0094tM\u00e3\u008ad\u0082\u0005\u00a4#\u00c2\u00f2$+(~\u00eb\u00cf.]\u00fe\u00f8\u0089\u00f5\u00d9F.p(\u00e6#\u00e3N\u00a1ptEC\u00b0\u00ad\u008e\u0010o4\u00c3\u00e83Ja\u00cd\u0011\u00f4\u0093\u00c6\u00d7~\u0090\u0090\u0093\u00e6\u00f0\u00d2\u00e4\u00c2\u0090\u00cf\u00bd\u0014\u0080\u008d@\u00ecgV\u00ad_R\u00a4.\u00dd\u009e\u000e\u00e9\u00c8\u00b1(\u00de3:\u000eu\u00d8\u00d3\u00bf\u007f\u000e\u00ff1\u0086I\u00cb}d\\\u00e2$VZ\u00a7L0q\bw^\u00a4\u00b0\u00ce?\u00b4\u00a6\u00bfgL\u008a,\u00f5\u00b07\u00a6\u00fe\r3\u00dd\u00e6\u00e1ZG\u008b=\u00a8\u00e8wT\u00e11$\u0010{A\u00d6c\u00b3F^M\u00f6\u001a\u0015\u00d8\u0015\u00ee3\u007f\u0010\u0013\u0010\u00c8\u00f27\u00d95\u0017k\u00c5\u00b4y\u00ab\u000e2\u00c7(\u00f2'\"\u00ae\u0082\u00ed\f\u00e8\u00fa\u001d\u0006P?\u001bb\u00bb;\u009b\u009d)\u008f\u00a4\u0087y)<\u00bd\u00a4\u001eZC6\u0098@\u00a5`\u001e\u00b8^*\u0018dM-Y)(0\u00f1\u0007\nG\u00c9F9N\u00f4\u00ad\u00ee=S\u00dc\u0082\u001c\u00d7x\u00e8\u009e\"\u00db\u00dcGl\u001c\u00b7+\u00a91\u00e4\u00a1\u00d7\u00c5|2\u0099S\u00da,8e\u00ca\u00baB\u00c6W\t\u009f`\u0087m~H \f\u0083\u007f\u00c3\u00c2\u0090\u00a9\u00a5c]\u0016\u00b1O,R\u00e1/(\u000e&U\u00f1hRx\u00e8\u0005\u0006\u00cb\u00ce\u00a5$\u00e8t\u001ez\u0018\u0086.\u00b6w\u009aB\u0085\u0092\u0098\u00f6\u0019y\u0081W\u00b8\u00d3\u00a8\u00a7\u00dc\u00fa\u00d9z\u00cd4\u0015V\u00f3\u00d4\u0019>\u00a3o\u00d66\u001a\u00c2C\u00b30\u0096\u00a5\u00ef}T\u001b\u009f q\u00c9q\u00bd\u00bd\u00ea \u00d3\u00e2^J\u00c3\u007f\u008e\u0004F\u00c8>\u00b0\u00c3E\u00eek\u009d\u00c3\t8c{\u00cd\u0094k\u0010\u00a3\u00a8*\u0003\u0017\u00b3?Q1\u00e7\u00c4\u0016\u00ecCj\u0080h\u0087Q\u00e8Uv%b\u0086:\u0093\t\u0018\u0014\u00b2\u0092\u00fe\u00a6\u00e1F\u008c\u0015\u00c0N]\u009b\u00e6\u0081\u0086/{+tU\u0019X\u00dd\u00bd\u0097j=C2\u00bf\u0015P\u0096\u00aaY\u001c~@\u00f3\u0096\u00a6@\u0011\u00cf\u00c5\u00bd4Q\u001c\u00ab\u00f3\u00c5\u0098\u00ea!\u00fa\u00c8\u008c\u008e\u00fb\u001c\u009er\u001a\u00e00dVBJO\u00b9\u00f2\u00a66;\u00ed\u00ec\u00cd\u00ac\u00cb\u0098\u00be\u00a5\u00b7\u0097\u0081\u00a03\u00bej\u0010\u0002\u00dd\u0097\u0081$omo\u0081\u00c2o\u009b\u0005)\u00b8\u00e6 %E;\u00f2|\u001a8A\u00d1\"h\u00e6S\u00a3\u00b2\u00bb\u00d2\u008f\u0005\u0080\u001d\u00f6\u00ac%\u00c6#\u0005?\u00a9\u00f5^\u00040\u00fa\u0010\u0015[k\u0088\u00cd\u00f8\u00ff\u00c8\u00bb\u0001\u000b\u00b3\u0091\u008cS\u00b6\u009c\u00a0\u008f\u00f1\u009a'\u00a5M\u00c4\u00fa\u00ef\u00ae\u00cc\u00aaEZ\u00bc$\u00e9p\u00dc\u00c9\u008a\u00dbjo\u00bf\u0096\u0002\u0011 \u0087\u00d4\u00de\u00ec\u00ba\u00ee#8\u00ea\u009d\u00dcq\u00d5\u00a5Kc\u00e2\u00dbX\u0094{q\u0096\u00ac&\r-@\u00fa_\u00f6\u008c\u0010\u00df)\u00dd#\u0003\u00a6!F\u00d0\u00b6\u00be\u00c2;\u00f0\u0005\u0007".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = HUD.calcString_1025(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "Ibn\u00c9e\u008b\u00da\u009fc\u0016\u00b79\u00be\u00f7\u001c\u00a2 \u0000\u001c}i\b\u00a7`\u00c5:7q\u00a1\u001e\u0010\u00ed\u00cbS\u00a0\u00aeV3b\u00d1\u00abA+n\u00a8\u00dbZF\u0005";
                            var17_6 = "Ibn\u00c9e\u008b\u00da\u009fc\u0016\u00b79\u00be\u00f7\u001c\u00a2 \u0000\u001c}i\b\u00a7`\u00c5:7q\u00a1\u001e\u0010\u00ed\u00cbS\u00a0\u00aeV3b\u00d1\u00abA+n\u00a8\u00dbZF\u0005".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = HUD.calcString_1025(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                HUD.listOfString = var18_3;
                HUD.listOfString_1 = new String[36];
                HUD.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u0080\u0092\u00af\u0000\u0094%\u00d9\u00f9\u008f2\u00e9J\u00aeC!\u00d8\u0082\u000f\u00bac\u00ab\u00c5\u0096\u00d9\u00c6\u0019\u00ef\u00b9\u00b6\u00bbP\u00b6\u009d\u00a3\u008b\u00a7\u0093`.\u00e2.\u00c9\u008bC\u009dS\u00f9\u00b3\u0004\u00ea\u00b2v\u00b5\u0088\u00eedx\u007f\u0003w\u00c1y\u00f9g";
                var5_15 = "\u0080\u0092\u00af\u0000\u0094%\u00d9\u00f9\u008f2\u00e9J\u00aeC!\u00d8\u0082\u000f\u00bac\u00ab\u00c5\u0096\u00d9\u00c6\u0019\u00ef\u00b9\u00b6\u00bbP\u00b6\u009d\u00a3\u008b\u00a7\u0093`.\u00e2.\u00c9\u008bC\u009dS\u00f9\u00b3\u0004\u00ea\u00b2v\u00b5\u0088\u00eedx\u007f\u0003w\u00c1y\u00f9g".length();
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
                    var4_14 = "g\u00d0+\u0019Fe\u00f7\u00f6\u00a7q\u001e#\u000f\u00e7* ";
                    var5_15 = "g\u00d0+\u0019Fe\u00f7\u00f6\u00a7q\u001e#\u000f\u00e7* ".length();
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
        HUD.listOfLong = var6_12;
        HUD.listOfInteger = new Integer[10];
        9140100630748924687L ^ var20;
        3536895527889297716L ^ var20;
        HUD.CONST_3753 = new NumberSetting<Double>("Scale", "Scale of the entire HUD", 1.0, 0.5, 2.0).incremental(0.1);
        8849511338097587301L ^ var20;
        2784365368398332198L ^ var20;
        HUD.CONST_3759 = new BooleanSetting("ThemeSync", "Sync HUD colors with theme", 3 >> 2);
        1910856524813634130L ^ var20;
        4696004117124719927L ^ var20;
        HUD.CONST_3750 = new BooleanSetting("Global", "Sync all hud colors", (boolean)(3 & 4)).setVisibility((BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$static$0(), ()Z)());
        2598145586407792566L ^ var20;
        8698155648053759473L ^ var20;
        3143706025147036220L ^ var20;
        HUD.CONST_3757 = new ColorSetting("Primary", new Color(255, 255, 255));
        4945584626847858295L ^ var20;
        6577418624784865057L ^ var20;
        3143706025147036220L ^ var20;
        HUD.CONST_3758 = new ColorSetting("Secondary", new Color(3 & 4, 100, 255));
        244376075877314450L ^ var20;
        426968847020078158L ^ var20;
        HUD.CONST_3761 = new BooleanSetting("Background", "Background behind HUD elements", 3 >> 2);
        8327742620955963769L ^ var20;
        v15 = 3 >> 2;
        2340217514930081907L ^ var20;
        HUD.CONST_3766 = new ColorSetting("Color", new Color(v15, 3 ^ 3, v15, 50));
        288188846529375038L ^ var20;
        HUD.CONST_3754 = new BooleanSetting("Blur", (boolean)(3 & 4));
        4622044656935589283L ^ var20;
        HUD.CONST_3752 = new NumberSetting<Integer>("Strength", 3, 4 ^ 5, 5);
        6774212188035568089L ^ var20;
        3785147978460220881L ^ var20;
        HUD.CONST_3764 = new BooleanSetting("Clamping", "Clamp to screen edges", (boolean)(2 & 5));
        5884463992691705987L ^ var20;
        9120101481635806413L ^ var20;
        HUD.CONST_3749 = new BooleanSetting("Snapping", "Snapping to screen corners", 5 >> 2);
        2709497193781852593L ^ var20;
        7283979786653555347L ^ var20;
        6630340114886024283L ^ var20;
        7283979786653555347L ^ var20;
        HUD.CONST_3768 = new NumberSetting<Integer>("Range", 50, 10, 50);
        4543912884155813789L ^ var20;
        HUD.CONST_3762 = new EnumSetting<BOTHCHATMode>("Mode", BOTHCHATMode.HUD);
        7058318547660795079L ^ var20;
        HUD.CONST_3760 = new NumberSetting<Float>("Scale", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(2.0f)).incremental(0.10000000149011612);
        3836411045651261037L ^ var20;
        HUD.CONST_3765 = new EnumSetting<SIMILARMode>("Filter", SIMILARMode.OFF);
        2830665698083022133L ^ var20;
        4573416910284364039L ^ var20;
        HUD.booleanSetting = new BooleanSetting("ModuleToggle", "Show notifications when modules are toggled", (boolean)(3 & 5));
        2067279536896651712L ^ var20;
        HUD.CONST_3767 = new ColorSetting("EnableColor", Color.WHITE);
        1269356897513242835L ^ var20;
        HUD.CONST_3755 = new ColorSetting("DisableColor", Color.WHITE);
        8486706780754094136L ^ var20;
        4220179495077822348L ^ var20;
        HUD.CONST_3748 = new BooleanSetting("MacroOutput", "Toggle whether macro command's output gets printed to chat", 3 >> 1);
        7697050151910898580L ^ var20;
        477831760874122710L ^ var20;
        HUD.CONST_3763 = new BooleanSetting("TypePrefix", "Toggle displaying notification type prefix in chat notifications", 5 >> 2);
        3691256989540792953L ^ var20;
        1644776614435901649L ^ var20;
        HUD.CONST_3756 = new BooleanSetting("TypeColors", "Toggle displaying notification type colors in chat notifications", 3 >> 1);
        v16 = new Setting[2];
        v16[3 >> 2] = HUD.CONST_3757;
        v16[4 ^ 5] = HUD.CONST_3758;
        HUD.CONST_3750.addSubSettings(v16);
        v17 = new Setting[2];
        v17[5 >> 3] = HUD.CONST_3766;
        v17[3 & 5] = HUD.CONST_3754;
        HUD.CONST_3761.addSubSettings(v17);
        v18 = new Setting[3 >> 1];
        v18[3 >> 2] = HUD.CONST_3768;
        HUD.CONST_3749.addSubSettings(v18);
        v19 = new Setting[3 >> 1];
        v19[3 ^ 3] = HUD.CONST_3752;
        HUD.CONST_3754.addSubSettings(v19);
        v20 = new Setting[2];
        v20[3 & 4] = HUD.CONST_3767;
        v20[5 >> 2] = HUD.CONST_3755;
        HUD.booleanSetting.addSubSettings(v20);
        HUD.listOfString[11] = "\u0089\t$l\u00ac/7\u00bd";
        HUD.listOfString[32] = "\u0084\"\u00aa\u0088\u00cd\u00e4\u00a8f\u00bf\u0090\u0084)\r~\u00f7\u0087";
        HUD.listOfString[33] = "\u00f9\u00dc\u00a3&r\u00d7V\u00c2";
        HUD.listOfString_2[1] = "java/lang/Boolean";
        HUD.listOfString_2[2] = "java/lang/Void";
        HUD.listOfString_2[31] = "java/lang/Double";
        HUD.listOfString_2[46] = "java/lang/Float";
        HUD.listOfString_2[50] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_480(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1025(byte[] byArray) {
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

    private static String calcString_1026(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x66B8;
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
            HUD.listOfString_1[n2] = HUD.calcString_1025(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1265(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HUD.calcString_1026(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1443(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1257(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4BF;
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
            HUD.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1258(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HUD.calcInt_1257(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1444(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1259(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 10;
            case 2 -> 15;
            case 3 -> 6;
            case 4 -> 55;
            case 5 -> 37;
            case 6 -> 24;
            case 7 -> 2;
            case 8 -> 41;
            case 9 -> 27;
            case 10 -> 62;
            case 11 -> 50;
            case 12 -> 12;
            case 13 -> 28;
            case 14 -> 3;
            case 15 -> 13;
            case 16 -> 63;
            case 17 -> 47;
            case 18 -> 51;
            case 19 -> 7;
            case 20 -> 59;
            case 21 -> 30;
            case 22 -> 48;
            case 23 -> 16;
            case 24 -> 42;
            case 25 -> 43;
            case 26 -> 29;
            case 27 -> 26;
            case 28 -> 17;
            case 29 -> 33;
            case 30 -> 34;
            case 31 -> 60;
            case 32 -> 18;
            case 33 -> 36;
            case 34 -> 4;
            case 35 -> 35;
            case 36 -> 39;
            case 37 -> 58;
            case 38 -> 19;
            case 39 -> 23;
            case 40 -> 0;
            case 41 -> 20;
            case 42 -> 31;
            case 43 -> 46;
            case 44 -> 44;
            case 45 -> 53;
            case 46 -> 54;
            case 47 -> 8;
            case 48 -> 25;
            case 49 -> 32;
            case 50 -> 57;
            case 51 -> 56;
            case 52 -> 49;
            case 53 -> 61;
            case 54 -> 5;
            case 55 -> 11;
            case 56 -> 9;
            case 57 -> 38;
            case 58 -> 40;
            case 59 -> 21;
            case 60 -> 14;
            case 61 -> 1;
            case 62 -> 52;
            default -> 22;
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
        HUD.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1009() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "T?\u0001 =\u0005H%\u0003|'\u0011X&Hm#\u0019^#\u0012 .\u0000Rc\u0000k.\u0004N?\u0003 \"\u001f_8\nka$T*\u0001b*\u0011Y!\u0003C \u0014N!\u0003";
        objectArray[1] = Boolean.TYPE;
        HUD.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        HUD.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "e\"\u0015\b\u001fgy8\u0017T\u0005si;\\E\u0002`o~\u0001C\u0019fc>\u0015\b>w~$\u001bH\n";
        objectArray[4] = "j ~eCDC\u0019b\u007fA\u0018Y\rr|\n\t^\u001et9W\u000fE\u0018xyCDb\tecM\u0004VW";
        objectArray[5] = "Gx'y;L[b%%!XKan4%PMd4y TXfn\u04a8";
        objectArray[6] = "B\r\u001a#2,^\u0017\u0018\u007f(8N\u0014Sn/+HQ\u000eh4-D\u0011\u001a#\u00026B\u0013\u0018l.\nH\u000b\td.>";
        objectArray[7] = "\u0003oQg{\u001b\u001fuS;a\u000f\u000fv\u0018*f\u001c\t3T g\nB__'m#\rsW.l\u001c.|E,";
        objectArray[8] = "*j\u001e6\u000bv6p\u001cj\u0011b&sW{\u0016q 6\u001bq\u0017gkQ;q\u0017g$z\u0015}";
        objectArray[9] = "&4qz\t9:.s&\u0013-*-87\u0014>,ht=\u0015(g-s-U\u0005\u0002#o";
        objectArray[10] = "e\u0013dzX\u0016y\tf&B\u0002i\n-7E\u0011oOp1^\u0017c\u000fdzd\u0016g\u0003f&y\u0006~\u0015j:M";
        objectArray[11] = "e7\f$q+y-\u000exk?i.Eio7o+\u001f$b.ck\rob*\u007f7\u000e$n1n0\u0007o-\u0013e!\u001eff";
        objectArray[12] = "\n\u0016H\u0019ZI#/T\u0003X\u00159;D\u0000\u0013\u0004>(BEN\u0002%.N\u0005ZI\u0002?S\u001fT\t6a";
        objectArray[13] = "%42\u0000X~9.0\\Bj)-{MEy/h6AGf+(1\u0000Ky-38KD\u007fd\u0015!\\Ce-\u00054^^~8#";
        objectArray[14] = "\u001ch&q}]\u0017g7>\u0000E\u0004`>w";
        objectArray[15] = "a-c$\u0012\"}7ax\b6m4*i\f>k1p$\u043f";
        objectArray[16] = "\u00079X\u007f<]\u001b#Z#&I\u000b \u00112\"A\r%K\u007f'E\u0018'\u0011\u0151";
        objectArray[17] = "\r#ks\u0014g\u00119i/\u000es\u0001:\">\t`\u0007\u007f\u007f8\u0012f\u000b?ks#|\u0017<_8\u0012f\u000b?k";
        objectArray[18] = "\t8)qWU\u0015\"+-MA\u0005!`<JR\u0003d=:QT\u000f$)qkU\n&\u001d:QT\u000f$)";
        objectArray[19] = "u\u001aAZiqi\u0000C\u0006sey\u0003\b\u0017wm\u007f\u0006RZztsF@\u0011zpo\u001aCZvk~\u001dJ\u00115Iu\fS\u0018~G{\u001cC\u0013tvc";
        objectArray[20] = "\u0000\u001e\bt\u0013\u000e\u000b\u0011\u0019;\u007f\r\u0005\u0013\u001btS";
        objectArray[21] = ".\u000bS>\u0019\u00112\u0011Qb\u0003\u0005\"\u0012\u001as\u0007\r$\u0017@>\n\u0014(WAyE!-\u001cYu\u0005\u0010\u0003\u0018Gu";
        objectArray[22] = "q\b!/Sem\u0012#sIq}\u0011hbMy{\u00142/H}n\u0016h\u0526";
        objectArray[23] = "\u00197/ue\u001e\u0007?5:(\u0004\u001d5,f9\u000e\u001d\"wW$\u001b\n\u00197C9\u0002\u00073\u0018f9\n\n\u001a0g?";
        objectArray[24] = "P\u001f0;jcL\u00052gpw\\\u0006yvt\u007fZ\u0003#;q{O\u0001y\u04b5";
        objectArray[25] = "A$i%\n3]>ky\u0010'M= h\u0014/K8z%\u00196Gx{bV.[2 C\r\"f7`o\u0014#\\\u0014ox\u001d";
        objectArray[26] = "e\u001eVsT\u0015{\u0016L<\u001c\u0015a\u001cT{\u0015\u000e!<O|\t\u0015b\u001aR";
        objectArray[27] = "]^N4b\rADLhx\u0019QG\u0007y|\u0011WB]4y\u0015B@\u0007\u01eb";
        objectArray[28] = "\u001csV8`@\u0002{Lw\u0002\\\u0005f";
        objectArray[29] = "\u000bwK\u001e\u0000\\\u0017mIB\u001aH\u0007n\u0002S\u001e@\u0001kX\u001e\u0013Y\r+IF\u0017G\u0010v\u0002B\u0017G\u0000`^\u001e7_\u0001kXb\u0017G\u0000`^\u00026";
        objectArray[30] = "\fm\r]{\u0003\u0010w\u000f\u0001a\u0017\u0000tD\u0010e\u001f\u0006q\u001e]h\u0006\n1\u0018\u0016g\u0012\u0006mD!l\u0018\u0007z\u00180f\u0018\u0017z\u0012\u0007";
        objectArray[31] = Double.TYPE;
        HUD.listOfString_2[31] = "java/lang/Double";
        objectArray[32] = "\\\u001fE&\u00184@\u0005Gz\u0002 P\u0006\fk\u0006(V\u0003V&\u0003,C\u0001\f\u02a3";
        objectArray[33] = "t8)Lw{h\"+\u0010mox!`\u0001ig~$:Ld~rd<\u0007kj~8`+Wku.+\u0010dlw/|&";
        objectArray[34] = "j\u0003\u0014=\u0003\u0012j\u0003\u0003a\u000f\u001dpH\u0003\u007f\u000f\bw9Q&_";
        objectArray[35] = "\u001e\faJEz\u001e\fv\u0016Iu\u0004Gv\bI`\u00036&R\u0011&";
        objectArray[36] = "((;\u0006%y429Z?m$1rK;e\"4(\u0006>a76r\u0271";
        objectArray[37] = "r?\u000bAp\u001c[\u0006\u0017[r@A\u0012\u0007X9QF\u0001\u0001\u001ddW]\u0007\r]p\u001cz\u0016\u0010G~\\NH";
        objectArray[38] = "#sC%&]?iAy<I/j\nh8A)oP%5X%/Qbz\\$dInza\u0018iAf1";
        objectArray[39] = ".W^\u001c~22M\\@d&\"N\u0017Q`.$KM\u001cm7(\u000bL[\"0(K]]{i\u0016LWVc0\tDWV`\"3gXAi";
        objectArray[40] = "R`hn\toNzj2\u0013{^y!#\u0017sX|{n\u001ajT<z)U_Qwb%\u0015nusa$\u0017\u007fOPn3\u001e";
        objectArray[41] = "\u0004\u001f\\`h%\u0004\u001fK<d*\u001eTK\"d?\u0019%\u001b\u007f5";
        objectArray[42] = "\u001fW\u000b2|0\u001fW\u001cnp?\u0005\u001c\u001cpp*\u0002mK/&";
        objectArray[43] = "G/.yFw[5,%\\cK6g4XkM3=yUrAs\u000e;[`I1:";
        objectArray[44] = "\u00189R8\u001c\u0004\u00189Ed\u0010\u000b\u0002rEz\u0010\u001e\u0005\u0003\u0017&C]O";
        objectArray[45] = "TK\u0010\u0006<\u001e_D\u0001IT\u001eQK\u0012";
        objectArray[46] = Float.TYPE;
        HUD.listOfString_2[46] = "java/lang/Float";
        objectArray[47] = "Y^7G3 ED5\u001b)4UG~\n-<SB$G %_\u0002#\f5!_B7G\u0002:ZC\":$!BE>\u000e";
        objectArray[48] = "U19.P\t^>(a:\nJ2#*";
        objectArray[49] = "A1z=\u0010JJ>krwH_5k9L";
        objectArray[50] = Integer.TYPE;
        HUD.listOfString_2[50] = "java/lang/Integer";
        objectArray[51] = "\u0011;==S\u0016\f.e\u001f\u0012\u001b\u0014(";
        objectArray[52] = "\u0003G-2}r\u001f]/ngf\u000f^d\u007fcn\t[>2fj\u001cYdW";
        objectArray[53] = "\u001b\u0002T\rDy\u0007\u0018VQ^m\u0017\u001b\u001d@Ze\u0011\u001eG\r_a\u0004\u001c\u001d\u022e";
        objectArray[54] = "\u001d\u000eq\u0019s?\u0003\u0006kV;?\u0019\fs\u00112$Y-h\u00171/\u0016\u0001T\r-:\u001b\u0006b\n";
        objectArray[55] = "p\u0004\u0018USHp\u0004\u000f\t_GjO\u000f\u0017_Rm>]J\b\u0012-";
        objectArray[56] = "\u001cU.iEO\u001cU95I@\u0006\u001e9+IU\u0001oiv\u001d";
        objectArray[57] = "V<w`ykH4m/\u001ejY/`u8l";
        objectArray[58] = "QFqY!kM\\s\u0005;\u007f]_8\u0014?w[ZbY2nW\u001ap\u00122jKFsY;kZ\u001a^\u00027[RQ{\u0012=j";
        objectArray[59] = "%\u0011\u0002\u0001'69\u000b\u0000]=\")\bKL:1/M\u0006@8.+\r\u0001\u0001\u0014!9\u0017\u0017N67\t\f\bB4-.";
        objectArray[60] = "\u001e\nT/\tQ\u0015\u0005E`h_\u001e\u000eA:";
        objectArray[61] = "pv\u007fH`~ll}\u0014zj|o6\u0005~bzjlH{foh6\u0175";
        objectArray[62] = "\t6\u0014OVd\u0015,\u0016\u0013Lp\u0005/]\u0002Hx\u0003*\u0007OM|\u0016(]\u0125";
        objectArray[63] = "\u0015W\u001ch`=]H\u000f1\u000e6CX+*d\u0004BH\f6h0T4\b,0%AD\f6bb/\r\u000e4h<\u0016Z@3e_";
        objectArray[64] = "\u0019\"$3\u0012\u0003Vu,mt\u0005\u0000!7<3\u0015i!73\u0006\u001b\u0007)0.M{\u0019\"$3\u0012\u0003Vu,mt";
        objectArray[65] = "\u0007N\b\u0017dw\u0013\u001aV\u0013\t2\u001fNM\u0015N\"vX\u0001Bmv\u0013\u001a\u000b\ntL\u0007N\b\u0017dw\u0013\u001aV\u0013\t";
        objectArray[66] = "\r]^'/(RN\u000e}\u0016RcX\\~,,\u001f\\\u0001&q\u0011";
        objectArray[67] = "u\u007f`)\t9w>e8n\u0563\u001cf!2T.b\u007fs8T\\";
        objectArray[68] = ":f\u001d\u0017F!ry\u000eN(,my/AL>m\u0005H\u0016\u0018{qk\tVG\":\u0005";
        objectArray[69] = "A<\u0005!\u001e\u0005WoI|}@JbY(\u0007:DxL!\u0019JV?D*}\u0003YgS&DT\u0017`^E";
        objectArray[70] = "4,\u00026/\u0014r$\u000f\"H\u001a\u000fjU0%S7)\u0000;t";
        objectArray[71] = "*$,\u000b3\u0010l,!\u001fT\u04ea\u0011b{\r9W)!.\u0006h";
        objectArray[72] = "}cn\u0012BR;kc\u0006%\u049aF%9\u0014H\u0015~fl\u001f\u0019";
        objectArray[73] = "&)Q|Q\u001d!hL7\u0006aX_xMRYx \f1U\u0018ek[";
        objectArray[74] = "\u0016\u0015\re\nkP\u001d\u0000qm\u026a-SZc\u0000,\u0015\u0010\u000fhQ";
        objectArray[75] = "\u0001E\u001cr\u0019e\u0003\u0004\u0019c~\u0111h]\u001am\u0015?X\r\u00130\u000e\u0000";
        objectArray[76] = "\u0007\u0019j\u0001C\u0013A\u0011g\u0015$\u0424<\u0013m\u0003\u001f\bU\u0003<\r\u001a";
        objectArray[77] = "JIR\u000f\u0007\fN\u0001O\u000e\u001a6\u0016\u001eHR\u0003Z$L\u000e\r[\bsJ]J\u0004\fOK\u000eQ\u00026";
        objectArray[78] = ".\"4Y%(h*9MB\u04f6\u0015g9O-<.diV;";
        objectArray[79] = "K\u0003n\u0019\u0014JH\u0005y\u001b\u0017+2fPe\u0016\u0013\u0000G'\u0004\u0015\u0015\u0017E$";
        objectArray[80] = "\t~\u0002\u000f!\u0006Ov\u000f\u001bF\u044928U\t+A\n{\u0000\u0002z";
        objectArray[81] = "\u0004{\u0014 1YVuE8M\u000e\u000erO4$\u00027|O$ dP|S9wXQ/H?M";
        objectArray[82] = "/\u000eCL7^-OF]P\u00efF\u0019V\u00022\u0002\u007fFERh;";
        objectArray[83] = "\u0005l+4BX\u000b}we&\u000e4dv5MG^d 8J\"]6qbCH]`|e&";
        objectArray[84] = "\u0001\u0017wC#@\u001f\u0018:\u0014\u001aB\u0016\u000f+I`8\u0018\u0015>@~H\nR6K\u001a\\\u0006\u000b5DtT\u0001\u0016~$~E\u0019\u001b'JvB\u0004PG\u001dd[\u001d\n~J*\\\u0010i";
        objectArray[85] = "7~;|3:5?>mT\u04b6^m/a1a3g+cd_";
        objectArray[86] = "x\u0001p#U\u007f|XncW\u0010/Zc7\u0003Gx\u000b2io)(CniS({Xh";
        objectArray[87] = "\u0002\n(0G\u0015D\u0002%$ \u02479\u001b)7G\u0013^\b.%I";
        objectArray[88] = "=\u001b@b\t\u0011{\u0013Mvn\u01e4\u0006^Mt\u0001\u0005=]\u001dm\u0017";
        objectArray[89] = "5i>\u0012+014fO\u0016-&:\u007fAj+ W<\u0013fv<iaI\u007f|kW";
        objectArray[90] = "qWu\u000f6-7_x\u001bQ\u03d7JFt\b6+-Us\u001a8";
        objectArray[91] = "p\u0014^iFgm\b\u001dk)#}\u0010.yG1m\b\u001eLN#q\u0010\u0003sO#\u0010U\u001cwO;)\u0002RpBX";
        objectArray[92] = "tTGK\u000bx&Z\u0016Sw;p^\u0005_0+\u0019\u0003\u0011J\u0017\u007f%\u0002BQ\u0011EtTGK\u000bx&Z\u0016Sw";
        objectArray[93] = "\u000eW?\u0001\u001eHH_2\u0015y\u00d05]8\u0003BS\\Mi\rG";
        objectArray[94] = "Cd#YD\u001a\u0005l.M#\u0161x\"t_N]@a!T\u001f";
        objectArray[95] = "\u0016y7\u0014wz\u000f+=\u0014\u0005k\u001b;\u0001Och\u00118%rei\u0013*^Wxd\t!/^gu\u000bG";
        objectArray[96] = "<\"MQzhz*@E\u001d\u0513\u0007g@Gr|<d\u0010^d";
        objectArray[97] = "X%vQYp\u001e-{E>\u023bc`{GQdXc+^G";
        objectArray[98] = "\u0012*OSej\u0011zVE\u000f0KqOQj<Kf\\X\u000f5PxG\\a=We\f<0aWu_\u000731Nc5";
        objectArray[99] = "\u0014,Z\\k\u001b\u0000&\u0006@\u0004L\u000e/\u0000BS\u001cV\u007f\\\u0012\u0004\u001bU$YM>\u001f\u001d9XP";
        objectArray[100] = "cy\u0016@\u0012ijf\u0007Btwwx)^\u0012t}{6V\u0012t~i\f?\u000e(tbJCH!`\u007fv";
        objectArray[101] = "\\uEV+\u000eH\u007f\u0019JDRJg\u001bC(`\u001e&C\u001bDKG{\u001bFyJ\u001du\u0007$}ID}\u0018\u001d*\u0007Cp{";
        objectArray[102] = "\u0018\u0015/\u001e+M\u001aT*\u000fL\u03e0q\u0005)\u0013>O\u0014\u0007h\u0016/";
        objectArray[103] = "\u001eR\u001e\u0017H\u0002\u001a\u000b\u001c\u001aq\u001c\u000eM\u0006\u0012\u001d.]\r_IOy\u0004_\u0001L\u001b\u001f\u0000L\u0017\u000eq";
        objectArray[104] = "rq]\u0018]Ur-\\\u0017,@\u001c \u0004[G\tv RV@lur\u0003\fI\u0006u$\u000e\u000b,";
        objectArray[105] = "o05@rT{+i86Wv\blW\"^g8\u000b\u0001$Bjn7\u0000wYlT2F.\\ime\b)Q\n";
        objectArray[106] = "\u001e3>z\u0003K\u00111tkf\u0019\u0010$\u0015j\u0000\u001a\u0010\"\u0004`\u0000\n\u0010(3\u0007\u0005\n\u0004<+w\u0017M\f7O";
        objectArray[107] = "A6]h\u0013C\u0007>P|t\u01acz<ZjOX\u0013,\u000bdJ";
        objectArray[108] = "B\u0003\u0005/MH\u0004\u000b\b;*\u00deyER)G\u000fA\u0006\u0007\"\u0016";
        objectArray[109] = "t0h`u\u000b28et\u0012\u0417Ov?f\u007fLw5jm.";
        objectArray[110] = "\u0016Y\u0012wMHFY\u001761VGW!&WA*\u0016\u001b+\u000eM\u0016J\b Z-\u0014\u001b\u000fvRMFF\u001191\u0014TH\r$\bC\u001aO\u0000G";
        objectArray[111] = "\nBpm\b{LJ}yo\u01fb1\u0004'k\u0002<\tGr`S";
        objectArray[112] = "@<\u000epVQ\u0007aXpDa\u0003l\u000b+O\u001d\u0014{?7^*\u001ed\u0001#R\ry8Y \u000e\u0003I\u007f\u0004v\u000e\u0011y8\u001a)R\u0002@oT._a";
        objectArray[113] = ".63[u`3*pY\u001a#/%l&#!-(l\u001fto*%\u000f";
        objectArray[114] = "cz\u0012i]^a;\u0017x:\u0565\nf]zQXj2\u0016}T;";
        objectArray[115] = "(\u0012[\u001eI]n\u001aV\n.J\u0013\u000e\u001eBOCy\u0019\u0004\u0000\u0014#u\u0010V\u0013NIb\n\u0014H.";
        objectArray[116] = "\u000e\u001a\n)L.\n\t\u001ck&-\u0004\b\rwJ\u001fPIQ(\u0019HP\n\u000evEq\u0007D\t{&";
        objectArray[117] = "1*\b\u007f\u001cPr/\u0002xm\u02e3ImH*\u0017\u000e9iRxP`";
        objectArray[118] = ".\u001ca7WRsFx=\u0000lqJaq1U)\u0017)|_\u0014iHp71";
        objectArray[119] = "5\tt?\u001e+n\no5cu,9w'\u001feWM{'\u0003.kL(<\u0005\u0014";
        objectArray[120] = "m\u001a\u0004\u0018\u0019(.O\u000fI k<\f0\u0014[q;\u0011\n\u0014\\aQIW\u0017D(m\u000bP\r\u001dyQL\u0004\u001fM)i\u000fQ\u0014\u001c\u0010";
        objectArray[121] = "P\u0014J4Q\u000eQNJ78\u001a\rB\u0013pD\r\u001av\u001fwD\u0001\u0006B\t\u000b@\u001b^W\u001c{D\u0001\f\u0010r2F\u0003\u0006NKe\b\u0004\u000b-";
        objectArray[122] = "]hn<t\u0001\u001b`c(\u0013\u0165fbi>(\u001a\u000fr80-";
        objectArray[123] = "\u0005]\u001e\u000bq\u007fX\b\r\u000fqE\u0284c\u001dUu%^^\u001c\u000f{9<Z\u001fVs&\u0005\rQQ~E";
        objectArray[124] = "q:`o|)ug82A;y~\u0016<*5\u001eec%;+$5 5,U'z83\"lp4?>A";
        objectArray[125] = "mLIX\u0019s0\u0016PRNM4\u001eB$\u0012=(w\u0000\u000b\u0007-nK\u0001X\u001c+T";
        objectArray[126] = "F=\u0002C+YR7^_D\u000e\\>X]\u0013Y\u0002n\u000118\u0000]3^\f9ZS/";
        objectArray[127] = "m4NV\u000eH+<CBi\u03feV%\u0012U\u0004Mk<\u0014Z\u0004";
        objectArray[128] = "\u001e8\u001dK\u000fA\u0007j\u0017K}P\u0013z4\f\u0011\u007f\u0017`\u0018\u0015\u0010E~f\fM\u0000PA{\u0010\u000e\u0002?";
        objectArray[129] = "\u001e}I/#CNt\u00144\u001c\u001c\u0012xz%g\u0012\u0015`I\u001b}\u0015\u0013c[?\u001c\u0011\u0002bD9#J\u0001yND";
        objectArray[130] = "4koj4o5xe0\u0004F\u001cGYGX\r4koj4o5xe0";
        objectArray[131] = "G{\u0018\u0003q>\u0002>Z\u0000\u0012~PfXVUn9}NXizKx[X|\u0000G{\u0018\u0003q>\u0002>Z\u0000\u0012";
        objectArray[132] = ".W-sD\u0012h_ g#\u01d7\u0015]*q\u0018\t|M{\u007f\u001d";
        objectArray[133] = "y\u001bh5\u0002'?\u0013e!e\u0253B]?3\b`z\u001ej8Y";
        objectArray[134] = "\u001c}Y<r\u000f_0D1}\u007fN;V$h\u0012n&^(}\u0019IA\u0002p~EGqE-(EUA";
        objectArray[135] = "\t\u000bR\u0000\u0005\u0017O\u0003_\u0014b\u01572H\u0006\u0014\u0002S\u000eIU\u000f\u0004i";
        objectArray[136] = "+h\to+\u00026tJmDG&vY\u007f>p/}P\u007f\"A0\u0010Vn=Y/`D)5RKtHp6]%|Om}=/mW`$S'jJ+D\u00045sSq}S{t^\u0012";
        objectArray[137] = "N2\u0006\u0010NcS,\u001f\u0011(\\|\u0010>'(q_5\u0018\fHlA,\u0019";
        objectArray[138] = "i~Qj#P}t\rvL\u0007s}\u000bt\u001bP,!W\u0018uSl`Uwq\nr W";
        objectArray[139] = "V\n&;xkR\u00190y\u0012h\\\u0018!e~Z\bYz3,\rX_}iwgX\tpn\u00124O\u0007'a+c\u0001\u0000*\u0002";
        objectArray[140] = "_\u0001\u001cF+cK\u001a@>uvf\u0002MQp`Ve\u001bWlm\u0000Y\u001a\u0004wk:";
        objectArray[141] = "\u000eT~>qyHTt'Ma\u0018ne3sv\u001cWq9/j";
        objectArray[142] = "M+D^yUTyN^\u000b\u01b2-,\u0012ZsB\u0017*\u0014\u0014o\u0014-";
        Object[] objectArray2 = objectArray;
        objectArray[143] = "\\Je22P\u001aBh&U\u052eg\f248\u0017_Og?i";
    }

    private static Class calcClass_904(long l, long l2) {
        Class<?> clazz = null;
        int n = HUD.calcInt_1259(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HUD.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2712(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2713(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2714(long l, long l2) {
        int n = HUD.calcInt_1259(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = HUD.calcClass_904(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HUD.calcClass_904(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HUD.calcField_2712(clazz3, string2, clazz2)) != null) {
                    HUD.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HUD.calcField_2713(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HUD.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HUD.calcClass_904(4288162020383306L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2712(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2713(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2714(long l, long l2) {
        int n = HUD.calcInt_1259(l, l2);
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
                clazz3 = HUD.calcClass_904(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HUD.calcClass_904(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HUD.calcMethod_2712(clazz, string, clazz2, n2, classArray2)) != null) {
                        HUD.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HUD.calcClass_904(4288162020383306L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HUD.calcMethod_2713(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HUD.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HUD.calcClass_904(4288162020383306L, 0L);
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

    private static MethodHandle calcMethodHandle_904(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d6' || c == 'J' || c == 'M' || c == '\u00fc') {
                field = HUD.calcField_2714(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HUD.calcMethod_2714(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1266(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HUD.calcMethodHandle_904(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1445(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HUD.class, "calcObject_1265", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HUD.class, "calcInt_1258", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HUD.class, "calcObject_1266", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

