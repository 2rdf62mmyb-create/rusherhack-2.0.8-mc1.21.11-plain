/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.client.impl.PlayerSkinUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Object2IntOpenHashMapItemData
extends Record
implements JsonSerializable {
    private final int intValue;
    private final int intValue_1;
    private final Object2IntOpenHashMap<ResourceKey<Enchantment>> object2IntOpenHashMap;
    private final int intValue_2;
    private final Item Item;
    private final Item class_1792_1;
    private final Item class_1792_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public Object2IntOpenHashMap<ResourceKey<Enchantment>> getObject2IntOpenHashMap() {
        long l = longValue ^ 0x11D0BAB6E379L;
        return this.object2IntOpenHashMap;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Object2IntOpenHashMapItemData.class, "\u01ea;a;\u00c0;\u0188;\u019e;\u050d;\u0400", "Item", "intValue", "class_1792_1", "intValue_2", "class_1792_2", "object2IntOpenHashMap", "intValue_1"}, this);
    }

    public Item getclass_1792() {
        long l = longValue ^ 0x107E1CC3A78L;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = this;
        return object2IntOpenHashMapItemData.Item;
    }

    public int getInt_53() {
        long l = longValue ^ 0x516B65C93E84L;
        return this.intValue_2;
    }

    public JsonElement getJsonElement() {
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData;
        block2: {
            ObjectIterator objectIterator;
            long l = longValue ^ 0x5F61009BF177L;
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData2 = object2IntOpenHashMapItemData3;
            int n = VoidUtil8.getInt_79();
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData3 = new JsonObject();
            long cfr_ignored_0 = 0x509E4A740260C80BL ^ l;
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData4 = object2IntOpenHashMapItemData3;
            long cfr_ignored_1 = 0x4BE4B7207EDBA000L ^ l;
            long cfr_ignored_2 = 0x73E1C3273E64B819L ^ l;
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData5 = object2IntOpenHashMapItemData3;
            long cfr_ignored_3 = 0x7E6528B3D279DC11L ^ l;
            long cfr_ignored_4 = 0x192A4C00AA9540D2L ^ l;
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData6 = object2IntOpenHashMapItemData2;
            object2IntOpenHashMapItemData3.addProperty("firstToSell", String.valueOf(BuiltInRegistries.ITEM.method_10221((Object)object2IntOpenHashMapItemData6.Item)));
            object2IntOpenHashMapItemData5.addProperty(CommandUtils.calcString_1183("G$S>U\u0019N\u001eD!M\u0000@5q?H.D"), object2IntOpenHashMapItemData2.intValue);
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData7 = object2IntOpenHashMapItemData2;
            object2IntOpenHashMapItemData5.addProperty(PlayerSkinUtil.calcString_221("42$8)3\u00138\u00142+;"), String.valueOf(BuiltInRegistries.ITEM.method_10221((Object)object2IntOpenHashMapItemData7.class_1792_1)));
            object2IntOpenHashMapItemData4.addProperty(CommandUtils.calcString_1183(">D.N#E\u0019N\u001eD!M\u0000@5q?H.D"), object2IntOpenHashMapItemData2.intValue_2);
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData8 = object2IntOpenHashMapItemData2;
            object2IntOpenHashMapItemData4.addProperty(PlayerSkinUtil.calcString_221("#(\u00152."), String.valueOf(BuiltInRegistries.ITEM.method_10221((Object)object2IntOpenHashMapItemData8.class_1792_2)));
            JsonArray jsonArray = new JsonArray();
            int n2 = n;
            ObjectIterator objectIterator2 = objectIterator = object2IntOpenHashMapItemData2.object2IntOpenHashMap.object2IntEntrySet().iterator();
            while (objectIterator2.hasNext()) {
                Object2IntMap.Entry entry = (Object2IntMap.Entry)objectIterator.next();
                object2IntOpenHashMapItemData = new JsonObject();
                if (n2 != 0) {
                    JsonObject jsonObject;
                    long cfr_ignored_5 = 0x43A775F8161AB07DL ^ l;
                    object2IntOpenHashMapItemData.addProperty("id", ((ResourceKey)entry.getKey()).method_29177().toString());
                    objectIterator2 = objectIterator;
                    JsonObject jsonObject2 = jsonObject;
                    long cfr_ignored_6 = 0x4D0A35E3CD268694L ^ l;
                    jsonObject2.addProperty("level", (Number)entry.getIntValue());
                    jsonArray.add((JsonElement)jsonObject2);
                    continue;
                }
                break block2;
            }
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData9 = object2IntOpenHashMapItemData3;
            object2IntOpenHashMapItemData = object2IntOpenHashMapItemData9;
            long cfr_ignored_7 = 0x5507CC9042B6AE19L ^ l;
            object2IntOpenHashMapItemData9.add("toBuyEnchants", (JsonElement)jsonArray);
        }
        return object2IntOpenHashMapItemData;
    }

    public int getInt_54() {
        long l = longValue ^ 0x33B1BEDF979CL;
        return this.intValue_1;
    }

    @Override
    public boolean equals(Object object) {
        long l = longValue ^ 0x1BD5245BC919L;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = object2;
        Object object2 = object;
        object = object2IntOpenHashMapItemData;
        return ((Object2IntOpenHashMapItemData)object).calcBool_30(object2, (3 & 4) != 0);
    }

    public int getInt_55() {
        long l = longValue ^ 0x38AE0B252FDEL;
        return this.intValue;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public String toString() {
        var1_2 = Object2IntOpenHashMapItemData.longValue ^ 135750125909528L;
        var4_3 = this;
        var7_4 = new StringJoiner(",");
        var5_5 = var4_3.object2IntOpenHashMap;
        var6_6 = var5_5.object2IntEntrySet().iterator();
        var3_7 = VoidUtil8.getInt_78();
        block0: while (true) {
            v0 = var6_6.hasNext();
            while (v0 != 0) {
                this = (Object2IntMap.Entry)var6_6.next();
                var8_8 = (ResourceKey)this.getKey();
                v0 = this.getIntValue();
                if (var3_7 != 0) continue;
                if (v0 <= 0) continue block0;
                var10_10 = var0_1;
                var9_9 = (Holder)LootParamsUtil.calcOptional((ResourceKey<Enchantment>)var8_8).get();
                var7_4.add(Enchantment.method_8179((Holder)var9_9, (int)var10_10).getString());
                if (var3_7 != 0) break block0;
                continue block0;
            }
            break;
        }
        207087035791481870L ^ var1_2;
        v1 = new Object[(int)Object2IntOpenHashMapItemData.longValue_1];
        var13_11 = var4_3;
        var16_12 = var13_11.Item;
        v1[2 & 5] = var16_12.method_7876();
        var19_13 = var4_3;
        v1[3 >> 1] = var19_13.Item;
        var22_14 = var4_3;
        var25_15 = var22_14.class_1792_1;
        v1[2] = var25_15.method_7876();
        var28_16 = var4_3;
        v1[3] = var28_16.class_1792_1;
        v2 = v1;
        v3 = v1;
        v4 = 4;
        var31_17 = var4_3;
        var34_18 = var31_17.class_1792_2;
        v5 = var34_18.method_7876();
        if (var3_7 != 0) ** GOTO lbl67
        v2[v4] = v5;
        v2 = v3;
        v3 = v3;
        v4 = 5;
        if (var5_5.isEmpty()) {
            v6 = "";
        } else {
            v5 = String.valueOf(var7_4);
lbl67:
            // 2 sources

            v6 = " " + v5;
        }
        v2[v4] = v6;
        return String.format("[%s %s]&[%s %s]->[%s%s]", v3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean calcBool_30(Object var1_1, boolean var2_2) {
        block45: {
            block46: {
                block58: {
                    block57: {
                        block56: {
                            block55: {
                                block53: {
                                    block54: {
                                        block51: {
                                            block52: {
                                                block49: {
                                                    block50: {
                                                        block47: {
                                                            block48: {
                                                                block39: {
                                                                    block40: {
                                                                        block43: {
                                                                            block44: {
                                                                                block41: {
                                                                                    block42: {
                                                                                        var3_4 = Object2IntOpenHashMapItemData.longValue ^ 21644840055576L;
                                                                                        var5_5 = VoidUtil8.getInt_79();
                                                                                        v0 = this;
                                                                                        this = var1_1;
                                                                                        var1_1 = v0;
                                                                                        v1 = this;
                                                                                        if (var5_5 != 0) {
                                                                                            if (v1 == var1_1) {
                                                                                                return (boolean)(4 ^ 5);
                                                                                            }
                                                                                            v1 = this;
                                                                                        }
                                                                                        v2 = v1 instanceof Object2IntOpenHashMapItemData;
                                                                                        if (var5_5 == 0) break block39;
                                                                                        if (!v2) break block40;
                                                                                        var9_10 = var6_6 = (Object2IntOpenHashMapItemData)this;
                                                                                        var12_11 = var1_1;
                                                                                        v3 = var9_10.Item.equals(((Object2IntOpenHashMapItemData)var12_11).Item);
                                                                                        if (var5_5 == 0) break block41;
                                                                                        if (!v3) break block42;
                                                                                        var15_12 = var6_6;
                                                                                        var18_13 = var1_1;
                                                                                        v3 = var15_12.class_1792_1.equals(((Object2IntOpenHashMapItemData)var18_13).class_1792_1);
                                                                                        if (var5_5 == 0) break block41;
                                                                                        if (!v3) break block42;
                                                                                        v4 = var6_6;
                                                                                        if (var5_5 == 0) break block43;
                                                                                        var21_14 = v4;
                                                                                        var24_15 = var1_1;
                                                                                        if (var21_14.class_1792_2.equals(((Object2IntOpenHashMapItemData)var24_15).class_1792_2)) break block44;
                                                                                    }
                                                                                    v3 = false;
                                                                                }
                                                                                return v3;
                                                                            }
                                                                            v4 = var6_6;
                                                                        }
                                                                        var7_16 = v4.object2IntOpenHashMap;
                                                                        var8_18 = var1_1.object2IntOpenHashMap;
                                                                        v5 = var7_16.isEmpty();
                                                                        v6 = var8_18.isEmpty();
                                                                        if (var5_5 != 0) {
                                                                            if (v5 == v6) {
                                                                                v5 = var7_16.equals(var8_18);
                                                                                if (var5_5 != 0) {
                                                                                    if (v5) {
                                                                                        return (boolean)(3 & 5);
                                                                                    } else {
                                                                                        ** GOTO lbl-1000
                                                                                    }
                                                                                }
                                                                            } else lbl-1000:
                                                                            // 3 sources

                                                                            {
                                                                                v5 = false;
                                                                                v6 = true;
                                                                            }
                                                                        }
                                                                        return v5;
                                                                    }
                                                                    v2 = this instanceof MerchantOffer;
                                                                }
                                                                if (var5_5 == 0) break block45;
                                                                if (!v2) break block46;
                                                                var27_20 = var6_7 = (MerchantOffer)this;
                                                                var7_17 = var27_20.method_19272();
                                                                var30_21 = var6_7;
                                                                var8_19 = var30_21.method_8247();
                                                                var33_22 = var6_7;
                                                                this = var33_22.method_8250();
                                                                var36_23 = var1_1;
                                                                var40_24 = ((Object2IntOpenHashMapItemData)var36_23).Item;
                                                                var39_25 = var7_17;
                                                                v7 = var39_25.method_31574(var40_24);
                                                                if (var5_5 == 0) break block47;
                                                                if (!v7) break block48;
                                                                var43_26 = var1_1;
                                                                var47_27 = ((Object2IntOpenHashMapItemData)var43_26).class_1792_1;
                                                                var46_28 = var8_19;
                                                                v7 = var46_28.method_31574(var47_27);
                                                                if (var5_5 == 0) break block47;
                                                                if (!v7) break block48;
                                                                var50_29 = var1_1;
                                                                var54_30 = ((Object2IntOpenHashMapItemData)var50_29).class_1792_2;
                                                                var53_31 = this;
                                                                v8 = ((ItemStack)var53_31).method_31574(var54_30);
                                                                if (var5_5 == 0) break block49;
                                                                if (v8) break block50;
                                                            }
                                                            v7 = false;
                                                        }
                                                        return v7;
                                                    }
                                                    var57_32 = var7_17;
                                                    v8 = var57_32.method_7947();
                                                }
                                                v9 = var1_1.intValue;
                                                if (var5_5 == 0) break block51;
                                                if (v8 > v9) break block52;
                                                var60_33 = var8_19;
                                                v10 = var60_33.method_7947();
                                                if (var5_5 == 0) break block53;
                                                if (v10 <= var1_1.intValue_2) break block54;
                                            }
                                            v8 = false;
                                            v9 = true;
                                        }
                                        return v8;
                                    }
                                    v10 = var1_1.intValue_1;
                                }
                                if (var5_5 != 0) {
                                    if (v10 > 0) {
                                        var63_34 = var6_7;
                                        v10 = var63_34.method_8249();
                                        if (var5_5 != 0) {
                                            if (v10 > var1_1.intValue_1) {
                                                return (boolean)(2 & 5);
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        v10 = (int)var2_2;
                                    }
                                }
                                if (var5_5 == 0) break block55;
                                if (v10 == 0) break block56;
                                v10 = 3 & 5;
                            }
                            return (boolean)v10;
                        }
                        var66_35 = this;
                        var69_36 = ((ItemStack)var66_35).method_58657();
                        this = AutoTrader.calcObject2IntOpenHashMap(var69_36);
                        var2_3 = var1_1.object2IntOpenHashMap;
                        v11 = this.size();
                        if (var5_5 == 0) break block57;
                        if (v11 != var2_3.size()) {
                            return 5 >> 3;
                        }
                        v12 = this;
                        if (var5_5 == 0) break block58;
                        v11 = (int)v12.equals((Object)var2_3);
                    }
                    if (v11 != 0) {
                        return (boolean)(2 ^ 3);
                    }
                    v12 = var2_3;
                }
                block0: for (Object2IntMap.Entry var6_8 : v12.object2IntEntrySet()) {
                    var7_17 = (ResourceKey)var6_8.getKey();
                    var6_9 = var6_8.getIntValue();
                    v13 = this.containsKey((Object)var7_17);
                    do {
                        if (var5_5 != 0) {
                            if (v13 == 0) {
                                return (boolean)(2 & 5);
                            }
                            v13 = var6_9;
                        }
                        if (var5_5 != 0) {
                            if (v13 == 0) continue block0;
                            v13 = this.getInt((Object)var7_17);
                        }
                        if (v13 == var6_9) continue block0;
                        v14 = 5 >> 3;
                    } while (var5_5 == 0);
                    return v14;
                }
                return true;
            }
            v2 = false;
        }
        return v2;
    }

    public Item getclass_1792_2() {
        long l = longValue ^ 0x60A4F91D0D4EL;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = this;
        return object2IntOpenHashMapItemData.class_1792_1;
    }

    public boolean calcBool_31(JsonElement object) {
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = object2IntOpenHashMapItemData2;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData2 = object;
        object = object2IntOpenHashMapItemData;
        return (2 & 5) != 0;
    }

    public Item getclass_1792_3() {
        long l = longValue ^ 0x311B9960A17L;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = this;
        return object2IntOpenHashMapItemData.class_1792_2;
    }

    public Object2IntOpenHashMapItemData(Item class_17922, int n, Item class_17923, int n2, Item class_17924, Object2IntOpenHashMap<ResourceKey<Enchantment>> object2IntOpenHashMap, int n3) {
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData;
        int n4 = n3;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData2 = object2IntOpenHashMapItemData = this;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData3 = object2IntOpenHashMapItemData;
        Object2IntOpenHashMapItemData object2IntOpenHashMapItemData4 = object2IntOpenHashMapItemData;
        object2IntOpenHashMapItemData.Item = class_17922;
        object2IntOpenHashMapItemData4.intValue = n;
        object2IntOpenHashMapItemData4.class_1792_1 = class_17923;
        object2IntOpenHashMapItemData3.intValue_2 = n2;
        object2IntOpenHashMapItemData3.class_1792_2 = class_17924;
        object2IntOpenHashMapItemData2.object2IntOpenHashMap = object2IntOpenHashMap;
        object2IntOpenHashMapItemData2.intValue_1 = n4;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Object2IntOpenHashMapItemData.longValue = VectorUtil.calcUtil3_2(-5889107214818173710L, 7103050245756068197L, MethodHandles.lookup().lookupClass()).calcLong_10(208711978531939L);
                    Object2IntOpenHashMapItemData.listOfObject = new Object[88];
                    Object2IntOpenHashMapItemData.listOfString_2 = new String[88];
                    Object2IntOpenHashMapItemData.doVoid_382();
                    Object2IntOpenHashMapItemData.map = new HashMap<K, V>(13);
                    var5 = Object2IntOpenHashMapItemData.longValue ^ 79570566126053L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[9];
                    var12_4 = 0;
                    var11_5 = "sU\u00f9\u0006s\u00fb8$}F\u0090\u00d9\u00d6*X\u0011(&T\u00eds\u009c\u00d2\u00bf\u00a0vd\u0098\u00ac)M\u0086\u0016\t\u009fQ\u00e5\u00f0*Nkb\u0014\u00ad\u00a9\u000e\u00d2\u00f80\u008b\u00dd\r\u00957\u00e5\u00be\u00b1\u0010\u000e\u008cn)\u000e2\u00ce\u0019j\u00e9\u00ce(\u00e0\u00c7a\b(\u0015sZJ=\u00f2\u00a7!\u00104\u00e4\u0086\u009f\u00bb$\u00e7K@\u00e24,\u00de\u00c9\u00d5\u00bb\u00b8(&quY\u0017#\u0087\u00c2\u00ed\u00e3$Jc\u0010\u00b7\u0004\u00df%.y\u0010|\u00b4\u00f1\u0019[\u00d0]-\u0091 \u00b5\u0004y\u0001MS\u0011N\u00de\u00bc2\f\u00a5\u00db\u0001\u0014\u0017\u00b8>s\u00dd,G\u00b5\u0013\u00aef\u0099\u001b\u0090\u0002W\u0018\u001fb \u00bf\u0005C\u0084\u0092m\u0093\u00fb\u00f6\u00b6\u00b1\u00cc\u00f2\u00a9ff^\u00d2}as";
                    var13_6 = "sU\u00f9\u0006s\u00fb8$}F\u0090\u00d9\u00d6*X\u0011(&T\u00eds\u009c\u00d2\u00bf\u00a0vd\u0098\u00ac)M\u0086\u0016\t\u009fQ\u00e5\u00f0*Nkb\u0014\u00ad\u00a9\u000e\u00d2\u00f80\u008b\u00dd\r\u00957\u00e5\u00be\u00b1\u0010\u000e\u008cn)\u000e2\u00ce\u0019j\u00e9\u00ce(\u00e0\u00c7a\b(\u0015sZJ=\u00f2\u00a7!\u00104\u00e4\u0086\u009f\u00bb$\u00e7K@\u00e24,\u00de\u00c9\u00d5\u00bb\u00b8(&quY\u0017#\u0087\u00c2\u00ed\u00e3$Jc\u0010\u00b7\u0004\u00df%.y\u0010|\u00b4\u00f1\u0019[\u00d0]-\u0091 \u00b5\u0004y\u0001MS\u0011N\u00de\u00bc2\f\u00a5\u00db\u0001\u0014\u0017\u00b8>s\u00dd,G\u00b5\u0013\u00aef\u0099\u001b\u0090\u0002W\u0018\u001fb \u00bf\u0005C\u0084\u0092m\u0093\u00fb\u00f6\u00b6\u00b1\u00cc\u00f2\u00a9ff^\u00d2}as".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = Object2IntOpenHashMapItemData.calcString_244(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "s9\u008d\u008eE\u00b0z\u00b0m8\u0015\u0090N/j\u001c\u00d4D\u00feHU'4\u00e9\u0017\u00be\u00a7M\u0093r\u00c9\u00a5 \u00961t\u0018\u0080yf\u00ac\u00f1dCS1\u00b9\u00bem&\u00a0\u00cf\u00d1\u008d\u00caz&)!\u00fd\u008a,\u00e2M\u0080";
                        var13_6 = "s9\u008d\u008eE\u00b0z\u00b0m8\u0015\u0090N/j\u001c\u00d4D\u00feHU'4\u00e9\u0017\u00be\u00a7M\u0093r\u00c9\u00a5 \u00961t\u0018\u0080yf\u00ac\u00f1dCS1\u00b9\u00bem&\u00a0\u00cf\u00d1\u008d\u00caz&)!\u00fd\u008a,\u00e2M\u0080".length();
                        var10_7 = 32;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = Object2IntOpenHashMapItemData.calcString_244(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            Object2IntOpenHashMapItemData.listOfString = var14_3;
            Object2IntOpenHashMapItemData.listOfString_1 = new String[9];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -4541215661824043656L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        Object2IntOpenHashMapItemData.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        Object2IntOpenHashMapItemData.listOfString[0] = "\u009fn\u008bm2}2:";
        Object2IntOpenHashMapItemData.listOfString[2] = "\u00e7\u00e6l\u00cd\u00cc\u00b5\u00c0N";
        Object2IntOpenHashMapItemData.listOfString_2[2] = "java/lang/Boolean";
        Object2IntOpenHashMapItemData.listOfString_2[3] = "java/lang/Integer";
        Object2IntOpenHashMapItemData.listOfString_2[11] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_176(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_244(byte[] byArray) {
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

    private static String calcString_245(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7249;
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
            Object2IntOpenHashMapItemData.listOfString_1[n2] = Object2IntOpenHashMapItemData.calcString_244(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_422(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Object2IntOpenHashMapItemData.calcString_245(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_452(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_406(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 55;
            case 2 -> 58;
            case 3 -> 52;
            case 4 -> 51;
            case 5 -> 31;
            case 6 -> 39;
            case 7 -> 9;
            case 8 -> 14;
            case 9 -> 1;
            case 10 -> 8;
            case 11 -> 40;
            case 12 -> 17;
            case 13 -> 57;
            case 14 -> 6;
            case 15 -> 32;
            case 16 -> 2;
            case 17 -> 4;
            case 18 -> 13;
            case 19 -> 54;
            case 20 -> 29;
            case 21 -> 37;
            case 22 -> 33;
            case 23 -> 62;
            case 24 -> 3;
            case 25 -> 53;
            case 26 -> 30;
            case 27 -> 46;
            case 28 -> 24;
            case 29 -> 44;
            case 30 -> 12;
            case 31 -> 15;
            case 32 -> 22;
            case 33 -> 63;
            case 34 -> 21;
            case 35 -> 48;
            case 36 -> 49;
            case 37 -> 43;
            case 38 -> 5;
            case 39 -> 11;
            case 40 -> 19;
            case 41 -> 41;
            case 42 -> 16;
            case 43 -> 34;
            case 44 -> 38;
            case 45 -> 59;
            case 46 -> 26;
            case 47 -> 7;
            case 48 -> 28;
            case 49 -> 56;
            case 50 -> 27;
            case 51 -> 25;
            case 52 -> 36;
            case 53 -> 10;
            case 54 -> 50;
            case 55 -> 60;
            case 56 -> 42;
            case 57 -> 18;
            case 58 -> 23;
            case 59 -> 47;
            case 60 -> 35;
            case 61 -> 61;
            case 62 -> 45;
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
        Object2IntOpenHashMapItemData.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_382() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "J\u0016\u001e`\u0017tV\f\u001c<\r`F\u000fW-\th@\n\r`\flU\bW\u00af";
        objectArray[1] = "i\u0017s\u0007<'e\u001frLu/y\u0017p\u0007\u0011;e\u0016[E>%o\u0016j";
        objectArray[2] = Boolean.TYPE;
        Object2IntOpenHashMapItemData.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        Object2IntOpenHashMapItemData.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\u0016\rGq_V\u0016\rP-SY\fFP3SL\u000b7\u0002h\u000b\r";
        objectArray[5] = "H\u001e0\u0016|\u0007H\u001e'Jp\bRU'Tp\u001dU$s\u0001#\\";
        objectArray[6] = "B|HiqaIsY&\u0010oBx]|";
        objectArray[7] = "e)``\u0007He)w<\u000bG\u007fbw\"\u000bRx\u0013&w\\\u0011";
        objectArray[8] = "B<A*00I3PeM(Z4Y,";
        objectArray[9] = "!F\nV\bX*I\u001b\u0019oZ?B\u001bRT";
        objectArray[10] = "\u0006\u0000#[k>\n\b\"\u0010\"6\u0016\u0000 [F\"\n\u0001\u000f\u0007~0\u001c";
        objectArray[11] = Void.TYPE;
        Object2IntOpenHashMapItemData.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "\rPk$\\d\u0013Xqk;e\u0002C|1\u001dc";
        objectArray[13] = "g\u0015HZI]c\bHKT] \u0007\u0007\\SAz\b\n\u0001HVd\u0004\u0005[T\u001aA\u0003\fJD@<(\b[jU~E NT@K\u000f\u0012]^gk\u0015";
        objectArray[14] = "\u007f!\u0012M_'{<\u0012\\B'83]KE;b<P\u0016^,|0_LB`Y7V]R:_!YJP:y'";
        objectArray[15] = "\u0013@K\rN4\u0017]K\u001cS4TR\u0004\u000bT(\u000e]\tVO?\u0010Q\u0006\fSs5V\u000f\u001dC)H}\u000b\fm<\n\u0010 \u0016T/\u0003";
        objectArray[16] = "O\u000b\u0012\r}/C\u0003\u0013F4'_\u000b\u0011\rP3C\n0Ap%O\u0010";
        objectArray[17] = "xU\u001dE|\u007fdO\u001f\u0019fktLT\bbcrI\u000eEgggKT\u00aa";
        objectArray[18] = "\\\u0019/Y\u0013b\\\u00198\u0005\u001fmFR8\u001b\u001fxA#nDL:";
        objectArray[19] = "'jedG\u001e#weuZ\u001e`x*b]\u0002:w'?F\u0015${(eZY\u0001|!tJ\u0003|W%ef\u0007+p\u0003pZ\u001f\u0003\u007f;";
        objectArray[20] = "t\u0000F%[b\u007f\u000fWj;{s\u0003U6";
        objectArray[21] = "\u0017PB^-7\u000bJ@\u00027#\u001bI\u000b\u00133+\u001dLQ^6/\bN\u000b\u030c";
        objectArray[22] = "*L\u001cMjH6V\u001e\u0011p\\&UU\u0000wO \u0010\u0018\fuP$P\u001fM[R(S\u001a\r|h1W\u0017\u0010";
        objectArray[23] = "\u0011\u0016^\u0016L%\u0011\u0016IJ@*\u000b]IT@?\f,\u001d\u0001\u0013\u007f";
        objectArray[24] = "bZ\u001egltbZ\t;`{x\u0011\t%`n\u007f`[|0";
        objectArray[25] = "8y#\u0015tW8y4IxX\"24WxM%Cf\u0002(\n";
        objectArray[26] = "d\u007f\u001d4Upd\u007f\nhY\u007f~4\nvYjyEX-\u0001 ";
        objectArray[27] = "vb(\u0012>\fvb?N2\u0003l)?P2\u0016kXe\u000fcQ";
        objectArray[28] = "x\u0007\u001dW\u0013\u0014d\u001d\u001f\u000b\t\u0000t\u001eT\u001a\r\br\u001b\u000eW\b\fg\u0019T\u00cc";
        objectArray[29] = "VEe\t\\}HM\u007fF=xHM|\u0006\u0013d";
        objectArray[30] = "`\u001bsa{\u001e|\u0001q=a\nl\u0002:,e\u0002j\u0007`a\u017f";
        objectArray[31] = "Njw)\t~Nj`u\u0005qT!`k\u0005dSP2?\\ ";
        objectArray[32] = "4Le'\u001fK4Lr{\u0013D.\u0007re\u0013Q)v'1J\u0012";
        objectArray[33] = "D\u0015\u000f&tVD\u0015\u0018zxY^^\u0018dxLY/I=/\u000e";
        objectArray[34] = "\u0019\"\u0002Vu/l\u0002\tYd`\r\f\u0002R`:y";
        objectArray[35] = "x\u001a\u0015\u0006\u0001Ef\u0012\u000fI|D`\u0012\r\u0000e_{\u0015\u0006\u0015";
        objectArray[36] = "}1;:&>v>*uK:v\"\u001e>y'r>.>";
        objectArray[37] = "?4=-G\u0018e\"`\u0015\u054c!a20,PE&*?(7\u0018-g (\tC1hg\u0015\u000eQb&c+UMma^";
        objectArray[38] = "\u0006w^e\nqQiQ`iwQwS2.g8)C8\u0000c[jS$X\t\u0006w^e\nqQiQ`i";
        objectArray[39] = "\u000b<GI\u001f_TkLBp\tX=(\u0017@ZY/HG\u0014\u001bKQ\u0018\u0011\u001f^E0A^\u000b\u00004";
        objectArray[40] = "\u0000m\u001e*@aRqE}#w\u0001}<q_\u0018Pk\u0013.D|\u0017s\u001c*#\"\u0001f\u0014}@a\u0011zL\u0017";
        objectArray[41] = "M3wp\t\u001d\u001f/,'j\u000fF9h$\u000b\u0002Z\u001cy<jXK1-*\u000e\u001fS>)MS\u0014\u001e!)s\b\b\u0011f\u0014";
        objectArray[42] = "p)V[k8 /BX\u001b!=yVLg';\u0014\u001d_gz{eS\u001az$A";
        objectArray[43] = "V:t2'{G$ym@c[%kl,Q\u0006c7:@<[>ba#\u007fK\":\u000b";
        objectArray[44] = "\u000f\u000488t'\nY2!\u0006+\b@\u0016&z\u001a\fX*-\u0006~\b[>*e=\u0018Gf@";
        objectArray[45] = "\u001al\u001cB$ \u000br\u0011\u001dC8\u0017s\u0003\u001c/\nJ5_DC<\u0010w\fC;;CuS{";
        objectArray[46] = "\u000e-\u0019+T~T;D\u0013\u01a4GV,\u001dzN$\u0015<\u0001\"";
        objectArray[47] = ";\u0002K\u001f*_:W\u0019UJW=\nzX/\u000f4X\u0003\\tEjfCUpS/\u0006\u0013\u00011AQVE\ntO0\u000f\n\u001e*>";
        objectArray[48] = "D0)4fD\u001e>z;_\u0011J'Bk5\u0010\u001e<&,-\u001f\u001a[";
        objectArray[49] = "/\u0010o9\u0012\u001b(Cmf*\u0006#\u0006w1F4sJ)k\u0015c/\u0005xkU\u000e3\u0016.2*";
        objectArray[50] = "\u0007sJT\b\u0016\u0016mG\u000bo\u000e\nlU\n\u0003<^!\u000fRUk\u0006zM\u0002W\u0013\u0001)O]o";
        objectArray[51] = "5|>\f'\u0007+*i\u001fXS4=d\u00014acp=Yg6e3}\u000f!X33u\\X";
        objectArray[52] = "*\u0005|\"\u0004Ix\u0019'ugK'\u001br\u001f]]!\u0000u|\u001eM=X\u001f";
        objectArray[53] = "xm&vC)\"{{N\u01a5\u0010 }:7\t*ps77";
        objectArray[54] = "pfT\f\u0018Kq3\u0006FxCvn=\f\u001fRwx\u0019\u0007x\u0017\u007f3\u0000H\u0001\u0013$y^v\u0014X i\nM@CtieFGE$s\u0004\u001f\bQz\u0002";
        objectArray[55] = "B\u001b,\u0019\u0019j\u0018\rq!\u056cSL\u001b,\u001c\n*\u001e\u0007wK";
        objectArray[56] = "q^\u000e\u007f<i+HSG\u0444P)_\n.&3jO\u0016v";
        objectArray[57] = "\rk\fNdH]c\u0018\u0012\u0006Uc3\u0003@cG\u001a7X\n=y^kW\u00148\u0000Z0\u001dJ\u0006";
        objectArray[58] = "\u000e87\u0010DO\u000fmeZ$G\b0^\u0010CV\t&z\u001b$\u0013\u0001mcT]\u0017Z'=j\u0019KU98\u0013\u001d\u0010\u001fg\u0006Z\u001bAZ-g\u0003TU\u0004\\";
        objectArray[59] = "^YP\u0011EQ\fE\u000bF&EKHZH](\u000e_]\u0015ALIGR\u0011&\u0011B\nM\u0011\u0018J^\u0005\n,";
        objectArray[60] = "(\u001car/\u0000-Akk]\f/XMg,c~N`3:\u00079Vo7]";
        objectArray[61] = "\u0001E\u0003\u0007Q\u0012[S^?\u00e9+YU\u001fF\u001b\u0011\t[\u0012F";
        objectArray[62] = "\u0013+K\u0012.\u0011I=\u0016*7(\u001e?\u0011\u0015?\u0015\u0014{B\u001a^G\t~\u0017KcMM-\u0018*";
        objectArray[63] = "8IHi\u001as<\u0012\u00027$dbV\u001ceX\n8IHi\u001as<\u0012\u00027$m5@Hw]1hGD\f\u0019o4IGu\u001d4~\u0017y";
        objectArray[64] = ")\u0012U56=s\u0004\b\r\u01a4\u0004q\u0002It|>!\fDt";
        objectArray[65] = "`\t^FJ\u000flE\u000bQ%\u0018h\u00054C_\u0016c\u0016o\u0002@F`G\u0016\u0006\u001b\f>y";
        objectArray[66] = "\u000b\nH\n{\u000bQ\u001c\u00152\u03ba2PV\u0011_uR\u0000\u0002PM\u000b";
        objectArray[67] = "n'\u0001\u007ftC<;Z(\u0017[y\u0006\u0007:kK\u0002r\u0012}i\u0007<)\u000er.:";
        objectArray[68] = "-6\r8\u0012\u001ex?H:w\u0001{;\u0012a\u001b3/\u007fH<Nd*-\u001c?\u0010\u0000m5\u0013;wXd>\u001b\u007f\u0019\u000ed6H\u0006";
        objectArray[69] = "zl>qm8~7t/S?.mry\u0014/G5ezj&#r}unAzl>qm8~7t/S";
        objectArray[70] = "jr\fG1\u001b{l\u0001\u0018V\u0003gm\u0013\u0019:1:+NFV\u0007`i\u001cF.\u00003kC~";
        objectArray[71] = "v>>\u00008 |!i\u0015I<+5syu0(|h\u001d2('x\u000f";
        objectArray[72] = "F<r/8iL\"3-^\u0182+vd&78H5t:oR";
        objectArray[73] = "d\u000f\u00161 62\u000f\u001ebY$?&\u0013\"8>7}R=h=f\u0004Vf\"cX";
        objectArray[74] = "\u001a\u000bZ<,VMB\u0010)L\u0490q\rM\u007f)X\b\t\u00165wfLU\u0019+r\u001fH\u000eSuL";
        objectArray[75] = "Fx)k1`A++4\t}Jn1ceO\u001c+l;5\u0018\u001dn.}3\"M`#}\t!W-/97zK\"h\u0004";
        objectArray[76] = "f\r\u0018\u0000\u0013\u0016l\u0012O\u0015b\f?\ro\u0014\u0012\u0010VOYF\u001cQh\u0014EI[l";
        objectArray[77] = "8g0fPz?429hg4q(n\u0004Uf<t6h84j!c\u000b{$vy\t";
        objectArray[78] = "{]a\u0004F\u001b\"\u0004pR'\u0545\u0019X}Z\u001a\u0004tDn\fC{uUa\bD\u0002'I:_'";
        objectArray[79] = "{Ix\u0002b\u0007)U#U\u0001\u0019}GvT}DVCgrg\u0002mT@R}~&\u0018aAq\u0006v\u001euB\u0001";
        objectArray[80] = "6\u0011WW\u0013il\u0007\no\u0182PmM\u000e\u0002\u001d0=\u0019O\u0010ci$BJR]28M\ro";
        objectArray[81] = "bN)gX58Xt_A\f:O-6Boy_1n";
        objectArray[82] = "&6LK?V,(\rIY\u04a0K|ZB0\u0007(?J^hm";
        objectArray[83] = "\u0019yIiXyIwDib&NyVw\u000e\u0014\u001c5\t.b~F4S.\u001bz\u001d~\r\u0010";
        objectArray[84] = "O'o\u0001%uS1{PG\u01fa,;(\u0004-0\u001d%~S>OO<~]~u\u00152-RG";
        objectArray[85] = "Q*>kUf\r!8m*3X4!5F\u0001\u0005q~c*3Kr'/N/V7{R\u0010;R!+1S+NyA7ZgL'9;\u00162[H";
        objectArray[86] = "8BxYLP.RgUp\u00026AqG'Pn\u0015*\u001bpW&S+N\n\u0002/\u0016)";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "b\u001a)\\\u000b|t\u0018fAsji\tWF\u0010>b\u001a<A\u0001mne0A\ra}\u001a&CB|\u0005";
    }

    private static Class calcClass_339(long l, long l2) {
        Class<?> clazz = null;
        int n = Object2IntOpenHashMapItemData.calcInt_406(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Object2IntOpenHashMapItemData.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1017(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1018(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1019(long l, long l2) {
        int n = Object2IntOpenHashMapItemData.calcInt_406(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Object2IntOpenHashMapItemData.calcClass_339(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Object2IntOpenHashMapItemData.calcClass_339(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Object2IntOpenHashMapItemData.calcField_1017(clazz3, string2, clazz2)) != null) {
                    Object2IntOpenHashMapItemData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Object2IntOpenHashMapItemData.calcField_1018(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Object2IntOpenHashMapItemData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Object2IntOpenHashMapItemData.calcClass_339(438451162711997L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1017(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1018(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1019(long l, long l2) {
        int n = Object2IntOpenHashMapItemData.calcInt_406(l, l2);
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
                clazz3 = Object2IntOpenHashMapItemData.calcClass_339(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Object2IntOpenHashMapItemData.calcClass_339(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Object2IntOpenHashMapItemData.calcMethod_1017(clazz, string, clazz2, n2, classArray2)) != null) {
                        Object2IntOpenHashMapItemData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Object2IntOpenHashMapItemData.calcClass_339(438451162711997L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Object2IntOpenHashMapItemData.calcMethod_1018(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Object2IntOpenHashMapItemData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Object2IntOpenHashMapItemData.calcClass_339(438451162711997L, 0L);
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

    private static MethodHandle calcMethodHandle_339(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00a3' || c == '\u00f3' || c == '\u00ee') {
                field = Object2IntOpenHashMapItemData.calcField_1019(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Object2IntOpenHashMapItemData.calcMethod_1019(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_423(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Object2IntOpenHashMapItemData.calcMethodHandle_339(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_453(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Object2IntOpenHashMapItemData.class, "calcObject_422", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Object2IntOpenHashMapItemData.class, "calcObject_423", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

