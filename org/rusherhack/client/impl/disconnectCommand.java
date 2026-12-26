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
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.namemcCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class disconnectCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor
    public String getString() {
        LocalPlayer class_7462;
        long l;
        block4: {
            block5: {
                block3: {
                    Minecraft class_3102;
                    int n;
                    block2: {
                        l = longValue ^ 0x3F314F9344L;
                        n = namemcCommand.getInt_88();
                        class_3102 = Globals.Minecraft;
                        if (n == 0) break block2;
                        Minecraft MonsterRoomFeature = class_3102;
                        if (MonsterRoomFeature.level == null) break block3;
                        class_3102 = Globals.Minecraft;
                    }
                    Minecraft SaveAllCommand = class_3102;
                    class_7462 = SaveAllCommand.player;
                    if (n == 0) break block4;
                    if (class_7462 != null) break block5;
                }
                long cfr_ignored_0 = 0x4D00F36B95AEE9B3L ^ l;
                throw new ValidationException("You must be in-game to use this command.");
            }
            Minecraft class_3105 = Globals.Minecraft;
            class_7462 = class_3105.player;
        }
        LocalPlayer ChatTypeDecoration = class_7462;
        ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
        long cfr_ignored_1 = 0x5141314CA3B79D19L ^ l;
        TrapezoidHeight.method_48296().method_10747((Component)Component.method_43470((String)"[rusherhack] Disconnect upon request via command"));
        return null;
    }

    public disconnectCommand() {
        block0: {
            long l = longValue ^ 0x21DA2ACEE9FFL;
            int n = namemcCommand.getInt_87();
            disconnectCommand disconnectCommand2 = this;
            long cfr_ignored_0 = 0x181E95F727B5777L ^ l;
            long cfr_ignored_1 = 0x5D7B85F09AB55195L ^ l;
            super("disconnect", "Disconnect from your current game session");
            String[] stringArray = new String[3];
            long cfr_ignored_2 = 0x12C7CB52EB3333EDL ^ l;
            stringArray[3 ^ 3] = "dc";
            long cfr_ignored_3 = 0x3CD2E946F425F44EL ^ l;
            stringArray[4 ^ 5] = "quit";
            long cfr_ignored_4 = 0x6F0E5F2159B395F7L ^ l;
            stringArray[2] = "leave";
            disconnectCommand2.addAliases(stringArray);
            int n2 = n;
            if (!Setting.isEnabled_2549()) break block0;
            namemcCommand.setInt_32(++n2);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                disconnectCommand.longValue = VectorUtil.calcUtil3_2(7595625614489117883L, 8293214612366827550L, MethodHandles.lookup().lookupClass()).calcLong_10(72875826161893L);
                disconnectCommand.listOfObject = new Object[36];
                disconnectCommand.listOfString_2 = new String[36];
                disconnectCommand.doVoid_881();
                disconnectCommand.map = new HashMap<K, V>(13);
                var0 = disconnectCommand.longValue ^ 132664894576400L;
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
                var6_5 = "\u001f9wd\u00e4\u00ca\u00cf\u00b8s\u000e^\u00fb\u0011#\u00a6\u00b9\u00cb\u001enZ9t\u00db\u007f\u00ea\u0093&M\u0013F\u0084\u00f9\u00cd$\u0098\u00d4\u00cd\u00c8c\u00ef2\u0095J\u008b|\u0002\u0006L\u00d5)p}\u0084B!t<UG\u00aa\u009fkcM\u0080\u00e5$\u008d\u0010J\u00d9&\u0010\u00ba;\u00ec\u00ab(\u0019\u0096^\u001b\u00a8\u00cc=G:\u00ae\u0080\u0010\u00e2\u001bB\u00e4\u0006\u00d6\u0089\u00cc\u008b)\u008a[\u00a17\u00a6& V\u0017>\u00de\u00d7\u00b3E\u00000!m\u00e8\u00cf\u0090\u00b1\u0013h \u0087\u00d9\u008d\u00e1\u0014\u00bb\u00a0\u00f4.\u00f3\u0001\u00d1\u0001/X\u009c\u00c9\u00a2k\u008bZ\u00beg\u00d2:\u001b\u00db*\u00e7%#C;\u00c7\u00ddF\u008f)\u00e42@Y{|u>\u001do\u0015\u0006\u009ce\u007f\u00c8\u00ff\u00bb\u0003D\u008d\u00efV6m\u0098\u007f\u00a8xH\u008e\u0085\b6\u0087Y\u0094\u00d1\u00b0\u00fd\u00aci\u00d4\u009fA\u0014x\u00bfY\u00df\u00c943\u00e5\u00daI\u00ba)q\u00f6\u009a\u009a\u0098)\u0096";
                var8_6 = "\u001f9wd\u00e4\u00ca\u00cf\u00b8s\u000e^\u00fb\u0011#\u00a6\u00b9\u00cb\u001enZ9t\u00db\u007f\u00ea\u0093&M\u0013F\u0084\u00f9\u00cd$\u0098\u00d4\u00cd\u00c8c\u00ef2\u0095J\u008b|\u0002\u0006L\u00d5)p}\u0084B!t<UG\u00aa\u009fkcM\u0080\u00e5$\u008d\u0010J\u00d9&\u0010\u00ba;\u00ec\u00ab(\u0019\u0096^\u001b\u00a8\u00cc=G:\u00ae\u0080\u0010\u00e2\u001bB\u00e4\u0006\u00d6\u0089\u00cc\u008b)\u008a[\u00a17\u00a6& V\u0017>\u00de\u00d7\u00b3E\u00000!m\u00e8\u00cf\u0090\u00b1\u0013h \u0087\u00d9\u008d\u00e1\u0014\u00bb\u00a0\u00f4.\u00f3\u0001\u00d1\u0001/X\u009c\u00c9\u00a2k\u008bZ\u00beg\u00d2:\u001b\u00db*\u00e7%#C;\u00c7\u00ddF\u008f)\u00e42@Y{|u>\u001do\u0015\u0006\u009ce\u007f\u00c8\u00ff\u00bb\u0003D\u008d\u00efV6m\u0098\u007f\u00a8xH\u008e\u0085\b6\u0087Y\u0094\u00d1\u00b0\u00fd\u00aci\u00d4\u009fA\u0014x\u00bfY\u00df\u00c943\u00e5\u00daI\u00ba)q\u00f6\u009a\u009a\u0098)\u0096".length();
                var5_7 = 72;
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
                    var9_3[var7_4++] = disconnectCommand.calcString_866(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u008e~ \u00d2\u00eb_\u00ee}~a@\u00cdc\u00c22\u0018P\u00fa4c\u00a8\u00bf\u00b5\u00ac\u00fb'\u00d4h\u00a7\u00fa\u0089c\u008a\u0010\u00d2\u001a\u0001\u00e2\u0098\fc\u00cdo\u00d9\u0007\u0013\u009c\u00a3\u00ebw\u007f$9\bG\u0097!@\u001eb\u00bd\u00bb|\n|R\u00a2U\u000e\u00e4[\u0011<\u0006\u00c9P\u00a0\u00fa>\u00ea\u009d\u00c0\u00adj\u00d0\u0002\u0081\u0080\u00c1\u0003~\u00dc\u0096|\u00c4\u008e\u00e2";
                    var8_6 = "\u008e~ \u00d2\u00eb_\u00ee}~a@\u00cdc\u00c22\u0018P\u00fa4c\u00a8\u00bf\u00b5\u00ac\u00fb'\u00d4h\u00a7\u00fa\u0089c\u008a\u0010\u00d2\u001a\u0001\u00e2\u0098\fc\u00cdo\u00d9\u0007\u0013\u009c\u00a3\u00ebw\u007f$9\bG\u0097!@\u001eb\u00bd\u00bb|\n|R\u00a2U\u000e\u00e4[\u0011<\u0006\u00c9P\u00a0\u00fa>\u00ea\u009d\u00c0\u00adj\u00d0\u0002\u0081\u0080\u00c1\u0003~\u00dc\u0096|\u00c4\u008e\u00e2".length();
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
                    var9_3[var7_4++] = disconnectCommand.calcString_866(var10_9).intern();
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
        disconnectCommand.listOfString = var9_3;
        disconnectCommand.listOfString_1 = new String[7];
        disconnectCommand.listOfString[2] = "\u00a2\u00baHU(\u0095,\u00b7";
        disconnectCommand.listOfString[3] = ":\u00c3\u008a\u00a7\u00a7\u00c89/\u0089y\u00d4\u00fa\u00b3\u009d\u00d9+";
        disconnectCommand.listOfString_2[3] = "java/lang/Integer";
        disconnectCommand.listOfString_2[14] = "java/lang/Void";
        disconnectCommand.listOfString_2[17] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_413(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_866(byte[] byArray) {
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

    private static String calcString_867(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A0;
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
            disconnectCommand.listOfString_1[n2] = disconnectCommand.calcString_866(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1088(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = disconnectCommand.calcString_867(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1239(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1082(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 26;
            case 2 -> 46;
            case 3 -> 51;
            case 4 -> 36;
            case 5 -> 17;
            case 6 -> 39;
            case 7 -> 58;
            case 8 -> 34;
            case 9 -> 32;
            case 10 -> 48;
            case 11 -> 2;
            case 12 -> 1;
            case 13 -> 10;
            case 14 -> 15;
            case 15 -> 9;
            case 16 -> 43;
            case 17 -> 60;
            case 18 -> 63;
            case 19 -> 42;
            case 20 -> 25;
            case 21 -> 19;
            case 22 -> 6;
            case 23 -> 47;
            case 24 -> 40;
            case 25 -> 14;
            case 26 -> 56;
            case 27 -> 50;
            case 28 -> 31;
            case 29 -> 16;
            case 30 -> 21;
            case 31 -> 29;
            case 32 -> 35;
            case 33 -> 0;
            case 34 -> 49;
            case 35 -> 8;
            case 36 -> 13;
            case 37 -> 23;
            case 38 -> 7;
            case 39 -> 41;
            case 40 -> 30;
            case 41 -> 52;
            case 42 -> 11;
            case 43 -> 59;
            case 44 -> 24;
            case 45 -> 53;
            case 46 -> 44;
            case 47 -> 28;
            case 48 -> 55;
            case 49 -> 45;
            case 50 -> 4;
            case 51 -> 57;
            case 52 -> 20;
            case 53 -> 18;
            case 54 -> 54;
            case 55 -> 37;
            case 56 -> 12;
            case 57 -> 3;
            case 58 -> 38;
            case 59 -> 62;
            case 60 -> 22;
            case 61 -> 61;
            case 62 -> 5;
            default -> 33;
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
        disconnectCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_881() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0019;C\u0017>\u001c\u0019;TK2\u0013\u0003pTU2\u0006\u0004\u0001\u0004\bc";
        objectArray[1] = "Xn\u00189xwXn\u000fetxB%\u000f{tmET[##";
        objectArray[2] = "g\u007f\u0002\nc6{e\u0000Vy\"kfKG}*mc\u0011\nx.xaK\u044f";
        objectArray[3] = Integer.TYPE;
        disconnectCommand.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "tO\u0016IW.hU\u0014\u0015M:xV_\u0004I2~S\u0005ID+r\u0013\u0004\u0013L7h\u00138\tU.o\u007f\u0004\u000eI?~O";
        objectArray[5] = "g\u0004->\u001a\u0014l\u000b<qg\f\u007f\f58";
        objectArray[6] = "\u0019\u0012f\u000fF\u0019\u0005\bdS\\\r\u0015\u000b/BX\u0005\u0013\u000eu\u000f]\u0001\u0006\f/\u0461";
        objectArray[7] = "\u0002nv\u0019.K\u0002naE\"D\u0018%a[\"Q\u001fT3\u0002r";
        objectArray[8] = "\u0014~J?\u000b\u0004\bdHc\u0011\u0010\u0018g\u0003r\u0016\u0003\u001e\"Xe\u0010\u001d\b\"{t\u000b\u0002\u0012cC";
        objectArray[9] = ";u1Q2*;u&\r>%!>&\u0013>0&OsLk";
        objectArray[10] = "#1> \u0005\u0002#1)|\t\r9z)b\t\u0018>\u000b|=P";
        objectArray[11] = " 7\"\u001b\fR 75G\u0000]:|5Y\u0000H=\rd\u0000R\u000e";
        objectArray[12] = "\u000f{)!*m\u000f{>}&b\u00150>c&w\u0012Ao:q5";
        objectArray[13] = "\u0000aN*F \u0000aYvJ/\u001a*YhJ:\u001d[\u000f6\u001ey";
        objectArray[14] = Void.TYPE;
        disconnectCommand.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "\u000b`\u000eD\u0004\t\u0017z\f\u0018\u001e\u001d\u0007yG\t\u001a\u0015\u0001|\u001dD\u0017\f\r<.\u0006\u0019\u001e\u0005~\u001a";
        objectArray[16] = "i:\rk\tmu \u000f7\u0013ye#D&\u0014jcf\u0019 \u000flo&\rk(}r<\u0003+\u001c";
        objectArray[17] = Boolean.TYPE;
        disconnectCommand.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "n\u0018\u001e\u0011EXr\u0002\u001cM_Lb\u0001W\\X_dD\u001aPZ@`\u0004\u001d\u0011vOr\u001e\u000b^TYB\u0005\u0014RVCe";
        objectArray[19] = "21^myEG\u0011Ubh\n:\tFeaCR";
        objectArray[20] = "6\u0007;H8*=\b*\u0007Y$6\u0003.]";
        objectArray[21] = "2\u000eR{q\\>\u000fZ!\f\u056cX\u0004Ky7R2^\t#em";
        objectArray[22] = "R mj\u0018=Zbq\u0010\b9P~mG_g\u0007&\u0001)]#Ot1o\u0014&B";
        objectArray[23] = "\u0011i,R\u0016v\u0018hxTx\u0171(0\u007fPG6\u0019d+U\n\u0006";
        objectArray[24] = "Xnzqi\tZr\u007f|\r\r_cPxl\rHbb\u001ca[Ic%$0\u0015P\u007f\u0019-r^U}ky|Z\u0002\u000f";
        objectArray[25] = "HQwXY1\u0017\u001e3@+%r\u001b|\u000fEt\u000eL7\u000f@\tIP1\\Vu\u001e\u001b1Y+";
        objectArray[26] = "L\u0006i\u0004Tl\u0000\\n\u0014-npQ,\u000fWm\u001f\bsO\u0011\u0007MWg\u0005Gh\u0014\b'C-";
        objectArray[27] = "V\u001c\u001bmq \u0006F\u0002{\u0000lh\u001a\u000b!n=\u0014M@!k@SQFr}<\u0004\u001aFw\u0000";
        objectArray[28] = ":(Z?\tv|a_2g(b~E!0}2/\u001dMY8f)@u\u0018+dt";
        objectArray[29] = "-ePID0%'L3T4/;Pd\u0003kr`<\rK)r`]\r_7x";
        objectArray[30] = "\ba\fUY*Ir\u000e\b8w[c\t\bTE\n/S^\u0006\u0012\u0006$\u0004QCxTg\u0011\u00038";
        objectArray[31] = "\u007fjN\u0015]R77\u0013\u0011l\\\"vK\u0011\u0000ns1\u0017IT9tz\u0016\u0018\u0011E#1\u0016\u001dl\br:L\u001c\u0002\u0003#`Mv";
        objectArray[32] = "\nb`cU#\u0003c4e;\u04473;3a\u0004c\u0002ogdIS";
        objectArray[33] = "i\u001c\u0015\r2\u0014;_\u0000_I\u001b4[\u0018T%)`\u001fG\u000fv~iG\u001dPx\u0015!\u001a@TIO&\u001d\u001eA;\u001b(\u0019I3";
        objectArray[34] = "}\u0012\u001f xN$CV/\u0006T\u007f|\u0000qjKj\u0019\b3v";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "\bw^>l-\u0001v\n8\u0002\u05471.\r<=m\u0000zY9p]\u0000k\b!p/Te\fv\u0002";
    }

    private static Class calcClass_784(long l, long l2) {
        Class<?> clazz = null;
        int n = disconnectCommand.calcInt_1082(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            disconnectCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2352(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2353(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2354(long l, long l2) {
        int n = disconnectCommand.calcInt_1082(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = disconnectCommand.calcClass_784(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = disconnectCommand.calcClass_784(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = disconnectCommand.calcField_2352(clazz3, string2, clazz2)) != null) {
                    disconnectCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = disconnectCommand.calcField_2353(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        disconnectCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = disconnectCommand.calcClass_784(1451773834716022L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2352(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2353(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2354(long l, long l2) {
        int n = disconnectCommand.calcInt_1082(l, l2);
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
                clazz3 = disconnectCommand.calcClass_784(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = disconnectCommand.calcClass_784(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = disconnectCommand.calcMethod_2352(clazz, string, clazz2, n2, classArray2)) != null) {
                        disconnectCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = disconnectCommand.calcClass_784(1451773834716022L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = disconnectCommand.calcMethod_2353(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        disconnectCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = disconnectCommand.calcClass_784(1451773834716022L, 0L);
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

    private static MethodHandle calcMethodHandle_784(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == 'j' || c == '\u00c1' || c == 'R') {
                field = disconnectCommand.calcField_2354(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = disconnectCommand.calcMethod_2354(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1089(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = disconnectCommand.calcMethodHandle_784(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1240(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(disconnectCommand.class, "calcObject_1088", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(disconnectCommand.class, "calcObject_1089", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

