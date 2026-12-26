/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import com.google.common.io.Files;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.tutorial.TutorialSteps;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import com.mojang.blaze3d.platform.InputConstants;
import org.rusherhack.client.BlockStateUtil;
import org.rusherhack.client.CipherUtil10;
import org.rusherhack.client.CipherUtil4;
import org.rusherhack.client.CipherUtil8;
import org.rusherhack.client.FileInputStreamUtil;
import org.rusherhack.client.JsonObjectUtil;
import org.rusherhack.client.LanguageUtil;
import org.rusherhack.client.LoggerUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.ConfigurationManager;
import org.rusherhack.client.impl.CopyOnWriteArrayListManager;
import org.rusherhack.client.impl.GoalBlockUtil2;
import org.rusherhack.client.impl.IBindableUtil;
import org.rusherhack.client.impl.IFeatureConfigurableUtil;
import org.rusherhack.client.impl.IFieldRegistryUtil;
import org.rusherhack.client.impl.IModuleManager;
import org.rusherhack.client.impl.ISerializableManager;
import org.rusherhack.client.impl.JsonElementManager;
import org.rusherhack.client.impl.KeyboardKeyManager;
import org.rusherhack.client.impl.LinkedHashSetManager;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.PlayerRelationManager;
import org.rusherhack.client.impl.PlayerSkinUtil;
import org.rusherhack.client.impl.ServerboundMovePlayerPacketManager;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.SettingUtil3;
import org.rusherhack.client.impl.StringUtil;
import org.rusherhack.client.impl.UserUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointManager;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil3;
import org.rusherhack.client.impl.render.LinkOptionUtil;
import org.rusherhack.client.impl.render.SubmitNodeCollectionUtil;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.local.LocalResources;
import oshi.SystemInfo;

public final class JsonConfigurationUtil {
    public static final long CONST_4201;
    private final PlayerSkinUtil playerSkinUtil;
    private static final File CONST_4203;
    private final CopyOnWriteArrayListManager copyOnWriteArrayListManager;
    private final StringUtil stringUtil;
    public static final boolean CONST_4206;
    private final IFeatureConfigurableUtil iFeatureConfigurableUtil;
    private final PlayerRelationManager playerRelationManager;
    private final JsonObjectUtil jsonObjectUtil;
    private final JsonConfiguration jsonConfiguration;
    public static final SystemInfo CONST_4211;
    private final ConfigurationManager configurationManager;
    private final KeyboardKeyManager keyboardKeyManager;
    private final SettingUtil3 settingUtil3;
    public static JsonConfigurationUtil jsonConfigurationUtil;
    private final BlockStateUtil blockStateUtil;
    private final ISerializableManager iSerializableManager;
    private final LinkedHashSetManager linkedHashSetManager;
    public static final boolean CONST_4219;
    private final JsonElementManager jsonElementManager;
    public static final EventBus CONST_4221;
    public static final boolean CONST_4222;
    private final IModuleManager iModuleManager;
    public static final File CONST_4224;
    private final ServerboundMovePlayerPacketManager serverboundMovePlayerPacketManager;
    private final IBindableUtil iBindableUtil;
    private final UserUtil userUtil;
    private final WaypointManager waypointManager;
    private final IFieldRegistryUtil iFieldRegistryUtil;
    public static final Path CONST_4229;
    public static final Logger CONST_4230;
    private static final LanguageUtil CONST_4231;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;

    public static void doVoid_1131() {
        long l = longValue ^ 0x45AF782F7C6CL;
        int[] nArray = CipherUtil8.getIntArray_28();
        JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
        if (nArray == null) {
            if (jsonConfigurationUtil != null) {
                JsonConfigurationUtil.jsonConfigurationUtil.doVoid_1132();
                JsonConfigurationUtil.jsonConfigurationUtil = null;
            }
            jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil = new JsonConfigurationUtil();
        }
        jsonConfigurationUtil.doVoid_1133();
    }

    public WaypointManager getWaypointManager() {
        long l = longValue ^ 0xA57C82861E3L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.waypointManager;
    }

    public StringUtil getStringUtil() {
        long l = longValue ^ 0xC3551F3A6CCL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.stringUtil;
    }

    public IFeatureConfigurableUtil getIFeatureConfigurableUtil() {
        long l = longValue ^ 0x695ED7BC821CL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.iFeatureConfigurableUtil;
    }

    public IModuleManager getIModuleManager() {
        long l = longValue ^ 0x1C6AFA3C13ACL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.iModuleManager;
    }

    public JsonObjectUtil getJsonObjectUtil() {
        long l = longValue ^ 0xF67DA483374L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.jsonObjectUtil;
    }

    public KeyboardKeyManager getKeyboardKeyManager() {
        long l = longValue ^ 0x66358F23E439L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.keyboardKeyManager;
    }

    public CopyOnWriteArrayListManager getCopyOnWriteArrayListManager() {
        long l = longValue ^ 0x3CE63F150BE6L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.copyOnWriteArrayListManager;
    }

    public SettingUtil3 getSettingUtil3() {
        long l = longValue ^ 0x6689FE88B736L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.settingUtil3;
    }

    public IBindableUtil getIBindableUtil() {
        long l = longValue ^ 0x79C3526576F4L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.iBindableUtil;
    }

    public ServerboundMovePlayerPacketManager getServerboundMovePlayerPacketManager() {
        long l = longValue ^ 0x70D9E05AC2C4L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.serverboundMovePlayerPacketManager;
    }

    /*
     * Unable to fully structure code
     */
    private JsonConfigurationUtil() {
        block22: {
            block16: {
                block17: {
                    block19: {
                        block18: {
                            block20: {
                                block21: {
                                    var1_1 = JsonConfigurationUtil.longValue ^ 784329842919L;
                                    var5_2 = this;
                                    super();
                                    v0 = var5_2;
                                    var5_2.jsonObjectUtil = new JsonObjectUtil();
                                    v1 = var5_2;
                                    v0.jsonConfiguration = new JsonConfiguration(JsonConfigurationUtil.CONST_4203);
                                    v2 = CipherUtil8.getIntArray_28();
                                    5075555298731152301L ^ var1_1;
                                    JsonConfigurationUtil.CONST_4230.info("Initializing rusherhack " + CipherUtil10.CONST_4198);
                                    var3_3 = v2;
                                    v3 = JsonConfigurationUtil.CONST_4224;
                                    if (var3_3 != null) ** GOTO lbl36
                                    if (v3.exists()) break block20;
                                    if (!JsonConfigurationUtil.CONST_4224.mkdirs()) break block21;
                                    2952681721244998548L ^ var1_1;
                                    JsonConfigurationUtil.CONST_4230.debug("Created path successfully: " + JsonConfigurationUtil.CONST_4224.getAbsolutePath());
                                    if (var3_3 == null) break block17;
                                }
                                5904091215628906205L ^ var1_1;
                                JsonConfigurationUtil.CONST_4230.error("Failed to create path at: " + JsonConfigurationUtil.CONST_4224.getAbsolutePath());
                                if (var3_3 == null) break block17;
                            }
                            v3 = JsonConfigurationUtil.CONST_4224;
lbl36:
                            // 2 sources

                            var4_4 = v3.listFiles();
                            v4 = var4_4.length;
                            if (var3_3 != null) break block16;
                            if (v4 <= 0) break block17;
                            v4 = (int)JsonConfigurationUtil.CONST_4203.exists();
                            if (var3_3 != null) break block16;
                            if (v4 != 0) break block17;
                            5684914934367717409L ^ var1_1;
                            this = new File(JsonConfigurationUtil.CONST_4224, "legacy");
                            v5 = this.exists();
                            if (var3_3 != null) break block18;
                            if (v5) ** GOTO lbl70
                            v5 = this.mkdirs();
                        }
                        if (!v5) break block19;
                        8888041361537565557L ^ var1_1;
                        JsonConfigurationUtil.CONST_4230.debug("Created legacy folder successfully: " + this.getAbsolutePath());
                        v6 = var4_4;
                        ** GOTO lbl71
                    }
                    4760065864056730927L ^ var1_1;
                    JsonConfigurationUtil.CONST_4230.error("Failed to create legacy folder at: " + this.getAbsolutePath());
lbl70:
                    // 2 sources

                    v6 = var4_4;
lbl71:
                    // 2 sources

                    var6_6 = v6;
                    var7_7 = var6_6.length;
                    v4 = var8_8 = 3 >> 2;
                    while (v4 < var7_7) {
                        v7 = var9_9 = var6_6[var8_8];
                        Files.move((File)v7, (File)new File(this, var9_9.getName()));
                        v4 = ++var8_8;
                        if (var3_3 == null) {
                            continue;
                        }
                        break block16;
                    }
                    try {
                        2997438670551718915L ^ var1_1;
                        JsonConfigurationUtil.CONST_4230.info("Migrated legacy configs to legacy folder");
                    }
                    catch (Exception var4_5) {
                        22625582714493344L ^ var1_1;
                        v8 = new Object[2 ^ 3];
                        v8[5 >> 3] = var4_5;
                        JsonConfigurationUtil.CONST_4230.error("Failed to migrate legacy rusherhack configs", v8);
                    }
                }
                LocalResources.install();
                LinkOptionUtil.doVoid_305();
                FileInputStreamUtil.doVoid_1104();
                JsonConfigurationUtil.CONST_4231.setJsonConfigurationUtil(var5_2);
                var10_10 = var5_2;
                var13_11 = var5_2;
                var10_10.jsonConfiguration.read(var13_11.jsonObjectUtil);
                v9 = var5_2;
                var10_10.iFeatureConfigurableUtil = new IFeatureConfigurableUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var13_11;
                ModuleCategory.initializeCategories();
                v10 = var5_2;
                var10_10.iSerializableManager = new ISerializableManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v11 = var5_2;
                var10_10.iFieldRegistryUtil = new IFieldRegistryUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v12 = var5_2;
                var10_10.keyboardKeyManager = new KeyboardKeyManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v13 = var5_2;
                var10_10.blockStateUtil = new BlockStateUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v14 = var5_2;
                var10_10.copyOnWriteArrayListManager = new CopyOnWriteArrayListManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v15 = var5_2;
                var10_10.serverboundMovePlayerPacketManager = new ServerboundMovePlayerPacketManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v16 = var5_2;
                var16_12 = var5_2;
                var19_13 = var16_12.jsonObjectUtil;
                var10_10.iModuleManager = new IModuleManager(var19_13.string_2);
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v17 = var5_2;
                var10_10.configurationManager = new ConfigurationManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v18 = var5_2;
                var10_10.playerSkinUtil = new PlayerSkinUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v19 = var5_2;
                var10_10.settingUtil3 = new SettingUtil3();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v20 = var5_2;
                var10_10.jsonElementManager = new JsonElementManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v21 = var5_2;
                var10_10.playerRelationManager = new PlayerRelationManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v22 = var5_2;
                var10_10.waypointManager = new WaypointManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v23 = var5_2;
                var10_10.iBindableUtil = new IBindableUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v24 = var5_2;
                var10_10.userUtil = new UserUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v25 = var5_2;
                var10_10.linkedHashSetManager = new LinkedHashSetManager();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                v26 = var5_2;
                var10_10.stringUtil = new StringUtil();
                JsonConfigurationUtil.jsonConfigurationUtil = var10_10;
                var22_14 = var10_10;
                3460550285251322593L ^ var1_1;
                var22_14.jsonConfiguration.setLoadPriority(100);
                var25_15 = var10_10;
                var31_17 = var28_16 = var5_2;
                var25_15.iSerializableManager.registerConfig(var28_16.jsonConfiguration, var31_17.jsonObjectUtil);
                var34_18 = var10_10;
                var37_19 = var5_2;
                var34_18.iSerializableManager.reloadConfig(var37_19.jsonConfiguration);
                JsonConfigurationUtil.CONST_4221.subscribe(LinkedListUtil.CONST_2329);
                JsonConfigurationUtil.CONST_4221.subscribe(CipherUtil4.CONST_4152);
                JsonConfigurationUtil.CONST_4221.subscribe(PlayerUtils.class);
                JsonConfigurationUtil.CONST_4221.subscribe(SubmitNodeCollectionUtil.class);
                IllegalStateExceptionUtil3.illegalStateExceptionUtil3 = new IllegalStateExceptionUtil3();
                if (var3_3 != null) break block22;
                v4 = (int)JsonConfigurationUtil.CONST_4222;
            }
            if (v4 != 0) {
                JsonConfigurationUtil.CONST_4221.subscribe(SettingUtil2.util9);
            }
            var40_20 = var5_2;
            var40_20.stringUtil.doVoid_667();
        }
    }

