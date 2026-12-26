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
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.PlayerRelationManager;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class friendCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor(subCommand={"del", "delete", "rm", "remove"})
    @CommandExecutor.Argument(value={"name"})
    private String calcString_1075(PlayerReference object) {
        long l = longValue ^ 0x7A5D8B536C1FL;
        friendCommand friendCommand2 = object2;
        Object object2 = object;
        object = friendCommand2;
        PlayerRelationManager playerRelationManager = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
        object2 = ((PlayerReference)object2).name();
        String string = MobEffectInstanceUtil.getString();
        PlayerRelationManager playerRelationManager2 = playerRelationManager;
        Object object3 = object2;
        if (string != null) {
            if (!playerRelationManager2.isFriend((String)object3)) {
                long cfr_ignored_0 = 0x35082CD89AD11938L ^ l;
                Object[] objectArray = new Object[5 >> 2];
                objectArray[3 >> 2] = object2;
                return String.format("%s is not a friend", objectArray);
            }
            playerRelationManager2 = playerRelationManager;
            object3 = object2;
        }
        playerRelationManager2.removeFriend((String)object3);
        long cfr_ignored_1 = 0x123FB4BD273440F7L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[5 >> 3] = object2;
        return String.format("Removed %s as a friend", objectArray);
    }

    @Override
    @CommandExecutor(subCommand={"clear"})
    private String getString() {
        long l = longValue ^ 0x535356FBD74L;
        JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().setPlayerRelationState(PlayerRelation$State.FRIEND);
        long cfr_ignored_0 = 0x7DFD92DD40F337B8L ^ l;
        return "Cleared friends";
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"name", "alias"})
    private String calcString_1076(PlayerReference object, Optional<String> optional) {
        long l = longValue ^ 0x5DE37377CB83L;
        friendCommand friendCommand2 = object2;
        Object object2 = object;
        object = friendCommand2;
        PlayerRelationManager playerRelationManager = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
        String string = MobEffectInstanceUtil.getString();
        object2 = ((PlayerReference)object2).name();
        PlayerRelationManager playerRelationManager2 = playerRelationManager;
        if (string != null) {
            if (playerRelationManager2.isFriend((String)object2)) {
                long cfr_ignored_0 = 0x4C77EB7FF7C6299AL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[3 ^ 3] = object2;
                return String.format("%s is already a friend", objectArray);
            }
            playerRelationManager2 = playerRelationManager;
        }
        Object object3 = object2;
        playerRelationManager2.doString_3((String)object3, optional.orElse((String)object3));
        long cfr_ignored_1 = 0xE3925B41CE15BA0L ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[3 & 4] = object2;
        return String.format("Added %s as a friend", objectArray);
    }

    public friendCommand() {
        long l = longValue ^ 0x3E2C6C2CB4D3L;
        long cfr_ignored_0 = 0x4578FB5CCFCACE58L ^ l;
        long cfr_ignored_1 = 0x7B34C4C5B6272E5L ^ l;
        super("friend", "Mark a player as a friend");
    }

    @CommandExecutor(subCommand={"list"})
    private String getString_2() {
        long l = longValue ^ 0x3F8F4CB13A1EL;
        friendCommand friendCommand2 = iterator;
        Iterator<PlayerRelation> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
        long cfr_ignored_0 = 0x16F2D17084833465L ^ l;
        StringJoiner stringJoiner = new StringJoiner(", ");
        Iterator<PlayerRelation> iterator2 = iterator = ((PlayerRelationManager)((Object)iterator)).getFriends().iterator();
        while (iterator2.hasNext()) {
            PlayerRelation playerRelation = iterator.next();
            iterator2 = iterator;
            stringJoiner.add(playerRelation.username());
        }
        long cfr_ignored_1 = 0x457643E48B689F67L ^ l;
        return "Friends: " + String.valueOf(stringJoiner);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                friendCommand.longValue = VectorUtil.calcUtil3_2(-6234723560626469493L, -4018656430595402730L, MethodHandles.lookup().lookupClass()).calcLong_10(121499438471323L);
                friendCommand.listOfObject = new Object[39];
                friendCommand.listOfString_2 = new String[39];
                friendCommand.doVoid_1052();
                friendCommand.map = new HashMap<K, V>(13);
                var0 = friendCommand.longValue ^ 8562549210688L;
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
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "T\u00c7\u00f5\u00cc\u00857\u00c0KF\u00df{\u008dJ\u0080 \u000b\u00bc&9\f\u00b89h2\u0016\u00b5\u001d\u00c8\t\u008c\u00e1\u00f1\u0010\u00d00\u00d6D~\u0094\u009d{\u00faB,w*\u00be\u00cb\u00d0(\u00cd\u00b5\u00e0c\u00b8\u0092\u00b8\u00c5X\u0098\u00c1?8\u0099\u00a6\u00d5\u00ba\u00ac\u008f\u00ce\u00b6\u00ff\u00f3?\u00db\u00fe\u00b9Sx?\u0080\u0096\u00be\u008a5+{\u0082\u00a9\u00ad(A\u00f1\u0012+z\n}\u00aa*\u00c9(.\u0084\u00afS\u0014Y\u00eff\u00f0R\u00d6\u00a9\u001by\u00c4\u000e\u00c3@\u00f1\u00f9\u00f4%\u0098#)7\u00bd/\u001f\u0010\\\r\u0099\u0010\u00ab\u00c7{*\u00f5\u0013\u0004i=cE\f\u0018o\u00035\u0089\u0000\u008cj\u00b0\u00b7\u0080n\u0003A\u0098\u00fe\u00ff\u00b65}d\u00aaK\u00e3W(\u00b6j\u00fc\u00fb\u00c3~\u00fb\u0097\u00ae\u00f2\u0081R2\u00c6\u008a\u00de&4E\u00e6\u0014\u00d7\u00f0*:]\u0003q\u00ce\u00da\u0084\u00fe\u00a8\u0015\u0096x\u00a3\u0019\u009f\u009b";
                var8_6 = "T\u00c7\u00f5\u00cc\u00857\u00c0KF\u00df{\u008dJ\u0080 \u000b\u00bc&9\f\u00b89h2\u0016\u00b5\u001d\u00c8\t\u008c\u00e1\u00f1\u0010\u00d00\u00d6D~\u0094\u009d{\u00faB,w*\u00be\u00cb\u00d0(\u00cd\u00b5\u00e0c\u00b8\u0092\u00b8\u00c5X\u0098\u00c1?8\u0099\u00a6\u00d5\u00ba\u00ac\u008f\u00ce\u00b6\u00ff\u00f3?\u00db\u00fe\u00b9Sx?\u0080\u0096\u00be\u008a5+{\u0082\u00a9\u00ad(A\u00f1\u0012+z\n}\u00aa*\u00c9(.\u0084\u00afS\u0014Y\u00eff\u00f0R\u00d6\u00a9\u001by\u00c4\u000e\u00c3@\u00f1\u00f9\u00f4%\u0098#)7\u00bd/\u001f\u0010\\\r\u0099\u0010\u00ab\u00c7{*\u00f5\u0013\u0004i=cE\f\u0018o\u00035\u0089\u0000\u008cj\u00b0\u00b7\u0080n\u0003A\u0098\u00fe\u00ff\u00b65}d\u00aaK\u00e3W(\u00b6j\u00fc\u00fb\u00c3~\u00fb\u0097\u00ae\u00f2\u0081R2\u00c6\u008a\u00de&4E\u00e6\u0014\u00d7\u00f0*:]\u0003q\u00ce\u00da\u0084\u00fe\u00a8\u0015\u0096x\u00a3\u0019\u009f\u009b".length();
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
                    var9_3[var7_4++] = friendCommand.calcString_1077(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "?\u00b3\nOK\u00e1\u00dc\u001b#j1\u00fc\u0081H\u0005\u00f2\u00eb\u00e9 \u001f|\u00d1\u00f53*\u001c:s\u00f8I,W\u0000\u00aa\u00dd\u00cd_>B\u0090\u00d5\u0081\u00b9\u00bb02Kd\u0006a\u009d{\u00b9S\u00ee0(\u00c75\u00ef\u00a7\u008f57,m\u00d2\u00b6I`\u0011J:xO\u00d71m\u0017\t\u00c8\u00a0ye\u001e,O\\h`\u0000\u00c6\u00ce\n\u0088\u00df|";
                    var8_6 = "?\u00b3\nOK\u00e1\u00dc\u001b#j1\u00fc\u0081H\u0005\u00f2\u00eb\u00e9 \u001f|\u00d1\u00f53*\u001c:s\u00f8I,W\u0000\u00aa\u00dd\u00cd_>B\u0090\u00d5\u0081\u00b9\u00bb02Kd\u0006a\u009d{\u00b9S\u00ee0(\u00c75\u00ef\u00a7\u008f57,m\u00d2\u00b6I`\u0011J:xO\u00d71m\u0017\t\u00c8\u00a0ye\u001e,O\\h`\u0000\u00c6\u00ce\n\u0088\u00df|".length();
                    var5_7 = 56;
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
                    var9_3[var7_4++] = friendCommand.calcString_1077(var10_9).intern();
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
        friendCommand.listOfString = var9_3;
        friendCommand.listOfString_1 = new String[9];
        friendCommand.listOfString[1] = "\u0081uob\u00e1\u00f3\u0098-";
        friendCommand.listOfString[4] = "\u008cH\u00fe\u0084\n\u00e6\u00f5\u009e";
        friendCommand.listOfString_2[2] = "java/lang/Boolean";
        friendCommand.listOfString_2[9] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_501(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1077(byte[] byArray) {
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

    private static String calcString_1078(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xC86;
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
            friendCommand.listOfString_1[n2] = friendCommand.calcString_1077(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1318(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = friendCommand.calcString_1078(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1507(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1314(long l, long l2) {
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
            case 0 -> 52;
            case 1 -> 49;
            case 2 -> 12;
            case 3 -> 24;
            case 4 -> 14;
            case 5 -> 26;
            case 6 -> 31;
            case 7 -> 2;
            case 8 -> 16;
            case 9 -> 57;
            case 10 -> 41;
            case 11 -> 0;
            case 12 -> 20;
            case 13 -> 47;
            case 14 -> 61;
            case 15 -> 19;
            case 16 -> 36;
            case 17 -> 4;
            case 18 -> 53;
            case 19 -> 32;
            case 20 -> 21;
            case 21 -> 51;
            case 22 -> 55;
            case 23 -> 15;
            case 24 -> 22;
            case 25 -> 27;
            case 26 -> 42;
            case 27 -> 43;
            case 28 -> 11;
            case 29 -> 23;
            case 30 -> 17;
            case 31 -> 3;
            case 32 -> 29;
            case 33 -> 59;
            case 34 -> 62;
            case 35 -> 63;
            case 36 -> 8;
            case 37 -> 13;
            case 38 -> 48;
            case 39 -> 56;
            case 40 -> 33;
            case 41 -> 1;
            case 42 -> 38;
            case 43 -> 7;
            case 44 -> 6;
            case 45 -> 25;
            case 46 -> 34;
            case 47 -> 9;
            case 48 -> 10;
            case 49 -> 40;
            case 50 -> 28;
            case 51 -> 37;
            case 52 -> 50;
            case 53 -> 5;
            case 54 -> 35;
            case 55 -> 46;
            case 56 -> 60;
            case 57 -> 18;
            case 58 -> 44;
            case 59 -> 45;
            case 60 -> 39;
            case 61 -> 58;
            case 62 -> 30;
            default -> 54;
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
        friendCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1052() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t~mDUShdo\u0018OGxg$\tKO~b~DNKk`$\u01d6";
        objectArray[1] = "vSD\u00191\\}\\UVLDn[\\\u001f";
        objectArray[2] = Boolean.TYPE;
        friendCommand.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "(2\u001fI_e4(\u001d\u0015Eq$+V\u0004Ay\".\fIL`.n\u001e\u0002Ld22\u001dIN\u007f*-\u0019\tI>&2\u001fI}|&9\u001d\u0015\u007fu!%\n\u0002Cs\"";
        objectArray[4] = "\\\u0007Sp\u0018\u0014@\u001dQ,\u0002\u0000P\u001e\u001a=\u0006\bV\u001b@p\u0003\fC\u0019\u001a\u00e4";
        objectArray[5] = "\u001f|<R/S\u0001t&\u001dNV\u0001t%]`J";
        objectArray[6] = "DH`\u001f6MOGqPWCDLu\n";
        objectArray[7] = "]h\u007fs\u0006\u0005Ar}/\u001c\u0011Qq6>\u0018\u0019Wtls\u001d\u001dBv6\u0566";
        objectArray[8] = "}\u000106s\u0004}\u0001'j\u007f\u000bgJ't\u007f\u001e`;u-/";
        objectArray[9] = Void.TYPE;
        friendCommand.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "`\u0003-\u00048{|\u0019/X\"ol\u001adI%|j_(C$j!3#D.Cn\u001f+M/|M\u00109O";
        objectArray[11] = "t\u0017D\u001a R\u00017O\u00151\u001d`9D\u001e5G\u0014";
        objectArray[12] = "BUG\u0006(K^OEZ2_NL\u000eK6WHIT\u0006\u0405";
        objectArray[13] = "=qi$jE!kkxpQ1h itY7mz$y@;-{~q\\!-ahrU1w}$H\\3zkxJU>bzcw^vPzklU";
        objectArray[14] = "\u0019smk\u001ch\u0005io7\u0006|\u0015j$&\u0002t\u0013o~k\u000fm\u001f/\u007f1\u0007q\u0005/e'\u0004x\u0015uyk>q\u0017xo7<x\u001a`~,\u0001s";
        objectArray[15] = "p\u001arvK>n\u0012h9,?\u007f\tec\n9";
        objectArray[16] = "\u00107Zq\t\u007f\u000e?@>kc\t\"";
        objectArray[17] = "7D'\u001bA+)L=T<*/L?\u001d%14K4\b";
        objectArray[18] = "D\rW%|\tO\u0002Fj\u0011\rO\u001er!#\u0010K\u0002B!";
        objectArray[19] = "T$5w27\f4i\u0018) |/hu.72%q{/bV35jHb_*w}(1\r.9\u0018";
        objectArray[20] = "@\u0013\u0002\u0000\u0007k\u0007\u001aL\u0016m=\u0013\u0018Qo\u001d#\u0019\u001a\u0005\u000b\u000bg\b}";
        objectArray[21] = "Xi\u0006 \u0011#N-\u0017GV.Ll\b\u0000FG\u0014~[|\u00147\u0010nT+(7Pr\u0002~L!\u0014ce";
        objectArray[22] = "\u0001M\u001d7O>[R\u001f'#\fjk7\u000boB\u0001M\u001d7O>[R\u001f'";
        objectArray[23] = "\u0016\u000f\u001a.\u0018\bWDW9f\u0017\\\u0019\u00115\u000f\u000fJt\u001b+\u0005\r\u001e\u0010\ro\u0014j";
        objectArray[24] = "eI\t3\nu8]\u001ev0\u0216^T\u0000/Wq:BD>0";
        objectArray[25] = "_\u0015.PdG\u001a\u001epWUD\u001e!/\u00158#X\u0003uUiS\\\u0013z\u0002U\u001f\u000bRpR%\u001b\u001b]'n";
        objectArray[26] = "&OE7>8$I\u0005q]=\u001bO\u0001n3%#J\u0002p6T&\u000e\u001ca,l#\r\u0002d]";
        objectArray[27] = "\f\"0J!hT2l%\u03aa\u0004\u001a+oBb`\fo~%+|\t45A=8\u0018S2@\"4\r11B``j";
        objectArray[28] = "\u0012Wu\u0005\u0012\u0011JG)j\u0017}EA.\u0010\u0004\u0001\u001f^,\u0000hC\u0011_y\r\n@\u0013\u001d-j";
        objectArray[29] = "y\u001a@j{4n\u0002Oo\u0015=}\nL\t)4.A\fy-$!\u00160";
        objectArray[30] = "\u00144q\u0003\u001cYL$-l\u001cX\u0017\"3\u0001(O\u0013(+\u0000fE\n&*U\u0002SN7MR\u0003LB\"/Q\u0001\u000e\u0016E";
        objectArray[31] = "\u00020~u&\u0015X\u007f2>YR<0t/>GX&0>Y\u000eD#ku=\u0018\u00002\f";
        objectArray[32] = "O^\"e#rW\u0004.p\u001bhYYefgn_4vokjK[awdo%";
        objectArray[33] = "Ze\u001dx\n\u0000M}\u0012}d\u000fZ~+v\u0014\u00133<\u0000d\u001a\nSoR`To";
        objectArray[34] = "v\u001a)\u000e+9`^8i|:|\u0007#\u0015\u0012-~\u0001-Pv;:\u0010JY*``\u001c(\u0007o,9b:\u0011q:?\u0006,U`]";
        objectArray[35] = "b\u00006%, b\u0000-8A\u04c2R\u0002#h.f>Z34A";
        objectArray[36] = "%\u001afE\u001dz%\u001a}Xp\u038e\u0015NfP\u0001+)NfK\u001c";
        objectArray[37] = ">&4\u0019Z'j>~[f781\u000eM\u0018:72?M\u000079]d]\\ah$0E\u0016#T";
        Object[] objectArray2 = objectArray;
        objectArray[38] = "xxBa`H h\u001e\u000euIbG\u0004owBrr~dp\u0019t1\u0005|*\u0015a\t";
    }

    private static Class calcClass_940(long l, long l2) {
        Class<?> clazz = null;
        int n = friendCommand.calcInt_1314(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            friendCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2820(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2821(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2822(long l, long l2) {
        int n = friendCommand.calcInt_1314(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = friendCommand.calcClass_940(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = friendCommand.calcClass_940(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = friendCommand.calcField_2820(clazz3, string2, clazz2)) != null) {
                    friendCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = friendCommand.calcField_2821(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        friendCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = friendCommand.calcClass_940(451854597858385L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2820(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2821(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2822(long l, long l2) {
        int n = friendCommand.calcInt_1314(l, l2);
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
                clazz3 = friendCommand.calcClass_940(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = friendCommand.calcClass_940(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = friendCommand.calcMethod_2820(clazz, string, clazz2, n2, classArray2)) != null) {
                        friendCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = friendCommand.calcClass_940(451854597858385L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = friendCommand.calcMethod_2821(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        friendCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = friendCommand.calcClass_940(451854597858385L, 0L);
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

    private static MethodHandle calcMethodHandle_940(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == 'P' || c == '\u00ed' || c == '\u00d3') {
                field = friendCommand.calcField_2822(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = friendCommand.calcMethod_2822(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1319(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = friendCommand.calcMethodHandle_940(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1508(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(friendCommand.class, "calcObject_1318", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(friendCommand.class, "calcObject_1319", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

