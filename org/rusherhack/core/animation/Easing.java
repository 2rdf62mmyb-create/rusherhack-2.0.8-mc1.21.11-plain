/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.animation;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Easing
extends Enum<Easing>
implements Function<Double, Double> {
    private static final /* synthetic */ Easing[] CONST_4250;
    public static final /* enum */ Easing BEZIER_CURVE;
    public static final /* enum */ Easing SINE_PULSE;
    public static final /* enum */ Easing EASE_IN_OUT;
    private final Function<Double, Double> function;
    public static final /* enum */ Easing LINEAR;
    public static final /* enum */ Easing EASE_IN;
    public static final /* enum */ Easing EASE_OUT;
    private static final long longValue;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Easing[] values() {
        long l = longValue ^ 0x69E8396C1FB2L;
        return (Easing[])CONST_4250.clone();
    }

    private static /* synthetic */ Double lambda$static$3(Double d) {
        long l = longValue ^ 0x1C45AE3DD66BL;
        return -(Math.cos(Math.PI * d) - 1.0) / 2.0;
    }

    private static /* synthetic */ Easing[] getEasingArray() {
        long l = longValue ^ 0x155E3E873AD0L;
        Easing[] easingArray = new Easing[(int)longValue_1];
        easingArray[3 >> 2] = LINEAR;
        easingArray[4 ^ 5] = EASE_IN;
        easingArray[2] = EASE_OUT;
        easingArray[3] = EASE_IN_OUT;
        easingArray[4] = BEZIER_CURVE;
        easingArray[5] = SINE_PULSE;
        return easingArray;
    }

    public static Easing valueOf(String string) {
        long l = longValue ^ 0x76ADC04681E9L;
        return Enum.valueOf(Easing.class, string);
    }

    private Easing(Function<Double, Double> easing) {
        Easing easing2 = easing3;
        Easing easing3 = easing;
        easing = easing2;
        easing.function = easing3;
    }

    private static /* synthetic */ Double lambda$static$0(Double d) {
        return d;
    }

    private static /* synthetic */ Double lambda$static$5(Double d) {
        long l = longValue ^ 0x6EDD8D462C90L;
        return (Math.sin((d - 0.5) * Math.PI * 3.0) + 1.0) / 2.0;
    }

    private static /* synthetic */ Double lambda$static$2(Double d) {
        long l = longValue ^ 0x6E9F333A9C66L;
        return Math.sin(d * Math.PI / 2.0);
    }

    private static /* synthetic */ Double lambda$static$1(Double d) {
        long l = longValue ^ 0x4C2E96E727A7L;
        return 1.0 - Math.cos(d * Math.PI / 2.0);
    }

    @Override
    public Double apply(Double object) {
        long l = longValue ^ 0x6DE26CC3B4B2L;
        Easing easing = object2;
        Object object2 = object;
        object = easing;
        return ((Easing)object).function.apply((Double)object2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Easing.longValue = VectorUtil.calcUtil3_2(7956010649349902030L, 1886177315750089948L, MethodHandles.lookup().lookupClass()).calcLong_10(69079309931620L);
                    var14 = Easing.longValue ^ 97778381376426L;
                    Easing.listOfObject = new Object[32];
                    Easing.listOfString = new String[32];
                    Easing.doVoid_1140();
                    var6_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var7_2 = 1; var7_2 < 8; ++var7_2) {
                        v2 = v2;
                        v2[var7_2] = (byte)(var14 << var7_2 * 8 >>> 56);
                    }
                    var6_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var5_3 = new String[6];
                    var11_4 = 0;
                    var10_5 = "\u00a5K4\u00fc\u00b7%o\u00a7\b_\u0010\u0082p\u00a2\u0083h\u0000\u0010\u0019=xpL\u00a6\u00be\u0015\u00bcj\u0083\u00ffv\u009b\u0097\u00ba\u0010\u009c'\u0012[[\u0080F\u0006Qlc\\U\b\u00a0\u00b5";
                    var12_6 = "\u00a5K4\u00fc\u00b7%o\u00a7\b_\u0010\u0082p\u00a2\u0083h\u0000\u0010\u0019=xpL\u00a6\u00be\u0015\u00bcj\u0083\u00ffv\u009b\u0097\u00ba\u0010\u009c'\u0012[[\u0080F\u0006Qlc\\U\b\u00a0\u00b5".length();
                    var9_7 = 8;
                    var8_8 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v3 = ++var8_8;
                        v4 = var10_5.substring(v3, v3 + var9_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = Easing.calcString_1177(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        var10_5 = "\u00fb\u00d4F\\\u008a|N\u00e5\u009f\u00e8\u00dea.\u0089\u0019}\u0010<p\u00cc\u00f5\u00ae)\u00e7\u0097\u00f0/\u00e6m\u00b11\u009b\u00c0";
                        var12_6 = "\u00fb\u00d4F\\\u008a|N\u00e5\u009f\u00e8\u00dea.\u0089\u0019}\u0010<p\u00cc\u00f5\u00ae)\u00e7\u0097\u00f0/\u00e6m\u00b11\u009b\u00c0".length();
                        var9_7 = 16;
                        var8_8 = -1;
lbl36:
                        // 2 sources

                        while (true) {
                            v6 = ++var8_8;
                            v4 = var10_5.substring(v6, v6 + var9_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl41:
                    // 1 sources

                    while (true) {
                        var5_3[var11_4++] = Easing.calcString_1177(var13_9).intern();
                        if ((var8_8 += var9_7) < var12_6) {
                            var9_7 = var10_5.charAt(var8_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var6_1.doFinal(v4.getBytes("ISO-8859-1"));
                switch (v5) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl53:
                    // 1 sources

                    ** continue;
                }
            }
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -2321953201489981344L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        Easing.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        Easing.LINEAR = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$0(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.EASE_IN = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$1(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.EASE_OUT = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$2(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.EASE_IN_OUT = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$3(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.BEZIER_CURVE = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$4(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.SINE_PULSE = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$5(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.CONST_4250 = Easing.getEasingArray();
        Easing.listOfString[3] = "java/lang/Double";
    }

    private static /* synthetic */ Double lambda$static$4(Double d) {
        long l = longValue ^ 0x5B112615F5A4L;
        double d2 = -1.0 + Math.sqrt(-d.doubleValue() + 1.0);
        return d2 * d2;
    }

    private static String calcString_1177(byte[] byArray) {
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

    private static int calcInt_1429(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 33;
            case 2 -> 32;
            case 3 -> 3;
            case 4 -> 57;
            case 5 -> 6;
            case 6 -> 12;
            case 7 -> 0;
            case 8 -> 18;
            case 9 -> 11;
            case 10 -> 23;
            case 11 -> 52;
            case 12 -> 50;
            case 13 -> 20;
            case 14 -> 25;
            case 15 -> 54;
            case 16 -> 15;
            case 17 -> 19;
            case 18 -> 48;
            case 19 -> 13;
            case 20 -> 45;
            case 21 -> 39;
            case 22 -> 27;
            case 23 -> 30;
            case 24 -> 55;
            case 25 -> 17;
            case 26 -> 62;
            case 27 -> 24;
            case 28 -> 29;
            case 29 -> 31;
            case 30 -> 46;
            case 31 -> 49;
            case 32 -> 59;
            case 33 -> 4;
            case 34 -> 35;
            case 35 -> 1;
            case 36 -> 51;
            case 37 -> 36;
            case 38 -> 8;
            case 39 -> 9;
            case 40 -> 44;
            case 41 -> 43;
            case 42 -> 61;
            case 43 -> 41;
            case 44 -> 60;
            case 45 -> 2;
            case 46 -> 38;
            case 47 -> 34;
            case 48 -> 16;
            case 49 -> 10;
            case 50 -> 7;
            case 51 -> 56;
            case 52 -> 21;
            case 53 -> 53;
            case 54 -> 37;
            case 55 -> 47;
            case 56 -> 40;
            case 57 -> 58;
            case 58 -> 26;
            case 59 -> 14;
            case 60 -> 28;
            case 61 -> 42;
            case 62 -> 22;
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
        Easing.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1140() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\\:QX)\"F8\rB=2Es\u001cE.4\u0000<\u0011C10Z4\u0010Dr\u0014O.\u0016D;";
        objectArray[1] = "\u000e!R:6&\u0005.Cu\\%\u0011\"H>";
        objectArray[2] = "XXiP\f~SWx\u001fosFQ";
        objectArray[3] = Double.TYPE;
        Easing.listOfString[3] = "java/lang/Double";
        objectArray[4] = "y\u0003RY+\u000er\fC\u0016@\ff\u000f";
        objectArray[5] = "\u000ek/K:V\u0005d>\u0004WV\u0005y*";
        objectArray[6] = "\n^6!?[\u0001Q'nBC\u0012V.'";
        objectArray[7] = "\fnb_Na\u0010t`\u0003Tu\u0000w+\u0012P}\u0006rq_Uy\u0013p+\u03d8";
        objectArray[8] = ",VL*<'\u0005oP0>{\u001f{@3uj\u0018hFv:g\u001ewB,2f\u00194f9(`\u0019}\u0018";
        objectArray[9] = "\u0006.\\I\u001f\f\u001a4^\u0015\u0005\u0018\n7\u0015\u0004\u0001\u0010\f2OI\f\t\u0000rI\u0002\u0003\u001d\f.\u0015#\u001f\u0018\u001e\u0011T\u0003\b";
        objectArray[10] = "\u000fwc\u0012\bX&N\u007f\b\n\u0004<Zo\u000bA\u0015;IiN\u000e\u0018=Vm\u0014\u0006\u0019:\u0015I\u0001\u001c\u001f:\\7";
        objectArray[11] = ".XHT\u000b|0PR\u001bC|*ZJ\\Jgj\u007fK[F}-VP";
        objectArray[12] = "q\u001b\f\u00162\u0006z\u0014\u001dYS\bq\u001f\u0019\u0003";
        objectArray[13] = "1]>cAXbX>S\u0018E'\u0004)SH\u0002;\u0012(\"H\r'\u001dXjNY-\u0010)jAE\"`";
        objectArray[14] = "A\u0006\u0018\u0010ys\u0012\u0003\u0018 \u0004_tv)a\u000fAhf\" '+I\u000bNEt.I";
        objectArray[15] = "gn\u000b\u0017A\u000b=q\u001b\u0012&N?rjM\u0017Dd+\u0012\u0007B\td\u0014PFW\u000fal\u001a\u0013\u001a\u000f^";
        objectArray[16] = ")'\u0014\u000fwp)(\b\u0000\u0007\u007fy|\r\u0010@o\u0010\"A\f=>hh\u0014A=\u0001)'\u0014\u000fwp)(\b\u0000\u0007";
        objectArray[17] = "`[9\u0005x\u0002 R7O\u0011\r(\u0012!E\u0011T\"\u0012{Tc\u001e \u0005*4!\u0016(T%Fk\u0014?\u0005E";
        objectArray[18] = "\u0007\u0013zsD*T\u0016zC/\u000e/cK\u001b)\u000b2c\u001c-I)Y\u001ey~L)";
        objectArray[19] = "Y\u0010\u001eWA4\n\u0015\u001eg;\u001cel5=&\u001ajw&*q?\nKHW\u0014l\u000fK";
        objectArray[20] = "^\u000e:^mz\r\u000b:n\u0010Vk~\u000b/\u001b\u001f^\u000e:^mz\r\u000b:";
        objectArray[21] = ">eAj&pm`AZRT\u0016\u0015n\u0000\u0016{m>\u0017js(h>";
        objectArray[22] = "\u0014Wo!0:J@l1[\b(\u001bdab7N\u001b326U\u0014L2e93\u0014\u001ba1[";
        objectArray[23] = "UA{=\u001aL\u0006D{\r\u0237)\u0004\u0019,h\u0014\u0012\u000b\u001bpr";
        objectArray[24] = "\u0011\u0010\u001ecM{K\u000f\u000ef*.O\u0011\u007f9\u001b4\u0012U\u0007sNy\u0012jE2[\u007f\u0017\u0012\u000fg\u0016\u007f(";
        objectArray[25] = "U_\u0017\u001cDj\u0006Z\u0017,\u04a4\u000f\u000bS\r\u001d\u001diKZ\u0003W";
        objectArray[26] = "O\u000f' `M\u0015\u00107%\u0007\b\u000f\u000f:@=B\u0007Oy8w\u0017JOFz6\u0002LJ>0cOLu";
        objectArray[27] = "\u0007\f\t\u000fX\u000e\u0007\u0003\u0015\u0000(\u0013YN\u0007\u0019E!WW\u0010\u0010(E\u000fBWBP\u000fZ\u000fW}";
        objectArray[28] = "j!/Lf=0\")\t\u000b\u007f9>h[LoPagZs<2g.\bb\u0001l1(\u000figlf{[\u000b;+`o[7a(f*6";
        objectArray[29] = "\u0016\tc\n0\\E\fc:Mp#yR}]exZ8\\0\t\u001d\t=\\";
        objectArray[30] = "\u001f\u0011y[p\u0015L\u0014yk\u0459pNI.\u000e~KAKr\u0014@";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "B;\u0013\u000bg#\u0010a\r\r\\1|m\u001bSe\u007f\u001amL\u00001\u001d@:MW>{@m\u001e\u0003\\";
    }

    private static Class calcClass_1021(long l, long l2) {
        Class<?> clazz = null;
        int n = Easing.calcInt_1429(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Easing.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3063(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3064(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3065(long l, long l2) {
        int n = Easing.calcInt_1429(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Easing.calcClass_1021(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Easing.calcClass_1021(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Easing.calcField_3063(clazz3, string2, clazz2)) != null) {
                    Easing.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Easing.calcField_3064(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Easing.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Easing.calcClass_1021(913191752919328L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3063(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3064(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3065(long l, long l2) {
        int n = Easing.calcInt_1429(l, l2);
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
                clazz3 = Easing.calcClass_1021(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Easing.calcClass_1021(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Easing.calcMethod_3063(clazz, string, clazz2, n2, classArray2)) != null) {
                        Easing.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Easing.calcClass_1021(913191752919328L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Easing.calcMethod_3064(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Easing.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Easing.calcClass_1021(913191752919328L, 0L);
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

    private static MethodHandle calcMethodHandle_1021(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d0' || c == '\u00c7' || c == '\u00aa' || c == '\u00cb') {
                field = Easing.calcField_3065(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Easing.calcMethod_3065(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'V' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1435(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Easing.calcMethodHandle_1021(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1640(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Easing.class, "calcObject_1435", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

