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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public final class DispatchExceptionUtil
extends ToggleableModule {
    private ServerboundAcceptTeleportationPacket ServerboundAcceptTeleportationPacket;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x29C2FB7E8E1EL;
        DispatchExceptionUtil dispatchExceptionUtil = object2;
        Object object2 = object;
        object = dispatchExceptionUtil;
        ((DispatchExceptionUtil)object).ServerboundAcceptTeleportationPacket = null;
    }

    public DispatchExceptionUtil() {
        long l = longValue ^ 0x62AEEF074498L;
        long cfr_ignored_0 = 0x709DDD14575D979FL ^ l;
        long cfr_ignored_1 = 0x6153D64BF76F91C2L ^ l;
        super("PortalGodMode", "Go into god mode when you enter a portal", ModuleCategory.PLAYER);
    }

    @Subscribe
    private void setEventMove(EventMove object) {
        block0: {
            long l = longValue ^ 0x2779B2D45BAFL;
            DispatchExceptionUtil dispatchExceptionUtil = object2;
            Object object2 = object;
            object = dispatchExceptionUtil;
            if (((DispatchExceptionUtil)object).ServerboundAcceptTeleportationPacket == null) break block0;
            ((EventCancellable)object2).setCancelled(5 >> 2);
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x7FA93900C5A3L;
        long cfr_ignored_0 = 0x334C9463244566A3L ^ l;
        this.sendNotification(NotificationType.WARNING, "You should only enable this module when you need it!");
    }

    @Override
    public void onDisable() {
        block4: {
            block6: {
                DispatchExceptionUtil dispatchExceptionUtil;
                block5: {
                    long l = longValue ^ 0x5005C723C082L;
                    int n = AutoEat.getInt_74();
                    if (n == 0) break block4;
                    Minecraft class_3102 = Globals.Minecraft;
                    if (class_3102.level == null || Globals.Minecraft.method_1542()) break block5;
                    dispatchExceptionUtil = this;
                    if (n == 0) break block6;
                    if (dispatchExceptionUtil.ServerboundAcceptTeleportationPacket != null) {
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer class_7462 = MonsterRoomFeature.player;
                        ServerboundAcceptTeleportationPacket class_27932 = this.ServerboundAcceptTeleportationPacket;
                        ClientPacketListener TrapezoidHeight = class_7462.connection;
                        ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_27932);
                    }
                }
                dispatchExceptionUtil = this;
            }
            dispatchExceptionUtil.ServerboundAcceptTeleportationPacket = null;
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        block2: {
            Packet<?> class_25962;
            Packet<?> class_25963;
            long l;
            block1: {
                l = longValue ^ 0x4B9F4F62D0BL;
                int n = AutoEat.getInt_73();
                class_25963 = this;
                class_25962 = this = eventPacket$Send.getPacket();
                if (n != 0) break block1;
                if (!(class_25962 instanceof ServerboundAcceptTeleportationPacket)) break block2;
                class_25962 = this;
            }
            ServerboundAcceptTeleportationPacket class_27932 = (ServerboundAcceptTeleportationPacket)class_25962;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            if (((LivingEntity)class_7462).method_5805()) {
                class_25963.ServerboundAcceptTeleportationPacket = class_27932;
                eventPacket$Send.setCancelled(3 >> 1);
                long cfr_ignored_0 = 0x3FB6B109B8DE1F7BL ^ l;
                class_25963.sendNotification(NotificationType.WARNING, "You should now be in godmode, disable this module to return to normal!");
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                DispatchExceptionUtil.longValue = VectorUtil.calcUtil3_2(-4762787993643474693L, 7055414634221267210L, MethodHandles.lookup().lookupClass()).calcLong_10(4086873750805L);
                DispatchExceptionUtil.listOfObject = new Object[40];
                DispatchExceptionUtil.listOfString_2 = new String[40];
                DispatchExceptionUtil.doVoid_840();
                DispatchExceptionUtil.map = new HashMap<K, V>(13);
                var0 = DispatchExceptionUtil.longValue ^ 83979077589393L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00a3}\u00df)\u00d8<\u00c9\u00c9\u009bQ\u00f6\u00c2\u0004\u00d3O\u0088\u00871E \u0004\u00d0\u0015V\u00f7G\u00b7-U\u0087\u0005F\u00cf\u00e2\u00df\u0004\u001c\tKdm\u00f9\u00cb\u00f2\u00db]\u00ef\u00e9\u00cb\u00a9A\u00b8G\u00e4y\rt\u00eb\u00a7U\u00ebr\u00b1\u00f7X0\u0002\u00a0nOl\u009a3\u00c2$\u00904\u00a1\u00f31?\u00fd\u00ba\u00b9\u0011`\u0012\u009d\u007f/\u00ed\u00ca\b\u0096\u00beG\u00afA\u00b8\u0002\u009a\u00d2\u0089\u00af\u0010\u00a4\u0000\u001cd\u00ca?SH\u009d\u00c8\u0092q\u00d1Mg\u0011\u0089\u00ed\u00f9\u008dZ0\u0099\u00b4\"\u00b1.6\u0010\u0004\u00af\u00b2\u00c2\u0014\u00e7\u0004n\u00b0u\u00aes\u00e9\u00db\u008fa\u00ac\u00e5\u0002\u00cb\u00e2\u00c7\u00b8N\u00e0\u0019\u008c\u0014Nt \u008c\u00facI.\u00fd\u00efv5\u00d2\u009c\u00ea\u00cf[\u00a6\u0083\u00e0\u00f5L\u00f5";
                var8_6 = "\u00a3}\u00df)\u00d8<\u00c9\u00c9\u009bQ\u00f6\u00c2\u0004\u00d3O\u0088\u00871E \u0004\u00d0\u0015V\u00f7G\u00b7-U\u0087\u0005F\u00cf\u00e2\u00df\u0004\u001c\tKdm\u00f9\u00cb\u00f2\u00db]\u00ef\u00e9\u00cb\u00a9A\u00b8G\u00e4y\rt\u00eb\u00a7U\u00ebr\u00b1\u00f7X0\u0002\u00a0nOl\u009a3\u00c2$\u00904\u00a1\u00f31?\u00fd\u00ba\u00b9\u0011`\u0012\u009d\u007f/\u00ed\u00ca\b\u0096\u00beG\u00afA\u00b8\u0002\u009a\u00d2\u0089\u00af\u0010\u00a4\u0000\u001cd\u00ca?SH\u009d\u00c8\u0092q\u00d1Mg\u0011\u0089\u00ed\u00f9\u008dZ0\u0099\u00b4\"\u00b1.6\u0010\u0004\u00af\u00b2\u00c2\u0014\u00e7\u0004n\u00b0u\u00aes\u00e9\u00db\u008fa\u00ac\u00e5\u0002\u00cb\u00e2\u00c7\u00b8N\u00e0\u0019\u008c\u0014Nt \u008c\u00facI.\u00fd\u00efv5\u00d2\u009c\u00ea\u00cf[\u00a6\u0083\u00e0\u00f5L\u00f5".length();
                var5_7 = 112;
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
                    var9_3[var7_4++] = DispatchExceptionUtil.calcString_813(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00e9Ka=\u00f2'\u00cb\u0085J\u00c9a\u00ca\"\u0093\u00a7\u008dD\u000b\u00af(\u00c2\u00c26\u0016P\u0095L'\u00a4\u00d7\u00de\u0099U\u0002\u00cf\u000e\u00fb\u00a6\u00a3@\u00ab/\u00a6\u0004G|bi\u00b6\u00ee\u00dc\u0097\u00fer\u008dml\u001b_hH\u009f\u00d3\u00d9\u0095\u00bcM\u0010\u00cey\u00f8\u00bf\u0096N\u000e\u00ed6*.\u009f6\u00fe\u001f1\u001d\u0090?M\u00aa\u00c7\u000f\u0096fJ\u00d7\"=\u0007\u001bW\u000er7\u00dc\u00be";
                    var8_6 = "\u00e9Ka=\u00f2'\u00cb\u0085J\u00c9a\u00ca\"\u0093\u00a7\u008dD\u000b\u00af(\u00c2\u00c26\u0016P\u0095L'\u00a4\u00d7\u00de\u0099U\u0002\u00cf\u000e\u00fb\u00a6\u00a3@\u00ab/\u00a6\u0004G|bi\u00b6\u00ee\u00dc\u0097\u00fer\u008dml\u001b_hH\u009f\u00d3\u00d9\u0095\u00bcM\u0010\u00cey\u00f8\u00bf\u0096N\u000e\u00ed6*.\u009f6\u00fe\u001f1\u001d\u0090?M\u00aa\u00c7\u000f\u0096fJ\u00d7\"=\u0007\u001bW\u000er7\u00dc\u00be".length();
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
                    var9_3[var7_4++] = DispatchExceptionUtil.calcString_813(var10_9).intern();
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
        DispatchExceptionUtil.listOfString = var9_3;
        DispatchExceptionUtil.listOfString_1 = new String[4];
        DispatchExceptionUtil.listOfString_2[4] = "java/lang/Void";
        DispatchExceptionUtil.listOfString_2[9] = "java/lang/Boolean";
        DispatchExceptionUtil.listOfString_2[13] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_394(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_813(byte[] byArray) {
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

    private static String calcString_814(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x979;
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
            DispatchExceptionUtil.listOfString_1[n2] = DispatchExceptionUtil.calcString_813(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1032(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DispatchExceptionUtil.calcString_814(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1172(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1024(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 53;
            case 2 -> 0;
            case 3 -> 61;
            case 4 -> 46;
            case 5 -> 7;
            case 6 -> 62;
            case 7 -> 17;
            case 8 -> 13;
            case 9 -> 18;
            case 10 -> 8;
            case 11 -> 12;
            case 12 -> 35;
            case 13 -> 19;
            case 14 -> 54;
            case 15 -> 33;
            case 16 -> 57;
            case 17 -> 34;
            case 18 -> 55;
            case 19 -> 11;
            case 20 -> 45;
            case 21 -> 1;
            case 22 -> 59;
            case 23 -> 6;
            case 24 -> 24;
            case 25 -> 22;
            case 26 -> 29;
            case 27 -> 39;
            case 28 -> 21;
            case 29 -> 26;
            case 30 -> 27;
            case 31 -> 20;
            case 32 -> 5;
            case 33 -> 15;
            case 34 -> 43;
            case 35 -> 49;
            case 36 -> 16;
            case 37 -> 60;
            case 38 -> 63;
            case 39 -> 56;
            case 40 -> 36;
            case 41 -> 51;
            case 42 -> 23;
            case 43 -> 25;
            case 44 -> 32;
            case 45 -> 30;
            case 46 -> 42;
            case 47 -> 37;
            case 48 -> 4;
            case 49 -> 2;
            case 50 -> 41;
            case 51 -> 52;
            case 52 -> 50;
            case 53 -> 3;
            case 54 -> 58;
            case 55 -> 9;
            case 56 -> 38;
            case 57 -> 14;
            case 58 -> 44;
            case 59 -> 28;
            case 60 -> 40;
            case 61 -> 48;
            case 62 -> 10;
            default -> 31;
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
        DispatchExceptionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_840() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "n2!b\u001b\u000br(#>\u0001\u001fb+h/\u0006\fdn%#\u0004\u0013`.\"b\f\u0006b%68\u0000\u0011o3h\b\u0000\rq!2/\u0001;y##<\u001d\u0017n.";
        objectArray[1] = "$\u0000\u0019M&\u0003/\u000f\b\u0002[\u001b<\b\u0001K";
        objectArray[2] = "7$\tx\u0003\u0005+>\u000b$\u0019\u0011;=@5\u001d\u0019=8\u001ax\u0010\u00001x\b3\u0010\u0004-$\u000bx\u001c\u001f<#\u00023_=72\u001b:\u0014";
        objectArray[3] = "a\u0001L\u0002)~}\u001bN^3jm\u0018\u0005O4yk]EC/bh\u001aHM/ba\u001d\u0005b4\u007fg\u0015BO:\u007fg\u001cEx\"{k";
        objectArray[4] = Void.TYPE;
        DispatchExceptionUtil.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "#\u0012ja0n?\bh=*z/\u000b#,.r)\u000eya#k%Nk*#o9\u0012ha/t(\u0015a*lV#\u0004x#'X-\u0014h(-i5";
        objectArray[6] = "/~2\u001b\u0001y3d0G\u001bm#g{V\u001fe%b!\u001b\u001aa0`{\u03bd";
        objectArray[7] = "\u0017W\u0004\bK`\u0017W\u0013TGo\r\u001c\u0013JGz\nmC\u0017\u0016";
        objectArray[8] = "Bi\u0019O-xBi\u000e\u0013!wX\"\u000e\r!b_SZUv";
        objectArray[9] = Boolean.TYPE;
        DispatchExceptionUtil.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "Y<Y\u0010T\u000eE&[LN\u001aU%\u0010]J\u0012S J\u0010G\u000b_`[HC\u0015B=\u0010PC\u000fA!LU\b>@+PJv\u001aU%[J";
        objectArray[11] = "zqJ9w\u0005zq]e{\n`:]{{\u001fgK\f\"#Z";
        objectArray[12] = "vP\u0007\u0004FsjJ\u0005X\\gzINIXo|L\u0014\u0004]kiNN\u0232";
        objectArray[13] = Integer.TYPE;
        DispatchExceptionUtil.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "b\u000f\u000b`\fV~\u0015\t<\u0016Bn\u0016B-\u0012Jh\u0013\u0018`\u0017N}\u0011B\u044a";
        objectArray[15] = "P<\u0005\u0010 PP<\u0012L,_Jw\u0012R,JM\u0006C\tt\n";
        objectArray[16] = "F9y\"\u0003\u0017Z#{~\u0019\u0003J 0o\u001e\u0010Le{z\u0014\f]eju\u0001\u0007\u0007\u000ehi\u001f\u0016j*po\u0014\u000eE*|`\u0014";
        objectArray[17] = "g$\u007fSg,g$h\u000fk#}oh\u0011k6z\u001e:H;";
        objectArray[18] = "lS!bM^pI#>WJ`Jh/SBfO2b^[j\u000f\u0001 PIbM5";
        objectArray[19] = "7\f~;\t\u00117\fig\u0005\u001e-Giy\u0005\u000b*6<&P";
        objectArray[20] = "\u0003z_,`V\u0003zHplY\u00191HnlL\u001e@\u001d15";
        objectArray[21] = "ZGn,\u0005\tQH\u007fcd\u0007ZC{9";
        objectArray[22] = "@\n\u000e\u001d\u0014[\u0011U\u000f\u0011*YAF\n\u0007Fk\u0011\u0000UP\u0015<\u001c\u0006VP[VV^\u0018\u000b*\u0007F\u0003\u0004_T\u0004RX\u0010`";
        objectArray[23] = "v,!\u0000S%,55\u001f(3J62\u001a\u0014z;+0\u0019(:'=cQY'%>_";
        objectArray[24] = "\u0019g\u001fmtfJ~H~\u0013jEc\u001dbD=\u001b4E\u000e.|E`\u0015`q<V\u007f";
        objectArray[25] = "f\u0013w\u001be~9Sd\u0004\tu6\u0017v\u0012eGf[.H\t.&\u001b.\tiu$T\u007fu";
        objectArray[26] = "8\b:\u001c\u0011Wb\u0012nrY%)\u000f*NDT4\r)r\u0004H\"^a\u0003\u0019J!b";
        objectArray[27] = "EFT=\u001bIML\b>r\t\u0011@\u0001\u001a\u0015\u000e\u001dH\f7\u001b\u000e\u001dA\u000b\\H\u0017C\u001b\u0013d\u0010\tLDm-\u001f\b@\u0017\u001c0\u001d\u000b|\u001d\u0007e\u001cM\u0002\u001e\u0013>\br";
        objectArray[28] = "R0\"1$\\\u000ex-#CV\u0000|E#(Z\u0000|\u001dz\u007f\u0005]qw0'K\u0006\u0000";
        objectArray[29] = "N!!M4TE#+\u001dR\u0171~w{\u001c=UO\u007fz\u001b25";
        objectArray[30] = "o$\u007f7Wz5nn0n\u0127^?g9\u00111,&|t\u0003";
        objectArray[31] = "c#\u0015B\b7<c\u0006]d7?6\u0010@3bogH,\bi:&JKY6;*";
        objectArray[32] = "EB]]\ry\u0016[\nNju\u0019F_R=\"F\u001b\u0004>\u0007+\u0005\u0012@\u0005QvDP";
        objectArray[33] = "LDI \u0012$L\u0005\biv2K\u0006{q\u0010\"K\u001eTu\u001aI\u0018\u0007@ \n)C\u0005\u000fqvrLC^'\bqX\u0018J\u0018";
        objectArray[34] = "IbQfGW\u001a{\u0006u P\u0019wWbLbM6\u000b? \u000b\t{\u000fy@P\u000b4^\u0005";
        objectArray[35] = "\\fYr\f#\u0004xV-rD/Y \u000e4Tf9\u0003pOe^a\u001d\u007f\u0010";
        objectArray[36] = "\u001dZR\u00077zG\u0010C\u0000\u000ei,C\f\u0016o0\u0013QM\bl\u0000G\u0016]\u0018>?UWC\u001b\u000e";
        objectArray[37] = "K&N\f~\\IyLKN\u0001KFHY(\u0007G$\u001b@\u007f\u0014";
        objectArray[38] = "L4P\u001b/fG6ZKI\u03cd|b\nJ&gMj\u000bM)\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "w\u0019e\u00013&uA2\u001dPA\b5[5\n\u0019w\u0019e\u00013&uA2\u001d";
    }

    private static Class calcClass_746(long l, long l2) {
        Class<?> clazz = null;
        int n = DispatchExceptionUtil.calcInt_1024(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            DispatchExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2238(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2239(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2240(long l, long l2) {
        int n = DispatchExceptionUtil.calcInt_1024(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = DispatchExceptionUtil.calcClass_746(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DispatchExceptionUtil.calcClass_746(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DispatchExceptionUtil.calcField_2238(clazz3, string2, clazz2)) != null) {
                    DispatchExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DispatchExceptionUtil.calcField_2239(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DispatchExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DispatchExceptionUtil.calcClass_746(1507834611249952L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2238(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2239(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2240(long l, long l2) {
        int n = DispatchExceptionUtil.calcInt_1024(l, l2);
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
                clazz3 = DispatchExceptionUtil.calcClass_746(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DispatchExceptionUtil.calcClass_746(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DispatchExceptionUtil.calcMethod_2238(clazz, string, clazz2, n2, classArray2)) != null) {
                        DispatchExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DispatchExceptionUtil.calcClass_746(1507834611249952L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DispatchExceptionUtil.calcMethod_2239(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DispatchExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DispatchExceptionUtil.calcClass_746(1507834611249952L, 0L);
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

    private static MethodHandle calcMethodHandle_746(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == 'T' || c == '\u00dc' || c == '\u00cf') {
                field = DispatchExceptionUtil.calcField_2240(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = DispatchExceptionUtil.calcMethod_2240(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1033(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DispatchExceptionUtil.calcMethodHandle_746(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1173(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DispatchExceptionUtil.class, "calcObject_1032", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DispatchExceptionUtil.class, "calcObject_1033", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

