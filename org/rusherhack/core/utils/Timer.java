/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Timer {
    private long longValue;
    private static int intValue;
    private static final long longValue_1;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public void reset() {
        long l = longValue_1 ^ 0x436DF5AF6451L;
        this.longValue = System.currentTimeMillis();
    }

    public long getTime() {
        long l = longValue_1 ^ 0x434D2837A0CCL;
        return System.currentTimeMillis() - this.longValue;
    }

    public boolean ticksPassed(int n) {
        long l = longValue_1 ^ 0x1AC4B414761BL;
        int n2 = Timer.getInt_110();
        int n3 = n;
        Timer timer = this;
        long cfr_ignored_1 = 0x6E3B326167D3903BL ^ l;
        long l2 = System.currentTimeMillis() - timer.longValue - (long)n3 * 50L;
        long l3 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
        if (n2 == 0) {
            if (l3 >= 0) {
                return (2 ^ 3) != 0;
            }
            l3 = 0;
        }
        return (boolean)l3;
    }

    public void setTime(long l) {
        long l2 = longValue_1 ^ 0x5EA192061204L;
        this.longValue = l;
    }

    public Timer() {
        this(System.currentTimeMillis());
    }

    public int getTicksPassed() {
        long l = longValue_1 ^ 0x45C8250C961FL;
        long cfr_ignored_0 = 0x7987EEED934BF3CDL ^ l;
        return (int)((System.currentTimeMillis() - this.longValue) / 50L);
    }

    public boolean passed(double d) {
        long l = longValue_1 ^ 0x3920333A9357L;
        int n = Timer.getInt_110();
        double d2 = (double)(System.currentTimeMillis() - this.longValue) - d;
        double d3 = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
        if (n == 0) {
            if (d3 >= 0) {
                return 5 >> 2;
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    public Timer(long l) {
        long l2 = longValue_1 ^ 0xF4F0D148A1L;
        this.longValue = l;
    }

    public static String calcString_1251(String string) {
        long l = longValue_1 ^ 0x66AF25410BC8L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 >> 1);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5 << (3 & 5);
        int cfr_ignored_0 = 2 ^ 5;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static void setInt_41(int n) {
        intValue = n;
    }

    public static int getInt_109() {
        return intValue;
    }

    public static int getInt_110() {
        int n = Timer.getInt_109();
        if (n == 0) {
            return 56;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue_1 = VectorUtil.calcUtil3_2(-2363612283887309037L, 6632359119311428035L, MethodHandles.lookup().lookupClass()).calcLong_10(172704952707021L);
        long l = longValue_1 ^ 0x12181FF37002L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        Timer.doVoid_1212();
        map = new HashMap(13);
        Timer.setInt_41(95);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00cd\u00ce\u00b9\u00c8\u0092f\t\u00b4\u001a\bO\u00d7\u00df\u000f\r\u008b";
        int n2 = "\u00cd\u00ce\u00b9\u00c8\u0092f\t\u00b4\u001a\bO\u00d7\u00df\u000f\r\u008b".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfLong_1 = new Long[2];
        Timer.listOfString[1] = "java/lang/Integer";
        Timer.listOfString[2] = "java/lang/Void";
        Timer.listOfString[3] = "java/lang/Long";
        Timer.listOfString[7] = "java/lang/Character";
    }

    private static IdentifierException calcclass_151_586(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static long calcLong_50(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5266;
        if (listOfLong_1[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            Timer.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_51(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Timer.calcLong_50(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_1731(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1505(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 30;
            case 2 -> 38;
            case 3 -> 60;
            case 4 -> 61;
            case 5 -> 59;
            case 6 -> 23;
            case 7 -> 26;
            case 8 -> 37;
            case 9 -> 18;
            case 10 -> 21;
            case 11 -> 8;
            case 12 -> 25;
            case 13 -> 62;
            case 14 -> 33;
            case 15 -> 53;
            case 16 -> 36;
            case 17 -> 35;
            case 18 -> 40;
            case 19 -> 31;
            case 20 -> 45;
            case 21 -> 54;
            case 22 -> 1;
            case 23 -> 49;
            case 24 -> 3;
            case 25 -> 46;
            case 26 -> 12;
            case 27 -> 5;
            case 28 -> 27;
            case 29 -> 17;
            case 30 -> 24;
            case 31 -> 6;
            case 32 -> 63;
            case 33 -> 34;
            case 34 -> 55;
            case 35 -> 7;
            case 36 -> 48;
            case 37 -> 43;
            case 38 -> 15;
            case 39 -> 13;
            case 40 -> 41;
            case 41 -> 0;
            case 42 -> 42;
            case 43 -> 50;
            case 44 -> 19;
            case 45 -> 52;
            case 46 -> 28;
            case 47 -> 14;
            case 48 -> 58;
            case 49 -> 9;
            case 50 -> 57;
            case 51 -> 20;
            case 52 -> 47;
            case 53 -> 2;
            case 54 -> 32;
            case 55 -> 11;
            case 56 -> 39;
            case 57 -> 56;
            case 58 -> 29;
            case 59 -> 22;
            case 60 -> 44;
            case 61 -> 51;
            case 62 -> 4;
            default -> 10;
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
        Timer.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1212() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "X\u000e\"+\u0001MD\u0014 w\u001bYT\u0017kf\u001cJRR0q\u001aTDR\u0011l\u001e]E";
        objectArray[1] = Integer.TYPE;
        Timer.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        Timer.listOfString[2] = "java/lang/Void";
        objectArray[3] = Long.TYPE;
        Timer.listOfString[3] = "java/lang/Long";
        objectArray[4] = "7JJ\"Y\u0002<E[m$\u0017._Y.";
        objectArray[5] = "\u001dOF{!\u0001\u001dOQ'-\u000e\u0007\u0004Q9-\u001b\u0000u\u0003`}";
        objectArray[6] = "uu>Y/)~z/\u0016R1m}&_";
        objectArray[7] = Character.TYPE;
        Timer.listOfString[7] = "java/lang/Character";
        objectArray[8] = "fND\u000b~,mAUD\u001f\"fJQ\u001e";
        objectArray[9] = "Rjh\u001b\u001a\u0014Nezf\u0453y@0v\u001fZ\u0017Dvkf\u001cCZs9\u0002\u0016\u0018\u0007?\u0006";
        objectArray[10] = "(U\u0004v\u0014\u001c4Z\u0016\u000b\u04e9q~[\nj\u0016\u000b\u007f_Pw";
        objectArray[11] = ":F!l\u0011\b}\u00175i~]f\u001e&\u001c\u00026xI,,\u0002X|\u000f1UC\u000f9J=(BTj\u0006\\";
        objectArray[12] = "\u0011F<V^\u0005V\u0017(S1_@\u0011.\u0013Q;SI1\u0016MUW\u000f,o";
        objectArray[13] = "\"h5\u0018w0&'v\f\u0013gd\"5\u001fupE9*\u001fVm}<.\t\u00136s8.Li7wb3r";
        objectArray[14] = "2o{\u001dK\u001a.`i`\u01d4w 5e\u0019\u000b\u0019$sx`";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "YyW'E\tEvEZ\u0010d\u000emD+\u0019\u0002TcB9y_E`H:\u001f\u0005KfZZ";
    }

    private static Class calcClass_1093(long l, long l2) {
        Class<?> clazz = null;
        int n = Timer.calcInt_1505(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Timer.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3279(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3280(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3281(long l, long l2) {
        int n = Timer.calcInt_1505(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Timer.calcClass_1093(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Timer.calcClass_1093(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Timer.calcField_3279(clazz3, string2, clazz2)) != null) {
                    Timer.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Timer.calcField_3280(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Timer.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Timer.calcClass_1093(563929077952592L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3279(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3280(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3281(long l, long l2) {
        int n = Timer.calcInt_1505(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = Timer.calcClass_1093(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Timer.calcClass_1093(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Timer.calcMethod_3279(clazz, string, clazz2, n2, classArray2)) != null) {
                        Timer.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Timer.calcClass_1093(563929077952592L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Timer.calcMethod_3280(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Timer.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Timer.calcClass_1093(563929077952592L, 0L);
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

    private static MethodHandle calcMethodHandle_1093(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e4' || c == '\u00cc' || c == '\u00ec' || c == 'L') {
                field = Timer.calcField_3281(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ec' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Timer.calcMethod_3281(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1524(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Timer.calcMethodHandle_1093(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1732(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Timer.class, "calcLong_51", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(Timer.class, "calcObject_1524", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

