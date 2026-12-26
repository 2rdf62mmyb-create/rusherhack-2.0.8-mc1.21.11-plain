/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil10 {
    public static final String CONST_4198;
    public static final String CONST_4199;
    public static final String CONST_4200;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_349;
    private static /* synthetic */ CallSite siteCS_350;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = VectorUtil.calcUtil3_2(-4820073465446434716L, 6227874707551691430L, MethodHandles.lookup().lookupClass()).calcLong_10(121284193598604L) ^ 4955439977935L;
                CipherUtil10.listOfObject = new Object[9];
                CipherUtil10.listOfString = new String[9];
                CipherUtil10.doVoid_1130();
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
                var5_5 = "\u00fe\u00e5!\u00e09\u00d1\u00c1\u0013OxF\nuQ\u00a9\u0015\u0010\u00d5)4\u00a8=\u00ffe\u00c1b\\@r\u00b0B\u00b6\u0082\b\u00df\n39\u00b8\u0016.\u00c7";
                var7_6 = "\u00fe\u00e5!\u00e09\u00d1\u00c1\u0013OxF\nuQ\u00a9\u0015\u0010\u00d5)4\u00a8=\u00ffe\u00c1b\\@r\u00b0B\u00b6\u0082\b\u00df\n39\u00b8\u0016.\u00c7".length();
                var4_7 = 16;
                var3_8 = -1;
lbl21:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = CipherUtil10.calcString_1171(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00a2\u00a0A9\u00b8\u008c\u001e\u00f8\b\u00a2\u00a0A9\u00b8\u008c\u001e\u00f8";
                    var7_6 = "\u00a2\u00a0A9\u00b8\u008c\u001e\u00f8\b\u00a2\u00a0A9\u00b8\u008c\u001e\u00f8".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl35:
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
lbl40:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = CipherUtil10.calcString_1171(var8_9).intern();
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
lbl52:
                // 1 sources

                ** continue;
            }
        }
        CipherUtil10.CONST_4200 = var0_3[1];
        CipherUtil10.CONST_4199 = var0_3[3];
        CipherUtil10.CONST_4198 = var0_3[4] + (var0_3[0].isEmpty() != false ? CipherUtil10.plainSite_349(var0_3[2], -4097428255834140161L, var9) : "");
        CipherUtil10.listOfString[4] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_542(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1171(byte[] byArray) {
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

    private static int calcInt_1418(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 25;
            case 2 -> 37;
            case 3 -> 32;
            case 4 -> 62;
            case 5 -> 39;
            case 6 -> 11;
            case 7 -> 19;
            case 8 -> 40;
            case 9 -> 31;
            case 10 -> 2;
            case 11 -> 3;
            case 12 -> 41;
            case 13 -> 8;
            case 14 -> 36;
            case 15 -> 53;
            case 16 -> 20;
            case 17 -> 35;
            case 18 -> 29;
            case 19 -> 10;
            case 20 -> 42;
            case 21 -> 9;
            case 22 -> 54;
            case 23 -> 5;
            case 24 -> 16;
            case 25 -> 58;
            case 26 -> 0;
            case 27 -> 50;
            case 28 -> 56;
            case 29 -> 12;
            case 30 -> 55;
            case 31 -> 45;
            case 32 -> 27;
            case 33 -> 59;
            case 34 -> 28;
            case 35 -> 43;
            case 36 -> 23;
            case 37 -> 4;
            case 38 -> 52;
            case 39 -> 51;
            case 40 -> 46;
            case 41 -> 49;
            case 42 -> 34;
            case 43 -> 21;
            case 44 -> 61;
            case 45 -> 22;
            case 46 -> 33;
            case 47 -> 26;
            case 48 -> 48;
            case 49 -> 30;
            case 50 -> 44;
            case 51 -> 47;
            case 52 -> 57;
            case 53 -> 6;
            case 54 -> 1;
            case 55 -> 38;
            case 56 -> 18;
            case 57 -> 17;
            case 58 -> 13;
            case 59 -> 60;
            case 60 -> 24;
            case 61 -> 14;
            case 62 -> 7;
            default -> 15;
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
        CipherUtil10.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1130() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "b!([[#~;*\u0007A7n8a\u0016F$h},\u001aD;l=+[L.n6?\u0001@9c a1@%}2;\u0016A\u0013u0*\u0005]?b=";
        objectArray[1] = "n<.\u0007b\u0013e3?H\u001f\u000bv46\u0001";
        objectArray[2] = "B.\u0006\bn\u0000^4\u0004Tt\u0014N7OEp\u001cH2\u0015\b\u0445";
        objectArray[3] = "\u0016\u0017$\r4.\u0016\u00173Q8!\f\\3O84\u000b-a\u0016h";
        objectArray[4] = Boolean.TYPE;
        CipherUtil10.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "[&\t\u0015\u001dXP)\u0018Z|V[\"\u001c\u0000";
        objectArray[6] = "Sn@p5\u007f\u0003xU1\fzj.\u0010|lb\u000fhJb6\u0013P+]n}v\u0016qC4\f";
        objectArray[7] = "\"\u001b'?#`{U'tQz`j&v-j\u001b\u001c~s6e|F)\u007f>\u001b";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "\u0017&2}H9B;1\u0019\u0001^Cy-(_%\u001a7-c-gF!xkV>\b!3\u0019";
    }

    private static Class calcClass_1014(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil10.calcInt_1418(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil10.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3042(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3043(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3044(long l, long l2) {
        int n = CipherUtil10.calcInt_1418(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil10.calcClass_1014(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil10.calcClass_1014(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil10.calcField_3042(clazz3, string2, clazz2)) != null) {
                    CipherUtil10.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil10.calcField_3043(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil10.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil10.calcClass_1014(359156511271767L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3042(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3043(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3044(long l, long l2) {
        int n = CipherUtil10.calcInt_1418(l, l2);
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
                clazz3 = CipherUtil10.calcClass_1014(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil10.calcClass_1014(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil10.calcMethod_3042(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil10.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil10.calcClass_1014(359156511271767L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil10.calcMethod_3043(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil10.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil10.calcClass_1014(359156511271767L, 0L);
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

    private static MethodHandle calcMethodHandle_1014(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == 'x' || c == '\u00b5' || c == 'I') {
                field = CipherUtil10.calcField_3044(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00b5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil10.calcMethod_3044(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1426(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil10.calcMethodHandle_1014(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1628(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_349(Object object, long l, long l2) {
        CallSite callSite = siteCS_349;
        if (callSite == null) {
            callSite = siteCS_349 = CipherUtil10.calcCallSite_1628(MethodHandles.lookup(), "w", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ IdentifierException plainSite_350(Object object, long l, long l2) {
        CallSite callSite = siteCS_350;
        if (callSite == null) {
            callSite = siteCS_350 = CipherUtil10.calcCallSite_1628(MethodHandles.lookup(), "w", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/IdentifierException;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil10.class, "calcObject_1426", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

