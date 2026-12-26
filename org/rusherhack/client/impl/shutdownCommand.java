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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class shutdownCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor
    public String getString() {
        long l = longValue ^ 0x68DF53F82D81L;
        Globals.Minecraft.method_1592();
        long cfr_ignored_0 = 0x44AE3214FB6441C4L ^ l;
        return "Stopping";
    }

    public shutdownCommand() {
        long l = longValue ^ 0x1E961022D9FBL;
        shutdownCommand shutdownCommand2 = this;
        long cfr_ignored_0 = 0x40B4F1A7C4587853L ^ l;
        long cfr_ignored_1 = 0x770C2E592E1E5D5AL ^ l;
        super("shutdown", "Stop the client");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x5686C6EE069522AAL ^ l;
        stringArray[2 & 5] = "stop";
        long cfr_ignored_3 = 0x4F82208335BB48CAL ^ l;
        stringArray[4 ^ 5] = "end";
        long cfr_ignored_4 = 0x3C3B3840E08E80A2L ^ l;
        stringArray[2] = "exit";
        shutdownCommand2.addAliases(stringArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                shutdownCommand.longValue = VectorUtil.calcUtil3_2(4573110341710680184L, -2730337772730911115L, MethodHandles.lookup().lookupClass()).calcLong_10(272991733608834L);
                shutdownCommand.listOfObject = new Object[14];
                shutdownCommand.listOfString_2 = new String[14];
                shutdownCommand.doVoid_591();
                shutdownCommand.map = new HashMap<K, V>(13);
                var0 = shutdownCommand.longValue ^ 99567950198568L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "\u00c4\u00c9\u00bf\u0096\bZ4i\u00e0I\u0016d\u0080\u00ca=\u00ea \u00ba\u00efE\u000e\u008aQ\u0093h?H{kq;(\u00b6b\u0095-\u0012\u00b6-\u0087\u00c8ty\u0087\u00d8^e\u00fe\u00ee \u00f9F\rD,\u00a8\u0015zZZ\u00ed\u00ae\u00c1PP+\u008d\u0002v\u0092\u00c6#\u00ac\u0000\b\u00ae\t\u00c1Q\u00c7\u00ad\u00b9\u0010f\u00c2\u00d7\u0095X\b\u000f\u0088\u0000\u0014K^\u00f2\u0088\u0000~";
                var8_6 = "\u00c4\u00c9\u00bf\u0096\bZ4i\u00e0I\u0016d\u0080\u00ca=\u00ea \u00ba\u00efE\u000e\u008aQ\u0093h?H{kq;(\u00b6b\u0095-\u0012\u00b6-\u0087\u00c8ty\u0087\u00d8^e\u00fe\u00ee \u00f9F\rD,\u00a8\u0015zZZ\u00ed\u00ae\u00c1PP+\u008d\u0002v\u0092\u00c6#\u00ac\u0000\b\u00ae\t\u00c1Q\u00c7\u00ad\u00b9\u0010f\u00c2\u00d7\u0095X\b\u000f\u0088\u0000\u0014K^\u00f2\u0088\u0000~".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = shutdownCommand.calcString_485(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00b3\u00d8&\u0004o\u00a8\u00c4\u00aaE\u00eb\u00ce%\n=\u00f9c\u0018\u00cc#\u00d0Rt\u00a0\u0081n\u008f|\u00adt\u00f0\u0004\u00ad\u008b\u00db\u001f\u00cdj\u0090gmH";
                    var8_6 = "\u00b3\u00d8&\u0004o\u00a8\u00c4\u00aaE\u00eb\u00ce%\n=\u00f9c\u0018\u00cc#\u00d0Rt\u00a0\u0081n\u008f|\u00adt\u00f0\u0004\u00ad\u008b\u00db\u001f\u00cdj\u0090gmH".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = shutdownCommand.calcString_485(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl54:
                // 1 sources

                ** continue;
            }
        }
        shutdownCommand.listOfString = var9_3;
        shutdownCommand.listOfString_1 = new String[6];
        shutdownCommand.listOfString[0] = "+\u00e8=?r\u00ac\u00eb\r";
        shutdownCommand.listOfString_2[3] = "java/lang/Void";
    }

    private static String calcString_485(byte[] byArray) {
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

    private static String calcString_486(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x190C;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            shutdownCommand.listOfString_1[n2] = shutdownCommand.calcString_485(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_691(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = shutdownCommand.calcString_486(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_777(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_694(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 63;
            case 2 -> 34;
            case 3 -> 20;
            case 4 -> 58;
            case 5 -> 14;
            case 6 -> 21;
            case 7 -> 50;
            case 8 -> 1;
            case 9 -> 26;
            case 10 -> 29;
            case 11 -> 27;
            case 12 -> 33;
            case 13 -> 9;
            case 14 -> 52;
            case 15 -> 19;
            case 16 -> 42;
            case 17 -> 60;
            case 18 -> 25;
            case 19 -> 51;
            case 20 -> 53;
            case 21 -> 10;
            case 22 -> 61;
            case 23 -> 30;
            case 24 -> 56;
            case 25 -> 49;
            case 26 -> 38;
            case 27 -> 17;
            case 28 -> 54;
            case 29 -> 0;
            case 30 -> 22;
            case 31 -> 3;
            case 32 -> 37;
            case 33 -> 15;
            case 34 -> 55;
            case 35 -> 40;
            case 36 -> 43;
            case 37 -> 46;
            case 38 -> 7;
            case 39 -> 45;
            case 40 -> 8;
            case 41 -> 62;
            case 42 -> 57;
            case 43 -> 4;
            case 44 -> 31;
            case 45 -> 2;
            case 46 -> 59;
            case 47 -> 36;
            case 48 -> 32;
            case 49 -> 44;
            case 50 -> 5;
            case 51 -> 6;
            case 52 -> 16;
            case 53 -> 41;
            case 54 -> 35;
            case 55 -> 12;
            case 56 -> 13;
            case 57 -> 48;
            case 58 -> 39;
            case 59 -> 11;
            case 60 -> 47;
            case 61 -> 23;
            case 62 -> 18;
            default -> 24;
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
        shutdownCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_591() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Ss\bl{\u0004Oi\n0a\u0010_jA!f\u0003Y/\r+g\u0015\u0012C\u0006,m<]o\u000e%l\u0003~`\u001c'";
        objectArray[1] = "1+B!\\):$Sn!1)#Z'";
        objectArray[2] = ">\u0012@{\u000e{>\u0012W'\u0002t$YW9\u0002a#(\u0007dS";
        objectArray[3] = Void.TYPE;
        shutdownCommand.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "P$\u0010ED\u0003L>\u0012\u0019^\u0017\\=Y\bZ\u001fZ8\u0003EW\u0006Vx0\u0007Y\u0014^:\u0004";
        objectArray[5] = "\u0007RM?K]\u001bHOcQI\u000bK\u0004rVZ\r\u000eI~TE\tNN?xJ\u001bTXpZ\\+OG|XF\f";
        objectArray[6] = "PYS\u00020Q%yX\r!\u001eXaK\n(W0";
        objectArray[7] = "\u0000A;V*/\u001c[9\n0;\fXr\u001b43\n](V9*\u0006\u001d.\u001d6>\nAr<*;\u0018~3\u001c=";
        objectArray[8] = "&\b:cy|-\u0007+,\u0018r&\f/v";
        objectArray[9] = "W`X'\"`\\5\u0017@d\u0005L#T;/>D#\u000b@8w\u0001*\u000e{0w^Q";
        objectArray[10] = "3\u0016tz\u0012\ns\u001c~n/\u000bg\u0010zlC93Q+1/T5\u0002qa\u0015\u00126\u0011w\u000b";
        objectArray[11] = "|9/'\u001e0-x{tr?++\\|\u0013?<*n\u0018N6v(d%\u0002-yz\u0015\"M8,-/dN+*G";
        objectArray[12] = "4V\u0019\u0005\u00166}V\u0005\u0017{odh_\u0012\u0015{2\f\u001f\u0018\u001fo";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "({*\u0002DGu#/ByV\u00157fF\u0002\u001d.?f\u0019y\ngzo\u001cB\u0002g%\u0014";
    }

    private static Class calcClass_520(long l, long l2) {
        Class<?> clazz = null;
        int n = shutdownCommand.calcInt_694(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            shutdownCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1560(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1561(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1562(long l, long l2) {
        int n = shutdownCommand.calcInt_694(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = shutdownCommand.calcClass_520(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = shutdownCommand.calcClass_520(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = shutdownCommand.calcField_1560(clazz3, string2, clazz2)) != null) {
                    shutdownCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = shutdownCommand.calcField_1561(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        shutdownCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = shutdownCommand.calcClass_520(610540022397485L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1560(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1561(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1562(long l, long l2) {
        int n = shutdownCommand.calcInt_694(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = shutdownCommand.calcClass_520(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = shutdownCommand.calcClass_520(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = shutdownCommand.calcMethod_1560(clazz, string, clazz2, n2, classArray2)) != null) {
                        shutdownCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = shutdownCommand.calcClass_520(610540022397485L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = shutdownCommand.calcMethod_1561(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        shutdownCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = shutdownCommand.calcClass_520(610540022397485L, 0L);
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

    private static MethodHandle calcMethodHandle_520(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == 'c' || c == '\u00d1' || c == '\u00c0') {
                field = shutdownCommand.calcField_1562(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = shutdownCommand.calcMethod_1562(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_692(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = shutdownCommand.calcMethodHandle_520(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_778(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(shutdownCommand.class, "calcObject_691", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(shutdownCommand.class, "calcObject_692", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

