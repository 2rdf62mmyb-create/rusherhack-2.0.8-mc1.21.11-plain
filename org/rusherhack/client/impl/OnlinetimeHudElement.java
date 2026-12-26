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
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.protocol.Packet;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.Mode6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class OnlinetimeHudElement
extends TextHudElement {
    private final EnumSetting<Mode6> enumSetting;
    private static final Timer CONST_1332;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private String calcString_285(long l) {
        int n;
        long l2 = longValue ^ 0x6A094CFAFC2CL;
        long l3 = TimeUnit.MILLISECONDS.toHours(l);
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        long l4 = TimeUnit.MILLISECONDS.toMinutes(l -= TimeUnit.HOURS.toMillis(l3));
        l -= TimeUnit.MINUTES.toMillis(l4);
        l = TimeUnit.MILLISECONDS.toSeconds(l);
        switch (((Mode6)((Object)this.enumSetting.getValue())).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                long cfr_ignored_0 = 0x609CF33EC9C1F548L ^ l2;
                Object[] objectArray = new Object[3];
                objectArray[3 >> 2] = l3;
                objectArray[2 ^ 3] = l4;
                objectArray[2] = l;
                return String.format("%02d:%02d:%02d", objectArray);
            }
            case 0: 
        }
        long cfr_ignored_1 = 0x71FD5CEE67720850L ^ l2;
        String string = "`pe|*a7gi4`pey,z0` gi4`peg w*z!g";
        block4: while (true) {
            n = 0;
            do {
                if (n != 0) continue block4;
                string = ElementBase.calcString_82(string);
                n = 3;
            } while (stringArray != null);
            break;
        }
        Object[] objectArray = new Object[n];
        objectArray[2 & 5] = l3;
        objectArray[4 ^ 5] = l4;
        objectArray[2] = l;
        return String.format(string, objectArray);
    }

    public OnlinetimeHudElement() {
        long l = longValue ^ 0x4B49CEC3D44BL;
        OnlinetimeHudElement onlinetimeHudElement = this;
        long cfr_ignored_0 = 0x33FF2932B1393647L ^ l;
        long cfr_ignored_1 = 0x2906772D09A2EDA0L ^ l;
        super("OnlineTime", (3 ^ 3) != 0);
        OnlinetimeHudElement onlinetimeHudElement2 = this;
        long cfr_ignored_2 = 0x29CD40C4BCC08202L ^ l;
        onlinetimeHudElement2.enumSetting = new EnumSetting<Mode6>("Format", Mode6.LONG);
        onlinetimeHudElement.setDescription(ElementBase.calcString_82("\u0011| 41}(qe`-qed)u<q74-u64'q zex*s\"q!4,z1{e`-qeg f3q74,ze`-}646q6g,{+:eA6q#a)4#{74!q1q7y,z,z\"4-{24(a&|e`,y 4<{04-u3qex r14*z)}+qev r*f 4wvw`e\u007f,w.gem*a"));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.enumSetting;
        onlinetimeHudElement.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                OnlinetimeHudElement.longValue = VectorUtil.calcUtil3_2(-4125684791350202164L, 5166886590596564209L, MethodHandles.lookup().lookupClass()).calcLong_10(226322856557126L);
                OnlinetimeHudElement.listOfObject = new Object[58];
                OnlinetimeHudElement.listOfString_2 = new String[58];
                OnlinetimeHudElement.doVoid_423();
                OnlinetimeHudElement.map = new HashMap<K, V>(13);
                var0 = OnlinetimeHudElement.longValue ^ 57312779336451L;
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
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "\u001b\u00e6\u001c\\\u0084j\u00c8q\u00ce\u00a9!v\u00f5gQ5\u0018C{\u008d\u0089\u00a3\u00f3\"\u008aD:\u0093\u0006\u00a5\bH-\u00e2!\u00ba\u00a1?\u00ad\u00daA8\u00bd\\T\u00cde[\u0080\u00ca\u0096\u001e\u00af\u0080F\u00ecCL\u00d2Ky\u00f7RX1\u00ae\u00af\r+\u009dz \u00e3aa\u00dbK\u0006\u0002\u0014+\u0093\u00da\u0094\n\u00e2\u00f2{\u00d0xk\u0088c\u0002S_\u0018A8\u0000{\u00ea\u0080\u00c7)\u00d9\u00f0\u0094Vo5\u0087v\u000f2\u0084\u007f<Q2+\u0001\u001e\u00c4j\u001c\u0087\u00bf\u001a\u00e3\u00bez\u00ab\u00d1b\u0002\u00c1\u0006x\u009c\u00c7\u00bb\u00fb\u00d6\u0089`\u001b\u00f8\u0007LB.\u000e\u00ed1\u0018\u0090_9or\u0086\u009e[\u00d3AL\u0082Y\u0002\u00a6$\u00e0\u0086BYc\u000b\f@\u0010\u00ec\u00fa+\u00c1\u008cO\u009bb\t\u0001&\u00aa.\u0019>\u00cd";
                var8_6 = "\u001b\u00e6\u001c\\\u0084j\u00c8q\u00ce\u00a9!v\u00f5gQ5\u0018C{\u008d\u0089\u00a3\u00f3\"\u008aD:\u0093\u0006\u00a5\bH-\u00e2!\u00ba\u00a1?\u00ad\u00daA8\u00bd\\T\u00cde[\u0080\u00ca\u0096\u001e\u00af\u0080F\u00ecCL\u00d2Ky\u00f7RX1\u00ae\u00af\r+\u009dz \u00e3aa\u00dbK\u0006\u0002\u0014+\u0093\u00da\u0094\n\u00e2\u00f2{\u00d0xk\u0088c\u0002S_\u0018A8\u0000{\u00ea\u0080\u00c7)\u00d9\u00f0\u0094Vo5\u0087v\u000f2\u0084\u007f<Q2+\u0001\u001e\u00c4j\u001c\u0087\u00bf\u001a\u00e3\u00bez\u00ab\u00d1b\u0002\u00c1\u0006x\u009c\u00c7\u00bb\u00fb\u00d6\u0089`\u001b\u00f8\u0007LB.\u000e\u00ed1\u0018\u0090_9or\u0086\u009e[\u00d3AL\u0082Y\u0002\u00a6$\u00e0\u0086BYc\u000b\f@\u0010\u00ec\u00fa+\u00c1\u008cO\u009bb\t\u0001&\u00aa.\u0019>\u00cd".length();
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
                    var9_3[var7_4++] = OnlinetimeHudElement.calcString_286(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "7\u0013\u00d7\u001b\u00b4\u008c\u00b1x6~\u00cc\u00b6\u0092\u0090`\u00b1\u00e6\u00ebC\u00fe.\u00cb\u008dv\u0081\u00920\b2TZ\u00cdJxI\u00ae?\u00a1\u00c9?_NS\u0089\u00d3$\u0099\u00d1\u00a6(\u0094\u0014\u00c5{\u0000+\u0088\u00c5\u00ce\u0000\u00d3\u00ac\u008e>\u00c3\u00c9q2n*\u00e2V\u00cd\u00e2\u001c\u00bd\u00d7\u00c9\u00bb\u00d3SC\u00dckp\u00b2JO\u00ca/2;\u00e5\u00c1l \u009b\n'\u00faP\u00b9W\u00a2Ur\u0094\u00fa\u00fb6\u001dT~\u00fa\u00d6\u0019\u0013S[\u00c02\u00ea\u00b0*\u00b8\u00d3\u00d5\u0015L\u0098F\u00d9xY\u0098X\u001c\u0016\u00ab\u00b0\u00bd\u00bd\u008a$\u0010\fM\u0010[c6\u00f7,\u00cc\u00a8\u00e7p*\u0096\u00fe)\u0096\u0093\u0002H\u00e3\u00e4\u009a-\u00dc\u00e0\u00af\u00820\u00e2*\u00d8\u0010*HA\u0083\u00ec\u0013\u0094\u00ff\u0017\u00e8\u00f80\u008b.\u00a6\u008e\u00d5\u00d3\u00cd&\tn\u0087\u001c\u00ed\u00dfuv\u008e\u00c9\u00f8\u001bg\u0089\u0014\u0019\u00c5!\fN\u0081\\=\u00e2\u00ccb\u0014(c\u00de\u00e7}<V\u0018\u00d7\u001e\u0097\u00073\u00d7\u0016\u001a\u00a8\u00b1\u00b5\u00ebj\u00db\u00ac\u00f0[Sk,\u00c5+\u009c\t";
                    var8_6 = "7\u0013\u00d7\u001b\u00b4\u008c\u00b1x6~\u00cc\u00b6\u0092\u0090`\u00b1\u00e6\u00ebC\u00fe.\u00cb\u008dv\u0081\u00920\b2TZ\u00cdJxI\u00ae?\u00a1\u00c9?_NS\u0089\u00d3$\u0099\u00d1\u00a6(\u0094\u0014\u00c5{\u0000+\u0088\u00c5\u00ce\u0000\u00d3\u00ac\u008e>\u00c3\u00c9q2n*\u00e2V\u00cd\u00e2\u001c\u00bd\u00d7\u00c9\u00bb\u00d3SC\u00dckp\u00b2JO\u00ca/2;\u00e5\u00c1l \u009b\n'\u00faP\u00b9W\u00a2Ur\u0094\u00fa\u00fb6\u001dT~\u00fa\u00d6\u0019\u0013S[\u00c02\u00ea\u00b0*\u00b8\u00d3\u00d5\u0015L\u0098F\u00d9xY\u0098X\u001c\u0016\u00ab\u00b0\u00bd\u00bd\u008a$\u0010\fM\u0010[c6\u00f7,\u00cc\u00a8\u00e7p*\u0096\u00fe)\u0096\u0093\u0002H\u00e3\u00e4\u009a-\u00dc\u00e0\u00af\u00820\u00e2*\u00d8\u0010*HA\u0083\u00ec\u0013\u0094\u00ff\u0017\u00e8\u00f80\u008b.\u00a6\u008e\u00d5\u00d3\u00cd&\tn\u0087\u001c\u00ed\u00dfuv\u008e\u00c9\u00f8\u001bg\u0089\u0014\u0019\u00c5!\fN\u0081\\=\u00e2\u00ccb\u0014(c\u00de\u00e7}<V\u0018\u00d7\u001e\u0097\u00073\u00d7\u0016\u001a\u00a8\u00b1\u00b5\u00ebj\u00db\u00ac\u00f0[Sk,\u00c5+\u009c\t".length();
                    var5_7 = 232;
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
                    var9_3[var7_4++] = OnlinetimeHudElement.calcString_286(var10_9).intern();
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
        OnlinetimeHudElement.listOfString = var9_3;
        OnlinetimeHudElement.listOfString_1 = new String[8];
        OnlinetimeHudElement.CONST_1332 = new Timer();
        OnlinetimeHudElement.listOfString[0] = "E)\u00e0z\u009c\u00b6Sk";
        OnlinetimeHudElement.listOfString[4] = "<\u00adU\u0099bY\u00d5\u00e75QF);\u00efr\u00f1";
        OnlinetimeHudElement.listOfString_2[6] = "java/lang/Void";
        OnlinetimeHudElement.listOfString_2[8] = "java/lang/Long";
        OnlinetimeHudElement.listOfString_2[13] = "java/lang/Integer";
        OnlinetimeHudElement.listOfString_2[26] = "java/lang/Boolean";
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block2: {
            Packet<?> class_25962;
            Object object2;
            long l;
            block1: {
                l = longValue ^ 0x2140CF75978AL;
                String[] stringArray = EntitylistHudElement.getStringArray_21();
                OnlinetimeHudElement onlinetimeHudElement = object2;
                object2 = object;
                object = onlinetimeHudElement;
                class_25962 = object2 = object2.getPacket();
                if (stringArray != null) break block1;
                if (!(class_25962 instanceof ClientboundSystemChatPacket)) break block2;
                class_25962 = object2;
            }
            object2 = ((ClientboundSystemChatPacket)class_25962).content().getString();
            long cfr_ignored_0 = 0x6870E94B49B6C2CAL ^ l;
            if (object2.equalsIgnoreCase("Connected to the server.")) {
                CONST_1332.reset();
            }
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventLoadWorld(EventLoadWorld object) {
        block0: {
            long l = longValue ^ 0x6B5FBE72A8F4L;
            OnlinetimeHudElement onlinetimeHudElement = object2;
            Object object2 = object;
            object = onlinetimeHudElement;
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.player != null) break block0;
            CONST_1332.reset();
        }
    }

    @Override
    public String getText() {
        String string;
        long l = longValue ^ 0x3C40FEB13F54L;
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.player != null) {
            string = this.calcString_285(CONST_1332.getTime());
        } else {
            long cfr_ignored_0 = 0x42EC278E25B9B8A3L ^ l;
            string = "UNKNOWN";
        }
        long cfr_ignored_1 = 0x64C9583CFB4EE7ACL ^ l;
        return "Online for " + string;
    }

    private static MatchException calcMatchException_4(MatchException matchException) {
        return matchException;
    }

    private static String calcString_286(byte[] byArray) {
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

    private static String calcString_287(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x63FE;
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
            OnlinetimeHudElement.listOfString_1[n2] = OnlinetimeHudElement.calcString_286(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_473(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = OnlinetimeHudElement.calcString_287(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_516(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_461(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 12;
            case 2 -> 14;
            case 3 -> 40;
            case 4 -> 39;
            case 5 -> 43;
            case 6 -> 0;
            case 7 -> 5;
            case 8 -> 8;
            case 9 -> 10;
            case 10 -> 49;
            case 11 -> 15;
            case 12 -> 60;
            case 13 -> 19;
            case 14 -> 7;
            case 15 -> 32;
            case 16 -> 54;
            case 17 -> 31;
            case 18 -> 50;
            case 19 -> 47;
            case 20 -> 48;
            case 21 -> 41;
            case 22 -> 27;
            case 23 -> 3;
            case 24 -> 37;
            case 25 -> 28;
            case 26 -> 25;
            case 27 -> 30;
            case 28 -> 63;
            case 29 -> 24;
            case 30 -> 36;
            case 31 -> 61;
            case 32 -> 22;
            case 33 -> 1;
            case 34 -> 33;
            case 35 -> 46;
            case 36 -> 42;
            case 37 -> 62;
            case 38 -> 35;
            case 39 -> 18;
            case 40 -> 57;
            case 41 -> 45;
            case 42 -> 44;
            case 43 -> 29;
            case 44 -> 13;
            case 45 -> 53;
            case 46 -> 17;
            case 47 -> 52;
            case 48 -> 51;
            case 49 -> 59;
            case 50 -> 2;
            case 51 -> 23;
            case 52 -> 58;
            case 53 -> 4;
            case 54 -> 34;
            case 55 -> 6;
            case 56 -> 38;
            case 57 -> 20;
            case 58 -> 11;
            case 59 -> 55;
            case 60 -> 9;
            case 61 -> 26;
            case 62 -> 56;
            default -> 16;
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
        OnlinetimeHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_423() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00147}UGL\u00147j\tKC\u000e|j\u0017KV\t\r:J\u001a";
        objectArray[1] = ".(\u0012i !.(\u00055,.4c\u0005+,;3\u0012Qs{";
        objectArray[2] = "KZD-\u0003BW@Fq\u0019VGC\r`\u001d^AFW-\u0018ZTD\r\u0117";
        objectArray[3] = "-8V`\u0013*1\"T<\t>!!\u001f-\u000e-'dD:\b31de'\f:0";
        objectArray[4] = "i\u0010l!oOb\u001f}n\fBw\u0012r\u00059@f\u0001n).M";
        objectArray[5] = "\u000bq=Z\u0019`\u0017k?\u0006\u0003t\u0007ht\u0017\u0007|\u0001m.Z\ne\r-\u001d\u0018\u0004w\u0005o)";
        objectArray[6] = Void.TYPE;
        OnlinetimeHudElement.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "^\b\u0016\u0000U;@\u0000\fO\u0018!Z\n\u0015\u0013\t+Z\u001dN5\u0012#Q<\u000e\b\u000f";
        objectArray[8] = Long.TYPE;
        OnlinetimeHudElement.listOfString_2[8] = "java/lang/Long";
        objectArray[9] = "$K$qDe8Q&-^q(Rm<Yb.\u00170:Bd\"W$qs~>T\u0010:Bd\"W$";
        objectArray[10] = "-#WbZ\u001f19U>@\u000b!:\u001e/G\u0018'\u007fC)\\\u001e+?Wb{\u000f6%Y\"O";
        objectArray[11] = "e+`NQ^n$q\u00010Pe/u[";
        objectArray[12] = "I?\u0018\u000e}jU%\u001aRg~E&QCcvC#\u000b\u000efrV!Q\u00fb";
        objectArray[13] = Integer.TYPE;
        OnlinetimeHudElement.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "Udp[#CI~r\u00079WY}9\u0016=__xc[8[Jz9\u04ab";
        objectArray[15] = "l\u0012\u007f\u00199\u0013\u00192t\u0016(\\d*g\u0011!\u0015\f";
        objectArray[16] = "|\u001aFww&w\u0015W8\n>d\u0012^q";
        objectArray[17] = "j&\u0001~),\u001f\u0006\nq8c~\b\u0001z<9\n";
        objectArray[18] = "\u0017\u0016R\\\f[\u001c\u0019C\u0013nX\u0013\u0010";
        objectArray[19] = ",\u001fLm`g0\u0005N1zs \u0006\u0005 ~{&\u0003_msb*C^*<W/\bF&|f\u0001\fX&";
        objectArray[20] = ",zQ9\\L0`SeFX c\u0018tBP&fB9OI*&PrOM6zS9MV.eWyJ\u0017\"zQ9kW `WyZk&nSeKW m";
        objectArray[21] = " o/#i)<u-\u007fs=,vfnw5*s<#z,&3.hz(:o-#s)+3\u0000x\u007f\u0019#x%hu(";
        objectArray[22] = "`\new^+|\u0010g+D?l\u0013,:C,jVd<M*z\ngwe\u0018j\u0019v,^;L\u0017l?E9z\nc;@;";
        objectArray[23] = "u\u0013m28b\\*q(:>F>a+q/A-gn,)Z+k.8b}:v46\"Id";
        objectArray[24] = "4\u0015}\u0014%\f4\u0015jH)\u0003.^jV)\u0016)/>\u000e{\\";
        objectArray[25] = "+Tn*@\u001f+TyvL\u00101\u001fyhL\u00056n(1\u001bG";
        objectArray[26] = Boolean.TYPE;
        OnlinetimeHudElement.listOfString_2[26] = "java/lang/Boolean";
        objectArray[27] = "pj5\u001b^Wlp7GDC|s|V@Kzv&\u001bMRv67CILkk|[IVhw ^\u0002gi}<A|C|s7A";
        objectArray[28] = "kI {EDkI7'IKq\u000279I^vsf`\u0011\u001b";
        objectArray[29] = "1\u000eh]\u0012=6F`Zt\u0216\u000b\bi\u0000\u0005%7[}\u001e\u000e";
        objectArray[30] = "\u00007\u001f2g.[fD6\u001d=\u0007o\\Y\"h[\nDnz+[m\u0015pog`";
        objectArray[31] = "Jbh\u0003}H\u0014a*y-\u0013\u001e`>.zMI8R@\u007fI\b<l\u0007=K\u001c";
        objectArray[32] = "\b\u0003cwG0NDhu'0ZD]{C\"Z8<t\u0018fMGgqV#7";
        objectArray[33] = "CDaO\u000b\u0017\u0013Q=\u00110\u0002\tDa\u0011Y\u0001s\u00198\r\b\f\f\u0018f\u0013\u000ee";
        objectArray[34] = "42%ZQs \"/\u0011,f'-/\u0007WJ16!\u0019A@7++cFi=i;\u001bRy7\"F\u0002F`\"3v\u001cGu:P";
        objectArray[35] = ">\u001d\u0001}}$f\u000f\ry\u000fae8\u0012/h{n\u0018\u007fyrx~\u0002NzpwbcB9jacRA;e}\u0002";
        objectArray[36] = "Z.\u0013\u0019\u0000\u0011P$\fMqOV\"3A\u001aCV\"kJ\u0000RYeQX\tCD^";
        objectArray[37] = "\u000657R8\u001a^';VJ_]\u000e(\u000f.BAKt\u0016/_[zw\u0014 C:v4\u000e6B\u000bu6\u0001*#";
        objectArray[38] = "^\u0019u\u001c4VYQ}\u001bR\u0133d\u001cdB.LU\u001ffM2-\u000eCz\u001e/U\u001aSpUR";
        objectArray[39] = "D\u0010\\XTE\u0003C\u0005\u0004m\u0015\u0013\\d_\b\u0017~\u001dE[\u0011\u001bO\u001eGT\rz";
        objectArray[40] = "\u0018/ko`T\u0016|mi_\u0016\u001b#0m#\u0001\f\u0017<j#\r\u0010#*\u00160\u000f\f1#.9\u0012\u0015pQ*\"\u0000K3lg5\u000f\u0017L";
        objectArray[41] = "h\u001a#\u001ff\u00040\b/\u001b\u0014A3$:[nFTY Ch\\eZ\"Lt=i\u00198Zu\fj\u001b7F\u0014";
        objectArray[42] = ",P,/o\rk\u0003usVH{\u001b%5V\u000ek\fu6kC|\u0003)I";
        objectArray[43] = "4\u001c\u0005G4p T\u0016\u0013L3YG\u001aOub!S\nE>\u001f3O\u001b\u00151g'_\u0011^L";
        objectArray[44] = "z<a\u0016 _*)=H\u001bi\r\u0016O.+A+h;\\{Tw6";
        objectArray[45] = "+l\u0001*r\u0003s~\r.\u0000FpW\u001eu}Fzi\u007f.}_ksN-\u007fPw\u0012BneFv#AljZ\u0017";
        objectArray[46] = "?v\u0007\\,<8=\u0018LH=<03[3-+-\u0007J)!7L\u0015T+\u007f,4\u0001D!4Qp\u0002Zu9l=\u0015U)F";
        objectArray[47] = "\u0013Y=\u0016pS\u0014\u00115\u0011\u0016\u0538)[aIp\u0011\u0016\u001c2\u0010,";
        objectArray[48] = "P)%^\u001b]\b;)Zi$+\n\u0001<iX\u0012)b\u0015P\u0000\u0000%f";
        objectArray[49] = "l\u001ak='\u00174\bg9Uk\u0011 QE\u000ec\u001b#SH\u000e.l\u001ak='\u00174\bg9";
        objectArray[50] = "A{;J8FF33M^T{x=@c\u0006\u001e1o\u001fe=@)fLeX\t{9J^";
        objectArray[51] = "o\u0005Z\"'w7\u0017V&U\u000b\u0012=yG\u0018\u0015SGZel<j\u001fHih";
        objectArray[52] = ",/5Dh<8#*@\u0006\u03a9Ez,\u0003g2ys>@mV";
        objectArray[53] = "0)'B8Q$9-\tEG=1!\u00129)0)'B8Q$9-\tEC'(=\u0018\u007f[d6'{/K9r9\u0003;[39D";
        objectArray[54] = "O\t+ZCh\u0014\u000b9S/<\u001fu{L\u0015#JO%OW";
        objectArray[55] = "u&8q\u0001p$1#6bjw<' %z\u001ee'(\u001eu/f%'\u0002\u0014u&8q\u0001p$1#6b";
        objectArray[56] = "C[X?\u0019B\u0012EMs\"JNGd>XDET?(@F\u001aFG<PLQ;";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "Htj\rV\u007f\u001ah}\u0014(b$ro\u0010\u00113\\f\u007f\u001aZNNznJU6Zjd\u0001(";
    }

    private static Class calcClass_374(long l, long l2) {
        Class<?> clazz = null;
        int n = OnlinetimeHudElement.calcInt_461(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            OnlinetimeHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1122(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1123(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1124(long l, long l2) {
        int n = OnlinetimeHudElement.calcInt_461(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = OnlinetimeHudElement.calcClass_374(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = OnlinetimeHudElement.calcClass_374(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = OnlinetimeHudElement.calcField_1122(clazz3, string2, clazz2)) != null) {
                    OnlinetimeHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = OnlinetimeHudElement.calcField_1123(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        OnlinetimeHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = OnlinetimeHudElement.calcClass_374(776357637822821L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1122(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1123(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1124(long l, long l2) {
        int n = OnlinetimeHudElement.calcInt_461(l, l2);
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
                clazz3 = OnlinetimeHudElement.calcClass_374(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = OnlinetimeHudElement.calcClass_374(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = OnlinetimeHudElement.calcMethod_1122(clazz, string, clazz2, n2, classArray2)) != null) {
                        OnlinetimeHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = OnlinetimeHudElement.calcClass_374(776357637822821L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = OnlinetimeHudElement.calcMethod_1123(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        OnlinetimeHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = OnlinetimeHudElement.calcClass_374(776357637822821L, 0L);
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

    private static MethodHandle calcMethodHandle_374(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == '\u00d0' || c == 'f' || c == 'h') {
                field = OnlinetimeHudElement.calcField_1124(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = OnlinetimeHudElement.calcMethod_1124(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_474(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = OnlinetimeHudElement.calcMethodHandle_374(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_517(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(OnlinetimeHudElement.class, "calcObject_473", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(OnlinetimeHudElement.class, "calcObject_474", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

