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
import java.lang.reflect.Modifier;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.network.protocol.common.CommonPacketTypes;
import org.rusherhack.client.FileInputStreamUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.IFieldRegistryUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil26 {
    public static final HashMap<PacketType<?>, Supplier<String>> CONST_3210;
    public static final HashMap<PacketType<?>, Supplier<String>> CONST_3211;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CipherUtil26.longValue = VectorUtil.calcUtil3_2(2980811003468647639L, -1881145105413627581L, MethodHandles.lookup().lookupClass()).calcLong_10(17202271477410L);
                CipherUtil26.listOfObject = new Object[82];
                CipherUtil26.listOfString_2 = new String[82];
                CipherUtil26.doVoid_872();
                CipherUtil26.map = new HashMap<K, V>(13);
                var0 = CipherUtil26.longValue ^ 104395504916822L;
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
                var9_3 = new String[12];
                var7_4 = 0;
                var6_5 = "4\u00c9\u00d9\u00a1\u00ac\u00b5\u00e6\u00dd\u0099#\u0092\u009b4\u00e4\u0091\u00d4\u0010r\u00f3\u00ae\u00c8\rt\f7\u00ae\u0005d^\u0098\u0017\u0010\u00e1\u0010q\u0011M\u0087Zrw\u00cf\u00a7\u0099\u0091\u00baQe\u009b\u0018\u0018\u00f3b\u00d2\u00e0\n\u00a7\u00c3\u00a4\u0001\u00e56\u00c26\u0089X]\u00e9\u001f\u0010%\u0081\u00a6aw\u0010A\u00d2\u00dd{|(]\u00f9\u00f4PM\u00144RZr\u0010\u00ea\u008ejX\u009e\u00f9\"\u00d0\u001eM\u0019F\u000es\u00c3\n\u0018w\u0086\u00a8\u00e5\u00be\u0081\u00a9\u00ec\u00d3\u00c9~\u00cf\u00fe\u00f3\u00d2\u00b2\u00cf\t\u00db+kxG\u00c2\u0010+\u00f8qy\u00e3\u00c9p\u00cb\u00dc\u00ac\u00e0l\u00c4\u00e0\u00ce\u00c8\u0010\u00158\u00a1\u00d5}\u0011'[\u007f\u009e\u0091Sv?~\u00ff\u0010Z\b@@\u0092'\u0003\u00bf\u00dby[1 A+\u00b5";
                var8_6 = "4\u00c9\u00d9\u00a1\u00ac\u00b5\u00e6\u00dd\u0099#\u0092\u009b4\u00e4\u0091\u00d4\u0010r\u00f3\u00ae\u00c8\rt\f7\u00ae\u0005d^\u0098\u0017\u0010\u00e1\u0010q\u0011M\u0087Zrw\u00cf\u00a7\u0099\u0091\u00baQe\u009b\u0018\u0018\u00f3b\u00d2\u00e0\n\u00a7\u00c3\u00a4\u0001\u00e56\u00c26\u0089X]\u00e9\u001f\u0010%\u0081\u00a6aw\u0010A\u00d2\u00dd{|(]\u00f9\u00f4PM\u00144RZr\u0010\u00ea\u008ejX\u009e\u00f9\"\u00d0\u001eM\u0019F\u000es\u00c3\n\u0018w\u0086\u00a8\u00e5\u00be\u0081\u00a9\u00ec\u00d3\u00c9~\u00cf\u00fe\u00f3\u00d2\u00b2\u00cf\t\u00db+kxG\u00c2\u0010+\u00f8qy\u00e3\u00c9p\u00cb\u00dc\u00ac\u00e0l\u00c4\u00e0\u00ce\u00c8\u0010\u00158\u00a1\u00d5}\u0011'[\u007f\u009e\u0091Sv?~\u00ff\u0010Z\b@@\u0092'\u0003\u00bf\u00dby[1 A+\u00b5".length();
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
                    var9_3[var7_4++] = CipherUtil26.calcString_857(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u009f-^\u00b9Fl\u001dU\u00f5\u00f1\u0099w\u00b2H4\u0012\u00cc\u00df\u00a3\u00c6W\u008ad\u009a\u0010\u0093MA\u00cfX\u0081e\u0013u\u00df\u00c5\b\u00c3\u00b2\u007fH";
                    var8_6 = "\u009f-^\u00b9Fl\u001dU\u00f5\u00f1\u0099w\u00b2H4\u0012\u00cc\u00df\u00a3\u00c6W\u008ad\u009a\u0010\u0093MA\u00cfX\u0081e\u0013u\u00df\u00c5\b\u00c3\u00b2\u007fH".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = CipherUtil26.calcString_857(var10_9).intern();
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
        CipherUtil26.listOfString = var9_3;
        CipherUtil26.listOfString_1 = new String[12];
        CipherUtil26.CONST_3210 = new HashMap<K, V>();
        CipherUtil26.CONST_3211 = new HashMap<K, V>();
        var11_10 = new GamePacketTypes();
        var12_11 = new CommonPacketTypes();
        var11_10.equals(var12_11);
        CipherUtil26.listOfString[5] = "\u00fae\u00ae\u00c8\u007f\u00acfw";
        CipherUtil26.listOfString[7] = "\u0080`M\u00bf@\u00c0\u00917";
        CipherUtil26.listOfString[9] = "\u00d9\u00d3\u0080\u00b7U\u00dc\u00e6d";
        CipherUtil26.listOfString[11] = "\u00cb\u00ea\u0085\u00ccdv)\u00c9";
        CipherUtil26.listOfString_2[7] = "java/lang/Integer";
        CipherUtil26.listOfString_2[9] = "java/lang/Boolean";
        CipherUtil26.listOfString_2[31] = "java/lang/Void";
    }

    public static String calcString_855(Packet<?> object, boolean bl) {
        StringBuilder stringBuilder;
        String[] stringArray;
        block13: {
            StringBuilder stringBuilder2;
            block10: {
                int n;
                String string;
                Packet<?> class_25962;
                long l;
                block12: {
                    int n2;
                    l = longValue ^ 0x6C4B5B322E83L;
                    class_25962 = object;
                    object = class_25962.getClass();
                    stringBuilder2 = new StringBuilder();
                    string = ((Class)object).getName().replace(".", "/");
                    stringArray = IFieldRegistryUtil.getStringArray_13();
                    String string2 = string;
                    string = FileInputStreamUtil.CONST_4134.getOrDefault(string2, string2);
                    n = n2 = string.lastIndexOf("/");
                    if (stringArray != null) break block12;
                    if (n >= 0) {
                        string = string.substring(n2 + (2 ^ 3)).replace("$", ".");
                    }
                    stringBuilder = stringBuilder2.append(string);
                    if (stringArray != null) break block13;
                    n = bl ? 1 : 0;
                }
                if (n != 0) {
                    StringBuilder stringBuilder3;
                    ArrayList<Field> arrayList;
                    Object object2;
                    block11: {
                        object2 = new ArrayList<Field>();
                        Object object3 = object = object;
                        while (object3 != null) {
                            if (stringArray != null) break block10;
                            object3 = object;
                            if (stringArray != null) continue;
                            if (object3 == Packet.class) {
                                arrayList = object2;
                                break block11;
                            }
                            Collections.addAll(object2, ((Class)object).getDeclaredFields());
                            object = ((Class)object).getSuperclass();
                            object3 = object;
                        }
                        arrayList = object2;
                    }
                    arrayList.removeIf(field -> {
                        long l = longValue ^ 0x60335199767BL;
                        return Modifier.isStatic(field.getModifiers());
                    });
                    long cfr_ignored_0 = 0x4A927CD257A614D2L ^ l;
                    stringBuilder2.append(" {\n");
                    object2 = object2.iterator();
                    Object object4 = object2;
                    while (object4.hasNext()) {
                        object = (Field)object2.next();
                        long cfr_ignored_1 = 0x5B7A9B1A3F1ECB38L ^ l;
                        ((Field)object).setAccessible((4 ^ 5) != 0);
                        stringBuilder2.append(Vec3class_2350sData.calcString_188("U8"));
                        string = ((Field)object).getName();
                        String string3 = string;
                        string = FileInputStreamUtil.CONST_4132.getOrDefault(string3, string3);
                        long cfr_ignored_2 = 0x768B90EE5D8172AFL ^ l;
                        stringBuilder2.append(string).append(": ");
                        try {
                            stringBuilder2.append(CipherUtil26.calcString_856(((Field)object).get(class_25962), 3 & 4));
                            stringBuilder3 = stringBuilder2;
                            if (stringArray != null) break block10;
                        }
                        catch (IllegalAccessException illegalAccessException) {
                            stringBuilder3 = stringBuilder2;
                        }
                        stringBuilder3.append("\n");
                        object4 = object2;
                    }
                    stringBuilder3 = stringBuilder2.append("}");
                }
            }
            stringBuilder = stringBuilder2;
        }
        String string = stringBuilder.toString();
        if (stringArray != null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
        return string;
    }

    public static String calcString_856(Object object, int n) {
        Object object2;
        block15: {
            boolean bl;
            Object object3;
            block14: {
                long l = longValue ^ 0x6A1B92E1E172L;
                String[] stringArray = IFieldRegistryUtil.getStringArray_13();
                object3 = object;
                if (object3 == null) {
                    long cfr_ignored_0 = 0x79E3CC3F69683880L ^ l;
                    return "null";
                }
                long cfr_ignored_1 = 0x7F23FEADFDE43286L ^ l;
                object = "  ".repeat(n);
                bl = object3 instanceof List;
                if (stringArray == null) {
                    if (bl) {
                        List list = (List)object3;
                        StringBuilder stringBuilder = new StringBuilder();
                        long cfr_ignored_2 = 0x1F8B05BC893B4318L ^ l;
                        stringBuilder.append((String)object).append("[\n");
                        Iterator iterator = list.iterator();
                        Iterator iterator2 = iterator;
                        while (iterator2.hasNext()) {
                            Iterator iterator3 = iterator;
                            iterator2 = iterator3;
                            Object e = iterator3.next();
                            stringBuilder.append((String)object).append(CipherUtil26.calcString_856(e, n + (3 >> 1))).append("\n");
                        }
                        StringBuilder stringBuilder2 = stringBuilder;
                        stringBuilder2.append((String)object).append("]");
                        return stringBuilder2.toString();
                    }
                    bl = object3 instanceof Map;
                }
                if (stringArray == null) {
                    if (bl) {
                        Map map = (Map)object3;
                        StringBuilder stringBuilder = new StringBuilder();
                        long cfr_ignored_3 = 0x6D7FE0A626EDE06DL ^ l;
                        stringBuilder.append((String)object).append("{\n");
                        Iterator iterator = map.entrySet().iterator();
                        Iterator iterator4 = iterator;
                        while (iterator4.hasNext()) {
                            Map.Entry entry = iterator.next();
                            iterator4 = iterator;
                            long cfr_ignored_4 = 0x190DFB0A20F2D053L ^ l;
                            stringBuilder.append((String)object).append(CipherUtil26.calcString_856(entry.getKey(), 2 & 5)).append(": ").append(CipherUtil26.calcString_856(entry.getValue(), 2 & 5)).append("\n");
                        }
                        StringBuilder stringBuilder3 = stringBuilder;
                        stringBuilder3.append((String)object).append("}");
                        return stringBuilder3.toString();
                    }
                    bl = object3 instanceof BlockHitResult;
                }
                if (stringArray == null) {
                    if (bl) {
                        BlockHitResult class_39652 = (BlockHitResult)object3;
                        StringBuilder stringBuilder = new StringBuilder();
                        long cfr_ignored_5 = 0x66CAADA265B4E5C9L ^ l;
                        StringBuilder stringBuilder4 = stringBuilder.append((String)object).append("{\n");
                        long cfr_ignored_6 = 0x5E0A5D89E448965L ^ l;
                        StringBuilder stringBuilder5 = stringBuilder;
                        stringBuilder.append((String)object).append("location: ").append(class_39652.method_17784()).append("\n");
                        long cfr_ignored_7 = 0x48A8AAFC50471AF9L ^ l;
                        stringBuilder5.append((String)object).append("blockPos: ").append(class_39652.method_17777()).append("\n");
                        long cfr_ignored_8 = 0x2E58A77D47C4783CL ^ l;
                        stringBuilder.append((String)object).append("direction: ").append(class_39652.method_17780()).append("\n");
                        stringBuilder.append((String)object).append("}");
                        return stringBuilder5.toString();
                    }
                    bl = object3 instanceof Holder.class_6883;
                }
                if (stringArray != null) break block14;
                if (bl) {
                    return ((Holder.class_6883)object3).method_40237().method_29177().toString();
                }
                object2 = object3;
                if (stringArray != null) break block15;
                bl = object2 instanceof Packet;
            }
            if (bl) {
                return CipherUtil26.calcString_855((Packet)object3, (3 & 5) != 0);
            }
            object2 = object3;
        }
        return object2.toString();
    }

    public static void setclass_9145(PacketType<?> class_91452) {
        long l = longValue ^ 0x7699027DFDA6L;
        PacketType<?> class_91453 = class_91452;
        CONST_3211.put(class_91453, () -> {
            long l = longValue ^ 0x7D6F4E1E958AL;
            return class_91453.id().method_12832();
        });
    }

    public static void setclass_9145_2(PacketType<?> class_91452) {
        long l = longValue ^ 0x43E0A40D12D7L;
        PacketType<?> class_91453 = class_91452;
        CONST_3210.put(class_91453, () -> {
            long l = longValue ^ 0x42B1372ACA69L;
            return class_91453.id().method_12832();
        });
    }

    private static Exception calcException_10(Exception exception) {
        return exception;
    }

    private static String calcString_857(byte[] byArray) {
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

    private static String calcString_858(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x763E;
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
            CipherUtil26.listOfString_1[n2] = CipherUtil26.calcString_857(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1078(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil26.calcString_858(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1228(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1073(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 2;
            case 2 -> 35;
            case 3 -> 60;
            case 4 -> 59;
            case 5 -> 12;
            case 6 -> 18;
            case 7 -> 4;
            case 8 -> 13;
            case 9 -> 14;
            case 10 -> 32;
            case 11 -> 31;
            case 12 -> 57;
            case 13 -> 8;
            case 14 -> 38;
            case 15 -> 43;
            case 16 -> 1;
            case 17 -> 47;
            case 18 -> 55;
            case 19 -> 52;
            case 20 -> 51;
            case 21 -> 5;
            case 22 -> 34;
            case 23 -> 33;
            case 24 -> 6;
            case 25 -> 50;
            case 26 -> 30;
            case 27 -> 37;
            case 28 -> 48;
            case 29 -> 23;
            case 30 -> 53;
            case 31 -> 28;
            case 32 -> 24;
            case 33 -> 42;
            case 34 -> 58;
            case 35 -> 63;
            case 36 -> 25;
            case 37 -> 17;
            case 38 -> 26;
            case 39 -> 61;
            case 40 -> 39;
            case 41 -> 46;
            case 42 -> 0;
            case 43 -> 45;
            case 44 -> 44;
            case 45 -> 41;
            case 46 -> 22;
            case 47 -> 7;
            case 48 -> 20;
            case 49 -> 11;
            case 50 -> 15;
            case 51 -> 16;
            case 52 -> 56;
            case 53 -> 3;
            case 54 -> 49;
            case 55 -> 9;
            case 56 -> 27;
            case 57 -> 36;
            case 58 -> 62;
            case 59 -> 54;
            case 60 -> 40;
            case 61 -> 21;
            case 62 -> 10;
            default -> 19;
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
        CipherUtil26.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_872() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002g0#q\\\u001e}2\u007fkH\u000e~yno@\b{##jD\u001dyy\u043f";
        objectArray[1] = "\t?!r\u001b-\u00177;=}9\u00106\u001arE";
        objectArray[2] = "s\"\u000b\u0003\u0000~x-\u001aLaps&\u001e\u0016";
        objectArray[3] = "g\u000b?&\n?g\u000b(z\u00060}@(d\u0006%z1r9Sc";
        objectArray[4] = "p4oW2?p4x\u000b>0j\u007fx\u0015>%m\u000e)@if";
        objectArray[5] = "BGgy^QIHv6#IZO\u007f\u007f";
        objectArray[6] = "H\u0001E\u0000#\u0011C\u000eTO\u007f\u0018D\fV\u0002ySd\tV\ri";
        objectArray[7] = Integer.TYPE;
        CipherUtil26.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "W.\u0004%Hs\\!\u0015j\u0014z[#\u0017'\u00121p \u0016-\u0000vX=";
        objectArray[9] = Boolean.TYPE;
        CipherUtil26.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "\u0015Y\bC4N\u0015Y\u001f\u001f8A\u000f\u0012\u001f\u00018T\bcNX`\u0011";
        objectArray[11] = "qgV9\u000b\u0013ooLvh\u0007k\"e6Q\u0014b";
        objectArray[12] = "x- SO\u0012x-7\u000fC\u001dbf7\u0011C\be\u0017bE\u001aK2+8\u001cQ\bI~lE\u0011";
        objectArray[13] = "1\u0012.sD\u001b1\u00129/H\u0014+Y91H\u0001,(on\u001bC";
        objectArray[14] = "d\u0004h Rxx\u001ej|Hlh\u001d!mLdn\u0018{ I`{\u001a!|Eco\u0013} \u0139";
        objectArray[15] = "\u0015wo7\u0000}\u001ex~x}e\r\u007fw1ld\u0016z}3\\";
        objectArray[16] = "mrzOt5sz`\u0000\u0017!w";
        objectArray[17] = "B/\\]nj\\'F\u0012\u0013z\\";
        objectArray[18] = "%^wQ]V%^`\rQY?\u0015`\u0013QL8d0F\u0006\n";
        objectArray[19] = "f(@h\u0010\u001ff(W4\u001c\u0010|cW*\u001c\u0005{\u0012\u0006uHF";
        objectArray[20] = "\u000f'G\u0014dG\u0011/][\u0003F\u00004P\u0001%@";
        objectArray[21] = "\u001c)I\rO^\u001c)^QCQ\u0006b^OCD\u0001\u0013\u000f\u0017\u0011";
        objectArray[22] = "lCY463pY[h,'`Z\u0010y(/f_J4-+s]\u0010\u01b2";
        objectArray[23] = "tP],hi\u0001pV#y&|hE$po\u0014";
        objectArray[24] = "5m \u001f`S+e:P\u0002O,x";
        objectArray[25] = "{\u0001eiF%p\u000et&-1r\u0005c|\u0001&\u007f";
        objectArray[26] = "Dm{\u0012#\u0017DmlN/\u0018^&lP/\rYW=\u000f}F";
        objectArray[27] = ",wQ`~30mS<d' n\u0018-`/&kB`\u0124";
        objectArray[28] = "r~\"Xhayq3\u0017\u0005eym\u0007\\7x}q7\\";
        objectArray[29] = "VC\u0005\bz\u0017]L\u0014G\u0017\u0017]Q\u0000";
        objectArray[30] = "Kwx\\QBWmz\u0000KVGn1\u0011LEA+l\u0017WCMkx\\pRPqv\u001cD";
        objectArray[31] = Void.TYPE;
        CipherUtil26.listOfString_2[31] = "java/lang/Void";
        objectArray[32] = "PS(J=SN[2\u0005uSTQ*B|H\u0014b,NwOYS*N";
        objectArray[33] = "2`y\u001c\u0007fG@r\u0013\u0016)\u001bIu\u0011\u0014d\u001d\u0002U\u0014\u0014k\r\u0017";
        objectArray[34] = "\u0005?0v3G\u001b7*9^]\u00032#ti[\u000005";
        objectArray[35] = "]#\u001f5\u0003FC+\u0005zn\\[.\f7YZX,";
        objectArray[36] = "r\u001f1-6}\u0007?:\"'2f11)#h\u0012";
        objectArray[37] = "NF?xc\u0007\u000e@9,\u0005S\u001f^\u001dvi]\u001cC5k~<OK`l?L\bX%t\u0005";
        objectArray[38] = "b`X\u0018#P!t[\u0016D\\0l\u007f\u001d N0\u0010\u0018\u00055N%![\u000b?Y]";
        objectArray[39] = "B7|E\u0017-Nn)\u001beq\u001f,,\u0013\tCNhvOZ\u0014C0 \r\u0007r\u0015=5De";
        objectArray[40] = " \u0006T\tF7h\u0006[\u0011+\u04b1\u0011MD\tZ+|\u001b]\rNT*\r^\u0019T9|\u0014Z\r+";
        objectArray[41] = "c\u0002v$Y95Gy0`f%';#\u001cf5|z#Xzd\f=0\u001db^B8 \u0007w'\u00068{^\u0007";
        objectArray[42] = "AU\u001dy$5NGWt\u001f3MB\u001ddD3W>\f\u007fbf\u0017S[m}<+";
        objectArray[43] = "Y\u0013\t\u0005qi\fR\u0018;\u0448\u0014\tS\u0014G7%PVZ\u000b";
        objectArray[44] = "s\u0001)fi9&@8X\u017cD#A4$/uzDzh";
        objectArray[45] = "B\u0017\r\f\u001fnD\u001dW\u0012v0C\u0017\u0016}O'_\u001a\u0012L\f)U\rj";
        objectArray[46] = "nQ\u001fAo\u0011$B\u001c_\u0006\b2a\u0002Tg\u0012::EUg\u0005*W\u0013Lc\u0011U";
        objectArray[47] = "e\u001eE vD3\u0007A4\tM7\u001eX\u0010oE3\u0015c?\t\u0012%\u0004U.dD<\u0000AQ4@f\u0018\u001e!sS#\u0000$";
        objectArray[48] = "_U\u0000F=.U\u0016O\u0019M0YQ\u001fF!\u0002\r\u0012@\u0011qUYP\u000eP/ePM\u0000\u0011M";
        objectArray[49] = "\u0007Ti9\u0012>U\u0007<:l\u0122e\u000e9?\u0000~\u000e\u0001+u\r";
        objectArray[50] = "|\u00103tgZ*\t7`\u0018M*\u00136lsZG\t ?iZ{\u0007kuh7%\u0019htu\u000b+R\"u\u0018\f<\n#zuZ%\u000e7\u0005";
        objectArray[51] = "\u001c\u000b W\u000b/\u001cA!Oy-\u000f\u00166Y\u0005+\t{ @\u001e=\u001aC&JD#s";
        objectArray[52] = " e\u000bB}#u$\u001a|.^)p\u0014\u001c5ewa\tFG>#f\b\u000e|`2{R|";
        objectArray[53] = "P\rs+M@O\u001dsptN^\u0018D'\u0011L3_y/\u0005^^\t`+\u0011!";
        objectArray[54] = "jvx~'\u0018)b{p@\u00148zB\u007f1{lwpo8J/yzx@";
        objectArray[55] = "JOPJg\u000f\nIV\u001e\u0001[\u001bWqJdYv\u0010LBpK\u001bFUFd4";
        objectArray[56] = "ew'UA+zg'\u000ex%kb\rM\u0000'|u2Y\u00031\u0006}?A\u001dsgb/AFJ";
        objectArray[57] = "\u0001\r*`<{S^\u007fcB\u011fcWzf.;\bXh,#";
        objectArray[58] = "[\u0019\u001e9\no\u0005Q@=q\u01b3?\u001d\u000fn\u0016'FY\u000f5OW[E\u0010:\u00125AZO\u007fq";
        objectArray[59] = "eA;6R\u0015cKa(;M`J\u001a*KQ\t\u000f#-\\]pK#v\u0005-";
        objectArray[60] = "\u001aY0`NtMK/:rx\r^71\u000e~\u000b3!(\u0015h\u0018\u000b'\"Ovq";
        objectArray[61] = "OV]&\u001dz@D\u0017+&~HA`0j|KTZ.Z\u0011\u001cLV7^ _B\\ &(TLZ2\u0017kZFMJ\u001f`T@_{\\n^W'";
        objectArray[62] = "A!.,\u000eF\u000b2-2gF\u00176/$\u000btCp\u007fx]#A1.2\u0018N\u0017(*&g";
        objectArray[63] = "/\u0011v&W%y\u001cco5&s\rz8Y\u0014$@#`\nC%\u001a{0\\&o\tx.5";
        objectArray[64] = "c\rQq=}5\u0014UeBk%\u001cK|8q>\u00190=+(%L@z8m=v\u000b{#a'\u001b]b'uX";
        objectArray[65] = "_:\u0016\u0003\u0002!\u0001rH\u0007y\u0518;>\u0007T\u001eiBz\u0007\u000fG\u0019";
        objectArray[66] = "\u000f\u001cfMC+Z]ws\u0543VYYy\u0003\u001dj\r\tnMyh\u0019\tb\u0003\u0000,\u0019R;sB-\u0007\u0012z\u001e\u00144\u0003\u0006\u0005";
        objectArray[67] = "c0#|\u0013\u0015cz\"da\fa%(e\f7b@*\u007fZ\u0007}/t}\b\r\f~0q\u0006\u0006u:0*_v";
        objectArray[68] = ")g~A\u0010\u0019x.g\u0012*\u000e$\u0005xTK\u0014,^?UK\u0003<3iLO\u0017C";
        objectArray[69] = "w\u0011J;C57\u0017Lo%u&\td9Nc0\u000eL8AcKKR8B~2\u000fRc\u001b\u000e/\u0013MlFl5\f\u0012)%";
        objectArray[70] = "}\u0013/NrbwP`\u0011\u0002|{\u00170NnN/To\u0019:\u0019z\u00123\u0012zpm\nnK\u0002";
        objectArray[71] = "rhg(1@$qc<NW$kk02-tz>$t]3i{<N\u00162rw&#@+vcY";
        objectArray[72] = "gM[\u0016q\u001fx][MH\u0011iXf\u001e#\u001am^G\u001f\u0006\u001fi@F\bH\u0018e@@\r*O:\u001b\u0015s";
        objectArray[73] = "?gU\u0018`_ub\u0012\u0006\rNb=Q(7\u001f>a)DfDj1L\u000euGtX";
        objectArray[74] = "\u0014O^B\u007f/E\u0006G\u0011E-\u0006\u000eIK)DE\rE\\:)\u0013\u0014AHE.G\fK\u0017.\u007f\u000e\u0015\u0018-";
        objectArray[75] = "(A^@}JxJB\u0001\u0005\u04ccFNO\u001b{B;^[\u00179#";
        objectArray[76] = "\f>[`CzY\u007fJ^\u02de\u0007\\0I#\u00016\u001f>C4y:\fyEd\t}\u001f<]^B|\u00040G3\u0014e\u0000$8";
        objectArray[77] = "fT%8UDjPw,ePlA\u00022\u00019gTr7\u0001E1G92eA8\u0017{j\f\\=P.V[FjJ;/\u001fF1\u0013K";
        objectArray[78] = ":]#H;\u0018k\u0014:\u001b\u0001\u001a(\u001c4Amsi\u0015(ZyB*\u001b\"M\u0001\u0019i\u001e6\u001djH \u0007e'";
        objectArray[79] = "-`{B]T'#4\u001d-J+ddBAx\u007f';\u001a\u0012/'vb\u0019L\u0012#{d\u0015-";
        objectArray[80] = "(i\u0011j`\u0002ho\u0017>\u0006Vyqv:wHiuGyyB~\rOrwDl<\f|}S\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[81] = "\t\u001e-8\u007f\u0015P\u001bct\u0003\\M]S}rUMYb>|_Z!j5rYH\u0010);xN0\u0018\"5~\\\u0001[,?i$";
    }

    private static Class calcClass_775(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil26.calcInt_1073(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil26.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2325(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2326(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2327(long l, long l2) {
        int n = CipherUtil26.calcInt_1073(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil26.calcClass_775(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil26.calcClass_775(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil26.calcField_2325(clazz3, string2, clazz2)) != null) {
                    CipherUtil26.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil26.calcField_2326(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil26.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil26.calcClass_775(200208906644411L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2325(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2326(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2327(long l, long l2) {
        int n = CipherUtil26.calcInt_1073(l, l2);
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
                clazz3 = CipherUtil26.calcClass_775(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil26.calcClass_775(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil26.calcMethod_2325(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil26.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil26.calcClass_775(200208906644411L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil26.calcMethod_2326(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil26.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil26.calcClass_775(200208906644411L, 0L);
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

    private static MethodHandle calcMethodHandle_775(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00c2' || c == 'Z' || c == 'd') {
                field = CipherUtil26.calcField_2327(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil26.calcMethod_2327(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1079(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil26.calcMethodHandle_775(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1229(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil26.class, "calcObject_1078", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil26.class, "calcObject_1079", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

