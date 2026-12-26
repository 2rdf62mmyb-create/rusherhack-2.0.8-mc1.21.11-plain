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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.cow.MushroomCow;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Shearable;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.PlayerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class AutoShear
extends ToggleableModule {
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Double> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private List<Entity> list;
    private int intValue;
    private Entity Entity;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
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
    public void onEnable() {
        long l = longValue ^ 0x7268A796EFEL;
        this.intValue = -1;
    }

    private List<Entity> getList() {
        long l = longValue ^ 0x42686EB93B3FL;
        Minecraft class_3102 = Globals.Minecraft;
        Predicate<Entity> predicate = object -> {
            int n;
            block14: {
                double d;
                block13: {
                    long l = longValue ^ 0x3571D0E2B044L;
                    n = VoidUtil8.getInt_79();
                    AutoShear autoShear = autoShear2;
                    AutoShear autoShear2 = object;
                    object = autoShear;
                    AutoShear autoShear3 = autoShear2;
                    double d2 = (double)BlockHitResultUtil.calcFloat_24((Entity)autoShear3) - (Double)object.numberSetting.getValue();
                    d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                    if (n != 0) {
                        if (d > 0) {
                            return 5 >> 3;
                        }
                        d = (double)(autoShear2 instanceof Shearable);
                    }
                    if (n == 0) break block13;
                    if (d != false) break block14;
                    d = 0.0;
                }
                return (boolean)d;
            }
            Shearable class_51472 = (Shearable)autoShear2;
            boolean bl = class_51472.method_27072();
            if (n != 0) {
                if (!bl) {
                    return 3 >> 2;
                }
                bl = autoShear2 instanceof Sheep;
            }
            if (n != 0) {
                if (bl) {
                    return (Boolean)object.booleanSetting_1.getValue();
                }
                bl = autoShear2 instanceof SnowGolem;
            }
            if (n != 0) {
                if (bl) {
                    return (Boolean)object.booleanSetting_4.getValue();
                }
                bl = autoShear2 instanceof MushroomCow;
            }
            if (n != 0) {
                if (bl) {
                    return (Boolean)object.booleanSetting_2.getValue();
                }
                bl = false;
            }
            return bl;
        };
        LocalPlayer class_7462 = class_3102.player;
        return WorldUtils.getEntitiesSorted((Entity)class_7462, predicate);
    }

    public AutoShear() {
        long l = longValue ^ 0x3974D8E2F475L;
        AutoShear autoShear = this;
        long cfr_ignored_0 = 0x77C81B25DF27EACL ^ l;
        long cfr_ignored_1 = 0x368CDEF84AC6B228L ^ l;
        super("AutoShear", "Automatically shears mobs", ModuleCategory.MISC);
        AutoShear autoShear2 = this;
        long cfr_ignored_2 = 0x21CFC4BD2307DFFDL ^ l;
        this.numberSetting = new NumberSetting<Double>("Range", 3.0, 0.0, 6.0);
        AutoShear autoShear3 = this;
        long cfr_ignored_3 = 0x73A3A69D38CA18ABL ^ l;
        long cfr_ignored_4 = 0x4B6FDADCE91B808L ^ l;
        autoShear2.booleanSetting = new BooleanSetting("AutoSwap", "Automatically switch the selected hotbar item to shears", 5 >> 2);
        AutoShear autoShear4 = this;
        long cfr_ignored_5 = 0xBA0F48E21E2B70CL ^ l;
        this.booleanSetting_5 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
        AutoShear autoShear5 = this;
        long cfr_ignored_6 = 0x44A27B3D58967F3CL ^ l;
        long cfr_ignored_7 = 0x555F2F5C797F827AL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Render", "Highlight shearable entities", 3 >> 1);
        AutoShear autoShear6 = this;
        long cfr_ignored_8 = 0x302829BAD5E4DCBCL ^ l;
        this.nullSetting = new NullSetting("Targets");
        AutoShear autoShear7 = this;
        long cfr_ignored_9 = 0x1A752C3D77E98B59L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Sheep", (4 ^ 5) != 0);
        AutoShear autoShear8 = this;
        long cfr_ignored_10 = 0x5E226091DF86356BL ^ l;
        this.booleanSetting_2 = new BooleanSetting("MushroomCows", 5 >> 3);
        AutoShear autoShear9 = this;
        long cfr_ignored_11 = 0x155E22B79EB44B8EL ^ l;
        this.booleanSetting_4 = new BooleanSetting("SnowGolems", (2 & 5) != 0);
        autoShear.intValue = -1;
        Object var4_2 = null;
        AutoShear autoShear10 = autoShear;
        autoShear10.Entity = var4_2;
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.booleanSetting_1;
        settingArray[5 >> 2] = this.booleanSetting_2;
        settingArray[2] = this.booleanSetting_4;
        autoShear.nullSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[2 & 5] = this.numberSetting;
        settingArray2[3 >> 1] = this.booleanSetting;
        settingArray2[2] = this.booleanSetting_5;
        settingArray2[3] = this.booleanSetting_3;
        settingArray2[4] = this.nullSetting;
        this.registerSettings(settingArray2);
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        IRenderer3D iRenderer3D;
        block6: {
            Iterator<Entity> iterator;
            AutoShear autoShear;
            int n;
            block10: {
                block8: {
                    List<Entity> list;
                    block9: {
                        AutoShear autoShear2;
                        block7: {
                            long l = longValue ^ 0x43618920E322L;
                            n = VoidUtil8.getInt_79();
                            autoShear2 = autoShear = iRenderer3D2;
                            if (n == 0) break block7;
                            if (!((Boolean)autoShear2.booleanSetting_3.getValue()).booleanValue()) break block8;
                            autoShear2 = autoShear;
                        }
                        list = autoShear2.list;
                        if (n == 0) break block9;
                        if (list == null) break block8;
                        list = autoShear.list;
                    }
                    if (!list.isEmpty()) break block10;
                }
                return;
            }
            IRenderer3D iRenderer3D2 = eventRender3D.getRenderer();
            iRenderer3D2.begin(eventRender3D.getMatrixStack());
            Iterator<Entity> iterator2 = iterator = autoShear.list.iterator();
            while (iterator2.hasNext()) {
                Entity class_12972 = iterator.next();
                iRenderer3D = iRenderer3D2;
                if (n != 0) {
                    Entity class_12973;
                    AutoShear autoShear3 = autoShear;
                    Colors$ColorMode colors$ColorMode = Colors$ColorMode.STATIC;
                    Entity class_12974 = class_12972;
                    PlayerUtil playerUtil = PlayerUtil.playerUtil;
                    int n2 = ColorUtils.transparency(playerUtil.getEntityColor(class_12974, colors$ColorMode), 0.2f).getRGB();
                    boolean bl = true;
                    int n3 = autoShear3.Entity == class_12972 ? 2 ^ 3 : 0;
                    float f = eventRender3D.getPartialTicks();
                    IRenderer3D iRenderer3D3 = iRenderer3D;
                    ((IRenderer3D)iRenderer3D3).drawBox(class_12973, f, n3 != 0, bl, n2);
                    iterator2 = iterator;
                    continue;
                }
                break block6;
            }
            iRenderer3D = iRenderer3D2;
        }
        iRenderer3D.end();
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x39A781D236C5L;
        AutoShear autoShear = object2;
        Object object2 = object;
        Object object3 = object = autoShear;
        ((AutoShear)object3).intValue = -1;
        ((AutoShear)object3).list = null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                AutoShear.longValue = VectorUtil.calcUtil3_2(4019973722839802665L, 7543261241433951943L, MethodHandles.lookup().lookupClass()).calcLong_10(46011593254270L);
                AutoShear.listOfObject = new Object[107];
                AutoShear.listOfString_2 = new String[107];
                AutoShear.doVoid_380();
                AutoShear.map = new HashMap<K, V>(13);
                var0 = AutoShear.longValue ^ 9578294752963L;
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
                var9_3 = new String[12];
                var7_4 = 0;
                var6_5 = "\u00c5\u00bd\u009b\u00db\u0010\u00fcB\u0013E\u0013\u00b9\u00b6J I\u00calo\u00cd\u001ej\u00a6\u00b7<\u0010L-\u000b\u00bf;\u00cd(F2E:.L\u009fv\u008aX\u00bb\u00d3`qNyl\u00c5\u009d\u00a0{\u00e5\b]\u00e0\u00d5\u0005\u00b7\u0083V\u00df\u00f7\u00cdz\u00f0 M\u0004A\u00e5\u00e6\u00e1\u008b\u00ea\u00811\u00abI\u00be<\u0098\u0014d\u001d\u0084WdKBQ.N\b\u0017\u00c42\u00fa\u0012\u0084\u0091\u0013\u00d0\u0005\u0016\u00ae\u00f8\u00e6\u0001B\u00ef6\u00b6\u0012\u00f72e\u00f9^\u00f9\u00d4ZT\u00ad\f^\u0016\u0096\u00f1\u0010\u00feW\u0090\u00a5e1(\u00de\u0007\u0006\u00ab\u00b0\u00df!\u00c5\u00bf8t\u00b9\u009d\u0000\u00beE.^DR\u00f3Z\u00d6qM\u00d9\u00d7F~\u00020\u00a2u\u00d2\u0096\u00f2~\u001epu\u00d3\u0011\u00c6\u00fc\u00bf\u0007Ow\u00d9\u00bf\u009c\u00b7t\u00fa.\u0012ju\u00cb\u00bcm>\u00866\u0094\u0088\u0010\u00ddm\u00be\u001a\u00f03\u00a3VB\u0018F\u00e4\u00dcf\u001d\u00cd p\u00df8_,Q s\u00f6L\u00f1\u00caN.\u00a0Q\u00ef\u00f3\u0016y1X\u00ae\u0086\"B\u009e%\u00aa\u00c15/\u0018r\u001f-\u00b3\u00d4\u0091k\u0011\u00f4r \u00fb\u00cc\u000eW\u00fd\u00e9\u00b2\u00c1\u0019C,\u00adM \u00b8\n\u00ec0\u00c4m\u00a5\u009c\u00cd\u0082\u0096\u0014\u00d3`\u00e1\u008a\u00caI\u0097y\u00df?\u00f4*\u0086P\u00cd\u00cb\u00e9\u0010~[0\u00d4B\u00b7*\\\fsPP\u00e7x\u00f39$\u00c7\u0000\u00ca\u009a\u0011\u00ca*\u00c4\u00a4\u00a1uK6\u008fl\u0007\u00f4Om\u00a2@\u00bb\u00e4\u00aa\u00cf\u00c8\u00aa\u0098\u0010(]Q\u00f0\u00c7";
                var8_6 = "\u00c5\u00bd\u009b\u00db\u0010\u00fcB\u0013E\u0013\u00b9\u00b6J I\u00calo\u00cd\u001ej\u00a6\u00b7<\u0010L-\u000b\u00bf;\u00cd(F2E:.L\u009fv\u008aX\u00bb\u00d3`qNyl\u00c5\u009d\u00a0{\u00e5\b]\u00e0\u00d5\u0005\u00b7\u0083V\u00df\u00f7\u00cdz\u00f0 M\u0004A\u00e5\u00e6\u00e1\u008b\u00ea\u00811\u00abI\u00be<\u0098\u0014d\u001d\u0084WdKBQ.N\b\u0017\u00c42\u00fa\u0012\u0084\u0091\u0013\u00d0\u0005\u0016\u00ae\u00f8\u00e6\u0001B\u00ef6\u00b6\u0012\u00f72e\u00f9^\u00f9\u00d4ZT\u00ad\f^\u0016\u0096\u00f1\u0010\u00feW\u0090\u00a5e1(\u00de\u0007\u0006\u00ab\u00b0\u00df!\u00c5\u00bf8t\u00b9\u009d\u0000\u00beE.^DR\u00f3Z\u00d6qM\u00d9\u00d7F~\u00020\u00a2u\u00d2\u0096\u00f2~\u001epu\u00d3\u0011\u00c6\u00fc\u00bf\u0007Ow\u00d9\u00bf\u009c\u00b7t\u00fa.\u0012ju\u00cb\u00bcm>\u00866\u0094\u0088\u0010\u00ddm\u00be\u001a\u00f03\u00a3VB\u0018F\u00e4\u00dcf\u001d\u00cd p\u00df8_,Q s\u00f6L\u00f1\u00caN.\u00a0Q\u00ef\u00f3\u0016y1X\u00ae\u0086\"B\u009e%\u00aa\u00c15/\u0018r\u001f-\u00b3\u00d4\u0091k\u0011\u00f4r \u00fb\u00cc\u000eW\u00fd\u00e9\u00b2\u00c1\u0019C,\u00adM \u00b8\n\u00ec0\u00c4m\u00a5\u009c\u00cd\u0082\u0096\u0014\u00d3`\u00e1\u008a\u00caI\u0097y\u00df?\u00f4*\u0086P\u00cd\u00cb\u00e9\u0010~[0\u00d4B\u00b7*\\\fsPP\u00e7x\u00f39$\u00c7\u0000\u00ca\u009a\u0011\u00ca*\u00c4\u00a4\u00a1uK6\u008fl\u0007\u00f4Om\u00a2@\u00bb\u00e4\u00aa\u00cf\u00c8\u00aa\u0098\u0010(]Q\u00f0\u00c7".length();
                var5_7 = 24;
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
                    var9_3[var7_4++] = AutoShear.calcString_242(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = " %\u001a\u00bc\r@O\u00d0\u009b\u00f9\t\u0087\u001fW0\u0097 \u008aX\u00d3\u00df\u009ay\u0002\u00dd\u0006\u007f\u0006(\u008dO\u00c4\u00f9X\u00eb=!\u00d5|\u00e2\u00ab\u00ea\u00a5qvx\u00ffH\u00bf";
                    var8_6 = " %\u001a\u00bc\r@O\u00d0\u009b\u00f9\t\u0087\u001fW0\u0097 \u008aX\u00d3\u00df\u009ay\u0002\u00dd\u0006\u007f\u0006(\u008dO\u00c4\u00f9X\u00eb=!\u00d5|\u00e2\u00ab\u00ea\u00a5qvx\u00ffH\u00bf".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = AutoShear.calcString_242(var10_9).intern();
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
        AutoShear.listOfString = var9_3;
        AutoShear.listOfString_1 = new String[12];
        AutoShear.listOfString[0] = "l\u00a7oH\u00cc=a\u008f\u0086\u0089kV\u00bd\u00f9Ut";
        AutoShear.listOfString[3] = "T\u0084\u00d5F\u00ffy\u00f7*";
        AutoShear.listOfString[6] = "@hV\u00e7\u00b4iKB\u00fb\u00b0C\u00e3\u00d1\u00dbu\u00a5";
        AutoShear.listOfString[8] = "\u00f4\u00c0\u00d0\u00cbe_\u00803b.\u00b0/\u00b3\u00ec\u0083.";
        AutoShear.listOfString_2[3] = "java/lang/Integer";
        AutoShear.listOfString_2[8] = "java/lang/Float";
        AutoShear.listOfString_2[10] = "java/lang/Boolean";
        AutoShear.listOfString_2[14] = "java/lang/Double";
        AutoShear.listOfString_2[23] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_174(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_242(byte[] byArray) {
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

    private static String calcString_243(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44DF;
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
            AutoShear.listOfString_1[n2] = AutoShear.calcString_242(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_419(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoShear.calcString_243(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_449(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_401(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 37;
            case 2 -> 42;
            case 3 -> 55;
            case 4 -> 47;
            case 5 -> 0;
            case 6 -> 26;
            case 7 -> 11;
            case 8 -> 21;
            case 9 -> 36;
            case 10 -> 13;
            case 11 -> 38;
            case 12 -> 12;
            case 13 -> 52;
            case 14 -> 9;
            case 15 -> 60;
            case 16 -> 6;
            case 17 -> 43;
            case 18 -> 50;
            case 19 -> 51;
            case 20 -> 46;
            case 21 -> 7;
            case 22 -> 59;
            case 23 -> 56;
            case 24 -> 18;
            case 25 -> 4;
            case 26 -> 54;
            case 27 -> 1;
            case 28 -> 28;
            case 29 -> 48;
            case 30 -> 15;
            case 31 -> 62;
            case 32 -> 34;
            case 33 -> 61;
            case 34 -> 14;
            case 35 -> 57;
            case 36 -> 45;
            case 37 -> 53;
            case 38 -> 25;
            case 39 -> 63;
            case 40 -> 8;
            case 41 -> 5;
            case 42 -> 10;
            case 43 -> 49;
            case 44 -> 32;
            case 45 -> 41;
            case 46 -> 31;
            case 47 -> 27;
            case 48 -> 33;
            case 49 -> 44;
            case 50 -> 19;
            case 51 -> 16;
            case 52 -> 2;
            case 53 -> 24;
            case 54 -> 20;
            case 55 -> 23;
            case 56 -> 39;
            case 57 -> 22;
            case 58 -> 30;
            case 59 -> 3;
            case 60 -> 40;
            case 61 -> 35;
            case 62 -> 29;
            default -> 58;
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
        AutoShear.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_380() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "N\u0016#\u007f\"\u0014R\f!#8\u0000B\u000fj2<\bD\n0\u007f9\fQ\bj\u008f";
        objectArray[1] = "\u0013\br\u0016 \"\u000f\u0012pJ:6\u001f\u0011;[=%\u0019Tf]&#\u0015\u0014r\u0016\u00108\u0013\u0016pY<\u0004\u0019\u000eaQ<0";
        objectArray[2] = "\u001a;p[ck\u0006!r\u0007y\u007f\u0016\"9\u0016}w\u0010'c[xs\u0005%9\u0309";
        objectArray[3] = Integer.TYPE;
        AutoShear.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\u0011$Y'#G\r>[{9S\u001d=\u0010j>@\u001bxMl%F\u00178Y'\u0002W\n\"Wg6";
        objectArray[5] = ";2M=0#0=\\rQ-;6X(";
        objectArray[6] = "3bW\u00009!/xU\\#5?{\u001eM'=9~D\u0000\u040d";
        objectArray[7] = "a\u0003DV;\u0016a\u0003S\n7\u0019{HS\u00147\f|9\u0001JoH";
        objectArray[8] = Float.TYPE;
        AutoShear.listOfString_2[8] = "java/lang/Float";
        objectArray[9] = "qm\u0015kVxqm\u00027Zwk&\u0002)ZblWTt\u000f&";
        objectArray[10] = Boolean.TYPE;
        AutoShear.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "EP82\u0017_N_)}{\\@]+2W";
        objectArray[12] = "\u0014z6_\b:\b`4\u0003\u0012.\u0018c\u007f\u0012\u0015=\u001e&\"\u0014\u000e;\u0012f6_4:\u0016j4\u0003)*\u000f|8\u001f\u001d";
        objectArray[13] = "qi,fLYzf=)&Znj6b";
        objectArray[14] = Double.TYPE;
        AutoShear.listOfString_2[14] = "java/lang/Double";
        objectArray[15] = "p!kE\u007f\u0001p!|\u0019s\u000ejj|\u0007s\u001bm\u001b.^#";
        objectArray[16] = "rJ^\"\u000b$lBDmi8k_";
        objectArray[17] = "Q99k\u00032Q9.7\u000f=Kr.)\u000f(L\u0003~t^";
        objectArray[18] = "\\\f.S\"\u001f\\\f9\u000f.\u0010FG9\u0011.\u0005A6mIy";
        objectArray[19] = "k\u000e;^cJw\u00149\u0002y^g\u0017r\u0013}Va\u0012(^pOmR)\u0004xSwR\u000b\u001fcS`)(\u0019}L";
        objectArray[20] = "\u000b?\u001cEI\u001a\u00157\u0006\n\u0001\u001a\u000f=\u001eM\b\u0001O\u000e\u0018A\u0003\u0006\u0002?\u001eA";
        objectArray[21] = "7s+rnS+i).tG;jb?pO=o8r}V1/\u000b0sD9m?";
        objectArray[22] = "]6@)\u0007`A,Bu\u001dtQ/\td\u0019|W*S)\u0014e[jRs\u001cyAjni\u0003p\\0Hu\f@F-Kt";
        objectArray[23] = Void.TYPE;
        AutoShear.listOfString_2[23] = "java/lang/Void";
        objectArray[24] = "O:/\u000fQ.O:8S]!Uq8M]4R\u0000j\u0016\u0005u";
        objectArray[25] = "c\n\u0001@.Nc\n\u0016\u001c\"AyA\u0016\u0002\"T~0DYz\u001e";
        objectArray[26] = "s\u001c\t{\u0007\u0007o\u0006\u000b'\u001d\u0013\u007f\u0005@6\u0019\u001by\u0000\u001a{\u0014\u0002u@\u001d,\u0006\u0006y\u0003@\u001c'\u001dh\u000f\u001a<\u001a\u001cQ\u000f\u00004\u0012\u0017n";
        objectArray[27] = "w\u000b\u001cmO.w\u000b\u000b1C!m@\u000b/C4j1Y{\u0012u";
        objectArray[28] = "{L\"yu@gV %oTwUk4k\\qP1yfE}\u0010\u0017\"t]qL\r6d^Un\f";
        objectArray[29] = "j\u001c\b-!\u0005j\u001c\u001fq-\npW\u001fo-\u001fw&M1zT";
        objectArray[30] = "*\u0010\u0019puG6\n\u001b,oS&\tP=k[ \f\np\u00cd";
        objectArray[31] = "\u0003D^T\u0005\u0000*}BN\u0007\\0iRMLM7zT\b\u0011K,|XH\u0005\u0000\u000bmER\u000b@?3";
        objectArray[32] = "Z\b)\u0014]\nF\u0012+HG\u001eV\u0011`YC\u0016P\u0014:\u0014N\u000f\\T;NF\u0013FT\u0007NJ\u0012`\u000e'V\\";
        objectArray[33] = "\u000fec\u001f\u0019I\u0004jrPdQ\u0017m{\u0019";
        objectArray[34] = "\fZH\u0005%a\u0010@JY?u\u0000C\u0001H;}\u0006F[\u00056d\n\u0006IN6`\u0016ZJ\u0005:{\u0007]CNyY\fLZG2W\u0002\\JL8f\u001a";
        objectArray[35] = "i^DX\r\u0014uDF\u0004\u0017\u0000eG\r\u0015\u0013\bcBWX\u001e\u0011o\u0002E\u0013\u001e\u0015s^FX\u0012\u000ebYO\u0013Q,iHV\u001a\u001a";
        objectArray[36] = "\u0017_M\u0002/%>fQ\u0018-y$rA\u001bfh#aG^;n8gK\u001e/%\u001fvV\u0004!e+(";
        objectArray[37] = "&+\\y\u001e-:1^%\u00049*2\u00154\u00001,7Oy\r( w]2\r,<+^y\u000f7$4Z9\bv(+\\y%,,4i2\n=;<U4\t";
        objectArray[38] = "6\b[[\u0019\u0016*\u0012Y\u0007\u0003\u0002:\u0011\u0012\u0016\u0004\u0011<TO\u0010\u001f\u00170\u0014[[%\u00165\u0016o\u0010\u001f\u00170\u0014[";
        objectArray[39] = "O%&f\u001a\u000eS?$:\u0000\u001aC<o+\u0004\u0012E95f\t\u000bIy$>\r\u0015T$o:\r\u0015D23f-\rE95\u001a\r\u0015D23";
        objectArray[40] = "]\u0001u|oZA\u001bw uNQ\u0018<1qFW\u001df||_[]`7sKW\u0001<\u001bOJ\\\u0017w x]\u00017";
        objectArray[41] = "U\u0001zyi+I\u001bx%s?Y\u001834w7_\u001diyr3J\u001f3\u0131";
        objectArray[42] = "l\u001a\ti;)l\u001a\u001e57&vQ\u001e+73q Irnw";
        objectArray[43] = "&I1 gh:S3|}|*Pxmyt,U\" tm \u00153xps=Hx|ps-^$ Pk,U\"\\ps-^$=Q";
        objectArray[44] = "|\u0011^x5ca\u0004\u0006Ztny\u0002";
        objectArray[45] = "q\u0011C6y\u0013o\u0019Yy\u001e\u0012~\u0002T#8\u0014";
        objectArray[46] = "\\` \u000e\u000fl@z\"R\u0015xPyiC\u0012kV<2T\u0014u@<\u0004O\u0011vAG3I\u0011j";
        objectArray[47] = "j\t~R('v\u0013|\u000e23f\u00107\u001f6;`\u0015mR;\"lUj\u0005)&`\u00167?5>j\tjX\u0019=i\u0014k156`";
        objectArray[48] = "3\"n~xPm$37\u001bW\"6+\u0015\u007fK!$StcC8e8\"pC-_i6tIg4?%t\\]0op~^;##4g,";
        objectArray[49] = "M?z'Z\u0019\b~!$;\f\u001aj\u001dcQ>\u001bz:\u007f]\n\r\u0006> \\\u0014\u0015>/\"\nZviz ^\u0017\u0010z6dGe";
        objectArray[50] = "\u0007\u00162\u0019\u0014C\u0000\u001fnU.S\u001aB\n\u0007\u0012\u0000\u0019\\l\u0014^D\u0000.";
        objectArray[51] = "`\u0000\fG\u0007\u000emRU\fg\u00178\u000fN\u0011 \u0007Q\u0002\nE\u0018\u00003\u0002\fC\u0006i`\u0000\fG\u0007\u000emRU\fg";
        objectArray[52] = "\fFxDf%R@%\r\u00057\u0003])5y4\u0007;%Kti\u0007Ry\u001f8fb\u0004&Ij6X\\+\u0014{Y]Xx\u001bjc\u0005U%\n\u0005c\u001aT Nn5\tT5t";
        objectArray[53] = "B&\u001bb.R@u\u0005{L\u0011'p^$p]ZkZ`/=A.Z$,@Z*\u001e{L";
        objectArray[54] = "A;l?fx\u0004z7<\u0007k\u0017~\u000eocy\u0017\u0002kbh<@3l8?uz";
        objectArray[55] = "W%P\u001c_\u0018C'\u0004\f!AQ+[\u0011Ms\u0002o\u0004G!DV*\u0003\u001cX\u0018_l\u0002v";
        objectArray[56] = "Ox#\u0002|fX{d^\u001fOhFQcyo\u0010|y\u000fnlW ";
        objectArray[57] = "z6\u0000YeC%!HL\u0005K\"/]SlG\u001b!]Ch!z+\u0004Qj\u001b\"&Y@\u0005";
        objectArray[58] = "nRG\\\u0013kxXBDvdxU\u0003I\nb~8\u0007\u0010\ba}HDF\b8\u0004";
        objectArray[59] = "@mo\f~\u001a^#.\\CN@pu\u000b\u0014\u0010\u0011#!g#\u001fP-t\u000e\u007fK\u001c\"";
        objectArray[60] = "{\u0002\u001eG\u0003$vPG\fc/-\u0014K\u0018\u000e\u001d#\r\\\u0011c*sP^\u0015\u0001*uV@|";
        objectArray[61] = "[?&i#,Pr}\u0014\u053aJ\u000e3f,3)\u000e}!v";
        objectArray[62] = "P\u0004]{NKN\u0007_1,RU\u0001@;TGU\u0005@+].R\u0012I\"OSWYD?,\u0013_TD9\u0011\u0015^\u0014V@QT@\nE=T\u001fM\u0017&";
        objectArray[63] = "ZFBv\u0007UN\u0007P\u007fm\u0006J\u000bvt\u000b\u0005J\rAcm\u0012\u001fO]#\u0010\u0015\u0016\u0013\u0011\u0019";
        objectArray[64] = "&V\nRE\u000f-\u001bQ/\u0526isZJ\u0017U\ns\u0014\rM";
        objectArray[65] = "\u0017`%/<,\u000eet0\u0003\u007f\u00156!1T,Db}]`*\u0014)z`y/E6";
        objectArray[66] = "{\f\u0003]uecK^U\u001b\u0459\u001f\t\u0015P&zvV\r\r}\n|\u000e\u0007E$7e\u000bVZ\u001b5|\b\bX!mqU\u00197";
        objectArray[67] = "\u007f2\u0001\u001cRyks\u0013\u00158*o\u007f*\u001aD?cs4\u000fQ.a\u0003\u0013O\u0002\"m>\u0017\u001eE,\u0002";
        objectArray[68] = "GZ~R\u000e\u001b\u0018M6Gn\u0007\u0011@:X)\u0017x\u001b$\b\u0001\u0016BC)U\u0010yGZ~R\u000e\u001b\u0018M6Gn";
        objectArray[69] = "n\u0016v ?\u007fx\u001dt+\u0001*o\f\u0005,}$~\u0011%1Z\"x\f%&\u0001yp\u0017u:h&hJ.Jm7\u007f\u001c530<3JH k{~\u0015&6a~fp";
        objectArray[70] = "^%\u0005\bEQH/\u0000\u0010 PY3;NXPQuP\u0018KPDO\u0000\u0010O\u0007\u000e~\u0007J\u0018N4";
        objectArray[71] = "\u0002kv%GoC5w&(:Q'gzD\b\u0006d?\"\u0012_\u00038:rGe[5gc(";
        objectArray[72] = "oY\n}T!v\\[bkrm\u000f\u000ec<!<ZZ\u000f\b'l\u0010U2\u0011\"=\u000f";
        objectArray[73] = "Y(`uZP\u0001,c6'CC\u000eu(DC^%[3'\u001eJ-/?NARptO\u0018A\u0005%}u@LX4\u0012";
        objectArray[74] = "jONGg3j\u0011M]\u000e!\u0013\u0015O\u00042mn\u000eK@m\ruKK\u0004npnO\u000f[\u000e";
        objectArray[75] = "^qf\fd0U<=q\u03d9V\u000b}&It5\u000b3a\u0013";
        objectArray[76] = "E_N<?/N\u0012\u0015A\u00beIC\bJ=&'U\u0002O%";
        objectArray[77] = "^K!|)|J\\*(\u0017U}y\u001c\u0004\\\u000e^K!|)|J\\*(";
        objectArray[78] = "%ZtO\u0005-3PqW`9\"U-M\rCtT%\u000bZrs\u000erB`|,\r%\\Z$!P43";
        objectArray[79] = ";@Vw\u0004Sz\u0000Dy\u007fA*\u0005vs\u0003O;\bpr\u001bI=y\u0007g\u0018\u00137\u0010X\u007fEHG\u0006@tF\u00105\u0012W\u007f\u0012.:\u0003Tw\u001cS?HYj\u007f";
        objectArray[80] = "2\u007f\u001b\\S\b',\u0017M+\u0003%`.^Q\u0010)u\u0012kJ\u0007+gv\n[P*eK\fZ\u00108\u001c";
        objectArray[81] = "]Nf@<\u0014\u001c\u000etNG\u009d!\u000b2O%\u0012\\Jr]+";
        objectArray[82] = "bUj~jks\u0001h)\u0010{h\t|\"G,6^$N{gb\u000efroe6\u001e";
        objectArray[83] = "rDB\u0016cQy\t\u0019k\u01737'H\u0002SsT'\u0006E\t";
        objectArray[84] = "Z\"6\ro\u001f\u0019t6T\u0016\tIb4i-\u000bK*rX*Q\u001ccH";
        objectArray[85] = "\u0007\u0001I\u000f!\u0017\fL\u0012r\u0266q\u0001VM\u000e8\u001f\u0017\\H\u0016]";
        objectArray[86] = "U2x<X)\r6{\u007f%&L<czH\u0001S,czD<RP6tBfD9il\u001f=4?68@)R,z|Y[";
        objectArray[87] = "+XRM7\n=RWUR\u0005:\u007f\tI.\u0015A\r\u000f\f=\u000b{U\u0002Q,d";
        objectArray[88] = "\u0002\u0012F':@^\u001b\u0000&P\\\u000f\u0004[x<nYA\u0006 l9\u0002GJ/5P^\u0013\u0006 P\u0006\u0001ETpj^\f\u0018E\u001f";
        objectArray[89] = "JL>\u0018wF@\u000b;KH\u0003@[eR4\u0014WoiU4\u0018K[\u007f)0GJEg\u0011!E\u001c\u000b\u0004FtGHFbU8\u0003Q4";
        objectArray[90] = "m(%\u0017\u0013\u001e41\"R}\u0017b7G\r\u0001\u0011s*z\f8\u0011i\"r\u0007\u0007xn)oP\u0000\n6-l\u0013}";
        objectArray[91] = "\u007fbR]\bIxk\u000e\u00112X~3\u0015fUD\u0004f\u0018K\u000fDm9\u0000\u0016T49*VNK\t?+\u0016\\2\u000bgg\u0005C\bSj:\u0014,\rW95\u0005\u0016UZd$j\u0016J[a`\u0001@Y[tZ\u0005\u0010\fQv<\u0016\\HH\u0004";
        objectArray[92] = "\bA#\u000be\u0007K\u0017#R\u001c\u0017\u001f\n\u001b\u0002l\u000bvN>Rs\u0018L\u00163\u000fbw";
        objectArray[93] = "\u0002WZpS/\t\u001a\u0001\rFI\u0007\u0010\u00003\u0010 \u0003\u0001\u000fc/ \u0014\n^2F$\u0005\u0005\u000e\r";
        objectArray[94] = "h\u0014!c,:cYz\u001e\u04a0\\=\u0018a&<?=V&|";
        objectArray[95] = "x\t.7`\u0016;\u0012!u\u0010\u04aaAP4!u]*\u0006'!`g";
        objectArray[96] = "Qf\f')?VoPk\u0013(G1U0\u0013>\u0016dS9.:G#]V|~\u0014;F0o2P\"4";
        objectArray[97] = "MO?WbH\u0013Ib\u001e\u0001[NNY\neYHNo\u000bAS_Xk\u001dZPDN\u0002]y[F\bi\u000bj[S2";
        objectArray[98] = "\u0006kV(Qn\u0003 [52|\u0016mc\u0005x\u0013AiV/\bx\u0017zV:2";
        objectArray[99] = "P*AJ2\u0003Rp\u0013\u0007O\u019dl)\f\u001drC\u0005v\u0014@)3QeB\u00186\u000eWd\u0002\nO";
        objectArray[100] = "\tV}QiR\u0002\u001b&,\u04a64Y\u0019 \u0011e]\u0006\u0001}J";
        objectArray[101] = "O * q%[\"~0\u000f|I.!-cN\u001aj}u\u000fyN/y v%GixJ";
        objectArray[102] = "\u0000\u007f8-86\u000b2cP\u0082P\\.3!\"/\b 97";
        objectArray[103] = "\u001fEW\u000b\u00158I\u0003\n_pd\u001az\\\u0001\u00021\u000b\u0004MU\u0000f";
        objectArray[104] = "\u000e\u007f'q<7\u00052|\f\u0489Q\u001b##1&i\u0010~\"o";
        objectArray[105] = "^:[gk\u001dUw\u0000\u001a\u01b4{\u000b6\u001b\"{\u0018\u000bx\\x";
        Object[] objectArray2 = objectArray;
        objectArray[106] = "\t\rx\u000fP\u0011\u0002@#r\u0275w_H-\u0017\u0016\u001c\t[-\u0002";
    }

    private static Class calcClass_337(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoShear.calcInt_401(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoShear.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1011(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1012(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1013(long l, long l2) {
        int n = AutoShear.calcInt_401(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoShear.calcClass_337(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoShear.calcClass_337(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoShear.calcField_1011(clazz3, string2, clazz2)) != null) {
                    AutoShear.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoShear.calcField_1012(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoShear.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoShear.calcClass_337(365177140930690L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1011(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1012(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1013(long l, long l2) {
        int n = AutoShear.calcInt_401(l, l2);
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
                clazz3 = AutoShear.calcClass_337(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoShear.calcClass_337(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoShear.calcMethod_1011(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoShear.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoShear.calcClass_337(365177140930690L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoShear.calcMethod_1012(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoShear.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoShear.calcClass_337(365177140930690L, 0L);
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

    private static MethodHandle calcMethodHandle_337(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c8' || c == 'y' || c == '\u00de' || c == '\u00fd') {
                field = AutoShear.calcField_1013(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoShear.calcMethod_1013(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_420(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoShear.calcMethodHandle_337(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_450(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoShear.class, "calcObject_419", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoShear.class, "calcObject_420", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

