/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class BlockStringsData2
extends Record
implements JsonSerializable {
    private final int intValue;
    private final Block Block;
    private static final long longValue = VectorUtil.calcUtil3_2(-6107231812638084707L, -3518145674084214676L, MethodHandles.lookup().lookupClass()).calcLong_10(112815937615495L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{BlockStringsData2.class, "\u04df;\u02e3", "Block", "intValue"}, this);
    }

    public boolean calcBool_126(JsonElement object) {
        BlockStringsData2 blockStringsData2 = blockStringsData22;
        BlockStringsData2 blockStringsData22 = object;
        object = blockStringsData2;
        return (3 & 4) != 0;
    }

    public int getInt_86() {
        long l = longValue ^ 0x7A55B102A748L;
        return this.intValue;
    }

    public Block getclass_2248() {
        long l = longValue ^ 0x25AF4DFFA94AL;
        return this.Block;
    }

    @Override
    public final boolean equals(Object object) {
        BlockStringsData2 blockStringsData2 = object2;
        Object object2 = object;
        object = blockStringsData2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{BlockStringsData2.class, "\u04df;\u02e3", "Block", "intValue"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{BlockStringsData2.class, "\u04df;\u02e3", "Block", "intValue"}, this);
    }

    public BlockStringsData2(Block class_22482, int n) {
        BlockStringsData2 blockStringsData2;
        int n2 = n;
        BlockStringsData2 blockStringsData22 = blockStringsData2 = this;
        blockStringsData22.Block = class_22482;
        blockStringsData22.intValue = n2;
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x5904BD310C72L;
        BlockStringsData2 blockStringsData2 = blockStringsData22;
        BlockStringsData2 blockStringsData22 = new JsonObject();
        long cfr_ignored_0 = 0x43C3AAFF49A6B0CDL ^ l;
        BlockStringsData2 blockStringsData23 = blockStringsData22;
        long cfr_ignored_1 = 0x32A99B5BDBC31EF8L ^ l;
        blockStringsData23.addProperty("block", BuiltInRegistries.BLOCK.method_10221((Object)blockStringsData2.Block).toString());
        blockStringsData23.addProperty(ElementBase.calcString_82("w*x*f"), blockStringsData2.intValue);
        return blockStringsData23;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[28];
        listOfString_2 = new String[28];
        BlockStringsData2.doVoid_910();
        map = new HashMap(13);
        long l = longValue ^ 0x1862B8C98325L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00a9\u00e7\t\u00bd\u00d1\u00db \u008a!T\u00baz\u00b7\u00f74\u00dd\u00105\u00c2]\u00c1:.\u00db\u00c8\u0085(\u008f?\u00c6x\u00c6\u00a0";
        int n2 = "\u00a9\u00e7\t\u00bd\u00d1\u00db \u008a!T\u00baz\u00b7\u00f74\u00dd\u00105\u00c2]\u00c1:.\u00db\u00c8\u0085(\u008f?\u00c6x\u00c6\u00a0".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BlockStringsData2.calcString_901(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                BlockStringsData2.listOfString_2[1] = "java/lang/Integer";
                BlockStringsData2.listOfString_2[4] = "java/lang/Boolean";
                BlockStringsData2.listOfString_2[11] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_901(byte[] byArray) {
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

    private static String calcString_902(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4FD4;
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
            BlockStringsData2.listOfString_1[n2] = BlockStringsData2.calcString_901(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1128(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockStringsData2.calcString_902(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1285(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1122(long l, long l2) {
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
            case 1 -> 21;
            case 2 -> 57;
            case 3 -> 11;
            case 4 -> 12;
            case 5 -> 35;
            case 6 -> 43;
            case 7 -> 39;
            case 8 -> 15;
            case 9 -> 26;
            case 10 -> 60;
            case 11 -> 63;
            case 12 -> 28;
            case 13 -> 5;
            case 14 -> 48;
            case 15 -> 23;
            case 16 -> 59;
            case 17 -> 4;
            case 18 -> 50;
            case 19 -> 42;
            case 20 -> 14;
            case 21 -> 24;
            case 22 -> 3;
            case 23 -> 13;
            case 24 -> 2;
            case 25 -> 27;
            case 26 -> 30;
            case 27 -> 55;
            case 28 -> 56;
            case 29 -> 0;
            case 30 -> 6;
            case 31 -> 29;
            case 32 -> 38;
            case 33 -> 47;
            case 34 -> 37;
            case 35 -> 45;
            case 36 -> 40;
            case 37 -> 1;
            case 38 -> 61;
            case 39 -> 25;
            case 40 -> 32;
            case 41 -> 8;
            case 42 -> 49;
            case 43 -> 9;
            case 44 -> 36;
            case 45 -> 17;
            case 46 -> 20;
            case 47 -> 62;
            case 48 -> 46;
            case 49 -> 7;
            case 50 -> 34;
            case 51 -> 52;
            case 52 -> 41;
            case 53 -> 44;
            case 54 -> 19;
            case 55 -> 51;
            case 56 -> 54;
            case 57 -> 31;
            case 58 -> 22;
            case 59 -> 58;
            case 60 -> 18;
            case 61 -> 16;
            case 62 -> 53;
            default -> 33;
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
        BlockStringsData2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_910() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " \\1%/f<F3y5r,Exh1z*@\"%4~?Bx\u046f";
        objectArray[1] = Integer.TYPE;
        BlockStringsData2.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "z\u00134\u0018Q@z\u0013#D]O`X#Z]Zg)r\u0004\b\u0011";
        objectArray[3] = "a|#6\u000e$mt\"}G,q| 6#8m}\u000bt\f&g}:";
        objectArray[4] = Boolean.TYPE;
        BlockStringsData2.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "?]/PL\\?]8\f@S%\u00168\u0012@F\"glG\u0013\u0007";
        objectArray[6] = "BQlKxLI^}\u0004\u0019BBUy^";
        objectArray[7] = "h\u0011vo2dh\u0011a3>krZa->~u+0xi=";
        objectArray[8] = "\u0019#\u00185Ex\u0015+\u0019~\fp\t#\u001b5hd\u0015\":yHr\u00198";
        objectArray[9] = "/Z\u0016\u001dM\b$U\u0007R0\u00107R\u000e\u001b";
        objectArray[10] = "^;\u000f'AeU4\u001eh!|Y8\u001c4";
        objectArray[11] = Void.TYPE;
        BlockStringsData2.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "eqcq~un~r>\u0019w{uru\"";
        objectArray[13] = "+&\b\u001fN>+&\u001fCB11m\u001f]B$6\u001cK\b\u0011d";
        objectArray[14] = "=\u0007Qu\u001f%!\u001dS)\u000511\u001e\u00188\u000197\u001bBu\f ;[C2C\u0015>\u0010[>\u0003$\u0010\u0014E>";
        objectArray[15] = "a^4F\u0014=}D6\u001a\u000e)mG}\u000b\n!kB'F\u00078g\u0002!\r\b,k^},\u0014)ya<\f\u0003";
        objectArray[16] = "@\u0019\u0016f3<\u0019\nWhU!\u0016\u001fMd9\u0013B[\u00179lDG\u000f\\gh\u007f\u0015\u0003\u0010\u007fUx\u0004\b\u0014c(<\u0007\u000eF\u0003";
        objectArray[17] = "y\"*=ys#51V\u038a\u001a%.b01dyu33A";
        objectArray[18] = "Ul\u0012\u001bA/\u0000h\u0014\u00179;\u0007?w\f^*\u0006)S\u00079l\b>T\u0007]m\u00000_v\u0006o\u0015-I\u001c\u0006-\r>/F\u0000,[)IOT0TS";
        objectArray[19] = "H\t#>\boD\u0013o>3h\u0011\u0017#jtxx\u0001:x\n&\u0019\u0012&x3&\u0002\u000eg<J*\u0018Bg\u0007";
        objectArray[20] = "Xg\u0011E>Y\u0002p\n.\u041b0\u0004kYHvNX0\bK\u0006\u000b\u0004p\n^{T\u000fu\u0004.";
        objectArray[21] = "M~^\u0007&&\u0017iEl\u02f5OYvXU..JjX";
        objectArray[22] = ">udK\u0019^db\u007f \u04f67az`]@E=$b\u0019";
        objectArray[23] = "tK#\u00150Xu\u0011*\\NL$\u001c?\u000b\u0019\u001e|HdZN\u0019?J>\u00016@,\u000b0";
        objectArray[24] = "Sg%D\"p\u0006c#HZd\u00014@S=u\u0000\"dXZ3\u000e5cX>2\u0006;h)dn\u0000#iMef\u000e(\u0018\u0019cs]\"~\u00107oRX";
        objectArray[25] = "\b\t?rJ0[\f`w+-a^;zPp\u0005_3t[\u0001_\u00035lZe^\u000b;g+";
        objectArray[26] = "\u0012wsEU]\u001bz \\h\u0017{4.T\u0013J\u001f5&Z\u0018;Ei B\u0019_Da.Ih";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "\u001c(Yz2)X+_(R(G\fN932OW\f ?/Q3\r(1$ ";
    }

    private static Class calcClass_812(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockStringsData2.calcInt_1122(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockStringsData2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2436(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2437(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2438(long l, long l2) {
        int n = BlockStringsData2.calcInt_1122(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockStringsData2.calcClass_812(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockStringsData2.calcClass_812(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockStringsData2.calcField_2436(clazz3, string2, clazz2)) != null) {
                    BlockStringsData2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockStringsData2.calcField_2437(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockStringsData2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockStringsData2.calcClass_812(445624657570721L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2436(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2437(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2438(long l, long l2) {
        int n = BlockStringsData2.calcInt_1122(l, l2);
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
                clazz3 = BlockStringsData2.calcClass_812(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockStringsData2.calcClass_812(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockStringsData2.calcMethod_2436(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockStringsData2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockStringsData2.calcClass_812(445624657570721L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockStringsData2.calcMethod_2437(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockStringsData2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockStringsData2.calcClass_812(445624657570721L, 0L);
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

    private static MethodHandle calcMethodHandle_812(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d5' || c == 'a' || c == 'A' || c == '\u00f2') {
                field = BlockStringsData2.calcField_2438(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockStringsData2.calcMethod_2438(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1129(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockStringsData2.calcMethodHandle_812(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1286(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockStringsData2.class, "calcObject_1128", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockStringsData2.class, "calcObject_1129", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

