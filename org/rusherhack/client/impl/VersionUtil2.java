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
import org.rusherhack.client.impl.CipherUtil4;
import org.rusherhack.client.impl.IBindableUtil;
import org.rusherhack.client.impl.Util7;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.Version;

public final class VersionUtil2
extends Util7 {
    private static final long longValue = VectorUtil.calcUtil3_2(-767677308944638030L, -953392525434849475L, MethodHandles.lookup().lookupClass()).calcLong_10(143992230020387L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static /* synthetic */ CallSite siteCS_1708;
    private static /* synthetic */ CallSite siteCS_1709;

    public VersionUtil2(String object) {
        long l = longValue ^ 0x79CBBFF290E0L;
        VersionUtil2 versionUtil2 = object2;
        Object object2 = object;
        object = versionUtil2;
        ((Util7)object)(NameFix.fix(Version.calcString_1252(VersionUtil2.plainSite_1708(14378, 0x93A9E59847FB21AL ^ l))), NameFix.fix(IBindableUtil.calcString_731(VersionUtil2.plainSite_1709(3048, 0x20EDCCB34C6B01D9L ^ l))), new CipherUtil4((String)object2));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        map = new HashMap(13);
        long l = longValue ^ 0x4D2145481C55L;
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
        String string = "\u00c0\u000e\u00b3$\u00eb#>\u00b2\u0089\u00f3z\u00e5\u001f|\u00a8\u00e40\u00f4\u00cb\u007fN\u00e3\u009046!e;\u00e4\u00c0\u00bb\u00d9\u00f0\\0\u00f8\u00bbu\u00fc\u0001\u00f2\u00bbM\u00f8{M\u00b9k\u000e0_j\u00e4\u00cf\u00cc\u0093sWp\u009f\u007f-`W\u00b7";
        int n2 = "\u00c0\u000e\u00b3$\u00eb#>\u00b2\u0089\u00f3z\u00e5\u001f|\u00a8\u00e40\u00f4\u00cb\u007fN\u00e3\u009046!e;\u00e4\u00c0\u00bb\u00d9\u00f0\\0\u00f8\u00bbu\u00fc\u0001\u00f2\u00bbM\u00f8{M\u00b9k\u000e0_j\u00e4\u00cf\u00cc\u0093sWp\u009f\u007f-`W\u00b7".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = VersionUtil2.calcString_543(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_543(byte[] byArray) {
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

    private static String calcString_544(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x76A;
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
            VersionUtil2.listOfString_1[n2] = VersionUtil2.calcString_543(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_752(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = VersionUtil2.calcString_544(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_845(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1708(int n, long l) {
        CallSite callSite = siteCS_1708;
        if (callSite == null) {
            callSite = siteCS_1708 = VersionUtil2.calcCallSite_845(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_1709(int n, long l) {
        CallSite callSite = siteCS_1709;
        if (callSite == null) {
            callSite = siteCS_1709 = VersionUtil2.calcCallSite_845(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VersionUtil2.class, "calcObject_752", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

