/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class FileReaderUtil {
    public final /* synthetic */ ExtraTooltips extraTooltips;
    private final NonNullList<ItemStack> NonNullList;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    private File getFile() {
        var1_1 = FileReaderUtil.longValue ^ 109031989868803L;
        var3_2 = VoidUtil8.getInt_79();
        var4_3 = this;
        v0 = Globals.Minecraft.method_1558();
        if (var3_2 == 0) ** GOTO lbl13
        if (v0 == null) {
            7006892434281911630L ^ var1_1;
            v1 = "singleplayer";
        } else {
            v0 = Globals.Minecraft.method_1558();
lbl13:
            // 2 sources

            v1 = v0.ip;
        }
        this = v1.replace(":", "_");
        var5_4 = Globals.Minecraft;
        var8_5 = var5_4.player;
        3149528013240292083L ^ var1_1;
        3528478087865289231L ^ var1_1;
        return new File(ExtraTooltips.CONST_3658, (String)this + "__" + String.valueOf(((Entity)var8_5).method_5667()) + ".json");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public NonNullList<ItemStack> getclass_2371() {
        block29: {
            block20: {
                block23: {
                    block22: {
                        block21: {
                            var1_2 = FileReaderUtil.longValue ^ 20522020795338L;
                            var4_3 = this;
                            v0 = VoidUtil8.getInt_78();
                            var4_3.NonNullList.clear();
                            var3_4 = v0;
                            v1 = Globals.Minecraft;
                            if (var3_4 != 0) break block21;
                            var9_5 = v1;
                            if (var9_5.player == null) break block22;
                            v1 = var10_6 = Globals.Minecraft;
                        }
                        if (var10_6.level != null) break block23;
                    }
                    return null;
                }
                this = var4_3.getFile();
                if (!this.exists()) {
                    return null;
                }
                this = JsonConfiguration.GSON.newJsonReader((Reader)new FileReader((File)this));
                try {
                    var7_7 = (JsonObject)JsonConfiguration.GSON.fromJson((JsonReader)this, JsonObject.class);
                    v2 = var6_9 = 2 & 5;
                    while (v2 < var4_3.NonNullList.size()) {
                        block25: {
                            block24: {
                                v3 = var7_7.get(String.valueOf(var6_9));
                                if (var3_4 != 0) break block24;
                                if (v3 == null && var3_4 == 0) break block25;
                                6926248821544042467L ^ var1_2;
                                v3 = var5_13 /* !! */ .getAsJsonObject().get("nbt");
                            }
                            var5_13 /* !! */  = v3.getAsString();
                            v4 = var5_13 /* !! */ ;
                            if (var3_4 != 0) ** GOTO lbl45
                            6296158817913610389L ^ var1_2;
                            if (v4.equals("null")) {
                                v5 = null;
                            } else {
                                v4 = var5_13 /* !! */ ;
lbl45:
                                // 2 sources

                                v5 = var8_14 = NbtUtils.method_32260((String)v4);
                            }
                            if (var8_14 != null || var3_4 != 0) {
                                var13_15 = Globals.Minecraft;
                                var16_12 = var13_15.level;
                                var5_13 /* !! */  = ItemStack.CODEC.parse((DynamicOps)((Level)var16_12).method_30349().method_57093((DynamicOps)NbtOps.INSTANCE), (Object)var8_14);
                                v2 = var5_13 /* !! */  instanceof DataResult.Success;
                                if (var3_4 != 0) continue;
                                if (v2 != 0) {
                                    var5_13 /* !! */  = (DataResult.Success)var5_13 /* !! */ ;
                                    var4_3.NonNullList.set(var6_9, (Object)((ItemStack)var5_13 /* !! */ .value()));
                                }
                            }
                        }
                        v2 = ++var6_9;
                    }
                    var6_10 = var4_3.NonNullList;
                    v6 = this;
                    if (var3_4 != 0) break block20;
                }
                catch (Throwable var7_8) {
                    try {
                        block28: {
                            block27: {
                                block26: {
                                    v7 = this;
                                    if (var3_4 != 0) break block26;
                                    if (v7 == null) break block27;
                                    v7 = this;
                                }
                                v7.close();
                                v8 = var7_8;
                                if (var3_4 == 0) break block28;
                                var6_11 = v8;
                                var7_8.addSuppressed(var6_11);
                            }
                            v8 = var7_8;
                        }
                        throw v8;
                    }
                    catch (Throwable var0_1) {
                        var19_16 = var4_3;
                        5133752859230142600L ^ var1_2;
                        v9 = new Object[3 >> 1];
                        v9[3 ^ 3] = var0_1;
                        var19_16.extraTooltips.getLogger().warn("Failed to read enderchest cache", v9);
                        return null;
                    }
                }
                if (v6 == null) break block29;
                v6 = this;
            }
            v6.close();
        }
        return var6_10;
    }

    private FileReaderUtil(ExtraTooltips object) {
        long l = longValue ^ 0x1D0A4E118300L;
        FileReaderUtil fileReaderUtil = object2;
        Object object2 = object;
        object = fileReaderUtil;
        ((FileReaderUtil)object).extraTooltips = object2;
        object();
        ((FileReaderUtil)object).NonNullList = net.minecraft.core.NonNullList.method_10213((int)((int)longValue_1), (Object)ItemStack.EMPTY);
    }

    public NonNullList<ItemStack> getclass_2371_2() {
        long l = longValue ^ 0x278EEC95D5C0L;
        return this.NonNullList;
    }

    public void doVoid_835() {
        block28: {
            FileReaderUtil fileReaderUtil;
            block21: {
                Throwable throwable;
                FileReaderUtil fileReaderUtil2;
                FileReaderUtil fileReaderUtil3;
                JsonObject jsonObject;
                int n;
                block20: {
                    int n2;
                    FileReaderUtil fileReaderUtil4;
                    long l;
                    block24: {
                        block23: {
                            Minecraft class_3102;
                            block22: {
                                l = longValue ^ 0x195048A22BEAL;
                                n = VoidUtil8.getInt_78();
                                fileReaderUtil4 = fileReaderUtil2;
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                if (n != 0) break block22;
                                Minecraft SaveAllCommand = MonsterRoomFeature;
                                if (SaveAllCommand.player == null) break block23;
                                MonsterRoomFeature = class_3102 = Globals.Minecraft;
                            }
                            if (class_3102.level != null) break block24;
                        }
                        return;
                    }
                    jsonObject = new JsonObject();
                    int n3 = n2 = 5 >> 3;
                    while (n3 < fileReaderUtil4.NonNullList.size()) {
                        fileReaderUtil3 = fileReaderUtil4;
                        if (n == 0) {
                            fileReaderUtil2 = (ItemStack)fileReaderUtil3.NonNullList.get(n2);
                            Object object = fileReaderUtil2;
                            if (!object.method_7960() || n != 0) {
                                JsonObject jsonObject2 = new JsonObject();
                                long cfr_ignored_0 = 0x6A2DFBE97788B435L ^ l;
                                FileReaderUtil fileReaderUtil5 = fileReaderUtil2;
                                Item class_17922 = ((ItemStack)fileReaderUtil5).method_7909();
                                jsonObject2.addProperty("item", class_17922.toString());
                                Minecraft class_3105 = Globals.Minecraft;
                                ClientLevel NarrationElementOutput = class_3105.level;
                                throwable = ItemStack.CODEC.encodeStart((DynamicOps)((Level)NarrationElementOutput).method_30349().method_57093((DynamicOps)NbtOps.INSTANCE), (Object)fileReaderUtil2);
                                n3 = throwable instanceof DataResult.Success;
                                if (n != 0) continue;
                                if (n3 != 0) {
                                    Object object2 = ((DataResult.Success)throwable).value();
                                    n3 = object2 instanceof CompoundTag;
                                    if (n != 0) continue;
                                    if (n3 != 0) {
                                        CompoundTag class_24872 = (CompoundTag)object2;
                                        long cfr_ignored_1 = 0x22C0708A1B745CC0L ^ l;
                                        jsonObject2.addProperty("nbt", NbtUtils.method_32271((CompoundTag)class_24872));
                                        jsonObject.add(String.valueOf(n2), (JsonElement)jsonObject2);
                                    }
                                }
                            }
                            n3 = ++n2;
                            continue;
                        }
                        break block20;
                    }
                    fileReaderUtil3 = fileReaderUtil4;
                }
                File file = fileReaderUtil3.getFile();
                file.createNewFile();
                fileReaderUtil2 = JsonConfiguration.GSON.newJsonWriter((Writer)new FileWriter(file));
                try {
                    JsonConfiguration.GSON.toJson((JsonElement)jsonObject, (JsonWriter)fileReaderUtil2);
                    fileReaderUtil = fileReaderUtil2;
                    if (n != 0) break block21;
                }
                catch (Throwable throwable2) {
                    Throwable throwable3;
                    block27: {
                        block26: {
                            FileReaderUtil fileReaderUtil6;
                            block25: {
                                fileReaderUtil6 = fileReaderUtil2;
                                if (n != 0) break block25;
                                if (fileReaderUtil6 == null) break block26;
                                fileReaderUtil6 = fileReaderUtil2;
                            }
                            fileReaderUtil6.close();
                            throwable3 = throwable2;
                            if (n == 0) break block27;
                            throwable = throwable3;
                            throwable2.addSuppressed(throwable);
                        }
                        throwable3 = throwable2;
                    }
                    throw throwable3;
                }
                if (fileReaderUtil == null) break block28;
                fileReaderUtil = fileReaderUtil2;
            }
            fileReaderUtil.close();
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    FileReaderUtil.longValue = VectorUtil.calcUtil3_2(-4654936639217331986L, -3082337075952066138L, MethodHandles.lookup().lookupClass()).calcLong_10(226392078426671L);
                    FileReaderUtil.listOfObject = new Object[98];
                    FileReaderUtil.listOfString_2 = new String[98];
                    FileReaderUtil.doVoid_836();
                    FileReaderUtil.map = new HashMap<K, V>(13);
                    var5 = FileReaderUtil.longValue ^ 94446841721873L;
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
                    var14_3 = new String[8];
                    var12_4 = 0;
                    var11_5 = "+:[m\u00a6\u00fd`\u00a6HF\u00e8b\u00a5\u009e\u007fU\u0010\u00af\u00e3\u0082\u008bn\u00ccsoiO)\u00829\u0014@\u001d\u0010\u00f6\u000e\u00ec\u00ff*\u00e2('\u00b0FSCH\u00b2\u00deN\u0010\u00b7\u00e6\u00c3\u00a4\u00a1\u00b1\u00ef\u00b5\u00d5\u009e\u00a9<_\u00b0\u00f9^ 8J\u0017\u00d5\u00c7\u00d4[\u00f9\u00c2\u00d8\u00f5=3\u009a\u009eh\u0014\u0089\u0006A5\u009d\u00c0\u00ae\u00b5eF 9\u009a\u0002i\u0010\u001f\u00e3\u00e5X\u008a\u00da+\u00dd\u00bd\u0002\u007f*I\u00ec\u00c0u";
                    var13_6 = "+:[m\u00a6\u00fd`\u00a6HF\u00e8b\u00a5\u009e\u007fU\u0010\u00af\u00e3\u0082\u008bn\u00ccsoiO)\u00829\u0014@\u001d\u0010\u00f6\u000e\u00ec\u00ff*\u00e2('\u00b0FSCH\u00b2\u00deN\u0010\u00b7\u00e6\u00c3\u00a4\u00a1\u00b1\u00ef\u00b5\u00d5\u009e\u00a9<_\u00b0\u00f9^ 8J\u0017\u00d5\u00c7\u00d4[\u00f9\u00c2\u00d8\u00f5=3\u009a\u009eh\u0014\u0089\u0006A5\u009d\u00c0\u00ae\u00b5eF 9\u009a\u0002i\u0010\u001f\u00e3\u00e5X\u008a\u00da+\u00dd\u00bd\u0002\u007f*I\u00ec\u00c0u".length();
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
                        var14_3[var12_4++] = FileReaderUtil.calcString_808(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "|\u0084\u00d2U\u00a5\u001a!\u0014\u00cc(2\u00ed\\\u00e5\u0092^\u0086\u0097E\u0019\u00e0\u00a7\u00b6\u00f6\u0012M\u00a0\u00b3\u00ea\u00b9+\u0004\u00bas\u00d1T+\u00c7\u0004u\u00dcK\u00eb\u00b2^\u00da|&\u00fd\u0014\u00ba\u0085\"\u0012B\u00d8\u0010\u0017Lac\u0095\u00e2O\f\u00cb\u0088\u0083Yv\u00fduq";
                        var13_6 = "|\u0084\u00d2U\u00a5\u001a!\u0014\u00cc(2\u00ed\\\u00e5\u0092^\u0086\u0097E\u0019\u00e0\u00a7\u00b6\u00f6\u0012M\u00a0\u00b3\u00ea\u00b9+\u0004\u00bas\u00d1T+\u00c7\u0004u\u00dcK\u00eb\u00b2^\u00da|&\u00fd\u0014\u00ba\u0085\"\u0012B\u00d8\u0010\u0017Lac\u0095\u00e2O\f\u00cb\u0088\u0083Yv\u00fduq".length();
                        var10_7 = 56;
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
                        var14_3[var12_4++] = FileReaderUtil.calcString_808(var15_9).intern();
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
            FileReaderUtil.listOfString = var14_3;
            FileReaderUtil.listOfString_1 = new String[8];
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
        var2_12 = 5962069151572329122L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        FileReaderUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        FileReaderUtil.listOfString_2[1] = "java/lang/Void";
        FileReaderUtil.listOfString_2[8] = "java/lang/Integer";
        FileReaderUtil.listOfString_2[33] = "java/lang/Boolean";
    }

    private static Throwable calcThrowable_32(Throwable throwable) {
        return throwable;
    }

    private static String calcString_808(byte[] byArray) {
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

    private static String calcString_809(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x128C;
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
            FileReaderUtil.listOfString_1[n2] = FileReaderUtil.calcString_808(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1026(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FileReaderUtil.calcString_809(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1164(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1018(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 29;
            case 2 -> 40;
            case 3 -> 45;
            case 4 -> 16;
            case 5 -> 17;
            case 6 -> 54;
            case 7 -> 48;
            case 8 -> 7;
            case 9 -> 52;
            case 10 -> 20;
            case 11 -> 12;
            case 12 -> 38;
            case 13 -> 57;
            case 14 -> 6;
            case 15 -> 33;
            case 16 -> 13;
            case 17 -> 26;
            case 18 -> 28;
            case 19 -> 11;
            case 20 -> 34;
            case 21 -> 5;
            case 22 -> 18;
            case 23 -> 37;
            case 24 -> 19;
            case 25 -> 46;
            case 26 -> 56;
            case 27 -> 36;
            case 28 -> 14;
            case 29 -> 25;
            case 30 -> 63;
            case 31 -> 62;
            case 32 -> 43;
            case 33 -> 61;
            case 34 -> 50;
            case 35 -> 49;
            case 36 -> 0;
            case 37 -> 32;
            case 38 -> 8;
            case 39 -> 31;
            case 40 -> 39;
            case 41 -> 4;
            case 42 -> 60;
            case 43 -> 23;
            case 44 -> 35;
            case 45 -> 58;
            case 46 -> 42;
            case 47 -> 27;
            case 48 -> 59;
            case 49 -> 10;
            case 50 -> 9;
            case 51 -> 3;
            case 52 -> 55;
            case 53 -> 15;
            case 54 -> 44;
            case 55 -> 30;
            case 56 -> 51;
            case 57 -> 21;
            case 58 -> 41;
            case 59 -> 53;
            case 60 -> 1;
            case 61 -> 2;
            case 62 -> 24;
            default -> 22;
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
        FileReaderUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_836() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "T \u0014}4(X(\u00156} D \u0017} 3E*\u0018>}\rD \u0017\u00016&S*\u000b";
        objectArray[1] = Void.TYPE;
        FileReaderUtil.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "m\u0016!\u00045wa\u001e O|\u007f}\u0016\"\u0004\u0015ka\u0017";
        objectArray[3] = "^sOd\tb[<k`FoQ`";
        objectArray[4] = "Lno4O\u0010Ga~{\u0013\u0019@c|6\u0015Rrvi0";
        objectArray[5] = "\tZt\u0016\u0014\f\u0002UeYu\u0002\t^a\u0003";
        objectArray[6] = "{\t\u001aYj\u001aw\u0001\u001b\u0012#\u0012k\t\u0019YG\u0006w\b2\u001bh\u0018}\b\u0003";
        objectArray[7] = "Q_y4W\u007fZPh{*gIWa2";
        objectArray[8] = Integer.TYPE;
        FileReaderUtil.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "Ms//Y\u001dQi-sC\tAjfbG\u0001Go</B\u0005Rmf\u0389";
        objectArray[10] = "\t_F5\u0000x\t_Qi\fw\u0013\u0014Qw\fb\u0014e\u0001*]";
        objectArray[11] = "+|dh~\u0018+|s4r\u001717s*r\u00026F'r%";
        objectArray[12] = "$\u0005\u001fVV;$\u0005\b\nZ4>N\b\u0014Z!9?YK\fc";
        objectArray[13] = "I5)JgNI5>\u0016kAS~>\bkTT\u000flS3\u001e";
        objectArray[14] = "$\u0001w\"I -\u000ftk\n<\"\u001csmH&=\u000fneK!i-uhA,";
        objectArray[15] = "K\u00053P{}K\u0005$\fwrQN$\u0012wgV?uK'&";
        objectArray[16] = "2Q7pGJ2Q ,KE(\u001a 2KP/kqj\u0012\u0014";
        objectArray[17] = "n\u001c)e$\"r\u0006+9>6b\u0005`(:>d\u0000:e7'h@(.7#t\u001c+e;8e\u001b\".x\u001an\n;'3";
        objectArray[18] = "\u000e\nx\u0006\u0001\u0013\u0012\u0010zZ\u001b\u0007\u0002\u00131K\u001c\u0014\u0004VsG\u0014\u0001\b\u0016x\u0006:*\u000e\u001fxM\u0001";
        objectArray[19] = "%pQM{{9jS\u0011ao)i\u0018\u0000eg/lBM`c:n\u0018\u031f";
        objectArray[20] = "/RY\u001a5?#ZXQ|7?RZ\u001a\u0018##S{V85/I";
        objectArray[21] = "L\"\u001a\u0010CbP8\u0018LYv@;S]]~F>\t\u0010PgJ~\u001eQ_qJ7StBxM\u0013\u0012PW~D%\u000f_E~L>";
        objectArray[22] = "bn[VARbnL\nM]x%L\u0014MH\u007fT\u0019K\u0014";
        objectArray[23] = "xK\u0007}\u0011=xK\u0010!\u001d2b\u0000\u0010?\u001d'eqFgIa";
        objectArray[24] = "*uj>eI#{iw&U,hnqdO3{sygHg^fdit,ir||\u0002\u001aodsmU:";
        objectArray[25] = "\u000fuv\u0010X\r\u000fuaLT\u0002\u0015>aRT\u0017\u0012O0\u000b\u0005]";
        objectArray[26] = "mF#aO/q\\!=U;a_j,Q3gZ0aT7rXj\u03b3";
        objectArray[27] = "\u0005!\u007f:Y \u000e.nu#$\u001d/~:\u0015 \n";
        objectArray[28] = "Sto8]OOnmdG[_m&u@HY(dyH]Uho8fvSa";
        objectArray[29] = "4Q>)99Aq5&(v \u007f>-,,T";
        objectArray[30] = "3\u0005X\u0004\u001b[/\u001fZX\u0001O?\u001c\u0011I\u0005G9\u0019K\u0004\u0000C,\u001b\u0011\u04c7";
        objectArray[31] = "q\bTx\u0007im\u0012V$\u001d}}\u0011\u001d5\u001an{TR8\u001cq\u007f\u000eZ9\u001b2_\u0014Z;\u0014hw\u0015]";
        objectArray[32] = "afUc0Bd)ekrN";
        objectArray[33] = Boolean.TYPE;
        FileReaderUtil.listOfString_2[33] = "java/lang/Boolean";
        objectArray[34] = ",\u0010}!\u001d(%\u001e~h^4*\ryn\u001c.5\u001edf\u001f)a;ia\u0011*&\u001c_\u007f\u0003";
        objectArray[35] = " Iq\u0000bQ)GrI!M&TuOcW9GhG`Pmb}Znl&UiB{";
        objectArray[36] = "j{\"0W}va lMifbk}Ia`g10Dxl'\u0002rJjde6";
        objectArray[37] = "\t\u0006+\u000er \t\u0006<R~/\u0013M<L~:\u0014<i\u0019/z";
        objectArray[38] = "s[F\u001dE=s[QAI2i\u0010Q_I'na\u0003\u0004\u0011f";
        objectArray[39] = "p>!gV:|6 ,\u001f2`>\"gB!a4-$\u001f\u001f`>\"\u001eC<g4>";
        objectArray[40] = "H\u0007N\"\u0005\u0011MHo1B\fG\u0014";
        objectArray[41] = " \u00145\u0011Cl \u0014\"MOc:_\"SOv=.w\u000b\u001c";
        objectArray[42] = "\u001a\u007f\u001fb\u0010;\u0004w\u0005-k\u001b9Z";
        objectArray[43] = "x>6)KUs1'f&Qs-\u0013-\u0014Lw1#-";
        objectArray[44] = ":G\u0010=W@d\u0007\u001e<=\u001bgE\u001dkQ)3\u0001G5\u0006~7BMh\u0003\u001bo\u0002\u0011u=EwH\u00064E\u0005p_\f\f\r\u0000g\b\u00172S@i\t}";
        objectArray[45] = "RP87S\u0013ZLo}6\u0010\u0006L\u0013>Q\u00101^8)[\fk\t<<IGRO1*Nv\u000fV(&Z\u0018\u0001K:E";
        objectArray[46] = "\u001c\u000fTe\u001a\"K\u000b\u001e-*8HV\u00192m(!\u000f\u001foNxDW_3SF\u001c\u000fTe\u001a\"K\u000b\u001e-*";
        objectArray[47] = "\u0003W\u0013P>DETRV\u0002L=\t\u001f\u001e8\u0004Y^\u001bTp4\u0000\t\u0012\u00142PW\rX\\\u0002";
        objectArray[48] = "\"!/>xD5zsq\u001bI-u)lv\u007f7w4|\u001bB,d,yiM+wv\u0000 Y:evx`^-oNgvGug#o \u001c+\u001e";
        objectArray[49] = "AO7\u00042+\u0002D(SM?\u0011@6\u000e\u001akL\u0013m[M8OLl\u0001-/\u0014\u0010#";
        objectArray[50] = "qJ\u001f:;)i]\u001eo[~vMkg4~vK/k;-fCI?`!\"1";
        objectArray[51] = "c\u0017(\fn'8\u0005\"\u001e\u001602\u0012\u0011\u0017T$8\b\u001f\u0006t24\u0012X\u0001x`:\u0004#Wv/;n";
        objectArray[52] = "\u0018\u000e\u0000P\u001a'FN\u000eQpbI\u0002\u0000aMb\u0018\u0014S\u0004\u0015\"D\tm";
        objectArray[53] = "\u001b;;\u0013X{M`a\u0003%\u000b.D\u001cq\u001c'\u001cq?\u0014\u0014;K;";
        objectArray[54] = "b2*2DXcd 3x\u000b<44//\\cioC\u0016\u0000/;</\u0004]0f";
        objectArray[55] = "p\u001cFs-\rbAY.A\u0004s\u0005Tv-6%A\u000f-paqEJa$X{\u001a_kA";
        objectArray[56] = "\r)oI{][' H\u0011O\f+P\u0011,\u0016Zw4F(\\\u0012GlUaF\u0018?7GkT`?0M|HZw2E\u0011";
        objectArray[57] = "\u0004\u0014(jRz\u001b\u0002{g8j\u0005\t'go=]Y}38d\u0014\u000f\"aF{\u0002\\/";
        objectArray[58] = ".c%9wx3r51\rc%z/C0!|:y'g%6rI `~tg(;gc \u00001#lq\":y!d\u001c";
        objectArray[59] = "o\b>\u001c\r\u0013p\u001ei[c\u041c\u000e\u00013A\u000fS1\b!\u001b\u000f";
        objectArray[60] = "U?\u000fX>.Qc\bQN8HjTP\u0019m\u00169\t<sk\u0019=\u0000X$oSu";
        objectArray[61] = "1\u001c4\u001avoiNb\u0000\u0007:T\u001c8Q=&0K<\u001bu\u0016i\u001c5[7r>\u0018\u007f\u0013\u0007";
        objectArray[62] = "!U!@E1 \u000b \u001c?'4[1]DJ\"\u0000-_\u0003s!]6\\?";
        objectArray[63] = "qEO>`\u0019/\u0005A?\nH,G\"2q\u0017%\u0005Gj1K8;\u0019r{\\yCYulVA";
        objectArray[64] = "\u0015 \\~{?C.\u0013\u007f\u0011-\u0014\";av<\u00154\u001fj\u0011yE~Y+u.A4\u0011\u001b,yHtS\u007f{}\u0002<ccq%\u0015 Y+s-x";
        objectArray[65] = "9K-Cr\u0015.\u0010q\f\u0011\r9\u000e7\u0010\u0011\u00137\u000e.\u0004c\u001c0\u001dt}*\b!\u000ft\u0005j\u000f6\u0005L\u001a|\u0016n\r!\u0012*M0t";
        objectArray[66] = "8]\u00166ORa\u0000\t&$Q6\n.'\\@ \u000b\u000e!ITZ\u0004N9HS0]\u0013&X8\"\u0006\u00147J\u0002j\u0004\u001cZ";
        objectArray[67] = "+B8\n\u001dW \u0011r\u0014g@,\u0004i\n\u000brzB3R^%+\u00157UYH#@5Vg\u0018|H3]\u0003Ox\u0002{m";
        objectArray[68] = "\u0005)J\u0004#t\u000b4Xg$~\u00067^g7z\u0000!]]\u007fx\bL";
        objectArray[69] = "H0%F=`\u001f4o\u000e\rz\u001cih\u0011Jju6h\rv<\rvo\u001a|\u0004H0%F=`\u001f4o\u000e\r";
        objectArray[70] = ";3|\u0007\u0010Y3/+MuRx7p7\u000e[dPq\u0010\f_n>\u007f\r\u001e<9=)\u0007LF|km\u0018u\u0007\u007f!nM\rGx6du";
        objectArray[71] = "T~d+;K\u000fln9C\\\u0005{]0\u0018O\u0012fr$C\u000eU7.{'YQ}fK";
        objectArray[72] = "^yr\u000b\u001a9\u001drm\\e-\u000evs\u00012sW (mT!\n}h\u0017\u0017*\u0015*";
        objectArray[73] = "D\u0000};7q[\u0018t ^4Z\"h9?.Ry)~nr\r\u001d~z$:=";
        objectArray[74] = "?`\u000fN&47|X\u0004C-aA\u001d[%Q:z\u0016\\;)ah\u001cNC+;yX\f'8\u007ff\u0019<;1gn\b\u0006s3o\u0003";
        objectArray[75] = "g`G8/Zf6M9\u0013\t9fY%D^g1\u0001I,\u0000'h\f-*Yim";
        objectArray[76] = "0yNKtSn9@J\u001e\u0006djJ\u0000\u001e\u0015`fN\u0014$]bn#";
        objectArray[77] = "x\u0004?]\u0017z&D1\\}?%\u0006RQ\u0006t,D7\tF(1zi\u0011\f?p\u0002)\u0016\u001b5HA/\u001d\u0006|0\u0001(\n\fD";
        objectArray[78] = "\u00182\u001a\u0014f#\u001ekT\u0011W\"J)\u0005\u0010;\u0010\u001ak[HW;J,\u000b\u0019% ]e\u0019w";
        objectArray[79] = "-\u0005M[\u001b\u0004&V\u0007Ea\u0013*C\u001c[\r!|\u0005F\u0002Yvz\u0002L\u0006Q\u0012-\u0006\u0006Na\u001c*\u0001D\u0002\f\u0014\u007f\u0003G<";
        objectArray[80] = "u0\u0019(A!tf\u0013)}y''\u0003>\u0011Ksf^i}`rd\u0007)\u0005d.c\u000eY";
        objectArray[81] = "\u007fKdRmipC|R\u000f\u0188\u0013\u001c}\u0006kfvD=ZvX";
        objectArray[82] = "C\"{\r\u001c\u0015R<a\t'\nE6eX'OQ#c\r_\u000fV4i5";
        objectArray[83] = "\u0019\u000bU[0\u0012N\u000f\u001f\u0013\u0000\fIN\u0001\bk\u001b$K\f\u0005jJ@_\u0002Z:vY_\u0001\u000b<\u0012MQ^[\u0000K\u0019\u0006_Qd\u001c\u001dL\u0017a";
        objectArray[84] = "$aT+\u0011t;w\u0003l\u007f\u021eE<LxN\"{b\fvO";
        objectArray[85] = "\u00107vN\u0005n\u000f!!\tk;q8+\u0013\u00079\u001bav\f\u0017R\u0013as\u001c\u00008J<l\fk";
        objectArray[86] = "JGqmPt\tLn:/k\u0016YtlCYD\u0014,:/w\u0002Llb\u0016h\u001aEw\u000b";
        objectArray[87] = "\u000e)A`~\u0010\u0007;\u001b`\u0002\u0215j'MgcU\u0011&\u0013f?";
        objectArray[88] = "XBN)\u000b`WJV)i\u049c4\u0015W}\roQM\u0017!\u0010Q";
        objectArray[89] = "`I>[o/s\r!\u001a_ ~\u0013?\b_3z\u0015)\u000be{x\u001dD";
        objectArray[90] = "(' Z~\u0002~)o[\u0014\u0016(5\u001f\u0002)I\u007fy{U-\u00037I#Fd\u0019=1xTn\u000bE";
        objectArray[91] = "sC\u0004\u0013V\u0005{_SY3\u0006'_/\u001aT\u0006\u0015Z\f\u001d^\u001aJ[W\u0018\r\u000b!\u0018\n\u001a]`0\u001d\u0017_\u0003\u0004#Y\b\u001e3";
        objectArray[92] = "\\<\u0005\u0002\u001f\u0004\u001f7\u001aU`\u001b\u0000\"\u0000\u0003\f)Ro^\\`\u0018W9\u001eXY\u001b\n\"\u001dd";
        objectArray[93] = "|*\u0015\u007f\u0005K}t\u0014#\u007f[c(\u0017b\u0012vt:0\u007f\u001b]\u0019#Dy\u0001\f  \u0019b\u00020";
        objectArray[94] = "YoH\r\u001f@\u000ek\u0002E/I\u001d/\u0011ST$_/\tL\u0017\\\u001f(\u001eF/B^5\u0006\u000b\u0016A\u0003.\u00057";
        objectArray[95] = "\u0002f7Dn\\\u0010(!\u0005\u0014\u0004\u0011ZgVn\u0010Fgf\u0000d\u0011";
        objectArray[96] = "aJz~l ~\\-9\u0002\u0530\u0000Bs+cf{C-*?\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "\u0004\u001d\u0015F\u000b\u0004\u000eB\u0000LnX\u0006]\u000bQ\u0002jV\u001eS\u0007U=\rF\u0011T\u0017O\u0002A\u0002\u000enDS_\u0017\b\u001fYVC\u00146";
    }

    private static Class calcClass_742(long l, long l2) {
        Class<?> clazz = null;
        int n = FileReaderUtil.calcInt_1018(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FileReaderUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2226(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2227(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2228(long l, long l2) {
        int n = FileReaderUtil.calcInt_1018(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = FileReaderUtil.calcClass_742(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileReaderUtil.calcClass_742(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileReaderUtil.calcField_2226(clazz3, string2, clazz2)) != null) {
                    FileReaderUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileReaderUtil.calcField_2227(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileReaderUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileReaderUtil.calcClass_742(392038542046222L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2226(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2227(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2228(long l, long l2) {
        int n = FileReaderUtil.calcInt_1018(l, l2);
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
                clazz3 = FileReaderUtil.calcClass_742(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileReaderUtil.calcClass_742(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileReaderUtil.calcMethod_2226(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileReaderUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileReaderUtil.calcClass_742(392038542046222L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileReaderUtil.calcMethod_2227(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileReaderUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileReaderUtil.calcClass_742(392038542046222L, 0L);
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

    private static MethodHandle calcMethodHandle_742(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'B' || c == '\u00d8' || c == 'E' || c == '\u00f2') {
                field = FileReaderUtil.calcField_2228(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'B' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FileReaderUtil.calcMethod_2228(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1027(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FileReaderUtil.calcMethodHandle_742(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1165(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FileReaderUtil.class, "calcObject_1026", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FileReaderUtil.class, "calcObject_1027", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

