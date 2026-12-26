/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.internal.EventCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.CommandDataUtil;
import org.rusherhack.client.impl.CommandUtil;
import org.rusherhack.client.impl.ENADCommand;
import org.rusherhack.client.impl.JsonElementUtil;
import org.rusherhack.client.impl.ListArgParser;
import org.rusherhack.client.impl.ListArgParser2;
import org.rusherhack.client.impl.ListArgParser3;
import org.rusherhack.client.impl.ListArgParser4;
import org.rusherhack.client.impl.ListArgParser5;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.ListArgParser7;
import org.rusherhack.client.impl.NBBICommand;
import org.rusherhack.client.impl.ObjectArgParser;
import org.rusherhack.client.impl.ObjectArgParser2;
import org.rusherhack.client.impl.ObjectArgParser3;
import org.rusherhack.client.impl.ObjectArgParser4;
import org.rusherhack.client.impl.ObjectArgParser5;
import org.rusherhack.client.impl.ObjectArgParser6;
import org.rusherhack.client.impl.ObjectArgParser7;
import org.rusherhack.client.impl.ObjectArgParser8;
import org.rusherhack.client.impl.PairUtil2;
import org.rusherhack.client.impl.PlayerMessageUtil;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.StringJoinerUtil4;
import org.rusherhack.client.impl.UnknownCommandExceptionUtil;
import org.rusherhack.client.impl.Util14;
import org.rusherhack.client.impl.ValidationExceptionUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.ZmPsSrYyPoCommand;
import org.rusherhack.client.impl.bindCommand;
import org.rusherhack.client.impl.breedCommand;
import org.rusherhack.client.impl.connectCommand;
import org.rusherhack.client.impl.creditsCommand;
import org.rusherhack.client.impl.deathcoordsCommand;
import org.rusherhack.client.impl.debugdumpCommand;
import org.rusherhack.client.impl.disconnectCommand;
import org.rusherhack.client.impl.drawnCommand;
import org.rusherhack.client.impl.enemyCommand;
import org.rusherhack.client.impl.fakeplayerCommand;
import org.rusherhack.client.impl.findstrongholdCommand;
import org.rusherhack.client.impl.friendCommand;
import org.rusherhack.client.impl.helpCommand;
import org.rusherhack.client.impl.iCsIoCommand;
import org.rusherhack.client.impl.namemcCommand;
import org.rusherhack.client.impl.oAqICommand;
import org.rusherhack.client.impl.peekCommand;
import org.rusherhack.client.impl.pitchCommand;
import org.rusherhack.client.impl.pluginCommand;
import org.rusherhack.client.impl.reloadCommand;
import org.rusherhack.client.impl.resetCommand;
import org.rusherhack.client.impl.sendCommand;
import org.rusherhack.client.impl.shutdownCommand;
import org.rusherhack.client.impl.testCommand;
import org.rusherhack.client.impl.toggleCommand;
import org.rusherhack.client.impl.travelCommand;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.client.impl.zqmCommand;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.local.LocalAccess;

