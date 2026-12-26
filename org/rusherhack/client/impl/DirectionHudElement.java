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
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.ColorSetting3;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class DirectionHudElement
extends ShortListHudElement {
    private final BooleanSetting booleanSetting;
    private final DecimalFormat decimalFormat;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_4;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public DirectionHudElement() {
        long l = longValue ^ 0x183AE4843FCEL;
        long cfr_ignored_0 = 0x30807B799227A66EL ^ l;
        super("Direction");
        DirectionHudElement directionHudElement = this;
        long cfr_ignored_1 = 0x42D07A6636EA63F2L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Label", (4 ^ 5) != 0);
        DirectionHudElement directionHudElement2 = this;
        long cfr_ignored_2 = 0x5C93027278B11D66L ^ l;
        long cfr_ignored_3 = 0x8615BBA9B8CFA0FL ^ l;
        long cfr_ignored_4 = 0x537F519745856E2AL ^ l;
        directionHudElement.colorSetting = ((ColorSetting)new ColorSetting3(this, "Color", new Color(5 >> 3, 100, 255)).setVisibility(() -> {
            long l = longValue ^ 0x2C5ED84BD30CL;
            Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
            boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
            if (settingArray == null) {
                if (!bl) {
                    return 5 >> 2;
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((2 & 5) != 0);
        long cfr_ignored_5 = 0x3A4853E1FDE8FBCAL ^ l;
        DirectionHudElement directionHudElement3 = this;
        DirectionHudElement directionHudElement4 = this;
        DirectionHudElement directionHudElement5 = this;
        long cfr_ignored_6 = 0xF504A3753ABC6FBL ^ l;
        directionHudElement5.booleanSetting_4 = new BooleanSetting("Colon", (2 ^ 3) != 0);
        DirectionHudElement directionHudElement6 = this;
        long cfr_ignored_7 = 0x50D0E757019D911CL ^ l;
        directionHudElement4.booleanSetting_3 = new BooleanSetting("Yaw", (2 ^ 3) != 0);
        DirectionHudElement directionHudElement7 = this;
        long cfr_ignored_8 = 0x1FEE662DDC6E3906L ^ l;
        directionHudElement6.booleanSetting = new BooleanSetting("Pitch", (3 & 5) != 0);
        DirectionHudElement directionHudElement8 = this;
        long cfr_ignored_9 = 0x66CB04D36B2D69BL ^ l;
        directionHudElement4.booleanSetting_2 = new BooleanSetting("Facing", (4 ^ 5) != 0);
        DirectionHudElement directionHudElement9 = this;
        long cfr_ignored_10 = 0x7E1CB7977DA49DFL ^ l;
        directionHudElement3.decimalFormat = new DecimalFormat("0.0");
        directionHudElement3.setDescription(WindowViewHandlerBase.calcString_92("=q\f9\rp\u001b|\nm\u0000v\u00079\u001dq\f9\u0019u\b`\fkIp\u001a9\u0005v\u0006r\u0000w\u000e"));
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.colorSetting;
        settingArray[4 ^ 5] = this.booleanSetting_4;
        directionHudElement3.booleanSetting_1.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[3 ^ 3] = this.booleanSetting_1;
        settingArray2[4 ^ 5] = this.booleanSetting_3;
        settingArray2[2] = this.booleanSetting;
        settingArray2[3] = this.booleanSetting_2;
        this.registerSettings(settingArray2);
    }

    @Override
    private String getString() {
        long l = longValue ^ 0xD0461273967L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        long cfr_ignored_0 = 0x5DE049EBEDAC267DL ^ l;
        switch (Mth.method_15357((double)((double)(((Entity)class_7462).method_36454() * 8.0f / 360.0f) + 0.5)) & 7) {
            case 0: {
                long cfr_ignored_1 = 0x3542451B9CE431E9L ^ l;
                return WindowViewHandlerBase.calcString_92("23");
            }
            case 1: {
                long cfr_ignored_2 = 0x410FA17253FCFD7FL ^ l;
                return "-X +Z";
            }
            case 2: {
                long cfr_ignored_3 = 0x41B18AB64D868F8CL ^ l;
                return "-X";
            }
            case 3: {
                long cfr_ignored_4 = 0x581A1AC1E3512864L ^ l;
                return "-X -Z";
            }
            case 4: {
                long cfr_ignored_5 = 0x47DCA2E1AFB4604FL ^ l;
                return "-Z";
            }
            case 5: {
                long cfr_ignored_6 = 0x2BB895E3A3409B5L ^ l;
                return "+X -Z";
            }
            case 6: {
                long cfr_ignored_7 = 0x16D41C5BE48BE694L ^ l;
                return "+X";
            }
            case 7: {
                long cfr_ignored_8 = 0x46884285E2C7498CL ^ l;
                return "+X +Z";
            }
        }
        long cfr_ignored_9 = 0x10328C04F163F907L ^ l;
        return "Invalid";
    }

    private String getString_2() {
        long l = longValue ^ 0x69879A6E71C9L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        long cfr_ignored_0 = 0x710B44C9398A7E6AL ^ l;
        switch (Mth.method_15357((double)((double)(((Entity)class_7462).method_36454() * 8.0f / 360.0f) + 0.5)) & 7) {
            case 0: {
                return BlockReference.calcString_20("=");
            }
            case 1: {
                long cfr_ignored_1 = 0xA144D4C057751B4L ^ l;
                return "SW";
            }
            case 2: {
                return "W";
            }
            case 3: {
                long cfr_ignored_2 = 0x68A19EBFE4656D13L ^ l;
                return "NW";
            }
            case 4: {
                return "N";
            }
            case 5: {
                long cfr_ignored_3 = 0x127682773D8B5B7AL ^ l;
                return "NE";
            }
            case 6: {
                return "E";
            }
            case 7: {
                long cfr_ignored_4 = 0x69E67B5100174D9AL ^ l;
                return "SE";
            }
        }
        long cfr_ignored_5 = 0x604819536AF35672L ^ l;
        return "Invalid";
    }

    @Override
    public Component[] getComponents() {
        ArrayList arrayList;
        block16: {
            boolean bl;
            long l;
            block15: {
                MutableComponent class_52502;
                String string;
                l = longValue ^ 0x39ADCF0F8F06L;
                DirectionHudElement directionHudElement = arrayList2;
                ArrayList arrayList2 = new ArrayList();
                Style class_25832 = Style.EMPTY.method_36139(directionHudElement.colorSetting.getValueRGB());
                Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
                if (((Boolean)directionHudElement.booleanSetting_4.getValue()).booleanValue()) {
                    long cfr_ignored_0 = 0x32801389A5BAAC90L ^ l;
                    string = ": ";
                } else {
                    string = " ";
                }
                String string2 = string;
                bl = (Boolean)directionHudElement.booleanSetting_3.getValue();
                if (settingArray == null) {
                    if (bl) {
                        class_52502 = Component.method_43473();
                        boolean bl2 = (Boolean)directionHudElement.booleanSetting_1.getValue();
                        if (settingArray == null) {
                            if (bl2) {
                                long cfr_ignored_1 = 0x3E59481B2A9897A0L ^ l;
                                class_52502.method_10852((Component)Component.method_43470((String)("Yaw" + string2)).method_27696(class_25832));
                            }
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            bl2 = arrayList2.add(class_52502.method_27693(directionHudElement.decimalFormat.format(Mth.method_15393((float)((Entity)class_7462).method_36454()))));
                        }
                    }
                    bl = (Boolean)directionHudElement.booleanSetting.getValue();
                }
                if (settingArray == null) {
                    if (bl) {
                        class_52502 = Component.method_43473();
                        boolean bl3 = (Boolean)directionHudElement.booleanSetting_1.getValue();
                        if (settingArray == null) {
                            if (bl3) {
                                long cfr_ignored_2 = 0x7E0C2F2FC9F6153EL ^ l;
                                class_52502.method_10852((Component)Component.method_43470((String)("Pitch" + string2)).method_27696(class_25832));
                            }
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            bl3 = arrayList2.add(class_52502.method_27693(directionHudElement.decimalFormat.format(((Entity)ChatTypeDecoration).method_36455())));
                        }
                    }
                    bl = (Boolean)directionHudElement.booleanSetting_2.getValue();
                }
                if (settingArray != null) break block15;
                if (bl) {
                    long cfr_ignored_3 = 0x46619D171EE4E933L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 >> 2] = directionHudElement.getString_2();
                    objectArray[3 >> 1] = directionHudElement.getString();
                    arrayList2.add(Component.method_43470((String)String.format("%s [%s]", objectArray)));
                }
                arrayList = arrayList2;
                if (settingArray != null) break block16;
                bl = arrayList.isEmpty();
            }
            if (bl) {
                long cfr_ignored_4 = 0x65E992FB27CFD04AL ^ l;
                arrayList2.add(Component.method_43470((String)"No Direction settings enabled"));
            }
            arrayList = arrayList2;
        }
        return arrayList.toArray(new Component[2 & 5]);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        DirectionHudElement.longValue = VectorUtil.calcUtil3_2(-4907931801447049547L, -3337773678764721422L, MethodHandles.lookup().lookupClass()).calcLong_10(47891721646208L);
                        DirectionHudElement.listOfObject = new Object[78];
                        DirectionHudElement.listOfString_2 = new String[78];
                        DirectionHudElement.doVoid_446();
                        DirectionHudElement.map = new HashMap<K, V>(13);
                        var11 = DirectionHudElement.longValue ^ 27684227152324L;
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
                        var20_3 = new String[28];
                        var18_4 = 0;
                        var17_5 = "\u00b1\u00958Oq\u00c4c+IW\u0018(\u00b0\u00b7\u0010#\u0010\u000f`P\u00b5\u00a1!\u0010zq.9\r\u0013\u007f\u0010\u00a8\u0010o\u00cf\u00a3\u00d7\u0090xD\u00ea\u00d9I\u0083v\u0095g\u00f5~\u0010\u00c0A}\u007f\u00f3\u00e7\u00f2\u00f9\u00b8\u009f\u00e9\u0013\u008a\u00d9\u00a1M\u0010\u0011(N\u00a4\u00bf\u00b7\u00de=\u00e8)d\u008aN\u00b7iQ\u0010\u00ae\u0000oM\u00fb\u00a1R\u00bd\u00d8\u00b7\u009a\"\u008a \u00a1\u0085\u0010\u00c1\u009c,\u00edfIG\u0084\u00db>\u0000!\u00af\u00b3\\\u00e48\u00e0\u000fR~\u00ac)\u00a2\u00dckgj\u00f5\u009e\u00bb\u008a\u00ec\u00cc-xl\u00d9bQ\\4G\u00de\u00c6\u00ee\u00e5c\u00a1\u00e1\u00d8$\u009b\u00db)-{'\u00c4\u00a2~%\u00a0\u0019^\u00b2Fxt\u00d1{\u0001\u00b0\u0010\u0092\u001e\u00f4P\u0011\u00e3\u00a5i\u00cf\u00e2p\u00aa\u009bjq\u00ae\u0010\u00027\u0004\u00cd\u0016Z\u00f2s\u00b4`\u00f6\u0010\u00b6L\u00d3vH]eg\u0093+ab\u0002\u00cf\u00fc\u0011\u0011\u0011\u00b9\u00e8\u00fd\u00b3:\u00cd\u00f9\u00bf\u008c\u00f0\u0003m\u0012\u00f1\u00cf\u0096\u00fe\u0016{\n99\u00d0\u00a2>-\u00c9\u00ee\bR\u00a1G\u00f5jf\u001f.\u00e0w\u008c\u0003\u0013CP{\u00838$\u008f+v\u0000T\u00f9l\u0095ew[\u0010\u00b2~\u0099\u0012\u00ddKa]\u00da\u00c2\u00e5&B\u0098\u00ed;\u0010>\u0080\u008d'\u00ad[6\u00b9\u00d6\u0084\u00c6\nmV8I\u0010\u0017\u0004g\u0010\bZ`\u008f\u00fc3\u00bb\u00b0&\u00c8^\u00bd _\u00a2x\"\u00bf_\u008d\u0011qP\u00b6P\u00cb\u00b5\u001f\u00a4\u00bd\u0086\u00c3\t^\u00baX\u00ae\u009b\u00de\u0014\u00be\u0014\\\u00a2\u0095\u0010\u0092\u00ecq\u0096\u00e2\u00dc\u00d4o\u001c\u00e5 &TL\u0097(\u0010\u0000fysr\u0081,cQ4\u00bb\u00f0\u00ceR\u008c\u00ee\u0010\u00b8\u0094\u00d0\u0088\u00ab\u009d\u00bf\u0093\u00a1\u00af\u00e6x\u001e\"\u00e9\u0088\u0010N\u008a]\u0001\u0093#\u00a5\u00ec\u00bepu\u00a9.w\u001cQ\u0010\u009b\u00d9\u008c5]\u000b\u00f4e+R\u00ba\u009f\u00c9\u00e90>\u0010@]\u00ac\u00df\u00ae\u00be\u00fa\u00cfuq\u00b9%\u009a\u0086\u00cb\u0019\u0010\u00e5\u0086\u00d8\u00d6.\u00ba}\u0087\u00ba\u00e4\u000e\u00c2\u0001N`_\u0010\u0013\u009f^\u0011\u00cd\u00f1\n\u009f\u00f1\u00cc\u00bd\u0010\u0002\u00c8o\u00e7\u0010Q\u0010vA1v\u00d8F\u00ce\u00d3\u0002G\u00dd w\u00d1\u0010\u00dc#iW\u00ad\u000fRx\u008f\u00f3e\u00ecYe\u0014\u00cd\u0010N\u0006\u00cd\u00b2-,-\u00f8\u00baf\u0094\u0099\u00fa\u0083[\u00e4";
                        var19_6 = "\u00b1\u00958Oq\u00c4c+IW\u0018(\u00b0\u00b7\u0010#\u0010\u000f`P\u00b5\u00a1!\u0010zq.9\r\u0013\u007f\u0010\u00a8\u0010o\u00cf\u00a3\u00d7\u0090xD\u00ea\u00d9I\u0083v\u0095g\u00f5~\u0010\u00c0A}\u007f\u00f3\u00e7\u00f2\u00f9\u00b8\u009f\u00e9\u0013\u008a\u00d9\u00a1M\u0010\u0011(N\u00a4\u00bf\u00b7\u00de=\u00e8)d\u008aN\u00b7iQ\u0010\u00ae\u0000oM\u00fb\u00a1R\u00bd\u00d8\u00b7\u009a\"\u008a \u00a1\u0085\u0010\u00c1\u009c,\u00edfIG\u0084\u00db>\u0000!\u00af\u00b3\\\u00e48\u00e0\u000fR~\u00ac)\u00a2\u00dckgj\u00f5\u009e\u00bb\u008a\u00ec\u00cc-xl\u00d9bQ\\4G\u00de\u00c6\u00ee\u00e5c\u00a1\u00e1\u00d8$\u009b\u00db)-{'\u00c4\u00a2~%\u00a0\u0019^\u00b2Fxt\u00d1{\u0001\u00b0\u0010\u0092\u001e\u00f4P\u0011\u00e3\u00a5i\u00cf\u00e2p\u00aa\u009bjq\u00ae\u0010\u00027\u0004\u00cd\u0016Z\u00f2s\u00b4`\u00f6\u0010\u00b6L\u00d3vH]eg\u0093+ab\u0002\u00cf\u00fc\u0011\u0011\u0011\u00b9\u00e8\u00fd\u00b3:\u00cd\u00f9\u00bf\u008c\u00f0\u0003m\u0012\u00f1\u00cf\u0096\u00fe\u0016{\n99\u00d0\u00a2>-\u00c9\u00ee\bR\u00a1G\u00f5jf\u001f.\u00e0w\u008c\u0003\u0013CP{\u00838$\u008f+v\u0000T\u00f9l\u0095ew[\u0010\u00b2~\u0099\u0012\u00ddKa]\u00da\u00c2\u00e5&B\u0098\u00ed;\u0010>\u0080\u008d'\u00ad[6\u00b9\u00d6\u0084\u00c6\nmV8I\u0010\u0017\u0004g\u0010\bZ`\u008f\u00fc3\u00bb\u00b0&\u00c8^\u00bd _\u00a2x\"\u00bf_\u008d\u0011qP\u00b6P\u00cb\u00b5\u001f\u00a4\u00bd\u0086\u00c3\t^\u00baX\u00ae\u009b\u00de\u0014\u00be\u0014\\\u00a2\u0095\u0010\u0092\u00ecq\u0096\u00e2\u00dc\u00d4o\u001c\u00e5 &TL\u0097(\u0010\u0000fysr\u0081,cQ4\u00bb\u00f0\u00ceR\u008c\u00ee\u0010\u00b8\u0094\u00d0\u0088\u00ab\u009d\u00bf\u0093\u00a1\u00af\u00e6x\u001e\"\u00e9\u0088\u0010N\u008a]\u0001\u0093#\u00a5\u00ec\u00bepu\u00a9.w\u001cQ\u0010\u009b\u00d9\u008c5]\u000b\u00f4e+R\u00ba\u009f\u00c9\u00e90>\u0010@]\u00ac\u00df\u00ae\u00be\u00fa\u00cfuq\u00b9%\u009a\u0086\u00cb\u0019\u0010\u00e5\u0086\u00d8\u00d6.\u00ba}\u0087\u00ba\u00e4\u000e\u00c2\u0001N`_\u0010\u0013\u009f^\u0011\u00cd\u00f1\n\u009f\u00f1\u00cc\u00bd\u0010\u0002\u00c8o\u00e7\u0010Q\u0010vA1v\u00d8F\u00ce\u00d3\u0002G\u00dd w\u00d1\u0010\u00dc#iW\u00ad\u000fRx\u008f\u00f3e\u00ecYe\u0014\u00cd\u0010N\u0006\u00cd\u00b2-,-\u00f8\u00baf\u0094\u0099\u00fa\u0083[\u00e4".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = DirectionHudElement.calcString_312(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "$\u00ce\u0012\u00b6\fg\u00b0\u0013:]\u009d\u00bb9\u00c7\u009e'T\u00a7\u0087\u00cd\u008d\u0000\u00d4M\u0010\u00cd\u001f\u009f|)\u00b52\u00ace\u0011?H]\u0002\u00c8\u00cc";
                            var19_6 = "$\u00ce\u0012\u00b6\fg\u00b0\u0013:]\u009d\u00bb9\u00c7\u009e'T\u00a7\u0087\u00cd\u008d\u0000\u00d4M\u0010\u00cd\u001f\u009f|)\u00b52\u00ace\u0011?H]\u0002\u00c8\u00cc".length();
                            var16_7 = 24;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = DirectionHudElement.calcString_312(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                DirectionHudElement.listOfString = var20_3;
                DirectionHudElement.listOfString_1 = new String[28];
                DirectionHudElement.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "V\u009e\u008ct\b6\u00fez|\u0097N%\u00a1\u0003\u0090\u00c8";
                var5_15 = "V\u009e\u008ct\b6\u00fez|\u0097N%\u00a1\u0003\u0090\u00c8".length();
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
                    var4_14 = "\u0015\u0080\u0088\u00ff6\u00ee\u00dc\u00e4x\u00eb0c\u00148\u000f\u00e3";
                    var5_15 = "\u0015\u0080\u0088\u00ff6\u00ee\u00dc\u00e4x\u00eb0c\u00148\u000f\u00e3".length();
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
        DirectionHudElement.listOfLong = var6_12;
        DirectionHudElement.listOfInteger = new Integer[4];
        DirectionHudElement.listOfString[4] = "\u00dc?\u00fa\u00d7>\u00c87\u009f";
        DirectionHudElement.listOfString[9] = "\u00a2C\u0090\u00cc\u0084[q\u00b4";
        DirectionHudElement.listOfString[11] = "\u0084\u00a2\u008c\u00c0\u00e2DF\u00f6";
        DirectionHudElement.listOfString[13] = "Fi \u00b8\u00c3?\t\u00a3";
        DirectionHudElement.listOfString[18] = "L\u00b9vq\u00a1\u00daD\u00a9";
        DirectionHudElement.listOfString[26] = "\u00f7\u00b8\u00e5\u00c3\u0083\u00b2\u00a5\u00e2";
        DirectionHudElement.listOfString[27] = "a\u00fa\u0094\u00bajD\u00ee\u00f7";
        DirectionHudElement.listOfString_2[4] = "java/lang/Void";
        DirectionHudElement.listOfString_2[6] = "java/lang/Boolean";
        DirectionHudElement.listOfString_2[16] = "java/lang/Double";
        DirectionHudElement.listOfString_2[17] = "java/lang/Integer";
        DirectionHudElement.listOfString_2[20] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_208(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_312(byte[] byArray) {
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

    private static String calcString_313(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7327;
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
            DirectionHudElement.listOfString_1[n2] = DirectionHudElement.calcString_312(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_501(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DirectionHudElement.calcString_313(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_549(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_489(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2621;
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
            DirectionHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_490(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = DirectionHudElement.calcInt_489(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_550(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_491(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 30;
            case 2 -> 51;
            case 3 -> 45;
            case 4 -> 28;
            case 5 -> 52;
            case 6 -> 35;
            case 7 -> 15;
            case 8 -> 49;
            case 9 -> 56;
            case 10 -> 11;
            case 11 -> 61;
            case 12 -> 4;
            case 13 -> 3;
            case 14 -> 10;
            case 15 -> 18;
            case 16 -> 59;
            case 17 -> 60;
            case 18 -> 23;
            case 19 -> 48;
            case 20 -> 37;
            case 21 -> 43;
            case 22 -> 16;
            case 23 -> 20;
            case 24 -> 54;
            case 25 -> 39;
            case 26 -> 31;
            case 27 -> 57;
            case 28 -> 14;
            case 29 -> 12;
            case 30 -> 42;
            case 31 -> 34;
            case 32 -> 36;
            case 33 -> 27;
            case 34 -> 32;
            case 35 -> 40;
            case 36 -> 46;
            case 37 -> 8;
            case 38 -> 22;
            case 39 -> 44;
            case 40 -> 50;
            case 41 -> 9;
            case 42 -> 63;
            case 43 -> 19;
            case 44 -> 21;
            case 45 -> 58;
            case 46 -> 33;
            case 47 -> 25;
            case 48 -> 0;
            case 49 -> 7;
            case 50 -> 38;
            case 51 -> 6;
            case 52 -> 29;
            case 53 -> 47;
            case 54 -> 5;
            case 55 -> 53;
            case 56 -> 26;
            case 57 -> 55;
            case 58 -> 62;
            case 59 -> 17;
            case 60 -> 41;
            case 61 -> 24;
            case 62 -> 13;
            default -> 2;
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
        DirectionHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_446() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "zF.C+Wf\\,\u001f1Cv_g\u000e5KpZ=C0OeXg\u015a";
        objectArray[1] = "HN{\u0014nVTTyHtBDW2YsQB\u0012o_hWNR{\u0014^LHPy[rpBHhSrD";
        objectArray[2] = "\u0002FC2q^\u001e\\AnkJ\u000e_\n\u007flY\b\u001aWyw_\u0004ZC2PN\u0019@Mrd";
        objectArray[3] = "FqD'\u000fJoHX=\r\u0016u\\H>F\u0007rON{\u001b\u0001iIB;\u000fJNX_!\u0001\nz\u0006";
        objectArray[4] = Void.TYPE;
        DirectionHudElement.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "bJs4:G~Pqh SnS:y$[hV`4)Bd\u0016g\u007f<FdVs4\u000b]aWfI-FyQz}";
        objectArray[6] = Boolean.TYPE;
        DirectionHudElement.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "\u0005\u0004q \u0019(\u000e\u000b`ou+\u0000\tb Y";
        objectArray[8] = "K!\u007f\u0018l\\U)eW$\\O#}\u0010-G\u000f\u0002f\u0016.L@.Z\f2YM)l\u000b";
        objectArray[9] = "+\u007f$\u001b\u001eb7e&G\u0004v'fmV\u0000~!c7\u001b\rg-#%P\rc1\u007f&\u001b\u0004b #\u000b@\bR(h.P\u0002c";
        objectArray[10] = "e/qYu=n `\u0016\b%}'i_";
        objectArray[11] = "^EQ`F\u000fB_S<\\\u001bR\\\u0018-X\u0013TYB`U\nX\u0019C'\u001a\rXYR!CTf^X*[\rg^S9|\u001b_SZ+F8PDS";
        objectArray[12] = "RBP[_\u0019NXR\u0007E\r^[\u0019\u0016A\u0005X^C[L\u001cT\u001eQ\u0010L\u0018HBR[N\u0003P]V\u001bIB\\BP[o\u0000RS\\'H\nXBR\u001bN\t";
        objectArray[13] = "F\u0001c\u0018\u00187Z\u001baD\u0002#J\u0018*U\u00050L]bS\u000b6\\\u0001a\u0018#\u0004L\u0012pC\u0018'j\u001cjP\u0003%\\\u0001eT\u0006'";
        objectArray[14] = "A\u001e1\r&\nh'-\u0017$Vr3=\u0014oGu ;Q2An&7\u0011&\nI7*\u000b(J}i";
        objectArray[15] = "C\u001f\u0002\u0005N7C\u001f\u0015YB8YT\u0015GB-^%E\u001e\u0010l";
        objectArray[16] = Double.TYPE;
        DirectionHudElement.listOfString_2[16] = "java/lang/Double";
        objectArray[17] = Integer.TYPE;
        DirectionHudElement.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "9\u0011=U\u001aK9\u0011*\t\u0016D#Z*\u0017\u0016Q$+zJG";
        objectArray[19] = "\u00012;\u0001Gl\u00012,]Kc\u001by,CKv\u001c\bx\u001b\u001c";
        objectArray[20] = Float.TYPE;
        DirectionHudElement.listOfString_2[20] = "java/lang/Float";
        objectArray[21] = "<6\n\u0007\f\u001a<6\u001d[\u0000\u0015&}\u001dE\u0000\u0000!\fO\u001cP";
        objectArray[22] = ";\u001a\u0013 i)'\u0000\u0011|s=7\u0003Zmw51\u0006\u0000 z,=F3bt>5\u0004\u0007";
        objectArray[23] = ";e,?\f%'\u007f.c\u001617|er\u001291y??\u001f =9\u0019d\r81e\u0003p\u001d;\u0015G\u0002";
        objectArray[24] = "d\fE\tZ\u0019x\u0016GU@\rh\u0015\fDD\u0005n\u0010V\tI\u001cbPQ^[\u0018n\u0013\fn`\u0019o3CII\u000bn\f";
        objectArray[25] = "\f<\u0005\r\u0014$\u0010&\u0007Q\u000e0\u0000%L@\n8\u0006 \u0016\r\u000f<\u0013\"L\u0406";
        objectArray[26] = "Bf@\u0010 4k_\\\n\"hqKL\tiyvXJL4\u007fm^F\f 4JO[\u0016.t~\u0011";
        objectArray[27] = "tb\u001cx\u0002>tb\u000b$\u000e1n)\u000b:\u000e$iX]dZg";
        objectArray[28] = "<K\u0011l\u001am7D\u0000#{c<O\u0004y";
        objectArray[29] = "\u0016jU*~\n\u0016jBvr\u0005\f!Bhr\u0010\u000bP\u00131+P";
        objectArray[30] = "?L\u001fY\u0005f!D\u0005\u0016gz&Y";
        objectArray[31] = "od.Ud\u0018od9\th\u0017u/9\u0017h\u0002r^hN?@";
        objectArray[32] = "^`W\u00135`QyU\\_qWhL\u0013wR[sL\u0013o";
        objectArray[33] = "^\u001f75\u00127+?<:\u0003xJ171\u0007\">";
        objectArray[34] = "\u0004XT(m<qx_'|s\u0010vT,x)d";
        objectArray[35] = "H|\u001a+\r_=\\\u0011$\u001c\u0010\\R\u001a/\u0018J(";
        objectArray[36] = ">d; 0:+n;$K!:w0''\u0013n6k}tD=6o~{zg0kxK.)l1=r==s2@";
        objectArray[37] = "\u000es;AL\u0018R3{ZvJ[bXB\u001cxZr\u007f^\u0010LL\u000ebX\u0014\u0013HwrA\u0006]74~GMRO~z\u0002G#";
        objectArray[38] = "8\u0003q\u001dKab\u0001;\tv;4\u0007j\u001c\u001a\tcD4JM^f\u001f`\u0014H'6D4\nv?!\u0000lFIe#Jx{";
        objectArray[39] = "\u0005)tPTJ\r(g\u000f*F\u0007h^OFl\u0003rw]GSj{nLO\u0011\u0001)|\tT)";
        objectArray[40] = "+W&=dyxPj8X{&\u0006s.\u000f,xQ+B4p}\u000bz/3i|T";
        objectArray[41] = "EE:f\u0014,\u0019\u0005z}.x\u0011D\\qJj\u00118`vNw\u0011Wk'\u0012-|";
        objectArray[42] = "P~H:{jW F\u007f\u001cx\u0006ahcdc\u0002TEc{|\u0006q!;fi\fxSwgyU\u001d\u001adu>\ft\u001d:{{k";
        objectArray[43] = "i[3aYn|Q3e\"umH8fNG9\tc0\u0019\u0010lFaoE+~Qi=\"|r\r6f\u0019ne\u0005d\u0001";
        objectArray[44] = "#r0)$\u001230yO\u03edp?r;s3\u0001\"zf";
        objectArray[45] = "\u0015tv\u0010\u0002\\\u0012*xUeNCkAL\u001eTDv{L\u0019D.)%U\u001d\\\u001fg'W\u00155\u0015tv\u0010\u0002\\\u0012*xUe";
        objectArray[46] = "\u007f\u0007E<WF9\u001cY<)\u0011@DB0F\u00039\u0014\u0019dX=\u007f\u001fL5\u0017D/D\u0018+)";
        objectArray[47] = "\b.f`\t=W:`rn/8nnj\u0001=A>5>\u001f\u0003\u00075`oPzWn4qn";
        objectArray[48] = "\u001ej.\u001d\u000f\u001b\u00194 Xh\u001dHu\u0019I\f\u000fHS\bjh\u0018[n&]Q\u000bOq% ";
        objectArray[49] = "f> )Q-<<j=lwj:;(\u0000E=ye~R\u0012d>?=\u000ec6,g#ls\u007f==rS)}w)O";
        objectArray[50] = "eG\u0001Aw61@QD\u001e4za\u000eSb$\u0001\u0010\u0011Ay0s\\\u0010Q U";
        objectArray[51] = "8\u001b\fcU&$D\u0013\u007f2=1\u0001\u0011y^\u000f`FM!\nXc\u0019\u001bq\f!3BOo29$\u0006\u0017#\rc&L\u0003\u001e";
        objectArray[52] = "\u000e\u0016\u0000=\u000ew\bPO/>yTL\u00152WumB\u0015\"S\u0013\u000fQ\u001b8[aCP\u000ba>";
        objectArray[53] = "6\fj\u0002V\u000f&N#d\u0225m`\u001d3Y]\u0004gC=\u001c";
        objectArray[54] = "\u0015c8$l\u0000M&fc\u001d\u0016I7caa\u0001^\u0003ofa\rB7y\u001a|\u000bFh}cl\u0012T&\u0002 `\u0014\u001f)zjdQ\u0015X";
        objectArray[55] = "m\u0006L\u0015\u0005\r}D\u0005s\u0000om\u0013LJ\u0004\u0002zD\rIi\u0002gDE\u001e\u0004\u00150\u0005Fs";
        objectArray[56] = "4\u001db5\u0006\u0012f\u000f'.>\u0018 1|=[\u0014\u0010\nx7D\"*\u000bw=Ryg\u0017v7[\u000b+\u0016fn>";
        objectArray[57] = "k_ PP1{\u001di6\u048bSw_+\nG\"jWv";
        objectArray[58] = "\f-\u0000dM\u0011\u001coI\u0002\u02ads\u0010-\u000b>Z\u0002\r%V";
        objectArray[59] = "C\f\u0019$$fSNPB\u01fc\u0004_\f\u0012~3uB\u0004O";
        objectArray[60] = "'X;;jz7\u001ar]\u04c2\u0018/Ni$l|:Pgm";
        objectArray[61] = "\u0019s\u0011\u0006w5KaI\u0018\u0015!\u0017w\u0015\u0013y\u0013A5LO$D\u0010u\u0012\u0015h}\u0003a\r\u0016\u0015'\u0002o\u0007\u0016du\u00107\u0019t";
        objectArray[62] = "I6k_>1Yt\"9\u023bS\u001b 1Vl*K{eHR";
        objectArray[63] = ":oQ\u000bAg*-\u0018m\u055f\u0005hy\u000b\u0002\u0013|8\"_\u001c-";
        objectArray[64] = "`\u001e?uL/4\u0019op%%h\u0019U}K,d\u0018:v\u001ap>uieO+a\u0007%d_r\u0004";
        objectArray[65] = "~4_4(oxr\u0010&\u0018u*mS;_eC5T<\u007fn1yU,&\u000b~4_4(oxr\u0010&\u0018";
        objectArray[66] = "'\u0007\u001bq&\u0014 \u001e\u001a.K\u001c&\u001eAv'.p\\\u001d,vy'\u0010\u0018\u007f,B5\u0007\u0010-K";
        objectArray[67] = "20XB\u0002Uh&\u0000L2Ua%-HIEv8\u0019YSIjY^AXA2 \u000e\u001a\f_\fc\u001c]\t_t)\u0018\u0018\u0003.";
        objectArray[68] = "\u001cGmB'OFE'V\u001a\u0015\u0010CvCv'D\u0007&\u0019 p\u0019YkY}\u000e\u0005\u0006tE\u001a\u0011\u0005Dp\u0019%K\u0007\u000ed$";
        objectArray[69] = "MaM\u0007U6]#\u0004a\u0387TQaF]B%Li\u001b";
        objectArray[70] = "r\u0005\u000f'Y/u\u001c\u000ex4's\u001cU X\u0015%^\tz\bBr\u0012\f)Sy`\u0005\u0004{4";
        objectArray[71] = "5\u0007-\u0012\n?e\\y\f4(m\u0019\"\u0014HF5\u0007-\u0012\n?e\\y\f4!;R'\u0016M\"o\\6}\u000b\"`\fy\u0004[y4\u0012G";
        objectArray[72] = "\\\bN(\u0019?^\u0019\u000b5#gYf\u001ah\u0012}\u000e\nIo^x";
        objectArray[73] = "!\u0001bkl!s\u0013:u\u000e>#\u0014buYj~B8!\u000e3:\u001dt{\u007fa(Ej";
        objectArray[74] = "^.{\u0007\u001d\u0017Bqd\u001bz\fW4f\u001d\u0016>\u0006s:EAi[0}\u001cGV\u000127\bz";
        objectArray[75] = "~/z^s\u0000k1t\u0017\u0019\n|1}Nedqv'\u0019)Z+p#\u001f\u0019[\u007f!w\u0019`\u000b$ui'";
        objectArray[76] = "lb\u0016K\bcptSR8\u02d1\fyNS\b,uiWAFS";
        Object[] objectArray2 = objectArray;
        objectArray[77] = "e)#\u0016k{1.s\u0013\u0002df\u000b3\u0006ki\u0001%xMbsx&,Cs\u0018fsx\u001ciae'v\r\u0002";
    }

    private static Class calcClass_393(long l, long l2) {
        Class<?> clazz = null;
        int n = DirectionHudElement.calcInt_491(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DirectionHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1179(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1180(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1181(long l, long l2) {
        int n = DirectionHudElement.calcInt_491(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DirectionHudElement.calcClass_393(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DirectionHudElement.calcClass_393(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DirectionHudElement.calcField_1179(clazz3, string2, clazz2)) != null) {
                    DirectionHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DirectionHudElement.calcField_1180(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DirectionHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DirectionHudElement.calcClass_393(1973325895277186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1179(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1180(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1181(long l, long l2) {
        int n = DirectionHudElement.calcInt_491(l, l2);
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
                clazz3 = DirectionHudElement.calcClass_393(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DirectionHudElement.calcClass_393(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DirectionHudElement.calcMethod_1179(clazz, string, clazz2, n2, classArray2)) != null) {
                        DirectionHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DirectionHudElement.calcClass_393(1973325895277186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DirectionHudElement.calcMethod_1180(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DirectionHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DirectionHudElement.calcClass_393(1973325895277186L, 0L);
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

    private static MethodHandle calcMethodHandle_393(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == '\u00df' || c == '\u00c2' || c == '\u00fb') {
                field = DirectionHudElement.calcField_1181(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DirectionHudElement.calcMethod_1181(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_502(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DirectionHudElement.calcMethodHandle_393(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_551(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DirectionHudElement.class, "calcObject_501", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DirectionHudElement.class, "calcInt_490", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(DirectionHudElement.class, "calcObject_502", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

