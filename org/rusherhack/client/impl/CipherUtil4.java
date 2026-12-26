/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.Util13;
import org.rusherhack.client.impl.VectorUtil;

public final class CipherUtil4
extends Util13 {
    @SerializedName(value="AuthMethod")
    private final String string;
    @SerializedName(value="RpsTicket")
    private final String string_1;
    @SerializedName(value="SiteName")
    private final String string_2;
    private static final long longValue = VectorUtil.calcUtil3_2(1563388832280065672L, 1764582992931117693L, MethodHandles.lookup().lookupClass()).calcLong_10(159170737271633L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static /* synthetic */ CallSite siteCS_851;
    private static /* synthetic */ CallSite siteCS_852;

    public CipherUtil4(String object) {
        long l = longValue ^ 0x44C621EA4058L;
        CipherUtil4 cipherUtil4 = object2;
        Object object2 = object;
        Object object3 = object = cipherUtil4;
        ((Util13)object)();
        ((CipherUtil4)object).string = CipherUtil4.plainSite_852(4612, 0x7D34116CA7B3E96AL ^ l);
        ((CipherUtil4)object3).string_2 = CipherUtil4.plainSite_851(14355, 0x4DB281E287E9437CL ^ l);
        ((CipherUtil4)object3).string_1 = object2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        map = new HashMap(13);
        long l = longValue ^ 0x23A48F7FAA6DL;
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
        String string = "\u00ab\u0095\u00df\u00f7\u00d5\u0095&\u001e\u00a2\u00a0<K\u00995\u0014\u00d6(\u00b4\"\u00e4d\u0005\"3\u00de\u00ac\u00fe\u0015\u00d2\u00a9\u0004j\u009b\u009e\u0019\u00808\u0003\u001f\u0014hq~\u00c1;\u0096\u00da\u00cd\u00eaW\u001b\u00c0\u0018\u00f7\u00d0\u0001\u00ca";
        int n2 = "\u00ab\u0095\u00df\u00f7\u00d5\u0095&\u001e\u00a2\u00a0<K\u00995\u0014\u00d6(\u00b4\"\u00e4d\u0005\"3\u00de\u00ac\u00fe\u0015\u00d2\u00a9\u0004j\u009b\u009e\u0019\u00808\u0003\u001f\u0014hq~\u00c1;\u0096\u00da\u00cd\u00eaW\u001b\u00c0\u0018\u00f7\u00d0\u0001\u00ca".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil4.calcString_258(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                CipherUtil4.listOfString[0] = "\u00ed\u00a5\u00bd\u008a8\u00fah\u00d4";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_258(byte[] byArray) {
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

    private static String calcString_259(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2AE6;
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
            CipherUtil4.listOfString_1[n2] = CipherUtil4.calcString_258(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_442(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil4.calcString_259(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_473(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_851(int n, long l) {
        CallSite callSite = siteCS_851;
        if (callSite == null) {
            callSite = siteCS_851 = CipherUtil4.calcCallSite_473(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_852(int n, long l) {
        CallSite callSite = siteCS_852;
        if (callSite == null) {
            callSite = siteCS_852 = CipherUtil4.calcCallSite_473(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil4.class, "calcObject_442", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

