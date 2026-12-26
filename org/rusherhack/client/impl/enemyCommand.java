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

public final class enemyCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor(subCommand={"list"})
    private String getString() {
        long l = longValue ^ 0x67CFA9B7B14CL;
        enemyCommand enemyCommand2 = iterator;
        Iterator<PlayerRelation> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
        long cfr_ignored_0 = 0xD320B2B539C7DB1L ^ l;
        StringJoiner stringJoiner = new StringJoiner(", ");
        Iterator<PlayerRelation> iterator2 = iterator = ((PlayerRelationManager)((Object)iterator)).getEnemies().iterator();
        while (iterator2.hasNext()) {
            PlayerRelation playerRelation = iterator.next();
            iterator2 = iterator;
            stringJoiner.add(playerRelation.username());
        }
        long cfr_ignored_1 = 0x20AFEC287ABDD4CFL ^ l;
        return "Enemies: " + String.valueOf(stringJoiner);
    }

    public enemyCommand() {
        long l = longValue ^ 0x22E87DBB1FCFL;
        long cfr_ignored_0 = 0x5E159D14ABA4BE7CL ^ l;
        long cfr_ignored_1 = 0x4C239918FB5632E7L ^ l;
        super("enemy", "Mark a player as an enemy");
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"name", "alias"})
    private String calcString_1141(PlayerReference object, Optional<String> optional) {
        long l = longValue ^ 0x6F2A25DD7078L;
        enemyCommand enemyCommand2 = object2;
        Object object2 = object;
        object = enemyCommand2;
        PlayerRelationManager playerRelationManager = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
        String string = MobEffectInstanceUtil.getString();
        object2 = ((PlayerReference)object2).name();
        PlayerRelationManager playerRelationManager2 = playerRelationManager;
        if (string != null) {
            if (playerRelationManager2.isEnemy((String)object2)) {
                long cfr_ignored_0 = 0x154921F6BA4119E1L ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[2 & 5] = object2;
                return String.format("%s is already an enemy", objectArray);
            }
            playerRelationManager2 = playerRelationManager;
        }
        Object object3 = object2;
        playerRelationManager2.doString_2((String)object3, optional.orElse((String)object3));
        long cfr_ignored_1 = 0x3967DC69FA104C9L ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[5 >> 3] = object2;
        return String.format("Added %s as an enemy", objectArray);
    }

    @CommandExecutor(subCommand={"del", "delete", "rm", "remove"})
    @CommandExecutor.Argument(value={"name"})
    private String calcString_1142(PlayerReference object) {
        long l = longValue ^ 0x49933D7FF908L;
        enemyCommand enemyCommand2 = object2;
        Object object2 = object;
        object = enemyCommand2;
        PlayerRelationManager playerRelationManager = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
        String string = MobEffectInstanceUtil.getString();
        object2 = ((PlayerReference)object2).name();
        PlayerRelationManager playerRelationManager2 = playerRelationManager;
        Object object3 = object2;
        if (string != null) {
            if (!playerRelationManager2.isEnemy((String)object3)) {
                long cfr_ignored_0 = 0x4A61A3268E529EDEL ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[3 & 4] = object2;
                return String.format("%s is not an enemy", objectArray);
            }
            playerRelationManager2 = playerRelationManager;
            object3 = object2;
        }
        playerRelationManager2.removeEnemy((String)object3);
        long cfr_ignored_1 = 0x183480995FC2AF81L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 >> 2] = object2;
        return String.format("Removed %s as an enemy", objectArray);
    }

    @CommandExecutor(subCommand={"clear"})
    private String getString_2() {
        long l = longValue ^ 0x17FFF2F17A2BL;
        JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().setPlayerRelationState(PlayerRelation$State.ENEMY);
        long cfr_ignored_0 = 0x41199DCB4245AC95L ^ l;
        return "Cleared enemies";
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                enemyCommand.longValue = VectorUtil.calcUtil3_2(-7777924426411437922L, -5011539678687321627L, MethodHandles.lookup().lookupClass()).calcLong_10(72283944308030L);
                enemyCommand.listOfObject = new Object[41];
                enemyCommand.listOfString_2 = new String[41];
                enemyCommand.doVoid_1095();
                enemyCommand.map = new HashMap<K, V>(13);
                var0 = enemyCommand.longValue ^ 83227482505501L;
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
                var6_5 = "ur>\u00e5\u00bd\u00c8\u00b2\u00af\u0019\u0007\u00d3\u0095\r;\u00ce\u009e\u0018=k\u00c0D\u00ba\u00d9\u00ff8H\u0082O\u00c2\u0018\u0019Y?\u00f2\u00ad\u009cJ\u00f8\u00c3p\u00c9 Q\u00c5\u00a7\u009a\u00bf\u0085\u001f\u00b5\u00ce\u00cf$F\u00f4^\u0094\u00f8\u00b9\u00ef\u00caYZ\r\u0099n\u0097\u009f\u00cc\u00ef\u00be\u00d1{\u00a50\u0003!\u0018\u0013\u009a\u0007\u0011v\u008bR;\u00f5\u00b2\u00f3\u0081c\u0015\u00a8\u001e=\u00ed\u0011V\u001a\u009eY:_&uy\u00ad\u0090\u00ad\u0096/\u00c2K\u00dfcO\u00c3\n}\u000b%J\u00fe\u0010?Wa*\u00ae\u00d5\u0089\u00e8Yb\u00cfH\u0017\u0016\u00c7\u00aa((<\u00a9\u00dc\u00d5[\u000e\u0091\u009e\u0094Ut)\u00cc\u00dd\u00c5\u00f0\u0087\u00e0I\u00b2\u00b7\u00ba5I\u00d4u\u001a}Ni]\u001d+\u00eb\\\u00f9\u00e4\u00e5\f(\u00f9t\u00a9\u00cd\u00b7\u00fa\u00be\u001b,\u00f8\u0098\u009c\u00a4\u00b1\u0010\u00a3`\u00d1\u00d6CU\u0013\u008c\u008e\u00fc\u001e\u00de^r\u00e1\u00d3\u00cf\u000ei\u00c5:\u00db\u0000l\u0007";
                var8_6 = "ur>\u00e5\u00bd\u00c8\u00b2\u00af\u0019\u0007\u00d3\u0095\r;\u00ce\u009e\u0018=k\u00c0D\u00ba\u00d9\u00ff8H\u0082O\u00c2\u0018\u0019Y?\u00f2\u00ad\u009cJ\u00f8\u00c3p\u00c9 Q\u00c5\u00a7\u009a\u00bf\u0085\u001f\u00b5\u00ce\u00cf$F\u00f4^\u0094\u00f8\u00b9\u00ef\u00caYZ\r\u0099n\u0097\u009f\u00cc\u00ef\u00be\u00d1{\u00a50\u0003!\u0018\u0013\u009a\u0007\u0011v\u008bR;\u00f5\u00b2\u00f3\u0081c\u0015\u00a8\u001e=\u00ed\u0011V\u001a\u009eY:_&uy\u00ad\u0090\u00ad\u0096/\u00c2K\u00dfcO\u00c3\n}\u000b%J\u00fe\u0010?Wa*\u00ae\u00d5\u0089\u00e8Yb\u00cfH\u0017\u0016\u00c7\u00aa((<\u00a9\u00dc\u00d5[\u000e\u0091\u009e\u0094Ut)\u00cc\u00dd\u00c5\u00f0\u0087\u00e0I\u00b2\u00b7\u00ba5I\u00d4u\u001a}Ni]\u001d+\u00eb\\\u00f9\u00e4\u00e5\f(\u00f9t\u00a9\u00cd\u00b7\u00fa\u00be\u001b,\u00f8\u0098\u009c\u00a4\u00b1\u0010\u00a3`\u00d1\u00d6CU\u0013\u008c\u008e\u00fc\u001e\u00de^r\u00e1\u00d3\u00cf\u000ei\u00c5:\u00db\u0000l\u0007".length();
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
                    var9_3[var7_4++] = enemyCommand.calcString_1143(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00c8\u00e02\u0093%\u00ef6\u00a2\u0084\u00b0\u00ff'\u00bd\u0004T\u0013}h.\u00ba\u00a5\f\u0002\u00b7\u0082p\u00c4/I\u0097\u00aeD(\u008eJ\u00f1D\u00cfc1\u000b6\u00a3L_\u009d\u00ae\u00a0\u00f8k\u00905\u0010\u00ac&\u00bc\u0089j\u00bf\u00bf\u00c8\u00c6\u00c6\u008a\u00e4\u00c0\u00eb\u00ba\u00ad\u00deH\u00da\u00ab";
                    var8_6 = "\u00c8\u00e02\u0093%\u00ef6\u00a2\u0084\u00b0\u00ff'\u00bd\u0004T\u0013}h.\u00ba\u00a5\f\u0002\u00b7\u0082p\u00c4/I\u0097\u00aeD(\u008eJ\u00f1D\u00cfc1\u000b6\u00a3L_\u009d\u00ae\u00a0\u00f8k\u00905\u0010\u00ac&\u00bc\u0089j\u00bf\u00bf\u00c8\u00c6\u00c6\u008a\u00e4\u00c0\u00eb\u00ba\u00ad\u00deH\u00da\u00ab".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = enemyCommand.calcString_1143(var10_9).intern();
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
        enemyCommand.listOfString = var9_3;
        enemyCommand.listOfString_1 = new String[9];
        enemyCommand.listOfString[0] = "V\u00d7\u00df\u00bf\u00ea\u0096\u00c9o";
        enemyCommand.listOfString_2[8] = "java/lang/Void";
        enemyCommand.listOfString_2[10] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_524(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1143(byte[] byArray) {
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

    private static String calcString_1144(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x53E9;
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
            enemyCommand.listOfString_1[n2] = enemyCommand.calcString_1143(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1385(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = enemyCommand.calcString_1144(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1581(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1368(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 18;
            case 2 -> 47;
            case 3 -> 16;
            case 4 -> 12;
            case 5 -> 44;
            case 6 -> 30;
            case 7 -> 59;
            case 8 -> 1;
            case 9 -> 63;
            case 10 -> 20;
            case 11 -> 26;
            case 12 -> 39;
            case 13 -> 4;
            case 14 -> 31;
            case 15 -> 51;
            case 16 -> 22;
            case 17 -> 0;
            case 18 -> 24;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 32;
            case 22 -> 61;
            case 23 -> 29;
            case 24 -> 48;
            case 25 -> 28;
            case 26 -> 38;
            case 27 -> 55;
            case 28 -> 19;
            case 29 -> 3;
            case 30 -> 8;
            case 31 -> 21;
            case 32 -> 10;
            case 33 -> 13;
            case 34 -> 52;
            case 35 -> 27;
            case 36 -> 62;
            case 37 -> 6;
            case 38 -> 49;
            case 39 -> 35;
            case 40 -> 41;
            case 41 -> 57;
            case 42 -> 14;
            case 43 -> 23;
            case 44 -> 17;
            case 45 -> 36;
            case 46 -> 40;
            case 47 -> 42;
            case 48 -> 58;
            case 49 -> 37;
            case 50 -> 25;
            case 51 -> 2;
            case 52 -> 7;
            case 53 -> 54;
            case 54 -> 53;
            case 55 -> 45;
            case 56 -> 50;
            case 57 -> 34;
            case 58 -> 46;
            case 59 -> 5;
            case 60 -> 60;
            case 61 -> 33;
            case 62 -> 43;
            default -> 9;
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
        enemyCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1095() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\rJ\u0006k\\\u0005\u0011P\u00047F\u0011\u0001SO&B\u0019\u0007V\u0015kG\u001d\u0012TO\u05c0";
        objectArray[1] = "h5U'\u001dTh5B{\u0011[r~Be\u0011Nu\u000f\u0010<A";
        objectArray[2] = "vf)`!?j|+<;+z\u007f`-?#|z:`2:p:(+2>lf+`0%ty/ 7dxf)`\u0003&xm+<\u0001/\u007fq<+=)|";
        objectArray[3] = "l\fk\u0016\u001eNg\u0003zYcVt\u0004s\u0010";
        objectArray[4] = "\u001eis\u000e\u000b\u001f\u0002sqR\u0011\u000b\u0012p:C\u0015\u0003\u0014u`\u000e\u0010\u0007\u0001w:\u009a";
        objectArray[5] = "Kt\u0019u}\u0001Wn\u001b)g\u0015GmP8c\u001dAh\nun\u0004M(\u0018>n\u0000Qt\u001bul\u001bIk\u001f5kZEt\u0019uM\u0018Ke\u0015\tj\u0012At\u001b5l\u0011";
        objectArray[6] = "|M\u001bmR}`W\u00191HipTR Ozv\u0011\u0012,TauV\u001f\"Ta|QR7Yxv\u00112,TauV\u001f\"Ta|Q";
        objectArray[7] = "\u000e9\rtHp\u0012#\u000f(Rd\u0002 D9Vl\u0004%\u001etSh\u0011'D\u01e6";
        objectArray[8] = Void.TYPE;
        enemyCommand.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "v\u0000\b]g\r\u0003 \u0003RvBb.\bYr\u0018\u0016";
        objectArray[10] = Boolean.TYPE;
        enemyCommand.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "ae0\u001bg\u0019}\u007f2G}\rm|yVy\u0005ky#\u001b\u044a";
        objectArray[12] = "\u001e9\u000b}K\u0006\u00001\u00112*\u0003\u00001\u0012r\u0004\u001f";
        objectArray[13] = "\u001f.g\u0005-Z\u0014!vJLT\u001f*r\u0010";
        objectArray[14] = "O4N\u0019\u0011WS.LE\u000bCC-\u0007T\u000fKE(]\u0019\u0002RIh\\C\nNShFU\tGC2Z\u00193NA?LE1GL']^\fL\u0004\u0015]V\u0017G";
        objectArray[15] = "@S\u0003\u000e\u0005X^[\u0019AgDYF";
        objectArray[16] = "T\tUo5WH\u0013W3/CX\u0010\u001c\"+K^\u0015Fo&RRUG5.NHU]#-GX\u000fAo\u0017NZ\u0002W3\u0015GW\u001aF((L";
        objectArray[17] = "4\u0005@'+O*\rZhLN;\u0016W2jH";
        objectArray[18] = "` \u0004#\u0017~~(\u001elj\u007fx(\u001c%sdc/\u00170";
        objectArray[19] = "\u0017|jMl(\u001cs{\u0002\u0001,\u001coOI31\u0018s\u007fI";
        objectArray[20] = ",4B3a\"t8AR4Fj%\u000b !~m)\u0015R$%a4\u0005j#)\u007fF";
        objectArray[21] = ";Mq(HTpC>*u\nkTmEO\u0006i@a*\u000f\u0014yV\u0000";
        objectArray[22] = "\u0007OX\u0018dB\u000b\tO\u0004\u0005@W\f\u007f\u001chJ[\u001dIzlAV\u000b\u000f\u0017tEJ\u00122";
        objectArray[23] = "7h* Oowz:6.~df<<in\r3#k_8|9>.\u001f\u00007h* Oowz:6.";
        objectArray[24] = "p\u0015z^7td\u0011#Z\u0006ka\u00018DoswlxHmg{\u00038Z}q\u001a";
        objectArray[25] = "\u0018t\u0010\fSZ\u0012mD\fc\u0279\"1\u0015\u001a\u0012FMq\u0007\n\u0004'";
        objectArray[26] = "\u0016yV\bmr\u0012}_\u000eU\u00039\fbfU'G0\u0018\u000fi#C9\u001e";
        objectArray[27] = "m-bqyz-1?w\u001bw'\u0000ejv\u0010l/;`#af2~ \u001b!?wp)j+\"20\u0011";
        objectArray[28] = "44-\u0001n\u00148r:\u001d\u000f\u0006\tb\u007f\u00120A5f{\u001b6y4m-\u00021D2i<\u0006\u000f";
        objectArray[29] = "+\u0002g\u0010[<b\u0001r\u00001~\u0010Yu\u0000@3\u007f\u0019g\u0010VR*\tt\u001aP=j\u001bd\f1";
        objectArray[30] = "m\u0005\"jpCw_v\u007f\rEkL2\u0006<A<Mvw6\\y\rN";
        objectArray[31] = "02zh`1(6fq]=%1lz!;#\\}*10$<gpe%Y";
        objectArray[32] = "\u0001\bzE\u0004 \rNmYe\u044b<\rzL\u0014,SMh\\\u0002M\u0006]{V\u0004\"FOk@epZ]q\u0019Xv^Lu'";
        objectArray[33] = "kK\u0013BoR-A\u0003FROW\u0010\u0007I#\u00028P\u0015Y5cm@\u0006S3\f-R\u0016ER";
        objectArray[34] = "0Z`c\u001dC<\u001cw\u007f|T`\u0000m\u007f\u0011ck\bop|\u0014g\u000e{`\u0013Tu\u001em\u0001AHg\u00044<GLv\u0000\n";
        objectArray[35] = "4\u007f13Wx.%e&*x6=\u001b2Zd_y9&\u0016s8%16T\u0018";
        objectArray[36] = "l\u0014\u007fj\u001eI,\u0006o|\u007fH1\u0004qr\u0003&l\u0014\u007fj\u001eI,\u0006o|\u007f\u0018=\u0011p\"\u0000^?\u0014s\u001bEL=\u000fut\u0005^-\u0019\u0014";
        objectArray[37] = "\u00193\u0010b\u0017\u0006\u0015u\u0007~v\n_A\u001cm\u0013\u001a$6\u0010k\u0007\nKv\u0002{\u0011k\u001bh\u0003<\u001d\fG`\u0013~v";
        objectArray[38] = "zQ8\u0019p\u00106Q/G\t\u04a0JW}\u001ck\u001f'[;\u000bw~";
        objectArray[39] = "}\u007f}\u0000[\u000e1\u007fj^\"\u03a8Mt<\u0015M\u0019#8<\u0002\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "\u0015w\u00065q|\u0005jDi\u000b%\u0012e{5`q\u001ax@>du\u000f\t\u0010'v \u00049\u0000:4|~";
    }

    private static Class calcClass_982(long l, long l2) {
        Class<?> clazz = null;
        int n = enemyCommand.calcInt_1368(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            enemyCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2946(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2947(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2948(long l, long l2) {
        int n = enemyCommand.calcInt_1368(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = enemyCommand.calcClass_982(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = enemyCommand.calcClass_982(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = enemyCommand.calcField_2946(clazz3, string2, clazz2)) != null) {
                    enemyCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = enemyCommand.calcField_2947(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        enemyCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = enemyCommand.calcClass_982(967871494474569L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2946(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2947(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2948(long l, long l2) {
        int n = enemyCommand.calcInt_1368(l, l2);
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
                clazz3 = enemyCommand.calcClass_982(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = enemyCommand.calcClass_982(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = enemyCommand.calcMethod_2946(clazz, string, clazz2, n2, classArray2)) != null) {
                        enemyCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = enemyCommand.calcClass_982(967871494474569L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = enemyCommand.calcMethod_2947(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        enemyCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = enemyCommand.calcClass_982(967871494474569L, 0L);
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

    private static MethodHandle calcMethodHandle_982(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == '\u00c4' || c == 'r' || c == '\u00dc') {
                field = enemyCommand.calcField_2948(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = enemyCommand.calcMethod_2948(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1386(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = enemyCommand.calcMethodHandle_982(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1582(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(enemyCommand.class, "calcObject_1385", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(enemyCommand.class, "calcObject_1386", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

