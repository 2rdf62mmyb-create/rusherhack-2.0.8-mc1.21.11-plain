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
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class MathUtils {
    private static String string;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static long clamp(long l, long l2, long l3) {
        long l4;
        block6: {
            long l5;
            block5: {
                long l6 = longValue ^ 0x6AC6C463DC61L;
                int n = Timer.getInt_109();
                l5 = l == l2 ? 0 : (l < l2 ? -1 : 1);
                if (n == 0) break block5;
                if (l5 < 0) {
                    return l2;
                }
                l4 = l;
                if (n == 0) break block6;
                long l7 = l4 - l3;
                l5 = l7 == 0L ? 0 : (l7 < 0L ? -1 : 1);
            }
            if (l5 > 0) {
                return l3;
            }
            l4 = l;
        }
        return l4;
    }

    public static int clamp(int n, int n2, int n3) {
        int n4;
        block6: {
            int n5;
            block5: {
                long l = longValue ^ 0x61CC8C3D77A5L;
                int n6 = Timer.getInt_109();
                int n7 = n;
                n = n3;
                n4 = n3 = n7;
                n5 = n2;
                if (n6 == 0) break block5;
                if (n4 < n5) {
                    return n2;
                }
                n4 = n3;
                if (n6 == 0) break block6;
                n5 = n;
            }
            if (n4 > n5) {
                return n;
            }
            n4 = n3;
        }
        return n4;
    }

    public static double round(double d, double d2) {
        long l = longValue ^ 0x58B9A1A6C8BL;
        return (double)Math.round(d / d2) * d2;
    }

    public static double[] calculateIntersection(double[] dArray, double[] dArray2) {
        double[] dArray3;
        block0: {
            long l = longValue ^ 0x3ACE8B666B40L;
            double[] dArray4 = dArray;
            dArray = dArray2;
            dArray2 = dArray4;
            double d = dArray2[3] - dArray2[3 >> 1];
            double d2 = dArray2[3 ^ 3] - dArray2[2];
            double d3 = d * dArray2[3 ^ 3] + d2 * dArray2[3 & 5];
            double d4 = dArray[3] - dArray[4 ^ 5];
            double d5 = dArray[5 >> 3] - dArray[2];
            double d6 = d4 * dArray[3 >> 2] + d5 * dArray[2 ^ 3];
            double d7 = d * d5 - d4 * d2;
            int n = Timer.getInt_110();
            dArray3 = new double[2];
            dArray3[3 >> 2] = (d5 * d3 - d2 * d6) / d7;
            dArray3[3 >> 1] = (d * d6 - d4 * d3) / d7;
            if (Setting.isEnabled_2550()) break block0;
            Timer.setInt_41(++n);
        }
        return dArray3;
    }

    public static double round(double d, int n) {
        long l = longValue ^ 0x15BA0AD8E862L;
        if (n < 0) {
            return d;
        }
        return new BigDecimal(d).setScale(n, RoundingMode.HALF_UP).doubleValue();
    }

    public static double interpolate(double d, double d2, double d3) {
        double d4 = d2;
        return d4 + (d - d4) * d3;
    }

    public static double distance(double d, double d2, double d3, double d4, double d5, double d6) {
        long l = longValue ^ 0x49C1038E563FL;
        d4 = d - d4;
        double d7 = d4;
        double d8 = d2 -= d5;
        double d9 = d3 -= d6;
        return Math.sqrt(d7 * d7 + d8 * d8 + d9 * d9);
    }

    public static String calcString_1248(String string) {
        long l = longValue ^ 0x6E7E0C9BBD6AL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 3 << 3 ^ 4;
        int cfr_ignored_0 = 5 << 4 ^ 3 << (3 & 5);
        int n4 = n2;
        int n5 = 4 << 3 ^ (3 ^ 5);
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

    public static double clamp(double d, double d2, double d3) {
        double d4;
        block6: {
            double d5;
            block5: {
                long l = longValue ^ 0x304B296717BBL;
                int n = Timer.getInt_109();
                d5 = d == d2 ? 0 : (d < d2 ? -1 : 1);
                if (n == 0) break block5;
                if (d5 < 0) {
                    return d2;
                }
                d4 = d;
                if (n == 0) break block6;
                double d6 = d4 - d3;
                d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
            }
            if (d5 > 0) {
                return d3;
            }
            d4 = d;
        }
        return d4;
    }

    public static float hypot(float f, float f2) {
        long l = longValue ^ 0x652C237A4885L;
        float f3 = f;
        f = f2;
        float f4 = f2 = f3;
        float f5 = f;
        return (float)Math.sqrt(f4 * f4 + f5 * f5);
    }

    public static float clamp(float f, float f2, float f3) {
        float f4;
        block6: {
            float f5;
            block5: {
                long l = longValue ^ 0x6897A24491B9L;
                int n = Timer.getInt_109();
                float f6 = f;
                f = f3;
                f3 = f6;
                f5 = f3 == f2 ? 0 : (f3 < f2 ? -1 : 1);
                if (n == 0) break block5;
                if (f5 < 0) {
                    return f2;
                }
                f4 = f3;
                if (n == 0) break block6;
                float f7 = f4 - f;
                f5 = f7 == 0.0f ? 0 : (f7 > 0.0f ? 1 : -1);
            }
            if (f5 > 0) {
                return f;
            }
            f4 = f3;
        }
        return f4;
    }

    public static void setString(String string) {
        MathUtils.string = string;
    }

    public static String getString() {
        return string;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(6612212433116939357L, 6499804360457545025L, MethodHandles.lookup().lookupClass()).calcLong_10(99311337780954L);
        long l = longValue ^ 0x60F560D1AC5BL;
        listOfObject = new Object[29];
        listOfString = new String[29];
        MathUtils.doVoid_1209();
        if (MathUtils.getString() != null) {
            MathUtils.setString("HIoHc");
        }
    }

    private static IdentifierException calcclass_151_583(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1502(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 15;
            case 2 -> 61;
            case 3 -> 31;
            case 4 -> 9;
            case 5 -> 16;
            case 6 -> 33;
            case 7 -> 44;
            case 8 -> 21;
            case 9 -> 19;
            case 10 -> 41;
            case 11 -> 42;
            case 12 -> 51;
            case 13 -> 56;
            case 14 -> 50;
            case 15 -> 63;
            case 16 -> 48;
            case 17 -> 2;
            case 18 -> 40;
            case 19 -> 29;
            case 20 -> 57;
            case 21 -> 10;
            case 22 -> 6;
            case 23 -> 62;
            case 24 -> 28;
            case 25 -> 55;
            case 26 -> 54;
            case 27 -> 39;
            case 28 -> 35;
            case 29 -> 17;
            case 30 -> 20;
            case 31 -> 52;
            case 32 -> 37;
            case 33 -> 60;
            case 34 -> 26;
            case 35 -> 53;
            case 36 -> 43;
            case 37 -> 25;
            case 38 -> 12;
            case 39 -> 13;
            case 40 -> 8;
            case 41 -> 36;
            case 42 -> 59;
            case 43 -> 30;
            case 44 -> 23;
            case 45 -> 46;
            case 46 -> 47;
            case 47 -> 4;
            case 48 -> 24;
            case 49 -> 32;
            case 50 -> 1;
            case 51 -> 49;
            case 52 -> 34;
            case 53 -> 22;
            case 54 -> 58;
            case 55 -> 5;
            case 56 -> 27;
            case 57 -> 38;
            case 58 -> 14;
            case 59 -> 11;
            case 60 -> 45;
            case 61 -> 3;
            case 62 -> 18;
            default -> 0;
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
        MathUtils.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1209() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\r\u0019gqcg\u0006\u0016v>\u0000j\u0013\u0010";
        objectArray[1] = Double.TYPE;
        MathUtils.listOfString[1] = "java/lang/Double";
        objectArray[2] = Long.TYPE;
        MathUtils.listOfString[2] = "java/lang/Long";
        objectArray[3] = "4\n\u001c\u001dC\u000e(\u0010\u001eAY\u001a8\u0013UP^\t>V\u000eGX\u0017(V6RE\u0013\u000e\f\u0012_B";
        objectArray[4] = "MvdZuxMvs\u0006ywW=s\u0018ybPL!A)";
        objectArray[5] = "@h0l`\u0001\\r20z\u0015Lqy!}\u0006J4\"6{\u0018\\4\u0003+\u007f\u0011]";
        objectArray[6] = Integer.TYPE;
        MathUtils.listOfString[6] = "java/lang/Integer";
        objectArray[7] = "X|g\u001c\u0013-SsvSn5@t\u007f\u001a";
        objectArray[8] = Character.TYPE;
        MathUtils.listOfString[8] = "java/lang/Character";
        objectArray[9] = Void.TYPE;
        MathUtils.listOfString[9] = "java/lang/Void";
        objectArray[10] = "^\u0003a7Y=B\u0019ckC)R\u001a(zD:T_u|_<X\u001fa7x-E\u0005owL";
        objectArray[11] = Boolean.TYPE;
        MathUtils.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = "8\u001bP\u0010A\u00133\u000eN_-\u00175>C\u0012\u0006\u00133\u0016";
        objectArray[13] = "L\u0018\u0006<3\tG\r\u0018sO\u000bS\u0017\u00144s\u0003k\u0016\u00148";
        objectArray[14] = "HJ\u0015<U\u0006CE\u0004s4\bHN\u0000)";
        objectArray[15] = "#.\u0011n\u0014G$bDtu^~wS^\t5\"!MqL\f`rRlu\b}uDeJ\u000e& T\u0017";
        objectArray[16] = "1KhiGUd\nkoy^lG\fk\u0010Al;k?\u001dC8\u0002)l\u0002^\u0001\njz\u0016\u001d`\ni~D%1KhiGUd\nkoy";
        objectArray[17] = "W\u0007.\u0013\\4\u0012]/]'\u038ah\tkBDn\tXvW\u001cQ";
        objectArray[18] = "X%\u0002HcZ\rd\u0001N]F\u000f(WE0t\u00011@L]SU*YD7\u0016W7=";
        objectArray[19] = " \njVhm{\u000f:OW\u01a3\u001bNjV19\"\f9I,\u0000";
        objectArray[20] = ";lX8\u0015{;o\\j-ZC\u0015l\u0000pB\n`\u001f-B\"k`\u001c)\u0010";
        objectArray[21] = "^Q(\u0014\t\u0016^ZckL\u0016\u001fM~kOL\u001dOw\u0001\nN\u0000++\u000eH\u001c\u001aU*UQ\rb";
        objectArray[22] = "{!}\u0017\u0005R $-\u000e:\u044a@e}\u0017\\\u0006y'.\bA?~%<\u0002\u0003U/ !\u0012:";
        objectArray[23] = "9NRSZOi\b\u0006\u0014+@\u0003K\u0017\u0016KXoHYA\u0015)9\u000eRLZE:@\u0005\u0012+";
        objectArray[24] = "b\u000f\u0002W=UeCWM\\C2YUR<'c\u0000^He\u001e!SAU\\";
        objectArray[25] = "z,O\u0015zGz'\u0004j>Y<*u\u0013x_\"3\u001fVzBF/H\u0015!E,jJ\bE";
        objectArray[26] = "\u00180[I}TC5\u000bPB\u043e#t[I$\u0000\u001a6\bV99";
        objectArray[27] = "u5r&\u0016L%s&ag\u0178O7xa\u001eK=044\u0004*qv6(^@ s+8g";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "\u0006Y\u000f+[dV\u001f[l*\u0478<[\u0005lScN\\I9I\u0002";
    }

    private static Class calcClass_1090(long l, long l2) {
        Class<?> clazz = null;
        int n = MathUtils.calcInt_1502(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MathUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3270(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3271(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3272(long l, long l2) {
        int n = MathUtils.calcInt_1502(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MathUtils.calcClass_1090(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MathUtils.calcClass_1090(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MathUtils.calcField_3270(clazz3, string2, clazz2)) != null) {
                    MathUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MathUtils.calcField_3271(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MathUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MathUtils.calcClass_1090(1005423419331349L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3270(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3271(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3272(long l, long l2) {
        int n = MathUtils.calcInt_1502(l, l2);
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
                clazz3 = MathUtils.calcClass_1090(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MathUtils.calcClass_1090(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MathUtils.calcMethod_3270(clazz, string, clazz2, n2, classArray2)) != null) {
                        MathUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MathUtils.calcClass_1090(1005423419331349L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MathUtils.calcMethod_3271(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MathUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MathUtils.calcClass_1090(1005423419331349L, 0L);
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

    private static MethodHandle calcMethodHandle_1090(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a5' || c == '\u00d4' || c == '\u00c8' || c == 'C') {
                field = MathUtils.calcField_3272(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MathUtils.calcMethod_3272(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1521(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MathUtils.calcMethodHandle_1090(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1728(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MathUtils.class, "calcObject_1521", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

