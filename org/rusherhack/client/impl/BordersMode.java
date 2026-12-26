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

public final class BordersMode
extends Enum<BordersMode> {
    public static final /* enum */ BordersMode PLAYER;
    public static final /* enum */ BordersMode VOID;
    public static final /* enum */ BordersMode SKY;
    private static final /* synthetic */ BordersMode[] CONST_2929;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private BordersMode() {
        int n2 = n;
        BordersMode bordersMode = this;
    }

    private static /* synthetic */ BordersMode[] getBordersModeArray() {
        long l = longValue ^ 0x1866E3100DDBL;
        BordersMode[] bordersModeArray = new BordersMode[3];
        bordersModeArray[2 & 5] = VOID;
        bordersModeArray[2 ^ 3] = SKY;
        bordersModeArray[2] = PLAYER;
        return bordersModeArray;
    }

    public static BordersMode valueOf(String string) {
        long l = longValue ^ 0x4103CB11FED6L;
        return Enum.valueOf(BordersMode.class, string);
    }

    public static BordersMode[] values() {
        long l = longValue ^ 0x53BA380B8E11L;
        return (BordersMode[])CONST_2929.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-8713264712517163966L, -1339609849395590690L, MethodHandles.lookup().lookupClass()).calcLong_10(10410035769355L);
        long l = longValue ^ 0x18464EF41ED6L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        BordersMode.doVoid_810();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00a6y\u00bc\u00f7\u00c7\u00b9#\u00b5\b\u00cd\u00d2\u00db\u008a`9\u00d9\u0085\b\u0082:\u00aaP\u00e3\u00da\u0017\u00f6";
        int n2 = "\u00a6y\u00bc\u00f7\u00c7\u00b9#\u00b5\b\u00cd\u00d2\u00db\u008a`9\u00d9\u0085\b\u0082:\u00aaP\u00e3\u00da\u0017\u00f6".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BordersMode.calcString_776(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VOID = new BordersMode();
                SKY = new BordersMode();
                PLAYER = new BordersMode();
                CONST_2929 = BordersMode.getBordersModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_776(byte[] byArray) {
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

    private static int calcInt_989(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 5;
            case 2 -> 41;
            case 3 -> 63;
            case 4 -> 24;
            case 5 -> 19;
            case 6 -> 10;
            case 7 -> 47;
            case 8 -> 54;
            case 9 -> 27;
            case 10 -> 40;
            case 11 -> 8;
            case 12 -> 14;
            case 13 -> 38;
            case 14 -> 18;
            case 15 -> 7;
            case 16 -> 1;
            case 17 -> 21;
            case 18 -> 43;
            case 19 -> 9;
            case 20 -> 46;
            case 21 -> 25;
            case 22 -> 45;
            case 23 -> 59;
            case 24 -> 53;
            case 25 -> 30;
            case 26 -> 48;
            case 27 -> 52;
            case 28 -> 29;
            case 29 -> 4;
            case 30 -> 32;
            case 31 -> 2;
            case 32 -> 33;
            case 33 -> 22;
            case 34 -> 50;
            case 35 -> 42;
            case 36 -> 31;
            case 37 -> 34;
            case 38 -> 37;
            case 39 -> 6;
            case 40 -> 49;
            case 41 -> 28;
            case 42 -> 17;
            case 43 -> 58;
            case 44 -> 44;
            case 45 -> 60;
            case 46 -> 23;
            case 47 -> 62;
            case 48 -> 3;
            case 49 -> 56;
            case 50 -> 36;
            case 51 -> 16;
            case 52 -> 55;
            case 53 -> 15;
            case 54 -> 39;
            case 55 -> 26;
            case 56 -> 13;
            case 57 -> 57;
            case 58 -> 12;
            case 59 -> 61;
            case 60 -> 35;
            case 61 -> 11;
            case 62 -> 51;
            default -> 20;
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
        BordersMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_810() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "lX>%S,pB<yI8`AwhM0fD-%H4sFw\u03d1";
        objectArray[1] = "w!l\u000f$'^\u0018p\u0015&{D\f`\u0016mj@\u0004f\u00137'E\u0000s\u0011m\u03d3\u0017";
        objectArray[2] = "3QnE\\f/Kl\u0019Fr?H'\bAa9\rk\u0002@wra`\u0005J^=Mh\fKa\u001eBz\u000e";
        objectArray[3] = "]i,YTUVf=\u0016)MEa4_";
        objectArray[4] = "r\u000eFds_[7Z~q\u0003A#J}:\u0012E+Lx`_@/Yz:\u03ab\u0012";
        objectArray[5] = "-HW>xb1RUbbv!Q\u001esee'\u0014S\u007fgz#TT>ze-YUcy~,]\u001eSez/[^tZe-YUcy~,]cyd|";
        objectArray[6] = "5P\u00196\u0001\u0006>_\byj\u0004*\\";
        objectArray[7] = "p\u0014_B8*{\u001bN\rU*{\u0006Z";
        objectArray[8] = "{KO-\u001b]pD^bzS{OZ8";
        objectArray[9] = "oe\\J\u001aSdvR+x~@U|q \\hiP\u0011IW{g";
        objectArray[10] = "zY:.Im8\u0002?\"$<@Z6+D`=\u0011~~@\u0010zPj'Tm1\u0018?#$";
        objectArray[11] = "f\u0013#,7h4\u0017\u007f'\u000eo3\u000eo'I\u007fZW| k\u007fbS,sb\u0011`Z~*~l+\u0012+.\u000e-#[tsw\u007f'\u0007\u007fJ";
        objectArray[12] = "L\u001ao\u001bP\u0016G\taz\u0382\u007f\u0011@x\u0002\u001a\u001eJ\u0003aBj";
        objectArray[13] = "\u001cO\u001aTs\u0003\u0017\\\u00145\u0012)+.\u0011T$\u000b@G\u001aG*";
        objectArray[14] = "P\u0006:\r.C[\u00154l\u0553*\r\\-\u0014dKV\u001f4T";
        objectArray[15] = "\u000b)X$a&\u0007h^f\u0011k7(\u00115q7JcY`uG\r\"M9a:Fj\u0018=\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "=K0m|T6X>\f\u0018z\u001af]j'P:\u00104a4^";
    }

    private static Class calcClass_719(long l, long l2) {
        Class<?> clazz = null;
        int n = BordersMode.calcInt_989(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BordersMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2157(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2158(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2159(long l, long l2) {
        int n = BordersMode.calcInt_989(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BordersMode.calcClass_719(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BordersMode.calcClass_719(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BordersMode.calcField_2157(clazz3, string2, clazz2)) != null) {
                    BordersMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BordersMode.calcField_2158(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BordersMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BordersMode.calcClass_719(604062900414540L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2157(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2158(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2159(long l, long l2) {
        int n = BordersMode.calcInt_989(l, l2);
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
                clazz3 = BordersMode.calcClass_719(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BordersMode.calcClass_719(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BordersMode.calcMethod_2157(clazz, string, clazz2, n2, classArray2)) != null) {
                        BordersMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BordersMode.calcClass_719(604062900414540L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BordersMode.calcMethod_2158(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BordersMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BordersMode.calcClass_719(604062900414540L, 0L);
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

    private static MethodHandle calcMethodHandle_719(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00f0' || c == '\u00cd' || c == 'v') {
                field = BordersMode.calcField_2159(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BordersMode.calcMethod_2159(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_993(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BordersMode.calcMethodHandle_719(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1128(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BordersMode.class, "calcObject_993", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

