/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.lang.invoke.CallSite;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.AABBUtil;
import org.rusherhack.client.impl.AnimationUtil;
import org.rusherhack.client.impl.AnimationUtil2;
import org.rusherhack.client.impl.AnimationUtil4;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoArmor;
import org.rusherhack.client.impl.AutoEXP;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoHole;
import org.rusherhack.client.impl.AutoNametag;
import org.rusherhack.client.impl.AutoReconnect;
import org.rusherhack.client.impl.AutoShear;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTool;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.client.impl.AutoTunnel;
import org.rusherhack.client.impl.AutoWalk;
import org.rusherhack.client.impl.AutoWither;
import org.rusherhack.client.impl.Background;
import org.rusherhack.client.impl.BigIntegerUtil2;
import org.rusherhack.client.impl.BindManagerBaseUtil;
import org.rusherhack.client.impl.BindManagerBaseUtil2;
import org.rusherhack.client.impl.BlockEntityUtil;
import org.rusherhack.client.impl.BlockEntityUtil2;
import org.rusherhack.client.impl.BlockHitResultUtil;
import org.rusherhack.client.impl.BlockItemUtil;
import org.rusherhack.client.impl.BlockOutline;
import org.rusherhack.client.impl.BlockPosUtil;
import org.rusherhack.client.impl.BlockPosUtil2;
import org.rusherhack.client.impl.BlockPosUtil3;
import org.rusherhack.client.impl.BlockPosUtil5;
import org.rusherhack.client.impl.BlockPosUtil6;
import org.rusherhack.client.impl.BlockPosUtil7;
import org.rusherhack.client.impl.BlockReferenceUtil;
import org.rusherhack.client.impl.BlockTweaks;
import org.rusherhack.client.impl.BlockUtil;
import org.rusherhack.client.impl.BowItemUtil;
import org.rusherhack.client.impl.ChorusControl;
import org.rusherhack.client.impl.CipherUtil13;
import org.rusherhack.client.impl.CipherUtil31;
import org.rusherhack.client.impl.CipherUtil5;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.ClientboundSystemChatPacketUtil;
import org.rusherhack.client.impl.ClientboundSystemChatPacketUtil2;
import org.rusherhack.client.impl.ClipContextUtil;
import org.rusherhack.client.impl.CommandExceptionUtil;
import org.rusherhack.client.impl.CommandExceptionUtil3;
import org.rusherhack.client.impl.CommandProcessingSinkUtil;
import org.rusherhack.client.impl.CommandProcessingSinkUtil2;
import org.rusherhack.client.impl.CommandUtilsUtil2;
import org.rusherhack.client.impl.ConfigsWindow;
import org.rusherhack.client.impl.ContextActionUtil;
import org.rusherhack.client.impl.ContextActionUtil2;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.DeathScreenUtil;
import org.rusherhack.client.impl.DispatchExceptionUtil;
import org.rusherhack.client.impl.DrawModeUtil;
import org.rusherhack.client.impl.DrawModeUtil2;
import org.rusherhack.client.impl.DrawModeUtil3;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.ElementBaseUtil4;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.EnchantReferenceUtil;
import org.rusherhack.client.impl.EntityHitResultUtil;
import org.rusherhack.client.impl.EntityUtil;
import org.rusherhack.client.impl.EntityUtil2;
import org.rusherhack.client.impl.EntityUtil4;
import org.rusherhack.client.impl.EntityUtil5;
import org.rusherhack.client.impl.EntityUtil6;
import org.rusherhack.client.impl.EventPlayerConnectionUtil;
import org.rusherhack.client.impl.ExtraChat;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.client.impl.ExtraCraft;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.FastUse;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.GCMParameterSpecUtil;
import org.rusherhack.client.impl.Gamemode;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.HashSetUtil;
import org.rusherhack.client.impl.HotbarReplenish;
import org.rusherhack.client.impl.IKeyUtil;
import org.rusherhack.client.impl.IKeyUtil2;
import org.rusherhack.client.impl.IKeyUtil3;
import org.rusherhack.client.impl.IceBlockUtil;
import org.rusherhack.client.impl.ItemReferenceUtil;
import org.rusherhack.client.impl.ItemReferenceUtil2;
import org.rusherhack.client.impl.ItemStackUtil4;
import org.rusherhack.client.impl.ItemUtilsUtil2;
import org.rusherhack.client.impl.JsonObjectUtil2;
import org.rusherhack.client.impl.LerpingBossEventUtil;
import org.rusherhack.client.impl.LivingEntityUtil2;
import org.rusherhack.client.impl.LlamaUtil;
import org.rusherhack.client.impl.LogoutSpots;
import org.rusherhack.client.impl.MatchExceptionUtil2;
import org.rusherhack.client.impl.MathUtilsUtil;
import org.rusherhack.client.impl.MathUtilsUtil2;
import org.rusherhack.client.impl.Nametags;
import org.rusherhack.client.impl.NewChunks;
import org.rusherhack.client.impl.NoRender;
import org.rusherhack.client.impl.Notifier;
import org.rusherhack.client.impl.Nuker;
import org.rusherhack.client.impl.PacketLogger;
import org.rusherhack.client.impl.PairUtil;
import org.rusherhack.client.impl.PairUtil3;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.PlayerInputUtil;
import org.rusherhack.client.impl.PlayerInputUtil2;
import org.rusherhack.client.impl.PlayerInputUtil3;
import org.rusherhack.client.impl.PlayerInputUtil5;
import org.rusherhack.client.impl.PlayerInputUtil6;
import org.rusherhack.client.impl.PlayerReferenceUtil;
import org.rusherhack.client.impl.PlayerUtil;
import org.rusherhack.client.impl.PlayerUtil2;
import org.rusherhack.client.impl.PlayerUtil3;
import org.rusherhack.client.impl.RenderPipelineUtil;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.Scaffold;
import org.rusherhack.client.impl.ScrollbarUtil;
import org.rusherhack.client.impl.ScrollbarUtil2;
import org.rusherhack.client.impl.ScrollbarUtil3;
import org.rusherhack.client.impl.ScrollbarUtil4;
import org.rusherhack.client.impl.ScrollbarUtil5;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.SelfBlock;
import org.rusherhack.client.impl.ServerboundContainerClickPacketUtil;
import org.rusherhack.client.impl.ServerboundContainerClosePacketUtil;
import org.rusherhack.client.impl.ServerboundMovePlayerPacketUtil;
import org.rusherhack.client.impl.ServerboundMovePlayerPacketUtil2;
import org.rusherhack.client.impl.ServerboundMovePlayerPacketUtil4;
import org.rusherhack.client.impl.ServerboundMovePlayerPacketUtil5;
import org.rusherhack.client.impl.ServerboundPaddleBoatPacketUtil;
import org.rusherhack.client.impl.ServerboundPlayerActionPacketUtil;
import org.rusherhack.client.impl.ServerboundPlayerCommandPacketUtil;
import org.rusherhack.client.impl.ServerboundSetCarriedItemPacketUtil;
import org.rusherhack.client.impl.SkinBlink;
import org.rusherhack.client.impl.SourceRemover;
import org.rusherhack.client.impl.SpawnerBlockEntityUtil;
import org.rusherhack.client.impl.StringCaptureUtil;
import org.rusherhack.client.impl.StringUtilsUtil3;
import org.rusherhack.client.impl.SubscriberBaseUtil;
import org.rusherhack.client.impl.Timer;
import org.rusherhack.client.impl.TimerUtil3;
import org.rusherhack.client.impl.Timestamps;
import org.rusherhack.client.impl.TitleScreenUtil;
import org.rusherhack.client.impl.ToggleableModuleUtil;
import org.rusherhack.client.impl.ToggleableModuleUtil3;
import org.rusherhack.client.impl.ToggleableModuleUtil4;
import org.rusherhack.client.impl.ToggleableModuleUtil5;
import org.rusherhack.client.impl.ToggleableModuleUtil6;
import org.rusherhack.client.impl.Vec3Util;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VersionUtil;
import org.rusherhack.client.impl.VersionUtil3;
import org.rusherhack.client.impl.VersionUtil4;
import org.rusherhack.client.impl.VersionUtil5;
import org.rusherhack.client.impl.ViewModel;
import org.rusherhack.client.impl.WaypointUtil2;
import org.rusherhack.client.impl.WindowContentHandlerBaseUtil;
import org.rusherhack.client.impl.WindowContentHandlerBaseUtil2;
import org.rusherhack.client.impl.WindowContentHandlerBaseUtil3;
import org.rusherhack.client.impl.WindowViewHandlerBaseUtil;
import org.rusherhack.client.impl.WindowViewHandlerBaseUtil2;
import org.rusherhack.client.impl.WindowViewHandlerBaseUtil3;
import org.rusherhack.client.impl.Windows;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IModuleManager
implements IFeatureManager<IModule>,
JsonSerializable {
    private final HashSet<IModule> hashSet;
    private boolean boolValue;
    private JsonConfiguration jsonConfiguration;
    private final List<IModule> list;
    private static int intValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public String getString() {
        long l = longValue ^ 0x84F292C7465L;
        IModuleManager iModuleManager = this;
        long cfr_ignored_0 = 0xD10DF409A8A0A7BL ^ l;
        return iModuleManager.jsonConfiguration.getFile().getName().replace(".json", "");
    }

    private static /* synthetic */ void lambda$deserialize$0(JsonObject object, IModule iModule) {
        long l = longValue ^ 0x333638983687L;
        JsonObject jsonObject = object;
        object = iModule;
        iModule = jsonObject;
        object.deserialize(iModule);
    }

    public <T extends IFeature> T calcIFeature(Class<T> clazz) {
        long l = longValue ^ 0x5D5BC4D6F30L;
        IModuleManager iModuleManager = iterator;
        Iterator<IModule> iterator = iModuleManager.list.iterator();
        int n = IModuleManager.getInt_77();
        while (iterator.hasNext()) {
            IModule iModule = (IModule)iterator.next();
            while (iModule.getClass() == clazz) {
                IModule iModule2;
                iModule = iModule2;
                if (n == 0) continue;
                return (T)iModule;
            }
        }
        return null;
    }

    @Override
    public Optional<IModule> getFeature(String string) {
        long l = longValue ^ 0x6C0B570B4C27L;
        IModuleManager iModuleManager = this;
        Iterator<IModule> iterator = iModuleManager.list.iterator();
        int n = IModuleManager.getInt_77();
        block0: while (true) {
            boolean bl = iterator.hasNext();
            block1: while (bl) {
                IModule iModule = iterator.next();
                String[] stringArray = iModule.getAliases();
                int n2 = stringArray.length;
                int n3 = 3 ^ 3;
                block2: while (true) {
                    int n4;
                    int n5 = n4 = n3;
                    while (true) {
                        if (n5 >= n2) continue block0;
                        n3 = stringArray[n4].equalsIgnoreCase(string) ? 1 : 0;
                        if (n == 0) continue block2;
                        if (n == 0) continue block1;
                        if (n == 0) continue;
                        if (n3 != 0) {
                            return Optional.of(iModule);
                        }
                        n5 = ++n4;
                    }
                    break;
                }
            }
            break;
        }
        return Optional.empty();
    }

    public IModuleManager(String object) {
        long l = longValue ^ 0x6383D537281BL;
        IModuleManager iModuleManager = object2;
        Object object2 = object;
        object = iModuleManager;
        long cfr_ignored_0 = 0x2ADAA8EC43DA5B8DL ^ l;
        object();
        Object object3 = object;
        ((IModuleManager)object).list = new ArrayList<IModule>();
        ((IModuleManager)object).boolValue = 2 & 5;
        ((IModuleManager)object).hashSet = new HashSet();
        ((IModuleManager)object).boolValue = 4 ^ 5;
        JsonConfiguration jsonConfiguration = JsonConfiguration.createConfiguration(WindowViewHandlerBase.calcString_92("\u0004v\rl\u0005|\u001a"), (String)object2);
        Object object4 = object;
        ((IModuleManager)object4).jsonConfiguration = jsonConfiguration;
        Object object5 = object;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(((IModuleManager)object5).jsonConfiguration, (ISerializable<?>)object);
        int n = IModuleManager.getInt_76();
        JsonConfigurationUtil.CONST_4221.subscribe(object);
        int n2 = n;
        if (n2 != 0) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    public void setIModule(IModule jsonSerializable) {
        long l = longValue ^ 0x20E25480AC1CL;
        int n = IModuleManager.getInt_76();
        IModuleManager iModuleManager = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = iModuleManager;
        if (n == 0) {
            JsonSerializable jsonSerializable3 = jsonSerializable;
            ((IModuleManager)jsonSerializable3).list.add((IModule)jsonSerializable2);
            JsonConfigurationUtil.CONST_4221.subscribe(jsonSerializable2);
            if (((IModuleManager)jsonSerializable3).boolValue) {
                ((IModuleManager)jsonSerializable).hashSet.add((IModule)jsonSerializable2);
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getIFeatureConfigurableUtil().register((IReferenceable)((Object)jsonSerializable2));
        }
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0xE3D650D77CEL;
        IModuleManager iModuleManager = this;
        object = iModuleManager.getList_2().iterator();
        int n = IModuleManager.getInt_77();
        while (object.hasNext()) {
            JsonSerializable jsonSerializable = (IModule)object.next();
            if (n != 0) {
                if (!(jsonSerializable instanceof Module)) continue;
                jsonSerializable = this;
            }
            if ((this = ((Module)jsonSerializable).createCommand()) == null) continue;
            JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().registerFeature((AbstractCommand)this);
            if (n != 0) continue;
        }
    }

    public List<File> getList() {
        int n;
        long l = longValue ^ 0x390327212FDL;
        IModuleManager iModuleManager = this;
        ArrayList<File> arrayList = new ArrayList<File>();
        File[] fileArray = CipherUtil31.CONST_3615.listFiles();
        int n2 = fileArray.length;
        int n3 = IModuleManager.getInt_76();
        int n4 = n = 3 >> 2;
        while (n4 < n2) {
            File file = fileArray[n];
            n4 = file.isDirectory() ? 1 : 0;
            if (n3 != 0) continue;
            if (n4 == 0) {
                long cfr_ignored_0 = 0x7458130820308BB3L ^ l;
                boolean bl = file.getName().endsWith(".json");
                if (n3 == 0 && (bl || n3 != 0)) {
                    bl = arrayList.add(file);
                }
            }
            n4 = ++n;
        }
        return arrayList;
    }

    public void doString_4(String string, boolean bl) {
        block4: {
            long l = longValue ^ 0x127C2C0B5ACBL;
            int n = IModuleManager.getInt_76();
            IModuleManager iModuleManager = jsonConfiguration;
            long cfr_ignored_0 = 0x3D87854CF5C2419BL ^ l;
            JsonConfiguration jsonConfiguration = JsonConfiguration.createConfiguration("modules", string);
            boolean bl2 = jsonConfiguration.getFile().exists();
            if (n == 0) {
                if (!bl2) {
                    jsonConfiguration.write(iModuleManager);
                }
                bl2 = bl;
            }
            if (n == 0) {
                if (bl2) {
                    JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil());
                }
                IModuleManager iModuleManager2 = iModuleManager;
                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().doConfiguration(iModuleManager2.jsonConfiguration, bl);
                JsonConfiguration jsonConfiguration2 = jsonConfiguration;
                IModuleManager iModuleManager3 = iModuleManager;
                iModuleManager3.jsonConfiguration = jsonConfiguration2;
                IModuleManager iModuleManager4 = iModuleManager;
                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(iModuleManager4.jsonConfiguration, iModuleManager);
                IModuleManager iModuleManager5 = iModuleManager;
                bl2 = JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().reloadConfig(iModuleManager5.jsonConfiguration);
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().reloadConfig(JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil());
            JsonConfigurationUtil.jsonConfigurationUtil.getJsonObjectUtil().setString(string);
            RusherHackAPI.schedule(() -> {
                long l = longValue ^ 0x18A80199ACD1L;
                ConfigsWindow.configsWindow.doVoid_886();
            });
            if (Setting.isEnabled_2550()) break block4;
            IModuleManager.setInt_25(++n);
        }
    }

    public boolean calcBool_93(IModule jsonSerializable) {
        long l = longValue ^ 0x7DA3E1D6BA74L;
        IModuleManager iModuleManager = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = iModuleManager;
        return ((IModuleManager)jsonSerializable).hashSet.contains(jsonSerializable2);
    }

    public JsonElement getJsonElement() {
        JsonArray jsonArray;
        block2: {
            long l = longValue ^ 0x2D7058ABF133L;
            IModuleManager iModuleManager = this;
            JsonArray jsonArray2 = new JsonArray();
            int n = IModuleManager.getInt_77();
            Object object = this = iModuleManager.list.iterator();
            while (object.hasNext()) {
                IModule iModule = (IModule)this.next();
                jsonArray = jsonArray2;
                if (n != 0) {
                    jsonArray.add((JsonElement)iModule.serialize());
                    object = this;
                    continue;
                }
                break block2;
            }
            jsonArray = jsonArray2;
        }
        return jsonArray;
    }

    public List<IModule> getList_2() {
        long l = longValue ^ 0x45AA2609A8E0L;
        return this.list;
    }

    private void doVoid_695() {
        block10: {
            boolean bl;
            block9: {
                long l = longValue ^ 0x59E79586753L;
                int n = IModuleManager.getInt_76();
                bl = JsonConfigurationUtil.CONST_4219;
                if (n == 0) {
                    if (bl) {
                        this.setIModule(new ToggleableModuleUtil4());
                    }
                    bl = JsonConfigurationUtil.CONST_4222;
                }
                if (n == 0) {
                    if (bl) {
                        this.setIModule(new IKeyUtil2());
                    }
                    IModuleManager iModuleManager = this;
                    iModuleManager.setIModule(new CipherUtil31());
                    iModuleManager.setIModule(new Background());
                    IModuleManager iModuleManager2 = this;
                    this.setIModule(new WindowContentHandlerBaseUtil2());
                    IModuleManager iModuleManager3 = this;
                    iModuleManager.setIModule(new ClickGUI());
                    IModuleManager iModuleManager4 = this;
                    iModuleManager.setIModule(new PlayerUtil());
                    IModuleManager iModuleManager5 = this;
                    iModuleManager.setIModule(new LlamaUtil());
                    IModuleManager iModuleManager6 = this;
                    iModuleManager.setIModule(new CustomFont());
                    IModuleManager iModuleManager7 = this;
                    iModuleManager.setIModule(new HUD());
                    IModuleManager iModuleManager8 = this;
                    iModuleManager.setIModule(new PlayerReferenceUtil());
                    IModuleManager iModuleManager9 = this;
                    iModuleManager.setIModule(new RenderPipelineUtil());
                    IModuleManager iModuleManager10 = this;
                    iModuleManager.setIModule(new SubscriberBaseUtil());
                    IModuleManager iModuleManager11 = this;
                    iModuleManager.setIModule(new TitleScreenUtil());
                    IModuleManager iModuleManager12 = this;
                    iModuleManager.setIModule(new Windows());
                    IModuleManager iModuleManager13 = this;
                    iModuleManager.setIModule(new ItemReferenceUtil());
                    IModuleManager iModuleManager14 = this;
                    iModuleManager.setIModule(new ClientboundSystemChatPacketUtil2());
                    IModuleManager iModuleManager15 = this;
                    iModuleManager.setIModule(new EntityUtil2());
                    IModuleManager iModuleManager16 = this;
                    iModuleManager.setIModule(new ClientboundSystemChatPacketUtil());
                    IModuleManager iModuleManager17 = this;
                    iModuleManager.setIModule(new PairUtil());
                    IModuleManager iModuleManager18 = this;
                    iModuleManager.setIModule(new ToggleableModuleUtil3());
                    IModuleManager iModuleManager19 = this;
                    iModuleManager.setIModule(new ExtraChat());
                    IModuleManager iModuleManager20 = this;
                    iModuleManager.setIModule(new BigIntegerUtil2());
                    IModuleManager iModuleManager21 = this;
                    iModuleManager.setIModule(new ContextActionUtil());
                    IModuleManager iModuleManager22 = this;
                    iModuleManager.setIModule(new EventPlayerConnectionUtil());
                    IModuleManager iModuleManager23 = this;
                    iModuleManager.setIModule(new ToggleableModuleUtil());
                    IModuleManager iModuleManager24 = this;
                    iModuleManager.setIModule(new GCMParameterSpecUtil());
                    IModuleManager iModuleManager25 = this;
                    iModuleManager.setIModule(new PlayerInfoUtil());
                    IModuleManager iModuleManager26 = this;
                    iModuleManager.setIModule(new Timestamps());
                    IModuleManager iModuleManager27 = this;
                    iModuleManager.setIModule(new JsonObjectUtil2());
                    IModuleManager iModuleManager28 = this;
                    iModuleManager.setIModule(new AABBUtil());
                    IModuleManager iModuleManager29 = this;
                    iModuleManager.setIModule(new Aura());
                    IModuleManager iModuleManager30 = this;
                    iModuleManager.setIModule(new AutoArmor());
                    IModuleManager iModuleManager31 = this;
                    iModuleManager.setIModule(new BlockPosUtil2());
                    IModuleManager iModuleManager32 = this;
                    iModuleManager.setIModule(new ServerboundSetCarriedItemPacketUtil());
                    IModuleManager iModuleManager33 = this;
                    iModuleManager.setIModule(new AutoEXP());
                    IModuleManager iModuleManager34 = this;
                    iModuleManager.setIModule(new AutoSurround());
                    IModuleManager iModuleManager35 = this;
                    iModuleManager.setIModule(new AutoTotem());
                    IModuleManager iModuleManager36 = this;
                    iModuleManager.setIModule(new EntityUtil());
                    IModuleManager iModuleManager37 = this;
                    iModuleManager.setIModule(new EntityUtil5());
                    IModuleManager iModuleManager38 = this;
                    iModuleManager.setIModule(new DrawModeUtil());
                    IModuleManager iModuleManager39 = this;
                    iModuleManager.setIModule(new BowItemUtil());
                    IModuleManager iModuleManager40 = this;
                    iModuleManager.setIModule(new LivingEntityUtil2());
                    IModuleManager iModuleManager41 = this;
                    iModuleManager.setIModule(new BlockPosUtil5());
                    IModuleManager iModuleManager42 = this;
                    iModuleManager.setIModule(new HotbarReplenish());
                    IModuleManager iModuleManager43 = this;
                    iModuleManager.setIModule(new BindManagerBaseUtil());
                    IModuleManager iModuleManager44 = this;
                    iModuleManager.setIModule(new DeathScreenUtil());
                    IModuleManager iModuleManager45 = this;
                    iModuleManager.setIModule(new ItemStackUtil4());
                    IModuleManager iModuleManager46 = this;
                    iModuleManager.setIModule(new MathUtilsUtil());
                    bl = JsonConfigurationUtil.CONST_4222;
                }
                if (n != 0) break block9;
                if (bl) {
                    this.setIModule(new AutoHole());
                }
                IModuleManager iModuleManager = this;
                iModuleManager.setIModule(new CipherUtil13());
                iModuleManager.setIModule(new MatchExceptionUtil2());
                IModuleManager iModuleManager47 = this;
                this.setIModule(new ServerboundPlayerCommandPacketUtil());
                IModuleManager iModuleManager48 = this;
                iModuleManager.setIModule(new AnimationUtil());
                IModuleManager iModuleManager49 = this;
                iModuleManager.setIModule(new AnimationUtil2());
                IModuleManager iModuleManager50 = this;
                iModuleManager.setIModule(new AnimationUtil4());
                IModuleManager iModuleManager51 = this;
                iModuleManager.setIModule(new BlockEntityUtil2());
                IModuleManager iModuleManager52 = this;
                iModuleManager.setIModule(new AutoNametag());
                IModuleManager iModuleManager53 = this;
                iModuleManager.setIModule(new AutoReconnect());
                IModuleManager iModuleManager54 = this;
                iModuleManager.setIModule(new VersionUtil3());
                IModuleManager iModuleManager55 = this;
                iModuleManager.setIModule(new AutoShear());
                IModuleManager iModuleManager56 = this;
                iModuleManager.setIModule(new AutoTrader());
                if (n != 0) break block10;
                bl = JsonConfigurationUtil.CONST_4222;
            }
            if (bl) {
                this.setIModule(new AutoSorter());
            }
            IModuleManager iModuleManager = this;
            iModuleManager.setIModule(new ExtraChest());
            iModuleManager.setIModule(new ExtraCraft());
            IModuleManager iModuleManager57 = this;
            this.setIModule(new WindowViewHandlerBaseUtil3());
            IModuleManager iModuleManager58 = this;
            iModuleManager.setIModule(new HashSetUtil());
            IModuleManager iModuleManager59 = this;
            iModuleManager.setIModule(new VersionUtil4());
            IModuleManager iModuleManager60 = this;
            iModuleManager.setIModule(new ExtraTooltips());
            IModuleManager iModuleManager61 = this;
            iModuleManager.setIModule(new Gamemode());
            IModuleManager iModuleManager62 = this;
            iModuleManager.setIModule(new PlayerUtil2());
            IModuleManager iModuleManager63 = this;
            iModuleManager.setIModule(new CipherUtil5());
            IModuleManager iModuleManager64 = this;
            iModuleManager.setIModule(new DrawModeUtil3());
            IModuleManager iModuleManager65 = this;
            iModuleManager.setIModule(new Notifier());
            IModuleManager iModuleManager66 = this;
            iModuleManager.setIModule(new PingSpoof());
            IModuleManager iModuleManager67 = this;
            iModuleManager.setIModule(new PlayerInputUtil5());
            IModuleManager iModuleManager68 = this;
            iModuleManager.setIModule(new RichPresence());
            IModuleManager iModuleManager69 = this;
            iModuleManager.setIModule(new SkinBlink());
            IModuleManager iModuleManager70 = this;
            iModuleManager.setIModule(new AutoWalk());
            IModuleManager iModuleManager71 = this;
            iModuleManager.setIModule(new ServerboundPaddleBoatPacketUtil());
            IModuleManager iModuleManager72 = this;
            iModuleManager.setIModule(new ElytraFly());
            IModuleManager iModuleManager73 = this;
            iModuleManager.setIModule(new EntityUtil4());
            IModuleManager iModuleManager74 = this;
            iModuleManager.setIModule(new PairUtil3());
            IModuleManager iModuleManager75 = this;
            iModuleManager.setIModule(new ScrollbarUtil5());
            IModuleManager iModuleManager76 = this;
            iModuleManager.setIModule(new ToggleableModuleUtil5());
            IModuleManager iModuleManager77 = this;
            iModuleManager.setIModule(new IceBlockUtil());
            IModuleManager iModuleManager78 = this;
            iModuleManager.setIModule(new ServerboundContainerClickPacketUtil());
            IModuleManager iModuleManager79 = this;
            iModuleManager.setIModule(new BlockPosUtil7());
            IModuleManager iModuleManager80 = this;
            iModuleManager.setIModule(new ServerboundMovePlayerPacketUtil5());
            IModuleManager iModuleManager81 = this;
            iModuleManager.setIModule(new CommandProcessingSinkUtil2());
            IModuleManager iModuleManager82 = this;
            iModuleManager.setIModule(new BlockPosUtil6());
            IModuleManager iModuleManager83 = this;
            iModuleManager.setIModule(new WindowContentHandlerBaseUtil());
            IModuleManager iModuleManager84 = this;
            iModuleManager.setIModule(new BindManagerBaseUtil2());
            IModuleManager iModuleManager85 = this;
            iModuleManager.setIModule(new Vec3Util());
            IModuleManager iModuleManager86 = this;
            iModuleManager.setIModule(new ElementBaseUtil4());
            IModuleManager iModuleManager87 = this;
            iModuleManager.setIModule(new ServerboundMovePlayerPacketUtil4());
            IModuleManager iModuleManager88 = this;
            iModuleManager.setIModule(new ScrollbarUtil2());
            IModuleManager iModuleManager89 = this;
            iModuleManager.setIModule(new ServerboundMovePlayerPacketUtil());
            IModuleManager iModuleManager90 = this;
            iModuleManager.setIModule(new EnchantReferenceUtil());
            IModuleManager iModuleManager91 = this;
            iModuleManager.setIModule(new ScrollbarUtil3());
            IModuleManager iModuleManager92 = this;
            iModuleManager.setIModule(new PlayerInputUtil3());
            IModuleManager iModuleManager93 = this;
            iModuleManager.setIModule(new AutoEat());
            IModuleManager iModuleManager94 = this;
            iModuleManager.setIModule(new CommandExceptionUtil());
            IModuleManager iModuleManager95 = this;
            iModuleManager.setIModule(new ClipContextUtil());
            IModuleManager iModuleManager96 = this;
            iModuleManager.setIModule(new AutoTool());
            IModuleManager iModuleManager97 = this;
            iModuleManager.setIModule(new AutoWither());
            IModuleManager iModuleManager98 = this;
            iModuleManager.setIModule(new StringUtilsUtil3());
            IModuleManager iModuleManager99 = this;
            iModuleManager.setIModule(new ChorusControl());
            IModuleManager iModuleManager100 = this;
            iModuleManager.setIModule(new FastUse());
            IModuleManager iModuleManager101 = this;
            iModuleManager.setIModule(new BlockEntityUtil());
            IModuleManager iModuleManager102 = this;
            iModuleManager.setIModule(new CommandProcessingSinkUtil());
            IModuleManager iModuleManager103 = this;
            iModuleManager.setIModule(new EntityHitResultUtil());
            IModuleManager iModuleManager104 = this;
            iModuleManager.setIModule(new ToggleableModuleUtil6());
            IModuleManager iModuleManager105 = this;
            iModuleManager.setIModule(new PacketLogger());
            IModuleManager iModuleManager106 = this;
            iModuleManager.setIModule(new ScrollbarUtil4());
            IModuleManager iModuleManager107 = this;
            iModuleManager.setIModule(new DispatchExceptionUtil());
            IModuleManager iModuleManager108 = this;
            iModuleManager.setIModule(new TimerUtil3());
            IModuleManager iModuleManager109 = this;
            iModuleManager.setIModule(new WindowContentHandlerBaseUtil3());
            IModuleManager iModuleManager110 = this;
            iModuleManager.setIModule(new StringCaptureUtil());
            IModuleManager iModuleManager111 = this;
            iModuleManager.setIModule(new MathUtilsUtil2());
            IModuleManager iModuleManager112 = this;
            iModuleManager.setIModule(new ServerboundContainerClosePacketUtil());
            IModuleManager iModuleManager113 = this;
            iModuleManager.setIModule(new BlockOutline());
            IModuleManager iModuleManager114 = this;
            iModuleManager.setIModule(new ItemUtilsUtil2());
            IModuleManager iModuleManager115 = this;
            iModuleManager.setIModule(new LerpingBossEventUtil());
            IModuleManager iModuleManager116 = this;
            iModuleManager.setIModule(new ServerboundMovePlayerPacketUtil2());
            IModuleManager iModuleManager117 = this;
            iModuleManager.setIModule(new BlockPosUtil3());
            IModuleManager iModuleManager118 = this;
            iModuleManager.setIModule(new PlayerInputUtil());
            IModuleManager iModuleManager119 = this;
            iModuleManager.setIModule(new VersionUtil5());
            IModuleManager iModuleManager120 = this;
            iModuleManager.setIModule(new ESP());
            IModuleManager iModuleManager121 = this;
            iModuleManager.setIModule(new Freecam());
            IModuleManager iModuleManager122 = this;
            iModuleManager.setIModule(new IKeyUtil3());
            IModuleManager iModuleManager123 = this;
            iModuleManager.setIModule(new VersionUtil());
            IModuleManager iModuleManager124 = this;
            iModuleManager.setIModule(new ItemReferenceUtil2());
            IModuleManager iModuleManager125 = this;
            iModuleManager.setIModule(new BlockPosUtil());
            IModuleManager iModuleManager126 = this;
            iModuleManager.setIModule(new LogoutSpots());
            IModuleManager iModuleManager127 = this;
            iModuleManager.setIModule(new Nametags());
            IModuleManager iModuleManager128 = this;
            iModuleManager.setIModule(new NoRender());
            IModuleManager iModuleManager129 = this;
            iModuleManager.setIModule(new ContextActionUtil2());
            IModuleManager iModuleManager130 = this;
            iModuleManager.setIModule(new BlockReferenceUtil());
            IModuleManager iModuleManager131 = this;
            iModuleManager.setIModule(new Search());
            IModuleManager iModuleManager132 = this;
            iModuleManager.setIModule(new PlayerUtil3());
            IModuleManager iModuleManager133 = this;
            iModuleManager.setIModule(new ScrollbarUtil());
            IModuleManager iModuleManager134 = this;
            iModuleManager.setIModule(new PlayerInputUtil6());
            IModuleManager iModuleManager135 = this;
            iModuleManager.setIModule(new ViewModel());
            IModuleManager iModuleManager136 = this;
            iModuleManager.setIModule(new BlockUtil());
            IModuleManager iModuleManager137 = this;
            iModuleManager.setIModule(new IKeyUtil());
            IModuleManager iModuleManager138 = this;
            iModuleManager.setIModule(new BlockHitResultUtil());
            IModuleManager iModuleManager139 = this;
            iModuleManager.setIModule(new AutoTunnel());
            IModuleManager iModuleManager140 = this;
            iModuleManager.setIModule(new EntityUtil6());
            IModuleManager iModuleManager141 = this;
            iModuleManager.setIModule(new SpawnerBlockEntityUtil());
            IModuleManager iModuleManager142 = this;
            iModuleManager.setIModule(new BlockTweaks());
            IModuleManager iModuleManager143 = this;
            iModuleManager.setIModule(new DrawModeUtil2());
            IModuleManager iModuleManager144 = this;
            iModuleManager.setIModule(new CommandExceptionUtil3());
            IModuleManager iModuleManager145 = this;
            iModuleManager.setIModule(new FastBreak());
            IModuleManager iModuleManager146 = this;
            iModuleManager.setIModule(new BlockItemUtil());
            IModuleManager iModuleManager147 = this;
            iModuleManager.setIModule(new PlayerInputUtil2());
            IModuleManager iModuleManager148 = this;
            iModuleManager.setIModule(new WindowViewHandlerBaseUtil());
            IModuleManager iModuleManager149 = this;
            iModuleManager.setIModule(new CommandUtilsUtil2());
            IModuleManager iModuleManager150 = this;
            iModuleManager.setIModule(new NewChunks());
            IModuleManager iModuleManager151 = this;
            iModuleManager.setIModule(new WindowViewHandlerBaseUtil2());
            IModuleManager iModuleManager152 = this;
            iModuleManager.setIModule(new ServerboundPlayerActionPacketUtil());
            IModuleManager iModuleManager153 = this;
            this.setIModule(new Nuker());
            iModuleManager153.setIModule(new Scaffold());
            IModuleManager iModuleManager154 = this;
            this.setIModule(new SelfBlock());
            IModuleManager iModuleManager155 = this;
            iModuleManager153.setIModule(new SourceRemover());
            IModuleManager iModuleManager156 = this;
            iModuleManager153.setIModule(new Timer());
            IModuleManager iModuleManager157 = this;
            iModuleManager153.setIModule(new WaypointUtil2());
            iModuleManager153.list.sort(Comparator.comparing(INamed::getName));
        }
    }

    public boolean calcBool_94(JsonElement object) {
        long l = longValue ^ 0x679F211704ABL;
        IModuleManager iModuleManager = iModuleManager2;
        object = object.getAsJsonArray().iterator();
        int n = IModuleManager.getInt_76();
        while (object.hasNext()) {
            IModuleManager iModuleManager2 = (JsonElement)object.next();
            try {
                iModuleManager2 = iModuleManager2.getAsJsonObject();
                long cfr_ignored_0 = 0xE07630675D531EAL ^ l;
                String string = iModuleManager2.get("name").getAsString();
                iModuleManager.getFeature(string).ifPresent(arg_0 -> IModuleManager.lambda$deserialize$0((JsonObject)iModuleManager2, arg_0));
            }
            catch (Throwable throwable) {
                long cfr_ignored_1 = 0x6B0EBF9EACF825E0L ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[3 ^ 3] = throwable;
                JsonConfigurationUtil.CONST_4230.error("Failed to deserialize module", objectArray);
                if (n == 0) continue;
            }
        }
        return true;
    }

    public static void setInt_25(int n) {
        intValue = n;
    }

    public static int getInt_76() {
        return intValue;
    }

    public static int getInt_77() {
        int n = IModuleManager.getInt_76();
        if (n == 0) {
            return 41;
        }
        return 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                IModuleManager.longValue = VectorUtil.calcUtil3_2(-1259338274481149544L, 2759690503678963488L, MethodHandles.lookup().lookupClass()).calcLong_10(218388121878763L);
                var9 = IModuleManager.longValue ^ 139768977259912L;
                IModuleManager.listOfObject = new Object[119];
                IModuleManager.listOfString_2 = new String[119];
                IModuleManager.doVoid_696();
                IModuleManager.map = new HashMap<K, V>(13);
                IModuleManager.setInt_25(0);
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
                var7_3 = new String[6];
                var5_4 = 0;
                var4_5 = "\u00d8^hh\u00e2\u00b1\u0092LX\u001d\u00187o\u007f\u00abx\u0010\u00e5\u00aaC\u00a1\u00c3\u0096VH\u0094\u00a1\u00a6+\u001dE\u001c\u00ff\u0010\u00ef\u00ad\u00e6\u00a7\u0086w!\u00c5\u00faA,R\u009d\u00b2t\u00b0\u0010\u00ee\u00d4\u008cx\u00c5\u009bA\u00ce\u00a0\u00d1\u0087\u00c7O\u00e0\u00e2\u0001";
                var6_6 = "\u00d8^hh\u00e2\u00b1\u0092LX\u001d\u00187o\u007f\u00abx\u0010\u00e5\u00aaC\u00a1\u00c3\u0096VH\u0094\u00a1\u00a6+\u001dE\u001c\u00ff\u0010\u00ef\u00ad\u00e6\u00a7\u0086w!\u00c5\u00faA,R\u009d\u00b2t\u00b0\u0010\u00ee\u00d4\u008cx\u00c5\u009bA\u00ce\u00a0\u00d1\u0087\u00c7O\u00e0\u00e2\u0001".length();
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
                    var7_3[var5_4++] = IModuleManager.calcString_629(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00d0HK\u00fe\u00f1\u00c9\u0012\u00ad\u0016\u00ff\u00dbe\u00bb[1s\u00dc\u00fd\u00d9z<#g\u00c6\u00bf\u00bd\u001a\u0080\u0093mY7\u007f\u009cM,m\u0019\u00d5\u00ac#\u00ea K\u0011t\u00be\u00cf\u00104\u00a5\u00cet44Nf\u0000\u00aa:\u00b2h\u0081[\u0014";
                    var6_6 = "\u00d0HK\u00fe\u00f1\u00c9\u0012\u00ad\u0016\u00ff\u00dbe\u00bb[1s\u00dc\u00fd\u00d9z<#g\u00c6\u00bf\u00bd\u001a\u0080\u0093mY7\u007f\u009cM,m\u0019\u00d5\u00ac#\u00ea K\u0011t\u00be\u00cf\u00104\u00a5\u00cet44Nf\u0000\u00aa:\u00b2h\u0081[\u0014".length();
                    var3_7 = 48;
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
                    var7_3[var5_4++] = IModuleManager.calcString_629(var8_9).intern();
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
        IModuleManager.listOfString = var7_3;
        IModuleManager.listOfString_1 = new String[6];
        IModuleManager.listOfString[1] = "++BG\u0096\u0084\u00c8}";
        IModuleManager.listOfString[5] = "X\u00cc\u00e4\u00c4\u008a:\u00f0,";
        IModuleManager.listOfString_2[3] = "java/lang/Boolean";
        IModuleManager.listOfString_2[15] = "java/lang/Void";
        IModuleManager.listOfString_2[17] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_321(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_629(byte[] byArray) {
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

    private static String calcString_630(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x334E;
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
            IModuleManager.listOfString_1[n2] = IModuleManager.calcString_629(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_834(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IModuleManager.calcString_630(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_943(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_836(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 58;
            case 2 -> 14;
            case 3 -> 4;
            case 4 -> 46;
            case 5 -> 47;
            case 6 -> 1;
            case 7 -> 40;
            case 8 -> 51;
            case 9 -> 26;
            case 10 -> 25;
            case 11 -> 17;
            case 12 -> 11;
            case 13 -> 18;
            case 14 -> 7;
            case 15 -> 8;
            case 16 -> 62;
            case 17 -> 52;
            case 18 -> 60;
            case 19 -> 5;
            case 20 -> 41;
            case 21 -> 50;
            case 22 -> 10;
            case 23 -> 0;
            case 24 -> 59;
            case 25 -> 13;
            case 26 -> 57;
            case 27 -> 20;
            case 28 -> 39;
            case 29 -> 31;
            case 30 -> 2;
            case 31 -> 16;
            case 32 -> 45;
            case 33 -> 38;
            case 34 -> 53;
            case 35 -> 56;
            case 36 -> 42;
            case 37 -> 23;
            case 38 -> 63;
            case 39 -> 24;
            case 40 -> 49;
            case 41 -> 33;
            case 42 -> 9;
            case 43 -> 6;
            case 44 -> 27;
            case 45 -> 21;
            case 46 -> 32;
            case 47 -> 12;
            case 48 -> 54;
            case 49 -> 48;
            case 50 -> 43;
            case 51 -> 30;
            case 52 -> 55;
            case 53 -> 15;
            case 54 -> 44;
            case 55 -> 28;
            case 56 -> 37;
            case 57 -> 36;
            case 58 -> 29;
            case 59 -> 19;
            case 60 -> 34;
            case 61 -> 3;
            case 62 -> 22;
            default -> 61;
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
        IModuleManager.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_696() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "L\u0019m\u0011u\u001bP\u0003oMo\u000f@\u0000$\\k\u0007F\u0005~\u0011f\u001eJEiPi\bJ\f$|h\u0000E\u0002mJu\u000fW\u0002eQ";
        objectArray[1] = "\r\u000eF\u0016W\r\bAv\u001e\u0015\u0001";
        objectArray[2] = "c\u000e\u0015Tsr\u007f\u0014\u0017\bifo\u0017\\\u0019mni\u0012\u0006Thj|\u0010\\\u0081";
        objectArray[3] = Boolean.TYPE;
        IModuleManager.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "W\f\u0007]\u0010KK\u0016\u0005\u0001\n_[\u0015N\u0010\u000eW]\u0010\u0014]\u043d";
        objectArray[5] = "7)*fN<+3(:T(;0c+P =59f\u02d8";
        objectArray[6] = "\u0019\u00054}\"_\u0005\u001f6!8K\u0015\u001c}0<C\u0013\u0019'}9G\u0006\u001b}\u020f";
        objectArray[7] = "\u0001ex\u0000L\u0019\u001d\u007fz\\V\r\r|1MQ\u001e\u000b9lKJ\u0018\u0007yx\u0000m\t\u001acv@Y";
        objectArray[8] = "\u0007o_zS8\u001bu]&I,\u000bv\u00167M$\rsLzH \u0018q\u0016\u02d5";
        objectArray[9] = "F\fw3W\u0004Z\u0016uoM\u0010J\u0015>~I\u0018L\u0010d3D\u0001@PsrK\u0017@\u0019>WV\u001eG=\u007fsC\u0018N\u000bb|Q\u0018F\u0010";
        objectArray[10] = "\u0013s(dpO\u0013s?8|@\t8?&|U\u000eIm\u007f,";
        objectArray[11] = "\u001e\u0016\\T8^\u0002\f^\b\"J\u0012\u000f\u0015\u0019&B\u0014\nOT+[\u0018JN\u0013d\\\u0018\n_\u0015=\u0005&\rU\u001e%\\'\r^\r\u0002J\u001f\u0000W\u001f8i\u0010\u0017^";
        objectArray[12] = "84\u001d4^r3;\f{#j <\u00052";
        objectArray[13] = "msw7p\u001dqiukj\taj>zn\u0001god7c\u0018k/Blq\u0000gsXxa\u0003CQY";
        objectArray[14] = "VH\u001b\u0011Hx]G\n^4aRG\f\u0012\nq";
        objectArray[15] = Void.TYPE;
        IModuleManager.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "\u001f2_m^y\u0003(]1Dm\u0013+\u0016 C~\u0015nK&^e\u0011,Q9I\"9\u0013]1Em\u001c)B\"N`\u0015";
        objectArray[17] = Integer.TYPE;
        IModuleManager.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "/d\u0018\\[P3~\u001a\u0000AD#}Q\u0011EL%x\u000b\\@H0zQ\u048a";
        objectArray[19] = "!2\u001d9\u0012E?:\u0007vpY8'";
        objectArray[20] = "0L\u0003n>/.D\u0019!Y.?_\u0014{\u007f(";
        objectArray[21] = "tkK\u0019\u0000\\\u007fdZVaRto^\f";
        objectArray[22] = "]vG`7&AlE<-2Qo\u000e-):WjT`$#[*F+$'GvE`(<VqL+k\u001e]`U\" ";
        objectArray[23] = "\r\u001bvS7K\u0011\u0001t\u000f-_\u0001\u0002?\u001e*L\u0007Gr\u0012(S\u0003\u0007uS\u0004\\\u0011\u001dc\u001c&J!\u0006|\u0010$P\u0006";
        objectArray[24] = "7 Oi@?;(N\"\t7' Lim#;!g+B=1!V";
        objectArray[25] = "\b;<\u001aQF\u0014!>FKR\u0004\"uWLA\u0002g2ZWV\u0015/:WF@I\u0000\u0015UNV\u0003";
        objectArray[26] = "g\fnJuK\u0012,eEd\u0004o4vBmM\u0007";
        objectArray[27] = "\u0015vy\u0016c|\u000b~cY\u0002y\u000b~`\u0019,e";
        objectArray[28] = "K\u0012Q2\"->7T}\u0012%|;\u0000";
        objectArray[29] = "@1\u0017[\u0013'\\+\u0015\u0007\t3L(^\u0016\r;J-\u0004[\b?_/^\u0494";
        objectArray[30] = "$Y_\u001a)28C]F3&(@\u0016W7..EL\u001a:7\"\u0005^Q:3>Y]\u001a8(&FYZ?i*Y_\u001a\u001e)(CYZ/\u0015.M]F>)(N";
        objectArray[31] = "XRBD\u001b/DH@\u0018\u0001;TK\u000b\t\u0006(R\u000eI\u0005\u000e=^NBD \u0016XG";
        objectArray[32] = "\u000bb>Tz\u001a~B5[kU\u001fL>Po\u000fk";
        objectArray[33] = "q%\u0003Jl\u001f}-\u0002\u0001%\u0017a%\u0000JA\u0003}$/\u0016y\u0011k";
        objectArray[34] = "\u0001\u0011/:Wg\r\u0019.q\u001eo\u0011\u0011,:z{\r\u0010\rvZm\u0001\n";
        objectArray[35] = ">\u0006WODt\"\u001cU\u0013^`2\u001f\u001e\u0002Ys4Z\\\u000eQf8\u001aWOzn6\u0013U\u0013";
        objectArray[36] = "'$H\u0005\u0014p9,RJ\\p#&J\rUkc\u0006Q\nIp  L";
        objectArray[37] = ">XN5?\u001c5W_zR\u00185Kk1`\u00051W[1";
        objectArray[38] = "&8\u0002_\u0007\u0017:\"\u0000\u0003\u001d\u0003*!K\u0012\u0019\u000b,$\u0011_\u0014\u0012 d\u0003\u0014\u0014\u0016<8\u0000_\u0018\r-?\t\u0014[+\u0004%\u0001\u0004\u0019\u0007";
        objectArray[39] = "\u0000p3sT8\u001ex)<9\"\u0007a$`\u001b9\u0005c";
        objectArray[40] = "DE#yqQZM969Q@G!q0J\u0000b v<PGK;";
        objectArray[41] = "*neN\\D6tg\u0012FP&w,\u0003BX rvNG\\5p,\u0425";
        objectArray[42] = "wfe\u0013\n\u0019k|gO\u0010\r{\u007f,^\u0017\u001e}:gK\u001d\u0002l:GK\u001d\u0002lVwN";
        objectArray[43] = "[?tm?\\E7n\"YHB6Qie";
        objectArray[44] = "Yz\u000fn{|E`\r2ahUcF#e`Sf\u001cn`dFdF\u025c";
        objectArray[45] = "&\u0010\tv\u0017z:\n\u000b*\rn*\t@;\n},L\u00076\u0011j;\u0004\u000f;\u0000|g+<=\u0003j;\u0007\u0000;\u0000n+\u000e\u000b";
        objectArray[46] = "o\t',\t\u0003h\u0000,7y\u0016n\u00019$\u0003\fy\u0006B\"\u0007V}\u001b((\u0015Wtk+4\u0007]aW~5\u0015W\u0013";
        objectArray[47] = "\u001f;o\u001d\\r\u001dggQ6\u0121$=w]IeIcm\u0007T\u0019";
        objectArray[48] = "i]$nTB,\fn1&\u0207SY{1TC7[e8^'";
        objectArray[49] = "kG9x+jc\u0002)&F8?\u0002\u0002)#:RN 8|(<\f<zyW";
        objectArray[50] = "&!)6TL%+o4.@,-\u0016-\u0015J'&+#JO<A\u007f6P\u00192}*7B\u0013@";
        objectArray[51] = "-\u0007\u000b^8:/[\u0003\u0012R\u00a5\u0016Q\u0018]7:p\\\fF Q";
        objectArray[52] = "\u0010JNPU\u000f]J\t\u0010:\u023c-\u0013\u0013\u0011YE@\u0016J\u001eS";
        objectArray[53] = "{B\u0004\u0011-L)\u0000G\u0014]\u0006KBZ\tgU%\u0000FKb*{\u0016FK\"D9\n\u0004N]";
        objectArray[54] = "?GY#hJ}[\u001b&\u0017IiOZFvXo#\u0011}o\u001epMSa-\u001b\u000f\u0019Gg(\u001avQQ|q$";
        objectArray[55] = "I$VcgSG{Sx\u0000\u0001Dc|\u007fB\u0015Nyrnb\u0003Bc5bxTXn\rtn\u0003N\u001f";
        objectArray[56] = "\u0018\u000b\u007f\u0005H5\u0010[h@(%\u001fJuSL?\u0000]\u0014WVe\u001c@~]Dd\u00150";
        objectArray[57] = "\u001e\u0019\u0015Ssm\u001cE\u001d\u001f\u0019\u0560%\u001e\u0011\\&8\\V\u0007G\u007f";
        objectArray[58] = "F\u00115_%\u0006EO:AXXV\u0018%S$^Pu2W$UE\t=]d]*";
        objectArray[59] = "\u0001ZNu\u001b(\rWOu+\u007f\u0006\u0013H\u007f+pR\u0011O>\u0011|_\u0010O\u000e";
        objectArray[60] = "Q\u0018-aM+TA\"k|9\u0015\u001foo|,T\u0015,b\u0017$\u0004\u0002i\u0002\u0015=\u0011Na>@<\u0003D\u0013";
        objectArray[61] = "\u0016\u0002\u0012NR\u000f\u001eG\u0002\u0010?VN@\u00138^VB@o\u0015\u0005\tPB^\u0017\u0005P\u001f;";
        objectArray[62] = "TqJ\bBZ\u001b<]\u0000x\u0183i{RNGY\u00103DU\u001eg\u0000:J\u0000\n[U;X\nx";
        objectArray[63] = "sD\u00172Hz>DPr'\u010dNOH'B|qL\u0016(\\";
        objectArray[64] = "\t6\u000f\u0013\u0000\\\u0005;\u000e\u00130\u0001\u0005\u0007\u0018\u0016\u000b\b\u001bm\u0012\u0004\n\u0001keD\u0012KVQiI\u0013Kf";
        objectArray[65] = "\u000b&FF\u0010iF&\u0001\u0006\u007f}[=3T\u0016nK;\u00109OvN{\u0002W\rj\f~}[NhMqGWCiMA";
        objectArray[66] = "\u00075D|ek\u001e?\u001a`\u0001\u0445|-\u00164xf\u00154\u001cjd";
        objectArray[67] = "Py._i\u000eR%&\u0013\u0003\u0523k8.K`\u0015\u0005?'@{";
        objectArray[68] = "l@hO\u000f\u0007~[yL`D\u000f\u000ebOZ\u0017aL~\r_h?Z~\r\u001f\u0006}F<\b`";
        objectArray[69] = "LSZ\t\u0005Q\u0003\u001eM\u0001?\u056dqYBO\u0000R\b\u0011TTYl";
        objectArray[70] = "Q]\u0010:\u001fmHZ\u00187v<@Qy'\bnBM\u0013-\u001aoK=C,\bj\u0012D\u000b:\u00133,";
        objectArray[71] = "d\r-]\u00190!\\g\u0002k.7Kq/\f30Tsd\u0006/ [p\u0014\u000b0!5&\u0002\u0015j`Ln\u0014\u000e3^";
        objectArray[72] = "ZZ)\u0014$q\u001f\u000bcKVn\r\u0006\u007fD:_\u0007\u0004vL9\u0014\r\u0018fC:d\u0000\u0007g-lr\u001e]&T$d\u0005\u0004\u0018";
        objectArray[73] = "r`PV Akj\u000eJD\u0474\tj\u001aQtZ5?\u001bC~(";
        objectArray[74] = "}i4.=\f2$#&\u0007\u03ea@c,h8\u000f9+:sa1";
        objectArray[75] = "d\u0006Tx\t&)\u0006\u00138f\u053aY\nVa\f!%\u0011\u0012kW]";
        objectArray[76] = "h\u0004no3``A~1^0!\\h+%]k[mh`$#Mv1^";
        objectArray[77] = "%\u0018nB/[h\u0018)\u0002@I\u0018@j_yYa\u0006h\u0001} '@7\u00049YaBi\u0000@";
        objectArray[78] = "x-*\u0004\u001b-vr/\u001f|\u007fuj\u0000\u0018>k\u007fp\u0000\u0019\u0006yi\u0016/\u0003Ckbs,\t\u0005i\u0018";
        objectArray[79] = "\u0016}\u0007O0vF?C\nQ$\u0002l\u0011\r<\u0004\u001fd\u001d\u00187#xn\u001aN5pDn\t\r=O";
        objectArray[80] = "caUK*_0=J\u0013Q\u016c\u0000h\u000bUiY=`NE7";
        objectArray[81] = ",co30^ac(s_\u057d\u0011>22`\u001bhv$)9";
        objectArray[82] = "7xGi\u0017^;uFi'\u0005;\u0011G\u007f\\\t35=jB\t>tR-Y\u001alITiYT'u\u0001hK^U";
        objectArray[83] = "CND%;MA\u0012LiQ\u03eexH\u001b6 L\u0013JG>l";
        objectArray[84] = "b/.\u0016:9o;5\u0001Q%d1=\b-2s\u00101\u001a-\"s3\\\u001c3`ma`\u001c #e^5\b/o{b`\t=e\t";
        objectArray[85] = "\u0018\u001c6v\u001b\rF\u0006lkg\u0157#Vcq]\u001fM\u0014\u007f3X`J\u001dy9\u0015\\\u001f\u001ck3g";
        objectArray[86] = "m\u001bd\u0000\u0005< \u001b#@j\u038dP\u0017f\u0019\u0000;,\f\"\u0013[G";
        objectArray[87] = "m\u0004 >\u0002\u0001c[%%eS`C\n\">@w^%6e\fiGy&\u000bNu\u0005|Y";
        objectArray[88] = "Re.\u0012\r\tP9&^g\u014ei%)\u001c\u0004\u000f\u0011(0\u001d\u0017b";
        objectArray[89] = "jo=({\u0017(s\u007f-\u0004\u0014#v,v\u007f85m\"hi23p(\u00124\u001d\"1:|v\u0001`4E(b\u0007e5<`t\u001c<\u000b";
        objectArray[90] = " \u0018\u0005z?(/\u0012ErP2 \u0005\u0005\u0016=*v\u001b\t|78w\u0012y";
        objectArray[91] = "BT(\u0007VJA^n\u0005,NXYm\u0015PH^4z\u0011PCKHu\u001b\u0010K$";
        objectArray[92] = "a<1\u001c\b\u000fc`9Pb\u02c0Z;k\\[\u0016?~:\u0016\u0004d";
        objectArray[93] = "]z\u001d`n$\u0010zZ \u0001\u0449``Fvq6XyA~|";
        objectArray[94] = " p0T@5\",8\u0018*\u0572\u001b*5EJ`*+8UJ";
        objectArray[95] = "|#&w%\u0018q:'dH\u001al)8o4\r{F'm*\n?7;h)\u001d\u0001/\"jx\u0012=z#xr`";
        objectArray[96] = "%\u001aW*,$-_GtAxgoKh,r`DPcA#z]\u0015,8klFL\u0012";
        objectArray[97] = "\u0006IWVyMDU\u0015S\u0006Y[UK\u0005mN6UIQ6\u0013SKT\u0010\u007f#NK\u0012\\6FPVS\u0015\u0006\u0013RU\u0015\u0013hQN\u0017\u0010l";
        objectArray[98] = "S\u001afa#\u0019\u0016K,>Q\u026biO-&?\u0010\u0019B2'QF\u000f\\hf(\u000e\u0019G1X8\u0007\u0017\u0012%dm\u0006\u0005\u0018W";
        objectArray[99] = "9\\\u0018yY\b6VXq6\u0014=J\"xF\bT\u000b\u0002k\tJ-C\u0014pPt";
        objectArray[100] = "2Vq'OD\u007fV6g \u0267\u000fQq;GX2_.>\\?5W4g\u001eF}A/> ";
        objectArray[101] = "Y|\u001b8l2@{\u00135\u0005aCz\u000e!dl_\u001c\u001f6>dTv\u0015$?m$&\u00146:4]n\u0002-c\n";
        objectArray[102] = "\u0010\u00127MJd\u001d\r6#Iy\u0001&(GK\u0014DQ4\u001bK)L\u0014$E&";
        objectArray[103] = "\u001fXHY\t#J\u0016PZr\"\u0001PE\u0019r\u007f\u001fR\u0018\u001c\u001c=\u0003\u0010\u001dc\u0017!\u0019M_\u0000\u001frE\u0010\"\n\t1KX\u001e_\b#A*";
        objectArray[104] = "-B=\u00034\u0003`BzC[\u03ef\u0010\\`\r>\u001e+\u001fgF:xy^xL)D,_jF[";
        objectArray[105] = "\f~cQn8\u000f lO\u0013n\fv\tYm<\u000ejcS\u007f=\u0007\u001a3Rm8^c{Dva`";
        objectArray[106] = "O0a8d?\u00020&x\u000b\u04f1r;>-n9M8`\"pD";
        objectArray[107] = "]~WW\u0005\u001cU.@\u0012e\u001bZ>Q\u0012\u0004\u001eS$N\u0005e\u001aI~R\u0018\u000f\u0010[\u007f[h_\u0011Iz\u0002\u0011\u0017\u0007R#<";
        objectArray[108] = "\u001fu/,p1Kpj;M4E\u007f},0+C\u001fyp? \u001ex+?7=.vk>}=\u0012#j,wO";
        objectArray[109] = "\u0016\u0014P\u001f3\u000b\u0000\u0002\u0007\tB\\\u001d\u0010j^&KJ\u0013\u0004\u001c:\tOl\nU!T\u0017Q\u0004\n$Op";
        objectArray[110] = ">V\\\u001dz\u0011oD\u0003Q\u0004\u00003WuHe\u0006%FG,eRgEAGn\u0000?M<";
        objectArray[111] = "\b~O#V.\n\"Go<\u01fe3yK,\u0003{J1]7Z";
        objectArray[112] = "9_!\u001b\u0005Ht_f[j\u0261\u0004S#\u0002\u0000OxHg\b[3mCdT\u0018\u000f8Bv^j";
        objectArray[113] = "18IY\u0017x4aFS&~u3\u001eFK^h8\u0019[Ihu7\u000b[As\u000fn\u0013B\u001cja,\u000f\u0000\u0019\u0015?:\u000f\u0000Y{}&M\u0005&+i`\u0014\u000bK.0o\u001e:";
        objectArray[114] = "\u0002 G2^\u0017\u0013z]l;\u0013\u001f'_fA\u0019\u001e-'t\u0000\u0015\u001e#Ct\u000b\t\u0016B]m[E\u001d-L7A\u001bx";
        objectArray[115] = "90\u0007YL*t0@\u0019#\u049c\u0004>GX\u0013#8kFJ\u0019Q";
        objectArray[116] = "3(@\u0015ynvy\nJ\u000bqd\u007f\u0010Wwfs[\u0016Jejf\u0010\u001cVuee`\u0011It\u000bc+\u001a\u0013k`k{\rV\u000bbrnA^77s|K,";
        objectArray[117] = "\u0012i,\nV-_ikJ9\u038b/n,\u0016^1\u0012`s\u0013EV";
        Object[] objectArray2 = objectArray;
        objectArray[118] = "uM`$ 3v\u0013o:]w~SvA'ny\u0014o.64cJ\n(&r)[6}'`#)";
    }

    private static Class calcClass_614(long l, long l2) {
        Class<?> clazz = null;
        int n = IModuleManager.calcInt_836(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IModuleManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1842(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1843(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1844(long l, long l2) {
        int n = IModuleManager.calcInt_836(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IModuleManager.calcClass_614(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IModuleManager.calcClass_614(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IModuleManager.calcField_1842(clazz3, string2, clazz2)) != null) {
                    IModuleManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IModuleManager.calcField_1843(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IModuleManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IModuleManager.calcClass_614(1509563559712560L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1842(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1843(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1844(long l, long l2) {
        int n = IModuleManager.calcInt_836(l, l2);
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
                clazz3 = IModuleManager.calcClass_614(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IModuleManager.calcClass_614(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IModuleManager.calcMethod_1842(clazz, string, clazz2, n2, classArray2)) != null) {
                        IModuleManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IModuleManager.calcClass_614(1509563559712560L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IModuleManager.calcMethod_1843(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IModuleManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IModuleManager.calcClass_614(1509563559712560L, 0L);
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

    private static MethodHandle calcMethodHandle_614(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == 'i' || c == 'q' || c == 'b') {
                field = IModuleManager.calcField_1844(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IModuleManager.calcMethod_1844(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_835(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IModuleManager.calcMethodHandle_614(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_944(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IModuleManager.class, "calcObject_834", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IModuleManager.class, "calcObject_835", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

