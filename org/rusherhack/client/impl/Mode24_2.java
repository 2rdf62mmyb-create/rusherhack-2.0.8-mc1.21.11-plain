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
import net.minecraft.world.level.GameType;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Mode24_2
extends Enum<Mode24_2> {
    public static final /* enum */ Mode24_2 CREATIVE;
    public final GameType gameType;
    public static final /* enum */ Mode24_2 SURVIVAL;
    public static final /* enum */ Mode24_2 SPECTATOR;
    public static final /* enum */ Mode24_2 ADVENTURE;
    private static final /* synthetic */ Mode24_2[] CONST_2580;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Mode24_2.longValue = VectorUtil.calcUtil3_2(-1108587372370026687L, -6298516194920518566L, MethodHandles.lookup().lookupClass()).calcLong_10(118092125721175L);
                var9 = Mode24_2.longValue ^ 64727492400128L;
                Mode24_2.listOfObject = new Object[23];
                Mode24_2.listOfString = new String[23];
                Mode24_2.doVoid_708();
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
                var5_5 = "\u00c6g\u00ca\u0088\u00c7\u00f4f+u\u00b0m]'\u008a\u0091\u0011\u0010\u00b4\u00d2\u00a2i\u00dc\u0098\u008a\u00d61\u00927\u00a2\u00fe\u0015.\u00af";
                var7_6 = "\u00c6g\u00ca\u0088\u00c7\u00f4f+u\u00b0m]'\u008a\u0091\u0011\u0010\u00b4\u00d2\u00a2i\u00dc\u0098\u008a\u00d61\u00927\u00a2\u00fe\u0015.\u00af".length();
                var4_7 = 16;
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
                    var0_3[var6_4++] = Mode24_2.calcString_637(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = ".\u00ad\u00ed2F\u000b\u00be\r\u000e\u00f1\u00db\u00abf\u0014\u00fc\u0091\u0010)\u0081m\u00e3\u0081\u0083\u00ab\u00f4\u00d2\t\u0083T\u00b2L\u00c1G";
                    var7_6 = ".\u00ad\u00ed2F\u000b\u00be\r\u000e\u00f1\u00db\u00abf\u0014\u00fc\u0091\u0010)\u0081m\u00e3\u0081\u0083\u00ab\u00f4\u00d2\t\u0083T\u00b2L\u00c1G".length();
                    var4_7 = 16;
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
                    var0_3[var6_4++] = Mode24_2.calcString_637(var8_9).intern();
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
        Mode24_2.SURVIVAL = new Mode24_2(GameType.SURVIVAL);
        Mode24_2.CREATIVE = new Mode24_2(GameType.CREATIVE);
        Mode24_2.SPECTATOR = new Mode24_2(GameType.SPECTATOR);
        Mode24_2.ADVENTURE = new Mode24_2(GameType.ADVENTURE);
        Mode24_2.CONST_2580 = Mode24_2.getMode24_2Array();
    }

    private static /* synthetic */ Mode24_2[] getMode24_2Array() {
        long l = longValue ^ 0x20ADAA17FD96L;
        Mode24_2[] mode24_2Array = new Mode24_2[4];
        mode24_2Array[3 >> 2] = SURVIVAL;
        mode24_2Array[3 >> 1] = CREATIVE;
        mode24_2Array[2] = SPECTATOR;
        mode24_2Array[3] = ADVENTURE;
        return mode24_2Array;
    }

    public static Mode24_2 valueOf(String string) {
        long l = longValue ^ 0x5C7387A1843DL;
        return Enum.valueOf(Mode24_2.class, string);
    }

    private Mode24_2(GameType object) {
        Mode24_2 mode24_2 = mode24_22;
        Mode24_2 mode24_22 = object;
        object = mode24_2;
        object.gameType = mode24_22;
    }

    public static Mode24_2[] values() {
        long l = longValue ^ 0x2E53997DD24AL;
        return (Mode24_2[])CONST_2580.clone();
    }

    private static String calcString_637(byte[] byArray) {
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

    private static int calcInt_847(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 21;
            case 2 -> 10;
            case 3 -> 40;
            case 4 -> 49;
            case 5 -> 39;
            case 6 -> 15;
            case 7 -> 29;
            case 8 -> 27;
            case 9 -> 11;
            case 10 -> 16;
            case 11 -> 34;
            case 12 -> 63;
            case 13 -> 31;
            case 14 -> 55;
            case 15 -> 38;
            case 16 -> 52;
            case 17 -> 37;
            case 18 -> 43;
            case 19 -> 54;
            case 20 -> 19;
            case 21 -> 6;
            case 22 -> 33;
            case 23 -> 50;
            case 24 -> 28;
            case 25 -> 30;
            case 26 -> 61;
            case 27 -> 22;
            case 28 -> 45;
            case 29 -> 42;
            case 30 -> 14;
            case 31 -> 13;
            case 32 -> 2;
            case 33 -> 53;
            case 34 -> 5;
            case 35 -> 60;
            case 36 -> 32;
            case 37 -> 7;
            case 38 -> 41;
            case 39 -> 24;
            case 40 -> 8;
            case 41 -> 23;
            case 42 -> 35;
            case 43 -> 62;
            case 44 -> 36;
            case 45 -> 0;
            case 46 -> 9;
            case 47 -> 20;
            case 48 -> 1;
            case 49 -> 58;
            case 50 -> 48;
            case 51 -> 59;
            case 52 -> 46;
            case 53 -> 18;
            case 54 -> 56;
            case 55 -> 57;
            case 56 -> 51;
            case 57 -> 17;
            case 58 -> 4;
            case 59 -> 12;
            case 60 -> 44;
            case 61 -> 47;
            case 62 -> 3;
            default -> 26;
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
        Mode24_2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_708() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "^y\"srwUv3<\u0019uAu";
        objectArray[1] = "r\u00055K#&y\n$\u0004N&y\u00170";
        objectArray[2] = "\u0014\u0005\u0005e N\u001f\n\u0014*]V\f\r\u001dc";
        objectArray[3] = "\u0003l\f#v-\u001fv\u000e\u007fl9\u000fuEnh1\tp\u001f#m5\u001crE\u029d";
        objectArray[4] = "-uu[p2\u0004LiArn\u001eXyB9\u007f\u001aP\u007fGc2\u001fTjE9\u028cM";
        objectArray[5] = "2\u001b;\b\u001ea\u001b\"'\u0012\u001c=\u000167\u0011W,\u0005>1\u0014\ra\u0000:$\u0016W\u02dfR";
        objectArray[6] = "4\u0000lY`\u00194\u0000{\u0005l\u0016.K{\u001bl\u0003):)N>D";
        objectArray[7] = "86\u001fN\u0011G$,\u001d\u0012\u000bS4/V\u0003\f@2j\r\u0014\n^$j.\u0005\u0011A>+\u0016";
        objectArray[8] = "AKJ{\u001bM]QH'\u0001YMR\u00036\u0006JK\u0017X!\u0000T]\u0017y<\u0004]\\";
        objectArray[9] = "]\u000b\\Z>aV\u0004M\u0015_o]\u000fIO";
        objectArray[10] = "9>\u001dvdan:\ne\u000fKO^9HS_YMt41k{k\u0017c5|h";
        objectArray[11] = "\u001a)O}~\u0007M-Xn\u0015?xZmY\\8gM&?+\rX|Eh/\u001aK";
        objectArray[12] = "8\b^+r>o\fI8\u0019\u04c0\u0002\n\u000bk\"&?\u0007Whi]";
        objectArray[13] = "\u0002.r\u001b*=U*e\bA\u0015b]R?\u0000\u0000u\u0010!](&SsvY?5";
        objectArray[14] = "\u001b={\u000b}BX.$X\u001d\u0011F*&WJN\u001d~\u007f;!\u0005\u001ew\"\u0006b\u0016A$";
        objectArray[15] = "^R+H\u0019X\u001dAt\u001by\u000b\u0003Ev\u0014.TX\u0012*xE\u001f[\u0018rE\u0006\f\u0004K";
        objectArray[16] = "!\u0001#.\u0019xv\u00054=r\u0409\u001b\u0003vnI`&\u000e*m\u0002";
        objectArray[17] = "\u000b['\rrRHHx^\u0012\u0001VLzQE^\r\u0018 =.\u0015\u000e\u0011~\u0000m\u0006QB";
        objectArray[18] = "T:\u0004G[;X=PD6{i?B\u001bQ7WmG\u0018RWP}\u0007BVi\u0002x\u0004A6";
        objectArray[19] = "+\u000f=\u0006n?|\u000b*\u0015\u0005\u0007Lk\n?[\u0015U1n@l$zR9D{7";
        objectArray[20] = "*/\u000e$B9i<Qw\"jw8Sxu5,l\u0006\u0014\u001e~/eW)]mp6";
        objectArray[21] = " \u000f)\u000e:uw\u0001(w/z+\u001cz0?\u0013vZr\r2o,\u001cl\u0010Q*4_p\u0017ox1\\sw>}q\u0018|\u0011ispa";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "+=\u007f~ex{(v!\u000f/\u0016`t\"hc(2q!k\u0003/\"1{o=}'2x\u000f";
    }

    private static Class calcClass_625(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode24_2.calcInt_847(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode24_2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1875(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1876(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1877(long l, long l2) {
        int n = Mode24_2.calcInt_847(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode24_2.calcClass_625(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode24_2.calcClass_625(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode24_2.calcField_1875(clazz3, string2, clazz2)) != null) {
                    Mode24_2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode24_2.calcField_1876(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode24_2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode24_2.calcClass_625(653487187923360L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1875(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1876(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1877(long l, long l2) {
        int n = Mode24_2.calcInt_847(l, l2);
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
                clazz3 = Mode24_2.calcClass_625(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode24_2.calcClass_625(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode24_2.calcMethod_1875(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode24_2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode24_2.calcClass_625(653487187923360L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode24_2.calcMethod_1876(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode24_2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode24_2.calcClass_625(653487187923360L, 0L);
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

    private static MethodHandle calcMethodHandle_625(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'o' || c == '\u00f3' || c == '\u00c7' || c == '\u00fd') {
                field = Mode24_2.calcField_1877(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode24_2.calcMethod_1877(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_847(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode24_2.calcMethodHandle_625(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_956(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode24_2.class, "calcObject_847", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

