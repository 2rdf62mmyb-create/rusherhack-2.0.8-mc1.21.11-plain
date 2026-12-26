/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Version
implements Comparable<Version> {
    private final int intValue;
    private final int intValue_1;
    private final int intValue_2;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public int hashCode() {
        long l = longValue ^ 0x4E6CC6D6BAB8L;
        long cfr_ignored_0 = 0x9B2B8F4DFEB65CDL ^ l;
        long cfr_ignored_1 = 0x5ACE4328318C332CL ^ l;
        return this.intValue_1 * 10000 + this.intValue * 100 + this.intValue_2;
    }

    public int getPatch() {
        long l = longValue ^ 0x78AD71535B1BL;
        return this.intValue_2;
    }

    public static Version fromString(String object) {
        int n;
        long l = longValue ^ 0x7A51D2BC88EFL;
        String string = object;
        long cfr_ignored_0 = 0xBB3041F4F6D4F10L ^ l;
        long cfr_ignored_1 = 0x5018AAE03BDD0389L ^ l;
        String[] stringArray = string.replaceAll("[^0-9.]", "").split("\\.");
        object = new int[3];
        int n2 = n = 3 & 4;
        while (n2 < stringArray.length) {
            int n3 = n++;
            object[n3] = Integer.parseInt(stringArray[n3]);
            n2 = n;
        }
        return new Version((int)object[3 >> 2], (int)object[2 ^ 3], (int)object[2]);
    }

    public static String calcString_1252(String string) {
        long l = longValue ^ 0x24A174027AC4L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (4 ^ 5);
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 4 << (5 >> 2);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 3 << (2 ^ 3);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (3 << 2 ^ (2 ^ 3));
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public int getMinor() {
        long l = longValue ^ 0x23849B22B09FL;
        return this.intValue;
    }

    @Override
    public int compareTo(Version version) {
        long l = longValue ^ 0x4AA3FF13714DL;
        int n = Timer.getInt_109();
        Version version2 = version3;
        Version version3 = version;
        version = version2;
        int n2 = version.intValue_1;
        int n3 = version3.intValue_1;
        if (n != 0) {
            if (n2 != n3) {
                return version.intValue_1 - version3.intValue_1;
            }
            n2 = version.intValue;
            n3 = version3.intValue;
        }
        if (n != 0) {
            if (n2 != n3) {
                return version.intValue - version3.intValue;
            }
            n2 = version.intValue_2;
            n3 = version3.intValue_2;
        }
        if (n != 0) {
            if (n2 != n3) {
                return version.intValue_2 - version3.intValue_2;
            }
            n2 = 0;
            n3 = 1;
        }
        return n2;
    }

    public Version(int n, int n2, int n3) {
        Version version;
        int n4 = n3;
        Version version2 = version = this;
        version.intValue_1 = n;
        version2.intValue = n2;
        version2.intValue_2 = n4;
    }

    public String getString(boolean n) {
        block2: {
            Version version;
            block1: {
                int n2;
                block0: {
                    long l = longValue ^ 0x17BA3D00CF4FL;
                    version = comparable;
                    Comparable<Version> comparable = new StringBuilder();
                    int n3 = Timer.getInt_109();
                    n2 = n;
                    ((StringBuilder)comparable).append(version.intValue_1);
                    ((StringBuilder)comparable).append(".");
                    ((StringBuilder)comparable).append(version.intValue);
                    if (n3 == 0) break block0;
                    if (n2 != 0) break block1;
                    n2 = version.intValue_2;
                }
                if (n2 == 0) break block2;
            }
            ((StringBuilder)comparable).append(".");
            ((StringBuilder)comparable).append(version.intValue_2);
        }
        return ((StringBuilder)comparable).toString();
    }

    public int getMajor() {
        long l = longValue ^ 0x11F91A8AF26L;
        return this.intValue_1;
    }

    public String toString() {
        long l = longValue ^ 0xA4E9815FD78L;
        return this.getString(5 >> 2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        long l = longValue ^ 0x7A40EE55B22BL;
        int n = Timer.getInt_110();
        Version version = object2;
        Object object2 = object;
        object = version;
        boolean bl = object2 instanceof Version;
        if (n != 0) return bl;
        if (!bl) return false;
        object2 = (Version)object2;
        int n2 = ((Version)object).intValue_1;
        int n3 = ((Version)object2).intValue_1;
        if (n != 0) return n2 != 0;
        if (n2 != n3) return 0 != 0;
        n2 = ((Version)object).intValue;
        n3 = ((Version)object2).intValue;
        if (n != 0) return n2 != 0;
        if (n2 != n3) return 0 != 0;
        n2 = ((Version)object).intValue_2;
        n3 = ((Version)object2).intValue_2;
        if (n != 0) return n2 != 0;
        if (n2 != n3) return 0 != 0;
        return (3 & 5) != 0;
    }

    public static void setIntArray_29(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_30() {
        return listOfInt;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(3561958563198445128L, 1664125618264486091L, MethodHandles.lookup().lookupClass()).calcLong_10(220105496295777L);
        long l = longValue ^ 0x4B5E4D6CEE32L;
        listOfObject = new Object[34];
        listOfString_2 = new String[34];
        Version.doVoid_1213();
        map = new HashMap(13);
        Version.setIntArray_29(null);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u009e\u00a4\u009d\"\u0084\u00d5\u008a\u0013\u00b7\u00a7r\u008dR\u00fb\u00cb\u0099\u0010\u0099\f^\u00f9\u008d\u007fS\u00ba\u00a6)^\u0090\u00a3\u000b\u0091V";
        int n2 = "\u009e\u00a4\u009d\"\u0084\u00d5\u008a\u0013\u00b7\u00a7r\u008dR\u00fb\u00cb\u0099\u0010\u0099\f^\u00f9\u008d\u007fS\u00ba\u00a6)^\u0090\u00a3\u000b\u0091V".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Version.calcString_1253(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[2];
        map_1 = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n6 = 0;
        String string2 = "\u00fd\u00f8\"\u00a4\u00cb\u00fc\u00e6P\u00be\u00ea\u00a5\u00ce\\\u00eb1Z";
        int n7 = "\u00fd\u00f8\"\u00a4\u00cb\u00fc\u00e6P\u00be\u00ea\u00a5\u00ce\\\u00eb1Z".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        Version.listOfString[0] = "#r\u00db\u00ba \u0099\u0095s";
        Version.listOfString[1] = "lr\u00f2\u00ceey\u00a7\u00c0";
        Version.listOfString_2[1] = "java/lang/Integer";
        Version.listOfString_2[2] = "java/lang/Character";
        Version.listOfString_2[10] = "java/lang/Boolean";
        Version.listOfString_2[13] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_587(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1253(byte[] byArray) {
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

    private static String calcString_1254(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xF66;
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
            Version.listOfString_1[n2] = Version.calcString_1253(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1525(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Version.calcString_1254(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1733(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1506(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6A46;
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
            Version.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1507(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Version.calcInt_1506(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1734(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1508(long l, long l2) {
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
            case 1 -> 19;
            case 2 -> 60;
            case 3 -> 61;
            case 4 -> 63;
            case 5 -> 10;
            case 6 -> 49;
            case 7 -> 44;
            case 8 -> 53;
            case 9 -> 56;
            case 10 -> 39;
            case 11 -> 38;
            case 12 -> 13;
            case 13 -> 20;
            case 14 -> 43;
            case 15 -> 47;
            case 16 -> 7;
            case 17 -> 31;
            case 18 -> 27;
            case 19 -> 46;
            case 20 -> 32;
            case 21 -> 9;
            case 22 -> 50;
            case 23 -> 54;
            case 24 -> 58;
            case 25 -> 25;
            case 26 -> 14;
            case 27 -> 2;
            case 28 -> 30;
            case 29 -> 8;
            case 30 -> 37;
            case 31 -> 62;
            case 32 -> 12;
            case 33 -> 51;
            case 34 -> 6;
            case 35 -> 36;
            case 36 -> 52;
            case 37 -> 21;
            case 38 -> 18;
            case 39 -> 45;
            case 40 -> 33;
            case 41 -> 42;
            case 42 -> 4;
            case 43 -> 41;
            case 44 -> 40;
            case 45 -> 23;
            case 46 -> 24;
            case 47 -> 11;
            case 48 -> 59;
            case 49 -> 16;
            case 50 -> 17;
            case 51 -> 48;
            case 52 -> 35;
            case 53 -> 5;
            case 54 -> 1;
            case 55 -> 15;
            case 56 -> 55;
            case 57 -> 22;
            case 58 -> 34;
            case 59 -> 57;
            case 60 -> 28;
            case 61 -> 3;
            case 62 -> 26;
            default -> 29;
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
        Version.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1213() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@,Q0%\u0003K#@\u007fX\u001bX$I6";
        objectArray[1] = Integer.TYPE;
        Version.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        Version.listOfString_2[2] = "java/lang/Character";
        objectArray[3] = "(\u0014:=B\u001c4\u000e8aX\b$\rsp_\u001b\"H(gY\u00054H\u000bvB\u001a.\t3";
        objectArray[4] = "z\u0007\nw&\u0017z\u0007\u001d+*\u0018`L\u001d5*\rg=Olz";
        objectArray[5] = "\u0003,\r2HZ\u001f6\u000fnRN\u000f5D\u007fU]\tp\u001fhSC\u001fp>uWJ\u001e";
        objectArray[6] = "\u0012xKw\u0015\\gX@x\u0004\u0013\u001a@S\u007f\rZr";
        objectArray[7] = "\r#6EMI\u0006,'\n*K\u0013''A\u0011";
        objectArray[8] = "p&.8Rdl<,dHp|?guLxz:=8Aavz<bI}lz&tJt| :8srm;%zBpm";
        objectArray[9] = "\u001f)\u001d\u0019\u007f,\u00033\u001fEe8\u00130TTa0\u00155\u000e\u0019l)\u0019u\u001cRl-\u0005)\u001f\u0019n6\u001d6\u001bYiw\u0011)\u001d\u0019H7\u00133\u001bYy\u000b\u0015=\u001fEh7\u0013>";
        objectArray[10] = Boolean.TYPE;
        Version.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "\u0007Z5U]V\fU$\u001a N\u001fR-S1O\u0004W'Q\u0001";
        objectArray[12] = "*o";
        objectArray[13] = Void.TYPE;
        Version.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "7&CjZ~<)R%;p7\"V\u007f";
        objectArray[15] = "\u0011SRkHWM\b\u0001\u0012\fF\u0012RG\u0012\u0010^\u001fJ\u0004{L\u0005L3\u0007}KF\u0018\u000eJ`\u000bTv";
        objectArray[16] = "@\u0011q]j&\u001cJ\"$>/N\u000bQXUv\u001dH|Ih0\u001d\u0001q$l>[\r\u007f\u001e/6\u001f\u0000\u0018";
        objectArray[17] = "ewi\u001e?g0e`\u001dTz=Tz\u001a5`5\u000fa\u0000=\u007fef=[n\u0006";
        objectArray[18] = "\u001b%KCHhN!\u000b\u000f+\u039f!#HGOl\u001ceH\u000eB";
        objectArray[19] = "Y\u007f&_@n\f{f\u0013#\u0398cy%[Gj^?%\u0012J";
        objectArray[20] = "/\u001a\u0003;;Qh\u001b\u001a5B\u0195\u0013\u001f\\=&[.Y\\t+6";
        objectArray[21] = "6&.Q:\u0002j}}(\u007f\u0006)\".Ch\"5\"GOe\u0002(y.\u0013>QQ!'A|T8}|\u0012\u0005\f1/>\u0017lPj|G";
        objectArray[22] = "k\u001cz|9K>\u000es\u007fRC,\u001cxd>*3\u0004|{mCo_/\u0002mR;\u001a~c8@2\u0019\u0015";
        objectArray[23] = "|f\u0000?u%)b@s\u0016%Fb\u0000sf=(iUddL}`Hrg\"v5_p\u0016";
        objectArray[24] = "\\\b\u0002\r^7\t\fBA=1\u000bK`LG?\u0000X;\u000f^g\u0014O\\\nL#\u001a7\\PT'Y^\u0000\u000b\u0007^";
        objectArray[25] = "Mq\u007f\r\u0001\u0002\u0011*,tZ\u0006L~j\u0014>R\u0010(r\u0019\u0003\u0014\u0010a\u007ft";
        objectArray[26] = "iY|m\u000e\u001d<]<!m\u023cS_\u007fi\t\u0019n\u0019\u007f \u0004";
        objectArray[27] = "O$rk>E\u001a6{hUM\b$ps9$If$q8\u0019\u000ffm|U\u001b\b3c~4N\u001a:`\u0015";
        objectArray[28] = "wA(FI\u000eu]/E9\u0010#W8Tx\u000e6-$YP\u0011uDx\u0002\u0003hs\u0017z]TU5\u00173P9";
        objectArray[29] = "\u0013x\bJv\u001aTy\u0011D\u000f\u047a/}WLk\u0010\u0012;W\u0005f}";
        objectArray[30] = "SV\u000b!\"y\u0006RKmA\u02b2iY_n0j\u001b\f_&:\u0010X\u000e\b&\"!\u0003\u0018T#A";
        objectArray[31] = "9\\\u0005A00lXE\rS2d\u0006D\u0015)4_\u0004<Fl`>\u0000U\u0013h rc\u0005Fj=n^CF#0\u0003";
        objectArray[32] = "!:u\u0006\u000b\u000ey~;\u0005vB\u001fbk\u0013\u000fQv>0@v\t\u007flrE\u001fU$?\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "y\u001aA@\"Iz\u0014IA\u001b\u001aGLP\u0018b\t.\u0010\u000bK\u001bQ'BINr\r|\u00110";
    }

    private static Class calcClass_1094(long l, long l2) {
        Class<?> clazz = null;
        int n = Version.calcInt_1508(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Version.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3282(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3283(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3284(long l, long l2) {
        int n = Version.calcInt_1508(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Version.calcClass_1094(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Version.calcClass_1094(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Version.calcField_3282(clazz3, string2, clazz2)) != null) {
                    Version.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Version.calcField_3283(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Version.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Version.calcClass_1094(988792607850526L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3282(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3283(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3284(long l, long l2) {
        int n = Version.calcInt_1508(l, l2);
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
                clazz3 = Version.calcClass_1094(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Version.calcClass_1094(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Version.calcMethod_3282(clazz, string, clazz2, n2, classArray2)) != null) {
                        Version.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Version.calcClass_1094(988792607850526L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Version.calcMethod_3283(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Version.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Version.calcClass_1094(988792607850526L, 0L);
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

    private static MethodHandle calcMethodHandle_1094(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == 'f' || c == '\u00a2' || c == '\u00eb') {
                field = Version.calcField_3284(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Version.calcMethod_3284(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1526(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Version.calcMethodHandle_1094(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1735(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Version.class, "calcObject_1525", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Version.class, "calcInt_1507", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Version.class, "calcObject_1526", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

