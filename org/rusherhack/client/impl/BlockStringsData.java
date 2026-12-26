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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class BlockStringsData
extends Record
implements JsonSerializable {
    private final Block Block;
    private static String[] listOfString;
    private static final long longValue;
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    public BlockStringsData(Block object) {
        BlockStringsData blockStringsData = blockStringsData2;
        BlockStringsData blockStringsData2 = object;
        object = blockStringsData;
        object.Block = blockStringsData2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{BlockStringsData.class, "\u025a", "Block"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{BlockStringsData.class, "\u025a", "Block"}, this);
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x5E3B630A6517L;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(Animation.calcString_1176(string), BuiltInRegistries.BLOCK.method_10221((Object)this.Block).toString());
        return jsonObject;
    }

    public boolean calcBool_111(JsonElement object) {
        BlockStringsData blockStringsData = blockStringsData2;
        BlockStringsData blockStringsData2 = object;
        object = blockStringsData;
        return 5 >> 3;
    }

    public Block getclass_2248() {
        long l = longValue ^ 0x32D63560F94L;
        return this.Block;
    }

    @Override
    public final boolean equals(Object object) {
        BlockStringsData blockStringsData = object2;
        Object object2 = object;
        object = blockStringsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{BlockStringsData.class, "\u025a", "Block"}, object, object2);
    }

    public static void setStringArray_19(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_19() {
        return listOfString;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-825633321788026618L, -6693215744054087112L, MethodHandles.lookup().lookupClass()).calcLong_10(187233747745892L);
        long l = longValue ^ 0x3FF358F30DA9L;
        listOfObject = new Object[24];
        listOfString_1 = new String[24];
        BlockStringsData.doVoid_801();
        if (BlockStringsData.getStringArray_19() == null) {
            BlockStringsData.setStringArray_19(new String[2]);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0018\u001dx?5\u00ed\u00de\u0089".getBytes("ISO-8859-1"));
                string = BlockStringsData.calcString_763(byArray3).intern();
                BlockStringsData.listOfString_1[2] = "java/lang/Boolean";
                BlockStringsData.listOfString_1[6] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_763(byte[] byArray) {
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

    private static int calcInt_975(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 47;
            case 2 -> 8;
            case 3 -> 58;
            case 4 -> 0;
            case 5 -> 13;
            case 6 -> 26;
            case 7 -> 2;
            case 8 -> 9;
            case 9 -> 20;
            case 10 -> 49;
            case 11 -> 30;
            case 12 -> 3;
            case 13 -> 44;
            case 14 -> 45;
            case 15 -> 5;
            case 16 -> 38;
            case 17 -> 56;
            case 18 -> 21;
            case 19 -> 34;
            case 20 -> 17;
            case 21 -> 33;
            case 22 -> 54;
            case 23 -> 22;
            case 24 -> 43;
            case 25 -> 7;
            case 26 -> 41;
            case 27 -> 27;
            case 28 -> 40;
            case 29 -> 23;
            case 30 -> 60;
            case 31 -> 14;
            case 32 -> 53;
            case 33 -> 11;
            case 34 -> 4;
            case 35 -> 39;
            case 36 -> 18;
            case 37 -> 37;
            case 38 -> 48;
            case 39 -> 6;
            case 40 -> 16;
            case 41 -> 12;
            case 42 -> 35;
            case 43 -> 31;
            case 44 -> 61;
            case 45 -> 46;
            case 46 -> 19;
            case 47 -> 1;
            case 48 -> 42;
            case 49 -> 63;
            case 50 -> 10;
            case 51 -> 51;
            case 52 -> 15;
            case 53 -> 25;
            case 54 -> 52;
            case 55 -> 24;
            case 56 -> 59;
            case 57 -> 55;
            case 58 -> 36;
            case 59 -> 32;
            case 60 -> 28;
            case 61 -> 57;
            case 62 -> 29;
            default -> 62;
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
        BlockStringsData.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_801() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000bI\u000fVV=\u0017S\r\nL)\u0007PF\u001bH!\u0001U\u001cVM%\u0014WF\u03b2";
        objectArray[1] = ")<nV,)%4o\u001de!9<mV\u00015%=F\u0014.+/=w";
        objectArray[2] = Boolean.TYPE;
        BlockStringsData.listOfString_1[2] = "java/lang/Boolean";
        objectArray[3] = ",\u001bj,a\u0000,\u001b}pm\u000f6P}nm\u001a1!,08Q";
        objectArray[4] = "e#\u007f\u0006^u\u0010\u0003t\tO:m\u001bg\u000eFs\u0005";
        objectArray[5] = "\u0019X}@\u0005+lxvO\u0014d\u0011`eH\u001d-y";
        objectArray[6] = Void.TYPE;
        BlockStringsData.listOfString_1[6] = "java/lang/Void";
        objectArray[7] = "\u0013>dw[\u000f\u0013>s+W\u0000\tus5W\u0015\u000e\u0004'`\u0004T";
        objectArray[8] = "P\u0018MP b[\u0017\\\u001fAlP\u001cXE";
        objectArray[9] = "jv>a\u000fNjv)=\u0003Ap=)#\u0003TwLxvT\u0017";
        objectArray[10] = "\u001d\u001d\u0013\u001e.H\u0001\u0007\u0011B4\\\u0011\u0004ZS3O\u0017A\u0015^5P\u0013\u001b\u001d_2\u00133\u0001\u001d]=I\u001b\u0000\u001a";
        objectArray[11] = "6n\u000f%&6=a\u001ej[..f\u0017#";
        objectArray[12] = "\b\u0006\u0017<F}\b\u0006\u0000`Jr\u0012M\u0000~Jg\u0015<T+\u0019'";
        objectArray[13] = "\u0003qMT\bm\u000fyL\u001fAe\u0013qNT%q\u000fpo\u0018\u0005g\u0003j";
        objectArray[14] = "\u0016(\f\\|XJ+\u0016\b\u0012TFi\u0017\n~f\u0012-MW+1\u0016p\u001aWrO@n\u0013\\\u0012\u000fGp\u0006\u0006h]Yd\u0017m";
        objectArray[15] = "F\t-\u0005j4FI6~\u0417TXH`A\"m\u001d@:~c/[\u0013)\u000f3$O\u001fP";
        objectArray[16] = "!.p`0H!nk\u001b\u0252(y&2j~E1.pu";
        objectArray[17] = "\u0017\u001epxqr\u0017^k\u0003\u009f\u0012\t_=<9+LWg\u0003";
        objectArray[18] = "\u001bau!UX^g{q0H$2bnV\u0015Vde Ud\u001bslxA\u0016Mt\"{0";
        objectArray[19] = ",7w*Vu,wlQ\u03c5\u0015rz1j\u0001(!!x(f)2-mlWd\"-kQ";
        objectArray[20] = "\f.BA%@_2I[KS]3JW\u001c\u0001\u0005g\u0011\u0006K\u0000\u0001%\u001fU\"\\\u0002?K";
        objectArray[21] = "h\u001c,\u0004\n6h\\7\u007f\u0570V6QjD]ke\n#\u0006:";
        objectArray[22] = "\u0005J-Qx!^\u001c(\u0005\u00012XH\u0016\u0013f#Y^2\u0018\u0001dJT(\u0018s2M\u001a+i>%DB?\u001bh\"\nANU}0S\u0019\u007f\u0018m0U$";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "B8-$E\t\u0010&95.\u000f\u001b\u000f4/O\u0015\u0013Tw+^\u0015\r&!,\u0010\u0016|";
    }

    private static Class calcClass_711(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockStringsData.calcInt_975(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockStringsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2133(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2134(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2135(long l, long l2) {
        int n = BlockStringsData.calcInt_975(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockStringsData.calcClass_711(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockStringsData.calcClass_711(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockStringsData.calcField_2133(clazz3, string2, clazz2)) != null) {
                    BlockStringsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockStringsData.calcField_2134(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockStringsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockStringsData.calcClass_711(570966733758141L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2133(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2134(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2135(long l, long l2) {
        int n = BlockStringsData.calcInt_975(l, l2);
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
                clazz3 = BlockStringsData.calcClass_711(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockStringsData.calcClass_711(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockStringsData.calcMethod_2133(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockStringsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockStringsData.calcClass_711(570966733758141L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockStringsData.calcMethod_2134(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockStringsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockStringsData.calcClass_711(570966733758141L, 0L);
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

    private static MethodHandle calcMethodHandle_711(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == 's' || c == 'W' || c == '\u00e3') {
                field = BlockStringsData.calcField_2135(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockStringsData.calcMethod_2135(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_980(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockStringsData.calcMethodHandle_711(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1111(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockStringsData.class, "calcObject_980", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

