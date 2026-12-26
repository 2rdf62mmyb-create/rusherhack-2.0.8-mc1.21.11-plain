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

public final class BOTTOMMode
extends Enum<BOTTOMMode> {
    private static final /* synthetic */ BOTTOMMode[] listOfBOTTOMMode;
    public static final /* enum */ BOTTOMMode BOTTOM;
    public static final /* enum */ BOTTOMMode TOP;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private BOTTOMMode() {
        int n2 = n;
        BOTTOMMode bOTTOMMode = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(7660084946317835012L, -1283402231241504434L, MethodHandles.lookup().lookupClass()).calcLong_10(11241985860505L);
        long l = longValue ^ 0x40A4EC77030CL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        BOTTOMMode.doVoid_488();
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
        String string = "g\u00f4\u00acwP\u00dbQ\u0018\b\u00fa\u00d8\u0085\u00bcm\u00f8\u00ad^";
        int n2 = "g\u00f4\u00acwP\u00dbQ\u0018\b\u00fa\u00d8\u0085\u00bcm\u00f8\u00ad^".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BOTTOMMode.calcString_358(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BOTTOM = new BOTTOMMode();
                TOP = new BOTTOMMode();
                listOfBOTTOMMode = BOTTOMMode.getBOTTOMModeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static BOTTOMMode[] values() {
        long l = longValue ^ 0x3A58A375E881L;
        return (BOTTOMMode[])listOfBOTTOMMode.clone();
    }

    private static /* synthetic */ BOTTOMMode[] getBOTTOMModeArray() {
        long l = longValue ^ 0x72566EE1148CL;
        BOTTOMMode[] bOTTOMModeArray = new BOTTOMMode[2];
        bOTTOMModeArray[3 & 4] = BOTTOM;
        bOTTOMModeArray[2 ^ 3] = TOP;
        return bOTTOMModeArray;
    }

    public static BOTTOMMode valueOf(String string) {
        long l = longValue ^ 0x6E82BE8E40CEL;
        return Enum.valueOf(BOTTOMMode.class, string);
    }

    private static String calcString_358(byte[] byArray) {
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

    private static int calcInt_554(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 59;
            case 2 -> 1;
            case 3 -> 15;
            case 4 -> 53;
            case 5 -> 34;
            case 6 -> 61;
            case 7 -> 33;
            case 8 -> 30;
            case 9 -> 23;
            case 10 -> 20;
            case 11 -> 49;
            case 12 -> 41;
            case 13 -> 56;
            case 14 -> 28;
            case 15 -> 38;
            case 16 -> 52;
            case 17 -> 4;
            case 18 -> 32;
            case 19 -> 22;
            case 20 -> 8;
            case 21 -> 46;
            case 22 -> 37;
            case 23 -> 55;
            case 24 -> 3;
            case 25 -> 29;
            case 26 -> 26;
            case 27 -> 7;
            case 28 -> 2;
            case 29 -> 17;
            case 30 -> 48;
            case 31 -> 50;
            case 32 -> 11;
            case 33 -> 54;
            case 34 -> 63;
            case 35 -> 9;
            case 36 -> 31;
            case 37 -> 19;
            case 38 -> 10;
            case 39 -> 62;
            case 40 -> 21;
            case 41 -> 12;
            case 42 -> 13;
            case 43 -> 47;
            case 44 -> 18;
            case 45 -> 14;
            case 46 -> 16;
            case 47 -> 40;
            case 48 -> 27;
            case 49 -> 43;
            case 50 -> 5;
            case 51 -> 36;
            case 52 -> 0;
            case 53 -> 60;
            case 54 -> 44;
            case 55 -> 42;
            case 56 -> 45;
            case 57 -> 25;
            case 58 -> 35;
            case 59 -> 39;
            case 60 -> 57;
            case 61 -> 24;
            case 62 -> 6;
            default -> 51;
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
        BOTTOMMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_488() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=\u000byp\u001d\u0016!\u0011{,\u0007\u00021\u00120=\u0003\n7\u0017jp\u0006\u000e\"\u00150\u0135";
        objectArray[1] = "u\u00169v.\u001d\\/%l,AF;5ogPB33j=\u001dG7&hg\u0158\u0015";
        objectArray[2] = "Q~T\u0013mUxGH\to\tbSX\n$\u0018f[^\u000f~Uc_K\r$\u01101";
        objectArray[3] = "\u0015>mI\u0003K\t$o\u0015\u0019_\u0019'$\u0004\u001dW\u001f\"~I\u0018S\n $\u0015\u0014P\u001e)xI\u0550";
        objectArray[4] = "_W*BMQTX;\r0IG_2D";
        objectArray[5] = "@GJQw\r\\]H\rm\u0019L^\u0003\u001ci\u0011J[YQd\bF\u001bX\u0016+\u000fF[I\u0010rVx\\C\u001bj\u000flZC\u000b`\u0016[}L\u0011a\u0014JGo\u001ev\u001d";
        objectArray[6] = "]#\u0003[s4V,\u0012\u0014\u00186B/";
        objectArray[7] = ">g\u0002P)\u00115h\u0013\u001fD\u00115u\u0007";
        objectArray[8] = "n\n\u0014+4\u0016e\u0005\u0005dU\u0018n\u000e\u0001>";
        objectArray[9] = "\u0015P\u001d3~TK_SYL('fe\u001c\u0006\u0001\u0011\u0005H!=_\u001eK";
        objectArray[10] = "|0RR+`\"?\u001c8\u000f\u001cJZ\u0003Rl1ja]]\"";
        objectArray[11] = "w>dSsC)1*9\u03e2x 9fRyG&>'\u0003\u000b";
        objectArray[12] = "\r/s<\u0010k\u000e+|co/X616(?1ow*\u00171U)'*\u001fQ\u000b/4:T;\u000fi5$omLm+$UnHbt[";
        objectArray[13] = "\u0012\u0003g CTL\f)JroE\u0004e!IPC\u0003$p";
        objectArray[14] = "ONr;X?\u0014Id0`\u01eeu\u0012e9\u00019\u001f\u0016#8\u001f\u0002OU` [hK\u0013a>`";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "@V\r\"ox\u0012L\u0019+\u0006*{\r\u000f8g=\u0011\tI9y\u0006AJ\n!=lE\f\u000b?\u0006";
    }

    private static Class calcClass_429(long l, long l2) {
        Class<?> clazz = null;
        int n = BOTTOMMode.calcInt_554(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BOTTOMMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1287(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1288(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1289(long l, long l2) {
        int n = BOTTOMMode.calcInt_554(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BOTTOMMode.calcClass_429(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BOTTOMMode.calcClass_429(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BOTTOMMode.calcField_1287(clazz3, string2, clazz2)) != null) {
                    BOTTOMMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BOTTOMMode.calcField_1288(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BOTTOMMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BOTTOMMode.calcClass_429(576829915550857L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1287(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1288(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1289(long l, long l2) {
        int n = BOTTOMMode.calcInt_554(l, l2);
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
                clazz3 = BOTTOMMode.calcClass_429(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BOTTOMMode.calcClass_429(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BOTTOMMode.calcMethod_1287(clazz, string, clazz2, n2, classArray2)) != null) {
                        BOTTOMMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BOTTOMMode.calcClass_429(576829915550857L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BOTTOMMode.calcMethod_1288(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BOTTOMMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BOTTOMMode.calcClass_429(576829915550857L, 0L);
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

    private static MethodHandle calcMethodHandle_429(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ed' || c == '\u00cc' || c == 'M' || c == '\u00e2') {
                field = BOTTOMMode.calcField_1289(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BOTTOMMode.calcMethod_1289(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_554(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BOTTOMMode.calcMethodHandle_429(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_616(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BOTTOMMode.class, "calcObject_554", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

