/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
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
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil3;
import org.rusherhack.local.LocalAccess;

public abstract class AbstractGraphic
implements IGraphic {
    private final int intValue;
    private final int intValue_1;
    private final int intValue_2;
    private final byte[] listOfByte;
    private final int intValue_3;
    private static boolean boolValue;
    private static final long longValue;
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public int getWidth() {
        long l = longValue ^ 0x6FC7724B5D7DL;
        return this.intValue_2;
    }

    @Override
    public int getHeight() {
        long l = longValue ^ 0x5C2F1C8750F8L;
        return this.intValue;
    }

    @Override
    public int getYOffset() {
        long l = longValue ^ 0x448B00A54B80L;
        return this.intValue_1;
    }

    @Override
    public InputStream openInputStream() {
        long l = longValue ^ 0x1FEECA0372C6L;
        return new ByteArrayInputStream(this.listOfByte);
    }

    @Override
    public int getXOffset() {
        long l = longValue ^ 0xDFB4898FE26L;
        return this.intValue_3;
    }

    public AbstractGraphic(InputStream inputStream, int n, int n2, int n3, int n4) {
        AbstractGraphic abstractGraphic;
        block6: {
            AbstractGraphic abstractGraphic2;
            block5: {
                long l = longValue ^ 0x3CC7690B760BL;
                abstractGraphic = inputStream2;
                if (inputStream == null) {
                    throw new IOException(IllegalStateExceptionUtil3.calcString_199(string));
                }
                InputStream inputStream2 = inputStream;
                try {
                    abstractGraphic.listOfByte = inputStream.readAllBytes();
                    if (inputStream2 == null) break block5;
                    abstractGraphic2 = abstractGraphic;
                }
                catch (Throwable throwable) {
                    Throwable throwable2;
                    if (inputStream2 != null) {
                        inputStream2.close();
                        throwable2 = throwable;
                    } else {
                        throwable2 = throwable;
                    }
                    throw throwable2;
                }
                inputStream2.close();
                break block6;
            }
            abstractGraphic2 = abstractGraphic;
        }
        abstractGraphic2.intValue_2 = n;
        AbstractGraphic abstractGraphic3 = abstractGraphic;
        abstractGraphic.intValue = n2;
        abstractGraphic3.intValue_3 = n3;
        abstractGraphic3.intValue_1 = n4;
    }

    public static void setBool_2(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_96() {
        return boolValue;
    }

    public static boolean isEnabled_97() {
        boolean bl = AbstractGraphic.isEnabled_96();
        return !bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-91416899593700434L, 2680255410317485396L, MethodHandles.lookup().lookupClass()).calcLong_10(109783375216700L);
        long l = longValue ^ 0x1B3B1F52D1ABL;
        listOfObject = new Object[22];
        listOfString = new String[22];
        AbstractGraphic.doVoid_103();
        if (!AbstractGraphic.isEnabled_96()) {
            AbstractGraphic.setBool_2(true);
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
                byte[] byArray3 = cipher.doFinal(";:\u00e00\u00f8\u00ef\u0085\u00be\u00035\u00d2\u008d\u009d\u00fe\u00e2\u0089\u00b2\u0087q\u008f\u00d0\r\u0018E".getBytes("ISO-8859-1"));
                string = AbstractGraphic.calcString_52(byArray3).intern();
                AbstractGraphic.listOfString[1] = "java/lang/Integer";
                AbstractGraphic.listOfString[5] = "java/lang/Void";
                AbstractGraphic.listOfString[9] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_47(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_52(byte[] byArray) {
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

    private static int calcInt_109(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 3;
            case 2 -> 61;
            case 3 -> 9;
            case 4 -> 12;
            case 5 -> 10;
            case 6 -> 53;
            case 7 -> 1;
            case 8 -> 0;
            case 9 -> 35;
            case 10 -> 8;
            case 11 -> 51;
            case 12 -> 30;
            case 13 -> 48;
            case 14 -> 31;
            case 15 -> 40;
            case 16 -> 2;
            case 17 -> 39;
            case 18 -> 23;
            case 19 -> 26;
            case 20 -> 49;
            case 21 -> 36;
            case 22 -> 14;
            case 23 -> 33;
            case 24 -> 11;
            case 25 -> 45;
            case 26 -> 5;
            case 27 -> 54;
            case 28 -> 55;
            case 29 -> 7;
            case 30 -> 47;
            case 31 -> 32;
            case 32 -> 28;
            case 33 -> 13;
            case 34 -> 57;
            case 35 -> 4;
            case 36 -> 18;
            case 37 -> 38;
            case 38 -> 52;
            case 39 -> 25;
            case 40 -> 63;
            case 41 -> 58;
            case 42 -> 22;
            case 43 -> 24;
            case 44 -> 17;
            case 45 -> 44;
            case 46 -> 50;
            case 47 -> 34;
            case 48 -> 37;
            case 49 -> 20;
            case 50 -> 15;
            case 51 -> 56;
            case 52 -> 21;
            case 53 -> 42;
            case 54 -> 43;
            case 55 -> 46;
            case 56 -> 60;
            case 57 -> 59;
            case 58 -> 19;
            case 59 -> 27;
            case 60 -> 6;
            case 61 -> 29;
            case 62 -> 41;
            default -> 16;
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
        AbstractGraphic.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_103() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\tZ@9uh\u0015@Beo|\u0005C\ttkt\u0003FS9fm\u000f\u0006Uriy\u0003Z\tpu|\u0016@Nt)\\\u0004[Sef~\u0012oUvwu\u000fK";
        objectArray[1] = Integer.TYPE;
        AbstractGraphic.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "Dd)K|DX~+\u0017fPH}`\u0006bXNx:Kg\\[z`\u0017k_Os<K\u0263";
        objectArray[3] = "f\u0003xI\u0011&m\fi\u0006l>~\u000b`O";
        objectArray[4] = ")&\u001d\u00060 ,i\"\tn<7\u0014\u001f\u0015{(.";
        objectArray[5] = Void.TYPE;
        AbstractGraphic.listOfString[5] = "java/lang/Void";
        objectArray[6] = "\u0000e";
        objectArray[7] = "\u0004M|5c,\u000fBmz\u0019(\u001cC}5/,\u000b";
        objectArray[8] = "as";
        objectArray[9] = Boolean.TYPE;
        AbstractGraphic.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = "$~\t1\\U/q\u0018~=[$z\u001c$";
        objectArray[11] = "\u0012\u001f3q<'C\u001f2\u0018\u0121CBFab;,@D+z";
        objectArray[12] = "\u0014\u001c\u00185\f^E\u001c\u0019\\\u00a1:GK\t=RU\u0018A\f$h\u0001\t\u001f\u001b&\u0006\u0002\u0004YL\\";
        objectArray[13] = ")\t\rF\u0016\u0012i\u0005JLf\u0245\u0010OZKV\u0010aHN@\u0001`*\u001fY\u0012\u0016\u0011-\u000bREf";
        objectArray[14] = "n\u0017:\u0014EqoQbQ8n8Alg\\p\u001fY|CC\u0014hL8T[{jNrL8";
        objectArray[15] = "\u0019(\u00010m\u0019H(\u0000Y\u051c}J\u007f\u001083\u0012\u0015u\u0015!\t";
        objectArray[16] = "HI8\u0005G\"I\u000f`@:,\u0017\u0011yR:|\u0003HkET\u007f\u000e\u000e<?";
        objectArray[17] = "\n|%^]A[|$7\u024a%\u0016 pQA\u001e]1w";
        objectArray[18] = "{\u0018\u0007)\u0001-#\u0016B&ct*Ead\u001be<DAb\u000eqF\u0014\u000b$S\u007fvL\u0005a\\\u001d}Y\u0004p\u0019s~TB'c";
        objectArray[19] = "k6^R`#:6_;\u025eGwj\u000b]||<{\f";
        objectArray[20] = "`gt\u0011\u000f\u00061gux\u01b8b|;!\u001e\u0013Y7*&";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "\tv7pPxXv6\u0019\u0540\u001c\u0015*b\u007fL'^;e";
    }

    private static Class calcClass_103(long l, long l2) {
        Class<?> clazz = null;
        int n = AbstractGraphic.calcInt_109(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AbstractGraphic.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_309(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_310(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_311(long l, long l2) {
        int n = AbstractGraphic.calcInt_109(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AbstractGraphic.calcClass_103(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AbstractGraphic.calcClass_103(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AbstractGraphic.calcField_309(clazz3, string2, clazz2)) != null) {
                    AbstractGraphic.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AbstractGraphic.calcField_310(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AbstractGraphic.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AbstractGraphic.calcClass_103(765281939001963L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_309(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_310(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_311(long l, long l2) {
        int n = AbstractGraphic.calcInt_109(l, l2);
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
                clazz3 = AbstractGraphic.calcClass_103(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AbstractGraphic.calcClass_103(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AbstractGraphic.calcMethod_309(clazz, string, clazz2, n2, classArray2)) != null) {
                        AbstractGraphic.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AbstractGraphic.calcClass_103(765281939001963L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AbstractGraphic.calcMethod_310(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AbstractGraphic.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AbstractGraphic.calcClass_103(765281939001963L, 0L);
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

    private static MethodHandle calcMethodHandle_103(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == '\u00e7' || c == '\u00a3' || c == 'h') {
                field = AbstractGraphic.calcField_311(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AbstractGraphic.calcMethod_311(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_121(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AbstractGraphic.calcMethodHandle_103(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_124(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractGraphic.class, "calcObject_121", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

