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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.AbstractCommandUtil;
import org.rusherhack.client.impl.THREEMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class testCommand
extends Command {
    private final boolean boolValue = true;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public testCommand() {
        long l = longValue ^ 0x10E1486B0FC6L;
        Setting[] settingArray = testCommand.getSettingArray_19();
        testCommand testCommand2 = this;
        long cfr_ignored_0 = 0x17375BC9A3DF7BC7L ^ l;
        long cfr_ignored_1 = 0x63B111E872F517B4L ^ l;
        super("test", "Testing command");
        testCommand2.boolValue = 2 ^ 3;
        testCommand testCommand3 = this;
        long cfr_ignored_2 = 0x3B6A228F256B63C5L ^ l;
        long cfr_ignored_3 = 0x6CAA02D2CCDDC3FCL ^ l;
        testCommand2.registerSubCommand(new AbstractCommandUtil(this, "exdee", "does the ex-dee"));
        Setting[] settingArray2 = settingArray;
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"enum"})
    private String calcString_396(THREEMode object) {
        long l = longValue ^ 0x2FE0064A740FL;
        testCommand testCommand2 = tHREEMode;
        THREEMode tHREEMode = object;
        object = testCommand2;
        long cfr_ignored_0 = 0x759103A8AE26BC99L ^ l;
        return "Tested " + tHREEMode.name();
    }

    public static void setSettingArray_19(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_19() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                testCommand.longValue = VectorUtil.calcUtil3_2(4619038800442351595L, 2272100193007955015L, MethodHandles.lookup().lookupClass()).calcLong_10(126419581801393L);
                var9 = testCommand.longValue ^ 34156645573003L;
                testCommand.listOfObject = new Object[22];
                testCommand.listOfString_2 = new String[22];
                testCommand.doVoid_518();
                testCommand.map = new HashMap<K, V>(13);
                testCommand.setSettingArray_19(new Setting[5]);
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
                var7_3 = new String[5];
                var5_4 = 0;
                var4_5 = "'U\u0097Q\u0005\u00a3\u0002\u00e3k\u0080\u00b4Y[\"\u00ddw\u00f2\u00b9\u00a7\u00ba\u0003\u0081P3n\u00c9\u00c7\u00df\u00ae`\u00b9R V~\u00e4\u00be\u0091\u00ca\u00c9\u00c3\u00ec\u00d1\u00d6\u00b2Hy\u00d7\u00b3\u00fd2ms\u009aV\u00b1Zp\u00d7\u00f4\u009fm ]R\u00100\u009b\u009f\u0090,\u00bd\u00dac\u00ef\u00d0\u00fa\u00b4]\u0091;\u00cc";
                var6_6 = "'U\u0097Q\u0005\u00a3\u0002\u00e3k\u0080\u00b4Y[\"\u00ddw\u00f2\u00b9\u00a7\u00ba\u0003\u0081P3n\u00c9\u00c7\u00df\u00ae`\u00b9R V~\u00e4\u00be\u0091\u00ca\u00c9\u00c3\u00ec\u00d1\u00d6\u00b2Hy\u00d7\u00b3\u00fd2ms\u009aV\u00b1Zp\u00d7\u00f4\u009fm ]R\u00100\u009b\u009f\u0090,\u00bd\u00dac\u00ef\u00d0\u00fa\u00b4]\u0091;\u00cc".length();
                var3_7 = 32;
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
                    var7_3[var5_4++] = testCommand.calcString_397(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\"\u00d4\u00c6\u00e8)\u00cde\u00ac\u00a3\u009e\u0095R\u008a\u00b70g\u00106\u00e2^\u0094\u00cb\u00e5\u001b\u00af\u00c5\u0086\u00de\u00f9\u0001\u00a0\r\u0000";
                    var6_6 = "\"\u00d4\u00c6\u00e8)\u00cde\u00ac\u00a3\u009e\u0095R\u008a\u00b70g\u00106\u00e2^\u0094\u00cb\u00e5\u001b\u00af\u00c5\u0086\u00de\u00f9\u0001\u00a0\r\u0000".length();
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
                    var7_3[var5_4++] = testCommand.calcString_397(var8_9).intern();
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
        testCommand.listOfString = var7_3;
        testCommand.listOfString_1 = new String[5];
        testCommand.listOfString[0] = "\u009ac\u008f0\u00dft\u00a6qy\u00a1[\u00aa\u00c1'\u00efb";
        testCommand.listOfString[1] = "g\u0083\u0090\u009a\u00c9_~\u00e6\u0098\u00b4\u0086\u0087\u00fbc)C";
        testCommand.listOfString[2] = "&\u00b6\u009a\u00d5k\u00b4\u00cf\u00d7";
        testCommand.listOfString[4] = "\u009a\u00b5Q\u008e\u00cb\u00b2!\u00ce";
        testCommand.listOfString_2[4] = "java/lang/Void";
        testCommand.listOfString_2[7] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_240(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_397(byte[] byArray) {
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

    private static String calcString_398(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A62;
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
            testCommand.listOfString_1[n2] = testCommand.calcString_397(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_593(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = testCommand.calcString_398(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_660(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_590(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 1;
            case 2 -> 38;
            case 3 -> 30;
            case 4 -> 61;
            case 5 -> 26;
            case 6 -> 36;
            case 7 -> 51;
            case 8 -> 24;
            case 9 -> 25;
            case 10 -> 6;
            case 11 -> 0;
            case 12 -> 40;
            case 13 -> 14;
            case 14 -> 23;
            case 15 -> 45;
            case 16 -> 41;
            case 17 -> 46;
            case 18 -> 63;
            case 19 -> 54;
            case 20 -> 5;
            case 21 -> 62;
            case 22 -> 8;
            case 23 -> 44;
            case 24 -> 58;
            case 25 -> 43;
            case 26 -> 21;
            case 27 -> 27;
            case 28 -> 9;
            case 29 -> 48;
            case 30 -> 34;
            case 31 -> 49;
            case 32 -> 47;
            case 33 -> 22;
            case 34 -> 3;
            case 35 -> 17;
            case 36 -> 18;
            case 37 -> 19;
            case 38 -> 15;
            case 39 -> 4;
            case 40 -> 33;
            case 41 -> 32;
            case 42 -> 16;
            case 43 -> 39;
            case 44 -> 57;
            case 45 -> 28;
            case 46 -> 56;
            case 47 -> 2;
            case 48 -> 35;
            case 49 -> 11;
            case 50 -> 50;
            case 51 -> 12;
            case 52 -> 20;
            case 53 -> 7;
            case 54 -> 55;
            case 55 -> 31;
            case 56 -> 59;
            case 57 -> 37;
            case 58 -> 53;
            case 59 -> 60;
            case 60 -> 42;
            case 61 -> 29;
            case 62 -> 13;
            default -> 52;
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
        testCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_518() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000e/\u0004g)-\u00125\u0006;39\u00026M*71\u00043\u0017g25\u00111M\u0105";
        objectArray[1] = "\u0018\u000f}?\";\u0013\u0000lp_#\u0000\u0007e9";
        objectArray[2] = "P.\u001a\u0005o\u000fL4\u0018Yu\u001b\\7SHq\u0013Z2\t\u0005t\u0017O0S\u01a2";
        objectArray[3] = "\u0003^gTA\u001f*g{NCC0skM\bR7`m\bUT,faHA\u001f\u000bw|RO_?)";
        objectArray[4] = Void.TYPE;
        testCommand.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "l\u0003FF\u001b`p\u0019D\u001a\u0001t`\u001a\u000f\u000b\u0006gf_T\u001c\u0000yp_q\t\u0000g";
        objectArray[6] = "\u0017G\u001a\u0018\rs\u000b]\u0018D\u0017g\u001b^SU\u0010t\u001d\u001b\u000eS\u000br\u0011[\u001a\u0018,c\fA\u0014X\u0018";
        objectArray[7] = Boolean.TYPE;
        testCommand.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "`\u00003 Q\fI9/:SPS-?9\u0018AT>9|EGO85<Q\fh)(&_L\\w";
        objectArray[9] = ">\u0016n'&\u000e\"\fl{<\u001a2\u000f'j8\u00124\n}'=\u0016!\b'{1\u00155\u0001{'\u014d";
        objectArray[10] = "G7\u000e%O-G7\u0019yC\"]|\u0019gC7Z\rK>\u0013";
        objectArray[11] = "B\u0006\u0015\u00186k^\u001c\u0017D,\u007fN\u001f\\U+lHZ\u0011Y)sL\u001a\u0016\u0018\u0005|^\u0000\u0000W'jn\u001b\u001f[%pI";
        objectArray[12] = "i,wp\u0001<b#f?`2i(be";
        objectArray[13] = "7(\u0017$kOj\u007f\u0015$\u0007S\u000b-U+y\u0005;p\f:v\u007f2/\u0004?}Oov\u00150\u0007";
        objectArray[14] = "VdurJ\u001f\u0006mj*r\u0572j>8|\u0010\b\u0012qg,Ls";
        objectArray[15] = "\u0005k\fd\u001eXXn\u001a\\\u001f\u0000Z|beB\u0003AkR8\u001b\u0012N\u0011";
        objectArray[16] = "E#=\u001ar>\u0005d>A\u0011\u0502|c1I{9\u0011n(CjY";
        objectArray[17] = "\u007fC\b7\u007f\u0005\"\u0018\u001d6\u0006\u0487A\u0019C2x\u0018qD\u001a#wbx\u001b\u0012&|R%B\u0003)\u0006";
        objectArray[18] = "\u0005_D`W\u007fE\u0018G;4q<\u001d@2\u000bdYK[2\f\u0018\u0003IGaH}URGf4";
        objectArray[19] = "THLjn8\u0005\u0007\u0010x\u0016!\t\u0019\u0010|j6\u001e-\fm]<\u0001\u0013\u0018az[THLjn8\u0005\u0007\u0010x\u0016`\rK\u001a{sf\u0002\u000e\u000e\u0007";
        objectArray[20] = "?\u0007S'Vuo\u000eL\u007fn\u01fd\u0003]\u001e)\fb{\u0012AyP\u00198\t\u001cr\u0012|>\u0006Yfn";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "*:`\u0014\u0016\u000fj}cOu\u0207\u0013zlG\u001f\b~wuM\u000eh(.2A\t\r.!wUu";
    }

    private static Class calcClass_454(long l, long l2) {
        Class<?> clazz = null;
        int n = testCommand.calcInt_590(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            testCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1362(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1363(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1364(long l, long l2) {
        int n = testCommand.calcInt_590(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = testCommand.calcClass_454(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = testCommand.calcClass_454(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = testCommand.calcField_1362(clazz3, string2, clazz2)) != null) {
                    testCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = testCommand.calcField_1363(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        testCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = testCommand.calcClass_454(844894984133850L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1362(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1363(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1364(long l, long l2) {
        int n = testCommand.calcInt_590(l, l2);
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
                clazz3 = testCommand.calcClass_454(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = testCommand.calcClass_454(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = testCommand.calcMethod_1362(clazz, string, clazz2, n2, classArray2)) != null) {
                        testCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = testCommand.calcClass_454(844894984133850L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = testCommand.calcMethod_1363(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        testCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = testCommand.calcClass_454(844894984133850L, 0L);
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

    private static MethodHandle calcMethodHandle_454(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'l' || c == '\u00dc' || c == '\u00e0') {
                field = testCommand.calcField_1364(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = testCommand.calcMethod_1364(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_594(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = testCommand.calcMethodHandle_454(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_661(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(testCommand.class, "calcObject_593", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(testCommand.class, "calcObject_594", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

