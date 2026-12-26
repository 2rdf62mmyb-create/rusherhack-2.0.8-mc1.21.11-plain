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

public final class Mode22
extends Enum<Mode22> {
    private static final /* synthetic */ Mode22[] CONST_1735;
    public static final /* enum */ Mode22 WHITELIST;
    public static final /* enum */ Mode22 ALL;
    public static final /* enum */ Mode22 BLACKLIST;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ Mode22[] getMode22Array() {
        long l = longValue ^ 0x2CAFA557E5D0L;
        Mode22[] mode22Array = new Mode22[3];
        mode22Array[3 & 4] = ALL;
        mode22Array[4 ^ 5] = WHITELIST;
        mode22Array[2] = BLACKLIST;
        return mode22Array;
    }

    public static Mode22[] values() {
        long l = longValue ^ 0x41A30435D131L;
        return (Mode22[])CONST_1735.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-5782023843198688698L, -1934549339226104353L, MethodHandles.lookup().lookupClass()).calcLong_10(72049447979338L);
        long l = longValue ^ 0x5DD34ABBAF83L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        Mode22.doVoid_519();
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
        String string = "\u00b5\u008d\u001a09\u00a2!\u00f8\u00102~\u00015\u0002\u00ee\u00ff\u00fa\u00e7\\vS\u00c9%\u0097D\u0010\u00ea-\u00b6sKn\u009a+k\u0087\u00acV>O\u00fa\u0012";
        int n2 = "\u00b5\u008d\u001a09\u00a2!\u00f8\u00102~\u00015\u0002\u00ee\u00ff\u00fa\u00e7\\vS\u00c9%\u0097D\u0010\u00ea-\u00b6sKn\u009a+k\u0087\u00acV>O\u00fa\u0012".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Mode22.calcString_399(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Mode22();
                WHITELIST = new Mode22();
                BLACKLIST = new Mode22();
                CONST_1735 = Mode22.getMode22Array();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private Mode22() {
        int n2 = n;
        Mode22 mode22 = this;
    }

    public static Mode22 valueOf(String string) {
        long l = longValue ^ 0x1D45B96990A4L;
        return Enum.valueOf(Mode22.class, string);
    }

    private static String calcString_399(byte[] byArray) {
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

    private static int calcInt_591(long l, long l2) {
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
            case 0 -> 53;
            case 1 -> 24;
            case 2 -> 57;
            case 3 -> 11;
            case 4 -> 8;
            case 5 -> 35;
            case 6 -> 52;
            case 7 -> 9;
            case 8 -> 25;
            case 9 -> 19;
            case 10 -> 18;
            case 11 -> 27;
            case 12 -> 38;
            case 13 -> 47;
            case 14 -> 30;
            case 15 -> 7;
            case 16 -> 14;
            case 17 -> 26;
            case 18 -> 42;
            case 19 -> 33;
            case 20 -> 61;
            case 21 -> 37;
            case 22 -> 43;
            case 23 -> 21;
            case 24 -> 51;
            case 25 -> 16;
            case 26 -> 48;
            case 27 -> 44;
            case 28 -> 28;
            case 29 -> 56;
            case 30 -> 62;
            case 31 -> 6;
            case 32 -> 3;
            case 33 -> 5;
            case 34 -> 32;
            case 35 -> 20;
            case 36 -> 22;
            case 37 -> 58;
            case 38 -> 39;
            case 39 -> 40;
            case 40 -> 12;
            case 41 -> 4;
            case 42 -> 55;
            case 43 -> 13;
            case 44 -> 2;
            case 45 -> 45;
            case 46 -> 46;
            case 47 -> 0;
            case 48 -> 63;
            case 49 -> 17;
            case 50 -> 15;
            case 51 -> 29;
            case 52 -> 36;
            case 53 -> 50;
            case 54 -> 54;
            case 55 -> 34;
            case 56 -> 10;
            case 57 -> 59;
            case 58 -> 49;
            case 59 -> 1;
            case 60 -> 60;
            case 61 -> 23;
            case 62 -> 41;
            default -> 31;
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
        Mode22.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_519() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "?\u001888ev4\u0017)w\u000et \u0014";
        objectArray[1] = "\u0013s9\u000eN]\u0018|(A#]\u0018a<";
        objectArray[2] = "\":\"3lh)53|\u0011p:2:5";
        objectArray[3] = "\\\u0007Se\u0000s@\u001dQ9\u001agP\u001e\u001a(\u001eoV\u001b@e\u001bkC\u0019\u001a\u01c1";
        objectArray[4] = "\u0012z4E2.\u000e`6\u0019(:\u001ec}\b,2\u0018f'E)6\rd}\u0019%5\u0019m!E\u0561";
        objectArray[5] = ":cA`\u0006D&yC<\u001cP6z\b-\u001bC0?S:\u001d]&?k/\u0000Y\u0000eO\"\u0007";
        objectArray[6] = "t\u0001,\u007fEy]80eG%G, f\f4C$&cVyF 3a\f\u01dd\u0014";
        objectArray[7] = "ib_W\u0003N@[CM\u0001\u0012ZOSNJ\u0003^GUK\u0010N[C@IJ\u01ea\t";
        objectArray[8] = "]\u0004k1ZwV\u000bz~;y]\u0000~$";
        objectArray[9] = "XAzwg6S\u0011q6\u0017\u0232b\u0012??v;\u0018_\u007fu.";
        objectArray[10] = "Xwy:|AHgw\nk\u0019]kvM{pHoce*\u001f]-d\n,\u0012A/%wv\u0013Z&\u001bkt\u0012\t\u007f*{d\u001c9";
        objectArray[11] = "i\u001ecx\u001a\u0001bNh9j2\u00130\u0005\u000f.,\b-Yx\u0005Wi\u00015sU\\(";
        objectArray[12] = "5G\u0010\f$|cIDVF\u01f2\u000f\u000fH\u0011\u007f rUI\nv\u001e6TRPxclUIYF";
        objectArray[13] = "#N\u001eEJ'(\u001e\u0015\u0004:\u0002]e$EUq#QHN\u0005zb";
        objectArray[14] = "Kj x!X@:+9Q~5LQ\u0001\u0015u*Y\u001ax>\u000eKuvsn\u0005\n";
        objectArray[15] = "('GD\u0017h}t\u0004\u001d&#\u0014&Y\u0005\u001f1i|X\u001e\u0016\u000f-}CD\u0018rw|XM&";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "ES,``8N\u0003'!\u0010\u0223\u007f\u0000i(q5\u0005M)b)T";
    }

    private static Class calcClass_455(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode22.calcInt_591(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode22.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1365(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1366(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1367(long l, long l2) {
        int n = Mode22.calcInt_591(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode22.calcClass_455(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode22.calcClass_455(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode22.calcField_1365(clazz3, string2, clazz2)) != null) {
                    Mode22.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode22.calcField_1366(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode22.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode22.calcClass_455(623634781557194L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1365(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1366(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1367(long l, long l2) {
        int n = Mode22.calcInt_591(l, l2);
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
                clazz3 = Mode22.calcClass_455(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode22.calcClass_455(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode22.calcMethod_1365(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode22.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode22.calcClass_455(623634781557194L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode22.calcMethod_1366(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode22.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode22.calcClass_455(623634781557194L, 0L);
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

    private static MethodHandle calcMethodHandle_455(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c8' || c == '\u00ea' || c == '\u00c9' || c == '\u00ed') {
                field = Mode22.calcField_1367(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode22.calcMethod_1367(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_595(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode22.calcMethodHandle_455(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_662(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode22.class, "calcObject_595", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

