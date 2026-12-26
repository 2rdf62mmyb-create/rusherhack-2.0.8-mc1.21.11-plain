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

public final class RIGHTBOTTOMMode
extends Enum<RIGHTBOTTOMMode> {
    private static final /* synthetic */ RIGHTBOTTOMMode[] listOfRIGHTBOTTOMMode;
    public static final /* enum */ RIGHTBOTTOMMode TOP;
    public static final /* enum */ RIGHTBOTTOMMode RIGHT;
    public static final /* enum */ RIGHTBOTTOMMode BOTTOM;
    public static final /* enum */ RIGHTBOTTOMMode LEFT;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ RIGHTBOTTOMMode[] getRIGHTBOTTOMModeArray() {
        long l = longValue ^ 0x70CED6B1FC20L;
        RIGHTBOTTOMMode[] rIGHTBOTTOMModeArray = new RIGHTBOTTOMMode[4];
        rIGHTBOTTOMModeArray[5 >> 3] = LEFT;
        rIGHTBOTTOMModeArray[4 ^ 5] = RIGHT;
        rIGHTBOTTOMModeArray[2] = BOTTOM;
        rIGHTBOTTOMModeArray[3] = TOP;
        return rIGHTBOTTOMModeArray;
    }

    public static RIGHTBOTTOMMode valueOf(String string) {
        long l = longValue ^ 0x483A18F8E42CL;
        return Enum.valueOf(RIGHTBOTTOMMode.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                RIGHTBOTTOMMode.longValue = VectorUtil.calcUtil3_2(-5438045619755951731L, 8652344059594769611L, MethodHandles.lookup().lookupClass()).calcLong_10(214732779457177L);
                var9 = RIGHTBOTTOMMode.longValue ^ 20944272502864L;
                RIGHTBOTTOMMode.listOfObject = new Object[18];
                RIGHTBOTTOMMode.listOfString = new String[18];
                RIGHTBOTTOMMode.doVoid_618();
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
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "~\u00c4\u008a\u0013\n\u00c8\u00d8y\b\u0007\u00f58\u001aw\u00d0\u00b2J";
                var7_6 = "~\u00c4\u008a\u0013\n\u00c8\u00d8y\b\u0007\u00f58\u001aw\u00d0\u00b2J".length();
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
                    var0_3[var6_4++] = RIGHTBOTTOMMode.calcString_523(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00ab\u00dcCM\u0017\u00ad1\u00d8\b/\u00a9\u00b4ii\u00d1\u00fb\u00e4";
                    var7_6 = "\u00ab\u00dcCM\u0017\u00ad1\u00d8\b/\u00a9\u00b4ii\u00d1\u00fb\u00e4".length();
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
                    var0_3[var6_4++] = RIGHTBOTTOMMode.calcString_523(var8_9).intern();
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
        RIGHTBOTTOMMode.LEFT = new RIGHTBOTTOMMode();
        RIGHTBOTTOMMode.RIGHT = new RIGHTBOTTOMMode();
        RIGHTBOTTOMMode.BOTTOM = new RIGHTBOTTOMMode();
        RIGHTBOTTOMMode.TOP = new RIGHTBOTTOMMode();
        RIGHTBOTTOMMode.listOfRIGHTBOTTOMMode = RIGHTBOTTOMMode.getRIGHTBOTTOMModeArray();
    }

    public static RIGHTBOTTOMMode[] values() {
        long l = longValue ^ 0x2070D1E4B435L;
        return (RIGHTBOTTOMMode[])listOfRIGHTBOTTOMMode.clone();
    }

    private RIGHTBOTTOMMode() {
        int n2 = n;
        RIGHTBOTTOMMode rIGHTBOTTOMMode = this;
    }

    private static String calcString_523(byte[] byArray) {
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

    private static int calcInt_735(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 29;
            case 2 -> 20;
            case 3 -> 41;
            case 4 -> 16;
            case 5 -> 19;
            case 6 -> 4;
            case 7 -> 8;
            case 8 -> 63;
            case 9 -> 34;
            case 10 -> 59;
            case 11 -> 40;
            case 12 -> 44;
            case 13 -> 36;
            case 14 -> 48;
            case 15 -> 30;
            case 16 -> 24;
            case 17 -> 51;
            case 18 -> 57;
            case 19 -> 2;
            case 20 -> 14;
            case 21 -> 52;
            case 22 -> 47;
            case 23 -> 38;
            case 24 -> 37;
            case 25 -> 32;
            case 26 -> 55;
            case 27 -> 46;
            case 28 -> 3;
            case 29 -> 53;
            case 30 -> 1;
            case 31 -> 15;
            case 32 -> 39;
            case 33 -> 9;
            case 34 -> 6;
            case 35 -> 54;
            case 36 -> 43;
            case 37 -> 28;
            case 38 -> 7;
            case 39 -> 10;
            case 40 -> 27;
            case 41 -> 26;
            case 42 -> 13;
            case 43 -> 56;
            case 44 -> 61;
            case 45 -> 45;
            case 46 -> 17;
            case 47 -> 60;
            case 48 -> 42;
            case 49 -> 12;
            case 50 -> 33;
            case 51 -> 23;
            case 52 -> 50;
            case 53 -> 35;
            case 54 -> 62;
            case 55 -> 58;
            case 56 -> 0;
            case 57 -> 31;
            case 58 -> 25;
            case 59 -> 18;
            case 60 -> 5;
            case 61 -> 21;
            case 62 -> 49;
            default -> 22;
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
        RIGHTBOTTOMMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_618() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\t0 \nC\u001a\u0015*\"VY\u000e\u0005)iG]\u0006\u0003,3\nX\u0002\u0016.i\u0205";
        objectArray[1] = "\u00173\t:\u0012\b\u001c<\u0018uy\n\b?";
        objectArray[2] = "|Qx=yzw^ir\u0014zwC}";
        objectArray[3] = "\u0006(>\u001bNA\r'/T3Y\u001e &\u001d";
        objectArray[4] = "n \u007fR[Nr:}\u000eAZb96\u001fERd<lRHKh|m\b@Wr|Q\u0012YNu\u0010m\u0015E_d ";
        objectArray[5] = "~&\u0002N\u00187W\u001f\u001eT\u001akM\u000b\u000eWQzI\u0003\bR\u000b7L\u0007\u001dPQ\u0238\u001e";
        objectArray[6] = "&c+<\"2:y)`8&*zbq<.,\u007f8<17 ?>w>#,cbV\"&>\\#v5";
        objectArray[7] = ",<\fJ0p\u0005\u0005\u0010P2,\u001f\u0011\u0000Sy=\u001b\u0019\u0006V#p\u001e\u001d\u0013Ty\u027fL";
        objectArray[8] = "\u0017tZ5\u0004h\u001c{Kzef\u0017pO ";
        objectArray[9] = "D\u0015f\f\u001a[\u0016As2\u03a01\u001a\u00190^D\\H\t|Yu";
        objectArray[10] = "F}\u0004\u0014Ce\u0014)\u0011*C\u000f\u0018qRF\u001dbJa\u001eA";
        objectArray[11] = "Qco@58\u00037z~\u001e\u001f|R\u0004\u001d79\fanOc,";
        objectArray[12] = "ogUpG\b=3@Nb%PVy\u000b(\u0001aa\u0000!BS5t";
        objectArray[13] = "pGbD.\u0002\"\u0013wz\u001d/K*j\u0017*V|@8C?";
        objectArray[14] = "HJ&]NvON=\u0006/p\u0018\u0010>\u000eh`qN{]]hM\u000e.\u001c\u0010\u000eKJ\u007fS\u0014s\u000f\u00162\u0006/7O\u0011}\u0002W0K\n&c";
        objectArray[15] = ":d %\u001b\u0013<`.9zM\u00010|aJZ|t ,\u001fa;4~mA\u001c\u007fh38z";
        objectArray[16] = " ZVT((r\u000eCj\u001d\u0003\fwaj$/(\tR\u0000v{=";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "G7G5O<\u0002*\u0015\"6y{w\u0015e\u0006n\u00063I(SUAs\u0017i\r(\u0005/Z<6";
    }

    private static Class calcClass_546(long l, long l2) {
        Class<?> clazz = null;
        int n = RIGHTBOTTOMMode.calcInt_735(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RIGHTBOTTOMMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1638(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1639(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1640(long l, long l2) {
        int n = RIGHTBOTTOMMode.calcInt_735(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = RIGHTBOTTOMMode.calcClass_546(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RIGHTBOTTOMMode.calcClass_546(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RIGHTBOTTOMMode.calcField_1638(clazz3, string2, clazz2)) != null) {
                    RIGHTBOTTOMMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RIGHTBOTTOMMode.calcField_1639(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RIGHTBOTTOMMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RIGHTBOTTOMMode.calcClass_546(589379405223688L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1638(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1639(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1640(long l, long l2) {
        int n = RIGHTBOTTOMMode.calcInt_735(l, l2);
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
                clazz3 = RIGHTBOTTOMMode.calcClass_546(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RIGHTBOTTOMMode.calcClass_546(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RIGHTBOTTOMMode.calcMethod_1638(clazz, string, clazz2, n2, classArray2)) != null) {
                        RIGHTBOTTOMMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RIGHTBOTTOMMode.calcClass_546(589379405223688L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RIGHTBOTTOMMode.calcMethod_1639(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RIGHTBOTTOMMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RIGHTBOTTOMMode.calcClass_546(589379405223688L, 0L);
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

    private static MethodHandle calcMethodHandle_546(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == 'c' || c == 'I' || c == '\u00fd') {
                field = RIGHTBOTTOMMode.calcField_1640(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RIGHTBOTTOMMode.calcMethod_1640(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_730(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RIGHTBOTTOMMode.calcMethodHandle_546(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_822(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RIGHTBOTTOMMode.class, "calcObject_730", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

