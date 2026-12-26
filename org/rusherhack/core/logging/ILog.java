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
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.LogFormatter;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public interface ILog {
    public static final String SEPARATOR;
    public static final long longValue;
    public static final String[] listOfString;
    public static final String[] listOfString_1;
    public static final Map map;
    public static final Object[] listOfObject;
    public static final String[] listOfString_2;

    default public void info(String object, Object ... objectArray) {
        long l = longValue ^ 0x410DAC7DC919L;
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        object2 = ILog.calcLogRecord(Level.INFO, (String)object2, objectArray);
        object.info(LogFormatter.INSTANCE.format((LogRecord)object2));
    }

    public void debug(String var1);

    public void info(String var1);

    public void warn(String var1);

    @Deprecated
    default public void debug(String object, boolean bl) {
        long l = longValue ^ 0x3198DEA44E86L;
        String[] stringArray = Logger.getStringArray_25();
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        if (stringArray != null) {
            if (bl) {
                long cfr_ignored_0 = 0x2F3373B290245C7L ^ l;
                Object object3 = object;
                long cfr_ignored_1 = 0x2F893F064C63F1F8L ^ l;
                object.debug("--------------------------------------------------------------");
                object3.debug((String)object2);
                object3.debug("--------------------------------------------------------------");
                return;
            }
            object.debug((String)object2);
        }
    }

    private static LogRecord calcLogRecord(Level objectArray, String object, Object ... objectArray2) {
        long l = longValue ^ 0x423603BAC3E2L;
        Object[] objectArray3 = objectArray;
        objectArray = objectArray2;
        objectArray2 = objectArray3;
        object = new LogRecord((Level)objectArray2, (String)object);
        if (objectArray.length > 0) {
            if (objectArray[objectArray.length - (5 >> 2)] instanceof Throwable) {
                ((LogRecord)object).setThrown((Throwable)objectArray[objectArray.length - (4 ^ 5)]);
                objectArray = Arrays.copyOfRange(objectArray, 3 ^ 3, objectArray.length - (3 >> 1));
            }
        }
        Object object2 = object;
        ((LogRecord)object2).setParameters(objectArray);
        return object2;
    }

    default public void debug(String object, Object ... objectArray) {
        long l = longValue ^ 0x145AD109A597L;
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        object2 = ILog.calcLogRecord(Level.FINE, (String)object2, objectArray);
        object.debug(LogFormatter.INSTANCE.format((LogRecord)object2));
    }

    default public void error(String object, Object ... objectArray) {
        long l = longValue ^ 0x7932A64368DDL;
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        object2 = ILog.calcLogRecord(Level.SEVERE, (String)object2, objectArray);
        object.error(LogFormatter.INSTANCE.format((LogRecord)object2));
    }

    @Deprecated
    default public void info(String object, boolean bl) {
        long l = longValue ^ 0x2368CA707928L;
        String[] stringArray = Logger.getStringArray_25();
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        if (stringArray != null) {
            if (bl) {
                long cfr_ignored_0 = 0x2F892DF658B7C656L ^ l;
                Object object3 = object;
                long cfr_ignored_1 = 0x2F892DF658B7C656L ^ l;
                object.info("--------------------------------------------------------------");
                object3.info((String)object2);
                object3.info("--------------------------------------------------------------");
                return;
            }
            object.info((String)object2);
        }
    }

    @Deprecated
    default public void warn(String object, boolean bl) {
        long l = longValue ^ 0x484136A7A590L;
        String[] stringArray = Logger.getStringArray_25();
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        if (stringArray != null) {
            if (bl) {
                long cfr_ignored_0 = 0x2F8946DFA4601AEEL ^ l;
                Object object3 = object;
                long cfr_ignored_1 = 0x2F8946DFA4601AEEL ^ l;
                object.warn("--------------------------------------------------------------");
                object3.warn((String)object2);
                object3.warn("--------------------------------------------------------------");
                return;
            }
            object.warn((String)object2);
        }
    }

    @Deprecated
    default public void error(String object, boolean bl) {
        long l = longValue ^ 0x97B6746CED5L;
        String[] stringArray = Logger.getStringArray_25();
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        if (stringArray != null) {
            if (bl) {
                long cfr_ignored_0 = 0x2F8907E5F58171ABL ^ l;
                Object object3 = object;
                long cfr_ignored_1 = 0x2F8907E5F58171ABL ^ l;
                object.error("--------------------------------------------------------------");
                object3.error((String)object2);
                object3.error("--------------------------------------------------------------");
                return;
            }
            object.error((String)object2);
        }
    }

    default public void warn(String object, Object ... objectArray) {
        long l = longValue ^ 0x1251CCE2250L;
        ILog iLog = object2;
        Object object2 = object;
        object = iLog;
        object2 = ILog.calcLogRecord(Level.WARNING, (String)object2, objectArray);
        object.warn(LogFormatter.INSTANCE.format((LogRecord)object2));
    }

    public void error(String var1);

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-5579011864299216138L, 6526227462341436357L, MethodHandles.lookup().lookupClass()).calcLong_10(17768835352748L);
        listOfObject = new Object[33];
        listOfString_2 = new String[33];
        ILog.doVoid_1181();
        map = new HashMap(13);
        long l = longValue ^ 0x1FE61D92D3D2L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0018\u00c1\u00a8\u0019~\u00c4\u00a8\u0087e\u00ef\u00e28cO5\u00adJ\u00ad=\u0014oJ\u00a76[*G\u00fb\u00f4\u008a\u00c7\u00fb>\u0018\u00b0F!}?\u00e1\u0083\u00b6\u00a4\u009f\u00f1\u00ba\u00cb@\u00cb\u00bb\u00a3S\u0097y]\u009d\u0087\u00f1o\u00c9b\u00ce\u00a7\u00b99\u0003\u0006\u00d2\u00af\u007fl\u00e4\u00156\u00c8\u00cc\u00ebX\u00e2~O\u00f2\u00f8\u0080Z\u0090 \u0004|\u00f9\u00cf\u00b2\u000f\u00eb\u00ab\n\u0005\u00caip\u00e5\u00d0%\u00f1hS\u00fcy=(5\u00a2\u00fd\u0007\u00b6\u00f2x\u001d V\u00cd\f\u00b4,\u0092:\u00bc_\u00b1F\u0013\u00cf2 ya/\u00bd*\u0097\u00d0\u00ccE\u008e\t3\u00b1\u007f%\u00fb\u00e9(W\u00da\u00b3\u00b6v\u008c\u0000V0\u00de\u0080>\u00a3\u009a\u00a6\u0012P\u00b1\u00c7W\u0088\u00b3\u00a6h\u00ec\u00ed\u001d\u00f9rB9\u00e8\u00ae\u0018-Q\u00d6\u00c8\tu\u00d1aL\u00c3&=\u009f\u00b3l\u0000\"O\u00a1}\u00ceg\u0003hbJ\u0014D\u009d\u001b3\u0001`\u00de\u009e\u00ce\u001c\u00b2\u008aF\u00ef\\w\u00e7\r\u00d1\u00f9\u00b1\u0019\u007f\u00ab\u00aaa\u00dc(\u00b5\u00c9\u0016\u00eb\u00c4\u00b3j\u00e6Uo\u0096\u00d2\u00de\u00c4(\u00f6X\u0092\u0012\u00cf0O\u00f9e\u0093\u0080\u0094\u00f1$RD\u000e\u00a3\u00baW\u0086\u0096\u00848\u00e6\u0013<Se\u00c4\u00b1\u0003\u00b6\t\u00de\u00bd\u0082(0\u00ad*\u00fd\u00de\u00b8 \u00dc_\u00f7l\u001e\u00d1\u009cg\u0095\u0083\u00d7\u00b2X";
        int n2 = "\u0018\u00c1\u00a8\u0019~\u00c4\u00a8\u0087e\u00ef\u00e28cO5\u00adJ\u00ad=\u0014oJ\u00a76[*G\u00fb\u00f4\u008a\u00c7\u00fb>\u0018\u00b0F!}?\u00e1\u0083\u00b6\u00a4\u009f\u00f1\u00ba\u00cb@\u00cb\u00bb\u00a3S\u0097y]\u009d\u0087\u00f1o\u00c9b\u00ce\u00a7\u00b99\u0003\u0006\u00d2\u00af\u007fl\u00e4\u00156\u00c8\u00cc\u00ebX\u00e2~O\u00f2\u00f8\u0080Z\u0090 \u0004|\u00f9\u00cf\u00b2\u000f\u00eb\u00ab\n\u0005\u00caip\u00e5\u00d0%\u00f1hS\u00fcy=(5\u00a2\u00fd\u0007\u00b6\u00f2x\u001d V\u00cd\f\u00b4,\u0092:\u00bc_\u00b1F\u0013\u00cf2 ya/\u00bd*\u0097\u00d0\u00ccE\u008e\t3\u00b1\u007f%\u00fb\u00e9(W\u00da\u00b3\u00b6v\u008c\u0000V0\u00de\u0080>\u00a3\u009a\u00a6\u0012P\u00b1\u00c7W\u0088\u00b3\u00a6h\u00ec\u00ed\u001d\u00f9rB9\u00e8\u00ae\u0018-Q\u00d6\u00c8\tu\u00d1aL\u00c3&=\u009f\u00b3l\u0000\"O\u00a1}\u00ceg\u0003hbJ\u0014D\u009d\u001b3\u0001`\u00de\u009e\u00ce\u001c\u00b2\u008aF\u00ef\\w\u00e7\r\u00d1\u00f9\u00b1\u0019\u007f\u00ab\u00aaa\u00dc(\u00b5\u00c9\u0016\u00eb\u00c4\u00b3j\u00e6Uo\u0096\u00d2\u00de\u00c4(\u00f6X\u0092\u0012\u00cf0O\u00f9e\u0093\u0080\u0094\u00f1$RD\u000e\u00a3\u00baW\u0086\u0096\u00848\u00e6\u0013<Se\u00c4\u00b1\u0003\u00b6\t\u00de\u00bd\u0082(0\u00ad*\u00fd\u00de\u00b8 \u00dc_\u00f7l\u001e\u00d1\u009cg\u0095\u0083\u00d7\u00b2X".length();
        int n3 = 104;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ILog.calcString_1215(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                long cfr_ignored_0 = 0x5030D093B3F0E7E8L ^ l;
                SEPARATOR = "--------------------------------------------------------------";
                ILog.listOfString_2[6] = "java/lang/Void";
                ILog.listOfString_2[13] = "java/lang/Integer";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_568(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1215(byte[] byArray) {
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

    private static String calcString_1216(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2838;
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
            ILog.listOfString_1[n2] = ILog.calcString_1215(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1485(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ILog.calcString_1216(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1691(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1472(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 25;
            case 2 -> 62;
            case 3 -> 16;
            case 4 -> 23;
            case 5 -> 6;
            case 6 -> 0;
            case 7 -> 18;
            case 8 -> 46;
            case 9 -> 8;
            case 10 -> 47;
            case 11 -> 40;
            case 12 -> 57;
            case 13 -> 51;
            case 14 -> 28;
            case 15 -> 45;
            case 16 -> 10;
            case 17 -> 54;
            case 18 -> 42;
            case 19 -> 4;
            case 20 -> 38;
            case 21 -> 49;
            case 22 -> 61;
            case 23 -> 32;
            case 24 -> 2;
            case 25 -> 20;
            case 26 -> 22;
            case 27 -> 60;
            case 28 -> 34;
            case 29 -> 1;
            case 30 -> 43;
            case 31 -> 19;
            case 32 -> 29;
            case 33 -> 9;
            case 34 -> 35;
            case 35 -> 11;
            case 36 -> 41;
            case 37 -> 48;
            case 38 -> 17;
            case 39 -> 24;
            case 40 -> 27;
            case 41 -> 44;
            case 42 -> 63;
            case 43 -> 37;
            case 44 -> 15;
            case 45 -> 21;
            case 46 -> 59;
            case 47 -> 58;
            case 48 -> 14;
            case 49 -> 56;
            case 50 -> 50;
            case 51 -> 7;
            case 52 -> 55;
            case 53 -> 33;
            case 54 -> 26;
            case 55 -> 39;
            case 56 -> 30;
            case 57 -> 36;
            case 58 -> 52;
            case 59 -> 12;
            case 60 -> 5;
            case 61 -> 53;
            case 62 -> 31;
            default -> 13;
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
        ILog.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1181() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Jb\u0002=g)Vx\u0000a}=F{Kpz.@>\t|r;L~\u0002=Y3BV\nax=Qd\u0000a";
        objectArray[1] = "mgs\u000e\u0015`soiAWz`al\u0001\\;Kib=^vhta";
        objectArray[2] = "T\r \u0007H$_\u00021H5<L\u00058\u0001";
        objectArray[3] = "AU\u001969`]O\u001bj#tMLP{$gK\t\u0012w,rGI\u00196\u0002YA@";
        objectArray[4] = "KWf-[sU_|b\u0019iFQy\"\u0012(mSf)\u0019";
        objectArray[5] = "6RzJu~CrqEd1\"|zN`kV";
        objectArray[6] = Void.TYPE;
        ILog.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "yg\u007fjF7ygh6J8c,h(J-d]:q\u001a";
        objectArray[8] = "\u0017R;?N)\u000bH9cT=\u001bKrrS.\u001d\u000e0~[;\u0011N;?p3\u001fG9c";
        objectArray[9] = "`an$eM\u0015Ae+t\u0002hYv,}K\u0000";
        objectArray[10] = "3!-:2xF\u0001&5#7'\u000f->'mS";
        objectArray[11] = "\u007f4zXJ%a<`\u0017%\"g4uJ";
        objectArray[12] = "\u0007_,ZHer\u007f'UY*\u0013q,^]pg";
        objectArray[13] = Integer.TYPE;
        ILog.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "|t'g\u0014&\tT,h\u0005ihZ'c\u00013\u001c";
        objectArray[15] = "\u000f\\j5sB\u0004S{z\tF\u0017Rk5?B\u0000";
        objectArray[16] = "snAg\u0003%xaP(b+sjTr";
        objectArray[17] = "\u0001t\u0006gZ7\u0002u\u0003?`/;v\u0003\u007f\u0007>F5]~QF\u0006rAc\u0018;E,@5`";
        objectArray[18] = "8;?\u0004XH;::\\bXdjdg[F2~g\\\u000e^~|\u0003[\f];<8\u0017\u0005X;\u0004";
        objectArray[19] = "'NQ!o|i^\\\u001ehraAHb\u0006,*N\u001ad=~~T@\u001e?j+^E%jrg\\!";
        objectArray[20] = "^\u0007WoS6]\u0006R7i*\u001eB\fvi~\u001b\b\u0011hR+\u0003D\u0013\fU)\u0000\u0001S7\u0019 \u0005\u0001k";
        objectArray[21] = "\u001f\u0000_\u001f$\u001e^N\u000f\u0005K4b~s}pEOR[\u00161\u000b\u001fH";
        objectArray[22] = "zW2KW\t4G?t\u007f&\u001da\u000b2u-F\u0001(\u0004\u0001\t/O8\t";
        objectArray[23] = "O6\u0016\ffE\u001db\fV\u001c\u0005\u001b{$^f\u0017\u0013j\u0000Zf\u0005v6\u0006\\n\u001d\u001f8\rL$~Ji\u0018\u000e$E\u0006`\u001d\u000e\u001c";
        objectArray[24] = "\u00066f\u001aQ\u0006\u00057cBk\u0534<2j\u0012\t\u0018Ws$B\u0013w\u0005vj\u0003\u000fLPn&\u0001kFFb(\u001a\u0002HMrbyRFV2 B\u0000\u0012LhZ";
        objectArray[25] = "\b2kN~S\u000b3n\u0016DN_g*BD\u001bM=-I\u007fNUq/-xLV4o\u00164ES4W";
        objectArray[26] = "]T\u0001Ym\"\u0019\u001fPNR6\u0005^\u0010p<\u0007\u000b@\u000eZRl\u0018M\u0013T;b\u0013]Y7c0\u001bL\nV(!R\u001ba\u0006?$\bM\u0000M.m_&PM9/\u0001O^F)eb";
        objectArray[27] = "`u%^0<!;uD_\f\u0016\u001b\u0003f\u0012W`u%^0<!;uD";
        objectArray[28] = "/d\"BW\n~~z\u0001,\u0468\u0012'%\u001dV\u0012s$ \u0000\u001cq";
        objectArray[29] = "\u000b[\u0019K3\u000fJ\u0015IQ\\;y14h\u001a+0PBB>\u000b[\u0011\f\u0012$";
        objectArray[30] = "w=\t\u001cin%i\u0013F\u0013.#p?Gi21jcNvlrq\u0019_+m \f_Iwlv7\u0013@rlN";
        objectArray[31] = "\u0013Z\u001b}4\u0007R\u0014Kg[\"i,=\u001f`\\C\b\u001ft!\u0012\u0013\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "a\u0002Z\u001d86b\u0003_E\u000282G\u0000~;8kG\u0002En 'EfBl#b\u0005]\u000ee&b=";
    }

    private static Class calcClass_1062(long l, long l2) {
        Class<?> clazz = null;
        int n = ILog.calcInt_1472(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ILog.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3186(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3187(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3188(long l, long l2) {
        int n = ILog.calcInt_1472(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ILog.calcClass_1062(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ILog.calcClass_1062(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ILog.calcField_3186(clazz3, string2, clazz2)) != null) {
                    ILog.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ILog.calcField_3187(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ILog.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ILog.calcClass_1062(1163540407594487L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3186(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3187(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3188(long l, long l2) {
        int n = ILog.calcInt_1472(l, l2);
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
                clazz3 = ILog.calcClass_1062(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ILog.calcClass_1062(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ILog.calcMethod_3186(clazz, string, clazz2, n2, classArray2)) != null) {
                        ILog.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ILog.calcClass_1062(1163540407594487L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ILog.calcMethod_3187(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ILog.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ILog.calcClass_1062(1163540407594487L, 0L);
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

    private static MethodHandle calcMethodHandle_1062(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == '\u00f9' || c == 'i' || c == 'm') {
                field = ILog.calcField_3188(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ILog.calcMethod_3188(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1486(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ILog.calcMethodHandle_1062(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1692(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ILog.class, "calcObject_1485", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ILog.class, "calcObject_1486", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

