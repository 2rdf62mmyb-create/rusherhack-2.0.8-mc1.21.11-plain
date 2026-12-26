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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class PlayerMessageUtil
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PlayerMessageUtil() {
        long l = longValue ^ 0x386E07A105A4L;
        long cfr_ignored_0 = 0x15FDFD7FDC9C11CDL ^ l;
        long cfr_ignored_1 = 0x715B54D5AE600BBBL ^ l;
        super("prefix", "Change the chat command prefix");
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"prefix"})
    private String calcString_455(Optional<String> object) {
        long l = longValue ^ 0x78D087B9C2CEL;
        String string = MobEffectInstanceUtil.getString();
        PlayerMessageUtil playerMessageUtil = object2;
        Object object2 = object;
        object = playerMessageUtil;
        Object object3 = object2;
        if (string != null) {
            if (((Optional)object3).isEmpty()) {
                long cfr_ignored_0 = 0x7ADEEC9F60439AC2L ^ l;
                return "Current command prefix is " + JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().getPrefix();
            }
            object3 = ((Optional)object2).get();
        }
        object2 = (String)object3;
        JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().setString((String)object2);
        long cfr_ignored_1 = 0x7D47CDB317F67794L ^ l;
        return "Set command prefix to " + (String)object2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PlayerMessageUtil.longValue = VectorUtil.calcUtil3_2(2167058253230708245L, 920761884615558412L, MethodHandles.lookup().lookupClass()).calcLong_10(38223532205026L);
                PlayerMessageUtil.listOfObject = new Object[18];
                PlayerMessageUtil.listOfString_2 = new String[18];
                PlayerMessageUtil.doVoid_567();
                PlayerMessageUtil.map = new HashMap<K, V>(13);
                var0 = PlayerMessageUtil.longValue ^ 64418136649946L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u0006\u00ffeM\u00a2\u0088\u00fb\u0017I\u00a6\u0092\u00eaEO+6\u00e6J\u00f5a\u008c\tou\u00d4hH\u00d2\u00fe\u00d1\u00b3L\u00d4D\u008e\u00b7\u009c\u0010>\t$\u00c5\u000b\u00cb\u0094\u008c\u00bfIh\u00ee\u00cd\u001a\u0083\u00bedD\u0005\u00d4\u00f0\u00deB\u008a\u00b72\u0010F`\u0098e\u00d7j\u00a6&O7]\u00fc\u00d0\u00c5[\u00f7";
                var8_6 = "\u0006\u00ffeM\u00a2\u0088\u00fb\u0017I\u00a6\u0092\u00eaEO+6\u00e6J\u00f5a\u008c\tou\u00d4hH\u00d2\u00fe\u00d1\u00b3L\u00d4D\u008e\u00b7\u009c\u0010>\t$\u00c5\u000b\u00cb\u0094\u008c\u00bfIh\u00ee\u00cd\u001a\u0083\u00bedD\u0005\u00d4\u00f0\u00deB\u008a\u00b72\u0010F`\u0098e\u00d7j\u00a6&O7]\u00fc\u00d0\u00c5[\u00f7".length();
                var5_7 = 64;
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
                    var9_3[var7_4++] = PlayerMessageUtil.calcString_456(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0016\u00bcJ\u00fcs\u00c7k\u000e\u00a7\u000e)\u0097\u001a\u00efF\u0099z,d\u00d5\u00b5&)Y\u008c\u0094\u00cdY\u00a1\u007f<Y\u00d8\u0006f6\u0098Ln\fp\u001aM\u00f4\u001e4h\u0000\u0099\n\u00d1}X#@\u00e2(E\u0005\u000e_7\u00aa\u008c\u00b0U\u00fbm\u00dd{,\u00a9#\u00ac\u0098\u00f1\u00b2\u009aP\u00e8\u0084[}@K\u00ca\u008dC;\u00aa\u00a8<iqL<\u0095";
                    var8_6 = "\u0016\u00bcJ\u00fcs\u00c7k\u000e\u00a7\u000e)\u0097\u001a\u00efF\u0099z,d\u00d5\u00b5&)Y\u008c\u0094\u00cdY\u00a1\u007f<Y\u00d8\u0006f6\u0098Ln\fp\u001aM\u00f4\u001e4h\u0000\u0099\n\u00d1}X#@\u00e2(E\u0005\u000e_7\u00aa\u008c\u00b0U\u00fbm\u00dd{,\u00a9#\u00ac\u0098\u00f1\u00b2\u009aP\u00e8\u0084[}@K\u00ca\u008dC;\u00aa\u00a8<iqL<\u0095".length();
                    var5_7 = 56;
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
                    var9_3[var7_4++] = PlayerMessageUtil.calcString_456(var10_9).intern();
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
        PlayerMessageUtil.listOfString = var9_3;
        PlayerMessageUtil.listOfString_1 = new String[4];
        PlayerMessageUtil.listOfString_2[8] = "java/lang/Boolean";
        PlayerMessageUtil.listOfString_2[9] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_262(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_456(byte[] byArray) {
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

    private static String calcString_457(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2002;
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
            PlayerMessageUtil.listOfString_1[n2] = PlayerMessageUtil.calcString_456(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_661(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerMessageUtil.calcString_457(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_741(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_663(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 24;
            case 2 -> 34;
            case 3 -> 32;
            case 4 -> 62;
            case 5 -> 12;
            case 6 -> 26;
            case 7 -> 43;
            case 8 -> 33;
            case 9 -> 0;
            case 10 -> 5;
            case 11 -> 18;
            case 12 -> 2;
            case 13 -> 53;
            case 14 -> 60;
            case 15 -> 23;
            case 16 -> 55;
            case 17 -> 47;
            case 18 -> 29;
            case 19 -> 41;
            case 20 -> 51;
            case 21 -> 3;
            case 22 -> 8;
            case 23 -> 52;
            case 24 -> 30;
            case 25 -> 56;
            case 26 -> 15;
            case 27 -> 20;
            case 28 -> 19;
            case 29 -> 35;
            case 30 -> 40;
            case 31 -> 14;
            case 32 -> 63;
            case 33 -> 38;
            case 34 -> 37;
            case 35 -> 1;
            case 36 -> 22;
            case 37 -> 6;
            case 38 -> 59;
            case 39 -> 57;
            case 40 -> 49;
            case 41 -> 45;
            case 42 -> 4;
            case 43 -> 58;
            case 44 -> 50;
            case 45 -> 21;
            case 46 -> 54;
            case 47 -> 31;
            case 48 -> 48;
            case 49 -> 25;
            case 50 -> 9;
            case 51 -> 42;
            case 52 -> 17;
            case 53 -> 13;
            case 54 -> 16;
            case 55 -> 36;
            case 56 -> 7;
            case 57 -> 28;
            case 58 -> 61;
            case 59 -> 10;
            case 60 -> 39;
            case 61 -> 27;
            case 62 -> 44;
            default -> 11;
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
        PlayerMessageUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_567() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " ciLuz<yk\u0010on,z \u0001kf*\u007fzLnb?} \u049a";
        objectArray[1] = "\u001dNI@``\u0016AX\u000f\u001dx\u0005FQF";
        objectArray[2] = "B? /4\u000b^%\"s.\u001fN&ib*\u0017H#3//\u0013]!i\u00bb";
        objectArray[3] = "ls;Devpi9\u0018\u007fb`jr\t{jfo(D\u0448";
        objectArray[4] = "Y>KAj\tE$I\u001dp\u001dU'\u0002\ft\u0015S\"XAq\u0011F \u0002\u01ba";
        objectArray[5] = "Wrn<DxWry`HwM9y~HbJH+'\u0018";
        objectArray[6] = "\u0010\u0000&L!\u0012\u000e\b<\u0003@\u0017\u000e\b?Cn\u000b";
        objectArray[7] = "P_\u0007r!e[P\u0016=@kP[\u0012g";
        objectArray[8] = Boolean.TYPE;
        PlayerMessageUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = Void.TYPE;
        PlayerMessageUtil.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "i5!<r$o7`W#p|\b+:\"|pPh<!\"r,55&`\u0000";
        objectArray[11] = "i8J~@%ie\u0016u{z8'tx\u0010qj'\u001b>Bjn[";
        objectArray[12] = "\\~T]PD\\#\bVk\u0015\u001bP\u000f\u001e\u0017\u0005`#W\u0016\u0007\u001fX\"\u001b\t\u0010t";
        objectArray[13] = "\u0011iOV\n+\u0017k\u000e=\u0241\u0012AgR\u0002Fn\u001cnU@4,\u0017p\u0006LJc\u0000lQ=";
        objectArray[14] = "&\u001a\u0006`;\u0005$\u0010@6\u0007\u022a\u001fMRf8\u0006c\u0010[azt";
        objectArray[15] = "-lU,fS'fB'W\u00dd\u0017k^6<\u0017.m\\wW";
        objectArray[16] = "\u000ec\u0007Wc9\u0004i\u0010\\R\u038b47\u0007S8rN=\rD3";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u0005dTJNW@o\u0011\u000e3S>e\u0011\r\f\n[%\u0010\u0001O:\u0005'\u0016L\u0003_E&\u001a\u000f3";
    }

    private static Class calcClass_501(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerMessageUtil.calcInt_663(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerMessageUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1503(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1504(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1505(long l, long l2) {
        int n = PlayerMessageUtil.calcInt_663(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerMessageUtil.calcClass_501(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerMessageUtil.calcClass_501(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerMessageUtil.calcField_1503(clazz3, string2, clazz2)) != null) {
                    PlayerMessageUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerMessageUtil.calcField_1504(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerMessageUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerMessageUtil.calcClass_501(543315768855699L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1503(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1504(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1505(long l, long l2) {
        int n = PlayerMessageUtil.calcInt_663(l, l2);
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
                clazz3 = PlayerMessageUtil.calcClass_501(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerMessageUtil.calcClass_501(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerMessageUtil.calcMethod_1503(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerMessageUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerMessageUtil.calcClass_501(543315768855699L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerMessageUtil.calcMethod_1504(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerMessageUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerMessageUtil.calcClass_501(543315768855699L, 0L);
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

    private static MethodHandle calcMethodHandle_501(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == 'N' || c == 'R' || c == 'B') {
                field = PlayerMessageUtil.calcField_1505(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerMessageUtil.calcMethod_1505(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_662(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerMessageUtil.calcMethodHandle_501(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_742(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerMessageUtil.class, "calcObject_661", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerMessageUtil.class, "calcObject_662", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

