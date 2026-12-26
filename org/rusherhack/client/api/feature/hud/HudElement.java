/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class HudElement
extends ScaledElementBase
implements IHudElement,
IBindable,
EventListener,
ILoggable,
Globals {
    private double doubleValue;
    private boolean boolValue;
    public final ILogger logger;
    public HudElement$SnapPoint snapPoint;
    private final String string;
    private double doubleValue_1;
    public HudElement$Alignment alignment;
    private final List<Setting<?>> list;
    private String string_1;
    private String string_2;
    public boolean dragging;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x43B6C1EE1860L;
        return RusherHackAPI.fonts().getHudFontRenderer();
    }

    public void setStartX(double d) {
        long l = longValue ^ 0xA4468EC6A7AL;
        switch (this.getAlignment().ordinal()) {
            case 0: 
            case 1: 
            case 3: {
                this.setX(d);
                return;
            }
            case 2: 
            case 4: {
                this.setX(d + this.getScaledWidth());
            }
        }
    }

    public void setStartY(double d) {
        long l = longValue ^ 0x1E3FBBE84C1CL;
        switch (this.getAlignment().ordinal()) {
            case 0: 
            case 1: 
            case 2: {
                this.setY(d);
                return;
            }
            case 3: 
            case 4: {
                this.setY(d + this.getScaledHeight());
            }
        }
    }

    public void setDescription(String object) {
        long l = longValue ^ 0x397AA22AE82AL;
        HudElement hudElement = object2;
        Object object2 = object;
        object = hudElement;
        ((HudElement)object).string_1 = object2;
    }

    @Override
    public boolean reset() {
        HudElement hudElement;
        long l = longValue ^ 0x181A68C96671L;
        HudElement hudElement2 = hudElement = this;
        boolean bl = IHudElement.super.reset();
        hudElement2.setStartX(100.0);
        hudElement2.setStartY(100.0);
        return bl;
    }

    public double getStartX() {
        long l = longValue ^ 0x3331BF5AE893L;
        HudElement hudElement = this;
        double d = hudElement.getX();
        switch (hudElement.getAlignment().ordinal()) {
            case 0: 
            case 1: 
            case 3: {
                return d += 0.0;
            }
            case 2: 
            case 4: {
                d -= this.getScaledWidth();
            }
        }
        return d;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x1F1D55228DBL;
        return this.string;
    }

    public HudElement(String object) {
        long l = longValue ^ 0x7CCFCBAEE62L;
        HudElement hudElement = object2;
        Object object2 = object;
        Object object3 = object = hudElement;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        ((ScaledElementBase)object)();
        ((HudElement)object6).boolValue = 3 & 4;
        ((HudElement)object6).string_1 = "";
        Object object7 = object;
        ((HudElement)object5).list = new ArrayList();
        ((HudElement)object5).snapPoint = null;
        ((HudElement)object5).alignment = HudElement$Alignment.TOP_LEFT;
        ((HudElement)object4).dragging = 5 >> 3;
        ((HudElement)object4).doubleValue_1 = 0.0;
        ((HudElement)object3).doubleValue = 0.0;
        ((HudElement)object3).string = ((HudElement)object3).string_2 = object2;
        Object object8 = object;
        ((HudElement)object).logger = RusherHackAPI.createLogger(((HudElement)object).getName());
        super.setX(0.25);
        super.setY(0.25);
        RusherHackAPI.getBindManager().register((IBindable)object);
    }

    public static HudElement$Alignment calculateAlignment(HudElement hudElement) {
        long l = longValue ^ 0x77C2AF2D2981L;
        int[] nArray = HudElement.getIntArray_7();
        HudElement hudElement2 = hudElement;
        if (nArray == null) {
            if (hudElement2.snapPoint != null) {
                switch (hudElement.snapPoint.ordinal()) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case 0: {
                        return HudElement$Alignment.TOP_LEFT;
                    }
                    case 1: {
                        return HudElement$Alignment.TOP_CENTER;
                    }
                    case 2: {
                        return HudElement$Alignment.TOP_RIGHT;
                    }
                    case 3: {
                        return HudElement$Alignment.BOTTOM_LEFT;
                    }
                    case 4: 
                }
                return HudElement$Alignment.BOTTOM_RIGHT;
            }
            hudElement2 = hudElement;
        }
        double d = hudElement2.getScaledHeight();
        double d2 = Globals.Minecraft.method_22683().method_4502();
        if (nArray == null) {
            if (d > d2) {
                return hudElement.alignment;
            }
            d = hudElement.getX();
            d2 = hudElement.getStartY() + hudElement.getScaledHeight() / 2.0;
        }
        return HudElement.calculateAlignment(d, d2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void setToggled(boolean var1_3) {
        block4: {
            var2_5 = HudElement.longValue ^ 16859504372266L;
            var4_6 = HudElement.getIntArray_7();
            var0_1 = var1_3;
            var1_4 = this;
            v0 = var1_4.boolValue;
            if (var4_6 != null) ** GOTO lbl11
            if (v0 == var0_1) {
                return;
            }
            try {
                v0 = var0_1;
lbl11:
                // 2 sources

                if (!v0) break block4;
                var1_4.onEnable();
                return;
            }
            catch (Throwable var0_2) {
                7187534709039042088L ^ var2_5;
                v1 = new Object[2];
                v1[2 & 5] = var1_4.getName();
                v1[4 ^ 5] = var0_2;
                var1_4.getLogger().error("Error while toggling hud element {0}", v1);
                return;
            }
        }
        var1_4.onDisable();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x689053EC6C93L;
        int[] nArray = HudElement.getIntArray_7();
        boolean bl = n;
        HudElement hudElement = this;
        boolean bl2 = bl;
        if (nArray == null) {
            if (!bl2) {
                HudElement hudElement2 = hudElement;
                HudElement hudElement3 = hudElement;
                hudElement3.doubleValue_1 = d - hudElement.getStartX();
                hudElement3.doubleValue = d2 - hudElement.getStartY();
                hudElement2.dragging = 2 ^ 3;
                hudElement2.snapPoint = null;
                return (2 ^ 3) != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public void onKeybindEvent() {
        long l = longValue ^ 0x7A548717EF3EL;
        this.toggle();
    }

    /*
     * Unable to fully structure code
     */
    public static HudElement$Alignment calculateAlignment(double var0, double var2_1) {
        var4_2 = HudElement.longValue ^ 103822519420122L;
        var7_3 = Globals.Minecraft.method_22683();
        var6_5 = HudElement.getIntArray_7();
        cfr_temp_0 = var0 - (double)((float)var7_3.method_4486() / 2.0f);
        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        if (var6_5 == null) {
            v0 = v0 < 0 ? (double)(3 >> 1) : (double)false;
        }
        var1_6 = v0;
        cfr_temp_1 = var2_1 - (double)((float)var7_3.method_4502() / 2.0f);
        v1 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
        if (var6_5 == null) {
            v1 = v1 <= 0 ? (double)(4 ^ 5) : (double)false;
        }
        var7_4 = v1;
        v2 = var1_6;
        if (var6_5 == null) {
            if (v2 != false) {
                v2 = var7_4;
                if (var6_5 == null) {
                    if (v2 != false) {
                        return HudElement$Alignment.TOP_LEFT;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v2 = var1_6;
            }
        }
        if (var6_5 == null) {
            if (v2 != false) {
                return HudElement$Alignment.BOTTOM_LEFT;
            }
            v2 = var7_4;
        }
        if (v2 != false) {
            return HudElement$Alignment.TOP_RIGHT;
        }
        return HudElement$Alignment.BOTTOM_RIGHT;
    }

    @Override
    public String getReferenceKey() {
        long l = longValue ^ 0x723C5A833937L;
        long cfr_ignored_0 = 0xCB64A2B36129CD3L ^ l;
        return "feature.hud_element." + IHudElement.super.getReferenceKey();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public JsonElement serialize() {
        var1_1 = HudElement.longValue ^ 129512424747675L;
        var4_2 = this;
        this = new JsonObject();
        var3_3 = HudElement.getIntArray_7();
        5507141165625166602L ^ var1_1;
        v0 = this;
        v1 = this;
        3718187579131914387L ^ var1_1;
        3259112328642155993L ^ var1_1;
        this.addProperty("name", var4_2.string);
        v1.addProperty(BlockReference.calcString_20("\u001a8\t0\u00022\n"), var4_2.boolValue);
        v1.addProperty(CommandUtils.calcString_1183("Y"), super.getX());
        v0.addProperty(BlockReference.calcString_20("\u0017"), super.getY());
        v2 = CommandUtils.calcString_1183(">O,Q");
        v3 = var4_2.snapPoint;
        if (var3_3 != null) ** GOTO lbl25
        if (v3 != null) {
            v3 = var4_2.snapPoint;
lbl25:
            // 2 sources

            v4 = v3.name();
        } else {
            8545590625709157179L ^ var1_1;
            v4 = "null";
        }
        v0.addProperty(v2, v4);
        3796458667732775357L ^ var1_1;
        v5 = var4_2.alignment;
        if (var3_3 != null) ** GOTO lbl39
        if (v5 != null) {
            v5 = var4_2.alignment;
lbl39:
            // 2 sources

            v6 = v5.name();
        } else {
            8823905734931451091L ^ var1_1;
            v6 = "null";
        }
        this.addProperty("alignment", v6);
        if (!var4_2.list.isEmpty()) {
            var5_4 = new JsonArray();
            var6_5 = var4_2.list.iterator();
            block0: while (true) {
                v7 = var6_5.hasNext();
                while (v7) {
                    var7_6 = var6_5.next();
                    v7 = var7_6.shouldSerialize((boolean)(3 & 4));
                    if (var3_3 != null) continue;
                    if (!v7) continue block0;
                    var5_4.add(var7_6.serialize());
                    if (var3_3 != null) break block0;
                    continue block0;
                }
                break;
            }
            8731742304477012652L ^ var1_1;
            this.add("settings", (JsonElement)var5_4);
        }
        return this;
    }

    public HudElement$SnapPoint getSnapPoint() {
        long l = longValue ^ 0x1AE2DA08C146L;
        return this.snapPoint;
    }

    public boolean shouldUpdateAlignment() {
        return (3 & 5) != 0;
    }

    @Override
    public boolean isListening() {
        long l = longValue ^ 0x3FE421908E2L;
        return this.boolValue;
    }

    public AbstractCommand createCommand() {
        return new ToggleableFeatureCommand(this);
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0xBA4E367689L;
        this.boolValue = 3 >> 1;
    }

    @Override
    public ILogger getLogger() {
        long l = longValue ^ 0x2CC86D5E7998L;
        return this.logger;
    }

    @Override
    public boolean isDragging() {
        long l = longValue ^ 0x7F120598C148L;
        return this.dragging;
    }

    public HudElement$Alignment getAlignment() {
        long l = longValue ^ 0x62114F4A80A9L;
        return this.alignment;
    }

    @Override
    public void setX(double d) {
        long l = longValue ^ 0x495CC8299C00L;
        HudElement hudElement = hudElement2;
        HudElement hudElement2 = Globals.Minecraft.method_22683();
        super.setX(d /= (double)hudElement2.method_4486());
    }

    @Override
    public boolean isToggled() {
        long l = longValue ^ 0x3527CF049ED8L;
        return this.boolValue;
    }

    @Override
    public String getDescription() {
        long l = longValue ^ 0x222236F763E5L;
        return this.string_1;
    }

    public double getStartY() {
        long l = longValue ^ 0x6688000848BAL;
        HudElement hudElement = this;
        double d = hudElement.getY();
        switch (hudElement.getAlignment().ordinal()) {
            case 0: 
            case 1: 
            case 2: {
                return d += 0.0;
            }
            case 3: 
            case 4: {
                d -= this.getScaledHeight();
            }
        }
        return d;
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x7D7FC1484E9BL;
        return this.string_2;
    }

    public void setSnapPoint(HudElement$SnapPoint object) {
        long l = longValue ^ 0x5F40B4E7BC2CL;
        HudElement hudElement = object2;
        Object object2 = object;
        object = hudElement;
        ((HudElement)object).snapPoint = object2;
    }

    @Override
    public String getBindReference() {
        long l = longValue ^ 0x2D3D40365D5AL;
        long cfr_ignored_0 = 0x1A7F323E4E4E50D6L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[3 >> 2] = this.getName().toLowerCase();
        return String.format("feature_hudelement_toggle_%s", objectArray);
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block30: {
            block31: {
                boolean bl2;
                block25: {
                    Object object2;
                    int[] nArray;
                    long l;
                    block24: {
                        block36: {
                            String string;
                            HudElement hudElement;
                            block35: {
                                block23: {
                                    block34: {
                                        String string2;
                                        HudElement hudElement2;
                                        block33: {
                                            boolean bl3;
                                            block32: {
                                                HudElement hudElement3;
                                                HudElement hudElement4;
                                                block28: {
                                                    block29: {
                                                        boolean bl4;
                                                        block26: {
                                                            block27: {
                                                                l = longValue ^ 0x6A2F8CE6B14FL;
                                                                nArray = HudElement.getIntArray_7();
                                                                HudElement hudElement5 = hudElement4;
                                                                hudElement4 = object;
                                                                object = hudElement5;
                                                                bl4 = hudElement4.isJsonObject();
                                                                if (nArray != null) break block26;
                                                                if (!bl4) break block27;
                                                                hudElement3 = hudElement4;
                                                                if (nArray != null) break block28;
                                                                if (!hudElement3.isJsonNull()) break block29;
                                                            }
                                                            bl4 = false;
                                                        }
                                                        return bl4;
                                                    }
                                                    hudElement3 = hudElement4;
                                                }
                                                hudElement4 = hudElement3.getAsJsonObject();
                                                long cfr_ignored_0 = 0x71ABFAAE20F5E9D7L ^ l;
                                                bl = hudElement4.has("name");
                                                if (nArray != null) break block30;
                                                if (!bl) break block31;
                                                long cfr_ignored_1 = 0x35A2D5FBDCE0A497L ^ l;
                                                bl = hudElement4.get("name").getAsString().equalsIgnoreCase(((HudElement)object).string);
                                                if (nArray != null) break block30;
                                                if (!bl) break block31;
                                                long cfr_ignored_2 = 0x2E58565AFD0F9135L ^ l;
                                                bl3 = hudElement4.has("toggled");
                                                if (nArray == null) {
                                                    if (bl3) {
                                                        long cfr_ignored_3 = 0x49D0E7B43EFE8E2BL ^ l;
                                                        ((HudElement)object).boolValue = hudElement4.get("toggled").getAsBoolean();
                                                    }
                                                    bl3 = hudElement4.has("x");
                                                }
                                                if (nArray == null) {
                                                    if (bl3) {
                                                        super.setX(hudElement4.get("x").getAsDouble());
                                                    }
                                                    bl3 = hudElement4.has("y");
                                                }
                                                if (nArray != null) break block32;
                                                if (bl3) {
                                                    super.setY(hudElement4.get("y").getAsDouble());
                                                }
                                                hudElement2 = hudElement4;
                                                long cfr_ignored_4 = 0x4E8208D91E3A1F44L ^ l;
                                                string2 = "snap";
                                                if (nArray != null) break block33;
                                                bl3 = hudElement2.has(string2);
                                            }
                                            if (!bl3) break block34;
                                            hudElement2 = hudElement4;
                                            long cfr_ignored_5 = 0x4E267304FDCB919FL ^ l;
                                            string2 = "snap";
                                        }
                                        object2 = hudElement2.get(string2).getAsString();
                                        try {
                                            ((HudElement)object).snapPoint = HudElement$SnapPoint.valueOf((String)object2);
                                            hudElement = hudElement4;
                                            break block23;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            ((HudElement)object).snapPoint = null;
                                        }
                                    }
                                    hudElement = hudElement4;
                                }
                                long cfr_ignored_6 = 0x4973CFE419420D9EL ^ l;
                                string = "alignment";
                                if (nArray != null) break block35;
                                if (!hudElement.has(string)) break block36;
                                hudElement = hudElement4;
                                long cfr_ignored_7 = 0x5FADA052A74B16E3L ^ l;
                                string = "alignment";
                            }
                            object2 = hudElement.get(string).getAsString();
                            try {
                                ((HudElement)object).alignment = HudElement$Alignment.valueOf((String)object2);
                                break block24;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                ((HudElement)object).alignment = null;
                                if (nArray == null) break block24;
                            }
                        }
                        ((HudElement)object).alignment = HudElement.calculateAlignment(((HudElement)object).getX(), ((HudElement)object).getY());
                    }
                    long cfr_ignored_8 = 0xC5A5D477BB5E518L ^ l;
                    bl2 = hudElement4.has("settings");
                    if (nArray == null) {
                        if (bl2) {
                            long cfr_ignored_9 = 0x79BA5E3128A05920L ^ l;
                            object2 = hudElement4.get("settings").getAsJsonArray();
                            Iterator iterator = object2.iterator();
                            while (iterator.hasNext()) {
                                JsonElement jsonElement = (JsonElement)iterator.next();
                                if (nArray == null) {
                                    bl2 = jsonElement.isJsonObject();
                                    if (nArray != null) break block25;
                                    if (!bl2) continue;
                                    long cfr_ignored_10 = 0x7C7391D36A3B9470L ^ l;
                                    jsonElement = hudElement4.getAsJsonObject().get("name");
                                }
                                object2 = jsonElement.getAsString();
                                Object object3 = object2 = object.getSetting((String)object2);
                                if (nArray == null) {
                                    if (object3 == null) continue;
                                    object3 = object2;
                                }
                                ((Setting)object3).deserialize((JsonElement)hudElement4);
                                if (nArray == null) continue;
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

    @Override
    public double getX() {
        long l = longValue ^ 0x7C66E1E2B721L;
        HudElement hudElement = this;
        int n = Globals.Minecraft.method_22683().method_4486();
        return super.getX() * (double)n;
    }

    @Override
    public double getY() {
        long l = longValue ^ 0x71C8B6CCDB61L;
        HudElement hudElement = this;
        int n = Globals.Minecraft.method_22683().method_4502();
        return super.getY() * (double)n;
    }

    /*
     * Exception decompiling
     */
    public void correctPosition(HudElement$Alignment var1_2, HudElement$Alignment var2_3) {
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
    public void onDisable() {
        long l = longValue ^ 0x2F16B01573A8L;
        this.boolValue = 3 & 4;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        block2: {
            int n2;
            block1: {
                long l = longValue ^ 0x60EDE96A84E7L;
                int[] nArray = HudElement.getIntArray_7();
                int n3 = n;
                HudElement hudElement = this;
                n2 = hudElement.isDragging();
                if (nArray != null) break block1;
                if (n2 == 0) break block2;
                n2 = n3;
            }
            if (n2 == 0) {
                hudElement.dragging = 3 >> 2;
            }
        }
    }

    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue ^ 0x437805EDEA56L;
        return RusherHackAPI.getThemeManager().getHudHandler().isElementHovered(this, d, d2);
    }

    public void setDisplayName(String object) {
        long l = longValue ^ 0x38296DF9B51BL;
        HudElement hudElement = object2;
        Object object2 = object;
        object = hudElement;
        ((HudElement)object).string_2 = object2;
    }

    @Override
    public void mouseMoved(double d, double d2) {
        block0: {
            long l = longValue ^ 0x1BA60AC9A776L;
            if (!this.isDragging()) break block0;
            HudElement hudElement = this;
            hudElement.setStartX(d - this.doubleValue_1);
            hudElement.setStartY(d2 - this.doubleValue);
        }
    }

    public HudElement(String string, String object) {
        long l = longValue ^ 0x1691E5382967L;
        HudElement hudElement = object2;
        Object object2 = object;
        Object object3 = object = hudElement;
        ((HudElement)object3)(string);
        ((HudElement)object3).setDescription((String)object2);
    }

    @Override
    public void setY(double d) {
        long l = longValue ^ 0x15154BDEF3L;
        HudElement hudElement = hudElement2;
        HudElement hudElement2 = Globals.Minecraft.method_22683();
        super.setY(d /= (double)hudElement2.method_4502());
    }

    @Override
    public double getScale() {
        long l = longValue ^ 0x19B7767577FEL;
        return RusherHackAPI.getHudManager().getScale();
    }

    @Override
    public List<Setting<?>> getSettings() {
        long l = longValue ^ 0x6E2DBAEC9A79L;
        return this.list;
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        HudElement hudElement;
        block4: {
            HudElement hudElement2;
            block5: {
                long l = longValue ^ 0x51F4E57E1CA1L;
                int[] nArray = HudElement.getIntArray_7();
                hudElement = hudElement2 = object;
                if (nArray != null) break block4;
                if (!hudElement.shouldUpdateAlignment()) break block5;
                HudElement hudElement3 = hudElement2;
                hudElement = hudElement3;
                Object object = HudElement.calculateAlignment(hudElement3);
                if (nArray != null) break block4;
                if (!hudElement.alignment.equals(object)) {
                    HudElement hudElement4 = hudElement2;
                    hudElement4.correctPosition(hudElement4.alignment, (HudElement$Alignment)((Object)object));
                    hudElement4.alignment = object;
                }
            }
            hudElement = hudElement2;
        }
        hudElement.renderContent(renderContext, d, d2);
    }

    @Override
    public void toggle() {
        long l = longValue ^ 0x6C2734217F66L;
        int[] nArray = HudElement.getIntArray_7();
        HudElement hudElement = this;
        int n = hudElement.isToggled();
        if (nArray == null) {
            n = n == 0 ? 2 ^ 3 : 0;
        }
        hudElement.setToggled(n != 0);
    }

    public static void setIntArray_7(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_7() {
        return listOfInt;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                HudElement.longValue = VectorUtil.calcUtil3_2(8331818771956683457L, -3257936806025677132L, MethodHandles.lookup().lookupClass()).calcLong_10(10967642791526L);
                var9 = HudElement.longValue ^ 30409987363803L;
                HudElement.listOfObject = new Object[140];
                HudElement.listOfString_2 = new String[140];
                HudElement.doVoid_70();
                HudElement.map = new HashMap<K, V>(13);
                HudElement.setIntArray_7(null);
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
                var7_3 = new String[21];
                var5_4 = 0;
                var4_5 = "\u00d9\u00a64.-H|\u0015\u00d1\f3\u00bc\u00e69|P \u00b4L\u00c1\u00ef\u00b0\u00c2\u001c\b\u00aa\u00ee\u00ca\u00edL\u008e\u00e5;f\u00c4\u00b6(\u00c0P4\u00eb\n\u00cf\u001e\u00d1t\u00ebw\u0006\u0010\u008c\u00c7\u009f\u0094\u00ff'@\u00df.\u00cb\u00ca,\u0015\u00d3\u008c\u00ff\u0018b\u0007\u00cd\u00e9Q\u00a3\u00e4\u0000s\u00f3\u008c\u00f5XR&yQ3\u00be\u000b\u0098UN\u0095(\\0\u00f1E\f\u00ce\u001f)\u008e\u00ebB\u00f8rG,\u00f1\u00c1\u00f7\u00fdZ\u00c1\u0006\nHxv\u00c5\u00c3\u00aa*/`c~{\u00b6\u0000\u00c7\u00dc\u001b }\u00e6\u00a9\u00aa\\\u0087\u00d0Q(\\\u00a6LKh\u0084\u00db\u0013 i^)\u00bd\u0006rx\u00c5,\u00ff\u0003\u00ad\u00c9F b\u0082\u0087\u00d1\u00ee\u00d3{\u0014t\u00e5\"\"\u00e6\u00b7K0\u008a.M2\u00c4\u00c3go\u00bc\u00fd\u00ff\u00c8\u00baVKM\u0010\u00f3\u0098\u00f6\u0015\u0017\u00a4\u00ed\u0001\u0098|R\u00d5\u001aT\u0011-\u0010\u001b\u00ef\u00b0U-\u0098:C\u00893r\u00b76\u0099\u00a3\n0&%\u00a4\u00bc\u0080\u00c6<\u00ebC\u0005F\u00fd\"\u0097\u000f\u00b6nb\u00e69\u000e\u001b!g\u0005\u009e*\u00be\u00daXh3$\u00ed\u00e3\u00e65\u00c4kC\u00cc\u00a0F7!\u0091\u00d6\u001e ?\u00bcA!\u0003x\u009b\u001d9u,\"\u008d\u0000\u009c\u0090\u0080@\u009e\u00834\u00eb\u008e\u00a1%\u00b6\u001c/\u001d\u0087(!\u0010@\u000bz7V?\u00f8\u00f3\u0017\u00c9A\u0017\u00e7?\u00c5\u00cb\u0010\u00d6\u00d6\u00cf\u00cbX\u00879\u009d3\u0084{G\u00f7Mp\u001e@_\u00c8\u0086\u0006\u00acYG\u001aWjB\u00b0\u00edF\u00e3\u001f\u0086\u00c5<\u00eeg\u00a7\u00a36\u00e2g\u0010@m\u00e8Ad\u008e)`\u00aa\u00a4\u00c18\u00ea{\u00a4\u00cc\u00c6E>\u00ef\u00a8E\u0084/_\u00b1\u0015\u00c4o\u007f\u0002'{\u0097\u00dc\u008d\u0004\u0010\u008a\u00a0\u0016\u0084\"|\u00c5\u00b1\u00da\u0088UQ\u00b1v\u00a4\n \u0097\u00e2\u00cd\nU\u00cf\u0097\u00d7\u00e4\u00b8\u008b\u001e\u0090\u00c9\u009dY\u00bb\u009b\u00b5\u000e\u001bez\u00e8\u000f\u00de\u0002#\u00c0\u000b[.\u0010\u008fU\u00df{Sb\u00ab\u00c3V\u00a0\u008f\u001aY3\u0086\u0093\u0010\u00c9Q\u00f5\u009a\u00ac\u009e\u00f7\u00d9\u00e2O\u00b8\u00f4\u00a7\u00f8H\u00a8\u0010H@\u0095\b\u00ec\\\u00b5/\u0000X\u00f8\u00e2-9wF";
                var6_6 = "\u00d9\u00a64.-H|\u0015\u00d1\f3\u00bc\u00e69|P \u00b4L\u00c1\u00ef\u00b0\u00c2\u001c\b\u00aa\u00ee\u00ca\u00edL\u008e\u00e5;f\u00c4\u00b6(\u00c0P4\u00eb\n\u00cf\u001e\u00d1t\u00ebw\u0006\u0010\u008c\u00c7\u009f\u0094\u00ff'@\u00df.\u00cb\u00ca,\u0015\u00d3\u008c\u00ff\u0018b\u0007\u00cd\u00e9Q\u00a3\u00e4\u0000s\u00f3\u008c\u00f5XR&yQ3\u00be\u000b\u0098UN\u0095(\\0\u00f1E\f\u00ce\u001f)\u008e\u00ebB\u00f8rG,\u00f1\u00c1\u00f7\u00fdZ\u00c1\u0006\nHxv\u00c5\u00c3\u00aa*/`c~{\u00b6\u0000\u00c7\u00dc\u001b }\u00e6\u00a9\u00aa\\\u0087\u00d0Q(\\\u00a6LKh\u0084\u00db\u0013 i^)\u00bd\u0006rx\u00c5,\u00ff\u0003\u00ad\u00c9F b\u0082\u0087\u00d1\u00ee\u00d3{\u0014t\u00e5\"\"\u00e6\u00b7K0\u008a.M2\u00c4\u00c3go\u00bc\u00fd\u00ff\u00c8\u00baVKM\u0010\u00f3\u0098\u00f6\u0015\u0017\u00a4\u00ed\u0001\u0098|R\u00d5\u001aT\u0011-\u0010\u001b\u00ef\u00b0U-\u0098:C\u00893r\u00b76\u0099\u00a3\n0&%\u00a4\u00bc\u0080\u00c6<\u00ebC\u0005F\u00fd\"\u0097\u000f\u00b6nb\u00e69\u000e\u001b!g\u0005\u009e*\u00be\u00daXh3$\u00ed\u00e3\u00e65\u00c4kC\u00cc\u00a0F7!\u0091\u00d6\u001e ?\u00bcA!\u0003x\u009b\u001d9u,\"\u008d\u0000\u009c\u0090\u0080@\u009e\u00834\u00eb\u008e\u00a1%\u00b6\u001c/\u001d\u0087(!\u0010@\u000bz7V?\u00f8\u00f3\u0017\u00c9A\u0017\u00e7?\u00c5\u00cb\u0010\u00d6\u00d6\u00cf\u00cbX\u00879\u009d3\u0084{G\u00f7Mp\u001e@_\u00c8\u0086\u0006\u00acYG\u001aWjB\u00b0\u00edF\u00e3\u001f\u0086\u00c5<\u00eeg\u00a7\u00a36\u00e2g\u0010@m\u00e8Ad\u008e)`\u00aa\u00a4\u00c18\u00ea{\u00a4\u00cc\u00c6E>\u00ef\u00a8E\u0084/_\u00b1\u0015\u00c4o\u007f\u0002'{\u0097\u00dc\u008d\u0004\u0010\u008a\u00a0\u0016\u0084\"|\u00c5\u00b1\u00da\u0088UQ\u00b1v\u00a4\n \u0097\u00e2\u00cd\nU\u00cf\u0097\u00d7\u00e4\u00b8\u008b\u001e\u0090\u00c9\u009dY\u00bb\u009b\u00b5\u000e\u001bez\u00e8\u000f\u00de\u0002#\u00c0\u000b[.\u0010\u008fU\u00df{Sb\u00ab\u00c3V\u00a0\u008f\u001aY3\u0086\u0093\u0010\u00c9Q\u00f5\u009a\u00ac\u009e\u00f7\u00d9\u00e2O\u00b8\u00f4\u00a7\u00f8H\u00a8\u0010H@\u0095\b\u00ec\\\u00b5/\u0000X\u00f8\u00e2-9wF".length();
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
                    var7_3[var5_4++] = HudElement.calcString_24(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "Z\u001b\u00d8\u00c7x ++I\u00c4GD\u001c\u0097R\u00d2\u0010\u008cz\u00d9W\u00f9\u00db\u00ef\u00c0\u009ey\u0087\u009c\u0094\u00c8\u00e2\u008c";
                    var6_6 = "Z\u001b\u00d8\u00c7x ++I\u00c4GD\u001c\u0097R\u00d2\u0010\u008cz\u00d9W\u00f9\u00db\u00ef\u00c0\u009ey\u0087\u009c\u0094\u00c8\u00e2\u008c".length();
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
                    var7_3[var5_4++] = HudElement.calcString_24(var8_9).intern();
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
        HudElement.listOfString = var7_3;
        HudElement.listOfString_1 = new String[21];
        HudElement.listOfString[1] = "K\u00c9\u00ab7\u0099+y\u0090\u00f0\u00e4H\u00be\u00ff\u00b5\u00c2%";
        HudElement.listOfString[10] = "\u00f1\u00f5$\u00ddH\u00cc\u0089p2\u00e5u`Sg\u00e7\u00d9";
        HudElement.listOfString[12] = "<)\u0081\u00b3\u00dc%\u0080\u00fb";
        HudElement.listOfString[14] = "I]otC\u00b7\u00c5\u008c";
        HudElement.listOfString[17] = "i\u00f8\u00a7\u00ce\u00b5\u0088u\u00aa";
        HudElement.listOfString[19] = "\u008fH\u00d6\u00a1\u009fr\u00bcK";
        HudElement.listOfString[20] = "\u00e3\u008c\u00a3!\u00cf\u00d3I\u00ab";
        HudElement.listOfString_2[2] = "java/lang/Boolean";
        HudElement.listOfString_2[6] = "java/lang/Double";
        HudElement.listOfString_2[9] = "java/lang/Integer";
        HudElement.listOfString_2[13] = "java/lang/Void";
    }

    private static Throwable calcThrowable_2(Throwable throwable) {
        return throwable;
    }

    private static String calcString_24(byte[] byArray) {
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

    private static String calcString_25(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2685;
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
            HudElement.listOfString_1[n2] = HudElement.calcString_24(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_77(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HudElement.calcString_25(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_77(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_70(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 53;
            case 2 -> 11;
            case 3 -> 54;
            case 4 -> 63;
            case 5 -> 50;
            case 6 -> 4;
            case 7 -> 49;
            case 8 -> 42;
            case 9 -> 22;
            case 10 -> 34;
            case 11 -> 19;
            case 12 -> 41;
            case 13 -> 21;
            case 14 -> 39;
            case 15 -> 60;
            case 16 -> 55;
            case 17 -> 0;
            case 18 -> 35;
            case 19 -> 18;
            case 20 -> 33;
            case 21 -> 40;
            case 22 -> 37;
            case 23 -> 20;
            case 24 -> 38;
            case 25 -> 14;
            case 26 -> 24;
            case 27 -> 2;
            case 28 -> 56;
            case 29 -> 7;
            case 30 -> 25;
            case 31 -> 44;
            case 32 -> 3;
            case 33 -> 15;
            case 34 -> 32;
            case 35 -> 9;
            case 36 -> 30;
            case 37 -> 1;
            case 38 -> 16;
            case 39 -> 46;
            case 40 -> 5;
            case 41 -> 12;
            case 42 -> 13;
            case 43 -> 45;
            case 44 -> 10;
            case 45 -> 52;
            case 46 -> 27;
            case 47 -> 31;
            case 48 -> 8;
            case 49 -> 26;
            case 50 -> 48;
            case 51 -> 58;
            case 52 -> 43;
            case 53 -> 61;
            case 54 -> 59;
            case 55 -> 17;
            case 56 -> 23;
            case 57 -> 62;
            case 58 -> 51;
            case 59 -> 57;
            case 60 -> 47;
            case 61 -> 29;
            case 62 -> 36;
            default -> 28;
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
        HudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_70() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "psf*U2lidvO&|j/gK.zou*F7v/gaF3jsd*O2{/IqC\u0002sdlaI3";
        objectArray[1] = "TU?g\u001a\u001aX]>,S\u0012DU<g7\u0006XT\u0017%\u0018\u0018RT&";
        objectArray[2] = Boolean.TYPE;
        HudElement.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "\u0002$K\f#\u0001\u001e>IP9\u0015\u000e=\u0002A=\u001d\b8X\f0\u0004\u0004x~W\"\u001c\b$dC2\u001f,\u0006e";
        objectArray[4] = "\u0019c\u0003B6\u0007\u0005y\u0001\u001e,\u0013\u0015zJ\u000f(\u001b\u0013\u007f\u0010B%\u0002\u001f?\u0011\u0005j\u0006\u001et\t\tj;\"y\u0001\u0001!?\u0017\u007f\u0005\u000b!\u0000";
        objectArray[5] = "6\"4r.<*86.4(:;}?0 <>'r=90~&5r!,4}\u0014)-\u00111=80,+\u00122/9";
        objectArray[6] = Double.TYPE;
        HudElement.listOfString_2[6] = "java/lang/Double";
        objectArray[7] = "\n\"Sp^f\u0001-B?#~\u0012*Kv";
        objectArray[8] = "\r\u000fc\u0012\u001f|\r\u000ftN\u0013s\u0017DtP\u0013f\u00105&\fF$";
        objectArray[9] = Integer.TYPE;
        HudElement.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "^Z1(\u0019?^Z&t\u00150D\u0011&j\u0015%C`v7D";
        objectArray[11] = "HV\u0013V\u0015PTL\u0011\n\u000fDDOZ\u001b\u000bLBJ\u0000V\u0006UN\n3\u0014\bGFH\u0007";
        objectArray[12] = "\u000e\u000eqFcN\u0012\u0014s\u001ayZ\u0002\u00178\u000b}R\u0004\u0012bFpK\bRc\u0001?h\u0002\u001dz\ru~\r\u0019{\r\u007fO#\u001de\r";
        objectArray[13] = Void.TYPE;
        HudElement.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "k%K\u0015\u007f\bw?IIe\u001cg<\u0002Xa\u0014a9X\u0015l\rmyJ^l\tq%I\u0015e\b`ydNi8h2A^c\t \u0016@Rj\u0013i2BO";
        objectArray[15] = "]V(?\u000bpVY9pqtEX)?GpR";
        objectArray[16] = "uP\n\u0007g<iJ\b[}(yICJy \u007fL\u0019\u0007t9s\f\u000bLt=oP\b\u0007}<~\f%\\q\fvG\u0000L{=>q\u0003He\u0019uK\u0003]";
        objectArray[17] = ";\u0019*\u001cO\u0005'\u0003(@U\u00117\u0000cQR\u00021E+W\\\u0004!\u0019(\u001ct61\n9GO\u0015\u0017\u0004#TT\u0017!\u0019,PQ\u0015";
        objectArray[18] = "+s_\u001c\u0016@7i]@\fT'j\u0016Q\u000bG!/KW\u0010A-o_\u001c7P0uQ\\\u0003";
        objectArray[19] = "Y}\r2s\u001eEg\u000fni\nUdD\u007fm\u0002Sa\u001e2`\u001b_!\fy`\u001fC}\u000f2b\u0004[b\u000breEW}\r2C\u0007Yl\u0001Nd\rS}\u000frb\u000e";
        objectArray[20] = "\n\u0011";
        objectArray[21] = "MQy,}\u000fSYcc\u001a\u000eBBn9<\b";
        objectArray[22] = "O\u0018\u001fC\u00173D\u0017\u000e\fv=O\u001c\nV";
        objectArray[23] = ")^<+p)%V=`9!9^?+]5%_\u0010we'3";
        objectArray[24] = "R?q\u0016AW^7p]\b_B?r\u0016lK^>SZL]R$";
        objectArray[25] = "\u001dL-{mt\u0001V/'w`\u0011Ud6ps\u0017\u0010):rl\u0013P.{\\n\u001fS+;{T\u0006W&&";
        objectArray[26] = "Z?";
        objectArray[27] = "VlDA\u007f\u001cJvF\u001de\bZu\r\fa\u0000\\pWAl\u0019P0P\u0016~\u001d\\s\r&E\u001c]SB\u0001l\u000e\\l";
        objectArray[28] = "\u001a8S,\u001e4\u0006\"Qp\u0004 \u0016!\u001aa\u0000(\u0010$@,\r1\u001cdRg\r5\u00008Q,\u00044\u0011d}J\u0019%0&Qo\t/\u0001";
        objectArray[29] = "e\fV?3Ny\u0016Tc)Zi\u0015\u001fr-Ro\u0010E? KcPCt/_o\f\u001fC$Un\u001bCR.U~\u001bIe";
        objectArray[30] = "ym/\u0016\nOge5YhS`x";
        objectArray[31] = "h]$t`,cR5;\u00005o^7g";
        objectArray[32] = "e\fFU@\u0005n\u0003W\u001a*\u0006z\u000f\\Q";
        objectArray[33] = "Y\u000b%4#4R\u00044{O7\\\u000664c";
        objectArray[34] = "\u0005\u0006:)m>\u0019\u001c8uw*\t\u001fsdp9\u000fZ1hx,\u0003\u001a:)V\u0007\u0005\u0013";
        objectArray[35] = "?\n\u0017xJfJ*\u001cw[)+$\u0017|_s_";
        objectArray[36] = "f/Z\u000b~Uz5XWdAj6\u0013FcRlsQJkG`3Z\u000bElf:Z@~";
        objectArray[37] = "CT\u001cbQ\"_N\u001e>K6OMU/O>IH\u000fbB'E\b\u0019%M3\u0002o9%M3aG\u0015-D2^";
        objectArray[38] = "|\"3Y%s`81\u0005?gp;z\u00148tv~6\u001e9b=\u0019\u0016\u001e9br28\u0012";
        objectArray[39] = "@W\u0014z1t5w\u001fu ;Ty\u0014~$a ";
        objectArray[40] = ":PKhbp&JI4xd6I\u0002%|l0LXhqu<\f_?cq0O\u0002\u0000\u007fk!Q";
        objectArray[41] = "\u001cF\t|\u0014@\u0000\\\u000b \u000eT\u0010_@1\n\\\u0016Z\u001a|\u0007E\u001a\u001a\u001c7\bQ\u0016F@4\t[\u0007\u001a'\u0014\t[\u0007f\u000b<\u0002P\u0001Q\u001c";
        objectArray[42] = "\u0013'\u000f\u0000\u001cp\u0001#\u0001\u0007#7\u00063\u0005\u001c_ \u0011\\\u001d\u001aS \u0005,Y\u0005_&km\u0007VI=\fl\r\u0016\u0013M";
        objectArray[43] = "\u0015\f\u0000S\r;\u0014Z\u0000U`;\u0019\u0002\u0005B'+pZ\u001e\u0012\\}I\u0005\u0007\u0010[E\u0015\f\u0000S\r;\u0014Z\u0000U`";
        objectArray[44] = "o\u001b\u000fH*&2J\u0016\u0016Mt8[/U!^<A\u0006G aUEVA*b>^\u000fK4\u001b";
        objectArray[45] = "\u00145Q_\t2\b6\u0010/\u022f\u0002\u0017l\u0004A\u0010o\f.^Oh3\u0015`\u0005_\u000f2\u001f _/";
        objectArray[46] = "*)ph\u00150k`/u~\u001c\\\u0001\u001dT3\u000eGY{`D8p):)\u001b%";
        objectArray[47] = "O+6\u0000{}K/1?v|J\u000b)}bvP\u00058]tzJB2\u0007)uI:k\\ct6";
        objectArray[48] = "\u0016];;l(\n^zKau\u000fT\u007f*d|\u0015KhKtq\u0010\u0006g'pu\u00179<.2&\u0012G|(4tt";
        objectArray[49] = "\u0011{[8\u000eYL*Bfi\u000bF;g8\u0004\u0001F\u0002R>\u0000\u000bF=;cQ^\u001a!Fb\u0016\u0005PG";
        objectArray[50] = "\u0005\u0017,\u0011\u0016\b\u0019\u0014ma\u029c8Z\u0011s\n\u001e\u0000Y\u0013s\f";
        objectArray[51] = "6\u0015Y\u000f.v*\u0016\u0018\u007f.=\b\u0016\b\u0010++8q^\u001apx2\u000f\u001e\u001cv*T";
        objectArray[52] = "\u001a\f1B\u000e\u0014A\u0016qBnR\u0019\u00020U)Bp[/Y\u0005EHX-Y\u0003,\u001a\f1B\u000e\u0014A\u0016qBn";
        objectArray[53] = "\bT\u000fP\u0019aQ\u000fEQfp\u0004\u0000gN\u0001a\u0005\u0016CEf$\n\rT]^'\b\rR4\u0003!\u000b\u0002PU\u001fs\n\u000e?\u0005\u0005(\u0002\u001cX\u0004\u000fhXl";
        objectArray[54] = "\u001c+a~Y|\u0001z1.<`\u0013uq~{pz(i,\u0002x\u0004ho*P\u001e\u001c+a~Y|\u0001z1.<";
        objectArray[55] = "8\u0007)lJq$\u0004h\u001c@(>\bjxB=7*s}D'?\u000eq`+#>]g}\u001b?=\u001c\u0017-[{\"\bgl\u0012$?c";
        objectArray[56] = "9BsqwR%A2\u0001\u03aabfD,j\u007fZeF,l";
        objectArray[57] = "\bj'\f\fD\u00133-\u0012u@\u0007/\u0015\u0000\u001cK\u0007Sr\rH\u0013Rj-\u0014J\u0014j";
        objectArray[58] = "M\u000b}-EbLVx9*<-[}(Ay\u0015X\u007f(G\u0010\u0010\u0004~\"C(\u0013\u0006~$*";
        objectArray[59] = "@K#h_\"DO$W\\5{Y 1z$[O,+=w\\\u001dy1C7Z\u001b+W";
        objectArray[60] = "6\u000b/5m&oPe4\u00127:_G+u&;Ic \u0012c4Rt8*`6RrQ/<7Xvi,>7^\u001f`qo<Cxa{/f3";
        objectArray[61] = "4\r&lB.7\u000f&j+jn+ xFlB\u0006<j++k\u000e,n\u0013(i\u000e*\u0007";
        objectArray[62] = "AA\"\r\u0007}]Bc}\u0103M\u001fC!A^t@Z#F";
        objectArray[63] = "x\u0007\u0006{<\by@]1Z\u001a.C|765*YP.7\u000fC\u0003\u0006w'\u0016.ZF 9u";
        objectArray[64] = "POqM\u0013nSMqKz8\nWuO\u0006VPOqM\u0013nSMqKz,\tW/\\\u0016gSLy&G4\fFy\u001eD6\f@\u0010";
        objectArray[65] = "u.?Egtq*8zdcN<<\u001cCeh#[C`'2!%\u0003f!`G";
        objectArray[66] = "T^\t\u001ek(H]Hn\u01f7\u0018UE\u000e\u00110}VYF\u000f";
        objectArray[67] = "\u001d\u0017|q24\u0001\u0014=\u0001<i\u0003(>h)x.s~gn8GJ!~l?\u007f";
        objectArray[68] = "C`.\\[/\u0002)qA0\u00035HCo}\u0019.]N$\u0001/Hh\u007fT@f\u0017u";
        objectArray[69] = "\u0003,ukPXNn#t(K^\"\u0014mA@^2\u000fkIKS\"O:N\u0019\u000ffveW\u001b\b^";
        objectArray[70] = "6\u0001x_)qdPcMBj7@hG&p(W\tW+ueXeS/rZ";
        objectArray[71] = ";_~d\u007fnz\u0016!y\u0014ssR-xo\u001edT}swn3R&`\u0014'o\u0010zzjgi\u0016(\u001c";
        objectArray[72] = "\u0001zwX*\u0010\u0004|n\u0018RG\u00021l&<ZV.sVk\\\r=\u0010";
        objectArray[73] = "6;\u0002;d\u0003`z\u0001%\u0015\u001f%k\u0014<i\u0019#\u0006\u0000nr\u0000!7\u0005hk@Y";
        objectArray[74] = "?A!l1\u001e#B`\u001c?C!t\u001f 6\u0013a\u001d&\u007f/\u0011f%";
        objectArray[75] = "h7#$\u001a\u0017t4bT\u001cAG5t>\u001fJ\nb~e\u0011Wmct%K'";
        objectArray[76] = "\u00121[\u0007W*\u000e2\u001awYw\f\u001c\u0001\u0016Y|\u00158\u0003\u000b6+\u0000o\u001d\u001cFjI0\u0000w";
        objectArray[77] = "E}Zn<e@{C.D4B={}4(+\u007fX/z2U?^)(T";
        objectArray[78] = "'A~\u00107\u001cj\u0003(\u000fO\u000fzO\u001f\u0016&\u0004z_\u001b\u001c#\u001cw3x\u001br\\/\n'\u0002p[\u0017";
        objectArray[79] = "\u0004-m=gC\u0018.,Mi\u001e\u001a\r4\"i\u001e\u001cI+,cH\u001ev(4b\u0003f";
        objectArray[80] = "H\u0013[@{F\tZ\u0004]\u0010|>?=\u007fUa=./d\u0010\u0007\tY\u0019S`F@\u0006\u0004";
        objectArray[81] = "\tW>b\u00074\u0017W,=jh\u0015P))j8\rK%:R;\u000fK#S\u0010a\u0015\u00154?[;\u000eCNb\t4\u0005Z)c\u0003t_*";
        objectArray[82] = "ss%Oy\u001b(ieO\u0019Dcu8SpG\u0019'!\tsGb`\"M{#";
        objectArray[83] = "es\u000bt\u0014SypJ\u0004\u000e\u000e}v\\`\u0014\u0011j\u0017Lm\u0011\\e{Hi\u0016c";
        objectArray[84] = "(I|W\u0013+4J='\tv6q%H\u001d\u007f'AB\u001e\u0017$tK<^\u0011\"&-sDCq:JrN\u0003+J";
        objectArray[85] = "%RV*\u0007@9Q\u0017Z\u001d\u001d;ghf\u0000M{\u000eQ9\u0019O|6Y9W\u001a7QX3\u0017@G";
        objectArray[86] = ":*xnJ\u001f&)9\u001ePB$\u0002+e@U96:\u007fLIXs$\u007f@F`p&\u007fF/i-wt[Hh'7.+";
        objectArray[87] = "^b\u0013e\u001e\u0018\u00079Yda\u000fS&#<\u0003\u0001U3\u001b?\u0001\u0001SZZh\u0005_\\6^l\u0002`";
        objectArray[88] = "#O\u0005v\u0016\tb\u0006Zk}%UghT<6Rc??\rCjTO~D\u001cw";
        objectArray[89] = ".k\u0014C0Cxv\u001c\u0012SX~p\u0016\u001b?j/1NFS\u0003k0\u001c\u0018(Dht\u0014|";
        objectArray[90] = "s\bFu\u0019Io\u000b\u0007\u0005\u0003\u0019v\u0011\u001ci%\u0001}\u0005\u0004h1\u001dp\u0003\u001e`\u0015\u001fmlA`GGw\u0012\u0001fA\u0015\u0011";
        objectArray[91] = "\u0004\u001bPY-\u0001ER\u000fDF\u0017\\\u000e\u0007!{\u0013T\u0000\u0003\u0019x\u0011T\u0006j";
        objectArray[92] = "\u00048@\f&rYiYRA!Yb\\\u0017A5DjF\u0005'*\u000eoIl";
        objectArray[93] = "Y\u0013J\btnE\u0010\u000bx|:Z\u0018\u0012\u001dx8GwE\b/&P\u0007\u0004Ap;";
        objectArray[94] = "|ITK4\u0018`J\u0015;.Eb}j\u00073\u0015\"\u0015SX*\u0017%-[XdBnJZR$\u0018\u001e";
        objectArray[95] = "BG\u0013\u001e m\u0010@G\u001a\\&L\u0019\u001b\u0010&\u0017F\u0019\u000b\u0010: !\u001c\u001a\u001bl?\u001b\u0006\u000b\u001a\"\\\u001d\u0019JAdeB\u0000HF\\`GBKEe?^@L}m?\u0010\u0015\u0007\u001al5POw";
        objectArray[96] = "@{RT-\f\u001d*K\nJ^\u0017;xU,]?.T]%\\\u0000GJO!VEzXK/Qz";
        objectArray[97] = "\u000bi:(l5](96\u001d!\b8V?t,[6:;p+de5ww8\u0003d?7-H";
        objectArray[98] = "ZC\u0015~7UE\t\u0010q^\\ME;e2}G_\u0007B3ULT\u0001u$3[IJ~>A\u001d\u0003\u0001r^";
        objectArray[99] = "\u0017\u0002\u00045x\u000fA\u001f\fd\u001b\u0014G\u0019\u0006mw&\u0016YV4\u001bORY\fn`\bQ\u001d\u0004\n";
        objectArray[100] = "\u000b\u0017\u007f]]m\u0017\u0014>-G;\u0000\u000b\u0019J];\u0015s+G@'\tKp]\u0000'";
        objectArray[101] = "\u001f\"y`m6Bs`>\n`_sp|gOBqvmp\u000b\u0018|xkc3\u001b~xm\nsD{\"x5p\\zi\u0000";
        objectArray[102] = "\u001e\u0019ff)n\u0002\u001a'\u0016)%0\u00071y'?\u001a\u0012X/-aB\u001b&o+g\u0010}";
        objectArray[103] = "E\u000f\u0012w'\u0002Y\fS\u0007\u01192FVGi>_]\u0014\u001dgF";
        objectArray[104] = "H]>~k-T^\u007f\u000eepV\u007fikg\u001d\u0017[aec%\u0014Yac\n";
        objectArray[105] = "&@?1`Pg\t`,\u000b^~Tx$LN\u0017\rg(`I/\u000ee(f &@?1`Pg\t`,\u000b";
        objectArray[106] = "v\u0017g|$I/L-}[XzCW%9P}Fo&;P{/.q?\u000etC*u81'Lfr+V&F&([";
        objectArray[107] = "$$ol\u0014\u0012'8'r.\u0016;6,zR\u0010=[8(I\t?j=.PIG";
        objectArray[108] = "h,N\u000b\u001a\u00021l\u0019\u0015y\u000e/[\u0017\u001b\u001c\u00022j3\u0011\u0007\u0002.{\u001fv\u001b\u000bjf\u0012F\u0007\b+\u0016O\u0010DSl/\u0010\tFTT*\u0015KEWmu\fIBomsLH\u001f\u0011-uJ\u001ay";
        objectArray[109] = "Ur=h\u001d\u0005Iq|\u0018\u0017RMlns\u0000mPmbd\u001dRQ\u00162hFM\\fs!\u0019P7's\"\u0004^Gf:}\u00195\u0006u2r\fR\u0007\u007fr(|";
        objectArray[110] = "<^;\rD\u0003 ]z}^^\"ay\u0014_O\u000f:9\u001b\u0018\u000ff\u0003f\u0002\u001a\b^\u000bfLOC9\nl\f\u00153";
        objectArray[111] = "|QR:(\u007f`R\u0013J-(qZ\u00010I7\u007fPW2v4gQ\u001c";
        objectArray[112] = "\nH$n*@\u000eL#Q'A\u000fh;\u00133K\u0015h:+!]sN}=&]\u000e\u0018<>8,";
        objectArray[113] = "\u001a5~*\u0000YM}y?<\u0001I;d4P3\u001e}:c\u0007d\u0019 fl_\u001aO=n=<";
        objectArray[114] = "A]\u0019\u0005mD\u0013\f\u0002\u0017\u0006H@\u001d\u0005\u000egMI\u0007\u001a\u0019\u0006]D\u0002W\u0016jY@\u0005hMc\u001b\u0013\u0000\u0016\re\u001dAf";
        objectArray[115] = "|B\u000fG ,`AN7\u0489\u001c'C\u000e\t'bgE\b[";
        objectArray[116] = "(\u0011#SBiiX|N)S^=EllNC Vku\u0019(\u0011#SBiiX|N";
        objectArray[117] = "E;^d?lY8\u001f\u0014\u03cd\\\u001b9](feD _/";
        objectArray[118] = "\u007f#SUvL$9\u0013U\u0016\u0012|,B/+\u0016t\"F\u0017(\u0014t$/";
        objectArray[119] = "\u000f\u0003g\u0007\u0006\u001a\u000b\u0007`8\u000b\u001b\n#xt\u0003\u000b\u001c\u000en8X\u0010KV;\u0001\u0007\tIQ\u0003";
        objectArray[120] = "gG;}V\u0005cC<B[\u0004bg$\u0019H\u0013\u007fH0B\t\u000b\u007fE6z\n\t\u007fC_";
        objectArray[121] = "1'\u0004{Y\u000e2%\u0004}0[u8\ftKwc#\u0002j]}e>\b\u0010\rTm.\f(\u000eVm(e)U\t2#\u001biS\u000f`E";
        objectArray[122] = "1=|J\u007f\b'l.\u0003F\u001e7~N\u001f:\r;dzr{\u0013;i|Jx\u0011;o\u0015\u001e}\u0000+iuL,\u001b9\u0002";
        objectArray[123] = "H\u001e\u0000^\u00078OM\u0017Ez+$J\u000bZ\u0011n\u001cI\tZ\u0017\u0007\u0019\u0015\bP\u0013?\u001a\u0017\bVz";
        objectArray[124] = "Yl\u0000-\u0001*\u000b=\u001b?j1U0\f8\u0006\u0011X-\u00105\u000e+G:qe\u000fu\u000b1\u000f%\tsYWH9UtS)\b?S&5";
        objectArray[125] = "*GWMb3)[\u001fSX72u\u000bJ$'I\u0001\u000b\rf07A\r\u000b4V";
        objectArray[126] = ">G\u0019([5\"DXXUh x[1@y\f#\u001b>\u00079d\u001aD'\u0005>\\";
        objectArray[127] = "!\u001d>16^=\u001e\u007fA0\b\u000f\u0018{(=\n.y1\"f\u00043\u001e0(&^C";
        objectArray[128] = "\u0006\u0012oC~`G[0^\u0015wM\u000e4]|t7\\-\u0007\u007ftL\u001b.Cw\u0010";
        objectArray[129] = "~!#\u001d\u0005Ib\"bm\u0018\u001es*y\u0000dH\u007ftw\u001d\u0003Iu4-m";
        objectArray[130] = "&u\u0000)\u0012?:vAY\u001a\u000f-m[5\u0013v9|W8sf8tR9\nr)x_Y";
        objectArray[131] = "h\u0010wC.9t\u001363\u0122\t7\u0016(X&14\u0014(^";
        objectArray[132] = "NM<-{@RN}]q\u0019HB\u007f9s\fA`f<u\u0016IDd!\u001aLJ\u0014>e#\u0013S\u00169]&\u0016\u0011\u0015:dy\u000f\u0013\u0012\u0002ljJTBr-#\u0015I)";
        objectArray[133] = "\u001d\u0018#fC~\u0001\u001bb\u0016M#\u0003,\u001d*DsCD$u]qD|";
        objectArray[134] = "amu\u0004/N86?\u0005PVh.E]2Wj<}^0WlU|\u0005o\bg+<\u0003iZ\u0001";
        objectArray[135] = "\u0018\u0019)\u007f\u0002,\u0004\u001ah\u000f\u0018q\u0006&kf\u0019`*}+i^ BDtp\\'zLt>\tl\u001dM~~S\u001c";
        objectArray[136] = "\rMP#\u001cs\tIW\u001c\u0011r\bmOV\u0019x\u0010I]z~&\u0011\u001b\nz\u0000f\u0017\u001dX\u001c";
        objectArray[137] = "\u0012\u000e\u001cS@DD\u0007\u0014\u0013!\u001bIgF\u001d[\u0007\u001eZ\u0011U\\\u0012";
        objectArray[138] = "!P06s\u0010=SqF~Z*[a'tOC\rky,F=Mm\u007f~";
        Object[] objectArray2 = objectArray;
        objectArray[139] = "]D\u00117[I\u0004\u001f[6$XQ\u0010y)CIP\u0006]\"$\f_\u001dJ:\u001c\u000f]\u001dLSB\u000bP\u0011D1_Z\u0000A!bG\u0000W\fFcM@\r|";
    }

    private static Class calcClass_70(long l, long l2) {
        Class<?> clazz = null;
        int n = HudElement.calcInt_70(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_210(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_211(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_212(long l, long l2) {
        int n = HudElement.calcInt_70(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = HudElement.calcClass_70(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HudElement.calcClass_70(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HudElement.calcField_210(clazz3, string2, clazz2)) != null) {
                    HudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HudElement.calcField_211(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HudElement.calcClass_70(1602504884953577L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_210(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_211(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_212(long l, long l2) {
        int n = HudElement.calcInt_70(l, l2);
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
                clazz3 = HudElement.calcClass_70(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HudElement.calcClass_70(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HudElement.calcMethod_210(clazz, string, clazz2, n2, classArray2)) != null) {
                        HudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HudElement.calcClass_70(1602504884953577L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HudElement.calcMethod_211(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HudElement.calcClass_70(1602504884953577L, 0L);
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

    private static MethodHandle calcMethodHandle_70(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == '\u00e8' || c == 'm' || c == '\u00e1') {
                field = HudElement.calcField_212(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HudElement.calcMethod_212(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_78(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HudElement.calcMethodHandle_70(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_78(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HudElement.class, "calcObject_77", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HudElement.class, "calcObject_78", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

