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
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointUtil2;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class CommandExceptionUtil2
extends ModuleCommand {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_897;
    private static /* synthetic */ CallSite siteCS_899;
    private static /* synthetic */ CallSite siteCS_902;

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }

    @CommandExecutor(subCommand={"remove", "delete", "del", "rm"})
    @CommandExecutor.Argument(value={"name"})
    private String calcString_584(String string) {
        boolean bl;
        long l = longValue ^ 0x7A06FCC458B3L;
        CommandExceptionUtil2 commandExceptionUtil2 = string2;
        String string2 = LinkedListUtil.CONST_2329.getServerIP();
        String[] stringArray = FastBreak.getStringArray_12();
        boolean bl2 = bl = JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypoints().removeIf(object2 -> {
            boolean bl;
            long l = longValue ^ 0x3452421644CCL;
            String[] stringArray = FastBreak.getStringArray_12();
            Object object3 = string2;
            string2 = object2;
            object2 = object3;
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.level != null) {
                bl = ((Waypoint)((Object)string2)).getServer().equalsIgnoreCase((String)object2);
                if (stringArray == null) return bl;
                if (!bl) return false;
            }
            bl = ((Waypoint)((Object)string2)).getName().equalsIgnoreCase(string);
            if (stringArray == null) return bl;
            if (!bl) return false;
            return (2 ^ 3) != 0;
        });
        if (stringArray != null) {
            if (bl2) {
                JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().doVoid_1048();
            }
            bl2 = bl;
        }
        if (bl2) {
            long cfr_ignored_0 = 0x119A6530C7FBAF7DL ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[5 >> 3] = string;
            return String.format("Removed all waypoints with the name \"%s\"", objectArray);
        }
        long cfr_ignored_1 = 0x58E0047730D6776L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 & 4] = string;
        return String.format("Could not find any waypoints with the name \"%s\"", objectArray);
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"name", "x", "z", "dimension", "server"})
    public String calcString_585(String string, double d, double d2, Optional<Dimension> optional, Optional<String> object) {
        long l = longValue ^ 0x1E8A6F29FC8BL;
        CommandExceptionUtil2 commandExceptionUtil2 = object2;
        Object object2 = object;
        object = commandExceptionUtil2;
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.player == null) {
            long cfr_ignored_0 = 0xDF730F0A74BAAF3L ^ l;
            throw new CommandException("Please specify the Y coordinate");
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        return ((CommandExceptionUtil2)object).calcString_587(string, d, ((Entity)class_7462).method_23318(), d2, optional, (Optional<String>)object2);
    }

    /*
     * Unable to fully structure code
     */
    @CommandExecutor(subCommand={"toggle"})
    @CommandExecutor.Argument(value={"name"})
    private String calcString_586(String var1_1) {
        var2_2 = CommandExceptionUtil2.longValue ^ 116465805418216L;
        var6_3 = this;
        var5_4 = LinkedListUtil.CONST_2329.getServerIP();
        var4_5 = FastBreak.getStringArray_12();
        var7_6 = Globals.Minecraft;
        this = var7_6.level == null ? JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypoints() : JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypointsForServer((String)var5_4);
        var5_4 = this.iterator();
        block0: while (var5_4.hasNext()) {
            v0 = (Waypoint)var5_4.next();
            v1 = v0;
            v2 = v0;
            do {
                this = v1;
                if (!v2.getName().equalsIgnoreCase(var1_1)) continue block0;
                v3 = this;
                v1 = v3;
                v2 = v3;
            } while (var4_5 == null);
            v4 = v1.isEnabled();
            if (var4_5 != null) {
                v4 = v4 == 0 ? 2 ^ 3 : 0;
            }
            v2.setEnabled((boolean)v4);
            JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().doVoid_1048();
            v5 = ContextAction.calcString_94(CommandExceptionUtil2.plainSite_897(26974, 485689728430333082L ^ var2_2));
            v6 = new Object[2];
            v7 = v6;
            v8 = v6;
            v9 = 5 >> 3;
            v10 = this.getName();
            if (var4_5 == null) ** GOTO lbl53
            v7[v9] = v10;
            v7 = v8;
            v8 = v8;
            v9 = 3 & 5;
            if (this.isEnabled()) {
                3812676353647485832L ^ var2_2;
                v11 = "on";
            } else {
                8892427627432851353L ^ var2_2;
                v10 = "\u001eO\u0017";
lbl53:
                // 2 sources

                v11 = "off";
            }
            v7[v9] = v11;
            return String.format(v5, v8);
        }
        9109761790621731684L ^ var2_2;
        v12 = new Object[5 >> 2];
        v12[3 ^ 3] = var1_1;
        return String.format("Could not find any waypoints with the name \"%s\"", v12);
    }

    @Override
    @CommandExecutor(subCommand={"clear"})
    private String getString() {
        long l;
        block3: {
            block2: {
                l = longValue ^ 0x15206DA4D620L;
                String[] stringArray = FastBreak.getStringArray_12();
                CommandExceptionUtil2 commandExceptionUtil2 = string;
                if (stringArray == null) break block2;
                Minecraft class_3102 = Globals.Minecraft;
                if (class_3102.level != null) break block3;
                JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypoints().clear();
                JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().doVoid_1048();
            }
            long cfr_ignored_0 = 0x73CFA50D5B549E4BL ^ l;
            return "Cleared all waypoints";
        }
        String string = LinkedListUtil.CONST_2329.getServerIP();
        JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypoints().removeIf(object2 -> {
            long l = longValue ^ 0x320D061A1809L;
            String string = string;
            string = object2;
            object2 = string;
            return ((Waypoint)((Object)string)).getServer().equalsIgnoreCase((String)object2);
        });
        JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().doVoid_1048();
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[3 >> 2] = string;
        return String.format(ItemUtils.calcString_105(CommandExceptionUtil2.plainSite_899(210, 0x5C268B7DE4163DD8L ^ l)), objectArray);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"name", "x", "y", "z", "dimension", "server"})
    public String calcString_587(String var1_1, double var2_2, double var4_4, double var6_5, Optional<Dimension> var8_6, Optional<String> var9_7) {
        var10_8 = CommandExceptionUtil2.longValue ^ 75333792552668L;
        var12_9 = FastBreak.getStringArray_12();
        v0 = this;
        this = var9_7;
        var9_7 = v0;
        v1 = this;
        if (var12_9 != null) {
            if (v1.isEmpty()) {
                var13_10 = Globals.Minecraft;
                v1 = var13_10.level;
                if (var12_9 != null) {
                    if (v1 == null) {
                        7055769408951906688L ^ var10_8;
                        throw new CommandException("Please specify the server");
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = this.orElseGet((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, getServerIP(), ()Ljava/lang/String;)((LinkedListUtil)LinkedListUtil.CONST_2329));
            }
        }
        this = (String)v1;
        if ((var8_6 = var8_6.orElseGet((Supplier<Dimension>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, getLoaded(), ()Lorg/rusherhack/client/api/utils/objects/Dimension;)())) == null) {
            6587655141835215663L ^ var10_8;
            throw new CommandException("Please specify the dimension");
        }
        var2_3 = new Vec3(var2_2, var4_4, var6_5);
        JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().addWaypoint(new Waypoint(var1_1, (String)this, var2_3, (Dimension)var8_6));
        v2 = new Object[4];
        v2[5 >> 3] = var1_1;
        v2[2 ^ 3] = var2_3.x;
        v2[2] = var2_3.y;
        v2[3] = var2_3.z;
        return String.format(ItemUtils.calcString_105(CommandExceptionUtil2.plainSite_902(32351, 4330737933081920428L ^ var10_8)), v2);
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"name"})
    public String calcString_588(String string) {
        long l = longValue ^ 0x113DC0275A21L;
        CommandExceptionUtil2 commandExceptionUtil2 = commandExceptionUtil22;
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.level == null) {
            long cfr_ignored_0 = 0xC6B9A4F6E0AE896L ^ l;
            return "Please specify the coordinates, dimension, and server";
        }
        String string2 = LinkedListUtil.CONST_2329.getServerIP();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        CommandExceptionUtil2 commandExceptionUtil22 = ((Entity)class_7462).method_73189();
        JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().addWaypoint(new Waypoint(string, string2, (Vec3)commandExceptionUtil22, Dimension.getLoaded()));
        long cfr_ignored_1 = 0x3E3DA647C33E415BL ^ l;
        long cfr_ignored_2 = 0x73DA903A1B7D6AB4L ^ l;
        return "Added waypoint " + string + " at your current position";
    }

    @CommandExecutor(subCommand={"list"})
    private String getString_2() {
        StringJoiner stringJoiner;
        block2: {
            long l = longValue ^ 0x10012667A61EL;
            CommandExceptionUtil2 commandExceptionUtil2 = object2;
            String[] stringArray = FastBreak.getStringArray_12();
            StringJoiner stringJoiner2 = new StringJoiner("\n" + String.valueOf(ChatFormatting.GREEN));
            stringJoiner2.add("");
            Object object = LinkedListUtil.CONST_2329.getServerIP();
            String[] stringArray2 = stringArray;
            Minecraft class_3102 = Globals.Minecraft;
            Object object2 = class_3102.level == null ? JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypoints() : JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypointsForServer((String)object);
            Object object3 = object = object2.iterator();
            while (object3.hasNext()) {
                object2 = (Waypoint)object.next();
                long cfr_ignored_0 = 0x181FEAB2BC76C411L ^ l;
                Object[] objectArray = new Object[4];
                objectArray[3 & 4] = ((Waypoint)object2).getName();
                long cfr_ignored_1 = 0x6BBB2FCC822F9F96L ^ l;
                Object[] objectArray2 = new Object[3];
                objectArray2[3 & 4] = ((Waypoint)object2).getPos().x;
                objectArray2[3 & 5] = ((Waypoint)object2).getPos().y;
                objectArray2[2] = ((Waypoint)object2).getPos().z;
                objectArray[3 & 5] = String.format("(%.1f, %.1f, %.1f)", objectArray2);
                objectArray[2] = ((Waypoint)object2).getServer();
                objectArray[3] = ((Waypoint)object2).getDimension().getDisplayName();
                stringJoiner = stringJoiner2.add(String.format("Name: %s, Pos: %s, Server: %s, Dimension: %s", objectArray));
                if (stringArray2 != null) {
                    object3 = object;
                    continue;
                }
                break block2;
            }
            stringJoiner = stringJoiner2;
        }
        return stringJoiner.toString();
    }

    public CommandExceptionUtil2(WaypointUtil2 waypointUtil2, IModule iFeature) {
        CommandExceptionUtil2 commandExceptionUtil2 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = commandExceptionUtil2;
        super((IModule)iFeature2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CommandExceptionUtil2.longValue = VectorUtil.calcUtil3_2(657677185905374084L, 5043041337317159512L, MethodHandles.lookup().lookupClass()).calcLong_10(251201065964121L);
                CommandExceptionUtil2.listOfObject = new Object[76];
                CommandExceptionUtil2.listOfString_2 = new String[76];
                CommandExceptionUtil2.doVoid_664();
                CommandExceptionUtil2.map = new HashMap<K, V>(13);
                var0 = CommandExceptionUtil2.longValue ^ 51723472790449L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[17];
                var7_4 = 0;
                var6_5 = "KV\u00c2\u00b7\u00f4\u00d4\u00eb^\u00069\u00b1{\u00b2\u00c6\u0086u\u00b8\u00e1\u008fV\u00a8\u00abD\u00c4\u00cet\u00e1@\u00cai\u0095\u008bm\u00cf\u00ce\u00b0\u00c0\u000f\u00c9\u00b96\u0084\u0085H.\u001a\u0085\u00a9^qF\u0003\u00ca\u00f9P\u0087\u00f6\u00edQ7%\u009b1>\n\u00a9'\u00df\u00dc\u0083\u00c3G\u00db\u00cf\u0000)\u00ee['CH\u00a3+\u0083\u00b8\u00d0\u0005Q\u00c1\u00cc\u00cd\u0001\u00d2\u001cX\u009a\u00ca\u0086\u000e\u00f0\u009f\u00cb`\u00dd`F6\u00d7q \u00d8\u0081\u008c\u00e44\u00b6\u00f5\u00cf5\u0004p\u00cdK\u0096\u00ebwOL\u009dA#\u0081\u00ba\u008c(Mx\u00d9\u00bf\u00cd)\u0000\u00ba\u009d\u00f0\u00d6\u00f8\u00fdr\u00a0\u00e3f\u00d18\t\u0096\u0098m2\u007f\u00a0\u00b2\u00a3\u0011t\u00a0\u00cb\u0099PH\u0004\u0015p\u00b5\u00d8\u00c1\u008a\u001d\u00fb\u00d9\u00ea\u0089/\u00dbw\u00d5|\u00d9\u001e\u008e\u00f9\u00b5\u00dc\u00812\u001c\u00b8\u00f5\u008c\u00c9\u00d7'\\\u00fdJiS\u00be\u008aBP\u00d2\u0016(\u00caG\u0012\u008br\u00b6:<\u0017n\u00df\u00bc\u0083\u0006|\u0085\u00adL\u0097r3A\u007f-\u00ba\u00a9\u00b0s\u00d6<\u00cd\u00bb\u00b1\u0081\u00fc\u00fc?\u00c5\u0089\u00194\u00f8\u0012O\u0087j\u007f\u00c1\u008f\u0096U\u00e3\u00f4:\u00bb+z.}fp\u0086*\u0011#3\u0098\u00ea\u00c7\u0092\u0092x:\u00f8\u008am\u00d4@\u00801\t3B\u00cf,{<\u0092\u00e5P\u0098!K\u0017)\u008dMu\u001c\u00f46\u00bb\u0099 xo\u00f7+3R\u00a7\u0085\u00d72\u00a1\u001aY\u00d2\u00b6l\u00db\u00e9\u00c6\u00dc\u00c4\u00c0b\u00aeh\u001fS\u008c\u00cb\u00ff\u00f53\u00da\t\u000b\u00a5\u009d\u00c6`\u0093\u00bb\u0003\u00fc\u00b25_f\u0006\u0012Ca\u0083\u00d72F\u00e3fZ\u0019\u00e4c\u0014G9l\u0084N\u00f7\u000e\bWYb\u00f2\u00ce?{\u0099\u0018\u0086L\":\u00bc\u00bb\u008f\u00ee\u00bd\u009bBj\u00be\u0001j\u0089m\u00af\u00b0\u00c95\t\u0007\u00bbC<\u0016\u00dep\u001ene\u00efZs\u00e5?\u00e3:=L\u007f\u0007\u00952m~\u000b\u0014\u00b9\u00a4a\u00d5_X\u00a88\u0088\u00bf\u00d7>\u00eeH\u00e0\u00a3\u00ff\u0019\u0090\u00bd\u00b6\u00bb\u00d7\u00e0b\u0091\u00ab#\u00b3\u00c3C\u00b1x9#\u00ef!%a\u00c0\u00c3\u0015w\u00ec\u009b\u0093\u00f3\u00e6\u0092\u008ev\u00c3\u00edZ\u00c0\u00a7t\u00dd+\u00aa\u00a5\u00cfT^0\u00d9W\\2J\u0014LC\n\u0095U\u00cc\u00ac\u000bu\u0097\u00a4\t\t\u00a8u`\\@\u00df\u00ff\u007fIU\u00b33\u009b\tUK\u0081\u00d4\u0097\u00cd\u0002'\\\u00bcv\u00e3\u00e1y$(\u00b4\u0090\u00da\u001b\u00f2\u00eb\u0083\u00e5\u00b2\u00fe\u0018\u00a2\u00ecY\t\u00a9\u001d\u00b1\u00d5\u00f9\u0090\u009e\u00ac\u00deN\u0007j\u00c3K\u001a66m=\u00c0\u0098\u0000O\u009cC\u0010-T\u0000\u00e1\u00e6\u00e1\u0002ttlN\u00e3\u00ae\u0087\u00dd\u00e10\u0091\u00f3\u0081\u009a\u00ae\u00aa\u0003\u00a8\u009b\u0096\u00f8\u00f2dT\u00df\u0084\u0007\u00a3K\u00b5\u0003aio4\u00c7*\u007f\u0098S)\u00b7\u00f0\u00c1P\u00b4wJa<\u00b6\\-\n\u00c35\u00b2fH\u0083b\u00aaF\u00d5\u009e\u00d4fF*\u00bd\u0087/%b\u0099\u00c2\u00cc\u0002]\u00f5\b\u009a\u00abA\n\u00b5-c6j\u00dcI\u00c5\u0093M\u00a9S>\u00da\u001b\u0096\u00d0\u00e8|\u00ec\u00b4c7\u0080\u0014q3l\u001e\u00e7n\u0002\u00a5xmc\u0082W\u00cb\u0095w5\u0094\\!P8g9\u0015.nCT'#\u00a7\u00e7\u00f4\u00bep\u00e1\u00cb\u00be=\u001b\u00bc\u0016&Wsm\u0086\rt\u00d5\u00d0\u00cb\u001c\u00b9\u00f5*\u00bbl\fc\u00d5\u00c6\u001d!\u00e6\u008c\u0000\u0014\u008d\u0004u\u00df\u000f\u009f\u00e1\u00fb\u00a5(l\u00c6\u00ddP\u00cb<``r\u0006@\u00e4\u009b\u00d7\u007f\u00ee\u0014\u00f5\u00daS<\u00d5\u00bbZ\u000f\u009bk\u0080\u00a0!\u0092y\u0019\u0099\u00c4\u007fZ9\u00f9Z\u0010\u0093\u00ef\u00ab\u0007\b\u00e2\u00ee\u00b4\u00f1\u007f\u00aa\u0004\u00fcK\u00dae";
                var8_6 = "KV\u00c2\u00b7\u00f4\u00d4\u00eb^\u00069\u00b1{\u00b2\u00c6\u0086u\u00b8\u00e1\u008fV\u00a8\u00abD\u00c4\u00cet\u00e1@\u00cai\u0095\u008bm\u00cf\u00ce\u00b0\u00c0\u000f\u00c9\u00b96\u0084\u0085H.\u001a\u0085\u00a9^qF\u0003\u00ca\u00f9P\u0087\u00f6\u00edQ7%\u009b1>\n\u00a9'\u00df\u00dc\u0083\u00c3G\u00db\u00cf\u0000)\u00ee['CH\u00a3+\u0083\u00b8\u00d0\u0005Q\u00c1\u00cc\u00cd\u0001\u00d2\u001cX\u009a\u00ca\u0086\u000e\u00f0\u009f\u00cb`\u00dd`F6\u00d7q \u00d8\u0081\u008c\u00e44\u00b6\u00f5\u00cf5\u0004p\u00cdK\u0096\u00ebwOL\u009dA#\u0081\u00ba\u008c(Mx\u00d9\u00bf\u00cd)\u0000\u00ba\u009d\u00f0\u00d6\u00f8\u00fdr\u00a0\u00e3f\u00d18\t\u0096\u0098m2\u007f\u00a0\u00b2\u00a3\u0011t\u00a0\u00cb\u0099PH\u0004\u0015p\u00b5\u00d8\u00c1\u008a\u001d\u00fb\u00d9\u00ea\u0089/\u00dbw\u00d5|\u00d9\u001e\u008e\u00f9\u00b5\u00dc\u00812\u001c\u00b8\u00f5\u008c\u00c9\u00d7'\\\u00fdJiS\u00be\u008aBP\u00d2\u0016(\u00caG\u0012\u008br\u00b6:<\u0017n\u00df\u00bc\u0083\u0006|\u0085\u00adL\u0097r3A\u007f-\u00ba\u00a9\u00b0s\u00d6<\u00cd\u00bb\u00b1\u0081\u00fc\u00fc?\u00c5\u0089\u00194\u00f8\u0012O\u0087j\u007f\u00c1\u008f\u0096U\u00e3\u00f4:\u00bb+z.}fp\u0086*\u0011#3\u0098\u00ea\u00c7\u0092\u0092x:\u00f8\u008am\u00d4@\u00801\t3B\u00cf,{<\u0092\u00e5P\u0098!K\u0017)\u008dMu\u001c\u00f46\u00bb\u0099 xo\u00f7+3R\u00a7\u0085\u00d72\u00a1\u001aY\u00d2\u00b6l\u00db\u00e9\u00c6\u00dc\u00c4\u00c0b\u00aeh\u001fS\u008c\u00cb\u00ff\u00f53\u00da\t\u000b\u00a5\u009d\u00c6`\u0093\u00bb\u0003\u00fc\u00b25_f\u0006\u0012Ca\u0083\u00d72F\u00e3fZ\u0019\u00e4c\u0014G9l\u0084N\u00f7\u000e\bWYb\u00f2\u00ce?{\u0099\u0018\u0086L\":\u00bc\u00bb\u008f\u00ee\u00bd\u009bBj\u00be\u0001j\u0089m\u00af\u00b0\u00c95\t\u0007\u00bbC<\u0016\u00dep\u001ene\u00efZs\u00e5?\u00e3:=L\u007f\u0007\u00952m~\u000b\u0014\u00b9\u00a4a\u00d5_X\u00a88\u0088\u00bf\u00d7>\u00eeH\u00e0\u00a3\u00ff\u0019\u0090\u00bd\u00b6\u00bb\u00d7\u00e0b\u0091\u00ab#\u00b3\u00c3C\u00b1x9#\u00ef!%a\u00c0\u00c3\u0015w\u00ec\u009b\u0093\u00f3\u00e6\u0092\u008ev\u00c3\u00edZ\u00c0\u00a7t\u00dd+\u00aa\u00a5\u00cfT^0\u00d9W\\2J\u0014LC\n\u0095U\u00cc\u00ac\u000bu\u0097\u00a4\t\t\u00a8u`\\@\u00df\u00ff\u007fIU\u00b33\u009b\tUK\u0081\u00d4\u0097\u00cd\u0002'\\\u00bcv\u00e3\u00e1y$(\u00b4\u0090\u00da\u001b\u00f2\u00eb\u0083\u00e5\u00b2\u00fe\u0018\u00a2\u00ecY\t\u00a9\u001d\u00b1\u00d5\u00f9\u0090\u009e\u00ac\u00deN\u0007j\u00c3K\u001a66m=\u00c0\u0098\u0000O\u009cC\u0010-T\u0000\u00e1\u00e6\u00e1\u0002ttlN\u00e3\u00ae\u0087\u00dd\u00e10\u0091\u00f3\u0081\u009a\u00ae\u00aa\u0003\u00a8\u009b\u0096\u00f8\u00f2dT\u00df\u0084\u0007\u00a3K\u00b5\u0003aio4\u00c7*\u007f\u0098S)\u00b7\u00f0\u00c1P\u00b4wJa<\u00b6\\-\n\u00c35\u00b2fH\u0083b\u00aaF\u00d5\u009e\u00d4fF*\u00bd\u0087/%b\u0099\u00c2\u00cc\u0002]\u00f5\b\u009a\u00abA\n\u00b5-c6j\u00dcI\u00c5\u0093M\u00a9S>\u00da\u001b\u0096\u00d0\u00e8|\u00ec\u00b4c7\u0080\u0014q3l\u001e\u00e7n\u0002\u00a5xmc\u0082W\u00cb\u0095w5\u0094\\!P8g9\u0015.nCT'#\u00a7\u00e7\u00f4\u00bep\u00e1\u00cb\u00be=\u001b\u00bc\u0016&Wsm\u0086\rt\u00d5\u00d0\u00cb\u001c\u00b9\u00f5*\u00bbl\fc\u00d5\u00c6\u001d!\u00e6\u008c\u0000\u0014\u008d\u0004u\u00df\u000f\u009f\u00e1\u00fb\u00a5(l\u00c6\u00ddP\u00cb<``r\u0006@\u00e4\u009b\u00d7\u007f\u00ee\u0014\u00f5\u00daS<\u00d5\u00bbZ\u000f\u009bk\u0080\u00a0!\u0092y\u0019\u0099\u00c4\u007fZ9\u00f9Z\u0010\u0093\u00ef\u00ab\u0007\b\u00e2\u00ee\u00b4\u00f1\u007f\u00aa\u0004\u00fcK\u00dae".length();
                var5_7 = 80;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = CommandExceptionUtil2.calcString_589(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u008e\u00f6\u0018\u009b\u0091\u00f6\u008eL\u00ee`-\rN\u00f3iJ\u00a7\u0007\u00c4\u0088\u001fL\u00cc\u00df?\u00bc\u00a8s\u00f9\u0092\u00f0>P\u00a0\u00d1\u00d2\u007f\u0097\u00e4\u00d1\u00a3\u0083\u0082\u0012_\u0016\u009bGJ\"!K\u00bc\u00ce\u00e9\u00ca\u00dc\u00b1\b\u00d0\u00f6J\u0089\u007fy\u00ddl~\u00a9\u00cf#\u00e2\u00a7\u00b4\u00f8{Y\u00fb\u0095\u00a7#e\u00a6\t\u00a5\u00f1\u00dc\u009dS+\u00e0g\u00c6\u00a0\u001ae\u00a5\u00bar&Z\u00ec&\u00fa\u00ba\u00d3\u00e9l4\u0084\u00a8\u00ee\u0082";
                    var8_6 = "\u008e\u00f6\u0018\u009b\u0091\u00f6\u008eL\u00ee`-\rN\u00f3iJ\u00a7\u0007\u00c4\u0088\u001fL\u00cc\u00df?\u00bc\u00a8s\u00f9\u0092\u00f0>P\u00a0\u00d1\u00d2\u007f\u0097\u00e4\u00d1\u00a3\u0083\u0082\u0012_\u0016\u009bGJ\"!K\u00bc\u00ce\u00e9\u00ca\u00dc\u00b1\b\u00d0\u00f6J\u0089\u007fy\u00ddl~\u00a9\u00cf#\u00e2\u00a7\u00b4\u00f8{Y\u00fb\u0095\u00a7#e\u00a6\t\u00a5\u00f1\u00dc\u009dS+\u00e0g\u00c6\u00a0\u001ae\u00a5\u00bar&Z\u00ec&\u00fa\u00ba\u00d3\u00e9l4\u0084\u00a8\u00ee\u0082".length();
                    var5_7 = 32;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = CommandExceptionUtil2.calcString_589(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        CommandExceptionUtil2.listOfString = var9_3;
        CommandExceptionUtil2.listOfString_1 = new String[17];
        CommandExceptionUtil2.listOfString[9] = "\u008e\u00c5\u00f0\u0099ls|a";
        CommandExceptionUtil2.listOfString_2[2] = "java/lang/Boolean";
        CommandExceptionUtil2.listOfString_2[10] = "java/lang/Void";
        CommandExceptionUtil2.listOfString_2[18] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_305(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_589(byte[] byArray) {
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

    private static String calcString_590(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DDB;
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
            CommandExceptionUtil2.listOfString_1[n2] = CommandExceptionUtil2.calcString_589(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_791(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandExceptionUtil2.calcString_590(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_891(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_793(long l, long l2) {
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
            case 1 -> 12;
            case 2 -> 6;
            case 3 -> 40;
            case 4 -> 34;
            case 5 -> 24;
            case 6 -> 61;
            case 7 -> 62;
            case 8 -> 14;
            case 9 -> 50;
            case 10 -> 27;
            case 11 -> 2;
            case 12 -> 63;
            case 13 -> 55;
            case 14 -> 54;
            case 15 -> 44;
            case 16 -> 58;
            case 17 -> 18;
            case 18 -> 60;
            case 19 -> 45;
            case 20 -> 15;
            case 21 -> 37;
            case 22 -> 49;
            case 23 -> 30;
            case 24 -> 11;
            case 25 -> 25;
            case 26 -> 8;
            case 27 -> 28;
            case 28 -> 36;
            case 29 -> 19;
            case 30 -> 17;
            case 31 -> 5;
            case 32 -> 33;
            case 33 -> 9;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 41;
            case 37 -> 10;
            case 38 -> 23;
            case 39 -> 0;
            case 40 -> 1;
            case 41 -> 32;
            case 42 -> 35;
            case 43 -> 16;
            case 44 -> 26;
            case 45 -> 13;
            case 46 -> 52;
            case 47 -> 51;
            case 48 -> 59;
            case 49 -> 42;
            case 50 -> 39;
            case 51 -> 46;
            case 52 -> 57;
            case 53 -> 4;
            case 54 -> 21;
            case 55 -> 38;
            case 56 -> 31;
            case 57 -> 29;
            case 58 -> 7;
            case 59 -> 56;
            case 60 -> 22;
            case 61 -> 53;
            case 62 -> 3;
            default -> 20;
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
        CommandExceptionUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_664() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t7e\t\u0018\u001eh-gU\u0002\nx.,D\u0006\u0002~+v\t\u000b\u001brkq^\u0019\u001f~(,P\u000b\u0012k*kI\u001eEL${W\u0005\u0002u1";
        objectArray[1] = "FG\u00022\\0MH\u0013}!(^O\u001a4";
        objectArray[2] = Boolean.TYPE;
        CommandExceptionUtil2.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "]\u0000\u001376[A\u001a\u0011k,OQ\u0019Zz(GW\u001c\u00007-CB\u001eZ\u0189";
        objectArray[4] = "8\u0000a,\u001d\u007fM j#\f008y$\u0005yX";
        objectArray[5] = "(G\u0016\u000bce6O\fD\u0001y1R";
        objectArray[6] = "L.\u0014x\u0017\u0012R&\u000e7_\u0012H,\u0016pV\t\b\u001f\u0010|]\u000eE.\u0016|";
        objectArray[7] = ":1xx/\u001a&+z$5\u000e6(151\u00060-kx<\u001f<mj\"4\u0003&mV\"8\u0002\u00007v:.";
        objectArray[8] = "q$\u0016`D\u000bm>\u0014<^\u001f}=_-Z\u0017{8\u0005`W\u000ewx\u0004'\u0018\tw8\u0015!AP}9\u001f:S\u0006jx2!X\n{.\u0005\u000fU\nw9\u001f";
        objectArray[9] = "#\u0016\u0011[-;?\f\u0013\u00077//\u000fX\u00163')\n\u0002[6#<\bX\u0542";
        objectArray[10] = Void.TYPE;
        CommandExceptionUtil2.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "=\u001b91\u001dz!\u0001;m\u0007n1\u0002p|\u0003f7\u0007*1\u0006b\"\u0005p\u0220";
        objectArray[12] = "\u0019\u0013\fJ\u0012Tl3\u0007E\u0003\u001b\r=\fN\u0007Ay";
        objectArray[13] = "l\u001c#=cep\u0006!ayq`\u0005jp}yf\u00000=\u044e";
        objectArray[14] = "c#X\u000e'_\u007f9ZR=Ko:\u0011C9Ci?K\u000e<G|=\u0011\u027d";
        objectArray[15] = "\u0018yD\u001f-P\u0018ySC!_\u00022S]!J\u0005C\u0001\u0004q";
        objectArray[16] = "X*j8\t%X*}d\u0005*Ba}z\u0005?E\u0010-'T";
        objectArray[17] = "PjiWSBPj~\u000b_MJ!~\u0015_XMP*M\b";
        objectArray[18] = Double.TYPE;
        CommandExceptionUtil2.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "^\f-q02B\u0016/-*&R\u0015d<..T\u0010>q#7XP\r3-%P\u00129";
        objectArray[20] = "V,cT\u001a{H$y\u001b{~H$z[Ub";
        objectArray[21] = "i<:\u001a;yw4 Usym>8\u0012zb-\u000e9\u000be`j8>";
        objectArray[22] = "1N\u000b\f@\u0005:A\u001aC!\u000b1J\u001e\u0019";
        objectArray[23] = "\u000f@X\nGW\u0011HBE&@\u000fDM\u001f\u001a";
        objectArray[24] = "q5Q\u000bP2z:@D:1n6K\u000f";
        objectArray[25] = "9!b\u0006nA9!uZbN#juDb[$\u001b$\u001c0";
        objectArray[26] = "$!\rK&u$!\u001a\u0017*z>j\u001a\t*o9\u001bOVs";
        objectArray[27] = "I;\u001a\"u\u0012W3\u0000m\b\u0013Q3\u0002$\u0011\bJ4\t1";
        objectArray[28] = "{\u00146\u0010\u0000|e\u001c,_g}t\u0007!\u0005A{";
        objectArray[29] = "n=d\u001dx=r'fAb)b$-Pf!d!w\u001dk8havGc$ralQ`-b;p\u001dN!l*m@c'o";
        objectArray[30] = "\u0015\\\u001fz\u0015_\u0015\\\b&\u0019P\u000f\u0017\b8\u0019E\bfZfL";
        objectArray[31] = "(d}\n\u0003\f#klEn\b#wX\u000e\\\u0015'kh\u000e";
        objectArray[32] = "\u000f\u001c1N\u0018\u001c[\u0004=\u000f{\u0006\u0018;7\b\u0016.\u000f\nS\u001e\u001d\u0019\t\u0018!L\u0015\f\u001dv=\f\u0011\u0006\u0004J>\u000eK\u001ab";
        objectArray[33] = "\u0001\t\u001ayC'\u0001\b\rry!Q\\\u0015y>18V\u0017~\u001e9\u0004U\u0015$\u0002_\u0001\t\u001ayC'\u0001\b\rry";
        objectArray[34] = "{ \u0005_Tg.!\u0000F7\u007fy7GFMhR)\\aJapNTX]brrWZ\u0007~\u0014 EMPc(#G\u0017L\u0005";
        objectArray[35] = "r,6.;L`pulPK{w4<\u0017[\u0012\u007fs0,\u0005xi18;5r,6.;L`pulP";
        objectArray[36] = "faw!XNl`yE\u000e@u\u000b*?\u001f@sP~t\u0013@3(~u\u0004K\t";
        objectArray[37] = "\u0017\u00025FtXW\u001dwU\u0006\u0010+I4Nk\u0006SI5Y`<\u0012AwQ<D\u0012@`Z\u0006";
        objectArray[38] = "gP\u001f\u0012s\u0007aA\f\u0016\u001fCbb\u001f\u0007~Yj9ZLmR?AZMzY\u0005";
        objectArray[39] = "Fg}\u0002W\u001aPxvS%\rMkt^rZ\u0013<,2N\f\u001c}lWA\u001a\u0011}";
        objectArray[40] = "$X}\u0019d6$Yj\u0012^#d\u0014f\u0010%\u000fr\u000fh\u000e3\u0005t\u0012btg\u007fo\u00045\fg~x\u000f\u000fM$+-\u0015>\u00148\u007f i";
        objectArray[41] = "j\u00013#z,hH3$C=8]\u000f*2,3P6?C;e\u00014z 1d\u000fP|\u007fl3\u000e6(39%1";
        objectArray[42] = "KJV\u0014f\u0015\u0013\u001a\u0004\u0014Z\u001fDUA-4\u0006CB[\u00117\u0004\u0019^=";
        objectArray[43] = "o+2\r\tOe*<i_A|Vc\f]J{{e\u000f0Onhz\u0011\bBz xi";
        objectArray[44] = "|Y4v\u001c{vX:\u0012Juo.mwH\u0018*Yv\u007f\u001f`*Xat%";
        objectArray[45] = "ia\u0004\\fn\u007f~\u000f\r\u0014ybm\r\u0000C.=0Vlu,?8\u0017\u0017qnqx";
        objectArray[46] = "\u001a?F4\u0012HU-B|v\u041a%xQkF\u0015\u001c7Co\u000e";
        objectArray[47] = "J#\\9T\u0002\u001bz\u001e&$\u0006\r/\u00162X\u0000\u000bB\u000e4O^M.Vd\u001d^q";
        objectArray[48] = "bDX]G\u0001`\rXZ~\u00161\bdT\u000f\u0001;\u0015]A\u0005yg\u0015\u000b_\u000e\u001c6LI@~";
        objectArray[49] = "\u0005X1fQ,\u0006Z;|(|\u0004X%w\u007f+^\bx\u001bD(\u0004IqqRj\f^";
        objectArray[50] = "\u007fa(\")n'1z\"\u0015btu\u0005ve~\u001d79~%~,n%*(\u0002";
        objectArray[51] = "\u001enL%T:O7\u000e:$4Ab\u0015=$`\u00197\u001bxB4Ub\rG";
        objectArray[52] = "K\u0018s!`\u0002D\u000e~!\u001c\u0002M\u000b#=p0\u001fLzj-g@\u001a3'eYC\u00189=\u001c";
        objectArray[53] = "\u0013-#\u0007\u001d\u001a\u0010/)\u001ddJ\u0012-7\u00163\u001dH}kz\b\u001e\u0012<c\u0010\u001e\\\u001a+";
        objectArray[54] = ",84\u0011u\u0016\"|&\u0018J\u0005Ekp\u0014;\u000ft0u\u0003wh/8/\u0003-Yt=8OJ";
        objectArray[55] = "\u0007\u001f((m\u001f\n\u000b`*\u0015H\t\r\u00161n_\u0000\u0018+\u0016|B\tqcagJ^\tc`pAd";
        objectArray[56] = "CZ\u0017}k\bM\u001e\u0005tT\u020c*Z[l9LRZZ{2vFY\u000bbd\u001cP\u001b\u0003uT\u001a\u0010\u0002\u0016.>\fR\n\u0001\u001e8LK\u001fZt.\u000eC\bjs>\u0014\u0017\u0000\u0017'&\u0018Vc\u0007t6KI\u001eSl:\n*Z[l9LRZZ{2v";
        objectArray[57] = "\u0014}\f;\u0017E\u001e|\u0002_UK\u0007\u0001Z6DB\u0016 <fTCK0\r?H\u0017FL\u0003c\u0016AD*W/CW{";
        objectArray[58] = "D\tvJ-\u0000N\bx.u\u0018f^/Dp\u000eG8\u007fTqSW\t&H%^+";
        objectArray[59] = "\u0006L\u0019\nN\bZ\u0018F\u001cw\u02df<\u0013F\u001e\u000f\u0016XGH\u0005\u0012g";
        objectArray[60] = "\u0011\ty62v@P;)BiG\r.*/RDhu,\u007fj\u001a\u0001-%zc*Q31ro\u001b\b/e\u007f\u0013";
        objectArray[61] = "z;h7\u000eby9b-w2{;|& e!k\"J\u001bf{*( \r$s=";
        objectArray[62] = "jU8-\u00156gAp/madG\u000e2\u0004bdWJ6\u0003|qCr;\u00174s;";
        objectArray[63] = "QgN}\u0019gS$\t&y;oa\u00025\u0014-\u0017a\u0003\"\u001f\u0017ViA*CoVhV!y";
        objectArray[64] = "y\u001c##B>{U#${)*P\u001f*\n> M&?\u0000\b V\u001b.\u00018*V@zJ4*\u00168zK#!,{\"K$7I*{\t;G";
        objectArray[65] = "{D:iZYtR7i&Y}WjuJk*\u00101+\u0016<|\u0011kn\u0016VjScy&";
        objectArray[66] = "\u0002\r^2\u000b\u001d\u0000D^52\u03ac<\u0002\u0001jUZZVM?Ce";
        objectArray[67] = "E<F\tz!O=Hm,/VU\u0011\u0016C\"G}\u000b\u0014}!Ew\u0011m";
        objectArray[68] = "w1\nN\u0004\u0019wiX\u000b8IrdP\u001co\u001e+7\fp\\\u001f-7\bN\\G\u007fr";
        objectArray[69] = "+\u000b0'\u001a\\d\u00194o~\ny\u000f\u0004z\u0004\u001by\t\u001eO~\\%\u00012-\u0006\\$\u00169\u0017";
        objectArray[70] = "d_\u000bSIl0G\u0007\u0012*prx\f\u0016V`\t\f\u0013\u000b\u001am8U\u000f_\u0017\u0011";
        objectArray[71] = "*q%\u0004\u0002\u0019*p2\u000f8\u000ft:2\u0000Da*q%\u0004\u0002\u0019*p2\u000f8Qvp2U\u0001Zm}9i\u0001Pa-m\u0011\u0001Qv&W";
        objectArray[72] = "\u0019Y+M\u0004oGP*\u001c~\u03ce(\u0001sMO|A_zL\u001e";
        objectArray[73] = "\u0019%ro\u0001\u001e\t|`s;\u0014\u001eGtkVA\u0007>bt]\u0010";
        objectArray[74] = "3\u0002\u001f\u000f`*m\u000b\u001e^\u001a\u01b5\u0002U\u001e]zzzWW]}C";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "B:^\bn\u0012D+M\f\u0002CL?\"\u0003fLB9\\\u0019?Q\u001fS@\u000e~ELkF\u001fmA ";
    }

    private static Class calcClass_588(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandExceptionUtil2.calcInt_793(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandExceptionUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1764(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1765(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1766(long l, long l2) {
        int n = CommandExceptionUtil2.calcInt_793(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandExceptionUtil2.calcClass_588(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandExceptionUtil2.calcClass_588(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandExceptionUtil2.calcField_1764(clazz3, string2, clazz2)) != null) {
                    CommandExceptionUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandExceptionUtil2.calcField_1765(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandExceptionUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandExceptionUtil2.calcClass_588(1614590513778844L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1764(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1765(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1766(long l, long l2) {
        int n = CommandExceptionUtil2.calcInt_793(l, l2);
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
                clazz3 = CommandExceptionUtil2.calcClass_588(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandExceptionUtil2.calcClass_588(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandExceptionUtil2.calcMethod_1764(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandExceptionUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandExceptionUtil2.calcClass_588(1614590513778844L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandExceptionUtil2.calcMethod_1765(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandExceptionUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandExceptionUtil2.calcClass_588(1614590513778844L, 0L);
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

    private static MethodHandle calcMethodHandle_588(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == 'u' || c == '\u00e7' || c == '\u00da') {
                field = CommandExceptionUtil2.calcField_1766(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandExceptionUtil2.calcMethod_1766(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_792(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandExceptionUtil2.calcMethodHandle_588(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_892(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_897(int n, long l) {
        CallSite callSite = siteCS_897;
        if (callSite == null) {
            callSite = siteCS_897 = CommandExceptionUtil2.calcCallSite_891(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_899(int n, long l) {
        CallSite callSite = siteCS_899;
        if (callSite == null) {
            callSite = siteCS_899 = CommandExceptionUtil2.calcCallSite_891(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_902(int n, long l) {
        CallSite callSite = siteCS_902;
        if (callSite == null) {
            callSite = siteCS_902 = CommandExceptionUtil2.calcCallSite_891(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandExceptionUtil2.class, "calcObject_791", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandExceptionUtil2.class, "calcObject_792", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

