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
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.DynamicTextureUtil;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class MapItemUtil
extends VoidUtil8 {
    public final /* synthetic */ ExtraTooltips extraTooltips;
    private static final long longValue = VectorUtil.calcUtil3_2(522539232675716520L, -228758090668429531L, MethodHandles.lookup().lookupClass()).calcLong_10(5579883655146L);
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public MapItemUtil(ExtraTooltips object) {
        MapItemUtil mapItemUtil = object2;
        Object object2 = object;
        object = mapItemUtil;
        ((MapItemUtil)object).extraTooltips = object2;
        ((VoidUtil8)object)(arg_0 -> MapItemUtil.lambda$new$0((ExtraTooltips)object2, arg_0));
    }

    @Override
    public float method() {
        long l = longValue ^ 0x5AC1192F927BL;
        MapItemUtil mapItemUtil = this;
        ExtraTooltips extraTooltips = mapItemUtil.extraTooltips;
        return ((Float)extraTooltips.numberSetting.getValue()).floatValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ boolean lambda$new$0(ExtraTooltips extraTooltips, ItemStack object) {
        ExtraTooltips extraTooltips2;
        long l = longValue ^ 0x7CF05E65F325L;
        int n = VoidUtil8.getInt_78();
        ExtraTooltips extraTooltips3 = extraTooltips;
        extraTooltips = object;
        ExtraTooltips extraTooltips4 = extraTooltips2 = extraTooltips3;
        int n2 = ((Boolean)extraTooltips4.booleanSetting_4.getValue()).booleanValue();
        if (n != 0) return n2 != 0;
        if (n2 == 0) return 0 != 0;
        ExtraTooltips extraTooltips5 = extraTooltips2;
        float f = ((Float)extraTooltips5.numberSetting.getValue()).floatValue() - 0.0f;
        n2 = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
        if (n != 0) return n2 != 0;
        if (n2 <= 0) return 0 != 0;
        ExtraTooltips extraTooltips6 = extraTooltips;
        n2 = ((ItemStack)extraTooltips6).method_7909() instanceof MapItem;
        if (n != 0) return n2 != 0;
        if (n2 == 0) return 0 != 0;
        return 5 >> 2;
    }

    public int method_32661(Font object) {
        long l = longValue ^ 0x418E4A651D59L;
        MapItemUtil mapItemUtil = mapItemUtil2;
        MapItemUtil mapItemUtil2 = object;
        object = mapItemUtil;
        return (int)(128.0f * ((MapItemUtil)object).method()) + (2 ^ 3);
    }

    public int method_32664(Font object) {
        long l = longValue ^ 0x2965B207E21DL;
        MapItemUtil mapItemUtil = mapItemUtil2;
        MapItemUtil mapItemUtil2 = object;
        object = mapItemUtil;
        return (int)(128.0f * ((MapItemUtil)object).method());
    }

    @Override
    public void method(GuiGraphics class_3322, Matrix3x2fStack object, double d, double d2, double d3, double d4) {
        block6: {
            DynamicTextureUtil dynamicTextureUtil;
            block5: {
                Object object2;
                long l = longValue ^ 0x5E8FA575832DL;
                int n = VoidUtil8.getInt_79();
                MapItemUtil mapItemUtil = mapItemUtil2;
                MapItemUtil mapItemUtil2 = object;
                Object object3 = object = mapItemUtil;
                Object object4 = object2 = ((VoidUtil8)object3).getclass_1799();
                if (n != 0) {
                    ItemStack class_17992 = object4;
                    DataComponentType class_93312 = DataComponents.CUSTOM_NAME;
                    if (((DataComponentHolder)class_17992).method_57826(class_93312)) {
                        Object object5 = object;
                        ExtraTooltips extraTooltips = ((MapItemUtil)object5).extraTooltips;
                        Object object6 = object2;
                        Object object7 = object;
                        extraTooltips.hashMap.putIfAbsent(object6.method_7964().getString(), new DynamicTextureUtil(((MapItemUtil)object7).extraTooltips, (ItemStack)object2));
                    }
                    Object object8 = object;
                    ExtraTooltips extraTooltips = ((MapItemUtil)object8).extraTooltips;
                    Object object9 = object2;
                    Object object10 = object;
                    object4 = extraTooltips.hashMap.getOrDefault(object9.method_7964().getString(), new DynamicTextureUtil(((MapItemUtil)object10).extraTooltips, (ItemStack)object2));
                }
                object2 = (DynamicTextureUtil)object4;
                dynamicTextureUtil = object2;
                float f = ((MapItemUtil)object).method();
                long cfr_ignored_0 = 0x1251C10C44268ECCL ^ l;
                mapItemUtil2.pushMatrix();
                mapItemUtil2.translate((float)d, (float)d2);
                float f2 = f;
                mapItemUtil2.scale(f2, f2);
                long cfr_ignored_1 = 0x6E1F3CF141D01F13L ^ l;
                long cfr_ignored_2 = 0x6E1F3CF141D01F13L ^ l;
                class_3322.method_25290(RenderPipelines.GUI_TEXTURED, ExtraTooltips.CONST_3643, 3 & 4, 5 >> 3, 0.0f, 0.0f, 128, 128, 128, 128);
                mapItemUtil2.translate(6.5f, 6.5f);
                mapItemUtil2.scale(0.9f, 0.9f);
                if (n == 0) break block5;
                if (dynamicTextureUtil == null) break block6;
                dynamicTextureUtil = object2;
            }
            dynamicTextureUtil.doclass_332_4(class_3322, 0.0, 0.0);
        }
        mapItemUtil2.popMatrix();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[56];
        listOfString = new String[56];
        MapItemUtil.doVoid_374();
        map = new HashMap(13);
        long l = longValue ^ 0x7E6220E62EFL;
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
        String string = "g\u009aJ\u00c6\u00daa\u00b0Ku\t\u00b8Y\u00ba\u0017ql";
        int n2 = "g\u009aJ\u00c6\u00daa\u00b0Ku\t\u00b8Y\u00ba\u0017ql".length();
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
        MapItemUtil.listOfString[6] = "java/lang/Float";
        MapItemUtil.listOfString[8] = "java/lang/Integer";
        MapItemUtil.listOfString[11] = "java/lang/Boolean";
        MapItemUtil.listOfString[25] = "java/lang/Void";
        MapItemUtil.listOfString[27] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_172(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_391(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A87;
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
            MapItemUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_392(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = MapItemUtil.calcInt_391(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_440(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_393(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 1;
            case 2 -> 21;
            case 3 -> 29;
            case 4 -> 15;
            case 5 -> 32;
            case 6 -> 11;
            case 7 -> 44;
            case 8 -> 61;
            case 9 -> 17;
            case 10 -> 28;
            case 11 -> 5;
            case 12 -> 42;
            case 13 -> 25;
            case 14 -> 13;
            case 15 -> 18;
            case 16 -> 52;
            case 17 -> 46;
            case 18 -> 62;
            case 19 -> 6;
            case 20 -> 2;
            case 21 -> 0;
            case 22 -> 14;
            case 23 -> 26;
            case 24 -> 53;
            case 25 -> 39;
            case 26 -> 50;
            case 27 -> 33;
            case 28 -> 16;
            case 29 -> 49;
            case 30 -> 38;
            case 31 -> 41;
            case 32 -> 23;
            case 33 -> 8;
            case 34 -> 55;
            case 35 -> 47;
            case 36 -> 9;
            case 37 -> 30;
            case 38 -> 40;
            case 39 -> 59;
            case 40 -> 37;
            case 41 -> 36;
            case 42 -> 22;
            case 43 -> 24;
            case 44 -> 12;
            case 45 -> 54;
            case 46 -> 57;
            case 47 -> 34;
            case 48 -> 63;
            case 49 -> 19;
            case 50 -> 35;
            case 51 -> 10;
            case 52 -> 3;
            case 53 -> 51;
            case 54 -> 45;
            case 55 -> 4;
            case 56 -> 27;
            case 57 -> 7;
            case 58 -> 31;
            case 59 -> 60;
            case 60 -> 20;
            case 61 -> 48;
            case 62 -> 43;
            default -> 58;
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
        MapItemUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_374() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "v7\u0003\u0016y\u000ej-\u0001Jc\u001az.J[g\u0012|+\u0010\u0016b\u0016i)J\u04d5";
        objectArray[1] = "j'U\"u#v=W~o7f>\u001coh$`{Ais\"l;U\"I#h7W~T3q![b`";
        objectArray[2] = "T`_h\fTHz]4\u0016@Xy\u0016%\u0011S^<K#\nUR|_h-DOfQ(\u0019";
        objectArray[3] = "\fG.WF\u001a\u0007H?\u0018'\u0014\fC;B";
        objectArray[4] = "HpU;eFTjWg\u007fRDi\u001cv{ZBlF;~^Wn\u001c\u00c1";
        objectArray[5] = "\bof4K\t\u0003`w{#\t\rod";
        objectArray[6] = Float.TYPE;
        MapItemUtil.listOfString[6] = "java/lang/Float";
        objectArray[7] = "\u0001\f{_t4\u001d\u0016y\u0003n \r\u00152\u0012j(\u000b\u0010h_o,\u001e\u00122\u030d";
        objectArray[8] = Integer.TYPE;
        MapItemUtil.listOfString[8] = "java/lang/Integer";
        objectArray[9] = "HNz@HPHNm\u001cD_R\u0005m\u0002DJUt?[\u0014";
        objectArray[10] = "N\u001f\u0006.\u001fWE\u0010\u0017asTK\u0012\u0015._";
        objectArray[11] = Boolean.TYPE;
        MapItemUtil.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = "\u0001^+#f?\u001dD)\u007f|+\rGbn{8\u000b\u0002?h`>\u0007B+#V%\u0001@)lz\u0019\u000bX8dz-";
        objectArray[13] = "x=X\u0004tTx=OXx[bvOFxNe\u0007\u001d\u001d \u0004";
        objectArray[14] = "\u0005uAHy\u0013\u0005uV\u0014u\u001c\u001f>V\nu\t\u0018O\u0004Q-H";
        objectArray[15] = "=ex\u0011&\u001b#mb^@\u000f$lC\u0011x";
        objectArray[16] = "[\ne<l=[\nr``2AAr~`'F0(!2e";
        objectArray[17] = "\u000ex\u00114\u0016b\ffXW\u001dy\u0013c\u000e)\u0004?\u0007Y\u0002{\u001ff";
        objectArray[18] = "Wn@\u001d1YWnWA=VM%W_=CJT\u0005\u0003k\t\u0000";
        objectArray[19] = "\u001d\fy1.\u0018\u0014\u0002zxm\u0015\u0012\u0002nzp\u0013P\u0013}o&\u001b\u0017\rq1\u0011\u0012\u0010\u0007qm\u0013\u001e\u000e\u0006xv-\u0012";
        objectArray[20] = "}\"i4\u0010\u0002}\"~h\u001c\rgi~v\u001c\u0018`\u0018$)N_";
        objectArray[21] = "\u0002<\u0013~\u0000T\u0002<\u0004\"\f[\u0018w\u0004<\fN\u001f\u0006Ue[\f";
        objectArray[22] = "%N6?*2%N!c&=?\u0005!}&(8tp(qk";
        objectArray[23] = "{Y\u0014\u007fMyyG]\u001cFbfB\u000bb_$r";
        objectArray[24] = "|O\t*\u0005:|O\u001ev\t5f\u0004\u001eh\t auN7Z";
        objectArray[25] = Void.TYPE;
        MapItemUtil.listOfString[25] = "java/lang/Void";
        objectArray[26] = "\u0007\u001a\u0014s0r\u001b\u0000\u0016/*f\u000b\u0003]>.n\r\u0006\u0007s+j\u0018\u0004]\u01a7";
        objectArray[27] = Double.TYPE;
        MapItemUtil.listOfString[27] = "java/lang/Double";
        objectArray[28] = "<BYMfw7MH\u0002\u001bo$JAK";
        objectArray[29] = "B\u0003 I0UQ\u0005gKJAF\u0006YX\u0006CE\u0013cF6.\u0011\u0014'O!OY\n\u007fSJ\u0014ECsI+\\[\u001bo\"p@\u0012\u0017uC8^J\u000b\u001e";
        objectArray[30] = ",\u0003\u001cX\u001b\u0015vP\bG~\u0403\u0017\u0002\u0013\u0015\u000e\u000f,\u0000\u000eDCd";
        objectArray[31] = "\u0012la\u0000V?G4xM)+\u001e.]\u001bU)\u0018&\u0018\u0019\u0013*\u000b)tLK3FV";
        objectArray[32] = "{\u0014>?\u007fJu\u0010v_\u01747a\u0013|!h\u000bk\u000b\u007f";
        objectArray[33] = "k9{3601\"3>\f9?:\u001c'h+?Fx 5;9'0>m'R";
        objectArray[34] = "$9o:/\u0007}+g)Q\u01ec\u0019my#;R~(9<5<";
        objectArray[35] = ":GC:\u0010X4C\u000bZ\u04fd%6E\u000ek\u0013Y=N\n:";
        objectArray[36] = "@9_\u0019)x\u0012n[FR)\u00181BE;%!?BU?CO?\\\u0013n=\u0002._BR";
        objectArray[37] = "\u001d\u001a\u000e\"H)D\b\u000616\u03bf B\u00020\rqCK\u001f.W\u0012";
        objectArray[38] = "\u0015M;>5\u0017\nBzwUH\u0017Oab9z@\u000e;4m-\u0016^k`7IJJ~lUC\u001aN0c)H\u0011Ja\u0005hP\u001fYob-\u0010\u0000W\u00018(H\u0010]f}hW\u001e3=eh]\u0011\b?x9\u0010z\u000fa8%FA\r|ih-GNdo;J\u0002\u000e{aU\u0010\u0007Vkk2UGIe\u0005hP\u001fYob-\u0010\u0000W\u00018(H\u0010]f}hW\u001e3ax:CB\u000b`<0Kz";
        objectArray[39] = "M\u001e3\u0012*7C\u001a{r\u01b3J\u001f\u001ej\u0015t Q\u0019l\u001b";
        objectArray[40] = "/O,\"op<Ik \u0015s;JS'\\a=[t5\u00151(\u000f\u007f\"ty6WcI/e\u007f[y(g{'G\u0012s{2+]s;ej76";
        objectArray[41] = "\tZ\u0013\fFn\u0000G\rV%hUA\u001dPIZ\u0007\fE\u0006%<IF\u0000IC1CCC7";
        objectArray[42] = "L\t?(+YB\rwH\u043d$G\u00121#4_T\u0014v!";
        objectArray[43] = "WDcU4>^Y}\u000fW8\u000b_m\t;\n[\u001c=Ti]\fC\u007f\u0005j4\u0005X1\nWm\u000fY6R) \u001eZgn";
        objectArray[44] = "Y-nx3\u0001\u0000?fkM\u04f7dyxa'T\u0003<8~):";
        objectArray[45] = "\u0018:*b\u001a_Bi>}\u007f\u010e#e'\"\u001fK^k#j";
        objectArray[46] = "r9-DCNv$qRsBx3qZ$\u0011'n%\rs@t4pT\u0017\u001c`!|";
        objectArray[47] = "\u001d6Uev\b\u001b6P4\u000f\u001a\u0010*QhXH@y\u000e=\u000f\u001e\u00115^9f\u0017\n{Q";
        objectArray[48] = "K/5O\u0007OB2+\u0015dI\u00174;\u0013\b{EyeHdA\u00074j\u0006\u000b\u0015\u0002,9t";
        objectArray[49] = ":c%W!G`01HD_\u0001`)\u0019;[o5;L\u007f6?=tX)Xj/!\u001cD";
        objectArray[50] = "\f -kWrYx4&(e\fs0t(\"\u0007'$r\u0013 \u001avi\u0019\u0014~Zj?\"\u0016c\u000b'Tv\u0017c\u0019u?yGz\t\u001a";
        objectArray[51] = "yr\rQ\fb,*\u0014\u001csrh!\u0012X\u0017gn%t\u001f\u00133b#O\u001d\u000eb/HHCN~ysJ^\u001f3\u0012'K^\ray(\u001bG\u001d\u000e";
        objectArray[52] = "\r~O%\u0011<\r&Y<n\u022eltK}U-VkD<\u001cM\u000evY&\u0003}RxG6n/\u0001wT*^s\u000fiDG\u000e0\u0003u\r\u007f\u000ft\t}5";
        objectArray[53] = "\u0002T\u001ahX/S\f\\zf|Z\u000b\u000fz8{Z\u0011\u000b\u0006Zr\u0003\u001c\r=XoRQf";
        objectArray[54] = "I\u0013\u000froz\u001cK\u0016?\u0010n_R\u0016EyjXH\u0006\u0000{,[[\tl.tB\u0016v";
        Object[] objectArray2 = objectArray;
        objectArray[55] = "\u0010C`\u0004!YDFxWSY\u0010BGI)W\u001bQ\u001cW3\u000f\u001eN'\u00045\b\u001e>";
    }

    private static Class calcClass_331(long l, long l2) {
        Class<?> clazz = null;
        int n = MapItemUtil.calcInt_393(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MapItemUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_993(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_994(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_995(long l, long l2) {
        int n = MapItemUtil.calcInt_393(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MapItemUtil.calcClass_331(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MapItemUtil.calcClass_331(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MapItemUtil.calcField_993(clazz3, string2, clazz2)) != null) {
                    MapItemUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MapItemUtil.calcField_994(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MapItemUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MapItemUtil.calcClass_331(245546158569082L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_993(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_994(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_995(long l, long l2) {
        int n = MapItemUtil.calcInt_393(l, l2);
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
                clazz3 = MapItemUtil.calcClass_331(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MapItemUtil.calcClass_331(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MapItemUtil.calcMethod_993(clazz, string, clazz2, n2, classArray2)) != null) {
                        MapItemUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MapItemUtil.calcClass_331(245546158569082L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MapItemUtil.calcMethod_994(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MapItemUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MapItemUtil.calcClass_331(245546158569082L, 0L);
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

    private static MethodHandle calcMethodHandle_331(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == 'k' || c == '\u00e1' || c == '\u00ba') {
                field = MapItemUtil.calcField_995(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MapItemUtil.calcMethod_995(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_412(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MapItemUtil.calcMethodHandle_331(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_441(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MapItemUtil.class, "calcInt_392", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(MapItemUtil.class, "calcObject_412", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

