/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Tuple;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractSignEditScreen;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class HashSetUtil
extends ToggleableModule {
    private long longValue;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final StringSetting stringSetting;
    private final List<Tuple<ServerboundSignUpdatePacket, Long>> list;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final StringSetting stringSetting_1;
    private final StringSetting stringSetting_2;
    private final BooleanSetting booleanSetting_4;
    private final StringSetting stringSetting_3;
    private final BooleanSetting booleanSetting_5;
    private final StringSetting stringSetting_4;
    private final NumberSetting<Integer> numberSetting;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long[] listOfLong_1;
    private static final Long[] listOfLong_2;
    private static final Map map_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private long calcLong_16(String[] stringArray) {
        int n;
        long l = longValue_1 ^ 0x16C25D818B36L;
        HashSetUtil hashSetUtil = object2;
        long cfr_ignored_0 = 0x7DC86D905AEC76A6L ^ l;
        HashSet<Character> hashSet = new HashSet<Character>(60);
        long cfr_ignored_1 = 0x4B2BD8A7AFC156DEL ^ l;
        long l2 = 150L;
        int n2 = 5 >> 3;
        int n3 = stringArray.length;
        int n4 = VoidUtil8.getInt_78();
        int n5 = n = 3 & 4;
        block0: while (n5 < n3) {
            block8: {
                Object object;
                block7: {
                    object = stringArray[n];
                    if (n4 != 0) break block7;
                    if (object == null) break block8;
                    object = object2 = ((String)object2).trim().toLowerCase();
                }
                n5 = ((String)object).isEmpty() ? 1 : 0;
                if (n4 != 0) continue;
                if (n5 == 0) {
                    ++n2;
                    hashSet.clear();
                    char[] cArray = ((String)object2).toCharArray();
                    Object object2 = cArray;
                    int n6 = cArray.length;
                    int n7 = 5 >> 3;
                    while (n7 < n6) {
                        int n8;
                        hashSet.add(Character.valueOf((char)object2[n8++]));
                        n5 = n8;
                        if (n4 != 0) continue block0;
                    }
                    long cfr_ignored_2 = 0x5165BCC4B3CFC915L ^ l;
                    l2 += 50L * (long)hashSet.size();
                }
            }
            n5 = ++n;
        }
        if (n2 > 5 >> 2) {
            long cfr_ignored_3 = 0x2B2C3F0D2A90585EL ^ l;
            l2 += 50L * (long)n2;
        }
        return l2;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block6: {
            List<Tuple<ServerboundSignUpdatePacket, Long>> list;
            Iterator<Tuple<ServerboundSignUpdatePacket, Long>> iterator;
            int n;
            block7: {
                boolean bl;
                block5: {
                    long l = longValue_1 ^ 0x7E0B73E16056L;
                    n = VoidUtil8.getInt_78();
                    HashSetUtil hashSetUtil = iterator;
                    iterator = object;
                    object = hashSetUtil;
                    bl = (Boolean)((HashSetUtil)object).booleanSetting_2.getValue();
                    if (n != 0) break block5;
                    if (!bl) break block6;
                    list = ((HashSetUtil)object).list;
                    if (n != 0) break block7;
                    bl = list.isEmpty();
                }
                if (bl) break block6;
                list = ((HashSetUtil)object).list;
            }
            iterator = list.iterator();
            while (iterator.hasNext()) {
                Tuple<ServerboundSignUpdatePacket, Long> class_35452 = iterator.next();
                ServerboundSignUpdatePacket class_28772 = (ServerboundSignUpdatePacket)class_35452.method_15442();
                if (n == 0) {
                    if (System.currentTimeMillis() - (Long)class_35452.method_15441() <= super.calcLong_16(class_28772.method_12508())) continue;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    ServerboundSignUpdatePacket class_28773 = class_28772;
                    ClientPacketListener TrapezoidHeight = class_7462.connection;
                    ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28773);
                    iterator.remove();
                }
                if (n == 0) continue;
            }
        }
    }

    @Subscribe
    private void setEventScreenInitialize(EventScreen$Initialize eventScreen$Initialize) {
        block5: {
            long l = longValue_1 ^ 0x46EDDBE70388L;
            int n = VoidUtil8.getInt_79();
            HashSetUtil hashSetUtil = object;
            Object object = eventScreen$Initialize.getScreen();
            Object object2 = object;
            if (n != 0) {
                if (object2 instanceof AbstractSignEditScreen) {
                    object2 = object;
                } else {
                    return;
                }
            }
            eventScreen$Initialize = (AbstractSignEditScreen)object2;
            boolean bl = (Boolean)hashSetUtil.booleanSetting_3.getValue();
            if (n != 0) {
                if (bl) {
                    object = (IMixinAbstractSignEditScreen)((Object)eventScreen$Initialize);
                    object.getMessages()[3 & 4] = (String)hashSetUtil.stringSetting.getValue();
                    object.getMessages()[3 & 5] = (String)hashSetUtil.stringSetting_4.getValue();
                    object.getMessages()[2] = (String)hashSetUtil.stringSetting_1.getValue();
                    object.getMessages()[3] = (String)hashSetUtil.stringSetting_2.getValue();
                }
                hashSetUtil.longValue = System.currentTimeMillis();
                bl = (Boolean)hashSetUtil.booleanSetting_4.getValue();
            }
            if (!bl) break block5;
            eventScreen$Initialize.method_25419();
        }
    }

    public HashSetUtil() {
        long l = longValue_1 ^ 0x55F86F94D7BCL;
        long cfr_ignored_0 = 0x16D6FC33FEB4058EL ^ l;
        long cfr_ignored_1 = 0x41639CB7346DD37EL ^ l;
        super("ExtraSign", "Modifications to signs", ModuleCategory.MISC);
        HashSetUtil hashSetUtil = this;
        long cfr_ignored_2 = 0x4B04C423EFC5CCB3L ^ l;
        this.booleanSetting_1 = new BooleanSetting("ColoredSigns", 5 >> 2);
        HashSetUtil hashSetUtil2 = this;
        long cfr_ignored_3 = 0x414873845DFE9D3AL ^ l;
        hashSetUtil.booleanSetting_3 = new BooleanSetting("AutoSign", 5 >> 3);
        HashSetUtil hashSetUtil3 = this;
        long cfr_ignored_4 = 0x6BDEA129673CD81AL ^ l;
        long cfr_ignored_5 = 0x8F8149A22346779L ^ l;
        this.stringSetting = new StringSetting("Line1", "buy rusherhack").setNameVisible((3 ^ 3) != 0);
        HashSetUtil hashSetUtil4 = this;
        long cfr_ignored_6 = 0x60314EFD182793E9L ^ l;
        long cfr_ignored_7 = 0x492D7DEB03EF088EL ^ l;
        this.stringSetting_4 = new StringSetting("Line2", "today at").setNameVisible(5 >> 3);
        HashSetUtil hashSetUtil5 = this;
        long cfr_ignored_8 = 0xA9B5CAEEC518693L ^ l;
        long cfr_ignored_9 = 0x1E0166B737092725L ^ l;
        this.stringSetting_1 = new StringSetting("Line3", "rusherhack.org").setNameVisible(5 >> 3);
        HashSetUtil hashSetUtil6 = this;
        long cfr_ignored_10 = 0x237577A05DBC8BF8L ^ l;
        long cfr_ignored_11 = 0x1E28604B395B664L ^ l;
        this.stringSetting_2 = new StringSetting("Line4", "buy rusherhack").setNameVisible((3 & 4) != 0);
        HashSetUtil hashSetUtil7 = this;
        long cfr_ignored_12 = 0x3BF77844CC1C692AL ^ l;
        this.booleanSetting = new BooleanSetting("AutoUpdate", (2 & 5) != 0).setVisibility(() -> {
            long l = longValue_1 ^ 0xDC8BCE20E25L;
            int n = VoidUtil8.getInt_79();
            boolean bl = (Boolean)this.booleanSetting_4.getValue();
            if (n != 0) {
                if (!bl) {
                    return (4 ^ 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        HashSetUtil hashSetUtil8 = this;
        long cfr_ignored_13 = 0x60A45E30B4298EA9L ^ l;
        hashSetUtil8.booleanSetting_4 = new BooleanSetting("AutoClose", 3 >> 2);
        HashSetUtil hashSetUtil9 = this;
        long cfr_ignored_14 = 0xD94517C56059B97L ^ l;
        this.booleanSetting_5 = new BooleanSetting("DateAppend", (4 ^ 5) != 0);
        HashSetUtil hashSetUtil10 = this;
        long cfr_ignored_15 = 0x6214BA6D5DDC98E1L ^ l;
        hashSetUtil9.numberSetting = new NumberSetting<Integer>("Line", 4, 3 & 5, 4).clampMin().clampMax();
        HashSetUtil hashSetUtil11 = this;
        long cfr_ignored_16 = 0x69EEA0F21F6328DAL ^ l;
        long cfr_ignored_17 = 0x685130486411984CL ^ l;
        this.stringSetting_3 = new StringSetting("Format", "MM-dd-yyyy").setNameVisible((3 & 4) != 0);
        HashSetUtil hashSetUtil12 = this;
        long cfr_ignored_18 = 0x188B07845FC9D3D5L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Strict", (2 ^ 3) != 0);
        this.longValue = System.currentTimeMillis();
        HashSetUtil hashSetUtil13 = this;
        this.list = new ArrayList<Tuple<ServerboundSignUpdatePacket, Long>>();
        long cfr_ignored_19 = 0x4EE77338508C5893L ^ l;
        Setting[] settingArray = new Setting[6];
        settingArray[3 & 4] = this.stringSetting;
        settingArray[3 >> 1] = this.stringSetting_4;
        settingArray[2] = this.stringSetting_1;
        settingArray[3] = this.stringSetting_2;
        settingArray[4] = this.booleanSetting;
        settingArray[5] = this.booleanSetting_4;
        this.booleanSetting_3.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.numberSetting;
        settingArray2[3 & 5] = this.stringSetting_3;
        this.booleanSetting_5.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.booleanSetting_1;
        settingArray3[5 >> 2] = this.booleanSetting_3;
        settingArray3[2] = this.booleanSetting_5;
        settingArray3[3] = this.booleanSetting_2;
        this.registerSettings(settingArray3);
    }

    private static /* synthetic */ boolean lambda$sendPacket$1(ServerboundSignUpdatePacket class_28772, Tuple class_35452) {
        long l = longValue_1 ^ 0x30A73ED73FF2L;
        ServerboundSignUpdatePacket class_28773 = class_28772;
        class_28772 = class_35452;
        class_35452 = class_28773;
        return ((ServerboundSignUpdatePacket)class_28772.method_15442()).equals(class_35452);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPacketSend(EventPacket$Send var1_4) {
        block29: {
            block33: {
                block27: {
                    block32: {
                        block31: {
                            block26: {
                                block30: {
                                    block28: {
                                        var2_5 = HashSetUtil.longValue_1 ^ 95443682443488L;
                                        var4_6 = VoidUtil8.getInt_78();
                                        var6_7 = this;
                                        v0 = this = var1_4.getPacket();
                                        if (var4_6 != 0) break block28;
                                        if (!(v0 instanceof ServerboundSignUpdatePacket)) break block29;
                                        v0 = this;
                                    }
                                    var5_8 = (ServerboundSignUpdatePacket)v0;
                                    v1 = var6_7.list.stream().anyMatch((Predicate<Tuple>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$sendPacket$1(net.minecraft.network.protocol.game.ServerboundSignUpdatePacket net.minecraft.util.Tuple ), (Lnet/minecraft/Tuple;)Z)((ServerboundSignUpdatePacket)var5_8));
                                    if (var4_6 == 0) {
                                        if (v1 != 0) {
                                            return;
                                        }
                                        v1 = ((Boolean)var6_7.booleanSetting_3.getValue()).booleanValue();
                                    }
                                    if (var4_6 != 0) break block26;
                                    if (v1 == 0) break block30;
                                    v1 = ((Boolean)var6_7.booleanSetting.getValue()).booleanValue();
                                    if (var4_6 != 0) break block26;
                                    if (v1 == 0) break block30;
                                    v2 = var0_1 = 3 >> 2;
                                    while (v2 < var5_8.method_12508().length) {
                                        v1 = var0_1;
                                        if (var4_6 != 0) break block26;
                                        if (var4_6 != 0) continue;
                                        switch (v1) lbl-1000:
                                        // 2 sources

                                        {
                                            case 0: {
                                                if (false) ** GOTO lbl-1000
                                                var6_7.stringSetting.setValue(var5_8.method_12508()[var0_1]);
                                                if (var4_6 == 0) break;
                                            }
                                            case 1: {
                                                var6_7.stringSetting_4.setValue(var5_8.method_12508()[var0_1]);
                                                if (var4_6 == 0) break;
                                            }
                                            case 2: {
                                                var6_7.stringSetting_1.setValue(var5_8.method_12508()[var0_1]);
                                                break;
                                            }
                                            case 3: {
                                                var6_7.stringSetting_2.setValue(var5_8.method_12508()[var0_1]);
                                            }
                                        }
                                        v2 = ++var0_1;
                                    }
                                }
                                v1 = ((Boolean)var6_7.booleanSetting_5.getValue()).booleanValue();
                            }
                            if (var4_6 != 0) break block31;
                            if (v1 == 0) break block32;
                            v1 = var0_2 = (Integer)var6_7.numberSetting.getValue() - (3 & 5);
                        }
                        if (var5_8.method_12508()[var0_2].isEmpty()) {
                            try {
                                var7_9 = new SimpleDateFormat((String)var6_7.stringSetting_3.getValue());
                                var5_8.method_12508()[var0_2] = var7_9.format(new Date());
                                v3 = var6_7;
                                break block27;
                            }
                            catch (Exception var7_10) {
                                664572267713013381L ^ var2_5;
                                var6_7.getLogger().error("Invalid date format: " + (String)var6_7.stringSetting_3.getValue());
                            }
                        }
                    }
                    v3 = var6_7;
                }
                v4 = ((Boolean)v3.booleanSetting_1.getValue()).booleanValue();
                if (var4_6 == 0) {
                    if (v4 != 0) {
                        v5 = var0_3 = 3 & 4;
                        while (v5 < var5_8.method_12508().length) {
                            v6 = var0_3++;
                            var5_8.method_12508()[v6] = var5_8.method_12508()[v6].replaceAll("&", "\u00a7");
                            v4 = var0_3;
                            if (var4_6 == 0) {
                                continue;
                            }
                            break;
                        }
                    } else {
                        v4 = (int)((Boolean)var6_7.booleanSetting_2.getValue()).booleanValue();
                    }
                }
                if (var4_6 != 0) break block33;
                if (v4 == 0) break block29;
                cfr_temp_0 = System.currentTimeMillis() - var6_7.longValue - super.calcLong_16(var5_8.method_12508());
                v4 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
            }
            if (var4_6 == 0 && v4 < 0) {
                v4 = (int)var6_7.list.add((Tuple<ServerboundSignUpdatePacket, Long>)new Tuple((Object)var5_8, (Object)var6_7.longValue));
                var1_4.setCancelled((boolean)(4 ^ 5));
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
                        block17: {
                            block16: {
                                HashSetUtil.longValue_1 = VectorUtil.calcUtil3_2(-2336907332631377092L, 2372903194455715825L, MethodHandles.lookup().lookupClass()).calcLong_10(77685718753058L);
                                HashSetUtil.listOfObject = new Object[120];
                                HashSetUtil.listOfString_2 = new String[120];
                                HashSetUtil.doVoid_397();
                                HashSetUtil.map = new HashMap<K, V>(13);
                                var22 = HashSetUtil.longValue_1 ^ 119504383947642L;
                                var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    v2 = v2;
                                    v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[20];
                                var29_4 = 0;
                                var28_5 = "\u00d7\u00de\u00e0\u00f4/\u0010S\u00f5K0{Z>\u00d8\u00b6^\u00fcwI\u00d4H\u00a9\u00db0 \u009e\u00fa\u0004\u00d8\u00cf\b\u001b\u00bc\u00b7\u008e\u00d8\u00aam\u00ef$\u00d9\\P\u0080P\r\u00bd\u00ea\u00a5\u00fb\u00d5j\u0006\u0019/O\u00f4\u0018\u00d5@\n\u00d74\u0001F\u00f8p\u0007\u00ff\u0085z\u00b7\u00a7\u00f5;\u00eeE\u00fd\u00d9\u000e\u0081\u00cc\u0010~\u00fd\u00ec5.\u0099LH\u0010F-\u00a0\u00cf\u0010=\u00cc\u0010\u00d8\u00a7\u001ah\u009e\u001f=C\u00b4\u008a=\u00a7k\u00b3A\u0082\u0018\u0095\u001a\u00f3\u00f9\u00a3\u0088G}b\u00c5\u0014\u00bc\u00f9\u00a2\u00d5\u00d7\u00dfg\u0011\u00beB0t\u00fd\u0018Y\u0004,\u00e9)v\u0093\u00a4|\u00f1\u00b6\u00adW\u008c\u00ebi\u000b%\u00a3L0\u00a6_\t d~\u00c5\\g\u00ef\u001e\u00f6\u00ae_n*}\u00ad\u00ad\u00cd\u00ab\u00cb(\u00bf\u0080\u00d8\u00a4L\u0015\u001e\u00da\u00bb\u00f3j\u00dd\u00d7 q\u00d3g\u00b4\u00a9\u00c9\u00d4\u00eb\u00d9\u00b2\u008b'y\u00b8\u00f2\"\u00aa\u00dd\u0096\u00d8apG-'\u008e\u0002\u00ce\u00ad\n\u00cc\u00a2(B\u00e2\r\u00af\u00c2\u00f2F\u0005\u00b2Z\u00a1\u0014\u00e1\t\u009bV\u0006\u00ceFc6b\u0013\u0002\u000f*c\u0090H\u00dbO\u0087\u00ea\u000b\u00f1\u00ab\u00ca7\u001b\u00c3\u0010G\u00fd\u0092\u0081ZJf\u00da-&o\u00a3\u0016\u00e0\u00c54\u0018'\u0089\u00ac\u00eerSl\u00d5$\u00b1\u00117}\u0017\u009b8r\u009a\u0013\u00c5\u0089Y\u000e\u0093\u0010\u0001\u0000\u009e\u00d9\u008a\u00d5\\\u00ad\u00a9\u0019\u00ae \u00b6IA\u00e6\u0018\u00c0\u0001#\u00bbU5\u00c8A\u00a7G/\u0081oC\u0012\u008bH\u00eaIQhK`\u0081(=!\u00dfd\u00ef\u00c3\u00c1@\u00c6>\u00a5@\u00e5A<\u0012,9\u0086K\u009a\u0096y\u009e>\u00d1d!\u00da\u0095z\u00a1\u0015\u0006l\u00f4\u00f3^U[\u0010\u0012\u00e1\u009f\u0016\u00e5\u00b6\u00b7\f\u00bf5\u007f]\u00a5\u00a71v\u0018Pg\u009e\u0014\u00bc\u00ebk\u00e3\u00b8;\u0094\u00bf.W\u00fbX\u00c3'\u00b6E.\u00bc&\u00bd\u0010\u0012\u00f2\u00f2r\nJ\u00cb\u00c0\u00d4\u00d7\u00b9N.\u00f2\b\u0098";
                                var30_6 = "\u00d7\u00de\u00e0\u00f4/\u0010S\u00f5K0{Z>\u00d8\u00b6^\u00fcwI\u00d4H\u00a9\u00db0 \u009e\u00fa\u0004\u00d8\u00cf\b\u001b\u00bc\u00b7\u008e\u00d8\u00aam\u00ef$\u00d9\\P\u0080P\r\u00bd\u00ea\u00a5\u00fb\u00d5j\u0006\u0019/O\u00f4\u0018\u00d5@\n\u00d74\u0001F\u00f8p\u0007\u00ff\u0085z\u00b7\u00a7\u00f5;\u00eeE\u00fd\u00d9\u000e\u0081\u00cc\u0010~\u00fd\u00ec5.\u0099LH\u0010F-\u00a0\u00cf\u0010=\u00cc\u0010\u00d8\u00a7\u001ah\u009e\u001f=C\u00b4\u008a=\u00a7k\u00b3A\u0082\u0018\u0095\u001a\u00f3\u00f9\u00a3\u0088G}b\u00c5\u0014\u00bc\u00f9\u00a2\u00d5\u00d7\u00dfg\u0011\u00beB0t\u00fd\u0018Y\u0004,\u00e9)v\u0093\u00a4|\u00f1\u00b6\u00adW\u008c\u00ebi\u000b%\u00a3L0\u00a6_\t d~\u00c5\\g\u00ef\u001e\u00f6\u00ae_n*}\u00ad\u00ad\u00cd\u00ab\u00cb(\u00bf\u0080\u00d8\u00a4L\u0015\u001e\u00da\u00bb\u00f3j\u00dd\u00d7 q\u00d3g\u00b4\u00a9\u00c9\u00d4\u00eb\u00d9\u00b2\u008b'y\u00b8\u00f2\"\u00aa\u00dd\u0096\u00d8apG-'\u008e\u0002\u00ce\u00ad\n\u00cc\u00a2(B\u00e2\r\u00af\u00c2\u00f2F\u0005\u00b2Z\u00a1\u0014\u00e1\t\u009bV\u0006\u00ceFc6b\u0013\u0002\u000f*c\u0090H\u00dbO\u0087\u00ea\u000b\u00f1\u00ab\u00ca7\u001b\u00c3\u0010G\u00fd\u0092\u0081ZJf\u00da-&o\u00a3\u0016\u00e0\u00c54\u0018'\u0089\u00ac\u00eerSl\u00d5$\u00b1\u00117}\u0017\u009b8r\u009a\u0013\u00c5\u0089Y\u000e\u0093\u0010\u0001\u0000\u009e\u00d9\u008a\u00d5\\\u00ad\u00a9\u0019\u00ae \u00b6IA\u00e6\u0018\u00c0\u0001#\u00bbU5\u00c8A\u00a7G/\u0081oC\u0012\u008bH\u00eaIQhK`\u0081(=!\u00dfd\u00ef\u00c3\u00c1@\u00c6>\u00a5@\u00e5A<\u0012,9\u0086K\u009a\u0096y\u009e>\u00d1d!\u00da\u0095z\u00a1\u0015\u0006l\u00f4\u00f3^U[\u0010\u0012\u00e1\u009f\u0016\u00e5\u00b6\u00b7\f\u00bf5\u007f]\u00a5\u00a71v\u0018Pg\u009e\u0014\u00bc\u00ebk\u00e3\u00b8;\u0094\u00bf.W\u00fbX\u00c3'\u00b6E.\u00bc&\u00bd\u0010\u0012\u00f2\u00f2r\nJ\u00cb\u00c0\u00d4\u00d7\u00b9N.\u00f2\b\u0098".length();
                                var27_7 = 24;
                                var26_8 = -1;
lbl23:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block16;
                                    break;
                                }
lbl28:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = HashSetUtil.calcString_260(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\u00e9\u0085U\u00bcc\u00a4\u00baF)\u00156\u00edaF\u00a8\u00a1I`\u00ba\u00fb\u00d5\u00f8\u00062\u00dc\u008d\u00a3\u00ecb\u00a5\u00a2\u00e4\u0010\u00cf\u0099x\u00b8\u0004\u00bf\u00c9i\u00c0\u00b0]\u00c7\u0098\u00b1[\u00cc";
                                    var30_6 = "\u00e9\u0085U\u00bcc\u00a4\u00baF)\u00156\u00edaF\u00a8\u00a1I`\u00ba\u00fb\u00d5\u00f8\u00062\u00dc\u008d\u00a3\u00ecb\u00a5\u00a2\u00e4\u0010\u00cf\u0099x\u00b8\u0004\u00bf\u00c9i\u00c0\u00b0]\u00c7\u0098\u00b1[\u00cc".length();
                                    var27_7 = 32;
                                    var26_8 = -1;
lbl37:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block16;
                                        break;
                                    }
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = HashSetUtil.calcString_260(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block17;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                        HashSetUtil.listOfString = var31_3;
                        HashSetUtil.listOfString_1 = new String[20];
                        HashSetUtil.map_1 = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[2];
                        var14_13 = 0;
                        var15_14 = "\u0012p\u009f\u00e8\u0098$3e\u00cd\u00f6[\u00c2\u001b~\u00a8C";
                        var16_15 = "\u0012p\u009f\u00e8\u0098$3e\u00cd\u00f6[\u00c2\u001b~\u00a8C".length();
                        var13_16 = 0;
                        while (true) {
                            break block18;
                            break;
                        }
lbl76:
                        // 1 sources

                        while (true) {
                            var17_12[v10] = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                            if (var13_16 < var16_15) ** continue;
                            break block19;
                            break;
                        }
                    }
                    var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                    v10 = var14_13++;
                    var19_18 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    ** while (true)
                }
                HashSetUtil.listOfLong = var17_12;
                HashSetUtil.listOfInteger = new Integer[2];
                HashSetUtil.map_2 = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v13 = v13;
                    v13[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[3];
                var3_23 = 0;
                var4_24 = ";V\u00e4F\u00ec\u0082\u00bc.\u00c7\u00b4`\\\f\u00ca\u0001\u00fe\u00f5\u0000\u00dd\u00b4#\u00de\u00cd\n";
                var5_25 = ";V\u00e4F\u00ec\u0082\u00bc.\u00c7\u00b4`\\\f\u00ca\u0001\u00fe\u00f5\u0000\u00dd\u00b4#\u00de\u00cd\n".length();
                var2_26 = 0;
                while (true) {
                    break block20;
                    break;
                }
lbl110:
                // 1 sources

                while (true) {
                    var6_22[v14] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block21;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v14 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        HashSetUtil.listOfLong_1 = var6_22;
        HashSetUtil.listOfLong_2 = new Long[3];
        HashSetUtil.listOfString[4] = "\u0093\u00b4c\t\u0081\u00f3b\u0083";
        HashSetUtil.listOfString[8] = "\u00e6\u00e8\u00f9\u00c3\u00e5\u0088n_\u00a5\u009f|q|\u00f2\u0098\u0098";
        HashSetUtil.listOfString[15] = "J\u0083\u00fbI7\u0086\u00e0\u00ba";
        HashSetUtil.listOfString[19] = "/\u00d7L\u009aP$\"\u00d8";
        HashSetUtil.listOfString_2[10] = "java/lang/Integer";
        HashSetUtil.listOfString_2[16] = "java/lang/Void";
        HashSetUtil.listOfString_2[18] = "java/lang/Boolean";
        HashSetUtil.listOfString_2[23] = "java/lang/Long";
        HashSetUtil.listOfString_2[45] = "java/lang/Character";
    }

    private static Exception calcException_1(Exception exception) {
        return exception;
    }

    private static String calcString_260(byte[] byArray) {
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

    private static String calcString_261(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x48C7;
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
            HashSetUtil.listOfString_1[n2] = HashSetUtil.calcString_260(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_443(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HashSetUtil.calcString_261(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_474(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_421(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3DE3;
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
            HashSetUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_422(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HashSetUtil.calcInt_421(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_475(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_17(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4B06;
        if (listOfLong_2[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong_1[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_2.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_2.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            HashSetUtil.listOfLong_2[n2] = l4;
        }
        return listOfLong_2[n2];
    }

    private static long calcLong_18(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = HashSetUtil.calcLong_17(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_476(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_423(long l, long l2) {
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
            case 1 -> 43;
            case 2 -> 33;
            case 3 -> 10;
            case 4 -> 59;
            case 5 -> 47;
            case 6 -> 58;
            case 7 -> 7;
            case 8 -> 2;
            case 9 -> 40;
            case 10 -> 38;
            case 11 -> 14;
            case 12 -> 21;
            case 13 -> 29;
            case 14 -> 50;
            case 15 -> 17;
            case 16 -> 54;
            case 17 -> 3;
            case 18 -> 49;
            case 19 -> 37;
            case 20 -> 52;
            case 21 -> 44;
            case 22 -> 56;
            case 23 -> 18;
            case 24 -> 53;
            case 25 -> 26;
            case 26 -> 13;
            case 27 -> 4;
            case 28 -> 32;
            case 29 -> 0;
            case 30 -> 20;
            case 31 -> 24;
            case 32 -> 34;
            case 33 -> 6;
            case 34 -> 8;
            case 35 -> 46;
            case 36 -> 5;
            case 37 -> 28;
            case 38 -> 41;
            case 39 -> 57;
            case 40 -> 45;
            case 41 -> 12;
            case 42 -> 31;
            case 43 -> 22;
            case 44 -> 36;
            case 45 -> 62;
            case 46 -> 16;
            case 47 -> 15;
            case 48 -> 1;
            case 49 -> 55;
            case 50 -> 25;
            case 51 -> 30;
            case 52 -> 35;
            case 53 -> 42;
            case 54 -> 60;
            case 55 -> 27;
            case 56 -> 19;
            case 57 -> 39;
            case 58 -> 48;
            case 59 -> 9;
            case 60 -> 61;
            case 61 -> 63;
            case 62 -> 11;
            default -> 51;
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
        HashSetUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_397() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "?(=1uU#2?moA31t|kI54.1nM 6t\u00e7";
        objectArray[1] = "\u0017;A](W\u000b!C\u00012C\u001b\"\b\u00105P\u001dgU\u0016.V\u0011'A]\tV\n H\u0014\tG\f=O\u001d=";
        objectArray[2] = "ad0\tW\u0015}~2UM\u0001m}yDJ\u0012k8$BQ\u0014gx0\tg\u000faz2FK3kb#NK\u0007";
        objectArray[3] = "nOCd\"hrUA88|bV\n)?od\u0013W/$ihSCd\u0003xuIM$7";
        objectArray[4] = "]2\u0012gf\u0004V=\u0003(\u0007\n]6\u0007r";
        objectArray[5] = "d(r3\\mx2poFyh1;~Bqn4a3Ohbt`iGtxtz\u007fD}h.f3~tj#poc}x)tzK";
        objectArray[6] = "QF&K|SZI7\u0004\u0001KIN>M";
        objectArray[7] = "G4n454[.lh/ K-'y+(M(}4&1Aho\u007f&5]4l4*.L3e\u007fi\fG\"|v\"";
        objectArray[8] = "\u001798#\f\"\u000b#:\u007f\u00166\u001b qn\u0011%\u001de3b\u00190\u0011%8#7\u001b\u0017,8h\f";
        objectArray[9] = "\bS\"VK>\u0014I \nQ*\u0004Jk\u001bU\"\u0002O1VP&\u0017Mk\u0304";
        objectArray[10] = Integer.TYPE;
        HashSetUtil.listOfString_2[10] = "java/lang/Integer";
        objectArray[11] = "j\u0012jBI{v\bh\u001eSof\u000b#\u000fWg`\u000eyBZ~lNh\u001a^`q\u0013#\u0002^zr\u000f\u007f\u0007\u0015Ks\u0005c\u0018kof\u000bh\u0018";
        objectArray[12] = "C\u007f\u001dyY9C\u007f\n%U6Y4\n;U#^E[b\rf";
        objectArray[13] = "TQ6\bPA[H4G-\\S@,\f:TJU\u0006\u0006\fX_D";
        objectArray[14] = "y 4\\P[g(.\u0013:Og$";
        objectArray[15] = "\u0010\n,_%g\u001b\u0005=\u0010Be\u000e\u000e=[y";
        objectArray[16] = Void.TYPE;
        HashSetUtil.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "8;i~i\u000f34x1\u0005\f=6z~)";
        objectArray[18] = Boolean.TYPE;
        HashSetUtil.listOfString_2[18] = "java/lang/Boolean";
        objectArray[19] = "5x9<\u0005%)b;`\u001f19apq\u0018\"?$;d\u0012>.$*k\u00075tO(w\u0019$\u0019k0q\u0012<6k<~\u0012";
        objectArray[20] = "e\u000bu\u0000%kn\u0004dON\u007fl\u000fs\u0015bha";
        objectArray[21] = "!\u0012\fc\u0002l?\u001a\u0016,`p8\u0007";
        objectArray[22] = "M\u000e/\u0004d*F\u0001>K\u0019?T\u001b<\b";
        objectArray[23] = Long.TYPE;
        HashSetUtil.listOfString_2[23] = "java/lang/Long";
        objectArray[24] = "!\u001cAQLxT<J^]7)$YYT~A";
        objectArray[25] = "!C&\u0006l&=Y$Zv2-ZoKq!+\u001f-Gy4'_&\u0006W\u001f!V";
        objectArray[26] = "ot*\u000eq\u0017q|0A,\u0016wp=\u0002q1qg9\u000e2";
        objectArray[27] = "Pz\fQ\u001a`Nr\u0016\u001eR`Tx\u000eY[{\u0014K\bUP|Yz\u000eU";
        objectArray[28] = "\bh~\bQ\u001e\u0014r|TK\n\u0004q7EL\u0019\u00024jCW\u001f\u000et~\bm\u001e\nx|Tp\u000e\u0013npHD";
        objectArray[29] = "oL\r\n\b.oL\u001aV\u0004!u\u0007\u001aH\u00044rvK\u001cRp";
        objectArray[30] = "\u001e\f\u0012;hZk,\u00194y\u0015\u00164\n3p\\~";
        objectArray[31] = "S GB\u00065X/V\rd6W&";
        objectArray[32] = "\\y\u0005^\u001dh\\y\u0012\u0002\u0011gF2\u0012\u001c\u0011rACGCD";
        objectArray[33] = "\u0017X\u001cR\u0011W\u0017X\u000b\u000e\u001dX\r\u0013\u000b\u0010\u001dM\nb[IH\u000b";
        objectArray[34] = "g\u0016ANh\u0018g\u0016V\u0012d\u0017}]V\fd\u0002z,\u0006Q5";
        objectArray[35] = "MNKF*\u001eMN\\\u001a&\u0011W\u0005\\\u0004&\u0004Pt\b\\q";
        objectArray[36] = "\u0018C{Jt`\u0006Ka\u0005\u0013a\u0017Pl_5g";
        objectArray[37] = "n\u000b\u00046%Sr\u0011\u0006j?Gb\u0012M{;Od\u0017\u001766VhW$t8D`\u0015\u0010";
        objectArray[38] = "P'\u0003\u0019\\py\u001e\u001f\u0003^,c\n\u000f\u0000\u0015=d\u0019\tEH;\u007f\u001f\u0005\u0005\\pX\u000e\u0018\u001fR0lP";
        objectArray[39] = "mn\u001aSM\u0017qt\u0018\u000fW\u0003awS\u001eS\u000bgr\tS^\u0012k2\u001b\u0018^\u0016wn\u0018SR\rfi\u0011\u0018\u0011/mx\b\u0011Z!ch\u0018\u001aP\u0010{";
        objectArray[40] = "\u007f1dT\u0017Za9~\u001b_Z{3f\\VA;\u0012}ZUJt>A@I_y9wG";
        objectArray[41] = "qZ#\u0007+~Xc?\u001d)\"Bw/\u001eb3Ed)[?5^b%\u001b+~ys8\u0001%>M-";
        objectArray[42] = "\u0014\u000eUgfe\b\u0014W;|q\u0018\u0017\u001c*xy\u001e\u0012Fgu`\u0012RG=}|\bR]+~u\u0018\bAgGs\t\u0013^%vq\t";
        objectArray[43] = "_.k0y\u001aA&q\u007f\u0004\nA";
        objectArray[44] = ";do\n\u0006&0k~Ek\"0wx\b\\/#";
        objectArray[45] = Character.TYPE;
        HashSetUtil.listOfString_2[45] = "java/lang/Character";
        objectArray[46] = "'|";
        objectArray[47] = "z1\u0019Wcmf+\u001b\u000byyv(P\u001a}qp-\nWph|m\u001f\u001ar}f0\u0011\u000bb6r6\u0017WXU|;\u0017\u0017Pzf7\f\u0018rlF*\u0019\u0017T||7-\u001ac}p-";
        objectArray[48] = "\u000f\u000f^\u0015'<z/U\u001a6s\u00077F\u001d?:o";
        objectArray[49] = "'W\u0007u\u001a\u0007;M\u0005)\u0000\u0013+NN8\u0004\u001b-K\u0014u\t\u0002!\u000b\u0005-\r\u001c<VN8\u0004\u001b-K\u0014u\u001b\u0011:@\u00055F7>@\u000e/;\u0011:@\u00055";
        objectArray[50] = "@\u0012$mQ\u000b@\u001231]\u0004ZY3/]\u0011](dp\u000b";
        objectArray[51] = "N-5\u000bjdN-\"WfkTf\"If~S\u0017v\u00123>";
        objectArray[52] = "01kCR\ro8&r\u045f0)x?\u0018V\u0000k*g";
        objectArray[53] = "le#ujYh|%-TS:kA0>a;{f,2U-\u0007a4?\u0006?gcv$WVmt7eHo=a(8:";
        objectArray[54] = ")x2\f:&-y<\u000bBa)d%\u0007\u0005q@?f\r,|-m3\br\u001f)x2\f:&-y<\u000bB";
        objectArray[55] = "BwY7\u001cH\u001d~\u0014\u0006\u039eu\u0019~\u00039\u001fI]j\u000f~";
        objectArray[56] = "\u000eY\u001c/\u00159\n@\u001aw+5YG{~O'Y;\u001e}EcPJ^wQ*4";
        objectArray[57] = "<h\u0013QV|\"6\u001f]*E\u0007\u000e&>P=8:\u0011BNc46";
        objectArray[58] = "2c[!\nd8 \u0017`z%\t%Q8Eth)G=\u0018\t5aKe\u0007h9wN8z";
        objectArray[59] = "XM1 }\u001b\u0000\n`0GH\b\n\u0018=(H\b\f\\d}I\fNb+vKUv";
        objectArray[60] = "`;\u0011Y5,>>N\\\f 2;rIg,2;*\u0010}%6'FNc)aG";
        objectArray[61] = "X8^dw4Dx\f'\u001b.AdZf\u001b/Ks\u0002n\"\u007f^l_\u001c";
        objectArray[62] = "K3\u0002\u0000c\u007f\r+\u0012\u0018\u001b{_%\u0003\u0016\\k6?\u0004\u0017}`\b|\u0012\u0003|\u0005K3\u0002\u0000c\u007f\r+\u0012\u0018\u001b";
        objectArray[63] = "7u\u0004p} f!Ed\f0;|\\we<\u0002r\\gaZ0 Bvj '$Iy\f";
        objectArray[64] = ",\u000b\u0018\u0005\u007f{(U\u0018L\u0002y>[Z]~\u007f86GF}\"~\u000fJUnsB";
        objectArray[65] = "~]Q^\u0010]nTC\u0001nX\u007fCh\n\bH\u007f[G\u000e\u0002#~\u0004Y\u000f\bYi\u0000R\u0000nI|E\u0012\u0011W\u0019iZOc";
        objectArray[66] = "Kl\u0012\u0011=_\u0014e_ 9bD'\u0017@1\u0018EsK]P\u000f\u0013%OA*\u000eGyR ";
        objectArray[67] = "(Wt[!Hw^9j\u039bus^.U\"I7J\"\u0012";
        objectArray[68] = "![\u007fm\u0001r1E ):%'C|*\u007f/%*{#\\qx\u0016k=\u00035C";
        objectArray[69] = "\u0004\u007fk\u001cV&\u0003l.B2s\foq\u001d^A\\).J\r\u0016Qb{\u0013Rz\u000f|wD2|\u000fi \b\u000b,\u001av}z";
        objectArray[70] = "\u001b$^\u0015:\u000eD-\u0013$\u03bf3\u0017h[\u0015*P\u00136[\\";
        objectArray[71] = "\u000bV;E3\n\u0006Fl\u001bJ\u0011\bO;}#\u0011\u0012DTLp\nW@3Iz\u0011\u0010)";
        objectArray[72] = "\u001cN\u0017Gj\u0012CGZv\u0289/\u0005\u0007C\u001cn\u001fGU\u001b";
        objectArray[73] = "Tt;x\u001e%Sp6&uwNca9u&L{9>\u0014*Z~dC\u001ftN(tzOaQu\u0006";
        objectArray[74] = "\u001fSpS\u0006m@Z=b\u0156PDZ*]\u0005l\u0000N&\u001a";
        objectArray[75] = "b\b\u0017Q%`=\u0001Z`\u04cc]b\bL_sar\u0016\u0013\u001b";
        objectArray[76] = "koS\u0010\u000el:;\u0012\u0004\u007fhie\u0012\u00178x\u0000mT\u0000\u0013pzzP\u000b\u001c\u0016koS\u0010\u000el:;\u0012\u0004\u007f";
        objectArray[77] = "(;>C_0v7}Uo5 6a^\u0003\u0007tw=\u0005VPv o\u0000\u000b!6*{Io";
        objectArray[78] = "b1_\u0007\u0000\u0005r/\u0000C;Rd)\\@~Pp@[I]\u0006;|KW\u0002B\u0000";
        objectArray[79] = "6=\u0006KV\u0014:+\u0003\u0016+\u000fg=\u0000\u001d@\u0018C!\u0000t\u0017\rhz\u0019\u0015\u001b\u001bm'dHS\u001758\u0005DE\u0012hEX\fIJw$T\u001aL\u0017\n";
        objectArray[80] = "#\b3\u001aA7/\u001e6G<*e\u00114%\u0000.}O,D\f8x\u0012Q";
        objectArray[81] = "R*h\u0012q=^<mO\f \t\u0016mRa&%;q@\f`\u001605Pml\u00005h-";
        objectArray[82] = "\u0011>:^~'\u0015,(\fD,\u001f\"#R(\u001eKd~\rtI\u00029>Z.-\u0016'3\fD";
        objectArray[83] = "\u0015Gk\u001aB*\u0019QnG?7NtiLE\u0002SE`T?5WD4J\u00002P\u0000v%";
        objectArray[84] = "\u000fT@U>U\u0003BE\bCUHaG\u0012?E3@\u0019\u0010/RIW\u001d\u001b 4";
        objectArray[85] = " h)\u000eU\t$6)G(\u00112/|VMj/:rQYT<5(S(";
        objectArray[86] = "[.\u0019\u0000G2\u0004'T1\u0461\u000fVe[\tChSo@N";
        objectArray[87] = "\u0015%W\u000f\u0002F\te\u0005LnL\tfWwQ\t\u000fzY\u001a\u0003\\\n$:";
        objectArray[88] = "\u001c\u0006L\u007f\u0004\u001d\u0003^\u0007'n\u0005\u0003\u001cV|\u00027T]\n\"_`\u0004\u000eL*\u001cYT\u001bSwn";
        objectArray[89] = "\u0005\u0017\u000e\u0011+1[\u001bM\u0007\u001b4\r\u001aQ\fw\u0006Y[\rW!Q[\f_R\u007f \u001b\u0006K\u001b\u001b";
        objectArray[90] = "%6[\u0014\u0007N?4SRc@\" U\u00074\u0017|w\rk\u0004V&=\u000e\u0014^V/v";
        objectArray[91] = "\"&\u0001T\u000f6/5\u0012\u00053u(1\u0019\u0010^\u000f/:\u0004_A6\u007f/\u001b\u00023";
        objectArray[92] = "A\tOm\u0010=GM\u000edl\u01dd\u007fH\ri\u0002n\u0012\u001aXl\\\r";
        objectArray[93] = "5sCe@]8`P4|\u0002?q@_G\u000e<8X.\u0007\u0004(q<";
        objectArray[94] = "p-sg\u000bA/$>V\u0111|+$)i\b@o0%.";
        objectArray[95] = "\u000b\u001cvlD/X\u0015qy+x]\r.~W\u0016SG/uBt[\u00054f+*B\u0015tjJ&T\u0010)\u0017";
        objectArray[96] = "\fT\rTx\u0001\bU\u0003S\u0000Y\u0003P9[dE\b,X\fgV\u0006A\nYb\be";
        objectArray[97] = "6P)\u0015?U2\u000e)\\BW# t\\>GX\u0001*^.P\"\u0016.U!6";
        objectArray[98] = "\u0000\u0011m~0xBC5\u0014\"%\u0007wmp$%{\u0015|vf5\u001a\u0019js;H\u0011G~%+qARaxY";
        objectArray[99] = "_G8X-!\u001bS4\u001fCf\u000bC\u0001\u00068|\f^;\u0006?lfDe\u0006}`\u0007D&X'\u001d_G8X-!\u001bS4\u001fC";
        objectArray[100] = "\u0003;]\u0004jM\\2\u00105\u055apX2\u0007\niL\u001c&\u000bM";
        objectArray[101] = "CC\u001bH0~\u001b\u0004JX\n8\u0013\u0017\u0017Iv/\u0004#\u001bNv#\u0018\u0017\r2q;\u0015D\u001fRsy\u000e\u0015vXd8O\nO\bq'\u0012x";
        objectArray[102] = "\u0018\t\u001bQLa\u0015\u001a\b\u0000p8\u0016\u0000\"\u0006\u0000$\u007f\u0017_\u0011\u001c>\u0005\u0000[\u001a\u0013X";
        objectArray[103] = "?;7\t\u000bA(c&\u0019u\rC94\u0000J\\\"5\"\u0005\u0017!\u007f}.]\b@sk+\u0000u";
        objectArray[104] = "\u0003r\u001f\u0017(|A9HGCa\u0011~0\u00158u\u0015m\u0018\u0003C~\u001b\u007f\u001a\u0012'j\u0005rLx";
        objectArray[105] = "Z%\u000e\\AO\\aOU=\u04b2ddLXS\u001c\t6\u0019]\r\u007f";
        objectArray[106] = "\b'2s%\u0007\u0002y`}N\f\u001b?s/(\u001b:$l/\u000b\u0006\u0002!h9N\b\\:1+)\rV!vB";
        objectArray[107] = "\u001c\u0006wJ\u000b\u0018\u0018Xw\u0003v\u0012\u001eWO@\u001c\u0015K_>\u0000\u0016\u0001\u0002;#@\f\u0017\u0014A4D\u0007\u0018r";
        objectArray[108] = "k\u0018*/I*4\u0011g\u001e\u050e\u0017y\u000ejqNsm\u0010g'$x3\u0016/wC}9\rh\u001e";
        objectArray[109] = "Xjf\u0007neKe<\u0005\u001f2_t@\u0000c0Y\u0005gVpaZ}8V|&9i>\u0013s=C~:\u0018|[";
        objectArray[110] = "h\u00127>JStRe}&KyOZ}LL,G+=FXe#6}\\NsY!yWA\u0015";
        objectArray[111] = "#\u001a^\u0004\u000fiaH\u0006n\u001d4$d^\u000b\u000b\u00079YV\u0004\u00024XN\f\u0014\n?\"Y\b\u001f\u0005Y#\u001a^\u0004\u000fiaH\u0006n";
        objectArray[112] = "l\u0017Q\u0006|L6\u0017XMC]j\u0002P\u001a\u0014\b:S\bv&_q\tPF!L4W";
        objectArray[113] = "9N\u0001mB,fGL\\\u0387\u0011 \u0007U6F!bU\r";
        objectArray[114] = "+\u007f\u0016%e>$wL8\n47h})p67r&3s*%m\u001b?`5'\u0014";
        objectArray[115] = "\td\n\"\"SVmG\u0013\u01c3n\u0010-^y&^R\u007f\u0006";
        objectArray[116] = "P+\u001d,?A\u000f\"P\u001d\u03b1|IbIw;L\u000b0\u0011";
        objectArray[117] = "b\u0005\u000b_\u001exo\u0015\\\u0001gyo\u001e\u0019T i\u0006\u0015^F_na\u0010T]\u0018\u0007b\u0005\u000b_\u001exo\u0015\\\u0001g";
        objectArray[118] = "\u0003p\u0004\u000bu\u0019\u001f{^C\u001c\u0013\u0010\u0017\u0000@v\t\u001fw\u001aB~O";
        Object[] objectArray2 = objectArray;
        objectArray[119] = "tqkN[\u0012+x&\u007f\u01da//x1@X\u0013kl=\u0007";
    }

    private static Class calcClass_354(long l, long l2) {
        Class<?> clazz = null;
        int n = HashSetUtil.calcInt_423(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HashSetUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1062(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1063(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1064(long l, long l2) {
        int n = HashSetUtil.calcInt_423(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = HashSetUtil.calcClass_354(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HashSetUtil.calcClass_354(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HashSetUtil.calcField_1062(clazz3, string2, clazz2)) != null) {
                    HashSetUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HashSetUtil.calcField_1063(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HashSetUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HashSetUtil.calcClass_354(336891046457085L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1062(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1063(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1064(long l, long l2) {
        int n = HashSetUtil.calcInt_423(l, l2);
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
                clazz3 = HashSetUtil.calcClass_354(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HashSetUtil.calcClass_354(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HashSetUtil.calcMethod_1062(clazz, string, clazz2, n2, classArray2)) != null) {
                        HashSetUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HashSetUtil.calcClass_354(336891046457085L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HashSetUtil.calcMethod_1063(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HashSetUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HashSetUtil.calcClass_354(336891046457085L, 0L);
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

    private static MethodHandle calcMethodHandle_354(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == 'K' || c == '\u00f3' || c == '\u00aa') {
                field = HashSetUtil.calcField_1064(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HashSetUtil.calcMethod_1064(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 't' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_444(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HashSetUtil.calcMethodHandle_354(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_477(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HashSetUtil.class, "calcObject_443", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HashSetUtil.class, "calcInt_422", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HashSetUtil.class, "calcLong_18", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(HashSetUtil.class, "calcObject_444", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

