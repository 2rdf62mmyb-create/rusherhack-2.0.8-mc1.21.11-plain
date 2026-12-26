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
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class ItemStringsData
extends Record
implements JsonSerializable {
    private final int intValue;
    private final Item Item;
    private static final long longValue = VectorUtil.calcUtil3_2(151477530104112770L, 6463703150462752292L, MethodHandles.lookup().lookupClass()).calcLong_10(116041637772789L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ItemStringsData(Item class_17922, int n) {
        ItemStringsData itemStringsData;
        int n2 = n;
        ItemStringsData itemStringsData2 = itemStringsData = this;
        itemStringsData2.Item = class_17922;
        itemStringsData2.intValue = n2;
    }

    public Item getclass_1792() {
        long l = longValue ^ 0xFA27448F336L;
        ItemStringsData itemStringsData = this;
        return itemStringsData.Item;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ItemStringsData.class, "\u049c;\u01e6", "Item", "intValue"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ItemStringsData.class, "\u049c;\u01e6", "Item", "intValue"}, this);
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x7076F2B04263L;
        ItemStringsData itemStringsData = itemStringsData2;
        ItemStringsData itemStringsData2 = new JsonObject();
        long cfr_ignored_0 = 0x4F275C2987A1BB22L ^ l;
        ItemStringsData itemStringsData3 = itemStringsData2;
        long cfr_ignored_1 = 0x5FAE173A14A3DA19L ^ l;
        ItemStringsData itemStringsData4 = itemStringsData;
        itemStringsData3.addProperty("item", BuiltInRegistries.ITEM.method_10221((Object)itemStringsData4.Item).toString());
        itemStringsData3.addProperty(ContextAction.calcString_94("\u0012F\u001dF\u0003"), itemStringsData.intValue);
        return itemStringsData3;
    }

    public boolean calcBool_12(JsonElement object) {
        ItemStringsData itemStringsData = itemStringsData2;
        ItemStringsData itemStringsData2 = object;
        object = itemStringsData;
        return (3 & 4) != 0;
    }

    public int getInt_34() {
        long l = longValue ^ 0x526FCEB2DFD4L;
        return this.intValue;
    }

    @Override
    public final boolean equals(Object object) {
        ItemStringsData itemStringsData = object2;
        Object object2 = object;
        object = itemStringsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ItemStringsData.class, "\u049c;\u01e6", "Item", "intValue"}, object, object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[28];
        listOfString_2 = new String[28];
        ItemStringsData.doVoid_279();
        map = new HashMap(13);
        long l = longValue ^ 0x6BD9A6744C7BL;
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
        String string = "2\u00cd\u008fx\u0006\u008e\u001e\u00d5D:\u008d\u00d0e\u0095K+\u00105\u008d`\u0005c\u00e3b\u007f\u00eb\b*\u00c64\u0085\u000f\u00a5";
        int n2 = "2\u00cd\u008fx\u0006\u008e\u001e\u00d5D:\u008d\u00d0e\u0095K+\u00105\u008d`\u0005c\u00e3b\u007f\u00eb\b*\u00c64\u0085\u000f\u00a5".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ItemStringsData.calcString_181(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ItemStringsData.listOfString_2[2] = "java/lang/Boolean";
                ItemStringsData.listOfString_2[9] = "java/lang/Void";
                ItemStringsData.listOfString_2[11] = "java/lang/Integer";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_181(byte[] byArray) {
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

    private static String calcString_182(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1863;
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
            ItemStringsData.listOfString_1[n2] = ItemStringsData.calcString_181(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_325(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemStringsData.calcString_182(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_344(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_303(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 58;
            case 2 -> 56;
            case 3 -> 42;
            case 4 -> 49;
            case 5 -> 28;
            case 6 -> 12;
            case 7 -> 4;
            case 8 -> 0;
            case 9 -> 62;
            case 10 -> 51;
            case 11 -> 46;
            case 12 -> 50;
            case 13 -> 21;
            case 14 -> 17;
            case 15 -> 19;
            case 16 -> 5;
            case 17 -> 57;
            case 18 -> 26;
            case 19 -> 29;
            case 20 -> 13;
            case 21 -> 39;
            case 22 -> 25;
            case 23 -> 3;
            case 24 -> 33;
            case 25 -> 27;
            case 26 -> 24;
            case 27 -> 63;
            case 28 -> 20;
            case 29 -> 22;
            case 30 -> 44;
            case 31 -> 60;
            case 32 -> 45;
            case 33 -> 16;
            case 34 -> 23;
            case 35 -> 35;
            case 36 -> 1;
            case 37 -> 52;
            case 38 -> 34;
            case 39 -> 61;
            case 40 -> 31;
            case 41 -> 40;
            case 42 -> 11;
            case 43 -> 37;
            case 44 -> 53;
            case 45 -> 7;
            case 46 -> 18;
            case 47 -> 2;
            case 48 -> 8;
            case 49 -> 55;
            case 50 -> 47;
            case 51 -> 38;
            case 52 -> 15;
            case 53 -> 9;
            case 54 -> 10;
            case 55 -> 6;
            case 56 -> 43;
            case 57 -> 41;
            case 58 -> 48;
            case 59 -> 14;
            case 60 -> 54;
            case 61 -> 32;
            case 62 -> 59;
            default -> 36;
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
        ItemStringsData.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_279() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0011q\"\"c\u000f\rk ~y\u001b\u001dhko}\u0013\u001bm1\"x\u0017\u000eok`";
        objectArray[1] = "1\u0003/[^e=\u000b.\u0010\u0017m!\u0003,[sy=\u0002\u0007\u0019\\g7\u00026";
        objectArray[2] = Boolean.TYPE;
        ItemStringsData.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "{9Yl\u0016J{9N0\u001aEarN.\u001aPf\u0003\u001a{I\u0011";
        objectArray[4] = "Q\u0000xBFtZ\u000fi\r'zQ\u0004mW";
        objectArray[5] = "|\u001a\u001dRd\f|\u001a\n\u000eh\u0003fQ\n\u0010h\u0016a [E?U";
        objectArray[6] = "-\u0010?8\f6!\u0018>sE>=\u0010<8!*!\u0011\u001dt\u0001<-\u000b";
        objectArray[7] = "Eu~p\u0006'Nzo?{?]}fv";
        objectArray[8] = "K\u007foKTH@p~\u00044QL||X";
        objectArray[9] = Void.TYPE;
        ItemStringsData.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "]\u007f\u0007i?\u0012Vp\u0016&X\u0010C{\u0016mc";
        objectArray[11] = Integer.TYPE;
        ItemStringsData.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "!\u001c,_\u001d =\u0006.\u0003\u00074-\u0005e\u0012\u0003<+\u0000?_\u000e%'@>\u0005\u00069=@\u0002\u0005\n8\u001b\u001a\"\u001d\u001c";
        objectArray[13] = "\u0006C\u0010\u0004t=\u001aY\u0012Xn)\nZYIj!\f_\u0003\u0004g8\u0000\u001f\u0002C(?\u0000_\u0013Eqf\n^\u0019^c0\u001d\u001f4Eh<\fI\u0003ke<\u0000^\u0019";
        objectArray[14] = ".4em\u0005s.4r1\t|4\u007fr/\ti3\u000e&zZ)";
        objectArray[15] = "i\u0018*;\u0012\u0019i\u0018=g\u001e\u0016sS=y\u001e\u0003t\"o\"FB";
        objectArray[16] = "*k\u0013\u007fxV/p\u0001\u007f\u0016]}|\u0010|zo)8J!/8+?\u0019&uYbf\u001er\u0016\u0003a}\u0000`q\u0004uy\u000b\u001b";
        objectArray[17] = "\u001f\u001f[\u000b<~\u0006\u001cDd\u0220\u0019F@X\u00041%\u0018\u0011NY^";
        objectArray[18] = "\nC'xmt\u0013@8\u0017\u037d\u0013S\u001c$w`/\rM2*\u000f*\u0016Djoe}\u0007\\6\u0017";
        objectArray[19] = "/\tw\u001cM\tw\u000f,\f}[\u007f\u0018\u0017\u001c\u001aJ~\u000e3\u0017}\u000fs\r~\u001f\fX\u007fJ2f@Ti\u001fw\u0019\u0006\b*\u0013OX\u0001Jb\u000fu\u0003\u001b\rlt";
        objectArray[20] = "+3\rA\b9jg\u000f\\n }<\u0015T)0\u0014hP\u0004\u0004nk5\u0013ES^+3\rA\b9jg\u000f\\n";
        objectArray[21] = "iE/\u0015ddpF0z\u01e8\u00039\u001an\u00106|dY/G";
        objectArray[22] = "u\"6od\\=; n\r\u000eEm)/<[4:%hp\"x00gtS/<w+\r";
        objectArray[23] = "w&Rl!Y\"+V9\u0018]\u007f \u000feO\u000f'tT9\u0018\tu.\u000fgv\fn<\u000f";
        objectArray[24] = "k\u001c|JN=%\u0017=SvkZ\u0011-PG>+F!\u0017\u000bGgL4\u0018\u000f60@sTv";
        objectArray[25] = "VZMla\u0005OYR\u0003\u0497b_X\f<|Z\b\u0007@c";
        objectArray[26] = "\u000fo<T\u000eGWigD>\u0015_~\\TY\u0004^hx_>ASk5WO\u0016_,y.\u0003\u001cJ#}_T\u0010\ro\u0004\u0010B\u0004Bi>KXCL\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "x0Ci)*\u007f$GbR1$\u001aBc3+,A\u0003y+|:0Tul0C";
    }

    private static Class calcClass_267(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStringsData.calcInt_303(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStringsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_801(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_802(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_803(long l, long l2) {
        int n = ItemStringsData.calcInt_303(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStringsData.calcClass_267(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStringsData.calcClass_267(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStringsData.calcField_801(clazz3, string2, clazz2)) != null) {
                    ItemStringsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStringsData.calcField_802(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStringsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStringsData.calcClass_267(325223406130006L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_801(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_802(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_803(long l, long l2) {
        int n = ItemStringsData.calcInt_303(l, l2);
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
                clazz3 = ItemStringsData.calcClass_267(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStringsData.calcClass_267(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStringsData.calcMethod_801(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStringsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStringsData.calcClass_267(325223406130006L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStringsData.calcMethod_802(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStringsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStringsData.calcClass_267(325223406130006L, 0L);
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

    private static MethodHandle calcMethodHandle_267(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'D' || c == 'H' || c == 'L' || c == 's') {
                field = ItemStringsData.calcField_803(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStringsData.calcMethod_803(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_326(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStringsData.calcMethodHandle_267(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_345(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStringsData.class, "calcObject_325", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemStringsData.class, "calcObject_326", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

