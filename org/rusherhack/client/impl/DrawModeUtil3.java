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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.NoForceRotateMode;
import org.rusherhack.client.impl.StringBufferUtil28;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class DrawModeUtil3
extends ToggleableModule {
    private float floatValue;
    private float floatValue_1;
    private final EnumSetting<NoForceRotateMode> enumSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(-1076216207844902293L, 1953015587434841727L, MethodHandles.lookup().lookupClass()).calcLong_10(94330390928058L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public DrawModeUtil3() {
        long l = longValue ^ 0xCF12AD05494L;
        long cfr_ignored_0 = 0x4A16D527566B1841L ^ l;
        long cfr_ignored_1 = 0x5E0D9DDC7C53FAF6L ^ l;
        super("NoForceRotate", "Prevents the server from rotating you", ModuleCategory.MISC);
        DrawModeUtil3 drawModeUtil3 = this;
        long cfr_ignored_2 = 0x1F22BC68E05AF3CEL ^ l;
        drawModeUtil3.enumSetting = new EnumSetting<NoForceRotateMode>("Mode", NoForceRotateMode.NORMAL);
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        int n;
        Packet<?> class_25962;
        block13: {
            block14: {
                block12: {
                    LocalPlayer class_7462;
                    int n2;
                    block11: {
                        block10: {
                            block9: {
                                Packet<?> class_25963;
                                block8: {
                                    long l = longValue ^ 0x2CBD396BFF83L;
                                    n2 = VoidUtil8.getInt_78();
                                    class_25962 = this;
                                    class_25963 = this = eventPacket$Receive.getPacket();
                                    if (n2 != 0) break block8;
                                    if (!(class_25963 instanceof ClientboundPlayerPositionPacket)) break block9;
                                    class_25963 = this;
                                }
                                ClientboundPlayerPositionPacket cfr_ignored_0 = (ClientboundPlayerPositionPacket)class_25963;
                                if (n2 == 0) break block10;
                            }
                            return;
                        }
                        Minecraft class_3102 = Globals.Minecraft;
                        class_7462 = class_3102.player;
                        if (n2 != 0) break block11;
                        if (class_7462 == null) break block12;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        class_7462 = MonsterRoomFeature.player;
                    }
                    LocalPlayer ChatTypeDecoration = class_7462;
                    n = ((Entity)ChatTypeDecoration).tickCount;
                    if (n2 != 0) break block13;
                    if (n >= (int)longValue_1) break block14;
                }
                return;
            }
            n = StringBufferUtil28.CONST_3559[eventPacket$Receive.getStage().ordinal()];
        }
        switch (n) {
            case 1: {
                Packet<?> class_25964 = class_25962;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveAllCommand.player;
                class_25964.floatValue = ((Entity)class_7464).method_36454();
                Minecraft class_3105 = Globals.Minecraft;
                LocalPlayer class_7465 = class_3105.player;
                class_25964.floatValue_1 = ((Entity)class_7465).method_36455();
                return;
            }
            case 2: {
                RusherHackAPI.schedule(() -> {
                    long l = longValue ^ 0x54B651A359D7L;
                    Minecraft class_3102 = Globals.Minecraft;
                    float f = this.floatValue;
                    LocalPlayer class_7462 = class_3102.player;
                    ((Entity)class_7462).method_36456(f);
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    float f2 = this.floatValue;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    ((Entity)ChatTypeDecoration).yRotO = f2;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    float f3 = this.floatValue_1;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    ((Entity)class_7464).method_36457(f3);
                    Minecraft class_3105 = Globals.Minecraft;
                    float f4 = this.floatValue_1;
                    LocalPlayer class_7465 = class_3105.player;
                    ((Entity)class_7465).xRotO = f4;
                });
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[43];
        listOfString_2 = new String[43];
        DrawModeUtil3.doVoid_830();
        map = new HashMap(13);
        long l = longValue ^ 0x49DCFB6E4547L;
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
        String string = "\u0017\u00ee\u00d2\u00fa\u00b6\u00d1!/\u001a\u009d\u00d5\u0000\u00d1\u0006\u00dc\u00b6 \u00c7\u00ec\u001e\u00ae\u0095\u00a6&i\u00c7\u001d\u0098\u00a8\u00c2\u00d7`\u007fW\u00e0\u00c6\u00e4\u00d2\u00b6\u000f\u00bb2qZ\u00d3\u00db\u0019\u0019\u00fa@\u0007\u0010v51\u00f8\u001d\u0087gT\u00fd\u00970\u00b4\u0000?\u00e2>\u001a\u00d1Q\u00c8P\u00ce\f-\u00dd0\u00a0!\u0017\u00019\u0013\u0094\n\u0090\u00d3\\\u00d1\u00945GCc\u00a7 m\u00f3\u00b7\u0007}\u00db\u00dc\u00d9\u001e\u00d9;\u00b6L\u007f\u00c9G\u00b2";
        int n2 = "\u0017\u00ee\u00d2\u00fa\u00b6\u00d1!/\u001a\u009d\u00d5\u0000\u00d1\u0006\u00dc\u00b6 \u00c7\u00ec\u001e\u00ae\u0095\u00a6&i\u00c7\u001d\u0098\u00a8\u00c2\u00d7`\u007fW\u00e0\u00c6\u00e4\u00d2\u00b6\u000f\u00bb2qZ\u00d3\u00db\u0019\u0019\u00fa@\u0007\u0010v51\u00f8\u001d\u0087gT\u00fd\u00970\u00b4\u0000?\u00e2>\u001a\u00d1Q\u00c8P\u00ce\f-\u00dd0\u00a0!\u0017\u00019\u0013\u0094\n\u0090\u00d3\\\u00d1\u00945GCc\u00a7 m\u00f3\u00b7\u0007}\u00db\u00dc\u00d9\u001e\u00d9;\u00b6L\u007f\u00c9G\u00b2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = DrawModeUtil3.calcString_802(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = 2424601884825736884L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                DrawModeUtil3.listOfString[0] = "-\u009e\u00a8\u0087M\u00ae\u00b5O";
                DrawModeUtil3.listOfString_2[2] = "java/lang/Float";
                DrawModeUtil3.listOfString_2[3] = "java/lang/Void";
                DrawModeUtil3.listOfString_2[13] = "java/lang/Integer";
                return;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
    }

    private static IdentifierException calcclass_151_390(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_802(byte[] byArray) {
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

    private static String calcString_803(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4CE;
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
            DrawModeUtil3.listOfString_1[n2] = DrawModeUtil3.calcString_802(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1019(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DrawModeUtil3.calcString_803(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1157(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1014(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 46;
            case 2 -> 59;
            case 3 -> 25;
            case 4 -> 22;
            case 5 -> 0;
            case 6 -> 48;
            case 7 -> 9;
            case 8 -> 1;
            case 9 -> 35;
            case 10 -> 49;
            case 11 -> 6;
            case 12 -> 17;
            case 13 -> 16;
            case 14 -> 36;
            case 15 -> 39;
            case 16 -> 45;
            case 17 -> 2;
            case 18 -> 41;
            case 19 -> 53;
            case 20 -> 44;
            case 21 -> 26;
            case 22 -> 11;
            case 23 -> 15;
            case 24 -> 55;
            case 25 -> 58;
            case 26 -> 61;
            case 27 -> 4;
            case 28 -> 10;
            case 29 -> 13;
            case 30 -> 24;
            case 31 -> 38;
            case 32 -> 54;
            case 33 -> 29;
            case 34 -> 3;
            case 35 -> 43;
            case 36 -> 23;
            case 37 -> 5;
            case 38 -> 14;
            case 39 -> 62;
            case 40 -> 63;
            case 41 -> 51;
            case 42 -> 21;
            case 43 -> 47;
            case 44 -> 33;
            case 45 -> 34;
            case 46 -> 50;
            case 47 -> 37;
            case 48 -> 30;
            case 49 -> 27;
            case 50 -> 12;
            case 51 -> 57;
            case 52 -> 42;
            case 53 -> 56;
            case 54 -> 31;
            case 55 -> 18;
            case 56 -> 28;
            case 57 -> 52;
            case 58 -> 8;
            case 59 -> 60;
            case 60 -> 19;
            case 61 -> 32;
            case 62 -> 7;
            default -> 40;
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
        DrawModeUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_830() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "tT]BJ{tTJ\u001eFtn\u001fJ\u0000Fain\u001a]\u0017";
        objectArray[1] = "8Fjk2\u00008F}7>\u000f\"\r})>\u001a%|)qi";
        objectArray[2] = Float.TYPE;
        DrawModeUtil3.listOfString_2[2] = "java/lang/Float";
        objectArray[3] = Void.TYPE;
        DrawModeUtil3.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "g[aW\u0014~{Ac\u000b\u000ejkB(\u001a\nbmGrW\u000ffxE(\u0381";
        objectArray[5] = "\u0010\u0014Y\rT\r\f\u000e[QN\u0019\u001c\r\u0010@J\u0011\u001a\bJ\rG\b\u0016HyOI\u001a\u001e\nM";
        objectArray[6] = "^\\'>\u0004kBF%b\u001e\u007fREns\u001awT@4>\u0017nX\u0000&u\u0017jD\\%>\u001bqU[,uXS^J5|\u0013]PZ%w\u0019lH";
        objectArray[7] = "FDOWFaZ^M\u000b\\uJ]\u0006\u001aX}LX\\W]yYZ\u0006\u017d";
        objectArray[8] = "p.:7|\u0014l48kf\u0000|7szb\bz2)7o\u0011vr/|`\u0005z.s]|\u0000h\u00112}k";
        objectArray[9] = "Y\u0005$:$CR\n5uY[A\r<<";
        objectArray[10] = "-\u001c\u001b2V\r1\u0006\u0019nL\u0019!\u0005R\u007fK\n'@\u0019jA\u00166@\beT\u001dl+\nyJ\f";
        objectArray[11] = "t{[}MohaY!W{xb\u00120Ph~'Y%Zto'O'^}~'o'^}~";
        objectArray[12] = "-o\u0001FcD-o\u0016\u001aoK7$\u0016\u0004o^0UD]?";
        objectArray[13] = Integer.TYPE;
        DrawModeUtil3.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "UULvsIION*i]YL\u0005;mU_I_v`LS\ty-rT_Uc9bW{wb";
        objectArray[15] = "1\u0019L\u0001Q\u001f:\u0016]N-\u00065\u0016[\u0002\u0013\u0016";
        objectArray[16] = "\u0010IGo[e\fSE3Aq\u001cP\u000e\"Ey\u001aUTo@}\u000fW\u000e\u033d";
        objectArray[17] = "l0`\u0004kGp*bXqS`))Iu[f,s\u0004xBjlb\\|\\w1)D|Ft-uA7wu'i^IS`)b^";
        objectArray[18] = "\u001c\u0007\u007f!\"\u0018\u001c\u0007h}.\u0017\u0006Lhc.\u0002\u0001=9:vG";
        objectArray[19] = "\u001d\u000b\u0006X=q\u0001\u0011\u0004\u0004'e\u0011\u0012O\u0015#m\u0017\u0017\u0015X&i\u0002\u0015O\u04a4";
        objectArray[20] = "x\u0005";
        objectArray[21] = "G\u0019qk\u0017ML\u0016`$vCG\u001dd~";
        objectArray[22] = "fR\u0013\u0007KZ&U\u001e[4V4\u0016u\u001a]V4j\u001e_X_`WV\u0014RHY";
        objectArray[23] = "[v\u001aik\u0004\u0011l\u0016,\u0000\u000b`,In=]\u001f`\rmgbQ%Ik?\u001d\u001daJ1\u0000";
        objectArray[24] = "b1~{1q}-\u0018imne0O>39=\\!nb>1\"ew}~";
        objectArray[25] = "Q]\u0000\u0011b\u0005\u0015D\u001fQR\u0015\tY\n@\u0005EP\fR,hC\u0011K\u0016^c@XT";
        objectArray[26] = "25\f\u000b5\u001d3;IZ\u0005#O\u0000<f9\bu6G\u001d8\u00060g";
        objectArray[27] = "\u0016@\\q\u0002yRYC12bBUR+^P\u0014\u0017\u000eq\u000f\u0007\u0015\u0011K3Ju\u001e\u0012\u0002,2";
        objectArray[28] = "DecbJN\f.ius\u0014\u000e0nb\u001a\u0017tmla\u000fM\f=\u007fv\u0016s";
        objectArray[29] = "xnh~\u00056{/z:w1z2fi\n.|Rb{\u0013tv9{>\nu\u0011hf\u007fM{a)pyGJ";
        objectArray[30] = "z\b3s(\nj\t/>Z\u01a3\u0010_2g&Mh\u000f!p?s";
        objectArray[31] = "\u0005e^\u0003\u0018\r\u0005wTQj\f\u0002eaS\u0001\u0000\u0002e9Q\u0018\u0013\u0006`\u0000X\u0013\u0013\u0002\u0019";
        objectArray[32] = "<\u000e-Q\u001c,x\u00172\u0011,7h\u001b#\u000b@\u0005>Y\u007fQ\u0013R?_:\u0013T 4\\s\f,hh\u001dy]\\)~\u001bsl";
        objectArray[33] = "7febP4v7i{6\u0002M\u0004@JrD7febP4v7i{";
        objectArray[34] = ";TXIj7\u007fMG\tZ,oAV\u00136\u001e9\u0003\nIfI8\u0005O\u000b\";3\u0006\u0006\u0014Z";
        objectArray[35] = "oN\\x,\u0001+WC8\u001c\u001a;[R\"p(m\u0019\u000ex\"\u007fl\u001fK:d\rg\u001c\u0002%\u001cE;]\btl\u0004-[\u0002E";
        objectArray[36] = "\u001dnr^Za\u0012fvO6\u0463qi YN>Ng/X\r";
        objectArray[37] = "$\u000bR9bF`\u0012MyRV|\u000fXh\u0005\u0006%[\u0006\u0004c[x\u001e\u0002|3Ho\u0007";
        objectArray[38] = "!\b\u001fh-\u0014k\u0012\u0013-F\u02c8\u001aYL.9\nhROg&";
        objectArray[39] = "\u0015sEmg\u0018QjZ-W\bMwO<\u0000[\u001d*\u0011Pm^UeS\"f]\u001cz";
        objectArray[40] = "}\u0011  I\"7\u000b,e\"\u0204F@sf]<4Kp/B";
        objectArray[41] = "X\u001d(\u001f#\u001cYDqA@\u0001\b{+C&\u0018^\t4_";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "e\u0018\"K-~>Os^H([\u001f|\u00138|gSrIv\u0004eB \\08)Lz\u0012H";
    }

    private static Class calcClass_738(long l, long l2) {
        Class<?> clazz = null;
        int n = DrawModeUtil3.calcInt_1014(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DrawModeUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2214(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2215(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2216(long l, long l2) {
        int n = DrawModeUtil3.calcInt_1014(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DrawModeUtil3.calcClass_738(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DrawModeUtil3.calcClass_738(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DrawModeUtil3.calcField_2214(clazz3, string2, clazz2)) != null) {
                    DrawModeUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DrawModeUtil3.calcField_2215(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DrawModeUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DrawModeUtil3.calcClass_738(1510593463215152L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2214(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2215(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2216(long l, long l2) {
        int n = DrawModeUtil3.calcInt_1014(l, l2);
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
                clazz3 = DrawModeUtil3.calcClass_738(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DrawModeUtil3.calcClass_738(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DrawModeUtil3.calcMethod_2214(clazz, string, clazz2, n2, classArray2)) != null) {
                        DrawModeUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DrawModeUtil3.calcClass_738(1510593463215152L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DrawModeUtil3.calcMethod_2215(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DrawModeUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DrawModeUtil3.calcClass_738(1510593463215152L, 0L);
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

    private static MethodHandle calcMethodHandle_738(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == 'D' || c == 'b' || c == '\u00ed') {
                field = DrawModeUtil3.calcField_2216(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DrawModeUtil3.calcMethod_2216(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1020(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DrawModeUtil3.calcMethodHandle_738(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1158(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DrawModeUtil3.class, "calcObject_1019", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DrawModeUtil3.class, "calcObject_1020", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

