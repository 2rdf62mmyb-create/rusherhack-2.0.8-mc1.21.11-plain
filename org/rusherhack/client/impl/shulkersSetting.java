/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.AbstractCommandUtil2;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class shulkersSetting
extends ItemListSetting {
    private final HashMap<Item, Integer> hashMap;
    public final /* synthetic */ Search search;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public JsonElement serializeElement(Item class_17922) {
        long l = longValue ^ 0x6308D6B1776FL;
        shulkersSetting shulkersSetting2 = shulkersSetting3;
        JsonElement jsonElement = super.serializeElement(class_17922);
        shulkersSetting shulkersSetting3 = new JsonObject();
        long cfr_ignored_0 = 0x436D9A9BF61F2E1BL ^ l;
        shulkersSetting shulkersSetting4 = shulkersSetting3;
        long cfr_ignored_1 = 0x40257238FC0D5F36L ^ l;
        shulkersSetting4.add("item", jsonElement);
        Item class_17923 = class_17922;
        shulkersSetting shulkersSetting5 = shulkersSetting2;
        shulkersSetting4.addProperty(StringCapture.calcString_1186(", # ="), shulkersSetting5.calcInt_874(class_17923));
        return shulkersSetting4;
    }

    @Override
    public Item deserializeElement(JsonElement object) {
        JsonObject jsonObject;
        shulkersSetting shulkersSetting2;
        String string;
        long l;
        block8: {
            block7: {
                shulkersSetting shulkersSetting3;
                block6: {
                    l = longValue ^ 0x7315091AC9DFL;
                    string = Search.getString();
                    shulkersSetting shulkersSetting4 = shulkersSetting2;
                    shulkersSetting2 = object;
                    object = shulkersSetting4;
                    shulkersSetting3 = shulkersSetting2;
                    if (string == null) break block6;
                    if (!(shulkersSetting3 instanceof JsonObject)) break block7;
                    shulkersSetting3 = shulkersSetting2;
                }
                jsonObject = (JsonObject)shulkersSetting3;
                long cfr_ignored_0 = 0x389A6681474DB432L ^ l;
                if (jsonObject.has("item")) break block8;
            }
            return null;
        }
        long cfr_ignored_1 = 0x61FEFFF41DEF578CL ^ l;
        shulkersSetting2 = super.deserializeElement(jsonObject.get("item"));
        if (shulkersSetting2 == null) {
            return null;
        }
        Object object2 = jsonObject;
        if (string != null) {
            long cfr_ignored_2 = 0x466AA40ECE1F4E8EL ^ l;
            if (object2.has("color")) {
                long cfr_ignored_3 = 0x6A734416B9C8DD42L ^ l;
                object2 = ((shulkersSetting)object).hashMap.put((Item)shulkersSetting2, jsonObject.get("color").getAsInt());
            }
        }
        return shulkersSetting2;
    }

    public boolean calcBool_98(Item object) {
        shulkersSetting shulkersSetting2 = shulkersSetting3;
        shulkersSetting shulkersSetting3 = object;
        object = shulkersSetting2;
        return super.add(shulkersSetting3);
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x586922287E54L;
        shulkersSetting shulkersSetting2 = iFeature;
        IFeature iFeature = iHideable;
        iHideable = shulkersSetting2;
        long cfr_ignored_0 = 0x2C9ABE1BE88E610AL ^ l;
        long cfr_ignored_1 = 0x2271240BE9F0B82EL ^ l;
        return new AbstractCommandUtil2((shulkersSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds an item to the list");
    }

    @Override
    public String[] getElementAttributes(Item object) {
        long l = longValue ^ 0x1443B0C40BD7L;
        shulkersSetting shulkersSetting2 = shulkersSetting3;
        shulkersSetting shulkersSetting3 = object;
        object = shulkersSetting2;
        if (shulkersSetting3 == null) {
            String[] stringArray = new String[2];
            long cfr_ignored_0 = 0x2447A982C7B7ADFCL ^ l;
            stringArray[3 ^ 3] = "Item";
            long cfr_ignored_1 = 0x277BF66DB57DBA74L ^ l;
            stringArray[2 ^ 3] = "Color";
            return stringArray;
        }
        shulkersSetting shulkersSetting4 = shulkersSetting3;
        Object object2 = object;
        int n = ((shulkersSetting)object2).calcInt_874((Item)shulkersSetting4);
        String[] stringArray = new String[2];
        shulkersSetting shulkersSetting5 = shulkersSetting3;
        Object object3 = object;
        stringArray[3 >> 2] = ((ItemListSetting)object3).getElementDisplayName((Item)shulkersSetting5);
        stringArray[3 >> 1] = Integer.toHexString(n);
        return stringArray;
    }

    public shulkersSetting(Search search, String string, String object) {
        long l = longValue ^ 0x7CA2EEF610BDL;
        shulkersSetting shulkersSetting2 = object2;
        Object object2 = object;
        object = shulkersSetting2;
        ((shulkersSetting)object).search = search;
        long cfr_ignored_0 = 0x7581F17796E9AB4FL ^ l;
        ((ItemListSetting)object)(string, (String)object2, (3 & 5) != 0, ItemRegistry.getItems("shulkers"));
        Object object3 = object;
        ((shulkersSetting)object3).hashMap = new HashMap();
    }

    @Override
    public void reset(boolean bl) {
        shulkersSetting shulkersSetting2;
        long l = longValue ^ 0xCE7B738E270L;
        boolean bl2 = bl;
        shulkersSetting shulkersSetting3 = shulkersSetting2 = this;
        super.reset(bl2);
        shulkersSetting3.hashMap.clear();
    }

    public int calcInt_874(Item object) {
        long l = longValue ^ 0x2C64F2A998B8L;
        shulkersSetting shulkersSetting2 = shulkersSetting3;
        shulkersSetting shulkersSetting3 = object;
        object = shulkersSetting2;
        return object.hashMap.getOrDefault(shulkersSetting3, object.search.colorSetting.getValueRGB());
    }

    @Override
    public void clear() {
        long l = longValue ^ 0x6943FE58FBBEL;
        shulkersSetting shulkersSetting2 = this;
        shulkersSetting2.hashMap.clear();
        super.clear();
    }

    public void doclass_1792(Item object, int n) {
        shulkersSetting shulkersSetting2;
        Object object2;
        long l = longValue ^ 0x41386076600DL;
        String string = Search.getString();
        shulkersSetting shulkersSetting3 = shulkersSetting4;
        shulkersSetting shulkersSetting4 = object;
        Object object3 = object = shulkersSetting3;
        if (string != null && ((shulkersSetting)(object2 = object3)).calcBool_98((Item)(shulkersSetting2 = shulkersSetting4))) {
            object3 = object.hashMap.put((Item)shulkersSetting4, n);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                shulkersSetting.longValue = VectorUtil.calcUtil3_2(-4724765170143662462L, 8058410058798884941L, MethodHandles.lookup().lookupClass()).calcLong_10(65727760245674L);
                shulkersSetting.listOfObject = new Object[44];
                shulkersSetting.listOfString_2 = new String[44];
                shulkersSetting.doVoid_727();
                shulkersSetting.map = new HashMap<K, V>(13);
                var0 = shulkersSetting.longValue ^ 68236854549485L;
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
                var9_3 = new String[11];
                var7_4 = 0;
                var6_5 = "3\u00d1\u00dd\"\u0092\u008e\u00d3\t\u0017\u0005\u00ee%\u0001\u0013\u00a5\u00f1\u0010\u0011d\u0092\u00d0D<!.6W\u0006\u001am\u00d5V\u0086\u0010<\u008e\u00e6\u00b2\u0098\u0006\u008e\u001f\\B\u00e9\u00b3\"b(\u00d2\u0010\u00b4p\u00b7\u00f53=\u008f2\u00b6A\u007f\u0084\u00a0\u00c4\u009dm0\u0013\u00b0\u00b4\u0081.\u00d5\u00b5K\u0011_\u00cf\u00e8\u00f7\u00ba\u00fc\u00a3\u00f4\u00fc)Ih\u00a8\u00b77\u008a\u0002p\u001ct\u0004\u008d\u00ff3\u00e5\u00b1Gx\u00f0m\t?Y\u00dc\u0004\u001f\bt\u00f1\u0010do\u00de\u00b8\u00eb\"\u00bafI\u00c2J\u000e\u00a0\u00e0A\u008f\u0010-0o8\u00cb\u0015\u0013\u00c2\u0090\u0014\u00ce\u00b5d\u001b\u00eb\u00d8\u0010\u00a4\u00damH\u0082\u0013\u0011\u00a4\u0090\u00c3\u00f4\u00e5\u00f3^\u00f3\t\u0018\u00e4TJ\u0096:o\u001a`\u007f\u0083x\u00872\u00b3\u00d6\u00e3\u00a0\u00aenx6\u00904\u008f";
                var8_6 = "3\u00d1\u00dd\"\u0092\u008e\u00d3\t\u0017\u0005\u00ee%\u0001\u0013\u00a5\u00f1\u0010\u0011d\u0092\u00d0D<!.6W\u0006\u001am\u00d5V\u0086\u0010<\u008e\u00e6\u00b2\u0098\u0006\u008e\u001f\\B\u00e9\u00b3\"b(\u00d2\u0010\u00b4p\u00b7\u00f53=\u008f2\u00b6A\u007f\u0084\u00a0\u00c4\u009dm0\u0013\u00b0\u00b4\u0081.\u00d5\u00b5K\u0011_\u00cf\u00e8\u00f7\u00ba\u00fc\u00a3\u00f4\u00fc)Ih\u00a8\u00b77\u008a\u0002p\u001ct\u0004\u008d\u00ff3\u00e5\u00b1Gx\u00f0m\t?Y\u00dc\u0004\u001f\bt\u00f1\u0010do\u00de\u00b8\u00eb\"\u00bafI\u00c2J\u000e\u00a0\u00e0A\u008f\u0010-0o8\u00cb\u0015\u0013\u00c2\u0090\u0014\u00ce\u00b5d\u001b\u00eb\u00d8\u0010\u00a4\u00damH\u0082\u0013\u0011\u00a4\u0090\u00c3\u00f4\u00e5\u00f3^\u00f3\t\u0018\u00e4TJ\u0096:o\u001a`\u007f\u0083x\u00872\u00b3\u00d6\u00e3\u00a0\u00aenx6\u00904\u008f".length();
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
                    var9_3[var7_4++] = shulkersSetting.calcString_663(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "h\u0087) =\u00bb\u00f8\u00ed\u000e\u00bc\u0018\u00ff\u00fe\u00a8*\u0085\u0010T\u00e7=\u00da0\u00c11_Bp\u0091d\u00ae|\u0012!";
                    var8_6 = "h\u0087) =\u00bb\u00f8\u00ed\u000e\u00bc\u0018\u00ff\u00fe\u00a8*\u0085\u0010T\u00e7=\u00da0\u00c11_Bp\u0091d\u00ae|\u0012!".length();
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
                    var9_3[var7_4++] = shulkersSetting.calcString_663(var10_9).intern();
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
        shulkersSetting.listOfString = var9_3;
        shulkersSetting.listOfString_1 = new String[11];
        shulkersSetting.listOfString[5] = "\u00f9?\u00d4-^\u00d7\u00d5.";
        shulkersSetting.listOfString[6] = "\u00e0sK\u00e1\u00ad)\u0088d";
        shulkersSetting.listOfString[10] = "Z\u00c4\u0085\u0085i\u00b0mx";
        shulkersSetting.listOfString_2[3] = "java/lang/Integer";
        shulkersSetting.listOfString_2[10] = "java/lang/Boolean";
        shulkersSetting.listOfString_2[14] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_338(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_663(byte[] byArray) {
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

    private static String calcString_664(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x71D1;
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
            shulkersSetting.listOfString_1[n2] = shulkersSetting.calcString_663(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_875(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = shulkersSetting.calcString_664(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_989(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_875(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 11;
            case 2 -> 21;
            case 3 -> 44;
            case 4 -> 60;
            case 5 -> 48;
            case 6 -> 16;
            case 7 -> 10;
            case 8 -> 12;
            case 9 -> 35;
            case 10 -> 54;
            case 11 -> 58;
            case 12 -> 22;
            case 13 -> 37;
            case 14 -> 13;
            case 15 -> 41;
            case 16 -> 26;
            case 17 -> 18;
            case 18 -> 32;
            case 19 -> 31;
            case 20 -> 62;
            case 21 -> 20;
            case 22 -> 39;
            case 23 -> 14;
            case 24 -> 38;
            case 25 -> 34;
            case 26 -> 43;
            case 27 -> 52;
            case 28 -> 3;
            case 29 -> 1;
            case 30 -> 36;
            case 31 -> 40;
            case 32 -> 55;
            case 33 -> 28;
            case 34 -> 33;
            case 35 -> 23;
            case 36 -> 59;
            case 37 -> 42;
            case 38 -> 27;
            case 39 -> 51;
            case 40 -> 17;
            case 41 -> 30;
            case 42 -> 56;
            case 43 -> 49;
            case 44 -> 2;
            case 45 -> 8;
            case 46 -> 4;
            case 47 -> 57;
            case 48 -> 0;
            case 49 -> 47;
            case 50 -> 50;
            case 51 -> 46;
            case 52 -> 6;
            case 53 -> 19;
            case 54 -> 29;
            case 55 -> 45;
            case 56 -> 15;
            case 57 -> 25;
            case 58 -> 5;
            case 59 -> 53;
            case 60 -> 63;
            case 61 -> 61;
            case 62 -> 24;
            default -> 7;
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
        shulkersSetting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_727() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";^i[xT%Vs\u0014\u001e@\"WR[&";
        objectArray[1] = "uw\u0019\u0000?\u0016~x\bO^\u0018us\f\u0015";
        objectArray[2] = "@&s2B\u0017K)b}%\u0015^\"b6\u001e";
        objectArray[3] = Integer.TYPE;
        shulkersSetting.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\bZh[:\b\u0014@j\u0007 \u001c\u0004C!\u0016$\u0014\u0002F{[)\r\u000e\u0006|\u0010<\t\u000eFh[\u000b\u0012\u000bG}&-\t\u0013Aa\u0012";
        objectArray[5] = "$8!4g^8\"#h}J(!hyyB.$24|F;&h\u036a";
        objectArray[6] = "\u0012'Oo\u0001\u001c\u000e=M3\u001b\b\u001e>\u0006\"\u001f\u0000\u0018;\\o\u001a\u0004\r9\u0006\u02e6";
        objectArray[7] = "\u0006v?1|c\n~>z5k\u0016v<1Q\u007f\nw\u0017s~a\u0000w&";
        objectArray[8] = "\u0001{Wg*-\u0001{@;&\"\u001b0@%&7\u001cA\u0012~~v";
        objectArray[9] = "G4/*V7G48vZ8]\u007f8hZ-Z\u000ej1\n";
        objectArray[10] = Boolean.TYPE;
        shulkersSetting.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "v\nPiO\u0013}\u0005A&2\u000bn\u0002Ho";
        objectArray[12] = "(}A*VG4gCvLS$d\bgK@\"!SpM^4!kePZ\u0012{OhW";
        objectArray[13] = "\u0004W\u0005~F\u0005\u0018M\u0007\"\\\u0011\bNL3[\u0002\u000e\u000b\u0001?Y\u001d\nK\u0006~U\u0002\fP\u000f5Z\u0004Ev\u0016\"]\u001e\ff\u0003 @\u0005\u0019@";
        objectArray[14] = Void.TYPE;
        shulkersSetting.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "}\r9<\u0005xq\u00058wLpm\r:<(dq\f\u001bp\br}\u0016";
        objectArray[16] = "w\bw\u0018%\"|\u0007fWE;p\u000bd\u000b";
        objectArray[17] = "t\u0015}v(;h\u000f\u007f*2/x\f4;6'~\tnv;>rIi=.:r\t}v\u0013:~\nV1):H\u0002n,3 |";
        objectArray[18] = "L\u0002n\b\u0019)9\"e\u0007\bfD:v\u0000\u0001/,";
        objectArray[19] = "Wh\u007fX*o\u0003;,>%p\u0015\u0010gr's\u0000*yBJf\u0014om^7mV:\u001dE7%\u00197`Nupi,`\u0006:}\u0014'\"SJ";
        objectArray[20] = "\\J&\u0010x\t\u000e\bb\r\u0004O\fU \fC_e\u000bm\u0005aK\u001fH-\u001db1\\J&\u0010x\t\u000e\bb\r\u0004";
        objectArray[21] = "J+Z\u0000\u0000`\u001a6YS|\u0208vwTQ\u001d~\u001dwA\u001bE\u0018I/\\Q\u0000}\u0019&Q\u0012|";
        objectArray[22] = "\u0001 \u0002(\u0019\u0010\u000eh\fsdN\u0006,!&\tD\u00066\u0010\u000e\u0005Z\u00134\u00053\"H\u000e=l\u007f\u0000\u0019\n6\u0007\u007f\u0015SRP\\{^\u0018\t\"\n#\u0001^k";
        objectArray[23] = "e\u0015Z\t)\u0013>\u001f^\u0017R\u00043\u0002<\f6\u00163$-/RQn\u001a\u0007\u001f(\u0012.\u0002\u0004e";
        objectArray[24] = "\u0006\u0010\u0004\u0005t\fRCWc\u007f\u001aUF\u001cc}O^Q\f^-\u001cHRf";
        objectArray[25] = "j-3\u007fv.8owb\nw5*\u0016gnk>Vr>ns),1~vpS";
        objectArray[26] = "tzRcZNceWmeXqu/l\\\u000b${]:\u0004Tb\u0019\u0012>\u000f\no&\u0016`\u001d_\u001dp\u001e:\u001b[  M,\u00181";
        objectArray[27] = "\u0017\r\u007fjDLG\u0010|98OF\u0016tj\\UY\u0001XgUQF\ni\u0003\u0005P\u0013\rsh\u0005EYU\u0015>Z^\u0010\u001e*:\u0004LEl";
        objectArray[28] = ";W&aJdo\u001a'4z\u04e8\u0000\u001c7i\u0016axG=m\b";
        objectArray[29] = "\u001fq\u0016?p{Oq\u00111\u0001h.|\u0015a8&\\*M>~D\u001eu\u0016bc6H-I$\u0001";
        objectArray[30] = "U|W\u0001tyBcR\u000fKoPsrD,~QeVOK6\u0005%\u0013\\9`]zU>!8A#ZDzkS$*Wz`Bu\u0017\u0007)vA\u001f";
        objectArray[31] = "^SS\u000eO\u001a\u000eNP]3\u000eb\fZ\\\n\u0006\u001cNS\u0015\\b\\Q\u0002^W\u001c\u001eXK\b3";
        objectArray[32] = "+Z[L\u001b\u0014{GX\u001fg\u0003zG|A\n\tz]Ml\u001b\u0010mZ[X\u001b\u0001l;\fA_\rqP\fT\u0015U\u0017W\b@\u0016\u0017.V^J\bl";
        objectArray[33] = "?C;\u0019{8;\u001d)L\tho]\u0018YHa~!k\u0012mbx[(Rua\u0002";
        objectArray[34] = "|]_#4-(\u0010^v\u0004\u051cG\u001d\u001c)=15KDv{S";
        objectArray[35] = "pqfFcc\u007f\u007f*M\u0012\"@0a\u0015+l2f9Jm\u000ep9b\u0016p|&a=P\u0012";
        objectArray[36] = "\u0005\u0003d 9\u007f\u0012\u001ca.\u0006o\u0001\u001c\u0019/?:U\u0002kyge\u0013`$}l;\u001e_ #~nl";
        objectArray[37] = "7J\u0019K\u00053gW\u001a\u0018y\u017f\u000b\u0016\u0017\u001a\u0018-`\u0016\u0002P@K1\u001b\u0017G\u00031r[\u000fDy";
        objectArray[38] = "`-V\u007fk\u00072o\u0012b\u0017C>\u0016@~LC#7Ka\u0017\u0005i2HtmF)*K\u000e'\u0006coO|q^<)-";
        objectArray[39] = "t[\u0018L{`$F\u001b\u001f\u0007t%A\u001f_fq,[\u0000HJ|%_\u001fC{\u0018uX\u0018\u001eu'q\u0006\nK\u0007%,\u0002\u0013Cl%9HK%";
        objectArray[40] = "\u0017 2\u0017;(\u0000?7\u0019\u00047\u00178O\u0018=mG!=Ne2\u0001CpMho\u0002& De,~";
        objectArray[41] = "^\u001fQfaH\u000e\u0002R5\u001d\u0179b@\u0004m{P\u0010\u0014W>";
        objectArray[42] = "s`.5$'#}-fX<O:4&ho1ny'=";
        Object[] objectArray2 = objectArray;
        objectArray[43] = ",I}\u001c?\nx\u001a.z'\u0005nvd\u0007g\br\u000boE2xi\u000b'\n?\u0005bIrz$\u0005*\u0006\u007f\u0007/G\u007fv";
    }

    private static Class calcClass_644(long l, long l2) {
        Class<?> clazz = null;
        int n = shulkersSetting.calcInt_875(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            shulkersSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1932(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1933(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1934(long l, long l2) {
        int n = shulkersSetting.calcInt_875(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = shulkersSetting.calcClass_644(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = shulkersSetting.calcClass_644(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = shulkersSetting.calcField_1932(clazz3, string2, clazz2)) != null) {
                    shulkersSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = shulkersSetting.calcField_1933(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        shulkersSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = shulkersSetting.calcClass_644(81344027711642L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1932(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1933(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1934(long l, long l2) {
        int n = shulkersSetting.calcInt_875(l, l2);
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
                clazz3 = shulkersSetting.calcClass_644(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = shulkersSetting.calcClass_644(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = shulkersSetting.calcMethod_1932(clazz, string, clazz2, n2, classArray2)) != null) {
                        shulkersSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = shulkersSetting.calcClass_644(81344027711642L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = shulkersSetting.calcMethod_1933(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        shulkersSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = shulkersSetting.calcClass_644(81344027711642L, 0L);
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

    private static MethodHandle calcMethodHandle_644(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == '\u00c9' || c == 'H' || c == '\u00ea') {
                field = shulkersSetting.calcField_1934(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = shulkersSetting.calcMethod_1934(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_876(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = shulkersSetting.calcMethodHandle_644(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_990(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(shulkersSetting.class, "calcObject_875", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(shulkersSetting.class, "calcObject_876", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

