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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class SpeedMode
extends Enum<SpeedMode> {
    public static final /* enum */ SpeedMode ENTITY;
    private static final /* synthetic */ SpeedMode[] CONST_2262;
    public static final /* enum */ SpeedMode VANILLA;
    public static final /* enum */ SpeedMode STRAFE;
    public static final /* enum */ SpeedMode GROUND_STRAFE;
    public static final /* enum */ SpeedMode ON_GROUND;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                SpeedMode.longValue = VectorUtil.calcUtil3_2(-8217688469384822438L, -4611231052086797450L, MethodHandles.lookup().lookupClass()).calcLong_10(256321769549553L);
                var9 = SpeedMode.longValue ^ 42291208861313L;
                SpeedMode.listOfObject = new Object[19];
                SpeedMode.listOfString = new String[19];
                SpeedMode.doVoid_625();
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[5];
                var6_4 = 0;
                var5_5 = "\u00c1V\u00bfb>7\u00caB\bh\u0004|?c\u007f\u00d2H\u0010Y\u008az\u00b5K8\u00d7\f\u00d6w\u00fbj\u001d\u00bc\"\u00a6";
                var7_6 = "\u00c1V\u00bfb>7\u00caB\bh\u0004|?c\u007f\u00d2H\u0010Y\u008az\u00b5K8\u00d7\f\u00d6w\u00fbj\u001d\u00bc\"\u00a6".length();
                var4_7 = 8;
                var3_8 = -1;
lbl22:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = SpeedMode.calcString_532(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00ab$\u00ef\u001dG6\u00bc\u0083\u0010\u00da\u0095\u0000-\u0011\u008c\u0000n\u0017\u001f\u00ef\u00ca\u00d20\u00d6c";
                    var7_6 = "\u00ab$\u00ef\u001dG6\u00bc\u0083\u0010\u00da\u0095\u0000-\u0011\u008c\u0000n\u0017\u001f\u00ef\u00ca\u00d20\u00d6c".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl36:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = SpeedMode.calcString_532(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        SpeedMode.STRAFE = new SpeedMode();
        SpeedMode.ON_GROUND = new SpeedMode();
        SpeedMode.GROUND_STRAFE = new SpeedMode();
        SpeedMode.VANILLA = new SpeedMode();
        SpeedMode.ENTITY = new SpeedMode();
        SpeedMode.CONST_2262 = SpeedMode.getSpeedModeArray();
    }

    public static SpeedMode[] values() {
        long l = longValue ^ 0x143A3AF53BC6L;
        return (SpeedMode[])CONST_2262.clone();
    }

    private SpeedMode() {
        int n2 = n;
        SpeedMode speedMode = this;
    }

    private static /* synthetic */ SpeedMode[] getSpeedModeArray() {
        long l = longValue ^ 0x23A0C4A7632L;
        SpeedMode[] speedModeArray = new SpeedMode[5];
        speedModeArray[5 >> 3] = STRAFE;
        speedModeArray[3 & 5] = ON_GROUND;
        speedModeArray[2] = GROUND_STRAFE;
        speedModeArray[3] = VANILLA;
        speedModeArray[4] = ENTITY;
        return speedModeArray;
    }

    public static SpeedMode valueOf(String string) {
        long l = longValue ^ 0xE68923CFC8EL;
        return Enum.valueOf(SpeedMode.class, string);
    }

    private static String calcString_532(byte[] byArray) {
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

    private static int calcInt_741(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 28;
            case 2 -> 29;
            case 3 -> 58;
            case 4 -> 53;
            case 5 -> 31;
            case 6 -> 63;
            case 7 -> 18;
            case 8 -> 11;
            case 9 -> 32;
            case 10 -> 60;
            case 11 -> 25;
            case 12 -> 26;
            case 13 -> 1;
            case 14 -> 38;
            case 15 -> 23;
            case 16 -> 5;
            case 17 -> 39;
            case 18 -> 49;
            case 19 -> 8;
            case 20 -> 46;
            case 21 -> 41;
            case 22 -> 42;
            case 23 -> 13;
            case 24 -> 48;
            case 25 -> 3;
            case 26 -> 50;
            case 27 -> 15;
            case 28 -> 35;
            case 29 -> 62;
            case 30 -> 20;
            case 31 -> 36;
            case 32 -> 0;
            case 33 -> 14;
            case 34 -> 47;
            case 35 -> 54;
            case 36 -> 16;
            case 37 -> 22;
            case 38 -> 33;
            case 39 -> 21;
            case 40 -> 51;
            case 41 -> 4;
            case 42 -> 55;
            case 43 -> 7;
            case 44 -> 57;
            case 45 -> 10;
            case 46 -> 17;
            case 47 -> 37;
            case 48 -> 40;
            case 49 -> 30;
            case 50 -> 6;
            case 51 -> 2;
            case 52 -> 61;
            case 53 -> 12;
            case 54 -> 52;
            case 55 -> 24;
            case 56 -> 27;
            case 57 -> 34;
            case 58 -> 45;
            case 59 -> 44;
            case 60 -> 19;
            case 61 -> 43;
            case 62 -> 56;
            default -> 59;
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
        SpeedMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_625() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "i/\u000e\u001a\u0005\bu5\fF\u001f\u001ce6GW\u001b\u0014c3\u001d\u001a\u001e\u0010v1G\u021e";
        objectArray[1] = "]mF+zstTZ1x/n@J23>jHL7isoLY53\u0277=";
        objectArray[2] = "bP0m6W~J21,CnIy (KhL#m-O}Ny\u03cb";
        objectArray[3] = "?N?\u0005\nT4A.JwL'F'\u0003";
        objectArray[4] = ".\u000438t|2\u001e1dnh\"\u001dzui{$X!boe2X\u0019wra\u0014\u0002=zu";
        objectArray[5] = "\u001e+%Fj]7\u00129\\h\u0001-\u0006)_#\u0010)\u000e/Zy],\n:X#\u0259~";
        objectArray[6] = "\u0010q5\"xO\u001b~$m\u0013M\u000f}";
        objectArray[7] = "Y0\u0003!-nR?\u0012n@nR\"\u0006";
        objectArray[8] = "`k\u0016da+kd\u0007+\u0000%`o\u0003q";
        objectArray[9] = "\u0005T(O/\u0004UR*#\u0102d\u0005Ju\u0013l\u000fRX*YT";
        objectArray[10] = "M\b\u0002\bML\u001d\u000e\u0000dmp,\"t)6\u0017\u0015SV\u001fVG\u0013Q";
        objectArray[11] = "\u00107MU9\u0001Qa\u001f\u0015U\t)`\u0015E5AN9\u0015J$q\u0013;\u001eOe\u0016J;\u0011^U";
        objectArray[12] = "\u0015}\n\u007f\u0018'U{X$!9@}G#f))$\u0001pJ=BzH\u007fXG\u0013xP.\u0011 Jx_?!{M)\u000bwA;K{PN";
        objectArray[13] = "{2\u0006\u001d8%+4\u0004q\u03acE{,[A{.,>\u0004\u000b";
        objectArray[14] = "@B\r\u0002K\f\u0010D\u000fn\u007f6<|s\"g7'{| }l@B\r\u0002K\f\u0010D\u000f";
        objectArray[15] = "uu-xo\u000b%s/\u0014S-\u0019YOSI-\u0002\u0016.w,\u00075v~q.";
        objectArray[16] = "o5VS?Q?3T?\tw\b\u00172nD\n7n\u0002D$Z1l";
        objectArray[17] = "o\u007fw\u0004]]?yuhxt\u0012]\u000b,o=o\u007fw\u0004]]?yu";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0003h\u0019YUd_-H\u001a'#8kDHG?_2DGV\u000f\u00020OB\u0017h[0@S'";
    }

    private static Class calcClass_552(long l, long l2) {
        Class<?> clazz = null;
        int n = SpeedMode.calcInt_741(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SpeedMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1656(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1657(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1658(long l, long l2) {
        int n = SpeedMode.calcInt_741(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SpeedMode.calcClass_552(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SpeedMode.calcClass_552(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SpeedMode.calcField_1656(clazz3, string2, clazz2)) != null) {
                    SpeedMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SpeedMode.calcField_1657(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SpeedMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SpeedMode.calcClass_552(582723759407740L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1656(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1657(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1658(long l, long l2) {
        int n = SpeedMode.calcInt_741(l, l2);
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
                clazz3 = SpeedMode.calcClass_552(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SpeedMode.calcClass_552(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SpeedMode.calcMethod_1656(clazz, string, clazz2, n2, classArray2)) != null) {
                        SpeedMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SpeedMode.calcClass_552(582723759407740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SpeedMode.calcMethod_1657(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SpeedMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SpeedMode.calcClass_552(582723759407740L, 0L);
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

    private static MethodHandle calcMethodHandle_552(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c7' || c == 'd' || c == '\u00da' || c == 'M') {
                field = SpeedMode.calcField_1658(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00da' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SpeedMode.calcMethod_1658(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_739(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SpeedMode.calcMethodHandle_552(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_831(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SpeedMode.class, "calcObject_739", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

