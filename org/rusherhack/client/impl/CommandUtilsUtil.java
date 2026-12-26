/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.BlockStringsData2;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class CommandUtilsUtil
extends JsonArrayUtil2<BlockStringsData2> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CommandUtilsUtil() {
        long l = longValue ^ 0x3D82092EE864L;
        long cfr_ignored_0 = 0x791129AA9F80E52CL ^ l;
        long cfr_ignored_1 = 0x1455919E3602C65EL ^ l;
        super("search", "blocks");
    }

    public BlockStringsData2 calcBlockStringsData2(JsonElement object) {
        long l = longValue ^ 0x728FBCF760CFL;
        CommandUtilsUtil commandUtilsUtil = commandUtilsUtil2;
        CommandUtilsUtil commandUtilsUtil2 = object;
        object = commandUtilsUtil;
        commandUtilsUtil2 = commandUtilsUtil2.getAsJsonObject();
        long cfr_ignored_0 = 0x4BC94AE71A3EF475L ^ l;
        Block class_22482 = (Block)((Holder.class_6883)BuiltInRegistries.BLOCK.method_10223(Identifier.method_12829((String)commandUtilsUtil2.get("block").getAsString())).get()).value();
        long cfr_ignored_1 = 0xEA84E96E25DF554L ^ l;
        int n = commandUtilsUtil2.get("color").getAsInt();
        return new BlockStringsData2(class_22482, n);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CommandUtilsUtil.longValue = VectorUtil.calcUtil3_2(209887330376035594L, -4512169486411261886L, MethodHandles.lookup().lookupClass()).calcLong_10(50406942039880L);
                CommandUtilsUtil.listOfObject = new Object[26];
                CommandUtilsUtil.listOfString_2 = new String[26];
                CommandUtilsUtil.doVoid_776();
                CommandUtilsUtil.map = new HashMap<K, V>(13);
                var0 = CommandUtilsUtil.longValue ^ 23136903806568L;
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
                var6_5 = "M}\u00d6\u00a6'#\u009b\u0001\u00b1v_\u0014\u0007^\u00ab\u00dc\u0010\u00d5C\u00ed\u00dc\u0081\u00bd\u00beVm~\u009dS\u0011\u00fe\u00a4\u00e2";
                var8_6 = "M}\u00d6\u00a6'#\u009b\u0001\u00b1v_\u0014\u0007^\u00ab\u00dc\u0010\u00d5C\u00ed\u00dc\u0081\u00bd\u00beVm~\u009dS\u0011\u00fe\u00a4\u00e2".length();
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
                    var9_3[var7_4++] = CommandUtilsUtil.calcString_727(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "O\u00a5V\u00ff\u00bc\u0016\u001d\u0084\u0017\u00d6\u00d6\u00b1 \u0003\u001e\u0096\u0010\u00f3Hs\u00a0\u00ea_I\u00f2\u00a93\u0091\"&\u00f0\r\u0010";
                    var8_6 = "O\u00a5V\u00ff\u00bc\u0016\u001d\u0084\u0017\u00d6\u00d6\u00b1 \u0003\u001e\u0096\u0010\u00f3Hs\u00a0\u00ea_I\u00f2\u00a93\u0091\"&\u00f0\r\u0010".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = CommandUtilsUtil.calcString_727(var10_9).intern();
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
        CommandUtilsUtil.listOfString = var9_3;
        CommandUtilsUtil.listOfString_1 = new String[4];
        CommandUtilsUtil.listOfString[2] = "U\u0095Z\u00e2\u00dd?\u00b2P";
        CommandUtilsUtil.listOfString_2[6] = "java/lang/Integer";
    }

    private static String calcString_727(byte[] byArray) {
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

    private static String calcString_728(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6EAE;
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
            CommandUtilsUtil.listOfString_1[n2] = CommandUtilsUtil.calcString_727(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_943(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandUtilsUtil.calcString_728(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1069(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_941(long l, long l2) {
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
            case 0 -> 49;
            case 1 -> 16;
            case 2 -> 55;
            case 3 -> 22;
            case 4 -> 23;
            case 5 -> 56;
            case 6 -> 10;
            case 7 -> 21;
            case 8 -> 62;
            case 9 -> 36;
            case 10 -> 40;
            case 11 -> 61;
            case 12 -> 6;
            case 13 -> 52;
            case 14 -> 35;
            case 15 -> 29;
            case 16 -> 51;
            case 17 -> 26;
            case 18 -> 38;
            case 19 -> 12;
            case 20 -> 63;
            case 21 -> 28;
            case 22 -> 30;
            case 23 -> 43;
            case 24 -> 15;
            case 25 -> 53;
            case 26 -> 2;
            case 27 -> 24;
            case 28 -> 20;
            case 29 -> 18;
            case 30 -> 27;
            case 31 -> 33;
            case 32 -> 14;
            case 33 -> 39;
            case 34 -> 25;
            case 35 -> 4;
            case 36 -> 1;
            case 37 -> 44;
            case 38 -> 34;
            case 39 -> 17;
            case 40 -> 9;
            case 41 -> 7;
            case 42 -> 11;
            case 43 -> 60;
            case 44 -> 19;
            case 45 -> 50;
            case 46 -> 8;
            case 47 -> 32;
            case 48 -> 37;
            case 49 -> 0;
            case 50 -> 3;
            case 51 -> 41;
            case 52 -> 5;
            case 53 -> 58;
            case 54 -> 42;
            case 55 -> 47;
            case 56 -> 46;
            case 57 -> 59;
            case 58 -> 57;
            case 59 -> 54;
            case 60 -> 45;
            case 61 -> 13;
            case 62 -> 31;
            default -> 48;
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
        CommandUtilsUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_776() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I{%upgUa')jsEbl8m`C'#5k\u007fG}+4l<gg+6cfOf,";
        objectArray[1] = "CY\u0003\u000e@\u001eHV\u0012A=\u0006[Q\u001b\b";
        objectArray[2] = "\u001b}U\u007f\u00011\u0017uT4H9\u000b}V\u007f,-\u0017|}=\u00033\u001d|L";
        objectArray[3] = "b|_*gYb|HvkVx7HhkC\u007fF\u001c=8\u0002";
        objectArray[4] = "\u0014'#jC\u0014\u0014'46O\u001b\u000el4(O\u000e\t\u001de}\u0018M";
        objectArray[5] = "\u007f4\u001c\u0014z\u001ba<\u0006[\u001b\u001ea<\u0005\u001b5\u0002";
        objectArray[6] = Integer.TYPE;
        CommandUtilsUtil.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "~@f\u0011zM~@qMvBd\u000bqSvWcz%\u0006%\u0017";
        objectArray[8] = "`t\\\u0005\u000f3|n^Y\u0015'lm\u0015H\u00124j(XD\u0010+nh_\u0005>)bkZE\u0019\u0013{oWX";
        objectArray[9] = "xd_\u0006\txtl^M@phd\\\u0006$dte}J\u0004rx\u007f";
        objectArray[10] = "\u001cMK|.^\u001cM\\ \"Q\u0006\u0006\\>\"D\u0001w\tj{\u0007VKS30D-\u001e\u0007jp";
        objectArray[11] = ":l\u0011/l}1c\u0000`\rs:h\u0004:";
        objectArray[12] = "+K3\u0010t\u00157Q1Ln\u0001'Rz]j\t!W \u0010o\r4Uz\u039a";
        objectArray[13] = "&+\u0001F|}:1\u0003\u001afi*2H\u000bba,7\u0012Fge95H\u040c";
        objectArray[14] = "qq0P[^- lH\"\f)),}\u0019[\u007fLd\u001bAWrr%I\u001c\u0000N";
        objectArray[15] = "y{\u0003'!_.=\t_1noiCd S|3R_g\u0004o8\u0004bt^~\u0003";
        objectArray[16] = "sk[=\u0002\ftaM2:_'fuyaL0{Zm:J `\u0007?\u0007Yzq<";
        objectArray[17] = "\u0011\u001fe\u0019\u0014lX@k\u000f(hG\u0000\u0006D\u0019d\u001a@8\u0005K9M|";
        objectArray[18] = "HWO^7A\u0015Z\\N\u000e\u0469x\bTE1\bD\u000f^S>0IR\u0019\u00133KE\u000fBY\u000e";
        objectArray[19] = "PZ=\u0013dQ\u0007[;\u001b\u001aX\u0007@0\u0010vjS\u0004jM!=PC6\u0014\u007fCU\u0007h\u0005\u001a\u0006\t_=KqOVQ+w";
        objectArray[20] = "b\u0014]NCee\u001eKA{66\u0019s\n:?'e\u0006\u0010\u00154b\u0014@\u0000Da[";
        objectArray[21] = "\u0010Y\u0003w=\u0019\u0015\u001d]fX\u0002GZ\u0005s40\u0013\u001cU.igPL\u001f/eZC\u0016\u000e\u0014b\u0018LE\u0000jg\\\u0012Te";
        objectArray[22] = "]Vk8=Q\u001cZszLC\u0001Zu&\u001b\u0011Y\u000e.wL\u0017\u0006Zu4 @\u0007\\}";
        objectArray[23] = "\u0001zh2d8D)l1\u001at?:c(!e\u0002)99\u001a\"U:2o'1\u000f+\t";
        objectArray[24] = "F#C!(M\u0005\"NaJO\u0015n,f ZC/\u0011uzKx+]{u\u0018D,Wmz ";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "s\u0007,\u0006Y1t\r:\tab'\n\u0002B#v-\u0010\fS\u0003`!\nK\u0007Pbw\u0014&DQo7v";
    }

    private static Class calcClass_687(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandUtilsUtil.calcInt_941(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandUtilsUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2061(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2062(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2063(long l, long l2) {
        int n = CommandUtilsUtil.calcInt_941(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandUtilsUtil.calcClass_687(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandUtilsUtil.calcClass_687(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandUtilsUtil.calcField_2061(clazz3, string2, clazz2)) != null) {
                    CommandUtilsUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandUtilsUtil.calcField_2062(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandUtilsUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandUtilsUtil.calcClass_687(839454593609904L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2061(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2062(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2063(long l, long l2) {
        int n = CommandUtilsUtil.calcInt_941(l, l2);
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
                clazz3 = CommandUtilsUtil.calcClass_687(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandUtilsUtil.calcClass_687(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandUtilsUtil.calcMethod_2061(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandUtilsUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandUtilsUtil.calcClass_687(839454593609904L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandUtilsUtil.calcMethod_2062(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandUtilsUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandUtilsUtil.calcClass_687(839454593609904L, 0L);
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

    private static MethodHandle calcMethodHandle_687(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ed' || c == '\u00c3' || c == '\u00a3' || c == 'z') {
                field = CommandUtilsUtil.calcField_2063(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandUtilsUtil.calcMethod_2063(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_944(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandUtilsUtil.calcMethodHandle_687(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1070(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandUtilsUtil.class, "calcObject_943", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandUtilsUtil.class, "calcObject_944", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

