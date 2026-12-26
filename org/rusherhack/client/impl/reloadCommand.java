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
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.ScreenUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class reloadCommand
extends Command {
    private static final long longValue = VectorUtil.calcUtil3_2(2045248562116788332L, -4759651453615220308L, MethodHandles.lookup().lookupClass()).calcLong_10(153129617749391L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public reloadCommand() {
        long l = longValue ^ 0x7CC108F921B0L;
        long cfr_ignored_0 = 0x50561174E4C3ED8DL ^ l;
        long cfr_ignored_1 = 0x7AE014A1D5881D50L ^ l;
        super("reload", "Reloads RusherHack");
    }

    @CommandExecutor
    private void doVoid_639() {
        long l = longValue ^ 0x650576B1D2B5L;
        String string = MobEffectInstanceUtil.getString();
        if (string != null) {
            if (Globals.Minecraft.screen instanceof ScreenUtil) {
                Globals.Minecraft.screen.method_25419();
            }
            RusherHackAPI.schedule(JsonConfigurationUtil::doVoid_1131);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[17];
        listOfString_2 = new String[17];
        reloadCommand.doVoid_640();
        map = new HashMap(13);
        long l = longValue ^ 0x68E8D350D9B6L;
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
        String string = "\u00dd\u00a5p\u001a\u00ea|\rB\u00da\u00c9Fs\u008f\u00c5\u0016\b(\u00a4\u0013\u00bc\u0016m\u00b4\u00aa\u00be\u00fbf\u00ee}f\u00f5\u0082Ey\u00eb3\u00a5\u0006\u00ce\u00d36p3\u0088)\u0019L:\u0012^\u0007%,\u00df\u00e2&\u00d3";
        int n2 = "\u00dd\u00a5p\u001a\u00ea|\rB\u00da\u00c9Fs\u008f\u00c5\u0016\b(\u00a4\u0013\u00bc\u0016m\u00b4\u00aa\u00be\u00fbf\u00ee}f\u00f5\u0082Ey\u00eb3\u00a5\u0006\u00ce\u00d36p3\u0088)\u0019L:\u0012^\u0007%,\u00df\u00e2&\u00d3".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = reloadCommand.calcString_547(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                reloadCommand.listOfString_2[1] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_292(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_547(byte[] byArray) {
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

    private static String calcString_548(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2C85;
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
            reloadCommand.listOfString_1[n2] = reloadCommand.calcString_547(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_756(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = reloadCommand.calcString_548(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_850(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_758(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 60;
            case 2 -> 42;
            case 3 -> 19;
            case 4 -> 44;
            case 5 -> 29;
            case 6 -> 20;
            case 7 -> 0;
            case 8 -> 37;
            case 9 -> 3;
            case 10 -> 14;
            case 11 -> 51;
            case 12 -> 54;
            case 13 -> 15;
            case 14 -> 24;
            case 15 -> 4;
            case 16 -> 6;
            case 17 -> 47;
            case 18 -> 31;
            case 19 -> 50;
            case 20 -> 26;
            case 21 -> 11;
            case 22 -> 49;
            case 23 -> 38;
            case 24 -> 58;
            case 25 -> 59;
            case 26 -> 9;
            case 27 -> 36;
            case 28 -> 63;
            case 29 -> 8;
            case 30 -> 18;
            case 31 -> 41;
            case 32 -> 13;
            case 33 -> 2;
            case 34 -> 53;
            case 35 -> 39;
            case 36 -> 12;
            case 37 -> 52;
            case 38 -> 40;
            case 39 -> 21;
            case 40 -> 16;
            case 41 -> 45;
            case 42 -> 7;
            case 43 -> 23;
            case 44 -> 10;
            case 45 -> 56;
            case 46 -> 61;
            case 47 -> 5;
            case 48 -> 55;
            case 49 -> 43;
            case 50 -> 1;
            case 51 -> 17;
            case 52 -> 22;
            case 53 -> 35;
            case 54 -> 34;
            case 55 -> 27;
            case 56 -> 48;
            case 57 -> 33;
            case 58 -> 28;
            case 59 -> 30;
            case 60 -> 25;
            case 61 -> 32;
            case 62 -> 46;
            default -> 57;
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
        reloadCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_640() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ".i:B5\u0010.i-\u001e9\u001f4\"-\u00009\n3Sz_o";
        objectArray[1] = Void.TYPE;
        reloadCommand.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "#_8il~?E:5vj/Fq$rb)C+iwf<Aq\u00fd";
        objectArray[3] = "-\u000b\u001bX\u000f3&\u0004\n\u0017r+5\u0003\u0003^";
        objectArray[4] = "+\\s\u0002\u000bQ7Fq^\u0011E'E:O\u0015M!@`\u0002\u0018T-\u0000FY\nL!\\\\M\u001aO\u0005~]";
        objectArray[5] = "`;XQY$k4I\u001e%=d4OR\u001b-";
        objectArray[6] = ">\u001b\u0003\u001awJ\"\u0001\u0001Fm^2\u0002JWiV4\u0007\u0010\u001alR!\u0005J\u0209";
        objectArray[7] = "`\f\u000f\"l&`\f\u0018~`)zG\u0018``<}6J90";
        objectArray[8] = "K5.q*TK59-&[Q~93&NV\u000finw";
        objectArray[9] = "W\u001e{\u0014v[K\u0004yHlO[\u00072YhG]\u0002h\u0014e^QB[VkLY\u0000o";
        objectArray[10] = "\u0006\u001eGY\u00111\r\u0011V\u0016p?\u0006\u001aRL";
        objectArray[11] = "X\u000b<\u001e\tZB\u001f\"yRGA\u00145\u0015`\u0010\u0000HkH7\u0013\u0001\u000e4\u0007\u000b\u0014RJ.y";
        objectArray[12] = "\f\u001c}/W`K\u0002y)h\u02555\\-+\u0001j\u0004\u000bf*\u000f\u000b";
        objectArray[13] = "\u0017V9L\u0007m\u0019U,[zeH\u0002'X-2\u0016R~4\u001ftG\b}D\u0005`Y";
        objectArray[14] = "8\u0011F9B%lB\u0019!?.m|\u0017gE3{\u001a\u0019dP$";
        objectArray[15] = "1W2?\"\u00193U-$CRa\t8:>Mgin71\u00116\u0015j;9C\nPi,%W6W:h?)";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "/\u001a\u00075o;|M\u0004*\u00018\u0013K\r%n/p\u0010\r+mQ.\u001d\u000f#\u007f2u\u001d\u0001 \u0001";
    }

    private static Class calcClass_565(long l, long l2) {
        Class<?> clazz = null;
        int n = reloadCommand.calcInt_758(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            reloadCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1695(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1696(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1697(long l, long l2) {
        int n = reloadCommand.calcInt_758(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = reloadCommand.calcClass_565(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = reloadCommand.calcClass_565(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = reloadCommand.calcField_1695(clazz3, string2, clazz2)) != null) {
                    reloadCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = reloadCommand.calcField_1696(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        reloadCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = reloadCommand.calcClass_565(730773572825989L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1695(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1696(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1697(long l, long l2) {
        int n = reloadCommand.calcInt_758(l, l2);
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
                clazz3 = reloadCommand.calcClass_565(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = reloadCommand.calcClass_565(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = reloadCommand.calcMethod_1695(clazz, string, clazz2, n2, classArray2)) != null) {
                        reloadCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = reloadCommand.calcClass_565(730773572825989L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = reloadCommand.calcMethod_1696(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        reloadCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = reloadCommand.calcClass_565(730773572825989L, 0L);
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

    private static MethodHandle calcMethodHandle_565(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == 'D' || c == 'E' || c == 'U') {
                field = reloadCommand.calcField_1697(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'D' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = reloadCommand.calcMethod_1697(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_757(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = reloadCommand.calcMethodHandle_565(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_851(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(reloadCommand.class, "calcObject_756", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(reloadCommand.class, "calcObject_757", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

