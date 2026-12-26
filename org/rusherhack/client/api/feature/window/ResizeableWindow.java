/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.CipherUtil8;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.PinnableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ResizeableWindow
extends PinnableWindow {
    public double maxHeight;
    public double maxWidth;
    private double doubleValue;
    public double minHeight;
    public double minWidth;
    public boolean resizing;
    private double doubleValue_1;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public void setMaxHeight(double d) {
        long l = longValue ^ 0x4C12031D6E1BL;
        this.maxHeight = d;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        long l = longValue ^ 0x2B46CBD52A45L;
        Setting[] settingArray = Window.getSettingArray_3();
        ResizeableWindow resizeableWindow = resizeableWindow2;
        ResizeableWindow resizeableWindow2 = object;
        object = resizeableWindow;
        boolean bl = super.deserialize((JsonElement)resizeableWindow2);
        if (settingArray == null) {
            if (bl) {
                resizeableWindow2 = resizeableWindow2.getAsJsonObject();
                long cfr_ignored_0 = 0x3610B830463E184L ^ l;
                Object object2 = object;
                long cfr_ignored_1 = 0x5FB05F7B55B6F5D9L ^ l;
                ((Window)object2).width = resizeableWindow2.get("width").getAsDouble();
                ((Window)object2).height = resizeableWindow2.get(CipherUtil8.calcString_1168("]x\\z]i")).getAsDouble();
                return 5 >> 2;
            }
            bl = false;
        }
        return bl;
    }

    public boolean isResizing() {
        long l = longValue ^ 0x183F18B7EFE9L;
        return this.resizing;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0xDDBDB2E44B0L;
        int n2 = n;
        ResizeableWindow resizeableWindow = this;
        resizeableWindow.resizing = 3 >> 2;
        super.mouseReleased(d, d2, n2);
    }

    public void setResizing(boolean bl, double d, double d2) {
        ResizeableWindow resizeableWindow;
        long l = longValue ^ 0x145053BC279L;
        boolean bl2 = bl;
        ResizeableWindow resizeableWindow2 = resizeableWindow = this;
        resizeableWindow.resizing = bl2;
        resizeableWindow2.doubleValue_1 = d;
        resizeableWindow2.doubleValue = d2;
    }

    public void setMaxWidth(double d) {
        long l = longValue ^ 0x380452ACBBDAL;
        this.maxWidth = d;
    }

    public void setMinHeight(double d) {
        long l = longValue ^ 0x39227316F824L;
        this.minHeight = d;
    }

    public void setMinWidth(double d) {
        long l = longValue ^ 0x44F192B2E442L;
        this.minWidth = d;
    }

    public ResizeableWindow(String object, double d, double d2) {
        long l = longValue ^ 0x63163DE8A70BL;
        ResizeableWindow resizeableWindow = object2;
        Object object2 = object;
        Object object3 = object = resizeableWindow;
        Object object4 = object;
        ((PinnableWindow)object)((String)object2, d, d2);
        ((ResizeableWindow)object).minWidth = 100.0;
        ((ResizeableWindow)object4).minHeight = 50.0;
        ((ResizeableWindow)object4).maxWidth = -1.0;
        ((ResizeableWindow)object3).maxHeight = -1.0;
        ((ResizeableWindow)object3).resizing = 2 & 5;
    }

    @Override
    public void mouseMoved(double d, double d2) {
        ResizeableWindow resizeableWindow;
        block13: {
            block14: {
                double d3;
                Setting[] settingArray;
                block19: {
                    block20: {
                        block17: {
                            double d4;
                            block18: {
                                block15: {
                                    double d5;
                                    block16: {
                                        long l = longValue ^ 0x7690388D6721L;
                                        settingArray = Window.getSettingArray_3();
                                        resizeableWindow = this;
                                        if (settingArray != null) break block13;
                                        if (!resizeableWindow.resizing) break block14;
                                        this.width = d - this.doubleValue_1;
                                        this.height = d2 - this.doubleValue;
                                        double d6 = this.minWidth - 0.0;
                                        d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                        if (settingArray != null) break block15;
                                        if (d3 <= 0) break block16;
                                        double d7 = this.width - this.minWidth;
                                        d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                        if (settingArray != null) break block15;
                                        if (d3 < 0) {
                                            this.width = this.minWidth;
                                        }
                                    }
                                    d3 = (d5 = this.minHeight - 0.0) == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                }
                                if (settingArray != null) break block17;
                                if (d3 <= 0) break block18;
                                double d8 = this.height - this.minHeight;
                                d3 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                if (settingArray != null) break block17;
                                if (d3 < 0) {
                                    this.height = this.minHeight;
                                }
                            }
                            d3 = (d4 = this.maxWidth - 0.0) == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        }
                        if (settingArray != null) break block19;
                        if (d3 <= 0) break block20;
                        double d9 = this.width - this.maxWidth;
                        d3 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                        if (settingArray != null) break block19;
                        if (d3 > 0) {
                            this.width = this.maxWidth;
                        }
                    }
                    resizeableWindow = this;
                    if (settingArray != null) break block13;
                    double d10 = resizeableWindow.maxHeight - 0.0;
                    d3 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                }
                if (d3 <= 0) break block14;
                resizeableWindow = this;
                if (settingArray != null) break block13;
                if (resizeableWindow.height > this.maxHeight) {
                    this.height = this.maxHeight;
                }
            }
            resizeableWindow = this;
        }
        super.mouseMoved(d, d2);
    }

    @Override
    public JsonElement serialize() {
        long l = longValue ^ 0x4B0D740EE12AL;
        ResizeableWindow resizeableWindow = resizeableWindow2;
        ResizeableWindow resizeableWindow2 = super.serialize().getAsJsonObject();
        long cfr_ignored_0 = 0x77261D4BE3DFA0AAL ^ l;
        ResizeableWindow resizeableWindow3 = resizeableWindow2;
        long cfr_ignored_1 = 0x313C0290D91077BEL ^ l;
        resizeableWindow3.addProperty("width", resizeableWindow.width);
        resizeableWindow3.addProperty(CipherUtil8.calcString_1168("]x\\z]i"), resizeableWindow.height);
        return resizeableWindow3;
    }

    public ResizeableWindow(String object, double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x4C9B7F124918L;
        ResizeableWindow resizeableWindow = object2;
        Object object2 = object;
        Object object3 = object = resizeableWindow;
        Object object4 = object;
        ((PinnableWindow)object)((String)object2, d, d2, d3, d4);
        ((ResizeableWindow)object).minWidth = 100.0;
        ((ResizeableWindow)object4).minHeight = 50.0;
        ((ResizeableWindow)object4).maxWidth = -1.0;
        ((ResizeableWindow)object3).maxHeight = -1.0;
        ((ResizeableWindow)object3).resizing = 2 & 5;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2 = n;
        ResizeableWindow resizeableWindow = this;
        return super.mouseClicked(d, d2, n2);
    }

    public static void setString(String string) {
        ResizeableWindow.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ResizeableWindow.longValue = VectorUtil.calcUtil3_2(5897450364122319906L, -243700710468325430L, MethodHandles.lookup().lookupClass()).calcLong_10(138786029689402L);
                var9 = ResizeableWindow.longValue ^ 126665735342474L;
                ResizeableWindow.listOfObject = new Object[36];
                ResizeableWindow.listOfString_2 = new String[36];
                ResizeableWindow.doVoid_93();
                ResizeableWindow.map = new HashMap<K, V>(13);
                ResizeableWindow.setString(null);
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
                var4_5 = "\u009f\u001eo\u00fe\u00fc{=w\u00a9\u00b4y\u0092\u000eR\u0001\u0084\u0010\u00b2R\u00a4N\u00a6\u00d5\r\u00c5C\u0006\u00d8Q;C\u0011\u00d3";
                var6_6 = "\u009f\u001eo\u00fe\u00fc{=w\u00a9\u00b4y\u0092\u000eR\u0001\u0084\u0010\u00b2R\u00a4N\u00a6\u00d5\r\u00c5C\u0006\u00d8Q;C\u0011\u00d3".length();
                var3_7 = 16;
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
                    var7_3[var5_4++] = ResizeableWindow.calcString_46(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "OFAg\u009c\u0098\u00b7\u00c8\u00a1\u001d\u0013\u00e2\u0081\u008f\u00f1\u001f\u0010\u0084\u0018+\n?\u00d3X\r\u0016\u00b1(\u0007\u0016|\u0096X";
                    var6_6 = "OFAg\u009c\u0098\u00b7\u00c8\u00a1\u001d\u0013\u00e2\u0081\u008f\u00f1\u001f\u0010\u0084\u0018+\n?\u00d3X\r\u0016\u00b1(\u0007\u0016|\u0096X".length();
                    var3_7 = 16;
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
                    var7_3[var5_4++] = ResizeableWindow.calcString_46(var8_9).intern();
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
        ResizeableWindow.listOfString = var7_3;
        ResizeableWindow.listOfString_1 = new String[4];
        ResizeableWindow.listOfString[0] = "z\u00b2\u00a7h\u00a9zL\u00d1";
        ResizeableWindow.listOfString[2] = "c\u00d0\u009bLK\r\u00be\u00c4";
        ResizeableWindow.listOfString[3] = "\u00caU\u00f4\u00b9\u00c4\u00fe\u00cbi";
        ResizeableWindow.listOfString_2[3] = "java/lang/Void";
        ResizeableWindow.listOfString_2[5] = "java/lang/Double";
        ResizeableWindow.listOfString_2[11] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_40(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_46(byte[] byArray) {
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

    private static String calcString_47(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3BD8;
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
            ResizeableWindow.listOfString_1[n2] = ResizeableWindow.calcString_46(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_109(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindow.calcString_47(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_112(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_99(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 19;
            case 2 -> 6;
            case 3 -> 8;
            case 4 -> 32;
            case 5 -> 35;
            case 6 -> 52;
            case 7 -> 61;
            case 8 -> 10;
            case 9 -> 33;
            case 10 -> 27;
            case 11 -> 30;
            case 12 -> 2;
            case 13 -> 14;
            case 14 -> 56;
            case 15 -> 9;
            case 16 -> 1;
            case 17 -> 44;
            case 18 -> 39;
            case 19 -> 38;
            case 20 -> 51;
            case 21 -> 63;
            case 22 -> 49;
            case 23 -> 23;
            case 24 -> 26;
            case 25 -> 29;
            case 26 -> 28;
            case 27 -> 60;
            case 28 -> 16;
            case 29 -> 31;
            case 30 -> 54;
            case 31 -> 48;
            case 32 -> 62;
            case 33 -> 13;
            case 34 -> 5;
            case 35 -> 36;
            case 36 -> 0;
            case 37 -> 12;
            case 38 -> 59;
            case 39 -> 37;
            case 40 -> 21;
            case 41 -> 25;
            case 42 -> 41;
            case 43 -> 22;
            case 44 -> 11;
            case 45 -> 42;
            case 46 -> 57;
            case 47 -> 15;
            case 48 -> 55;
            case 49 -> 46;
            case 50 -> 40;
            case 51 -> 7;
            case 52 -> 58;
            case 53 -> 4;
            case 54 -> 45;
            case 55 -> 17;
            case 56 -> 43;
            case 57 -> 18;
            case 58 -> 24;
            case 59 -> 53;
            case 60 -> 20;
            case 61 -> 34;
            case 62 -> 50;
            default -> 47;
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
        ResizeableWindow.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_93() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "j\u000b[4^\u0019f\u0003Z\u007f\u0017\u0011z\u000bX4s\u0005f\nyxS\u0013j\u0010";
        objectArray[1] = "{F\n\u0002\n%pI\u001bMw=cN\u0012\u0004";
        objectArray[2] = "tP5FQ\u0018\u007f_$\t1\u0001sS&U";
        objectArray[3] = Void.TYPE;
        ResizeableWindow.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "\u000e\u000f6q9}\u0005\u0000'>S~\u0011\f,u";
        objectArray[5] = Double.TYPE;
        ResizeableWindow.listOfString_2[5] = "java/lang/Double";
        objectArray[6] = "2v\u0014y\u0013\u0014.l\u0016%\t\u0000>o]4\r\b8j\u0007y\u0000\u00114*\u00152\u0000\u0015(v\u0016y\u0016\b3`\u001c O64j\u00178\u0016";
        objectArray[7] = "?nROu\u00063fS\u0004<\u000e/nQOX\u001a3oz\rw\u00049oK";
        objectArray[8] = "B\f~!6\\^\u0016|},HN\u00157l(@H\u0010m!-D]\u00127\u00ce";
        objectArray[9] = "\u0015uj\u0003K7\toh_Q#\u0019l#NU+\u001fiy\u0003\u03fd";
        objectArray[10] = "iF&\\H&u\\$\u0000R2e_o\u0011V:cZ5\\[#o\u001a'\u0017['sF$\\M:hP.\u0005\u0014\u0001cG(\b_2dX$%S=b[6";
        objectArray[11] = Boolean.TYPE;
        ResizeableWindow.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "G!\u001e/>}n\u0018\u00025<!t\f\u00126w0s\u001f\u0014s*6h\u0019\u00183>}O\b\u0005)0={V";
        objectArray[13] = "ZG\u0012|h\u007fZG\u0005 dp@\f\u0005>deG}Wg4";
        objectArray[14] = "8\u001c%1[k3\u00134~:e8\u00180$";
        objectArray[15] = "3\t\u001cvKE2\u0018\u000bj-\u02d1\u000fC\tt\u0012\u001c~\u001e\u0001w\u0012~";
        objectArray[16] = "\\\u00103VM\f\u000f\u0016j5K_]*+RZ^K\u000e 5YI\b\u001ci\\\u001f]\rrh[P\u000fMHmU\u001cK1H;\n\u001aXWB!\rE3";
        objectArray[17] = "`|W(\bu4h\f'ih3i\u0010{.xZ6\u0016(\u0019z+m\u0013}\u000b\u0016`|W(\bu4h\f'i";
        objectArray[18] = "\u0006t\u0019(00D>\u0012uZ#V9\"l\u0016+F/\u000fzZw@{\u001b{+,E.\t\u0017";
        objectArray[19] = "\u001a$8\u0000aw\u001b5/\u001c\u00073G2>\r\u0007w]`2\u0001v,X5 ";
        objectArray[20] = "\u0001pT_D7^r\u0002P61?3\u0002^\n9E~\u001fI\u000e[\u000ed\t\u000fT!Cy\u001e\u000b6";
        objectArray[21] = "\ne5o{$Ugc`\t-UqEnh'Tk\u00058rvD{tcw#V";
        objectArray[22] = "M9\u00031s%\u0012;U>\u0001\u0247spHcq%\u0002+M6c";
        objectArray[23] = "nW<:E\u000f1Uj57\u0018=_m?S\u0002\"H\fk\u0006\u0011oOp)L\u001a2%";
        objectArray[24] = "\u0016\u0019Lfh I\u001b\u001ai\u001a)A\u001b<g{#H\u0017|1arX\u0007\rjd'J";
        objectArray[25] = "DS_\u0002\u0004-\u0006\u0019T_n>\u0014\u001edF,*\u001e\u0004jW\f<\u0012\u001e-P\f3\u001a\r\u0012\u0003\njy";
        objectArray[26] = ":\u00012\u007fp\u001ce\u0003dp\u0002\ni\bcac\u0016ks=om\u000e?\u001aghp\u001c";
        objectArray[27] = "\u000f0>mO\r\\6g\u000eO_\u001eR't\u0019\\Z;a`\u001c2_c.1JN\u001d)%l ";
        objectArray[28] = "@bpN0P\u001f`&ABP\u0013k-X#U\u001aq2OB\u0001Ob\u007fH>C\u0005i\"\"}@\u0011n{K'G\f|@";
        objectArray[29] = "\u000fg`c;9Pe6lI0Xe\u000fn%)Q\u0015ktw%]d0q\"7";
        objectArray[30] = "%q/,?y{az G\u04eb\u0018q?v)%q7+sGfb3+w. v6E";
        objectArray[31] = "tU\u001c\\G,+WJS5%+AsQY<*'\u0017K\u000b0&VLN^\"";
        objectArray[32] = "I.v\"\u0018RH?a>~\t\u00185c/\u0002iN/2?\u0012\u0018\u0015*g-";
        objectArray[33] = "LBT3K/NBKft\u02ffrV\\n\u001a+\u001b\u0010Hkth\b\u0014Ho\u001d.\u001c\u0011&";
        objectArray[34] = "\u0000@g*&j_B1%T\u0570>I-\u007f:>W\u000f9zT<T\ro-26N\n0F";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "hocSOc7m5\\=\u027cV&(\u0001Mc'}-T_";
    }

    private static Class calcClass_93(long l, long l2) {
        Class<?> clazz = null;
        int n = ResizeableWindow.calcInt_99(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ResizeableWindow.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_279(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_280(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_281(long l, long l2) {
        int n = ResizeableWindow.calcInt_99(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindow.calcClass_93(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindow.calcClass_93(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindow.calcField_279(clazz3, string2, clazz2)) != null) {
                    ResizeableWindow.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindow.calcField_280(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindow.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindow.calcClass_93(1023890895226140L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_279(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_280(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_281(long l, long l2) {
        int n = ResizeableWindow.calcInt_99(l, l2);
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
                clazz3 = ResizeableWindow.calcClass_93(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindow.calcClass_93(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindow.calcMethod_279(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindow.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindow.calcClass_93(1023890895226140L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindow.calcMethod_280(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindow.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindow.calcClass_93(1023890895226140L, 0L);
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

    private static MethodHandle calcMethodHandle_93(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'X' || c == '\u00d8' || c == '\u00b5') {
                field = ResizeableWindow.calcField_281(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ResizeableWindow.calcMethod_281(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_110(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindow.calcMethodHandle_93(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_113(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindow.class, "calcObject_109", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindow.class, "calcObject_110", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

