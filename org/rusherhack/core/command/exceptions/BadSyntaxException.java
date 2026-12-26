/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class BadSyntaxException
extends CommandException {
    private static final long longValue = VectorUtil.calcUtil3_2(-3940538030974229719L, -5528433101741180374L, MethodHandles.lookup().lookupClass()).calcLong_10(60035484203848L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public BadSyntaxException(String object) {
        long l = longValue ^ 0x42A48E9492EBL;
        BadSyntaxException badSyntaxException = object2;
        Object object2 = object;
        object = badSyntaxException;
        long cfr_ignored_0 = 0xA78907B5477F0BFL ^ l;
        ((CommandException)object)("Syntax error: " + (String)object2);
    }

    @Override
    public boolean shouldPrintSyntax() {
        long l = longValue ^ 0x6C628FA1CB5CL;
        if (this.getContext() != null) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public BadSyntaxException(String string, CommandProcessingSink object) {
        long l = longValue ^ 0x7D2071847478L;
        BadSyntaxException badSyntaxException = object2;
        Object object2 = object;
        object = badSyntaxException;
        long cfr_ignored_0 = 0x350BAE91E72FFD74L ^ l;
        ((CommandException)object)("Syntax error: " + string, (CommandProcessingSink)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[7];
        listOfString_2 = new String[7];
        BadSyntaxException.doVoid_1162();
        map = new HashMap(13);
        long l = longValue ^ 0x4FE0B331831BL;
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
        String string = "R\u00db\u00dbY\u0019\u00ca\u00af\u00c1\u00ff\u00e3`h\u0085^|0\u00cc\u00ef\u0085\u008cF\u0098\u00ea  \u00c81%P\u00a8x\u009e\u0001\u00015\u0007:\u00d5\u00d2EW|\u00df\u00f6\u00bdsj\u0001\u00c0A\u00d5\u00ae8<\u009b\u00ae7";
        int n2 = "R\u00db\u00dbY\u0019\u00ca\u00af\u00c1\u00ff\u00e3`h\u0085^|0\u00cc\u00ef\u0085\u008cF\u0098\u00ea  \u00c81%P\u00a8x\u009e\u0001\u00015\u0007:\u00d5\u00d2EW|\u00df\u00f6\u00bdsj\u0001\u00c0A\u00d5\u00ae8<\u009b\u00ae7".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BadSyntaxException.calcString_1197(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                BadSyntaxException.listOfString[0] = "\u00d2\u00bdR\u0096'e~\u00e8\t\tI\u0082\u00e2vfy";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_557(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1197(byte[] byArray) {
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

    private static String calcString_1198(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57DF;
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
            BadSyntaxException.listOfString_1[n2] = BadSyntaxException.calcString_1197(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1461(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BadSyntaxException.calcString_1198(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1667(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1453(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 23;
            case 2 -> 48;
            case 3 -> 50;
            case 4 -> 62;
            case 5 -> 11;
            case 6 -> 59;
            case 7 -> 47;
            case 8 -> 13;
            case 9 -> 37;
            case 10 -> 26;
            case 11 -> 49;
            case 12 -> 20;
            case 13 -> 42;
            case 14 -> 34;
            case 15 -> 38;
            case 16 -> 9;
            case 17 -> 32;
            case 18 -> 27;
            case 19 -> 54;
            case 20 -> 46;
            case 21 -> 19;
            case 22 -> 39;
            case 23 -> 63;
            case 24 -> 15;
            case 25 -> 22;
            case 26 -> 28;
            case 27 -> 7;
            case 28 -> 12;
            case 29 -> 35;
            case 30 -> 36;
            case 31 -> 53;
            case 32 -> 21;
            case 33 -> 24;
            case 34 -> 3;
            case 35 -> 33;
            case 36 -> 6;
            case 37 -> 30;
            case 38 -> 29;
            case 39 -> 16;
            case 40 -> 0;
            case 41 -> 51;
            case 42 -> 1;
            case 43 -> 58;
            case 44 -> 60;
            case 45 -> 55;
            case 46 -> 18;
            case 47 -> 25;
            case 48 -> 43;
            case 49 -> 57;
            case 50 -> 44;
            case 51 -> 56;
            case 52 -> 40;
            case 53 -> 5;
            case 54 -> 31;
            case 55 -> 10;
            case 56 -> 61;
            case 57 -> 45;
            case 58 -> 4;
            case 59 -> 2;
            case 60 -> 14;
            case 61 -> 8;
            case 62 -> 52;
            default -> 17;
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
        BadSyntaxException.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1162() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t\u0016ePy\u000eh\fg\fc\u001ax\u000f,\u001dd\t~Ja\u0011f\u0016z\nfPn\u0003x\u0001r\nb\u0014u\u0017,<j\u001fH\u001dl\nj\u0003^\u001ca\u001b{\u000fr\u000bl";
        objectArray[1] = "\u0004VI\u0014%E\u0004V^H)J\u001e\u001d^V)_\u0019l\f\u000fy";
        objectArray[2] = "nRxjm3rHz6w'bK1'p4d\u000e|+r+`N{jz>bEo0v)oS1\u0007p+lAq Z>bEo0v)o";
        objectArray[3] = "\u007f>M\u0018NHc$ODT\\s'\u0004USOubIYQPq\"N\u0018LO\u007f/OEOT~+\u0004uSP}-DRlO\u007f/OEOT~+y_RV";
        objectArray[4] = "|u>\u0006Wfwz/I6h|q+\u0013";
        objectArray[5] = "\u001cS&\u0013Q|\u0014^)sH\u0018\b_>\u001c\u0010(\u0013^bsZ$\u0014\fhCA%Hc";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u001fJk\r;#\u001f^f\u0010\u0006'KOL\n`4KC{m<0F\\j\u0004avKK\u0007";
    }

    private static Class calcClass_1043(long l, long l2) {
        Class<?> clazz = null;
        int n = BadSyntaxException.calcInt_1453(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BadSyntaxException.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3129(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3130(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3131(long l, long l2) {
        int n = BadSyntaxException.calcInt_1453(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BadSyntaxException.calcClass_1043(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BadSyntaxException.calcClass_1043(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BadSyntaxException.calcField_3129(clazz3, string2, clazz2)) != null) {
                    BadSyntaxException.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BadSyntaxException.calcField_3130(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BadSyntaxException.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BadSyntaxException.calcClass_1043(304607578063381L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3129(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3130(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3131(long l, long l2) {
        int n = BadSyntaxException.calcInt_1453(l, l2);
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
                clazz3 = BadSyntaxException.calcClass_1043(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BadSyntaxException.calcClass_1043(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BadSyntaxException.calcMethod_3129(clazz, string, clazz2, n2, classArray2)) != null) {
                        BadSyntaxException.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BadSyntaxException.calcClass_1043(304607578063381L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BadSyntaxException.calcMethod_3130(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BadSyntaxException.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BadSyntaxException.calcClass_1043(304607578063381L, 0L);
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

    private static MethodHandle calcMethodHandle_1043(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c2' || c == '\u00c5' || c == 'q' || c == '\u00e9') {
                field = BadSyntaxException.calcField_3131(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BadSyntaxException.calcMethod_3131(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1462(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BadSyntaxException.calcMethodHandle_1043(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1668(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BadSyntaxException.class, "calcObject_1461", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BadSyntaxException.class, "calcObject_1462", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

