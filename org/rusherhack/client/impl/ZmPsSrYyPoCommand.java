/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.util.Util;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class ZmPsSrYyPoCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor
    @CommandExecutor.Argument(value={"subfolder"})
    private String calcString_697(Optional<String> object) {
        Iterator<File> iterator;
        String string;
        long l;
        block7: {
            block6: {
                l = longValue ^ 0x553A6869E3D1L;
                string = MobEffectInstanceUtil.getString();
                ZmPsSrYyPoCommand zmPsSrYyPoCommand = iterator;
                iterator = object;
                object = zmPsSrYyPoCommand;
                if (string == null) break block6;
                if (!((Optional)((Object)iterator)).isEmpty()) break block7;
                Util.method_668().method_672(JsonConfigurationUtil.CONST_4224);
            }
            long cfr_ignored_0 = 0x7BB3B442669D886FL ^ l;
            return "Opened folder";
        }
        block0: for (Object object2 : Set.of(new File(JsonConfigurationUtil.CONST_4224, (String)((Optional)((Object)iterator)).get()), Configuration.CONFIG_DIRECTORY.resolve((String)((Optional)((Object)iterator)).get()).toFile(), new File(Globals.Minecraft.gameDirectory, (String)((Optional)((Object)iterator)).get()))) {
            do {
                File file = object2;
                boolean bl = ((File)object2).exists();
                if (string != null) {
                    if (!bl) continue block0;
                    bl = file.isDirectory();
                }
                if (!bl) continue block0;
                Util.method_668().method_672(file);
                long cfr_ignored_1 = 0x4BFE00599991F407L ^ l;
                object2 = "Opened folder";
            } while (string == null);
            return object2;
        }
        long cfr_ignored_2 = 0x22F54E9760561BBBL ^ l;
        return "Folder does not exist";
    }

    public ZmPsSrYyPoCommand() {
        long l = longValue ^ 0x642EDD4006F3L;
        ZmPsSrYyPoCommand zmPsSrYyPoCommand = this;
        long cfr_ignored_0 = 0x4D14F2C0A7B7581CL ^ l;
        long cfr_ignored_1 = 0x67D29CF397B46F45L ^ l;
        super("openfolder", "Opens a folder to the rusherhack directory");
        String[] stringArray = new String[3 >> 1];
        long cfr_ignored_2 = 0xFD33DB3D3D02ABEL ^ l;
        stringArray[2 & 5] = "folder";
        zmPsSrYyPoCommand.addAliases(stringArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ZmPsSrYyPoCommand.longValue = VectorUtil.calcUtil3_2(8573102036396746548L, 8120688543626570289L, MethodHandles.lookup().lookupClass()).calcLong_10(233880825678203L);
                ZmPsSrYyPoCommand.listOfObject = new Object[43];
                ZmPsSrYyPoCommand.listOfString_2 = new String[43];
                ZmPsSrYyPoCommand.doVoid_750();
                ZmPsSrYyPoCommand.map = new HashMap<K, V>(13);
                var0 = ZmPsSrYyPoCommand.longValue ^ 73656858676848L;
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
                var6_5 = "8T-\u0081\u0001\u0019\u0094\u000b3\u00c6\u00b8\u00d9p\u00d1\u00f7\u00f4\u00e8\u0092\u0005\u00de\u00bc)\u00dc/7C\u0089\u00a2wo\u0002\u0019P\n\u00bdN\u00c5m\u0017\u00b3F\u00c1C[\u00c3Um\u00c5\u00bb=\u0019uS\u00d3\u008e\u00d4Tp\u0081\u0093G\u00f3\u00d3x\u0093$\u00a9v\u00b7on\u00ce]\u00a2feJ\u00d8\u00ca\n\n\u0099\u00ab\u0013\u001d\u0017\u0087\u00e2\u00f2\u009bX\u00d7P\u00b7\u00de\u0086\u001e\u0002m\u00a6 \\\u00cbh\u0084J\u00d6\u00fd\u00b3\u00feTs\u00ce(\u001c\u00b1\u0092y2\u00d9\u00f2-\u0086\u00e2\u00ddF]<8\u009f\u0094\u008e\u00ba`\u00d1\u0016F\u00f1\u0018V\u00e7\u00ce`\u00e3\u00eeQ\u00fe\u008b\u0003\u00b1!\u00f0\u00a4I\u0010>\u0091m\u001e\u00b2 \u0081z\u00ab\u0004\u00dd\u00cad\u008f{\r";
                var8_6 = "8T-\u0081\u0001\u0019\u0094\u000b3\u00c6\u00b8\u00d9p\u00d1\u00f7\u00f4\u00e8\u0092\u0005\u00de\u00bc)\u00dc/7C\u0089\u00a2wo\u0002\u0019P\n\u00bdN\u00c5m\u0017\u00b3F\u00c1C[\u00c3Um\u00c5\u00bb=\u0019uS\u00d3\u008e\u00d4Tp\u0081\u0093G\u00f3\u00d3x\u0093$\u00a9v\u00b7on\u00ce]\u00a2feJ\u00d8\u00ca\n\n\u0099\u00ab\u0013\u001d\u0017\u0087\u00e2\u00f2\u009bX\u00d7P\u00b7\u00de\u0086\u001e\u0002m\u00a6 \\\u00cbh\u0084J\u00d6\u00fd\u00b3\u00feTs\u00ce(\u001c\u00b1\u0092y2\u00d9\u00f2-\u0086\u00e2\u00ddF]<8\u009f\u0094\u008e\u00ba`\u00d1\u0016F\u00f1\u0018V\u00e7\u00ce`\u00e3\u00eeQ\u00fe\u008b\u0003\u00b1!\u00f0\u00a4I\u0010>\u0091m\u001e\u00b2 \u0081z\u00ab\u0004\u00dd\u00cad\u008f{\r".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = ZmPsSrYyPoCommand.calcString_698(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00a9\u001f\u00cc\u0016\u00a5QX\u00a2\u0092o\u00a2\u009d\u001a%\u00a9\u00c0UR\u00bb)^\u0018\u008cJ\u0018$M\u00d8w[o\u00d9\u0084\u00f8\t\u0081cbg\u00f0Yk\u00c7~\u0081\u00f1\u00f6e]";
                    var8_6 = "\u00a9\u001f\u00cc\u0016\u00a5QX\u00a2\u0092o\u00a2\u009d\u001a%\u00a9\u00c0UR\u00bb)^\u0018\u008cJ\u0018$M\u00d8w[o\u00d9\u0084\u00f8\t\u0081cbg\u00f0Yk\u00c7~\u0081\u00f1\u00f6e]".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = ZmPsSrYyPoCommand.calcString_698(var10_9).intern();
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
        ZmPsSrYyPoCommand.listOfString = var9_3;
        ZmPsSrYyPoCommand.listOfString_1 = new String[6];
        ZmPsSrYyPoCommand.listOfString_2[2] = "java/lang/Void";
        ZmPsSrYyPoCommand.listOfString_2[7] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_354(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_698(byte[] byArray) {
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

    private static String calcString_699(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45D5;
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
            ZmPsSrYyPoCommand.listOfString_1[n2] = ZmPsSrYyPoCommand.calcString_698(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_910(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ZmPsSrYyPoCommand.calcString_699(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1030(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_909(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 35;
            case 2 -> 31;
            case 3 -> 9;
            case 4 -> 47;
            case 5 -> 57;
            case 6 -> 7;
            case 7 -> 30;
            case 8 -> 15;
            case 9 -> 17;
            case 10 -> 16;
            case 11 -> 32;
            case 12 -> 28;
            case 13 -> 39;
            case 14 -> 21;
            case 15 -> 63;
            case 16 -> 11;
            case 17 -> 26;
            case 18 -> 38;
            case 19 -> 18;
            case 20 -> 46;
            case 21 -> 60;
            case 22 -> 59;
            case 23 -> 33;
            case 24 -> 49;
            case 25 -> 51;
            case 26 -> 61;
            case 27 -> 20;
            case 28 -> 24;
            case 29 -> 43;
            case 30 -> 27;
            case 31 -> 53;
            case 32 -> 40;
            case 33 -> 52;
            case 34 -> 8;
            case 35 -> 10;
            case 36 -> 50;
            case 37 -> 54;
            case 38 -> 19;
            case 39 -> 4;
            case 40 -> 2;
            case 41 -> 44;
            case 42 -> 5;
            case 43 -> 58;
            case 44 -> 62;
            case 45 -> 6;
            case 46 -> 3;
            case 47 -> 56;
            case 48 -> 37;
            case 49 -> 0;
            case 50 -> 34;
            case 51 -> 14;
            case 52 -> 25;
            case 53 -> 36;
            case 54 -> 48;
            case 55 -> 13;
            case 56 -> 12;
            case 57 -> 1;
            case 58 -> 22;
            case 59 -> 23;
            case 60 -> 42;
            case 61 -> 55;
            case 62 -> 41;
            default -> 29;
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
        ZmPsSrYyPoCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_750() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "cn\bLvg\u007ft\n\u0010lsowA\u0001k`i2\f\ri\u007fmr\u000bLEp\u007fh\u001d\u0003gfOs\u0002\u000fe|h";
        objectArray[1] = "Znz>:\u0003/Nq1+LRVb6\"\u0005:";
        objectArray[2] = Void.TYPE;
        ZmPsSrYyPoCommand.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u001e\u0002K\r\u001em\u0002\u0018IQ\u0004y\u0012\u001b\u0002@\u0000q\u0014\u001eX\r\u03a8";
        objectArray[4] = "FSN2\u00102M\\_}m*^[V4";
        objectArray[5] = "\u0000y-]0\u0018\u001cc/\u0001*\f\f`d\u0010.\u0004\ne>]+\u0000\u001fgd\u00c9";
        objectArray[6] = "\u0014\u00004`\rv\u0011O\u0004hOz";
        objectArray[7] = Boolean.TYPE;
        ZmPsSrYyPoCommand.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "P\u0006t\u0006\"iN\u000enI_yN";
        objectArray[9] = "=P^^H?6_O\u0011)1=TKK";
        objectArray[10] = "P\f$){;L\u0016&ua/\\\u0015mde'Z\u00107)h>VP hg(V\u0019mDf Y\u0017$r{/K\u0017,i";
        objectArray[11] = "z-R\u001f\u0013?y#\n\u0018T=ubt\u001fI9";
        objectArray[12] = " @n\u0000qI<Zl\\k],Y'MoU*\\}\u0000bL&\u001c|ZjP<\u001cfLiY,Fz\u0000SP.Kl\\NY<AhIf";
        objectArray[13] = "\ts08F\u0015\u0017{*w!\u0014\u0006`'-\u0007\u0012";
        objectArray[14] = "\u0003\u0006h/uG\u0003\u0006\u007fsyH\u0019M\u007fmy]\u001e<-4.";
        objectArray[15] = "qT{\u0000q\u0010qTl\\}\u001fk\u001flB}\nln>\u001b*]|]n]o&.\u00047";
        objectArray[16] = "]vZ2N\u0017AlXnT\u0003Qo\u0013\u007fP\u000bWjI2\u0463";
        objectArray[17] = "aH&\u0004\u0006o}R$X\u001c{mQoI\u0018skT5\u0004\u001dw~Vo\u035d";
        objectArray[18] = "\u0002>\u0019h\u0010c\u0002>\u000e4\u001cl\u0018u\u000e*\u001cy\u001f\u0004\\sL";
        objectArray[19] = "\u001e\n:{\u0019[\u0000\u0002 4x^\u0000\u0002#tVB";
        objectArray[20] = "^e\fSJeB\u007f\u000e\u000fPqR|E\u001eTyTy\u001fSY`X9,\u0011WrP{\u0018";
        objectArray[21] = "$j2;O\u001b$j%gC\u0014>!%yC\u00019Pu$\u0012";
        objectArray[22] = "\u0014L<\u0007e=V\u0007'\u0004\u001a\u020e/\f=\u0010j,\u0010S'\u0019fP";
        objectArray[23] = "\u0012=\u001a\\mf\t.@-4v\u001d\u000b@L4a\u001c9$V?y\u001a>]\u0014#aqx\u001dR6#\u001bs^Jf\u001a";
        objectArray[24] = "F'\u001eIs\u0003\u0004\"\u001eS\u001a\u0003\n>\u0017WanG4\u0007\u0011h\f\u001an\u0010J\u001a";
        objectArray[25] = "}mK\u001aS\u001b=k\t[j\u0006.\u0016\f\u0006WZ+wK\u0005T\u0011@(^WQ\n!o]T\u001aa~z\u000fQ\u0001\u00009y\f\u001aj\\;oBS\u0010\u001c=-\u0003j";
        objectArray[26] = "uA3T`w#\u000e?X\u0000\u0002\r6@dO\u001e\u00061ThK\u0015\r*_%?46\u0010eU=+q\b";
        objectArray[27] = "\r[\u0012R5r\u000fDUJ^~Uh\u000fV3\u0002\u000e^\u001cP7oL[\u001cJ^";
        objectArray[28] = "\u000eT\u0015zer\u000fJ\u0004<\u0014#>\u001f\u0017+ds\u0001@\r\"h\u000f\u0004X\u00032h0[B\n>\u0014";
        objectArray[29] = "e\tmzMpg\u0016*b&z7\u000fv~XmZNlsV|e\u0011vzZ\u0000e\tmzMpg\u0016*b&";
        objectArray[30] = "0h\t}n\u0014j:E$\u000bHlwD@5B<<S!rA?w8";
        objectArray[31] = "^!DqJfK L1 }Z1\u001dlLO\tsM\u000bI|\r3@zKuUs}";
        objectArray[32] = "\u00119^AkI\u0004%GF\u0012\u029f{`\\Yp\u001e\u0016\"YYj";
        objectArray[33] = "\u0000t;a\r\u0016Bq;{d\u001aG@(y\t\u0010@k3rdFWgsq\u0006\u001b\rp(\u0003";
        objectArray[34] = "+[\r&3!$]^,Tp@\n\u0018q.i%\u000eU25\u0019+\u001dU:$|/P\u0016!T";
        objectArray[35] = "lHE\u007f\b~nA\u001d?5jhP\u001ffYX;\u0013E\u0001\twwN\u0016lKrwT\u007f;\fpn\u0015\u00150Oh>,";
        objectArray[36] = "\u001c g\f\u001afAr*\tg9\u001dbW]\u000bkKu6\u001a\bh\u0000\u001e";
        objectArray[37] = "GJ*kz)\u001a\u0018gn\u0007xP9\u007f|{h+Iqo=kI\u0014+xf\u0019";
        objectArray[38] = "\u001e\u001aa2\u0019VDH-k|\fF\u000e\u0016b\f\u0010/H;dF\u001eM\u0015as\u001dl";
        objectArray[39] = "`G+R\u0007^ Ai\u0013>E!Q(KBC'<cM\u000f\u00198\u00069\u001fC@]";
        objectArray[40] = "\u001e\u0011%dpG\bD>#\u001fH\u0018-7bxRMI>|`P";
        objectArray[41] = "\u001b\u0004\u001e\u0010,u\u001b\u001e\u000b\u000bO\u02a1!Z\u001d\u0013?1\u001e\u0005\u0007\u001a3M\u001b\u001d\t\n3rD\u0007\u0000\u0006O";
        Object[] objectArray2 = objectArray;
        objectArray[42] = ")]FN)\u0013 C^L\u0017\u0019%JE]@Nz\u0016\u001e1+\u000f6EH\\i\n6_";
    }

    private static Class calcClass_665(long l, long l2) {
        Class<?> clazz = null;
        int n = ZmPsSrYyPoCommand.calcInt_909(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ZmPsSrYyPoCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1995(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1996(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1997(long l, long l2) {
        int n = ZmPsSrYyPoCommand.calcInt_909(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ZmPsSrYyPoCommand.calcClass_665(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ZmPsSrYyPoCommand.calcClass_665(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ZmPsSrYyPoCommand.calcField_1995(clazz3, string2, clazz2)) != null) {
                    ZmPsSrYyPoCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ZmPsSrYyPoCommand.calcField_1996(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ZmPsSrYyPoCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ZmPsSrYyPoCommand.calcClass_665(646433277036153L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1995(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1996(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1997(long l, long l2) {
        int n = ZmPsSrYyPoCommand.calcInt_909(l, l2);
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
                clazz3 = ZmPsSrYyPoCommand.calcClass_665(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ZmPsSrYyPoCommand.calcClass_665(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ZmPsSrYyPoCommand.calcMethod_1995(clazz, string, clazz2, n2, classArray2)) != null) {
                        ZmPsSrYyPoCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ZmPsSrYyPoCommand.calcClass_665(646433277036153L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ZmPsSrYyPoCommand.calcMethod_1996(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ZmPsSrYyPoCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ZmPsSrYyPoCommand.calcClass_665(646433277036153L, 0L);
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

    private static MethodHandle calcMethodHandle_665(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == 'y' || c == 'a' || c == '\u00d3') {
                field = ZmPsSrYyPoCommand.calcField_1997(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ZmPsSrYyPoCommand.calcMethod_1997(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_911(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ZmPsSrYyPoCommand.calcMethodHandle_665(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1031(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ZmPsSrYyPoCommand.class, "calcObject_910", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ZmPsSrYyPoCommand.class, "calcObject_911", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

