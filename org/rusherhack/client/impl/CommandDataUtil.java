/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.CipherUtil35;
import org.rusherhack.client.impl.SettingUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandDataUtil
implements IRenderable2D,
IClickable,
IScrollable {
    private boolean boolValue;
    private double doubleValue;
    private int intValue;
    private final List<String> list;
    private Scrollbar scrollbar;
    private final SettingUtil3 settingUtil3;
    private double doubleValue_1;
    private int intValue_1;
    private int intValue_2;
    private final List<String> list_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public List<String> getList_1() {
        long l = longValue ^ 0x5288F21AA68BL;
        int[] nArray = SettingUtil3.getIntArray_26();
        List<String> list = this.list_1;
        if (nArray == null) {
            if (!list.isEmpty()) {
                return this.list_1;
            }
            list = this.list;
        }
        return list;
    }

    public String getString() {
        block5: {
            Object object;
            block9: {
                block8: {
                    boolean bl;
                    Object object2;
                    block7: {
                        CommandDataUtil commandDataUtil;
                        CommandDataUtil commandDataUtil2;
                        int[] nArray;
                        block6: {
                            int n;
                            block4: {
                                long l = longValue ^ 0x62ABF1F94F2DL;
                                nArray = SettingUtil3.getIntArray_26();
                                CommandDataUtil commandDataUtil3 = commandDataUtil2 = object2;
                                object2 = commandDataUtil3.getList_1();
                                n = commandDataUtil3.intValue_1;
                                if (nArray != null) break block4;
                                if (n < 0) break block5;
                                commandDataUtil = commandDataUtil2;
                                if (nArray != null) break block6;
                                n = commandDataUtil.intValue_1;
                            }
                            if (n >= object2.size()) break block5;
                            commandDataUtil = object2.get(commandDataUtil2.intValue_1);
                        }
                        object2 = (String)((Object)commandDataUtil);
                        bl = commandDataUtil2.list_1.isEmpty();
                        if (nArray != null) break block7;
                        if (!bl) break block8;
                        object = object2;
                        if (nArray != null) break block9;
                        bl = ((String)object).contains(" ");
                    }
                    if (bl) {
                        object2 = "\"" + (String)object2 + "\"";
                    }
                }
                object = object2;
            }
            return object;
        }
        return "";
    }

    public double calcDouble_12(boolean bl) {
        long l = longValue ^ 0x42C5B363A812L;
        boolean bl2 = bl;
        CommandDataUtil commandDataUtil = this;
        double d = (double)commandDataUtil.getList_1().size() * (commandDataUtil.getFontRenderer().getFontHeight() + 1.0) + 3.0;
        if (bl2) {
            return d;
        }
        return Math.min(d, 100.0);
    }

    /*
     * Exception decompiling
     */
    public void setString(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:760)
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

    /*
     * Unable to fully structure code
     */
    public boolean calcBool_118(EditBox var1_5, int var2_6, int var3_7, int var4_9) {
        block23: {
            block24: {
                block21: {
                    block22: {
                        block20: {
                            block18: {
                                block19: {
                                    var5_11 = CommandDataUtil.longValue ^ 58479825552062L;
                                    var7_12 = SettingUtil3.getIntArray_26();
                                    var0_1 = var3_7;
                                    var3_8 = this;
                                    v0 = var3_8.isEnabled_1795();
                                    if (var7_12 != null) break block18;
                                    if (v0 == 0) break block19;
                                    v0 = var2_6;
                                    if (var7_12 != null) break block18;
                                    switch (v0) {
                                        case 264: {
                                            v1 = var3_8;
                                            v2 = v1;
                                            v1.intValue_1 += 3 & 5;
                                            if (var7_12 != null) ** GOTO lbl25
                                            if (v2.intValue_1 < var3_8.getList_1().size()) ** GOTO lbl24
                                            var3_8.intValue_1 = 3 >> 2;
                                            var3_8.scrollbar.setScrollOffset(0.0);
                                            if (var7_12 == null) ** GOTO lbl28
lbl24:
                                            // 2 sources

                                            v2 = var3_8;
lbl25:
                                            // 2 sources

                                            v2.scrollbar.scroll(var3_8.getFontRenderer().getFontHeight() + 1.0);
lbl28:
                                            // 2 sources

                                            CipherUtil35.boolValue_1 = true;
                                            var0_2 = var1_5.method_1882().substring(3 & 4, var3_8.intValue) + var3_8.getString();
                                            var1_5.method_1852(var0_2);
                                            return (boolean)(3 & 5);
                                        }
                                        case 265: {
                                            v3 = var3_8;
                                            v3.intValue_1 -= 3 >> 1;
                                            v4 = v3.intValue_1;
                                            if (var7_12 != null) ** GOTO lbl47
                                            if (v4 < 0) {
                                                v4 = var3_8.getList_1().size() - (3 & 5);
lbl47:
                                                // 2 sources

                                                var3_8.intValue_1 = v4;
                                                var3_8.scrollbar.setScrollOffset(var3_8.calcDouble_12((boolean)(2 ^ 3)));
                                            } else {
                                                var3_8.scrollbar.scroll(-(var3_8.getFontRenderer().getFontHeight() + 1.0));
                                            }
                                            CipherUtil35.boolValue_1 = true;
                                            var0_3 = var1_5.method_1882().substring(3 >> 2, var3_8.intValue) + var3_8.getString();
                                            var1_5.method_1852(var0_3);
                                            return (boolean)(3 & 5);
                                        }
                                        case 258: {
                                            v5 = var3_8.list_1.isEmpty();
                                            if (var7_12 != null) ** GOTO lbl70
                                            if (v5 != 0) ** GOTO lbl71
                                            v5 = 3 & 5;
lbl70:
                                            // 2 sources

                                            return (boolean)v5;
lbl71:
                                            // 1 sources

                                            var0_4 = var1_5.method_1882();
                                            var4_10 = var0_4.substring(3 & 4, var3_8.intValue) + var3_8.getString();
                                            CipherUtil35.boolValue_1 = 4 ^ 5;
                                            v6 = var0_4.equalsIgnoreCase(var4_10);
                                            if (var7_12 != null) ** GOTO lbl108
                                            if (v6 == 0) ** GOTO lbl104
                                            v7 = var3_8;
                                            v8 = v7;
                                            v7.intValue_1 += 5 >> 2;
                                            if (var7_12 != null) ** GOTO lbl95
                                            if (v8.intValue_1 >= var3_8.getList_1().size()) {
                                                v9 = var0_4;
                                                var3_8.intValue_1 = 3 ^ 3;
                                                var3_8.scrollbar.setScrollOffset(0.0);
                                            } else {
                                                v8 = var3_8;
lbl95:
                                                // 2 sources

                                                v8.scrollbar.scroll(var3_8.getFontRenderer().getFontHeight() + 1.0);
                                                v9 = var0_4;
                                            }
                                            var0_4 = v9.substring(0, var3_8.intValue) + var3_8.getString();
                                            var1_5.method_1852((String)var0_4);
                                            return (boolean)(2 ^ 3);
lbl104:
                                            // 1 sources

                                            var1_5.method_1852(var4_10);
                                            v6 = 3 >> 1;
lbl108:
                                            // 2 sources

                                            return (boolean)v6;
                                        }
                                    }
                                }
                                v0 = var2_6;
                            }
                            2981386693900156451L ^ var5_11;
                            v10 = 256;
                            if (var7_12 != null) break block20;
                            if (v0 == v10) break block21;
                            v0 = var2_6;
                            3651343994947574462L ^ var5_11;
                            v10 = 257;
                        }
                        if (var7_12 != null) break block22;
                        if (v0 == v10) break block21;
                        v0 = var2_6;
                        8615238874278424414L ^ var5_11;
                        v10 = 335;
                    }
                    if (var7_12 != null) break block23;
                    if (v0 != v10) break block24;
                }
                v11 = var3_8;
                v11.list.clear();
                v11.list_1.clear();
            }
            var3_8.intValue_1 = 2 & 5;
            v0 = 3 >> 2;
            v10 = 1;
        }
        return (boolean)v0;
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x2BFF03DD654FL;
        if (Globals.Minecraft.screen instanceof ChatScreen) {
            return IllegalStateExceptionUtil.CONST_817;
        }
        return IRenderable2D.super.getFontRenderer();
    }

    /*
     * Unable to fully structure code
     */
    public void setclass_342(EditBox var1_2) {
        block10: {
            block11: {
                block12: {
                    var2_3 = CommandDataUtil.longValue ^ 37467513815413L;
                    var4_4 = SettingUtil3.getIntArray_26();
                    var5_5 = this;
                    try {
                        var5_5.setString(var1_2.method_1882());
                        v0 = var5_5;
                    }
                    catch (Throwable var0_1) {
                        6120760230713266281L ^ var2_3;
                        v1 = new Object[2];
                        v1[3 ^ 3] = var0_1.getMessage();
                        v1[4 ^ 5] = var0_1;
                        JsonConfigurationUtil.CONST_4230.warn("Failed to update command suggestions: {0}", v1);
                        v0 = var5_5;
                    }
                    this = v0.getString();
                    var6_6 = var1_2.method_1882();
                    v2 = this.isEmpty();
                    if (var4_4 != null) break block11;
                    if (v2) break block12;
                    v2 = var6_6.endsWith((String)this);
                    if (var4_4 != null) break block11;
                    if (!v2) {
                        v2 = var5_5.boolValue;
                        if (var4_4 == null) {
                            if (!v2) {
                                block9: {
                                    try {
                                        var7_7 = var6_6.substring(var5_5.intValue);
                                        v3 = this.toLowerCase();
                                        v4 = var7_7.toLowerCase();
                                        if (var4_4 != null) break block9;
                                        if (!v3.startsWith((String)v4)) break block10;
                                    }
                                    catch (Throwable var7_8) {
                                        930586494379718790L ^ var2_3;
                                        v5 = new Object[2];
                                        v5[2 & 5] = var7_8.getMessage();
                                        v5[3 >> 1] = var7_8;
                                        JsonConfigurationUtil.CONST_4230.warn("Failed to update textbox suggestion: {0}", v5);
                                        return;
                                    }
                                    v3 = var6_6.substring(3 >> 2, var5_5.intValue);
                                    v4 = this;
                                }
                                this = v3 + (String)v4;
                                var1_2.method_1887(this.substring(var6_6.length()));
                                return;
                            } else {
                                ** GOTO lbl71
                            }
                        } else {
                            ** GOTO lbl70
                        }
                    }
                    break block12;
lbl70:
                    // 2 sources

                    break block11;
                }
                v2 = var6_6.startsWith(var5_5.settingUtil3.getPrefix());
            }
            if (!v2) break block10;
            var1_2.method_1887("");
        }
    }

    public CommandDataUtil(SettingUtil3 object) {
        block0: {
            long l = longValue ^ 0xC4A1C0E7172L;
            CommandDataUtil commandDataUtil = object2;
            Object object2 = object;
            Object object3 = object = commandDataUtil;
            Object object4 = object;
            Object object5 = object;
            object();
            Object object6 = object;
            ((CommandDataUtil)object5).list = new CopyOnWriteArrayList<String>();
            Object object7 = object;
            ((CommandDataUtil)object5).list_1 = new CopyOnWriteArrayList<String>();
            ((CommandDataUtil)object5).intValue = -1;
            ((CommandDataUtil)object4).intValue_1 = 3 ^ 3;
            Object object8 = object;
            ((CommandDataUtil)object4).scrollbar = new Scrollbar(new Animation(Easing.LINEAR, longValue_1).play());
            ((CommandDataUtil)object4).intValue_2 = -1;
            ((CommandDataUtil)object3).boolValue = 3 ^ 3;
            ((CommandDataUtil)object3).settingUtil3 = object2;
            int[] nArray = SettingUtil3.getIntArray_26();
            JsonConfigurationUtil.CONST_4221.subscribe(new CipherUtil35((CommandDataUtil)object));
            int[] nArray2 = nArray;
            if (!Setting.isEnabled_2549()) break block0;
            SettingUtil3.setIntArray_25(new int[3]);
        }
    }

    public double getDouble_35() {
        double d;
        block2: {
            long l = longValue ^ 0x4329B4B032E6L;
            CommandDataUtil commandDataUtil = this;
            double d2 = 0.0;
            int[] nArray = SettingUtil3.getIntArray_26();
            Object object = this = commandDataUtil.getList_1().iterator();
            while (object.hasNext()) {
                String string = (String)this.next();
                d = Math.max(d2, commandDataUtil.getFontRenderer().getStringWidth(string));
                if (nArray == null) {
                    d2 = d;
                    object = this;
                    continue;
                }
                break block2;
            }
            d = d2 + 5.0;
        }
        return d;
    }

    private static /* synthetic */ boolean lambda$updateSuggestions$1(String string, String string2) {
        long l = longValue ^ 0x60984DEA9618L;
        int[] nArray = SettingUtil3.getIntArray_26();
        String string3 = string;
        string = string2;
        string2 = string3;
        boolean bl = string.toLowerCase().startsWith(string2.toLowerCase());
        if (nArray == null) {
            if (!bl) {
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    public boolean isEnabled_1795() {
        long l = longValue ^ 0x4FDBB501DB29L;
        int[] nArray = SettingUtil3.getIntArray_26();
        boolean bl = this.getList_1().isEmpty();
        if (nArray == null) {
            if (!bl) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_4) {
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

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0xD991DF11BCL;
        int[] nArray = SettingUtil3.getIntArray_26();
        int n2 = n;
        CommandDataUtil commandDataUtil = this;
        boolean bl = commandDataUtil.isHovered(d, d2);
        if (nArray == null) {
            if (bl) {
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        long l = longValue ^ 0x1341FBDF01A3L;
        int[] nArray = SettingUtil3.getIntArray_26();
        boolean bl = this.isHovered(d, d2);
        if (nArray == null) {
            if (bl) {
                this.scrollbar.scroll(-d3 * 20.0);
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x2B31C7DE9779L;
        int[] nArray = SettingUtil3.getIntArray_26();
        double d3 = d - this.doubleValue_1;
        double d4 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        if (nArray != null) return (boolean)d4;
        if (d4 >= 0) {
            double d5 = d - (this.doubleValue_1 + this.getDouble_35());
            d4 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
            if (nArray != null) return (boolean)d4;
            if (d4 <= 0) {
                double d6 = d2 - this.doubleValue;
                d4 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                if (nArray != null) return (boolean)d4;
                if (d4 >= 0) {
                    double d7 = d2 - (this.doubleValue + this.calcDouble_12((2 & 5) != 0));
                    d4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                    if (nArray != null) return (boolean)d4;
                    if (d4 <= 0) {
                        return 5 >> 2;
                    }
                }
            }
        }
        d4 = 0.0;
        return (boolean)d4;
    }

    public void doclass_332_8(GuiGraphics class_3322, EditBox class_3422) {
        IFontRenderer iFontRenderer;
        IRenderer2D iRenderer2D;
        Matrix3x2fStack matrix3x2fStack;
        CommandDataUtil commandDataUtil;
        block13: {
            CommandDataUtil commandDataUtil2;
            block14: {
                block12: {
                    int n;
                    block11: {
                        int[] nArray;
                        block6: {
                            List<String> list;
                            block7: {
                                int n2;
                                int n3;
                                int n4;
                                double d;
                                block5: {
                                    long l = longValue ^ 0x47F886DA8C35L;
                                    commandDataUtil = this;
                                    matrix3x2fStack = class_3322.method_51448();
                                    nArray = SettingUtil3.getIntArray_26();
                                    CommandDataUtil commandDataUtil3 = commandDataUtil;
                                    list = commandDataUtil3.getList_1();
                                    iRenderer2D = commandDataUtil3.getRenderer();
                                    iFontRenderer = commandDataUtil3.getFontRenderer();
                                    n = commandDataUtil3.intValue_2;
                                    if (nArray != null) break block6;
                                    if (n == -1) break block7;
                                    String[] stringArray = class_3422.method_1882().split(" ");
                                    int n5 = 3 >> 2;
                                    d = 0.0;
                                    int n6 = n4 = 3 ^ 3;
                                    while (n6 <= commandDataUtil.intValue_2) {
                                        block10: {
                                            block8: {
                                                String string;
                                                block9: {
                                                    string = stringArray[n4];
                                                    n3 = n4;
                                                    n2 = commandDataUtil.intValue_2;
                                                    if (nArray != null) break block5;
                                                    if (nArray != null) break block8;
                                                    if (n3 != n2) break block9;
                                                    d = iFontRenderer.getStringWidth(string);
                                                    if (nArray == null) break block10;
                                                }
                                                n3 = n5;
                                                n2 = string.length() + (3 & 5);
                                            }
                                            n5 = n3 + n2;
                                        }
                                        n6 = ++n4;
                                    }
                                    int n7 = class_3422.method_1889(n5);
                                    n2 = n7;
                                    n3 = n7;
                                }
                                n4 = n2;
                                IRenderer2D iRenderer2D2 = iRenderer2D;
                                iRenderer2D2.begin(class_3322, iFontRenderer);
                                iRenderer2D2.drawRectangle(n3 - (2 ^ 3), class_3422.method_46427(), d + 2.0, class_3422.method_25364() - 2, Color.RED.getRGB());
                                iRenderer2D2.end();
                            }
                            n = list.isEmpty() ? 1 : 0;
                        }
                        if (nArray != null) break block11;
                        if (n != 0) break block12;
                        commandDataUtil2 = commandDataUtil;
                        if (nArray != null) break block13;
                        n = commandDataUtil2.intValue;
                    }
                    if (n != -1) break block14;
                }
                return;
            }
            commandDataUtil2 = commandDataUtil;
        }
        EditBox class_3423 = class_3422;
        commandDataUtil2.doubleValue_1 = class_3423.method_1889(commandDataUtil.intValue) - (4 ^ 5);
        commandDataUtil2.doubleValue = (double)class_3423.method_46427() - commandDataUtil.calcDouble_12((3 & 4) != 0) - 1.0;
        matrix3x2fStack.pushMatrix();
        matrix3x2fStack.translate((float)commandDataUtil.doubleValue_1, (float)commandDataUtil.doubleValue);
        IRenderer2D iRenderer2D3 = iRenderer2D;
        iRenderer2D3.begin(class_3322, iFontRenderer);
        CommandDataUtil commandDataUtil4 = commandDataUtil;
        commandDataUtil.render(new RenderContext(class_3322, 1.0f));
        iRenderer2D3.end();
        matrix3x2fStack.popMatrix();
    }

    private static /* synthetic */ boolean lambda$updateSuggestions$0(String string, String string2) {
        long l = longValue ^ 0x69D791F674D2L;
        String string3 = string;
        string = string2;
        string2 = string3;
        return string.toLowerCase().startsWith(string2.toLowerCase());
    }

    /*
     * Unable to fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            CommandDataUtil.longValue = VectorUtil.calcUtil3_2(-5315447434806416306L, 7367769507703062986L, MethodHandles.lookup().lookupClass()).calcLong_10(252772061942494L);
                            CommandDataUtil.listOfObject = new Object[178];
                            CommandDataUtil.listOfString_2 = new String[178];
                            CommandDataUtil.doVoid_856();
                            CommandDataUtil.map = new HashMap<K, V>(13);
                            var16 = CommandDataUtil.longValue ^ 34797298526888L;
                            var18_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                v2 = v2;
                                v2[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[4];
                            var23_4 = 0;
                            var22_5 = "\u00c7\u0018dS\u00d2T\u00be\u0094\u009c\u00cc\u0018\u0093\u0080:\b\u00c8P&\u008a\u0016\u0081\u00c7\u00b2\u00a2rwt\u009e\u0096\rm\u0099\u00df\u000b\u008e*\u008cNC\u0001\u0099\u0083]\f\u00c3\u0018\u00b6x\u00edt\u008b\u00c9\u00d4\u00ae\u00f4\u00af8\u0094\u009e\u001f\u00e1\u00eaQ\u00ce\u008c\u0010\nh\u008e\u00d0n\u00f9\u00d4|\u00bf\u0085\u00dbCl\b\u00de#\u00e9\u00ec?\u0099\u00df\u00e5\u00b8$4<\u0085\u0090~\u00b0V";
                            var24_6 = "\u00c7\u0018dS\u00d2T\u00be\u0094\u009c\u00cc\u0018\u0093\u0080:\b\u00c8P&\u008a\u0016\u0081\u00c7\u00b2\u00a2rwt\u009e\u0096\rm\u0099\u00df\u000b\u008e*\u008cNC\u0001\u0099\u0083]\f\u00c3\u0018\u00b6x\u00edt\u008b\u00c9\u00d4\u00ae\u00f4\u00af8\u0094\u009e\u001f\u00e1\u00eaQ\u00ce\u008c\u0010\nh\u008e\u00d0n\u00f9\u00d4|\u00bf\u0085\u00dbCl\b\u00de#\u00e9\u00ec?\u0099\u00df\u00e5\u00b8$4<\u0085\u0090~\u00b0V".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                v3 = ++var20_8;
                                v4 = var22_5.substring(v3, v3 + var21_7);
                                v5 = -1;
                                break block20;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = CommandDataUtil.calcString_833(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "l\u00ad\u009f=\u00832y\u0016\u008b\u0098t\u00ad?\u00ee\u00ceP\u00c9\u00f4,\u00a5\u00ed\b\u0093I\u009c\u0004\u0083\u00cau98\u000b\u0000\u001c~\u00fdU\u0000\u00d6\u008f\u0090*\u00c2\u001c\u009ae\u00d3\u0085\u00fe\u0086\u00a0\u00b1W\u0011\u0090\u008c\u00b0\u00f6\u00d0|\u00dc<\u00f6\u00e3\u00ce\u0004G\u00d4\u0096\u0099\u0088-\u0010:\u00dfK_\u00b7j\u000e.k(\u001f\u00b5h\u00ef\u00e9v";
                                var24_6 = "l\u00ad\u009f=\u00832y\u0016\u008b\u0098t\u00ad?\u00ee\u00ceP\u00c9\u00f4,\u00a5\u00ed\b\u0093I\u009c\u0004\u0083\u00cau98\u000b\u0000\u001c~\u00fdU\u0000\u00d6\u008f\u0090*\u00c2\u001c\u009ae\u00d3\u0085\u00fe\u0086\u00a0\u00b1W\u0011\u0090\u008c\u00b0\u00f6\u00d0|\u00dc<\u00f6\u00e3\u00ce\u0004G\u00d4\u0096\u0099\u0088-\u0010:\u00dfK_\u00b7j\u000e.k(\u001f\u00b5h\u00ef\u00e9v".length();
                                var21_7 = 72;
                                var20_8 = -1;
lbl37:
                                // 2 sources

                                while (true) {
                                    v6 = ++var20_8;
                                    v4 = var22_5.substring(v6, v6 + var21_7);
                                    v5 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = CommandDataUtil.calcString_833(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_9 = var18_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    CommandDataUtil.listOfString = var25_3;
                    CommandDataUtil.listOfString_1 = new String[4];
                    CommandDataUtil.map_1 = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v9 = v9;
                        v9[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[5];
                    var8_13 = 0;
                    var9_14 = "\n3\u00873\u0091\u00b7j|\u0084N)\u00aa;\u00d4Q\u00f0\u0014\u00af\t\u00a5i\u00f9}\u00a7";
                    var10_15 = "\n3\u00873\u0091\u00b7j|\u0084N)\u00aa;\u00d4Q\u00f0\u0014\u00af\t\u00a5i\u00f9}\u00a7".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl81:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u00ec\u008b\u0082jFK\u0099\u0088\u0004fT\u00ee\\<\\O";
                        var10_15 = "\u00ec\u008b\u0082jFK\u0099\u0088\u0004fT\u00ee\\<\\O".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl94:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[2] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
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
            CommandDataUtil.listOfLong = var11_12;
            CommandDataUtil.listOfInteger = new Integer[5];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl121:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 9128146011406332824L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        CommandDataUtil.longValue_1 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        CommandDataUtil.listOfString[0] = "\u00e2\u00bcK(:69\u0080";
        CommandDataUtil.listOfString_2[5] = "java/lang/Boolean";
        CommandDataUtil.listOfString_2[8] = "java/lang/Double";
        CommandDataUtil.listOfString_2[14] = "java/lang/Void";
        CommandDataUtil.listOfString_2[16] = "java/lang/Integer";
        CommandDataUtil.listOfString_2[19] = "java/lang/Float";
    }

    private static Throwable calcThrowable_34(Throwable throwable) {
        return throwable;
    }

    private static String calcString_833(byte[] byArray) {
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

    private static String calcString_834(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x110D;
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
            CommandDataUtil.listOfString_1[n2] = CommandDataUtil.calcString_833(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1055(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandDataUtil.calcString_834(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1199(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1046(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7AA7;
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
            CommandDataUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1047(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CommandDataUtil.calcInt_1046(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1200(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1048(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 15;
            case 2 -> 32;
            case 3 -> 42;
            case 4 -> 4;
            case 5 -> 55;
            case 6 -> 29;
            case 7 -> 0;
            case 8 -> 39;
            case 9 -> 35;
            case 10 -> 20;
            case 11 -> 7;
            case 12 -> 40;
            case 13 -> 13;
            case 14 -> 10;
            case 15 -> 28;
            case 16 -> 53;
            case 17 -> 16;
            case 18 -> 58;
            case 19 -> 61;
            case 20 -> 34;
            case 21 -> 24;
            case 22 -> 38;
            case 23 -> 18;
            case 24 -> 17;
            case 25 -> 5;
            case 26 -> 8;
            case 27 -> 48;
            case 28 -> 12;
            case 29 -> 47;
            case 30 -> 63;
            case 31 -> 9;
            case 32 -> 45;
            case 33 -> 31;
            case 34 -> 54;
            case 35 -> 25;
            case 36 -> 37;
            case 37 -> 52;
            case 38 -> 62;
            case 39 -> 33;
            case 40 -> 49;
            case 41 -> 27;
            case 42 -> 51;
            case 43 -> 43;
            case 44 -> 6;
            case 45 -> 46;
            case 46 -> 26;
            case 47 -> 1;
            case 48 -> 3;
            case 49 -> 57;
            case 50 -> 22;
            case 51 -> 60;
            case 52 -> 2;
            case 53 -> 50;
            case 54 -> 14;
            case 55 -> 30;
            case 56 -> 21;
            case 57 -> 59;
            case 58 -> 11;
            case 59 -> 44;
            case 60 -> 19;
            case 61 -> 23;
            case 62 -> 56;
            default -> 41;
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
        CommandDataUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_856() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\n-GRE!\u00167E\u000e_5\u00064\u000e\u001f[=\u00001TR^9\u00153\u000e\u0461";
        objectArray[1] = "r.\u001d\u0017W+l&\u0007X57k;";
        objectArray[2] = "\u0010&\u0003\u007fiO\f<\u0001#s[\u001c?J2wS\u001a:\u0010\u007frW\u000f8J\u04a9";
        objectArray[3] = "nb";
        objectArray[4] = "\u001fp\u001b)\"w\u0014\u007f\nfXs\u0007~\u001a)nw\u0010";
        objectArray[5] = Boolean.TYPE;
        CommandDataUtil.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "\u001f4|=3h\u0014;mrNp\u0007<d;";
        objectArray[7] = "W:t\u0010l\b\"\u001a\u007f\u001f}G_\u0002l\u0018t\u000e7";
        objectArray[8] = Double.TYPE;
        CommandDataUtil.listOfString_2[8] = "java/lang/Double";
        objectArray[9] = "\u0003\u0007xbzh\u001f\u001dz>`|\u000f\u001e1/dt\t\u001bkbim\u0005[m)fy\t\u00071\u0005Zx\u0002\u0011z>i\u007f\u0000\u0010-\b";
        objectArray[10] = "zO<\u00055@fU>Y/TvVuH+\\pS/\u0005&E|\u0013)N)QpOub\u0015P{Y>Y\"G'y";
        objectArray[11] = "\u0013&\u0012Lyf\u00118[/r}\u000e=\rQk;\u001a\u0007\u0001\u0003pb";
        objectArray[12] = "M\u0014\nEY&Q\u000e\b\u0019C2A\rC\bG:G\b\u0019EJ#KH\u001f\u000eE7G\u0014C\rD=VH$-D=V4\b\u0005O6P\u0003\u001f";
        objectArray[13] = "[j1\u000b\u001f\u0002[j&W\u0013\rA!&I\u0013\u0018FPv\u0016@";
        objectArray[14] = Void.TYPE;
        CommandDataUtil.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "]\u001c5\u0005J>A\u00067YP*Q\u0005|HT\"W\u0000&\u0005Y;[@ NV/W\u001c|y]%V\u000b hW%F\u000b*_";
        objectArray[16] = Integer.TYPE;
        CommandDataUtil.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "O#Z6_\u0011O#MjS\u001eUhMtS\u000bR\u0019\u001d,\u0000";
        objectArray[18] = "iL2!P\ntYj\u0003\u0011\u0007l_";
        objectArray[19] = Float.TYPE;
        CommandDataUtil.listOfString_2[19] = "java/lang/Float";
        objectArray[20] = "$P\u0014\t*n&N]j!u9K\u000b\u001483-";
        objectArray[21] = "Q\t3\u0007\u0019^M\u00131[\u0003J]\u0010zJ\u0007B[\u0015 \u0007\u0002FN\u0017z\u0155";
        objectArray[22] = "\u001fMh#\u0006\n\u0014Bylg\u0004\u001fI}6";
        objectArray[23] = "vNy\nHGjT{VRSzW0GU@|\u0012|MTV7~wJ^\u007fxR\u007fC_@[]mA";
        objectArray[24] = ":\u0000=TvT1\u000f,\u001b\u001bP1\u0013\u0018P)M5\u000f(P";
        objectArray[25] = "EOzqGeN@k>$h[F";
        objectArray[26] = "!(\u0000=C9=2\u0002aY--1Ip]%+4\u0013=\u046e";
        objectArray[27] = "Cy\u001e\"\u0017|_c\u001c~\rhO`Wo\n{I%\u0015c\u0002nEe\u001e\")fKl\u001c~";
        objectArray[28] = "^\u0006U\u0012/aB\u001cWN5uR\u001f\u001c_2fTZ^S:sX\u001aU\u0012\u0014X^\u0013";
        objectArray[29] = "\u0015A*R\u0007\\`a!]\u0016\u0013\u0001o*V\u0012Iu";
        objectArray[30] = "1\t\\\u001c?f/\u0001FSXg>\u001aK\t~a";
        objectArray[31] = "r\u0016\u0004DR&n\f\u0006\u0018H2~\u000fM\tO!xJ\u0000\u0005M>|\n\u0007Dc<p\t\u0002\u0004D\u001e|\n\u0002\rE!";
        objectArray[32] = "M\u001dF\u001cB5S\u0015\\S//K\u0010U\u001e\u0018)H\u0012";
        objectArray[33] = ")L\u0006R\u0007B5V\u0004\u000e\u001dV%UO\u001f\u001aE#\u0010\u0002\u0013\u0018Z'P\u0005R6X+S\u0000\u0012\u0011s'J\u0000";
        objectArray[34] = "`\u0015\u001ex\u007f.|\u000f\u001c$e:l\fW5b)jI\u001a9`6n\t\u001dxL9|\u0013\u000b7n/L\b\u0014;l5k";
        objectArray[35] = "v\u0018&*(D\u00038-%9\u000b~ >\"0B\u0016";
        objectArray[36] = "\u0003%]]\u001e%\u001f?_\u0001\u00041\u000f<\u0014\u0010\u0003\"\tyY\u001c\u0001=\r9^]/?\u0001:[\u001d\b\u0014\r#[W!5\u0018?U\u0017(1\u00186";
        objectArray[37] = "|s*\rt\nb{0B<\nxq(\u00055\u00118B.\t>\u0016us(\t";
        objectArray[38] = "\u0002\u0002a\\d\f\u001e\u0018c\u0000~\u0018\u000e\u001b(\u0011y\u000b\b^e\u001d{\u0014\f\u001eb\\U\u0016\u0000\u001dg\u001cr,\u0019\u0019j\u0001";
        objectArray[39] = "L6\u000b}l\u0015P,\t!v\u0001@/B0q\u0012Fj\u000f<s\rB*\b}]\u000fN)\r=z$B0\rw_\u0012D1\u00016p\u0014g%\u00182";
        objectArray[40] = "\u0000=\fk9v\u000b2\u001d$Tv\u000b/\t";
        objectArray[41] = "l\bn6H.r\u0000ty\u0015/t\fy:H\br\u001b}6\u000b";
        objectArray[42] = "\u001dXTq\ti\u0001BV-\u0013}\u0011A\u001d<\u0014n\u0017\u0004P0\u0016q\u0013DWq\u000bn\u001dIV,\bu\u001cM\u001d\u001c\u0014q\u001fK];+n\u001dIV,\bs\u0000";
        objectArray[43] = "[kQY\u0012pGqS\u0005\bdWr\u0018\u0014\u000fwQ7U\u0018\rhUwRY\u0010w[zS\u0004\u0013lZ~\u00184\u000fhYxX\u00130w[zS\u0004\u0013lZ~e\u001e\u000en";
        objectArray[44] = "2L Jih.V\"\u0016s|>Ui\u0007to8\u0010$\u000bvp<P#Jzo:K*\u0001uisN&\u0016hx/\u0010\u000e%iz";
        objectArray[45] = "_F(rb=*f#}srKh(vw(?";
        objectArray[46] = "P\b@$Z\u0014%(K+K[D&@ O\u00010";
        objectArray[47] = "xtL\u0017H\u0012dnNKR\u0006tm\u0005ZU\u0015r(HVW\nvhO\u0017J\u0015xeNJI\u000eya\u0005zU\nzgE]j\u0015xeNJI\u000eyaxPT\f3VYVY\u0002duN]y\bzkJW^";
        objectArray[48] = "(w\u000bQ{#]W\u0000^jl O\u0013Yc%H";
        objectArray[49] = "j=XN\u0016wv'Z\u0012\fcf$\u0011\u0003\u000bp`a\\\u000f\tod![N\u0001zf*O\u0014\rmk<\u0011#\u000boh.Q\u0004!zf*O\u0014\rmk";
        objectArray[50] = "zz1\u000fwRf`3SmFvcxBjUp&5NhJtf2\u000fuUzk3RvN{oxbjJxi8EUUzk3RvN{o\u0005HkL1E3UmHqX$NfBf{9S";
        objectArray[51] = "\u0007%.aW\u001c\u001b?,=M\b\u000b<g,I\u0000\r9=aL\u0004\u0018;g\u054b";
        objectArray[52] = "I]5\u001f\u001bLWU/PvVNL\"\fTMLN";
        objectArray[53] = "pGo\t~\u0002l]mUd\u0016|^&Dc\u0005z\u001b{Bx\u0003v[o\t_\u0012kAaIk";
        objectArray[54] = "c\u0004,\u000b~i\u007f\u001e.Wd}o\u001deF`ui\u0018?\u000bmleX>Qep\u007fX$Gfyo\u00028\u000b_\u007f~\u0019'In}~";
        objectArray[55] = "e1}t`\u001by+\u007f(z\u000fi(49}\u001com{4{\u0003k7s5|@K-s7s\u001ac,t";
        objectArray[56] = "!gwcYL=}u?CX-~>.DK+;u;NW:;U;NW:We>";
        objectArray[57] = "}=";
        objectArray[58] = "G\u000f\u0007\u0019Z\u001f[\u0015\u0005E@\u000bK\u0016NTG\u0018MS\u0001YA\u0007I\t\tXFDm\u001c\u0013^F\r";
        objectArray[59] = "f38^\u0001cz):\u0002\u001bwj*q\u0013\u001f\u007fl/+^\u0012f`o-\u0015\u001drl3q9 u`2,\u001f\u0001wk-:";
        objectArray[60] = "&hC0\u0013Z&hTl\u001fU<#Tr\u001f@;R\u0004/N";
        objectArray[61] = "\t7@>O[\t7WbCT\u0013|W|CA\u0014\r\u0000#\u0015";
        objectArray[62] = "q\u0015\u000e:\u001d/m\u000f\ff\u0007;}\fGw\u00033{\t\u001d:\u000e*wI.x\u00008\u007f\u000b\u001a";
        objectArray[63] = "H0\u007f\b\u0013\u000bT*}T\t\u001fD)6E\r\u0017B,l\b\b\u0013W.6T\u0004\u0010C'j\b\u0110";
        objectArray[64] = "1Ov~7}*Fw\u0011\u009d\u0002+Vn,<9%\u0015x";
        objectArray[65] = "tP=\u0003z9.WrLE*&S#\u001aEq*Z\"\u0016='4@}|u#tQx\u00045;0EB\u0015z:2@)\u001f&!:<";
        objectArray[66] = "U{\u0012q<3\u000bc\u0013!N(\u0006w\u001d,4R\u0001(@>\u007f#Pu\u0003~N;Tk\b=%1\bp\u0000A";
        objectArray[67] = "E%*N?<\u0005=nZ\u0005+\u0018:N_\u007f%\u0013)JBi8\u0015F)Lx=\u0010\"\u007f\u001ey}ux-C9/\u001fv*QaD";
        objectArray[68] = "b\u001dN\u0011f$4OOQ\u0003-8\u001eH7b<>r\u000f\u0007~9;\u0016YU\u007fy^IW\u0011:*1\u000f\u000e\u00019@";
        objectArray[69] = "#7nBpn8>o-\u01ec\u0011|5f\u0014\u007f~:lv\u0017";
        objectArray[70] = "\u0012p\u0019?\u0001m\n,\u0004}=<\u001bn)kT/\u000bh\n}=-\t{Zh\u0006#Jmg";
        objectArray[71] = "B&fZf\u0019\u0016$}\f\nLF2t<wHl3}\u0002cDKT$\bw[B0rZv\u001b'1j\u00197N\u001ceh\u0002a\"";
        objectArray[72] = "4WF\u0015c[1J\u0013\u001cXY?L6\u00149_)]\u0004p(R7\u000b\u001fM'O<\u000e\u007f";
        objectArray[73] = "\\!\u0007\u0005\u0011aO8\u000b\u0012 nW&\u001c}\u001c~C%\u001f\u0019J,Bez\u0002\u001eo\u0000d\u0019\u001eRoW\\\u0013BZhB7\u0019\u001eA`>";
        objectArray[74] = "\fs\u0003Y?\b\r\"_\u001d\u0006\u0002\u000es\u001c\u0006k\r\bga\u001dy\u0002IrZ\u0013:\u0014t";
        objectArray[75] = "no&irF.wb}HR$ef_4D?jv\u0004tQ#u|`\"\u0003\"5\u0019:p^bgs4wL:\f'<(\u00025f);:Z^f\u007f=9\u0007;|$54>`4y8#Tn3k`H";
        objectArray[76] = "b\u001a9\f\u0018\u00068\u001dvC'\u0012;\u001aF\u001a\u0018\u0005$\n-\u0010D\u001e,v";
        objectArray[77] = "W\\b8)\u0000\u0001\u000ecxL\u001f\u0016Yd=6\u0005\r\\\u001f+*]\u001a\nz1qU\u00173#.1\u001d\u000eWu|0]k";
        objectArray[78] = "qnOz\u0010{&.\u000bhJ\u000b\u0549WH~\u000b2\"8\u000e'\u001b1H";
        objectArray[79] = "a[H\u001c\u001a\u0007o\u0018^!\u000eQzC_L5R\u001f]\u0011\u0018L\u0001/\u0014][\u0015<$@X\u0018\u001eSb\u0019H\u001bt";
        objectArray[80] = "`!3D.f&9gI\u0017\u02c3Yc8Ke;i&c\u0007jiY3<Cn%29`XfY";
        objectArray[81] = "^7^\u0010\u00163E>_\u007f\u042dLP7\u0016\u000eJ)Jl\u001e\u0003";
        objectArray[82] = "!,\u0019\u000e)h{+VA\u0016}d)\u0019+{zb)\u0000\u001er|\u001e~^\u0011*ztpY\u0003r\u0011 x\u0006M}{.\u007f\u0014\u0015\u0016/& Z\u001a|!!2\u0002q()~|\r\u001b&.l$f\u001bp(oy\u0003\u0001+ b@\u000fNlhb+\u0005\u0012w`\u001e";
        objectArray[83] = "|\u001d\u0000#\t&g\u0014\u0001L\u0005Y#B\u001a+\\7#E\u000e+lb!\u0010\u0016|\u0002b&\u0004\u0016L";
        objectArray[84] = "\u0014\u000b-'A,BY,g$4O 7!I2c\r+3$tG\u0019);@\"\u0015\u0018i^";
        objectArray[85] = "]@-9&\b\u001fD$$<p\u001f\u0014?\u0004/\n\u0003\u001d'\u0018*\u001e\u001f\u0014?_zH\u0004E(5tO\u0016\u001dC6{\n\u001d\u0005(<'\u0011\u0015y";
        objectArray[86] = "\u001c\"\u0017B\u0005P\u0005f\u001a\u0012xT\u0017\"F/\u0002X\u0016(MC\u0017X\u0000g+";
        objectArray[87] = "\u001cSDV3\u001eJ\u0001E\u0016V\u001eMZVS6zJZ\u0000^o\u001fP\u0001\bSV";
        objectArray[88] = "!\u0018oMsQwJn\r\u0016Tf:wLjD\u001dLvM/_r\n/],5";
        objectArray[89] = "]B\u0016TO#FK\u0017;\u04e9\\SB^J\u00139I\u0019VG";
        objectArray[90] = "\u000e\rh<,\"\t\b:h@z\b\u001f10,H\\Sah@#\n\u001e(2$uX\u001fhW) \u001f\u001a-<#|\u0004\u0012Q";
        objectArray[91] = "h2~(>`h5j(\u000ea>wP\"uu:dxO2a.rp+d3/2\u0015";
        objectArray[92] = "8M\"wx0#D#\u0018\u0160Ob\u00133$v%l\u0014!|";
        objectArray[93] = "I'\u007fQY\u0001\u001cl*\\0A\u0011-\u0000XLC\u0017%E\u000eB\u0003\u0016<}[\tV\u001bU";
        objectArray[94] = "_pR*B\tDySEH\u001bGXD#[,VpO(]\u001bA\u0016\u0013&\u0018\u001b\u0001nS>\\\u000f;";
        objectArray[95] = "#\tzn\u0004\u00028\u0000{\u0001\u0314}|\u000br8\u000b\u0012:Rb;aC\u007f\u000f7j\u000bMx\u001do\u0001";
        objectArray[96] = "eTHL\n\n>\u0004IAg\\l\u0014\u000e(\tAp\u0014\u0002M\u0000\\eTr";
        objectArray[97] = "j\fy\u0005\u0007b>\u000ebSk6b\u0002N\\\n0t\u0013|8\u001b=jEg\u0005\u0014 a@\u0007";
        objectArray[98] = "u;\u001bu;/wjZugR4a^D<37}Ae\u001d5<\u0006O -+0mE|6#L";
        objectArray[99] = "LMx\u000b\u007fEL@?TB\u0551-G\u007f\u0005?\u0002GH8[x";
        objectArray[100] = "e~li\u001eQ1|w?r\u0005mpI)\u0018!giw=\u0014\u0006{\fl+\u001bWn7bh\rj";
        objectArray[101] = "\\\f&B\u001e/\n^'\u0002{1\r\u001b?R\u0010&`\f&YA)\u0003\\?W\u0011K\u000f\u001e9\u0001\u0019(_\u00077Q{w\u000f\u001e\"^\u001f!]\u001fb;";
        objectArray[102] = "0#5*<w7&g~P/61l&<\u001dgs0{oJ1+50i/+p==P";
        objectArray[103] = "\u0016+ d\u001f)M{!iry\u001b`\\m\u0002er ~yKs\u001df'iH\u0019";
        objectArray[104] = "Qn3\u0013wd_-%.r;Bx .p`Uh&Ez<N`Z";
        objectArray[105] = "?@6\u007fXM$I7\u0010p2e\u001e',VXk\u00195t";
        objectArray[106] = ",\u0015\f\n'\u0007.DM\n{znCP\u001b0\u001dobV\u0010KD-H\r\u000b!J*ZU`uBu\u0014Z\n{EgL1^s\u001a)C[Pt\bq(\u000fX+F~B\u0001_9\u001e\u0015A\u000e\u001a2\u0006~KR\u0001:z";
        objectArray[107] = "\u000e\u0019\u00198$I\u0019Z@aZ}/n'ia\u0019_\\I~\"@\u0006";
        objectArray[108] = "'HyR?Zw\u0019`Pg8\u0367w?\u0006\u007fS!\u0015oWfQy";
        objectArray[109] = "Wp\u0007\"\rWPuUva\u000fQb^.\r=\u0005.\u000exa\u0000Z'Op\u0004\u001a\u0001/BI\u000b\f\u0005o\u0007,\u0011W\rb>";
        objectArray[110] = "-d\u0012XBxj \u001c^x~<`>\u001a\u0017l4q\u0011\u001c x+g\u001a\u001axk!l\u0005\u0006\u0014~!zJ`\u0005j=-\u0011\u001f\u0001 h\"w";
        objectArray[111] = "kb~U\u000e\u000b))t\u0001k^{'PC\u0011K{=gs\rMl*\u001bLRJj\"}^R]k[";
        objectArray[112] = "@DWyZ\u007fN\u0007AD](R;P?E4N^Y\"Pt>\u0000Z=\r.QF\u0003-\u000eD";
        objectArray[113] = "\fX\u0005x\\5\u0002^Rz?\u04e8~\u001c\nh\u0006-\u0011ZSx\u0005";
        objectArray[114] = "o]\u0014\u00188\u000e:_\u0003\u001eR\u0118\u0002\u001c\u0016^+TfJD_k1>O\u0004Z7Uh\u001d\u0005\u001aR";
        objectArray[115] = "ELs\n4BBI!^X\u001aC^*\u00064(\u0017\u0012z[XCA_3\u0004<\u0015\u0013^sa";
        objectArray[116] = "M\u0002_W]#V\u000b^8~\\W\u001bG\u0005VgYXQ8";
        objectArray[117] = "=\u001c_Ll\u0000\u007f\u0018VQvxy]]Cr\u0015\u0004L\u000ePw\u0004oFRK\u007fx";
        objectArray[118] = "V&,3\u0004g\u0000t-sax\u0012-06a?\u00054(/\u0005iW5hJ\u0011g\u000fr1w\u001ez\u0004wQ";
        objectArray[119] = "IT0,9$\u0017L1|K*\u001aB\tq-)\u001aD>fKz\u001bA,#2 \u001c\u000ec\u001c";
        objectArray[120] = "\u0015=\b9fT\u000e4\tV\u01a2+Hb\u00170aS\nf\u001e-{";
        objectArray[121] = "uU\u0012\u0005i33MF\bPc!Rz\u0002=b-^\"D?q5KF\u0012mpu.";
        objectArray[122] = "\u0006!\u0015\u001b9VO`UJf$Df\u0002P0^^q\u0005+5_Nk\u0018N<B[+hBd^Fg\u0003H8EN\u001b";
        objectArray[123] = "]5o44{Fh88Z\"\\0^;b'\u0001=45e5YV`=:{V<n:(#=hfef,Wfaw>G";
        objectArray[124] = ";CQ,\u007f,yGX1eTy\u0011E-y0\u0002D\u0007*!?hJ\u00008yTkEE3a?a\u0019^;\u001d";
        objectArray[125] = "l8\u000f%s\u001db{\u0019\u0018fG`*fr{\u001fc~\u0003h \u0017nG";
        objectArray[126] = "g0\u0013\\gf1b\u0012\u001c\u0002y&5\u0015Yxc=0nOd;*f\u000bU?3'_\u0004C;sb:\u001e\u00183~[c\u0001X{g?5SY;\u0002";
        objectArray[127] = "Hx.&b@F;8\u001bm\u0007[}.gk\u00016cw!h\u0016\u00068' e{";
        objectArray[128] = "\u0017:\\&S|\u0019yJ\u001bT+\u0005\fQ\u007f=\"\u0013~T%TwP<Q\u001b\u0006#\u0010|_t@z\u0000\u007f5";
        objectArray[129] = "\u0005WK'\u0015IR\u0017\u000f5O9\u01d8nL#\u000e\u0000V\u0001\nz\u001e\u0003<\u0007H=\u000eEW\r\u0014&\u00069";
        objectArray[130] = "b\u001f\"3\u0012_y\u0016#\\\u0433 :\u0016.%\u0012DlD/ew";
        objectArray[131] = "E$3\tl\rE)tVQ\u0573$vuKaWV?4\u000b0\b";
        objectArray[132] = "qJs0wQjCr_sUUK|2hCy,<gr\u0012~F2``J\u0015\u0012:?.E\u007f\u001c=-v..H{fxAh\u0011ke\u0012";
        objectArray[133] = "^/\u0013\u0001R\u0014\u001d\u007fO\n\tf\u001fq\u0018\ni_]w\u000b@\u001b\u001c\r+\u0000\u001bi";
        objectArray[134] = "\u001cqv\u0011Sh\u0007xw~\u0518\u0017Dxz\u0007Ss\u0012*{G6~Gm~\u0002]t\u001bvv~";
        objectArray[135] = "9~(\u0006*{n>l\u0014p\u000b\u03dbG/\u000212j(i[!1\u0000";
        objectArray[136] = "+\tnf=(7\u0003'eSy?\b{!:j?5g=/\u007f\"*w /\u00167\u001chf?-c\u001es0S-6\u0017/1<ko\u0007,[hr+W|4.+;T\u0016%,\u007fo\u0000-+oiR";
        objectArray[137] = "5DA;$r;\u0007W\u0006%$7;B`s8r^X;{5KUSw:9.\\NbzI";
        objectArray[138] = "#)Y%[Ka-P8A3u}K\u0019TUv}M\u0003TRupKC\u0007\u000bz,\\)\t\fht7}\u0001S&{]s\u0006A~\u0010\t{Y\u000fqz\u0007|KW\u001a";
        objectArray[139] = "i?e^D\u0015g|scQRm-e\u0006*Up#s]VI*+5c";
        objectArray[140] = "\u0014-\u0004A\u0015\u000fAfQL|KQ6XZ\u0018^W2>M\u0017U\u00150Z\u001c@]T_RJ\u001e\tD;\u0003\u001d\u0016H+3A\u0011\u0016JKa\u0005_\u00047";
        objectArray[141] = "0\u0017!IZkfE \t?tp\u0011&LDPm\u0004<0\u0003`q\u00019TU2pA\\\u000b[v5\u00123M\u0002f6x";
        objectArray[142] = "0W0(9\u0007e\u001ce%PGr^j\r9CuDzHoM5Ecp:\u0006`H\n";
        objectArray[143] = "O&Lwm\u0018\bbBqW\tI9B\",\nx9L*>\u0017_^M-)H\u000f`Uq4\n3bF2.\u0014W4\u00143nqNgL$2K\f,FpW";
        objectArray[144] = "zu2&1\u001f~?g)W\u000fjr\u0005j8\u000fju\"v0\u0006|\u000e#.2\u000bb4ae8_\u0007t&+:\u001d\u007fmb&j`;a#n2\u0004m3\".W\u001exgcyl\u0010;q^";
        objectArray[145] = "]8-V\b=Z=\u007f\u0002de[*tZ\bW\fk/\u0003X\u0000\\0-L]eFk%Ad";
        objectArray[146] = "!J%~\u0017,/\t3C\u0005p\u0016O6*\b\u0017 \u000b2}At<G2*yhaKr{\u001at-K%C";
        objectArray[147] = "X_9\":\bCV8M\u026ew\u0002\u0001(q4\u001d\f\u0006:)_";
        objectArray[148] = "\u0000s}a&\u0019B8w5CM\u001c,yq##F.a3)L\u0000wq0C\\\r& ;$ZD4w\n";
        objectArray[149] = "@*mS4\u0011G/?\u0007XIF84_4{\u0012ti\u0002X\u0010D9-]<F\u00168m81\u0013Q=(S;OJ5T";
        objectArray[150] = "\u0006*l\b\u0018~\u001a %\u000bv8\u0005*\u007fX\r;67{H\u0013-\u00191o5J/\u00024qQ\u001c}\u0003t\u0014\u000e\u00129F'{HK)EMjJ\u001f}\u0011vd\t\t@";
        objectArray[151] = "G:lHl\n\u0011hm\b\t\u0003\u0002(xUr/\u00143vKd%\u0012.|15\u0001\u0006,tUcS\u0007l\u0011\nm\u0017B?~L4\u0007AU";
        objectArray[152] = "\u000e|H\u000bQ\u0003\u0015!\u001f\u0007?Z\u0007oy\u0004\u0007_Rt\u0013\n\u0000M\n\u001fG\u0002_\u0003\u0005uI\u0005M[n!AZ\u0003T\u0004/FH[?";
        objectArray[153] = ",mdY\u0010I\".rd\u001f\t\u001fwu\u0018\u000frivt]\u0014\u001d//d^~";
        objectArray[154] = "0=\u0001B2n\"k\u000bWO/_:\u0000S6f;lRRv\u0003ci\u0012W*g5;\u0013\u0017O";
        objectArray[155] = "^9\u0015\u0010\u001d#E0\u0014\u007f\u01ec\\\u0001;\u001dF\u00123Gb\rEx";
        objectArray[156] = "\tW7U\fH\u0012^6:\u02777\u0007W\u007fKPR\u001d\fwF";
        objectArray[157] = "m)H\u00150E-,ZZ:!:uY\u0000'vm+\tYK\u0018jv\u000f^;Y8kHX";
        objectArray[158] = "8`wOC\u0004t<qS|\r$xGV\u001a\u001e$tp1\u0001[,oi\u000bC\u0010&;\f";
        objectArray[159] = "yt-i+@`0 9V^ji|\u0004jW~ut`<\u0005\u007f5\u0011";
        objectArray[160] = "d\u000f\b\u001ex\u000b&\u000b\u0001\u0003bs2[\u001a#q\t:R\u0002?t\u001d&[\u001ax$K=\n\r\u0012*L/Rf";
        objectArray[161] = "\u0014}\u0004,e0ReP!\\\u015c-?\u000f#.m\u001dzTo!?-";
        objectArray[162] = "\u0000V\u001bg)o\u0012V\ffPf\u001f\u0013%v,i\u0015\u0003,r,`r\u0017\u000fyj0\u0011\u0016^%.\t";
        objectArray[163] = "X\u000e\u0016k\u0002PDT\u001e-<EE\u00180}@GCi\f$\u0005\u0014\u001eYEhFM#R\u0011m\u0005FL\u0014H}\u0006,";
        objectArray[164] = "hv>\u0016Xo\u007f5gO&^D\f\\f&m?s=UHz|*d";
        objectArray[165] = "\u001dy\b`\u007f'\u0006p\t\u000f\u0116X\u0007`\u00102tc\t#\u0006";
        objectArray[166] = "+\u001e\u0002Z8\b<][\u0003F\t*Yf(\ff-C\u0005\u0016\u007f\u00037\u0018\r\u001bF";
        objectArray[167] = "~u\\#\u0014=!sJ*\t\u0000\u0003\bb\u001c/ZGp\u0018)\u0014rz/\u001e?\u001do";
        objectArray[168] = "sA!(1#1E(5+[%\u00153\u0014>=&\u00155\t=51\u00153Nmc*D$$cd8\u001cOpk;v\u0013%~l).xqv3g!\u0012\u007fq!?J";
        objectArray[169] = "+\u001aC08\u0001}\u0004YoR\u001cw\u0007E7>.'B\u0019lby%\t\u001f0;ApBJ=R";
        objectArray[170] = "cdB.0/56CnU 8mC>4-$\u000bP*7q=h\u000039!_0[.l!0v\u0002>oK";
        objectArray[171] = "@s/;\\wX/2y`&Im\u001ae\u0005,Mw=N\t5M\u0011mm\u001d0Au;?\u001cp$t#|]%\u001f !g\u000bI";
        objectArray[172] = "25\u001a8B\u0017p1\u0013%Xo`h\u001d;Xo0h\rgJ\u0000v1\u001dd Q3lH5J_4~\u0010^\u001eWk0\u001f4\u0010Pyht7\u001f\u0015rp\u001f=C\u000ez\f";
        objectArray[173] = "n,aD'Q.4%P\u001dF33\u0010N{U\u001e\"?F}U^qfI!B4\u007fa[y)";
        objectArray[174] = "\u0005~~pB+^!el\\\u0014Y*\u001e/\u0002hM:zo\u0007z\u00020";
        objectArray[175] = ">\u0003}\u001d\u00024&_`_>e7\u001dHC[o3\u0007o|Dm1\fx_YpZ\u001d{A\u000603Z?O\u0000\n";
        objectArray[176] = "\u0012\\9%t \tU8J\u0290_OAx7(`\tY,:";
        Object[] objectArray2 = objectArray;
        objectArray[177] = "B\u0001L3\u0003/LBZ\u000e\u0016sF\u0002%7U%M\u000f\\h\u000f%YN%gRnE\u0002Nm\u000euM~";
    }

    private static Class calcClass_760(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandDataUtil.calcInt_1048(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandDataUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2280(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2281(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2282(long l, long l2) {
        int n = CommandDataUtil.calcInt_1048(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandDataUtil.calcClass_760(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandDataUtil.calcClass_760(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandDataUtil.calcField_2280(clazz3, string2, clazz2)) != null) {
                    CommandDataUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandDataUtil.calcField_2281(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandDataUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandDataUtil.calcClass_760(1605128676317036L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2280(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2281(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2282(long l, long l2) {
        int n = CommandDataUtil.calcInt_1048(l, l2);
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
                clazz3 = CommandDataUtil.calcClass_760(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandDataUtil.calcClass_760(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandDataUtil.calcMethod_2280(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandDataUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandDataUtil.calcClass_760(1605128676317036L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandDataUtil.calcMethod_2281(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandDataUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandDataUtil.calcClass_760(1605128676317036L, 0L);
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

    private static MethodHandle calcMethodHandle_760(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00c1' || c == '\u00e2' || c == '\u00fa') {
                field = CommandDataUtil.calcField_2282(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandDataUtil.calcMethod_2282(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1056(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandDataUtil.calcMethodHandle_760(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1201(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandDataUtil.class, "calcObject_1055", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandDataUtil.class, "calcInt_1047", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CommandDataUtil.class, "calcObject_1056", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

