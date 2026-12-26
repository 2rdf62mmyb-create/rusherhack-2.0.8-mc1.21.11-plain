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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class peekCommand
extends Command {
    private AbstractContainerScreen<?> AbstractContainerScreen;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor(subCommand={"shulker"})
    private String getString() {
        long l = longValue ^ 0x26DF9A9A4029L;
        return this.getString_3();
    }

    @CommandExecutor(subCommand={"enderchest", "echest"})
    private String getString_2() {
        int n;
        peekCommand peekCommand2;
        long l;
        block7: {
            block6: {
                Minecraft class_3102;
                block5: {
                    l = longValue ^ 0x2632B687B0E3L;
                    String string = yawCommand.getString();
                    peekCommand2 = this;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (string == null) break block5;
                    Minecraft SaveAllCommand = MonsterRoomFeature;
                    if (SaveAllCommand.level == null) break block6;
                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                }
                if (class_3102.player != null) break block7;
            }
            long cfr_ignored_0 = 0x2B416554506CA967L ^ l;
            throw new ValidationException("You must be in-game to use this command.");
        }
        NonNullList<ItemStack> class_23712 = ExtraTooltips.extraTooltips.getclass_2371();
        if (class_23712 == null) {
            long cfr_ignored_1 = 0x22588700E467080DL ^ l;
            return "Unable to find ender chest cache for this server. You have to be using the ExtraTooltips EnderChest setting for this command to work!";
        }
        long cfr_ignored_2 = 0x903EFE94D7DD699L ^ l;
        SimpleContainer class_12772 = new SimpleContainer(27);
        int n2 = n = 3 ^ 3;
        while (n2 < class_23712.size()) {
            int n3;
            ItemStack class_17992 = (ItemStack)class_23712.get(n++);
            n3 = n3;
            SimpleContainer class_12773 = class_12772;
            ((Container)class_12773).method_5447(n3, class_17992);
            n2 = n;
        }
        Minecraft class_3105 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3105.player;
        ShulkerBoxMenu class_17332 = new ShulkerBoxMenu(-1, ((Player)class_7462).method_31548(), (Container)class_12772);
        long cfr_ignored_3 = 0x20C339A00F5CDA05L ^ l;
        peekCommand peekCommand3 = peekCommand2;
        Minecraft SaveOffCommand = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = SaveOffCommand.player;
        long cfr_ignored_4 = 0x2C70DCB2BC23406FL ^ l;
        peekCommand3.AbstractContainerScreen = new ShulkerBoxScreen(class_17332, ((Player)ChatTypeDecoration).method_31548(), (Component)Component.method_43470((String)"Shulker Box"));
        JsonConfigurationUtil.CONST_4221.subscribe(peekCommand2);
        return ContextAction.calcString_94(">Y\u0014G\u0014MQ]\u0019@\u0002\t\u0002A\u0004E\u001aL\u0003");
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            block2: {
                long l = longValue ^ 0x1E62E95114AEL;
                String string = yawCommand.getString();
                peekCommand peekCommand2 = object2;
                Object object2 = object;
                Object object3 = object = peekCommand2;
                if (string == null) break block2;
                if (((peekCommand)object3).AbstractContainerScreen == null) break block3;
                Globals.Minecraft.method_1507(((peekCommand)object).AbstractContainerScreen);
                object3 = object;
            }
            ((peekCommand)object3).AbstractContainerScreen = null;
            JsonConfigurationUtil.CONST_4221.unsubscribe(object);
        }
    }

    public peekCommand() {
        long l = longValue ^ 0x4788875DED28L;
        peekCommand peekCommand2 = this;
        long cfr_ignored_0 = 0x6E0A67AAE5B7872AL ^ l;
        long cfr_ignored_1 = 0x3E2A3A55ABD66ABAL ^ l;
        super("peek", "Peek into a shulker's contents while you are holding it");
        String[] stringArray = new String[2];
        long cfr_ignored_2 = 0x61DBE330AB98800DL ^ l;
        stringArray[3 >> 2] = "shulkerpeek";
        long cfr_ignored_3 = 0x71BB0CD397775BF8L ^ l;
        stringArray[5 >> 2] = "shulker";
        peekCommand2.addAliases(stringArray);
    }

    @CommandExecutor
    private String getString_3() {
        int n;
        Object object;
        ItemStack class_17992;
        peekCommand peekCommand2;
        long l;
        block11: {
            block10: {
                boolean bl;
                block9: {
                    LocalPlayer class_7462;
                    String string;
                    block7: {
                        block8: {
                            block6: {
                                Minecraft class_3102;
                                block5: {
                                    l = longValue ^ 0x65BA1F3945F8L;
                                    string = yawCommand.getString();
                                    peekCommand2 = this;
                                    class_3102 = Globals.Minecraft;
                                    if (string == null) break block5;
                                    Minecraft MonsterRoomFeature = class_3102;
                                    if (MonsterRoomFeature.level == null) break block6;
                                    class_3102 = Globals.Minecraft;
                                }
                                Minecraft SaveAllCommand = class_3102;
                                class_7462 = SaveAllCommand.player;
                                if (string == null) break block7;
                                if (class_7462 != null) break block8;
                            }
                            long cfr_ignored_0 = 0xDA27557DB752F18L ^ l;
                            throw new ValidationException("You must be in-game to use this command.");
                        }
                        Minecraft class_3105 = Globals.Minecraft;
                        class_7462 = class_3105.player;
                    }
                    LocalPlayer ChatTypeDecoration = class_7462;
                    ItemStack class_17993 = class_17992 = ((LivingEntity)ChatTypeDecoration).method_6047();
                    object = class_17993.method_7909();
                    bl = object instanceof BlockItem;
                    if (string == null) break block9;
                    if (!bl) break block10;
                    BlockItem class_17472 = (BlockItem)object;
                    bl = class_17472.method_7711() instanceof ShulkerBoxBlock;
                }
                if (bl) break block11;
            }
            long cfr_ignored_1 = 0x2EFBC5DC035AED66L ^ l;
            return "You are not holding a shulker box";
        }
        ItemStack class_17994 = class_17992;
        object = ItemUtils.getContainerItemsFromStack(class_17994);
        long cfr_ignored_2 = 0x3524B4C41573A987L ^ l;
        class_17992 = new SimpleContainer(27);
        int n2 = n = 5 >> 3;
        while (n2 < object.size()) {
            int n3;
            ItemStack class_17995 = (ItemStack)object.get(n++);
            n3 = n3;
            ItemStack class_17996 = class_17992;
            ((Container)class_17996).method_5447(n3, class_17995);
            n2 = n;
        }
        Minecraft SaveOffCommand = Globals.Minecraft;
        LocalPlayer class_7464 = SaveOffCommand.player;
        ShulkerBoxMenu class_17332 = new ShulkerBoxMenu(-1, ((Player)class_7464).method_31548(), (Container)class_17992);
        long cfr_ignored_3 = 0x367849FA7CAB012FL ^ l;
        peekCommand peekCommand3 = peekCommand2;
        Minecraft SaveOnCommand = Globals.Minecraft;
        LocalPlayer class_7465 = SaveOnCommand.player;
        long cfr_ignored_4 = 0x6FFD5C72C5C997E9L ^ l;
        peekCommand3.AbstractContainerScreen = new ShulkerBoxScreen(class_17332, ((Player)class_7465).method_31548(), (Component)Component.method_43470((String)"Shulker Box"));
        JsonConfigurationUtil.CONST_4221.subscribe(peekCommand2);
        return ContextAction.calcString_94(">Y\u0014G\u0014MQ]\u0019@\u0002\t\u0002A\u0004E\u001aL\u0003");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        peekCommand.longValue = VectorUtil.calcUtil3_2(3688531540507167331L, -4566049026475561835L, MethodHandles.lookup().lookupClass()).calcLong_10(18126323735445L);
                        peekCommand.listOfObject = new Object[58];
                        peekCommand.listOfString_2 = new String[58];
                        peekCommand.doVoid_914();
                        peekCommand.map = new HashMap<K, V>(13);
                        var11 = peekCommand.longValue ^ 120646606000322L;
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
                        var20_3 = new String[12];
                        var18_4 = 0;
                        var17_5 = "\u0085\u00e78Y\u00b4\u00fe\u00fd\u00bd\u0083f\u008b\u00f7[\u00c3S\u00cc\u00d0\u0093\u0002T\u0088o\u00b0\u0001y\u000bTC\u00b7\u0081\u001b\b\u00b8\u00ea\u0007\u00e3\u00b0\u0013\u00b8\u00e3\u00fe\u00d2\u00de\u00e4u\u00b2\u0088Z^\u00cc\u00ec\u00c8\u00c0\u00ed\u00ea\u00dc\t\u00fa\u00a8X\u0080\u00d5M\u00ef\u009e\u009a\u00cb\u00cfu\u0099\u00ff\u00fdf\u00d6\u009b\u00f4^\u0006\u00ef\u00e3\u00a3\u00a3C\u00f7>59H\u00f7\u00e2\u00ca\u00cd\u00c2\u00af\u00f5\u00fb*\f\u00b2\u0005\u0018\u00e8F)o)(P/\u0014L\u0006\u00ec~\u00b9a\f\u00c1Q]\r=\u0010\n\u00d5\u00195vGj\u00b6\u009fg\u00b0\u00df\u00ca\u00cf\u00d4\u008e\"|HU\u00ab\u0098;\u009c\u00e0>,\u00ed\u00d4&\t\u00fd\u009e}\u0015J;\u0093&\u0006\u00df0\u00ad\u0015\u0095]\u0095\u00c4#\u001cFp9|D\u00c9\u0002\u00ee\u00dbFiS'.,\u009aEHN\u008a\u00f0p\u0018\u00ef\u009dz$$\u00ef[aB\u00b12\u0014a\u008eI\u00b4\u0003\u00e0\u00a6\u0081\u00d1t\u00ad\u000e\u0085\u00d2:N;0'\u00c4\u00d0\u00b6\u00fb\u00f5b\u0002\u00d3`\rmY\u00b4g:\u0090\u00a7\u00ae:Q\u0087\u00b9R\u00fa\"0\u00d2\u001d\u0087)\u00fb,gL\u0000\u00d0\u009d\u00de\u00ae\u001e\u00d9L\u00d8\u00be\u0089D\u00d4H\u00f3\u00a7\u00c0\u0089R\u00f8V\u0010\u00bc\u008aK\u00f2\u00c6\u000f \u00da+]Rd\u00976\u00b67\u0003\u0096X\u00ee\u001d\u00bf\u0005\u00d4\u0004\u00cfn\u0082\u008af\u00f3N\u0007\u00fc\u0083\u00ea\u00d2\u00dc.\"d\u00ee\u00e2\u00eaG3I\u00fd\u00d9)\u008d\u008b\u000b=\u0005\u00b1\u0005\u0096Ht#\u001a\u00b5\u0003P)\u0080?(\u00df\u00b5\u00f7\u00b2\u0018]\u00f6\u00c9`_\u007f\u0097\u009d5E\u00a6\u00bd\u0089v\u00cc\u00fbZ\u00c6\u00ac\u001a\rf\u00bb\u00a9\u00ef\u00f5y\u00a5\u008d\u00b3r\u00d3[\u001b\u00ffy\u0086@ds\u00ce'\u0007\u0091\u008c\u00e3\u00a6\u001cefY\u000by}\u0091\u001a\u00c7\u00c5\u00c3\u008a}\u00b90T\u00ec4\u00ae\u0019\u0089\u001cVX)\u009d\u00192\u00a1a\u000f_\u001c\b\u00877\n\u00cc<R'\u00a3gB\u00d47\u00c20i\u00fa\u0004\u00cd+\u00bf\u00fd!nK\u0016\u00abG\u00d0\u00caVk\u00ab6\u00c8\u00af\u0096\u00bf\u00be\u00e7\u00b8D\u001d\u0089m4\u00d3K\u00fbu\u00ab\u000fY5\u0001pa>kF\u009bG4\u00a9\u00a0\u000b\u001a\u0094\u0015\u00fd\u00e9\u00e6\\\u00deA\u00e1\u000b$H(O6A[\u0000?\u001fu\u00d2NMN[pR\u00dc\u00db.\u008eN\u00a9\r\u00e4\u00daA\u00cdzB\u00c7p\u00eas\u00a3\u001b\u00dc\u00cb)\u00be\u00045 \u00f0&e@\u0011\u00e2\u008c|ua\u001f_\u009fS\u00d3\u00d9\u00ce\u00f0k\u0010\u0085\u0011fu\u00e1\u00a5a\u0088\u00bc\u00dd\u001aD \u0084q\u00f2?u\u00d8X\u00c7\u008e\u00a9\u00b9\u00bc\u00ffg\u00d0j\u00c3\n\u0006\u00f6e\u00d2!\u001d\u00a4\u00129l\u0011\u00d2\u00e4\u0014\u0010J\u0016\u0093\u0086\u00aa]\u009ea\u001a\u00b6Y\u00a8\u00d0\u00d09!";
                        var19_6 = "\u0085\u00e78Y\u00b4\u00fe\u00fd\u00bd\u0083f\u008b\u00f7[\u00c3S\u00cc\u00d0\u0093\u0002T\u0088o\u00b0\u0001y\u000bTC\u00b7\u0081\u001b\b\u00b8\u00ea\u0007\u00e3\u00b0\u0013\u00b8\u00e3\u00fe\u00d2\u00de\u00e4u\u00b2\u0088Z^\u00cc\u00ec\u00c8\u00c0\u00ed\u00ea\u00dc\t\u00fa\u00a8X\u0080\u00d5M\u00ef\u009e\u009a\u00cb\u00cfu\u0099\u00ff\u00fdf\u00d6\u009b\u00f4^\u0006\u00ef\u00e3\u00a3\u00a3C\u00f7>59H\u00f7\u00e2\u00ca\u00cd\u00c2\u00af\u00f5\u00fb*\f\u00b2\u0005\u0018\u00e8F)o)(P/\u0014L\u0006\u00ec~\u00b9a\f\u00c1Q]\r=\u0010\n\u00d5\u00195vGj\u00b6\u009fg\u00b0\u00df\u00ca\u00cf\u00d4\u008e\"|HU\u00ab\u0098;\u009c\u00e0>,\u00ed\u00d4&\t\u00fd\u009e}\u0015J;\u0093&\u0006\u00df0\u00ad\u0015\u0095]\u0095\u00c4#\u001cFp9|D\u00c9\u0002\u00ee\u00dbFiS'.,\u009aEHN\u008a\u00f0p\u0018\u00ef\u009dz$$\u00ef[aB\u00b12\u0014a\u008eI\u00b4\u0003\u00e0\u00a6\u0081\u00d1t\u00ad\u000e\u0085\u00d2:N;0'\u00c4\u00d0\u00b6\u00fb\u00f5b\u0002\u00d3`\rmY\u00b4g:\u0090\u00a7\u00ae:Q\u0087\u00b9R\u00fa\"0\u00d2\u001d\u0087)\u00fb,gL\u0000\u00d0\u009d\u00de\u00ae\u001e\u00d9L\u00d8\u00be\u0089D\u00d4H\u00f3\u00a7\u00c0\u0089R\u00f8V\u0010\u00bc\u008aK\u00f2\u00c6\u000f \u00da+]Rd\u00976\u00b67\u0003\u0096X\u00ee\u001d\u00bf\u0005\u00d4\u0004\u00cfn\u0082\u008af\u00f3N\u0007\u00fc\u0083\u00ea\u00d2\u00dc.\"d\u00ee\u00e2\u00eaG3I\u00fd\u00d9)\u008d\u008b\u000b=\u0005\u00b1\u0005\u0096Ht#\u001a\u00b5\u0003P)\u0080?(\u00df\u00b5\u00f7\u00b2\u0018]\u00f6\u00c9`_\u007f\u0097\u009d5E\u00a6\u00bd\u0089v\u00cc\u00fbZ\u00c6\u00ac\u001a\rf\u00bb\u00a9\u00ef\u00f5y\u00a5\u008d\u00b3r\u00d3[\u001b\u00ffy\u0086@ds\u00ce'\u0007\u0091\u008c\u00e3\u00a6\u001cefY\u000by}\u0091\u001a\u00c7\u00c5\u00c3\u008a}\u00b90T\u00ec4\u00ae\u0019\u0089\u001cVX)\u009d\u00192\u00a1a\u000f_\u001c\b\u00877\n\u00cc<R'\u00a3gB\u00d47\u00c20i\u00fa\u0004\u00cd+\u00bf\u00fd!nK\u0016\u00abG\u00d0\u00caVk\u00ab6\u00c8\u00af\u0096\u00bf\u00be\u00e7\u00b8D\u001d\u0089m4\u00d3K\u00fbu\u00ab\u000fY5\u0001pa>kF\u009bG4\u00a9\u00a0\u000b\u001a\u0094\u0015\u00fd\u00e9\u00e6\\\u00deA\u00e1\u000b$H(O6A[\u0000?\u001fu\u00d2NMN[pR\u00dc\u00db.\u008eN\u00a9\r\u00e4\u00daA\u00cdzB\u00c7p\u00eas\u00a3\u001b\u00dc\u00cb)\u00be\u00045 \u00f0&e@\u0011\u00e2\u008c|ua\u001f_\u009fS\u00d3\u00d9\u00ce\u00f0k\u0010\u0085\u0011fu\u00e1\u00a5a\u0088\u00bc\u00dd\u001aD \u0084q\u00f2?u\u00d8X\u00c7\u008e\u00a9\u00b9\u00bc\u00ffg\u00d0j\u00c3\n\u0006\u00f6e\u00d2!\u001d\u00a4\u00129l\u0011\u00d2\u00e4\u0014\u0010J\u0016\u0093\u0086\u00aa]\u009ea\u001a\u00b6Y\u00a8\u00d0\u00d09!".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = peekCommand.calcString_904(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d6\u008fq\u0015r\u000b\u00c2\u00c5\u00c9\u008fS\u00b4\t\u00aa\u0085\u00fa&T\u00e5\u00dd\u00f4\u00bd\u0083\u00c4\u0080\u000fU\u00ff\u0081[Q\u00d9\u0001\u00e8\u00ed6\u00ed\u0080\u00bf=\u00c6)\u0005\u00e5\u00f8\u008f\u000f\n\u00c9\u0018\u001b\u0094]\u00d9;?9`\u00c7T9>t\u00c3\u0018|O\u00b5\u00fbX\u00f6QwHx\u00ba\u00d6\u00dd\u0006\u00a3<\u000f\u00e7\u00b7s\u0096\u00d5-\u00e2";
                            var19_6 = "\u00d6\u008fq\u0015r\u000b\u00c2\u00c5\u00c9\u008fS\u00b4\t\u00aa\u0085\u00fa&T\u00e5\u00dd\u00f4\u00bd\u0083\u00c4\u0080\u000fU\u00ff\u0081[Q\u00d9\u0001\u00e8\u00ed6\u00ed\u0080\u00bf=\u00c6)\u0005\u00e5\u00f8\u008f\u000f\n\u00c9\u0018\u001b\u0094]\u00d9;?9`\u00c7T9>t\u00c3\u0018|O\u00b5\u00fbX\u00f6QwHx\u00ba\u00d6\u00dd\u0006\u00a3<\u000f\u00e7\u00b7s\u0096\u00d5-\u00e2".length();
                            var16_7 = 64;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = peekCommand.calcString_904(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                peekCommand.listOfString = var20_3;
                peekCommand.listOfString_1 = new String[12];
                peekCommand.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u00c6i\u00d3\u0000\u0006l\u00f3\u0092+\u0002S\u008c\u0000\u0098\r\u00cd";
                var5_15 = "\u00c6i\u00d3\u0000\u0006l\u00f3\u0092+\u0002S\u008c\u0000\u0098\r\u00cd".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        peekCommand.listOfLong = var6_12;
        peekCommand.listOfInteger = new Integer[2];
        peekCommand.listOfString[0] = "M\u00cc\u0080J/\"/\u00eb";
        peekCommand.listOfString[11] = "\u00afLt\u0095@#\u00a27Ek]J\u00carp\u00e9";
        peekCommand.listOfString_2[5] = "java/lang/Void";
        peekCommand.listOfString_2[15] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_429(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_904(byte[] byArray) {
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

    private static String calcString_905(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x504E;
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
            peekCommand.listOfString_1[n2] = peekCommand.calcString_904(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1133(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = peekCommand.calcString_905(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1290(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1126(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x76FC;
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
            peekCommand.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1127(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = peekCommand.calcInt_1126(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1291(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1128(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 42;
            case 2 -> 45;
            case 3 -> 39;
            case 4 -> 21;
            case 5 -> 13;
            case 6 -> 40;
            case 7 -> 48;
            case 8 -> 46;
            case 9 -> 20;
            case 10 -> 47;
            case 11 -> 43;
            case 12 -> 55;
            case 13 -> 19;
            case 14 -> 12;
            case 15 -> 61;
            case 16 -> 2;
            case 17 -> 63;
            case 18 -> 22;
            case 19 -> 23;
            case 20 -> 7;
            case 21 -> 18;
            case 22 -> 50;
            case 23 -> 3;
            case 24 -> 41;
            case 25 -> 51;
            case 26 -> 9;
            case 27 -> 49;
            case 28 -> 38;
            case 29 -> 56;
            case 30 -> 60;
            case 31 -> 4;
            case 32 -> 30;
            case 33 -> 5;
            case 34 -> 32;
            case 35 -> 6;
            case 36 -> 16;
            case 37 -> 62;
            case 38 -> 29;
            case 39 -> 35;
            case 40 -> 37;
            case 41 -> 53;
            case 42 -> 17;
            case 43 -> 27;
            case 44 -> 11;
            case 45 -> 36;
            case 46 -> 59;
            case 47 -> 26;
            case 48 -> 1;
            case 49 -> 34;
            case 50 -> 8;
            case 51 -> 33;
            case 52 -> 15;
            case 53 -> 25;
            case 54 -> 44;
            case 55 -> 52;
            case 56 -> 14;
            case 57 -> 10;
            case 58 -> 31;
            case 59 -> 24;
            case 60 -> 58;
            case 61 -> 54;
            case 62 -> 0;
            default -> 28;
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
        peekCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_914() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[9N+[\u0004G#LwA\u0010W \u0007fE\u0018Q%]+@\u001cD'\u0007\u046c";
        objectArray[1] = "\u0003QA.)d\b^PaT|\u001bYY(";
        objectArray[2] = "l\"\n\u001f\b\fp8\bC\u0012\u0018`;CR\u0016\u0010f>\u0019\u001f\u0013\u0014s<CC\u001f\u0017g5\u001f\u001f\u0163";
        objectArray[3] = "V\u00051\u0017\u0012MJ\u001f3K\bYZ\u001cxZ\u000fJ\\Y5V\rUX\u00192\u0017!ZJ\u0003$X\u0003Lz\u0018;T\u0001V]";
        objectArray[4] = "\u0003\u0012\u0006\u001d\u001anv2\r\u0012\u000b!\u000b*\u001e\u0015\u0002hc";
        objectArray[5] = Void.TYPE;
        peekCommand.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "pB!p(elX#,2q|[h=6yz^2p;`v\u001e37tgv^\"1->|_(*?hk\u001e\u000514dzH2\u001f9dv_(";
        objectArray[7] = " DPK!\r DG\u0017-\u0002:\u000fG\t-\u0017=~\u0015RxS";
        objectArray[8] = "\u0006qc\u0012\u000bZ\u0006qtN\u0007U\u001c:tP\u0007@\u001bK%\u000eR\u000b";
        objectArray[9] = "\u0013\u0013F-Mu\u0013\u0013QqAz\tXQoAo\u000e)\u00065\u0015";
        objectArray[10] = "\u001aT\u007f\u000bpZ\u0006N}WjN\u0016M6Fm]\u0010\b}SgA\u0001\b]SgA\u0001dmV";
        objectArray[11] = "\u001d,#3_W\u0016#2|>Y\u001d(6&";
        objectArray[12] = ">7\u0014E4f>7\u0003\u00198i$|\u0003\u00078|#\rSZi";
        objectArray[13] = "3gLj\u0019A3g[6\u0015N),[(\u0015[.]\u000fpB";
        objectArray[14] = "{J\u000b=\u001cOeB\u0011r~Sb_";
        objectArray[15] = Integer.TYPE;
        peekCommand.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "A`\u001123RA`\u0006n?][+\u0006p?H\\ZT+g\u0002";
        objectArray[17] = "y;*NrOy;=\u0012~@cp=\f~Ud\u0001hS'";
        objectArray[18] = ":,6\u0003=\n:,!_1\u0005 g!A1\u0010'\u0016p\u0018fR";
        objectArray[19] = "~\u0016XjRS~\u0016O6^\\d]O(^Ic,\u0019v\n\n";
        objectArray[20] = "\t\u0002#u\u0010\\\u0015\u0018!)\nH\u0005\u001bj8\u000e@\u0003\u001e0u\u0003Y\u000f^1/\u000bE\u0015^\r/\u0007D3\u0004-7\u0011";
        objectArray[21] = "\u0012\u0001INFJ\u0012\u0001^\u0012JE\bJ^\fJP\u000f;\fU\u001a";
        objectArray[22] = "}\bKDk=}\b\\\u0018g2gC\\\u0006g'`2\u000eX0g";
        objectArray[23] = "ZP|\b3\u000eZPkT?\u0001@\u001bkJ?\u0014Gj9\u0010hV";
        objectArray[24] = "\u001f88$\u0018>\u0003\":x\u0002*\u0013!qi\u0006\"\u0015$+$\u0003&\u0000&q\u0132";
        objectArray[25] = "\"*t[\u0002\u007f>0v\u0007\u0018k.3=\u0016\u001cc(6g[\u0011z$vT\u0019\u001fh,4`";
        objectArray[26] = "\u001c\b2cd\r\u0000\u00120?~\u0019\u0010\u0011{.z\u0011\u0016\u0014!c\u0449";
        objectArray[27] = "EI\r~ZBEI\u001a\"VM_\u0002\u001a<VXXsHg\u000e\u0019";
        objectArray[28] = "/(#V;632!\n!\"#1j\u001b%*%40V .06j\u0495";
        objectArray[29] = "G^a\u0001>xG^v]2w]\u0015vC2bZd'\u001cd ";
        objectArray[30] = "D\u000eL\u000bPAD\u000e[W\\N^E[I\\[Y4\f\u0016\n";
        objectArray[31] = "Dg\u0006]sR@9\b\u0004\u0017^\u0014&\tS{lFeP\r\u0017\u0006\u000ba\u0005HtW\u00154\u00134";
        objectArray[32] = "\u007fjNF+ubeL\u0003I\u010b\u001dxBD'fqdM\\(\u0019";
        objectArray[33] = "][\u0001wP;^\u000bPN\u0272A\nV\u001a#R<Z\u0003\u001b(";
        objectArray[34] = "dTOMhgeGI\r\u0006\u04e7]S\u0013\u000b:y'R\u0012H\u0006{l\u0010\u001eJ|zmS\"";
        objectArray[35] = "/CMGA\u0016rR\u001dM<\\mF\u000bGFFzAp\u001c\u0001@w\u0015\u0014@[Ih,KRQA/B\u0011RUJ\u0010";
        objectArray[36] = "JtAa\u0003\"Jm\u000bry#\u001b|\u0015l.tE+M\u0000Hs\u0011a\u000e?\b0\u0015o";
        objectArray[37] = "\f}A]X@\u000f-\u0010d\u053d:\u001c,\u001bXQ@\u001d-Xd";
        objectArray[38] = "8giGfU=9 EY_0%5%0^32 \\gKh<X";
        objectArray[39] = "AX1W\u0017M]W)XhZCE!9\u0001[@R4@VN\u001b\\L";
        objectArray[40] = "\f\u000fM\u0005e(\f\u0016\u0007\u0016\u001f)]\u0007\u0019\bH~\u0002ZBdt+\r\u0016\u0019\u001dr'\u0006T";
        objectArray[41] = "\fV\u0000TXw\u001cO\u0015Tik\nW\u0010L\u0005Y[\u0010L\u0014Q\u000e\u001e\u001aJ\u0017\u0012t\u001f\u001b\t+\u0005e\u0005I\u0011B\u0003`\u0018Sp";
        objectArray[42] = "ZP\u0017gg!Y\u0000F^|[]\u000e\u001d%(cRA\u0011e\u00155\rZ\fc-:BVL^";
        objectArray[43] = "\u001fF!\\5\u001d\u001bL)^ME\u001cT/^!wL\u0014s\u0006MI\u000bJ*A4\u001e\u001e\u0011$9'O\tHv\t \\IPO\u00023M\u0017\u0017!X3I\u001c(";
        objectArray[44] = ")|\u007f F1tm/*;}ph?!@klr(&;0+t%r_lq}:K\u0000~{u}%Z~\u007f~B";
        objectArray[45] = ",h\u001bu}_1g\u00190\u001f\u05b9N{\ti`Q\"f\u0006k%";
        objectArray[46] = "o}Ghh^`6\tcT\u02b3\u0000t\u00077hGzu\u0006tT";
        objectArray[47] = "4g^mFwn2K)v\u0540UfMk\u001d{d;\\;\u0017";
        objectArray[48] = "Y8%m\u0010&^+eu)s^+=jEA\ffe<)t\u000297sDqIn=\r";
        objectArray[49] = "-kzTeFk~jQ\u000bL{\u007f_\tjLl~mm1Xfxd\u0014k\u0015lx\u0016VuHq,x\fuLz\u0013";
        objectArray[50] = "/\b:h(xc\u0005=#\u0019i\u0013\u0016u\"%>i\u0017ta\u0019<\"Uxcc=#\u0016D";
        objectArray[51] = "YH+P#_EG3_\\\\W[VW&Q__/\u00003\nQ'f\u0003;T\u0003C:Y2K:";
        objectArray[52] = "W4V\u0001^&Rj\u001f\u0003a8Sxg\n\u001b5[|\u001e]\u000enU\u0004W^\u00060\u0007`\u000b\u0004\u000f/>";
        objectArray[53] = "t[)y\bi4\u0018-ww3(\u0019\"n\u001b\u0001{]~6w<*\u001d\"0G;9]:\t";
        objectArray[54] = "3_`,q;d\u0000};K-3\u001cO\"->7\u0001b(1\u0003\"\ra>\u000589\u0005_9\")=`n*3\"gPi9s:^\t4t)}/\fj=+B";
        objectArray[55] = "\u007f\t]+_y\u007f\u0010\u00178%s\"\u0010\r-IAvQUu%r&\u0005\u0017&Zu\"\u0012RJ\u001eh\"\nR$Dh&\u0001m";
        objectArray[56] = ":h`N\tUz+d@v\u000ff*kY\u001a=0o6\u0002FjdjqP\u0011\u0004:-gOv";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "i\\e\u007fkohOv\"\u000bob\"%&;ksM%?qx";
    }

    private static Class calcClass_816(long l, long l2) {
        Class<?> clazz = null;
        int n = peekCommand.calcInt_1128(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            peekCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2448(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2449(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2450(long l, long l2) {
        int n = peekCommand.calcInt_1128(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = peekCommand.calcClass_816(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = peekCommand.calcClass_816(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = peekCommand.calcField_2448(clazz3, string2, clazz2)) != null) {
                    peekCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = peekCommand.calcField_2449(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        peekCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = peekCommand.calcClass_816(828518281975285L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2448(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2449(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2450(long l, long l2) {
        int n = peekCommand.calcInt_1128(l, l2);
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
                clazz3 = peekCommand.calcClass_816(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = peekCommand.calcClass_816(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = peekCommand.calcMethod_2448(clazz, string, clazz2, n2, classArray2)) != null) {
                        peekCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = peekCommand.calcClass_816(828518281975285L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = peekCommand.calcMethod_2449(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        peekCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = peekCommand.calcClass_816(828518281975285L, 0L);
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

    private static MethodHandle calcMethodHandle_816(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'f' || c == '\u00e1' || c == 'b' || c == '\u00f8') {
                field = peekCommand.calcField_2450(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = peekCommand.calcMethod_2450(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1134(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = peekCommand.calcMethodHandle_816(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1292(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(peekCommand.class, "calcObject_1133", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(peekCommand.class, "calcInt_1127", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(peekCommand.class, "calcObject_1134", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

