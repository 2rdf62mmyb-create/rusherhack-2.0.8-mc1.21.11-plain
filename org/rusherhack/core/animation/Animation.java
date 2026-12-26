/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.animation;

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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Animation {
    private boolean boolValue;
    private boolean boolValue_1;
    private long longValue;
    private double doubleValue;
    private boolean boolValue_2;
    private long longValue_1;
    private long longValue_2;
    private Easing easing;
    private static String[] listOfString;
    private static final long longValue_3;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    public Animation restart() {
        long l = longValue_3 ^ 0x7C8091484A60L;
        this.longValue_2 = System.nanoTime();
        this.longValue_1 = 0L;
        return this;
    }

    public Animation play() {
        long l = longValue_3 ^ 0x3A6CA5EAF9C0L;
        this.boolValue_2 = 5 >> 2;
        this.longValue_2 = System.nanoTime();
        return this;
    }

    public Animation setDirection(boolean bl) {
        long l = longValue_3 ^ 0x3DBBE5E639B7L;
        boolean bl2 = bl;
        Animation animation = this;
        animation.boolValue_1 = bl2;
        return animation;
    }

    public boolean isReversed() {
        long l = longValue_3 ^ 0x4891D8F8BDEAL;
        return this.boolValue_1;
    }

    /*
     * Unable to fully structure code
     */
    public double get() {
        block4: {
            block5: {
                block6: {
                    block7: {
                        var1_1 = Animation.longValue_3 ^ 95116473570762L;
                        var3_2 = Animation.getStringArray_23();
                        v0 = this;
                        if (var3_2 == null) break block4;
                        if (!v0.boolValue_2) break block5;
                        var4_3 = System.nanoTime() - this.longValue_2;
                        v1 = this.boolValue_1;
                        if (var3_2 != null) {
                            if (v1 != 0) {
                                907503821708338592L ^ var1_1;
                                var4_3 *= -1L;
                            }
                            v2 = this;
                            v2.longValue_1 += var4_3;
                            cfr_temp_0 = v2.longValue_1 - this.longValue;
                            v1 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                        }
                        if (var3_2 == null) break block6;
                        if (v1 >= 0) break block7;
                        cfr_temp_1 = this.longValue_1 - 0L;
                        v1 = cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1);
                        if (var3_2 == null) break block6;
                        if (v1 > 0) ** GOTO lbl38
                    }
                    v3 = this;
                    if (var3_2 == null) ** GOTO lbl34
                    v1 = (int)v3.boolValue;
                }
                if (v1 != 0) {
                    v4 = this;
                    this.longValue_1 = 0L;
                } else {
                    v3 = this;
lbl34:
                    // 2 sources

                    this.longValue_1 = MathUtils.clamp(this.longValue_1, 0L, this.longValue);
                    v3.boolValue_2 = 3 & 4;
lbl38:
                    // 2 sources

                    v4 = this;
                }
                var4_4 = (double)v4.longValue_1 / (double)this.longValue;
                this.doubleValue = this.easing.apply(var4_4);
                this.longValue_2 = System.nanoTime();
            }
            v0 = this;
        }
        return v0.doubleValue;
    }

    public Animation setDuration(long l) {
        long l2 = longValue_3 ^ 0x1D9A711A8507L;
        long cfr_ignored_0 = 0x7B72B077AAD9936DL ^ l2;
        this.longValue = l * 1000000L;
        return this;
    }

    public boolean isPlaying() {
        long l = longValue_3 ^ 0x68549CFA3356L;
        return this.boolValue_2;
    }

    public Animation() {
        block0: {
            long l = longValue_3 ^ 0x579B350D39D6L;
            String[] stringArray = Animation.getStringArray_23();
            Animation animation = this;
            Animation animation2 = this;
            Animation animation3 = this;
            this.easing = Easing.LINEAR;
            this.boolValue_2 = 5 >> 3;
            animation3.boolValue_1 = this.boolValue_2;
            animation3.boolValue = 3 >> 2;
            animation2.longValue = 0L;
            animation2.longValue_2 = 0L;
            animation.longValue_1 = 0L;
            animation.doubleValue = 0.0;
            String[] stringArray2 = stringArray;
            if (Setting.isEnabled_2550()) break block0;
            Animation.setStringArray_24(new String[3]);
        }
    }

    public Animation setLoop(boolean bl) {
        long l = longValue_3 ^ 0x41B576649FA6L;
        boolean bl2 = bl;
        Animation animation = this;
        animation.boolValue = bl2;
        return animation;
    }

    public Animation(Easing object, long l) {
        long l2 = longValue_3 ^ 0x106D84DF482FL;
        Animation animation = object2;
        Object object2 = object;
        Object object3 = object = animation;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        object();
        ((Animation)object).easing = Easing.LINEAR;
        ((Animation)object).boolValue_2 = 3 ^ 3;
        ((Animation)object6).boolValue_1 = ((Animation)object).boolValue_2;
        ((Animation)object6).boolValue = 3 >> 2;
        ((Animation)object5).longValue = 0L;
        ((Animation)object5).longValue_2 = 0L;
        ((Animation)object4).longValue_1 = 0L;
        ((Animation)object4).doubleValue = 0.0;
        ((Animation)object3).easing = object2;
        long cfr_ignored_0 = 0x6332E1C6C46BBC47L ^ l2;
        ((Animation)object3).longValue = l * 1000000L;
        String[] stringArray = Animation.getStringArray_23();
        if (stringArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    public Animation setTween(Easing object) {
        long l = longValue_3 ^ 0x7A675C2ACB39L;
        Animation animation = object2;
        Object object2 = object;
        object = animation;
        ((Animation)object).easing = object2;
        return object;
    }

    public Animation reverse() {
        long l = longValue_3 ^ 0x5C89CE6767A3L;
        String[] stringArray = Animation.getStringArray_23();
        int n = this.boolValue_1;
        if (stringArray != null) {
            n = n == 0 ? 4 ^ 5 : 0;
        }
        this.boolValue_1 = n;
        return this;
    }

    public static String calcString_1176(String string) {
        long l = longValue_3 ^ 0x2016DE463D9AL;
        String string2 = string;
        int n = 3 & 5;
        int n2 = string2.length();
        int n3 = n2 - (3 >> 1);
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ n << n;
        int cfr_ignored_0 = 2 << 3;
        int n5 = n3;
        int n6 = 3 << 3 ^ 5;
        while (n5 >= 0) {
            int n7 = n3--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n6);
            if (n3 < 0) break;
            int n8 = n3--;
            cArray[n8] = (char)(string2.charAt(n8) ^ n4);
            n5 = n3;
        }
        return new String(cArray);
    }

    public static void setStringArray_24(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_23() {
        return listOfString;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue_3 = VectorUtil.calcUtil3_2(-212262503676934660L, -7884673224491379004L, MethodHandles.lookup().lookupClass()).calcLong_10(260482760625866L);
        long l = longValue_3 ^ 0x53045F79921AL;
        listOfObject = new Object[39];
        listOfString_1 = new String[39];
        Animation.doVoid_1139();
        map = new HashMap(13);
        Animation.setStringArray_24(new String[3]);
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
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u00a8~\u00c7\u00c7\u0000\u00e4\u00a5E<\u00dc\b\u0092\u00ccI!\u00cf\"\u00b0gi\u008d\u00f9\u00c6\u0084";
        int n2 = "\u00a8~\u00c7\u00c7\u0000\u00e4\u00a5E<\u00dc\b\u0092\u00ccI!\u00cf\"\u00b0gi\u008d\u00f9\u00c6\u0084".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfLong_1 = new Long[3];
        Animation.listOfString_1[1] = "java/lang/Long";
        Animation.listOfString_1[3] = "java/lang/Boolean";
        Animation.listOfString_1[5] = "java/lang/Double";
        Animation.listOfString_1[9] = "java/lang/Void";
        Animation.listOfString_1[12] = "java/lang/Integer";
        Animation.listOfString_1[13] = "java/lang/Character";
    }

    private static IdentifierException calcclass_151_544(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static long calcLong_48(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x367;
        if (listOfLong_1[n2] == null) {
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            Animation.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_49(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Animation.calcLong_48(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_1638(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1428(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 52;
            case 2 -> 45;
            case 3 -> 25;
            case 4 -> 56;
            case 5 -> 34;
            case 6 -> 43;
            case 7 -> 26;
            case 8 -> 39;
            case 9 -> 17;
            case 10 -> 46;
            case 11 -> 16;
            case 12 -> 4;
            case 13 -> 40;
            case 14 -> 32;
            case 15 -> 0;
            case 16 -> 36;
            case 17 -> 49;
            case 18 -> 31;
            case 19 -> 63;
            case 20 -> 12;
            case 21 -> 8;
            case 22 -> 48;
            case 23 -> 54;
            case 24 -> 50;
            case 25 -> 41;
            case 26 -> 23;
            case 27 -> 61;
            case 28 -> 14;
            case 29 -> 15;
            case 30 -> 30;
            case 31 -> 38;
            case 32 -> 7;
            case 33 -> 37;
            case 34 -> 10;
            case 35 -> 60;
            case 36 -> 9;
            case 37 -> 47;
            case 38 -> 29;
            case 39 -> 21;
            case 40 -> 22;
            case 41 -> 55;
            case 42 -> 42;
            case 43 -> 5;
            case 44 -> 53;
            case 45 -> 35;
            case 46 -> 18;
            case 47 -> 44;
            case 48 -> 62;
            case 49 -> 28;
            case 50 -> 11;
            case 51 -> 33;
            case 52 -> 1;
            case 53 -> 2;
            case 54 -> 58;
            case 55 -> 59;
            case 56 -> 20;
            case 57 -> 51;
            case 58 -> 13;
            case 59 -> 24;
            case 60 -> 57;
            case 61 -> 6;
            case 62 -> 27;
            default -> 3;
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
        Animation.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1139() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=\u0000B\u0003\u0015v6\u000fSLhc$\u0015Q\u000f";
        objectArray[1] = Long.TYPE;
        Animation.listOfString_1[1] = "java/lang/Long";
        objectArray[2] = "'N(\nnW;T*VtC+WaGsP-\u0012.JuO)H&Kr\f\tR&I}V!S!";
        objectArray[3] = Boolean.TYPE;
        Animation.listOfString_1[3] = "java/lang/Boolean";
        objectArray[4] = "8l\u0018\u0002?\\$v\u001a^%H4uQO\"[20\fI9]>p\u0018\u0002\u001eL#j\u0016B*";
        objectArray[5] = Double.TYPE;
        Animation.listOfString_1[5] = "java/lang/Double";
        objectArray[6] = "N\u007fW\u0004N_;_\\\u000b_\u0010FGO\fVY.";
        objectArray[7] = "B+\u0002`\u0001A^1\u0000<\u001bUN2K-\u001cFHw\u0004 \u001aYL-\f!\u001d\u001ah8\u0016'\u001dS";
        objectArray[8] = "I\u0018i&.OI\u0018~z\"@SS~d\"UT\",=r";
        objectArray[9] = Void.TYPE;
        Animation.listOfString_1[9] = "java/lang/Void";
        objectArray[10] = "^\u001dXN!5+=SA0zV%@F93>";
        objectArray[11] = "'x\\'jp,wMh\u0017h?pD!";
        objectArray[12] = Integer.TYPE;
        Animation.listOfString_1[12] = "java/lang/Integer";
        objectArray[13] = Character.TYPE;
        Animation.listOfString_1[13] = "java/lang/Character";
        objectArray[14] = "a,3'<>j#\"hV=~/)#";
        objectArray[15] = "\u0018\by\u0014\na\u0004\u0012{H\u0010u\u0014\u00110Y\u0017f\u0012TkN\u0011x\u0004TS[\f|\"\u000ewV\u000b";
        objectArray[16] = "P\u000b>\t1L[\u0004/FPBP\u000f+\u001c";
        objectArray[17] = "{DI\u0006$\u0014;\u0016V\u0016\u0014\u0458B\u0013ZK$\u0013{\u0019\u000fJ+";
        objectArray[18] = "ue jvo+2gwO\u0500Nfs!\u007f~wl& p\u0001";
        objectArray[19] = "sIws\u007fF3\u001bhcO\u020bJ\u001fht._(A;`)";
        objectArray[20] = "\u0005*9\f_NEx&\u001co\u0385<x{O\u0016V\u0000+u\b\u00136";
        objectArray[21] = "z#5\u000f!Pyv$\f\u001fZ?62D\u001f\u0002<*=Tg\u000e,\u007f15.H#%7M\"Xv)V";
        objectArray[22] = ".7\u00125O$ep\u00162)v~b\u0012\u001cU\u001d.z\biDoej\u001ae),{4\u000biIlur\u0003U";
        objectArray[23] = "%HK,b1)X\u001e \u00037}WR*D'\u0014\bM<b(vV\u001e(eI%HK,b1)X\u001e \u0003";
        objectArray[24] = "!\u0016\u007fLxO\u007fA8QA\u03fa\u001a\u0015,\u0007q^#\u001fy\u0006~!";
        objectArray[25] = ">ek=rgf;fTe?f;H5f;\u0000e($;4f5d22V";
        objectArray[26] = "\b@[s\u0018SH\u0012Dc(s1\u0017H>\u0018T\b\u001d\u001d?\u0017";
        objectArray[27] = "av{$8fb#j'\u0006A\u001d]UW\\\u0005av{$8fb#j'";
        objectArray[28] = "`+~PS& ya@c\u0558Y{nOY`:x;^Z";
        objectArray[29] = "\u001d;i_\u0011\u0007]ivO!\u02fa$o(S\u0019\u001dB?dE\u0010";
        objectArray[30] = "\u001d;`2v5]i\u007f\"F$$kc\u007fy.Aje~)M\u0019(,q%(\u0018.-!F";
        objectArray[31] = "\u0016}\u0014\u0003P\u001dV/\u000b\u0013`\u0412/)U\u000fX\u0007Iy\u0019\u0019Q";
        objectArray[32] = "vkM\u007f@l=,Ix&1+1XcFUv&W#K'=6E/&";
        objectArray[33] = "5gQc\u0005:u5Ns5\u03a8\f5\u0013 L\"0f\u001dgIB2tGaE==wHb5";
        objectArray[34] = "*rtXS,j kHc\u03b6\u0013%g\u0015S+*/2\u0014\\";
        objectArray[35] = "\u001d,=\u0016p|C{z\u000bI\u01f6&/n]ym\u001f%;\\v\u0012\u0018kk\u00129m\u0017hd\u0011I";
        objectArray[36] = "+9\"(0>')w$Q*}?,'<\u0018s&;.Q}x9'\"3#+- C";
        objectArray[37] = "_\u001d\u0010>\u0000E\u001fO\u000f.0\u03e1fIQ2\b_\u0000\u0019\u001d$\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[38] = "r<xs<Dp'f!DI\u007f)fhD\u001b'0;r\"Kk&2\u0010}\u001ekxav-R}q\u0003)xR#\"ey4D*@:,4\u001ay&j`\"\u0013\u001b";
    }

    private static Class calcClass_1020(long l, long l2) {
        Class<?> clazz = null;
        int n = Animation.calcInt_1428(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Animation.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3060(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3061(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3062(long l, long l2) {
        int n = Animation.calcInt_1428(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = Animation.calcClass_1020(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Animation.calcClass_1020(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Animation.calcField_3060(clazz3, string2, clazz2)) != null) {
                    Animation.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Animation.calcField_3061(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Animation.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Animation.calcClass_1020(1151054679023810L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3060(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3061(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3062(long l, long l2) {
        int n = Animation.calcInt_1428(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = Animation.calcClass_1020(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Animation.calcClass_1020(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Animation.calcMethod_3060(clazz, string, clazz2, n2, classArray2)) != null) {
                        Animation.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Animation.calcClass_1020(1151054679023810L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Animation.calcMethod_3061(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Animation.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Animation.calcClass_1020(1151054679023810L, 0L);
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

    private static MethodHandle calcMethodHandle_1020(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == '\u00e4' || c == 'j' || c == 'T') {
                field = Animation.calcField_3062(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Animation.calcMethod_3062(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1434(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Animation.calcMethodHandle_1020(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1639(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Animation.class, "calcLong_49", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(Animation.class, "calcObject_1434", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

