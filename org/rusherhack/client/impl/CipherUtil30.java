/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.impl.CipherUtil16;
import org.rusherhack.client.impl.IBindableUtil;
import org.rusherhack.client.impl.JsonObjectUtil;
import org.rusherhack.client.impl.Util7;
import org.rusherhack.client.impl.VectorUtil;

public final class CipherUtil30
extends Util7 {
    private static final long longValue = VectorUtil.calcUtil3_2(1523049015617446924L, 640818227359006284L, MethodHandles.lookup().lookupClass()).calcLong_10(279114570334436L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static /* synthetic */ CallSite siteCS_842;
    private static /* synthetic */ CallSite siteCS_843;

    public CipherUtil30(String object) {
        long l = longValue ^ 0x2EAAD24C9391L;
        CipherUtil30 cipherUtil30 = object2;
        Object object2 = object;
        object = cipherUtil30;
        ((Util7)object)(NameFix.fix(IBindableUtil.calcString_731(CipherUtil30.plainSite_842(16344, 0x75C72D0593BF00EFL ^ l))), NameFix.fix(JsonObjectUtil.calcString_705(CipherUtil30.plainSite_843(24685, 0x76C8D10FC31D5F5BL ^ l))), new CipherUtil16((String)object2));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        map = new HashMap(13);
        long l = longValue ^ 0x770C122EC262L;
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
        String string = "\u00f4\u00ff\u00db\u00b7\u00a8\u0080$Q\u00cb\u009e\u00ab\u00d7\tZ9 \u001ae\u00b0($f\u008c\u00f1G\u00b6\u00c1s\u00b5\f\u00adh\u00b06e\u00ce>?\u00fc\u00ee5P\u009dM\u00dd5\n>\u00d5\u008d,\u00aaU\u0099\u00e89\u0010f)k\u00c4\u00e6\u0087M}\u0019W\u00f9\u0097\u00a5E\u008d\u00d5";
        int n2 = "\u00f4\u00ff\u00db\u00b7\u00a8\u0080$Q\u00cb\u009e\u00ab\u00d7\tZ9 \u001ae\u00b0($f\u008c\u00f1G\u00b6\u00c1s\u00b5\f\u00adh\u00b06e\u00ce>?\u00fc\u00ee5P\u009dM\u00dd5\n>\u00d5\u008d,\u00aaU\u0099\u00e89\u0010f)k\u00c4\u00e6\u0087M}\u0019W\u00f9\u0097\u00a5E\u008d\u00d5".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil30.calcString_979(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_979(byte[] byArray) {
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

    private static String calcString_980(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x70E4;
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
            CipherUtil30.listOfString_1[n2] = CipherUtil30.calcString_979(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1214(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil30.calcString_980(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1384(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_842(int n, long l) {
        CallSite callSite = siteCS_842;
        if (callSite == null) {
            callSite = siteCS_842 = CipherUtil30.calcCallSite_1384(MethodHandles.lookup(), "t", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_843(int n, long l) {
        CallSite callSite = siteCS_843;
        if (callSite == null) {
            callSite = siteCS_843 = CipherUtil30.calcCallSite_1384(MethodHandles.lookup(), "t", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil30.class, "calcObject_1214", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

