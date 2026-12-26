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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.BDYDBCHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class NBBICommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor
    private String getString() {
        Minecraft class_3102;
        long l;
        block4: {
            block5: {
                block3: {
                    String string;
                    block2: {
                        l = longValue ^ 0x7EE3F54F5209L;
                        string = yawCommand.getString();
                        class_3102 = Globals.Minecraft;
                        if (string == null) break block2;
                        Minecraft MonsterRoomFeature = class_3102;
                        if (MonsterRoomFeature.level == null) break block3;
                        class_3102 = Globals.Minecraft;
                    }
                    if (string == null) break block4;
                    Minecraft SaveAllCommand = class_3102;
                    if (SaveAllCommand.player != null) break block5;
                }
                long cfr_ignored_0 = 0x68385BBE5490D89BL ^ l;
                throw new ValidationException("You must be in-game to use this command.");
            }
            class_3102 = Globals.Minecraft;
        }
        class_3102.keyboardHandler.method_1455(BDYDBCHudElement.bDYDBCHudElement.getString());
        long cfr_ignored_1 = 0x19D19EE1E6CD828L ^ l;
        return "Copied coords to clipboard";
    }

    public NBBICommand() {
        long l = longValue ^ 0x64126CF2AE10L;
        NBBICommand nBBICommand = this;
        long cfr_ignored_0 = 0x65E3EFB7D101AE91L ^ l;
        long cfr_ignored_1 = 0x798BD2013398D0E3L ^ l;
        super("coords", "Copy your current coords to your clipboard");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x63C34281A85EEF7AL ^ l;
        stringArray[5 >> 3] = "pos";
        long cfr_ignored_3 = 0x12FBAF9C1D4115C9L ^ l;
        stringArray[5 >> 2] = "position";
        long cfr_ignored_4 = 0x1230F650D5D3271AL ^ l;
        stringArray[2] = "coordinates";
        nBBICommand.addAliases(stringArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                NBBICommand.longValue = VectorUtil.calcUtil3_2(1452327274628494699L, 2984478096195615800L, MethodHandles.lookup().lookupClass()).calcLong_10(130206278796601L);
                NBBICommand.listOfObject = new Object[28];
                NBBICommand.listOfString_2 = new String[28];
                NBBICommand.doVoid_543();
                NBBICommand.map = new HashMap<K, V>(13);
                var0 = NBBICommand.longValue ^ 113125138295225L;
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
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "\u00f84\u00cf\u0012\u00cf\u0091\u00a0\u00c8\u00bd\u001c\u00c8\u00fd\u00f6|\u0090\u0080\u0018\u00cb\u00a8W\u001e\u00d8_\u00c22\u00af\u0084\ryn\u00dc\u00af!C\u0094%\u001cl\u00f0\u009b+P:\u00af\u00ae\t\u00f6\u00d3\u00b6\u00e8\u009b.\u00dd\u0011\u00d7F\u00bdx\u0081\u000f\u0001\u00a9+Q>\u00c4\u0017\u00d1\u00be\u0003r\u00bd2^-\u0019\u00ad1~\t\u00aeE\u009cR\u009f\n\u00e9\u00ec\u0089\u00d7\u0014T\u00c7,\u00bf\u00fc\u0015\u0001\u00838\u00d1\u0018\u0085\u00af\u00f4\u00a1\r\u00df\u0002\u0016\u00b8;\u001c%!\u008d\u0002\u000f3\u0087\u00b6x0b\u0099\u00af\u00a4\u0006\u001e\u00d2\u0098\u00a2>\u0000\u00b9o\u00c4\u00a6\u00da]\u00b5\u0094',\u00bb;\u00b1\u00c4\\\r\u00a3\u0097\u00f29UT&\u00bc5`\u00ef\u00aa\u00ae\u0091\u00bb\u00951\u0088\u00bfXnP\u0096\u00d0\u00e2\u001f\u008c\u00f9Z\u00a6\u00ccX\u00a8\u0081\u009a\u00ce\u00e3\u00f8\u00a2q\u00a0\u00d4\u0006\u00a8\u00cb\u0016t\u00ef\u009b\u0010\u0080>1\u00b09\u00b1\u00da\u001bB\u00a1\u00bf\u00d8\u00df\u0081\u00c9_\u0001yRN\u001c\u001b\u009d+\u00de\u009f\u00f5\u0005{W\u0094*\u00eb\u00fe+,\u00ee\u00be\\\u0002O\u00dc.\u008dw0f\u0017\u00a7\u00feW\u00e5";
                var8_6 = "\u00f84\u00cf\u0012\u00cf\u0091\u00a0\u00c8\u00bd\u001c\u00c8\u00fd\u00f6|\u0090\u0080\u0018\u00cb\u00a8W\u001e\u00d8_\u00c22\u00af\u0084\ryn\u00dc\u00af!C\u0094%\u001cl\u00f0\u009b+P:\u00af\u00ae\t\u00f6\u00d3\u00b6\u00e8\u009b.\u00dd\u0011\u00d7F\u00bdx\u0081\u000f\u0001\u00a9+Q>\u00c4\u0017\u00d1\u00be\u0003r\u00bd2^-\u0019\u00ad1~\t\u00aeE\u009cR\u009f\n\u00e9\u00ec\u0089\u00d7\u0014T\u00c7,\u00bf\u00fc\u0015\u0001\u00838\u00d1\u0018\u0085\u00af\u00f4\u00a1\r\u00df\u0002\u0016\u00b8;\u001c%!\u008d\u0002\u000f3\u0087\u00b6x0b\u0099\u00af\u00a4\u0006\u001e\u00d2\u0098\u00a2>\u0000\u00b9o\u00c4\u00a6\u00da]\u00b5\u0094',\u00bb;\u00b1\u00c4\\\r\u00a3\u0097\u00f29UT&\u00bc5`\u00ef\u00aa\u00ae\u0091\u00bb\u00951\u0088\u00bfXnP\u0096\u00d0\u00e2\u001f\u008c\u00f9Z\u00a6\u00ccX\u00a8\u0081\u009a\u00ce\u00e3\u00f8\u00a2q\u00a0\u00d4\u0006\u00a8\u00cb\u0016t\u00ef\u009b\u0010\u0080>1\u00b09\u00b1\u00da\u001bB\u00a1\u00bf\u00d8\u00df\u0081\u00c9_\u0001yRN\u001c\u001b\u009d+\u00de\u009f\u00f5\u0005{W\u0094*\u00eb\u00fe+,\u00ee\u00be\\\u0002O\u00dc.\u008dw0f\u0017\u00a7\u00feW\u00e5".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = NBBICommand.calcString_428(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u001f\u0006\u00d5\u00dec\u00e4b\u00c3\u00e3\u00fa@\u0090\u0081\u00b8\u00c4\u00b1 \u00cf\u00e2\u00bb\u00e8\u00f8P\u001bu\u008cO\u0099P\u0016\u00ac\u008co\u00d6\u00f14\u00bdJ~&C\u00d6\u00b6\u0010,\u0080\u00fbP\u00d5";
                    var8_6 = "\u001f\u0006\u00d5\u00dec\u00e4b\u00c3\u00e3\u00fa@\u0090\u0081\u00b8\u00c4\u00b1 \u00cf\u00e2\u00bb\u00e8\u00f8P\u001bu\u008cO\u0099P\u0016\u00ac\u008co\u00d6\u00f14\u00bdJ~&C\u00d6\u00b6\u0010,\u0080\u00fbP\u00d5".length();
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
                    var9_3[var7_4++] = NBBICommand.calcString_428(var10_9).intern();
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
        NBBICommand.listOfString = var9_3;
        NBBICommand.listOfString_1 = new String[7];
        NBBICommand.listOfString[0] = "\u00c6!\u0095ho\u00eb\u00ff\u00f5";
        NBBICommand.listOfString[5] = "\u00be/t~\u00ef\u00ee\u0092\u00cf";
        NBBICommand.listOfString_2[2] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_253(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_428(byte[] byArray) {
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

    private static String calcString_429(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2E33;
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
            NBBICommand.listOfString_1[n2] = NBBICommand.calcString_428(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_628(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NBBICommand.calcString_429(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_704(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_634(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 51;
            case 2 -> 16;
            case 3 -> 60;
            case 4 -> 28;
            case 5 -> 27;
            case 6 -> 20;
            case 7 -> 29;
            case 8 -> 59;
            case 9 -> 31;
            case 10 -> 5;
            case 11 -> 58;
            case 12 -> 32;
            case 13 -> 36;
            case 14 -> 46;
            case 15 -> 1;
            case 16 -> 9;
            case 17 -> 61;
            case 18 -> 55;
            case 19 -> 41;
            case 20 -> 34;
            case 21 -> 33;
            case 22 -> 17;
            case 23 -> 42;
            case 24 -> 8;
            case 25 -> 63;
            case 26 -> 48;
            case 27 -> 50;
            case 28 -> 3;
            case 29 -> 52;
            case 30 -> 12;
            case 31 -> 7;
            case 32 -> 54;
            case 33 -> 26;
            case 34 -> 62;
            case 35 -> 22;
            case 36 -> 43;
            case 37 -> 6;
            case 38 -> 35;
            case 39 -> 44;
            case 40 -> 37;
            case 41 -> 23;
            case 42 -> 24;
            case 43 -> 13;
            case 44 -> 4;
            case 45 -> 15;
            case 46 -> 11;
            case 47 -> 30;
            case 48 -> 0;
            case 49 -> 10;
            case 50 -> 38;
            case 51 -> 21;
            case 52 -> 56;
            case 53 -> 19;
            case 54 -> 57;
            case 55 -> 18;
            case 56 -> 25;
            case 57 -> 53;
            case 58 -> 40;
            case 59 -> 45;
            case 60 -> 47;
            case 61 -> 49;
            case 62 -> 2;
            default -> 14;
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
        NBBICommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_543() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "E\u0001.vM E\u00019*A/_J94A:X;ih\u0019";
        objectArray[1] = "JK\u001a\u0007\u0018'AD\u000bHe?RC\u0002\u0001";
        objectArray[2] = Void.TYPE;
        NBBICommand.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u000fP5,/g\u000fP\"p#h\u0015\u001b\"n#}\u0012jr3r";
        objectArray[4] = "6x[\u000feT6xLSi[,3LMiN+B\u0018\u0015>";
        objectArray[5] = "t\u0003L>.)h\u0019Nb4=x\u001a\u0005s05~\u001f_>51k\u001d\u0005b92\u007f\u0014Y>\u057d";
        objectArray[6] = "{\u001a2\u001coF{\u001a%@cIaQ%^c\\f p\u0001:";
        objectArray[7] = "0SR\u001aQ\f,IPFK\u0018<J\u001bWO\u0010:OA\u001aJ\u0014/M\u001b\u0185";
        objectArray[8] = "g]xg\u0018@g]o;\u0014O}\u0016o%\u0014Zzg=|D";
        objectArray[9] = "4 /6'c(:-j=w89f{:d>|+w8{:<,60n878l<y5!f[:{63&|\u0010n878l<y5";
        objectArray[10] = "\u0019P\u001c145\u0005J\u001em.!\u0015IU|*)\u0013L\u000f1/-\u0006NU\u0127";
        objectArray[11] = "d\u0006+Q/@x\u001c)\r5Th\u001fb\u001c1\\n\u001a8Q<EbZ\u000b\u00132Wj\u0018?";
        objectArray[12] = "8tTM::$nV\u0011 .4m\u001d\u0000$&2hGM!\"'j\u001d\u01ee";
        objectArray[13] = "6\fun?8*\u0016w2%,:\u0015<#\"?<Pq/  8\u0010vn\f/*\n`!.9\u001a\u0011\u007f-,#=";
        objectArray[14] = ">M4_}1Km?Pl~6u,We7^";
        objectArray[15] = "$e\u0007PI\r/j\u0016\u001f(\u0003$a\u0012E";
        objectArray[16] = "MF\u007f\u0000\u0014\u000f\u0006A`\u0000t\\\u0016Se\\#\u000bI\u000e>0HY\u0010_s\t\u0004B\bW";
        objectArray[17] = "\u0001M%\u007f\"\u001eJB8\u001c$BFP#p\u0016\u0016\u0006\ry\u001c=\u0013B\u000b|nz\u0013\u00000}zp\u001e^Z8b+L:";
        objectArray[18] = "6]-oo\u0016}Z2o\u000fEmH73X\u00123\u001ao_4VmF0n\u007fYp";
        objectArray[19] = "P \rO\u0003?\u0010|\t_q(m-\tE\u001e+\u001f-\u0010N\u000eAPj\bQ\u001b3Ps\u0003Aq";
        objectArray[20] = "Q6/w}\u0000\u001a10w\u001dS\n#5+J\u0004TtmG&\fV 36b\\Q ";
        objectArray[21] = "\u0010L8\u000b\u001aV\u001bJ8Yk\\MCJ\u0001\n\\ZBxeZMCJh\u001e\u0000\u0005\u001eF\u0003\\\r\u0004\u0010Ki\u0019\u0015_B/";
        objectArray[22] = "#WM5 C\u007fQT7J\u01d6\u0018U\f)q\u0002j\u0012\fkJF$Q\u000bi8\u0001$\u00130";
        objectArray[23] = "Jy-0QSDyq7 \u001btgqw\u001b\u000f\u0006 q5 KHcv7R\fH!M";
        objectArray[24] = "n7Zr-a7m^dU\u0281Q!\u0003rn6#f\u00030U";
        objectArray[25] = "cO\u000e.\u000f9`Y\u001fo3575[jM`<\b\u0010mR`";
        objectArray[26] = "J\u0007\tcU:\u0015\u001f\u0014h*\u0272z\u001dS{\u0011\u007f\bZS9*";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "-;76\u0005'r#*=z\u01a6\u001dm70\u001a%`2/-\u0011";
    }

    private static Class calcClass_478(long l, long l2) {
        Class<?> clazz = null;
        int n = NBBICommand.calcInt_634(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NBBICommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1434(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1435(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1436(long l, long l2) {
        int n = NBBICommand.calcInt_634(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = NBBICommand.calcClass_478(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NBBICommand.calcClass_478(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NBBICommand.calcField_1434(clazz3, string2, clazz2)) != null) {
                    NBBICommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NBBICommand.calcField_1435(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NBBICommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NBBICommand.calcClass_478(1082176424284186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1434(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1435(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1436(long l, long l2) {
        int n = NBBICommand.calcInt_634(l, l2);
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
                clazz3 = NBBICommand.calcClass_478(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NBBICommand.calcClass_478(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NBBICommand.calcMethod_1434(clazz, string, clazz2, n2, classArray2)) != null) {
                        NBBICommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NBBICommand.calcClass_478(1082176424284186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NBBICommand.calcMethod_1435(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NBBICommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NBBICommand.calcClass_478(1082176424284186L, 0L);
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

    private static MethodHandle calcMethodHandle_478(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'u' || c == 'Y' || c == 'x' || c == '\u00c2') {
                field = NBBICommand.calcField_1436(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NBBICommand.calcMethod_1436(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_629(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NBBICommand.calcMethodHandle_478(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_705(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NBBICommand.class, "calcObject_628", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NBBICommand.class, "calcObject_629", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

