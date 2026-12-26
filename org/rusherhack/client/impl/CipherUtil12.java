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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.JsonArrayUtil;
import org.rusherhack.client.impl.KeyboardKeyManager;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil12
extends JsonArrayUtil {
    private static final long longValue = VectorUtil.calcUtil3_2(-4612947791546460273L, 8343901783343954004L, MethodHandles.lookup().lookupClass()).calcLong_10(179005475982835L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CipherUtil12(KeyboardKeyManager object) {
        CipherUtil12 cipherUtil12 = object2;
        Object object2 = object;
        object = cipherUtil12;
        ((JsonArrayUtil)object)((KeyboardKeyManager)object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean method(String object) {
        long l = longValue ^ 0x4FA24D4E06D3L;
        Setting[] settingArray = KeyboardKeyManager.getSettingArray_17();
        CipherUtil12 cipherUtil12 = object2;
        Object object2 = object;
        object = cipherUtil12;
        long cfr_ignored_0 = 0x4FC375D0DA423D40L ^ l;
        boolean bl = ((String)object2).toLowerCase().startsWith("feature_module_toggle_");
        if (settingArray == null) return bl;
        if (bl) return false;
        long cfr_ignored_1 = 0x2206542E478E003BL ^ l;
        bl = ((String)object2).toLowerCase().startsWith("macro_");
        if (settingArray == null) return bl;
        if (bl) return false;
        return 3 >> 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[11];
        listOfString_2 = new String[11];
        CipherUtil12.doVoid_517();
        map = new HashMap(13);
        long l = longValue ^ 0x1D579C740E64L;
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
        String string = "H\u0095\u00a3/\u001c\u0090\u00df\u00c4\u00d4\u00f9)J\u0084)\"\u00f4(h\u00ad\u00e9\u008f\u0004u\"\u00b9:\u0017=\u00d8oAC\u00b4r\u00ad\u00d40\u00b6Wt\u00c2\u00b4+,\u0090Hq\u00c1\u00b6\u00ee\u00a4\u00ca\u00b4?\u001a\u00b9\u00fe";
        int n2 = "H\u0095\u00a3/\u001c\u0090\u00df\u00c4\u00d4\u00f9)J\u0084)\"\u00f4(h\u00ad\u00e9\u008f\u0004u\"\u00b9:\u0017=\u00d8oAC\u00b4r\u00ad\u00d40\u00b6Wt\u00c2\u00b4+,\u0090Hq\u00c1\u00b6\u00ee\u00a4\u00ca\u00b4?\u001a\u00b9\u00fe".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil12.calcString_394(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                CipherUtil12.listOfString[0] = "Q\u00c9\u00bf\u00d6\u009f\u0093n_";
                CipherUtil12.listOfString_2[5] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_239(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_394(byte[] byArray) {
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

    private static String calcString_395(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x432;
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
            CipherUtil12.listOfString_1[n2] = CipherUtil12.calcString_394(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_591(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil12.calcString_395(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_658(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_589(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 35;
            case 2 -> 37;
            case 3 -> 44;
            case 4 -> 0;
            case 5 -> 34;
            case 6 -> 4;
            case 7 -> 29;
            case 8 -> 55;
            case 9 -> 12;
            case 10 -> 60;
            case 11 -> 33;
            case 12 -> 25;
            case 13 -> 17;
            case 14 -> 20;
            case 15 -> 3;
            case 16 -> 30;
            case 17 -> 50;
            case 18 -> 59;
            case 19 -> 47;
            case 20 -> 53;
            case 21 -> 42;
            case 22 -> 19;
            case 23 -> 54;
            case 24 -> 31;
            case 25 -> 16;
            case 26 -> 9;
            case 27 -> 46;
            case 28 -> 41;
            case 29 -> 52;
            case 30 -> 40;
            case 31 -> 6;
            case 32 -> 2;
            case 33 -> 57;
            case 34 -> 36;
            case 35 -> 45;
            case 36 -> 38;
            case 37 -> 10;
            case 38 -> 61;
            case 39 -> 18;
            case 40 -> 58;
            case 41 -> 63;
            case 42 -> 48;
            case 43 -> 27;
            case 44 -> 1;
            case 45 -> 32;
            case 46 -> 62;
            case 47 -> 24;
            case 48 -> 23;
            case 49 -> 49;
            case 50 -> 11;
            case 51 -> 22;
            case 52 -> 7;
            case 53 -> 51;
            case 54 -> 21;
            case 55 -> 14;
            case 56 -> 15;
            case 57 -> 8;
            case 58 -> 13;
            case 59 -> 43;
            case 60 -> 39;
            case 61 -> 5;
            case 62 -> 28;
            default -> 56;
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
        CipherUtil12.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_517() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001e{^(bt\u0002a\\tx`\u0012b\u0017e|h\u0014gM(yl\u0001e\u0017\u0181";
        objectArray[1] = "N\u0019a83QN\u0019vd?^TRvz?KS#$#o";
        objectArray[2] = "~K\u0015*\u001f\u007fbQ\u0017v\u0005krR\\g\u0001ctW\u0006*\u0004gaU\\\u0104";
        objectArray[3] = "mQ6\u001dC5Dh*\u0007Ai^|:\u0004\nxYo<AW~Bi0\u0001C5ex-\u001bMuQ&";
        objectArray[4] = "\u001fG\u0004twy\u0014H\u0015;\na\u0007O\u001cr";
        objectArray[5] = Boolean.TYPE;
        CipherUtil12.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "D\\\u000b\u0000|]OS\u001aO\u001dSDX\u001e\u0015";
        objectArray[7] = "[bd7c[P\u007fp\t4gCv9t\"\u001cR~h\t%\u001f\u000bsvr4\u0017Z\u000e";
        objectArray[8] = "(q7.C[t$6&2Gosq;IcrfkG\tW/sz U\u0002.{\u000b|IXsub7\f\\/\u001a";
        objectArray[9] = "P*ggim\u0014*rd\u0011\u0459j(l$ic\u0001\"=.j\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "&S\u0018\"\u0000mz\u0006\u0019*qvz|C4\u001cpVQ_&q1v\u0004M:\u0016m#\u0005EK";
    }

    private static Class calcClass_453(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil12.calcInt_589(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil12.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1359(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1360(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1361(long l, long l2) {
        int n = CipherUtil12.calcInt_589(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil12.calcClass_453(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil12.calcClass_453(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil12.calcField_1359(clazz3, string2, clazz2)) != null) {
                    CipherUtil12.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil12.calcField_1360(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil12.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil12.calcClass_453(452310107391982L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1359(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1360(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1361(long l, long l2) {
        int n = CipherUtil12.calcInt_589(l, l2);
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
                clazz3 = CipherUtil12.calcClass_453(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil12.calcClass_453(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil12.calcMethod_1359(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil12.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil12.calcClass_453(452310107391982L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil12.calcMethod_1360(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil12.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil12.calcClass_453(452310107391982L, 0L);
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

    private static MethodHandle calcMethodHandle_453(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == 'u' || c == 'x' || c == '\u00de') {
                field = CipherUtil12.calcField_1361(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil12.calcMethod_1361(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_592(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil12.calcMethodHandle_453(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_659(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil12.class, "calcObject_591", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil12.class, "calcObject_592", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

