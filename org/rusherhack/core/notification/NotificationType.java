/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.notification;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class NotificationType
extends Enum<NotificationType> {
    public static final /* enum */ NotificationType WARNING;
    private static final /* synthetic */ NotificationType[] listOfNotificationType;
    private final int intValue;
    private final long longValue;
    public static final /* enum */ NotificationType DEBUG;
    public static final /* enum */ NotificationType INFO;
    public static final /* enum */ NotificationType HINT;
    public static final /* enum */ NotificationType ERROR;
    private static String[] listOfString;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    public long getLifeSpan() {
        long l = longValue_1 ^ 0x5B734F955B56L;
        return this.longValue;
    }

    private static /* synthetic */ NotificationType[] getNotificationTypeArray() {
        long l = longValue_1 ^ 0xDF037087B08L;
        NotificationType[] notificationTypeArray = new NotificationType[5];
        notificationTypeArray[3 ^ 3] = INFO;
        notificationTypeArray[3 & 5] = WARNING;
        notificationTypeArray[2] = ERROR;
        notificationTypeArray[3] = HINT;
        notificationTypeArray[4] = DEBUG;
        return notificationTypeArray;
    }

    public static NotificationType[] values() {
        long l = longValue_1 ^ 0x40C64BE8561EL;
        return (NotificationType[])listOfNotificationType.clone();
    }

    private NotificationType(int n2, long l) {
        NotificationType notificationType;
        int n3 = n2;
        NotificationType notificationType2 = notificationType = this;
        notificationType2.intValue = n3;
        notificationType2.longValue = l;
    }

    public static NotificationType fromTypeID(int n) {
        long l = longValue_1 ^ 0x80643BC974FL;
        int n2 = n;
        NotificationType[] notificationTypeArray = NotificationType.values();
        int n3 = notificationTypeArray.length;
        String[] stringArray = NotificationType.getStringArray_26();
        int n4 = n = 3 & 4;
        while (n4 < n3) {
            NotificationType notificationType = notificationTypeArray[n];
            n4 = notificationType.getTypeID();
            if (stringArray == null) continue;
            if (n4 == n2) {
                return notificationType;
            }
            n4 = ++n;
        }
        if (stringArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block24: {
            block23: {
                block25: {
                    block22: {
                        block21: {
                            NotificationType.longValue_1 = VectorUtil.calcUtil3_2(107217840482376837L, 2413503203197422508L, MethodHandles.lookup().lookupClass()).calcLong_10(194565931136902L);
                            var27 = NotificationType.longValue_1 ^ 137743946473540L;
                            NotificationType.listOfObject = new Object[37];
                            NotificationType.listOfString_1 = new String[37];
                            NotificationType.doVoid_1185();
                            if (NotificationType.getStringArray_26() == null) {
                                NotificationType.setStringArray_27(new String[5]);
                            }
                            var19_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var27 >>> 56);
                            for (var20_2 = 1; var20_2 < 8; ++var20_2) {
                                v2 = v2;
                                v2[var20_2] = (byte)(var27 << var20_2 * 8 >>> 56);
                            }
                            var19_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var18_3 = new String[5];
                            var24_4 = 0;
                            var23_5 = "\u00e1Z\u00d1\u00e3\u0092\u009dJ\u00e7\b+\u00a2\u009c\u00a1\u00f6,R\u00ed\b\u00c2\u0015\u009e\t\u00b2Y\u00d1=";
                            var25_6 = "\u00e1Z\u00d1\u00e3\u0092\u009dJ\u00e7\b+\u00a2\u009c\u00a1\u00f6,R\u00ed\b\u00c2\u0015\u009e\t\u00b2Y\u00d1=".length();
                            var22_7 = 8;
                            var21_8 = -1;
lbl24:
                            // 2 sources

                            while (true) {
                                v3 = ++var21_8;
                                v4 = var23_5.substring(v3, v3 + var22_7);
                                v5 = -1;
                                break block21;
                                break;
                            }
lbl29:
                            // 1 sources

                            while (true) {
                                var18_3[var24_4++] = NotificationType.calcString_1222(var26_9).intern();
                                if ((var21_8 += var22_7) < var25_6) {
                                    var22_7 = var23_5.charAt(var21_8);
                                    ** continue;
                                }
                                var23_5 = "\u00a0\u0084j\u00de\u00da\u001a\u00b2\u00a0\b(%\u00af\u00ec\u00f5\u00ffgQ";
                                var25_6 = "\u00a0\u0084j\u00de\u00da\u001a\u00b2\u00a0\b(%\u00af\u00ec\u00f5\u00ffgQ".length();
                                var22_7 = 8;
                                var21_8 = -1;
lbl38:
                                // 2 sources

                                while (true) {
                                    v6 = ++var21_8;
                                    v4 = var23_5.substring(v6, v6 + var22_7);
                                    v5 = 0;
                                    break block21;
                                    break;
                                }
                                break;
                            }
lbl43:
                            // 1 sources

                            while (true) {
                                var18_3[var24_4++] = NotificationType.calcString_1222(var26_9).intern();
                                if ((var21_8 += var22_7) < var25_6) {
                                    var22_7 = var23_5.charAt(var21_8);
                                    ** continue;
                                }
                                break block22;
                                break;
                            }
                        }
                        var26_9 = var19_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    var13_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var27 >>> 56);
                    for (var14_11 = 1; var14_11 < 8; ++var14_11) {
                        v9 = v9;
                        v9[var14_11] = (byte)(var27 << var14_11 * 8 >>> 56);
                    }
                    break block25;
lbl67:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var13_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var15_13 = 5206615329504714869L;
                var17_14 = var13_10.doFinal(new byte[]{(byte)(var15_13 >>> 56), (byte)(var15_13 >>> 48), (byte)(var15_13 >>> 40), (byte)(var15_13 >>> 32), (byte)(var15_13 >>> 24), (byte)(var15_13 >>> 16), (byte)(var15_13 >>> 8), (byte)var15_13});
                ** while (true)
                var11_12 = ((long)var17_14[0] & 255L) << 56 | ((long)var17_14[1] & 255L) << 48 | ((long)var17_14[2] & 255L) << 40 | ((long)var17_14[3] & 255L) << 32 | ((long)var17_14[4] & 255L) << 24 | ((long)var17_14[5] & 255L) << 16 | ((long)var17_14[6] & 255L) << 8 | (long)var17_14[7] & 255L;
                var1_15 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var27 >>> 56);
                for (var2_16 = 1; var2_16 < 8; ++var2_16) {
                    v12 = v12;
                    v12[var2_16] = (byte)(var27 << var2_16 * 8 >>> 56);
                }
                var1_15.init(2, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var0_17 = new long[4];
                var4_18 = 0;
                var5_19 = "y*}\u00d9\u007f>,\u00d9y*}\u00d9\u007f>,\u00d9";
                var6_20 = "y*}\u00d9\u007f>,\u00d9y*}\u00d9\u007f>,\u00d9".length();
                var3_21 = 0;
                while (true) {
                    var7_22 = var5_19.substring(var3_21, var3_21 += 8).getBytes("ISO-8859-1");
                    v13 = var0_17;
                    v14 = var4_18++;
                    v15 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[2] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v16 = -1;
                    break block23;
                    break;
                }
lbl100:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var3_21 < var6_20) ** continue;
                    var5_19 = "\u00db\u00a2\u0089\u000b\u000b5n\u001d\u0010\u00c9\u00da\u00bbL\u00b3\u009b3";
                    var6_20 = "\u00db\u00a2\u0089\u000b\u000b5n\u001d\u0010\u00c9\u00da\u00bbL\u00b3\u009b3".length();
                    var3_21 = 0;
                    while (true) {
                        var7_22 = var5_19.substring(var3_21, var3_21 += 8).getBytes("ISO-8859-1");
                        v13 = var0_17;
                        v14 = var4_18++;
                        v15 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[2] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v16 = 0;
                        break block23;
                        break;
                    }
                    break;
                }
lbl113:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var3_21 < var6_20) ** continue;
                    break block24;
                    break;
                }
            }
            var8_23 = v15;
            var10_24 = var1_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v17 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[2] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl126:
                // 1 sources

                ** continue;
            }
        }
        NotificationType.INFO = new NotificationType(4 ^ 5, var0_17[0]);
        NotificationType.WARNING = new NotificationType(2, var0_17[2]);
        NotificationType.ERROR = new NotificationType(3, var0_17[3]);
        NotificationType.HINT = new NotificationType(4, var0_17[1]);
        NotificationType.DEBUG = new NotificationType((int)var11_12, var0_17[1]);
        NotificationType.listOfNotificationType = NotificationType.getNotificationTypeArray();
        NotificationType.listOfString_1[1] = "java/lang/Integer";
        NotificationType.listOfString_1[4] = "java/lang/Boolean";
        NotificationType.listOfString_1[6] = "java/lang/Void";
        NotificationType.listOfString_1[12] = "java/lang/Long";
    }

    public int getTypeID() {
        long l = longValue_1 ^ 0x224300CB8DEDL;
        return this.intValue;
    }

    public static NotificationType valueOf(String string) {
        long l = longValue_1 ^ 0x2D28B8D6F115L;
        return Enum.valueOf(NotificationType.class, string);
    }

    public static void setStringArray_27(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_26() {
        return listOfString;
    }

    private static IdentifierException calcclass_151_570(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1222(byte[] byArray) {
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

    private static int calcInt_1476(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 16;
            case 2 -> 23;
            case 3 -> 34;
            case 4 -> 46;
            case 5 -> 45;
            case 6 -> 18;
            case 7 -> 8;
            case 8 -> 49;
            case 9 -> 17;
            case 10 -> 4;
            case 11 -> 47;
            case 12 -> 24;
            case 13 -> 28;
            case 14 -> 26;
            case 15 -> 38;
            case 16 -> 5;
            case 17 -> 30;
            case 18 -> 2;
            case 19 -> 42;
            case 20 -> 61;
            case 21 -> 39;
            case 22 -> 25;
            case 23 -> 22;
            case 24 -> 43;
            case 25 -> 32;
            case 26 -> 9;
            case 27 -> 19;
            case 28 -> 20;
            case 29 -> 56;
            case 30 -> 21;
            case 31 -> 51;
            case 32 -> 55;
            case 33 -> 41;
            case 34 -> 27;
            case 35 -> 12;
            case 36 -> 50;
            case 37 -> 31;
            case 38 -> 54;
            case 39 -> 60;
            case 40 -> 40;
            case 41 -> 10;
            case 42 -> 48;
            case 43 -> 35;
            case 44 -> 11;
            case 45 -> 0;
            case 46 -> 58;
            case 47 -> 57;
            case 48 -> 63;
            case 49 -> 1;
            case 50 -> 37;
            case 51 -> 6;
            case 52 -> 36;
            case 53 -> 7;
            case 54 -> 53;
            case 55 -> 62;
            case 56 -> 13;
            case 57 -> 15;
            case 58 -> 3;
            case 59 -> 59;
            case 60 -> 14;
            case 61 -> 33;
            case 62 -> 52;
            default -> 44;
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
        NotificationType.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1185() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0000=qL\u000b\u0003\u001c's\u0010\u0011\u0017\f$8\u0001\u0016\u0004\nax\r\r\u001f\t&u\u0003\r\u001f\u0000!8,\u0016\u0002\u0006)\u007f\u0001\u0018\u0002\u0006 x6\u0000\u0006\n";
        objectArray[1] = Integer.TYPE;
        NotificationType.listOfString_1[1] = "java/lang/Integer";
        objectArray[2] = "&ol\rxP\u000fVp\u0017z\f\u0015B`\u00141\u001d\u0012QfQq\u0011\tJe\u0016|\u001f\tJl\u001110\u0012Wj\u0019v\u001d\u001cWj\u0010q*\u0004SfD";
        objectArray[3] = "!5C\u0001BK=/A]X_-,\nL_L+iWJDJ')C\u0001c[:3MAW";
        objectArray[4] = Boolean.TYPE;
        NotificationType.listOfString_1[4] = "java/lang/Boolean";
        objectArray[5] = "(wg\u0010\u001eU]Wl\u001f\u000f\u001a O\u007f\u0018\u0006SH";
        objectArray[6] = Void.TYPE;
        NotificationType.listOfString_1[6] = "java/lang/Void";
        objectArray[7] = "\u00139\u0019X\u001d\"\u00139\u000e\u0004\u0011-\tr\u000e\u001a\u00118\u000e\u0003\\CA";
        objectArray[8] = "\u0001M\r\u001d<\u0007(t\u0011\u0007>[2`\u0001\u0004uJ5s\u0007A5F.h\u0004\u00068H.h\r\u0001ug5u\u000b\t2J;u\u000b\u00005}#q\u0007T";
        objectArray[9] = "3F.D\\\u00038I?\u000b7\u0001,J";
        objectArray[10] = "nWsy}%eXb6\u0010%eEv";
        objectArray[11] = ",PY*7\u0019'_HeJ\u00014XA,";
        objectArray[12] = Long.TYPE;
        NotificationType.listOfString_1[12] = "java/lang/Long";
        objectArray[13] = "XW6s\u0003;-w=|\u0012tPo.{\u001b=8";
        objectArray[14] = "Y<m\u0013y:E&oOc.U%$^g&S ~\u0013j?_`\u007fIb#E`CIn\"c:cQx";
        objectArray[15] = "T^\u0005\u0016\u00122}g\u0019\f\u0010ngs\t\u000f[\u007f``\u000fJ\u001bs{{\f\r\u0016}{{\u0005\n[R`f\u0003\u0002\u001c\u007fnf\u0003\u000b\u001bHvb\u000f_";
        objectArray[16] = "RhW&h~NrUzrj^q\u001ekvbXtD&{{T4E|sgN4_jpn^nC&Jg\\cUzSeMoD";
        objectArray[17] = "3:rr%t85c=Dz3>gg";
        objectArray[18] = "^\u001c\\(h^CUQUOdk)vUmLA\u0013F5p\u0005L";
        objectArray[19] = "p\u0006\u0014}\u001e\u0000mO\u0019\u0000\u0540`.\u0010Ul\u0011YgLUmt\\u\u0014\u0015\u007fI\t~K\r\u0000";
        objectArray[20] = "_G\r{\b|\u0000D\u0017wk6n\u0001\u001dhZfSX\u001fs\u0012\u001aQL\u0011'\u0017'\bN\nok";
        objectArray[21] = "e\u0017by\u0012}x^o\u0004\u048d\u001dc\u001cct\u0000};\u0019-xx";
        objectArray[22] = "4u>@R/bpx\u0010k\u0393\u000e,t\u000bW/pwx\u0013\u0006H";
        objectArray[23] = ".z \u00143'5y!\u0005_aDx6\tn1y!4\u0012&M{5:F#p\"7!\u000e_";
        objectArray[24] = "0\u0015\bi1\u000e-\\\u0005\u00144\u0003#;\tl6/\u0013gA~8\n&\u001d\u001b+#\u0001_";
        objectArray[25] = ",\r\u0012i6-1D\u001f\u0014\u01d5Mr\u001bSx9t;GSy\\";
        objectArray[26] = "\u0019|c\u001e\\x\u00045nczU<S\\cYj\u0006sy\u0003D#\u000b";
        objectArray[27] = "Cf0iu\u0004\u0015cv9L\u0187y?z\"p\u0004\u0007dv:!cEok(3^\u0010d40L";
        objectArray[28] = "7,r\u0003\t\u0016g.pDi\u0013`6i\u0011.\u0003\tm%AQ\u001df6j\u001a\u0011m6 jM\u0015Po\"q\u0005iSw4k\u001c\u0012\u0003u6,|";
        objectArray[29] = "Z}q\u001d`XG4|`\u01fc8\u0005ix\u00001VRe0\u000f";
        objectArray[30] = "\tQTh|G\u0014\u0018Y\u0015\u007f'[\u001a\u0014o|V\u0006L\u0014{\u0016\u001a_\u0013^\u007fgG\t\u0013J\u0015";
        objectArray[31] = "\u0004GY\u000bRq\u0019\u000eTvgX1sh0w\u0011\u0004GY\u000bRq\u0019\u000eT";
        objectArray[32] = "\u000fqZl$\u0019\u00128W\u00110\u0010\u0004~GjN\u0010\u0019rZi.H\u001c<V\u0011";
        objectArray[33] = "`\u0016<\u001bg#}_1fL\u0005A#L\t\u007f3r\u000e,\u00146>";
        objectArray[34] = "I'rm=dTn\u007f\u0010\b\u0004O,s`/d\u0017)=l";
        objectArray[35] = "N%HqOpSlE\feQg\u000b8cW`\\=X~\u001em";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "cW:\u0003T\u0019~\u001e7~\u0164y5O)\u001aG\u0003o\u001a2\u0011";
    }

    private static Class calcClass_1066(long l, long l2) {
        Class<?> clazz = null;
        int n = NotificationType.calcInt_1476(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NotificationType.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3198(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3199(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3200(long l, long l2) {
        int n = NotificationType.calcInt_1476(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = NotificationType.calcClass_1066(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NotificationType.calcClass_1066(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NotificationType.calcField_3198(clazz3, string2, clazz2)) != null) {
                    NotificationType.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NotificationType.calcField_3199(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NotificationType.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NotificationType.calcClass_1066(1231592172264259L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3198(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3199(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3200(long l, long l2) {
        int n = NotificationType.calcInt_1476(l, l2);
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
                clazz3 = NotificationType.calcClass_1066(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NotificationType.calcClass_1066(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NotificationType.calcMethod_3198(clazz, string, clazz2, n2, classArray2)) != null) {
                        NotificationType.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NotificationType.calcClass_1066(1231592172264259L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NotificationType.calcMethod_3199(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NotificationType.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NotificationType.calcClass_1066(1231592172264259L, 0L);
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

    private static MethodHandle calcMethodHandle_1066(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'x' || c == '\u00c9' || c == '\u00d6') {
                field = NotificationType.calcField_3200(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NotificationType.calcMethod_3200(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1492(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NotificationType.calcMethodHandle_1066(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1698(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NotificationType.class, "calcObject_1492", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

