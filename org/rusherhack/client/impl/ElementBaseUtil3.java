/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.exceptions.AuthenticationException;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Util;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.AltManagerWindow;
import org.rusherhack.client.impl.GameProfileUtil;
import org.rusherhack.client.impl.JsonElementUtil2;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.UserUtil;
import org.rusherhack.client.impl.Util11;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ElementBaseUtil3
extends PopupWindow {
    private final Timer timer;
    private final GameProfileUtil gameProfileUtil;
    private Util11 util11;
    public final /* synthetic */ AltManagerWindow altManagerWindow;
    private final TextComponent textComponent;
    private final JsonElementUtil2 jsonElementUtil2;
    private long longValue;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private /* synthetic */ void lambda$new$0() {
        long l = longValue_1 ^ 0x262DCD9076D8L;
        boolean bl = ResizeableWindowUtil2.isEnabled_1681();
        ElementBaseUtil3 elementBaseUtil3 = this;
        ElementBaseUtil3 elementBaseUtil32 = elementBaseUtil3;
        elementBaseUtil3.timer.reset();
        long cfr_ignored_0 = 0x1EC98FEB6C01D45L ^ l;
        elementBaseUtil3.textComponent.setText("Checking...");
        if (!bl) {
            if (elementBaseUtil32.isEnabled_1477()) {
                this.onClose();
                return;
            }
            elementBaseUtil32 = this;
        }
        long cfr_ignored_1 = 0x3AF374356FCE53C8L ^ l;
        elementBaseUtil32.textComponent.setText("Waiting for authentication...");
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ void lambda$tick$3() {
        var1_1 = ElementBaseUtil3.longValue_1 ^ 131370119340965L;
        var3_2 = ResizeableWindowUtil2.isEnabled_1681();
        v0 = this;
        v1 = v0;
        4818616659739026031L ^ var1_1;
        v0.textComponent.setText("Checking...");
        if (var3_2) ** GOTO lbl16
        if (v1.isEnabled_1477()) {
            v2 = this;
            v3 = v2;
            v2.onClose();
        } else {
            v1 = this;
lbl16:
            // 2 sources

            v3 = v1;
            2868310548668039580L ^ var1_1;
            v1.textComponent.setText("Waiting for authentication...");
        }
        v3.timer.reset();
    }

    public ElementBaseUtil3(AltManagerWindow window, boolean bl) {
        WindowContent windowContent;
        IScrollable iScrollable;
        long l;
        block6: {
            block5: {
                Window window2;
                boolean bl2;
                block4: {
                    l = longValue_1 ^ 0x196DA7E6B8D5L;
                    boolean bl3 = ResizeableWindowUtil2.isEnabled_1681();
                    ElementBaseUtil3 elementBaseUtil3 = iScrollable;
                    iScrollable = window;
                    window = elementBaseUtil3;
                    long cfr_ignored_0 = 0x61BF4B34601F1FFBL ^ l;
                    Window window3 = window;
                    long cfr_ignored_1 = 0x6E8F4745B8383E1DL ^ l;
                    ((ElementBaseUtil3)window).altManagerWindow = iScrollable;
                    super(NameFix.fix(ElementBase.calcString_82("\u0004a1| z1}&u1}*z")), (Window)iScrollable, 250.0, 100.0);
                    ((ElementBaseUtil3)window3).util11 = null;
                    ((ElementBaseUtil3)window3).longValue = 5000L;
                    ((ElementBaseUtil3)window).timer = new Timer();
                    ((ElementBaseUtil3)window).timer.reset();
                    windowContent = ((PopupWindow)window).rootView;
                    bl2 = windowContent instanceof SimpleView;
                    if (bl3) break block4;
                    if (bl2) {
                        iScrollable = (SimpleView)windowContent;
                        ((SimpleView)iScrollable).setContentPadding(10.0);
                    }
                    window2 = window;
                    ((ElementBaseUtil3)window).gameProfileUtil = new GameProfileUtil();
                    Window window4 = window;
                    ((ElementBaseUtil3)window4).jsonElementUtil2 = new JsonElementUtil2("", "");
                    if (bl3) break block5;
                    ((ElementBaseUtil3)window2).gameProfileUtil.setJsonElementUtil2(((ElementBaseUtil3)window).jsonElementUtil2);
                    bl2 = bl;
                }
                if (!bl2) break block6;
                window2 = window;
            }
            ((ElementBaseUtil3)window2).jsonElementUtil2.boolValue = 2 ^ 3;
        }
        iScrollable = new ParagraphComponent(window);
        Window window5 = window;
        ((PopupWindow)window5).addContent((WindowContent)iScrollable);
        windowContent = new TextComponent(window);
        ((PopupWindow)window5).addContent(windowContent);
        Window window6 = window;
        long cfr_ignored_2 = 0x68505B77928C52E3L ^ l;
        ((ElementBaseUtil3)window).textComponent = new TextComponent(window, "Connecting...");
        ((PopupWindow)window5).addContent(((ElementBaseUtil3)window5).textComponent);
        ComboContent comboContent = new ComboContent(window);
        ((PopupWindow)window5).addContent(comboContent);
        long cfr_ignored_3 = 0x313DC861F7A81725L ^ l;
        Window window7 = window;
        ButtonComponent buttonComponent = new ButtonComponent(window7, "Cancel", ((ElementBaseUtil3)window7)::onClose);
        comboContent.addContent(buttonComponent, ComboContent$AnchorSide.RIGHT);
        CipherUtil2.calcFuture_1(() -> ((ElementBaseUtil3)window).lambda$new$2((ParagraphComponent)iScrollable, (TextComponent)windowContent, comboContent));
    }

    @Override
    public void tick() {
        ElementBaseUtil3 elementBaseUtil3;
        block4: {
            block5: {
                long l = longValue_1 ^ 0x3476530E07C5L;
                boolean bl = ResizeableWindowUtil2.isEnabled_1680();
                elementBaseUtil3 = this;
                if (!bl) break block4;
                if (elementBaseUtil3.util11 == null) break block5;
                elementBaseUtil3 = this;
                if (!bl) break block4;
                if (elementBaseUtil3.timer.passed(elementBaseUtil3.longValue)) {
                    this.timer.reset();
                    CipherUtil2.CONST_4143.submit(this::lambda$tick$3);
                }
            }
            elementBaseUtil3 = this;
        }
        super.tick();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private /* synthetic */ void lambda$new$2(ParagraphComponent var1_2, TextComponent var2_3, ComboContent var3_4) {
        block8: {
            var4_5 = ElementBaseUtil3.longValue_1 ^ 109221667119837L;
            var6_6 = ResizeableWindowUtil2.isEnabled_1680();
            v0 = this /* !! */ ;
            this /* !! */  = var2_3 /* !! */ ;
            var2_3 /* !! */  = v0;
            try {
                if (!var6_6) ** GOTO lbl93
                v1 /* !! */  = var2_3 /* !! */ ;
                v1 /* !! */ .util11 = v1 /* !! */ .gameProfileUtil.getUtil11();
                if (v1 /* !! */ .util11 == null) ** GOTO lbl85
            }
            catch (Throwable var7_8) {
                7917918866541649829L ^ var4_5;
                v2 = new Object[2 ^ 3];
                v2[3 & 4] = var7_8;
                JsonConfigurationUtil.CONST_4230.error("Failed to connect!", v2);
                7387381343916385423L ^ var4_5;
                var1_2.setText("Failed to connect!");
                return;
            }
            v3 /* !! */  = var2_3 /* !! */ ;
            if (!var6_6) break block8;
            if (v3 /* !! */ .util11.string_1 == null) ** GOTO lbl85
            8207609846538233924L ^ var4_5;
            3274583060585515257L ^ var4_5;
            var2_3 /* !! */ .longValue = (long)var2_3 /* !! */ .util11.intValue_1 * 1000L;
            var1_2.setText(ElementBase.calcString_82("D)q$g 4\"{e`*4$\u007f$:(gjf y*` w*z+q&`eu+peq+` fe`-qew*p 4'q){241{eu0`-q+`,w$` :"));
            4633041260507089143L ^ var4_5;
            this /* !! */ .setText("Code: " + var2_3 /* !! */ .util11.string_1);
            v3 /* !! */  = var2_3 /* !! */ ;
        }
        4961465039582076143L ^ var4_5;
        v3 /* !! */ .textComponent.setText("Waiting for authentication...");
        164219605962495696L ^ var4_5;
        v4 /* !! */  = var2_3 /* !! */ ;
        var7_7 = new ButtonComponent((Window)v4 /* !! */ , "Check", (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$0(), ()V)((ElementBaseUtil3)v4 /* !! */ ));
        7888735939455420902L ^ var4_5;
        v5 /* !! */  = var2_3 /* !! */ ;
        this /* !! */  = new ButtonComponent((Window)v5 /* !! */ , "Copy", (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$1(), ()V)((ElementBaseUtil3)v5 /* !! */ ));
        v6 = var3_4;
        v6.addContent((WindowContent)this /* !! */ , ComboContent$AnchorSide.RIGHT);
        v6.addContent(var7_7, ComboContent$AnchorSide.RIGHT);
        try {
            Util.method_668().method_673(var2_3 /* !! */ .util11.uRI);
            Globals.Minecraft.keyboardHandler.method_1455(var2_3 /* !! */ .util11.string_1);
            return;
        }
        catch (Throwable var0_1) {
            606634295008147154L ^ var4_5;
            v7 = new Object[5 >> 2];
            v7[5 >> 3] = var0_1;
            JsonConfigurationUtil.CONST_4230.error("Failed to open browser!", v7);
            return;
        }
lbl85:
        // 2 sources

        1788533511536262083L ^ var4_5;
        JsonConfigurationUtil.CONST_4230.error("Failed to connect!");
        3663786571078584095L ^ var4_5;
        var1_2.setText("Failed to connect!");
lbl93:
        // 2 sources

    }

    private /* synthetic */ void lambda$new$1() {
        long l = longValue_1 ^ 0x456BEFE3F7C3L;
        Globals.Minecraft.keyboardHandler.method_1455(this.util11.string_1);
    }

    /*
     * Unable to fully structure code
     */
    public boolean isEnabled_1477() {
        block21: {
            block22: {
                block16: {
                    block19: {
                        block20: {
                            block18: {
                                block17: {
                                    block15: {
                                        block14: {
                                            var1_3 = ElementBaseUtil3.longValue_1 ^ 19426527309400L;
                                            var3_4 = ResizeableWindowUtil2.isEnabled_1680();
                                            var4_5 = this;
                                            if (!UserUtil.CONST_2078) break block14;
                                            2354652016042443181L ^ var1_3;
                                            JsonConfigurationUtil.CONST_4230.info("alt manager 1");
                                        }
                                        v0 = var4_5;
                                        this = v0.gameProfileUtil.calcUtil_1(v0.util11.string);
                                        if (!UserUtil.CONST_2078) break block15;
                                        5949741150007352101L ^ var1_3;
                                        JsonConfigurationUtil.CONST_4230.info("alt manager 2");
                                    }
                                    if (this == null) break block16;
                                    v1 = UserUtil.CONST_2078;
                                    if (!var3_4) ** GOTO lbl35
                                    if (!v1) break block17;
                                    8331196049061356704L ^ var1_3;
                                    JsonConfigurationUtil.CONST_4230.info("alt manager 3");
                                }
                                var4_5.gameProfileUtil.setUtil(this);
                                v1 = UserUtil.CONST_2078;
lbl35:
                                // 2 sources

                                if (!var3_4) ** GOTO lbl46
                                if (!v1) break block18;
                                8059860034507185544L ^ var1_3;
                                JsonConfigurationUtil.CONST_4230.info("alt manager 4");
                            }
                            JsonConfigurationUtil.jsonConfigurationUtil.getUserUtil().setJsonElementUtil2_2(var4_5.jsonElementUtil2);
                            v1 = UserUtil.CONST_2078;
lbl46:
                            // 2 sources

                            if (!var3_4) break block19;
                            if (!v1) break block20;
                            2984995863391035878L ^ var1_3;
                            JsonConfigurationUtil.CONST_4230.info("alt manager 5");
                        }
                        v1 = true;
                    }
                    return v1;
                }
                v2 = UserUtil.CONST_2078;
                if (!var3_4) break block21;
                if (!v2) break block22;
                try {
                    2422742396162805433L ^ var1_3;
                    JsonConfigurationUtil.CONST_4230.info("alt manager 6");
                }
                catch (AuthenticationException var0_1) {
                    v3 = new Object[3 >> 1];
                    v3[5 >> 3] = var0_1;
                    JsonConfigurationUtil.CONST_4230.error(var0_1.getMessage(), v3);
                    4597758425936326164L ^ var1_3;
                    var4_5.altManagerWindow.setString("Failed to add Minecraft account: " + var0_1.getMessage());
                    return (boolean)(4 ^ 5);
                }
                catch (Throwable var0_2) {
                    6120621338591363395L ^ var1_3;
                    v4 = new Object[5 >> 2];
                    v4[3 >> 2] = var0_2;
                    JsonConfigurationUtil.CONST_4230.error("Failed to check alt status!", v4);
                }
            }
            v2 = false;
        }
        return v2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ElementBaseUtil3.longValue_1 = VectorUtil.calcUtil3_2(1515511292505303245L, -4118982098315495323L, MethodHandles.lookup().lookupClass()).calcLong_10(35474848988551L);
                        ElementBaseUtil3.listOfObject = new Object[90];
                        ElementBaseUtil3.listOfString_2 = new String[90];
                        ElementBaseUtil3.doVoid_719();
                        ElementBaseUtil3.map = new HashMap<K, V>(13);
                        var11 = ElementBaseUtil3.longValue_1 ^ 77872300825341L;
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
                        var20_3 = new String[25];
                        var18_4 = 0;
                        var17_5 = "H7&\b\u00cd\u0098\u009c\u00b58\u0001a\u0018\u0086\u00b1\u00b36qb\u00fe6\u0099f$\u008d\u0010\u00b7\u009aR\u0082\u00f5\u00ac~\u009c\u00b0k\\\u0011J\u00e8\u00a1\u0010\u0010\u00cb\u00f0xD\u00d0\u00c8\u0001\u00dc\u00f1\u0090Rz\u00cc6\u000bA0,\u00c3\u00de[\u0085w\u00e0\u00ece\u00c9\u00f9\u00c6\u00ea\u001f7\u00db/i\u00a8\u00c1'L\n\u00a6}x\u009bn$\u00a6\u00d2\u00ad\u00e6\t\u0091>\u0086\u00f4\u008e\u00c7\u00c8\u009f\u008af>\u00a5*l \u0012\u00b00$\u00cc\u001ay\u00e1x\u00e8v\u00a5E,\u00c3\u0014A\u00b5gS5U\u001b6\u00ec1Jg*U\u00bf\u00a1@K\u0012\r\r\u00d7W\u00f0\u0017\u00e6}oE\u00d2\u0097\u00a7z\u00f0\u0013\u00ec5Gl>\u00c6\u00c7\u000e\u00f1\u0097\u0088\u0080@\u0083\u00f8\u0089\u00e2j\u001c?j~\u00b0\u00f2u\u00fe\u0000\u0082e\u0090\u00caw\u0003\u00cc\u00e6\u00ba\u008c\u0017\u00f1\u0012IC\u00f0\u0014\u0017[ \u00d9+#\u00a1\u00a1^\u008a\u00c8#\u00cd_\u00c4\fI\u00eb\u0088?\u009c\u0099h\u00bc\f\u00ff\u00d8\u00b8\u008e]AfM\u00f0Z\u0080\u009aJ\u00a7x|=\u00ee\u00f3\u00a5I\u0004\u000f\u00c1N\u00f6\u000eG\u00e5\u0088[\u0007\u00a3\u0092\u00ad\u00b7\u00bdy\u001c\u0004\u001b\u00d6\u0002\u00d9\u00d9D\u0087C\u00b1\u00ee\u0015\u00fdW\u00b7\u000b\u00f0i\u007f}\u0004m\"\u0099\u0019\u0001\u0019\u00fe{[\u0005_G\u00ae7\u00d2\u00bd\u008b]\u009fG\u00ba\u00a4]S\u008e\u00c0\u00c3\u00f9\u008a.)\u00bd-#\u0014\u00b8Q\u00d4\u00b5\u00b4K\\@\u0005M\u00cbe}\u00fdZ\u0087a<\u0093Dt\u00b1\u00a5\u00b7\u008b\u00fc\u00a7zF\u0015\u009d\u00e9\u00fe\u00c5\u0091\u00a9<pye[\u00c4\u00a5\u00cc \u0012\u00c1\u00f9\u0089\u00f7\u0081\u00f9}\"\u0010>\u00f8\u00bf>\u00d9\u0003\u00d4\u00f4H\u00bc\u0091\u001e\u001e\u00ef?\u00fe\u009b\u00e9\u00ef9We\u0018:o=6l\u00e6\u0001\u00e5\u00fe\u0007Y(#\u0087\u000b\u00d2~`L>UP\u0012t(\u00af\u008b\u0004XR\u00d2Z|sL\b\u00c0\u0018\u00f3\u0001\u00ecP\u001d\u00e4F\u0087t-\u00b3\"\r\u0019\u0097\u0095\u008cX1\u00fb\u00b7m\u0099\u00bd\u000b\u00f4\u00b5 3|\u00eb\u008af\u00ffv\u00b3\u009c\u00ab,\u00c1U2q\u0098\u00d8\u0004g\u00ed\u0014\u00b3~'\u00a2\u001aF\u008b\u00eb\u007f\u0007\u00af0\u0016\u0086d2\u00a2\u00c8\u00a4\u00aayZ<\n\u001f\u00e1\u00f3'0\u00813\u00980z\u0088\u00e5\u0088\u0007\u00f7\u00e7;\u0001\u00eb\u00f7\u00e2\u008f\u00e1\u009bx\u00eef\u00b0&\u007f\u00fa\u00f3\u00c1I\u00aa~(\u00dc\u0082\u0095\u00a7\u000e\u0016\u00a7\u00cf\u00db\u00e5W\u00f6\u00ec\b\u001d\u0003Z\u0001I\b.\u00bc\u0097!EpY\u0091\u00e1\u00c4T\u00ea\u00c8\u00e6\u00c7\u00f9X5H2 [\u0015>\u00c7\u00ee\u0095\u008d\u00eft\u00da\u00e1\tK\u00128\u00f6\u00ee!W|\u0098\u0016\u0087\u0090\u0007\u0015\u00f5'\u0012\u0011x\u00d4\u0018u\u00eaq\u0016#\u00d7kD\u0093\u00cc\u00b1S\u00b7\u0089\u00f9\u00fe!\u0001\u00a2\u00eeX\u00c8m\u009e8\u00e7r\u009f\u0001\u00ea\u0091\u00d8\u00d6\u00f2\u001d\u00efI\u00ae\u00fbn\u00f1\u0093\u0082 \u00c8n\u00e0\rz\u0003X\u00a9\u00dfJ\u008b\u007f\u00a9UJV,\u00ed$\u00bc\u00d7B3F\u00ad\u00f3\u00c0\u0081\u008f_\u00b3\u00ba\u0005\u00b1Y\u00b3\u009d(\u00d5\u0016\u0093\u00e3\u009c\u00d3+p\u00c9\u00a9\u00af\u00d31\u00cf\u00ff\u00e9\u00d9d\u00ac\u0006\u00da\u00a66\u0083P~To\u009c\u008e\u0011'\u00a0\u0007\u00c3\u008f\u00de\u00f3\u00d8\u0002 \u0018\u00d1\t9\u0017\u0086m\u00a75\u00b5\u00e9[]\u00f7\u009d|\u0095\u0007\u00ad\u007fB\u009aFr\u00c2:I\u00b1[k*\u0094(X\u00a4T\u00d8\u00a1OV\u00ad\u00dehQH\u001e\u0000(\u0087\u00b9Z\u00d3\u00f2\u00f9\u001c\u00c7fV\u00cf=\u00ab\u00d5\u00ad\u00cbcY\u00e0S\u00dfVU\u008f+(^\u0017\u00f8m\u00a8Oa\u00fb\u00c2\u00d5\u00cb\u008a\u008c*\u00b4\u00de\u008d:F\u00e5\u00cf\u00d6o\u00ab\u0090\u00fc\u00b7x^\u001e\u009fT\u00bf\u00b9\u00ff\u00fbw$i\u001d\u0010\u00b9\u00bf\u00a9\u00e2H\u00d9G\u00e2\u0013 \u00d20\u0004\u0095@\t@\u00b4\u00eb0\u008c0\u00ba`\u00dcZEFE<T\u0089s\u00f6\u00ca U`\u00e1\u000b\u00a8r\u00bf9\u00e6\u009f=A\u00a9\u007fM\"i\u00f1\u0085\u00eb\u00cb\u001a\t,\u0089\u00fb\u00c2\u00f33\u00a9(\u00f7oH\u0016b\u00a4g?E\u008e\u00d9\u00b4f\b";
                        var19_6 = "H7&\b\u00cd\u0098\u009c\u00b58\u0001a\u0018\u0086\u00b1\u00b36qb\u00fe6\u0099f$\u008d\u0010\u00b7\u009aR\u0082\u00f5\u00ac~\u009c\u00b0k\\\u0011J\u00e8\u00a1\u0010\u0010\u00cb\u00f0xD\u00d0\u00c8\u0001\u00dc\u00f1\u0090Rz\u00cc6\u000bA0,\u00c3\u00de[\u0085w\u00e0\u00ece\u00c9\u00f9\u00c6\u00ea\u001f7\u00db/i\u00a8\u00c1'L\n\u00a6}x\u009bn$\u00a6\u00d2\u00ad\u00e6\t\u0091>\u0086\u00f4\u008e\u00c7\u00c8\u009f\u008af>\u00a5*l \u0012\u00b00$\u00cc\u001ay\u00e1x\u00e8v\u00a5E,\u00c3\u0014A\u00b5gS5U\u001b6\u00ec1Jg*U\u00bf\u00a1@K\u0012\r\r\u00d7W\u00f0\u0017\u00e6}oE\u00d2\u0097\u00a7z\u00f0\u0013\u00ec5Gl>\u00c6\u00c7\u000e\u00f1\u0097\u0088\u0080@\u0083\u00f8\u0089\u00e2j\u001c?j~\u00b0\u00f2u\u00fe\u0000\u0082e\u0090\u00caw\u0003\u00cc\u00e6\u00ba\u008c\u0017\u00f1\u0012IC\u00f0\u0014\u0017[ \u00d9+#\u00a1\u00a1^\u008a\u00c8#\u00cd_\u00c4\fI\u00eb\u0088?\u009c\u0099h\u00bc\f\u00ff\u00d8\u00b8\u008e]AfM\u00f0Z\u0080\u009aJ\u00a7x|=\u00ee\u00f3\u00a5I\u0004\u000f\u00c1N\u00f6\u000eG\u00e5\u0088[\u0007\u00a3\u0092\u00ad\u00b7\u00bdy\u001c\u0004\u001b\u00d6\u0002\u00d9\u00d9D\u0087C\u00b1\u00ee\u0015\u00fdW\u00b7\u000b\u00f0i\u007f}\u0004m\"\u0099\u0019\u0001\u0019\u00fe{[\u0005_G\u00ae7\u00d2\u00bd\u008b]\u009fG\u00ba\u00a4]S\u008e\u00c0\u00c3\u00f9\u008a.)\u00bd-#\u0014\u00b8Q\u00d4\u00b5\u00b4K\\@\u0005M\u00cbe}\u00fdZ\u0087a<\u0093Dt\u00b1\u00a5\u00b7\u008b\u00fc\u00a7zF\u0015\u009d\u00e9\u00fe\u00c5\u0091\u00a9<pye[\u00c4\u00a5\u00cc \u0012\u00c1\u00f9\u0089\u00f7\u0081\u00f9}\"\u0010>\u00f8\u00bf>\u00d9\u0003\u00d4\u00f4H\u00bc\u0091\u001e\u001e\u00ef?\u00fe\u009b\u00e9\u00ef9We\u0018:o=6l\u00e6\u0001\u00e5\u00fe\u0007Y(#\u0087\u000b\u00d2~`L>UP\u0012t(\u00af\u008b\u0004XR\u00d2Z|sL\b\u00c0\u0018\u00f3\u0001\u00ecP\u001d\u00e4F\u0087t-\u00b3\"\r\u0019\u0097\u0095\u008cX1\u00fb\u00b7m\u0099\u00bd\u000b\u00f4\u00b5 3|\u00eb\u008af\u00ffv\u00b3\u009c\u00ab,\u00c1U2q\u0098\u00d8\u0004g\u00ed\u0014\u00b3~'\u00a2\u001aF\u008b\u00eb\u007f\u0007\u00af0\u0016\u0086d2\u00a2\u00c8\u00a4\u00aayZ<\n\u001f\u00e1\u00f3'0\u00813\u00980z\u0088\u00e5\u0088\u0007\u00f7\u00e7;\u0001\u00eb\u00f7\u00e2\u008f\u00e1\u009bx\u00eef\u00b0&\u007f\u00fa\u00f3\u00c1I\u00aa~(\u00dc\u0082\u0095\u00a7\u000e\u0016\u00a7\u00cf\u00db\u00e5W\u00f6\u00ec\b\u001d\u0003Z\u0001I\b.\u00bc\u0097!EpY\u0091\u00e1\u00c4T\u00ea\u00c8\u00e6\u00c7\u00f9X5H2 [\u0015>\u00c7\u00ee\u0095\u008d\u00eft\u00da\u00e1\tK\u00128\u00f6\u00ee!W|\u0098\u0016\u0087\u0090\u0007\u0015\u00f5'\u0012\u0011x\u00d4\u0018u\u00eaq\u0016#\u00d7kD\u0093\u00cc\u00b1S\u00b7\u0089\u00f9\u00fe!\u0001\u00a2\u00eeX\u00c8m\u009e8\u00e7r\u009f\u0001\u00ea\u0091\u00d8\u00d6\u00f2\u001d\u00efI\u00ae\u00fbn\u00f1\u0093\u0082 \u00c8n\u00e0\rz\u0003X\u00a9\u00dfJ\u008b\u007f\u00a9UJV,\u00ed$\u00bc\u00d7B3F\u00ad\u00f3\u00c0\u0081\u008f_\u00b3\u00ba\u0005\u00b1Y\u00b3\u009d(\u00d5\u0016\u0093\u00e3\u009c\u00d3+p\u00c9\u00a9\u00af\u00d31\u00cf\u00ff\u00e9\u00d9d\u00ac\u0006\u00da\u00a66\u0083P~To\u009c\u008e\u0011'\u00a0\u0007\u00c3\u008f\u00de\u00f3\u00d8\u0002 \u0018\u00d1\t9\u0017\u0086m\u00a75\u00b5\u00e9[]\u00f7\u009d|\u0095\u0007\u00ad\u007fB\u009aFr\u00c2:I\u00b1[k*\u0094(X\u00a4T\u00d8\u00a1OV\u00ad\u00dehQH\u001e\u0000(\u0087\u00b9Z\u00d3\u00f2\u00f9\u001c\u00c7fV\u00cf=\u00ab\u00d5\u00ad\u00cbcY\u00e0S\u00dfVU\u008f+(^\u0017\u00f8m\u00a8Oa\u00fb\u00c2\u00d5\u00cb\u008a\u008c*\u00b4\u00de\u008d:F\u00e5\u00cf\u00d6o\u00ab\u0090\u00fc\u00b7x^\u001e\u009fT\u00bf\u00b9\u00ff\u00fbw$i\u001d\u0010\u00b9\u00bf\u00a9\u00e2H\u00d9G\u00e2\u0013 \u00d20\u0004\u0095@\t@\u00b4\u00eb0\u008c0\u00ba`\u00dcZEFE<T\u0089s\u00f6\u00ca U`\u00e1\u000b\u00a8r\u00bf9\u00e6\u009f=A\u00a9\u007fM\"i\u00f1\u0085\u00eb\u00cb\u001a\t,\u0089\u00fb\u00c2\u00f33\u00a9(\u00f7oH\u0016b\u00a4g?E\u008e\u00d9\u00b4f\b".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ElementBaseUtil3.calcString_652(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e6\u00db\u001c\\\u0001\u0006\f8\u001bX\u0017\u00c2\u0094\b\u00df5h\u00bfw\u00ed\u00bb\u0013\u0007\u00f6\u00e8x\u00b5\u0085\u0000\u0094\b\u00f7\u0010\u008fy\u009boVy\u00d6\u00d3\u0001e\u00c9\u0004\u00cf\u00ba\u0002c";
                            var19_6 = "\u00e6\u00db\u001c\\\u0001\u0006\f8\u001bX\u0017\u00c2\u0094\b\u00df5h\u00bfw\u00ed\u00bb\u0013\u0007\u00f6\u00e8x\u00b5\u0085\u0000\u0094\b\u00f7\u0010\u008fy\u009boVy\u00d6\u00d3\u0001e\u00c9\u0004\u00cf\u00ba\u0002c".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ElementBaseUtil3.calcString_652(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                ElementBaseUtil3.listOfString = var20_3;
                ElementBaseUtil3.listOfString_1 = new String[25];
                ElementBaseUtil3.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u00d8\u00b1CZ\u0003\u001c\u00adAd\u00c7&\u0005!\u00b3\u00caP";
                var5_15 = "\u00d8\u00b1CZ\u0003\u001c\u00adAd\u00c7&\u0005!\u00b3\u00caP".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ElementBaseUtil3.listOfLong = var6_12;
        ElementBaseUtil3.listOfLong_1 = new Long[2];
        ElementBaseUtil3.listOfString[1] = "\u00d4\u00ea\u00e1s\u00f1\u00e88\u009e";
        ElementBaseUtil3.listOfString[2] = "Y\nbhd3\u00f3\u00b8";
        ElementBaseUtil3.listOfString[11] = "]\u00ef\u008aV\u0089G\u00ca~\u00fd1\u009acL\u00aeI\u00db";
        ElementBaseUtil3.listOfString[24] = "\u00c8\u00900^d\u00bd\u008f\u008a";
        ElementBaseUtil3.listOfString_2[3] = "java/lang/Boolean";
        ElementBaseUtil3.listOfString_2[7] = "java/lang/Void";
        ElementBaseUtil3.listOfString_2[15] = "java/lang/Double";
        ElementBaseUtil3.listOfString_2[16] = "java/lang/Long";
        ElementBaseUtil3.listOfString_2[36] = "java/lang/Integer";
    }

    private static Throwable calcThrowable_27(Throwable throwable) {
        return throwable;
    }

    private static String calcString_652(byte[] byArray) {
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

    private static String calcString_653(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5BEA;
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
            ElementBaseUtil3.listOfString_1[n2] = ElementBaseUtil3.calcString_652(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_862(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ElementBaseUtil3.calcString_653(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_974(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_32(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D65;
        if (listOfLong_1[n2] == null) {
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            ElementBaseUtil3.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_33(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ElementBaseUtil3.calcLong_32(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_975(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_864(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 36;
            case 2 -> 58;
            case 3 -> 56;
            case 4 -> 49;
            case 5 -> 29;
            case 6 -> 35;
            case 7 -> 62;
            case 8 -> 14;
            case 9 -> 32;
            case 10 -> 40;
            case 11 -> 20;
            case 12 -> 22;
            case 13 -> 37;
            case 14 -> 47;
            case 15 -> 25;
            case 16 -> 39;
            case 17 -> 1;
            case 18 -> 8;
            case 19 -> 61;
            case 20 -> 57;
            case 21 -> 34;
            case 22 -> 27;
            case 23 -> 45;
            case 24 -> 13;
            case 25 -> 5;
            case 26 -> 9;
            case 27 -> 31;
            case 28 -> 44;
            case 29 -> 2;
            case 30 -> 48;
            case 31 -> 26;
            case 32 -> 10;
            case 33 -> 19;
            case 34 -> 0;
            case 35 -> 59;
            case 36 -> 7;
            case 37 -> 12;
            case 38 -> 18;
            case 39 -> 28;
            case 40 -> 52;
            case 41 -> 16;
            case 42 -> 17;
            case 43 -> 38;
            case 44 -> 15;
            case 45 -> 42;
            case 46 -> 60;
            case 47 -> 11;
            case 48 -> 46;
            case 49 -> 54;
            case 50 -> 51;
            case 51 -> 63;
            case 52 -> 33;
            case 53 -> 3;
            case 54 -> 50;
            case 55 -> 30;
            case 56 -> 6;
            case 57 -> 21;
            case 58 -> 4;
            case 59 -> 53;
            case 60 -> 24;
            case 61 -> 43;
            case 62 -> 55;
            default -> 23;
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
        ElementBaseUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_719() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "^5e\rv6B/gQl\"R,,@h*T)v\rm.A+,\u02bd";
        objectArray[1] = "%u;#\u0000\"9o9\u007f\u001a6)lrn\u001d%/))y\u001b;9)\bd\u001f28";
        objectArray[2] = "Me\u0002C\u0005uFj\u0013\f\u007fqUk\u0003CIuB";
        objectArray[3] = Boolean.TYPE;
        ElementBaseUtil3.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "@)\u001f)qq\\3\u001dukeL0VdomJ5\f)btFu\rn-sF5\u001cht*L4\u0016sfj[u\u001bhnt@5\u001diw*{>\u0000s@kB+\u0017ifj[";
        objectArray[5] = "b \ni\bN~:\b5\u0012Zn9C$\u0016Rh<\u0019i\u0013V}>C\u0086";
        objectArray[6] = "<`<\u0006L57o-I1-$h$\u0000";
        objectArray[7] = Void.TYPE;
        ElementBaseUtil3.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "8\u0011>v\u00068$\u000b<*\u001c,4\bw;\u0018$2\r-v\u001d '\u000fw\u038b";
        objectArray[9] = "/V/:9i3L-f#}#Ofw'u%J<:*l)\n=}eY,A%q%h\u0002E;q";
        objectArray[10] = "O\u000b\u0010\\t9S\u0011\u0012\u0000n-C\u0012Y\u0011j%E\u0017\u0003\\g<IW\u0011\u0017g8U\u000b\u0012\\q%N\u001d\u0018\u0005(\u001cO\t\u0002\u0002Q%N\u001d\u0018\u0005";
        objectArray[11] = "g\u0011cBS=y\u0019y\r\u001e'c\u0013`Q\u000f-c\u0004;f\u0005-n\u0005aL\u000f\u001bh\u0002cJ\u001e-";
        objectArray[12] = "\u0018T[\\7I\u0013[J\u0013KP\u001c[L_u@";
        objectArray[13] = "{6L\u0003l6e>VL!,\u007f4O\u00100&\u007f#\u0014$77d%_";
        objectArray[14] = "/C>_\u0007\u00113Y<\u0003\u001d\u0005#Zw\u0012\u0019\r%_-_\u001c\t0]w\u047b";
        objectArray[15] = Double.TYPE;
        ElementBaseUtil3.listOfString_2[15] = "java/lang/Double";
        objectArray[16] = Long.TYPE;
        ElementBaseUtil3.listOfString_2[16] = "java/lang/Long";
        objectArray[17] = "U\u001cv*_hI\u0006tvE|Y\u0005?gAt_\u0000e*\u0179";
        objectArray[18] = "x\"Q\u0005w\u0003d8SYm\u0017t;\u0018Hi\u001fr>B\u0005l\u001bg<\u0018\u01f3";
        objectArray[19] = "h\u0017%b2\u0011t\r'>(\u0005d\u000el/,\rb\u000b6b)\tw\tl\u0430";
        objectArray[20] = "^@Y\u001es\u0019BZ[Bi\rRY\u0010Sm\u0005T\\J\u001e\u045e";
        objectArray[21] = "Tx}\u00036mHb\u007f_,yXa4N+j^$vB#\u007fRd}\u0003\rTTm";
        objectArray[22] = "\u001a6\u0011F\u000fTo\u0016\u001aI\u001e\u001b\u000e\u0018\u0011B\u001aAz";
        objectArray[23] = "{B*\tA\u0014gX(U[\u0000w[cD_\bq^9\tZ\fd\\c\u017d";
        objectArray[24] = "]o\u0011df3Au\u00138|'QvX){4W3\u001a%s![s\u0011dX)Uz\u00138";
        objectArray[25] = "D\u0005`\u0013i;X\u001fbOs/H\u001c)^w'N\u0019s\u0013r#[\u001b)V";
        objectArray[26] = "Kii\f\u0011\u0010BgjER\u001e]rlN\u0015\u001d\u0006c|A\u0019\u000f\\okL\u000fQispJ\u0019\u0011\\ogC\b\u0016GhAZ\u001f\u001aXrmM\u0012";
        objectArray[27] = "OiSIw7SsQ\u0015m#Cp\u001a\u0004i+Eu@Il/Pw\u001a1";
        objectArray[28] = "~-U1\f>~-Bm\u00001dfBs\u0000$c\u0017\u0012/X";
        objectArray[29] = "\u0017\u0010s\u001afr\u0017\u0010dFj}\r[dXjh\n*4\u0005;";
        objectArray[30] = "\u0011']:b\u000e\r=_fx\u001a\u001d>\u0014w|\u0012\u001b;N:q\u000b\u0017{O}>\f\u0017;^{gU\u001d:T`u\u0015\n{y{}\u0019\u0011\u0016Uzd\u001e\u0010!";
        objectArray[31] = "%%,X0k9?.\u0004*\u007f)<e\u0015.w/9?X#n#y>\u001fli#9/\u001950)8%\u0002'p>y\u001c\u001f,z% \b\u0019,j/9?";
        objectArray[32] = "\u0013\f\u0000\"_@\u000f\u0016\u0002~ET\u001f\u0015IoA\\\u0019\u0010\u0013\"LE\u0015P\u0012e\u0003B\u0015\u0010\u0003cZ\u001b\u001f\u0011\txH[\bP$c@W\u0013=\bbYP\u0012\nCMCV\u0014\u0011\u0015_DQ\u0019";
        objectArray[33] = "\u007f.\u001cv|\fp;DB\u0000+";
        objectArray[34] = "\u0005$\u001dYZ/\u0005$\n\u0005V \u001fo\n\u001bV5\u0018\u001eXB\u0001";
        objectArray[35] = "\u0017\u0012LV\u0002x\u0017\u0012[\n\u000ew\rY[\u0014\u000eb\n(\tMY5\u001a\u001bY\u000b\u001cNHB\u0000";
        objectArray[36] = Integer.TYPE;
        ElementBaseUtil3.listOfString_2[36] = "java/lang/Integer";
        objectArray[37] = "\u001b21\u001c]\u007f\u0007(3@Gk\u0017+xQCc\u0011.\"\u001cNz\u001dn\u0011^@h\u0015,%";
        objectArray[38] = "y1\u0014( )e+\u0016t:=u(]e>5s-\u0007(3,\u007fm\u0006o|+\u007f-\u0017i%r`*\u0016q|\u000f\u007f.\u0003j7\n\u007f&\u0004";
        objectArray[39] = "\u001b~S=_\u0003\u0007dQaE\u0017\u0017g\u001apA\u001f\u0011b@=L\u0006\u001d\"Az\u0003\u0001\u001dbP|ZX\u0002eQd\u0003!\u001dbP|Z \u001diC";
        objectArray[40] = "E3a\u000e%\u0004N<pAD\nE7t\u001b";
        objectArray[41] = "\u001a<,\u000egZH\"b\u0007\u0007OX*w\u0002{4\u0015>l\u0005l\f\u0015zw\u0002\u0007\u0005L~+\u0004`JJ<{c";
        objectArray[42] = "\u0002\u0005cPh_\u0017\u0016{0\u041f$\u001c\u0001<Zc\u0019\u0003\u0012<";
        objectArray[43] = "C%$z,\u0013V6<\u001a\u0454hN&9h \u0019M>3s";
        objectArray[44] = "\u001anlm\u007fh\u000f}t\r\u0430\u0013\u0012oml%u\u0001g2}";
        objectArray[45] = "[R\u000e&ECXJ\u0004=(\u03f82\u0007\u001d6UHBX\u000b5C";
        objectArray[46] = "g\u001c%7\u0017\u0010kRd?z\u03d6ZVvh\u0014D'\u000ez:\u0016}";
        objectArray[47] = "))N}Rn6:N\u0017@:(<\u001b{89j-\u0017(\\/o$I\u0017\u00021b)OjZ=0+v";
        objectArray[48] = "u>\u001dY[G\u007fh\u0007A?Z\u007f,\u001eOSh,oE(Y\u0004wm\u0005\u0018\u0002\u0001l`~\u0015\u0005\u0005~>@H\u000fN`P";
        objectArray[49] = ";dFly,.w^\f\u0130W55\u001e3|8f`\u0018l";
        objectArray[50] = "49\u000bC<\u0012':\u0017OG\u00f1_8\n\u0018*K1j\u0014V#";
        objectArray[51] = "\u0012\u0001Kb(;\u0010@[o\u0014\u0324y\u0014]fuj\u001f\u0007U9dQDB\flzo\u0019HGr\u0014";
        objectArray[52] = "X~&`*)\u0006u-lD=V8,l(\u000f\u0002xq6DdR&1q4;D%'\u000byb\u0001(\"5$hJ6L";
        objectArray[53] = "t\\8^Moy\u0001:B6`v\\%Ia7(\u000e}%U4}Z/T\u000b?vV";
        objectArray[54] = "\"y3s[\u007f}0sv\"\u02a7M|\"(_t=#4+I\u000epzq&L0-p:8\"";
        objectArray[55] = "\u000f2$R\u001a$\u0006>'\\k\u0093o5+^\nr\t&#\u0001\u001bIRczT\u0005w\u000fi1Jk";
        objectArray[56] = "\u0004@e#NA\u0007Xo8#\u0109mO$4\u001eK]\u0014!/\u0013";
        objectArray[57] = "-g4\fqFmh,\n\u000b]9\u007f\u0007\u0004mZ9e0;bJ8b*\f\u000bLmi-\\oZh`sc6\u001cno\"]k\u0016%qL";
        objectArray[58] = "<,;r7Zd!8?\u0006Rdz}]gE|\u001d{dlNylpxmT";
        objectArray[59] = "\u0007\u0006[k[\u001d\u0012\u0015C\u000b\u0298f\u0003\u0007XaK\u000b\n\u000b[o";
        objectArray[60] = "y5/F:#j63JA\u012c\u0012;,]'q*;hF \u001a#bl\u001a&}ld.JA";
        objectArray[61] = " +\u0017=q958\u000f]\u014fB~#A3)?&/\u00131\u0010";
        objectArray[62] = "i\u0007m\f9j/P5\u0014Xl?G\t\u0004(kR\u0007<\u000b%m\"X*\b3\u0017o\u0001o\u00056)2\u000b$\u001bX";
        objectArray[63] = "!\u0012\u001a\n\u0002]-Q\u0010\f;\u03fcM\u0000\u0016G\u0004\r$\fUM\u0002";
        objectArray[64] = "Q\u0011k\u0011\b<R\ta\ne\u05298Dx\u0001\u00187H\u001bn\u0002\u000e";
        objectArray[65] = "[u\u001d[\u000b\u0003XvBYi\u0016e2\u0015D\u0014@\u0015m\u0003G\u0002:Yg\u001e[\u0013J\u0006q\u001dMi";
        objectArray[66] = "\u0015Qp\u0001`9\u001c]s\u000f\u0011\u03f3u\u0006}\tl.\u0005Yk\nzT\u0017\u0000y\u0019.j\rCn\u0010\u0011";
        objectArray[67] = "JGHIpVCKKG\u0001\u0161*EEYsV[F]Sh;";
        objectArray[68] = "\u0000\n\u0003(K\u0016\fI\t.r\u0268l\u001f\bj\u0010C\u0006\u001dIz\u001d\u007f";
        objectArray[69] = "\u001aYi,>c\u0013\u000e!xY{\u0012\r\u0012$?n\u0013\u0007%C=o\u0006\u00014shv\u0014QY&%oA\r(!0h\u000fadyc~\u0010_9s(`~";
        objectArray[70] = "\u0012>*a|M\u00151&>\u000eQ\u0014o?P2Y\u0010|\" mO\u0013jXm4\n\u001eof0>A\u0000\u0001";
        objectArray[71] = "E\u001ek>XHG_{3d\u039f.]tm\n\u001bS\u0005x?\b";
        objectArray[72] = " +\u001b\u001fD!,h\u0011\u0019}\u0564L5VRL:12Y^\u0013";
        objectArray[73] = "\t\u0002o\u0004RH\u0005I(D4\u0015\u0002\u0004w\u001aX'QF'}S\u001e\f\ts\u0005YH\u0016\u0011\u0017";
        objectArray[74] = "+1\u007f^\u000f#,$x\u0010c\b\u000f\u0002B=c720=\r\u00120'7s";
        objectArray[75] = "\b#J\u0019DM\u001d0Ry\u01f26Wu\u0015\u001cDK\u0011\"M\u0004";
        objectArray[76] = "(5WG$Ej+\u001dBB\u04d8\u0013tL\u0018?Tc+Z\u001b)./!G\u00078^p7D\u0011B";
        objectArray[77] = "\u001dmCN\u001e=\b~[.\u03c3F\u0016>\\\u0017\u00067Iw\u001c\u0012";
        objectArray[78] = "p/ \u0013\u0017jh|-\u0007o?|>Y\u0004\u0014+x-qiS9s?f\u0019\f/p)\u001c";
        objectArray[79] = "^\u0004B\u007f\u0013tA\u0017B\u0015\u0003$_\u0007\u0006\u0015Ds\u001e\u0006\u0014+\u0019yU\u0018z";
        objectArray[80] = "36:o}[4960\u000fK)s/$\u000f\u001a:k5$\u007fE,h#^2\u001cie&`o\u0016\"{H";
        objectArray[81] = "F\u001f\u001f\u0014VQJ@Q\u0014,\u0003RUH\u000b,RAMR\u000b\\\rWNDqB\u001e\u0012MTMW\nZ\u0013/L\u0016TDA\u0011\u0011\u001c\u001fZ/";
        objectArray[82] = "E\u0018F_ekV\u0010\u0019N^\u0133)IB\u000f04T\u0011N]2";
        objectArray[83] = "<N\u00120'8dC\u0011}\u0016#o\u0013c&p6n\u0019TAr7{\u001fEq'.iO(|,po\u0011\u0016!&;q\u007f";
        objectArray[84] = "|In\u0001y\u0004iZvaq\u007f!^4\u001ac\u001f}_7[\u0018Fe\u001er\u001ax\u001ad\u001d3a";
        objectArray[85] = "X:u\"N\u001e[\"\u007f9#\u01ed1+c4R\u0000L(c6\u001f";
        objectArray[86] = "\u0011\u0006\n@pL\u0018\n\tN\u0001\u055fq\u000fTGs\u001eO\u0015\u0017Pz!LWTFo\u001f\u0011]\u001fX\u0001";
        objectArray[87] = "\u0012Kra\u0019:\u0005]~> 1\u0000\"q<Y/\u0010C|a[3";
        objectArray[88] = "eei\u0015\u0017~i+(\u001dz\u0102X/:J\u0014*%w6\u0018\u0016\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "N\u000fP\u001epn\u0016\u0002SSA{\u0017u\u000e\b:qq\u0003PU-rO^Z\u001e3\u001c";
    }

    private static Class calcClass_636(long l, long l2) {
        Class<?> clazz = null;
        int n = ElementBaseUtil3.calcInt_864(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ElementBaseUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1908(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1909(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1910(long l, long l2) {
        int n = ElementBaseUtil3.calcInt_864(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ElementBaseUtil3.calcClass_636(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElementBaseUtil3.calcClass_636(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElementBaseUtil3.calcField_1908(clazz3, string2, clazz2)) != null) {
                    ElementBaseUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElementBaseUtil3.calcField_1909(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElementBaseUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElementBaseUtil3.calcClass_636(2831485810368928L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1908(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1909(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1910(long l, long l2) {
        int n = ElementBaseUtil3.calcInt_864(l, l2);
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
                clazz3 = ElementBaseUtil3.calcClass_636(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElementBaseUtil3.calcClass_636(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElementBaseUtil3.calcMethod_1908(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElementBaseUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElementBaseUtil3.calcClass_636(2831485810368928L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElementBaseUtil3.calcMethod_1909(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElementBaseUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElementBaseUtil3.calcClass_636(2831485810368928L, 0L);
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

    private static MethodHandle calcMethodHandle_636(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == 'b' || c == 's' || c == 'y') {
                field = ElementBaseUtil3.calcField_1910(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ElementBaseUtil3.calcMethod_1910(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_863(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ElementBaseUtil3.calcMethodHandle_636(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_976(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElementBaseUtil3.class, "calcObject_862", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElementBaseUtil3.class, "calcLong_33", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(ElementBaseUtil3.class, "calcObject_863", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