    public JsonElementManager getJsonElementManager() {
        long l = longValue ^ 0x7F58DC79FED2L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.jsonElementManager;
    }

    public LinkedHashSetManager getLinkedHashSetManager() {
        long l = longValue ^ 0x457C20C61422L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.linkedHashSetManager;
    }

    public BlockStateUtil getBlockStateUtil() {
        long l = longValue ^ 0xA7CF51EA3CAL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.blockStateUtil;
    }

    public PlayerRelationManager getPlayerRelationManager() {
        long l = longValue ^ 0x2960F7B74C5FL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.playerRelationManager;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        JsonConfigurationUtil.longValue = VectorUtil.calcUtil3_2(-1149428680793910364L, -8757801487616674830L, MethodHandles.lookup().lookupClass()).calcLong_10(205354628128000L);
                        var20 = JsonConfigurationUtil.longValue ^ 111769858871118L;
                        JsonConfigurationUtil.listOfObject = new Object[169];
                        JsonConfigurationUtil.listOfString_3 = new String[169];
                        JsonConfigurationUtil.doVoid_1134();
                        JsonConfigurationUtil.map = new HashMap<K, V>(13);
                        JsonConfigurationUtil.setStringArray_23(new String[3]);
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
                        var18_3 = new String[23];
                        var16_4 = 0;
                        var15_5 = "\u0015\u009ePB\u00f3\u009c\u00db\u00a0^;\u00c0\u00dd\u00be\u0016\u009a\u00f8Z\u00138\r\u00f2\u001d\u00e0vE\u001b\u0084m\u00b5\u008d\u00a1\u00a3\u008e\u00e4\u00bd\u0013\u0088\u00a9\u00ef\u00d5@\u0000zm\u009eJ\u00be\u00e9\u0099\u0005K\u0005&\u00cdd\u00f31\u00d4> \u00abj\r\u0092\u00bd\u0089h\u00f3\u00d1\u00deA\u0087\u00eb\u0093\u0004\u00d4\u001b\u00ff\u00db\u00d7\u00c0\u0094v\u00aa\u0004Co\u0099\u008d\u0096\u00f5X\u00af\u0017>\u0003\u00fe\n\u0012\u00acDf\u00b4\u0010\u00e3\u0018;\u00fb\u00a6\u00d3\u00cfq\u00e4\u00bb\u00d3Q\u0014kU}\u00eb9\b2U\u00fd\u0099x'\u00bf\u0010X\u00b6\u00b05'\u008b\u00ed\u00c2i\u00e9\u00e6\u00ad\u001e\u0081X\u0093 \u0097\u00f5:\u0019\u00b2H\u00c6\u00e5\u00b9\u0083x\u00f8\f\u0080\u001b\u00ac\u00cc\u009d\u00d0J\rE\u00fd\u00f7\u00e2\u000b+\u00c2D\f(\u00ea(\u00edn\u00feZ\u0096\u0005cf&\u00d9\u0080\u009e\u00ebUvY]\u0092b\"8\u0082l\u00ce\f\u0095u=\u00b7o\u0017\t\u0006\u000e\u0095\u00bf\u0019\u00cd\u001f\u00c4 \b\u0005y\u0081\u000f\u009c\u0088\nzv\u001d\u0093\u00f3<\u0014\u001d\u00cb:go\u00ddZ\u00fe\u0016a`\u00b4\u0087\u00f8t\u00f3&\u0010vR\u00cd\u00e2e9\"y\u00ff\u00b7mv-\u00ffZ\u00b1PI\u000e\u008e\u00d57=\u0096\u00ca\u008e\u00dbI\u00e8u\u00f6\u008bGe\u00b9X\u0092 \u00ce0w\u00b5\u00c9\u00ca\u00c6\u00b9p2(\u00d5\u00ce\u00c3+\u00fd\u00c6\u00e3\u0010\u00d1E\u00c7>\u00e26(%\u001c\u00bd\b\u0018\u00c2o\u00ab\u00f0\u009a7\u0017&\u009cE?1\u00d2\u00c0\u00b6ns\u009eW\u00167W\u00cf.vh\u00dccP,miN\u008cf9\u0081_\u00fb\u0099\u0016\u00b6,w\u0099\u00e9X\u009eS\u001e\u00808\u00a7\u001d\u00f9\u0090\u009a\u00a8\u00f4\u008d\u00c7I\u00b0:\u00b9\u00b6S\u00d5x\u00f2\u00ba\f\u0087\u00e2\u00b4\u00e0x\u0088:\u00cb\u00de\u00c6d\u00af\u00f2\u00ff\u00d2\u00d9\u00f5\u0007&\u0005\u00acz\u00d8\u0084\u0093\u009f\u00c5E(\u0013\u0082x\u00da\u00ffF\u00aff\u0018\u00f2\u00ddW\u009c,;4\u00b8h\b\u00d87@.=\u00f7{O\u00f8\u00b01e\u00c2\u008d *\u00fe\u00f4#\u00df\u00c5\u00aa\u0087\u0015\u00cf\u0099\u008e\u0005^\u00af\u0095~sioF\u0003\u00fc'\u00013\u00f3\u0001@\n+\u00cf\u0018\u0018Kc\u00cb\u00a1|`\u00dc\u00bag\u00d3s\u00b3\u00b6$Z\u00b1\u00bb\u0018G\u00a2\u00d7\u00e0V8\u0081O :u8\u00f8\u0006\u00bc\u000f;\\\u00ef3\u00f6\u0084\u00b4\u00c4V\u00b0vM\u000b\u007f\u00e1h<62\u00d0\u008aS\u0090\u00cb\u00e6\u00f4\u00c7\u00ac\u00f9I\u00a4\u00dc4^n\u0094\u00a0\u00a9\fgg;\u0017\u00dd\u0014\u0096@4\u0093\u0006$N\u00a2G\u00fd\u0088\u00f0\u00e3\u00cb\u00a6\u00cb\u00e8\u0086\u0005\u0096xV~&\u00f1\u00c8\u00c9\u0097+\u00f8V\u00f6+n\u0017\u008a\u00db\u00d4\u00ce\u000e\u00ffE\u0007I\u00c7I\u00ea\u008d\"\u00ef\u0092h\u0016~uQL\u009cu\u00fe1\u00a1\u00d1\u00ef\u0004\u00a98O\u0083\u00d2\u00e3\u0019\u0016\u00c7\u00ad\u00e0\"\u0014_\u00ce\u00a8\u0017o\u009b^6IVb\u00dd\u00cd/\u0002\u00d8)\u00c1r\u00b2U\u00ef\u00f3M\u0014\u0090^\u0092}\u00ce\u001c\u00c0\u00a5\u001e\u00bbv\u00be\u0011\u0013e\u00dd\n\u009c5\u00e7@\u00e9\u00a1\t\u00005A_\u0005\u008d\u001f\u0083\u00f03\u009e[\u000f\u00b5?\u00ebj\u00d3\u009f\u00ce\u0086Gp?\u0002\u0080\u000b\u0014\u00fc\u0013\u00c6\u00f5X\u0086h\u00ea\u0093\u00a9\u000e]2uK\u00d8\u00d9s5[\u001c\u00fdY\u007f\u000fn\u00cd\u008a\nT\u00c7\u0011\u00ac(\u00e5\u00a5\u00c1\u00c1GC\u008a\u008e)\u00a7\u00e85\b\u00d8\u00afI\u0095c\u0017/\u0010Y\u008dF;\u00cd\u00ff1\u001a\u00aayB\u00c3\u0095\u00d4#Y['.8\u0014\u009c\u0014\u00c4\u00b6\u00bb\u008604\u00af\u009f=R..\u00c7\u009fP\u00fd\u00eb\u0083Z%\u0010x\u00ea\u00d05\u00b99\u0013e\u00d2Wr\u00f8_\u00df0k\u0086\u00f4K\nk\u00d7;\u000f\u0001\u00d93\u00b9\u00c3 s\u001a8paXW\u008ei/(\u0014d,\u00c5\u0013i\u00cb\u00ac\u00b4\u001e(\u000b\u00d0\u0094\u00b4\\\u00b5H\u00e2*\u0086\u0099\u000b\u00c8.(;V\u00f1\u0001\u00f2\u00b4\u008d\u00eb\u0004\u00f4\u00af\u00f7\u000f\u0097\u00b3\u008a\u00da+1#c\u0098 \u009dA:\u0094k\u0094.\u000f\u00be]\u00dc\u00cc\u00bdS\u00ff*\u00c4\u00b3\u00e7\u00c0Na\u00df\u00ad\u00a7\u00ac&\u009c\u0005\u00b1\u009b\u00c1";
                        var17_6 = "\u0015\u009ePB\u00f3\u009c\u00db\u00a0^;\u00c0\u00dd\u00be\u0016\u009a\u00f8Z\u00138\r\u00f2\u001d\u00e0vE\u001b\u0084m\u00b5\u008d\u00a1\u00a3\u008e\u00e4\u00bd\u0013\u0088\u00a9\u00ef\u00d5@\u0000zm\u009eJ\u00be\u00e9\u0099\u0005K\u0005&\u00cdd\u00f31\u00d4> \u00abj\r\u0092\u00bd\u0089h\u00f3\u00d1\u00deA\u0087\u00eb\u0093\u0004\u00d4\u001b\u00ff\u00db\u00d7\u00c0\u0094v\u00aa\u0004Co\u0099\u008d\u0096\u00f5X\u00af\u0017>\u0003\u00fe\n\u0012\u00acDf\u00b4\u0010\u00e3\u0018;\u00fb\u00a6\u00d3\u00cfq\u00e4\u00bb\u00d3Q\u0014kU}\u00eb9\b2U\u00fd\u0099x'\u00bf\u0010X\u00b6\u00b05'\u008b\u00ed\u00c2i\u00e9\u00e6\u00ad\u001e\u0081X\u0093 \u0097\u00f5:\u0019\u00b2H\u00c6\u00e5\u00b9\u0083x\u00f8\f\u0080\u001b\u00ac\u00cc\u009d\u00d0J\rE\u00fd\u00f7\u00e2\u000b+\u00c2D\f(\u00ea(\u00edn\u00feZ\u0096\u0005cf&\u00d9\u0080\u009e\u00ebUvY]\u0092b\"8\u0082l\u00ce\f\u0095u=\u00b7o\u0017\t\u0006\u000e\u0095\u00bf\u0019\u00cd\u001f\u00c4 \b\u0005y\u0081\u000f\u009c\u0088\nzv\u001d\u0093\u00f3<\u0014\u001d\u00cb:go\u00ddZ\u00fe\u0016a`\u00b4\u0087\u00f8t\u00f3&\u0010vR\u00cd\u00e2e9\"y\u00ff\u00b7mv-\u00ffZ\u00b1PI\u000e\u008e\u00d57=\u0096\u00ca\u008e\u00dbI\u00e8u\u00f6\u008bGe\u00b9X\u0092 \u00ce0w\u00b5\u00c9\u00ca\u00c6\u00b9p2(\u00d5\u00ce\u00c3+\u00fd\u00c6\u00e3\u0010\u00d1E\u00c7>\u00e26(%\u001c\u00bd\b\u0018\u00c2o\u00ab\u00f0\u009a7\u0017&\u009cE?1\u00d2\u00c0\u00b6ns\u009eW\u00167W\u00cf.vh\u00dccP,miN\u008cf9\u0081_\u00fb\u0099\u0016\u00b6,w\u0099\u00e9X\u009eS\u001e\u00808\u00a7\u001d\u00f9\u0090\u009a\u00a8\u00f4\u008d\u00c7I\u00b0:\u00b9\u00b6S\u00d5x\u00f2\u00ba\f\u0087\u00e2\u00b4\u00e0x\u0088:\u00cb\u00de\u00c6d\u00af\u00f2\u00ff\u00d2\u00d9\u00f5\u0007&\u0005\u00acz\u00d8\u0084\u0093\u009f\u00c5E(\u0013\u0082x\u00da\u00ffF\u00aff\u0018\u00f2\u00ddW\u009c,;4\u00b8h\b\u00d87@.=\u00f7{O\u00f8\u00b01e\u00c2\u008d *\u00fe\u00f4#\u00df\u00c5\u00aa\u0087\u0015\u00cf\u0099\u008e\u0005^\u00af\u0095~sioF\u0003\u00fc'\u00013\u00f3\u0001@\n+\u00cf\u0018\u0018Kc\u00cb\u00a1|`\u00dc\u00bag\u00d3s\u00b3\u00b6$Z\u00b1\u00bb\u0018G\u00a2\u00d7\u00e0V8\u0081O :u8\u00f8\u0006\u00bc\u000f;\\\u00ef3\u00f6\u0084\u00b4\u00c4V\u00b0vM\u000b\u007f\u00e1h<62\u00d0\u008aS\u0090\u00cb\u00e6\u00f4\u00c7\u00ac\u00f9I\u00a4\u00dc4^n\u0094\u00a0\u00a9\fgg;\u0017\u00dd\u0014\u0096@4\u0093\u0006$N\u00a2G\u00fd\u0088\u00f0\u00e3\u00cb\u00a6\u00cb\u00e8\u0086\u0005\u0096xV~&\u00f1\u00c8\u00c9\u0097+\u00f8V\u00f6+n\u0017\u008a\u00db\u00d4\u00ce\u000e\u00ffE\u0007I\u00c7I\u00ea\u008d\"\u00ef\u0092h\u0016~uQL\u009cu\u00fe1\u00a1\u00d1\u00ef\u0004\u00a98O\u0083\u00d2\u00e3\u0019\u0016\u00c7\u00ad\u00e0\"\u0014_\u00ce\u00a8\u0017o\u009b^6IVb\u00dd\u00cd/\u0002\u00d8)\u00c1r\u00b2U\u00ef\u00f3M\u0014\u0090^\u0092}\u00ce\u001c\u00c0\u00a5\u001e\u00bbv\u00be\u0011\u0013e\u00dd\n\u009c5\u00e7@\u00e9\u00a1\t\u00005A_\u0005\u008d\u001f\u0083\u00f03\u009e[\u000f\u00b5?\u00ebj\u00d3\u009f\u00ce\u0086Gp?\u0002\u0080\u000b\u0014\u00fc\u0013\u00c6\u00f5X\u0086h\u00ea\u0093\u00a9\u000e]2uK\u00d8\u00d9s5[\u001c\u00fdY\u007f\u000fn\u00cd\u008a\nT\u00c7\u0011\u00ac(\u00e5\u00a5\u00c1\u00c1GC\u008a\u008e)\u00a7\u00e85\b\u00d8\u00afI\u0095c\u0017/\u0010Y\u008dF;\u00cd\u00ff1\u001a\u00aayB\u00c3\u0095\u00d4#Y['.8\u0014\u009c\u0014\u00c4\u00b6\u00bb\u008604\u00af\u009f=R..\u00c7\u009fP\u00fd\u00eb\u0083Z%\u0010x\u00ea\u00d05\u00b99\u0013e\u00d2Wr\u00f8_\u00df0k\u0086\u00f4K\nk\u00d7;\u000f\u0001\u00d93\u00b9\u00c3 s\u001a8paXW\u008ei/(\u0014d,\u00c5\u0013i\u00cb\u00ac\u00b4\u001e(\u000b\u00d0\u0094\u00b4\\\u00b5H\u00e2*\u0086\u0099\u000b\u00c8.(;V\u00f1\u0001\u00f2\u00b4\u008d\u00eb\u0004\u00f4\u00af\u00f7\u000f\u0097\u00b3\u008a\u00da+1#c\u0098 \u009dA:\u0094k\u0094.\u000f\u00be]\u00dc\u00cc\u00bdS\u00ff*\u00c4\u00b3\u00e7\u00c0Na\u00df\u00ad\u00a7\u00ac&\u009c\u0005\u00b1\u009b\u00c1".length();
                        var14_7 = 40;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block23;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = JsonConfigurationUtil.calcString_1172(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "[.\u00e0\r\u008d\u001a\u0081\u0080g\u0083r\u0013\u0095\b\u0085M\u000bh\u000bLA\u0010\u0099\u0084r\u00d8\f\f\u00f5\u0013\u00bb-hio\u00f4\u00b5\u008f\u00f3\u00bc\u00c47\u00b8\u00b0\u00a7wl\u008e\u00f5\u0018eSQ\u00db\u0099\u009f\u00cc\u00b0y\u009c\u00f1\u008dZ\u009fJ\u00fc\u00e4A9lc\u0010\u0086\u00af\u00c8\u0086\u00bfJ\u00a64w\u001b{\u00fd\u00f0\u00a7\u009dw\u00d9\u00c7\u00a2Y\u00bf\u00f9\n\u0084\u0013\u00e3\u00cb@.\u00b4:\r\u00a7\u00ba{\u00fd\u0099\u00d7\u00c9\u00be\u00b5\u0006*\u00aa9\u00d2\u00e6OAb:\u0017\u0000\u00d0\u00a2rs!0\u00b5w\u0019I\u00c1\u0010";
                            var17_6 = "[.\u00e0\r\u008d\u001a\u0081\u0080g\u0083r\u0013\u0095\b\u0085M\u000bh\u000bLA\u0010\u0099\u0084r\u00d8\f\f\u00f5\u0013\u00bb-hio\u00f4\u00b5\u008f\u00f3\u00bc\u00c47\u00b8\u00b0\u00a7wl\u008e\u00f5\u0018eSQ\u00db\u0099\u009f\u00cc\u00b0y\u009c\u00f1\u008dZ\u009fJ\u00fc\u00e4A9lc\u0010\u0086\u00af\u00c8\u0086\u00bfJ\u00a64w\u001b{\u00fd\u00f0\u00a7\u009dw\u00d9\u00c7\u00a2Y\u00bf\u00f9\n\u0084\u0013\u00e3\u00cb@.\u00b4:\r\u00a7\u00ba{\u00fd\u0099\u00d7\u00c9\u00be\u00b5\u0006*\u00aa9\u00d2\u00e6OAb:\u0017\u0000\u00d0\u00a2rs!0\u00b5w\u0019I\u00c1\u0010".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = JsonConfigurationUtil.calcString_1172(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block24;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                JsonConfigurationUtil.listOfString_1 = var18_3;
                JsonConfigurationUtil.listOfString_2 = new String[23];
                JsonConfigurationUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "}\u00a8\u00ff\u0086\u00c0\u009e[\u00b7\u00a5K\u0087\u00f6\u00f5\u00fb,y";
                var5_15 = "}\u00a8\u00ff\u0086\u00c0\u009e[\u00b7\u00a5K\u0087\u00f6\u00f5\u00fb,y".length();
                var2_16 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block26;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        JsonConfigurationUtil.listOfLong = var6_12;
        JsonConfigurationUtil.listOfInteger = new Integer[2];
        JsonConfigurationUtil.jsonConfigurationUtil = null;
        JsonConfigurationUtil.CONST_4201 = System.currentTimeMillis();
        6469618751754567333L ^ var20;
        5844638043424361429L ^ var20;
        JsonConfigurationUtil.CONST_4224 = new File(System.getProperty("rusherhack.path", "rusherhack"));
        2432340599865656917L ^ var20;
        if ("42b17c3c".isEmpty()) ** GOTO lbl-1000
        4065940429589259538L ^ var20;
        948027341559473110L ^ var20;
        if ("/home/user/.doubao/agent_mode/workspace/tools/client-1.21.11.jar:/home/user/.doubao/agent_mode/workspace/tools/fabric-loader-0.19.5.jar:/home/user/.doubao/agent_mode/workspace/tools/intermediary-1.21.11.jar:/home/user/.doubao/agent_mode/workspace/tools/sponge-mixin.jar:/home/user/.doubao/agent_mode/workspace/tools/asm-9.7.1.jar:/home/user/.doubao/agent_mode/workspace/tools/asm-tree-9.7.1.jar:/home/user/.doubao/agent_mode/workspace/tools/asm-commons-9.7.1.jar:/home/user/.doubao/agent_mode/workspace/tools/asm-analysis-9.7.1.jar:/home/user/.doubao/agent_mode/workspace/tools/asm-util-9.7.1.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/authlib-7.0.61.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/azure-json-1.4.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/blocklist-1.0.10.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/brigadier-1.3.10.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/commons-codec-1.19.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/commons-compress-1.28.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/commons-io-2.20.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/commons-lang3-3.19.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/datafixerupper-9.0.19.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/failureaccess-1.0.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/fastutil-8.5.18.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/gson-2.13.2.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/guava-33.5.0-jre.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/icu4j-77.1.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/java-objc-bridge-1.1.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jna-5.17.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jna-platform-5.17.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/joml-1.10.8.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jopt-simple-5.0.4.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jorbis-0.0.17.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jspecify-1.0.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jtracy-1.0.37.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jtracy-1.0.37-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jtracy-1.0.37-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jtracy-1.0.37-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/jtracy-1.0.37-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/log4j-api-2.25.2.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/log4j-core-2.25.2.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/log4j-slf4j2-impl-2.25.2.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/logging-1.6.11.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3-natives-macos-patch.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-freetype-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-glfw-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-jemalloc-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-openal-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-opengl-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-stb-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3-natives-linux.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3-natives-macos-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3-natives-macos.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3-natives-windows-arm64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3-natives-windows.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lwjgl-tinyfd-3.3.3-natives-windows-x86.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/lz4-java-1.8.1.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/msal4j-1.23.1.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-buffer-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-codec-base-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-codec-compression-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-codec-http-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-common-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-handler-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-resolver-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-classes-epoll-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-classes-kqueue-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-native-epoll-4.2.7.Final-linux-aarch_64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-native-epoll-4.2.7.Final-linux-x86_64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-native-kqueue-4.2.7.Final-osx-aarch_64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-native-kqueue-4.2.7.Final-osx-x86_64.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/netty-transport-native-unix-common-4.2.7.Final.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/oshi-core-6.9.0.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/patchy-2.2.10.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/slf4j-api-2.0.17.jar:/home/user/.doubao/agent_mode/workspace/tools/libs/text2speech-1.18.11.jar:/home/user/Doubao/chats/38461070231749378/run/mods/step.jar".contains("idea_rt.jar")) lbl-1000:
        // 2 sources

        {
            v11 = true;
        } else {
            v11 = false;
        }
        JsonConfigurationUtil.CONST_4219 = v11;
        JsonConfigurationUtil.CONST_4221 = new EventBus();
        1770428495985081888L ^ var20;
        JsonConfigurationUtil.CONST_4229 = new File(JsonConfigurationUtil.CONST_4224, "logs").toPath();
        46066914258619238L ^ var20;
        JsonConfigurationUtil.CONST_4230 = new LoggerUtil("RusherHack", null, JsonConfigurationUtil.CONST_4229);
        JsonConfigurationUtil.CONST_4231 = new LanguageUtil();
        JsonConfigurationUtil.CONST_4211 = new SystemInfo();
        try {
            v12 = var22_20 = RusherHackAPI.class.getDeclaredField("apiInstance");
            var22_20.setAccessible((boolean)(2 ^ 3));
            v12.set(null, JsonConfigurationUtil.CONST_4231);
            v12.setAccessible(3 >> 2);
        }
        catch (IllegalAccessException | NoSuchFieldException var22_21) {
            6889863223005239095L ^ var20;
            v13 = new Object[5 >> 2];
            v13[3 ^ 3] = var22_21;
            JsonConfigurationUtil.CONST_4230.warn("Failed to initialize API: ", v13);
        }
        try {
            5542756332591022878L ^ var20;
            var23_23 = Class.forName("baritone.api.utils.BetterBlockPos");
            if (var23_23 != null) {
                var22_22 = 3 & 5;
                SettingUtil2.util9 = new GoalBlockUtil2();
            } else {
                var22_22 = 0;
            }
        }
        catch (ClassNotFoundException var23_24) {
            var22_22 = 3 ^ 3;
        }
        JsonConfigurationUtil.CONST_4222 = var22_22;
        try {
            8438102528857460352L ^ var20;
            var23_25 = Class.forName("net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter") != null ? 3 >> 1 : 0;
        }
        catch (ClassNotFoundException v14) {
            var23_25 = 5 >> 3;
        }
        JsonConfigurationUtil.CONST_4206 = var23_25;
        2854819045098196112L ^ var20;
        5257193356400554502L ^ var20;
        JsonConfigurationUtil.CONST_4203 = new File("rusherhack", "internal.json");
        JsonConfigurationUtil.listOfString_1[3] = "N\u00ce\u00ear\u00dd\u00c3\u00a7\u00e1";
        JsonConfigurationUtil.listOfString_1[11] = "\u00fdR\u009e\u00a8\u00cc<\u00e3\u0090\u00c0,\u00e9\u00bb#FJ\u00a1";
        JsonConfigurationUtil.listOfString_3[1] = "java/lang/Void";
        JsonConfigurationUtil.listOfString_3[15] = "java/lang/Boolean";
        JsonConfigurationUtil.listOfString_3[24] = "java/lang/Long";
        JsonConfigurationUtil.listOfString_3[51] = "java/lang/Integer";
    }

    public void doVoid_1132() {
        block0: {
            long l = longValue ^ 0x32E22B306B48L;
            CONST_4221.post((Event)new EventQuit(EventQuit$Reason.GAME_QUIT), Stage.POST);
            int[] nArray = CipherUtil8.getIntArray_28();
            CONST_4221.post((Event)new EventRusherHack$Unload(), Stage.ON);
            int[] nArray2 = nArray;
            JsonConfigurationUtil jsonConfigurationUtil = this;
            jsonConfigurationUtil.iSerializableManager.save();
            CONST_4221.post((Event)new EventRusherHack$Unload(), Stage.POST);
            CONST_4221.clear();
            long cfr_ignored_0 = 0x65004EDFCAC69881L ^ l;
            CONST_4230.info("RusherHack Stopped");
            if (Setting.isEnabled_2550()) break block0;
            CipherUtil8.setIntArray_27(new int[3]);
        }
    }

    public IFieldRegistryUtil getIFieldRegistryUtil() {
        long l = longValue ^ 0x38D30C24CB68L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.iFieldRegistryUtil;
    }

    public UserUtil getUserUtil() {
        long l = longValue ^ 0x1B92AB1AD86EL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.userUtil;
    }

    public ConfigurationManager getConfigurationManager() {
        long l = longValue ^ 0x5C5D3B213FB9L;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.configurationManager;
    }

    public ISerializableManager getISerializableManager() {
        long l = longValue ^ 0x603CC689DEDFL;
        JsonConfigurationUtil jsonConfigurationUtil = this;
        return jsonConfigurationUtil.iSerializableManager;
    }

    public void doVoid_1133() {
        int[] nArray;
        block5: {
            KeyMapping class_3042;
            block8: {
                int n;
                KeyMapping EffectCommands;
                block7: {
                    long l;
                    block6: {
                        Object object;
                        Object object2;
                        block4: {
                            Object object3;
                            l = longValue ^ 0x3311F884C57EL;
                            JsonConfigurationUtil jsonConfigurationUtil = object2;
                            long cfr_ignored_0 = 0x9A6F651F56B28FCL ^ l;
                            long cfr_ignored_1 = 0x2942661A02A3238BL ^ l;
                            CONST_4230.info("rusherhack " + CipherUtil10.CONST_4198 + " finished loading.");
                            CONST_4221.post(new EventRusherHack$PostInit());
                            Minecraft class_3102 = Globals.Minecraft;
                            Options ReplaceBlockFeature = class_3102.options;
                            EffectCommands = ReplaceBlockFeature.keySocialInteractions;
                            nArray = CipherUtil8.getIntArray_28();
                            object2 = jsonConfigurationUtil.getIModuleManager().calcIFeature(ClickGUI.class);
                            object = object3 = jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().get(object2);
                            if (nArray != null) break block4;
                            if (!(object instanceof GLFWKey)) break block5;
                            object = object3;
                        }
                        object2 = (GLFWKey)object;
                        n = object2 instanceof KeyboardKey;
                        if (nArray != null) break block6;
                        if (n == 0) break block5;
                        n = ((GLFWKey)object2).getKeyCode();
                    }
                    if (nArray != null) break block7;
                    long cfr_ignored_2 = 0x5D90ABBC8484440CL ^ l;
                    if (n != 80) break block5;
                    class_3042 = EffectCommands;
                    if (nArray != null) break block8;
                    n = class_3042.method_1417(((GLFWKey)object2).toKeyEvent()) ? 1 : 0;
                }
                if (n == 0) break block5;
                class_3042 = EffectCommands;
            }
            class_3042.method_1422(InputConstants.UNKNOWN);
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        TutorialSteps class_11572 = TutorialSteps.NONE;
        Options TriggerCommand = MonsterRoomFeature.options;
        TriggerCommand.tutorialStep = class_11572;
        if (nArray != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static void setStringArray_23(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_22() {
        return listOfString;
    }

    private static Exception calcException_13(Exception exception) {
        return exception;
    }

    private static String calcString_1172(byte[] byArray) {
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

    private static String calcString_1173(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x447E;
        if (listOfString_2[n2] == null) {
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
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            JsonConfigurationUtil.listOfString_2[n2] = JsonConfigurationUtil.calcString_1172(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_1427(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonConfigurationUtil.calcString_1173(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1629(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1419(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xEC5;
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
            JsonConfigurationUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1420(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = JsonConfigurationUtil.calcInt_1419(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1630(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1421(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 43;
            case 1 -> 40;
            case 2 -> 37;
            case 3 -> 6;
            case 4 -> 47;
            case 5 -> 42;
            case 6 -> 26;
            case 7 -> 9;
            case 8 -> 12;
            case 9 -> 22;
            case 10 -> 20;
            case 11 -> 8;
            case 12 -> 57;
            case 13 -> 61;
            case 14 -> 38;
            case 15 -> 44;
            case 16 -> 63;
            case 17 -> 36;
            case 18 -> 48;
            case 19 -> 14;
            case 20 -> 23;
            case 21 -> 1;
            case 22 -> 45;
            case 23 -> 2;
            case 24 -> 25;
            case 25 -> 59;
            case 26 -> 35;
            case 27 -> 10;
            case 28 -> 56;
            case 29 -> 27;
            case 30 -> 16;
            case 31 -> 34;
            case 32 -> 32;
            case 33 -> 24;
            case 34 -> 53;
            case 35 -> 7;
            case 36 -> 50;
            case 37 -> 54;
            case 38 -> 3;
            case 39 -> 13;
            case 40 -> 19;
            case 41 -> 58;
            case 42 -> 4;
            case 43 -> 33;
            case 44 -> 60;
            case 45 -> 62;
            case 46 -> 0;
            case 47 -> 39;
            case 48 -> 46;
            case 49 -> 41;
            case 50 -> 49;
            case 51 -> 55;
            case 52 -> 29;
            case 53 -> 15;
            case 54 -> 11;
            case 55 -> 5;
            case 56 -> 28;
            case 57 -> 52;
            case 58 -> 21;
            case 59 -> 17;
            case 60 -> 31;
            case 61 -> 51;
            case 62 -> 30;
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
        JsonConfigurationUtil.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1134() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0010^ZN#\u0011\fDX\u00129\u0005\u001cG\u0013\u0003=\r\u001aBIN\u040e";
        objectArray[1] = Void.TYPE;
        JsonConfigurationUtil.listOfString_3[1] = "java/lang/Void";
        objectArray[2] = "\u000eS\tv`|\u0012I\u000b*zh\u0002J@;~`\u0004O\u001av\u03d6";
        objectArray[3] = "\u007fy";
        objectArray[4] = "\u0000\u000e&w\u000e\u0015\u000b\u000178e\u0001\t\n bI\u0016\u0004";
        objectArray[5] = "L0B)x\nP*@ub\u001e@)\u000bdf\u0016F,Q)c\u0012S.\u000b\u021b";
        objectArray[6] = "Uv>/$\u0002Il<s>\u0016Yowb:\u001e_j-/?\u001aJhw\u01f0";
        objectArray[7] = "\u007f1l|z\u0010c+n `\u0004s(%1d\fu-\u007f|\u0131";
        objectArray[8] = "l\u0006I\u001b\\#p\u001cKGF7`\u001f\u0000VB?f\u001aZ\u001bG;s\u0018\u0000\u0161";
        objectArray[9] = "@A^Q\u001ew\\[\\\r\u0004cLX\u0017\u001c\u0000kJ]MQ\u0005o__\u0017\u02d4";
        objectArray[10] = "!2x8dB=(zd~V-+1uyE+nz`sY:nZ`sY:\u0002je";
        objectArray[11] = "+\u0017F`\u0000\u00157\rD<\u001a\u0001'\u000e\u000f-\u001d\u0012!KD8\u0017\u000e0KU7\u0002\u0005j W+\u001c\u0014";
        objectArray[12] = "Bi\"<[@^s `ATNpkqFGH5 dL[Y56fHRH5\u0016fHRH";
        objectArray[13] = "\f%YKfU\u0010?[\u0017|A\u0000<\u0010\u0006xI\u00069JK}M\u0013;\u0010\u009e";
        objectArray[14] = "YW\u001d@uDEM\u001f\u001coPUNT\rhCS\u000b\t\u000bsE_K\u001d@TTBQ\u0013\u0000`";
        objectArray[15] = Boolean.TYPE;
        JsonConfigurationUtil.listOfString_3[15] = "java/lang/Boolean";
        objectArray[16] = "R\u0016:\u0005_\u0012N\f8YE\u0006^\u000fsHB\u0015XJ1DJ\u0000T\n:\u0005a\bZ\u00038Y";
        objectArray[17] = "C\u001fB\u0011\u001euH\u0010S^cm[\u0017Z\u0017";
        objectArray[18] = "pR";
        objectArray[19] = "X\u0007M0\u001a]D\u001dOl\u0000IT\u001e\u0004}\u0004AR\u001b^0\tX^[Oh\rFC\u0006\u0004}\u0004AR\u001b^0-^R\u001b^O\u001dACQx{\t[X\u001b";
        objectArray[20] = "m[NOa\u0006qAL\u0013{\u0012aB\u0007\u0002\u007f\u001agG]Oz\u001erE\u0007\u0201";
        objectArray[21] = "_T-8\u000e\u0016CN/d\u0014\u0002SMdu\u0010\nUH>8\u0015\u000e@Jd\u0116";
        objectArray[22] = "'\u0010\u001clZ\u001f$\u001eDk\u001d\u001d(_:l\u0000\u0019";
        objectArray[23] = "EhQSirNg@\u001c\u0014g\\}B_";
        objectArray[24] = Long.TYPE;
        JsonConfigurationUtil.listOfString_3[24] = "java/lang/Long";
        objectArray[25] = "L:Vj5QG5G%iX@7Eho\u0013`2Eg\u007f";
        objectArray[26] = "]T\u0013W\"IAN\u0011\u000b8]QMZ\u001a<UWH\u0000W1L[\b\u0001\r9PA\b\u001b\u001b:YQR\u0007W\u0000PS_\u0011\u000b\u0019RBS\u0000";
        objectArray[27] = "Do\u0018~\u001dTA (v_X";
        objectArray[28] = "\u000fz$\u00019o\u0004u5NXa\u000f~1\u0014";
        objectArray[29] = "0FJD;j,\\H\u0018!~<_\u0003\t%v:ZYD\u000e";
        objectArray[30] = "'k8BT\f,d)\r9\f,y=";
        objectArray[31] = ")bto.S\\B\u007f`?\u001c!Zlg6UI";
        objectArray[32] = "\u001emEl(<\u0015bT#E8\u0015~`hw%\u0011bPh";
        objectArray[33] = "Y0\u0002;\u0006TE*\u0000g\u001c@U)Kv\u001bSSl\tz\u0013F_,\u0002;=mY%";
        objectArray[34] = "&kODC\nSKDKRE2EO@V\u001fF";
        objectArray[35] = "EJ]M\u001aUYP_\u0011\u0000AIS\u0014\u0000\u0004IOVNM\u0001MZT\u0014\u03a6";
        objectArray[36] = "Xc\u001dy\u001f\u0012Dy\u001f%\u0005\u0006TzT4\u0001\u000eR\u007f\u000ey\u0004\nG}T\u01a4";
        objectArray[37] = "G\\\u007f%S\u0005G\\hy_\n]\u0017hg_\u001fZf8;\n";
        objectArray[38] = "\u0011qIyZ\u0019\u0011q^%V\u0016\u000b:^;V\u0003\fK\u000ea\u0000E[wQ6D\u0003 '\ra";
        objectArray[39] = "RW\u0011WX\u0002RW\u0006\u000bT\rH\u001c\u0006\u0015T\u0018OmTH\u0000\\";
        objectArray[40] = "RN,\u0000^\u0017NT.\\D\u0003^WeMC\u0010X\u0012)GB\u0006\u0013~\"@H/\\R*II\u0010\u007f]8K";
        objectArray[41] = "\u001e\u000eS5\u001a\u0004\u001a\u0013S$\u0007\u0004Y\u001c\u001c3\u0000\u0018\u0003\u0013\u0011n\u001b\u000f\u001d\u001f\u001e4\u0007C8\u0018\u0017%\u0017\u0019E5\u001f*\u0011\u000e\u00037\u001c0";
        objectArray[42] = "b5Z\u0012|\u0010b5MNp\u001fx~MPp\n\u007f\u000f\u001d\r$";
        objectArray[43] = "+z-y\u001aQ7`/%\u0000E'cd4\u0004M!f>y\tT-&(>\u0006@jc/.Fc\bN\u001d\u001c\r]";
        objectArray[44] = "zso\u00130nzsxO<a`8xQ<tgI*\fd7,";
        objectArray[45] = "8o\u0007\\\"%8o\u0010\u0000.*\"$\u0010\u001e.?%U@C\u007f";
        objectArray[46] = "/$;wH\u0018/$,+D\u00175o,5D\u00022\u001e|o\u0012D";
        objectArray[47] = "e\u001c\u0007\u001ao\u007fy\u0006\u0005Fuki\u0005NWqco\u0000\u0014\u001a\u0444";
        objectArray[48] = "vtcN\u0011$jna\u0012\u000b0zm*\u0003\u000f8|hpN\n<ij*\u02e1";
        objectArray[49] = "WUA\u001d0CKOCA*W[L\bP-D]\t@V#BMUC\u001d\u000bp]FRF0S";
        objectArray[50] = "'_>r\u0003q;E<.\u0019e+Fw?\u001dm-C-r\u0010t!\u0003\u001e0\u001ef)A*";
        objectArray[51] = Integer.TYPE;
        JsonConfigurationUtil.listOfString_3[51] = "java/lang/Integer";
        objectArray[52] = "V\u001d\u0007ylWJ\u0007\u0005%vCZ\u0004N4rK\\\u0001\u0014ywOI\u0003N\u01eb";
        objectArray[53] = "V\t\u001bT\u0002iJ\u0013\u0019\b\u0018}Z\u0010R\u0019\u001cu\\\u0015\bT\u0019qI\u0017R\u04da";
        objectArray[54] = "&je\u0010\u007f+:pgLe?*s,]a7,vv\u0010d39t,\u04c6";
        objectArray[55] = "|\u001e\u0000C$,`\u0004\u0002\u001f>8p\u0007I\u000e:0v\u0002\u0013C?4c\u0000I\u01c5";
        objectArray[56] = "=\u000b\u0012\u0011vm!\u0011\u0010Mly1\u0012[\\hq7\u0017\u0001\u0011mu\"\u0015[\u01e7";
        objectArray[57] = "}S#@0maI!\u001c*yqJj\r.qwO0@\u02a6";
        objectArray[58] = "\t6Zv\u0005\u0010\u0015,X*\u001f\u0004\u0005/\u0013;\u001b\f\u0003*Iv\u001e\b\u0016(\u0013\u03f1";
        objectArray[59] = "|3ZPI\n`)X\fS\u001ep*\u0013\u001dW\u0016v/IPZ\u000fzo^\u0011U\u0019z&\u0013=T\u0011u(Z\u000bI\u001eg(R\u0010";
        objectArray[60] = "NW`\u001cT-RMb@N9BN)QJ1DKs\u001cO5QI)@C6E@u\u001c\u024b";
        objectArray[61] = "A\u0013r\u001cSr]\tp@IfM\n;QMnK\u000fa\u001cHj^\r;@DiJ\u0004g\u001c\u018d";
        objectArray[62] = ",wT\u001ce\f0mV@\u007f\u0018 n\u001dQ{\u0010&kG\u001cv\t*+P]y\u001f*b\u001dxd\u0016-F\\\\q\u0010$pASc\u0010,k";
        objectArray[63] = "%%S\u0004F\u0017)-RO\u000f\u001b)'SEOV/%\u0010lH\u0014#9";
        objectArray[64] = "\u0013\f@\u0010wR\u000f\u0016BLmF\u001f\u0015\t]jU\u0019PT[wN\u001d\u0012ND`\t5-BLlF\u0010\u0017]_gK\u0019";
        objectArray[65] = "\u0001\u001bJ\u000e5\t\u001d\u0001HR/\u001d\r\u0002\u0003C+\u0015\u000b\u0007Y\u000e.\u0011\u001e\u0005\u0003\u021f";
        objectArray[66] = "e\"vX\u0018\u0010y8t\u0004\u0002\u0004i;?\u0015\u0006\fo>eX\u000b\u0015c~w\u0013\u000b\u0011\u007f\"tX\u0007\nn%}\u0013D(e4d\u001a\u000f&k$t\u0011\u0005\u0017s";
        objectArray[67] = "6)]\u0006!\u001fC\fXI\u0011\u0017\u0001\u0000\f";
        objectArray[68] = "R/\u0000)\u0016\u0011N5\u0002u\f\u0005^6Id\b\rX3\u0013)\u0276";
        objectArray[69] = "\u0013H\tc%\u0001fh\u0002l4N\u0007f\tg0\u0014s";
        objectArray[70] = "MSd['FQIf\u0007=RAJ-\u00169ZGOw[\u017d";
        objectArray[71] = "\u0018c\u0018e\u0006\u0004\u0004y\u001a9\u001c\u0010\u0014zQ(\u0018\u0018\u0012\u007f\u000be\u001d\u001c\u0007}Q\u056c";
        objectArray[72] = "Sz\u0015ZtWO`\u0017\u0006nC_c\\\u0017jKYf\u0006ZoOLd\\\u0543";
        objectArray[73] = ">/\r\u001e\u0012\u001f5q\u0000n\u0168ea9\u001eS\r\u001f29\u0000\u0001";
        objectArray[74] = "Y\u001fDE\u0004TRAI5\u0168.QE\rX\u0019U\u0011\u001c\rE\u0001";
        objectArray[75] = "z\u0011PJev~XS\u001c\u000f#x\u000fS\ttFr\u0019P\u00116*f_NN\u000f";
        objectArray[76] = "\u00144s|@X\u001fj~\f\u03ca\"\u00197;=EYE;|v";
        objectArray[77] = ")\u0001\u0007Uq\",\u001b\u0007\u0013\u0017aq\u001fJj(g)_\u000b\u000bfen\u001e6\u0014f$d\u0001\u000e\u000ept\u0016";
        objectArray[78] = "-\u0014\u001d.tU(\u000e\u001dh\u0012\u0015o\u001bWzh\u000fx\u001c,si_o\u000b^rqT-qR`/\u001cwIHv\u007fn";
        objectArray[79] = "m<V#c!.>\u001996\u0011/l\u001a\u001e;x8Y\u001c;;k5}\u0017Z.n5{\\&fc1{f$-,&d^>;|T";
        objectArray[80] = "\u0014C\u001c\u0010.n\u0010\n\u001fFD1\u0018M8@!3u[\u000eD}n\u0015\r\u001c[.^";
        objectArray[81] = "\u0018@\u007fM\b\u001a\u0013\u001er=\u045d`\u0010\u0019k\u0000\u001c\u0001P\u0018i\u0005G";
        objectArray[82] = "1\n Y\u000f\baL8\u001d\u007f\u001cP_\"JF\u00000\t0U\u00150:E?\u001eOPlW M\u007f";
        objectArray[83] = "3\u0004ah\u001aO3\u0004({s\u0010$\u0006\u001bu\u0015\u0013\u0013\u0017>u\b\u00033\u000bQo\u0003\rs\u00150o\u0001\u0004tz";
        objectArray[84] = "%IouN\u000e#Xk+\"O(G\u0011+Y\u00058Ac*A\u000ez;s2\u0013I?Ir*\u0018\u000bEE`tPQ}_v$\"";
        objectArray[85] = "G7s;WwLi~K\u012c\r\u0015:hrSuH+o0";
        objectArray[86] = "!?jn;ds!*<E\u04d7\u00186hfx q=x)z^f,*% f|:zW";
        objectArray[87] = "q{r3K&z%\u007fC\u0117\\0a:r\n%1om:";
        objectArray[88] = ";\u001b|8|\u001a{\u001a~='{xIqi\u0016B2G~f-\u0004cN`y\u0016\u0005s\u0019j`.\u001feI\u0018";
        objectArray[89] = "S\u0005\\D\u0017NX[Q4\u00004\u001c\u0012\u0011F\f\f\u0006\u0004A4";
        objectArray[90] = ")*hbP\t79/04z\f\u0000\u001e\tmh\u0004\u0019S2[\u000ey!o,HI+";
        objectArray[91] = "\u0002\u000eOw\u001d7AX\u001ct\u0013VZ\u0001\u0011z\u001b?_\u0006\u0002k1?G\n\u001fa\u00007V\u001cpx\u000bkI\u0002Hb\u001d;;";
        objectArray[92] = "\u0001-4%~R\u0005d7s\u0014\u0006\u0001$*Ru\u0006\r$V%}\u0006\u0003/(`h\u0006\t-V";
        objectArray[93] = "!{\u0012=\u001c\u0010!m\u0012?m\u0192\u0010o\r\"\u000fO|{K<PvnwJ2\bNta\u001a@";
        objectArray[94] = "aBm[Awj\u001c`+\u052c\ri\u0018q\u001aFi-EfVA";
        objectArray[95] = "\\cD}ajW=I\r\u04f6\u0010\u0000~\u000bh}`\u0003i[n\u001f";
        objectArray[96] = "PCX$z\"\f\u0014J&\u001bf_\u0004FGqi[G\u0010''{D\u0014 ~p\"IAK\"abNO 9j$D\u001b\u0018#|t6";
        objectArray[97] = "$!7]\u0005\u0012/\u007f:-\u0012h..8P\u0015\u0015/x%H{S|8:C\u0006R*%\"-";
        objectArray[98] = "}fZC\u001f%v8W3\u0385_rfVK\n%29FK";
        objectArray[99] = "\u0012\u001b9#C)\u0019E4S\u057bS\u001c\u0018xl[h\u0019\u0002x*";
        objectArray[100] = "\u0016v\bg4]\fw\u0006vL\u0003\u00021\u0006{ 1Vq\\&L\u001f\u0013 \tg7\r\u0013\"_\u001c2\u0017R?\u0003$(\u0001\u0002M";
        objectArray[101] = "dWqQ_acVqU\u000b\u0010\u0526=x[_pmL\u007fZ_t9";
        objectArray[102] = "oT\u0018\u0015Q\u000bd\n\u0015ePqg_S\u0005N@a^R\u001bK";
        objectArray[103] = "Zf.S\u0016,Pol\fh<\u0006d0\u0000\u0004\r\ff9\b\u0007FR=g\u0010Wv\u0011?(\n\u0002F\u0002z5\u000bQ*\u0016<+Th";
        objectArray[104] = "Vv5]^$V`5_/\u0399gb*BM{\u000bvl\\\u0012B";
        objectArray[105] = " Go'$\u0017$\u000elqN[&mdb.'/En#/]|EpqN";
        objectArray[106] = "C\u001a/\u001f\u001f,@CiG$\u03e1._aGV9\u0016Ew\u0017$";
        objectArray[107] = "X*E,rMVyB%\u001bJE*\\0L\u001e\u001aw\u0004a\u001b]\u001f)C$ G\u001e'R";
        objectArray[108] = "Z\u000f2{\u0016\"^F1-|\u007fK\u001c+>\u0007\u0012R\u00072 E~FA,\u007f|";
        objectArray[109] = "\u001e5MhpEN5I+\u001dchQ\u001ft\u007f\\C0Ot{\u001f";
        objectArray[110] = "\\D! )G\u0013Db!\u0012LBH|pE\u001b\u001d\u001f##\u0012[_HwgiI_J!";
        objectArray[111] = ",z&S#fzh9\u0000\u0013g=G.\u0012owFc1\bq?*ww\u0016.\u0006";
        objectArray[112] = "c\u0011\u001f'j\u0014hO\u0012W\u00d3nkM\thi\u00045\u0011S3(";
        objectArray[113] = "ZR\u0002H\n\u0010Q\f\u000f8\u022ajPW\u000fF\u000b\u0013\r]OB";
        objectArray[114] = "bFc)\nUi\u0018nY\u0116/#\\+hKV\"R| t";
        objectArray[115] = "cNa@Wch\u0010l0\u03e1\u0019cNa@Wch\u0010l";
        objectArray[116] = "L&\u007f\u0011t\u001cM((YK\u0223<99O$\u0018Ge*\u001e7eMk9\u0018%\u0006\u00074?\u001cK";
        objectArray[117] = "#/\u0000j_>q1@8!\u02e8\u001a'\r>\u00184zq\u001f!K\u0004p=\u0010j\u0011d&/\u000f9!";
        objectArray[118] = "k\u0002OW}f;\u0002K\u0014\u0010_\u001c=q/ c9\u001e@Npc=]";
        objectArray[119] = "\u0003x\u0010\u0015x\t\u0019y\u001e\u0004\u0000W\u0017?\u001e\tleC\u007fGQ\u0000O\u00018\u0013\brLB,\u0011niH\u0018!G\u0002}\u000e\u0006~~";
        objectArray[120] = ";\"*4xkp3)z.\u0001\u0296I*{)sgq0my\u0001";
        objectArray[121] = "Z\u0019(b$\nQG%\u0012\u04cdpR\u00137~<\u001e\n\u0018b~j";
        objectArray[122] = " \u0013>2Uv+M3B\u0125\fo\u0004s0N4u\u0012#B";
        objectArray[123] = "xp\u0007\u0011\u000b\u001a12_\u001e\u0015a\u0416N\u0004\u001eHP85M\\\u0010_&";
        objectArray[124] = "5p\u001b\u0013X\u0000h~\u0016\u0012W9\u03b1N\u0006Z\u0015Kiv\u001cLE9";
        objectArray[125] = " :\u0012nU+'e\boX\u0016|m\u0006|%wkhA{\u0015s\"k\u0017\u0011Dd{3\u0012!@-xexoT+ko@uB{\u0019";
        objectArray[126] = "\u0010ly\u0012\\A\u001b2tb\u03b4;L16\u0007\u0019KOhp_";
        objectArray[127] = "V2T%\u001c\u001d_!^0mFZ3\\Z\u0007WQd\u000b:QEN7;$\u001c\u001aN8\u0003>\nJ<";
        objectArray[128] = "\u0012<w65]\u0019bzF\u05c7'\u001aag</H\u001d:wx0";
        objectArray[129] = "70n^ He..\f^\u0262\u000e9lVc\fg2|\u0019ar";
        objectArray[130] = "\rA56\nk\u0006\u001f8F\u0558\u0011VH*9\u0005+_[ ,";
        objectArray[131] = "B;0_a\n\u001e(aL\u001c\u001eL9\u0013]w\u0015H?2\\R\u0010L!30v\u0001L|oP \u0013S/_Pn\u000f\u001d)eV\u007f\u000bCE";
        objectArray[132] = ":Uoc'71\u000bb\u0013\u02b1MjA}*3}n\b~|";
        objectArray[133] = "rqC!f>y/NQ\u0568Dz-\b)|>$~^m|";
        objectArray[134] = "-\u0016Y}aW(\u001d\t!wg\u047f'\f)b\u0002{\u0017\t\"2^m";
        objectArray[135] = "$\rM<\u0015q-\u001eG)d'#\b_,d!>\u000f\u001bs\u0004w,\u0010HC\u001a:s\u0010G{\u0000,#b";
        objectArray[136] = "L\\xTrM\f\u0005xIj6\u0401`+I|\u000fE\u0000}[c\\";
        objectArray[137] = "2L[F};2[EP\u000f\u00adMZZY6k-\fHFe";
        objectArray[138] = "]%~\u0007PWV{sw\u045c-U{4\u001e@G\u0013?l\u0011^";
        objectArray[139] = "\u0013.\u0000\u000f#b\u0018p\r\u007f\u00a8\u0018O3O\u001a?hL$\u001f\u001c";
        objectArray[140] = "yp:\u0007\u001d`\u007f+;Cm\u02d6\u001eji\b\u0003'#{y\u0004\u0003";
        objectArray[141] = "j\u0015%W%yn\u001b.\u0019Fy{\u001b\u0014E7]q\u000b:(4iw\u001dmT|ds\u001dW";
        objectArray[142] = ",r\u0017z\u0016v%a\u001dog!<g\u001f\u007fg&6pA5\u0007p$o\u0012\u0005\u0019={o\u001d=\u0003++\u001d";
        objectArray[143] = "QC\u0005\u00026\u0006TY\u0005DPE\t]H=oCQ\u001d\t\\!A\u0016\\4\r4_\u0016KU]4[U&JLmO\u000b\u001ePZ==";
        objectArray[144] = "<ipSBZ77}#\u01cb <iy\u0019BJ6`;F";
        objectArray[145] = "elZK2L9;HIS\u001ay+ERS\u001ds<\u001b\u00183Ka#H(j\u001c8.\u001dC6\rx)\u0013(-\u0006>#G\u00107\u0010nQ";
        objectArray[146] = "\\\\IMN\u0007ZILP!\fGTCAv_\u0018\u0004\u001c-[\u0007HYHH]\u0012MD";
        objectArray[147] = "Wrl;\u0001\u000eI7kff\u001cE0}i\u0000\u000bd+bi#\u0016\\.f\u007ff\u0017\u0000.e:\u0003H\\1`\u0004";
        objectArray[148] = "Bu~b\b\u0012\\0y?o\u0004@1M'\b\u0013@7i,o\u0001] ,m\u000fWO?\u007f]\u0005\u001b@t%=S\t_'\u00157\u001f\u0006\u0014}ua\r\u0019GM";
        objectArray[149] = "\u001f_duT\u0007\u0019N`+8F\u0012QS\"SP\u0004V{#\\P\u007fD`+Z\u0004\u0013P&5\u0005=\u0001\\';]\u0005\u001bJwI";
        objectArray[150] = "Oa;;\u0019\fD?6K\u044fvG>\"p\u0001\n\u0006:25\u0000";
        objectArray[151] = "^~1qPh@;6,7~\\:\u00024Pi\\<&?7{A+c~W-S40N]a\\\u007fj.\u000bsC,Z";
        objectArray[152] = "\fo&K$w\ba-\u0005Gd\u0017^9E\nf\u001d{(4:c\u000bp2F9 \u001frT";
        objectArray[153] = ";|^\u0000%<)0XGE)$/CQ\u0012~{s\u001f=9*82NT7y?;";
        objectArray[154] = "\u0003Z\u001b.X\u0014\b\u0004\u0016^\u00f7nSN\tgL^W\u0007\n1";
        objectArray[155] = "zS0G5\u001eq\r=7\u027ad/I?W{\u001d3W:VK\u001a:\b2Rs\u0000,X@";
        objectArray[156] = "1eWC\u0014\u001c:;Z3\u01d1fiyEQS\n}?[\u000e";
        objectArray[157] = "x5UO\"\u0017||V\u0019HHt;~\u001c3@}:K\u001b\u0010Ne'7\u001c8J wWJ*UsG";
        objectArray[158] = "\u0000\rf]|\u001a\u000bSk-\u021c`\f\u000b.\u0015|\\O\u0015kW";
        objectArray[159] = "0\"\u001d\u00104\u0010f0\u0002C\u0004\u001b=4\f@e\u0016!R\u0015DhIb0\u0001K9\u0015Z;\nKfI6/LU9p";
        objectArray[160] = "9G\u001dd\u0001=9E\u0014cn3/Ko<\u0015m?M\u001d=\rf}7\r%_!8E\f=TcB";
        objectArray[161] = "8sV.<S2z\u0014qBB`kB\u0014<H4gJ,&^d\u0015";
        objectArray[162] = "\u0010[jojg\u001b\u0005g\u001f\u03af\u001d\u001cY\u007fb\u007f~G^zf";
        objectArray[163] = "aY3|rYdC3:\u0014\t:Qk9\u0014\u001c/\u0001p&,\u00069Q\u0002";
        objectArray[164] = ";P\u0010~\u001bCp]\n}#\u001c!/\u000f:ZD*T\u001dv\\\u0003";
        objectArray[165] = "\u0015v\u000ev\u0000oHg\t4z\u0197v,\u0003?\ni\f']2zi\u0007 \u0017*Bs\u0011pe";
        objectArray[166] = "&)@\u001e{?(zG\u0017\u00128;)Y\u0002Eoj{\u0000nh34$R\u000bn&19";
        objectArray[167] = "d7l\u000e`r8$=\u001d\u001dg`3E\bxd\u0007#s\f$9gua\u0013w\td7l\u000e`r8$=\u001d\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[168] = "8IGP\u001542@\u0005\u000fk$d@_\u0011\u00173sdY\f\u0005?f/\u0007W['6\u001fDU\u0014=c/\u0007Z\b8j\u0014A\u000b\u0001&u/@\u001bV,l\u0017Z\r\u0006^";
    }

    private static Class calcClass_1015(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonConfigurationUtil.calcInt_1421(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonConfigurationUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3045(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3046(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3047(long l, long l2) {
        int n = JsonConfigurationUtil.calcInt_1421(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonConfigurationUtil.calcClass_1015(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonConfigurationUtil.calcClass_1015(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonConfigurationUtil.calcField_3045(clazz3, string2, clazz2)) != null) {
                    JsonConfigurationUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonConfigurationUtil.calcField_3046(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonConfigurationUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonConfigurationUtil.calcClass_1015(2009402527388047L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3045(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3046(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3047(long l, long l2) {
        int n = JsonConfigurationUtil.calcInt_1421(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = JsonConfigurationUtil.calcClass_1015(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonConfigurationUtil.calcClass_1015(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonConfigurationUtil.calcMethod_3045(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonConfigurationUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonConfigurationUtil.calcClass_1015(2009402527388047L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonConfigurationUtil.calcMethod_3046(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonConfigurationUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonConfigurationUtil.calcClass_1015(2009402527388047L, 0L);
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

    private static MethodHandle calcMethodHandle_1015(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == 'e' || c == '\u00a2' || c == '\u00c6') {
                field = JsonConfigurationUtil.calcField_3047(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonConfigurationUtil.calcMethod_3047(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1428(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonConfigurationUtil.calcMethodHandle_1015(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1631(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonConfigurationUtil.class, "calcObject_1427", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonConfigurationUtil.class, "calcInt_1420", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(JsonConfigurationUtil.class, "calcObject_1428", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

