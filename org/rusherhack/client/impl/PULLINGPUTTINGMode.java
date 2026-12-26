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

public final class PULLINGPUTTINGMode
extends Enum<PULLINGPUTTINGMode> {
    public static final /* enum */ PULLINGPUTTINGMode PULLING;
    public static final /* enum */ PULLINGPUTTINGMode PUTTING;
    private static final /* synthetic */ PULLINGPUTTINGMode[] CONST_1720;
    public static final /* enum */ PULLINGPUTTINGMode IDLING;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private PULLINGPUTTINGMode() {
        int n2 = n;
        PULLINGPUTTINGMode pULLINGPUTTINGMode = this;
    }

    public static PULLINGPUTTINGMode[] values() {
        long l = longValue ^ 0x68EA7A22A604L;
        return (PULLINGPUTTINGMode[])CONST_1720.clone();
    }

    public static PULLINGPUTTINGMode valueOf(String string) {
        long l = longValue ^ 0x6DEF75866D1EL;
        return Enum.valueOf(PULLINGPUTTINGMode.class, string);
    }

    private static /* synthetic */ PULLINGPUTTINGMode[] getPULLINGPUTTINGModeArray() {
        long l = longValue ^ 0x5F4DECF72187L;
        PULLINGPUTTINGMode[] pULLINGPUTTINGModeArray = new PULLINGPUTTINGMode[3];
        pULLINGPUTTINGModeArray[3 >> 2] = IDLING;
        pULLINGPUTTINGModeArray[4 ^ 5] = PUTTING;
        pULLINGPUTTINGModeArray[2] = PULLING;
        return pULLINGPUTTINGModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7675812159160541732L, 1059597055416579030L, MethodHandles.lookup().lookupClass()).calcLong_10(161449135842665L);
        long l = longValue ^ 0x1C0A40D57D20L;
        listOfObject = new Object[17];
        listOfString = new String[17];
        PULLINGPUTTINGMode.doVoid_506();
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
        String string = "[\u00d2\u00b4\u00ba\u00b1\\H\u00ff\b:\u00ef\u0017\u00db:\u0095\u0005\u00c8\bH|P\u00d9\u00c0o\u0089F";
        int n2 = "[\u00d2\u00b4\u00ba\u00b1\\H\u00ff\b:\u00ef\u0017\u00db:\u0095\u0005\u00c8\bH|P\u00d9\u00c0o\u0089F".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PULLINGPUTTINGMode.calcString_378(byArray3).intern();
            if ((n4 += n3) >= n2) {
                IDLING = new PULLINGPUTTINGMode();
                PUTTING = new PULLINGPUTTINGMode();
                PULLING = new PULLINGPUTTINGMode();
                CONST_1720 = PULLINGPUTTINGMode.getPULLINGPUTTINGModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_378(byte[] byArray) {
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

    private static int calcInt_574(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 6;
            case 2 -> 57;
            case 3 -> 23;
            case 4 -> 58;
            case 5 -> 16;
            case 6 -> 22;
            case 7 -> 15;
            case 8 -> 40;
            case 9 -> 63;
            case 10 -> 20;
            case 11 -> 49;
            case 12 -> 54;
            case 13 -> 12;
            case 14 -> 24;
            case 15 -> 26;
            case 16 -> 60;
            case 17 -> 44;
            case 18 -> 0;
            case 19 -> 14;
            case 20 -> 4;
            case 21 -> 43;
            case 22 -> 28;
            case 23 -> 56;
            case 24 -> 7;
            case 25 -> 5;
            case 26 -> 29;
            case 27 -> 35;
            case 28 -> 21;
            case 29 -> 48;
            case 30 -> 37;
            case 31 -> 17;
            case 32 -> 41;
            case 33 -> 11;
            case 34 -> 30;
            case 35 -> 50;
            case 36 -> 33;
            case 37 -> 10;
            case 38 -> 1;
            case 39 -> 13;
            case 40 -> 27;
            case 41 -> 42;
            case 42 -> 32;
            case 43 -> 25;
            case 44 -> 51;
            case 45 -> 3;
            case 46 -> 9;
            case 47 -> 55;
            case 48 -> 59;
            case 49 -> 52;
            case 50 -> 46;
            case 51 -> 45;
            case 52 -> 39;
            case 53 -> 8;
            case 54 -> 36;
            case 55 -> 53;
            case 56 -> 34;
            case 57 -> 18;
            case 58 -> 61;
            case 59 -> 2;
            case 60 -> 31;
            case 61 -> 62;
            case 62 -> 38;
            default -> 19;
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
        PULLINGPUTTINGMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_506() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001bKi*Ta\u0007QkvNu\u0017R gJ}\u0011Wz*Oy\u0004U \u017f";
        objectArray[1] = "\u0011~\u001dw\u001f98G\u0001m\u001de\"S\u0011nVt&[\u0017k\f9#_\u0002iV\u016cq";
        objectArray[2] = "/<y\t%>\u0006\u0005e\u0013'b\u001c\u0011u\u0010ls\u0018\u0019s\u00156>\u001d\u001df\u0017l\u016bO";
        objectArray[3] = "c$p\u000b~\u001d\u007f>rWd\to=9Fc\u001aixyJx\u0001j?tDx\u0001c89Qu\u0018ixYJx\u0001j?tDx\u0001c8";
        objectArray[4] = "Y5V\u00068[R:GIECA=N\u0000";
        objectArray[5] = "<|ei;\u001c fg5!\b0e,$%\u00006`vi\u038d";
        objectArray[6] = "\u0019\"Vz^\u0002\u0012-G55\u0000\u0006.";
        objectArray[7] = "\u0017\u0014\u001d\n\u0006Z\u001c\u001b\fEkZ\u001c\u0006\u0018";
        objectArray[8] = "Ilp+00BcadQ>Ihe>";
        objectArray[9] = "\"pq|\u001f\u000f?i;\u001d/%\u0002C\u0006Rn\r43!l\b\u0010-y";
        objectArray[10] = "\u000fH\\7d(\u0012Q\u0016VM\u00137f,\u0010ZN\u000fH\\7d(\u0012Q\u0016";
        objectArray[11] = "\u0003B=H\u001d%PB3K#h9\u0018p\u0013Ix\u0005GsP\u001aD\u0003_4@\u001fx\\\\w\u0013#";
        objectArray[12] = "\u0013wldc\u0013Lx?x\u0001\u001fFx,gF\u000f/ .pc\u0007O$*s;a\u0015ah`=]Jb+3\u0001]D!?hs\u0002Kr#\n";
        objectArray[13] = "\b{S\u001a\\D\u0015b\u0019{\u03f2\"UdR\u0002Q\u0019\f1\u001c\u0007-";
        objectArray[14] = "D#\r0\t1Y:GQ\u0235W\u0019<\f(\u0004l@iB-";
        objectArray[15] = "ZQI>\u00108GH\u0003_9\u0003zg9\u0019.^ZQI>\u00108GH\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "6G*ZP\u0016kGoS;\u0297\nAo\u000fQG6\u001elL\u0002{0\u0006+\\\u0007Go\u0005h\u000f;";
    }

    private static Class calcClass_443(long l, long l2) {
        Class<?> clazz = null;
        int n = PULLINGPUTTINGMode.calcInt_574(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PULLINGPUTTINGMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1329(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1330(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1331(long l, long l2) {
        int n = PULLINGPUTTINGMode.calcInt_574(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = PULLINGPUTTINGMode.calcClass_443(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PULLINGPUTTINGMode.calcClass_443(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PULLINGPUTTINGMode.calcField_1329(clazz3, string2, clazz2)) != null) {
                    PULLINGPUTTINGMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PULLINGPUTTINGMode.calcField_1330(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PULLINGPUTTINGMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PULLINGPUTTINGMode.calcClass_443(595461827614443L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1329(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1330(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1331(long l, long l2) {
        int n = PULLINGPUTTINGMode.calcInt_574(l, l2);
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
                clazz3 = PULLINGPUTTINGMode.calcClass_443(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PULLINGPUTTINGMode.calcClass_443(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PULLINGPUTTINGMode.calcMethod_1329(clazz, string, clazz2, n2, classArray2)) != null) {
                        PULLINGPUTTINGMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PULLINGPUTTINGMode.calcClass_443(595461827614443L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PULLINGPUTTINGMode.calcMethod_1330(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PULLINGPUTTINGMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PULLINGPUTTINGMode.calcClass_443(595461827614443L, 0L);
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

    private static MethodHandle calcMethodHandle_443(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == 'O' || c == '\u00d0' || c == 'z') {
                field = PULLINGPUTTINGMode.calcField_1331(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PULLINGPUTTINGMode.calcMethod_1331(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_575(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PULLINGPUTTINGMode.calcMethodHandle_443(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_640(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PULLINGPUTTINGMode.class, "calcObject_575", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

