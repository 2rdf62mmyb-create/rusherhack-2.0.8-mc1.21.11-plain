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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.core.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LevelReader;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class WeatherHudElement
extends TextHudElement {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getText() {
        long l = longValue ^ 0x440A61A9525EL;
        WeatherHudElement weatherHudElement = object;
        long cfr_ignored_0 = 0x6CB79B12FADB7136L ^ l;
        Object object = "Clear";
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        boolean bl = WorldUtils.isThundering();
        if (stringArray == null) {
            if (bl) {
                long cfr_ignored_1 = 0x395A78B31386C76BL ^ l;
                object = "Thundering";
                return "Thundering";
            }
            bl = WorldUtils.isRaining();
        }
        if (bl) {
            String string;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            BlockPos class_23382 = ((Entity)class_7462).method_24515();
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            BlockPos class_23383 = class_23382;
            ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
            Minecraft SaveAllCommand = Globals.Minecraft;
            ClientLevel NarrationSupplier = SaveAllCommand.level;
            int n = NarrationSupplier.method_8615();
            BlockPos class_23384 = class_23382;
            Biome class_19592 = (Biome)((LevelReader)NarrationElementOutput).method_23753(class_23383).value();
            if (class_19592.method_39927(class_23384, n)) {
                long cfr_ignored_2 = 0x7FE01336DD2478C6L ^ l;
                string = "Raining";
            } else {
                long cfr_ignored_3 = 0x673BB4E80FD49718L ^ l;
                string = "Snowing";
            }
            object = string;
        }
        return object;
    }

    public WeatherHudElement() {
        long l = longValue ^ 0x6FD9210A3E51L;
        long cfr_ignored_0 = 0x46F4CEE9091A1F8AL ^ l;
        super("Weather");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                WeatherHudElement.longValue = VectorUtil.calcUtil3_2(3089217891259800290L, -5044149933674511573L, MethodHandles.lookup().lookupClass()).calcLong_10(3375956108539L);
                WeatherHudElement.listOfObject = new Object[32];
                WeatherHudElement.listOfString_2 = new String[32];
                WeatherHudElement.doVoid_563();
                WeatherHudElement.map = new HashMap<K, V>(13);
                var0 = WeatherHudElement.longValue ^ 128757902770260L;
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
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u008f\u00c5\u00e5\u0014\u00a3<!\u00ff\u00a2\u00cf\u0013\u00ef\u00d0#\u00b0\u00a1\u00d5\u0099\u00e9;\u0013\u00f9\u00e5\u00ca\u00e9S\u00c1j\u00e8\u00c1\u0086?\u0010(w\u00f9\u0086\u0013\u0015\u008cO\u000bB\u00dfx>\u00ef\u001fD\u00107%\u00c5Wgb\u00aej5\u00b2\u00d8\fC\u0016\r\u00a6";
                var8_6 = "\u008f\u00c5\u00e5\u0014\u00a3<!\u00ff\u00a2\u00cf\u0013\u00ef\u00d0#\u00b0\u00a1\u00d5\u0099\u00e9;\u0013\u00f9\u00e5\u00ca\u00e9S\u00c1j\u00e8\u00c1\u0086?\u0010(w\u00f9\u0086\u0013\u0015\u008cO\u000bB\u00dfx>\u00ef\u001fD\u00107%\u00c5Wgb\u00aej5\u00b2\u00d8\fC\u0016\r\u00a6".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = WeatherHudElement.calcString_449(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\\\u00a1#\u0006\u00ab\u0002\u00cb\u0096\u00f9U\u00f4\u00df\u00a2%\u00b2\u00c8 \u00b1\u00dfL1\r\u001a\u0017\u00ba\u00a9\u00fd\u00f6\u00d1\rN\u00bf\u00dc\u00cd|G\u00af\u009f\u00cb\u009a\u00aa\u00cf\u00e5\u00d2\u00d8\u0087\u00cc\u00b0a";
                    var8_6 = "\\\u00a1#\u0006\u00ab\u0002\u00cb\u0096\u00f9U\u00f4\u00df\u00a2%\u00b2\u00c8 \u00b1\u00dfL1\r\u001a\u0017\u00ba\u00a9\u00fd\u00f6\u00d1\rN\u00bf\u00dc\u00cd|G\u00af\u009f\u00cb\u009a\u00aa\u00cf\u00e5\u00d2\u00d8\u0087\u00cc\u00b0a".length();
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
                    var9_3[var7_4++] = WeatherHudElement.calcString_449(var10_9).intern();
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
        WeatherHudElement.listOfString = var9_3;
        WeatherHudElement.listOfString_1 = new String[5];
        WeatherHudElement.listOfString[2] = "X\r\u00e1\u00e2\u009f\u009e\u00f27";
        WeatherHudElement.listOfString_2[5] = "java/lang/Integer";
        WeatherHudElement.listOfString_2[6] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_261(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_449(byte[] byArray) {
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

    private static String calcString_450(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F2E;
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
            WeatherHudElement.listOfString_1[n2] = WeatherHudElement.calcString_449(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_655(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WeatherHudElement.calcString_450(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_734(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_657(long l, long l2) {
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
            case 1 -> 21;
            case 2 -> 32;
            case 3 -> 58;
            case 4 -> 10;
            case 5 -> 56;
            case 6 -> 51;
            case 7 -> 1;
            case 8 -> 44;
            case 9 -> 5;
            case 10 -> 27;
            case 11 -> 37;
            case 12 -> 39;
            case 13 -> 45;
            case 14 -> 24;
            case 15 -> 41;
            case 16 -> 3;
            case 17 -> 20;
            case 18 -> 49;
            case 19 -> 8;
            case 20 -> 12;
            case 21 -> 40;
            case 22 -> 31;
            case 23 -> 33;
            case 24 -> 15;
            case 25 -> 50;
            case 26 -> 16;
            case 27 -> 19;
            case 28 -> 17;
            case 29 -> 22;
            case 30 -> 23;
            case 31 -> 52;
            case 32 -> 63;
            case 33 -> 18;
            case 34 -> 29;
            case 35 -> 34;
            case 36 -> 38;
            case 37 -> 9;
            case 38 -> 43;
            case 39 -> 60;
            case 40 -> 47;
            case 41 -> 42;
            case 42 -> 36;
            case 43 -> 46;
            case 44 -> 54;
            case 45 -> 61;
            case 46 -> 26;
            case 47 -> 6;
            case 48 -> 13;
            case 49 -> 25;
            case 50 -> 53;
            case 51 -> 2;
            case 52 -> 7;
            case 53 -> 0;
            case 54 -> 62;
            case 55 -> 4;
            case 56 -> 48;
            case 57 -> 30;
            case 58 -> 55;
            case 59 -> 59;
            case 60 -> 35;
            case 61 -> 14;
            case 62 -> 28;
            default -> 57;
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
        WeatherHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_563() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001e2A\u001fKx\u001e2VCGw\u0004yV]Gb\u0003\b\u0003\t\u001e!";
        objectArray[1] = "\u0018[`\u0012jO\u0013Tq]\u000bA\u0018_u\u0007";
        objectArray[2] = "\\\u0012{OR;\\\u0012l\u0013^4FYl\r^!A(8U\t";
        objectArray[3] = "\u0018j\b|#x\u0018j\u001f /w\u0002!\u001f>/b\u0005PNa})";
        objectArray[4] = "\u007f|4'(6\u007f|#{$9e7#e$,bFq0pf";
        objectArray[5] = Integer.TYPE;
        WeatherHudElement.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = Boolean.TYPE;
        WeatherHudElement.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "]bfS\u001fP]bq\u000f\u0013_G)q\u0011\u0013J@X!LB";
        objectArray[8] = "}ujZS\u0003aoh\u0006I\u0017ql#\u0017M\u001fwiyZ@\u0006{)x\u0000H\u001aa)Z\u001bS\u001avRy\u001dM\u0005";
        objectArray[9] = "\u0000U\u0001 \u001f\u001f\u001cO\u0003|\u0005\u000b\fLHm\u0001\u0003\nI\u0012 \f\u001a\u0006\t\u0013gC\u001d\u0006I\u0002a\u001aD8N\bj\u0002\u001d9N\u0003y%\u000b\u0001C\nk\u001f(\u000eT\u0003";
        objectArray[10] = "\u001b5\n\u0015m\u000e\u0010:\u001bZ\u0010\u0016\u0003=\u0012\u0013";
        objectArray[11] = "8\u0019_\u001epD$\u0003]BjP4\u0000\u0016SmC2EMDk]$EnUpB>\u0004V";
        objectArray[12] = "{V^\u0017\u001c9{VIK\u00106a\u001dIU\u0010#fl\u001c\nI";
        objectArray[13] = "L1QC>!P+S\u001f$5@(\u0018\u000e =F-BC%9S/\u0018\u04b3";
        objectArray[14] = "!\u0002~\b]@T\"u\u0007L\u000f):f\u0000EFA";
        objectArray[15] = " \u001f\trE\u0000<\u0005\u000b._\u0014,\u0006@?[\u001c*\u0003\u001arV\u0005&C)0X\u0017.\u0001\u001d";
        objectArray[16] = "^\u0011\u001ct'\u0012B\u000b\u001e(=\u0006R\bU99\u000eT\r\u000ft<\nA\u000fU\u018a";
        objectArray[17] = "o>+\u000b>4o><W2;uu<I2.r\u0004n\u0010b";
        objectArray[18] = "\u0018W&_EPN\u0002(>L\nMFN\u0005\u001b\\(\u0007'\u0003\\R\u0010\u0006(PNm";
        objectArray[19] = "l\u000e@\t\u0017Jh\u000e\u0001NjD8\u001d\u0011\u0011\u0006vo]LOW!o\u0002\u0015N[Z6\u0002\u0010Jj";
        objectArray[20] = "\u0004\u001d^lMbRQ\u0014z7lR_\u0004r[^\u0004\u0012U/\b\t\u0005@\u0000-\u0006r\\@\u0005)72YJ\u000evI9X^X\u0015\u000bu\u0000L\u001c,\ro@\u001dd";
        objectArray[21] = "*\u00079(\u0006wg\u0001<fycv\b7{.4(_o\u0017@b&\u001a.|Dbg]";
        objectArray[22] = "D1N(?\u001a\u0014-\u001do[\u0010\u0002\rNs=\u0010\u001f8'.'N\u0016/\u001e(=\u000eGW";
        objectArray[23] = "O\u0005Q[}X\u001f\u0015Y\u0017\u0001\u0012q[\fO8\\\u0010\u0014UXj>N\u0001\u0000\u001fc_\u0001X\u0017M\u0001";
        objectArray[24] = "-\u000fr\u000e\u001c-e\u0004|\u0000 c\u001d\u0001f\u0000\u0019-|N?\u0017KO\"[jPB.m\u0002}\u0002 ";
        objectArray[25] = "R\\lW\u000b9\u001fZi\u0019t-\u000eSb\u0004#zQ\u000e9hD&\u000eU9\u0014N,\f\u0007";
        objectArray[26] = "\u0019\u0000N\u0016P'\u0013\nLDo>D\u0019O\u001a\u0003\f\u0013^\u0010@T[\u0013\u0006KE^ J\u0006NAok@ZN\u001fR=\u0015T/";
        objectArray[27] = "t\u0005:=\u000f\u0003}D:\u007ft\u0383EVe}\u000b\u0003}B x\u001e|";
        objectArray[28] = "B{o\ry[Hqm_FB\u001fbn\u0001*pB 7[F\u001c\u0014wd\u00058\u0017\u0015c2f";
        objectArray[29] = "n4u\u007f\u0011.\u007fm{8(plQ8\"B*x+u$Gd";
        objectArray[30] = "z%\u0012G\u000eU*9A\u0000j_<\u001f\u001b\u0000\fR*9\u001a\u001b\u0005>{?D\u0012\u0012\u0007}%\u0004Cj";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "?\u0005cjpn8Rc<KyU\u0002m'{a%Yxi&\u0013>\u0000ve9ce\u001588K";
    }

    private static Class calcClass_497(long l, long l2) {
        Class<?> clazz = null;
        int n = WeatherHudElement.calcInt_657(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WeatherHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1491(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1492(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1493(long l, long l2) {
        int n = WeatherHudElement.calcInt_657(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WeatherHudElement.calcClass_497(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WeatherHudElement.calcClass_497(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WeatherHudElement.calcField_1491(clazz3, string2, clazz2)) != null) {
                    WeatherHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WeatherHudElement.calcField_1492(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WeatherHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WeatherHudElement.calcClass_497(118939810114486L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1491(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1492(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1493(long l, long l2) {
        int n = WeatherHudElement.calcInt_657(l, l2);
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
                clazz3 = WeatherHudElement.calcClass_497(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WeatherHudElement.calcClass_497(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WeatherHudElement.calcMethod_1491(clazz, string, clazz2, n2, classArray2)) != null) {
                        WeatherHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WeatherHudElement.calcClass_497(118939810114486L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WeatherHudElement.calcMethod_1492(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WeatherHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WeatherHudElement.calcClass_497(118939810114486L, 0L);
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

    private static MethodHandle calcMethodHandle_497(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'G' || c == '\u00ed' || c == '\u00c6' || c == '\u00e1') {
                field = WeatherHudElement.calcField_1493(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WeatherHudElement.calcMethod_1493(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_656(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WeatherHudElement.calcMethodHandle_497(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_735(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WeatherHudElement.class, "calcObject_655", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WeatherHudElement.class, "calcObject_656", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

