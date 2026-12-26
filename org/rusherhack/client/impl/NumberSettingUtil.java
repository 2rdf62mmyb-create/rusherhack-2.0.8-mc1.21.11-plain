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
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.TimerUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class NumberSettingUtil
extends CipherUtil34<NumberSetting<?>> {
    private boolean boolValue;
    private double doubleValue;
    private boolean boolValue_1;
    private final Animation animation;
    private String string;
    private static final long longValue = VectorUtil.calcUtil3_2(2455530440180597639L, -6100848837632097136L, MethodHandles.lookup().lookupClass()).calcLong_10(55372856092056L);
    private static final String string_1;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public String getString_0() {
        long l = longValue ^ 0x2585117408DCL;
        boolean bl = ListSettingUtil2.isEnabled_1253();
        NumberSettingUtil numberSettingUtil = this;
        if (bl) {
            if (numberSettingUtil.boolValue_1) {
                return this.string + "_";
            }
            numberSettingUtil = this;
        }
        return ((NumberSetting)numberSettingUtil.setting).getDisplayName();
    }

    @Override
    public boolean charTyped(char n) {
        boolean bl;
        block2: {
            NumberSettingUtil numberSettingUtil;
            int n2;
            block3: {
                int n3;
                block7: {
                    int n4;
                    block8: {
                        block5: {
                            boolean bl2;
                            block6: {
                                long l;
                                block4: {
                                    l = longValue ^ 0xE7FDCDF9499L;
                                    bl2 = ListSettingUtil2.isEnabled_1252();
                                    n2 = n;
                                    numberSettingUtil = this;
                                    bl = numberSettingUtil.boolValue_1;
                                    if (bl2) break block2;
                                    if (!bl) break block3;
                                    n3 = Character.isDigit((char)n2);
                                    if (bl2) break block4;
                                    if (n3 != 0) break block5;
                                    n3 = n2;
                                }
                                long cfr_ignored_0 = 0x414A8241E84D109FL ^ l;
                                n4 = 46;
                                if (bl2) break block6;
                                if (n3 == n4) break block5;
                                n3 = n2;
                                long cfr_ignored_1 = 0x61A8B471562BB473L ^ l;
                                n4 = 45;
                            }
                            if (bl2) break block7;
                            if (n3 != n4) break block8;
                        }
                        numberSettingUtil.string = numberSettingUtil.string + (char)n2;
                    }
                    n4 = 1;
                    n3 = 1;
                }
                return n3 != 0;
            }
            bl = super.charTyped((char)n2);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x56429496BCDBL;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        int n4 = n;
        NumberSettingUtil numberSettingUtil = this;
        boolean bl2 = numberSettingUtil.boolValue_1;
        if (bl) return bl2;
        if (!bl2) {
            bl2 = super.keyTyped(n4, n2, n3);
            return bl2;
        }
        int n5 = n4;
        if (bl) return n5 != 0;
        switch (n5) {
            case 256: 
            case 257: {
                numberSettingUtil.boolValue_1 = 2 & 5;
                try {
                    numberSettingUtil.doVoid_362();
                    return true;
                }
                catch (NumberFormatException numberFormatException) {
                    numberSettingUtil.animation.restart().play();
                }
                return true;
            }
            case 259: {
                boolean bl3 = numberSettingUtil.string.length();
                if (bl) return bl3;
                if (bl3 <= false) return true;
                numberSettingUtil.string = numberSettingUtil.string.substring(3 >> 2, numberSettingUtil.string.length() - (2 ^ 3));
                return true;
            }
        }
        return 1 != 0;
    }

    public NumberSettingUtil(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, NumberSetting<?> cipherUtil34) {
        long l = longValue ^ 0x1F60AF11B0A4L;
        NumberSettingUtil numberSettingUtil = cipherUtil342;
        CipherUtil34<Object> cipherUtil342 = cipherUtil34;
        CipherUtil34<Object> cipherUtil343 = cipherUtil34 = numberSettingUtil;
        CipherUtil34<Object> cipherUtil344 = cipherUtil34;
        cipherUtil34(panelBase, iPanelItemUtil, cipherUtil342);
        ((NumberSettingUtil)cipherUtil344).boolValue = 2 & 5;
        ((NumberSettingUtil)cipherUtil344).doubleValue = 0.0;
        ((NumberSettingUtil)cipherUtil343).boolValue_1 = 3 & 4;
        CipherUtil34<Object> cipherUtil345 = cipherUtil34;
        ((NumberSettingUtil)cipherUtil343).animation = new Animation(Easing.SINE_PULSE, longValue_1);
        ((NumberSettingUtil)cipherUtil343).string = "";
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0xBB4AE314E8EL;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        int n2 = n;
        NumberSettingUtil numberSettingUtil = this;
        boolean bl2 = numberSettingUtil.calcBool_49(d, d2);
        if (!bl) {
            if (bl2) {
                int n3 = n2;
                if (!bl) {
                    switch (n3) {
                        case 0: {
                            int n4;
                            block4: while (true) {
                                n4 = 0;
                                do {
                                    if (n4 != 0) continue block4;
                                    n4 = 3 >> 1;
                                } while (bl);
                                break;
                            }
                            numberSettingUtil.boolValue = n4;
                            return (3 & 5) != 0;
                        }
                        case 2: {
                            numberSettingUtil.boolValue_1 = 5 >> 2;
                            numberSettingUtil.string = ((Number)((NumberSetting)numberSettingUtil.setting).getValue()).toString();
                            return 3 >> 1;
                        }
                    }
                    n3 = numberSettingUtil.boolValue_1 ? 1 : 0;
                }
                if (!bl) {
                    if (n3 != 0) {
                        numberSettingUtil.boolValue_1 = 3 ^ 3;
                        numberSettingUtil.doVoid_362();
                    }
                    n3 = 1;
                }
                return n3 != 0;
            }
            bl2 = numberSettingUtil.boolValue_1;
        }
        if (!bl) {
            if (bl2) {
                numberSettingUtil.boolValue_1 = 2 & 5;
                numberSettingUtil.doVoid_362();
            }
            bl2 = super.mouseClicked(d, d2, n2);
        }
        return bl2;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        block4: {
            NumberSettingUtil numberSettingUtil;
            int n2;
            block6: {
                NumberSettingUtil numberSettingUtil2;
                block5: {
                    long l = longValue ^ 0x3C914B7A6FAL;
                    boolean bl = ListSettingUtil2.isEnabled_1253();
                    n2 = n;
                    numberSettingUtil2 = this;
                    if (!bl) break block4;
                    if (n2 != 0) break block5;
                    numberSettingUtil = numberSettingUtil2;
                    if (!bl) break block6;
                    if (numberSettingUtil.boolValue) {
                        numberSettingUtil2.boolValue = 2 & 5;
                    }
                }
                numberSettingUtil = numberSettingUtil2;
            }
            super.mouseReleased(d, d2, n2);
        }
    }

    @Override
    public boolean isEnabled_1() {
        return (3 ^ 3) != 0;
    }

    @Override
    public String getString_2() {
        long l = longValue ^ 0x572CFEC1CA31L;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        NumberSettingUtil numberSettingUtil = this;
        if (!bl) {
            if (numberSettingUtil.boolValue_1) {
                return "";
            }
            numberSettingUtil = this;
        }
        return ((NumberSetting)numberSettingUtil.setting).getDisplayValue();
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        double d3;
        double d4;
        NumberSettingUtil numberSettingUtil3;
        long l = longValue ^ 0x32D018A33EBCL;
        NumberSettingUtil numberSettingUtil = numberSettingUtil3;
        boolean bl = ListSettingUtil2.isEnabled_1253();
        NumberSettingUtil numberSettingUtil2 = numberSettingUtil;
        IRenderer2D iRenderer2D = numberSettingUtil2.getPanel().getRenderer();
        numberSettingUtil2.getPanel().getFontRenderer();
        int n = ((TimerUtil2)numberSettingUtil2).intValue = numberSettingUtil2.method(d, d2);
        numberSettingUtil3 = ((NumberSetting)numberSettingUtil.setting).getMinimum();
        boolean bl2 = bl;
        Object t = ((NumberSetting)numberSettingUtil.setting).getMaximum();
        NumberSettingUtil numberSettingUtil4 = numberSettingUtil;
        if (bl2) {
            if (numberSettingUtil4.boolValue) {
                d4 = (d - numberSettingUtil.getDouble_31()) / numberSettingUtil.getWidth();
                d3 = ((Number)((Object)numberSettingUtil3)).doubleValue() + (((Number)t).doubleValue() - ((Number)((Object)numberSettingUtil3)).doubleValue()) * d4;
                d3 = MathUtils.round(d3, 2);
                d3 = MathUtils.clamp(d3, ((Number)((Object)numberSettingUtil3)).doubleValue(), ((Number)t).doubleValue());
                boolean bl3 = 2 ^ 3;
                ((NumberSetting)numberSettingUtil.setting).setValue(d3, bl3, bl3);
            }
            iRenderer2D.drawRectangle(0.0, 0.0, numberSettingUtil.getWidth(), numberSettingUtil.getHeight((3 & 4) != 0), IPanelItemUtil.CONST_1513.getRGB());
            numberSettingUtil4 = ((NumberSetting)numberSettingUtil.setting).getValue();
        }
        d4 = (((Number)((Object)numberSettingUtil4)).doubleValue() - ((Number)((Object)numberSettingUtil3)).doubleValue()) / (((Number)t).doubleValue() - ((Number)((Object)numberSettingUtil3)).doubleValue());
        NumberSettingUtil numberSettingUtil6 = numberSettingUtil;
        numberSettingUtil6 = numberSettingUtil6;
        numberSettingUtil5.doubleValue = (float)MathUtils.interpolate(d4, numberSettingUtil.doubleValue, 0.2);
        d3 = MathUtils.clamp(numberSettingUtil5.getWidth() * numberSettingUtil.doubleValue, 0.0, numberSettingUtil.getWidth());
        iRenderer2D.drawRectangle(0.0, 0.0, MathUtils.round(d3, 0.1), numberSettingUtil.getHeight((3 & 4) != 0), n);
        if (bl2) {
            if (numberSettingUtil6.animation.isPlaying()) {
                d4 = numberSettingUtil.animation.get();
                iRenderer2D.drawRectangle(0.0, 0.0, numberSettingUtil.getWidth(), numberSettingUtil.getHeight((3 ^ 3) != 0), ColorUtils.transparency(Color.RED, (int)Math.max(255.0 * d4, 100.0)).getRGB());
            }
            numberSettingUtil6 = numberSettingUtil;
        }
        super.render(renderContext, d, d2);
        if (!Setting.isEnabled_2550()) {
            ListSettingUtil2.setBool_29(!bl2);
        }
    }

    private void doVoid_362() {
        long l = longValue ^ 0x1534F61B9502L;
        NumberSettingUtil numberSettingUtil = this;
        try {
            ((NumberSetting)numberSettingUtil.setting).setValue(Double.parseDouble(numberSettingUtil.string));
            return;
        }
        catch (NumberFormatException numberFormatException) {
            Object[] objectArray = new Object[2];
            objectArray[5 >> 3] = numberSettingUtil.string;
            objectArray[3 >> 1] = numberFormatException;
            JsonConfigurationUtil.CONST_4230.error(InputBuilder.calcString_104(string_1), objectArray);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[85];
        listOfString = new String[85];
        NumberSettingUtil.doVoid_363();
        long l = longValue ^ 0x192E687C58E8L;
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
        byte[] byArray3 = cipher.doFinal("?k\u0084+8!\u00b5i\u00c0\u00f9\u00af\u00a23\u00e2+xo\u00be~\\q\u00e3\u00ca\u0010\u00d1|\u00d29\u0010\u00f0AO".getBytes("ISO-8859-1"));
        string_1 = NumberSettingUtil.calcString_228(byArray3).intern();
        map = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "X\u00e5\u00d3\u00ff\u00f8\u00d8\u00af\fZ\u0087\u00b7\u00beE\u001b\u00fc/";
        int n2 = "X\u00e5\u00d3\u00ff\u00f8\u00d8\u00af\fZ\u0087\u00b7\u00beE\u001b\u00fc/".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l >>> 56);
        int n5 = 1;
        while (true) {
            if (n5 >= 8) {
                cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
                long l3 = -694578503408961195L;
                byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                longValue_1 = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
                NumberSettingUtil.listOfString[1] = "java/lang/Boolean";
                NumberSettingUtil.listOfString[5] = "java/lang/Double";
                NumberSettingUtil.listOfString[7] = "java/lang/Integer";
                NumberSettingUtil.listOfString[13] = "java/lang/Void";
                NumberSettingUtil.listOfString[26] = "java/lang/Character";
                return;
            }
            byArray9 = byArray9;
            byArray9[n5] = (byte)(l << n5 * 8 >>> 56);
            ++n5;
        }
    }

    private static RuntimeException calcRuntimeException(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String calcString_228(byte[] byArray) {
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

    private static int calcInt_374(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x12;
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
            NumberSettingUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_375(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NumberSettingUtil.calcInt_374(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_425(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_376(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 7;
            case 2 -> 38;
            case 3 -> 34;
            case 4 -> 62;
            case 5 -> 63;
            case 6 -> 30;
            case 7 -> 56;
            case 8 -> 1;
            case 9 -> 40;
            case 10 -> 54;
            case 11 -> 47;
            case 12 -> 0;
            case 13 -> 35;
            case 14 -> 48;
            case 15 -> 4;
            case 16 -> 6;
            case 17 -> 42;
            case 18 -> 49;
            case 19 -> 24;
            case 20 -> 22;
            case 21 -> 46;
            case 22 -> 13;
            case 23 -> 3;
            case 24 -> 29;
            case 25 -> 58;
            case 26 -> 16;
            case 27 -> 61;
            case 28 -> 23;
            case 29 -> 60;
            case 30 -> 5;
            case 31 -> 26;
            case 32 -> 32;
            case 33 -> 36;
            case 34 -> 14;
            case 35 -> 53;
            case 36 -> 50;
            case 37 -> 12;
            case 38 -> 8;
            case 39 -> 9;
            case 40 -> 51;
            case 41 -> 41;
            case 42 -> 43;
            case 43 -> 39;
            case 44 -> 20;
            case 45 -> 18;
            case 46 -> 37;
            case 47 -> 52;
            case 48 -> 45;
            case 49 -> 19;
            case 50 -> 28;
            case 51 -> 17;
            case 52 -> 27;
            case 53 -> 10;
            case 54 -> 11;
            case 55 -> 31;
            case 56 -> 2;
            case 57 -> 44;
            case 58 -> 55;
            case 59 -> 33;
            case 60 -> 15;
            case 61 -> 21;
            case 62 -> 57;
            default -> 59;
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
        NumberSettingUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_363() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "_GQg,6C]S;6\"S^\u0018*2*U[Bg7.@Y\u0018\u026a";
        objectArray[1] = Boolean.TYPE;
        NumberSettingUtil.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "a'2\u000e$\"}=0R>6m>{C9%k{&E\"#g;2\u000e\u0018\"c70R\u00052z!<N1";
        objectArray[3] = "S\u0017Emu(X\u0018T\"\u00151T\u0014V~";
        objectArray[4] = "_8 }3-C\"\"!)9S!i0.*Ud2'(4Cd\n250e>.?2";
        objectArray[5] = Double.TYPE;
        NumberSettingUtil.listOfString[5] = "java/lang/Double";
        objectArray[6] = "\u0004>WS\u0019\u0011\u0018$U\u000f\u0003\u0005\b'\u001e\u001e\u0007\r\u000e\"DS\u0002\t\u001b \u001e'";
        objectArray[7] = Integer.TYPE;
        NumberSettingUtil.listOfString[7] = "java/lang/Integer";
        objectArray[8] = "\u001ew^y\u000f)\u0002m\\%\u0015=\u0012n\u00174\u00115\u0014kMy\u00141\u0001i\u0017\u0275";
        objectArray[9] = "\rqZS\u0000y\u0011kX\u000f\u001am\u0001h\u0013\u001e\u001d~\u0007-N\u0018\u0006x\u000bmZS!i\u0016wT\u0013\u0015";
        objectArray[10] = "|bab1Nwmp-P@|ftw";
        objectArray[11] = "/\n;W\b'$\u0005*\u0018k*1\u0003";
        objectArray[12] = "r\u001aX~\u0012`n\u0000Z\"\bt~\u0003\u00113\u000fgxF^>\tx|\u001cV?\u000e;\\\u0006V=\u0001at\u0007Q";
        objectArray[13] = Void.TYPE;
        NumberSettingUtil.listOfString[13] = "java/lang/Void";
        objectArray[14] = "\u0003~\u0000<d\u0014\u001fd\u0002`~\u0000\u000fgIqz\b\tb\u0013<\u007f\f\u001c`I\u00d5";
        objectArray[15] = "{D`JD+g^b\u0016^?w])\u0007Z7qXsJ_3dZ)\u0139";
        objectArray[16] = "`4R6\u000e[}!\n\u0014OVe'";
        objectArray[17] = "-n[\u001e\u0018m&aJQdt){D\u0012SD?lH\u000fBh(a";
        objectArray[18] = "e<5'|`y&7{fti%|jb|o &'gxz\"|\u0508";
        objectArray[19] = "\tP\nk]\u0001\u0015J\b7G\u0015\u0005IC&C\u001d\u0003L\u0019kN\u0004\u000f\f\u0018,\u0001\u0004\u0007L\b)\u0001$\u0007L\b)f\u0000\u0003O/$\\\u0011";
        objectArray[20] = "/5\u0013\u0016$Q3/\u0011J>E#,Z[:M%)\u0000\u00167T)i\u0001QxT!)\u0011Txt!)\u0011T\u0014E3\"";
        objectArray[21] = "\tJ\u001e\u000eX\u001e\u0015P\u001cRB\n\u0005SWCF\u0002\u0003V\r\u000eK\u001b\u000f\u0016\u000bED\u000f\u0003JWix\u000e\b\\\u001cRO\u0019T|";
        objectArray[22] = "!duMi/=~w\u0011s;-}<\u0000w3+xfMz*'8`\u0006u>+d<\u0005t4:8[%t4:Dw\r\u007f?<s`";
        objectArray[23] = "\u0002N_43!\u001eT]h)5\u000eW\u0016y.&\b\u0012Mn(8\u001e\u0012{u-;\u001fiLs-'";
        objectArray[24] = "\u001ccQV#R\u0017l@\u0019^J\u0004kIP";
        objectArray[25] = "Y\u001a[ L\u001eR\u0015Jo!\u001aR\tL\"\u0016\u0017A";
        objectArray[26] = Character.TYPE;
        NumberSettingUtil.listOfString[26] = "java/lang/Character";
        objectArray[27] = "\ry8NWL\u0011c:\u0012MX\u0001`q\u0003JK\u0007%3\u000fB^\u000be8Nlu\rl";
        objectArray[28] = "\u0003>6R+Vv\u001e=]:\u0019\u0017\u00106V>Cc";
        objectArray[29] = "N,\u0010}nrR6\u0012!tfB5Y0pnD0\u0003}}wHp\u0002'ukRp>=lrU\u001c\u0002:pcD,";
        objectArray[30] = "{\u0001c}\u0016Cg\u001ba!\fWw\u0018*0\b_q\u001dp}\u043b";
        objectArray[31] = "\u000bw\u0005e6D\u0017m\u00079,P\u0007nL(+C\u0001+\u000e$#V\rk\u0005e\b^\u0003b\u00079";
        objectArray[32] = "\u0000\u0011m%}\u001f\u000b\u001e|j\u0017\u001c\u001f\u0012w!";
        objectArray[33] = "\u000fP5`\t \u0013J7<\u00134\u0003I|-\u0014'\u0005\f3 \u00128\u0001V;!\u0015{%C!'\u00152";
        objectArray[34] = "'Za1\"Gp\u0001o9I\u0016s@E6/\u0018{AeWs\u0003{Gb(p\u0003%N\u0000";
        objectArray[35] = "\u0006\u0015M-ki\u0003\u0007R;\u0004s\u001d+S3enf\u0006^3{#\\\u0002Q,|\u0012\u001e^Q<4w_\\L\\";
        objectArray[36] = "\b\u000eYD*\u0015SI\\IG\u0019T\tS\u000e?\u001fV\u001cB\u0019GCJ\u001e\u0004\u0016%\u0015X\u001cSt|\u0000YO\\\u0016*\u0012[\u0018>O?\u0013\b\u0017\\\u0019-\u0011_u\u0005\f,BP\u0017S\u001e.\u00152";
        objectArray[37] = "\u0001\u0016J\u0010t\u0012N\u0012\u0006A\u000bER\u0000i\u0019oWR|\t\u0002sGT\u0003LHiS?";
        objectArray[38] = "]DSN\u001c<A\u0013T\u000e,\\z;w)tZ\u007f&w~J>RM\nEViU\r";
        objectArray[39] = "\u001es(jQX\u001f*~)-N\u0003&ldWT\u0018#\u0017%GL\u0007-z\"KV\u0000L*rTL\u001f!-~NK~,('_I\u0013-qq\u001c5";
        objectArray[40] = "\u001e;Sv|\u0013\\&Ia\u0003BU\u000f]orBH89~:@Ng\\?8].";
        objectArray[41] = "h8\rp\u0014\u00133\u007f\b}y\u00045>\f,yE*(P\"\u001b\u00138*\u0007@D\u0014+:\u000b-C\u00181=j{\u0001\u0015h!\b-\u0013\u0017?C";
        objectArray[42] = "4Iq\u001aoXo\u000et\u0017\u0002OiOpF\u0002\u000evY,H`Xd[{*9Me\btHo_g_\u0016\u0011z^4PtGh\\c2";
        objectArray[43] = "2\u001aL-A]eAB%*\u0018f\u0000s\"N\u001ef|\u00163AYi\u001e@!C\u000e\u000bMA'C^;LU.Jc";
        objectArray[44] = "r\u0007ZUv>%\\T]\u001do&\u001dwRfx/\bJmtd6\f;S\"?9\u001dVR{iza";
        objectArray[45] = "b+fiVG5pha=\u000261YfY\u00046M<wVC9/jeT\u0014[5>l]I>t<q=\u0001b.g?X@`3\u0007>Q\u00152p7?E\u001c;M";
        objectArray[46] = "\u001d\u001c\u00009M\u0019NH\fw+\u001btH\u001fb\u0013\u0000\u0016\u0019MaEr\u001fL\u0015?Y\u0010N\u001e\u0016i+";
        objectArray[47] = "6Id\u0012QQtT~\u0005.\u0019bL\u007fb\u001e\rlUqR\\\u0010vB\u000e";
        objectArray[48] = "\u001f0Ut\u0015\"P4\u0019%j\u03c1!\"\u0011w\n*Dc\u0013jj";
        objectArray[49] = "Ld]8?\"Od\u00031]1\u0011cR'0\u0003\u001fzE.]f\u000eu\u0002!?0\u001cwUC";
        objectArray[50] = "\u0011\"7\u000b@\u001b\u000ft*\u00109\u0017\u0005w)8T\u0010\u0003w0\r]\u0016\u007f%.\t\u0003\u0019\u001ds<\u000bT{Df=X[\u0019\u0012t?\u000f9@\u0007ul\u0000[\u0016\u0015w;b\u0002\u0003\u0014$4\u0000T\u0011\u0016sV_S\u0002\u0006\u007f;X_\u0018\u0001\u001eg\u000eU\u0012B.f\u001a\\\u001b\u007f";
        objectArray[51] = "\u0004\u000fK!?\f]HL{\u0007\u01cdmITp=\t\u000f\u001fFrjk";
        objectArray[52] = "1}EIf\b0$\u0013\n\u001a\u0001<$\u0015Gzel(\u0003B{\bk$\u0019E\u001a";
        objectArray[53] = "t5L\u0003Hf}=D\u0000'ru;2\u001eAaB*\u001a\u0015Jgu=|\u0017Z\"&6C\t]\" G";
        objectArray[54] = "qrbI,\nxzjJC\u001ep|\b^%\u001dpz?IC\u001f!a;J#\u0001w| 3";
        objectArray[55] = "O/\u001f\u0006\u001aA\u001c{\u0013H|\u027f&+\u0017SFHD}\u0005Q\u0011";
        objectArray[56] = ":*3@\u0011vi~?\u000ew@Smz\u001d\u0017-6,x\u0000";
        objectArray[57] = "\u0016F(]T0O\u0001/\u0007l\u015b\u007fQ)\u0017\u0005l\u0006@5\u001b\u0014";
        objectArray[58] = "p\u0010Y\u0004\u0005\u0016/G[k\u0465ij@B\u000bI\f+B_k";
        objectArray[59] = "}VTWe\u0007{S\u000bQ\u0018\u057bA\u0006\u001dS\"\u001e#P\u000fQu|zE\u000e\u0002z\u001e,W\fU\u0018A+D\u001cYuF'^\u001b8";
        objectArray[60] = "\u0004(\u0003Bpg\u0000-\u0002F\u0002\u01d59o\u0019]{;Th\u0015G|";
        objectArray[61] = "x\b1FI\u000e!O6\u001cq\u0316\u0011N.\u0017K\u000bs\u0018<\u0015\u001ci*\r=F\u0013\u000b|\u001f?\u0011q\u0011(\u00166L\u0014P*\u000bV";
        objectArray[62] = "dk6-@I&v,:?\u00039| 4E\u0005T707O\u0006du--Xy";
        objectArray[63] = "\u0010[2\u001fndK\u001c7\u0012\u0003bNI0W\u00032RKoMad@I8/8qA\u001a7MncCMU\u0014{b\u0010B7Bi`G nWh3HB8Ejd*";
        objectArray[64] = " | $\u0002[s(,jd\u04cfI#o%\u0016L$\"6sU";
        objectArray[65] = "*jbAv\u00018 l\u0015\u001cBIp=\u0017n\u0012$qdA-n)/=Z`\u0003(vk\u0019\u001c";
        objectArray[66] = "G\u001c8c\b9\u001c\u001a{21c\u001eUC6ImMG!`[o\u001a%xuZ<\u0015G.gXkw\u001e;f\u000bd\u0015H)d\\\u0006";
        objectArray[67] = "{Ze\u0000\u001d?q\u0001#Yp\u0573\u001f\u0004=\f\tcv[ \u001eN";
        objectArray[68] = "o~,\u0004{:0).k\u012bEu.7\u000b7 4,*k6)a~i[7=hwT";
        objectArray[69] = "\u007f0/qE~,d#?#\u0405\u0016?3%Sj&}.?D";
        objectArray[70] = "\u000eD\u000eb?\u000bW\u0003\t8\u0007\u0003\nE)5f\u0003\u0007Ei >\u000f\u0007\t\fa<\u0012g\u0002\u00113=\u000e\u0005T\u00031jl";
        objectArray[71] = "(Af*\u0012\u0005{\u0015jdt\u0172AOzx\u001dSqNnq\u0014n";
        objectArray[72] = "F|\u001f\u0012\r\u000e\u0019+\u001d}\u0149q\\,\u0004\u001dA\u0014\u001d.\u0019}";
        objectArray[73] = "\u0000b@*l\u001a\u0011~L;W9'H0)1\u0013\u0003?I8-\u001f\u0012";
        objectArray[74] = "M@\u001dj\u0001\u001dFM\u001f'\u007f\u01e5&\u001cK*\u001f\u0012\u001eSOfN";
        objectArray[75] = "})02{&#95/\u0015:f.k5\u00157#k~3x6z==Ovml/7tl)s>\f~y;ui<\u007fm2|T";
        objectArray[76] = "XN\u000f\u0007\u0006V_\u000b^NzWY\fiW\u001cUPp]LJB[\u000bTDBA4";
        objectArray[77] = "z9\u0014d3M5=X5L\u001a)/%e7\r :\u0018B%\u0010)S\t;s\u00078>\bb%DD";
        objectArray[78] = "R`N\u000fg\u0011\u0010}T\u0018\u0018N\u000fp$D`JXnF\u0012rH\u000f\f";
        objectArray[79] = "A\u0006\u001fx\u0013\u0018P\u001a\u0013i(\u000eF\u001c5^ba\u0016\n\u0016hI\f\u0011\u0006\fo(";
        objectArray[80] = "g\u0000K^e}0[EV\u000e,3\u001aoQ~\";\u001bO849;\u001dHG79e\u0014*";
        objectArray[81] = "]@t%&Y\u000e\u0014xk@\u01744\u0007=x \u0002QF?e";
        objectArray[82] = "s\u001263'J,\u0006q0\\\t\u007f\u0011r3\u0010\u0016k\u0001m3\\\u0011)T{\"1\u0010p\u00028^g\t}Qk<1\u001b\u007f\u0006\t";
        objectArray[83] = "\u001bFh\u0014p)B\u0001oNH!\u001fGPO$2\u0012;4V#t\u0010YbD!#r";
        Object[] objectArray2 = objectArray;
        objectArray[84] = "\u001b/_&J\f\u000fkH$2I\u000e}IbJ\\\u000eyIrC5\u001er_p\tL\u000fnSa2\b\u001emVx_\u000f\u0012wQ\u0019XS\u0004}\u0014`IO\bl/";
    }

    private static Class calcClass_322(long l, long l2) {
        Class<?> clazz = null;
        int n = NumberSettingUtil.calcInt_376(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NumberSettingUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_966(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_967(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_968(long l, long l2) {
        int n = NumberSettingUtil.calcInt_376(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NumberSettingUtil.calcClass_322(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NumberSettingUtil.calcClass_322(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NumberSettingUtil.calcField_966(clazz3, string2, clazz2)) != null) {
                    NumberSettingUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NumberSettingUtil.calcField_967(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NumberSettingUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NumberSettingUtil.calcClass_322(710088946475462L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_966(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_967(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_968(long l, long l2) {
        int n = NumberSettingUtil.calcInt_376(l, l2);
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
                clazz3 = NumberSettingUtil.calcClass_322(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NumberSettingUtil.calcClass_322(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NumberSettingUtil.calcMethod_966(clazz, string, clazz2, n2, classArray2)) != null) {
                        NumberSettingUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NumberSettingUtil.calcClass_322(710088946475462L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NumberSettingUtil.calcMethod_967(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NumberSettingUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NumberSettingUtil.calcClass_322(710088946475462L, 0L);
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

    private static MethodHandle calcMethodHandle_322(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == '\u00d2' || c == 'j' || c == 'Z') {
                field = NumberSettingUtil.calcField_968(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NumberSettingUtil.calcMethod_968(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'u' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_400(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NumberSettingUtil.calcMethodHandle_322(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_426(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NumberSettingUtil.class, "calcInt_375", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NumberSettingUtil.class, "calcObject_400", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

