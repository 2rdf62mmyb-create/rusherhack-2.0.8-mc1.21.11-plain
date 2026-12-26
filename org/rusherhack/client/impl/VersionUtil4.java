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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ExtraTabMode;
import org.rusherhack.client.impl.ExtraTabMode2;
import org.rusherhack.client.impl.PlayerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.client.impl.events.game.EventKeyMapping;
import org.rusherhack.client.impl.events.game.VoidUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class VersionUtil4
extends ToggleableModule {
    public final NumberSetting<Integer> numberSetting;
    public final EnumSetting<ExtraTabMode> enumSetting;
    private static final Comparator<net.minecraft.client.multiplayer.PlayerInfo> CONST_3352;
    public static VersionUtil4 versionUtil4;
    public final BooleanSetting booleanSetting;
    private boolean boolValue;
    public final ColorSetting colorSetting;
    public final BooleanSetting booleanSetting_1;
    public final BooleanSetting booleanSetting_2;
    public final BooleanSetting booleanSetting_3;
    public final EnumSetting<ExtraTabMode2> enumSetting_1;
    public final ColorSetting colorSetting_1;
    public final BooleanSetting booleanSetting_4;
    public final ColorSetting colorSetting_2;
    public final NumberSetting<Integer> numberSetting_1;
    public final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private static final Comparator<net.minecraft.client.multiplayer.PlayerInfo> CONST_3366;
    public final BooleanSetting booleanSetting_7;
    public final ColorSetting colorSetting_3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public VersionUtil4() {
        block0: {
            long l = longValue ^ 0x55105EDF924EL;
            long cfr_ignored_0 = 0x71A4F5E94CC130D3L ^ l;
            long cfr_ignored_1 = 0x256D1F9B3EFB61E6L ^ l;
            super("ExtraTab", "Modifications to the tablist", ModuleCategory.MISC);
            VersionUtil4 versionUtil4 = this;
            long cfr_ignored_2 = 0x1D6013952261FCA0L ^ l;
            this.enumSetting = new EnumSetting<ExtraTabMode>("Sorting", ExtraTabMode.NORMAL);
            VersionUtil4 versionUtil42 = this;
            long cfr_ignored_3 = 0x5651F82E5F9AC076L ^ l;
            versionUtil4.enumSetting_1 = new EnumSetting<ExtraTabMode2>("Ping", ExtraTabMode2.NORMAL);
            VersionUtil4 versionUtil43 = this;
            long cfr_ignored_4 = 0x7BC9F1A4D47EEEF5L ^ l;
            this.booleanSetting_3 = new BooleanSetting("OnlyShow", (3 ^ 3) != 0);
            VersionUtil4 versionUtil44 = this;
            long cfr_ignored_5 = 0x53D84BE2CB879DBL ^ l;
            this.booleanSetting_7 = new BooleanSetting("Friends", 3 >> 1);
            VersionUtil4 versionUtil45 = this;
            long cfr_ignored_6 = 0x14377D4496E9A92L ^ l;
            this.booleanSetting_2 = new BooleanSetting("Enemies", 3 >> 1);
            VersionUtil4 versionUtil46 = this;
            long cfr_ignored_7 = 0x7167873A5B429E3DL ^ l;
            long cfr_ignored_8 = 0x67F18C91ADE9A744L ^ l;
            long cfr_ignored_9 = 0x3B8E6807F282B1C3L ^ l;
            this.numberSetting_1 = new NumberSetting<Integer>("Players", 180, 3 & 4, 500);
            VersionUtil4 versionUtil47 = this;
            long cfr_ignored_10 = 0x3BE8D3DE8BE39ACCL ^ l;
            long cfr_ignored_11 = 0x64D484D157870398L ^ l;
            long cfr_ignored_12 = 0x46B9F5BD67E6DCC2L ^ l;
            long cfr_ignored_13 = 0x23C2157DB453AD56L ^ l;
            this.numberSetting = new NumberSetting<Integer>("MaxHeight", "Change the maximum number of rows before creating a new column", 20, 5, 100);
            VersionUtil4 versionUtil48 = this;
            long cfr_ignored_14 = 0x24881D3D462B4AC3L ^ l;
            this.booleanSetting_6 = new BooleanSetting("Toggle", (3 & 4) != 0);
            VersionUtil4 versionUtil49 = this;
            long cfr_ignored_15 = 0x7CE18FCF4BE063B5L ^ l;
            this.booleanSetting_4 = new BooleanSetting("Colors", 5 >> 2);
            VersionUtil4 versionUtil410 = this;
            long cfr_ignored_16 = 0x41ED09CD29CC302L ^ l;
            long cfr_ignored_17 = 0x5F627F49919E8800L ^ l;
            this.colorSetting_2 = new ColorSetting("Background", new Color(Integer.MIN_VALUE, 3 >> 1));
            VersionUtil4 versionUtil411 = this;
            long cfr_ignored_18 = 0xDE2D1B9333135A1L ^ l;
            long cfr_ignored_19 = 0x7E32013859814623L ^ l;
            this.colorSetting_1 = new ColorSetting("Item", new Color(0x20FFFFFF, 5 >> 2));
            VersionUtil4 versionUtil412 = this;
            long cfr_ignored_20 = 0x66848064A3B902F2L ^ l;
            this.colorSetting = new ColorSetting("Names", new Color(-1));
            VersionUtil4 versionUtil413 = this;
            long cfr_ignored_21 = 0x3702FBA266A3D249L ^ l;
            this.booleanSetting_1 = new BooleanSetting("Self", 5 >> 2);
            VersionUtil4 versionUtil414 = this;
            long cfr_ignored_22 = 0x49C80855CEBA821EL ^ l;
            this.colorSetting_3 = new ColorSetting("Color", Color.CYAN).setRainbow(3 >> 1);
            VersionUtil4 versionUtil415 = this;
            long cfr_ignored_23 = 0x95E289CF5DD03E1L ^ l;
            this.booleanSetting_5 = new BooleanSetting("Friends", 5 >> 2);
            VersionUtil4 versionUtil416 = this;
            long cfr_ignored_24 = 0x7D9AB7472073E248L ^ l;
            this.booleanSetting = new BooleanSetting("Enemies", (3 & 5) != 0);
            this.boolValue = 3 & 4;
            VersionUtil4.versionUtil4 = this;
            Setting[] settingArray = new Setting[2 ^ 3];
            settingArray[3 & 4] = this.colorSetting_3;
            this.booleanSetting_1.addSubSettings(settingArray);
            int n = VoidUtil8.getInt_79();
            Setting[] settingArray2 = new Setting[2];
            settingArray2[3 & 4] = this.booleanSetting_7;
            settingArray2[3 & 5] = this.booleanSetting_2;
            this.booleanSetting_3.addSubSettings(settingArray2);
            long cfr_ignored_25 = 0x5CE1E19AED9A1EFDL ^ l;
            Setting[] settingArray3 = new Setting[6];
            settingArray3[3 >> 2] = this.colorSetting_2;
            settingArray3[2 ^ 3] = this.colorSetting_1;
            settingArray3[2] = this.colorSetting;
            settingArray3[3] = this.booleanSetting_1;
            settingArray3[4] = this.booleanSetting_5;
            settingArray3[5] = this.booleanSetting;
            this.booleanSetting_4.addSubSettings(settingArray3);
            long cfr_ignored_26 = 0x5AED6A7D97009E29L ^ l;
            Setting[] settingArray4 = new Setting[7];
            settingArray4[3 & 4] = this.enumSetting;
            settingArray4[5 >> 2] = this.enumSetting_1;
            settingArray4[2] = this.booleanSetting_3;
            settingArray4[3] = this.numberSetting_1;
            settingArray4[4] = this.numberSetting;
            settingArray4[5] = this.booleanSetting_6;
            long cfr_ignored_27 = 0x3F90A87095934048L ^ l;
            settingArray4[6] = this.booleanSetting_4;
            this.registerSettings(settingArray4);
            int n2 = n;
            if (!Setting.isEnabled_2549()) break block0;
            VoidUtil8.setInt_27(++n2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public MutableComponent calcclass_5250_1(net.minecraft.client.multiplayer.PlayerInfo var1_1, MutableComponent var2_2) {
        var3_3 = VersionUtil4.longValue ^ 102869542136006L;
        var5_4 = VoidUtil8.getInt_79();
        v0 = this;
        this = var2_2 /* !! */ ;
        var2_2 /* !! */  = v0;
        if (!((Boolean)var2_2 /* !! */ .booleanSetting_4.getValue()).booleanValue()) {
            return this;
        }
        var1_1 = var1_1.method_2966().name();
        v1 = (Boolean)var2_2 /* !! */ .booleanSetting_1.getValue();
        if (var5_4 != 0) {
            if (v1) {
                var6_5 = Globals.Minecraft;
                var9_6 = var6_5.player;
                v1 = var1_1.equals(((Player)var9_6).method_7334().name());
                if (var5_4 != 0) {
                    if (v1) {
                        return Component.method_43470((String)this.getString()).method_27696(Style.EMPTY.method_36139(var2_2 /* !! */ .colorSetting_3.getValueRGB()));
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = (Boolean)var2_2 /* !! */ .booleanSetting_5.getValue();
            }
        }
        if (var5_4 != 0) {
            if (v1) {
                v1 = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().isFriend((String)var1_1);
                if (var5_4 != 0) {
                    if (v1) {
                        return Component.method_43470((String)this.getString()).method_27696(Style.EMPTY.method_36139(PlayerUtil.playerUtil.colorSetting_16.getValueRGB()));
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = (Boolean)var2_2 /* !! */ .booleanSetting.getValue();
            }
        }
        if (var5_4 != 0) {
            if (v1) {
                v1 = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().isEnemy((String)var1_1);
                if (var5_4 != 0) {
                    if (v1) {
                        return Component.method_43470((String)this.getString()).method_27696(Style.EMPTY.method_36139(PlayerUtil.playerUtil.colorSetting_1.getValueRGB()));
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = var2_2 /* !! */ .colorSetting.getValue().equals(Color.WHITE);
            }
        }
        if (v1) {
            return this;
        }
        return this.method_27696(Style.EMPTY.method_36139(var2_2 /* !! */ .colorSetting.getValueRGB()));
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x4DA70E0E32C2L;
        this.boolValue = 5 >> 3;
    }

    @Subscribe
    private void setEventKeyboard(EventKeyboard object) {
        long l = longValue ^ 0x18DBDF123C34L;
        int n = VoidUtil8.getInt_79();
        VersionUtil4 versionUtil4 = object2;
        Object object2 = object;
        object = versionUtil4;
        int n2 = ((Boolean)((VersionUtil4)object).booleanSetting_6.getValue()).booleanValue();
        if (n != 0) {
            if (n2 == 0) {
                ((VersionUtil4)object).boolValue = 3 & 4;
            }
            n2 = ((EventKeyboard)object2).getAction();
        }
        int n3 = 3 >> 1;
        if (n != 0) {
            if (n2 != n3) {
                return;
            }
            n2 = ((EventKeyboard)object2).getKey();
            n3 = ((IMixinKeyMapping)Globals.Minecraft.options.keyPlayerList).getKey().method_1444();
        }
        if (n2 == n3) {
            int n4 = ((VersionUtil4)object).boolValue;
            if (n != 0) {
                n4 = n4 == 0 ? 5 >> 2 : 0;
            }
            ((VersionUtil4)object).boolValue = n4;
        }
    }

    public List<net.minecraft.client.multiplayer.PlayerInfo> calcList_2(List<net.minecraft.client.multiplayer.PlayerInfo> object) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long l = longValue ^ 0x2D5EC0230D97L;
        VersionUtil4 versionUtil4 = arrayList2;
        arrayList2 = object;
        object = versionUtil4;
        arrayList2 = new ArrayList(arrayList2);
        int n = VoidUtil8.getInt_79();
        int n2 = ((ExtraTabMode)((Object)((VersionUtil4)object).enumSetting.getValue())).equals((Object)ExtraTabMode.FRIENDS);
        if (n != 0) {
            if (n2 != 0) {
                ArrayList<net.minecraft.client.multiplayer.PlayerInfo> arrayList3;
                block11: {
                    boolean bl;
                    arrayList3 = new ArrayList<net.minecraft.client.multiplayer.PlayerInfo>();
                    for (net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider : arrayList2) {
                        bl = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().isFriend(ServerMetricsSamplersProvider.method_2966().name());
                        if (n != 0) {
                            if (n != 0) {
                                if (!bl) continue;
                                arrayList3.add(ServerMetricsSamplersProvider);
                            }
                            if (n != 0) continue;
                        }
                        break block11;
                    }
                    bl = arrayList2.removeAll(arrayList3);
                }
                arrayList2.addAll(2 & 5, arrayList3);
            }
            n2 = ((Boolean)((VersionUtil4)object).booleanSetting_3.getValue()).booleanValue();
        }
        if (n != 0) {
            if (n2 != 0) {
                arrayList2.removeIf(((VersionUtil4)object)::lambda$getTablistPlayers$1);
            }
            n2 = ((ExtraTabMode)((Object)((VersionUtil4)object).enumSetting.getValue())).ordinal();
        }
        switch (n2) {
            case 3: {
                ArrayList arrayList = arrayList2;
                arrayList = arrayList;
                arrayList3.sort(CONST_3352);
                break;
            }
            case 2: {
                arrayList2.sort(CONST_3366);
            }
            default: {
                arrayList = arrayList2;
            }
        }
        return arrayList.subList(0, MathUtils.clamp((Integer)((VersionUtil4)object).numberSetting_1.getValue(), 3 ^ 3, arrayList2.size()));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        VersionUtil4.longValue = VectorUtil.calcUtil3_2(-5976978239773754199L, 4437621766056927438L, MethodHandles.lookup().lookupClass()).calcLong_10(273199353351756L);
                        var20 = VersionUtil4.longValue ^ 88247873654520L;
                        VersionUtil4.listOfObject = new Object[143];
                        VersionUtil4.listOfString_2 = new String[143];
                        VersionUtil4.doVoid_922();
                        VersionUtil4.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[19];
                        var16_4 = 0;
                        var15_5 = "N]!\u00dc\u00e6\u009f\u00f2\u00d8Dl)\u0011c1i\u00af\u0018\u00b3\u00d6c\u00b7\u00fe\u00e44\u00a3\u00b6\u00f7G\u0089\u0004?\u0011\u00ac\u00fa\u0089\u001c\u0011R\u008c\u00d1y\u0010WRN\u0003\u00daS\u00bfz\u0082\u0094?\u001c\u00fe\u0013I\f\u0010\u00ba)^W\u0016\u00d0\u0082\u009e]+\u00c7\u0005\u00c47Y\u008e\u0010nG\u00fa\u0001\u00bbM\u00127\u0099Zn\u00d2T\u00e6\u00f7\u00b1 \u00d6\u00c6\u0095\u00a7\u00806E\u00dfP4\u00e7\u0006\u008c\u00c8\u00be5:\u0084\u009aw,qJRR\u00fbp4'\u00d4\u001aB8\u008d\u00f8qoI\u0014\u0016\u00a3[\u00c7\u00a2\u00a96\u00f2\rDQ\u00ff\u00e8\u0095FQE\u00da\u0089jK\u0085t\u000e\u00a5\u0098\u00b5\u00b9C4&\u00ad\u00dc\u00fd\u009fn\u0004;\u00cco\u00e7\u00e6\u00a7D\u0004\u00f1\u0013\u00e3\u00f4\u00c7\u0018\u00bb\u00f1\n~\u00b8\u0015\u008c\u00ea\n\u0094\u00f2\u0081INf\u00ca\u00c6a\u0017\u0091\u0006\tkj`\u0011\u00ea\u00c9'\u00fd\u00d1)\u00b6\n]\u00d3\u00bf'\u00d0\u00d8|\u00dc\u0086\u00b6\u00b7oJ\u00ed\b1\u00bfN-\u0002\u0086\u00f6\u0096\u00e7!\u00de-\u00b6%\u00a2y\u0018a,\n\u0082\u00ab(\u0097\u00df\u009c\u00b4\u0097R\u00f4\u00ac\u00e3%\u00d4:q\\:\u0012\u0080\u0019\u00a0\u0013(\u00c2\u0087\u0080\u00e4\u0088\u0083\u00dc|\u00f3\u00a2I\u001d~wXy\u00a4\u0017\u00fe\u009e \u00ac1\r\u00d5XHC\u0010&cz\u00df\u008f\u009c\u00dej\u00db\u009e6\u0012 PRU\u0010\u007fj\u0002\r\u00a5\u00e02w\u007f\u0080\u00eaDlSG\u00c0\u00101u+\u00ab\u008a\u00bc\u0094xb`\u00e50\u00dd\u00bd\u00d4\u00dd\u0010\u00bf#j\u00ea /\"_9\u00a5}\u00cb\u00e2v\u00ec\u00a8\u0010\fH\u009c/\u000b\u00ee\u00c3|\u00cd\u00e4\t\u00d3\u008e\u00e6\u0006\u00a8\u0010\u00eeN\u00ed\u00ffP\u0011\u00f0^\u00c2\u00fb\u00d2*\u0018\u0095\u0003\u00b4\u0010>\u00f7e\u00bd\u00fc\u0015\u0094\b\u00982\u0003\u00f60\u00d6\u00deJ\u0018q,\u00ef\u00e2\u00e8;\u0007\u00d9\u009d\u009a\u00fa#\u00edMf\\\u00e9\u00e2\u00bd\u001f\u00ee\u0007P\u00d1";
                        var17_6 = "N]!\u00dc\u00e6\u009f\u00f2\u00d8Dl)\u0011c1i\u00af\u0018\u00b3\u00d6c\u00b7\u00fe\u00e44\u00a3\u00b6\u00f7G\u0089\u0004?\u0011\u00ac\u00fa\u0089\u001c\u0011R\u008c\u00d1y\u0010WRN\u0003\u00daS\u00bfz\u0082\u0094?\u001c\u00fe\u0013I\f\u0010\u00ba)^W\u0016\u00d0\u0082\u009e]+\u00c7\u0005\u00c47Y\u008e\u0010nG\u00fa\u0001\u00bbM\u00127\u0099Zn\u00d2T\u00e6\u00f7\u00b1 \u00d6\u00c6\u0095\u00a7\u00806E\u00dfP4\u00e7\u0006\u008c\u00c8\u00be5:\u0084\u009aw,qJRR\u00fbp4'\u00d4\u001aB8\u008d\u00f8qoI\u0014\u0016\u00a3[\u00c7\u00a2\u00a96\u00f2\rDQ\u00ff\u00e8\u0095FQE\u00da\u0089jK\u0085t\u000e\u00a5\u0098\u00b5\u00b9C4&\u00ad\u00dc\u00fd\u009fn\u0004;\u00cco\u00e7\u00e6\u00a7D\u0004\u00f1\u0013\u00e3\u00f4\u00c7\u0018\u00bb\u00f1\n~\u00b8\u0015\u008c\u00ea\n\u0094\u00f2\u0081INf\u00ca\u00c6a\u0017\u0091\u0006\tkj`\u0011\u00ea\u00c9'\u00fd\u00d1)\u00b6\n]\u00d3\u00bf'\u00d0\u00d8|\u00dc\u0086\u00b6\u00b7oJ\u00ed\b1\u00bfN-\u0002\u0086\u00f6\u0096\u00e7!\u00de-\u00b6%\u00a2y\u0018a,\n\u0082\u00ab(\u0097\u00df\u009c\u00b4\u0097R\u00f4\u00ac\u00e3%\u00d4:q\\:\u0012\u0080\u0019\u00a0\u0013(\u00c2\u0087\u0080\u00e4\u0088\u0083\u00dc|\u00f3\u00a2I\u001d~wXy\u00a4\u0017\u00fe\u009e \u00ac1\r\u00d5XHC\u0010&cz\u00df\u008f\u009c\u00dej\u00db\u009e6\u0012 PRU\u0010\u007fj\u0002\r\u00a5\u00e02w\u007f\u0080\u00eaDlSG\u00c0\u00101u+\u00ab\u008a\u00bc\u0094xb`\u00e50\u00dd\u00bd\u00d4\u00dd\u0010\u00bf#j\u00ea /\"_9\u00a5}\u00cb\u00e2v\u00ec\u00a8\u0010\fH\u009c/\u000b\u00ee\u00c3|\u00cd\u00e4\t\u00d3\u008e\u00e6\u0006\u00a8\u0010\u00eeN\u00ed\u00ffP\u0011\u00f0^\u00c2\u00fb\u00d2*\u0018\u0095\u0003\u00b4\u0010>\u00f7e\u00bd\u00fc\u0015\u0094\b\u00982\u0003\u00f60\u00d6\u00deJ\u0018q,\u00ef\u00e2\u00e8;\u0007\u00d9\u009d\u009a\u00fa#\u00edMf\\\u00e9\u00e2\u00bd\u001f\u00ee\u0007P\u00d1".length();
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
                            var18_3[var16_4++] = VersionUtil4.calcString_920(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00fa\u00b6B\u001f\u009e`{2(Z_\u001a\u0010\f\u00d1\u00c0\u0010\u0010\u00db\u0019\u00ea\u00b7%5\u00c6\u00c0b\u0010(\u008fk\u001f%";
                            var17_6 = "\u00fa\u00b6B\u001f\u009e`{2(Z_\u001a\u0010\f\u00d1\u00c0\u0010\u0010\u00db\u0019\u00ea\u00b7%5\u00c6\u00c0b\u0010(\u008fk\u001f%".length();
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
                            var18_3[var16_4++] = VersionUtil4.calcString_920(var19_9).intern();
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
                VersionUtil4.listOfString = var18_3;
                VersionUtil4.listOfString_1 = new String[19];
                VersionUtil4.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "\u0003\u00ec\rb>\u00b0\u00e2n|\t=\u00b9I_\u0087A`!.\u00de\u0097!D\u0097\u001a\u0015\u001d?]\u00d6vU\u0003\u00a0\u00d2\u00d2\u00fd\u0080\u00c5a%\u00efa\u00deO<\u0014O\u00ce\u00b1\u00da\u001f\u00d0ne#";
                var5_15 = "\u0003\u00ec\rb>\u00b0\u00e2n|\t=\u00b9I_\u0087A`!.\u00de\u0097!D\u0097\u001a\u0015\u001d?]\u00d6vU\u0003\u00a0\u00d2\u00d2\u00fd\u0080\u00c5a%\u00efa\u00deO<\u0014O\u00ce\u00b1\u00da\u001f\u00d0ne#".length();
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
                    var4_14 = "\u00a7@\u009f\u00e6\u0089\u0005\u0016\u001f\u00f6\u0005Q\u00b47\u00a9\u0087N";
                    var5_15 = "\u00a7@\u009f\u00e6\u0089\u0005\u0016\u001f\u00f6\u0005Q\u00b47\u00a9\u0087N".length();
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
        VersionUtil4.listOfLong = var6_12;
        VersionUtil4.listOfInteger = new Integer[9];
        VersionUtil4.CONST_3366 = Comparator.comparing((Function<net.minecraft.client.multiplayer.PlayerInfo, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, method_2959(), (Lnet/minecraft/net.minecraft.client.multiplayer.PlayerInfo;)Ljava/lang/Integer;)());
        VersionUtil4.CONST_3352 = Comparator.comparing((Function<net.minecraft.client.multiplayer.PlayerInfo, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$0(net.minecraft.client.multiplayer.PlayerInfo ), (Lnet/minecraft/net.minecraft.client.multiplayer.PlayerInfo;)Ljava/lang/Integer;)());
        VersionUtil4.listOfString[0] = "\u00f7x\u0099\u00f1`\u00b0\u00cfR";
        VersionUtil4.listOfString[4] = "\u00a7\u00919i\u008d\u00b3\u00b3\u00cc";
        VersionUtil4.listOfString[5] = "\u00c5\u00a1\u00d6Z\u00eb\u00a4\u00a5\u00ebl\u0098G\u00e5\u008bI.\r";
        VersionUtil4.listOfString[12] = "\u00df\u00fc\u0083\u00fd\u00b7G\u0094#";
        VersionUtil4.listOfString[13] = "UH\u00a7\u00e8\u00cd\u00c0eH";
        VersionUtil4.listOfString[15] = "r\u00f3\u00c2\u0083\u008f\u00ed5O";
        VersionUtil4.listOfString[17] = "(~\u0090\u00c4+\u00c2F}";
        VersionUtil4.listOfString[18] = "L_D\u008bWUs ";
        VersionUtil4.listOfString_2[1] = "java/lang/Integer";
        VersionUtil4.listOfString_2[13] = "java/lang/Boolean";
        VersionUtil4.listOfString_2[32] = "java/lang/Void";
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private /* synthetic */ boolean lambda$getTablistPlayers$1(net.minecraft.client.multiplayer.PlayerInfo var1_1) {
        var2_2 = VersionUtil4.longValue ^ 90425403302654L;
        v0 = this;
        this = var1_1 /* !! */ ;
        var1_1 /* !! */  = v0;
        this = this.method_2966().name();
        var4_3 = VoidUtil8.getInt_78();
        v1 = (Boolean)var1_1 /* !! */ .booleanSetting_7.getValue();
        if (var4_3 == 0) {
            if (v1) {
                v1 = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().isFriend((String)this);
                if (var4_3 == 0) {
                    if (v1) {
                        return 3 >> 2;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = (Boolean)var1_1 /* !! */ .booleanSetting_2.getValue();
            }
        }
        if (var4_3 == 0) {
            if (v1) {
                v1 = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().isEnemy((String)this);
                if (var4_3 == 0) {
                    if (v1) {
                        return (boolean)(2 & 5);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var5_4 = Globals.Minecraft;
                var8_5 = var5_4.player;
                v1 = ((Player)var8_5).method_7334().name().equalsIgnoreCase((String)this);
            }
        }
        if (var4_3 == 0) {
            if (!v1) {
                return (boolean)(2 ^ 3);
            }
            v1 = false;
        }
        return v1;
    }

    @Subscribe
    private void setVoidUtil(VoidUtil object) {
        block2: {
            boolean bl;
            block3: {
                int n;
                block1: {
                    long l = longValue ^ 0x55F0509896F3L;
                    n = VoidUtil8.getInt_78();
                    VersionUtil4 versionUtil4 = object2;
                    Object object2 = object;
                    object = versionUtil4;
                    bl = ((EventKeyMapping)object2).getclass_304().equals(Globals.Minecraft.options.keyPlayerList);
                    if (n != 0) break block1;
                    if (!bl) break block2;
                    bl = (Boolean)((VersionUtil4)object).booleanSetting_6.getValue();
                }
                if (n != 0) break block3;
                if (!bl) break block2;
                bl = ((VersionUtil4)object).boolValue;
            }
            if (bl) {
                ((VoidUtil)object2).setBool_11(3 >> 1);
            }
        }
    }

    private static /* synthetic */ Integer lambda$static$0(net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider) {
        long l = longValue ^ 0x64582DB0BC69L;
        return Globals.Minecraft.font.method_1727(Globals.Minecraft.gui.method_1750().method_1918(ServerMetricsSamplersProvider).getString());
    }

    private static IdentifierException calcclass_151_435(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_920(byte[] byArray) {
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

    private static String calcString_921(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57E1;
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
            VersionUtil4.listOfString_1[n2] = VersionUtil4.calcString_920(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1147(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = VersionUtil4.calcString_921(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1307(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1140(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x77D;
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
            VersionUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1141(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = VersionUtil4.calcInt_1140(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1308(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1142(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 20;
            case 2 -> 19;
            case 3 -> 51;
            case 4 -> 30;
            case 5 -> 60;
            case 6 -> 14;
            case 7 -> 6;
            case 8 -> 27;
            case 9 -> 13;
            case 10 -> 15;
            case 11 -> 32;
            case 12 -> 0;
            case 13 -> 5;
            case 14 -> 37;
            case 15 -> 50;
            case 16 -> 2;
            case 17 -> 12;
            case 18 -> 40;
            case 19 -> 49;
            case 20 -> 25;
            case 21 -> 4;
            case 22 -> 24;
            case 23 -> 8;
            case 24 -> 45;
            case 25 -> 48;
            case 26 -> 62;
            case 27 -> 22;
            case 28 -> 43;
            case 29 -> 17;
            case 30 -> 56;
            case 31 -> 44;
            case 32 -> 35;
            case 33 -> 53;
            case 34 -> 28;
            case 35 -> 11;
            case 36 -> 10;
            case 37 -> 29;
            case 38 -> 55;
            case 39 -> 34;
            case 40 -> 31;
            case 41 -> 61;
            case 42 -> 54;
            case 43 -> 23;
            case 44 -> 63;
            case 45 -> 1;
            case 46 -> 52;
            case 47 -> 33;
            case 48 -> 57;
            case 49 -> 38;
            case 50 -> 7;
            case 51 -> 9;
            case 52 -> 36;
            case 53 -> 46;
            case 54 -> 26;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 16;
            case 58 -> 18;
            case 59 -> 3;
            case 60 -> 59;
            case 61 -> 41;
            case 62 -> 39;
            default -> 42;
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
        VersionUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_922() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\n\u001fEW6z\u0016\u0005G\u000b,n\u0006\u0006\f\u001a(f\u0000\u0003VW-b\u0015\u0001\f\u0305";
        objectArray[1] = Integer.TYPE;
        VersionUtil4.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\"sG,w\u001e>iEpm\n.j\u000eai\u0002(oT,d\u001b$/Aaf\u000e>rOpvE.mIgk\u001fcHmk}\u0002#JE{H\n=qIlb";
        objectArray[3] = ";\\7?\u0006,;\\ c\n#!\u0017 }\n6&fp'\\pqZ/p\u00186\n\ns'";
        objectArray[4] = "\u0003~3GDL\u001fd1\u001b^X\u000fgz\nZP\tb GWI\u0005\"1\u001fSW\u0018\u007fz\nZP\tb G_W\u001cy GsO\tb \"S@\u000ec5\u001bR";
        objectArray[5] = ">'dKh/>'s\u0017d $ls\td5#\u001d#T0";
        objectArray[6] = "\u000bnxO\u0003\u0002\u000bno\u0013\u000f\r\u0011%o\r\u000f\u0018\u0016T?QZ";
        objectArray[7] = "B?U\u0004\u001d\u000e^%WX\u0007\u001aN&\u001cI\u0000\tHcAO\u001b\u000fD#U\u0004<\u001eY9[D\b";
        objectArray[8] = "aZ\bT\nejU\u0019\u001bkka^\u001dA";
        objectArray[9] = "~kF<|S~kQ`p\\d Q~pIcQ\u0001#!";
        objectArray[10] = "3$u;k1/>wgq%?=<vu-98f;p),:<\u0464";
        objectArray[11] = "0\u000fa\u001eL\\0\u000fvB@S*Dv\\@F-5$\u0005\u0010";
        objectArray[12] = "\u0007%L\b(%\f*]GD&\u0002(_\bh";
        objectArray[13] = Boolean.TYPE;
        VersionUtil4.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "\u0018@yg\u0003Y\u0004Z{;\u0019M\u0014Y0*\u001e^\u0012\u001cm,\u0005X\u001e\\yg3C\u0018^{(\u001f\u007f\u0012Fj \u001fK";
        objectArray[15] = "!G8\u001aT\n=]:FN\u001e-^qWJ\u0016+[+\u001aG\u000f'\u001b\u0018XI\u001d/Y,";
        objectArray[16] = "\u001c'=\u0001\t]\u0000=?]\u0013I\u0010>tL\u0017A\u0016;.\u0001\u0012E\u00039t\u0193";
        objectArray[17] = "6/xH\r1= i\u0007p).'`N";
        objectArray[18] = "@c!\u001eN?@c6BB0Z(6\\B%]Yb\u0004\u0015";
        objectArray[19] = "X5\u0001\u0017O8Q;\u0002^\f6N.\u0004UK5\u0015\u001d\rTG\u0007I5\nPN2";
        objectArray[20] = "\u00124hO!C\u000e.j\u0013;W\u001e-!\u0002?_\u0018({O\u040c";
        objectArray[21] = "\u0006\u000f \u000e\u0006)\u0006\u000f7R\n&\u001cD7L\n3\u001b5b\u0014[";
        objectArray[22] = "!(p!C\u001b? jn!\u00078=";
        objectArray[23] = "\u000e\u001c3_}+\u0010\u0014)\u0010\u00101\b\u0011 ]'7\u000b\u0013";
        objectArray[24] = "IrN\u0003GHWzTL*RNcY\u0010\bILa";
        objectArray[25] = "iR\u0014@\u000ffwZ\u000e\u000fhgfA\u0003UNa";
        objectArray[26] = "B$\u0017[y\u0016^>\u0015\u0007c\u0002N=^\u0016g\nH8\u0004[b\u000e]:^\u02ec";
        objectArray[27] = "cp^$\u001c\u001ah\u007fOk{\u0018}tO @";
        objectArray[28] = "jH@U_pvRB\tEdfQ\t\u0018Bw`\u0014R\u000fDiv\u0014j\u001aYmPNN\u0017^";
        objectArray[29] = "Zy\u000fm&\u007fFc\r1<kV`F ;xP%\u001b& ~\\e\u000fm\u0011d@f;& ~\\e\u000f";
        objectArray[30] = "\u0010Es@\u0004\u0016\u000eMi\u000fL\u0016\u0014GqHE\rTtwDN\n\u0019EqD";
        objectArray[31] = "D5\r\b\u001cCX/\u000fT\u0006WH,DE\u0001DNi\u0019C\u001aBB)\r\b CF%\u000fT=S_3\u0003H\t";
        objectArray[32] = Void.TYPE;
        VersionUtil4.listOfString_2[32] = "java/lang/Void";
        objectArray[33] = "O*$5&PO*3i*_Ua3w*JR\u0010c.~";
        objectArray[34] = "sDvBZfsDa\u001eVii\u000fa\u0000V|n~0Y\u0001>";
        objectArray[35] = "o\u0011*\u0004BYo\u0011=XNVuZ=FNCr+m\u0018\u0016";
        objectArray[36] = "cm]sSLcmJ/_Cy&J1_V~W\u001ao\t";
        objectArray[37] = "\u0018$j0V5\u0004>hlL!\u0014=#}H)\u00128y0M-\u0007:#{R%\u0019\"~0C!\u001a3#Z";
        objectArray[38] = "A:3y7%] 1%-1M#z4)9K& y,=^$z235@<'y\"1C-z\u05d1";
        objectArray[39] = "K\u0002\n\u001ad\u0006W\u0018\bF~\u0012G\u001bCWz\u001aA\u001e\u0019\u001aw\u0003M^\u001eQb\u0007M\u001e\n\u001aU\u001cH\u001f\u001fgs\u0007P\u0019\u0003S";
        objectArray[40] = "et^\u007f\u001aixa\u0006][d`g";
        objectArray[41] = "(i\u001bP&\u00154s\u0019\f<\u0001$pR\u001d8\t\"u\bP=\r7wR\u0118";
        objectArray[42] = "o|vJh+o|a\u0016d$u7a\bd1rF7V0r";
        objectArray[43] = "?\u000fm\u0002>\f?\u000fz^2\u0003%Dz@2\u0016\"5+\u0019kV";
        objectArray[44] = "$8A\u0011A\u0012:0[^\t\u0012 :C\u0019\u0000\t`\u001fB\u001e\f\u0013'6Y";
        objectArray[45] = "s;\u001d\u0001\u00145Z\u0002\u0001\u001b\u0016i@\u0016\u0011\u0018]xG\u0005\u0017]\u0000~\\\u0003\u001b\u001d\u00145{\u0012\u0006\u0007\u001auOL";
        objectArray[46] = "D\u0019Wm\u000e\u000bX\u0003U1\u0014\u001fH\u0000\u001e \u0010\u0017N\u0005Dm\u001d\u000eBEB&\u0012\u001aN\u0019\u001e\u0011\u0019\u0010O\u000eB\u0000\u0013\u0010_\u000eH7";
        objectArray[47] = "(EH_e\u00144_J\u0003\u007f\u0000$\\\u0001\u0012{\b\"Y[_v\u0011.\u0019I\u0014v\u00152EJ_z\u000e#BC\u00149,(SZ\u001dr\"&CJ\u0016x\u0013>";
        objectArray[48] = "X\u001doTN5D\u0007m\bT!T\u0004&\u0019P)R\u0001|T]0^An\u001f]4B\u001dmTQ/S\u001ad\u001f\u0012\rX\u000b}\u0016Y";
        objectArray[49] = "LA\u0001yRJex\u001dcP\u0016\u007fl\r`\u001b\u0007x\u007f\u000b%F\u0001cy\u0007eRJDh\u001a\u007f\\\np6";
        objectArray[50] = "Q,}\u000e\f\fM6\u007fR\u0016\u0018]54C\u0012\u0010[0n\u000e\u0017\u0014N24\u0512";
        objectArray[51] = "\u007f\u00159y\u007f8c\u000f;%e,s\fp4b?uI+#d!cI\b2\u007f>y\b0";
        objectArray[52] = ":HeJ8;0Lh@Y5+e\u007fN42<+oP&l?JkL+%P\u001a4P:0.S`\u0011(T";
        objectArray[53] = "*\u001b\u0001@1r/\u0018A\u0010Oc=YfE+q=%B] i9^\u0001RpkP";
        objectArray[54] = "_}\u0014\fm\u0019\u0010-N3\u03dff\u00120A^h\u0006\u0003+X3o\u001a\u001f8^Mj\u001cS,$";
        objectArray[55] = "\u000bI/\u0015JtHF\u007f\u0017#D q\u0006pY~\u001e])\u000b\u001aqN_";
        objectArray[56] = "z\"bl\tl;ke=`\u025cEpz<\u0002`\u007f~rd\u001a";
        objectArray[57] = "X((R\u0003T\b?a\\3F\t-\u0002]Yt\b=%AU@\u001eA(NCTZx>I\tNe$%PIU\u001b!#\u001c]/";
        objectArray[58] = ")0\t\u00030\u000f4t^\u0011W\u0014\"i\u0019\u0003\u0010\u0004Kp\u0016\u000b:\b+a\r\u0012W\bv`\t\t2\u001527\u001bn";
        objectArray[59] = "+Q\r.b\u0005|W\u000f3\u000f\b\u007fVw%~g(K\u000f+4\u0018)DQ$\u000f";
        objectArray[60] = "7Y\u0010t\u0014(gNYz$<gL?o@.g0\\`\u001d=mS\u001e7I0\n";
        objectArray[61] = "h\u0019Oe7W~\u0015SdTM}\tP`8\u007f)J\n8TBo\n\bh5Fs\u0007A\u0007)Zu\u0018Rg8Alu";
        objectArray[62] = "\u001e$8#aW\u001fk&g\u001f\" \r\u001c\u001f`\u0015\u000ej)/aZ\u0010.";
        objectArray[63] = "-\u000bjriJlBm#\u0000\u04ad\u0012Z(9>Ij\u0003s0p";
        objectArray[64] = "o\u0014\u001a\u00076Xb\u001dH\u0015\u000fJ`\u000f\u001dwrCd\u0010\u0012\u0017cX}}";
        objectArray[65] = "?\u001e\u007f\u0005~\u0016:\u001d?U\u0000\u0013(\\\u001c\u0000a\u000e/G9i1Y:C\"\u0017x\r{QF\u0013>Q)^8\u0016=\u0011y ";
        objectArray[66] = "lu\u0011\u001e\u0015MivQNk\\{7v\u001b\u000fN{\u0011g8kNd.E\u0010\u000b_\u007f7(";
        objectArray[67] = "\u0014\u0010\u0018@<UE\f\u0004[N@C\u0017\u0004D'Lz\u0019\u0004T#*\u0015A\u001fJ*T\\\u0015^XN";
        objectArray[68] = ":-\u0012\u0012Nj7$@\u0000wb()\u0002\u000b\u000bd.D\u0018\u001bF8l;\u0004\u000bIiT";
        objectArray[69] = "\u0011=\u0015go3S6\u001ed\u000e`\u0000+5btn\u000b8ntqpU8\u000fpm}\u001cW";
        objectArray[70] = "@zSnj_\u00013T?\u0003\u022c\u007fzR1zD\u0002sI#~";
        objectArray[71] = "O{B,F\t\u0005#C('\u02494aMzK\tJdN:\u001b";
        objectArray[72] = "jk^B'R+\"Y\u0013N\u0261Uk_\u001d7I(bD\u000f3";
        objectArray[73] = "a`\u000bZm-1wBT]\u0557\\8KW>2\"q\u001f\u0016,V";
        objectArray[74] = "@E^]S9\u0001\fY\f:\u00a1\u007f\u0010F\u0002^*@\u001f\u001c\u0000[";
        objectArray[75] = "&\u0001|R\u001fRgH{\u0003v\u04b6\u0019J=[\u001a]gO>\u001bJ";
        objectArray[76] = "M\u0003W\u001cH?@\n\u0005\u000eq,N\u000fZ\u0012\u001c\u0017MjYQJ<\u001a[\u0002\b\u0018?#[\f\u0013\u00122]\u0012XR\u0000V";
        objectArray[77] = "6\u0017\u000fw|t6T\u0014(D\"kB\u001b}\u0013u;\u0017@\u0011xqpO\u0006+x*5^";
        objectArray[78] = "}X\u0004;\u000eV,D\u0018 |W$\\\u0001?;GM\tM-\u001fM3@\u0019l\r)}X\u0004;\u000eV,D\u0018 |";
        objectArray[79] = "4Rx o\u001eoJz'\u0002\u00182Ks8n*`\f(c\u0002\u0011`\\\u007f=l\u0017;Pl_";
        objectArray[80] = "\u0007\u0019\u00104\u001bM\u001bO[#*\u0015\u001cDA*C\u0016fUR)G\u0010\u0006DI0*";
        objectArray[81] = "hV7{X\t)\u001f0*1\u017dWV6$H\u0012*_-6L";
        objectArray[82] = "]N&(dCPGt:]C_K\u0005<9*NU)5?J_N0X2HT\u001fs)>H_\u001eLilUPC2 8\u0014B'";
        objectArray[83] = "\u001cC`q\rYUO3\u007f6\nnDtb\u000eI\u000f@hoG&\u0004Qt%YG\u0000Myl6";
        objectArray[84] = "l\u0013\u007f\nAR-Zx[(\u03faS\u0013~UQI.\u001aeGU";
        objectArray[85] = "];GUEW\u001cr@\u0004,\u0103b;F\nUL\u001f2]\u0018Q";
        objectArray[86] = "8B3Y\u001eL$\u0014xN/\u001e \u000ejETsd\u0015:OH\u0010&BnB/Bh\f`EQ\u000b<Mr!";
        objectArray[87] = "uz\u001c?'yxsN-\u001ekfy2.el\u001bn\u0004*sr{\u007f\u001f3\u001emiv\u001b-~|rov!wzk*\u001f,~(y\u0013";
        objectArray[88] = "Z\u001a\u0011!`T\u0010B\u0010%\u0001\u0220!\u0000\u001ewmT_\u0005\u001d7=";
        objectArray[89] = "H60,b9\u001f;pc[\u039e%5ef*oJbh&e";
        objectArray[90] = "Z'\u001e,](M-Apl~Fq\u001f#;*\u001b'Ewlm\u001cy\u0018~Tz\u0016&D";
        objectArray[91] = "`\u0007\u00017\u0000\u0001a\b_8;\u001b7\u001aZ3W)cZ\u0006h;\u0003(\u0003W6[\u00123\u001a:";
        objectArray[92] = "&\u007fyYVD-l$\u001e0\u001a-q\u001dZJ\u0014&bFLO\nxb'HS\u00071\r";
        objectArray[93] = "8\f\r!\u0019DyE\npp\u02bc\u0007GL(\u001cKyBOhL";
        objectArray[94] = "\u0016\u001d\u0014L_\u001a\nK_[nc0va}*%\u0016\u001d\u0014L_\u001a\nK_[";
        objectArray[95] = "+\u0013C7DIaKB3%\u00c3P\b\u0012iJV.BJhN";
        objectArray[96] = ")#}\"Q^$*/0hM*/p,\u0005~#.\u0017=\nP\u007fuf1\n[~J&c\u0017T#4o7VFG";
        objectArray[97] = "\u0010+aT)\u0003\fy<\u001fFJo.![~\t\u000e*=V7f\u0005;!\u001c)\u0007\u0001',UF";
        objectArray[98] = "\u001e\u000bhPC\u001e\u001a\u00037I/\rA\b<WxZ\u001f_d;D\u0006K\u001a5X\u001f\u001eI\u001d";
        objectArray[99] = "\\+%93\u001bX7(p\\\u0017O)3e';Y2={11_/7\u00016\u0005Il5`2\u0019D%Z0m\u0005U0$y9DGT";
        objectArray[100] = "Te1Y6#R>=JT+Q?75>2Gb5T:.J+Z";
        objectArray[101] = "C\fT:Qo\f\\\u000e\u0005\u01e6\u0010\u000eA\u0001hTp\u001fZ\u0018\u0005";
        objectArray[102] = "kR\u001cr~8wB\u0013#F!f[QI{!2EJ*9vfH-";
        objectArray[103] = "5e`\t\u0001]t,gXh\u0204\neaV\u0011FwlzD\u0015";
        objectArray[104] = "7+\"O&;u )LGb&=9Q+Pq~g\u0007y\u00076z<Uv?!pc\tG{!: W{9*1#6";
        objectArray[105] = "w#@@P\\ku\u000bWa-LS=~-8\u0016sA\b\u0019R)o\u0017C\u000e";
        objectArray[106] = ".\u0016R\u0017\\R3R\u0005\u0005;V*Wa\u0013_J!+B\b^Z.KS\u0013G7";
        objectArray[107] = "\u000e~,,y\"\u0005mqk\u001fv\u0005ps4sDT7/l'\u0013\u0002slkpr\u0006oa\"\u001fo\u0002wj2#-\t|iS";
        objectArray[108] = "8GxaA:y\u000e\u007f0(\u026b\u0007Gy>Q!zNb,U";
        objectArray[109] = "\u0003\u0016*Q*\u000fB\u001c+]U\u0017\u001e\u0016(G)\u0000\t\"$@)\f\u0015\u00162<$\u0003\u0003\u0002v\u00052\u0004I\u0018IY)\u001d\t\u00037\\/Q\u001dy";
        objectArray[110] = "')\bmJ\n\u007f-\u000be7\u001b!$V\u007f7\r7(^eW\u001c,13zE\u0015(/Sk^\fE0AbZ\u0012%!Z{7\r7(^eW\u001c,13";
        objectArray[111] = "Nv5t>V\u000f?2%W\u0095qv{;4C\u000f?/z&";
        objectArray[112] = "+\fo\"\u0017p7\u001c`s/o\"\u000e\u0018t_sKDofLk5\r;'^\u000f";
        objectArray[113] = "\u0015J&\u0016(\u000fT\u0003!GA\u020f*\u0001g\u001f-\u0000T\u0004d_}";
        objectArray[114] = "\u0002\u0004>f8P\b\u00003lY^\u0013*8n<Nh\r!|aP\t\t=q(?YV!`=A\u0010\u0002`rY";
        objectArray[115] = "vE\u0017HH{rMHQ$h)FCOs?w\u0014\u001d#\\j7ID\\Jf+H";
        objectArray[116] = "o\u001d\u000f\u0003n%.\u001b\u0004\n_69Yv\u0007.Y)WP\u0007=98LIj";
        objectArray[117] = "\u001a/T2~hY \u00040\u0017~\u0019#R3l\u0013]8\u00029pp\u001foV4\u0017\"Q!X3ik\u0005`JW";
        objectArray[118] = "\u0018n\ba~\u0010\u0001>[!\u0018H\u0013/W:tzGb\u000em\u0018@\u000fn\u000be&M\u000f9\u000b]~_A,QluL\u001ck7";
        objectArray[119] = "u\nDUD*q\u000fU[.\u0121\rD\u001aOMvs\rN\u000e_\u0012h\t[JTlm\u000f\u0017^.";
        objectArray[120] = "6l\u0015\u0000\u0002D!fJ\\3\u0019&+\u0010\u0004_+piIX\u0002|6%\u0015\u000eQ\u001c'>\fcNG.4A[YMqhp";
        objectArray[121] = "xl3\n\nM9%4[c\u024eG>+Z\u0001A}0#\u0002\u0019";
        objectArray[122] = "i~@k\u0013\u001f.(\u0014vo\u0103\u0010/\u0018l\u000f\u0004*/C)\u001e}";
        objectArray[123] = "@\u001f@*\bJ\u0001VG{a\u0159\u007fT\u0001#\rE\u0001Q\u0002c]";
        objectArray[124] = "[+\u007ff;w_# \u007fWd\u0004(+a\u00003Z}r\r0v\u0019~+sk{\u0018|";
        objectArray[125] = "\\Ry%\u007f6\u0013\u0002#\u001a\u04d5I\u0011\u001f,wz)\u0000\u00045\u001a";
        objectArray[126] = "-\u0014e\u001f\u0006[4Qm\u0019ef\u0018tX1! -\u0014e\u001f\u0006[4Qm\u0019";
        objectArray[127] = "\u007f\u00108\u0005zr>\u00163\fKa)TK\u00077o#N\u0002\u00119k)Jb\u0000\"rD";
        objectArray[128] = "-\u0011\u0004\u0006#R \u0018V\u0014\u001aR/\u0014nK|\u0002-\u001f\r\t+V x_GeX'\u0006\u0016\u0013$JC";
        objectArray[129] = "_\u0004K0{`\u001c\u000b\u001b2\u0012De4x\u0018\u0012aT\u001aA<i\"[JC";
        objectArray[130] = "/U\u0006\bHgn\u001c\u0001Y!\u059b\u0010\u0004DC\u001fdh]\u001fJQ";
        objectArray[131] = "!m\u0004>\"z`$\u0003oK\u017c\u001em\u0005a2acd\u001es6";
        objectArray[132] = "!)VRDD%!\tK(W~*\u0002U\u007f\u0000!v^9\u0014\u0001o!^\u0001\u0014Bt~";
        objectArray[133] = "\u000fY\u0014x\u000by\u000bE\u00191du\u001c[\u0002$\u001f\u0018X@R.\u0003{\u001a\u0017\u0006#d)TY\b$\u001a`\u0000\u0018\u001a@";
        objectArray[134] = "6*9K\b0wc>\u001aa(\t+\u007f\u0001\u000f=0y7E\rA9\"<\u0015\u001dxkjx\u0017a";
        objectArray[135] = "\u0013\n=mW\fRC:<>\u039a,_%2Z\u001f\u0013P\u007f0_";
        objectArray[136] = "\u001a6)s\u0001\u000bA;(qe\u0010\u001065/\t\"Duhpe\u0013@ui.X\n\u0010&)H";
        objectArray[137] = "8\u001aJB\u0001daAC\fsw?BI\u0015\t}>H1\u0001\f{bV@GH|''QA\b\"*_\b\u001a\u0001lX";
        objectArray[138] = "d,,\u000bz$wb \n\u00148fS`\t$6a.d\u0001{/";
        objectArray[139] = "\u0012`U\u00153\u001eEm\u0015Z\n\u04af\u007fd\r\u0004o\u0010\u0010n\t\teq";
        objectArray[140] = "K&\u001eOALF&IOy\u0017K+C\u0014\u0015%\u001cf\u001dMy\u001e\u0019<O\u0011\u0017\u0018B0\\s";
        objectArray[141] = "\u0014)gdi_U``5\u0000P+')+0GZf`,a";
        Object[] objectArray2 = objectArray;
        objectArray[142] = "C:\u0018T\u0018jN3JF!xJ)\u000e$A>Vm\u0000\\\u0018e_#rA]sW)\fD[?CS";
    }

    private static Class calcClass_824(long l, long l2) {
        Class<?> clazz = null;
        int n = VersionUtil4.calcInt_1142(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VersionUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2472(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2473(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2474(long l, long l2) {
        int n = VersionUtil4.calcInt_1142(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = VersionUtil4.calcClass_824(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VersionUtil4.calcClass_824(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VersionUtil4.calcField_2472(clazz3, string2, clazz2)) != null) {
                    VersionUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VersionUtil4.calcField_2473(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VersionUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VersionUtil4.calcClass_824(572797813398428L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2472(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2473(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2474(long l, long l2) {
        int n = VersionUtil4.calcInt_1142(l, l2);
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
                clazz3 = VersionUtil4.calcClass_824(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VersionUtil4.calcClass_824(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VersionUtil4.calcMethod_2472(clazz, string, clazz2, n2, classArray2)) != null) {
                        VersionUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VersionUtil4.calcClass_824(572797813398428L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VersionUtil4.calcMethod_2473(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VersionUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VersionUtil4.calcClass_824(572797813398428L, 0L);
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

    private static MethodHandle calcMethodHandle_824(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == 'd' || c == '\u00f3' || c == 'q') {
                field = VersionUtil4.calcField_2474(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VersionUtil4.calcMethod_2474(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1148(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VersionUtil4.calcMethodHandle_824(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1309(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VersionUtil4.class, "calcObject_1147", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(VersionUtil4.class, "calcInt_1141", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(VersionUtil4.class, "calcObject_1148", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

