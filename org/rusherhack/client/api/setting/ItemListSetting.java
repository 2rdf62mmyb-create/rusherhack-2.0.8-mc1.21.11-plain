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
import net.minecraft.world.item.Item;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting$1;
import org.rusherhack.client.api.setting.ItemListSetting$2;
import org.rusherhack.client.api.setting.ItemListSetting$3;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class ItemListSetting
extends ListSetting<Item> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String[] getElementAttributes(Item object) {
        long l = longValue ^ 0x32C5C738224BL;
        ItemListSetting itemListSetting = itemListSetting2;
        ItemListSetting itemListSetting2 = object;
        object = itemListSetting;
        if (itemListSetting2 == null) {
            String[] stringArray = new String[5 >> 2];
            long cfr_ignored_0 = 0x1FB4DA13B93F02A8L ^ l;
            stringArray[2 & 5] = "Item";
            return stringArray;
        }
        String[] stringArray = new String[1];
        ItemListSetting itemListSetting3 = itemListSetting2;
        Object object2 = object;
        stringArray[3 ^ 3] = ((ItemListSetting)object2).getElementDisplayName((Item)itemListSetting3);
        return stringArray;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x7EEF55D457C8L;
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        long cfr_ignored_0 = 0x778BE49A91BEEE28L ^ l;
        long cfr_ignored_1 = 0x7E5BE12CA88941CDL ^ l;
        return new ItemListSetting$1((ItemListSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds an item to the list");
    }

    @Override
    public Item parseElement(String object) {
        long l = longValue ^ 0x11780DFA004L;
        String string = ColorSetting.getString();
        ItemListSetting itemListSetting = class_1792Array;
        Item[] class_1792Array = object;
        object = itemListSetting;
        Item[] class_1792Array2 = class_1792Array;
        Item[] class_1792Array3 = class_1792Array = ItemRegistry.getItems((String)class_1792Array2);
        if (string != null) {
            if (class_1792Array3.length == 0) {
                return null;
            }
            class_1792Array3 = class_1792Array;
        }
        return class_1792Array3[2 & 5];
    }

    @Override
    public JsonElement serializeElement(Item object) {
        long l = longValue ^ 0x458EA14D5EF3L;
        ItemListSetting itemListSetting = itemListSetting2;
        ItemListSetting itemListSetting2 = object;
        object = itemListSetting;
        ItemListSetting itemListSetting3 = itemListSetting2;
        return new JsonPrimitive(ItemRegistry.getID((Item)itemListSetting3));
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    @Override
    public String getElementDisplayName(Item object) {
        long l = longValue ^ 0x5E129C237F11L;
        ItemListSetting itemListSetting = itemListSetting2;
        ItemListSetting itemListSetting2 = object;
        object = itemListSetting;
        ItemListSetting itemListSetting3 = itemListSetting2;
        return Component.method_43471((String)((Item)itemListSetting3).method_7876()).getString();
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x47874F55264AL;
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        String string = ColorSetting.getString();
        long cfr_ignored_0 = 0x5B1DE001F1D4B65AL ^ l;
        long cfr_ignored_1 = 0x5924F620BE637B18L ^ l;
        iFeature = new ItemListSetting$2((ItemListSetting)iHideable, (AbstractCommand)iFeature, "remove", "Removes an item from the list");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x760B474708CC4F8EL ^ l;
        stringArray[3 >> 2] = "rm";
        long cfr_ignored_3 = 0x739AEFF759CCAE32L ^ l;
        stringArray[5 >> 2] = "delete";
        long cfr_ignored_4 = 0x7D053F40684243F2L ^ l;
        stringArray[2] = "del";
        ((AbstractCommand)iFeature).addAliases(stringArray);
        String string2 = string;
        if (string2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return iFeature;
    }

    @Override
    public Item deserializeElement(JsonElement jsonElement) {
        ItemListSetting itemListSetting;
        block4: {
            block3: {
                JsonElement jsonElement2;
                block2: {
                    long l = longValue ^ 0x55937EE6E043L;
                    String string = ColorSetting.getString();
                    itemListSetting = this;
                    jsonElement2 = jsonElement;
                    if (string == null) break block2;
                    if (!(jsonElement2 instanceof JsonPrimitive)) break block3;
                    jsonElement2 = jsonElement;
                }
                if ((this = (JsonPrimitive)jsonElement2).isString()) break block4;
            }
            return null;
        }
        String string = this.getAsString();
        ItemListSetting itemListSetting2 = itemListSetting;
        return itemListSetting2.parseElement(string);
    }

    @Override
    public Collection<Item> getPossibleElements() {
        long l = longValue ^ 0x5A01C2CE6928L;
        return ItemRegistry.ITEMS.values();
    }

    public ItemListSetting(String string, String string2, Item ... class_1792Array) {
        Item[] class_1792Array2 = class_1792Array3;
        Item[] class_1792Array3 = class_1792Array;
        class_1792Array = class_1792Array2;
        super(string, string2, new HashSet<Item>(List.of(class_1792Array3)));
    }

    public ItemListSetting(String string, Item ... class_1792Array) {
        Item[] class_1792Array2 = class_1792Array3;
        Item[] class_1792Array3 = class_1792Array;
        class_1792Array = class_1792Array2;
        super(string, "", new HashSet<Item>(List.of(class_1792Array3)));
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x773D5CEE8424L;
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        long cfr_ignored_0 = 0x35DA3C11DF11BD33L ^ l;
        long cfr_ignored_1 = 0x6AC960E676D1D57AL ^ l;
        return new ItemListSetting$3((ItemListSetting)iHideable, (AbstractCommand)iFeature, "list", "List the items in the list");
    }

    public ItemListSetting(String string, String string2, boolean bl, Item ... class_1792Array) {
        Item[] class_1792Array2 = class_1792Array3;
        Item[] class_1792Array3 = class_1792Array;
        class_1792Array = class_1792Array2;
        super(string, string2, bl, new HashSet<Item>(List.of(class_1792Array3)));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ItemListSetting.longValue = VectorUtil.calcUtil3_2(8663371257332046682L, -8002776011090541930L, MethodHandles.lookup().lookupClass()).calcLong_10(230250038862444L);
                ItemListSetting.listOfObject = new Object[43];
                ItemListSetting.listOfString_2 = new String[43];
                ItemListSetting.doVoid_118();
                ItemListSetting.map = new HashMap<K, V>(13);
                var0 = ItemListSetting.longValue ^ 38652863726098L;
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
                var6_5 = "E\u0000'\u00c9\u00ab\u00e3O\u00cc\u00b4\u00ae\"\t<\u00cc1t\u0010\u0001\u00edl\u0010dO\u0001A\u0092?\u00a39\u00dd:\u00b9\u00ee8\u008d\u001a\u001f\"\u00c0\u00e2\t\u009ft\u00f5p\u00e0\u0012\u0093\u0016eq\u00e5\u00ab\u0005\u00acW\u00a8\u00959&\u00a2y\u0081\u001bDL\u0084\u009c\u00d7P\u00d1\u00c5\u00b7M.F2F2\u0090\u0087\u0005l\u00a8\u00a93\u00b2\u00c3\u008e:\u0010\u00d0gq\u001d\u00c4\u00cb2 \u00db\u00b4*\u0001\u008aR~\u00a9\u0010\u000f\u00a3\u00c0k\u0018\u0012\u00ee\u00ff\u00bf9o\u001d\u0098:#\u0095\u00107\u001a\u009b\u00b7nM\u00daO\u009d^\u00b1\\\u0084J\u00f7\u00b8\u0010\u00ee!\u00ef\u00cd\u0080\u00db\u0087\u0002\u00f1\u0096\u0088\u001a\u0082\u00d8fg8\u0085\u00e4\u00dc\u00e1\u00f9NP\u00e99K\u00fd\u0091\u00a8\u00ac):\u00ab<\u0006\u0007?`\u00d0\u00d2\u001d\u00d2H4L\f\u00cd\u00b8\u0019\u00e2\u00b2e)\u00acn\u00ac\u00ddy\u0001\u00fc`\b&7\u0094\u00e6\u00a9\u00cb\u0091(\u00a6\u00e4";
                var8_6 = "E\u0000'\u00c9\u00ab\u00e3O\u00cc\u00b4\u00ae\"\t<\u00cc1t\u0010\u0001\u00edl\u0010dO\u0001A\u0092?\u00a39\u00dd:\u00b9\u00ee8\u008d\u001a\u001f\"\u00c0\u00e2\t\u009ft\u00f5p\u00e0\u0012\u0093\u0016eq\u00e5\u00ab\u0005\u00acW\u00a8\u00959&\u00a2y\u0081\u001bDL\u0084\u009c\u00d7P\u00d1\u00c5\u00b7M.F2F2\u0090\u0087\u0005l\u00a8\u00a93\u00b2\u00c3\u008e:\u0010\u00d0gq\u001d\u00c4\u00cb2 \u00db\u00b4*\u0001\u008aR~\u00a9\u0010\u000f\u00a3\u00c0k\u0018\u0012\u00ee\u00ff\u00bf9o\u001d\u0098:#\u0095\u00107\u001a\u009b\u00b7nM\u00daO\u009d^\u00b1\\\u0084J\u00f7\u00b8\u0010\u00ee!\u00ef\u00cd\u0080\u00db\u0087\u0002\u00f1\u0096\u0088\u001a\u0082\u00d8fg8\u0085\u00e4\u00dc\u00e1\u00f9NP\u00e99K\u00fd\u0091\u00a8\u00ac):\u00ab<\u0006\u0007?`\u00d0\u00d2\u001d\u00d2H4L\f\u00cd\u00b8\u0019\u00e2\u00b2e)\u00acn\u00ac\u00ddy\u0001\u00fc`\b&7\u0094\u00e6\u00a9\u00cb\u0091(\u00a6\u00e4".length();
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
                    var9_3[var7_4++] = ItemListSetting.calcString_70(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00c8y($r7\u009c\u00abT9Sm\u00e6\u008b\u00823v\u0015\u00ed\u000f\u00ce\u00e8&e\u00bb\u00bb\u001b\u009d\u0097\u00cc?\u0007\u0018\u00977\u00cd-\u00edw\u0016@A\u00bb\u00f0E\"X\u00cd\u00ea\u0014\u00d3O\u00d8\u00bd\u00dc\u009f\u0010\u0093\"8M|!\u00fd\u0096\u00ef\u00c6\n\u0002O\u00a4)\u00bf";
                    var8_6 = "\u00c8y($r7\u009c\u00abT9Sm\u00e6\u008b\u00823v\u0015\u00ed\u000f\u00ce\u00e8&e\u00bb\u00bb\u001b\u009d\u0097\u00cc?\u0007\u0018\u00977\u00cd-\u00edw\u0016@A\u00bb\u00f0E\"X\u00cd\u00ea\u0014\u00d3O\u00d8\u00bd\u00dc\u009f\u0010\u0093\"8M|!\u00fd\u0096\u00ef\u00c6\n\u0002O\u00a4)\u00bf".length();
                    var5_7 = 56;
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
                    var9_3[var7_4++] = ItemListSetting.calcString_70(var10_9).intern();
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
        ItemListSetting.listOfString = var9_3;
        ItemListSetting.listOfString_1 = new String[10];
        ItemListSetting.listOfString[0] = "W\u00b5[\u00d8wBV\r";
        ItemListSetting.listOfString[9] = "y\u00ee=\u00dd\\<\u00c7\u00bf";
        ItemListSetting.listOfString_2[8] = "java/lang/Boolean";
        ItemListSetting.listOfString_2[14] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_57(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_70(byte[] byArray) {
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

    private static String calcString_71(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C49;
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
            ItemListSetting.listOfString_1[n2] = ItemListSetting.calcString_70(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_143(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemListSetting.calcString_71(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_146(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_124(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 11;
            case 2 -> 45;
            case 3 -> 51;
            case 4 -> 41;
            case 5 -> 17;
            case 6 -> 18;
            case 7 -> 31;
            case 8 -> 48;
            case 9 -> 0;
            case 10 -> 7;
            case 11 -> 2;
            case 12 -> 23;
            case 13 -> 59;
            case 14 -> 50;
            case 15 -> 36;
            case 16 -> 22;
            case 17 -> 8;
            case 18 -> 58;
            case 19 -> 14;
            case 20 -> 57;
            case 21 -> 28;
            case 22 -> 33;
            case 23 -> 15;
            case 24 -> 63;
            case 25 -> 9;
            case 26 -> 60;
            case 27 -> 20;
            case 28 -> 3;
            case 29 -> 13;
            case 30 -> 47;
            case 31 -> 6;
            case 32 -> 52;
            case 33 -> 34;
            case 34 -> 62;
            case 35 -> 40;
            case 36 -> 27;
            case 37 -> 24;
            case 38 -> 1;
            case 39 -> 16;
            case 40 -> 21;
            case 41 -> 25;
            case 42 -> 35;
            case 43 -> 26;
            case 44 -> 46;
            case 45 -> 38;
            case 46 -> 39;
            case 47 -> 43;
            case 48 -> 61;
            case 49 -> 37;
            case 50 -> 53;
            case 51 -> 30;
            case 52 -> 56;
            case 53 -> 19;
            case 54 -> 54;
            case 55 -> 12;
            case 56 -> 29;
            case 57 -> 44;
            case 58 -> 49;
            case 59 -> 55;
            case 60 -> 42;
            case 61 -> 32;
            case 62 -> 5;
            default -> 10;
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
        ItemListSetting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_118() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "J+9%\t:V1;y\u0013.F2ph\u0017&@7*%\u001a?Lw-n\u000f;L79%2;@4\u0012b\b;v<*\u007f\u0012!B";
        objectArray[1] = "R\u000bMyuBR\u000bZ%yMH@Z;yXO1\b`!\u0019";
        objectArray[2] = "\u0018(\u0006$!jm\b\r+0%\u0010\u0010\u001e,9lx";
        objectArray[3] = "&Up4\u0007\u0005:Orh\u001d\u0011*L9y\u001a\u0002,\tbn\u001c\u001c:\tDn\u0007\u0019'@Bn\u001c\u001c:";
        objectArray[4] = ".M@`r\u0017%BQ/\u000f\u000f6EXf";
        objectArray[5] = "G\u001aaRkh[\u0000c\u000eq|K\u0003(\u001fvoMFs\bpq[FR\u0015txZ";
        objectArray[6] = ":uP)x\t&oRub\u001d6l\u0019df\u00150iC)k\f<)Db~\b<iP)I\u00139hETo\b!nY`";
        objectArray[7] = "H,j{\u0002dD$k0KlX,i{/xD-W'\ffB7n#\u0000";
        objectArray[8] = Boolean.TYPE;
        ItemListSetting.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "3bG({G3bPtwH))Pjw].X\u00023'";
        objectArray[10] = "\u0005s5RGX\t{4\u0019\u000eP\u0015s6RjD\tr\u001d\u0010EZ\u0003r,";
        objectArray[11] = "S8\u001d\u0007\u0005 O\"\u001f[\u001f4_!TJ\u0018'Yd\tL\u0003!U$\u001d\u0007$0H>\u0013G\u0010";
        objectArray[12] = ",f\u001d%tm0|\u001fyny \u007fThij&:\u0019dku\"z\u001e%Gz0`\bjel\u0000{\u0017fgv'";
        objectArray[13] = "x}]\u0005\nl\r]V\n\u001b#pEE\r\u0012j\u0018";
        objectArray[14] = Void.TYPE;
        ItemListSetting.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "\u0018o\u007f(z!\u0006geg\u00195\u0002";
        objectArray[16] = "I\n\u0001+\"\\W\u0002\u001bdOFO\u0007\u0012)x@L\u0005";
        objectArray[17] = "Qz*\u0017A8M`(K[,]ccZ_$[f9\u0017R=W&8MZ!M&?\\T$M|?@\u001d\u0004Jm kV*W{9KJ";
        objectArray[18] = "SWW\u0014a7SW@Hm8I\u001c@Vm-Nm\u0016\b9n";
        objectArray[19] = "'W\u0012@Dn'W\u0005\u001cHa=\u001c\u0005\u0002Ht:mT[\u001f6";
        objectArray[20] = "LY\u001fSL\u0003z|\u001fS[_vs\u0005\u0018[Avf\u0002i\t\u001a.'J";
        objectArray[21] = "H\u0004Q@pkC\u000b@\u000f\u0011eH\u0000DU";
        objectArray[22] = "\\8dN\u0018\u0016_>s'\u0012\u0002K4wF\u0017\u000bQ+`j\u001a\u0002U4k[~PR7a\u0018\u0000\u0001@\"p'GP\n4qYG\u001e\u000ef\r";
        objectArray[23] = "\u0016Ay~$gP\u001d`rN\u028e*\u0017nq/lKHn)+\u001c";
        objectArray[24] = "VT;\u0019\u00169^C-\u0007w#V]?\u001a\f]U\t>\u000f\f Q\u00020Ow";
        objectArray[25] = "Z\u0003;`C\u0015\u001f\u001a n:\u03b5eD{'W\u0013\u0004\u001f7y\nn";
        objectArray[26] = "tWl\t\u0017N}\u000bn\u000fxF(_]\u0016\u0019F?^orI\u0015/Hs\u001e\bF8C\u0014C\u0007I#Qi\u0019@Dz3";
        objectArray[27] = "$|5!\u001b\t'z\"H\u0012\u001d4P8%\u0018\u001d.a\u0010)\u0006\b,t-\u000e\u0014\u0015%\u001dewG\u001d4ce9COH&0,\u001c\u0000)y0t\u0018p";
        objectArray[28] = "7W?h\u0001E1F tgC0V\u0011x\nI&*kh\u0003M-K4h[I]G0`\n\u001dePlz\\,";
        objectArray[29] = "(+?;B[+-(R_O>+?6EP)\u00072?AO\"6Vk\u001b\u0018)6(kU\u001c{Ji0JN{48\"__D";
        objectArray[30] = "AB)}\u001d\u0002\u0005];sv\u0004\u0006g+j\u0017\u0003\u0012<i.N\b\u0000]2b\u0010U}";
        objectArray[31] = "Jb\"7L^Id5^RN\\x&\u0013NJCn-\"*\u001cJg*.KCJ?.^\u0013\u0018\u001cn7 \u0013V\u0018<K";
        objectArray[32] = "\u0000\u007f>-\u001c;\u00001:\u007f` T<d'\f\u0012\u0006p;~`~U$e0\u0001!U|a@";
        objectArray[33] = "34;\u000b^\u00075%$\u00178\u000145\u0015+8Wfs9\u001bFW(wkg\u0003\u0002=($\u0006\\\u0002e,T";
        objectArray[34] = "0Y)09\u0004mC'wAM\n\u0005)/ \u0011kZ)w$a1R!*1\u0000nRy.A";
        objectArray[35] = ",4`:8]/2wS5$~%2j1\u00142o8<^\u001a0n0<nVzdfS";
        objectArray[36] = "IPs\frR\\Rn\u001b\rFOIW\u001ewHDZ\fYaMCEm\u0006a\u0015G5";
        objectArray[37] = "iaV\u0002\\a,xM\f%\u01feV&\u0016EHg7}Z\u001b\u0015\u001aggN\u001aGg= CC%";
        objectArray[38] = "\nU%ZOFNJ7T$N[W\u0012L\u007f]LJ=X$\u001aZO:GEEZ\u0017>7";
        objectArray[39] = "*|\u001b?Z|,m\u0004#<T\u001cL1\b<|-x\u001a2Xt:n\u0004";
        objectArray[40] = "8[\u000bO\u0015w;]\u001c&\u001cc(w\u0006K\u0016c2F+Z\u000ft5P\u001fZ\u001euT\u0003]\u001c\u001er*\u0003\u0013\u0018L\u000ee\u0000\t]\u0014b$S\u001eVs";
        objectArray[41] = "\u0016K&r#'J\u000esr\u0019y-\u000e!kx%LQ!3|U\u0016Y)ni4IYqj\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "GF%I@6GPgS/jF\\}OCX\u0017\u001b!\u0017\u0016\u000f\u0010LyI_nOL!M/dN_sWTqLBd(";
    }

    private static Class calcClass_118(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemListSetting.calcInt_124(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemListSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_354(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_355(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_356(long l, long l2) {
        int n = ItemListSetting.calcInt_124(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemListSetting.calcClass_118(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemListSetting.calcClass_118(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemListSetting.calcField_354(clazz3, string2, clazz2)) != null) {
                    ItemListSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemListSetting.calcField_355(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemListSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemListSetting.calcClass_118(1536563851539860L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_354(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_355(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_356(long l, long l2) {
        int n = ItemListSetting.calcInt_124(l, l2);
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
                clazz3 = ItemListSetting.calcClass_118(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemListSetting.calcClass_118(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemListSetting.calcMethod_354(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemListSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemListSetting.calcClass_118(1536563851539860L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemListSetting.calcMethod_355(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemListSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemListSetting.calcClass_118(1536563851539860L, 0L);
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

    private static MethodHandle calcMethodHandle_118(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'o' || c == 'v' || c == 'Z' || c == 'S') {
                field = ItemListSetting.calcField_356(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemListSetting.calcMethod_356(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_144(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemListSetting.calcMethodHandle_118(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_147(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemListSetting.class, "calcObject_143", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemListSetting.class, "calcObject_144", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

