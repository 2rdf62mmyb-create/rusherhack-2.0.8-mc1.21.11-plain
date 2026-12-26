/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging.output;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.local.LocalAccess;

public class FileOutput
implements ILog {
    public static final SimpleDateFormat DATE_FORMAT;
    private File file;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public FileOutput(Path object) {
        long l = longValue ^ 0x6CF9F69AC906L;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        object();
        ((FileOutput)object).file = null;
        super.setPath((Path)object2);
    }

    @Override
    public void debug(String object) {
        long l = longValue ^ 0x17D3FABEEB7CL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        long cfr_ignored_0 = 0x45B95479F6911C9L ^ l;
        super.doString_6("DEBUG", (String)object2);
    }

    @Override
    public void error(String object) {
        long l = longValue ^ 0x34BBC8AE355EL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        long cfr_ignored_0 = 0x3F80223E16B1756EL ^ l;
        super.doString_6("ERROR", (String)object2);
    }

    private void doString_6(String object, String object2) {
        Object object3;
        long l;
        block13: {
            Object object4;
            block14: {
                String string;
                block12: {
                    block11: {
                        Object object5;
                        block10: {
                            File file;
                            block9: {
                                l = longValue ^ 0x62418B77FE29L;
                                string = FileOutput.getString();
                                FileOutput fileOutput = object3;
                                object3 = object;
                                object = fileOutput;
                                file = ((FileOutput)object).file;
                                if (string != null) break block9;
                                if (file == null) {
                                    return;
                                }
                                object5 = object;
                                if (string != null) break block10;
                                file = ((FileOutput)object5).file;
                            }
                            if (file.exists()) break block11;
                            object5 = object;
                        }
                        super.setPath(((FileOutput)object5).file.getParentFile().toPath());
                    }
                    object4 = object3;
                    if (string != null) break block12;
                    if (object4 == null) break block13;
                    object4 = object3;
                }
                if (string != null) break block14;
                if (((String)object4).isEmpty()) break block13;
                long cfr_ignored_0 = 0x118B0A0BB712CFBAL ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 & 4] = object3;
                objectArray[3 >> 1] = object2;
                object4 = String.format("[%s] %s", objectArray);
            }
            object2 = object4;
        }
        object3 = Date.from(Instant.now());
        long cfr_ignored_1 = 0x4F7BF8ED6527EBABL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = ((FileOutput)object).getTimestampFormat().format((Date)object3);
        objectArray[2 ^ 3] = object2;
        object2 = String.format("[%s] %s", objectArray);
        try {
            IOUtils.writeStringToFile(((FileOutput)object).file, (String)object2, (3 & 5) != 0, 3 >> 2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public SimpleDateFormat getTimestampFormat() {
        long l = longValue ^ 0x4463B56D230CL;
        return DATE_FORMAT;
    }

    @Override
    public void info(String object) {
        long l = longValue ^ 0x5146B72415DEL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        long cfr_ignored_0 = 0x6D7B661DC718707CL ^ l;
        super.doString_6("INFO", (String)object2);
    }

    public FileOutput(File object) {
        long l = longValue ^ 0x66437E22ECCEL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        Object object3 = object = fileOutput;
        object();
        ((FileOutput)object3).file = null;
        ((FileOutput)object3).file = object2;
        String string = FileOutput.getString();
        if (string != null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @Override
    public void warn(String object) {
        block0: {
            long l = longValue ^ 0x698D11575D1L;
            FileOutput fileOutput = object2;
            Object object2 = object;
            object = fileOutput;
            String string = FileOutput.getString();
            long cfr_ignored_0 = 0x4ACD91CAEEE608F1L ^ l;
            super.doString_6("WARN", (String)object2);
            String string2 = string;
            if (!Setting.isEnabled_2549()) break block0;
            FileOutput.setString("iWsM7");
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    FileOutput.longValue = VectorUtil.calcUtil3_2(-6249645979407757950L, 6498023657364168764L, MethodHandles.lookup().lookupClass()).calcLong_10(47951901852066L);
                    var14 = FileOutput.longValue ^ 7829349409488L;
                    FileOutput.listOfObject = new Object[55];
                    FileOutput.listOfString_2 = new String[55];
                    FileOutput.doVoid_1184();
                    FileOutput.map = new HashMap<K, V>(13);
                    FileOutput.setString(null);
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
                    var12_3 = new String[12];
                    var10_4 = 0;
                    var9_5 = "x\u0003-\u0086\u00d7I\u0099\u00b1]\u000f\u00d3\u00f7\u00b3\u00b1\u000b-2\u001eM\u00fd\u00dc\u00d1\u00cb\u00d1\u0010-} \u00ae\b\u0003\u00d8Z\u0097N\u0092xc\u009fp\u0000\u0010\u00d3d\u00c0\u0019\u009aW\u0012\u00f3(\u00fc\u00dd\u0089\u0080N\u00a9\u00b6\u0010)pHy\u0082b\u00a0+\u00f9\u0018\u008f\u00c2\u00a4\u0013\u0094\u00c4\u0010\u00bbG\u00b4NJx\u008c\u0083\u00e9\u00fdg\u0087r$\u00b8\u00c0\u0010\u0004\u0000\u0007\u00a7\u00e6Q\u00c2m\u00dc\u008b\u0099k\u0000\u00cf9\u0007\u0018\u00f9T\u0019\u0005qZ\u00b1\u00de'u\u00c4C\u009b\u001d\u0000H\u00d6\u00cc\u0099o\u0017\u00bf\u0093\u008d\u0010x7\u0085\u0084\u00aaN\u00a6y\u00fd\u0087ekw\u00aa\u00e88(\u0090*b\u009b{_W+\u00e8\u00c6U\u00ce\u00f9-Z\u00c1ULp\u0097\u00bf{\u00b0\u00ee\u00d26\u00f3\u00d0\u00d0\u00bc*E\u009f<\u00ef]?\u0012Wd\u0010q\u00b4\u0082S\u00dc\u00d0N+\u00e6X-)\u00a6\u00eb\u0004@";
                    var11_6 = "x\u0003-\u0086\u00d7I\u0099\u00b1]\u000f\u00d3\u00f7\u00b3\u00b1\u000b-2\u001eM\u00fd\u00dc\u00d1\u00cb\u00d1\u0010-} \u00ae\b\u0003\u00d8Z\u0097N\u0092xc\u009fp\u0000\u0010\u00d3d\u00c0\u0019\u009aW\u0012\u00f3(\u00fc\u00dd\u0089\u0080N\u00a9\u00b6\u0010)pHy\u0082b\u00a0+\u00f9\u0018\u008f\u00c2\u00a4\u0013\u0094\u00c4\u0010\u00bbG\u00b4NJx\u008c\u0083\u00e9\u00fdg\u0087r$\u00b8\u00c0\u0010\u0004\u0000\u0007\u00a7\u00e6Q\u00c2m\u00dc\u008b\u0099k\u0000\u00cf9\u0007\u0018\u00f9T\u0019\u0005qZ\u00b1\u00de'u\u00c4C\u009b\u001d\u0000H\u00d6\u00cc\u0099o\u0017\u00bf\u0093\u008d\u0010x7\u0085\u0084\u00aaN\u00a6y\u00fd\u0087ekw\u00aa\u00e88(\u0090*b\u009b{_W+\u00e8\u00c6U\u00ce\u00f9-Z\u00c1ULp\u0097\u00bf{\u00b0\u00ee\u00d26\u00f3\u00d0\u00d0\u00bc*E\u009f<\u00ef]?\u0012Wd\u0010q\u00b4\u0082S\u00dc\u00d0N+\u00e6X-)\u00a6\u00eb\u0004@".length();
                    var8_7 = 24;
                    var7_8 = -1;
lbl24:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl29:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = FileOutput.calcString_1220(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "/:k~\u00fd.\u001c*\u00a6^VF\u00fa\u0093\u00d7\u008b\u0010\u00bcC\u00b0\u0089\u00c9\u0085\u009b\u0099;\u0000\u0086\u0087b\u0099Q\u00e4";
                        var11_6 = "/:k~\u00fd.\u001c*\u00a6^VF\u00fa\u0093\u00d7\u008b\u0010\u00bcC\u00b0\u0089\u00c9\u0085\u009b\u0099;\u0000\u0086\u0087b\u0099Q\u00e4".length();
                        var8_7 = 16;
                        var7_8 = -1;
lbl38:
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
lbl43:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = FileOutput.calcString_1220(var13_9).intern();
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
lbl55:
                    // 1 sources

                    ** continue;
                }
            }
            FileOutput.listOfString = var12_3;
            FileOutput.listOfString_1 = new String[12];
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
lbl69:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 931275121654256357L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        FileOutput.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        1877245809561202547L ^ var14;
        FileOutput.DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        FileOutput.listOfString[1] = "\u00a1{6\u00cfta\u00fb\u00f1";
        FileOutput.listOfString[2] = "\u0094z\u00c2\u00dc\u00aed\t\u0092";
        FileOutput.listOfString[5] = "<J\u00cf5c\u00e6gQ";
        FileOutput.listOfString[6] = "\u00d2so\u00d6a\u0087f'O\u00e8|0MK\u00eb\u00e6";
        FileOutput.listOfString[7] = "\u00ad\u00e1-\u00807e\u0097a";
        FileOutput.listOfString[11] = "\u00bc\u00b8\u00f8t\u00bf\tA\u00e8";
        FileOutput.listOfString_2[3] = "java/lang/Boolean";
        FileOutput.listOfString_2[7] = "java/lang/Void";
        FileOutput.listOfString_2[16] = "java/lang/Long";
    }

    private void setPath(Path comparable) {
        long l = longValue ^ 0x646CCA9195D1L;
        FileOutput fileOutput = file;
        if (comparable != null && (((File)(comparable = comparable.toFile())).exists() || ((File)comparable).mkdirs())) {
            Object object;
            Object object2;
            long cfr_ignored_0 = 0x35EE71D5EB3F8E0BL ^ l;
            long cfr_ignored_1 = 0x4E3F01C2BA38FC91L ^ l;
            File file = new File((File)comparable, "latest.log");
            if (file.exists()) {
                long cfr_ignored_2 = 0x4505D87024D69D08L ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[3 ^ 3] = file.lastModified();
                object2 = String.format("%s.log", objectArray);
                object = new File((File)comparable, (String)object2);
                if (file.renameTo((File)object) && IOUtils.createFile(file)) {
                    fileOutput.file = file;
                }
            } else if (IOUtils.createFile(file)) {
                fileOutput.file = file;
            }
            long cfr_ignored_3 = 0x2B10993DFF3DE0DEL ^ l;
            object2 = new File((File)comparable, "archive");
            if (((File)object2).exists() || ((File)object2).mkdirs()) {
                int n;
                object = ((File)comparable).listFiles();
                int n2 = ((File[])object).length;
                int n3 = n = 2 & 5;
                while (n3 < n2) {
                    File file2 = object[n];
                    long l2 = System.currentTimeMillis() - file2.lastModified();
                    long cfr_ignored_4 = 0x3383B3053E9D0A1AL ^ l;
                    if (file2.getName().endsWith(".log") && l2 > TimeUnit.DAYS.toMillis(longValue_1)) {
                        file2.renameTo(new File((File)object2, file2.getName()));
                    }
                    n3 = ++n;
                }
            }
        }
    }

    public static void setString(String string) {
        FileOutput.string = string;
    }

    public static String getString() {
        return string;
    }

    private static Exception calcException_17(Exception exception) {
        return exception;
    }

    private static String calcString_1220(byte[] byArray) {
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

    private static String calcString_1221(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7F45;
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
            FileOutput.listOfString_1[n2] = FileOutput.calcString_1220(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1490(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FileOutput.calcString_1221(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1696(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1475(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 14;
            case 2 -> 28;
            case 3 -> 31;
            case 4 -> 0;
            case 5 -> 58;
            case 6 -> 6;
            case 7 -> 34;
            case 8 -> 7;
            case 9 -> 53;
            case 10 -> 39;
            case 11 -> 10;
            case 12 -> 36;
            case 13 -> 26;
            case 14 -> 54;
            case 15 -> 30;
            case 16 -> 17;
            case 17 -> 40;
            case 18 -> 29;
            case 19 -> 35;
            case 20 -> 56;
            case 21 -> 63;
            case 22 -> 24;
            case 23 -> 59;
            case 24 -> 37;
            case 25 -> 15;
            case 26 -> 46;
            case 27 -> 9;
            case 28 -> 51;
            case 29 -> 12;
            case 30 -> 44;
            case 31 -> 62;
            case 32 -> 23;
            case 33 -> 42;
            case 34 -> 19;
            case 35 -> 33;
            case 36 -> 27;
            case 37 -> 47;
            case 38 -> 13;
            case 39 -> 4;
            case 40 -> 18;
            case 41 -> 8;
            case 42 -> 52;
            case 43 -> 21;
            case 44 -> 5;
            case 45 -> 49;
            case 46 -> 11;
            case 47 -> 60;
            case 48 -> 20;
            case 49 -> 45;
            case 50 -> 38;
            case 51 -> 22;
            case 52 -> 50;
            case 53 -> 55;
            case 54 -> 16;
            case 55 -> 57;
            case 56 -> 43;
            case 57 -> 32;
            case 58 -> 1;
            case 59 -> 25;
            case 60 -> 61;
            case 61 -> 48;
            case 62 -> 3;
            default -> 2;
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
        FileOutput.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1184() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "23\u0010\u0005 \u0014.)\u0012Y:\u0000>*YH=\u00138o\u001bD5\u00064/\u0010\u0005=\u0014)1\u0002_|'4-\u0012d'\u0015-4\u0003";
        objectArray[1] = "J&1tC\u0004E?3;>\u0019M7+p)\u0011T\"\u0001z\u001f\u001dA3";
        objectArray[2] = "bUb\u001d\u0007B~O`A\u001dVnL+P\u001aEh\tvV\u0001CdIb\u001d&RySl]\u0012";
        objectArray[3] = Boolean.TYPE;
        FileOutput.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "N} \n1\u0002Er1EL\u001aVu8\f";
        objectArray[5] = "g\u000fy 4lb@I(v`";
        objectArray[6] = "oB.,U\u0012dM?c>\u0006fF(9\u0012\u0011k";
        objectArray[7] = Void.TYPE;
        FileOutput.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "t+\u001c>\u0005\u0004h1\u001eb\u001f\u0010x2Us\u001b\u0018~7\u000f>\u001e\u001ck5Ub\u0012\u001f\u007f<\t>\u021a";
        objectArray[9] = "\u0018STm\u0000V\u001b]\fjGT\u0017\u001crmZP";
        objectArray[10] = "\u0014}`J\u0000'\bgb\u0016\u001a3\u0018d)\u0007\u001d \u001e!i\u000b\u0006;\u001dfd\u0005\u0006;\u0014a)\u0010\u000b\"\u001e!I\u000b\u0006;\u001dfd\u0005\u0006;\u0014a";
        objectArray[11] = "pi\u0010We6se\u0003\u0018\u0002,i|\u0007X?";
        objectArray[12] = "K6\u001cHo\u0003W,\u001e\u0014u\u0017G/U\u0005r\u0004Aj\u000e\u0012t\u001aWj2)H\u0002M(\b";
        objectArray[13] = "2OC\u0016\u0016T,GYY|@,K";
        objectArray[14] = "=\u00033n2\u000fH#8a#@)-3j'\u001a]";
        objectArray[15] = "c\u0003&\"\bLh\f7muYz\u00165.";
        objectArray[16] = Long.TYPE;
        FileOutput.listOfString_2[16] = "java/lang/Long";
        objectArray[17] = "|c\u001bW:\u0000bk\u0001\u0018w\u001axa\u0018Df\u0010xvCb}\u0018sW\u0003_`";
        objectArray[18] = ".j(+\u001f\u0010[O-d/\u0018\u0019Cy";
        objectArray[19] = "`Fq@#EkI`\u000fAFd@";
        objectArray[20] = "\r;\u001dvUp\u00064\f94~\r?\bc";
        objectArray[21] = "E\u0018#\u0017s\u001c\u0003\u0004{C\u0012\u001a\u001d\u0005\u007f\\i\u007fD\f!\u0017b\u0016E\b.H\u0012";
        objectArray[22] = "+\u0007v)6g(A{Q\u0094\u0006tM(,jt*Vb-P";
        objectArray[23] = "(^yAN>nB!\u0015/2~S\u0002\u0019J0\u0013\u00154ARgaK/\u000bS]";
        objectArray[24] = "ZmgZ#w\u001cq?\u000eBp\bg&.%x\u0000r;\u0006.\u0014\u000bx?RzqPp7PB";
        objectArray[25] = "A\u0011\u001d ;?BW\u0010X\u0423^\u001aV\u001b#&%\u001a\u0011\u0018?]c\u001c\u001a\u000f(9oC\u0010\u0000X";
        objectArray[26] = "MR\u0013xw\rM\u0015\u0010d\f\n\u0014a\u001bgavH^G2m\u0015\u000eB\u001ff\f";
        objectArray[27] = "Wv;G(9\u0018q5@\u0011#\u000fuY\u0000m'\u00103%Oj)\u0017\n";
        objectArray[28] = "fA 5&m8Zj4\u001cr:]j\u0017}c<1+8-bfCu#gc\\\u000btw-o5\npxr\u001f";
        objectArray[29] = "6.\u001a+/\u00195h\u0017S xou\u001bi6C5+O4ID2zO,r\u001el.\u0012S";
        objectArray[30] = "2\u0003\\u`y1EQ\r\u027b\u0018mI\u0002p<j3RHq\u0006\"'\bN7t|<BO\r; fDCi7\u007flK3";
        objectArray[31] = "\u0011(\f\u000eu\u001b\u0010<Ccj\f\u001b2T\u001f\u0004Z\u000f'F\u001cc\b\u001ffGc>\u001bP*\u0007\u0011`\u0000\u001a+=";
        objectArray[32] = "\u0006\u0014KW\u001e]\u0005RF/4u?csa?f&gx/\bCRCU_\tW\u001d";
        objectArray[33] = "\u0002\u0010\t\rHFT\u0001V\u00073G\u000e8\u000f\u0003WZ\u0012}\u0004\u0003V\u0002Q\u0018_\u000b^\u0000i\u0017\n\u0002\n\u0003\fL\u0002\n\b;";
        objectArray[34] = "K]\u0007\u001e\u0011\u0010\rA_Jp\u0017\u0011WFa\u0011\u0017\u001dW:D\u0011\u0003\u001fSKEK\nK,";
        objectArray[35] = "X}POu+\u0004a\u001f\u001dI\u01f5a6EIxa\b7AF'\u0011\\4\u0011\u000b9uPk\u001b\u0004I";
        objectArray[36] = "_\u0019z%9a\u0019\u0005\"qXm\t\u0014\u001f}\"o\u0002\u0014\tu<odS6)ic\u0007\u0015*q=\u0002";
        objectArray[37] = "H\u0013Iu&(DQ\u0010lX,\u0002\fAs5\t\u0019\u0005E\u000fc6EPIl%*\u001d\u0004(5=xI\u0011A49w\u0016a";
        objectArray[38] = "N+j.trMmgV}~WMd3\u007fhWx`.\\tQtl*\u0012cT h'bb@o\u0005";
        objectArray[39] = "nb]\f\u000fn8s\u0002\u0006t_L^af\u001f~beA\u001bIo=o";
        objectArray[40] = "&$K\n\u0016M%bFr\u0396,yn\u0015\u000fJ^'u_\u000ep\u0011{/Y\u0002\u0014\u001d$%Vr";
        objectArray[41] = "[pZs\u000f^\u0007l\u0015!3\u0565b;Ou\u0002\u0014\u000b:Kz]d";
        objectArray[42] = "k\u000b\u0005\u0014\u0017\f2\b\u0014\u0006+\u0212VW\u001eGV\r$\t\u0005\rW7l\u001d_\u000b\u0011E2\u0006\u0015\n+";
        objectArray[43] = "^O\naa}\u0004\u0011^<\u001e>\u0018O\u0002'E:\u000bE\u0007\u0007d/\tCdf&w\u001f^\u0000jy}\u0010.";
        objectArray[44] = "x5\u0013\u0014\f\u001b|7\r\u00145\rl1\u0010HS\u001aM*\u000fHp\u0007u/\u000b^5\fu.S\u001dPW}&Q%";
        objectArray[45] = "\u0018f|O-e^z$\u001bLzDO(\u0002,\u0006\u001dj(\u00057}\u001d-+\u0019L";
        objectArray[46] = "4b[\u0007pBr~\u0003S\u0011L\u007fr\u001dJj!5vY\u0007aH4rVX\u0011";
        objectArray[47] = ";\u0012:\u001d\u001e18T7e\u0481PeYhT\u00193#E0\u0000";
        objectArray[48] = "\u0018\\YXz\b^@\u0001\f\u001b\u0011NK\r\fv7D-_\u0018&ZBN\u0019\u0004~\u000e#\u0017\u0001V*\u001bJ\u0016\u0005Yuk";
        objectArray[49] = "\u001eA}\u001d`u\u0012\u0003$\u0004\u001eeTR`\nEfTRz\bB}`Rx\n\u001e!_\u000e-\u0006}gCVyg$j\u001fN&\u0015zqUO\u001c]{%\u001fCu\\\u007f*@3&\u0002!+^Z'\u0006.t.\u000e$VcjJ\u0002{\\l\u001a";
        objectArray[50] = "kpy~|l5k3\u007fF\u007f*M-{:oQ:-<wn8;)3(\u001e";
        objectArray[51] = "y>F,2\u0017v;J%PPF`Vm-F4>M',||*\u0017!j\u000e\"1] P";
        objectArray[52] = "ja+LpZ4zaMJF7k\u007fX6(ja+LpZ4zaMJA;\u007f$[{\u00194+j1pXal C.C+m\u001a";
        objectArray[53] = "\t7\u0007\u0006*%\u0019~\u0005T\u0015=\fb\u001cSR-el\u0005[,{\u00007\rS.C\t7\u0007\u0006*%\u0019~\u0005T\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "\nv\u0015@JtXfTA5}A\u007f\u0000;\noY`\\GEhWge\n[c@g\u0002XK\"A\u0018";
    }

    private static Class calcClass_1065(long l, long l2) {
        Class<?> clazz = null;
        int n = FileOutput.calcInt_1475(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FileOutput.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3195(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3196(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3197(long l, long l2) {
        int n = FileOutput.calcInt_1475(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = FileOutput.calcClass_1065(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileOutput.calcClass_1065(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileOutput.calcField_3195(clazz3, string2, clazz2)) != null) {
                    FileOutput.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileOutput.calcField_3196(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileOutput.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileOutput.calcClass_1065(1469948332562642L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3195(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3196(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3197(long l, long l2) {
        int n = FileOutput.calcInt_1475(l, l2);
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
                clazz3 = FileOutput.calcClass_1065(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileOutput.calcClass_1065(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileOutput.calcMethod_3195(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileOutput.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileOutput.calcClass_1065(1469948332562642L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileOutput.calcMethod_3196(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileOutput.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileOutput.calcClass_1065(1469948332562642L, 0L);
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

    private static MethodHandle calcMethodHandle_1065(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'u' || c == 'h' || c == 'w') {
                field = FileOutput.calcField_3197(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FileOutput.calcMethod_3197(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1491(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FileOutput.calcMethodHandle_1065(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1697(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FileOutput.class, "calcObject_1490", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FileOutput.class, "calcObject_1491", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