public final class SettingUtil3
extends CommandManager
implements TextSerializable {
    public String string;
    private final CommandDataUtil commandDataUtil;
    private final TextConfiguration textConfiguration;
    private static final Util14 CONST_3742;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe(priority=-9999)
    private void setEventCommand(EventCommand object) {
        long l = longValue ^ 0x56A81503AF0FL;
        SettingUtil3 settingUtil3 = object2;
        Object object2 = object;
        object = settingUtil3;
        Object object3 = object2;
        ((EventCommand)object3).setOutput((Component)((CommandManager)object).dispatcher.execute(CONST_3742, ((EventCommand)object3).getInput()));
    }

    public String getString() {
        long l = longValue ^ 0x1C82CD531F6BL;
        return this.getPrefix();
    }

    @Override
    public void registerFeature(AbstractCommand object) {
        long l = longValue ^ 0xE7988C557A0L;
        SettingUtil3 settingUtil3 = object2;
        Object object2 = object;
        object = settingUtil3;
        super.registerFeature((AbstractCommand)object2);
        JsonConfigurationUtil.jsonConfigurationUtil.getIFeatureConfigurableUtil().register((IReferenceable)object2);
    }

    public void setString(String object) {
        long l = longValue ^ 0x1765A4E1A321L;
        SettingUtil3 settingUtil3 = object2;
        Object object2 = object;
        object = settingUtil3;
        ((SettingUtil3)object).calcBool_147((String)object2);
        Object object3 = object;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(((SettingUtil3)object3).textConfiguration);
    }

    public boolean calcBool_147(String object) {
        long l = longValue ^ 0x4772FFE36468L;
        SettingUtil3 settingUtil3 = object2;
        Object object2 = object;
        object = settingUtil3;
        ((SettingUtil3)object).string = object2;
        ((SettingUtil3)object).string = ((SettingUtil3)object).getPrefix();
        return 3 >> 1;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        long l = longValue ^ 0x662AD80922CEL;
        int[] nArray = SettingUtil3.getIntArray_26();
        boolean bl2 = bl;
        SettingUtil3 settingUtil3 = this;
        boolean bl3 = bl2;
        if (nArray == null) {
            if (!bl3) {
                return (2 ^ 3) != 0;
            }
            bl3 = false;
        }
        return bl3;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-8170185784169000280L, -6293786746109363267L, MethodHandles.lookup().lookupClass()).calcLong_10(221927752300153L);
        long l = longValue ^ 0x308538D4BED6L;
        listOfObject = new Object[75];
        listOfString_2 = new String[75];
        SettingUtil3.doVoid_1005();
        map = new HashMap(13);
        SettingUtil3.setIntArray_25(null);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "l\u00ae\u0018\u00e9c\u0012\u0012\u0002\u00d3$\u00f5|\u001b6r\u00ba\u00e3\u0017e\b\u00d3[ qh@\u00a5\u00ec>\u008f\u00c7\u0003 \u001b\u00d0U\u00faC\u008eE\u00a7+Z\u00fe\u009a\r1\u00f00\u00b2L\u009bh/\u0000\u00e6\u0098V\u00b6HS\u00b1\u00bb\u0016\u00c7";
        int n2 = "l\u00ae\u0018\u00e9c\u0012\u0012\u0002\u00d3$\u00f5|\u001b6r\u00ba\u00e3\u0017e\b\u00d3[ qh@\u00a5\u00ec>\u008f\u00c7\u0003 \u001b\u00d0U\u00faC\u008eE\u00a7+Z\u00fe\u009a\r1\u00f00\u00b2L\u009bh/\u0000\u00e6\u0098V\u00b6HS\u00b1\u00bb\u0016\u00c7".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = SettingUtil3.calcString_1016(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                CONST_3742 = new Util14();
                SettingUtil3.listOfString_2[9] = "java/lang/Void";
                SettingUtil3.listOfString_2[10] = "java/lang/Boolean";
                SettingUtil3.listOfString_2[22] = "java/lang/Integer";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private void doVoid_1003() {
        long l = longValue ^ 0x6DF5FE18C5C8L;
        SettingUtil3 settingUtil3 = this;
        settingUtil3.commandProcessor.addArgumentParser(IFeature.class, new ObjectArgParser6());
        settingUtil3.commandProcessor.addArgumentParser(Font.class, new ObjectArgParser2());
        settingUtil3.commandProcessor.addArgumentParser(IKey.class, new ListArgParser4());
        settingUtil3.commandProcessor.addArgumentParser(Setting.class, new ObjectArgParser8());
        settingUtil3.commandProcessor.addArgumentParser(Setting$ValueHolder.class, new ListArgParser());
        settingUtil3.commandProcessor.addArgumentParser(PlayerReference.class, new ObjectArgParser());
        settingUtil3.commandProcessor.addArgumentParser(EntityType.class, new ObjectArgParser5());
        settingUtil3.commandProcessor.addArgumentParser(Block.class, new ObjectArgParser4());
        settingUtil3.commandProcessor.addArgumentParser(BlockReference.class, new ObjectArgParser3());
        settingUtil3.commandProcessor.addArgumentParser(Item.class, new ListArgParser7());
        settingUtil3.commandProcessor.addArgumentParser(ItemReference.class, new ObjectArgParser7());
        settingUtil3.commandProcessor.addArgumentParser(EnchantReference.class, new ListArgParser3());
        settingUtil3.commandProcessor.addArgumentParser(JsonElementUtil.class, new ListArgParser2());
        settingUtil3.commandProcessor.addArgumentParser(Waypoint.class, new ListArgParser6());
        settingUtil3.commandProcessor.addArgumentParser(IModule.class, new ListArgParser5());
        settingUtil3.commandProcessor.addArgumentParser(Module.class, new ListArgParser5());
    }

    public EventCommand calcEventCommand(String object, boolean bl) {
        Object object2;
        block10: {
            block9: {
                Object object3;
                int[] nArray;
                block8: {
                    String string;
                    Object object4;
                    block7: {
                        long l = longValue ^ 0x5399B1361B80L;
                        nArray = SettingUtil3.getIntArray_26();
                        SettingUtil3 settingUtil3 = object3;
                        object3 = object;
                        object = settingUtil3;
                        object4 = object3;
                        string = ((SettingUtil3)object).getPrefix();
                        if (nArray != null) break block7;
                        if (!((String)object4).startsWith(string)) break block8;
                        object4 = object3;
                        string = ((SettingUtil3)object).getPrefix();
                    }
                    object3 = ((String)object4).substring(string.length());
                }
                object3 = new EventCommand((String)object3);
                JsonConfigurationUtil.CONST_4221.post((Event)object3);
                JsonConfigurationUtil.CONST_4221.post((Event)object3, Stage.POST);
                if (!bl) break block9;
                object2 = object3;
                if (nArray != null) break block10;
                if (((EventCommand)object2).getOutputAsComponent() != null) {
                    ResizeableWindowUtil2.resizeableWindowUtil2.boolValue = 2 ^ 3;
                    ChatUtils.print(((EventCommand)object3).getOutputAsComponent());
                    ResizeableWindowUtil2.resizeableWindowUtil2.boolValue = 3 & 4;
                }
            }
            object2 = object3;
        }
        return object2;
    }

    public SettingUtil3() {
        long l = longValue ^ 0x2644ACA0F716L;
        long cfr_ignored_0 = 0x4E3DC68EE67F7FF2L ^ l;
        long cfr_ignored_1 = 0x1F9469238DD54377L ^ l;
        super(RusherHackAPI.createLogger("Commands"));
        this.textConfiguration = TextConfiguration.createConfiguration(SubscriberBase.calcString_1213("+(%*)),\u001885-!!?"));
        SettingUtil3 settingUtil3 = this;
        this.dispatcher = new UnknownCommandExceptionUtil(this);
        this.string = "*";
        this.doVoid_1003();
        this.doVoid_1004();
        SettingUtil3 settingUtil32 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().registerConfig(settingUtil32.textConfiguration, this);
        SettingUtil3 settingUtil33 = this;
        this.commandDataUtil = new CommandDataUtil(this);
        JsonConfigurationUtil.CONST_4221.subscribe(this);
    }

    public CommandDataUtil getCommandDataUtil() {
        long l = longValue ^ 0x79CC76281F56L;
        return this.commandDataUtil;
    }

    private void doVoid_1004() {
        block8: {
            boolean bl;
            block7: {
                long l = longValue ^ 0x6E3564F90451L;
                int[] nArray = SettingUtil3.getIntArray_26();
                bl = JsonConfigurationUtil.CONST_4219;
                if (nArray == null) {
                    if (bl) {
                        SettingUtil3 settingUtil3 = this;
                        settingUtil3.registerFeature(new debugdumpCommand());
                        SettingUtil3 settingUtil32 = this;
                        settingUtil3.registerFeature(new testCommand());
                    }
                    SettingUtil3 settingUtil3 = this;
                    settingUtil3.registerFeature(new zqmCommand());
                    SettingUtil3 settingUtil33 = this;
                    settingUtil3.registerFeature(new sendCommand());
                    bl = JsonConfigurationUtil.CONST_4222;
                }
                if (nArray != null) break block7;
                if (bl) {
                    this.registerFeature(new ValidationExceptionUtil());
                }
                SettingUtil3 settingUtil3 = this;
                settingUtil3.registerFeature(new bindCommand());
                settingUtil3.registerFeature(new creditsCommand());
                SettingUtil3 settingUtil34 = this;
                this.registerFeature(new drawnCommand());
                SettingUtil3 settingUtil35 = this;
                settingUtil3.registerFeature(new enemyCommand());
                SettingUtil3 settingUtil36 = this;
                settingUtil3.registerFeature(new fakeplayerCommand());
                SettingUtil3 settingUtil37 = this;
                settingUtil3.registerFeature(new friendCommand());
                SettingUtil3 settingUtil38 = this;
                settingUtil3.registerFeature(new helpCommand());
                SettingUtil3 settingUtil39 = this;
                settingUtil3.registerFeature(new CommandUtil());
                SettingUtil3 settingUtil310 = this;
                settingUtil3.registerFeature(new StringJoinerUtil4());
                SettingUtil3 settingUtil311 = this;
                settingUtil3.registerFeature(new PairUtil2());
                SettingUtil3 settingUtil312 = this;
                settingUtil3.registerFeature(new ZmPsSrYyPoCommand());
                SettingUtil3 settingUtil313 = this;
                settingUtil3.registerFeature(new oAqICommand());
                SettingUtil3 settingUtil314 = this;
                settingUtil3.registerFeature(new pluginCommand());
                SettingUtil3 settingUtil315 = this;
                settingUtil3.registerFeature(new PlayerMessageUtil());
                SettingUtil3 settingUtil316 = this;
                settingUtil3.registerFeature(new reloadCommand());
                SettingUtil3 settingUtil317 = this;
                settingUtil3.registerFeature(new resetCommand());
                SettingUtil3 settingUtil318 = this;
                settingUtil3.registerFeature(new shutdownCommand());
                SettingUtil3 settingUtil319 = this;
                settingUtil3.registerFeature(new toggleCommand());
                SettingUtil3 settingUtil320 = this;
                settingUtil3.registerFeature(new breedCommand());
                SettingUtil3 settingUtil321 = this;
                settingUtil3.registerFeature(new NBBICommand());
                SettingUtil3 settingUtil322 = this;
                settingUtil3.registerFeature(new deathcoordsCommand());
                SettingUtil3 settingUtil323 = this;
                settingUtil3.registerFeature(new findstrongholdCommand());
                SettingUtil3 settingUtil324 = this;
                settingUtil3.registerFeature(new ENADCommand());
                SettingUtil3 settingUtil325 = this;
                settingUtil3.registerFeature(new peekCommand());
                SettingUtil3 settingUtil326 = this;
                settingUtil3.registerFeature(new pitchCommand());
                if (nArray != null) break block8;
                bl = JsonConfigurationUtil.CONST_4222;
            }
            if (bl) {
                this.registerFeature(new travelCommand());
            }
            SettingUtil3 settingUtil3 = this;
            settingUtil3.registerFeature(new iCsIoCommand());
            settingUtil3.registerFeature(new yawCommand());
            SettingUtil3 settingUtil327 = this;
            this.registerFeature(new connectCommand());
            SettingUtil3 settingUtil328 = this;
            settingUtil3.registerFeature(new disconnectCommand());
            SettingUtil3 settingUtil329 = this;
            settingUtil3.registerFeature(new namemcCommand());
        }
    }

    @Override
    public String getPrefix() {
        long l = longValue ^ 0x573663C35C99L;
        int[] nArray = SettingUtil3.getIntArray_26();
        String string = this.string;
        if (nArray == null) {
            if (string.isBlank()) {
                return "*";
            }
            string = this.string;
        }
        return string;
    }

    public static void setIntArray_25(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_26() {
        return listOfInt;
    }

    private static IdentifierException calcclass_151_476(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1016(byte[] byArray) {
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

    private static String calcString_1017(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x542B;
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
            SettingUtil3.listOfString_1[n2] = SettingUtil3.calcString_1016(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1258(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SettingUtil3.calcString_1017(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1436(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1253(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 22;
            case 2 -> 26;
            case 3 -> 40;
            case 4 -> 18;
            case 5 -> 25;
            case 6 -> 24;
            case 7 -> 62;
            case 8 -> 35;
            case 9 -> 9;
            case 10 -> 27;
            case 11 -> 8;
            case 12 -> 45;
            case 13 -> 63;
            case 14 -> 61;
            case 15 -> 31;
            case 16 -> 51;
            case 17 -> 21;
            case 18 -> 11;
            case 19 -> 58;
            case 20 -> 32;
            case 21 -> 10;
            case 22 -> 4;
            case 23 -> 23;
            case 24 -> 52;
            case 25 -> 54;
            case 26 -> 20;
            case 27 -> 49;
            case 28 -> 36;
            case 29 -> 2;
            case 30 -> 38;
            case 31 -> 17;
            case 32 -> 46;
            case 33 -> 15;
            case 34 -> 43;
            case 35 -> 34;
            case 36 -> 60;
            case 37 -> 3;
            case 38 -> 57;
            case 39 -> 41;
            case 40 -> 42;
            case 41 -> 6;
            case 42 -> 1;
            case 43 -> 0;
            case 44 -> 53;
            case 45 -> 48;
            case 46 -> 59;
            case 47 -> 16;
            case 48 -> 7;
            case 49 -> 37;
            case 50 -> 13;
            case 51 -> 29;
            case 52 -> 47;
            case 53 -> 56;
            case 54 -> 19;
            case 55 -> 30;
            case 56 -> 14;
            case 57 -> 5;
            case 58 -> 28;
            case 59 -> 50;
            case 60 -> 12;
            case 61 -> 33;
            case 62 -> 55;
            default -> 44;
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
        SettingUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1005() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012\u001e*e\f>\u000e\u0004(9\u0016*\u001e\u0007c(\u00119\u0018B.$\u0013&\u001c\u0002)e\u001a\"\u000e\u001c,?\u001d#S%\u000e$\u0013&\u001c\u0002)\u000f\u00178\r\r9(\u0016.\u000f";
        objectArray[1] = "#w*S!\"?m(\u000f;6/nc\u001e<%)+.\u0012>:-k)S\u001a\u0014#h \u001c=3\u001fj8\u000f02";
        objectArray[2] = "\u0003#yW'L\b,h\u0018ZT\u001b+aQ";
        objectArray[3] = "w^3)X\u001a|Q\"f9\u0014wZ&<";
        objectArray[4] = "d?6cJ)x%4?P=h&\u007f.T5n#%cQ1{!\u007f\u04b5";
        objectArray[5] = "=\u001eY;[\u0019!\u0004[gA\r1\u0007\u0010vE\u00057\u0002J;@\u0001\"\u0000\u0010\u04c6";
        objectArray[6] = "mZ+`7dq@)<-paCb-*cg\u0006/!(|cF(`\u0006~oE- !\\cF-) c";
        objectArray[7] = ")\u007f\u00131- 5e\u0011m74%fZ|3<#c\u00001>%/#\u0011i:;2~Zv1!#\u007f\u001a~3{\u0003{\u0011q+\u0016)`\u0019~11";
        objectArray[8] = "\u0007}0\u00028W\u0007}'^4X\u001d6'@4M\u001aGv\u0019c\u000f";
        objectArray[9] = Void.TYPE;
        SettingUtil3.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = Boolean.TYPE;
        SettingUtil3.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "2.\u001as|c.4\u0018/fw>7S>b\u007f82\tsg{-0S\u00a6";
        objectArray[12] = "53(9\u0011Y))*e\u000bM9*at\u000fE?/;9\u0002\\3o,x\rJ3&aT\fB<((b\u0011M.( y";
        objectArray[13] = "\u0006D)\nPO\u001a^+VJ[\n]`GNS\fX:\nCJ\u0000\u0018-KL\\\u0000Q`pGB\u001du!JDS\u000eC<EVS\u0006X";
        objectArray[14] = "\u001e_O\t?\u0016\u0002EMU%\u0002\u0012F\u0006D!\n\u0014C\\\t\u0412";
        objectArray[15] = "|\u0010SL*K`\nQ\u00100_p\t\u001a\u00017LvLQ\u0014=PgLq\u0014=Pg A\u0011";
        objectArray[16] = "Iuw\rF*UouQ\\>El>@[-C)uUQ1R)dZD:\bBfFZ+";
        objectArray[17] = "MRf;0\u0016QHdg*\u0002AK/v-\u0011G\u000edc'\rV\u000era#\u0004G\u000eRa#\u0004G";
        objectArray[18] = "eiw-W\u0004ysuqM\u0010ip>`I\u0018oud-L\u001czw>\u03d0";
        objectArray[19] = ":,";
        objectArray[20] = "l%IE\u0017}l%^\u0019\u001brvn^\u0007\u001bgq\u001f\f^K";
        objectArray[21] = "X(F\u000b2ID2DW(]T1\u000fF,UR4U\u000b!L^tTQ)PDtbM!Hb.HI3";
        objectArray[22] = Integer.TYPE;
        SettingUtil3.listOfString_2[22] = "java/lang/Integer";
        objectArray[23] = "p8\u0000\u0015](l\"\u0002IG<|!IXC4z$\u0013\u0015F0o&I\u0426";
        objectArray[24] = "? ";
        objectArray[25] = "\\oq\u001a#W@usF9CPv8W>PV3u[<ORsr\u001a\u0010@@idU2Vpr{Y0LW";
        objectArray[26] = ">$Si\u00053\">Q5\u001f'2=\u001a$\u001844xW(\u001a+08Pi\u00074>5Q4\u0004/?1\u001a\u0004\u0018+<7Z#'4>5Q4\u0004)#";
        objectArray[27] = "!\fr[3@*\u0003c\u0014^@*\u001ew";
        objectArray[28] = "Z\t\u0005'~lF\u0013\u0007{dxV\u0010LjckPU\u0001fatT\u0015\u0006'mkR\u000e\u000flbm\u001b\u000b\u0003{\u007f|GU+H~~";
        objectArray[29] = "1&/\u0016^O-<-JD[=?f[CH;z-NIT*z;MNI=&!ZI\u0014\r!*KOH76-Jn[-1";
        objectArray[30] = "z1E~\tkf+G\"\u0013\u007fv(\f3\u0014lpmQ5\twt/K*\u001e0\\\u0010G\"\u0012\u007fy*X1\u0019rp";
        objectArray[31] = "g)OJ3\r{3M\u0016)\u0019k0\u0006\u0007-\u0011m5\\J(\u0015x7\u0006\u0278";
        objectArray[32] = "\u0010\u001c+pP7\f\u0006),J#\u001c\u0005b=M0\u001a@%0V'\r\b-=G1Q'\u001e;D'\r\u000b\"=G#\u001d\u0002)";
        objectArray[33] = ".7L\u0001Ww/0E\u00071)x&tD\\(t*,\u0007@)j3JCS()Z";
        objectArray[34] = "\u000ei\u0007wH\u0011\u000fn\u000eq.\u01a35=\u0016'QISy\u0005&\u0012 ";
        objectArray[35] = "%~MTZo$yDR<\u0153\u001e*\\\u0004C7xnO\u0005\u0000^!~\u0012\u000bYblv\u001c\u0005<";
        objectArray[36] = "V\u0017\\;\u001ddO\u001f_{{~X\t^\u0006\u0011o\u0007\u0015\u0018e\u000b|\u0004\u0016\"8\u001a>P\u0012[i\u0000zMr";
        objectArray[37] = "\t\u0015\u0012\u0003gC\u0010\u001d\u0011C\u0001Z\u001d\u001a\u0017U{@\n\u001dl\u0004aH]\u000f\u0010BlP\u0002pR_9N\u0000\t\u0003E}S`";
        objectArray[38] = "4|J/n\u0017lxV~^\u014a]sO{f\u0006/xR~<f";
        objectArray[39] = "9!ST-U8&ZRK\u02e7\u0002wIW,\u001d`uJ\u0006,";
        objectArray[40] = "2>\u0006tps39\u000fr\u0016+\t>\rv{%58W4}Bd8[&q~bb\u0019 \u0016";
        objectArray[41] = " 0c5utx4\u007fdE\u02a1Idv5:}p8bs5\u0005";
        objectArray[42] = "]`6tZ6V}3.:>To87F)C\u0000<0KxSa&+\u000b89>8tU$@o\"0HD";
        objectArray[43] = "*\u0004U\u0000\"\u001dp\u001dR_EMw\u001dV\r9Jv\u000bTdu\u001b\u007f[@\u0015y\u0018.";
        objectArray[44] = "wk\u0006H\u000eT/o\u001a\u0019>\u0543\u001e?\u000eL^@\"r\u0006BP";
        objectArray[45] = "je\u0010}b\tgt]j\r\u0182\u0001o\fxu\\;b\u001d5b";
        objectArray[46] = "QF\u0018g:\b\u0014\u001c\u000es[\n\u0001\u0004 g#\u0018\u0010xXp4\u001a\u0005\u001e\u001cc5Yl";
        objectArray[47] = "\u0019zJ\u0001\u0001k\\ \\\u0015`}I8t\u001a\u001c~Y83Z\u00128T%\r\t\u0004i\u0015D\r\u0006XiD=\\\u001c\u001ct$";
        objectArray[48] = "\u0016\u000bv\n-\u0003N\u000fj[\u001d\u0534\u007f\tvO \u0014\u001d\u0010~L`";
        objectArray[49] = "\u001f.\u001aM\u001d$[=\u001b\u000et9[5\u000eN\u000e#@0u\\\bzT?\u001b^\u001f \u001e_LC\u001b=O9\bP\u001a~&";
        objectArray[50] = "\u000f\u0002F\u0003{O\u0013TH\u0006\u0004E\u0002\u0003nDkQ\u000b\u0002AB\\E\u0014\u0014JD\u0004M\u0010\u0001\u0018Om\u0013\u0010\u000eG>fM\u000fRNE{E\u0011\r'\u0000e\u0014\u0001\u000f^Q\u007fP\u001co";
        objectArray[51] = "\"WPa\u0012\u007f#PYgt\u0135\u0019\u0003A1\u000b'\u007fGR0H";
        objectArray[52] = "1rA^x'=q\u0010c{&l#U\u001f{V8uP\u000fm';7O\t\u0016op'W\np+c&\u0014c,6huW\u001fj;p*(";
        objectArray[53] = "w`@\u0002\bRnhCBnHy~B?\u0004Y&b\u0004\\\u001eJ%a>U\u001eM\u007f{X\u0000U\t/\u0005\u0000^V_~|QD\u0012B\u001e";
        objectArray[54] = "H<\u0010E{zE-]R\u0014\u00fd#b\u0000\u0002t%\u001f/\b\fz";
        objectArray[55] = "\u0001\u0005\u0013-\u001bu]\u0011U\"c7W\u000bE\u0019\u0004*P\u0014GRS/\\M\u00128\u000e#\\\r(m\u000es^\u0010\u0014 \u0006}Pu";
        objectArray[56] = "\u001f7Hj\"y\u001e0AlD\u0434$k\u0019::3\\;\u0018(/";
        objectArray[57] = "S=\u0010}63R:\u0019{P\u0151h0M~=m\u0012,K\u007f0\u0002";
        objectArray[58] = "@D]s\u000fcACTui\u02c8{I\u0000p\u0004=\u0001U\u0006q\tREH\u0005#\t+\u0014RA>i";
        objectArray[59] = "4\fx@\u0015\u00135\u000bqFs\u0523\u000f_yG\u001cBv\u000ec\u0003\u0001\"";
        objectArray[60] = "r\u001a4\u00133<\"\u001b&\u0006H/9F2\u0011%\u000f$M5\f'99B'\f/\"C\u0012*\u00027-%V9\u0003tDr\u001a4\u00133<\"\u001b&\u0006H";
        objectArray[61] = "b7\rVMhl2\u0018_.ou*\u0014@.*}u\u0002]\u0010yk$C<\u0010v7$\u0012EAls9r";
        objectArray[62] = "fi\u0013@Z1>m\u000f\u0011j\u01fb\u000f=\u001bD\n%3p\u0013J\u0004";
        objectArray[63] = "V+c.ZX\u00128bm3Z\u0002<c-S>\u0001&4#SP\u00031ni3";
        objectArray[64] = "_rb^AP\u001a(tJ R\u000f0\\E\\E\u001f0RCkZ\u00074|^M[\u001eL&J\u001eM\u0003ru\\O\fb";
        objectArray[65] = ")?UIEKm,T\n,Vl'@JWrq2Z6\u0015\\\u007f1SPQO~r:\tA\u0012p+\u0006DI\u001c~N";
        objectArray[66] = "2^0pvc3Y9v\u0010\u01ff\t\r1w\u007f2p\\+3bR";
        objectArray[67] = "\u0006/\u007fAF_\u0007(vG \u0426=-!\u001d\u001b\tW~a\u001f\\";
        objectArray[68] = "u\u001dsLuh-\u0019o\u001dE\u03d1\u001c\u001f}\u0012~)mGy\u000e/";
        objectArray[69] = ">;K{o>?<B}\tuh9J?ub\u007f\u0018F-ur\u007f;+$br4+\u001a}4daV\u0015%1`e/D?u}\u0005";
        objectArray[70] = "x\u000fp,\u0005\t-D4|{7U$QM\u0011\u001fo\u001es+DT+N";
        objectArray[71] = "\u001cJ|g6@XY}$_G^qwq9E%\u0004~'?C\u0019Iv)1&";
        objectArray[72] = "R^R\u0011o]J\u001e\u0003Q\r\u00011WHErDW\u0013[D1-\b\u001fVUdKL\fW\u0016\r";
        objectArray[73] = "\u0015]6bwnOD1=\u00109NZ(ov>qE*m})RX7\u0006q?H\u00022emiF\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "{\bz06s'\u001c<?N0)\u0017 42'>3&) ++xq,,r~\u0012, ,2D\u001cqq~-{\b+\u007f Jz\u0019y .3+\u0003==N";
    }

    private static Class calcClass_900(long l, long l2) {
        Class<?> clazz = null;
        int n = SettingUtil3.calcInt_1253(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SettingUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2700(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2701(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2702(long l, long l2) {
        int n = SettingUtil3.calcInt_1253(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = SettingUtil3.calcClass_900(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SettingUtil3.calcClass_900(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SettingUtil3.calcField_2700(clazz3, string2, clazz2)) != null) {
                    SettingUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SettingUtil3.calcField_2701(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SettingUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SettingUtil3.calcClass_900(251875292315131L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2700(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2701(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2702(long l, long l2) {
        int n = SettingUtil3.calcInt_1253(l, l2);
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
                clazz3 = SettingUtil3.calcClass_900(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SettingUtil3.calcClass_900(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SettingUtil3.calcMethod_2700(clazz, string, clazz2, n2, classArray2)) != null) {
                        SettingUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SettingUtil3.calcClass_900(251875292315131L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SettingUtil3.calcMethod_2701(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SettingUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SettingUtil3.calcClass_900(251875292315131L, 0L);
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

    private static MethodHandle calcMethodHandle_900(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == '\u00c3' || c == '\u00f4' || c == 'i') {
                field = SettingUtil3.calcField_2702(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SettingUtil3.calcMethod_2702(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1259(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SettingUtil3.calcMethodHandle_900(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1437(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingUtil3.class, "calcObject_1258", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SettingUtil3.class, "calcObject_1259", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

