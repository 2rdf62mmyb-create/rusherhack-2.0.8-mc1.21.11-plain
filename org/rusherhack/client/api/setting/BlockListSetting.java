/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Block;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.BlockListSetting$1;
import org.rusherhack.client.api.setting.BlockListSetting$2;
import org.rusherhack.client.api.setting.BlockListSetting$3;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class BlockListSetting
extends ListSetting<Block> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public Block parseElement(String object) {
        long l = longValue ^ 0x56712BEC75CFL;
        String string = ColorSetting.getString();
        BlockListSetting blockListSetting = class_2248Array;
        Block[] class_2248Array = object;
        object = blockListSetting;
        Block[] class_2248Array2 = class_2248Array;
        Block[] class_2248Array3 = class_2248Array = BlockRegistry.getBlocks((String)class_2248Array2);
        if (string != null) {
            if (class_2248Array3.length == 0) {
                return null;
            }
            class_2248Array3 = class_2248Array;
        }
        return class_2248Array3[3 & 4];
    }

    @Override
    public String[] getElementAttributes(Block object) {
        long l = longValue ^ 0x4AEFD9F05C3CL;
        BlockListSetting blockListSetting = blockListSetting2;
        BlockListSetting blockListSetting2 = object;
        object = blockListSetting;
        if (blockListSetting2 == null) {
            String[] stringArray = new String[3 & 5];
            long cfr_ignored_0 = 0x1A8215393054C0DL ^ l;
            stringArray[3 & 4] = "Block";
            return stringArray;
        }
        String[] stringArray = new String[1];
        stringArray[3 >> 2] = ((BlockListSetting)object).getElementDisplayName((Block)blockListSetting2);
        return stringArray;
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x5FE14C268A54L;
        BlockListSetting blockListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = blockListSetting;
        long cfr_ignored_0 = 0x1F476C1D0849D8D7L ^ l;
        long cfr_ignored_1 = 0x25170567820CC698L ^ l;
        return new BlockListSetting$3((BlockListSetting)iHideable, (AbstractCommand)iFeature, "list", "List the blocks in the list");
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        block0: {
            long l = longValue ^ 0x6F5B5F9D283AL;
            BlockListSetting blockListSetting = iFeature;
            IFeature iFeature = iHideable;
            iHideable = blockListSetting;
            String string = ColorSetting.getString();
            long cfr_ignored_0 = 0x1AB2C440A3C9BD62L ^ l;
            long cfr_ignored_1 = 0x2BAF4EE978FE376L ^ l;
            iFeature = new BlockListSetting$2((BlockListSetting)iHideable, (AbstractCommand)iFeature, "remove", "Removes a block from the list");
            String[] stringArray = new String[3];
            long cfr_ignored_2 = 0x2EE0AA0D7B7127FAL ^ l;
            stringArray[3 >> 2] = "rm";
            long cfr_ignored_3 = 0x14E24407DEE6F833L ^ l;
            stringArray[3 >> 1] = "delete";
            long cfr_ignored_4 = 0xA80D96657C3D2C5L ^ l;
            stringArray[2] = "del";
            ((AbstractCommand)iFeature).addAliases(stringArray);
            String string2 = string;
            if (Setting.isEnabled_2550()) break block0;
            ColorSetting.setString("cN7QMb");
        }
        return iFeature;
    }

    @Override
    public Collection<Block> getPossibleElements() {
        long l = longValue ^ 0x72DDD2066758L;
        return BlockRegistry.BLOCKS.values();
    }

    @Override
    public String getElementDisplayName(Block object) {
        long l = longValue ^ 0x32A2AD0E0823L;
        BlockListSetting blockListSetting = blockListSetting2;
        BlockListSetting blockListSetting2 = object;
        object = blockListSetting;
        return blockListSetting2.method_9518().getString();
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        BlockListSetting blockListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = blockListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    public BlockListSetting(String string, String string2, Block ... class_2248Array) {
        Block[] class_2248Array2 = class_2248Array3;
        Block[] class_2248Array3 = class_2248Array;
        class_2248Array = class_2248Array2;
        super(string, string2, new HashSet<Block>(List.of(class_2248Array3)));
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x5633451C59B8L;
        BlockListSetting blockListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = blockListSetting;
        long cfr_ignored_0 = 0x6327EF0414983659L ^ l;
        long cfr_ignored_1 = 0x43F4BE375A109F0L ^ l;
        return new BlockListSetting$1((BlockListSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds a block to the list");
    }

    @Override
    public Block deserializeElement(JsonElement jsonElement) {
        BlockListSetting blockListSetting;
        block4: {
            block3: {
                JsonElement jsonElement2;
                block2: {
                    long l = longValue ^ 0x5F46951781B4L;
                    String string = ColorSetting.getString();
                    blockListSetting = this;
                    jsonElement2 = jsonElement;
                    if (string == null) break block2;
                    if (!(jsonElement2 instanceof JsonPrimitive)) break block3;
                    jsonElement2 = jsonElement;
                }
                if ((this = (JsonPrimitive)jsonElement2).isString()) break block4;
            }
            return null;
        }
        return blockListSetting.parseElement(this.getAsString());
    }

    public BlockListSetting(String string, Block ... class_2248Array) {
        Block[] class_2248Array2 = class_2248Array3;
        Block[] class_2248Array3 = class_2248Array;
        class_2248Array = class_2248Array2;
        super(string, "", new HashSet<Block>(List.of(class_2248Array3)));
    }

    @Override
    public JsonElement serializeElement(Block object) {
        long l = longValue ^ 0xAFDB3074780L;
        BlockListSetting blockListSetting = blockListSetting2;
        BlockListSetting blockListSetting2 = object;
        object = blockListSetting;
        BlockListSetting blockListSetting3 = blockListSetting2;
        return new JsonPrimitive(BlockRegistry.getID((Block)blockListSetting3));
    }

    public BlockListSetting(String string, String string2, boolean bl, Block ... class_2248Array) {
        Block[] class_2248Array2 = class_2248Array3;
        Block[] class_2248Array3 = class_2248Array;
        class_2248Array = class_2248Array2;
        super(string, string2, bl, new HashSet<Block>(List.of(class_2248Array3)));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                BlockListSetting.longValue = VectorUtil.calcUtil3_2(4107062171325535174L, 5831970735057173038L, MethodHandles.lookup().lookupClass()).calcLong_10(203743470239871L);
                BlockListSetting.listOfObject = new Object[41];
                BlockListSetting.listOfString_2 = new String[41];
                BlockListSetting.doVoid_108();
                BlockListSetting.map = new HashMap<K, V>(13);
                var0 = BlockListSetting.longValue ^ 70779643017628L;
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
                var6_5 = "\u00ac\u00af\u00ff\u00cd\u00cc\u00f0J\u00f8\u00ad\u008c\u00b1\u00b0\u0014,\u0092\u00f60a\f0j\u00f2Hd~;\u0099X\u0000\u00dfI\u00a7o\u00d6\u00fbE\u00a5\u00c2\"c\u00d0\u00fcO\u0011\u008c>-\u0007\u00aa\u00c3\u00a9s\u0084z\u00cf\u0012^\u00e4\u00ef\u0001\u00eei0\u00c1O\u0010\u0097\u009d\u00122\rj\u00a1\u0001\u0097\u00c6\u0099d\u0089 k\u00a3\u0010Vu^G\u008f\u00db\u00bfd\u0091\r\u00f6\u0003R\u00b0O\u00ca8\u00d9\u008e\u00d1\u00ef\u00db\u009a/\u00bd@B\u00e2_\u00175p\u00bf\u00b2\u00ffoD\u0085\u0094\u0012\u00ba\u00a3=g\u00f6\u0002\u00efs\u009c\u00b4&/\u0010\u001d\u0018\u00ba\u0003^\u00ae\u0001C\u00f2\u0006G\u00ed{z\\\u00ceB\u0006\u00ecl8\u00dc\u0087E\u00e6\u00f3\u00d7\u0083\u0099\u00acAm{\u0015KL\u00f52\u00adt\u00f1\u008cvvN\u00df\u00bf\u0005'h#~f\u00e4\u00e5\u00e0\u0091\u0015)\fR\u0010W\b\u00b0\u00e6fe\u00bf-D\u00be\u0001\u00f3\u00eb\u00e9}\u0010\u00f9\u0088\u00ec\u0091\u0090k\u0014)\u00f9\u00d5;\u00e4$\u00b2\u0088\"\u0010\u00cd\u00b3\u00c0\u00ef\u00ef\u00e8\u0007y\u001c\u009a\u00e7/\u00c7\u00c4(_";
                var8_6 = "\u00ac\u00af\u00ff\u00cd\u00cc\u00f0J\u00f8\u00ad\u008c\u00b1\u00b0\u0014,\u0092\u00f60a\f0j\u00f2Hd~;\u0099X\u0000\u00dfI\u00a7o\u00d6\u00fbE\u00a5\u00c2\"c\u00d0\u00fcO\u0011\u008c>-\u0007\u00aa\u00c3\u00a9s\u0084z\u00cf\u0012^\u00e4\u00ef\u0001\u00eei0\u00c1O\u0010\u0097\u009d\u00122\rj\u00a1\u0001\u0097\u00c6\u0099d\u0089 k\u00a3\u0010Vu^G\u008f\u00db\u00bfd\u0091\r\u00f6\u0003R\u00b0O\u00ca8\u00d9\u008e\u00d1\u00ef\u00db\u009a/\u00bd@B\u00e2_\u00175p\u00bf\u00b2\u00ffoD\u0085\u0094\u0012\u00ba\u00a3=g\u00f6\u0002\u00efs\u009c\u00b4&/\u0010\u001d\u0018\u00ba\u0003^\u00ae\u0001C\u00f2\u0006G\u00ed{z\\\u00ceB\u0006\u00ecl8\u00dc\u0087E\u00e6\u00f3\u00d7\u0083\u0099\u00acAm{\u0015KL\u00f52\u00adt\u00f1\u008cvvN\u00df\u00bf\u0005'h#~f\u00e4\u00e5\u00e0\u0091\u0015)\fR\u0010W\b\u00b0\u00e6fe\u00bf-D\u00be\u0001\u00f3\u00eb\u00e9}\u0010\u00f9\u0088\u00ec\u0091\u0090k\u0014)\u00f9\u00d5;\u00e4$\u00b2\u0088\"\u0010\u00cd\u00b3\u00c0\u00ef\u00ef\u00e8\u0007y\u001c\u009a\u00e7/\u00c7\u00c4(_".length();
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
                    var9_3[var7_4++] = BlockListSetting.calcString_53(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00b9~d\u0094k{!o\u00a0\u00c6\r0\u00b6)R\u00be\u0010\u008a\u00ebs\u00fa\u0000W\u00f0q,x\u001ea\u00c1\u0006\u00a1Z";
                    var8_6 = "\u00b9~d\u0094k{!o\u00a0\u00c6\r0\u00b6)R\u00be\u0010\u008a\u00ebs\u00fa\u0000W\u00f0q,x\u001ea\u00c1\u0006\u00a1Z".length();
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
                    var9_3[var7_4++] = BlockListSetting.calcString_53(var10_9).intern();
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
        BlockListSetting.listOfString = var9_3;
        BlockListSetting.listOfString_1 = new String[10];
        BlockListSetting.listOfString[3] = "\u00ff\u009f\u00f8\u00ff\u00c1\u00f7Q\u0087";
        BlockListSetting.listOfString_2[8] = "java/lang/Void";
        BlockListSetting.listOfString_2[10] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_50(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_53(byte[] byArray) {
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

    private static String calcString_54(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5F3F;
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
            BlockListSetting.listOfString_1[n2] = BlockListSetting.calcString_53(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_126(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockListSetting.calcString_54(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_129(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_114(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 36;
            case 2 -> 44;
            case 3 -> 30;
            case 4 -> 29;
            case 5 -> 10;
            case 6 -> 41;
            case 7 -> 55;
            case 8 -> 15;
            case 9 -> 39;
            case 10 -> 2;
            case 11 -> 11;
            case 12 -> 47;
            case 13 -> 9;
            case 14 -> 12;
            case 15 -> 18;
            case 16 -> 32;
            case 17 -> 1;
            case 18 -> 22;
            case 19 -> 16;
            case 20 -> 27;
            case 21 -> 48;
            case 22 -> 3;
            case 23 -> 43;
            case 24 -> 37;
            case 25 -> 4;
            case 26 -> 40;
            case 27 -> 57;
            case 28 -> 58;
            case 29 -> 54;
            case 30 -> 61;
            case 31 -> 53;
            case 32 -> 28;
            case 33 -> 62;
            case 34 -> 19;
            case 35 -> 13;
            case 36 -> 51;
            case 37 -> 17;
            case 38 -> 31;
            case 39 -> 6;
            case 40 -> 38;
            case 41 -> 45;
            case 42 -> 60;
            case 43 -> 56;
            case 44 -> 46;
            case 45 -> 35;
            case 46 -> 49;
            case 47 -> 42;
            case 48 -> 23;
            case 49 -> 33;
            case 50 -> 24;
            case 51 -> 7;
            case 52 -> 59;
            case 53 -> 20;
            case 54 -> 25;
            case 55 -> 26;
            case 56 -> 21;
            case 57 -> 63;
            case 58 -> 52;
            case 59 -> 34;
            case 60 -> 50;
            case 61 -> 14;
            case 62 -> 5;
            default -> 0;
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
        BlockListSetting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_108() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g{x#&\u0002{az\u007f<\u0016kb1n;\u0005m'jy=\u001b{'Ol=\u0005";
        objectArray[1] = "l$\r\u0006A\u0003g+\u001cI<\u001bt,\u0015\u0000";
        objectArray[2] = ";[\u000fm8.'A\r1\":7BF &21G\u001cm++=\u0007\u001d*d,=G\f,=u\u0003@\u0006'%,\u0002@\r4\u0002::M\u0004&8\u00195Z\r";
        objectArray[3] = "TD\u0011\u0011c^H^\u0013MyJX]X\\}B^X\u0002\u0011p[R\u0018\u0003KxGH\u0018\u0004ZvBHB\u0004F?iWY\u0015TCN\\_\u0005KcR";
        objectArray[4] = "\u00132\u000b~>\u0010%\u0017\u000b~)L)\u0018\u00115)R)\r\u0016Dx\f|F^";
        objectArray[5] = "\u0001xC\u000b\u001er\u001dbAW\u0004f\ra\nF\u0000n\u000bdP\u000b\rw\u0007$W@\u0018s\u0007dC\u000b/h\u0002eVv\ts\u001acJB";
        objectArray[6] = "\bW~SA\u0007\u0014M|\u000f[\u0013\u0004N7\u001e_\u001b\u0002KmSR\u0002\u000e\u000bj\u0018G\u0006\u000eK~Sq\u001e\bFr1Z\u0001\u0013v|\tG\u001b\tB";
        objectArray[7] = "}\\vr+C}\\a.'Lg\u0017a0'Y`f3iw";
        objectArray[8] = Void.TYPE;
        BlockListSetting.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "}t!Z)\u001aan#\u00063\u000eqmh\u00174\u001dw(5\u0011/\u001b{h!Z\b\nfr/\u001a<";
        objectArray[10] = Boolean.TYPE;
        BlockListSetting.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "C$Da\n\u0002_>F=\u0010\u0016O=\r,\u0017\u0005Ix@ \u0015\u001aM8Ga9\u0015_\"Q.\u001b\u0003o9N\"\u0019\u0019H";
        objectArray[12] = "I'b\u0011\u001dQ<\u0007i\u001e\f\u001eA\u001fz\u0019\u0005W)";
        objectArray[13] = "\u0006bUIZ\u0011\njT\u0002\u0013\u0019\u0016bVIw\r\nch\u0015T\u0013\fyQ\u0011X";
        objectArray[14] = "kr\ni\u000e!kr\u001d5\u0002.q9\u001d+\u0002;vHLuWp";
        objectArray[15] = "\u0007es:&\u000f\u000bmrqo\u0007\u0017ep:\u000b\u0013\u000bd[x$\r\u0001dj";
        objectArray[16] = "2\u0013~8vp,\u001bdw\u0015d(";
        objectArray[17] = "\"\u0000\u0017Nup<\b\r\u0001\u0018j$\r\u0004L/l'\u000f";
        objectArray[18] = "SC\u001dd\u00067SC\n8\n8I\b\n&\n-Ny\\x^n";
        objectArray[19] = "y\u001fC\tcK\f?H\u0006r\u0004q'[\u0001{M\u0019";
        objectArray[20] = "[\u0017tJ\u001fbP\u0018e\u0005~l[\u0013a_";
        objectArray[21] = ")Kn\f\u0010nqA*3\u0006\u001ep\u001c/KW 9\u0016,A*'r\u001clN\u0014nx\u001ff3";
        objectArray[22] = "f-m\ncR x}Q\fL14Y\fkH?3\u0013Q7\u0018$5-\u0018=\u001b.H(\u0007=\u0012e-a\u0002`H\\";
        objectArray[23] = "\"b\u0013\u0007\u000bYz;\u0013\u001fjBsz\u0002\u001c\u000eXlm.\u0011\u0007\\sf\u001fu\u0003U 1\u001f\u0017\t\\fmc\u001c\u001a\u0005a1\u0012\u000b\u0012_ \u0000";
        objectArray[24] = "(\u000e9(9np\u001c5)B\u02cc\u0013U|b:#-\u001cva0^";
        objectArray[25] = "h\u0014sC\u001eU;\b8O~Ok\ntP\u00051iStT\fZ2\u0007q\u0003~";
        objectArray[26] = "KX\n k9\r\r\u001a{\u0004'\u001cA5\u000e\u0004!\u001d\u0003E>f+\u0014E\u0019B=sJE\t|tyIOt";
        objectArray[27] = "5.,\u00140pmw,\fQ{\tp#\u001ah)v79\u000fj\u001053 _hor)5]Q";
        objectArray[28] = "V\u0019/\u0010m\u0019\u000e\u000b#\u0011\u0016\u0500mBjZnTS\u000b`Yd)P\u00038Y{HR\u00058\u001c\u0016";
        objectArray[29] = "\u0013\u001b/=\u00075\u0019\u0012ia{2\u0017\u000bqk\u0017\u0000KJ(<{<\u0005\u001dznC/\u0015\u0015o\f";
        objectArray[30] = "^\"f.^d\u001cd1'.\u03de`b}\u007fJy\u0001#}&Q\u0005";
        objectArray[31] = ",[\\`jyxDV:\u0001u\u007fN~8`uhOL\\mduXF.g%hY7ayu+OVc\u007fun\"";
        objectArray[32] = ";yW|\u0013\u0004},G'|?E[b]'ukfS`\u001c\u00118z\u0018l";
        objectArray[33] = "(A\u0003WvK.\u001b\u0014M\u0013\u0015\u0011\u001f^\u0007kD/VT\u0004a9(\u001d^Dn\u0007a\u0017]N\u0013";
        objectArray[34] = "{Ti\b\"G{W\u007f\u0007^I1m~\u0002?N%6<\neL6W}\n<WJ";
        objectArray[35] = "-?\te\u001bpuf\t}z\u007f|!4s\u0017u|;\u0005[\u001bki9\u0010f<yt0y~\u0016. !\u001bt\u001fh|]@,Ahlc\t&Bb\u0011";
        objectArray[36] = "\u0007O^K\u001f\u0005\u0014_V^}R\u0001Lo\\\u0007\\\n_4\u0019F\u0006\u0014M\nPL\u0005\u001e0";
        objectArray[37] = ",_\u001d\u007fQ8t\u0006\u001dg0 yG\u0016`}<}X\u0000kLX)\u0006VuMf`\fU\u007f01|\u0003\\qR;uE\u0000\r";
        objectArray[38] = "y1;3{\u0019y2-<\u0007\u0019%/\u00198\\\n226,\u0007Osh(>9\u0006yk\"C";
        objectArray[39] = "ppF\u0002RR()F\u001a3]!n{\u0014^W!tJ9ON6s\\\rO_7\u0012_\u001c\r\u00030pU\u0015K_L~N\u0016IC>t\u000f\u000bH2";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "{'tv4%#~tnU)*>i~4,#$vi\u0018!* ib)E.58{d49=b:U,+{5x7&\"=i\u0004";
    }

    private static Class calcClass_108(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockListSetting.calcInt_114(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockListSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_324(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_325(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_326(long l, long l2) {
        int n = BlockListSetting.calcInt_114(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockListSetting.calcClass_108(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockListSetting.calcClass_108(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockListSetting.calcField_324(clazz3, string2, clazz2)) != null) {
                    BlockListSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockListSetting.calcField_325(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockListSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockListSetting.calcClass_108(1436863952137527L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_324(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_325(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_326(long l, long l2) {
        int n = BlockListSetting.calcInt_114(l, l2);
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
                clazz3 = BlockListSetting.calcClass_108(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockListSetting.calcClass_108(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockListSetting.calcMethod_324(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockListSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockListSetting.calcClass_108(1436863952137527L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockListSetting.calcMethod_325(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockListSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockListSetting.calcClass_108(1436863952137527L, 0L);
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

    private static MethodHandle calcMethodHandle_108(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == '\u00e0' || c == '\u00c9' || c == '\u00d8') {
                field = BlockListSetting.calcField_326(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockListSetting.calcMethod_326(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_127(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockListSetting.calcMethodHandle_108(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_130(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockListSetting.class, "calcObject_126", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockListSetting.class, "calcObject_127", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

