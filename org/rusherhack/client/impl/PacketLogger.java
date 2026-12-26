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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketType;
import org.rusherhack.client.FileInputStreamUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.BooleanSetting2;
import org.rusherhack.client.impl.BooleanSetting4;
import org.rusherhack.client.impl.BooleanSetting6;
import org.rusherhack.client.impl.BooleanSetting7;
import org.rusherhack.client.impl.CipherUtil26;
import org.rusherhack.client.impl.InputBuilderUtil;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class PacketLogger
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final StringSetting stringSetting;
    private final StringSetting stringSetting_1;
    private final BooleanSetting booleanSetting_4;
    private final HashMap<PacketType<?>, BooleanSetting> hashMap;
    private final BooleanSetting booleanSetting_5;
    public static PacketLogger packetLogger;
    private final HashMap<PacketType<?>, BooleanSetting> hashMap_1;
    private final BooleanSetting booleanSetting_6;
    private Logger logger;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onEnable() {
        block0: {
            long l = longValue ^ 0x1A6A961B3213L;
            if (!((Boolean)this.booleanSetting_3.getValue()).booleanValue()) break block0;
            PacketLogger packetLogger = this;
            packetLogger.logger = new InputBuilderUtil();
        }
    }

    private /* synthetic */ boolean lambda$new$2(BooleanSetting jsonSerializable) {
        long l = longValue ^ 0x729FDF62FC55L;
        PacketLogger packetLogger = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = packetLogger;
        return ((Setting)jsonSerializable2).getDisplayName().toLowerCase().contains(((String)((PacketLogger)jsonSerializable).stringSetting_1.getValue()).toLowerCase());
    }

    @Subscribe(priority=-10001, ignoreCancelled=true)
    private void setEventPacketSend(EventPacket$Send object) {
        long l = longValue ^ 0x3291B8AE5CC2L;
        PacketLogger packetLogger = object2;
        Object object2 = object;
        object = packetLogger;
        ((PacketLogger)object).setclass_2596(((EventPacket)object2).getPacket());
    }

    private void setString(String string) {
        block6: {
            Logger logger;
            block7: {
                PacketLogger packetLogger;
                int n;
                PacketLogger packetLogger2;
                block5: {
                    boolean bl;
                    block4: {
                        long l = longValue ^ 0x4AED4B84194BL;
                        packetLogger2 = packetLogger3;
                        PacketLogger packetLogger3 = Component.method_43470((String)string);
                        n = AutoEat.getInt_73();
                        bl = (Boolean)packetLogger2.booleanSetting_6.getValue();
                        if (n != 0) break block4;
                        if (bl) {
                            JsonConfigurationUtil.jsonConfigurationUtil.getCopyOnWriteArrayListManager().doclass_2561((Component)packetLogger3, RusherHackAPI.colors().primaryColor().getRealValue().getRGB(), Style.EMPTY, (int)longValue_1, (3 ^ 3) != 0);
                        }
                        ResizeableWindowUtil2.resizeableWindowUtil2.getRichTextView().add((Component)packetLogger3, -1);
                        packetLogger = packetLogger2;
                        if (n != 0) break block5;
                        bl = (Boolean)packetLogger.booleanSetting_3.getValue();
                    }
                    if (!bl) break block6;
                    packetLogger = packetLogger2;
                }
                logger = packetLogger.logger;
                if (n != 0) break block7;
                if (logger == null) break block6;
                logger = packetLogger2.logger;
            }
            logger.info(string);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isListening() {
        long l = longValue ^ 0x192E9A344C78L;
        int n = AutoEat.getInt_74();
        boolean bl = super.isListening();
        if (n == 0) return bl;
        if (!bl) return false;
        bl = Globals.Minecraft.method_1542();
        if (n == 0) return bl;
        if (bl) return false;
        return (4 ^ 5) != 0;
    }

    @Subscribe(priority=-1000, ignoreCancelled=true)
    private void setEventPacketReceive(EventPacket$Receive object) {
        long l = longValue ^ 0x6C7F1699DC33L;
        int n = AutoEat.getInt_74();
        PacketLogger packetLogger = object2;
        Object object2 = object;
        object = packetLogger;
        if (!((Boolean)((PacketLogger)object).booleanSetting.getValue()).booleanValue()) {
            return;
        }
        object2 = object2.getPacket();
        boolean bl = ((PacketLogger)object).hashMap.containsKey(object2.method_65080());
        if (n != 0) {
            if (!bl) {
                return;
            }
            bl = (Boolean)((PacketLogger)object).hashMap.get(object2.method_65080()).getValue();
        }
        if (bl) {
            object2 = CipherUtil26.calcString_855(object2, (Boolean)((PacketLogger)object).booleanSetting_5.getValue());
            super.setString((String)object2);
        }
    }

    public void setclass_2596(Packet<?> class_25962) {
        boolean bl;
        Object object;
        int n;
        block8: {
            block9: {
                block7: {
                    block6: {
                        long l = longValue ^ 0x3F1B560B8C52L;
                        n = AutoEat.getInt_73();
                        Packet<?> class_25963 = object;
                        object = class_25962;
                        class_25962 = class_25963;
                        bl = (Boolean)class_25962.booleanSetting_1.getValue();
                        if (n != 0) break block6;
                        if (!bl) break block7;
                        bl = class_25962.isListening();
                    }
                    if (n != 0) break block8;
                    if (bl) break block9;
                }
                return;
            }
            bl = class_25962.hashMap_1.containsKey(object.method_65080());
        }
        if (n == 0) {
            if (!bl) {
                return;
            }
            bl = (Boolean)class_25962.hashMap_1.get(object.method_65080()).getValue();
        }
        if (bl) {
            object = CipherUtil26.calcString_855(object, (Boolean)class_25962.booleanSetting_5.getValue());
            super.setString(object);
        }
    }

    private /* synthetic */ boolean lambda$new$1(BooleanSetting jsonSerializable) {
        long l = longValue ^ 0x37D0CA3D9653L;
        PacketLogger packetLogger = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = packetLogger;
        return ((Setting)jsonSerializable2).getDisplayName().toLowerCase().contains(((String)((PacketLogger)jsonSerializable).stringSetting.getValue()).toLowerCase());
    }

    public PacketLogger() {
        block5: {
            PacketType<?> class_91452;
            Map.Entry<PacketType<?>, Supplier<String>> entry;
            Iterator<Map.Entry<PacketType<?>, Supplier<String>>> iterator;
            Iterator<Map.Entry<PacketType<?>, Supplier<String>>> iterator2;
            int n;
            PacketLogger packetLogger;
            block4: {
                long l = longValue ^ 0x66AE25BB30DBL;
                packetLogger = this;
                int n2 = AutoEat.getInt_73();
                long cfr_ignored_0 = 0x28D1E9D7B1A41344L ^ l;
                long cfr_ignored_1 = 0x524ACEDF2B5EC89AL ^ l;
                super("PacketLogger", "Logs incoming and outgoing packets", ModuleCategory.PLAYER);
                PacketLogger packetLogger2 = packetLogger;
                long cfr_ignored_2 = 0xFC066FF8E25FABAL ^ l;
                packetLogger.booleanSetting_5 = new BooleanSetting("Verbose", (2 ^ 3) != 0);
                PacketLogger packetLogger3 = packetLogger;
                long cfr_ignored_3 = 0x1DFF395030960D21L ^ l;
                packetLogger2.booleanSetting_6 = new BooleanSetting("ChatOutput", 3 >> 1);
                PacketLogger packetLogger4 = packetLogger;
                long cfr_ignored_4 = 0x31D440264A1600E0L ^ l;
                packetLogger.booleanSetting_3 = new BooleanSetting("FileOutput", (2 & 5) != 0).onChange(object -> {
                    block0: {
                        long l = longValue ^ 0x453CAE8F4F34L;
                        PacketLogger packetLogger = object2;
                        Object object2 = object;
                        object = packetLogger;
                        if (!((ToggleableModule)object).isToggled()) break block0;
                        Object object3 = object;
                        ((PacketLogger)object3).logger = new InputBuilderUtil();
                    }
                });
                n = n2;
                PacketLogger packetLogger5 = packetLogger;
                PacketLogger packetLogger6 = packetLogger;
                PacketLogger packetLogger7 = packetLogger;
                long cfr_ignored_5 = 0x278560E149E621E5L ^ l;
                packetLogger7.booleanSetting = new BooleanSetting("Clientbound", (3 ^ 3) != 0);
                PacketLogger packetLogger8 = packetLogger;
                long cfr_ignored_6 = 0xF319629ADEC974CL ^ l;
                packetLogger6.booleanSetting_1 = new BooleanSetting("Serverbound", (2 & 5) != 0);
                PacketLogger packetLogger9 = packetLogger;
                long cfr_ignored_7 = 0x34B1613B98D434A9L ^ l;
                packetLogger8.booleanSetting_2 = new BooleanSetting4(packetLogger, "Toggle All", (Boolean)((3 & 4) != 0));
                PacketLogger packetLogger10 = packetLogger;
                long cfr_ignored_8 = 0x36FC413E81C6D2BFL ^ l;
                packetLogger6.booleanSetting_4 = new BooleanSetting6(packetLogger, "Toggle All", (Boolean)((3 ^ 3) != 0));
                PacketLogger packetLogger11 = packetLogger;
                long cfr_ignored_9 = 0x74CF8F02CC57F459L ^ l;
                packetLogger6.stringSetting = new StringSetting("Search", "");
                PacketLogger packetLogger12 = packetLogger;
                long cfr_ignored_10 = 0x439A99FF4394CC92L ^ l;
                packetLogger6.stringSetting_1 = new StringSetting("Search", "");
                PacketLogger packetLogger13 = packetLogger;
                packetLogger6.hashMap = new HashMap();
                PacketLogger packetLogger14 = packetLogger;
                packetLogger6.hashMap_1 = new HashMap();
                packetLogger5.logger = null;
                PacketLogger.packetLogger = packetLogger5;
                Setting[] settingArray = new Setting[3];
                settingArray[3 ^ 3] = packetLogger.booleanSetting_5;
                settingArray[4 ^ 5] = packetLogger.booleanSetting_6;
                settingArray[2] = packetLogger.booleanSetting_3;
                packetLogger5.registerSettings(settingArray);
                iterator = iterator2 = CipherUtil26.CONST_3210.entrySet().iterator();
                while (iterator.hasNext()) {
                    entry = iterator2.next();
                    class_91452 = entry.getKey();
                    JsonSerializable jsonSerializable = this = new BooleanSetting7(packetLogger, class_91452.id().method_12832(), (4 ^ 5) != 0, entry);
                    ((BooleanSetting)jsonSerializable).setVisibility(() -> packetLogger.lambda$new$1((BooleanSetting)jsonSerializable));
                    packetLogger.hashMap.put(class_91452, (BooleanSetting)this);
                    Setting[] settingArray2 = new Setting[5 >> 2];
                    settingArray2[2 & 5] = this;
                    packetLogger.booleanSetting.addSubSettings(settingArray2);
                    iterator = iterator2;
                    if (n == 0) {
                        continue;
                    }
                    break block4;
                }
                iterator = CipherUtil26.CONST_3211.entrySet().iterator();
            }
            Iterator<Map.Entry<PacketType<?>, Supplier<String>>> iterator3 = iterator2 = iterator;
            while (iterator3.hasNext()) {
                entry = iterator2.next();
                class_91452 = entry.getKey();
                JsonSerializable jsonSerializable = this = new BooleanSetting2(packetLogger, class_91452.id().method_12832(), 3 >> 1, entry);
                ((BooleanSetting)jsonSerializable).setVisibility(() -> packetLogger.lambda$new$2((BooleanSetting)jsonSerializable));
                packetLogger.hashMap_1.put(class_91452, (BooleanSetting)this);
                Setting[] settingArray = new Setting[3 >> 1];
                settingArray[5 >> 3] = this;
                packetLogger.booleanSetting_1.addSubSettings(settingArray);
                if (n == 0) {
                    iterator3 = iterator2;
                    continue;
                }
                break block5;
            }
            FileInputStreamUtil.setRunnable(() -> {
                long l = longValue ^ 0x6BC4893E9E0L;
                this.booleanSetting.getSubSettings().sort(Comparator.comparing(Setting::getDisplayName));
                this.booleanSetting_1.getSubSettings().sort(Comparator.comparing(Setting::getDisplayName));
            });
            PacketLogger packetLogger15 = packetLogger;
            PacketLogger packetLogger16 = packetLogger;
            PacketLogger packetLogger17 = packetLogger;
            packetLogger16.stringSetting.setParent(packetLogger17.booleanSetting);
            packetLogger16.booleanSetting_2.setParent(packetLogger.booleanSetting);
            packetLogger17.stringSetting_1.setParent(packetLogger.booleanSetting_1);
            packetLogger15.booleanSetting_4.setParent(packetLogger.booleanSetting_1);
            packetLogger15.stringSetting.setShouldSerialize(3 >> 2);
            packetLogger.booleanSetting_2.setShouldSerialize(3 >> 2);
            packetLogger.stringSetting_1.setShouldSerialize(3 >> 2);
            packetLogger.booleanSetting_4.setShouldSerialize((3 & 4) != 0);
            PacketLogger packetLogger18 = packetLogger;
            packetLogger18.booleanSetting.getSubSettings().add(3 ^ 3, packetLogger.booleanSetting_2);
            PacketLogger packetLogger19 = packetLogger;
            packetLogger18.booleanSetting.getSubSettings().add(5 >> 3, packetLogger19.stringSetting);
            packetLogger19.booleanSetting_1.getSubSettings().add(3 & 4, packetLogger.booleanSetting_4);
            packetLogger18.booleanSetting_1.getSubSettings().add(3 ^ 3, packetLogger.stringSetting_1);
            Setting[] settingArray = new Setting[2];
            settingArray[3 ^ 3] = packetLogger.booleanSetting;
            settingArray[2 ^ 3] = packetLogger.booleanSetting_1;
            packetLogger15.registerSettings(settingArray);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    PacketLogger.longValue = VectorUtil.calcUtil3_2(5576988558593085108L, 346980112667433466L, MethodHandles.lookup().lookupClass()).calcLong_10(65297487532310L);
                    PacketLogger.listOfObject = new Object[121];
                    PacketLogger.listOfString_2 = new String[121];
                    PacketLogger.doVoid_948();
                    PacketLogger.map = new HashMap<K, V>(13);
                    var5 = PacketLogger.longValue ^ 76807081148133L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[11];
                    var12_4 = 0;
                    var11_5 = "\u00f2\u00f3\u0084\u001f?\u00b0#\u00c7\u001c\u0098zR\u00a9\u008b\u00e9\u007f\u0017Y\u00af_\u00138\u009a\u00d6\u0097w\u00dcd\u000b\u00eaTU\u0010\u00fdnp\u009a\u00ae\u00c3\u009a\u00c9\u007fp)\u008b\u0093\u00cb\u00a5\u0016\u0010\u00b9\u00ab\"WPk^\u00da\u00e6d\u00dd\u00bfT\u0083\u008b\u0092 \u00e4\u00fa\u001a|\u0095\u001b\u00d5\u0018\u00a0s[\u00c0\u00ce\u00c7\u00fa\u0097\u00b8\u00d5\f\u008b\u0089\u001e\u00c2\u00ca&\u00f7yeL\u00d90!\u0010\u00c9\u00e9y\u00f15\f\u00beW\u00b9Xq\u00b0\u00d9\u00e6\u00df\u00bc\u0018\u0095\u00fc++kg:\u0016\u0000\u001a|\u00d5\u00b0V\u00b8\u00004\u0007Y\u00b7V\u00ean\u00d6 tp\u0096w\u00a3|\u001f)>\u0017T\u00c6\u00a4^\u00c9\u0085\u00b8\u00e3\u00bf\u0010\u001az\u00d36\u00d2\u00eeC\u00af\u0002\u0082\u00d6\u0097@>\u0002\u0005Y\u00a0/\u0093\u008eK#\u00a7\u008b\u00b4k\u00b0\u00d2+89\u00a6=\u00f5\u009f@)$\u0083]\u001e\u00b88\u00ff\u001e\u001f\u009cS\u00e6+*1\u0012\u0016\u001a\u00f1\u00ba\u009fr\u000f\u0085\u00b5\u0087\t\u00a1\u00e2G\u00fe\u0014\u00a5\u00df\u00ec\u00ca\u00f8Ox {\u008b\u0006\u00cbg\u000fs\u00f7Z~\u00bdk\u0085\"ZR\r\u00fe\u00beE\u001eag4\u00aa\u00cd\u0084\t\u00edU\u00bb\u0089";
                    var13_6 = "\u00f2\u00f3\u0084\u001f?\u00b0#\u00c7\u001c\u0098zR\u00a9\u008b\u00e9\u007f\u0017Y\u00af_\u00138\u009a\u00d6\u0097w\u00dcd\u000b\u00eaTU\u0010\u00fdnp\u009a\u00ae\u00c3\u009a\u00c9\u007fp)\u008b\u0093\u00cb\u00a5\u0016\u0010\u00b9\u00ab\"WPk^\u00da\u00e6d\u00dd\u00bfT\u0083\u008b\u0092 \u00e4\u00fa\u001a|\u0095\u001b\u00d5\u0018\u00a0s[\u00c0\u00ce\u00c7\u00fa\u0097\u00b8\u00d5\f\u008b\u0089\u001e\u00c2\u00ca&\u00f7yeL\u00d90!\u0010\u00c9\u00e9y\u00f15\f\u00beW\u00b9Xq\u00b0\u00d9\u00e6\u00df\u00bc\u0018\u0095\u00fc++kg:\u0016\u0000\u001a|\u00d5\u00b0V\u00b8\u00004\u0007Y\u00b7V\u00ean\u00d6 tp\u0096w\u00a3|\u001f)>\u0017T\u00c6\u00a4^\u00c9\u0085\u00b8\u00e3\u00bf\u0010\u001az\u00d36\u00d2\u00eeC\u00af\u0002\u0082\u00d6\u0097@>\u0002\u0005Y\u00a0/\u0093\u008eK#\u00a7\u008b\u00b4k\u00b0\u00d2+89\u00a6=\u00f5\u009f@)$\u0083]\u001e\u00b88\u00ff\u001e\u001f\u009cS\u00e6+*1\u0012\u0016\u001a\u00f1\u00ba\u009fr\u000f\u0085\u00b5\u0087\t\u00a1\u00e2G\u00fe\u0014\u00a5\u00df\u00ec\u00ca\u00f8Ox {\u008b\u0006\u00cbg\u000fs\u00f7Z~\u00bdk\u0085\"ZR\r\u00fe\u00beE\u001eag4\u00aa\u00cd\u0084\t\u00edU\u00bb\u0089".length();
                    var10_7 = 32;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = PacketLogger.calcString_954(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u009cI\u00a0\u00da\u00fe\u00d3\u0099\u0003H*y\u0096&\u00f1h\u00f6\u009e,\u00a0\u00acLY\u00ca\u00e8p\u0080(\u00d9z\u00fe\u00f3W\u0018\u00caN\u0096\u0017\u00c0m\u00dc\u0087&\u00863S\u00b6\u000eZGZ\u00e6\r#\u008e\u00a8H]";
                        var13_6 = "\u009cI\u00a0\u00da\u00fe\u00d3\u0099\u0003H*y\u0096&\u00f1h\u00f6\u009e,\u00a0\u00acLY\u00ca\u00e8p\u0080(\u00d9z\u00fe\u00f3W\u0018\u00caN\u0096\u0017\u00c0m\u00dc\u0087&\u00863S\u00b6\u000eZGZ\u00e6\r#\u008e\u00a8H]".length();
                        var10_7 = 32;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = PacketLogger.calcString_954(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            PacketLogger.listOfString = var14_3;
            PacketLogger.listOfString_1 = new String[11];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 7797332538091028261L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        PacketLogger.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        PacketLogger.listOfString[8] = "\u00f6\u008e+\u00fb\u0088\u00b0\u00f6eDV\u00a5\u00bd\u00c5\u00fdE\u0089";
        PacketLogger.listOfString_2[3] = "java/lang/Void";
        PacketLogger.listOfString_2[5] = "java/lang/Boolean";
        PacketLogger.listOfString_2[15] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_452(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_954(byte[] byArray) {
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

    private static String calcString_955(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7A58;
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
            PacketLogger.listOfString_1[n2] = PacketLogger.calcString_954(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1184(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PacketLogger.calcString_955(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1350(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1176(long l, long l2) {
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
            case 0 -> 32;
            case 1 -> 46;
            case 2 -> 41;
            case 3 -> 2;
            case 4 -> 52;
            case 5 -> 9;
            case 6 -> 10;
            case 7 -> 16;
            case 8 -> 18;
            case 9 -> 24;
            case 10 -> 62;
            case 11 -> 11;
            case 12 -> 60;
            case 13 -> 20;
            case 14 -> 54;
            case 15 -> 57;
            case 16 -> 30;
            case 17 -> 5;
            case 18 -> 15;
            case 19 -> 22;
            case 20 -> 51;
            case 21 -> 45;
            case 22 -> 13;
            case 23 -> 21;
            case 24 -> 33;
            case 25 -> 50;
            case 26 -> 49;
            case 27 -> 42;
            case 28 -> 31;
            case 29 -> 6;
            case 30 -> 27;
            case 31 -> 61;
            case 32 -> 40;
            case 33 -> 25;
            case 34 -> 23;
            case 35 -> 39;
            case 36 -> 35;
            case 37 -> 36;
            case 38 -> 12;
            case 39 -> 0;
            case 40 -> 59;
            case 41 -> 4;
            case 42 -> 8;
            case 43 -> 7;
            case 44 -> 47;
            case 45 -> 3;
            case 46 -> 48;
            case 47 -> 56;
            case 48 -> 29;
            case 49 -> 19;
            case 50 -> 53;
            case 51 -> 63;
            case 52 -> 26;
            case 53 -> 43;
            case 54 -> 55;
            case 55 -> 34;
            case 56 -> 17;
            case 57 -> 58;
            case 58 -> 37;
            case 59 -> 14;
            case 60 -> 38;
            case 61 -> 44;
            case 62 -> 28;
            default -> 1;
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
        PacketLogger.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_948() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\f\u0011*fy#\u0010\u000b(:c7\u0000\bc+g?\u0006\r9fj&\nM(>n8\u0017\u0010c&n\"\u0014\f?#%\u0013\u0015\u0006#<[7\u0000\b(<";
        objectArray[1] = "\u001a\"1_\u007f\u0014\u001a\"&\u0003s\u001b\u0000i&\u001ds\u000e\u0007\u0018wD+K";
        objectArray[2] = "2\"nc9\u0013.8l?#\u0007>;'.'\u000f8>}c\"\u000b-<'\u04ef";
        objectArray[3] = Void.TYPE;
        PacketLogger.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "\u0002&=E3e\u001e<?\u0019)q\u000e?t\b-y\b:.E(}\u001d8t\u0459";
        objectArray[5] = Boolean.TYPE;
        PacketLogger.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "\u0017\u001a@\u001f=2\u001c\u0015QP@*\u000f\u0012X\u0019";
        objectArray[7] = "/!: yg/!-|uh5j-bu}2\u001b\u007f;%";
        objectArray[8] = "\u0010>a\u001f`1\f$cCz%\u001c'(R}6\u001abuTf0\u0016\"a\u001fA!\u000b8o_u";
        objectArray[9] = "%TBZ\u0014/.[S\u0015u!%PWO";
        objectArray[10] = "XlOkF\u001dDvM7\\\tTu\u0006&[\u001aR0[ @\u001c^pOkv\u0007XrM$Z;Rj\\,Z\u000f";
        objectArray[11] = "9Mb7g\u0012'Exx\u0001\u0006 DY79";
        objectArray[12] = "\u001do}r%6\u001doj.)9\u0007$j0),\u0000U0m|j";
        objectArray[13] = "m\\n\"$xfS\u007fmH{hQ}\"d";
        objectArray[14] = "&dh:1w:~jf+c*}!w/k,x{:*o9z!\u020c";
        objectArray[15] = Integer.TYPE;
        PacketLogger.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "(8\b#\u0010_60\u0012lrC1-";
        objectArray[17] = "\t\u0012+\u0014\u001fp\u0017\u001a1[rj\u000e\u0003<\u0007Pq\f\u0001";
        objectArray[18] = "[o\u0017Xh<Eg\r\u0017 <_m\u0015P)'\u001fH\u0014W%=Xa\u000f";
        objectArray[19] = ":\u0004*g]v&\u001e(;Gb6\u001dc*Cj0\u00189gFn%\u001ac\u039a";
        objectArray[20] = "rC\u0013xa\tnY\u0011${\u001d~ZZ5\u007f\u0015x_\u0000xr\ft\u001f\u0001?=\u000bt_\u00109dRkX\u0011!=.tR\u001c\u0002v\u0004ig\u001d3d";
        objectArray[21] = "\u001d\u001bDMU*\u0001\u0001F\u0011O>\u0011\u0002\r\u0000K6\u0017\u0007WM\u0478";
        objectArray[22] = "67GwNt*-E+T`:.\u000e:Ph<+TwUl))\u000e\u02f2";
        objectArray[23] = "W!\u0012\u000e+jJ4J,jgR2";
        objectArray[24] = "\f ?\u0012Lf\u0010:=NVr\u00009v_Rz\u0006<,\u0012_c\n|+EMg\u0006?v\u007fQ\u007f\f +";
        objectArray[25] = "\u000e4yS\u007fD\u0012.{\u000feP\u0002-0\u001eaX\u0004(jSlA\bhm\u0018yE\b(ySN^\r)l.hE\u0015/p\u001a";
        objectArray[26] = "O\r@a)]S\u0017B=3IC\u0014\t,4ZEQK <OI\u0011@a\u0017GG\u0018B=";
        objectArray[27] = "x'\f\u0017>\u0019d=\u000eK$\rt>EZ \u0005r;\u001f\u0017-\u001c~{9L?\u0004r'#X/\u0007V\u0005\"";
        objectArray[28] = "3\u000b-9'93\u000b:e+6)@:{+#.1k\"|a";
        objectArray[29] = "0a)O\u001a\u00030a>\u0013\u0016\f**>\r\u0016\u0019-[hSBZ";
        objectArray[30] = "d5YlPGd5N0\\H~~N.\\]y\u000f\u001fw\u0005\u001d";
        objectArray[31] = "\u0003?\u007f\u0014('\u001f%}H23\u000f&6Y5 \tck_.&\u0005#\u007f\u0014\t&\u001e$v]\t7\u00189qT=";
        objectArray[32] = "\t\u0016}(\u001cO\u0002\u0019lgqK\u0002\u0005X,CV\u0006\u0019h,";
        objectArray[33] = "\u001fsG0[q\u0003iElAe\u0013j\u000e}Em\u0015oT0Ht\u0019/F{Hp\u0005sE0Dk\u0014tL{\u0007P\u001ffGrLe\u0012mESF`\u0005mE";
        objectArray[34] = "9s\u0001~2u\u0010J\u001dd0)\n^\rg{8\rM\u000b\"&>\u0016K\u0007b2u1Z\u001ax<5\u0005\u0004";
        objectArray[35] = "[\u0016\u0003i%6E\u001e\u0019&B7T\u0005\u0014|d1";
        objectArray[36] = "tIh-1%jArby%pKj%p>0jq#s5\u007fFM9o rA{>";
        objectArray[37] = "uH7\u001e\r\u0013iR5B\u0017\u0007yQ~S\u0013\u000f\u007fT$\u001e\u001e\u0016s\u00146U\u001e\u0012oH5\u001e\u0012\t~O<UQ+u^%\\\u001a";
        objectArray[38] = "ij6u\u0011l@S*o\u00130ZG:lX!]T<)\u0005'FR0i\u0011laC-s\u001f,U\u001d";
        objectArray[39] = "}o\u0007\u0017W\u001bcg\u001dX4\u000fg*4\u0018\r\u001cn";
        objectArray[40] = "\"\ns\u0015-g<\u0002iZPw<";
        objectArray[41] = "K\u00048Z'{U\f\"\u0015o{O\u0006:Rf`\u000f&!Uz{L\u0000<";
        objectArray[42] = "=dQjyY=dF6uV'/F(uC ^\u0017}\"\u0000";
        objectArray[43] = "'~8PNe;d:\fTq+gq\u001dPy-b+P\u0114";
        objectArray[44] = "\u001d[_'D@\u0016TNh8Y\u0019TH$\u0006I";
        objectArray[45] = "eo(\\M\ryu*\u0000W\u0019iva\u0011S\u0011os;\\^\bc3)\u0017^\f\u007fo*\\R\u0017nh#\u0017\u00115ey:\u001eZ;ki*\u0015P\ns";
        objectArray[46] = "\u001dV:c\u0002\f\u0001L8?\u0018\u0018\u0011Os.\u001c\u0010\u0017J)c\u0019\u0014\u0002Hs?\u0015\u0017\u0016A/c\u021d";
        objectArray[47] = "9_j]1Q%Eh\u0001+E5F#\u0010,V3\u0003n\u001c.I7Ci]&\\5H}\u0007*K8^#0,I;Lc\u0017\u0006\\5H}\u0007*K8";
        objectArray[48] = "\u001b(\u0014P\nd\u001b(\u0003\f\u0006k\u0001c\u0003\u0012\u0006~\u0006\u0012SOW";
        objectArray[49] = "s{\u0006:yLoa\u0004fcX\u007fbOwgPyg\u0015:jIu'&xd[}e\u0012";
        objectArray[50] = "d`p [J=;'$%\u0533]fu C\u001e2q78L";
        objectArray[51] = "*l\r\u0012+Cj<UQY]x{h\t>[qkh\u0004#G|cR\u001b4&)<RY$LxxUSY\u0019~9H\u001b<Y.a\u000bi";
        objectArray[52] = "4d!O%P#&9@\u001fD<!\u0006IxB51\u0006De^89<[r?mf<\u0019bU<\";\u0013\u001fZh!;\u0013pM*94)";
        objectArray[53] = "@!o~9?\u001c|<\u007fUf\u0011+\tr?T\u0010;.n3`\u0006G+a+cGx?a+c}}m662\u001e744l\u000f";
        objectArray[54] = "cIG!y<:\u0012\u0010%\u0007;Z\u0017B,f3?H\u0000-;Rg\u0013\n<f78Q\u000ba\u0007";
        objectArray[55] = "`\u0007DEtP<Z\u0017D\u0018\u000f0\u001d']|\u001d0aGHc\u001cl\u001bDX!\u0004]";
        objectArray[56] = "\u00198vuA\u0004\u001f\"4#>\u0478#x1$BB^5pt\u0002";
        objectArray[57] = "W5\u0019df$Q/[2\u0019\u0174mu^5eb\u00108\u001fe%";
        objectArray[58] = "\u0006fi\u000eq'\\'k|{ CDe\u0017w C\u001c5CkqE!3\u0018~u?";
        objectArray[59] = "*?&\u0005nTp#~\u0010\u0011\u0128\u001b$%M`\u0005%|{\u0007al";
        objectArray[60] = "7w)[93n,~_G\u00aa\u000e-v\u001b;#`t-L?";
        objectArray[61] = "oR\u0010\u0013QCeS\u0001\u000f/H9\u0004\n\u0012FD\u0000\n\n\u0002B\"bX\u000fORH3\u001c\bE/";
        objectArray[62] = "S\npfIH\nQ'b7\u04e9j\fufQ\u001c\u0005\u001b7~^";
        objectArray[63] = "\u0019A`c\u0012T\u0007D:j/\u0116wO*jR[\f@i9N6\u001eJa+F\bF\u0014+*/ROJ;3KKNKoZFQG\\8d\u001e\u000f\r]Qf\u0014WGP;7PPM-ke\u0016UJN!<\u0014\u000fw";
        objectArray[64] = "]i]6g5\u001d9\u0005u\u00157\u0004I\u0003$s?\u000f\u0002\u00182ok\u001b{\u0003#|/b=\bsn\"\u0007}X+-P";
        objectArray[65] = "\u007f2\u0003IdR&iTM\u001a\u01b2F0\u000e\baE<aOLy";
        objectArray[66] = "NhMw5\nM(Bh\u000b\u05343+Qz7\u0005\f8Y4jx\ti\u0011f6\u001bC0\u0013<\u000b";
        objectArray[67] = "7x}{EXn#*\u007f;\u0243\u000e$*9@Dkdza\u0003";
        objectArray[68] = "%i$S,79}nT\u001cS\u001fE\u000e$F\u000b%i$S,79}nT";
        objectArray[69] = "l.6?,05ua;R\u0389Ura}),021%j";
        objectArray[70] = ".$>r/gcen2\u0016wxc*\u007fMwb\u001f+6-jz&=~r}\u001e";
        objectArray[71] = "iQ&*U oKd|*\u0565S\u0018ej\u0016%n\u001e>\u007f\u0012_o\u001a;%W5>^</*c/Ya%@gcL'\u0015";
        objectArray[72] = "\u0000B~^\u0000 \u0006FrSz\u0268\u007f\u001ch\u0016A}\u0015\u0018$\u0003\u0007MC\\lUJ'G\u0010y\u0013z";
        objectArray[73] = "X\u0018KX\u0015J\r\u0011\u001f\u0006(Z^D.\bO\u0003CA\u0010P\u0011IB(\u0010\u001dSO\u0003R\u0013\r\u0011W2\u0012\u0011XK\u000eQXHZ\u00113";
        objectArray[74] = "\u001b0\u0010*J\u0017GmC+&HK*v&L|K*Q:@H]VGkC\u001e\u001b/\u0012b\u0017@&";
        objectArray[75] = "_t;s#XUu*o]G\u0007!8r\u001aWny~~mD\u0004(:yg9_t;s#XUu*o]";
        objectArray[76] = "\u0000\u0002C|\u0006)\u0007\u0017B/}h\u001a\nJz\u0007a+\fKt\u0007\u0010\u0000\u000bV/\r`]\u0015\u0013,}";
        objectArray[77] = "\bl\r\u0004ZoE-]Dc}U+cF\u001fiDf\u0019E\u000f+\\W]\u0004\u0018n\t-^\u0014Zv8";
        objectArray[78] = "|*\u0016CV^%qAG(\u0251EvA\u0001SB 6\u0011Y\u0010";
        objectArray[79] = "C\\~\u0000\u00128G\u0010kF\".\u0018daDO(4I}V\"n\u0003X=\u000bHjOM{;";
        objectArray[80] = "\u0001\u00075<7\u0000LFe|\u000e\u0016VZ')o\u001bJ\u007f61\u000eCMG'qt@]\u0005?@2FP\f&*c\u0002W\u0006[";
        objectArray[81] = "X\u0013j`Cs\u0001H=d=\u0271aIic\u0001g\\O2v\u0005\u001d[Oo\u007f\u0000~\u0011\u0016m%=";
        objectArray[82] = "\n\f[u<;\u0013\rZ!U1\u000fYXs\u0002eR\u000f\u0002'U;VSVv1\"WR\u0002";
        objectArray[83] = "u;(?\u007f3 p01\u0019\u039e\u001bok-r0~: 5|";
        objectArray[84] = "w5\u0017v\f=.n@rr\u0203Ni@4\t!+)\u0010lJ";
        objectArray[85] = "3Wbe\u001a.4\u0006chy62Q\u0001w\u0002o#PzxA<?=hrI.7\u00030,\u0003/^\u0007>,\u001ab=Mg.@_";
        objectArray[86] = "viQ~\u0002J;(\u0001>;O;.?<GL:cE?W\u000e\"R\u0001~@Kw(\u0002n\u0002SFlCyG\u0006<oS;_7";
        objectArray[87] = "0pn\u000f\u0002_5vh\u0001|\u01fa\\d;\b\fL-cj\t\u0001/";
        objectArray[88] = "mfM\u0016\u0000\u00184=\u001a\u0012~\u0408T9\r\u0012EF>=A\u0007\u0003vn:H\tC\u0015$cJS~";
        objectArray[89] = "Y}flI<\f6~b/\u05077)s6\u0016dU7vl\u001fY";
        objectArray[90] = "\u0000dnYYhY?9]'\u028797iK[?Dz(\u001b\u001b";
        objectArray[91] = "\u0006z{\r\u0011\u0018_!,\to\u0156?&,O\u0014\u0004Zf|\u0017W";
        objectArray[92] = "oL\ru\\}>\rIm%fh\u0013W\u000e\u0019{vF\u0000d\u001d7c\u000004\u001a>m@S~C<7}";
        objectArray[93] = "6o\"i\u0013\u00102\u007fryq\u001c0w$o\nw7z/z\nN0o.)q";
        objectArray[94] = "\u0005)Di!\u0006[-I!F\t\u000f<Q\u0019x\u0013\u00190\u001cc{\u0003[(-";
        objectArray[95] = "IN\u00198vBO\u0015\f<\f\u001a\u001d\r\u0006c`(NL^44\u007f@\u000f\u0001jf\u0002\u0014\u0013Y;\f";
        objectArray[96] = "&jA\u000b_$))\u0012\u00172:)m\u0011\u0011^\bx*MI\n_xm\tM\u00025|!\u001c\u000b2<>*K\u0018U>-u\u0013v";
        objectArray[97] = "\b2\u001e-\u0019\u0011HbFnk\u000fZ%~7\u0010\u0015]8D7\u0017\u00057!N3\u0004\u0012U9Z1\u0001t\b2\u001e-\u0019\u0011HbFnk";
        objectArray[98] = "V_\u0007h\u00114\u001fX\u0007n $CKXv\\3T\u007fTq\\?HKB\rY0PH\u00032M0PH97\u001fgM\u0019Z}Fe\u0017$";
        objectArray[99] = "W<iT_,P&9\u0006:\"@!G[KM\u0013!\u007fJ\u000b7\u00101=R:";
        objectArray[100] = "@\r4N\u001a\u0017\u001d\u0013qMj\bM\u0011\u0017\u001f\u0003\u0003~\u0004)\u000f\u0007gO\u000e(\u001fZ\\\u0018\t+\bj";
        objectArray[101] = "%F\"?\u001e7y\u001bq>r|u\\G'\bj~\\\u001fs\u0014:iL//Iih %qKd%Co(I>\u0018";
        objectArray[102] = "p\u0003R\u0005\u001fZu\u0005T\u000ba\u019b\u001c\u0016\u0014^\u0005Tl\u0013\u0012X\u000b";
        objectArray[103] = "D\f\rA\f\u0007\u001a\b\u0000\tk\u000eJ\u0012\"\\\u001b\u0012#U_P[\u0013I\u0004\u001bWQn";
        objectArray[104] = "r\u001cxN~5dT'Y\u001amuI9Wfks$$[s|nMz_~4\t";
        objectArray[105] = "v!:>U|es89+ck2ccGQ?s?>+:=/3yAky(9\u0004";
        objectArray[106] = "03lf%\u0006&;}<K\f!!o8'>ug?dqip!wd{\u0003tmb\"K";
        objectArray[107] = "Ql\u0015M(%\u000bpMXW\u03d7`w\u0016\u0005&t^/HO'\u001d";
        objectArray[108] = "\rBH'\u00023T\u0019\u001f#|\u01184\u001e\u001fe\u0007/Q^O=D";
        objectArray[109] = "#Uj8!R\u007f\b99M\rsO\u001b(6\u001azZ&\u000f$\u0007s3k55Y.Yoy \u001f\u001e";
        objectArray[110] = "Q/e0z_\u0006(f'J\u000bS0Z\u0012\u0000dW+0,#Z\u000fuz-J";
        objectArray[111] = "\u0016tp\u0005EABh(T/WAoo<\u0015\u0006\u001d3\u0017\u0017A_\u001fdx\u0001INE\n";
        objectArray[112] = "SV\u0016\u001d'Q\n\rA\u0019Y\u017ej\nA_\"M\u000fJ\u0011\u0007a";
        objectArray[113] = "e!\u001e\fpW<zI\b\u000eX'\u0006C\u000brT:#D\u001f\u000e\u0005g#\u0012\rdT#$\u0018p";
        objectArray[114] = "^W\u007f\r\u001a\b\u0007\f(\td\u0209g\u0004x\u001f\u0018_\u001aI9OX";
        objectArray[115] = "jXW\u0014W3n\u0014BRg21BSF\u0006?-$JK\u001ed(\u001c\u0012\u001f\u000e;V\u0018\u0014NW$<IPI]Y";
        objectArray[116] = "\u0015YB70}\nL\u001cyBe\bo\u0019'-`\u001e_~tyeCN\u0014%=bI3";
        objectArray[117] = "\u0007X6: x\u0011\n92Y)\u000b\u000206##\n\bH4(>\u0003\u0003*32)\u0013g#`''\u0015]52(/l";
        objectArray[118] = "\u000b`fLqV\ta~I\u0018\u0011t&kT#\r\u001e\"'Ae=Hfo\u0017(WL*zQ\u0018";
        objectArray[119] = "aYyT\u001f\foZ!\u0015/V{9n\u0001\u0016\tnC}S\u0014\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[120] = "\u0015\u0015:/k\u0006@\u001cnqV\u0004\u0018_#\u0016=@\u0001@&,+\u0012\u000eH_,iF\u001c\u0018<f0DF%";
    }

    private static Class calcClass_848(long l, long l2) {
        Class<?> clazz = null;
        int n = PacketLogger.calcInt_1176(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PacketLogger.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2544(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2545(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2546(long l, long l2) {
        int n = PacketLogger.calcInt_1176(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PacketLogger.calcClass_848(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PacketLogger.calcClass_848(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PacketLogger.calcField_2544(clazz3, string2, clazz2)) != null) {
                    PacketLogger.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PacketLogger.calcField_2545(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PacketLogger.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PacketLogger.calcClass_848(693429840404553L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2544(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2545(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2546(long l, long l2) {
        int n = PacketLogger.calcInt_1176(l, l2);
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
                clazz3 = PacketLogger.calcClass_848(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PacketLogger.calcClass_848(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PacketLogger.calcMethod_2544(clazz, string, clazz2, n2, classArray2)) != null) {
                        PacketLogger.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PacketLogger.calcClass_848(693429840404553L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PacketLogger.calcMethod_2545(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PacketLogger.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PacketLogger.calcClass_848(693429840404553L, 0L);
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

    private static MethodHandle calcMethodHandle_848(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == '\u00a3' || c == 'X' || c == '\u00cd') {
                field = PacketLogger.calcField_2546(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PacketLogger.calcMethod_2546(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1185(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PacketLogger.calcMethodHandle_848(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1351(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PacketLogger.class, "calcObject_1184", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PacketLogger.class, "calcObject_1185", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

