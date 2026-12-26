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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.Mode210;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.client.impl.events.game.EventKeyMapping;
import org.rusherhack.client.impl.events.game.VoidUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil13
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    public static final List<KeyMapping> CONST_1740;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final Timer timer;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final NumberSetting<Float> numberSetting;
    private final Timer timer_1;
    private static final Timer CONST_1749;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_8;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_813;
    private static /* synthetic */ CallSite siteCS_814;

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x198E71922876L;
        long cfr_ignored_0 = 0x57AAF66BF32FAE7FL ^ l;
        String string = "\u0011Z\u0014zqj";
        Object[] objectArray = new Object[3 & 5];
        CipherUtil13 cipherUtil13 = this;
        Timer timer = cipherUtil13.timer;
        objectArray[3 ^ 3] = timer.getTime();
        Object[] objectArray2 = objectArray;
        String string2 = "%s SEC";
        return String.format(string2, objectArray2);
    }

    @Subscribe
    private void setVoidUtil(VoidUtil object) {
        block11: {
            boolean bl;
            block9: {
                block10: {
                    int n;
                    block7: {
                        block8: {
                            block6: {
                                block5: {
                                    long l = longValue ^ 0x7F7F4590A39FL;
                                    n = VoidUtil8.getInt_79();
                                    CipherUtil13 cipherUtil13 = object2;
                                    Object object2 = object;
                                    Object object3 = object = cipherUtil13;
                                    BooleanSetting booleanSetting = ((CipherUtil13)object3).booleanSetting_6;
                                    Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                                    bl = bl2;
                                    if (n == 0) break block5;
                                    if (!bl) break block6;
                                    Freecam freecam = Freecam.freecam;
                                    bl = ((ToggleableModule)freecam).isToggled();
                                }
                                if (n == 0) break block7;
                                if (!bl) break block8;
                                Freecam freecam = Freecam.freecam;
                                bl = freecam.isEnabled_1459();
                                if (n == 0) break block7;
                                if (bl) break block8;
                            }
                            return;
                        }
                        Object object4 = object2;
                        Minecraft class_3102 = Globals.Minecraft;
                        Options ReplaceBlockFeature = class_3102.options;
                        bl = ((EventKeyMapping)object4).getclass_304().equals(ReplaceBlockFeature.keyUp);
                    }
                    if (n == 0) break block9;
                    if (bl) break block10;
                    Object object5 = object2;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    Options TriggerCommand = MonsterRoomFeature.options;
                    bl = ((EventKeyMapping)object5).getclass_304().equals(TriggerCommand.keyDown);
                    if (n == 0) break block9;
                    if (bl) break block10;
                    Object object6 = object2;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    Options ReplaceBlockConfiguration = SaveAllCommand.options;
                    bl = ((EventKeyMapping)object6).getclass_304().equals(ReplaceBlockConfiguration.keyLeft);
                    if (n == 0) break block9;
                    if (bl) break block10;
                    Object object7 = object2;
                    Minecraft class_3105 = Globals.Minecraft;
                    Options WeatherCommand = class_3105.options;
                    bl = ((EventKeyMapping)object7).getclass_304().equals(WeatherCommand.keyRight);
                    if (n == 0) break block9;
                    if (bl) break block10;
                    Object object8 = object2;
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    Options WhitelistCommand = SaveOffCommand.options;
                    bl = ((EventKeyMapping)object8).getclass_304().equals(WhitelistCommand.keyJump);
                    if (n == 0) break block9;
                    if (bl) break block10;
                    Object object9 = object2;
                    Minecraft SaveOnCommand = Globals.Minecraft;
                    Options class_3157 = SaveOnCommand.options;
                    bl = ((EventKeyMapping)object9).getclass_304().equals(class_3157.keyShift);
                    if (n == 0) break block9;
                    if (!bl) break block11;
                }
                Object object10 = object2;
                bl = ((VoidUtil)object10).isEnabled_254();
            }
            if (bl) {
                Object object11 = object;
                Timer timer = ((CipherUtil13)object11).timer_1;
                timer.reset();
                Object object12 = object11;
                Timer timer2 = ((CipherUtil13)object12).timer;
                timer2.reset();
            }
        }
    }

    private List<Mode210> getList() {
        block17: {
            boolean bl;
            int n;
            block16: {
                long l = longValue ^ 0x6C05D2C1DAFEL;
                CipherUtil13 cipherUtil13 = arrayList;
                ArrayList arrayList = new ArrayList();
                n = VoidUtil8.getInt_78();
                CipherUtil13 cipherUtil132 = cipherUtil13;
                BooleanSetting booleanSetting = cipherUtil132.booleanSetting_2;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
                if (n == 0) {
                    if (bl) {
                        Mode210 mode210 = Mode210.JUMP;
                        ArrayList arrayList2 = arrayList;
                        ((List)arrayList2).add(mode210);
                    }
                    CipherUtil13 cipherUtil133 = cipherUtil13;
                    BooleanSetting booleanSetting2 = cipherUtil133.booleanSetting_8;
                    Boolean bl3 = (Boolean)((Setting)booleanSetting2).getValue();
                    bl = bl3;
                }
                if (n == 0) {
                    if (bl) {
                        Mode210 mode210 = Mode210.SWING;
                        ArrayList arrayList3 = arrayList;
                        ((List)arrayList3).add(mode210);
                    }
                    CipherUtil13 cipherUtil134 = cipherUtil13;
                    BooleanSetting booleanSetting3 = cipherUtil134.booleanSetting_3;
                    Boolean bl4 = (Boolean)((Setting)booleanSetting3).getValue();
                    bl = bl4;
                }
                if (n == 0) {
                    if (bl) {
                        Mode210 mode210 = Mode210.ROTATE;
                        ArrayList arrayList4 = arrayList;
                        ((List)arrayList4).add(mode210);
                    }
                    CipherUtil13 cipherUtil135 = cipherUtil13;
                    BooleanSetting booleanSetting4 = cipherUtil135.booleanSetting_1;
                    Boolean bl5 = (Boolean)((Setting)booleanSetting4).getValue();
                    bl = bl5;
                }
                if (n == 0) {
                    if (bl) {
                        Mode210 mode210 = Mode210.SNEAK;
                        ArrayList arrayList5 = arrayList;
                        ((List)arrayList5).add(mode210);
                    }
                    CipherUtil13 cipherUtil136 = cipherUtil13;
                    BooleanSetting booleanSetting5 = cipherUtil136.booleanSetting;
                    Boolean bl6 = (Boolean)((Setting)booleanSetting5).getValue();
                    bl = bl6;
                }
                if (n == 0) {
                    if (bl) {
                        Mode210 mode210 = Mode210.MOVE;
                        ArrayList arrayList6 = arrayList;
                        ((List)arrayList6).add(mode210);
                    }
                    CipherUtil13 cipherUtil137 = cipherUtil13;
                    BooleanSetting booleanSetting6 = cipherUtil137.booleanSetting_5;
                    Boolean bl7 = (Boolean)((Setting)booleanSetting6).getValue();
                    bl = bl7;
                }
                if (n == 0) {
                    if (bl) {
                        Mode210 mode210 = Mode210.STATS;
                        ArrayList arrayList7 = arrayList;
                        ((List)arrayList7).add(mode210);
                    }
                    bl = JsonConfigurationUtil.CONST_4222;
                }
                if (n != 0) break block16;
                if (!bl) break block17;
                CipherUtil13 cipherUtil138 = cipherUtil13;
                BooleanSetting booleanSetting7 = cipherUtil138.booleanSetting_4;
                Boolean bl8 = (Boolean)((Setting)booleanSetting7).getValue();
                bl = bl8;
            }
            if (n == 0 && bl) {
                Mode210 mode210 = Mode210.BARITONE;
                ArrayList arrayList = arrayList;
                bl = ((List)arrayList).add(mode210);
            }
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CipherUtil13.longValue = VectorUtil.calcUtil3_2(-5636401637270293217L, -4933030108306758443L, MethodHandles.lookup().lookupClass()).calcLong_10(150530519415827L);
                        var20 = CipherUtil13.longValue ^ 105511017853879L;
                        CipherUtil13.listOfObject = new Object[115];
                        CipherUtil13.listOfString_2 = new String[115];
                        CipherUtil13.doVoid_521();
                        CipherUtil13.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[14];
                        var16_4 = 0;
                        var15_5 = "\u001c\u0082q\u001c\u0012\u0085(\frC\u00fe=\u00b0\u00bbF\u0085O!eK6k\u0014\u00ad%\u00ec\u00c9\u00ffX5\u0007\u009d\u0010\u008a\u0092\u001az3\u00b58\u00e6\u00ad\n\u0084\u001a\u0015\u00a8w\n\u0018\u0000l\u00aan\u0095aG\u0099\u009b@ol|\u00a3\u00ff\n\u00c9]\u0011\u00cf\u00c0>f\u00b10\u00a3V\u00f3\u0095\u001f\u00fe\u00e9\u0015\u00ba\u001f\u00ff\u009d@\u00a9\r\u00c3t=\u00b7\u00ce\u00c2\u00d0\u00abL\u0094\u001e\u00af\u00be\u009c\nSY\u00de\u00ab;\u009fb\u00cf\u00da\u0098\u0081>hd,\u00b3\u00f5=\u0010\u00a9\u00b3\u00a2J(\u0089%\u00cbL\u00b4\u00e5\u00cac\u0005\u00e5|\u0010{\u00ca\u0000\u001aSb:8\u00ad\u0090\u00c1,/\u00d4H\u00d6 \u009e\u00ad\u0087\u008dS*\u00ea\u008f\u00b9\u0000/\u0016p\u0019\u00b3\u00a9\u0080x\u008fW\u00f4BT\u00af\u0093\u00f6]W\u00d3\u00df\u00f0\u00a5\u00106\r\u00eb\u00d1\u009c\u00eb\u00ac\u00e4z\u0018\u00fa\u00afBc\u0089a\u0010z#\u00bf\u00aa\u0082\u009b\u0005\u0013\u00c2\u0019\u0096\u00d0\u0085\u00bc\u00ad\u00c7\u0010\u00aai[\u007f0sn'\u00f8j^\u00e2\u00b4]\u001f\u00ad\u0010\u00fc\u0094\n\u0080X0\u008e\u008aa\u00c4b\u009e\u00a29\u00c60\u0010\u0015\u00ceM\u00e6\u001a\u0001W`\u00a6\u00fb\u0015\u00cc\u00d8\u001aP\u001d";
                        var17_6 = "\u001c\u0082q\u001c\u0012\u0085(\frC\u00fe=\u00b0\u00bbF\u0085O!eK6k\u0014\u00ad%\u00ec\u00c9\u00ffX5\u0007\u009d\u0010\u008a\u0092\u001az3\u00b58\u00e6\u00ad\n\u0084\u001a\u0015\u00a8w\n\u0018\u0000l\u00aan\u0095aG\u0099\u009b@ol|\u00a3\u00ff\n\u00c9]\u0011\u00cf\u00c0>f\u00b10\u00a3V\u00f3\u0095\u001f\u00fe\u00e9\u0015\u00ba\u001f\u00ff\u009d@\u00a9\r\u00c3t=\u00b7\u00ce\u00c2\u00d0\u00abL\u0094\u001e\u00af\u00be\u009c\nSY\u00de\u00ab;\u009fb\u00cf\u00da\u0098\u0081>hd,\u00b3\u00f5=\u0010\u00a9\u00b3\u00a2J(\u0089%\u00cbL\u00b4\u00e5\u00cac\u0005\u00e5|\u0010{\u00ca\u0000\u001aSb:8\u00ad\u0090\u00c1,/\u00d4H\u00d6 \u009e\u00ad\u0087\u008dS*\u00ea\u008f\u00b9\u0000/\u0016p\u0019\u00b3\u00a9\u0080x\u008fW\u00f4BT\u00af\u0093\u00f6]W\u00d3\u00df\u00f0\u00a5\u00106\r\u00eb\u00d1\u009c\u00eb\u00ac\u00e4z\u0018\u00fa\u00afBc\u0089a\u0010z#\u00bf\u00aa\u0082\u009b\u0005\u0013\u00c2\u0019\u0096\u00d0\u0085\u00bc\u00ad\u00c7\u0010\u00aai[\u007f0sn'\u00f8j^\u00e2\u00b4]\u001f\u00ad\u0010\u00fc\u0094\n\u0080X0\u008e\u008aa\u00c4b\u009e\u00a29\u00c60\u0010\u0015\u00ceM\u00e6\u001a\u0001W`\u00a6\u00fb\u0015\u00cc\u00d8\u001aP\u001d".length();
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
                            var18_3[var16_4++] = CipherUtil13.calcString_401(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ca\u0019\u00049\u00e3\u00fb(\u00fdN7\u00fe\u00b9\u00db\u00e2\u00feH\u0010\u00f8\u001f'd\u00ce#>\u00e7\u00e4hO\u00a3\u00bd\u00ef\u00b1\u00f4";
                            var17_6 = "\u00ca\u0019\u00049\u00e3\u00fb(\u00fdN7\u00fe\u00b9\u00db\u00e2\u00feH\u0010\u00f8\u001f'd\u00ce#>\u00e7\u00e4hO\u00a3\u00bd\u00ef\u00b1\u00f4".length();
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
                            var18_3[var16_4++] = CipherUtil13.calcString_401(var19_9).intern();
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
                CipherUtil13.listOfString = var18_3;
                CipherUtil13.listOfString_1 = new String[14];
                CipherUtil13.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "|\u00e6\u00d4\u00e7\u00c6\u00dc\u00e5\u009d\u00d9&Y\u008d\u00f8\u001ed\u0005";
                var5_15 = "|\u00e6\u00d4\u00e7\u00c6\u00dc\u00e5\u009d\u00d9&Y\u008d\u00f8\u001ed\u0005".length();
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
                    var4_14 = "\u00fca~\u0001Hl\u00e6\u00e2W\u00ac\u0087\u00c28\u00a7\rk";
                    var5_15 = "\u00fca~\u0001Hl\u00e6\u00e2W\u00ac\u0087\u00c28\u00a7\rk".length();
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
        CipherUtil13.listOfLong = var6_12;
        CipherUtil13.listOfInteger = new Integer[4];
        CipherUtil13.CONST_1749 = new Timer();
        v15 = new KeyMapping[4];
        var22_20 = Globals.Minecraft;
        var25_21 = var22_20.options;
        v15[2 & 5] = var25_21.keyUp;
        var28_22 = Globals.Minecraft;
        var31_23 = var28_22.options;
        v15[2 ^ 3] = var31_23.keyDown;
        var34_24 = Globals.Minecraft;
        var37_25 = var34_24.options;
        v15[2] = var37_25.keyLeft;
        var40_26 = Globals.Minecraft;
        var43_27 = var40_26.options;
        v15[3] = var43_27.keyRight;
        var46_28 = v15;
        CipherUtil13.CONST_1740 = Arrays.asList((Object[])var46_28);
        CipherUtil13.listOfString[6] = "\u0094\u0089\u0099\u0097.Q\u00d483\u0084\u00a9\u009a\u0094\u00e4E\u00ba";
        CipherUtil13.listOfString[7] = "\u00a6\u00ca\u00ed\u0093=\u00e4V^";
        CipherUtil13.listOfString[9] = "\u00a7+\u00f5_\u00c3\u00ea\u009d\u00e9";
        CipherUtil13.listOfString_2[4] = "java/lang/Long";
        CipherUtil13.listOfString_2[10] = "java/lang/Boolean";
        CipherUtil13.listOfString_2[15] = "java/lang/Integer";
        CipherUtil13.listOfString_2[21] = "java/lang/Double";
        CipherUtil13.listOfString_2[22] = "java/lang/Void";
        CipherUtil13.listOfString_2[26] = "java/lang/Float";
    }

    @Override
    public void onDisable() {
        block1: {
            long l = longValue ^ 0x3E326458CE44L;
            if (!JsonConfigurationUtil.CONST_4222) break block1;
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.level != null) {
                CipherUtil13.plainSite_813(-4160822545139455454L, l);
            }
        }
    }

    @Override
    public void onEnable() {
        block1: {
            long l = longValue ^ 0x119E9A7BCB65L;
            CipherUtil13 cipherUtil13 = this;
            Timer timer = cipherUtil13.timer;
            timer.reset();
            Timer timer2 = CONST_1749;
            timer2.reset();
            if (!JsonConfigurationUtil.CONST_4222) break block1;
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.level != null) {
                CipherUtil13.plainSite_814(-4365488972158270756L, l);
            }
        }
    }

    public CipherUtil13() {
        block3: {
            Setting[] settingArray;
            CipherUtil13 cipherUtil13;
            block2: {
                long l = longValue ^ 0x1B3118C61A15L;
                int n = VoidUtil8.getInt_78();
                CipherUtil13 cipherUtil132 = this;
                long cfr_ignored_0 = 0x22AC31FCD6969910L ^ l;
                long cfr_ignored_1 = 0x7A2D1AA8EB418649L ^ l;
                super("AntiAFK", "Do things to prevent afk kick", ModuleCategory.MISC);
                CipherUtil13 cipherUtil133 = this;
                long cfr_ignored_2 = 0x6A5BD11FF35E602FL ^ l;
                String string = "bzJ~_";
                cipherUtil132.numberSetting_1 = new NumberSetting<Float>("Delay", Float.valueOf(20.0f), Float.valueOf(1.0f), Float.valueOf(60.0f));
                CipherUtil13 cipherUtil134 = this;
                long cfr_ignored_3 = 0x8BA17975ACBB898L ^ l;
                String string2 = "rFW\\GLPj\\LWB";
                cipherUtil133.booleanSetting_7 = new BooleanSetting("FocusedCheck", 3 >> 2);
                CipherUtil13 cipherUtil135 = this;
                long cfr_ignored_4 = 0xFF4D0AC71A58A86L ^ l;
                String string3 = "g|RvPvRfewC|M";
                cipherUtil132.booleanSetting_6 = new BooleanSetting("ActivityCheck", (3 & 4) != 0);
                CipherUtil13 cipherUtil136 = this;
                long cfr_ignored_5 = 0x29EEED6D747AD5FEL ^ l;
                String string4 = "mQEUP";
                cipherUtil132.numberSetting = new NumberSetting<Float>("Delay", Float.valueOf(10.0f), Float.valueOf(1.0f), Float.valueOf(60.0f));
                CipherUtil13 cipherUtil137 = this;
                long cfr_ignored_6 = 0x7DA70C96328081DCL ^ l;
                String string5 = "USrV";
                cipherUtil132.booleanSetting_2 = new BooleanSetting("Jump", (3 & 4) != 0);
                CipherUtil13 cipherUtil138 = this;
                long cfr_ignored_7 = 0x5518C7437475C3A2L ^ l;
                String string6 = "zC@ZN";
                cipherUtil132.booleanSetting_8 = new BooleanSetting("Swing", 5 >> 2);
                CipherUtil13 cipherUtil139 = this;
                long cfr_ignored_8 = 0x3FAC3EE804DD6A16L ^ l;
                String string7 = "MIkGkC";
                cipherUtil132.booleanSetting_3 = new BooleanSetting("Rotate", 5 >> 3);
                CipherUtil13 cipherUtil1310 = this;
                long cfr_ignored_9 = 0x1400E970440E06C9L ^ l;
                String string8 = "zZLUB";
                cipherUtil132.booleanSetting_1 = new BooleanSetting("Sneak", 5 >> 3);
                CipherUtil13 cipherUtil1311 = this;
                long cfr_ignored_10 = 0x2D30BCD1D4E34F6CL ^ l;
                String string9 = "RIiC";
                cipherUtil132.booleanSetting = new BooleanSetting("Move", (3 & 4) != 0);
                CipherUtil13 cipherUtil1312 = this;
                long cfr_ignored_11 = 0x70598A3C589E3282L ^ l;
                String string10 = "\u001bZ@H@Z";
                cipherUtil132.booleanSetting_5 = new BooleanSetting("/stats", 5 >> 3);
                CipherUtil13 cipherUtil1313 = this;
                long cfr_ignored_12 = 0x2B38B6C48BF24D4L ^ l;
                String string11 = "]GmOkIqC";
                cipherUtil132.booleanSetting_4 = new BooleanSetting("Baritone", 3 >> 2);
                CipherUtil13 cipherUtil1314 = this;
                cipherUtil132.timer = new Timer();
                CipherUtil13 cipherUtil1315 = this;
                cipherUtil132.timer_1 = new Timer();
                CipherUtil13 cipherUtil1316 = cipherUtil132;
                Setting[] settingArray2 = new Setting[3 & 5];
                CipherUtil13 cipherUtil1317 = this;
                settingArray2[2 & 5] = cipherUtil1317.numberSetting;
                Setting[] settingArray3 = settingArray2;
                BooleanSetting booleanSetting = cipherUtil1316.booleanSetting_6;
                ((Setting)booleanSetting).addSubSettings(settingArray3);
                int n2 = n;
                cipherUtil13 = this;
                long cfr_ignored_13 = 0x178DA63DD10EF05EL ^ l;
                Setting[] settingArray4 = new Setting[9];
                CipherUtil13 cipherUtil1318 = this;
                settingArray4[3 ^ 3] = cipherUtil1318.numberSetting_1;
                CipherUtil13 cipherUtil1319 = this;
                settingArray4[2 ^ 3] = cipherUtil1319.booleanSetting_7;
                CipherUtil13 cipherUtil1320 = this;
                settingArray4[2] = cipherUtil1320.booleanSetting_6;
                CipherUtil13 cipherUtil1321 = this;
                settingArray4[3] = cipherUtil1321.booleanSetting_2;
                CipherUtil13 cipherUtil1322 = this;
                settingArray4[4] = cipherUtil1322.booleanSetting_8;
                CipherUtil13 cipherUtil1323 = this;
                settingArray4[5] = cipherUtil1323.booleanSetting_3;
                long cfr_ignored_14 = 0x3DA22BA6AD775724L ^ l;
                CipherUtil13 cipherUtil1324 = this;
                settingArray4[6] = cipherUtil1324.booleanSetting_1;
                long cfr_ignored_15 = 0x583EAC73C3B61FA5L ^ l;
                CipherUtil13 cipherUtil1325 = this;
                settingArray4[7] = cipherUtil1325.booleanSetting;
                settingArray = settingArray4;
                long cfr_ignored_16 = 0x6ECC166C964AE927L ^ l;
                CipherUtil13 cipherUtil1326 = this;
                settingArray4[8] = cipherUtil1326.booleanSetting_5;
                if (n2 != 0) break block2;
                Setting[] settingArray5 = settingArray;
                CipherUtil13 cipherUtil1327 = cipherUtil13;
                ((Module)cipherUtil1327).registerSettings(settingArray5);
                if (!JsonConfigurationUtil.CONST_4222) break block3;
                cipherUtil13 = this;
                Setting[] settingArray6 = new Setting[3 & 5];
                settingArray = settingArray6;
                CipherUtil13 cipherUtil1328 = this;
                settingArray6[3 ^ 3] = cipherUtil1328.booleanSetting_4;
            }
            Setting[] settingArray7 = settingArray;
            CipherUtil13 cipherUtil1329 = cipherUtil13;
            ((Module)cipherUtil1329).registerSettings(settingArray7);
        }
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        Mode210 mode210;
        Object object2;
        Object object3;
        int n;
        block17: {
            double d;
            Timer timer;
            boolean bl;
            block15: {
                block16: {
                    block12: {
                        Object object4;
                        block13: {
                            block14: {
                                block11: {
                                    Object object5;
                                    long l = longValue ^ 0x13794D02AF1AL;
                                    n = VoidUtil8.getInt_78();
                                    CipherUtil13 cipherUtil13 = object3;
                                    object3 = object;
                                    Object object6 = object5 = (object = cipherUtil13);
                                    NumberSetting<Float> numberSetting = ((CipherUtil13)object6).numberSetting_1;
                                    Float f = (Float)((Setting)numberSetting).getValue();
                                    double d2 = f.floatValue() * 1000.0f;
                                    Timer timer2 = ((CipherUtil13)object5).timer;
                                    bl = timer2.passed(d2);
                                    if (n != 0) break block11;
                                    if (!bl) break block12;
                                    Object object7 = object;
                                    BooleanSetting booleanSetting = ((CipherUtil13)object7).booleanSetting_7;
                                    Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                                    bl = bl2;
                                }
                                if (n != 0) break block13;
                                if (!bl) break block14;
                                Minecraft class_3102 = Globals.Minecraft;
                                bl = class_3102.method_1569();
                                if (n != 0) break block13;
                                if (bl) break block12;
                            }
                            Object object8 = object;
                            BooleanSetting booleanSetting = ((CipherUtil13)object8).booleanSetting_6;
                            Boolean bl3 = (Boolean)((Setting)booleanSetting).getValue();
                            bl = bl3;
                        }
                        if (n != 0) break block15;
                        if (!bl) break block16;
                        Object object9 = object4 = object;
                        NumberSetting<Float> numberSetting = ((CipherUtil13)object9).numberSetting;
                        Float f = (Float)((Setting)numberSetting).getValue();
                        double d3 = f.floatValue() * 1000.0f;
                        Timer timer3 = ((CipherUtil13)object4).timer_1;
                        bl = timer3.passed(d3);
                        if (n != 0) break block15;
                        if (bl) break block16;
                    }
                    return;
                }
                object2 = object;
                if (n != 0) break block17;
                Object object10 = object2;
                BooleanSetting booleanSetting = ((CipherUtil13)object10).booleanSetting;
                Boolean bl4 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl4;
            }
            if (bl && (timer = CONST_1749).passed(d = 5000.0)) {
                Object object11;
                List<KeyMapping> list = CONST_1740;
                object3 = list.iterator();
                while (((Iterator)(object11 = object3)).hasNext()) {
                    Object object12 = object3;
                    Object object4 = (KeyMapping)((Iterator)object12).next();
                    if (n == 0) {
                        KeyMapping class_3042 = object4;
                        if (!class_3042.method_1434()) continue;
                        object4 = mode210;
                    }
                    boolean bl5 = 3 ^ 3;
                    Object object14 = object4;
                    object14.method_23481(bl5);
                    if (n == 0) continue;
                }
            }
            object2 = object;
        }
        Object object15 = object2;
        object3 = ((CipherUtil13)object15).getList();
        Object object5 = object3;
        if (n == 0) {
            List<Mode210> list = object5;
            if (list.isEmpty()) {
                return;
            }
            Object object17 = object3;
            int n2 = ((List)object17).size();
            Random random = new Random();
            int n3 = random.nextInt(n2);
            List<Mode210> list2 = object3;
            object5 = list2.get(n3);
        }
        Mode210 mode2102 = mode210 = (Mode210)((Object)object5);
        Runnable runnable = mode2102.action;
        runnable.run();
        Object object18 = object;
        Timer timer = ((CipherUtil13)object18).timer;
        timer.reset();
    }

    private static IdentifierException calcclass_151_241(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_401(byte[] byArray) {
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

    private static String calcString_402(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5085;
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
            CipherUtil13.listOfString_1[n2] = CipherUtil13.calcString_401(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_597(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil13.calcString_402(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_664(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_593(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xBFD;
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
            CipherUtil13.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_594(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil13.calcInt_593(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_665(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_595(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 44;
            case 2 -> 25;
            case 3 -> 50;
            case 4 -> 2;
            case 5 -> 33;
            case 6 -> 56;
            case 7 -> 38;
            case 8 -> 46;
            case 9 -> 41;
            case 10 -> 53;
            case 11 -> 40;
            case 12 -> 17;
            case 13 -> 51;
            case 14 -> 58;
            case 15 -> 48;
            case 16 -> 45;
            case 17 -> 52;
            case 18 -> 14;
            case 19 -> 10;
            case 20 -> 62;
            case 21 -> 31;
            case 22 -> 28;
            case 23 -> 47;
            case 24 -> 34;
            case 25 -> 63;
            case 26 -> 32;
            case 27 -> 1;
            case 28 -> 16;
            case 29 -> 61;
            case 30 -> 29;
            case 31 -> 60;
            case 32 -> 21;
            case 33 -> 6;
            case 34 -> 39;
            case 35 -> 27;
            case 36 -> 42;
            case 37 -> 22;
            case 38 -> 36;
            case 39 -> 19;
            case 40 -> 8;
            case 41 -> 20;
            case 42 -> 43;
            case 43 -> 30;
            case 44 -> 54;
            case 45 -> 49;
            case 46 -> 3;
            case 47 -> 57;
            case 48 -> 5;
            case 49 -> 13;
            case 50 -> 59;
            case 51 -> 0;
            case 52 -> 15;
            case 53 -> 37;
            case 54 -> 12;
            case 55 -> 7;
            case 56 -> 4;
            case 57 -> 24;
            case 58 -> 26;
            case 59 -> 11;
            case 60 -> 9;
            case 61 -> 55;
            case 62 -> 35;
            default -> 18;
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
        CipherUtil13.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_521() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "lOs\f[9pUqPA-`V:AE%fS`\f@!sQ:\u01ae";
        objectArray[1] = "\u000e_\\|g5\u0012E^ }!\u0002F\u00151z2\u0004\u0003N&|,\u0012\u0003o;x%\u0013";
        objectArray[2] = "to]-+Lhu_q1Xxv\u0014`5P~sN-8Ir3Ow0Uh3sm)Lo_Oj5]~o";
        objectArray[3] = "{fw\u000bd$pifD\u0019<cno\r";
        objectArray[4] = Long.TYPE;
        CipherUtil13.listOfString_2[4] = "java/lang/Long";
        objectArray[5] = "~ I\"\r#\u000b\u0000B-\u001clj\u000eI&\u00186\u001e";
        objectArray[6] = "wP>J1\u0001|_/\u0005S\u0002sV";
        objectArray[7] = "jMYSS vW[\u000fI4fT\u0010\u001eN'`\u0011M\u0018U!lQYSc:jS[\u001cO\u0006`KJ\u0014O2";
        objectArray[8] = "h\u0010Ov_\u001dv\u0018U9=\u0001q\u0005";
        objectArray[9] = "\u001dJ\u0003\u0013CV\u0016E\u0012\\\"X\u001dN\u0016\u0006";
        objectArray[10] = Boolean.TYPE;
        CipherUtil13.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "8'v3LQ$=toVE4>?~QV2{bxJP>;v3mA#!xsY";
        objectArray[12] = "0N\u007f-u\u00100Nhqy\u001f*\u0005hoy\n-t:6)";
        objectArray[13] = "h!\u007f\u0007\u0007Ht;}[\u001d\\d86J\u0019Tb=l\u0007\u001cPw?6\u02e8";
        objectArray[14] = "d2\u0013P`kx(\u0011\fz\u007fh+Z\u001d~wn.\u0000P{s{,Z\u0302";
        objectArray[15] = Integer.TYPE;
        CipherUtil13.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "C3\u0006m{\u0015H<\u0017\"\u0017\u0016F>\u0015m;";
        objectArray[17] = "a\u001e0:L$}\u00042fV0m\u0007ywR8k\u0002#:\u0461";
        objectArray[18] = "A-16[VA-&jWY[f&tWL\\\u0017v)\u0006";
        objectArray[19] = "\t\u001a\u0001+*\u001f\u0017\u0012\u001bdM\u001e\u0006\t\u0016>k\u0018";
        objectArray[20] = "fsk\u001d\u0014\u001cm|zRh\u0005b||\u001eV\u0015";
        objectArray[21] = Double.TYPE;
        CipherUtil13.listOfString_2[21] = "java/lang/Double";
        objectArray[22] = Void.TYPE;
        CipherUtil13.listOfString_2[22] = "java/lang/Void";
        objectArray[23] = "A~O\u000e\f7]dMR\u0016#Mg\u0006C\u00110K\"[E\n6GbO\u000e07CnMR-'ZxAN\u0019";
        objectArray[24] = "jB^VN&jBI\nB)p\tI\u0014B<wx\u0019H\u0017";
        objectArray[25] = "is\u0011EsLb|\u0000\n\u001bLls\u0013";
        objectArray[26] = Float.TYPE;
        CipherUtil13.listOfString_2[26] = "java/lang/Float";
        objectArray[27] = "RS-\u0015J~NI/IPj^JdXTbXO>\u0015Y{T\u000f\rWWi\\M9";
        objectArray[28] = "\u000b*2_\u0013B\u0015\"(\u0010oV\u000f/+S";
        objectArray[29] = "\f\u0013\u00191\u0012*\f\u0013\u000em\u001e%\u0016X\u000es\u001e0\u0011)[,G";
        objectArray[30] = "\u0017\u001dd'\u001ad\u000b\u0007f{\u0000p\u001b\u0004-j\u0004x\u001d\u0001w'\u0001|\b\u0003-\u016b";
        objectArray[31] = ";P\u0001+{*;P\u0016ww%!\u001b\u0016iw0&jF4#";
        objectArray[32] = "A9\u0010eb\u0014_1\n*\r\u0013Y9\u001fw";
        objectArray[33] = "(T\u001c9{\f]t\u00176jC<z\u001c=n\u0019H";
        objectArray[34] = "-um(\u0010\u0016\u0004Lq2\u0012J\u001eXa1Y[\u0019Kgt\u0004]\u0002Mk4\u0010\u0016%\\v.\u001eV\u0011\u0002";
        objectArray[35] = ":zN<Y\u0002&`L`C\u00166c\u0007qG\u001e0f]<J\u0007<&OwJ\u0003 zL<F\u00181}Ew\u0005::l\\~N44|LuD\u0005,";
        objectArray[36] = "d\u0010~x/Ix\n|$5]h\t751Un\fmx4Q{\u000e7\u03ff";
        objectArray[37] = "\u0014Yr(q_\bCptkK\u0018@;eoC\u001eEa(bZ\u0012\u0005scb^\u000eYp(nE\u001f^yc-g\u0014O`jf";
        objectArray[38] = "AP/\u000e<bhi3\u0014>>r}#\u0017u/un%R()nh)\u0012<bIy4\b2\"}'";
        objectArray[39] = "\u000f@hy\u0003\u0001\u0013Zj%\u0019\u0015\u0003Y!4\u001d\u001d\u0005\\{y\u0018\u0019\u0010^!\u02cb";
        objectArray[40] = "x`S\u0001J=dzQ]P)ty\u001aLT!r|@\u0001Q%g~\u001aJN-yfG\u0001_)zw\u001a\u05a9";
        objectArray[41] = "\u0007Qb!nI\u001bK`}t]\u000bH+lpU\rMq!uQ\u0018O+jjY\u0006Wv!{]\u0005F+K";
        objectArray[42] = "j\u001a6&NPv\u00004zTDf\u0003\u007fkPL`\u0006%&]UlF7m]Qp\u001a4&QJa\u001d=m\u0012qj\u000f6dYDg\u00044ESAp\u00044";
        objectArray[43] = ",\r'\u0014h}x\u0017=Q\nv\u007f\u0019\u0004\u0017`D~\t#\u000blphu&\u000ex&r\u00074\np|\u0013\u001b=\u000ez~r\u0007.Ux\u001f";
        objectArray[44] = "\u000bv\u0011\u000e\u0010B\u00006\u0010\u0019.G\rr\u0014\u000eBuY3JX.\u001d\naO\u001bS\u0019\u001cuJi";
        objectArray[45] = "5Amk\u000fqa[w.m|gEK|\tng9+%\u001dos\u0005/*\u0004}\n";
        objectArray[46] = "G \u0012[\u0001|\n/\u0017H|^0\r:b|4\u0016!\t\\\u0005y\u0019$\u001a";
        objectArray[47] = "n]IW \u001clCBK^dHan%9FeH[\u0018;XnT";
        objectArray[48] = "J?#8?\u0003U&qU\u02512\u00181copM\u001ahz,";
        objectArray[49] = "rz\u0002vT\np#\u001b5i\u000e.o\u0011L\u0000\n0dB7\u0016\u0011\u007f||";
        objectArray[50] = "xmz\u0003\u0004j5b\u007f\u0010yz\"qz\u001e\u001f\u0013$3v\u0014\u0012z,| \u0010";
        objectArray[51] = "9Af>5*&X4S\u017e\u001bk\u0014fc6+iR8?";
        objectArray[52] = "AI\u0014n\rd\u001a\u0010Kzj \u0011\u000e\r|\u0006X\u0015\u0011O)S&\n\u0018\f.jg\u0012\u001aMc\u0017c\u0004\u000eH\u0011";
        objectArray[53] = "v\u0007Wk8o}GV|\u0006a|\u0012V`Q6#O\r\feb,@_79b$\u0005";
        objectArray[54] = "\u0019Yy\tKL\u0019W{L\"\u001c\u0014\\`\\K\u0010-R`LOvLQk\nP\u000bHG\u007f\u000f\"";
        objectArray[55] = "!8#st1#a:0I/`2' 5)f_1%+?\u007f??+$.\u001c";
        objectArray[56] = "zi\u001c\fs0epNa\u0469\u0001zn@\u001bjfq}H\u0011";
        objectArray[57] = "'*\u007fn\u000f1-.c,r\u00be]xu\u007fI> |ckLL";
        objectArray[58] = "Q+\u0012)z0_!\u0011{@?T%N+\u0017h\u0004p\u0011G/+G.L%?iR8";
        objectArray[59] = "8{~@KV'b,-\u0297gn.\"R^[5w}F";
        objectArray[60] = "\u0015^,0J;\u001fZ0r7\u053eoI!.I;\u0012C%2\u000b";
        objectArray[61] = "\u0017\u0019%_\u0000\r\u0007[0If\n\u0015\u001f7^\n8A_l\u0005fP\u0012\flK\u001bT\u0004\u0018i9";
        objectArray[62] = "2O\u0007xkb2A\u0005=\u0002&1I\u0007-E6X\u0012\u0010/9*%\u0016\u0006;<X2O\u0007xkb2A\u0005=\u0002";
        objectArray[63] = "wx_,`~:wZ?\u001d]\u0001Dw\nP\u0007wx_,`~:wZ?";
        objectArray[64] = "\u0018#=\u0019\f'\u001az$Z17H8CJN'\\z8\\UhDD}\u0013A$\\xy\u001cX6%";
        objectArray[65] = "r#HX\b4,gK^51lX\u0011NIXrmAHH x \u0000S5epbJ\bJg){\t5";
        objectArray[66] = "idCM\u007fJ$kF^\u0002v\u001fZo73S9~_N~\\<m";
        objectArray[67] = "9m1[9L!kf\b@\u0427B66]{\u000e?2 I~|";
        objectArray[68] = "\b\u0005Z-4D\u0017\u001c\b@\u014euZPZp7EX\u0016\u0004,";
        objectArray[69] = ".;HA#~1\"\u001a,\u03e6O|nH\u001c \u007f~(\u0016@";
        objectArray[70] = "A\u001aP\u0019\u0005~\u001e\u0000\b\ff\u0412%\u001eQ\u0002\u0016{D\u0002BY\u0014\u001a";
        objectArray[71] = ")7N\u0013Ug-3VVlnt,ZF\u0010\u0000)7N\u0013Ug-3VVlebgBR\u0014o/&Y/Vabj\u0006HRez/?";
        objectArray[72] = "%/?\u001ek9-`i\u001a\u0000*5wR\u001db48p3\u0001qo:\u0011";
        objectArray[73] = "8\u0013{7O(a\tg(5?<\u0016i:k8<\fmFT?b@y/Oa3K\u0000";
        objectArray[74] = "XE\u0015<\u0001jG\\GQ\u0175[\n\u0010\u0015a\u0002k\bVK=";
        objectArray[75] = "G\u0016g^\u0012(X\u000f53\u0109\u0019\u0015Cg\u0003\u0011)\u0017\u00059_";
        objectArray[76] = "/\u0002iuD:0\u001b;\u0018_\u000bp\u0000-&Xo\u007f\u001b.\u007f6;+\u0011ivR40\u00120\u0018";
        objectArray[77] = "\u0014M\u000e\u0015!\r]\u0004\u0018IA\u001d-\u000e\u0014\t}\bJ\n\u0010\u001181\u0017U\u0004DxV\u0013Q\u001c\u0001A";
        objectArray[78] = "Nk\u001cok/\u001b2\u0006-U\u0192'2\u001bb,|\\$\u0000-4B";
        objectArray[79] = "HKWM\u0013nFEX\\phIWI<N>T[L\u0000J1MI5";
        objectArray[80] = "{He9\b|dQ7T\u03eeM)\u001ded\u000b}+[;8";
        objectArray[81] = "h5[E\u000b|%:^Vv^\u0006\u0014|pv494@B\u000fy61S";
        objectArray[82] = "i\u0010CO*fkIZ\f\u0017x/:X\rkhTHW\u001a,k)LA\u000e)\u0019";
        objectArray[83] = "\u0001\bV^e1\u001e\u0011\u00043\u00d4\u0000S]V\u0003f0Q\u001b\b_";
        objectArray[84] = "`\u0017T ?5\u007f\u000e\u0006M\u041d\u00042BT}<40\u0004\n!";
        objectArray[85] = "5Hd\u0015\u007f6;BgGE90F8\u0017\u0012na\u0017m{*-#M:\u0019:o6[";
        objectArray[86] = ",mCWs&;yRO\u0016:9dOVj-.PCQj!2dU-o$&2O_} .h.Ct$$jO_g\u007f&\u000b";
        objectArray[87] = "'>\b\u001ePO|gW\n7\u001cs~6\u0000R\u001e\u001e9Z\u000e]\u0014lg\u0004\u0002\bs";
        objectArray[88] = "0q?>\u0013v>\u007f0/pv5f\u001b\"\u0000j\\\"7 Kd!&!4N\u0016";
        objectArray[89] = "\u000ezk2X\u0006\u0000ph`b\t\u000bt705^Z)j\\\r\u001d\u0018\u007f5>\u001d_\ri";
        objectArray[90] = ".!H\u0018`yux\u0017\f\u0007?zfG\u001b\u0007+uyZ\u0006f7f\"Xg";
        objectArray[91] = "(Cx\u001a\b &I{H2/-M$\u0018ex|\u0011|t];>F&\u0016My+P";
        objectArray[92] = " o|;Dzyu`$>})iz'ym@lip\u000fz)w7!\u0004\u0003 o|;Dzyu`$>";
        objectArray[93] = "\u0001!E\u0002<\u001cEcV\b\u0002\u010ez~O\u0002d\u0016\u0018n\r\u0017rp";
        objectArray[94] = "B\u007f]8o$Lu^jU+Gq\u0001:\u0002|\u0017%^V:?Tz\u00034*}Al";
        objectArray[95] = "\u0016hvAS3C1l\u0003m\u0493\u007f1qL\u0014`\u0004'j\u0003\f^";
        objectArray[96] = "IP|NH.K\te\ru8\u0018[\u0002JE!\bN>NJ8\u001a7=\u001e\u001aj\u0006J9\b\u000eot";
        objectArray[97] = "g\u0018Jc)U*\u0017OpTn\u000b=s\u0019eL7\u0002V`(C2\u0011";
        objectArray[98] = "f#0g5Vls10N7\u001eyh-rSy}l57j$\"x`w\r &`%N";
        objectArray[99] = "J[%}<I\u0007T nAz2a\u0005[\u0006v6;ug J\u0006B8h%Y";
        objectArray[100] = "y.3$4uf7aI\u041cDy)o3-#r:g9";
        objectArray[101] = "H\u000b-\u000e&\u007fCK,\u0019\u0018qB\u001e,\u0005O&\u001dBpi||\u001b\u001dr\brv\u0018O";
        objectArray[102] = "RjTC\b4Ms\u0006.\u0524\u0005\u0000d\u0014\u0014Gz\u0002=\rWz";
        objectArray[103] = "Qg6\u0019\u000b\u0015Vd3\u001c4\u01c9;&=\u0019\u000f\u0000F\"+\r\n";
        objectArray[104] = "vjdQ)zis6<\u03f8K ?8C<w{fgW";
        objectArray[105] = "\u0010\r\u001bK ,\u000f\u0014I&\u0423\u001dBX\u001b\u0016#-@\u001eEJ";
        objectArray[106] = "r1\u0016}j=|z\u001deR>uV\u0000w=;cfg'805x\u001a#.$0\n";
        objectArray[107] = "^c\u000fS\u001a]Pi\f\u0001 R[mSQw\u0005\n;\r=OFHfQ__\u0004]p";
        objectArray[108] = "\u000f[q\u0005K\r\u001f\u0019d\u0013-\n\r]c\u0004A8Z\u001a?S\u0014o_KlX_\u0012[]x]-\u0001\u0002Es\u0002L\u001d\u0011\u001eqc";
        objectArray[109] = "V5m8IF\u0001ff:3[\u0003<+ltKjcfnYB\u0018=8b\f%V5m8IF\u0001ff:3";
        objectArray[110] = "^iX{`]Vs\u0017aY\tT\u0013Cr<\u000b\u0001sH2=\u001c";
        objectArray[111] = "8!J\u001e3\u0014g;\u0012\u000bP\u03bb\\%K\u0005 \u0011=9X^\"p";
        objectArray[112] = "O/:J]FP6h'\u0543w\u0019zfXHKB#9L";
        objectArray[113] = "\u001c{j\u000ec\u0007\u0015&sI\u001a\u001a\u00123u5|\u0000\u007f*v\u000bcB\u0004<mD{|\u0016<v\r$\u0007\u0000'9\u0015\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[114] = "t,5h\u0018O9#0{em\u0019\u0005\bIe\u0007%-.o\u001cJ*(=";
    }

    private static Class calcClass_457(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil13.calcInt_595(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil13.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1371(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1372(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1373(long l, long l2) {
        int n = CipherUtil13.calcInt_595(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil13.calcClass_457(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil13.calcClass_457(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil13.calcField_1371(clazz3, string2, clazz2)) != null) {
                    CipherUtil13.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil13.calcField_1372(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil13.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil13.calcClass_457(634579342314855L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1371(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1372(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1373(long l, long l2) {
        int n = CipherUtil13.calcInt_595(l, l2);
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
                clazz3 = CipherUtil13.calcClass_457(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil13.calcClass_457(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil13.calcMethod_1371(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil13.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil13.calcClass_457(634579342314855L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil13.calcMethod_1372(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil13.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil13.calcClass_457(634579342314855L, 0L);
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

    private static MethodHandle calcMethodHandle_457(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == 'h' || c == '\u00f6' || c == '\u00ec') {
                field = CipherUtil13.calcField_1373(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil13.calcMethod_1373(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_598(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil13.calcMethodHandle_457(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_666(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ void plainSite_813(long l, long l2) {
        CallSite callSite = siteCS_813;
        if (callSite == null) {
            callSite = siteCS_813 = CipherUtil13.calcCallSite_666(MethodHandles.lookup(), "\u00ef", MethodType.fromMethodDescriptorString("(JJ)V", null));
        }
        callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ void plainSite_814(long l, long l2) {
        CallSite callSite = siteCS_814;
        if (callSite == null) {
            callSite = siteCS_814 = CipherUtil13.calcCallSite_666(MethodHandles.lookup(), "\u00ef", MethodType.fromMethodDescriptorString("(JJ)V", null));
        }
        callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil13.class, "calcObject_597", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil13.class, "calcInt_594", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil13.class, "calcObject_598", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

