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
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class sendCommand
extends Command {
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public sendCommand() {
        block0: {
            long l = longValue ^ 0x4F8A28EAE477L;
            Setting[] settingArray = sendCommand.getSettingArray_20();
            sendCommand sendCommand2 = this;
            long cfr_ignored_0 = 0x614626E14A585ECAL ^ l;
            long cfr_ignored_1 = 0x7686A99451129492L ^ l;
            super("send", "Send a chat message to the server");
            String[] stringArray = new String[2 ^ 3];
            long cfr_ignored_2 = 0x4864D86B11E5FCD0L ^ l;
            stringArray[2 & 5] = "chat";
            sendCommand2.addAliases(stringArray);
            Setting[] settingArray2 = settingArray;
            if (Setting.isEnabled_2550()) break block0;
            sendCommand.setSettingArray_20(new Setting[4]);
        }
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"string"})
    private void setStringCapture(StringCapture object) {
        block6: {
            long l;
            block5: {
                Minecraft class_3102;
                block4: {
                    l = longValue ^ 0x18E0B0E280B7L;
                    Setting[] settingArray = sendCommand.getSettingArray_20();
                    sendCommand sendCommand2 = object2;
                    Object object2 = object;
                    object = sendCommand2;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (settingArray == null) break block4;
                    Minecraft SaveAllCommand = MonsterRoomFeature;
                    if (SaveAllCommand.level == null) break block5;
                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                }
                if (class_3102.player != null) break block6;
            }
            long cfr_ignored_0 = 0x6A81DE00F696A9AL ^ l;
            throw new ValidationException("You must be in-game to use this command.");
        }
        if (((String)(object2 = ((StringCapture)object2).string())).startsWith("/")) {
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3105.player;
            String string = ((String)object2).substring(2 ^ 3);
            ClientPacketListener TrapezoidHeight = class_7462.connection;
            TrapezoidHeight.method_45730(string);
            return;
        }
        Minecraft SaveOffCommand = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = SaveOffCommand.player;
        Object object3 = object2;
        ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
        VeryBiasedToBottomHeight.method_45729((String)object3);
    }

    public static void setSettingArray_20(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_20() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                sendCommand.longValue = VectorUtil.calcUtil3_2(6858752675146705204L, -4585414983264935274L, MethodHandles.lookup().lookupClass()).calcLong_10(248814297969097L);
                var9 = sendCommand.longValue ^ 79162468641673L;
                sendCommand.listOfObject = new Object[34];
                sendCommand.listOfString_2 = new String[34];
                sendCommand.doVoid_603();
                sendCommand.map = new HashMap<K, V>(13);
                sendCommand.setSettingArray_20(new Setting[1]);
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
                var4_5 = "K\u00c4JS\u0084\u00b6cZ\u00e1\u001c\u00aev\u008fi\u00a4\u00fa\u00d3\u00cf\u0016]j\u00fc\u00e4\"\u0089\u00a5U\u00be\"\u0097?\u00ed\u00e3\u0086\u008c\u00da\u0003XQ\u00f8\u0004\u00e6y\u00d3\u00a9\u00bf\u00a3\u00faP\u0000\f\u00bfS2\u0017t\u00b4\u00074\u00f3c\u00cc\u0097W\u009ars\u008au\u00d6\u00b7\u009c\u00a8\u00e7!\u00d00{&o\u0010\u00eb\u001f\u00a3\u00e6\u00cd\u00ce\u0001P\u0090\u008d\u00fa\u0010\u009eAY\u00fb";
                var6_6 = "K\u00c4JS\u0084\u00b6cZ\u00e1\u001c\u00aev\u008fi\u00a4\u00fa\u00d3\u00cf\u0016]j\u00fc\u00e4\"\u0089\u00a5U\u00be\"\u0097?\u00ed\u00e3\u0086\u008c\u00da\u0003XQ\u00f8\u0004\u00e6y\u00d3\u00a9\u00bf\u00a3\u00faP\u0000\f\u00bfS2\u0017t\u00b4\u00074\u00f3c\u00cc\u0097W\u009ars\u008au\u00d6\u00b7\u009c\u00a8\u00e7!\u00d00{&o\u0010\u00eb\u001f\u00a3\u00e6\u00cd\u00ce\u0001P\u0090\u008d\u00fa\u0010\u009eAY\u00fb".length();
                var3_7 = 80;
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
                    var7_3[var5_4++] = sendCommand.calcString_498(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00f8\u00f8\u00c3\u0016z\u00d3\u0080 f\u00cfM\u001ca\u0011\u00f5:+\u00fa\u00f9\u00b4}\u0091\u00c5\u001d\u00d7e\u00e2\u00fc\u00a4\u0080\u008cw\u00e2\u0011[#\u00ac\u00bfQ\u00ca\u00b7!\u00cc\u001c\b\u00f0\u008a\u0012\u0097\u00d9%\u00de\u009d2\u00dc\u0003b\u0001\b,Z\u00c7\\\u0080\u0010l\u00c9\u009aKkNpR\u00e3\u000b\u00c9.+c4R";
                    var6_6 = "\u00f8\u00f8\u00c3\u0016z\u00d3\u0080 f\u00cfM\u001ca\u0011\u00f5:+\u00fa\u00f9\u00b4}\u0091\u00c5\u001d\u00d7e\u00e2\u00fc\u00a4\u0080\u008cw\u00e2\u0011[#\u00ac\u00bfQ\u00ca\u00b7!\u00cc\u001c\b\u00f0\u008a\u0012\u0097\u00d9%\u00de\u009d2\u00dc\u0003b\u0001\b,Z\u00c7\\\u0080\u0010l\u00c9\u009aKkNpR\u00e3\u000b\u00c9.+c4R".length();
                    var3_7 = 64;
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
                    var7_3[var5_4++] = sendCommand.calcString_498(var8_9).intern();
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
        sendCommand.listOfString = var7_3;
        sendCommand.listOfString_1 = new String[4];
        sendCommand.listOfString[3] = "\u00a0\u00de\u008b\u00deR\u00a5tF";
        sendCommand.listOfString_2[1] = "java/lang/Boolean";
        sendCommand.listOfString_2[4] = "java/lang/Void";
        sendCommand.listOfString_2[17] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_276(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_498(byte[] byArray) {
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

    private static String calcString_499(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x378B;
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
            sendCommand.listOfString_1[n2] = sendCommand.calcString_498(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_707(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = sendCommand.calcString_499(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_795(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_712(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 2;
            case 2 -> 58;
            case 3 -> 33;
            case 4 -> 1;
            case 5 -> 22;
            case 6 -> 18;
            case 7 -> 56;
            case 8 -> 47;
            case 9 -> 8;
            case 10 -> 60;
            case 11 -> 20;
            case 12 -> 34;
            case 13 -> 50;
            case 14 -> 61;
            case 15 -> 7;
            case 16 -> 31;
            case 17 -> 52;
            case 18 -> 12;
            case 19 -> 38;
            case 20 -> 23;
            case 21 -> 45;
            case 22 -> 37;
            case 23 -> 14;
            case 24 -> 62;
            case 25 -> 32;
            case 26 -> 53;
            case 27 -> 51;
            case 28 -> 40;
            case 29 -> 35;
            case 30 -> 21;
            case 31 -> 5;
            case 32 -> 15;
            case 33 -> 43;
            case 34 -> 29;
            case 35 -> 55;
            case 36 -> 10;
            case 37 -> 9;
            case 38 -> 28;
            case 39 -> 44;
            case 40 -> 54;
            case 41 -> 42;
            case 42 -> 4;
            case 43 -> 17;
            case 44 -> 24;
            case 45 -> 63;
            case 46 -> 16;
            case 47 -> 3;
            case 48 -> 49;
            case 49 -> 57;
            case 50 -> 46;
            case 51 -> 36;
            case 52 -> 11;
            case 53 -> 59;
            case 54 -> 30;
            case 55 -> 19;
            case 56 -> 27;
            case 57 -> 25;
            case 58 -> 39;
            case 59 -> 6;
            case 60 -> 26;
            case 61 -> 0;
            case 62 -> 41;
            default -> 48;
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
        sendCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_603() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "js\tQ-0vi\u000b\r7$fj@\u001c07`/\u001d\u001a+1lo\tQ\f qu\u0007\u00118";
        objectArray[1] = Boolean.TYPE;
        sendCommand.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "[%L\u0003K8G?N_Q,W<\u0005NU$Q9_\u0003P D;\u0005\u0225";
        objectArray[3] = "CD\u0004\b\u0016`j}\u0018\u0012\u0014<pi\b\u0011_-wz\u000eT\u0002+l|\u0002\u0014\u0016`Km\u001f\u000e\u0018 \u007f3";
        objectArray[4] = Void.TYPE;
        sendCommand.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "xS\u0011\u0011'\u001ddI\u0013M=\ttJX\\:\u001ar\u000f\u0015P8\u0005vO\u0012\u0011\u0014\ndU\u0004^6\u001cTN\u001bR4\u0006s";
        objectArray[6] = ")\u000eF7Qi\\.M8@&!6^?IoI";
        objectArray[7] = "\u0018\rp,\u0016\u001e\u0018\rgp\u001a\u0011\u0002Fgn\u001a\u0004\u0005757J";
        objectArray[8] = "Q5\u001c,)rx\f\u00006+.b\u0018\u00105`?e\u000b\u0016p=9~\r\u001a0)rY\u001c\u0007*'2mB";
        objectArray[9] = "\u0013P\u007f\bQx\u000fJ}TKl\u001fI6EOd\u0019Ll\bB}\u0015\f~CBy\tP}\b@b\u0011OyHG#\u001dP\u007f\bfc\u001fJyHW_\u0019D}TFc\u001fG";
        objectArray[10] = "\\\u000eI`\u001f=W\u0001X/b%D\u0006Qf";
        objectArray[11] = "1&Ps}o-<R/g{=?\u0019>`h;zT2bw?:Ssnh9!Z8anp\u0007C/ft9\u0017V-{o,1";
        objectArray[12] = "0sl\u007f\u001e_0s{#\u0012P*8{=\u0012E-I+`C";
        objectArray[13] = "[\u0018wQr%[\u0018`\r~*AS`\u0013~?F\"4K)";
        objectArray[14] = ">Np\u0002Xo>Ng^T`$\u0005g@Tu#t2\u001f\u0001";
        objectArray[15] = "pXQ\u001e5MpXFB9Bj\u0013F\\9Wmb\u0013\u0003`";
        objectArray[16] = "\u00179j\u0011\u0018/\u000b#hM\u0002;\u001b #\\\u00063\u001d%y\u0011\u000b*\u0011eJS\u00058\u0019'~";
        objectArray[17] = Integer.TYPE;
        sendCommand.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "iT\u0011\n;Ib[\u0000EZGiP\u0004\u001f";
        objectArray[19] = "e\u0019_z?'<YJ+@:)_D\"/AjN@611,\u0014T6@";
        objectArray[20] = "/|C\n}kox\u000f`\u03daVh'\u0002\u0002zkh#\u001c`";
        objectArray[21] = "\u0014f \u0003kNHb,\u000f\u0016\u0458->6\u0016wI\\h-\fvt\u00169q\u0007tLB{~\u0005\u0016";
        objectArray[22] = "#\ru?*\u0012h\u001b4~U\u0007r\u001coo\u0002P,K7\u0003dX\"\u001asljUs\u0015";
        objectArray[23] = "rr\u00078VB%q\f?.M%c~2OM2bLV\u0012E,uW9\u0014Zxf7m\u0014\u001b(m\u000f9V\u0014*\u000f";
        objectArray[24] = "\u00132n&] O6b* s*jo)@`\u0013(jr\u001b\u001a\u00178j#Z#U=1x ";
        objectArray[25] = "\u0002&LJ8\u0006\u001a'\u001eK_\r\u0006eNJ3?W$\u0011\u0017nhTrK_.\u0018\u0012(___SQ&OOg\u0007\u0013)M-";
        objectArray[26] = "\u001fNJ+zB\u0011C\u001b$\u0002CO\u0012\u001f,U\u0016\u001fCG@k\u0012L\u0018\u001c.s\u0013\u001e\u0019";
        objectArray[27] = "Q\t\u00061R\u0017\u001a\u001fGp-\u0002\u0000\u0018\u001cazU_EG\rGT\u001c\u000f\u0002wQS^\u0005";
        objectArray[28] = ".\u001c)\u001dwC6\u001d{\u001c\u0010H*_+\u001d|z{\u001etA(-xH.\ba]>\u0012:\b\u0010\u0016}\u001c*\u0018(B?\u0013(z";
        objectArray[29] = "_L\u0017lh>\u0003H\u001b`\u0015\u057af\u0014\u0001yt9\u0017B\u001acu\u0004";
        objectArray[30] = "\u0011\\eY@\"W\u0006qY1)R^zWJ\rOK`+\u000e9KEq[Hc_E\u0000QW.LL=QS0.";
        objectArray[31] = "Y\u007fx-v3\bu&&\u0015hXOsak1L48w*p";
        objectArray[32] = "49\u0003\u001a\u000f\u001frc\u0017\u001a~\u0014v8\u001d\u0014\u0004\u000em=f\u0003@\u00053lW\u0005\u001b\u000fkRY\u0003\u001b\u001dz\"\u001fY\u000f\u001d\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "|*\u000eB\u007f+8s\u0019D\u001e=Bq\u0002Gl`27XSl\u0011}%\fPoa;\u007f\u0018P\u001e";
    }

    private static Class calcClass_532(long l, long l2) {
        Class<?> clazz = null;
        int n = sendCommand.calcInt_712(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            sendCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1596(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1597(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1598(long l, long l2) {
        int n = sendCommand.calcInt_712(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = sendCommand.calcClass_532(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = sendCommand.calcClass_532(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = sendCommand.calcField_1596(clazz3, string2, clazz2)) != null) {
                    sendCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = sendCommand.calcField_1597(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        sendCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = sendCommand.calcClass_532(1272641797595216L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1596(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1597(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1598(long l, long l2) {
        int n = sendCommand.calcInt_712(l, l2);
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
                clazz3 = sendCommand.calcClass_532(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = sendCommand.calcClass_532(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = sendCommand.calcMethod_1596(clazz, string, clazz2, n2, classArray2)) != null) {
                        sendCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = sendCommand.calcClass_532(1272641797595216L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = sendCommand.calcMethod_1597(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        sendCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = sendCommand.calcClass_532(1272641797595216L, 0L);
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

    private static MethodHandle calcMethodHandle_532(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d9' || c == 't' || c == 'l' || c == 'Y') {
                field = sendCommand.calcField_1598(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = sendCommand.calcMethod_1598(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_708(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = sendCommand.calcMethodHandle_532(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_796(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(sendCommand.class, "calcObject_707", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(sendCommand.class, "calcObject_708", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

