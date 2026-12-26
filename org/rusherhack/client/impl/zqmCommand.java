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
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.CipherUtil21;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.sendCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class zqmCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor
    private String getString() {
        long l = longValue ^ 0xB89B1D2A4F5L;
        Setting[] settingArray = sendCommand.getSettingArray_20();
        Minecraft class_3102 = Globals.Minecraft;
        if (settingArray != null) {
            if (class_3102.screen instanceof CipherUtil21) {
                ResizeableWindowUtil2.resizeableWindowUtil2.getRichTextView().clear();
                long cfr_ignored_0 = 0x148801C900617ACFL ^ l;
                return "Cleared console";
            }
            class_3102 = Globals.Minecraft;
        }
        class_3102.gui.method_1743().method_1808(5 >> 3);
        long cfr_ignored_1 = 0x20BA28C226DB6908L ^ l;
        return "Cleared chat";
    }

    public zqmCommand() {
        long l = longValue ^ 0x2346662ECF4CL;
        Setting[] settingArray = sendCommand.getSettingArray_20();
        zqmCommand zqmCommand2 = this;
        long cfr_ignored_0 = 0x6CB73B9694911AA6L ^ l;
        long cfr_ignored_1 = 0x577174EBAB47F800L ^ l;
        super("clear", "Clear chat and console output");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x6E654C86DFB39183L ^ l;
        stringArray[2 & 5] = "clr";
        long cfr_ignored_3 = 0x5A474C105BCF643DL ^ l;
        stringArray[4 ^ 5] = "cl";
        long cfr_ignored_4 = 0x76DBF0ABD576D8CCL ^ l;
        stringArray[2] = "clean";
        zqmCommand2.addAliases(stringArray);
        Setting[] settingArray2 = settingArray;
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                zqmCommand.longValue = VectorUtil.calcUtil3_2(1245801193762482906L, -6520083110581664879L, MethodHandles.lookup().lookupClass()).calcLong_10(193914353651026L);
                zqmCommand.listOfObject = new Object[35];
                zqmCommand.listOfString_2 = new String[35];
                zqmCommand.doVoid_804();
                zqmCommand.map = new HashMap<K, V>(13);
                var0 = zqmCommand.longValue ^ 94432595020534L;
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
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "\u00bfp\u0004E\u0017C\u007fx\u0083aR\u00a6\u00ea\u0017\\\u00d5\u0010\u00db\u00f4\u00bc\u00f4\u008d\r^\u00fb\u00feU\u008e\u00df\u00b6\u00d0\u00a9\u00010\u00efr\u009eE\u00c098\u008e/8\u00e6Sh\u00047Hx\u00f3\u0012\u00a6v\u00cfj\u00dc\u0090<\u00a6(8Q`}77eE\u00ac\u00f2\u00f1\u0002\u008f\u008cG\u00d6\u00bd\u00dcm\u001d\u0018P\u009c\u00da7\u0010V\u00e6\u0001\u00d3\u000f\u00d9\u00bcX6y\u00f42\u00ee4V\u00ea\u001f\u00bb\u00e6\u0010b\u00da\u00b6U\u00b5\u00f3G\"\u00d8(\u00a2\u00cau$\",";
                var8_6 = "\u00bfp\u0004E\u0017C\u007fx\u0083aR\u00a6\u00ea\u0017\\\u00d5\u0010\u00db\u00f4\u00bc\u00f4\u008d\r^\u00fb\u00feU\u008e\u00df\u00b6\u00d0\u00a9\u00010\u00efr\u009eE\u00c098\u008e/8\u00e6Sh\u00047Hx\u00f3\u0012\u00a6v\u00cfj\u00dc\u0090<\u00a6(8Q`}77eE\u00ac\u00f2\u00f1\u0002\u008f\u008cG\u00d6\u00bd\u00dcm\u001d\u0018P\u009c\u00da7\u0010V\u00e6\u0001\u00d3\u000f\u00d9\u00bcX6y\u00f42\u00ee4V\u00ea\u001f\u00bb\u00e6\u0010b\u00da\u00b6U\u00b5\u00f3G\"\u00d8(\u00a2\u00cau$\",".length();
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
                    var9_3[var7_4++] = zqmCommand.calcString_767(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0097i\u00ab|{\u00cb\u0014\u00d6\u00d4>\u00e8\u0007\u00e2\u00b6\u00b6fn\u0092\u00c7\u00198S\u00b3\r\u00b0vli\r\u00ed\u0016|\u0010\u00d8\u00bd\u00fd\u00b3\u00c4r\u00f3\u00dc\u0019\u0015\u00fc5\u0080\u00b2\u008c\u008b";
                    var8_6 = "\u0097i\u00ab|{\u00cb\u0014\u00d6\u00d4>\u00e8\u0007\u00e2\u00b6\u00b6fn\u0092\u00c7\u00198S\u00b3\r\u00b0vli\r\u00ed\u0016|\u0010\u00d8\u00bd\u00fd\u00b3\u00c4r\u00f3\u00dc\u0019\u0015\u00fc5\u0080\u00b2\u008c\u008b".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = zqmCommand.calcString_767(var10_9).intern();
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
        zqmCommand.listOfString = var9_3;
        zqmCommand.listOfString_1 = new String[7];
        zqmCommand.listOfString[0] = "\u00c2>7Ne6\u00da\u00f3";
        zqmCommand.listOfString[1] = "\u00ef\u00d40\u009e\u009e\u00be$3";
        zqmCommand.listOfString_2[4] = "java/lang/Boolean";
        zqmCommand.listOfString_2[7] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_380(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_767(byte[] byArray) {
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

    private static String calcString_768(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x678;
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
            zqmCommand.listOfString_1[n2] = zqmCommand.calcString_767(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_984(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = zqmCommand.calcString_768(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1116(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_980(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 22;
            case 2 -> 33;
            case 3 -> 21;
            case 4 -> 32;
            case 5 -> 14;
            case 6 -> 6;
            case 7 -> 2;
            case 8 -> 58;
            case 9 -> 50;
            case 10 -> 48;
            case 11 -> 40;
            case 12 -> 31;
            case 13 -> 59;
            case 14 -> 41;
            case 15 -> 27;
            case 16 -> 28;
            case 17 -> 24;
            case 18 -> 35;
            case 19 -> 17;
            case 20 -> 43;
            case 21 -> 4;
            case 22 -> 57;
            case 23 -> 49;
            case 24 -> 3;
            case 25 -> 61;
            case 26 -> 63;
            case 27 -> 39;
            case 28 -> 12;
            case 29 -> 54;
            case 30 -> 13;
            case 31 -> 45;
            case 32 -> 16;
            case 33 -> 7;
            case 34 -> 8;
            case 35 -> 30;
            case 36 -> 11;
            case 37 -> 19;
            case 38 -> 26;
            case 39 -> 37;
            case 40 -> 60;
            case 41 -> 38;
            case 42 -> 52;
            case 43 -> 51;
            case 44 -> 15;
            case 45 -> 62;
            case 46 -> 34;
            case 47 -> 5;
            case 48 -> 53;
            case 49 -> 1;
            case 50 -> 42;
            case 51 -> 0;
            case 52 -> 56;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 46;
            case 56 -> 25;
            case 57 -> 20;
            case 58 -> 47;
            case 59 -> 23;
            case 60 -> 55;
            case 61 -> 36;
            case 62 -> 29;
            default -> 18;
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
        zqmCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_804() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t\u0001wq3\u0000h\u001bu-)\u0014x\u0018><-\u001c~\u001ddq(\u0018k\u001f>-$\u001b\u007f\u0016bq\u022c";
        objectArray[1] = "\u001dk{|oZ\u0016dj3\u0012B\u0005ccz";
        objectArray[2] = "}W!*\u000emaM#v\u0014yqNhg\u0013jw\u000b'j\u0015usQ/k\u00126SK/i\u001dl{J(";
        objectArray[3] = "d0>:a}x*<f{ih)ww|znl*qg|b,>:@m\u007f60zt";
        objectArray[4] = Boolean.TYPE;
        zqmCommand.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "U\u001eMhoII\u0004O4u]Y\u0007\u0004%rN_BI)pQ[\u0002Nh\\^I\u0018X'~Hy\u0003G+|R^";
        objectArray[6] = "+>_\u0018\u0017\r^\u001eT\u0017\u0006B#\u0006G\u0010\u000f\u000bK";
        objectArray[7] = Void.TYPE;
        zqmCommand.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "n\u0007\u0011*O<r\u001d\u0013vU(b\u001eXgQ d\u001b\u0002*T$q\u0019X\u020c";
        objectArray[9] = "\u000fT7wr\r&m+mpQ<y;n;@;j=+fF l1kr\r\u0007},q|M3#";
        objectArray[10] = "=\\*P9|!F(\f#h1Ec\u001d'`7@9P\"d\"Bc\u03ae";
        objectArray[11] = "\u0010\u0010B#/n\u0010\u0010U\u007f#a\n[Ua#t\r*\u00078s";
        objectArray[12] = "1`xCz}1`o\u001fvr++o\u0001vg,Z?^/";
        objectArray[13] = "+'\u0016STK7=\u0014\u000fN_'>_\u001eJW!;\u0005SOS49_\u03ae";
        objectArray[14] = "G\u0007K`N7[\u001dI<T#K\u001e\u0002-P+M\u001bX`]2A[Y'\u00125A\u001bH!Kl^\u001cI9\u0012\u0010A\u0016D\u001aY:\\#E+K";
        objectArray[15] = "/\u0018Yrz2/\u0018N.v=5SN0v(2\"\u001em'";
        objectArray[16] = "\u001fm\u0002<d7\u001fm\u0015`h8\u0005&\u0015~h-\u0002WE 0";
        objectArray[17] = "v1LT\rlv1[\b\u0001clz[\u0016\u0001vk\u000b\fIW";
        objectArray[18] = ".y7jbf2c56xr\"`~'|z$e$jqc(%\u0017(\u007fq g#";
        objectArray[19] = "M\u0011\u0018\u001fwmF\u001e\tP\u0016cM\u0015\r\n";
        objectArray[20] = "`jbPoxm45\r\u000el=um\u000bb^i95\\\u000e2=ljQwl?gql3i:yi\u0011ngl7\r";
        objectArray[21] = "D(\b&`\u0013\u001byD8\u0000\u01a9u{\u00139}\u0012\u001bvB%\u007f|";
        objectArray[22] = "X{\u0016\u000e9\u0018\u00036\u0006>\u0266dJt\nZ|\nT \u0001>;Z\\.[P%\u000eWJ";
        objectArray[23] = "{.-P#\u0017y<qPA^B$/O%M,:{DA\n|2u\u001e/\u0014(9\u0011";
        objectArray[24] = "Y&L7-+A'\u001eq\u0010;Q-AgGl\u000fx\u0018\u000bz0\b}[hk*W<";
        objectArray[25] = "B\fx\u0004\b\u0012\u0015Z*Uf\u03f0x\\z]\u0001\u0016\u0001\u0002xV\u001a+";
        objectArray[26] = "9\u0010\u000bMNHnH]G*HiF)NKH~G\u001b*\u0016XeP\u0001\u0016V\u0010;\u0010`\u0017JKuN\u001dJD\u001d;*";
        objectArray[27] = "\u0016@d\t[\u0011\u0016\u0002d\u00194\u0550(Dx_\u0004TZ\ny\u0004Y.";
        objectArray[28] = "FeC6\u0006>\u00113\u0011gh\u01e3|5Ao\u000f:\u0005kCd\u0014\u0007AnFz\fz\u001c`\u00104h";
        objectArray[29] = "A;n\u001271\u001ej\"\fW\u01efp0%\f8>\u001fot@&";
        objectArray[30] = "H\u0015U\u0012ZJP\u0014\u0007TgZ@\u001eXB0\r\u001eN\u0001.\rOF\u0014LD\u001bN\u0011\u0013";
        objectArray[31] = "\u00146\u0015\u0010\u000b\f\u0010=\u0019\u0006n\u0016\u0014D\u001e\t\u0007OB:\u0006\bU\t";
        objectArray[32] = "\u0002;(`\u00173\fa5a(:=0w5Ak\u0004q/sNS\r?rf\u0010jLg4i(";
        objectArray[33] = "4cv,yQ92j.\u0017T9do+\u0017\u0002=cv5j_358Q";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "uPMmj>dJ\u0012,\u00148rI\u00157x\n&\nIk\u0014m|ZI1e`\"\r\u0014P";
    }

    private static Class calcClass_714(long l, long l2) {
        Class<?> clazz = null;
        int n = zqmCommand.calcInt_980(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            zqmCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2142(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2143(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2144(long l, long l2) {
        int n = zqmCommand.calcInt_980(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = zqmCommand.calcClass_714(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = zqmCommand.calcClass_714(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = zqmCommand.calcField_2142(clazz3, string2, clazz2)) != null) {
                    zqmCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = zqmCommand.calcField_2143(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        zqmCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = zqmCommand.calcClass_714(1348592401514923L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2142(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2143(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2144(long l, long l2) {
        int n = zqmCommand.calcInt_980(l, l2);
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
                clazz3 = zqmCommand.calcClass_714(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = zqmCommand.calcClass_714(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = zqmCommand.calcMethod_2142(clazz, string, clazz2, n2, classArray2)) != null) {
                        zqmCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = zqmCommand.calcClass_714(1348592401514923L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = zqmCommand.calcMethod_2143(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        zqmCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = zqmCommand.calcClass_714(1348592401514923L, 0L);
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

    private static MethodHandle calcMethodHandle_714(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == 'q' || c == 'b' || c == '\u00c3') {
                field = zqmCommand.calcField_2144(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = zqmCommand.calcMethod_2144(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_985(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = zqmCommand.calcMethodHandle_714(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1117(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(zqmCommand.class, "calcObject_984", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(zqmCommand.class, "calcObject_985", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

