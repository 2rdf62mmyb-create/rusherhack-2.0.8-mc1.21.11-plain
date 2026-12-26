/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil32
extends VoidUtil8 {
    public final /* synthetic */ ExtraTooltips extraTooltips;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public float method() {
        long l = longValue ^ 0x5AA8B31F5C3EL;
        CipherUtil32 cipherUtil32 = this;
        ExtraTooltips extraTooltips = cipherUtil32.extraTooltips;
        return ((Float)extraTooltips.numberSetting_2.getValue()).floatValue();
    }

    private static /* synthetic */ boolean lambda$new$0(ExtraTooltips extraTooltips, ItemStack object) {
        int n;
        block2: {
            block3: {
                boolean bl;
                block4: {
                    block5: {
                        long l = longValue ^ 0x51DF0714BF1EL;
                        int n2 = VoidUtil8.getInt_79();
                        ExtraTooltips extraTooltips2 = extraTooltips;
                        extraTooltips = object;
                        Object object2 = object = extraTooltips2;
                        n = ((Boolean)((ExtraTooltips)object2).booleanSetting_3.getValue()).booleanValue();
                        if (n2 == 0) break block2;
                        if (n == 0) break block3;
                        Object object3 = object;
                        float f = ((Float)((ExtraTooltips)object3).numberSetting_2.getValue()).floatValue() - 0.0f;
                        n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                        if (n2 == 0) break block2;
                        if (n <= 0) break block3;
                        DataComponentType class_93312 = DataComponents.WRITTEN_BOOK_CONTENT;
                        ExtraTooltips extraTooltips3 = extraTooltips;
                        bl = ((DataComponentHolder)extraTooltips3).method_57826(class_93312);
                        if (n2 == 0) break block4;
                        if (bl) break block5;
                        DataComponentType class_93313 = DataComponents.WRITABLE_BOOK_CONTENT;
                        ExtraTooltips extraTooltips4 = extraTooltips;
                        n = ((DataComponentHolder)extraTooltips4).method_57826(class_93313) ? 1 : 0;
                        if (n2 == 0) break block2;
                        if (n == 0) break block3;
                    }
                    bl = true;
                }
                return bl;
            }
            n = 0;
        }
        return n != 0;
    }

    public int method_32664(Font object) {
        long l = longValue ^ 0x7C06F4469B3BL;
        CipherUtil32 cipherUtil32 = cipherUtil322;
        CipherUtil32 cipherUtil322 = object;
        object = cipherUtil32;
        return (int)(145.0f * ((CipherUtil32)object).method());
    }

    @Override
    public void method(GuiGraphics class_3322, Matrix3x2fStack object, double d, double d2, double d3, double d4) {
        Object cipherUtil322;
        long l = longValue ^ 0x5EE60F454D68L;
        CipherUtil32 cipherUtil32 = cipherUtil322;
        cipherUtil322 = object;
        Object object2 = object = cipherUtil32;
        ItemStack class_17992 = ((VoidUtil8)object2).getclass_1799();
        BookViewScreen.class_3931 class_39312 = BookViewScreen.class_3931.method_17562((ItemStack)class_17992);
        float f = ((CipherUtil32)object2).method();
        long cfr_ignored_1 = 0x6F8C90628457C1FCL ^ l;
        cfr_ignored_1 = 0x21961E02B5632A53L ^ l;
        cipherUtil322.pushMatrix();
        cipherUtil322.translate((float)d, (float)d2);
        float f2 = f;
        cipherUtil322.scale(f2, f2);
        long cfr_ignored_5 = 0x537C8B92D5C2E5D3L ^ l;
        cfr_ignored_5 = 0x7F2E5535DE14E7F2L ^ l;
        cfr_ignored_5 = 0x5449BFDAEA63849BL ^ l;
        cfr_ignored_5 = 0x1902B872E2182C93L ^ l;
        class_3322.method_25290(RenderPipelines.GUI_TEXTURED, BookViewScreen.BOOK_LOCATION, 2 & 5, 3 >> 2, 20.0f, 1.0f, 145, 180, 256, 256);
        cipherUtil322.translate(16.0f, 14.0f);
        long cfr_ignored_6 = 0xEF4D9193F1B2853L ^ l;
        boolean bl = 3 ^ 3;
        class_3322.method_51440(Globals.Minecraft.font, (FormattedText)class_39312.method_17563(3 & 4), bl ? 1 : 0, bl ? 1 : 0, 113, Color.BLACK.getRGB(), bl);
        cipherUtil322.popMatrix();
    }

    public int method_32661(Font object) {
        long l = longValue ^ 0x75EE0D36A29FL;
        CipherUtil32 cipherUtil32 = cipherUtil322;
        CipherUtil32 cipherUtil322 = object;
        object = cipherUtil32;
        return (int)(180.0f * ((CipherUtil32)object).method()) + (4 ^ 5);
    }

    public CipherUtil32(ExtraTooltips object) {
        CipherUtil32 cipherUtil32 = object2;
        Object object2 = object;
        object = cipherUtil32;
        ((CipherUtil32)object).extraTooltips = object2;
        ((VoidUtil8)object)(arg_0 -> CipherUtil32.lambda$new$0((ExtraTooltips)object2, arg_0));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                CipherUtil32.longValue = VectorUtil.calcUtil3_2(-6754090845444758254L, -7961251528685858381L, MethodHandles.lookup().lookupClass()).calcLong_10(52414201915678L);
                CipherUtil32.listOfObject = new Object[58];
                CipherUtil32.listOfString = new String[58];
                CipherUtil32.doVoid_1002();
                CipherUtil32.map = new HashMap<K, V>(13);
                var0 = CipherUtil32.longValue ^ 80091678661760L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[7];
                var5_4 = 0;
                var6_5 = "]\u00e2\u00c0\u00c4\u00c7R\n\u00b5]\u00c3d\u00f9^\u00f2\u00c7\u00b9\u00b3\u0007\u00edm\u00fc\u00f2\u00d4n50\u00ba\u0010ogM\u00e2z\u00bf\u00b3\rn\u001a\u00d6\u0088";
                var7_6 = "]\u00e2\u00c0\u00c4\u00c7R\n\u00b5]\u00c3d\u00f9^\u00f2\u00c7\u00b9\u00b3\u0007\u00edm\u00fc\u00f2\u00d4n50\u00ba\u0010ogM\u00e2z\u00bf\u00b3\rn\u001a\u00d6\u0088".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\n9\u00eafbVm&\u001e\u0097\u008e\u00a9T\u00c4k\u001c";
                    var7_6 = "\n9\u00eafbVm&\u001e\u0097\u008e\u00a9T\u00c4k\u001c".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        CipherUtil32.listOfLong = var8_3;
        CipherUtil32.listOfInteger = new Integer[7];
        CipherUtil32.listOfString[1] = "java/lang/Float";
        CipherUtil32.listOfString[9] = "java/lang/Integer";
        CipherUtil32.listOfString[18] = "java/lang/Boolean";
        CipherUtil32.listOfString[19] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_475(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1250(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2E0;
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
            CipherUtil32.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1251(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil32.calcInt_1250(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1434(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1252(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 44;
            case 2 -> 13;
            case 3 -> 11;
            case 4 -> 14;
            case 5 -> 30;
            case 6 -> 49;
            case 7 -> 12;
            case 8 -> 7;
            case 9 -> 26;
            case 10 -> 59;
            case 11 -> 50;
            case 12 -> 63;
            case 13 -> 20;
            case 14 -> 16;
            case 15 -> 41;
            case 16 -> 43;
            case 17 -> 51;
            case 18 -> 61;
            case 19 -> 9;
            case 20 -> 27;
            case 21 -> 2;
            case 22 -> 32;
            case 23 -> 23;
            case 24 -> 52;
            case 25 -> 31;
            case 26 -> 5;
            case 27 -> 39;
            case 28 -> 18;
            case 29 -> 40;
            case 30 -> 37;
            case 31 -> 10;
            case 32 -> 36;
            case 33 -> 55;
            case 34 -> 19;
            case 35 -> 60;
            case 36 -> 21;
            case 37 -> 6;
            case 38 -> 33;
            case 39 -> 46;
            case 40 -> 17;
            case 41 -> 38;
            case 42 -> 0;
            case 43 -> 25;
            case 44 -> 4;
            case 45 -> 42;
            case 46 -> 34;
            case 47 -> 54;
            case 48 -> 22;
            case 49 -> 3;
            case 50 -> 8;
            case 51 -> 15;
            case 52 -> 1;
            case 53 -> 58;
            case 54 -> 56;
            case 55 -> 62;
            case 56 -> 24;
            case 57 -> 45;
            case 58 -> 28;
            case 59 -> 57;
            case 60 -> 48;
            case 61 -> 47;
            case 62 -> 35;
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
        CipherUtil32.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1002() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "h\u007fE-^<teGqD(df\f`@ bcV-E$wa\f\u04f5";
        objectArray[1] = Float.TYPE;
        CipherUtil32.listOfString[1] = "java/lang/Float";
        objectArray[2] = "3;\u001ctU3/!\u001e(O'?\"U9K/9'\u000ftN+,%U\u04b7";
        objectArray[3] = "3Y\u0016f,'/C\u0014:63?@_+1 9\u0005\u0002-*&5E\u0016f\u0010'1I\u0014:\r7(_\u0018&9";
        objectArray[4] = "\u0011YG\u0013\u001f#\rCEO\u00057\u001d@\u000e^\u0002$\u001b\u0005SX\u0019\"\u0017EG\u0013>3\n_IS\n";
        objectArray[5] = "QZ\u0012\u0013'yZU\u0003\\FwQ^\u0007\u0006";
        objectArray[6] = "\r+3C+V\u0006$\"\fCV\b+1";
        objectArray[7] = "aOD\u0000'\u0000cQ\rc,\u001b|T[\u001d5]hnWO.\u0004";
        objectArray[8] = "9U\f\u0012A\u001d9U\u001bNM\u0012#\u001e\u001bPM\u0007$oK\u0004\u001bFsS\u0014]_\u0007\b\u0003A\u000f\u001d";
        objectArray[9] = Integer.TYPE;
        CipherUtil32.listOfString[9] = "java/lang/Integer";
        objectArray[10] = "%@qC\u001a\u001d%@f\u001f\u0016\u0012?\u000bf\u0001\u0016\u00078z7XAE";
        objectArray[11] = "+Y:9U-+Y-eY\"1\u0012-{Y76c}/\u000fv";
        objectArray[12] = "W\u0016<l7\u0017W\u0016+0;\u0018M]+.;\rJ,z{lN";
        objectArray[13] = "\r\u0005ii8P\u0010\u00101Ky]\b\u0016";
        objectArray[14] = "\u0013(T\nJY\u0013(CVFV\tcCHFC\u000e\u0012\u0011\u0013\u001e\t";
        objectArray[15] = "\u001chu\u0000we\u001chb\\{j\u0006#bB{\u007f\u0001R2\u001d(";
        objectArray[16] = "p-\u001fYK6p-\b\u0005G9jf\b\u001bG,m\u0017XE\u0011";
        objectArray[17] = "1/~eN~1/i9Bq+di'Bd,\u0015?x\u0017/";
        objectArray[18] = Boolean.TYPE;
        CipherUtil32.listOfString[18] = "java/lang/Boolean";
        objectArray[19] = Void.TYPE;
        CipherUtil32.listOfString[19] = "java/lang/Void";
        objectArray[20] = "Q\u001aTp\u0004\\Q\u001aC,\bSKQC2\bFL \u0011n^\f\u0006";
        objectArray[21] = "C=-@>kJ3.\t}fL3:\u000b``\u000e\")\u001e6hI<%@\u0001aN6%\u001c\u0003mP7,\u0007=a";
        objectArray[22] = "\u0016?tOb\u001f\u0014!=,i\u0004\u000b$kRpB\u001f";
        objectArray[23] = "Jne*|^VtgvfJFw,gbB@rv*gFUp,\u0378";
        objectArray[24] = "&9\"\u0014nE:# HtQ* kYpY,%1\u0014}@ e\u0002VsR('6";
        objectArray[25] = "\u0013@IbM\u0003\u0013@^>A\f\t\u000b^ A\u0019\u000ez\u000e}\u0010";
        objectArray[26] = "Pm\u0010A<pPm\u0007\u001d0\u007fJ&\u0007\u00030jMW]\\b(";
        objectArray[27] = "2Zf\u001b\u0007\u00142ZqG\u000b\u001b(\u0011qY\u000b\u000e/`#\u0000[";
        objectArray[28] = "\u0014cq5> \bysi$4\u0018z8x#'\u001e?e~8!\u0012\u007fq5\u000e:\u0014}sz\"\u0006\u001eebr\"2";
        objectArray[29] = "\rrpe'\u001e\rrg9+\u0011\u00179g'+\u0004\u0010H=xyC";
        objectArray[30] = "cqa\u0017YSh~pX5Pf|r\u0017\u0019";
        objectArray[31] = "9B?\u000f~at\f<\u001a\u0012fbE\u0016\u0002nddMSWmraQ,\u001a#qt=";
        objectArray[32] = "\u0006\u001b,\u0018\u0006W\u001e\u0005=|\u0011i\u0005\ny@\u0004\u0012\r@ Mx\b\u0016C~\u0000\u0003\u0000\\\u001as|";
        objectArray[33] = "3\u0003YtYt7R\\'$a`E[\"HS4\u0006\u0006{\u001f\u00043GZ'Gu5S\u00075$;n]T4N9`^^E";
        objectArray[34] = "/'\\\by#j#^N\u0015&y5d]q4yI\u0001N+5,%D\r+%\u0014";
        objectArray[35] = "<L\u0000jpa8\u001d\u00059\rto\n\u0002<aF;I_e7\u00113\b\u00051a/mG\u0000j\r/8\u0014S&}+i\u0011\u0000[";
        objectArray[36] = ",1^R\\\u007f/m\u0000P9r/k\u0001ZP~\u0016e\u0001JT\u0018#v\u001aJPg+`YO9";
        objectArray[37] = "\u000fC*?w?\u000f\fm,\n\u03fe`C('`?^\u001dg\";S";
        objectArray[38] = "\u0004\u001e\u0000W\"(\f\rL\u001f@p\u0000\u001c\u001d\b,BW]G^x\u0015\u0000\u001e\u0010\u0016))\u0000\u0005\u0013\u0011@%\u000b[B\u0003<$\u0017_\u0000o~k\f\u0002\u001e\u001ex\u007fQ\u0010}Q>t\u000f\u0003\fW*)\u001d`\u000f\u000e\u007f+\u001f\u0010\u0012Pp\u0015\u001f\u0001BQ2e\u0002_Mo~k\f\u0002\u001e\u001ex\u007fQ\u0010}Q>t\u000f\u0003\fW*)\u001d`C\u0011!w\u000e\u0011E\u0005|em^\u0003\u000e\"v\u001cX\u0017S0\u0015\u0001\u000e\fU'vT\u0005\u0001\u0014@";
        objectArray[39] = "\u0017-\u0017@Db\u000f3\u0006$\u045d\\\u0007/F\u001aH,\u001aqI$";
        objectArray[40] = "/\u0014D&? 2\u0006\u0003pP0-\u0012Z'\u0007b}A\u0003pP?\"\u0004U5,2.NT";
        objectArray[41] = "%<(~le=/po\u00022$0psUezb.\u001fha&</x~b,f";
        objectArray[42] = "`U\u0005i\u0012_>\u001a\u00002~\u0004<W\u0002d\u00126l\u0014R9@a0E\u0019h\u0000\u001d=ISi~\n+T\u001fj\u0001\u0002=\u0017\u001a\u0003";
        objectArray[43] = "\u0001\u000b>^[\u001f\u0004\u001dg\r;\u04588@m\rG\u001fE\u0013sXY";
        objectArray[44] = "\taj,\u0002Q\fw3\u007fb\u03df0r\"!]OU` (\u0002";
        objectArray[45] = "5J\u0004H&D5\u0005C[[\u04e5ZE\u0006V9K+C\u0012\u000b+(";
        objectArray[46] = "\u000b|\u001fO\rwY1EJ5zZ \u001bHb-\u0004tF\u001b5$]v@HI%Ar\u0002";
        objectArray[47] = "6\u001f\u0002tQ}b\u0014\u0016s5*jR3^\u007fE9P\bsV4?DUa5";
        objectArray[48] = "(ia#\u0014Y5{&u{I*o\u007f\",\u001bz<#p{F%yp0\u0007K)3q";
        objectArray[49] = ".I)\u00065]zB=\u0001Q/[1\t QT.\u0013'\u0007i\u0000%\u0007 ";
        objectArray[50] = "Z\u0010M,\r;R\u0003\u0001doc^\u0012Ps\u0003Q\u000eW\f(W\u0006YSSuTaOPY/om\nVOk\u00029\n\u0017@\u0014QxR\fSeWl\u000f\u001e0*\u0011gQ\rA,\u0005:Cn\u000ej\u000edP\u001f\b~Sv3PNu\reBVZ(\u001f\u0006X\u0014Oi\u0006yP\u0002\floj]\u001f\ns\f?V\u0012K\u0014";
        objectArray[51] = ".{f\u0002\u0011\u0006zrlQ|\u0012\"|s\u0005+A}!'R|\u0011=|n\u0000@\u0011&\u007fi";
        objectArray[52] = "r\u0012d0z^j\fuT\u04b3`)\u0000:7d\u0000,\u0016cd";
        objectArray[53] = "AS,a\u000eD\f\u001d/tb@\u0016E$hbI\u001c\u0013~w\u0012TB\u001c@w\u0003\u0004C^0j]\u000b}B)z\u0000\\DJ;5];";
        objectArray[54] = "\fr*4\u001d\u0000A<)!q\u0003Jd +\u0015\u0016L`F\"\u0010@\u000e\u007f6?NO0\u007f'oO\r@by`q\u0011Yr$7H\u0019K=yP";
        objectArray[55] = "_b!E8b\u001f`2H\u00037\u0007`)Y]0\u0007z-%q8\\92UlfS\u0007";
        objectArray[56] = "\u0011h\u0014;\\\u001c\\&\u0017.0\u001bPl\u0018\u001aY\u001fWv\b_\f\u001cAs\u0014 ARBfx";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "/\u0002d{\u000eL T!\u007f7X$;{$\u000b\\!\u0002c7SM";
    }

    private static Class calcClass_899(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil32.calcInt_1252(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil32.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2697(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2698(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2699(long l, long l2) {
        int n = CipherUtil32.calcInt_1252(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil32.calcClass_899(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil32.calcClass_899(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil32.calcField_2697(clazz3, string2, clazz2)) != null) {
                    CipherUtil32.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil32.calcField_2698(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil32.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil32.calcClass_899(381383172461749L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2697(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2698(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2699(long l, long l2) {
        int n = CipherUtil32.calcInt_1252(l, l2);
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
                clazz3 = CipherUtil32.calcClass_899(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil32.calcClass_899(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil32.calcMethod_2697(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil32.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil32.calcClass_899(381383172461749L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil32.calcMethod_2698(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil32.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil32.calcClass_899(381383172461749L, 0L);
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

    private static MethodHandle calcMethodHandle_899(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == 'V' || c == '\u00fc' || c == 'I') {
                field = CipherUtil32.calcField_2699(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'V' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil32.calcMethod_2699(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1257(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil32.calcMethodHandle_899(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1435(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil32.class, "calcInt_1251", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil32.class, "calcObject_1257", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

