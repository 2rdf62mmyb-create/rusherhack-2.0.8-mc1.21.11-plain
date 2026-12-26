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
import net.minecraft.world.entity.EntityType;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.EntityTypeStringsData;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class EntityTypeUtil
extends JsonArrayUtil2<EntityTypeStringsData> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public EntityTypeStringsData calcEntityTypeStringsData(JsonElement object) {
        long l = longValue ^ 0x393CCF4CF129L;
        EntityTypeUtil entityTypeUtil = entityTypeUtil2;
        EntityTypeUtil entityTypeUtil2 = object;
        object = entityTypeUtil;
        entityTypeUtil2 = entityTypeUtil2.getAsJsonObject();
        long cfr_ignored_0 = 0xA9A99558E75A06L ^ l;
        String string = entityTypeUtil2.get("entityType").getAsString();
        EntityType class_12992 = (EntityType)EntityType.method_5898((String)string).get();
        long cfr_ignored_1 = 0x2EDBF777E959D91L ^ l;
        int n = entityTypeUtil2.get("color").getAsInt();
        return new EntityTypeStringsData(class_12992, n);
    }

    public EntityTypeUtil() {
        long l = longValue ^ 0x37265403A80AL;
        long cfr_ignored_0 = 0x2CD2EB333292B241L ^ l;
        long cfr_ignored_1 = 0x46DF3ECF0E3C1868L ^ l;
        super("search", "entities");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                EntityTypeUtil.longValue = VectorUtil.calcUtil3_2(-8309632939028331127L, 6149948011700512292L, MethodHandles.lookup().lookupClass()).calcLong_10(59241880466946L);
                EntityTypeUtil.listOfObject = new Object[20];
                EntityTypeUtil.listOfString_2 = new String[20];
                EntityTypeUtil.doVoid_365();
                EntityTypeUtil.map = new HashMap<K, V>(13);
                var0 = EntityTypeUtil.longValue ^ 48352874415646L;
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
                var6_5 = "\u00e4\u00af\u00a9\u0010\u0005E\u0086\u0097\u00c0\u00db\u0005\u00cas\u00e0\u0094\u001d\u0010|\\x\u0091u6\u00f0Rx\u00c8\u00b6\u00d8\u00f0\u00c5Z\u0097";
                var8_6 = "\u00e4\u00af\u00a9\u0010\u0005E\u0086\u0097\u00c0\u00db\u0005\u00cas\u00e0\u0094\u001d\u0010|\\x\u0091u6\u00f0Rx\u00c8\u00b6\u00d8\u00f0\u00c5Z\u0097".length();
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
                    var9_3[var7_4++] = EntityTypeUtil.calcString_231(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u001e\u0006\u00df\u00ab\u009d\u00ab\u001dU_\u00c9;\u00ce\u00bb$R\u00f5\u00af\u00fd\u00f4m<\u00f0\u001d\u00db |\u0000\u00b92\u001d\u00c2|\u00dd\u0091\u0088D}\u00e3x\u00e6\u00a2\u00f7\u00eb\u00a6I\u00ba\u0085\u00a9\u00cd\u0004\u00de\u00bdJ\u00ec8L/";
                    var8_6 = "\u001e\u0006\u00df\u00ab\u009d\u00ab\u001dU_\u00c9;\u00ce\u00bb$R\u00f5\u00af\u00fd\u00f4m<\u00f0\u001d\u00db |\u0000\u00b92\u001d\u00c2|\u00dd\u0091\u0088D}\u00e3x\u00e6\u00a2\u00f7\u00eb\u00a6I\u00ba\u0085\u00a9\u00cd\u0004\u00de\u00bdJ\u00ec8L/".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = EntityTypeUtil.calcString_231(var10_9).intern();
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
        EntityTypeUtil.listOfString = var9_3;
        EntityTypeUtil.listOfString_1 = new String[4];
        EntityTypeUtil.listOfString[1] = "%G\u008a\u0088g5\u00c85";
        EntityTypeUtil.listOfString_2[6] = "java/lang/Integer";
    }

    private static String calcString_231(byte[] byArray) {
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

    private static String calcString_232(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x81B;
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
            EntityTypeUtil.listOfString_1[n2] = EntityTypeUtil.calcString_231(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_403(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeUtil.calcString_232(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_429(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_378(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 55;
            case 2 -> 53;
            case 3 -> 13;
            case 4 -> 56;
            case 5 -> 3;
            case 6 -> 4;
            case 7 -> 25;
            case 8 -> 58;
            case 9 -> 29;
            case 10 -> 0;
            case 11 -> 24;
            case 12 -> 14;
            case 13 -> 40;
            case 14 -> 33;
            case 15 -> 60;
            case 16 -> 12;
            case 17 -> 42;
            case 18 -> 16;
            case 19 -> 45;
            case 20 -> 49;
            case 21 -> 43;
            case 22 -> 10;
            case 23 -> 18;
            case 24 -> 27;
            case 25 -> 7;
            case 26 -> 15;
            case 27 -> 22;
            case 28 -> 41;
            case 29 -> 21;
            case 30 -> 62;
            case 31 -> 19;
            case 32 -> 9;
            case 33 -> 11;
            case 34 -> 51;
            case 35 -> 57;
            case 36 -> 38;
            case 37 -> 59;
            case 38 -> 48;
            case 39 -> 52;
            case 40 -> 39;
            case 41 -> 20;
            case 42 -> 30;
            case 43 -> 28;
            case 44 -> 46;
            case 45 -> 17;
            case 46 -> 23;
            case 47 -> 61;
            case 48 -> 50;
            case 49 -> 34;
            case 50 -> 2;
            case 51 -> 54;
            case 52 -> 47;
            case 53 -> 6;
            case 54 -> 8;
            case 55 -> 1;
            case 56 -> 44;
            case 57 -> 5;
            case 58 -> 26;
            case 59 -> 37;
            case 60 -> 35;
            case 61 -> 36;
            case 62 -> 63;
            default -> 32;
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
        EntityTypeUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_365() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "1?\u000f]h<-%\r\u0001r(=&F\u0010v ;#\u001c]s$.!F\u00ba";
        objectArray[1] = "D\u0001G\u001dj7H\tFV#?T\u0001D\u001dG+H\u0000o_h5B\u0000^";
        objectArray[2] = "tp5\u0013$%hj7O>1xi|^:9~l&\u0013?=kn|\u0451";
        objectArray[3] = "Sc-\nD\u0010Sc:VH\u001fI(:HH\nNYh\u0016\u0010@";
        objectArray[4] = "0ugprv;zv?\u000fn(}\u007fv";
        objectArray[5] = "\u007fDdu\u0012\u0016aL~:s\u0013aL}z]\u000f";
        objectArray[6] = Integer.TYPE;
        EntityTypeUtil.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "T|/uT\u0004Hf-)N\u0010Xef8J\u0018^`<uG\u0001R .>G\u0005N|-uE\u001eVc)5B_Z|/ud\u001dTm#\tC\u0017^|-5E\u0014";
        objectArray[8] = "\u00175@&g\b\u000b/Bz}\u001c\u001b,\tkz\u000f\u001diDgx\u0010\u0019)C&V\u0012\u0015*Ffq(\f.K{";
        objectArray[9] = "3Wi\u0001\u001b(?_hJR #Wj\u000164?VKM\u0016\"3L";
        objectArray[10] = "PPrp\u0018/[_c?y!PTge";
        objectArray[11] = "(5\u001ezRW}g\u001ai0\f\u007f+\u001ep\\>/gO'0Rym\u001dwJ\u0013vn\u0013\u0017\u000b\u0018\u007ff\u001af\u0001\b*/~";
        objectArray[12] = "\u001f\u0005h[\u0002'XM>QoxKC\u001eP4k\\^1Do,M\u00054K\u0015mB\u0006:+";
        objectArray[13] = "P$ R*.Z4u\u001bN0\u0006)M\\-nTn#[s>QU";
        objectArray[14] = "R\u0012X~g!AI\u001f\u0017\u03c3H\b\u0011ZgixOY\fm\u0004qL\u0015\f.m*R\u0010_\u0017";
        objectArray[15] = "+v%\u000b\u0011\u007fl>s\u0001| \u007f0S\u0000=)nL&\u0002\u00112+}|\u0002\u0005v\u0012";
        objectArray[16] = "*\u0018\t}8{n\u0005S4T0\u0017AY?7|m\u0000V<9\u001c,\u0011\bf4fm\u001e\u000bhT";
        objectArray[17] = "\";v\u0018\u000e^y19W1I\u001ff-\u001cR\u0005e'\"\u001f\\e$6|EQ\u001fe9\u007fK1";
        objectArray[18] = "CcgG\u0017;G{9\u001du/\u0010y\u0003C\u001ez\u001eey\u0002\u0011y\u0010\u0005:BJ0\u00105}\n\u001c:}";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "`\f~67n'D(<Z14J\b=\u0018%>P\u0006,832JAx<:fT:|$d<6";
    }

    private static Class calcClass_324(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeUtil.calcInt_378(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_972(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_973(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_974(long l, long l2) {
        int n = EntityTypeUtil.calcInt_378(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeUtil.calcClass_324(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeUtil.calcClass_324(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeUtil.calcField_972(clazz3, string2, clazz2)) != null) {
                    EntityTypeUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeUtil.calcField_973(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeUtil.calcClass_324(768062616381146L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_972(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_973(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_974(long l, long l2) {
        int n = EntityTypeUtil.calcInt_378(l, l2);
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
                clazz3 = EntityTypeUtil.calcClass_324(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeUtil.calcClass_324(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeUtil.calcMethod_972(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeUtil.calcClass_324(768062616381146L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeUtil.calcMethod_973(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeUtil.calcClass_324(768062616381146L, 0L);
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

    private static MethodHandle calcMethodHandle_324(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == '\u00fe' || c == '\u00f4' || c == '\u00e6') {
                field = EntityTypeUtil.calcField_974(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeUtil.calcMethod_974(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_404(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeUtil.calcMethodHandle_324(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_430(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeUtil.class, "calcObject_403", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeUtil.class, "calcObject_404", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

