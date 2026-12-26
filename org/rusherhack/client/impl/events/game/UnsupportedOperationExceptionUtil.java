/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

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
import net.minecraft.core.BlockPos;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventDirectionBlockPos;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class UnsupportedOperationExceptionUtil
extends EventDirectionBlockPos {
    private static final long longValue = VectorUtil.calcUtil3_2(1398097290403056600L, 7519171628983991899L, MethodHandles.lookup().lookupClass()).calcLong_10(191457999920620L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void setCancelled(boolean bl) {
        long l = longValue ^ 0x664B13B23C7EL;
        boolean bl2 = bl;
        UnsupportedOperationExceptionUtil unsupportedOperationExceptionUtil = this;
        throw new UnsupportedOperationException(Timer.calcString_1251(string));
    }

    public UnsupportedOperationExceptionUtil(BlockPos object) {
        UnsupportedOperationExceptionUtil unsupportedOperationExceptionUtil = unsupportedOperationExceptionUtil2;
        UnsupportedOperationExceptionUtil unsupportedOperationExceptionUtil2 = object;
        object = unsupportedOperationExceptionUtil;
        super((BlockPos)unsupportedOperationExceptionUtil2, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[4];
        listOfString = new String[4];
        UnsupportedOperationExceptionUtil.doVoid_260();
        long l = longValue ^ 0x2910D1D591CFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00ed\u00cbn)\u000e=\u0018\u00eb\u001fwH\u00b4\u00adM\u0083\u009c\u00c8\u00853\u00e3\u009b\u00bd/\u00b6".getBytes("ISO-8859-1"));
                string = UnsupportedOperationExceptionUtil.calcString_170(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_170(byte[] byArray) {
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

    private static int calcInt_281(long l, long l2) {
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
            case 0 -> 43;
            case 1 -> 55;
            case 2 -> 17;
            case 3 -> 51;
            case 4 -> 26;
            case 5 -> 7;
            case 6 -> 44;
            case 7 -> 28;
            case 8 -> 25;
            case 9 -> 22;
            case 10 -> 40;
            case 11 -> 50;
            case 12 -> 42;
            case 13 -> 47;
            case 14 -> 61;
            case 15 -> 53;
            case 16 -> 31;
            case 17 -> 5;
            case 18 -> 56;
            case 19 -> 3;
            case 20 -> 41;
            case 21 -> 12;
            case 22 -> 62;
            case 23 -> 9;
            case 24 -> 16;
            case 25 -> 38;
            case 26 -> 36;
            case 27 -> 60;
            case 28 -> 14;
            case 29 -> 29;
            case 30 -> 32;
            case 31 -> 8;
            case 32 -> 46;
            case 33 -> 35;
            case 34 -> 63;
            case 35 -> 10;
            case 36 -> 49;
            case 37 -> 30;
            case 38 -> 52;
            case 39 -> 11;
            case 40 -> 34;
            case 41 -> 48;
            case 42 -> 6;
            case 43 -> 59;
            case 44 -> 4;
            case 45 -> 0;
            case 46 -> 18;
            case 47 -> 45;
            case 48 -> 33;
            case 49 -> 27;
            case 50 -> 19;
            case 51 -> 54;
            case 52 -> 13;
            case 53 -> 24;
            case 54 -> 15;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 20;
            case 58 -> 37;
            case 59 -> 1;
            case 60 -> 57;
            case 61 -> 2;
            case 62 -> 39;
            default -> 23;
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
        UnsupportedOperationExceptionUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_260() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "i) \u0007\nCu3\"[\u0010We0iJ\u0017Dcu2]\u0011Zuu\u0013@\u0015St";
        objectArray[1] = "\rwz\u000e24\u0006xkAO,\u0015\u007fb\b";
        objectArray[2] = "\u0003.\u000e=Fc\b!\u001fr'm\u0003*\u001b(";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "C^\u0017i+U\u0002W\u001d\u0003f>A\u000f\b3vG\u0014Z\u000e`J\u0007DT_?3R\u0011R\f\u0003";
    }

    private static Class calcClass_250(long l, long l2) {
        Class<?> clazz = null;
        int n = UnsupportedOperationExceptionUtil.calcInt_281(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            UnsupportedOperationExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_750(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_751(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_752(long l, long l2) {
        int n = UnsupportedOperationExceptionUtil.calcInt_281(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = UnsupportedOperationExceptionUtil.calcClass_250(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = UnsupportedOperationExceptionUtil.calcClass_250(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = UnsupportedOperationExceptionUtil.calcField_750(clazz3, string2, clazz2)) != null) {
                    UnsupportedOperationExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = UnsupportedOperationExceptionUtil.calcField_751(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        UnsupportedOperationExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = UnsupportedOperationExceptionUtil.calcClass_250(190355742249418L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_750(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_751(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_752(long l, long l2) {
        int n = UnsupportedOperationExceptionUtil.calcInt_281(l, l2);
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
                clazz3 = UnsupportedOperationExceptionUtil.calcClass_250(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = UnsupportedOperationExceptionUtil.calcClass_250(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = UnsupportedOperationExceptionUtil.calcMethod_750(clazz, string, clazz2, n2, classArray2)) != null) {
                        UnsupportedOperationExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = UnsupportedOperationExceptionUtil.calcClass_250(190355742249418L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = UnsupportedOperationExceptionUtil.calcMethod_751(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        UnsupportedOperationExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = UnsupportedOperationExceptionUtil.calcClass_250(190355742249418L, 0L);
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

    private static MethodHandle calcMethodHandle_250(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00fb' || c == 'q' || c == '\u00c6') {
                field = UnsupportedOperationExceptionUtil.calcField_752(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = UnsupportedOperationExceptionUtil.calcMethod_752(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_305(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = UnsupportedOperationExceptionUtil.calcMethodHandle_250(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_321(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UnsupportedOperationExceptionUtil.class, "calcObject_305", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

