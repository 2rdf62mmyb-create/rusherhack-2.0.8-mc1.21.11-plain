/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.Object2IntOpenHashMapItemData;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class StringUtilsUtil
extends JsonArrayUtil2<Object2IntOpenHashMapItemData> {
    public final /* synthetic */ AutoTrader autoTrader;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public void setObject2IntOpenHashMapItemData(Object2IntOpenHashMapItemData jsonSerializable) {
        long l = longValue ^ 0x7A41D8B13426L;
        StringUtilsUtil stringUtilsUtil = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = stringUtilsUtil;
        ((JsonArrayUtil2)jsonSerializable).getList().remove(jsonSerializable2);
        AutoTrader autoTrader = AutoTrader.autoTrader;
        autoTrader.int2ObjectMap.clear();
    }

    public void doVoid_514() {
        long l = longValue ^ 0x279B782EE9CEL;
        this.getList().clear();
        AutoTrader autoTrader = AutoTrader.autoTrader;
        autoTrader.int2ObjectMap.clear();
    }

    public StringUtilsUtil(AutoTrader autoTrader, String jsonArrayUtil2) {
        long l = longValue ^ 0x497A5D75FCF4L;
        StringUtilsUtil stringUtilsUtil = jsonArrayUtil22;
        JsonArrayUtil2 jsonArrayUtil22 = jsonArrayUtil2;
        jsonArrayUtil2 = stringUtilsUtil;
        long cfr_ignored_0 = 0xBCB293BC3F4B232L ^ l;
        ((StringUtilsUtil)jsonArrayUtil2).autoTrader = autoTrader;
        jsonArrayUtil2(NameFix.fix(StringUtils.calcString_1250("\u0005$\u0010>\u0010#\u00055\u0001#")), (String)((Object)jsonArrayUtil22));
    }

    public Object2IntOpenHashMapItemData calcObject2IntOpenHashMapItemData(JsonElement object) {
        Object2IntOpenHashMap object2IntOpenHashMap;
        Item class_17922;
        int n;
        Item class_17923;
        int n2;
        Item class_17924;
        long l;
        block8: {
            Object object2;
            int n3;
            block7: {
                l = longValue ^ 0x54D86C5A3FE6L;
                StringUtilsUtil stringUtilsUtil = object3;
                Object object3 = object;
                object = stringUtilsUtil;
                object3 = object3.getAsJsonObject();
                long cfr_ignored_0 = 0x70660AA37365620CL ^ l;
                class_17924 = (Item)((Holder.class_6883)BuiltInRegistries.ITEM.method_10223(Identifier.method_12829((String)object3.get("firstToSell").getAsString())).get()).value();
                long cfr_ignored_1 = 0x440FE10AB5DA72ECL ^ l;
                n2 = object3.get("firstToSellMaxPrice").getAsInt();
                long cfr_ignored_2 = 0x42A12E3B6A5ED3C6L ^ l;
                class_17923 = (Item)((Holder.class_6883)BuiltInRegistries.ITEM.method_10223(Identifier.method_12829((String)object3.get("secondToSell").getAsString())).get()).value();
                long cfr_ignored_3 = 0x3AAB0AF4FA2AD4A4L ^ l;
                n = object3.get("secondToSellMaxPrice").getAsInt();
                long cfr_ignored_4 = 0x5004E89791FFFB3EL ^ l;
                class_17922 = (Item)((Holder.class_6883)BuiltInRegistries.ITEM.method_10223(Identifier.method_12829((String)object3.get("toBuy").getAsString())).get()).value();
                long cfr_ignored_5 = 0x628F64E5160B8D74L ^ l;
                n3 = VoidUtil8.getInt_78();
                object2IntOpenHashMap = new Object2IntOpenHashMap();
                long cfr_ignored_6 = 0x14FAF46360741EACL ^ l;
                object3 = object3.get("toBuyEnchants");
                object2 = object3;
                if (n3 != 0) break block7;
                if (!(object2 instanceof JsonArray)) break block8;
                object2 = object3;
            }
            for (JsonElement jsonElement : (JsonArray)object2) {
                JsonElement jsonElement2;
                if (n3 == 0) {
                    if (!(jsonElement instanceof JsonObject)) continue;
                    jsonElement = jsonElement2;
                }
                jsonElement2 = (JsonObject)jsonElement;
                try {
                    JsonElement jsonElement3 = jsonElement2;
                    long cfr_ignored_7 = 0x664BE748BFD78249L ^ l;
                    jsonElement2 = Identifier.method_12829((String)jsonElement3.get("id").getAsString());
                    long cfr_ignored_8 = 0x321FF5974FDB9DD9L ^ l;
                    int n4 = jsonElement3.get("level").getAsInt();
                    object2IntOpenHashMap.put((Object)ResourceKey.method_29179((ResourceKey)Registries.ENCHANTMENT, (Identifier)jsonElement2), n4);
                }
                catch (Exception exception) {
                    Object object4 = object;
                    long cfr_ignored_9 = 0x291AFF7577EB9EA7L ^ l;
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[3 & 4] = exception;
                    ((StringUtilsUtil)object4).autoTrader.getLogger().error("Failed to decode enchantment", objectArray);
                    if (n3 == 0) continue;
                }
            }
        }
        long cfr_ignored_10 = 0x3A9BFA5DEBCC26C1L ^ l;
        return new Object2IntOpenHashMapItemData(class_17924, n2, class_17923, n, class_17922, (Object2IntOpenHashMap<ResourceKey<Enchantment>>)object2IntOpenHashMap, Short.MAX_VALUE);
    }

    public void setObject2IntOpenHashMapItemData_2(Object2IntOpenHashMapItemData jsonSerializable) {
        long l = longValue ^ 0x6CC238131A37L;
        StringUtilsUtil stringUtilsUtil = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = stringUtilsUtil;
        super.setJsonSerializable(jsonSerializable2);
        AutoTrader autoTrader = AutoTrader.autoTrader;
        autoTrader.int2ObjectMap.clear();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        StringUtilsUtil.longValue = VectorUtil.calcUtil3_2(1765327993639533626L, 8334284225816319170L, MethodHandles.lookup().lookupClass()).calcLong_10(160472676855673L);
                        StringUtilsUtil.listOfObject = new Object[61];
                        StringUtilsUtil.listOfString_2 = new String[61];
                        StringUtilsUtil.doVoid_515();
                        StringUtilsUtil.map = new HashMap<K, V>(13);
                        var11 = StringUtilsUtil.longValue ^ 83117563681734L;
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
                        var20_3 = new String[10];
                        var18_4 = 0;
                        var17_5 = "p_\u00c1\u00a6;0\u0087O\u00c8|\u00ab\u0016\u00857\u00b8\u00f9\u00d1*\u00b0\u00dd\u00a5\u00bb7\u0097\u0010U\u00d0\u009ed3G\u00ca1\u0011\u00c1\u00eb\u0099VZ\u000fo8|_sS\u008b\u00fb\u00baO\u0091\u00e4\u00efUk\u00e5b\u00afO\u00bb\u00b1\u0000\r\u00f9\u000b\u00809\u00e3\u00e6\u00c85\u00de}\u00ac\u00bd,~G.0\u0019nPx\u00ab\u009cxf\u001e\u00d5\u00a3\u00b3\u0012\u00de\b\n\u00f1\u00c0\u0010|\bb]j3X\u0080\u00e5L\u009e\u00d5\u00d3\")\u00dd\u0018\u00cf\u00154\u00ce\u00cd<r5\u00e0\u0006\u00e7\u00ad\u00f9B\u0098\u009e\u00b1\u00b7)\u00e9\u009d\u0001\t\u00b0\u0018\u00d5\u00e6\r\u0084\u00c5\u00c4\u00cep\u0097?W\u0091\u00a2\u00d6+\u00f9R\u0082\u00d8\u0099p\u0012W~(\u00ea\u00d7\u00c3\u0091\u00d2\u009a\u001f_\\\u00fd\u00d5\u0095N\u0007\u00ab\u00c1\u0018\u00d5V\u009d\u00bb\u00a5f\u00e5\u009e\u00f5\u0086\u00ce\u0000\u00aa\u00ef~\u00ab\u00eft\u00cf\u00a4!4\u00ec()y=X\u00d3\u00e4Y\u00e7\u00af\u0081\u0095\u0081\u0097X\u00feN\u0003\u00b9hTh\u001es\n\u0087!\u00cd\u00c9\u0012\u00ba\u00a3\u00e2\u0090\u00c1np\u0015u\u00f0\u00df";
                        var19_6 = "p_\u00c1\u00a6;0\u0087O\u00c8|\u00ab\u0016\u00857\u00b8\u00f9\u00d1*\u00b0\u00dd\u00a5\u00bb7\u0097\u0010U\u00d0\u009ed3G\u00ca1\u0011\u00c1\u00eb\u0099VZ\u000fo8|_sS\u008b\u00fb\u00baO\u0091\u00e4\u00efUk\u00e5b\u00afO\u00bb\u00b1\u0000\r\u00f9\u000b\u00809\u00e3\u00e6\u00c85\u00de}\u00ac\u00bd,~G.0\u0019nPx\u00ab\u009cxf\u001e\u00d5\u00a3\u00b3\u0012\u00de\b\n\u00f1\u00c0\u0010|\bb]j3X\u0080\u00e5L\u009e\u00d5\u00d3\")\u00dd\u0018\u00cf\u00154\u00ce\u00cd<r5\u00e0\u0006\u00e7\u00ad\u00f9B\u0098\u009e\u00b1\u00b7)\u00e9\u009d\u0001\t\u00b0\u0018\u00d5\u00e6\r\u0084\u00c5\u00c4\u00cep\u0097?W\u0091\u00a2\u00d6+\u00f9R\u0082\u00d8\u0099p\u0012W~(\u00ea\u00d7\u00c3\u0091\u00d2\u009a\u001f_\\\u00fd\u00d5\u0095N\u0007\u00ab\u00c1\u0018\u00d5V\u009d\u00bb\u00a5f\u00e5\u009e\u00f5\u0086\u00ce\u0000\u00aa\u00ef~\u00ab\u00eft\u00cf\u00a4!4\u00ec()y=X\u00d3\u00e4Y\u00e7\u00af\u0081\u0095\u0081\u0097X\u00feN\u0003\u00b9hTh\u001es\n\u0087!\u00cd\u00c9\u0012\u00ba\u00a3\u00e2\u0090\u00c1np\u0015u\u00f0\u00df".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = StringUtilsUtil.calcString_390(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "`\u00e2\u00dd\u00d0&\u00b7k\u009ed\u00f8D\u008e\u0016\u009ad\u00a0\u0092\u00ac!\u00be1\u0016\u00a0\u0010E\u00f1\u0091\u009b\u00f2\u00f7\u009fm\u0010\u00e8)\u00e3\u0085\t\u007f\u00df\u00c9\u0089\u00c81\u00d4\u00f4\u009f\u00d5\u00c3";
                            var19_6 = "`\u00e2\u00dd\u00d0&\u00b7k\u009ed\u00f8D\u008e\u0016\u009ad\u00a0\u0092\u00ac!\u00be1\u0016\u00a0\u0010E\u00f1\u0091\u009b\u00f2\u00f7\u009fm\u0010\u00e8)\u00e3\u0085\t\u007f\u00df\u00c9\u0089\u00c81\u00d4\u00f4\u009f\u00d5\u00c3".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = StringUtilsUtil.calcString_390(var21_9).intern();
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
                StringUtilsUtil.listOfString = var20_3;
                StringUtilsUtil.listOfString_1 = new String[10];
                StringUtilsUtil.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00d1\u00c8\u001b\u00ae-F5\b\u000fw\u00e0\u000b\u00b5;\u00dfV";
                var5_15 = "\u00d1\u00c8\u001b\u00ae-F5\b\u000fw\u00e0\u000b\u00b5;\u00dfV".length();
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
        StringUtilsUtil.listOfLong = var6_12;
        StringUtilsUtil.listOfInteger = new Integer[2];
        StringUtilsUtil.listOfString_2[2] = "java/lang/Void";
        StringUtilsUtil.listOfString_2[8] = "java/lang/Boolean";
        StringUtilsUtil.listOfString_2[17] = "java/lang/Integer";
    }

    private static Exception calcException_5(Exception exception) {
        return exception;
    }

    private static String calcString_390(byte[] byArray) {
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

    private static String calcString_391(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x575C;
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
            StringUtilsUtil.listOfString_1[n2] = StringUtilsUtil.calcString_390(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_587(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringUtilsUtil.calcString_391(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_653(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_585(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x40E1;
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
            StringUtilsUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_586(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = StringUtilsUtil.calcInt_585(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_654(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_587(long l, long l2) {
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
            case 1 -> 20;
            case 2 -> 23;
            case 3 -> 38;
            case 4 -> 56;
            case 5 -> 25;
            case 6 -> 34;
            case 7 -> 6;
            case 8 -> 0;
            case 9 -> 37;
            case 10 -> 7;
            case 11 -> 17;
            case 12 -> 16;
            case 13 -> 52;
            case 14 -> 44;
            case 15 -> 1;
            case 16 -> 22;
            case 17 -> 32;
            case 18 -> 35;
            case 19 -> 41;
            case 20 -> 54;
            case 21 -> 2;
            case 22 -> 31;
            case 23 -> 47;
            case 24 -> 11;
            case 25 -> 27;
            case 26 -> 50;
            case 27 -> 10;
            case 28 -> 46;
            case 29 -> 59;
            case 30 -> 36;
            case 31 -> 48;
            case 32 -> 24;
            case 33 -> 29;
            case 34 -> 9;
            case 35 -> 61;
            case 36 -> 12;
            case 37 -> 33;
            case 38 -> 62;
            case 39 -> 8;
            case 40 -> 5;
            case 41 -> 26;
            case 42 -> 21;
            case 43 -> 51;
            case 44 -> 45;
            case 45 -> 4;
            case 46 -> 28;
            case 47 -> 30;
            case 48 -> 63;
            case 49 -> 40;
            case 50 -> 53;
            case 51 -> 3;
            case 52 -> 49;
            case 53 -> 19;
            case 54 -> 13;
            case 55 -> 60;
            case 56 -> 55;
            case 57 -> 57;
            case 58 -> 18;
            case 59 -> 14;
            case 60 -> 42;
            case 61 -> 58;
            case 62 -> 15;
            default -> 43;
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
        StringUtilsUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_515() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "zftR<sf|v\u000e&gv\u007f=\u001f\"opzgR'kex=\u01f8";
        objectArray[1] = "60TI&\u0005**V\u0015<\u0011:)\u001d\u00048\u0019<,GI=\u001d).\u001d\u0086";
        objectArray[2] = Void.TYPE;
        StringUtilsUtil.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "M<2\u001c'6Q&0@=\"A%{Q9*G !\u001c<.R\"{\u0087";
        objectArray[4] = "WE\u00004[OSX\u0000%FO\u0010WO2ASJXBo\\HJB\u0000\b[R\f~L+PEJ|O1";
        objectArray[5] = "u5,}`\u0006i/.!z\u0012y,e0~\u001a\u007f)?}{\u001ej+e\u02d3";
        objectArray[6] = "\u0005qE)\u0000\u007f\u001by_fbc\u001cd";
        objectArray[7] = "1\u0016\u001e?K::\u0019\u000fp*41\u0012\u000b*";
        objectArray[8] = Boolean.TYPE;
        StringUtilsUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = ">8%:/a\"\"'f5u2!lw2f4d.{:s8$%:\u0014X>-";
        objectArray[10] = "^b'y?ZUm66BBFj?\u007f";
        objectArray[11] = "\u00060HO=\u0000s\u0010C@,O\u0012\u001eHK(\u0015f";
        objectArray[12] = "\n/\u001a\u000f[A\u0006'\u001bD\u0012I\u001a/\u0019\u000fv]\u0006.2MYC\f.\u0003";
        objectArray[13] = "(>GAr\u0010(>P\u001d~\u001f2uP\u0003~\n5\u0004\u0006\\-H";
        objectArray[14] = "6h@\f\u001bZ6hWP\u0017U,#WN\u0017@+R\u0006\u001b@\u0003";
        objectArray[15] = "\u0018gx\u0007\u0015k\u0018go[\u0019d\u0002,oE\u0019q\u0005];\u0010J0";
        objectArray[16] = "C \u0014Ib\u0014](\u000e\u0006\u0003\u0011](\rF-\r";
        objectArray[17] = Integer.TYPE;
        StringUtilsUtil.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "2\r\"uQ),\u00058:6(=\u001e5`\u0010.";
        objectArray[19] = ":I\u0000sF\u0019&S\u0002/\\\r6PI>X\u00050U\u0013sU\u001c<\u0015\u00018U\u0018 I\u0002sY\u00031N\u000b8\u001a!:_\u00121Q";
        objectArray[20] = "S$V\u0005t!O>TYn5_=\u001fHi&Yx]Da3U8V\u0005O\u0018S1VNt";
        objectArray[21] = "}ldqecqde:,kmlgqH\u007fqmH-pmg";
        objectArray[22] = "\u0002\u0012R\u0012~\u000e\u001e\bPNd\u001a\u000e\u000b\u001b_`\u0012\b\u000eA\u0012e\u0016\u001d\f\u001b\u0340";
        objectArray[23] = "+^T\u0001\u001as'VUJS{;^W\u00017o'_vM\u0017y+E";
        objectArray[24] = "\u0002z}\u001f43\tulP_'\u000b~{\ns0\u0006";
        objectArray[25] = "\u0013)[m_A\u0013)L1SN\tbL/S[\u000e\u0013\u0018z\u0000\u001c";
        objectArray[26] = "a0I\u0014\u0000\u0017e-I\u0005\u001d\u0017&\"\u0006\u0012\u001a\u000b|-\u000bO\u0001\u001cb!\u0004\u0015\u001dPG&\r\u0004\r\n:\r\t\u0015!\u000em*/\u0000\u001d\u0016E%\u0017";
        objectArray[27] = "e$,JgZe$;\u0016kU\u007fo;\bk@x\u001en\\2\u0003/\"4\u0005y@Tw`\\9";
        objectArray[28] = "2x\u0011'|e.b\u0013{fq>aXjab8$\u0003}g|.$%}|y3m#}g|.";
        objectArray[29] = "\u001f9':\u001b\u0010\u0003#%f\u0001\u0004\u0013 nw\u0006\u0017\u0015e#{\u0004\b\u0011%$:\b\u0017\u0017>-q\u0007\u0011^\u00184f\u0000\u000b\u0017\b!d\u001d\u0010\u0002.";
        objectArray[30] = "pcc\u000f<\u0000pctS0\u000fj(tM0\u001amY \u0018cZ";
        objectArray[31] = "/dEi[4eo\u0005:6\u01ee\u00157\u0017b\u0006h$}\u001c\"U";
        objectArray[32] = "\u0016\u0012\u0017Ocd\u001a\u0014\u0007V\u001f2K\r\"VD!\\\u0010\rB\u001fb\u0016O\rH`'KK\u0000-";
        objectArray[33] = "\u0012\u0019V$GzY\u0007L2-lL\nO8->N\u0003TsOjUV\u001eB";
        objectArray[34] = "1i|\u0014)\u0019cr2\u0012\u0010\u001f7}p+-D!}7J(\u0015g`\f";
        objectArray[35] = "S\u001f\t[W.Y\u001dN\u0005(0R]sYG0R[7SJgU\u0010\u0007\\\u0010`G!";
        objectArray[36] = "k\u000f;\\1b<\u0000j\u001cQez\u0007}I-c|jlD!;?\n>_o=\u0006";
        objectArray[37] = "U\u001dTG#.^\u0003\u0016FB\u0182;\nP\u0018?7D\fVB{R";
        objectArray[38] = "\bBiI\u0013W\u0004DyPo\u0001U]\\P-\u0015_GRA\r\u0003S]\u0015D\u0005\u0014\b\\*QW\u0016X!";
        objectArray[39] = "\u0012Y&k\u00059H_7\u0006\u04f6SM\u0003\"hRiHF:<9j\u0012[77[>\t\u000e}\u0006";
        objectArray[40] = "3\u0005U\u007f\u000fVbMZ3jW/I(|WT\"\u000eIy\u0006\u0012?5B=ZR7JD;\u0000\u0016R_Tq\u0017J-YR+S/";
        objectArray[41] = "\\*\u001f\u001f\fNDjW\u0005r[[j%SOOF-DV\u001e\t[\u0016";
        objectArray[42] = "x\r\u00109R0\"\u0014\u0003>9`\u001bRKk_)d\u0017\u0016oRL$]E3\\3a\u0000A>9";
        objectArray[43] = "Vr@o%\u001e\u0004i\u000ei\u001c\u001eTmv=l\u0002=+Bkp\u0007S)T<,~";
        objectArray[44] = "qO'R7=1I}JFj)X+IF8+Q0\u0002$l0\u0004z3";
        objectArray[45] = "\"O\u00070H_xI\u0016]\u027d5~@_m\u0019\u00044K\u001f>";
        objectArray[46] = "hmg\u001aOL0a`\u001b2Q,}n\u001a2\u0003f9o\u0005MF;=b`\rGfdu\u001eL\u00047|\tYTX$6k\rO\rn\u0007";
        objectArray[47] = "bd.-H\n8b?@\u0505`4a1\"\bY8g!;tY8e#+N\\}}w@";
        objectArray[48] = "gZ\u001a\u0000j1=Q\rR\n=;G\u0017\nf\u000fl\nNR;XgZ\u001a\u0000j1=Q\rR\n1=T\u001d\tqf/\u0002\u001dm;9;V\u0017\u0004a2,\u0004w";
        objectArray[49] = "\u0002\u0001\"q>9\u0017Fyq\u00015\u0006\u0007|vm\u0007RC&+:P\u0002\u0010s{e+U\u0002%{\u0001:WAmo{\"\u0017\tw\u0011";
        objectArray[50] = "\u001b\u0005!IdO\u0017\u00031P\u0018\u0019F\u001a\u0014PY\u0010Wf7W(\u000bN\u00191QrO+";
        objectArray[51] = "X0\u0001&\u00143\u000f\"W&p-\\'\u000e+\u001c\u001f\ba^vAH\u000ekP*\u00157K6T'p!Z4\u0004(\u000bvHb\u0004L";
        objectArray[52] = "BW\u001bj\u0015G\u0010@H;o\u027by\u0010\u00033\u000eTEP\u0005i\u0016%";
        objectArray[53] = "f\u000eIt\u0019_s\\K$d\u000fd\u00183{T^o\u0001L>\tZbd\u0003'\u0018\u0002u]\u000f!\b\u001b\t";
        objectArray[54] = "W\u0015VRvO\r\u0013G? %QMI]/\u0015\u0000\r\fEJE\u000f\u000fWZz\u0014OJO?";
        objectArray[55] = "\u0007DQOZ\u000f\u001b\u0001D\u00046\u0011\u0006QE\u0012aC^\u0006\u001fC6N\u0006QL\u001e_\u0014\rF\u001e";
        objectArray[56] = "pX@.(\u001acLC)VLvDT\u001fm\u001b !\u0011u-W*@\u0014$kJ\u0011";
        objectArray[57] = "hFV{iz1JO8U+\n\u001a\u0016y3bu_K}>\u00075\u0015\u0018!0xpH\u001c,U";
        objectArray[58] = "^\u0018\n$\u0018\u0005\u0014\u0013Jwu\u011ddKOd\u0013^\u0019\u0000Q~\u0005";
        objectArray[59] = "z}10&I}5skBNxbog\u0015\u001c 64;BIc1k4+\\$jk";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "\u0003s$ M\bCu~8<NRl&?Q4\u00024:1\u0007U\u0007e|,<\tM2-8R\u000b[eqA";
    }

    private static Class calcClass_451(long l, long l2) {
        Class<?> clazz = null;
        int n = StringUtilsUtil.calcInt_587(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringUtilsUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1353(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1354(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1355(long l, long l2) {
        int n = StringUtilsUtil.calcInt_587(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringUtilsUtil.calcClass_451(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringUtilsUtil.calcClass_451(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringUtilsUtil.calcField_1353(clazz3, string2, clazz2)) != null) {
                    StringUtilsUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringUtilsUtil.calcField_1354(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringUtilsUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringUtilsUtil.calcClass_451(524171574939794L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1353(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1354(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1355(long l, long l2) {
        int n = StringUtilsUtil.calcInt_587(l, l2);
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
                clazz3 = StringUtilsUtil.calcClass_451(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringUtilsUtil.calcClass_451(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringUtilsUtil.calcMethod_1353(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringUtilsUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringUtilsUtil.calcClass_451(524171574939794L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringUtilsUtil.calcMethod_1354(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringUtilsUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringUtilsUtil.calcClass_451(524171574939794L, 0L);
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

    private static MethodHandle calcMethodHandle_451(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00d6' || c == 'D' || c == '\u00d5') {
                field = StringUtilsUtil.calcField_1355(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringUtilsUtil.calcMethod_1355(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_588(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringUtilsUtil.calcMethodHandle_451(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_655(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringUtilsUtil.class, "calcObject_587", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringUtilsUtil.class, "calcInt_586", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(StringUtilsUtil.class, "calcObject_588", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

