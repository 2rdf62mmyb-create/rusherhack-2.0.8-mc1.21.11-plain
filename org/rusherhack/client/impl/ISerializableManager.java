/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.impl.JsonSerializableUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ISerializableManager
implements IConfigManager {
    private final TreeMap<Configuration, ISerializable<?>> treeMap;
    private boolean boolValue;
    private final JsonSerializableUtil jsonSerializableUtil;
    private static boolean boolValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean saveConfig(Configuration configuration) {
        long l = longValue ^ 0x49BCAE6F3408L;
        boolean bl = ISerializableManager.isEnabled_750();
        ISerializableManager iSerializableManager = this;
        Object object = this = iSerializableManager.treeMap.get(configuration);
        if (bl) {
            if (object == null) {
                return (3 & 4) != 0;
            }
            object = this;
        }
        boolean bl2 = object.shouldSerialize(3 >> 2);
        if (bl) {
            if (bl2) {
                configuration.write((ISerializable<?>)this);
            }
            bl2 = true;
        }
        return bl2;
    }

    @Subscribe(priority=1)
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x7BBF3C982146L;
        ISerializableManager iSerializableManager = object2;
        Object object2 = object;
        object = iSerializableManager;
        ((ISerializableManager)object).load();
    }

    public void doConfiguration(Configuration object, boolean bl) {
        long l = longValue ^ 0x2A29460B7F30L;
        boolean bl2 = ISerializableManager.isEnabled_749();
        ISerializableManager iSerializableManager = object2;
        Object object2 = object;
        object = iSerializableManager;
        if (!bl2) {
            if (bl) {
                ((ISerializableManager)object).saveConfig((Configuration)object2);
            }
            ((ISerializableManager)object).treeMap.remove(object2);
        }
    }

    @Override
    public boolean reloadConfig(Configuration configuration) {
        long l = longValue ^ 0x342381FF79B7L;
        boolean bl = ISerializableManager.isEnabled_750();
        ISerializableManager iSerializableManager = this;
        Object object = this = iSerializableManager.treeMap.get(configuration);
        if (bl) {
            if (object == null) {
                return 3 >> 2;
            }
            object = this;
        }
        boolean bl2 = object.shouldSerialize(3 >> 2);
        if (bl) {
            if (bl2) {
                configuration.read((ISerializable<?>)this);
            }
            bl2 = true;
        }
        return bl2;
    }

    public ISerializableManager() {
        long l = longValue ^ 0x706C93CFF1DAL;
        ISerializableManager iSerializableManager = this;
        iSerializableManager.treeMap = new TreeMap(Comparator.comparingInt(Configuration::getLoadPriority).thenComparing(Configuration::getName).thenComparingInt(Object::hashCode));
        boolean bl = ISerializableManager.isEnabled_749();
        ISerializableManager iSerializableManager2 = this;
        this.jsonSerializableUtil = new JsonSerializableUtil();
        this.boolValue = 5 >> 3;
        ISerializableManager iSerializableManager3 = this;
        JsonConfigurationUtil.CONST_4221.subscribe(iSerializableManager3);
        ISerializableManager iSerializableManager4 = this;
        ISerializableManager iSerializableManager5 = this;
        iSerializableManager3.registerConfig(iSerializableManager4.jsonSerializableUtil, iSerializableManager5.jsonSerializableUtil);
        boolean bl2 = bl;
        if (bl2) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public void setBool_20(boolean bl) {
        ISerializableManager iSerializableManager;
        long l = longValue ^ 0x2F577567D5EBL;
        boolean bl2 = ISerializableManager.isEnabled_749();
        boolean bl3 = bl;
        ISerializableManager iSerializableManager2 = iSerializableManager = this;
        if (!bl2) {
            if (!iSerializableManager2.boolValue) {
                return;
            }
            long cfr_ignored_0 = 0x63B31A8C0C73C180L ^ l;
            JsonConfigurationUtil.CONST_4230.info("Saving configs...");
            iSerializableManager2 = iSerializableManager;
        }
        iSerializableManager2.treeMap.forEach((configuration, iSerializable) -> {
            block0: {
                long l = longValue ^ 0x51CC9433ACBL;
                ISerializable iSerializable2 = iSerializable;
                boolean bl2 = bl3;
                if (!iSerializable2.shouldSerialize(bl2)) break block0;
                configuration.write(iSerializable2);
            }
        });
    }

    @Override
    public void registerConfig(Configuration configuration, ISerializable<?> object) {
        long l = longValue ^ 0x645DFC3BA6F2L;
        ISerializableManager iSerializableManager = object2;
        Object object2 = object;
        object = iSerializableManager;
        ((ISerializableManager)object).treeMap.put(configuration, (ISerializable<?>)object2);
    }

    public JsonSerializableUtil getJsonSerializableUtil() {
        long l = longValue ^ 0x1D66A1F0A798L;
        ISerializableManager iSerializableManager = this;
        return iSerializableManager.jsonSerializableUtil;
    }

    @Override
    public void load() {
        long l = longValue ^ 0x2226805828FCL;
        long cfr_ignored_0 = 0x1E77FFD55722359CL ^ l;
        JsonConfigurationUtil.CONST_4230.info("Loading configs...");
        this.treeMap.forEach(Configuration::read);
        this.boolValue = 4 ^ 5;
    }

    @Override
    public void save() {
        long l = longValue ^ 0x7AF86D3A4591L;
        this.setBool_20(3 >> 2);
    }

    public static void setBool_21(boolean bl) {
        boolValue_1 = bl;
    }

    public static boolean isEnabled_749() {
        return boolValue_1;
    }

    public static boolean isEnabled_750() {
        boolean bl = ISerializableManager.isEnabled_749();
        return !bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(9070008678246039323L, -4732501444009196391L, MethodHandles.lookup().lookupClass()).calcLong_10(232513155831492L);
        long l = longValue ^ 0xF3EF5E6788EL;
        listOfObject = new Object[49];
        listOfString_2 = new String[49];
        ISerializableManager.doVoid_401();
        map = new HashMap(13);
        ISerializableManager.setBool_21(false);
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
        String string = "\u00cb\u007f\u00db\u00c5\u00ad\u00ad2\u0085J\u00a2H;k\u0089\u001b\u00eb}\u0083\u00e6\u0001l+a\u00f6%(7N\u00d4\u00e8\u00d1w\u000bE2_2\u00e3\u00ae\u00b60*\u0083b\u00d4F\u00b1~\u00b4\u00fd\u008eY\u00b1\u00bdi\u00c3Cy\u00d2\u00f2\u00af]\u00c9\u00a0w\u000bC\u0094\u00d2\u0092\u001b\u00e5\u00fe0\u00be\u000e'\u0019\u00ebn\u001d\u00bf\u0094\u00e8\u0097x\u00f9(V";
        int n2 = "\u00cb\u007f\u00db\u00c5\u00ad\u00ad2\u0085J\u00a2H;k\u0089\u001b\u00eb}\u0083\u00e6\u0001l+a\u00f6%(7N\u00d4\u00e8\u00d1w\u000bE2_2\u00e3\u00ae\u00b60*\u0083b\u00d4F\u00b1~\u00b4\u00fd\u008eY\u00b1\u00bdi\u00c3Cy\u00d2\u00f2\u00af]\u00c9\u00a0w\u000bC\u0094\u00d2\u0092\u001b\u00e5\u00fe0\u00be\u000e'\u0019\u00ebn\u001d\u00bf\u0094\u00e8\u0097x\u00f9(V".length();
        int n3 = 40;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ISerializableManager.calcString_266(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ISerializableManager.listOfString[1] = "\u00bc\u00a3\u00be\u009e\u00b4\u0081V\u00f7q\u0083\u009d\u00ab!'\u00f3\u00a4\u0087\u00d6.\u009c\u00e3\u0094b\u00d0";
                ISerializableManager.listOfString_2[2] = "java/lang/Void";
                ISerializableManager.listOfString_2[6] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_188(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_266(byte[] byArray) {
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

    private static String calcString_267(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x678D;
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
            ISerializableManager.listOfString_1[n2] = ISerializableManager.calcString_266(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_449(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ISerializableManager.calcString_267(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_484(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_430(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 58;
            case 2 -> 9;
            case 3 -> 33;
            case 4 -> 25;
            case 5 -> 53;
            case 6 -> 59;
            case 7 -> 3;
            case 8 -> 51;
            case 9 -> 60;
            case 10 -> 52;
            case 11 -> 1;
            case 12 -> 57;
            case 13 -> 27;
            case 14 -> 43;
            case 15 -> 26;
            case 16 -> 30;
            case 17 -> 46;
            case 18 -> 55;
            case 19 -> 24;
            case 20 -> 48;
            case 21 -> 17;
            case 22 -> 41;
            case 23 -> 18;
            case 24 -> 63;
            case 25 -> 22;
            case 26 -> 0;
            case 27 -> 12;
            case 28 -> 7;
            case 29 -> 5;
            case 30 -> 50;
            case 31 -> 39;
            case 32 -> 62;
            case 33 -> 20;
            case 34 -> 54;
            case 35 -> 37;
            case 36 -> 56;
            case 37 -> 36;
            case 38 -> 28;
            case 39 -> 2;
            case 40 -> 35;
            case 41 -> 21;
            case 42 -> 10;
            case 43 -> 34;
            case 44 -> 29;
            case 45 -> 13;
            case 46 -> 38;
            case 47 -> 15;
            case 48 -> 4;
            case 49 -> 16;
            case 50 -> 11;
            case 51 -> 14;
            case 52 -> 32;
            case 53 -> 47;
            case 54 -> 6;
            case 55 -> 8;
            case 56 -> 44;
            case 57 -> 61;
            case 58 -> 49;
            case 59 -> 23;
            case 60 -> 31;
            case 61 -> 42;
            case 62 -> 19;
            default -> 45;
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
        ISerializableManager.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_401() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " =W\u0004['<'UXA3,$\u001eIF *aU\\L<;au\\L<;\rEY";
        objectArray[1] = "\u00187+:t\u0018\u00138:u\u0015\u0016\u00183>/";
        objectArray[2] = Void.TYPE;
        ISerializableManager.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "pT\u0004OL{n\\\u001e\u0000!awE\u0013\\\u0003zuG";
        objectArray[4] = "ot\u0005\u001cHKq|\u001fS\u0000Kkv\u0007\u0014\tP+A\u001c4\bJC`\u001d\u001e\u0012Wj{";
        objectArray[5] = "p\u0012\u0010X\u0004Zl\b\u0012\u0004\u001eN|\u000bY\u0015\u0019]zN\u0004\u0013\u0002[v\u000e\u0010X%Jk\u0014\u001e\u0018\u0011";
        objectArray[6] = Boolean.TYPE;
        ISerializableManager.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "ep\u0005\u001b\b\u0010yj\u0007G\u0012\u0004iiLV\u0016\fol\u0016\u001b\u0013\bznL\u00ce";
        objectArray[8] = "VN\u0017G$5VN\u0000\u001b(:L\u0005\u0000\u0005(/KtR\\x";
        objectArray[9] = "Io:BZ\u0016Uu8\u001e@\u0002Evs\u000fD\nCs)BA\u000eVqs\u0230";
        objectArray[10] = "^RY8al@ZCw)lZP[0 w\u001auZ7,m]\\A";
        objectArray[11] = "Q$M\u000542M>OY.&]=\u0004H*.[8^\u0005\u0419";
        objectArray[12] = "\u001f=\u000eIE\u0013\u0003'\f\u0015_\u0007\u0013$G\u0004[\u000f\u0015!\u001dIV\u0016\u0019a\n\bY\u0000\u0019(G$X\b\u0016&\u000e\u0012E\u0007\u0004&\u0006\t";
        objectArray[13] = "\u0004\u0001\u001de]\u001d\u0018\u001b\u001f9G\t\b\u0018T(@\u001a\u000e]\t.]\u0001\n\u001f\u00131JF\" \u001f9F\t\u0007\u001a\u0000*M\u0004\u000e";
        objectArray[14] = "\u0000\u0004W 1W\u001e\fMoKP\u000f\u0000l o";
        objectArray[15] = "SBH\u0003_*OXJ_E>_[\u0001NA6Y^[\u0003D2L\\\u0001_H1XU]\u0003\u0240";
        objectArray[16] = "\u000bUFA\u0016]\u0000ZW\u000ekE\u0013]^G";
        objectArray[17] = "\u0013\u000f#\u0004\u001d8\u000f\u0015!X\u0007,\u001f\u0016jI\u0000?\u0019S(E\b*\u0015\u0013#\u0004#\"\u001b\u001a!X";
        objectArray[18] = "kO\u0013e\u0010[uG\t*X[oM\u0011mQ@/l\fGQ@r[\baL";
        objectArray[19] = "@J\u0016\u0005\u000b\n\\P\u0014Y\u0011\u001eLS_H\u0015\u0016JV\u0005\u0005\u0010\u0012_T_Y\u001c\u0011K]\u0003\u0005\u0558";
        objectArray[20] = "Rd\u0014CkcXh\rUS}V$o\u00069-Z1\u0002\u0007bsVXVUlsR5W\u000e2\u007f;";
        objectArray[21] = "Zz\u0019j1I\u0004vY\u0012(\t\tfIh2\u001e\u000e\u001d\u001bxl\u0015\np\u001a#2\u0019c$^vjL\u001d'Ci5t";
        objectArray[22] = "a0r'\u0007#+#dzhg<#u@Y'm6z$\u0007t5p\u0019y\u0014yhrgz\tf7J";
        objectArray[23] = "\\%\u0002_%KT$\u001bXB\u019b0q\u0019]?\u0014@u\u000e\tzwZc[\u001a!\u0007^t\u000f_B";
        objectArray[24] = "*\u001dxn{jpMno\u0017;'\u001ad\u0004}\"{\t`ty5/L\u0003=k>xL}>v!'t";
        objectArray[25] = "\f\u00055n%CRVm(F\\]Xtv*|PEh{\"FOR\t.>BOPvi>HR?5j#UR@rj)H=";
        objectArray[26] = "t \u001es556\"\bqL8HnTu+>0/\u0007'7Qvh\u0003}#)7;QaL";
        objectArray[27] = "?\u0014[@@W{\u0016HY:\u0505\u0000\u0018MPPE0B\u001dFQ";
        objectArray[28] = "J)C%G\u0016\b+U'>\u0403vgTsT\u0015\u0006i@3\u0004";
        objectArray[29] = "\rJI(v\u0005\u0007FP>N\u000e\t\u0013U*#t]\u001c\r5'\u0019\\GS9NM\u000eIS=#LU\u0017_T";
        objectArray[30] = "A\u0004sKa\u0015\u0006\u0004fZ\\V\u001b\tec;O\u0003\ryI:E{[gNaWDXs\u0010;*A\u0004sKa\u0015\u0006\u0004fZ\\";
        objectArray[31] = "\u0014?|+QH\u00154tr6\u01c6(8fsDMW\u007ffyY\"\u0011xz/\u000e\\\u0012eep6";
        objectArray[32] = "];\u0003Z BW7\u001aL\u0018]S}5OsS4l\u0002VdWRd\u001bEg3\r{\u001c\u001f M\u000ef\u0003@\u0018";
        objectArray[33] = "\u00198 u*\u0002[:6wS\u0421%t*y!\tZ3*s<f";
        objectArray[34] = ",0)\f<On2?\u000eE\u00e8\u0010|#\u00007Do;#\n*+";
        objectArray[35] = "`\u0013\u000b<\u0011x\"\u0011\u001d>hx;\n\u0015UQ`8ZA+R}'\u0005y";
        objectArray[36] = "\u0007\u0002\u0013<L\u001fC\u0000\u0000%6\u05278\\\u000blN\u0003\u0005\u0002\u0007,";
        objectArray[37] = "\u0018AYzPt_ALkm EDQp\u0017*DNh\u007f\u0011K\u0018^Y\"\bzL^L&mqBQJ$R6BD[\u0019";
        objectArray[38] = "=9\u0019\u001e%I3/\u0015\f\u001d\u0255T>\u0011X`\u0013$:\u0006\f%p>,S\u001f~\u0000:;\u0007Z\u001d";
        objectArray[39] = "Uy},\u0005$\u0012yh=8g\u000ftk\u0004_~\u0017pw.^t.\u007fqO\u0002d\u001f\"h~Vd\n&\ruXk\f$22X~\u001d\u0019";
        objectArray[40] = "\u001apT\u000f1\u0004XrB\rH\u001bO~K-/\u0006HaIfx\u001aMgIX2\t[:&Z0\u0005ToY\u001d0\u000fI\u0000";
        objectArray[41] = "\u0015\u001b\u001c*rj\u0014\u0010\u0014s\u0015\u03db)\u001c\u0006rgoV[\u0006xz\u0000";
        objectArray[42] = "M\u001b\u001e.b\u0012\u000f\u0019\b,\u001b\u01aeqW\u0014\"i\u0019\u000e\u0010\u0014(tvH\u0017\b~#\bK\n\u0017!\u001b";
        objectArray[43] = "dG\u007f)%xnKf?\u001dqp\u0007\u0004lw6l\u0012im,h`{=?\"hd\u0016<d|d\rBnj|``C54p\t";
        objectArray[44] = "'p\r\u0015jxmc\u001bH\u00059mk\u001a\u001f\u0005w-6\u001a\u0011a)~n\\r<:s3^\f?'llf";
        objectArray[45] = "Fy7\f\u0015t\u0004{!\u000el\u00ccz5=\u0000\u001e\u007f\u0005r=\n\u0003";
        objectArray[46] = "Xs-\u0014@,\u001aq;\u00169\u02c3djc\u0006Ep\u0015`o\u001fS";
        objectArray[47] = "a?PY.7#=F[W\u03b5]sZU%<\"4Z_8Sd3F\to-g.YVW";
        Object[] objectArray2 = objectArray;
        objectArray[48] = ".C1\t\u0018<lA'\u000ba\"\u007f\\\"\u001b\u001d5hx$\u0006\u000f9}3s\u001a\n?}\r9\t\u001cb\u0012\u0002y\\\u001d;v\\*\u0004[X+O'YY&(R8\u0006a";
    }

    private static Class calcClass_357(long l, long l2) {
        Class<?> clazz = null;
        int n = ISerializableManager.calcInt_430(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ISerializableManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1071(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1072(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1073(long l, long l2) {
        int n = ISerializableManager.calcInt_430(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ISerializableManager.calcClass_357(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ISerializableManager.calcClass_357(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ISerializableManager.calcField_1071(clazz3, string2, clazz2)) != null) {
                    ISerializableManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ISerializableManager.calcField_1072(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ISerializableManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ISerializableManager.calcClass_357(133180525069862L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1071(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1072(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1073(long l, long l2) {
        int n = ISerializableManager.calcInt_430(l, l2);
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
                clazz3 = ISerializableManager.calcClass_357(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ISerializableManager.calcClass_357(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ISerializableManager.calcMethod_1071(clazz, string, clazz2, n2, classArray2)) != null) {
                        ISerializableManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ISerializableManager.calcClass_357(133180525069862L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ISerializableManager.calcMethod_1072(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ISerializableManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ISerializableManager.calcClass_357(133180525069862L, 0L);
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

    private static MethodHandle calcMethodHandle_357(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'V' || c == 'E' || c == 'D' || c == 'A') {
                field = ISerializableManager.calcField_1073(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ISerializableManager.calcMethod_1073(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_450(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ISerializableManager.calcMethodHandle_357(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_485(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ISerializableManager.class, "calcObject_449", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ISerializableManager.class, "calcObject_450", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

