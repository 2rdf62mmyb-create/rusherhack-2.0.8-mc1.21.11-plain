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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.PlayerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class breedCommand
extends Command
implements EventListener {
    private int intValue;
    private double doubleValue;
    private Animal Animal;
    private final List<Entity> list;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean isListening() {
        long l = longValue ^ 0x76A74BD12A2DL;
        String string = yawCommand.getString();
        boolean bl = this.list.isEmpty();
        if (string != null) {
            if (!bl) {
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    private Animal getclass_1429() {
        long l = longValue ^ 0x58DF4AC1E4BCL;
        breedCommand breedCommand2 = breedCommand3;
        double d = 20.0;
        Animal class_14292 = null;
        String string = yawCommand.getString();
        Iterator<Entity> iterator = breedCommand2.list.iterator();
        block0: while (true) {
            Iterator<Entity> iterator2 = iterator;
            while (iterator2.hasNext()) {
                double d2;
                Animal class_14293;
                block14: {
                    double d3;
                    block12: {
                        block13: {
                            block10: {
                                boolean bl;
                                block11: {
                                    block9: {
                                        block8: {
                                            breedCommand breedCommand3 = iterator.next();
                                            boolean bl2 = breedCommand3 instanceof Animal;
                                            if (string == null) break block8;
                                            if (bl2) break block9;
                                            bl2 = breedCommand2.list.remove(breedCommand3);
                                        }
                                        iterator2 = iterator;
                                        continue;
                                    }
                                    class_14293 = (Animal)breedCommand3;
                                    Animal class_14294 = class_14293;
                                    breedCommand breedCommand4 = breedCommand2;
                                    bl = breedCommand4.calcBool_34(class_14294);
                                    if (string == null) break block10;
                                    if (!bl) break block11;
                                    Minecraft class_3102 = Globals.Minecraft;
                                    breedCommand breedCommand5 = breedCommand3;
                                    LocalPlayer class_7462 = class_3102.player;
                                    double d4 = (double)((Entity)class_7462).method_5739((Entity)breedCommand5) - breedCommand2.doubleValue;
                                    d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                    if (string == null) break block12;
                                    if (d3 <= 0) break block13;
                                }
                                bl = breedCommand2.list.remove(breedCommand3);
                            }
                            iterator2 = iterator;
                            continue;
                        }
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        breedCommand breedCommand6 = breedCommand3;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        d2 = ((Entity)ChatTypeDecoration).method_5739((Entity)breedCommand6);
                        if (string == null) break block14;
                        double d5 = d2 - d;
                        d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                    }
                    if (d3 >= 0) continue block0;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    breedCommand breedCommand7 = breedCommand3;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    d2 = ((Entity)class_7464).method_5739((Entity)breedCommand7);
                }
                d = d2;
                class_14292 = class_14293;
                if (string == null) break block0;
                continue block0;
            }
            break;
        }
        return class_14292;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_32(Entity class_12972) {
        long l = longValue ^ 0x53782DDBD05EL;
        String string = yawCommand.getString();
        breedCommand breedCommand2 = breedCommand3;
        boolean bl = class_12972 instanceof Animal;
        if (string == null) return bl;
        if (!bl) return false;
        breedCommand breedCommand3 = (Animal)class_12972;
        Animal class_14292 = breedCommand3;
        boolean bl2 = class_14292.method_6482();
        if (string == null) return bl2;
        if (!bl2) return false;
        breedCommand breedCommand4 = breedCommand3;
        bl2 = ((AgeableMob)breedCommand4).method_6109();
        if (string == null) return bl2;
        if (bl2) return false;
        return (2 ^ 3) != 0;
    }

    private boolean calcBool_33(Animal class_14292, ItemStack object) {
        boolean bl;
        block2: {
            block3: {
                boolean bl2;
                block4: {
                    block5: {
                        boolean bl3;
                        block6: {
                            block7: {
                                long l = longValue ^ 0x7B690D397F60L;
                                String string = yawCommand.getString();
                                breedCommand breedCommand2 = breedCommand3;
                                breedCommand breedCommand3 = object;
                                object = breedCommand2;
                                bl = class_14292 instanceof AbstractHorse;
                                if (string == null) break block2;
                                if (!bl) break block3;
                                AbstractHorse class_14962 = (AbstractHorse)class_14292;
                                bl2 = class_14962.method_6727();
                                if (string == null) break block4;
                                if (!bl2) break block5;
                                Item class_17922 = net.minecraft.world.item.Items.GOLDEN_APPLE;
                                breedCommand breedCommand4 = breedCommand3;
                                bl3 = ((ItemStack)breedCommand4).method_31574(class_17922);
                                if (string == null) break block6;
                                if (bl3) break block7;
                                Item class_17923 = net.minecraft.world.item.Items.GOLDEN_CARROT;
                                breedCommand breedCommand5 = breedCommand3;
                                bl2 = ((ItemStack)breedCommand5).method_31574(class_17923);
                                if (string == null) break block4;
                                if (!bl2) break block5;
                            }
                            bl3 = true;
                        }
                        return bl3;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            breedCommand breedCommand6 = breedCommand3;
            Animal class_14293 = class_14292;
            bl = class_14293.method_6481((ItemStack)breedCommand6);
        }
        return bl;
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"range"})
    private String calcString_247(Optional<Double> object2) {
        double d;
        Object object3;
        List<Entity> list;
        String string;
        long l;
        block7: {
            block8: {
                block6: {
                    Minecraft class_3102;
                    block5: {
                        l = longValue ^ 0x1DCF84686D48L;
                        string = yawCommand.getString();
                        breedCommand breedCommand2 = list;
                        list = object2;
                        object2 = breedCommand2;
                        class_3102 = Globals.Minecraft;
                        if (string == null) break block5;
                        Minecraft MonsterRoomFeature = class_3102;
                        if (MonsterRoomFeature.level == null) break block6;
                        class_3102 = Globals.Minecraft;
                    }
                    Minecraft SaveAllCommand = class_3102;
                    object3 = SaveAllCommand.player;
                    if (string == null) break block7;
                    if (object3 != null) break block8;
                }
                long cfr_ignored_0 = 0x237A9C02D78B7BC7L ^ l;
                throw new ValidationException("You must be in-game to use this command.");
            }
            Minecraft class_3105 = Globals.Minecraft;
            object3 = class_3105.player;
        }
        if (string != null) {
            LocalPlayer class_7462 = object3;
            if (((Player)class_7462).method_68878()) {
                long cfr_ignored_1 = 0x47D5666FC49465D5L ^ l;
                throw new ValidationException("Cannot breed in creative");
            }
            object3 = ((Optional)((Object)list)).orElse(3.0);
        }
        ((breedCommand)object2).doubleValue = d = ((Double)object3).doubleValue();
        list = WorldUtils.getEntities(object -> {
            long l = longValue ^ 0x51A521612DAAL;
            String string = yawCommand.getString();
            breedCommand breedCommand2 = breedCommand3;
            breedCommand breedCommand3 = object;
            breedCommand breedCommand4 = breedCommand2;
            Minecraft class_3102 = Globals.Minecraft;
            breedCommand breedCommand5 = breedCommand3;
            LocalPlayer class_7462 = class_3102.player;
            double d2 = (double)((Entity)class_7462).method_5739((Entity)breedCommand5) - d;
            double d3 = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
            if (string == null) return (boolean)d3;
            if (d3 <= 0) {
                d3 = (double)(breedCommand3 instanceof Animal);
                if (string == null) return (boolean)d3;
                if (d3 != false) {
                    breedCommand breedCommand6 = breedCommand3 = (Animal)breedCommand3;
                    breedCommand breedCommand7 = breedCommand4;
                    d3 = (double)breedCommand7.calcBool_34((Animal)breedCommand6);
                    if (string == null) return (boolean)d3;
                    if (d3 != false) {
                        return (3 & 5) != 0;
                    }
                }
            }
            d3 = 0.0;
            return (boolean)d3;
        });
        Object object4 = object2;
        ((breedCommand)object4).list.addAll(list);
        long cfr_ignored_2 = 0x5CC96B7334358FBCL ^ l;
        long cfr_ignored_3 = 0x77E9D63873D3B7BBL ^ l;
        return "Breeding " + ((breedCommand)object4).list.size() + " animals";
    }

    private /* synthetic */ boolean lambda$canBreedAnimal$2(Animal class_14292, ItemStack object) {
        long l = longValue ^ 0x771649B6BF93L;
        String string = yawCommand.getString();
        breedCommand breedCommand2 = breedCommand3;
        breedCommand breedCommand3 = object;
        object = breedCommand2;
        breedCommand breedCommand4 = breedCommand3;
        boolean bl = ((ItemStack)breedCommand4).method_7960();
        if (string != null) {
            if (bl) {
                return (2 & 5) != 0;
            }
            breedCommand breedCommand5 = breedCommand3;
            Animal class_14293 = class_14292;
            Object object2 = object;
            bl = ((breedCommand)object2).calcBool_33(class_14293, (ItemStack)breedCommand5);
        }
        return bl;
    }

    public breedCommand() {
        long l = longValue ^ 0x4BB728E59986L;
        long cfr_ignored_0 = 0x6C7A069B3A34AF32L ^ l;
        long cfr_ignored_1 = 0x1C950BD939C12A08L ^ l;
        super("breed", "Breeds animals around you");
        breedCommand breedCommand2 = this;
        this.list = new CopyOnWriteArrayList<Entity>();
        this.intValue = -1;
        Object var4_2 = null;
        breedCommand breedCommand3 = this;
        breedCommand3.Animal = var4_2;
        this.doubleValue = 3.0;
        JsonConfigurationUtil.CONST_4221.subscribe(this);
    }

    private boolean calcBool_34(Animal object) {
        Object breedCommand3;
        long l = longValue ^ 0x3E8060EC1AF0L;
        String string = yawCommand.getString();
        breedCommand breedCommand2 = breedCommand3;
        breedCommand3 = object;
        object = breedCommand2;
        Object breedCommand4 = breedCommand3;
        Object object2 = object;
        int n = ((breedCommand)object2).calcBool_32((Entity)breedCommand4);
        if (string != null) {
            if (n == 0) {
                return (3 & 4) != 0;
            }
            boolean bl = 3 >> 1;
            n = InventoryUtils.findItem(arg_0 -> ((breedCommand)object).lambda$canBreedAnimal$2((Animal)breedCommand3, arg_0), bl, bl);
        }
        int n2 = -1;
        if (string != null) {
            if (n != n2) {
                return (4 ^ 5) != 0;
            }
            int n2 = 0;
            n2 = 1;
        }
        return n != 0;
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        Object object;
        block3: {
            Iterator<Entity> iterator;
            IRenderer3D iRenderer3D2;
            long l = longValue ^ 0x7E6DD51C8560L;
            String string = yawCommand.getString();
            breedCommand breedCommand2 = iRenderer3D2;
            if (breedCommand2.list.isEmpty()) {
                return;
            }
            iRenderer3D2 = eventRender3D.getRenderer();
            iRenderer3D2.begin(eventRender3D.getMatrixStack());
            Iterator<Entity> iterator2 = iterator = breedCommand2.list.iterator();
            while (iterator2.hasNext()) {
                Entity class_12972 = iterator.next();
                object = iRenderer3D2;
                if (string != null) {
                    Entity class_12973;
                    breedCommand breedCommand3 = breedCommand2;
                    Colors$ColorMode colors$ColorMode = Colors$ColorMode.STATIC;
                    Entity class_12974 = class_12972;
                    PlayerUtil playerUtil = PlayerUtil.playerUtil;
                    int n = ColorUtils.transparency(playerUtil.getEntityColor(class_12974, colors$ColorMode), 0.2f).getRGB();
                    boolean bl = true;
                    boolean bl2 = breedCommand3.Animal == class_12972 ? 3 >> 1 : false;
                    float f = eventRender3D.getPartialTicks();
                    Object iRenderer3D3 = object;
                    ((IRenderer3D)iRenderer3D3).drawBox(class_12973, f, bl2, bl, n);
                    iterator2 = iterator;
                    continue;
                }
                break block3;
            }
            object = iRenderer3D2;
        }
        object.end();
    }

    private /* synthetic */ boolean lambda$onUpdate$1(Animal class_14292, ItemStack object) {
        long l = longValue ^ 0x6F22C57CE1CEL;
        String string = yawCommand.getString();
        breedCommand breedCommand2 = breedCommand3;
        breedCommand breedCommand3 = object;
        object = breedCommand2;
        breedCommand breedCommand4 = breedCommand3;
        boolean bl = ((ItemStack)breedCommand4).method_7960();
        if (string != null) {
            if (bl) {
                return 5 >> 3;
            }
            breedCommand breedCommand5 = breedCommand3;
            Animal class_14293 = class_14292;
            Object object2 = object;
            bl = ((breedCommand)object2).calcBool_33(class_14293, (ItemStack)breedCommand5);
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                breedCommand.longValue = VectorUtil.calcUtil3_2(-82291125192686486L, 1201305001959936457L, MethodHandles.lookup().lookupClass()).calcLong_10(48048940953882L);
                breedCommand.listOfObject = new Object[104];
                breedCommand.listOfString_2 = new String[104];
                breedCommand.doVoid_385();
                breedCommand.map = new HashMap<K, V>(13);
                var0 = breedCommand.longValue ^ 122071545209404L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "\u001esb\u00e7(oJ\u009dF\u00c2\u00be\u00e6)o\u00d1\u00c88\u001b\u00bf\u0081\u00f0\u0013\u0094}*&Q\u00fc\u00f7e\u00d2\u00ae]\u00a7\u00c7(\u009d\u00cf\u001eV#\u008c\u00c7F\u0097\u00d7\u0080U\u00d9}^@\u00f8D\u00c1_`\u00dd\u00f6sD\u00c8\u00ab\u00a8l\u0096\u00b7\u00f8W\u00f1C\u00e5J\u0018!?\u00d9\u0086I\u001e\u00cb\u00ee\u00fb?4\u00cb\u0084\u00ec\u00f1;\u00b6\u00fa\u00ae\u008d\u00b5\u00cb3\u00ca0\u008a\u00b9\u00f9\u00e74g\u008c_\u008e\u00f0\u00c3\u00baZ\u008e\u0003\u00ad\u00b4\u00fbU\u001a#\u00a0\u00b0J}\u00a6\u0005=cBa\u00a4\u0096\u00c1\u0080g\u00e3\u008a\u00cdYn\u00ac\u00ae\u0011\u00c3\u00981\u001f";
                var8_6 = "\u001esb\u00e7(oJ\u009dF\u00c2\u00be\u00e6)o\u00d1\u00c88\u001b\u00bf\u0081\u00f0\u0013\u0094}*&Q\u00fc\u00f7e\u00d2\u00ae]\u00a7\u00c7(\u009d\u00cf\u001eV#\u008c\u00c7F\u0097\u00d7\u0080U\u00d9}^@\u00f8D\u00c1_`\u00dd\u00f6sD\u00c8\u00ab\u00a8l\u0096\u00b7\u00f8W\u00f1C\u00e5J\u0018!?\u00d9\u0086I\u001e\u00cb\u00ee\u00fb?4\u00cb\u0084\u00ec\u00f1;\u00b6\u00fa\u00ae\u008d\u00b5\u00cb3\u00ca0\u008a\u00b9\u00f9\u00e74g\u008c_\u008e\u00f0\u00c3\u00baZ\u008e\u0003\u00ad\u00b4\u00fbU\u001a#\u00a0\u00b0J}\u00a6\u0005=cBa\u00a4\u0096\u00c1\u0080g\u00e3\u008a\u00cdYn\u00ac\u00ae\u0011\u00c3\u00981\u001f".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = breedCommand.calcString_248(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u000f\u00feN\u00fcst\u00f2>\u00be\u0013\u00d8\u0019\u00e9.\u0019\u0089n\u00baB\u0087\u00b2\u0006$b\u00f8\u00a3Jj9\u00d7?\u0091\u00f5\u009d\u00d2\u00db\u00f0$aD\u00c62KQ\u00b8<Nd-}\u00aaj\u00c5$\u0013Ei\u00f6\u00cf\u00fe:\u00de\u0014\u0010\u00e0\u0007T\u00c2\u0014~\u00d7\u0006\u0097g\\\u0007%\u000fp\u00e6 \u0097+\u0089\u00eft\u00c9\u00f0I'\u00d6\u0092b\u00b6(\u00e7?i~\u0086\u00c8s\u0014*/F\u00cb\u00a8\u00d8\f\u00e0P9";
                    var8_6 = "\u000f\u00feN\u00fcst\u00f2>\u00be\u0013\u00d8\u0019\u00e9.\u0019\u0089n\u00baB\u0087\u00b2\u0006$b\u00f8\u00a3Jj9\u00d7?\u0091\u00f5\u009d\u00d2\u00db\u00f0$aD\u00c62KQ\u00b8<Nd-}\u00aaj\u00c5$\u0013Ei\u00f6\u00cf\u00fe:\u00de\u0014\u0010\u00e0\u0007T\u00c2\u0014~\u00d7\u0006\u0097g\\\u0007%\u000fp\u00e6 \u0097+\u0089\u00eft\u00c9\u00f0I'\u00d6\u0092b\u00b6(\u00e7?i~\u0086\u00c8s\u0014*/F\u00cb\u00a8\u00d8\f\u00e0P9".length();
                    var5_7 = 80;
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
                    var9_3[var7_4++] = breedCommand.calcString_248(var10_9).intern();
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
        breedCommand.listOfString = var9_3;
        breedCommand.listOfString_1 = new String[6];
        breedCommand.listOfString[0] = "\u00c7>\"\u00f5\u00fc\u00f2\u00a6\u00f8";
        breedCommand.listOfString_2[2] = "java/lang/Boolean";
        breedCommand.listOfString_2[12] = "java/lang/Void";
        breedCommand.listOfString_2[13] = "java/lang/Double";
        breedCommand.listOfString_2[14] = "java/lang/Integer";
        breedCommand.listOfString_2[29] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_177(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_248(byte[] byArray) {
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

    private static String calcString_249(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4948;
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
            breedCommand.listOfString_1[n2] = breedCommand.calcString_248(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_426(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = breedCommand.calcString_249(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_456(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_409(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 16;
            case 2 -> 31;
            case 3 -> 25;
            case 4 -> 48;
            case 5 -> 40;
            case 6 -> 18;
            case 7 -> 21;
            case 8 -> 1;
            case 9 -> 58;
            case 10 -> 52;
            case 11 -> 26;
            case 12 -> 35;
            case 13 -> 8;
            case 14 -> 14;
            case 15 -> 51;
            case 16 -> 32;
            case 17 -> 46;
            case 18 -> 61;
            case 19 -> 23;
            case 20 -> 41;
            case 21 -> 47;
            case 22 -> 49;
            case 23 -> 12;
            case 24 -> 63;
            case 25 -> 11;
            case 26 -> 39;
            case 27 -> 27;
            case 28 -> 7;
            case 29 -> 10;
            case 30 -> 29;
            case 31 -> 33;
            case 32 -> 55;
            case 33 -> 62;
            case 34 -> 34;
            case 35 -> 19;
            case 36 -> 57;
            case 37 -> 56;
            case 38 -> 22;
            case 39 -> 20;
            case 40 -> 36;
            case 41 -> 44;
            case 42 -> 0;
            case 43 -> 3;
            case 44 -> 15;
            case 45 -> 37;
            case 46 -> 30;
            case 47 -> 50;
            case 48 -> 24;
            case 49 -> 4;
            case 50 -> 42;
            case 51 -> 43;
            case 52 -> 5;
            case 53 -> 9;
            case 54 -> 60;
            case 55 -> 28;
            case 56 -> 54;
            case 57 -> 38;
            case 58 -> 59;
            case 59 -> 2;
            case 60 -> 6;
            case 61 -> 17;
            case 62 -> 53;
            default -> 13;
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
        breedCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_385() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\"^\u0011r\u000f.\"^\u0006.\u0003!8\u0015\u00060\u00034?dThP~";
        objectArray[1] = "G'I;\u0018\u0014G'^g\u0014\u001b]l^y\u0014\u000eZ\u001d\f\"LD";
        objectArray[2] = Boolean.TYPE;
        breedCommand.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "\u001aB\\\u0015q?\u001aBKI}0\u0000\tKW}%\u0007x\u0019\u0003,d";
        objectArray[4] = "2-(\u0007\u0014\u00052-?[\u0018\n(f?E\u0018\u001f/\u0017m\u001e@^";
        objectArray[5] = "iX:\u001fL\u0015iX-C@\u001as\u0013-]@\u000ftb\u007f\u0005\u0018J";
        objectArray[6] = "Q0pAH2M*r\u001dR&])9\fV.[,cAS*N.9\u0087";
        objectArray[7] = "a\"Wb\u0000-a\"@>\f\"{i@ \f7|\u0018\u0012y\\";
        objectArray[8] = "*H\u0012I\r'6R\u0010\u0015\u00173&Q[\u0004\u0013; T\u0001I\u0016?5V[\u015f";
        objectArray[9] = "qOwr\u0017\u001bz@f=j\u0003iGot";
        objectArray[10] = "i\r\u001b|iLu\u0017\u0019 sXe\u0014R1tKcQ\u0019$~WrQ9$~Wr=\t!";
        objectArray[11] = "D\ntS,vO\u0005e\u001cMxD\u000eaF";
        objectArray[12] = Void.TYPE;
        breedCommand.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = Double.TYPE;
        breedCommand.listOfString_2[13] = "java/lang/Double";
        objectArray[14] = Integer.TYPE;
        breedCommand.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = ">?Q\u0015CU\"%SIYA2&\u0018X]I4#B\u0015\u046e";
        objectArray[16] = "\u000by8{8\u0012\u0000v)4R\u0011\u0014z\"\u007f";
        objectArray[17] = "7\"HX\u00190+8J\u0004\u0003$;;\u0001\u0015\u0007,=>[X\n51~]\u0013\u0005!=\"\u0001$\u000e+<5]5\u0004+,5W\u0002";
        objectArray[18] = "\u00113\b+5\u0003\u00113\u001fw9\f\u000bx\u001fi9\u0019\f\tK1n";
        objectArray[19] = "uWz7X\u0017uWmkT\u0018o\u001cmuT\rhm=(\u0005";
        objectArray[20] = "C\u0016\u000be\u0002t]\u001e\u0011*cq]\u001e\u0012jMm";
        objectArray[21] = "}?2\u001b\u0019\u0001a%0G\u0003\u0015q&{V\u0007\u001dw#!\u001b\n\u0004{c A\u0002\u0018ac\u0002Z\u0019\u0018v\u0018!\\\u0007\u0007";
        objectArray[22] = "\u0011&T4\u0003V\u000f.N{KV\u0015$V<BMU\u0017P0IJ\u0018&V0";
        objectArray[23] = "9M\u0012\u0006?&'E\bI]: X";
        objectArray[24] = "zV\u0007,stfL\u0005pi`vONansp\n\u0015vhmf\n6gsr|K\u000e";
        objectArray[25] = "\f^hgB\u0019\f^\u007f;N\u0016\u0016\u0015\u007f%N\u0003\u0011d*z\u0017";
        objectArray[26] = "c;u9f\u000e}3ov\u000b\u0014e6f;<\u0012f4";
        objectArray[27] = "TC8;\u0000vHY:g\u001abXZqv\u001ej^_+;\u0013sR\u001f\u0018y\u001daZ],";
        objectArray[28] = "]ml\u0016+\\AwnJ1HQt%[5@Wq\u007f\u00168Y[1nN<GFl%J<GVzy\u0016\u001c_Wq\u007fj<GVzy";
        objectArray[29] = Float.TYPE;
        breedCommand.listOfString_2[29] = "java/lang/Float";
        objectArray[30] = "~\u0017\t\t,`b\r\u000bU6tr\u000e@D2|t\u000b\u001a\t?exK\u001cB0qt\u0017@n\fp\u007f\u0001\u000bU;g\"!";
        objectArray[31] = "i(\u0015\\\u000b*u2\u0017\u0000\u0011>e1\\\u0011\u00156c4\u0006\\\u00102v6\\\u0114";
        objectArray[32] = "\u001a\u001bC[Xg\u001a\u001bT\u0007Th\u0000PT\u0019T}\u0007!\u0003@\r9";
        objectArray[33] = "kL\u0002\u0005\u0000\u0005wV\u0000Y\u001a\u0011gUKH\u001e\u0019aP\u0011\u0005\u0013\u0000m\u0010\u0000]\u0017\u001epMKY\u0017\u001e`[\u0017\u00057\u0006aP\u0011y\u0017\u001e`[\u0017\u00186";
        objectArray[34] = "~O\u0016:)~cZN\u0018hs{\\";
        objectArray[35] = "]\u0019EYA@C\u0011_\u0016&AR\nRL\u0000G";
        objectArray[36] = "\f!m53~\f!zi?q\u0016jzw?d\u0011\u001b()g ";
        objectArray[37] = "q@\u0002`},mZ\u0000<g8}YK-`+{\u001c\u0010:f5m\u001c&!c6lg\u0011'c*";
        objectArray[38] = "S'/4\u0005\u0015O=-h\u001f\u0001_>fy\u001b\tY;<4\u0016\u0010U{;c\u0004\u0014Y8fY\u0018\fS';>4\u000fP::W\u0018\u0004Y";
        objectArray[39] = "t\nft~?h\u0010d(d+x\u0013/9`#~\u0016utm:rVt.e&hVH4z/u\fn(u\u001fo\u0011m)";
        objectArray[40] = "'=\u0006X\u007f\u0004'=\u0011\u0004s\u000b=v\u0011\u001as\u001e:\u0007CD$U";
        objectArray[41] = "\u0004\u00192]\u00130\u0018\u00030\u0001\t$\b\u0000{\u0010\r,\u000e\u0005!]\u00ab";
        objectArray[42] = "=\tH='\u0014!\u0013Ja=\u00001\u0010\u0001p9\b7\u0015[=4\u0011;U\\j&\u00157\u0016\u0001Z\u0007\u000e&\u001a[z:\u000f\u001f\u001aAr2\u0004 ";
        objectArray[43] = "N!y\u0003<\u0016R;{_&\u0002B80N\"\nD=j\u0003/\u0013H}LX=\u000bD!VL-\b`\u0003W";
        objectArray[44] = "yTZC\u000b9yJWZe\u00a4ERXV\u0019&,TB\ter}GM^\u001994HZ8";
        objectArray[45] = "K}\u000b\bUB@mGW*\u0002Nv\u0003cN\u001eMd{QA\u0000Q{\u001f\u0002M\u0012\b\u001f\u0012SS\u0019U{A_A@1/\u001bB\u0012\u0010]&\u001fT\u0015y";
        objectArray[46] = "\u0006\u0003AQ3%X\t\u0000Z\u000b8\u0004U|\fk/ZP\u0010\u0005o9]9";
        objectArray[47] = "E\u000f:_ic\u0015^:]P-FUx@\u0017=/\u0000oB(*HIzC SE\u000f:_ic\u0015^:]P";
        objectArray[48] = "\u0014-]1V'DlS`17V{IbK-A|29X,W-UhZ,\u0010\u0011\u0002iKtB}\u000bm]s+";
        objectArray[49] = "G]@\u007fjQRW_a\u0017LAS^v{~\u0012\u001f\u000e.')\u0016\u0017NtqU]^Ac\u0017";
        objectArray[50] = "1Ls#\u000bq$Fl=vl7Bm*\u001a^d\u00062|vu0Rh<IufG\r";
        objectArray[51] = "E\t\rD\u001cIA\u000b\u001a\u0019b\\K@\u0010t\u000bLSR\u0019\u0010X@A\u000b}";
        objectArray[52] = "V>8\u0018_?P$gdT;O.1\bfh\nvgd\u000bnC+0\u0018@'L<V";
        objectArray[53] = "wKRvD=zQU{~?zD[p)h%\u0019\u0000\u001c\u001e j[^s\u0000?!M";
        objectArray[54] = "q\\'H> u^0\u0015@/b\n-\u0011<)dg0\u0017xqf\f&\u0014:3\u001e";
        objectArray[55] = "C\u0011\u0017wxzG\u0013\u0000*\u0006}@F.#b\u0014M\u0013\r+8f^Z\u0004&\u0006.\u0014Z\u0002!ze]U\u0015G";
        objectArray[56] = "\u00033r'a\u001aSbr%XF\u000ep'15t\u0000i08X\u001b\u0003b5,?R\u0016c=U";
        objectArray[57] = "^SU}<rC\u000fV\u007fEp]\u0002Q<=e]\u0006Q,4\f@RV\"+lN\u0001[:Eo^\u0013\u0006996\\PRG\"5F\u000eY',fK\u00167";
        objectArray[58] = "\u000f\b'{MA\tR?&<\u02b22P:8CPR\u0004'$Z=";
        objectArray[59] = "s*\u001av}|~)\u0001-\u001d\u0544\u001az\\)%eq*\u001d't";
        objectArray[60] = "$\u000fZ\u0004b<\"\u0015\u0005xi8=\u001fS\u0014[k}O\u000ex6m1\u001aR\u0004}$>\r4";
        objectArray[61] = "\u001eXYL]s\u001b\u000fXS`f\u0015\u001f`L\u0006e\u0015\u0019W[`mB^W\u0019\u00103H\u001f\\!";
        objectArray[62] = "f\"7 iSto*'\u0002\u0003|~(wUP-*t\u001by\\f('%k\u0011{/";
        objectArray[63] = "e<P\u0010=\u000b`kQ\u000f\u0000\u001en{v\u0014|\u000bbwh\u0001i\u001a`\u0007V\u0000:O\u007ff\\G8\u0001\u0003";
        objectArray[64] = "\"N\u0016>/^8ODyD\u046aYH\u000ez4\u0004i\u0010\u00188x9\"\u001e\u0004|/\u00070S\u0019{D\u0003a_\u001a!8H(P\rG";
        objectArray[65] = "A\f\u000f#\u0004b@\u0018A!`4A\u0000s5\u001c:P\u001dS(`5S\u0004U.\\$H\u0015BS\u000f`\\L@=\u000bbK\u0011>";
        objectArray[66] = "\u0019tfL@\u000b\u0019jkU.\u0455%x/G\u001e\u0004K|-PC";
        objectArray[67] = "k@\u001dNq\u000ek^\u0010W\u001f\u051bWF\u001f[c\u0011>@\u0005\u0004\u001f\u0003=O\nD \u0003kZo\u000f'\u000f2E\u0013Dn\u0000%#";
        objectArray[68] = "\u0000\u001e\fu\u000fc\r\u0013\u0013}w%oF\u0001j\bd\u000f\u0012\u001cv\u0011\tQ\u001a\u001dk\u001ai\u0005\u0007\u0001rw";
        objectArray[69] = "}yI/flo4T(\r<g%VxZo6p\u0002\u0014vc}sY*d.`t";
        objectArray[70] = "Jd\u0012pmRJaGp\u0000RMZOucRPqan\u0000TG#X/0\fQa\u0014\u0012:\u000bF{NnqBIl(";
        objectArray[71] = "[6\u0013kqg[(\u001er\u001f\u007fgh\u000babk\r,\u0013/f\u0016Z?\u0010mb|\u001e'^i\u001f";
        objectArray[72] = "V-p\u0005{\u0018\u0014fr\u0013J(s\u001f\u0012=\u0001sV-p\u0005{\u0018\u0014fr\u0013";
        objectArray[73] = "`;\u001c3<*d9\u000bnB>be\u000b}/D?i\f\u007f~#nk\f8B~7p\te>5~\u007f\u001e\u0003";
        objectArray[74] = "\\3:|;#\u0004-ds\u0005tU2\u0018uyzD?\u001eta|BN2b8k\u0005~jtz'87.-|*Sue/j\u001b_w4vk{Q$9n\u0005";
        objectArray[75] = "bwo\u001e9@ig#AF\u0015ysso:\u0016}\u0015qQ>\u0010e)`J/\u0007\u0018/'^#\u001dddnQ4{\"-oK \u0007id`\\F\u0012sl\u007fJ\"A\u007f~&.";
        objectArray[76] = "uVF4\u0011\buHK-\u007f\u01a6IPD!\u0003\u0017 V^~\u007f";
        objectArray[77] = "\u0019\u0013]mDG\u001e\u001f_?=\u0010\u0016\u001dhoG\u0003\u001a\bTZ\\\u0014\u0018\u001a0eD\u0007J\u001fL<FD\u001ea";
        objectArray[78] = "0%t9Hnh;*6v\u00a2T<f9\u0019hldxg\u0016";
        objectArray[79] = "P}\t\u0016=]VgVj6YIm\u0000\u0006\u0004\n\t=^j/^Yh\u0016U/\bL\r]R#QSq\u0016\u001b,F5";
        objectArray[80] = "$=qO;\u001e)-'\u0016R[N}}\t-\u001a.)`\u00154wp!a\b?\u0017$<}\u0011R";
        objectArray[81] = "u%;`Xpu;6y6\u0127I#9uJo %#*";
        objectArray[82] = "I<>\u007f\r[D&9r7YD37y`\u000e\u001ado\u0015\\E[0.mIOD.";
        objectArray[83] = "}\u0006T\u0018\u0018%q\f_\u0015&!j&Q\tKF \u0002U\u000e\u001a!q\u0000UI&vy\u000bINA'{\u000b\u000er";
        objectArray[84] = "-\u0011,\rf\u001a;\u0012nO\u001e\u0017'\u000eh2.\u0018*\u0002(U\u007f\u001a*E\u0014";
        objectArray[85] = "#x.\u00122h#}{\u0012_t'n}\f2S8~}\f>n9\u0002s\u0001byb2+\u0017 5_2t\ng`3;p\u001c`\t";
        objectArray[86] = "U qQd&U>|H\n\u044bi*hSj3\rydA3";
        objectArray[87] = "\u0003o\"f\u0006\u0019\u0007m5;x\u0016\u0017\u00197.\u0004\u0006lnj&\u001d\u0011\u0010%#)\nw";
        objectArray[88] = "vFr\"awv\u0010gGu%vLy+Gs3\u0011!{\u0010rxI{6+*aAeG*pzIx;a9u^\u001e";
        objectArray[89] = "6]\u0019&\u0019[6I\u00145p\u0004'\\',\f\u00026A\u001a-5\u0002,I\u0012&\nk6ZG)\u001d\n6_\u0012)p";
        objectArray[90] = "?ooW\u0010{ae.\\(g!<-pO{[2#\u0007X6kj5E\u0014\u000b8,*\u000bVwa.i_(1c%7\\Tz** :\u00123+04FYz$'RSCr;16\u0000O`bUbZR329k^D4[";
        objectArray[91] = "\u001d\u0005hm\u0002<\u000b\u0006*/z7\u0013\u0011\u0016?\n+zPh\"\u001f1\u0006\u001b!-\bW";
        objectArray[92] = "f`^%q/,x_(\u001b>=iTtL``:\u000b\u0018!\"9aA#y;1\u007f";
        objectArray[93] = "FK[;\u0001+FUV\"o\u013dz\u0019C/\u0017#\u001dPV.\u001f";
        objectArray[94] = "}V(3\u0017\u001e#\\i8/\u0004t\u0003t8/\u000bdV+\"N\u0001#Te^\u001f\u000ecT|2\u0016\nuS\u0015";
        objectArray[95] = "<\rZ\u001fPT2^W\u0007>[6Ha5t42_B\u001aZPaSPC>";
        objectArray[96] = "\f\"\u0019qz\t\u00072U.\u0005]\u001b<2,a_\u001d<\u0004-EU\n*\u0000;^V\u0011<i(nK\u0016$\r{bYO@";
        objectArray[97] = "\u000f!Q'ds\u000f?\\>\n\u03833%Raz?\u0003}D#6\u0002\tzS9l~B3\\.\n";
        objectArray[98] = "\b\u0005>e4\u0010B\u001d?h^\u0001S\f44\t_\n^iXd\u001dW\u0004!c<\u0004_\u001a";
        objectArray[99] = "\u0019\u001d9*\u001eRN\u000e>{b]O\u001b'$\u000eo\u001cX}|b\u0002\u001a\u0017\"%\u001eIS\u00185C";
        objectArray[100] = "\u0010KBze\u0004\u0005A]d\u0018\u0019\u0016E\\st+E\u0001\u0000+\u0018\u0000\u0011UYe'\u0000G@<";
        objectArray[101] = "EW|w\u0017eE\u0001i\u0012\u00037E]w~1e\b\u0003(\u0012\\bIXvn\u0017+FO\u0010";
        objectArray[102] = ")$hx9&<.wfD;/*vq(\t\u007fi-'D93kf+ta%)*\u0016'':ghj~%y3\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[103] = "n!\u001fI\u0012Tj,\u000eWrVd^\u0013Z\u001fY52\u001e@\u0018T";
    }

    private static Class calcClass_342(long l, long l2) {
        Class<?> clazz = null;
        int n = breedCommand.calcInt_409(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            breedCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1026(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1027(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1028(long l, long l2) {
        int n = breedCommand.calcInt_409(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = breedCommand.calcClass_342(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = breedCommand.calcClass_342(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = breedCommand.calcField_1026(clazz3, string2, clazz2)) != null) {
                    breedCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = breedCommand.calcField_1027(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        breedCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = breedCommand.calcClass_342(842086352930727L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1026(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1027(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1028(long l, long l2) {
        int n = breedCommand.calcInt_409(l, l2);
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
                clazz3 = breedCommand.calcClass_342(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = breedCommand.calcClass_342(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = breedCommand.calcMethod_1026(clazz, string, clazz2, n2, classArray2)) != null) {
                        breedCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = breedCommand.calcClass_342(842086352930727L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = breedCommand.calcMethod_1027(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        breedCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = breedCommand.calcClass_342(842086352930727L, 0L);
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

    private static MethodHandle calcMethodHandle_342(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00d4' || c == 'c' || c == 'Y') {
                field = breedCommand.calcField_1028(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = breedCommand.calcMethod_1028(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_427(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = breedCommand.calcMethodHandle_342(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_457(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(breedCommand.class, "calcObject_426", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(breedCommand.class, "calcObject_427", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

