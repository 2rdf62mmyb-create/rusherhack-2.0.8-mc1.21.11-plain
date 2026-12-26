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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Mode211
extends Enum<Mode211> {
    public final Item item;
    public static final /* enum */ Mode211 CRYSTAL;
    private static final /* synthetic */ Mode211[] CONST_2775;
    public static final /* enum */ Mode211 CRAPPLE;
    public static final /* enum */ Mode211 SHIELD;
    public static final /* enum */ Mode211 GAPPLE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode211 valueOf(String string) {
        long l = longValue ^ 0x196F213F44E6L;
        String string2 = string;
        Class<Mode211> clazz = Mode211.class;
        return Enum.valueOf(clazz, string2);
    }

    private static /* synthetic */ Mode211[] getMode211Array() {
        long l = longValue ^ 0xE5050F9918L;
        Mode211[] mode211Array = new Mode211[4];
        mode211Array[3 & 4] = CRYSTAL;
        mode211Array[3 & 5] = GAPPLE;
        mode211Array[2] = CRAPPLE;
        mode211Array[3] = SHIELD;
        return mode211Array;
    }

    public static Mode211[] values() {
        long l = longValue ^ 0x2072ED5FC13DL;
        return (Mode211[])CONST_2775.clone();
    }

    private Mode211(Item object) {
        Mode211 mode211 = mode2112;
        Mode211 mode2112 = object;
        object = mode211;
        object.item = mode2112;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Mode211.longValue = VectorUtil.calcUtil3_2(-4451913028344861329L, 2132992645041491568L, MethodHandles.lookup().lookupClass()).calcLong_10(65530651544614L);
                var9 = Mode211.longValue ^ 110998708842972L;
                Mode211.listOfObject = new Object[24];
                Mode211.listOfString = new String[24];
                Mode211.doVoid_760();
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
                var5_5 = "\u009aj\u0012\u00e0\u00c7V\u0014\u00fd\b\u00a1\u0086\u0083\u00bb\u00af\u00d5\u0099H";
                var7_6 = "\u009aj\u0012\u00e0\u00c7V\u0014\u00fd\b\u00a1\u0086\u0083\u00bb\u00af\u00d5\u0099H".length();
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
                    var0_3[var6_4++] = Mode211.calcString_709(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "w\u0085\u0094\u0096\u001e\u00a4\u000bq\b~\u00b9\u00c0\u001b!\u009f\rl";
                    var7_6 = "w\u0085\u0094\u0096\u001e\u00a4\u000bq\b~\u00b9\u00c0\u001b!\u009f\rl".length();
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
                    var0_3[var6_4++] = Mode211.calcString_709(var8_9).intern();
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
        var11_10 = var0_3[2];
        Mode211.CRYSTAL = new Mode211(net.minecraft.world.item.Items.END_CRYSTAL);
        var14_11 = var0_3[0];
        Mode211.GAPPLE = new Mode211(net.minecraft.world.item.Items.ENCHANTED_GOLDEN_APPLE);
        var17_12 = var0_3[3];
        Mode211.CRAPPLE = new Mode211(net.minecraft.world.item.Items.GOLDEN_APPLE);
        var20_13 = var0_3[1];
        Mode211.SHIELD = new Mode211(net.minecraft.world.item.Items.SHIELD);
        Mode211.CONST_2775 = Mode211.getMode211Array();
    }

    private static String calcString_709(byte[] byArray) {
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

    private static int calcInt_920(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 39;
            case 2 -> 34;
            case 3 -> 58;
            case 4 -> 16;
            case 5 -> 35;
            case 6 -> 11;
            case 7 -> 46;
            case 8 -> 59;
            case 9 -> 17;
            case 10 -> 45;
            case 11 -> 1;
            case 12 -> 60;
            case 13 -> 8;
            case 14 -> 26;
            case 15 -> 28;
            case 16 -> 53;
            case 17 -> 24;
            case 18 -> 12;
            case 19 -> 55;
            case 20 -> 47;
            case 21 -> 31;
            case 22 -> 30;
            case 23 -> 62;
            case 24 -> 54;
            case 25 -> 33;
            case 26 -> 38;
            case 27 -> 29;
            case 28 -> 21;
            case 29 -> 6;
            case 30 -> 15;
            case 31 -> 50;
            case 32 -> 63;
            case 33 -> 4;
            case 34 -> 18;
            case 35 -> 19;
            case 36 -> 48;
            case 37 -> 2;
            case 38 -> 43;
            case 39 -> 7;
            case 40 -> 27;
            case 41 -> 42;
            case 42 -> 32;
            case 43 -> 9;
            case 44 -> 23;
            case 45 -> 22;
            case 46 -> 57;
            case 47 -> 61;
            case 48 -> 10;
            case 49 -> 25;
            case 50 -> 37;
            case 51 -> 41;
            case 52 -> 0;
            case 53 -> 13;
            case 54 -> 14;
            case 55 -> 36;
            case 56 -> 44;
            case 57 -> 52;
            case 58 -> 49;
            case 59 -> 40;
            case 60 -> 3;
            case 61 -> 5;
            case 62 -> 56;
            default -> 51;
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
        Mode211.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_760() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "8\u0012v2\u001f^$\btn\u0005J4\u000b?\u007f\u0001B2\u000ee2\u0004F'\f?\u0392";
        objectArray[1] = "b5yUP*K\feORvQ\u0018uL\u0019gU\u0010sIC*P\u0014fK\u0019\u038a\u0002";
        objectArray[2] = "v;\u0012\u0001-r}4\u0003NFpi7";
        objectArray[3] = "\n\u00155Y9T\u0001\u001a$\u0016TT\u0001\u00070";
        objectArray[4] = "\u0007-zK_7\f\"k\u0004\"/\u001f%bM";
        objectArray[5] = "I\u0007Gk-~I\u0007P7!qSLP)!dT=\u0002}p%";
        objectArray[6] = "\u0005i\u0014:\u0004\u001b\u0005i\u0003f\b\u0014\u001f\"\u0003x\b\u0001\u0018SQ#P@";
        objectArray[7] = "{I&)\u001e*gS$u\u0004>wPod\u0003-q\u00154s\u00053g\u0015\u0011f\u0005-";
        objectArray[8] = "\u0019\u0013\u0006\u0018$-0*\u001a\u0002&q*>\n\u0001m`.6\f\u00047-+2\u0019\u0006m\u038dy";
        objectArray[9] = "f}Q\\\u0018\u0012zgS\u0000\u0002\u0006jd\u0018\u0011\u0006\u000elaB\\\u000b\u0017`!C\u001bD\"ej[\u0017\u0004\u0013KnE\u0017";
        objectArray[10] = "sV\u000b\u0015#exY\u001aZBksR\u001e\u0000";
        objectArray[11] = "\f\u0016CBS\n\u000e\u0014A\u00116XQBELa\u0006\u000b\u0017\u0018 \nQ]FP\u0019\u000fN^S";
        objectArray[12] = "M\n_\u001f\rkLQ\u0001\u0007mvp\u000fZ\u0019\u000f1KX\n\u001d\fZK\u000e\u0004\u001f\u0006a\u001c^\u0000\u001cm";
        objectArray[13] = "VKr\u001b&\tL\u000b2}\rof`Q4\u00025VKr\u001b&\tL\u000b2";
        objectArray[14] = ".0?dP[4p\u007f\u0002k'\u000e\r\u0004N0\u0006??&b\f\u001c\u007f\u007f";
        objectArray[15] = "{\u0017\u0018VN'aWX0\u0517\u001b'\u0004\u0003N@&v\u0001\u0016N.";
        objectArray[16] = "+B\u0016Zs\u001b)@\u0014\t\u0016Iv\u0016\u0010TA\u0017,EK8*@z\u0012\u0005\u0001/_y\u0007";
        objectArray[17] = "OMA4,5\n\\Wr\u001dw\u001fRF#Zgv\f\\?wc\f]Xrb\tM\f_,v2\u001a\\[/\u001d0\rLA\u007f!u\u001cZ\u0007N";
        objectArray[18] = "\u0004\u001e\r%P\f\u001e^MC\u008d0X\r\u0016=^\r\t\b\u0003=";
        objectArray[19] = "8#\"UxZ:! \u0006\u001d\bew$[JV>'}7!\u0001is1\u000e$\u001ejf";
        objectArray[20] = "\\0\u000f2A&^2\ra$t\u0001d\t<s*\\7VP\u0018}\r`\u001ci\u001db\u000eu";
        objectArray[21] = "G\u0004=\u0017%N]D}q\u000e(o,\u001a5\brG\u0004=\u0017%N]D}";
        objectArray[22] = "8\u000f\u00123-H}\u0007J2B\u0003\u0006R\u00119 D=\u0005A=#/=SO?)\u0014j\u0003K<B";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "\u001f\u0016lO:\u0019\u0005V,)\u0015l&>WdZD\u000e\u0019uIf^NY";
    }

    private static Class calcClass_674(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode211.calcInt_920(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode211.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2022(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2023(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2024(long l, long l2) {
        int n = Mode211.calcInt_920(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode211.calcClass_674(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode211.calcClass_674(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode211.calcField_2022(clazz3, string2, clazz2)) != null) {
                    Mode211.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode211.calcField_2023(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode211.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode211.calcClass_674(735589932386832L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2022(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2023(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2024(long l, long l2) {
        int n = Mode211.calcInt_920(l, l2);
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
                clazz3 = Mode211.calcClass_674(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode211.calcClass_674(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode211.calcMethod_2022(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode211.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode211.calcClass_674(735589932386832L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode211.calcMethod_2023(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode211.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode211.calcClass_674(735589932386832L, 0L);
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

    private static MethodHandle calcMethodHandle_674(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == 'c' || c == 'o' || c == '\u00ec') {
                field = Mode211.calcField_2024(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode211.calcMethod_2024(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_923(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode211.calcMethodHandle_674(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1045(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode211.class, "calcObject_923", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

