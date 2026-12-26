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
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Scroll;
import org.rusherhack.client.impl.CommandDataUtil;
import org.rusherhack.client.impl.SettingUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventEditBoxGuiGraphics;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil35 {
    private boolean boolValue;
    public final /* synthetic */ CommandDataUtil commandDataUtil;
    public static boolean boolValue_1;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-6713471282517350665L, 8105209453849927906L, MethodHandles.lookup().lookupClass()).calcLong_10(221378922671511L);
        long l = longValue ^ 0x7FDEE2F6A2E3L;
        listOfObject = new Object[52];
        listOfString = new String[52];
        CipherUtil35.doVoid_1013();
        map = new HashMap(13);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "+\u00eb\u00a1U\u00afK\u00c5\u00ca(\u00baB\u00f7\u00f2:'\u0015";
        int n2 = "+\u00eb\u00a1U\u00afK\u00c5\u00ca(\u00baB\u00f7\u00f2:'\u0015".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        boolValue_1 = 3 >> 2;
        CipherUtil35.listOfString[1] = "java/lang/Boolean";
        CipherUtil35.listOfString[3] = "java/lang/Double";
        CipherUtil35.listOfString[16] = "java/lang/Integer";
        CipherUtil35.listOfString[19] = "java/lang/Void";
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventKeyboard(EventKeyboard object) {
        block27: {
            int n;
            block28: {
                int[] nArray;
                block20: {
                    Object object2;
                    block21: {
                        boolean bl;
                        block22: {
                            EditBox class_3422;
                            block23: {
                                block26: {
                                    block25: {
                                        int n2;
                                        int n3;
                                        block24: {
                                            long l;
                                            block18: {
                                                block19: {
                                                    block16: {
                                                        Screen class_4372;
                                                        Screen class_4373;
                                                        block17: {
                                                            Screen class_4374;
                                                            Screen class_4375;
                                                            block15: {
                                                                int n4;
                                                                block14: {
                                                                    l = longValue ^ 0x16C679324D97L;
                                                                    CipherUtil35 cipherUtil35 = object2;
                                                                    object2 = object;
                                                                    object = cipherUtil35;
                                                                    class_4373 = Globals.Minecraft.screen;
                                                                    nArray = SettingUtil3.getIntArray_26();
                                                                    n4 = ((EventKeyboard)object2).getAction();
                                                                    if (nArray != null) break block14;
                                                                    if (n4 == 0) {
                                                                        return;
                                                                    }
                                                                    class_4375 = class_4373;
                                                                    if (nArray != null) break block15;
                                                                    n4 = class_4375 instanceof ChatScreen;
                                                                }
                                                                if (n4 == 0) break block16;
                                                                class_4375 = class_4373.method_25399();
                                                            }
                                                            class_4372 = class_4374 = class_4375;
                                                            if (nArray != null) break block17;
                                                            if (!(class_4372 instanceof EditBox)) break block16;
                                                            class_4372 = class_4374;
                                                        }
                                                        class_3422 = (EditBox)class_4372;
                                                        n = ((EditBox)class_4373.method_25399()).method_20315();
                                                        if (nArray != null) break block18;
                                                        if (n != 0) break block19;
                                                    }
                                                    ((CipherUtil35)object).boolValue = 5 >> 3;
                                                    return;
                                                }
                                                n = ((EventKeyboard)object2).getStage().equals((Object)Stage.PRE);
                                            }
                                            if (nArray != null) break block20;
                                            if (n == 0) break block21;
                                            bl = ((CipherUtil35)object).boolValue;
                                            if (nArray != null) break block22;
                                            if (bl) break block23;
                                            n3 = ((EventKeyboard)object2).getKey();
                                            long cfr_ignored_0 = 0x2BF6369069D0CC63L ^ l;
                                            n2 = 265;
                                            if (nArray != null) break block24;
                                            if (n3 == n2) break block25;
                                            n3 = ((EventKeyboard)object2).getKey();
                                            long cfr_ignored_1 = 0x8DE8D3F0ECE3E96L ^ l;
                                            n2 = 264;
                                        }
                                        if (n3 != n2) break block26;
                                    }
                                    return;
                                }
                                ((CipherUtil35)object).boolValue = 3 >> 1;
                            }
                            bl = ((CipherUtil35)object).commandDataUtil.calcBool_118(class_3422, ((EventKeyboard)object2).getKey(), ((EventKeyboard)object2).getScanCode(), ((EventKeyboard)object2).getModifiers());
                        }
                        if (bl) {
                            ((EventCancellable)object2).setCancelled((3 & 5) != 0);
                            return;
                        }
                        break block27;
                    }
                    n = ((EventKeyboard)object2).getStage().equals((Object)Stage.POST);
                }
                if (nArray != null) break block28;
                if (n == 0) break block27;
                n = 3 ^ 3;
            }
            boolValue_1 = n;
        }
    }

    public CipherUtil35(CommandDataUtil object) {
        long l = longValue ^ 0x52AA24726D0AL;
        CipherUtil35 cipherUtil35 = object2;
        Object object2 = object;
        object = cipherUtil35;
        ((CipherUtil35)object).commandDataUtil = object2;
        object();
        ((CipherUtil35)object).boolValue = 2 & 5;
    }

    @Subscribe
    private void setEventEditBoxGuiGraphics(EventEditBoxGuiGraphics object) {
        long l = longValue ^ 0x1BAAD80EB1C8L;
        CipherUtil35 cipherUtil35 = object2;
        Object object2 = object;
        object = cipherUtil35;
        ((CipherUtil35)object).commandDataUtil.doclass_332_8(((EventEditBoxGuiGraphics)object2).getclass_332(), ((EventEditBoxGuiGraphics)object2).getclass_342());
    }

    @Subscribe
    private void setEventMouseScroll(EventMouse$Scroll eventMouse$Scroll) {
        block5: {
            boolean bl;
            CipherUtil35 cipherUtil35;
            block6: {
                block3: {
                    int[] nArray;
                    block4: {
                        Object object;
                        block2: {
                            long l = longValue ^ 0x57C36296D5F2L;
                            nArray = SettingUtil3.getIntArray_26();
                            cipherUtil35 = cipherUtil352;
                            CipherUtil35 cipherUtil352 = Globals.Minecraft.screen;
                            object = cipherUtil352;
                            if (nArray != null) break block2;
                            if (!(object instanceof ChatScreen)) break block3;
                            object = cipherUtil352.method_25399();
                        }
                        Screen class_4372 = object;
                        bl = object instanceof EditBox;
                        if (nArray != null) break block4;
                        if (!bl) break block3;
                        EditBox cfr_ignored_0 = (EditBox)class_4372;
                        bl = ((EditBox)cipherUtil352.method_25399()).method_20315();
                    }
                    if (nArray != null) break block5;
                    if (bl) break block6;
                }
                return;
            }
            bl = cipherUtil35.commandDataUtil.mouseScrolled(eventMouse$Scroll.getMouseX(), eventMouse$Scroll.getMouseY(), eventMouse$Scroll.getScrollDeltaY());
        }
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key object) {
        int n;
        int[] nArray;
        block8: {
            block9: {
                block6: {
                    block7: {
                        Screen class_4372;
                        Screen class_4373;
                        block5: {
                            long l = longValue ^ 0x1991FA743DC9L;
                            nArray = SettingUtil3.getIntArray_26();
                            CipherUtil35 cipherUtil35 = object2;
                            Object object2 = object;
                            object = cipherUtil35;
                            class_4372 = class_4373 = Globals.Minecraft.screen;
                            if (nArray != null) break block5;
                            if (!(class_4372 instanceof ChatScreen)) break block6;
                            class_4372 = class_4373.method_25399();
                        }
                        Screen class_4374 = class_4372;
                        n = class_4372 instanceof EditBox;
                        if (nArray != null) break block7;
                        if (n == 0) break block6;
                        EditBox cfr_ignored_0 = (EditBox)class_4374;
                        n = ((EditBox)class_4373.method_25399()).method_20315() ? 1 : 0;
                    }
                    if (nArray != null) break block8;
                    if (n != 0) break block9;
                }
                return;
            }
            n = ((EventMouse$Key)object2).getAction();
        }
        if (nArray == null) {
            if (n == 5 >> 2) {
                n = ((CipherUtil35)object).commandDataUtil.mouseClicked(((EventMouse)object2).getMouseX(), ((EventMouse)object2).getMouseY(), ((EventMouse$Key)object2).getButton()) ? 1 : 0;
            }
        }
    }

    private static IdentifierException calcclass_151_482(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1263(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C6B;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            CipherUtil35.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1264(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil35.calcInt_1263(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1451(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1265(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 21;
            case 2 -> 48;
            case 3 -> 49;
            case 4 -> 15;
            case 5 -> 61;
            case 6 -> 62;
            case 7 -> 31;
            case 8 -> 19;
            case 9 -> 2;
            case 10 -> 23;
            case 11 -> 39;
            case 12 -> 4;
            case 13 -> 36;
            case 14 -> 8;
            case 15 -> 55;
            case 16 -> 10;
            case 17 -> 17;
            case 18 -> 40;
            case 19 -> 32;
            case 20 -> 57;
            case 21 -> 44;
            case 22 -> 7;
            case 23 -> 12;
            case 24 -> 59;
            case 25 -> 37;
            case 26 -> 29;
            case 27 -> 47;
            case 28 -> 45;
            case 29 -> 43;
            case 30 -> 5;
            case 31 -> 52;
            case 32 -> 24;
            case 33 -> 35;
            case 34 -> 3;
            case 35 -> 6;
            case 36 -> 60;
            case 37 -> 34;
            case 38 -> 33;
            case 39 -> 50;
            case 40 -> 56;
            case 41 -> 42;
            case 42 -> 30;
            case 43 -> 20;
            case 44 -> 0;
            case 45 -> 9;
            case 46 -> 13;
            case 47 -> 54;
            case 48 -> 28;
            case 49 -> 46;
            case 50 -> 18;
            case 51 -> 51;
            case 52 -> 58;
            case 53 -> 26;
            case 54 -> 41;
            case 55 -> 11;
            case 56 -> 25;
            case 57 -> 1;
            case 58 -> 38;
            case 59 -> 16;
            case 60 -> 53;
            case 61 -> 22;
            case 62 -> 14;
            default -> 63;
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
        CipherUtil35.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1013() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\f\u0019\t#nP\f\u0019\u001e\u007fb_\u0016R\u001eabJ\u0011#N91";
        objectArray[1] = Boolean.TYPE;
        CipherUtil35.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "k\rl;O\rw\u0017ngU\u0019g\u0014%vQ\u0011a\u0011\u007f;\\\bmQncX\u0016p\f%vQ\u0011a\u0011\u007f;T\u0016t\n\u007f;x\u000ea\u0011\u007fXR\rw\u001a/F^\nk\u0013g";
        objectArray[3] = Double.TYPE;
        CipherUtil35.listOfString[3] = "java/lang/Double";
        objectArray[4] = "s\u007f/\u0006p4oe-Zj \u007fffKn(yc<\u0006k,laf\u04d0";
        objectArray[5] = "\u000e=";
        objectArray[6] = "r:`\u0019GFn bE]R~#)TYZx&s\u0019\\^m$)\u042a";
        objectArray[7] = "s<\u0007\u00065\u001do&\u0005Z/\t\u007f%NK+\u0001y \u0014\u0006&\u0018u`\u0005^\"\u0006h=NK+\u0001y \u0014\u0006.\u0006l;\u0014\u0006\u0002\u001ey \u0014e(\u001do+";
        objectArray[8] = ",9*q\u0002X,9=-\u000eW6r=3\u000eB1\u0003jlX";
        objectArray[9] = "Zy\u001aF\u00002Zy\r\u001a\f=@2\r\u0004\f(GC]^Y";
        objectArray[10] = "/1\u0006v\u001323+\u0004*\t&#(O;\r.%-\u0015v\b*0/O\u055c";
        objectArray[11] = "\u001fOKc{\u0000\u001fO\\?w\u000f\u0005\u0004\\!w\u001a\u0002u\u000ex'";
        objectArray[12] = ".,91sR.,.m\u007f]4g.s\u007fH3\u0016~..";
        objectArray[13] = ";N\u001dXE~'T\u001f\u0004_j7WT\u0015[b1R\u000eXV{=\u0012=\u001aXi5P\t";
        objectArray[14] = "`\u0014\u0015\u0014u=|\u000e\u0017Ho)l\r\\Yk!j\b\u0006\u0014f8fH\u0017Lb&{\u0015\\Yk!j\b\u0006\u0014n&\u007f\u0013\u0006\u0014B>j\b\u0006qb1m\t\u0013Hc";
        objectArray[15] = "=u(\u001fFy!o*C\\m1laR[~7)*GQb&)<EUk7)\u001cEUk7";
        objectArray[16] = Integer.TYPE;
        CipherUtil35.listOfString[16] = "java/lang/Integer";
        objectArray[17] = "X 4Q\u0016\rS/%\u001ew\u0003X$!D";
        objectArray[18] = "/hh\t !3rjU:5#q!D=&%4jQ7:44{^\"1n_yB< \u0003{aD78,{mK7";
        objectArray[19] = Void.TYPE;
        CipherUtil35.listOfString[19] = "java/lang/Void";
        objectArray[20] = "\u0014i+\t\u0000@\bs)U\u001aT\u0018pbD\u001e\\\u001eu8\t\u001bX\u000bwbB\u0004P\u0015o?\t\u0015T\u0016~bU\u0017[\u001f~>\t\u03b2";
        objectArray[21] = "\u0000\u0002\u000beT\u0015\u0000\u0002\u001c9X\u001a\u001aI\u001c'X\u000f\u001d8Lx\u000b";
        objectArray[22] = "j\u0018?-\\\u0019v\u0002=qF\rf\u0001v`B\u0005`\u0004,-O\u001clD=uK\u0002q\u0019v`B\u0005`\u0004,-G\u0002u\u001f,-k\u001a`\u0004,NA\u0019v\u000f|HK\u0015";
        objectArray[23] = "cWo\u0017B%sO5]=+`JE\u0007A%jP\f\u0006D\"d\\=]S$26";
        objectArray[24] = "w,\nMu!,g\u0011H\u000b\u0496Hm\u0007\u001cd7uuH\u001e";
        objectArray[25] = "q\u000e<:Z0$\u0011:0<VB:\u0003bE1)\u0011=7Z7#";
        objectArray[26] = "0\u000b^myqx\u001d\u001cb\u001all\n&hvbo\u0017\u000eua\u0003k\u000f\u0005fp20\u0018\u00030\u001a";
        objectArray[27] = "07\u00046\u0012\u001d /^|m\u00133*-0\u0011\u000090g'\u0014\u001a7<V|\u0003\u001caV";
        objectArray[28] = "\u0013Q]G\n0A\u0013\u001a\u000fg:C\u0013 \u001a\u001a.C?eG\u000b?O\u0005]\u001c\r2Po";
        objectArray[29] = "^5|j\u0006\n\u001c<>df^\u000e2ci\nlYs8?W;](f5\nUX<nif";
        objectArray[30] = "Q3pEch\u0003q7\r\u000eb\u0001q\r\u0018sv\u0001\\HEbg\rgp\u001edj\u0012\r";
        objectArray[31] = "U\u0005<\u0007<BBGnTSTTCJQ5DT[eU?/B@hW#\u0012Z\u000fj8?HH\u0002<X#EV\u0001\u0001";
        objectArray[32] = "\u0017Jl8\u0000.\u0017Sj2`1F@t?7f\u0018\u0010-S]$XIpb\u001f-\u001aG";
        objectArray[33] = ";\u000f]z\u0005@;]\u0011.x\u017e\u0007\n\u0010tHTb\u0005E*\u001b1n\u0014B/\u001dJh\u0002T\u0011\u0014VvY\u0012q\b[hZ/";
        objectArray[34] = "\u0006\u0004Cr\u0005\u0007N\u0012\u0001}f\u001aZ\u0005=}\u0017u]\u0000\u0018y\fD\u0006\u0017\u001e/f";
        objectArray[35] = "L\u0010+ \tL\u0004\u0006i/jQ\u0010\u0011M>\u0003Q\u0010m\u007f;U\u000f\u001bS*$S\u0005}";
        objectArray[36] = "U\u0010K\u0011e-S\u0006]/e;@\u0000ACWl\u0004[\u001f\u0012\u0000-C\tI_=5\f\u000b&";
        objectArray[37] = "7s;\r\u000b2q{-Yi1ci\u0018^\u00139jq\u000fX\r\"gDC\u000f\u00054o\u007f{T\u00039p\u0015";
        objectArray[38] = "\u0006o{\n,hErn\u0013^\u0155<(t^<d_uzPa\u0006";
        objectArray[39] = "m\u0015\u000e\u00175y%\u0003L\u0018Vd1\u0014z\u001e*j;\u000e3\u001f/m5\u0002\u0002D8kch";
        objectArray[40] = "cqg:L&1)8 \"\u03c7\u000e'c4\u0012zk(6jA\u001f";
        objectArray[41] = "u\"=\"[!upqv&\u0115I ?$\u001852&)2&:0/&#\u0017a')pIL)/ %x\u0017>)vO#_6 #~xH0vI46O?9t,yMP";
        objectArray[42] = ":BK\u000f39:\u0010\u0007[N-aTB\t\u0015#|N]\u0000#$\u0006\u0013U\u000e/\">HS\u00030H<ES\u0005$pgC^\u001aNrjCX\u000ev)lNGd57oFIY-xm)";
        objectArray[43] = "sPz?p\u001f!\b%%\u001e\u03db\u001e\u000119 Ce\u0007'/\u001e";
        objectArray[44] = "\u001al\u007f``COsyj\u0006\u0010\nh)5}}\u0018/{1g\u001cNj0m\u0006\u0006\f|/!;\u001eC~@";
        objectArray[45] = "zV5x\u00071z\u0004y,z%!@<~1$'V$~\u0016@|Q-r\u0010x'W mzz*W&yB!,Z9\u0013\u00109 T-\"K.&\u0002Gh\u0005))MzpJ+F";
        objectArray[46] = "\u001c5P\u0001.mG~K\u0004Pb#?\u001c@3nHr\u001e[2\u000b\u00131[Z5`^3@[P";
        objectArray[47] = " 8#.\u007f_{s8+\u0001\u0496\u001fy.\u007fnI\"aa}";
        objectArray[48] = "\f!E]6OA/_@ZTVJ\u0005^&Z];\u0005G P";
        objectArray[49] = "/\fvOUKz\u0013pE3-\u0001.\u0015~Z\fyD/@\u000f\u0013\u007fN";
        objectArray[50] = ",J;%]hd\\y*>upK],W|VPj*>pdQo-\u000f+sW9G";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "4\u0005\u001a\u00160\u0007oN\u0001\u0013N\u03a6\u000b\u0003\u0003\\%\u001cz\u0003Q\u0010q";
    }

    private static Class calcClass_908(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil35.calcInt_1265(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil35.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2724(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2725(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2726(long l, long l2) {
        int n = CipherUtil35.calcInt_1265(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil35.calcClass_908(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil35.calcClass_908(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil35.calcField_2724(clazz3, string2, clazz2)) != null) {
                    CipherUtil35.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil35.calcField_2725(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil35.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil35.calcClass_908(1224634916528104L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2724(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2725(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2726(long l, long l2) {
        int n = CipherUtil35.calcInt_1265(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = CipherUtil35.calcClass_908(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil35.calcClass_908(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil35.calcMethod_2724(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil35.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil35.calcClass_908(1224634916528104L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil35.calcMethod_2725(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil35.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil35.calcClass_908(1224634916528104L, 0L);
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

    private static MethodHandle calcMethodHandle_908(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == 'm' || c == 'U' || c == '\u00cb') {
                field = CipherUtil35.calcField_2726(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil35.calcMethod_2726(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1271(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil35.calcMethodHandle_908(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1452(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil35.class, "calcInt_1264", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil35.class, "calcObject_1271", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

