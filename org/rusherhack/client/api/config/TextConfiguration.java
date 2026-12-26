/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.local.LocalAccess;

public final class TextConfiguration
extends Configuration {
    private boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public TextConfiguration allowNewLines() {
        long l = longValue ^ 0x43581200FF52L;
        int n = 4 ^ 5;
        TextConfiguration textConfiguration = this;
        textConfiguration.boolValue = n;
        return textConfiguration;
    }

    @Override
    public void write(ISerializable<?> textSerializable) {
        block11: {
            File file;
            File file2;
            TextSerializable textSerializable2;
            TextConfiguration textConfiguration;
            String[] stringArray;
            long l;
            block10: {
                l = longValue ^ 0x79C1C6036D6FL;
                stringArray = ElementHandlerBase.getStringArray_3();
                textConfiguration = fileWriter;
                textSerializable2 = textSerializable;
                if (stringArray != null) break block10;
                if (!(textSerializable2 instanceof TextSerializable)) break block11;
                textSerializable2 = textSerializable;
            }
            textSerializable = textSerializable2;
            File file3 = file2 = textConfiguration.getFile();
            if (stringArray == null) {
                if (!file3.exists()) {
                    file2.getParentFile().mkdirs();
                }
                file3 = file = textConfiguration.createTempFile();
            }
            if (file3 == null) {
                TextConfiguration textConfiguration2 = textConfiguration;
                long cfr_ignored_0 = 0x74B2B0C3735EC77EL ^ l;
                ((Configuration)textConfiguration2).logger.error("Could not create temp file for " + file2.getName());
                return;
            }
            try {
                FileWriter fileWriter = new FileWriter(file, 3 >> 2);
                fileWriter.write((String)textSerializable.serialize());
                fileWriter.flush();
                fileWriter.close();
            }
            catch (Exception exception) {
                TextConfiguration textConfiguration3 = textConfiguration;
                long cfr_ignored_1 = 0x6546860C80D1F4B7L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 ^ 3] = file2.getName();
                objectArray[4 ^ 5] = exception;
                ((Configuration)textConfiguration3).logger.error("Failed to write temp config file: {0}", objectArray);
                return;
            }
            try {
                try {
                    CopyOption[] copyOptionArray = new CopyOption[2];
                    copyOptionArray[3 & 4] = StandardCopyOption.ATOMIC_MOVE;
                    copyOptionArray[4 ^ 5] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(file.toPath(), file2.toPath(), copyOptionArray);
                }
                catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                    CopyOption[] copyOptionArray = new CopyOption[5 >> 2];
                    copyOptionArray[3 >> 2] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(file.toPath(), file2.toPath(), copyOptionArray);
                }
            }
            catch (Exception exception) {
                TextConfiguration textConfiguration4 = textConfiguration;
                long cfr_ignored_2 = 0x1FDF4A9AA90DEE87L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 & 4] = file2.getName();
                objectArray[4 ^ 5] = exception;
                ((Configuration)textConfiguration4).logger.error("Failed to write config file: {0}", objectArray);
            }
            file.delete();
        }
    }

    public TextConfiguration(String string, File object) {
        long l = longValue ^ 0x42D0A15E764DL;
        TextConfiguration textConfiguration = object2;
        Object object2 = object;
        Object object3 = object = textConfiguration;
        ((Configuration)object3)(string, (File)object2);
        int n = 5 >> 3;
        Object object4 = object3;
        ((TextConfiguration)object4).boolValue = n;
    }

    public static TextConfiguration createConfiguration(String string) {
        long l = longValue ^ 0x361EDE8838EBL;
        long cfr_ignored_0 = 0x60E985B2D398F6FEL ^ l;
        return new TextConfiguration(string, new File(Configuration.CONFIG_DIRECTORY.toFile(), string + ".txt"));
    }

    public TextConfiguration(File object) {
        long l = longValue ^ 0x60C0AD643E5EL;
        TextConfiguration textConfiguration = object2;
        Object object2 = object;
        Object object3 = object = textConfiguration;
        ((Configuration)object3)((File)object2);
        int n = 5 >> 3;
        Object object4 = object3;
        ((TextConfiguration)object4).boolValue = n;
    }

    @Override
    public void read(ISerializable<?> object) {
        block10: {
            Object object2;
            Object object3;
            long l;
            block9: {
                l = longValue ^ 0x6B960FEB99E4L;
                String[] stringArray = ElementHandlerBase.getStringArray_3();
                TextConfiguration textConfiguration = object3;
                object3 = object;
                object = textConfiguration;
                object2 = object3;
                if (stringArray != null) break block9;
                if (!(object2 instanceof TextSerializable)) break block10;
                object2 = object3;
            }
            TextSerializable textSerializable = (TextSerializable)object2;
            File file = ((Configuration)object).getFile();
            if (!file.exists()) {
                ((TextConfiguration)object).write((ISerializable<?>)object3);
            }
            object3 = new FileInputStream(file);
            try {
                Object object4 = object;
                textSerializable.deserialize(IOUtils.toString((InputStream)object3, ((TextConfiguration)object4).boolValue));
            }
            catch (Throwable throwable) {
                ((FileInputStream)object3).close();
                try {
                    throw throwable;
                }
                catch (Exception exception) {
                    Object object5 = object;
                    long cfr_ignored_0 = 0x16330CFD5DE5D606L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 ^ 3] = file.getName();
                    objectArray[5 >> 2] = exception;
                    ((Configuration)object5).logger.error("Failed to read configuration from file: {0}", objectArray);
                }
            }
            ((FileInputStream)object3).close();
            return;
        }
    }

    public static TextConfiguration createConfiguration(String string, String string2) {
        long l = longValue ^ 0x243CFFB44590L;
        String string3 = string;
        string = string2;
        string2 = string3;
        long cfr_ignored_0 = 0x11F23CF346708702L ^ l;
        return new TextConfiguration(string2 + "/" + string, new File(Configuration.CONFIG_DIRECTORY.resolve(string2).toFile(), string + ".txt"));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                TextConfiguration.longValue = VectorUtil.calcUtil3_2(353341856362915863L, 2610368607158092471L, MethodHandles.lookup().lookupClass()).calcLong_10(187238522153972L);
                TextConfiguration.listOfObject = new Object[55];
                TextConfiguration.listOfString_2 = new String[55];
                TextConfiguration.doVoid_10();
                TextConfiguration.map = new HashMap<K, V>(13);
                var0 = TextConfiguration.longValue ^ 49504640685774L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "\u00a4\u00c7;j:\u001eD\"E\t\u008e\u00db[S\u000f\u001b)2.3\u009b\u0003\u00bcd`\u00ect\u0005\u0086\u009f\u0087$\u00c5\u0089Z\u00ae\u009b\u0081f}\u001cEV\u00e1S\u00dd^\u00f6\u00deK\u00ca3S\u00fbO\u00e0u\t\u001c\u00b0\u0095\u0006\u0096\u007fwT3\u00a6\u00b1\u007f6Qk\u0099\u00a8*\u00066\u00db\u00aa@\u0093\u00d0\u0006FN)~|9\u00c1\u00cb\u001f\u00d6\u00f7\u0092\u001d\u00b4\u00adci7m\u001a\u008c\u00e5n\u00f0\u00b1N=\u001d\u0013j\u00fc\u007f\u0093\u00d3\u00fd\u000e\u00fez\u009f\u00b7sQ\u00c6\u00cd[\u00ebu\n\u00bb\u009e\u00b2\u00c6\u00ed$D\tK\u0091Q~\u00818\u00fcE\u0007Y\u00bd9\u00c3[\u0096\u0012\u00b8[\"\u00b5\u00a9\u00a525`:\u00a6V\u00cb\u00fa\u00cc`N\u00dc\u0084dPd\u00cc\u00c4\u00f90\u00b1e\u00e9\u00e3\u00feA{l\u00fa\u000f2\u0091\u0090\f\u00c4>?\u0011)a@\u000e\u0010\u0085\u00db\u00fe\u00e2\u00fb\u00abi\u0013>\u00cf)\u00de\u00ed|\n\u009c\u0094\u0095\u00fc\u00c6Wg\u00fb\u00edR\u00ad\u0010DS\u00c3\u00ea\u00f1T\u00eb\u0085.E\u00ce\u008a\u00a4\u00f25\u0088;\u00ca_\u00e5\u00bfh\u0002\u0015\u00da-\u009d\u00bde\u007f\u00c2\u00013\u0084\u00fc";
                var8_6 = "\u00a4\u00c7;j:\u001eD\"E\t\u008e\u00db[S\u000f\u001b)2.3\u009b\u0003\u00bcd`\u00ect\u0005\u0086\u009f\u0087$\u00c5\u0089Z\u00ae\u009b\u0081f}\u001cEV\u00e1S\u00dd^\u00f6\u00deK\u00ca3S\u00fbO\u00e0u\t\u001c\u00b0\u0095\u0006\u0096\u007fwT3\u00a6\u00b1\u007f6Qk\u0099\u00a8*\u00066\u00db\u00aa@\u0093\u00d0\u0006FN)~|9\u00c1\u00cb\u001f\u00d6\u00f7\u0092\u001d\u00b4\u00adci7m\u001a\u008c\u00e5n\u00f0\u00b1N=\u001d\u0013j\u00fc\u007f\u0093\u00d3\u00fd\u000e\u00fez\u009f\u00b7sQ\u00c6\u00cd[\u00ebu\n\u00bb\u009e\u00b2\u00c6\u00ed$D\tK\u0091Q~\u00818\u00fcE\u0007Y\u00bd9\u00c3[\u0096\u0012\u00b8[\"\u00b5\u00a9\u00a525`:\u00a6V\u00cb\u00fa\u00cc`N\u00dc\u0084dPd\u00cc\u00c4\u00f90\u00b1e\u00e9\u00e3\u00feA{l\u00fa\u000f2\u0091\u0090\f\u00c4>?\u0011)a@\u000e\u0010\u0085\u00db\u00fe\u00e2\u00fb\u00abi\u0013>\u00cf)\u00de\u00ed|\n\u009c\u0094\u0095\u00fc\u00c6Wg\u00fb\u00edR\u00ad\u0010DS\u00c3\u00ea\u00f1T\u00eb\u0085.E\u00ce\u008a\u00a4\u00f25\u0088;\u00ca_\u00e5\u00bfh\u0002\u0015\u00da-\u009d\u00bde\u007f\u00c2\u00013\u0084\u00fc".length();
                var5_7 = 80;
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
                    var9_3[var7_4++] = TextConfiguration.calcString_8(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = " w\u00dc\u000fi(A\u0092\u00db\u00f2\u00d6\u0012U\u0090=S\u0010\u009ag\tb\u0015[\u00fb\u0007\u00cf\u0091\u00cb\u00a5\u0080%H\u00c4";
                    var8_6 = " w\u00dc\u000fi(A\u0092\u00db\u00f2\u00d6\u0012U\u0090=S\u0010\u009ag\tb\u0015[\u00fb\u0007\u00cf\u0091\u00cb\u00a5\u0080%H\u00c4".length();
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
                    var9_3[var7_4++] = TextConfiguration.calcString_8(var10_9).intern();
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
        TextConfiguration.listOfString = var9_3;
        TextConfiguration.listOfString_1 = new String[6];
        TextConfiguration.listOfString[5] = "\u00c5f~b%dI\u00f1";
        TextConfiguration.listOfString_2[2] = "java/lang/Void";
        TextConfiguration.listOfString_2[5] = "java/lang/Boolean";
    }

    private static Throwable calcThrowable_1(Throwable throwable) {
        return throwable;
    }

    private static String calcString_8(byte[] byArray) {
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

    private static String calcString_9(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6653;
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
            TextConfiguration.listOfString_1[n2] = TextConfiguration.calcString_8(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_14(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextConfiguration.calcString_9(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_14(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_10(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 3;
            case 2 -> 5;
            case 3 -> 21;
            case 4 -> 58;
            case 5 -> 30;
            case 6 -> 1;
            case 7 -> 23;
            case 8 -> 7;
            case 9 -> 37;
            case 10 -> 27;
            case 11 -> 4;
            case 12 -> 46;
            case 13 -> 31;
            case 14 -> 24;
            case 15 -> 48;
            case 16 -> 10;
            case 17 -> 12;
            case 18 -> 39;
            case 19 -> 28;
            case 20 -> 47;
            case 21 -> 11;
            case 22 -> 34;
            case 23 -> 13;
            case 24 -> 63;
            case 25 -> 16;
            case 26 -> 33;
            case 27 -> 32;
            case 28 -> 40;
            case 29 -> 6;
            case 30 -> 43;
            case 31 -> 36;
            case 32 -> 62;
            case 33 -> 53;
            case 34 -> 60;
            case 35 -> 35;
            case 36 -> 51;
            case 37 -> 44;
            case 38 -> 56;
            case 39 -> 17;
            case 40 -> 45;
            case 41 -> 25;
            case 42 -> 14;
            case 43 -> 55;
            case 44 -> 29;
            case 45 -> 18;
            case 46 -> 38;
            case 47 -> 42;
            case 48 -> 19;
            case 49 -> 59;
            case 50 -> 22;
            case 51 -> 57;
            case 52 -> 0;
            case 53 -> 8;
            case 54 -> 61;
            case 55 -> 52;
            case 56 -> 2;
            case 57 -> 54;
            case 58 -> 41;
            case 59 -> 20;
            case 60 -> 49;
            case 61 -> 26;
            case 62 -> 9;
            default -> 50;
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
        TextConfiguration.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_10() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g:NA\u000eDbu~ILHZ)QTE_";
        objectArray[1] = "F(#\u0011G\u000fM'2^:\u0017^ ;\u0017";
        objectArray[2] = Void.TYPE;
        TextConfiguration.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "eaA\u0000@.y{C\\Z:ix\bM^2o}R\u0000S+c=EA\\=ct\bm]5lzA[@:~zI@";
        objectArray[4] = "D2(%\u0007~A}\u0018-Er";
        objectArray[5] = Boolean.TYPE;
        TextConfiguration.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "qp60\u001anmj4l\u0000z}i\u007f}\u0007i{,=q\u000f|wl60!Wqe";
        objectArray[7] = "\u001e\u0007Pg\u0019Ek'[h\b\n\n)Pc\fP~";
        objectArray[8] = "5\u0001M~\u0002\b6\u000f\u0015yE\n:N}v@\u0003,";
        objectArray[9] = ";M4e6c8Clbqa4\u0002\u0012ele";
        objectArray[10] = "9\u0005J\u0006\u001e\u001aL'I\bF\u001d\u000b%EI+\u0014\u00120o\u0017\u001c\u0012\r'\u001b";
        objectArray[11] = "M0\u0004I8^Q*\u0006\u0015\"JA)M\u0004%YGl\u000f\b-LK,\u0004I\u0003gM%\u0004\u00028";
        objectArray[12] = "=!ye\u001cp>/!b[r2n\\pSp3!}`qq'9@tFw8.";
        objectArray[13] = "Vv\b\r\r#Jl\nQ\u00177ZoA@\u0010$\\*\u001cF\r?Xh\u0006Y\u001axpW\nQ\u00167Um\u0015B\u001d:\\";
        objectArray[14] = "PSi\b\u0010\u000b[\\xGq\u0005PW|\u001d";
        objectArray[15] = "GCG<V\b[YE`L\u001cKZ\u000eqH\u0014M_T<E\rA\u001fU{\n8DTMwJ\t`PNvH\u0018ZsAaA";
        objectArray[16] = "AOz6.\"4oq9?mIwb>6$!";
        objectArray[17] = "F]Fa'7ZGD==#JD\u000f,9+LAUa42@\u0001B ;$@H\u000f\u001b0:]lN!3+NZS.!+FA";
        objectArray[18] = "\u0012:^\u0019gx\u00195OV\u001d|\n4_\u0019+x\u001d";
        objectArray[19] = "y\t)`J\u0011e\u0013+<P\u0005u\u0010`-W\u0016sU-!U\tw\u0015*`]\u001cu\u001e>:Q\u000bx\b`\rW\t{\u001a *}\u001cu\u001e>:Q\u000bx";
        objectArray[20] = "\u0018M3E\u0006Y\u0004W1\u0019\u001cM\u0014Tz\b\u0018E\u0012Q E\u0015\\\u001e\u00112\u000e\u0015X\u0002M1E\u0017C\u001aR5\u0005\u0010\u0002\u0016M3E$@\u0016F1\u0019&I\u0011Z&\u000e\u001aO\u0012";
        objectArray[21] = "Q\u001d#2YqM\u0007!nCe]\u0004j\u007fDv[A1hBhMA\rS~pW\u00037";
        objectArray[22] = "S'&\u0016HtVh\u0019\u0019\u0016hM\u0015$\u0005\u0003|T";
        objectArray[23] = "*D=\u0002n@/\u000b\r\n,L\tK;\u00164z4W.\u0002-";
        objectArray[24] = "o\"QvUth8\u0005FDqc8\u0005F\u00020z<P _3`{h\u007f_bhxW=_zhD";
        objectArray[25] = "\u0011='\t\u007f;Oq+I\u00042H#/K\u007fW\u0010+qM:=\u001b\u007f5M\u0004";
        objectArray[26] = "Y\u0004Gl \u0002\u0002@HbA\u0003\u0003\u0001T\t\u007f\u0000\u001c\u001b\u0002e0\u000f\u001f\u001397'\u001e\u0000DUx(\u001d\b\u007f\u00063\u007f\u0000Y\u0018H5\u007fXdA_q%]\b\u000ePr-f";
        objectArray[27] = "{U&9A-%\u0019*y:.,[\th_,A\u001etyBy'Cwc\u0005A";
        objectArray[28] = "Hl\u0001>'>OvU\u000e\"%BqU\u000ep%L`\u000412%T`8";
        objectArray[29] = "\u0000qa9\u001d\u0011Ws}c~W\t\u0016m|\u001fM\u0001M\u007foAI\u00103wvEUnvu9\u0002\u0015\u0004}!}\u0002+Wvi~FM\nus9~";
        objectArray[30] = "<u\f`'<gi\u0010|L\u001ePC2P\u0007\u0000IC)\\Lg}\u007f\u0006z'<ac\u001a";
        objectArray[31] = "SP+p\b-TJ\u007f@\b6CMr@_6W\\.\u007f\u001d6O\\\u0012";
        objectArray[32] = "\u0007Sz[aYH\\ySZI^{c[75\u0003Gk\u0007!Y]\u000bgGZ";
        objectArray[33] = "2]|XS#2T(\u0016.2nCtOJ(qT\u0015\u0017R3rY+T\u0017/e9";
        objectArray[34] = "C\u0007XF\u0015~OMDNw\u008f*\u001dGYO0K\u0007WJ\u0016O";
        objectArray[35] = "dF~U\u0002VdJ|]oR\u000f@g@\u0011[>\u0017>H\u0001;dMxG\u000f\n3\u0014pWo";
        objectArray[36] = "#2L3^*}~@s%*t$HwHF\"$\u001aw\u001b,)p^w%";
        objectArray[37] = "a=gly\u0010?qk,\u0002\u001363V=x\u0011=3@5f\u0011[u|=:\u00077+01z|";
        objectArray[38] = ",NJQ\u001a:3\u0010\r\u0016a/'\u0012O\u0006a}'\u001c^W^?'\u0004^k";
        objectArray[39] = "Q4>q!FS20 LB\u0006%\u0011/(@kc-'tV\u0007=a+4-";
        objectArray[40] = "~F]vAn)V\u0005d3;8^\u0003q3oy\\\u001c3U2zF[\u000b\u000eo%_\u001a;^k!\u0018d2W?(\u0018[pW'($";
        objectArray[41] = "gkjNudemd\u001f\u0018d'kb\ruS0cs?yk0\u00061\u0003q7&joO}w]";
        objectArray[42] = "N\u001b\u000eZ`#\u0019\u000bVH\u0012v\b\u0003P]\u0012\"I\u0001O\u001ft\u007fJ\u001b\b'+\u007f\u001b\u0013\u000b\u0018i\u007f\u0003\u00137";
        objectArray[43] = ")!f\u001f\u0006Pwmj_}@t\u000bf[\u001d<-5wCFPb:tK}";
        objectArray[44] = ";\u00046 LY9\u00028q!Vf\u00068r[2>\u0011l'JJpV;n";
        objectArray[45] = "QaP\u001d?5\u000f-\\]D4\u001brBY?YPw\u0006Yz3[#BYD";
        objectArray[46] = "\n^AB\\\u0013\bXO\u001313wun<~/|rz0z$wiq}\u000f\u001eHW\u001b\u0011@\u0011K_";
        objectArray[47] = "8H\u00173:78AC}G1dW\u00137&4mM\f GluV\u000f-y/0J\u0018M|96P@'wmrP~";
        objectArray[48] = "\u001f}}fJp\u001fq\u007fn'b\u000eq~g',\u0010y|wM,\u0019-2\n\u001ey\u001dz>5\\y\u0005z\u0002";
        objectArray[49] = "i<+5Kj2 7) [\u0014\u0015\u0014\rkL\u000e\u0000\u0000\u0005{]\u0018\u000b\u001fD\u0010p\"<;/Kl> ";
        objectArray[50] = "a@\u0005_S\u0019.O\u0006Wh\u000f2]\u001a_\u0016\u0018_\u001fFC\u0010M9BEYWua@\u0005_S\u0019.O\u0006Wh";
        objectArray[51] = "f*?|V\u0002f&=t;\u0188\r|$/GQgwpkG";
        objectArray[52] = "3/YJ:\rdvQZZU4%{I\"D\"$[O7PX\"FM$\\iu\u001fE4<a-I^f\u0003#-Q^Z";
        objectArray[53] = "<cI\t;GhmVIB[Pk\u0016H:O66\u0015R}wiiUHz\u00114jO\u000fB";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "6Xr-Y\\!Gil&\t[\u00000,^\u001d=]36\u0019%b\u0002s,\u001eC?\u0001ik&";
    }

    private static Class calcClass_10(long l, long l2) {
        Class<?> clazz = null;
        int n = TextConfiguration.calcInt_10(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextConfiguration.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_30(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_31(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_32(long l, long l2) {
        int n = TextConfiguration.calcInt_10(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TextConfiguration.calcClass_10(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextConfiguration.calcClass_10(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextConfiguration.calcField_30(clazz3, string2, clazz2)) != null) {
                    TextConfiguration.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextConfiguration.calcField_31(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextConfiguration.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextConfiguration.calcClass_10(998042679999779L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_30(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_31(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_32(long l, long l2) {
        int n = TextConfiguration.calcInt_10(l, l2);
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
                clazz3 = TextConfiguration.calcClass_10(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextConfiguration.calcClass_10(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextConfiguration.calcMethod_30(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextConfiguration.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextConfiguration.calcClass_10(998042679999779L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextConfiguration.calcMethod_31(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextConfiguration.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextConfiguration.calcClass_10(998042679999779L, 0L);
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

    private static MethodHandle calcMethodHandle_10(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == 's' || c == '\u00c9' || c == 'w') {
                field = TextConfiguration.calcField_32(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextConfiguration.calcMethod_32(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_15(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextConfiguration.calcMethodHandle_10(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_15(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextConfiguration.class, "calcObject_14", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextConfiguration.class, "calcObject_15", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

