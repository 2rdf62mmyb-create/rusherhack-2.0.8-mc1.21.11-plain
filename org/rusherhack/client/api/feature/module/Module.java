/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.module;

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
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Module
implements IModule,
EventListener,
ILoggable,
Globals {
    private final String string;
    private final List<String> list;
    private boolean boolValue;
    private boolean boolValue_1;
    private final List<Setting<?>> list_1;
    public final ILogger logger;
    private boolean boolValue_2;
    private final ModuleCategory moduleCategory;
    private String string_1;
    private String string_2;
    private boolean boolValue_3;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean isListening() {
        long l = longValue ^ 0x277C6730E3DEL;
        return this.boolValue_1;
    }

    public void setListening(boolean bl) {
        long l = longValue ^ 0x661370F6DA3EL;
        boolean bl2 = bl;
        Module module = this;
        module.boolValue_1 = bl2;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x2573F07BC3E7L;
        return this.string;
    }

    public AbstractCommand createCommand() {
        return new ModuleCommand(this);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isDrawn() {
        long l = longValue ^ 0x264AB1B99DDAL;
        Setting[] settingArray = Module.getSettingArray_2();
        boolean bl = this.isHidden();
        if (settingArray == null) return bl;
        if (bl) return false;
        bl = this.boolValue_3;
        if (settingArray == null) return bl;
        if (!bl) return false;
        return (3 & 5) != 0;
    }

    public Module(String string, String string2, ModuleCategory iReferenceable) {
        long l = longValue ^ 0x64ABC0A1D9C7L;
        Module module = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = module;
        Setting[] settingArray = Module.getSettingArray_2();
        IReferenceable iReferenceable3 = iReferenceable;
        IReferenceable iReferenceable4 = iReferenceable;
        IReferenceable iReferenceable5 = iReferenceable;
        ((Module)iReferenceable5).list = new ArrayList<String>();
        ((Module)iReferenceable).boolValue_2 = 5 >> 3;
        ((Module)iReferenceable).boolValue_3 = 3 >> 1;
        ((Module)iReferenceable4).boolValue = ((Module)iReferenceable).boolValue_3;
        ((Module)iReferenceable4).boolValue_1 = 4 ^ 5;
        IReferenceable iReferenceable6 = iReferenceable;
        ((Module)iReferenceable3).list_1 = new ArrayList();
        ((Module)iReferenceable3).string = ((Module)iReferenceable3).string_1 = string;
        Setting[] settingArray2 = settingArray;
        IReferenceable iReferenceable7 = iReferenceable;
        IReferenceable iReferenceable8 = iReferenceable;
        ((Module)iReferenceable8).string_2 = string2;
        ((Module)iReferenceable8).moduleCategory = iReferenceable2;
        ((Module)iReferenceable7).logger = RusherHackAPI.createLogger(((Module)iReferenceable7).string);
        String[] stringArray = new String[5 >> 2];
        stringArray[3 & 4] = ((Module)iReferenceable).string;
        ((Module)iReferenceable7).addAliases(stringArray);
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    @Override
    public String getReferenceKey() {
        long l = longValue ^ 0x56BE7FAAD20BL;
        long cfr_ignored_0 = 0x54E4664178929FE9L ^ l;
        return "feature.module." + IModule.super.getReferenceKey();
    }

    public Module(String string, ModuleCategory iReferenceable) {
        Module module = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = module;
        super(string, "", (ModuleCategory)iReferenceable2);
    }

    @Override
    public void setDrawn(boolean bl) {
        long l = longValue ^ 0x1E737FCBE51AL;
        boolean bl2 = bl;
        Module module = this;
        module.boolValue_3 = bl2;
    }

    @Override
    public ModuleCategory getCategory() {
        long l = longValue ^ 0x10CB035101EFL;
        return this.moduleCategory;
    }

    public void sendNotification(NotificationType notificationType, Component class_25612, int n) {
        block0: {
            long l = longValue ^ 0x2600401176E5L;
            int n2 = n;
            Module module = this;
            if (!module.shouldNotify()) break block0;
            RusherHackAPI.getNotificationManager().send(notificationType, module.getName(), class_25612, n2);
        }
    }

    public void sendNotification(NotificationType notificationType, Component object) {
        block0: {
            long l = longValue ^ 0x434866B07374L;
            Module module = module2;
            Module module2 = object;
            object = module;
            if (!((Module)object).shouldNotify()) break block0;
            RusherHackAPI.getNotificationManager().send(notificationType, ((Module)object).getName(), (Component)module2);
        }
    }

    @Override
    public void sendNotification(NotificationType notificationType, String string, int n) {
        block0: {
            long l = longValue ^ 0x236B2CB527D2L;
            int n2 = n;
            Module module = this;
            if (!module.shouldNotify()) break block0;
            RusherHackAPI.getNotificationManager().send(notificationType, module.getName(), string, n2);
        }
    }

    public void addAliases(String ... stringArray) {
        long l = longValue ^ 0x77B6D9B59882L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.list.addAll(Arrays.asList(stringArray3));
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x59FDE461A5A7L;
        return this.string_1;
    }

    @Override
    public JsonElement serialize() {
        block3: {
            long l = longValue ^ 0x75AEAC8A4588L;
            Module module = module2;
            Module module2 = new JsonObject();
            Setting[] settingArray = Module.getSettingArray_2();
            long cfr_ignored_0 = 0x19AD27FD4813ED64L ^ l;
            long cfr_ignored_1 = 0x302E50934BFD6F9CL ^ l;
            Module module3 = module2;
            long cfr_ignored_2 = 0x150146C890C64C6EL ^ l;
            module3.addProperty("name", module.string);
            module3.addProperty(PlayerMessage.calcString_112("%\u001a \u001f/"), module.boolValue_3);
            Module module4 = module;
            module3.addProperty(BlockReference.calcString_20("\u00008\u001a>\b>\r6\u001a>\u00019\u001d"), module4.boolValue);
            if (!module4.list_1.isEmpty()) {
                JsonArray jsonArray = new JsonArray();
                Iterator<Setting<?>> iterator = module.list_1.iterator();
                block0: while (true) {
                    boolean bl = iterator.hasNext();
                    while (bl) {
                        Setting<?> setting = iterator.next();
                        bl = setting.shouldSerialize((3 & 4) != 0);
                        if (settingArray == null) continue;
                        if (!bl) continue block0;
                        jsonArray.add(setting.serialize());
                        if (settingArray == null) break block0;
                        continue block0;
                    }
                    break;
                }
                long cfr_ignored_3 = 0x3626F6BE333EB50L ^ l;
                module2.add("settings", (JsonElement)jsonArray);
            }
            if (!Setting.isEnabled_2549()) break block3;
            Module.setSettingArray_2(new Setting[2]);
        }
        return module2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean deserialize(JsonElement var1_1) {
        block20: {
            block23: {
                block24: {
                    block21: {
                        block22: {
                            var2_2 = Module.longValue ^ 23433566373438L;
                            var4_3 = Module.getSettingArray_2();
                            v0 = this;
                            this = var1_1;
                            var1_1 = v0;
                            v1 = this.isJsonObject();
                            if (var4_3 == null) break block21;
                            if (!v1) break block22;
                            v2 = this;
                            if (var4_3 == null) break block23;
                            if (!v2.isJsonNull()) break block24;
                        }
                        v1 = false;
                    }
                    return v1;
                }
                v2 = this;
            }
            this = v2.getAsJsonObject();
            8370510715487909254L ^ var2_2;
            v3 = this.has("name");
            if (var4_3 != null) {
                if (!v3) {
                    return 3 >> 2;
                }
                6680796169899528340L ^ var2_2;
                v3 = this.has("hidden");
            }
            if (var4_3 == null) ** GOTO lbl50
            if (v3) {
                8006773487103828900L ^ var2_2;
                v4 = this.get("hidden").getAsBoolean();
                if (var4_3 != null) {
                    v4 = v4 == 0 ? 4 ^ 5 : 0;
                }
                var1_1.boolValue_3 = v4;
                v5 = this;
            } else {
                7497998256130979999L ^ var2_2;
                v3 = this.has("drawn");
lbl50:
                // 2 sources

                if (v3) {
                    1825874525161907169L ^ var2_2;
                    var1_1.boolValue_3 = this.get("drawn").getAsBoolean();
                }
                v5 = this;
            }
            163708944829353727L ^ var2_2;
            v6 = v5.has("notifications");
            if (var4_3 != null) {
                if (v6) {
                    8810788792195683308L ^ var2_2;
                    var1_1.boolValue = this.get("notifications").getAsBoolean();
                }
                2986336333995173318L ^ var2_2;
                v6 = this.has("settings");
            }
            if (var4_3 != null) {
                if (v6) {
                    6362066359837649524L ^ var2_2;
                    this = this.get("settings").getAsJsonArray().iterator();
                    block0: while (true) {
                        v7 = this;
                        while (v7.hasNext()) {
                            v8 = (JsonElement)this.next();
                            if (var4_3 != null) {
                                v6 = v8.isJsonObject();
                                if (var4_3 == null) break block20;
                                if (!v6) {
                                    v7 = this;
                                    continue;
                                }
                                294021541071887706L ^ var2_2;
                                v8 = var5_4.getAsJsonObject().get("name");
                            }
                            var6_5 = v8.getAsString();
                            v9 = var6_5 = var1_1.getSetting((String)var6_5);
                            if (var4_3 != null) {
                                if (v9 == null) continue block0;
                                v9 = var6_5;
                            }
                            v9.deserialize(var5_4);
                            if (var4_3 == null) break block0;
                            continue block0;
                        }
                        break;
                    }
                }
                v6 = true;
            }
        }
        return v6;
    }

    @Deprecated(forRemoval=true)
    public void setNotifications(boolean bl) {
        long l = longValue ^ 0x3CDBB09177B8L;
        boolean bl2 = bl;
        Module module = this;
        module.setNotify(bl2);
    }

    @Override
    public void sendNotification(NotificationType notificationType, String object) {
        block0: {
            long l = longValue ^ 0x7D61B2F70C57L;
            Module module = object2;
            Object object2 = object;
            object = module;
            if (!((Module)object).shouldNotify()) break block0;
            RusherHackAPI.getNotificationManager().send(notificationType, ((Module)object).getName(), (String)object2);
        }
    }

    @Override
    public ILogger getLogger() {
        long l = longValue ^ 0x84A487792A4L;
        return this.logger;
    }

    @Override
    public String getDescription() {
        long l = longValue ^ 0x6A013DE88D9L;
        return this.string_2;
    }

    @Override
    public boolean isHidden() {
        long l = longValue ^ 0x2F50F7F267E0L;
        return this.boolValue_2;
    }

    @Override
    public List<Setting<?>> getSettings() {
        long l = longValue ^ 0x4AAF9FC57145L;
        return this.list_1;
    }

    public boolean shouldNotify() {
        long l = longValue ^ 0x38A30CB93BB6L;
        return this.boolValue;
    }

    public void setDescription(String object) {
        long l = longValue ^ 0x4D5FCACC63FFL;
        Module module = object2;
        Object object2 = object;
        object = module;
        ((Module)object).string_2 = object2;
    }

    @Override
    public void registerSettings(Setting<?> ... settingArray) {
        Setting<?>[] settingArray2 = settingArray3;
        Setting<?>[] settingArray3 = settingArray;
        settingArray = settingArray2;
        IModule.super.registerSettings(settingArray3);
    }

    public void setHidden(boolean bl) {
        long l = longValue ^ 0x7E4958FAF5CL;
        boolean bl2 = bl;
        Module module = this;
        module.boolValue_2 = bl2;
    }

    @Deprecated(forRemoval=true)
    public boolean areNotificationsEnabled() {
        long l = longValue ^ 0x169C5328AC46L;
        return this.shouldNotify();
    }

    public void setNotify(boolean bl) {
        long l = longValue ^ 0x6B09458E485EL;
        boolean bl2 = bl;
        Module module = this;
        module.boolValue = bl2;
    }

    @Override
    public String[] getAliases() {
        long l = longValue ^ 0xCF629F5E646L;
        return this.list.toArray(new String[3 ^ 3]);
    }

    public void setDisplayName(String object) {
        long l = longValue ^ 0x62F21CDAFFCAL;
        Module module = object2;
        Object object2 = object;
        object = module;
        ((Module)object).string_1 = object2;
        String[] stringArray = new String[3 & 5];
        stringArray[3 >> 2] = object2;
        ((Module)object).addAliases(stringArray);
    }

    public static void setSettingArray_2(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_2() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Module.longValue = VectorUtil.calcUtil3_2(4773013650861944106L, -2152244143016086010L, MethodHandles.lookup().lookupClass()).calcLong_10(53858315846712L);
                var9 = Module.longValue ^ 108770950095884L;
                Module.listOfObject = new Object[88];
                Module.listOfString_2 = new String[88];
                Module.doVoid_88();
                Module.map = new HashMap<K, V>(13);
                Module.setSettingArray_2(new Setting[1]);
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
                var7_3 = new String[15];
                var5_4 = 0;
                var4_5 = "H\u008a\u00eb\u00cf\u0002\u00ea\u009a\u00d0E\u00e2\u00cbT\u00ce\u00f4z\u00cc\u0010\u00fb\u00c0\u00f8\u00b3\u00e8\u00c4\u00ff\u00f6\u00c8G\u00e3F\u0083\u00d5\u0006\u00f2 \u00f9J\u00f4\u00b6\u00e6\u0011\u00a0\u0017\u00d9\u0017C\u0084s@\r\r\u008c(Z\u00d2\u0087,\u0085\f\u0000\u0005\u008fi\u0010k\u00c1T \u001b\u009b\u0092\u00e6\u00b4\u001a>\u0095v\u0080\u00ab\u0096\u00ddf\u00d4\u00dd\rF0\u0006\u0003\t\u0001]\u00a4\u00dbTN(\\TP\u0010\u00b1\u00c0#\u001d\u0000\u00e8Bo\f\u00a8\u00eb\u001f\u00dbp\u009d\u00f4 \u00fa\u00f1\u00fb9\u00b7\u00fe\u0006\u00a6\u0017\u00b3\u00a3\u00d9\u00a1(\u00e8\u00c8\u00ea\u00c6P\u00aeQ@\u0018j\u00cc\u00f7vE\u008bq\u001a\u00b5 \u00cf\u00b5?T?\u00baW\u00de\u00b0\u001e'\u00b31K'\u00d1\u0002\u0085\u0002Q&\r\u00a65\u00baQ\u008b\u00e7\u00fc\u00f9\u009f\u00c2\u0010&}?a\u00ce\u00d8\u0082N\u0000,{j\"4\u00f0{\u0010\u00cb\u00be\u0094\u00e4\u0003\u0085\u001eR\u00abnu\u00ba\u00b2\u001b\u00bbj \u00c0\u00b2\u00a3\u00fa8n\u00ef}\u00b8\u008cd}\u008d\u001c\u00dd.\u00dd}\u008b]h\u00b0\u00c1't5\u00d5\u00c1\u00dc\t|\u00d7\u0018\u00fb\u00afbu\u00f8\b\u0018S\u00d4\u00b0o\u00fa\u00c1\u0003\u00dc}\u0002\u00d0\u00e5\u00d7\u00b8\u0095}4\u0010\u001b \u00bc\u00c4\u00c6\u00df\u00c2\u009d6\u0090=!\u00e2uU\u00e8\u0010\u0096\u00e9\u0083\u0011\u009c\u00ab\u001a`\u0019Uy \u008a\u0019\u00da\u00f5";
                var6_6 = "H\u008a\u00eb\u00cf\u0002\u00ea\u009a\u00d0E\u00e2\u00cbT\u00ce\u00f4z\u00cc\u0010\u00fb\u00c0\u00f8\u00b3\u00e8\u00c4\u00ff\u00f6\u00c8G\u00e3F\u0083\u00d5\u0006\u00f2 \u00f9J\u00f4\u00b6\u00e6\u0011\u00a0\u0017\u00d9\u0017C\u0084s@\r\r\u008c(Z\u00d2\u0087,\u0085\f\u0000\u0005\u008fi\u0010k\u00c1T \u001b\u009b\u0092\u00e6\u00b4\u001a>\u0095v\u0080\u00ab\u0096\u00ddf\u00d4\u00dd\rF0\u0006\u0003\t\u0001]\u00a4\u00dbTN(\\TP\u0010\u00b1\u00c0#\u001d\u0000\u00e8Bo\f\u00a8\u00eb\u001f\u00dbp\u009d\u00f4 \u00fa\u00f1\u00fb9\u00b7\u00fe\u0006\u00a6\u0017\u00b3\u00a3\u00d9\u00a1(\u00e8\u00c8\u00ea\u00c6P\u00aeQ@\u0018j\u00cc\u00f7vE\u008bq\u001a\u00b5 \u00cf\u00b5?T?\u00baW\u00de\u00b0\u001e'\u00b31K'\u00d1\u0002\u0085\u0002Q&\r\u00a65\u00baQ\u008b\u00e7\u00fc\u00f9\u009f\u00c2\u0010&}?a\u00ce\u00d8\u0082N\u0000,{j\"4\u00f0{\u0010\u00cb\u00be\u0094\u00e4\u0003\u0085\u001eR\u00abnu\u00ba\u00b2\u001b\u00bbj \u00c0\u00b2\u00a3\u00fa8n\u00ef}\u00b8\u008cd}\u008d\u001c\u00dd.\u00dd}\u008b]h\u00b0\u00c1't5\u00d5\u00c1\u00dc\t|\u00d7\u0018\u00fb\u00afbu\u00f8\b\u0018S\u00d4\u00b0o\u00fa\u00c1\u0003\u00dc}\u0002\u00d0\u00e5\u00d7\u00b8\u0095}4\u0010\u001b \u00bc\u00c4\u00c6\u00df\u00c2\u009d6\u0090=!\u00e2uU\u00e8\u0010\u0096\u00e9\u0083\u0011\u009c\u00ab\u001a`\u0019Uy \u008a\u0019\u00da\u00f5".length();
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
                    var7_3[var5_4++] = Module.calcString_38(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00c6gz\u00ef\u00b4\u00daM\u008a\u0089\u00ff\u00fa+[8\u00a9v\u00db\u00b5\u0001\u001b\u00e4y\u001f\u0090v\"\u00f9\u00b8\u00bd\u00d5\u0017\u00af\u0010\u009f\u0006\u0087B\u009cq\u00928\u0004t:y9\u00e3\u00fa\u009e";
                    var6_6 = "\u00c6gz\u00ef\u00b4\u00daM\u008a\u0089\u00ff\u00fa+[8\u00a9v\u00db\u00b5\u0001\u001b\u00e4y\u001f\u0090v\"\u00f9\u00b8\u00bd\u00d5\u0017\u00af\u0010\u009f\u0006\u0087B\u009cq\u00928\u0004t:y9\u00e3\u00fa\u009e".length();
                    var3_7 = 32;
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
                    var7_3[var5_4++] = Module.calcString_38(var8_9).intern();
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
        Module.listOfString = var7_3;
        Module.listOfString_1 = new String[15];
        Module.listOfString[0] = "0\n\u0085\u009a\u00afr\u00d0\u008f";
        Module.listOfString[2] = "F\u00f3\u00d0\u008cg\u0091p\u009a\u00a7%\u00f9y\u00a1\u0096=\u00c6";
        Module.listOfString[4] = "\u00fa\u0087M\u00d5\u0080\u00fd\u00d8\u00db";
        Module.listOfString[12] = "\u00bfgE\u0085\u00ecR \u00f7";
        Module.listOfString[13] = "CinSM\u00ca\u00e2\u00da\u00e8\u00a4\u00edA\u00f6H\u00ccw";
        Module.listOfString[14] = "\u00d4\u00dd\u00d4G\u00ef-F,";
        Module.listOfString_2[1] = "java/lang/Boolean";
        Module.listOfString_2[8] = "java/lang/Void";
        Module.listOfString_2[30] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_37(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_38(byte[] byArray) {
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

    private static String calcString_39(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x774D;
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
            Module.listOfString_1[n2] = Module.calcString_38(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_100(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Module.calcString_39(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_103(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_94(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 33;
            case 2 -> 28;
            case 3 -> 58;
            case 4 -> 38;
            case 5 -> 9;
            case 6 -> 0;
            case 7 -> 48;
            case 8 -> 10;
            case 9 -> 20;
            case 10 -> 42;
            case 11 -> 34;
            case 12 -> 56;
            case 13 -> 23;
            case 14 -> 7;
            case 15 -> 46;
            case 16 -> 1;
            case 17 -> 59;
            case 18 -> 14;
            case 19 -> 31;
            case 20 -> 25;
            case 21 -> 26;
            case 22 -> 35;
            case 23 -> 3;
            case 24 -> 57;
            case 25 -> 39;
            case 26 -> 30;
            case 27 -> 43;
            case 28 -> 55;
            case 29 -> 62;
            case 30 -> 63;
            case 31 -> 18;
            case 32 -> 16;
            case 33 -> 21;
            case 34 -> 29;
            case 35 -> 49;
            case 36 -> 5;
            case 37 -> 37;
            case 38 -> 11;
            case 39 -> 60;
            case 40 -> 44;
            case 41 -> 53;
            case 42 -> 54;
            case 43 -> 32;
            case 44 -> 47;
            case 45 -> 22;
            case 46 -> 8;
            case 47 -> 45;
            case 48 -> 27;
            case 49 -> 4;
            case 50 -> 6;
            case 51 -> 24;
            case 52 -> 17;
            case 53 -> 52;
            case 54 -> 2;
            case 55 -> 50;
            case 56 -> 13;
            case 57 -> 19;
            case 58 -> 36;
            case 59 -> 41;
            case 60 -> 51;
            case 61 -> 61;
            case 62 -> 12;
            default -> 40;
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
        Module.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_88() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "j\u0018*&x\u000ev\u0002(zb\u001af\u0001ckf\u0012`\u00049&k\u000blD+mk\u000fp\u0018(&g\u0014a\u001f!m$6j\u000e8do";
        objectArray[1] = Boolean.TYPE;
        Module.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "\u007f25KK\u0018t=$\u00046\u0000g:-M";
        objectArray[3] = "\\+}6N6@1\u007fjT\"P24{P*V7n6]3ZwHmO+V+Ry_(r\tS";
        objectArray[4] = "{yLv\f/gcN*\u0016;w`\u0005;\u00123qe_v\u001f*}%X!\r.qf\u0005\u001105`bM1\u001d;`bD63;zjL=\f";
        objectArray[5] = "lU8wT+lU/+X$v\u001e/5X1qo}l\b";
        objectArray[6] = "\u0018W\u0004:v%\u0004M\u0006fl1\u0014NMwk\"\u0012\u000b\r{p9\u0011L\u0000up9\u0018KMZk$\u001eC\nwe$\u001eJ\r@} \u0012";
        objectArray[7] = "u\u0017B \fFu\u0017U|\u0000Io\\Ub\u0000\\h-\u0004;W\u001e";
        objectArray[8] = Void.TYPE;
        Module.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "\u001c~k\u001bSNi^`\u0014B\u0001\u0014Fs\u0013KH|";
        objectArray[10] = "\u0000\u000bu{&\u0001\f\u0003t0o\t\u0010\u000bv{\u000b\u001d\f\n]9$\u0003\u0006\nl";
        objectArray[11] = ";%$#GS'?&\u007f]G7<mnZT1y%hTR!%&#|`167xGC\u00178-k\\A!%\"oYC";
        objectArray[12] = "\u0014\u0002jh]\r\b\u0018h4G\u0019\u0018\u001b#%@\n\u001e^~#[\f\u0012\u001ejh|\u001d\u000f\u0004d(H";
        objectArray[13] = "\u001eF\u000eU^\b\u0002\\\f\tD\u001c\u0012_G\u0018@\u0014\u0014Z\u001dUM\r\u0018\u001a\u000f\u001eM\t\u0004F\fUO\u0012\u001cY\b\u0015HS\u0010F\u000eUn\u0011\u001eW\u0002)I\u001b\u0014F\f\u0015O\u0018";
        objectArray[14] = "\u0005]dqF{\u0019Gf-\\o\tD-<Xg\u000fAwqU~\u0003\u0001v+]b\u0019\u0001l=^k\t[pqdb\u000bVf-yk\u0019\\b8Q";
        objectArray[15] = "H;s\u0015\u001a]V3iZ}\\G(d\u0000[Z";
        objectArray[16] = "S\u0014\b\u000e\nrX\u001b\u0019Ak|S\u0010\u001d\u001b";
        objectArray[17] = "V\u0011ik\u007f]Z\u0019h 6UF\u0011jkRAZ\u0010E7jSL";
        objectArray[18] = "u\u001e_3DWy\u0016^x\r_e\u001e\\3iKy\u001f}\u007fI]u\u0005";
        objectArray[19] = "m&\u0006@h\u0007D\u001f\u001aZj[^\u000b\nY!JY\u0018\f\u001c|LB\u001e\u0000\\h\u0007e\u000f\u001dFfGQQ";
        objectArray[20] = "Zm\tY58Fw\u000b\u0005/,Vt@\u0014(?P1\u0002\u0018 *\\q\tY\u000e\u0001Zx\t\u00125";
        objectArray[21] = "\u0001_\u0000<Q6\u001fW\u001as3*\u0018J";
        objectArray[22] = "[.(12\u0006E&2~]\u0001C.'#";
        objectArray[23] = "{(V\u001bMp\u000e\b]\u0014\\?o\u0006V\u001fXe\u001b";
        objectArray[24] = "_\u001cP\u0005\u0002fA\u0014JJo|Y\u0011C\u0007XzZ\u0013";
        objectArray[25] = "_[VxJ=*{]w[rKuV|_(?";
        objectArray[26] = "uJVv:^\u0000j]y+\u0011adVr/K\u0015";
        objectArray[27] = "*v]\u0010r>!yL_\u001e=/{N\u00102";
        objectArray[28] = "]of~[\u007ftVzdY#nBjg\u00122iQl\"O4rW`b[\u007fUF}xU?a\u0018";
        objectArray[29] = "*(.%\ti62,y\u0013}&1gh\u0017u 4=%\u001al,t/n\u001ah0(,%\u0016s!/%nUQ*><g\u001e_$.,l\u0014n<";
        objectArray[30] = Integer.TYPE;
        Module.listOfString_2[30] = "java/lang/Integer";
        objectArray[31] = "?Va\u0006|Ae\u0017~GF\u00119J\u0018E*\u0012']y\u0005~\u00122&&C\"\u0004,K{B$\u0007U";
        objectArray[32] = "\u007f\u0016\u0016 v\b%\u0003\u0017N)^<\"B++3y\u001e\u00160{T%\u0006H1F";
        objectArray[33] = "\u0011</R\u001d\u0016VnoTwCF+\u0014\n\u000bME69\u0004\u000bML1\u0017\u0004\u0011ED:(mLFF'j\u001d\b\u0014F.R";
        objectArray[34] = "{{e/l&<)%)\u0006w;}qlkX&\u007fw}|\u001cxj%n;{$r{o\u0006p1pw`>\u007f=,u\u0010";
        objectArray[35] = "\u0004\u000efbOmN\u0018o-*,5Hg/T=R\u0014\u007fqU\u0000\f\u000b l\u0017gP\u0013~m*";
        objectArray[36] = ">g4UEEdr5;\u049d~8+9ZEGxjsV";
        objectArray[37] = "C\u0014\bNte\u0003@\b[\u000fk\u0011\u0004+GM\u007f\u001b\u001e%Vmi\u0017\u0004bP2:\u0000B\u0002BaoAx";
        objectArray[38] = "K1\u0003-z\u001cYbVl@\u0015K`=h:AY1Z4\"\u001fX\f\u0002=*\u000e\\mBi*\u001b'2\u00045<\u0005Jo\u00053?|";
        objectArray[39] = "\u0012 M*J>@gPrr<\u00037P\"\u000e:\u0005ZC+\b:\u00116I+M,\u007f";
        objectArray[40] = "&\u0004\u0010 qftC\rxIl'\u0012>%-\u0005$\u0006Fq-dwG\u0016:I<uN\u0016qp|4\u0004\u001aA";
        objectArray[41] = "%\u001d\u001d%xZn\u001c\u000b\u007fC\u01d1\u0015^O*\"\u0005,\u001e\u000e`.5+^\u0015f:Xv_\u0013eC";
        objectArray[42] = "\b\u00199'/\tR\f8Iu2\f\rm'dKK\u0006a;\u001f\tQ\u0002j2fNZ\u000evI";
        objectArray[43] = "j:ufK\u0010.huos\u001b<6t\u0016O\u0019j:j.\u001c\u000e8=\u0018/\t]/m\u007fs\u0011\u0003.P!lN\u001el7}t\u0010\u001fQ3cy\u0018\u001d3?b*C`oi|j\n\r2hzis";
        objectArray[44] = "x\ns!p\u001c3\u000be{K\u0572HI!.*Cq\t`d&s";
        objectArray[45] = "\u0015\rOUsY^\fY\u000fH\u03ed%N\u001dZ)\u0006\u001c\u000e\\\u0010%6";
        objectArray[46] = "OH\u0013Y\u0015\u0006_\n\u0006Y+BD\u0016\u0011\u000flR-KRRJ\f\u0014\u000b\u0013\u0018F<OH\u0013Y\u0015\u0006_\n\u0006Y+";
        objectArray[47] = ":i\u007f)\u001fR~;\u007f 'Yle~Y\u001b[:i`aHLhn\u0012`]\u001f\u007f>u<EA~\u0003.'\u0016Cxch#]O\u0001`i6L_clhe\u0017\"?:v%^Ob;p&'";
        objectArray[48] = "QX*SA\u001b\u000bM+=\u0015G\u0001EzGqL\u001eJxMIC\u0012\u0016z";
        objectArray[49] = "J\u0002&\u0002&8\nV&\u0017]8\u000e,7\u0017;\u001e\u001f\f!\u001b!YLP|\u0011m`\f\u00116\u001d]";
        objectArray[50] = "S\u0013_nB}A@\n/xtSB9h\u001feRT\u001dcx$E\u0013\u001f/\u001fx]M\u001e\u0012Ag\u0002P\\u\u001d\u007f\\Qa,AyCW\fq@\u007f@.";
        objectArray[51] = "\u0007b|\u0003x%\tyhD\u0004u\u0012^y\u0002x\u001c\bzs\u001b9,\ng$D\u0004q\u0013}yAg#T`!y";
        objectArray[52] = "\u007fpK1HR%eJ_\u04caiyxK!E\u000e%`\u0015 ";
        objectArray[53] = "`8(l\u001f' l(yd)2(\u000be&=82\u000bd\u001e/.T(n\u001d:emr/\u0002{_";
        objectArray[54] = "Z\u0017eH\u001el\u0011\u0016s\u0012%o\u0007\u0016d\rDj\u000e\f{\u001a%<\u0006\u0007{\fD|R\u0007nw\u001c=Z\f9N\\|\u0010\u0000\t";
        objectArray[55] = "p\nSNK\u001f0^S[0\u001f4$B[V82\u0002]<\t@\u007f\u0007\t\u0005I\u00015\u000b9";
        objectArray[56] = "ht%\u0003+\u00052a$m\u03f5>4>u\u0017$G/=\"\u0012\u001b";
        objectArray[57] = "+Tx\u0015Z\u0011qAy{;*wF)\u0014\u0006N-[ \u0007";
        objectArray[58] = "jv 1'\u001781=i\u001f\b`E=*v\u0005\u0007m';}I7o:l\"tfl,2\"Ddq{m\u001f";
        objectArray[59] = "v\u0001\u001bHd\u0015,\u0014\u001a&4.pM\u0016Gd\u00170\f\\K";
        objectArray[60] = "H9b\u0004N-\u00038t^u9\u00159oR\u0011#\n.\u000e\u0004\u0019(\n8oDM(\u001fC";
        objectArray[61] = "ZpU2Z\u001f\u001a$U'!\u0011\b`v;z\u0002\u001f}Y/!G\u001f!A}F\u001b\u0007\u007f@@";
        objectArray[62] = "\u0013VcpkTICb\u001e \u0002Pb9b:\u0001]$g k\u000e\u001c\u001d'a!\u0002,\u001agz'\u0016AGf|$o";
        objectArray[63] = "bA$\u00019|8T%o\u03a8Gd\r)\u000e9~$Lc\u0002";
        objectArray[64] = "\u0005X~flbQ]bt\u0001dWXXw}w[Bl\u001a8q\u0007Z>}diY[\u0003*{g\u0005\u001flazq_$";
        objectArray[65] = "I_ !*\u0007\u0007_`-W\u0015xVev)\u0004\u001f\n}((9A\u0015\"5j^\u001d\r|4W";
        objectArray[66] = "j\tWE\u0006\u001c`\t\u0012Sh\u0016n\u0019Q\"\u0002\u0014h\u0017G^\u0003\u000el\u0006-";
        objectArray[67] = "\u0016s3\u001cB_L2,]x\u0007\u0000n0\t\u0004\u0001\u0006\u0003#\u0000\u0002\u0001\u0012o)\u0000G\u0017|";
        objectArray[68] = "l}\u000emc\u001b'|\u00187X\u000f<`\u001f64/1}\u0003;<\u0015.jbkfD=7[+'\u000e1\u0007[lh\u0015l>\u001b-\"\u0019\\";
        objectArray[69] = ">+]Q3|ll@\t\u000b~(\u001c_HwnSh\u0004\u0000j/j(EJf\u001f";
        objectArray[70] = "~ja:D\u0002tj$,*\u000e~q]0Z\u0012\u00173%mK^.sd'Gn";
        objectArray[71] = "\u0019+2'zuC>3I&#]4u(#*G+bIu\"L+t(5vL>\u000fpt~Gi6054KY";
        objectArray[72] = "f\u0005OYZP<\u0010N7\u000b\u0010\u0019\u0016\u001e[\u0007\rYNL\u0007\u000b[`\u000e\rM\u0007k";
        objectArray[73] = "ZxI\u0005 \u001d\u0000mHk\u04f3&\\4D\n \u001f\u001cu\u000e\u0006";
        objectArray[74] = "\bZQ\u0007_,ROPi\u0560\u0017ZR\u000b\bWt\b\u0015\u0016P";
        objectArray[75] = "\u0004=X\u000bs\u007f^(Ye\u03d9DV5\u0002\u0004{'\u0004r\u001f\\";
        objectArray[76] = "\u001cn\u000eyuAF{\u000f\u0017,\u0016OUWv,\u0001Ng3)>\u0003_{_l:@^\u001c\r.!\u0006ZqP/'\u0005#";
        objectArray[77] = "O) \u0012c>\u0015<!|(h\n:t\u00182w\u001d[\"\u00109w\u000b:bD9bp";
        objectArray[78] = "$9\u007f\u001eP\u000b6j*_j\u0004%xA[\u0010V69&\u0007\b\b7\u0004~\u000e\u0000\u00193e>Z\u0000\fH";
        objectArray[79] = "Lo&S|C\b=&ZDH\u001ac'#xJLo9\u001b+]\u001ehK\u001a>\u000e\t8,F&P\b\u0005rYyMJb.A'Lw;rG8J\u001afsA;3";
        objectArray[80] = "1pG=sokeFS84i\u007f\u001e?\u00053rc\u0014\"Cm02\u001bcz-qx\u0017S";
        objectArray[81] = "lcb(Qw6vcF\u0529Ljkb8\\+6s<9";
        objectArray[82] = "58:\u0002V\u001bo-;l\u0161 irj\u0016YYrq=\u0013f\u001e3.{\u0015\u000bC2(xl";
        objectArray[83] = "?\u0007Am]H-T\u0014,gH:A\u007f(\u001d\u0015-\u0007\u0018t\u0005K,:F/WIc\u0003\u0006n\u001dES";
        objectArray[84] = "+\n\u0001}'\fk^\u0001h\\\u0002y\u001a\"t\u0016\ns\u0002\u0006f:m-X[nlTm\u0019\u0011b\\";
        objectArray[85] = "\u001a\u00068Bf|@\u00139,\u0399G\u001c\u000e8Rk @\u0016fS";
        objectArray[86] = "^>\u0001Hsy\u001al\u0001AKr\b2\u00008wp^>\u001e\u0000$g\f9l\u000114\u001bi\u000b])j\u001aTPFzh\u001c4\u0016B1dejU\\7p\b7TZ4\t";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "\u0002\rJc?^\u0010^\u001f\"\u0005W\u0002\\,ebF\u0003J\bn\u0005\u0007\u0014\r\n\"b[\fS\u000b\u001fg\u0004\u0011\u000bJ%wF\u0004\u000bt!<Z\u0012I\u0019|=\\\u00110";
    }

    private static Class calcClass_88(long l, long l2) {
        Class<?> clazz = null;
        int n = Module.calcInt_94(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Module.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_264(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_265(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_266(long l, long l2) {
        int n = Module.calcInt_94(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Module.calcClass_88(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Module.calcClass_88(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Module.calcField_264(clazz3, string2, clazz2)) != null) {
                    Module.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Module.calcField_265(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Module.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Module.calcClass_88(1177411396068160L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_264(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_265(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_266(long l, long l2) {
        int n = Module.calcInt_94(l, l2);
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
                clazz3 = Module.calcClass_88(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Module.calcClass_88(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Module.calcMethod_264(clazz, string, clazz2, n2, classArray2)) != null) {
                        Module.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Module.calcClass_88(1177411396068160L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Module.calcMethod_265(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Module.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Module.calcClass_88(1177411396068160L, 0L);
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

    private static MethodHandle calcMethodHandle_88(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == 'h' || c == '\u00fa' || c == '\u00cb') {
                field = Module.calcField_266(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Module.calcMethod_266(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_101(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Module.calcMethodHandle_88(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_104(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Module.class, "calcObject_100", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Module.class, "calcObject_101", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

