/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.registry;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ItemRegistry {
    public static final HashMap<String[], Item[]> WILD_CARDS;
    public static final Map<String, Item> ITEMS;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    public static Item[] findItems(String var0) {
        block13: {
            block12: {
                var1_1 = ItemRegistry.longValue ^ 97614953332696L;
                var3_2 = BlockRegistry.getString_1();
                var11_4 = var5_3 = var0;
                v0 = var5_3 = var11_4.toLowerCase();
                8008208669886643600L ^ var1_1;
                var14_5 = "\u0007\u000f\u0004\u0003\t\u0014\u000b\u0000\u001e\\";
                v1 = "minecraft:";
                if (var3_2 == null) break block12;
                var17_7 = v0;
                var18_6 = v1;
                if (!var17_7.startsWith(var18_6)) break block13;
                v0 = var5_3;
                2275756468450950829L ^ var1_1;
                var24_8 = "#U Y-N/Z:\u0006";
                v1 = "minecraft:";
            }
            var30_9 = v1;
            var34_10 = var30_9.length();
            var33_11 = v0;
            var5_3 = var33_11.substring(var34_10);
        }
        var4_12 = new HashSet<Item>();
        var37_13 = ItemRegistry.ITEMS;
        var40_14 = var37_13.entrySet();
        var0 = var40_14.iterator();
        while (((Iterator)(var43_19 = var0)).hasNext()) {
            var46_20 = var0;
            var49_21 = var6_17 = (Map.Entry<String[], Item[]>)((Iterator)var46_20).next();
            var7_18 = (String[])var49_21.getKey();
            var53_23 = var5_3;
            var52_22 = var7_18;
            v2 = var52_22.contains(var53_23);
            if (var3_2 != null) {
                if (var3_2 != null) {
                    if (!v2) continue;
                    var62_24 = var6_17;
                    var66_16 = (Item)var62_24.getValue();
                    var65_15 = var4_12;
                    var65_15.add(var66_16);
                }
                if (var3_2 != null) continue;
            }
            ** GOTO lbl55
        }
        var69_25 = ItemRegistry.WILD_CARDS;
        var72_26 = var69_25.entrySet();
        var0 = var72_26.iterator();
        block1: while (true) {
            var75_30 = var0;
            v2 = var75_30.hasNext();
            block2: while (v2) {
                var78_31 = var0;
                var81_32 = var6_17 = var78_31.next();
                var7_18 = var81_32.getKey();
                var8_27 = var7_18.length;
                v3 = 2 & 5;
                block3: while (true) {
                    v4 = var9_28 = v3;
                    while (true) {
                        if (v4 >= var8_27) continue block1;
                        var85_34 = var10_29 = var7_18[var9_28];
                        var84_33 = var5_3;
                        v3 = (int)var84_33.contains(var85_34);
                        if (var3_2 == null) continue block3;
                        if (var3_2 == null) continue block2;
                        if (var3_2 == null) continue;
                        if (v3 != 0) {
                            var91_35 = var6_17;
                            var94_36 = var91_35.getValue();
                            var98_38 = Arrays.asList((Object[])var94_36);
                            var97_37 = var4_12;
                            ((Set)var97_37).addAll((Collection)var98_38);
                        }
                        v4 = ++var9_28;
                    }
                    break;
                }
            }
            break;
        }
        var105_39 = new Item[3 ^ 3];
        var104_40 = var4_12;
        return (Item[])var104_40.toArray((Object[])var105_39);
    }

    public static Item[] getItems(String string) {
        String string2;
        String string3;
        block11: {
            int n;
            block10: {
                long l = longValue ^ 0x1844F9447283L;
                string3 = BlockRegistry.getString_1();
                String string4 = string2 = string;
                string2 = string4.toLowerCase();
                long cfr_ignored_0 = 0x7DC5094BD32245CL ^ l;
                String string5 = "\u0007\u000f\u0004\u0003\t\u0014\u000b\u0000\u001e\\";
                String string6 = "minecraft:";
                String string7 = string2;
                n = string7.startsWith(string6);
                if (string3 != null) {
                    if (n != 0) {
                        long cfr_ignored_1 = 0x6AA5FE0D0C9F4BDAL ^ l;
                        String string8 = "#U Y-N/Z:\u0006";
                        String string9 = "minecraft:";
                        int n2 = string9.length();
                        String string10 = string2;
                        string2 = string10.substring(n2);
                    }
                    String string11 = string2;
                    Map<String, Item> map = ITEMS;
                    n = map.containsKey(string11) ? 1 : 0;
                }
                if (string3 == null) break block10;
                if (n == 0) break block11;
                n = 4 ^ 5;
            }
            Item[] class_1792Array = new Item[n];
            String string12 = string2;
            Map<String, Item> map = ITEMS;
            class_1792Array[3 >> 2] = map.get(string12);
            return class_1792Array;
        }
        HashMap<String[], Item[]> hashMap = WILD_CARDS;
        Set<Map.Entry<String[], Item[]>> set = hashMap.entrySet();
        Iterator<Map.Entry<String[], Item[]>> iterator = set.iterator();
        block0: while (true) {
            Iterator<Map.Entry<String[], Item[]>> iterator2 = iterator;
            boolean bl = iterator2.hasNext();
            block1: while (bl) {
                Map.Entry<String[], Item[]> entry;
                Iterator<Map.Entry<String[], Item[]>> iterator3 = iterator;
                Map.Entry<String[], Item[]> entry2 = entry = iterator3.next();
                String[] stringArray = entry2.getKey();
                int n = stringArray.length;
                int n2 = 2 & 5;
                block2: while (true) {
                    int n4;
                    int n3 = n4 = n2;
                    while (true) {
                        String string13;
                        if (n3 >= n) continue block0;
                        String string14 = string13 = stringArray[n4];
                        String string15 = string2;
                        n2 = string15.equalsIgnoreCase(string14) ? 1 : 0;
                        if (string3 == null) continue block2;
                        if (string3 == null) continue block1;
                        if (string3 == null) continue;
                        if (n2 != 0) {
                            Map.Entry<String[], Item[]> entry3 = entry;
                            return entry3.getValue();
                        }
                        n3 = ++n4;
                    }
                    break;
                }
            }
            break;
        }
        return new Item[0];
    }

    private static /* synthetic */ void lambda$static$0(String[] stringArray, Block[] class_2248Array) {
        block2: {
            int n;
            long l = longValue ^ 0x6FAFB3BEE413L;
            String[] stringArray2 = stringArray;
            ArrayList arrayList = new ArrayList();
            String string = BlockRegistry.getString_1();
            int n2 = class_2248Array.length;
            int n3 = n = 2 & 5;
            while (n3 < n2) {
                Block class_22482 = class_2248Array[n];
                ++n;
                Block class_22483 = class_22482;
                Item class_17922 = class_22483.method_8389();
                ArrayList arrayList2 = arrayList;
                ((List)arrayList2).add(class_17922);
                if (string != null) {
                    n3 = n;
                    continue;
                }
                break block2;
            }
            Item[] class_1792Array = new Item[3 & 4];
            ArrayList arrayList3 = arrayList;
            Item[] class_1792Array2 = (Item[])((List)arrayList3).toArray((Object[])class_1792Array);
            String[] stringArray3 = stringArray2;
            HashMap<String[], Item[]> hashMap = WILD_CARDS;
            hashMap.put(stringArray3, class_1792Array2);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                ItemRegistry.longValue = VectorUtil.calcUtil3_2(-4408710476429146165L, -9204387049701847326L, MethodHandles.lookup().lookupClass()).calcLong_10(266901257750876L);
                var9 = ItemRegistry.longValue ^ 126233551801219L;
                ItemRegistry.listOfObject = new Object[67];
                ItemRegistry.listOfString_2 = new String[67];
                ItemRegistry.doVoid_196();
                ItemRegistry.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "1\u00a9q\u00a5\u0002\u00bd\u00fe\u00fa\u00c7B\u001f\u00b6\u0012e\u0080!\u00a4\u00af\u00ccQd\u00c08\u00a5\u0018~\u00e7\u00fa\u00a0\u0093\u00ad\u0081\u00af\u00be\u009bA\u0097D\u00b1|i\u0098\u00b2\u008cU\u00c2w\u00f9\u00ed";
                var6_6 = "1\u00a9q\u00a5\u0002\u00bd\u00fe\u00fa\u00c7B\u001f\u00b6\u0012e\u0080!\u00a4\u00af\u00ccQd\u00c08\u00a5\u0018~\u00e7\u00fa\u00a0\u0093\u00ad\u0081\u00af\u00be\u009bA\u0097D\u00b1|i\u0098\u00b2\u008cU\u00c2w\u00f9\u00ed".length();
                var3_7 = 24;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block11;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ItemRegistry.calcString_124(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ce\u00f8\u00d8\u00cf.\u00f9\u0083\u001fNt\u0017\u00b0C\u00f6\u0097u\u00b3\u00b5z\u00de\u0016\u0017%u\u009e\u009e\u00f2KI0\u0087\u00a3 \u0001W\u00cbfo\u00f46\u00c4t\u0088\u0001\u00a7\u0097\u00cb\u0095\u00e3>\u00bf\u00b5?\u008c~\u00f2M\u00f7\u00c6\u001btu8\u00b9\u000e";
                    var6_6 = "\u00ce\u00f8\u00d8\u00cf.\u00f9\u0083\u001fNt\u0017\u00b0C\u00f6\u0097u\u00b3\u00b5z\u00de\u0016\u0017%u\u009e\u009e\u00f2KI0\u0087\u00a3 \u0001W\u00cbfo\u00f46\u00c4t\u0088\u0001\u00a7\u0097\u00cb\u0095\u00e3>\u00bf\u00b5?\u008c~\u00f2M\u00f7\u00c6\u001btu8\u00b9\u000e".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ItemRegistry.calcString_124(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block12;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        ItemRegistry.listOfString = var7_3;
        ItemRegistry.listOfString_1 = new String[4];
        ItemRegistry.ITEMS = new HashMap<String, Item>();
        ItemRegistry.WILD_CARDS = new HashMap<K, V>();
        var13_10 = BuiltInRegistries.ITEM;
        v7 = var11_11 = ((Iterable)var13_10).iterator();
        while ((var16_13 = v7).hasNext()) {
            var19_14 = var11_11;
            var23_16 = var12_12 = (Item)var19_14.next();
            var22_15 = BuiltInRegistries.ITEM;
            var26_17 = var22_15.method_10221((Object)var23_16);
            var31_20 = var12_12;
            var30_19 = var26_17.method_12832();
            var29_18 = ItemRegistry.ITEMS;
            var29_18.put(var30_19, var31_20);
            v7 = var11_11;
        }
        var35_21 = (BiConsumer<String[], Block[]>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$static$0(java.lang.String[] net.minecraft.world.level.block.Block[] ), ([Ljava/lang/String;[Lnet/minecraft/Block;)V)();
        var34_22 = BlockRegistry.WILD_CARDS;
        var34_22.forEach(var35_21);
        ItemRegistry.listOfString[2] = "\u00b53U;\u00ea\u00d4_\u00d9?\u00d9\u00bd-\u008eW\u00da\u00ed";
        ItemRegistry.listOfString_2[6] = "java/lang/Boolean";
        ItemRegistry.listOfString_2[15] = "java/lang/Integer";
        ItemRegistry.listOfString_2[30] = "java/lang/Void";
    }

    public static String getID(Item class_17922) {
        long l = longValue ^ 0x579BF1EA22DFL;
        Item class_17923 = class_17922;
        DefaultedRegistry class_79222 = BuiltInRegistries.ITEM;
        Identifier class_29602 = class_79222.method_10221((Object)class_17923);
        return class_29602.method_12832();
    }

    private static IdentifierException calcclass_151_113(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_124(byte[] byArray) {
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

    private static String calcString_125(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x50B8;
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
            ItemRegistry.listOfString_1[n2] = ItemRegistry.calcString_124(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_236(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemRegistry.calcString_125(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_244(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_213(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 28;
            case 2 -> 17;
            case 3 -> 35;
            case 4 -> 3;
            case 5 -> 20;
            case 6 -> 23;
            case 7 -> 39;
            case 8 -> 36;
            case 9 -> 30;
            case 10 -> 55;
            case 11 -> 33;
            case 12 -> 25;
            case 13 -> 53;
            case 14 -> 9;
            case 15 -> 46;
            case 16 -> 29;
            case 17 -> 56;
            case 18 -> 42;
            case 19 -> 54;
            case 20 -> 15;
            case 21 -> 43;
            case 22 -> 13;
            case 23 -> 19;
            case 24 -> 31;
            case 25 -> 26;
            case 26 -> 40;
            case 27 -> 21;
            case 28 -> 44;
            case 29 -> 47;
            case 30 -> 34;
            case 31 -> 4;
            case 32 -> 38;
            case 33 -> 7;
            case 34 -> 6;
            case 35 -> 61;
            case 36 -> 41;
            case 37 -> 10;
            case 38 -> 5;
            case 39 -> 2;
            case 40 -> 51;
            case 41 -> 52;
            case 42 -> 18;
            case 43 -> 62;
            case 44 -> 16;
            case 45 -> 0;
            case 46 -> 32;
            case 47 -> 49;
            case 48 -> 14;
            case 49 -> 48;
            case 50 -> 1;
            case 51 -> 27;
            case 52 -> 63;
            case 53 -> 12;
            case 54 -> 57;
            case 55 -> 50;
            case 56 -> 58;
            case 57 -> 11;
            case 58 -> 8;
            case 59 -> 22;
            case 60 -> 59;
            case 61 -> 60;
            case 62 -> 45;
            default -> 37;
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
        ItemRegistry.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_196() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@\n\u007fX17^\u0002e\u0017W#Y\u0003Z\\k";
        objectArray[1] = "-MyD{\u001fXmrKjP9cy@n\nM";
        objectArray[2] = "\u001ag%=g'oG.2vh\u000eI%9r2z";
        objectArray[3] = "\u0004\u000fb9bR\u001a\u0007xv\u0004F\u001d\u0006Y9<";
        objectArray[4] = "k/\u0013\u0017\u000b\u0014u'\tXv\u0004u";
        objectArray[5] = "~n\u0017C'\u0016ua\u0006\fF\u0018~j\u0002V";
        objectArray[6] = Boolean.TYPE;
        ItemRegistry.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "J\u00102\u00070tT\u0018(HS`PU\u0001\bjsY";
        objectArray[8] = "'g\u001f})\u001a9o\u00052J\u000e=";
        objectArray[9] = "ErO\f%-[zUCH7C\u007f\\\u000e\u007f1@}";
        objectArray[10] = "\u001c[u$F\u0013\u0002Sok!\u0012\u0013Hb1\u0007\u0014";
        objectArray[11] = "\rw,A>Z\u0006x=\u000eCB\u0015\u007f4G";
        objectArray[12] = "-I\u0012'-[3A\bhB\\5I\u001d5";
        objectArray[13] = "K&|4\u001c!>\u0006w;\rn_\b|0\t4+";
        objectArray[14] = "\bYtM\u007fk\u0016Qn\u0002\u001dw\u0011L";
        objectArray[15] = Integer.TYPE;
        ItemRegistry.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "q\u0002\u007fjV\u001bz\rn%;\u001fz\u0011Zn\t\u0002~\rjn";
        objectArray[17] = "=_kIR'!Ei\u0015H31F\"\u0004L;7CxIA\";\u0003y\u0013I>!\u0003~\u0002G;!Y~\u001e\u000e\u001b&Ha5E5;^x\u0015Y";
        objectArray[18] = "]^\"<\u000e~]^5`\u0002qG\u00155~\u0002d@dg'R";
        objectArray[19] = "L\u0005\u0016;\u0018sP\u001f\u0014g\u0002g@\u001c_v\u0006oF\u0019\u0005;\u000bvJY\u0004a\u0003jPY\u0003p\roP\u0003\u0003lDDO\u0018\u0012~8cD\u001e\u0002a\u0018\u007f";
        objectArray[20] = "\u0003@\u001bD%\t\u001fZ\u0019\u0018?\u001d\u000fYR\t;\u0015\t\\\bD6\f\u0005\u001c\t\u001e>\u0010\u001f\u001c\u0013\b=\u0019\u000fF\u000fD\u0004\u001f\u001e]\u0010\u00065\u001d\u001e";
        objectArray[21] = "\u0006}\u0014r2\u0001\u001ag\u0016.(\u0015\nd]?,\u001d\fa\u0007r!\u0004\u0000!\u00159!\u0000\u001c}\u0016r#\u001b\u0004b\u00122$Z\b}\u0014r\u0010\u0018\bv\u0016.\u0012\u0011\u000fj\u00019.\u0017\f";
        objectArray[22] = "1\u0006GZ7j1\u0006P\u0006;e+MP\u0018;p,<\u0004Mh1";
        objectArray[23] = "RYO?<aRYXc0nH\u0012X}0{Oc\t(g8";
        objectArray[24] = "X]MkL&X]Z7@)B\u0016Z)@<Eg\u000e|\u0013|";
        objectArray[25] = "t\u001cuCszt\u001cb\u001f\u007funWb\u0001\u007f`i&3_*+";
        objectArray[26] = "\rs\u001dn\u000b \rs\n2\u0007/\u00178\n,\u0007:\u0010IXw_{";
        objectArray[27] = "8o\u0003j(BMO\be9\r,A\u0003n=WX";
        objectArray[28] = "\u007f*^{#t\n\nUt2;k\u0004^\u007f6a\u001f";
        objectArray[29] = "\u0016V1:\tE\b^+uAE\u0012T32H^Ru.\u0018H^\u000fB*>U";
        objectArray[30] = Void.TYPE;
        ItemRegistry.listOfString_2[30] = "java/lang/Void";
        objectArray[31] = "\u0011\u001d\\Hr\rJ\u001f\u0005(g\fc\u001aDAjkH\u0019\u000eZq\u0006K\u001fUC\u001b\tSPLBv\nU\u000bU(";
        objectArray[32] = "\u0016+?ZP:\u001d#d\\(/\u0015.n_D\u001dAj4\u0002\u0011JC7gGOz\u000774\b(%\u0018,cS\u0016%\u0002*`8";
        objectArray[33] = "SIQd}^\u0003RSo@I\u0003Ts\u007f$[\u0003(\u0016s)Y\t\u0018Rsz\u0016n";
        objectArray[34] = "C+y2MsCbi6?!\u0019=h5^,\u0005\u0018y-?q\u001b2k;\u000f5\u001ba$\\\u0003(N *6Uv\u0000;\u0014";
        objectArray[35] = "9\u001eTchM9WDg\u001a\u001bi\u001296\u007f\u001d{\t\tr\u007fN4n\u0002hs\u000bc^Fh D\u0004";
        objectArray[36] = "\u000eBY\u0019\u0015\u0015\u000e\u000bI\u001dgAUNN\u0006<AO2\u000fN\tLN\n\r\t\u0001G3";
        objectArray[37] = "\b\u000etd[JBMz66BAN|kMnWUru[dQHx\u000f\u0006\u0012YXxjLQW\n\u00153T\u001fC\r\u007fe\nQX3";
        objectArray[38] = "l\u001f\t\u0019pO*\u0011\u001fD\u0017T>\u0006\u001b ,W:\t\u0000\u0010hWiFg";
        objectArray[39] = "Ic\nA7bLcJFSu\u0014%=A8{s<\u001aNl}\u000b:\u0010Yh\u001b\u0017o\r\u0011,vM:\u000f\u0013S";
        objectArray[40] = "$d\u007f\u0002QDt\u007f}\tlSty@\u001d\u001d<\"`j\u000f\u000b\ff`9@l";
        objectArray[41] = "\u0004P\u000fe\u0011\u0002B^\u00198v\u001fRB'1\u0006\u0003;\u0005\u0003l\rAQS]\"\u0016\u007f";
        objectArray[42] = "\u001aHCyo\u0006\u0018\u000fKr\u0012_]\u001cWpnY[q\u0012p|\u0007F\fT~jZ!";
        objectArray[43] = "\u0003+^eg \u0011\u007fQ7\u0005\u001d._s\tN\u000b5Wd^?~\u0015r[':~Uu";
        objectArray[44] = "^\u001eC\fu\u0007\tF\u0016SMR5\u001b\u0015C+\u0004S\rCL#;YNR[r]O\u0018]SM";
        objectArray[45] = "\u0018l\u0011\u0007\u001f\u0003\n8\u001eU}?tlM]\u0016\f\u0011&\u000eSDa";
        objectArray[46] = "|#Z5ks|9\\6\u0000(~?D?l\u001a*y\u0014c:M#~E3m(i=Ka\u0000";
        objectArray[47] = "U9=\r%\u000b\u001fz3_H\u0015\u0018n'\u001a2\u000f\u0003k\\\u000f7\u0012Yh1]y\u0016\u000b\u0004l[)\u0005\ba&\u0018'We";
        objectArray[48] = "\u000fPFQN}\u0000\u0000\u0014J5%\u0002MLLY\u0017_\n\u001c\u001a5!T]]\u0017\u000b2\u000f\t\u0014+";
        objectArray[49] = "~:\b\u000f/\u0006wd\u000bU_\u0013\u00130R_4Rvz\u0011Qf?#=\u000eU2Zi~\u0000\u0007_";
        objectArray[50] = "P7<\u001c\u0019\u001bU7|\u001b}\u000f\fw<\u0004&\u000f\u0016\u000b}L\u0013\u0002\u00173\u007f\u000b\u001b\tj";
        objectArray[51] = "7\u000eo\u0003\u0019O<\u00064\u0005a^%\u001a$\b\u001dX#wa\b\u000f\u0006>\n'\u0006\u0019[Y";
        objectArray[52] = "B\u007f\u0003\u001a\u0015;\u0019}Zz\u00151\u0015\u0002Z\u001f\u0015\"\u001e2\u001e\u001fFmy>\u0003J\u0007c\u0013h]\u0004\u001c]";
        objectArray[53] = "\b\u001d=H\u0018F\bT-Lj\u0007H\u0011P\u001d\u000f\u0016J\n`Y\u000fE\u0005mkC\u0003\u0000R]/CPO5V5O\u0015\u0018\u0005\u00125\u001cZ\u007f";
        objectArray[54] = "\u000eL\u0000/&'CL\u0011}\u00171SXjzr1@SZ>rb\u000f4V#'#\u0001^\u0000}i8?";
        objectArray[55] = "j[eKHK1Y<+HA=ocO!\u00131K>\u0017BBiBi+\u001dOa]9AK\u0011/F\u0007";
        objectArray[56] = "Lj\u0012\u0005+]\u0006)\u001cWFD\u001b\u0013\u0014\u0011+B7>\b\u0003F\bA6\u0018\u0003#B\u00028Jn";
        objectArray[57] = "\u0005\u007f7\u001bDrPw5_)xO\u0003k[U\u0011V>:RC|U8aK) L-d\u0011VmL<6 ";
        objectArray[58] = "Myz<\r(\u0007:tn`)\u0010\"t+\u0000M\u0014;gk\f Fuc9`";
        objectArray[59] = ">\u000f:[KStL4\t&]iT'YGPu21RAJ>^ JB_\u000e\u000e9\u0000]\bdXgNF6";
        objectArray[60] = "\u001b,3=DlQo=o)rWx(*RVJm2V\u00194Jz?3SwD(RjK9P/8<\u0015wK\u0011";
        objectArray[61] = "K\u000fw~\u0002\bN^ekf\\JYpj1\u000e\u0012\r+6f\\R\u0005v~\u0016WZ^p";
        objectArray[62] = "}SN}$S*\u000b\u001b\"\u001c.Jwd\u0017\u001cRfWO>%R/GK";
        objectArray[63] = "\u00056\u0010f7|RnE9\u000f\u001f/\u001b3\u0000D\t4\u0013$W5|\u00146\u001b.0|T1";
        objectArray[64] = "P\u001d\u0000CqQV\u0018\b]\u0017\u0011=W\\F|PX\u001d\u001fH.=\rZ\u0000LzXG\u0019\u000e\u001e\u0017";
        objectArray[65] = "T+PYf9\u0019+A\u000bW:\u0002\u001a@M>7e1C\u0007%,\b2E\\<F\u0007*\nE=+\u0004,Q\\W";
        Object[] objectArray2 = objectArray;
        objectArray[66] = "K$c\u000f\u000b7N$#\bo6\fd\u0019]\n'\u000e\u007f)\u0019\ntA\u0018\"\u0003\u00061\u0016(f\u0003U~q#|\u000f\u0010)Ag|\\_N";
    }

    private static Class calcClass_196(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemRegistry.calcInt_213(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemRegistry.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_588(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_589(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_590(long l, long l2) {
        int n = ItemRegistry.calcInt_213(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemRegistry.calcClass_196(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemRegistry.calcClass_196(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemRegistry.calcField_588(clazz3, string2, clazz2)) != null) {
                    ItemRegistry.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemRegistry.calcField_589(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemRegistry.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemRegistry.calcClass_196(367599052791728L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_588(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_589(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_590(long l, long l2) {
        int n = ItemRegistry.calcInt_213(l, l2);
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
                clazz3 = ItemRegistry.calcClass_196(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemRegistry.calcClass_196(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemRegistry.calcMethod_588(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemRegistry.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemRegistry.calcClass_196(367599052791728L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemRegistry.calcMethod_589(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemRegistry.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemRegistry.calcClass_196(367599052791728L, 0L);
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

    private static MethodHandle calcMethodHandle_196(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == 'f' || c == 'Q' || c == 'a') {
                field = ItemRegistry.calcField_590(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemRegistry.calcMethod_590(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_237(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemRegistry.calcMethodHandle_196(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_245(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemRegistry.class, "calcObject_236", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemRegistry.class, "calcObject_237", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

