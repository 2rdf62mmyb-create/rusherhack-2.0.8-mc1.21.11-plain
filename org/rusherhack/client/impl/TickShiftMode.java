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

public final class TickShiftMode
extends Enum<TickShiftMode> {
    private static final /* synthetic */ TickShiftMode[] CONST_1096;
    public static final /* enum */ TickShiftMode TIMER;
    public static final /* enum */ TickShiftMode NORMAL;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private static /* synthetic */ TickShiftMode[] getTickShiftModeArray() {
        long l = longValue ^ 0x6379EF2C084EL;
        TickShiftMode[] tickShiftModeArray = new TickShiftMode[2];
        tickShiftModeArray[2 & 5] = NORMAL;
        tickShiftModeArray[3 >> 1] = TIMER;
        return tickShiftModeArray;
    }

    public static TickShiftMode[] values() {
        long l = longValue ^ 0x46D3B526E516L;
        return (TickShiftMode[])CONST_1096.clone();
    }

    private TickShiftMode() {
        int n2 = n;
        TickShiftMode tickShiftMode = this;
    }

    public static TickShiftMode valueOf(String string) {
        long l = longValue ^ 0x6B2F369F13C8L;
        return Enum.valueOf(TickShiftMode.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7819204261267845166L, 4934964935228696142L, MethodHandles.lookup().lookupClass()).calcLong_10(66842256427669L);
        long l = longValue ^ 0x5EA39D5C8BD8L;
        listOfObject = new Object[14];
        listOfString = new String[14];
        TickShiftMode.doVoid_378();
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00be>\u00b6\u001bE[\u00b6\u0013\b\u0091\bG\u00c1\u00f1]}x";
        int n2 = "\u00be>\u00b6\u001bE[\u00b6\u0013\b\u0091\bG\u00c1\u00f1]}x".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TickShiftMode.calcString_239(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new TickShiftMode();
                TIMER = new TickShiftMode();
                CONST_1096 = TickShiftMode.getTickShiftModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_239(byte[] byArray) {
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

    private static int calcInt_397(long l, long l2) {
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
            case 1 -> 15;
            case 2 -> 6;
            case 3 -> 1;
            case 4 -> 4;
            case 5 -> 27;
            case 6 -> 36;
            case 7 -> 17;
            case 8 -> 43;
            case 9 -> 48;
            case 10 -> 61;
            case 11 -> 25;
            case 12 -> 59;
            case 13 -> 52;
            case 14 -> 62;
            case 15 -> 9;
            case 16 -> 44;
            case 17 -> 14;
            case 18 -> 40;
            case 19 -> 53;
            case 20 -> 12;
            case 21 -> 54;
            case 22 -> 31;
            case 23 -> 45;
            case 24 -> 19;
            case 25 -> 26;
            case 26 -> 21;
            case 27 -> 10;
            case 28 -> 39;
            case 29 -> 34;
            case 30 -> 16;
            case 31 -> 58;
            case 32 -> 20;
            case 33 -> 63;
            case 34 -> 57;
            case 35 -> 24;
            case 36 -> 5;
            case 37 -> 49;
            case 38 -> 41;
            case 39 -> 3;
            case 40 -> 18;
            case 41 -> 60;
            case 42 -> 30;
            case 43 -> 32;
            case 44 -> 46;
            case 45 -> 33;
            case 46 -> 42;
            case 47 -> 28;
            case 48 -> 38;
            case 49 -> 56;
            case 50 -> 35;
            case 51 -> 50;
            case 52 -> 7;
            case 53 -> 29;
            case 54 -> 55;
            case 55 -> 37;
            case 56 -> 22;
            case 57 -> 2;
            case 58 -> 51;
            case 59 -> 23;
            case 60 -> 0;
            case 61 -> 13;
            case 62 -> 47;
            default -> 8;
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
        TickShiftMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_378() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Pg_yq\u0014L}]%k\u0000\\~\u00164o\bZ{Lyj\fOy\u0016\u008b";
        objectArray[1] = "wR\u001b\u0003T\u0015^k\u0007\u0019VID\u007f\u0017\u001a\u001dX@w\u0011\u001fG\u0015Es\u0004\u001d\u001d\u00e7\u0017";
        objectArray[2] = "T3\r\r\u001cp_<\u001cBwrK?";
        objectArray[3] = "?*>%Gs4%/j*s48;";
        objectArray[4] = "\u0002}\u0018Jp\u0002\tr\t\u0005\r\u001a\u001au\u0000L";
        objectArray[5] = "\u0004v2-a\u0015\u0018l0q{\u0001\bo{`\u007f\t\u000ej!-r\u0010\u0002*'f}\u0004\u000ev{Qv\u000e\u000fa'@|\u000e\u001fa-w";
        objectArray[6] = "h#$HmzA\u001a8Ro&[\u000e(Q$7_\u0006.T~zZ\u0002;V$\u0088\b";
        objectArray[7] = "\u0015\u0011o0|\u0016\u001e\u001e~\u007f\u001d\u0018\u0015\u0015z%";
        objectArray[8] = "\u001dJ\u0015H\u0004(\u001cD\u0014-\u01e3JOJJ@U.\u001eNM\u0014";
        objectArray[9] = "%;F\u0004Mf$5Ga.E\u000e\u001b$a\u001cis3A\u0003\u001dgr";
        objectArray[10] = "L/:\u0011)C\u0010(0\u0012\u0019Swq3\u0014d\u0014\u000b'\u007f\u000fp\u007fM9+\u0003r\u0003\u001bu0\u0017\u0019";
        objectArray[11] = "qWZ7f\fpY[R\u001f)E\u007f+\u0016Y\u0000r\u0002\u0007m;\u0001|\u0003";
        objectArray[12] = "C\u0005Y}\u0003f\u001c\u0005Fb|~\u0013\u0011[j;nzO\u001ae\u0005~\u0010\u0004T{\u001e\u0000@\u0007Lz\u0017|\u0016KWn|9\n\n\\x\u001af\n\u0015C\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "TH\u0017:\u0010\u001eUF\u0016_s|\u0006HH2A\u0018WLOf/";
    }

    private static Class calcClass_335(long l, long l2) {
        Class<?> clazz = null;
        int n = TickShiftMode.calcInt_397(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TickShiftMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1005(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1006(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1007(long l, long l2) {
        int n = TickShiftMode.calcInt_397(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = TickShiftMode.calcClass_335(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TickShiftMode.calcClass_335(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TickShiftMode.calcField_1005(clazz3, string2, clazz2)) != null) {
                    TickShiftMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TickShiftMode.calcField_1006(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TickShiftMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TickShiftMode.calcClass_335(538289215963821L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1005(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1006(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1007(long l, long l2) {
        int n = TickShiftMode.calcInt_397(l, l2);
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
                clazz3 = TickShiftMode.calcClass_335(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TickShiftMode.calcClass_335(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TickShiftMode.calcMethod_1005(clazz, string, clazz2, n2, classArray2)) != null) {
                        TickShiftMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TickShiftMode.calcClass_335(538289215963821L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TickShiftMode.calcMethod_1006(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TickShiftMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TickShiftMode.calcClass_335(538289215963821L, 0L);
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

    private static MethodHandle calcMethodHandle_335(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00c3' || c == '\u00d1' || c == '\u00de') {
                field = TickShiftMode.calcField_1007(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TickShiftMode.calcMethod_1007(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'i' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_416(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TickShiftMode.calcMethodHandle_335(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_445(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TickShiftMode.class, "calcObject_416", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

