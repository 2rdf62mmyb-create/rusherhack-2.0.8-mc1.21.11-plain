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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.NameTagItem;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.EntityTypeStringData;
import org.rusherhack.client.impl.EntityTypeUtil2;
import org.rusherhack.client.impl.Mode14;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoNametag
extends ToggleableModule {
    private final NumberSetting<Float> numberSetting;
    private final EnumSetting<Mode14> enumSetting;
    private final BooleanSetting booleanSetting;
    private final ListSetting<EntityType<?>> listSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting_1;
    private final NumberSetting<Integer> numberSetting_2;
    private final Timer timer;
    private int intValue;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final ListSetting<EntityType<?>> listSetting_1;
    private final BooleanSetting booleanSetting_4;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Subscribe
    public void setEventUpdate(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[DOLOOP], 5[UNCONDITIONALDOLOOP]], but top level block is 6[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    @Override
    public void onEnable() {
        long l = longValue ^ 0x746D026CD35L;
        this.intValue = -1;
    }

    private static /* synthetic */ boolean lambda$onUpdate$3(ItemStack class_17992) {
        long l = longValue ^ 0x75A912D12AECL;
        int n = VoidUtil8.getInt_79();
        ItemStack class_17993 = class_17992;
        boolean bl = class_17993.method_7909() instanceof NameTagItem;
        if (n != 0) {
            DataComponentType class_93312;
            ItemStack class_17994;
            if (bl && ((DataComponentHolder)(class_17994 = class_17992)).method_58694(class_93312 = DataComponents.CUSTOM_NAME) != null) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0xF563BCF2E26L;
        return this.enumSetting.getDisplayValue();
    }

    public AutoNametag() {
        block12: {
            EntityTypeStringData entityTypeStringData;
            Iterator iterator;
            Iterator iterator2;
            AutoNametag autoNametag;
            block9: {
                EntityTypeUtil2 entityTypeUtil2;
                block11: {
                    boolean bl;
                    EntityTypeUtil2 entityTypeUtil22;
                    block10: {
                        long l = longValue ^ 0x217F6B5A9713L;
                        autoNametag = iterator2;
                        long cfr_ignored_0 = 0x27E966684A16573AL ^ l;
                        long cfr_ignored_1 = 0x2213A9BD330D156CL ^ l;
                        super("AutoNametag", "Automatically rename entities nearby", ModuleCategory.MISC);
                        AutoNametag autoNametag2 = autoNametag;
                        long cfr_ignored_2 = 0x15B0EDF612F40C2CL ^ l;
                        autoNametag.enumSetting = new EnumSetting<Mode14>("Mode", Mode14.WHITELIST);
                        AutoNametag autoNametag3 = autoNametag;
                        long cfr_ignored_3 = 0x145CF22E94E5E712L ^ l;
                        EntityType[] class_1299Array = new EntityType[3 >> 1];
                        class_1299Array[3 >> 2] = EntityType.WITHER;
                        autoNametag2.listSetting = new EntityTypeListSetting("Whitelist", class_1299Array).setVisibility(() -> {
                            long l = longValue ^ 0x59B39107928EL;
                            return ((Mode14)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode14.WHITELIST);
                        });
                        AutoNametag autoNametag4 = autoNametag;
                        long cfr_ignored_4 = 0x402D59E2C84D195AL ^ l;
                        EntityType[] class_1299Array2 = new EntityType[3];
                        class_1299Array2[3 >> 2] = EntityType.BLOCK_DISPLAY;
                        class_1299Array2[2 ^ 3] = EntityType.ITEM_DISPLAY;
                        class_1299Array2[2] = EntityType.TEXT_DISPLAY;
                        autoNametag4.listSetting_1 = new EntityTypeListSetting("Blacklist", class_1299Array2).setVisibility(() -> {
                            long l = longValue ^ 0x6271A7909B10L;
                            return ((Mode14)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode14.BLACKLIST);
                        });
                        AutoNametag autoNametag5 = autoNametag;
                        AutoNametag autoNametag6 = autoNametag;
                        long cfr_ignored_5 = 0x365EE91374ED2A26L ^ l;
                        long cfr_ignored_6 = 0x1687464B8746CFFFL ^ l;
                        autoNametag6.booleanSetting_2 = new BooleanSetting("IgnoreNamed", "Ignore all named entities", (4 ^ 5) != 0);
                        AutoNametag autoNametag7 = autoNametag;
                        long cfr_ignored_7 = 0x7C341811D1343F9BL ^ l;
                        long cfr_ignored_8 = 0x4F680128C093291DL ^ l;
                        autoNametag5.numberSetting_2 = new NumberSetting<Integer>("Delay", 3 >> 2, 3 >> 2, 20);
                        AutoNametag autoNametag8 = autoNametag;
                        long cfr_ignored_9 = 0x70A721B06615C1F9L ^ l;
                        autoNametag7.numberSetting_1 = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(0.1f), Float.valueOf(6.0f));
                        AutoNametag autoNametag9 = autoNametag;
                        long cfr_ignored_10 = 0x5B740C345388218BL ^ l;
                        long cfr_ignored_11 = 0x91222F0D7DD88E4L ^ l;
                        autoNametag5.booleanSetting_3 = new BooleanSetting("Swap", "Automatically swaps to nametags", 3 >> 1);
                        AutoNametag autoNametag10 = autoNametag;
                        long cfr_ignored_12 = 0x2C361DF893D82094L ^ l;
                        long cfr_ignored_13 = 0x20020D57D202EA17L ^ l;
                        autoNametag5.booleanSetting_1 = new BooleanSetting("Silent", "Swap server side only", (2 ^ 3) != 0);
                        AutoNametag autoNametag11 = autoNametag;
                        long cfr_ignored_14 = 0x73A546DC9E5EA2B9L ^ l;
                        long cfr_ignored_15 = 0x30E3D5426A95D7EFL ^ l;
                        autoNametag5.booleanSetting_4 = new BooleanSetting("Return", "Returns to the previous item you were holding", 3 >> 1).setVisibility(() -> {
                            long l = longValue ^ 0x520A7CC0E105L;
                            int n = VoidUtil8.getInt_78();
                            boolean bl = (Boolean)this.booleanSetting_1.getValue();
                            if (n == 0) {
                                if (!bl) {
                                    return (2 ^ 3) != 0;
                                }
                                bl = false;
                            }
                            return bl;
                        });
                        int n = VoidUtil8.getInt_78();
                        AutoNametag autoNametag12 = autoNametag;
                        long cfr_ignored_16 = 0xDB382A6CAB3428FL ^ l;
                        autoNametag12.booleanSetting = new BooleanSetting("Rotate", (2 ^ 3) != 0);
                        AutoNametag autoNametag13 = autoNametag;
                        long cfr_ignored_17 = 0x5E7FEDD53901B3C6L ^ l;
                        autoNametag12.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
                        AutoNametag autoNametag14 = autoNametag;
                        autoNametag.timer = new Timer();
                        autoNametag.intValue = -1;
                        Setting[] settingArray = new Setting[2];
                        settingArray[5 >> 3] = autoNametag.booleanSetting_1;
                        settingArray[4 ^ 5] = autoNametag.booleanSetting_4;
                        autoNametag.booleanSetting_3.addSubSettings(settingArray);
                        Setting[] settingArray2 = new Setting[4 ^ 5];
                        settingArray2[5 >> 3] = autoNametag.numberSetting;
                        autoNametag.booleanSetting.addSubSettings(settingArray2);
                        long cfr_ignored_18 = 0x18611F9CBE8E75CAL ^ l;
                        Setting[] settingArray3 = new Setting[8];
                        settingArray3[3 & 4] = autoNametag.enumSetting;
                        settingArray3[5 >> 2] = autoNametag.listSetting;
                        settingArray3[2] = autoNametag.listSetting_1;
                        settingArray3[3] = autoNametag.booleanSetting_2;
                        settingArray3[4] = autoNametag.booleanSetting_3;
                        settingArray3[5] = autoNametag.booleanSetting;
                        long cfr_ignored_19 = 0x7D8BDECCD053F927L ^ l;
                        settingArray3[6] = autoNametag.numberSetting_1;
                        long cfr_ignored_20 = 0x44497B1CA8D49FDBL ^ l;
                        settingArray3[7] = autoNametag.numberSetting_2;
                        autoNametag.registerSettings(settingArray3);
                        long cfr_ignored_21 = 0x3C56484CEB51E9C8L ^ l;
                        long cfr_ignored_22 = 0x55AB9A2EF70B10BFL ^ l;
                        EntityTypeUtil2 entityTypeUtil23 = new EntityTypeUtil2("autonametag", "whitelist");
                        int n2 = n;
                        long cfr_ignored_23 = 0xDD931EC8BD0A9B2L ^ l;
                        long cfr_ignored_24 = 0x2B8363339B12ED99L ^ l;
                        entityTypeUtil22 = new EntityTypeUtil2("autonametag", "blacklist");
                        bl = entityTypeUtil23.getFile().exists();
                        if (n2 != 0) break block10;
                        if (bl) {
                            EntityTypeUtil2 entityTypeUtil24 = entityTypeUtil23;
                            entityTypeUtil24.read(entityTypeUtil24);
                            iterator2 = entityTypeUtil24.getList().iterator();
                            iterator = iterator2;
                            while (iterator.hasNext()) {
                                entityTypeStringData = (EntityTypeStringData)iterator2.next();
                                iterator = iterator2;
                                EntityTypeStringData entityTypeStringData2 = entityTypeStringData;
                                autoNametag.listSetting.add(entityTypeStringData2.getclass_1299());
                                if (n2 == 0) {
                                    continue;
                                }
                                break block9;
                            }
                        }
                        entityTypeUtil2 = entityTypeUtil22;
                        if (n2 != 0) break block11;
                        bl = entityTypeUtil2.getFile().exists();
                    }
                    if (!bl) break block12;
                    EntityTypeUtil2 entityTypeUtil25 = entityTypeUtil22;
                    entityTypeUtil2 = entityTypeUtil25;
                    entityTypeUtil25.read(entityTypeUtil25);
                }
                iterator = entityTypeUtil2.getList().iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (iterator3.hasNext()) {
                entityTypeStringData = (EntityTypeStringData)iterator2.next();
                iterator3 = iterator2;
                EntityTypeStringData entityTypeStringData3 = entityTypeStringData;
                autoNametag.listSetting_1.add(entityTypeStringData3.getclass_1299());
            }
        }
    }

    @Override
    public void onDisable() {
        block3: {
            int n;
            block5: {
                int n2;
                block4: {
                    Object object;
                    block2: {
                        long l = longValue ^ 0x28EA2E05C814L;
                        n2 = VoidUtil8.getInt_78();
                        Minecraft class_3102 = Globals.Minecraft;
                        object = class_3102.player;
                        if (n2 != 0) break block2;
                        if (object == null) break block3;
                        object = this.booleanSetting_4.getValue();
                    }
                    n = ((Boolean)object).booleanValue();
                    if (n2 != 0) break block4;
                    if (n == 0) break block3;
                    n = this.intValue;
                }
                if (n2 != 0) break block5;
                if (n == -1) break block3;
                n = this.intValue;
            }
            InventoryUtils.setHotbarSlot(n);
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
                        AutoNametag.longValue = VectorUtil.calcUtil3_2(-6370038227378920129L, -5571578273809419580L, MethodHandles.lookup().lookupClass()).calcLong_10(55528457273802L);
                        AutoNametag.listOfObject = new Object[131];
                        AutoNametag.listOfString_2 = new String[131];
                        AutoNametag.doVoid_416();
                        AutoNametag.map = new HashMap<K, V>(13);
                        var11 = AutoNametag.longValue ^ 56988953876699L;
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
                        var20_3 = new String[21];
                        var18_4 = 0;
                        var17_5 = "\u00f6\u001d\u00f7\u00b2b\u00dd\u00c0\u00dc\u008b\u00f0\u00fc\u0014g\u0081\u0011\u0012\u0018\u00ba\u00bf\u00eb\u00c6\u00fc\u001e\u00b7\u00e6\u00bfa\u000e-g\u0014L\u00ae\u00e9\n\u00ec6\u00a3\u008b`\u001d0\u00b5\u0015\u0082\u00cf{\u00f6\u00dc;\u00e0\u00b0|\u00b6\u00a87\u00c2\u0090\u00c5wT\u0099~\u0000\u00ad\u00ebo\u00f66b\u00e1\u00ad\u008e\u00ba\u00da\u0013\u008d\u0096\r\u00e7\u00e8\u00c30o\u001d'9\u00d6\"\u00cc \u00cb\t{\u00c2 \u00ba\u00cc\u0007\u00af\u009asz\u00b7\u00b2\u00eb\u0089Tx*\u00f8\u00d7\u0094R \u00f5\u0081\u00c4\u0000VM\u001d\u00ec\u0010\u00de\u00ebx\u00acQ\u00d4\u00d3\u001c\u00a6G\u00f4)H\u00f5\u00ebg\u0010\u007fA\u00beNL\u00fb\u00c2\u0090r\u00ceN\u00c1btY\u007f \u00f9\r\u00d4+\u00a1\u00a8\u00d1\u0005\u009eTQv\u0096\u00d5@\f&\u00ab\u00d0o\u009f\u00aba\u00ab`\u00f1W)M\u00ac\u00e8t \u009fRO>\u00ab\u00a5\u00c4L\u0012\u00e1i\u00ed\u00ef\u0007\u0080\u0090%+\u001f`\u00dc\u00d7.8.\u0094\u00cd\u00beM\u00dd\u0005\u0011\u0010(\u00ae\u00b0\u0098\u00b1\u00ca!L\u0019\u008eW~\u00a4e\u00d8\u00bd(\u008c\u00a6\u00f8\u00e4\u00b9\u00fe\u00fc\u00c5\u00bf\u0007\u00be\u00b8\u00d7\u00a7\u00e5\u00bd\u00f9\u0081;\u0090\u00ba\u00a85\u0018L\u00c6\u0016\u0087\u001b\u00f5OD\u00fe-w\u001d\u00ff\u00b2\b\u000e +\u0087\u0005\u0016i\u0091\u00b0\u00ef\u00f8\u00b9\u009d\u00a4\u00e2pX\u00ac\u00b1\u00ea\u00b1:V\u0010k\u0088q\u00a9B\u00a4\u001b\u00c6\u0000\u0019\u00101(\u00bc8\u0001dr}f\u00a1\u0091r\u00d6\u00cc\u00c7\u00bb\u0010\u00c6\u00d2\u007fR\u00cc\u00b7\t\u00ac\u0097y\u00a5\u001b\u0001\u00bfM\u0094 \u00bc\u00d8y\u0094\"'Q=\u0094\u00d3~\u00f1\u00b0\u00ef\u00c9\u0001\u0089\u00a9\u00d2'\u007f\u00e8\u0096\u00d5\u00e3\b6\u00a0\u00f1M\rB\u0010\u00b79\u00d3\u0098\u00de?\u001d\u0093\u008c>\u0090ql\u00c7\u00e7\u00f0P\u00fe\u00ae\u00d7\u000b\u00bb*\u009f\u00d2\u00c7\u009309v\u00f1\u00f6S,\u00ad\u0012\u00f0\u0083Fs\u007f\u00e4]\u00ca^\u000b\u0092\u00da\u0003\u00d3\u00ba\u0011\u009d\u00e0Q\u0007l\u00abf\u001a\u00d6\u0003\u009b'\u0011\tE\u000f\u00c5-b+\u00be\u008c?\u0080v3\u00884\u00e1M!\u00e0\u0096\u00e1\u0004P\u00beE\u00b7\u00dde\u0017p\u00bc\u0017\u0010\"C\u00fcX\u00816Wf\u001d\u008f\u00cf\u00be\u0003\u00d8\u00bb:8c\u00c0\u00b0,@\u00d0*\u00db\u00f3\u00a6Z\u00d5}4!s\u00c3\u00ce\u00eb\u00beq\u00a0\u0001Q\u00cf\u00ba\u00c0N\u008d&%J|\u0017\u00c68\u00aa\u0082\r{\"\u00c8\u00dd\u0019\u00d5#(;\u00c0\u00da\u00d1\u00ce\u009f\u00da\u00a4r |P\u00e7\u00e5\u0011LC\u00ceT\u00b7\u00d7\u00eaq\u00c8\u00e3D\u00ce\f\u001b\u00b7\u00e5\u001d\u00e3v\u00b1\u009e\u0090j\u00eb\u001c*,";
                        var19_6 = "\u00f6\u001d\u00f7\u00b2b\u00dd\u00c0\u00dc\u008b\u00f0\u00fc\u0014g\u0081\u0011\u0012\u0018\u00ba\u00bf\u00eb\u00c6\u00fc\u001e\u00b7\u00e6\u00bfa\u000e-g\u0014L\u00ae\u00e9\n\u00ec6\u00a3\u008b`\u001d0\u00b5\u0015\u0082\u00cf{\u00f6\u00dc;\u00e0\u00b0|\u00b6\u00a87\u00c2\u0090\u00c5wT\u0099~\u0000\u00ad\u00ebo\u00f66b\u00e1\u00ad\u008e\u00ba\u00da\u0013\u008d\u0096\r\u00e7\u00e8\u00c30o\u001d'9\u00d6\"\u00cc \u00cb\t{\u00c2 \u00ba\u00cc\u0007\u00af\u009asz\u00b7\u00b2\u00eb\u0089Tx*\u00f8\u00d7\u0094R \u00f5\u0081\u00c4\u0000VM\u001d\u00ec\u0010\u00de\u00ebx\u00acQ\u00d4\u00d3\u001c\u00a6G\u00f4)H\u00f5\u00ebg\u0010\u007fA\u00beNL\u00fb\u00c2\u0090r\u00ceN\u00c1btY\u007f \u00f9\r\u00d4+\u00a1\u00a8\u00d1\u0005\u009eTQv\u0096\u00d5@\f&\u00ab\u00d0o\u009f\u00aba\u00ab`\u00f1W)M\u00ac\u00e8t \u009fRO>\u00ab\u00a5\u00c4L\u0012\u00e1i\u00ed\u00ef\u0007\u0080\u0090%+\u001f`\u00dc\u00d7.8.\u0094\u00cd\u00beM\u00dd\u0005\u0011\u0010(\u00ae\u00b0\u0098\u00b1\u00ca!L\u0019\u008eW~\u00a4e\u00d8\u00bd(\u008c\u00a6\u00f8\u00e4\u00b9\u00fe\u00fc\u00c5\u00bf\u0007\u00be\u00b8\u00d7\u00a7\u00e5\u00bd\u00f9\u0081;\u0090\u00ba\u00a85\u0018L\u00c6\u0016\u0087\u001b\u00f5OD\u00fe-w\u001d\u00ff\u00b2\b\u000e +\u0087\u0005\u0016i\u0091\u00b0\u00ef\u00f8\u00b9\u009d\u00a4\u00e2pX\u00ac\u00b1\u00ea\u00b1:V\u0010k\u0088q\u00a9B\u00a4\u001b\u00c6\u0000\u0019\u00101(\u00bc8\u0001dr}f\u00a1\u0091r\u00d6\u00cc\u00c7\u00bb\u0010\u00c6\u00d2\u007fR\u00cc\u00b7\t\u00ac\u0097y\u00a5\u001b\u0001\u00bfM\u0094 \u00bc\u00d8y\u0094\"'Q=\u0094\u00d3~\u00f1\u00b0\u00ef\u00c9\u0001\u0089\u00a9\u00d2'\u007f\u00e8\u0096\u00d5\u00e3\b6\u00a0\u00f1M\rB\u0010\u00b79\u00d3\u0098\u00de?\u001d\u0093\u008c>\u0090ql\u00c7\u00e7\u00f0P\u00fe\u00ae\u00d7\u000b\u00bb*\u009f\u00d2\u00c7\u009309v\u00f1\u00f6S,\u00ad\u0012\u00f0\u0083Fs\u007f\u00e4]\u00ca^\u000b\u0092\u00da\u0003\u00d3\u00ba\u0011\u009d\u00e0Q\u0007l\u00abf\u001a\u00d6\u0003\u009b'\u0011\tE\u000f\u00c5-b+\u00be\u008c?\u0080v3\u00884\u00e1M!\u00e0\u0096\u00e1\u0004P\u00beE\u00b7\u00dde\u0017p\u00bc\u0017\u0010\"C\u00fcX\u00816Wf\u001d\u008f\u00cf\u00be\u0003\u00d8\u00bb:8c\u00c0\u00b0,@\u00d0*\u00db\u00f3\u00a6Z\u00d5}4!s\u00c3\u00ce\u00eb\u00beq\u00a0\u0001Q\u00cf\u00ba\u00c0N\u008d&%J|\u0017\u00c68\u00aa\u0082\r{\"\u00c8\u00dd\u0019\u00d5#(;\u00c0\u00da\u00d1\u00ce\u009f\u00da\u00a4r |P\u00e7\u00e5\u0011LC\u00ceT\u00b7\u00d7\u00eaq\u00c8\u00e3D\u00ce\f\u001b\u00b7\u00e5\u001d\u00e3v\u00b1\u009e\u0090j\u00eb\u001c*,".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = AutoNametag.calcString_280(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = ">\u00b9\u00d3\u00c9\u009b\u0011&vP\u0018\u001e\u000f\u00c2\u00e8ky\u00a6X\u0089\u00cbm\u0005z3\u009c\u009bPpSbh\u00ad\u0018]\u00c8\u0090\u00f4\u00fb\u00cf\u0092\u00f1y\u00ed\u0013\u0089\u00de+\u00e6\u001f\u0084\u00e5\u0005\u008e@\u00dc< W\u0089\u00e3\u00e3w\u00a7h\u00ea\u00e1\u00acG,xF\r\u00eaH6\u001f\u00a5r\u00b6\u0085\u00edZU>\u00e4Rd\u0092\u0007";
                            var19_6 = ">\u00b9\u00d3\u00c9\u009b\u0011&vP\u0018\u001e\u000f\u00c2\u00e8ky\u00a6X\u0089\u00cbm\u0005z3\u009c\u009bPpSbh\u00ad\u0018]\u00c8\u0090\u00f4\u00fb\u00cf\u0092\u00f1y\u00ed\u0013\u0089\u00de+\u00e6\u001f\u0084\u00e5\u0005\u008e@\u00dc< W\u0089\u00e3\u00e3w\u00a7h\u00ea\u00e1\u00acG,xF\r\u00eaH6\u001f\u00a5r\u00b6\u0085\u00edZU>\u00e4Rd\u0092\u0007".length();
                            var16_7 = 56;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = AutoNametag.calcString_280(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                AutoNametag.listOfString = var20_3;
                AutoNametag.listOfString_1 = new String[21];
                AutoNametag.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "\u00d1A\u00c2\u0089\u00e8HW\u00fb\u00100wVP\u0013\u0083\u00f9\u00b1;\u00b3\u00d97\u00b2O\u00ff\u0017\u00a3\u00c7\u0086t\u0003\r]Z!\u00c3\u00e5\u0018\u009b\u008a*R\u001cQ\u009fF?\u0014\u00f4";
                var5_15 = "\u00d1A\u00c2\u0089\u00e8HW\u00fb\u00100wVP\u0013\u0083\u00f9\u00b1;\u00b3\u00d97\u00b2O\u00ff\u0017\u00a3\u00c7\u0086t\u0003\r]Z!\u00c3\u00e5\u0018\u009b\u008a*R\u001cQ\u009fF?\u0014\u00f4".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0006HW\u00ea\u00d4d|2L\\]\u0005\u00e4\u00a2Z;";
                    var5_15 = "\u0006HW\u00ea\u00d4d|2L\\]\u0005\u00e4\u00a2Z;".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        AutoNametag.listOfLong = var6_12;
        AutoNametag.listOfInteger = new Integer[8];
        AutoNametag.listOfString[0] = "AtR\u009d\rvu\u00fd";
        AutoNametag.listOfString[16] = "\u00dc\u00e8L\u00f0\u00f9\u00d0\u0084.";
        AutoNametag.listOfString_2[3] = "java/lang/Integer";
        AutoNametag.listOfString_2[20] = "java/lang/Void";
        AutoNametag.listOfString_2[23] = "java/lang/Boolean";
        AutoNametag.listOfString_2[31] = "java/lang/Float";
        AutoNametag.listOfString_2[52] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_195(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_280(byte[] byArray) {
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

    private static String calcString_281(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x58FD;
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
            AutoNametag.listOfString_1[n2] = AutoNametag.calcString_280(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_468(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoNametag.calcString_281(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_510(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_456(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6DCD;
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
            AutoNametag.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_457(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoNametag.calcInt_456(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_511(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_458(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 5;
            case 2 -> 28;
            case 3 -> 40;
            case 4 -> 63;
            case 5 -> 23;
            case 6 -> 11;
            case 7 -> 17;
            case 8 -> 6;
            case 9 -> 10;
            case 10 -> 29;
            case 11 -> 20;
            case 12 -> 61;
            case 13 -> 21;
            case 14 -> 26;
            case 15 -> 39;
            case 16 -> 36;
            case 17 -> 27;
            case 18 -> 55;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 42;
            case 22 -> 33;
            case 23 -> 0;
            case 24 -> 43;
            case 25 -> 58;
            case 26 -> 35;
            case 27 -> 51;
            case 28 -> 59;
            case 29 -> 2;
            case 30 -> 45;
            case 31 -> 4;
            case 32 -> 16;
            case 33 -> 24;
            case 34 -> 38;
            case 35 -> 60;
            case 36 -> 54;
            case 37 -> 46;
            case 38 -> 52;
            case 39 -> 37;
            case 40 -> 44;
            case 41 -> 41;
            case 42 -> 9;
            case 43 -> 34;
            case 44 -> 3;
            case 45 -> 19;
            case 46 -> 48;
            case 47 -> 8;
            case 48 -> 30;
            case 49 -> 49;
            case 50 -> 57;
            case 51 -> 14;
            case 52 -> 50;
            case 53 -> 12;
            case 54 -> 13;
            case 55 -> 1;
            case 56 -> 62;
            case 57 -> 31;
            case 58 -> 47;
            case 59 -> 7;
            case 60 -> 53;
            case 61 -> 18;
            case 62 -> 32;
            default -> 25;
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
        AutoNametag.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_416() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "OnX[LlStZ\u0007VxCw\u0011\u0016RpErK[WtPp\u0011\u0164";
        objectArray[1] = "Sq\u0004:\u000b\u0004Sq\u0013f\u0007\u000bI:\u0013x\u0007\u001eNKA!W";
        objectArray[2] = "&Y\n\nq\u0007:C\bVk\u0013*@CGo\u001b,E\u0019\nj\u001f9GC\u0358";
        objectArray[3] = Integer.TYPE;
        AutoNametag.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "e/\u007f+UAe/hwYN\u007fdhiY[x\u0015:2\u0001\u0011";
        objectArray[5] = "H\u000f\u001c$\u0014[H\u000f\u000bx\u0018TRD\u000bf\u0018AU5Q9J\u0003";
        objectArray[6] = "JsKF\u0004YA|Z\teWJw^S";
        objectArray[7] = "mo/9\u0001Dmo8e\rKw$8{\r^pUb$_\u0019";
        objectArray[8] = "Mj+\u001f\u0005!Mj<C\t.W!<]\t;PPn\u0006Qz";
        objectArray[9] = "$so06R$sxl:]>8xr:H9I*,b\f";
        objectArray[10] = "U\n\u000es@~U\n\u0019/LqOA\u00191LdH0Ko\u0014.";
        objectArray[11] = "b7\"\u0011Jqb75MF~x|5SFk\u007f\re\u000e\u0017";
        objectArray[12] = " 8z6@2 8mjL=:smtL(=\u00029,\u001b";
        objectArray[13] = "2|\u0007@*^.f\u0005\u001c0J>eN\r7Y8 \u0013\u000b,_4`\u0007@\u000bN)z\t\u0000?";
        objectArray[14] = "\u0015\\\u0000%=\u000e\u0015\\\u0017y1\u0001\u000f\u0017\u0017g1\u0014\bfF>fV";
        objectArray[15] = "2j.a%s.p,=?g>sg,8t86:*#r4v.a\u0015i2t,.9U8l=&9a";
        objectArray[16] = "d$\u0017;\u0016#d$\u0000g\u001a,~o\u0000y\u001a9y\u001eR\"Iy";
        objectArray[17] = "{.HN?\r{._\u00123\u0002ae_\f3\u0017f\u0014\rWaQ";
        objectArray[18] = "Q\u000f}#\n<O\u0007glm=^\u001cj6K;";
        objectArray[19] = "\u0006fK\u0004!\u001c\u001a|IX;\b\n\u007f\u0002I?\u0000\fzX\u00042\u0019\u0000:Y^:\u0005\u001a:eD%\f\u0007`CX*<\u001d}@Y";
        objectArray[20] = Void.TYPE;
        AutoNametag.listOfString_2[20] = "java/lang/Void";
        objectArray[21] = "&ZP\rE>:@RQ_**C\u0019@X9,\u0006DFC? FP\ry>$JRQd.=\\^MP";
        objectArray[22] = "$GH\u000e\u0001.8]JR\u001b:(^\u0001C\u001f2.[[\u000e\u001a6;Y\u0001\u01b9";
        objectArray[23] = Boolean.TYPE;
        AutoNametag.listOfString_2[23] = "java/lang/Boolean";
        objectArray[24] = "6$\u0019\u0007y\u001f=+\bH\u001e\u001d( \b\u0003%";
        objectArray[25] = "?ueh0\u0005#og4*\u00113l,%-\u00025)q#6\u00049ieh\u000e\u0019#sQ#6\u00049ie";
        objectArray[26] = "IJ~l -BEo#L.LGml`";
        objectArray[27] = "!8P&5\u001e?0JiW\u00028-";
        objectArray[28] = "E\r^`\u001a^Y\u0017\\<\u0000JI\u0014\u0017-\u0004BO\u0011M`\t[CQk;\u001bCO\rq/\u000b@k/p";
        objectArray[29] = "\u001e\u0017m\u0007U\u000b\u0002\ro[O\u001f\u0012\u000e$JK\u0017\u0014\u000b~\u0007F\u000e\u0018KyPT\n\u0014\b$`u\u0011\u0005\u0004~@H\u0010<\u0004dH@\u001b\u0003";
        objectArray[30] = "2\u0000{\f\u001b\u0011.\u001ayP\u0001\u0005>\u00192A\u0005\r8\u001ch\f\b\u00144\\iV\u0000\b.\\KM\u001b\b9'hK\u0005\u0017";
        objectArray[31] = Float.TYPE;
        AutoNametag.listOfString_2[31] = "java/lang/Float";
        objectArray[32] = "4R\u001b\\9'(H\u0019\u0000#38KR\u0011$ >\u000e\t\u0006\">(\u000e(\u001b&7)";
        objectArray[33] = "2\u0016\u0014,I\b2\u0016\u0003pE\u0007(]\u0003nE\u0012/,Q0\u0012Y";
        objectArray[34] = "|Lhn\u0010C`Vj2\nWpU!#\u000e_vP{n\u00a8";
        objectArray[35] = "'l`o45,cq I-?dxi";
        objectArray[36] = ":E*#oo&_(\u007fu{6\\cnrh0\u0019>hin<Y*#Xt Z\u001ehin<Y*";
        objectArray[37] = "aO-(~gj@<g\u0016gdO/";
        objectArray[38] = "c`|yn:\u007fz~%t.oy54p&i|oy}?e<\\;s-m~h";
        objectArray[39] = "}\u0007c>\u000f\u0016c\u000fyqG\u0016y\u0005a6N\r96g:E\nt\u0007a:";
        objectArray[40] = "`OhZ&jIvt@$6SbdCo'Tqb\u00062!OwnF&jhfs\\(*\\8";
        objectArray[41] = "\b\u0007=)jy\u0014\u001d?upm\u0004\u001etdte\u0002\u001b.)qa\u0017\u0019tu}b\u0003\u0010()\u0539";
        objectArray[42] = "N_x\u0001\u001e4REz]\u0004 BF1L\u0000(DCk\u0001\r1H\u0003yJ\r5T_z\u0001\u0001.EXsJB\fNIjC\t\u0002@YzH\u00033X";
        objectArray[43] = "\u000fE\u000e\u000f\u001dV\u0013_\fS\u0007B\u0003\\GB\u0003J\u0005Y\u001d\u000f\u000eS\t\u0019\u001cHAT\tY\rN\u0018\r7^\u0007E\u0000T6^\fV'B\u000eS\u0005D\u001da\u0001D\f";
        objectArray[44] = "e\u0004s9\u00175y\u001eqe\r!i\u001d:t\t)o\u0018`9\u00040cXwx\u000b&c\u0011:]\u0016/d5{y\u0003)m\u0003fv\u0011)e\u0018";
        objectArray[45] = "\u001bT\u0013I^w\u0007N\u0011\u0015Dc\u0017MZ\u0004Cp\u0011\b\u0007\u0002^k\u0015J\u001d\u001dI,=u\u0011\u0015Ec\u0018O\u000e\u0006Nn\u0011";
        objectArray[46] = ")D 52+7L:zz+-F\"=s0mg9;p;\"K\u0005!l./L3&";
        objectArray[47] = "_\u001dr\u000f%3C\u0007pS?'S\u0004;B;/U\u0001a\u000f66YAsD62E\u001dp\u000f:)T\u001ayDy\u000b_\u000b`M2";
        objectArray[48] = "*\n-\u000f\u0014\u0018\u000331\u0015\u0016D\u0019'!\u0016]U\u001e4'S\u0000S\u00052+\u0013\u0014\u0018\"#6\t\u001aX\u0016}";
        objectArray[49] = "=\u0005E\f5\u0015!\u001fGP/\u00011\u001c\fA+\t7\u0019V\f&\u0010;YAM)\u0006;\u0010\fa(\u000e4\u001eEW5\u0001&\u001eML";
        objectArray[50] = "\u001dK\u0004@@0\u0018\u00044H\u0002<";
        objectArray[51] = "\u0013T\u0011}t|\u000fN\u0013!nh\u001fMX0j`\u0019H\u0002}od\fJX\u02d3";
        objectArray[52] = Double.TYPE;
        AutoNametag.listOfString_2[52] = "java/lang/Double";
        objectArray[53] = "\u0019\u0012}SX8\u0005\b\u007f\u000fB,\u0015\u000b4\u001eF$\u0013\u000enSC \u0006\f4\u0103";
        objectArray[54] = "Y+\u0004*H&P9\u00179w \u0004,\"=\u001d\u0012\u0005<\u0005!\u0011&\u0013@\t&GpT-E2\b\"h-G\"\u000b7V#I{FI";
        objectArray[55] = "\u0007.\u000fx.)\u0011#O\u007fB4\u00016Ms\u0005$hh^n9#P+S#<J\u0007.\u000fx.)\u0011#O\u007fB";
        objectArray[56] = "IE>\u001ezX\u0003_>Z\u0010Z\u001fR0\u0004|hO\u001enR,?IV0\u0006/UBN2\u001c\u0010\u0003CK!\u0002o^\u001cT.c";
        objectArray[57] = "&\u0014mF4O/\u0006~U\u000bOz\u0003NEo]z\u007f,\u001dnQv\u0000qBq^\u0017";
        objectArray[58] = "U7ISr\u007f[;C\\\u001ew\u0006!@^rEVb\u0011\u0006\u001e{W \\\u0005',\bmO9";
        objectArray[59] = "{\u0016\u0010\u000fgbw\\\u0005P[\u01ee\u0007I\u000e\u0007b\u007fzGU\u001d9\u0002`J\fX&\u007fn\u0011\u0016\u0003[";
        objectArray[60] = "iR\u001bW.Eg\\L\u0003M;Tb=<1\u0015xR\u0015\u0007?\u001b/\u0006";
        objectArray[61] = "u\u001d\u001fr!\u001bnZ\u001ffPOr\u0019\u0013~<} [J P\u0010q\u0015\bphS|X\r\u0019:Qf\u001b\n{:K&Ys";
        objectArray[62] = "\u0004KyX(o\u001cWmWD<yLsN}m\u0004B(T&\u0010\u001eOq\u00119m\u0010\u0014kJD";
        objectArray[63] = "o\fWl\"\u0006i\bD2EAn\u0014ke9Pj\u0012pf\"F\u0003REr>S;\u0011H?;:nVI~;\u0004`X\u00103E";
        objectArray[64] = "{1-3rdg3n3\u001e&hc:Z`';4g`z;xaV7 >yth9.g4\n";
        objectArray[65] = "eB\u0017\u0017!\u0014gUr\u00e6_\u0012{F\u0000^n\u0014{\\\u001b";
        objectArray[66] = "1=%\\\u0017@/-~H+J75'@BF\u000e;'PF ??-T@\u001fk/:D+";
        objectArray[67] = "@_l\u001b4\u0005BH\t\u03b3J\u0003^[{R{\u0005^A`";
        objectArray[68] = "}(o\u0010\u0019O\u007f)7\u0010b\u001eczp\u0004\u001e\u0018e\u0017a\u000b^A#.3\u000e\u001aF\u001f";
        objectArray[69] = "on1uU\u0013otq7,\u0014hi(l@&:+w4,Jn{5aK\u0000t{q\u000b";
        objectArray[70] = "BV\u0015xv\u0003^\u000fZ+\u001d\u0016K\u0013&qa\u0018Z\u000e\u0006lF\u001e\\\u0013\u0006{\u001dGL\u0006\u0001{pI@\f\u000e\u0017\u007fFC\u0012\u0010'}G\u001b\u0012k";
        objectArray[71] = "5\u0004:QK\u00165\u000fgM!\b.S6@L/1C6@@\u00120?aVH\u001f:RoZB\u0010V[>\r\u001f\t$Y?YLu;\u0001=@_K5\u000fd\r!";
        objectArray[72] = "\u0000\u0016/0ij\u0006\u00165+\u00110\u0007\b*+p=\u001bnjst*\u0001\u00117,k%`\u0001;,h0_U+;x[";
        objectArray[73] = "\tcoM\" \u0003q/JCc\rgwQ\u001bv\u0017wyFC%\u0002|oC{f\u000f1j*,r\u0002u\u007f\u0015xb\u0015e\u0014";
        objectArray[74] = "2jK@\u000b$0}.\u04f7u';lI\u0010J-),N";
        objectArray[75] = "q/\u000e\fR4u(\u000bF=*v/V\u001ajy'{\nv[)+8]\u0006_..r";
        objectArray[76] = "m+g\u0018,'o<\u0002\u054fR{e&y@j8hk|";
        objectArray[77] = "<N\b\u001b*8?QN[\u0015\u0408Z\u0001\u001f\t\u007f77\u000f\u0013\u0003p[<RI\u001az+8ULP\u001547Q\f\u000b*`'F\u001c`";
        objectArray[78] = "V }jnWH0&~RI^+fv\u0015Y7 vu+\\\btfb;7V }jnWH0&~R";
        objectArray[79] = "+?$\u001f3J=>8\u0002O[* 1\u0004465,$\u0001$\ta<3\u0011O";
        objectArray[80] = "\u001epBtM[^gS5tK@qX&#\u001b\u0018%\rJKI_\"\u00054\u000b^Nc";
        objectArray[81] = "d#:EX3a|'[2c8s=Fe1h b\u001326!~<\u0015X=9|&";
        objectArray[82] = "|#\u0011T\f\r69\u0011\u0010f\u000f*4\u001fN\n=xyA\u0015f\u0003{5\u0003\u0015_T$x\u0010)";
        objectArray[83] = "\u0013_ZHRP\u0017X_\u0002=N\u0014_\u0002^j\u001dE\nV2[MIH\tB_JL\u0002";
        objectArray[84] = "\u0014~(g\u001aaEx\u007f\"|p\u001fijr\u0019|\u001f~y{|(A<\u007f%\u0002{\u0003xpe||\u0005:hy\f-\u0003m-\u001f";
        objectArray[85] = "\u000b\u00183xd0\t\u000fV\u0424\u001a;\u0011]./jj\u0017\nk";
        objectArray[86] = "0a%6\\\u001e0jx*6\u001c(\u001e'<U\u001c55\t'6C93*7[M59%[Y\u0010=#+d\r\u0000*3@";
        objectArray[87] = "VQ8\u0004Tz\u0016F)Emj\bP\"V:8S\u0001{\u0004m;\u0005Cx\u0003\u0013{\u0012R9";
        objectArray[88] = "TcpACn\u00169-\u0014-{I:yRs|I }.It\u001ccl\\KuH0\u0010";
        objectArray[89] = "H1dX\u0019\u001b\u001fn)K%MLqBX_CGb\u0019CAD\u0018pdM\u001a^C\r";
        objectArray[90] = "}\u0006\u0002;\u007f\r{\u0006\u0018 \u0007Gp\u0002%(|]w\u001f\u001f({M\u001d\u0001\u00168u\u0006mG\u0019r:<}\u0006\u0002;\u007f\r{\u0006\u0018 \u0007";
        objectArray[91] = "\u0018%u\u001eOh\u001e!f@(:\u0015'e1T9\u0011As\u0014K)\u000b~pK\u0019mt.d\u001eQ?Kzt\tAT\u001b,g\tCkO<p\u0019(n\u001a1r\u0019\u0010-\u0017|wp";
        objectArray[92] = "\u0000U\u0019\\ \u0004\u0002B|\u01ca^\u000b\u0014R\u000e\u0006e\u0004\u001dT@";
        objectArray[93] = ")\u0015I\u007f\u001c?'\u0019Cpp7z\u0003@r\u001c\u0005*O\u001e)pm{\u0001\u001e,\u000e-l\u0010_\u0015";
        objectArray[94] = "Fkl}\tNCqj#l*hM\u000fV(4sPSu\u000bJNihp\u0011L\u0010";
        objectArray[95] = "\u0011YnnG{D];/{t@\u000b2y,#\u001e\\j\u0015Ka\u0011Y+t\tbO\r";
        objectArray[96] = "Q\t~T>p\u0017\u000f`HA\"D\u0010LU:5M\u0005qj()T\u0001\u0000S%+\u0010\u0011}]~1Kl";
        objectArray[97] = "\u0011\u001dy\u0002Xg\u0013\n\u001c\u041a&h\u0005\u001anX\u001dg\f\u001c ";
        objectArray[98] = "\u0010,f%w{B)\"\"K$\u0016:&\u001bws\u001e;;d*,\u00014Z";
        objectArray[99] = "q9kV\u0003\u0011!3;\u0010a\u01afHsdY\u001a\u0016p0i\u0014\u001f\u007f";
        objectArray[100] = "F_Y\u000fcICE_Q\u00068lq-*B3sdf\u0007aMN]]\u0002{K\u0010";
        objectArray[101] = "\u0007]E%\u0003Q\u0005J \u0189}Z\u001d\u0018Xr\r\u000b\u001bO\u001d";
        objectArray[102] = "\u000e\u0005I\u0018!C\u000b\u001fOFD\u001f\u001a\u000e\u0017\u0018-\u001c`X\u0018\u000e?\u0011X\u001b\u0015C:x";
        objectArray[103] = "i;_:>2l!Yd[d~!\t8 \t;m\u0005-:vf2\u001a\"[fj2\u00197d2z%\t\\";
        objectArray[104] = "7*[~\u0016&9&Qqz.d<Rs\u0016\u001c0~\u0003-FKf-\\m\u0011t2=K}z";
        objectArray[105] = "c\u001cI8,0u\u0011\t?@2j\u001c(7$.a`L00(eX\u000f=}-\f";
        objectArray[106] = "!a\u0014\u000eV\u0005.h\u0012@=E%o0\u001dF_\"r\n\u001dAOHl\u0003\rO\u00048*\fG\u0000>!a\u0014\u000eV\u0005.h\u0012@=";
        objectArray[107] = "4]t?m\u000e;\u001d5\"\u0000N)\b+%|Y><'\"|U\"\b1^pRt^v3<F;\fJ3>V8\u0019t=0\u000fug";
        objectArray[108] = "R\u0013,Du_^H\u007fAE\u000f]\b\u0018\u001c9\tL\u0015%\u001d\u0000\tV\u001d-\u0016?`SO'\u0016/\u0003SDz\nE";
        objectArray[109] = "mTFoMyoC#\u02f13vySQ5\bypU\u001f";
        objectArray[110] = "\\L8o/\u0012\u000eI|h\u0013K^QB<cW7Ei?j@\b\u0011y(z+";
        objectArray[111] = "+F\\iO7kQM(v'uGF;!u.\u0016\u001covvxT\u001cn\b6oE]";
        objectArray[112] = "\u0018\t=^\r\u0005\u0012\u001b}Yl@\u0010\u001d+ElWC\u0004:GRYM]w9";
        objectArray[113] = "`\rer+0*\u0017e6A26\u001akh-\u0000dW3>Aj#[4l>3)\u001dd\u000f";
        objectArray[114] = "\u0001\u001ao;ca\u0007\u001au \u001b9\r\u000e\u0016u*5\u0010\u0003i(u*\u001fby$u)\n]-4b9a";
        objectArray[115] = "|jB1\u0015q~}'ikeu,Ym\u0001kw)'r\u0004,dzM|\u0006)\u001a";
        objectArray[116] = "l_M)\u000f\u007f.\u0005\u0010|az|\u0005P+&j\u0015\u0005Lw_xg\u0007M#\f\u0004l_M)\u000f\u007f.\u0005\u0010|a";
        objectArray[117] = "\u001cGYR\u0007\u0018\\PH\u0013>\bBFC\u0000iZ\u0019\u0017\u001aS>YOU\u0019U@\u0019XDX";
        objectArray[118] = "T\tH]>9\u001b\u0003\u0010WQ6H\u0015=L54%\u0018\rC6%Y\u000e\f_+Y";
        objectArray[119] = "\u001d\u001e\u007fj7&M\u0014/,U\u0485$Tpe.!\u001c\u0017}(+H";
        objectArray[120] = "A:\u0011\u0006\u001b\u001aC-t\u00f2e\u0011[\u007f\fQ\u0015@](I";
        objectArray[121] = "\u00035HW\n\u001eA6\u0016\u0003w\u0011R#\u001c\u0004 @\u000f\u007fHh\u001d\u0007_%\tY\u0006@_1";
        objectArray[122] = "ww\u001cyq\u0003qs\u000f'\u0016Pvo;zrRpo\r{VXgy\tmM[|o`-xO`zXnu\u0002e\u0013";
        objectArray[123] = "L>\u0002\fR>T(FX-\u021b>2B\u0003P>\u000e0C[PE";
        objectArray[124] = "[O`^1\u007fU\u0014z\u0005LoEVo\u00037\u0002\u0000\u001ac\u0016-}]E|\u0019LmQE\u007f\fs9ARog";
        objectArray[125] = "/\u0014r<\fIm\u0017,hqMr\u0013\"d\u001d\u007f\"Py2q\u0016u\u0006(o\u001c\u0018y\f'\u0003\u0015I.Q>q\u0017Hz\u0002B";
        objectArray[126] = "v\u0001^|.zt\u0016;\u0096Pub\u0006I&kzk\u0000\u0007";
        objectArray[127] = "R@~\r\u0001\u000ePW\u001b\u0517\u007f\u0001FGiWD\u000eOA'";
        objectArray[128] = "O{IPKJMl,\u01005TLxL\u001e\b\u0012JfP";
        objectArray[129] = "bWK\u0015)!>\u000e[\u000fl\u001e\u04f5n\u0019\u0006j b\u0010Y\u0011{a[";
        Object[] objectArray2 = objectArray;
        objectArray[130] = "\u0018\u001a\t:&\u007f\u001d\f\u001d2Mb\nt]4u|]\u0015\b0 =";
    }

    private static Class calcClass_371(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoNametag.calcInt_458(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoNametag.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1113(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1114(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1115(long l, long l2) {
        int n = AutoNametag.calcInt_458(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoNametag.calcClass_371(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoNametag.calcClass_371(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoNametag.calcField_1113(clazz3, string2, clazz2)) != null) {
                    AutoNametag.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoNametag.calcField_1114(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoNametag.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoNametag.calcClass_371(433428981049435L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1113(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1114(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1115(long l, long l2) {
        int n = AutoNametag.calcInt_458(l, l2);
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
                clazz3 = AutoNametag.calcClass_371(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoNametag.calcClass_371(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoNametag.calcMethod_1113(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoNametag.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoNametag.calcClass_371(433428981049435L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoNametag.calcMethod_1114(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoNametag.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoNametag.calcClass_371(433428981049435L, 0L);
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

    private static MethodHandle calcMethodHandle_371(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00cb' || c == 'o' || c == '\u00d5') {
                field = AutoNametag.calcField_1115(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoNametag.calcMethod_1115(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_469(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoNametag.calcMethodHandle_371(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_512(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoNametag.class, "calcObject_468", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoNametag.class, "calcInt_457", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoNametag.class, "calcObject_469", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

