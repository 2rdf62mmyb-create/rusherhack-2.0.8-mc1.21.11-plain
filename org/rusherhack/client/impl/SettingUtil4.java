/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.BOTTOMMode;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.HORIZONTALVERTICALMode;
import org.rusherhack.client.impl.IModuleUtil;
import org.rusherhack.client.impl.ListHudElementUtil4;
import org.rusherhack.client.impl.RIGHTBOTTOMMode;
import org.rusherhack.client.impl.ScaledElementBaseUtil;
import org.rusherhack.client.impl.ScreenUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WindowUtil3;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class SettingUtil4
extends ThemeBase {
    private final NumberSetting<Float> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    public static final BooleanSetting CONST_3918;
    private final EnumSetting<BOTTOMMode> enumSetting;
    public static final BooleanSetting CONST_3920;
    public static final BooleanSetting CONST_3921;
    public static final BooleanSetting CONST_3922;
    private Object object;
    private final BooleanSetting booleanSetting;
    public static final NumberSetting<Integer> CONST_3925;
    public static final boolean CONST_3926;
    private final NullSetting nullSetting;
    public static SettingUtil4 settingUtil4;
    public static final BooleanSetting CONST_3929;
    private Object object_1;
    private final WindowUtil3 windowUtil3;
    private final BooleanSetting booleanSetting_1;
    public static final NumberSetting<Float> CONST_3933;
    private final Timer timer;
    public static final BooleanSetting CONST_3935;
    private static final NullSetting CONST_3936;
    public static final EnumSetting<HORIZONTALVERTICALMode> CONST_3937;
    public static final BooleanSetting CONST_3938;
    public static final NumberSetting<Integer> CONST_3939;
    private final NumberSetting<Integer> numberSetting_2;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private static final NullSetting CONST_3943;
    private static boolean boolValue;
    private final ListHudElementUtil4 listHudElementUtil4;
    private final IModuleUtil iModuleUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST)
    private void setEventRender2D(EventRender2D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static /* synthetic */ void lambda$static$0(Boolean bl) {
        long l = longValue ^ 0x5CADB11A1BE0L;
        boolValue = 3 & 5;
    }

    private void doclass_332_14(GuiGraphics object, String string, double d, double d2, float f) {
        block10: {
            List<String> list;
            IRenderer2D iRenderer2D;
            Matrix3x2fStack matrix3x2fStack;
            String[] stringArray;
            block9: {
                double d3;
                double d4;
                SettingUtil4 settingUtil4;
                block12: {
                    double d5;
                    double d6;
                    block11: {
                        Iterator<String> iterator;
                        long l = longValue ^ 0x6C4A55B89A9L;
                        stringArray = HORIZONTALVERTICALMode.getStringArray_20();
                        settingUtil4 = iFontRenderer;
                        if (!((Boolean)settingUtil4.booleanSetting.getValue()).booleanValue()) {
                            return;
                        }
                        matrix3x2fStack = object.method_51448();
                        iRenderer2D = RusherHackAPI.getRenderer2D();
                        IFontRenderer iFontRenderer = RusherHackAPI.fonts().getFontRenderer();
                        double d7 = Globals.Minecraft.method_22683().method_4486();
                        list = (Boolean)settingUtil4.booleanSetting_3.getValue() != false ? iFontRenderer.splitString(string, d7 / (double)f / 4.0) : List.of(string);
                        d4 = 0.0;
                        d3 = 4.0;
                        Iterator<String> iterator2 = iterator = list.iterator();
                        while (iterator2.hasNext()) {
                            String string2 = iterator.next();
                            d4 = Math.max(d4, iFontRenderer.getStringWidth(string2) + 10.0);
                            d3 += iFontRenderer.getFontHeight() + 1.0;
                            if (stringArray == null) {
                                iterator2 = iterator;
                                continue;
                            }
                            break block9;
                        }
                        d6 = d + d4 * (double)f;
                        d5 = d7;
                        if (stringArray != null) break block11;
                        if (!(d6 > d5)) break block12;
                        double d8 = d;
                        d6 = d8;
                        d5 = d8 + d4 * (double)f - d7;
                    }
                    d = d6 - d5;
                }
                matrix3x2fStack.pushMatrix();
                matrix3x2fStack.translate((float)d, (float)d2);
                float f2 = f;
                matrix3x2fStack.scale(f2, f2);
                matrix3x2fStack.translate(0.0f, 6.0f);
                iRenderer2D.begin((GuiGraphics)object, iFontRenderer);
                iFontRenderer.setDefaultShadowState((Boolean)CustomFont.customFont.booleanSetting_3.getValue());
                iRenderer2D.drawRectangle(0.0, 0.0, d4, d3, 1.0f, ColorUtils.transparency(Color.BLACK.getRGB(), (int)((Integer)settingUtil4.numberSetting_2.getValue())), settingUtil4.getPrimaryColor().getRGB());
            }
            matrix3x2fStack.translate(6.0f, 3.0f);
            double d9 = 0.0;
            object = list.iterator();
            Object object2 = object;
            while (object2.hasNext()) {
                string = (String)object.next();
                if (stringArray == null) {
                    object2 = object;
                    iFontRenderer.drawString(string, 0.0, d9, -1);
                    d9 += iFontRenderer.getFontHeight() + 1.0;
                    continue;
                }
                break block10;
            }
            iRenderer2D.end();
            matrix3x2fStack.popMatrix();
        }
    }

    public IModuleUtil getIModuleUtil() {
        long l = longValue ^ 0x17B5B040011BL;
        return this.iModuleUtil;
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        block2: {
            boolean bl;
            block1: {
                Object object2;
                long l = longValue ^ 0x718936D6EEE9L;
                String[] stringArray = HORIZONTALVERTICALMode.getStringArray_20();
                SettingUtil4 settingUtil4 = object2;
                object2 = object;
                object = settingUtil4;
                bl = boolValue;
                if (stringArray != null) break block1;
                if (bl) break block2;
                float f = ((Float)ClickGUI.CONST_1728.getValue()).floatValue() - 1.0f;
                bl = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
            }
            if (bl) {
                CONST_3922.setValue((2 & 5) != 0);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SettingUtil4.longValue = VectorUtil.calcUtil3_2(-4472471207120611121L, -8391766663675032455L, MethodHandles.lookup().lookupClass()).calcLong_10(149614875292646L);
                        var20 = SettingUtil4.longValue ^ 138649432476394L;
                        SettingUtil4.listOfObject = new Object[194];
                        SettingUtil4.listOfString_2 = new String[194];
                        SettingUtil4.doVoid_1058();
                        SettingUtil4.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[41];
                        var16_4 = 0;
                        var15_5 = "\u00ca|&\u00d8\u0080\u00ca&\u00db~\u00aa\u0096\u00b4\u00ae\u00ed\u001a\"\u0010J\u00e3s\u00d7\u00ab\u00ff\u00a4\u00f7\u00f1s\u00d7\u0002\u00e9\u008c\u00e5\u0084\u0010\u00a1A>\u00ec\u0082W8\u00a2w7n\u00b5p)\"\f8\u00aa\u00bdL2\u00e8+R\u00df\u00f7\u00be<r\u00aeO6\u0004\u000b\u00c9Tl\u008bAP\u009f\u00db\u00cb1I\u00fd\u00e7w[\u00ee\u0096,U\u00b5\u00ef\u0080\u008eu\u0012\u001b%\u0004\u00e2\u00a1\u00ecw\u001b\u001a+jg\u009eNP\n/\u0015\u00caxU\u00ae_\u00cf{d2l\u00c6fo\u00dd\u00e7~\u0005*0'\u00eexU\u001eU\u008d\u0018o\u009b\u00bc\u0081\u0080Z\u0093\u00bb\u00b0\u00f7\u00f7\u00c2\u0086\u00fc\u009f\u001ek9\u00cd\u00e6\u00caz-\u0006\u0092\u00e0J#\u00ad\u00b4\u00d6\u00ce@>\u00d2\u00f8\u0011\u00dd\u00ffa\u00cd\u00f2\u0094\u0018[\u00c5\u009dS\u00ee}(\u0080\u0015\u00dc\u00bd\u001e\u0017X\u00ee\u00d9\u00e5\u00c5z'\u001e\u00b1A\u0089n1\u00a1\"\u00bf\u00f6\u00c8\u00e4\u00e6\u0012\u00d5>\u00b4Pj\u0018\u0004 \u00b7k\u00a2*\u0097\u0010k;\u00ed8DP\u00f3#|\u00c8\u001e\u00a0\u00eb\u00f5MD\u0010\u00dd\u0019\u001bK\u00eb\u00c6\u009c\u00f0-\u0089\u00e3\u00c4\u00a4\b\u00d6-\u0010\u001b\u00ae\u00aega@\u008cT\u00e5\u009dQ!\u00adYs\u00a9\u0018\u0082\u00af6Q\u0086\u0005\u009d\u0087\u00d8\u00a2\u00a1\u00c58\u00ed\u00a1\u00be\u00b9\u0017\u00da\u00fa\u0083\u00ce\u00a75\u0010\u00f4/\u001a\u00e5d0\u001f\u00c1m\u00cb\u00a9\u00ac\u00f9l\u00ad\u0004P\u0014\u0089\f\u000f\u00ba0UL;ox\u00edP\u00f1\u001b\u00d7^\u00fa\u00114\r@\u000e\u00fa\u001d\u008a\u008d\u008fn{\u00b2\u00b7\u0004\u008f\u0095~\u0085R\u00d2\u00aa\u00b5\u00cf\u00e9\u008a\u00cb\u00b0\u00ae\u009ds\u00c0\u008ch'\u008f\u00c4\u000f\u0093g_\u00db\u0007\u00fd\u0086I\u0005\u0002\u009f4&D:\u0089 \u00d0\u00d4\u0010\u00a3|\u0002A8t\u00fd\u0081V\u00f4}+\u001d\u0084\u0088DR\u000fY5\u008c\u00fc4\u00865\u00a1\u0005v8\u00b1\u00def\u0080\u00b3\u00e9\u0019\f\u0006&\u0010B\u000b\u00e3\u00f3\u00be5^\u00d1\u001b)\u00a8\u00cd\u0089^\u0081g$\u0001\u00d8\u00f8\u00f4\u0018\u00fekV\u00c1I\u0093\u00b4\u00ffYs\u008dppm5\u008e\f\b\u0016\u000f\\y,\u00b3\u0018q`\u00ec\u001f\u00fe\u008c\u00c2\u00fd\u00b3\u00de\u0092\\\u00a1\u0097\u0091\u00df\u00d8\u009d\u00ca\u00f7\u00ecN\u00c3\u00f9\u0018X\u0087\u00c9\u0081\u00f2\u00cc\u0087\u00d9R+2\u00a7]^+\u00a0\u0011\u0006G\\\u00a6\u00cfe\u00d9 \r\u00ec\u001a\u001atg\u0083\u008d^\u008b\u00f8\u00f0\u001d\u00ac\u00fa\u00fbZ\u00889\u00d1\n\u00d3`\tC\u00f2\u001b\u00afm\u00be!\u0086 \u00c1\u00ddIh\u00cd\u0010\u00fc\u0089\u0005\u00c8.\u00fet\u0096|\u00acx\u008b\u00ecq\u00be\u00d6\u00d1\u00b4\u0082\u00ef(1\u00ed\u009f\\?\u0018\u008c\u00bb\u00e6\u00cc\u00d2\u00e1\u008a0\u00d0\u0017\f\u00fe\u00a7\u00dck\u00a9\u0083U\u0091\u00fb\u001e\\\u00db8 \u00e0\u00bcB\u0087U\u00c4t\u0005=9\u001d\u00a5\u00e9\u00a7\u00adI\u00b5\u00ef`\u00f3\u00c8-!\u00f3\u00f3\u00bewW\u00a8\\s\u00a7(\u00c8\u0018\u00f2xA9\u00d7}\u00c7\u00f2\u00f4\u00e0\u0090b*\u0018-\u0010\u009f6\u00df\u0005, *\u0096\u00b4\u00f0\u00f0+\u0082Y\u0085\u00b9`q\u00d1\u0012<\u00cf(\u000f\u00d7\u00e4\u00d7\u00fb\n\u00a8$D;\u0094\u00fd\u00cci\u00e3\u00edx[\u00a9\u00d9\u0013\u00f1\u00ddd\u001d\u0096V\u0082\u0082\u00e9+m!\u00e9l/\u0081\u00dcM\u00ef \u00c5\u00a0\u00cd2\u00bfv\u0080\u0080\u00adk\u00dbA5\u0082\u001d\u008e\u00d8-#\u001b\u00ec.6\"\u00b7X_v\u00c4\u001d\u0093\u000f rMh4\u0086BA?\u0094_\u0010\u00b9)\u00b66\u0088\\\u00f5\u00f5\u00af\u0017\u00f5\u00ed\u009f\u00b4\u009f\u00fd\u00c5\u00dag5N\u0010\u00a3S|\u0080\u0093C2_,\u00f1\u00f1\u00d7\u00d7\u00ca\u00a1W0\u00c6\u00a5`c\u00fb\u0092\u00a8HZcK\u00a0x\u00cd\u001c5\u00fd\u00ad\u0093\u0095\u00ec\u00eby\u00cf@\u00e8\u000b.}\u00be#4\u00a9w'\u00a8\u00b6\u00a9\u0087\u008d,\u00d0\u0004\u00ff\u00ed`\u00b1\u00be\u0010\u00cb\u00ea\u008d\u00beU.Y\tL\u0006\u00a5M\u00bb\u00fe\u00ed[(\u00ae\u00f2\u00ef\u00fet_k\u0015\u000b\u00b9\u008c\u00ee,dc/M\u00ba'\u009d\u009b\"\u00ba\u00e2m\u00c3*\u00dbs\u0006Z\u00e8M(3V\u00bfP\u001d\u000e\u0010\u001eK\u009f\u0006\u00bd(9}\u00da y\u0096\u0091\u00eaT\u0090\u0010\u0095\u00fe'\u00bc\u0001\u00b0)\u0098\u0092;\u001fDM\u00c1oK\u00109\u009f\u000e~YY\u008c\u0006\u00ef5\u0003\rv\u00db\u00ccf \u00a8\u00ab\u00c5\u008c\u0089q\u00ef\u00c6\u009e\u0003\u00d7d\u0000Ol\u00e2;\u00fb\u00c6`\u0086\u0012v\u0014\u0085\u0005\u0085\u00a9\u00f48i\"\u0010#\u00c0<\u00ee\u00f2\u00e7~\u0082# `\u00d8u&\u000b-\u0010r\u009c\u00f3\u00ba\u0091i\u00a4\u00f7:FKnw\u00a3\u00b9\u008d \u00a1\u00e9\u00e9\u00f1lO\u0083\u00cc\u0018~2_\u00d5\u001b0^dM\u00bb#>\u00f3l\u00afZ\u00cd\u00cbu\u000f4\u00eep\u0010n}``\u0095r\u00e4\f\u00d0[\u008cm8\u0013\u0083\u00d0(U\u00f0@UQ\u0094\u00b2\u0099c\u00d7\u00da$\u00b9O\u00ad\u0016\u00b9\u0016\u0085!r\u00bd\u00011@\u00c9\u000e\r\u0084\u000e5\u00da\u00f5\u00d2\u00bb\u00977_\u0017\u001f\u0010]#\u00b0h\u00d8\u00c4\u00ff\u00ff\u00b8q\u0084&z\u00915\u00f0\u0010\u00d4\u00e5\u00d1D\u00d4\u0000KE\u001apQ\u00025\u009f\u008dy";
                        var17_6 = "\u00ca|&\u00d8\u0080\u00ca&\u00db~\u00aa\u0096\u00b4\u00ae\u00ed\u001a\"\u0010J\u00e3s\u00d7\u00ab\u00ff\u00a4\u00f7\u00f1s\u00d7\u0002\u00e9\u008c\u00e5\u0084\u0010\u00a1A>\u00ec\u0082W8\u00a2w7n\u00b5p)\"\f8\u00aa\u00bdL2\u00e8+R\u00df\u00f7\u00be<r\u00aeO6\u0004\u000b\u00c9Tl\u008bAP\u009f\u00db\u00cb1I\u00fd\u00e7w[\u00ee\u0096,U\u00b5\u00ef\u0080\u008eu\u0012\u001b%\u0004\u00e2\u00a1\u00ecw\u001b\u001a+jg\u009eNP\n/\u0015\u00caxU\u00ae_\u00cf{d2l\u00c6fo\u00dd\u00e7~\u0005*0'\u00eexU\u001eU\u008d\u0018o\u009b\u00bc\u0081\u0080Z\u0093\u00bb\u00b0\u00f7\u00f7\u00c2\u0086\u00fc\u009f\u001ek9\u00cd\u00e6\u00caz-\u0006\u0092\u00e0J#\u00ad\u00b4\u00d6\u00ce@>\u00d2\u00f8\u0011\u00dd\u00ffa\u00cd\u00f2\u0094\u0018[\u00c5\u009dS\u00ee}(\u0080\u0015\u00dc\u00bd\u001e\u0017X\u00ee\u00d9\u00e5\u00c5z'\u001e\u00b1A\u0089n1\u00a1\"\u00bf\u00f6\u00c8\u00e4\u00e6\u0012\u00d5>\u00b4Pj\u0018\u0004 \u00b7k\u00a2*\u0097\u0010k;\u00ed8DP\u00f3#|\u00c8\u001e\u00a0\u00eb\u00f5MD\u0010\u00dd\u0019\u001bK\u00eb\u00c6\u009c\u00f0-\u0089\u00e3\u00c4\u00a4\b\u00d6-\u0010\u001b\u00ae\u00aega@\u008cT\u00e5\u009dQ!\u00adYs\u00a9\u0018\u0082\u00af6Q\u0086\u0005\u009d\u0087\u00d8\u00a2\u00a1\u00c58\u00ed\u00a1\u00be\u00b9\u0017\u00da\u00fa\u0083\u00ce\u00a75\u0010\u00f4/\u001a\u00e5d0\u001f\u00c1m\u00cb\u00a9\u00ac\u00f9l\u00ad\u0004P\u0014\u0089\f\u000f\u00ba0UL;ox\u00edP\u00f1\u001b\u00d7^\u00fa\u00114\r@\u000e\u00fa\u001d\u008a\u008d\u008fn{\u00b2\u00b7\u0004\u008f\u0095~\u0085R\u00d2\u00aa\u00b5\u00cf\u00e9\u008a\u00cb\u00b0\u00ae\u009ds\u00c0\u008ch'\u008f\u00c4\u000f\u0093g_\u00db\u0007\u00fd\u0086I\u0005\u0002\u009f4&D:\u0089 \u00d0\u00d4\u0010\u00a3|\u0002A8t\u00fd\u0081V\u00f4}+\u001d\u0084\u0088DR\u000fY5\u008c\u00fc4\u00865\u00a1\u0005v8\u00b1\u00def\u0080\u00b3\u00e9\u0019\f\u0006&\u0010B\u000b\u00e3\u00f3\u00be5^\u00d1\u001b)\u00a8\u00cd\u0089^\u0081g$\u0001\u00d8\u00f8\u00f4\u0018\u00fekV\u00c1I\u0093\u00b4\u00ffYs\u008dppm5\u008e\f\b\u0016\u000f\\y,\u00b3\u0018q`\u00ec\u001f\u00fe\u008c\u00c2\u00fd\u00b3\u00de\u0092\\\u00a1\u0097\u0091\u00df\u00d8\u009d\u00ca\u00f7\u00ecN\u00c3\u00f9\u0018X\u0087\u00c9\u0081\u00f2\u00cc\u0087\u00d9R+2\u00a7]^+\u00a0\u0011\u0006G\\\u00a6\u00cfe\u00d9 \r\u00ec\u001a\u001atg\u0083\u008d^\u008b\u00f8\u00f0\u001d\u00ac\u00fa\u00fbZ\u00889\u00d1\n\u00d3`\tC\u00f2\u001b\u00afm\u00be!\u0086 \u00c1\u00ddIh\u00cd\u0010\u00fc\u0089\u0005\u00c8.\u00fet\u0096|\u00acx\u008b\u00ecq\u00be\u00d6\u00d1\u00b4\u0082\u00ef(1\u00ed\u009f\\?\u0018\u008c\u00bb\u00e6\u00cc\u00d2\u00e1\u008a0\u00d0\u0017\f\u00fe\u00a7\u00dck\u00a9\u0083U\u0091\u00fb\u001e\\\u00db8 \u00e0\u00bcB\u0087U\u00c4t\u0005=9\u001d\u00a5\u00e9\u00a7\u00adI\u00b5\u00ef`\u00f3\u00c8-!\u00f3\u00f3\u00bewW\u00a8\\s\u00a7(\u00c8\u0018\u00f2xA9\u00d7}\u00c7\u00f2\u00f4\u00e0\u0090b*\u0018-\u0010\u009f6\u00df\u0005, *\u0096\u00b4\u00f0\u00f0+\u0082Y\u0085\u00b9`q\u00d1\u0012<\u00cf(\u000f\u00d7\u00e4\u00d7\u00fb\n\u00a8$D;\u0094\u00fd\u00cci\u00e3\u00edx[\u00a9\u00d9\u0013\u00f1\u00ddd\u001d\u0096V\u0082\u0082\u00e9+m!\u00e9l/\u0081\u00dcM\u00ef \u00c5\u00a0\u00cd2\u00bfv\u0080\u0080\u00adk\u00dbA5\u0082\u001d\u008e\u00d8-#\u001b\u00ec.6\"\u00b7X_v\u00c4\u001d\u0093\u000f rMh4\u0086BA?\u0094_\u0010\u00b9)\u00b66\u0088\\\u00f5\u00f5\u00af\u0017\u00f5\u00ed\u009f\u00b4\u009f\u00fd\u00c5\u00dag5N\u0010\u00a3S|\u0080\u0093C2_,\u00f1\u00f1\u00d7\u00d7\u00ca\u00a1W0\u00c6\u00a5`c\u00fb\u0092\u00a8HZcK\u00a0x\u00cd\u001c5\u00fd\u00ad\u0093\u0095\u00ec\u00eby\u00cf@\u00e8\u000b.}\u00be#4\u00a9w'\u00a8\u00b6\u00a9\u0087\u008d,\u00d0\u0004\u00ff\u00ed`\u00b1\u00be\u0010\u00cb\u00ea\u008d\u00beU.Y\tL\u0006\u00a5M\u00bb\u00fe\u00ed[(\u00ae\u00f2\u00ef\u00fet_k\u0015\u000b\u00b9\u008c\u00ee,dc/M\u00ba'\u009d\u009b\"\u00ba\u00e2m\u00c3*\u00dbs\u0006Z\u00e8M(3V\u00bfP\u001d\u000e\u0010\u001eK\u009f\u0006\u00bd(9}\u00da y\u0096\u0091\u00eaT\u0090\u0010\u0095\u00fe'\u00bc\u0001\u00b0)\u0098\u0092;\u001fDM\u00c1oK\u00109\u009f\u000e~YY\u008c\u0006\u00ef5\u0003\rv\u00db\u00ccf \u00a8\u00ab\u00c5\u008c\u0089q\u00ef\u00c6\u009e\u0003\u00d7d\u0000Ol\u00e2;\u00fb\u00c6`\u0086\u0012v\u0014\u0085\u0005\u0085\u00a9\u00f48i\"\u0010#\u00c0<\u00ee\u00f2\u00e7~\u0082# `\u00d8u&\u000b-\u0010r\u009c\u00f3\u00ba\u0091i\u00a4\u00f7:FKnw\u00a3\u00b9\u008d \u00a1\u00e9\u00e9\u00f1lO\u0083\u00cc\u0018~2_\u00d5\u001b0^dM\u00bb#>\u00f3l\u00afZ\u00cd\u00cbu\u000f4\u00eep\u0010n}``\u0095r\u00e4\f\u00d0[\u008cm8\u0013\u0083\u00d0(U\u00f0@UQ\u0094\u00b2\u0099c\u00d7\u00da$\u00b9O\u00ad\u0016\u00b9\u0016\u0085!r\u00bd\u00011@\u00c9\u000e\r\u0084\u000e5\u00da\u00f5\u00d2\u00bb\u00977_\u0017\u001f\u0010]#\u00b0h\u00d8\u00c4\u00ff\u00ff\u00b8q\u0084&z\u00915\u00f0\u0010\u00d4\u00e5\u00d1D\u00d4\u0000KE\u001apQ\u00025\u009f\u008dy".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = SettingUtil4.calcString_1085(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0092\u0013\u0017Mu\u00902\u0096\u0016$\u0006\u0080\u0014t\u00e9\u00a8\u0010o\u00e1\u001f\u00ca\u00bc\\\u008c\u00dd\u00a0,\t\u00bb\u00d6\u00e1[S";
                            var17_6 = "\u0092\u0013\u0017Mu\u00902\u0096\u0016$\u0006\u0080\u0014t\u00e9\u00a8\u0010o\u00e1\u001f\u00ca\u00bc\\\u008c\u00dd\u00a0,\t\u00bb\u00d6\u00e1[S".length();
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
                            var18_3[var16_4++] = SettingUtil4.calcString_1085(var19_9).intern();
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
                SettingUtil4.listOfString = var18_3;
                SettingUtil4.listOfString_1 = new String[41];
                SettingUtil4.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00d3\u008e\u0083\u0093\u0007~\u00cb\u009c\u0091\u00a4\u00cf\u008aga\u00ac\u00f9T\u00b1\u00ef\u00dd\u000e\u00bf\u00ceEA\u00fa\u00cf&\f;=\u001e\u00e2\u00b0\u0003F\u00ef\u0012\u00c84\u000e\u00f5J\u00d5\u0002\u00e4\n\u00f4\u00d9\u00cf\u00b0\"\u00fc\u009d\u00b5*\u00fd\u0004\u00cfyp\u0097\u00f5\u009e";
                var5_15 = "\u00d3\u008e\u0083\u0093\u0007~\u00cb\u009c\u0091\u00a4\u00cf\u008aga\u00ac\u00f9T\u00b1\u00ef\u00dd\u000e\u00bf\u00ceEA\u00fa\u00cf&\f;=\u001e\u00e2\u00b0\u0003F\u00ef\u0012\u00c84\u000e\u00f5J\u00d5\u0002\u00e4\n\u00f4\u00d9\u00cf\u00b0\"\u00fc\u009d\u00b5*\u00fd\u0004\u00cfyp\u0097\u00f5\u009e".length();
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
                    var4_14 = "U\u000b\u009a\u00dcj\\\u00ff\u0016.\u00d1Y\u0016q\u00f8,M";
                    var5_15 = "U\u000b\u009a\u00dcj\\\u00ff\u0016.\u00d1Y\u0016q\u00f8,M".length();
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
        SettingUtil4.listOfLong = var6_12;
        SettingUtil4.listOfInteger = new Integer[10];
        2542053255209086633L ^ var20;
        2647758529887979580L ^ var20;
        7887796828369664802L ^ var20;
        SettingUtil4.CONST_3926 = System.getProperty("rusherhack.debugTooltips", "false").equalsIgnoreCase("true");
        SettingUtil4.boolValue = 3 ^ 3;
        3693011980631797705L ^ var20;
        3863861825312107379L ^ var20;
        SettingUtil4.CONST_3922 = new BooleanSetting("DisplayScaling", "Adjusts scale based on monitor resolution", 5 >> 2).onChange((Consumer)(Consumer<Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$static$0(java.lang.Boolean ), (Ljava/lang/Boolean;)V)());
        5456501160930564794L ^ var20;
        SettingUtil4.CONST_3943 = new NullSetting("Panels");
        7028358104927511607L ^ var20;
        2208840489912876419L ^ var20;
        SettingUtil4.CONST_3929 = new BooleanSetting("Dim", "Darkens the un-focused parts of the panel", (boolean)(4 ^ 5));
        1395726730527787490L ^ var20;
        SettingUtil4.CONST_3933 = new NumberSetting<Float>("Percentage", Float.valueOf(0.4f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        3333290819014160844L ^ var20;
        SettingUtil4.CONST_3918 = new BooleanSetting("Outline", (boolean)(3 & 5));
        7186513628568026333L ^ var20;
        8072468362503932726L ^ var20;
        2150888936818413736L ^ var20;
        1581033003510478050L ^ var20;
        SettingUtil4.CONST_3925 = new NumberSetting<Integer>("Height", 350, 100, 500).incremental(10.0);
        2343275164196123407L ^ var20;
        SettingUtil4.CONST_3935 = new BooleanSetting("ExternalPanelLock", (boolean)(3 & 5)).setHidden((boolean)(4 ^ 5));
        2166542689027549547L ^ var20;
        SettingUtil4.CONST_3936 = new NullSetting("Items");
        7494777717458115744L ^ var20;
        SettingUtil4.CONST_3937 = new EnumSetting<HORIZONTALVERTICALMode>("Indicator", HORIZONTALVERTICALMode.VERTICAL);
        8668010316489853645L ^ var20;
        SettingUtil4.CONST_3921 = new BooleanSetting("ScrollClamp", (boolean)(3 & 4));
        8640577594500325064L ^ var20;
        SettingUtil4.CONST_3938 = new BooleanSetting("Blur", (boolean)(2 & 5));
        6995426978557239460L ^ var20;
        SettingUtil4.CONST_3920 = new BooleanSetting("Screen", 3 >> 2);
        6618224001798273170L ^ var20;
        SettingUtil4.CONST_3939 = new NumberSetting<Integer>("Strength", 3, 5 >> 2, 5);
        v15 = new Setting[4];
        v15[3 & 4] = SettingUtil4.CONST_3929;
        v15[2 ^ 3] = SettingUtil4.CONST_3918;
        v15[2] = SettingUtil4.CONST_3925;
        v15[3] = SettingUtil4.CONST_3935;
        SettingUtil4.CONST_3943.addSubSettings(v15);
        v16 = new Setting[2 ^ 3];
        v16[2 & 5] = SettingUtil4.CONST_3937;
        SettingUtil4.CONST_3936.addSubSettings(v16);
        v17 = new Setting[2];
        v17[2 & 5] = SettingUtil4.CONST_3920;
        v17[4 ^ 5] = SettingUtil4.CONST_3939;
        SettingUtil4.CONST_3938.addSubSettings(v17);
        v18 = new Setting[4 ^ 5];
        v18[3 >> 2] = SettingUtil4.CONST_3933;
        SettingUtil4.CONST_3929.addSubSettings(v18);
        SettingUtil4.listOfString[9] = "\u00e8EIP\u009403nq\u00ab{\u00d0@\u00f3\u00a2^";
        SettingUtil4.listOfString[10] = "\u00dd=\u008c\u0082\".\u00d0h";
        SettingUtil4.listOfString[13] = "\u00d6\u00c2(\u00a0KXa{rc&\u00e5<\u00f3\u00a3\u009c";
        SettingUtil4.listOfString[18] = "\u00f8\u00ed\u0097\u00b9\u00eb\u00c9\u00c2\u0086";
        SettingUtil4.listOfString[29] = "\u00a0J9<T\u00c8(\u009d";
        SettingUtil4.listOfString[30] = "\u00d9a\u00cdQ\u00c11tD";
        SettingUtil4.listOfString[31] = "P\u00f7y\u00e5\u00cc\u00f6\u009e\u00e0p/\u00865\u00b9\u00ac\u00c5B";
        SettingUtil4.listOfString[33] = "\u00db\u009df(U\u009f(C";
        SettingUtil4.listOfString[35] = "\u00fe\u00c3\u00ce \u00e1\u00b8\u00c2\u00f7";
        SettingUtil4.listOfString[38] = "\u00bd\nE\u00e65\u0087S\u00ab";
        SettingUtil4.listOfString_2[8] = "java/lang/Void";
        SettingUtil4.listOfString_2[13] = "java/lang/Integer";
        SettingUtil4.listOfString_2[17] = "java/lang/Boolean";
        SettingUtil4.listOfString_2[24] = "java/lang/Float";
        SettingUtil4.listOfString_2[28] = "java/lang/Double";
        SettingUtil4.listOfString_2[55] = "java/lang/Long";
    }

    @Override
    public WindowHandlerBase getWindowHandler() {
        long l = longValue ^ 0xB7483E40565L;
        return this.windowUtil3;
    }

    public SettingUtil4() {
        long l = longValue ^ 0x5B936CE516A6L;
        String[] stringArray = HORIZONTALVERTICALMode.getStringArray_20();
        long cfr_ignored_0 = 0xFCFACA02EBC0529L ^ l;
        long cfr_ignored_1 = 0x279403C3BB1C2A67L ^ l;
        long cfr_ignored_2 = 0x4491F5C67EC40166L ^ l;
        long cfr_ignored_3 = 0xE0466269B5365C4L ^ l;
        long cfr_ignored_4 = 0x63C75D0D82F137B9L ^ l;
        super("Classic", "The default RusherHack theme", new Color(3 & 4, 100, 255, 200));
        SettingUtil4 settingUtil4 = this;
        this.iModuleUtil = new IModuleUtil(this);
        SettingUtil4 settingUtil42 = this;
        settingUtil4.listHudElementUtil4 = new ListHudElementUtil4(this);
        SettingUtil4 settingUtil43 = this;
        this.windowUtil3 = new WindowUtil3(this);
        SettingUtil4 settingUtil44 = this;
        long cfr_ignored_5 = 0x714BE12D5F6BE444L ^ l;
        this.booleanSetting = new BooleanSetting("Tooltips", (2 ^ 3) != 0);
        SettingUtil4 settingUtil45 = this;
        long cfr_ignored_6 = 0x3FCA6E30A6FA1305L ^ l;
        this.numberSetting = new NumberSetting<Float>("Delay", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1f);
        SettingUtil4 settingUtil46 = this;
        long cfr_ignored_7 = 0x21EBFD92FBFBDF6FL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Settings", 3 >> 1);
        SettingUtil4 settingUtil47 = this;
        long cfr_ignored_8 = 0x76820BF586A552F1L ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("Delay", Float.valueOf(0.5f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1f);
        SettingUtil4 settingUtil48 = this;
        long cfr_ignored_9 = 0x6E46ED6CF0FEB229L ^ l;
        this.booleanSetting_3 = new BooleanSetting("TextWrap", (3 & 5) != 0);
        SettingUtil4 settingUtil49 = this;
        long cfr_ignored_10 = 0x3EF4C2F3804560F2L ^ l;
        long cfr_ignored_11 = 0x756A633D4FE333FDL ^ l;
        long cfr_ignored_12 = 0x770748822BD1F3ECL ^ l;
        this.numberSetting_2 = new NumberSetting<Integer>("Opacity", 200, 5 >> 3, 255);
        SettingUtil4 settingUtil410 = this;
        long cfr_ignored_13 = 0x273086EF40266C4AL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Outline", (2 ^ 3) != 0);
        SettingUtil4 settingUtil411 = this;
        long cfr_ignored_14 = 0x4395C4228568292BL ^ l;
        this.nullSetting = new NullSetting("Windows");
        SettingUtil4 settingUtil412 = this;
        long cfr_ignored_15 = 0x336259A3F2D07B41L ^ l;
        this.enumSetting = new EnumSetting<BOTTOMMode>("TaskbarSide", BOTTOMMode.BOTTOM).onChange(object -> {
            block3: {
                block5: {
                    block4: {
                        Object object2;
                        BOTTOMMode bOTTOMMode;
                        String[] stringArray;
                        block2: {
                            long l = longValue ^ 0x2593646FA179L;
                            stringArray = HORIZONTALVERTICALMode.getStringArray_20();
                            bOTTOMMode = object;
                            object = JsonConfigurationUtil.jsonConfigurationUtil.getLinkedHashSetManager().getWindowHandler();
                            object2 = object;
                            if (stringArray != null) break block2;
                            if (!(object2 instanceof WindowUtil3)) break block3;
                            object2 = object;
                        }
                        object = ((WindowUtil3)object2).getWindowUtil2();
                        if (stringArray != null) break block4;
                        if (bOTTOMMode != BOTTOMMode.TOP) break block5;
                        ((ScaledElementBaseUtil)object).setRIGHTBOTTOMMode(RIGHTBOTTOMMode.TOP);
                    }
                    return;
                }
                ((ScaledElementBaseUtil)object).setRIGHTBOTTOMMode(RIGHTBOTTOMMode.BOTTOM);
            }
        });
        String[] stringArray2 = stringArray;
        SettingUtil4 settingUtil413 = this;
        settingUtil413.timer = new Timer();
        this.object = null;
        this.object_1 = null;
        SettingUtil4.settingUtil4 = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.numberSetting_1;
        this.booleanSetting_1.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 >> 2] = this.numberSetting;
        settingArray2[2 ^ 3] = this.booleanSetting_1;
        settingArray2[2] = this.booleanSetting_3;
        settingArray2[3] = this.numberSetting_2;
        settingArray2[4] = this.booleanSetting_2;
        this.booleanSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[3 & 5];
        settingArray3[3 >> 2] = this.enumSetting;
        this.nullSetting.addSubSettings(settingArray3);
        long cfr_ignored_16 = 0x29407A07724E2341L ^ l;
        Setting[] settingArray4 = new Setting[7];
        settingArray4[5 >> 3] = CONST_3922;
        settingArray4[4 ^ 5] = this.booleanSetting;
        settingArray4[2] = CONST_3943;
        settingArray4[3] = CONST_3936;
        settingArray4[4] = this.nullSetting;
        settingArray4[5] = CONST_3921;
        long cfr_ignored_17 = 0x6230C1C862C825B4L ^ l;
        settingArray4[6] = CONST_3938;
        this.registerSettings(settingArray4);
        JsonConfigurationUtil.CONST_4221.subscribe(this);
        if (stringArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public void setObject(Object object) {
        long l = longValue ^ 0x2B9E56848D53L;
        String[] stringArray = HORIZONTALVERTICALMode.getStringArray_20();
        SettingUtil4 settingUtil4 = object2;
        Object object2 = object;
        object = settingUtil4;
        if (stringArray == null) {
            if (CONST_3926 && Globals.Minecraft.screen instanceof ScreenUtil) {
                long cfr_ignored_0 = 0x4FB808C3FB8A3831L ^ l;
                JsonConfigurationUtil.CONST_4230.info(System.currentTimeMillis() + " REQUESTED TOOLTIP: " + String.valueOf(object2));
            }
            ((SettingUtil4)object).object = object2;
        }
    }

    @Override
    public HudHandlerBase getHudHandler() {
        long l = longValue ^ 0x1C02C0DE985FL;
        return this.listHudElementUtil4;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block8: {
            block6: {
                boolean bl2;
                block7: {
                    long l = longValue ^ 0x6F6603E2B0DEL;
                    String[] stringArray = HORIZONTALVERTICALMode.getStringArray_20();
                    SettingUtil4 settingUtil4 = settingUtil42;
                    SettingUtil4 settingUtil42 = object;
                    object = settingUtil4;
                    bl = bl2 = super.deserialize((JsonElement)settingUtil42);
                    if (stringArray != null) break block6;
                    if (!bl) break block7;
                    settingUtil42 = settingUtil42.getAsJsonObject();
                    long cfr_ignored_0 = 0x38D23089DBD721C0L ^ l;
                    bl = settingUtil42.has("panels");
                    if (stringArray != null) break block6;
                    if (!bl) break block7;
                    long cfr_ignored_1 = 0x32F73DA0229A1C8FL ^ l;
                    settingUtil42 = settingUtil42.getAsJsonObject("panels");
                    long cfr_ignored_2 = 0x2B527C4180A4B45AL ^ l;
                    bl = settingUtil42.has("clickgui");
                    if (stringArray == null) {
                        if (bl) {
                            long cfr_ignored_3 = 0x5891BFCA1995A61DL ^ l;
                            ((SettingUtil4)object).getIModuleUtil().deserialize((JsonElement)settingUtil42.getAsJsonArray("clickgui"));
                        }
                        long cfr_ignored_4 = 0x7FF9F7E5E61BF74DL ^ l;
                        bl = settingUtil42.has("hud");
                    }
                    if (stringArray != null) break block6;
                    if (bl) {
                        long cfr_ignored_5 = 0x64AA432B6C9BA064L ^ l;
                        ((SettingUtil4)object).getHudHandler().getHudManagerPanel().deserialize((JsonElement)settingUtil42.getAsJsonArray("hud"));
                    }
                }
                bl = bl2;
            }
            if (!Setting.isEnabled_2549()) break block8;
            HORIZONTALVERTICALMode.setStringArray_20(new String[4]);
        }
        return bl;
    }

    private static IdentifierException calcclass_151_502(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1085(byte[] byArray) {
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

    private static String calcString_1086(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2027;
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
            SettingUtil4.listOfString_1[n2] = SettingUtil4.calcString_1085(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1326(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SettingUtil4.calcString_1086(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1515(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1320(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3743;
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
            SettingUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1321(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = SettingUtil4.calcInt_1320(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1516(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1322(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 40;
            case 2 -> 1;
            case 3 -> 16;
            case 4 -> 50;
            case 5 -> 44;
            case 6 -> 41;
            case 7 -> 4;
            case 8 -> 22;
            case 9 -> 26;
            case 10 -> 33;
            case 11 -> 30;
            case 12 -> 42;
            case 13 -> 31;
            case 14 -> 62;
            case 15 -> 13;
            case 16 -> 63;
            case 17 -> 24;
            case 18 -> 14;
            case 19 -> 6;
            case 20 -> 27;
            case 21 -> 32;
            case 22 -> 9;
            case 23 -> 28;
            case 24 -> 34;
            case 25 -> 12;
            case 26 -> 15;
            case 27 -> 46;
            case 28 -> 3;
            case 29 -> 11;
            case 30 -> 47;
            case 31 -> 55;
            case 32 -> 57;
            case 33 -> 48;
            case 34 -> 54;
            case 35 -> 20;
            case 36 -> 19;
            case 37 -> 56;
            case 38 -> 53;
            case 39 -> 58;
            case 40 -> 52;
            case 41 -> 39;
            case 42 -> 21;
            case 43 -> 59;
            case 44 -> 49;
            case 45 -> 10;
            case 46 -> 17;
            case 47 -> 2;
            case 48 -> 60;
            case 49 -> 0;
            case 50 -> 29;
            case 51 -> 23;
            case 52 -> 43;
            case 53 -> 35;
            case 54 -> 18;
            case 55 -> 5;
            case 56 -> 61;
            case 57 -> 51;
            case 58 -> 37;
            case 59 -> 25;
            case 60 -> 8;
            case 61 -> 38;
            case 62 -> 36;
            default -> 45;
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
        SettingUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1058() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ":|@m\u001a-&fB1\u000096e\t \u000410`Sm\u00015%b\t\u0507";
        objectArray[1] = "\u0011R\f<{*\rH\u000e`a>\u001dKEqe6\u001bN\u001f<`2\u000eLE\u00dc";
        objectArray[2] = "<n\fy\u001b\u000b t\u000e%\u0001\u001f0wE4\u0006\f62\u001e#\u0000\u0012 2;6\u0000\f";
        objectArray[3] = ",\b\u0019K#L'\u0007\b\u0004^T4\u0000\u0001M";
        objectArray[4] = "\u0002B@\u0018\u0004@\u001eXBD\u001eT\u000e[\tU\u0019G\b\u001eTS\u0002A\u0004^@\u00183[\u0018]tS\u0002A\u0004^@";
        objectArray[5] = "\fc]'//\u0012kGhg/\ba_/n4HAD(r/\u000bgY";
        objectArray[6] = "Eez3@oY\u007fxoZ{I|3~]hO9nxFnCyz3a\u007f^ctsU";
        objectArray[7] = "J77'$\nc\u000e+=&Vy\u001a;>mG~\t={0Ae\u000f1;$\nB\u001e,!*Jv@";
        objectArray[8] = Void.TYPE;
        SettingUtil4.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "\b\u0003X&\u0003j\u0014\u0019Zz\u0019~\u0004\u001a\u0011k\u001em\u0002_Lm\u0005k\u000e\u001fX&3p\b\u001dZi\u001fL\u0002\u0005Ka\u001fx";
        objectArray[10] = "\u0017'}caf\u000b=\u007f?{r\u001b>4.|a\u001d{\u007f;v}\f{_;v}\f\u0017o>";
        objectArray[11] = "xJn3V\u0016sE\u007f|7\u0018xN{&";
        objectArray[12] = "Zv\u0003sonQy\u0012<\blDr\u0012w3";
        objectArray[13] = Integer.TYPE;
        SettingUtil4.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "0aq4,)0afh &**fv 3-[4/p";
        objectArray[15] = "EB\u0015NvHYX\u0017\u0012l\\I[\\\u0003kOO\u001e\u0001\u0005pIC^\u0015NJHGR\u0017\u0012WX^D\u001b\u000ec";
        objectArray[16] = "i@\u0002\u001d\u001diuZ\u0000A\u0007}eYKP\u0000nc\u001c\u0016V\u001bho\\\u0002\u001d!ij^6V\u001bho\\\u0002";
        objectArray[17] = Boolean.TYPE;
        SettingUtil4.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "D>E>\u0000NX$Gb\u001aZH'\fs\u001dINbDu\u0013O^>G>;}N-Ve\u0000^h#Lv\u001b\\^>Cr\u001e^";
        objectArray[19] = "f\fn:P7O5r RkU!b#\u0019zR2dfD|I4h&P7n%u<^wZ{";
        objectArray[20] = "a\u0010\u0019\u0002Rh}\n\u001b^H|m\tPOLtk\f\n\u0002\u047f";
        objectArray[21] = "\t\u000eK0({\u0015\u0014Il2o\u0005\u0017\u0002}6g\u0003\u0012X03c\u0016\u0010\u0002\u03d0";
        objectArray[22] = "R\nL:O\u0003'*G5^LZ2T2W\u00052";
        objectArray[23] = "\u001fX7-\rC\u0014W&beC\u001aX5";
        objectArray[24] = Float.TYPE;
        SettingUtil4.listOfString_2[24] = "java/lang/Float";
        objectArray[25] = "IlCT\u0010\u0012UvA\b\n\u0006Eu\n\u0019\r\u0015C0E\u0014\u000b\nGjM\u0015\fIgpM\u0017\u0003\u0013OqJ";
        objectArray[26] = "Tr\u0011d\u0007a_}\u0000+kbQ\u007f\u0002dG";
        objectArray[27] = ".{=8+J2a?d1^\"btu5V$g.80R1et\u017d";
        objectArray[28] = Double.TYPE;
        SettingUtil4.listOfString_2[28] = "java/lang/Double";
        objectArray[29] = "\f]Tu`\u0006\u0010GV)z\u0012\u0000D\u001d8~\u001a\u0006AGu{\u001e\u0013C\u001d\u0513";
        objectArray[30] = "\u001cEy]\u0014!\u001e[0>\u001f:\u0001^f@\u0006|\u0015dj\u0012\u001d%";
        objectArray[31] = "\u00028m\u0015Y\u0010\u001e\"oIC\u0004\u000e!$XG\f\b$~\u0015J\u0015\u0004dx^E\u0001\b8$ry\u0000\u0003.oIN\u0017_\u000e";
        objectArray[32] = "\u000bas)\u0007\u0011\u000badu\u000b\u001e\u0011*dk\u000b\u000b\u0016[44X";
        objectArray[33] = "k1\u001e\u001ak\"w+\u001cFq6g(WWu>a-\r\u001ax'mm\u000bQw3a1WRv9pm0rv9p\u0011\u001cZ}2v&\u000b";
        objectArray[34] = ")'\u00193I\b)'\u000eoE\u00073l\u000eqE\u00124\u001d\\-\u0010P";
        objectArray[35] = "KM\u00143\u0017\fWW\u0016o\r\u0018GT]~\t\u0010AQ\u00073\f\u0014TS]\u00e7";
        objectArray[36] = "\u007fq\t\u0005:%ay\u0013J]$pb\u001e\u0010{\"";
        objectArray[37] = "G\u00113\u0001\u0003\u0013L\u001e\"N`\u001eY\u0018";
        objectArray[38] = "3bBnG\u0014-jX!%\b*w";
        objectArray[39] = "\u0001`z\u000eL\u0006\u001dzxRV\u0012\ry3CQ\u0001\u000b<hTW\u001f\u001d<^OR\u001c\u001cGiIR\u0000";
        objectArray[40] = "\u0003#{\u0006!e\u001f9yZ;q\u000f:2K?y\t?h\u00062`\u0005\u007fiA}d\u00044qM}D\u00044qM\u0011q\u001f4";
        objectArray[41] = "\u007f*2\u0012afb?j0 kz9";
        objectArray[42] = ">g^o ?\"}\\3:+2~\u0017\">#4{Mo3:8;J8!>4x\u0017\u0007=$%f";
        objectArray[43] = "?ss\u001ak\u0013#iqFq\u00073j:Wu\u000f5o`\u001ax\u00169/FAj\u000e5s\\Uz\r\u0011Q]";
        objectArray[44] = "BeB\u0017'b@{\u000bt,y_~]\n5?K";
        objectArray[45] = "-rcQ^>-rt\rR179t\u0013R$0H$N\u0003";
        objectArray[46] = "x:l7\u00046d nk\u001e\"t#%z\u001a*r&\u007f7\u00173~fLu\u0019!v$x";
        objectArray[47] = "Y9ZfBQE#X:XEU \u0013+\\MS%IfQT_eH!\u001eaZ.P-^P~*S,\\AD\t\\;U";
        objectArray[48] = "\u0006\u0003g$\u0003q\n\u000bfoJy\u0016\u0003d$.m\n\u0002Of\u0001s\u0000\u0002~";
        objectArray[49] = "J\u000e\tV-JF\u0006\b\u001ddBZ\u000e\nV\u0000VF\u000f+\u001a @J\u0015";
        objectArray[50] = "W>1\rU\u001dK$3QO\t['x@K\u0001]\"\"\rF\u0018Qb#J\t\u0000M(xkR\fp-8GK\rJ\u000e7PB";
        objectArray[51] = "DME\u001b$\u0005XWGG>\u0011HT\fV:\u0019NQV\u001b7\u0000B\u0011W\\x\u0000JQGYx JQGY\u001e\u0011E[NP$2JLG";
        objectArray[52] = "&T)Y*\u0004*\\(\u0012c\f6T*Y\u0007\u0018*U\u0005\u0005?\n<";
        objectArray[53] = ";ICe\u001b\u0018NiHj\nW3q[m\u0003\u001e[";
        objectArray[54] = "\u0010?sh=<\u001b0b'@)\t*`d";
        objectArray[55] = Long.TYPE;
        SettingUtil4.listOfString_2[55] = "java/lang/Long";
        objectArray[56] = "UEOV^/I_M\nD;Y\\\u0006\u001bC(_\u0019D\u0017K=SYOV`5]PM\n";
        objectArray[57] = "\u0014d\u001e\u0006\u001aC\u0014d\tZ\u0016L\u000e/\tD\u0016Y\t^^\u001b@";
        objectArray[58] = "\u0006\u0013\u0017/)\u000f\u001a\t\u0015s3\u001b\n\n^b7\u0013\f\u000f\u0004/2\u0017\u0019\r^\u0181";
        objectArray[59] = "l\u0012\u001cZH\u0012p\b\u001e\u0006R\u0006`\u000bU\u0017V\u000ef\u000e\u000fZS\ns\fU\u0486";
        objectArray[60] = "\u0013\u0016\u001fg\u0007(\u000f\f\u001d;\u001d<\u001f\u000fV*\u00194\u0019\n\fg\u001c0\f\bV\u0268";
        objectArray[61] = "\nCa\u000e\u0004?\u0016YcR\u001e+\u0006Z(C\u001a#\u0000_r\u000e\u001f'\u0015](\u00ff";
        objectArray[62] = "\u007fdc<xhc~a`b|s}*qftuxp<cp`z*\u01e3";
        objectArray[63] = "ykb\f\u000ebeq`P\u0014vur+A\u0010~swq\f\u001dg\u007f7pKR`\u007fwaM\u000b9ApkF\u0013`^xkF\u0010rd[dQ\u0019";
        objectArray[64] = "y75C?Xe-7\u001f%Lu.|\u000e\"_sk>\u0002*J\u007f+5C\u0004ay\"";
        objectArray[65] = "F9\rrw\b3\u0019\u0006}fGR\u0017\rvb\u001d&";
        objectArray[66] = "(\u001bcF%r4\u0001a\u001a?f$\u0002*\u000b;n\"\u0007pF6w.Gq\u001c>k4GM\u0006'r3<p\u0001;t";
        objectArray[67] = "P3/]Y&L)-\u0001C2\\*f\u0010D!Zo=\u0007B?Lo\u001c\u001aF6M";
        objectArray[68] = "*PwV*Q6Ju\n0E&I>\u001b7V \fv\u001d9P0PuV\u0011b Cd\r*A";
        objectArray[69] = "eE/o;$y_-3!0i\\f\"%8oY<o(!c\u0019-7,?~Df3,?nR:o\f'oY<\u0013,?nR:s\r";
        objectArray[70] = "\u001cRTu_\u007f\u0000HV)Ek\u0010K\u001d8Ac\u0016NGuDg\u0003L\u001d\u0148";
        objectArray[71] = "\u001844jl.\u0004.66v:\u0014-}'r2\u0012('jw6\u0007*}\u0462";
        objectArray[72] = "<\u001aLr/\u001e&\u0004W\u001b\u056d#f\u0005Hc Zb\u001b\u0019f";
        objectArray[73] = "t^s8%J.\u000bm6F\u001a$YNz,(%Iif \u001c35yk(\f0Dlj*\u001cH\bkh&M3\u0004nvvs";
        objectArray[74] = "\u0012\u0010O0v\u001e\b\u000eTY\u04fe#H\u000fK!yZL\u0011\u001a$";
        objectArray[75] = "Px\u0003ntZJf\u0018\u0007\u0574g\u000em\u0018|&WJp\u0007\u007f";
        objectArray[76] = ";\f&b.\u001d?O5))a^v\u0006Sq\\z\u00008/u\u001fiK?";
        objectArray[77] = ">une5\u001c$ku\f7!3*e2/\u001cfrgi^Hb|5}c\u001d:~n\f";
        objectArray[78] = "&m#M\u00133)79\np\"/b8\u0010p-&w(\u000b\u001073\u007fgv\u0016$2q(\b\ru#7YK\u000e'\"3\"G\u000b9r\r";
        objectArray[79] = "bnJYKVy?[\u001f:Si~vHTAyfF~ZAheE~FAxo:NQSx|FG_Wm\u0002\u0007[UH:y\u000b^K\u0018\u0004";
        objectArray[80] = "b9mP|Gyh|\u0016\rVi)FPwXb:BMaEdU'\u0011<\u0002moeRjV\u00047cLb_:-o\u0016a9";
        objectArray[81] = "gX\u0018\u000f\b\u0001`\u000b]@Qa1\nYnW\u00072\u0000Zq_\u00072\u0003HK6XnZ\u001b[\u000eP4Z]J6";
        objectArray[82] = " %IRzf:;R;\u0137[~0R@(k:-MC";
        objectArray[83] = "Y\"7\u0000jW\r\"k\u0005U\u01264uoGk\tTr<\u0002$P4";
        objectArray[84] = "%J@0_XsFO2\\'dJT2_K\u001cAQ)]A\"[]s^'wHT5L[~FP 2";
        objectArray[85] = "$\bk,IU+Hi+0@9\u0005\u0018*rT3\u001f\u0016;RB?\u0005Q!BN=\u0015`2T\u0013hy";
        objectArray[86] = "fmn\u001d\u0012_|sut\u0080b;cd\r\u0014\u001dmok\u000f\u0017";
        objectArray[87] = "o\u0013$\u0000o\u001bu\r?i\u058b&5\f \u0011`_1\u0012q\u0014";
        objectArray[88] = "G{u(6b]enA\u04f2_\u001ddq99&\u0019z <";
        objectArray[89] = "?}m(O)&kk'-|9wd*Dp\u0000yd:@\u00165{{;Sj<u\u007f.-";
        objectArray[90] = "Z*:!F|\b\"=)-z\\$d1QmK\u0010h6QaW$~JAl_4};Tm]$\u0005wSoQu~{Vq\u0001K";
        objectArray[91] = "aV'\r^`*@tT;zaQq\u0011CoaUq\u0001J\u0006*^}\u001bKvk@r\u0005;7}Rf\u001aKvc]xj\n`qIg\u001aK~~W\u0017";
        objectArray[92] = "{B_vI6\u007f\\\u000es-(#q^gK (:\u0005k\\15EQgW~E\u0004FoU+<\u0000X>PO";
        objectArray[93] = "\u0005\u000bhV4B\u001eZy\u0010EP\u0019\u000egq9F\u0002\u0001w*\u007f\u0001R\\q\u0010=B\u0004\b\u0018H;\\\f\u0001&R7\u0006\u000fgzT%S\u0005Y`X\u007fPcV~@4L\u0013\u0017`O*<\u0001\u0019xE#\u0002\u001b\u0015\"FE";
        objectArray[94] = "\r,\u0018&m<\u0002v\u0002a\u000e*\u000f b p(\tr\u0019,u6YL";
        objectArray[95] = "b\u0013f<Z1&\u001e#=O\f4OeCFq OH\u0006Cr;M\u007f8Y~aN\u0019";
        objectArray[96] = ".\u0000bF\u001aBtU|Hy\u057a\u0012\u0000o\u0002\u0005\u0005n\ta\u0006\u0010{";
        objectArray[97] = "]^XYSiG@C0\u03cbTPF\u0001R_/\u0002\u0001\u0005U";
        objectArray[98] = "Rp0}\u0000LHn+\u0014\u0449qHw0p\u0002\u0015\u000e',";
        objectArray[99] = "^\u007f,\u0014KsGi*\u001b)2Vv<\u0016n\"?y*\u0000U2Cp$\u0004@L^\u007f,\u0014KsGi*\u001b)";
        objectArray[100] = "/\u0013\n]sL<\u0005W\b\u001f\u00122\u001d\"O]\u00068\u0007\"Ne\u0014.aQ\t.F6[\u0013Jx\u0012_XSLp\u001f0\u001d\u0010Of\u0012_";
        objectArray[101] = "\\H_\u001f\\t\u000e\u000f[\u0018;nS\\\u0019\u0010^bSK\n\u0019;mKW\f\u001b\u0005wG\r\u000f}Rp\tU\u0004\u0006\u00007\rRc";
        objectArray[102] = "\u001bW*x%e\u0014\r0?Fr\u0005^/\u0019+u\u0003^6,\"s\u007fU.#)xAO\"y*\u001e\u001dI0,  \u0007Ej/F|\u0001W?%xf\r\r<C$`\u001fX6}>lE[P,>oD\\>:*c\u001e7a%,o\u000fG ;#q\u007f\u00066)7n\u000fG(&)\u001eBI?#xeNL!sF";
        objectArray[103] = "-@\u0011|%iy@My\u001a\u03c1@C\u0018a`6 \u0017\u0018=e";
        objectArray[104] = "$\u0006\u0013-)\u0001fEEy@ZeqF\u007f&X\u001ePIm<EbYGi);";
        objectArray[105] = "s00J]I;:5QV*\u01aa[;UL\u0011!5-A@KJ";
        objectArray[106] = "$vJ!\u001f5 e_?`x\u001d1\u000e`[='sM6\u000fT'6\u0002j\tneuT>`";
        objectArray[107] = "Q'\u001f\u0014\u0018k\u0013dI@q/\u0002~SB6?k*\u0014I\u0018!\u000bwQ\u0017\u000fQQ'\u001f\u0014\u0018k\u0013dI@q";
        objectArray[108] = "\u0004[`tR!\u001e\u001fp5m7\u0000]Ud\u00115\u0006U\u0010n\u0013?\u001e\u001a~tW/_%";
        objectArray[109] = "qrU_\u0003`p{F\u000en\u0567\u0016uM\u001dTjqtD\u000e\u0005";
        objectArray[110] = "_Csn@@VA3iD \u0007\u001e!h%\u001a[Itf\u001fX\u0018\u001f \u000f\u0018^\t\u0018qt\u0014[\u0017HO";
        objectArray[111] = "z\u007f@\u0001\u001f\u001c`a[h\u01b1!wg\u0019\n\u0013Z% \u001d\r";
        objectArray[112] = "z PuZ\np4C|3\u000bo9]\u0005\u0003Wd Qe^\u0012:7!";
        objectArray[113] = "Y\u001d-5[F\u000fD,5c&zz\u000e\u0014(1s <h\u001c\u0018\u000f\u001ej1\u001d\u0018";
        objectArray[114] = "6_c\n\b'rR&\u000b\u001d\u001a`\u0003`u\u0014gt\u0003L0\u0011do\u0001z\u000e\u000bh5\u0002\u001c";
        objectArray[115] = "cO7_\u0007K7OkZ8\u0507\u000e\u0018k\u0019YNn\u0011iY^J";
        objectArray[116] = "]LWFN\u001aWXDO'\u001dL^`[W\u0001%NMM[\u0003YGCIN}";
        objectArray[117] = "X\u0010sUqBB\u000eh<J\u007fY\u0013lMg\u001fC\u0006d\u0002\u001aE\u0001F-U \u0007B\u0010y<x\u0001\\\u0018p\u0002b\r\u0006\u001b\u0016^d\u001fS\u0011(DhEPwyDkDW\u0019oPg\u001e<JhSzAGFmM*\u007f";
        objectArray[118] = "qe$a\u0012H'<%a*\u015b\u001fac|JN!92hJM\u001f";
        objectArray[119] = ",\u0010,Qx\u0017z\u001c#S{ho\u00148Eih(\u0007,H+\u0013$\u00022\u0018\u0015";
        objectArray[120] = "e\u000es\u0018\u0016;3Wr\u0018.\u03c2\u000b\n4\u0005N=5Re\u0011N>\u000b\u000er\u0017N;p\u0002w\t\u001e\u0005";
        objectArray[121] = "<qMn6\u000fc.\u0006/[\u0016:(Kx\u001c\u0006S#Nd`\u0003=5Zh:h<qMn6\u000fc.\u0006/[";
        objectArray[122] = "MOH\fuAWQSe\u0422|CKJ\u0014 MY\u0017V\u001c";
        objectArray[123] = "\"9AP6\u001c1/\u001c\u0005ZB?7iB\u0018V5-gS8@97 \u0003g\u001ci\"\u001aA$J=KPK;D>zC]f\u0011R";
        objectArray[124] = "(\\}\u00070rr\tc\tS0yKEQ76y7+\u00025\"dWvGk5\u0014\neW3uo\u0006`IcK";
        objectArray[125] = "j\u001e\u00028zCp\u0000\u0019Q\u0102~g\u0006[3v\u00055A_4";
        objectArray[126] = "Tyng!BNgu\u000e\u0503\u007f\u000efjv.\u0006\nx;s";
        objectArray[127] = "=_\u0005&M}'A\u001eOI-%x\u001d#f)?T\u0004\"\\@+\u0003\u00181E!i\u0005P#&";
        objectArray[128] = "{~$!Arv{~(~\u02d1\u0018$q+\u001c3qd~)\u0011s\u0018";
        objectArray[129] = "JQ6M6\"SO7Q[)[SWQ=*[U`Fa\n6KmF`%MD7\\'F";
        objectArray[130] = "?@\nR\u001ej(]\u0004\u0010qh(8EU\u0017f6X\u0018\u0010IqFA\r\u0010L`#V\u0010\u001e\u000e\u000f";
        objectArray[131] = "A?RVhN[!I?\u041fsO;PN=BUgLF";
        objectArray[132] = "pi\u0003YUn.h\b\u0001\u0004\u0004&n\u001aw\u0000\u007f\"y\u0007C\u0011e.ef\u0001P5rj\\C\u0013c&\u0003";
        objectArray[133] = "\u0007K\u001aO9s\u001eU\u001bSTy\u001cS]ETk\u0018Z_G6y\u001c_C>";
        objectArray[134] = "b>\u0002\u0012(Oe%ENIS 4\u0000\u00183I73{CsN4.\u001b\u001e6\u0010#^F\r&Hc%J\b8\u0018]";
        objectArray[135] = "\u001a\u001a1B\f|Q\u0013kEb>C\u0019*O%.*L1H\u00130Z\r/G\r@\u001a\u001a1B\f|Q\u0013kEb";
        objectArray[136] = ",dP\u0000\u001bRr%^]Lo\u03c6Y\u000b[S^s%\u000f\u0018@\u0015tY\u000f\u0018D\u000f+\"\u0003\u001dZ_\u0015";
        objectArray[137] = "L4\bm1P\u0016a\u0016cR\u0006\u001d#0;6\u0014\u001d_^h4\u0000\u0000?\u0003-j\u0017p";
        objectArray[138] = "JMV(/\\HS\f/JSAO\u000e6&a\u0010\u000f^oJ\u0007JY\u001f!:FTV\u0001Q";
        objectArray[139] = "VSlR/\u0005\u0016\u001cmK/l\u000e\u0005ySRVRR,]h\u0014\u0011\u0004x4k]\u0001\u001d(X7\u0016\u0006\t&4o\u0012\u0000\u0003)Oc\u0017\u001eS\u0017";
        objectArray[140] = "jI\u000f\u0006v\u0001pW\u0014o\u017e<>\u0014\f\u0006m\\cQR\u0011";
        objectArray[141] = "^\u0019U2XdD\u0007N[\u0569Y^\u0019U2XdD\u0007N";
        objectArray[142] = "jL_FHvpRD/\u04cdK0S[WG24M\nR";
        objectArray[143] = "\u0004-|X#M\u00130r\u001aLI\u00018y\f0O\u0007U{\f=X\u00142q\u0018.Q}";
        objectArray[144] = "zb~4m\u0012`|e]\u03fa/tf|,8\u001en:`$";
        objectArray[145] = "<\t\u000f~\u001b=f\\\u0011px\u01e0\u0000\t\u0002:\u0004z|\u0000\f>\u0011\u0004=\u001c\u0006!F\u007f1\u0019\u0018qx";
        objectArray[146] = "O\u0007ApB\u000e\u001b\u0007\u001du}\u0528\"VFs\u001c\u000fEQ]4@";
        objectArray[147] = "\u0007\u0010\u0017Gr\u0015\u001d\u000e\f.\u0186(]\u000f\u0013V}QY\u0011BS";
        objectArray[148] = "Z@x=\u000br[IklfP=\u001exf\u001eqD\u001af7\u001b";
        objectArray[149] = "+;\u0010{U7'!R89'K|V7\u0002bq>\u0015aV\u000bq{Z=P138\fi9";
        objectArray[150] = "}&\u0018]Y\u0016g8\u00034^Fb,\u0007U[Ox3\u00104BZ#<\u0004NM\u001a!;}_YPe?\u0001VWTpA";
        objectArray[151] = "CdXV[+LrG\\*LeN%YXmLg\u001eVNrF";
        objectArray[152] = "\u0011C\u000e)X8K\u0016\u0010';\u03da-C\u0003mG\u007fQJ\riR\u0001";
        objectArray[153] = "*&\"@s\u000f089)\u04e52p9&Q|Kt'wT";
        objectArray[154] = "<?G\u0002oe&!\\k\u018aX1'\u001e\tc#c`\u001a\u000e";
        objectArray[155] = "\u0003%<4Y3B/0vg\u0003<\u0003\u000bOg2\u00176x2\u001ds\u001d::";
        objectArray[156] = "\u001a-\u0018%\n\u0010\u0001|\tc{\u0015\u0004%\t% \u0012\u0006 \u000e6{TApS0A\u0016\u0002&\u0007Y\u0019\u0010\u001c.\u000eg\u0003\u001cF-h \u0003\u0011A.\r7\u001e\u001f\u0003A";
        objectArray[157] = "{>3V\u0019}t(,\\h\f]\u0010\u0012\u007f-F{>3V\u0019}t(,\\";
        objectArray[158] = "\u001f*d\"\u0004<\u0005ntc;)\u0017=p6;=\u0004%/0U+\u0010)u[T*\ro\u007f5B>\u00015\u0014&^\"\u000emzfZb\u0000T";
        objectArray[159] = "DB< B+\u0002C$/rtW\u0000<9\u001eF\u0000FbnI\u0011\\\u0002d'\u0017{^\u001c> r";
        objectArray[160] = "[5b\u0002\bNAqrC7\\B\"t\u0000SID&\u0012\u0014OQ\u0003 |\u0002[]YK}\u0003F\u001bS%k\u0017JA86w\u000bE\u0019VvsKK ";
        objectArray[161] = "\\\u000eZ]G\u0013FJJ\u001cx\u0005B\u000bJa\u0011\u0001E\u0011Z$\u001b\u0003O\t\u0015J\u0001G_H*";
        objectArray[162] = "\"m>\u0006Gl}2uG*e)7,\u0001tb)-(}Es<k.\u0013Sg01E";
        objectArray[163] = "S\u000f\u0002P50W\u0011SUQ2\u0000\u000b#I=%\u0000\u0011cC:2\u0011\t\u001fJ46\u0004w]P01\t\u000eYNa4m";
        objectArray[164] = "CT/NO\u0019\u0007I0MvN\u001fm1\\\u0010F\u0014&jP\u0007W\tY>\\\f\u0018y\u001c#K\r\u0010IX>T\u000e)";
        objectArray[165] = "E\u0018O2jsF\u0002AiW$W\u001dP.6!^\u0007O9W8K\\@--7\u000b^GT<#A\u001aC(5-E\u000f=";
        objectArray[166] = "\u001f\u0002L<\"J\u0005\u001cWU\u025ewB\tK;'\u0018\u001c\u001dN)\"";
        objectArray[167] = "Y/_D\u0001zC1D-\u01b9G^+QIU~S.\u000b@";
        objectArray[168] = "y\u0006k,\u0015j;\u0000#>vdfAS/\u001aNb[z=\u001bqSTu?\u0012\u000byX#;If;]\u007f/v";
        objectArray[169] = "\u007fr\u0017Oph=1A\u001b\u0019?<2O\u0010b\u0013*)A\u000et\u0019,4Kt#ottONa,\" &\u001fr)91Z\u0016|-,O";
        objectArray[170] = "Sg\u001f\u0000\u0000NU3K\u0006`VC,/\u001d\u001eSE:\u0011\u0007\u0012\tF\\M\u0001\u0000\\LbW\rZ_*>Q\u001f\u000fU\u0014$]E\f3";
        objectArray[171] = "e}\u001cP\u000fb\u007fc\u00079\u050d_1 \u001fP\u0014?leAG";
        objectArray[172] = "h(x\u0014\r\\>rc\nSl\u0160\u0014s\b\n\u000e6o!O\u000e\t";
        objectArray[173] = "\"pEg:\riy\u001f`TPtk}n0L\u007f\u0017\u0012a>@bgS\u007f1^\u0012";
        objectArray[174] = "'Z\u001c\u001fp_=D\u0007v\u047eb}E\u0018\u000e\u007f\u001by[I\u000b";
        objectArray[175] = "\u000ewm\u0018[u\u001a/l\u00008p\u00184\r\u0013Yz\u001c2$\"_{\u00122U\u0012WcMv/S]o\u000fH";
        objectArray[176] = "S+mTFD\u0015*u[v\u0010LxiF!G\u0012(0*OEPqt\u0015HG_sr";
        objectArray[177] = "0jg?Bv*t|V\u012cK*mg2@/l={V";
        objectArray[178] = "\u0010x+kY-\nf0\u0002\u0544\u0010\u001ft5~Ll\u0016z1k";
        objectArray[179] = "4\u0006%u0*&\u0002 iI'%\u0019\u0004l/4\u0012\b,g$2%\u001fJm%84\u00144vt)re";
        objectArray[180] = "Mh\fU:\u0010Wv\u0017<\u0269-\u0017w\bD5T\u0013iYA";
        objectArray[181] = ":\u0012w4kD~Qm6m|hVq#?\u001a\u007fwj<?9bOo8)|:\u0011n#0L;Br6?|";
        objectArray[182] = "\u0003\u0018*\u0007cWG[0\u0005eoUL*2 \bBL,\u0016+o\u0000\u001cgQ3UB_1\u0005ZU\u0007\u0010m\u0003`\u0017DF9j`R\u000b\u001a?P\"\u0011]NV";
        objectArray[183] = "8P\u0000q]7yZ\f3c\".C&\u0006)MrY\u00168\u0013=3G\u0019&c";
        objectArray[184] = "P\u00171d\u001dVJ\t*\r\u010bk]\u000fho\u0011\u0010\u000fHlh";
        objectArray[185] = "O[\\\u0012p)UEG{\u0148\u0014\u0015DX\u0003\u007fm\u0011Z\t\u0006";
        objectArray[186] = "cXsB\f9yFh+\u0434\u0004n@*I\u0000\u007f<\u0007.N";
        objectArray[187] = "u.\u0013$i-o0\bM\u04e3\u0010z\"\r1|ls,\t$";
        objectArray[188] = "\u0000SqD\u001cu\u0004\u0010b\u000f\u001b\ts)U)=L9W4\rKoESw\u001e\u0000h";
        objectArray[189] = "*o\u001b;\u0001[0z\u0013t|^\"w\u0001-\u0010lr2]vL;,u\u00113CU61\u0001r|";
        objectArray[190] = "U0q8\u001fdF&,ms5L9\u0010kNd\u001e+*)\r2JB{:\b)[>r4\f<%";
        objectArray[191] = "J.]V-%Q\u007fL\u0010\\4A>cM:'l/LE<', SJ3=\u0012:_\u00100[";
        objectArray[192] = "$^\u0004_O4k[\u001a\f\"n0>\u0003QBuk\u0004EPZz";
        Object[] objectArray2 = objectArray;
        objectArray[193] = "/=EM%z'.\u0005]&Dy:F`g-n7[DfDs3@^`$i&H\u0011\u001d";
    }

    private static Class calcClass_946(long l, long l2) {
        Class<?> clazz = null;
        int n = SettingUtil4.calcInt_1322(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SettingUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2838(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2839(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2840(long l, long l2) {
        int n = SettingUtil4.calcInt_1322(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = SettingUtil4.calcClass_946(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SettingUtil4.calcClass_946(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SettingUtil4.calcField_2838(clazz3, string2, clazz2)) != null) {
                    SettingUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SettingUtil4.calcField_2839(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SettingUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SettingUtil4.calcClass_946(819948041391775L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2838(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2839(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2840(long l, long l2) {
        int n = SettingUtil4.calcInt_1322(l, l2);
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
                clazz3 = SettingUtil4.calcClass_946(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SettingUtil4.calcClass_946(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SettingUtil4.calcMethod_2838(clazz, string, clazz2, n2, classArray2)) != null) {
                        SettingUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SettingUtil4.calcClass_946(819948041391775L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SettingUtil4.calcMethod_2839(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SettingUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SettingUtil4.calcClass_946(819948041391775L, 0L);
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

    private static MethodHandle calcMethodHandle_946(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c2' || c == 'L' || c == '\u00d4' || c == '$') {
                field = SettingUtil4.calcField_2840(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SettingUtil4.calcMethod_2840(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1327(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SettingUtil4.calcMethodHandle_946(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1517(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingUtil4.class, "calcObject_1326", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SettingUtil4.class, "calcInt_1321", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(SettingUtil4.class, "calcObject_1327", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

