/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.SharedConstants;
import net.minecraft.WorldVersion;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.VoidUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyV2Factory;

public final class FileInputStreamUtil {
    private static boolean boolValue;
    public static final Map<String, String> CONST_4131;
    public static final Map<String, String> CONST_4132;
    public static final File CONST_4133;
    public static final Map<String, String> CONST_4134;
    private static final List<Runnable> CONST_4135;
    private static final File CONST_4136;
    private static File file;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void setFile(File iterator) {
        long l = longValue ^ 0x45EB9E5161CEL;
        boolean bl = VoidUtil.isEnabled_2372();
        Iterator<Runnable> iterator2 = iterator;
        try {
            FileInputStream fileInputStream;
            block6: {
                Iterator<Runnable> iterator3;
                fileInputStream = new FileInputStream((File)((Object)iterator2));
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                TinyV2Factory.visit(bufferedReader, new VoidUtil());
                boolValue = 5 >> 2;
                List<Runnable> list = CONST_4135;
                iterator = list.iterator();
                while ((iterator3 = iterator).hasNext()) {
                    Runnable runnable;
                    Iterator<Runnable> iterator4 = iterator;
                    Runnable runnable2 = runnable = iterator4.next();
                    runnable2.run();
                    if (!bl) {
                        continue;
                    }
                    break block6;
                }
                BufferedReader bufferedReader2 = bufferedReader;
                bufferedReader2.close();
            }
            FileInputStream fileInputStream2 = fileInputStream;
            ((InputStream)fileInputStream2).close();
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_0 = 0x7DBCFB2A78F759E1L ^ l;
            Object[] objectArray = new Object[5 >> 2];
            objectArray[3 ^ 3] = throwable;
            Object[] objectArray2 = objectArray;
            String string = "Failed to load mojang mappings";
            Logger logger = JsonConfigurationUtil.CONST_4230;
            ((ILog)logger).error(string, objectArray2);
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                FileInputStreamUtil.longValue = VectorUtil.calcUtil3_2(4657191233974120315L, 7089005340164258216L, MethodHandles.lookup().lookupClass()).calcLong_10(273398893895670L);
                var9 = FileInputStreamUtil.longValue ^ 45894038464035L;
                FileInputStreamUtil.listOfObject = new Object[80];
                FileInputStreamUtil.listOfString_2 = new String[80];
                FileInputStreamUtil.doVoid_1105();
                FileInputStreamUtil.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[8];
                var5_4 = 0;
                var4_5 = "\u00df\u00e9w\u00c9\u00e8\u0082\u001d\u00115N\u0001w6\u00fdl\u001c\u00f8V6)\u00f0\u00eeBc\u0096\u00b0s\u001c\u00b1\u00b3\u00ed\u00028>y\u00f2\u00beUT\u0093hJA2\u00b9\u00a9<7>S\u00c7\u000e\u0084@\u00f6\u000f\u00d9^;\u0014\u00e3F\u00e2;;=\u00ed\u00ad\u0015\u00dc\u0090l\u001ff\u00bao\u00a9\u00da\u00d8\u0085\u0084DA\u00f5\u008f\u0084\u00ebx\u00d48\u00ablJ\u008cj\u00bbv0\u00e47\u00b6!5\u00caSZ#\u00d4\t\u00e5\u00b0f\u0088\u00bdF\u001dc \u00f3\u00bc \u00ab\u00cd\u0087\u009b3\u00fc.\u00fc\u00b6\u009cjc\u008d\u00cd\u00f5\u00f2\u00cb\u00fd\u00b7\u00975\u00e0\u0010\u00a3\u0086@\u0081zp\t\u0085_{\u00f6Je;\u00d6\u0010\u00d5NkC\u0001\u00b1\u00c2\u00df\u00d8E\u0082Zq\u00e4\u0080\u00b0.\u001c\u00b0x^oSq\u00c7\u00fd\u00a5;\b\u00ca\u00ae\u0088\u00c0\u00bc'\u00fdf\u00bf\u00c6\u00dec\u001b\u0018\u00d6(\u0013\u00a5\u0006\u00f8\u00c9/H?6\u00fe\u00e7\u00b0\u009c\u00c1A\u00b8\u00b5\u00d8\u00b4\u001f7FA\nj\u0082\u001d\u0015\u00b7\u0086\u00b5\u00b8\u0010\u00dcT/\u00c5\u00a5\u0082i0\u00d5\u0098\u00e3|\u0097hV\u0001FD\u00ec\u00cd\u0095\u00d4]\u00ab\tM\b\u00ed\u0089\u00b4\u0012K\u00be\u00aa\u00ef\u00f89\u00ca?B\u00bc\u00f1\u009a<l\u00ba8{{n\u0015\u009f\u00be\u00f4\u00dc\u00b4\u000fV\f\u00cd\u00d7\u0018\u00b2\u00d5\n\u00f0\u00a85\u000e\u00afS\u00c9nMoA\u00bb\n\u001e\u001b.\u00ac\u00fe\u00cef\u00a8\u009fj\u0013\u0089\u0086\u0007\u00f1&NS\u00c1\u00bc\u00d8\u00e5\u0013R,";
                var6_6 = "\u00df\u00e9w\u00c9\u00e8\u0082\u001d\u00115N\u0001w6\u00fdl\u001c\u00f8V6)\u00f0\u00eeBc\u0096\u00b0s\u001c\u00b1\u00b3\u00ed\u00028>y\u00f2\u00beUT\u0093hJA2\u00b9\u00a9<7>S\u00c7\u000e\u0084@\u00f6\u000f\u00d9^;\u0014\u00e3F\u00e2;;=\u00ed\u00ad\u0015\u00dc\u0090l\u001ff\u00bao\u00a9\u00da\u00d8\u0085\u0084DA\u00f5\u008f\u0084\u00ebx\u00d48\u00ablJ\u008cj\u00bbv0\u00e47\u00b6!5\u00caSZ#\u00d4\t\u00e5\u00b0f\u0088\u00bdF\u001dc \u00f3\u00bc \u00ab\u00cd\u0087\u009b3\u00fc.\u00fc\u00b6\u009cjc\u008d\u00cd\u00f5\u00f2\u00cb\u00fd\u00b7\u00975\u00e0\u0010\u00a3\u0086@\u0081zp\t\u0085_{\u00f6Je;\u00d6\u0010\u00d5NkC\u0001\u00b1\u00c2\u00df\u00d8E\u0082Zq\u00e4\u0080\u00b0.\u001c\u00b0x^oSq\u00c7\u00fd\u00a5;\b\u00ca\u00ae\u0088\u00c0\u00bc'\u00fdf\u00bf\u00c6\u00dec\u001b\u0018\u00d6(\u0013\u00a5\u0006\u00f8\u00c9/H?6\u00fe\u00e7\u00b0\u009c\u00c1A\u00b8\u00b5\u00d8\u00b4\u001f7FA\nj\u0082\u001d\u0015\u00b7\u0086\u00b5\u00b8\u0010\u00dcT/\u00c5\u00a5\u0082i0\u00d5\u0098\u00e3|\u0097hV\u0001FD\u00ec\u00cd\u0095\u00d4]\u00ab\tM\b\u00ed\u0089\u00b4\u0012K\u00be\u00aa\u00ef\u00f89\u00ca?B\u00bc\u00f1\u009a<l\u00ba8{{n\u0015\u009f\u00be\u00f4\u00dc\u00b4\u000fV\f\u00cd\u00d7\u0018\u00b2\u00d5\n\u00f0\u00a85\u000e\u00afS\u00c9nMoA\u00bb\n\u001e\u001b.\u00ac\u00fe\u00cef\u00a8\u009fj\u0013\u0089\u0086\u0007\u00f1&NS\u00c1\u00bc\u00d8\u00e5\u0013R,".length();
                var3_7 = 32;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = FileInputStreamUtil.calcString_1149(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ac>/\u00b6\u00b1\u00db]\u0098\u0096CI\u009a\u001a\u00ad\u00d2\u00a88/\u00e3\u00cd\u008e\u00b0\u00ccZb\u001c\u0000\u00fe\u00d4q\u00c7\u00cc\u00e6\u0090\u00ff\u0004\u00a7{\u0083\u00af\u00ca\u0098a\u00e2\u0087\u0089\u00a4\u00e4\u00ab\u00a0U\u0087\u00ad\u00db\u00ec3$\u0011N\u00bc!\u00e65# \u00b8\u00ff\u0092O\u00c6\u00a4\u00f84";
                    var6_6 = "\u00ac>/\u00b6\u00b1\u00db]\u0098\u0096CI\u009a\u001a\u00ad\u00d2\u00a88/\u00e3\u00cd\u008e\u00b0\u00ccZb\u001c\u0000\u00fe\u00d4q\u00c7\u00cc\u00e6\u0090\u00ff\u0004\u00a7{\u0083\u00af\u00ca\u0098a\u00e2\u0087\u0089\u00a4\u00e4\u00ab\u00a0U\u0087\u00ad\u00db\u00ec3$\u0011N\u00bc!\u00e65# \u00b8\u00ff\u0092O\u00c6\u00a4\u00f84".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = FileInputStreamUtil.calcString_1149(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        FileInputStreamUtil.listOfString = var7_3;
        FileInputStreamUtil.listOfString_1 = new String[8];
        8731751674049802560L ^ var9;
        FileInputStreamUtil.CONST_4133 = new File(JsonConfigurationUtil.CONST_4224, "cache");
        6321253667581125579L ^ var9;
        FileInputStreamUtil.CONST_4136 = new File(FileInputStreamUtil.CONST_4133, "mappings");
        FileInputStreamUtil.file = null;
        FileInputStreamUtil.boolValue = 3 >> 2;
        FileInputStreamUtil.CONST_4135 = new ArrayList<Runnable>();
        FileInputStreamUtil.CONST_4134 = new HashMap<String, String>();
        FileInputStreamUtil.CONST_4131 = new HashMap<String, String>();
        FileInputStreamUtil.CONST_4132 = new HashMap<String, String>();
        FileInputStreamUtil.listOfString[0] = "[\u0099p\u00e3`\u00cc\u00e7k\u00caM\u009aB\u00a9\u00a9\u00b1\n";
        FileInputStreamUtil.listOfString_2[6] = "java/lang/Boolean";
        FileInputStreamUtil.listOfString_2[12] = "java/lang/Void";
    }

    public static void setRunnable(Runnable runnable) {
        long l = longValue ^ 0xD85D782C707L;
        boolean bl = VoidUtil.isEnabled_2373();
        boolean bl2 = boolValue;
        if (bl) {
            if (bl2) {
                Runnable runnable2 = runnable;
                runnable2.run();
                return;
            }
            Runnable runnable3 = runnable;
            List<Runnable> list = CONST_4135;
            bl2 = list.add(runnable3);
        }
    }

    public static void doVoid_1104() {
        File file;
        long l = longValue ^ 0x1E58587E9261L;
        Map<String, String> map = CONST_4134;
        map.clear();
        boolean bl = VoidUtil.isEnabled_2372();
        Map<String, String> map2 = CONST_4131;
        map2.clear();
        boolean bl2 = bl;
        Map<String, String> map3 = CONST_4132;
        map3.clear();
        boolValue = 2 & 5;
        File file2 = CONST_4136;
        file2.mkdirs();
        WorldVersion class_64892 = SharedConstants.method_16673();
        String string = class_64892.name();
        File file3 = file = new File(CONST_4136, string);
        file3.mkdirs();
        long cfr_ignored_0 = 0x2E1EDC396EAD464FL ^ l;
        long cfr_ignored_1 = 0x1111E1413710BDCEL ^ l;
        FileInputStreamUtil.file = new File(file, "intermediary2mojmap.tiny");
        File file4 = FileInputStreamUtil.file;
        if (!bl2) {
            File file5 = file4;
            if (!file5.exists()) {
                CipherUtil2.calcFuture_1(() -> {});
                return;
            }
            file4 = FileInputStreamUtil.file;
        }
        FileInputStreamUtil.setFile(file4);
        if (bl2) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    private static Throwable calcThrowable_46(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1149(byte[] byArray) {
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

    private static String calcString_1150(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x29D;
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
            FileInputStreamUtil.listOfString_1[n2] = FileInputStreamUtil.calcString_1149(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1395(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FileInputStreamUtil.calcString_1150(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1593(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1379(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 26;
            case 2 -> 60;
            case 3 -> 6;
            case 4 -> 18;
            case 5 -> 27;
            case 6 -> 16;
            case 7 -> 59;
            case 8 -> 0;
            case 9 -> 37;
            case 10 -> 53;
            case 11 -> 9;
            case 12 -> 11;
            case 13 -> 15;
            case 14 -> 24;
            case 15 -> 47;
            case 16 -> 44;
            case 17 -> 13;
            case 18 -> 48;
            case 19 -> 5;
            case 20 -> 62;
            case 21 -> 33;
            case 22 -> 35;
            case 23 -> 3;
            case 24 -> 21;
            case 25 -> 20;
            case 26 -> 56;
            case 27 -> 45;
            case 28 -> 38;
            case 29 -> 41;
            case 30 -> 51;
            case 31 -> 63;
            case 32 -> 14;
            case 33 -> 29;
            case 34 -> 54;
            case 35 -> 12;
            case 36 -> 22;
            case 37 -> 2;
            case 38 -> 61;
            case 39 -> 8;
            case 40 -> 57;
            case 41 -> 39;
            case 42 -> 34;
            case 43 -> 17;
            case 44 -> 49;
            case 45 -> 25;
            case 46 -> 19;
            case 47 -> 43;
            case 48 -> 30;
            case 49 -> 4;
            case 50 -> 7;
            case 51 -> 10;
            case 52 -> 55;
            case 53 -> 40;
            case 54 -> 52;
            case 55 -> 32;
            case 56 -> 58;
            case 57 -> 28;
            case 58 -> 36;
            case 59 -> 1;
            case 60 -> 50;
            case 61 -> 46;
            case 62 -> 42;
            default -> 31;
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
        FileInputStreamUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1105() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\"\u001f:H5B>\u00058\u0014/V.\u0006s\u0005+^(\u0003)H.Z=\u0001s\u0014\"Y)\b/H\u0566";
        objectArray[1] = "\b\u0002\bC\u0003%\u0003\r\u0019\f~=\u0010\n\u0010E";
        objectArray[2] = "\u0001Cx^BB\u001dYz\u0002XV\rZ1\u0013\\^\u000b_k^YZ\u001e]1\u03d9";
        objectArray[3] = "@1Fj}\u001c\\+D6g\bL(\u000f'c\u0000J-Uj\u0127";
        objectArray[4] = " \u0010\u007fWlD%_O_.H";
        objectArray[5] = ";6'\t77',%U-#7/nD)+1*4\t\u041a";
        objectArray[6] = Boolean.TYPE;
        FileInputStreamUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "f=0Xg8z'2\u0004},j$y\u0015z?la$\u0013a9`!0XF(};>\u0018r";
        objectArray[8] = "h\u0002/\u000ed\u0012t\u0018-R~\u0006d\u001bfCz\u000eb\u001e<\u000e\u01c9";
        objectArray[9] = "\u001e\u001eS=*I\u001e\u001eDa&F\u0004UD\u007f&S\u0003$\u0016&r";
        objectArray[10] = "K6I[yDK6^\u0007uKQ}^\u0019u^V\f\u000bA,\u0014";
        objectArray[11] = "#*\"\u001fnM=\"8P\rY9";
        objectArray[12] = Void.TYPE;
        FileInputStreamUtil.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "( \u001b2\u0000g4:\u0019n\u001as$9R\u007f\u001e{\"<\b2\u0126";
        objectArray[14] = "\u007f\u0010\u0007O_Dt\u001f\u0016\u0000#]{\u001f\u0010L\u001dM";
        objectArray[15] = "\u0001\u0001K6*\b\u001f\tQyg\u0012\u0005\u0003H%v\u0018\u0005\u0014\u0013\u0011q\t\u001e\u0012X";
        objectArray[16] = "\u0018\\f(N\u001d\u0013Swg4\u0019\u0000Rg(\u0002\u001d\u0017";
        objectArray[17] = "E\u001f*U=aJ\nr\\g{_P\u0014@g\u007f}\u001b/D|a\\\u001bxv|kV6=ZwcJ\f/";
        objectArray[18] = "\u001dpn\u000fuc\u001e~6\b2a\u0012?H\u000f/e";
        objectArray[19] = ";m\u000bK`<NO\bE8;\tM\u0004\u0004Y-\u0005O.Zb4\u000fOZ";
        objectArray[20] = "\u001dJ\bK\n\"\u0012_PBP8\u0007\u00056^P<%N\rZK\"\u0004NZhK(\u000ec\u001fD@ \u0012Y";
        objectArray[21] = "\u0005%YI#,\u0006+\u0001Nd.\nj|\\l,\u000b%]LB2\n*`Xy+\u0000*";
        objectArray[22] = "O\u0015/\u0017@3@\u0000w#<\u0014";
        objectArray[23] = "L 2KX\"P:0\u0017B6@9{\u0006E%F|9\nM0J<2Kf8D50\u0017";
        objectArray[24] = "$\u001b{\u00040\u00018\u0001yX*\u0015(\u00022I.\u001d.\u0007h\u0004#\u0004\"Gi^+\u00188GKO !?\u0000pY";
        objectArray[25] = "gGI3\r^hR\u0011:WD}\bw&W@_CL\"L^~C";
        objectArray[26] = "PE\\\u0003k\u0006[JML\n\bPAI\u0016";
        objectArray[27] = "@I?\u0016>\u0003\\S=J$\u0017LPv[#\u0004J\u00154W+\u0011FU?\u0016\u0005:@\\";
        objectArray[28] = "FCr|l%3cys}jRmrxy0&";
        objectArray[29] = "RS\u001d]F\u0019L[\u0007\u0012$\u0005KF";
        objectArray[30] = " d\u0013~ifUD\u0018qx)4J\u0013z|s@";
        objectArray[31] = "vbc;wMs-\\4)QhPa(<Eq";
        objectArray[32] = "7lKzb_)dQ5\u0005^8\u007f\\o#X";
        objectArray[33] = "T\u0004J9\u0003:QK~-K5[\u0017Y<\u007f6_\u0001Y*";
        objectArray[34] = "/$R\u0015Jw3>PIPc#=\u001bU]vn0TYJk#;V\u0015Uc0&\\U_,23T_]pn \u0007\u0015lk./c\t~c#\"ZIA";
        objectArray[35] = "%\u000brd\u0010&9\u0011p8\n2)\u0012;$\u0007'd\u001ft(\u0010:)\u0014vd\u000f2:\t|$\u0005}8\u001ct.\u0007!d\u000f'd6:$\u0000C#\u0011:>\u0016g";
        objectArray[36] = "8$au7k<2m(Kh<\u0016=s&\u000f9$3,9u-76&Kc8'3/6t>26\u0017'qk#lq5})c\\";
        objectArray[37] = "ioY\u001f&\u001e?g\rMZ;]\u0017o?Z\n><^\u000e \\6h\f";
        objectArray[38] = "|W>z\u0012)8G75{q$T:\u007f\u0000\u0014{\b1~\u001a(?Z5u{";
        objectArray[39] = "?Dz5\u000e!>O.3s0+D*v\u001e[h\u0017r{\u0012!aI#0s5<\u0010|w\t47Dz\n";
        objectArray[40] = ",:R0(`z2\u0006bTQ\u0018Nq\u0001\u0019\u001a,:R0(`z2\u0006b";
        objectArray[41] = "+{0\f$/t#iXM\u0239\u0016#a\u000b6**g3\u000f=K";
        objectArray[42] = "HdD^hK\u0017<\u001d\n\u0001\u0152u<\u0015YzNIxG]q/";
        objectArray[43] = "xC\u0018(\u0002a\u007f\u0010\u001f\u0012\u018c\u000exBWc\u0001tq\u001c\u0006(`7\u007fM\u0017s\u001a>!\u001c\\\u0012";
        objectArray[44] = "\u0005JKK\tXR\u0015IKq\u047c?\u0014]D\u000e\u000e\u0002PMMA";
        objectArray[45] = "$'\\\u001b2D04Y\u0011@B(\u0015RD->t4V_)\u00030$_\u0010@";
        objectArray[46] = "\u0019\u0010;|\u001dk\u0015\u000e~ }5\u0011\u001a<@\u001chA\u0013$?\u0005\"\fQ@";
        objectArray[47] = "\u001dxvdA\u0010K\u007fse:\u0004I)qg:_Ozd}D\u0006H=e\u001d";
        objectArray[48] = "5~)Z85lx:P_\u0564\u000e\u007f\"\u0013\"/tv)\b1";
        objectArray[49] = "{#}\u0002fl\"%n\b\u0001\u02f9@wkW~x}3{^1";
        objectArray[50] = "IL)\u0019H\u001d\u001e\u0013+\u00190\u0145s\u0019l\u001dIY\fOk\u0018H";
        objectArray[51] = "jk\u001a*\u0002)z \u001f <.h}\u0013\u0015Q)_v\u0006'Q.y\u001b\u00117\u0005jxa\u0010<Ql\u0005w\u0001cGece\r!\u0007Ue|\u001f6P/w`\u000f*<";
        objectArray[52] = "\u0006\u0002:`N$Q]8`6\u0425<\\,oIr\u0001\u0018<f\u0006\u001b\f\u0005}vVeU\u0002:w6";
        objectArray[53] = "oob0\u001c!80`0dwU`*j\u001e&.{~\"\u0006\u001e?;+ \\e$oc8d";
        objectArray[54] = "?;m\u001b5P1\"t\u0013RA 1k\u0016.G&\\t\u0005)\u001c<dx\u001bl@\\";
        objectArray[55] = ":\u0002m\u000f#bm]o\u000f[\u0142\u0000W(\u000b\"&\u007f\u0001/\u000e#";
        objectArray[56] = "]lM-@\u000b\u00017J}\"\u0186`l\u0005.Y\u0003\\(W*RbP2\u000b8B\u001c\t5L9\"";
        objectArray[57] = "se\f:=vay\u001c&Qftn\u001dV07.{\b))}c9l";
        objectArray[58] = "&Q\u0005Hp@*O@\u0014\u0010\u0018*P8\u0019`\u0004C\u0017N\u001ek\u0019\u007fS\u001c\u001a`x";
        objectArray[59] = "\f\u001cu\u001fS_\u001c\u0017w\u00118]\u0007\u000fmn\u0001\u001c_\u0004j\u0014\bB\u000eO\u000b\n\u0002I\u0014\r4TGR\u0011u;\f\u0006^\u000e\u000bb\u000bA_n";
        objectArray[60] = "C\u0017IO\\L\u0014HKO$\u019dyN\u0000O_\u0012E\nRKT";
        objectArray[61] = "dT\nX\u007f\b3\u000b\bX\u0007\u01eb^R\u0014NcP.\\\rWk";
        objectArray[62] = "\u0014NKrE[E\u0014@cx\fL\u0014AED_\u0011L9+FVZ\u0010C\"\u0018\u0007\u0011q";
        objectArray[63] = "Ja\u007fF\u0016\u0007\u0016:x\u0016t\u056fwa7E\u000f\u000fK%eA\u0004n";
        objectArray[64] = "\u000f\u0005\u0003~q6\u001f\u000e\u0001p\u001a&\u0017\u0016\u001au\u001arS]\fn`{\r\fG\u000f~q\u0006\u0016\u00050 4\u001d\u0013}?xu\u0011\f\u0003f\u007f2\u0010l";
        objectArray[65] = "KN_}Nx\u001c\u0011]}6\u010cq\u0010IrI.LTY{\u0006";
        objectArray[66] = "qt\u001c\u0017\u001f;\u007fm\u0005\u001fx\"~\u007f`\u0012Cvkw\u001f\u000b\t;)\u0013\\C\u00120s/\u0018\u0011\u0016;\u0012";
        objectArray[67] = "\u0015\u0000_\u0019\u0003\u001d\u0018\u001bE\u0019c\u0013\u0015\u001fZ\u0013cH\u0013F]\u001e\u001d\u0011\u0014\u0001\\~";
        objectArray[68] = "(9^6\u0006\u0003l)WyoBt\u000eR5\u000f>x*Tr\u001dDl9Qxo";
        objectArray[69] = "LU?_&H\u0013E.G\u001b\u001d\u001fC<@w/K\u0001b\u0018 xM\u0000.G&D\u001cZ%V\u001b";
        objectArray[70] = "5<\u001b\u001ev q,\u0012Q\u001fp~2\u0005\u001dd\u001d2c\u0014\u001a~!v1\u0010\u0011\u001f";
        objectArray[71] = "\u0011,\n-\t\\UkO/4>(lIqE\u0002Re\u0017 \u000ec\u0011kF1U\u0019\u00185\u0017z4";
        objectArray[72] = "\u0011=\u000e\u00130CG5ZALe%Y\"5\u0005e2S).\rb#E\"1LWFn\t\u00026\u0001N:[";
        objectArray[73] = "\u0014\u0012\u0011kv\\I\u000bTo\r\u010e%\u001d\u0004:i\\\u001f\u001f\u000f,28L\u0004W*hQ[\u0014Y,\r";
        objectArray[74] = "\u001c\u001b\u0019n\u000e\\KD\u001bnv\u014b&N\\j\u000f\u0018Y\u0018[o\u000e";
        objectArray[75] = "%\u001d\u001d#D\u0012'\u0016\u000bx R1\u0017qwB\u00160\u0011\u000f.EQ1q";
        objectArray[76] = "sySO\u001aEh-\u001bW\"Wu$8HZFc%\u0018NOR\u0019\"R\u0005X\u0006b9\u0006M@>)*]IB@p-\u001aH\"";
        objectArray[77] = "%\u001e\u0004\b-8\u007f\u001e\u000bZ]n$\t\u001a\u000b]5\"P\u001d\u0006#l%\u0017\u001cf";
        objectArray[78] = "ft}g{n1+\u007fg\u0003\u03ba\\*kh|8an{a3";
        Object[] objectArray2 = objectArray;
        objectArray[79] = "\u0014C\u0000\ba\u0018CW\u0002L\u0007\t\u0013F\u001f\u000e\u0007\u0012\u0002X\u0010\u0002:H\u0002WBr`\rI[BN=\u001c\r^~BeI\u000e]\u0000\u001bb\u000e\u000f=";
    }

    private static Class calcClass_989(long l, long l2) {
        Class<?> clazz = null;
        int n = FileInputStreamUtil.calcInt_1379(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FileInputStreamUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2967(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2968(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2969(long l, long l2) {
        int n = FileInputStreamUtil.calcInt_1379(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = FileInputStreamUtil.calcClass_989(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileInputStreamUtil.calcClass_989(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileInputStreamUtil.calcField_2967(clazz3, string2, clazz2)) != null) {
                    FileInputStreamUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileInputStreamUtil.calcField_2968(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileInputStreamUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileInputStreamUtil.calcClass_989(1836992291664135L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2967(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2968(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2969(long l, long l2) {
        int n = FileInputStreamUtil.calcInt_1379(l, l2);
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
                clazz3 = FileInputStreamUtil.calcClass_989(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileInputStreamUtil.calcClass_989(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileInputStreamUtil.calcMethod_2967(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileInputStreamUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileInputStreamUtil.calcClass_989(1836992291664135L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileInputStreamUtil.calcMethod_2968(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileInputStreamUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileInputStreamUtil.calcClass_989(1836992291664135L, 0L);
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

    private static MethodHandle calcMethodHandle_989(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 's' || c == 'g' || c == '\u00cf' || c == '\u00aa') {
                field = FileInputStreamUtil.calcField_2969(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FileInputStreamUtil.calcMethod_2969(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1396(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FileInputStreamUtil.calcMethodHandle_989(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1594(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FileInputStreamUtil.class, "calcObject_1395", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FileInputStreamUtil.class, "calcObject_1396", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

