/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.logging.output.FileOutput;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Logger
implements ILogger {
    public final List<ILog> outputs;
    private final String string;
    private final ILogger iLogger;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;

    @Override
    public ILogger getParent() {
        long l = longValue ^ 0x7937159770CEL;
        return this.iLogger;
    }

    private static /* synthetic */ void lambda$error$2(String object, ILog object2) {
        long l = longValue ^ 0x331435996868L;
        String string = object;
        object = object2;
        object2 = string;
        object.error((String)object2);
    }

    @Override
    public void info(String object) {
        long l = longValue ^ 0x5E37734EDACL;
        String[] stringArray = Logger.getStringArray_25();
        Logger logger = object2;
        Object object2 = object;
        Object object3 = object = logger;
        if (stringArray != null) {
            if (((Logger)object3).iLogger != null) {
                long cfr_ignored_0 = 0x5DC895BF1D2CA0A4L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 ^ 3] = ((Logger)object).getName();
                objectArray[5 >> 2] = object2;
                ((Logger)object).iLogger.info(String.format("[%s] %s", objectArray));
                return;
            }
            object3 = object;
        }
        ((Logger)object3).outputs.forEach(arg_0 -> Logger.lambda$info$0((String)object2, arg_0));
    }

    public Logger(String string, ILogger iLogger, Path object) {
        long l = longValue ^ 0x6186F678E75BL;
        Logger logger = object2;
        Object object2 = object;
        Object object3 = object = logger;
        object();
        Object object4 = object;
        ((Logger)object4).outputs = new ArrayList<ILog>();
        ((Logger)object3).string = string;
        ((Logger)object3).iLogger = iLogger;
        if (object2 != null) {
            ((Logger)object).outputs.add(new FileOutput((Path)object2));
        }
    }

    @Deprecated
    public void log(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
    }

    @Override
    public void debug(String object) {
        block2: {
            long l = longValue ^ 0x43763AAE130EL;
            String[] stringArray = Logger.getStringArray_25();
            Logger logger = object2;
            Object object2 = object;
            Object object3 = object = logger;
            if (stringArray != null) {
                if (((Logger)object3).iLogger != null) {
                    long cfr_ignored_0 = 0x7C92DD128C4D57A3L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 & 4] = ((Logger)object).getName();
                    objectArray[2 ^ 3] = object2;
                    ((Logger)object).iLogger.debug(String.format("[%s] %s", objectArray));
                    return;
                }
                object3 = object;
            }
            ((Logger)object3).outputs.forEach(arg_0 -> Logger.lambda$debug$3((String)object2, arg_0));
            if (!Setting.isEnabled_2549()) break block2;
            Logger.setStringArray_26(new String[5]);
        }
    }

    @Override
    public void warn(String object) {
        long l = longValue ^ 0x523D11058DA3L;
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        if (((Logger)object).iLogger != null) {
            long cfr_ignored_0 = 0x754B6EF1FC6DEC8AL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[5 >> 3] = ((Logger)object).getName();
            objectArray[5 >> 2] = object2;
            ((Logger)object).iLogger.warn(String.format("[%s] %s", objectArray));
            return;
        }
        ((Logger)object).outputs.forEach(arg_0 -> Logger.lambda$warn$1((String)object2, arg_0));
    }

    public Logger(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        ((Logger)object)((String)object2, (Path)null);
    }

    private static /* synthetic */ void lambda$info$0(String object, ILog object2) {
        long l = longValue ^ 0x143EB972CF4L;
        String string = object;
        object = object2;
        object2 = string;
        object.info((String)object2);
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x4F7F1EE486DDL;
        return this.string;
    }

    @Override
    public void error(String object) {
        long l = longValue ^ 0x601E08BECD2CL;
        String[] stringArray = Logger.getStringArray_25();
        Logger logger = object2;
        Object object2 = object;
        Object object3 = object = logger;
        if (stringArray != null) {
            if (((Logger)object3).iLogger != null) {
                long cfr_ignored_0 = 0x3D0CB11FAC4928D5L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 ^ 3] = ((Logger)object).getName();
                objectArray[3 >> 1] = object2;
                ((Logger)object).iLogger.error(String.format("[%s] %s", objectArray));
                return;
            }
            object3 = object;
        }
        ((Logger)object3).outputs.forEach(arg_0 -> Logger.lambda$error$2((String)object2, arg_0));
        if (stringArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    private static /* synthetic */ void lambda$warn$1(String object, ILog object2) {
        long l = longValue ^ 0x494F6AAA0D78L;
        String string = object;
        object = object2;
        object2 = string;
        object.warn((String)object2);
    }

    public Logger(String string, ILogger iLogger) {
        Logger logger = iLogger2;
        ILogger iLogger2 = iLogger;
        iLogger = logger;
        super(string, iLogger2, null);
    }

    public Logger(String string, Path object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        ((Logger)object)(string, null, (Path)object2);
    }

    private static /* synthetic */ void lambda$debug$3(String object, ILog object2) {
        long l = longValue ^ 0x42DF89C211EEL;
        String string = object;
        object = object2;
        object2 = string;
        object.debug((String)object2);
    }

    public static void setStringArray_26(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_25() {
        return listOfString;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Logger.longValue = VectorUtil.calcUtil3_2(-6913037795143308658L, -4065924418853103899L, MethodHandles.lookup().lookupClass()).calcLong_10(246080940299872L);
                var9 = Logger.longValue ^ 15715386500594L;
                Logger.listOfObject = new Object[35];
                Logger.listOfString_3 = new String[35];
                Logger.doVoid_1183();
                Logger.map = new HashMap<K, V>(13);
                Logger.setStringArray_26(new String[4]);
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
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "\u0099\u00f9\u00c7\u0003|\u00d7\u0018\u00a5\u00d9\u00fd\u00e6\u00f9\u00ca\u00bd\u009f\u00a3\u0010\u00fa\u00b9`\u0016\u00cd\u0092p/\u001d\u009d\u0093M\u00b3&\u0003\u00d6";
                var6_6 = "\u0099\u00f9\u00c7\u0003|\u00d7\u0018\u00a5\u00d9\u00fd\u00e6\u00f9\u00ca\u00bd\u009f\u00a3\u0010\u00fa\u00b9`\u0016\u00cd\u0092p/\u001d\u009d\u0093M\u00b3&\u0003\u00d6".length();
                var3_7 = 16;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = Logger.calcString_1218(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00f1\u00bf\u0019\u00d8\u00a6\u00ce\u00afA\r\u001f\u0015\u00021\u0099\u0019\u008c\u0010\u00de\u00e4\u00eb\u000f#\u00a8b\f\u00e0\u00dd\u00f6\u00c7]\u00fe\u001a\u00be";
                    var6_6 = "\u00f1\u00bf\u0019\u00d8\u00a6\u00ce\u00afA\r\u001f\u0015\u00021\u0099\u0019\u008c\u0010\u00de\u00e4\u00eb\u000f#\u00a8b\f\u00e0\u00dd\u00f6\u00c7]\u00fe\u001a\u00be".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl38:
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
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = Logger.calcString_1218(var8_9).intern();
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
lbl55:
                // 1 sources

                ** continue;
            }
        }
        Logger.listOfString_1 = var7_3;
        Logger.listOfString_2 = new String[4];
        Logger.listOfString_3[2] = "java/lang/Void";
        Logger.listOfString_3[6] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_569(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1218(byte[] byArray) {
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

    private static String calcString_1219(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1406;
        if (listOfString_2[n2] == null) {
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
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            Logger.listOfString_2[n2] = Logger.calcString_1218(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_1488(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Logger.calcString_1219(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1694(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1474(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 38;
            case 2 -> 59;
            case 3 -> 47;
            case 4 -> 56;
            case 5 -> 17;
            case 6 -> 23;
            case 7 -> 27;
            case 8 -> 29;
            case 9 -> 45;
            case 10 -> 12;
            case 11 -> 1;
            case 12 -> 35;
            case 13 -> 6;
            case 14 -> 42;
            case 15 -> 57;
            case 16 -> 9;
            case 17 -> 33;
            case 18 -> 50;
            case 19 -> 49;
            case 20 -> 18;
            case 21 -> 26;
            case 22 -> 22;
            case 23 -> 16;
            case 24 -> 58;
            case 25 -> 0;
            case 26 -> 41;
            case 27 -> 11;
            case 28 -> 46;
            case 29 -> 4;
            case 30 -> 51;
            case 31 -> 31;
            case 32 -> 24;
            case 33 -> 14;
            case 34 -> 15;
            case 35 -> 28;
            case 36 -> 39;
            case 37 -> 3;
            case 38 -> 54;
            case 39 -> 40;
            case 40 -> 63;
            case 41 -> 7;
            case 42 -> 2;
            case 43 -> 21;
            case 44 -> 10;
            case 45 -> 8;
            case 46 -> 53;
            case 47 -> 20;
            case 48 -> 25;
            case 49 -> 30;
            case 50 -> 37;
            case 51 -> 48;
            case 52 -> 43;
            case 53 -> 19;
            case 54 -> 55;
            case 55 -> 36;
            case 56 -> 5;
            case 57 -> 34;
            case 58 -> 61;
            case 59 -> 44;
            case 60 -> 13;
            case 61 -> 60;
            case 62 -> 32;
            default -> 52;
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
        Logger.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1183() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0017WS[U3\u000bMQ\u0007O'\u001bN\u001a\u0016H4\u001d\u000bX\u001a@!\u0011KS[k)\u001fBQ\u0007";
        objectArray[1] = "*\u001dob/Y_=dm>\u0016\"%wj7_J";
        objectArray[2] = Void.TYPE;
        Logger.listOfString_3[2] = "java/lang/Void";
        objectArray[3] = "wdz\u007fj~k~x#pj{}32wy}8q>\u007flqxz\u007fQGwq";
        objectArray[4] = "\u0001\u0016@\u0012;:\n\u0019Q]F\"\u0019\u001eX\u0014";
        objectArray[5] = "Ss\u000f\r\fXOi\rQ\u0016L_jF@\u0011_Y/\u001bF\nYUo\u000f\r-HHu\u0001M\u0019";
        objectArray[6] = Boolean.TYPE;
        Logger.listOfString_3[6] = "java/lang/Boolean";
        objectArray[7] = "=$TXq?!>V\u0004k+1=\u001d\u0015l87x_\u0019d-;8TXJ\u0006=1T\u0013q";
        objectArray[8] = "XS\u0010\u0005Tq-s\u001b\nE>Pk\b\rLw8";
        objectArray[9] = "\\.<\u000b\u0004|B&&Df`E;";
        objectArray[10] = "\"Zdf\u000b[Wzoi\u001a\u00146tdb\u001eNB";
        objectArray[11] = "X|1HMwDf3\u0014WcTex\u0005SkR`\"H^r^ #\u000f\u0011u^`2\tH,`g8\u0002Puta8\u0012ZlCF7\b[nR|\u0014\u0007Lg";
        objectArray[12] = "v\u007f$_vWhw>\u0010>Wr}&W7L2]=P+Wq{ ";
        objectArray[13] = "S\u0007Uve6S\u0007B*i9ILB4i,N=\u0010m9";
        objectArray[14] = "?\u0015\\=O}#\u000f^aUi3\f\u0015pQa5\tO=\\x9INgTd#ITqWm3\u0013H=md1\u001e^atf \u0012O";
        objectArray[15] = "\u0005\u00140. r\u000e\u001b!aA|\u0005\u0010%;";
        objectArray[16] = "gS8>Q-c\u00102a7\u0551\\\u00146}Rh-\u0012\"9IP";
        objectArray[17] = "(C4(@(~\u0001#0}2t\u0016=KG-y\t!pF(m\u0018Zr\u0004+u\u0015#qFcix";
        objectArray[18] = "\u0006Uxvl,P\u0017onQ:F\u0014qoQmB\u0005gnjlG\u0011v\u0015h.D\t{lkl\f\u0015\u0016";
        objectArray[19] = "Fi\u000e\u000f\u001c>\u001d7Y\u0006pl\u0014f?\u0003\u0001tFp\u000eW\bdB\n\u0003\u0007\b`@{\u0005\u0013L{x";
        objectArray[20] = "_\u000b}'{~\u0012K8m\u0000*n@;=q}UA>)`\u0006T\u0004.'{=U\u0001:6\u0000";
        objectArray[21] = "5fea\u0002\u00031%o>d\u03a5\u000e!k\"\u0001F\u007f'\u007ff\u001a~";
        objectArray[22] = "H\u0011.\u0011](\u001eS9\t`?\u001f@=\u001d`i\fA1\t[h\tU rY*\nM-\u000bZhBQ@";
        objectArray[23] = "!\u0016\u0004\u0011*T \u0015\u0014c\u03e6h\"VC\u0001+T~QH\u000f";
        objectArray[24] = "\u0010\u0013\u001fF.U\u0011\u0010\u000f4\u040ci\u0010U\u001b\bhW\u0016PRF\u0015";
        objectArray[25] = "\u0001\bN=`*\u0000\u000b^O\u0526\u0016\u0001NJs&(\u0007K\u0003=[/F\fT\"\",\u0004DHO";
        objectArray[26] = "\u0015X\u0015s#[\u0014[\u0005\u0001\u007f\u001aW\\\u0015}cg\u0015GYdt\\N\u0019\u000em";
        objectArray[27] = "\u0006'wG?%\u0002d}\u0018Y\u01bc=`y\u0004<`Lfm@'X\u0004%l\u001b4!\u0007g$\u0007Y";
        objectArray[28] = "H\u001aQc#\u0010I\u001fErXE\u0015\u001e_{$+H\u001aQc#\u0010I\u001fErX\u0014\u001dZ_)eB\u001b\u000e]\u0012bU\u0019\u0015A)cP\r\u0004:";
        objectArray[29] = "Bf-e\u001crCe=\u0017H#\u0000\\9rJNFd;f\\uGa/w'";
        objectArray[30] = "`S\f#ZW6\u0011\u001b;gS3\u0012\u0004@]R1\u0019\u0019{\\W%\bby\u001eT=\u0005\u001bz\\\u001c!h";
        objectArray[31] = "Hklvq\u0013\u0003lnw\u0010\u0007xlb'aPCmg3p+B(w=k\u0010C-c,\u0010";
        objectArray[32] = "l\u0002eP`_7\\2Y\f\n5\u001b\u0019\\g\u0004RQ1Jp\u001f=\u0004l\ftdk\u0018,Ra\u001dhZdN\f";
        objectArray[33] = "sM'L,urN7>\u0204IwO1OlrvJ%^";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "j'b\u001b\u0001rk$riPNe5&\u0015S</&\u007f\u0013:\u007f:bc\u0000H5);ei";
    }

    private static Class calcClass_1064(long l, long l2) {
        Class<?> clazz = null;
        int n = Logger.calcInt_1474(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Logger.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3192(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3193(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3194(long l, long l2) {
        int n = Logger.calcInt_1474(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = Logger.calcClass_1064(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Logger.calcClass_1064(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Logger.calcField_3192(clazz3, string2, clazz2)) != null) {
                    Logger.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Logger.calcField_3193(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Logger.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Logger.calcClass_1064(1114196393780570L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3192(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3193(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3194(long l, long l2) {
        int n = Logger.calcInt_1474(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = Logger.calcClass_1064(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Logger.calcClass_1064(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Logger.calcMethod_3192(clazz, string, clazz2, n2, classArray2)) != null) {
                        Logger.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Logger.calcClass_1064(1114196393780570L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Logger.calcMethod_3193(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Logger.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Logger.calcClass_1064(1114196393780570L, 0L);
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

    private static MethodHandle calcMethodHandle_1064(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == '\u00c5' || c == '\u00ee' || c == 'u') {
                field = Logger.calcField_3194(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Logger.calcMethod_3194(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1489(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Logger.calcMethodHandle_1064(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1695(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Logger.class, "calcObject_1488", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Logger.class, "calcObject_1489", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

