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
import net.minecraft.world.item.Item;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.ItemStringsData;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class HolderUtil
extends JsonArrayUtil2<ItemStringsData> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ItemStringsData calcItemStringsData(JsonElement object) {
        long l = longValue ^ 0x4AB173A8E3C4L;
        HolderUtil holderUtil = holderUtil2;
        HolderUtil holderUtil2 = object;
        object = holderUtil;
        holderUtil2 = holderUtil2.getAsJsonObject();
        long cfr_ignored_0 = 0x3F07C322C562D5ABL ^ l;
        Item class_17922 = (Item)((Holder.class_6883)BuiltInRegistries.ITEM.method_10223(Identifier.method_12829((String)holderUtil2.get("item").getAsString())).get()).value();
        long cfr_ignored_1 = 0x1F4AFE44993ECC23L ^ l;
        int n = holderUtil2.get("color").getAsInt();
        return new ItemStringsData(class_17922, n);
    }

    public HolderUtil() {
        long l = longValue ^ 0x5DAABD8A6AA7L;
        long cfr_ignored_0 = 0x5D19CB10F2B4B55BL ^ l;
        long cfr_ignored_1 = 0x4A3EC73691AFA907L ^ l;
        super("search", "items");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                HolderUtil.longValue = VectorUtil.calcUtil3_2(-3658198229759242292L, 8750655286128562908L, MethodHandles.lookup().lookupClass()).calcLong_10(122002136343948L);
                HolderUtil.listOfObject = new Object[26];
                HolderUtil.listOfString_2 = new String[26];
                HolderUtil.doVoid_546();
                HolderUtil.map = new HashMap<K, V>(13);
                var0 = HolderUtil.longValue ^ 79401893711902L;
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
                var6_5 = "\u00b9G\u00c3\u00907\u0088\u0088\u00d1\u0094R\u00c3\u00cd\u00ec\u001ct\u00bb\u0010Y\u00b0\u00f6\u00af~\u00af\u00bd\u00b3^\u00b5@lval\u00cd";
                var8_6 = "\u00b9G\u00c3\u00907\u0088\u0088\u00d1\u0094R\u00c3\u00cd\u00ec\u001ct\u00bb\u0010Y\u00b0\u00f6\u00af~\u00af\u00bd\u00b3^\u00b5@lval\u00cd".length();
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
                    var9_3[var7_4++] = HolderUtil.calcString_432(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "O\u00c8?\u00fe\u00e9\u009a\u0007dA\u00b5!\u0011{#&{\u0010\u00ab,!F;\u0085\u007f\u00a19\u00de\u00dfP[u\u001d\u0015";
                    var8_6 = "O\u00c8?\u00fe\u00e9\u009a\u0007dA\u00b5!\u0011{#&{\u0010\u00ab,!F;\u0085\u007f\u00a19\u00de\u00dfP[u\u001d\u0015".length();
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
                    var9_3[var7_4++] = HolderUtil.calcString_432(var10_9).intern();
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
        HolderUtil.listOfString = var9_3;
        HolderUtil.listOfString_1 = new String[4];
        HolderUtil.listOfString_2[5] = "java/lang/Integer";
    }

    private static String calcString_432(byte[] byArray) {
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

    private static String calcString_433(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D94;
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
            HolderUtil.listOfString_1[n2] = HolderUtil.calcString_432(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_632(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HolderUtil.calcString_433(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_708(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_637(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 38;
            case 2 -> 58;
            case 3 -> 56;
            case 4 -> 39;
            case 5 -> 9;
            case 6 -> 25;
            case 7 -> 12;
            case 8 -> 16;
            case 9 -> 33;
            case 10 -> 50;
            case 11 -> 55;
            case 12 -> 1;
            case 13 -> 7;
            case 14 -> 28;
            case 15 -> 31;
            case 16 -> 4;
            case 17 -> 51;
            case 18 -> 61;
            case 19 -> 14;
            case 20 -> 62;
            case 21 -> 10;
            case 22 -> 20;
            case 23 -> 53;
            case 24 -> 43;
            case 25 -> 18;
            case 26 -> 29;
            case 27 -> 60;
            case 28 -> 19;
            case 29 -> 35;
            case 30 -> 6;
            case 31 -> 24;
            case 32 -> 22;
            case 33 -> 52;
            case 34 -> 5;
            case 35 -> 37;
            case 36 -> 54;
            case 37 -> 42;
            case 38 -> 17;
            case 39 -> 15;
            case 40 -> 21;
            case 41 -> 3;
            case 42 -> 30;
            case 43 -> 40;
            case 44 -> 11;
            case 45 -> 59;
            case 46 -> 36;
            case 47 -> 23;
            case 48 -> 8;
            case 49 -> 47;
            case 50 -> 45;
            case 51 -> 49;
            case 52 -> 46;
            case 53 -> 26;
            case 54 -> 57;
            case 55 -> 0;
            case 56 -> 2;
            case 57 -> 32;
            case 58 -> 41;
            case 59 -> 27;
            case 60 -> 48;
            case 61 -> 34;
            case 62 -> 44;
            default -> 13;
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
        HolderUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_546() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "!\u000bR\u0001R:-\u0003SJ\u001b21\u000bQ\u0001\u007f&-\nzCP8'\nK";
        objectArray[1] = "\u0018}\u0002]\u0003\\\u0013r\u0013\u0012~D\u0000u\u001a[";
        objectArray[2] = "#1\u0019~\u0012W#1\u000e\"\u001eX9z\u000e<\u001eM>\u000bZiM\f";
        objectArray[3] = "\u0003{QZc\r\u0003{F\u0006o\u0002\u00190F\u0018o\u0017\u001eA\u0017M8T";
        objectArray[4] = "k\u0014#\u0000|Nu\u001c9O\u001dKu\u001c:\u000f3W";
        objectArray[5] = Integer.TYPE;
        HolderUtil.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "Q,\u007f\u0007AZ]$~L\bRA,|\u0007lF]-]KLPQ7";
        objectArray[7] = "t|F\u00023\u001dt|Q^?\u0012n7Q@?\u0007iF\u0004\u0014fD>z^M-\u0007E/\n\u0014m";
        objectArray[8] = "s5jx-\u001bx:{7L\u0015s1\u007fm";
        objectArray[9] = "g\u0003%\u000b3c{\u0019'W)wk\u001alF.dm_!J,{i\u001f&\u000b do\u0004/@/b&\"6W(xo2#U5cz\u0014";
        objectArray[10] = "6c('\u0003^6c?{\u000fQ,(?e\u000fD+Yk0\\\u0004";
        objectArray[11] = "!\u0017>\u0018va=\r<Dlu-\u000ewUh}+\u000b-\u0018ed'K,_*c'\u000b=Ys:\u0019\f7Rkc\r\n7Baz:-8X`x+\u0017\u001bWwq";
        objectArray[12] = "A\u0006hB\u0014\u0002]\u001cj\u001e\u000e\u0016M\u001f!\u000f\n\u001eK\u001a{B\u000f\u001a^\u0018!\u01d8";
        objectArray[13] = "7@!\u001foP+Z#CuD;YhRqL=\\2\u001ftH(^h]";
        objectArray[14] = "P}*J;IW,9G\nH\n%/ 1\u001f\\@j\u000eiZ\u0011;9\u000buNm";
        objectArray[15] = ":\u000bQ\u001b\u001d\u0000h\u0016V$L\u001d*\"A\u007f_\n7\rU$\u001aL.\u0019\u0006\u0014\u001f\tj\u0017:";
        objectArray[16] = "\u0016@k\u001fO\u0007RB|F=\u0019@\u0003\u0019FD\u0015T\u0003b\u0015A\t@\u007f";
        objectArray[17] = "Q[\u0018=\u0005\u0003PY\u0001\u007f~@o\u0005Fu\fP_\u0000\u00031\u0002lV\u0000\u0002\u007fB\\SEFq~";
        objectArray[18] = "zE\u001d\u007f\u00133%Y_t(-$K\u0003b\u007f\u007f|\u001fX>(z>Y\t`H3|\u0018\u001f";
        objectArray[19] = "{m\u0014\u0003D\u00002/U\u0015*\u0005/j\u000b\nF7{.QW\u0011`xvS\u001dM\u001c|)T\n*[}d\u000f\u001f[\u001f\u007fsVm";
        objectArray[20] = "27)|\u0019@`*.CH]\"\u001e9\u0002AL^l$%@B32'\"K0";
        objectArray[21] = "y]D\u001c_B}\u0002C\u000b8[.A\u001c\u000bTiz\u0007LV\t>z\u0001\u0004\u001e\u0004\u000e\u007fD@\u00108\u0004#\u0005\f\u000bD\u0000|\u0002\u001bl";
        objectArray[22] = "b\u0005\r.aI5\f\u000b2[\u0446R\u0005\u0012=dJ\"W\u000f:[E2\u000eN90\n<\f\nV";
        objectArray[23] = "$Q7{\u001btuH**\"&\u001b\u0016dhP6+\u0013!,^\n\"\u0013 b\u001e:'Vdl\"";
        objectArray[24] = "\u0013(P+zwLz\n&@(B8ny|?]x^|9{SD\u0002 +x\u00114P=,G";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "W\u0013\u0015B43\u0005\u000e\u0012}e.G:\u0005?q$]4\u0014\u001fg(GsB\u00114(\u0001C\u001dCn%;";
    }

    private static Class calcClass_481(long l, long l2) {
        Class<?> clazz = null;
        int n = HolderUtil.calcInt_637(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HolderUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1443(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1444(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1445(long l, long l2) {
        int n = HolderUtil.calcInt_637(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = HolderUtil.calcClass_481(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HolderUtil.calcClass_481(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HolderUtil.calcField_1443(clazz3, string2, clazz2)) != null) {
                    HolderUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HolderUtil.calcField_1444(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HolderUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HolderUtil.calcClass_481(582774321845534L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1443(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1444(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1445(long l, long l2) {
        int n = HolderUtil.calcInt_637(l, l2);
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
                clazz3 = HolderUtil.calcClass_481(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HolderUtil.calcClass_481(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HolderUtil.calcMethod_1443(clazz, string, clazz2, n2, classArray2)) != null) {
                        HolderUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HolderUtil.calcClass_481(582774321845534L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HolderUtil.calcMethod_1444(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HolderUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HolderUtil.calcClass_481(582774321845534L, 0L);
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

    private static MethodHandle calcMethodHandle_481(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'c' || c == 'i' || c == 'e') {
                field = HolderUtil.calcField_1445(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HolderUtil.calcMethod_1445(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_633(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HolderUtil.calcMethodHandle_481(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_709(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HolderUtil.class, "calcObject_632", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HolderUtil.class, "calcObject_633", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

