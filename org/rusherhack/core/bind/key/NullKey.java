/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.bind.key;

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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class NullKey
implements IKey {
    public static final NullKey INSTANCE;
    private static boolean boolValue;
    private static final long longValue;
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public boolean isKeyDown() {
        return (3 & 4) != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(4965164012152476020L, -5229311326070592018L, MethodHandles.lookup().lookupClass()).calcLong_10(52127159792728L);
        long l = longValue ^ 0x5868C74E2E61L;
        listOfObject = new Object[9];
        listOfString = new String[9];
        NullKey.doVoid_1144();
        if (NullKey.isEnabled_2484()) {
            NullKey.setBool_45(true);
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
                byte[] byArray3 = cipher.doFinal("\u00ab\u00a9R$\u001cW\u00e3\u0093".getBytes("ISO-8859-1"));
                string = NullKey.calcString_1180(byArray3).intern();
                INSTANCE = new NullKey();
                NullKey.listOfString[1] = "java/lang/Boolean";
                NullKey.listOfString[2] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    @Override
    public String getLabel(boolean bl) {
        long l = longValue ^ 0x1E436F70FEEEL;
        boolean bl2 = bl;
        NullKey nullKey = this;
        return Pair.calcString_1249(string);
    }

    public static void setBool_45(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_2483() {
        return boolValue;
    }

    public static boolean isEnabled_2484() {
        boolean bl = NullKey.isEnabled_2483();
        return !bl;
    }

    private static IdentifierException calcclass_151_546(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1180(byte[] byArray) {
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

    private static int calcInt_1433(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 60;
            case 2 -> 7;
            case 3 -> 58;
            case 4 -> 31;
            case 5 -> 41;
            case 6 -> 13;
            case 7 -> 29;
            case 8 -> 20;
            case 9 -> 23;
            case 10 -> 10;
            case 11 -> 32;
            case 12 -> 45;
            case 13 -> 44;
            case 14 -> 55;
            case 15 -> 19;
            case 16 -> 26;
            case 17 -> 56;
            case 18 -> 5;
            case 19 -> 38;
            case 20 -> 11;
            case 21 -> 9;
            case 22 -> 50;
            case 23 -> 43;
            case 24 -> 1;
            case 25 -> 37;
            case 26 -> 8;
            case 27 -> 24;
            case 28 -> 16;
            case 29 -> 57;
            case 30 -> 36;
            case 31 -> 27;
            case 32 -> 15;
            case 33 -> 49;
            case 34 -> 52;
            case 35 -> 42;
            case 36 -> 53;
            case 37 -> 18;
            case 38 -> 17;
            case 39 -> 62;
            case 40 -> 0;
            case 41 -> 4;
            case 42 -> 59;
            case 43 -> 39;
            case 44 -> 30;
            case 45 -> 54;
            case 46 -> 21;
            case 47 -> 48;
            case 48 -> 35;
            case 49 -> 61;
            case 50 -> 12;
            case 51 -> 6;
            case 52 -> 14;
            case 53 -> 63;
            case 54 -> 25;
            case 55 -> 2;
            case 56 -> 28;
            case 57 -> 40;
            case 58 -> 51;
            case 59 -> 33;
            case 60 -> 22;
            case 61 -> 3;
            case 62 -> 47;
            default -> 34;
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
        NullKey.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1144() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O\u000f|i\bES\u0015~5\u0012QC\u00165$\u0015BESy.\u0014T\u000e\u0016~>T~U\u0011w\f\u001fI";
        objectArray[1] = Boolean.TYPE;
        NullKey.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        NullKey.listOfString[2] = "java/lang/Void";
        objectArray[3] = "z/\u001a+Q\u0016f5\u0018wK\u0002v6SfL\u0011ps\bqJ\u000ffs-dJ\u0011";
        objectArray[4] = "dGJ(\u000eBoH[gsZ|OR.";
        objectArray[5] = "U\ff\u0017j\u0002^\u0003wX\u000b\fU\bs\u0002";
        objectArray[6] = "\u0003=Nn\u001d\u001b@cFey\u000f9e\u0011m\u001cQ\u0001\"\u0017o\u001b#\u0002gGg\u000b\u001bEaE`y";
        objectArray[7] = "\u0017^~*%NM\u0011!W\u057e\"KH$f1C\rZv)O\u001b\rP#>0\u001d\u001cJ\"W";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "$0xr\u000bM~\u007f'\u000f\u04f3!x&\">\u001f@>4pqa";
    }

    private static Class calcClass_1025(long l, long l2) {
        Class<?> clazz = null;
        int n = NullKey.calcInt_1433(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NullKey.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3075(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3076(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3077(long l, long l2) {
        int n = NullKey.calcInt_1433(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = NullKey.calcClass_1025(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NullKey.calcClass_1025(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NullKey.calcField_3075(clazz3, string2, clazz2)) != null) {
                    NullKey.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NullKey.calcField_3076(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NullKey.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NullKey.calcClass_1025(382123110972192L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3075(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3076(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3077(long l, long l2) {
        int n = NullKey.calcInt_1433(l, l2);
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
                clazz3 = NullKey.calcClass_1025(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NullKey.calcClass_1025(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NullKey.calcMethod_3075(clazz, string, clazz2, n2, classArray2)) != null) {
                        NullKey.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NullKey.calcClass_1025(382123110972192L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NullKey.calcMethod_3076(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NullKey.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NullKey.calcClass_1025(382123110972192L, 0L);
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

    private static MethodHandle calcMethodHandle_1025(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'z' || c == '\u00c3' || c == '\u00a5' || c == 'a') {
                field = NullKey.calcField_3077(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NullKey.calcMethod_3077(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1439(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NullKey.calcMethodHandle_1025(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1644(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NullKey.class, "calcObject_1439", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

