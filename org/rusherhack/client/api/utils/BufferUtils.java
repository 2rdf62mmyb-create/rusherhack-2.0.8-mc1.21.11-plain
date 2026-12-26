/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class BufferUtils {
    public static final MemoryUtil.MemoryAllocator ALLOCATOR;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static ByteBuffer resize(ByteBuffer byteBuffer, int n) {
        long l;
        long l2 = longValue ^ 0x2CC70BCAB674L;
        String string = ItemUtils.getString();
        int n2 = n;
        ByteBuffer byteBuffer2 = byteBuffer;
        long l3 = l = ALLOCATOR.realloc(MemoryUtil.memAddress0((Buffer)byteBuffer2), (long)n2);
        if (string == null) {
            if (l3 == 0L) {
                long cfr_ignored_0 = 0x4E861C950F589BC4L ^ l2;
                long cfr_ignored_1 = 0x3094DA1DB8D71717L ^ l2;
                long cfr_ignored_2 = 0x4B07E80AFAAB5464L ^ l2;
                throw new OutOfMemoryError("Failed to resize buffer from " + byteBuffer2.capacity() + " bytes to " + n2 + " bytes");
            }
            l3 = l;
        }
        return MemoryUtil.memByteBuffer((long)l3, (int)n2);
    }

    public static ByteBuffer resourceToByteBuffer(ClassLoader object, String object2) {
        long l = longValue ^ 0x4B3078236693L;
        ClassLoader classLoader = object;
        object = object2;
        object2 = classLoader;
        return BufferUtils.inputStreamToByteBuffer(((ClassLoader)object2).getResourceAsStream((String)object));
    }

    public static ByteBuffer fileToByteBuffer(File file) {
        long l = longValue ^ 0x788B29BCC9F2L;
        return BufferUtils.inputStreamToByteBuffer(Files.newInputStream(file.toPath(), new OpenOption[5 >> 3]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ByteBuffer inputStreamToByteBuffer(InputStream closeable) {
        ByteBuffer byteBuffer;
        long l = longValue ^ 0xA539D5DC493L;
        Closeable inputStream = closeable;
        ByteBuffer byteBuffer2 = MemoryUtil.memAlloc((int)((int)longValue_1));
        closeable = Channels.newChannel((InputStream)inputStream);
        block3: while (true) {
            try {
                int n;
                do {
                    n = closeable.read(byteBuffer2);
                    if (n == -1) break block3;
                } while (n != 0);
            }
            catch (Throwable throwable) {
                Throwable throwable2;
                if (closeable != null) {
                    closeable.close();
                    throwable2 = throwable;
                    throw throwable2;
                }
                throwable2 = throwable;
                throw throwable2;
            }
            {
                ByteBuffer byteBuffer3 = byteBuffer2;
                byteBuffer2 = MemoryUtil.memRealloc((ByteBuffer)byteBuffer3, (int)(byteBuffer3.capacity() * 3 >> (2 ^ 3)));
                continue;
            }
            break;
        }
        if (closeable != null) {
            byteBuffer = byteBuffer2;
            closeable.close();
        } else {
            byteBuffer = byteBuffer2;
        }
        byteBuffer.put((byte)0);
        byteBuffer2.flip();
        return byteBuffer2;
    }

    public static ByteBuffer create(int n) {
        long l;
        long l2 = longValue ^ 0x52E55EF5662L;
        String string = ItemUtils.getString();
        long l3 = l = ALLOCATOR.malloc((long)n);
        if (string == null) {
            if (l3 == 0L) {
                long cfr_ignored_0 = 0x2FD0B12C1D79A3F2L ^ l2;
                long cfr_ignored_1 = 0x1228E7C31304B791L ^ l2;
                throw new OutOfMemoryError("Failed to allocate " + n + " bytes");
            }
            l3 = l;
        }
        return MemoryUtil.memByteBuffer((long)l3, (int)n);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    BufferUtils.longValue = VectorUtil.calcUtil3_2(-4380045534569640234L, 524045515100601709L, MethodHandles.lookup().lookupClass()).calcLong_10(66218645337926L);
                    var14 = BufferUtils.longValue ^ 98436259039038L;
                    BufferUtils.listOfObject = new Object[43];
                    BufferUtils.listOfString_2 = new String[43];
                    BufferUtils.doVoid_170();
                    BufferUtils.map = new HashMap<K, V>(13);
                    var5_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[5];
                    var10_4 = 0;
                    var9_5 = "c\u00acV\u0012\u0089g\u0088Y\u0097\u00c7\u00c5&o\u00e3\u00ca\u00cc\u0081\u00c3\u00ea\u009cx7\u00cd\u00cd4h-\u009d\u00c4>M\u00b2\u008f\u00e0\u00bdDO\u0094\u00c2\u00b08\u007f0J\u00c1KG\u0088\u00a5]QK\u00f1W\u0095\u0095W\u00db\u000f\u008b\u0007\u00a8\u00af\u00c9}\f\\3r\u00c3)\u00f2\u00cf\u0010\u00f0\u00cc\u00f3\u00f4zM\u00c6\u0007\u00f5\u00c1\u009d^\u00eb\u00f3N\u00ae\u009d\u00b4e0\u00f5\u00c2s\u0018|j\u001a\u00a1}\u0098\u00eb!n\u000e\u00e4\u00b5L\u008a8\u0089\u009f\u00b8\u0099\u0003\u00f8\u0013]\u0082";
                    var11_6 = "c\u00acV\u0012\u0089g\u0088Y\u0097\u00c7\u00c5&o\u00e3\u00ca\u00cc\u0081\u00c3\u00ea\u009cx7\u00cd\u00cd4h-\u009d\u00c4>M\u00b2\u008f\u00e0\u00bdDO\u0094\u00c2\u00b08\u007f0J\u00c1KG\u0088\u00a5]QK\u00f1W\u0095\u0095W\u00db\u000f\u008b\u0007\u00a8\u00af\u00c9}\f\\3r\u00c3)\u00f2\u00cf\u0010\u00f0\u00cc\u00f3\u00f4zM\u00c6\u0007\u00f5\u00c1\u009d^\u00eb\u00f3N\u00ae\u009d\u00b4e0\u00f5\u00c2s\u0018|j\u001a\u00a1}\u0098\u00eb!n\u000e\u00e4\u00b5L\u008a8\u0089\u009f\u00b8\u0099\u0003\u00f8\u0013]\u0082".length();
                    var8_7 = 40;
                    var7_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = BufferUtils.calcString_100(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00fe\u0014\u0012dk\u008c\u00b2\\A\u007fR2\u0090\u00aa\u0087F\u0010\u00c3y\u0083s\u00af\u008d\u00bfQ\u00ca\u00fcM9\u00d0\u00b8zs";
                        var11_6 = "\u00fe\u0014\u0012dk\u008c\u00b2\\A\u007fR2\u0090\u00aa\u0087F\u0010\u00c3y\u0083s\u00af\u008d\u00bfQ\u00ca\u00fcM9\u00d0\u00b8zs".length();
                        var8_7 = 16;
                        var7_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var7_8;
                            v4 = var9_5.substring(v6, v6 + var8_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = BufferUtils.calcString_100(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            BufferUtils.listOfString = var12_3;
            BufferUtils.listOfString_1 = new String[5];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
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
        var2_12 = -6862442268621467003L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        BufferUtils.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        BufferUtils.ALLOCATOR = MemoryUtil.getAllocator((boolean)(5 >> 3));
        BufferUtils.listOfString_2[1] = "java/lang/Boolean";
        BufferUtils.listOfString_2[9] = "java/lang/Integer";
        BufferUtils.listOfString_2[10] = "java/lang/Long";
        BufferUtils.listOfString_2[14] = "java/lang/Byte";
        BufferUtils.listOfString_2[16] = "java/lang/Void";
    }

    private static Throwable calcThrowable_5(Throwable throwable) {
        return throwable;
    }

    private static String calcString_100(byte[] byArray) {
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

    private static String calcString_101(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3874;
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
            BufferUtils.listOfString_1[n2] = BufferUtils.calcString_100(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_203(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BufferUtils.calcString_101(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_208(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_178(long l, long l2) {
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
            case 1 -> 53;
            case 2 -> 57;
            case 3 -> 58;
            case 4 -> 48;
            case 5 -> 0;
            case 6 -> 28;
            case 7 -> 34;
            case 8 -> 52;
            case 9 -> 43;
            case 10 -> 27;
            case 11 -> 56;
            case 12 -> 55;
            case 13 -> 21;
            case 14 -> 23;
            case 15 -> 30;
            case 16 -> 12;
            case 17 -> 49;
            case 18 -> 45;
            case 19 -> 33;
            case 20 -> 39;
            case 21 -> 22;
            case 22 -> 19;
            case 23 -> 18;
            case 24 -> 42;
            case 25 -> 37;
            case 26 -> 4;
            case 27 -> 5;
            case 28 -> 50;
            case 29 -> 13;
            case 30 -> 51;
            case 31 -> 59;
            case 32 -> 63;
            case 33 -> 7;
            case 34 -> 9;
            case 35 -> 6;
            case 36 -> 14;
            case 37 -> 61;
            case 38 -> 2;
            case 39 -> 60;
            case 40 -> 35;
            case 41 -> 10;
            case 42 -> 15;
            case 43 -> 36;
            case 44 -> 17;
            case 45 -> 26;
            case 46 -> 40;
            case 47 -> 11;
            case 48 -> 20;
            case 49 -> 46;
            case 50 -> 29;
            case 51 -> 8;
            case 52 -> 1;
            case 53 -> 25;
            case 54 -> 3;
            case 55 -> 38;
            case 56 -> 54;
            case 57 -> 47;
            case 58 -> 16;
            case 59 -> 32;
            case 60 -> 44;
            case 61 -> 31;
            case 62 -> 41;
            default -> 62;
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
        BufferUtils.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_170() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s`c%oAvuh%pOofaf-{y\u007fkyzch{h";
        objectArray[1] = Boolean.TYPE;
        BufferUtils.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "\nhYFTz\u000f}RFKt\u0016n[\u0005\u0016@\u0000wQ\u001aAX\u0011sRLuh\buL\u0011ya\tu]\tLb\u0017";
        objectArray[3] = "I4y\u000fN-U.{ST9E-0BP1C(j\u000f](OhkUU4Uh\\TZ>C4KUU4U";
        objectArray[4] = "@c\fE\u000e=E,3JP!^Q\u000eVE5G";
        objectArray[5] = "'\u0005c6\u001f\u001e$\u000b;\u0015H\u0004(&`1W\u0015?";
        objectArray[6] = "TG2\u001dGL_H#R*L_U70\u0006AZC6";
        objectArray[7] = "\u0006z\u001dX\u0002\n\ru\f\u0017\u007f\u0012\u001er\u0005^";
        objectArray[8] = "w\b_D>\u0013k\u0012]\u0018$\u0007{\u0011\u0016\t \u000f}\u0014LD-\u0016qTM\u001e%\nkTq\u001e)\u000bM\u000eQ\u0006?";
        objectArray[9] = Integer.TYPE;
        BufferUtils.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = Long.TYPE;
        BufferUtils.listOfString_2[10] = "java/lang/Long";
        objectArray[11] = ")\u0013\u000bY*7\"\u001c\u001a\u0016P31\u001d\nYf7&";
        objectArray[12] = "\"*\u0016.\u0002s!$N\rY{..\u0012";
        objectArray[13] = "S\u0014t\u0011Z?P\u001a,\u0013\u001c0W\u001bg\u001c\u0007\u007fk\u0010c\u0014\u00153U\u0010@\t\u00004z\u001dc\u001e\u001a4U";
        objectArray[14] = Byte.TYPE;
        BufferUtils.listOfString_2[14] = "java/lang/Byte";
        objectArray[15] = "\t\u001c\u000eIW+\n\u0012VK\u0011$\r\u0013\u001dD\nk \u0015\u0019F\u0017 \u000f\u000e";
        objectArray[16] = Void.TYPE;
        BufferUtils.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "Q'yJ;cThIByo";
        objectArray[18] = "\u0006A5\f\u00014\u0005Om\u000bF6\t\u000e\u0013\f[2";
        objectArray[19] = "Ex\u001c?N9FvD8\t;J7,7\f2\\";
        objectArray[20] = "-7O>]UX\u0015L0\u0005R\u001f\u0017@qdD\u0013\u0015j/_]\u0019\u0015\u001e";
        objectArray[21] = "\u001f~ZO\tL\u0014qK\u0000hB\u001fzOZ";
        objectArray[22] = "H7\u0016\u001f.{\u00004\u0016WH{\u00147\u0018gt9\u000be\u001aY#}\u0012/tY3<\u0002'\u0014X+e\u0019^";
        objectArray[23] = "6\f\\$*L1\u0005\u001a'RIf\u001a@.9,0@\u0014',WaN\u001bqR\u00131NJ7)B?A\u001cI";
        objectArray[24] = "M\u0010)xs4H\u00042~\u0003\u001439\t\\J\u00010'N.q%\u001a\u0005.)xc\u0019";
        objectArray[25] = "\u000b//KlH\\k6\u0001\u0002\u000eJk]A~G[.\"Lo\u0014O\u0017aHpMY)6\fi\u00077";
        objectArray[26] = "*hw`L\u0001/|lf<\tv}msg\u0014jhyj`\u000fZtlbv\u0015~k}u<S :\u007fp]\u0014ouz\u000f\u0000Pb>~1W\u0014{t\u0010";
        objectArray[27] = ",\u007fNJc)unVI\u001a\u04f7\u00118\u0012\u001e$1.xLMdP";
        objectArray[28] = "M#\u0016Lx\u007fFhU\u0002B}@\u0000\u0000@\"\u0001Ke\u0015Z-aC\"R\rB";
        objectArray[29] = "Q+4Q\u0002_\u0006o-\u001bl\n\u0004k/\u0001\r\u001d\u001c\u0013x\u0011Q\u001a\u0014sy\t\b\u0001m";
        objectArray[30] = "P\u0019aWY:N\u0010\u007f\t;2Q\b_\u000eC)@,b\u0012V=YwrUG2S\u0017z\u0012\u0000e<\u001a\u007f\t\u0007;S\f}T\u0001T\u0007G!\u0007D5@\bn\u0002;";
        objectArray[31] = "\u000f\u0018%1g\u0006\b\u0011c2\u001f\u001c[\u000398x\r6Uclq\u0018M\u0004mc'f\tTm2a\u001dXZbd\u001fY\bZ3\"d\b\u0006Ue\\";
        objectArray[32] = "q%\nJQTt1\u0011L!TKw\u0012A@R2u\u0007F\\=t7\tDNDv\"\u000eX!";
        objectArray[33] = "T yhF)Xs5VE/T\u0006-2G)1q2k[;Qp*2@B\rw;mN|Z3\"' ";
        objectArray[34] = "t\u000b\t>\u0005S-U\r5gN%\u0019()\u001cF5\u001f\u0019).Z\u0013\u0019\b)\u000eDHXHzY@w\u0018\u0016)\u0019!sUM+\u0018@4\u001a\u0002.g";
        objectArray[35] = "L\u0016}/\t\nK\u0019~bh\rH\u0017\u000b~\u0001\rC\u0005$\u001eS[\u001a\u0007?\u007f\u0014\u0014U\u0002@/\u0001\t]\u000e:g\u0002\t\u0015h";
        objectArray[36] = "?OWA\"\u0019h\u000bN\u000bLIg\u0016]zp\u001fqLKD'[h\u0006%";
        objectArray[37] = "(R!^_*$\u0001m`\\,(w`\u001cT\u000b0S\u007f\rCAr\u0003!\u000eG:#\r.X9\u007f6\u0000j\u0019Y~.Yq`\u0005y?\u0006\u007f^R=&L\u0011";
        objectArray[38] = "ub\n\u0013\u0013\u0016ww\r\u000f|\u0006&q5\u000f\u0004\u00170p\u0015\t\u0011\u0003J\"\u0011\u0016\u001d\u00003 \u0004\u0011\u0001o e\u0010IG_ua\n\u0002|";
        objectArray[39] = ".\u007f)\u0010/2\",e.,4.JtG-=,{\u0019\u0012q+p~'E52:\u0010'Ut\"2p&M-9K,!\\r7u{eE8Y";
        objectArray[40] = "NvY\tyeB%\u00157pcWP\rSxeBe\u000eM\u001f|P!\fI&oP)i\u000emvFa\t\td0E\u0019";
        objectArray[41] = "4PX&\u0013_8\u0003\u0014\u0018\u0010Y4v\u0004t\u000fY*DP\u0018EM+[V \u001cK7Th'K\u0004?A\u0013vE\u000bi?";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "\b\u0004%\u0013vn@\u0007%[\u0010\u007f]\n<\u0006\u0010~A\u0013|P +E\t7k";
    }

    private static Class calcClass_170(long l, long l2) {
        Class<?> clazz = null;
        int n = BufferUtils.calcInt_178(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BufferUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_510(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_511(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_512(long l, long l2) {
        int n = BufferUtils.calcInt_178(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BufferUtils.calcClass_170(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BufferUtils.calcClass_170(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BufferUtils.calcField_510(clazz3, string2, clazz2)) != null) {
                    BufferUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BufferUtils.calcField_511(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BufferUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BufferUtils.calcClass_170(1534998883523117L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_510(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_511(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_512(long l, long l2) {
        int n = BufferUtils.calcInt_178(l, l2);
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
                clazz3 = BufferUtils.calcClass_170(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BufferUtils.calcClass_170(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BufferUtils.calcMethod_510(clazz, string, clazz2, n2, classArray2)) != null) {
                        BufferUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BufferUtils.calcClass_170(1534998883523117L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BufferUtils.calcMethod_511(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BufferUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BufferUtils.calcClass_170(1534998883523117L, 0L);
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

    private static MethodHandle calcMethodHandle_170(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'K' || c == 'D' || c == 'd' || c == '\u00e4') {
                field = BufferUtils.calcField_512(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BufferUtils.calcMethod_512(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_204(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BufferUtils.calcMethodHandle_170(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_209(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BufferUtils.class, "calcObject_203", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BufferUtils.class, "calcObject_204", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

