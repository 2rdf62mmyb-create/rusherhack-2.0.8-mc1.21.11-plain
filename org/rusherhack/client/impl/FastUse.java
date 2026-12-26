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
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.HolderUtil3;
import org.rusherhack.client.impl.ItemStringData;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class FastUse
extends ToggleableModule {
    private final Timer timer;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting_1;
    public static final HashSet<Block> CONST_1052;
    private final ItemListSetting itemListSetting;
    private boolean boolValue;
    private final BindSetting bindSetting;
    private final BooleanSetting booleanSetting_2;
    private int intValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x3D025F74477FL;
        int n = AutoEat.getInt_74();
        FastUse fastUse = this;
        if (n != 0) {
            if (((Boolean)fastUse.booleanSetting_1.getValue()).booleanValue()) {
                boolean bl = 3 ^ 3;
                boolean bl2 = 3 >> 1;
                Item class_17922 = net.minecraft.world.item.Items.EXPERIENCE_BOTTLE;
                return String.valueOf(InventoryUtils.getItemCount(class_17922, bl2, bl));
            }
            fastUse = this;
        }
        return super.getMetadata();
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block5: {
            IMixinMinecraft iMixinMinecraft;
            block6: {
                int n;
                block4: {
                    long l = longValue ^ 0x6DDBB11846C0L;
                    int n2 = AutoEat.getInt_73();
                    FastUse fastUse = object2;
                    Object object2 = object;
                    object = fastUse;
                    Minecraft class_3102 = Globals.Minecraft;
                    if (class_3102.player == null) {
                        return;
                    }
                    n = super.isEnabled_654();
                    if (n2 != 0) break block4;
                    if (n == 0) break block5;
                    iMixinMinecraft = (IMixinMinecraft)Globals.Minecraft;
                    if (n2 != 0) break block6;
                    n = iMixinMinecraft.getRightClickDelay();
                }
                if (n <= (Integer)((FastUse)object).numberSetting.getValue()) break block5;
                iMixinMinecraft = (IMixinMinecraft)Globals.Minecraft;
            }
            iMixinMinecraft.setRightClickDelay((Integer)((FastUse)object).numberSetting.getValue());
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                FastUse.longValue = VectorUtil.calcUtil3_2(3808315936216443182L, -4677006412781218037L, MethodHandles.lookup().lookupClass()).calcLong_10(175565771213992L);
                FastUse.listOfObject = new Object[140];
                FastUse.listOfString_2 = new String[140];
                FastUse.doVoid_361();
                FastUse.map = new HashMap<K, V>(13);
                var0 = FastUse.longValue ^ 74941185344846L;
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
                var9_3 = new String[10];
                var7_4 = 0;
                var6_5 = "[\u00d8\u00d8\u00fc\u00b5#_\t\u0002\u00c3F\u008f\u00db<\u00f9\u008d\u0010\u0098\u00dej\u00acn\u00e6#\u0007IM\u00fe\u00ff\r\u00f6<\u00d8\u0010'\u00ad\u008f\u00b6.n\u00d2\u001a\u0082\na\u00c8h\u00ad\u00119 \u008dh;\u00b2=\u001c\u00e7\u00d4\u0004$r\u00dcc\u0099h:s\u00a7\u00e6\u001b\u009c\u0084\u008f\u0091\u001b[\u00c3\b\u0007|<\u00c4\u0010T\u000b\u00a9ko\u00ca\u00bd\u0016\u00de2\u0015\u000b\u00e4f~\u000f\u0010\u0012]\u001di(h8\u00e7\u00f2$u\u0089\u00f7-H\u00bb\u0018\u0003?\u0011\u0010\u00a0\u00e4q\u00d2\u00da\u00c6\u000e\u00d1j\u00b8E:&\u00ceRA4\u008bSz\u0010\u0000\u008b8\u00be\u00ae2\u000f\u00af \u0010\u00d0G\u00ab\u00b0\u001f\u00c6";
                var8_6 = "[\u00d8\u00d8\u00fc\u00b5#_\t\u0002\u00c3F\u008f\u00db<\u00f9\u008d\u0010\u0098\u00dej\u00acn\u00e6#\u0007IM\u00fe\u00ff\r\u00f6<\u00d8\u0010'\u00ad\u008f\u00b6.n\u00d2\u001a\u0082\na\u00c8h\u00ad\u00119 \u008dh;\u00b2=\u001c\u00e7\u00d4\u0004$r\u00dcc\u0099h:s\u00a7\u00e6\u001b\u009c\u0084\u008f\u0091\u001b[\u00c3\b\u0007|<\u00c4\u0010T\u000b\u00a9ko\u00ca\u00bd\u0016\u00de2\u0015\u000b\u00e4f~\u000f\u0010\u0012]\u001di(h8\u00e7\u00f2$u\u0089\u00f7-H\u00bb\u0018\u0003?\u0011\u0010\u00a0\u00e4q\u00d2\u00da\u00c6\u000e\u00d1j\u00b8E:&\u00ceRA4\u008bSz\u0010\u0000\u008b8\u00be\u00ae2\u000f\u00af \u0010\u00d0G\u00ab\u00b0\u001f\u00c6".length();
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
                    var9_3[var7_4++] = FastUse.calcString_226(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "q`\u0092\u007f7~\u0003\u00e8\u00c06\u00dfAC\u0013\u00e4\u001b(\u00f4\u00aaP\u00ccf\u00fa\u00f1\u00a8@uz\u00ce\u00a3\u00c2\u00189\u00b9#\u00ca\u008b&\u00ab\u00b5m\u00ea?\u0092\f\u00db\u00c2\u00c7\u00e6\u00ca\u008e_\u001dQ\u009b3\u00a9";
                    var8_6 = "q`\u0092\u007f7~\u0003\u00e8\u00c06\u00dfAC\u0013\u00e4\u001b(\u00f4\u00aaP\u00ccf\u00fa\u00f1\u00a8@uz\u00ce\u00a3\u00c2\u00189\u00b9#\u00ca\u008b&\u00ab\u00b5m\u00ea?\u0092\f\u00db\u00c2\u00c7\u00e6\u00ca\u008e_\u001dQ\u009b3\u00a9".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = FastUse.calcString_226(var10_9).intern();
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
        FastUse.listOfString = var9_3;
        FastUse.listOfString_1 = new String[10];
        FastUse.CONST_1052 = new HashSet<E>();
        FastUse.listOfString[1] = "\u00ad\u00c0\u00edh\u0098N\\\u00ab";
        FastUse.listOfString[2] = "g\u00c8%\u0096K{\u00ed\u0085";
        FastUse.listOfString[5] = "RHg\u00ee5\u00d6\u0092j";
        FastUse.listOfString[7] = "p4\u0093\u00e5\u00ecI\u0098B";
        FastUse.listOfString_2[7] = "java/lang/Integer";
        FastUse.listOfString_2[11] = "java/lang/Boolean";
        FastUse.listOfString_2[13] = "java/lang/Void";
        FastUse.listOfString_2[53] = "java/lang/Float";
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean isEnabled_654() {
        block14: {
            block16: {
                block18: {
                    block17: {
                        block15: {
                            var1_1 = FastUse.longValue ^ 12256943846289L;
                            var3_2 = AutoEat.getInt_74();
                            var4_3 = this;
                            v0 = Globals.Minecraft.hitResult;
                            if (var3_2 == 0) break block15;
                            if (v0 == null) break block16;
                            v0 = Globals.Minecraft.hitResult;
                        }
                        if (var3_2 == 0) break block17;
                        if (v0.method_17783() != HitResult.class_240.BLOCK) break block16;
                        v0 = Globals.Minecraft.hitResult;
                    }
                    var7_4 = (BlockHitResult)v0;
                    var19_5 = Globals.Minecraft;
                    var23_6 = var7_4.method_17777();
                    var22_7 = var19_5.level;
                    var8_8 = ((Level)var22_7).method_8320(var23_6);
                    v1 = FastUse.CONST_1052.contains(((BlockBehaviour.class_4971)var8_8).method_26204());
                    if (var3_2 == 0) break block18;
                    if (v1 == 0) break block16;
                    v1 = 3 >> 2;
                }
                return (boolean)v1;
            }
            var7_4 = InteractionHand.values();
            var5_9 = ((BlockHitResult)var7_4).length;
            v2 = var6_10 = 5 >> 3;
            while (v2 < var5_9) {
                this = var7_4[var6_10];
                var11_11 = Globals.Minecraft;
                var15_13 = this;
                var14_12 = var11_11.player;
                var18_14 = ((LivingEntity)var14_12).method_5998((InteractionHand)var15_13);
                this = var18_14.method_7909();
                v2 = ((Boolean)var4_3.booleanSetting_1.getValue()).booleanValue();
                if (var3_2 != 0) {
                    if (var3_2 != 0) {
                        if (v2 != 0) {
                            v2 = this instanceof ExperienceBottleItem;
                            if (var3_2 != 0) {
                                if (v2 != 0) {
                                    return (boolean)(4 ^ 5);
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v2 = this instanceof BlockItem;
                        }
                    }
                    if (var3_2 == 0) continue;
                    if (v2 == 0) {
                        v2 = (int)var4_3.itemListSetting.contains(this);
                        if (var3_2 == 0) continue;
                        if (v2 != 0) {
                            return (boolean)(2 ^ 3);
                        }
                    }
                    v2 = ++var6_10;
                    continue;
                }
                break block14;
            }
            v2 = 0;
        }
        return (boolean)v2;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate var1_2) {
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

    public FastUse() {
        block4: {
            Object object;
            FastUse fastUse;
            block3: {
                long l = longValue ^ 0x3DFFA77C2186L;
                fastUse = this;
                long cfr_ignored_0 = 0x187377D97C26C287L ^ l;
                long cfr_ignored_1 = 0x241B6C6EC9593762L ^ l;
                super("FastUse", "Use items faster", ModuleCategory.PLAYER);
                FastUse fastUse2 = fastUse;
                long cfr_ignored_2 = 0x7A2317AC04941811L ^ l;
                fastUse.numberSetting = new NumberSetting<Integer>("Delay", 3 ^ 3, 3 & 4, 3);
                FastUse fastUse3 = fastUse;
                long cfr_ignored_3 = 0x30BB8BCF106FCBD7L ^ l;
                fastUse2.itemListSetting = new ItemListSetting("Whitelist", new Item[5 >> 3]);
                FastUse fastUse4 = fastUse;
                FastUse fastUse5 = fastUse;
                long cfr_ignored_4 = 0x7C5F42A22697F350L ^ l;
                fastUse5.booleanSetting_1 = new BooleanSetting("EXP", (4 ^ 5) != 0);
                FastUse fastUse6 = fastUse;
                long cfr_ignored_5 = 0x4716A2D59A1325A8L ^ l;
                fastUse4.booleanSetting = new BooleanSetting("Pitch", (2 & 5) != 0);
                FastUse fastUse7 = fastUse;
                long cfr_ignored_6 = 0x33CED14CE4E97761L ^ l;
                fastUse6.bindSetting = new BindSetting("Throw", NullKey.INSTANCE);
                FastUse fastUse8 = fastUse;
                long cfr_ignored_7 = 0x159E585E27BCFB52L ^ l;
                fastUse4.booleanSetting_2 = new BooleanSetting("SilentThrow", (2 & 5) != 0).setVisibility(() -> {
                    long l = longValue ^ 0x6703D6D58A57L;
                    if (this.bindSetting.getValue() != NullKey.INSTANCE) {
                        return (4 ^ 5) != 0;
                    }
                    return false;
                });
                int n = AutoEat.getInt_73();
                FastUse fastUse9 = fastUse;
                fastUse9.timer = new Timer();
                CONST_1052.clear();
                BuiltInRegistries.BLOCK.forEach(class_22482 -> {
                    int n;
                    int n2;
                    Block class_22483;
                    block4: {
                        int n3;
                        block5: {
                            long l = longValue ^ 0x1D76033A3FF5L;
                            class_22483 = class_22482;
                            n3 = 5 >> 2;
                            n2 = AutoEat.getInt_74();
                            try {
                                Object var10_5 = null;
                                Object var9_6 = null;
                                Object var8_7 = null;
                                Object var7_8 = null;
                                Object var6_9 = null;
                                Block class_22484 = class_22483;
                                n = ((BlockBehaviour)class_22484).method_55766((BlockState)var6_9, (Level)var7_8, (BlockPos)var8_7, (Player)var9_6, (BlockHitResult)var10_5).equals((Object)InteractionResult.PASS) ? 1 : 0;
                                if (n2 == 0) break block4;
                                if (n == 0) break block5;
                            }
                            catch (Throwable throwable) {}
                            n3 = 3 ^ 3;
                        }
                        n = n3;
                    }
                    if (n2 != 0 && n != 0) {
                        n = CONST_1052.add(class_22483) ? 1 : 0;
                    }
                });
                Setting[] settingArray = new Setting[3];
                settingArray[5 >> 3] = fastUse.booleanSetting;
                settingArray[3 >> 1] = fastUse.bindSetting;
                settingArray[2] = fastUse.booleanSetting_2;
                fastUse.booleanSetting_1.addSubSettings(settingArray);
                Setting[] settingArray2 = new Setting[3];
                settingArray2[3 ^ 3] = fastUse.numberSetting;
                settingArray2[4 ^ 5] = fastUse.itemListSetting;
                settingArray2[2] = fastUse.booleanSetting_1;
                fastUse.registerSettings(settingArray2);
                long cfr_ignored_8 = 0x70F55242F2ADEC2FL ^ l;
                long cfr_ignored_9 = 0x111E6650CADEA7CCL ^ l;
                object = this = new HolderUtil3("fastuse", "items");
                if (n != 0) break block3;
                if (!((Configuration)object).getFile().exists()) break block4;
                Object object2 = this;
                object = object2;
                ((JsonConfiguration)object2).read((ISerializable<?>)object2);
            }
            Object object3 = this = ((JsonArrayUtil2)object).getList().iterator();
            while (object3.hasNext()) {
                ItemStringData itemStringData = (ItemStringData)this.next();
                object3 = this;
                ItemStringData itemStringData2 = itemStringData;
                fastUse.itemListSetting.add(itemStringData2.getclass_1792());
            }
        }
    }

    private static Throwable calcThrowable_15(Throwable throwable) {
        return throwable;
    }

    private static String calcString_226(byte[] byArray) {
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

    private static String calcString_227(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x791;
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
            FastUse.listOfString_1[n2] = FastUse.calcString_226(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_398(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FastUse.calcString_227(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_423(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_373(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 60;
            case 2 -> 30;
            case 3 -> 6;
            case 4 -> 26;
            case 5 -> 36;
            case 6 -> 53;
            case 7 -> 0;
            case 8 -> 32;
            case 9 -> 10;
            case 10 -> 47;
            case 11 -> 62;
            case 12 -> 14;
            case 13 -> 34;
            case 14 -> 15;
            case 15 -> 51;
            case 16 -> 33;
            case 17 -> 8;
            case 18 -> 18;
            case 19 -> 3;
            case 20 -> 13;
            case 21 -> 5;
            case 22 -> 50;
            case 23 -> 59;
            case 24 -> 31;
            case 25 -> 63;
            case 26 -> 9;
            case 27 -> 12;
            case 28 -> 7;
            case 29 -> 46;
            case 30 -> 35;
            case 31 -> 41;
            case 32 -> 21;
            case 33 -> 2;
            case 34 -> 58;
            case 35 -> 61;
            case 36 -> 56;
            case 37 -> 44;
            case 38 -> 49;
            case 39 -> 45;
            case 40 -> 43;
            case 41 -> 42;
            case 42 -> 17;
            case 43 -> 54;
            case 44 -> 22;
            case 45 -> 29;
            case 46 -> 48;
            case 47 -> 23;
            case 48 -> 38;
            case 49 -> 1;
            case 50 -> 19;
            case 51 -> 28;
            case 52 -> 55;
            case 53 -> 57;
            case 54 -> 40;
            case 55 -> 25;
            case 56 -> 24;
            case 57 -> 4;
            case 58 -> 39;
            case 59 -> 37;
            case 60 -> 52;
            case 61 -> 20;
            case 62 -> 16;
            default -> 27;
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
        FastUse.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_361() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "<\\B|\u0015b<\\U \u0019m&\u0017U>\u0019x!f\u0005cH";
        objectArray[1] = "cCZ\u0019\fXcCME\u0000Wy\bM[\u0000B~y\u0019\u0003W";
        objectArray[2] = "s\u001fnQ(To\u0005l\r2@\u007f\u0006'\u001c5SyCz\u001a.Uu\u0003nQ\tDh\u0019`\u0011=";
        objectArray[3] = "POrb\u0014a[@c-uoPKgw";
        objectArray[4] = "jBli\u0018\tvXn5\u0002\u001df[%$\u0006\u0015`^\u007fi\u0003\u0011u\\%\u0081";
        objectArray[5] = "/&q\u0006&\u0010$)`I\\\u00147(p\u0006j\u0010 ";
        objectArray[6] = "+KjEpt7Qh\u0019j`'R#\bnh!WyEcq-\u0017l\bad7Jb\u0019q/'Ud\u000elujp@\u0002zh*td\u0005gb6Xk\u001f";
        objectArray[7] = Integer.TYPE;
        FastUse.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "po\u001a;yXlu\u0018gcL|vSvgDzs\t;b@oqS\u020d";
        objectArray[9] = "4\u000f\u0012k\u00195?\u0000\u0003$~7*\u000b\u0003oE";
        objectArray[10] = "tB\u0011KM=hX\u0013\u0017W)x[X\u0006S!~^\u0002K^8r\u001e1\tP*z\\\u0005";
        objectArray[11] = Boolean.TYPE;
        FastUse.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "\u001a\u00114r\u001a@\u0006\u000b6.\u0000T\u0016\b}?\u0007G\u0010M 9\u001cA\u001c\r4r&@\u0018\u00016.;P\u0001\u0017:2\u000f";
        objectArray[13] = Void.TYPE;
        FastUse.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "*\n>\u0000N\f\u00033\"\u001aLP\u0019'2\u0019\u0007A\u001e44\\ZG\u000528\u001cN\f\"#%\u0006@L\u0016}";
        objectArray[15] = "*\u0006K#\u000fw6\u001cI\u007f\u0015c&\u001f\u0002n\u0012p Z_h\tv,\u001aK#?m*\u0018Il\u0013Q \u0000Xd\u0013e";
        objectArray[16] = "*\u000ebcI\u001f6\u0014`?S\u000b&\u0017+.W\u0003 \u0012qcR\u00075\u0010+?^\u0004!\u0019wc\u051a";
        objectArray[17] = "<`\u0019+ 87o\bd] $h\u0001-";
        objectArray[18] = ":\u0005\t\u0000x\f&\u001f\u000b\\b\u00186\u001c@Mf\u00100\u0019\u001a\u0000k\t<Y\u001dK~\r<\u0019\t\u0000C\r0\u001a\"Gy\r\u0006\u0012\u001aZc\u00172";
        objectArray[19] = "\\\u00183{wHB\u0010)4\u0010IS\u000b$n6O";
        objectArray[20] = "5B|A@[)X~\u001dZO9[5\f^G?^oAS^3\u001ex\u0000\\H3W5%AA4st\u0001TG=Ei\u000eFG5^";
        objectArray[21] = "]g\\-&\u000fA}^q<\u001bQ~\u0015`;\bW;Hf&\u0013SyRy1T{F^q=\u001b^|Ab6\u0016W";
        objectArray[22] = "9\u001b\t\u0019bX%\u0001\u000bExL5\u0002@T|D3\u0007\u001a\u0019q]?G\u001dRdY?\u0007\t\u0019RD8\r=RdY?\u0007\t";
        objectArray[23] = "p\u001c\nP\u001d6l\u0006\b\f\u0007\"|\u0005C\u001d\u0003*z\u0000\u0019P\u0006.o\u0002C\u01e0";
        objectArray[24] = "\u001f'z\u0007\"0\u001f'm[.?\u0005lmE.*\u0002\u001d?\u001evk";
        objectArray[25] = "\u001frn{@;\u0001zt4\"'\u0006g";
        objectArray[26] = "JUELD'T]_\u0003\f'NWGD\u0005<\u000ev\\B\u00067AZ`X\u001a\"L]V_";
        objectArray[27] = "8aWUQw${U\tKc4x\u001e\u0018Ok2}DUBr>=V\u001eBv\"aUUNm3f\\\u001e\rO8wE\u0017F";
        objectArray[28] = "\u0014\n/<}X=33&\u007f\u0004''#%4\u0015 4%`i\u0013;2) }X\u001c#4:s\u0018(}";
        objectArray[29] = "{9x]Kgg#z\u0001Qsw 1\u0010U{q%k]Xb}ey\u0016Xfa9z]T}p>s\u0016\u0017_{/j\u001f\\Qu?z\u0014V`m";
        objectArray[30] = "\u007f!\u001e?\u0017Zc;\u001cc\rNs8Wr\n]u}\nt\u0011[y=\u001e?)Fc'*t\u0011[y=\u001e";
        objectArray[31] = "4g=\f\u001a\\(}?P\u0000H8~tA\u0004@>{.\f\tY2;9M\u0006O2rta\u0007G=|=W\u001aH/|5L";
        objectArray[32] = ":08YW ?\u007f\bQ\u0015,";
        objectArray[33] = "96<Gmb29-\b\u0001a<;/G-";
        objectArray[34] = "b.\rkJPb.\u001a7F_xe\u001a)FJ\u007f\u0014N|\u0015\n";
        objectArray[35] = "vpzS_,vpm\u000fS#l;m\u0011S6kJ9D\u0000w";
        objectArray[36] = "RKwUxDNQu\tbP^R>\u0018fXXWdUc\\MU>\u02fb";
        objectArray[37] = "\u000eZ%\u000f\u001a\u0005\u0010R?@|\u0011\u0017S\u0000\u000b@";
        objectArray[38] = "mp[A\u0015\fqjY\u001d\u000f\u0018ai\u0012\f\b\u000bg,I\u001b\u000e\u0015q,o\u001b\u0015\u0010lei\u001b\u000e\u0015q";
        objectArray[39] = "\u001c'(\u0002\u000f3\u0000=*^\u0015'\u0010>aO\u00124\u0016{-E\u0013\"]>*US\b\u00069#g\u0018?";
        objectArray[40] = "KZV\t\u000bJURLFCJOXT\u0001JQ\u000fxO\u0006VJL^R";
        objectArray[41] = "3Z\u001dDOP/@\u001f\u0018UD?CT\tQL9F\u000eD\\U5\u0006\u000f\u001eTI/\u00063\u0004K@2\\\u0015\u0018Dp(A\u0016\u0019";
        objectArray[42] = "aP }\u001e3aP7!\u0012<{\u001b7?\u0012)|jekCh";
        objectArray[43] = "\u0014}\":\u0018d\bg f\u0002p\u0018dkw\u0005c\u001e!'}\u0004uUd mDX0j<";
        objectArray[44] = "\\3yXRl@){\u0004HxP*0\u0015OkVok\u0002Iu@oJ\u001fM|A";
        objectArray[45] = "v\u0011f-FPv\u0011qqJ_lZqoJJk+$0\u001d";
        objectArray[46] = "O%!\"(-O%6~$\"Un6`$7R\u001fd:ps";
        objectArray[47] = "I}?tT{I}((XtS6(6XaTGzh\u000f*";
        objectArray[48] = "R01X0\u0013R0&\u0004<\u001cH{&\u001a<\tO\ntDkC";
        objectArray[49] = "-\u001fUC\"4-\u001fB\u001f.;7TB\u0001..0%\u0015^x";
        objectArray[50] = "\b\u001e@5$b\b\u001eWi(m\u0012UWw(x\u0015$\u0005,p2";
        objectArray[51] = "sMx!{jsMo}wei\u0006ocwpnw??\"";
        objectArray[52] = "9!u\u000bf{%;wW|o58<Fxg3=f\u000bu~?}wSq`\" <Uxo/6`\u000bQx3=fuxo/6`pdj7'w";
        objectArray[53] = Float.TYPE;
        FastUse.listOfString_2[53] = "java/lang/Float";
        objectArray[54] = "\u001dP0=Dg\u001dP'aHh\u0007\u001b'\u007fH}\u0000jw\"\u001c";
        objectArray[55] = "]\u001e\u001c0V0]\u001e\u000blZ?GU\u000brZ*@$^-\u0003";
        objectArray[56] = "d/\u0005s>ud/\u0012/2z~d\u001212oy\u0015Cn`$";
        objectArray[57] = "\u001f_~ev\u0003\u001f_i9z\f\u0005\u0014i'z\u0019\u0002e8}#Z";
        objectArray[58] = "Hd\u0001Y#CHd\u0016\u0005/LR/\u0016\u001b/YU^GDw";
        objectArray[59] = "sB\\,\b9sBKp\u00046i\tKn\u0004#nx\u001a1\\t~KIq\u0016\u000f/\u0013\u0018";
        objectArray[60] = "F\u0006\u001fr\u001amp#\u001fr\r1|,\u00059\r/|9\u0002H_q+rJ";
        objectArray[61] = "\u0019gA\u0012\u001b=\u0019gVN\u00172\u0003,VP\u0017'\u0004]\u0007\u000eBl";
        objectArray[62] = "F*]\b\u0006WF*JT\nX\\aJJ\nM[\u0010\u001a\u001f]\u000b";
        objectArray[63] = "\u001d\b)*S)\u001d\b>v_&\u0007C>h_3\u00002l6\byW\u000e1eM3,Te1\u0007";
        objectArray[64] = "[*D!\u0004H[*S}\bGAaSc\bRF\u0010\u00016Z\u0016";
        objectArray[65] = "X3\u0001qp`No\r-I<^@Qe\u0005:Ze<+5e\u0019`]/5g\u001a\u0003";
        objectArray[66] = "#-.))he .y\u0017dv%H9}Vw5o%qbaIq f4a#t9'b\u001axu:mc'4a9o\r";
        objectArray[67] = "\u0017S5\u001aOBO\u00050G,P@Xq\u0014k@)\u0001`CEK\u0013\u0002f\u0002\u0010.\u0017S5\u001aOBO\u00050G,";
        objectArray[68] = "\u0013\u0014uh@\u0010G\f{<y\u0014\u0010\u000ffk>\u0004yVw<\u0010\u000fCUq}Ej\u0013\u0014uh@\u0010G\f{<y";
        objectArray[69] = "+WUZD=m\u0017WW+\u02c7\u0010\u0007T\f\u0010=n\u000fG\u000f\u0015";
        objectArray[70] = "\u0015\u0018kwK~S\u0015k'utA\u0000\bs\u0011fA|l`Dr\u0010D,\"\u0019x,";
        objectArray[71] = " I\u000fuc~f\t\rx\f|\u001bK\u000fcupa\u001e\u001e(f\u0015 \r\taiou\u001cBr\f";
        objectArray[72] = "*\u0018X@P\nlXZM?\u0112\u0011\\Y\u0017\u0001]/@_\u0013_";
        objectArray[73] = "1X{7i\u0005)I2s\u000f\u0182[JueaW!\u001emk5n1_de6\u0014eGj1\u000f";
        objectArray[74] = "Q\u0012FC>6E\u000b[CO$G\u000ehO\".a\u0015TU3KE\u0000B\t1sJ\u0010@COtVJ\u0015P.pVH\u00163p7\u0012NJRt7\u0010M)\u000e#qC\u0017\u0013\r%0\u0016r";
        objectArray[75] = "2\tQT8{&\u0010LTI}$\u0015~C5l \u0013e@.zITR\u001e csWT_u\u0006x\u000f@^';4\u001bC\\I";
        objectArray[76] = "DL>\n\u007f\u000bK\u001c H\u001f\u0171zK.\fvP@H(M#5";
        objectArray[77] = "esWKe];-Kv7\rn/Z!`S=r6\b$\n>wZF)\u0011z";
        objectArray[78] = "\u0019@ tY\b\u001bE5!7K\u0019\u00115NZTOA<0IWI\u0005Y\u007fQO\u000e\u0016d3EL\fx";
        objectArray[79] = "0\u001ej#*\u0007n@v\u001exW;BgI/\bf\u0019\u000b',ZnDuquH*K";
        objectArray[80] = "r7\u007f6O{4w}; \u0259I1~c\u001cs(5~a\u001f";
        objectArray[81] = "CF5\u0015BDC\u00125\u0017y\u0010B\u0010i\u0016\u0010\u001c{\u001ei\u0006\u0014z\u001a\u000b5G\u001a\u001b\u001e\u000b7Dy";
        objectArray[82] = "X\u001a'+\u000f\u001d\u0007\tf{u\u0015D\u0014#-\t\u0013By5&\u001e\f\u0000H6y\u0015\u00048";
        objectArray[83] = "~DV3J\n0IMwv\u0003mEPi\u001a1:\b\t?v\u0019a\tYb\u0010\u0006rF\f\u000e\u0006X}\\\f\u007f\u001f\u0014cH0~\u0015\u0017:X\tb\t\u0004m9";
        objectArray[84] = "XW2:K'DK!m*pIY'l}#\u0018\rz\u0000\u0013.\u0016Q=:\u0012/\u0014Fs";
        objectArray[85] = "e\u007fHpo%ckT*\u0006rakZ)g\u007f}\r\u001c:7p:5\\xjz\u00062Zx:zg6Zz9\u0019";
        objectArray[86] = "a\u001bqOS9!@.JR\\=HlQ\u00040\u000f\u0018-\u000e]bX\u001c+K[#)[o\t\ncX\u001c ]]=8\u0014bNXdX\u001c+\n\u001d\"<N{\u0000\\3XZq\u0001\n0>EbN_\\a\u001a/ZY>dU{\u000f\u0002\\(Fa\u000b\u0002e4Zr\\c";
        objectArray[87] = "'<_RD=ybCo\u0016m,`R8A3\u007f9>VDb#=^UEj9u";
        objectArray[88] = "H\u007fp\t\u001b\u0001\u0014/m\u0013q2oYN:+jH\u007fp\t\u001b\u0001\u0014/m\u0013";
        objectArray[89] = "Bq\"^e\u0015[,iV\u001cBW#R\u0006f\u001aRsjF$GXOm@$\u0017X.i@&\u0014;";
        objectArray[90] = "Zb}\u0001g-Fdy_[oFu$D\u0003z\\e*S[.K$.Za-Me{?do\u001f\"$^`o\u001d!G";
        objectArray[91] = "oG#jM;y\u001aje4<pVz}X\u000e$\u0016!&4fa\u0012&yUba\u0010%\u001a";
        objectArray[92] = "Pq_-L\"P%_/wb_$\u001a.0r6\u007f\u001b{K\u007fW{\u001byH\u001cPq_-L\"P%_/w";
        objectArray[93] = "\u001dvK(xrC5V#8HJ+T o\u001f\u001dq\u0002~\u0003q\u00188U?9/[%^\u007f";
        objectArray[94] = "i/$4{2ns7?\u00013|\"&%z^3?eeb?7?gf\u0001";
        objectArray[95] = "+J0$qN'Gp{H[6H(*\u001f\u0005m\u0015sF'G<\u001f2~(W>U";
        objectArray[96] = "\u0016\u001c(MG<\u000fP6Y{#\u0007O1D,pV\u001ae(\u000bs\u001bGiY\u0012?\u0005S";
        objectArray[97] = "~\u0011GzrF;J\u0017\u007fJ6B+*\r\f<Ip\f%{I<AI~+L";
        objectArray[98] = "\u0000\u0017Q*\n)OVQN\u00169\u0003\u0006S\"$iNW\u0004N\u0003j\u0002\u0003\b?\u001a&\u001c\u00174<\u0018oN\u0003O#\u00013\u001ef";
        objectArray[99] = "Y\u0001\u0011l\nz\u001fA\u0013ae\u0393bQ\u0010:^z\u001cY\u00039[";
        objectArray[100] = "t&MjW\u007f*xQW\u0005/\u007fz@\u0000Rq(\",(\u001a+vgQg[+";
        objectArray[101] = "r\u0012\u001aX645VX\tvE.D\u001c\u0000.)\u001c\u0013^ZqyK\u0010^\u00017u.P\u0005^2tK";
        objectArray[102] = "M2%P`RMp)\u001b\u000b\u0002\u001c6\u001f\bd\r\r\u0001!\b`\u000e='!\u0000zmL&\u007f\u0000nWO >U\u000b";
        objectArray[103] = "!j\u000b\u0010N-g*\t\u001d!\u0448\u001a8\u000f\u0010S)`8\u0015\u001d\u001f";
        objectArray[104] = "5L\u0014f\u001a56\u0013\u001fn\"b4^\u0003\u001e\u0018~hGC&X<5M\u007f";
        objectArray[105] = "_`x\u00046iKye\u0004GzEf{5;yA@p\b-}^\u0000x\u0006,.Z8w\u0016.d$={N.q\u001e>}\u000f{\u0014";
        objectArray[106] = "R]C0 N\n\u000bFmCC\nN$:'_\u00012G?yK\t\bD98\u001el";
        objectArray[107] = "=\u0019yDK3{Y{I$\u0263\u0006NyGI>=FbQA";
        objectArray[108] = "1\u000bK}\"\r5B\u001clK\u0228_\u0016_hq\tg\u0019Oj;w";
        objectArray[109] = "<\t,mR\u001e4\u001a/h9\u001b8\tI7B\u0001?\u0014s7E\u0011U\u0014|;\u0006\u000be\t|;\u0006`<\t,mR\u001e4\u001a/h9";
        objectArray[110] = "\u0005)4^g2\u0017ht\u000eXu\n\u007f/N$b\u001dK#I$n\u0001\u007f55:k\u0016)5_?rW\u007fN\u0004>q\u001d~sH*r\u001f\u0010";
        objectArray[111] = "\u0003:yedQ\u0000erm\\\u0000\u0006#Tp,\u001cogn%`\u0003\u000ecn'c`";
        objectArray[112] = "!y\u001b\u007f}b\u007f'\u0007B/2*%\u0016\u0015xlz|z3.8#*G&.#z";
        objectArray[113] = "UB\u000fP?\u007fL\u001fDXF*K\u001a\u0003[''W|EHw(\u0010D\u0005\n*\",C\u0003\nz\"MG\u0003\byA";
        objectArray[114] = "\u0001\u000bS+7s\u000e[MiW\u0387?\fC->(\u0005\u000fElkM";
        objectArray[115] = "\u001au1PZJ\u0006s5\u000ef\u000e\nrf\u0012fE\u0001wq\u0000[\t\u0015tsn";
        objectArray[116] = "UdcxP{Sp\u007f\"9.Zz\rrCv_*52\u0001+U\u001624\u0001{Uw64\u0003x6";
        objectArray[117] = "k{QkUZtb\r;0Dtl\n=\\v&!Rk0Nk{P$\bA{y\u001aZ";
        objectArray[118] = "\u0004&e9V[Bfg49\u0207?vdo\u0002[A~wl\u0007";
        objectArray[119] = "-,\u0001Ac>{u\u0013\u0005l@q{\u0011\u0019f,C&VC9@--V\u0007\u007f$\u007f}\\Fn@--\u0017A~1jiU\u0010>@";
        objectArray[120] = "pIoyy.p\u0016cl\u001d$x\r\u001cuy&\u0015\u0014>mp1y\u0013b~{K";
        objectArray[121] = ";=V7\f\b}}T:c\u03e3\u00009G`\n\u0006::A!_";
        objectArray[122] = "m\u001aE\u0006b*n\u001bM\u001c*J1KW\u0004<&\u0003\u001f\u0014[kqT\u001f\u0017\u001671nAT\u000b<qT";
        objectArray[123] = ">CaV\u001e)>B<D\u0013X|\u0016p|\u001b$l\u001b\f\u001dCb:\u0006lK\u0002:uD\f\u0015\u001c&}\u00151Y\b%\u007f{";
        objectArray[124] = " \u00121e=I9^/q\u0001F9H1mz8i\u0012rrbF>K-b?8";
        objectArray[125] = "ED b|.Q]=b\r<SX\u0014\u007fi>UX\"~M4BN&hV7YXO/aiWAu,g(\u0002$";
        objectArray[126] = "^[%&@z\u0002\u00019%=/X\b'%j}\u0000\\|t=&VU/*O{\u0006\b ";
        objectArray[127] = "\u001e{\nK\u0013S\u00151F\u0001z\u0234yj\u0014O\u0015\u0010\u00105\u0007\u000eEj";
        objectArray[128] = "ct(yD-z)cq=x~'1a=\"|4\"u\u0000nh7 \u001b";
        objectArray[129] = "aP\u001a\u00148`.\u0011\u001ap$pbA\u0018\u001c\u0016#&\u001d@p3v%\u0010\u001a\u000b,oy@\u007f";
        objectArray[130] = "G7:L\u0016Q\u0019i&qD\u0001Lk7&\u0013^\u00107[H\u0013\u001aZp:\n\u0011\u0002Gc";
        objectArray[131] = "y@Hp>k;BPm-\n.\u0018_o-]yH\n7Ax-@Br#np\tM";
        objectArray[132] = "m;\r\u00043Np%\u001bN\u000b\u001a\u0014-\nRe\u000fny\u0012\\16~8\u001bR2L* \u0015\u0006\u000b";
        objectArray[133] = "W'2B\u0007H\u0011g0Oh\u0230lgq_\nZR~,\u0014\u0002";
        objectArray[134] = "\\\u0002l L]YM8u\u0017?\u0000P/+\u0011S2\u0004ltI\u0000e\u0004hp\bA\u0001V8zIPe";
        objectArray[135] = "l\u0007W[rG1W\nT\u0011[l\u0012*^zU\u000b\u0013Y]pZk\u0016^Vt5:\u000e\u0019M\u007f\bv\u001a\u001aO\u0011";
        objectArray[136] = "5<]}.dui\u0017g\u0011jaUA=p26d\u001fcl";
        objectArray[137] = "R6%: \u001e\u0014v'7O\u04a6i0$os\u0016\b4$mpu";
        objectArray[138] = "\\\u0016\u0019J{=\u001aV\u001bG\u0014,g\u001f\bGxh\u000bR\u001aUp";
        Object[] objectArray2 = objectArray;
        objectArray[139] = "G\u0005R\u0015l\u001dGG^^\u0007Y\u0016\u0001hMhB\u00076VMlA7\u0010VEv\"F\u0011\bEb\u0018E\u0017I\u0010\u0007\u0013\u001d\u0003HB:_\t\u0000J,";
    }

    private static Class calcClass_321(long l, long l2) {
        Class<?> clazz = null;
        int n = FastUse.calcInt_373(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FastUse.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_963(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_964(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_965(long l, long l2) {
        int n = FastUse.calcInt_373(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = FastUse.calcClass_321(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FastUse.calcClass_321(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FastUse.calcField_963(clazz3, string2, clazz2)) != null) {
                    FastUse.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FastUse.calcField_964(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FastUse.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FastUse.calcClass_321(280017169263272L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_963(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_964(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_965(long l, long l2) {
        int n = FastUse.calcInt_373(l, l2);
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
                clazz3 = FastUse.calcClass_321(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FastUse.calcClass_321(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FastUse.calcMethod_963(clazz, string, clazz2, n2, classArray2)) != null) {
                        FastUse.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FastUse.calcClass_321(280017169263272L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FastUse.calcMethod_964(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FastUse.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FastUse.calcClass_321(280017169263272L, 0L);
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

    private static MethodHandle calcMethodHandle_321(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'E' || c == 'e' || c == 'Q' || c == '\u00c7') {
                field = FastUse.calcField_965(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FastUse.calcMethod_965(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_399(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FastUse.calcMethodHandle_321(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_424(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FastUse.class, "calcObject_398", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FastUse.class, "calcObject_399", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

